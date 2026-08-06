package com.grimlore.app.engine

import com.grimlore.app.content.ElephantInTheRoomErrata
import com.grimlore.app.content.WIZARD_OPPOSITION_SELECTION_KEY
import com.grimlore.app.content.WIZARD_SCHOOL_SELECTION_KEY
import com.grimlore.app.content.WIZARD_UNIVERSALIST_OPTION_ID
import com.grimlore.app.content.WizardArcaneSchools
import com.grimlore.app.content.LOREMASTER_APPLICABLE_KNOWLEDGE_ID
import com.grimlore.app.content.LOREMASTER_INSTANT_MASTERY_ID
import com.grimlore.app.content.LOREMASTER_INSTANT_MASTERY_SELECTION_PREFIX
import com.grimlore.app.content.LOREMASTER_SECRET_POOL
import com.grimlore.app.content.RANGER_FAVORED_ENEMY_INCREASE_SELECTION_KEY
import com.grimlore.app.content.RANGER_FAVORED_ENEMY_SELECTION_KEY
import com.grimlore.app.content.RANGER_FAVORED_TERRAIN_INCREASE_SELECTION_KEY
import com.grimlore.app.content.CORE_RAGE_POWER_SELECTION_KEY
import com.grimlore.app.content.CORE_RAGE_POWER_POOL
import com.grimlore.app.content.CoreRagePowers
import com.grimlore.app.content.hasLowLightVisionForRagePower
import com.grimlore.app.content.ARCANIST_EXPLOIT_SELECTION_KEY
import com.grimlore.app.content.ARCANIST_EXPLOIT_POOL
import com.grimlore.app.content.ArcanistExploits
import com.grimlore.app.content.WIZARD_DISCOVERY_PREFIX
import com.grimlore.app.content.WizardArcaneDiscoveries
import com.grimlore.app.content.instantMasterySkillId
import com.grimlore.app.content.InvestigatorOptions
import com.grimlore.app.content.KineticistElements
import com.grimlore.app.content.OccultistImplements
import com.grimlore.app.content.RogueTalents
import com.grimlore.app.content.BardPerformances
import com.grimlore.app.content.loremasterSecretEligible
import com.grimlore.app.content.loremasterSecretSelectionKey
import com.grimlore.app.content.usesElephantInTheRoomRules
import com.grimlore.app.model.Ability
import com.grimlore.app.model.ActorRole
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterSheet
import com.grimlore.app.model.ClassId
import com.grimlore.app.model.FavoredClassBonus
import com.grimlore.app.model.FeatId
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.FeatType
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.SkillId

data class SelectionViolation(
    val level: Int,
    val selectionKey: String,
    val optionId: String? = null,
    val message: String,
)

private val repeatableSelectionKeys = setOf(
    RANGER_FAVORED_ENEMY_INCREASE_SELECTION_KEY,
    RANGER_FAVORED_TERRAIN_INCREASE_SELECTION_KEY,
    KineticistElements.EXPANDED_ELEMENT_SELECTION,
    com.grimlore.app.content.SorcererBloodlines.ARCANE_BOND_SELECTION,
)

/**
 * Validates persisted class-feature choices, not just what the picker happens to show. This is
 * deliberately engine-side so imported/old characters and choices invalidated by later edits are
 * checked with the same rules as newly-created characters.
 */
fun computeSelectionViolations(character: Character, rules: RulesDatabase): List<SelectionViolation> {
    val violations = mutableListOf<SelectionViolation>()
    val sortedLevels = character.levels.sortedBy { it.level }
    val previouslyPicked = mutableSetOf<String>()

    for (level in sortedLevels) {
        val classLevels = sortedLevels.filter { it.classId == level.classId }
        val classRelativeLevel = classLevels.indexOfFirst { it.level == level.level } + 1
        val classDef = rules.classes[level.classId] ?: continue
        val archetypes = classLevels.firstOrNull()?.archetypeIds.orEmpty().mapNotNull { rules.archetypes[it] }
        val wizardSchoolOption = classLevels
            .flatMap { it.selections[WIZARD_SCHOOL_SELECTION_KEY].orEmpty().keys }
            .firstOrNull()
        val selectedOptionIdsThroughLevel = sortedLevels
            .filter { it.level <= level.level }
            .flatMap { it.selections.values }
            .flatMap { it.keys }
            .toSet()
        val archetypeGrants = archetypes.flatMap { it.selectionGrantsByLevel[classRelativeLevel].orEmpty() }
        val grants = (classDef.selectionGrantsByLevel[classRelativeLevel].orEmpty() + archetypeGrants +
            ApgSubdomainEngine.additionalSelectionGrants(
                level.classId,
                classRelativeLevel,
                selectedOptionIdsThroughLevel,
            )).filter { grant ->
            val featureId = grant.sourceFeatureId
            (grant.requiresSelectedOptionId == null ||
                grant.requiresSelectedOptionId in selectedOptionIdsThroughLevel) &&
                (featureId == null || archetypes.none {
                    featureId in it.removesFeaturesEverywhere ||
                        featureId in it.removesFeaturesAtLevel[classRelativeLevel].orEmpty()
                })
        }
        val grantsByKey = grants.associateBy { it.selectionKey }

        for (grant in grants) {
            val chosen = level.selections[grant.selectionKey].orEmpty()
            val chosenCount = chosen.values.sum()
            val requiredCount = when {
                grant.selectionKey == WIZARD_OPPOSITION_SELECTION_KEY -> {
                    if (wizardSchoolOption == null || wizardSchoolOption == WIZARD_UNIVERSALIST_OPTION_ID) 0 else grant.count
                }
                grant.selectionKey == WizardArcaneSchools.RESISTANCE_ENERGY_SELECTION -> {
                    if (wizardSchoolOption == "wizard_school_abjuration") grant.count else 0
                }
                grant.selectionKey == WizardArcaneSchools.PHYSICAL_ABILITY_SELECTION -> {
                    if (wizardSchoolOption == "wizard_school_transmutation") grant.count else 0
                }
                grant.selectionKey.startsWith(LOREMASTER_INSTANT_MASTERY_SELECTION_PREFIX) -> {
                    val secret = level.selections[loremasterSecretSelectionKey(classRelativeLevel)].orEmpty().keys.singleOrNull()
                    if (secret == LOREMASTER_INSTANT_MASTERY_ID) grant.count else 0
                }
                // Primalist rage powers: required only with the primalist archetype (and only if
                // the player opts into rage powers — count 0 allows skipping for bloodline power).
                grant.selectionKey == com.grimlore.app.engine.BloodragerArchetypeEngine.PRIMALIST_RAGE_POWER_SELECTION -> {
                    if (archetypes.any { it.id == com.grimlore.app.engine.BloodragerArchetypeEngine.PRIMALIST_ID }) {
                        // Optional: 0 or 2 picks (two rage powers instead of bloodline power)
                        val chosen = level.selections[grant.selectionKey].orEmpty().values.sum()
                        if (chosen > 0) grant.count else 0
                    } else {
                        0
                    }
                }
                grant.selectionKey == com.grimlore.app.engine.BloodragerArchetypeEngine.CROSSBLOODED_SECOND_BLOODLINE -> {
                    if (archetypes.any { it.id == com.grimlore.app.engine.BloodragerArchetypeEngine.CROSSBLOODED_ID }) {
                        grant.count
                    } else {
                        0
                    }
                }
                // Empowered Bloodrage alternate capstone: optional 0 or 1 at 20th
                grant.selectionKey == com.grimlore.app.content.BloodragerClass.EMPOWERED_BLOODRAGE_SELECTION -> {
                    val chosen = level.selections[grant.selectionKey].orEmpty().values.sum()
                    if (chosen > 0) grant.count else 0
                }
                // Remade Self (psychic 20): optional constant-SLA choice
                grant.selectionKey == com.grimlore.app.content.PsychicClass.REMADE_SELF_SELECTION -> {
                    val chosen = level.selections[grant.selectionKey].orEmpty().values.sum()
                    if (chosen > 0) grant.count else 0
                }
                // Potent Phantom alternate capstone + second focus: optional
                grant.selectionKey == com.grimlore.app.content.SpiritualistClass.POTENT_PHANTOM_SELECTION -> {
                    val chosen = level.selections[grant.selectionKey].orEmpty().values.sum()
                    if (chosen > 0) grant.count else 0
                }
                grant.selectionKey == com.grimlore.app.content.SpiritualistEmotionalFoci.SECOND_FOCUS_SELECTION -> {
                    val hasPotent = level.selections[com.grimlore.app.content.SpiritualistClass.POTENT_PHANTOM_SELECTION]
                        .orEmpty()
                        .containsKey(com.grimlore.app.content.SpiritualistClass.POTENT_PHANTOM_OPTION)
                    if (hasPotent) grant.count else 0
                }
                // Phantom focus not required if archetype replaces phantom
                grant.selectionKey == com.grimlore.app.content.SpiritualistEmotionalFoci.FOCUS_SELECTION -> {
                    if (com.grimlore.app.engine.SpiritualistArchetypeEngine.replacesPhantom(
                            characterThroughLevel(character, level.level),
                        )
                    ) {
                        0
                    } else {
                        grant.count
                    }
                }
                grant.selectionKey == OccultistImplements.PHYSICAL_ENHANCEMENT_SELECTION -> {
                    val hasTransmutationImplement = character.levels
                        .flatMap { it.selections[OccultistImplements.IMPLEMENT_SELECTION].orEmpty().keys }
                        .contains("occultist_implement_transmutation")
                    if (hasTransmutationImplement) grant.count else 0
                }
                // Amplifications already filtered when archetype removes sourceFeatureId;
                // extra safety if grant remains for an archetype that suppresses them.
                grant.selectionKey == com.grimlore.app.content.PsychicAmplifications.SELECTION -> {
                    if (com.grimlore.app.engine.PsychicArchetypeEngine.suppressesAmplifications(
                            characterThroughLevel(character, level.level),
                        )
                    ) {
                        0
                    } else {
                        grant.count
                    }
                }
                else -> grant.count
            }
            if (chosenCount < requiredCount) {
                violations += SelectionViolation(
                    level.level,
                    grant.selectionKey,
                    message = "${grant.label} requires $requiredCount choice${if (requiredCount == 1) "" else "s"}; $chosenCount selected.",
                )
            }
            if (chosenCount > requiredCount) {
                violations += SelectionViolation(
                    level.level,
                    grant.selectionKey,
                    message = "${grant.label} allows $requiredCount choice${if (requiredCount == 1) "" else "s"}; $chosenCount selected.",
                )
            }
        }

        for ((selectionKey, chosen) in level.selections) {
            val grant = grantsByKey[selectionKey]
            if (grant == null) {
                violations += SelectionViolation(level.level, selectionKey, message = "This level does not grant a $selectionKey choice.")
                continue
            }
            val sheetAtLevel = computeCharacterSheet(characterThroughLevel(character, level.level), rules)
            val selectedThroughLevel = sortedLevels
                .filter { it.level <= level.level }
                .flatMap { it.selections.values }
                .flatMap { it.keys }
                .toSet()
            val favoredEnemiesAcquiredThroughLevel = sortedLevels
                .filter { it.level <= level.level && it.classId == "ranger" }
                .flatMap { it.selections[RANGER_FAVORED_ENEMY_SELECTION_KEY].orEmpty().keys }
                .toSet()
            for ((optionId, count) in chosen) {
                val option = rules.selectableOptions[optionId]
                if (count <= 0) {
                    violations += SelectionViolation(level.level, selectionKey, optionId, "Selection count must be positive.")
                    continue
                }
                if (option == null) {
                    violations += SelectionViolation(level.level, selectionKey, optionId, "Unknown class-feature option.")
                    continue
                }
                if (option.poolId !in grant.optionPoolIds) {
                    violations += SelectionViolation(level.level, selectionKey, optionId, "${option.name} is not legal for this choice slot.")
                }
                if (grant.allowedOptionIds.isNotEmpty() && optionId !in grant.allowedOptionIds) {
                    violations += SelectionViolation(level.level, selectionKey, optionId, "${option.name} is not legal for this restricted choice slot.")
                }
                if (selectionKey == OccultistImplements.FOCUS_POWER_SELECTION) {
                    val requiredImplement = OccultistImplements.implementForPowerId(optionId)
                    val selectedImplements = sortedLevels
                        .filter { it.level <= level.level && it.classId == "occultist" }
                        .flatMap { it.selections[OccultistImplements.IMPLEMENT_SELECTION].orEmpty().keys }
                        .mapNotNull(OccultistImplements::keyFromOptionId)
                        .toSet()
                    if (requiredImplement != null && requiredImplement !in selectedImplements) {
                        violations += SelectionViolation(
                            level.level,
                            selectionKey,
                            optionId,
                            "${option.name} requires a selected $requiredImplement implement school.",
                        )
                    }
                }
                if (
                    selectionKey == RANGER_FAVORED_ENEMY_INCREASE_SELECTION_KEY &&
                    optionId !in favoredEnemiesAcquiredThroughLevel
                ) {
                    violations += SelectionViolation(
                        level.level,
                        selectionKey,
                        optionId,
                        "${option.name} must first be selected as a favored enemy before its bonus can be increased.",
                    )
                }
                if (selectionKey == KineticistElements.EXPANDED_ELEMENT_SELECTION) {
                    val expandedElement = KineticistElements.expandedElementKeyFromOptionId(optionId)
                    val expandedBlast = KineticistElements.simpleBlastFromExpandedOptionId(optionId)
                    val primaryOptionId = sortedLevels
                        .filter { it.level <= level.level && it.classId == "kineticist" }
                        .flatMap { it.selections[KineticistElements.ELEMENT_SELECTION].orEmpty().keys }
                        .firstOrNull()
                    val primaryElement = primaryOptionId?.let(KineticistElements::elementKeyFromOptionId)
                    val priorExpandedOptions = sortedLevels
                        .filter { it.level < level.level && it.classId == "kineticist" }
                        .flatMap { it.selections[KineticistElements.EXPANDED_ELEMENT_SELECTION].orEmpty().keys }
                    val priorExpandedElements = priorExpandedOptions
                        .mapNotNull(KineticistElements::expandedElementKeyFromOptionId)
                        .toSet()
                    if (
                        expandedElement != null &&
                        expandedElement in priorExpandedElements &&
                        expandedElement != primaryElement
                    ) {
                        violations += SelectionViolation(
                            level.level,
                            selectionKey,
                            optionId,
                            "Expanded Element cannot select the same non-primary element at both 7th and 15th level.",
                        )
                    }

                    if (expandedElement != null && expandedBlast != null) {
                        val previouslyOwnedBlastIds = buildSet {
                            primaryOptionId
                                ?.let(KineticistElements::simpleBlastFromElementOptionId)
                                ?.let { add(it.id) }
                            priorExpandedOptions
                                .mapNotNull(KineticistElements::simpleBlastFromExpandedOptionId)
                                .forEach { add(it.id) }
                        }
                        val hasUnownedBlast = KineticistElements.simpleBlastsForElement(expandedElement)
                            .any { it.id !in previouslyOwnedBlastIds }
                        if (hasUnownedBlast && expandedBlast.id in previouslyOwnedBlastIds) {
                            violations += SelectionViolation(
                                level.level,
                                selectionKey,
                                optionId,
                                "Expanded Element must grant a simple blast from $expandedElement that is not already known.",
                            )
                        }
                    }
                }
                if (selectionKey in setOf(
                        KineticistElements.OVERFLOW_FIRST_SELECTION,
                        KineticistElements.OVERFLOW_SECOND_SELECTION,
                    )
                ) {
                    val first = level.selections[KineticistElements.OVERFLOW_FIRST_SELECTION]
                        .orEmpty().keys.singleOrNull()
                    val second = level.selections[KineticistElements.OVERFLOW_SECOND_SELECTION]
                        .orEmpty().keys.singleOrNull()
                    if (first != null && first == second && selectionKey == KineticistElements.OVERFLOW_SECOND_SELECTION) {
                        violations += SelectionViolation(
                            level.level,
                            selectionKey,
                            optionId,
                            "Elemental Overflow must prioritize two different physical abilities.",
                        )
                    }
                }
                if (
                    option.poolId == LOREMASTER_SECRET_POOL &&
                    !loremasterSecretEligible(optionId, classRelativeLevel, sheetAtLevel.abilityScores.modifier(Ability.INT))
                ) {
                    violations += SelectionViolation(
                        level.level, selectionKey, optionId,
                        "${option.name} requires Loremaster level + Intelligence modifier ${com.grimlore.app.content.CoreLoremasterSecrets.minimumScoreById[optionId]}.",
                    )
                }
                if (selectionKey.startsWith(LOREMASTER_INSTANT_MASTERY_SELECTION_PREFIX)) {
                    val skillId = instantMasterySkillId(optionId)
                    if (skillId == null || paidSkillRanksThroughLevel(character, skillId, level.level) > 0) {
                        violations += SelectionViolation(
                            level.level, selectionKey, optionId,
                            "Instant Mastery requires a skill in which the character has no ranks.",
                        )
                    }
                }
                if (
                    selectionKey == WIZARD_OPPOSITION_SELECTION_KEY &&
                    wizardSchoolCode(optionId) == level.selections[WIZARD_SCHOOL_SELECTION_KEY]
                        .orEmpty().keys.singleOrNull()?.let(::wizardSchoolCode)
                ) {
                    violations += SelectionViolation(level.level, selectionKey, optionId, "A specialist school cannot also be an opposition school.")
                }
                if (option.parentOptionId != null && option.parentOptionId !in selectedThroughLevel) {
                    violations += SelectionViolation(level.level, selectionKey, optionId, "${option.name} does not belong to the selected parent option.")
                }
                if (
                    selectionKey == ApgSubdomainEngine.RAGE_POWER_SELECTION_KEY &&
                    !ApgSubdomainEngine.isEligibleRagePower(option)
                ) {
                    violations += SelectionViolation(
                        level.level,
                        selectionKey,
                        optionId,
                        "${option.name} has a level requirement and is not legal for Rage Subdomain.",
                    )
                }
                if (option.replacesOptionId != null && option.replacesOptionId in selectedThroughLevel) {
                    violations += SelectionViolation(
                        level.level,
                        selectionKey,
                        optionId,
                        "${option.name} replaces ${rules.selectableOptions[option.replacesOptionId]?.name ?: option.replacesOptionId} and cannot be selected with it.",
                    )
                }
                val unmet = option.prerequisites.filterNot { prerequisite ->
                    checkSelectionPrerequisite(
                        prerequisite, selectionKey, sheetAtLevel, character, level.level,
                    )
                }
                if (unmet.isNotEmpty()) {
                    violations += SelectionViolation(level.level, selectionKey, optionId, "${option.name} has unmet prerequisites.")
                }
                if (
                    optionId == CoreRagePowers.NIGHT_VISION &&
                    !hasLowLightVisionForRagePower(character, rules, level.level)
                ) {
                    violations += SelectionViolation(level.level, selectionKey, optionId, "Night Vision requires low-light vision.")
                }
                val ragePowerSelectionKeys = setOf(
                    CORE_RAGE_POWER_SELECTION_KEY,
                    ApgSubdomainEngine.RAGE_POWER_SELECTION_KEY,
                )
                val ragePowerCountThroughLevel = if (selectionKey in ragePowerSelectionKeys) {
                    sortedLevels.filter { it.level <= level.level }.sumOf { selectedLevel ->
                        ragePowerSelectionKeys.sumOf { key ->
                            selectedLevel.selections[key]?.get(optionId) ?: 0
                        } +
                            selectedLevel.featChoices.count {
                                it.featId == "general_extra_rage_power" && it.optionId == optionId
                            }
                    }
                } else 0
                if (
                    selectionKey in ragePowerSelectionKeys &&
                    ragePowerCountThroughLevel > (CoreRagePowers.repeatLimits[optionId] ?: 1)
                ) {
                    violations += SelectionViolation(level.level, selectionKey, optionId, "${option.name} exceeds its selection limit.")
                } else if (
                    selectionKey == ARCANIST_EXPLOIT_SELECTION_KEY &&
                    sortedLevels.filter { it.level <= level.level }.sumOf { selectedLevel ->
                        (selectedLevel.selections[ARCANIST_EXPLOIT_SELECTION_KEY]?.get(optionId) ?: 0) +
                            selectedLevel.featChoices.count {
                                it.featId == "general_extra_arcanist_exploit" && it.optionId == optionId
                            }
                    } > 1
                ) {
                    violations += SelectionViolation(level.level, selectionKey, optionId, "${option.name} cannot be selected more than once.")
                } else if (
                    selectionKey !in repeatableSelectionKeys &&
                    selectionKey !in setOf(CORE_RAGE_POWER_SELECTION_KEY, ARCANIST_EXPLOIT_SELECTION_KEY) &&
                    optionId !in InvestigatorOptions.repeatableTalentIds &&
                    optionId !in RogueTalents.repeatableTalentIds &&
                    optionId in previouslyPicked
                ) {
                    violations += SelectionViolation(level.level, selectionKey, optionId, "${option.name} cannot be selected more than once.")
                }
            }
        }
        val selectedSecret = level.selections[loremasterSecretSelectionKey(classRelativeLevel)]
            .orEmpty().keys.singleOrNull()
        if (
            level.classId == "loremaster" && selectedSecret == LOREMASTER_APPLICABLE_KNOWLEDGE_ID &&
            level.featChoices.none { it.slot == FeatSlotType.LOREMASTER_APPLICABLE_KNOWLEDGE && it.featId != null }
        ) {
            violations += SelectionViolation(
                level.level,
                loremasterSecretSelectionKey(classRelativeLevel),
                LOREMASTER_APPLICABLE_KNOWLEDGE_ID,
                "Applicable Knowledge requires one qualifying feat choice.",
            )
        }
        val exploitsAtLevel = level.selections[ARCANIST_EXPLOIT_SELECTION_KEY].orEmpty().keys +
            level.featChoices.filter { it.featId == "general_extra_arcanist_exploit" }.mapNotNull { it.optionId }
        val requiredExploitFeatSlots = listOfNotNull(
            FeatSlotType.ARCANIST_ITEM_CRAFTING.takeIf { ArcanistExploits.ITEM_CRAFTING in exploitsAtLevel },
            FeatSlotType.ARCANIST_METAMAGIC_KNOWLEDGE.takeIf { ArcanistExploits.METAMAGIC_KNOWLEDGE in exploitsAtLevel },
            FeatSlotType.ARCANIST_GREATER_METAMAGIC_KNOWLEDGE.takeIf { ArcanistExploits.GREATER_METAMAGIC_KNOWLEDGE in exploitsAtLevel },
        )
        requiredExploitFeatSlots.filter { slot -> level.featChoices.none { it.slot == slot && it.featId != null } }.forEach { slot ->
            violations += SelectionViolation(
                level.level, ARCANIST_EXPLOIT_SELECTION_KEY,
                message = "${slot.name.lowercase().replace('_', ' ').replaceFirstChar(Char::uppercase)} requires a feat choice.",
            )
        }
        val rogueTalentsAtLevel = level.selections["rogue_talent_pick"].orEmpty().keys
        val requiredRogueFeatSlots = listOfNotNull(
            FeatSlotType.ROGUE_COMBAT_TRICK.takeIf { "rogue_talent_combat_trick" in rogueTalentsAtLevel },
            FeatSlotType.ROGUE_WEAPON_TRAINING.takeIf { "rogue_talent_weapon_training" in rogueTalentsAtLevel },
            FeatSlotType.ROGUE_ADVANCED_FEAT.takeIf { "rogue_advanced_talent_feat" in rogueTalentsAtLevel },
        )
        requiredRogueFeatSlots.filter { slot -> level.featChoices.none { it.slot == slot && it.featId != null } }.forEach { slot ->
            violations += SelectionViolation(
                level.level, "rogue_talent_pick",
                message = "${slot.name.lowercase().replace('_', ' ').replaceFirstChar(Char::uppercase)} requires a feat choice.",
            )
        }
        level.selections.values.flatMap { it.keys }.forEach(previouslyPicked::add)
    }
    val wizardBond = character.levels.asSequence()
        .flatMap { it.selections[com.grimlore.app.content.WIZARD_ARCANE_BOND_SELECTION_KEY].orEmpty().keys.asSequence() }
        .firstOrNull()
    val sorcererBond = character.levels.asSequence()
        .flatMap { it.selections[com.grimlore.app.content.SorcererBloodlines.ARCANE_BOND_SELECTION].orEmpty().keys.asSequence() }
        .firstOrNull()
    if (wizardBond != null && sorcererBond != null && wizardBond != sorcererBond) {
        val level = character.levels.firstOrNull {
            it.selections.containsKey(com.grimlore.app.content.SorcererBloodlines.ARCANE_BOND_SELECTION)
        }?.level ?: character.levels.size
        violations += SelectionViolation(
            level = level,
            selectionKey = com.grimlore.app.content.SorcererBloodlines.ARCANE_BOND_SELECTION,
            optionId = sorcererBond,
            message = "Arcane bloodline and wizard levels must share the same familiar or bonded object.",
        )
    }
    return violations
}

/** Removes only structurally dependent selections after a parent/prerequisite choice is removed.
 * Level and other prerequisites remain visible as validation errors rather than being silently
 * deleted; this sanitizer is intentionally limited to relationships whose meaning is unambiguous. */
fun sanitizeDependentSelections(character: Character, rules: RulesDatabase): Character {
    var levels = character.levels
    var changed: Boolean
    do {
        changed = false
        val selectedIds = levels.flatMap { it.selections.values }.flatMap { it.keys }.toSet()
        levels = levels.map { level ->
            val cleaned = level.selections.mapValues { (_, choices) ->
                choices.filterKeys { optionId ->
                    val option = rules.selectableOptions[optionId] ?: return@filterKeys false
                    val parentValid = option.parentOptionId == null || option.parentOptionId in selectedIds
                    val dependenciesValid = option.prerequisites
                        .filterIsInstance<Prerequisite.HasSelection>()
                        .all { it.optionId in selectedIds }
                    parentValid && dependenciesValid
                }
            }
            if (cleaned != level.selections) changed = true
            level.copy(selections = cleaned)
        }
    } while (changed)
    return character.copy(levels = levels)
}

data class SkillLevelBudget(
    val level: Int,
    val pointsAvailable: Int,
    val pointsSpent: Int,
    val backgroundPointsAvailable: Int = 0,
    val backgroundPointsSpent: Int = 0,
) {
    val pointsRemaining: Int get() = pointsAvailable - pointsSpent
    val backgroundPointsRemaining: Int get() = backgroundPointsAvailable - backgroundPointsSpent
}

data class SkillRankCapViolation(
    val skillId: SkillId,
    val level: Int,
    val ranksSoFar: Int,
    val maxAllowed: Int,
)

data class BackgroundSkillAllocationViolation(
    val skillId: SkillId,
    val level: Int,
    val ranks: Int,
)

data class SkillBudgetReport(
    val levelBudgets: List<SkillLevelBudget>,
    val rankCapViolations: List<SkillRankCapViolation>,
    val invalidBackgroundAllocations: List<BackgroundSkillAllocationViolation> = emptyList(),
) {
    val overspentLevels: List<SkillLevelBudget>
        get() = levelBudgets.filter {
            it.pointsSpent > it.pointsAvailable || it.backgroundPointsSpent > it.backgroundPointsAvailable
        }
}

fun computeSkillBudgetReport(character: Character, rules: RulesDatabase): SkillBudgetReport {
    val race = rules.races.getValue(character.raceId)
    val sortedLevels = character.levels.sortedBy { it.level }
    // Pathfinder grants skill ranks retroactively when Intelligence increases permanently.
    // Base/racial/level/Mythic ability choices in computeAbilityScores are permanent; transient
    // active-effect and item bonuses are deliberately absent from this budget calculation.
    val permanentIntModifier = computeAbilityScores(character, race).modifier(Ability.INT)
    val archetypesByClass = sortedLevels.groupBy { it.classId }.mapValues { (_, levels) ->
        levels.flatMap { it.archetypeIds }.distinct().mapNotNull(rules.archetypes::get)
    }

    val levelBudgets = sortedLevels.map { level ->
        val classDef = rules.classes.getValue(level.classId)
        val archetypeSkillPoints = archetypesByClass[level.classId].orEmpty()
            .mapNotNull { it.skillPointsPerLevelOverride }
            .firstOrNull()
        val base = maxOf(1, (archetypeSkillPoints ?: classDef.skillPointsPerLevel) + permanentIntModifier)
        val favoredBonus = if (level.favoredClassBonus == FavoredClassBonus.SKILL_POINT && isFavoredClass(level, race)) 1 else 0
        // Pathfinder gives this amount at every level; the 4x first-level multiplier was a 3.5 rule.
        val available = base + race.bonusSkillPointsPerLevel + favoredBonus
        val spent = level.skillRanks.values.sum()
        SkillLevelBudget(
            level = level.level,
            pointsAvailable = available,
            pointsSpent = spent,
            backgroundPointsAvailable = if (character.backgroundSkillsEnabled) 2 else 0,
            backgroundPointsSpent = level.backgroundSkillRanks.values.sum(),
        )
    }

    val rankCapViolations = mutableListOf<SkillRankCapViolation>()
    val invalidBackgroundAllocations = mutableListOf<BackgroundSkillAllocationViolation>()
    val cumulativeRanks = mutableMapOf<SkillId, Int>()
    var levelsSoFar = 0
    for (level in sortedLevels) {
        levelsSoFar += 1
        val allRanksThisLevel = (level.skillRanks.keys + level.backgroundSkillRanks.keys).associateWith { skillId ->
            (level.skillRanks[skillId] ?: 0) + (level.backgroundSkillRanks[skillId] ?: 0)
        }
        for ((skillId, ranks) in allRanksThisLevel) {
            val newTotal = (cumulativeRanks[skillId] ?: 0) + ranks
            cumulativeRanks[skillId] = newTotal
            if (newTotal > levelsSoFar) {
                rankCapViolations += SkillRankCapViolation(skillId, level.level, newTotal, levelsSoFar)
            }
        }
        level.backgroundSkillRanks.forEach { (skillId, ranks) ->
            if (ranks > 0 && (!character.backgroundSkillsEnabled || !isBackgroundSkill(skillId, character))) {
                invalidBackgroundAllocations += BackgroundSkillAllocationViolation(skillId, level.level, ranks)
            }
        }
    }

    return SkillBudgetReport(levelBudgets, rankCapViolations, invalidBackgroundAllocations)
}

fun checkPrerequisite(
    prerequisite: Prerequisite,
    sheet: CharacterSheet,
    character: Character,
    uptoLevel: Int,
    rules: RulesDatabase? = null,
): Boolean = when (prerequisite) {
    is Prerequisite.MinCharacterLevel -> uptoLevel >= prerequisite.level
    is Prerequisite.MinAbilityScore -> sheet.abilityScores[prerequisite.ability] >= prerequisite.score
    is Prerequisite.MinBaseAttackBonus -> sheet.baseAttackBonus >= prerequisite.bab
    is Prerequisite.MinCasterLevel -> sheet.casterLevel >= prerequisite.level
    is Prerequisite.MinArcaneCasterLevel -> sheet.arcaneCasterLevel >= prerequisite.level
    is Prerequisite.CanCastSpellLevel -> sheet.spellcastingByClass.values.any { casting ->
        (prerequisite.tradition == com.grimlore.app.model.CasterTradition.ANY ||
            casting.casterTradition == prerequisite.tradition) &&
            (prerequisite.casterType == null || casting.casterType == prerequisite.casterType) &&
            (casting.slotsPerDay[prerequisite.level] ?: 0) > 0
    }
    is Prerequisite.CanCastSpell -> sheet.spellcastingByClass.values.any { casting ->
        prerequisite.spellId in castableOwnedSpellLevels(casting)
    }
    Prerequisite.CanAcquireFamiliar -> canAcquireFamiliar(character, sheet)
    is Prerequisite.HasFeat -> prerequisite.featId in sheet.feats
    is Prerequisite.HasFeatOption -> effectiveFeatChoices(characterThroughLevel(character, uptoLevel)).any {
        it.featId == prerequisite.featId && it.optionId in prerequisite.optionIds
    }
    is Prerequisite.HasFeatTypes -> rules != null &&
        effectiveFeatChoices(characterThroughLevel(character, uptoLevel)).count { choice ->
            choice.featId?.let(rules.feats::get)?.types.orEmpty().any { it in prerequisite.types }
        } >= prerequisite.count
    is Prerequisite.HasClassFeature -> prerequisite.featureId in sheet.classFeatures
    is Prerequisite.HasClassLevel -> {
        val directLevels = character.levels.count { it.level <= uptoLevel && it.classId == prerequisite.classId }
        val magusFighterTraining = if (prerequisite.classId == "fighter") {
            character.levels.count { it.level <= uptoLevel && it.classId == "magus" }
                .takeIf { it >= 10 }?.div(2) ?: 0
        } else 0
        directLevels + magusFighterTraining >= prerequisite.level
    }
    is Prerequisite.HasArchetype -> character.levels
        .filter { it.level <= uptoLevel }
        .any { prerequisite.archetypeId in it.archetypeIds }
    is Prerequisite.HasSelection -> character.levels
        .filter { it.level <= uptoLevel }
        .any { level ->
            level.selections.values.any { prerequisite.optionId in it } ||
                effectiveFeatChoices(characterThroughLevel(character, uptoLevel))
                    .any { it.optionId == prerequisite.optionId }
        }
    is Prerequisite.HasSkillRanks -> (sheet.skills[prerequisite.skillId]?.ranks ?: 0) >= prerequisite.ranks
    is Prerequisite.HasSkillRanksInSet -> prerequisite.skillIds.count { skillId ->
        (sheet.skills[skillId]?.ranks ?: 0) >= prerequisite.ranks
    } >= prerequisite.count
    is Prerequisite.HasMythicTier -> sheet.mythicTier >= prerequisite.tier
    is Prerequisite.HasRace -> character.raceId == prerequisite.raceId
    is Prerequisite.HasAlignment -> character.alignment in prerequisite.alignments
    is Prerequisite.HasSneakAttackDice -> sheet.rogueSneakAttackDice >= prerequisite.dice
    is Prerequisite.HasWeaponProficiency -> prerequisite.category in sheet.weaponProficiencyCategories
    is Prerequisite.CanCastSchoolSpells -> if (rules == null) {
        false
    } else {
        val spells = sheet.spellcastingByClass.values
            .flatMap { castableOwnedSpellLevels(it).entries }
            .groupBy({ it.key }, { it.value })
            .mapValues { (_, levels) -> levels.min() }
            .filterKeys { rules.spells[it]?.school == prerequisite.school }
        spells.size >= prerequisite.count && (
            prerequisite.minimumSpellLevel == null ||
                spells.values.any { it >= prerequisite.minimumSpellLevel }
            )
    }
    is Prerequisite.Not -> !checkPrerequisite(prerequisite.prerequisite, sheet, character, uptoLevel, rules)
    is Prerequisite.AnyOf -> prerequisite.options.any {
        checkPrerequisite(it, sheet, character, uptoLevel, rules)
    }
}

private fun castableOwnedSpellLevels(
    casting: com.grimlore.app.model.SpellcastingSummary,
): Map<String, Int> {
    val owned = buildSet {
        addAll(casting.knownSpells)
        addAll(casting.spellbook)
        addAll(casting.preparedSpells.map { it.entry.spellId })
        addAll(casting.castsToday.map { it.entry.spellId })
        if (casting.preparationSource == com.grimlore.app.model.SpellPreparationSource.FULL_CLASS_LIST) {
            addAll(casting.availableSpellLevels.keys)
        }
    }
    return owned.mapNotNull { spellId ->
        val spellLevel = casting.availableSpellLevels[spellId] ?: return@mapNotNull null
        spellId.takeIf { (casting.slotsPerDay[spellLevel] ?: 0) > 0 }?.let { it to spellLevel }
    }.toMap()
}

/** Live-preference selections use current ownership rather than their historical grant level. */
fun checkSelectionPrerequisite(
    prerequisite: Prerequisite,
    selectionKey: String,
    sheet: CharacterSheet,
    character: Character,
    uptoLevel: Int,
): Boolean {
    if (
        selectionKey == BardPerformances.PERFORMANCE_SELECTION &&
        prerequisite is Prerequisite.HasClassLevel && prerequisite.classId == "bard"
    ) {
        return character.levels.count { it.classId == "bard" } >= prerequisite.level
    }
    return checkPrerequisite(prerequisite, sheet, character, uptoLevel)
}

fun characterThroughLevel(character: Character, level: Int): Character =
    character.copy(levels = character.levels.filter { it.level <= level })

data class FeatPrerequisiteViolation(
    val level: Int,
    val featId: FeatId,
    val unmetPrerequisites: List<Prerequisite>,
    val detail: String? = null,
)

fun computeFeatPrerequisiteViolations(character: Character, rules: RulesDatabase): List<FeatPrerequisiteViolation> {
    val ordinaryViolations = character.levels.flatMap { level ->
        val characterAtLevel = characterThroughLevel(character, level.level)
        val sheetAtLevel = computeCharacterSheet(characterAtLevel, rules)
        level.featChoices.mapNotNull { choice ->
            val featId = choice.featId ?: return@mapNotNull null
            val featDef = rules.feats.getValue(featId)
            val classRelativeLevel = character.levels
                .count { it.level <= level.level && it.classId == level.classId }
            val fighterLevelAtPoint = character.levels
                .count { it.level <= level.level && it.classId == "fighter" }
            val isWeaponMasterAtPoint = character.levels
                .filter { it.level <= level.level && it.classId == "fighter" }
                .any { "fighter_weapon_master" in it.archetypeIds }
            val elephantMonkBonusBypass = rules.usesElephantInTheRoomRules() &&
                level.classId == "monk" && choice.slot == FeatSlotType.BONUS &&
                featDef.name in com.grimlore.app.content.ElephantInTheRoomErrata
                    .unchainedMonkBonusFeatNamesAtLevel(classRelativeLevel)
            val unmet = if (elephantMonkBonusBypass) emptyList() else featDef.prerequisites.filterNot { prerequisite ->
                val weaponMasterEarlyAccess = featId == "combat_advanced_weapon_training_combat" &&
                    isWeaponMasterAtPoint && fighterLevelAtPoint >= 4 &&
                    prerequisite == Prerequisite.HasClassLevel("fighter", 5)
                weaponMasterEarlyAccess || checkPrerequisite(prerequisite, sheetAtLevel, character, level.level)
            }
            val optionDetail = featDef.selectionPoolId?.let { poolId ->
                val optionId = choice.optionId
                val option = optionId?.let { rules.selectableOptions[it] }
                val customSkillOption = optionId
                    ?.removePrefix("feat_skill_")
                    ?.takeIf { skillId ->
                        poolId == "feat_skill_focus" && character.customSkills.any { it.id == skillId }
                    }
                when {
                    optionId == null -> "Select an option for ${featDef.name}."
                    option == null && customSkillOption == null -> "Unknown option $optionId for ${featDef.name}."
                    option != null && option.poolId != poolId -> "${option.name} is not a valid ${featDef.name} option."
                    option != null && option.prerequisites.any { prerequisite ->
                        !checkPrerequisite(prerequisite, sheetAtLevel, character, level.level)
                    } -> "${option.name} has unmet prerequisites."
                    featId == "combat_advanced_weapon_training_combat" && isWeaponMasterAtPoint &&
                        optionId == "fighter_awt_weapon_specialist" ->
                        "Weapon Master cannot select Weapon Specialist."
                    poolId == CORE_RAGE_POWER_POOL && optionId == CoreRagePowers.NIGHT_VISION &&
                        !hasLowLightVisionForRagePower(character, rules, level.level) ->
                        "Night Vision requires low-light vision."
                    poolId == CORE_RAGE_POWER_POOL && characterAtLevel.levels.sumOf { selectedLevel ->
                        (selectedLevel.selections[CORE_RAGE_POWER_SELECTION_KEY]?.get(optionId) ?: 0) +
                            selectedLevel.featChoices.count {
                                it.featId == "general_extra_rage_power" && it.optionId == optionId
                            }
                    } > (CoreRagePowers.repeatLimits[optionId] ?: 1) ->
                        "${option?.name ?: optionId} exceeds its selection limit."
                    poolId == ARCANIST_EXPLOIT_POOL && characterAtLevel.levels.sumOf { selectedLevel ->
                        (selectedLevel.selections[ARCANIST_EXPLOIT_SELECTION_KEY]?.get(optionId) ?: 0) +
                            selectedLevel.featChoices.count {
                                it.featId == "general_extra_arcanist_exploit" && it.optionId == optionId
                            }
                    } > 1 -> "${option?.name ?: optionId} cannot be selected more than once."
                    featId == "greater_spell_focus" && characterAtLevel.levels
                        .flatMap { it.featChoices }
                        .none { it.featId == "spell_focus" && it.optionId == optionId } ->
                        "Greater Spell Focus must select a school already chosen for Spell Focus."
                    elephantLegalWeaponGroupOptions(featId, characterAtLevel, sheetAtLevel, rules)
                            ?.contains(optionId) == false ->
                        "${option?.name ?: optionId} does not satisfy ${featDef.name}'s weapon proficiency or same-group/same-weapon feat prerequisite."
                    else -> null
                }
            }
            val animalCompanionDetail = if (
                rules.usesElephantInTheRoomRules() &&
                character.actorRole == ActorRole.ANIMAL_COMPANION &&
                sheetAtLevel.abilityScores[Ability.INT] < 3 &&
                featDef.name !in ElephantInTheRoomErrata.animalCompanionFeatNames
            ) {
                "An animal companion with Intelligence below 3 must choose from the Elephant animal-companion feat list."
            } else null
            val wizardBonusFeatDetail = if (
                level.classId == "wizard" && choice.slot == FeatSlotType.BONUS &&
                FeatType.ITEM_CREATION !in featDef.types && FeatType.METAMAGIC !in featDef.types &&
                featId != "spell_mastery" && !featId.startsWith(WIZARD_DISCOVERY_PREFIX)
            ) {
                "A wizard bonus feat must be an item creation feat, a metamagic feat, or Spell Mastery."
            } else null
            val fighterBonusFeatDetail = if (
                level.classId == "fighter" && choice.slot == FeatSlotType.BONUS &&
                FeatType.COMBAT !in featDef.types
            ) {
                "A fighter bonus feat must be a combat feat."
            } else null
            val arcanistExploitFeatDetail = when (choice.slot) {
                FeatSlotType.ARCANIST_ITEM_CRAFTING -> if (FeatType.ITEM_CREATION !in featDef.types) "Item Crafting requires an item creation feat." else null
                FeatSlotType.ARCANIST_METAMAGIC_KNOWLEDGE,
                FeatSlotType.ARCANIST_GREATER_METAMAGIC_KNOWLEDGE -> if (FeatType.METAMAGIC !in featDef.types) "Metamagic Knowledge requires a metamagic feat." else null
                else -> null
            }
            val rogueTalentFeatDetail = when (choice.slot) {
                FeatSlotType.ROGUE_COMBAT_TRICK -> if (FeatType.COMBAT !in featDef.types) "Combat Trick requires a combat feat." else null
                FeatSlotType.ROGUE_WEAPON_TRAINING -> if (featId != "weapon_focus") "Weapon Training grants Weapon Focus." else null
                else -> null
            }
            val magusBonusFeatDetail = if (
                level.classId == "magus" && choice.slot == FeatSlotType.BONUS &&
                FeatType.COMBAT !in featDef.types && FeatType.ITEM_CREATION !in featDef.types && FeatType.METAMAGIC !in featDef.types
            ) "A magus bonus feat must be a combat, item creation, or metamagic feat." else null
            val bloodragerBonusFeatDetail = if (
                level.classId == "bloodrager" && choice.slot == FeatSlotType.BONUS &&
                !com.grimlore.app.content.BloodragerBloodlines.isBloodlineBonusFeat(characterAtLevel, featId)
            ) {
                "A bloodrager bloodline bonus feat must be chosen from your bloodline's list."
            } else null
            val sorcererBonusFeatDetail = if (
                level.classId == "sorcerer" && choice.slot == FeatSlotType.BONUS &&
                !com.grimlore.app.content.SorcererBloodlines.isBloodlineBonusFeat(characterAtLevel, featId)
            ) {
                "A sorcerer bloodline bonus feat must be chosen from your bloodline's list."
            } else null
            val dragonDiscipleBonusFeatDetail = if (
                level.classId == "dragon_disciple" && choice.slot == FeatSlotType.BONUS &&
                !com.grimlore.app.content.SorcererBloodlines.isBloodlineBonusFeat(characterAtLevel, featId)
            ) {
                "A Dragon Disciple bloodline feat must be chosen from the draconic bloodline list."
            } else null
            val featDuplicateDetail = run {
                val choices = characterAtLevel.levels.flatMap { it.featChoices }.filter { it.featId == featId }
                val countedAdvancedTrainingChoices = if (
                    featId == "combat_advanced_weapon_training_combat" && isWeaponMasterAtPoint
                ) choices.filterNot { it.slot == FeatSlotType.BONUS } else choices
                val advancedTrainingLimit = when (featId) {
                    "combat_advanced_armor_training_combat" -> fighterLevelAtPoint / 3
                    "combat_advanced_weapon_training_combat" -> fighterLevelAtPoint / 5
                    else -> null
                }
                when {
                    advancedTrainingLimit != null && countedAdvancedTrainingChoices.size > advancedTrainingLimit ->
                        "${featDef.name} exceeds its once-per-${if (featId == "combat_advanced_armor_training_combat") 3 else 5}-fighter-level limit."
                    choices.size <= 1 -> null
                    !featDef.stacks -> "${featDef.name} cannot be selected more than once."
                    featId == WizardArcaneDiscoveries.ARCANE_BUILDER && choice.optionId != null &&
                        choices.count { it.optionId == choice.optionId } > 1 -> "Arcane Builder must select a different item category each time."
                    else -> null
                }
            }
            val loremasterSecret = level.selections.values.flatMap { it.keys }.singleOrNull {
                it == LOREMASTER_APPLICABLE_KNOWLEDGE_ID
            }
            val loremasterFeatDetail = when {
                choice.slot == FeatSlotType.LOREMASTER_APPLICABLE_KNOWLEDGE && loremasterSecret == null ->
                    "This feat slot requires the Applicable Knowledge Loremaster secret on the same level."
                else -> null
            }
            val detail = listOfNotNull(
                optionDetail, animalCompanionDetail, wizardBonusFeatDetail, fighterBonusFeatDetail,
                arcanistExploitFeatDetail, rogueTalentFeatDetail, magusBonusFeatDetail,
                bloodragerBonusFeatDetail, sorcererBonusFeatDetail, dragonDiscipleBonusFeatDetail,
                featDuplicateDetail, loremasterFeatDetail,
            )
                .takeIf { it.isNotEmpty() }
                ?.joinToString(" ")
            if (unmet.isEmpty() && detail == null) null else {
                FeatPrerequisiteViolation(level.level, featId, unmet, detail)
            }
        }
    }
    return ordinaryViolations + computeFighterFeatExchangeViolations(character, rules)
}

private fun Prerequisite.referencesFeat(featId: String): Boolean = when (this) {
    is Prerequisite.HasFeat -> this.featId == featId
    is Prerequisite.HasFeatOption -> this.featId == featId
    is Prerequisite.Not -> prerequisite.referencesFeat(featId)
    is Prerequisite.AnyOf -> options.any { it.referencesFeat(featId) }
    else -> false
}

private fun computeFighterFeatExchangeViolations(
    character: Character,
    rules: RulesDatabase,
): List<FeatPrerequisiteViolation> = character.levels.mapNotNull { level ->
    val exchange = level.fighterFeatExchange ?: return@mapNotNull null
    val fighterLevel = character.levels.count { it.level <= level.level && it.classId == "fighter" }
    val source = fighterFeatExchangeCandidates(character, level.level)
        .singleOrNull { it.originCharacterLevel == exchange.sourceCharacterLevel }
    val replacementId = exchange.replacementFeatId
    val replacement = replacementId?.let(rules.feats::get)
    val structuralDetail = when {
        level.classId != "fighter" || fighterLevel !in setOf(4, 8, 12, 16, 20) ->
            "A fighter feat exchange is only available at fighter levels 4, 8, 12, 16, and 20."
        source == null -> "Select a previously learned fighter bonus feat to exchange."
        replacementId == null -> "Select a replacement combat feat."
        replacement == null -> "The selected replacement feat does not exist."
        FeatType.COMBAT !in replacement.types -> "A fighter exchange replacement must be a combat feat."
        else -> null
    }
    if (structuralDetail != null) {
        return@mapNotNull FeatPrerequisiteViolation(
            level = level.level,
            featId = replacementId ?: source?.choice?.featId ?: "fighter_feat_exchange",
            unmetPrerequisites = emptyList(),
            detail = structuralDetail,
        )
    }

    replacement!!
    val characterAtLevel = characterThroughLevel(character, level.level)
    val sheetAtLevel = computeCharacterSheet(characterAtLevel, rules)
    val unmet = replacement.prerequisites.filterNot {
        checkPrerequisite(it, sheetAtLevel, characterAtLevel, level.level)
    }
    val optionDetail = replacement.selectionPoolId?.let { poolId ->
        val optionId = exchange.replacementOptionId
        val option = optionId?.let(rules.selectableOptions::get)
        when {
            optionId == null -> "Select an option for ${replacement.name}."
            option == null -> "Unknown option $optionId for ${replacement.name}."
            option.poolId != poolId -> "${option.name} is not a valid ${replacement.name} option."
            else -> null
        }
    }
    val oldFeatId = source!!.choice.featId!!
    val dependentFeat = effectiveFeatChoices(characterAtLevel).firstNotNullOfOrNull { choice ->
        val featId = choice.featId ?: return@firstNotNullOfOrNull null
        if (featId == replacementId) return@firstNotNullOfOrNull null
        rules.feats[featId]?.takeIf { feat ->
            feat.prerequisites.any { prerequisite ->
                prerequisite.referencesFeat(oldFeatId) &&
                    !checkPrerequisite(prerequisite, sheetAtLevel, characterAtLevel, level.level)
            }
        }
    }
    val dependencyDetail = dependentFeat?.let {
        "${rules.feats[oldFeatId]?.name ?: oldFeatId} cannot be exchanged because ${it.name} requires it."
    }
    val duplicateDetail = effectiveFeatChoices(characterAtLevel)
        .count { it.featId == replacementId }
        .takeIf { it > 1 && !replacement.stacks }
        ?.let { "${replacement.name} cannot be selected more than once." }
    val detail = listOfNotNull(optionDetail, dependencyDetail, duplicateDetail)
        .takeIf { it.isNotEmpty() }
        ?.joinToString(" ")

    if (unmet.isEmpty() && detail == null) null else {
        FeatPrerequisiteViolation(level.level, replacementId, unmet, detail)
    }
}

/** Mirrors [computeFeatPrerequisiteViolations], but mythic feats are gained per mythic tier
 * (1st/3rd/5th/7th/9th), not per character level, so each choice is checked against the
 * sheet at that tier rather than at a character level. */
fun computeMythicFeatPrerequisiteViolations(character: Character, rules: RulesDatabase): List<FeatPrerequisiteViolation> =
    character.mythicTiers.mapNotNull { tierChoice ->
        val featId = tierChoice.mythicFeatChoice ?: return@mapNotNull null
        val featDef = rules.feats[featId] ?: return@mapNotNull null
        val sheetAtTier = computeCharacterSheet(
            character.copy(mythicTiers = character.mythicTiers.filter { it.tier <= tierChoice.tier }),
            rules,
        )
        val unmet = featDef.prerequisites.filterNot {
            checkPrerequisite(it, sheetAtTier, character, character.levels.size)
        }
        val optionDetail = featDef.selectionPoolId?.let { poolId ->
            val optionId = tierChoice.mythicFeatOptionId
            val option = optionId?.let { rules.selectableOptions[it] }
            val customSkillOption = optionId
                ?.removePrefix("feat_skill_")
                ?.takeIf { skillId ->
                    poolId == "feat_skill_focus" && character.customSkills.any { it.id == skillId }
                }
            when {
                optionId == null -> "Select an option for ${featDef.name}."
                option == null && customSkillOption == null -> "Unknown option $optionId for ${featDef.name}."
                option != null && option.poolId != poolId -> "${option.name} is not a valid ${featDef.name} option."
                featId == "mythic_spell_focus" && effectiveFeatChoices(character)
                    .none { it.featId == "spell_focus" && it.optionId == optionId } ->
                    "Mythic Spell Focus must select a school already chosen for Spell Focus."
                featId == "mythic_skill_focus" && effectiveFeatChoices(character)
                    .none { it.featId == "skill_focus" && it.optionId == optionId } ->
                    "Mythic Skill Focus must select a skill already chosen for Skill Focus."
                featId == "mythic_weapon_focus" && effectiveFeatChoices(character)
                    .none { it.featId == "weapon_focus" && it.optionId == optionId } ->
                    "Mythic Weapon Focus must select the same weapon or weapon group already chosen for Weapon Focus."
                featId == "mythic_weapon_specialization" && effectiveFeatChoices(character)
                    .none { it.featId == "weapon_specialization" && it.optionId == optionId } ->
                    "Mythic Weapon Specialization must select the same weapon or weapon group already chosen for Weapon Specialization."
                else -> null
            }
        }
        if (unmet.isEmpty() && optionDetail == null) null else {
            FeatPrerequisiteViolation(tierChoice.tier, featId, unmet, optionDetail)
        }
    }

data class ClassPrerequisiteViolation(
    val level: Int,
    val classId: ClassId,
    val unmetPrerequisites: List<Prerequisite>,
)

/**
 * Checks each prestige class's entry [Prerequisite]s at the level it was first taken.
 * Only the hand-authored Core prestige classes have structured prerequisites; the
 * scraped ones carry their Requirements as free text in `prerequisiteNotes` instead
 * (see [com.grimlore.app.model.ClassDef.prerequisiteNotes]), so this never flags them —
 * that raw text is meant to be shown to the player directly, not checked here.
 */
fun computeClassPrerequisiteViolations(character: Character, rules: RulesDatabase): List<ClassPrerequisiteViolation> {
    val firstLevelPerClass = character.levels.groupBy { it.classId }.mapValues { (_, levels) -> levels.minBy { it.level } }
    return firstLevelPerClass.values.mapNotNull { level ->
        val classDef = rules.classes[level.classId] ?: return@mapNotNull null
        if (classDef.prerequisites.isEmpty()) return@mapNotNull null
        // Prestige requirements must be met before receiving BAB, saves, casting advancement, or
        // features from the first prestige level itself.
        val entryLevel = (level.level - 1).coerceAtLeast(0)
        val characterBeforeEntry = characterThroughLevel(character, entryLevel)
        val sheetBeforeEntry = computeCharacterSheet(characterBeforeEntry, rules)
        val unmet = classDef.prerequisites.filterNot {
            checkPrerequisite(it, sheetBeforeEntry, characterBeforeEntry, entryLevel, rules)
        }
        if (unmet.isEmpty()) null else ClassPrerequisiteViolation(level.level, level.classId, unmet)
    }
}

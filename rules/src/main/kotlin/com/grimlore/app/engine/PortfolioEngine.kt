package com.grimlore.app.engine

import com.grimlore.app.model.ActorRole
import com.grimlore.app.model.Ability
import com.grimlore.app.model.Character
import com.grimlore.app.model.CompanionProgressionSummary
import com.grimlore.app.model.EidolonBaseForm
import com.grimlore.app.content.EidolonBaseForms
import com.grimlore.app.model.PortfolioActorSheet
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.content.CoreCompanionChoices
import com.grimlore.app.content.WIZARD_FAMILIAR_OPTION_ID

fun Character.effectivePortfolioId(): String = portfolioId.ifBlank { id }

private data class CompanionLevelResolution(
    val level: Int,
    val contributions: Map<String, Int> = emptyMap(),
)

private fun activeFeaturesByClass(owner: Character, rules: RulesDatabase): Map<String, Set<String>> =
    owner.levels.groupBy { it.classId }.mapValues { (classId, levels) ->
        val classDef = rules.classes.getValue(classId)
        val archetypes = levels.minBy { it.level }.archetypeIds.mapNotNull(rules.archetypes::get)
        val removedEverywhere = archetypes.flatMap { it.removesFeaturesEverywhere }.toSet()
        val removedAtLevel = archetypes.flatMap { it.removesFeaturesAtLevel.entries }
            .groupBy({ it.key }, { it.value }).mapValues { (_, values) -> values.flatten().toSet() }
        val standard = classDef.classFeaturesByLevel.filterKeys { it <= levels.size }.flatMap { (level, features) ->
            features.filterNot { it in removedEverywhere || it in removedAtLevel[level].orEmpty() }
        }
        val added = archetypes.flatMap { it.addsFeaturesByLevel.filterKeys { level -> level <= levels.size }.values.flatten() }
        (standard + added).toSet()
    }

private fun animalCompanionLevel(owner: Character, rules: RulesDatabase): CompanionLevelResolution {
    fun ownerLevels(classId: String) = owner.levels.count { it.classId == classId }
    val selectedOptions = owner.levels.flatMap { it.selections.values }.flatMap { it.keys }.toSet()
    val featuresByClass = activeFeaturesByClass(owner, rules)
    val contributions = linkedMapOf<String, Int>()
    fun add(label: String, amount: Int) {
        if (amount > 0) contributions[label] = maxOf(contributions[label] ?: 0, amount)
    }

    val druidFeatures = featuresByClass["druid"].orEmpty()
    if ("druid_nature_bond" in druidFeatures && CoreCompanionChoices.DRUID_ANIMAL_COMPANION in selectedOptions) {
        add("Druid Nature Bond", ownerLevels("druid"))
    }
    val rangerFeatures = featuresByClass["ranger"].orEmpty()
    if ("ranger_hunters_bond" in rangerFeatures && CoreCompanionChoices.RANGER_ANIMAL_COMPANION in selectedOptions) {
        add("Ranger Hunter's Bond", ownerLevels("ranger") - 3)
    }
    // Ranger archetypes that explicitly replace Hunter's Bond with an animal companion remain
    // three levels behind unless their own future dedicated consumer says otherwise.
    if (rangerFeatures.any { "animal_companion" in it }) {
        add("Ranger archetype companion", ownerLevels("ranger") - 3)
    }

    val hunterFeatures = featuresByClass["hunter"].orEmpty()
    if (hunterFeatures.any { it == "hunter_animal_companion" || "animal_companion" in it || it.endsWith("pack_bond") }) {
        add("Hunter animal companion", ownerLevels("hunter"))
    }
    if ("domain_animal" in selectedOptions) {
        add("Cleric Animal domain", ownerLevels("cleric") - 3)
        add("Inquisitor Animal domain", ownerLevels("inquisitor") - 3)
    }
    if ("oracle_revelation_nature_bonded_mount" in selectedOptions) {
        add("Oracle Bonded Mount", ownerLevels("oracle"))
    }
    if ("cavalier_mount" in featuresByClass["cavalier"].orEmpty()) add("Cavalier Mount", ownerLevels("cavalier"))
    if ("samurai_mount" in featuresByClass["samurai"].orEmpty()) add("Samurai Mount", ownerLevels("samurai"))
    if ("paladin_divine_bond" in featuresByClass["paladin"].orEmpty() && CoreCompanionChoices.PALADIN_MOUNT in selectedOptions) {
        add("Paladin Divine Mount", ownerLevels("paladin"))
    }

    // Imported archetypes use stable `*_animal_companion` feature ids. Apply their owning class
    // level once per class and let explicit base-class rules above win rather than double-count.
    featuresByClass.forEach { (classId, features) ->
        if (classId !in setOf("druid", "ranger", "hunter") && features.any {
                "animal_companion" in it && "raise_animal_companion" !in it
            }
        ) add("${rules.classes[classId]?.name ?: classId} animal companion", ownerLevels(classId))
    }

    val selectedFeatIds = owner.levels.flatMap { it.featChoices }.mapNotNull { it.featId }.toSet()
    if ("general_animal_ally" in selectedFeatIds) add("Animal Ally", owner.levels.size - 3)

    return CompanionLevelResolution(
        level = contributions.values.sum().coerceAtMost(owner.levels.size),
        contributions = contributions,
    )
}

/** Returns the configured rules sources that prove this character owns an animal companion. */
fun animalCompanionSourceContributions(owner: Character, rules: RulesDatabase): Map<String, Int> =
    animalCompanionLevel(owner, rules).contributions

private fun effectiveCompanionLevel(actor: Character, owner: Character, rules: RulesDatabase): CompanionLevelResolution {
    actor.companionState?.effectiveLevelOverride?.let {
        val level = it.coerceAtLeast(0)
        return CompanionLevelResolution(level, mapOf("Explicit effective-level override" to level))
    }
    fun ownerLevels(classId: String) = owner.levels.count { it.classId == classId }
    val selectedOptions = owner.levels.flatMap { it.selections.values }.flatMap { it.keys }.toSet()
    return when (actor.actorRole) {
        ActorRole.FAMILIAR -> familiarLevel(owner, rules)
        ActorRole.ANIMAL_COMPANION -> animalCompanionLevel(owner, rules)
        ActorRole.EIDOLON -> {
            // Only a retained standard eidolon feature advances a standard linked eidolon.
            // Archetypes such as Synthesist, Master Summoner, and Broodmaster replace that actor
            // with a different mechanic and must not silently keep full standard progression.
            val featuresByClass = activeFeaturesByClass(owner, rules)
            val classicFeatures = featuresByClass["summoner"].orEmpty()
            val classicLevel = ownerLevels("summoner")
            val classic = when {
                SummonerEngine.FEATURE_EIDOLON in classicFeatures -> classicLevel
                SummonerEngine.FEATURE_MASTER_LESSER_EIDOLON in classicFeatures && classicLevel > 0 ->
                    (classicLevel / 2).coerceAtLeast(1)
                else -> 0
            }
            val unchainedId = com.grimlore.app.content.UnchainedClasses.SUMMONER_ID
            val unchained = ownerLevels(unchainedId).takeIf {
                SummonerEngine.U_FEATURE_EIDOLON in featuresByClass[unchainedId].orEmpty()
            } ?: 0
            val level = maxOf(classic, unchained)
            val contributions = buildMap {
                if (classic > 0) put(
                    if (SummonerEngine.FEATURE_MASTER_LESSER_EIDOLON in classicFeatures) {
                        "Master Summoner lesser eidolon"
                    } else {
                        "Summoner eidolon"
                    },
                    classic,
                )
                if (unchained > 0) put("Summoner (Unchained) eidolon", unchained)
            }
            CompanionLevelResolution(level = level, contributions = contributions)
        }
        ActorRole.PHANTOM -> phantomLevel(owner, rules)
        ActorRole.COHORT -> CompanionLevelResolution(
            level = owner.levels.size,
            contributions = mapOf("Leadership cohort" to owner.levels.size),
        )
        ActorRole.PLAYER_CHARACTER, ActorRole.OTHER -> CompanionLevelResolution(0)
    }
}

/** Spiritualist phantom effective level = spiritualist class levels (if phantom feature retained). */
private fun phantomLevel(owner: Character, rules: RulesDatabase): CompanionLevelResolution {
    val level = owner.levels.count { it.classId == "spiritualist" }
    if (level <= 0) return CompanionLevelResolution(0)
    if (!PhantomProgressionEngine.hasPhantomFeature(owner, rules)) {
        return CompanionLevelResolution(0)
    }
    return CompanionLevelResolution(
        level = level,
        contributions = mapOf("Spiritualist Phantom" to level),
    )
}

/** Public for creation gates / portfolio UI. */
fun phantomSourceContributions(owner: Character, rules: RulesDatabase): Map<String, Int> =
    phantomLevel(owner, rules).contributions

fun canCreatePhantomFor(
    owner: Character,
    rules: RulesDatabase,
    effectiveLevelOverride: Int? = null,
): Boolean = effectiveLevelOverride != null || phantomSourceContributions(owner, rules).isNotEmpty()

private fun familiarLevel(owner: Character, rules: RulesDatabase): CompanionLevelResolution {
    fun ownerLevels(classId: String) = owner.levels.count { it.classId == classId }
    val selectedOptions = owner.levels.flatMap { it.selections.values }.flatMap { it.keys }.toSet()
    val featuresByClass = activeFeaturesByClass(owner, rules)
    val contributions = linkedMapOf<String, Int>()
    fun add(label: String, amount: Int) {
        if (amount > 0) contributions[label] = maxOf(contributions[label] ?: 0, amount)
    }

    if (
        WIZARD_FAMILIAR_OPTION_ID in selectedOptions &&
        "wizard_arcane_bond" in featuresByClass["wizard"].orEmpty()
    ) add("Wizard Arcane Bond", ownerLevels("wizard"))
    if (
        owner.sorcererArcaneBondOptionId() == WIZARD_FAMILIAR_OPTION_ID &&
        com.grimlore.app.content.SorcererBloodlines.hasArcaneBloodline(owner)
    ) add("Sorcerer Arcane Bloodline", ownerLevels("sorcerer"))
    if ("witch_witchs_familiar" in featuresByClass["witch"].orEmpty()) add("Witch's Familiar", ownerLevels("witch"))
    if (ShamanEngine.FEATURE_SPIRIT_ANIMAL in featuresByClass["shaman"].orEmpty()) {
        add("Shaman Spirit Animal", ownerLevels("shaman"))
    }
    if (com.grimlore.app.content.ArcanistExploits.FAMILIAR in com.grimlore.app.content.selectedArcanistExploitIds(owner)) {
        add("Arcanist Familiar exploit", ownerLevels("arcanist"))
    }
    if ("magus_arcana_familiar" in selectedOptions) add("Magus Familiar arcana", ownerLevels("magus"))

    // Imported archetypes retain stable feature ids. Avoid the unrelated word "familiarity".
    featuresByClass.forEach { (classId, features) ->
        if (features.any { feature ->
                "familiar" in feature && "familiarity" !in feature &&
                    feature !in setOf("wizard_arcane_bond", "witch_witchs_familiar")
            }
        ) add("${rules.classes[classId]?.name ?: classId} familiar feature", ownerLevels(classId))
    }
    return CompanionLevelResolution(
        level = contributions.values.sum().coerceAtMost(owner.levels.size),
        contributions = contributions,
    )
}

fun familiarSourceContributions(owner: Character, rules: RulesDatabase): Map<String, Int> =
    familiarLevel(owner, rules).contributions

/** Single authority for both the Android creation gate and portfolio progression validation. */
fun canCreateFamiliarFor(
    owner: Character,
    rules: RulesDatabase,
    effectiveLevelOverride: Int? = null,
): Boolean = effectiveLevelOverride != null || familiarSourceContributions(owner, rules).isNotEmpty()

private fun inheritedSkillRanks(character: Character): Map<String, Int> = character.levels
    .flatMap { level -> level.skillRanks.entries + level.backgroundSkillRanks.entries }
    .groupingBy { it.key }
    .fold(0) { total, entry -> total + entry.value }

private fun saveForLevel(quality: SaveQuality, levels: Int): Int = when (quality) {
    SaveQuality.GOOD -> 2 + levels / 2
    SaveQuality.POOR -> levels / 3
}

private fun ownerBaseSaves(owner: Character, rules: RulesDatabase): Map<SavingThrow, Int> =
    SavingThrow.entries.associateWith { save ->
        owner.levels.groupBy { it.classId }.entries.sumOf { (classId, levels) ->
            val classDef = rules.classes.getValue(classId)
            classDef.savesByLevel[levels.size]?.get(save)
                ?: saveForLevel(classDef.saveProgression.getValue(save), levels.size)
        }
    }

private val EIDOLON_EVOLUTION_POINTS = listOf(
    0, 3, 4, 5, 7, 8, 9, 10, 11, 13, 14, 15, 16, 17, 19, 20, 21, 22, 23, 25, 26,
)

// Indexed by effective class level. These deliberately mirror the PF1 tables instead of
// approximating them: several progressions have irregular plateaus around levels 2-4 and 9.
private val ANIMAL_COMPANION_HD = listOf(0, 2, 3, 3, 4, 5, 6, 6, 7, 8, 9, 9, 10, 11, 12, 12, 13, 14, 15, 15, 16)
private val ANIMAL_COMPANION_ARMOR = listOf(0, 0, 0, 2, 2, 2, 4, 4, 4, 6, 6, 6, 8, 8, 8, 10, 10, 10, 12, 12, 12)
private val ANIMAL_COMPANION_ABILITY = listOf(0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6)
private val ANIMAL_COMPANION_TRICKS = listOf(0, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 7)
private val EIDOLON_ARMOR = listOf(0, 0, 2, 2, 2, 4, 4, 6, 6, 6, 8, 8, 10, 10, 10, 12, 12, 14, 14, 14, 16)
private val EIDOLON_ABILITY = listOf(0, 0, 1, 1, 1, 2, 2, 3, 3, 3, 4, 4, 5, 5, 5, 6, 6, 7, 7, 7, 8)
private val EIDOLON_MAX_ATTACKS = listOf(0, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7)

private fun tableValue(table: List<Int>, level: Int): Int = table[level.coerceIn(0, 20)]

fun computeCompanionProgression(
    actor: Character,
    owner: Character,
    rules: RulesDatabase,
): CompanionProgressionSummary? {
    val levelResolution = effectiveCompanionLevel(actor, owner, rules)
    val level = levelResolution.level
    return when (actor.actorRole) {
        ActorRole.PLAYER_CHARACTER, ActorRole.OTHER -> null
        ActorRole.FAMILIAR -> {
            val ownerSheet = computeCharacterSheet(owner, rules)
            val species = actor.companionState?.familiarSpeciesId?.let(rules.familiarSpecies::get)
            val speciesLegal = species != null && isFamiliarSpeciesLegalFor(owner, ownerSheet, species)
            val masterBaseSaves = ownerBaseSaves(owner, rules)
            val standardNativeSaves = mapOf(
                SavingThrow.FORTITUDE to 2,
                SavingThrow.REFLEX to 2,
                SavingThrow.WILL to 0,
            )
            val nativeBaseSaves = SavingThrow.entries.associateWith { save ->
                actor.companionState?.familiarNativeBaseSavingThrows?.get(save)
                    ?: standardNativeSaves.getValue(save)
            }
            val betterBaseSaves = SavingThrow.entries.associateWith { save ->
                maxOf(nativeBaseSaves.getValue(save), masterBaseSaves.getValue(save))
            }
            CompanionProgressionSummary(
                role = actor.actorRole,
                effectiveLevel = level,
                baseAttackBonus = ownerSheet.baseAttackBonus,
                baseSavingThrows = betterBaseSaves,
                naturalArmorBonus = species?.naturalArmorBonus.orZero() + if (level == 0) 0 else 1 + (level - 1) / 2,
                hitPointsOverride = (ownerSheet.hitPoints + (species?.masterHitPointBonus ?: 0)) / 2,
                intelligenceScore = if (level == 0) null else 5 + (level + 1) / 2,
                familiarSpeciesId = species?.id,
                familiarSpeciesName = species?.name,
                movementSpeeds = species?.movementSpeeds.orEmpty(),
                specialAbilities = familiarTableAbilities(
                    level,
                    species?.animalKind,
                    species?.gainsSpeakWithAnimalsOfItsKind != false,
                ) + species?.specialQualities.orEmpty(),
                hasImprovedEvasion = level >= 1,
                sourceContributions = levelResolution.contributions,
                ownershipValid = levelResolution.contributions.isNotEmpty() && speciesLegal,
                nativeBaseSavingThrows = nativeBaseSaves,
                masterBaseSavingThrows = masterBaseSaves,
                nativeSkillRanks = species?.skillRanks.orEmpty(),
                inheritedMasterSkillRanks = inheritedSkillRanks(owner),
                hasAlertness = level >= 1,
                hasShareSpells = level >= 1,
                hasEmpathicLink = level >= 1,
                hasDeliverTouchSpells = level >= 3,
                hasSpeakWithMaster = level >= 5,
                hasSpeakWithAnimalsOfItsKind = level >= 7 && species?.gainsSpeakWithAnimalsOfItsKind != false,
                spellResistance = (level + 5).takeIf { level >= 11 },
                scryUsesPerDay = if (level >= 13) 1 else 0,
            )
        }
        ActorRole.ANIMAL_COMPANION -> {
            val hitDice = tableValue(ANIMAL_COMPANION_HD, level)
            val abilityBonus = tableValue(ANIMAL_COMPANION_ABILITY, level)
            val species = resolveAnimalCompanionSpecies(actor, level, rules)
            val abilityIncreaseHitDice = (4..hitDice step 4).toList()
            val selectedAbilityIncreases = actor.companionState?.animalCompanionAbilityIncreases.orEmpty()
                .filterKeys { it in abilityIncreaseHitDice }
                .values
                .groupingBy { it }
                .eachCount()
            val progressionAbilityModifiers = buildMap {
                put(Ability.STR, abilityBonus)
                put(Ability.DEX, abilityBonus)
                species?.abilityModifiers.orEmpty().forEach { (ability, amount) ->
                    put(ability, getOrDefault(ability, 0) + amount)
                }
                selectedAbilityIncreases.forEach { (ability, amount) ->
                    put(ability, getOrDefault(ability, 0) + amount)
                }
            }
            val intelligence = actor.baseAbilityScores[Ability.INT] +
                progressionAbilityModifiers.getOrDefault(Ability.INT, 0)
            val skillRanksPerHitDie = maxOf(1, 2 + (intelligence - 10) / 2)
            CompanionProgressionSummary(
                role = actor.actorRole,
                effectiveLevel = level,
                hitDice = hitDice,
                intelligenceScore = intelligence,
                baseAttackBonus = hitDice * 3 / 4,
                baseSavingThrows = mapOf(
                    SavingThrow.FORTITUDE to saveForLevel(SaveQuality.GOOD, hitDice),
                    SavingThrow.REFLEX to saveForLevel(SaveQuality.GOOD, hitDice),
                    SavingThrow.WILL to saveForLevel(SaveQuality.POOR, hitDice),
                ),
                naturalArmorBonus = tableValue(ANIMAL_COMPANION_ARMOR, level) +
                    (species?.naturalArmorBonus ?: 0),
                abilityModifiers = progressionAbilityModifiers,
                bonusTricks = tableValue(ANIMAL_COMPANION_TRICKS, level),
                skillRanksAvailable = hitDice * skillRanksPerHitDie,
                featSlots = (hitDice + 1) / 2,
                abilityIncreaseHitDice = abilityIncreaseHitDice,
                animalCompanionSpeciesId = species?.definition?.id,
                animalCompanionSpeciesName = species?.definition?.name,
                movementSpeeds = species?.movementSpeeds.orEmpty(),
                specialAbilities = (species?.specialAbilities.orEmpty() + animalCompanionTableAbilities(level)).distinct(),
                hasEvasion = level >= 3,
                hasDevotion = level >= 6,
                hasMultiattack = level >= 9,
                hasImprovedEvasion = level >= 15,
                sourceContributions = levelResolution.contributions,
                ownershipValid = levelResolution.contributions.isNotEmpty(),
            )
        }
        ActorRole.EIDOLON -> {
            val hitDice = (level * 3 + 3) / 4
            val baseForm = EidolonBaseForms.definition(actor.companionState?.eidolonBaseForm)
            val evolutionPool = EIDOLON_EVOLUTION_POINTS.getOrElse(level.coerceAtMost(20)) { 0 }
            val maximumNaturalAttacks = tableValue(EIDOLON_MAX_ATTACKS, level)
            val evolutions = resolveEidolonEvolutions(actor, level, evolutionPool, maximumNaturalAttacks, rules)
            val abilityIncreaseLevels = EIDOLON_ABILITY_INCREASE_LEVELS.filter { it <= level }
            val selectedAbilityIncreases = actor.companionState?.eidolonAbilityIncreases.orEmpty()
                .filterKeys { it in abilityIncreaseLevels }
                .values.groupingBy { it }.eachCount()
            val progressionAbilityModifiers = buildMap {
                put(Ability.STR, tableValue(EIDOLON_ABILITY, level))
                put(Ability.DEX, tableValue(EIDOLON_ABILITY, level))
                evolutions.abilityModifiers.forEach { (ability, amount) ->
                    put(ability, getOrDefault(ability, 0) + amount)
                }
                selectedAbilityIncreases.forEach { (ability, amount) ->
                    put(ability, getOrDefault(ability, 0) + amount)
                }
            }
            val intelligence = actor.baseAbilityScores[Ability.INT] +
                progressionAbilityModifiers.getOrDefault(Ability.INT, 0)
            val skillRanksAvailable = hitDice * maxOf(1, 6 + Math.floorDiv(intelligence - 10, 2))
            val buildViolations = eidolonBuildViolations(actor, owner, level, hitDice, skillRanksAvailable, rules)
            CompanionProgressionSummary(
                role = actor.actorRole,
                effectiveLevel = level,
                hitDice = hitDice,
                baseAttackBonus = hitDice,
                baseSavingThrows = SavingThrow.entries.associateWith { save ->
                    saveForLevel(if (save in baseForm.goodSaves) SaveQuality.GOOD else SaveQuality.POOR, hitDice)
                },
                naturalArmorBonus = tableValue(EIDOLON_ARMOR, level) + evolutions.naturalArmorBonus,
                abilityModifiers = progressionAbilityModifiers,
                intelligenceScore = intelligence,
                skillRanksAvailable = skillRanksAvailable,
                featSlots = eidolonFeatSlotHitDice(hitDice).size,
                abilityIncreaseLevels = abilityIncreaseLevels,
                evolutionPool = evolutionPool,
                eidolonBaseForm = baseForm.form,
                freeEvolutionIds = baseForm.freeEvolutionIds,
                naturalAttacks = evolutions.naturalAttacks,
                effectiveSize = evolutions.size,
                evolutionPointsSpent = evolutions.budget.spent,
                evolutionViolations = evolutions.budget.violations,
                evolutionModifiers = evolutions.modifiers,
                buildViolations = buildViolations,
                movementSpeeds = evolutions.movementSpeeds,
                specialAbilities = listOf(
                    "Free evolutions: ${baseForm.freeEvolutionIds.joinToString { it.replace('_', ' ') }}",
                ) + eidolonTableAbilities(level) + evolutions.specialAbilities,
                maximumNaturalAttacks = maximumNaturalAttacks,
                spellResistance = evolutions.spellResistance,
                hasEvasion = level >= 2,
                hasDevotion = level >= 6,
                hasMultiattack = level >= 9,
                hasImprovedEvasion = level >= 14,
                darkvisionRangeFeet = 60.takeIf { level >= 1 },
                hasLink = level >= 1,
                hasShareSpells = level >= 1,
            )
        }
        ActorRole.PHANTOM -> computePhantomProgression(actor, owner, rules)
        ActorRole.COHORT -> CompanionProgressionSummary(
            role = actor.actorRole,
            effectiveLevel = level,
            maximumCohortLevel = (owner.levels.size - 2).coerceAtLeast(1),
        )
    }
}

private fun Int?.orZero(): Int = this ?: 0

private fun eidolonTableAbilities(level: Int): List<String> = buildList {
    if (level >= 1) addAll(listOf(
        "Darkvision 60 ft.",
        "Link: communicate mentally with the Summoner at any distance on the same plane; magic-item slots are shared.",
        "Share Spells: the Summoner may cast eligible personal spells on the eidolon as touch spells and may affect its outsider type.",
    ))
    if (level >= 2) add("Evasion: a successful Reflex save against a half-damage effect negates the damage.")
    if (level >= 6) add("Devotion: +4 morale on Will saves against enchantment spells and effects.")
    if (level >= 9) add("Multiattack: gain Multiattack with 3 or more natural attacks; otherwise gain a second natural attack at -5.")
    if (level >= 14) add("Improved Evasion: a failed Reflex save against a half-damage effect deals only half damage.")
}

private fun familiarTableAbilities(
    level: Int,
    animalKind: String?,
    gainsSpeakWithAnimalsOfItsKind: Boolean = true,
): List<String> = buildList {
    if (level >= 1) addAll(listOf(
        "Alertness: while within arm's reach, the master gains Alertness.",
        "Improved Evasion: no Reflex-save damage on success and half damage on failure.",
        "Share Spells: the master may cast a personal spell on the familiar as a touch spell and may affect it despite its magical-beast type.",
        "Empathic Link: communicates general emotions within 1 mile; the master shares its connection to known items and places.",
    ))
    if (level >= 3) add("Deliver Touch Spells: while in contact at casting, designate the familiar to hold and deliver the master's touch spell.")
    if (level >= 5) add("Speak with Master: the pair communicate verbally in a private common language.")
    if (level >= 7 && gainsSpeakWithAnimalsOfItsKind) add("Speak with Animals of Its Kind: communicates with ${animalKind ?: "animals of its kind"}, limited by their Intelligence.")
    if (level >= 11) add("Spell Resistance ${level + 5}: another caster must equal or exceed this value with a caster-level check.")
    if (level >= 13) add("Scry on Familiar: the master may scry on this familiar once per day as the scrying spell.")
}

private fun animalCompanionTableAbilities(level: Int): List<String> = buildList {
    if (level >= 1) addAll(listOf("Link", "Share Spells"))
    if (level >= 3) add("Evasion")
    if (level >= 6) add("Devotion")
    if (level >= 9) add("Multiattack")
    if (level >= 15) add("Improved Evasion")
}

fun computePortfolioSheets(
    actors: Collection<Character>,
    rules: RulesDatabase,
): Map<String, PortfolioActorSheet> {
    val actorsById = actors.associateBy { it.id }
    return actors.associate { actor ->
        val owner = actor.companionState?.ownerActorId?.let(actorsById::get)
        val progression = owner?.let { computeCompanionProgression(actor, it, rules) }
        actor.id to PortfolioActorSheet(
            actor = actor,
            sheet = computeCharacterSheet(actor, rules, actors),
            progression = progression,
        )
    }
}

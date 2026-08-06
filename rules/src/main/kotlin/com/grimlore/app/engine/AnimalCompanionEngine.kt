package com.grimlore.app.engine

import com.grimlore.app.content.usesElephantInTheRoomRules
import com.grimlore.app.model.Ability
import com.grimlore.app.model.ActorRole
import com.grimlore.app.model.AnimalCompanionAdvancementChoice
import com.grimlore.app.model.AnimalCompanionSpeciesDef
import com.grimlore.app.model.Character
import com.grimlore.app.model.MovementMode
import com.grimlore.app.model.RaceDef
import com.grimlore.app.model.ResolvedAnimalCompanionSpecies
import com.grimlore.app.model.RulesDatabase

val ANIMAL_COMPANION_SKILL_IDS: Set<String> = setOf(
    "acrobatics", "climb", "escape_artist", "fly", "intimidate",
    "perception", "stealth", "survival", "swim",
)

val ANIMAL_COMPANION_CLASS_SKILL_IDS: Set<String> = setOf(
    "acrobatics", "climb", "fly", "perception", "stealth", "swim",
)

val CORE_ANIMAL_COMPANION_FEAT_NAMES: Set<String> = setOf(
    "Acrobatic", "Agile Maneuvers", "Armor Proficiency (Light)",
    "Armor Proficiency (Medium)", "Armor Proficiency (Heavy)", "Athletic",
    "Blind-Fight", "Combat Reflexes", "Diehard", "Dodge", "Endurance",
    "Great Fortitude", "Improved Bull Rush", "Improved Initiative",
    "Improved Natural Armor", "Improved Natural Attack", "Improved Overrun",
    "Intimidating Prowess", "Iron Will", "Lightning Reflexes", "Mobility",
    "Power Attack", "Run", "Skill Focus", "Spring Attack", "Stealthy",
    "Toughness", "Weapon Finesse", "Weapon Focus",
)

fun animalCompanionFeatSlotHitDice(hitDice: Int): List<Int> =
    if (hitDice <= 0) emptyList() else (1..hitDice step 2).toList()

fun animalCompanionLegalSkillIds(intelligence: Int, rules: RulesDatabase): Set<String> =
    if (intelligence >= 3) rules.skills.keys else ANIMAL_COMPANION_SKILL_IDS

fun animalCompanionLegalFeatNames(intelligence: Int, rules: RulesDatabase): Set<String>? = when {
    intelligence >= 3 -> null
    rules.usesElephantInTheRoomRules() -> com.grimlore.app.content.ElephantInTheRoomErrata.animalCompanionFeatNames
    else -> CORE_ANIMAL_COMPANION_FEAT_NAMES
}

internal fun activeAnimalCompanionFeatChoices(
    actor: Character,
    progression: com.grimlore.app.model.CompanionProgressionSummary?,
    rules: RulesDatabase,
): List<com.grimlore.app.model.AnimalCompanionFeatChoice> {
    if (progression?.role != ActorRole.ANIMAL_COMPANION) return emptyList()
    val hitDice = progression.hitDice ?: return emptyList()
    val legalSlots = animalCompanionFeatSlotHitDice(hitDice).toSet()
    val legalNames = animalCompanionLegalFeatNames(
        progression.intelligenceScore ?: actor.baseAbilityScores[Ability.INT],
        rules,
    )
    return actor.companionState?.animalCompanionFeatChoices.orEmpty().filter { choice ->
        choice.hitDie in legalSlots && choice.featId?.let(rules.feats::get)?.let { feat ->
            legalNames == null || feat.name in legalNames
        } == true
    }
}

fun resolveAnimalCompanionSpecies(
    actor: Character,
    effectiveLevel: Int,
    rules: RulesDatabase,
): ResolvedAnimalCompanionSpecies? {
    if (actor.actorRole != ActorRole.ANIMAL_COMPANION) return null
    val id = actor.companionState?.animalCompanionSpeciesId ?: return null
    val definition = rules.animalCompanionSpecies[id] ?: return null
    val choice = actor.companionState?.animalCompanionAdvancementChoice
        ?: AnimalCompanionAdvancementChoice.STANDARD
    val advancementReached = definition.advancement?.let { effectiveLevel >= it.level } == true
    val advancement = definition.advancement?.takeIf {
        advancementReached && choice == AnimalCompanionAdvancementChoice.STANDARD
    }
    val alternateAbilityModifiers = if (
        advancementReached && choice == AnimalCompanionAdvancementChoice.DEXTERITY_AND_CONSTITUTION
    ) mapOf(Ability.DEX to 2, Ability.CON to 2) else emptyMap()
    return ResolvedAnimalCompanionSpecies(
        definition = definition,
        advancementChoice = choice,
        advancementApplied = advancementReached,
        size = advancement?.size ?: definition.startingSize,
        movementSpeeds = definition.movementSpeeds + advancement?.movementSpeeds.orEmpty(),
        naturalArmorBonus = definition.naturalArmorBonus + (advancement?.naturalArmorBonus ?: 0),
        abilityModifiers = advancement?.abilityModifiers.orEmpty() + alternateAbilityModifiers,
        naturalAttacks = advancement?.naturalAttacks?.takeIf { it.isNotEmpty() } ?: definition.naturalAttacks,
        specialAbilities = (definition.specialAbilities + advancement?.specialAbilities.orEmpty()).distinct(),
    )
}

/** A rules-only race facade keeps the established sheet pipeline reusable without exposing
 * companion species in player-race pickers or leaking human/dwarf traits onto animals. */
fun ResolvedAnimalCompanionSpecies.asRaceDef(): RaceDef = RaceDef(
    id = "companion_species:${definition.id}",
    name = definition.name,
    size = size,
    baseSpeed = movementSpeeds[MovementMode.LAND] ?: 0,
    standardTraits = emptyList(),
    naturalAttacks = naturalAttacks,
)

fun AnimalCompanionSpeciesDef.startingAbilityScores() = com.grimlore.app.model.AbilityScores(
    Ability.entries.associateWith { ability -> abilityScores[ability] ?: 0 },
)

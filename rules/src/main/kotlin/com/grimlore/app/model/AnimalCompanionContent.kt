package com.grimlore.app.model

import kotlinx.serialization.Serializable

typealias AnimalCompanionSpeciesId = String

@Serializable
enum class CompanionCreatureType { ANIMAL, MAGICAL_BEAST, PLANT, VERMIN, OTHER }

@Serializable
enum class MovementMode { LAND, BURROW, CLIMB, FLY, SWIM }

@Serializable
data class AnimalCompanionAdvancementDef(
    val level: Int,
    val size: Size? = null,
    val movementSpeeds: Map<MovementMode, Int> = emptyMap(),
    val naturalArmorBonus: Int = 0,
    val abilityModifiers: Map<Ability, Int> = emptyMap(),
    val naturalAttacks: List<NaturalAttackDef> = emptyList(),
    val specialAbilities: List<String> = emptyList(),
    val rulesText: String = "",
)

/** One published companion option. This is deliberately separate from [RaceDef]: companions
 * retain the animal-companion progression table and never inherit player-race traits. */
@Serializable
data class AnimalCompanionSpeciesDef(
    val id: AnimalCompanionSpeciesId,
    val name: String,
    val creatureType: CompanionCreatureType,
    val source: String,
    val startingSize: Size,
    val movementSpeeds: Map<MovementMode, Int>,
    val naturalArmorBonus: Int,
    val abilityScores: Map<Ability, Int>,
    val naturalAttacks: List<NaturalAttackDef>,
    val specialAbilities: List<String> = emptyList(),
    val advancement: AnimalCompanionAdvancementDef? = null,
    val rulesText: String = "",
)

data class ResolvedAnimalCompanionSpecies(
    val definition: AnimalCompanionSpeciesDef,
    val advancementChoice: AnimalCompanionAdvancementChoice,
    val advancementApplied: Boolean,
    val size: Size,
    val movementSpeeds: Map<MovementMode, Int>,
    val naturalArmorBonus: Int,
    val abilityModifiers: Map<Ability, Int>,
    val naturalAttacks: List<NaturalAttackDef>,
    val specialAbilities: List<String>,
)

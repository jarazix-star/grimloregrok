package com.grimlore.app.model

import kotlinx.serialization.Serializable

typealias FamiliarSpeciesId = String

/** The Bestiary statistics retained by a Core familiar after it becomes a magical beast. */
@Serializable
data class FamiliarSpeciesDef(
    val id: FamiliarSpeciesId,
    val name: String,
    val source: String,
    val size: Size,
    val movementSpeeds: Map<MovementMode, Int>,
    val naturalArmorBonus: Int = 0,
    val abilityScores: Map<Ability, Int>,
    val naturalAttacks: List<NaturalAttackDef> = emptyList(),
    /** Actual ranks from the normal animal. Familiar class-skill handling is applied later. */
    val skillRanks: Map<SkillId, Int> = emptyMap(),
    /** Racial, maneuverability, and retained-feat bonuses not represented by ranks/ability. */
    val skillModifiers: Map<SkillId, Int> = emptyMap(),
    val retainedFeatIds: Set<FeatId> = emptySet(),
    val specialQualities: List<String> = emptyList(),
    val animalKind: String,
    val masterBenefit: String,
    val masterModifiers: List<StatModifier> = emptyList(),
    val masterHitPointBonus: Int = 0,
    val canSpeakOneMasterLanguage: Boolean = false,
    /** Core Improved Familiar table metadata. Ordinary familiars leave these defaults untouched. */
    val requiresImprovedFamiliar: Boolean = false,
    /** Null means "any alignment". Otherwise the master must be within one step on both axes. */
    val alignment: Alignment? = null,
    val minimumArcaneCasterLevel: Int = 0,
    val creatureType: String = "animal",
    /** Non-animal improved familiars never gain Speak with Animals of Its Kind. */
    val gainsSpeakWithAnimalsOfItsKind: Boolean = true,
    /** Extra acquisition condition that cannot be reduced to character-sheet arithmetic. */
    val acquisitionRequirement: String = "",
    /** Native resistances and similar machine-readable creature defenses. */
    val nativeModifiers: List<StatModifier> = emptyList(),
)

fun FamiliarSpeciesDef.startingAbilityScores() = AbilityScores(
    Ability.entries.associateWith { ability -> abilityScores[ability] ?: 0 },
)

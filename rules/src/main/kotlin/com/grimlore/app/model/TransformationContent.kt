package com.grimlore.app.model

import kotlinx.serialization.Serializable

@Serializable
enum class NaturalAttackKind { BITE, CLAW, GORE, HOOF, SLAM, STING, TAIL, TENTACLE, WING, OTHER }

@Serializable
enum class NaturalAttackRole { PRIMARY, SECONDARY }

/** One attack line granted by a race, template, or assumed form. */
@Serializable
data class NaturalAttackDef(
    val id: String,
    val name: String,
    val kind: NaturalAttackKind,
    val count: Int = 1,
    val role: NaturalAttackRole = NaturalAttackRole.PRIMARY,
    val damageBySize: Map<Size, String>,
    val damageTypes: Set<String> = emptySet(),
    val attackBonus: Int = 0,
    val damageBonus: Int = 0,
    /** Grab, trip, poison, bleed, and similar rider text retained for live-play display. */
    val notes: String = "",
    // Primary natural attacks normally add full Strength; secondary attacks add half.
    val strengthMultiplier: Double = if (role == NaturalAttackRole.PRIMARY) 1.0 else 0.5,
)

@Serializable
data class CreatureTemplateDef(
    val id: CreatureTemplateId,
    val name: String,
    val description: String = "",
    val sizeChangeSteps: Int = 0,
    val abilityModifiers: Map<Ability, Int> = emptyMap(),
    val naturalArmorBonus: Int = 0,
    val speedModifier: Int = 0,
    val modifiers: List<StatModifier> = emptyList(),
    val grantedNaturalAttacks: List<NaturalAttackDef> = emptyList(),
)

@Serializable
enum class TransformationKind { POLYMORPH, SHAPECHANGE, SIZE_CHANGE, OTHER }

/** A reusable legal form. One active form replaces any previous polymorph form. */
@Serializable
data class TransformationDef(
    val id: TransformationId,
    val name: String,
    val source: String = "",
    val description: String = "",
    val kind: TransformationKind = TransformationKind.POLYMORPH,
    val targetSize: Size? = null,
    val sizeChangeSteps: Int = 0,
    val abilityModifiers: Map<Ability, Int> = emptyMap(),
    val naturalArmorBonus: Int = 0,
    val baseSpeed: Int? = null,
    val modifiers: List<StatModifier> = emptyList(),
    val naturalAttacks: List<NaturalAttackDef> = emptyList(),
    val replacesNaturalAttacks: Boolean = true,
    val equipmentMelded: Boolean = false,
)

/** Persisted selection of a library form, with optional player-authored overrides. */
@Serializable
data class ActiveTransformation(
    val transformationId: TransformationId? = null,
    val customName: String = "",
    val customTargetSize: Size? = null,
    val customAbilityModifiers: Map<Ability, Int> = emptyMap(),
    val customNaturalArmorBonus: Int = 0,
    val customBaseSpeed: Int? = null,
    val customNaturalAttacks: List<NaturalAttackDef> = emptyList(),
    val equipmentMelded: Boolean? = null,
)

data class NaturalAttackSummary(
    val id: String,
    val name: String,
    val count: Int,
    val role: NaturalAttackRole,
    val attackBonus: Int,
    val damage: String,
    val damageBonus: Int,
    val damageTypes: Set<String>,
    val notes: String = "",
)

package com.grimlore.app.model

import kotlinx.serialization.Serializable

/**
 * A deliberately small formula language for recurring archetype mechanics. It covers the common
 * Pathfinder families (fixed values, one increase every N class levels, and ability-modifier
 * pools) without allowing arbitrary scripts in imported content.
 */
@Serializable
data class ArchetypeValueFormula(
    val base: Int = 0,
    /** First class level at which step-based growth begins. */
    val levelOffset: Int = 0,
    /** Zero disables class-level growth; otherwise add [perStep] each completed interval. */
    val levelsPerStep: Int = 0,
    val perStep: Int = 0,
    /** Add the current modifier for this ability, when present. */
    val abilityModifier: Ability? = null,
    val minimum: Int? = null,
    val maximum: Int? = null,
)

@Serializable
data class ArchetypeModifierRule(
    val minimumLevel: Int = 1,
    val target: StatTarget,
    val amount: ArchetypeValueFormula,
    val skillId: SkillId? = null,
    val bonusType: BonusType = BonusType.UNTYPED,
    val condition: ModifierCondition = ModifierCondition.ALWAYS,
    val descriptor: String? = null,
)

@Serializable
data class ArchetypeResourceRule(
    val id: String,
    val name: String,
    val minimumLevel: Int = 1,
    val maximum: ArchetypeValueFormula,
    val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
    val recoveryText: String = "Restores with daily preparation after rest.",
)

@Serializable
data class ArchetypeActionRule(
    val id: String,
    val name: String,
    val minimumLevel: Int = 1,
    val action: String,
    val effect: String,
    val resourceId: String? = null,
    val resourceCost: Int = 1,
)

@Serializable
data class ArchetypeLevelGrant(
    val minimumLevel: Int = 1,
    val ids: Set<String>,
)

/**
 * Approved executable mechanics for one archetype. Generated candidates never enter this map
 * automatically: a reviewer promotes only rules whose source section, level, scope, and formula
 * have been verified.
 */
@Serializable
data class ArchetypeMechanicsDef(
    val archetypeId: ArchetypeId,
    val modifiers: List<ArchetypeModifierRule> = emptyList(),
    val resources: List<ArchetypeResourceRule> = emptyList(),
    val actions: List<ArchetypeActionRule> = emptyList(),
    val grantedFeats: List<ArchetypeLevelGrant> = emptyList(),
    val grantedEffects: List<ArchetypeLevelGrant> = emptyList(),
    val sourceFeatureIds: Set<FeatureId> = emptySet(),
    val provenance: String = "",
)

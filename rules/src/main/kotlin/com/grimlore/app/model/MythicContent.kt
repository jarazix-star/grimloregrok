package com.grimlore.app.model

import kotlinx.serialization.Serializable

// Surge die scales with mythic tier itself (1d6 at 1st, 1d8 at 4th, 1d10 at 7th, 1d12 at
// 10th), the same for every path - it is not a per-path property, unlike a class's hit die.
enum class SurgeDie { D6, D8, D10, D12 }

@Serializable
data class MythicPathDef(
    val id: MythicPathId,
    val name: String,
    // Named automatic features gained at specific tiers (e.g. Archmage's "Archmage Arcana"
    // choice at 1st, "True Archmage" at 10th) - real text lives in RulesDatabase.classFeatures,
    // same lookup already used for class features and racial traits. Every tier also grants a
    // path-ability choice (MythicTierChoice.pathAbilityChoice); that's implicit, not listed here.
    val tierFeaturesByTier: Map<Int, List<FeatureId>>,
    // Numeric per-tier bonus that isn't a named feature - e.g. Archmage's "+3 bonus hit points
    // whenever you gain an archmage tier."
    val bonusHitPointsPerTier: Int = 0,
)

@Serializable
data class MythicPowerDef(
    val id: FeatureId,
    val name: String,
    val description: String,
    val prerequisites: List<Prerequisite> = emptyList(),
    val restrictedToPaths: Set<MythicPathId> = emptySet(),
    // Mirrors ClassFeatureDef/FeatDef - explicit data here wins when a power needs hand-authored
    // mechanics; compilePassiveMechanics also recovers a safe subset directly from [description].
    val modifiers: List<StatModifier> = emptyList(),
    val grantedClassSkillIds: Set<SkillId> = emptySet(),
    val grantedEffectIds: Set<EffectId> = emptySet(),
)

/**
 * Mythic Adventures Chapter 3: a mythic spell isn't a separate spell known - it's an upgraded
 * way of casting a spell you already know (via the mythic spellcasting universal path ability or
 * Mythic Spell Lore feat), by expending mythic power when you cast it. [spellId] references an
 * existing [SpellId] already in the database. Potent/Resilient (universal add-ons any mythic
 * spell can take) aren't modeled per-spell here since they apply uniformly to every mythic spell.
 */
@Serializable
data class MythicSpellDef(
    val spellId: SpellId,
    val mythicEffect: String,
    val augmentedEffect: String? = null,
    val augmentedMinTier: Int? = null,
)

/**
 * A pickable legendary-item ability (Mythic Adventures Ch. 5 and supplements).
 * [automatic] abilities are always present on a bonded legendary item and do not consume slots.
 */
@Serializable
data class LegendaryItemAbilityDef(
    val id: FeatureId,
    val name: String,
    val description: String,
    val minTier: Int = 1,
    val automatic: Boolean = false,
)

/**
 * A character's bonded legendary item. Ability ids reference [RulesDatabase.legendaryItemAbilities]
 * (non-automatic picks only). Legendary Power / Legendary Surge are implied by the bond.
 */
@Serializable
data class LegendaryItemBond(
    val id: String,
    val name: String = "Legendary Item",
    /** Optional index into [Character.equipment]; null if not linked to a specific pack entry. */
    val equipmentIndex: Int? = null,
    val abilityIds: List<FeatureId> = emptyList(),
    /**
     * Soft flag for abilities that require a minor/major artifact (Mighty Servant, Soul Drinker,
     * Soul Safe). Not full artifact rules — editor/player marks the item intentionally.
     */
    val isArtifact: Boolean = false,
    /** Flexible legendary ability: already used its 1/day reassignment. */
    val flexibleUsedToday: Boolean = false,
    /** Rejuvenating: already granted its free 8-hour heal today. */
    val rejuvenatingUsedToday: Boolean = false,
)

package com.grimlore.app.model

import kotlinx.serialization.Serializable

enum class MagicItemCategory {
    ARMOR_ABILITY, WEAPON_ABILITY, POTION, RING, ROD, SCROLL, STAFF, WAND,
    WONDROUS, CURSED, INTELLIGENT, ARTIFACT_MINOR, ARTIFACT_MAJOR,
}

@Serializable
data class MagicItemResourceDef(
    val id: String,
    val name: String,
    val maximum: Int,
    val recoveryText: String = "Restores with daily preparation after rest.",
)

@Serializable
data class MagicItemDef(
    val id: MagicItemId,
    val name: String,
    val category: MagicItemCategory,
    val casterLevel: Int,
    val auraSchool: String,
    val price: Double = 0.0,
    val bonusEquivalent: Int? = null,
    val slot: String = "",
    val prerequisites: String = "",
    val description: String,
    // Mechanical effect while equipped, permanent (no toggle). Only curated for a starter set
    // of common, unconditional wondrous/ring items; most of the library is flavor-only for now.
    val modifiers: List<StatModifier> = emptyList(),
    val grantedEffectIds: Set<EffectId> = emptySet(),
    /** Feats/features bestowed only while this inventory row is equipped. */
    val grantedFeatIds: Set<FeatId> = emptySet(),
    val grantedFeatureIds: Set<FeatureId> = emptySet(),
    val bonusSneakAttackDice: Int = 0,
    val trackedResources: List<MagicItemResourceDef> = emptyList(),
    /** Effective-level increase for sorcerer bloodline powers (not spellcasting). */
    val sorcererBloodlineEffectiveLevelBonus: Int = 0,
    // Structured (not summed) extra weapon damage from a WEAPON_ABILITY, e.g. "+1d6 fire (on
    // hit)" or "+2d6 (vs. lawful creatures)". Dice can't fold into StatModifier's flat Int
    // amount, so this is display-only - the UI shows it next to the weapon's normal damage
    // rather than the engine adding it to a computed total. Null for abilities with no weapon
    // damage component (e.g. Keen, Speed) and for all ARMOR_ABILITY entries.
    val bonusDamageDice: String? = null,
)

package com.grimlore.app.model

import kotlinx.serialization.Serializable

@Serializable
data class RaceDef(
    val id: RaceId,
    val name: String,
    val size: Size,
    val baseSpeed: Int,
    val abilityModifiers: Map<Ability, Int> = emptyMap(),
    val floatingAbilityBonuses: Int = 0,
    val bonusSkillPointsPerLevel: Int = 0,
    val standardTraits: List<FeatureId>,
    val alternateTraits: List<RacialTraitOption> = emptyList(),
    // null = any class counts as this race's favored class (the Human/Half-Elf/Half-Orc
    // pattern); a specific ClassId means only that one class does (e.g. Dwarf -> Cleric).
    val favoredClassId: ClassId? = null,
    val favoredClassOptions: List<FavoredClassOption> = emptyList(),
    val naturalAttacks: List<NaturalAttackDef> = emptyList(),
    // Mechanics keyed by racial-trait id. This preserves alternate-trait replacement semantics:
    // removing a standard trait also removes the defence it granted.
    val traitModifiers: Map<FeatureId, List<StatModifier>> = emptyMap(),
)

@Serializable
data class RacialTraitOption(
    val id: FeatureId,
    val replaces: Set<FeatureId>,
)

/**
 * One race+class-specific alternative to the generic +1 HP / +1 skill rank favored class bonus
 * (Pathfinder's [FavoredClassBonus.OTHER]). Reference text only, same "described but not
 * mechanically computed" treatment as scraped feats/traits - the options are too mechanically
 * varied (bonus spell slots, extra rage rounds, extra bomb damage, etc.) to model as a single
 * generic formula.
 */
@Serializable
data class FavoredClassOption(
    val id: String,
    val classId: ClassId,
    val description: String,
)

@Serializable
data class SkillDef(
    val id: SkillId,
    val name: String,
    val keyAbility: Ability,
    val trainedOnly: Boolean = false,
    val armorCheckPenalty: Boolean = false,
    val description: String = "",
)

enum class WeaponProficiency { SIMPLE, MARTIAL, EXOTIC }
enum class ArmorProficiency { LIGHT, MEDIUM, HEAVY, SHIELD, NONE }

@Serializable
sealed class ItemDef {
    abstract val id: ItemId
    abstract val name: String
    abstract val cost: Double
    abstract val weight: Double

    @Serializable
    data class Weapon(
        override val id: ItemId,
        override val name: String,
        override val cost: Double,
        override val weight: Double,
        val damage: String,
        val criticalRange: String,
        val damageTypes: Set<String>,
        val proficiency: WeaponProficiency,
        val rangeIncrementFeet: Int? = null,
        // Fighter Weapon Training group(s) this weapon belongs to (e.g. "axes", "blades_light") -
        // a weapon can legitimately belong to more than one (a throwing axe is both "axes" and
        // "thrown"). Empty for weapons with no real group (none in Core, kept as a safe default).
        val weaponGroups: Set<String> = emptySet(),
        /** Elephant rules: light melee weapons and natural/unarmed attacks are finesse weapons. */
        val finesse: Boolean = false,
        /** Elephant rules: selected non-light weapons may use Dexterity on attack rolls. */
        val agile: Boolean = false,
    ) : ItemDef()

    @Serializable
    data class Armor(
        override val id: ItemId,
        override val name: String,
        override val cost: Double,
        override val weight: Double,
        val armorBonus: Int,
        val maxDex: Int?,
        val armorCheckPenalty: Int,
        val arcaneSpellFailure: Int,
        val proficiency: ArmorProficiency,
    ) : ItemDef()

    @Serializable
    data class Gear(
        override val id: ItemId,
        override val name: String,
        override val cost: Double,
        override val weight: Double,
        val modifiers: List<StatModifier> = emptyList(),
        val grantedEffectIds: Set<EffectId> = emptySet(),
    ) : ItemDef()
}

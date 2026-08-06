package com.grimlore.app.model

import kotlinx.serialization.Serializable

typealias EffectId = String

/**
 * What a [StatModifier] adjusts. Ability-score targets feed back into every
 * derived stat that reads that ability (saves, skills, HP via CON, AC's Dex
 * bonus, etc.) rather than only touching a single number - see
 * `computeCharacterSheet`'s use of [StatModifier] for the full cascade.
 *
 * AC is split into three targets rather than one because real Pathfinder
 * bonus types don't uniformly apply to touch/flat-footed AC (an armor bonus
 * doesn't apply to touch AC; a dodge bonus is lost while flat-footed). Each
 * curated [EffectDef] picks the targets that are actually correct for that
 * specific bonus rather than blanket-applying to all three.
 */
enum class StatTarget {
    ABILITY_STR, ABILITY_DEX, ABILITY_CON, ABILITY_INT, ABILITY_WIS, ABILITY_CHA,
    ARMOR_CLASS, TOUCH_ARMOR_CLASS, FLAT_FOOTED_ARMOR_CLASS,
    ATTACK, DAMAGE, COMBAT_MANEUVER_BONUS, COMBAT_MANEUVER_DEFENSE,
    SAVE_FORTITUDE, SAVE_REFLEX, SAVE_WILL,
    SPEED, INITIATIVE, SPELL_DC, SKILL, ALL_SKILLS,
    RESISTANCE_ACID, RESISTANCE_COLD, RESISTANCE_ELECTRICITY, RESISTANCE_FIRE, RESISTANCE_SONIC,
    DAMAGE_REDUCTION,
}

/** Pathfinder bonus types matter because two bonuses of the same type normally do not stack.
 * UNTYPED and DODGE are the common exceptions supported by the current sheet engine. */
enum class BonusType {
    UNTYPED, ARMOR, SHIELD, NATURAL_ARMOR, DEFLECTION, DODGE, ENHANCEMENT,
    RESISTANCE, COMPETENCE, INSIGHT, LUCK, MORALE, PROFANE, RACIAL, SACRED,
    SIZE, TRAIT, CIRCUMSTANCE, ALCHEMICAL, INHERENT,
}

/** A situational clause that the player can explicitly enable on an active effect. */
@Serializable
enum class ModifierCondition {
    ALWAYS,
    AGAINST_FEAR,
    AGAINST_POISON,
    /** Saving throws against diseases and disease effects. */
    AGAINST_DISEASE,
    AGAINST_ENCHANTMENT,
    AGAINST_ILLUSION,
    /** Saving throws against effects carrying Pathfinder's mind-affecting descriptor. */
    AGAINST_MIND_AFFECTING,
    /** Perception/Disable Device, Reflex, and AC bonuses that apply to traps. */
    AGAINST_TRAPS,
    /** Survival checks made to follow tracks. */
    TRACKING,
    /** Attack rolls made against the ranger's currently designated quarry. */
    AGAINST_QUARRY,
    /**
     * Ranger Favored Terrain is active for the current location. Applies the highest selected
     * terrain package to initiative and geography/Perception/Stealth/Survival (see RangerEngine).
     */
    IN_FAVORED_TERRAIN,
    AGAINST_SPELL_OR_SUPERNATURAL,
    /** Saves against fey spell-like/supernatural abilities and plant-targeting magic. */
    AGAINST_FEY_OR_PLANT_MAGIC,
    /** Saving throws against bardic performance, sonic, and language-dependent effects. */
    AGAINST_BARDIC_SONIC_LANGUAGE,
    AGAINST_EVIL,
    AGAINST_GOOD,
    AGAINST_LAWFUL,
    AGAINST_CHAOTIC,
    CHARGING,
    FLANKING,
    FLAT_FOOTED,
    MELEE_ATTACK,
    RANGED_ATTACK,
    AGAINST_MOVEMENT_AOO,
    AGAINST_RANGED_WEAPON,
    AGAINST_RANGED_TOUCH,
    /** Skill-check scope for Loremaster Greater Lore and similar identification abilities. */
    IDENTIFY_MAGIC_ITEM,
    /** Combat-maneuver scopes used by Improved X (Mythic) and similar feats. */
    AGAINST_TRIP,
    AGAINST_GRAPPLE,
    AGAINST_DISARM,
    AGAINST_SUNDER,
    AGAINST_BULL_RUSH,
    AGAINST_OVERRUN,
    AGAINST_HAMSTRING,
    AGAINST_DRAG,
    AGAINST_REPOSITION,
    AGAINST_STEAL,
    AGAINST_DIRTY_TRICK,
    /**
     * Equipment/mount-state scopes (added for archetype "fighting school" features whose bonus is
     * conditional on gear rather than a combat action, e.g. Two-Handed Fighter, Shielded Fighter,
     * Roughrider). Unlike the AGAINST_* maneuver scopes above, these are in principle derivable
     * from character state (equipped weapon/shield, active mount) rather than a momentary combat
     * choice - but no consumer currently auto-derives them, so for now they follow the exact same
     * player-toggle pattern as every other condition here (enable on the ActiveEffectEntry). A
     * future engine change could auto-evaluate them from equipment state instead without touching
     * this enum or any existing content that references it.
     */
    TWO_HANDED_WEAPON,
    WIELDING_SHIELD,
    MOUNTED,
    /**
     * For archetypes like Weapon Master that name one specific weapon at character-build time and
     * scope every subsequent bonus to it. This condition can't distinguish *which* weapon - it's
     * "the player's one designated weapon is in hand right now," same imprecision the AGAINST_*
     * maneuver scopes already accept (AGAINST_SUNDER doesn't verify the maneuver actually landed
     * either). A future per-weapon-id scope (mirroring StatModifier.skillId) would be more precise
     * but needs attack-resolution integration this toggle-only model doesn't have yet.
     */
    WIELDING_CHOSEN_WEAPON,
    /** Associated fighter weapon-training group is wielded or immediately drawable. */
    WIELDING_TRAINED_WEAPON,
}

@Serializable
data class StatModifier(
    val target: StatTarget,
    val amount: Int,
    // Only meaningful when target == SKILL - which skill this bonus applies to.
    val skillId: SkillId? = null,
    val bonusType: BonusType = BonusType.UNTYPED,
    // Conditional modifiers remain visible but inactive until this context is enabled on the
    // owning ActiveEffectEntry. Permanent content should use ALWAYS unless its caller supplies
    // an evaluation context explicitly.
    val condition: ModifierCondition = ModifierCondition.ALWAYS,
    // When set, the owning effect's adjustment value replaces [amount]. Multiple targets may
    // share one adjustment (for example Barkskin's normal and flat-footed AC bonus).
    val adjustmentId: String? = null,
    // DAMAGE_REDUCTION uses this for its bypass clause ("magic", "silver", "-").
    // Other targets leave it null; energy types have dedicated targets so they cannot
    // accidentally collapse into one resistance total.
    val descriptor: String? = null,
)

@Serializable
data class EffectAdjustmentDef(
    val id: String,
    val name: String,
    val defaultValue: Int,
    val minimum: Int = Int.MIN_VALUE,
    val maximum: Int = Int.MAX_VALUE,
)

@Serializable
data class EffectChargeDef(
    val name: String = "Charges",
    val maximum: Int,
    val costPerUse: Int = 1,
)

/**
 * A toggleable buff/effect's mechanical impact - a rage, a spell like Mage
 * Armor, a potion, anything a player might turn on and off during play. This
 * Typed bonuses use Pathfinder stacking rules in the sheet engine; dodge,
 * circumstance, and untyped bonuses stack while other positive bonuses of the
 * same type use the highest value. Conditional clauses are represented on each
 * [StatModifier] and must be explicitly enabled on the owning effect entry.
 * [adjustments] and [charges] provide persistent controls for scaling and
 * limited-use effects without baking transient state into the content record.
 */
@Serializable
data class EffectDef(
    val id: EffectId,
    val name: String,
    val source: String = "",
    val description: String = "",
    val modifiers: List<StatModifier> = emptyList(),
    val adjustments: List<EffectAdjustmentDef> = emptyList(),
    val charges: EffectChargeDef? = null,
)

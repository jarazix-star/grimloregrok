package com.grimlore.app.engine

import com.grimlore.app.model.BonusType
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Item #33 (archetype mechanical backfill): Fighter archetype "fighting school" replacement
 * features that resolve to real numbers, verified against Advanced Player's Guide (2nd Printing)
 * pp. 104-109 via direct PDF extraction, not memory.
 *
 * Scope note (why these 9 archetypes and not the two originally planned): Fighter archetypes are
 * built around weapon-type/style-conditional bonuses far more than the base classes covered so
 * far. Two-Handed Fighter and Weapon Master (the initial pick) turned out to be almost entirely
 * either damage-*multiplier* rules ("double your Strength bonus" - still not representable as an
 * additive `StatModifier`, and out of scope for this pass) or bonuses conditional on state this
 * model previously had no way to express. The first batch (6 archetypes) used only
 * `ModifierCondition`'s pre-existing combat-maneuver scopes (`AGAINST_SUNDER`/`AGAINST_DISARM`/
 * `AGAINST_GRAPPLE`/etc.), which existed but had no archetype consumer until then. This second
 * batch adds 4 new equipment/mount-state conditions to `ModifierCondition` itself
 * (`TWO_HANDED_WEAPON`/`WIELDING_SHIELD`/`MOUNTED`/`WIELDING_CHOSEN_WEAPON` - see that enum's own
 * doc comment for the toggle-vs-auto-derive design note) and uses them to unlock Weapon Master,
 * Shielded Fighter, and Roughrider, which were blocked by exactly this gap.
 *
 * Partial-core scope, matching every engine built this session: only the flat/scoped numbers are
 * wired; action-based abilities (Trick Shot, Piledriver, reroll abilities, etc.) and damage
 * *multiplier* rules (still not representable by an additive `StatModifier`) are left text-only
 * and documented per archetype, not silently dropped or force-approximated.
 */
object FighterArchetypeEngine {

    // --- Archer ---

    /** Hawkeye (2nd): +1 Perception, +1 per 4 levels beyond 2nd. Range-increment bonus (+5 ft, same tier) has no StatTarget - number only. */
    fun archerHawkeyePerceptionBonus(level: Int): Int = if (level < 2) 0 else 1 + (level - 2) / 4
    fun archerHawkeyeRangeIncrementFeet(level: Int): Int = archerHawkeyePerceptionBonus(level) * 5

    fun archerHawkeyeModifiers(level: Int): List<StatModifier> {
        val bonus = archerHawkeyePerceptionBonus(level)
        if (bonus <= 0) return emptyList()
        return listOf(StatModifier(StatTarget.SKILL, bonus, skillId = "perception", bonusType = BonusType.UNTYPED))
    }

    /** Evasive Archer (13th): +2 dodge AC vs. ranged attacks, +4 at 17th. */
    fun archerEvasiveDodgeBonus(level: Int): Int = when {
        level < 13 -> 0
        level < 17 -> 2
        else -> 4
    }

    fun archerEvasiveModifiers(level: Int): List<StatModifier> {
        val bonus = archerEvasiveDodgeBonus(level)
        if (bonus <= 0) return emptyList()
        return listOf(
            StatModifier(StatTarget.ARMOR_CLASS, bonus, bonusType = BonusType.DODGE, condition = ModifierCondition.AGAINST_RANGED_WEAPON),
            StatModifier(StatTarget.TOUCH_ARMOR_CLASS, bonus, bonusType = BonusType.DODGE, condition = ModifierCondition.AGAINST_RANGED_WEAPON),
        )
    }

    /** Ranged Defense (19th): DR 5/- against ranged attacks. The "catch and return an arrow" clause is action-based - not modeled. */
    fun archerRangedDefenseActive(level: Int): Boolean = level >= 19

    fun archerRangedDefenseModifiers(level: Int): List<StatModifier> {
        if (!archerRangedDefenseActive(level)) return emptyList()
        return listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "-", condition = ModifierCondition.AGAINST_RANGED_WEAPON))
    }

    // --- Free Hand Fighter ---

    /**
     * Deceptive Strike (2nd): +1 CMB/CMD on disarm, +1 per 4 levels beyond 2nd. The "+1 on Bluff
     * checks to feint or create a diversion to hide" clause is scoped to two specific Bluff *uses*,
     * not a blanket Bluff bonus - no such narrow skill-use scope exists, so it's number-only.
     */
    fun freeHandDeceptiveStrikeBonus(level: Int): Int = if (level < 2) 0 else 1 + (level - 2) / 4

    fun freeHandDeceptiveStrikeModifiers(level: Int): List<StatModifier> {
        val bonus = freeHandDeceptiveStrikeBonus(level)
        if (bonus <= 0) return emptyList()
        return listOf(
            StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, bonus, condition = ModifierCondition.AGAINST_DISARM),
            StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, bonus, condition = ModifierCondition.AGAINST_DISARM),
        )
    }

    /**
     * Elusive (3rd): +1 dodge AC, +1 per 4 levels after 2nd (the book's own reference point, not
     * 3rd). Real text also voids this while wearing medium/heavy armor or carrying a medium+ load -
     * no equipment-state condition exists for that, so this is modeled unconditionally with that
     * caveat documented rather than silently ignored.
     */
    fun freeHandElusiveDodgeBonus(level: Int): Int = if (level < 3) 0 else 1 + (level - 2) / 4

    fun freeHandElusiveModifiers(level: Int): List<StatModifier> {
        val bonus = freeHandElusiveDodgeBonus(level)
        if (bonus <= 0) return emptyList()
        // Caveat (not modeled): void while wearing medium/heavy armor or carrying a medium+ load.
        return listOf(
            StatModifier(StatTarget.ARMOR_CLASS, bonus, bonusType = BonusType.DODGE),
            StatModifier(StatTarget.TOUCH_ARMOR_CLASS, bonus, bonusType = BonusType.DODGE),
        )
    }

    // --- Mobile Fighter ---

    /** Fleet Footed (15th): +10 ft speed. The take-10/take-20 Acrobatics clauses are situational action rules, not flat bonuses - number-only. */
    fun mobileFleetFootedActive(level: Int): Boolean = level >= 15

    fun mobileFleetFootedModifiers(level: Int): List<StatModifier> {
        if (!mobileFleetFootedActive(level)) return emptyList()
        return listOf(StatModifier(StatTarget.SPEED, 10, bonusType = BonusType.ENHANCEMENT))
    }

    // --- Phalanx Soldier ---

    /**
     * Stand Firm (2nd): +1 CMD vs. bull rush/overrun/trip, +1 per 4 levels beyond 2nd. The book
     * also covers drag attempts and trample saves, but no `ModifierCondition` scopes drag or
     * trample - those two are number-only, not silently folded into the three that do map.
     */
    fun phalanxStandFirmBonus(level: Int): Int = if (level < 2) 0 else 1 + (level - 2) / 4

    fun phalanxStandFirmModifiers(level: Int): List<StatModifier> {
        val bonus = phalanxStandFirmBonus(level)
        if (bonus <= 0) return emptyList()
        return listOf(
            StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, bonus, condition = ModifierCondition.AGAINST_BULL_RUSH),
            StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, bonus, condition = ModifierCondition.AGAINST_OVERRUN),
            StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, bonus, condition = ModifierCondition.AGAINST_TRIP),
        )
    }

    // --- Savage Warrior ---

    /**
     * Natural Savagery (5th): +1 on natural-weapon attack/damage AND on CMB/CMD for grappling,
     * +1 per 4 levels beyond 5th. Only the grapple-maneuver half maps onto an existing condition;
     * the natural-weapon attack/damage half is weapon-category-conditional the same way Weapon
     * Master's bonuses are, so it's number-only.
     */
    fun savageWarriorNaturalSavageryBonus(level: Int): Int = if (level < 5) 0 else 1 + (level - 5) / 4

    fun savageWarriorNaturalSavageryModifiers(level: Int): List<StatModifier> {
        val bonus = savageWarriorNaturalSavageryBonus(level)
        if (bonus <= 0) return emptyList()
        return listOf(
            StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, bonus, condition = ModifierCondition.AGAINST_GRAPPLE),
            StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, bonus, condition = ModifierCondition.AGAINST_GRAPPLE),
        )
    }

    // --- Two-Handed Fighter ---

    /**
     * Shattering Strike (2nd): +1 CMB/CMD on sunder, +1 per 4 levels beyond 2nd. The book also
     * grants the same bonus on damage rolls against objects specifically - no "against objects"
     * damage scope exists, so that half is number-only.
     */
    fun twoHandedShatteringStrikeBonus(level: Int): Int = if (level < 2) 0 else 1 + (level - 2) / 4

    fun twoHandedShatteringStrikeModifiers(level: Int): List<StatModifier> {
        val bonus = twoHandedShatteringStrikeBonus(level)
        if (bonus <= 0) return emptyList()
        return listOf(
            StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, bonus, condition = ModifierCondition.AGAINST_SUNDER),
            StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, bonus, condition = ModifierCondition.AGAINST_SUNDER),
        )
    }

    // --- Weapon Master (unblocked by the new WIELDING_CHOSEN_WEAPON condition) ---

    /**
     * Weapon Guard (2nd): +1 CMD against disarm and sunder attempts while wielding his chosen
     * weapon, +1 per 4 levels beyond 2nd. `StatModifier` only supports one condition, so this
     * uses `WIELDING_CHOSEN_WEAPON` alone rather than `AGAINST_DISARM`/`AGAINST_SUNDER` -
     * deliberately, since the weapon-identity gate is the archetype's defining trait and is
     * always true whenever this matters (a Weapon Master fights with their chosen weapon), while
     * dropping it in favor of the maneuver-only conditions would apply the bonus even when they
     * aren't wielding it at all. The paired "+1 on saves against effects that target his chosen
     * weapon" (grease, heat metal, shatter, warp wood) has no matching save-scope, number only.
     */
    fun weaponMasterWeaponGuardBonus(level: Int): Int = if (level < 2) 0 else 1 + (level - 2) / 4

    fun weaponMasterWeaponGuardModifiers(level: Int): List<StatModifier> {
        val bonus = weaponMasterWeaponGuardBonus(level)
        if (bonus <= 0) return emptyList()
        return listOf(StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, bonus, condition = ModifierCondition.WIELDING_CHOSEN_WEAPON))
    }

    /** Weapon Training (3rd): +1 attack/damage with his chosen weapon, +1 per 4 levels beyond 3rd. Replaces the fighter's normal weapon training entirely. */
    fun weaponMasterWeaponTrainingBonus(level: Int): Int = if (level < 3) 0 else 1 + (level - 3) / 4

    fun weaponMasterWeaponTrainingModifiers(level: Int): List<StatModifier> {
        val bonus = weaponMasterWeaponTrainingBonus(level)
        if (bonus <= 0) return emptyList()
        return listOf(
            StatModifier(StatTarget.ATTACK, bonus, condition = ModifierCondition.WIELDING_CHOSEN_WEAPON),
            StatModifier(StatTarget.DAMAGE, bonus, condition = ModifierCondition.WIELDING_CHOSEN_WEAPON),
        )
    }

    // --- Shielded Fighter (unblocked by the new WIELDING_SHIELD condition) ---

    /**
     * Active Defense (3rd) and Shield Fighter (5th) both need a second, non-equipment condition
     * this model still can't express (fighting defensively/Combat Expertise/total defense; a
     * shield-bash-specific attack scope) - applying `WIELDING_SHIELD` alone to either would
     * significantly over-apply (Active Defense's dodge AC would then always be on whenever a
     * shield is worn, not just while fighting defensively), so both stay number-only. Only Shield
     * Mastery (19th) is unconditional-on-anything-but-gear.
     */
    fun shieldedFighterShieldMasteryActive(level: Int): Boolean = level >= 19

    fun shieldedFighterShieldMasteryModifiers(level: Int): List<StatModifier> {
        if (!shieldedFighterShieldMasteryActive(level)) return emptyList()
        return listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "-", condition = ModifierCondition.WIELDING_SHIELD))
    }

    // --- Roughrider (unblocked by the new MOUNTED condition) ---

    /**
     * Mounted Mettle (5th): +1 attack/damage while mounted OR adjacent to his mount, +1 per 4
     * levels beyond 5th, for both rider and mount. Only the rider's own portion is modeled here;
     * the "or adjacent to mount" alternate trigger has no matching condition (only `MOUNTED`
     * exists), so this fires only while actually mounted, not merely adjacent.
     */
    fun roughriderMountedMettleBonus(level: Int): Int = if (level < 5) 0 else 1 + (level - 5) / 4

    fun roughriderMountedMettleModifiers(level: Int): List<StatModifier> {
        val bonus = roughriderMountedMettleBonus(level)
        if (bonus <= 0) return emptyList()
        return listOf(
            StatModifier(StatTarget.ATTACK, bonus, condition = ModifierCondition.MOUNTED),
            StatModifier(StatTarget.DAMAGE, bonus, condition = ModifierCondition.MOUNTED),
        )
    }

    /** Indomitable Steed (19th): DR 5/- while mounted, for both rider and mount - only the rider's own portion is modeled here. */
    fun roughriderIndomitableSteedActive(level: Int): Boolean = level >= 19

    fun roughriderIndomitableSteedModifiers(level: Int): List<StatModifier> {
        if (!roughriderIndomitableSteedActive(level)) return emptyList()
        return listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "-", condition = ModifierCondition.MOUNTED))
    }
}

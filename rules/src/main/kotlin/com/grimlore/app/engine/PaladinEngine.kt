package com.grimlore.app.engine

import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Core Rulebook paladin class-feature numbers (6th Printing, pp. 61-64, verified via direct PDF
 * extraction, not memory): Lay on Hands, Channel Positive Energy, Divine Bond (weapon path),
 * smite evil's alignment-scoped double-damage rider, and Aura of Righteousness/Holy Champion
 * damage reduction. Smite Evil's base attack/damage/AC numbers, and Divine Grace, are already
 * integrated directly in `CharacterSheetEngine.kt` (`smiteEvilAttackBonus`/`smiteEvilDamageBonus`/
 * `smiteEvilAcBonus`, `divineGraceBonus`) - not duplicated here.
 *
 * Out of scope, documented rather than guessed at (same discipline as every other slice this
 * session): Aura of Courage/Resolve/Righteousness's ally-targeted +4 morale saves (single-character
 * sheet, no ally-targeting model - same class of gap as Bard's Inspire Competence); the paladin's
 * own fear/charm/compulsion immunities and Divine Health's disease immunity (boolean "you have
 * this feature" facts already implied by `classFeatures` list membership, not a computed number);
 * Aura of Justice's smite-sharing and Aura of Faith's alignment-DR-bypass-for-allies (action-
 * economy/target-dependent, not a flat sheet number); Holy Champion's smite-triggers-banishment and
 * maximized-healing (situational, same reason); Divine Bond's mount path (reuses the existing
 * animal-companion-at-class-level machinery already partially wired via `PortfolioEngine`, not
 * re-derived here); Divine Bond's weapon-property selection (axiomatic/holy/keen/etc. - reference
 * text via Table 15-9 costs, not modeled, same as every other "player picks from a menu of magic
 * properties" case in this project).
 */
object PaladinEngine {
    fun paladinLevel(character: Character): Int = character.levels.count { it.classId == "paladin" }

    /** Lay on Hands (Su), 2nd level: 1/2 paladin level + Cha modifier, minimum 0. */
    fun layOnHandsUsesPerDay(level: Int, chaModifier: Int): Int =
        if (level < 2) 0 else (level / 2 + chaModifier).coerceAtLeast(0)

    /** 1d6 healing (or damage to undead via melee touch) for every two paladin levels. */
    fun layOnHandsHealDiceCount(level: Int): Int = if (level < 2) 0 else level / 2

    /**
     * Smite Evil (Su), 1st level: uses/day = 1 + 1 per 3 levels beyond 1st, capped at 7 (19th).
     * Already mirrored in `CharacterSheetEngine.smiteEvilUsesForLevel` - kept here too so the full
     * paladin picture (uses/day, attack/damage/AC, this doubling rider) lives in one place for
     * whoever wires the rider in.
     */
    fun smiteEvilUsesPerDay(level: Int): Int = if (level < 1) 0 else (1 + (level - 1) / 3).coerceAtMost(7)

    /**
     * Smite Evil's damage bonus doubles to 2 x paladin level when the target is an evil outsider,
     * an evil-aligned dragon, or undead - the base game's `smiteEvilDamageBonus` (paladin level,
     * flat) doesn't carry target-type information, so this is a ready-to-wire helper, not yet
     * consumed: doing so needs a target-type toggle alongside `Character.smiteEvilActive`, the same
     * kind of gap documented for other archetypes' mutually-exclusive-condition limitations this
     * session (e.g. Weapon Master).
     */
    fun smiteEvilDamageBonus(level: Int, targetIsOutsiderDragonOrUndead: Boolean): Int =
        if (level < 1) 0 else if (targetIsOutsiderDragonOrUndead) level * 2 else level

    /**
     * Channel Positive Energy (Su), 4th level: dice = 1 + 1 per 2 paladin levels beyond 1st (same
     * universal Channel Energy formula the Core Rulebook defines under the cleric entry, p. 40 -
     * "uses her level as her effective cleric level"). Consumes 2 uses of lay on hands; no separate
     * resource pool.
     */
    fun channelPositiveEnergyDiceCount(level: Int): Int = if (level < 4) 0 else 1 + (level - 1) / 2

    /** DC = 10 + 1/2 paladin level + Cha modifier. */
    fun channelPositiveEnergyDC(level: Int, chaModifier: Int): Int =
        if (level < 4) 0 else 10 + level / 2 + chaModifier

    /**
     * Divine Bond (Sp), 5th level, weapon path: +1 enhancement at 5th, +1 per 3 levels beyond,
     * capped at +6 (20th). Bonuses can be spent on weapon properties instead per Table 15-9 -
     * reference-only, see class doc comment.
     */
    fun divineBondWeaponEnhancementBonus(level: Int): Int =
        if (level < 5) 0 else (1 + (level - 5) / 3).coerceAtMost(6)

    /** Uses/day: 1 at 5th, +1 per 4 levels beyond, capped at 4 (17th). Shared by both bond paths. */
    fun divineBondUsesPerDay(level: Int): Int = if (level < 5) 0 else (1 + (level - 5) / 4).coerceAtMost(4)

    /**
     * Aura of Righteousness (Su), 17th level: DR 5/evil, superseded by Holy Champion's DR 10/evil
     * at 20th. Unconditional (always active), unlike Smite Evil's target-scoped bonuses.
     */
    fun damageReductionModifiers(level: Int): List<StatModifier> = when {
        level >= 20 -> listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "evil"))
        level >= 17 -> listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "evil"))
        else -> emptyList()
    }

    /**
     * Aura of Faith (Su), 14th level: the paladin's own attacks count as good-aligned for
     * overcoming DR (the aura's ally-facing half is out of scope, see class doc comment).
     */
    fun auraOfFaithWeaponsCountAsGoodAligned(level: Int): Boolean = level >= 14
}

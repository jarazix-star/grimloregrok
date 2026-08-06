package com.grimlore.app.engine

import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.Size
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Core Rulebook monk class-feature numbers (6th Printing, pp. 58-61, Table 3-10, verified via
 * direct PDF extraction, not memory). Ki pool size is already integrated
 * (`CharacterSheetEngine.computeMonkKiPool`) and Perfect Self's DR 10/chaotic is already integrated
 * (`CharacterSheetEngine.kt` line ~2101); neither is duplicated here.
 *
 * Two numbers here (AC bonus, fast movement) are genuinely conditional on armor/shield/encumbrance
 * state that `CharacterSheetEngine.kt` already computes directly for the sheet (`encumbrance:
 * EncumbranceResult`, equipped armor/shield) - unlike the combat-round conditions the
 * `ModifierCondition` enum's player-toggle system exists for, this is state the engine already
 * knows at sheet-assembly time, so the intended integration point is a direct `if` gate in
 * `CharacterSheetEngine.kt` (see each function's doc), not a new `ModifierCondition` value.
 *
 * Out of scope, documented rather than guessed at (same discipline as every other slice this
 * session): flurry of blows' full iterative attack sequence (this project's `StatModifier` system
 * models a single flat attack bonus, not per-iterative-attack sequences - no class in this codebase
 * computes those); High Jump's Acrobatics bonus is exposed as a number but not wired as a
 * `StatModifier` (narrow "jump checks only" skill-use scope, same class of gap as Bard's Inspire
 * Competence); Purity of Body/Diamond Body's disease/poison immunities and Timeless Body's no-aging
 * (boolean "you have this feature" facts already implied by `classFeatures` list membership); Ki
 * Strike's DR-bypass-type-by-level (magic/cold iron+silver/lawful/adamantine - a tag on the monk's
 * own attacks for bypassing a target's DR, not something this project's DR representation, which
 * models what the character resists, has a slot for); Empty Body/Abundant Step (flat ki costs, not
 * scaling numbers worth a function).
 */
object MonkEngine {
    fun monkLevel(character: Character): Int = character.levels.count { it.classId == "monk" }

    private val unarmedDamageBySize: List<Triple<Int, String, Pair<String, String>>> = listOf(
        // minLevel, Medium die, (Small die, Large die)
        Triple(1, "1d6", "1d4" to "1d8"),
        Triple(4, "1d8", "1d6" to "2d6"),
        Triple(8, "1d10", "1d8" to "2d8"),
        Triple(12, "2d6", "1d10" to "3d6"),
        Triple(16, "2d8", "2d6" to "3d8"),
        Triple(20, "2d10", "2d8" to "4d8"),
    )

    /**
     * Table 3-10 unarmed strike damage, Small/Medium/Large only - the Core Rulebook itself only
     * defines those three sizes for monk unarmed damage.
     */
    fun unarmedDamageDie(level: Int, size: Size): String {
        val tier = unarmedDamageBySize.lastOrNull { level >= it.first } ?: unarmedDamageBySize.first()
        return when (size) {
            Size.SMALL -> tier.third.first
            Size.LARGE -> tier.third.second
            else -> tier.second
        }
    }

    /**
     * AC Bonus (Ex), Table 3-10: Wis-modifier dodge bonus while unarmored, unencumbered, and not
     * carrying a shield. Intended integration: `if (monkLevel > 0 && armor == null && shield ==
     * null && encumbrance.load == Load.LIGHT) MonkEngine.acBonusAmount(monkLevel) else 0`, added as
     * a DODGE-type `StatModifier(ARMOR_CLASS)` (and mirrored on `TOUCH_ARMOR_CLASS`).
     */
    fun acBonusAmount(level: Int): Int = when {
        level >= 20 -> 5
        level >= 16 -> 4
        level >= 12 -> 3
        level >= 8 -> 2
        level >= 4 -> 1
        else -> 0
    }

    /** Fast Movement (Ex), Table 3-10: same armor/encumbrance gate as [acBonusAmount]. */
    fun fastMovementBonus(level: Int): Int = when {
        level >= 20 -> 60
        level >= 16 -> 50
        level >= 12 -> 40
        level >= 9 -> 30
        level >= 6 -> 20
        level >= 3 -> 10
        else -> 0
    }

    /** Still Mind (Ex), 3rd level: +2 on saves against enchantment. Directly wireable, unconditional. */
    fun stillMindModifiers(level: Int): List<StatModifier> =
        if (level < 3) emptyList() else listOf(
            StatModifier(StatTarget.SAVE_WILL, 2, bonusType = BonusType.UNTYPED, condition = ModifierCondition.AGAINST_ENCHANTMENT),
        )

    /**
     * Stunning Fist DC (feats chapter, p. 136): 10 + 1/2 total character level + Wis modifier - the
     * monk's bonus feat doesn't change the DC formula, only who gets it for free and how many
     * uses/day it grants (see [stunningFistUsesPerDay]). Takes total character level, not monk
     * level, since the feat scales off character level for every class that can take it.
     */
    fun stunningFistDC(characterLevel: Int, wisModifier: Int): Int = 10 + characterLevel / 2 + wisModifier

    /** Special (p. 136): monk level uses/day, +1 per 4 levels in non-monk classes. */
    fun stunningFistUsesPerDay(monkLevel: Int, nonMonkClassLevels: Int): Int =
        if (monkLevel < 1) 0 else monkLevel + nonMonkClassLevels / 4

    /** Condition menu unlocked at 4/8/12/16/20 (replaces the plain "stunned" result). Reference only. */
    fun stunningFistConditionsUnlockedAt(level: Int): List<String> = buildList {
        if (level >= 4) add("Fatigued")
        if (level >= 8) add("Sickened (1 minute)")
        if (level >= 12) add("Staggered (1d6+1 rounds)")
        if (level >= 16) add("Permanently blinded or deafened")
        if (level >= 20) add("Paralyzed (1d6+1 rounds)")
    }

    /** Wholeness of Body (Su), 7th level: heals HP equal to monk level, costs 2 ki points. */
    fun wholenessOfBodyHealAmount(level: Int): Int = if (level < 7) 0 else level

    /** Diamond Soul (Ex), 13th level: SR = monk level + 10. Wireable directly to `CharacterSheet.spellResistance`. */
    fun diamondSoulSpellResistance(level: Int): Int? = if (level < 13) null else level + 10

    /** Quivering Palm (Su), 15th level: DC = 10 + 1/2 monk level + Wis modifier. */
    fun quiveringPalmDC(level: Int, wisModifier: Int): Int? =
        if (level < 15) null else 10 + level / 2 + wisModifier

    /** High Jump (Ex), 5th level: monk level added to Acrobatics checks made to jump. Number only, see class doc comment. */
    fun highJumpAcrobaticsBonus(level: Int): Int = if (level < 5) 0 else level

    /** Slow Fall (Ex), from 4th level. Null at 20th level means "any distance." */
    fun slowFallDistanceFeet(level: Int): Int? = when {
        level >= 20 -> null
        level >= 18 -> 90
        level >= 16 -> 80
        level >= 14 -> 70
        level >= 12 -> 60
        level >= 10 -> 50
        level >= 8 -> 40
        level >= 6 -> 30
        level >= 4 -> 20
        else -> 0
    }

    fun hasAbundantStep(level: Int): Boolean = level >= 12
}

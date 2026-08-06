package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.SpellSchool
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Core Rulebook wizard Arcane School power numbers (6th Printing, pp. 79-82, verified via direct
 * PDF extraction, not memory). Which school is selected is already resolved by
 * `Character.wizardSpecialistSchool()` (`WizardChoicesEngine.kt`) - this engine only adds the
 * powers themselves.
 *
 * Partial-core scope, matching the precedent set by `InquisitorEngine.kt`/`SorcererBloodlineEngine.kt`/
 * `BardPerformanceEngine.kt`: four of the nine schools (Abjuration's Resistance, Divination's
 * Forewarned, Enchantment's Enchanting Smile, Transmutation's Physical Enhancement) grant an
 * always-on passive bonus with a daily-changeable choice (not a per-combat toggle - "chosen when
 * you prepare spells"), so those resolve to real `StatModifier`s. Abjuration's Protective Ward is a
 * genuine action/duration/resource toggle (mirrors Bard's Inspire Courage shape). Every other power
 * is a resource-pool action against a single target or an AoE debuff on enemies - out of scope for
 * this project's single-character modifier resolution (needs an encounter-action resolver, or in
 * several cases targets someone other than the wizard). Their numbers are still exposed as pure
 * functions rather than left undiscoverable.
 */
object WizardArcaneSchoolEngine {

    fun wizardLevel(character: Character): Int =
        character.levels.count { it.classId == "wizard" }

    private val energyTargets: Map<String, StatTarget> = mapOf(
        "acid" to StatTarget.RESISTANCE_ACID,
        "cold" to StatTarget.RESISTANCE_COLD,
        "electricity" to StatTarget.RESISTANCE_ELECTRICITY,
        "fire" to StatTarget.RESISTANCE_FIRE,
        "sonic" to StatTarget.RESISTANCE_SONIC,
    )

    // --- Abjuration ---

    /** Resistance: 5 at 1st, 10 at 11th, immunity (approximated as 30, same convention used project-wide) at 20th. */
    fun abjurationResistanceAmount(level: Int): Int = when {
        level < 1 -> 0
        level < 11 -> 5
        level < 20 -> 10
        else -> 30
    }

    fun abjurationResistanceModifiers(level: Int, energyType: String?): List<StatModifier> {
        val target = energyType?.let { energyTargets[it] } ?: return emptyList()
        val amount = abjurationResistanceAmount(level)
        if (amount <= 0) return emptyList()
        return listOf(StatModifier(target, amount))
    }

    /** Protective Ward: +1 deflection AC at 1st, +1 per 5 levels, uses/day = 3 + Int mod, duration = Int mod rounds. */
    fun protectiveWardDeflectionBonus(level: Int): Int = if (level < 1) 0 else 1 + (level - 1) / 5

    fun protectiveWardUsesPerDay(intModifier: Int): Int = (3 + intModifier).coerceAtLeast(0)

    fun protectiveWardDurationRounds(intModifier: Int): Int = intModifier.coerceAtLeast(0)

    fun protectiveWardModifiers(level: Int): List<StatModifier> {
        val bonus = protectiveWardDeflectionBonus(level)
        if (bonus <= 0) return emptyList()
        return listOf(
            StatModifier(StatTarget.ARMOR_CLASS, bonus, bonusType = BonusType.DEFLECTION),
            StatModifier(StatTarget.TOUCH_ARMOR_CLASS, bonus, bonusType = BonusType.DEFLECTION),
        )
    }

    /** Energy Absorption: 3x wizard level pool per day, from 6th. Not a StatModifier - a damage-mitigation pool, like Protection from Energy's charges. */
    fun energyAbsorptionPerDay(level: Int): Int = if (level < 6) 0 else 3 * level

    // --- Conjuration (all resource/action - numbers only) ---

    fun conjurationAcidDartUsesPerDay(intModifier: Int): Int = (3 + intModifier).coerceAtLeast(0)
    fun conjurationAcidDartDamageBonus(level: Int): Int = level / 2
    fun conjurationDimensionalStepsFeetPerDay(level: Int): Int = if (level < 8) 0 else 30 * level

    // --- Divination ---

    /** Forewarned: always act in the surprise round (flag) + initiative bonus = 1/2 level (min +1); natural-20 initiative at 20th (not modeled - a roll-result override, not a flat number). */
    fun divinationAlwaysActsInSurprise(level: Int): Boolean = level >= 1

    fun divinationForewarnedInitiativeBonus(level: Int): Int = if (level < 1) 0 else maxOf(1, level / 2)

    fun divinationForewarnedModifiers(level: Int): List<StatModifier> {
        val bonus = divinationForewarnedInitiativeBonus(level)
        if (bonus <= 0) return emptyList()
        return listOf(StatModifier(StatTarget.INITIATIVE, bonus, bonusType = BonusType.UNTYPED))
    }

    /** Diviner's Fortune: touches an ally, not self - number only, same limitation as Bard's Inspire Competence. */
    fun divinationFortuneUsesPerDay(intModifier: Int): Int = (3 + intModifier).coerceAtLeast(0)

    // --- Enchantment ---

    /** Enchanting Smile: +2 at 1st, +1 per 5 levels, capped +6 at 20th (an early-pulled-in final tier, verified against the book's own explicit "+6 at 20th"). */
    fun enchantmentSmileBonus(level: Int): Int = when {
        level < 1 -> 0
        level < 6 -> 2
        level < 11 -> 3
        level < 16 -> 4
        level < 20 -> 5
        else -> 6
    }

    fun enchantmentSmileModifiers(level: Int): List<StatModifier> {
        val bonus = enchantmentSmileBonus(level)
        if (bonus <= 0) return emptyList()
        return listOf("bluff", "diplomacy", "intimidate").map {
            StatModifier(StatTarget.SKILL, bonus, skillId = it, bonusType = BonusType.ENHANCEMENT)
        }
    }

    fun enchantmentDazingTouchUsesPerDay(intModifier: Int): Int = (3 + intModifier).coerceAtLeast(0)
    fun enchantmentAuraOfDespairRoundsPerDay(level: Int): Int = if (level < 8) 0 else level

    // --- Evocation (resource/spell-scoped - numbers only, no general DAMAGE modifier to avoid over-applying to non-evocation damage) ---

    fun evocationIntenseSpellsBonus(level: Int): Int = if (level < 1) 0 else maxOf(1, level / 2)
    fun evocationForceMissileUsesPerDay(intModifier: Int): Int = (3 + intModifier).coerceAtLeast(0)
    fun evocationElementalWallRoundsPerDay(level: Int): Int = if (level < 8) 0 else level

    // --- Illusion (spell-duration/resource - numbers only) ---

    fun illusionExtendedDurationBonusRounds(level: Int): Int = if (level < 1) 0 else maxOf(1, level / 2)
    fun illusionBlindingRayUsesPerDay(intModifier: Int): Int = (3 + intModifier).coerceAtLeast(0)
    fun illusionInvisibilityFieldRoundsPerDay(level: Int): Int = if (level < 8) 0 else level

    // --- Necromancy (resource - numbers only) ---

    fun necromancyPowerOverUndeadUsesPerDay(intModifier: Int): Int = (3 + intModifier).coerceAtLeast(0)
    fun necromancyGraveTouchUsesPerDay(intModifier: Int): Int = (3 + intModifier).coerceAtLeast(0)
    fun necromancyLifeSightRoundsPerDay(level: Int): Int = if (level < 8) 0 else level

    /** Life Sight range: 10 ft at 8th, 20 at 12th, +10 per 4 levels beyond 12th. */
    fun necromancyLifeSightRange(level: Int): Int = when {
        level < 8 -> 0
        level < 12 -> 10
        else -> 20 + 10 * ((level - 12) / 4)
    }

    // --- Transmutation ---

    /** Physical Enhancement: +1 at 1st, +1 per 5 levels, capped +5 at 20th (same early-pulled-in final tier as Enchanting Smile). */
    fun transmutationEnhancementBonus(level: Int): Int = when {
        level < 1 -> 0
        level < 6 -> 1
        level < 11 -> 2
        level < 16 -> 3
        level < 20 -> 4
        else -> 5
    }

    private val physicalAbilityTargets: Map<Ability, StatTarget> = mapOf(
        Ability.STR to StatTarget.ABILITY_STR,
        Ability.DEX to StatTarget.ABILITY_DEX,
        Ability.CON to StatTarget.ABILITY_CON,
    )

    /** At 20th the power applies to two physical scores at once - callers pass one or two abilities. */
    fun transmutationEnhancementModifiers(level: Int, abilities: List<Ability>): List<StatModifier> {
        val bonus = transmutationEnhancementBonus(level)
        if (bonus <= 0) return emptyList()
        val allowed = if (level >= 20) 2 else 1
        return abilities.take(allowed).mapNotNull { ability ->
            physicalAbilityTargets[ability]?.let { StatModifier(it, bonus, bonusType = BonusType.ENHANCEMENT) }
        }
    }

    fun transmutationTelekineticFistUsesPerDay(intModifier: Int): Int = (3 + intModifier).coerceAtLeast(0)
    fun transmutationChangeShapeRoundsPerDay(level: Int): Int = if (level < 8) 0 else level

    // --- Universalist (resource - numbers only) ---

    fun universalistHandOfApprenticeUsesPerDay(intModifier: Int): Int = (3 + intModifier).coerceAtLeast(0)
    fun universalistMetamagicMasteryUsesPerDay(level: Int): Int = if (level < 8) 0 else 1 + (level - 8) / 2

    /**
     * Always-on passive modifiers for the character's specialist school (Resistance/Forewarned/
     * Enchanting Smile/Physical Enhancement only - see class doc comment). Universalists and the
     * other five schools return empty here; Protective Ward is a separate toggle, not included.
     */
    fun schoolPassiveModifiers(
        school: SpellSchool?,
        level: Int,
        resistanceEnergyType: String? = null,
        physicalAbilities: List<Ability> = emptyList(),
    ): List<StatModifier> = when (school) {
        SpellSchool.ABJURATION -> abjurationResistanceModifiers(level, resistanceEnergyType)
        SpellSchool.DIVINATION -> divinationForewarnedModifiers(level)
        SpellSchool.ENCHANTMENT -> enchantmentSmileModifiers(level)
        SpellSchool.TRANSMUTATION -> transmutationEnhancementModifiers(level, physicalAbilities)
        else -> emptyList()
    }
}

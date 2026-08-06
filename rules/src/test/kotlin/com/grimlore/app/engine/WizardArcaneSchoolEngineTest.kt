package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.SpellSchool
import com.grimlore.app.model.StatTarget
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies WizardArcaneSchoolEngine's numeric formulas against Core Rulebook (6th Printing),
 * pp. 79-82, hand-checked at every breakpoint, not just the growth formula.
 */
class WizardArcaneSchoolEngineTest {

    @Test
    fun `abjuration resistance is 5 then 10 at 11th then immunity approximated at 20th`() {
        assertEquals(0, WizardArcaneSchoolEngine.abjurationResistanceAmount(0))
        assertEquals(5, WizardArcaneSchoolEngine.abjurationResistanceAmount(1))
        assertEquals(5, WizardArcaneSchoolEngine.abjurationResistanceAmount(10))
        assertEquals(10, WizardArcaneSchoolEngine.abjurationResistanceAmount(11))
        assertEquals(10, WizardArcaneSchoolEngine.abjurationResistanceAmount(19))
        assertEquals(30, WizardArcaneSchoolEngine.abjurationResistanceAmount(20))

        assertEquals(emptyList<Any>(), WizardArcaneSchoolEngine.abjurationResistanceModifiers(11, null))
        val mods = WizardArcaneSchoolEngine.abjurationResistanceModifiers(11, "fire")
        assertEquals(listOf(StatTarget.RESISTANCE_FIRE to 10), mods.map { it.target to it.amount })
    }

    @Test
    fun `protective ward deflection scales every five levels and pool numbers use Int modifier`() {
        assertEquals(1, WizardArcaneSchoolEngine.protectiveWardDeflectionBonus(1))
        assertEquals(1, WizardArcaneSchoolEngine.protectiveWardDeflectionBonus(5))
        assertEquals(2, WizardArcaneSchoolEngine.protectiveWardDeflectionBonus(6))
        // No explicit "capped at 20th" text for Protective Ward (unlike Enchanting Smile/Physical
        // Enhancement) - at level 20 it's still the level-16 tier, not a rounded-up +5.
        assertEquals(4, WizardArcaneSchoolEngine.protectiveWardDeflectionBonus(20))

        assertEquals(6, WizardArcaneSchoolEngine.protectiveWardUsesPerDay(intModifier = 3))
        assertEquals(0, WizardArcaneSchoolEngine.protectiveWardUsesPerDay(intModifier = -5))
        assertEquals(3, WizardArcaneSchoolEngine.protectiveWardDurationRounds(intModifier = 3))

        val mods = WizardArcaneSchoolEngine.protectiveWardModifiers(6)
        assertEquals(2, mods.size)
        assertTrue(mods.all { it.amount == 2 && it.bonusType == BonusType.DEFLECTION })
        assertEquals(setOf(StatTarget.ARMOR_CLASS, StatTarget.TOUCH_ARMOR_CLASS), mods.map { it.target }.toSet())
    }

    @Test
    fun `energy absorption is three times wizard level starting at 6th`() {
        assertEquals(0, WizardArcaneSchoolEngine.energyAbsorptionPerDay(5))
        assertEquals(18, WizardArcaneSchoolEngine.energyAbsorptionPerDay(6))
        assertEquals(60, WizardArcaneSchoolEngine.energyAbsorptionPerDay(20))
    }

    @Test
    fun `divination forewarned grants initiative and the surprise round flag from 1st`() {
        assertFalse(WizardArcaneSchoolEngine.divinationAlwaysActsInSurprise(0))
        assertTrue(WizardArcaneSchoolEngine.divinationAlwaysActsInSurprise(1))

        assertEquals(1, WizardArcaneSchoolEngine.divinationForewarnedInitiativeBonus(1))
        assertEquals(1, WizardArcaneSchoolEngine.divinationForewarnedInitiativeBonus(2))
        assertEquals(2, WizardArcaneSchoolEngine.divinationForewarnedInitiativeBonus(4))
        assertEquals(10, WizardArcaneSchoolEngine.divinationForewarnedInitiativeBonus(20))

        val mods = WizardArcaneSchoolEngine.divinationForewarnedModifiers(4)
        assertEquals(listOf(StatTarget.INITIATIVE to 2), mods.map { it.target to it.amount })
    }

    @Test
    fun `enchanting smile matches the book's own explicit breakpoints including the capped 20th tier`() {
        val expected = mapOf(1 to 2, 5 to 2, 6 to 3, 10 to 3, 11 to 4, 15 to 4, 16 to 5, 19 to 5, 20 to 6)
        expected.forEach { (level, bonus) ->
            assertEquals("level $level", bonus, WizardArcaneSchoolEngine.enchantmentSmileBonus(level))
        }
        val mods = WizardArcaneSchoolEngine.enchantmentSmileModifiers(1)
        assertEquals(3, mods.size)
        assertTrue(mods.all { it.amount == 2 && it.bonusType == BonusType.ENHANCEMENT })
        assertEquals(setOf("bluff", "diplomacy", "intimidate"), mods.map { it.skillId }.toSet())
    }

    @Test
    fun `transmutation physical enhancement caps at plus five and grants two abilities only at 20th`() {
        val expected = mapOf(1 to 1, 5 to 1, 6 to 2, 10 to 2, 11 to 3, 15 to 3, 16 to 4, 19 to 4, 20 to 5)
        expected.forEach { (level, bonus) ->
            assertEquals("level $level", bonus, WizardArcaneSchoolEngine.transmutationEnhancementBonus(level))
        }

        val below20 = WizardArcaneSchoolEngine.transmutationEnhancementModifiers(10, listOf(Ability.STR, Ability.DEX))
        assertEquals(1, below20.size) // only the first ability applies below 20th
        assertEquals(StatTarget.ABILITY_STR, below20[0].target)
        assertEquals(2, below20[0].amount)

        val at20 = WizardArcaneSchoolEngine.transmutationEnhancementModifiers(20, listOf(Ability.STR, Ability.DEX))
        assertEquals(2, at20.size)
        assertEquals(setOf(StatTarget.ABILITY_STR, StatTarget.ABILITY_DEX), at20.map { it.target }.toSet())
        assertTrue(at20.all { it.amount == 5 })
    }

    @Test
    fun `life sight range steps up at 12th and every four levels after`() {
        assertEquals(0, WizardArcaneSchoolEngine.necromancyLifeSightRange(7))
        assertEquals(10, WizardArcaneSchoolEngine.necromancyLifeSightRange(8))
        assertEquals(10, WizardArcaneSchoolEngine.necromancyLifeSightRange(11))
        assertEquals(20, WizardArcaneSchoolEngine.necromancyLifeSightRange(12))
        assertEquals(30, WizardArcaneSchoolEngine.necromancyLifeSightRange(16))
        assertEquals(40, WizardArcaneSchoolEngine.necromancyLifeSightRange(20))
    }

    @Test
    fun `school passive modifiers dispatch only for the four always-on schools`() {
        assertEquals(
            WizardArcaneSchoolEngine.abjurationResistanceModifiers(11, "cold"),
            WizardArcaneSchoolEngine.schoolPassiveModifiers(SpellSchool.ABJURATION, 11, resistanceEnergyType = "cold"),
        )
        assertEquals(
            WizardArcaneSchoolEngine.divinationForewarnedModifiers(5),
            WizardArcaneSchoolEngine.schoolPassiveModifiers(SpellSchool.DIVINATION, 5),
        )
        assertEquals(
            WizardArcaneSchoolEngine.enchantmentSmileModifiers(5),
            WizardArcaneSchoolEngine.schoolPassiveModifiers(SpellSchool.ENCHANTMENT, 5),
        )
        assertEquals(
            WizardArcaneSchoolEngine.transmutationEnhancementModifiers(5, listOf(Ability.CON)),
            WizardArcaneSchoolEngine.schoolPassiveModifiers(SpellSchool.TRANSMUTATION, 5, physicalAbilities = listOf(Ability.CON)),
        )
        // Every resource/action-only school (and universalist/null) has no passive self-modifier.
        assertEquals(emptyList<Any>(), WizardArcaneSchoolEngine.schoolPassiveModifiers(SpellSchool.EVOCATION, 20))
        assertEquals(emptyList<Any>(), WizardArcaneSchoolEngine.schoolPassiveModifiers(SpellSchool.CONJURATION, 20))
        assertEquals(emptyList<Any>(), WizardArcaneSchoolEngine.schoolPassiveModifiers(SpellSchool.ILLUSION, 20))
        assertEquals(emptyList<Any>(), WizardArcaneSchoolEngine.schoolPassiveModifiers(SpellSchool.NECROMANCY, 20))
        assertEquals(emptyList<Any>(), WizardArcaneSchoolEngine.schoolPassiveModifiers(SpellSchool.UNIVERSAL, 20))
        assertEquals(emptyList<Any>(), WizardArcaneSchoolEngine.schoolPassiveModifiers(null, 20))
    }

    @Test
    fun `content catalog covers all nine schools worth of reference summaries`() {
        assertEquals(9, com.grimlore.app.content.WizardArcaneSchools.schoolPowerSummaries.size)
        assertEquals(5, com.grimlore.app.content.WizardArcaneSchools.resistanceEnergies.size)
        assertEquals(3, com.grimlore.app.content.WizardArcaneSchools.physicalAbilities.size)
    }
}

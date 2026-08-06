package com.grimlore.app.engine

import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.Size
import com.grimlore.app.model.StatTarget
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies MonkEngine's numeric formulas against Core Rulebook (6th Printing) Table 3-10, p. 58,
 * and the Small/Large unarmed damage sidebar, hand-checked at every breakpoint.
 */
class MonkEngineTest {

    @Test
    fun `unarmed damage die scales by level and size`() {
        assertEquals("1d6", MonkEngine.unarmedDamageDie(1, Size.MEDIUM))
        assertEquals("1d8", MonkEngine.unarmedDamageDie(4, Size.MEDIUM))
        assertEquals("1d10", MonkEngine.unarmedDamageDie(8, Size.MEDIUM))
        assertEquals("2d6", MonkEngine.unarmedDamageDie(12, Size.MEDIUM))
        assertEquals("2d8", MonkEngine.unarmedDamageDie(16, Size.MEDIUM))
        assertEquals("2d10", MonkEngine.unarmedDamageDie(20, Size.MEDIUM))

        assertEquals("1d4", MonkEngine.unarmedDamageDie(1, Size.SMALL))
        assertEquals("2d8", MonkEngine.unarmedDamageDie(20, Size.SMALL))
        assertEquals("1d8", MonkEngine.unarmedDamageDie(1, Size.LARGE))
        assertEquals("4d8", MonkEngine.unarmedDamageDie(20, Size.LARGE))
    }

    @Test
    fun `AC bonus scales at 4th 8th 12th 16th and 20th`() {
        assertEquals(0, MonkEngine.acBonusAmount(3))
        assertEquals(1, MonkEngine.acBonusAmount(4))
        assertEquals(1, MonkEngine.acBonusAmount(7))
        assertEquals(2, MonkEngine.acBonusAmount(8))
        assertEquals(3, MonkEngine.acBonusAmount(12))
        assertEquals(4, MonkEngine.acBonusAmount(16))
        assertEquals(5, MonkEngine.acBonusAmount(20))
    }

    @Test
    fun `fast movement scales at 3rd 6th 9th 12th and 16th`() {
        assertEquals(0, MonkEngine.fastMovementBonus(2))
        assertEquals(10, MonkEngine.fastMovementBonus(3))
        assertEquals(10, MonkEngine.fastMovementBonus(5))
        assertEquals(20, MonkEngine.fastMovementBonus(6))
        assertEquals(20, MonkEngine.fastMovementBonus(8))
        assertEquals(30, MonkEngine.fastMovementBonus(9))
        assertEquals(30, MonkEngine.fastMovementBonus(11))
        assertEquals(40, MonkEngine.fastMovementBonus(12))
        assertEquals(50, MonkEngine.fastMovementBonus(16))
        assertEquals(60, MonkEngine.fastMovementBonus(20))
    }

    @Test
    fun `still mind grants plus two vs enchantment from 3rd level`() {
        assertTrue(MonkEngine.stillMindModifiers(2).isEmpty())
        val mods = MonkEngine.stillMindModifiers(3)
        assertEquals(listOf(StatTarget.SAVE_WILL to 2), mods.map { it.target to it.amount })
        assertEquals(ModifierCondition.AGAINST_ENCHANTMENT, mods[0].condition)
    }

    @Test
    fun `stunning fist DC uses total character level not monk level`() {
        assertEquals(10 + 5 + 3, MonkEngine.stunningFistDC(10, 3))
        assertEquals(10 + 6 + 2, MonkEngine.stunningFistDC(12, 2))
    }

    @Test
    fun `stunning fist uses per day is monk level plus one per four non-monk levels`() {
        assertEquals(5, MonkEngine.stunningFistUsesPerDay(5, 0))
        assertEquals(7, MonkEngine.stunningFistUsesPerDay(5, 8))
        assertEquals(0, MonkEngine.stunningFistUsesPerDay(0, 4))
    }

    @Test
    fun `stunning fist condition menu unlocks every four levels`() {
        assertTrue(MonkEngine.stunningFistConditionsUnlockedAt(3).isEmpty())
        assertEquals(1, MonkEngine.stunningFistConditionsUnlockedAt(4).size)
        assertEquals(5, MonkEngine.stunningFistConditionsUnlockedAt(20).size)
    }

    @Test
    fun `wholeness of body heals monk level HP from 7th level`() {
        assertEquals(0, MonkEngine.wholenessOfBodyHealAmount(6))
        assertEquals(7, MonkEngine.wholenessOfBodyHealAmount(7))
        assertEquals(20, MonkEngine.wholenessOfBodyHealAmount(20))
    }

    @Test
    fun `diamond soul grants spell resistance from 13th level`() {
        assertNull(MonkEngine.diamondSoulSpellResistance(12))
        assertEquals(23, MonkEngine.diamondSoulSpellResistance(13))
    }

    @Test
    fun `quivering palm DC available from 15th level`() {
        assertNull(MonkEngine.quiveringPalmDC(14, 4))
        assertEquals(10 + 7 + 4, MonkEngine.quiveringPalmDC(15, 4))
    }

    @Test
    fun `slow fall distance scales and becomes unlimited at 20th`() {
        assertEquals(0, MonkEngine.slowFallDistanceFeet(3))
        assertEquals(20, MonkEngine.slowFallDistanceFeet(4))
        assertEquals(90, MonkEngine.slowFallDistanceFeet(18))
        assertNull(MonkEngine.slowFallDistanceFeet(20))
    }

    @Test
    fun `abundant step and high jump gate correctly`() {
        assertTrue(MonkEngine.hasAbundantStep(12))
        assertEquals(0, MonkEngine.highJumpAcrobaticsBonus(4))
        assertEquals(5, MonkEngine.highJumpAcrobaticsBonus(5))
    }
}

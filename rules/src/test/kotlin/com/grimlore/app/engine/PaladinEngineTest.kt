package com.grimlore.app.engine

import com.grimlore.app.model.StatTarget
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies PaladinEngine's numeric formulas against Core Rulebook (6th Printing), pp. 61-64,
 * hand-checked at every breakpoint.
 */
class PaladinEngineTest {

    @Test
    fun `lay on hands uses per day is half level plus charisma modifier from 2nd level`() {
        assertEquals(0, PaladinEngine.layOnHandsUsesPerDay(1, 4))
        assertEquals(1 + 3, PaladinEngine.layOnHandsUsesPerDay(2, 3))
        assertEquals(6 + 3, PaladinEngine.layOnHandsUsesPerDay(12, 3))
        // negative Cha can't push uses below 0
        assertEquals(0, PaladinEngine.layOnHandsUsesPerDay(2, -5))
    }

    @Test
    fun `lay on hands heals 1d6 per two paladin levels`() {
        assertEquals(0, PaladinEngine.layOnHandsHealDiceCount(1))
        assertEquals(1, PaladinEngine.layOnHandsHealDiceCount(2))
        assertEquals(1, PaladinEngine.layOnHandsHealDiceCount(3))
        assertEquals(6, PaladinEngine.layOnHandsHealDiceCount(12))
    }

    @Test
    fun `smite evil uses per day scale every 3 levels capped at 7`() {
        assertEquals(1, PaladinEngine.smiteEvilUsesPerDay(1))
        assertEquals(1, PaladinEngine.smiteEvilUsesPerDay(3))
        assertEquals(2, PaladinEngine.smiteEvilUsesPerDay(4))
        assertEquals(7, PaladinEngine.smiteEvilUsesPerDay(19))
        assertEquals(7, PaladinEngine.smiteEvilUsesPerDay(20))
    }

    @Test
    fun `smite evil damage bonus doubles against evil outsiders dragons and undead`() {
        assertEquals(5, PaladinEngine.smiteEvilDamageBonus(5, targetIsOutsiderDragonOrUndead = false))
        assertEquals(10, PaladinEngine.smiteEvilDamageBonus(5, targetIsOutsiderDragonOrUndead = true))
    }

    @Test
    fun `channel positive energy dice and DC match the universal channel energy formula`() {
        assertEquals(0, PaladinEngine.channelPositiveEnergyDiceCount(3))
        assertEquals(2, PaladinEngine.channelPositiveEnergyDiceCount(4))
        assertEquals(6, PaladinEngine.channelPositiveEnergyDiceCount(12))
        assertEquals(10, PaladinEngine.channelPositiveEnergyDiceCount(19))

        assertEquals(0, PaladinEngine.channelPositiveEnergyDC(3, 3))
        assertEquals(10 + 6 + 3, PaladinEngine.channelPositiveEnergyDC(12, 3))
    }

    @Test
    fun `divine bond weapon path scales enhancement bonus and uses per day`() {
        assertEquals(0, PaladinEngine.divineBondWeaponEnhancementBonus(4))
        assertEquals(1, PaladinEngine.divineBondWeaponEnhancementBonus(5))
        assertEquals(2, PaladinEngine.divineBondWeaponEnhancementBonus(8))
        assertEquals(6, PaladinEngine.divineBondWeaponEnhancementBonus(20))

        assertEquals(0, PaladinEngine.divineBondUsesPerDay(4))
        assertEquals(1, PaladinEngine.divineBondUsesPerDay(5))
        assertEquals(4, PaladinEngine.divineBondUsesPerDay(17))
        assertEquals(4, PaladinEngine.divineBondUsesPerDay(20))
    }

    @Test
    fun `aura of righteousness DR is superseded by holy champion DR`() {
        assertTrue(PaladinEngine.damageReductionModifiers(16).isEmpty())
        val righteous = PaladinEngine.damageReductionModifiers(17)
        assertEquals(listOf(StatTarget.DAMAGE_REDUCTION to 5), righteous.map { it.target to it.amount })
        assertEquals("evil", righteous[0].descriptor)

        val holyChampion = PaladinEngine.damageReductionModifiers(20)
        assertEquals(listOf(StatTarget.DAMAGE_REDUCTION to 10), holyChampion.map { it.target to it.amount })
        assertEquals("evil", holyChampion[0].descriptor)
    }

    @Test
    fun `aura of faith activates at 14th level`() {
        assertFalse(PaladinEngine.auraOfFaithWeaponsCountAsGoodAligned(13))
        assertTrue(PaladinEngine.auraOfFaithWeaponsCountAsGoodAligned(14))
    }
}

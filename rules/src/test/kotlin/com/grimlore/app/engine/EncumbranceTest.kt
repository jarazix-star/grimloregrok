package com.grimlore.app.engine

import com.grimlore.app.model.EncumbranceLevel
import org.junit.Assert.assertEquals
import org.junit.Test

class EncumbranceTest {

    @Test
    fun `carrying capacity matches the core rulebook table at str 10`() {
        val (light, medium, heavy) = carryingCapacity(10)
        assertEquals(33.0, light, 0.0)
        assertEquals(66.0, medium, 0.0)
        assertEquals(100.0, heavy, 0.0)
    }

    @Test
    fun `carrying capacity table extends directly to str 29 without extrapolation`() {
        val (light, medium, heavy) = carryingCapacity(24)
        assertEquals(233.0, light, 0.0)
        assertEquals(466.0, medium, 0.0)
        assertEquals(700.0, heavy, 0.0)
    }

    @Test
    fun `tremendous strength anchors to the same ones digit between 20 and 29`() {
        val (light24, medium24, heavy24) = carryingCapacity(24)
        val (light34, medium34, heavy34) = carryingCapacity(34)
        val (light44, medium44, heavy44) = carryingCapacity(44)

        assertEquals(light24 * 4, light34, 0.0)
        assertEquals(medium24 * 4, medium34, 0.0)
        assertEquals(heavy24 * 4, heavy34, 0.0)

        assertEquals(light24 * 16, light44, 0.0)
        assertEquals(medium24 * 16, medium44, 0.0)
        assertEquals(heavy24 * 16, heavy44, 0.0)
    }

    @Test
    fun `load level rises from light to overloaded as weight increases`() {
        assertEquals(EncumbranceLevel.LIGHT, computeEncumbrance(30.0, 10).level)
        assertEquals(EncumbranceLevel.MEDIUM, computeEncumbrance(50.0, 10).level)
        assertEquals(EncumbranceLevel.HEAVY, computeEncumbrance(90.0, 10).level)
        assertEquals(EncumbranceLevel.OVERLOADED, computeEncumbrance(101.0, 10).level)
    }

    @Test
    fun `medium and heavy loads cap max dex and worsen check penalty`() {
        assertEquals(null, maxDexBonusForEncumbrance(EncumbranceLevel.LIGHT))
        assertEquals(3, maxDexBonusForEncumbrance(EncumbranceLevel.MEDIUM))
        assertEquals(1, maxDexBonusForEncumbrance(EncumbranceLevel.HEAVY))

        assertEquals(0, checkPenaltyForEncumbrance(EncumbranceLevel.LIGHT))
        assertEquals(-3, checkPenaltyForEncumbrance(EncumbranceLevel.MEDIUM))
        assertEquals(-6, checkPenaltyForEncumbrance(EncumbranceLevel.HEAVY))
    }

    @Test
    fun `medium or heavier load reduces a 30 foot speed to 20`() {
        assertEquals(30, speedForEncumbrance(30, EncumbranceLevel.LIGHT))
        assertEquals(20, speedForEncumbrance(30, EncumbranceLevel.MEDIUM))
        assertEquals(20, speedForEncumbrance(30, EncumbranceLevel.HEAVY))
    }

    @Test
    fun `speed reduction table covers non-standard base speeds too`() {
        assertEquals(15, speedForEncumbrance(20, EncumbranceLevel.MEDIUM))
        assertEquals(35, speedForEncumbrance(50, EncumbranceLevel.MEDIUM))
        assertEquals(80, speedForEncumbrance(120, EncumbranceLevel.HEAVY))
    }
}

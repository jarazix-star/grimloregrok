package com.grimlore.app.engine

import com.grimlore.app.model.DiceExpression
import com.grimlore.app.model.DiceGroup
import com.grimlore.app.model.RollMode
import com.grimlore.app.model.RollRequest
import com.grimlore.app.model.RollSource
import com.grimlore.app.model.SurgeDie
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class DiceEngineTest {
    @Test
    fun `parses weapon and repeated spell expressions`() {
        assertEquals(DiceGroup(1, 8, 4), parseDiceExpression("1d8+4")!!.groups.single())
        assertEquals(DiceGroup(1, 4, 1, 5), parseDiceExpression("5 × (1d4+1)")!!.groups.single())
        assertNull(parseDiceExpression("1d6 per level"))
    }

    @Test
    fun `rolls damage with group and situational modifiers`() {
        val parsed = parseDiceExpression("2d6+3")
        assertNotNull(parsed)
        val expression = parsed as DiceExpression
        val values = ArrayDeque(listOf(4, 6))
        val result = rollDice(
            RollRequest("Longsword damage", RollSource.DAMAGE, expression, situationalModifier = 2),
            nextDie = { values.removeFirst() },
            timestampMillis = 10,
            id = "roll-1",
        )
        assertEquals(15, result.total)
        assertEquals("2d6+3 [4, 6] +2 Situational = 15", result.breakdown)
    }

    @Test
    fun `fractional result multipliers round down before situational modifiers`() {
        val expression = parseDiceExpression("1d8+5")!!.copy(
            resultMultiplierNumerator = 3,
            resultMultiplierDenominator = 2,
        )
        val result = rollDice(
            RollRequest("Empowered healing", RollSource.HEALING, expression, situationalModifier = 2),
            nextDie = { 4 },
        )

        assertEquals(15, result.total)
        assertEquals("(1d8+5) × 3/2 [4] +2 Situational = 15", result.breakdown)
    }

    @Test
    fun `fortune and misfortune keep the correct d20`() {
        fun result(mode: RollMode): Int {
            val values = ArrayDeque(listOf(5, 17))
            return rollDice(
                RollRequest("Reflex", RollSource.SAVING_THROW, d20Expression(7), mode),
                nextDie = { values.removeFirst() },
            ).total
        }
        assertEquals(24, result(RollMode.ROLL_TWICE_KEEP_HIGHER))
        assertEquals(12, result(RollMode.ROLL_TWICE_KEEP_LOWER))
    }

    @Test
    fun `take ten and take twenty remain explicit`() {
        val take10 = rollDice(RollRequest("Perception", RollSource.SKILL, d20Expression(9), RollMode.TAKE_10))
        val take20 = rollDice(RollRequest("Perception", RollSource.SKILL, d20Expression(9), RollMode.TAKE_20))
        assertEquals(19, take10.total)
        assertEquals(29, take20.total)
        assertEquals(true, take10.dice.single().synthetic)
    }

    @Test
    fun `mythic surge adds the tier's die to a d20 roll but not to pure damage`() {
        val attack = rollDice(RollRequest("Longsword attack", RollSource.ATTACK, d20Expression(6)), nextDie = { 11 })
        assertTrue(isSurgeEligible(attack))
        val surged = applyMythicSurge(attack, SurgeDie.D8, nextDie = { 5 })
        assertEquals(attack.total + 5, surged.total)
        assertEquals(2, surged.dice.size)

        val damage = rollDice(RollRequest("Longsword damage", RollSource.DAMAGE, parseDiceExpression("1d8+3")!!), nextDie = { 4 })
        assertFalse(isSurgeEligible(damage))
    }
}

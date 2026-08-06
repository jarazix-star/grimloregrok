package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import org.junit.Assert.assertEquals
import org.junit.Test

class PointBuyTest {

    @Test
    fun `standard 15-point buy scores cost the expected points`() {
        assertEquals(0, pointBuyCost(10))
        assertEquals(17, pointBuyCost(18))
        assertEquals(-4, pointBuyCost(7))
    }

    @Test
    fun `total cost sums across all six abilities`() {
        val scores = AbilityScores(
            mapOf(
                Ability.STR to 14, Ability.DEX to 14, Ability.CON to 14,
                Ability.INT to 10, Ability.WIS to 10, Ability.CHA to 10,
            ),
        )
        assertEquals(15, totalPointBuyCost(scores))
    }
}

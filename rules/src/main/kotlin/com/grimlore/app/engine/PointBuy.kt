package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores

private val POINT_BUY_COST_TABLE: Map<Int, Int> = mapOf(
    7 to -4, 8 to -2, 9 to -1, 10 to 0, 11 to 1, 12 to 2, 13 to 3,
    14 to 5, 15 to 7, 16 to 10, 17 to 13, 18 to 17,
)

/** Cost, in point-buy points, of setting a single ability score to [score]. Valid range is 7-18. */
fun pointBuyCost(score: Int): Int = POINT_BUY_COST_TABLE.getValue(score)

/** Total point-buy cost of a full set of base ability scores. */
fun totalPointBuyCost(scores: AbilityScores): Int =
    Ability.entries.sumOf { pointBuyCost(scores[it]) }

package com.grimlore.app.engine

import com.grimlore.app.model.EncumbranceLevel
import com.grimlore.app.model.EncumbranceResult

private val CARRYING_CAPACITY_TABLE: Map<Int, Triple<Double, Double, Double>> = mapOf(
    1 to Triple(3.0, 6.0, 10.0),
    2 to Triple(6.0, 13.0, 20.0),
    3 to Triple(10.0, 20.0, 30.0),
    4 to Triple(13.0, 26.0, 40.0),
    5 to Triple(16.0, 33.0, 50.0),
    6 to Triple(20.0, 40.0, 60.0),
    7 to Triple(23.0, 46.0, 70.0),
    8 to Triple(26.0, 53.0, 80.0),
    9 to Triple(30.0, 60.0, 90.0),
    10 to Triple(33.0, 66.0, 100.0),
    11 to Triple(38.0, 76.0, 115.0),
    12 to Triple(43.0, 86.0, 130.0),
    13 to Triple(50.0, 100.0, 150.0),
    14 to Triple(58.0, 116.0, 175.0),
    15 to Triple(66.0, 133.0, 200.0),
    16 to Triple(76.0, 153.0, 230.0),
    17 to Triple(86.0, 173.0, 260.0),
    18 to Triple(100.0, 200.0, 300.0),
    19 to Triple(116.0, 233.0, 350.0),
    20 to Triple(133.0, 266.0, 400.0),
    21 to Triple(153.0, 306.0, 460.0),
    22 to Triple(173.0, 346.0, 520.0),
    23 to Triple(200.0, 400.0, 600.0),
    24 to Triple(233.0, 466.0, 700.0),
    25 to Triple(266.0, 533.0, 800.0),
    26 to Triple(306.0, 613.0, 920.0),
    27 to Triple(346.0, 693.0, 1040.0),
    28 to Triple(400.0, 800.0, 1200.0),
    29 to Triple(466.0, 933.0, 1400.0),
)

private val SPEED_REDUCTION_TABLE: Map<Int, Int> = mapOf(
    5 to 5, 10 to 10, 15 to 10, 20 to 15, 25 to 20, 30 to 20,
    35 to 25, 40 to 30, 45 to 30, 50 to 35, 55 to 40, 60 to 40,
    65 to 45, 70 to 50, 75 to 50, 80 to 55, 85 to 60, 90 to 60,
    95 to 65, 100 to 70, 105 to 70, 110 to 75, 115 to 80, 120 to 80,
)

fun carryingCapacity(strength: Int): Triple<Double, Double, Double> {
    val str = strength.coerceAtLeast(1)
    if (str <= 29) return CARRYING_CAPACITY_TABLE.getValue(str)

    val onesDigit = str % 10
    val anchor = 20 + onesDigit
    val tensOver = (str - anchor) / 10
    val multiplier = Math.pow(4.0, tensOver.toDouble())
    val (light, medium, heavy) = CARRYING_CAPACITY_TABLE.getValue(anchor)
    return Triple(light * multiplier, medium * multiplier, heavy * multiplier)
}

fun computeEncumbrance(carriedWeight: Double, strength: Int): EncumbranceResult {
    val (light, medium, heavy) = carryingCapacity(strength)
    val level = when {
        carriedWeight <= light -> EncumbranceLevel.LIGHT
        carriedWeight <= medium -> EncumbranceLevel.MEDIUM
        carriedWeight <= heavy -> EncumbranceLevel.HEAVY
        else -> EncumbranceLevel.OVERLOADED
    }
    return EncumbranceResult(carriedWeight, light, medium, heavy, level)
}

fun maxDexBonusForEncumbrance(level: EncumbranceLevel): Int? = when (level) {
    EncumbranceLevel.LIGHT -> null
    EncumbranceLevel.MEDIUM -> 3
    EncumbranceLevel.HEAVY, EncumbranceLevel.OVERLOADED -> 1
}

fun checkPenaltyForEncumbrance(level: EncumbranceLevel): Int = when (level) {
    EncumbranceLevel.LIGHT -> 0
    EncumbranceLevel.MEDIUM -> -3
    EncumbranceLevel.HEAVY, EncumbranceLevel.OVERLOADED -> -6
}

fun speedForEncumbrance(baseSpeed: Int, level: EncumbranceLevel): Int {
    if (level == EncumbranceLevel.LIGHT) return baseSpeed
    return SPEED_REDUCTION_TABLE[baseSpeed] ?: baseSpeed
}

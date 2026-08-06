package com.grimlore.app.model

import kotlinx.serialization.Serializable

@Serializable
enum class RollSource {
    INITIATIVE,
    SAVING_THROW,
    SKILL,
    ATTACK,
    DAMAGE,
    HEALING,
    SPELL_EFFECT,
    CUSTOM,
}

/** Pathfinder-facing alternatives to a normal roll. */
@Serializable
enum class RollMode {
    NORMAL,
    ROLL_TWICE_KEEP_HIGHER,
    ROLL_TWICE_KEEP_LOWER,
    TAKE_10,
    TAKE_20,
}

@Serializable
data class DiceGroup(
    val count: Int,
    val sides: Int,
    val flatBonus: Int = 0,
    val instances: Int = 1,
)

@Serializable
data class DiceExpression(
    val groups: List<DiceGroup>,
    val modifier: Int = 0,
    /** Applied to the rolled subtotal before situational modifiers; Pathfinder rounds down. */
    val resultMultiplierNumerator: Int = 1,
    val resultMultiplierDenominator: Int = 1,
)

@Serializable
data class RollRequest(
    val title: String,
    val source: RollSource,
    val expression: DiceExpression,
    val mode: RollMode = RollMode.NORMAL,
    val situationalModifier: Int = 0,
    val situationalLabel: String = "Situational",
)

@Serializable
data class DieResult(
    val sides: Int,
    val value: Int,
    val kept: Boolean = true,
    val synthetic: Boolean = false,
)

@Serializable
data class RollResult(
    val id: String,
    val request: RollRequest,
    val dice: List<DieResult>,
    val total: Int,
    val breakdown: String,
    val timestampMillis: Long,
)

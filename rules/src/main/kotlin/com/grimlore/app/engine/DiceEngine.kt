package com.grimlore.app.engine

import com.grimlore.app.model.DiceExpression
import com.grimlore.app.model.DiceGroup
import com.grimlore.app.model.DieResult
import com.grimlore.app.model.RollMode
import com.grimlore.app.model.RollRequest
import com.grimlore.app.model.RollResult
import com.grimlore.app.model.SurgeDie
import java.util.UUID
import kotlin.random.Random

private val diceGroupPattern = Regex(
    pattern = "(?:(\\d+)[x×*]\\()?([0-9]*)d(\\d+)([+-]\\d+)?\\)?",
    option = RegexOption.IGNORE_CASE,
)

/**
 * Parses Grimlore's roll-ready expressions, including `1d8+4` and
 * `5 × (1d4+1)`. Returns null rather than guessing at ambiguous rules text.
 */
fun parseDiceExpression(notation: String): DiceExpression? {
    val compact = notation.replace(" ", "")
    val matches = diceGroupPattern.findAll(compact).toList()
    if (matches.isEmpty()) return null
    val consumed = matches.joinToString("") { it.value }
    if (consumed != compact) return null

    val groups = matches.map { match ->
        val instances = match.groupValues[1].toIntOrNull() ?: 1
        val count = match.groupValues[2].toIntOrNull() ?: 1
        val sides = match.groupValues[3].toIntOrNull() ?: return null
        val flatBonus = match.groupValues[4].toIntOrNull() ?: 0
        if (instances !in 1..100 || count !in 1..100 || sides !in 2..1000) return null
        DiceGroup(count = count, sides = sides, flatBonus = flatBonus, instances = instances)
    }
    return DiceExpression(groups)
}

fun d20Expression(modifier: Int = 0) = DiceExpression(
    groups = listOf(DiceGroup(count = 1, sides = 20)),
    modifier = modifier,
)

private fun formatBaseDiceExpression(expression: DiceExpression): String = buildString {
    append(expression.groups.joinToString(" + ") { group ->
        val single = buildString {
            append(group.count).append('d').append(group.sides)
            if (group.flatBonus > 0) append('+').append(group.flatBonus)
            if (group.flatBonus < 0) append(group.flatBonus)
        }
        if (group.instances > 1) "${group.instances} × ($single)" else single
    })
    if (expression.modifier > 0) append('+').append(expression.modifier)
    if (expression.modifier < 0) append(expression.modifier)
}

fun formatDiceExpression(expression: DiceExpression): String {
    val base = formatBaseDiceExpression(expression)
    return if (expression.resultMultiplierNumerator == expression.resultMultiplierDenominator) base
    else "($base) × ${expression.resultMultiplierNumerator}/${expression.resultMultiplierDenominator}"
}

fun rollDice(
    request: RollRequest,
    nextDie: (Int) -> Int = { sides -> Random.nextInt(1, sides + 1) },
    timestampMillis: Long = System.currentTimeMillis(),
    id: String = UUID.randomUUID().toString(),
): RollResult {
    require(request.expression.groups.isNotEmpty()) { "At least one dice group is required" }
    require(request.expression.resultMultiplierNumerator > 0 && request.expression.resultMultiplierDenominator > 0) {
        "Result multiplier must be positive"
    }
    val isSingleD20 = request.expression.groups.singleOrNull()?.let {
        it.count == 1 && it.sides == 20 && it.instances == 1 && it.flatBonus == 0
    } == true
    require(request.mode == RollMode.NORMAL || isSingleD20) {
        "Roll-twice and take-value modes only apply to a single d20"
    }

    val dice = mutableListOf<DieResult>()
    var diceAndGroupTotal = 0
    if (isSingleD20 && request.mode != RollMode.NORMAL) {
        when (request.mode) {
            RollMode.ROLL_TWICE_KEEP_HIGHER, RollMode.ROLL_TWICE_KEEP_LOWER -> {
                val first = checkedDie(nextDie, 20)
                val second = checkedDie(nextDie, 20)
                val keepFirst = if (request.mode == RollMode.ROLL_TWICE_KEEP_HIGHER) first >= second else first <= second
                dice += DieResult(20, first, kept = keepFirst)
                dice += DieResult(20, second, kept = !keepFirst)
                diceAndGroupTotal = if (keepFirst) first else second
            }
            RollMode.TAKE_10, RollMode.TAKE_20 -> {
                val value = if (request.mode == RollMode.TAKE_10) 10 else 20
                dice += DieResult(20, value, synthetic = true)
                diceAndGroupTotal = value
            }
            RollMode.NORMAL -> Unit
        }
    } else {
        for (group in request.expression.groups) {
            repeat(group.instances) {
                repeat(group.count) {
                    val value = checkedDie(nextDie, group.sides)
                    dice += DieResult(group.sides, value)
                    diceAndGroupTotal += value
                }
                diceAndGroupTotal += group.flatBonus
            }
        }
    }

    val multipliedSubtotal = Math.floorDiv(
        (diceAndGroupTotal + request.expression.modifier) * request.expression.resultMultiplierNumerator,
        request.expression.resultMultiplierDenominator,
    )
    val total = multipliedSubtotal + request.situationalModifier
    val keptValues = dice.filter { it.kept }.joinToString(", ") { it.value.toString() }
    val discardedValues = dice.filterNot { it.kept }.joinToString(", ") { it.value.toString() }
    val breakdown = buildString {
        append(formatDiceExpression(request.expression)).append(" [").append(keptValues).append(']')
        if (discardedValues.isNotEmpty()) append("; discarded [").append(discardedValues).append(']')
        if (request.situationalModifier != 0) {
            append(' ').append(if (request.situationalModifier > 0) "+" else "")
                .append(request.situationalModifier).append(' ').append(request.situationalLabel)
        }
        append(" = ").append(total)
    }
    return RollResult(id, request, dice, total, breakdown, timestampMillis)
}

/** Mythic Surge only applies to "any d20 roll you just made" - a pure damage/healing roll has
 * no d20 in it and isn't eligible. */
fun isSurgeEligible(result: RollResult): Boolean = result.dice.any { it.sides == 20 }

private fun surgeDieSides(surgeDie: SurgeDie): Int = when (surgeDie) {
    SurgeDie.D6 -> 6
    SurgeDie.D8 -> 8
    SurgeDie.D10 -> 10
    SurgeDie.D12 -> 12
}

/** Surge (Mythic Adventures base ability): expend one use of mythic power to roll the tier's
 * surge die and add it to a roll you just made, as an immediate action after seeing the result. */
fun applyMythicSurge(
    result: RollResult,
    surgeDie: SurgeDie,
    nextDie: (Int) -> Int = { sides -> Random.nextInt(1, sides + 1) },
): RollResult = applySurgeDie(result, surgeDie, label = "surge", nextDie)

/**
 * Legendary Surge: same math as mythic surge, but spends the item's legendary power and labels
 * the breakdown clearly for the roll banner/history.
 */
fun applyLegendarySurge(
    result: RollResult,
    surgeDie: SurgeDie,
    nextDie: (Int) -> Int = { sides -> Random.nextInt(1, sides + 1) },
): RollResult = applySurgeDie(result, surgeDie, label = "legendary surge", nextDie)

private fun applySurgeDie(
    result: RollResult,
    surgeDie: SurgeDie,
    label: String,
    nextDie: (Int) -> Int,
): RollResult {
    val sides = surgeDieSides(surgeDie)
    val value = checkedDie(nextDie, sides)
    val total = result.total + value
    val breakdown = "${result.breakdown} + $label (d$sides: $value) = $total"
    return result.copy(dice = result.dice + DieResult(sides, value), total = total, breakdown = breakdown)
}

private fun checkedDie(nextDie: (Int) -> Int, sides: Int): Int {
    val value = nextDie(sides)
    require(value in 1..sides) { "Die source returned $value for d$sides" }
    return value
}

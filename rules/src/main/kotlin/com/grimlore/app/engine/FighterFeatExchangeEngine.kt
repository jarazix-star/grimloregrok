package com.grimlore.app.engine

import com.grimlore.app.model.Character
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType

data class EffectiveFeatPick(
    val originCharacterLevel: Int,
    val acquisitionCharacterLevel: Int,
    val classId: String,
    val choice: FeatChoice,
)

/** Applies completed fighter exchanges in level order while retaining each feat slot's origin. */
fun effectiveFeatPicks(character: Character): List<EffectiveFeatPick> {
    val picks = character.levels.sortedBy { it.level }.flatMap { level ->
        level.featChoices.map { choice ->
            EffectiveFeatPick(level.level, level.level, level.classId, choice)
        }
    }.toMutableList()

    character.levels.sortedBy { it.level }.forEach { level ->
        val exchange = level.fighterFeatExchange ?: return@forEach
        val replacementFeatId = exchange.replacementFeatId ?: return@forEach
        val index = picks.indexOfFirst {
            it.originCharacterLevel == exchange.sourceCharacterLevel &&
                it.classId == "fighter" && it.choice.slot == FeatSlotType.BONUS
        }
        if (index >= 0) {
            val origin = picks[index]
            picks[index] = origin.copy(
                acquisitionCharacterLevel = level.level,
                choice = FeatChoice(
                    slot = FeatSlotType.BONUS,
                    featId = replacementFeatId,
                    optionId = exchange.replacementOptionId,
                ),
            )
        }
    }
    return picks
}

fun effectiveFeatChoices(character: Character): List<FeatChoice> =
    effectiveFeatPicks(character).map { it.choice }

/** Active, previously learned fighter bonus feats that may be exchanged at [beforeCharacterLevel]. */
fun fighterFeatExchangeCandidates(
    character: Character,
    beforeCharacterLevel: Int,
): List<EffectiveFeatPick> = effectiveFeatPicks(
    character.copy(levels = character.levels.filter { it.level < beforeCharacterLevel }),
).filter { it.classId == "fighter" && it.choice.slot == FeatSlotType.BONUS && it.choice.featId != null }

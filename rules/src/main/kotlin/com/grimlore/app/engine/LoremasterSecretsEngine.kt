package com.grimlore.app.engine

import com.grimlore.app.content.LOREMASTER_INSTANT_MASTERY_SELECTION_PREFIX
import com.grimlore.app.content.instantMasterySkillId
import com.grimlore.app.model.Character
import com.grimlore.app.model.SkillId

fun loremasterInstantMasterySkill(character: Character): SkillId? = character.levels
    .asSequence()
    .flatMap { level -> level.selections.asSequence() }
    .filter { (selectionKey, _) -> selectionKey.startsWith(LOREMASTER_INSTANT_MASTERY_SELECTION_PREFIX) }
    .flatMap { (_, choices) -> choices.keys.asSequence() }
    .mapNotNull(::instantMasterySkillId)
    .firstOrNull()

fun paidSkillRanksThroughLevel(character: Character, skillId: SkillId, uptoLevel: Int): Int = character.levels
    .asSequence()
    .filter { it.level <= uptoLevel }
    .sumOf { level -> level.skillRanks.getOrDefault(skillId, 0) + level.backgroundSkillRanks.getOrDefault(skillId, 0) }

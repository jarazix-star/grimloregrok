package com.grimlore.app.engine

import com.grimlore.app.model.ActorRole
import com.grimlore.app.model.Character
import com.grimlore.app.model.CompanionProgressionSummary
import com.grimlore.app.model.EidolonFeatChoice
import com.grimlore.app.model.RulesDatabase

val EIDOLON_BASE_CLASS_SKILL_IDS: Set<String> = setOf(
    "bluff", "craft", "knowledge_planes", "perception", "sense_motive", "stealth",
)

val EIDOLON_ABILITY_INCREASE_LEVELS: List<Int> = listOf(5, 10, 15)

fun eidolonFeatSlotHitDice(hitDice: Int): List<Int> =
    if (hitDice <= 0) emptyList() else (1..hitDice step 2).toList()

internal fun activeEidolonFeatChoices(
    actor: Character,
    progression: CompanionProgressionSummary?,
    rules: RulesDatabase,
): List<EidolonFeatChoice> {
    if (progression?.role != ActorRole.EIDOLON) return emptyList()
    val legalSlots = eidolonFeatSlotHitDice(progression.hitDice ?: return emptyList()).toSet()
    return actor.companionState?.eidolonFeatChoices.orEmpty().filter { choice ->
        choice.hitDie in legalSlots && choice.featId?.let(rules.feats::containsKey) == true
    }
}

fun eidolonBuildViolations(
    actor: Character,
    owner: Character,
    summonerLevel: Int,
    hitDice: Int,
    skillRanksAvailable: Int,
    rules: RulesDatabase,
): List<String> = buildList {
    val state = actor.companionState ?: return@buildList
    val unknownClassSkills = state.eidolonAdditionalClassSkillIds - rules.skills.keys
    if (unknownClassSkills.isNotEmpty()) add("Unknown additional class skills: ${unknownClassSkills.joinToString()}.")
    if (state.eidolonAdditionalClassSkillIds.size > 4) add("An eidolon can select only four additional class skills.")

    val allocatedRanks = state.eidolonSkillRanks.values.sumOf { it.coerceAtLeast(0) }
    if (allocatedRanks > skillRanksAvailable) {
        add("Eidolon skill ranks exceed the available total by ${allocatedRanks - skillRanksAvailable}.")
    }
    state.eidolonSkillRanks.forEach { (skillId, ranks) ->
        if (skillId !in rules.skills) add("Unknown eidolon skill: $skillId.")
        if (ranks < 0 || ranks > hitDice) add("$skillId has $ranks rank(s); the eidolon HD cap is $hitDice.")
    }

    val legalFeatSlots = eidolonFeatSlotHitDice(hitDice).toSet()
    state.eidolonFeatChoices.groupBy { it.hitDie }.forEach { (slot, choices) ->
        if (slot !in legalFeatSlots) add("Eidolon feat slot at $slot HD is not currently available.")
        if (choices.size > 1) add("Eidolon feat slot at $slot HD has more than one feat selected.")
        choices.forEach { choice ->
            if (choice.featId != null && choice.featId !in rules.feats) add("Unknown eidolon feat: ${choice.featId}.")
        }
    }

    state.eidolonAbilityIncreases.keys.forEach { level ->
        if (level !in EIDOLON_ABILITY_INCREASE_LEVELS || level > summonerLevel) {
            add("Eidolon ability increase at Summoner level $level is not currently available.")
        }
    }

    val sharedSlots = (owner.equipment + actor.equipment)
        .filter { it.equipped }
        .mapNotNull { entry -> entry.magicItemId?.let(rules.magicItems::get)?.slot }
        .map { it.trim().lowercase() }
        .filter { it.isNotBlank() && it !in setOf("slotless", "none") }
        .groupingBy { it }.eachCount()
    sharedSlots.forEach { (slot, used) ->
        val capacity = if (slot == "ring") 2 else 1
        if (used > capacity) {
            add("Link shares the $slot magic-item slot: $used equipped item(s), $capacity allowed across Summoner and eidolon.")
        }
    }
}

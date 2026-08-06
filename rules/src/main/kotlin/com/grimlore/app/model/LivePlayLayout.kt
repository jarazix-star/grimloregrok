package com.grimlore.app.model

/** Stable ids and normalization for player-customizable live-play page composition. */
object LivePlayLayout {
    const val ACTIONS_PAGE = "actions"
    const val ACTIONS = "actions"
    const val COMBAT_STATISTICS = "combat_statistics"
    const val COMBAT_RESOURCES = "combat_resources"

    val defaultActionsOrder = listOf(COMBAT_STATISTICS, COMBAT_RESOURCES, ACTIONS)

    fun normalizedActionsOrder(character: Character): List<String> {
        val saved = character.livePlayBlockOrder[ACTIONS_PAGE].orEmpty()
        return saved.filter { it in defaultActionsOrder }.distinct() + defaultActionsOrder.filterNot { it in saved }
    }
}

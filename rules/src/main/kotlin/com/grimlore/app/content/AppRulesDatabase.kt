package com.grimlore.app.content

import com.grimlore.app.model.RaceBuilderSelection
import com.grimlore.app.model.RaceDef
import com.grimlore.app.model.RaceId
import com.grimlore.app.model.RulesDatabase

private val StandardAppRulesDatabase: RulesDatabase by lazy { defaultRulesDatabase() }
private val ElephantAppRulesDatabase: RulesDatabase by lazy {
    withElephantInTheRoomRules(StandardAppRulesDatabase)
}
private val GodlingAppRulesDatabase: RulesDatabase by lazy {
    withGodlingCampaignRules(ElephantAppRulesDatabase)
}

@Volatile
private var elephantInTheRoomActive: Boolean = false
@Volatile
private var godlingActive: Boolean = false

/** Switch the process-wide optional overlay. Android persists the user's choice separately. */
fun setElephantInTheRoomRulesActive(active: Boolean) {
    elephantInTheRoomActive = active
}

fun setGodlingRulesActive(active: Boolean) {
    godlingActive = active
    if (active) elephantInTheRoomActive = true
}

// ARG Race Builder custom races (see engine/RaceBuilderEngine.kt) are assembled per-process at
// character-build or character-load time rather than baked into defaultRulesDatabase(), so they
// live in a small synchronized overlay merged into every returned RulesDatabase instance below.
private val customRaces = mutableMapOf<RaceId, RaceDef>()
private val customRaceSelections = mutableMapOf<RaceId, RaceBuilderSelection>()

@Synchronized
fun registerCustomRace(race: RaceDef, selection: RaceBuilderSelection) {
    customRaces[race.id] = race
    customRaceSelections[race.id] = selection
}

/** The picks behind a registered custom race, so a newly created Character can persist them. */
@Synchronized
fun customRaceSelectionFor(raceId: RaceId): RaceBuilderSelection? = customRaceSelections[raceId]

private fun RulesDatabase.withCustomRaces(): RulesDatabase =
    if (customRaces.isEmpty()) this else copy(races = races + customRaces)

/** Active computed-once rules instance shared by build, validation, sheet, PDF, and live play. */
val AppRulesDatabase: RulesDatabase
    get() = when {
        godlingActive -> GodlingAppRulesDatabase
        elephantInTheRoomActive -> ElephantAppRulesDatabase
        else -> StandardAppRulesDatabase
    }.withCustomRaces()

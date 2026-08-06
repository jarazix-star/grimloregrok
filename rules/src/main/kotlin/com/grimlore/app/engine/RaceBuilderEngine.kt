package com.grimlore.app.engine

import com.grimlore.app.model.RaceBuilderCategory
import com.grimlore.app.model.RaceBuilderSelection
import com.grimlore.app.model.RaceDef
import com.grimlore.app.model.RulesDatabase

/** Sum of RP costs across every pick, mandatory qualities included (a 0 RP quality still counts). */
fun raceBuilderTotalCost(selection: RaceBuilderSelection, rules: RulesDatabase): Int {
    val pickedIds = setOfNotNull(
        selection.typeTraitId,
        selection.sizeTraitId,
        selection.baseSpeedTraitId,
        selection.languageTraitId,
    ) + selection.optionalTraitIds
    return pickedIds.sumOf { rules.raceBuilderTraits[it]?.rpCost ?: 0 }
}

/**
 * Assembles a synthetic [RaceDef] from a [RaceBuilderSelection], reusing the same
 * standardTraits/traitModifiers hookup every scraped race already uses so the rest of the engine
 * (racial trait modifiers, size-based AC/attack/CMB/CMD/Stealth math, favored class, etc.) treats
 * a built race exactly like any other. Returns null if a mandatory quality id doesn't resolve to
 * a trait of the expected category - the UI should only ever pass ids drawn from
 * [RulesDatabase.raceBuilderTraits] filtered by category, so this is a safety net, not a normal path.
 */
fun buildCustomRace(selection: RaceBuilderSelection, rules: RulesDatabase): RaceDef? {
    val type = rules.raceBuilderTraits[selection.typeTraitId]
        ?.takeIf { it.category == RaceBuilderCategory.TYPE } ?: return null
    val size = rules.raceBuilderTraits[selection.sizeTraitId]
        ?.takeIf { it.category == RaceBuilderCategory.SIZE }?.size ?: return null
    val baseSpeed = rules.raceBuilderTraits[selection.baseSpeedTraitId]
        ?.takeIf { it.category == RaceBuilderCategory.BASE_SPEED }?.baseSpeed ?: return null
    val language = rules.raceBuilderTraits[selection.languageTraitId]
        ?.takeIf { it.category == RaceBuilderCategory.LANGUAGE } ?: return null
    val optionalTraits = selection.optionalTraitIds.mapNotNull { rules.raceBuilderTraits[it] }

    val speedDelta = optionalTraits.sumOf { it.speedDelta }
    val grantedTraits = listOf(type, language) + optionalTraits
    val traitModifiers = grantedTraits
        .filter { it.modifiers.isNotEmpty() }
        .associate { it.id to it.modifiers }

    return RaceDef(
        id = "custom_" + selection.name.lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_').ifBlank { "race" },
        name = selection.name.ifBlank { "Custom Race" },
        size = size,
        baseSpeed = baseSpeed + speedDelta,
        abilityModifiers = selection.abilityModifiers,
        standardTraits = grantedTraits.map { it.id },
        traitModifiers = traitModifiers,
    )
}

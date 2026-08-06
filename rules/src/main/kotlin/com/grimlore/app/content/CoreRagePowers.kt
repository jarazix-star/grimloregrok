package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.Character
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.SelectableOptionDef

const val CORE_RAGE_POWER_POOL = "core_rage_power"
const val CORE_RAGE_POWER_SELECTION_KEY = "barbarian_rage_power_choice"

/** The complete rage-power list printed in the Core Rulebook Barbarian class entry. */
object CoreRagePowers {
    const val ANIMAL_FURY = "rage_power_animal_fury"
    const val CLEAR_MIND = "rage_power_clear_mind"
    const val FEARLESS_RAGE = "rage_power_fearless_rage"
    const val GUARDED_STANCE = "rage_power_guarded_stance"
    const val INCREASED_DR = "rage_power_increased_damage_reduction"
    const val INTERNAL_FORTITUDE = "rage_power_internal_fortitude"
    const val INTIMIDATING_GLARE = "rage_power_intimidating_glare"
    const val KNOCKBACK = "rage_power_knockback"
    const val LOW_LIGHT_VISION = "rage_power_low_light_vision"
    const val MIGHTY_SWING = "rage_power_mighty_swing"
    const val MOMENT_OF_CLARITY = "rage_power_moment_of_clarity"
    const val NIGHT_VISION = "rage_power_night_vision"
    const val NO_ESCAPE = "rage_power_no_escape"
    const val POWERFUL_BLOW = "rage_power_powerful_blow"
    const val QUICK_REFLEXES = "rage_power_quick_reflexes"
    const val RAGING_CLIMBER = "rage_power_raging_climber"
    const val RAGING_LEAPER = "rage_power_raging_leaper"
    const val RAGING_SWIMMER = "rage_power_raging_swimmer"
    const val RENEWED_VIGOR = "rage_power_renewed_vigor"
    const val ROLLING_DODGE = "rage_power_rolling_dodge"
    const val ROUSED_ANGER = "rage_power_roused_anger"
    const val SCENT = "rage_power_scent"
    const val STRENGTH_SURGE = "rage_power_strength_surge"
    const val SUPERSTITION = "rage_power_superstition"
    const val SURPRISE_ACCURACY = "rage_power_surprise_accuracy"
    const val SWIFT_FOOT = "rage_power_swift_foot"
    const val TERRIFYING_HOWL = "rage_power_terrifying_howl"
    const val UNEXPECTED_STRIKE = "rage_power_unexpected_strike"

    val repeatLimits = mapOf(INCREASED_DR to 3, SWIFT_FOOT to 3)

    /** Powers whose benefit is switched on for one roll/round from the live Actions surface. */
    val toggleable = setOf(
        GUARDED_STANCE, MIGHTY_SWING, MOMENT_OF_CLARITY, POWERFUL_BLOW,
        ROLLING_DODGE, STRENGTH_SURGE, SURPRISE_ACCURACY,
    )

    /** Uniform counters Grimlore can operate without inventing encounter state. */
    val oncePerRage = setOf(
        CLEAR_MIND, MIGHTY_SWING, NO_ESCAPE, POWERFUL_BLOW,
        STRENGTH_SURGE, SURPRISE_ACCURACY, UNEXPECTED_STRIKE,
    )

    private fun power(
        id: String,
        name: String,
        description: String,
        minLevel: Int? = null,
        requires: String? = null,
    ) = SelectableOptionDef(
        id = id,
        poolId = CORE_RAGE_POWER_POOL,
        name = name,
        description = description,
        prerequisites = buildList {
            minLevel?.let { level ->
                add(
                    Prerequisite.AnyOf(
                        listOf(
                            Prerequisite.HasClassLevel("barbarian", level),
                            Prerequisite.HasClassLevel(UnchainedClasses.BARBARIAN_ID, level),
                            Prerequisite.HasClassLevel("bloodrager", level), // primalist treats bloodrager level as barbarian
                        ),
                    ),
                )
            }
            requires?.let { add(Prerequisite.HasSelection(it)) }
        },
    )

    val all = listOf(
        power(ANIMAL_FURY, "Animal Fury", "While raging, gain a primary bite attack. A bite that hits also improves grapple checks against that target for the round."),
        power(CLEAR_MIND, "Clear Mind", "Once per rage, reroll a Will save as an immediate action and use the second result.", minLevel = 8),
        power(FEARLESS_RAGE, "Fearless Rage", "While raging, become immune to the shaken and frightened conditions.", minLevel = 12),
        power(GUARDED_STANCE, "Guarded Stance", "Activate as a move action for a scaling dodge bonus against melee attacks for Constitution-modifier rounds."),
        power(INCREASED_DR, "Increased Damage Reduction", "While raging, increase barbarian damage reduction by 1/-. May be selected up to three times and stacks.", minLevel = 8),
        power(INTERNAL_FORTITUDE, "Internal Fortitude", "While raging, become immune to the sickened and nauseated conditions.", minLevel = 8),
        power(INTIMIDATING_GLARE, "Intimidating Glare", "As a move action, demoralize one adjacent foe; a successful check leaves it shaken for an extended duration."),
        power(KNOCKBACK, "Knockback", "Once per round in place of a melee attack, attempt a bull rush; on success deal Strength-modifier damage and push the target without moving."),
        power(LOW_LIGHT_VISION, "Low-Light Vision", "Gain low-light vision while raging."),
        power(MIGHTY_SWING, "Mighty Swing", "Once per rage, automatically confirm a critical threat as an immediate action.", minLevel = 12),
        power(MOMENT_OF_CLARITY, "Moment of Clarity", "As a swift action, suppress all rage benefits and penalties for 1 round while that round still consumes rage."),
        power(NIGHT_VISION, "Night Vision", "Gain darkvision 60 feet while raging. Requires low-light vision from race or rage power."),
        power(NO_ESCAPE, "No Escape", "Once per rage, immediately move up to double speed when an adjacent foe withdraws; this movement provokes normally."),
        power(POWERFUL_BLOW, "Powerful Blow", "Once per rage, gain a scaling bonus on one damage roll, declared as a swift action before the attack."),
        power(QUICK_REFLEXES, "Quick Reflexes", "While raging, make one additional attack of opportunity each round."),
        power(RAGING_CLIMBER, "Raging Climber", "While raging, add barbarian level as an enhancement bonus on Climb checks."),
        power(RAGING_LEAPER, "Raging Leaper", "While raging, add barbarian level as an enhancement bonus on Acrobatics checks to jump and always count as having a running start."),
        power(RAGING_SWIMMER, "Raging Swimmer", "While raging, add barbarian level as an enhancement bonus on Swim checks."),
        power(RENEWED_VIGOR, "Renewed Vigor", "Once per day while raging, heal 1d8 plus Constitution modifier; gain another d8 every four barbarian levels after 4th.", minLevel = 4),
        power(ROLLING_DODGE, "Rolling Dodge", "Activate as a move action for a scaling dodge bonus against ranged attacks for Constitution-modifier rounds."),
        power(ROUSED_ANGER, "Roused Anger", "Enter rage while fatigued, ignoring fatigue during that rage; become exhausted for 10 minutes per round afterward."),
        power(SCENT, "Scent", "Gain the scent ability while raging."),
        power(STRENGTH_SURGE, "Strength Surge", "Once per rage, add barbarian level to one Strength check, combat maneuver check, or CMD against one maneuver."),
        power(SUPERSTITION, "Superstition", "While raging, gain a scaling morale bonus on saves against spells, supernatural abilities, and spell-like abilities; you must save against allied spells too."),
        power(SURPRISE_ACCURACY, "Surprise Accuracy", "Once per rage, gain a scaling morale bonus on one attack roll, declared as a swift action before the attack."),
        power(SWIFT_FOOT, "Swift Foot", "While raging, gain +5 feet enhancement bonus to base speed. May be selected up to three times and stacks."),
        power(TERRIFYING_HOWL, "Terrifying Howl", "As a standard action, panic shaken enemies within 30 feet for 1d4+1 rounds (Will negates).", minLevel = 8, requires = INTIMIDATING_GLARE),
        power(UNEXPECTED_STRIKE, "Unexpected Strike", "Once per rage, make an attack of opportunity against a foe that enters any square you threaten.", minLevel = 8),
    )
}

fun selectedCoreRagePowerCounts(character: Character): Map<String, Int> = buildMap {
    character.levels.forEach { level ->
        listOf(CORE_RAGE_POWER_SELECTION_KEY, com.grimlore.app.engine.ApgSubdomainEngine.RAGE_POWER_SELECTION_KEY)
            .forEach { selectionKey ->
                level.selections[selectionKey].orEmpty().forEach { (id, count) ->
                    put(id, getOrDefault(id, 0) + count)
                }
        }
        level.featChoices.filter { it.featId == "general_extra_rage_power" }.forEach { choice ->
            choice.optionId?.let { id -> put(id, getOrDefault(id, 0) + 1) }
        }
    }
    // Primalist bloodrager picks (separate selection key, same power ids)
    com.grimlore.app.engine.BloodragerArchetypeEngine.selectedPrimalistRagePowerCounts(character)
        .forEach { (id, count) -> put(id, getOrDefault(id, 0) + count) }
}

fun hasLowLightVisionForRagePower(character: Character, rules: RulesDatabase, uptoLevel: Int): Boolean {
    val race = rules.races[character.raceId]
    val selectedAlternates = race?.alternateTraits.orEmpty().filter { it.id in character.selectedAlternateTraits }
    val replaced = selectedAlternates.flatMap { it.replaces }.toSet()
    val activeRaceTraits = race?.standardTraits.orEmpty().filterNot { it in replaced } + selectedAlternates.map { it.id }
    val raceHasLowLightVision = activeRaceTraits.any { it.contains("low_light", ignoreCase = true) }
    val powerSelected = character.levels.filter { it.level <= uptoLevel }.any { level ->
        CoreRagePowers.LOW_LIGHT_VISION in level.selections[CORE_RAGE_POWER_SELECTION_KEY].orEmpty() ||
            CoreRagePowers.LOW_LIGHT_VISION in level.selections[com.grimlore.app.engine.ApgSubdomainEngine.RAGE_POWER_SELECTION_KEY].orEmpty() ||
            level.featChoices.any {
                it.featId == "general_extra_rage_power" && it.optionId == CoreRagePowers.LOW_LIGHT_VISION
            }
    }
    return raceHasLowLightVision || powerSelected
}

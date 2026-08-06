package com.grimlore.app.content

import com.grimlore.app.model.Character
import com.grimlore.app.model.SpellDef

/**
 * Core Shaman spirit-magic lists from Pathfinder RPG Advanced Class Guide pp. 37-48.
 * PCGen's declared-OGL ACG dataset is retained as a structured parity cross-check; spell ids are
 * Grimlore ids and are resolved only when the underlying spell definition exists.
 */
object ShamanSpiritMagic {
    val spellsBySpirit: Map<String, Map<Int, String>> = mapOf(
        "battle" to listOf(
            "enlarge_person", "fog_cloud", "magic_vestment", "wall_of_fire", "righteous_might",
            "bulls_strength_mass", "control_weather", "earthquake", "storm_of_vengeance",
        ),
        "bones" to listOf(
            "cause_fear", "false_life", "animate_dead", "fear", "slay_living", "circle_of_death",
            "control_undead", "horrid_wilting", "wail_of_the_banshee",
        ),
        "flame" to listOf(
            "burning_hands", "resist_energy", "fireball", "wall_of_fire", "summon_monster_v",
            "fire_seeds", "fire_storm", "incendiary_cloud", "fiery_body",
        ),
        "heavens" to listOf(
            "color_spray", "hypnotic_pattern", "daylight", "rainbow_pattern", "overland_flight",
            "chain_lightning", "prismatic_spray", "sunburst", "meteor_swarm",
        ),
        "life" to listOf(
            "detect_undead", "restoration_lesser", "neutralize_poison", "restoration",
            "breath_of_life", "heal", "restoration_greater", "heal_mass", "true_resurrection",
        ),
        "lore" to listOf(
            "identify", "tongues", "locate_object", "legend_lore", "contact_other_plane",
            "owls_wisdom_mass", "vision", "moment_of_prescience", "time_stop",
        ),
        "nature" to listOf(
            "charm_animal", "barkskin", "speak_with_plants", "grove_of_respite", "awaken",
            "stone_tell", "creeping_doom", "animal_shapes", "world_wave",
        ),
        "stone" to listOf(
            "magic_stone", "stone_call", "meld_into_stone", "wall_of_stone", "stoneskin",
            "stone_tell", "statue", "repel_metal_or_stone", "clashing_rocks",
        ),
        "waves" to listOf(
            "hydraulic_push", "slipstream", "water_breathing", "wall_of_ice", "geyser",
            "fluid_form", "vortex", "seamantle", "tsunami",
        ),
        "wind" to listOf(
            "alter_winds", "gust_of_wind", "cloak_of_winds", "river_of_wind", "control_winds",
            "sirocco", "control_weather", "whirlwind", "winds_of_vengeance",
        ),
    ).mapValues { (_, spells) -> spells.withIndex().associate { (index, spellId) -> index + 1 to spellId } }

    private fun selectedSpiritKeys(character: Character): Set<String> = character.levels
        .flatMap { level ->
            level.selections[ShamanOptions.SPIRIT_SELECTION].orEmpty().keys +
                level.selections[ShamanOptions.WANDERING_SPIRIT_SELECTION].orEmpty().keys
        }
        .mapTo(mutableSetOf()) { optionId ->
            optionId.removePrefix("shaman_wandering_spirit_").removePrefix("shaman_spirit_")
        }

    fun grantedSpellLevels(character: Character, spells: Map<String, SpellDef>): Map<String, Int> =
        selectedSpiritKeys(character)
            .flatMap { spirit -> spellsBySpirit[spirit].orEmpty().entries }
            .mapNotNull { (level, spellId) -> spellId.takeIf(spells::containsKey)?.let { it to level } }
            .groupBy({ it.first }, { it.second })
            .mapValues { (_, levels) -> levels.min() }
}

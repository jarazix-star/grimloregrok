package com.grimlore.app.content

import com.grimlore.app.model.SpellDef

/**
 * ACG hybrid spell-list wiring (PCGen SPELLLIST + d20pfsrd parent lists).
 *
 * | Class        | Source list(s)                          |
 * |--------------|-----------------------------------------|
 * | arcanist     | Wizard                                  |
 * | investigator | Alchemist extracts ([AlchemistSpellList] tags both) |
 * | skald        | Bard                                    |
 * | warpriest    | Cleric                                  |
 * | hunter       | Union of Druid + Ranger (min level)     |
 * | bloodrager   | [BloodragerSpellList] (separate)        |
 * | shaman       | Existing tags + ACG-unique list fill    |
 *
 * Does not invent spell defs — only adds levelsByClass entries when the parent
 * list already tags a known SpellDef id.
 */
object HybridSpellLists {
    /**
     * ACG-only shaman tags from PCGen `acg_spells.lst` (slug → level). Applied when the
     * core database already has a matching spell id; does not replace a pre-existing
     * shaman level on that spell.
     */
    private val shamanAcgLevels: Map<String, Int> = mapOf(
        "adjustable_polymorph" to 4,
        "aid" to 2,
        "alter_self" to 2,
        "anchored_step" to 3,
        "animal_growth" to 5,
        "animal_messenger" to 2,
        "animal_shapes" to 8,
        "animate_dead" to 3,
        "animate_dead_lesser" to 2,
        "animate_plants" to 7,
        "anti_incorporeal_shell" to 4,
        "antilife_shell" to 6,
        "arcane_mark" to 0,
        "augury" to 2,
        "aura_sight" to 3,
        "awaken" to 6,
        "baleful_polymorph" to 5,
        "ball_lightning" to 4,
        "bane" to 1,
        "banishment" to 6,
        "barkskin" to 2,
        "bears_endurance" to 2,
        "bears_endurance_mass" to 6,
        "beastspeak" to 2,
        "bestow_curse" to 3,
        "bleed" to 0,
        "blend" to 1,
        "bless" to 1,
        "blight" to 5,
        "blindness_deafness" to 3,
        "blood_mist" to 8,
        "break_enchantment" to 5,
        "breath_of_life" to 5,
        "bulls_strength" to 2,
        "bulls_strength_mass" to 6,
        "buoyancy" to 2,
        "burning_gaze" to 2,
        "burning_hands" to 1,
        "call_lightning" to 3,
        "call_lightning_storm" to 5,
        "calm_animals" to 1,
        "calm_emotions" to 2,
        "cause_fear" to 1,
        "charm_animal" to 1,
        "charm_person" to 1,
        "chill_touch" to 1,
        "circle_of_clarity" to 8,
        "clairaudience_clairvoyance" to 3,
        "cloak_of_dreams" to 7,
        "command_plants" to 4,
        "commune" to 5,
        "commune_with_nature" to 5,
        "comprehend_languages" to 1,
        "cone_of_cold" to 6,
        "control_water" to 4,
        "control_weather" to 7,
        "control_winds" to 5,
        "create_food_and_water" to 3,
        "create_greater_undead" to 8,
        "create_undead" to 6,
        "create_water" to 0,
        "creeping_doom" to 7,
        "cure_critical_wounds" to 4,
        "cure_critical_wounds_mass" to 8,
        "cure_light_wounds" to 1,
        "cure_light_wounds_mass" to 5,
        "cure_moderate_wounds" to 2,
        "cure_moderate_wounds_mass" to 6,
        "cure_serious_wounds" to 3,
        "cure_serious_wounds_mass" to 7,
        "curse_major" to 5,
        "curse_of_burning_sleep" to 4,
        "dancing_lantern" to 1,
        "dancing_lights" to 0,
        "darkness" to 2,
        "daylight" to 3,
        "daze" to 0,
        "deep_slumber" to 3,
        "deeper_darkness" to 3,
        "delay_poison" to 2,
        "destruction" to 8,
        "detect_animals_or_plants" to 1,
        "detect_chaos" to 1,
        "detect_evil" to 1,
        "detect_good" to 1,
        "detect_law" to 1,
        "detect_magic" to 0,
        "detect_poison" to 0,
        "detect_scrying" to 4,
        "detect_undead" to 1,
        "discern_location" to 8,
        "discern_next_of_kin" to 1,
        "dismissal" to 4,
        "dispel_chaos" to 5,
        "dispel_evil" to 5,
        "dispel_good" to 5,
        "dispel_law" to 5,
        "dispel_magic" to 3,
        "dispel_magic_greater" to 6,
        "divination" to 4,
        "divine_power" to 4,
        "dominate_animal" to 3,
        "dominate_person" to 5,
        "doom" to 1,
        "eagle_eye" to 2,
        "eagles_splendor" to 2,
        "eagles_splendor_mass" to 6,
        "earth_glide" to 4,
        "earthquake" to 8,
        "elemental_swarm" to 9,
        "endure_elements" to 1,
        "energy_drain" to 9,
        "entangle" to 1,
        "enthrall" to 2,
        "etherealness" to 9,
        "fairy_ring_retreat" to 7,
        "false_life" to 2,
        "false_life_greater" to 4,
        "familiar_melding" to 4,
        "fear" to 4,
        "find_the_path" to 6,
        "fins_to_feet" to 3,
        "fire_seeds" to 6,
        "fire_storm" to 8,
        "flame_blade" to 2,
        "flame_strike" to 5,
        "flesh_to_stone" to 6,
        "fly" to 3,
        "focused_scrutiny" to 2,
        "fog_cloud" to 2,
        "font_of_spirit_magic" to 3,
        "foresight" to 9,
        "frostbite" to 1,
        "gentle_breeze" to 1,
        "gentle_repose" to 2,
        "ghostbane_dirge" to 2,
        "ghostbane_dirge_mass" to 5,
        "giant_vermin" to 4,
        "glide" to 2,
        "goodberry" to 1,
        "grove_of_respite" to 5,
        "guidance" to 0,
        "guiding_star" to 2,
        "harm" to 7,
        "heal" to 7,
        "heal_mass" to 9,
        "heightened_awareness" to 1,
        "hex_glyph" to 3,
        "hex_glyph_greater" to 5,
        "hex_vulnerability" to 1,
        "hex_ward" to 1,
        "hide_from_animals" to 1,
        "hold_person" to 2,
        "horrid_wilting" to 8,
        "hydraulic_push" to 1,
        "ice_body" to 7,
        "ice_storm" to 4,
        "imbue_with_elemental_might" to 2,
        "imbue_with_spell_ability" to 4,
        "inflict_critical_wounds" to 4,
        "inflict_critical_wounds_mass" to 8,
        "inflict_light_wounds" to 1,
        "inflict_light_wounds_mass" to 5,
        "inflict_moderate_wounds" to 2,
        "inflict_moderate_wounds_mass" to 6,
        "inflict_serious_wounds" to 3,
        "inflict_serious_wounds_mass" to 7,
        "insect_plague" to 5,
        "irresistible_dance" to 8,
        "know_direction" to 0,
        "levitate" to 2,
        "life_pact" to 2,
        "light" to 0,
        "liveoak" to 7,
        "magic_circle_against_chaos" to 3,
        "magic_circle_against_evil" to 3,
        "magic_circle_against_good" to 3,
        "magic_circle_against_law" to 3,
        "magic_stone" to 1,
        "magic_vestment" to 3,
        "magic_weapon" to 1,
        "magic_weapon_greater" to 4,
        "mantle_of_calm" to 3,
        "mending" to 0,
        "monkey_fish" to 1,
        "nauseating_trail" to 3,
        "neutralize_poison" to 4,
        "obscuring_mist" to 1,
        "overland_flight" to 5,
        "owls_wisdom" to 2,
        "owls_wisdom_mass" to 6,
        "pass_without_trace" to 1,
        "persistent_vigor" to 4,
        "pierce_disguise" to 3,
        "planar_ally" to 6,
        "planar_ally_greater" to 8,
        "planar_ally_lesser" to 4,
        "plane_shift" to 7,
        "poison" to 4,
        "polar_midnight" to 9,
        "polymorph_familiar" to 3,
        "produce_flame" to 1,
        "protection_from_chaos" to 1,
        "protection_from_energy" to 3,
        "protection_from_evil" to 1,
        "protection_from_good" to 1,
        "protection_from_law" to 1,
        "purify_food_and_drink" to 0,
        "rain_of_frogs" to 4,
        "raise_dead" to 6,
        "read_magic" to 0,
        "regenerate" to 7,
        "reincarnate" to 4,
        "remove_blindness_deafness" to 3,
        "remove_curse" to 3,
        "remove_disease" to 3,
        "remove_fear" to 1,
        "remove_paralysis" to 2,
        "repel_vermin" to 4,
        "resist_energy" to 2,
        "resistance" to 0,
        "rest_eternal" to 5,
        "restoration" to 4,
        "restoration_greater" to 7,
        "restoration_lesser" to 2,
        "resurrection" to 8,
        "ride_the_waves" to 4,
        "sands_of_time" to 4,
        "scare" to 2,
        "scrying" to 4,
        "scrying_greater" to 7,
        "sending" to 4,
        "sense_spirit_magic" to 1,
        "shambler" to 9,
        "shapechange" to 9,
        "shield_companion" to 2,
        "sickening_entanglement" to 2,
        "slay_living" to 6,
        "sleep" to 1,
        "sleet_storm" to 3,
        "slowing_mud" to 4,
        "snake_staff" to 6,
        "solid_fog" to 4,
        "soul_bind" to 9,
        "speak_with_dead" to 3,
        "speak_with_haunt" to 3,
        "spike_stones" to 4,
        "spiritual_weapon" to 2,
        "spit_venom" to 4,
        "stabilize" to 0,
        "stench_of_prey" to 3,
        "stinking_cloud" to 3,
        "stone_shape" to 3,
        "stone_shield" to 1,
        "stone_tell" to 7,
        "stone_to_flesh" to 6,
        "stoneskin" to 5,
        "storm_of_vengeance" to 9,
        "stormbolts" to 8,
        "summon_natures_ally_i" to 1,
        "summon_natures_ally_ii" to 2,
        "summon_natures_ally_iii" to 3,
        "summon_natures_ally_iv" to 4,
        "summon_natures_ally_ix" to 9,
        "summon_natures_ally_v" to 5,
        "summon_natures_ally_vi" to 6,
        "summon_natures_ally_vii" to 7,
        "summon_natures_ally_viii" to 8,
        "summon_swarm" to 2,
        "sunbeam" to 7,
        "sunburst" to 8,
        "thorn_body" to 4,
        "thorn_javelin" to 1,
        "thorny_entanglement" to 3,
        "tongues" to 4,
        "touch_of_fatigue" to 0,
        "transport_via_plants" to 7,
        "tree_shape" to 2,
        "true_seeing" to 5,
        "tsunami" to 9,
        "virtue" to 0,
        "vision" to 7,
        "vortex" to 7,
        "wail_of_the_banshee" to 9,
        "wall_of_fire" to 5,
        "wall_of_stone" to 6,
        "wall_of_thorns" to 5,
        "wandering_star_motes" to 4,
        "ward_of_the_season" to 3,
        "warp_wood" to 2,
        "water_breathing" to 3,
        "water_walk" to 3,
        "wave_shield" to 1,
        "web_shelter" to 2,
        "whirlwind" to 8,
        "wind_walk" to 7,
        "wind_wall" to 3,
        "winds_of_vengeance" to 9,
        "wood_shape" to 2,
    )

    /**
     * Later Paizo spell-list additions absent from the original ACG table. Levels were audited
     * against the declared-OGL PCGen datasets for ACG, Monster Codex, Occult Adventures, Horror
     * Adventures, Ultimate Intrigue, Adventurer's Guide, and Ultimate Wilderness. The underlying
     * Grimlore SpellDefs already exist; this map restores only their published Shaman list level.
     */
    internal val shamanSupplementLevels: Map<String, Int> = mapOf(
        "air_breathing" to 3,
        "alleviate_corruption" to 6,
        "amplify_stench" to 2,
        "animal_purpose_training" to 2,
        "assume_appearance" to 3,
        "assume_appearance_greater" to 4,
        "awaken_construct" to 6,
        "barbed_chains" to 1,
        "blood_ties" to 5,
        "borrow_corruption" to 4,
        "charm_person_mass" to 5,
        "conditional_curse" to 4,
        "contact_entity_i" to 2,
        "contact_entity_ii" to 3,
        "contact_entity_iii" to 5,
        "contact_entity_iv" to 7,
        "cruel_jaunt" to 6,
        "detect_magic_greater" to 2,
        "ectoplasmic_snare" to 3,
        "enshroud_thoughts" to 2,
        "false_future" to 4,
        "feast_on_fear" to 5,
        "glimpse_of_truth" to 4,
        "hunger_for_flesh" to 4,
        "hunger_for_flesh_mass" to 7,
        "massacre" to 9,
        "mindlink" to 1,
        "mindlocked_messenger" to 3,
        "primal_regression" to 6,
        "prognostication" to 6,
        "rigor_mortis" to 4,
        "sense_fear" to 2,
        "stricken_heart" to 3,
        "suppress_charms_and_compulsions" to 2,
        "they_know" to 4,
        "transfer_regeneration" to 3,
        "true_prognostication" to 8,
        "vicarious_view" to 4,
        "vigilant_rest" to 4,
        "voluminous_vocabulary" to 4,
        "withdraw_affliction" to 6,
    )



    fun applyTo(spells: Map<String, SpellDef>): Map<String, SpellDef> =
        spells.mapValues { (id, spell) ->
            val levels = spell.levelsByClass.toMutableMap()
            var changed = false

            fun copyFrom(parent: String, child: String) {
                val lv = levels[parent] ?: return
                if (child !in levels) {
                    levels[child] = lv
                    changed = true
                }
            }

            // PCGen: SPELLLIST:1|Wizard / Alchemist / Bard / Cleric
            copyFrom("wizard", "arcanist")
            copyFrom("alchemist", "investigator")
            copyFrom("bard", "skald")
            copyFrom("cleric", "warpriest")

            // PCGen: SPELLLIST:2|Druid|Ranger — union; use lowest level if on both
            if ("hunter" !in levels) {
                val druid = levels["druid"]
                val ranger = levels["ranger"]
                val hunterLv = when {
                    druid != null && ranger != null -> minOf(druid, ranger)
                    druid != null -> druid
                    ranger != null -> ranger
                    else -> null
                }
                if (hunterLv != null) {
                    levels["hunter"] = hunterLv
                    changed = true
                }
            }

            // Shaman: ACG fill-in for known spell ids (do not override existing tags)
            if ("shaman" !in levels) {
                (shamanAcgLevels[id] ?: shamanSupplementLevels[id])?.let {
                    levels["shaman"] = it
                    changed = true
                }
            }

            if (!changed) spell else spell.copy(levelsByClass = levels)
        }
}

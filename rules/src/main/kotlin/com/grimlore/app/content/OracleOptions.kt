package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef

/** Advanced Player's Guide (PZO1115) oracle mysteries, revelations, and curses. */
object OracleOptions {
    const val MYSTERY = "oracle_mystery"
    const val REVELATION = "oracle_revelation"
    const val CURSE = "oracle_curse"

    private data class RevelationSpec(
        val id: String,
        val name: String,
        val description: String,
        val minimumLevel: Int = 1,
    )

    private fun mystery(
        id: String,
        name: String,
        classSkillIds: Set<String>,
        finalRevelation: String,
        spells: List<String>,
    ) = SelectableOptionDef(
        id = "oracle_mystery_$id",
        poolId = MYSTERY,
        name = name,
        description = "Class skills: ${classSkillIds.joinToString(", ") { it.replace('_', ' ') }}. Final revelation: $finalRevelation",
        grantedClassSkillIds = classSkillIds,
        grantedSpellsByLevel = spells.mapIndexed { index, spellId -> index + 1 to spellId }.toMap(),
    )

    private fun revelations(parent: String, specs: List<RevelationSpec>) = specs.map { spec ->
        SelectableOptionDef(
            id = "oracle_revelation_${parent}_${spec.id}",
            poolId = REVELATION,
            name = spec.name,
            description = spec.description,
            prerequisites = if (spec.minimumLevel == 1) emptyList() else listOf(Prerequisite.HasClassLevel("oracle", spec.minimumLevel)),
            parentOptionId = "oracle_mystery_$parent",
        )
    }

    val mysteries = listOf(
        mystery("battle", "Battle", setOf("intimidate", "knowledge_engineering", "perception", "ride"), "Become a master of combat, gaining greater weapon mastery and freely moving in armor.", listOf("enlarge_person", "fog_cloud", "magic_vestment", "wall_of_fire", "righteous_might", "bulls_strength_mass", "control_weather", "earthquake", "storm_of_vengeance")),
        mystery("bones", "Bones", setOf("bluff", "disguise", "intimidate", "stealth"), "Master death and undeath, gaining necromantic resilience and command.", listOf("cause_fear", "false_life", "animate_dead", "fear", "slay_living", "circle_of_death", "control_undead", "horrid_wilting", "wail_of_the_banshee")),
        mystery("flame", "Flame", setOf("acrobatics", "climb", "intimidate", "perform"), "Master fire and apply metamagic to fire spells without increasing their level or casting time.", listOf("burning_hands", "resist_energy", "fireball", "wall_of_fire", "summon_monster_v", "fire_seeds", "fire_storm", "incendiary_cloud", "fiery_body")),
        mystery("heavens", "Heavens", setOf("fly", "knowledge_arcana", "perception", "survival"), "Become a celestial being with immunity to fear and perfect flight.", listOf("color_spray", "hypnotic_pattern", "daylight", "rainbow_pattern", "overland_flight", "chain_lightning", "prismatic_spray", "sunburst", "meteor_swarm")),
        mystery("life", "Life", setOf("handle_animal", "knowledge_nature", "survival"), "Become a perfect conduit of positive energy and maximize healing magic.", listOf("detect_undead", "restoration_lesser", "neutralize_poison", "restoration", "breath_of_life", "heal", "restoration_greater", "heal_mass", "true_resurrection")),
        mystery("lore", "Lore", setOf("appraise", "knowledge_arcana", "knowledge_dungeoneering", "knowledge_engineering", "knowledge_geography", "knowledge_history", "knowledge_local", "knowledge_nature", "knowledge_nobility", "knowledge_planes", "knowledge_religion"), "Gain supreme knowledge and automatically succeed at many lore checks.", listOf("identify", "tongues", "locate_object", "legend_lore", "contact_other_plane", "owls_wisdom_mass", "vision", "moment_of_prescience", "time_stop")),
        mystery("nature", "Nature", setOf("climb", "fly", "knowledge_nature", "ride", "survival", "swim"), "Become one with nature and take on plantlike resilience.", listOf("charm_animal", "barkskin", "speak_with_plants", "grove_of_respite", "awaken", "stone_tell", "creeping_doom", "animal_shapes", "world_wave")),
        mystery("stone", "Stone", setOf("appraise", "climb", "intimidate", "survival"), "Master earth and acid and gain powerful defensive qualities.", listOf("magic_stone", "stone_call", "meld_into_stone", "wall_of_stone", "stoneskin", "stone_tell", "statue", "repel_metal_or_stone", "clashing_rocks")),
        mystery("waves", "Waves", setOf("acrobatics", "escape_artist", "knowledge_nature", "swim"), "Master cold and water and freely apply selected metamagic to those spells.", listOf("touch_of_the_sea", "slipstream", "water_breathing", "wall_of_ice", "geyser", "fluid_form", "vortex", "seamantle", "tsunami")),
        mystery("wind", "Wind", setOf("acrobatics", "escape_artist", "fly", "stealth"), "Master air and electricity and freely apply selected metamagic to those spells.", listOf("alter_winds", "gust_of_wind", "cloak_of_winds", "river_of_wind", "control_winds", "sirocco", "control_weather", "whirlwind", "winds_of_vengeance")),
    )

    val revelations = buildList {
        addAll(revelations("battle", listOf(
            RevelationSpec("battlecry", "Battlecry", "Inspire allies with a powerful battle cry."),
            RevelationSpec("battlefield_clarity", "Battlefield Clarity", "Reroll a failed save against an effect that impairs action."),
            RevelationSpec("combat_healer", "Combat Healer", "Cast cure spells swiftly by expending an additional spell slot.", 7),
            RevelationSpec("iron_skin", "Iron Skin", "Harden your skin as iron body for a limited duration.", 11),
            RevelationSpec("maneuver_mastery", "Maneuver Mastery", "Become highly skilled with one combat maneuver."),
            RevelationSpec("resiliency", "Resiliency", "Continue fighting briefly after being reduced below zero hit points."),
            RevelationSpec("skill_at_arms", "Skill at Arms", "Gain proficiency with martial weapons and heavy armor."),
            RevelationSpec("surprising_charge", "Surprising Charge", "Move with sudden speed as an immediate action."),
            RevelationSpec("war_sight", "War Sight", "Roll initiative multiple times and choose the preferred result."),
            RevelationSpec("weapon_mastery", "Weapon Mastery", "Gain combat feats for one selected weapon."),
        )))
        addAll(revelations("bones", listOf(
            RevelationSpec("armor_of_bones", "Armor of Bones", "Conjure scaling armor made of bones."),
            RevelationSpec("bleeding_wounds", "Bleeding Wounds", "Damaging necromancy spells cause persistent bleeding."),
            RevelationSpec("deaths_touch", "Death's Touch", "Make a negative-energy melee touch attack."),
            RevelationSpec("near_death", "Near Death", "Gain bonuses against poison, disease, death, and similar effects."),
            RevelationSpec("raise_the_dead", "Raise the Dead", "Animate a corpse as a temporary undead servant."),
            RevelationSpec("resist_life", "Resist Life", "React to positive and negative energy as though undead."),
            RevelationSpec("soul_siphon", "Soul Siphon", "Drain a target's life force and gain temporary vitality.", 7),
            RevelationSpec("spirit_walk", "Spirit Walk", "Become incorporeal for a short time.", 11),
            RevelationSpec("undead_servitude", "Undead Servitude", "Command undead through channeled negative energy."),
            RevelationSpec("voice_of_the_grave", "Voice of the Grave", "Speak with dead creatures for limited rounds each day."),
        )))
        addAll(revelations("flame", listOf(
            RevelationSpec("burning_magic", "Burning Magic", "Fire spells set damaged targets alight."),
            RevelationSpec("cinder_dance", "Cinder Dance", "Move confidently through fire, ash, and difficult terrain."),
            RevelationSpec("fire_breath", "Fire Breath", "Breathe a scaling cone of flame."),
            RevelationSpec("firestorm", "Firestorm", "Create multiple areas of intense flame.", 11),
            RevelationSpec("form_of_flame", "Form of Flame", "Assume the form of a fire elemental.", 7),
            RevelationSpec("gaze_of_flames", "Gaze of Flames", "See through fire, smoke, and eventually scry through flame."),
            RevelationSpec("heat_aura", "Heat Aura", "Radiate punishing heat around yourself."),
            RevelationSpec("molten_skin", "Molten Skin", "Gain scaling resistance and eventually immunity to fire."),
            RevelationSpec("touch_of_flame", "Touch of Flame", "Make a fiery touch attack and later empower weapons with flame."),
            RevelationSpec("wings_of_fire", "Wings of Fire", "Manifest fiery wings and fly.", 7),
        )))
        addAll(revelations("heavens", listOf(
            RevelationSpec("awesome_display", "Awesome Display", "Make your pattern spells affect stronger creatures."),
            RevelationSpec("coat_of_many_stars", "Coat of Many Stars", "Conjure a scaling coat of celestial armor."),
            RevelationSpec("dweller_in_darkness", "Dweller in Darkness", "Summon a terrifying otherworldly presence.", 11),
            RevelationSpec("guiding_star", "Guiding Star", "Use a visible star to improve direction and selected checks."),
            RevelationSpec("interstellar_void", "Interstellar Void", "Assault a foe with the freezing void between stars."),
            RevelationSpec("lure_of_the_heavens", "Lure of the Heavens", "Ignore gravity in stages, eventually gaining flight."),
            RevelationSpec("mantle_of_moonlight", "Mantle of Moonlight", "Enrage and confuse a creature with moonlight."),
            RevelationSpec("moonlight_bridge", "Moonlight Bridge", "Create a bridge of solid moonlight."),
            RevelationSpec("spray_of_shooting_stars", "Spray of Shooting Stars", "Fire bursts of searing starlight."),
            RevelationSpec("star_chart", "Star Chart", "Consult the stars as divination.", 7),
        )))
        addAll(revelations("life", listOf(
            RevelationSpec("channel", "Channel", "Channel positive energy like a cleric."),
            RevelationSpec("combat_healer", "Combat Healer", "Cast cure spells swiftly by expending an additional spell slot.", 7),
            RevelationSpec("delay_affliction", "Delay Affliction", "Temporarily suppress a harmful condition."),
            RevelationSpec("energy_body", "Energy Body", "Become a form of healing positive energy."),
            RevelationSpec("enhanced_cures", "Enhanced Cures", "Use your oracle level when determining cure-spell limits."),
            RevelationSpec("healing_hands", "Healing Hands", "Improve Heal checks and the number of creatures treated."),
            RevelationSpec("life_link", "Life Link", "Transfer allies' wounds to yourself."),
            RevelationSpec("lifesense", "Lifesense", "Sense living creatures as though with blindsight.", 11),
            RevelationSpec("safe_curing", "Safe Curing", "Cast cure spells without provoking attacks of opportunity."),
            RevelationSpec("spirit_boost", "Spirit Boost", "Excess healing becomes temporary hit points."),
        )))
        addAll(revelations("lore", listOf(
            RevelationSpec("arcane_archivist", "Arcane Archivist", "Temporarily add an arcane spell from a spellbook to your repertoire.", 11),
            RevelationSpec("automatic_writing", "Automatic Writing", "Gain divinatory answers through trance writing."),
            RevelationSpec("brain_drain", "Brain Drain", "Read memories and knowledge from a target."),
            RevelationSpec("focused_trance", "Focused Trance", "Enter a trance for a large bonus on an Intelligence check."),
            RevelationSpec("lore_keeper", "Lore Keeper", "Use Charisma in place of Intelligence for Knowledge checks."),
            RevelationSpec("mental_acuity", "Mental Acuity", "Gain permanent Intelligence increases over time.", 7),
            RevelationSpec("sidestep_secret", "Sidestep Secret", "Use Charisma instead of Dexterity for Armor Class and Reflex saves."),
            RevelationSpec("spontaneous_symbology", "Spontaneous Symbology", "Cast symbol spells spontaneously.", 11),
            RevelationSpec("think_on_it", "Think On It", "Retry a failed Knowledge check after contemplation."),
            RevelationSpec("whirlwind_lesson", "Whirlwind Lesson", "Temporarily grant an ally one of your trained abilities."),
        )))
        addAll(revelations("nature", listOf(
            RevelationSpec("bonded_mount", "Bonded Mount", "Gain an unusually intelligent animal companion as a mount."),
            RevelationSpec("erosion_touch", "Erosion Touch", "Ignore hardness when damaging objects with a touch."),
            RevelationSpec("friend_to_the_animals", "Friend to the Animals", "Improve nearby animals' saving throws and learn summon nature's ally spells."),
            RevelationSpec("life_leach", "Life Leach", "Drain life from nearby creatures to heal yourself.", 7),
            RevelationSpec("natural_divination", "Natural Divination", "Read natural signs for combat or skill insight."),
            RevelationSpec("natures_whispers", "Nature's Whispers", "Use Charisma instead of Dexterity for Armor Class and CMD."),
            RevelationSpec("speak_with_animals", "Speak with Animals", "Speak with progressively broader categories of animals."),
            RevelationSpec("spirit_of_nature", "Spirit of Nature", "Call on nature to stabilize and restore you near death."),
            RevelationSpec("transcendental_bond", "Transcendental Bond", "Communicate and share magic with bonded allies."),
            RevelationSpec("undo_artifice", "Undo Artifice", "Reduce a crafted object to raw materials.", 11),
        )))
        addAll(revelations("stone", listOf(
            RevelationSpec("acid_skin", "Acid Skin", "Gain scaling resistance and eventually immunity to acid."),
            RevelationSpec("clobbering_strike", "Clobbering Strike", "Critical hits with stone or bludgeoning spells knock targets prone."),
            RevelationSpec("crystal_sight", "Crystal Sight", "See through earth and stone."),
            RevelationSpec("earth_glide", "Earth Glide", "Move through earth and stone.", 7),
            RevelationSpec("mighty_pebble", "Mighty Pebble", "Charge a stone with powerful magical force."),
            RevelationSpec("rock_throwing", "Rock Throwing", "Gain the rock throwing and rock catching abilities."),
            RevelationSpec("shard_explosion", "Shard Explosion", "Burst into damaging stone shards."),
            RevelationSpec("steelbreaker_skin", "Steelbreaker Skin", "Harden your skin and damage striking weapons.", 7),
            RevelationSpec("stone_stability", "Stone Stability", "Gain strong resistance to movement combat maneuvers."),
            RevelationSpec("touch_of_acid", "Touch of Acid", "Make an acid touch attack and later empower weapons with acid."),
        )))
        addAll(revelations("waves", listOf(
            RevelationSpec("blizzard", "Blizzard", "Create a vast damaging blizzard.", 11),
            RevelationSpec("fluid_nature", "Fluid Nature", "Resist combat maneuvers and critical-hit confirmation."),
            RevelationSpec("fluid_travel", "Fluid Travel", "Walk upon liquids and eventually travel beneath them."),
            RevelationSpec("freezing_spells", "Freezing Spells", "Cold spells slow creatures that fail their saves."),
            RevelationSpec("ice_armor", "Ice Armor", "Conjure scaling armor of ice."),
            RevelationSpec("icy_skin", "Icy Skin", "Gain scaling resistance and eventually immunity to cold."),
            RevelationSpec("punitive_transformation", "Punitive Transformation", "Transform a foe into a harmless animal.", 7),
            RevelationSpec("water_form", "Water Form", "Assume the form of a water elemental.", 7),
            RevelationSpec("water_sight", "Water Sight", "See through mist and eventually scry through calm water."),
            RevelationSpec("wintry_touch", "Wintry Touch", "Make a cold touch attack and later empower weapons with frost."),
        )))
        addAll(revelations("wind", listOf(
            RevelationSpec("air_barrier", "Air Barrier", "Conjure a scaling shell of protective air."),
            RevelationSpec("gaseous_form", "Gaseous Form", "Assume gaseous form for a limited duration.", 7),
            RevelationSpec("invisibility", "Invisibility", "Become invisible and eventually use greater invisibility.", 3),
            RevelationSpec("lightning_breath", "Lightning Breath", "Breathe a scaling line of electricity."),
            RevelationSpec("spark_skin", "Spark Skin", "Gain scaling resistance and eventually immunity to electricity."),
            RevelationSpec("thunderburst", "Thunderburst", "Create a damaging, deafening blast of air.", 7),
            RevelationSpec("touch_of_electricity", "Touch of Electricity", "Make an electric touch attack and later empower weapons with shock."),
            RevelationSpec("vortex_spells", "Vortex Spells", "Critical hits with attack spells stagger their targets."),
            RevelationSpec("wind_sight", "Wind Sight", "Ignore wind and distance penalties and remotely perceive through open air."),
            RevelationSpec("wings_of_air", "Wings of Air", "Manifest cloudlike wings and fly.", 7),
        )))
    }

    val curses = listOf(
        SelectableOptionDef("oracle_curse_clouded_vision", CURSE, "Clouded Vision", "See only 30 feet, with darkvision; the range and supernatural senses improve at curse levels 5, 10, and 15."),
        SelectableOptionDef("oracle_curse_deaf", CURSE, "Deaf", "You are deaf, but cast all spells as though modified by Silent Spell without adjusting level or casting time; perception and alternate senses improve at curse levels 5, 10, and 15."),
        SelectableOptionDef("oracle_curse_haunted", CURSE, "Haunted", "Malevolent spirits interfere with your stored gear, but grant additional telekinetic and illusion spells as your curse level rises."),
        SelectableOptionDef("oracle_curse_lame", CURSE, "Lame", "One leg is permanently impaired, reducing speed by 10 feet; encumbrance, armor, and fatigue penalties are progressively overcome."),
        SelectableOptionDef("oracle_curse_tongues", CURSE, "Tongues", "In stressful situations you can speak and understand only selected languages; the available languages expand as your curse level rises."),
        SelectableOptionDef("oracle_curse_wasting", CURSE, "Wasting", "Take a -4 penalty on Charisma-based skills other than Intimidate, but gain resistance and eventually immunity to disease and debilitating conditions."),
    )

    val all: List<SelectableOptionDef> = mysteries + revelations + curses
}

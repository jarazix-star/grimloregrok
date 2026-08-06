package com.grimlore.app.content

import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef

/**
 * All 33 Core Rulebook (2009) cleric domains, verified individually against the local 6th-printing
 * Core Rulebook and cross-checked against the generated PCGen parity corpus. A handful of
 * same-named domains from later books - Vermin, Erosion, Ruins, Void, and Scalykind - were checked
 * and excluded as non-Core. `description` paraphrases the granted
 * powers (too varied for a flat StatModifier, same treatment as hexes/discoveries); the real
 * mechanical payoff is `grantedSpellsByLevel`, which references spells already in
 * `RulesDatabase.spells` - picking a domain actually unlocks its 9-level spell list for the
 * character, the same real content other casters already draw from, not new spell entries.
 * Available to both Cleric and Inquisitor (`ClericDomains.pool`), since Inquisitors pick from the
 * same domain list for their single domain.
 */
object CoreDomains {
    const val POOL = "cleric_domain"

    val all: List<SelectableOptionDef> = listOf(
        SelectableOptionDef(
            id = "domain_air", poolId = POOL, name = "Air",
            description = "Lightning Arc (Sp): ranged touch, 1d6 electricity +1/2 cleric levels, 3+Wis/day. Electricity resistance 10/20/immune at 6th/12th/20th.",
            grantedSpellsByLevel = mapOf(1 to "obscuring_mist", 2 to "wind_wall", 3 to "gaseous_form", 4 to "air_walk", 5 to "control_winds", 6 to "chain_lightning", 7 to "elemental_body_iv", 8 to "whirlwind", 9 to "elemental_swarm"),
        ),
        SelectableOptionDef(
            id = "domain_animal", poolId = POOL, name = "Animal",
            description = "Speak with Animals (Sp) for 3+cleric level rounds/day. At 4th level, gain an animal companion (effective druid level = cleric level - 3).",
            grantedSpellsByLevel = mapOf(1 to "calm_animals", 2 to "hold_animal", 3 to "dominate_animal", 4 to "summon_monster_iv", 5 to "beast_shape_iii", 6 to "antilife_shell", 7 to "animal_shapes", 8 to "summon_monster_viii", 9 to "shapechange"),
        ),
        SelectableOptionDef(
            id = "domain_artifice", poolId = POOL, name = "Artifice",
            description = "Artificer's Touch (Sp): mending at will; touch attack deals 1d6+1/2 level to objects/constructs, bypassing hardness/DR, 3+Wis/day. At 8th, grant a weapon the dancing quality.",
            grantedSpellsByLevel = mapOf(1 to "animate_rope", 2 to "wood_shape", 3 to "stone_shape", 4 to "minor_creation", 5 to "fabricate", 6 to "major_creation", 7 to "wall_of_iron", 8 to "statue", 9 to "prismatic_sphere"),
        ),
        SelectableOptionDef(
            id = "domain_chaos", poolId = POOL, name = "Chaos",
            description = "Touch of Chaos (Sp): target rolls d20 twice, takes worse, for 1 round, 3+Wis/day. At 8th, grant a weapon the anarchic quality.",
            prerequisites = listOf(Prerequisite.HasAlignment(setOf(Alignment.CHAOTIC_GOOD, Alignment.CHAOTIC_NEUTRAL, Alignment.CHAOTIC_EVIL))),
            grantedSpellsByLevel = mapOf(1 to "protection_from_law", 2 to "align_weapon", 3 to "magic_circle_against_law", 4 to "chaos_hammer", 5 to "dispel_law", 6 to "animate_objects", 7 to "word_of_chaos", 8 to "cloak_of_chaos", 9 to "summon_monster_ix"),
        ),
        SelectableOptionDef(
            id = "domain_charm", poolId = POOL, name = "Charm",
            description = "Dazing Touch (Sp): dazes a living creature 1 round (HD <= cleric level), 3+Wis/day. At 8th, cast charm person as a swift action.",
            grantedSpellsByLevel = mapOf(1 to "charm_person", 2 to "calm_emotions", 3 to "suggestion", 4 to "heroism", 5 to "charm_monster", 6 to "geas_quest", 7 to "insanity", 8 to "demand", 9 to "dominate_monster"),
        ),
        SelectableOptionDef(
            id = "domain_community", poolId = POOL, name = "Community",
            description = "Calming Touch (Sp): touch heals 1d6 nonlethal + cleric level and removes fatigued, shaken, and sickened, 3+Wis/day. At 8th, Unity lets nearby allies use your save against a shared effect, 1/day plus once per four levels beyond 8th.",
            grantedSpellsByLevel = mapOf(1 to "bless", 2 to "shield_other", 3 to "prayer", 4 to "imbue_with_spell_ability", 5 to "telepathic_bond", 6 to "heroes_feast", 7 to "refuge", 8 to "cure_critical_wounds_mass", 9 to "miracle"),
        ),
        SelectableOptionDef(
            id = "domain_darkness", poolId = POOL, name = "Darkness",
            description = "Touch of Darkness (Sp): target treats all others as 20% concealed for rounds = half cleric level, 3+Wis/day. At 8th, see normally in any darkness.",
            grantedSpellsByLevel = mapOf(1 to "obscuring_mist", 2 to "blindness_deafness", 3 to "deeper_darkness", 4 to "shadow_conjuration", 5 to "summon_monster_v", 6 to "shadow_walk", 7 to "power_word_blind", 8 to "shadow_evocation_greater", 9 to "shades"),
        ),
        SelectableOptionDef(
            id = "domain_death", poolId = POOL, name = "Death",
            description = "Bleeding Touch (Sp): 1d6 bleed damage/round, 3+Wis/day. At 8th, channeled negative energy heals you instead of harming.",
            grantedSpellsByLevel = mapOf(1 to "cause_fear", 2 to "death_knell", 3 to "animate_dead", 4 to "death_ward", 5 to "slay_living", 6 to "create_undead", 7 to "destruction", 8 to "create_greater_undead", 9 to "wail_of_the_banshee"),
        ),
        SelectableOptionDef(
            id = "domain_destruction", poolId = POOL, name = "Destruction",
            description = "Destructive Smite (Su): +1/2 cleric level morale bonus on one melee damage roll, 3+Wis/day. At 8th, 30-ft destructive aura auto-confirms crits.",
            grantedSpellsByLevel = mapOf(1 to "true_strike", 2 to "shatter", 3 to "rage", 4 to "inflict_critical_wounds", 5 to "shout", 6 to "harm", 7 to "disintegrate", 8 to "earthquake", 9 to "implosion"),
        ),
        SelectableOptionDef(
            id = "domain_earth", poolId = POOL, name = "Earth",
            description = "Acid Dart (Sp): ranged touch, 1d6 acid +1/2 cleric levels, 3+Wis/day. Acid resistance 10/20/immune at 6th/12th/20th.",
            grantedSpellsByLevel = mapOf(1 to "magic_stone", 2 to "soften_earth_and_stone", 3 to "stone_shape", 4 to "spike_stones", 5 to "wall_of_stone", 6 to "stoneskin", 7 to "elemental_body_iv", 8 to "earthquake", 9 to "elemental_swarm"),
        ),
        SelectableOptionDef(
            id = "domain_evil", poolId = POOL, name = "Evil",
            description = "Touch of Evil (Sp): sickens a creature, 3+Wis/day. At 8th, grant a weapon the unholy quality.",
            prerequisites = listOf(Prerequisite.HasAlignment(setOf(Alignment.LAWFUL_EVIL, Alignment.NEUTRAL_EVIL, Alignment.CHAOTIC_EVIL))),
            grantedSpellsByLevel = mapOf(1 to "protection_from_good", 2 to "align_weapon", 3 to "magic_circle_against_good", 4 to "unholy_blight", 5 to "dispel_good", 6 to "create_undead", 7 to "blasphemy", 8 to "unholy_aura", 9 to "summon_monster_ix"),
        ),
        SelectableOptionDef(
            id = "domain_fire", poolId = POOL, name = "Fire",
            description = "Fire Bolt (Sp): ranged touch, 1d6 fire +1/2 cleric levels, 3+Wis/day. Fire resistance 10/20/immune at 6th/12th/20th.",
            grantedSpellsByLevel = mapOf(1 to "burning_hands", 2 to "produce_flame", 3 to "fireball", 4 to "wall_of_fire", 5 to "fire_shield", 6 to "fire_seeds", 7 to "elemental_body_iv", 8 to "incendiary_cloud", 9 to "elemental_swarm"),
        ),
        SelectableOptionDef(
            id = "domain_glory", poolId = POOL, name = "Glory",
            description = "Touch of Glory (Sp): touch grants a bonus = cleric level on one Cha-based check, 3+Wis/day. At 8th, 30-ft aura acts as sanctuary for allies.",
            grantedSpellsByLevel = mapOf(1 to "shield_of_faith", 2 to "bless_weapon", 3 to "searing_light", 4 to "holy_smite", 5 to "righteous_might", 6 to "undeath_to_death", 7 to "holy_sword", 8 to "holy_aura", 9 to "gate"),
        ),
        SelectableOptionDef(
            id = "domain_good", poolId = POOL, name = "Good",
            description = "Touch of Good (Sp): sacred bonus = half cleric level on an attack roll/check/save for 1 round, 3+Wis/day. At 8th, grant a weapon the holy quality.",
            prerequisites = listOf(Prerequisite.HasAlignment(setOf(Alignment.LAWFUL_GOOD, Alignment.NEUTRAL_GOOD, Alignment.CHAOTIC_GOOD))),
            grantedSpellsByLevel = mapOf(1 to "protection_from_evil", 2 to "align_weapon", 3 to "magic_circle_against_evil", 4 to "holy_smite", 5 to "dispel_evil", 6 to "blade_barrier", 7 to "holy_word", 8 to "holy_aura", 9 to "summon_monster_ix"),
        ),
        SelectableOptionDef(
            id = "domain_healing", poolId = POOL, name = "Healing",
            description = "Rebuke Death (Sp): heal 1d4+1/2 levels to a creature below 0 HP, 3+Wis/day. At 6th, all your cure spells heal +50%.",
            grantedSpellsByLevel = mapOf(1 to "cure_light_wounds", 2 to "cure_moderate_wounds", 3 to "cure_serious_wounds", 4 to "cure_critical_wounds", 5 to "breath_of_life", 6 to "heal", 7 to "regenerate", 8 to "cure_critical_wounds_mass", 9 to "heal_mass"),
        ),
        SelectableOptionDef(
            id = "domain_knowledge", poolId = POOL, name = "Knowledge",
            description = "Lore Keeper (Sp): touch attack reveals info as a Knowledge check of 15 + cleric level + Wis mod. At 6th, cast clairvoyance/clairaudience at will (limited rounds/day).",
            grantedSpellsByLevel = mapOf(1 to "comprehend_languages", 2 to "detect_thoughts", 3 to "speak_with_dead", 4 to "divination", 5 to "true_seeing", 6 to "find_the_path", 7 to "legend_lore", 8 to "discern_location", 9 to "foresight"),
        ),
        SelectableOptionDef(
            id = "domain_law", poolId = POOL, name = "Law",
            description = "Touch of Law (Sp): target treats all d20 rolls as an 11 for 1 round, 3+Wis/day. At 8th, grant a weapon the axiomatic quality.",
            prerequisites = listOf(Prerequisite.HasAlignment(setOf(Alignment.LAWFUL_GOOD, Alignment.LAWFUL_NEUTRAL, Alignment.LAWFUL_EVIL))),
            grantedSpellsByLevel = mapOf(1 to "protection_from_chaos", 2 to "align_weapon", 3 to "magic_circle_against_chaos", 4 to "orders_wrath", 5 to "dispel_chaos", 6 to "hold_monster", 7 to "dictum", 8 to "shield_of_law", 9 to "summon_monster_ix"),
        ),
        SelectableOptionDef(
            id = "domain_liberation", poolId = POOL, name = "Liberation",
            description = "Liberation (Su): act as under freedom of movement for cleric-level rounds/day. At 8th, 30-ft aura suppresses confused/grappled/frightened/panicked/paralyzed/pinned/shaken on allies.",
            grantedSpellsByLevel = mapOf(1 to "remove_fear", 2 to "remove_paralysis", 3 to "remove_curse", 4 to "freedom_of_movement", 5 to "break_enchantment", 6 to "dispel_magic_greater", 7 to "refuge", 8 to "mind_blank", 9 to "freedom"),
        ),
        SelectableOptionDef(
            id = "domain_luck", poolId = POOL, name = "Luck",
            description = "Bit of Luck (Sp): target may reroll one d20 and take the better result next round, 3+Wis/day. At 6th, reroll one of your own d20 rolls (limited uses).",
            grantedSpellsByLevel = mapOf(1 to "true_strike", 2 to "aid", 3 to "protection_from_energy", 4 to "freedom_of_movement", 5 to "break_enchantment", 6 to "mislead", 7 to "spell_turning", 8 to "moment_of_prescience", 9 to "miracle"),
        ),
        SelectableOptionDef(
            id = "domain_madness", poolId = POOL, name = "Madness",
            description = "Vision of Madness (Sp): touch grants +1/2 level to one of attack/save/skill, -equal penalty to the other two, 3 rounds, 3+Wis/day. At 8th, 30-ft confusion aura.",
            grantedSpellsByLevel = mapOf(1 to "confusion_lesser", 2 to "touch_of_idiocy", 3 to "rage", 4 to "confusion", 5 to "nightmare", 6 to "phantasmal_killer", 7 to "insanity", 8 to "scintillating_pattern", 9 to "weird"),
        ),
        SelectableOptionDef(
            id = "domain_magic", poolId = POOL, name = "Magic",
            description = "Hand of the Acolyte (Su): ranged melee-weapon attack at 30 ft using Wis for the attack roll, 3+Wis/day. At 8th, targeted dispel magic as a melee touch attack.",
            grantedSpellsByLevel = mapOf(1 to "identify", 2 to "magic_mouth", 3 to "dispel_magic", 4 to "imbue_with_spell_ability", 5 to "spell_resistance", 6 to "antimagic_field", 7 to "spell_turning", 8 to "protection_from_spells", 9 to "mages_disjunction"),
        ),
        SelectableOptionDef(
            id = "domain_nobility", poolId = POOL, name = "Nobility",
            description = "Inspiring Word (Sp): ally gets +2 morale on attack/save/checks for rounds = half cleric level, 3+Wis/day. At 8th, gain Leadership as a bonus feat.",
            grantedSpellsByLevel = mapOf(1 to "divine_favor", 2 to "enthrall", 3 to "magic_vestment", 4 to "discern_lies", 5 to "command_greater", 6 to "geas_quest", 7 to "repulsion", 8 to "demand", 9 to "storm_of_vengeance"),
        ),
        SelectableOptionDef(
            id = "domain_plant", poolId = POOL, name = "Plant",
            description = "Wooden Fist (Su): unarmed strikes deal lethal damage +1/2 level, no AoO, 3+Wis rounds/day. At 6th, thorny skin damages melee attackers.",
            grantedSpellsByLevel = mapOf(1 to "entangle", 2 to "barkskin", 3 to "plant_growth", 4 to "command_plants", 5 to "wall_of_thorns", 6 to "repel_wood", 7 to "animate_plants", 8 to "control_plants", 9 to "shambler"),
        ),
        SelectableOptionDef(
            id = "domain_protection", poolId = POOL, name = "Protection",
            description = "Resistant Touch (Sp): grant your resistance bonus to an ally for 1 min (lose it yourself meanwhile), 3+Wis/day. At 8th, 30-ft aura: +deflection to AC and energy resistance for allies.",
            grantedSpellsByLevel = mapOf(1 to "sanctuary", 2 to "shield_other", 3 to "protection_from_energy", 4 to "spell_immunity", 5 to "spell_resistance", 6 to "antimagic_field", 7 to "repulsion", 8 to "mind_blank", 9 to "prismatic_sphere"),
        ),
        SelectableOptionDef(
            id = "domain_repose", poolId = POOL, name = "Repose",
            description = "Gentle Rest (Sp): staggers or extends sleep on a living creature 1 round; staggers undead, 3+Wis/day. At 8th, 30-ft aura grants immunity to death effects/energy drain/negative levels.",
            grantedSpellsByLevel = mapOf(1 to "deathwatch", 2 to "gentle_repose", 3 to "speak_with_dead", 4 to "death_ward", 5 to "slay_living", 6 to "undeath_to_death", 7 to "destruction", 8 to "waves_of_exhaustion", 9 to "wail_of_the_banshee"),
        ),
        SelectableOptionDef(
            id = "domain_rune", poolId = POOL, name = "Rune",
            description = "Blast Rune (Sp): invisible rune deals 1d6+1/2 level energy damage when triggered, 3+Wis/day. At 8th, attach a spell to a blast rune.",
            grantedSpellsByLevel = mapOf(1 to "erase", 2 to "secret_page", 3 to "glyph_of_warding", 4 to "explosive_runes", 5 to "planar_binding_lesser", 6 to "glyph_of_warding_greater", 7 to "instant_summons", 8 to "symbol_of_death", 9 to "teleportation_circle"),
        ),
        SelectableOptionDef(
            id = "domain_strength", poolId = POOL, name = "Strength",
            description = "Strength Surge (Sp): touch grants +1/2 level enhancement to Str checks/melee for 1 round, 3+Wis/day. At 8th, add cleric level as an enhancement bonus to Str (limited rounds/day, Str checks only).",
            grantedSpellsByLevel = mapOf(1 to "enlarge_person", 2 to "bulls_strength", 3 to "magic_vestment", 4 to "spell_immunity", 5 to "righteous_might", 6 to "stoneskin", 7 to "grasping_hand", 8 to "clenched_fist", 9 to "crushing_hand"),
        ),
        SelectableOptionDef(
            id = "domain_sun", poolId = POOL, name = "Sun",
            description = "Sun's Blessing (Su): add cleric level to positive-energy channel damage vs. undead; undead can't add channel resistance. At 8th, 30-ft nimbus acts as daylight and damages undead within.",
            grantedSpellsByLevel = mapOf(1 to "endure_elements", 2 to "heat_metal", 3 to "searing_light", 4 to "fire_shield", 5 to "flame_strike", 6 to "fire_seeds", 7 to "sunbeam", 8 to "sunburst", 9 to "prismatic_sphere"),
        ),
        SelectableOptionDef(
            id = "domain_travel", poolId = POOL, name = "Travel",
            description = "Agile Feet (Su): ignore difficult terrain for 1 round, 3+Wis/day. At 8th, teleport up to 10 ft/cleric level per day as a move action, 5-ft increments.",
            grantedSpellsByLevel = mapOf(1 to "longstrider", 2 to "locate_object", 3 to "fly", 4 to "dimension_door", 5 to "teleport", 6 to "find_the_path", 7 to "teleport_greater", 8 to "phase_door", 9 to "astral_projection"),
        ),
        SelectableOptionDef(
            id = "domain_trickery", poolId = POOL, name = "Trickery",
            description = "Copycat (Sp): create a mirror-image double for cleric-level rounds, move action, 3+Wis/day. At 8th, illusion hides you and allies within 30 ft for 1 round/level.",
            grantedSpellsByLevel = mapOf(1 to "disguise_self", 2 to "invisibility", 3 to "nondetection", 4 to "confusion", 5 to "false_vision", 6 to "mislead", 7 to "screen", 8 to "invisibility_mass", 9 to "time_stop"),
        ),
        SelectableOptionDef(
            id = "domain_war", poolId = POOL, name = "War",
            description = "Battle Rage (Sp): touch grants +1/2 cleric level melee damage for 1 round, 3+Wis/day. At 8th, swift action to use any one combat feat for cleric-level rounds/day (must qualify).",
            grantedSpellsByLevel = mapOf(1 to "magic_weapon", 2 to "spiritual_weapon", 3 to "magic_vestment", 4 to "divine_power", 5 to "flame_strike", 6 to "blade_barrier", 7 to "power_word_blind", 8 to "power_word_stun", 9 to "power_word_kill"),
        ),
        SelectableOptionDef(
            id = "domain_water", poolId = POOL, name = "Water",
            description = "Icicle (Sp): ranged touch, 1d6 cold +1/2 cleric levels, 3+Wis/day. Cold resistance 10/20/immune at 6th/12th/20th.",
            grantedSpellsByLevel = mapOf(1 to "obscuring_mist", 2 to "fog_cloud", 3 to "water_breathing", 4 to "control_water", 5 to "ice_storm", 6 to "cone_of_cold", 7 to "elemental_body_iv", 8 to "horrid_wilting", 9 to "elemental_swarm"),
        ),
        SelectableOptionDef(
            id = "domain_weather", poolId = POOL, name = "Weather",
            description = "Storm Burst (Sp): ranged touch deals 1d6 nonlethal +1/2 cleric levels and gives -2 on attacks for 1 round, 3+Wis/day. At 8th, Lightning Lord grants cleric-level call lightning bolts per day.",
            grantedSpellsByLevel = mapOf(1 to "obscuring_mist", 2 to "fog_cloud", 3 to "call_lightning", 4 to "sleet_storm", 5 to "ice_storm", 6 to "control_winds", 7 to "control_weather", 8 to "whirlwind", 9 to "storm_of_vengeance"),
        ),
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.RaceDef
import com.grimlore.app.model.Size
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Non-core playable races from the Advanced Race Guide's Featured/Uncommon/Standard/Advanced/
 * Monstrous/Very Powerful race-point tiers on d20pfsrd, built to the same shape as [CoreRaces]:
 * structured ability/size/speed/skill-point fields feed the engine directly, while special
 * abilities (darkvision, spell-like abilities, natural attacks, etc.) are flavor-only
 * `standardTraits` entries - see CoreRaces.human's doc precedent. Lashunta's ability modifiers
 * differ by gender in the source material (Male: Str/Int/-Wis, Female: Cha/Int/-Con); only the
 * female block is modeled since RaceDef has no gender axis. Excludes the "Race Points Unknown"
 * tier (Aphorite, Duskwalker, Yaddithian, etc.) - scattered, lower-confidence splatbook races
 * not pulled in this pass.
 */
object ARGRaces {
    // ---- Featured Races ----

    val aasimar = RaceDef(
        id = "aasimar", name = "Aasimar", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.WIS to 2, Ability.CHA to 2),
        standardTraits = listOf("aasimar_celestial_resistance", "aasimar_skilled", "aasimar_spell_like_ability", "aasimar_darkvision"),
        traitModifiers = mapOf("aasimar_celestial_resistance" to listOf(
            StatModifier(StatTarget.RESISTANCE_ACID, 5),
            StatModifier(StatTarget.RESISTANCE_COLD, 5),
            StatModifier(StatTarget.RESISTANCE_ELECTRICITY, 5),
        )),
    )
    val catfolk = RaceDef(
        id = "catfolk", name = "Catfolk", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.CHA to 2, Ability.WIS to -2),
        standardTraits = listOf("catfolk_cats_luck", "catfolk_natural_hunter", "catfolk_sprinter", "catfolk_low_light_vision"),
    )
    val dhampir = RaceDef(
        id = "dhampir", name = "Dhampir", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.CHA to 2, Ability.CON to -2),
        standardTraits = listOf(
            "dhampir_undead_resistance", "dhampir_resist_level_drain", "dhampir_manipulative",
            "dhampir_spell_like_abilities", "dhampir_low_light_vision", "dhampir_light_sensitivity",
            "dhampir_negative_energy_affinity",
        ),
    )
    val drow = RaceDef(
        id = "drow", name = "Drow", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.CHA to 2, Ability.CON to -2),
        standardTraits = listOf(
            "drow_weapon_familiarity", "drow_immunities", "drow_spell_resistance", "drow_keen_senses",
            "drow_spell_like_abilities", "drow_poison_use", "drow_superior_darkvision", "drow_light_blindness",
        ),
    )
    val fetchling = RaceDef(
        id = "fetchling", name = "Fetchling", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.CHA to 2, Ability.WIS to -2),
        standardTraits = listOf(
            "fetchling_shadow_blending", "fetchling_shadowy_resistance", "fetchling_skilled",
            "fetchling_spell_like_abilities", "fetchling_low_light_vision",
        ),
        traitModifiers = mapOf("fetchling_shadowy_resistance" to listOf(
            StatModifier(StatTarget.RESISTANCE_COLD, 5),
            StatModifier(StatTarget.RESISTANCE_ELECTRICITY, 5),
        )),
    )
    val goblin = RaceDef(
        id = "goblin", name = "Goblin", size = Size.SMALL, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 4, Ability.STR to -2, Ability.CHA to -2),
        standardTraits = listOf("goblin_skilled", "goblin_fast_movement", "goblin_darkvision"),
    )
    val hobgoblin = RaceDef(
        id = "hobgoblin", name = "Hobgoblin", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.CON to 2),
        standardTraits = listOf("hobgoblin_sneaky", "hobgoblin_darkvision"),
    )
    val ifrit = RaceDef(
        id = "ifrit", name = "Ifrit", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.CHA to 2, Ability.WIS to -2),
        standardTraits = listOf("ifrit_energy_resistance_fire", "ifrit_spell_like_ability", "ifrit_fire_affinity", "ifrit_darkvision"),
        traitModifiers = mapOf("ifrit_energy_resistance_fire" to listOf(StatModifier(StatTarget.RESISTANCE_FIRE, 5))),
    )
    val kobold = RaceDef(
        id = "kobold", name = "Kobold", size = Size.SMALL, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.STR to -4, Ability.CON to -2),
        standardTraits = listOf("kobold_natural_armor", "kobold_crafty", "kobold_darkvision", "kobold_light_sensitivity"),
    )
    val orc = RaceDef(
        id = "orc", name = "Orc", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.STR to 4, Ability.INT to -2, Ability.WIS to -2, Ability.CHA to -2),
        standardTraits = listOf("orc_ferocity", "orc_weapon_familiarity", "orc_darkvision", "orc_light_sensitivity"),
    )
    val oread = RaceDef(
        id = "oread", name = "Oread", size = Size.MEDIUM, baseSpeed = 20,
        abilityModifiers = mapOf(Ability.STR to 2, Ability.WIS to 2, Ability.CHA to -2),
        standardTraits = listOf("oread_energy_resistance_acid", "oread_spell_like_ability", "oread_darkvision", "oread_earth_affinity"),
        traitModifiers = mapOf("oread_energy_resistance_acid" to listOf(StatModifier(StatTarget.RESISTANCE_ACID, 5))),
    )
    val ratfolk = RaceDef(
        id = "ratfolk", name = "Ratfolk", size = Size.SMALL, baseSpeed = 20,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.INT to 2, Ability.STR to -2),
        standardTraits = listOf("ratfolk_tinker", "ratfolk_rodent_empathy", "ratfolk_swarming", "ratfolk_darkvision"),
    )
    val sylph = RaceDef(
        id = "sylph", name = "Sylph", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.INT to 2, Ability.CON to -2),
        standardTraits = listOf("sylph_energy_resistance_electricity", "sylph_spell_like_ability", "sylph_darkvision", "sylph_air_affinity"),
        traitModifiers = mapOf("sylph_energy_resistance_electricity" to listOf(StatModifier(StatTarget.RESISTANCE_ELECTRICITY, 5))),
    )
    val tengu = RaceDef(
        id = "tengu", name = "Tengu", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.WIS to 2, Ability.CON to -2),
        standardTraits = listOf("tengu_sneaky", "tengu_gifted_linguist", "tengu_swordtrained", "tengu_natural_weapons", "tengu_low_light_vision"),
    )
    val tiefling = RaceDef(
        id = "tiefling", name = "Tiefling", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.INT to 2, Ability.CHA to -2),
        standardTraits = listOf(
            "tiefling_fiendish_resistance", "tiefling_skilled", "tiefling_spell_like_ability",
            "tiefling_darkvision", "tiefling_fiendish_sorcery",
        ),
        traitModifiers = mapOf("tiefling_fiendish_resistance" to listOf(
            StatModifier(StatTarget.RESISTANCE_COLD, 5),
            StatModifier(StatTarget.RESISTANCE_ELECTRICITY, 5),
            StatModifier(StatTarget.RESISTANCE_FIRE, 5),
        )),
    )
    val undine = RaceDef(
        id = "undine", name = "Undine", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.WIS to 2, Ability.STR to -2),
        standardTraits = listOf(
            "undine_cold_resistance", "undine_darkvision", "undine_hydraulic_push", "undine_water_affinity", "undine_swim",
        ),
        traitModifiers = mapOf("undine_cold_resistance" to listOf(StatModifier(StatTarget.RESISTANCE_COLD, 5))),
    )

    // ---- Uncommon Races ----

    val changeling = RaceDef(
        id = "changeling", name = "Changeling", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.WIS to 2, Ability.CHA to 2, Ability.CON to -2),
        standardTraits = listOf("changeling_natural_armor", "changeling_claws", "changeling_darkvision", "changeling_hag_trait"),
    )
    val duergar = RaceDef(
        id = "duergar", name = "Duergar", size = Size.MEDIUM, baseSpeed = 20,
        abilityModifiers = mapOf(Ability.CON to 2, Ability.WIS to 2, Ability.CHA to -4),
        standardTraits = listOf(
            "duergar_immunities", "duergar_stability", "duergar_enlarge_person_spell_like_ability",
            "duergar_invisibility_spell_like_ability", "duergar_superior_darkvision", "duergar_light_sensitivity",
        ),
    )
    val gillman = RaceDef(
        id = "gillman", name = "Gillman", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.CON to 2, Ability.CHA to 2, Ability.WIS to -2),
        standardTraits = listOf("gillman_amphibious", "gillman_enchantment_resistance", "gillman_water_dependent"),
    )
    val grippli = RaceDef(
        id = "grippli", name = "Grippli", size = Size.SMALL, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.WIS to 2, Ability.STR to -2),
        standardTraits = listOf("grippli_camouflage", "grippli_swamp_stride", "grippli_weapon_familiarity", "grippli_darkvision"),
    )
    val kitsune = RaceDef(
        id = "kitsune", name = "Kitsune", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.CHA to 2, Ability.STR to -2),
        standardTraits = listOf("kitsune_agile", "kitsune_change_shape", "kitsune_kitsune_magic", "kitsune_natural_weapons", "kitsune_low_light_vision"),
    )
    val merfolk = RaceDef(
        id = "merfolk", name = "Merfolk", size = Size.MEDIUM, baseSpeed = 5,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.CON to 2, Ability.CHA to 2),
        standardTraits = listOf("merfolk_natural_armor", "merfolk_legless", "merfolk_low_light_vision", "merfolk_amphibious"),
    )
    val nagaji = RaceDef(
        id = "nagaji", name = "Nagaji", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.STR to 2, Ability.CHA to 2, Ability.INT to -2),
        standardTraits = listOf("nagaji_armored_scales", "nagaji_resistant", "nagaji_serpents_sense", "nagaji_low_light_vision"),
    )
    val samsaran = RaceDef(
        id = "samsaran", name = "Samsaran", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.INT to 2, Ability.WIS to 2, Ability.CON to -2),
        standardTraits = listOf("samsaran_lifebound", "samsaran_shards_of_the_past", "samsaran_low_light_vision", "samsaran_samsaran_magic"),
    )
    val strix = RaceDef(
        id = "strix", name = "Strix", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.CHA to -2),
        standardTraits = listOf("strix_nocturnal", "strix_suspicious", "strix_hatred", "strix_darkvision", "strix_low_light_vision", "strix_fly"),
    )
    val suli = RaceDef(
        id = "suli", name = "Suli", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.STR to 2, Ability.CHA to 2, Ability.INT to -2),
        standardTraits = listOf("suli_energy_resistance", "suli_negotiator", "suli_elemental_assault", "suli_low_light_vision"),
        traitModifiers = mapOf("suli_energy_resistance" to listOf(
            StatModifier(StatTarget.RESISTANCE_ACID, 5),
            StatModifier(StatTarget.RESISTANCE_COLD, 5),
            StatModifier(StatTarget.RESISTANCE_ELECTRICITY, 5),
            StatModifier(StatTarget.RESISTANCE_FIRE, 5),
        )),
    )
    val svirfneblin = RaceDef(
        id = "svirfneblin", name = "Svirfneblin", size = Size.SMALL, baseSpeed = 20,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.WIS to 2, Ability.STR to -2, Ability.CHA to -4),
        standardTraits = listOf(
            "svirfneblin_defensive_training", "svirfneblin_fortunate", "svirfneblin_spell_resistance", "svirfneblin_skills",
            "svirfneblin_stonecunning", "svirfneblin_svirfneblin_magic", "svirfneblin_hatred", "svirfneblin_darkvision", "svirfneblin_low_light_vision",
        ),
    )
    val vanara = RaceDef(
        id = "vanara", name = "Vanara", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.WIS to 2, Ability.CHA to -2),
        standardTraits = listOf("vanara_nimble", "vanara_low_light_vision", "vanara_prehensile_tail"),
    )
    val vishkanya = RaceDef(
        id = "vishkanya", name = "Vishkanya", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.CHA to 2, Ability.WIS to -2),
        standardTraits = listOf(
            "vishkanya_poison_resistance", "vishkanya_keen_senses", "vishkanya_limber", "vishkanya_low_light_vision",
            "vishkanya_poison_use", "vishkanya_toxic", "vishkanya_weapon_familiarity",
        ),
    )
    val wayang = RaceDef(
        id = "wayang", name = "Wayang", size = Size.SMALL, baseSpeed = 20,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.INT to 2, Ability.WIS to -2),
        standardTraits = listOf("wayang_shadow_resistance", "wayang_lurker", "wayang_shadow_magic", "wayang_darkvision", "wayang_light_and_dark"),
    )

    // ---- Standard Races (1-10 RP) ----

    val gnoll = RaceDef(
        id = "gnoll", name = "Gnoll", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.STR to 2, Ability.CON to 2),
        standardTraits = listOf("gnoll_natural_armor", "gnoll_darkvision"),
    )
    val lizardfolk = RaceDef(
        id = "lizardfolk", name = "Lizardfolk", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.STR to 2, Ability.CON to 2),
        standardTraits = listOf("lizardfolk_natural_armor", "lizardfolk_swim", "lizardfolk_bite", "lizardfolk_claws"),
    )
    val locathah = RaceDef(
        id = "locathah", name = "Locathah", size = Size.MEDIUM, baseSpeed = 10,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.WIS to 2, Ability.INT to -2),
        standardTraits = listOf("locathah_amphibious", "locathah_low_light_vision", "locathah_fast_swimmer", "locathah_natural_armor"),
    )
    val monkeyGoblin = RaceDef(
        id = "monkey_goblin", name = "Monkey Goblin", size = Size.SMALL, baseSpeed = 20,
        abilityModifiers = mapOf(Ability.DEX to 4, Ability.WIS to -2, Ability.CHA to -2),
        standardTraits = listOf(
            "monkey_goblin_natural_climber", "monkey_goblin_fearless", "monkey_goblin_acrobatic",
            "monkey_goblin_low_light_vision", "monkey_goblin_prehensile_tail",
        ),
    )
    val skinwalker = RaceDef(
        id = "skinwalker", name = "Skinwalker", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.WIS to 2, Ability.INT to -2),
        standardTraits = listOf("skinwalker_animal_minded", "skinwalker_change_shape", "skinwalker_speak_with_animals", "skinwalker_low_light_vision"),
    )
    val triaxian = RaceDef(
        id = "triaxian", name = "Triaxian", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.CON to 2, Ability.WIS to 2, Ability.STR to -2),
        standardTraits = listOf("triaxian_low_light_vision", "triaxian_keen_senses", "triaxian_bonus_feat", "triaxian_seasoned"),
    )

    // ---- Advanced Races (11-20 RP) ----

    val android = RaceDef(
        id = "android", name = "Android", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.INT to 2, Ability.CHA to -2),
        standardTraits = listOf("android_alert", "android_emotionless", "android_exceptional_senses", "android_constructed", "android_nanite_surge"),
    )
    val aquaticElf = RaceDef(
        id = "aquatic_elf", name = "Aquatic Elf", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.INT to 2, Ability.CON to -2),
        standardTraits = listOf(
            "aquatic_elf_elven_immunities", "aquatic_elf_keen_senses", "aquatic_elf_elven_magic",
            "aquatic_elf_weapon_familiarity", "aquatic_elf_low_light_vision", "aquatic_elf_amphibious",
        ),
    )
    val gathlain = RaceDef(
        id = "gathlain", name = "Gathlain", size = Size.SMALL, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.CHA to 2, Ability.CON to -2),
        standardTraits = listOf("gathlain_natural_armor", "gathlain_spell_like_abilities", "gathlain_low_light_vision", "gathlain_fly"),
    )
    val ghoran = RaceDef(
        id = "ghoran", name = "Ghoran", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.CON to 2, Ability.CHA to 2, Ability.INT to -2),
        standardTraits = listOf(
            "ghoran_natural_armor", "ghoran_natural_magic", "ghoran_seed", "ghoran_past_life_knowledge",
            "ghoran_light_dependent", "ghoran_delicious",
        ),
    )
    val kasatha = RaceDef(
        id = "kasatha", name = "Kasatha", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.WIS to 2),
        standardTraits = listOf(
            "kasatha_greater_defensive_training", "kasatha_desert_runner", "kasatha_stalker",
            "kasatha_spinal_sword_proficiency", "kasatha_jumper", "kasatha_desert_stride", "kasatha_multi_armed",
        ),
    )
    val lashunta = RaceDef(
        id = "lashunta", name = "Lashunta", size = Size.MEDIUM, baseSpeed = 30,
        // Female build - male Lashunta use +2 Str, +2 Int, -2 Wis instead; not separately modeled.
        abilityModifiers = mapOf(Ability.CHA to 2, Ability.INT to 2, Ability.CON to -2),
        standardTraits = listOf("lashunta_knowledgeable", "lashunta_lashunta_magic", "lashunta_limited_telepathy"),
    )
    val shabti = RaceDef(
        id = "shabti", name = "Shabti", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.CON to 2, Ability.CHA to 2),
        standardTraits = listOf(
            "shabti_immortal", "shabti_immune_to_undeath", "shabti_resist_level_drain",
            "shabti_past_life_knowledge", "shabti_shattered_soul", "shabti_spell_like_ability",
        ),
    )
    val syrinx = RaceDef(
        id = "syrinx", name = "Syrinx", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.WIS to 2, Ability.DEX to -2),
        standardTraits = listOf("syrinx_flight", "syrinx_pride", "syrinx_nocturnal", "syrinx_speak_with_avians", "syrinx_low_light_vision", "syrinx_darkvision"),
    )
    val triton = RaceDef(
        id = "triton", name = "Triton", size = Size.MEDIUM, baseSpeed = 5,
        abilityModifiers = mapOf(Ability.STR to 2, Ability.CHA to 2, Ability.DEX to -2),
        standardTraits = listOf("triton_darkvision", "triton_low_light_vision", "triton_natural_armor", "triton_summon_natures_ally"),
    )
    val wyrwood = RaceDef(
        id = "wyrwood", name = "Wyrwood", size = Size.SMALL, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.INT to 2, Ability.CHA to -2),
        standardTraits = listOf("wyrwood_darkvision", "wyrwood_low_light_vision"),
    )
    val wyvaran = RaceDef(
        id = "wyvaran", name = "Wyvaran", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.WIS to 2, Ability.INT to -2),
        standardTraits = listOf("wyvaran_fly", "wyvaran_slapping_tail", "wyvaran_darkvision", "wyvaran_low_light_vision"),
    )

    // ---- Monstrous Races (21-30 RP) ----

    val cecaelia = RaceDef(
        id = "cecaelia", name = "Cecaelia", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.WIS to 2, Ability.INT to -2),
        standardTraits = listOf(
            "cecaelia_darkvision", "cecaelia_natural_armor", "cecaelia_tentacles", "cecaelia_jet",
            "cecaelia_tentacle_sense", "cecaelia_ink_cloud", "cecaelia_amphibious",
        ),
    )
    val centaur = RaceDef(
        id = "centaur", name = "Centaur", size = Size.LARGE, baseSpeed = 50,
        abilityModifiers = mapOf(Ability.STR to 4, Ability.DEX to 2, Ability.CON to 2, Ability.WIS to 2),
        standardTraits = listOf("centaur_darkvision", "centaur_natural_armor", "centaur_quadruped", "centaur_stable"),
    )
    val grindylow = RaceDef(
        id = "grindylow", name = "Grindylow", size = Size.SMALL, baseSpeed = 15,
        abilityModifiers = mapOf(Ability.DEX to 4, Ability.INT to -2, Ability.WIS to -2, Ability.CHA to -2),
        standardTraits = listOf("grindylow_amphibious", "grindylow_natural_armor", "grindylow_darkvision", "grindylow_bite", "grindylow_jet", "grindylow_tangling_tentacles"),
    )
    val ogre = RaceDef(
        id = "ogre", name = "Ogre", size = Size.LARGE, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.STR to 4, Ability.CON to 2, Ability.INT to -2, Ability.CHA to -2),
        standardTraits = listOf("ogre_natural_armor", "ogre_reach", "ogre_darkvision", "ogre_low_light_vision"),
    )
    val sahuagin = RaceDef(
        id = "sahuagin", name = "Sahuagin", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.STR to 2, Ability.WIS to 2, Ability.CHA to -2),
        standardTraits = listOf(
            "sahuagin_fast_swimmer", "sahuagin_blindsense", "sahuagin_darkvision", "sahuagin_natural_armor",
            "sahuagin_bite", "sahuagin_claws", "sahuagin_blood_frenzy", "sahuagin_light_blindness",
        ),
    )
    val shobhad = RaceDef(
        id = "shobhad", name = "Shobhad", size = Size.LARGE, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.WIS to 2),
        standardTraits = listOf(
            "shobhad_greater_defensive_training", "shobhad_ferocity", "shobhad_stalker",
            "shobhad_racial_weapon_proficiency", "shobhad_jumper", "shobhad_desert_stride", "shobhad_multi_armed",
        ),
    )
    val trox = RaceDef(
        id = "trox", name = "Trox", size = Size.LARGE, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.STR to 8, Ability.DEX to -2, Ability.INT to -2, Ability.WIS to -2, Ability.CHA to -2),
        standardTraits = listOf("trox_burrow", "trox_frenzy", "trox_darkvision", "trox_grabbing_appendages"),
    )

    // ---- Very Powerful Races (31+ RP) ----

    val adaros = RaceDef(
        id = "adaros", name = "Adaros", size = Size.MEDIUM, baseSpeed = 10,
        abilityModifiers = mapOf(Ability.STR to 2, Ability.DEX to 2, Ability.CON to 2, Ability.INT to -2),
        standardTraits = listOf(
            "adaros_amphibious", "adaros_blindsense", "adaros_low_light_vision", "adaros_darkvision",
            "adaros_keen_scent", "adaros_powerful_bite", "adaros_rain_frenzy", "adaros_poison_use", "adaros_speak_with_sharks",
        ),
    )
    val drider = RaceDef(
        id = "drider", name = "Drider", size = Size.LARGE, baseSpeed = 40,
        abilityModifiers = mapOf(Ability.STR to 2, Ability.DEX to 2, Ability.CON to 4, Ability.WIS to 2),
        standardTraits = listOf("drider_climb", "drider_darkvision", "drider_greater_spell_resistance", "drider_natural_armor", "drider_hard_to_trip", "drider_quadruped"),
    )
    val gargoyle = RaceDef(
        id = "gargoyle", name = "Gargoyle", size = Size.MEDIUM, baseSpeed = 30,
        abilityModifiers = mapOf(Ability.STR to 2, Ability.CON to 4, Ability.INT to -2, Ability.WIS to -2, Ability.CHA to -2),
        standardTraits = listOf(
            "gargoyle_damage_reduction", "gargoyle_natural_armor", "gargoyle_stealth_bonus",
            "gargoyle_fly", "gargoyle_natural_attacks", "gargoyle_darkvision",
        ),
        traitModifiers = mapOf(
            "gargoyle_damage_reduction" to listOf(
                StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "magic"),
            ),
        ),
    )

    val all: List<RaceDef> = listOf(
        aasimar, catfolk, dhampir, drow, fetchling, goblin, hobgoblin, ifrit, kobold, orc, oread, ratfolk, sylph, tengu, tiefling, undine,
        changeling, duergar, gillman, grippli, kitsune, merfolk, nagaji, samsaran, strix, suli, svirfneblin, vanara, vishkanya, wayang,
        gnoll, lizardfolk, locathah, monkeyGoblin, skinwalker, triaxian,
        android, aquaticElf, gathlain, ghoran, kasatha, lashunta, shabti, syrinx, triton, wyrwood, wyvaran,
        cecaelia, centaur, grindylow, ogre, sahuagin, shobhad, trox,
        adaros, drider, gargoyle,
    )
}

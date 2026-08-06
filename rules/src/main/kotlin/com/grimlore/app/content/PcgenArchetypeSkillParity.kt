package com.grimlore.app.content

import com.grimlore.app.model.ArchetypeDef

/**
 * Generated from the declared-OGL PCGen corpus by scripts/pcgen_skill_audit.py.
 * Contains mechanics only; source prose remains outside the distributable catalog.
 */
object PcgenArchetypeSkillParity {
    private data class ArchetypeSkillRule(
        val replacesClassSkillIds: Set<String>?,
        val grantedClassSkillIds: Set<String>,
        val skillPointsPerLevelOverride: Int?,
        val source: String,
    )

    private val rules: Map<String, ArchetypeSkillRule> = mapOf(
        "alchemist_alchemical_sapper" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "knowledge_engineering", "stealth",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "alchemist_interrogator" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "intimidate", "sense_motive",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "alchemist_metamorph" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "disguise",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "alchemist_preservationist" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "handle_animal",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_magic",
        ),
        "alchemist_saboteur" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "appraise", "craft", "disable_device", "fly", "heal", "knowledge_arcana", "knowledge_engineering",
            "perception", "profession", "sleight_of_hand", "spellcraft", "survival", "use_magic_device",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "advanced_race_guide",
        ),
        "barbarian_brutish_swamper" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "knowledge_geography", "knowledge_local",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "barbarian_cave_dweller" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "climb", "craft", "handle_animal", "intimidate", "knowledge_nature", "perception",
            "stealth", "survival", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "barbarian_geminate_invoker" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "knowledge_history", "knowledge_religion", "linguistics",
        ),
            skillPointsPerLevelOverride = null,
            source = "adventurers_guide",
        ),
        "barbarian_urban_barbarian" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "climb", "craft", "diplomacy", "intimidate", "knowledge_local", "knowledge_nobility",
            "linguistics", "perception", "profession", "ride", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_combat",
        ),
        "bard_cultivator" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "survival",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "brawler_snakebite_striker" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "bluff", "climb", "craft", "escape_artist", "handle_animal",
            "knowledge_dungeoneering", "knowledge_local", "perception", "profession", "ride", "sense_motive",
            "stealth", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "advanced_class_guide",
        ),
        "brawler_steel_breaker" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "climb", "craft", "escape_artist", "handle_animal", "intimidate",
            "knowledge_engineering", "knowledge_local", "perception", "profession", "ride", "sense_motive",
            "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "advanced_class_guide",
        ),
        "brawler_strangler" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "stealth",
        ),
            skillPointsPerLevelOverride = null,
            source = "advanced_class_guide",
        ),
        "brawler_wild_child" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "heal",
        ),
            skillPointsPerLevelOverride = null,
            source = "advanced_class_guide",
        ),
        "cavalier_hussar" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "acrobatics", "escape_artist", "stealth", "survival",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "cavalier_saurian_champion" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "acrobatics", "knowledge_nature", "perception", "survival",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "cleric_cardinal" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "bluff", "intimidate", "knowledge_geography", "knowledge_local",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "cleric_evangelist" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "perform",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_combat",
        ),
        "druid_ancient_guardian" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "diplomacy", "perform", "sense_motive",
        ),
            skillPointsPerLevelOverride = null,
            source = "monster_codex",
        ),
        "druid_cave_druid" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "climb", "craft", "fly", "handle_animal", "heal", "knowledge_dungeoneering", "knowledge_nature",
            "perception", "profession", "ride", "spellcraft", "survival", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "advanced_players_guide",
        ),
        "druid_feyspeaker" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "bluff", "diplomacy", "disguise", "sense_motive",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "druid_halcyon_druid" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "diplomacy", "knowledge_arcana", "knowledge_dungeoneering", "knowledge_engineering",
            "knowledge_geography", "knowledge_history", "knowledge_local", "knowledge_nature",
            "knowledge_nobility", "knowledge_planes", "knowledge_religion",
        ),
            skillPointsPerLevelOverride = null,
            source = "adventurers_guide",
        ),
        "druid_river_druid" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "diplomacy",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "druid_skinshaper" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "climb", "craft", "disguise", "fly", "handle_animal", "heal", "knowledge_geography",
            "knowledge_nature", "perception", "profession", "spellcraft", "survival", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "druid_sunrider" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "climb", "craft", "fly", "handle_animal", "heal", "knowledge_geography", "knowledge_local",
            "knowledge_nature", "perception", "ride", "spellcraft", "survival", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "adventurers_guide",
        ),
        "druid_urban_druid" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "diplomacy", "knowledge_history", "knowledge_local", "knowledge_religion",
        ),
            skillPointsPerLevelOverride = null,
            source = "advanced_players_guide",
        ),
        "fighter_armiger" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "knowledge_local", "knowledge_planes",
        ),
            skillPointsPerLevelOverride = null,
            source = "adventurers_guide",
        ),
        "fighter_cad" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "acrobatics", "bluff", "escape_artist", "sleight_of_hand", "stealth",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_combat",
        ),
        "fighter_gladiator" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "perform",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_combat",
        ),
        "fighter_skirmisher" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "acrobatics", "stealth",
        ),
            skillPointsPerLevelOverride = 4,
            source = "ultimate_wilderness",
        ),
        "fighter_tactician" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "diplomacy", "knowledge_geography", "knowledge_nobility", "linguistics", "sense_motive",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_combat",
        ),
        "hunter_chameleon_adept" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "diplomacy",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "hunter_courtly_hunter" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "bluff", "climb", "craft", "diplomacy", "handle_animal", "heal", "intimidate",
            "knowledge_dungeoneering", "perception", "profession", "ride", "sense_motive", "spellcraft",
            "stealth", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "hunter_divine_hunter" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "climb", "craft", "handle_animal", "heal", "intimidate", "knowledge_geography", "knowledge_nature",
            "knowledge_religion", "perception", "profession", "ride", "spellcraft", "stealth", "survival",
            "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "advanced_class_guide",
        ),
        "hunter_patient_ambusher" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "disable_device",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "hunter_roof_runner" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "acrobatics", "escape_artist", "sleight_of_hand",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "inquisitor_cloaked_wolf" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "bluff", "climb", "craft", "diplomacy", "disguise", "heal", "knowledge_arcana",
            "knowledge_dungeoneering", "knowledge_nature", "knowledge_planes", "knowledge_religion",
            "perception", "profession", "ride", "sense_motive", "sleight_of_hand", "spellcraft", "stealth",
            "survival", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "inquisitor_umbral_stalker" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "bluff", "climb", "craft", "disguise", "heal", "intimidate", "knowledge_arcana",
            "knowledge_dungeoneering", "knowledge_nature", "knowledge_planes", "knowledge_religion",
            "perception", "profession", "ride", "sense_motive", "spellcraft", "stealth", "survival", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "investigator_cipher" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "appraise", "climb", "craft", "disable_device", "disguise", "escape_artist", "heal",
            "knowledge_arcana", "knowledge_dungeoneering", "knowledge_engineering", "knowledge_geography",
            "knowledge_history", "knowledge_local", "knowledge_nature", "knowledge_nobility",
            "knowledge_planes", "knowledge_religion", "linguistics", "perception", "profession",
            "sense_motive", "sleight_of_hand", "spellcraft", "stealth", "use_magic_device",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "investigator_natural_philosopher" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "appraise", "bluff", "climb", "craft", "diplomacy", "disable_device", "disguise",
            "escape_artist", "heal", "intimidate", "knowledge_arcana", "knowledge_dungeoneering",
            "knowledge_engineering", "knowledge_geography", "knowledge_history", "knowledge_local",
            "knowledge_nature", "knowledge_nobility", "knowledge_planes", "knowledge_religion", "linguistics",
            "perception", "profession", "sense_motive", "sleight_of_hand", "spellcraft", "stealth", "survival",
            "use_magic_device",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "investigator_psychic_detective" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "appraise", "bluff", "craft", "diplomacy", "disable_device", "disguise", "escape_artist", "heal",
            "intimidate", "knowledge_arcana", "knowledge_dungeoneering", "knowledge_engineering",
            "knowledge_geography", "knowledge_history", "knowledge_local", "knowledge_nature",
            "knowledge_nobility", "knowledge_planes", "knowledge_religion", "linguistics", "perception",
            "profession", "sense_motive", "sleight_of_hand", "spellcraft", "stealth", "use_magic_device",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "occult_adventures",
        ),
        "kineticist_dark_elementalist" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "knowledge_arcana", "knowledge_dungeoneering", "knowledge_engineering", "knowledge_geography",
            "knowledge_history", "knowledge_local", "knowledge_nature", "knowledge_nobility",
            "knowledge_planes", "knowledge_religion",
        ),
            skillPointsPerLevelOverride = null,
            source = "horror_adventures",
        ),
        "kineticist_psychokineticist" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "sense_motive",
        ),
            skillPointsPerLevelOverride = null,
            source = "horror_adventures",
        ),
        "mesmerist_fey_trickster" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "bluff", "craft", "diplomacy", "disguise", "escape_artist", "handle_animal", "intimidate",
            "knowledge_arcana", "knowledge_history", "knowledge_local", "knowledge_nature",
            "knowledge_nobility", "knowledge_religion", "linguistics", "perception", "profession",
            "sense_motive", "sleight_of_hand", "spellcraft", "stealth", "survival", "use_magic_device",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "mesmerist_vexing_daredevil" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "acrobatics",
        ),
            skillPointsPerLevelOverride = null,
            source = "occult_adventures",
        ),
        "monk_brazen_disciple" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "bluff", "climb", "craft", "disguise", "escape_artist", "intimidate",
            "knowledge_history", "knowledge_planes", "perception", "perform", "profession", "sense_motive",
            "stealth",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "adventurers_guide",
        ),
        "monk_karmic_monk" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "climb", "craft", "diplomacy", "escape_artist", "knowledge_history",
            "knowledge_religion", "perception", "perform", "profession", "ride", "sense_motive", "stealth",
            "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "occult_adventures",
        ),
        "monk_sage_counselor" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "bluff", "craft", "diplomacy", "intimidate", "knowledge_history",
            "knowledge_nobility", "knowledge_religion", "perform", "profession", "ride", "sense_motive",
            "stealth", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "monk_sensei" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "diplomacy", "knowledge_arcana", "knowledge_dungeoneering", "knowledge_engineering",
            "knowledge_geography", "knowledge_history", "knowledge_local", "knowledge_nature",
            "knowledge_nobility", "knowledge_planes", "knowledge_religion", "linguistics",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_combat",
        ),
        "occultist_ancestral_aspirant" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "appraise", "bluff", "craft", "diplomacy", "disable_device", "disguise", "fly", "knowledge_arcana",
            "knowledge_engineering", "knowledge_history", "knowledge_nobility", "knowledge_religion",
            "linguistics", "perception", "sense_motive", "sleight_of_hand", "spellcraft", "use_magic_device",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "occultist_battle_host" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "knowledge_local", "knowledge_nobility",
        ),
            skillPointsPerLevelOverride = null,
            source = "occult_adventures",
        ),
        "occultist_geomancer" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "appraise", "craft", "diplomacy", "disguise", "fly", "knowledge_arcana", "knowledge_geography",
            "knowledge_history", "knowledge_nature", "knowledge_planes", "linguistics", "perception",
            "profession", "sense_motive", "sleight_of_hand", "spellcraft", "survival", "use_magic_device",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "occultist_naturalist" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "appraise", "craft", "diplomacy", "disable_device", "disguise", "fly", "knowledge_arcana",
            "knowledge_engineering", "knowledge_history", "knowledge_nature", "knowledge_religion",
            "linguistics", "perception", "profession", "sense_motive", "sleight_of_hand", "spellcraft",
            "use_magic_device",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "occultist_secret_broker" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "bluff", "knowledge_arcana", "knowledge_dungeoneering", "knowledge_engineering",
            "knowledge_geography", "knowledge_history", "knowledge_local", "knowledge_nature",
            "knowledge_nobility", "knowledge_planes", "knowledge_religion",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "oracle_river_soul" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "escape_artist", "knowledge_nature", "survival", "swim",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "oracle_spirit_guide" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "knowledge_arcana", "knowledge_dungeoneering", "knowledge_engineering", "knowledge_geography",
            "knowledge_history", "knowledge_local", "knowledge_nature", "knowledge_nobility",
            "knowledge_planes", "knowledge_religion",
        ),
            skillPointsPerLevelOverride = null,
            source = "advanced_class_guide",
        ),
        "oracle_tree_soul" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "acrobatics", "climb", "knowledge_nature", "survival",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "paladin_forest_preserver" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "climb", "craft", "handle_animal", "heal", "knowledge_nature", "knowledge_religion", "profession",
            "ride", "spellcraft", "survival",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "paladin_gray_paladin" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "bluff", "disguise", "intimidate",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "paladin_holy_guide" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "knowledge_geography", "survival",
        ),
            skillPointsPerLevelOverride = null,
            source = "advanced_class_guide",
        ),
        "paladin_hunting_paladin" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "craft", "handle_animal", "knowledge_nature", "knowledge_religion", "perception", "profession",
            "ride", "sense_motive", "stealth", "survival",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "paladin_tortured_crusader" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "craft", "heal", "knowledge_arcana", "knowledge_dungeoneering", "knowledge_nobility",
            "knowledge_planes", "knowledge_religion", "perception", "profession", "ride", "sense_motive",
            "spellcraft", "stealth", "survival", "use_magic_device",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "horror_adventures",
        ),
        "paladin_wilderness_warden" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "climb", "craft", "handle_animal", "knowledge_geography", "knowledge_nature", "knowledge_religion",
            "profession", "ride", "sense_motive", "survival", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "ranger_code_runner" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "climb", "craft", "intimidate", "knowledge_dungeoneering", "knowledge_geography",
            "knowledge_local", "knowledge_nature", "linguistics", "perception", "profession", "ride",
            "spellcraft", "stealth", "survival", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "ranger_dandy" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "bluff", "climb", "craft", "diplomacy", "heal", "intimidate", "knowledge_local",
            "knowledge_nobility", "perception", "profession", "ride", "sense_motive", "spellcraft", "stealth",
            "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "ranger_guildbreaker" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "bluff", "climb", "craft", "disguise", "intimidate", "knowledge_dungeoneering", "knowledge_local",
            "knowledge_nature", "perception", "profession", "ride", "spellcraft", "stealth", "survival",
            "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "ranger_raven_master" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "bluff", "craft", "disguise", "handle_animal", "knowledge_dungeoneering", "knowledge_geography",
            "knowledge_nature", "perception", "profession", "sleight_of_hand", "spellcraft", "stealth",
            "survival",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "adventurers_guide",
        ),
        "ranger_urban_ranger" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "climb", "craft", "disable_device", "heal", "intimidate", "knowledge_dungeoneering",
            "knowledge_geography", "knowledge_local", "perception", "profession", "ride", "spellcraft",
            "stealth", "survival", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "advanced_players_guide",
        ),
        "ranger_wilderness_explorer" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "climb", "craft", "diplomacy", "handle_animal", "heal", "knowledge_geography", "knowledge_local",
            "knowledge_nature", "perception", "profession", "ride", "spellcraft", "stealth", "survival",
            "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "rogue_consigliere" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "appraise", "bluff", "climb", "craft", "diplomacy", "disable_device", "disguise",
            "escape_artist", "intimidate", "knowledge_local", "knowledge_nobility", "linguistics",
            "perception", "perform", "profession", "sense_motive", "sleight_of_hand", "stealth", "swim",
            "use_magic_device",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "rogue_desert_raider" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "appraise", "bluff", "climb", "craft", "diplomacy", "disable_device", "disguise",
            "escape_artist", "intimidate", "knowledge_geography", "knowledge_local", "linguistics",
            "perception", "perform", "profession", "sense_motive", "sleight_of_hand", "stealth", "survival",
            "use_magic_device",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "rogue_phantom_thief" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "handle_animal", "heal", "knowledge_arcana", "knowledge_dungeoneering", "knowledge_engineering",
            "knowledge_geography", "knowledge_history", "knowledge_local", "knowledge_nature",
            "knowledge_nobility", "knowledge_planes", "knowledge_religion", "ride", "spellcraft", "survival",
        ),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "rogue_river_rat" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "appraise", "bluff", "climb", "craft", "diplomacy", "disable_device", "disguise",
            "escape_artist", "intimidate", "knowledge_local", "knowledge_nature", "linguistics", "perception",
            "perform", "profession", "sense_motive", "sleight_of_hand", "stealth", "swim", "use_magic_device",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "rogue_sly_saboteur" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "appraise", "bluff", "climb", "craft", "diplomacy", "disable_device", "disguise",
            "escape_artist", "intimidate", "knowledge_local", "linguistics", "perception", "perform",
            "profession", "sense_motive", "sleight_of_hand", "stealth", "survival", "swim", "use_magic_device",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "rogue_sylvan_trickster" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "appraise", "bluff", "climb", "craft", "diplomacy", "disable_device", "disguise",
            "escape_artist", "intimidate", "knowledge_local", "knowledge_nature", "linguistics", "perception",
            "perform", "profession", "sense_motive", "sleight_of_hand", "stealth", "swim", "use_magic_device",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "shaman_name_keeper" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "craft", "diplomacy", "fly", "handle_animal", "heal", "knowledge_engineering", "knowledge_history",
            "knowledge_religion", "linguistics", "profession", "ride", "spellcraft",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "adventurers_guide",
        ),
        "shaman_speaker_for_the_past" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "knowledge_history", "knowledge_local", "linguistics", "perception", "use_magic_device",
        ),
            skillPointsPerLevelOverride = null,
            source = "advanced_class_guide",
        ),
        "skald_bold_schemer" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "appraise", "bluff", "climb", "craft", "diplomacy", "disable_device",
            "escape_artist", "handle_animal", "intimidate", "knowledge_engineering", "knowledge_geography",
            "knowledge_history", "knowledge_local", "knowledge_nature", "knowledge_nobility",
            "knowledge_religion", "linguistics", "perception", "perform", "profession", "ride", "sense_motive",
            "sleight_of_hand", "spellcraft", "stealth", "swim", "use_magic_device",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "slayer_cutthroat" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "bluff", "climb", "craft", "diplomacy", "disguise", "heal", "intimidate",
            "knowledge_local", "knowledge_nobility", "linguistics", "perception", "profession", "ride",
            "sense_motive", "stealth", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "advanced_class_guide",
        ),
        "slayer_velvet_blade" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "bluff", "climb", "craft", "diplomacy", "disguise", "heal", "intimidate",
            "knowledge_geography", "knowledge_local", "knowledge_nobility", "perception", "profession", "ride",
            "sense_motive", "stealth", "survival", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "slayer_witch_killer" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "knowledge_arcana", "spellcraft",
        ),
            skillPointsPerLevelOverride = null,
            source = "horror_adventures",
        ),
        "swashbuckler_daring_infiltrator" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "bluff", "climb", "craft", "disguise", "escape_artist", "intimidate",
            "knowledge_local", "knowledge_nobility", "perception", "ride", "sense_motive", "sleight_of_hand",
            "stealth", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "advanced_class_guide",
        ),
        "swashbuckler_dashing_thief" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "bluff", "climb", "craft", "diplomacy", "disable_device", "escape_artist",
            "intimidate", "knowledge_local", "knowledge_nobility", "perception", "perform", "profession",
            "sense_motive", "sleight_of_hand", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "adventurers_guide",
        ),
        "swashbuckler_mysterious_avenger" to ArchetypeSkillRule(
            replacesClassSkillIds = null,
            grantedClassSkillIds = setOf(
            "disguise",
        ),
            skillPointsPerLevelOverride = null,
            source = "advanced_class_guide",
        ),
        "swashbuckler_veiled_blade" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "bluff", "climb", "craft", "diplomacy", "disguise", "escape_artist",
            "knowledge_local", "knowledge_nobility", "perception", "perform", "profession", "ride",
            "sense_motive", "sleight_of_hand", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_intrigue",
        ),
        "swashbuckler_wildstrider" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "bluff", "climb", "craft", "diplomacy", "escape_artist", "intimidate",
            "knowledge_local", "knowledge_nature", "perception", "perform", "profession", "ride", "stealth",
            "survival", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
        "warpriest_cult_leader" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "bluff", "climb", "craft", "diplomacy", "disguise", "escape_artist", "heal",
            "intimidate", "knowledge_local", "knowledge_religion", "perception", "profession", "sense_motive",
            "sleight_of_hand", "spellcraft", "stealth",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = 4,
            source = "advanced_class_guide",
        ),
        "warpriest_sacred_fist" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "acrobatics", "climb", "craft", "diplomacy", "escape_artist", "heal", "intimidate",
            "knowledge_history", "knowledge_religion", "perception", "profession", "ride", "sense_motive",
            "spellcraft", "stealth", "swim",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "advanced_class_guide",
        ),
        "witch_flood_walker" to ArchetypeSkillRule(
            replacesClassSkillIds = setOf(
            "craft", "intimidate", "knowledge_arcana", "knowledge_history", "knowledge_nature",
            "knowledge_planes", "profession", "spellcraft", "survival", "swim", "use_magic_device",
        ),
            grantedClassSkillIds = emptySet(),
            skillPointsPerLevelOverride = null,
            source = "ultimate_wilderness",
        ),
    )

    val coveredArchetypeIds: Set<String> get() = rules.keys

    fun apply(archetype: ArchetypeDef): ArchetypeDef {
        val rule = rules[archetype.id] ?: return archetype
        return archetype.copy(
            replacesClassSkillIds = rule.replacesClassSkillIds,
            grantedClassSkillIds = rule.grantedClassSkillIds,
            skillPointsPerLevelOverride = rule.skillPointsPerLevelOverride,
        )
    }
}

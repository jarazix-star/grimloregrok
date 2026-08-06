package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.BabProgression
import com.grimlore.app.model.CasterTradition
import com.grimlore.app.model.CasterType
import com.grimlore.app.model.ClassDef
import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType
import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.RaceDef
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SelectionGrant
import com.grimlore.app.model.Size
import com.grimlore.app.model.SkillDef
import com.grimlore.app.model.WeaponProficiency

object CoreSkills {
    val all: List<SkillDef> = listOf(
        SkillDef(
            "acrobatics", "Acrobatics", Ability.DEX, armorCheckPenalty = true,
            description = "Keep your balance on narrow or uneven surfaces, tumble past threatened squares, and reduce falling damage.",
        ),
        SkillDef(
            "appraise", "Appraise", Ability.INT,
            description = "Judge the approximate value of an item.",
        ),
        SkillDef(
            "bluff", "Bluff", Ability.CHA,
            description = "Convince others that what you are saying is the truth, feint in combat, or deliver a secret message.",
        ),
        SkillDef(
            "climb", "Climb", Ability.STR, armorCheckPenalty = true,
            description = "Scale slopes, walls, and other steep or vertical surfaces.",
        ),
        SkillDef(
            "craft", "Craft", Ability.INT,
            description = "Create an item of a chosen craft (blacksmithing, bowmaking, weaving, etc.) and earn money doing so.",
        ),
        SkillDef(
            "diplomacy", "Diplomacy", Ability.CHA,
            description = "Improve the attitude of a person toward you, gather information, or make a request others are inclined to refuse.",
        ),
        SkillDef(
            "disable_device", "Disable Device", Ability.DEX, trainedOnly = true, armorCheckPenalty = true,
            description = "Disarm traps and pick locks.",
        ),
        SkillDef(
            "disguise", "Disguise", Ability.CHA,
            description = "Change your appearance to avoid recognition or to pass as someone else.",
        ),
        SkillDef(
            "escape_artist", "Escape Artist", Ability.DEX, armorCheckPenalty = true,
            description = "Slip free of bonds, nets, and grapples, or squeeze through a tight space.",
        ),
        SkillDef(
            "fly", "Fly", Ability.DEX, armorCheckPenalty = true,
            description = "Maneuver while flying, including tight turns, hovering, and avoiding falls at difficult moments.",
        ),
        SkillDef(
            "handle_animal", "Handle Animal", Ability.CHA, trainedOnly = true,
            description = "Teach, train, and direct an animal, or push it to perform a trick it doesn't know.",
        ),
        SkillDef(
            "heal", "Heal", Ability.WIS,
            description = "Give first aid, treat wounds and poison, and provide long-term care to the injured or sick.",
        ),
        SkillDef(
            "intimidate", "Intimidate", Ability.CHA,
            description = "Change another's attitude through threats, or force a foe to become shaken or demoralized.",
        ),
        SkillDef(
            "knowledge_arcana", "Knowledge (Arcana)", Ability.INT, trainedOnly = true,
            description = "Recall lore about magic traditions, magic items, spells, and outsiders (excluding good/evil/law/chaos).",
        ),
        SkillDef(
            "knowledge_dungeoneering", "Knowledge (Dungeoneering)", Ability.INT, trainedOnly = true,
            description = "Recall lore about aberrations, oozes, caverns, and the hazards of the underground.",
        ),
        SkillDef(
            "knowledge_engineering", "Knowledge (Engineering)", Ability.INT, trainedOnly = true,
            description = "Recall lore about constructs, buildings, bridges, and other structures, including how to weaken them.",
        ),
        SkillDef(
            "knowledge_geography", "Knowledge (Geography)", Ability.INT, trainedOnly = true,
            description = "Recall lore about lands, terrain, climate, and the local peoples of a region.",
        ),
        SkillDef(
            "knowledge_history", "Knowledge (History)", Ability.INT, trainedOnly = true,
            description = "Recall lore about historical events, personalities, and ancient kingdoms.",
        ),
        SkillDef(
            "knowledge_local", "Knowledge (Local)", Ability.INT, trainedOnly = true,
            description = "Recall lore about legends, personalities, laws, customs, and traditions of a specific community.",
        ),
        SkillDef(
            "knowledge_nature", "Knowledge (Nature)", Ability.INT, trainedOnly = true,
            description = "Recall lore about animals, fey, giants, plants, seasons, weather, and vermin.",
        ),
        SkillDef(
            "knowledge_nobility", "Knowledge (Nobility)", Ability.INT, trainedOnly = true,
            description = "Recall lore about lineages, heraldry, and the etiquette and inner workings of noble courts.",
        ),
        SkillDef(
            "knowledge_planes", "Knowledge (Planes)", Ability.INT, trainedOnly = true,
            description = "Recall lore about the Outer Planes, the Inner Planes, the Astral and Ethereal Planes, and their native creatures.",
        ),
        SkillDef(
            "knowledge_religion", "Knowledge (Religion)", Ability.INT, trainedOnly = true,
            description = "Recall lore about deities, mythic history, undead, and the tenets of religious organizations.",
        ),
        SkillDef(
            "linguistics", "Linguistics", Ability.INT, trainedOnly = true,
            description = "Decipher unknown scripts, forge documents, and learn a new language each time you gain a rank.",
        ),
        SkillDef(
            "perception", "Perception", Ability.WIS,
            description = "Notice hidden objects, secret doors, and other creatures trying to stay unseen.",
        ),
        SkillDef(
            "perform", "Perform", Ability.CHA,
            description = "Entertain an audience with a chosen art (acting, dancing, singing, etc.), and earn money doing so.",
        ),
        SkillDef(
            "profession", "Profession", Ability.WIS, trainedOnly = true,
            description = "Practice a trade and earn a modest living; also useful for professional knowledge relevant to that trade.",
        ),
        SkillDef(
            "ride", "Ride", Ability.DEX, armorCheckPenalty = true,
            description = "Stay in the saddle and control a mount in combat or under duress.",
        ),
        SkillDef(
            "sense_motive", "Sense Motive", Ability.WIS,
            description = "Discern whether someone is being deceptive and read general body language and intentions.",
        ),
        SkillDef(
            "sleight_of_hand", "Sleight of Hand", Ability.DEX, trainedOnly = true, armorCheckPenalty = true,
            description = "Palm a small object, plant something on someone, or pick a pocket without being noticed.",
        ),
        SkillDef(
            "spellcraft", "Spellcraft", Ability.INT, trainedOnly = true,
            description = "Identify spells as they are cast, identify magic items, and learn spells from spellbooks or scrolls.",
        ),
        SkillDef(
            "stealth", "Stealth", Ability.DEX, armorCheckPenalty = true,
            description = "Avoid being seen or heard while moving, hiding, or sneaking past observers.",
        ),
        SkillDef(
            "survival", "Survival", Ability.WIS,
            description = "Track creatures, avoid natural hazards, get along in the wild, and predict the weather.",
        ),
        SkillDef(
            "swim", "Swim", Ability.STR, armorCheckPenalty = true,
            description = "Move through water and avoid drowning even in rough conditions.",
        ),
        SkillDef(
            "use_magic_device", "Use Magic Device", Ability.CHA, trainedOnly = true,
            description = "Use a magic item as though you met its activation requirements, even if you don't.",
        ),
    )

    /** The Core Rulebook's "Knowledge (all)" class-skill shorthand. */
    val knowledgeIds: Set<String> = all.asSequence()
        .map(SkillDef::id)
        .filter { it.startsWith("knowledge_") }
        .toSet()
}

object CoreRaces {
    val human = RaceDef(
        id = "human",
        name = "Human",
        size = Size.MEDIUM,
        baseSpeed = 30,
        floatingAbilityBonuses = 1,
        bonusSkillPointsPerLevel = 1,
        standardTraits = listOf("human_bonus_feat", "human_skilled"),
    )

    val dwarf = RaceDef(
        id = "dwarf",
        name = "Dwarf",
        size = Size.MEDIUM,
        baseSpeed = 20,
        abilityModifiers = mapOf(Ability.CON to 2, Ability.WIS to 2, Ability.CHA to -2),
        standardTraits = listOf(
            "dwarf_darkvision", "dwarf_defensive_training", "dwarf_greed", "dwarf_hatred",
            "dwarf_hardy", "dwarf_stability", "dwarf_stonecunning", "dwarf_weapon_familiarity",
        ),
        favoredClassId = "cleric",
    )

    val elf = RaceDef(
        id = "elf",
        name = "Elf",
        size = Size.MEDIUM,
        baseSpeed = 30,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.INT to 2, Ability.CON to -2),
        standardTraits = listOf(
            "elf_low_light_vision", "elf_elven_immunities", "elf_elven_magic",
            "elf_keen_senses", "elf_weapon_familiarity",
        ),
        favoredClassId = "wizard",
    )

    val gnome = RaceDef(
        id = "gnome",
        name = "Gnome",
        size = Size.SMALL,
        baseSpeed = 20,
        abilityModifiers = mapOf(Ability.CON to 2, Ability.CHA to 2, Ability.STR to -2),
        standardTraits = listOf(
            "gnome_low_light_vision", "gnome_defensive_training", "gnome_gnome_magic",
            "gnome_hatred", "gnome_illusion_resistance", "gnome_keen_senses",
            "gnome_obsessive", "gnome_weapon_familiarity",
        ),
        favoredClassId = "bard",
    )

    val halfElf = RaceDef(
        id = "half_elf",
        name = "Half-Elf",
        size = Size.MEDIUM,
        baseSpeed = 30,
        floatingAbilityBonuses = 1,
        standardTraits = listOf(
            "half_elf_low_light_vision", "half_elf_adaptability", "half_elf_elf_blood",
            "half_elf_elven_immunities", "half_elf_keen_senses", "half_elf_multitalented",
        ),
    )

    val halfOrc = RaceDef(
        id = "half_orc",
        name = "Half-Orc",
        size = Size.MEDIUM,
        baseSpeed = 30,
        floatingAbilityBonuses = 1,
        standardTraits = listOf(
            "half_orc_darkvision", "half_orc_intimidating", "half_orc_orc_blood",
            "half_orc_orc_ferocity", "half_orc_weapon_familiarity",
        ),
    )

    val halfling = RaceDef(
        id = "halfling",
        name = "Halfling",
        size = Size.SMALL,
        baseSpeed = 20,
        abilityModifiers = mapOf(Ability.DEX to 2, Ability.CHA to 2, Ability.STR to -2),
        standardTraits = listOf(
            "halfling_fearless", "halfling_halfling_luck", "halfling_keen_senses",
            "halfling_sure_footed", "halfling_weapon_familiarity",
        ),
        favoredClassId = "rogue",
    )

    val all: List<RaceDef> = listOf(human, dwarf, elf, gnome, halfElf, halfOrc, halfling)
}

private fun rangerFavoredEnemyGrants(sourceFeatureId: String): List<SelectionGrant> = listOf(
    SelectionGrant(
        RANGER_FAVORED_ENEMY_SELECTION_KEY,
        setOf(RANGER_FAVORED_ENEMY_SELECTION_KEY),
        "New Favored Enemy",
        sourceFeatureId = sourceFeatureId,
    ),
    SelectionGrant(
        RANGER_FAVORED_ENEMY_INCREASE_SELECTION_KEY,
        setOf(RANGER_FAVORED_ENEMY_SELECTION_KEY),
        "Favored Enemy +2 Increase",
        sourceFeatureId = sourceFeatureId,
    ),
)

private fun rangerFavoredTerrainGrants(
    sourceFeatureId: String,
    grantIncrease: Boolean,
): List<SelectionGrant> = buildList {
    add(
        SelectionGrant(
            RANGER_FAVORED_TERRAIN_SELECTION_KEY,
            setOf(RANGER_FAVORED_TERRAIN_SELECTION_KEY),
            "Favored Terrain",
            sourceFeatureId = sourceFeatureId,
        ),
    )
    if (grantIncrease) add(
        SelectionGrant(
            RANGER_FAVORED_TERRAIN_INCREASE_SELECTION_KEY,
            setOf(RANGER_FAVORED_TERRAIN_SELECTION_KEY),
            "Favored Terrain +2 Increase",
            sourceFeatureId = sourceFeatureId,
        ),
    )
}

private fun rangerCombatStyleFeatGrant(sourceFeatureId: String): SelectionGrant =
    SelectionGrant(
        RangerCombatStyles.FEAT_SELECTION,
        setOf(RangerCombatStyles.FEAT_POOL),
        "Combat Style Feat",
        sourceFeatureId = sourceFeatureId,
    )

object CoreClasses {
    val fighter = ClassDef(
        id = "fighter",
        name = "Fighter",
        hitDie = 10,
        babProgression = BabProgression.FULL,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        skillPointsPerLevel = 2,
        classSkills = setOf(
            "climb", "craft", "handle_animal", "intimidate",
            "knowledge_dungeoneering", "knowledge_engineering", "profession", "ride", "survival", "swim",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.HEAVY, ArmorProficiency.SHIELD),
        towerShieldProficient = true,
        classFeaturesByLevel = mapOf(
            1 to listOf("fighter_bonus_feat"),
            2 to listOf("fighter_bonus_feat", "fighter_bravery_1"),
            3 to listOf("fighter_armor_training_1"),
            4 to listOf("fighter_bonus_feat"),
            5 to listOf("fighter_weapon_training_1"),
            6 to listOf("fighter_bonus_feat", "fighter_bravery_2"),
            7 to listOf("fighter_armor_training_2"),
            8 to listOf("fighter_bonus_feat"),
            9 to listOf("fighter_weapon_training_2"),
            10 to listOf("fighter_bonus_feat", "fighter_bravery_3"),
            11 to listOf("fighter_armor_training_3"),
            12 to listOf("fighter_bonus_feat"),
            13 to listOf("fighter_weapon_training_3"),
            14 to listOf("fighter_bonus_feat", "fighter_bravery_4"),
            15 to listOf("fighter_armor_training_4"),
            16 to listOf("fighter_bonus_feat"),
            17 to listOf("fighter_weapon_training_4"),
            18 to listOf("fighter_bonus_feat", "fighter_bravery_5"),
            19 to listOf("fighter_armor_mastery"),
            20 to listOf("fighter_bonus_feat", "fighter_weapon_mastery"),
        ),
        selectionGrantsByLevel = mapOf(
            5 to listOf(SelectionGrant(FIGHTER_WEAPON_TRAINING_SELECTION_KEY, setOf(FIGHTER_WEAPON_TRAINING_SELECTION_KEY), "Weapon Training Group", sourceFeatureId = "fighter_weapon_training_1")),
            9 to listOf(SelectionGrant(FIGHTER_WEAPON_TRAINING_SELECTION_KEY, setOf(FIGHTER_WEAPON_TRAINING_SELECTION_KEY), "New Weapon Training Group", sourceFeatureId = "fighter_weapon_training_2")),
            13 to listOf(SelectionGrant(FIGHTER_WEAPON_TRAINING_SELECTION_KEY, setOf(FIGHTER_WEAPON_TRAINING_SELECTION_KEY), "New Weapon Training Group", sourceFeatureId = "fighter_weapon_training_3")),
            17 to listOf(SelectionGrant(FIGHTER_WEAPON_TRAINING_SELECTION_KEY, setOf(FIGHTER_WEAPON_TRAINING_SELECTION_KEY), "New Weapon Training Group", sourceFeatureId = "fighter_weapon_training_4")),
            20 to listOf(
                SelectionGrant(
                    "fighter_weapon_mastery_weapon",
                    setOf(CORE_WEAPON_SELECTION_POOL),
                    "Weapon Mastery Weapon",
                    sourceFeatureId = "fighter_weapon_mastery",
                ),
            ),
        ),
    )

    val barbarian = ClassDef(
        id = "barbarian",
        name = "Barbarian",
        hitDie = 12,
        babProgression = BabProgression.FULL,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "acrobatics", "climb", "craft", "handle_animal", "intimidate",
            "knowledge_nature", "perception", "ride", "survival", "swim",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.SHIELD),
        classFeaturesByLevel = mapOf(
            1 to listOf("barbarian_fast_movement", "barbarian_rage"),
            2 to listOf("barbarian_rage_power", "barbarian_uncanny_dodge"),
            3 to listOf("barbarian_trap_sense_1"),
            4 to listOf("barbarian_rage_power"),
            5 to listOf("barbarian_improved_uncanny_dodge"),
            6 to listOf("barbarian_rage_power", "barbarian_trap_sense_2"),
            7 to listOf("barbarian_damage_reduction_1"),
            8 to listOf("barbarian_rage_power"),
            9 to listOf("barbarian_trap_sense_3"),
            10 to listOf("barbarian_damage_reduction_2", "barbarian_rage_power"),
            11 to listOf("barbarian_greater_rage"),
            12 to listOf("barbarian_rage_power", "barbarian_trap_sense_4"),
            13 to listOf("barbarian_damage_reduction_3"),
            14 to listOf("barbarian_indomitable_will", "barbarian_rage_power"),
            15 to listOf("barbarian_trap_sense_5"),
            16 to listOf("barbarian_damage_reduction_4", "barbarian_rage_power"),
            17 to listOf("barbarian_tireless_rage"),
            18 to listOf("barbarian_rage_power", "barbarian_trap_sense_6"),
            19 to listOf("barbarian_damage_reduction_5"),
            20 to listOf("barbarian_mighty_rage", "barbarian_rage_power"),
        ),
        selectionGrantsByLevel = (2..20 step 2).associateWith {
            listOf(
                SelectionGrant(
                    CORE_RAGE_POWER_SELECTION_KEY,
                    setOf(CORE_RAGE_POWER_POOL),
                    "Rage Power",
                    sourceFeatureId = "barbarian_rage_power",
                ),
            )
        },
    )

    private val nineLevelCasterSpellsPerDay: Map<Int, Map<Int, Int>> = mapOf(
        1 to mapOf(0 to 3, 1 to 1),
        2 to mapOf(0 to 4, 1 to 2),
        3 to mapOf(0 to 4, 1 to 2, 2 to 1),
        4 to mapOf(0 to 4, 1 to 3, 2 to 2),
        5 to mapOf(0 to 4, 1 to 3, 2 to 2, 3 to 1),
        6 to mapOf(0 to 4, 1 to 3, 2 to 3, 3 to 2),
        7 to mapOf(0 to 4, 1 to 4, 2 to 3, 3 to 2, 4 to 1),
        8 to mapOf(0 to 4, 1 to 4, 2 to 3, 3 to 3, 4 to 2),
        9 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 3, 4 to 2, 5 to 1),
        10 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 3, 4 to 3, 5 to 2),
        11 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 3, 5 to 2, 6 to 1),
        12 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 3, 5 to 3, 6 to 2),
        13 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 3, 6 to 2, 7 to 1),
        14 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 3, 6 to 3, 7 to 2),
        15 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 2, 8 to 1),
        16 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 3, 8 to 2),
        17 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 4, 7 to 3, 8 to 2, 9 to 1),
        18 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 4, 7 to 3, 8 to 3, 9 to 2),
        19 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 4, 7 to 4, 8 to 3, 9 to 3),
        20 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 4, 7 to 4, 8 to 4, 9 to 4),
    )

    private val fourLevelCasterSpellsPerDay: Map<Int, Map<Int, Int>> = mapOf(
        4 to mapOf(1 to 0),
        5 to mapOf(1 to 1),
        6 to mapOf(1 to 1),
        7 to mapOf(1 to 1, 2 to 0),
        8 to mapOf(1 to 1, 2 to 1),
        9 to mapOf(1 to 2, 2 to 1),
        10 to mapOf(1 to 2, 2 to 1, 3 to 0),
        11 to mapOf(1 to 2, 2 to 1, 3 to 1),
        12 to mapOf(1 to 2, 2 to 2, 3 to 1),
        13 to mapOf(1 to 3, 2 to 2, 3 to 1, 4 to 0),
        14 to mapOf(1 to 3, 2 to 2, 3 to 1, 4 to 1),
        15 to mapOf(1 to 3, 2 to 2, 3 to 2, 4 to 1),
        16 to mapOf(1 to 3, 2 to 3, 3 to 2, 4 to 1),
        17 to mapOf(1 to 4, 2 to 3, 3 to 2, 4 to 1),
        18 to mapOf(1 to 4, 2 to 3, 3 to 2, 4 to 2),
        19 to mapOf(1 to 4, 2 to 3, 3 to 3, 4 to 2),
        20 to mapOf(1 to 4, 2 to 4, 3 to 3, 4 to 3),
    )

    private val sorcererSpellsPerDay: Map<Int, Map<Int, Int>> = mapOf(
        1 to mapOf(0 to 5, 1 to 3),
        2 to mapOf(0 to 6, 1 to 4),
        3 to mapOf(0 to 6, 1 to 5),
        4 to mapOf(0 to 6, 1 to 6, 2 to 3),
        5 to mapOf(0 to 6, 1 to 6, 2 to 4),
        6 to mapOf(0 to 6, 1 to 6, 2 to 5, 3 to 3),
        7 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 4),
        8 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 5, 4 to 3),
        9 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 4),
        10 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 5, 5 to 3),
        11 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 4),
        12 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 5, 6 to 3),
        13 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 4),
        14 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 5, 7 to 3),
        15 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 6, 7 to 4),
        16 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 6, 7 to 5, 8 to 3),
        17 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 6, 7 to 6, 8 to 4),
        18 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 6, 7 to 6, 8 to 5, 9 to 3),
        19 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 6, 7 to 6, 8 to 6, 9 to 4),
        20 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 6, 7 to 6, 8 to 6, 9 to 6),
    )

    private val sorcererSpellsKnown: Map<Int, Map<Int, Int>> = mapOf(
        1 to mapOf(0 to 4, 1 to 2),
        2 to mapOf(0 to 5, 1 to 2),
        3 to mapOf(0 to 5, 1 to 3),
        4 to mapOf(0 to 6, 1 to 3, 2 to 1),
        5 to mapOf(0 to 6, 1 to 4, 2 to 2),
        6 to mapOf(0 to 7, 1 to 4, 2 to 2, 3 to 1),
        7 to mapOf(0 to 7, 1 to 5, 2 to 3, 3 to 2),
        8 to mapOf(0 to 8, 1 to 5, 2 to 3, 3 to 2, 4 to 1),
        9 to mapOf(0 to 8, 1 to 5, 2 to 4, 3 to 3, 4 to 2),
        10 to mapOf(0 to 9, 1 to 5, 2 to 4, 3 to 3, 4 to 2, 5 to 1),
        11 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 3, 5 to 2),
        12 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 3, 5 to 2, 6 to 1),
        13 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 3, 6 to 2),
        14 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 3, 6 to 2, 7 to 1),
        15 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 2),
        16 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 2, 8 to 1),
        17 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 3, 8 to 2),
        18 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 3, 8 to 2, 9 to 1),
        19 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 3, 8 to 3, 9 to 2),
        20 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 3, 8 to 3, 9 to 3),
    )

    private val bardSpellsPerDay: Map<Int, Map<Int, Int>> = mapOf(
        1 to mapOf(1 to 1),
        2 to mapOf(1 to 2),
        3 to mapOf(1 to 3),
        4 to mapOf(1 to 3, 2 to 1),
        5 to mapOf(1 to 4, 2 to 2),
        6 to mapOf(1 to 4, 2 to 3),
        7 to mapOf(1 to 4, 2 to 3, 3 to 1),
        8 to mapOf(1 to 4, 2 to 4, 3 to 2),
        9 to mapOf(1 to 5, 2 to 4, 3 to 3),
        10 to mapOf(1 to 5, 2 to 4, 3 to 3, 4 to 1),
        11 to mapOf(1 to 5, 2 to 4, 3 to 4, 4 to 2),
        12 to mapOf(1 to 5, 2 to 5, 3 to 4, 4 to 3),
        13 to mapOf(1 to 5, 2 to 5, 3 to 4, 4 to 3, 5 to 1),
        14 to mapOf(1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 2),
        15 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 3),
        16 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 3, 6 to 1),
        17 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 4, 6 to 2),
        18 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 4, 6 to 3),
        19 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 5, 6 to 4),
        20 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 5, 6 to 5),
    )

    private val bardSpellsKnown: Map<Int, Map<Int, Int>> = mapOf(
        1 to mapOf(0 to 4, 1 to 2),
        2 to mapOf(0 to 5, 1 to 3),
        3 to mapOf(0 to 6, 1 to 4),
        4 to mapOf(0 to 6, 1 to 4, 2 to 2),
        5 to mapOf(0 to 6, 1 to 4, 2 to 3),
        6 to mapOf(0 to 6, 1 to 4, 2 to 4),
        7 to mapOf(0 to 6, 1 to 5, 2 to 4, 3 to 2),
        8 to mapOf(0 to 6, 1 to 5, 2 to 4, 3 to 3),
        9 to mapOf(0 to 6, 1 to 5, 2 to 4, 3 to 4),
        10 to mapOf(0 to 6, 1 to 5, 2 to 5, 3 to 4, 4 to 2),
        11 to mapOf(0 to 6, 1 to 6, 2 to 5, 3 to 4, 4 to 3),
        12 to mapOf(0 to 6, 1 to 6, 2 to 5, 3 to 4, 4 to 4),
        13 to mapOf(0 to 6, 1 to 6, 2 to 5, 3 to 5, 4 to 4, 5 to 2),
        14 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 5, 4 to 4, 5 to 3),
        15 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 5, 4 to 4, 5 to 4),
        16 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 5, 4 to 5, 5 to 4, 6 to 2),
        17 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 5, 5 to 4, 6 to 3),
        18 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 5, 5 to 4, 6 to 4),
        19 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 5, 5 to 5, 6 to 4),
        20 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 5, 6 to 5),
    )

    val bard = ClassDef(
        id = "bard",
        name = "Bard",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.GOOD,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 6,
        classSkills = setOf(
            "acrobatics", "appraise", "bluff", "climb", "craft", "diplomacy", "disguise",
            "escape_artist", "intimidate", "knowledge_arcana", "knowledge_dungeoneering",
            "knowledge_engineering", "knowledge_geography", "knowledge_history", "knowledge_local",
            "knowledge_nature", "knowledge_nobility", "knowledge_planes", "knowledge_religion",
            "linguistics", "perception", "perform", "profession", "sense_motive",
            "sleight_of_hand", "spellcraft", "stealth", "use_magic_device",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        specificWeaponProficiencyIds = setOf("longsword", "rapier", "sap", "shortsword", "shortbow", "whip"),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT, ArmorProficiency.SHIELD),
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.CHA,
        casterTradition = CasterTradition.ARCANE,
        spellsPerDayTable = bardSpellsPerDay,
        spellsKnownTable = bardSpellsKnown,
        classFeaturesByLevel = mapOf(
            1 to listOf(
                "bard_bardic_knowledge", "bard_bardic_performance", "bard_countersong",
                "bard_distraction", "bard_fascinate", "bard_inspire_courage", "bard_cantrips",
            ),
            2 to listOf("bard_versatile_performance", "bard_well_versed"),
            3 to listOf("bard_inspire_competence"),
            5 to listOf("bard_lore_master"),
            6 to listOf("bard_suggestion", "bard_versatile_performance"),
            8 to listOf("bard_dirge_of_doom"),
            9 to listOf("bard_inspire_greatness"),
            10 to listOf("bard_jack_of_all_trades", "bard_versatile_performance"),
            12 to listOf("bard_soothing_performance"),
            14 to listOf("bard_frightening_tune", "bard_versatile_performance"),
            15 to listOf("bard_inspire_heroics"),
            18 to listOf("bard_mass_suggestion", "bard_versatile_performance"),
            20 to listOf("bard_deadly_performance"),
        ),
        // Active performance is a preferred/live combat choice (Inquisitor judgment pattern).
        // Versatile Performance picks at 2nd and every 4 levels thereafter (2/6/10/14/18).
        selectionGrantsByLevel = mapOf(
            1 to listOf(
                SelectionGrant(
                    BardPerformances.PERFORMANCE_SELECTION,
                    setOf(BardPerformances.PERFORMANCE_POOL),
                    "Active Performance",
                    sourceFeatureId = "bard_bardic_performance",
                ),
            ),
            2 to listOf(
                SelectionGrant(
                    BardPerformances.VERSATILE_SELECTION,
                    setOf(BardPerformances.VERSATILE_POOL),
                    "Versatile Performance",
                    sourceFeatureId = "bard_versatile_performance",
                ),
            ),
            6 to listOf(
                SelectionGrant(
                    BardPerformances.VERSATILE_SELECTION,
                    setOf(BardPerformances.VERSATILE_POOL),
                    "Versatile Performance",
                    sourceFeatureId = "bard_versatile_performance",
                ),
            ),
            10 to listOf(
                SelectionGrant(
                    BardPerformances.VERSATILE_SELECTION,
                    setOf(BardPerformances.VERSATILE_POOL),
                    "Versatile Performance",
                    sourceFeatureId = "bard_versatile_performance",
                ),
            ),
            14 to listOf(
                SelectionGrant(
                    BardPerformances.VERSATILE_SELECTION,
                    setOf(BardPerformances.VERSATILE_POOL),
                    "Versatile Performance",
                    sourceFeatureId = "bard_versatile_performance",
                ),
            ),
            18 to listOf(
                SelectionGrant(
                    BardPerformances.VERSATILE_SELECTION,
                    setOf(BardPerformances.VERSATILE_POOL),
                    "Versatile Performance",
                    sourceFeatureId = "bard_versatile_performance",
                ),
            ),
        ),
    )

    val ranger = ClassDef(
        id = "ranger",
        name = "Ranger",
        hitDie = 10,
        babProgression = BabProgression.FULL,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.GOOD,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        skillPointsPerLevel = 6,
        classSkills = setOf(
            "climb", "craft", "handle_animal", "heal", "intimidate", "knowledge_dungeoneering",
            "knowledge_geography", "knowledge_nature", "perception", "profession", "ride",
            "spellcraft", "stealth", "survival", "swim",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.SHIELD),
        casterType = CasterType.PREPARED,
        spellcastingAbility = Ability.WIS,
        casterTradition = CasterTradition.DIVINE,
        spellsPerDayTable = fourLevelCasterSpellsPerDay,
        classFeaturesByLevel = mapOf(
            1 to listOf("ranger_favored_enemy_1", "ranger_track", "ranger_wild_empathy"),
            2 to listOf("ranger_combat_style_feat"),
            3 to listOf("ranger_endurance", "ranger_favored_terrain_1"),
            4 to listOf("ranger_hunters_bond"),
            5 to listOf("ranger_favored_enemy_2"),
            6 to listOf("ranger_combat_style_feat"),
            7 to listOf("ranger_woodland_stride"),
            8 to listOf("ranger_swift_tracker", "ranger_favored_terrain_2"),
            9 to listOf("ranger_evasion"),
            10 to listOf("ranger_favored_enemy_3", "ranger_combat_style_feat"),
            11 to listOf("ranger_quarry"),
            12 to listOf("ranger_camouflage"),
            13 to listOf("ranger_favored_terrain_3"),
            14 to listOf("ranger_combat_style_feat"),
            15 to listOf("ranger_favored_enemy_4"),
            16 to listOf("ranger_improved_evasion"),
            17 to listOf("ranger_hide_in_plain_sight"),
            18 to listOf("ranger_favored_terrain_4", "ranger_combat_style_feat"),
            19 to listOf("ranger_improved_quarry"),
            20 to listOf("ranger_favored_enemy_5", "ranger_master_hunter"),
        ),
        selectionGrantsByLevel = mapOf(
            1 to listOf(
                SelectionGrant(
                    RANGER_FAVORED_ENEMY_SELECTION_KEY,
                    setOf(RANGER_FAVORED_ENEMY_SELECTION_KEY),
                    "Favored Enemy",
                    sourceFeatureId = "ranger_favored_enemy_1",
                ),
            ),
            2 to listOf(
                SelectionGrant(
                    RangerCombatStyles.STYLE_SELECTION,
                    setOf(RangerCombatStyles.STYLE_POOL),
                    "Combat Style",
                    sourceFeatureId = "ranger_combat_style_feat",
                ),
                rangerCombatStyleFeatGrant("ranger_combat_style_feat"),
            ),
            3 to rangerFavoredTerrainGrants("ranger_favored_terrain_1", grantIncrease = false),
            4 to listOf(
                SelectionGrant(
                    CoreCompanionChoices.RANGER_HUNTERS_BOND_POOL,
                    setOf(CoreCompanionChoices.RANGER_HUNTERS_BOND_POOL),
                    "Hunter's Bond",
                    sourceFeatureId = "ranger_hunters_bond",
                ),
            ),
            5 to rangerFavoredEnemyGrants("ranger_favored_enemy_2"),
            6 to listOf(rangerCombatStyleFeatGrant("ranger_combat_style_feat")),
            8 to rangerFavoredTerrainGrants("ranger_favored_terrain_2", grantIncrease = true),
            10 to rangerFavoredEnemyGrants("ranger_favored_enemy_3") +
                listOf(rangerCombatStyleFeatGrant("ranger_combat_style_feat")),
            13 to rangerFavoredTerrainGrants("ranger_favored_terrain_3", grantIncrease = true),
            14 to listOf(rangerCombatStyleFeatGrant("ranger_combat_style_feat")),
            15 to rangerFavoredEnemyGrants("ranger_favored_enemy_4"),
            18 to rangerFavoredTerrainGrants("ranger_favored_terrain_4", grantIncrease = true) +
                listOf(rangerCombatStyleFeatGrant("ranger_combat_style_feat")),
            20 to rangerFavoredEnemyGrants("ranger_favored_enemy_5"),
        ),
    )

    val druid = ClassDef(
        id = "druid",
        name = "Druid",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "climb", "craft", "fly", "handle_animal", "heal", "knowledge_geography",
            "knowledge_nature", "perception", "profession", "ride", "spellcraft", "survival", "swim",
        ),
        // Real book text also restricts druid armor to non-metal materials and shields to wood
        // (loses spellcasting/supernatural abilities while wearing prohibited armor); unmodeled,
        // same as elsewhere - LIGHT/MEDIUM/SHIELD here covers the general proficiency category.
        specificWeaponProficiencyIds = setOf(
            "club", "dagger", "dart", "quarterstaff", "scimitar", "scythe", "sickle", "shortspear", "sling", "spear",
        ),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.SHIELD),
        casterType = CasterType.PREPARED,
        spellcastingAbility = Ability.WIS,
        casterTradition = CasterTradition.DIVINE,
        spellsPerDayTable = nineLevelCasterSpellsPerDay,
        classFeaturesByLevel = mapOf(
            1 to listOf("druid_nature_bond", "druid_nature_sense", "druid_orisons", "druid_wild_empathy"),
            2 to listOf("druid_woodland_stride"),
            3 to listOf("druid_trackless_step"),
            4 to listOf("druid_resist_natures_lure", "druid_wild_shape"),
            6 to listOf("druid_wild_shape"),
            8 to listOf("druid_wild_shape"),
            9 to listOf("druid_venom_immunity"),
            10 to listOf("druid_wild_shape"),
            12 to listOf("druid_wild_shape"),
            13 to listOf("druid_a_thousand_faces"),
            14 to listOf("druid_wild_shape"),
            15 to listOf("druid_timeless_body"),
            16 to listOf("druid_wild_shape"),
            18 to listOf("druid_wild_shape"),
            20 to listOf("druid_wild_shape"),
        ),
        selectionGrantsByLevel = mapOf(
            1 to listOf(
                SelectionGrant(
                    CoreCompanionChoices.DRUID_NATURE_BOND_POOL,
                    setOf(CoreCompanionChoices.DRUID_NATURE_BOND_POOL),
                    "Nature Bond",
                    sourceFeatureId = "druid_nature_bond",
                ),
                SelectionGrant(
                    CoreCompanionChoices.DRUID_DOMAIN_SELECTION,
                    setOf(CoreDomains.POOL),
                    "Druid Domain",
                    sourceFeatureId = "druid_nature_bond",
                    requiresSelectedOptionId = CoreCompanionChoices.DRUID_DOMAIN,
                    allowedOptionIds = CoreCompanionChoices.DRUID_DOMAIN_OPTION_IDS,
                ),
            ),
        ),
    )

    val monk = ClassDef(
        id = "monk",
        name = "Monk",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.GOOD,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "acrobatics", "climb", "craft", "escape_artist", "intimidate", "knowledge_history",
            "knowledge_religion", "perception", "perform", "profession", "ride", "sense_motive",
            "stealth", "swim",
        ),
        specificWeaponProficiencyIds = setOf(
            "club", "crossbow_light", "crossbow_heavy", "dagger", "handaxe", "javelin", "kama",
            "nunchaku", "quarterstaff", "sai", "shortspear", "shortsword", "shuriken", "siangham",
            "sling", "spear",
        ),
        classFeaturesByLevel = mapOf(
            1 to listOf("monk_bonus_feat", "monk_flurry_of_blows", "monk_stunning_fist", "monk_unarmed_strike"),
            2 to listOf("monk_bonus_feat", "monk_evasion"),
            3 to listOf("monk_fast_movement", "monk_maneuver_training", "monk_still_mind"),
            4 to listOf("monk_ki_pool", "monk_slow_fall"),
            5 to listOf("monk_high_jump", "monk_purity_of_body"),
            6 to listOf("monk_bonus_feat"),
            7 to listOf("monk_wholeness_of_body"),
            9 to listOf("monk_improved_evasion"),
            10 to listOf("monk_bonus_feat"),
            11 to listOf("monk_diamond_body"),
            12 to listOf("monk_abundant_step"),
            13 to listOf("monk_diamond_soul"),
            14 to listOf("monk_bonus_feat"),
            15 to listOf("monk_quivering_palm"),
            17 to listOf("monk_timeless_body", "monk_tongue_of_sun_and_moon"),
            18 to listOf("monk_bonus_feat"),
            19 to listOf("monk_empty_body"),
            20 to listOf("monk_perfect_self"),
        ),
    )

    val paladin = ClassDef(
        id = "paladin",
        name = "Paladin",
        hitDie = 10,
        babProgression = BabProgression.FULL,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 2,
        classSkills = setOf(
            "craft", "diplomacy", "handle_animal", "heal", "knowledge_nobility",
            "knowledge_religion", "profession", "ride", "sense_motive", "spellcraft",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.HEAVY, ArmorProficiency.SHIELD),
        casterType = CasterType.PREPARED,
        spellcastingAbility = Ability.CHA,
        casterTradition = CasterTradition.DIVINE,
        spellsPerDayTable = fourLevelCasterSpellsPerDay,
        classFeaturesByLevel = mapOf(
            1 to listOf("paladin_aura_of_good", "paladin_detect_evil", "paladin_smite_evil"),
            2 to listOf("paladin_divine_grace", "paladin_lay_on_hands"),
            3 to listOf("paladin_aura_of_courage", "paladin_divine_health", "paladin_mercy"),
            4 to listOf("paladin_channel_positive_energy"),
            5 to listOf("paladin_divine_bond"),
            6 to listOf("paladin_mercy"),
            8 to listOf("paladin_aura_of_resolve"),
            9 to listOf("paladin_mercy"),
            11 to listOf("paladin_aura_of_justice"),
            12 to listOf("paladin_mercy"),
            14 to listOf("paladin_aura_of_faith"),
            15 to listOf("paladin_mercy"),
            17 to listOf("paladin_aura_of_righteousness"),
            18 to listOf("paladin_mercy"),
            20 to listOf("paladin_holy_champion"),
        ),
        selectionGrantsByLevel = mapOf(
            3 to listOf(SelectionGrant(PaladinMercies.MERCY_POOL, setOf(PaladinMercies.MERCY_POOL), "Mercy", sourceFeatureId = "paladin_mercy")),
            6 to listOf(SelectionGrant(PaladinMercies.MERCY_POOL, setOf(PaladinMercies.MERCY_POOL), "Mercy", sourceFeatureId = "paladin_mercy")),
            9 to listOf(SelectionGrant(PaladinMercies.MERCY_POOL, setOf(PaladinMercies.MERCY_POOL), "Mercy", sourceFeatureId = "paladin_mercy")),
            12 to listOf(SelectionGrant(PaladinMercies.MERCY_POOL, setOf(PaladinMercies.MERCY_POOL), "Mercy", sourceFeatureId = "paladin_mercy")),
            15 to listOf(SelectionGrant(PaladinMercies.MERCY_POOL, setOf(PaladinMercies.MERCY_POOL), "Mercy", sourceFeatureId = "paladin_mercy")),
            18 to listOf(SelectionGrant(PaladinMercies.MERCY_POOL, setOf(PaladinMercies.MERCY_POOL), "Mercy", sourceFeatureId = "paladin_mercy")),
            5 to listOf(SelectionGrant(CoreCompanionChoices.PALADIN_DIVINE_BOND_POOL, setOf(CoreCompanionChoices.PALADIN_DIVINE_BOND_POOL), "Divine Bond", sourceFeatureId = "paladin_divine_bond")),
        ),
    )

    val sorcerer = ClassDef(
        id = "sorcerer",
        name = "Sorcerer",
        hitDie = 6,
        babProgression = BabProgression.HALF,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 2,
        classSkills = setOf(
            "appraise", "bluff", "craft", "fly", "intimidate",
            "knowledge_arcana", "profession", "spellcraft", "use_magic_device",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.CHA,
        casterTradition = CasterTradition.ARCANE,
        spellsPerDayTable = sorcererSpellsPerDay,
        spellsKnownTable = sorcererSpellsKnown,
        classFeaturesByLevel = mapOf(
            1 to listOf("sorcerer_bloodline", "sorcerer_bloodline_power", "sorcerer_cantrips", "sorcerer_eschew_materials"),
            3 to listOf("sorcerer_bloodline_power", "sorcerer_bloodline_spell"),
            5 to listOf("sorcerer_bloodline_spell"),
            7 to listOf("sorcerer_bloodline_feat", "sorcerer_bloodline_spell"),
            9 to listOf("sorcerer_bloodline_power", "sorcerer_bloodline_spell"),
            11 to listOf("sorcerer_bloodline_spell"),
            13 to listOf("sorcerer_bloodline_feat", "sorcerer_bloodline_spell"),
            15 to listOf("sorcerer_bloodline_power", "sorcerer_bloodline_spell"),
            17 to listOf("sorcerer_bloodline_spell"),
            19 to listOf("sorcerer_bloodline_feat", "sorcerer_bloodline_spell"),
            20 to listOf("sorcerer_bloodline_power"),
        ),
        // Bloodline is permanent once chosen (RAW). Dragon/element type grants are always
        // offered at 1st so the UI can surface them; only relevant when Draconic/Elemental is
        // selected (same pattern as BloodragerClass dragon/elemental type grants).
        selectionGrantsByLevel = mapOf(
            1 to listOf(
                SelectionGrant(
                    SorcererBloodlines.BLOODLINE_SELECTION,
                    setOf(SorcererBloodlines.BLOODLINE_POOL),
                    "Bloodline",
                    sourceFeatureId = "sorcerer_bloodline",
                ),
                SelectionGrant(
                    SorcererBloodlines.DRAGON_TYPE_SELECTION,
                    setOf(SorcererBloodlines.DRAGON_TYPE_POOL),
                    "Dragon Type (Draconic)",
                    sourceFeatureId = "sorcerer_bloodline",
                ),
                SelectionGrant(
                    SorcererBloodlines.ELEMENT_SELECTION,
                    setOf(SorcererBloodlines.ELEMENT_POOL),
                    "Element (Elemental)",
                    sourceFeatureId = "sorcerer_bloodline",
                ),
                SelectionGrant(
                    SorcererBloodlines.ARCANE_BOND_SELECTION,
                    setOf(WIZARD_ARCANE_BOND_POOL),
                    "Arcane Bond",
                    sourceFeatureId = "sorcerer_bloodline_power",
                    requiresSelectedOptionId = "sorcerer_bloodline_arcane",
                ),
            ),
        ),
    )

    val wizard = ClassDef(
        id = "wizard",
        name = "Wizard",
        hitDie = 6,
        babProgression = BabProgression.HALF,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 2,
        classSkills = setOf(
            "appraise", "craft", "fly", "knowledge_arcana", "knowledge_dungeoneering",
            "knowledge_engineering", "knowledge_geography", "knowledge_history", "knowledge_local",
            "knowledge_nature", "knowledge_nobility", "knowledge_planes", "knowledge_religion",
            "linguistics", "profession", "spellcraft",
        ),
        specificWeaponProficiencyIds = setOf("club", "dagger", "crossbow_heavy", "crossbow_light", "quarterstaff"),
        casterType = CasterType.PREPARED,
        spellcastingAbility = Ability.INT,
        casterTradition = CasterTradition.ARCANE,
        spellsPerDayTable = nineLevelCasterSpellsPerDay,
        classFeaturesByLevel = mapOf(
            1 to listOf("wizard_arcane_school", "wizard_arcane_bond", "wizard_cantrips", "wizard_scribe_scroll"),
            5 to listOf("wizard_bonus_feat"),
            10 to listOf("wizard_bonus_feat"),
            15 to listOf("wizard_bonus_feat"),
            20 to listOf("wizard_bonus_feat"),
        ),
        selectionGrantsByLevel = mapOf(
            1 to listOf(
                SelectionGrant(
                    WIZARD_SCHOOL_SELECTION_KEY,
                    setOf(WIZARD_SCHOOL_POOL),
                    "Arcane School",
                    sourceFeatureId = "wizard_arcane_school",
                ),
                SelectionGrant(
                    WIZARD_OPPOSITION_SELECTION_KEY,
                    setOf(WIZARD_OPPOSITION_SCHOOL_POOL),
                    "Opposition Schools",
                    count = 2,
                    sourceFeatureId = "wizard_arcane_school",
                ),
                SelectionGrant(
                    WIZARD_ARCANE_BOND_SELECTION_KEY,
                    setOf(WIZARD_ARCANE_BOND_POOL),
                    "Arcane Bond",
                    sourceFeatureId = "wizard_arcane_bond",
                ),
                // Daily-changeable school power choices (preferred defaults while preparing spells).
                // Relevant when Abjuration / Transmutation is the specialist school.
                SelectionGrant(
                    WizardArcaneSchools.RESISTANCE_ENERGY_SELECTION,
                    setOf(WizardArcaneSchools.RESISTANCE_ENERGY_POOL),
                    "Resistance Energy (Abjuration)",
                    sourceFeatureId = "wizard_arcane_school",
                ),
                SelectionGrant(
                    WizardArcaneSchools.PHYSICAL_ABILITY_SELECTION,
                    setOf(WizardArcaneSchools.PHYSICAL_ABILITY_POOL),
                    "Physical Enhancement (Transmutation)",
                    sourceFeatureId = "wizard_arcane_school",
                ),
            ),
            // At 20th Physical Enhancement applies to a second ability score.
            20 to listOf(
                SelectionGrant(
                    WizardArcaneSchools.PHYSICAL_ABILITY_SELECTION,
                    setOf(WizardArcaneSchools.PHYSICAL_ABILITY_POOL),
                    "Physical Enhancement (second ability)",
                    sourceFeatureId = "wizard_arcane_school",
                ),
            ),
        ),
    )

    val rogue = ClassDef(
        id = "rogue",
        name = "Rogue",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.GOOD,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        skillPointsPerLevel = 8,
        classSkills = setOf(
            "acrobatics", "appraise", "bluff", "climb", "craft", "diplomacy", "disable_device",
            "disguise", "escape_artist", "intimidate", "knowledge_dungeoneering", "knowledge_local",
            "linguistics", "perception", "perform", "profession", "sense_motive",
            "sleight_of_hand", "stealth", "swim", "use_magic_device",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        specificWeaponProficiencyIds = setOf("crossbow_hand", "rapier", "sap", "shortbow", "shortsword"),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT),
        classFeaturesByLevel = mapOf(
            1 to listOf("rogue_sneak_attack", "rogue_trapfinding"),
            2 to listOf("rogue_evasion", "rogue_talent"),
            3 to listOf("rogue_sneak_attack", "rogue_trap_sense_1"),
            4 to listOf("rogue_talent", "rogue_uncanny_dodge"),
            5 to listOf("rogue_sneak_attack"),
            6 to listOf("rogue_talent", "rogue_trap_sense_2"),
            7 to listOf("rogue_sneak_attack"),
            8 to listOf("rogue_improved_uncanny_dodge", "rogue_talent"),
            9 to listOf("rogue_sneak_attack", "rogue_trap_sense_3"),
            10 to listOf("rogue_advanced_talents", "rogue_talent"),
            11 to listOf("rogue_sneak_attack"),
            12 to listOf("rogue_talent", "rogue_trap_sense_4"),
            13 to listOf("rogue_sneak_attack"),
            14 to listOf("rogue_talent"),
            15 to listOf("rogue_sneak_attack", "rogue_trap_sense_5"),
            16 to listOf("rogue_talent"),
            17 to listOf("rogue_sneak_attack"),
            18 to listOf("rogue_talent", "rogue_trap_sense_6"),
            19 to listOf("rogue_sneak_attack"),
            20 to listOf("rogue_master_strike", "rogue_talent"),
        ),
        selectionGrantsByLevel = (2..20 step 2).associateWith { classLevel ->
            listOf(
                SelectionGrant(
                    selectionKey = "rogue_talent_pick",
                    optionPoolIds = if (classLevel >= 10) setOf("rogue_talent", "rogue_advanced_talent") else setOf("rogue_talent"),
                    label = if (classLevel >= 10) "Rogue or Advanced Talent" else "Rogue Talent",
                    sourceFeatureId = "rogue_talent",
                ),
            )
        },
    )

    val cleric = ClassDef(
        id = "cleric",
        name = "Cleric",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 2,
        classSkills = setOf(
            "appraise", "craft", "diplomacy", "heal", "knowledge_arcana", "knowledge_history",
            "knowledge_nobility", "knowledge_planes", "knowledge_religion", "linguistics",
            "profession", "sense_motive", "spellcraft",
        ),
        // Also proficient with their deity's favored weapon (too deity-variable to model here,
        // same "text, not a flat rule" treatment as the domain powers themselves).
        // CRB: simple weapons; light and medium armor; shields (except tower). Not heavy armor.
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        armorProficiencyCategories = setOf(
            ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.SHIELD,
        ),
        casterType = CasterType.PREPARED,
        spellcastingAbility = Ability.WIS,
        casterTradition = CasterTradition.DIVINE,
        spellsPerDayTable = nineLevelCasterSpellsPerDay,
        classFeaturesByLevel = mapOf(
            1 to listOf("cleric_channel_energy", "cleric_domains"),
        ),
        selectionGrantsByLevel = mapOf(
            1 to listOf(SelectionGrant("cleric_domain", setOf("cleric_domain"), "Domains", count = 2, sourceFeatureId = "cleric_domains")),
        ),
    )

    val all: List<ClassDef> = listOf(
        fighter, barbarian, wizard, rogue, cleric,
        bard, ranger, druid, monk, paladin, sorcerer,
    )
}

object CoreFeats {
    val powerAttack = FeatDef(
        id = "power_attack",
        name = "Power Attack",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.STR, 13), Prerequisite.MinBaseAttackBonus(1)),
        benefit = "Take a penalty on melee attack rolls to gain a bonus on damage rolls.",
    )

    val weaponFocus = FeatDef(
        id = "weapon_focus",
        name = "Weapon Focus",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinBaseAttackBonus(1)),
        benefit = "+1 bonus on attack rolls with the selected weapon.",
    )

    val toughness = FeatDef(
        id = "toughness",
        name = "Toughness",
        types = setOf(FeatType.GENERAL),
        benefit = "+3 hit points, +1 per Hit Die beyond 3rd.",
    )

    val combatReflexes = FeatDef(
        id = "combat_reflexes",
        name = "Combat Reflexes",
        types = setOf(FeatType.COMBAT),
        benefit = "Additional attacks of opportunity equal to Dexterity bonus.",
    )

    val cleave = FeatDef(
        id = "cleave",
        name = "Cleave",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Extra melee attack against an adjacent foe.",
    )

    val dodge = FeatDef(
        id = "dodge",
        name = "Dodge",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.DEX, 13)),
        benefit = "+1 dodge bonus to AC.",
    )

    val skillFocus = FeatDef(
        id = "skill_focus",
        name = "Skill Focus",
        types = setOf(FeatType.GENERAL),
        benefit = "+3 bonus on a chosen skill (+6 if 10 or more ranks in that skill).",
        stacks = true,
    )

    val improvedInitiative = FeatDef(
        id = "improved_initiative",
        name = "Improved Initiative",
        types = setOf(FeatType.COMBAT),
        benefit = "+4 bonus on initiative checks.",
    )

    val ironWill = FeatDef(
        id = "iron_will",
        name = "Iron Will",
        types = setOf(FeatType.GENERAL),
        benefit = "+2 bonus on Will saves.",
    )

    val greatFortitude = FeatDef(
        id = "great_fortitude",
        name = "Great Fortitude",
        types = setOf(FeatType.GENERAL),
        benefit = "+2 bonus on Fortitude saves.",
    )

    val lightningReflexes = FeatDef(
        id = "lightning_reflexes",
        name = "Lightning Reflexes",
        types = setOf(FeatType.GENERAL),
        benefit = "+2 bonus on Reflex saves.",
    )

    val weaponFinesse = FeatDef(
        id = "weapon_finesse",
        name = "Weapon Finesse",
        types = setOf(FeatType.COMBAT),
        benefit = "Use Dex instead of Str on attack rolls with light weapons.",
    )

    val pointBlankShot = FeatDef(
        id = "point_blank_shot",
        name = "Point-Blank Shot",
        types = setOf(FeatType.COMBAT),
        benefit = "+1 on attack and damage rolls with ranged weapons within 30 feet.",
    )

    val preciseShot = FeatDef(
        id = "precise_shot",
        name = "Precise Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("point_blank_shot")),
        benefit = "No penalty for shooting into melee.",
    )

    val rapidShot = FeatDef(
        id = "rapid_shot",
        name = "Rapid Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("point_blank_shot"),
        ),
        benefit = "Make one extra ranged attack, all attacks at -2.",
    )

    val twoWeaponFighting = FeatDef(
        id = "two_weapon_fighting",
        name = "Two-Weapon Fighting",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.DEX, 15)),
        benefit = "Reduce two-weapon fighting penalties.",
    )

    val improvedTwoWeaponFighting = FeatDef(
        id = "improved_two_weapon_fighting",
        name = "Improved Two-Weapon Fighting",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 17),
            Prerequisite.HasFeat("two_weapon_fighting"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Gain a second off-hand attack.",
    )

    val vitalStrike = FeatDef(
        id = "vital_strike",
        name = "Vital Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinBaseAttackBonus(6)),
        benefit = "Deal twice the normal damage on a single attack.",
    )

    val mobility = FeatDef(
        id = "mobility",
        name = "Mobility",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("dodge")),
        benefit = "+4 AC against attacks of opportunity from movement.",
    )

    val springAttack = FeatDef(
        id = "spring_attack",
        name = "Spring Attack",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Move before and after a melee attack.",
    )

    val quickDraw = FeatDef(
        id = "quick_draw",
        name = "Quick Draw",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinBaseAttackBonus(1)),
        benefit = "Draw a weapon as a free action.",
    )

    val improvedUnarmedStrike = FeatDef(
        id = "improved_unarmed_strike",
        name = "Improved Unarmed Strike",
        types = setOf(FeatType.COMBAT),
        benefit = "Always considered armed; no attacks of opportunity for unarmed attacks.",
    )

    val stunningFist = FeatDef(
        id = "stunning_fist",
        name = "Stunning Fist",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Stun an opponent with an unarmed strike.",
    )

    val alertness = FeatDef(
        id = "alertness",
        name = "Alertness",
        types = setOf(FeatType.GENERAL),
        benefit = "+2 bonus on Perception and Sense Motive checks.",
    )

    val endurance = FeatDef(
        id = "endurance",
        name = "Endurance",
        types = setOf(FeatType.GENERAL),
        benefit = "+4 bonus on checks to avoid nonlethal damage.",
    )

    val diehard = FeatDef(
        id = "diehard",
        name = "Diehard",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasFeat("endurance")),
        benefit = "Automatically stabilize and remain conscious below 0 hp.",
    )

    val combatExpertise = FeatDef(
        id = "combat_expertise",
        name = "Combat Expertise",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.INT, 13)),
        benefit = "Trade attack bonus for AC bonus.",
    )

    val improvedTrip = FeatDef(
        id = "improved_trip",
        name = "Improved Trip",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("combat_expertise")),
        benefit = "+2 bonus on trip attempts, no attack of opportunity.",
    )

    val spellFocus = FeatDef(
        id = "spell_focus",
        name = "Spell Focus",
        types = setOf(FeatType.GENERAL),
        benefit = "+1 bonus on save DCs for spells of one school.",
        stacks = true,
    )

    val greaterSpellFocus = FeatDef(
        id = "greater_spell_focus",
        name = "Greater Spell Focus",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasFeat("spell_focus")),
        benefit = "+1 bonus on save DCs for spells of one school.",
        stacks = true,
    )

    val extraRage = FeatDef(
        id = "extra_rage",
        name = "Extra Rage",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasClassFeature("barbarian_rage")),
        benefit = "Use rage for 6 additional rounds per day.",
    )

    val deceitful = FeatDef(
        id = "deceitful",
        name = "Deceitful",
        types = setOf(FeatType.GENERAL),
        benefit = "+2 bonus on Bluff and Disguise checks.",
    )

    val persuasive = FeatDef(
        id = "persuasive",
        name = "Persuasive",
        types = setOf(FeatType.GENERAL),
        benefit = "+2 bonus on Diplomacy and Intimidate checks.",
    )

    val stealthy = FeatDef(
        id = "stealthy",
        name = "Stealthy",
        types = setOf(FeatType.GENERAL),
        benefit = "+2 bonus on Escape Artist and Stealth checks.",
    )

    val athletic = FeatDef(
        id = "athletic",
        name = "Athletic",
        types = setOf(FeatType.GENERAL),
        benefit = "+2 bonus on Climb and Swim checks.",
    )

    val acrobatic = FeatDef(
        id = "acrobatic",
        name = "Acrobatic",
        types = setOf(FeatType.GENERAL),
        benefit = "+2 bonus on Acrobatics and Fly checks.",
    )

    val animalAffinity = FeatDef(
        id = "animal_affinity",
        name = "Animal Affinity",
        types = setOf(FeatType.GENERAL),
        benefit = "+2 bonus on Handle Animal and Ride checks.",
    )

    val arcaneArmorTraining = FeatDef(
        id = "arcane_armor_training",
        name = "Arcane Armor Training",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinCasterLevel(3)),
        benefit = "As a swift action, reduce arcane spell failure chance from armor by 10% for spells cast this round.",
    )

    val arcaneArmorMastery = FeatDef(
        id = "arcane_armor_mastery",
        name = "Arcane Armor Mastery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("arcane_armor_training"), Prerequisite.MinCasterLevel(7)),
        benefit = "As a swift action, reduce arcane spell failure chance from armor by 20% for spells cast this round; replaces Arcane Armor Training's bonus.",
    )

    val arcaneStrike = FeatDef(
        id = "arcane_strike",
        name = "Arcane Strike",
        types = setOf(FeatType.COMBAT),
        benefit = "As a swift action, imbue weapons with +1 damage (scaling +1 per five caster levels, max +5) and treat them as magic for DR.",
    )

    val armorProficiencyLight = FeatDef(
        id = "armor_proficiency_light",
        name = "Armor Proficiency, Light",
        types = setOf(FeatType.COMBAT),
        benefit = "Armor check penalty for proficient light armor applies only to Dex/Str skill checks.",
    )

    val armorProficiencyMedium = FeatDef(
        id = "armor_proficiency_medium",
        name = "Armor Proficiency, Medium",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("armor_proficiency_light")),
        benefit = "Armor check penalty for proficient medium armor applies only to Dex/Str skill checks.",
    )

    val armorProficiencyHeavy = FeatDef(
        id = "armor_proficiency_heavy",
        name = "Armor Proficiency, Heavy",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("armor_proficiency_light"), Prerequisite.HasFeat("armor_proficiency_medium")),
        benefit = "Armor check penalty for proficient heavy armor applies only to Dex/Str skill checks.",
    )

    val augmentSummoning = FeatDef(
        id = "augment_summoning",
        name = "Augment Summoning",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasFeat("spell_focus")),
        benefit = "Creatures you conjure with summon spells gain +4 enhancement to Strength and Constitution (requires Spell Focus: conjuration).",
    )

    val criticalFocus = FeatDef(
        id = "critical_focus",
        name = "Critical Focus",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinBaseAttackBonus(9)),
        benefit = "+4 circumstance bonus on attack rolls to confirm critical hits.",
    )

    val bleedingCritical = FeatDef(
        id = "bleeding_critical",
        name = "Bleeding Critical",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("critical_focus"), Prerequisite.MinBaseAttackBonus(11)),
        benefit = "Critical hits with a slashing or piercing weapon inflict 2d6 bleed damage per round until healed.",
    )

    val blindFight = FeatDef(
        id = "blind_fight",
        name = "Blind-Fight",
        types = setOf(FeatType.COMBAT),
        benefit = "Reroll miss chance from concealment once in melee; move at full speed while blinded without Acrobatics checks.",
    )

    val blindingCritical = FeatDef(
        id = "blinding_critical",
        name = "Blinding Critical",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("critical_focus"), Prerequisite.MinBaseAttackBonus(15)),
        benefit = "Critical hits permanently blind the target (Fortitude save reduces to dazzled 1d4 rounds).",
    )

    val brewPotion = FeatDef(
        id = "brew_potion",
        name = "Brew Potion",
        types = setOf(FeatType.ITEM_CREATION),
        prerequisites = listOf(Prerequisite.MinCasterLevel(3)),
        benefit = "Create potions of any 3rd-level or lower spell you know.",
    )

    val catchOffGuard = FeatDef(
        id = "catch_off_guard",
        name = "Catch Off-Guard",
        types = setOf(FeatType.COMBAT),
        benefit = "No penalty for improvised melee weapons; unarmed foes are flat-footed against your improvised weapon attacks.",
    )

    val channelSmite = FeatDef(
        id = "channel_smite",
        name = "Channel Smite",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasClassFeature("cleric_channel_energy")),
        benefit = "Spend a channel energy use as a swift action to add its damage to a melee attack against undead or living creatures.",
    )

    val combatCasting = FeatDef(
        id = "combat_casting",
        name = "Combat Casting",
        types = setOf(FeatType.GENERAL),
        benefit = "+4 bonus on concentration checks to cast defensively or while grappled.",
    )

    val commandUndead = FeatDef(
        id = "command_undead",
        name = "Command Undead",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasClassFeature("cleric_channel_energy")),
        benefit = "Spend a channel negative energy use to enslave undead within 30 ft. that fail a Will save.",
    )

    val craftMagicArmsAndArmor = FeatDef(
        id = "craft_magic_arms_and_armor",
        name = "Craft Magic Arms and Armor",
        types = setOf(FeatType.ITEM_CREATION),
        prerequisites = listOf(Prerequisite.MinCasterLevel(5)),
        benefit = "Create and mend magic weapons, armor, and shields.",
    )

    val craftRod = FeatDef(
        id = "craft_rod",
        name = "Craft Rod",
        types = setOf(FeatType.ITEM_CREATION),
        prerequisites = listOf(Prerequisite.MinCasterLevel(9)),
        benefit = "Create magic rods.",
    )

    val craftStaff = FeatDef(
        id = "craft_staff",
        name = "Craft Staff",
        types = setOf(FeatType.ITEM_CREATION),
        prerequisites = listOf(Prerequisite.MinCasterLevel(11)),
        benefit = "Create magic staves with 10 starting charges.",
    )

    val craftWand = FeatDef(
        id = "craft_wand",
        name = "Craft Wand",
        types = setOf(FeatType.ITEM_CREATION),
        prerequisites = listOf(Prerequisite.MinCasterLevel(5)),
        benefit = "Create wands of any 4th-level or lower spell you know, with 50 charges.",
    )

    val craftWondrousItem = FeatDef(
        id = "craft_wondrous_item",
        name = "Craft Wondrous Item",
        types = setOf(FeatType.ITEM_CREATION),
        prerequisites = listOf(Prerequisite.MinCasterLevel(3)),
        benefit = "Create and mend wondrous magic items.",
    )

    val criticalMastery = FeatDef(
        id = "critical_mastery",
        name = "Critical Mastery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("critical_focus"), Prerequisite.MinCharacterLevel(14)),
        benefit = "Apply the effects of two critical feats to a single critical hit instead of one.",
    )

    val dazzlingDisplay = FeatDef(
        id = "dazzling_display",
        name = "Dazzling Display",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("weapon_focus")),
        benefit = "Full-round action Intimidate check demoralizes all foes within 30 ft. who see your weapon display.",
    )

    val deadlyAim = FeatDef(
        id = "deadly_aim",
        name = "Deadly Aim",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.DEX, 13), Prerequisite.MinBaseAttackBonus(1)),
        benefit = "Take a penalty on ranged attack rolls to gain a bonus on ranged damage rolls.",
    )

    val deafeningCritical = FeatDef(
        id = "deafening_critical",
        name = "Deafening Critical",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("critical_focus"), Prerequisite.MinBaseAttackBonus(13)),
        benefit = "Critical hits permanently deafen the target (Fortitude save reduces to 1 round).",
    )

    val defensiveCombatTraining = FeatDef(
        id = "defensive_combat_training",
        name = "Defensive Combat Training",
        types = setOf(FeatType.COMBAT),
        benefit = "Use total Hit Dice in place of base attack bonus when calculating Combat Maneuver Defense.",
    )

    val deflectArrows = FeatDef(
        id = "deflect_arrows",
        name = "Deflect Arrows",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.DEX, 13), Prerequisite.HasFeat("improved_unarmed_strike")),
        benefit = "Deflect one ranged weapon attack per round with a free hand, taking no damage from it.",
    )

    val deftHands = FeatDef(
        id = "deft_hands",
        name = "Deft Hands",
        types = setOf(FeatType.GENERAL),
        benefit = "+2 bonus on Disable Device and Sleight of Hand checks.",
    )

    val disruptive = FeatDef(
        id = "disruptive",
        name = "Disruptive",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasClassLevel("fighter", 6)),
        benefit = "+4 DC increase for enemies in your threatened area to cast defensively.",
    )

    val doubleSlice = FeatDef(
        id = "double_slice",
        name = "Double Slice",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.DEX, 15), Prerequisite.HasFeat("two_weapon_fighting")),
        benefit = "Add full Strength bonus (instead of half) to damage rolls with your off-hand weapon.",
    )

    val elementalChannel = FeatDef(
        id = "elemental_channel",
        name = "Elemental Channel",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasClassFeature("cleric_channel_energy")),
        benefit = "Channel energy can instead heal or harm outsiders of a chosen elemental subtype; stackable for different subtypes.",
        stacks = true,
    )

    val empowerSpell = FeatDef(
        id = "empower_spell",
        name = "Empower Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Variable numeric effects of the spell increase by half; uses a slot two levels higher.",
    )

    val enlargeSpell = FeatDef(
        id = "enlarge_spell",
        name = "Enlarge Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Doubles the range of a close/medium/long range spell; uses a slot one level higher.",
    )

    val eschewMaterials = FeatDef(
        id = "eschew_materials",
        name = "Eschew Materials",
        types = setOf(FeatType.GENERAL),
        benefit = "Cast spells with material components costing 1 gp or less without needing them.",
    )

    val exhaustingCritical = FeatDef(
        id = "exhausting_critical",
        name = "Exhausting Critical",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("critical_focus"),
            Prerequisite.HasFeat("tiring_critical"),
            Prerequisite.MinBaseAttackBonus(15),
        ),
        benefit = "Critical hits immediately exhaust the target.",
    )

    val exoticWeaponProficiency = FeatDef(
        id = "exotic_weapon_proficiency",
        name = "Exotic Weapon Proficiency",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinBaseAttackBonus(1)),
        benefit = "Make attack rolls with the chosen exotic weapon without penalty.",
        stacks = true,
    )

    val extendSpell = FeatDef(
        id = "extend_spell",
        name = "Extend Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Doubles a spell's duration; uses a slot one level higher.",
    )

    val extraChannel = FeatDef(
        id = "extra_channel",
        name = "Extra Channel",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasClassFeature("cleric_channel_energy")),
        benefit = "Channel energy two additional times per day.",
    )

    val extraKi = FeatDef(
        id = "extra_ki",
        name = "Extra Ki",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasClassFeature("monk_ki_pool")),
        benefit = "Ki pool increases by 2.",
        stacks = true,
    )

    val extraLayOnHands = FeatDef(
        id = "extra_lay_on_hands",
        name = "Extra Lay On Hands",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasClassFeature("paladin_lay_on_hands")),
        benefit = "Use lay on hands two additional times per day.",
        stacks = true,
    )

    val extraMercy = FeatDef(
        id = "extra_mercy",
        name = "Extra Mercy",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("paladin_lay_on_hands"),
            Prerequisite.HasClassFeature("paladin_mercy"),
        ),
        benefit = "Select one additional mercy applied by your lay on hands.",
        stacks = true,
    )

    val extraPerformance = FeatDef(
        id = "extra_performance",
        name = "Extra Performance",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasClassFeature("bard_bardic_performance")),
        benefit = "Use bardic performance for 6 additional rounds per day.",
        stacks = true,
    )

    val farShot = FeatDef(
        id = "far_shot",
        name = "Far Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("point_blank_shot")),
        benefit = "Range penalty reduced to -1 per full range increment for ranged weapons.",
    )

    val fleet = FeatDef(
        id = "fleet",
        name = "Fleet",
        types = setOf(FeatType.GENERAL),
        benefit = "+5 ft. base speed while wearing light or no armor and not over your light load.",
        stacks = true,
    )

    val forgeRing = FeatDef(
        id = "forge_ring",
        name = "Forge Ring",
        types = setOf(FeatType.ITEM_CREATION),
        prerequisites = listOf(Prerequisite.MinCasterLevel(7)),
        benefit = "Create and mend magic rings.",
    )

    val gorgonsFist = FeatDef(
        id = "gorgons_fist",
        name = "Gorgon's Fist",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("scorpion_style"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Unarmed strike against a speed-reduced foe staggers it unless it succeeds on a Fortitude save.",
    )

    val greatCleave = FeatDef(
        id = "great_cleave",
        name = "Great Cleave",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("cleave"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "As Cleave, but can chain additional attacks against foes adjacent to the previous one within reach.",
    )

    val greaterBullRush = FeatDef(
        id = "greater_bull_rush",
        name = "Greater Bull Rush",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_bull_rush"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(6),
            Prerequisite.MinAbilityScore(Ability.STR, 13),
        ),
        benefit = "+2 bonus on bull rush checks; bull-rushed foes provoke attacks of opportunity from your allies.",
    )

    val greaterDisarm = FeatDef(
        id = "greater_disarm",
        name = "Greater Disarm",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_disarm"),
            Prerequisite.MinBaseAttackBonus(6),
            Prerequisite.MinAbilityScore(Ability.INT, 13),
        ),
        benefit = "+2 bonus on disarm checks; disarmed weapons land 15 ft. away in a random direction.",
    )

    val greaterFeint = FeatDef(
        id = "greater_feint",
        name = "Greater Feint",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_feint"),
            Prerequisite.MinBaseAttackBonus(6),
            Prerequisite.MinAbilityScore(Ability.INT, 13),
        ),
        benefit = "A feinted foe loses its Dexterity bonus to AC until the start of your next turn.",
    )

    val greaterGrapple = FeatDef(
        id = "greater_grapple",
        name = "Greater Grapple",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(6),
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
        ),
        benefit = "+2 bonus on grapple checks; maintaining a grapple becomes a move action with two checks allowed.",
    )

    val greaterOverrun = FeatDef(
        id = "greater_overrun",
        name = "Greater Overrun",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_overrun"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(6),
            Prerequisite.MinAbilityScore(Ability.STR, 13),
        ),
        benefit = "+2 bonus on overrun checks; overrun foes knocked prone provoke attacks of opportunity.",
    )

    val greaterPenetratingStrike = FeatDef(
        id = "greater_penetrating_strike",
        name = "Greater Penetrating Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("penetrating_strike"),
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.HasClassLevel("fighter", 16),
        ),
        benefit = "Weapon Focus attacks ignore up to 10 points of damage reduction (5 for DR/-).",
    )

    val greaterShieldFocus = FeatDef(
        id = "greater_shield_focus",
        name = "Greater Shield Focus",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("shield_focus"),
            Prerequisite.HasClassLevel("fighter", 8),
        ),
        benefit = "+1 additional AC bonus from any shield you use, stacking with Shield Focus.",
    )

    val greaterSpellPenetration = FeatDef(
        id = "greater_spell_penetration",
        name = "Greater Spell Penetration",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasFeat("spell_penetration")),
        benefit = "+2 bonus on caster level checks to overcome spell resistance, stacking with Spell Penetration.",
    )

    val greaterSunder = FeatDef(
        id = "greater_sunder",
        name = "Greater Sunder",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_sunder"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(6),
            Prerequisite.MinAbilityScore(Ability.STR, 13),
        ),
        benefit = "+2 bonus on sunder checks; excess damage from destroying an item transfers to its wielder.",
    )

    val greaterTrip = FeatDef(
        id = "greater_trip",
        name = "Greater Trip",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_trip"),
            Prerequisite.MinBaseAttackBonus(6),
            Prerequisite.MinAbilityScore(Ability.INT, 13),
        ),
        benefit = "+2 bonus on trip checks; tripped foes provoke an attack of opportunity from you.",
    )

    val greaterTwoWeaponFighting = FeatDef(
        id = "greater_two_weapon_fighting",
        name = "Greater Two-Weapon Fighting",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 19),
            Prerequisite.HasFeat("improved_two_weapon_fighting"),
            Prerequisite.HasFeat("two_weapon_fighting"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Third off-hand weapon attack at a -10 penalty.",
    )

    val greaterVitalStrike = FeatDef(
        id = "greater_vital_strike",
        name = "Greater Vital Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_vital_strike"),
            Prerequisite.HasFeat("vital_strike"),
            Prerequisite.MinBaseAttackBonus(16),
        ),
        benefit = "Roll weapon damage dice four times on a single attack action.",
    )

    val greaterWeaponFocus = FeatDef(
        id = "greater_weapon_focus",
        name = "Greater Weapon Focus",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("weapon_focus"), Prerequisite.HasClassLevel("fighter", 8)),
        benefit = "+1 bonus on attack rolls with the selected weapon, stacking with Weapon Focus.",
        stacks = true,
    )

    val greaterWeaponSpecialization = FeatDef(
        id = "greater_weapon_specialization",
        name = "Greater Weapon Specialization",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("greater_weapon_focus"),
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.HasFeat("weapon_specialization"),
            Prerequisite.HasClassLevel("fighter", 12),
        ),
        benefit = "+2 bonus on damage rolls with the selected weapon, stacking with Weapon Specialization.",
        stacks = true,
    )

    val heightenSpell = FeatDef(
        id = "heighten_spell",
        name = "Heighten Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Casts a spell as if it were a higher level (up to 9th), increasing its effective level and save DCs.",
    )

    val improvedBullRush = FeatDef(
        id = "improved_bull_rush",
        name = "Improved Bull Rush",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "No attack of opportunity for bull rush; +2 on bull rush checks and CMD against bull rush.",
    )

    val improvedChannel = FeatDef(
        id = "improved_channel",
        name = "Improved Channel",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasClassFeature("cleric_channel_energy")),
        benefit = "+2 to the DC of saves against your channel energy.",
    )

    val improvedCounterspell = FeatDef(
        id = "improved_counterspell",
        name = "Improved Counterspell",
        types = setOf(FeatType.GENERAL),
        benefit = "Counterspell with any spell of the same school one or more levels higher than the target spell.",
    )

    val improvedCritical = FeatDef(
        id = "improved_critical",
        name = "Improved Critical",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinBaseAttackBonus(8)),
        benefit = "Doubles the threat range of the selected weapon.",
        stacks = true,
    )

    val improvedDisarm = FeatDef(
        id = "improved_disarm",
        name = "Improved Disarm",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.INT, 13), Prerequisite.HasFeat("combat_expertise")),
        benefit = "No attack of opportunity for disarm; +2 on disarm checks and CMD against disarm.",
    )

    val improvedFamiliar = FeatDef(
        id = "improved_familiar",
        name = "Improved Familiar",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.CanAcquireFamiliar, Prerequisite.MinArcaneCasterLevel(3)),
        benefit = "Unlocks access to more powerful familiar choices when you could acquire a new familiar.",
    )

    val improvedFeint = FeatDef(
        id = "improved_feint",
        name = "Improved Feint",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.INT, 13), Prerequisite.HasFeat("combat_expertise")),
        benefit = "Feint in combat as a move action instead of a standard action.",
    )

    val improvedGrapple = FeatDef(
        id = "improved_grapple",
        name = "Improved Grapple",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.DEX, 13), Prerequisite.HasFeat("improved_unarmed_strike")),
        benefit = "No attack of opportunity for grapple; +2 on grapple checks and CMD against grapple.",
    )

    val improvedGreatFortitude = FeatDef(
        id = "improved_great_fortitude",
        name = "Improved Great Fortitude",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasFeat("great_fortitude")),
        benefit = "Once per day, reroll a failed Fortitude save (must take the second result).",
    )

    val improvedIronWill = FeatDef(
        id = "improved_iron_will",
        name = "Improved Iron Will",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasFeat("iron_will")),
        benefit = "Once per day, reroll a failed Will save (must take the second result).",
    )

    val improvedLightningReflexes = FeatDef(
        id = "improved_lightning_reflexes",
        name = "Improved Lightning Reflexes",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasFeat("lightning_reflexes")),
        benefit = "Once per day, reroll a failed Reflex save (must take the second result).",
    )

    val improvedOverrun = FeatDef(
        id = "improved_overrun",
        name = "Improved Overrun",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "No attack of opportunity for overrun; +2 on overrun checks and CMD against overrun; targets can't choose to avoid you.",
    )

    val improvedPreciseShot = FeatDef(
        id = "improved_precise_shot",
        name = "Improved Precise Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 19),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("precise_shot"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Ranged attacks ignore cover and concealment bonuses short of total cover/concealment.",
    )

    val improvedShieldBash = FeatDef(
        id = "improved_shield_bash",
        name = "Improved Shield Bash",
        types = setOf(FeatType.COMBAT),
        benefit = "Retain your shield's AC bonus when performing a shield bash.",
    )

    val improvedSunder = FeatDef(
        id = "improved_sunder",
        name = "Improved Sunder",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "No attack of opportunity for sunder; +2 on sunder checks and CMD against sunder.",
    )

    val improvedVitalStrike = FeatDef(
        id = "improved_vital_strike",
        name = "Improved Vital Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("vital_strike"), Prerequisite.MinBaseAttackBonus(11)),
        benefit = "Roll weapon damage dice three times on a single attack action.",
    )

    val improvisedWeaponMastery = FeatDef(
        id = "improvised_weapon_mastery",
        name = "Improvised Weapon Mastery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("catch_off_guard"), Prerequisite.HasFeat("throw_anything"))),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "No penalty for improvised weapons; their damage die increases by one step (max 1d8, or 2d6 if already 1d8+).",
    )

    val intimidatingProwess = FeatDef(
        id = "intimidating_prowess",
        name = "Intimidating Prowess",
        types = setOf(FeatType.COMBAT),
        benefit = "Add your Strength modifier (in addition to Charisma) to Intimidate checks.",
    )

    val leadership = FeatDef(
        id = "leadership",
        name = "Leadership",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.MinCharacterLevel(7)),
        benefit = "Attract a loyal cohort and devoted followers, per your Leadership score.",
    )

    val lightningStance = FeatDef(
        id = "lightning_stance",
        name = "Lightning Stance",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 17),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("wind_stance"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Gain 50% concealment for 1 round after taking two move actions or a withdraw action.",
    )

    val lunge = FeatDef(
        id = "lunge",
        name = "Lunge",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinBaseAttackBonus(6)),
        benefit = "Increase melee reach by 5 ft. until end of turn at a -2 penalty to AC.",
    )

    val magicalAptitude = FeatDef(
        id = "magical_aptitude",
        name = "Magical Aptitude",
        types = setOf(FeatType.GENERAL),
        benefit = "+2 bonus on Spellcraft and Use Magic Device checks.",
    )

    val manyshot = FeatDef(
        id = "manyshot",
        name = "Manyshot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 17),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("rapid_shot"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "First attack of a full-attack action with a bow fires two arrows at once.",
    )

    val martialWeaponProficiency = FeatDef(
        id = "martial_weapon_proficiency",
        name = "Martial Weapon Proficiency",
        types = setOf(FeatType.COMBAT),
        benefit = "Make attack rolls with the chosen martial weapon without penalty.",
        stacks = true,
    )

    val masterCraftsman = FeatDef(
        id = "master_craftsman",
        name = "Master Craftsman",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasSkillRanks("craft", 5)),
        benefit = "+2 on a chosen Craft/Profession skill; its ranks count as caster level for Craft Magic Arms and Armor / Craft Wondrous Item.",
    )

    val maximizeSpell = FeatDef(
        id = "maximize_spell",
        name = "Maximize Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "All variable numeric effects of the spell are maximized; uses a slot three levels higher.",
    )

    val medusasWrath = FeatDef(
        id = "medusas_wrath",
        name = "Medusa's Wrath",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("gorgons_fist"),
            Prerequisite.HasFeat("scorpion_style"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Full-attack with an unarmed strike grants two additional unarmed strikes against a helpless-ish foe.",
    )

    val mountedArchery = FeatDef(
        id = "mounted_archery",
        name = "Mounted Archery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasSkillRanks("ride", 1), Prerequisite.HasFeat("mounted_combat")),
        benefit = "Halves the ranged attack penalty for firing while mounted.",
    )

    val mountedCombat = FeatDef(
        id = "mounted_combat",
        name = "Mounted Combat",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasSkillRanks("ride", 1)),
        benefit = "Once per round, attempt a Ride check to negate a hit against your mount.",
    )

    val naturalSpell = FeatDef(
        id = "natural_spell",
        name = "Natural Spell",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.WIS, 13), Prerequisite.HasClassFeature("druid_wild_shape")),
        benefit = "Cast spells with verbal/somatic components while using wild shape.",
    )

    val nimbleMoves = FeatDef(
        id = "nimble_moves",
        name = "Nimble Moves",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.DEX, 13)),
        benefit = "Move through 5 ft. of difficult terrain each round as if it were normal terrain.",
    )

    val penetratingStrike = FeatDef(
        id = "penetrating_strike",
        name = "Penetrating Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("weapon_focus"), Prerequisite.HasClassLevel("fighter", 12)),
        benefit = "Weapon Focus attacks ignore up to 5 points of damage reduction (not DR/-).",
    )

    val pinpointTargeting = FeatDef(
        id = "pinpoint_targeting",
        name = "Pinpoint Targeting",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 19),
            Prerequisite.HasFeat("improved_precise_shot"),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("precise_shot"),
            Prerequisite.MinBaseAttackBonus(16),
        ),
        benefit = "A standard-action ranged attack ignores the target's armor, natural armor, and shield AC bonuses.",
    )

    val quickenSpell = FeatDef(
        id = "quicken_spell",
        name = "Quicken Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Cast the spell as a swift action instead; uses a slot four levels higher.",
    )

    val rapidReload = FeatDef(
        id = "rapid_reload",
        name = "Rapid Reload",
        types = setOf(FeatType.COMBAT),
        benefit = "Reduces reload time for the chosen crossbow type to a free or move action.",
        stacks = true,
    )

    val rideByAttack = FeatDef(
        id = "ride_by_attack",
        name = "Ride-By Attack",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasSkillRanks("ride", 1), Prerequisite.HasFeat("mounted_combat")),
        benefit = "Move, attack, and continue moving during a mounted charge.",
    )

    val run = FeatDef(
        id = "run",
        name = "Run",
        types = setOf(FeatType.GENERAL),
        benefit = "Run at 5x speed (4x in heavy armor/load) and retain Dex bonus to AC while running.",
    )

    val scorpionStyle = FeatDef(
        id = "scorpion_style",
        name = "Scorpion Style",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("improved_unarmed_strike")),
        benefit = "A standard-action unarmed strike reduces the target's speed to 5 ft. unless it succeeds on a Fortitude save.",
    )

    val scribeScroll = FeatDef(
        id = "scribe_scroll",
        name = "Scribe Scroll",
        types = setOf(FeatType.ITEM_CREATION),
        prerequisites = listOf(Prerequisite.MinCasterLevel(1)),
        benefit = "Create scrolls of any spell you know.",
    )

    val selectiveChanneling = FeatDef(
        id = "selective_channeling",
        name = "Selective Channeling",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasClassFeature("cleric_channel_energy")),
        benefit = "Exclude a number of targets equal to your Charisma modifier when you channel energy.",
    )

    val selfSufficient = FeatDef(
        id = "self_sufficient",
        name = "Self-Sufficient",
        types = setOf(FeatType.GENERAL),
        benefit = "+2 bonus on Heal and Survival checks.",
    )

    val shatterDefenses = FeatDef(
        id = "shatter_defenses",
        name = "Shatter Defenses",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.HasFeat("dazzling_display"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Shaken, frightened, or panicked foes you hit become flat-footed against you until your next turn ends.",
    )

    val shieldFocus = FeatDef(
        id = "shield_focus",
        name = "Shield Focus",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("shield_proficiency"), Prerequisite.MinBaseAttackBonus(1)),
        benefit = "+1 AC bonus from any shield you use.",
    )

    val shieldMaster = FeatDef(
        id = "shield_master",
        name = "Shield Master",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_shield_bash"),
            Prerequisite.HasFeat("shield_proficiency"),
            Prerequisite.HasFeat("shield_slam"),
            Prerequisite.HasFeat("two_weapon_fighting"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "No penalty for shield attacks while wielding another weapon; shield's enhancement bonus applies to its attack/damage rolls.",
    )

    val shieldProficiency = FeatDef(
        id = "shield_proficiency",
        name = "Shield Proficiency",
        types = setOf(FeatType.COMBAT),
        benefit = "Shield armor check penalty (except tower shields) applies only to Str/Dex skill checks.",
    )

    val shieldSlam = FeatDef(
        id = "shield_slam",
        name = "Shield Slam",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_shield_bash"),
            Prerequisite.HasFeat("shield_proficiency"),
            Prerequisite.HasFeat("two_weapon_fighting"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "A shield bash hit also delivers a free bull rush using your attack roll.",
    )

    val shotOnTheRun = FeatDef(
        id = "shot_on_the_run",
        name = "Shot on the Run",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Move up to your speed and make a single ranged attack at any point during that movement.",
    )

    val sickeningCritical = FeatDef(
        id = "sickening_critical",
        name = "Sickening Critical",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("critical_focus"), Prerequisite.MinBaseAttackBonus(11)),
        benefit = "Critical hits sicken the target for 1 minute.",
    )

    val silentSpell = FeatDef(
        id = "silent_spell",
        name = "Silent Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Casts the spell with no verbal components; uses a slot one level higher.",
    )

    val simpleWeaponProficiency = FeatDef(
        id = "simple_weapon_proficiency",
        name = "Simple Weapon Proficiency",
        types = setOf(FeatType.COMBAT),
        benefit = "Make attack rolls with simple weapons without penalty.",
    )

    val snatchArrows = FeatDef(
        id = "snatch_arrows",
        name = "Snatch Arrows",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("deflect_arrows"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Catch a deflected ranged attack instead of just deflecting it, and can throw it back.",
    )

    val spellMastery = FeatDef(
        id = "spell_mastery",
        name = "Spell Mastery",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasClassLevel("wizard", 1)),
        benefit = "Prepare a number of known spells equal to your Intelligence modifier without a spellbook.",
        stacks = true,
    )

    val spellPenetration = FeatDef(
        id = "spell_penetration",
        name = "Spell Penetration",
        types = setOf(FeatType.GENERAL),
        benefit = "+2 bonus on caster level checks to overcome spell resistance.",
    )

    val spellbreaker = FeatDef(
        id = "spellbreaker",
        name = "Spellbreaker",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("disruptive"), Prerequisite.HasClassLevel("fighter", 10)),
        benefit = "Enemies who fail to cast defensively in your threatened area provoke an attack of opportunity.",
    )

    val spiritedCharge = FeatDef(
        id = "spirited_charge",
        name = "Spirited Charge",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("ride", 1),
            Prerequisite.HasFeat("mounted_combat"),
            Prerequisite.HasFeat("ride_by_attack"),
        ),
        benefit = "Deal double damage (triple with a lance) on a mounted charge.",
    )

    val staggeringCritical = FeatDef(
        id = "staggering_critical",
        name = "Staggering Critical",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("critical_focus"), Prerequisite.MinBaseAttackBonus(13)),
        benefit = "Critical hits stagger the target for 1d4+1 rounds (Fortitude save reduces to 1 round).",
    )

    val standStill = FeatDef(
        id = "stand_still",
        name = "Stand Still",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("combat_reflexes")),
        benefit = "Use a combat maneuver check as an attack of opportunity to stop a foe's movement.",
    )

    val stepUp = FeatDef(
        id = "step_up",
        name = "Step Up",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinBaseAttackBonus(1)),
        benefit = "Match an adjacent foe's 5-ft. step to stay adjacent.",
    )

    val stillSpell = FeatDef(
        id = "still_spell",
        name = "Still Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Casts the spell with no somatic components; uses a slot one level higher.",
    )

    val strikeBack = FeatDef(
        id = "strike_back",
        name = "Strike Back",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinBaseAttackBonus(11)),
        benefit = "Ready an action to melee-attack a foe that hits you, even if it's outside your reach.",
    )

    val stunningCritical = FeatDef(
        id = "stunning_critical",
        name = "Stunning Critical",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("critical_focus"),
            Prerequisite.HasFeat("staggering_critical"),
            Prerequisite.MinBaseAttackBonus(17),
        ),
        benefit = "Critical hits stun the target for 1d4 rounds (Fortitude save reduces to staggered 1d4 rounds).",
    )

    val throwAnything = FeatDef(
        id = "throw_anything",
        name = "Throw Anything",
        types = setOf(FeatType.COMBAT),
        benefit = "No penalty for improvised ranged weapons; +1 on thrown splash weapon attacks.",
    )

    val tiringCritical = FeatDef(
        id = "tiring_critical",
        name = "Tiring Critical",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("critical_focus"), Prerequisite.MinBaseAttackBonus(13)),
        benefit = "Critical hits fatigue the target.",
    )

    val towerShieldProficiency = FeatDef(
        id = "tower_shield_proficiency",
        name = "Tower Shield Proficiency",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("shield_proficiency")),
        benefit = "Use tower shields without the normal attack roll penalty.",
    )

    val trample = FeatDef(
        id = "trample",
        name = "Trample",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasSkillRanks("ride", 1), Prerequisite.HasFeat("mounted_combat")),
        benefit = "Mounted overrun targets can't avoid you; your mount gains a hoof attack against creatures it knocks down.",
    )

    val turnUndead = FeatDef(
        id = "turn_undead",
        name = "Turn Undead",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasClassFeature("cleric_channel_energy")),
        benefit = "Spend a channel positive energy use to panic undead within 30 ft. that fail a Will save.",
    )

    val twoWeaponDefense = FeatDef(
        id = "two_weapon_defense",
        name = "Two-Weapon Defense",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.DEX, 15), Prerequisite.HasFeat("two_weapon_fighting")),
        benefit = "+1 shield bonus to AC while dual-wielding (+2 while fighting defensively or using total defense).",
    )

    val twoWeaponRend = FeatDef(
        id = "two_weapon_rend",
        name = "Two-Weapon Rend",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 17),
            Prerequisite.HasFeat("double_slice"),
            Prerequisite.HasFeat("improved_two_weapon_fighting"),
            Prerequisite.HasFeat("two_weapon_fighting"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Hitting with both weapons in the same round deals an extra 1d10 + 1.5x Strength modifier damage.",
    )

    val unseat = FeatDef(
        id = "unseat",
        name = "Unseat",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasSkillRanks("ride", 1),
            Prerequisite.HasFeat("mounted_combat"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasFeat("improved_bull_rush"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "A successful mounted lance charge lets you make a free bull rush to knock the target off its mount.",
    )

    val weaponSpecialization = FeatDef(
        id = "weapon_specialization",
        name = "Weapon Specialization",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.HasFeat("weapon_focus"), Prerequisite.HasClassLevel("fighter", 4)),
        benefit = "+2 bonus on damage rolls with the selected weapon.",
        stacks = true,
    )

    val whirlwindAttack = FeatDef(
        id = "whirlwind_attack",
        name = "Whirlwind Attack",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.HasFeat("spring_attack"),
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Full-attack action instead makes one melee attack against every foe within reach.",
    )

    val widenSpell = FeatDef(
        id = "widen_spell",
        name = "Widen Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Doubles the area of a burst/emanation/spread spell; uses a slot three levels higher.",
    )

    val windStance = FeatDef(
        id = "wind_stance",
        name = "Wind Stance",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.DEX, 15), Prerequisite.HasFeat("dodge"), Prerequisite.MinBaseAttackBonus(6)),
        benefit = "Gain 20% concealment against ranged attacks for 1 round if you move more than 5 ft. this turn.",
    )

    val all: List<FeatDef> = listOf(
        powerAttack, weaponFocus, toughness, combatReflexes, cleave, dodge, skillFocus,
        improvedInitiative, ironWill, greatFortitude, lightningReflexes, weaponFinesse,
        pointBlankShot, preciseShot, rapidShot, twoWeaponFighting, improvedTwoWeaponFighting,
        vitalStrike, mobility, springAttack, quickDraw, improvedUnarmedStrike, stunningFist,
        alertness, endurance, diehard, combatExpertise, improvedTrip, spellFocus, greaterSpellFocus,
        extraRage, deceitful, persuasive, stealthy, athletic, acrobatic,
        animalAffinity, arcaneArmorTraining, arcaneArmorMastery, arcaneStrike,
        armorProficiencyLight, armorProficiencyMedium, armorProficiencyHeavy, augmentSummoning,
        criticalFocus, bleedingCritical, blindFight, blindingCritical, brewPotion, catchOffGuard,
        channelSmite, combatCasting, commandUndead, craftMagicArmsAndArmor, craftRod, craftStaff,
        craftWand, craftWondrousItem, criticalMastery, dazzlingDisplay, deadlyAim, deafeningCritical,
        defensiveCombatTraining, deflectArrows, deftHands, disruptive, doubleSlice, elementalChannel,
        empowerSpell, enlargeSpell, eschewMaterials, exhaustingCritical, exoticWeaponProficiency,
        extendSpell, extraChannel, extraKi, extraLayOnHands, extraMercy, extraPerformance,
        farShot, fleet, forgeRing, gorgonsFist, greatCleave, greaterBullRush, greaterDisarm,
        greaterFeint, greaterGrapple, greaterOverrun, greaterPenetratingStrike, greaterShieldFocus,
        greaterSpellPenetration, greaterSunder, greaterTrip,
        greaterTwoWeaponFighting, greaterVitalStrike, greaterWeaponFocus, greaterWeaponSpecialization,
        heightenSpell, improvedBullRush, improvedChannel, improvedCounterspell, improvedCritical,
        improvedDisarm, improvedFamiliar, improvedFeint, improvedGrapple, improvedGreatFortitude,
        improvedIronWill, improvedLightningReflexes, improvedOverrun, improvedPreciseShot,
        improvedShieldBash, improvedSunder, improvedVitalStrike, improvisedWeaponMastery,
        intimidatingProwess, leadership, lightningStance, lunge, magicalAptitude, manyshot,
        martialWeaponProficiency, masterCraftsman, maximizeSpell, medusasWrath, mountedArchery,
        mountedCombat, naturalSpell,
        nimbleMoves, penetratingStrike, pinpointTargeting, quickenSpell, rapidReload,
        rideByAttack, run, scorpionStyle, scribeScroll, selectiveChanneling,
        selfSufficient, shatterDefenses, shieldFocus, shieldMaster, shieldProficiency, shieldSlam,
        shotOnTheRun, sickeningCritical, silentSpell, simpleWeaponProficiency, snatchArrows,
        spellMastery, spellPenetration, spellbreaker, spiritedCharge, staggeringCritical,
        standStill, stepUp, stillSpell, strikeBack, stunningCritical, throwAnything,
        tiringCritical, towerShieldProficiency,
        trample, turnUndead, twoWeaponDefense, twoWeaponRend, unseat, weaponSpecialization,
        whirlwindAttack, widenSpell, windStance,
    )
}

object CoreItems {
    val longsword = ItemDef.Weapon(
        id = "longsword",
        name = "Longsword",
        cost = 15.0,
        weight = 4.0,
        damage = "1d8",
        criticalRange = "19-20/x2",
        damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("blades_heavy"),
    )

    val breastplate = ItemDef.Armor(
        id = "breastplate",
        name = "Breastplate",
        cost = 200.0,
        weight = 30.0,
        armorBonus = 6,
        maxDex = 3,
        armorCheckPenalty = -4,
        arcaneSpellFailure = 25,
        proficiency = ArmorProficiency.MEDIUM,
    )

    val heavySteelShield = ItemDef.Armor(
        id = "heavy_steel_shield",
        name = "Heavy Steel Shield",
        cost = 20.0,
        weight = 15.0,
        armorBonus = 2,
        maxDex = null,
        armorCheckPenalty = -2,
        arcaneSpellFailure = 15,
        proficiency = ArmorProficiency.SHIELD,
    )

    val dagger = ItemDef.Weapon(
        id = "dagger",
        name = "Dagger",
        cost = 2.0,
        weight = 1.0,
        damage = "1d4",
        criticalRange = "19-20/x2",
        damageTypes = setOf("piercing", "slashing"),
        proficiency = WeaponProficiency.SIMPLE,
        weaponGroups = setOf("blades_light", "thrown"),
    )

    val chainShirt = ItemDef.Armor(
        id = "chain_shirt",
        name = "Chain Shirt",
        cost = 100.0,
        weight = 25.0,
        armorBonus = 4,
        maxDex = 4,
        armorCheckPenalty = -2,
        arcaneSpellFailure = 20,
        proficiency = ArmorProficiency.LIGHT,
    )

    val shortsword = ItemDef.Weapon(
        id = "shortsword",
        name = "Shortsword",
        cost = 10.0,
        weight = 2.0,
        damage = "1d6",
        criticalRange = "19-20/x2",
        damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("blades_light"),
    )

    val greatsword = ItemDef.Weapon(
        id = "greatsword",
        name = "Greatsword",
        cost = 50.0,
        weight = 8.0,
        damage = "2d6",
        criticalRange = "19-20/x2",
        damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("blades_heavy"),
    )

    val rapier = ItemDef.Weapon(
        id = "rapier",
        name = "Rapier",
        cost = 20.0,
        weight = 2.0,
        damage = "1d6",
        criticalRange = "18-20/x2",
        damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("blades_light"),
    )

    val quarterstaff = ItemDef.Weapon(
        id = "quarterstaff",
        name = "Quarterstaff",
        cost = 0.0,
        weight = 4.0,
        damage = "1d6/1d6",
        criticalRange = "x2",
        damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.SIMPLE,
        weaponGroups = setOf("double", "monk"),
    )

    val longbow = ItemDef.Weapon(
        id = "longbow",
        name = "Longbow",
        cost = 75.0,
        weight = 3.0,
        damage = "1d8",
        criticalRange = "x3",
        damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.MARTIAL,
        rangeIncrementFeet = 100,
        weaponGroups = setOf("bows"),
    )

    val shortbow = ItemDef.Weapon(
        id = "shortbow",
        name = "Shortbow",
        cost = 30.0,
        weight = 2.0,
        damage = "1d6",
        criticalRange = "x3",
        damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.MARTIAL,
        rangeIncrementFeet = 60,
        weaponGroups = setOf("bows"),
    )

    val sling = ItemDef.Weapon(
        id = "sling",
        name = "Sling",
        cost = 0.0,
        weight = 0.0,
        damage = "1d4",
        criticalRange = "x2",
        damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.SIMPLE,
        rangeIncrementFeet = 50,
        weaponGroups = setOf("thrown"),
    )

    val leatherArmor = ItemDef.Armor(
        id = "leather_armor",
        name = "Leather",
        cost = 10.0,
        weight = 15.0,
        armorBonus = 2,
        maxDex = 6,
        armorCheckPenalty = 0,
        arcaneSpellFailure = 10,
        proficiency = ArmorProficiency.LIGHT,
    )

    val studdedLeather = ItemDef.Armor(
        id = "studded_leather",
        name = "Studded Leather",
        cost = 25.0,
        weight = 20.0,
        armorBonus = 3,
        maxDex = 5,
        armorCheckPenalty = -1,
        arcaneSpellFailure = 15,
        proficiency = ArmorProficiency.LIGHT,
    )

    val chainmail = ItemDef.Armor(
        id = "chainmail",
        name = "Chainmail",
        cost = 150.0,
        weight = 40.0,
        armorBonus = 6,
        maxDex = 2,
        armorCheckPenalty = -5,
        arcaneSpellFailure = 30,
        proficiency = ArmorProficiency.MEDIUM,
    )

    val fullPlate = ItemDef.Armor(
        id = "full_plate",
        name = "Full Plate",
        cost = 1500.0,
        weight = 50.0,
        armorBonus = 9,
        maxDex = 1,
        armorCheckPenalty = -6,
        arcaneSpellFailure = 35,
        proficiency = ArmorProficiency.HEAVY,
    )

    val lightWoodenShield = ItemDef.Armor(
        id = "light_wooden_shield",
        name = "Shield, Light Wooden",
        cost = 3.0,
        weight = 5.0,
        armorBonus = 1,
        maxDex = null,
        armorCheckPenalty = -1,
        arcaneSpellFailure = 5,
        proficiency = ArmorProficiency.SHIELD,
    )

    val towerShield = ItemDef.Armor(
        id = "tower_shield",
        name = "Shield, Tower",
        cost = 30.0,
        weight = 45.0,
        armorBonus = 4,
        maxDex = 2,
        armorCheckPenalty = -10,
        arcaneSpellFailure = 50,
        proficiency = ArmorProficiency.SHIELD,
    )

    val gauntlet = ItemDef.Weapon(
        id = "gauntlet", name = "Gauntlet", cost = 2.0, weight = 1.0,
        damage = "1d3", criticalRange = "x2", damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.SIMPLE,
        weaponGroups = setOf("close"),
    )
    val daggerPunching = ItemDef.Weapon(
        id = "dagger_punching", name = "Dagger, Punching", cost = 2.0, weight = 1.0,
        damage = "1d4", criticalRange = "x3", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.SIMPLE,
        weaponGroups = setOf("close"),
    )
    val gauntletSpiked = ItemDef.Weapon(
        id = "gauntlet_spiked", name = "Gauntlet, Spiked", cost = 5.0, weight = 1.0,
        damage = "1d4", criticalRange = "x2", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.SIMPLE,
        weaponGroups = setOf("close"),
    )
    val maceLight = ItemDef.Weapon(
        id = "mace_light", name = "Mace, Light", cost = 5.0, weight = 4.0,
        damage = "1d6", criticalRange = "x2", damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.SIMPLE,
        weaponGroups = setOf("hammers"),
    )
    val sickle = ItemDef.Weapon(
        id = "sickle", name = "Sickle", cost = 6.0, weight = 2.0,
        damage = "1d6", criticalRange = "x2", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.SIMPLE,
        weaponGroups = setOf("blades_light"),
    )
    val club = ItemDef.Weapon(
        id = "club", name = "Club", cost = 0.0, weight = 3.0,
        damage = "1d6", criticalRange = "x2", damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.SIMPLE, rangeIncrementFeet = 10,
        weaponGroups = setOf("hammers", "thrown"),
    )
    val maceHeavy = ItemDef.Weapon(
        id = "mace_heavy", name = "Mace, Heavy", cost = 12.0, weight = 8.0,
        damage = "1d8", criticalRange = "x2", damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.SIMPLE,
        weaponGroups = setOf("hammers"),
    )
    val morningstar = ItemDef.Weapon(
        id = "morningstar", name = "Morningstar", cost = 8.0, weight = 6.0,
        damage = "1d8", criticalRange = "x2", damageTypes = setOf("bludgeoning", "piercing"),
        proficiency = WeaponProficiency.SIMPLE,
        weaponGroups = setOf("flails"),
    )
    val shortspear = ItemDef.Weapon(
        id = "shortspear", name = "Shortspear", cost = 1.0, weight = 3.0,
        damage = "1d6", criticalRange = "x2", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.SIMPLE, rangeIncrementFeet = 20,
        weaponGroups = setOf("spears", "thrown"),
    )
    val longspear = ItemDef.Weapon(
        id = "longspear", name = "Longspear", cost = 5.0, weight = 9.0,
        damage = "1d8", criticalRange = "x3", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.SIMPLE,
        weaponGroups = setOf("spears"),
    )
    val spear = ItemDef.Weapon(
        id = "spear", name = "Spear", cost = 2.0, weight = 6.0,
        damage = "1d8", criticalRange = "x3", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.SIMPLE, rangeIncrementFeet = 20,
        weaponGroups = setOf("spears", "thrown"),
    )
    val blowgun = ItemDef.Weapon(
        id = "blowgun", name = "Blowgun", cost = 2.0, weight = 1.0,
        damage = "1d2", criticalRange = "x2", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.SIMPLE, rangeIncrementFeet = 20,
        weaponGroups = setOf("thrown"),
    )
    val crossbowHeavy = ItemDef.Weapon(
        id = "crossbow_heavy", name = "Crossbow, Heavy", cost = 50.0, weight = 8.0,
        damage = "1d10", criticalRange = "19-20/x2", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.SIMPLE, rangeIncrementFeet = 120,
        weaponGroups = setOf("crossbows"),
    )
    val crossbowLight = ItemDef.Weapon(
        id = "crossbow_light", name = "Crossbow, Light", cost = 35.0, weight = 4.0,
        damage = "1d8", criticalRange = "19-20/x2", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.SIMPLE, rangeIncrementFeet = 80,
        weaponGroups = setOf("crossbows"),
    )
    val dart = ItemDef.Weapon(
        id = "dart", name = "Dart", cost = 0.5, weight = 0.5,
        damage = "1d4", criticalRange = "x2", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.SIMPLE, rangeIncrementFeet = 20,
        weaponGroups = setOf("thrown"),
    )
    val javelin = ItemDef.Weapon(
        id = "javelin", name = "Javelin", cost = 1.0, weight = 2.0,
        damage = "1d6", criticalRange = "x2", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.SIMPLE, rangeIncrementFeet = 30,
        weaponGroups = setOf("spears", "thrown"),
    )

    val axeThrowing = ItemDef.Weapon(
        id = "axe_throwing", name = "Axe, Throwing", cost = 8.0, weight = 2.0,
        damage = "1d6", criticalRange = "x2", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.MARTIAL, rangeIncrementFeet = 10,
        weaponGroups = setOf("axes", "thrown"),
    )
    val hammerLight = ItemDef.Weapon(
        id = "hammer_light", name = "Hammer, Light", cost = 1.0, weight = 2.0,
        damage = "1d4", criticalRange = "x2", damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.MARTIAL, rangeIncrementFeet = 20,
        weaponGroups = setOf("hammers", "thrown"),
    )
    val handaxe = ItemDef.Weapon(
        id = "handaxe", name = "Handaxe", cost = 6.0, weight = 3.0,
        damage = "1d6", criticalRange = "x3", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("axes"),
    )
    val kukri = ItemDef.Weapon(
        id = "kukri", name = "Kukri", cost = 8.0, weight = 2.0,
        damage = "1d4", criticalRange = "18-20/x2", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("blades_light"),
    )
    val pickLight = ItemDef.Weapon(
        id = "pick_light", name = "Pick, Light", cost = 4.0, weight = 3.0,
        damage = "1d4", criticalRange = "x4", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("axes"),
    )
    val sap = ItemDef.Weapon(
        id = "sap", name = "Sap", cost = 1.0, weight = 2.0,
        damage = "1d6", criticalRange = "x2", damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("close"),
    )
    val starknife = ItemDef.Weapon(
        id = "starknife", name = "Starknife", cost = 24.0, weight = 3.0,
        damage = "1d4", criticalRange = "x3", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.MARTIAL, rangeIncrementFeet = 20,
        weaponGroups = setOf("blades_light", "thrown"),
    )
    val battleaxe = ItemDef.Weapon(
        id = "battleaxe", name = "Battleaxe", cost = 10.0, weight = 6.0,
        damage = "1d8", criticalRange = "x3", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("axes"),
    )
    val flail = ItemDef.Weapon(
        id = "flail", name = "Flail", cost = 8.0, weight = 5.0,
        damage = "1d8", criticalRange = "x2", damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("flails"),
    )
    val pickHeavy = ItemDef.Weapon(
        id = "pick_heavy", name = "Pick, Heavy", cost = 8.0, weight = 6.0,
        damage = "1d6", criticalRange = "x4", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("axes"),
    )
    val scimitar = ItemDef.Weapon(
        id = "scimitar", name = "Scimitar", cost = 15.0, weight = 4.0,
        damage = "1d6", criticalRange = "18-20/x2", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("blades_heavy"),
    )
    val trident = ItemDef.Weapon(
        id = "trident", name = "Trident", cost = 15.0, weight = 4.0,
        damage = "1d8", criticalRange = "x2", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.MARTIAL, rangeIncrementFeet = 10,
        weaponGroups = setOf("spears", "thrown"),
    )
    val warhammer = ItemDef.Weapon(
        id = "warhammer", name = "Warhammer", cost = 12.0, weight = 5.0,
        damage = "1d8", criticalRange = "x3", damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("hammers"),
    )
    val falchion = ItemDef.Weapon(
        id = "falchion", name = "Falchion", cost = 75.0, weight = 8.0,
        damage = "2d4", criticalRange = "18-20/x2", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("blades_heavy"),
    )
    val glaive = ItemDef.Weapon(
        id = "glaive", name = "Glaive", cost = 8.0, weight = 10.0,
        damage = "1d10", criticalRange = "x3", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("polearms"),
    )
    val greataxe = ItemDef.Weapon(
        id = "greataxe", name = "Greataxe", cost = 20.0, weight = 12.0,
        damage = "1d12", criticalRange = "x3", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("axes"),
    )
    val greatclub = ItemDef.Weapon(
        id = "greatclub", name = "Greatclub", cost = 5.0, weight = 8.0,
        damage = "1d10", criticalRange = "x2", damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("hammers"),
    )
    val flailHeavy = ItemDef.Weapon(
        id = "flail_heavy", name = "Flail, Heavy", cost = 15.0, weight = 10.0,
        damage = "1d10", criticalRange = "19-20/x2", damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("flails"),
    )
    val guisarme = ItemDef.Weapon(
        id = "guisarme", name = "Guisarme", cost = 9.0, weight = 12.0,
        damage = "2d4", criticalRange = "x3", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("polearms"),
    )
    val halberd = ItemDef.Weapon(
        id = "halberd", name = "Halberd", cost = 10.0, weight = 12.0,
        damage = "1d10", criticalRange = "x3", damageTypes = setOf("piercing", "slashing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("polearms"),
    )
    val lance = ItemDef.Weapon(
        id = "lance", name = "Lance", cost = 10.0, weight = 10.0,
        damage = "1d8", criticalRange = "x3", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("spears"),
    )
    val ranseur = ItemDef.Weapon(
        id = "ranseur", name = "Ranseur", cost = 10.0, weight = 12.0,
        damage = "2d4", criticalRange = "x3", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("polearms"),
    )
    val scythe = ItemDef.Weapon(
        id = "scythe", name = "Scythe", cost = 18.0, weight = 10.0,
        damage = "2d4", criticalRange = "x4", damageTypes = setOf("piercing", "slashing"),
        proficiency = WeaponProficiency.MARTIAL,
        weaponGroups = setOf("blades_heavy"),
    )
    val longbowComposite = ItemDef.Weapon(
        id = "longbow_composite", name = "Longbow, Composite", cost = 100.0, weight = 3.0,
        damage = "1d8", criticalRange = "x3", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.MARTIAL, rangeIncrementFeet = 110,
        weaponGroups = setOf("bows"),
    )
    val shortbowComposite = ItemDef.Weapon(
        id = "shortbow_composite", name = "Shortbow, Composite", cost = 75.0, weight = 2.0,
        damage = "1d6", criticalRange = "x3", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.MARTIAL, rangeIncrementFeet = 70,
        weaponGroups = setOf("bows"),
    )

    val kama = ItemDef.Weapon(
        id = "kama", name = "Kama", cost = 2.0, weight = 2.0,
        damage = "1d6", criticalRange = "x2", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.EXOTIC,
        weaponGroups = setOf("monk"),
    )
    val nunchaku = ItemDef.Weapon(
        id = "nunchaku", name = "Nunchaku", cost = 2.0, weight = 2.0,
        damage = "1d6", criticalRange = "x2", damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.EXOTIC,
        weaponGroups = setOf("flails", "monk"),
    )
    val sai = ItemDef.Weapon(
        id = "sai", name = "Sai", cost = 1.0, weight = 1.0,
        damage = "1d4", criticalRange = "x2", damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.EXOTIC,
        weaponGroups = setOf("monk"),
    )
    val siangham = ItemDef.Weapon(
        id = "siangham", name = "Siangham", cost = 3.0, weight = 1.0,
        damage = "1d6", criticalRange = "x2", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.EXOTIC,
        weaponGroups = setOf("monk"),
    )
    val swordBastard = ItemDef.Weapon(
        id = "sword_bastard", name = "Sword, Bastard", cost = 35.0, weight = 6.0,
        damage = "1d10", criticalRange = "19-20/x2", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.EXOTIC,
        weaponGroups = setOf("blades_heavy"),
    )
    val waraxeDwarven = ItemDef.Weapon(
        id = "waraxe_dwarven", name = "Waraxe, Dwarven", cost = 30.0, weight = 8.0,
        damage = "1d10", criticalRange = "x3", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.EXOTIC,
        weaponGroups = setOf("axes"),
    )
    val whip = ItemDef.Weapon(
        id = "whip", name = "Whip", cost = 1.0, weight = 2.0,
        damage = "1d3", criticalRange = "x2", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.EXOTIC,
        weaponGroups = setOf("flails"),
    )
    val axeOrcDouble = ItemDef.Weapon(
        id = "axe_orc_double", name = "Axe, Orc Double", cost = 60.0, weight = 15.0,
        damage = "1d8/1d8", criticalRange = "x3", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.EXOTIC,
        weaponGroups = setOf("axes", "double"),
    )
    val chainSpiked = ItemDef.Weapon(
        id = "chain_spiked", name = "Chain, Spiked", cost = 25.0, weight = 10.0,
        damage = "2d4", criticalRange = "x2", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.EXOTIC,
        weaponGroups = setOf("flails"),
    )
    val curveBladeElven = ItemDef.Weapon(
        id = "curve_blade_elven", name = "Curve Blade, Elven", cost = 80.0, weight = 7.0,
        damage = "1d10", criticalRange = "18-20/x2", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.EXOTIC,
        weaponGroups = setOf("blades_heavy"),
    )
    val flailDire = ItemDef.Weapon(
        id = "flail_dire", name = "Flail, Dire", cost = 90.0, weight = 10.0,
        damage = "1d8/1d8", criticalRange = "x2", damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.EXOTIC,
        weaponGroups = setOf("flails", "double"),
    )
    val hammerGnomeHooked = ItemDef.Weapon(
        id = "hammer_gnome_hooked", name = "Hammer, Gnome Hooked", cost = 20.0, weight = 6.0,
        damage = "1d8/1d6", criticalRange = "x3/x4", damageTypes = setOf("bludgeoning", "piercing"),
        proficiency = WeaponProficiency.EXOTIC,
        weaponGroups = setOf("double"),
    )
    val swordTwoBladed = ItemDef.Weapon(
        id = "sword_two_bladed", name = "Sword, Two-Bladed", cost = 100.0, weight = 10.0,
        damage = "1d8/1d8", criticalRange = "19-20/x2", damageTypes = setOf("slashing"),
        proficiency = WeaponProficiency.EXOTIC,
        weaponGroups = setOf("blades_heavy", "double"),
    )
    val urgroshDwarven = ItemDef.Weapon(
        id = "urgrosh_dwarven", name = "Urgrosh, Dwarven", cost = 50.0, weight = 12.0,
        damage = "1d8/1d6", criticalRange = "x3", damageTypes = setOf("piercing", "slashing"),
        proficiency = WeaponProficiency.EXOTIC,
        weaponGroups = setOf("double"),
    )
    val bolas = ItemDef.Weapon(
        id = "bolas", name = "Bolas", cost = 5.0, weight = 2.0,
        damage = "1d4", criticalRange = "x2", damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.EXOTIC, rangeIncrementFeet = 10,
        weaponGroups = setOf("thrown"),
    )
    val crossbowHand = ItemDef.Weapon(
        id = "crossbow_hand", name = "Crossbow, Hand", cost = 100.0, weight = 2.0,
        damage = "1d4", criticalRange = "19-20/x2", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.EXOTIC, rangeIncrementFeet = 30,
        weaponGroups = setOf("crossbows"),
    )
    val crossbowRepeatingHeavy = ItemDef.Weapon(
        id = "crossbow_repeating_heavy", name = "Crossbow, Repeating Heavy", cost = 400.0, weight = 12.0,
        damage = "1d10", criticalRange = "19-20/x2", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.EXOTIC, rangeIncrementFeet = 120,
        weaponGroups = setOf("crossbows"),
    )
    val crossbowRepeatingLight = ItemDef.Weapon(
        id = "crossbow_repeating_light", name = "Crossbow, Repeating Light", cost = 250.0, weight = 6.0,
        damage = "1d8", criticalRange = "19-20/x2", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.EXOTIC, rangeIncrementFeet = 80,
        weaponGroups = setOf("crossbows"),
    )
    val net = ItemDef.Weapon(
        id = "net", name = "Net", cost = 20.0, weight = 6.0,
        damage = "0", criticalRange = "-", damageTypes = emptySet(),
        proficiency = WeaponProficiency.EXOTIC, rangeIncrementFeet = 10,
        weaponGroups = setOf("thrown"),
    )
    val shuriken = ItemDef.Weapon(
        id = "shuriken", name = "Shuriken", cost = 1.0, weight = 0.5,
        damage = "1d2", criticalRange = "x2", damageTypes = setOf("piercing"),
        proficiency = WeaponProficiency.EXOTIC, rangeIncrementFeet = 10,
        weaponGroups = setOf("monk", "thrown"),
    )
    val slingStaffHalfling = ItemDef.Weapon(
        id = "sling_staff_halfling", name = "Sling Staff, Halfling", cost = 20.0, weight = 3.0,
        damage = "1d8", criticalRange = "x3", damageTypes = setOf("bludgeoning"),
        proficiency = WeaponProficiency.EXOTIC, rangeIncrementFeet = 80,
        weaponGroups = setOf("thrown"),
    )

    val paddedArmor = ItemDef.Armor(
        id = "padded_armor", name = "Padded", cost = 5.0, weight = 10.0,
        armorBonus = 1, maxDex = 8, armorCheckPenalty = 0, arcaneSpellFailure = 5,
        proficiency = ArmorProficiency.LIGHT,
    )
    val hideArmor = ItemDef.Armor(
        id = "hide_armor", name = "Hide", cost = 15.0, weight = 25.0,
        armorBonus = 4, maxDex = 4, armorCheckPenalty = -3, arcaneSpellFailure = 20,
        proficiency = ArmorProficiency.MEDIUM,
    )
    val scaleMail = ItemDef.Armor(
        id = "scale_mail", name = "Scale Mail", cost = 50.0, weight = 30.0,
        armorBonus = 5, maxDex = 3, armorCheckPenalty = -4, arcaneSpellFailure = 25,
        proficiency = ArmorProficiency.MEDIUM,
    )
    val splintMail = ItemDef.Armor(
        id = "splint_mail", name = "Splint Mail", cost = 200.0, weight = 45.0,
        armorBonus = 7, maxDex = 0, armorCheckPenalty = -7, arcaneSpellFailure = 40,
        proficiency = ArmorProficiency.HEAVY,
    )
    val bandedMail = ItemDef.Armor(
        id = "banded_mail", name = "Banded Mail", cost = 250.0, weight = 35.0,
        armorBonus = 7, maxDex = 1, armorCheckPenalty = -6, arcaneSpellFailure = 35,
        proficiency = ArmorProficiency.HEAVY,
    )
    val halfPlate = ItemDef.Armor(
        id = "half_plate", name = "Half-Plate", cost = 600.0, weight = 50.0,
        armorBonus = 8, maxDex = 0, armorCheckPenalty = -7, arcaneSpellFailure = 40,
        proficiency = ArmorProficiency.HEAVY,
    )
    val buckler = ItemDef.Armor(
        id = "buckler", name = "Buckler", cost = 5.0, weight = 5.0,
        armorBonus = 1, maxDex = null, armorCheckPenalty = -1, arcaneSpellFailure = 5,
        proficiency = ArmorProficiency.SHIELD,
    )
    val lightSteelShield = ItemDef.Armor(
        id = "light_steel_shield", name = "Shield, Light Steel", cost = 9.0, weight = 6.0,
        armorBonus = 1, maxDex = null, armorCheckPenalty = -1, arcaneSpellFailure = 5,
        proficiency = ArmorProficiency.SHIELD,
    )
    val heavyWoodenShield = ItemDef.Armor(
        id = "heavy_wooden_shield", name = "Shield, Heavy Wooden", cost = 7.0, weight = 10.0,
        armorBonus = 2, maxDex = null, armorCheckPenalty = -2, arcaneSpellFailure = 15,
        proficiency = ArmorProficiency.SHIELD,
    )
    val armorSpikes = ItemDef.Gear(id = "armor_spikes", name = "Armor Spikes", cost = 50.0, weight = 10.0)
    val gauntletLocked = ItemDef.Gear(id = "gauntlet_locked", name = "Gauntlet, Locked", cost = 8.0, weight = 5.0)
    val shieldSpikes = ItemDef.Gear(id = "shield_spikes", name = "Shield Spikes", cost = 10.0, weight = 5.0)

    val backpack = ItemDef.Gear(id = "backpack", name = "Backpack", cost = 2.0, weight = 2.0)
    val barrel = ItemDef.Gear(id = "barrel", name = "Barrel (empty)", cost = 2.0, weight = 30.0)
    val basket = ItemDef.Gear(id = "basket", name = "Basket (empty)", cost = 0.4, weight = 1.0)
    val bedroll = ItemDef.Gear(id = "bedroll", name = "Bedroll", cost = 0.1, weight = 5.0)
    val bell = ItemDef.Gear(id = "bell", name = "Bell", cost = 1.0, weight = 0.0)
    val blanketWinter = ItemDef.Gear(id = "blanket_winter", name = "Blanket, Winter", cost = 0.5, weight = 3.0)
    val blockAndTackle = ItemDef.Gear(id = "block_and_tackle", name = "Block and Tackle", cost = 5.0, weight = 5.0)
    val bottleGlass = ItemDef.Gear(id = "bottle_glass", name = "Bottle, Glass", cost = 2.0, weight = 1.0)
    val bucket = ItemDef.Gear(id = "bucket", name = "Bucket (empty)", cost = 0.5, weight = 2.0)
    val caltrops = ItemDef.Gear(id = "caltrops", name = "Caltrops", cost = 1.0, weight = 2.0)
    val candle = ItemDef.Gear(id = "candle", name = "Candle", cost = 0.01, weight = 0.0)
    val chest = ItemDef.Gear(id = "chest", name = "Chest (empty)", cost = 2.0, weight = 25.0)
    val crowbar = ItemDef.Gear(id = "crowbar", name = "Crowbar", cost = 2.0, weight = 5.0)
    val fishingNet = ItemDef.Gear(id = "fishing_net", name = "Fishing Net, 25 sq. ft.", cost = 4.0, weight = 5.0)
    val flintAndSteel = ItemDef.Gear(id = "flint_and_steel", name = "Flint and Steel", cost = 1.0, weight = 0.0)
    val grapplingHook = ItemDef.Gear(id = "grappling_hook", name = "Grappling Hook", cost = 1.0, weight = 4.0)
    val hourglass = ItemDef.Gear(id = "hourglass", name = "Hourglass", cost = 25.0, weight = 1.0)
    val inkVial = ItemDef.Gear(id = "ink_vial", name = "Ink (1 oz. vial)", cost = 8.0, weight = 0.0)
    val inkpen = ItemDef.Gear(id = "inkpen", name = "Inkpen", cost = 0.1, weight = 0.0)
    val ladder10ft = ItemDef.Gear(id = "ladder_10ft", name = "Ladder, 10-Foot", cost = 0.2, weight = 20.0)
    val lampCommon = ItemDef.Gear(id = "lamp_common", name = "Lamp, Common", cost = 0.1, weight = 1.0)
    val lanternBullseye = ItemDef.Gear(id = "lantern_bullseye", name = "Lantern, Bullseye", cost = 12.0, weight = 3.0)
    val lanternHooded = ItemDef.Gear(id = "lantern_hooded", name = "Lantern, Hooded", cost = 7.0, weight = 2.0)
    val lockSimple = ItemDef.Gear(id = "lock_simple", name = "Lock, Simple", cost = 20.0, weight = 1.0)
    val lockAverage = ItemDef.Gear(id = "lock_average", name = "Lock, Average", cost = 40.0, weight = 1.0)
    val lockGood = ItemDef.Gear(id = "lock_good", name = "Lock, Good", cost = 80.0, weight = 1.0)
    val lockSuperior = ItemDef.Gear(id = "lock_superior", name = "Lock, Superior", cost = 150.0, weight = 1.0)
    val manacles = ItemDef.Gear(id = "manacles", name = "Manacles", cost = 15.0, weight = 2.0)
    val manaclesMasterwork = ItemDef.Gear(id = "manacles_masterwork", name = "Manacles, Masterwork", cost = 50.0, weight = 2.0)
    val mirrorSmallSteel = ItemDef.Gear(id = "mirror_small_steel", name = "Mirror, Small Steel", cost = 10.0, weight = 0.5)
    val oilFlask = ItemDef.Gear(id = "oil_flask", name = "Oil (1-pint flask)", cost = 0.1, weight = 1.0)
    val paper = ItemDef.Gear(id = "paper", name = "Paper (sheet)", cost = 0.4, weight = 0.0)
    val parchment = ItemDef.Gear(id = "parchment", name = "Parchment (sheet)", cost = 0.2, weight = 0.0)
    val minersPick = ItemDef.Gear(id = "miners_pick", name = "Pick, Miner's", cost = 3.0, weight = 10.0)
    val piton = ItemDef.Gear(id = "piton", name = "Piton", cost = 0.1, weight = 0.5)
    val pole10ft = ItemDef.Gear(id = "pole_10ft", name = "Pole, 10-Foot", cost = 0.05, weight = 8.0)
    val potIron = ItemDef.Gear(id = "pot_iron", name = "Pot, Iron", cost = 0.8, weight = 4.0)
    val pouchBelt = ItemDef.Gear(id = "pouch_belt", name = "Pouch, Belt (empty)", cost = 1.0, weight = 0.5)
    val portableRam = ItemDef.Gear(id = "portable_ram", name = "Ram, Portable", cost = 10.0, weight = 20.0)
    val rationsTrail = ItemDef.Gear(id = "rations_trail", name = "Rations, Trail (per day)", cost = 0.5, weight = 1.0)
    val ropeHemp = ItemDef.Gear(id = "rope_hemp", name = "Rope, Hemp (50 ft.)", cost = 1.0, weight = 10.0)
    val ropeSilk = ItemDef.Gear(id = "rope_silk", name = "Rope, Silk (50 ft.)", cost = 10.0, weight = 5.0)
    val sack = ItemDef.Gear(id = "sack", name = "Sack (empty)", cost = 0.1, weight = 0.5)
    val sealingWax = ItemDef.Gear(id = "sealing_wax", name = "Sealing Wax", cost = 1.0, weight = 1.0)
    val sewingNeedle = ItemDef.Gear(id = "sewing_needle", name = "Sewing Needle", cost = 0.5, weight = 0.0)
    val shovel = ItemDef.Gear(id = "shovel", name = "Shovel or Spade", cost = 2.0, weight = 8.0)
    val signalWhistle = ItemDef.Gear(id = "signal_whistle", name = "Signal Whistle", cost = 0.8, weight = 0.0)
    val signetRing = ItemDef.Gear(id = "signet_ring", name = "Signet Ring", cost = 5.0, weight = 0.0)
    val sledge = ItemDef.Gear(id = "sledge", name = "Sledge", cost = 1.0, weight = 10.0)
    val spyglass = ItemDef.Gear(id = "spyglass", name = "Spyglass", cost = 1000.0, weight = 1.0)
    val tent = ItemDef.Gear(id = "tent", name = "Tent", cost = 10.0, weight = 20.0)
    val torch = ItemDef.Gear(id = "torch", name = "Torch", cost = 0.01, weight = 1.0)
    val vialInkOrPotion = ItemDef.Gear(id = "vial_ink_or_potion", name = "Vial, Ink or Potion", cost = 1.0, weight = 0.0)
    val waterClock = ItemDef.Gear(id = "water_clock", name = "Water Clock", cost = 1000.0, weight = 200.0)
    val waterskin = ItemDef.Gear(id = "waterskin", name = "Water Skin", cost = 1.0, weight = 4.0)
    val whetstone = ItemDef.Gear(id = "whetstone", name = "Whetstone", cost = 0.02, weight = 1.0)

    val acidFlask = ItemDef.Gear(id = "acid_flask", name = "Acid (flask)", cost = 10.0, weight = 1.0)
    val alchemistsFire = ItemDef.Gear(id = "alchemists_fire", name = "Alchemist's Fire (flask)", cost = 20.0, weight = 1.0)
    val antitoxin = ItemDef.Gear(id = "antitoxin", name = "Antitoxin (vial)", cost = 50.0, weight = 0.0)
    val everburningTorch = ItemDef.Gear(id = "everburning_torch", name = "Everburning Torch", cost = 110.0, weight = 1.0)
    val holyWater = ItemDef.Gear(id = "holy_water", name = "Holy Water (flask)", cost = 25.0, weight = 1.0)
    val smokestick = ItemDef.Gear(id = "smokestick", name = "Smokestick", cost = 20.0, weight = 0.5)
    val sunrod = ItemDef.Gear(id = "sunrod", name = "Sunrod", cost = 2.0, weight = 1.0)
    val tanglefootBag = ItemDef.Gear(id = "tanglefoot_bag", name = "Tanglefoot Bag", cost = 50.0, weight = 4.0)
    val thunderstone = ItemDef.Gear(id = "thunderstone", name = "Thunderstone", cost = 30.0, weight = 1.0)
    val tinderTwig = ItemDef.Gear(id = "tinder_twig", name = "Tinder Twig", cost = 1.0, weight = 0.0)

    val alchemistsLab = ItemDef.Gear(id = "alchemists_lab", name = "Alchemist's Lab", cost = 200.0, weight = 40.0)
    val artisansTools = ItemDef.Gear(id = "artisans_tools", name = "Artisan's Tools", cost = 5.0, weight = 5.0)
    val artisansToolsMasterwork = ItemDef.Gear(id = "artisans_tools_masterwork", name = "Artisan's Tools, Masterwork", cost = 55.0, weight = 5.0)
    val climbersKit = ItemDef.Gear(id = "climbers_kit", name = "Climber's Kit", cost = 80.0, weight = 5.0)
    val disguiseKit = ItemDef.Gear(id = "disguise_kit", name = "Disguise Kit", cost = 50.0, weight = 8.0)
    val healersKit = ItemDef.Gear(id = "healers_kit", name = "Healer's Kit", cost = 50.0, weight = 1.0)
    val holySymbolWooden = ItemDef.Gear(id = "holy_symbol_wooden", name = "Holy Symbol, Wooden", cost = 1.0, weight = 0.0)
    val holySymbolSilver = ItemDef.Gear(id = "holy_symbol_silver", name = "Holy Symbol, Silver", cost = 25.0, weight = 1.0)
    val magnifyingGlass = ItemDef.Gear(id = "magnifying_glass", name = "Magnifying Glass", cost = 100.0, weight = 0.0)
    val musicalInstrumentCommon = ItemDef.Gear(id = "musical_instrument_common", name = "Musical Instrument, Common", cost = 5.0, weight = 3.0)
    val musicalInstrumentMasterwork = ItemDef.Gear(id = "musical_instrument_masterwork", name = "Musical Instrument, Masterwork", cost = 100.0, weight = 3.0)
    val merchantsScale = ItemDef.Gear(id = "merchants_scale", name = "Scale, Merchant's", cost = 2.0, weight = 1.0)
    val spellComponentPouch = ItemDef.Gear(id = "spell_component_pouch", name = "Spell Component Pouch", cost = 5.0, weight = 2.0)
    val spellbookBlank = ItemDef.Gear(id = "spellbook_blank", name = "Spellbook, Wizard's (blank)", cost = 15.0, weight = 3.0)
    val thievesTools = ItemDef.Gear(id = "thieves_tools", name = "Thieves' Tools", cost = 30.0, weight = 1.0)
    val thievesToolsMasterwork = ItemDef.Gear(id = "thieves_tools_masterwork", name = "Thieves' Tools, Masterwork", cost = 100.0, weight = 2.0)
    val toolMasterwork = ItemDef.Gear(id = "tool_masterwork", name = "Tool, Masterwork", cost = 50.0, weight = 1.0)

    val artisansOutfit = ItemDef.Gear(id = "artisans_outfit", name = "Artisan's Outfit", cost = 1.0, weight = 4.0)
    val clericsVestments = ItemDef.Gear(id = "clerics_vestments", name = "Cleric's Vestments", cost = 5.0, weight = 6.0)
    val coldWeatherOutfit = ItemDef.Gear(id = "cold_weather_outfit", name = "Cold-Weather Outfit", cost = 8.0, weight = 7.0)
    val courtiersOutfit = ItemDef.Gear(id = "courtiers_outfit", name = "Courtier's Outfit", cost = 30.0, weight = 6.0)
    val entertainersOutfit = ItemDef.Gear(id = "entertainers_outfit", name = "Entertainer's Outfit", cost = 3.0, weight = 4.0)
    val explorersOutfit = ItemDef.Gear(id = "explorers_outfit", name = "Explorer's Outfit", cost = 10.0, weight = 8.0)
    val monksOutfit = ItemDef.Gear(id = "monks_outfit", name = "Monk's Outfit", cost = 5.0, weight = 2.0)
    val noblesOutfit = ItemDef.Gear(id = "nobles_outfit", name = "Noble's Outfit", cost = 75.0, weight = 10.0)
    val peasantsOutfit = ItemDef.Gear(id = "peasants_outfit", name = "Peasant's Outfit", cost = 0.1, weight = 2.0)
    val royalOutfit = ItemDef.Gear(id = "royal_outfit", name = "Royal Outfit", cost = 200.0, weight = 15.0)
    val scholarsOutfit = ItemDef.Gear(id = "scholars_outfit", name = "Scholar's Outfit", cost = 5.0, weight = 6.0)
    val travelersOutfit = ItemDef.Gear(id = "travelers_outfit", name = "Traveler's Outfit", cost = 1.0, weight = 5.0)

    val arrows20 = ItemDef.Gear(id = "arrows_20", name = "Arrows (20)", cost = 1.0, weight = 3.0)
    val boltsCrossbow10 = ItemDef.Gear(id = "bolts_crossbow_10", name = "Bolts, Crossbow (10)", cost = 1.0, weight = 1.0)
    val bulletsSling10 = ItemDef.Gear(id = "bullets_sling_10", name = "Bullets, Sling (10)", cost = 0.1, weight = 5.0)
    val dartsBlowgun10 = ItemDef.Gear(id = "darts_blowgun_10", name = "Darts, Blowgun (10)", cost = 0.5, weight = 0.0)

    val bitAndBridle = ItemDef.Gear(id = "bit_and_bridle", name = "Bit and Bridle", cost = 2.0, weight = 1.0)
    val dogGuard = ItemDef.Gear(id = "dog_guard", name = "Dog, Guard", cost = 25.0, weight = 0.0)
    val dogRiding = ItemDef.Gear(id = "dog_riding", name = "Dog, Riding", cost = 150.0, weight = 0.0)
    val donkeyOrMule = ItemDef.Gear(id = "donkey_or_mule", name = "Donkey or Mule", cost = 8.0, weight = 0.0)
    val feedPerDay = ItemDef.Gear(id = "feed_per_day", name = "Feed (per day)", cost = 0.05, weight = 10.0)
    val horseHeavy = ItemDef.Gear(id = "horse_heavy", name = "Horse, Heavy", cost = 200.0, weight = 0.0)
    val horseHeavyCombatTrained = ItemDef.Gear(id = "horse_heavy_combat_trained", name = "Horse, Heavy (Combat Trained)", cost = 300.0, weight = 0.0)
    val horseLight = ItemDef.Gear(id = "horse_light", name = "Horse, Light", cost = 75.0, weight = 0.0)
    val horseLightCombatTrained = ItemDef.Gear(id = "horse_light_combat_trained", name = "Horse, Light (Combat Trained)", cost = 110.0, weight = 0.0)
    val pony = ItemDef.Gear(id = "pony", name = "Pony", cost = 30.0, weight = 0.0)
    val ponyCombatTrained = ItemDef.Gear(id = "pony_combat_trained", name = "Pony (Combat Trained)", cost = 45.0, weight = 0.0)

    val saddleMilitary = ItemDef.Gear(id = "saddle_military", name = "Saddle, Military", cost = 20.0, weight = 30.0)
    val saddlePack = ItemDef.Gear(id = "saddle_pack", name = "Saddle, Pack", cost = 5.0, weight = 15.0)
    val saddleRiding = ItemDef.Gear(id = "saddle_riding", name = "Saddle, Riding", cost = 10.0, weight = 25.0)
    val saddleExoticMilitary = ItemDef.Gear(id = "saddle_exotic_military", name = "Saddle, Exotic Military", cost = 60.0, weight = 40.0)
    val saddleExoticPack = ItemDef.Gear(id = "saddle_exotic_pack", name = "Saddle, Exotic Pack", cost = 15.0, weight = 20.0)
    val saddleExoticRiding = ItemDef.Gear(id = "saddle_exotic_riding", name = "Saddle, Exotic Riding", cost = 30.0, weight = 30.0)
    val saddlebags = ItemDef.Gear(id = "saddlebags", name = "Saddlebags", cost = 4.0, weight = 8.0)
    val bardingMedium = ItemDef.Gear(id = "barding_medium", name = "Barding (Medium Creature)", cost = 0.0, weight = 0.0)
    val bardingLarge = ItemDef.Gear(id = "barding_large", name = "Barding (Large Creature)", cost = 0.0, weight = 0.0)

    val carriage = ItemDef.Gear(id = "carriage", name = "Carriage", cost = 100.0, weight = 600.0)
    val cart = ItemDef.Gear(id = "cart", name = "Cart", cost = 15.0, weight = 200.0)
    val galley = ItemDef.Gear(id = "galley", name = "Galley", cost = 30000.0, weight = 0.0)
    val keelboat = ItemDef.Gear(id = "keelboat", name = "Keelboat", cost = 3000.0, weight = 0.0)
    val longship = ItemDef.Gear(id = "longship", name = "Longship", cost = 10000.0, weight = 0.0)
    val rowboat = ItemDef.Gear(id = "rowboat", name = "Rowboat", cost = 50.0, weight = 100.0)
    val oar = ItemDef.Gear(id = "oar", name = "Oar", cost = 2.0, weight = 10.0)
    val sailingShip = ItemDef.Gear(id = "sailing_ship", name = "Sailing Ship", cost = 10000.0, weight = 0.0)
    val sled = ItemDef.Gear(id = "sled", name = "Sled", cost = 20.0, weight = 300.0)
    val wagon = ItemDef.Gear(id = "wagon", name = "Wagon", cost = 35.0, weight = 400.0)
    val warship = ItemDef.Gear(id = "warship", name = "Warship", cost = 25000.0, weight = 0.0)

    val all: List<ItemDef> = listOf(
        longsword, breastplate, heavySteelShield, dagger, chainShirt,
        shortsword, greatsword, rapier, quarterstaff, longbow, shortbow, sling,
        leatherArmor, studdedLeather, chainmail, fullPlate, lightWoodenShield, towerShield,
        gauntlet, daggerPunching, gauntletSpiked, maceLight, sickle, club, maceHeavy,
        morningstar, shortspear, longspear, spear, blowgun, crossbowHeavy, crossbowLight,
        dart, javelin,
        axeThrowing, hammerLight, handaxe, kukri, pickLight, sap, starknife, battleaxe,
        flail, pickHeavy, scimitar, trident, warhammer, falchion, glaive, greataxe,
        greatclub, flailHeavy, guisarme, halberd, lance, ranseur, scythe,
        longbowComposite, shortbowComposite,
        kama, nunchaku, sai, siangham, swordBastard, waraxeDwarven, whip, axeOrcDouble,
        chainSpiked, curveBladeElven, flailDire, hammerGnomeHooked, swordTwoBladed,
        urgroshDwarven, bolas, crossbowHand, crossbowRepeatingHeavy, crossbowRepeatingLight,
        net, shuriken, slingStaffHalfling,
        paddedArmor, hideArmor, scaleMail, splintMail, bandedMail, halfPlate,
        buckler, lightSteelShield, heavyWoodenShield, armorSpikes, gauntletLocked, shieldSpikes,
        backpack, barrel, basket, bedroll, bell, blanketWinter, blockAndTackle, bottleGlass,
        bucket, caltrops, candle, chest, crowbar, fishingNet, flintAndSteel, grapplingHook,
        hourglass, inkVial, inkpen, ladder10ft, lampCommon, lanternBullseye, lanternHooded,
        lockSimple, lockAverage, lockGood, lockSuperior, manacles, manaclesMasterwork,
        mirrorSmallSteel, oilFlask, paper, parchment, minersPick, piton, pole10ft, potIron,
        pouchBelt, portableRam, rationsTrail, ropeHemp, ropeSilk, sack, sealingWax, sewingNeedle,
        shovel, signalWhistle, signetRing, sledge, spyglass, tent, torch, vialInkOrPotion,
        waterClock, waterskin, whetstone,
        acidFlask, alchemistsFire, antitoxin, everburningTorch, holyWater, smokestick, sunrod,
        tanglefootBag, thunderstone, tinderTwig,
        alchemistsLab, artisansTools, artisansToolsMasterwork, climbersKit, disguiseKit,
        healersKit, holySymbolWooden, holySymbolSilver, magnifyingGlass, musicalInstrumentCommon,
        musicalInstrumentMasterwork, merchantsScale, spellComponentPouch, spellbookBlank,
        thievesTools, thievesToolsMasterwork, toolMasterwork,
        artisansOutfit, clericsVestments, coldWeatherOutfit, courtiersOutfit, entertainersOutfit,
        explorersOutfit, monksOutfit, noblesOutfit, peasantsOutfit, royalOutfit, scholarsOutfit,
        travelersOutfit,
        arrows20, boltsCrossbow10, bulletsSling10, dartsBlowgun10,
        bitAndBridle, dogGuard, dogRiding, donkeyOrMule, feedPerDay, horseHeavy,
        horseHeavyCombatTrained, horseLight, horseLightCombatTrained, pony, ponyCombatTrained,
        saddleMilitary, saddlePack, saddleRiding, saddleExoticMilitary, saddleExoticPack,
        saddleExoticRiding, saddlebags, bardingMedium, bardingLarge,
        carriage, cart, galley, keelboat, longship, rowboat, oar, sailingShip, sled, wagon, warship,
    )
}

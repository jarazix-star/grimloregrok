package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 5, "Wondrous Items" - Eyes Slot section (pages
 * 224-227). Core Rulebook's own WONDROUS library already includes 5 of this section's names
 * (Eyes of Charming, Eyes of Doom, Eyes of the Eagle, Goggles of Minute Seeing, Goggles of Night) -
 * confirmed as exact-name matches against the extracted headers and skipped, leaving 26 new items.
 */
object UltimateEquipmentEyesItems {

    val annihilationSpectacles = MagicItemDef(
        id = "ue_annihilation_spectacles", name = "Annihilation Spectacles", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 25000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, disintegrate, creator must be a transmuter",
        description = "A transmuter wearer can spontaneously convert any prepared wizard transmutation spell into another transmutation spell she knows of the same level or lower; once per day she can instead spontaneously cast disintegrate in place of a prepared 6th-level-or-higher transmutation spell, even if she doesn't know it.",
    )
    val arachnidGoggles = MagicItemDef(
        id = "ue_arachnid_goggles", name = "Arachnid Goggles", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 15000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, countless eyes (Ultimate Magic)",
        description = "Grants all-around vision.",
    )
    val blindMansFold = MagicItemDef(
        id = "ue_blind_mans_fold", name = "Blind Man's Fold", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate transmutation", price = 12000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, Improved Blind-Fight, darkness",
        description = "Fully blinds the wearer to normal vision but grants the effects of Improved Blind-Fight; a creature that can't see normally to begin with gains no benefit.",
    )
    val darklandsGoggles = MagicItemDef(
        id = "ue_darklands_goggles", name = "Darklands Goggles", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate transmutation", price = 20000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, darkvision, terrain bond (Ultimate Magic)",
        description = "Grants darkvision 120 feet and a +4 competence bonus on Perception checks and on Survival checks to track while underground.",
    )
    val deathwatchEyes = MagicItemDef(
        id = "ue_deathwatch_eyes", name = "Deathwatch Eyes", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint necromancy", price = 2000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, deathwatch",
        description = "Grants the constant effect of deathwatch.",
    )
    val eyesOfEyebite = MagicItemDef(
        id = "ue_eyes_of_eyebite", name = "Eyes of Eyebite", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate necromancy", price = 30000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, eyebite",
        description = "Lets the wearer use eyebite up to 11 times per day on command (not necessarily consecutively), one target per use as a standard action; removing the glasses immediately ends any active eyebite effects.",
    )
    val eyesOfKeenSight = MagicItemDef(
        id = "ue_eyes_of_keen_sight", name = "Eyes of Keen Sight", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint transmutation", price = 6000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, keen senses (Advanced Player's Guide)",
        description = "Grants a +2 competence bonus on Perception checks and low-light vision (or doubles the wearer's existing low-light vision range).",
    )
    val eyesOfTheDragon = MagicItemDef(
        id = "ue_eyes_of_the_dragon", name = "Eyes of the Dragon", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong transmutation", price = 110000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, form of the dragon III",
        description = "Grants darkvision 120 feet, blindsense 60 feet, and sight four times as effective as a human's in dim light (twice as effective in normal light).",
    )
    val eyesOfTheOwl = MagicItemDef(
        id = "ue_eyes_of_the_owl", name = "Eyes of the Owl", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 4000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, beast shape I",
        description = "Grants low-light vision.",
    )
    val gogglesOfBrilliantLight = MagicItemDef(
        id = "ue_goggles_of_brilliant_light", name = "Goggles of Brilliant Light", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint evocation", price = 8800.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, light, scorching ray",
        description = "Twice per day on command, emits bright light to 30 feet, blinding creatures in the area for 1 hour (DC 13 Fortitude negates); also grants the wearer a +2 resistance bonus on saves against visual effects.",
    )
    val gogglesOfElvenkind = MagicItemDef(
        id = "ue_goggles_of_elvenkind", name = "Goggles of Elvenkind", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint divination", price = 8500.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, beast shape II, guidance, creator must be an elf",
        description = "Grants low-light vision (or doubles the wearer's existing range) and a +5 competence bonus on Spellcraft checks to identify magic auras and items.",
    )
    val inquisitorsMonocle = MagicItemDef(
        id = "ue_inquisitors_monocle", name = "Inquisitor's Monocle", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint enchantment", price = 6800.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, zone of truth",
        description = "Twice per day on command, creates a zone of truth; also grants a +5 competence bonus on Sense Motive checks. Occupies the entire eyes slot despite covering only one eye.",
    )
    val kinsightGoggles = MagicItemDef(
        id = "ue_kinsight_goggles", name = "Kinsight Goggles", category = MagicItemCategory.WONDROUS,
        casterLevel = 2, auraSchool = "faint divination", price = 7500.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, share senses (Advanced Player's Guide)",
        description = "Two linked crystal monocles that can be worn together (offering only minor magnification) or separated and worn by two different people within 500 feet of each other; each wearer can speak a command word to see through the other lens.",
    )
    val lensesOfDetection = MagicItemDef(
        id = "ue_lenses_of_detection", name = "Lenses of Detection", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate divination", price = 3500.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, true seeing",
        description = "Grants a +5 competence bonus on Perception checks and a +5 competence bonus on Survival checks made while tracking.",
    )
    val lensesOfFigmentPiercing = MagicItemDef(
        id = "ue_lenses_of_figment_piercing", name = "Lenses of Figment Piercing", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint divination", price = 12000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, see invisibility",
        description = "The first time the wearer sees a figment-subschool illusion with a visual element that allows a save, she can immediately attempt that save to recognize it as illusory; if she fails and later interacts with it in a way that would normally allow a disbelieve save, she gains a +4 competence bonus on that save.",
    )
    val mindmastersEyes = MagicItemDef(
        id = "ue_mindmasters_eyes", name = "Mindmaster's Eyes", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "strong enchantment", price = 95000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, charm monster, dominate person",
        description = "On command, lets the wearer use charm monster (DC 19 Will negates); once per day she can instead use dominate person (DC 20 Will negates).",
    )
    val monocleOfTheInvestigator = MagicItemDef(
        id = "ue_monocle_of_the_investigator", name = "Monocle of the Investigator", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate divination", price = 66000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, legend lore, vision",
        description = "Once per day, lets the wearer gaze at a 10-foot-by-10-foot area for a full minute (uninterrupted) to see exactly what happened there over the past 24 hours in vivid, memorable visual detail; it shows only what could be seen, not heard. Occupies the entire eyes slot.",
    )
    val piratesEyePatch = MagicItemDef(
        id = "ue_pirates_eye_patch", name = "Pirate's Eye Patch", category = MagicItemCategory.WONDROUS,
        casterLevel = 2, auraSchool = "faint transmutation", price = 2600.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, expeditious retreat, touch of the sea",
        description = "Grants a +2 competence bonus on Swim and Climb checks; once per day on command the wearer can gain the effect of touch of the sea (Advanced Player's Guide) or expeditious retreat, her choice.",
    )
    val rainbowLenses = MagicItemDef(
        id = "ue_rainbow_lenses", name = "Rainbow Lenses", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong enchantment", price = 21000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, color spray, hypnotic pattern, rainbow pattern",
        description = "Reduces the wearer's vision to grayscale (as darkvision); once per day each she can use color spray, hypnotic pattern, and rainbow pattern.",
    )
    val seaTyrantsPatch = MagicItemDef(
        id = "ue_sea_tyrants_patch", name = "Sea Tyrant's Patch", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong enchantment", price = 70000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, mass charm monster, touch of the sea, water breathing",
        description = "Grants the constant effects of touch of the sea (Advanced Player's Guide) and water breathing; once per day on command the wearer can use mass charm monster.",
    )
    val sniperGoggles = MagicItemDef(
        id = "ue_sniper_goggles", name = "Sniper Goggles", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint divination", price = 20000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, true strike",
        description = "Lets the wearer make ranged sneak attacks at any distance instead of the normal 30-foot limit, and grants a +2 circumstance bonus per sneak attack damage die on ranged sneak attacks made within 30 feet.",
    )
    val sniperGogglesGreater = MagicItemDef(
        id = "ue_sniper_goggles_greater", name = "Sniper Goggles, Greater", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate divination", price = 50000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, true strike",
        description = "As sniper goggles, but the +2 circumstance bonus per sneak attack damage die applies at any range, not just within 30 feet.",
    )
    val spectaclesOfUnderstanding = MagicItemDef(
        id = "ue_spectacles_of_understanding", name = "Spectacles of Understanding", category = MagicItemCategory.WONDROUS,
        casterLevel = 2, auraSchool = "faint divination", price = 3000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, comprehend languages",
        description = "Converts any written language to one the wearer knows, as comprehend languages; also grants a +5 bonus on Linguistics checks to identify forgeries, usable untrained.",
    )
    val swordmastersBlindfold = MagicItemDef(
        id = "ue_swordmasters_blindfold", name = "Swordmaster's Blindfold", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 80000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, blindness, locate weakness",
        description = "Blinds the wearer but grants blindsight out to her melee weapon's reach (or 5 feet if unarmed), plus the constant effect of locate weakness (Ultimate Combat) while making melee attacks.",
    )
    val treasureHuntersGoggles = MagicItemDef(
        id = "ue_treasure_hunters_goggles", name = "Treasure Hunter's Goggles", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint divination", price = 6400.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, detect secret doors, identify, locate object",
        description = "Grants at-will detect secret doors (though not how to open them); once per day on command, locate object limited to detecting caches of 100 or more coins in a small container; three times per day, identify.",
    )
    val truesightGoggles = MagicItemDef(
        id = "ue_truesight_goggles", name = "Truesight Goggles", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "strong divination", price = 184800.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, analyze dweomer, true seeing",
        description = "Grants continuous true seeing; once per day on command the wearer can use analyze dweomer.",
    )

    val all: List<MagicItemDef> = listOf(
        annihilationSpectacles, arachnidGoggles, blindMansFold, darklandsGoggles, deathwatchEyes,
        eyesOfEyebite, eyesOfKeenSight, eyesOfTheDragon, eyesOfTheOwl, gogglesOfBrilliantLight,
        gogglesOfElvenkind, inquisitorsMonocle, kinsightGoggles, lensesOfDetection,
        lensesOfFigmentPiercing, mindmastersEyes, monocleOfTheInvestigator, piratesEyePatch,
        rainbowLenses, seaTyrantsPatch, sniperGoggles, sniperGogglesGreater,
        spectaclesOfUnderstanding, swordmastersBlindfold, treasureHuntersGoggles, truesightGoggles,
    )
}

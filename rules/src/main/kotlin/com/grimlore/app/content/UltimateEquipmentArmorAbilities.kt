package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 3 "Armor Special Abilities" (pages 114-123) - the
 * armor/shield special abilities not already in Core (23 of the 58 named abilities on this
 * section's tables are exact Core reprints - Animated, Arrow Catching, Arrow Deflection,
 * Bashing, Blinding, the three Energy Resistance tiers, Etherealness, Fortification, Ghost
 * Touch, Glamered, Invulnerability, Reflecting, the three Shadow tiers, the three Slick tiers,
 * Undead Controlling, and Wild - skipped here). Reference-only, like the vast majority of
 * Core's own magic item library (only a curated starter set gets real `modifiers`): each entry
 * is a compact paraphrase of the book's mechanical text, verified against the source PDF, not
 * a StatModifier translation. "Expeditious" (+4,000 gp, faint transmutation, CL 5th) is excluded
 * outright: its description text sits in a page-layout position this extraction pass couldn't
 * reliably recover, and guessing at Pathfinder ability text from memory isn't this project's
 * practice.
 */
object UltimateEquipmentArmorAbilities {
    val adhesive = MagicItemDef(
        id = "ue_adhesive", name = "Adhesive", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 7000.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, bull's strength, spider climb",
        description = "On command, wearer's hands and feet become sticky, granting a climb speed of 20 ft. and a +2 enhancement bonus on disarm/grapple/reposition/steal/trip maneuvers made with a natural weapon or unarmed strike, usable 10 rounds/day in 1-round intervals.",
    )
    val balanced = MagicItemDef(
        id = "ue_balanced", name = "Balanced", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 5, auraSchool = "faint transmutation", bonusEquivalent = 1, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, cat's grace",
        description = "Light or medium armor only. Wearer gains +4 CMD against overrun/trip and +4 on Acrobatics checks to keep balance; dropping prone becomes a move action instead of free.",
    )
    val benevolent = MagicItemDef(
        id = "ue_benevolent", name = "Benevolent", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 5, auraSchool = "faint enchantment", bonusEquivalent = 1, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, aid",
        description = "When the wearer uses aid another to grant an ally a bonus to AC, the armor's enhancement bonus is also added to that ally's AC.",
    )
    val bitter = MagicItemDef(
        id = "ue_bitter", name = "Bitter", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 5, auraSchool = "faint transmutation", bonusEquivalent = 1, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, stinking cloud",
        description = "Creatures that grapple the wearer with a bite (or swallow the wearer whole) must succeed at a DC 14 Fortitude save or the grapple immediately ends (or, if swallowed, the wearer becomes nauseated each round instead); a poison effect.",
    )
    val bolstering = MagicItemDef(
        id = "ue_bolstering", name = "Bolstering", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 5, auraSchool = "faint enchantment", bonusEquivalent = 1, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, heroism",
        description = "Medium/heavy armor and light/heavy/tower shields only (not light armor or bucklers). Damaging a creature in melee or at range grants the wearer a +2 competence bonus on saves against that creature's abilities until the wearer's next turn.",
    )
    val brawling = MagicItemDef(
        id = "ue_brawling", name = "Brawling", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 5, auraSchool = "faint transmutation", bonusEquivalent = 3, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, bull's strength",
        description = "Light armor only. Wearer gets +2 on unarmed attack and damage rolls (including grapple CMB) and unarmed strikes count as magic for bypassing DR; does not apply to natural weapons.",
    )
    val champion = MagicItemDef(
        id = "ue_champion", name = "Champion", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 5, auraSchool = "faint abjuration", bonusEquivalent = 1, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, protection from evil",
        description = "Only functions for good creatures with a challenge or smite evil ability (paladins, half-celestials, etc.): grants a +2 sacred bonus to AC against the chosen opponent.",
    )
    val clangorous = MagicItemDef(
        id = "ue_clangorous", name = "Clangorous", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 7, auraSchool = "moderate evocation", bonusEquivalent = 1, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, deafness, sound burst",
        description = "As an immediate action when hit, creates a thunderstone-like deafening bang centered on the attacker (or a sound burst if the hit was a critical); never affects the wearer.",
    )
    val creeping = MagicItemDef(
        id = "ue_creeping", name = "Creeping", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 7, auraSchool = "moderate illusion and transmutation", price = 5000.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, cat's grace, invisibility",
        description = "Armor check penalty doesn't apply to Stealth; once per day the wearer can grant themselves a Stealth bonus equal to the armor's enhancement bonus for 1 minute.",
    )
    val dastard = MagicItemDef(
        id = "ue_dastard", name = "Dastard", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 5, auraSchool = "faint abjuration", bonusEquivalent = 1, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, protection from good",
        description = "Only functions for evil creatures with a challenge or smite good ability (antipaladins, half-fiends, etc.): grants a +2 profane bonus to AC against the chosen opponent.",
    )
    val deathless = MagicItemDef(
        id = "ue_deathless", name = "Deathless", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 7, auraSchool = "moderate abjuration", bonusEquivalent = 1, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, death ward",
        description = "Armor only, not shields. Absorbs the first 10 points of positive or negative energy damage per attack, and gives a 25% chance to ignore negative levels from any source; doesn't block healing.",
    )
    val defiant = MagicItemDef(
        id = "ue_defiant", name = "Defiant", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 8, auraSchool = "moderate conjuration", bonusEquivalent = 1, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, summon monster I",
        description = "Against a randomly determined designated foe type (as the bane weapon ability), the item's enhancement bonus to AC is +2 better and it grants DR 2/-.",
    )
    val delving = MagicItemDef(
        id = "ue_delving", name = "Delving", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 5, auraSchool = "faint transmutation", price = 10000.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, soften earth and stone",
        description = "Grants a burrow speed of 10 ft. through any soil (not solid stone, and doesn't grant the ability to breathe underground); +4 on saves against landslides, avalanches, and tunnel collapses.",
    )
    val determination = MagicItemDef(
        id = "ue_determination", name = "Determination", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 10, auraSchool = "moderate conjuration", price = 30000.0, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, breath of life",
        description = "Once per day, when the wearer drops to 0 or fewer hit points, the item automatically casts breath of life on them.",
    )
    val grinding = MagicItemDef(
        id = "ue_grinding", name = "Grinding", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 5, auraSchool = "faint transmutation", bonusEquivalent = 1, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, keen edge",
        description = "Any creature that succeeds at a grapple combat maneuver check against the wearer takes damage equal to the item's enhancement bonus per success; counts as armor spikes for attacks on the wearer's turn.",
    )
    val harmonizing = MagicItemDef(
        id = "ue_harmonizing", name = "Harmonizing", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 7, auraSchool = "moderate illusion", price = 15000.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, major image or bardic performance",
        description = "Grants a +5 competence bonus on Perform checks but a -5 penalty on Stealth checks (the wearer can only be silent by taking no physical actions), and gives vulnerability to sonic damage (+50%); extends the duration of the wearer's audible bardic performance effects while worn.",
    )
    val hosteling = MagicItemDef(
        id = "ue_hosteling", name = "Hosteling", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 7500.0, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, secret chest",
        description = "On command, magically stores a bonded animal (animal companion, familiar, or mount up to a size limited by the armor type) as an inert symbol on the armor; the stored animal sleeps and provides no benefits.",
    )
    val impervious = MagicItemDef(
        id = "ue_impervious", name = "Impervious", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 7, auraSchool = "moderate transmutation", bonusEquivalent = 1, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, fabricate, make whole",
        description = "Gains double its enhancement bonus to hardness and hit points, break DC increases by double the enhancement bonus, and it grants a save bonus equal to its enhancement bonus against effects that directly target the item (such as a rust monster's rust ability).",
    )
    val jousting = MagicItemDef(
        id = "ue_jousting", name = "Jousting", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 5, auraSchool = "faint transmutation", price = 3750.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, creator must have 5 ranks in Ride",
        description = "Grants the wearer a +5 competence bonus on Ride checks.",
    )
    val martyring = MagicItemDef(
        id = "ue_martyring", name = "Martyring", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 18000.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, mass cure light wounds",
        description = "Once per day as an immediate action, when an enemy confirms a critical hit against the wearer, the wearer can heal up to 9 allies within 30 ft. as mass cure light wounds (1d8+9 each); can't be combined with abilities that reduce or negate critical hits.",
    )
    val merging = MagicItemDef(
        id = "ue_merging", name = "Merging", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 10, auraSchool = "moderate transmutation", bonusEquivalent = 2, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, versatile weapon (Advanced Player's Guide)",
        description = "Can meld with a held one-handed or light weapon (command word); while merged, each round the wearer chooses to attack with the weapon (at -2 with a light shield or -4 with a heavy shield) or defend with the shield, but not both.",
    )
    val mirrored = MagicItemDef(
        id = "ue_mirrored", name = "Mirrored", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 8, auraSchool = "moderate abjuration", bonusEquivalent = 1, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, spell turning",
        description = "Metallic armor/shields only. Wearer can avert their eyes against gaze attacks to roll the miss chance twice (taking the better result) while still dealing sneak attack damage through that concealment; also adds its enhancement bonus to the wearer's touch AC against rays.",
    )
    val poisonResistant = MagicItemDef(
        id = "ue_poison_resistant", name = "Poison-Resistant", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 2250.0, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, neutralize poison",
        description = "Grants the wearer a +3 resistance bonus on saving throws against poison.",
    )
    val putrid = MagicItemDef(
        id = "ue_putrid", name = "Putrid", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 5, auraSchool = "faint conjuration", price = 10000.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, stinking cloud",
        description = "Emits a stench: living creatures within 10 ft. must succeed at a DC 14 Fortitude save or be sickened for 5 rounds (a poison effect; each creature can only be affected once per 24 hours); the wearer is immune to their own stench.",
    )
    val radiant = MagicItemDef(
        id = "ue_radiant", name = "Radiant", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 6, auraSchool = "moderate evocation", price = 7500.0, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, daylight",
        description = "Shines like a torch when worn (suppressible on command); once per day the wearer can brighten it to the strength of a daylight spell for 1 hour or until dismissed.",
    )
    val rallying = MagicItemDef(
        id = "ue_rallying", name = "Rallying", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 5, auraSchool = "faint abjuration", price = 5000.0, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, remove fear",
        description = "Allies within 30 ft. of the wearer gain a +4 morale bonus on saves against fear (+6 if the wearer has an ability that grants a morale bonus against fear, such as aura of courage).",
    )
    val ramming = MagicItemDef(
        id = "ue_ramming", name = "Ramming", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 5, auraSchool = "faint evocation", bonusEquivalent = 1, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, force punch (Ultimate Magic)",
        description = "Shields capable of a shield bash only. On a charging shield bash, the shield's enhancement bonus applies to the attack and damage rolls; on a hit, the wielder may make a swift-action bull rush adding the charge bonus and the shield's enhancement bonus.",
    )
    val righteous = MagicItemDef(
        id = "ue_righteous", name = "Righteous", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 27000.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, righteous might",
        description = "Once per day on command, grants the wearer the effect of righteous might (good-aligned) for 10 rounds; bestows a permanent negative level (removable only by taking the armor off) on any evil creature that wears it.",
    )
    val spellStoringArmor = MagicItemDef(
        id = "ue_spell_storing_armor", name = "Spell Storing (Armor)", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 12, auraSchool = "strong evocation", bonusEquivalent = 1, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, creator must be a caster of at least 12th level",
        description = "Stores a single touch spell of up to 3rd level; when a creature hits the wearer with a melee or melee touch attack, the wearer may have the armor cast the stored spell on that creature as an immediate action.",
    )
    val stanching = MagicItemDef(
        id = "ue_stanching", name = "Stanching", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 7, auraSchool = "moderate transmutation", bonusEquivalent = 1, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, stabilize, cure critical wounds or lesser restoration",
        description = "Reduces hit point damage, ability damage, or ability drain from bleed effects by an amount equal to its enhancement bonus; adds the enhancement bonus to Constitution checks to become stable.",
    )
    val titanic = MagicItemDef(
        id = "ue_titanic", name = "Titanic", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 7, auraSchool = "moderate transmutation", bonusEquivalent = 3, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, enlarge person",
        description = "Wearer counts as one size category larger for size-dependent special attacks (swallow whole, trample, etc.); once per day can enlarge person self for 1 minute; once per minute can add the armor's enhancement bonus to a single Strength check, CMB check, or CMD.",
    )
    val unbound = MagicItemDef(
        id = "ue_unbound", name = "Unbound", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 27000.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, righteous might, creator must be chaotic",
        description = "As righteous, but the wearer instead gains DR 5/lawful (chaotic-aligned) and the permanent negative level applies to lawful creatures who wear it.",
    )
    val unrighteous = MagicItemDef(
        id = "ue_unrighteous", name = "Unrighteous", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 27000.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, righteous might",
        description = "As righteous, but evil-aligned (negative energy) and the permanent negative level applies to good creatures who wear it.",
    )
    val vigilant = MagicItemDef(
        id = "ue_vigilant", name = "Vigilant", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 27000.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, righteous might, creator must be lawful",
        description = "As righteous, but the wearer instead gains DR 5/chaotic (lawful-aligned) and the permanent negative level applies to chaotic creatures who wear it.",
    )
    val warding = MagicItemDef(
        id = "ue_warding", name = "Warding", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 12, auraSchool = "strong abjuration", bonusEquivalent = 1, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, atonement",
        description = "Once per day as an immediate action, ends all active challenge, judgment, and smite abilities targeting the wearer; as a swift action the wearer can expend one of their own challenge/judgment/smite abilities to refresh this.",
    )
    val wyrmsbreath = MagicItemDef(
        id = "ue_wyrmsbreath", name = "Wyrmsbreath", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 5, auraSchool = "faint evocation", price = 5000.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, burning hands",
        description = "Keyed to one energy type (acid, cold, electricity, or fire); gains 1 charge per 5 points of that energy type's damage the wearer takes (max 5). On command, expends 1-5 charges for a 15-ft. cone breath dealing 1d4 damage per charge (Reflex DC 11 half).",
    )

    val all: List<MagicItemDef> = listOf(
        adhesive, balanced, benevolent, bitter, bolstering, brawling, champion, clangorous,
        creeping, dastard, deathless, defiant, delving, determination, grinding, harmonizing,
        hosteling, impervious, jousting, martyring, merging, mirrored, poisonResistant, putrid,
        radiant, rallying, ramming, righteous, spellStoringArmor, stanching, titanic, unbound,
        unrighteous, vigilant, warding, wyrmsbreath,
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 5, "Wondrous Items" - Chest Slot section (pages
 * 220-223). Core Rulebook's own WONDROUS library already includes 3 of this section's names
 * (Mantle of Faith, Mantle of Spell Resistance, Vest of Escape) - confirmed as exact-name matches
 * against the extracted headers and skipped, leaving 25 new chest items.
 */
object UltimateEquipmentChestItems {

    val allToolsVest = MagicItemDef(
        id = "ue_all_tools_vest", name = "All Tools Vest", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint conjuration", price = 1800.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, summon instrument",
        description = "Once per day as a standard action, on command, produces the standard tools for any one Craft skill (in its pockets or nearby if too large); they vanish after 24 hours or when another creature touches them.",
    )
    val bandagesOfRapidRecovery = MagicItemDef(
        id = "ue_bandages_of_rapid_recovery", name = "Bandages of Rapid Recovery", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint conjuration", price = 200.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, cure light wounds, lesser restoration, stabilize",
        description = "A wrapped creature heals from wounds and ability damage each day as if under complete bed rest regardless of activity; actually resting or receiving long-term care while wrapped grants a +4 bonus to effective level/HD for that day's healing. Destroyed when removed or once the wearer fully recovers.",
    )
    val baneBaldric = MagicItemDef(
        id = "ue_bane_baldric", name = "Bane Baldric", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate conjuration", price = 10000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, summon monster I, creator must be an inquisitor",
        description = "An inquisitor wearer treats her level as 5 higher for her bane and greater bane abilities; a non-inquisitor instead gains a 5th-level inquisitor's bane ability, usable only with a light or one-handed melee weapon attuned to the baldric by hanging it there for 24 hours (attuning a new weapon ends the prior attunement).",
    )
    val cacklingHagsBlouse = MagicItemDef(
        id = "ue_cackling_hags_blouse", name = "Cackling Hag's Blouse", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint enchantment", price = 6000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, hideous laughter or the cackle hex, creator must have 5 ranks in Intimidate",
        description = "Grants a +2 competence bonus on Intimidate; a witch wearer gains the cackle hex, or if she already has it, can use cackle as a swift action instead of a move action twice per day.",
    )
    val deadshotVest = MagicItemDef(
        id = "ue_deadshot_vest", name = "Deadshot Vest", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint necromancy", price = 6000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, death knell, true strike",
        description = "Reduces the grit cost of a gunslinger's deadeye deed by 1 (minimum 1); once per day, reducing a creature to 0 or fewer hit points with a firearm lets the wearer use death knell against it as a swift action without touching it (her firearm's range-increment penalty also applies to the death knell's save DC).",
    )
    val endlessBandolier = MagicItemDef(
        id = "ue_endless_bandolier", name = "Endless Bandolier", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 1500.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, secret chest",
        description = "Its loops hold up to 60 alchemical cartridges despite looking sized for 20; its six pockets are extradimensional spaces (four small ones each holding a one-handed firearm, 1 lb. of ammunition, a powder horn, or similar; two large ones holding a two-handed firearm or similar), drawable as easily as from an ordinary holster, with the bandolier's own weight never changing.",
    )
    val mantleOfImmortality = MagicItemDef(
        id = "ue_mantle_of_immortality", name = "Mantle of Immortality", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong transmutation", price = 50000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, greater age resistance",
        description = "Removes the Strength/Dexterity/Constitution penalties of middle age or older; removing the mantle restores the penalties and forces a DC 20 Fortitude save or 24 hours of exhaustion from the sudden weight of years (re-donning removes the age penalties again but not the exhaustion, which must pass naturally or be cured).",
    )
    val mercifulBaldric = MagicItemDef(
        id = "ue_merciful_baldric", name = "Merciful Baldric", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate conjuration", price = 60000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, Extra Mercy, remove disease, remove curse, creator must be lawful good",
        description = "Once per day, a paladin wearer can add three mercies of her level or lower that she doesn't know to her available mercies for 24 hours; using one of these mercies to remove a curse, disease, or poison condition actually cures the underlying affliction rather than just suppressing it.",
    )
    val poisonersJacketLesser = MagicItemDef(
        id = "ue_poisoners_jacket_lesser", name = "Poisoner's Jacket, Lesser", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration and necromancy", price = 12000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, minor creation, poison",
        description = "Three times per day, creates a vial of any Core Rulebook poison costing 300 gp or less (appearing as murky amber fluid), which goes inert after 1 hour.",
    )
    val poisonersJacketGreater = MagicItemDef(
        id = "ue_poisoners_jacket_greater", name = "Poisoner's Jacket, Greater", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong conjuration and necromancy", price = 58000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, major creation, poison",
        description = "As the lesser poisoner's jacket, but once per day it can instead create any Core Rulebook poison costing up to 4,000 gp (appearing as murky lime fluid), also going inert after 1 hour.",
    )
    val prophetsPectoral = MagicItemDef(
        id = "ue_prophets_pectoral", name = "Prophet's Pectoral", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint divination", price = 6000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, divination, guidance",
        description = "Adds 1d6 to the wearer's percentile roll when casting augury, divination, or contact other plane; casting commune or commune with nature grants one extra question or piece of information.",
    )
    val quickRunnersShirt = MagicItemDef(
        id = "ue_quick_runners_shirt", name = "Quick Runner's Shirt", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 1000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, haste",
        description = "After being worn continuously for 24 hours, lets the wearer once per day take an extra move action as a swift action, immediately ending her turn and losing any remaining actions.",
    )
    val resplendentUniformCoat = MagicItemDef(
        id = "ue_resplendent_uniform_coat", name = "Resplendent Uniform Coat", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint enchantment", price = 7000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, heroism",
        description = "A cavalier wearer with the tactician ability can use it one additional time per day, and its range extends from 30 to 60 feet.",
    )
    val sashOfTheWarChampion = MagicItemDef(
        id = "ue_sash_of_the_war_champion", name = "Sash of the War Champion", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate abjuration", price = 4000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, cat's grace, remove fear",
        description = "A fighter wearer treats her fighter level as 4 higher for the armor training and bravery class features.",
    )
    val shirtOfImmolation = MagicItemDef(
        id = "ue_shirt_of_immolation", name = "Shirt of Immolation", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate evocation", price = 8000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, fire shield",
        description = "Whenever the wearer is grappling (offense or defense), the shirt bursts into flame dealing 1d6+10 fire damage each round to anyone grappling her (never harming her), for up to 10 rounds per day, not necessarily consecutive.",
    )
    val sippingJacket = MagicItemDef(
        id = "ue_sipping_jacket", name = "Sipping Jacket", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 5000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, amplify elixir",
        description = "Once per day as a standard action, the wearer can pour a potion (with an instantaneous or round-based duration that affects creatures) into the coat's lining to store it; she can then activate it as a swift action to consume an instantaneous potion, or to gain one round of a round-based potion's benefit at a time (repeatable, not necessarily consecutive) until its duration is used up. An absorbed potion can't be retrieved otherwise and loses its power after 24 hours unused.",
    )
    val snakeskinTunic = MagicItemDef(
        id = "ue_snakeskin_tunic", name = "Snakeskin Tunic", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate abjuration and transmutation", price = 8000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, cat's grace, delay poison",
        description = "Grants a +1 armor bonus to AC, a +2 enhancement bonus to Dexterity, and a +2 resistance bonus on saves against poison.",
    )
    val spectralShroud = MagicItemDef(
        id = "ue_spectral_shroud", name = "Spectral Shroud", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "moderate necromancy", price = 26000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, hide from undead, see invisibility",
        description = "Lets the wearer discern invisible or ethereal creatures as see invisibility; once per day she can become incorporeal for 10 rounds, gaining a fly speed equal to half her base speed with perfect maneuverability (unable to attack while incorporeal, though she can dismiss the effect early as a move action).",
    )
    val tunicOfCarefulCasting = MagicItemDef(
        id = "ue_tunic_of_careful_casting", name = "Tunic of Careful Casting", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint abjuration", price = 5000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, Combat Casting",
        description = "Grants a +2 bonus on Concentration checks.",
    )
    val tunicOfDeadlyMight = MagicItemDef(
        id = "ue_tunic_of_deadly_might", name = "Tunic of Deadly Might", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint evocation", price = 6000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, blindness/deafness, mage armor",
        description = "Grants a +2 bonus to CMD against disarm and sunder; a samurai wearer can twice per day as a swift action apply the thundering weapon special ability to a confirmed critical hit against her challenge target.",
    )
    val unfetteredShirt = MagicItemDef(
        id = "ue_unfettered_shirt", name = "Unfettered Shirt", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate abjuration and transmutation", price = 10000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, cat's grace, freedom of movement",
        description = "Once per day on command, grants the wearer the benefits of freedom of movement for 10 minutes.",
    )
    val vestOfStableMutation = MagicItemDef(
        id = "ue_vest_of_stable_mutation", name = "Vest of Stable Mutation", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate abjuration", price = 20000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, eagle's splendor, fox's cunning, owl's wisdom, creator must be an alchemist",
        description = "While affected by any alchemist's mutagen, the wearer takes no penalty to mental ability scores from it.",
    )
    val vestOfSurgery = MagicItemDef(
        id = "ue_vest_of_surgery", name = "Vest of Surgery", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 3000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, lesser restoration, creator must have 5 ranks in Heal",
        description = "The wearer is always treated as using a healer's kit for Heal checks; once per day she can attempt a DC 20 Heal check (as treating deadly wounds) to cure 1d4 points of ability damage instead of hit point damage on a success.",
    )
    val vestOfTheCockroach = MagicItemDef(
        id = "ue_vest_of_the_cockroach", name = "Vest of the Cockroach", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint necromancy", price = 16000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, false life",
        description = "A rogue wearer gains the resiliency rogue talent; if she already has it, activating resiliency grants 2 hit points per rogue level instead of 1.",
    )
    val vestOfTheVengefulTracker = MagicItemDef(
        id = "ue_vest_of_the_vengeful_tracker", name = "Vest of the Vengeful Tracker", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint divination", price = 6000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, commune with nature",
        description = "Grants a +1 morale bonus on the first attack and damage roll against a creature the wearer has successfully tracked within the last 24 hours (+2 if that target is flat-footed), plus a +4 bonus on critical-hit confirmation rolls if the target is also her favored enemy.",
    )

    val all: List<MagicItemDef> = listOf(
        allToolsVest, bandagesOfRapidRecovery, baneBaldric, cacklingHagsBlouse, deadshotVest,
        endlessBandolier, mantleOfImmortality, mercifulBaldric, poisonersJacketLesser,
        poisonersJacketGreater, prophetsPectoral, quickRunnersShirt, resplendentUniformCoat,
        sashOfTheWarChampion, shirtOfImmolation, sippingJacket, snakeskinTunic, spectralShroud,
        tunicOfCarefulCasting, tunicOfDeadlyMight, unfetteredShirt, vestOfStableMutation,
        vestOfSurgery, vestOfTheCockroach, vestOfTheVengefulTracker,
    )
}

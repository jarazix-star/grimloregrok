package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 5, "Wondrous Items" - Slotless Wondrous Items section
 * (pages 276-325), concluding the section started in [UltimateEquipmentSlotlessItemsA] (continued
 * through B, C, D). This file (E) covers Soul Soap through Word Bottle (20 entries), completing
 * Chapter 5 and the whole Ultimate Equipment "Magic Items" content in its entirety. Stone of Good
 * Luck (Luckstone), glued into the Stone of Conjuring Earth Elementals text block as a sidebar
 * interruption, was confirmed as an exact-name Core reprint and excluded. Stone Horse (Courser/
 * Destrier tiers) and Volatile Vaporizer (1st/2nd/3rd-level tiers) are priced at their cheapest tier
 * with the other tiers noted in the description, matching Core's own established precedent.
 */
object UltimateEquipmentSlotlessItemsE {

    val soulSoap = MagicItemDef(
        id = "ue_soul_soap", name = "Soul Soap", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint abjuration", price = 200.0, slot = "none",
        prerequisites = "Craft Wondrous Item, resistance",
        description = "Washing a creature with this soap (1 minute, requiring water; unwilling creatures must be pinned or helpless) grants a new Will save against any hostile ongoing mind-affecting effect currently affecting it; sufficient for one creature.",
    )
    val steadfastGutStone = MagicItemDef(
        id = "ue_steadfast_gut_stone", name = "Steadfast Gut-Stone", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint abjuration", price = 800.0, slot = "none",
        prerequisites = "Craft Wondrous Item, magic stone, shield other",
        description = "Swallowed as a standard action, redirects precision-based damage (critical hits, sneak attacks) to itself for up to a week (10 hp, hardness 0, excess damage passing through to the bearer); when damaged by a melee weapon, its owner may sacrifice it as a free action to sunder that weapon (bypassing hardness, no attack of opportunity, 1d4 damage). Only one may be swallowed at a time; a second destroys both and sickens the bearer (DC 15 Fortitude negates) for 1 round.",
    )
    val stoneFamiliar = MagicItemDef(
        id = "ue_stone_familiar", name = "Stone Familiar", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint abjuration", price = 6000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, share memory (Ultimate Magic), creator must be a witch",
        description = "A Tiny-animal-shaped stone carving (hardness 8, 20 hp) that can store up to 500 levels of spells (cantrips count as 1/2 level); a witch can teach spells between it and her living familiar in either direction, and immediately knows what it holds upon identifying it.",
    )
    val stoneHorse = MagicItemDef(
        id = "ue_stone_horse", name = "Stone Horse", category = MagicItemCategory.WONDROUS,
        casterLevel = 14, auraSchool = "strong transmutation", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate objects, flesh to stone",
        description = "A statue that animates on command into a combat-trained mount able to carry 1,000 lbs. tirelessly, needing no food or rest; repaired by feeding it gems (1 hp per 50 gp value) or by flesh to stone followed by healing spells, reverting to stone at full hp. This tier is a Courser (10,000 gp, horse statistics, hardness 10); a Destrier variant (14,800 gp, heavy horse statistics, hardness 10) is also available.",
    )
    val stoneOfAlliance = MagicItemDef(
        id = "ue_stone_of_alliance", name = "Stone of Alliance", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint divination", price = 5000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, shield other, status",
        description = "Swallowed by a master's animal companion, bonded mount, or familiar, keeps the master continually aware of it as status; within line of sight the master may, as an immediate action, redirect one successful attack against the companion onto himself, and once per day within 30 feet may transfer certain conditions (blinded, dazzled, deafened, fatigued, shaken, sickened fully, or exhausted/frightened/nauseated as a lesser shared version) from the companion to himself.",
    )
    val stoneOfConjuringEarthElementals = MagicItemDef(
        id = "ue_stone_of_conjuring_earth_elementals", name = "Stone of Conjuring Earth Elementals", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate conjuration", price = 90000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, summon monster V, summon monster VI",
        description = "On command as a full-round action, summons a Huge earth elemental (as summon monster VI) if unbroken Huge-or-larger unworked stone is nearby, or a Large earth elemental (as summon monster V) otherwise; cannot summon again until the elemental is dismissed, killed, or its duration expires.",
    )
    val stubbornNail = MagicItemDef(
        id = "ue_stubborn_nail", name = "Stubborn Nail", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint abjuration", price = 100.0, slot = "none",
        prerequisites = "Craft Wondrous Item, arcane lock, mending",
        description = "A 6-inch adamantine piton pushed by hand (a standard action) into any nonliving material, holding as firmly as if hammered (DC 20 Strength to remove, though the creature who placed it can remove it as a move action leaving no trace); supports 500 lbs., adds +2 to a door's break DC if used to hold it shut, or jams a lock shut if pressed inside until removed, after which it becomes a nonmagical piton.",
    )
    val summoningShackle = MagicItemDef(
        id = "ue_summoning_shackle", name = "Summoning Shackle", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate abjuration", price = 5000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, Extend Spell, dimensional anchor, summon monster I",
        description = "Used as a focus for a summoning spell of 3rd level or lower (up to five times per day), extends the spell's duration as Extend Spell with no casting time increase and tethers the summoned creature within 30 feet of the caster (even against teleportation, which instead ends the shackling); dispelling the shackle or chain ends the range limit and duration extension immediately.",
    )
    val summonSlaveCrystal = MagicItemDef(
        id = "ue_summon_slave_crystal", name = "Summon-Slave Crystal", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate necromancy", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, magic jar",
        description = "Once per day, a spellcaster grasping this crystal while casting a summoning spell may, as a free action when the spell resolves, possess the summoned creature as magic jar with no save (spell resistance still applies), retaining control of its body until the summons ends.",
    )
    val travelersAnyTool = MagicItemDef(
        id = "ue_travelers_any_tool", name = "Traveler's Any-Tool", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 250.0, slot = "none",
        prerequisites = "Craft Wondrous Item, major creation",
        description = "A foldable iron bar that reshapes into almost any tool with limited moving parts the wielder can visualize, counting as masterwork artisan's tools for most Craft or Profession skills (though specialist crafts like alchemy still need their own toolset); an ineffective improvised weapon.",
    )
    val treasurersSeal = MagicItemDef(
        id = "ue_treasurers_seal", name = "Treasurer's Seal", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint abjuration", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, alarm, arcane lock, fire trap",
        description = "A two-sided seal that, held to a lockable item, bestows alarm and arcane lock (padlock side) or, after 10 minutes' contact, fire trap (lightning-bolt side); the bearer can suspend either effect for 1 minute at will, and the seal maintains effects on up to three items at once, the oldest lapsing if a fourth is added.",
    )
    val voidDust = MagicItemDef(
        id = "ue_void_dust", name = "Void Dust", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 4500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, disintegrate",
        description = "A pinch sprinkled on or thrown (up to 10 feet, no attack roll) at a force effect acts as dispel magic against it, or as disintegrate if the effect is immune to dispel magic; a container holds three pinches, each affecting one force effect.",
    )
    val voidPennant = MagicItemDef(
        id = "ue_void_pennant", name = "Void Pennant", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate abjuration", price = 14000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, dimensional anchor",
        description = "Mounted on a lance, polearm, frame, or staff and planted in the ground (no effect for a lawfully aligned bearer), twists space in a 30-foot radius so any creature teleporting into or out of it becomes nauseated for 1 round (DC 18 Fortitude reduces to sickened); usable up to 10 rounds per day, endable by uprooting it as a standard action.",
    )
    val volatileVaporizer = MagicItemDef(
        id = "ue_volatile_vaporizer", name = "Volatile Vaporizer", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint transmutation", price = 2200.0, slot = "none",
        prerequisites = "Craft Wondrous Item, alchemical allocation (Advanced Player's Guide)",
        description = "Placed inside a potion flask (or alchemist infusion, but not mutagens, extracts, or oils) of a matching spell level, transforms it into a 10-foot-radius cloud granting the full potion effect to every creature within when it appears (breath-holding creatures may resist); using the pill consumes it and the potion, and it has no effect on a mismatched spell level. This tier (2,200 gp) works on 1st-level potions, scaling up to 3rd-level at 3,800 gp.",
    )
    val warPaintOfTheTerribleVisage = MagicItemDef(
        id = "ue_war_paint_of_the_terrible_visage", name = "War Paint of the Terrible Visage", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint necromancy", price = 100.0, slot = "none",
        prerequisites = "Craft Wondrous Item, cause fear",
        description = "Applied to one creature's face, lets the wearer, as a swift action within 24 hours, rearrange the paint into a hideous visage that afflicts one chosen creature within 30 feet who can see her face with cause fear (DC 11); the paint loses all magic once used this way.",
    )
    val waspNestOfSwarming = MagicItemDef(
        id = "ue_wasp_nest_of_swarming", name = "Wasp Nest of Swarming", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 1000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, insect plague",
        description = "A fragile paper nest that, when stepped on (50% chance per creature passing its square) or thrown (range increment 10 feet) and triggered, releases a wasp swarm that pursues the nearest creature until it or the target is dead or unreachable, then moves to the next nearest; dissipates 9 minutes after release.",
    )
    val watersOfTransfiguration = MagicItemDef(
        id = "ue_waters_of_transfiguration", name = "Waters of Transfiguration", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 12500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, fabricate",
        description = "A box of five vials (glass, iron, paper, stone, wood), each with 5 applications, that permanently transmutes a touched object into that material (a standard action provoking an attack of opportunity, instant for objects up to 1 cubic foot or 1 hour per cubic foot up to 10 cubic feet); magical or attended objects may resist with a DC 17 Fortitude save.",
    )
    val werewhistle = MagicItemDef(
        id = "ue_werewhistle", name = "Werewhistle", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 8000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, baleful polymorph",
        description = "Once per day, blown to force one lycanthrope within 30 feet to succeed at a DC 17 Will save or be forced into humanoid form for 24 hours.",
    )
    val windCallerCompass = MagicItemDef(
        id = "ue_wind_caller_compass", name = "Wind-Caller Compass", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 4400.0, slot = "none",
        prerequisites = "Craft Wondrous Item, alter winds (Advanced Player's Guide)",
        description = "Lets its bearer increase or decrease wind intensity up to four times per day as alter winds.",
    )
    val wordBottle = MagicItemDef(
        id = "ue_word_bottle", name = "Word Bottle", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate evocation", price = 1500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, imbue with spell ability",
        description = "A fragile flask that a spellcaster can charge (a full-round action) with a targeted language-dependent spell of 3rd level or lower (casting time no longer than 1 round); thrown as a splash weapon (range increment 10 feet), it shatters on impact, releasing the spell against the struck creature and, at a +5 save bonus, against creatures within 5 feet who hear its echo.",
    )

    val all: List<MagicItemDef> = listOf(
        soulSoap, steadfastGutStone, stoneFamiliar, stoneHorse, stoneOfAlliance,
        stoneOfConjuringEarthElementals, stubbornNail, summoningShackle, summonSlaveCrystal,
        travelersAnyTool, treasurersSeal, voidDust, voidPennant, volatileVaporizer,
        warPaintOfTheTerribleVisage, waspNestOfSwarming, watersOfTransfiguration, werewhistle,
        windCallerCompass, wordBottle,
    )
}

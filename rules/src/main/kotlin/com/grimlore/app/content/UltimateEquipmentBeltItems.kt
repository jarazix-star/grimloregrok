package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 5, "Wondrous Items" - Belt Slot section (pages
 * 208-213), the first of Chapter 5's dozen body-slot subsections. Core Rulebook's own WONDROUS
 * library (202 entries across all slots) already includes 3 of this section's names (Belt of
 * Dwarvenkind, Belt of Giant Strength, Belt of Physical Perfection) plus two more this section's
 * inset sidebar table referenced but didn't give as their own header (Belt of Incredible Dexterity,
 * Belt of Physical Might) - all 5 confirmed already present in `CoreMagicItems.kt` and skipped,
 * leaving 32 new belt items.
 */
object UltimateEquipmentBeltItems {

    val anacondasCoils = MagicItemDef(
        id = "ue_anacondas_coils", name = "Anaconda's Coils", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 18500.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, beast shape I, bull's strength",
        description = "Snakeskin belt granting a +2 enhancement bonus to Strength and a +2 competence bonus on grapple checks, plus a constrict attack (1d6 + Strength modifier).",
    )
    val aquaticCummerbund = MagicItemDef(
        id = "ue_aquatic_cummerbund", name = "Aquatic Cummerbund", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 2600.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, touch of the sea (Advanced Player's Guide)",
        description = "Grants a +4 competence bonus on Swim checks and lets the wearer take 10 on Swim checks even while distracted or endangered.",
    )
    val beltOfEquilibrium = MagicItemDef(
        id = "ue_belt_of_equilibrium", name = "Belt of Equilibrium", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint conjuration", price = 12000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, lesser restoration, remove fear",
        description = "As long as the wearer moves no more than 5 feet on her turn, she ignores the penalties of being fatigued, shaken, or sickened until the start of her next move (though she's still considered under those conditions for other purposes).",
    )
    val beltOfFallenHeroes = MagicItemDef(
        id = "ue_belt_of_fallen_heroes", name = "Belt of Fallen Heroes", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 21000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, divine favor, spiritual ally",
        description = "Once per day on command, summons the non-mindless spirit of a depicted battle-hero as a spiritual ally; whether or not summoned, the belt grants the wearer a +1 insight bonus on all saving throws via the spirit's telepathic guidance.",
    )
    val beltOfForaging = MagicItemDef(
        id = "ue_belt_of_foraging", name = "Belt of Foraging", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint divination", price = 6000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, detect animals and plants, creator must have 1 rank in Survival",
        description = "A wearer with at least 1 rank in Survival automatically succeeds at getting along in the wild while moving at half speed (providing for one extra creature per 2 points a voluntary check exceeds DC 10), or can instead make a DC 20 check to do so at full speed (one extra creature per 2 points over 20).",
    )
    val beltOfMightyHurlingLesser = MagicItemDef(
        id = "ue_belt_of_mighty_hurling_lesser", name = "Belt of Mighty Hurling, Lesser", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 14000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, bull's strength, longshot (Ultimate Combat)",
        description = "Grants a +2 enhancement bonus to Strength usable in place of Dexterity on thrown-weapon attack rolls, plus a +10-foot range increment bonus on thrown weapons.",
    )
    val beltOfMightyHurlingGreater = MagicItemDef(
        id = "ue_belt_of_mighty_hurling_greater", name = "Belt of Mighty Hurling, Greater", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "moderate transmutation", price = 42000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, bull's strength, longshot (Ultimate Combat), returning weapon (Ultimate Combat)",
        description = "As the lesser belt of mighty hurling, but the Strength bonus rises to +4 and thrown weapons the wearer hurls (other than improvised, splash, or non-proficient weapons) gain the returning quality.",
    )
    val beltOfStoneskin = MagicItemDef(
        id = "ue_belt_of_stoneskin", name = "Belt of Stoneskin", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate abjuration", price = 60000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, stoneskin, creator must be an oread or a creature with the earth subtype",
        description = "After being worn 24 consecutive hours, grants DR 10/adamantine until it absorbs 100 points of damage in a day, after which it's inert until the next 24-hour cycle; removing the belt resets the attunement clock.",
    )
    val beltOfTeeth = MagicItemDef(
        id = "ue_belt_of_teeth", name = "Belt of Teeth", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint transmutation", price = 4000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, magic fang",
        description = "Once per round, the belt's demonic-face buckle can bite a creature that provokes an attack of opportunity within 5 feet, using the wearer's base attack bonus and Strength modifier plus a +4 competence bonus, dealing bite damage for the wearer's size; this doesn't add an extra attack of opportunity, just another way to use one already available.",
    )
    val beltOfTheWeasel = MagicItemDef(
        id = "ue_belt_of_the_weasel", name = "Belt of the Weasel", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "moderate transmutation", price = 10000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, beast shape I",
        description = "Grants a +2 enhancement bonus to Dexterity, the ability to move at half speed while prone without melee attack or AC penalties, and the compression ability.",
    )
    val beltOfThunderousCharging = MagicItemDef(
        id = "ue_belt_of_thunderous_charging", name = "Belt of Thunderous Charging", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 10000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, bull's strength, lead blades (Advanced Player's Guide)",
        description = "Grants a +2 enhancement bonus to Strength, a +2 bonus on bull rush and overrun maneuvers made while charging, and causes the wearer's melee and natural weapons to deal damage as one size category larger when charging.",
    )
    val beltOfTumbling = MagicItemDef(
        id = "ue_belt_of_tumbling", name = "Belt of Tumbling", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint transmutation", price = 800.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, cat's grace",
        description = "Grants a +4 competence bonus on Acrobatics checks made to move through a threatened square or through an enemy's space.",
    )
    val beneficialBandolier = MagicItemDef(
        id = "ue_beneficial_bandolier", name = "Beneficial Bandolier", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 1000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, secret chest",
        description = "Holds up to 200 rounds of firearm ammunition (bullets, pellets, black powder) plus a gunsmith's kit and powder horn at unchanging weight; as a swift action the wearer can teleport one stored round directly into a firearm she's wielding.",
    )
    val bladedBelt = MagicItemDef(
        id = "ue_bladed_belt", name = "Bladed Belt", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint transmutation", price = 2000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, magic weapon",
        description = "On command, transforms into a masterwork slashing and/or piercing melee weapon of the wearer's choice (reverting on command while held); can be enchanted as that weapon using the belt's price as its masterwork base cost.",
    )
    val blinkbackBelt = MagicItemDef(
        id = "ue_blinkback_belt", name = "Blinkback Belt", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 5000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, teleport object",
        description = "Holds up to two one-handed or four light melee weapons; a weapon drawn from it and thrown before the end of the wearer's next turn teleports back to its strap immediately after the attack resolves.",
    )
    val cordOfStubbornResolve = MagicItemDef(
        id = "ue_cord_of_stubborn_resolve", name = "Cord of Stubborn Resolve", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 15000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, bear's endurance, lesser restoration",
        description = "Grants a +2 enhancement bonus to Constitution; effects that would fatigue the wearer instead deal 1d6 nonlethal damage, and effects that would exhaust her instead deal 1d6 nonlethal damage and leave her only fatigued.",
    )
    val elementalEarthBelt = MagicItemDef(
        id = "ue_elemental_earth_belt", name = "Elemental Earth Belt", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 24000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, bear's endurance, elemental body III",
        description = "Grants a +4 enhancement bonus to Constitution and immunity to forced movement such as pushing or pulling (not teleportation); once per day on command the wearer can assume Large earth elemental form as elemental body III.",
    )
    val equestrianBelt = MagicItemDef(
        id = "ue_equestrian_belt", name = "Equestrian Belt", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 3200.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, cat's grace",
        description = "While wearing medium, light, or no armor, the wearer automatically succeeds at Ride checks to guide with the knees, stay in the saddle, fight with a combat-trained mount, control a mount in battle, or fast mount/dismount; grants a +4 competence bonus on other Ride checks even in heavy armor.",
    )
    val gorgonBelt = MagicItemDef(
        id = "ue_gorgon_belt", name = "Gorgon Belt", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 23000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, bull's strength, feather step (Advanced Player's Guide), poison",
        description = "Grants a +4 enhancement bonus to Strength and lets the wearer ignore difficult terrain while charging, bull rushing, overrunning, or trampling; once per day on command it breathes a 60-foot cone of poisonous gas that paralyzes creatures failing a DC 18 Fortitude save for 1d4 rounds (a new save is allowed each round).",
    )
    val heavyloadBelt = MagicItemDef(
        id = "ue_heavyload_belt", name = "Heavyload Belt", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint transmutation", price = 2000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, ant haul",
        description = "Grants the continuous effect of ant haul (Advanced Player's Guide).",
    )
    val merformBelt = MagicItemDef(
        id = "ue_merform_belt", name = "Merform Belt", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 32000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, alter self, water breathing",
        description = "Once per day on command, transforms the wearer into merfolk form for up to 12 hours (dismissible early): waterbreathing plus a fishtail granting +2 natural armor and a 30-foot swim speed, but land speed drops to 5 feet.",
    )
    val meridianBelt = MagicItemDef(
        id = "ue_meridian_belt", name = "Meridian Belt", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 1000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, polymorph",
        description = "Lets the wearer wear a magic ring on each foot in addition to each hand (four worn total), though only two are active at a time; switching which two are active is a swift action. Wearing a ring on a foot still counts toward any attunement period, even if inactive.",
    )
    val minotaurBelt = MagicItemDef(
        id = "ue_minotaur_belt", name = "Minotaur Belt", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint transmutation", price = 11000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, bull's strength, feather step (Advanced Player's Guide)",
        description = "Grants a +2 enhancement bonus to Strength and lets the wearer ignore difficult terrain while charging, bull rushing, overrunning, or trampling.",
    )
    val monkeyBelt = MagicItemDef(
        id = "ue_monkey_belt", name = "Monkey Belt", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 9400.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, beast shape I, cat's grace",
        description = "Grants a +2 enhancement bonus to Dexterity, lets the wearer keep her Dexterity bonus to AC while climbing, and removes the -5 penalty for climbing at half speed. As a swift action it can animate into a prehensile tail (no extra attacks or actions, can't wield weapons, but can make unarmed attacks and manipulate objects) for up to 5 minutes per day, not necessarily consecutive.",
    )
    val monkeyBeltGreater = MagicItemDef(
        id = "ue_monkey_belt_greater", name = "Monkey Belt, Greater", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 18000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, beast shape I, bull's strength, cat's grace",
        description = "As a monkey belt, but grants a +2 enhancement bonus to both Strength and Dexterity, and its prehensile-tail form also grants a +5 circumstance bonus on Climb checks.",
    )
    val plagueRatBelt = MagicItemDef(
        id = "ue_plague_rat_belt", name = "Plague Rat Belt", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 5200.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, bear's endurance, neutralize poison, remove disease",
        description = "Grants a +2 enhancement bonus to Constitution; up to three times per day as an immediate action, the wearer can reroll a failed save against disease or poison (must take the second result).",
    )
    val plagueRatBeltGreater = MagicItemDef(
        id = "ue_plague_rat_belt_greater", name = "Plague Rat Belt, Greater", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 11200.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, bear's endurance, cat's grace, neutralize poison, remove disease",
        description = "As a plague rat belt, but grants a +2 enhancement bonus to both Dexterity and Constitution.",
    )
    val sashOfFlowingWater = MagicItemDef(
        id = "ue_sash_of_flowing_water", name = "Sash of Flowing Water", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate abjuration", price = 25000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, Combat Expertise, Improved Unarmed Strike",
        description = "With a hand free, the wearer can attempt to deflect a successful melee attack as an immediate action by rolling an unarmed strike (with applicable modifiers) against the attacker's roll; beating it negates the attack entirely, though the wearer takes a -4 penalty on attack rolls until the end of her next turn regardless of the outcome.",
    )
    val securityBelt = MagicItemDef(
        id = "ue_security_belt", name = "Security Belt", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 12500.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, magic aura, shrink item",
        description = "Raises the DC by 5 for Sleight of Hand checks against the wearer and checks to find items hidden on her; grants a +5 bonus to CMD against steal attempts. Once per day on command it can shrink a touched item (up to 10 cubic feet) into a tiny cloth duplicate stored in a belt pocket, restorable to full size as a move action; the belt and its stored items read as nonmagical under detection.",
    )
    val serpentBelt = MagicItemDef(
        id = "ue_serpent_belt", name = "Serpent Belt", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 9000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, beast shape I, neutralize poison, summon nature's ally II",
        description = "Grants a +4 bonus on saves against poison and a +2 bonus on Escape Artist checks; once per day on command it animates into an obedient venomous or constrictor snake for up to an hour, reverting to belt form if slain or moved 100 feet from its animator.",
    )
    val serpentBeltGreater = MagicItemDef(
        id = "ue_serpent_belt_greater", name = "Serpent Belt, Greater", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 20000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, beast shape I, bull's strength, cat's grace, neutralize poison, summon monster II or summon nature's ally II",
        description = "As a serpent belt, but grants a +2 enhancement bonus to both Strength and Dexterity, and its animated snake form can be given the advanced, celestial, entropic, fiendish, or resolute simple template (a planar template also changes its alignment to match).",
    )
    val shadowformBelt = MagicItemDef(
        id = "ue_shadowform_belt", name = "Shadowform Belt", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong transmutation", price = 110000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, cat's grace, etherealness",
        description = "Grants a +6 enhancement bonus to Dexterity; as a swift action the wearer can become incorporeal for up to 10 rounds per day (not necessarily consecutive), during which her natural armor bonus converts to a deflection bonus in place of any Charisma-based deflection bonus.",
    )

    val all: List<MagicItemDef> = listOf(
        anacondasCoils, aquaticCummerbund, beltOfEquilibrium, beltOfFallenHeroes, beltOfForaging,
        beltOfMightyHurlingLesser, beltOfMightyHurlingGreater, beltOfStoneskin, beltOfTeeth,
        beltOfTheWeasel, beltOfThunderousCharging, beltOfTumbling, beneficialBandolier, bladedBelt,
        blinkbackBelt, cordOfStubbornResolve, elementalEarthBelt, equestrianBelt, gorgonBelt,
        heavyloadBelt, merformBelt, meridianBelt, minotaurBelt, monkeyBelt, monkeyBeltGreater,
        plagueRatBelt, plagueRatBeltGreater, sashOfFlowingWater, securityBelt, serpentBelt,
        serpentBeltGreater, shadowformBelt,
    )
}

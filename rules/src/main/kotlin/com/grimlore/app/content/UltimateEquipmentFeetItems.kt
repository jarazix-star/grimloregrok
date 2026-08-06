package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 5, "Wondrous Items" - Feet Slot section (pages
 * 228-233). Core Rulebook's own WONDROUS library already includes 9 of this section's names
 * (Boots of Elvenkind, Boots of Levitation, Boots of Speed, Boots of Striding and Springing,
 * Boots of Teleportation, Boots of the Winterlands, Horseshoes of a Zephyr, Horseshoes of Speed,
 * Slippers of Spider Climbing) - confirmed as exact-name matches against the extracted headers and
 * skipped, leaving 31 new feet items.
 */
object UltimateEquipmentFeetItems {

    val acrobatSlippers = MagicItemDef(
        id = "ue_acrobat_slippers", name = "Acrobat Slippers", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 3000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, cat's grace",
        description = "Lets the wearer retain her Dexterity bonus to AC while climbing, running, or using Acrobatics to move on narrow or uneven surfaces; grants a +2 competence bonus to CMD against trip and on Reflex saves to avoid falling (including falling prone).",
    )
    val bootsOfEscape = MagicItemDef(
        id = "ue_boots_of_escape", name = "Boots of Escape", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "moderate conjuration", price = 8000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, dimension door, creator must be a gnome or a wizard specialized in the school of conjuration",
        description = "Once per day, if the wearer is grappled, pinned, or entangled, she can teleport to any spot within 30 feet as dimension door (a gnome wearer can instead teleport up to 400 feet).",
    )
    val bootsOfFriendlyTerrain = MagicItemDef(
        id = "ue_boots_of_friendly_terrain", name = "Boots of Friendly Terrain", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 2400.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, pass without trace, creator must be a ranger",
        description = "Each pair is tied to a specific favored-terrain environment; a ranger wearer treats that terrain as one of her favored terrains (+2 bonus), or if she already has it, its bonus increases by 2. Also erases the wearer's footprints.",
    )
    val bootsOfTheCat = MagicItemDef(
        id = "ue_boots_of_the_cat", name = "Boots of the Cat", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint transmutation", price = 1000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, feather fall",
        description = "The wearer always takes minimum possible falling damage and lands on her feet at the end of a fall.",
    )
    val bootsOfTheEnduringMarch = MagicItemDef(
        id = "ue_boots_of_the_enduring_march", name = "Boots of the Enduring March", category = MagicItemCategory.WONDROUS,
        casterLevel = 2, auraSchool = "faint conjuration", price = 1500.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, Endurance",
        description = "During a forced march, each hour beyond 8 requires only a DC 10 (+1 per extra hour) Constitution check instead of the normal one; a failed check deals only 1d4 nonlethal damage and doesn't cause fatigue the first time this happens.",
    )
    val bootsOfTheMastodon = MagicItemDef(
        id = "ue_boots_of_the_mastodon", name = "Boots of the Mastodon", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 10500.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, beast shape III",
        description = "Imposes a -2 penalty on Stealth but grants a +2 enhancement bonus on overrun attempts and a +2 dodge bonus to AC while overrunning; once per day the wearer can trample Large-or-smaller creatures (2d8+18 damage, DC 29 Reflex half) regardless of her own size.",
    )
    val bootsOfTheMire = MagicItemDef(
        id = "ue_boots_of_the_mire", name = "Boots of the Mire", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration and transmutation", price = 3500.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, endure elements",
        description = "Lets the wearer walk on swamp water up to 5 feet deep and move through swampy terrain and mud at no speed cost, leaving no tracks or scent in swamps and staying dry and comfortable in non-freezing precipitation; also grants a +2 resistance bonus on Fortitude saves against poison and disease.",
    )
    val burglarBootsMinor = MagicItemDef(
        id = "ue_burglar_boots_minor", name = "Burglar Boots, Minor", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint divination", price = 4000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, creator must have 4 ranks in Perception",
        description = "Grants a +5 competence bonus on Perception checks to spot or locate traps and devices on the floor within 10 feet, and the same bonus to AC and Reflex saves against such traps.",
    )
    val burglarBootsMajor = MagicItemDef(
        id = "ue_burglar_boots_major", name = "Burglar Boots, Major", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate divination", price = 46000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, find traps, creator must have at least 12 ranks in Perception",
        description = "As minor burglar boots, but the bonus rises to +10; once per day on command the wearer can also use find traps.",
    )
    val caltropBoots = MagicItemDef(
        id = "ue_caltrop_boots", name = "Caltrop Boots", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 10000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, spike growth",
        description = "As a swift action, sprays caltrops into every square the wearer moves through for the rest of the round (affecting anyone who enters them, including the wearer), lasting until removed; usable for 10 rounds per day, not necessarily consecutive.",
    )
    val daredevilBoots = MagicItemDef(
        id = "ue_daredevil_boots", name = "Daredevil Boots", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint enchantment", price = 1400.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, cat's grace",
        description = "As a free action, grants a +5 competence bonus on Acrobatics checks to move through threatened squares or an enemy's space without provoking, for up to 10 rounds per day (not necessarily consecutive); successfully moving through an enemy's space this way also grants a +1 bonus on attack rolls against that enemy until the end of the wearer's turn.",
    )
    val dryadSandals = MagicItemDef(
        id = "ue_dryad_sandals", name = "Dryad Sandals", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration and transmutation", price = 24000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, pass without trace, tree stride, creator must be a druid",
        description = "In forest terrain, the wearer leaves no tracks or scent and gains a +2 competence bonus on Stealth; grants woodland stride, and once per day lets her step inside a tree for up to 9 hours or teleport to a similar tree in range (a single-use tree stride).",
    )
    val earthRootBoots = MagicItemDef(
        id = "ue_earth_root_boots", name = "Earth Root Boots", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 8000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, elemental body I",
        description = "While standing on solid ground without moving, the wearer gains a cumulative +1 circumstance bonus to CMD per round stationary (maximum +10).",
    )
    val featherStepSlippers = MagicItemDef(
        id = "ue_feather_step_slippers", name = "Feather Step Slippers", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 2000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, feather step (Advanced Player's Guide)",
        description = "Once per day for 10 minutes, lets the wearer ignore difficult terrain's movement penalties (as feather step), including taking 5-foot steps in difficult terrain.",
    )
    val getawayBoots = MagicItemDef(
        id = "ue_getaway_boots", name = "Getaway Boots", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate conjuration", price = 30000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, getaway (Advanced Player's Guide)",
        description = "Once per day, can be attuned to the wearer's current location; once per day thereafter as a full-round action, the wearer and her gear teleport back to the attuned location as getaway (no allies included even if present at attunement). The attunement persists until reset to a new location.",
    )
    val hauntedShoes = MagicItemDef(
        id = "ue_haunted_shoes", name = "Haunted Shoes", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint conjuration and illusion", price = 6480.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, blur, unseen servant",
        description = "Twice per day, summons 1d4 invisible spirit servants (as unseen servant) that return after 3 hours or can be dismissed early; once per day, the wearer can instead have the spirits swirl around her for concealment (20% miss chance) for 3 minutes (blocked by true seeing, and unusable while spirits are already out as servants).",
    )
    val horseshoesOfCrushingBlows = MagicItemDef(
        id = "ue_horseshoes_of_crushing_blows", name = "Horseshoes of Crushing Blows", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 4000.0, slot = "feet",
        prerequisites = "Craft Magic Arms and Armor, Craft Wondrous Item, creator's caster level must be at least three times the horseshoes' bonus, plus any requirements of the melee weapon special abilities",
        description = "Worn as a set of four, grants a +1 to +5 enhancement bonus on the mount's hoof attack and damage rolls (or, following the amulet of mighty fists precedent, a melee weapon special ability usable on unarmed attacks instead, capped at a +5 total bonus equivalent). Price scales with the total bonus, from 4,000 gp at +1 up to 100,000 gp at +5.",
        bonusEquivalent = 1,
    )
    val horseshoesOfGlory = MagicItemDef(
        id = "ue_horseshoes_of_glory", name = "Horseshoes of Glory", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate abjuration and transmutation", price = 39600.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, beast shape IV, protection from chaos/evil/good/law",
        description = "Worn as a set of four, once per day on command the rider can increase her mount's size by one category (max Huge) or change its type to magical beast (as beast shape IV); while so augmented the mount also gains DR 5/chaos, evil, good, or law (rider's choice).",
    )
    val horseshoesOfMist = MagicItemDef(
        id = "ue_horseshoes_of_mist", name = "Horseshoes of Mist", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 27000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, gaseous form",
        description = "On the rider's command, both mount and rider gain the effects of gaseous form (ending for both if they become separated); usable for 10 minutes per day in 1-minute increments.",
    )
    val jauntBoots = MagicItemDef(
        id = "ue_jaunt_boots", name = "Jaunt Boots", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 7200.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, jester's jaunt (Advanced Player's Guide)",
        description = "Three times per day as a move action, lets the wearer move up to 15 feet (or her speed if less) without provoking attacks of opportunity.",
    )
    val nightmareBoots = MagicItemDef(
        id = "ue_nightmare_boots", name = "Nightmare Boots", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate evocation and transmutation", price = 8500.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, burning hands, pyrotechnics",
        description = "When the wearer runs or charges, smoke grants her concealment (20% miss chance) against attacks of opportunity provoked by those actions; three times per day as a swift action she can instead gain concealment until the end of her turn; once per day, a melee hit can ignite the boots, dealing 2d6 fire damage in a 5-foot radius (DC 13 Reflex half).",
    )
    val nightmareHorseshoes = MagicItemDef(
        id = "ue_nightmare_horseshoes", name = "Nightmare Horseshoes", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate conjuration and transmutation", price = 9000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, burning hands, obscuring mist, stinking cloud",
        description = "On command, grants the mount the smoke supernatural ability, usable for 10 rounds per day (minimum 1 round per use); while active the mount's hooves deal an extra 1d4 fire damage.",
    )
    val sandalsOfQuickReaction = MagicItemDef(
        id = "ue_sandals_of_quick_reaction", name = "Sandals of Quick Reaction", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint transmutation", price = 4000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, anticipate peril (Ultimate Magic), haste",
        description = "Lets the wearer take both a standard and a move action during a surprise round (or, if she already can, instead grants a +10 circumstance bonus to speed during a surprise round).",
    )
    val sandalsOfTheLightestStep = MagicItemDef(
        id = "ue_sandals_of_the_lightest_step", name = "Sandals of the Lightest Step", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 5000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, air walk",
        description = "In a round after moving at least 10 feet on foot, can be activated as a swift action to grant air walk until the end of the round (falling with normal fall damage if the wearer hasn't reached solid ground by then); usable up to 5 times per day, no more than once per minute.",
    )
    val shoesOfLightningLeaping = MagicItemDef(
        id = "ue_shoes_of_lightning_leaping", name = "Shoes of Lightning Leaping", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate transmutation", price = 10500.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, expeditious retreat, lightning bolt",
        description = "Once per day on command, transforms the wearer into lightning to move up to 50 feet in a straight line without provoking, dealing 6d6 electricity damage to creatures in the path (and lightning bolt damage to objects); a blocked path leaves the wearer staggered for 1 round instead.",
    )
    val shoesOfTheFirewalker = MagicItemDef(
        id = "ue_shoes_of_the_firewalker", name = "Shoes of the Firewalker", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate evocation", price = 21000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, resist energy, water walk",
        description = "Grants fire resistance 10 and lets the wearer walk atop lava and magma as water walk.",
    )
    val slippersOfCloudwalking = MagicItemDef(
        id = "ue_slippers_of_cloudwalking", name = "Slippers of Cloudwalking", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 4400.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, wind walk",
        description = "Grants air walk (no action to activate) for up to 10 minutes per day in 1-minute increments, but only while within or atop natural or magical mist, fog, or fog-like gas (such as acid fog, cloudkill, incendiary cloud, or stinking cloud); walking through such a cloud rather than atop it still suffers its normal effects.",
    )
    val slippersOfTheTriton = MagicItemDef(
        id = "ue_slippers_of_the_triton", name = "Slippers of the Triton", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate abjuration", price = 56000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, ride the waves (Ultimate Magic)",
        description = "Grants waterbreathing; grants a 30-foot swim speed if the wearer has none, or a +10-foot enhancement bonus to an existing swim speed.",
    )
    val tremorBoots = MagicItemDef(
        id = "ue_tremor_boots", name = "Tremor Boots", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint divination", price = 10000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, see invisibility",
        description = "Grants tremorsense 5 feet while standing on solid ground.",
    )
    val verdantBoots = MagicItemDef(
        id = "ue_verdant_boots", name = "Verdant Boots", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 12000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, plant growth",
        description = "Three times per day on command, sprouts a canopy of edible plants in the wearer's square that counts as difficult terrain and grants cover to Medium-or-smaller creatures there, while providing a full day's food for two Medium creatures; can't grow on surfaces hostile to vegetation, and vanishes after 24 hours or once fully harvested.",
    )
    val wingedBoots = MagicItemDef(
        id = "ue_winged_boots", name = "Winged Boots", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 16000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, fly",
        description = "On command, grants flight as the fly spell (no concentration needed, +4 Fly skill bonus) for up to three uses per day, up to 5 minutes each.",
    )

    val all: List<MagicItemDef> = listOf(
        acrobatSlippers, bootsOfEscape, bootsOfFriendlyTerrain, bootsOfTheCat,
        bootsOfTheEnduringMarch, bootsOfTheMastodon, bootsOfTheMire, burglarBootsMinor,
        burglarBootsMajor, caltropBoots, daredevilBoots, dryadSandals, earthRootBoots,
        featherStepSlippers, getawayBoots, hauntedShoes, horseshoesOfCrushingBlows,
        horseshoesOfGlory, horseshoesOfMist, jauntBoots, nightmareBoots, nightmareHorseshoes,
        sandalsOfQuickReaction, sandalsOfTheLightestStep, shoesOfLightningLeaping,
        shoesOfTheFirewalker, slippersOfCloudwalking, slippersOfTheTriton, tremorBoots,
        verdantBoots, wingedBoots,
    )
}

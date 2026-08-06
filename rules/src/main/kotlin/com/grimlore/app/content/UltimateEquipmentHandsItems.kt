package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 5, "Wondrous Items" - Hands Slot section (pages
 * 234-239). Core Rulebook's own WONDROUS library already includes 4 of this section's names
 * (Gauntlet of Rust, Glove of Storing, Gloves of Arrow Snaring, Gloves of Swimming and Climbing) -
 * confirmed as exact-name matches against the extracted headers and skipped, leaving 31 new items.
 */
object UltimateEquipmentHandsItems {

    val apprenticesCheatingGloves = MagicItemDef(
        id = "ue_apprentices_cheating_gloves", name = "Apprentice's Cheating Gloves", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 2200.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, mage hand, prestidigitation",
        description = "Lets the wearer use mage hand and prestidigitation at will.",
    )
    val assistingGloves = MagicItemDef(
        id = "ue_assisting_gloves", name = "Assisting Gloves", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint transmutation", price = 180.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, mage hand, unseen servant",
        description = "On command, creates a glowing disembodied hand; as a swift action the wearer can have it use aid another (using her BAB or skill ranks, not her ability scores or other bonuses) to assist a task. The hand vanishes after one action or 1 minute, whichever comes first, after which the gloves become nonmagical.",
    )
    val challengersGloves = MagicItemDef(
        id = "ue_challengers_gloves", name = "Challenger's Gloves", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint enchantment", price = 2200.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, bane, bless",
        description = "Removing one glove and using it to make a melee or ranged touch attack grants the wearer of the other glove a +1 morale bonus on attack rolls against that target and imposes a -1 penalty on the target's attack rolls against the wearer, both lasting 1 minute (ending early if anyone but the wearer attacks the challenged target). Both gloves must be worn by the same creature.",
    )
    val clawsOfTheIceBear = MagicItemDef(
        id = "ue_claws_of_the_ice_bear", name = "Claws of the Ice Bear", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 1300.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, spider climb",
        description = "Grants a +2 competence bonus on Climb checks and on two-handed Acrobatics checks, ignoring penalties for slippery or icy surfaces on those checks; up to 3 times per day as a swift action, grants spider climb for 1 round. The wearer's hands are occupied while worn; usable as spiked gauntlets in melee.",
    )
    val deliquescentGloves = MagicItemDef(
        id = "ue_deliquescent_gloves", name = "Deliquescent Gloves", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 8000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, acid arrow, summon monster V",
        description = "The wearer's melee touch attacks with the gloved hand deal 1d6 acid damage, and any weapon, unarmed strike, or natural attack made with that hand gains the corrosive weapon special ability; the hand is immune to ooze acid, letting the wearer safely strike oozes with it without ever causing them to split.",
    )
    val engineersWorkgloves = MagicItemDef(
        id = "ue_engineers_workgloves", name = "Engineer's Workgloves", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint divination", price = 3000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, creator must have 5 ranks in Knowledge (engineering)",
        description = "Grants a +5 competence bonus on Craft and Knowledge checks to repair or understand mechanical devices; once per day the wearer can touch a device to instantly learn its purpose, operation, and acute mechanical malfunctions (not magical powers or other non-mechanical effects).",
    )
    val formFixingGauntlets = MagicItemDef(
        id = "ue_form_fixing_gauntlets", name = "Form-Fixing Gauntlets", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong abjuration", price = 8000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, polymorph any object",
        description = "Grants a +2 morale bonus on unarmed strikes, natural attacks, and combat maneuver checks against creatures with a change-shape-at-will ability; a creature the wearer has grappled or pinned can't use such abilities without a concentration check (DC 4 + the ability's own DC), and a pinned target can be forced (via a successful grapple check) into any shape it's naturally capable of, at no action cost to it.",
    )
    val gauntletOfRustGreater = MagicItemDef(
        id = "ue_gauntlet_of_rust_greater", name = "Gauntlet of Rust, Greater", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 34500.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, rusting grasp",
        description = "As a gauntlet of rust, but usable 3 times per day instead of once.",
    )
    val gauntletsOfTheSkilledManeuver = MagicItemDef(
        id = "ue_gauntlets_of_the_skilled_maneuver", name = "Gauntlets of the Skilled Maneuver", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 4000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, creator must have the appropriate Improved combat maneuver feat",
        description = "Grants a +2 bonus on one type of combat maneuver check chosen at creation.",
    )
    val gauntletsOfTheWeaponmaster = MagicItemDef(
        id = "ue_gauntlets_of_the_weaponmaster", name = "Gauntlets of the Weaponmaster", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "strong conjuration", price = 110000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, heroism, rope trick",
        description = "On command, stores a held weapon within the gauntlets (up to 10 at once, each shown as an engraved image); retrieving a stored weapon is a swift action that returns it to the wearer's hand, storing whatever she was holding in its place (dropping it if there's no room). Only weapons can be stored. Three times per day on command, the gauntlets also affect the wearer as greater heroism.",
    )
    val ghostvisionGloves = MagicItemDef(
        id = "ue_ghostvision_gloves", name = "Ghostvision Gloves", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint divination and evocation", price = 4000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, detect undead, searing light, channel positive energy class ability",
        description = "Once per day as a standard action, activates for 10 rounds: the wearer sees all undead within 60 feet clearly (including ethereal or incorporeal undead hidden up to 5 feet into objects or walls); a wearer with channel positive energy can expend a use to make a ranged touch attack against one undead, dealing channel damage with d12s instead of d6s on a hit; while active, constructs and living creatures treat the wearer as blind.",
    )
    val giantFistGauntlets = MagicItemDef(
        id = "ue_giant_fist_gauntlets", name = "Giant Fist Gauntlets", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 20000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, enlarge person",
        description = "As a swift action, enlarges and hardens the wearer's hands for up to 20 rounds per day (not necessarily consecutive); an unarmed strike or natural attack hit with an enlarged hand lets her attempt a free bull rush.",
    )
    val glovesOfArcaneStriking = MagicItemDef(
        id = "ue_gloves_of_arcane_striking", name = "Gloves of Arcane Striking", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint transmutation", price = 5000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, Arcane Strike, magic weapon",
        description = "Usable only by a spellcaster with Arcane Strike: aiding another's attack roll also adds her Arcane Strike damage bonus to that ally's damage; a successful Arcane Strike attack also deals that bonus in matching damage type to adjacent enemies; aiding another's AC also adds the bonus to that ally's AC against the target.",
    )
    val glovesOfDueling = MagicItemDef(
        id = "ue_gloves_of_dueling", name = "Gloves of Dueling", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 15000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, greater magic weapon",
        description = "Grants a +4 bonus to CMD against disarm, sunder attempts on wielded weapons, and grip-loss effects (such as grease); the wearer doesn't drop held weapons when panicked or stunned. A wearer with the weapon training class feature using an appropriate weapon gets an extra +2 to that bonus.",
    )
    val glovesOfLarceny = MagicItemDef(
        id = "ue_gloves_of_larceny", name = "Gloves of Larceny", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 2500.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, creator must have 5 ranks in Sleight of Hand",
        description = "Grants a +5 competence bonus on Sleight of Hand checks.",
    )
    val glovesOfReconnaissance = MagicItemDef(
        id = "ue_gloves_of_reconnaissance", name = "Gloves of Reconnaissance", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint divination", price = 2000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, clairaudience/clairvoyance",
        description = "After being worn continuously for 24 hours, lets the wearer once per day place both hands on up to 5 feet of solid material to see and hear through it for up to 1 minute.",
    )
    val glovesOfShaping = MagicItemDef(
        id = "ue_gloves_of_shaping", name = "Gloves of Shaping", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 10000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, soften earth and stone, stone shape, transmute rock to mud",
        description = "Lets the wearer reshape hardness-8-or-lower materials (stone, wood, leather, etc.) by hand as though they were soft clay (roughly 1 cubic foot per round for crude shapes; fine detail needs more time and a Craft check); materials harder than 8 are treated as having half their hardness for shaping or damaging purposes. Only affects shaping done with the wearer's hands or handheld tools, and only when she wills it.",
    )
    val glovesOfTheCommandingConjurer = MagicItemDef(
        id = "ue_gloves_of_the_commanding_conjurer", name = "Gloves of the Commanding Conjurer", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate enchantment", price = 30000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, comprehend languages, control summoned creature (Ultimate Magic)",
        description = "The wearer's summoned creatures understand her as though sharing a language (one-way only); three times per day she can attempt to seize control of a summoned creature within 50 feet as control summoned creature (DC 16 Will).",
    )
    val glovesOfTheShortenedPath = MagicItemDef(
        id = "ue_gloves_of_the_shortened_path", name = "Gloves of the Shortened Path", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 27000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, teleport",
        description = "Once per day on command, extends the wearer's reach to a non-adjacent square within line of sight for 10 rounds: she can touch, attack, or manipulate anything there as though present (her arms and hands appear there too, exposing her to being targeted), using hand-held items or melee weapons; she can switch the targeted square as a swift action but can't transfer items between the squares, can't grapple or make ranged attacks from it, and anything threatening her in her real square automatically flanks her while she's using it. Blocked by anti-teleportation effects like dimensional anchor.",
    )
    val glowingGlove = MagicItemDef(
        id = "ue_glowing_glove", name = "Glowing Glove", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint universal", price = 2000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, arcane mark",
        description = "As a standard action, presses a luminous, wearer-shaped handprint (any color, visible from 60 feet, candle-bright) onto a surface, lasting 1 day.",
    )
    val glyphbaneGloves = MagicItemDef(
        id = "ue_glyphbane_gloves", name = "Glyphbane Gloves", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate abjuration", price = 9000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, dispel magic, find traps",
        description = "Grants a +5 competence bonus on Disable Device checks against magical traps; once per day, beating a glyph or rune-type trap's disarm DC by 10 or more lets the wearer change its trigger condition (to another condition the trap type allows) instead of disabling it.",
    )
    val healersGloves = MagicItemDef(
        id = "ue_healers_gloves", name = "Healer's Gloves", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 2500.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, creator must have 5 ranks in Heal",
        description = "Grants a +5 competence bonus on Heal checks.",
    )
    val ironCobraGauntlet = MagicItemDef(
        id = "ue_iron_cobra_gauntlet", name = "Iron Cobra Gauntlet", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 8000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, animate objects, discern location, geas/quest",
        description = "Up to three times per day, transforms into an obedient iron cobra for up to 1 hour per day total, leaving behind a bracelet that marks its wearer as the cobra's master; commanded to revert (a standard action) it returns to the master and reverts to gauntlet form, automatically melding with the bracelet on contact if its duration expires en route. Destroyed in gauntlet form it's gone for good; slain in cobra form it reverts but can't be reused for 24 hours. Its poison reservoir can be refilled in either form.",
    )
    val magnetistsGloves = MagicItemDef(
        id = "ue_magnetists_gloves", name = "Magnetist's Gloves", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint conjuration", price = 6000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, telekinesis",
        description = "Three times per day as a standard action with a hand free, attempts a disarm combat maneuver at range (30 feet) against a target's mostly-metal item; a success drops the item to the ground, moving one square closer to the wearer for every 5 the check beats the CMD (potentially landing in her square, where she can attempt a DC 10 Dexterity check to catch it).",
    )
    val pliantGloves = MagicItemDef(
        id = "ue_pliant_gloves", name = "Pliant Gloves", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "strong transmutation", price = 10000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, liquid form",
        description = "As a swift action, lengthens the wearer's arms for up to 10 rounds per day (not necessarily consecutive), granting 5 extra feet of reach at a -2 penalty on attack rolls (-4 with two-handed weapons); even without extending, grants a +5 enhancement bonus on Escape Artist checks and on Acrobatics checks to avoid falling damage. Hand-based natural attacks like claws still work while worn.",
    )
    val poisonersGloves = MagicItemDef(
        id = "ue_poisoners_gloves", name = "Poisoner's Gloves", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 5000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, touch injection",
        description = "Each glove can be loaded with a single dose of poison, potion, alchemical infusion, holy water, or similar harmless-to-the-glove liquid, delivered via a melee touch attack or hand-based unarmed or natural attack (personal-infusion targets get both a save and SR); each glove usable once per day, both usable in the same round with two-weapon fighting or multiple natural attacks; loading a glove is a full-round action that provokes attacks of opportunity.",
    )
    val shadowFalconersGlove = MagicItemDef(
        id = "ue_shadow_falconers_glove", name = "Shadow Falconer's Glove", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 8000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, shadow conjuration",
        description = "Once per day on command, sends a magical shadow-falcon effect at a target within 30 feet to attempt a disarm or steal combat maneuver (wielder's choice, CMB +16) without provoking; a stolen or disarmed item is delivered to the wearer's hand if it's empty, or dropped in an adjacent unoccupied square if not, after which the falcon vanishes.",
    )
    val spellstrikeGloves = MagicItemDef(
        id = "ue_spellstrike_gloves", name = "Spellstrike Gloves", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong (no school)", price = 8000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, creator must be a magus",
        description = "Three times per day, a magus wearer can treat a ranged spell that normally affects one or more creatures (not rays or other created effects) as having a 'touch' range, delivering it with her spellstrike ability against only the creature struck (any other normal targets are lost).",
    )
    val talonsOfLeng = MagicItemDef(
        id = "ue_talons_of_leng", name = "Talons of Leng", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong transmutation", price = 67000.0, slot = "hands",
        prerequisites = "Craft Magic Arms and Armor, Craft Wondrous Item, greater magic fang, insanity",
        description = "Grants a natural claw attack in each hand (1d4 for a Medium wearer, 1d3 for Small) with a +3 enhancement bonus on attack and damage rolls; a confirmed critical forces a DC 20 Will save or the target becomes permanently confused as insanity (mind-affecting). The wearer is immune to the confused condition but suffers a constant -2 Wisdom penalty while worn. Doesn't interfere with spellcasting, held items, or weapons.",
    )
    val trapspringersGloves = MagicItemDef(
        id = "ue_trapspringers_gloves", name = "Trapspringer's Gloves", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint divination", price = 4000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, find traps",
        description = "Grants a +5 competence bonus on Disable Device checks to disarm traps and a +1 luck bonus on saves against traps.",
    )
    val vampiricGloves = MagicItemDef(
        id = "ue_vampiric_gloves", name = "Vampiric Gloves", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "moderate necromancy", price = 18000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, bleed, vampiric touch",
        description = "Three times per day, casts vampiric touch or bleed; a held vampiric touch charge dissipates if the gloves are removed. Vampiric touch can instead be delivered as a 30-foot ranged touch attack, but only against a dying or already-bleeding target (a missed ranged attempt can still hold its charge); the wearer can also expend a use of vampiric touch to end her own bleed condition.",
    )

    val all: List<MagicItemDef> = listOf(
        apprenticesCheatingGloves, assistingGloves, challengersGloves, clawsOfTheIceBear,
        deliquescentGloves, engineersWorkgloves, formFixingGauntlets, gauntletOfRustGreater,
        gauntletsOfTheSkilledManeuver, gauntletsOfTheWeaponmaster, ghostvisionGloves,
        giantFistGauntlets, glovesOfArcaneStriking, glovesOfDueling, glovesOfLarceny,
        glovesOfReconnaissance, glovesOfShaping, glovesOfTheCommandingConjurer,
        glovesOfTheShortenedPath, glowingGlove, glyphbaneGloves, healersGloves, ironCobraGauntlet,
        magnetistsGloves, pliantGloves, poisonersGloves, shadowFalconersGlove, spellstrikeGloves,
        talonsOfLeng, trapspringersGloves, vampiricGloves,
    )
}

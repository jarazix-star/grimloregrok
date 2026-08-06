package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 5, "Wondrous Items" - Body Slot section (pages
 * 214-219). Core Rulebook's own WONDROUS library already includes 7 of this section's names
 * (Robe of Blending, Robe of Bones, Robe of Eyes, Robe of Scintillating Colors, Robe of Stars,
 * Robe of the Archmagi, Robe of Useful Items) - confirmed as exact-name matches against the
 * extracted headers and skipped, leaving 22 new body items.
 */
object UltimateEquipmentBodyItems {

    val blazingRobe = MagicItemDef(
        id = "ue_blazing_robe", name = "Blazing Robe", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate evocation", price = 11000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, Heighten Spell, resist energy, fireball",
        description = "Grants fire resistance 5 and +1 effective caster level for fire-descriptor spells; once per day on command it releases a 20-foot burst dealing 2d6 fire damage to others (DC 16 Reflex half).",
    )
    val bodywrapOfMightyStrikes = MagicItemDef(
        id = "ue_bodywrap_of_mighty_strikes", name = "Bodywrap of Mighty Strikes", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 3000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, greater magic fang, creator's caster level must be at least three times the bodywrap's bonus, plus any requirements of the melee weapon special abilities",
        description = "Once per round (twice at BAB +6, three at +11, four at +16), lets the wearer add a +1 to +7 enhancement bonus to one unarmed strike or natural attack's attack and damage roll, chosen before the roll and usable even off her turn (such as an attack of opportunity); it can also grant a melee weapon special ability usable on unarmed attacks (set at creation, counted toward the +7 cap alongside the enhancement bonus). Price scales with the total bonus, from 3,000 gp at +1 up to 147,000 gp at +7.",
        bonusEquivalent = 1,
    )
    val cassockOfTheClergy = MagicItemDef(
        id = "ue_cassock_of_the_clergy", name = "Cassock of the Clergy", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "moderate abjuration", price = 4600.0, slot = "body",
        prerequisites = "Craft Wondrous Item, bless, sanctuary, creator must be a divine spellcaster",
        description = "Functions as a divine focus; grants a +3 competence bonus on Charisma-based checks to influence creatures sharing the wearer's (or her deity's) alignment, and lets her cast bless and sanctuary (DC 11) once each per day and prepare one extra orison daily; a spontaneous divine caster can instead spend 1 hour in prayer once per day to gain an orison of her choice as a spell known for 24 hours.",
    )
    val corsetOfDireWitchcraft = MagicItemDef(
        id = "ue_corset_of_dire_witchcraft", name = "Corset of Dire Witchcraft", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate abjuration", price = 22000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, mage armor, creator must be a witch",
        description = "Grants a +4 armor bonus to AC; a witch wearer can enhance one known hex's caster level by +2 for 24 hours each day she communes with her familiar to prepare spells (ends early if the corset is removed or a different hex is enhanced).",
    )
    val corsetOfTheVishkanya = MagicItemDef(
        id = "ue_corset_of_the_vishkanya", name = "Corset of the Vishkanya", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 3000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, grease, squeeze",
        description = "As a free action, lets the wearer compress herself through tight spaces (as squeeze, Advanced Race Guide) for up to 10 rounds per day, gaining a +5 bonus on Escape Artist checks while doing so.",
    )
    val druidsVestment = MagicItemDef(
        id = "ue_druids_vestment", name = "Druid's Vestment", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 3750.0, slot = "body",
        prerequisites = "Craft Wondrous Item, polymorph or wild shape ability",
        description = "A wearer with the wild shape ability can use it one additional time per day.",
    )
    val eidolonAnchoringHarness = MagicItemDef(
        id = "ue_eidolon_anchoring_harness", name = "Eidolon Anchoring Harness", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate abjuration", price = 6000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, dimensional anchor",
        description = "Worn by an eidolon, lets it expend a use of its summoner's summon monster spell-like ability as a free action to remain on the Material Plane for 1 round whenever it would otherwise be forced back to its home plane (the summoner need not be conscious, but must be within 100 feet, and can refuse the expenditure); this can repeat each round the triggering condition persists.",
    )
    val gunmansDuster = MagicItemDef(
        id = "ue_gunmans_duster", name = "Gunman's Duster", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong abjuration", price = 36000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, Amateur Gunslinger or creator must be a gunslinger, bullet shield",
        description = "Grants a +4 armor bonus to AC and a +2 luck bonus to touch AC against firearm attacks; a gunslinger (or Amateur Gunslinger feat holder) wearer gains 1 extra grit point each day (not raising her maximum) and a +1 bonus to the dodge deed's AC bonus, while a non-gunslinger wearer can use the gunslinger's dodge deed once per day.",
    )
    val mnemonicVestment = MagicItemDef(
        id = "ue_mnemonic_vestment", name = "Mnemonic Vestment", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong transmutation", price = 5000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, mnemonic enhancer, creator must be able to spontaneously cast spells",
        description = "After being worn 24 consecutive hours, lets a spontaneous caster once per day expend a spell slot to cast a same-or-lower-level spell of the matching type (arcane/divine) directly from a written source she's carrying and can decipher, without consuming the source; activating it isn't an action, though casting the spell itself proceeds normally.",
    )
    val monksRobe = MagicItemDef(
        id = "ue_monks_robe", name = "Monk's Robe", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 13000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, righteous might or transformation",
        description = "A monk wearer's unarmed AC bonus and unarmed damage are treated as 5 levels higher, and a wearer with Stunning Fist gains one extra stunning attack per day; a non-monk wearer instead gains a 5th-level monk's unarmed AC bonus (without adding Wisdom) and unarmed damage.",
    )
    val otherworldlyKimono = MagicItemDef(
        id = "ue_otherworldly_kimono", name = "Otherworldly Kimono", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong conjuration", price = 67000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, Heighten Spell, maze, resistance",
        description = "Grants a +4 resistance bonus on saves and a +4 bonus on caster level checks; once per day the wearer can trap a creature within 60 feet into an extradimensional maze-like prison inside the kimono (no save) for up to 10 minutes, during which the trapped victim can attempt a DC 20 Intelligence check as a full-round action each round to escape, and the kimono's saving-throw and caster-level bonuses rise to +6 while a victim is held.",
    )
    val resplendentRobeOfTheThespian = MagicItemDef(
        id = "ue_resplendent_robe_of_the_thespian", name = "Resplendent Robe of the Thespian", category = MagicItemCategory.WONDROUS,
        casterLevel = 16, auraSchool = "strong (school varies)", price = 75000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, antimagic field, break enchantment, greater heroism, veil",
        description = "Disguises worn armor as normal clothing (as glamered armor); a bard wearer gains SR 18, a +4 resistance bonus on saves, and a +2 enhancement bonus on caster level checks to overcome spell resistance.",
    )
    val robeOfArcaneHeritage = MagicItemDef(
        id = "ue_robe_of_arcane_heritage", name = "Robe of Arcane Heritage", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate necromancy", price = 16000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, speak with dead, creator must be a sorcerer",
        description = "A sorcerer wearer treats her sorcerer level as 4 higher for determining which bloodline powers she can use and their effects.",
    )
    val robeOfComponents = MagicItemDef(
        id = "ue_robe_of_components", name = "Robe of Components", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 5000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, minor creation",
        description = "Functions as a spell component pouch, supplying any material components or foci the wearer needs (up to 50 gp worth per day of costly materials); anything it produces is usable only for spellcasting and vanishes if it leaves the wearer's person or once the spell is cast.",
    )
    val robeOfGates = MagicItemDef(
        id = "ue_robe_of_gates", name = "Robe of Gates", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong conjuration", price = 64000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, Maximize Spell, gate, summon eidolon",
        description = "Up to three times per day, a summoning spell or spell-like ability with a variable number of creatures instead summons the maximum possible (extras are wasted if there's no room), appearing adjacent to the wearer from the robe's folds; a summoner wearer can also call his eidolon to appear adjacent as a standard action once per day.",
    )
    val robeOfInfiniteTwine = MagicItemDef(
        id = "ue_robe_of_infinite_twine", name = "Robe of Infinite Twine", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 1000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, minor creation",
        description = "Produces up to 30 feet of twine or 10 feet of hemp rope per round without harm, or up to 150 feet/50 feet as an immediate action (giving the robe the broken condition and suppressing its power until repaired); material drawn stays connected to the robe until cut, becoming ordinary rope once removed.",
    )
    val robeOfNeedles = MagicItemDef(
        id = "ue_robe_of_needles", name = "Robe of Needles", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 1000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, bleed",
        description = "Sprouts six razor needles usable as thrown weapons (10-foot range increment) dealing 1 piercing plus 1 bleed damage on a hit; a lodged needle is destroyed when pulled out (a full-round action ending the bleed) or when a thrown attack misses, and all spent needles regrow each morning.",
    )
    val shockingRobe = MagicItemDef(
        id = "ue_shocking_robe", name = "Shocking Robe", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate abjuration and evocation", price = 11000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, Heighten Spell, resist energy, lightning bolt",
        description = "Grants electricity resistance 5 and +1 effective caster level for electricity-descriptor spells; once per day on command it releases a 20-foot burst dealing 2d6 electricity damage to others (DC 16 Reflex half).",
    )
    val smugglersCollapsibleRobe = MagicItemDef(
        id = "ue_smugglers_collapsible_robe", name = "Smuggler's Collapsible Robe", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 48000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, secret chest, magic aura, arcane eye",
        description = "On command, pulls the wearer and her non-living carried gear (up to max load) into an extradimensional space, leaving the robe collapsed and undetectable as magic; inside, she can breathe for up to 24 hours, see the area outside (without darkvision or blindsense), and can only leave with a thought as a free action (reappearing wearing the robe, unless there's no room); forced expulsion after 24 hours or if the robe is destroyed or suppressed leaves her dazed for 1 round.",
    )
    val sorcerersRobe = MagicItemDef(
        id = "ue_sorcerers_robe", name = "Sorcerer's Robe", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate evocation", price = 5000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, Quicken Spell-Like Ability, creator must be a sorcerer",
        description = "Up to three times per day, as a swift action before casting a spell, a sorcerer wearer can expend a use of her 1st-level bloodline power to apply its effect to one target of that spell (a successful save against the spell halves or negates the bloodline effect too).",
    )
    val voidfrostRobe = MagicItemDef(
        id = "ue_voidfrost_robe", name = "Voidfrost Robe", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate abjuration and evocation", price = 11000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, Heighten Spell, resist energy, cone of cold",
        description = "Grants cold resistance 5 and +1 effective caster level for cold-descriptor spells; once per day on command it releases a 20-foot burst dealing 2d6 cold damage to others (DC 16 Reflex half).",
    )
    val xornRobe = MagicItemDef(
        id = "ue_xorn_robe", name = "Xorn Robe", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 20000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, passwall, purify food and drink",
        description = "Grants a +5 bonus on Perception checks and lets the wearer earth glide through up to 20 feet of natural or worked stone per day (in 5-foot increments, not necessarily consecutive); she can also safely eat and digest gems, precious metals, and ore (100 gp worth sustains her for a day), becoming sickened for 24 hours if she removes the robe after such a meal (immediately cured by putting it back on).",
    )

    val all: List<MagicItemDef> = listOf(
        blazingRobe, bodywrapOfMightyStrikes, cassockOfTheClergy, corsetOfDireWitchcraft,
        corsetOfTheVishkanya, druidsVestment, eidolonAnchoringHarness, gunmansDuster,
        mnemonicVestment, monksRobe, otherworldlyKimono, resplendentRobeOfTheThespian,
        robeOfArcaneHeritage, robeOfComponents, robeOfGates, robeOfInfiniteTwine, robeOfNeedles,
        shockingRobe, smugglersCollapsibleRobe, sorcerersRobe, voidfrostRobe, xornRobe,
    )
}

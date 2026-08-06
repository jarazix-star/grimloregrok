package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 5, "Wondrous Items" - Headband Slot section (pages
 * 248-253). Core Rulebook's own WONDROUS library already includes 8 of this section's names
 * (Headband of Alluring Charisma, Headband of Inspired Wisdom, Headband of Mental Prowess,
 * Headband of Mental Superiority, Headband of Vast Intelligence, Phylactery of Faithfulness,
 * Phylactery of Negative Channeling, Phylactery of Positive Channeling) - confirmed as exact-name
 * matches and skipped, leaving 24 new headband items. One of those 24 (Headband of Aerial Agility)
 * was only found glued into another item's text by an inset sidebar table rather than as its own
 * header, but is genuinely new (not in Core's list either).
 */
object UltimateEquipmentHeadbandItems {

    val bandOfTheStalwartWarrior = MagicItemDef(
        id = "ue_band_of_the_stalwart_warrior", name = "Band of the Stalwart Warrior", category = MagicItemCategory.WONDROUS,
        casterLevel = 16, auraSchool = "strong abjuration", price = 14000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, remove fear",
        description = "Fear effects the wearer suffers are automatically capped at shaken (never frightened or panicked), and she gains a +2 competence bonus on Will saves against fear; a wearer with the bravery class feature treats her level as 4 higher for that feature.",
    )
    val deadMansHeadband = MagicItemDef(
        id = "ue_dead_mans_headband", name = "Dead Man's Headband", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint enchantment and abjuration", price = 3600.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, doom, shrink item",
        description = "Wearable as a normal headband or clipped onto other headgear; grants a +2 competence bonus on Intimidate checks and increases the DC of fear effects the wearer creates by +1. Attached to other headgear, that headgear can't be blown off or removed by environmental effects, and gains a +5 circumstance bonus to CMD against steal or sunder attempts targeting it.",
    )
    val headbandOfAerialAgility = MagicItemDef(
        id = "ue_headband_of_aerial_agility", name = "Headband of Aerial Agility", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 4500.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, Extend Spell, fly",
        description = "Grants an enhancement bonus to one mental ability score of +2, +4, or +6 (an Intelligence bonus also grants skill ranks as a headband of vast intelligence). The +2 tier treats the wearer's caster level as 1 higher for spells or extracts granting flight; the +4 tier adds three uses per day of fly on command; the +6 tier makes that fly usable at will. Price scales with the tier, from 4,500 gp at +2 up to 81,000 gp at +6.",
        bonusEquivalent = 2,
    )
    val headbandOfArcaneEnergy = MagicItemDef(
        id = "ue_headband_of_arcane_energy", name = "Headband of Arcane Energy", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong evocation", price = 20000.0, slot = "headband",
        prerequisites = "Arcane Blast, Arcane Shield, Craft Wondrous Item, prismatic spray",
        description = "Three times per day, the wearer can sacrifice a prepared or known arcane spell to create either a 30-foot ranged touch attack dealing 1d6 energy damage (her choice of cold, electricity, or fire) per level of the sacrificed spell, or a 1-round deflection bonus to AC equal to 2 + the sacrificed spell's level.",
    )
    val headbandOfCounterspelling = MagicItemDef(
        id = "ue_headband_of_counterspelling", name = "Headband of Counterspelling", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong abjuration", price = 20000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, spell turning",
        description = "Grants a +5 insight bonus on Spellcraft checks to identify a spell as it's cast; once per day, after identifying an incoming spell, the wearer can counter it by casting the matching spell as an immediate action instead of needing a readied action.",
    )
    val headbandOfDeathlessDevotion = MagicItemDef(
        id = "ue_headband_of_deathless_devotion", name = "Headband of Deathless Devotion", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint enchantment", price = 6400.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, heroism, stabilize",
        description = "Grants a +2 morale bonus on stabilization checks and on saves against effects with recurring saves (diseases, poisons, ongoing compulsions like dominate person or hold person); a samurai wearer treats her resolve ability as 2 class levels higher.",
    )
    val headbandOfFortunesFavor = MagicItemDef(
        id = "ue_headband_of_fortunes_favor", name = "Headband of Fortune's Favor", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint enchantment and evocation", price = 7700.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, ill omen or prayer",
        description = "Grants a +1 luck bonus on saving throws; any luck bonus or explicit good-luck effect the wearer gains (such as divine favor, prayer, a witch's fortune hex, or the Luck domain's bit of luck) lasts 1 round longer than normal (no effect on non-duration abilities like a stone of good luck).",
    )
    val headbandOfHavoc = MagicItemDef(
        id = "ue_headband_of_havoc", name = "Headband of Havoc", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint enchantment", price = 8000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, rage",
        description = "When a barbarian wearer rages, she selects one rage power that functions as though her barbarian level were 4 higher for its duration; once per day, when attacked or forced to save against a hostile effect, she can spend 2 rounds of rage to begin raging as an immediate action, active before the triggering attack resolves and lasting until the start of her next turn.",
    )
    val headbandOfIntuition = MagicItemDef(
        id = "ue_headband_of_intuition", name = "Headband of Intuition", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint divination", price = 7000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, augury",
        description = "Three times per day as a standard action, grants an augury-like answer about a proposed course of action, always yielding a meaningful reply.",
    )
    val headbandOfKiFocus = MagicItemDef(
        id = "ue_headband_of_ki_focus", name = "Headband of Ki Focus", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint abjuration", price = 5400.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, creator must have a ki pool",
        description = "Grants a +1 insight bonus (+2 with a ki focus weapon) on attack rolls for extra attacks bought with ki points, and immunity to the ninja's ki block trick or similar ki-blocking effects.",
    )
    val headbandOfKnucklebones = MagicItemDef(
        id = "ue_headband_of_knucklebones", name = "Headband of Knucklebones", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate necromancy", price = 27500.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, animate dead, command undead",
        description = "Up to three times per day, the wearer can use command undead, but only against zombies; once per day she can instead animate a single Medium zombie as animate dead.",
    )
    val headbandOfMentalResilience = MagicItemDef(
        id = "ue_headband_of_mental_resilience", name = "Headband of Mental Resilience", category = MagicItemCategory.WONDROUS,
        casterLevel = 16, auraSchool = "strong abjuration and transmutation", price = 64000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, eagle's splendor, fox's cunning, lesser restoration, owl's wisdom",
        description = "After 24 hours worn, grants 5 temporary points (not added to scores, no roll bonus) that absorb mental-ability (Intelligence, Wisdom, or Charisma) damage or drain before it touches the real scores, lost immediately if the headband is removed; also grants a +2 enhancement bonus to Intelligence, Wisdom, and Charisma and skill ranks as a +2 headband of vast intelligence. Temporary points lost to damage return after 24 hours; those lost to drain are gone for good.",
    )
    val headbandOfNinjutsu = MagicItemDef(
        id = "ue_headband_of_ninjutsu", name = "Headband of Ninjutsu", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint abjuration", price = 15000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, eagle's splendor, see invisibility",
        description = "Grants a +2 competence bonus on Bluff checks to feint and on reposition combat maneuver checks, and once per day lets the wearer attempt a feint or reposition as a swift action; also grants a +2 insight bonus on sneak attack rolls and lets her sneak attack concealed or totally concealed targets (miss chances still apply).",
    )
    val headbandOfPonderousRecollection = MagicItemDef(
        id = "ue_headband_of_ponderous_recollection", name = "Headband of Ponderous Recollection", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate divination and transmutation", price = 5100.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, know the enemy (Ultimate Magic)",
        description = "Grants a +2 enhancement bonus to Intelligence and skill ranks as a headband of vast intelligence (always in a Knowledge skill); three times per day as a swift action, reveals a target's abilities and weaknesses in stages: as though the wearer rolled a natural 5 on a Knowledge check immediately, a natural 10 at the start of her next turn, and a natural 15 the turn after that (her normal bonuses apply each time).",
    )
    val headbandOfSeduction = MagicItemDef(
        id = "ue_headband_of_seduction", name = "Headband of Seduction", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint enchantment and transmutation", price = 40000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, unnatural lust",
        description = "Grants a +2 competence bonus on Charisma-based checks against creatures of the wearer's type (+5 against her own subtype, if humanoid); once per day, the wearer can affect a creature as unnatural lust (Ultimate Magic), but lasting 10 minutes.",
    )
    val headbandOfUnshakeableResolve = MagicItemDef(
        id = "ue_headband_of_unshakeable_resolve", name = "Headband of Unshakeable Resolve", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate abjuration and transmutation", price = 5600.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, owl's wisdom, remove fear",
        description = "Grants a +2 enhancement bonus to Wisdom; up to three times per day as an immediate action, the wearer can reduce a fear effect she's suffering by one step (panicked to frightened, frightened to shaken, or shaken negated entirely).",
    )
    val hollywreathBand = MagicItemDef(
        id = "ue_hollywreath_band", name = "Hollywreath Band", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 5700.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, goodberry, plant growth",
        description = "Once per day, casts goodberry; any plant-affecting effect the wearer creates (including Plant domain powers) gains +1 caster level and +1 to its save DC.",
    )
    val huntersBand = MagicItemDef(
        id = "ue_hunters_band", name = "Hunter's Band", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint transmutation", price = 11000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, instant enemy (Advanced Player's Guide), tireless pursuit, creator must have 5 ranks in Survival",
        description = "Grants a +5 competence bonus on Survival checks and the continuous effect of tireless pursuit (Advanced Player's Guide); a ranger wearer gains +1 to her favored enemy attack roll bonus against all favored enemies (also applying to allies' attack bonus from the hunter's bond class feature, if she has it).",
    )
    val phylacteryOfTheShepherd = MagicItemDef(
        id = "ue_phylactery_of_the_shepherd", name = "Phylactery of the Shepherd", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint divination", price = 7000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, status",
        description = "Three times per day on command, checks on an ally within 30 feet as status; the wearer can instead spend a swift action to apply a channel energy or lay on hands use to the ally she's currently monitoring (within 30 feet), which ends the status effect.",
    )
    val serpentsBand = MagicItemDef(
        id = "ue_serpents_band", name = "Serpent's Band", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate conjuration and enchantment", price = 9000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, animal trance, hypnotism, speak with animals, summon nature's ally V",
        description = "Grants a +2 insight bonus on saves against emotion-descriptor effects (including fear); grants fluency in Draconic and lets the wearer converse with non-sentient reptilian animals or magical beasts as speak with animals, plus a +4 competence bonus on Handle Animal and wild empathy checks with such creatures.",
    )
    val shiftersHeadband = MagicItemDef(
        id = "ue_shifters_headband", name = "Shifter's Headband", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 4500.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, polymorph self",
        description = "Grants an enhancement bonus to one mental ability score of +2, +4, or +6 (an Intelligence bonus also grants skill ranks as a headband of vast intelligence). A wearer who changes form with magic gains cumulative extra benefits by tier: +2 treats her caster level as 1 higher for polymorph-subschool spells or extracts; +4 also lets her, once per day while under a polymorph effect, assume another form that effect allows as a standard action; +6 also grants DR 5/silver for 1 minute whenever she changes shape with a polymorph effect. Price scales with the tier, from 4,500 gp at +2 up to 39,000 gp at +6.",
        bonusEquivalent = 2,
    )
    val soulboundEye = MagicItemDef(
        id = "ue_soulbound_eye", name = "Soulbound Eye", category = MagicItemCategory.WONDROUS,
        casterLevel = 16, auraSchool = "strong necromancy", price = 30000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, scrying",
        description = "Implanted by pressing it to a willing or helpless creature's brow, forging a link letting the implanter (the 'master') see through the wearer's senses and communicate telepathically with her (neither works across planes); the wearer isn't compelled to obey, but the master can cast hold monster, modify memory, pain strike (Advanced Player's Guide), or suggestion through the link at any distance (the wearer gets normal saves and SR). Functions as a cursed item once implanted - removable only after remove curse or break enchantment, at which point it crumbles.",
    )
    val veiledEye = MagicItemDef(
        id = "ue_veiled_eye", name = "Veiled Eye", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 12000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, remove blindness/deafness",
        description = "Attaches to the wearer's forehead as an extra eye sharing her normal vision (low-light, darkvision, etc.); grants no benefit while her original eyes work, but if she's blinded or closes her eyes, she can see through it instead, taking a -2 penalty on ranged attacks and a +2 insight bonus on saves against gaze attacks while relying on it.",
    )
    val winterWolfHeadband = MagicItemDef(
        id = "ue_winter_wolf_headband", name = "Winter Wolf Headband", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 32000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, beast shape II, dragon's breath (Advanced Player's Guide), resist energy",
        description = "Grants cold resistance 10; once per day, lets the wearer become a Large white-furred wolf for 11 minutes; once per day (usable even while transformed) she can breathe a 30-foot cone of cold for 7d6 damage (DC 16 Reflex half).",
    )

    val all: List<MagicItemDef> = listOf(
        bandOfTheStalwartWarrior, deadMansHeadband, headbandOfAerialAgility, headbandOfArcaneEnergy,
        headbandOfCounterspelling, headbandOfDeathlessDevotion, headbandOfFortunesFavor,
        headbandOfHavoc, headbandOfIntuition, headbandOfKiFocus, headbandOfKnucklebones,
        headbandOfMentalResilience, headbandOfNinjutsu, headbandOfPonderousRecollection,
        headbandOfSeduction, headbandOfUnshakeableResolve, hollywreathBand, huntersBand,
        phylacteryOfTheShepherd, serpentsBand, shiftersHeadband, soulboundEye, veiledEye,
        winterWolfHeadband,
    )
}

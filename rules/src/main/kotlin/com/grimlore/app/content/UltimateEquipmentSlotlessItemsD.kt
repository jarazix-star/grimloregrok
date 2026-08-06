package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 5, "Wondrous Items" - Slotless Wondrous Items section
 * (pages 276-325), continued from [UltimateEquipmentSlotlessItemsC]. This file (D) covers Page of
 * Spell Knowledge through Snapleaf (21 entries). Pipes of Haunting, Pipes of Sounding, and Pipes of
 * the Sewers (all Core reprints) were confirmed and skipped, leaving only Pipes of Dissolution and
 * Pipes of Pain as new among this section's five "pipes" items. Page of Spell Knowledge and
 * Preserving Flask (both multi-tier "varies by spell level" items) are priced at their cheapest
 * (1st-level) tier with the other tiers noted in the description, matching Core's own established
 * precedent (e.g. pearl of power).
 */
object UltimateEquipmentSlotlessItemsD {

    val pageOfSpellKnowledge = MagicItemDef(
        id = "ue_page_of_spell_knowledge", name = "Page of Spell Knowledge", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong transmutation", price = 1000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be able to cast the spell contained in the page",
        description = "Contains one chosen arcane or divine spell; a spontaneous caster with that spell on her class list can use her spell slots to cast it as if it were one of her spells known. Priced by the spell's cleric or sorcerer/wizard level (or its highest level on any other list); this tier (1,000 gp) holds a 1st-level spell, scaling up to a 9th-level spell at 81,000 gp.",
    )
    val philterOfLove = MagicItemDef(
        id = "ue_philter_of_love", name = "Philter of Love", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong enchantment", price = 3000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, charm monster, permanency",
        description = "The drinker becomes helpful toward and falls in love with (romantically if possible, otherwise platonically) the first creature perceived after drinking, permanently until removed by break enchantment, dispel magic, limited wish, miracle, remove curse, or wish.",
    )
    val pipesOfDissolution = MagicItemDef(
        id = "ue_pipes_of_dissolution", name = "Pipes of Dissolution", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration", price = 12000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, dispel magic",
        description = "Activated with a DC 15 Perform (wind instruments) check, grants creatures within 30 feet a +2 competence bonus on caster level checks to dispel magic and overcome spell resistance; sustaining it requires a move action and a new Perform check each round at +1 DC, ending on failure or when the player stops (with a 1-hour cooldown after).",
    )
    val pipesOfPain = MagicItemDef(
        id = "ue_pipes_of_pain", name = "Pipes of Pain", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate enchantment", price = 12000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, sound burst, creator must have the bardic performance class ability",
        description = "A DC 15 Perform (wind instruments) check fascinates creatures within 30 feet for as long as played (DC 14 Will negates, the player immune); for 2d4 rounds after playing stops, fascinated creatures take 1d4 damage per round and gain sonic vulnerability on any noise (unless totally silent), becoming merely shaken by noise thereafter as a lingering curse effect.",
    )
    val polymorphicPouch = MagicItemDef(
        id = "ue_polymorphic_pouch", name = "Polymorphic Pouch", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 5000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, polymorph, secret chest",
        description = "A small bag of holding (4 cubic feet / 40 lbs.) that never merges with its bearer's body when she polymorphs or wild shapes, instead automatically relocating to an accessible spot so she can access it while transformed.",
    )
    val prayerWheelOfEthicalStrength = MagicItemDef(
        id = "ue_prayer_wheel_of_ethical_strength", name = "Prayer Wheel of Ethical Strength", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, align weapon",
        description = "Holding its spindle while meditating or resting to regain ki attunes the bearer's ki strikes to count as good or evil (matching the wheel's sacred or profane mantras) instead of lawful for overcoming damage reduction, until his next rest; usable only by creatures with lawfully-aligned ki strikes, one attunement at a time each way.",
    )
    val preservingFlask = MagicItemDef(
        id = "ue_preserving_flask", name = "Preserving Flask", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong abjuration", price = 1000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be able to create alchemical extracts of the extract level to be stored",
        description = "Preserves one alchemical extract or infusion (not mutagens) indefinitely at its original duration and caster level, counting against extracts per day only on the day prepared. This tier (1,000 gp) stores a 1st-level extract, scaling up to a 6th-level extract at 36,000 gp.",
    )
    val pyxesOfRedirectedFocus = MagicItemDef(
        id = "ue_pyxes_of_redirected_focus", name = "Pyxes of Redirected Focus", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 1000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, prayer",
        description = "Once per day, a cleric (or other domain-granting class) can swap one prepared domain spell for the same-level domain spell from her other domain; has no effect on a caster with fewer than two domains.",
    )
    val racingBroomOfFlying = MagicItemDef(
        id = "ue_racing_broom_of_flying", name = "Racing Broom of Flying", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 30000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, haste, overland flight, permanency",
        description = "Functions as a broom of flying, but as a swift action can fly at 60 feet (200 lbs.) or 40 feet (400 lbs.) for up to 9 minutes per day (each minute draining 1 hour of its daily flight time); as a swift action the rider may instead spend 5 hours of flight time for a 1-round burst at 120 feet (200 lbs.) or 80 feet (400 lbs.), after which there is a 50% chance the broom gains the broken condition.",
    )
    val restlessLockpicks = MagicItemDef(
        id = "ue_restless_lockpicks", name = "Restless Lockpicks", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 8000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, knock, mage hand",
        description = "Masterwork mithral thieves' tools that, once set to a Disable Device attempt (a standard action to start), continue working unattended using the bearer's skill bonus while she acts freely elsewhere; they can animate up to 10 rounds per day, can take 10 but not take 20, and remain in place at the device until removed.",
    )
    val ropeOfKnots = MagicItemDef(
        id = "ue_rope_of_knots", name = "Rope of Knots", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 6000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate rope",
        description = "A 100-foot rope with all the functions of a rope of climbing, which can also knot itself on command into any structure buildable from 100 feet of rope (a 25-foot bridge, a 10-foot net or hammock, a 40-foot ladder) in up to 10 rounds, or half that to recoil; has hardness 1, 20 hp, and repairs 2 hp per 10 minutes.",
    )
    val scabbardOfHoning = MagicItemDef(
        id = "ue_scabbard_of_honing", name = "Scabbard of Honing", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, mending",
        description = "Resizes to fit any bladed weapon; sheathing a nonmagical weapon in it for 1 minute hones its edge as if freshly whetstoned.",
    )
    val scabbardOfStanching = MagicItemDef(
        id = "ue_scabbard_of_stanching", name = "Scabbard of Stanching", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 5000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, cure light wounds",
        description = "Fits any bladed slashing weapon; while worn, automatically stanches any bleed effect the wearer suffers, unless that effect requires a DC 16 or higher caster level or Heal check to stop.",
    )
    val scabbardOfVigor = MagicItemDef(
        id = "ue_scabbard_of_vigor", name = "Scabbard of Vigor", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 1800.0, slot = "none",
        prerequisites = "Craft Wondrous Item, greater magic weapon",
        description = "Once per day, as part of drawing the sheathed weapon, endows it with a temporary enhancement bonus to attack and damage rolls: +4 for 1 round, +3 for 3 rounds, +2 for 5 rounds, or +1 for 10 rounds (the wearer's choice).",
    )
    val schoolOfEyes = MagicItemDef(
        id = "ue_school_of_eyes", name = "School of Eyes", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate divination", price = 5000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, prying eyes",
        description = "A flask that, drunk whole, causes 1d4+1 Tiny eye-fish (functioning as prying eyes, stunning the drinker for 1 round as each batch emerges) to crawl from the drinker's flesh every 1d6x10 minutes up to 1d4+10 total; while at least three linger in the drinker's square he gains a +10 competence bonus on sight-based Perception, and the fish persist until destroyed or 10 hours pass.",
    )
    val seekersSight = MagicItemDef(
        id = "ue_seekers_sight", name = "Seeker's Sight", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate divination", price = 12000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, true seeing",
        description = "Attached to a two-handed firearm (removable as a full-round action), lets its wielder spend a full-round action to either locate an invisible creature in line of sight or fire a single shot ignoring the invisibility of a creature she knows is present.",
    )
    val seersTea = MagicItemDef(
        id = "ue_seers_tea", name = "Seer's Tea", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint divination", price = 550.0, slot = "none",
        prerequisites = "Craft Wondrous Item, augury or divination",
        description = "Brewed unfiltered and drunk, grants the benefits of an augury spell by reading the leaf patterns; the unbrewed tea can also serve as a material component for casting augury without a focus, in which case the caster instead receives divination-quality information.",
    )
    val sheathOfBladestealth = MagicItemDef(
        id = "ue_sheath_of_bladestealth", name = "Sheath of Bladestealth", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint illusion", price = 5000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, invisibility",
        description = "Fits any bladed slashing weapon; a sheathed weapon and the sheath both turn invisible until drawn, granting a +5 bonus on Sleight of Hand checks to conceal it (though touch can still detect it, and normal invisibility-revealing effects work normally).",
    )
    val shroudOfDisintegration = MagicItemDef(
        id = "ue_shroud_of_disintegration", name = "Shroud of Disintegration", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 3300.0, slot = "none",
        prerequisites = "Craft Wondrous Item, disintegrate",
        description = "Burial wrappings that, when a body is placed inside and a command word spoken, turn the body to dust; usable once, after which the wrappings become ordinary cloth.",
    )
    val singingBellOfStriking = MagicItemDef(
        id = "ue_singing_bell_of_striking", name = "Singing Bell of Striking", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 6000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, versatile weapon (Advanced Player's Guide)",
        description = "Played while meditating or resting to regain ki, attunes the bearer's ki strikes to count as cold iron or silver (matching the bell's material) instead of magic for overcoming damage reduction, until his next rest; usable only by creatures whose ki strikes normally act as magic, one attunement at a time each way.",
    )
    val snapleaf = MagicItemDef(
        id = "ue_snapleaf", name = "Snapleaf", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 750.0, slot = "none",
        prerequisites = "Craft Wondrous Item, feather fall, invisibility",
        description = "Snapped as an immediate action while falling, simultaneously grants feather fall and invisibility with independent durations (ending one early does not affect the other); the two effects cannot be triggered separately, and the item is consumed on use.",
    )

    val all: List<MagicItemDef> = listOf(
        pageOfSpellKnowledge, philterOfLove, pipesOfDissolution, pipesOfPain, polymorphicPouch,
        prayerWheelOfEthicalStrength, preservingFlask, pyxesOfRedirectedFocus, racingBroomOfFlying,
        restlessLockpicks, ropeOfKnots, scabbardOfHoning, scabbardOfStanching, scabbardOfVigor,
        schoolOfEyes, seekersSight, seersTea, sheathOfBladestealth, shroudOfDisintegration,
        singingBellOfStriking, snapleaf,
    )
}

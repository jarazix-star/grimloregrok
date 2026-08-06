package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 4, "Staves" (pages 192-203), the last section of the
 * chapter. Core Rulebook's own staff table (21 entries, mostly the eight school staves plus named
 * ones like Staff of Power/Life/Passage) was already ingested into `CoreMagicItems.kt`; all 21
 * names were found among the extracted headers and skipped, leaving 53 new staves.
 *
 * Descriptions follow the terse "casts X (N charge); Y (N charges)" convention Core's own simpler
 * staff entries already use in this codebase (e.g. `staff_of_fire`, `staff_of_healing`), grouping
 * spells by charge cost; staves with extra non-spell abilities (weapon forms, ability bonuses,
 * special triggered effects) get a short prefix/suffix sentence for those, matching how Core's own
 * more complex staves (`staff_of_power`, `staff_of_the_woodlands`) are condensed. `slot = "none"`
 * matches Core's own staff entries.
 */
object UltimateEquipmentStaves {

    val animateStaff = MagicItemDef(
        id = "ue_animate_staff", name = "Animate Staff", category = MagicItemCategory.STAFF,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 49800.0, slot = "none",
        prerequisites = "Craft Staff, animate objects, make whole, mending",
        description = "Casts make whole or mending (1 charge each); or animate objects (2 charges). Once per day it can also become a Medium animated object with the metal special ability for up to 10 minutes; if destroyed in that form it reverts to a staff, drained of all charges.",
    )
    val chaoticStaff = MagicItemDef(
        id = "ue_chaotic_staff", name = "Chaotic Staff", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate evocation", price = 29600.0, slot = "none",
        prerequisites = "Craft Staff, align weapon, chaos hammer, detect evil, magic circle against law",
        description = "Casts align weapon (chaos only) or detect law (1 charge each); or chaos hammer or magic circle against law (2 charges each).",
    )
    val dragonStaff = MagicItemDef(
        id = "ue_dragon_staff", name = "Dragon Staff", category = MagicItemCategory.STAFF,
        casterLevel = 13, auraSchool = "strong transmutation", price = 81000.0, slot = "none",
        prerequisites = "Craft Staff, alter self, dragon's breath, fly, form of the dragon II, protection from energy",
        description = "Linked to one type of chromatic dragon (black, blue, green, red, or white), whose energy type and form all spells cast from the staff must match. Casts fly or protection from energy (1 charge each); dragon's breath (2 charges); or form of the dragon II (4 charges). Grants the wielder a +2 natural armor bonus and a primary bite attack (1d8 for a Medium wielder) as a polymorph effect.",
    )
    val hereticsBane = MagicItemDef(
        id = "ue_heretics_bane", name = "Heretic's Bane", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate enchantment", price = 32000.0, slot = "none",
        prerequisites = "Craft Staff, castigate, command, denounce, zone of truth",
        description = "Casts castigate, command, or zone of truth (1 charge each); or denounce (2 charges).",
    )
    val holyStaff = MagicItemDef(
        id = "ue_holy_staff", name = "Holy Staff", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate evocation", price = 29600.0, slot = "none",
        prerequisites = "Craft Staff, align weapon, detect evil, holy smite, magic circle against evil",
        description = "Casts align weapon (good only) or detect evil (1 charge each); or holy smite or magic circle against evil (2 charges each).",
    )
    val lawfulStaff = MagicItemDef(
        id = "ue_lawful_staff", name = "Lawful Staff", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate evocation", price = 29600.0, slot = "none",
        prerequisites = "Craft Staff, align weapon, detect chaos, magic circle against chaos, order's wrath",
        description = "Casts align weapon (lawful only) or detect chaos (1 charge each); or magic circle against chaos or order's wrath (2 charges each).",
    )
    val musicalStaff = MagicItemDef(
        id = "ue_musical_staff", name = "Musical Staff", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate evocation", price = 32000.0, slot = "none",
        prerequisites = "Craft Staff, ghost sound, piercing shriek, sculpt sound, wall of sound",
        description = "Casts ghost sound or piercing shriek (1 charge each); or sculpt sound or wall of sound (2 charges each). As a swift action it can transform into a string or wind instrument (reverting as a free action), granting a +5 competence bonus on Perform checks while spellcasting still works.",
    )
    val staffOfAccompaniment = MagicItemDef(
        id = "ue_staff_of_accompaniment", name = "Staff of Accompaniment", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate evocation and transmutation", price = 14800.0, slot = "none",
        prerequisites = "Craft Staff, allegro, chord of shards, saving finale",
        description = "Grants a +2 competence bonus on Perform checks made while using bardic performance. Casts chord of shards or saving finale (1 charge each); or allegro (2 charges).",
    )
    val staffOfAcid = MagicItemDef(
        id = "ue_staff_of_acid", name = "Staff of Acid", category = MagicItemCategory.STAFF,
        casterLevel = 11, auraSchool = "moderate conjuration", price = 28600.0, slot = "none",
        prerequisites = "Craft Staff, acid arrow, acid fog, corrosive touch",
        description = "Casts corrosive touch (1 charge); acid arrow (2 charges); or acid fog (3 charges).",
    )
    val staffOfAspects = MagicItemDef(
        id = "ue_staff_of_aspects", name = "Staff of Aspects", category = MagicItemCategory.STAFF,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 37600.0, slot = "none",
        prerequisites = "Craft Magic Arms and Armor, Craft Staff, aspect of the bear, aspect of the falcon, aspect of the stag, aspect of the wolf",
        description = "+1/+1 quarterstaff. Casts aspect of the bear or aspect of the falcon (1 charge each); aspect of the stag (2 charges); or aspect of the wolf (3 charges) (all Advanced Player's Guide).",
    )
    val staffOfAuthority = MagicItemDef(
        id = "ue_staff_of_authority", name = "Staff of Authority", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate (school varies)", price = 23000.0, slot = "none",
        prerequisites = "Craft Staff, forced quiet, interrogation, oppressive boredom",
        description = "+1/+1 quarterstaff. Casts forced quiet or interrogation (1 charge each); or oppressive boredom (2 charges) (all Ultimate Magic).",
    )
    val staffOfBelittling = MagicItemDef(
        id = "ue_staff_of_belittling", name = "Staff of Belittling", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 20000.0, slot = "none",
        prerequisites = "Craft Staff, mass reduce person, reduce animal, reduce person, shrink item",
        description = "Casts reduce person (1 charge); reduce animal or shrink item (2 charges each); or mass reduce person (4 charges).",
    )
    val staffOfBlessedRelief = MagicItemDef(
        id = "ue_staff_of_blessed_relief", name = "Staff of Blessed Relief", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "faint conjuration", price = 7200.0, slot = "none",
        prerequisites = "Craft Staff, bless, create water, stabilize",
        description = "Casts create water or stabilize (1 charge each); or bless (2 charges).",
    )
    val staffOfBolstering = MagicItemDef(
        id = "ue_staff_of_bolstering", name = "Staff of Bolstering", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 41600.0, slot = "none",
        prerequisites = "Craft Staff, bear's endurance, bull's strength, cat's grace, greater magic weapon",
        description = "Casts bear's endurance, bull's strength, cat's grace, or greater magic weapon (1 charge each).",
    )
    val staffOfCacklingWrath = MagicItemDef(
        id = "ue_staff_of_cackling_wrath", name = "Staff of Cackling Wrath", category = MagicItemCategory.STAFF,
        casterLevel = 9, auraSchool = "moderate (school varies)", price = 56700.0, slot = "none",
        prerequisites = "Craft Staff, baleful polymorph, bestow curse, blindness/deafness, charm person, hold person, inflict moderate wounds, vampiric touch",
        description = "Casts blindness/deafness, charm person, hold person, or inflict moderate wounds (1 charge each); or baleful polymorph, bestow curse, or vampiric touch (2 charges each).",
    )
    val staffOfCourage = MagicItemDef(
        id = "ue_staff_of_courage", name = "Staff of Courage", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate enchantment", price = 20800.0, slot = "none",
        prerequisites = "Craft Staff, bless, prayer, remove fear, remove paralysis",
        description = "Casts bless or remove fear (1 charge each); or prayer or remove paralysis (2 charges each).",
    )
    val staffOfCurses = MagicItemDef(
        id = "ue_staff_of_curses", name = "Staff of Curses", category = MagicItemCategory.STAFF,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 43500.0, slot = "none",
        prerequisites = "Craft Magic Arms and Armor, Craft Staff, baleful polymorph, bestow curse, blindness/deafness, ill omen",
        description = "+1/+1 quarterstaff. Casts blindness/deafness or ill omen (1 charge each; Advanced Player's Guide for ill omen); or baleful polymorph or bestow curse (2 charges each). On a melee hit, the wielder can expend 1 charge to curse the target for rounds equal to the staff's remaining charges: -2 on saves against spells cast from the staff and -2 AC against the staff's attacks.",
    )
    val staffOfDarkFlame = MagicItemDef(
        id = "ue_staff_of_dark_flame", name = "Staff of Dark Flame", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate evocation and necromancy", price = 47000.0, slot = "none",
        prerequisites = "Craft Magic Arms and Armor, Craft Staff, animate dead, false life, fireball, ray of enfeeblement, scorching ray",
        description = "+1 flaming quarterstaff (only one end enhanced), retaining the flaming property even with no charges left. Casts false life, ray of enfeeblement, or scorching ray (1 charge each); fireball (2 charges); or animate dead (3 charges).",
    )
    val staffOfEidolons = MagicItemDef(
        id = "ue_staff_of_eidolons", name = "Staff of Eidolons", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate conjuration and transmutation", price = 14400.0, slot = "none",
        prerequisites = "Craft Staff, lesser evolution surge, lesser rejuvenate eidolon, unfetter",
        description = "Casts lesser rejuvenate eidolon or unfetter (1 charge each; Advanced Player's Guide); or lesser evolution surge (2 charges; Advanced Player's Guide).",
    )
    val staffOfElectricity = MagicItemDef(
        id = "ue_staff_of_electricity", name = "Staff of Electricity", category = MagicItemCategory.STAFF,
        casterLevel = 11, auraSchool = "moderate evocation", price = 31900.0, slot = "none",
        prerequisites = "Craft Staff, chain lightning, lightning bolt, shocking grasp",
        description = "Casts shocking grasp (1 charge); lightning bolt (2 charges); or chain lightning (3 charges).",
    )
    val staffOfFeastAndFamine = MagicItemDef(
        id = "ue_staff_of_feast_and_famine", name = "Staff of Feast and Famine", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 20800.0, slot = "none",
        prerequisites = "Craft Staff, create water, cup of dust, feast of ashes, goodberry, purify food and drink",
        description = "Casts create water, goodberry, or purify food and drink (1 charge each); or cup of dust or feast of ashes (2 charges each; Advanced Player's Guide).",
    )
    val staffOfHeavenAndEarth = MagicItemDef(
        id = "ue_staff_of_heaven_and_earth", name = "Staff of Heaven and Earth", category = MagicItemCategory.STAFF,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 54000.0, slot = "none",
        prerequisites = "Craft Staff, air walk, control winds, gust of wind, spike stones, stone shape",
        description = "Casts gust of wind or stone shape (1 charge each); or air walk, control winds, or spike stones (2 charges each).",
    )
    val staffOfHoarding = MagicItemDef(
        id = "ue_staff_of_hoarding", name = "Staff of Hoarding", category = MagicItemCategory.STAFF,
        casterLevel = 11, auraSchool = "moderate (school varies)", price = 55866.0, slot = "none",
        prerequisites = "Craft Staff, identify, legend lore, locate object, magic aura, secret chest",
        description = "Casts identify, locate object, or magic aura (1 charge each); secret chest (2 charges); or legend lore (3 charges).",
    )
    val staffOfHungryShadows = MagicItemDef(
        id = "ue_staff_of_hungry_shadows", name = "Staff of Hungry Shadows", category = MagicItemCategory.STAFF,
        casterLevel = 13, auraSchool = "strong (school varies)", price = 69300.0, slot = "none",
        prerequisites = "Craft Staff, darkness, enervation, planar binding, ray of enfeeblement, summon monster V, vampiric touch",
        description = "Casts darkness, ray of enfeeblement, or vampiric touch (1 charge each); enervation or summon shadow (as summon monster V but only a single shadow, 2 charges each); or call devourer (as planar binding but only a single devourer, 3 charges).",
    )
    val staffOfJourneys = MagicItemDef(
        id = "ue_staff_of_journeys", name = "Staff of Journeys", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate (school varies)", price = 27200.0, slot = "none",
        prerequisites = "Craft Staff, detect snares and pits, endure elements, freedom of movement, longstrider, pass without trace",
        description = "Casts detect snares and pits, endure elements, longstrider, or pass without trace (1 charge each); or freedom of movement (2 charges).",
    )
    val staffOfManyRays = MagicItemDef(
        id = "ue_staff_of_many_rays", name = "Staff of Many Rays", category = MagicItemCategory.STAFF,
        casterLevel = 11, auraSchool = "moderate evocation and necromancy", price = 57200.0, slot = "none",
        prerequisites = "Craft Staff, disintegrate, enervation, ray of enfeeblement, ray of exhaustion, scorching ray",
        description = "Casts ray of enfeeblement, ray of exhaustion, or scorching ray (1 charge each); enervation (2 charges); or disintegrate (3 charges).",
    )
    val staffOfMinorArcana = MagicItemDef(
        id = "ue_staff_of_minor_arcana", name = "Staff of Minor Arcana", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate abjuration and evocation", price = 8000.0, slot = "none",
        prerequisites = "Craft Staff, magic missile, shield",
        description = "Casts shield (1 charge); or magic missile (2 charges).",
    )
    val staffOfMithralMight = MagicItemDef(
        id = "ue_staff_of_mithral_might", name = "Staff of Mithral Might", category = MagicItemCategory.STAFF,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 58000.0, slot = "none",
        prerequisites = "Craft Magic Arms and Armor, Craft Staff, bull's strength, enlarge person, flesh to stone, fox's cunning, telekinesis",
        description = "+2/+2 quarterstaff granting a +2 enhancement bonus to Intelligence; both properties persist even with no charges left. Casts bull's strength or enlarge person (1 charge each); telekinesis (3 charges); or flesh to stone (4 charges).",
    )
    val staffOfObstacles = MagicItemDef(
        id = "ue_staff_of_obstacles", name = "Staff of Obstacles", category = MagicItemCategory.STAFF,
        casterLevel = 9, auraSchool = "moderate (school varies)", price = 52850.0, slot = "none",
        prerequisites = "Craft Staff, arcane lock, grease, wall of fire, wall of ice, wall of stone, wind wall",
        description = "Casts arcane lock, grease, or wind wall (1 charge each); wall of fire or wall of ice (2 charges each); or wall of stone (3 charges).",
    )
    val staffOfOneHundredHands = MagicItemDef(
        id = "ue_staff_of_one_hundred_hands", name = "Staff of One Hundred Hands", category = MagicItemCategory.STAFF,
        casterLevel = 17, auraSchool = "strong evocation", price = 180200.0, slot = "none",
        prerequisites = "Craft Staff, clenched fist, crushing hand, forceful hand, grasping hand, interposing hand, mage hand",
        description = "Casts mage hand at will. Also casts forceful hand or interposing hand (1 charge each); clenched fist or grasping hand (2 charges each); or crushing hand (3 charges).",
    )
    val staffOfPerformance = MagicItemDef(
        id = "ue_staff_of_performance", name = "Staff of Performance", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate (school varies)", price = 48800.0, slot = "none",
        prerequisites = "Craft Staff, calm emotions, enthrall, glibness, hypnotic pattern, major image, pyrotechnics, sculpt sound",
        description = "Casts calm emotions, glibness, hypnotic pattern, or pyrotechnics (1 charge each); or enthrall, major image, or sculpt sound (2 charges each).",
    )
    val staffOfRadiance = MagicItemDef(
        id = "ue_staff_of_radiance", name = "Staff of Radiance", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate evocation", price = 23200.0, slot = "none",
        prerequisites = "Craft Staff, daylight, glitterdust, light, searing light",
        description = "Continuously sheds light as the light spell (togglable as a swift action). Casts glitterdust (1 charge); or daylight or searing light (2 charges each).",
    )
    val staffOfRevelations = MagicItemDef(
        id = "ue_staff_of_revelations", name = "Staff of Revelations", category = MagicItemCategory.STAFF,
        casterLevel = 9, auraSchool = "moderate divination", price = 51008.0, slot = "none",
        prerequisites = "Craft Staff, augury, commune, divination, speak with dead",
        description = "Casts augury or speak with dead (1 charge each); divination (2 charges); or commune (3 charges).",
    )
    val staffOfRigor = MagicItemDef(
        id = "ue_staff_of_rigor", name = "Staff of Rigor", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate (school varies)", price = 20800.0, slot = "none",
        prerequisites = "Craft Staff, align weapon, bane, cause fear, command, magic weapon",
        description = "Casts bane, cause fear, command, or magic weapon (1 charge each); or align weapon (2 charges).",
    )
    val staffOfShrieking = MagicItemDef(
        id = "ue_staff_of_shrieking", name = "Staff of Shrieking", category = MagicItemCategory.STAFF,
        casterLevel = 10, auraSchool = "moderate evocation", price = 36000.0, slot = "none",
        prerequisites = "Craft Staff, shatter, shout, sound burst",
        description = "Casts shatter or sound burst (1 charge each); or shout (2 charges).",
    )
    val staffOfSlumber = MagicItemDef(
        id = "ue_staff_of_slumber", name = "Staff of Slumber", category = MagicItemCategory.STAFF,
        casterLevel = 9, auraSchool = "moderate (school varies)", price = 81766.0, slot = "none",
        prerequisites = "Craft Staff, deep slumber, dream, nightmare, symbol of sleep, ray of exhaustion, waves of fatigue",
        description = "Casts deep slumber or ray of exhaustion (1 charge each); dream, nightmare, or waves of fatigue (2 charges each); or symbol of sleep (3 charges).",
    )
    val staffOfSouls = MagicItemDef(
        id = "ue_staff_of_souls", name = "Staff of Souls", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate (school varies)", price = 32800.0, slot = "none",
        prerequisites = "Craft Staff, death ward, deathwatch, detect undead, gentle repose, speak with dead",
        description = "Casts deathwatch, detect undead, or gentle repose (1 charge each); or death ward or speak with dead (2 charges each).",
    )
    val staffOfSpeaking = MagicItemDef(
        id = "ue_staff_of_speaking", name = "Staff of Speaking", category = MagicItemCategory.STAFF,
        casterLevel = 13, auraSchool = "strong enchantment", price = 57200.0, slot = "none",
        prerequisites = "Craft Staff, denounce, glibness, mass suggestion, suggestion, tongues",
        description = "Casts suggestion or tongues (1 charge each); denounce (Advanced Player's Guide) or glibness (2 charges each); or mass suggestion (4 charges).",
    )
    val staffOfSpiders = MagicItemDef(
        id = "ue_staff_of_spiders", name = "Staff of Spiders", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate conjuration and transmutation", price = 30200.0, slot = "none",
        prerequisites = "Craft Magic Arms and Armor, Craft Staff, spider climb, summon monster III, web",
        description = "+1/+1 quarterstaff. Casts spider climb or web (1 charge each); or summon spider (as summon monster III but only 1d3 giant spiders, 2 charges).",
    )
    val staffOfStealth = MagicItemDef(
        id = "ue_staff_of_stealth", name = "Staff of Stealth", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate illusion", price = 39300.0, slot = "none",
        prerequisites = "Craft Staff, disguise self, greater invisibility, invisibility, nondetection",
        description = "Casts disguise self, invisibility, or nondetection (1 charge each); or greater invisibility (2 charges).",
    )
    val staffOfTheAvenger = MagicItemDef(
        id = "ue_staff_of_the_avenger", name = "Staff of the Avenger", category = MagicItemCategory.STAFF,
        casterLevel = 10, auraSchool = "moderate evocation", price = 37310.0, slot = "none",
        prerequisites = "Craft Magic Arms and Armor, Craft Staff, bless weapon, discern lies, holy sword, shield other",
        description = "As a swift action it can transform into a +2 lance (reverting as a free action) while retaining its other powers. Casts bless weapon (cast on the staff only) or shield other (1 charge each); discern lies (2 charges); or holy sword (cast on the staff only, 4 charges).",
    )
    val staffOfTheHierophant = MagicItemDef(
        id = "ue_staff_of_the_hierophant", name = "Staff of the Hierophant", category = MagicItemCategory.STAFF,
        casterLevel = 15, auraSchool = "strong (school varies)", price = 220000.0, slot = "none",
        prerequisites = "Craft Magic Arms and Armor, Craft Staff, bless, cure critical wounds, cure moderate wounds, flame strike, freedom of movement, heightened hold person, prayer, righteous might, searing light, true resurrection, true seeing",
        description = "+2/+2 quarterstaff granting a +2 luck bonus to AC and saves; expending 1 charge as a free action doubles the staff's damage (x3 on a critical) for 1 round. Casts bless, cure moderate wounds, freedom of movement, hold person (heightened to 5th level), prayer, or searing light (1 charge each); or cure critical wounds, flame strike, righteous might, or true seeing (2 charges each). Once, the wielder can vanish the staff to cast true resurrection on a dead creature, then gain a +2 luck bonus on ability checks, attack rolls, saves, and skill checks for 1 day.",
    )
    val staffOfTheMaster = MagicItemDef(
        id = "ue_staff_of_the_master", name = "Staff of the Master", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate necromancy", price = 30000.0, slot = "none",
        prerequisites = "Craft Magic Arms and Armor, Craft Staff, ray of enfeeblement, spectral hand, vampiric touch",
        description = "One of eight school-specific 'master' staves (this one for necromancy); +1/+1 quarterstaff. Casts ray of enfeeblement or spectral hand (1 charge each); or vampiric touch (2 charges). Any spell cast from the staff can also be modified by a metamagic feat the wielder knows (one per casting, no increase to casting time), consuming extra charges equal to the feat's spell level increase.",
    )
    val staffOfThePlanes = MagicItemDef(
        id = "ue_staff_of_the_planes", name = "Staff of the Planes", category = MagicItemCategory.STAFF,
        casterLevel = 13, auraSchool = "strong conjuration", price = 63960.0, slot = "none",
        prerequisites = "Craft Staff, planar adaptation, planar binding, plane shift",
        description = "Casts planar adaptation (1 charge; Advanced Player's Guide); planar binding (2 charges); or plane shift (5 charges). If fully charged, the wielder can snap it to open a 1-minute unconcentrated gate to a plane of her choice for travel only, destroying the staff beyond repair.",
    )
    val staffOfTheScout = MagicItemDef(
        id = "ue_staff_of_the_scout", name = "Staff of the Scout", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate conjuration", price = 9600.0, slot = "none",
        prerequisites = "Craft Staff, know direction, pass without trace, summon nature's ally I",
        description = "Casts know direction or pass without trace (1 charge each); or summon nature's ally I (2 charges).",
    )
    val staffOfToxins = MagicItemDef(
        id = "ue_staff_of_toxins", name = "Staff of Toxins", category = MagicItemCategory.STAFF,
        casterLevel = 9, auraSchool = "moderate (school varies)", price = 34200.0, slot = "none",
        prerequisites = "Craft Staff, cloudkill, stinking cloud",
        description = "Casts stinking cloud (1 charge); or cloudkill (2 charges).",
    )
    val staffOfTraps = MagicItemDef(
        id = "ue_staff_of_traps", name = "Staff of Traps", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate abjuration", price = 56925.0, slot = "none",
        prerequisites = "Craft Staff, alarm, explosive runes, fire trap, magic mouth, phantom trap, sepia snake sigil",
        description = "Casts alarm, magic mouth, or phantom trap (1 charge each); or explosive runes, fire trap, or sepia snake sigil (2 charges each).",
    )
    val staffOfTravel = MagicItemDef(
        id = "ue_staff_of_travel", name = "Staff of Travel", category = MagicItemCategory.STAFF,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 54400.0, slot = "none",
        prerequisites = "Craft Staff, dimension door, expeditious retreat, fly, teleport",
        description = "Grants a +10-foot enhancement bonus to base speed. Casts dimension door or fly (1 charge each); or teleport (2 charges).",
    )
    val staffOfTricks = MagicItemDef(
        id = "ue_staff_of_tricks", name = "Staff of Tricks", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate illusion", price = 8800.0, slot = "none",
        prerequisites = "Craft Staff, ghost sound, mage hand, prestidigitation, silent image",
        description = "Casts ghost sound, mage hand, or prestidigitation (1 charge each); or silent image (2 charges).",
    )
    val staffOfUnderstanding = MagicItemDef(
        id = "ue_staff_of_understanding", name = "Staff of Understanding", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate divination", price = 14400.0, slot = "none",
        prerequisites = "Craft Staff, comprehend languages, detect thoughts, tongues",
        description = "Casts comprehend languages (1 charge); or detect thoughts or tongues (2 charges each).",
    )
    val staffOfVision = MagicItemDef(
        id = "ue_staff_of_vision", name = "Staff of Vision", category = MagicItemCategory.STAFF,
        casterLevel = 11, auraSchool = "moderate divination", price = 86666.0, slot = "none",
        prerequisites = "Craft Staff, arcane eye, arcane sight, prying eyes, scrying, see invisibility, true seeing",
        description = "Casts arcane eye, arcane sight, or see invisibility (1 charge each); prying eyes or scrying (2 charges each); or true seeing (3 charges).",
    )
    val staffOfWeather = MagicItemDef(
        id = "ue_staff_of_weather", name = "Staff of Weather", category = MagicItemCategory.STAFF,
        casterLevel = 13, auraSchool = "strong (school varies)", price = 84066.0, slot = "none",
        prerequisites = "Craft Staff, control weather, fog cloud, gust of wind, ice storm, sleet storm, wind wall",
        description = "Casts fog cloud, gust of wind, or wind wall (1 charge each); ice storm or sleet storm (2 charges each); or control weather (3 charges).",
    )
    val unholyStaff = MagicItemDef(
        id = "ue_unholy_staff", name = "Unholy Staff", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate evocation", price = 29600.0, slot = "none",
        prerequisites = "Craft Staff, align weapon, detect good, magic circle against good, unholy blight",
        description = "Casts align weapon (evil only) or detect good (1 charge each); or magic circle against good or unholy blight (2 charges each).",
    )

    val all: List<MagicItemDef> = listOf(
        animateStaff, chaoticStaff, dragonStaff, hereticsBane, holyStaff, lawfulStaff, musicalStaff,
        staffOfAccompaniment, staffOfAcid, staffOfAspects, staffOfAuthority, staffOfBelittling,
        staffOfBlessedRelief, staffOfBolstering, staffOfCacklingWrath, staffOfCourage, staffOfCurses,
        staffOfDarkFlame, staffOfEidolons, staffOfElectricity, staffOfFeastAndFamine,
        staffOfHeavenAndEarth, staffOfHoarding, staffOfHungryShadows, staffOfJourneys,
        staffOfManyRays, staffOfMinorArcana, staffOfMithralMight, staffOfObstacles,
        staffOfOneHundredHands, staffOfPerformance, staffOfRadiance, staffOfRevelations,
        staffOfRigor, staffOfShrieking, staffOfSlumber, staffOfSouls, staffOfSpeaking,
        staffOfSpiders, staffOfStealth, staffOfTheAvenger, staffOfTheHierophant, staffOfTheMaster,
        staffOfThePlanes, staffOfTheScout, staffOfToxins, staffOfTraps, staffOfTravel,
        staffOfTricks, staffOfUnderstanding, staffOfVision, staffOfWeather, unholyStaff,
    )
}

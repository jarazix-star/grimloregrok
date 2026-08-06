package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 5, "Wondrous Items" - Head Slot section (pages
 * 240-247). Core Rulebook's own WONDROUS library already includes 9 of this section's names
 * (Circlet of Persuasion, Crown of Blasting Minor/Major, Hat of Disguise, Helm of Brilliance, Helm
 * of Telepathy, Helm of Teleportation, Helm of Underwater Action, Mask of the Skull) - confirmed as
 * exact-name matches against the extracted headers and skipped, leaving 38 new head items.
 */
object UltimateEquipmentHeadItems {

    val batrachianHelm = MagicItemDef(
        id = "ue_batrachian_helm", name = "Batrachian Helm", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 26000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, telekinesis",
        description = "Three times per day as a swift action, fires an unerring tongue of force at a target within 20 feet: an unattended object under 250 lbs. is pulled 20 feet toward the wearer; a creature the wearer's size or smaller can instead be pulled 20 feet via a free combat maneuver check; otherwise (a larger creature, heavier object, or immobile structure) the wearer is pulled 20 feet toward the target instead. This movement doesn't provoke, and stops if blocked by a solid obstacle.",
    )
    val bufferingCap = MagicItemDef(
        id = "ue_buffering_cap", name = "Buffering Cap", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint conjuration", price = 2000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, shield",
        description = "Once per day when struck by a critical hit, the wearer can spend an immediate action to convert that hit's bonus damage into nonlethal damage (no effect if she's immune to nonlethal damage).",
    )
    val capOfHumanGuise = MagicItemDef(
        id = "ue_cap_of_human_guise", name = "Cap of Human Guise", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint illusion", price = 800.0, slot = "head",
        prerequisites = "Craft Wondrous Item, disguise self",
        description = "Lets the wearer alter her appearance at will as disguise self, but only into a plainly dressed Small human child, adult halfling, or adult gnome; usable by any Small or Medium humanoid.",
    )
    val capOfLight = MagicItemDef(
        id = "ue_cap_of_light", name = "Cap of Light", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint evocation", price = 900.0, slot = "head",
        prerequisites = "Craft Wondrous Item, light",
        description = "On command, its silver candle-shaped ornament radiates light as the spell (toggleable).",
    )
    val capOfTheFreeThinker = MagicItemDef(
        id = "ue_cap_of_the_free_thinker", name = "Cap of the Free Thinker", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate abjuration", price = 12000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, mind blank",
        description = "Once per day, after failing a save against a mind-affecting effect, the wearer can reroll that save and take the second result.",
    )
    val catsEyeCrown = MagicItemDef(
        id = "ue_cats_eye_crown", name = "Cat's Eye Crown", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate divination", price = 18000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, clairaudience/clairvoyance, darkvision, creator must be a catfolk",
        description = "Grants darkvision 60 feet (or extends existing darkvision by that much) while its detachable cat's-eye gem is attached; once per day on command grants clairaudience/clairvoyance using the gem (hardness 8, 5 hp) as the sensor, using the senses of whoever is carrying the gem if it's detached, even unknowingly. Destroying the gem severs the link; a new 100+ gp gem can be re-attuned over 24 hours.",
    )
    val circletOfMindsight = MagicItemDef(
        id = "ue_circlet_of_mindsight", name = "Circlet of Mindsight", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate divination", price = 22000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, clairaudience/clairvoyance, detect thoughts",
        description = "Grants blindsense 30 feet against intelligent creatures susceptible to mind-affecting effects (not undead, constructs, mindless creatures, or anyone protected by mind blank or a ring of mind shielding); doesn't interfere with normal vision, and a wearer with her own blindsense or blindsight can distinguish those detections from the circlet's.",
    )
    val crownOfConquest = MagicItemDef(
        id = "ue_crown_of_conquest", name = "Crown of Conquest", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate enchantment", price = 24600.0, slot = "head",
        prerequisites = "Craft Wondrous Item, bless, eagle's splendor, prayer",
        description = "Grants a +4 competence bonus on Intimidate; confirming a critical hit triggers a prayer effect (caster level 5th) centered on the wearer. A wearer with the Leadership feat gains +1 to her Leadership score, and any cohort or follower within her line of sight gains +1 on attack rolls and saves against fear.",
    )
    val crownOfHeaven = MagicItemDef(
        id = "ue_crown_of_heaven", name = "Crown of Heaven", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate abjuration", price = 150000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, aura of doom (Ultimate Magic), detect evil, dispel evil, magic circle against evil, tongues",
        description = "Grants fluency in Celestial and at-will detect evil, plus tongues once per day (both on command); grants a +5 sacred bonus on Knowledge (planes) checks about good/evil outsiders, and any good-descriptor effect the wearer creates gains +1 caster level. Part of a matched regalia of heaven with an orb and scepter of heaven: wielding either alongside the crown adds another +1 caster level to good-descriptor effects and a +1 sacred bonus to AC and saves against evil creatures, plus a 20-foot menace aura (-2 to attacks/saves/AC for evil creatures failing a DC 20 Will save, until they hit the wearer; immune for 24 hours after saving). Wearing all three regalia pieces raises the crown's caster level to 15th, doubles those bonuses to +2 caster level and +2 sacred AC/saves, and lets the wearer maintain a concentration-based aura of sanctity (+4 deflection AC, +4 resistance vs. evil, magic circle against evil, and lesser globe of invulnerability). Bestows a permanent negative level (plus one more per additional regalia piece carried) on any evil creature bearing it, with intentional evil wearers also suffering bestow curse (DC 17) on donning and every 24 hours thereafter (neutral wearers get a DC 17 Fortitude save to avoid the negative levels).",
    )
    val crownOfSwords = MagicItemDef(
        id = "ue_crown_of_swords", name = "Crown of Swords", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint evocation", price = 6000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, spiritual weapon",
        description = "Up to 10 uses per day; when struck in combat, spending 1 use as an immediate action creates a longsword-shaped spiritual weapon that attacks the wearer's attacker, continuing each round the wearer spends another use (until the target dies or moves out of range); multiple spiritual weapons can be active against multiple attackers.",
    )
    val grapplersMask = MagicItemDef(
        id = "ue_grapplers_mask", name = "Grappler's Mask", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint transmutation", price = 5000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, bull's strength, cat's grace, expeditious retreat",
        description = "Lets the wearer attempt bull rush and grapple maneuvers without provoking attacks of opportunity.",
    )
    val haloOfInnerCalm = MagicItemDef(
        id = "ue_halo_of_inner_calm", name = "Halo of Inner Calm", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong abjuration", price = 16000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, holy aura, creator must be a tiefling of good alignment",
        description = "Grants a +4 resistance bonus on saves against emotion-descriptor spells; a good-aligned tiefling wearer also gains SR 13 against evil-descriptor spells and a +2 sacred bonus on saving throws.",
    )
    val haloOfMenace = MagicItemDef(
        id = "ue_halo_of_menace", name = "Halo of Menace", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "strong enchantment", price = 84000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, order's wrath, creator must be an aasimar or an archon",
        description = "Radiates a constant 20-foot mind-affecting aura: any hostile creature inside must succeed at a DC 20 Will save (chaotic creatures at -2) or suffer a -2 penalty on attack rolls, saves, and AC for 24 hours or until it hits the wearer or damages her with a spell, spell-like ability, or supernatural ability; a creature that resists or breaks the effect is immune to that wearer's aura for 24 hours.",
    )
    val helmOfBrillianceLesser = MagicItemDef(
        id = "ue_helm_of_brilliance_lesser", name = "Helm of Brilliance, Lesser", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "moderate (school varies)", price = 36000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, detect undead, fireball, flame blade, flaming sphere, light, protection from energy, scorching ray",
        description = "A weaker helm of brilliance set with 10 diamonds (fireball, 10d6, DC 20 Reflex half), 20 corals (flaming sphere), 30 garnets (scorching ray), and 40 agates (light), each usable once, one gem-power per round; also glows near undead (1d6 damage/round within 30 feet), lets the wearer's weapon become flaming on command, and grants fire resistance 20 (no stacking). Taking magical fire damage (after resistance) and failing a DC 15 Will save detonates the remaining gems (diamonds into fireballs on the wearer, corals into flaming spheres around her, garnets into random scorching rays), destroying the agates and the helm.",
    )
    val helmOfComprehendLanguagesAndReadMagic = MagicItemDef(
        id = "ue_helm_of_comprehend_languages_and_read_magic", name = "Helm of Comprehend Languages and Read Magic", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint divination", price = 5200.0, slot = "head",
        prerequisites = "Craft Wondrous Item, comprehend languages, read magic",
        description = "Grants the ability to understand any spoken language and read any text or magical writing, plus a +5 competence bonus on Linguistics checks for incomplete, archaic, or exotic texts (understanding a magical text doesn't grant the ability to use its spells).",
    )
    val helmOfElectricRadiance = MagicItemDef(
        id = "ue_helm_of_electric_radiance", name = "Helm of Electric Radiance", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong (school varies)", price = 125000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, chain lightning, daylight, detect undead, flaming sphere, lightning bolt, protection from energy, shocking grasp",
        description = "As a helm of brilliance, but its gems (10 sapphires for chain lightning, 20 amber for lightning bolt, 30 petrified wood for shocking sphere, 40 opals for daylight) deal electricity damage, its resistance is to electricity 30, and its weapon-enhancing power grants shocking instead of flaming; undead detection and damage are unchanged.",
    )
    val helmOfFearsomeMien = MagicItemDef(
        id = "ue_helm_of_fearsome_mien", name = "Helm of Fearsome Mien", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint necromancy", price = 5000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, cause fear",
        description = "A barbarian (or other rager) wearer can use the intimidating glare rage power whenever she rages; no effect otherwise.",
    )
    val helmOfTheMammothLord = MagicItemDef(
        id = "ue_helm_of_the_mammoth_lord", name = "Helm of the Mammoth Lord", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 8500.0, slot = "head",
        prerequisites = "Craft Wondrous Item, beast shape I, charm animal, detect animals or plants, speak with animals, creator must have 5 ranks in Handle Animal and Ride",
        description = "Grants a gore attack (1d6 for Medium wearers, 1d4 for Small) that counts as magic for overcoming DR, continuous endure elements against cold, and a +5 competence bonus on Handle Animal, Ride, and wild empathy checks with elephant-like creatures; on command the wearer can use detect animals or plants or speak with animals, but only targeting elephant-like creatures.",
    )
    val howlingHelm = MagicItemDef(
        id = "ue_howling_helm", name = "Howling Helm", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 22600.0, slot = "head",
        prerequisites = "Craft Wondrous Item, speak with animals, summon nature's ally III",
        description = "Lets the wearer speak with canine animals as speak with animals, and grants a +2 competence bonus on Diplomacy and Charisma checks to influence wolf-like magical beasts; three times per day on command, an Intimidate check demoralizes all hearing opponents within 30 feet, and 1d3 wolves appear the following round (as summon nature's ally III) to obey the wearer for 5 rounds before vanishing.",
    )
    val ironCircletOfGuardedSouls = MagicItemDef(
        id = "ue_iron_circlet_of_guarded_souls", name = "Iron Circlet of Guarded Souls", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate abjuration", price = 30000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, nondetection, trap the soul",
        description = "Grants immunity to soul-targeting effects (such as trap the soul) and to anything nondetection would block (without allowing the caster level check nondetection itself permits); if the wearer dies, she can't be restored to life by any means short of a miracle, wish, or divine intervention until the circlet is removed.",
    )
    val jingasaOfTheFortunateSoldier = MagicItemDef(
        id = "ue_jingasa_of_the_fortunate_soldier", name = "Jingasa of the Fortunate Soldier", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong divination", price = 5000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, divine favor, moment of prescience",
        description = "Grants a +1 deflection bonus to AC; once, when struck by a critical hit or sneak attack, the wearer can spend an immediate action to negate the crit or sneak attack entirely (as fortification, but with no roll needed), rolling normal damage instead. After that single use, the deflection bonus continues to function.",
    )
    val judgesWig = MagicItemDef(
        id = "ue_judges_wig", name = "Judge's Wig", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate divination", price = 59200.0, slot = "head",
        prerequisites = "Craft Wondrous Item, discern lies",
        description = "Grants a +4 competence bonus on Diplomacy and Intimidate; at will, the wearer can concentrate on a creature within 30 feet to scrutinize it with discern lies.",
    )
    val laurelOfCommand = MagicItemDef(
        id = "ue_laurel_of_command", name = "Laurel of Command", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint enchantment", price = 30000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, heroism",
        description = "As a swift action, the wearer can speak encouragement to herself or an ally within 30 feet, granting a +2 morale bonus on attack rolls, saves, skill checks, and ability checks until the start of the wearer's next turn; the same creature can't benefit more than once per day.",
    )
    val magiciansHat = MagicItemDef(
        id = "ue_magicians_hat", name = "Magician's Hat", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 20000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, mnemonic enhancer",
        description = "Three times per day as a free action while casting, lets the wearer move a metamagic feat between two prepared spells (the receiving spell can't exceed the original spell's slot level); doesn't increase casting time (even for quickened spells) and grants no benefit to spontaneous casting or spell-like abilities.",
    )
    val maskOfAThousandTomes = MagicItemDef(
        id = "ue_mask_of_a_thousand_tomes", name = "Mask of a Thousand Tomes", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint divination", price = 10000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, clairaudience/clairvoyance",
        description = "After being worn 10 minutes, grants a +10 competence bonus on all Knowledge checks, but blinds the wearer for as long as it's worn.",
    )
    val maskOfGiantsLesser = MagicItemDef(
        id = "ue_mask_of_giants_lesser", name = "Mask of Giants, Lesser", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate transmutation", price = 30000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, giant form I",
        description = "A wearer with the wild shape class feature can use it to become a giant-subtype humanoid: ogre, troll, fire giant, frost giant, or stone giant (gaining darkvision 60 feet, low-light vision, or scent if the chosen form has them); in giant form she gains a +4 size bonus to Strength, a -2 penalty to Dexterity, and a +1 natural armor bonus.",
    )
    val maskOfGiantsGreater = MagicItemDef(
        id = "ue_mask_of_giants_greater", name = "Mask of Giants, Greater", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong transmutation", price = 90000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, giant form I",
        description = "As the lesser mask of giants, but also grants rend (2d6), regeneration 5 (acid or fire), rock catching, and rock throwing (60 feet, 2d6) if the chosen giant form has them, plus resistance 20 (or a matching vulnerability) to any energy type the form is resistant, immune, or vulnerable to; in giant form the size bonus to Strength rises to +6, Constitution gains a +4 size bonus, and natural armor rises to +4.",
    )
    val maskOfStonyDemeanor = MagicItemDef(
        id = "ue_mask_of_stony_demeanor", name = "Mask of Stony Demeanor", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate transmutation", price = 8000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, innocence (Advanced Player's Guide), stone shape",
        description = "Turns the wearer's face to stone and voice to monotone, granting a +10 competence bonus on Bluff checks to lie and +5 to feint, but imposing a -5 penalty on Bluff checks to pass a hidden message.",
    )
    val maskOfTheKrenshar = MagicItemDef(
        id = "ue_mask_of_the_krenshar", name = "Mask of the Krenshar", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint illusion", price = 7200.0, slot = "head",
        prerequisites = "Craft Wondrous Item, disguise self, scare",
        description = "Melds invisibly into the wearer's face when worn; three times per day on command it can display an illusory skinless skull, forcing viewers within 100 feet to succeed at a DC 13 Will save or become frightened (6 HD or fewer) or shaken (more than 6 HD) for 1d4 rounds (a mind-affecting glamer; ineffective against creatures that see through illusions).",
    )
    val mawOfTheWyrm = MagicItemDef(
        id = "ue_maw_of_the_wyrm", name = "Maw of the Wyrm", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate evocation", price = 18000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, dragon's breath",
        description = "Grants a +4 competence bonus on Intimidate and a +4 insight bonus on saves against a dragon's frightful presence; each helm is modeled after a specific dragon type, and once per day on command the wearer can breathe that dragon's matching energy as dragon's breath (Advanced Player's Guide), dealing 7d6 damage (DC 16 Reflex half).",
    )
    val medusaMask = MagicItemDef(
        id = "ue_medusa_mask", name = "Medusa Mask", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 10000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, flesh to stone, resistance",
        description = "Grants a +4 bonus on saves against visual effects, including gaze attacks and sight-based illusions; once per day as a standard action, the wearer can target a creature within 30 feet, forcing a DC 15 Fortitude save or petrification for 1 minute as flesh to stone.",
    )
    val misersMask = MagicItemDef(
        id = "ue_misers_mask", name = "Miser's Mask", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint divination", price = 3000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, bloodhound (Advanced Player's Guide), the creator must have 4 ranks in Appraise",
        description = "Grants the scent ability, but usable only to sense coins and gems; also grants a +5 competence bonus on Appraise checks to value gems.",
    )
    val mitreOfTheHierophant = MagicItemDef(
        id = "ue_mitre_of_the_hierophant", name = "Mitre of the Hierophant", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate divination", price = 18000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, atonement, commune, guidance",
        description = "Functions only for a divine spellcaster: grants a +5 competence bonus on Diplomacy and Knowledge (religion); once per day on command lets her ask her deity one question as commune, and once per week lets her atone a touched creature as atonement.",
    )
    val plagueMask = MagicItemDef(
        id = "ue_plague_mask", name = "Plague Mask", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint necromancy", price = 7500.0, slot = "head",
        prerequisites = "Craft Wondrous Item, remove disease",
        description = "Grants a +4 resistance bonus on saves against disease; once per day on command, the wearer can use remove disease on a touched creature. Its non-magical goggles can be swapped for other eyes-slot items.",
    )
    val stalkersMask = MagicItemDef(
        id = "ue_stalkers_mask", name = "Stalker's Mask", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint illusion", price = 3500.0, slot = "head",
        prerequisites = "Craft Wondrous Item, disguise self, rage",
        description = "Grants a +5 competence bonus on Stealth by desaturating the wearer's colors; once per day as a full-round action, the wearer can take on the appearance of any same-size-and-shape creature she's observed within 60 feet for 1 hour, granting a +10 bonus on Disguise checks to pass as that creature and a +1 bonus on attack and damage rolls against it specifically.",
    )
    val steelMindCap = MagicItemDef(
        id = "ue_steel_mind_cap", name = "Steel-Mind Cap", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate abjuration", price = 33600.0, slot = "head",
        prerequisites = "Craft Wondrous Item, surmount affliction (Ultimate Magic)",
        description = "Whenever the wearer would be dazed, she's confused instead; whenever she'd be stunned, she's confused and staggered instead (using up the underlying effect's remaining duration); usable for up to 5 rounds per day, not necessarily consecutive, ending early if the triggering daze or stun ends first.",
    )
    val stormlordsHelm = MagicItemDef(
        id = "ue_stormlords_helm", name = "Stormlord's Helm", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "strong transmutation", price = 35000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, call lightning, control weather",
        description = "Once per day, calls a thunderstorm as control weather (same 10-minute casting and 10-minute onset); once it forms, the wearer can call lightning for 10 minutes or until dismissed as a standard action.",
    )
    val veilOfFleetingGlances = MagicItemDef(
        id = "ue_veil_of_fleeting_glances", name = "Veil of Fleeting Glances", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint divination", price = 9000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, blindness/deafness, true strike",
        description = "Grants a 50% chance to avoid needing a save against a gaze attack even without averting her eyes (if she does avert them, she rolls both and takes the better result); also grants a +4 circumstance bonus on saves against other vision-based effects that don't affect blind creatures, without impeding her own sight.",
    )

    val all: List<MagicItemDef> = listOf(
        batrachianHelm, bufferingCap, capOfHumanGuise, capOfLight, capOfTheFreeThinker,
        catsEyeCrown, circletOfMindsight, crownOfConquest, crownOfHeaven, crownOfSwords,
        grapplersMask, haloOfInnerCalm, haloOfMenace, helmOfBrillianceLesser,
        helmOfComprehendLanguagesAndReadMagic, helmOfElectricRadiance, helmOfFearsomeMien,
        helmOfTheMammothLord, howlingHelm, ironCircletOfGuardedSouls, jingasaOfTheFortunateSoldier,
        judgesWig, laurelOfCommand, magiciansHat, maskOfAThousandTomes, maskOfGiantsLesser,
        maskOfGiantsGreater, maskOfStonyDemeanor, maskOfTheKrenshar, mawOfTheWyrm, medusaMask,
        misersMask, mitreOfTheHierophant, plagueMask, stalkersMask, steelMindCap, stormlordsHelm,
        veilOfFleetingGlances,
    )
}

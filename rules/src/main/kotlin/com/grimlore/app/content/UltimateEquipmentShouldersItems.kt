package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 5, "Wondrous Items" - Shoulders Slot section (pages
 * 262-269), the largest slot table by header count (51) in the book. Core Rulebook's own WONDROUS
 * library already includes 10 of this section's names (Cape of the Mountebank, Cloak of Arachnida,
 * Cloak of Displacement Minor/Major, Cloak of Elvenkind, Cloak of Etherealness, Cloak of
 * Resistance, Cloak of the Bat, Cloak of the Manta Ray, Wings of Flying) - confirmed as exact-name
 * matches and skipped, leaving 41 new shoulders items.
 */
object UltimateEquipmentShouldersItems {

    val capeOfEffulgentEscape = MagicItemDef(
        id = "ue_cape_of_effulgent_escape", name = "Cape of Effulgent Escape", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint evocation and illusion", price = 14000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, daylight, invisibility",
        description = "Continuously radiates light (as the spell) in a 10-foot radius; twice per day, the wearer can trigger a blinding burst that blinds all other creatures within 20 feet for 1d4 rounds (DC 14 Reflex negates), after which she becomes invisible for 1 minute (the cape's light extinguished while invisible).",
    )
    val catchingCape = MagicItemDef(
        id = "ue_catching_cape", name = "Catching Cape", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint abjuration", price = 200.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, shield",
        description = "As a swift action, transforms into a force field granting concealment (20% miss chance) against ranged attacks for 1 minute or until a ranged attack misses due to the field, whichever comes first; using the field permanently strips the cape's magic, leaving a mundane garment.",
    )
    val charlatansCape = MagicItemDef(
        id = "ue_charlatans_cape", name = "Charlatan's Cape", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong evocation and illusion", price = 45000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, dimension door, ethereal jaunt",
        description = "Functions as a cape of the mountebank (dimension door), but usable three times per day; also grants a once-daily ethereal jaunt.",
    )
    val cloakOfFangs = MagicItemDef(
        id = "ue_cloak_of_fangs", name = "Cloak of Fangs", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 2800.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, alter self, resistance",
        description = "Grants a +1 resistance bonus on saves; up to five times per day as a swift action, the wearer's teeth grow for 1 round, granting a primary bite attack (1d6, or 1d4 if Small) or, if she already has a bite attack, increasing its damage by one step.",
    )
    val cloakOfFieryVanishing = MagicItemDef(
        id = "ue_cloak_of_fiery_vanishing", name = "Cloak of Fiery Vanishing", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration and illusion", price = 2600.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, invisibility, silent image",
        description = "Once per day, when the wearer takes fire damage, she can spend an immediate action to become invisible for 5 rounds (or until she attacks) while an illusory pile of ashes and bones appears where she stood, as though she'd died (DC 11 Will disbelieves the illusion but doesn't end the invisibility).",
    )
    val cloakOfHumanGuise = MagicItemDef(
        id = "ue_cloak_of_human_guise", name = "Cloak of Human Guise", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint illusion", price = 900.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, disguise self",
        description = "Functions only for half-human races (half-orc, half-elf, etc.): disguises the wearer's non-human traits so she appears fully human (plausible human features remain), similar to a hat of disguise, though those familiar with her can still recognize her; no control over the specific look generated.",
    )
    val cloakOfTheDiplomat = MagicItemDef(
        id = "ue_cloak_of_the_diplomat", name = "Cloak of the Diplomat", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate enchantment", price = 20000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, charm person, creator must have 5 ranks in Diplomacy and Sense Motive",
        description = "Grants a +5 competence bonus on Diplomacy and Sense Motive; once per day before such a check, the wearer can roll twice and take the better result; also lets her shift a creature's attitude up to three steps with Diplomacy instead of the usual two - but a Diplomacy check that fails by 5 or more instead worsens the target's attitude by two steps rather than one.",
    )
    val cloakOfTheDuskwalker = MagicItemDef(
        id = "ue_cloak_of_the_duskwalker", name = "Cloak of the Duskwalker", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint illusion", price = 10000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, darkness, darkvision",
        description = "Grants low-light vision; once per day on command, the wearer can surround herself with darkness (as the spell), during which she also gains darkvision 60 feet in addition to low-light vision.",
    )
    val cloakOfTheHedgeWizard = MagicItemDef(
        id = "ue_cloak_of_the_hedge_wizard", name = "Cloak of the Hedge Wizard", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint (school varies)", price = 2500.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, prestidigitation and any spell the cloak allows the caster to use; the creator must have Spell Focus in the cloak's school of magic",
        description = "Comes in eight school-specific varieties; grants at-will prestidigitation plus school-specific spell-likes (caster level 1st) - for example the abjuration cloak grants at-will resistance plus daily endure elements and shield; the other seven schools grant their own matched at-will/daily pair the same way (conjuration: acid splash / mage armor and unseen servant; divination: detect magic / detect secret doors and true strike; enchantment: daze / charm person and sleep; evocation: light / floating disk and magic missile; illusion: ghost sound / color spray and silent image; necromancy: touch of fatigue / cause fear and ray of enfeeblement; transmutation: mage hand / enlarge person and expeditious retreat).",
    )
    val cloakOfTheScuttlingRat = MagicItemDef(
        id = "ue_cloak_of_the_scuttling_rat", name = "Cloak of the Scuttling Rat", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 6000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, beast shape I",
        description = "On command, transforms the wearer into a dire rat as beast shape I for up to 5 minutes per day, usable in 1-minute increments.",
    )
    val cocoonCloak = MagicItemDef(
        id = "ue_cocoon_cloak", name = "Cocoon Cloak", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 10000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, vermin shape I (Ultimate Magic)",
        description = "Whenever the wearer falls asleep (naturally or magically), the cloak instantly hardens into a silk cocoon granting a +4 enhancement bonus to natural armor and the light fortification armor ability (25% chance to take normal damage from a critical hit); reverts to a cloak when she wakes.",
    )
    val comfortsCloak = MagicItemDef(
        id = "ue_comforts_cloak", name = "Comfort's Cloak", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration and necromancy", price = 15600.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, endure elements",
        description = "Grants a constant endure elements effect and a +4 competence bonus on saves against disease, energy drain, fatigue or exhaustion effects, and poison; resting 8 hours heals twice the wearer's Hit Dice in hit points instead of the usual 1 per HD, and a full 24-hour rest heals five times her Hit Dice.",
    )
    val cowardlyCrouchingCloak = MagicItemDef(
        id = "ue_cowardly_crouching_cloak", name = "Cowardly Crouching Cloak", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint abjuration", price = 1800.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, sanctuary",
        description = "As a move action, the wearer can cover her face and crouch, forcing any creature that wants to directly attack her to succeed at a DC 11 Will save first (as sanctuary); while crouching she's effectively blind (with normal penalties, but not helpless) and can't act; ends by standing or moving.",
    )
    val demonspikePauldrons = MagicItemDef(
        id = "ue_demonspike_pauldrons", name = "Demonspike Pauldrons", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate necromancy", price = 14350.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, Craft Magic Arms and Armor, bleed",
        description = "Function as +2 armor spikes and deal an extra 1d2 bleed damage on a successful grapple or melee attack made with them; combined with normal armor spikes, the spikes' base damage increases to 1d6 (Small) or 1d8 (Medium), using whichever enhancement bonus (spikes or pauldrons) is higher.",
    )
    val eagleCape = MagicItemDef(
        id = "ue_eagle_cape", name = "Eagle Cape", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 7000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, beast shape I, feather fall, perceive cues (Advanced Player's Guide)",
        description = "Grants feather fall on any fall over 5 feet; once per day, the wearer can transform into an eagle (as beast shape I, eagle form only, with the eagle's full 80-foot fly speed) for 10 minutes (endable early as a standard action), gaining a +5 competence bonus on Perception checks while transformed.",
    )
    val gunfightersPoncho = MagicItemDef(
        id = "ue_gunfighters_poncho", name = "Gunfighter's Poncho", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate abjuration", price = 14000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, bullet shield (Ultimate Combat)",
        description = "Grants a +2 luck bonus to touch AC; once per day as an immediate action, the wearer can negate a single ranged touch attack against her (not a confirmed critical), falling prone as a result.",
    )
    val highwaymansCape = MagicItemDef(
        id = "ue_highwaymans_cape", name = "Highwayman's Cape", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 32500.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, liberating command",
        description = "Grants a +5 competence bonus on Bluff checks when worn bright-side-out, or a +5 competence bonus on Stealth when reversed (a move action to flip); regardless of facing, the wearer can spend an immediate action at will to reroll an Escape Artist check against being grappled, bound, or restrained, as liberating command (Ultimate Combat).",
    )
    val huntersCloak = MagicItemDef(
        id = "ue_hunters_cloak", name = "Hunter's Cloak", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 7500.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, beast shape I",
        description = "A wearer with the favored terrain class feature, while in one of her favored terrains, can transform into an animal native to that environment as beast shape I (limited to natives of the terrain), for up to 10 minutes per day in 1-minute increments.",
    )
    val jellyfishCape = MagicItemDef(
        id = "ue_jellyfish_cape", name = "Jellyfish Cape", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 19200.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, beast shape II, water breathing",
        description = "While fully submerged in salt water, grants concealment (20% miss chance), waterbreathing, and a 20-foot swim speed; while submerged, any creature ending its turn adjacent to the wearer takes 1 electricity damage and must succeed at a DC 16 Fortitude save (a poison effect) or be sickened for 1 round.",
    )
    val juggernautsPauldrons = MagicItemDef(
        id = "ue_juggernauts_pauldrons", name = "Juggernaut's Pauldrons", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint necromancy", price = 40000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, deadly juggernaut, enlarge person, rage",
        description = "Grants a +4 bonus to CMD and the ferocity ability; on command, the wearer can grow to Large size as enlarge person (reversible on command); three times per day as an immediate action after killing an opponent, she gains the benefits of deadly juggernaut (Ultimate Combat) for 1 minute.",
    )
    val lionCloak = MagicItemDef(
        id = "ue_lion_cloak", name = "Lion Cloak", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 12000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, beast shape II",
        description = "Grants a +2 resistance bonus on saves against mind-affecting and fear effects and a +2 circumstance bonus on Intimidate; once per day, the wearer can assume lion form (as beast shape II, lion form only) for up to 10 minutes. A wearer with smite evil or smite good can instead use this power once per expended smite use (up to her total smites plus one), though she can't use her normal smite while in lion form.",
    )
    val mantleOfSpores = MagicItemDef(
        id = "ue_mantle_of_spores", name = "Mantle of Spores", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint necromancy", price = 13400.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, contagion",
        description = "Grants a +4 resistance bonus on saves against disease; once per day as a swift action, releases a cloud of spores dealing 1d6 damage to adjacent creatures plus 1d3 damage per round for 3 more rounds as green mold grows (a disease effect, removable via a DC 15 Heal check or disease-curing magic; the mold becomes harmless and washes off after those rounds).",
    )
    val mulebackCords = MagicItemDef(
        id = "ue_muleback_cords", name = "Muleback Cords", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 1000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, bull's strength",
        description = "The wearer treats her Strength as 8 higher solely for determining carrying capacity (no effect on combat, breaking items, or other Strength-based rolls).",
    )
    val pauldronsOfTheBull = MagicItemDef(
        id = "ue_pauldrons_of_the_bull", name = "Pauldrons of the Bull", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration", price = 10000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, bull's strength",
        description = "Lets the wearer roll bull rush combat maneuver checks twice and take the better result; grants a +2 enhancement bonus to CMD against bull rush.",
    )
    val pauldronsOfTheSerpent = MagicItemDef(
        id = "ue_pauldrons_of_the_serpent", name = "Pauldrons of the Serpent", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint abjuration", price = 3000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, cat's grace",
        description = "Grants a +2 dodge bonus to AC against attacks of opportunity and a +2 bonus to CMD against bull rush, grapple, reposition, and trip.",
    )
    val pauldronsOfTheWatchfulLion = MagicItemDef(
        id = "ue_pauldrons_of_the_watchful_lion", name = "Pauldrons of the Watchful Lion", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint necromancy", price = 10800.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, Craft Magic Arms and Armor, spectral hand",
        description = "Twice per day as an immediate action, when a creature succeeds at an Acrobatics check to move through the wearer's threatened area or space without provoking, a shadowy lion animates from a pauldron and attacks that creature (using the wearer's base attack bonus plus Dexterity modifier against touch AC, dealing 2d6 piercing on a hit, x2 critical).",
    )
    val prestidigitatorsCloak = MagicItemDef(
        id = "ue_prestidigitators_cloak", name = "Prestidigitator's Cloak", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint illusion and transmutation", price = 17200.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, guidance, rope trick",
        description = "Grants a +8 competence bonus on Sleight of Hand; as a full-round action, can be placed on an object (up to a 5-foot square, 100 lbs.) to store it in an extradimensional space for up to 1 hour, after which (or on command) it reappears adjacent to the cloak or wearer.",
    )
    val quickchangeCloak = MagicItemDef(
        id = "ue_quickchange_cloak", name = "Quickchange Cloak", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint transmutation", price = 1500.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, prestidigitation, creator must have at least 5 ranks in Disguise",
        description = "On command, stores a mundane Disguise-skill disguise the wearer is currently using (up to three at once, without changing the cloak's own appearance); a stored disguise can be reapplied on command using its original Disguise check result, and any wearer can discard stored disguises as a free action.",
    )
    val seafoamShawl = MagicItemDef(
        id = "ue_seafoam_shawl", name = "Seafoam Shawl", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 6000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, fins to feet (Advanced Race Guide)",
        description = "Once per day, grants the effect of fins to feet (Advanced Race Guide) for 5 hours (dismissible early), turning fins or similar lower appendages into feet while on dry land.",
    )
    val shawlOfLifeKeeping = MagicItemDef(
        id = "ue_shawl_of_life_keeping", name = "Shawl of Life-Keeping", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint conjuration", price = 1000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, cure light wounds, stabilize",
        description = "Once per day, the wearer can store up to 10 hit points of her own life energy into the shawl via a command word; if she's later reduced to -1 hp or below while wearing it, the shawl immediately heals that stored amount (though it can't prevent death). Stored energy lasts 24 hours or until used, and is lost if the shawl is destroyed; while it holds someone's life energy, another creature holding the shawl inflicts a -2 penalty on that creature's Fortitude and Reflex saves against the holder's effects.",
    )
    val shawlOfTheCrone = MagicItemDef(
        id = "ue_shawl_of_the_crone", name = "Shawl of the Crone", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 16000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, alter self",
        description = "Immediately transforms the wearer (of any gender) into a venerable-aged female of her race for as long as it's worn, without any of the physical penalties or mental bonuses of old age; grants a +4 circumstance bonus (+8 against children) on Charisma-based checks to seem harmless, helpless, or deserving of respect; the wearer also counts as a hag for coven purposes (a real hag must still be part of the coven).",
    )
    val shieldCloak = MagicItemDef(
        id = "ue_shield_cloak", name = "Shield Cloak", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint abjuration", price = 1000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, Craft Magic Arms and Armor, shield",
        description = "As a move action, the wearer can harden the cloak's edge into a masterwork light wooden shield (usable as a free action to soften again), with no armor check penalty but a 5% arcane spell failure chance; can be enchanted with shield bonuses and abilities as a masterwork shield.",
    )
    val slashingCloak = MagicItemDef(
        id = "ue_slashing_cloak", name = "Slashing Cloak", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint illusion and transmutation", price = 20000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, blade barrier",
        description = "As a full-round action, the wearer can spin in place, striking every creature within 5 feet at her highest base attack bonus for 2d6 damage (she's proficient with this attack); can be enchanted like a melee weapon, adding that cost to the cloak's price.",
    )
    val stoleOfJustice = MagicItemDef(
        id = "ue_stole_of_justice", name = "Stole of Justice", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint divination", price = 18000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, zone of truth, creator must have 5 ranks of Sense Motive",
        description = "Grants a +5 competence bonus on Sense Motive and up to 5 rounds per day of zone of truth (not necessarily consecutive); casting detect chaos, detect evil, detect good, or detect law grants the information of 3 full rounds of concentration at the start of her next turn; an inquisitor wearer treats her judgment's Perception and CMD bonuses as if wielding a jurist weapon.",
    )
    val stoneCloakMinor = MagicItemDef(
        id = "ue_stone_cloak_minor", name = "Stone Cloak, Minor", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration", price = 10000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, stone shape",
        description = "As a move action, the wearer can freeze in place, hardening the cloak: she can take only free actions and loses her Dexterity bonus to AC, but gains DR 5/adamantine and a +5 circumstance bonus on Stealth checks; dismissible as a free action.",
    )
    val stoneCloakMajor = MagicItemDef(
        id = "ue_stone_cloak_major", name = "Stone Cloak, Major", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate abjuration", price = 20000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, stoneskin",
        description = "As the minor stone cloak, but the damage reduction while activated rises to 10/adamantine.",
    )
    val stonemistCloak = MagicItemDef(
        id = "ue_stonemist_cloak", name = "Stonemist Cloak", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint conjuration and illusion", price = 3500.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, invisibility, obscuring mist",
        description = "In rocky or mountainous terrain, worn hooded, grants a +5 competence bonus on Stealth checks; once per day, creates a patch of fog as obscuring mist.",
    )
    val tentacleCloak = MagicItemDef(
        id = "ue_tentacle_cloak", name = "Tentacle Cloak", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 14000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, polymorph self",
        description = "Once per day on command, sprouts two 10-foot-reach tentacles for 1 minute, each a natural attack dealing 1d6 bludgeoning (scaling with the wearer's size) with the grab special attack; also grants a +4 competence bonus on grapple checks made with them.",
    )
    val treeformCloak = MagicItemDef(
        id = "ue_treeform_cloak", name = "Treeform Cloak", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 6000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, goodberry, tree shape",
        description = "Once per day on command, transforms the wearer into a living tree as tree shape; each hour spent in tree form in direct sunlight heals 1d6 hit points.",
    )
    val wingsOfTheGargoyle = MagicItemDef(
        id = "ue_wings_of_the_gargoyle", name = "Wings of the Gargoyle", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 72000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, fly, stoneskin",
        description = "As a swift action, unfurls stone wings granting a 60-foot fly speed (average maneuverability) and DR 10/adamantine while active (the wearer's skin also turns stony); usable up to 5 minutes per day in 1-minute increments.",
    )
    val wyvernCloak = MagicItemDef(
        id = "ue_wyvern_cloak", name = "Wyvern Cloak", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 78600.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, feather fall, fly, poison, resistance, creator must be at least caster level 12",
        description = "Grants a +4 resistance bonus on Will saves, continuous feather fall, and a once-daily fly; at will as a swift action, the wearer can form the cloak's hem into a sting natural weapon (1d6 plus poison, DC 16), reverting it as a free action.",
    )

    val all: List<MagicItemDef> = listOf(
        capeOfEffulgentEscape, catchingCape, charlatansCape, cloakOfFangs, cloakOfFieryVanishing,
        cloakOfHumanGuise, cloakOfTheDiplomat, cloakOfTheDuskwalker, cloakOfTheHedgeWizard,
        cloakOfTheScuttlingRat, cocoonCloak, comfortsCloak, cowardlyCrouchingCloak,
        demonspikePauldrons, eagleCape, gunfightersPoncho, highwaymansCape, huntersCloak,
        jellyfishCape, juggernautsPauldrons, lionCloak, mantleOfSpores, mulebackCords,
        pauldronsOfTheBull, pauldronsOfTheSerpent, pauldronsOfTheWatchfulLion,
        prestidigitatorsCloak, quickchangeCloak, seafoamShawl, shawlOfLifeKeeping, shawlOfTheCrone,
        shieldCloak, slashingCloak, stoleOfJustice, stoneCloakMinor, stoneCloakMajor,
        stonemistCloak, tentacleCloak, treeformCloak, wingsOfTheGargoyle, wyvernCloak,
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 5, "Wondrous Items" - Slotless Wondrous Items section
 * (pages 276-325), by far the largest table in the book (245 headers spanning a LEAST/LESSER/
 * GREATER MINOR/MEDIUM/MAJOR price-tier structure rather than a body slot). Split across five files
 * (A-E) to avoid a single oversized object initializer. This file (A) covers the first alphabetical
 * span, Abjurant Salt through Chime of Resounding Silence (41 entries). Several headers captured by
 * the extraction pass are not real items but table-column fragments glued onto an adjacent Core
 * item's own price-variant sidebar (Bag of Holding's capacity table, Crystal Ball's power-tier
 * table) and were discarded; the genuinely new items among this span with their own "varies"
 * multi-tier pricing (Boro Bead, Book of Extended Summoning) are priced at their cheapest tier with
 * the other tiers noted in the description, matching Core's own established precedent for tiered
 * wondrous items. Slotless items use slot="none", matching Core's own convention (e.g. Bag of
 * Holding, Bead of Force, Crystal Ball).
 */
object UltimateEquipmentSlotlessItemsA {

    val abjurantSalt = MagicItemDef(
        id = "ue_abjurant_salt", name = "Abjurant Salt", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate abjuration", price = 600.0, slot = "none",
        prerequisites = "Craft Wondrous Item, magic circle against evil, permanency",
        description = "As a full-round action provoking attacks of opportunity, this rough-ground salt can be poured into a circle (5-foot diameter) or line (up to 15 feet) that evil summoned or called creatures cannot physically cross or interfere with while it remains unbroken and undisturbed; any other creature can disturb the line by scuffing it, and once laid the salt cannot be recollected.",
    )
    val admixtureVial = MagicItemDef(
        id = "ue_admixture_vial", name = "Admixture Vial", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate universal", price = 5000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be an alchemist with the combine extracts discovery",
        description = "Once per day, an alchemist can combine two extracts of 3rd level or lower into one usable extract as if he had the combine extracts discovery; extracts combined this way cannot be combined again.",
    )
    val agileAlpenstock = MagicItemDef(
        id = "ue_agile_alpenstock", name = "Agile Alpenstock", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 2000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, longstrider",
        description = "While held, grants a +5-foot enhancement bonus to speed and a +2 enhancement bonus to CMD against trip attempts and on saves to avoid being tripped; can be wielded in combat as a quarterstaff.",
    )
    val alluringGoldenApple = MagicItemDef(
        id = "ue_alluring_golden_apple", name = "Alluring Golden Apple", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint enchantment", price = 400.0, slot = "none",
        prerequisites = "Craft Wondrous Item, beguiling gift (Advanced Player's Guide), hold person",
        description = "When dropped or thrown, draws the nearest hostile creature within 20 feet, which must succeed at a DC 13 Will save or be paralyzed as hold person while fixated on the apple (taking a -2 penalty on Perception checks); the apple is consumed on use.",
    )
    val anatomyDoll = MagicItemDef(
        id = "ue_anatomy_doll", name = "Anatomy Doll", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint necromancy", price = 1000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, bestow curse, bleed",
        description = "Dabbing the doll with a victim's blood (a standard action, beating spell resistance if any) forms a sympathetic link; as a standard action the bearer can twist or stab the doll to sicken the linked victim for 1 round and deal 1 negative energy damage plus 1 per sneak attack die the bearer has, though the victim may attempt a DC 14 Will save each time to end the link.",
    )
    val animatedPortrait = MagicItemDef(
        id = "ue_animated_portrait", name = "Animated Portrait", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint illusion", price = 500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, magic mouth, major image",
        description = "A framed portrait animated to react when questioned, programmed with up to ten 25-word verbal responses it delivers when they seem appropriate; if the crafter knew or had the cooperation of the depicted creature, the illusory image shares that creature's voice and mannerisms.",
    )
    val appleOfEternalSleep = MagicItemDef(
        id = "ue_apple_of_eternal_sleep", name = "Apple of Eternal Sleep", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate enchantment", price = 2500.0, slot = "none",
        prerequisites = "Brew Potion, Craft Wondrous Item, creator must be a witch with the eternal slumber grand hex",
        description = "Anyone who bites into this apple must succeed at a DC 19 Will save or fall into an eternal slumber as the witch's eternal slumber grand hex, waking only via break enchantment, limited wish, wish, miracle, or a kiss from someone of royal blood.",
    )
    val archonsTorch = MagicItemDef(
        id = "ue_archons_torch", name = "Archon's Torch", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 750.0, slot = "none",
        prerequisites = "Craft Wondrous Item, archon's aura (Ultimate Magic)",
        description = "Burns as a regular torch for 5 minutes, but while held by a lawful good creature also functions as an archon's aura spell, the aura pausing and resuming automatically as the torch changes hands.",
    )
    val arrowMagnet = MagicItemDef(
        id = "ue_arrow_magnet", name = "Arrow Magnet", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint abjuration", price = 600.0, slot = "none",
        prerequisites = "Craft Wondrous Item, protection from arrows",
        description = "Thrown at an intersection within 50 feet, this cube hovers there for 5 rounds, automatically diverting small projectiles and thrown weapons passing through adjacent squares to strike it instead (no attack roll needed); it has 5 hp and hardness 8, and is destroyed if touched or reduced to 0 hp.",
    )
    val balmOfImpishGrace = MagicItemDef(
        id = "ue_balm_of_impish_grace", name = "Balm of Impish Grace", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 7500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, grace (Advanced Player's Guide)",
        description = "Rubbed in as a standard action provoking an attack of opportunity, this liniment lets a Tiny or smaller creature move through threatened squares and into larger creatures' squares without provoking attacks of opportunity for 5 minutes; a bottle holds 5 doses.",
    )
    val beadOfNewtPrevention = MagicItemDef(
        id = "ue_bead_of_newt_prevention", name = "Bead of Newt Prevention", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration", price = 1000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, dispel magic",
        description = "If the bearer fails a save against a hostile polymorph effect such as baleful polymorph, the bead is destroyed and the effect does not affect the bearer.",
    )
    val beastBondBrand = MagicItemDef(
        id = "ue_beast_bond_brand", name = "Beast-Bond Brand", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration", price = 1000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, Reach Spell (Advanced Player's Guide), creator must have an animal companion or familiar",
        description = "Stamped onto a master and companion/familiar (a full-round action each), extends the master's share spells ability so personal- or touch-range spells can be cast on the marked companion at up to 30 feet with line of effect, draining one of the brand's 10 charges per spell level cast this way; the brand vanishes when charges run out.",
    )
    val blackSoulShard = MagicItemDef(
        id = "ue_black_soul_shard", name = "Black Soul Shard", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate necromancy", price = 12000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, death ward, restoration",
        description = "After being carried continuously for 1 week, this gem attunes to its bearer and thereafter absorbs one negative level the bearer would otherwise gain, destroying the attunement in the process (requiring another week to re-attune); an attuned shard used as an additional focus component when raising its bearer from the dead reduces the negative level cost by 1 (minimum 1) if cast within 24 hours of death.",
    )
    val bloodReservoirOfPhysicalProwess = MagicItemDef(
        id = "ue_blood_reservoir_of_physical_prowess", name = "Blood Reservoir of Physical Prowess", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint necromancy", price = 2000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, death knell",
        description = "Filling this vial with the wearer's blood (a full minute, dealing 4 Constitution damage) imbues it with 4 charges; a command word draws charges to cure 1 physical ability score damage per charge, while a second command word depletes all charges to grant an inherent bonus to one physical ability score equal to twice the charges used, lasting until the end of the wearer's next turn.",
    )
    val boneRazor = MagicItemDef(
        id = "ue_bone_razor", name = "Bone Razor", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint necromancy", price = 5000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate dead",
        description = "Cuts flesh as a bone dagger; if used to deliver a killing coup de grace, the victim's flesh peels away and its bones animate as a skeleton under the wielder's command, leaving the flesh intact and reattachable within 1 minute to restore a normal corpse and end the necromantic effect.",
    )
    val bookOfExtendedSummoning = MagicItemDef(
        id = "ue_book_of_extended_summoning", name = "Book of Extended Summoning", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong conjuration", price = 750.0, slot = "none",
        prerequisites = "Craft Wondrous Item, Extend Spell, summon monster I",
        description = "Applies the Extend Spell feat, without changing spell slot, to summon monster-type spells as they are cast, and counts as a metamagic rod for combining multiple metamagic effects; each book is keyed to one alignment and only works on summons of that alignment, crumbling to ash after one use. This lesser tier (750 gp) works with spells of 3rd level or lower; a medium tier (2,750 gp) works up to 6th level, and a greater tier (6,126 gp) up to 9th level.",
    )
    val bookOfTheLoremaster = MagicItemDef(
        id = "ue_book_of_the_loremaster", name = "Book of the Loremaster", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate divination", price = 15000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, clairaudience/clairvoyance",
        description = "Three times per day, a bard consulting it while using the loremaster class feature gains a +5 competence bonus when taking 10 or taking 20 on a Knowledge check.",
    )
    val bookmarkOfDeception = MagicItemDef(
        id = "ue_bookmark_of_deception", name = "Bookmark of Deception", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint illusion", price = 1500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, nondetection, secret page",
        description = "Makes the book holding it appear to be a different, usually mundane, book even under thorough reading, and protects itself and the book with nondetection.",
    )
    val bookplateOfRecall = MagicItemDef(
        id = "ue_bookplate_of_recall", name = "Bookplate of Recall", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong conjuration", price = 1000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, instant summons",
        description = "Glued into a book's cover and inscribed with a single name, lets the named individual speak the book's title once per day to summon it as instant summons.",
    )
    val boroBead = MagicItemDef(
        id = "ue_boro_bead", name = "Boro Bead", category = MagicItemCategory.WONDROUS,
        casterLevel = 16, auraSchool = "strong transmutation", price = 1000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be able to prepare extracts of the extract level to be recalled",
        description = "Once per day on command, recharges one extract of a fixed level that an alchemist bearer mixed and consumed that day, reconstituting it as if never drunk (infusions only, not potions, elixirs, bombs, mutagens, or nonmagical alchemical items). This tier (1,000 gp) recalls a 1st-level extract; separate beads exist for 2nd (4,000 gp) through 6th level (36,000 gp).",
    )
    val bottleOfMessages = MagicItemDef(
        id = "ue_bottle_of_messages", name = "Bottle of Messages", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint illusion", price = 300.0, slot = "none",
        prerequisites = "Craft Wondrous Item, magic mouth",
        description = "Turning its winding key causes a shadowy cork to solidify over 1 round, trapping up to 25 words spoken into the bottle in that time; removing the cork or smashing the bottle releases the message exactly as spoken, after which the bottle shatters.",
    )
    val bottleOfShadows = MagicItemDef(
        id = "ue_bottle_of_shadows", name = "Bottle of Shadows", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 7000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate dead",
        description = "Turned upside down, this 4-charge bottle summons a shadow to serve the bearer, draining 1 charge per round of service (dismissible as a standard action); the bottle gains 1 charge if the shadow kills a humanoid of at least 4 HD, and is restored to 4 charges at sundown.",
    )
    val bottledMisfortune = MagicItemDef(
        id = "ue_bottled_misfortune", name = "Bottled Misfortune", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate necromancy", price = 500.0, slot = "none",
        prerequisites = "Brew Potion, Craft Wondrous Item, creator must be a witch with the poison steep hex (Ultimate Magic)",
        description = "As a full-round action, a witch can transfer any single-target hex she knows (not a greater or grand hex) into this bottle's liquid, turning it into a syrup usable as injury poison; a creature struck by a weapon coated with it must save (DC 15) or suffer the hex's effects, with the syrup's potency (but not its DC) matching a single dose, and it reverts to harmless liquid after 24 hours.",
    )
    val bottledYetiFur = MagicItemDef(
        id = "ue_bottled_yeti_fur", name = "Bottled Yeti Fur", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint abjuration", price = 800.0, slot = "none",
        prerequisites = "Craft Wondrous Item, barkskin, resist energy",
        description = "Opening this flask releases fur that covers the user, granting cold resistance 5, a +2 natural armor bonus, and a +4 competence bonus on Stealth checks in ice and snow for 24 hours (or until soaked off in alcohol); the flask is expended on use.",
    )
    val boundaryChalk = MagicItemDef(
        id = "ue_boundary_chalk", name = "Boundary Chalk", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate evocation", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, wall of force",
        description = "Drawing a line with this chalk (a standard action per 5-foot segment, provoking attacks of opportunity) creates a 10-foot-tall wall of force along that line lasting 10 minutes, dismissible section by section as a swift action by touching the chalk to it; one stick can draw 100 feet of line before being used up.",
    )
    val bowlOfConjuringWaterElementals = MagicItemDef(
        id = "ue_bowl_of_conjuring_water_elementals", name = "Bowl of Conjuring Water Elementals", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate conjuration", price = 90000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, summon monster V, summon monster VI",
        description = "Filled with water and commanded as a full-round action, summons a Huge water elemental (as summon monster VI) if filled with salt water, or a Large water elemental (as summon monster V) if filled with fresh water; conjuring empties the bowl, which cannot summon again until the elemental is dismissed, killed, or its duration expires.",
    )
    val brazierOfConjuringFireElementals = MagicItemDef(
        id = "ue_brazier_of_conjuring_fire_elementals", name = "Brazier of Conjuring Fire Elementals", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate conjuration", price = 90000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, summon monster V, summon monster VI",
        description = "Filled with lit coals or wood and commanded as a full-round action, summons a Huge fire elemental (as summon monster VI) if 1 pound of burning brimstone is added, or a Large fire elemental (as summon monster V) otherwise; conjuring extinguishes the brazier, which cannot summon again until the elemental is dismissed, killed, or its duration expires.",
    )
    val campfireBead = MagicItemDef(
        id = "ue_campfire_bead", name = "Campfire Bead", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint evocation", price = 720.0, slot = "none",
        prerequisites = "Craft Wondrous Item, produce flame",
        description = "On command word, transforms into a small pile of burning logs that burns for up to 8 hours or until extinguished before reverting; the owner must wait twice as long as the fire burned before reactivating it.",
    )
    val candleOfCleanAir = MagicItemDef(
        id = "ue_candle_of_clean_air", name = "Candle of Clean Air", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate abjuration", price = 7500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, wind wall",
        description = "While lit, repels smoke, mist, cloud, and gas effects of 3rd level or lower from a 5-foot radius entirely, grants a +4 resistance bonus on saves against stronger cloud effects (including non-spell ones like dragon breath), and grants a +4 deflection bonus to AC against creatures with the air subtype in the area; burns for up to 5 minutes total before being destroyed.",
    )
    val capeOfBravado = MagicItemDef(
        id = "ue_cape_of_bravado", name = "Cape of Bravado", category = MagicItemCategory.WONDROUS,
        casterLevel = 2, auraSchool = "faint enchantment", price = 7000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, compel hostility (Ultimate Combat), creator must have 5 ranks in Bluff",
        description = "Bestows no benefit worn on the shoulders, but readied over one arm (a move action, or free with BAB +1) grants a +1 insight bonus to AC and a +5 competence bonus on Bluff checks to feint; once per day as an immediate action, the wielder can attempt to compel an opponent within 30 feet to attack him on its next turn (DC 11 Will negates).",
    )
    val cauldronOfBrewing = MagicItemDef(
        id = "ue_cauldron_of_brewing", name = "Cauldron of Brewing", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 3000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be trained in Craft (Alchemy)",
        description = "Heats any liquid placed in it to a precise, indefinitely maintained temperature while staying cool to the touch outside, granting a +5 competence bonus on Craft (alchemy) checks.",
    )
    val cauldronOfFlying = MagicItemDef(
        id = "ue_cauldron_of_flying", name = "Cauldron of Flying", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 40000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, overland flight",
        description = "Large enough for two Medium occupants, this iron cauldron and up to 500 pounds more can fly as overland flight on command, controlled by whoever spoke the word; it can carry double capacity at half speed, hovers without a Fly check, grants partial cover, and has hardness 10 and 60 hp.",
    )
    val cauldronOfPlenty = MagicItemDef(
        id = "ue_cauldron_of_plenty", name = "Cauldron of Plenty", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong conjuration", price = 15000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, create food and water, heroes' feast",
        description = "On command, instantly produces nourishing fare for up to 36 people per day, needing no fire or ingredients, and once per week can instead produce a heroes' feast for up to 12 people.",
    )
    val cauldronOfResurrection = MagicItemDef(
        id = "ue_cauldron_of_resurrection", name = "Cauldron of Resurrection", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong conjuration", price = 33000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, resurrection",
        description = "When filled with pure water and rare herbs and a corpse is placed within, restores the deceased to life once per day as raise dead (5,000 gp in materials) or resurrection (10,000 gp in materials), depending on components used.",
    )
    val cauldronOfSeeing = MagicItemDef(
        id = "ue_cauldron_of_seeing", name = "Cauldron of Seeing", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate divination", price = 42000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, scrying",
        description = "When filled with liquid, functions as a crystal ball (scrying), and can be crafted with the same additional powers a crystal ball can have for the same additional prices.",
    )
    val cauldronOfTheDead = MagicItemDef(
        id = "ue_cauldron_of_the_dead", name = "Cauldron of the Dead", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 30000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate dead",
        description = "Filled with water and rare herbs, transforms a corpse placed within into a zombie as animate dead (25 gp in materials per Hit Die, one corpse per round); the user commands up to 12 HD of undead this way, or the limit of animate dead if he can cast it, with excess causing earlier zombies to go uncontrolled.",
    )
    val cautionaryCreance = MagicItemDef(
        id = "ue_cautionary_creance", name = "Cautionary Creance", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint transmutation", price = 4000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, Reach Spell (Advanced Player's Guide), feather fall",
        description = "A light, strong 100-foot leash granting a +4 circumstance bonus on Handle Animal checks to train birds of prey and other flying predators; when leashing a flying companion or familiar, its master can cast feather fall on it at will and, if he has share spells, use it at range (up to 3rd level) once per day even without touching. Attaches to the master's forearm, giving that arm a -1 penalty on attack rolls and skill checks.",
    )
    val censerOfConjuringAirElementals = MagicItemDef(
        id = "ue_censer_of_conjuring_air_elementals", name = "Censer of Conjuring Air Elementals", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "moderate conjuration", price = 90000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, summon monster V, summon monster VI",
        description = "Filled with incense and commanded as a full-round action, summons a greater air elemental (as summon monster VII) if filled with incense of meditation, or a Large air elemental (as summon monster V) with any other incense; conjuring consumes the incense, and the censer cannot summon again until the elemental is dismissed, killed, or its duration expires.",
    )
    val chaliceOfPoisonWeeping = MagicItemDef(
        id = "ue_chalice_of_poison_weeping", name = "Chalice of Poison Weeping", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 8000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, fabricate, neutralize poison",
        description = "Once per day, expels toxins from a poisoned creature as neutralize poison, collecting the poison as a single dose (DC reduced by 4) usable or storable like any other poison; has no effect on a creature immune to poison or whose poison has run its course.",
    )
    val chaosEmerald = MagicItemDef(
        id = "ue_chaos_emerald", name = "Chaos Emerald", category = MagicItemCategory.WONDROUS,
        casterLevel = 19, auraSchool = "strong abjuration", price = 25000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, chaos hammer, entropic shield, lesser confusion, magic circle against law, creator must be chaotic",
        description = "Grants entropic shield, lesser confusion, or magic circle against law (1 charge each) or chaos hammer (2 charges); starts with 1d6+2 of a maximum 10 charges, regains 1d3-1 daily, and inflicts an unremovable negative level on any non-chaotic creature that holds or carries it (ending when dropped).",
    )
    val chimeOfResoundingSilence = MagicItemDef(
        id = "ue_chime_of_resounding_silence", name = "Chime of Resounding Silence", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate evocation", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, shout, silence",
        description = "Once per day when struck, creates a silence effect that vibrates silently for 5 rounds with a cumulative 20% chance per round of prematurely releasing the pent-up sound as a shout in a random direction; the bearer can instead trigger the shout deliberately (a standard action) or it releases randomly if the chime is dropped while vibrating, gaining the broken condition. Has no effect if struck within an area of silence it did not create.",
    )

    val all: List<MagicItemDef> = listOf(
        abjurantSalt, admixtureVial, agileAlpenstock, alluringGoldenApple, anatomyDoll,
        animatedPortrait, appleOfEternalSleep, archonsTorch, arrowMagnet, balmOfImpishGrace,
        beadOfNewtPrevention, beastBondBrand, blackSoulShard, bloodReservoirOfPhysicalProwess,
        boneRazor, bookOfExtendedSummoning, bookOfTheLoremaster, bookmarkOfDeception,
        bookplateOfRecall, boroBead, bottleOfMessages, bottleOfShadows, bottledMisfortune,
        bottledYetiFur, boundaryChalk, bowlOfConjuringWaterElementals, brazierOfConjuringFireElementals,
        campfireBead, candleOfCleanAir, capeOfBravado, cauldronOfBrewing, cauldronOfFlying,
        cauldronOfPlenty, cauldronOfResurrection, cauldronOfSeeing, cauldronOfTheDead,
        cautionaryCreance, censerOfConjuringAirElementals, chaliceOfPoisonWeeping, chaosEmerald,
        chimeOfResoundingSilence,
    )
}

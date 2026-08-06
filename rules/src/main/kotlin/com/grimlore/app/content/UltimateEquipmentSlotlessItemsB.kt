package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 5, "Wondrous Items" - Slotless Wondrous Items section
 * (pages 276-325), continued from [UltimateEquipmentSlotlessItemsA]. This file (B) covers Clamor
 * Box through Horn of Battle Clarity (35 entries). One header captured by the extraction pass
 * ("Crystal Ball Type") is a price-variant sidebar table glued onto Crystal Ball, a Core reprint,
 * not a separate item, and was discarded. Two further items in this span never appear as their own
 * headers at all - Golem Manual and Figurines of Wondrous Power - because their price-variant
 * sidebars are glued into the Goblin Skull Bomb and Feather Token blocks respectively; both were
 * confirmed as exact-name Core reprints against `core_wondrous.txt` before excluding. Goblin Fire
 * Drum (Normal/Greater tiers) is priced at its cheapest tier with the Greater tier noted in the
 * description, matching Core's own established precedent for tiered wondrous items.
 */
object UltimateEquipmentSlotlessItemsB {

    val clamorBox = MagicItemDef(
        id = "ue_clamor_box", name = "Clamor Box", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate illusion", price = 2000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, ghost sound",
        description = "This music box produces one of four thematic sounds (battle, fire, massacre, or riot) as loud as 40 people, on a delay set by its owner from 1 round to 20 minutes, persisting for 2d6 rounds once triggered.",
    )
    val coinOfTheUntroddenRoad = MagicItemDef(
        id = "ue_coin_of_the_untrodden_road", name = "Coin of the Untrodden Road", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate transmutation", price = 6000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, alter self",
        description = "Usable three times per day: a human, half-elf, or half-orc who flips and catches this coin takes a -2 penalty to the ability score boosted by her racial +2 bonus but gains a +2 inherent bonus to a random other ability score, both lasting 1 hour (negating the penalty negates the bonus too).",
    )
    val concealingPocket = MagicItemDef(
        id = "ue_concealing_pocket", name = "Concealing Pocket", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint illusion", price = 1000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, magic aura",
        description = "Once sewn onto a garment (1d4 minutes), this small pocket takes on the garment's appearance, shields any magic item hidden inside from magical detection as magic aura, and grants a +5 competence bonus on Sleight of Hand checks to conceal the item; removing it requires a DC 10 Heal or appropriate Craft check.",
    )
    val constructChannelBrick = MagicItemDef(
        id = "ue_construct_channel_brick", name = "Construct Channel Brick", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, make whole",
        description = "Shapes itself to match its bearer's holy symbol; a bearer with the channel energy class feature can focus that power through it to repair damaged constructs and objects as living creatures (positive or negative energy both work), with a bearer who has the Artifice domain adding +2d6 damage to her artificer's touch when repairing them.",
    )
    val defoliantPolish = MagicItemDef(
        id = "ue_defoliant_polish", name = "Defoliant Polish", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 800.0, slot = "none",
        prerequisites = "Craft Wondrous Item, diminish plants",
        description = "Coated on armor, produces fumes for 24 hours that wilt natural plants on contact, letting the wearer treat vegetation-choked terrain as normal (leaving a ruined path behind) and dealing 1 point of damage to plant-type creatures per successful natural attack or grapple round against the wearer.",
    )
    val doomharp = MagicItemDef(
        id = "ue_doomharp", name = "Doomharp", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint necromancy", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, cause fear",
        description = "A bone-and-sinew harp that lets a bearer with bardic performance use dirge of doom even without the required level; a bard who already has dirge of doom and plays this harp extends its radius to 60 feet.",
    )
    val dowsingSyrup = MagicItemDef(
        id = "ue_dowsing_syrup", name = "Dowsing Syrup", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate divination", price = 1000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, find the path, locate creature, locate object",
        description = "Unstoppered while thinking of a specific creature or object seen within 30 feet, then poured onto the ground, this syrup flows at 15 feet per round along the most direct route to that creature or object on the same plane, leaving a sticky trail; it cannot cross other liquids or absorbent surfaces.",
    )
    val dragonboneDivinationSticks = MagicItemDef(
        id = "ue_dragonbone_divination_sticks", name = "Dragonbone Divination Sticks", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint divination", price = 6400.0, slot = "none",
        prerequisites = "Craft Wondrous Item, augury, guidance",
        description = "Used as a divine focus for augury, adding 5% to the chance to successfully cast augury or divination; the bearer also gains a +3 luck bonus on one saving throw type, randomly determined each day (multiple sets all grant the same save).",
    )
    val drinkingHornOfBottomlessValor = MagicItemDef(
        id = "ue_drinking_horn_of_bottomless_valor", name = "Drinking Horn of Bottomless Valor", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate enchantment", price = 24000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, aid, enlarge person, heroism",
        description = "Fills with mead on command (3 charges, refreshing daily); drinking while spending 1 charge grants 1d8 temporary hit points for 1 minute (a standard action, provoking), 2 charges grants 1d8+5 temporary hit points and enlarge person for 5 minutes (a full round, provoking), and all 3 charges grants 1d8+10 temporary hit points, enlarge person for 10 minutes, and heroism for as long as enlarged (two full rounds, provoking).",
    )
    val drumOfAdvanceAndRetreat = MagicItemDef(
        id = "ue_drum_of_advance_and_retreat", name = "Drum of Advance and Retreat", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint transmutation", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, expeditious retreat",
        description = "Played with a DC 20 Perform (percussion) check (a standard action to start, free to maintain while running), grants allies within 120 feet the benefit of the Run feat for their run speed; usable up to 1 hour per day in 10-minute increments.",
    )
    val drumsOfHaste = MagicItemDef(
        id = "ue_drums_of_haste", name = "Drums of Haste", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 45000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, haste",
        description = "Played one-handed with a DC 20 Perform (percussion) check, grants up to 5 creatures the effects of haste; usable on up to 25 creatures per day.",
    )
    val dryLoadPowderHorn = MagicItemDef(
        id = "ue_dry_load_powder_horn", name = "Dry Load Powder Horn", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint conjuration", price = 2000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, air bubble (Ultimate Combat)",
        description = "Holds 20 doses of black powder; a firearm loaded directly from this horn retains a pocket of air letting it fire underwater or in a vacuum for 10 minutes or until fired, though normal underwater attack penalties and explosion risk still apply.",
    )
    val dustOfAcidConsumption = MagicItemDef(
        id = "ue_dust_of_acid_consumption", name = "Dust of Acid Consumption", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 1600.0, slot = "none",
        prerequisites = "Craft Wondrous Item, control water, disintegrate",
        description = "Thrown into up to 10 gallons of acid, instantly annihilates it and condenses into a marble-sized pellet that, when hurled as a splash weapon, releases the absorbed acid for 1d6 damage per gallon (maximum 4d6) in a 30-foot radius; used against an acid-dealing ooze instead forces a DC 18 Fortitude save or destruction, dealing 5d6 damage regardless.",
    )
    val dustOfDarkness = MagicItemDef(
        id = "ue_dust_of_darkness", name = "Dust of Darkness", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint evocation", price = 600.0, slot = "none",
        prerequisites = "Craft Wondrous Item, darkness",
        description = "Coats one creature in darkness for 1 minute, granting concealment (20% miss chance) in normal light or total concealment (50%) in dim light, with darkvision seeing through it normally; dispels and is dispelled by glitterdust's outlining effect (but not its blinding effect).",
    )
    val dustOfEmulation = MagicItemDef(
        id = "ue_dust_of_emulation", name = "Dust of Emulation", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint illusion", price = 800.0, slot = "none",
        prerequisites = "Craft Wondrous Item, disguise self",
        description = "A creature coated in this dust can interact with one item or object as if she had used Use Magic Device to emulate a class feature or race with a result of 25, applying that automatic result for 1 hour.",
    )
    val dustOfWeightyBurdens = MagicItemDef(
        id = "ue_dust_of_weighty_burdens", name = "Dust of Weighty Burdens", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 3600.0, slot = "none",
        prerequisites = "Craft Wondrous Item, slow, stone shape",
        description = "A flask holding 10 doses (or thrown whole as a splash weapon); one dose sprinkled on an object adds 100 pounds of weight, stacking with multiple applications, until scrubbed off (a full-round action per dose) or hit with 5 electricity damage per dose; a creature struck directly must save (DC 10 + 1 per dose remaining) or suffer heavy encumbrance and lose flight for 2d4 rounds, with splash targets suffering medium encumbrance instead.",
    )
    val elixirOfDragonBreath = MagicItemDef(
        id = "ue_elixir_of_dragon_breath", name = "Elixir of Dragon Breath", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate evocation", price = 1400.0, slot = "none",
        prerequisites = "Craft Wondrous Item, dragon's breath (Advanced Player's Guide)",
        description = "Lets the drinker breathe a single dragon-type blast dealing 7d6 energy damage (DC 16 Reflex half) once, matching the type/shape of the elixir's associated dragon (e.g. a 30-foot line of acid for black/copper, a 15-foot cone of fire for gold/red); unused magic fades after 1 hour.",
    )
    val embalmingThread = MagicItemDef(
        id = "ue_embalming_thread", name = "Embalming Thread", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, gentle repose, stoneskin",
        description = "Sewn into a flesh golem or zombie (1 hour per Hit Die plus a DC 20 Heal or Spellcraft check, one length per Hit Die), upgrades its damage reduction to DR 5/adamantine and slashing (or grants DR 5/slashing to variants that lack DR); a thimble holds 20 lengths, and successfully used stitches cannot be reused.",
    )
    val enmityFetish = MagicItemDef(
        id = "ue_enmity_fetish", name = "Enmity Fetish", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 40000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, instant enemy (Advanced Player's Guide), creator must have the favored enemy class feature",
        description = "Imbued with animosity toward one creature type; once per day, a ranger (or other favored-enemy class) can hold it quietly for 10 minutes to swap one favored enemy for the fetish's type for 24 hours, or spend a swift action for a weaker 10-minute swap at half favored enemy bonus.",
    )
    val escapeLadder = MagicItemDef(
        id = "ue_escape_ladder", name = "Escape Ladder", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 4000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate rope, dimension door, rope trick",
        description = "A 10-foot rope ladder that unrolls and holds itself in the air on command (climbing DC 0, holding 300 lbs. freestanding or 600 lbs. anchored) and rerolls itself toward the speaker on a second command; a third command word (usable once per day) opens a brief rope trick-like space atop it for one Medium creature, which is expelled via dimension door 1d6x100 feet away when the space collapses at the end of its turn, leaving the ladder behind.",
    )
    val exorcistsAspergillum = MagicItemDef(
        id = "ue_exorcists_aspergillum", name = "Exorcist's Aspergillum", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate divination", price = 8000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, Ectoplasmic Spell (Advanced Player's Guide), detect undead, creator must be an inquisitor",
        description = "Lets an inquisitor bearer use detect undead as part of her detect alignment ability; once per day she can spend a use of judgment to grant her spells of 3rd level or lower full effect against incorporeal creatures, as the Ectoplasmic Spell feat, for the rest of the combat.",
    )
    val eyeOfTheVoid = MagicItemDef(
        id = "ue_eye_of_the_void", name = "Eye of the Void", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate necromancy", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, fear",
        description = "Once per day, opened with one of two command words to unleash a gaze effect in either a 30-foot cone or 15-foot sphere; each creature caught must succeed at a DC 16 Will save or become frightened for 1 minute and take 1d6 Wisdom damage (success instead leaves it merely shaken for 1 minute).",
    )
    val farReachingSight = MagicItemDef(
        id = "ue_far_reaching_sight", name = "Far-Reaching Sight", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint divination", price = 4000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, true strike",
        description = "Attached to a two-handed firearm (removable as a full-round action), lets its wielder spend a full-round action on a single shot that resolves against the target's touch AC regardless of range increment.",
    )
    val flyingOintment = MagicItemDef(
        id = "ue_flying_ointment", name = "Flying Ointment", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 2250.0, slot = "none",
        prerequisites = "Craft Wondrous Item, overland flight",
        description = "Rubbed on the skin, grants the subject flight as overland flight for up to 9 hours.",
    )
    val foldingBoat = MagicItemDef(
        id = "ue_folding_boat", name = "Folding Boat", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate transmutation", price = 7200.0, slot = "none",
        prerequisites = "Craft Wondrous Item, fabricate, creator must have 2 ranks in Craft (ships)",
        description = "A small box that unfolds on command into a 10-foot boat (one pair of oars, anchor, mast, lateen sail; holds 4) or, with a second command word, a 24-foot ship (deck, five sets of oars, rudder, anchor, cabin, square-sailed mast; holds 15 with ease), with anything stored in the box appearing aboard; a third command word refolds it into a box when unoccupied.",
    )
    val formulaAlembic = MagicItemDef(
        id = "ue_formula_alembic", name = "Formula Alembic", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint divination", price = 200.0, slot = "none",
        prerequisites = "Brew Potion, Craft Wondrous Item, identify, creator must be an alchemist",
        description = "Gently heating a potion or alchemist extract in this device for 1 hour distills a few drops of liquid that, if drunk by an alchemist, teaches him that item's formula (as if recorded in his formula book) for 24 hours, in which time he may scribe it normally; works only on formulas from the alchemist extract list.",
    )
    val goblinFireDrum = MagicItemDef(
        id = "ue_goblin_fire_drum", name = "Goblin Fire Drum", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 2000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, pyrotechnics, spark (Advanced Player's Guide)",
        description = "Played with a DC 12 Perform (percussion) check (a move action each round to sustain), causes all fire within 30 feet to deal 1 extra point of damage and gives unattended flammable alchemical items in range an escalating chance (starting 10%, +5% per round) to spontaneously ignite. A greater goblin fire drum (4,500 gp) deals 2 extra fire damage and can create pyrotechnics once per day.",
    )
    val goblinSkullBomb = MagicItemDef(
        id = "ue_goblin_skull_bomb", name = "Goblin Skull Bomb", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate evocation", price = 1200.0, slot = "none",
        prerequisites = "Craft Wondrous Item, flaming sphere",
        description = "A brittle blackened skull that shatters if dropped on solid ground or thrown (range increment 10 feet); whoever touches it last bursts into flame for 5d6 damage and must save (DC 13 Reflex) or catch fire, and if this kills them, their remains burn to ash leaving behind a new goblin skull bomb.",
    )
    val graveSalt = MagicItemDef(
        id = "ue_grave_salt", name = "Grave Salt", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 1100.0, slot = "none",
        prerequisites = "Craft Wondrous Item, consecrate",
        description = "Poured in a circle (1 round per dose, a 5-foot-radius base per dose, each additional dose adding 5 feet), sanctifies the area as consecrate for 1 hour per dose; a pouch holds 5 doses. A single dose can also be hurled at an incorporeal undead within 15 feet as a ranged touch attack, forcing a DC 14 Will save or 1d4 Charisma damage.",
    )
    val grimLantern = MagicItemDef(
        id = "ue_grim_lantern", name = "Grim Lantern", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 5800.0, slot = "none",
        prerequisites = "Craft Wondrous Item, burning hands, creator cannot be good",
        description = "A skull lantern that sheds light as a bullseye lantern from trapped soulstuff; on command, it can consume that soulstuff in a burning hands blast (DC 11), extinguishing itself, and recharges its glow whenever a living creature with 1+ HD dies within 30 feet of it while empty.",
    )
    val harpOfContagion = MagicItemDef(
        id = "ue_harp_of_contagion", name = "Harp of Contagion", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate necromancy", price = 13000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, poison, resistance",
        description = "Once per day, played to target one opponent with a poison spell (DC 16), or played to grant allies within 30 feet a +2 resistance bonus against disease and poison (a standard action to sustain each round); a bard with countersong can refocus it against disease and poison instead of sonic/language effects.",
    )
    val harpOfShattering = MagicItemDef(
        id = "ue_harp_of_shattering", name = "Harp of Shattering", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint evocation", price = 8000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, break (Advanced Player's Guide), shatter",
        description = "With a DC 10 Perform (string) check, spends its 10 daily charges (refreshing at daybreak) to produce break (1 charge) or shatter (2 charges).",
    )
    val hexingDoll = MagicItemDef(
        id = "ue_hexing_doll", name = "Hexing Doll", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint enchantment", price = 2500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, bestow curse",
        description = "A creature holding or carrying this rag doll takes a -4 penalty on saves against witch hexes; alternatively, stuffed with a specific creature's hair, it lets any witch holding it add +2 to the DC of hexes used against that creature without suffering the usual penalty.",
    )
    val hornOfAntagonism = MagicItemDef(
        id = "ue_horn_of_antagonism", name = "Horn of Antagonism", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint enchantment", price = 20000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, daze monster",
        description = "Once per day, a creature with the favored enemy class feature can sound this horn as a standard action to daze one type of her favored enemies within 90 feet for 1d4 rounds (DC 13 Will negates, with a penalty equal to her favored enemy bonus against that type); a sonic mind-affecting effect that creatures unable to hear it resist automatically.",
    )
    val hornOfBattleClarity = MagicItemDef(
        id = "ue_horn_of_battle_clarity", name = "Horn of Battle Clarity", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint enchantment", price = 6000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, rage",
        description = "When blown, all creatures within 60 feet who have not yet acted in the current combat are no longer flat-footed (other flat-footed conditions/abilities are unaffected); a barbarian who sounds it can spend 2 rounds of rage to gain the superstition rage power for the rest of the battle.",
    )

    val all: List<MagicItemDef> = listOf(
        clamorBox, coinOfTheUntroddenRoad, concealingPocket, constructChannelBrick, defoliantPolish,
        doomharp, dowsingSyrup, dragonboneDivinationSticks, drinkingHornOfBottomlessValor,
        drumOfAdvanceAndRetreat, drumsOfHaste, dryLoadPowderHorn, dustOfAcidConsumption,
        dustOfDarkness, dustOfEmulation, dustOfWeightyBurdens, elixirOfDragonBreath, embalmingThread,
        enmityFetish, escapeLadder, exorcistsAspergillum, eyeOfTheVoid, farReachingSight,
        flyingOintment, foldingBoat, formulaAlembic, goblinFireDrum, goblinSkullBomb, graveSalt,
        grimLantern, harpOfContagion, harpOfShattering, hexingDoll, hornOfAntagonism,
        hornOfBattleClarity,
    )
}

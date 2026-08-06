package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 4, "Rings" (pages 166-177). Unlike the Chapter 3
 * specific-armor/weapon sections, Core Rulebook's own ring table (34 entries) was already ingested
 * into `CoreMagicItems.kt`, so this file only adds the 34 names on Ultimate Equipment's Table 4-1
 * that aren't exact Core reprints (verified name-by-name against Core's ring list before authoring;
 * all 34 Core ring names matched an extracted header and were skipped).
 *
 * A few of these new rings come in Minor/Major/Greater or Lesser/Greater/Superior price tiers on
 * the source table. Rather than splitting each tier into its own entry (as the Chapter 3 weapon
 * file did for Giant-Hide Armor etc.), these follow the convention Core's *own* tiered rings
 * already use in this codebase (`ring_of_protection`, `ring_of_energy_resistance`,
 * `ring_of_wizardry`): one [MagicItemDef] priced at the cheapest tier, with the other tiers' prices
 * and effects noted in the description text.
 */
object UltimateEquipmentRings {

    val decoyRing = MagicItemDef(
        id = "ue_decoy_ring", name = "Decoy Ring", category = MagicItemCategory.RING,
        casterLevel = 11, auraSchool = "moderate illusion", price = 12000.0, slot = "ring",
        prerequisites = "Forge Ring, mislead",
        description = "Thick mirrorlike ring that, whenever its wearer withdraws or becomes helpless, turns her invisible for 3 rounds and spawns four illusory duplicates (AC 10, Will DC 19 disbelieve) that scatter to draw attention; allies always know her true location.",
    )
    val dungeonRing = MagicItemDef(
        id = "ue_dungeon_ring", name = "Dungeon Ring", category = MagicItemCategory.RING,
        casterLevel = 8, auraSchool = "moderate divination", price = 16000.0, slot = "ring",
        prerequisites = "Forge Ring, scrying, status",
        description = "A jailer's dungeon ring (gold, set with carnelians) is magically attuned to one or more prisoner's dungeon rings (250 gp, plain iron); once a prisoner's ring is placed on a subject, only remove curse, limited wish, or miracle/wish can remove it, the jailer can remove it at will, always senses a linked wearer's location (as status), and treats them as familiar for scrying/teleport.",
    )
    val ringOfArcaneMastery = MagicItemDef(
        id = "ue_ring_of_arcane_mastery", name = "Ring of Arcane Mastery", category = MagicItemCategory.RING,
        casterLevel = 11, auraSchool = "strong abjuration and evocation", price = 20000.0, slot = "ring",
        prerequisites = "Forge Ring, imbue with spell ability, spell turning",
        description = "Ring that lets a wearer with an arcane pool store up to 4 points in it as a swift action, usable normally or to fuel a +2 Concentration bonus (1 point, free action), the pool strike magus arcana (1 point, standard action), or the reflection magus arcana (up to 4 points, immediate action).",
    )
    val ringOfArcaneSignets = MagicItemDef(
        id = "ue_ring_of_arcane_signets", name = "Ring of Arcane Signets", category = MagicItemCategory.RING,
        casterLevel = 8, auraSchool = "faint universal", price = 1000.0, slot = "ring",
        prerequisites = "Forge Ring, arcane mark",
        description = "A crystal set into this ring molds itself into a personal sigil the first time it's worn (or any shape the wearer chooses, if expected) and always reforms that shape thereafter; as a standard action the wearer can press it against any surface to brand that image there (as arcane mark), removable only by dispel magic, erase, or stronger magic.",
    )
    val ringOfContinuation = MagicItemDef(
        id = "ue_ring_of_continuation", name = "Ring of Continuation", category = MagicItemCategory.RING,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 56000.0, slot = "ring",
        prerequisites = "Forge Ring, mnemonic enhancer",
        description = "Extends any personal-range spell with a duration of 10 minutes/level or longer to last 24 hours (or until the wearer casts another personal-range spell); spells that resolve in one action are still expended after that action, and dispelling the ring's held spell removes only that spell.",
    )
    val ringOfCraftMagic = MagicItemDef(
        id = "ue_ring_of_craft_magic", name = "Ring of Craft Magic", category = MagicItemCategory.RING,
        casterLevel = 3, auraSchool = "faint transmutation", price = 12000.0, slot = "ring",
        prerequisites = "Forge Ring, creator must have the obsession racial trait",
        description = "Lets its wearer substitute a Craft check for Spellcraft to identify craftable items, and expend a spell slot or prepared spell to grant an enhancement bonus (equal to the spell's level) on one Craft or Profession check.",
    )
    val ringOfCuring = MagicItemDef(
        id = "ue_ring_of_curing", name = "Ring of Curing", category = MagicItemCategory.RING,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 10000.0, slot = "ring",
        prerequisites = "Forge Ring, Heighten Spell, consecrate",
        description = "Adds +2 to the maximum healing of any conjuration (healing) spell the wearer casts (e.g. cure light wounds maxes at 1d8+7 rather than 1d8+5), without raising her caster level or the spell's normal level cap.",
    )
    val ringOfDelayedDoom = MagicItemDef(
        id = "ue_ring_of_delayed_doom", name = "Ring of Delayed Doom", category = MagicItemCategory.RING,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 45000.0, slot = "ring",
        prerequisites = "Forge Ring, heal, time stop",
        description = "Ring set with nine garnets that lets its wearer, as an immediate action after failing a save against a harmful save-or-suffer effect, delay that effect's onset by 1 minute (destroying one garnet, repeatable each following minute); the effect still triggers when the wearer falls unconscious, removes the ring, or a minute passes without renewal, and delaying doesn't extend the effect's own duration once it starts. Price drops 5,000 gp per garnet destroyed.",
    )
    val ringOfEctoplasmicInvigoration = MagicItemDef(
        id = "ue_ring_of_ectoplasmic_invigoration", name = "Ring of Ectoplasmic Invigoration", category = MagicItemCategory.RING,
        casterLevel = 6, auraSchool = "moderate conjuration", price = 12000.0, slot = "ring",
        prerequisites = "Forge Ring, the creator must be able to summon an eidolon and have the maker's call class feature",
        description = "Lets a summoner use maker's call to absorb (rather than summon) his eidolon, gaining 2 temporary hit points per its Hit Die plus the benefits of lesser restoration; a wearer with the transposition ability can instead teleport to the eidolon's square while absorbing it.",
    )
    val ringOfEnergyShroud = MagicItemDef(
        id = "ue_ring_of_energy_shroud", name = "Ring of Energy Shroud", category = MagicItemCategory.RING,
        casterLevel = 13, auraSchool = "strong abjuration", price = 19500.0, slot = "ring",
        prerequisites = "Forge Ring, elemental aura, resist energy",
        description = "Functions as a minor ring of energy resistance (10 points against one energy type), but once per day as an immediate action the wearer can instead fully negate an incoming acid/cold/electricity/fire attack against herself and convert it into an elemental aura effect of the matching energy type.",
    )
    val ringOfFerociousAction = MagicItemDef(
        id = "ue_ring_of_ferocious_action", name = "Ring of Ferocious Action", category = MagicItemCategory.RING,
        casterLevel = 5, auraSchool = "faint transmutation", price = 3000.0, slot = "ring",
        prerequisites = "Forge Ring, haste, stabilize",
        description = "Once per day, when the wearer is staggered by an enemy's attack, she can ignore that staggered condition for up to 5 rounds (though she can still become staggered again separately).",
    )
    val ringOfFoeFocus = MagicItemDef(
        id = "ue_ring_of_foe_focus", name = "Ring of Foe Focus", category = MagicItemCategory.RING,
        casterLevel = 5, auraSchool = "faint conjuration", price = 10000.0, slot = "ring",
        prerequisites = "Forge Ring, shield",
        description = "Lets its wearer designate, at will, one visible foe as a particularly dangerous enemy, granting a +2 bonus to AC and saves against that foe's attacks until she designates a new one.",
    )
    val ringOfForcefangs = MagicItemDef(
        id = "ue_ring_of_forcefangs", name = "Ring of Forcefangs", category = MagicItemCategory.RING,
        casterLevel = 9, auraSchool = "moderate evocation", price = 8000.0, slot = "ring",
        prerequisites = "Forge Ring, Heighten Spell, magic missile",
        description = "Absorbs any force spell/spell-like ability targeting the wearer, gaining charges equal to the effect's spell level (up to 9 stored; an attack that would exceed the cap isn't negated); on command the wearer can spend stored charges to fire magic missile bolts (1 per charge, max 5/round).",
    )
    val ringOfGritMastery = MagicItemDef(
        id = "ue_ring_of_grit_mastery", name = "Ring of Grit Mastery", category = MagicItemCategory.RING,
        casterLevel = 3, auraSchool = "faint abjuration and evocation", price = 6840.0, slot = "ring",
        prerequisites = "Forge Ring, anticipate peril, bullet shield, creator must have the grit class feature",
        description = "Twice per day, a gunslinger can store a just-regained grit point in this ring instead (up to 2 stored); she can later spend 1 stored point for a +2 insight bonus to initiative (no action) or 2 stored points to cast bullet shield (standard action). Stored grit vanishes at dawn.",
    )
    val ringOfInnerFortitude = MagicItemDef(
        id = "ue_ring_of_inner_fortitude", name = "Ring of Inner Fortitude", category = MagicItemCategory.RING,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 18000.0, slot = "ring",
        prerequisites = "Forge Ring, restoration",
        description = "Reduces ability damage/temporary penalties the wearer takes by 2 points and ability drain by 1 (minor tier, 18,000 gp); a major ring (42,000 gp) reduces by 4/2, a greater ring (66,000 gp) by 6/3. Applies across all affected scores if an effect hits several at once, doesn't grant immunity to the underlying condition, and also blocks any beneficial effect it would negate the drawback of.",
    )
    val ringOfKiMastery = MagicItemDef(
        id = "ue_ring_of_ki_mastery", name = "Ring of Ki Mastery", category = MagicItemCategory.RING,
        casterLevel = 5, auraSchool = "faint transmutation", price = 10000.0, slot = "ring",
        prerequisites = "Forge Ring, ki leech, the creator must be able to use ki",
        description = "Lets a wearer with a ki pool store up to 2 ki points in the ring as a swift action; with at least 1 stored she gains +2 CMD against grapple/reposition/trip, and with 2 stored she reduces the ki cost of any ninja trick or ki ability by 1 (minimum 1).",
    )
    val ringOfManiacalDevices = MagicItemDef(
        id = "ue_ring_of_maniacal_devices", name = "Ring of Maniacal Devices", category = MagicItemCategory.RING,
        casterLevel = 3, auraSchool = "faint transmutation", price = 5000.0, slot = "ring",
        prerequisites = "Forge Ring, fox's cunning, creator must have 5 ranks in the relevant skill",
        description = "Grants a +5 competence bonus on Craft (traps) and Disable Device checks, usable untrained even with no ranks.",
    )
    val ringOfRatFangs = MagicItemDef(
        id = "ue_ring_of_rat_fangs", name = "Ring of Rat Fangs", category = MagicItemCategory.RING,
        casterLevel = 3, auraSchool = "faint transmutation", price = 5000.0, slot = "ring",
        prerequisites = "Forge Ring, magic fang, polymorph",
        description = "Grants a primary bite natural attack (1d4 piercing for a Medium wearer, 1d3 for Small); after about a week of wear the wearer's features subtly become more ratlike without changing her race.",
    )
    val ringOfRetribution = MagicItemDef(
        id = "ue_ring_of_retribution", name = "Ring of Retribution", category = MagicItemCategory.RING,
        casterLevel = 13, auraSchool = "strong evocation", price = 15000.0, slot = "ring",
        prerequisites = "Forge Ring, Quicken Spell, fireball",
        description = "Once per day as an immediate action, this charred bone ring can detonate in a 30-foot burst for 10d6 fire damage (DC 14 Reflex half); if the detonation kills the wearer, her other gear must also save against the blast (magic items get the save, mundane gear doesn't), though the ring itself is never destroyed.",
    )
    val ringOfReturn = MagicItemDef(
        id = "ue_ring_of_return", name = "Ring of Return", category = MagicItemCategory.RING,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 33600.0, slot = "ring",
        prerequisites = "Forge Ring, dimension door",
        description = "Up to three times per day as a move action, the wearer can link one of three gemstones to her current square; as a swift action she can then teleport to any unoccupied linked square within 100 feet.",
    )
    val ringOfRevelation = MagicItemDef(
        id = "ue_ring_of_revelation", name = "Ring of Revelation", category = MagicItemCategory.RING,
        casterLevel = 11, auraSchool = "moderate (school varies)", price = 10000.0, slot = "ring",
        prerequisites = "Forge Ring, creator must be an oracle with the desired revelation",
        description = "Grants a wearing oracle access to a specific revelation tied to her mystery (an extra daily use if she already has it); has no effect on non-oracles. Lesser rings (10,000 gp) hold a revelation with no or under-6th-level prerequisite, greater rings (16,000 gp) one requiring 7th level, and superior rings (24,000 gp) one requiring 11th level.",
    )
    val ringOfSacredMistletoe = MagicItemDef(
        id = "ue_ring_of_sacred_mistletoe", name = "Ring of Sacred Mistletoe", category = MagicItemCategory.RING,
        casterLevel = 1, auraSchool = "faint transmutation", price = 6000.0, slot = "ring",
        prerequisites = "Forge Ring, pass without trace, shillelagh",
        description = "Living-mistletoe ring granting a +2 competence bonus on Handle Animal, Knowledge (nature), and wild empathy; a wearer with woodland stride can move through magically manipulated plants unimpeded, and can cast shillelagh once per day.",
    )
    val ringOfStrengthSapping = MagicItemDef(
        id = "ue_ring_of_strength_sapping", name = "Ring of Strength Sapping", category = MagicItemCategory.RING,
        casterLevel = 7, auraSchool = "moderate necromancy", price = 8000.0, slot = "ring",
        prerequisites = "Forge Ring, bull's strength, ray of enfeeblement",
        description = "Once per day as a swift action, an unarmed hit against a living creature also forces a DC 20 Fortitude save or 1d4 Strength damage; if it deals any Strength damage this way, the wearer gains a +2 enhancement bonus to Strength for 1 minute.",
    )
    val ringOfSwarmingStabs = MagicItemDef(
        id = "ue_ring_of_swarming_stabs", name = "Ring of Swarming Stabs", category = MagicItemCategory.RING,
        casterLevel = 5, auraSchool = "faint transmutation", price = 6000.0, slot = "ring",
        prerequisites = "Forge Ring, guidance, creator must be able to sneak attack",
        description = "Twice per day while flanking, the wearer can deal an extra 1d6 damage as a swift action on a successful melee attack against the flanked foe (a sneak attack for effects that reduce/negate such damage).",
    )
    val ringOfTacticalPrecision = MagicItemDef(
        id = "ue_ring_of_tactical_precision", name = "Ring of Tactical Precision", category = MagicItemCategory.RING,
        casterLevel = 3, auraSchool = "moderate transmutation", price = 11000.0, slot = "ring",
        prerequisites = "Forge Ring, creator must have 5 ranks of Profession (soldier) and at least one teamwork feat",
        description = "Grants a +5 competence bonus on Profession (soldier) and a +1 boost to any numeric bonus the wearer gives or receives from a teamwork feat or aid another; wearing it for 1 hour lets a creature imbue it with a teamwork feat she knows for 24 hours, usable by any wearer cooperating with her (replacing any previously imbued feat).",
    )
    val ringOfTheEcclesiarch = MagicItemDef(
        id = "ue_ring_of_the_ecclesiarch", name = "Ring of the Ecclesiarch", category = MagicItemCategory.RING,
        casterLevel = 5, auraSchool = "faint enchantment", price = 28500.0, slot = "ring",
        prerequisites = "Forge Ring, arcane mark, enter image, enthrall, prayer, creator must have 5 ranks of Diplomacy and Knowledge (religion) and the ability to cast divine spells",
        description = "After 24 hours worn, engraves itself with the wearer's deity's holy symbol and can seal/mark surfaces as arcane mark at will; grants a +5 competence bonus on Diplomacy and Knowledge (religion), doubles Leadership followers (whose zealous devotion grants them +4 morale vs. enchantment), and once per day lets the wearer cast prayer or enter image (Advanced Player's Guide).",
    )
    val ringOfTheGraspingGrave = MagicItemDef(
        id = "ue_ring_of_the_grasping_grave", name = "Ring of the Grasping Grave", category = MagicItemCategory.RING,
        casterLevel = 1, auraSchool = "faint necromancy", price = 2000.0, slot = "ring",
        prerequisites = "Forge Ring, sculpt corpse (Advanced Player's Guide)",
        description = "A melee touch attack against an undead creature no larger than one size category above the wearer (harmlessly, even to the wearer) cuts it off from undying energy on a hit, preventing positive/negative energy from healing or aiding it for 1d4 rounds (positive energy still harms it normally during that time).",
    )
    val ringOfTheSeaStrider = MagicItemDef(
        id = "ue_ring_of_the_sea_strider", name = "Ring of the Sea Strider", category = MagicItemCategory.RING,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 14000.0, slot = "ring",
        prerequisites = "Forge Ring, dimension door, touch of the sea",
        description = "Grants a 30-foot swim speed (with the usual +8 racial bonus on Swim checks that grants) and, once per day as a swift action while touching liquid, lets the wearer use dimension door along a contiguous body of liquid.",
    )
    val ringOfTheSophisticate = MagicItemDef(
        id = "ue_ring_of_the_sophisticate", name = "Ring of the Sophisticate", category = MagicItemCategory.RING,
        casterLevel = 8, auraSchool = "moderate transmutation and divination", price = 11000.0, slot = "ring",
        prerequisites = "Forge Ring, know direction, locate creature, locate object, creator must have at least 4 ranks in both Sense Motive and Knowledge (local)",
        description = "Grants a +4 competence bonus on Sense Motive and Knowledge (local); once per day on command casts locate creature or locate object, and at will can point toward the nearest tavern-equivalent establishment in a village-or-larger settlement within 20 miles.",
    )
    val ringOfTheTroglodyte = MagicItemDef(
        id = "ue_ring_of_the_troglodyte", name = "Ring of the Troglodyte", category = MagicItemCategory.RING,
        casterLevel = 5, auraSchool = "faint conjuration", price = 12000.0, slot = "ring",
        prerequisites = "Forge Ring, stinking cloud",
        description = "Twice per day on command, produces a lingering stench (a poison effect) in a 10-foot radius centered on the wearer (who is immune) until dismissed; other creatures starting their turn in it must save (DC 14 Fortitude) or be sickened for 1 round, or nauseated instead if already sickened.",
    )
    val ringOfTransposition = MagicItemDef(
        id = "ue_ring_of_transposition", name = "Ring of Transposition", category = MagicItemCategory.RING,
        casterLevel = 10, auraSchool = "moderate conjuration", price = 10800.0, slot = "ring",
        prerequisites = "Forge Ring, dimension door",
        description = "On command the wearer can bind another ring (magic or mundane) to this one by touch; once per day she can speak a command word to swap places with the bonded ring's wearer within 800 feet (as dimension door against a willing target), trading the rings themselves and breaking the bond in the process. A bond can also be broken by a successful dispel check against the ring's caster level.",
    )
    val scholarsRing = MagicItemDef(
        id = "ue_scholars_ring", name = "Scholar's Ring", category = MagicItemCategory.RING,
        casterLevel = 5, auraSchool = "moderate conjuration", price = 8700.0, slot = "ring",
        prerequisites = "Forge Ring, comprehend languages, legend lore",
        description = "Grants continuous comprehend languages and a +5 competence bonus on Knowledge (history); once every 5 days, after a Knowledge (history) check aided by the ring on a subject studied that week, the wearer can invoke legend lore on that subject.",
    )
    val spiritualistRings = MagicItemDef(
        id = "ue_spiritualist_rings", name = "Spiritualist Rings", category = MagicItemCategory.RING,
        casterLevel = 12, auraSchool = "strong necromancy", price = 70000.0, slot = "ring",
        prerequisites = "Forge Ring, speak with dead, spectral hand, plane shift",
        description = "A set of four rings worn together (occupying only one ring slot) letting the wearer use speak with dead (10 minutes, 3/day) and spectral hand (3/day), granting weapons she wields the ghost touch property, and giving a +4 sacred or profane bonus (chosen by alignment, fixed for neutral wearers on first donning) on saves against positive/negative energy effects.",
    )
    val steelhandCircle = MagicItemDef(
        id = "ue_steelhand_circle", name = "Steelhand Circle", category = MagicItemCategory.RING,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 12000.0, slot = "ring",
        prerequisites = "Forge Ring, stone fist, stoneskin",
        description = "Lets the wearer ignore the first 5 points of an object's hardness when sundering or smashing it, and removes the usual -4 penalty for an unarmed disarm combat maneuver check; once per day as an immediate action declared before damage is rolled, a critical hit or sneak attack against her has a 50% chance to be negated and rerolled as normal damage instead.",
    )

    val all: List<MagicItemDef> = listOf(
        decoyRing, dungeonRing, ringOfArcaneMastery, ringOfArcaneSignets, ringOfContinuation,
        ringOfCraftMagic, ringOfCuring, ringOfDelayedDoom, ringOfEctoplasmicInvigoration,
        ringOfEnergyShroud, ringOfFerociousAction, ringOfFoeFocus, ringOfForcefangs,
        ringOfGritMastery, ringOfInnerFortitude, ringOfKiMastery, ringOfManiacalDevices,
        ringOfRatFangs, ringOfRetribution, ringOfReturn, ringOfRevelation, ringOfSacredMistletoe,
        ringOfStrengthSapping, ringOfSwarmingStabs, ringOfTacticalPrecision, ringOfTheEcclesiarch,
        ringOfTheGraspingGrave, ringOfTheSeaStrider, ringOfTheSophisticate, ringOfTheTroglodyte,
        ringOfTransposition, scholarsRing, spiritualistRings, steelhandCircle,
    )
}

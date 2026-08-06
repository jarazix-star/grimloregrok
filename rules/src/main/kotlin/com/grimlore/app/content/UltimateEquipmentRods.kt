package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 4, "Rods" (pages 178-191). Core Rulebook's own rod
 * table (24 entries: 18 classic named rods + the 6 basic metamagic rods) was already ingested into
 * `CoreMagicItems.kt`; every one of those 24 names was found among the extracted headers here and
 * skipped, leaving 22 new named rods plus 23 new metamagic-feat rods (this section's "Metamagic
 * Rods" subsection lists 29 named entries total: the 6 Core already covers, plus 23 new ones for
 * metamagic feats Core never had a rod for at all).
 *
 * Every metamagic rod (new or Core's existing 6) comes in Lesser/normal/Greater price tiers on the
 * source table. Core's own 6 existing metamagic rod entries are priced at the *normal* tier (e.g.
 * `metamagic_rod_empower` = 32,500 gp, matching Empower's normal-tier price, not its 9,000 gp
 * Lesser or 73,000 gp Greater tier) and don't otherwise document the Lesser/Greater options, so
 * this file leaves Lesser/Greater tiers of Core's 6 existing rods out of scope entirely rather than
 * inventing a modeling choice Core's own entries don't make. The 23 new metamagic rods below follow
 * that same normal-tier-priced convention for consistency, noting the Lesser/Greater prices in the
 * description text (matching [UltimateEquipmentRings]'s tiered-ring convention).
 *
 * One source header ("ROD OF ENEMY DETECTION") is itself an exact Core reprint (23,500 gp, matches
 * `rod_of_enemy_detection`) whose text got glued into the Rod of Dwarven Might block by an inset
 * sidebar table (the recurring failure mode from Chapter 3); it's skipped like the other 23 exact
 * Core matches, and Rod of Dwarven Might's own construction requirements were recovered separately.
 */
object UltimateEquipmentRods {

    // --- Named rods ---

    val conduitRod = MagicItemDef(
        id = "ue_conduit_rod", name = "Conduit Rod", category = MagicItemCategory.ROD,
        casterLevel = 12, auraSchool = "moderate abjuration", price = 12000.0, slot = "rod",
        prerequisites = "Craft Rod, dimension door, lightning bolt, resist energy",
        description = "Rod granting the holder electricity resistance 5 and +1 effective caster level for electricity spells; once per day as a free action, casting an electricity spell lets her teleport anywhere within that spell's area, unaffected by it otherwise.",
    )
    val earthbindRod = MagicItemDef(
        id = "ue_earthbind_rod", name = "Earthbind Rod", category = MagicItemCategory.ROD,
        casterLevel = 6, auraSchool = "moderate transmutation", price = 26500.0, slot = "rod",
        prerequisites = "Craft Rod, stone shape",
        description = "+1 light mace granting a +4 circumstance bonus to CMD against bull rush/grapple/overrun/reposition/trip while the wielder is an oread, has the earth subtype, or stands on earth/stone; three times per day, a hit against a foe standing on earth/stone can entangle it for 1d4 rounds (DC 18 Fortitude negates).",
    )
    val fieryNimbusRod = MagicItemDef(
        id = "ue_fiery_nimbus_rod", name = "Fiery Nimbus Rod", category = MagicItemCategory.ROD,
        casterLevel = 6, auraSchool = "moderate evocation", price = 22305.0, slot = "rod",
        prerequisites = "Craft Wondrous Item, flame blade, flame strike or fireball, faerie fire",
        description = "+1 flaming burst light mace; a confirmed critical also ignites the target with cold blue flames for 1d4 rounds (illuminating as faerie fire and dealing +1d10 fire whenever a melee attack damages it); once per day as a free action after a hit, the wielder can trigger this nimbus without a critical.",
    )
    val groundingRod = MagicItemDef(
        id = "ue_grounding_rod", name = "Grounding Rod", category = MagicItemCategory.ROD,
        casterLevel = 5, auraSchool = "faint abjuration", price = 12000.0, slot = "rod",
        prerequisites = "Craft Rod, dispel magic, lightning bolt, resist energy",
        description = "6-foot silver-and-iron rod that, driven into the ground (a move/standard/full-round action depending on terrain) up to three times per day, projects a 40-foot field granting electricity resistance 5 and forcing electricity-descriptor casters within it to beat a DC 16 caster level check or lose the spell.",
    )
    val liberatorsRod = MagicItemDef(
        id = "ue_liberators_rod", name = "Liberator's Rod", category = MagicItemCategory.ROD,
        casterLevel = 9, auraSchool = "moderate abjuration", price = 30000.0, slot = "rod",
        prerequisites = "Craft Magic Arms and Armor, Craft Rod, break enchantment, cast out (Advanced Player's Guide), continual flame",
        description = "+1 merciful light mace topped with a continual flame (suppressed together with the merciful property on command); on command, touching a creature that failed a save against a charm, compulsion, or possession effect grants it a new save to end that effect (once only); once per day it can also cast break enchantment.",
    )
    val rodOfBalance = MagicItemDef(
        id = "ue_rod_of_balance", name = "Rod of Balance", category = MagicItemCategory.ROD,
        casterLevel = 5, auraSchool = "faint abjuration and transmutation", price = 15000.0, slot = "rod",
        prerequisites = "Craft Rod, cat's grace, feather fall, jump",
        description = "Collapsed rod with no powers until a button extends it to 5 feet (a move action); extended, it grants +10 competence on Acrobatics for jumps (doubling jump distance), a +4 dodge bonus to AC (instead of +2) while fighting defensively, immunity to being knocked prone, and half damage from falling.",
    )
    val rodOfBeguiling = MagicItemDef(
        id = "ue_rod_of_beguiling", name = "Rod of Beguiling", category = MagicItemCategory.ROD,
        casterLevel = 5, auraSchool = "faint abjuration", price = 18000.0, slot = "rod",
        prerequisites = "Craft Rod, hypnosis",
        description = "Grants a +5 competence bonus on Bluff and Sleight of Hand and on opposed Charisma checks to command charmed creatures; lets a bard's fascinate, suggestion, and mass suggestion performances work as if 5 levels higher, and grants +5 on Perform checks made for distraction.",
    )
    val rodOfDwarvenMight = MagicItemDef(
        id = "ue_rod_of_dwarven_might", name = "Rod of Dwarven Might", category = MagicItemCategory.ROD,
        casterLevel = 19, auraSchool = "strong transmutation", price = 80000.0, slot = "rod",
        prerequisites = "Craft Magic Arms and Armor, Craft Rod, bull's strength, creator must be a dwarf",
        description = "Dwarven counterpart to the rod of lordly might with no spell-like powers, but +1 to all AC/attack/CMD/CMB/save bonuses from a dwarf's racial traits; its buttons transform it between a +1 returning light hammer (normal form), a +3 dwarven longhammer, a +4 dwarven waraxe, or a +2 light/heavy crossbow.",
    )
    val rodOfEscape = MagicItemDef(
        id = "ue_rod_of_escape", name = "Rod of Escape", category = MagicItemCategory.ROD,
        casterLevel = 5, auraSchool = "faint evocation", price = 15000.0, slot = "rod",
        prerequisites = "Craft Rod, bull's strength, cat's grace, shatter",
        description = "Cold iron rod granting +5 CMD to resist or escape a grapple (and immunity to being pinned) while wielded, plus a +5 competence bonus on Escape Artist checks against nonmagical restraints merely by being carried (not necessarily in hand).",
    )
    val rodOfIce = MagicItemDef(
        id = "ue_rod_of_ice", name = "Rod of Ice", category = MagicItemCategory.ROD,
        casterLevel = 9, auraSchool = "moderate evocation", price = 8500.0, slot = "rod",
        prerequisites = "Craft Rod, cone of cold",
        description = "Ice-cold rod usable as a melee touch attack dealing 1d4 cold damage; once per day on command it can instead touch the ground to create a 30-foot cone of grease-like ice.",
    )
    val rodOfMindMastery = MagicItemDef(
        id = "ue_rod_of_mind_mastery", name = "Rod of Mind Mastery", category = MagicItemCategory.ROD,
        casterLevel = 7, auraSchool = "moderate abjuration and divination", price = 67000.0, slot = "rod",
        prerequisites = "Craft Rod, detect thoughts, discern lies, nondetection",
        description = "Grants the wielder a constant nondetection effect; three times per day on command she can use detect thoughts, and once per day as an immediate action she can use discern lies.",
    )
    val rodOfNettles = MagicItemDef(
        id = "ue_rod_of_nettles", name = "Rod of Nettles", category = MagicItemCategory.ROD,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 18000.0, slot = "rod",
        prerequisites = "Craft Rod, plant growth, poison",
        description = "+1 light mace dealing no normal damage; its venomous touch instead deals 1d3 Dexterity damage and sickens for 1d6 rounds (DC 14 Fortitude negates the sickened effect and halves the damage; no save on a critical). Once per day on command it can also turn a 20-foot cube of vegetation into nettle-choked overgrowth that affects entering or present creatures the same way (creatures with natural armor +3 or better are immune; a successful save also grants 24-hour immunity to the area).",
    )
    val rodOfRuin = MagicItemDef(
        id = "ue_rod_of_ruin", name = "Rod of Ruin", category = MagicItemCategory.ROD,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 16000.0, slot = "rod",
        prerequisites = "Craft Rod, disintegrate",
        description = "Decaying-looking rod that, up to three times per day on command, touches a nonmagical inanimate object (up to door-sized, no more than a 5-by-5-foot area) to give it the broken condition.",
    )
    val rodOfShadows = MagicItemDef(
        id = "ue_rod_of_shadows", name = "Rod of Shadows", category = MagicItemCategory.ROD,
        casterLevel = 8, auraSchool = "moderate abjuration", price = 64305.0, slot = "rod",
        prerequisites = "Craft Rod, deeper darkness, true seeing",
        description = "+2 light mace granting see in darkness; three times per day the wielder can touch a target (a standard action provoking attacks of opportunity) to create a deeper darkness effect (caster level 8th).",
    )
    val rodOfSteadfastResolve = MagicItemDef(
        id = "ue_rod_of_steadfast_resolve", name = "Rod of Steadfast Resolve", category = MagicItemCategory.ROD,
        casterLevel = 9, auraSchool = "moderate abjuration", price = 38305.0, slot = "rod",
        prerequisites = "Craft Rod, bless, calm emotion, creator must have the human subtype",
        description = "+2 light mace shaped like a clenched fist that grants allies within a 20-foot burst a +2 morale bonus on saves against fear/emotion effects (+4 for allies with the human subtype); once per day as an immediate action, the wielder or one ally in the aura can reroll a failed save against a fear or emotion effect (must take the new result).",
    )
    val rodOfTheAboleth = MagicItemDef(
        id = "ue_rod_of_the_aboleth", name = "Rod of the Aboleth", category = MagicItemCategory.ROD,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 29000.0, slot = "rod",
        prerequisites = "Craft Rod, aboleth's lung, acid arrow, touch of the sea (Advanced Player's Guide)",
        description = "+1 corrosive light mace; once per day as a free action on a hit it can instead deal 1d4 Constitution damage (DC 18 Fortitude negates) or inflict an aboleth's lung-like effect (DC 13 Will negates); on command the wielder can gain a 60-foot swim speed for up to 1 minute per day (usable in 1-round increments).",
    )
    val rodOfTheWayang = MagicItemDef(
        id = "ue_rod_of_the_wayang", name = "Rod of the Wayang", category = MagicItemCategory.ROD,
        casterLevel = 8, auraSchool = "moderate evocation", price = 12000.0, slot = "rod",
        prerequisites = "Craft Rod, greater shadow conjuration, greater shadow evocation",
        description = "Increases the save DC by 1 for any shadow-subschool spell the wielder casts; once per day on command she can treat positive and negative energy as an undead would (harmed by positive, healed by negative) for 1 minute.",
    )
    val rodOfThunderousForce = MagicItemDef(
        id = "ue_rod_of_thunderous_force", name = "Rod of Thunderous Force", category = MagicItemCategory.ROD,
        casterLevel = 9, auraSchool = "moderate evocation", price = 5400.0, slot = "rod",
        prerequisites = "Craft Rod, blindness/deafness, wall of force",
        description = "Once per day on command, slamming the rod against the ground releases a 20-foot burst of sonic/force energy centered on the (unaffected) wielder, knocking others prone and deafening them for 1d4 rounds unless they succeed at a DC 19 Fortitude save.",
    )
    val saplingRod = MagicItemDef(
        id = "ue_sapling_rod", name = "Sapling Rod", category = MagicItemCategory.ROD,
        casterLevel = 9, auraSchool = "moderate conjuration and transmutation", price = 16650.0, slot = "rod",
        prerequisites = "Craft Rod, cure moderate wounds, grove of respite (Advanced Player's Guide), lesser restoration",
        description = "Grants a +5 competence bonus on Survival checks in the wild and extends woodland stride to allies within 20 feet; planted in earth for an hour, it grows into a tree bearing 2d4 fruit once per week (each piece grants cure moderate wounds or lesser restoration, max two per creature per blooming, spoiling after 24 hours).",
    )
    val scepterOfHeaven = MagicItemDef(
        id = "ue_scepter_of_heaven", name = "Scepter of Heaven", category = MagicItemCategory.ROD,
        casterLevel = 10, auraSchool = "moderate evocation", price = 74000.0, slot = "rod",
        prerequisites = "Craft Magic Arms and Armor, Craft Rod, bless weapon, dispel evil, holy smite, holy sword, holy word, spear of purity, creator must be good",
        description = "+1 evil outsider bane morningstar; wielded by a good creature it grants a +2 sacred bonus on dispel checks against evil-descriptor effects or evil outsiders, at-will bless weapon on command, and a daily spear of purity (Ultimate Magic). Paired with a crown of heaven its caster level rises to 15th and it gains the holy property plus daily holy smite/holy sword/holy word. Any evil creature attempting to wield it takes a permanent-while-held negative level.",
    )
    val suzerainScepter = MagicItemDef(
        id = "ue_suzerain_scepter", name = "Suzerain Scepter", category = MagicItemCategory.ROD,
        casterLevel = 7, auraSchool = "moderate enchantment", price = 20000.0, slot = "rod",
        prerequisites = "Craft Rod, Leadership, bless, good hope, greater command, the creator must have the Leadership feat",
        description = "Grants a +5 competence bonus on Knowledge (nobility) and Diplomacy; once per day on command affects up to seven creatures with good hope; a Leadership-feat wielder attracts double followers (lost after a week away from the scepter) and radiates a permanent bless effect on cohorts, followers, companions, familiars, and charmed or summoned creatures, with any other morale bonus she grants such creatures increased by 1.",
    )
    val trapStealersRod = MagicItemDef(
        id = "ue_trap_stealers_rod", name = "Trap-Stealer's Rod", category = MagicItemCategory.ROD,
        casterLevel = 15, auraSchool = "strong transmutation", price = 13500.0, slot = "rod",
        prerequisites = "Craft Rod, create pit, knock, plane shift",
        description = "Hooked iron rod usable as a crowbar (+4 circumstance bonus forcing open doors/chests); on command it becomes masterwork thieves' tools (+4 competence bonus on Disable Device) and back again. Disabling a trap by 5 or more over the DC with these tools lets the wielder magically steal it into extradimensional storage (terrain reworks as if it never existed); within 24 hours she can place it in a new, structurally compatible location, or it automatically returns to its original spot after 24 hours. Usable once per day.",
    )

    // --- Metamagic rods (new feats beyond Core's existing Empower/Enlarge/Extend/Maximize/Quicken/Silent) ---

    val bouncingMetamagicRod = MagicItemDef(
        id = "ue_bouncing_metamagic_rod", name = "Bouncing Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 11000.0, slot = "rod",
        prerequisites = "Craft Rod, Bouncing Spell",
        description = "Lets the wielder cast up to three spells per day that bounce to a new target on a miss, as the Bouncing Spell feat (Advanced Player's Guide); lesser (3,000 gp) and greater (24,500 gp) tiers are also available.",
    )
    val burningMetamagicRod = MagicItemDef(
        id = "ue_burning_metamagic_rod", name = "Burning Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 32500.0, slot = "rod",
        prerequisites = "Craft Rod, Burning Spell",
        description = "Lets the wielder cast up to three spells per day that deal extra acid or fire damage, as the Burning Spell feat (Ultimate Magic); lesser (9,000 gp) and greater (73,000 gp) tiers are also available.",
    )
    val concussiveMetamagicRod = MagicItemDef(
        id = "ue_concussive_metamagic_rod", name = "Concussive Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 32500.0, slot = "rod",
        prerequisites = "Craft Rod, Concussive Spell",
        description = "Lets the wielder cast up to three sonic-descriptor spells per day that impose a -2 penalty on attack rolls, saves, and skill/ability checks (for rounds equal to the spell's level) on creatures damaged by them, as the Concussive Spell feat (Ultimate Magic); lesser (9,000 gp) and greater (73,000 gp) tiers are also available.",
    )
    val dazingMetamagicRod = MagicItemDef(
        id = "ue_dazing_metamagic_rod", name = "Dazing Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 54000.0, slot = "rod",
        prerequisites = "Craft Rod, Dazing Spell",
        description = "Lets the wielder cast up to three spells per day that daze affected creatures, as the Dazing Spell feat (Advanced Player's Guide); lesser (14,000 gp) and greater (121,500 gp) tiers are also available.",
    )
    val disruptiveMetamagicRod = MagicItemDef(
        id = "ue_disruptive_metamagic_rod", name = "Disruptive Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 11000.0, slot = "rod",
        prerequisites = "Craft Rod, Disruptive Spell",
        description = "Lets the wielder cast up to three spells per day that disrupt spellcasting, as the Disruptive Spell feat (Advanced Player's Guide); lesser (3,000 gp) and greater (24,500 gp) tiers are also available.",
    )
    val echoingMetamagicRod = MagicItemDef(
        id = "ue_echoing_metamagic_rod", name = "Echoing Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 54000.0, slot = "rod",
        prerequisites = "Craft Rod, Echoing Spell",
        description = "Lets the wielder cast up to three spells per day that can be cast a second time that day, as the Echoing Spell feat (Ultimate Magic); lesser (14,000 gp) and greater (121,500 gp) tiers are also available.",
    )
    val ectoplasmicMetamagicRod = MagicItemDef(
        id = "ue_ectoplasmic_metamagic_rod", name = "Ectoplasmic Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 11000.0, slot = "rod",
        prerequisites = "Craft Rod, Ectoplasmic Spell",
        description = "Lets the wielder cast up to three spells per day that have full effect against incorporeal creatures, as the Ectoplasmic Spell feat (Advanced Player's Guide); lesser (3,000 gp) and greater (24,500 gp) tiers are also available.",
    )
    val elementalMetamagicRod = MagicItemDef(
        id = "ue_elemental_metamagic_rod", name = "Elemental Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 11000.0, slot = "rod",
        prerequisites = "Craft Rod, Elemental Spell",
        description = "Built to a specific energy type (acid, cold, electricity, or fire); lets the wielder cast up to three spells per day that deal that energy type instead of their normal damage type, as the Elemental Spell feat (Advanced Player's Guide); lesser (3,000 gp) and greater (24,500 gp) tiers are also available.",
    )
    val flaringMetamagicRod = MagicItemDef(
        id = "ue_flaring_metamagic_rod", name = "Flaring Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 11000.0, slot = "rod",
        prerequisites = "Craft Rod, Flaring Spell",
        description = "Lets the wielder cast up to three electricity/fire/light-descriptor spells per day that dazzle creatures damaged by them (for rounds equal to the spell's level), as the Flaring Spell feat (Ultimate Magic); lesser (3,000 gp) and greater (24,500 gp) tiers are also available.",
    )
    val focusedMetamagicRod = MagicItemDef(
        id = "ue_focused_metamagic_rod", name = "Focused Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 11000.0, slot = "rod",
        prerequisites = "Craft Rod, Focused Spell",
        description = "Lets the wielder cast up to three spells per day that are focused, as the Focused Spell feat (Advanced Player's Guide); lesser (3,000 gp) and greater (24,500 gp) tiers are also available.",
    )
    val intensifiedMetamagicRod = MagicItemDef(
        id = "ue_intensified_metamagic_rod", name = "Intensified Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 11000.0, slot = "rod",
        prerequisites = "Craft Rod, Intensified Spell",
        description = "Lets the wielder cast up to three spells per day that are intensified, as the Intensified Spell feat (Advanced Player's Guide); lesser (3,000 gp) and greater (24,500 gp) tiers are also available.",
    )
    val lingeringMetamagicRod = MagicItemDef(
        id = "ue_lingering_metamagic_rod", name = "Lingering Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 11000.0, slot = "rod",
        prerequisites = "Craft Rod, Lingering Spell",
        description = "Lets the wielder cast up to three spells per day that linger for 1 extra round, as the Lingering Spell feat (Advanced Player's Guide); lesser (3,000 gp) and greater (24,500 gp) tiers are also available.",
    )
    val mercifulMetamagicRod = MagicItemDef(
        id = "ue_merciful_metamagic_rod", name = "Merciful Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 5500.0, slot = "rod",
        prerequisites = "Craft Rod, Merciful Spell",
        description = "Lets the wielder cast up to three spells per day that deal nonlethal damage, as the Merciful Spell feat (Advanced Player's Guide); lesser (1,500 gp) and greater (12,250 gp) tiers are also available.",
    )
    val persistentMetamagicRod = MagicItemDef(
        id = "ue_persistent_metamagic_rod", name = "Persistent Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 32500.0, slot = "rod",
        prerequisites = "Craft Rod, Persistent Spell",
        description = "Lets the wielder cast up to three spells per day as though using the Persistent Spell feat (Advanced Player's Guide); lesser (9,000 gp) and greater (73,000 gp) tiers are also available.",
    )
    val piercingMetamagicRod = MagicItemDef(
        id = "ue_piercing_metamagic_rod", name = "Piercing Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 11000.0, slot = "rod",
        prerequisites = "Craft Rod, Piercing Spell",
        description = "Lets the wielder cast up to three spells per day that better overcome spell resistance, as the Piercing Spell feat (Ultimate Magic); lesser (3,000 gp) and greater (24,500 gp) tiers are also available.",
    )
    val reachMetamagicRod = MagicItemDef(
        id = "ue_reach_metamagic_rod", name = "Reach Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 11000.0, slot = "rod",
        prerequisites = "Craft Rod, Reach Spell",
        description = "Lets the wielder cast up to three spells per day with their range category increased by one step (e.g. close to medium), as the Reach Spell feat (Advanced Player's Guide); lesser (3,000 gp) and greater (24,500 gp) tiers are also available.",
    )
    val rimeMetamagicRod = MagicItemDef(
        id = "ue_rime_metamagic_rod", name = "Rime Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 11000.0, slot = "rod",
        prerequisites = "Craft Rod, Rime Spell",
        description = "Lets the wielder cast up to three cold-descriptor spells per day that entangle creatures damaged by them (for rounds equal to the spell's level), as the Rime Spell feat (Ultimate Magic); lesser (3,000 gp) and greater (24,500 gp) tiers are also available.",
    )
    val selectiveMetamagicRod = MagicItemDef(
        id = "ue_selective_metamagic_rod", name = "Selective Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 11000.0, slot = "rod",
        prerequisites = "Craft Rod, Selective Spell",
        description = "Lets the wielder cast up to three spells per day while excluding up to four chosen creatures in the area from the effect, as the Selective Spell feat (Advanced Player's Guide); lesser (3,000 gp) and greater (24,500 gp) tiers are also available.",
    )
    val sickeningMetamagicRod = MagicItemDef(
        id = "ue_sickening_metamagic_rod", name = "Sickening Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 32500.0, slot = "rod",
        prerequisites = "Craft Rod, Sickening Spell",
        description = "Lets the wielder cast up to three spells per day that sicken affected creatures, as the Sickening Spell feat (Advanced Player's Guide); lesser (9,000 gp) and greater (73,000 gp) tiers are also available.",
    )
    val thanatopicMetamagicRod = MagicItemDef(
        id = "ue_thanatopic_metamagic_rod", name = "Thanatopic Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 32500.0, slot = "rod",
        prerequisites = "Craft Rod, Thanatopic Spell",
        description = "Lets the wielder cast up to three spells per day as though using the Thanatopic Spell feat (Ultimate Magic); lesser (9,000 gp) and greater (73,000 gp) tiers are also available.",
    )
    val threnodicMetamagicRod = MagicItemDef(
        id = "ue_threnodic_metamagic_rod", name = "Threnodic Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 32500.0, slot = "rod",
        prerequisites = "Craft Rod, Threnodic Spell",
        description = "Lets the wielder cast up to three spells per day as though using the Threnodic Spell feat (Ultimate Magic); lesser (9,000 gp) and greater (73,000 gp) tiers are also available.",
    )
    val thunderingMetamagicRod = MagicItemDef(
        id = "ue_thundering_metamagic_rod", name = "Thundering Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 32500.0, slot = "rod",
        prerequisites = "Craft Rod, Thundering Spell",
        description = "Lets the wielder cast up to three spells per day that deafen affected creatures, as the Thundering Spell feat (Advanced Player's Guide); lesser (9,000 gp) and greater (73,000 gp) tiers are also available.",
    )
    val topplingMetamagicRod = MagicItemDef(
        id = "ue_toppling_metamagic_rod", name = "Toppling Metamagic Rod", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 11000.0, slot = "rod",
        prerequisites = "Craft Rod, Toppling Spell",
        description = "Lets the wielder cast up to three force-descriptor spells per day that can knock creatures prone, as the Toppling Spell feat (Ultimate Magic); lesser (3,000 gp) and greater (24,500 gp) tiers are also available.",
    )

    val all: List<MagicItemDef> = listOf(
        conduitRod, earthbindRod, fieryNimbusRod, groundingRod, liberatorsRod, rodOfBalance,
        rodOfBeguiling, rodOfDwarvenMight, rodOfEscape, rodOfIce, rodOfMindMastery, rodOfNettles,
        rodOfRuin, rodOfShadows, rodOfSteadfastResolve, rodOfTheAboleth, rodOfTheWayang,
        rodOfThunderousForce, saplingRod, scepterOfHeaven, suzerainScepter, trapStealersRod,
        bouncingMetamagicRod, burningMetamagicRod, concussiveMetamagicRod, dazingMetamagicRod,
        disruptiveMetamagicRod, echoingMetamagicRod, ectoplasmicMetamagicRod, elementalMetamagicRod,
        flaringMetamagicRod, focusedMetamagicRod, intensifiedMetamagicRod, lingeringMetamagicRod,
        mercifulMetamagicRod, persistentMetamagicRod, piercingMetamagicRod, reachMetamagicRod,
        rimeMetamagicRod, selectiveMetamagicRod, sickeningMetamagicRod, thanatopicMetamagicRod,
        threnodicMetamagicRod, thunderingMetamagicRod, topplingMetamagicRod,
    )
}

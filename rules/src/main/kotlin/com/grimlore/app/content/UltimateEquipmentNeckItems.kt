package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 5, "Wondrous Items" - Neck Slot section (pages
 * 254-261), the largest slot table by header count. Core Rulebook's own WONDROUS library already
 * includes 14 of this section's names (Amulet of Mighty Fists, Amulet of Natural Armor, Amulet of
 * the Planes, Amulet of Proof against Detection and Location, Brooch of Shielding, Hand of Glory,
 * Hand of the Mage, Medallion of Thoughts, Necklace of Adaptation, Necklace of Fireballs, Periapt
 * of Health, Periapt of Proof against Poison, Periapt of Wound Closure, Scarab of Protection) -
 * confirmed as exact-name matches and skipped, leaving 32 new neck items. "Amulet of Proof against
 * Detection" initially looked new because the extraction regex split "and Location" into the price
 * field, but it's the same 35,000 gp Core item under its full name once corrected - verified
 * against Core before excluding, not assumed.
 */
object UltimateEquipmentNeckItems {

    val aegisOfRecovery = MagicItemDef(
        id = "ue_aegis_of_recovery", name = "Aegis of Recovery", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint abjuration and conjuration", price = 1500.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, barkskin, cure moderate wounds",
        description = "Grants a +2 resistance bonus on saves made to recover from a continuing effect (ongoing poison, a disease's daily save, hold person, lingering attack damage), though not on the initial save against such an effect. If the wearer drops below 0 hit points, the aegis heals her for 2d8+3 damage and crumbles to dust.",
    )
    val ampouleOfFalseBlood = MagicItemDef(
        id = "ue_ampoule_of_false_blood", name = "Ampoule of False Blood", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong transmutation", price = 20000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, limited wish, polymorph, creator must be a sorcerer of the appropriate bloodline",
        description = "Attuned to a specific sorcerer bloodline; a sorcerer (or other bloodline-power creature) who wears it for at least a day loses her existing bloodline powers and gains the ampoule's bloodline's powers at her sorcerer level instead (her original bonus spells, bloodline arcana, and bonus feats are unaffected); removing the necklace locks out all bloodline powers, hers and the ampoule's, for 1 hour. As a full-round action provoking an attack of opportunity, the wearer can instead break it open and drink the blood, destroying the item, becoming sickened for 1d4 hours, and (if she's a sorcerer) permanently swapping her bonus spells, bloodline arcana, and bloodline powers to the ampoule's bloodline (previously chosen bonus feats are kept, but new ones must come from the new bloodline's list).",
    )
    val amuletOfBulletProtection = MagicItemDef(
        id = "ue_amulet_of_bullet_protection", name = "Amulet of Bullet Protection", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration", price = 1500.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, divine favor, creator's caster level must be at least three times the amulet's bonus",
        description = "Grants a +1 to +5 luck bonus to touch AC against firearm attacks. Price scales with the bonus, from 1,500 gp at +1 up to 37,500 gp at +5.",
        bonusEquivalent = 1,
    )
    val amuletOfElementalStrife = MagicItemDef(
        id = "ue_amulet_of_elemental_strife", name = "Amulet of Elemental Strife", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate abjuration", price = 4000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, resist energy, creator must be at least 8th level",
        description = "Glows (color-coded by subtype) within 60 feet of an elemental-subtype outsider; grants resistance 5 to the energy type matching the nearest elemental's subtype (air grants electricity, earth grants acid, fire grants fire, water grants cold; the wearer chooses if the nearest elemental has multiple subtypes), usable only against elemental attacks, and lets the wearer's attacks bypass such creatures' damage reduction.",
    )
    val amuletOfHiddenStrength = MagicItemDef(
        id = "ue_amulet_of_hidden_strength", name = "Amulet of Hidden Strength", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 9000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, creator must have a ki pool",
        description = "Once per day, as a swift action grants one melee or ranged attack at the wearer's highest attack bonus, or (for a wearer with a ki pool) as a full-round action instead restores 2 ki points.",
    )
    val amuletOfMagecraft = MagicItemDef(
        id = "ue_amulet_of_magecraft", name = "Amulet of Magecraft", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate universal", price = 20000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, permanency, creator must be a universalist",
        description = "Usable only as a universalist wizard's bonded object: each day when preparing spells, she picks one school; until she prepares again, she can spontaneously swap a prepared wizard spell of that school for any other wizard spell of that school she knows of equal or lower level.",
    )
    val amuletOfProofAgainstPetrification = MagicItemDef(
        id = "ue_amulet_of_proof_against_petrification", name = "Amulet of Proof against Petrification", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate abjuration", price = 8000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, stone to flesh",
        description = "Whenever the wearer fails a save that would turn her to stone, she's staggered for 1d6 rounds instead (1 minute if the effect allowed no save at all); this protection doesn't function while she's already staggered.",
    )
    val amuletOfSpellCunning = MagicItemDef(
        id = "ue_amulet_of_spell_cunning", name = "Amulet of Spell Cunning", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 10000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, mnemonic enhancer",
        description = "Usable only as a wizard's bonded object: lets her prepare 3 additional levels of spells per day.",
    )
    val amuletOfSpellMastery = MagicItemDef(
        id = "ue_amulet_of_spell_mastery", name = "Amulet of Spell Mastery", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "strong transmutation", price = 22000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, mnemonic enhancer",
        description = "Usable only as a wizard's bonded object: lets her prepare 6 additional levels of spells per day.",
    )
    val broochOfAmberSparks = MagicItemDef(
        id = "ue_brooch_of_amber_sparks", name = "Brooch of Amber Sparks", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration and evocation", price = 16800.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, resist energy, shocking grasp",
        description = "Absorbs up to 20 points of electricity damage per hit (max 50 per day) the wearer takes, holding the charge until released on command or harmlessly after 10 minutes; released on command, it unleashes the stored charge as shocking grasp, dealing 1d6 damage per 5 points held.",
    )
    val carcanetOfDetention = MagicItemDef(
        id = "ue_carcanet_of_detention", name = "Carcanet of Detention", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint conjuration", price = 7200.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, animate rope",
        description = "Once per day on command, animates to wrap around a Medium-or-smaller creature within 15 feet (DC 15 Reflex negates); a failed save entangles the target in place, who can attempt a new save as a full-round action, otherwise the effect lasts 10 minutes or until the wearer ends it as a swift action. The chain has hardness 10 and 15 hp.",
    )
    val collarOfTheTrueCompanion = MagicItemDef(
        id = "ue_collar_of_the_true_companion", name = "Collar of the True Companion", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 10000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, awaken, fox's cunning",
        description = "Worn by an animal-type creature with Intelligence under 3, grants a +2 enhancement bonus to Intelligence and lets it understand (not speak) one chosen language; worn continuously for a week, it awakens the animal to human-like sentience as awaken, after which the collar loses its magic. Worn for over a week by a non-animal, it instead feebleminds the wearer until removed.",
    )
    val crystalOfHealingHands = MagicItemDef(
        id = "ue_crystal_of_healing_hands", name = "Crystal of Healing Hands", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate conjuration", price = 12000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, cure light wounds, creator must be a paladin",
        description = "A creature with lay on hands can channel one use into the crystal to store it (glowing white while charged, holding only one use at a time); the wearer can release it as a standard action to receive that stored lay on hands effect exactly as if touched by whoever charged it, including any mercies they had.",
    )
    val dragonfoeAmulet = MagicItemDef(
        id = "ue_dragonfoe_amulet", name = "Dragonfoe Amulet", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 20000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, Spell Penetration, magic weapon, jump",
        description = "The wearer's attacks bypass a true dragon's damage reduction; spells she casts against a dragon roll twice to overcome its spell resistance, taking the better result; and she takes no damage (rather than half) on a successful Reflex save against a dragon's breath weapon, as evasion.",
    )
    val everwakeAmulet = MagicItemDef(
        id = "ue_everwake_amulet", name = "Everwake Amulet", category = MagicItemCategory.WONDROUS,
        casterLevel = 2, auraSchool = "faint conjuration", price = 8000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, lesser restoration",
        description = "The wearer no longer needs to sleep, but must still remain at ease the normal rest duration to regain spells and abilities (light activity like reading or keeping watch is fine); after seven total nights of use, it loses power for a day and the wearer is exhausted for that time. Removing it after use instead causes 4 hours of exhaustion per night of sleep skipped.",
    )
    val feychildNecklace = MagicItemDef(
        id = "ue_feychild_necklace", name = "Feychild Necklace", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate divination", price = 6000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, creator must be a gnome",
        description = "Grants a +4 competence bonus on Charisma-based checks with gnomes (+2 with other fey) and a -2 penalty with everyone else; grants fluency in Gnome. A non-gnome wearer also gains low-light vision and can cast dancing lights, ghost sound, prestidigitation, and speak with animals once each per day as spell-like abilities.",
    )
    val forgeFistAmulet = MagicItemDef(
        id = "ue_forge_fist_amulet", name = "Forge Fist Amulet", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "faint evocation", price = 13000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item; greater magic fang; and flame blade, flame strike, or fireball",
        description = "On command, transforms the wearer's hands into red-hot flaming adamantine (harmless to her): unarmed strikes and hand-based natural attacks gain the flaming weapon special ability and count as adamantine for bypassing damage reduction (not hardness), but her hands become too rigid to hold or manipulate most objects (club-like use only, unless fire-immune). Ends as a swift action.",
    )
    val frostFistAmulet = MagicItemDef(
        id = "ue_frost_fist_amulet", name = "Frost Fist Amulet", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 10000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item; greater magic fang; and cone of cold or ice storm",
        description = "On command, encases the wearer's hands in freezing iron (harmless to her): unarmed strikes and hand-based natural attacks gain the frost weapon special ability and count as cold iron for bypassing damage reduction, but her hands become too rigid to hold or manipulate most objects (club-like use only, unless cold-immune). Ends as a swift action.",
    )
    val golembaneScarab = MagicItemDef(
        id = "ue_golembane_scarab", name = "Golembane Scarab", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate divination", price = 2500.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, detect magic, creator must be at least 10th level",
        description = "As a standard action, detects any golem within 60 feet; lets the wearer's weapons, unarmed strikes, and natural attacks bypass golem damage reduction entirely.",
    )
    val gravewatchPendant = MagicItemDef(
        id = "ue_gravewatch_pendant", name = "Gravewatch Pendant", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint abjuration", price = 8000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, protection from evil",
        description = "Surrounds the wearer with a faint protective glow: undead take a -2 penalty on attack rolls against her (-4 if incorporeal), though undead also get a +4 circumstance bonus on Perception checks to spot her wearing it.",
    )
    val guardianGorget = MagicItemDef(
        id = "ue_guardian_gorget", name = "Guardian Gorget", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong abjuration and conjuration", price = 12000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, glyph of warding, limited wish or miracle, mage armor or magic vestment",
        description = "Grants a +2 armor bonus to AC (doesn't stack with other armor bonuses) and the light fortification property; the wearer can engrave a glyph of warding onto it and trigger it as an immediate action against a melee attacker (and anyone within 5 feet if it's a blast glyph, never harming the wearer herself), usable even if the triggering attack would otherwise incapacitate her.",
    )
    val handOfStone = MagicItemDef(
        id = "ue_hand_of_stone", name = "Hand of Stone", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate divination", price = 27000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, clairvoyance/clairaudience",
        description = "As a standard action, concentrating on the mummified hand grants tremorsense 30 feet (sensing only creatures or objects touching earth or stone) until the start of the wearer's next turn.",
    )
    val mindSentinelMedallion = MagicItemDef(
        id = "ue_mind_sentinel_medallion", name = "Mind Sentinel Medallion", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint abjuration", price = 3500.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, protection from evil",
        description = "Grants a continuous +2 resistance bonus on saves against mind-affecting effects; if the wearer fails a save against being dominated or confused, she immediately gets a second save, and if that one succeeds the medallion's magic is spent for good, becoming ordinary jewelry.",
    )
    val mummersRuff = MagicItemDef(
        id = "ue_mummers_ruff", name = "Mummer's Ruff", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint illusion", price = 3500.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, sculpt sound, ventriloquism",
        description = "Grants a +10 bonus on Disguise checks to imitate another's voice; once per day the wearer can throw her voice as ventriloquism for up to 5 minutes.",
    )
    val necklaceOfKiSerenity = MagicItemDef(
        id = "ue_necklace_of_ki_serenity", name = "Necklace of Ki Serenity", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate enchantment", price = 16000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, calm emotions, owl's wisdom",
        description = "Grants a +4 bonus to the wearer's effective level for determining her ki pool size and level-based ki abilities (such as bypassing damage reduction).",
    )
    val necklaceOfNettedStars = MagicItemDef(
        id = "ue_necklace_of_netted_stars", name = "Necklace of Netted Stars", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong illusion and transmutation", price = 42000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, dancing lights, dispel magic, wandering star motes, creator must be able to cast 7th-level spells",
        description = "Grants at-will dancing lights and once-daily wandering star motes (Advanced Player's Guide); its seven large jewels can each recall a previously cast 1st-level spell like a pearl of power. Once per day, the wearer can attempt to counterspell an incoming spell (as readying dispel magic, with a bonus equal to 12 + unused jewels) if the spell's level doesn't exceed her remaining unused jewels; a success negates it and lets her recall a previously cast spell of that level or lower as an immediate action - either way, this exhausts all the jewels for the day.",
    )
    val periaptOfProtectionFromCurses = MagicItemDef(
        id = "ue_periapt_of_protection_from_curses", name = "Periapt of Protection from Curses", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration", price = 12000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, remove curse",
        description = "Up to three times per day, the wearer can reroll a save against a curse (such as a witch's hex or bestow curse) as an immediate action, before the result is known, taking the second roll even if it's worse.",
    )
    val righteousFistAmulet = MagicItemDef(
        id = "ue_righteous_fist_amulet", name = "Righteous Fist Amulet", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint transmutation", price = 4000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, Improved Unarmed Strike, stone fist",
        description = "While using a divine smite-type ability (a cleric's smite, an inquisitor's smiting judgment, a paladin's smite evil), grants the wearer Improved Unarmed Strike for melee combat purposes.",
    )
    val stormlure = MagicItemDef(
        id = "ue_stormlure", name = "Stormlure", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 5400.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, lightning bolt, wind wall",
        description = "Once per day on command, surrounds the wearer with swirling wind for 1 minute, granting a 50% miss chance against ranged attacks (including rays and other to-hit ranged spells) without hindering her; once during that duration as a swift action, she can instead fill the air with crackling lightning, dealing 4d6 electricity damage to all adjacent creatures (DC 14 Reflex half).",
    )
    val swarmbaneClasp = MagicItemDef(
        id = "ue_swarmbane_clasp", name = "Swarmbane Clasp", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate abjuration", price = 3000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, repel vermin",
        description = "The wearer's weapons, unarmed strikes, and natural attacks deal full damage to swarms regardless of weapon-damage immunity (damage reduction still applies); if damaged by a swarm, she automatically succeeds at the save against its distraction ability.",
    )
    val symbolOfSanguineProtection = MagicItemDef(
        id = "ue_symbol_of_sanguine_protection", name = "Symbol of Sanguine Protection", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "faint transmutation", price = 17500.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, bless water",
        description = "After being worn 24 hours, lets the wearer once per day spend a standard action to bleed herself for 1d6 damage, collecting a vial that functions as a flask of holy water (potent for 1 week). Undead or evil outsiders that successfully blood-drain the wearer take 4d6 positive energy damage and are sickened for 1d4 rounds (DC 16 Will negates), and gain no benefit from the blood.",
    )
    val torcOfLionheartFury = MagicItemDef(
        id = "ue_torc_of_lionheart_fury", name = "Torc of Lionheart Fury", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint abjuration", price = 8000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, remove fear",
        description = "Grants a +2 morale bonus on saves against fear; a barbarian wearer of at least 12th level gains fearless rage as a bonus rage power (or, if she already has it, becomes immune to panicked while raging, and any panic-causing attack against her while raging instead grants her 1 extra round of rage, once per round).",
    )

    val all: List<MagicItemDef> = listOf(
        aegisOfRecovery, ampouleOfFalseBlood, amuletOfBulletProtection, amuletOfElementalStrife,
        amuletOfHiddenStrength, amuletOfMagecraft, amuletOfProofAgainstPetrification,
        amuletOfSpellCunning, amuletOfSpellMastery, broochOfAmberSparks, carcanetOfDetention,
        collarOfTheTrueCompanion, crystalOfHealingHands, dragonfoeAmulet, everwakeAmulet,
        feychildNecklace, forgeFistAmulet, frostFistAmulet, golembaneScarab, gravewatchPendant,
        guardianGorget, handOfStone, mindSentinelMedallion, mummersRuff, necklaceOfKiSerenity,
        necklaceOfNettedStars, periaptOfProtectionFromCurses, righteousFistAmulet, stormlure,
        swarmbaneClasp, symbolOfSanguineProtection, torcOfLionheartFury,
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 3 "Weapon Special Abilities" (pages 134-149) - the
 * weapon special abilities not already in Core (30 of the 92 named abilities on this section's
 * tables are exact Core reprints - Anarchic, Axiomatic, Bane, Brilliant Energy, Dancing,
 * Defending, Disruption, Distance, Flaming, Flaming Burst, Frost, Ghost Touch, Holy, Icy Burst,
 * Keen, Ki Focus, Merciful, Mighty Cleaving, Returning, Seeking, Shock, Shocking Burst, Speed,
 * Spell Storing, Thundering, Throwing, Unholy, Vicious, Vorpal, Wounding - skipped here).
 * Reference-only, matching the same policy as UltimateEquipmentArmorAbilities.kt: each entry is
 * a compact paraphrase, not a StatModifier translation, since most of Core's own magic item
 * library is reference-only too. Four names collide with an existing entry of the same name but
 * a different mechanical effect (Benevolent/Defiant/Glamered/Impervious each also exist as an
 * armor ability, in Core's case or this ingestion's own UltimateEquipmentArmorAbilities.kt) -
 * these get a "_weapon" id suffix, the same disambiguation Core already uses for e.g.
 * "ghost_touch" (weapon) vs. "ghost_touch_armor".
 */
object UltimateEquipmentWeaponAbilities {
    val adaptive = MagicItemDef(
        id = "ue_adaptive", name = "Adaptive", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 1, auraSchool = "faint transmutation", price = 1000.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, warp wood",
        description = "Composite bows only. The bow automatically matches its Strength rating to the wielder's Strength bonus; the wielder can still choose to fire it as if it had a lower rating.",
    )
    val advancing = MagicItemDef(
        id = "ue_advancing", name = "Advancing", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint transmutation", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor",
        description = "Melee weapons only. Once per round after damaging a creature in melee, the wielder may take a 5-ft. step as a swift action (doesn't use up her normal move), but takes a -2 penalty on all attack rolls until her next turn; can't combine with other move-as-part-of-attack effects.",
    )
    val allying = MagicItemDef(
        id = "ue_allying", name = "Allying", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint transmutation", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, magic weapon",
        description = "As a free action at the start of her turn, the wielder can transfer some or all of the weapon's enhancement bonus to one weapon used by an ally in line of sight, lasting until the wielder's next turn; doesn't stack with the ally's own weapon's enhancement bonus.",
    )
    val anchoring = MagicItemDef(
        id = "ue_anchoring", name = "Anchoring", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 10, auraSchool = "moderate transmutation", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, levitate",
        description = "Melee or thrown weapons only. As a swift action, fixes the weapon in place like an immovable rod, or anchors a creature the wielder just hit so it can't move without a DC 30 Strength check or destroying the weapon; no effect on amorphous creatures, and can't anchor incorporeal creatures unless the weapon also has ghost touch.",
    )
    val benevolentWeapon = MagicItemDef(
        id = "ue_benevolent_weapon", name = "Benevolent (Weapon)", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint enchantment", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, aid",
        description = "Melee weapons only. When the wielder uses aid another to grant an ally a bonus on attack rolls, that bonus increases by the weapon's enhancement bonus.",
    )
    val called = MagicItemDef(
        id = "ue_called", name = "Called", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 9, auraSchool = "moderate conjuration", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, teleport",
        description = "As a swift action that doesn't provoke attacks of opportunity, teleports to the wielder's hand from up to 100 ft. away, even from another creature's possession, provided it's been in a creature's possession for at least 24 hours; blocked by anti-teleportation effects.",
    )
    val conductive = MagicItemDef(
        id = "ue_conductive", name = "Conductive", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 8, auraSchool = "moderate necromancy", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor",
        description = "Lets the wielder channel a melee/ranged-touch-attack spell-like or supernatural ability (a domain power, bloodline power, mystery revelation, arcane school power, etc.) through a successful attack with the weapon instead of a separate touch attack.",
    )
    val conserving = MagicItemDef(
        id = "ue_conserving", name = "Conserving", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 7, auraSchool = "moderate conjuration", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, abundant ammunition (Ultimate Combat), dimension door",
        description = "Projectile weapons only, not firearms. Ammunition fired from this weapon that misses teleports back to the wielder's quiver, case, or pouch unharmed instead of being lost (unless it would be destroyed for other reasons); blocked by anti-teleportation effects.",
    )
    val corrosive = MagicItemDef(
        id = "ue_corrosive", name = "Corrosive", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 10, auraSchool = "moderate evocation", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, acid arrow",
        description = "On command, sheathed in acid dealing an extra 1d6 acid damage on a hit until commanded off; doesn't harm the wielder.",
    )
    val corrosiveBurst = MagicItemDef(
        id = "ue_corrosive_burst", name = "Corrosive Burst", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 12, auraSchool = "moderate evocation", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, acid arrow",
        description = "As corrosive, plus an extra 1d10 acid damage on a confirmed critical hit (2d10 at x3, 3d10 at x4); the critical bonus damage applies even if the base corrosive effect isn't toggled on.",
    )
    val countering = MagicItemDef(
        id = "ue_countering", name = "Countering", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint transmutation", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Combat Reflexes, Craft Magic Arms and Armor, cat's grace",
        description = "Melee weapons only. +2 CMD against disarm or sunder maneuvers targeting the weapon; if such an attempt fails, the wielder can immediately attempt the same maneuver back without provoking an attack of opportunity or risking a dropped weapon, even outside normal reach.",
    )
    val courageous = MagicItemDef(
        id = "ue_courageous", name = "Courageous", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 3, auraSchool = "faint enchantment", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, heroism, remove fear",
        description = "Melee weapons only. Grants a morale bonus on saves against fear equal to the weapon's enhancement bonus, and increases any other morale-vs-fear bonus the wielder has by half that (minimum 1).",
    )
    val cruel = MagicItemDef(
        id = "ue_cruel", name = "Cruel", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint necromancy", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, cause fear, death knell",
        description = "Striking a frightened, shaken, or panicked creature sickens it for 1 round; knocking a creature unconscious or killing it with this weapon grants the wielder 5 temporary hit points for 10 minutes.",
    )
    val cunning = MagicItemDef(
        id = "ue_cunning", name = "Cunning", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 6, auraSchool = "moderate divination", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, true strike",
        description = "On a critical threat, grants +4 (or +6 with 15+ ranks) on the confirmation roll if the wielder has 5+ ranks in a Knowledge skill that identifies the target's creature type.",
    )
    val deadly = MagicItemDef(
        id = "ue_deadly", name = "Deadly", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint necromancy", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor",
        description = "Only for melee weapons that normally deal nonlethal damage (whips, saps, etc.); makes all damage the weapon deals lethal instead.",
    )
    val defiantWeapon = MagicItemDef(
        id = "ue_defiant_weapon", name = "Defiant (Weapon)", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 10, auraSchool = "strong abjuration", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, Heroic Defiance, break enchantment, stabilize",
        description = "Melee weapons only. Stays in the wielder's hand even if panicked, stunned, or unconscious; adds the enhancement bonus to checks to stabilize and to saves ending ongoing conditions (disease, poison, hold person); grants extra daily uses of Heroic Defiance/Recovery or Improved Great Fortitude/Iron Will/Lightning Reflexes if the wielder has them, equal to the enhancement bonus.",
    )
    val designatingLesser = MagicItemDef(
        id = "ue_designating_lesser", name = "Designating, Lesser", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 7, auraSchool = "moderate enchantment", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, instant enemy (Advanced Player's Guide)",
        description = "Ranged weapons/ammunition only. On a hit, marks the target: allies get a +2 morale bonus on melee attack and damage rolls against it for 1 round; repeat hits don't stack the bonus or duration.",
    )
    val designatingGreater = MagicItemDef(
        id = "ue_designating_greater", name = "Designating, Greater", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 12, auraSchool = "moderate enchantment", bonusEquivalent = 4, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, instant enemy (Advanced Player's Guide)",
        description = "As designating, lesser, but allies get +4 melee attack and +6 melee damage morale bonuses against the marked target.",
    )
    val dispelling = MagicItemDef(
        id = "ue_dispelling", name = "Dispelling", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 10, auraSchool = "strong abjuration", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, dispel magic, creator must be a caster of at least 10th level",
        description = "Functions as spell storing but can only store dispel magic; the caster level check to dispel gains a bonus equal to the weapon's enhancement bonus (also applies to a magus's dispelling strike or a barbarian's spell sunder/sunder enchantment).",
    )
    val dispellingBurst = MagicItemDef(
        id = "ue_dispelling_burst", name = "Dispelling Burst", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 12, auraSchool = "strong abjuration", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, greater dispel magic, creator must be a caster of at least 12th level",
        description = "As dispelling, but can also store greater dispel magic and discharges as a free action on a confirmed critical hit, with the dispel check bonus equal to the enhancement bonus or the critical multiplier (whichever is higher); if empty on a crit, a caster with either spell prepared can cast-and-discharge it in one swift action.",
    )
    val dryLoad = MagicItemDef(
        id = "ue_dry_load", name = "Dry Load", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 3, auraSchool = "faint abjuration", price = 1500.0, slot = "ammunition (50 cartridges)",
        prerequisites = "Craft Magic Arms and Armor, air bubble (Ultimate Combat)",
        description = "Alchemical or metal firearm cartridges only. Lets a firearm be loaded and fired underwater or in an airless environment via a 3-minute air bubble; the firearm still takes the normal underwater attack penalty and misfires normally.",
    )
    val dueling = MagicItemDef(
        id = "ue_dueling", name = "Dueling", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint transmutation", price = 14000.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, cat's grace",
        description = "Melee weapons usable with Weapon Finesse only. Grants +4 enhancement bonus on initiative checks (if drawn), +2 on disarm and feint checks, +2 CMD against disarm, and +2 to the DC to feint against the wielder.",
    )
    val endlessAmmunition = MagicItemDef(
        id = "ue_endless_ammunition", name = "Endless Ammunition", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 9, auraSchool = "moderate conjuration", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, minor creation",
        description = "Bows and crossbows only, not firearms. Spontaneously creates a nonmagical arrow or bolt each time the weapon is nocked; the created ammunition vanishes if removed unfired and is always destroyed when fired.",
    )
    val furious = MagicItemDef(
        id = "ue_furious", name = "Furious", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 8, auraSchool = "moderate enchantment", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, rage",
        description = "Melee weapons only. While the wielder is raging (or under a rage spell), the weapon's enhancement bonus is +2 better; if the wielder has a rage power granting a skill bonus while raging, that bonus (plus the +2) applies whenever the weapon is held, even outside rage.",
    )
    val furyborn = MagicItemDef(
        id = "ue_furyborn", name = "Furyborn", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 7, auraSchool = "moderate enchantment", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, rage",
        description = "Melee weapons only. Each hit against the same foe increases the weapon's enhancement bonus against that foe by +1 (max +5 total); resets if the foe dies, the wielder attacks someone else, or an hour passes.",
    )
    val glameredWeapon = MagicItemDef(
        id = "ue_glamered_weapon", name = "Glamered (Weapon)", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 10, auraSchool = "moderate illusion", price = 4000.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, disguise self, magic aura",
        description = "On command, disguises itself as another object of similar size (keeping its true weight); only true seeing or similar magic reveals it; the disguise is suppressed for 1 minute after the weapon is used to attack.",
    )
    val glorious = MagicItemDef(
        id = "ue_glorious", name = "Glorious", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "moderate evocation", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, blindness/deafness, daylight, flare",
        description = "Melee weapons only. Glows as daylight when drawn (can't be suppressed by the wielder); melee targets are dazzled until the wielder's next turn, and a confirmed critical hit blinds the target (DC 14 Will negates; longer for higher critical multipliers).",
    )
    val grayflame = MagicItemDef(
        id = "ue_grayflame", name = "Grayflame", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 6, auraSchool = "moderate transmutation", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, Channel Smite, align weapon",
        description = "Melee weapons only. Swift action to channel positive or negative energy through the weapon: it ignites with gray flame (torchlight), gains +1 enhancement bonus and +1d6 damage for a duration based on the energy rolled; positive-charged counts as good and silver (good creatures immune to the bonus damage), negative-charged counts as evil and cold iron (evil creatures immune).",
    )
    val grounding = MagicItemDef(
        id = "ue_grounding", name = "Grounding", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint transmutation", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, shocking grasp",
        description = "Melee weapons only. Deals +1d6 damage against air-subtype creatures; grants the wielder +2 competence on saves against air/electricity effects, and the weapon is immune to electricity damage.",
    )
    val guardian = MagicItemDef(
        id = "ue_guardian", name = "Guardian", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 8, auraSchool = "moderate abjuration", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, resistance",
        description = "Melee weapons only. As a free action, transfers some or all of the weapon's own enhancement bonus to saving throws (stacking with other bonuses) until the wielder's next turn; combined with defending, a point of bonus can go to AC or saves but not both.",
    )
    val heartseeker = MagicItemDef(
        id = "ue_heartseeker", name = "Heartseeker", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 7, auraSchool = "moderate necromancy", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, death knell",
        description = "Melee weapons only. Ignores the miss chance from concealment against most living targets (the attack must still target the right square); no effect against aberrations, oozes, plants, elemental outsiders, or heartless creatures.",
    )
    val huntsman = MagicItemDef(
        id = "ue_huntsman", name = "Huntsman", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 7, auraSchool = "moderate divination", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, detect animals or plants",
        description = "While held, grants the wielder's enhancement bonus on Survival checks to track a creature the weapon damaged in the past day, and deals +1d6 damage to creatures the wielder has tracked with Survival in the past day.",
    )
    val igniting = MagicItemDef(
        id = "ue_igniting", name = "Igniting", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 12, auraSchool = "strong evocation", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, flame blade, flame strike, or fireball",
        description = "Functions as flaming, but a confirmed critical hit also sets the target on fire (no save to avoid catching fire, normal save each round to extinguish); requires the flaming effect to be active.",
    )
    val impact = MagicItemDef(
        id = "ue_impact", name = "Impact", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 9, auraSchool = "moderate transmutation", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, bull's strength, lead blades (Advanced Player's Guide), righteous might or giant form I",
        description = "Melee weapons that aren't light only. Deals damage as if one size category larger, and grants a bonus equal to the enhancement bonus on all bull rush maneuvers made while wielding it (weapon-based or not).",
    )
    val imperviousWeapon = MagicItemDef(
        id = "ue_impervious_weapon", name = "Impervious (Weapon)", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 3000.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, fabricate, make whole",
        description = "Warded against rust, rot, and warping; gains double the normal bonus to hardness and hit points per point of enhancement bonus, and its break DC and the wielder's CMD against sunder each gain a bonus equal to twice the enhancement bonus.",
    )
    val invigorating = MagicItemDef(
        id = "ue_invigorating", name = "Invigorating", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint enchantment", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, good hope",
        description = "Melee weapons only. After dropping a living foe to death or negative hit points, removes the wielder's fatigue (or downgrades exhaustion to fatigue); if neither, grants +2 morale on attacks and +10 ft. enhancement to all movement until the end of the wielder's next turn.",
    )
    val jurist = MagicItemDef(
        id = "ue_jurist", name = "Jurist", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 4, auraSchool = "faint transmutation", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, owl's wisdom",
        description = "While an inquisitor wielder's judgment is active, grants an escalating enhancement bonus (+1 on the first round, up to +3 by the third) to Perception checks and CMD.",
    )
    val kiIntensifying = MagicItemDef(
        id = "ue_ki_intensifying", name = "Ki Intensifying", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 12, auraSchool = "strong transmutation", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, creator must be a monk",
        description = "Melee weapons only (upgrade from ki focus). Lets the wielder channel ki attacks (ki strike, quivering palm, Stunning Fist) through the weapon, with the save DC increased by half the enhancement bonus (min 1); after a hit, the wielder can spend 1 ki as a swift action for a free bull rush/disarm/reposition/trip without provoking an attack of opportunity.",
    )
    val lifesurge = MagicItemDef(
        id = "ue_lifesurge", name = "Lifesurge", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 8, auraSchool = "moderate conjuration", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor",
        description = "Melee weapons only. Grants the wielder a save bonus equal to the enhancement bonus against necromantic effects (including undead ability/energy drain) and adds that bonus to any temporary hit points gained; doubles the weapon's critical threat range against undead (doesn't stack with keen), and a confirmed critical hit against undead deals or heals 1d8+ positive energy (scaled by critical multiplier).",
    )
    val limning = MagicItemDef(
        id = "ue_limning", name = "Limning", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint evocation", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, faerie fire",
        description = "On a hit against a creature under magical concealment (blur, displacement, invisibility, etc.), outlines it in faerie fire for 1 round; no effect against mundane hiding or purely environmental concealment.",
    )
    val lucky = MagicItemDef(
        id = "ue_lucky", name = "Lucky", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 8, auraSchool = "moderate transmutation", bonusEquivalent = 1, slot = "firearm",
        prerequisites = "Craft Magic Arms and Armor, heroism, creator must be a grit user",
        description = "One/two-handed firearms only. Holds its own reservoir of 1 grit point (refreshed daily, independent of the wielder's own grit) usable only to reroll an attack that resulted in a misfire, taking the second result.",
    )
    val luckyGreater = MagicItemDef(
        id = "ue_lucky_greater", name = "Lucky, Greater", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 12, auraSchool = "strong enchantment", bonusEquivalent = 3, slot = "firearm",
        prerequisites = "Craft Magic Arms and Armor, greater heroism, creator must be a grit user",
        description = "As lucky, but the reservoir holds 3 grit points; can't be combined with the lucky ability on the same firearm.",
    )
    val menacing = MagicItemDef(
        id = "ue_menacing", name = "Menacing", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 10, auraSchool = "moderate illusion", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, phantasmal killer",
        description = "Melee weapons only. When the wielder is adjacent to a creature being flanked by an ally, the flanking attack bonus for all allies flanking that creature increases by +2, even if the wielder isn't one of the flankers.",
    )
    val mimetic = MagicItemDef(
        id = "ue_mimetic", name = "Mimetic", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint abjuration", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, resist energy",
        description = "Melee weapons only. Damaging a creature grants the wielder resistance 10 to one energy type that creature resists or is immune to, for 1 round (stacks with itself up to 30, not with other resistance sources).",
    )
    val negating = MagicItemDef(
        id = "ue_negating", name = "Negating", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "moderate abjuration", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, dispel chaos, evil, good, or law",
        description = "Melee weapons only. Damaging a creature with DR/chaotic, evil, good, lawful, or magic reduces that DR component by 5 for 1 round; doesn't stack across hits or weapons.",
    )
    val neutralizing = MagicItemDef(
        id = "ue_neutralizing", name = "Neutralizing", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint transmutation", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, purify food and drink",
        description = "Melee weapons only. Neutralizes up to 1 gallon of nonmagical corrosive liquid on touch; deals +1d6 damage against earth-subtype creatures; grants the wielder +2 competence on saves against acid/earth effects, and the weapon is immune to acid damage.",
    )
    val nimbleShot = MagicItemDef(
        id = "ue_nimble_shot", name = "Nimble Shot", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 11, auraSchool = "moderate abjuration", bonusEquivalent = 4, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, bow spirit (Advanced Player's Guide)",
        description = "Ranged weapons only. Firing this weapon doesn't provoke an attack of opportunity.",
    )
    val nullifying = MagicItemDef(
        id = "ue_nullifying", name = "Nullifying", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 12, auraSchool = "strong abjuration", bonusEquivalent = 3, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, antimagic field",
        description = "Melee weapons only. Damaging a creature with spell resistance reduces its SR by 1 for 1 minute (by the critical multiplier on a confirmed critical hit); multiple hits stack.",
    )
    val ominous = MagicItemDef(
        id = "ue_ominous", name = "Ominous", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint evocation", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, doom or scare",
        description = "Melee weapons only. Adds the enhancement bonus on the wielder's Intimidate checks; a confirmed critical hit shakes the target for 1 minute (DC 13 Will negates, longer for higher critical multipliers), with immunity to being re-shaken by the same weapon for 24 hours.",
    )
    val phaseLocking = MagicItemDef(
        id = "ue_phase_locking", name = "Phase Locking", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 7, auraSchool = "moderate abjuration", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, dimensional anchor",
        description = "A creature damaged by this weapon is affected as though by dimensional anchor for 1 round.",
    )
    val planar = MagicItemDef(
        id = "ue_planar", name = "Planar", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 9, auraSchool = "moderate conjuration", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, plane shift",
        description = "Ignores 5 points of damage reduction when attacking outsiders.",
    )
    val quenching = MagicItemDef(
        id = "ue_quenching", name = "Quenching", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint transmutation", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, chill metal",
        description = "Melee weapons only. Extinguishes a Medium or smaller nonmagical fire on touch; deals +1d6 damage against fire-subtype creatures; grants the wielder +2 competence on saves against fire effects, and the weapon is immune to fire damage.",
    )
    val reliable = MagicItemDef(
        id = "ue_reliable", name = "Reliable", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 8, auraSchool = "moderate transmutation", bonusEquivalent = 1, slot = "firearm",
        prerequisites = "Craft Magic Arms and Armor, mending",
        description = "Firearms only. Reduces the firearm's misfire value by 1 (minimum 0), applied after other misfire-value modifiers.",
    )
    val reliableGreater = MagicItemDef(
        id = "ue_reliable_greater", name = "Reliable, Greater", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 12, auraSchool = "strong enchantment", bonusEquivalent = 3, slot = "firearm",
        prerequisites = "Craft Magic Arms and Armor, make whole",
        description = "As reliable, but reduces the misfire value by 4 (minimum 0); can't be combined with the reliable ability on the same firearm.",
    )
    val repositioning = MagicItemDef(
        id = "ue_repositioning", name = "Repositioning", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 10, auraSchool = "moderate enchantment", bonusEquivalent = 3, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, telekinesis",
        description = "Melee weapons only. +2 enhancement bonus on combat maneuver checks to reposition a foe; a confirmed critical hit allows a free-action reposition attempt (still provokes attacks of opportunity normally); can't combine with the anchoring ability.",
    )
    val seaborne = MagicItemDef(
        id = "ue_seaborne", name = "Seaborne", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 7, auraSchool = "moderate transmutation", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, freedom of movement, touch of the sea (Advanced Player's Guide)",
        description = "Melee weapons only. Grants the wielder a Swim check bonus equal to twice the enhancement bonus, and removes the normal underwater attack/damage penalties while wielded (as freedom of movement).",
    )
    val secondChance = MagicItemDef(
        id = "ue_second_chance", name = "Second Chance", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 11, auraSchool = "moderate abjuration", bonusEquivalent = 4, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, ricochet shot (Ultimate Combat)",
        description = "Bows only. Once per round, a missed shot can swerve for a free-action second attack roll at the same attack bonus.",
    )
    val spellstealing = MagicItemDef(
        id = "ue_spellstealing", name = "Spellstealing", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 13, auraSchool = "strong divination", bonusEquivalent = 3, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, greater arcane sight, limited wish",
        description = "Melee weapons only. On a critical threat, the wielder can forgo confirming to instead learn the target's active magical effects and attempt a caster level check (weapon's CL + enhancement bonus vs. DC 11 + the effect's caster level) to steal one, gaining it for 1 minute; a critical multiplier above x2 allows stealing additional effects.",
    )
    val stalking = MagicItemDef(
        id = "ue_stalking", name = "Stalking", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 10, auraSchool = "moderate divination", bonusEquivalent = 2, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, hunter's eye, true strike",
        description = "As a standard action, commands the weapon to study a creature within 60 ft.; the first hit against that creature deals +1d6 precision damage per consecutive round spent studying it (up to the enhancement bonus in dice), lost if the wielder attacks someone else, studies a new target, or moves more than 60 ft. away.",
    )
    val thawing = MagicItemDef(
        id = "ue_thawing", name = "Thawing", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint transmutation", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, heat metal",
        description = "Melee weapons only. Melts a Medium or smaller nonmagical frozen object on touch; deals +1d6 damage against cold-subtype creatures; grants the wielder +2 competence on saves against cold/ice effects, and the weapon is immune to cold damage.",
    )
    val transformative = MagicItemDef(
        id = "ue_transformative", name = "Transformative", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 10000.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor",
        description = "Melee weapons only. On command, reshapes into any other melee weapon of the same general shape and handedness regardless of simple/martial/exotic category (even a size-equivalent weapon for a different-sized wielder), keeping its enhancement bonus and special abilities except those incompatible with the new shape.",
    )
    val valiant = MagicItemDef(
        id = "ue_valiant", name = "Valiant", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint divination", bonusEquivalent = 1, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, true strike",
        description = "Melee weapons only. When a cavalier wielder challenges a foe, deals +1d6 damage against that foe and grants +2 on disarm/sunder combat maneuvers plus +4 CMD against disarm/sunder from that foe.",
    )

    val all: List<MagicItemDef> = listOf(
        adaptive, advancing, allying, anchoring, benevolentWeapon, called, conductive, conserving,
        corrosive, corrosiveBurst, countering, courageous, cruel, cunning, deadly, defiantWeapon,
        designatingLesser, designatingGreater, dispelling, dispellingBurst, dryLoad, dueling,
        endlessAmmunition, furious, furyborn, glameredWeapon, glorious, grayflame, grounding,
        guardian, heartseeker, huntsman, igniting, impact, imperviousWeapon, invigorating, jurist,
        kiIntensifying, lifesurge, limning, lucky, luckyGreater, menacing, mimetic, negating,
        neutralizing, nimbleShot, nullifying, ominous, phaseLocking, planar, quenching, reliable,
        reliableGreater, repositioning, seaborne, secondChance, spellstealing, stalking, thawing,
        transformative, valiant,
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType
import com.grimlore.app.model.Prerequisite

/**
 * Racial feats for the non-core [ARGRaces], scraped from d20pfsrd. Coverage is uneven by design:
 * the Featured/Uncommon tier races already got feats in the original [RacialFeats] scrape, and
 * most of the Standard/Advanced/Monstrous/Very Powerful "point-buy" ARG races were never given
 * dedicated feat support in any Paizo-adjacent sourcebook - only Gnoll, Lizardfolk, Skinwalker,
 * Android, Centaur, Ogre, and Wyvaran have any to add here. Race restrictions live in prose in
 * `benefit` (matching [RacialFeats]'s pattern) since [Prerequisite] has no race-check variant.
 */
object ARGRacialFeats {
    // ---- Skinwalker ----

    val animalHideSkinwalker = FeatDef(
        id = "racial_animal_hide_skinwalker", name = "Animal Hide",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.CON, 13)),
        benefit = "Prerequisite: Con 13, skinwalker. Your natural armor bonus increases by +1. While you are in bestial form, this bonus increases to +2; however, your penalty to Disguise checks increases to -4. Your bestial natural armor resembles the natural coloration, fur, hide, scales, etc. as appropriate for your skinwalker breed; your hide's appearance is static and unique to you.",
    )
    val animalShapeSkinwalker = FeatDef(
        id = "racial_animal_shape_skinwalker", name = "Animal Shape",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.CHA, 13)),
        benefit = "Prerequisite: Cha 13, any skinwalker heritage other than bloodmarked. When you use your change shape ability, you can instead take the form of an animal appropriate to your skinwalker heritage, using a 1st-level druid animal companion's size, movement, natural attacks, and special qualities. Changing shape is a standard action; this ability otherwise functions as beast shape II, and your ability scores change accordingly. You gain a +10 racial bonus on Disguise checks to appear as your specific animal form.",
    )
    val bestialPounceSkinwalker = FeatDef(
        id = "racial_bestial_pounce_skinwalker", name = "Bestial Pounce",
        types = setOf(FeatType.RACIAL, FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.MinBaseAttackBonus(10),
        ),
        benefit = "Prerequisite: Str 13, Dex 15, base attack bonus +10, skinwalker or lycanthrope. When you make a charge in bestial or hybrid form, you can make a full attack with your natural attack(s) only.",
    )
    val improvedAnimalShapeSkinwalker = FeatDef(
        id = "racial_improved_animal_shape_skinwalker", name = "Improved Animal Shape",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasFeat("racial_animal_shape_skinwalker"),
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Cha 13, Animal Shape, base attack bonus +4, any skinwalker heritage other than bloodmarked. When using Animal Shape, you can take dire animal form (Large size), granting a +4 size bonus to Strength, a -2 penalty to Dexterity, and a +4 natural armor bonus, with natural attack damage dice matching Large creature standards, plus the special qualities of a druid's animal companion matching your animal form.",
    )
    val wildHealingSkinwalker = FeatDef(
        id = "racial_wild_healing_skinwalker", name = "Wild Healing",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Con 13, Cha 13, base Fortitude save +2, skinwalker. While in bestial form, as a standard action, you can heal hit points equal to half your character level plus your Charisma bonus and Constitution bonus. Usable once per day; causes 1 minute of fatigue.",
    )

    // ---- Lizardfolk ----

    val ferociousBiteLizardfolk = FeatDef(
        id = "racial_ferocious_bite_lizardfolk", name = "Ferocious Bite",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(Prerequisite.MinCharacterLevel(5)),
        benefit = "Prerequisite: Character level 5th, lizardfolk. You gain a bite natural attack that inflicts 1d4 points of damage on a hit. This is a primary attack, or a secondary attack if you wield a manufactured weapon. Your bite attack damage is multiplied by 3 on a critical hit.",
    )
    val greatSwimmerLizardfolk = FeatDef(
        id = "racial_great_swimmer_lizardfolk", name = "Great Swimmer",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(Prerequisite.MinCharacterLevel(5)),
        benefit = "Prerequisite: Character level 5th, lizardfolk. Your swim speed equals your base speed.",
    )
    val hardenedScalesLizardfolk = FeatDef(
        id = "racial_hardened_scales_lizardfolk", name = "Hardened Scales",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(Prerequisite.MinCharacterLevel(1)),
        benefit = "Prerequisite: Character level 1st, lizardfolk. You gain a +2 natural armor bonus to your Armor Class.",
    )
    val monstrousStrengthLizardfolk = FeatDef(
        id = "racial_monstrous_strength_lizardfolk", name = "Monstrous Strength",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(Prerequisite.MinCharacterLevel(7)),
        benefit = "Prerequisite: Character level 7th, lizardfolk. You gain a +2 racial bonus to your Strength score.",
    )
    val rendingClawsLizardfolk = FeatDef(
        id = "racial_rending_claws_lizardfolk", name = "Rending Claws",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(Prerequisite.MinBaseAttackBonus(6)),
        benefit = "Prerequisite: Base attack bonus +6, lizardfolk. If you hit with two claw attacks in 1 round, the attack deals additional damage equal to 1d4 + 1-1/2 times your Str modifier.",
    )

    // ---- Gillman ----

    val unusualOriginGillman = FeatDef(
        id = "racial_unusual_origin_gillman", name = "Unusual Origin",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Gillman. Your divination spells and spell-like abilities manifest at 1 caster level higher. In addition, once per day while fully immersed in water, you can cast augury as a spell-like ability.",
    )

    // ---- Gnoll ----

    val boneCrushingJawsGnoll = FeatDef(
        id = "racial_bone_crushing_jaws_gnoll", name = "Bone-Crushing Jaws",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.STR, 11)),
        benefit = "Prerequisite: Str 11, gnoll. You gain a bite attack dealing 1d4 damage plus your Strength modifier. If you already have a bite racial trait, its damage improves to 1d6.",
    )
    val carrionEatersResilienceGnoll = FeatDef(
        id = "racial_carrion_eaters_resilience_gnoll", name = "Carrion Eater's Resilience",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.CON, 13)),
        benefit = "Prerequisite: Con 13, Ironguts, gnoll. You gain a +2 racial bonus on saves against ingested poisons and +2 on disease saves (+4 for ingested diseases). Once per week you may reroll a failed disease save.",
    )
    val desertRunnerGnoll = FeatDef(
        id = "racial_desert_runner_gnoll", name = "Desert Runner",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.CON, 13)),
        benefit = "Prerequisite: Con 13, gnoll. You gain a +5-foot racial bonus to your base speed in desert or plains terrain, and gain the benefits of the Run feat in those terrains. This feat can be taken twice, for a cumulative bonus.",
    )
    val disturbingFoeGnoll = FeatDef(
        id = "racial_disturbing_foe_gnoll", name = "Disturbing Foe",
        types = setOf(FeatType.RACIAL, FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_unsettling_foe_gnoll"),
            Prerequisite.HasClassLevel("fighter", 8),
        ),
        benefit = "Prerequisite: Unsettling Foe, fighter 8, gnoll. As a full-round action, you can make an Intimidate check that applies Unsettling Foe's +4 bonus and forces all spellcasters within a 60-foot radius who can see or hear you to succeed at a concentration check to cast a spell.",
    )
    val hyenaWhispererGnoll = FeatDef(
        id = "racial_hyena_whisperer_gnoll", name = "Hyena Whisperer",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Gnoll, hyena friend racial trait or animal companion class feature. You gain a +4 racial bonus on Handle Animal checks for hyenas, and can communicate with them via speak with animals at will.",
    )
    val hyaenodonRiderGnoll = FeatDef(
        id = "racial_hyaenodon_rider_gnoll", name = "Hyaenodon Rider",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(Prerequisite.HasSkillRanks("ride", 1)),
        benefit = "Prerequisite: Ride 1 rank, gnoll. You gain a +2 racial bonus on Ride checks, and gain the benefits of the Mounted Combat feat while mounted on a dire hyena (or the benefit of any feat requiring Mounted Combat as a prerequisite, if you already have it).",
    )
    val packTacticianGnoll = FeatDef(
        id = "racial_pack_tactician_gnoll", name = "Pack Tactician",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Any teamwork feat, gnoll. As a standard action, you grant one teamwork feat you possess to an ally within 30 feet for a number of rounds equal to 3 plus your Intelligence bonus.",
    )
    val spotterGnoll = FeatDef(
        id = "racial_spotter_gnoll", name = "Spotter",
        types = setOf(FeatType.RACIAL, FeatType.COMBAT),
        benefit = "Prerequisite: Gnoll. When adjacent to an ally who also has this feat, you gain a +2 circumstance bonus to ranged attacks and the benefits of related feats your ally possesses.",
    )
    val throwdownTripGnoll = FeatDef(
        id = "racial_throwdown_trip_gnoll", name = "Throwdown Trip",
        types = setOf(FeatType.RACIAL, FeatType.COMBAT),
        benefit = "Prerequisite: Tripping Bite or (Int 13, Combat Expertise, Improved Trip), gnoll. Opponents you successfully trip must succeed at a Fortitude save or become staggered until the end of their next turn.",
    )
    val trippingBiteGnoll = FeatDef(
        id = "racial_tripping_bite_gnoll", name = "Tripping Bite",
        types = setOf(FeatType.RACIAL, FeatType.COMBAT),
        benefit = "Prerequisite: Bite attack, gnoll. When you hit with your bite attack, you can attempt a free trip combat maneuver without provoking an attack of opportunity, gaining a +2 bonus to your CMB for the attempt.",
    )
    val unsettlingFoeGnoll = FeatDef(
        id = "racial_unsettling_foe_gnoll", name = "Unsettling Foe",
        types = setOf(FeatType.RACIAL, FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinBaseAttackBonus(1)),
        benefit = "Prerequisite: +1 base attack bonus, gnoll. You gain a +4 bonus on Intimidate checks to demoralize opponents, and can demoralize any opponent who can see or hear you.",
    )

    // ---- Android ----

    val rapidRepairAndroid = FeatDef(
        id = "racial_rapid_repair_android", name = "Rapid Repair",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.WIS, 13)),
        benefit = "Prerequisite: Wis 13, nanite surge racial trait, android. You can use your nanite surge racial trait to heal a number of hit points equal to your character level, instead of its usual effects.",
    )
    val rapidRecoveryAndroid = FeatDef(
        id = "racial_rapid_recovery_android", name = "Rapid Recovery",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
            Prerequisite.HasFeat("racial_rapid_repair_android"),
        ),
        benefit = "Prerequisite: Con 13, Rapid Repair, nanite surge racial trait, android. When you heal damage using Rapid Repair, you remove the following conditions: blinded, confused, dazzled, deafened, shaken, sickened, and staggered. You cannot cure blindness or deafness caused by loss of sensory organs.",
    )
    val empathyAndroid = FeatDef(
        id = "racial_empathy_android", name = "Empathy",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.CHA, 13)),
        benefit = "Prerequisite: Cha 13, android. You lose the emotionless racial trait: you can gain morale bonuses and can be affected by emotion-based and fear effects, but you lose the +4 racial bonus on saving throws against mind-affecting effects.",
    )
    val naniteDisruptionAndroid = FeatDef(
        id = "racial_nanite_disruption_android", name = "Nanite Disruption",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Nanite surge racial trait, android. As long as you are adjacent to an android, a robot, or a creature primarily made of electronic components (GM's discretion), you can use your nanite surge ability as an immediate action to short-circuit that creature's hardware.",
    )
    val extraSurgeAndroid = FeatDef(
        id = "racial_extra_surge_android", name = "Extra Surge",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Nanite surge racial trait, android. You can use your nanite surge ability one additional time per day. You can take this feat multiple times; its effects stack.",
    )

    // ---- Ogre ----

    val nightstalkerOgre = FeatDef(
        id = "racial_nightstalker_ogre", name = "Nightstalker",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(Prerequisite.HasFeat("stealthy")),
        benefit = "Prerequisite: Stealthy, darkvision, Large or larger, ogre. While in areas of shadowy illumination or natural darkness, you ignore all size penalties to Stealth checks and instead gain a +2 bonus to Stealth checks.",
    )
    val quickAtHandOgre = FeatDef(
        id = "racial_quick_at_hand_ogre", name = "Quick At Hand",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Ogre. You may use any item as an improvised melee or ranged weapon without penalty.",
    )

    // ---- Centaur ----

    val naturalJousterCentaur = FeatDef(
        id = "racial_natural_jouster_centaur", name = "Natural Jouster",
        types = setOf(FeatType.RACIAL, FeatType.COMBAT),
        benefit = "Prerequisite: Centaur (or any tauric creature at the GM's discretion). You gain proficiency with the lance. You can wield a lance one-handed as if you were mounted, and you deal double damage with a lance when charging.",
    )

    // ---- Wyvaran ----

    val deadlyDiverWyvaran = FeatDef(
        id = "racial_deadly_diver_wyvaran", name = "Deadly Diver",
        types = setOf(FeatType.RACIAL, FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinBaseAttackBonus(1)),
        benefit = "Prerequisite: Base attack bonus +1, wyvaran. When you perform a charge while flying and miss on your attack, you may make another attack roll; on a success you deal 1d4 + Strength bonus bludgeoning damage as you bodily connect with your target. This attack does not provoke an attack of opportunity.",
    )
    val draconicTerrorWyvaran = FeatDef(
        id = "racial_draconic_terror_wyvaran", name = "Draconic Terror",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Wyvaran. You gain a +2 bonus on all Intimidate skill checks, and add +1 to the DC of all fear spells you cast.",
    )
    val expertPoisonerWyvaran = FeatDef(
        id = "racial_expert_poisoner_wyvaran", name = "Expert Poisoner",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Poison gland racial trait, wyvaran. The DC of your poison increases by +2, and you are no longer at risk of accidentally poisoning yourself when applying your own poison to a weapon.",
    )
    val gnomeHunterWyvaran = FeatDef(
        id = "racial_gnome_hunter_wyvaran", name = "Gnome Hunter",
        types = setOf(FeatType.RACIAL, FeatType.COMBAT),
        benefit = "Prerequisite: Wyvaran. You gain a +1 racial bonus on attack rolls and a +2 racial bonus on damage rolls against gnomes.",
    )
    val greatWingsWyvaran = FeatDef(
        id = "racial_great_wings_wyvaran", name = "Great Wings",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Wyvaran. Your fly speed increases by +10 feet.",
    )
    val liftingWingsWyvaran = FeatDef(
        id = "racial_lifting_wings_wyvaran", name = "Lifting Wings",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Walker racial trait, wyvaran. You gain a fly speed of 15 feet with clumsy maneuverability.",
    )
    val recoveryWyvaran = FeatDef(
        id = "racial_recovery_wyvaran", name = "Recovery",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(Prerequisite.HasSkillRanks("fly", 1)),
        benefit = "Prerequisite: Fly 1 rank, wyvaran. You may attempt a DC 15 Fly check after 20 feet of falling due to a failed Fly check or collision; success lets you hover in place until your next turn. If you hit the ground before making the check, you take damage normally.",
    )
    val tellingTailWyvaran = FeatDef(
        id = "racial_telling_tail_wyvaran", name = "Telling Tail",
        types = setOf(FeatType.RACIAL, FeatType.COMBAT),
        benefit = "Prerequisite: Wyvaran. You may use your slapping tail as a primary natural attack.",
    )
    val wardingWingsWyvaran = FeatDef(
        id = "racial_warding_wings_wyvaran", name = "Warding Wings",
        types = setOf(FeatType.RACIAL, FeatType.COMBAT),
        benefit = "Prerequisite: Wyvaran. You use your wings to buffet away attacks, gaining a +1 shield bonus to AC.",
    )
    val wingBashWyvaran = FeatDef(
        id = "racial_wing_bash_wyvaran", name = "Wing Bash",
        types = setOf(FeatType.RACIAL, FeatType.COMBAT),
        prerequisites = listOf(Prerequisite.MinBaseAttackBonus(1)),
        benefit = "Prerequisite: Base attack bonus +1, wyvaran. You can make bashing attacks with each of your wings, a secondary natural attack dealing 1d4 bludgeoning damage.",
    )

    val all: List<FeatDef> = listOf(
        animalHideSkinwalker, animalShapeSkinwalker, bestialPounceSkinwalker, improvedAnimalShapeSkinwalker, wildHealingSkinwalker,
        ferociousBiteLizardfolk, greatSwimmerLizardfolk, hardenedScalesLizardfolk, monstrousStrengthLizardfolk, rendingClawsLizardfolk,
        unusualOriginGillman,
        boneCrushingJawsGnoll, carrionEatersResilienceGnoll, desertRunnerGnoll, disturbingFoeGnoll, hyenaWhispererGnoll,
        hyaenodonRiderGnoll, packTacticianGnoll, spotterGnoll, throwdownTripGnoll, trippingBiteGnoll, unsettlingFoeGnoll,
        rapidRepairAndroid, rapidRecoveryAndroid, empathyAndroid, naniteDisruptionAndroid, extraSurgeAndroid,
        nightstalkerOgre, quickAtHandOgre,
        naturalJousterCentaur,
        deadlyDiverWyvaran, draconicTerrorWyvaran, expertPoisonerWyvaran, gnomeHunterWyvaran, greatWingsWyvaran,
        liftingWingsWyvaran, recoveryWyvaran, tellingTailWyvaran, wardingWingsWyvaran, wingBashWyvaran,
    )
}

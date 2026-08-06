package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType

object MonsterFeats {
    val abilityFocus = FeatDef(
        id = "monster_ability_focus",
        name = "Ability Focus",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Special attack. Choose one of the creature’s special attacks. Add +2 to the DC for all saving throws against the special attack on which the creature focuses. A creature can gain this feat multiple times. Its effects do not stack. Each time the creature takes the feat, it applies to a different special attack.",
    )
    val babauRogueTalent = FeatDef(
        id = "monster_babau_rogue_talent",
        name = "Babau Rogue Talent",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 17),
        ),
        benefit = "Prerequisite: Dex 17, babau . Choose one rogue talent that adds to sneak attacks (such as bleeding attack or slow reactions ). You may select this feat multiple times. Each time you take the feat, you gain a new rogue talent .",
    )
    val blastingBoulder = FeatDef(
        id = "monster_blasting_boulder",
        name = "Blasting Boulder",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.HasFeat("monster_smoking_boulder_monster"),
            Prerequisite.MinBaseAttackBonus(13),
        ),
        benefit = "Prerequisite: Smoking Boulder , base attack bonus +13, heat rock special attack. You can infuse rocks thrown as part of an attack action with volatile fire energies, adding one of the following effects to a thrown rock affected by your Smoking Boulder feat.",
    )
    val bouncingSpellLikeAbilityMonster = FeatDef(
        id = "monster_bouncing_spell_like_ability_monster",
        name = "Bouncing Spell-Like Ability",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(4),
        ),
        benefit = "Prerequisite: Spell-like ability at caster level 4th or higher. Choose one of your spell-like abilities , subject to the restrictions described in this feat. You can use the chosen spell-like ability as a bouncing spell-like ability three times per day (or less, if the ability is normally usable only once or twice per day). This feat can be taken multiple times. Each time it is taken, you can apply it to a different spell-like ability .",
    )
    val brainEater = FeatDef(
        id = "monster_brain_eater",
        name = "Brain Eater",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Ghoul , Intelligence 17. If you eat a portion of the brain of a creature with Intelligence 3 or higher, you gain a +2 insight bonus on all skill checks and Will saving throws for 1 hour. Eating a brain is a full-round action , and the target must be dead or helpless . If the target is living, you may attempt to eat its brain as a coup de grace attack on the target, but you gain the insight bonus only if your attempt results in the victim’s death.",
    )
    val civilizedGhoulishness = FeatDef(
        id = "monster_civilized_ghoulishness",
        name = "Civilized Ghoulishness",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Ghoul , Charisma 18. Your appearance is such that, while pale-skinned and gaunt, you can pass as a living humanoid of your choice. You gain a +10 racial bonus on Disguise checks made to appear human, and your channel resistance increases by +2. Ghasts with this feat can activate or suppress their stench ability as a free action .",
    )
    val consumeUndeath = FeatDef(
        id = "monster_consume_undeath",
        name = "Consume Undeath",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 23),
        ),
        benefit = "Prerequisite: Nabasu , Con 23 As a full-round action , you can consume the animating force of any undead creature you have created with your death-stealing gaze . This immediately destroys the undead creature, but grants you one of that creature’s special attacks or supernatural abilities (chosen from one of the following abilities possessed by the undead : Constitution drain , disease , energy drain , or paralysis ). The ability granted persists for 24 hours or until the next sunrise, whichever comes first.",
    )
    val demonicPossession = FeatDef(
        id = "monster_demonic_possession",
        name = "Demonic Possession",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 21),
            Prerequisite.MinAbilityScore(Ability.WIS, 17),
        ),
        benefit = "Prerequisite: Demon or half- demon , Cha 21, Wis 17 You gain the ability to use magic jar as a spell-like ability once per day. You may take this feat more than once. Each time you select this feat, you gain the ability to use your magic jar spell-like ability one additional time per day.",
    )
    val disruptiveSpellLikeAbilityMonster = FeatDef(
        id = "monster_disruptive_spell_like_ability_monster",
        name = "Disruptive Spell-Like Ability",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(4),
        ),
        benefit = "Prerequisite: Spell-like ability at caster level 4th or higher. Choose one of your spell-like abilities , subject to the restrictions described in this feat. You can use the chosen spell-like ability as a disruptive spell-like ability up to three times per day (or less, if the ability is normally usable only once or twice per day). This feat can be taken multiple times. Each time you do, you can apply it to a different spell-like ability .",
    )
    val earthtouchedMonster = FeatDef(
        id = "monster_earthtouched_monster",
        name = "Earthtouched",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 15),
        ),
        benefit = "Prerequisite: Cha 15, stone giant . You have a distinguishing feature such as small stature, odd coloration, or crystalline growths on your skin that mark your sorcerous potential. You gain a +1 racial bonus to your caster level when casting sorcerer spells with the [earth] descriptor. For every 3 sorcerer levels you attain, you add a new spell known of a spell level you can cast. This spell must either be from the abjuration or divination schools or have the earth descriptor.",
    )
    val empowerSpellLikeAbility = FeatDef(
        id = "monster_empower_spell_like_ability",
        name = "Empower Spell-Like Ability",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(6),
        ),
        benefit = "Prerequisite: Spell-like ability at caster level 6th or higher. Choose one of the creature’s spell-like abilities, subject to the restrictions below. The creature can use that ability as an empowered spell-like ability three times per day (or less, if the ability is normally usable only once or twice per day). The creature can only select a spell-like ability duplicating a spell with a level less than or equal to 1/2 its caster level (round down) – 2. For a summary, see Table: Empowered Spell-Like Abilities. This feat can be taken multiple times. Each time it is taken, the creature can apply it to a different spell-like ability.",
    )
    val fearsomeSpellLikeAbilityMonster = FeatDef(
        id = "monster_fearsome_spell_like_ability_monster",
        name = "Fearsome Spell-Like Ability",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(6),
        ),
        benefit = "Prerequisite: Spell-like ability at caster level 6th or higher. Choose one of your spell-like abilities , subject to the restrictions described in this feat. You can use the chosen spell-like ability as a fearsome spell-like ability three times per day (or less, if the ability is normally usable only once or twice per day). This feat can be taken multiple times. Each time it is taken, you can apply it to a different spell-like ability .",
    )
    val flensingStrike = FeatDef(
        id = "monster_flensing_strike",
        name = "Flensing Strike",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Sneak attack +3d6, bleeding sneak attack rogue trick or bleed universal monster ability. When you successfully inflict sneak attack damage on a foe with a slashing weapon, your attack doesn’t go particularly deep, but you do carve away a significant portion of skin and flesh. If this sneak attack inflicts bleed damage, the victim of the sneak attack is sickened by the pain and has its natural armor bonus (if any) reduced by a number of points equal to the number of sneak attack dice you possess. These penalties persist as long as the bleed damage persists. Multiple strikes on the same foe do not stack the bleed damage, but the penalty to natural armor does stack, to a maximum penalty equal to the target’s normal full natural armor score.",
    )
    val flybyAttack = FeatDef(
        id = "monster_flyby_attack",
        name = "Flyby Attack",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Fly speed. When flying, the creature can take a move action and another standard action at any point during the move. The creature cannot take a second move action during a round when it makes a flyby attack. Without this feat, the creature takes a standard action either before or after its move.",
    )
    val fortitudeOfGiants = FeatDef(
        id = "monster_fortitude_of_giants",
        name = "Fortitude of Giants",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 14),
            Prerequisite.HasFeat("great_fortitude"),
        ),
        benefit = "Prerequisite: Con 14, Great Fortitude , giant subtype . When you attempt a saving throw against a poison effect or an effect that inflicts the fatigued condition, roll twice and take the higher result.",
    )
    val giftOfSight = FeatDef(
        id = "monster_gift_of_sight",
        name = "Gift of Sight (Monster)",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Troll , patron demon. You can read the future by cutting open your abdomen and pulling out your entrails. This is a full-round action that deals 6d6 points of damage to you. This functions as the divination spell, using your Hit Dice as the caster level. You can perform this ability no more than once per day.",
    )
    val gruesomeShapechangerMonster = FeatDef(
        id = "monster_gruesome_shapechanger_monster",
        name = "Gruesome Shapechanger",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Shapechanger subtype. When you change shape , your previous form sloughs off your body in a spray of blood and viscera that congeals into a thick, disgusting slime that dissolves within 24 hours. Until the slime dissolves or is cleaned in some way, the space where you stood when you changed (or the space below if you changed in mid-air) becomes slippery, counting as difficult terrain and increasing the DC of Acrobatics checks made in that area by 5. Any foe witnessing this gruesome shape change must succeed at a Fortitude save (DC = 10 + 1/2 your Hit Dice + your Constitution modifier) or be sickened for 1 minute. The gruesome way you change shape is tiring.",
    )
    val hover = FeatDef(
        id = "monster_hover",
        name = "Hover",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Fly speed. A creature with this feat can halt its movement while flying, allowing it to hover without needing to make a Fly skill check. Without this feat, a creature must make a Fly skill check to hover and the creature does not create a cloud of debris while hovering.",
    )
    val impalingChargeMonster = FeatDef(
        id = "monster_impaling_charge_monster",
        name = "Impaling Charge",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Gore natural attack , Powerful Charge . When you hit an opponent with a gore attack as part of a charge, you may also start a grapple as a free action . You do not provoke an attack of opportunity. Do not add your size modifier (if positive) to the initial CMB check made to start the grapple. Your size modifier applies as normal on all subsequent checks.",
    )
    val improvedDeathStealing = FeatDef(
        id = "monster_improved_death_stealing",
        name = "Improved Death-Stealing",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Nabasu , Ability Focus (death-stealing gaze) When you would normally create a ghoul with your death-stealing gaze, you instead create a ghast . As a free action , you may also spend a number of growth points in order to even further augment your new undead minion as it is created. If you spend 1 growth point, you create a wight instead of a ghast . If you spend 3 growth points, you create a wraith instead of a ghast . And if you spend 5 growth points, you transform the target into a juju zombie instead of a ghast . Note that spending growth in this manner reduces your statistics as appropriate.",
    )
    val improvedInfuseWeapon = FeatDef(
        id = "monster_improved_infuse_weapon",
        name = "Improved Infuse Weapon",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 27),
        ),
        benefit = "Prerequisite: Infuse weapon special ability, Cha 27 When you infuse a weapon, you can add an additional +1 worth of weapon qualities to that weapon; this could either be used to increase a weapon infused to be a +1 weapon to be a +2 weapon, or to grant a weapon quality like flaming , defending , keen , or any other +1 quality. This effect occurs automatically as you infuse a weapon, but you may only do so to one weapon you wield at a time. You may take this feat more than once; each time you do, the limit to the number of weapons on which you can simultaneously use Improved Infuse Weapon increases by 2.",
    )
    val improvedNaturalArmor = FeatDef(
        id = "monster_improved_natural_armor",
        name = "Improved Natural Armor",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
        ),
        benefit = "Prerequisite: Natural armor , Con 13. The creature’s natural armor bonus increases by +1. A creature can gain this feat multiple times. Each time the creature takes the feat, its natural armor bonus increases by another point.",
    )
    val improvedNaturalAttack = FeatDef(
        id = "monster_improved_natural_attack",
        name = "Improved Natural Attack",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Natural weapon, base attack bonus +4. Choose one of the creature’s natural attack forms (not an unarmed strike). The damage for this natural attack increases by one step on the following list, as if the creature’s size had increased by one category. Damage dice increase as follows: 1d2, 1d3, 1d4, 1d6, 1d8, 2d6, 3d6, 4d6, 6d6, 8d6, 12d6. This feat can be taken multiple times. Each time it is taken, it applies to a different natural attack.",
    )
    val improvedPossession = FeatDef(
        id = "monster_improved_possession",
        name = "Improved Possession",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 25),
        ),
        benefit = "Prerequisite: Demonic Possession or shadow demon , Cha 25 The duration of your magic jar spell-like ability increases to 24 hours. You can choose to activate a host body’s extraordinary abilities , supernatural abilities, spell-like abilities , and spells known or prepared.",
    )
    val improvedStench = FeatDef(
        id = "monster_improved_stench",
        name = "Improved Stench",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Stench universal monster ability. The aura range of your stench ability increases by 30 feet. In addition, your stench ability save DC increases by 2, and its duration increases by 50%.",
    )
    val intensifiedSpellLikeAbilityMonster = FeatDef(
        id = "monster_intensified_spell_like_ability_monster",
        name = "Intensified Spell-Like Ability",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(4),
        ),
        benefit = "Prerequisite: Spell-like ability at caster level 4th or higher. Choose one of your spell-like abilities , subject to the restrictions described in this feat. You can use the chosen spell-like ability as an intensified spell-like ability three times per day (or less, if the ability is normally usable only once or twice per day). This feat can be taken multiple times. Each time it is taken, you can apply it to a different spell-like ability .",
    )
    val lingeringSpellLikeAbilityMonster = FeatDef(
        id = "monster_lingering_spell_like_ability_monster",
        name = "Lingering Spell-Like Ability",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(4),
        ),
        benefit = "Prerequisite: Spell-like ability at caster level 4th or higher. Choose one of your spell-like abilities , subject to the restrictions described in this feat. You can use the chosen spell-like ability as a lingering spell-like ability three times per day (or less, if the ability is normally usable only once or twice per day). This feat can be taken multiple times. Each time it is taken, you can apply it to a different spell-like ability .",
    )
    val longshanks = FeatDef(
        id = "monster_longshanks",
        name = "Longshanks",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Giant subtype , size Large or larger. Your land speed increases by 5 feet, and you can ignore up to 20 feet of non-magical difficult terrain each round you move.",
    )
    val multiattackCombat = FeatDef(
        id = "monster_multiattack_combat",
        name = "Multiattack",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Three or more natural attacks. The creature’s secondary attacks with natural weapons take only a –2 penalty. Without this feat, the creature’s secondary attacks with natural weapons take a –5 penalty.",
    )
    val multiweaponDefense = FeatDef(
        id = "monster_multiweapon_defense",
        name = "Multiweapon Defense",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 21),
        ),
        benefit = "Prerequisite: Three or more arms, Dex 21 When you make a full-attack action, you may choose not to take an attack with a number of your wielded weapons other than your primary weapon. For each attack you forgo, you gain a +1 shield bonus to your AC for that round. This bonus stacks with itself to a maximum bonus of +5, but not with shield bonuses to AC from other sources.",
    )
    val multiweaponSpecialist = FeatDef(
        id = "monster_multiweapon_specialist",
        name = "Multiweapon Specialist",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 21),
        ),
        benefit = "Prerequisite: Three or more arms, Dex 21 When you wield one-handed or light weapons in each of your arms, and all of those weapons belong to the same weapon group (as defined for the fighter class), all attacks with those weapons gain a +2 bonus on damage rolls.",
    )
    val nightstalker = FeatDef(
        id = "monster_nightstalker",
        name = "Nightstalker",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.HasFeat("stealthy"),
        ),
        benefit = "Prerequisite: Stealthy , darkvision , size Large or larger. While you are in areas of shadowy illumination or natural darkness, you ignore all size penalties to Stealth checks and instead gain a +2 bonus to Stealth checks.",
    )
    val noxiousBite = FeatDef(
        id = "monster_noxious_bite",
        name = "Noxious Bite (Monster)",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Acid breath weapon , bite attack. Your bite attack deals 1 point of acid damage in addition to its normal damage. Living creatures you bite must make a Fortitude save (DC equal your breath weapon ‘s DC) or be nauseated for a number of rounds equal to 1 + your Constitution modifier (minimum 1 round).",
    )
    val penetratingPossession = FeatDef(
        id = "monster_penetrating_possession",
        name = "Penetrating Possession",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 21),
        ),
        benefit = "Prerequisite: Magic jar as a known spell or spell-like ability , Cha 21 The first time you attempt to possess a host under the effect of protection from evil spell or any similar spell, you have a chance to dispel that spell as if you had cast dispel magic on the spell.",
    )
    val possessCreature = FeatDef(
        id = "monster_possess_creature",
        name = "Possess Creature",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 20),
        ),
        benefit = "Prerequisite: Cha 20, any evil outsider with 10 or more Hit Dice Once per day, as a full-round action, a fiend can discorporate into a malign presence and target a creature within 15 feet. The creature targeted must succeed at a Will save equal to 10 + half the fiend’s Hit Dice + the fiend’s Charisma modifier or be possessed (see below). Targets under the effects of protection from evil , or related spells, gain a bonus to this save. Should a target succeed at its Will save, the fiend is forced back into its natural form and is stunned for 1 round.",
    )
    val possessLocation = FeatDef(
        id = "monster_possess_location",
        name = "Possess Location",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 16),
        ),
        benefit = "Prerequisite: Cha 16, any evil outsider with 8 or more Hit Dice Once per day, as a full-round action, a fiend may attempt to possess a structure or small area (like a pool, grove, or ruin) of a diameter equal to 10 feet per Hit Die. This area is spherical, so a fiend possessing a particularly large structure might only have power over a certain number of rooms. An area receives no save against fiendish possession unless creatures or magical items occupy the space, in which case the area makes a Will save equal to 10 + half the fiend’s Hit Dice + the fiend’s Charisma modifier using the stats of the occupant with the highest Will save. An area within the effects of a hallow spell cannot be possessed. A fiend possessing an area operates similarly to one using the Possess Creature feat, except that locations do not receive daily saves to escape the fiend’s influence and the fiend’s possession points can only be spent on location possession actions.",
    )
    val possessObject = FeatDef(
        id = "monster_possess_object",
        name = "Possess Object",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 18),
        ),
        benefit = "Prerequisite: Cha 18, any evil outsider with 9 or more Hit Dice Once per day, as a full-round action, a fiend can possess a Large or smaller object. Unattended, a mundane object receives no saving throw against possession, while an attended object uses its owner’s saving throw to make a Will save equal to 10 + half the fiend’s Hit Dice + the fiend’s Charisma modifier. Magic items save as if they were subject to a spell. Items within the area of effect of a hallow spell cannot be possessed. This effect is similar to that detailed in the Possess Creature feat, except that objects do not receive a daily save to escape the fiend’s influence and the fiend’s possession points can only be spent on object-possession actions.",
    )
    val pungentStench = FeatDef(
        id = "monster_pungent_stench",
        name = "Pungent Stench",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.HasFeat("monster_improved_stench"),
            Prerequisite.HasFeat("great_fortitude"),
        ),
        benefit = "Prerequisite: Stench universal monster ability, Improved Stench , Great Fortitude The first round a creature is affected by your stench , it is nauseated in addition to being sickened . At the end of an affected creature’s turn after the first round, it can make a new save against the stench’s DC to remove the nauseated condition, but the sickened condition lasts as long as normal.",
    )
    val quickAtHand = FeatDef(
        id = "monster_quick_at_hand",
        name = "Quick at Hand",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Ogre . You may use any item as an improvised melee or ranged weapon without penalty.",
    )
    val quickenSpellLikeAbility = FeatDef(
        id = "monster_quicken_spell_like_ability",
        name = "Quicken Spell-Like Ability",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Spell-like ability at CL 10th or higher. Choose one of the creature’s spell-like abilities, subject to the restrictions described in this feat. The creature can use the chosen spell-like ability as a quickened spell-like ability three times per day (or less, if the ability is normally usable only once or twice per day). The creature can only select a spell-like ability duplicating a spell with a level less than or equal to 1/2 its caster level (round down) – 4. For a summary, see Table: Quickened Spell-Like Abilities . The use of a spell-like ability normally requires a standard action (at the very least) and provokes an attack of opportunity. This feat can be taken multiple times. Each time it is taken, the creature can apply it to a different one of its spell-like abilities.",
    )
    val reachSpellLikeAbilityMonster = FeatDef(
        id = "monster_reach_spell_like_ability_monster",
        name = "Reach Spell-Like Ability",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(4),
        ),
        benefit = "Prerequisite: Spell-like ability at caster level 4th or higher. Choose one of your spell-like abilities , subject to the restrictions described in this feat. You can use the chosen spell-like ability as a reach spell-like ability three times per day (or less, if the ability is normally usable only once or twice per day). For a summary, see Table: Reach Spell-Like Ability . Reach spell-like abilities that normally require melee touch attacks instead require ranged touch attacks. This feat can be taken multiple times. Each time it is taken, you can apply it to a different spell-like ability . This feat can be taken multiple times. Each time it is taken, you can apply it to a different spell-like ability .",
    )
    val scarringSpellLikeAbilityMonster = FeatDef(
        id = "monster_scarring_spell_like_ability_monster",
        name = "Scarring Spell-Like Ability",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(4),
        ),
        benefit = "Prerequisite: Spell-like ability at caster level 4th or higher. Choose one of your spell-like abilities , subject to the restrictions described in this feat. You can use the chosen spell-like ability as a scarring spell-like ability three times per day (or less, if the ability is normally usable only once or twice per day).",
    )
    val scentOfFearMonster = FeatDef(
        id = "monster_scent_of_fear_monster",
        name = "Scent of Fear (Monster)",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Possess the scent ability, any evil. You can track by smell and automatically pinpoint the location of opponents by scent alone if they are within 30 feet. In addition, you gain a +2 morale bonus on attack rolls against shaken or frightened opponents, and you can detect them at twice the normal scent range (120 feet, pinpoint at 60 feet). You gain a +2 bonus on all Will saves as long as a shaken or frightened target is in range. You cannot be surprised by anyone who is shaken or frightened within range of your enhanced sense of smell.",
    )
    val sickeningSpellLikeAbilityMonster = FeatDef(
        id = "monster_sickening_spell_like_ability_monster",
        name = "Sickening Spell-Like Ability",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(6),
        ),
        benefit = "Prerequisite: Spell-like ability at caster level 6th or higher. Choose one of your spell-like abilities , subject to the restrictions described in this feat. You can use the chosen spell-like ability as a sickening spell-like ability three times per day (or less, if the ability is normally usable only once or twice per day). This feat can be taken multiple times. Each time it is taken, you can apply it to a different spell-like ability .",
    )
    val silentAsStone = FeatDef(
        id = "monster_silent_as_stone",
        name = "Silent as Stone",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.HasFeat("stealthy"),
        ),
        benefit = "Prerequisite: Roper , Stealthy . You gain a +4 bonus to all Stealth checks in rocky environments and may use Stealth at no penalty while climbing. If you attack with your strands in the surprise round, you may automatically choke the victim and cover his mouth with a strand to quell any sound. If you hit with a strand in the surprise round, on your next turn make a Stealth check at –5 opposed by the Perception check of nearby creatures; if you succeed, you silently drag your opponent 10 feet toward you, and your target’s allies are unaware your target is missing (barring precautions or activities that would make this obvious, such as being tied together, your target carrying the only light source, your target speaking before the attack, and so on).",
    )
    val skinSuitMonster = FeatDef(
        id = "monster_skin_suit_monster",
        name = "Skin Suit",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 7),
        ),
        benefit = "Prerequisite: Int 7, undead creature that was originally humanoid . Once per day as a full-round action , you can cloak your body in a thin, fleshy suit that gives you the appearance of yourself as a young adult humanoid . Your appearance changes as per alter self , but this feat doesn’t adjust your ability scores or grant any new abilities. When so disguised, you cannot use slashing or piercing natural attacks , such as bite or claw attacks, without unraveling and destroying your skin suit, nor can you deliver energy drain or ability damage with your undead special attacks (such as a wight or vampire’s slam attacks) without destroying the suit. While wearing a skin suit, your alignment is masked as though by a constant undetectable alignment spell, and you have the aura of a living creature instead of an undead creature for the purposes of detect undead and similar effects.",
    )
    val smokingBoulderMonster = FeatDef(
        id = "monster_smoking_boulder_monster",
        name = "Smoking Boulder",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Base attack bonus +11, heat rock special attack. When you throw a rock as part of an attack action, you can cause the boulder to erupt into a 10-foot-radius spread of heavy smoke on a successful hit. The smoke lasts for 1d4 rounds.",
    )
    val snatch = FeatDef(
        id = "monster_snatch",
        name = "Snatch",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Size Huge or larger. The creature can start a grapple when it hits with a claw or bite attack, as though it had the grab ability. If it grapples a creature three or more sizes smaller, it squeezes each round for automatic bite or claw damage with a successful grapple check. A snatched opponent held in the creature’s mouth is not allowed a Reflex save against the creature’s breath weapon, if it has one.",
    )
    val sowTerrorMonster = FeatDef(
        id = "monster_sow_terror_monster",
        name = "Sow Terror",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.HasFeat("stealthy"),
        ),
        benefit = "Prerequisite: Stealthy . Anytime you win an opposed Stealth check by 5 or more you might sow terror as a standard action . You do so by scraping your nails slightly on a solid surface, causing a board to creak ever so lightly, or rapping on a window pane. The victim cannot detect the source of the sound and dismisses it as the wind or some other mundane source, but the idea that something might be lurking nearby festers in the victim’s subconscious. The victim must roll a Will save (DC 10 + 1/2 your character level + your Charisma modifier) or become shaken for 1d4 rounds.",
    )
    val spawnlinkMonster = FeatDef(
        id = "monster_spawnlink_monster",
        name = "Spawnlink",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
        ),
        benefit = "Prerequisite: Int 13, create spawn monster ability. As a full-round action , you can create a link with one of your spawn that you control on the same plane.",
    )
    val spiritVision = FeatDef(
        id = "monster_spirit_vision",
        name = "Spirit Vision",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 15),
        ),
        benefit = "Prerequisite: Magic jar as a known spell or spell-like ability , Wis 15 When you sense life forces while seeking a host, you can observe them as you could when you were in your own body. Attempting to possess a body is a standard action .",
    )
    val stoneAwarenessMonster = FeatDef(
        id = "monster_stone_awareness_monster",
        name = "Stone Awareness",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasSkillRanks("perception", 10),
        ),
        benefit = "Prerequisite: Wis 13, Perception 10 ranks, stone giant . You gain tremorsense 15 feet when in contact with earth or stone, including worked stone, and gain all the benefits of the tremorsense universal monster ability.",
    )
    val stoneClinger = FeatDef(
        id = "monster_stone_clinger",
        name = "Stone Clinger",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Roper . You gain a climb speed of 10 feet and all the benefits of having a climb speed (bonus to Climb checks, always able to take 10 on Climb checks, and so on). You may hang upside down indefinitely from the ceiling, and then fall on any creature passing below, dealing 2d6+6 crushing or piercing damage (your choice).",
    )
    val stoneMagic = FeatDef(
        id = "monster_stone_magic",
        name = "Stone Magic",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 17),
        ),
        benefit = "Prerequisite: Cha 17, stone giant elder (age 700 years or older). In addition to the usual spell-like abilities of a stone giant elder, you gain the ability to use passwall , spike stones , statue , stoneskin , and wall of stone once per day as spell-like abilities ( caster level 10th, the save DCs are Charisma -based).",
    )
    val stoneSoul = FeatDef(
        id = "monster_stone_soul",
        name = "Stone Soul",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Stone giant . Your natural armor bonus increases by 1. Once per day, you can use stoneskin (on yourself only) as a spell-like ability . Your caster level is equal to 1/2 your Hit Dice . You can take this feat up to three times. Each additional time you take this feat, the number of times you can use stoneskin per day increases by one.",
    )
    val stormSoul = FeatDef(
        id = "monster_storm_soul",
        name = "Storm Soul",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Cloud or storm giant . You gain immunity to electricity.",
    )
    val stormWarrior = FeatDef(
        id = "monster_storm_warrior",
        name = "Storm Warrior",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.HasFeat("monster_storm_soul"),
        ),
        benefit = "Prerequisite: Storm Soul , cloud or storm giant . You can transfer the power of storms from your body to any metal melee weapons you wield, dealing an additional 1d6 points of electricity damage.",
    )
    val toxicStench = FeatDef(
        id = "monster_toxic_stench",
        name = "Toxic Stench",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.HasFeat("monster_improved_stench"),
            Prerequisite.HasFeat("toughness"),
        ),
        benefit = "Prerequisite: Stench universal monster ability, immunity to poison , Improved Stench , Toughness The first round a creature is affected by your stench , it must also make a successful Fortitude save against the same DC to resist becoming poisoned. If you have 10 or fewer HD, this poison is identical to insanity mist ; if you have 11 or more HD, the poison also adds confusion for 1 round to its effects.",
    )
    val traumaticSpellLikeAbilityMonster = FeatDef(
        id = "monster_traumatic_spell_like_ability_monster",
        name = "Traumatic Spell-Like Ability",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(6),
        ),
        benefit = "Prerequisite: Spell-like ability at caster level 6th or higher. Choose one of your spell-like abilities , subject to the restrictions described in this feat. You can use the chosen spell-like ability as a traumatic spell-like ability three times per day (or less, if the ability is normally usable only once or twice per day). This feat can be taken multiple times. Each time it is taken, you are able to apply it to a different spell-like ability .",
    )
    val willOfGiants = FeatDef(
        id = "monster_will_of_giants",
        name = "Will of Giants",
        types = setOf(FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 14),
            Prerequisite.HasFeat("iron_will"),
        ),
        benefit = "Prerequisite: Wis 14, Iron Will , giant subtype . You gain immunity to enchantment effects that target only humanoids , such as charm person and hold person .",
    )
    val wingover = FeatDef(
        id = "monster_wingover",
        name = "Wingover",
        types = setOf(FeatType.MONSTER),
        benefit = "Prerequisite: Fly speed. Once each round, a creature with this feat can turn up to 180 degrees as a free action without making a Fly skill check. This free turn does not consume any additional movement from the creature. A flying creature can turn up to 90 degrees by making a DC 15 Fly skill check and expending 5 feet of movement. A flying creature can turn up to 180 degrees by making a DC 20 Fly skill check and expending 10 feet of movement.",
    )

    val all: List<FeatDef> = listOf(
        abilityFocus, babauRogueTalent, blastingBoulder, bouncingSpellLikeAbilityMonster, brainEater, civilizedGhoulishness,
        consumeUndeath, demonicPossession, disruptiveSpellLikeAbilityMonster, earthtouchedMonster, empowerSpellLikeAbility, fearsomeSpellLikeAbilityMonster,
        flensingStrike, flybyAttack, fortitudeOfGiants, giftOfSight, gruesomeShapechangerMonster, hover,
        impalingChargeMonster, improvedDeathStealing, improvedInfuseWeapon, improvedNaturalArmor, improvedNaturalAttack, improvedPossession,
        improvedStench, intensifiedSpellLikeAbilityMonster, lingeringSpellLikeAbilityMonster, longshanks, multiattackCombat, multiweaponDefense,
        multiweaponSpecialist, nightstalker, noxiousBite, penetratingPossession, possessCreature, possessLocation,
        possessObject, pungentStench, quickAtHand, quickenSpellLikeAbility, reachSpellLikeAbilityMonster, scarringSpellLikeAbilityMonster,
        scentOfFearMonster, sickeningSpellLikeAbilityMonster, silentAsStone, skinSuitMonster, smokingBoulderMonster, snatch,
        sowTerrorMonster, spawnlinkMonster, spiritVision, stoneAwarenessMonster, stoneClinger, stoneMagic,
        stoneSoul, stormSoul, stormWarrior, toxicStench, traumaticSpellLikeAbilityMonster, willOfGiants,
        wingover,
    )
}

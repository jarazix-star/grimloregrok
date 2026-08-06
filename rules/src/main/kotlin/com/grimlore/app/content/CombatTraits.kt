package com.grimlore.app.content

import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.TraitCategory
import com.grimlore.app.model.TraitDef

object CombatTraits {
    val absoluteLoyalty = TraitDef(
        id = "combat_absolute_loyalty",
        name = "Absolute Loyalty",
        category = TraitCategory.COMBAT,
        description = "You gain the one-time ability to immediately cast atonement upon yourself as a spell-like ability upon performing an act or being subjected to an effect that spell affects. This ability can only be used while you are acting in the service of your liege (an individual of higher social standing chosen when you take this feat).",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val acceleratedDrinker = TraitDef(
        id = "combat_accelerated_drinker",
        name = "Accelerated Drinker",
        category = TraitCategory.COMBAT,
        description = "You may drink a potion as a move action instead of a standard action as long as you start your turn with the potion in your hand.",
    )
    val alert = TraitDef(
        id = "combat_alert",
        name = "Alert",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) Once per day as a free action , you can take 10 on your initiative check.",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val ambushTraining = TraitDef(
        id = "combat_ambush_training",
        name = "Ambush Training",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on initiative checks and a +1 trait bonus on weapon damage rolls during any surprise round in which you act.",
    )
    val anatomist = TraitDef(
        id = "combat_anatomist",
        name = "Anatomist",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on all rolls made to confirm critical hits .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val armedGritCombat = TraitDef(
        id = "combat_armed_grit_combat",
        name = "Armed Grit",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : As long as you have a firearm drawn, you gain a +2 trait bonus on saving throws against fear and the DCs of Intimidate checks to demoralize you increase by 2.",
        source = "Pathfinder Player Companion: Weapon Master’s Handbook",
    )
    val armorExpert = TraitDef(
        id = "combat_armor_expert",
        name = "Armor Expert",
        category = TraitCategory.COMBAT,
        description = "When you wear armor of any sort, reduce that suit’s armor check penalty by 1, to a minimum check penalty of 0.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val axeToGrind = TraitDef(
        id = "combat_axe_to_grind",
        name = "Axe to Grind",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on damage against foes who are threatened by only you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val battlefieldDisciple = TraitDef(
        id = "combat_battlefield_disciple",
        name = "Battlefield Disciple",
        category = TraitCategory.COMBAT,
        description = "You gain a +2 trait bonus on Heal checks made to stabilize a dying creature. In addition, when you successfully use the aid another action in combat to grant an ally a bonus on her next attack roll , the bonus you grant increases by 1.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val berserkerOfTheSocietyBarbarianPathfinderSociety = TraitDef(
        id = "combat_berserker_of_the_society_barbarian_pathfinder_society",
        name = "Berserker of the Society (Barbarian, Society)",
        category = TraitCategory.COMBAT,
        description = "You may use your rage ability for 3 additional rounds per day.",
        source = "PCh:FG",
    )
    val blackPowderBravado = TraitDef(
        id = "combat_black_powder_bravado",
        name = "Black Powder Bravado",
        category = TraitCategory.COMBAT,
        description = "Once per day, when you perform a deed that requires an attack roll and you miss with that roll, you can reroll it. You must take the second result even if it is worse.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val blackPowderFortune = TraitDef(
        id = "combat_black_powder_fortune",
        name = "Black Powder Fortune",
        category = TraitCategory.COMBAT,
        description = "As long as you are wielding a firearm , you gain a +2 trait bonus on all saving throws against curse, fear , and emotion effects.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val blackPowderInterjection = TraitDef(
        id = "combat_black_powder_interjection",
        name = "Black Powder Interjection",
        category = TraitCategory.COMBAT,
        description = "Once per day, when you interrupt the casting of a spell with a firearm attack, you may regain 1 grit point.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val bladeOfTheSocietyRoguePathfinderSociety = TraitDef(
        id = "combat_blade_of_the_society_rogue_pathfinder_society",
        name = "Blade of the Society (Rogue, Society)",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus to damage rolls from sneak attacks.",
        source = "PCh:FG",
    )
    val blightsBaneCombat = TraitDef(
        id = "combat_blights_bane_combat",
        name = "Blight’s Bane",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain a +2 trait bonus to confirm critical hits against a creature that has a template affiliated with some kind of communicable condition, such as a blighted fey or a fungal creature.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val bloodthirsty = TraitDef(
        id = "combat_bloodthirsty",
        name = "Bloodthirsty",
        category = TraitCategory.COMBAT,
        description = "Whenever you make an attack that reduces a foe to 0 hit points or fewer or you confirm a critical hit , your attack deals 1 additional point of damage. The additional damage is a trait bonus , and is multiplied by your weapon’s critical hit multiplier.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val bloodyMindedCombat = TraitDef(
        id = "combat_bloody_minded_combat",
        name = "Bloody-Minded",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain a +1 trait bonus on initiative and Intimidate checks.",
        source = "Pathfinder Player Companion: Champions of Corruption",
    )
    val bornUnderTheStranger = TraitDef(
        id = "combat_born_under_the_stranger",
        name = "Born under the Stranger",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) When feinting against aberrations , you do not take a –4 penalty for feinting against a non- humanoid creature, and you take only a –4 penalty if you feint against an aberration of animal Intelligence instead of –8). You still cannot feint against mindless creatures.",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val bullied = TraitDef(
        id = "combat_bullied",
        name = "Bullied",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on attack of opportunity attack rolls made with unarmed strikes.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val carefulCombatantCombat = TraitDef(
        id = "combat_careful_combatant_combat",
        name = "Careful Combatant",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : When using the withdraw action , both the first and second squares of your movement are not considered threatened by any opponents you can see, rather than just the first square.",
        source = "Pathfinder Player Companion: Champions of Purity",
    )
    val cautiousWarriorCombat = TraitDef(
        id = "combat_cautious_warrior_combat",
        name = "Cautious Warrior",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain an additional +1 dodge bonus to Armor Class while you fight defensively or use the total defense action.",
        source = "Pathfinder Player Companion: Weapon Master’s Handbook",
    )
    val clockworkEngineerCombat = TraitDef(
        id = "combat_clockwork_engineer_combat",
        name = "Clockwork Engineer (Combat)",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain a +2 trait bonus on damage rolls against creatures with the clockwork subtype.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val coherentRage = TraitDef(
        id = "combat_coherent_rage",
        name = "Coherent Rage",
        category = TraitCategory.COMBAT,
        description = "Select one of the following skills: Bluff, Escape Artist, Handle Animal, or Stealth.",
    )
    val coldAndCalculating = TraitDef(
        id = "combat_cold_and_calculating",
        name = "Cold and Calculating",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on all Bluff checks against favored enemies that share one of your subtypes. You also gain a +1 trait bonus on attack rolls made against such favored enemies during the surprise round.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val cooperativeCombatant = TraitDef(
        id = "combat_cooperative_combatant",
        name = "Cooperative Combatant",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) You gain a +2 trait bonus on attack rolls to perform the aid another action.",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val courageous = TraitDef(
        id = "combat_courageous",
        name = "Courageous",
        category = TraitCategory.COMBAT,
        description = "You gain a +2 trait bonus on saving throws against fear effects.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val crowdDodger = TraitDef(
        id = "combat_crowd_dodger",
        name = "Crowd Dodger",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain a +2 trait bonus on Acrobatics checks to move through another creature’s space and to avoid attacks of opportunity for leaving a threatened square.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val dedicatedDefender = TraitDef(
        id = "combat_dedicated_defender",
        name = "Dedicated Defender",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on attack rolls and on checks made to overcome spell resistance while you are adjacent to a dying or disabled ally, animal companion , eidolon , familiar , or mount.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val defenderOfTheSocietyFighterPathfinderSociety = TraitDef(
        id = "combat_defender_of_the_society_fighter_pathfinder_society",
        name = "Defender of the Society (Fighter, Society)",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus to Armor Class when wearing medium or heavy armor.",
        source = "PCh:FG",
    )
    val deftDodger = TraitDef(
        id = "combat_deft_dodger",
        name = "Deft Dodger",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on Reflex saves.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
        modifiers = listOf(StatModifier(StatTarget.SAVE_REFLEX, 1)),
    )
    val demonSlayerMendevCrusaders = TraitDef(
        id = "combat_demon_slayer_mendev_crusaders",
        name = "Demon Slayer",
        category = TraitCategory.COMBAT,
        description = "You can attempt a Knowledge (planes) check to find a demon’s weak spot. (DC 10 + the demon’s CR). If you succeed, you gain a +3 trait bonus on rolls to confirm critical hits against that demon until the end of the battle. This effect only works on demons. The name or some of the content on this page has been slightly edited in order for us to be in compliance with the Pathfinder Compatibility License. While the rules (mechanics) have not changed, if you prefer the original wording we may have made a copy of it on our sister website . It is built and maintained by the same collaborators who work on d20pfsrd.com. Otherwise, read on! only the names have been changed to protect the innocent!",
    )
    val demonSmiterCombat = TraitDef(
        id = "combat_demon_smiter_combat",
        name = "Demon Smiter",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : Once per day when fighting demons , you gain a +4 trait bonus on a single attack roll .",
        source = "Pathfinder Player Companion: Champions of Purity",
    )
    val dirtyFighter = TraitDef(
        id = "combat_dirty_fighter",
        name = "Dirty Fighter",
        category = TraitCategory.COMBAT,
        description = "When you hit a foe you are flanking , you deal 1 additional point of damage (this damage is added to your base damage, and is multiplied on a critical hit ). This additional damage is a trait bonus .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val disillusioned = TraitDef(
        id = "combat_disillusioned",
        name = "Disillusioned",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain a +2 trait bonus on Will saving throws against emotion and fear effects.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val dispelledBattler = TraitDef(
        id = "combat_dispelled_battler",
        name = "Dispelled Battler",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on weapon attack and damage rolls while within an area of antimagic such as that created by an antimagic field . You also gain this bonus for 1 round after you are subject to an area or targeted dispel magic spell, regardless of the effect’s success or failure in dispelling your spells and magical effects.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val dormantDefenseCombat = TraitDef(
        id = "combat_dormant_defense_combat",
        name = "Dormant Defense",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : The DC for Perception checks you attempt while asleep increases only by 7 (instead of the normal +10 increase). While you are dazed , stunned , or helpless , each critical hit or sneak attack scored against you has a 25% chance of being negated; when a critical hit or sneak attack is negated, roll its damage normally. This doesn’t stack with the fortification armor special ability and similar effects.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val duelingCloakAdept = TraitDef(
        id = "combat_dueling_cloak_adept",
        name = "Dueling Cloak Adept",
        category = TraitCategory.COMBAT,
        description = "While wearing a cloak and using a dueling sword , you gain a +2 trait bonus on Bluff checks made to feint . Additionally, every time you successfully feint while wearing a cloak, you gain a +1 dodge bonus to your Armor Class until your next turn.",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val dwarvenWeaponTrainedCombatTrait = TraitDef(
        id = "combat_dwarven_weapon_trained_combat_trait",
        name = "Dwarven Weapon Trained",
        category = TraitCategory.COMBAT,
        description = "You know dwarven fighting techniques.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val easyWayOrTheHardWay = TraitDef(
        id = "combat_easy_way_or_the_hard_way",
        name = "Easy Way or the Hard Way",
        category = TraitCategory.COMBAT,
        description = "Whenever you attack one of your favored enemies with a weapon that deals lethal damage and choose to deal nonlethal damage , you take only a –2 penalty on the attack roll instead of the normal –4 .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val elementalApprenticeCombat = TraitDef(
        id = "combat_elemental_apprentice_combat",
        name = "Elemental Apprentice",
        category = TraitCategory.COMBAT,
        description = "You spent your childhood in a region where the use of elemental magic is commonplace or the environment is heavily infused with elemental energies. Your time near raw elemental energies has inured you to taking damage from them.",
        source = "Pathfinder Player Companion: Elemental Master’s Handbook",
    )
    val evasiveSting = TraitDef(
        id = "combat_evasive_sting",
        name = "Evasive Sting",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 dodge bonus to AC against enemies that are both your favored enemy and at least two size categories larger than you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val excitable = TraitDef(
        id = "combat_excitable",
        name = "Excitable (Gnome)",
        category = TraitCategory.COMBAT,
        description = "You gain a +2 trait bonus on all Initiative checks.",
        source = "Pathfinder Companion: Gnomes of Golarion",
    )
    val faithSHunter = TraitDef(
        id = "combat_faith_s_hunter",
        name = "Faith’s Hunter",
        category = TraitCategory.COMBAT,
        description = "When you confirm a critical hit against a favored enemy , you may extend the duration of any divine spell affecting you by 1 round. The benefits from multiple critical hits stack. Divine spells with an instantaneous duration can’t be extended in this manner.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val fencer = TraitDef(
        id = "combat_fencer",
        name = "Fencer",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on attack of opportunity attack rolls made with daggers, swords, and similar bladed weapons.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val fighterOfTheDeadCombat = TraitDef(
        id = "combat_fighter_of_the_dead_combat",
        name = "Fighter of the Dead",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain a +1 trait bonus on attack rolls and damage rolls when making attacks of opportunity against undead . While you wield a shield, your shield bonus to AC improves by 1 against attacks of opportunity made by undead .",
        source = "Pathfinder Player Companion: Weapon Master’s Handbook",
    )
    val firebug = TraitDef(
        id = "combat_firebug",
        name = "Firebug",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain a +1 trait bonus on attack rolls made with thrown splash weapons and alchemist bombs.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val guerrillaTacticsCombat = TraitDef(
        id = "combat_guerrilla_tactics_combat",
        name = "Guerrilla Tactics (Combat)",
        category = TraitCategory.COMBAT,
        description = "You gain a +2 trait bonus on Stealth checks and Initiative checks in forests.",
    )
    val hardToKillCombat = TraitDef(
        id = "combat_hard_to_kill_combat",
        name = "Hard to Kill",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : When you are attempting a Constitution check to stabilize when dying , the penalty on the check is only half your negative hit point total instead of your full negative hit point total.",
        source = "Pathfinder Player Companion: Champions of Purity",
    )
    val helpfulCombat = TraitDef(
        id = "combat_helpful_combat",
        name = "Helpful",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : When using the aid another action, you grant your ally a +3 bonus instead of a +2 bonus.",
        source = "Pathfinder Player Companion: Champions of Purity",
    )
    val hiddenHand = TraitDef(
        id = "combat_hidden_hand",
        name = "Hidden Hand",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on Sleight of Hand checks made to conceal light weapons and a +1 trait bonus on attack rolls when making an attack with a light weapon during a surprise round.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val hillFighter = TraitDef(
        id = "combat_hill_fighter",
        name = "Hill Fighter",
        category = TraitCategory.COMBAT,
        description = "You may run or charge downhill on a steep slope (moving up to your base speed) without making an Acrobatics check to avoid stumbling but if you travel farther than this distance, the normal rules for steep slopes apply.",
    )
    val holdout = TraitDef(
        id = "combat_holdout",
        name = "Holdout",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain a +1 trait bonus to CMD against disarm and steal combat maneuvers .",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val honorableChampionCombat = TraitDef(
        id = "combat_honorable_champion_combat",
        name = "Honorable Champion",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : Once per day, if an effect would compel you to harm an ally, abandon an ally, or break your word, you can attempt a Will save at the usual DC to end the effect. If the effect normally allows a Will save at this point, you can roll twice and take the better result.",
        source = "Pathfinder Player Companion: Weapon Master’s Handbook",
    )
    val honoredFistOfTheSocietyMonkPathfinderSociety = TraitDef(
        id = "combat_honored_fist_of_the_society_monk_pathfinder_society",
        name = "Honored Fist of the Society (Monk, Society)",
        category = TraitCategory.COMBAT,
        description = "You increase your ki pool by 1 point.",
        source = "PCh:FG",
    )
    val hunterSKnack = TraitDef(
        id = "combat_hunter_s_knack",
        name = "Hunter’s Knack",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on attack rolls against your favored enemies when you make such attacks as part of a readied action.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val improvisedDefenseCombat = TraitDef(
        id = "combat_improvised_defense_combat",
        name = "Improvised Defense",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : Whenever you wield an improvised weapon, you gain a +1 shield bonus to AC. If you use the improvised weapon to attack, you lose this shield bonus until the beginning of your next turn.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val indelibleIre = TraitDef(
        id = "combat_indelible_ire",
        name = "Indelible Ire",
        category = TraitCategory.COMBAT,
        description = "Each time a critical hit is confirmed against you, you gain a +1 trait bonus on attack rolls for 1 round.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val inspiring = TraitDef(
        id = "combat_inspiring",
        name = "Inspiring",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : As a standard action , you can speak words of encouragement to grant a +1 morale bonus to an ally within 30 feet who can see and hear you. The ally can use this bonus on any d20 roll of her choice before the start of your next turn. You cannot use this trait to grant a bonus to yourself or to an ally who has already benefited from this trait within the last 24 hours.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val inspiringRush = TraitDef(
        id = "combat_inspiring_rush",
        name = "Inspiring Rush",
        category = TraitCategory.COMBAT,
        description = "Once per day when you make a charge attack, you gain a +1 trait bonus on both your attack and damage rolls, as do any allies who make a charge attack before the beginning of your next turn.",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val jungleFighter = TraitDef(
        id = "combat_jungle_fighter",
        name = "Jungle Fighter",
        category = TraitCategory.COMBAT,
        description = "Your speed may not be reduced to less than 10 feet by difficult terrain in jungles (meaning you may take a 5-foot step in difficult terrain and not provoke an attack of opportunity).",
    )
    val justLikeNew = TraitDef(
        id = "combat_just_like_new",
        name = "Just Like New",
        category = TraitCategory.COMBAT,
        description = "Your first attempt to remove the broken condition from your starting firearm and to upgrade it to a masterwork weapon costs 150 gp instead of 300 gp. In addition, when wielding a firearm that has the broken condition or is treated as if it had the broken condition, you take a –1 penalty on attack rolls made with it instead of the normal –2.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val killer = TraitDef(
        id = "combat_killer",
        name = "Killer",
        category = TraitCategory.COMBAT,
        description = "You deal an amount of additional damage equal to your weapon’s critical hit modifier when you score a successful critical hit with a weapon; this additional damage is added to the final total, and is not multiplied by the critical hit multiple itself. This extra damage is a trait bonus .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val kinGuardian = TraitDef(
        id = "combat_kin_guardian",
        name = "Kin Guardian",
        category = TraitCategory.COMBAT,
        description = "When you use the aid another action to give a member of your family a bonus to AC, increase the bonus by 2. This increase is a trait bonus (and therefore doesn’t stack with increases granted by other family members using this trait). This trait has no effect when using the aid another action to increase a family member’s next attack roll .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val largerThanLife = TraitDef(
        id = "combat_larger_than_life",
        name = "Larger Than Life",
        category = TraitCategory.COMBAT,
        description = "When you use the Intimidate skill on a creature while wielding a firearm , you are considered one size category larger than your actual size.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val magicWeaponWarriorCombat = TraitDef(
        id = "combat_magic_weapon_warrior_combat",
        name = "Magic Weapon Warrior",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : Whenever you roll a natural 20 (the die shows a “20”) on a combat maneuver check with a magic weapon, you gain a +5 trait bonus on the check.",
        source = "Pathfinder Player Companion: Weapon Master’s Handbook",
    )
    val mantisBleedingCombat = TraitDef(
        id = "combat_mantis_bleeding_combat",
        name = "Mantis Bleeding",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : Whenever you confirm a critical hit with a slashing weapon, you also deal 1 point of bleed damage.",
        source = "Pathfinder Player Companion: Weapon Master’s Handbook",
    )
    val martialPerformer = TraitDef(
        id = "combat_martial_performer",
        name = "Martial Performer",
        category = TraitCategory.COMBAT,
        description = "When you gain a monk bonus feat , you may instead take a performance feat for which you meet the prerequisites.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val mercifulScimitarCombat = TraitDef(
        id = "combat_merciful_scimitar_combat",
        name = "Merciful Scimitar",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You can deal nonlethal damage with a scimitar without taking a penalty on your attack rolls .",
        source = "Pathfinder Player Companion: Weapon Master’s Handbook",
    )
    val monkWeaponSkillCombat = TraitDef(
        id = "combat_monk_weapon_skill_combat",
        name = "Monk Weapon Skill",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain a +1 trait bonus on damage rolls with this weapon.",
        source = "Pathfinder Player Companion: Weapon Master’s Handbook",
    )
    val muscleOfTheSociety = TraitDef(
        id = "combat_muscle_of_the_society",
        name = "Muscle of the Society",
        category = TraitCategory.COMBAT,
        description = "You gain a +2 trait bonus on Strength checks made to break doors and lift portcullises, and you treat your Strength score as 2 higher for the purpose of determining your carrying capacity.",
    )
    val naturalFlyerCombatTrait = TraitDef(
        id = "combat_natural_flyer_combat_trait",
        name = "Natural Flyer",
        category = TraitCategory.COMBAT,
        description = "All your life, the sky has beckoned to you, and you have dreamed of reveling in the freedom and bliss of flight.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val natureSMimic = TraitDef(
        id = "combat_nature_s_mimic",
        name = "Nature’s Mimic",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on all Knowledge (nature) checks, and Knowledge (nature) is always a class skill for you. You can make Knowledge (nature) checks pertaining to animals that correspond to your style feats untrained.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val neverStopShooting = TraitDef(
        id = "combat_never_stop_shooting",
        name = "Never Stop Shooting",
        category = TraitCategory.COMBAT,
        description = "If your hit point total drops to 0 or lower but you are not dead , you may act as if disabled rather than dying (as if you possessed the Diehard feat). However, you can use your actions only to draw a firearm , reload a firearm , or attack with a firearm . If you have the Diehard feat, this trait also allows you to substitute your Wisdom score for your Constitution score for the purpose of determining the negative hit point total at which you die.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val noEscapeCombat = TraitDef(
        id = "combat_no_escape_combat",
        name = "No Escape",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain a +1 trait bonus on combat maneuver checks to lawfully and nonlethally restrain a creature you’ve witnessed commit a crime.",
        source = "Pathfinder Player Companion: Champions of Balance",
    )
    val ogreAvoidanceCombat = TraitDef(
        id = "combat_ogre_avoidance_combat",
        name = "Ogre Avoidance",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain a +2 trait bonus to CMD against bull rush and grapple combat maneuvers .",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val performerSSurpriseCombat = TraitDef(
        id = "combat_performer_s_surprise_combat",
        name = "Performer’s Surprise",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : Against foes denied their Dexterity bonus to AC, you gain a +1 trait bonus on damage rolls with improvised weapons, exotic weapons, and thrown weapons.",
        source = "Pathfinder Player Companion: Weapon Master’s Handbook",
    )
    val pillager = TraitDef(
        id = "combat_pillager",
        name = "Pillager",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain a +1 trait bonus on combat maneuver checks to perform disarm and steal combat maneuvers .",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val punishInsurrectionCombat = TraitDef(
        id = "combat_punish_insurrection_combat",
        name = "Punish Insurrection",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : Against members of the same organization or hierarchy who formally answer to you, you gain a +1 trait bonus on attack and damage rolls. You also gain this bonus against members who have openly defied the authority or rules of that body, provided the infraction is serious enough that their standing is now less than yours.",
        source = "Pathfinder Player Companion: Champions of Corruption",
    )
    val reactionary = TraitDef(
        id = "combat_reactionary",
        name = "Reactionary",
        category = TraitCategory.COMBAT,
        description = "You gain a +2 trait bonus on initiative checks.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
        modifiers = listOf(StatModifier(StatTarget.INITIATIVE, 2)),
    )
    val reckless = TraitDef(
        id = "combat_reckless",
        name = "Reckless",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 bonus on Acrobatics checks, and Acrobatics is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val recklessContempt = TraitDef(
        id = "combat_reckless_contempt",
        name = "Reckless Contempt",
        category = TraitCategory.COMBAT,
        description = "Whenever you provoke an attack of opportunity by firing a firearm , you gain a +1 trait bonus on the attack roll that provoked the attack of opportunity .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val resilient = TraitDef(
        id = "combat_resilient",
        name = "Resilient",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on Fortitude saves.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val resolveOfTheRejected = TraitDef(
        id = "combat_resolve_of_the_rejected",
        name = "Resolve of the Rejected",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on all saving throws against charm and compulsion effects. Also, once per day when you succeed at a saving throw against such an effect, you regain 1 grit point .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val riverFighter = TraitDef(
        id = "combat_river_fighter",
        name = "River Fighter",
        category = TraitCategory.COMBAT,
        description = "You may swim downstream or cross-current as a charge if you make your Swim DC by 5 or more.",
    )
    val rovingRangeCombat = TraitDef(
        id = "combat_roving_range_combat",
        name = "Roving Range",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : Increase the range increment of ranged weapons (but not thrown weapons) you wield by 5 feet.",
        source = "Pathfinder Player Companion: Weapon Master’s Handbook",
    )
    val savannaHunter = TraitDef(
        id = "combat_savanna_hunter",
        name = "Savanna Hunter",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on attacks of opportunity attack rolls made with a shortspear, as well as a +1 racial bonus on Constitution checks to continue running and avoid nonlethal damage from a forced march.",
    )
    val scarredDescendant = TraitDef(
        id = "combat_scarred_descendant",
        name = "Scarred Descendant",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on rolls to confirm critical hits against favored enemies of your own subtype and on Survival checks made to track such creatures.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val scarredBySpacePirates = TraitDef(
        id = "combat_scarred_by_space_pirates",
        name = "Scarred by Space Pirates",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) You gain a +1 trait bonus on attack rolls against humanoids .",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val slipperyBellflowerNetwork = TraitDef(
        id = "combat_slippery_bellflower_network",
        name = "Slippery (Flower Network)",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on Stealth checks and Stealth is a class skill for you.",
    )
    val soaringSprinter = TraitDef(
        id = "combat_soaring_sprinter",
        name = "Soaring Sprinter",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain a +2 trait bonus on Acrobatics checks to keep your balance or jump, and Acrobatics becomes a class skill for you.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val sprintGnome = TraitDef(
        id = "combat_sprint_gnome",
        name = "Sprint (Gnome)",
        category = TraitCategory.COMBAT,
        description = "If you do nothing but move in a turn (that is, if you run or use both of your actions in a round to move your speed) and you are in no armor or light armor , you may move an extra 5 feet.",
        source = "Pathfinder Companion: Gnomes of Golarion",
    )
    val startlingReport = TraitDef(
        id = "combat_startling_report",
        name = "Startling Report",
        category = TraitCategory.COMBAT,
        description = "When you shoot a firearm , you gain a +2 trait bonus on Intimidate checks for 1 round against those who heard the shot.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val steelSkin = TraitDef(
        id = "combat_steel_skin",
        name = "Steel Skin",
        category = TraitCategory.COMBAT,
        description = "You gain the ability to don or remove heavy armor in half the normal time. Additionally, you begin play with a great helm bearing the iconography of your family (this helm grants no special defensive benefits). While wearing this helm with a suit of heavy armor , you gain a +2 trait bonus on Intimidate checks.",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val strongArmSuppleWrist = TraitDef(
        id = "combat_strong_arm_supple_wrist",
        name = "Strong Arm, Supple Wrist",
        category = TraitCategory.COMBAT,
        description = "Whenever you move at least 10 feet before making an attack with a thrown weapon, you add 10 feet to the range increment of the weapon thrown. Restriction : You can only gain this benefit once per round.",
        source = "Pathfinder Companion: Qadira, Gateway to the East",
    )
    val subjectiveEquilibriumCombat = TraitDef(
        id = "combat_subjective_equilibrium_combat",
        name = "Subjective Equilibrium",
        category = TraitCategory.COMBAT,
        description = "You gain a +2 trait bonus on Wisdom checks to move on a plane with subjective directional gravity, and you gain a +10-foot enhancement bonus to your speed when “falling” on such a plane.",
        source = "Pathfinder Player Companion: Plane-Hopper’s Handbook",
    )
    val surpriseWeapon = TraitDef(
        id = "combat_surprise_weapon",
        name = "Surprise Weapon",
        category = TraitCategory.COMBAT,
        description = "You gain a +2 trait bonus on attack rolls with improvised weapons .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val swornEnemy = TraitDef(
        id = "combat_sworn_enemy",
        name = "Sworn Enemy",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : Choose a foe from the ranger’s list of favored enemies . You gain a +1 trait bonus on attacks of opportunity against the chosen foe.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val tactician = TraitDef(
        id = "combat_tactician",
        name = "Tactician",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on initiative checks. In addition, once per day when you make an attack of opportunity , you gain a +2 trait bonus on the attack roll .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val threateningDefender = TraitDef(
        id = "combat_threatening_defender",
        name = "Threatening Defender",
        category = TraitCategory.COMBAT,
        description = "When you use Combat Expertise , reduce the number you subtract from your melee attack rolls by 1.",
        source = "Pathfinder Chronicles – Cheliax: Empire of Devils",
    )
    val thunderAndFangPerformerCombat = TraitDef(
        id = "combat_thunder_and_fang_performer_combat",
        name = "Thunder and Fang Performer",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain a +2 trait bonus on Intimidate checks while wielding a two-handed melee weapon.",
        source = "Pathfinder Player Companion: Weapon Master’s Handbook",
    )
    val trackerOfTheSocietyRangerPathfinderSociety = TraitDef(
        id = "combat_tracker_of_the_society_ranger_pathfinder_society",
        name = "Tracker of the Society (Ranger, Society)",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on Initiative checks and a +2 trait bonus on Survival skill checks made while traveling through any of your favored terrains. This is in addition to any bonuses you receive from your Favored Terrain class ability.",
        source = "PCh:FG",
    )
    val unblemishedBarrel = TraitDef(
        id = "combat_unblemished_barrel",
        name = "Unblemished Barrel",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on Craft (alchemy) and Craft (weapons) checks, and it takes you only 30 minutes to remove the broken condition from a firearm .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val undergrowthSpecialistCombat = TraitDef(
        id = "combat_undergrowth_specialist_combat",
        name = "Undergrowth Specialist",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : The DCs of Acrobatics checks don’t increase for you when you’re moving through light undergrowth, and the DCs of Acrobatics checks you attempt while you’re moving through heavy undergrowth increase only by 2.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val unpredictableReactionsCombat = TraitDef(
        id = "combat_unpredictable_reactions_combat",
        name = "Unpredictable Reactions",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain a +1 trait bonus on attack rolls made during the surprise round of combat.",
        source = "Pathfinder Player Companion: Champions of Balance",
    )
    val vandalCombat = TraitDef(
        id = "combat_vandal_combat",
        name = "Vandal",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) You gain a +2 bonus on Strength checks to break objects, and when damaging an object with a weapon, natural weapon , or unarmed attack, you ignore 2 points of its hardness .",
        source = "Pathfinder Player Companion: Heroes of the Wild",
    )
    val vengeful = TraitDef(
        id = "combat_vengeful",
        name = "Vengeful",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : Whenever you strike the last creature that damaged you in the past 24 hours, you gain a +1 trait bonus on damage rolls against that creature.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val venomResistanceCombat = TraitDef(
        id = "combat_venom_resistance_combat",
        name = "Venom Resistance (Combat)",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain a +2 trait bonus on Fortitude saving throws against poison , and once per day when attempting a saving throw to resist girtablilu poison , you can roll twice and take the higher result.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val veteranOfTheSeasCombat = TraitDef(
        id = "combat_veteran_of_the_seas_combat",
        name = "Veteran of the Seas",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : You gain +1 bonus on Profession (sailor) checks, and Profession (sailor) is a class skill for you. You also gain a +1 trait bonus on weapon damage rolls against creatures with the aquatic subtype.",
        source = "Pathfinder Player Companion: Merchant’s Manifest",
    )
    val vigilantBattler = TraitDef(
        id = "combat_vigilant_battler",
        name = "Vigilant Battler",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) You gain a +1 trait bonus on all Sense Motive checks. This trait bonus increases to +2 when used to counter a feint in combat.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val volatileFuseCombat = TraitDef(
        id = "combat_volatile_fuse_combat",
        name = "Volatile Fuse",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : Whenever a firearm you wield misfires or explodes, roll a d%. On a result of 1–25, the misfire or explosion is delayed; reroll the attack with a –5 penalty (penalties from the broken condition are not applied to this reroll, and a firearm that was already broken does not explode). After the reroll is resolved, apply the effects of the misfire or explosion as normal. (If the d% roll result is 26 or higher, the misfire or explosion happens as normal.)",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val weaponOfPeaceCombat = TraitDef(
        id = "combat_weapon_of_peace_combat",
        name = "Weapon of Peace",
        category = TraitCategory.COMBAT,
        description = "Benefit(s) : When using a melee weapon that deals lethal damage to instead deal nonlethal damage , you take only a –2 attack penalty instead of –4.",
        source = "Pathfinder Player Companion: Champions of Purity",
    )
    val wittyReparteeKitharodianAcademy = TraitDef(
        id = "combat_witty_repartee_kitharodian_academy",
        name = "Witty Repartee",
        category = TraitCategory.COMBAT,
        description = "You gain a +1 trait bonus on Bluff checks and Bluff is a class skill for you. The name or some of the content on this page has been slightly edited in order for us to be in compliance with the Pathfinder Compatibility License. While the rules (mechanics) have not changed, if you prefer the original wording we may have made a copy of it on our sister website . It is built and maintained by the same collaborators who work on d20pfsrd.com. Otherwise, read on! only the names have been changed to protect the innocent!",
    )

    val all: List<TraitDef> = listOf(
        absoluteLoyalty, acceleratedDrinker, alert, ambushTraining, anatomist, armedGritCombat,
        armorExpert, axeToGrind, battlefieldDisciple, berserkerOfTheSocietyBarbarianPathfinderSociety, blackPowderBravado, blackPowderFortune,
        blackPowderInterjection, bladeOfTheSocietyRoguePathfinderSociety, blightsBaneCombat, bloodthirsty, bloodyMindedCombat, bornUnderTheStranger,
        bullied, carefulCombatantCombat, cautiousWarriorCombat, clockworkEngineerCombat, coherentRage, coldAndCalculating,
        cooperativeCombatant, courageous, crowdDodger, dedicatedDefender, defenderOfTheSocietyFighterPathfinderSociety, deftDodger,
        demonSlayerMendevCrusaders, demonSmiterCombat, dirtyFighter, disillusioned, dispelledBattler, dormantDefenseCombat,
        duelingCloakAdept, dwarvenWeaponTrainedCombatTrait, easyWayOrTheHardWay, elementalApprenticeCombat, evasiveSting, excitable,
        faithSHunter, fencer, fighterOfTheDeadCombat, firebug, guerrillaTacticsCombat, hardToKillCombat,
        helpfulCombat, hiddenHand, hillFighter, holdout, honorableChampionCombat, honoredFistOfTheSocietyMonkPathfinderSociety,
        hunterSKnack, improvisedDefenseCombat, indelibleIre, inspiring, inspiringRush, jungleFighter,
        justLikeNew, killer, kinGuardian, largerThanLife, magicWeaponWarriorCombat, mantisBleedingCombat,
        martialPerformer, mercifulScimitarCombat, monkWeaponSkillCombat, muscleOfTheSociety, naturalFlyerCombatTrait, natureSMimic,
        neverStopShooting, noEscapeCombat, ogreAvoidanceCombat, performerSSurpriseCombat, pillager, punishInsurrectionCombat,
        reactionary, reckless, recklessContempt, resilient, resolveOfTheRejected, riverFighter,
        rovingRangeCombat, savannaHunter, scarredDescendant, scarredBySpacePirates, slipperyBellflowerNetwork, soaringSprinter,
        sprintGnome, startlingReport, steelSkin, strongArmSuppleWrist, subjectiveEquilibriumCombat, surpriseWeapon,
        swornEnemy, tactician, threateningDefender, thunderAndFangPerformerCombat, trackerOfTheSocietyRangerPathfinderSociety, unblemishedBarrel,
        undergrowthSpecialistCombat, unpredictableReactionsCombat, vandalCombat, vengeful, venomResistanceCombat, veteranOfTheSeasCombat,
        vigilantBattler, volatileFuseCombat, weaponOfPeaceCombat, wittyReparteeKitharodianAcademy,
    )
}

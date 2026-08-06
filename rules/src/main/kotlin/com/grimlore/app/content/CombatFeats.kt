package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType

object CombatFeats {
    val acrobaticSpellcasterCombat = FeatDef(
        id = "combat_acrobatic_spellcaster_combat",
        name = "Acrobatic Spellcaster",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_casting"),
        ),
        benefit = "Prerequisite: Combat Casting , Skill Focus ( Acrobatics ). When you succeed at an Acrobatics check to move through a threatened square without provoking attacks of opportunity or to move through an enemy’s space, creatures denied attacks of opportunity by your Acrobatics check also cannot make attacks of opportunity against you when you cast spells for the remainder of your turn. Casting a spell within an enemy’s reach provokes attacks of opportunity even after you succeed at an Acrobatics check to move through a threatened square.",
    )
    val adderStrikeCombat = FeatDef(
        id = "combat_adder_strike_combat",
        name = "Adder Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("alchemist_poison_use"),
            Prerequisite.HasSkillRanks("craft", 1),
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Prerequisite: Poison use class feature, Craft (alchemy) 1 rank, Improved Unarmed Strike . As a swift action , you can apply one dose of contact or injury poison to two body parts that you use for unarmed strikes. You must still protect yourself against exposure to contact poisons you apply in this way. Applying poison to a weapon or single piece of ammunition is a standard action .",
    )
    val advancedArmorTrainingCombat = FeatDef(
        id = "combat_advanced_armor_training_combat",
        name = "Advanced Armor Training",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("fighter", 3),
        ),
        benefit = "Prerequisite: Armor Training class feature, fighter level 3rd. Select one advanced armor training option. This feat can be taken more than once, but at most once per 3 fighter levels.",
        stacks = true,
        selectionPoolId = FighterAdvancedTraining.ARMOR_POOL,
    )
    val advancedDefensiveCombatTrainingCombatFaction = FeatDef(
        id = "combat_advanced_defensive_combat_training_combat_faction",
        name = "Advanced Defensive Combat Training",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("defensive_combat_training"),
        ),
        benefit = "Prerequisite: Defensive Combat Training , Faction membership 10 TPA. You gain a +4 bonus to your CMD.",
    )
    val advancedWeaponTrainingCombat = FeatDef(
        id = "combat_advanced_weapon_training_combat",
        name = "Advanced Weapon Training",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("fighter", 5),
        ),
        stacks = true,
        selectionPoolId = FighterAdvancedTraining.WEAPON_POOL,
        benefit = "Prerequisite: Fighter level 5th, weapon training class feature. Select one advanced weapon training option, applying it to one fighter weapon group you have already selected with the weapon training class feature. This feat can be taken more than once, but at most once per 5 fighter levels. Fighters that have the weapon master archetype can select this feat beginning at 4th level. The benefits of a weapon master’s advanced weapon training options apply only to his selected weapon rather than all weapons in the same fighter weapon group, and he can’t select the weapon specialist advanced weapon training option. A weapon master can select this feat as a bonus feat; if he does so, it doesn’t count for the purpose of the requirement that it can be taken at most once per 5 fighter levels. If an archetype replaces a class ability with a more specific version of that ability (or one that works similarly to the replaced ability), does the archetype’s ability count as the original ability for the purpose of rules that improve the original ability? Example : The dragoon (fighter) archetype (Ultimate Combat) has an ability called “spear training,” which requires the dragoon to select “spears” as his weapon training group, and refers to his weapon training bonus (even though this bonus follows a slightly different progression than standard weapon training). Therefore, this ability counts as weapon training for abilities that improve weapon training, such as gloves of dueling (Advanced Player’s Guide), which increase the wearer’s weapon training bonus. Example : The archer (fighter) archetype gets several abilities (such as “expert archer”) which replace weapon training and do not otherwise refer to the weapon training ability. Therefore, this ability does not count as weapon training for abilities that improve weapon training (such as gloves of dueling ). This is the case even for the “expert archer,” ability which has a bonus that improves every 4 fighter levels, exactly like weapon training.",
    )
    val agileMaidenCombat = FeatDef(
        id = "combat_agile_maiden_combat",
        name = "Agile Maiden",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
        ),
        benefit = "Prerequisite: Str 13; Dex 13; Endurance or armor training class feature; proficiency with heavy armor. For the purpose of class features (such as a ranger’s combat style, a barbarian’s fast movement , or a magus’s spellcasting), you treat Gray Maiden plate as medium armor or heavy armor , whichever is more beneficial to a given ability. This does not affect the armor’s statistics, and it is still considered heavy armor for all other purposes.",
    )
    val agileManeuversCombat = FeatDef(
        id = "combat_agile_maneuvers_combat",
        name = "Agile Maneuvers",
        types = setOf(FeatType.COMBAT),
        benefit = "You add your Dexterity bonus to your base attack bonus and size bonus when determining your Combat Maneuver Bonus instead of your Strength bonus. You add your Strength bonus to your base attack bonus and size bonus when determining your Combat Maneuver Bonus .",
    )
    val alchemicalStrikeCombat = FeatDef(
        id = "combat_alchemical_strike_combat",
        name = "Alchemical Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("throw_anything"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Throw Anything , base attack bonus +6. You can throw a single alchemical item as a full-attack action, increasing the effectiveness of the alchemical agent thrown. When throwing a single alchemical item as a full-attack action, you increase the DC of any effects associated with that alchemical item by 2. When your base attack bonus reaches +11 and every 5 points of bonus thereafter, increase the saving throw DC of the alchemical item by an additional 2. This feat does not apply to an alchemist’s bombs. An alchemist can take this feat in place of an alchemist discovery. He does not need to meet its prerequisites. The alchemist uses his class level, rather than the base attack bonus granted by the alchemist class, to calculate his total base attack bonus for the purposes of determining the bonus granted by this feat.",
    )
    val allConsumingSwingCombat = FeatDef(
        id = "combat_all_consuming_swing_combat",
        name = "All-Consuming Swing",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasFeat("cleave"),
            Prerequisite.HasFeat("vital_strike"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Str 13, Power Attack , Cleave , Vital Strike , base attack bonus +8. Whenever you use Cleave or Great Cleave , you can apply the additional damage you would gain from Vital Strike , Improved Vital Strike , or Greater Vital Strike to the initial target of your attack. When you do so, the strain on your body causes you to take an amount of damage equal to the extra damage dealt by your Vital Strike feat. This self-inflicted damage is not reduced by damage reduction .",
    )
    val amateurGunslingerCombat = FeatDef(
        id = "combat_amateur_gunslinger_combat",
        name = "Amateur Gunslinger",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: You have no levels in a class that has the grit class feature. You gain a small amount of grit and the ability to perform a single 1st-level deed from the gunslinger deed class feature . If you gain levels in a class that grants the grit class feature, you can immediately trade this feat for the Extra Grit feat.",
    )
    val ambushAwarenessCombat = FeatDef(
        id = "combat_ambush_awareness_combat",
        name = "Ambush Awareness",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("alertness"),
        ),
        benefit = "Prerequisite: Alertness . If you are unable to act in the surprise round because you failed a Perception check, you can still act on your initiative count in the surprise round, but only to take the total defense action. If you are unable to act in the surprise round because you failed a Perception check, you can’t take any actions during the surprise round.",
    )
    val ambushSenseCombat = FeatDef(
        id = "combat_ambush_sense_combat",
        name = "Ambush Sense",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasClassFeature("investigator_trap_sense"),
        ),
        benefit = "Prerequisite: Int 13, trap sense class feature. You gain a bonus on Perception checks made to determine awareness for the surprise round of combat, and a dodge bonus to AC in any surprise round in which you get to act. These bonuses are equal to the bonus you gain from trap sense .",
    )
    val ambushSquadCombatTeamwork = FeatDef(
        id = "combat_ambush_squad_combat_teamwork",
        name = "Ambush Squad",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, kobold . When you’re adjacent to an ally who also has this feat at the beginning of a surprise round, and both you and that ally can act during that surprise round, you can take both a standard action and a move action during that surprise round. You can take only a standard action or a move action during a surprise round.",
    )
    val ammoDropCombat = FeatDef(
        id = "combat_ammo_drop_combat",
        name = "Ammo Drop",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("sleight_of_hand", 1),
        ),
        benefit = "Prerequisite: Sleight of Hand 1 rank, proficient with sling. You can load a sling or one end of a double sling with one hand as a swift action or move action . This does not provoke an attack of opportunity.",
    )
    val anatomicalSavantCombat = FeatDef(
        id = "combat_anatomical_savant_combat",
        name = "Anatomical Savant",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.MinBaseAttackBonus(12),
        ),
        benefit = "Prerequisite: Weapon Focus , base attack bonus +12. Choose one weapon with which you have the Weapon Focus feat. When you strike an opponent that has a chance of negating critical hits or sneak attacks , such as from the fortification armor special ability, reduce that chance by 25%. Treat creatures that are normally immune to critical hits and sneak attacks as instead having a 75% chance to negate the critical hit or sneak attack , taking only the attack’s normal damage. You can take this feat multiple times. Each time you take the feat, it applies to a different weapon.",
    )
    val ancestralEnmityCombat = FeatDef(
        id = "combat_ancestral_enmity_combat",
        name = "Ancestral Enmity",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Giant subtype. You gain a +2 bonus on melee attack rolls against dwarves and gnomes . You may select this feat twice. Its effects stack.",
    )
    val ancestralWeaponMasteryCombat = FeatDef(
        id = "combat_ancestral_weapon_mastery_combat",
        name = "Ancestral Weapon Mastery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, weapon familiarity racial trait. You’re proficient with all of your race’s racial weapons (the weapons mentioned in your race’s weapon familiarity racial trait). If you’re already proficient with any of those weapons, you instead gain Weapon Focus for one of those weapons as a bonus feat. Furthermore, if you gain Weapon Focus as a bonus feat with one of your racial weapons as a result of this feat, you can change which racial weapon your bonus Weapon Focus feat applies to by engaging in 10 minutes of practice with the new weapon.",
    )
    val animalFerocityCombat = FeatDef(
        id = "combat_animal_ferocity_combat",
        name = "Animal Ferocity",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(3),
        ),
        benefit = "Prerequisite: Base attack bonus +3, ferocity racial ability. When your hit points are reduced below 0, you can still take the full attack action [ Source ] , but you take a –5 penalty on each attack roll .",
    )
    val ankleBiterCombatGoblin = FeatDef(
        id = "combat_ankle_biter_combat_goblin",
        name = "Ankle Biter",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("escape_artist", 1),
        ),
        benefit = "Prerequisite: Goblin , Escape Artist 1 rank. If you are the target of a combat maneuver you can, as an immediate action , attempt to bite your opponent in addition to any attacks of opportunity or other consequences your opponent might incur from attacking you. This bonus natural attack does not provoke an attack of opportunity itself and deals base damage appropriate for a creature of your current size (usually 1d4 for Small creatures). If grappled or pinned , you can continue to make this additional bite attack each round as swift action on your turn. You gain a bonus on any attempt to break the grapple equal to the damage you dealt with your bite that round. You cannot make this bite attack when you are the aggressor, including if you manage to reverse a grapple or make any other attack of opportunity .",
    )
    val anticipateDodgeCombat = FeatDef(
        id = "combat_anticipate_dodge_combat",
        name = "Anticipate Dodge",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.MinBaseAttackBonus(7),
            Prerequisite.HasClassLevel("brawler", 4),
            Prerequisite.HasClassLevel("monk", 4),
        ),
        benefit = "Prerequisite: Dodge , Mobility ; base attack bonus +7, brawler level 4th, or monk level 4th. You automatically know whether a creature you can see has a dodge bonus to its AC. You gain up to a +2 bonus on attack rolls against a target that has a dodge bonus . This bonus cannot exceed the dodge bonus of the creature you attack.",
    )
    val aquaticCombatantCombat = FeatDef(
        id = "combat_aquatic_combatant_combat",
        name = "Aquatic Combatant",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("swim", 1),
        ),
        benefit = "Prerequisite: Swim 1 rank. You gain a +2 bonus on Swim checks and don’t take the usual penalties on melee attack rolls made underwater. Your slashing melee attacks and unarmed bludgeoning attacks deal full damage underwater. When you’re underwater, most of your melee attacks take a –2 penalty and deal only half damage.",
    )
    val arcSlingerCombat = FeatDef(
        id = "combat_arc_slinger_combat",
        name = "Arc Slinger",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("point_blank_shot"),
        ),
        benefit = "Prerequisite: Point-Blank Shot , proficient with sling or half ling sling staff. When using a sling or sling staff, you reduce your penalty on ranged attack rolls due to range by 2. Point-Blank Shot’s damage bonus applies within the first normal range increment of your sling (50 feet) or sling staff (80 feet).",
    )
    val archonDiversionCombat = FeatDef(
        id = "combat_archon_diversion_combat",
        name = "Archon Diversion",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_archon_style_combat_style"),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Archon Style ; Combat Expertise ; Combat Reflexes ; base attack bonus +4 or monk level 3rd. The penalty to AC for using Archon Style to grant nearby allies a bonus to AC against a single opponent decreases to –1. Once per round while using Archon Style , when you have at least one hand free or when wielding a shield, you can divert one melee weapon attack targeting an adjacent ally to yourself. After resolving the attack, the ally you protected can make an attack of opportunity against the diverted opponent. You expend no action to divert the attack, but you must be aware of it and must not be flat-footed . You must choose to divert the attack after the opponent has declared the melee attack, but before the attack roll is rolled.",
    )
    val archonJusticeCombat = FeatDef(
        id = "combat_archon_justice_combat",
        name = "Archon Justice",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_archon_diversion_combat"),
            Prerequisite.HasFeat("combat_archon_style_combat_style"),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Archon Diversion ; Archon Style ; Combat Expertise ; Combat Reflexes ; base attack bonus +8 or monk level 7th. You no longer take a penalty to AC for using Archon Style to grant nearby allies a bonus to AC, and you can activate this effect as a swift action or a move action .",
    )
    val archonStyleCombatStyle = FeatDef(
        id = "combat_archon_style_combat_style",
        name = "Archon Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.MinBaseAttackBonus(2),
        ),
        benefit = "Prerequisite: Combat Expertise ; Combat Reflexes ; base attack bonus +2 or monk level 1st. While using this style, as a move action , you can protect adjacent allies from a single opponent that you currently threaten. This grants adjacent allies a +2 dodge bonus to AC against that opponent’s next melee attack (as long as that attack comes before the beginning of your next turn), but causes you to take a –2 penalty to AC against that opponent until your next turn. The dodge bonus against the designated opponent’s attacks persists even if your allies move away from you.",
    )
    val arcingWeaponCombat = FeatDef(
        id = "combat_arcing_weapon_combat",
        name = "Arcing Weapon",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Diverse training class feature. As a standard action , you can cast a ray spell that requires a ranged touch attack and deliver the effect through your melee weapon, either through a melee attack or as a ranged attack. If you deliver this spell as a melee attack, this functions as the magus spellstrike ability.",
    )
    val armorAdeptCombat = FeatDef(
        id = "combat_armor_adept_combat",
        name = "Armor Adept",
        types = setOf(FeatType.COMBAT),
        benefit = "Choose two armor modifications (such as deflecting or jarring ). You no longer suffer the drawbacks of wearing armor with those modifications. Each type of armor modification imparts a drawback on a wearer. You can gain this feat multiple times, choosing two different armor modifications each time.",
    )
    val armorFocusCombat = FeatDef(
        id = "combat_armor_focus_combat",
        name = "Armor Focus",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, proficiency with selected armor. Select one type of armor , such as chain shirt or splint mail. The AC bonus granted by the selected armor increases by 1. You can gain this feat multiple times. Its effects do not stack. Each time you take the feat, it applies to a new type of armor. The Armor Focus feat counts as the armor training class feature for the purpose of armor mastery feat prerequisites and determines what types of armor you can use with armor mastery feats.",
    )
    val armorTrickCombat = FeatDef(
        id = "combat_armor_trick_combat",
        name = "Armor Trick",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1. You can use any armor tricks related to the chosen armor option if you meet the trick’s prerequisites and are proficient with any armor that you use as part of the trick. You can gain Armor Trick multiple times. Each time you take the feat, it applies to a new armor trick option.",
    )
    val armoredAthleteCombat = FeatDef(
        id = "combat_armored_athlete_combat",
        name = "Armored Athlete",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Light armor proficiency, medium armor proficiency, 3 ranks in any Dexterity – or Strength -based skill. Choose one Dexterity – or Strength -based skill in which you possess at least 3 ranks. When you attempt a check for the chosen skill, your armor check penalty on that check for wearing light or medium armor is reduced by 3 (to a minimum of 0). If you have 10 or more ranks in the skill, the penalty is instead reduced by 6 (to a minimum of 0). If you have armor training 2 and are proficient with heavy armor , this benefit also applies to armor check penalties for wearing heavy armor. You can gain this feat multiple times. Each time you take the feat, it applies to a new skill.",
    )
    val artfulDodgeCombat = FeatDef(
        id = "combat_artful_dodge_combat",
        name = "Artful Dodge",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
        ),
        benefit = "Prerequisite: Int 13. If you are the only character threatening an opponent, you gain a +1 dodge bonus to AC against that opponent. The Artful Dodge feat acts as the Dodge feat for the purpose of satisfying prerequisites that require Dodge .",
    )
    val artilleryTeamCombatTeamwork = FeatDef(
        id = "combat_artillery_team_combat_teamwork",
        name = "Artillery Team",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "Prerequisite: Proficiency with light crossbow , heavy crossbow , or musket ; size Small or Medium. When you’re adjacent to an ally who also has this feat, together you count as being Large for the purpose of using Large light crossbows, Large heavy crossbows, and Large muskets. Firing such a weapon this way requires your ally to support the barrel or bow of the weapon. You must be able to trace a line from your space to the target’s space in such a way that the line passes through the ally’s space. The ally doesn’t provide soft cover to your target.",
    )
    val artistryCombat = FeatDef(
        id = "combat_artistry_combat",
        name = "Artistry",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("weapon_finesse"),
            Prerequisite.MinBaseAttackBonus(2),
        ),
        benefit = "Prerequisite: Exotic Weapon Proficiency ( dueling sword ), Weapon Finesse , base attack bonus +2. Choose one of the following combat maneuvers : disarm , reposition , steal , sunder , or trip . You gain a +2 bonus when performing the selected maneuver while wielding a dueling sword . This bonus does not stack with the bonus provided by a combat maneuver feat with -improved- in its name (such as Improved Trip ). You can select this feat multiple times, choosing a different combat maneuver each time.",
    )
    val asceticFormCombat = FeatDef(
        id = "combat_ascetic_form_combat",
        name = "Ascetic Form",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_ascetic_style_combat_style"),
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Ascetic Style ; Weapon Focus with the chosen melee weapon; base attack bonus +5 or monk level 5th. You can use the chosen melee weapon with any class ability that can be used with an unarmed strike , such as an unchained monk’s style strike ability. In addition, you are treated as a monk with a level equal to your character level for the purpose of determining the number of times per day that you can use feats with uses per day that depend upon your monk level, such as the Stunning Fist or Perfect Strike feats.",
    )
    val asceticStrikeCombat = FeatDef(
        id = "combat_ascetic_strike_combat",
        name = "Ascetic Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_ascetic_form_combat"),
            Prerequisite.HasFeat("combat_ascetic_style_combat_style"),
            Prerequisite.MinBaseAttackBonus(7),
        ),
        benefit = "Prerequisite: Ascetic Form ; Ascetic Style ; Weapon Focus with the chosen weapon; base attack bonus +7 or monk level 7th. You can use the unarmed strike damage of a monk 4 levels lower than your character level (minimum 1st) instead of the base damage for the chosen weapon. Ascetic Strike functions in all other ways as the brawler’s close weapon mastery class feature.",
    )
    val asceticStyleCombatStyle = FeatDef(
        id = "combat_ascetic_style_combat_style",
        name = "Ascetic Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Weapon Focus with the chosen melee weapon; base attack bonus +1 or monk level 1st. Choose one weapon from the monk fighter weapon group . While using this style and wielding the chosen weapon, you can apply the effects of feats that have Improved Unarmed Strike as a prerequisite, as well as effects that augment an unarmed strike , as if attacks with the weapon were unarmed attacks. A 5th-level monk or character with the weapon training ( monk ) class feature can use Ascetic Style with any monk weapon, in addition to the chosen melee weapon.",
    )
    val aweInspiringSmashCombatPerformance = FeatDef(
        id = "combat_awe_inspiring_smash_combat_performance",
        name = "Awe-Inspiring Smash",
        types = setOf(FeatType.COMBAT, FeatType.PERFORMANCE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(3),
        ),
        benefit = "Prerequisite: Str 15, Power Attack , base attack bonus +3 You can apply your Strength modifier instead of your Charisma modifier to performance combat checks. Source PPC:WMH If using the optional Stamina Pool rules , the following trick may be used with this feat. Combat Trick : After successfully performing a bull rush or sunder combat maneuver , you can spend up to 5 stamina points to increase the bonus on performance combat checks that you gain from Awe-Inspiring Smash by 1 per stamina point spent.",
    )
    val awesomeBlow = FeatDef(
        id = "combat_awesome_blow",
        name = "Awesome Blow",
        types = setOf(FeatType.COMBAT, FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 25),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasFeat("improved_bull_rush"),
        ),
        benefit = "Prerequisite: Str 25, Power Attack , Improved Bull Rush , size Large or larger. As a standard action, the creature may perform an awesome blow combat maneuver. If the creature’s maneuver succeeds against a corporeal opponent smaller than itself, its opponent takes damage (typically slam damage plus Strength bonus) and is knocked flying 10 feet in a direction of the attacking creature’s choice and falls prone. The attacking creature can only push the opponent in a straight line, and the opponent can’t move closer to the attacking creature than the square it started in. If an obstacle prevents the completion of the opponent’s move, the opponent and the obstacle each take 1d6 points of damage, and the opponent is knocked prone in the space adjacent to the obstacle.",
    )
    val awesomeChargeCombat = FeatDef(
        id = "combat_awesome_charge_combat",
        name = "Awesome Charge",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 25),
            Prerequisite.HasFeat("combat_awesome_blow"),
            Prerequisite.HasFeat("improved_bull_rush"),
            Prerequisite.HasFeat("power_attack"),
        ),
        benefit = "Prerequisite: Str 25, Awesome Blow , Improved Bull Rush , Power Attack . When you hit your opponent with a charge attack, you can attempt an awesome blow combat maneuver against that opponent as a free action .",
    )
    val awesomeThrowCombat = FeatDef(
        id = "combat_awesome_throw_combat",
        name = "Awesome Throw",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 25),
            Prerequisite.HasFeat("improved_bull_rush"),
        ),
        benefit = "Prerequisite: Str 25, Throw Anything or rock throwing , Improved Bull Rush , size Large or larger. As a standard action , you can perform the awesome throw combat maneuver . You do this by making a thrown weapon attack; if you don’t have the Throw Anything feat, you must use a large, bulky, and relatively regular-shaped object with a hardness of at least 5 (such as a rock or treasure chest). If that attack hits a corporeal opponent smaller than you, the opponent takes damage and is knocked away, flying 10 feet in a straight line away from you and falling prone . If an obstacle prevents the completion of your target’s move, the target and the obstacle each take 1d6 points of damage, and the target is knocked prone in a space adjacent to the obstacle.",
    )
    val banishingCriticalCombatCritical = FeatDef(
        id = "combat_banishing_critical_combat_critical",
        name = "Banishing Critical",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("arcane_strike"), Prerequisite.HasFeat("disruptive"))),
            Prerequisite.HasSkillRanks("spellcraft", 8),
        ),
        benefit = "Prerequisite: Arcane Strike or Disruptive ; Spellcraft 8 ranks; arcane pool class feature. When you confirm a critical hit with a slashing or bludgeoning weapon, you may cast dismissal or banishment on that target as an immediate action , and the target takes a –4 penalty on its Will save to resist the spell’s effect. You must have dismissal or banishment prepared or otherwise available to cast, and using this ability casts the corresponding spell. Benefit(s) : When you confirm a critical hit against a target while using Arcane Strike or with a weapon enhanced by your arcane pool, if the target was summoned by a spell you identified using a Spellcraft check, it must succeed at a Will save (DC = 10 + 1/2 your character level + your Intelligence modifier) or be sent back to its home plane as per the dismissal spell.",
    )
    val bannerOfDoomCombat = FeatDef(
        id = "combat_banner_of_doom_combat",
        name = "Banner of Doom",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(8),
            Prerequisite.HasClassFeature("cavalier_banner"),
        ),
        benefit = "Prerequisite: Base attack bonus +8, banner class feature, tiefling . As long your banner is clearly visible, all enemies within 60 feet take a –2 penalty on saving throws against fear. This penalty does not stack with other effects that provide enemies with penalties on saving throws against fear.",
    )
    val barrageOfStylesCombatTeamwork = FeatDef(
        id = "combat_barrage_of_styles_combat_teamwork",
        name = "Barrage of Styles",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, human . You gain a cumulative +1 morale bonus (maximum +4) on combat maneuver checks for each human ally who also has this feat, is threatening the same foe, and does not share an ethnicity with you or any other ally threatening that foe.",
    )
    val barroomBrawlerCombat = FeatDef(
        id = "combat_barroom_brawler_combat",
        name = "Barroom Brawler",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Base attack bonus +4. Once per day as a move action , you can gain the benefit of a combat feat that you do not possess for 1 minute. You must otherwise meet the feat’s requirements. If you have the martial flexibility class feature, this feat instead grants you one additional use per day of that ability.",
    )
    val bashingFinishCombat = FeatDef(
        id = "combat_bashing_finish_combat",
        name = "Bashing Finish",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_shield_bash"),
            Prerequisite.HasFeat("shield_master"),
            Prerequisite.HasFeat("two_weapon_fighting"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Improved Shield Bash , Shield Master , Two-Weapon Fighting , base attack bonus +11. Whenever you score a critical hit with a melee weapon, you can make a shield bash attack against the same target using the same bonus as a free action .",
    )
    val battleCryCombat = FeatDef(
        id = "combat_battle_cry_combat",
        name = "Battle Cry",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Cha 13; base attack bonus +5 or Perform (act, oratory, or sing) 5 ranks. A number of times per day equal to your Charisma bonus, you can let out a battle cry as a swift action. When you do, allies within 30 feet who can hear you gain a +1 morale bonus on attack rolls and a +4 morale bonus on saving throws against fear. This effect lasts for 1 minute.",
    )
    val bearSBalanceCombat = FeatDef(
        id = "combat_bear_s_balance_combat",
        name = "Bear’s Balance",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("iron_will"),
            Prerequisite.HasClassFeature("barbarian_rage"),
        ),
        benefit = "Prerequisite: Iron Will , rage class feature. You gain a +2 bonus on Intimidate checks when not raging . When you fail a saving throw against a fear effect, you can choose to enter your rage rather than succumb to fear . You can not voluntarily end your rage until the fear effect expires or is ended in some other way (such as due to the death of the fear -inducing creature) or you exhaust your rounds of rage for the day. This feat has no effect if you are already raging when exposed to a fear effect.",
    )
    val beastHunterCombat = FeatDef(
        id = "combat_beast_hunter_combat",
        name = "Beast Hunter",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
            Prerequisite.HasSkillRanks("knowledge_nature", 1),
        ),
        benefit = "Prerequisite: Base attack bonus +1; Knowledge (nature) or Survival 1 rank. Pick one of the ranger’s favored terrains. You gain a +2 bonus on Survival checks to track animals native to that terrain. Additionally, against animals native to that terrain that are at least one size category larger than you, you gain a +1 dodge bonus to your AC and a +1 insight bonus on attack rolls . You can take this feat multiple times. Each time you select this feat, you can choose an additional favored terrain to gain the listed benefits in.",
    )
    val befuddlingStrikeCombat = FeatDef(
        id = "combat_befuddling_strike_combat",
        name = "Befuddling Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Dex 13, Wis 13, Improved Unarmed Strike , base attack bonus +8. Befuddling Strike forces a foe damaged by your unarmed attack to attempt a Fortitude saving throw (DC = 10 + 1/2 your character level + your Wisdom modifier), in addition to dealing damage normally. You must declare that you are using this feat before you make your attack roll —thus, a failed attack roll ruins the attempt. A defender who fails this saving throw is confused for 1d4 rounds. You can attempt to use Befuddling Strike once per day for every 4 character levels you have, but can use it no more than once per round. Constructs , incorporeal creatures, mindless creatures, plants, undead , and creatures that are immune to critical hits cannot be affected by this ability.",
    )
    val betrayalSenseCombat = FeatDef(
        id = "combat_betrayal_sense_combat",
        name = "Betrayal Sense",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasClassLevel("rogue", 3),
            Prerequisite.HasClassFeature("investigator_trap_sense"),
        ),
        benefit = "Prerequisite: Wis 13, rogue level 3rd, trap sense class feature. You gain a bonus on Perception checks to pierce another creature’s disguise and Sense Motive checks to avoid being surprised by an attack. These bonuses are equal to the bonus you gain from trap sense .",
    )
    val betrayingBlowCombat = FeatDef(
        id = "combat_betraying_blow_combat",
        name = "Betraying Blow",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_solo_maneuvers_combat"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Solo Maneuvers , base attack bonus +8. Whenever you use a melee attack to deal nonlethal damage to a creature that only you threaten, roll a Bluff check opposed by your opponent’s Sense Motive check. You deal an additional amount of nonlethal damage equal to 1/2 the difference between your Bluff check and your opponent’s Sense Motive check (minimum 0). If your opponent has an attitude of friendly or helpful toward you (including temporarily due to Intimidate checks, charm person , and similar effects), you instead deal an amount of extra nonlethal damage equal to the difference between your checks. Regardless, the amount of extra nonlethal damage you deal with this feat cannot exceed your Hit Dice .",
    )
    val bindingThrowCombat = FeatDef(
        id = "combat_binding_throw_combat",
        name = "Binding Throw",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.HasFeat("improved_trip"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_ki_throw_combat"),
        ),
        benefit = "Prerequisite: Improved Grapple , Improved Trip , Improved Unarmed Strike , Ki Throw . After you successfully use the Ki Throw feat on an opponent, you can use a swift action to attempt a grapple combat maneuver against that opponent. The grapple combat maneuver is a standard action . A monk can gain Binding Throw as a bonus feat starting at 14th level.",
    )
    val bladeBinderCombat = FeatDef(
        id = "combat_blade_binder_combat",
        name = "Blade Binder",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Base attack bonus +4, proficiency with khopesh or temple sword. You receive a +2 bonus on CMB checks made to bind an opponent’s weapon, as well as any opposed checks to maintain the bind. This bonus stacks with the +2 bonus from wielding a khopesh or temple sword. If you succeed in blade binding your opponent, your opponent becomes flat-footed until he either wrestles his blade free or drops his weapon. A monk may add Blade Binder to their bonus feat list at 6th level.",
    )
    val bladesAboveAndBelowCombatTeamwork = FeatDef(
        id = "combat_blades_above_and_below_combat_teamwork",
        name = "Blades Above And Below",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Base attack bonus +6. When you and your ally who also has this feat threaten the same enemy, you’re both considered to be flanking that enemy, regardless of your actual positioning. To gain this benefit, you and your ally must be of different size categories, and your target must be the same size category as either you or your ally.",
    )
    val blazingAuraCombatIfrit = FeatDef(
        id = "combat_blazing_aura_combat_ifrit",
        name = "Blazing Aura",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_inner_flame_combat_ifrit"),
            Prerequisite.HasFeat("combat_scorching_weapons_combat_ifrit"),
            Prerequisite.MinCharacterLevel(13),
        ),
        benefit = "Prerequisite: Inner Flame , Scorching Weapons , character level 13th, Ifrit . When you use Scorching Weapons , on your turn as a free action , you may create an aura of heat that lasts for 1 round. This aura deals 1d6 points of fire damage to any creature that begins its turn adjacent to you.",
    )
    val belierSBiteCombat = FeatDef(
        id = "combat_belier_s_bite_combat",
        name = "Bleeding Attack",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Prerequisite: Improved Unarmed Strike . When you damage an opponent with an unarmed strike, you deal an extra 1d4 bleed damage. This ability does not stack with other special abilities, attacks, or items that allow you to deal bleed damage.",
    )
    val blindedBladeStyleCombatStyle = FeatDef(
        id = "combat_blinded_blade_style_combat_style",
        name = "Blinded Blade Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.HasFeat("blind_fight"),
            Prerequisite.HasSkillRanks("perception", 5),
        ),
        benefit = "Prerequisite: Blind-Fight , Perception 5 ranks. While you are using this style, you gain a number of benefits whenever you are blinded or unable to see (including when you wear a blindfold or close your eyes). Under such circumstances, you do not take any penalties on Strength – or Dexterity -based skill checks due to blindness. In addition, you gain a +4 bonus on hearing- and smell-based Perception checks and gain the scent special ability with a range of 10 feet; if you already have scent , the range of your scent ability increases by 10 feet instead. Having this feat counts as having 10 ranks in Perception for the purpose of satisfying the prerequisites of the Improved Blind-Fight feat, as well as any feat that lists Improved Blind-Fight as a prerequisite.",
    )
    val blindedCompetenceCombat = FeatDef(
        id = "combat_blinded_competence_combat",
        name = "Blinded Competence",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_blinded_blade_style_combat_style"),
            Prerequisite.HasFeat("blind_fight"),
            Prerequisite.HasFeat("combat_improved_blind_fight_combat"),
            Prerequisite.HasSkillRanks("perception", 10),
        ),
        benefit = "Prerequisite: Blinded Blade Style , Blind-Fight , Improved Blind-Fight , Perception 10 ranks. While you are using Blinded Blade Style and you are blinded or unable to see, you do not need to succeed at Perception checks to pinpoint the location of creatures within reach of your melee weapon, or your unmodified reach if you are not wielding a melee weapon. This ability functions like blindsense , except creatures you cannot see do not gain total concealment against you. Having this feat counts as having 15 ranks in Perception for the purpose of satisfying the prerequisites of the Greater Blind-Fight feat, as well as any feat that lists Greater Blind-Fight as a prerequisite.",
    )
    val blindedMasterCombat = FeatDef(
        id = "combat_blinded_master_combat",
        name = "Blinded Master",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("blind_fight"),
            Prerequisite.HasFeat("combat_blinded_blade_style_combat_style"),
            Prerequisite.HasFeat("combat_greater_blind_fight_combat"),
            Prerequisite.HasFeat("combat_improved_blind_fight_combat"),
            Prerequisite.HasSkillRanks("perception", 15),
        ),
        benefit = "Prerequisite: Blind-Fight , Blinded Blade Precision ( Blinded Competence ?), Blinded Blade Style , Greater Blind-Fight , Improved Blind-Fight , Perception 15 ranks. While you are using Blinded Blade Style and you are blinded or unable to see, your ability to pinpoint creatures’ locations using Blinded Competence improves to function like blindsight rather than blindsense , and the range increases to 30 feet. In addition, you add half your character level to the DCs of Bluff checks to feint you in combat.",
    )
    val blindingFlashCombat = FeatDef(
        id = "combat_blinding_flash_combat",
        name = "Blinding Flash",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("combat_expertise"),
        ),
        benefit = "Prerequisite: Dex 13, Combat Expertise . As a move action , you can expertly angle the blade of your weapon or shield to reflect light into an opponent’s eyes, dazzling your foe for 1 round. This feat functions as a gaze attack, and the target must make a Fortitude save (DC 10 + 1/2 your character level + your Dex modifier) to resist the effect. This is a sight-dependent effect, and does not work on creatures that are already blinded or creatures that do not rely on sight as their primary sense. You must be wielding a weapon or shield with a polished or reflective surface in order to use this feat. You must be in an area of bright light to use this feat.",
    )
    val blindingSneakAttackCombat = FeatDef(
        id = "combat_blinding_sneak_attack_combat",
        name = "Blinding Sneak Attack",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(5),
            Prerequisite.HasClassFeature("rogue_sneak_attack"),
        ),
        benefit = "Prerequisite: Base attack bonus +5, darkness spell-like ability , sneak attack class feature, tiefling . When you successfully deal sneak attack damage to a foe while you are within an area of magical darkness, you temporarily blind your opponent for 1 round. A successful Fortitude save (DC 10 + the amount of sneak attack damage dealt) negates this effect.",
    )
    val blisteringFeintCombatIfrit = FeatDef(
        id = "combat_blistering_feint_combat_ifrit",
        name = "Blistering Feint",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_feint"),
        ),
        benefit = "Prerequisite: Combat Expertise , Improved Feint , Ifrit . You gain a +2 bonus on feint checks made while wielding a weapon that deals fire damage. Anytime you successfully feint a creature while using such a weapon, you may deal its fire damage to the enemy.",
    )
    val bloodBeakCombatTengu = FeatDef(
        id = "combat_blood_beak_combat_tengu",
        name = "Blood Beak",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Base attack bonus +5, natural weapon racial trait, tengu . Increase the damage of your beak attack to 1d6. Furthermore, when you confirm a critical hit with your beak attack, you also deal 1 point of bleed damage. The bleed effect from this feat stacks with that of the Bleeding Critical feat and similar effects, adding 1 point to your bleed damage.",
    )
    val bloodFeastCombatMonster = FeatDef(
        id = "combat_blood_feast_combat_monster",
        name = "Blood Feast",
        types = setOf(FeatType.COMBAT, FeatType.MONSTER),
        benefit = "Prerequisite: Bite attack. When you damage a living creature with your bite attack, you gain a +1 morale bonus on attack and damage rolls with your bite attack until the end of your next turn.",
    )
    val bloodSpurtCombat = FeatDef(
        id = "combat_blood_spurt_combat",
        name = "Blood Spurt",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(2),
        ),
        benefit = "Prerequisite: Base attack bonus +2, susceptibility to bleed damage. Whenever a creature adjacent to you hits you with a melee attack that deals bleed damage, that creature must succeed at a Fortitude save (DC = 10 + 1/2 your character level + your Constitution modifier) or become blinded for 1d4 rounds as your blood sprays it in the face.",
    )
    val bloodedArcaneStrikeCombat = FeatDef(
        id = "combat_blooded_arcane_strike_combat",
        name = "Blooded Arcane Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("arcane_strike"),
            Prerequisite.HasClassFeature("bloodrager_bloodrage"),
        ),
        benefit = "Prerequisite: Arcane Strike , ability to cast arcane spells, bloodrage class feature. While you are bloodraging, you don’t need to spend a swift action to use your Arcane Strike —it is always in effect. When you use this ability with Vital Strike , Improved Vital Strike , or Greater Vital Strike , the bonus on damage rolls for Arcane Strike is multiplied by the number of times (two, three, or four) you roll damage dice for one of those feats.",
    )
    val bloodyAssaultCombat = FeatDef(
        id = "combat_bloody_assault_combat",
        name = "Bloody Assault",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Str 13, Power Attack , base attack bonus +6. You can choose to take a –5 penalty on all melee attack rolls and combat maneuver checks to inflict 1d4 points of bleed damage with your weapon melee attacks, in addition to the normal damage dealt by the weapon. A creature continues to take bleed damage every round at the start of its turn. Bleed damage can be stopped by a DC 15 Heal check or through any magical healing. Bleed damage from this feat does not stack with itself. You must choose to use this feat before making the attack roll , and its effects last until your next turn (although the bleeding lasts until healed, as normal).",
    )
    val bloodyVengeanceCombat = FeatDef(
        id = "combat_bloody_vengeance_combat",
        name = "Bloody Vengeance",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, worshiper of a chaotic neutral deity. If an opponent within line of sight has damaged you within the last minute, you may study that opponent as a standard action . Thereafter, if you hit that opponent with a melee attack, you deal 1 point of bleed damage to that creature in addition to the normal damage dealt by your attack.",
    )
    val bludgeonerCombat = FeatDef(
        id = "combat_bludgeoner_combat",
        name = "Bludgeoner",
        types = setOf(FeatType.COMBAT),
        benefit = "You take no penalty on attack rolls for using a lethal bludgeoning weapon to deal nonlethal damage . You take a –4 penalty on attack rolls when using a lethal weapon to deal nonlethal damage . You cannot use a lethal weapon to deal nonlethal damage in a sneak attack . A rogue with this feat can use a lethal bludgeoning weapon to deal nonlethal damage with a sneak attack .",
    )
    val blunderingDefenseCombatHalfling = FeatDef(
        id = "combat_blundering_defense_combat_halfling",
        name = "Blundering Defense",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_cautious_fighter_combat_halfling"),
        ),
        benefit = "Prerequisite: Cautious Fighter , halfling . Whenever you fight defensively or use the total defense action, allies gain a luck bonus to AC and CMD equal to 1/2 the dodge bonus you gain from the action you are taking. Allies only gain this bonus while they are adjacent to you.",
    )
    val bodyShieldCombat = FeatDef(
        id = "combat_body_shield_combat",
        name = "Body Shield",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Dex 13, Improved Grapple , Improved Unarmed Strike , base attack bonus +6. As an immediate action while you are grappling an adjacent creature, you can make a grapple combat maneuver check against that creature to gain cover against a single attack. If you are successful and the attack misses you, that attack targets the creature you used as cover , using the same attack roll . You cannot use this feat against a creature grappling you, and the cover you gain ends after the attack you gained cover against is resolved.",
    )
    val bodyguardCombat = FeatDef(
        id = "combat_bodyguard_combat",
        name = "Bodyguard",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_reflexes"),
        ),
        benefit = "Prerequisite: Combat Reflexes . When an adjacent ally is attacked, you may use an attack of opportunity to attempt the aid another action to improve your ally’s AC . You may not use the aid another action to improve your ally’s attack roll with this attack. Aid another is a standard action .",
    )
    val bonebreakerCombat = FeatDef(
        id = "combat_bonebreaker_combat",
        name = "Bonebreaker",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_jawbreaker_combat"),
            Prerequisite.HasFeat("stunning_fist"),
            Prerequisite.HasSkillRanks("heal", 9),
        ),
        benefit = "Prerequisite: Dex 13, Improved Grapple , Improved Unarmed Strike , Jawbreaker, Stunning Fist , Heal 9 ranks. When you make a successful Stunning Fist attempt against an opponent that is grappled , helpless , or stunned , you can forgo any other Stunning Fist effect to deal 1d6 Strength or Dexterity damage to that opponent.",
    )
    val boundingHammerCombat = FeatDef(
        id = "combat_bounding_hammer_combat",
        name = "Bounding Hammer",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Proficiency with hammer, base attack bonus +6. As a standard action , you may throw a hammer at an opponent within 20 feet. If you hit (whether or not the attack damages the target), the hammer rebounds off of the creature and lands in your square. If you have the Snatch Arrows feat, you may choose to catch the hammer when it enters your square (though this does not give you the ability to immediately throw the hammer). This ability may not work against some creatures or in certain circumstances as determined by the GM; for example, your weapon does not bounce off Incorporeal creatures (unless it has the ghost touch ability), it may stick to creatures with the adhesive ability, the slowing effect of fighting underwater prevents you from using this feat, and so on. A thrown weapon drops in the square where it hits your target.",
    )
    val branchPounceCombat = FeatDef(
        id = "combat_branch_pounce_combat",
        name = "Branch Pounce",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("climb", 3),
            Prerequisite.HasSkillRanks("stealth", 3),
        ),
        benefit = "Prerequisite: Climb 3 ranks, Stealth 3 ranks. When charging a target by jumping down from above (such as when jumping out of a tree), you can soften your fall with a melee attack. If the attack at the end of your charge hits, the attack deals damage as normal and you also deal the amount of falling damage appropriate to your fall to the target (1d6 points for a 10-foot fall, 2d6 points for a 20-foot fall, and so on). This falling damage is not multiplied on a critical hit . You land in an unoccupied square of your choosing adjacent to the target, and you take falling damage as if your fall had been 10 feet shorter. You can attempt an Acrobatics check as normal to treat the fall as an additional 10 feet shorter for the purpose of determining the damage you take from the fall. If your attack misses, you land prone in a random square adjacent to the target and automatically take the full amount of falling damage.",
    )
    val breakGuardCombat = FeatDef(
        id = "combat_break_guard_combat",
        name = "Break Guard",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_disarm"),
            Prerequisite.HasFeat("two_weapon_fighting"),
        ),
        benefit = "Prerequisite: Dex 15, Int 13, Combat Expertise , Improved Disarm , Two-Weapon Fighting . While wielding two weapons, whenever you successfully use one weapon to disarm an opponent, you can spend a swift action to attack the opponent you attempted to disarm using your other weapon.",
    )
    val brokenWingGambitCombatTeamwork = FeatDef(
        id = "combat_broken_wing_gambit_combat_teamwork",
        name = "Broken Wing Gambit",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 5),
        ),
        benefit = "Prerequisite: Bluff 5 ranks. Whenever you make a melee attack and hit your opponent, you can use a free action to grant that opponent a +2 bonus on attack and damage rolls against you until the end of your next turn or until your opponent attacks you, whichever happens first. If that opponent attacks you with this bonus, it provokes attacks of opportunity from your allies who have this feat.",
    )
    val brutalCoupDeGraceCombat = FeatDef(
        id = "combat_brutal_coup_de_grace_combat",
        name = "Brutal Coup de Grace",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("dazzling_display"),
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Dazzling Display , Weapon Focus , base attack bonus +5, proficiency with the selected weapon. When you deliver a coup de grace with the selected weapon and kill the target, enemies within 30 feet of you who can see or hear you must succeed at a Will saving throw (DC = 10 + 1/2 your character level + your Charisma bonus) or become shaken . This is a mind-affecting fear effect.",
    )
    val brutalGrapplerCombatTeamwork = FeatDef(
        id = "combat_brutal_grappler_combat_teamwork",
        name = "Brutal Grappler",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "Prerequisite: Half-orc or orc. When you and an ally with this feat have grappled the same creature, you may attempt to damage the opponent on your turn (whether you were the one who first initiated the grapple or were assisting your ally in doing so). You and the ally are treated as aiding each other in the grapple (+2 bonus on your grapple combat maneuver) as long as you both decide to maintain the grapple. When multiple creatures grapple one target, the creature that first initiates the grapple is the only one that makes a check to damage a grappled opponent, with a +2 bonus for each creature that assists the grapple using the Aid Another action.",
    )
    val bruteAssaultCombat = FeatDef(
        id = "combat_brute_assault_combat",
        name = "Brute Assault",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 23),
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_brute_stomp_combat"),
            Prerequisite.HasFeat("combat_brute_style_combat_style"),
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.HasFeat("improved_overrun"),
            Prerequisite.HasFeat("improved_trip"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_vicious_stomp_combat"),
            Prerequisite.MinBaseAttackBonus(10),
        ),
        benefit = "Prerequisite: Str 23, Int 13, Brute Stomp , Brute Style , Combat Reflexes , Improved Overrun , Improved Trip , Improved Unarmed Strike , Vicious Stomp , base attack bonus +10. While using Brute Style , when you successfully perform an overrun or trip combat maneuver against an opponent that causes that opponent to fall prone , your opponent takes 1d6 points of Strength damage , and its base speed is halved until the Strength damage is healed. A successful Fortitude save (DC = 10 + your base attack bonus ) reduces the Strength damage to 1 point and negates the movement speed reduction.",
    )
    val bruteStompCombat = FeatDef(
        id = "combat_brute_stomp_combat",
        name = "Brute Stomp",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 19),
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_brute_style_combat_style"),
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.HasFeat("improved_overrun"),
            Prerequisite.HasFeat("improved_trip"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_vicious_stomp_combat"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Str 19, Int 13, Brute Style , Combat Reflexes , Improved Overrun , Improved Trip , Improved Unarmed Strike , Vicious Stomp , base attack bonus +8. While using Brute Style , when you make a full attack with a prone opponent adjacent to you that includes at least one unarmed strike , you can make an additional unarmed strike at your highest base attack bonus against that prone creature. These additional attacks don’t stack with those granted by Medusa’s Wrath, and this does not allow you to make an additional attack against a creature you tripped during your full attack. Additionally, you can use your Vicious Stomp feat against any opponent within your natural reach regardless of whether it falls prone adjacent to you.",
    )
    val bruteStyleCombatStyle = FeatDef(
        id = "combat_brute_style_combat_style",
        name = "Brute Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.HasFeat("improved_overrun"),
            Prerequisite.HasFeat("improved_trip"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_vicious_stomp_combat"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Str 15, Int 13, Combat Reflexes , Improved Overrun , Improved Trip , Improved Unarmed Strike , Vicious Stomp , base attack bonus +6. While using this style, you can use your Vicious Stomp feat against any opponent within 10 feet of you, as long as it is within your natural reach. If you don’t have the Vicious Stomp feat, you gain no benefit from this feat. The Vicious Stomp feat only works against an opponent that falls prone adjacent to you.",
    )
    val buletteChargeStyleCombatStyle = FeatDef(
        id = "combat_bulette_charge_style_combat_style",
        name = "Bulette Charge Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("improved_overrun"),
            Prerequisite.HasFeat("power_attack"),
        ),
        benefit = "Prerequisite: Str 13, Improved Overrun , Power Attack , proficiency with heavy armor. While using this style, you gain a +4 bonus feats on combat maneuver checks to overrun an opponent. Any magic ability or material that reduces your armor check penalty also reduces the bonus you gain for this style. A character with the armor training class feature can use Bulette Charge Style while wearing any type of armor with which she is proficient. Medium armor grants a +3 bonus, and light armor grants a +2 bonus.",
    )
    val buletteLeapCombat = FeatDef(
        id = "combat_bulette_leap_combat",
        name = "Bulette Leap",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.HasFeat("combat_bulette_charge_style_combat_style"),
            Prerequisite.HasFeat("improved_overrun"),
            Prerequisite.HasFeat("power_attack"),
        ),
        benefit = "Prerequisite: Str 15, Bulette Charge Style , Improved Overrun , Power Attack , proficiency with heavy armor. While using Bulette Charge Style , you gain a bonus on Acrobatics checks to jump equal to your Strength bonus. Additionally, when you perform an overrun combat maneuver , you can attempt to overrun multiple foes, but you take a cumulative –2 penalty on each successive overrun attempt in the same round. If an overrun attempt fails, you cannot make any further attempts until your next round.",
    )
    val buletteRampageCombat = FeatDef(
        id = "combat_bulette_rampage_combat",
        name = "Bulette Rampage",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.HasFeat("combat_bulette_charge_style_combat_style"),
            Prerequisite.HasFeat("combat_bulette_leap_combat"),
            Prerequisite.HasFeat("improved_overrun"),
            Prerequisite.HasFeat("power_attack"),
        ),
        benefit = "Prerequisite: Str 15, Bulette Charge Style , Bulette Leap , Improved Overrun , Power Attack , proficiency with heavy armor. While you’re using Bulette Charge Style , whenever you succeed at an overrun combat maneuver check against a foe, that foe takes an amount of damage equal to 1d8 (if your size is Medium) or 1d6 (if your size is Small) + 1/2 your armor bonus to AC + 1-1/2 times your Strength bonus.",
    )
    val bullRushStrikeCombat = FeatDef(
        id = "combat_bull_rush_strike_combat",
        name = "Bull Rush Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("improved_bull_rush"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Str 13, Improved Bull Rush , Power Attack , base attack bonus +9. Whenever you score a critical hit with a melee attack, you can push your opponent back, in addition to the normal damage dealt by the attack. If your confirmation roll exceeds your opponent’s CMD , you may push your opponent back as if from the bull rush combat maneuver . You do not need to move with the target if successful. This does not provoke an attack of opportunity . You must perform a bull rush combat maneuver to bull rush an opponent. You can only apply the effects of one of the following feats to a given critical hit : Bull Rush Strike, Disarming Strike, Repositioning Strike, Sundering Strike, or Tripping Strike. You may choose to use this feat after you make your confirmation roll.",
    )
    val bullseyeShotCombat = FeatDef(
        id = "combat_bullseye_shot_combat",
        name = "Bullseye Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("precise_shot"),
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Point-Blank Shot , Precise Shot , base attack bonus +5. You can spend a move action to steady your shot. When you do, you gain a +4 bonus on your next ranged attack roll before the end of your turn. Source PPC:WMH If using the optional Stamina Pool rules , the following trick may be used with this feat. Combat Trick : You can spend 5 stamina points to use Bullseye Shot as a swift action .",
    )
    val bullyingBlowCombatOrc = FeatDef(
        id = "combat_bullying_blow_combat_orc",
        name = "Bullying Blow",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("intimidate", 1),
        ),
        benefit = "Prerequisite: Intimidate 1 rank, orc . As a standard action , you may make a melee attack with a –2 penalty on the attack roll . If the attack damages your opponent, you may make an Intimidate check to demoralize that opponent as a free action . Intimidating an opponent is a standard action .",
    )
    val burnItDownCombatTeamwork = FeatDef(
        id = "combat_burn_it_down_combat_teamwork",
        name = "Burn It Down!",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, goblin . Whenever you make an attack with a torch , a flask of lamp oil fitted with a fuse, alchemist’s fire, or a flaming weapon, you gain a morale bonus on your damage roll equal to the number of goblin allies within 30 feet who also have this feat (maximum +4). This bonus damage is fire damage.",
    )
    val butAScratchCombat = FeatDef(
        id = "combat_but_a_scratch_combat",
        name = "But a Scratch",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasSkillRanks("bluff", 4),
        ),
        benefit = "Prerequisite: Cha 13, Bluff 4 ranks. When an opponent confirms a critical hit against you with a melee weapon, you can attempt a special Bluff check against that opponent as an immediate action .",
    )
    val callOutCombat = FeatDef(
        id = "combat_call_out_combat",
        name = "Call Out",
        types = setOf(FeatType.COMBAT),
        benefit = "Benefit(s) As a standard action , you can make an Intimidate check against a hostile target within 30 feet that can clearly see and hear you. The DC of this check is equal to 10 + your opponent’s Hit Dice + its Wisdom modifier. If the target is trained in Sense Motive , the DC is instead equal to 10 + your opponent’s Sense Motive bonus, if higher. If you succeed at this check, the target enters a duel with you. The target cannot withdraw from the duel for 1 round + 1 round for every 5 by which the check beat the DC.",
    )
    val cannyTumbleCombat = FeatDef(
        id = "combat_canny_tumble_combat",
        name = "Canny Tumble",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.HasSkillRanks("acrobatics", 5),
        ),
        benefit = "Prerequisite: Dodge , Mobility , Acrobatics 5 ranks. When you use Acrobatics to move through an opponent’s threatened area or space without provoking an attack of opportunity from that opponent, you gain a +2 circumstance bonus on your next melee attack roll against that opponent and that opponent is denied its Dexterity bonus to AC , as long as you make that attack before the start of your next turn.",
    )
    val casterSChampionCombat = FeatDef(
        id = "combat_caster_s_champion_combat",
        name = "Caster’s Champion",
        types = setOf(FeatType.COMBAT),
        benefit = "Three times per day as a swift action , when you are within 30 feet of an ally who is an arcane spellcaster, you can channel a portion of her arcane power into your weapons. For 1 round, you gain a +1 bonus on all weapon damage rolls, and your weapons are treated as magic for the purpose of overcoming damage reduction . When your base attack bonus reaches +4 and every 4 points thereafter, this bonus increases by 1, to a maximum of +5 at 16th level. This feat counts as Arcane Strike for the purposes of prerequisites.",
    )
    val catAndMouseCombat = FeatDef(
        id = "combat_cat_and_mouse_combat",
        name = "Cat and Mouse",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 5),
            Prerequisite.HasSkillRanks("sense_motive", 5),
        ),
        benefit = "Prerequisite: Bluff 5 ranks, Sense Motive 5 ranks, opportune parry and riposte deed. When you use the opportune parry and riposte deed to successfully parry an opponent’s attack, if you have your immediate action available and choose not to attempt a riposte, you gain a +1 dodge bonus to your AC and a +2 bonus on all combat maneuver checks against the opponent you successfully parried for 1 round.",
    )
    val cautiousFighterCombatHalfling = FeatDef(
        id = "combat_cautious_fighter_combat_halfling",
        name = "Cautious Fighter",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        benefit = "Prerequisite: Halfling . When fighting defensively or using total defense , your dodge bonus to AC increases by 2.",
    )
    val censoringCriticalCombatCritical = FeatDef(
        id = "combat_censoring_critical_combat_critical",
        name = "Censoring Critical",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("critical_focus"),
            Prerequisite.MinBaseAttackBonus(15),
        ),
        benefit = "Prerequisite: Critical Focus , base attack bonus +15. Whenever you score a critical hit against an opponent, the victim is unable to speak for 1d4+1 rounds. This prevents spellcasters from using spells with verbal components . A successful Fortitude saving throw reduces this muteness to 1 round. The DC of this Fortitude save is equal to 10 + your base attack bonus . You can apply the effects of only one critical feat to a given critical hit unless you have Critical Mastery .",
    )
    val chainMasteryCombat = FeatDef(
        id = "combat_chain_mastery_combat",
        name = "Chain Mastery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
        ),
        benefit = "Prerequisite: Dex 15, Exotic Weapon Proficiency ( spiked chain ). You treat a spiked chain as a one-handed martial weapon for all purposes. You can still choose to wield a spiked chain as a two-handed weapon, and if you do so, you gain a +2 bonus on combat maneuver checks to disarm or trip foes with your spiked chain .",
    )
    val dornDergarMasterCombat = FeatDef(
        id = "combat_dorn_dergar_master_combat",
        name = "Chain-flail Master",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("two_weapon_fighting"),
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Two-Weapon Fighting, base attack bonus +4, proficiency with the dwarven chain-flail. You can use a chain-flail as a one-handed weapon. When using it one-handed, changing whether it’s a normal or reach weapon is a full-round action . If you have the Darting Viper feat, changing its reach is a move action. A dwarven chain-flail requires two hands to wield.",
    )
    val chairbreakerCombat = FeatDef(
        id = "combat_chairbreaker_combat",
        name = "Chairbreaker",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("catch_off_guard"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Catch Off-Guard , base attack bonus +1. When you attack a target with an improvised weapon, you can give that weapon the broken condition to deal 1d4 points of additional damage on that attack.",
    )
    val channelingForceCombat = FeatDef(
        id = "combat_channeling_force_combat",
        name = "Channeling Force",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Ability to cast at least one force spell, channel energy class feature. A swift action , you can expend one use of channel energy to grant your weapon attacks a bonus on damage rolls equal to the number of dice of your channel energy . This extra damage is force damage. This lasts for your next three weapon attacks or until the end of combat, whichever comes first.",
    )
    val chargeThroughCombat = FeatDef(
        id = "combat_charge_through_combat",
        name = "Charge Through",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("improved_overrun"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Str 13, Improved Overrun , Power Attack , base attack bonus +1. When making a charge , you can attempt to overrun one creature in the path of the charge as a free action . If you successfully overrun that creature, you can complete the charge . If the overrun is unsuccessful, the charge ends in the space directly in front of that creature. You must have a clear path toward the target of your charge .",
    )
    val chargeOfTheRighteousCombat = FeatDef(
        id = "combat_charge_of_the_righteous_combat",
        name = "Charge of the Righteous",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, any good alignment You do not take a penalty to AC while charging undead creatures and evil outsiders . When you charge , you take a –2 penalty to AC until the start of your next turn. If using the optional Stamina Pool rules , the following trick may be used with this feat. Combat Trick : When charging any creature with an evil alignment , you can spend 2 stamina points in order to ignore the –2 penalty to AC imposed by charging.",
    )
    val chargingHurlerCombat = FeatDef(
        id = "combat_charging_hurler_combat",
        name = "Charging Hurler",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("point_blank_shot"),
        ),
        benefit = "Prerequisite: Point-Blank Shot . You can use the charge rules to make a thrown weapon attack. All the parameters of a charge apply, except that you must only move closer to your opponent, and you must end your movement within 30 feet of that opponent. If you do, you can make a single thrown weapon attack against that opponent, gaining the +2 bonus on the attack roll and taking a –2 penalty to your AC until the start of your next turn.",
    )
    val choirOfBladesCombatTeamwork = FeatDef(
        id = "combat_choir_of_blades_combat_teamwork",
        name = "Choir of Blades",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "While you’re adjacent to an ally of a race different that your own who also has this feat, you gain the following benefits. If your ally has a racial bonus on attack rolls against a particular creature type or subtype, you also gain that bonus. If your ally has ancestral arms, weapon familiarity, or any other racial trait that grants weapon proficiencies, you also gain those proficiencies.",
    )
    val chokeholdCombat = FeatDef(
        id = "combat_chokehold_combat",
        name = "Chokehold",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Improved Grapple , Improved Unarmed Strike , base attack bonus +6 or monk level 5th. While you have an opponent up to one size category larger than you grappled , you can attempt a grapple combat maneuver with a –5 penalty on the check. If you succeed, you have pinned your opponent and hold the opponent in a chokehold. When you maintain the grapple , you also maintain the chokehold. A creature in a chokehold cannot breathe or speak, and thus cannot cast spells that have a verbal component. An opponent you have in a chokehold has to hold his breath or begin suffocating . Any creature that does not breathe, is immune to bleed damage, or is immune to critical hits is immune to the effects of your chokehold. When the grapple is ended, so is the chokehold.",
    )
    val circlingMongooseCombat = FeatDef(
        id = "combat_circling_mongoose_combat",
        name = "Circling Mongoose",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.HasFeat("spring_attack"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Dex 13, Dodge , Mobility , Spring Attack , base attack bonus +6. When you are adjacent to a foe, as a full-round action , you can take a full-attack action to make melee attacks against the foe, moving 5 feet before each attack. You must move 5 feet before each melee attack you make, and can’t exceed your maximum speed, exceed your maximum number of attacks in a round, or attack any other target until the beginning of your next turn. A character without this feat is limited to only one 5-foot step during a full attack, taken before, after, or between attacks.",
    )
    val circuitousShotCombat = FeatDef(
        id = "combat_circuitous_shot_combat",
        name = "Circuitous Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 19),
            Prerequisite.HasFeat("blind_fight"),
            Prerequisite.HasFeat("improved_precise_shot"),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("precise_shot"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Dex 19, Blind-Fight , Improved Precise Shot , Point-Blank Shot , Precise Shot , base attack bonus +11. You can choose to take a –2 penalty on a ranged weapon attack to ricochet it off a stone or metal surface and resolve the attack as if it originated from the chosen ricochet point for the purpose of determining cover (but not for determining concealment ). Add the entire distance the weapon or ammunition traveled to determine range penalties for the attack. Bouncing a shot this way can potentially enable you to make ranged attacks against foes who have total cover against you by going around obstacles, but such a foe still has total concealment against your attack.",
    )
    val clamberingEscapeCombat = FeatDef(
        id = "combat_clambering_escape_combat",
        name = "Clambering Escape",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_improved_reposition_combat"),
            Prerequisite.HasClassFeature("ranger_evasion"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Reposition , evasion class feature. When you successfully use your evasion class feature to avoid taking damage from an effect that allows a Reflex saving throw, you can attempt a special reposition combat maneuver check against any one foe within reach as an immediate action . If successful, you switch positions with the target of your combat maneuver . If your foe was not initially within range of the effect that you evaded, it must save against the effect as if it had been within the area of effect.",
    )
    val clawPounceCombatCatfolk = FeatDef(
        id = "combat_claw_pounce_combat_catfolk",
        name = "Claw Pounce",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("combat_nimble_striker_combat_catfolk"),
            Prerequisite.MinBaseAttackBonus(10),
        ),
        benefit = "Prerequisite: Str 13, Dex 15, Nimble Striker , base attack bonus +10, catfolk , cat’s claws racial trait or Aspect of the Beast (claws of the beast manifestation). When you make a charge, you can make a full attack with your claws. Charging is a special full-round action that limits you to a single attack.",
    )
    val cleaveThroughCombatDwarf = FeatDef(
        id = "combat_cleave_through_combat_dwarf",
        name = "Cleave Through",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("cleave"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Str 13, Cleave , Power Attack , base attack bonus +11, dwarf . When using Cleave or Great Cleave , if your initial attack hits, you may take a single 5-foot step as a free action before making your additional attacks. If doing so places a creature within your threatened area, that creature becomes a legal target for your additional Cleave attack(s) as long as it meets all the other prerequisites. You may only make additional attacks with Cleave against creatures you threaten when you make your initial attack.",
    )
    val cleavingFinishCombat = FeatDef(
        id = "combat_cleaving_finish_combat",
        name = "Cleaving Finish",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("cleave"),
            Prerequisite.HasFeat("power_attack"),
        ),
        benefit = "Prerequisite: Str 13, Cleave , Power Attack . If you make a melee attack, and your target drops to 0 or fewer hit points as a result of your attack, you can make another melee attack using your highest base attack bonus against another opponent within reach. You can make only one extra attack per round with this feat.",
    )
    val clingingClimberCombat = FeatDef(
        id = "combat_clinging_climber_combat",
        name = "Clinging Climber",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasSkillRanks("climb", 3),
        ),
        benefit = "Prerequisite: Str 13, Climb 3 ranks. As a move action while climbing, you can cling to your climbing surface with your legs by succeeding at a Climb check with the same DC as that of climbing the surface as a move action . If successful, you can make attacks with a two-handed ranged weapon and reload ranged weapons until you resume climbing. The GM can rule that this feat doesn’t work on certain climbing surfaces.",
    )
    val cloakAndDaggerStyleCombatStyle = FeatDef(
        id = "combat_cloak_and_dagger_style_combat_style",
        name = "Cloak and Dagger Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_improved_dirty_trick_combat"),
            Prerequisite.HasFeat("vital_strike"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Dirty Trick , Vital Strike , Weapon Focus with the chosen weapon, base attack bonus +6. Choose one light melee weapon. While using this style, whenever you use the attack action to attack an opponent during a surprise round with your chosen weapon, you can attempt a dirty trick combat maneuver check against that opponent as a free action . Additionally, if an adjacent target attempts to remove a condition that you inflicted upon it with the dirty trick combat maneuver , it provokes an attack of opportunity from you. In addition to the chosen weapon, a character with the weapon training class feature can use Cloak and Dagger Style with any light melee weapon belonging to any fighter weapon group he has selected with weapon training .",
    )
    val cloakAndDaggerSubterfugeCombat = FeatDef(
        id = "combat_cloak_and_dagger_subterfuge_combat",
        name = "Cloak and Dagger Subterfuge",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_cloak_and_dagger_style_combat_style"),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_improved_dirty_trick_combat"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Int 13, Cloak and Dagger Style , Combat Expertise , Improved Dirty Trick , Weapon Focus with the chosen weapon, base attack bonus +11. While you are using Cloak and Dagger Style and wielding your chosen weapon, whenever you make an attack of opportunity against a target, you can attempt a free dirty trick combat maneuver check against the target as a free action as well. Additionally, whenever you successfully perform a dirty trick maneuver against a target, you can immediately attempt a steal combat maneuver check against the target as a free action . If you succeed, the target is unaware you have stolen an item.",
    )
    val cloakAndDaggerTacticsCombat = FeatDef(
        id = "combat_cloak_and_dagger_tactics_combat",
        name = "Cloak and Dagger Tactics",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_cloak_and_dagger_style_combat_style"),
            Prerequisite.HasFeat("combat_cloak_and_dagger_subterfuge_combat"),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_improved_dirty_trick_combat"),
            Prerequisite.HasFeat("vital_strike"),
            Prerequisite.MinBaseAttackBonus(16),
        ),
        benefit = "Prerequisite: Int 13, Cloak and Dagger Style , Cloak and Dagger Subterfuge , Combat Expertise , Improved Dirty Trick , Vital Strike , Weapon Focus with the chosen weapon, base attack bonus +16. While you are using Cloak and Dagger Style and wielding your chosen weapon, whenever you hit an opponent that is denied its Dexterity bonus to AC or that you are flanking , or make an attack using Vital Strike (or its improved or greater versions), you can attempt a dirty trick combat maneuver check against that opponent as a free action . If you succeed, the target must succeed at a Fortitude save (DC = 10 + 1/2 your base attack bonus + your Intelligence modifier) or take an additional penalty from the dirty trick selected from the following list: anchored in place and unable to move from that square, confused , exhausted , or staggered . This additional penalty lasts only 1 round, regardless of how long the dirty trick’s normal penalty lasts, and can be removed by the target with a standard action . You can only attempt one free dirty trick combat maneuver check per round using this feat.",
    )
    val closeQuartersThrowerCombat = FeatDef(
        id = "combat_close_quarters_thrower_combat",
        name = "Close-Quarters Thrower",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("dodge"),
        ),
        benefit = "Prerequisite: Dex 13, Dodge , Weapon Focus with selected thrown weapon. Choose a type of thrown weapon. You do not provoke attacks of opportunity for making ranged attacks using the selected weapon. If you are an alchemist , and you select this feat and choose alchemist bombs, you do not provoke attacks of opportunity for the process of drawing components of, creating, and throwing a bomb. Making a ranged attack provokes attacks of opportunity .",
    )
    val clovenHelmetCombatDwarf = FeatDef(
        id = "combat_cloven_helmet_combat_dwarf",
        name = "Cloven Helm",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_dented_helmet_combat_dwarf"),
            Prerequisite.HasFeat("combat_hard_headed_combat_dwarf"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Dented Helm , Hard-Headed , base attack bonus +11, dwarf . When wearing a helmet, you add +1 to your AC against critical hit confirmation rolls; this benefit stacks with Dented Helm . When you use Dented Helm to deflect a critical hit , you may apply all damage from the critical hit to your helmet before applying any damage to yourself. If you take no damage, any additional effects, such as critical feats or poison , are negated.",
    )
    val clusteredShotsCombat = FeatDef(
        id = "combat_clustered_shots_combat",
        name = "Clustered Shots",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("precise_shot"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Point-Blank Shot , Precise Shot , base attack bonus +6. When you use a full-attack action to make multiple ranged weapon attacks against the same opponent, total the damage from all hits before applying that opponent’s damage reduction . If the massive damage optional rule is being used, that rule applies if the total damage you deal with this feat is equal to or exceeds half the opponent’s full normal hit points (minimum 50 points of damage).",
    )
    val cockatriceStrikeCombat = FeatDef(
        id = "combat_cockatrice_strike_combat",
        name = "Cockatrice Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("gorgons_fist"),
            Prerequisite.HasFeat("medusas_wrath"),
            Prerequisite.MinBaseAttackBonus(14),
        ),
        benefit = "Prerequisite: Improved Unarmed Strike , Gorgon’s Fist , Medusa’s Wrath , base attack bonus +14. As a full-round action , you can make a single unarmed strike against a dazed , flat-footed , paralyzed , staggered , stunned , or unconscious foe. If that attack is a critical hit , the target is petrified unless it succeeds on a Fortitude saving throw with a DC of 10 + 1/2 your character level + your Wisdom modifier. This is a supernatural polymorph effect.",
    )
    val combatPatrolCombat = FeatDef(
        id = "combat_combat_patrol_combat",
        name = "Combat Patrol",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Combat reflexes , Mobility , base attack bonus +5. As a full-round action , you may set up a combat patrol, increasing your threatened area by 5 feet for every 5 points of your base attack bonus . Until the beginning of your next turn, you may make attacks of opportunity against any opponent in this threatened area that provokes attacks of opportunity . You may move as part of these attacks, provided your total movement before your next turn does not exceed your speed. Any movement you make provokes attacks of opportunity as normal.",
    )
    val combatStyleMasterCombat = FeatDef(
        id = "combat_combat_style_master_combat",
        name = "Combat Style Master",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Improved Unarmed Strike , two or more style feats, base attack bonus +6 or monk level 5th. You can switch your style as a free action . At the start of combat, pick one of your styles. You start the combat in that style, even in the surprise round. It takes a swift action to begin or switch your styles.",
    )
    val compoundedPainCombat = FeatDef(
        id = "combat_compounded_pain_combat",
        name = "Compounded Pain",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("mesmerist", 13),
            Prerequisite.HasClassFeature("mesmerist_painful_stare"),
        ),
        benefit = "Prerequisite: Mesmerist level 13th, painful stare class feature. You can apply the effects of two stare feats to your painful stares. You can apply the effects of only one stare feat to a given painful stare.",
    )
    val concentratedFireCombatTeamwork = FeatDef(
        id = "combat_concentrated_fire_combat_teamwork",
        name = "Concentrated Fire",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasFeat("point_blank_shot"),
        ),
        benefit = "Prerequisite: Point-Blank Shot , elf , weapon familiarity racial trait. If you and a single ally who also has this feat both ready an action to each make a ranged attack against the same opponent and choose the same condition for the readied action, when you and the ally make those attacks, each of you can use the highest of the two attack rolls for your attack roll . Furthermore, if you and your ally both hit the target, you can total the damage for both attacks before applying the target’s damage reduction or energy resistance .",
    )
    val concentratedSplashCombat = FeatDef(
        id = "combat_concentrated_splash_combat",
        name = "Concentrated Splash",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("precise_shot"), Prerequisite.HasFeat("throw_anything"))),
        ),
        benefit = "Prerequisite: Precise Shot or Throw Anything . When you deal a direct hit to a creature with a splash weapon that normally also deals splash damage, you can choose to forgo dealing splash damage.",
    )
    val consumeEssenceCombatMonster = FeatDef(
        id = "combat_consume_essence_combat_monster",
        name = "Consume Essence",
        types = setOf(FeatType.COMBAT, FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Base attack bonus +6; evil alignment ; swallow whole universal monster ability; must be of the magical beast , outsider , or undead type. When you start your turn having swallowed at least one creature, each swallowed creature must succeed at a Fortitude save (DC = 10 + 1/2 your Hit Dice + your Charisma modifier) or gain a temporary negative level . Swallowed creatures that die from these negative levels are consumed as per disintegrate . This is a death effect. If you are of the undead type, each time a swallowed creature gains a temporary negative level from this ability, you add 5 temporary hit points to the number of hit points that swallowed creatures must deal to escape, up to a maximum of 15 temporary hit points . These temporary hit points last for 10 minutes.",
    )
    val coordinatedDefenseCombatTeamwork = FeatDef(
        id = "combat_coordinated_defense_combat_teamwork",
        name = "Coordinated Defense",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "Whenever you are adjacent to an ally who also has this feat, you receive a +2 competence bonus to your Combat Maneuver Defense . This bonus increases to +4 if the creature attempting the maneuver is larger than both you and your ally.",
    )
    val coordinatedDistractionCombatTeamwork = FeatDef(
        id = "combat_coordinated_distraction_combat_teamwork",
        name = "Coordinated Distraction",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "When you and at least one ally with this feat threaten the same enemy, the enemy treats the DC to cast spells defensively as 2 higher for each threatening character with this feat. If you or your allies are incapable of taking an attack of opportunity against the target for any reason, the effects of this feat do not apply.",
    )
    val coordinatedManeuversCombatTeamwork = FeatDef(
        id = "combat_coordinated_maneuvers_combat_teamwork",
        name = "Coordinated Maneuvers",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "Whenever you are adjacent to an ally who also has this feat, you receive a +2 competence bonus on all combat maneuver checks. This bonus increases to +4 when attempting to break free from a grapple .",
    )
    val coordinatedShotCombatTeamwork = FeatDef(
        id = "combat_coordinated_shot_combat_teamwork",
        name = "Coordinated Shot",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasFeat("point_blank_shot"),
        ),
        benefit = "Prerequisite: Point-Blank Shot . If your ally with this feat is threatening an opponent and is not providing cover to that opponent against your ranged attacks, you gain a +1 bonus on ranged attacks against that opponent. If your ally with this feat is flanking that opponent with another ally (even if that other ally doesn’t have this feat), this bonus increases to +2.",
    )
    val cornugonShieldCombat = FeatDef(
        id = "combat_cornugon_shield_combat",
        name = "Cornugon Shield",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
        ),
        benefit = "Prerequisite: Dex 15, Weapon Focus ( spiked chain ). When wielding a spiked chain , you gain a +1 shield bonus to your AC . When you are fighting defensively or using the total defense action , this shield bonus increases to +2.",
    )
    val cornugonSmashCombat = FeatDef(
        id = "combat_cornugon_smash_combat",
        name = "Cornugon Smash",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasSkillRanks("intimidate", 6),
        ),
        benefit = "Prerequisite: Power Attack , Intimidate 6 ranks. When you damage an opponent with a Power Attack , you may make an immediate Intimidate check as a free action to attempt to demoralize your opponent.",
    )
    val cornugonStunCombat = FeatDef(
        id = "combat_cornugon_stun_combat",
        name = "Cornugon Stun",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("stunning_fist"),
        ),
        benefit = "Prerequisite: Stunning Fist . You may use Stunning Fist when making melee attacks with special monk weapons as well as when making unarmed attacks. You can only use Stunning Fist when making an attack with an unarmed strike.",
    )
    val cornugonTripCombat = FeatDef(
        id = "combat_cornugon_trip_combat",
        name = "Cornugon Trip",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("improved_trip"),
        ),
        benefit = "Prerequisite: Dex 15, Improved Trip , Weapon Focus ( spiked chain ). You can throw your spiked chain to make trip attacks.",
    )
    val counterReflexesCombat = FeatDef(
        id = "combat_counter_reflexes_combat",
        name = "Counter Reflexes",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_anticipate_dodge_combat"),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.MinBaseAttackBonus(9),
            Prerequisite.HasClassLevel("brawler", 6),
            Prerequisite.HasClassLevel("monk", 6),
        ),
        benefit = "Prerequisite: Anticipate Dodge , Dodge , Mobility ; base attack bonus +9, brawler level 6th, or monk level 6th. Opponents with the Mobility feat do not gain the dodge bonus granted by that feat when they provoke attacks of opportunity by moving out of or within your threatened area.",
    )
    val counterpunchCombat = FeatDef(
        id = "combat_counterpunch_combat",
        name = "Counterpunch",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 18),
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(16),
        ),
        benefit = "Prerequisite: Dex 18, Combat Reflexes , Improved Unarmed Strike , Weapon Focus ( unarmed strike ); base attack bonus +16 or brawler level 12th. Once per round, when you are fighting unarmed with both hands free and an opponent misses you with a melee attack, it provokes an attack of opportunity from you. You must use an unarmed strike for this attack of opportunity .",
    )
    val coveringDefenseCombat = FeatDef(
        id = "combat_covering_defense_combat",
        name = "Covering Defense",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("shield_focus"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Shield Focus , base attack bonus +6. When you use the total defense action while using a light, heavy, or tower shield, you can provide a cover bonus to AC against all attacks to an adjacent ally your size or smaller. This cover bonus is equal to your shield’s shield bonus and lasts until the beginning of your next turn. your shield does not provide a cover bonus to reflex saves.",
    )
    val coveringFireCombatTeamwork = FeatDef(
        id = "combat_covering_fire_combat_teamwork",
        name = "Covering Fire",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Exotic Weapon Proficiency (firearms), Weapon Focus (at least one firearm ). When you hit a foe with a firearm for which you have Weapon Focus , that creature takes a –2 penalty on attack rolls for 1 round against any other ally that also has this feat; this changes to a –4 penalty on attacks of opportunity . The penalty applied by this feat does not stack with itself. However, if both you and an ally with this feat attack the same foe, you can cover each other (since a penalty you impose with this feat doesn’t apply to attacks against you).",
    )
    val craneRiposteCombat = FeatDef(
        id = "combat_crane_riposte_combat",
        name = "Crane Riposte",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_crane_style_combat_style"),
            Prerequisite.HasFeat("combat_crane_wing_combat"),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Crane Style , Crane Wing , Dodge , Improved Unarmed Strike , base attack bonus +8 or monk level 7th. You take only a –1 penalty on attack rolls for fighting defensively.",
    )
    val craneStyleCombatStyle = FeatDef(
        id = "combat_crane_style_combat_style",
        name = "Crane Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(2),
        ),
        benefit = "Prerequisite: Dodge , Improved Unarmed Strike , base attack bonus +2 or monk level 1st. You take only a –2 penalty on attack rolls for fighting defensively. While using this style and fighting defensively or using the total defense action, you gain an additional +1 dodge bonus to your Armor Class .",
    )
    val craneWingCombat = FeatDef(
        id = "combat_crane_wing_combat",
        name = "Crane Wing",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_crane_style_combat_style"),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Crane Style , Dodge , Improved Unarmed Strike , base attack bonus +5 or monk level 5th. When fighting defensively with at least one hand free, you gain a +4 dodge bonus to AC against melee attacks. If a melee attack misses you by 4 or less, you lose this dodge bonus until the beginning of your next turn. Benefit: Once per round while using Crane Style, when you have at least one hand free and are either fighting defensively or using the total defense action, you can deflect one melee weapon attack that would normally hit you. You expend no action to deflect the attack, but you must be aware of it and not flat-footed. An attack so deflected deals no damage to you. When fighting defensively with at least one hand free, you gain a +4 dodge bonus to AC against melee attacks. If a melee attack misses you by 4 or less, you lose this dodge bonus until the beginning of your next turn. If you are using the total defense action instead, you can deflect one melee attack that would normally hit you. An attack so deflected deals no damage and has no other effect (instead treat it as a miss). You do not expend an action when using this feat, but you must be aware of the attack and not flat-footed.",
    )
    val cripplingCriticalCombat = FeatDef(
        id = "combat_crippling_critical_combat",
        name = "Crippling Critical",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("critical_focus"),
            Prerequisite.MinBaseAttackBonus(13),
        ),
        benefit = "Prerequisite: Critical Focus , base attack bonus +13. Whenever you score a critical hit against an opponent, its speed is halved for 1 minute. A successful Fortitude save reduces this duration to 1d4 rounds. The DC of this save is equal to 10 + your base attack bonus . Against creatures with multiple types of movement, you must choose which movement type to affect. A flying creature hit by this attack must make a DC 10 Fly check to remain airborne, and has its maneuverability reduced by one step. You can only apply the effects of one critical feat to a given critical hit unless you possess Critical Mastery .",
    )
    val criticalFeats = FeatDef(
        id = "combat_critical_feats",
        name = "Critical Feats",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: A minimum ability score, another feat or feats, a minimum base attack bonus , a minimum number of ranks in one or more skills, or anything else required in order to take the feat. This entry is absent if a feat has no prerequisite. A feat may have more than one prerequisite. The feat’s name also indicates what subcategory, if any, the feat belongs to, and is followed by a basic description of what the feat does. What the feat enables the character (“you” in the feat description) to do. If a character has the same feat more than once, its benefits do not stack unless indicated otherwise in the description. What a character who does not have this feat is limited to or restricted from doing. If not having the feat causes no particular drawback, this entry is absent. Additional unusual facts about the feat.",
    )
    val criticalVersatilityCombatHuman = FeatDef(
        id = "combat_critical_versatility_combat_human",
        name = "Critical Versatility",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("fighter", 11),
        ),
        benefit = "Prerequisite: Fighter level 11th, human . Once per day, you can spend 1 hour practicing maneuvers to gain one single critical feat that you meet the prerequisites for. You gain the benefits of the chosen critical feat until you choose to practice a different critical feat .",
    )
    val crossbowMasteryCombat = FeatDef(
        id = "combat_crossbow_mastery_combat",
        name = "Crossbow Mastery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("rapid_reload"),
            Prerequisite.HasFeat("rapid_shot"),
        ),
        benefit = "Prerequisite: Dex 15, Point-Blank Shot , Rapid Reload , Rapid Shot . The time required for you to reload any type of crossbow is reduced to a free action , regardless of the type of crossbow used. You can fire a crossbow as many times in a full attack action as you could attack if you were using a bow. Reloading a crossbow for the type of crossbow you chose when you took Rapid Reload no longer provokes attacks of opportunity . Starting at 6th level, a ranger with the archery combat style may select Crossbow Mastery as a combat style feat.",
    )
    val crowdControlCombatTeamwork = FeatDef(
        id = "combat_crowd_control_combat_teamwork",
        name = "Crowd Control",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(3),
        ),
        benefit = "Prerequisite: Base attack bonus +3. You gain a +2 competence bonus to your CMD when an enemy uses Acrobatics to move through a square you threaten. For each ally within your reach that also has this feat, the bonus increases by an additional 2.",
    )
    val crowdOfBulliesCombatTeamwork = FeatDef(
        id = "combat_crowd_of_bullies_combat_teamwork",
        name = "Crowd of Bullies",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "Prerequisite: Half-orc . Whenever you fail a combat maneuver check, your allies within 30 feet who also have this feat gain a +2 circumstance bonus on combat maneuver checks of the same type against the same foe for 1 round.",
    )
    val crusaderSFistCombat = FeatDef(
        id = "combat_crusader_s_fist_combat",
        name = "Crusader’s Fist",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Lay on hands class feature or touch of corruption class feature, Improved Unarmed Strike , base attack bonus +6. When you attack with an unarmed strike and hit a creature that you can harm with your lay on hands or touch of corruption feature, you can use a swift action to expend a daily use of that feature to deal its normal damage as if you had hit with the feature’s normal touch attack . This extra damage is not multiplied if you scored a critical hit .",
    )
    val crushingBlowCombat = FeatDef(
        id = "combat_crushing_blow_combat",
        name = "Crushing Blow",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("stunning_fist"),
        ),
        benefit = "Prerequisite: Improved Unarmed Strike , Stunning Fist . You can make a Stunning Fist attempt as a full-round action . If successful, instead of stunning your target, you reduce the target’s AC by an amount equal to your Wisdom modifier for 1 minute. This penalty does not stack with other penalties applied due to Crushing Blow.",
    )
    val cudgelerStyleCombatStyle = FeatDef(
        id = "combat_cudgeler_style_combat_style",
        name = "Cudgeler Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_bludgeoner_combat"),
        ),
        benefit = "Prerequisite: Bludgeoner . When you hit with a charge attack to deal nonlethal damage while using this style, your weapon deals damage as if it were one size category larger than it actually is. If you have the ability to make more than one attack on a charge, this increase applies only to your first attack.",
    )
    val cudgelerSweepCombatStyle = FeatDef(
        id = "combat_cudgeler_sweep_combat_style",
        name = "Cudgeler Sweep",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_bludgeoner_combat"),
            Prerequisite.HasFeat("combat_cudgeler_style_combat_style"),
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Bludgeoner , Cudgeler Style , base attack bonus +5 or monk level 5th. When you hit with a charge attack using the Cudgeler Style feat, you can immediately attempt a single trip combat maneuver check against the target with a +2 competence bonus as a free action . This provokes an attack of opportunity as normal for a trip combat maneuver .",
    )
    val cudgelerTakedownCombatStyle = FeatDef(
        id = "combat_cudgeler_takedown_combat_style",
        name = "Cudgeler Takedown",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_bludgeoner_combat"),
            Prerequisite.HasFeat("combat_cudgeler_style_combat_style"),
            Prerequisite.HasFeat("combat_cudgeler_sweep_combat_style"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Bludgeoner , Cudgeler Style , Cudgeler Sweep , base attack bonus +9 or monk level 9th. When you hit with a charge attack using the Cudgeler Style feat, your weapon deals damage as though it were one size category larger for 1 round or until it leaves your hand. When you successfully trip an opponent with the Cudgeler Sweep feat, your opponent must succeed at a Fortitude save (DC = 10 + your character level + your Strength modifier) or be stunned for 1 round.",
    )
    val cunningIntuitionCombat = FeatDef(
        id = "combat_cunning_intuition_combat",
        name = "Cunning Intuition",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("alertness"),
            Prerequisite.HasFeat("improved_initiative"),
            Prerequisite.HasFeat("lightning_reflexes"),
            Prerequisite.HasFeat("quick_draw"),
            Prerequisite.HasFeat("combat_ready_for_anything_combat"),
            Prerequisite.MinBaseAttackBonus(13),
            Prerequisite.HasSkillRanks("sense_motive", 13),
        ),
        benefit = "Prerequisite: Alertness , Improved Initiative , Lightning Reflexes , Quick Draw , Ready for Anything , base attack bonus +13 or rogue level 13th, Sense Motive 13 ranks. When you ready an action, you do not need to declare what action you will take, only the trigger for that action and an action type (either standard, move, swift, or free). If you choose the standard action type, you can take a move action instead when your readied action triggers.",
    )
    val danceOfChainsCombat = FeatDef(
        id = "combat_dance_of_chains_combat",
        name = "Dance of Chains",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("combat_chain_mastery_combat"),
            Prerequisite.HasFeat("weapon_finesse"),
            Prerequisite.HasSkillRanks("perform", 1),
        ),
        benefit = "Prerequisite: Dex 15, Chain Mastery , Exotic Weapon Proficiency ( spiked chain ), Weapon Finesse , Perform (dance) 1 rank. When wielding a spiked chain one-handed, you can add your Dexterity modifier instead of your Strength modifier to that weapon’s damage. The spiked chain must be one appropriate for your size. During your turn, you treat your reach with the spiked chain as 5 feet greater. You lose these benefits while fighting with multiple weapons or when using a shield (but not when using a buckler).",
    )
    val dartingViperCombat = FeatDef(
        id = "combat_darting_viper_combat",
        name = "Darting Viper",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Base attack bonus +4, proficiency with the dwarven dorn-dergar. You can change whether you’re using the dorn-dergar as a normal or reach weapon as a swift action . Changing whether a dorn-dergar is a normal or reach weapon is a move action .",
    )
    val dastardlyFinishCombat = FeatDef(
        id = "combat_dastardly_finish_combat",
        name = "Dastardly Finish",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Sneak attack +5d6. You can deliver a coup de grace to cowering or stunned targets. You can only coup de grace helpless targets.",
    )
    val dazingAssaultCombat = FeatDef(
        id = "combat_dazing_assault_combat",
        name = "Dazing Assault",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Str 13, Power Attack , base attack bonus +11. You can choose to take a –5 penalty on all melee attack rolls and combat maneuver checks to daze opponents you hit with your melee attacks for 1 round, in addition to the normal damage dealt by the attack. A successful Fortitude save negates the effect. The DC of this save is 10 + your base attack bonus . You must choose to use this feat before making the attack roll , and its effects last until your next turn.",
    )
    val dazingFistCombat = FeatDef(
        id = "combat_dazing_fist_combat",
        name = "Dazing Fist",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Dex 13, Wis 13, Improved Unarmed Strike , base attack bonus +4. You must declare that you are using this feat before you make your attack roll (thus, a failed attack roll ruins the attempt). Dazing Fist forces a foe damaged by your unarmed attack to attempt a Fortitude saving throw (DC = 10 + 1/2 your character level + your Wisdom modifier), in addition to dealing damage normally. A foe who fails this saving throw is dazed for 1 round, until just before your next turn. You can attempt to use Dazing Fist once per day for every 4 character levels you have, but no more than once per round. Constructs , incorporeal creatures, plants, undead , and creatures that are immune to critical hits cannot be affected by this ability.",
    )
    val deadhandInitiateCombat = FeatDef(
        id = "combat_deadhand_initiate_combat",
        name = "Deadhand Initiate",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 19),
            Prerequisite.HasFeat("combat_deadhand_style_combat_style"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasSkillRanks("knowledge_religion", 6),
            Prerequisite.HasClassFeature("monk_ki_pool"),
        ),
        benefit = "Prerequisite: Wis 19, Deadhand Style , Improved Unarmed Strike , Knowledge (religion) 6 ranks, ki pool class feature, nongood alignment . While using Deadhand Style , as long as you have at least 1 point in your ki pool , your bonus on saving throws against fear effects increases to +4, and the DC of Intimidate checks attempted against you increases by 8.",
    )
    val deadhandMasterCombat = FeatDef(
        id = "combat_deadhand_master_combat",
        name = "Deadhand Master",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 23),
            Prerequisite.HasFeat("combat_deadhand_initiate_combat"),
            Prerequisite.HasFeat("combat_deadhand_style_combat_style"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasSkillRanks("knowledge_religion", 14),
            Prerequisite.HasClassFeature("monk_ki_pool"),
        ),
        benefit = "Prerequisite: Wis 23, Deadhand Initiate , Deadhand Style , Improved Unarmed Strike , Knowledge (religion) 14 ranks, ki pool class feature, nongood alignment . While using Deadhand Style , when you damage a living creature with an unarmed strike , you can spend 2 points from your ki pool as a swift action to inflict 2 temporary negative levels on your enemy with no saving throw. Effects that reduce the ki cost also reduce the number of negative levels you inflict on your foe, but effects that increase the ki cost do not increase the number of negative levels you inflict. As long as the foe is affected by the temporary negative levels , you can’t recover the ki points you spent, effectively reducing the size of your ki pool . The Fortitude save DC to remove the negative levels and prevent them from becoming permanent is equal to 10 + 1/2 your Hit Dice + your Wisdom modifier. Once the negative levels become permanent or the foe removes them, you can recover your spent ki points. If the foe dies before either happens, you can recover the spent ki after 24 hours.",
    )
    val deadhandStyleCombatStyle = FeatDef(
        id = "combat_deadhand_style_combat_style",
        name = "Deadhand Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 15),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasSkillRanks("knowledge_religion", 4),
            Prerequisite.HasClassFeature("monk_ki_pool"),
        ),
        benefit = "Prerequisite: Wis 15, Improved Unarmed Strike , Knowledge (religion) 4 ranks, ki pool class feature, nongood alignment . While using this style, if you have at least 1 point in your ki pool , you gain a +2 bonus on saves against fear effects, and the DC of Intimidate checks against you increases by 4. As a swift action , you can spend 1 point from your ki pool to empower your unarmed strikes. Creatures hit with your unarmed strikes must succeed at a Will save (DC = 10 + 1/2 your character level + your Wisdom modifier) or become shaken for a number of rounds equal to your Wisdom modifier. This is a mind-affecting fear effect.",
    )
    val deadlyFinishCombat = FeatDef(
        id = "combat_deadly_finish_combat",
        name = "Deadly Finish",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Base attack bonus +11. When you hit with a melee attack and reduce your opponent to –1 or fewer hit points , you can force that opponent to succeed at a Fortitude save (DC 15 + the damage your attack dealt) or die.",
    )
    val deadlyGrapplerCombat = FeatDef(
        id = "combat_deadly_grappler_combat",
        name = "Deadly Grappler",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Prerequisite: Dex 13, Improved Grapple , Improved Unarmed Strike . You have learned to leverage a grappling creature’s weight against it. While you’re grappled , attacks you make against the grappler using armor spikes, a light or one-handed weapon, a natural weapon , or an unarmed strike deal damage as if the strike or weapon were one size category larger than it actually is.",
    )
    val deadlyStrokeCombat = FeatDef(
        id = "combat_deadly_stroke_combat",
        name = "Deadly Stroke",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("dazzling_display"),
            Prerequisite.HasFeat("greater_weapon_focus"),
            Prerequisite.HasFeat("shatter_defenses"),
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Dazzling Display , Greater Weapon Focus , Shatter Defenses , Weapon Focus , proficiency with the selected weapon, base attack bonus +11. As a standard action, make a single attack with the weapon for which you have Greater Weapon Focus against a stunned or flat-footed opponent. If you hit, you deal double the normal damage and the target takes 1 point of Constitution bleed (see Conditions). The additional damage and bleed is not multiplied on a critical hit.",
    )
    val deathRollCombat = FeatDef(
        id = "combat_death_roll_combat",
        name = "Death Roll",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Bite attack, reptilian subtype. When grappling a foe of your size or smaller, you can attempt to perform a death roll. Upon a successful grapple combat maneuver check to deal damage with your bite attack, you can immediately attempt a second grapple combat maneuver check as a free action . If successful, you knock the target prone . Upon knocking the target prone, you must either release the grapple or fall prone and maintain the grapple . This doesn’t count as a combat maneuver check to maintain the grapple , and doesn’t add any other effects (such as constrict ) beyond knocking the target prone .",
    )
    val deathFromAboveCombat = FeatDef(
        id = "combat_death_from_above_combat",
        name = "Death from Above",
        types = setOf(FeatType.COMBAT),
        benefit = "Whenever you charge an opponent from higher ground, or from above while flying, you gain a +5 bonus on attack rolls in place of the bonuses from charging and being on higher ground.",
    )
    val deathOrGloryCombat = FeatDef(
        id = "combat_death_or_glory_combat",
        name = "Death or Glory",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Str 13, Power Attack , base attack bonus +6. Against a creature of size Large or larger, you can make a single melee attack as a full-round action , gaining a +4 bonus on the attack roll , damage roll, and critical confirmation roll. You gain an additional +1 on this bonus at base attack bonus +11, +16, and +20 (for a maximum of +7 at base attack +20). After you resolve your attack, the opponent you attack can spend an immediate action to make a single melee attack against you with the same bonuses. You can combine the full-round action attack this feat allows with the benefit of Vital Strike , Improved Vital Strike , or Greater Vital Strike .",
    )
    val deathlessInitiateCombat = FeatDef(
        id = "combat_deathless_initiate_combat",
        name = "Deathless Initiate",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.MinAbilityScore(Ability.CON, 13),
            Prerequisite.HasFeat("diehard"),
            Prerequisite.HasFeat("endurance"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Str 13, Con 13, orc or half-orc , Diehard , Endurance , base attack bonus +6. You are not staggered while using the Diehard feat, but if you take a move and a standard action or a full-round action while you are at 0 or fewer hit points you take 1 point of damage. Further, while using the Diehard feat, you gain a +2 bonus on melee attacks and damage rolls.",
    )
    val deathlessMasterCombat = FeatDef(
        id = "combat_deathless_master_combat",
        name = "Deathless Master",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.MinAbilityScore(Ability.CON, 15),
            Prerequisite.HasFeat("combat_deathless_initiate_combat"),
            Prerequisite.HasFeat("diehard"),
            Prerequisite.HasFeat("endurance"),
            Prerequisite.HasFeat("general_ironhide"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Str 13, Con 15, orc or half-orc , Deathless Initiate , Diehard , Endurance , Ironhide , base attack bonus +9. When you are at 0 or fewer hit points , you do not lose 1 hit point when you take an action.",
    )
    val deathlessZealotCombat = FeatDef(
        id = "combat_deathless_zealot_combat",
        name = "Deathless Zealot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.MinAbilityScore(Ability.CON, 17),
            Prerequisite.HasFeat("combat_deathless_initiate_combat"),
            Prerequisite.HasFeat("combat_deathless_master_combat"),
            Prerequisite.HasFeat("diehard"),
            Prerequisite.HasFeat("endurance"),
            Prerequisite.HasFeat("general_ironhide"),
            Prerequisite.MinBaseAttackBonus(12),
        ),
        benefit = "Prerequisite: Str 13, Con 17, orc or half-orc , Deathless Initiate , Deathless Master , Diehard , Endurance , Ironhide , base attack bonus +12. Whenever a creature rolls to confirm a critical hit against you, it must roll twice and take the lowest result.",
    )
    val defensiveWeaponTrainingCombat = FeatDef(
        id = "combat_defensive_weapon_training_combat",
        name = "Defensive Weapon Training",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Int 13, base attack bonus +5. Choose a weapon group from the fighter’s weapon training class ability list (except natural weapons ). You gain a +2 dodge bonus on AC when an opponent attacks you using a weapon from that group. If you also have the weapon training class feature in the selected group, your dodge bonus from this feat increases to +3. You can select this feat more than once. Its effects do not stack. Each time you select this feat, it applies to a different weapon group.",
    )
    val demonHunter = FeatDef(
        id = "combat_demon_hunter",
        name = "Demon Hunter",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_planes", 6),
        ),
        benefit = "Prerequisite: Knowledge (planes) 6 ranks. You gain a +2 bonus on Knowledge (planes) checks to know the powers and abilities of demons . You gain a +2 morale bonus on all attack rolls and a +2 morale bonus on caster level checks to penetrate spell resistance made against creatures with the demon subtype you recognize as demons . Source PPC:WMH If using the optional Stamina Pool rules , the following trick may be used with this feat. Combat Trick : When you successfully identify a demon using Knowledge (planes), you can spend up to 9 stamina points to increase the morale bonus on attack rolls and caster level checks from Demon Hunter by 1 per 3 stamina points spent.",
    )
    val demonicNemesisCombat = FeatDef(
        id = "combat_demonic_nemesis_combat",
        name = "Demonic Nemesis",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_demon_hunter"),
            Prerequisite.HasSkillRanks("knowledge_planes", 6),
        ),
        benefit = "Prerequisite: Demon Hunter , Knowledge (planes) 6 ranks. When you take this feat, choose a demon lord . When fighting followers of that demon lord , including cultists or demons , you gain a +2 bonus on damage rolls and rolls to confirm critical hits against these creatures. You can take this feat more than once. Each time you do, you must choose a new demon lord .",
    )
    val demoralizingLashCombatHobgoblin = FeatDef(
        id = "combat_demoralizing_lash_combat_hobgoblin",
        name = "Demoralizing Lash",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
            Prerequisite.HasSkillRanks("intimidate", 1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, Intimidate 1 rank, Hobgoblin . To use this feat, you must use a whip (or another weapon in the flails fighter weapon group) to attack a foe demoralized by an Intimidate check. If the attack hits, you extend the duration the creature is shaken by 1 round. This feat has no effect on creatures whose shaken conditions are from sources other than Intimidate checks.",
    )
    val dentedHelmetCombatDwarf = FeatDef(
        id = "combat_dented_helmet_combat_dwarf",
        name = "Dented Helm",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_hard_headed_combat_dwarf"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Hard-Headed , base attack bonus +6, dwarf . When wearing a helmet, you add +1 to your AC against critical hit confirmation rolls. When a critical hit is confirmed against you, as an immediate action , you can apply half of the damage from the attack to your helmet rather than yourself, applying hardness as normal. If the damage destroys your helmet, any leftover damage is applied to you. After using this feat, you are staggered until the end of your next turn. You may not use this feat if your helmet has the broken condition or the attack ignores armor bonuses to AC.",
    )
    val dervishDanceCombat = FeatDef(
        id = "combat_dervish_dance_combat",
        name = "Dervish Dance",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("weapon_finesse"),
            Prerequisite.HasSkillRanks("perform", 2),
        ),
        benefit = "Prerequisite: Dexterity 13, Weapon Finesse , Perform (dance) 2 ranks, proficient with scimitar. When wielding a scimitar with one hand, you can use your Dexterity modifier instead of your Strength modifier on melee attack and damage rolls. You treat the scimitar as a one-handed piercing weapon for all feats and class abilities that require such a weapon (such as a duelist’s precise strike ability). The scimitar must be for a creature of your size. You cannot use this feat if you are carrying a weapon or shield in your off hand.",
    )
    val desperateBattler = FeatDef(
        id = "combat_desperate_battler",
        name = "Desperate Battler",
        types = setOf(FeatType.COMBAT),
        benefit = "When no ally is within 10 feet of you and you are not receiving benefits from the aid another action, you gain a +1 morale bonus on melee attack and damage rolls. Source PPC:WMH If using the optional Stamina Pool rules , the following trick may be used with this feat. Combat Trick : You can spend 2 stamina points to gain the benefits of Desperate Battler even while an ally is within 10 feet of you (but not when receiving the benefits of the aid another action).",
    )
    val desperateSwingCombatHalfling = FeatDef(
        id = "combat_desperate_swing_combat_halfling",
        name = "Desperate Swing",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_cautious_fighter_combat_halfling"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Cautious Fighter , base attack bonus +1, halfling . Once per day, you can make a single melee attack while taking the total defense action. You take a –4 penalty on attack rolls when making this attack. You also gain a +4 bonus on critical confirmation rolls made while fighting defensively or making an attack of opportunity using this feat.",
    )
    val destroyerSBlessingCombatOrcHalfOrc = FeatDef(
        id = "combat_destroyer_s_blessing_combat_orc_half_orc",
        name = "Destroyer’s Blessing",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("barbarian_rage"),
        ),
        benefit = "Prerequisite: Half-orc or orc , rage class feature. When you are raging and you succeed at a sunder combat maneuver , you regain 1 round of rage . If the sunder attempt causes the object to gain the broken condition, you heal 1 hit point. You can only gain these benefits once per round.",
    )
    val destructivePersuasionCombat = FeatDef(
        id = "combat_destructive_persuasion_combat",
        name = "Destructive Persuasion",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasSkillRanks("intimidate", 1),
        ),
        benefit = "Prerequisite: Str 13, Power Attack , Intimidate 1 rank. As a standard action , you can attempt to smash an unattended inanimate object while attempting an Intimidate check (see Smashing an Object). If you break the object, you gain a bonus to the Intimidate check equal to half its hardness (minimum +1). If you destroy the object, the bonus is equal to its hardness (minimum +1). Creatures intimidated by this feat cannot be affected by it again for 24 hours.",
    )
    val devastatingStrikeCombat = FeatDef(
        id = "combat_devastating_strike_combat",
        name = "Devastating Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("vital_strike"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Vital Strike , base attack bonus +9. Whenever you use Vital Strike , Improved Vital Strike , or Greater Vital Strike , you gain a +2 bonus on each extra weapon damage dice roll those feats grant (+6 maximum). This bonus damage is multiplied on a critical hit .",
    )
    val dimensionalAwarenessCombat = FeatDef(
        id = "combat_dimensional_awareness_combat",
        name = "Dimensional Awareness",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("arcane_strike"), Prerequisite.HasFeat("disruptive"))),
            Prerequisite.HasFeat("combat_banishing_critical_combat_critical"),
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.HasSkillRanks("spellcraft", 8),
        ),
        benefit = "Prerequisite: Arcane Strike or Disruptive ; Banishing Critical ; Combat Reflexes ; Spellcraft 8 ranks; arcane pool class feature. If a summoned or called creature materializes in a space you threaten, you can make an attack of opportunity against that creature before it acts, gaining a +2 circumstance bonus on the attack roll if you successfully identified the spell used to summon or call that creature. A summoned or called creature appears instantly when the spell used to conjure it is completed, allowing for no attack of opportunity against the creature.",
    )
    val dimensionalDisruptionCombat = FeatDef(
        id = "combat_dimensional_disruption_combat",
        name = "Dimensional Disruption",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("arcane_strike"), Prerequisite.HasFeat("disruptive"))),
            Prerequisite.HasFeat("combat_banishing_critical_combat_critical"),
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.HasFeat("combat_dimensional_awareness_combat"),
            Prerequisite.HasSkillRanks("spellcraft", 8),
        ),
        benefit = "Prerequisite: Arcane Strike or Disruptive ; Banishing Critical ; Combat Reflexes ; Dimensional Awareness ; Spellcraft 8 ranks; arcane pool class feature. When you use Dimensional Awareness to make an attack of opportunity against a creature being summoned or called into a square you threaten, you can additionally use an immediate action to attempt to send the creature back to its home plane. Attempt a Spellcraft check (DC = 15 + the creature’s CR [minimum 1] + the spell level of the spell that summoned the creature). If you succeed, the creature does not get to act and is immediately sent back to its home plane. A summoning or calling spell can be disrupted only by a failed concentration check or by countering the spell.",
    )
    val directedDisarmCombat = FeatDef(
        id = "combat_directed_disarm_combat",
        name = "Directed Disarm",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("greater_disarm"),
            Prerequisite.HasFeat("improved_disarm"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Greater Disarm , Improved Disarm , base attack bonus +11. Whenever you successfully use a combat maneuver to disarm an opponent, the disarmed weapon lands up to 15 feet away from its wielder, in the direction you choose. Alternatively, you can make a ranged attack as an immediate action with the disarmed weapon against another opponent, as long as the disarmed weapon is a light or one-handed weapon. If the weapon is not a thrown weapon, you take a –4 penalty on the attack roll . You take a –4 penalty on your attack roll if you do not have a free hand.",
    )
    val dirtyTrickMasterCombat = FeatDef(
        id = "combat_dirty_trick_master_combat",
        name = "Dirty Trick Master",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_greater_dirty_trick_combat"),
            Prerequisite.HasFeat("combat_improved_dirty_trick_combat"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Greater Dirty Trick , Improved Dirty Trick , base attack bonus +11. Whenever you successfully perform a dirty trick combat maneuver against an opponent who is still affected by a condition inflicted by a previous dirty trick (whether your own or another creature’s), you can cause the condition to worsen. In addition to increasing the duration of the condition as normal, you cause an opponent who is dazzled to become dazed , entangled to become pinned , shaken to become frightened , and sickened to become nauseated . This worsened condition replaces the previous dirty trick condition, and lasts for the duration of the dirty trick (including any rounds remaining from the previous dirty trick condition) or until the opponent uses a standard action to remove the condition (whichever comes first).",
    )
    val disarmingStrikeCombat = FeatDef(
        id = "combat_disarming_strike_combat",
        name = "Disarming Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_disarm"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Disarm , base attack bonus +9. Whenever you score a critical hit with a melee attack, you can disarm your opponent, in addition to the normal damage dealt by the attack. If your confirmation roll exceeds your opponent’s CMD , you may disarm your opponent as if from the disarm combat maneuver . This does not provoke an attack of opportunity . You must perform a disarm combat maneuver to disarm an opponent. You can only apply the effects of one of the following feats to a given critical hit : Bull Rush Strike, Disarming Strike, Repositioning Strike, Sundering Strike, or Tripping Strike. You may choose to use this feat after you make your confirmation roll.",
    )
    val disconcertingStareCombatStare = FeatDef(
        id = "combat_disconcerting_stare_combat_stare",
        name = "Disconcerting Stare",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("mesmerist", 5),
            Prerequisite.HasClassFeature("mesmerist_painful_stare"),
        ),
        benefit = "Prerequisite: Mesmerist level 5th, painful stare class feature. When you trigger your painful stare, the target must succeed at a Will save (DC = 10 + 1/2 your mesmerist level + your Charisma modifier) or take a –6 penalty on Disable Device and Perception checks and a –2 penalty on Reflex saves for the next minute. If the target has the trap finding or trap sense class ability and fails this save, the target also loses the benefit of that ability (or abilities) for 1 minute.",
    )
    val disengagingFeintCombat = FeatDef(
        id = "combat_disengaging_feint_combat",
        name = "Disengaging Feint",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_feint"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Feint . As a standard action , use Bluff to feint against an opponent. Instead of denying that opponent his Dexterity bonus to AC, a successful feint allows you to move up to your speed without provoking an attack of opportunity from the opponent you feinted for leaving the square you start in.",
    )
    val disengagingFlourishCombat = FeatDef(
        id = "combat_disengaging_flourish_combat",
        name = "Disengaging Flourish",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_disengaging_feint_combat"),
            Prerequisite.HasFeat("improved_feint"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Disengaging Feint , Improved Feint . As a standard action , make a Bluff check against each opponent that currently threatens you. If you succeed against at least one opponent, you can move up to your speed. This movement does not provoke attacks of opportunity from any opponent you succeeded at feinting against.",
    )
    val disengagingShotCombat = FeatDef(
        id = "combat_disengaging_shot_combat",
        name = "Disengaging Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_disengaging_feint_combat"),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("improved_feint"),
            Prerequisite.HasFeat("mobility"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Disengaging Feint , Dodge , Improved Feint , Mobility . Whenever you use Disengaging Feint or Disengaging Flourish , you can make a single melee attack against one opponent you succeeded at feinting against. That opponent is denied his Dexterity bonus to AC against this attack.",
    )
    val dishearteningDisplayCombat = FeatDef(
        id = "combat_disheartening_display_combat",
        name = "Disheartening Display",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("dazzling_display"),
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Dazzling Display , Weapon Focus , base attack bonus +6, proficiency with chosen weapon. When you successfully use Dazzling Display against any shaken , frightened , or panicked opponents, their fear increases by one step. An already panicked creature demoralized by this feat cowers. Once affected by this feat, a creature cannot be affected by it again (by you or anyone else) for 24 hours.",
    )
    val disorientingBlowCombat = FeatDef(
        id = "combat_disorienting_blow_combat",
        name = "Disorienting Blow",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("stunning_fist"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Stunning Fist , base attack bonus +11. You must choose to use this ability before making an attack roll with your Stunning Fist , and this effect replaces other effects or conditions that would be caused by Stunning Fist . If you successfully hit your opponent and it fails its Fortitude save, it becomes confused for 1 round. Additional disorienting blows to the confused target add to the duration of its confusion. This feat is otherwise subject to all of the limits and conditions of Stunning Fist .",
    )
    val disruptingFistCombat = FeatDef(
        id = "combat_disrupting_fist_combat",
        name = "Disrupting Fist",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("channel_smite"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Channel Smite , Improved Unarmed Strike , base attack bonus +9, channel positive energy 4d6. On a confirmed critical hit using an unarmed strike against an undead creature, you can expend two uses of your channel energy ability as a swift action to destroy that undead creature. The undead creature can negate this effect with a successful Will saving throw (DC = 10 + your base attack bonus ).",
    )
    val disruptingShotCombat = FeatDef(
        id = "combat_disrupting_shot_combat",
        name = "Disrupting Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasClassLevel("fighter", 6),
        ),
        benefit = "Prerequisite: Dex 13, Point-Blank Shot, fighter level 6th. If you ready an action to shoot an opponent casting a spell within 30 feet and successfully hit that opponent with a ranged attack, the concentration DC to successfully cast the spell is increased by +4.",
    )
    val distanceThrowerCombat = FeatDef(
        id = "combat_distance_thrower_combat",
        name = "Distance Thrower",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
        ),
        benefit = "Prerequisite: Str 13. With a thrown weapon, you reduce your penalty on ranged attack rolls due to range by 2.",
    )
    val distractingChargeCombatTeamwork = FeatDef(
        id = "combat_distracting_charge_combat_teamwork",
        name = "Distracting Charge",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "When your ally with this feat uses the charge action and hits, you gain a +2 bonus on your next attack roll against the target of that charge . This bonus must be used before your ally’s next turn, or it is lost.",
    )
    val divaAdvanceCombat = FeatDef(
        id = "combat_diva_advance_combat",
        name = "Diva Advance",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 17),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_diva_strike_combat"),
            Prerequisite.HasFeat("combat_diva_style_combat_style"),
            Prerequisite.HasFeat("improved_feint"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Cha 17, Combat Expertise , Diva Strike , Diva Style , Improved Feint , base attack bonus +11 or bard level 11th. While using Diva Style, you do not provoke attacks of opportunity from creatures you have successfully feinted against. Additionally, you can feint against a creature using Diva Style from up to 30 feet away.",
    )
    val divaStrikeCombat = FeatDef(
        id = "combat_diva_strike_combat",
        name = "Diva Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 15),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_diva_style_combat_style"),
            Prerequisite.HasFeat("improved_feint"),
            Prerequisite.MinBaseAttackBonus(7),
        ),
        benefit = "Prerequisite: Cha 15, Combat Expertise , Diva Style , Improved Feint , base attack bonus +7 or bard level 7th. While using Diva Style, the first time you hit with a melee weapon in a round, you deal an additional amount of damage equal to your Charisma modifier to a target that is denied its Dexterity bonus to AC. This damage is precision-based, and is not multiplied on a critical hit .",
    )
    val divaStyleCombatStyle = FeatDef(
        id = "combat_diva_style_combat_style",
        name = "Diva Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Cha 13; base attack bonus +1 or bard level 1st. While using this style, you can use any Perform skill in place of Bluff to feint in combat. You can attempt a Perform check to feint as a move action when you begin a bardic performance .",
    )
    val divertHarmCombat = FeatDef(
        id = "combat_divert_harm_combat",
        name = "Divert Harm",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.MinBaseAttackBonus(6),
            Prerequisite.HasClassFeature("ranger_evasion"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , base attack bonus +6, evasion class feature. Whenever you are the target of an area-of-effect attack that normally deals half damage on a successful Reflex save (such as a fireball spell or dragon’s breath weapon), you may, as an immediate action , wrestle an adjacent foe into harm’s way. This does not alter the position of you or your opponent, but your opponent must attempt a Reflex save against the attack in your place. If your opponent fails, it takes half damage from the attack and you take none; if it succeeds, it takes no damage and you take damage as normal as though you’d failed your saving throw (though this damage is still reduced by abilities such as improved evasion ). This feat works even if the opponent was already in the affected area of the attack (so it is possible that an unlucky opponent could take as much as 1-1/2 times the damage normally possible from the attack). You can use this ability only on a foe within one size category of yourself.",
    )
    val divineAssaultCombat = FeatDef(
        id = "combat_divine_assault_combat",
        name = "Divine Assault",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 1),
            Prerequisite.HasSkillRanks("knowledge_religion", 1),
        ),
        benefit = "Prerequisite: Bluff 1 rank, Knowledge (religion) 1 rank, Pure Legion Recruit trait. You gain a +2 bonus on saving throws against divine spells and effects and abilities from outsiders . If you must attempt a saving throw against a divine spell, you gain a +1 bonus on attack rolls against the creature that cast the spell.",
    )
    val divineFightingTechniqueCombat = FeatDef(
        id = "combat_divine_fighting_technique_combat",
        name = "Divine Fighting Technique",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Must worship a single patron deity that has an established divine fighting technique. Select a deity. You can use that deity’s fighting technique and receive any benefit for which you qualify, as described in the Divine Fighting Techniques section below. Initial Benefit(s) : You can attempt a ranged steal combat maneuver check with a crossbow, using your Dexterity modifier in place of your Strength modifier to calculate your Combat Maneuver Bonus . If you succeed, the stolen item is knocked away by the bolt; if the bolt can pierce any part of the item and the item weighs 2 pounds or less, the bolt continues past the creature and carries the item up to one range increment away, pinning it to whatever surface it lands on. Advanced Prerequisite(s) : Rapid Reload , base attack bonus +10. Advanced Benefit(s) : When fighting a foe adjacent to a firm surface, you can attempt a ranged dirty trick combat maneuver check with a crossbow, using your Dexterity modifier in place of your Strength modifier to calculate your Combat Maneuver Bonus . If you succeed, your bolt pins the target’s clothing (or feathers, hide, or the like) to the surface, preventing the target from leaving that space until it breaks free by destroying the bolt or removing it with a successful Strength check (DC = the result of your combat maneuver check to pin it). Optional Replacement : A chaotic neutral rogue or slayer who worships such a god can replace one talent with the following initial benefit. Initial Benefit(s) : You can apply poison (your choice) to a whip as a move action . You do not risk poisoning yourself when applying poison to a whip . A whip you wield can deliver contact poison upon a successful combat maneuver check as well as upon a successful attack roll , regardless of whether you deal damage. Advanced Prerequisite(s) : Whip Mastery , base attack bonus +10. Optional Replacement : A chaotic neutral rogue or slayer who worships such a god can replace one advanced talent with the following advanced benefit even if she doesn’t meet the prerequisites. Advanced Benefit(s) : You can apply poison to a whip as a swift action . Optional Replacement : A chaotic good fighter or swashbuckler who worships such a god can replace proficiency with shields or bucklers with the following initial benefit. Initial Benefit(s) : You can wield a tankard (or mug) as a weapon, treating it in all ways as a light mace appropriate for your size. If you engage in two-weapon fighting with a rapier or light weapon in one hand and a tankard in the other, you can drink a potion or other liquid from the tankard or attempt to toss liquid from the tankard as a dirty trick combat maneuver (such as to blind a foe) in place of attacking with it. You do not provoke attacks of opportunity for attempting a dirty trick maneuver with a tankard. Advanced Prerequisite(s) : Two-Weapon Fighting , Improved Two-Weapon Fighting , base attack bonus +10. Optional Replacement : A chaotic good fighter or swashbuckler of at least 10th level who worships such a god can replace a bonus feat or deed with the following advanced benefit, even if he doesn’t meet the prerequisites. Advanced Benefit(s) : You can refill your tankard with a beverage, potion , or other liquid from a bottle or vial as a swift action . You gain a +2 bonus on combat maneuver checks to perform dirty tricks with tankards. The effects of such a dirty trick lasts for 1d4 rounds + 1 round for every 5 points by which the result of your combat maneuver check exceeds the target’s CMD ; a standard action is required for the target to remove this penalty. Optional Replacement : A chaotic neutral barbarian or fighter who worships such a god can replace a bonus feat or rage power with the following initial benefit. Initial Benefit(s) : If you have the Vital Strike feat, you can apply its effect to an attack you make with a greatsword at the end of a charge. If you don’t have the Vital Strike feat, that attack deals 1 additional point of damage instead. The first time you make an attack of opportunity with a greatsword after using Vital Strike with a greatsword on your turn, you can apply Vital Strike to that attack of opportunity . Advanced Prerequisite(s) : Str 13, Cleave , Power Attack , Vital Strike , base attack bonus +10. Optional Replacement : A chaotic neutral barbarian or fighter of at least 10th level who worships such a god can replace a bonus feat or rage power with the following advanced benefit, even if she doesn’t meet the prerequisites. Advanced Benefit(s) : When you use Vital Strike , Improved Vital Strike , or Greater Vital Strike with a greatsword , the damage counts as continuous damage from an injury for the purpose of determining whether a target must attempt a concentration check to cast spells. Optional Replacement : A paladin who worships such a god can replace a mercy with this initial benefit, even if she doesn’t meets its prerequisites. Initial Benefit(s) : While wielding a longsword , you can perform an impressive display of prowess as a full-round action . All allies within 30 feet who can see your display gain a +2 sacred bonus on attack rolls , saving throws, and skill checks for 1 round + 1 round per 5 points of base attack bonus you have. Advanced Prerequisite(s) : Dazzling Display , Weapon Focus ( longsword ), base attack bonus +10. Optional Replacement : A paladin of at least 9th level who worships such a god can replace a mercy with the following advanced benefit, even if she doesn’t meet the benefit’s prerequisites. Advanced Benefit(s) : As a standard action or at the end of a charge, you can make an attack against a foe with a longsword . If you succeed, you grant all allies who can see your attack a +2 sacred bonus on attack rolls , saving throws, and skill checks for 1 minute. Initial Benefit(s) : Once per round, when you hit a foe with a spiked chain , you can twist the chain so it painfully flenses both of you. You and your target are both sickened for 1 round, and the target must succeed at a Fortitude save (DC = 10 + 1/2 your character level + your Wisdom bonus) or be sickened for an additional 1d4+1 rounds. Advanced Prerequisite(s) : Base attack bonus +10. Advanced Benefit(s) : Whenever you sicken a foe with pain using a spiked chain (whether by flensing, as a dirty trick combat maneuver, or otherwise), the victim must succeed at a Fortitude save (DC = 10 + 1/2 your character level + your Wisdom bonus) or be nauseated for the first round of the duration. You can use your patron deity’s fighting technique and receive any benefit associated with that technique for which you qualify, as described in the Divine Fighting Techniques section below. Initial Benefit(s) : As a standard action , you can make a single attack with a falchion or a kukri in order to deal bleed damage to the target. When you make this attack, you do not apply your ability modifier (normally Strength , but potentially other modifiers) to the hit point damage dealt by your attack—instead, add an amount of bleed damage equal to this modifier. The bleeding can be stopped by a successful DC 15 Heal check or any amount of magical healing . Bleed damage from this benefit doesn’t stack with itself. Advanced Prerequisite(s) : Str 13, Dazing Assault , Divine Fighting Technique, Power Attack . Advanced Benefit(s) : Whenever you hit a bleeding creature with a melee attack using a falchion or a kukri , that creature must succeed at a Fortitude save (DC = 10 + your base attack bonus ) or become staggered for 1 round. Optional Prerequisite : A lawful good ranger can choose Divine Fighting Technique as the bonus feat granted by his combat style if he chooses archery as his combat style. Initial Benefit(s) : As a standard action , you can fire a distracting shot from your longbow or shortbow ; when you do, select one ally who is adjacent to the creature you are targeting with the distracting shot. If you hit the creature, the chosen ally gains a +2 bonus to her Armor Class against that creature. This bonus to her Armor Class lasts until the start of your next turn. Advanced Prerequisite(s) : Dex 17, Divine Fighting Technique, Point-Blank Shot , Precise Shot , base attack bonus +10. Optional Advanced Prerequisite : A lawful good ranger has the Divine Fighting Technique feat can replace the bonus feat granted by his combat style at 10th level with the following advanced benefit without meeting its prerequisites. Advanced Benefit(s) : When you fire a distracting shot at a creature and hit the creature, you grant a +4 Armor Class bonus to the selected adjacent ally and a +2 Armor Class bonus to all other allies within 30 feet of the selected adjacent ally against attacks by the targeted creature. Initial Benefit(s) : A number of times per day equal to your Wisdom bonus, you can feast upon the life essence of a creature that you hit with a scythe . Activating this ability is a swift action . When you do so, you gain a number of temporary hit points equal to the damage you dealt with the scythe attack. These temporary hit points last for 1 minute and don’t stack. Advanced Prerequisite(s) : Divine Fighting Technique, Heal 10 ranks, base attack bonus +7. Advanced Benefit(s) : A number of times per day equal to your Wisdom bonus, you can exacerbate any lingering contagions within a target’s body upon making a successful melee attack with a scythe . Activating this ability is a swift action , and causes the target to immediately attempt additional saving throws against all diseases with which it is currently afflicted. Any failed saves cause the target to immediately take the effects of that disease , while a successful save does not count toward the number of consecutive saves that the target must succeed at in order to cure the disease . Initial Benefit(s) : Whenever you threaten a critical hit with a light mace or heavy mace on a foe, that foe becomes sickened for 1 round. If you confirm the critical hit , the sickened effect lasts for 2 rounds. The duration of the sickened effect doesn’t stack with multiple critical threats. Advanced Prerequisite(s) : Int 13; Combat Expertise ; Divine Fighting Technique; Improved Feint ; base attack bonus +10 or Bluff 10 ranks. Advanced Benefit(s) : An opponent that you hit with a light mace or heavy mace who is denied his Dexterity bonus to AC is also hindered by the attack. You can attempt a dirty trick combat maneuver check as a swift action that doesn’t provoke an attack of opportunity immediately after damage from the attack is resolved. Initial Benefit(s) : You take no penalty on attack rolls for using a scimitar to deal nonlethal damage . If your attack with the scimitar would normally deal additional damage (such as via sneak attack , the f laming weapon special ability, or the like), this additional damage can be nonlethal damage . You can also alter spells with the fire, good, or light descriptor and inflict spells so that the damage they deal is nonlethal damage instead. You can choose to apply this effect as the spell is cast. Advanced Prerequisite(s) : Great Fortitude , Weapon Focus ( scimitar ), Heal 10 ranks. Advanced Benefit(s) : Once per round as you strike a foe with a weapon and deal nonlethal damage with that attack, you regain 1d6 hit points . Initial Benefit(s) : Whenever you wield a warhammer , add your Wisdom bonus to the total number of attacks of opportunity that you can make per round. These additional attacks of opportunity don’t stack with those granted by Combat Reflexes, but this benefit counts as Combat Reflexes for the purpose of satisfying feat prerequisites and prestige class requirements. In addition, you can make attacks of opportunity while you’re flat-footed . Advanced Prerequisite(s) : Divine Fighting Technique, Vital Strike , Weapon Focus ( warhammer ), base attack bonus +10. Advanced Benefit(s) : Once per round, before you make an attack of opportunity with a warhammer , you can declare an opportunistic strike. If the attack hits, you can apply the effects of your Vital Strike feat. You can apply the Improved Vital Strike or Greater Vital Strike feat instead if you have either of those feats. If you confirm a critical hit with an opportunistic strike, you can attempt a disarm or trip combat maneuver check against the target as a free action —this combat maneuver does not provoke an attack of opportunity . Optional Prerequisite : A lawful neutral brawler or monk can replace a bonus feat with the following initial benefit. Initial Benefit(s) : You can take a –2 penalty on all attack rolls made with your unarmed strikes in order to deal the average amount of damage with each successful attack instead of rolling your weapon damage. For instance, if your unarmed strike would normally deal 1d4 points of weapon damage, you instead deal 2 points of weapon damage. Apply bonuses and modifiers to this result as if you had rolled your damage normally. You must choose to use this benefit before making an attack roll , and its effects last until your next turn. You do not average additional damage dice (such as those granted by a sneak attack ) when using this ability. Advanced Prerequisite(s) : Critical Focus ; Divine Fighting Technique; Weapon Focus ( unarmed strike ); base attack bonus +10 or monk level 10th. Advanced Optional Prerequisite : A lawful neutral brawler or monk of at least 10th level and has the Divine Fighting Technique feat can replace a bonus feat with the following advanced benefit without meeting its prerequisites. Advanced Benefit(s) : You no longer take a –2 penalty on attack rolls with your unarmed strikes when you choose to deal the average amount of damage. If you critically hit a creature when using this ability, you automatically inflict maximum weapon damage for that critical hit (although you must still roll sneak attack dice or any other dice-based additional damage). Optional Prerequisite : A chaotic good bard of at least 2nd level can replace a versatile performance with the following initial benefit. Initial Benefit(s) : You can add your Charisma bonus to attack rolls and damage rolls when wielding a starknife . If you do so, you don’t modify attack rolls and damage rolls with your starknife with your Strength modifier, your Dexterity modifier (if you have Weapon Finesse ), or any other ability score (if you have an ability that allows you to modify attack rolls and damage rolls with that ability score). Advanced Prerequisite(s) : Dex 17; Divine Fighting Technique; Point-Blank Shot ; Rapid Shot ; base attack bonus +11 or Sleight of Hand 11 ranks. Optional Advanced Prerequisite : A chaotic good bard of at least 10th level can replace a versatile performance with the following advanced benefit without meeting its prerequisites. Advanced Benefit(s) : You can impart a powerful spin to a thrown starknife so that multiple blades strike the target rather than just a single blade of the four, dealing extra damage with the other blades. As a full-round action , you can make a single attack with a thrown starknife , rolling 1d4 to determine how many effective strikes you gain with the attack (if you roll a 1, then only one blade strikes). If the attack hits, all of the effective strikes damage the target. Apply precision-based damage (such as sneak attack damage) and critical hit damage only once for this attack. The damage bonus from your appropriate ability score modifier applies to each strike, as do other damage bonuses, such as a bard’s inspire competence bonus. Damage Reduction and resistances apply separately to each strike. Optional Prerequisite : A neutral evil rogue of at least 2nd level can replace a rogue talent with the following initial benefit. Initial Benefit(s) : Whenever you attack an opponent that is completely unaware of your presence (such as when you are using the Stealth skill or invisible ), your attack deals damage as if you were one size category larger. This benefit applies only to the first attack that you make against the target, and only with attacks made with light or one-handed weapons intended for creatures of your size (including thrown attacks). Advanced Prerequisite(s) : Divine Fighting Technique, Stealth 10 ranks. Optional Advanced Prerequisite : A neutral evil rogue of at least 10th level can replace an advanced rogue talent with the following advanced benefit without meeting its prerequisites. Advanced Benefit(s) : At the start of each round, choose one opponent that you can see and attempt a Stealth check as a swift action . If the result of your check exceeds the target’s CMD , treat the target as if it were completely unaware of your presence for the purpose of the initial benefit of this divine fighting technique. If you beat the target’s CMD by 5 or more, you also treat it as being completely unaware of your presence for the purposes of all class features and feats you have. Initial Benefit(s) : Whenever you succeed at a dirty trick combat maneuver check against an opponent, you deal an amount of nonlethal damage equal to 1d6 + your Charisma modifier. In addition, whenever your dirty trick combat maneuver check beats an opponent’s CMD by 5 or more, you can forgo increasing the duration of your condition by 1 or more rounds to instead impose a –2 penalty on all of that opponent’s Charisma -based checks. This penalty doesn’t stack with itself, and it lasts for a number of minutes equal to your Charisma modifier (minimum of 1 minute) or until the target receives any form of magical healing . Advanced Prerequisite(s) : Power Attack , Divine Fighting Technique, base attack bonus +10. Optional Advanced Prerequisite(s) : A chaotic evil barbarian of at least 10th level can replace a rage power with the following advanced benefit without meeting its prerequisites. Advanced Benefit(s) : Anytime you use Power Attack with a great axe or a natural attack , you ignore an amount of the target’s hardness or damage reduction equal to the penalty Power Attack imparts to your attack roll .",
    )
    val domainStrikeCombat = FeatDef(
        id = "combat_domain_strike_combat",
        name = "Domain Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_domain"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Prerequisite: Domain class feature, Improved Unarmed Strike . When you gain this feat, choose one domain-granted power that you can use to affect no more than one opponent. If you make a successful unarmed strike against an opponent, in addition to dealing your unarmed strike damage, you can use a swift action to deliver the effects of the chosen granted power to that opponent. Doing so provokes no attacks of opportunity . You can take this feat multiple times. Each time you take it, you apply it to a different qualifying domain power.",
    )
    val dragDownCombat = FeatDef(
        id = "combat_drag_down_combat",
        name = "Drag Down",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_trip"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Trip . Whenever an opponent successfully trips you, you can attempt to trip that opponent as an immediate action .",
    )
    val dragonStyleCombat = FeatDef(
        id = "combat_dragon_style_combat",
        name = "Dragon Style",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasSkillRanks("acrobatics", 3),
        ),
        benefit = "Prerequisite: Str 15, Improved Unarmed Strike , Acrobatics 3 ranks. While using this style, you gain a +2 bonus on saving throws against sleep effects, paralysis effects, and stunning effects. You ignore difficult terrain when you charge , run , or withdraw . You can also charge through squares that contain allies. Further, you can add 1-1/2 times your Strength bonus on the damage roll for your first unarmed strike on a given round. You cannot charge or run through difficult terrain, and you cannot charge through a square that contains an ally. With an unarmed strike, you usually add your Strength bonus on damage rolls.",
    )
    val drainingStrikeCombat = FeatDef(
        id = "combat_draining_strike_combat",
        name = "Draining Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Dex 13, Wis 13, Improved Unarmed Strike , base attack bonus +8. You must declare that you are using this feat before you make your attack roll (thus, a failed attack roll ruins the attempt). Draining Strike forces a foe that was damaged by your unarmed attack to attempt a Fortitude saving throw (DC = 10 + 1/2 your character level + your Wisdom modifier), in addition to dealing damage normally. A defender who fails this saving throw is fatigued for 1 minute or until the foe is subject to any spell or effect that heals hit point damage any spell that deals hit point damage . If you have a base attack bonus of +14 or higher, the target is exhausted for the same duration instead. You can attempt to use Draining Strike once per day for every 4 character levels you have, but you can use it no more than once per round. Constructs , incorporeal creatures, plants, undead , and creatures that are immune to critical hits cannot be affected by this ability.",
    )
    val dreadfulCarnageCombat = FeatDef(
        id = "combat_dreadful_carnage_combat",
        name = "Dreadful Carnage",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasFeat("combat_furious_focus_combat"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Str 15, Power Attack , Furious Focus , base attack bonus +11. Whenever you reduce an enemy to 0 or fewer hit points , you can make an Intimidate check to demoralize all enemies within 30 feet as a free action . Enemies that cannot see both you and the enemy you reduced to 0 or fewer hit points are unaffected.",
    )
    val drunkenBrawlerCombat = FeatDef(
        id = "combat_drunken_brawler_combat",
        name = "Drunken Brawler",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("endurance"),
        ),
        benefit = "Prerequisite: Endurance , worshiper of a good deity. When you drink a tankard of ale or strong alcohol, you take a –2 penalty on Reflex saving throws, but gain a number of temporary hit points equal to your character level, and gain a +2 alchemical bonus on Fortitude and Will saving throws. These bonuses last 1 hour or until the temporary hit points gained by this effect are lost, whichever occurs first. Regardless, the penalty lasts for a full hour.",
    )
    val duelingCapeDeedCombatPanache = FeatDef(
        id = "combat_dueling_cape_deed_combat_panache",
        name = "Dueling Cape Deed",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasSkillRanks("sleight_of_hand", 1),
        ),
        benefit = "Prerequisite: Dodge , Sleight of Hand 1 rank. As a move action , you can wrap a cape that you’re wearing around your arm (removing it if necessary), and treat it as a buckler. If you are using the cape in this way, and an opponent misses you with a melee attack, as an immediate action you can spend 1 panache point to release your cape from your arm and entangle your foe in it. The foe can free it by using a full-round action to escape or by destroying the cape; a typical cape has hardness 1 and 3 hit points . You can use this feat with items similar in shape and weight to a cape, such as a cloak or a curtain.",
    )
    val duelingMastery = FeatDef(
        id = "combat_dueling_mastery",
        name = "Dueling Mastery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("quick_draw"),
            Prerequisite.HasFeat("weapon_finesse"),
        ),
        benefit = "Prerequisite: Exotic Weapon Proficiency ( dueling sword ), Quick Draw , Weapon Finesse , Weapon Focus ( dueling sword ). You gain a +2 bonus on initiative checks as long as you start combat with a dueling sword in your hand. As long as you wield only a single dueling sword in one hand (not using a shield, an off-hand weapon, armor spikes, unarmed strikes, or natural weapons ), you gain a +2 shield bonus to your AC. If you wield the sword in two hands, this bonus drops to a +1 shield bonus to AC. Although the dueling sword deals slashing damage, you treat it as if it were also a piercing weapon when determining the effects of weapons used by a duelist or swashbuckler .",
    )
    val efreetiStanceCombat = FeatDef(
        id = "combat_efreeti_stance_combat",
        name = "Efreeti Stance",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 15),
            Prerequisite.MinAbilityScore(Ability.WIS, 15),
            Prerequisite.HasFeat("combat_efreeti_style_combat_style"),
            Prerequisite.HasFeat("combat_elemental_fist_combat"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Con 15, Wis 15, Efreeti Style , Elemental Fist , Improved Unarmed Strike , base attack bonus +11 or monk level 9th. You gain one additional Elemental Fist attempt per day. While using Efreeti Style , you gain fire resistance equal to your base attack bonus or your monk level plus any base attack bonus gained from levels in classes other than monk , whichever is higher. While denied your Dexterity bonus to AC you are also denied this resistance. Creatures that take fire damage from your Elemental Fist attack must succeed at a Reflex save (DC 10 + 1/2 your character level + your Wis modifier) or catch on fire .",
    )
    val efreetiStyleCombatStyle = FeatDef(
        id = "combat_efreeti_style_combat_style",
        name = "Efreeti Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
            Prerequisite.MinAbilityScore(Ability.WIS, 15),
            Prerequisite.HasFeat("combat_elemental_fist_combat"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Con 13, Wis 15, Elemental Fist , Improved Unarmed Strike , base attack bonus +9 or monk level 5th. You gain one additional Elemental Fist attempt per day. While using this style and Elemental Fist to deal fire damage, you gain a bonus on fire damage rolls equal to your Wisdom bonus. Further, if your Elemental Fist melee attack misses while you are using it to deal fire damage, you still deal 1d6 points of fire damage to your target.",
    )
    val efreetiTouchCombat = FeatDef(
        id = "combat_efreeti_touch_combat",
        name = "Efreeti Touch",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 15),
            Prerequisite.MinAbilityScore(Ability.WIS, 17),
            Prerequisite.HasFeat("combat_efreeti_style_combat_style"),
            Prerequisite.HasFeat("combat_efreeti_stance_combat"),
            Prerequisite.HasFeat("combat_elemental_fist_combat"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(13),
        ),
        benefit = "Prerequisite: Con 15, Wis 17, Efreeti Style , Efreeti Stance , Elemental Fist , Improved Unarmed Strike , base attack bonus +13 or monk level 11th. While using Efreeti Style , as a standard action , you can spend two Elemental Fist attempts to unleash a 15-foot cone-shaped burst of flame. Creatures caught in the cone take your unarmed strike damage plus the fire damage from your Elemental Fist and catch on fire . A successful Reflex save (DC 10 + 1/2 your character level + your Wis modifier) reduces the damage by half and prevents a target from catching on fire.",
    )
    val eldritchClaws = FeatDef(
        id = "combat_eldritch_claws",
        name = "Eldritch Claws",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Str 15, natural weapons, base attack bonus +6. Your natural weapons are considered both magic and silver for purpose of overcoming damage reduction .",
    )
    val elementalFistCombat = FeatDef(
        id = "combat_elemental_fist_combat",
        name = "Elemental Fist",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Con 13, Wis 13, Improved Unarmed Strike , base attack bonus +8. When you use Elemental Strike pick one of the following energy types: acid, cold, electricity, or fire. On a successful hit, the attack deals damage normally plus 1d6 points of damage of the chosen type. You must declare that you are using this feat before you make your attack roll (thus a failed attack roll ruins the attempt). You may attempt an Elemental Fist attack once per day for every four levels you have attained (see Special ), and no more than once per round. A monk of the four winds receives Elemental Fist as a bonus feat at 1st level, even if he does not meet the prerequisites. A monk may attempt an Elemental Fist attack a number of times per day equal to his monk level, plus one more time per day for every four levels he has in classes other than monk.",
    )
    val elementalStrikeCombat = FeatDef(
        id = "combat_elemental_strike_combat",
        name = "Elemental Strike",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Ifrit , oread , sylph , or undine . As a swift action , you can imbue your weapons with elemental energy. For 1 round, your weapons deal an additional 1 point of energy damage. The type of energy damage depends on your race: acid for oread , electricity for sylph , fire for ifrit , or cold for undine . For every 5 levels you possess, this bonus increases by 1, to a maximum of +5 at 20th level. You can use this feat instead of Arcane Strike to qualify for or attack with the Deadly Dealer feat.",
    )
    val elephantStompCombat = FeatDef(
        id = "combat_elephant_stomp_combat",
        name = "Elephant Stomp",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasFeat("improved_overrun"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Str 13, Power Attack , Improved Overrun , base attack bonus +1. When you overrun an opponent and your maneuver check exceeds your opponent’s CMD by 5 or more, instead of moving through your opponent’s space and knocking her prone , you may stop in the space directly in front of the opponent (or the nearest adjacent space) and make one attack with an unarmed strike or a natural weapon against that opponent as an immediate action. When your overrun maneuver check exceeds your opponent’s CMD by 5 or more, you move through the target’s space and she is knocked prone .",
    )
    val elusiveRedirectionCombat = FeatDef(
        id = "combat_elusive_redirection_combat",
        name = "Elusive Redirection",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Prerequisite: Elusive target class feature, Combat Expertise , Improved Unarmed Strike , flowing monk level 12th. When you successfully use your elusive target class feature to avoid taking damage, you can spend an immediate action and an additional point from your ki pool to redirect that attack back at your attacker or toward any other opponent adjacent to you and your attacker. This attack uses the same attack roll as the original attack, but it targets the opponent you choose.",
    )
    val elvenAccuracyCombat = FeatDef(
        id = "combat_elven_accuracy_combat",
        name = "Elven Accuracy",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Elf . If you miss due to concealment when making a ranged attack with a longbow or shortbow (including composite bows), you can reroll your miss chance roll one time to see if you actually hit.",
    )
    val elvenBattleTrainingCombatElf = FeatDef(
        id = "combat_elven_battle_training_combat_elf",
        name = "Elven Battle Training",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, elf . You have received special training with traditional elven weapons (longbows, composite longbows, longswords, rapiers, shortbows, composite shortbows, and any weapon with the word “elven” in its name). You receive a +2 bonus to your CMD against disarm and sunder maneuvers directed at one of these weapons you are wielding. In addition, if you are wielding one of these melee weapons, you may make an additional attack of opportunity each round (this bonus stacks with Combat Reflexes ).",
    )
    val emptyQuiverFlexibilityCombat = FeatDef(
        id = "combat_empty_quiver_flexibility_combat",
        name = "Empty Quiver Flexibility",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_empty_quiver_style_combat_style"),
            Prerequisite.HasFeat("rapid_shot"),
            Prerequisite.HasFeat("combat_stabbing_shot_combat"),
        ),
        benefit = "Prerequisite: Empty Quiver Style , Rapid Shot , Stabbing Shot , Weapon Focus with the chosen weapon. While using Empty Quiver Style , you can apply any feats and class abilities you possess that modify your ranged attack rolls and damage rolls with the chosen weapon to melee attack rolls and damage rolls made with that weapon. Additionally, you are considered to be threatening the area around you as if you were wielding a melee weapon.",
    )
    val emptyQuiverFlurryCombat = FeatDef(
        id = "combat_empty_quiver_flurry_combat",
        name = "Empty Quiver Flurry",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_empty_quiver_flexibility_combat"),
            Prerequisite.HasFeat("combat_empty_quiver_style_combat_style"),
            Prerequisite.HasFeat("rapid_shot"),
            Prerequisite.HasFeat("combat_stabbing_shot_combat"),
        ),
        benefit = "Prerequisite: Empty Quiver Flexibility , Empty Quiver Style , Rapid Shot , Stabbing Shot , Weapon Focus with the chosen weapon. While using Empty Quiver Style or Stabbing Shot to make melee attacks with a ranged weapon, if you successfully hit a foe, any ranged attacks you make with the same weapon until the beginning of your next turn do not provoke attacks of opportunity from that foe. If you have the Rapid Reload feat in addition to this feat, your chosen weapon is a crossbow or firearm , that weapon is unloaded, and you successfully hit a foe in melee with it, you can automatically load it as a free action .",
    )
    val emptyQuiverStyleCombatStyle = FeatDef(
        id = "combat_empty_quiver_style_combat_style",
        name = "Empty Quiver Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        benefit = "Prerequisite: Weapon Focus with the chosen weapon. While using this style, you can make melee attacks with the chosen weapon as if it were a heavy mace (or a light mace for melee attack made with a hand crossbow or one-handed firearm ), though you don’t automatically threaten the area around you as if you were wielding a melee weapon. In addition to the chosen weapon, a character with this feat and the weapon training (bows, crossbows, or firearms) class feature can use Empty Quiver Style with any bow, crossbow, or firearm , respectively.",
    )
    val enforcerCombat = FeatDef(
        id = "combat_enforcer_combat",
        name = "Enforcer",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("intimidate", 1),
        ),
        benefit = "Prerequisite: Intimidate 1 rank. Whenever you deal nonlethal damage with a melee weapon, you can make an Intimidate check to demoralize your target as a free action . If you are successful, the target is shaken for a number of rounds equal to the damage dealt. If your attack was a critical hit , your target is frightened for 1 round with a successful Intimidate check, as well as being shaken for a number of rounds equal to the damage dealt.",
    )
    val engulfHorrorCombatMonster = FeatDef(
        id = "combat_engulf_horror_combat_monster",
        name = "Engulf Horror",
        types = setOf(FeatType.COMBAT, FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_engulf_revulsion_combat_monster"),
        ),
        benefit = "Prerequisite: Engulf Revulsion ; engulf or smother universal monster ability . When you successfully engulf or smother an opponent, successfully maintain a grapple combat maneuver on a smothered opponent, the opponent must succeed at a Will save (DC = 10 + 1/2 your Hit Dice + your Strength modifier) or become staggered for 1 round. This is a mind-affecting fear effect.",
    )
    val engulfRevulsionCombatMonster = FeatDef(
        id = "combat_engulf_revulsion_combat_monster",
        name = "Engulf Revulsion",
        types = setOf(FeatType.COMBAT, FeatType.MONSTER),
        benefit = "Prerequisite: Engulf or smother universal monster ability . When you successfully engulf or smother an opponent, or successfully maintain a grapple combat maneuver on an engulfed or smothered opponent, that opponent must succeed at a Will save (DC = 10 + 1/2 your Hit Dice + your Strength modifier) or become shaken for 1 round. This is a mind-affecting fear effect.",
    )
    val enhancedKiThrowCombat = FeatDef(
        id = "combat_enhanced_ki_throw_combat",
        name = "Enhanced Ki Throw",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("monk_ki_pool"),
            Prerequisite.HasFeat("combat_ki_throw_combat"),
        ),
        benefit = "Prerequisite: Ki pool class feature, Ki Throw . When using the Ki Throw feat, you can expend 1 ki point to amplify the force of your attack. If your ki throw succeeds, when the target hits the ground, it takes damage as if you had hit it with an unarmed strike .",
    )
    val enrageOpponentCombatPanache = FeatDef(
        id = "combat_enrage_opponent_combat_panache",
        name = "Enrage Opponent",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasFeat("persuasive"),
        ),
        benefit = "Prerequisite: Cha 13, Amateur Swashbuckler or panache class feature, Persuasive. As a swift action , you can spend 1 panache point to enrage a creature with an Intelligence of 4 or more within 60 feet that can see or hear you. Attempt an Intimidate check as if to demoralize the creature. If you succeed, the creature takes a –2 penalty to its AC until it has made at least one attack against you (including area effects that include you) or until it can no longer see or hear you.",
    )
    val equipmentTrickCombat = FeatDef(
        id = "combat_equipment_trick_combat",
        name = "Equipment Trick",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1. Choose a piece of equipment, such as anvil, boots, a cloak, rope, a shield, a heavy blade scabbard, a sunrod, or wondrous item. Benefit(s) : You can use any equipment trick relating to the chosen item as long as you meet the trick’s prerequisites. If the item would normally be considered an improvised weapon, you can treat it as either a normal weapon or an improvised weapon, depending on which is more beneficial for you. You can gain Equipment Trick multiple times. Each time you take the feat, it applies to a new type of equipment. Source PPC:MM Source PPC:DTT Source PPC:DTT Source PPZO9410 Source PPZO94102 Source PPZO94102 Source PPZO94102 Source PPZO94102 Source PPC:DTT Source PPZO94102 Source PCS:PSFG Source PPZO9410 Source PPC:HotF Source PPZO94102 Source PCS:PSFG Source PPZO94102 Source PPC:DTT Source PPZO94102 Source PPC:DTT Source Kitsune Compendium",
    )
    val exceptionalPullCombat = FeatDef(
        id = "combat_exceptional_pull_combat",
        name = "Exceptional Pull",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("deadly_aim"),
            Prerequisite.MinBaseAttackBonus(3),
        ),
        benefit = "Prerequisite: Dex 13, Deadly Aim , base attack bonus +3. When you wield a ranged weapon that you are proficient with and that has a strength rating, add 2 to the weapon’s strength rating. You don’t take a penalty on attack rolls for having a Strength modifier lower than the strength rating of a weapon, provided you’re proficient with that weapon.",
    )
    val explosiveWeaponCombat = FeatDef(
        id = "combat_explosive_weapon_combat",
        name = "Explosive Weapon",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_arcing_weapon_combat"),
        ),
        benefit = "Prerequisite: Arcing Weapon, diverse training class feature. As a standard action , you can cast a spell with an area of effect and a duration of instantaneous, such as fireball , and release it through your melee weapon as part of a melee attack. This functions as the magus spellstrike ability, except the spell damage does not multiply on a critical hit , the spell effect is centered on you, and you are excluded from its effects.",
    )
    val exsanguinateCombatMonster = FeatDef(
        id = "combat_exsanguinate_combat_monster",
        name = "Exsanguinate",
        types = setOf(FeatType.COMBAT, FeatType.MONSTER),
        benefit = "Prerequisite: Blood drain universal monster ability, grab universal monster ability. Once per round, when you successfully pin an opponent, that opponent takes double the normal damage from your blood drain .",
    )
    val extremePrejudiceCombat = FeatDef(
        id = "combat_extreme_prejudice_combat",
        name = "Extreme Prejudice",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_seething_hatred_combat"),
            Prerequisite.HasClassFeature("slayer_studied_target"),
        ),
        benefit = "Prerequisite: Seething Hatred, sneak attack +3d6, studied target class feature. When you succeed at a sneak attack against a creature you selected as the target of your Seething Hatred feat, you use d8s to roll sneak attack damage instead of d6s.",
    )
    val faerieSStrikeCombat = FeatDef(
        id = "combat_faerie_s_strike_combat",
        name = "Faerie’s Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("vital_strike"),
            Prerequisite.HasSkillRanks("knowledge_nature", 5),
        ),
        benefit = "Prerequisite: Nature Magic or the ability to cast druid or ranger spells; Vital Strike , Knowledge (nature) 5 ranks. When you use Vital Strike (or Improved Vital Strike or Greater Vital Strike ), the creature you hit with the attack must succeed at a Will save (DC = 10 + 1/2 your character level + your Wisdom modifier) or be illuminated as if by faerie fire for 1 minute. You can use this benefit a number of times per day equal to your Wisdom modifier (minimum 1).",
    )
    val falseOpeningCombat = FeatDef(
        id = "combat_false_opening_combat",
        name = "False Opening",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("combat_close_quarters_thrower_combat"), Prerequisite.HasFeat("combat_point_blank_master_combat"))),
        ),
        benefit = "Prerequisite: Dex 13, Dodge , Close Quarters Thrower or Point-Blank Master, Weapon Focus with selected ranged weapon. Choose a ranged weapon or a thrown weapon. When you make a ranged attack using that weapon, you can choose to provoke an attack of opportunity from one or more opponents who threaten you. You gain a +4 dodge bonus against such attacks. An opponent that makes such an attack and misses you loses his Dexterity bonus to AC against you until the end of your turn.",
    )
    val feintingFlurryCombat = FeatDef(
        id = "combat_feinting_flurry_combat",
        name = "Feinting Flurry",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasClassFeature("monk_flurry_of_blows"),
            Prerequisite.HasFeat("combat_expertise"),
        ),
        benefit = "Prerequisite: Dex 15, flurry of blows class feature, Combat Expertise . While using flurry of blows to make melee attacks, you can forgo your first attack to make a Bluff check to feint .",
    )
    val fellingEscapeCombat = FeatDef(
        id = "combat_felling_escape_combat",
        name = "Felling Escape",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_trip"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Trip . When you break an opponent’s grapple with a combat maneuver check or Escape Artist check, you can spend a swift action to make a trip attempt against that opponent.",
    )
    val fellingSmashCombat = FeatDef(
        id = "combat_felling_smash_combat",
        name = "Felling Smash",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_trip"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Int 13, Str 13, Combat Expertise , Improved Trip , Power Attack , base attack bonus +6. If you use the attack action to make a single melee attack at your highest base attack bonus while using Power Attack and you hit an opponent, you can spend a swift action to attempt a trip combat maneuver against that opponent.",
    )
    val fencingGraceCombat = FeatDef(
        id = "combat_fencing_grace_combat",
        name = "Fencing Grace",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("weapon_finesse"),
        ),
        benefit = "Prerequisite: Dex 13, Weapon Finesse , Weapon Focus ( rapier ). When wielding a rapier one-handed, you can add your Dexterity modifier instead of your Strength modifier to that weapon’s damage. The rapier must be one appropriate for your size. You do not gain this benefit while fighting with two weapons or using flurry of blows , or anytime another hand is otherwise occupied.",
    )
    val feralCombatTrainingCombat = FeatDef(
        id = "combat_feral_combat_training_combat",
        name = "Feral Combat Training",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Prerequisite: Improved Unarmed Strike , Weapon Focus with selected natural weapon. Choose one of your natural weapons . While using the selected natural weapon, you can apply the effects of feats that have Improved Unarmed Strike as a prerequisite. If you are a monk , you can use the selected natural weapon with your flurry of blows class feature.",
    )
    val ferociousTenacityCombat = FeatDef(
        id = "combat_ferocious_tenacity_combat",
        name = "Ferocious Tenacity",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("barbarian_rage"),
        ),
        benefit = "Prerequisite: Half-orc or orc, ferocity racial trait, rage class feature. When raging, if you are hit by an attack that would deal enough hit points of damage to kill you (negative hit points equal to your Constitution score), as an immediate action you may expend 1 or more rounds of rage to negate some of this damage and keep yourself alive. Each round of rage you spend reduces the attack’s damage by your raging Constitution bonus, but cannot reduce the damage taken below 1 hit point.",
    )
    val ferociousTenacityCombatOrcHalfOrc = FeatDef(
        id = "combat_ferocious_tenacity_combat_orc_half_orc",
        name = "Ferocious Tenacity",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("barbarian_rage"),
        ),
        benefit = "Prerequisite: Ferocity racial trait, half-orc or orc , rage class feature. Once per day when raging , if you are hit by an attack that would deal enough hit points of damage to kill you (negative hit points equal to your Constitution score), as an immediate action you may expend 1 or more rounds of rage to negate some of this damage and keep yourself alive. Each round of rage you spend reduces the attack’s damage by 1 point, but cannot reduce the damage taken below 1 hit point. If this damage still makes you fall unconscious , your rage ends just like it normally would, lowering your Constitution to its normal value and reducing your hit point total as normal. Therefore, it is possible to use this feat to prevent yourself from instantly dying , yet you still die because your negative hit points exceed your normal Constitution score—take your normal Constitution into account when deciding how many rounds of rage to spend with this feat.",
    )
    val filthyWeaponsCombat = FeatDef(
        id = "combat_filthy_weapons_combat",
        name = "Filthy Weapons",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_dungeoneering", 1),
            Prerequisite.HasSkillRanks("knowledge_nature", 1),
        ),
        benefit = "Prerequisite: Knowledge (dungeoneering) 1 rank, Knowledge (nature) 1 rank. You can take a standard action to cover a weapon in decomposing waste, slimy filth, or other virulent agent.",
    )
    val finalEmbraceCombat = FeatDef(
        id = "combat_final_embrace_combat",
        name = "Final Embrace",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.MinAbilityScore(Ability.INT, 3),
            Prerequisite.MinBaseAttackBonus(3),
        ),
        benefit = "Prerequisite: Str 13, Int 3; naga , serpentfolk , or creature that has the constrict special attack as a racial ability; base attack bonus +3. You gain the constrict and grab special attacks. Your constrict attack deals damage equal to your unarmed strike or primary natural weapon melee attack. Further, you can grab and constrict opponents up to your size. You can grab and constrict creatures one size smaller than you.",
    )
    val finalEmbraceHorrorCombat = FeatDef(
        id = "combat_final_embrace_horror_combat",
        name = "Final Embrace Horror",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.MinAbilityScore(Ability.INT, 3),
            Prerequisite.HasFeat("combat_final_embrace_combat"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Str 15, Int 3; naga , serpentfolk , or creature that has the constrict special attack; Final Embrace ; base attack bonus +6. A creature that takes damage from your constrict attack is also shaken until the start of your next turn.",
    )
    val finalEmbraceMasterCombat = FeatDef(
        id = "combat_final_embrace_master_combat",
        name = "Final Embrace Master",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 17),
            Prerequisite.MinAbilityScore(Ability.INT, 3),
            Prerequisite.HasFeat("combat_final_embrace_combat"),
            Prerequisite.HasFeat("combat_final_embrace_horror_combat"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Str 17, Int 3; naga , serpentfolk , or creature that has the constrict special attack; Ability Focus ( constrict ); Final Embrace; Final Embrace Horror; base attack bonus +9. Double the number of damage dice for your constrict special attack.",
    )
    val fireHandCombatGoblin = FeatDef(
        id = "combat_fire_hand_combat_goblin",
        name = "Fire Hand",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        benefit = "Prerequisite: Goblin . You can wield a torch as a weapon without taking the nonproficient penalty and gain a +1 bonus on attack rolls with melee weapons that deal fire damage.",
    )
    val firebrandCombat = FeatDef(
        id = "combat_firebrand_combat",
        name = "Firebrand",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Worshiper of Asmodeus You treat a torch as a light weapon that deals bludgeoning damage equal to that of a light mace of its size, plus 1 point of fire damage, and you do not incur penalties as you would for using it as an improvised weapon. A torch used in combat is treated as a one-handed improvised weapon that deals bludgeoning damage equal to that of a gauntlet of its size, plus 1 point of fire damage.",
    )
    val flagbearerLocal = FeatDef(
        id = "combat_flagbearer_local",
        name = "Flagbearer",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 15),
        ),
        benefit = "Prerequisite: Cha 15. As long as you hold your clan, house, or party’s flag, members of that allegiance within 30 feet who can see the flag (including yourself ) gain a +1 morale bonus on attack rolls, weapon damage rolls, and saving throws against fear and charm effects. You must hold the flag in one hand in order to grant this bonus. If the standard is taken by the enemy or destroyed, this bonus becomes a penalty, affecting all creatures that the bonus previously affected for 1 hour (or until you reclaim the lost flag). Cost : 10 gp Weight 3 lbs. If using the optional Stamina Pool rules , the following trick may be used with this feat. Combat Trick : Whenever you can see your flag but aren’t holding it, you can spend 1 stamina point to gain the benefits of Flagbearer for 1 minute as if you were holding it.",
    )
    val flameWarriorCombat = FeatDef(
        id = "combat_flame_warrior_combat",
        name = "Flame Warrior",
        types = setOf(FeatType.COMBAT, FeatType.MONSTER),
        benefit = "Prerequisite: Fire subtype , giant subtype . You naturally transfer the heat of your body to any metal melee weapons you wield, dealing 1d6 additional points of fire damage.",
    )
    val flankingFoilCombat = FeatDef(
        id = "combat_flanking_foil_combat",
        name = "Flanking Foil",
        types = setOf(FeatType.COMBAT),
        benefit = "Whenever you hit an adjacent opponent with a melee attack, until the start of your next turn, that opponent does not gain any flanking bonus on attack rolls while it is flanking you and cannot deal sneak attack damage to you. It can still provide a flank for its allies.",
    )
    val flingingChargeCombat = FeatDef(
        id = "combat_flinging_charge_combat",
        name = "Flinging Charge",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("quick_draw"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Quick Draw , base attack bonus +6. If you have a thrown weapon in hand when you begin charging, you can make a ranged attack with that weapon against the target of your charge at any point during your charge. You gain the +2 bonus for charging on the attack roll for this ranged attack. You can then immediately draw a melee weapon during your charge. You take a –5 penalty on the melee attack made at the end of the charge. When charging this way, you cannot use any effect that would grant you more than one attack at the end of your charge (such as pounce ), nor can you use abilities that grant you other ranged attacks on a charge, such as the hurling charge rage power .",
    )
    val focusedDisciplineCombat = FeatDef(
        id = "combat_focused_discipline_combat",
        name = "Focused Discipline",
        types = setOf(FeatType.COMBAT),
        benefit = "You gain a +2 bonus on all saving throws against fear effects. Whenever a fear effect targets you and fails to affect you (either because of a successful saving throw or because of immunity to fear), you gain a +2 morale bonus on attack rolls, weapon damage rolls, and CMB checks against the creature that attempted to use the fear affect on you for 1 round. Source PPC:WMH If using the optional Stamina Pool rules , the following trick may be used with this feat. Combat Trick : You can spend 2 stamina points in order to gain the benefit of Focused Discipline for 1 round as if you had been targeted by a fear effect that failed to affect you.",
    )
    val focusedShotCombat = FeatDef(
        id = "combat_focused_shot_combat",
        name = "Focused Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("precise_shot"),
        ),
        benefit = "Prerequisite: Int 13, Point Blank Shot , Precise Shot . As a standard action , you may make an attack with a bow or crossbow and add your Intelligence modifier on the damage roll. You must be within 30 feet of your target to deal this extra damage. Creatures immune to critical hits and sneak attacks are immune to this extra damage. Starting at 2nd level, a ranger with the archery combat style may select Focused Shot as a combat style feat.",
    )
    val followingStepCombat = FeatDef(
        id = "combat_following_step_combat",
        name = "Following Step",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("step_up"),
        ),
        benefit = "Prerequisite: Dex 13, Step Up . When using the Step Up feat to follow an adjacent foe, you may move up to 10 feet. You may still take a 5-foot step during your next turn, and any movement you make using this feat does not subtract any distance from your movement during your next turn. You can only take a 5-foot step to follow an opponent using Step Up .",
    )
    val fortifiedArmorTrainingCombat = FeatDef(
        id = "combat_fortified_armor_training_combat",
        name = "Fortified Armor Training",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Proficient with armor or shield. If an opponent scores a critical hit against you, you can turn the critical hit into a normal hit. If you do, either your armor or your shield gains the broken condition (your choice).",
    )
    val foxInsightCombat = FeatDef(
        id = "combat_fox_insight_combat",
        name = "Fox Insight",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_fox_style_combat_style"),
        ),
        benefit = "Prerequisite: Int 13, Fox Style . While using Fox Style , you can use your base attack bonus in place of your ranks in Sense Motive to determine your Sense Motive skill bonus when foes attempt to feint against you, and creatures attempting to demoralize you don’t gain a bonus for being bigger than you (though they still take a penalty for being smaller). If your Intelligence score is at least 19, the DC to demoralize or feint you increases by 4.",
    )
    val foxStyleCombatStyle = FeatDef(
        id = "combat_fox_style_combat_style",
        name = "Fox Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
        ),
        benefit = "Prerequisite: Int 13. While using this style, you can use your base attack bonus in place of your ranks in Bluff on Bluff checks to feint in combat and to create a distraction to hide. If your Intelligence is at least 19, you gain a +4 bonus on such Bluff checks when adding your Charisma modifier.",
    )
    val foxTrickeryCombat = FeatDef(
        id = "combat_fox_trickery_combat",
        name = "Fox Trickery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_fox_insight_combat"),
            Prerequisite.HasFeat("combat_fox_style_combat_style"),
            Prerequisite.HasFeat("combat_improved_dirty_trick_combat"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Fox Insight , Fox Style , Improved Dirty Trick . While using Fox Style , you can perform dirty trick combat maneuvers as attacks of opportunity . If your Intelligence is at least 19, you gain a +4 bonus on dirty trick combat maneuver checks.",
    )
    val friendlyFireManeuversCombatTeamwork = FeatDef(
        id = "combat_friendly_fire_maneuvers_combat_teamwork",
        name = "Friendly Fire Maneuvers",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("precise_shot"),
        ),
        benefit = "Prerequisite: Point-Blank Shot , Precise Shot . Allies who also have this feat cannot provide soft cover to enemies, allowing you to make attacks of opportunity against an enemy even if those allies grant you soft cover against that foe’s attacks. If an ally who also has this feat casts a spell that targets the area you are in as it allows a Reflex saving throw to avoid the effect (such as fireball ), you gain a +4 dodge bonus on that saving throw.",
    )
    val friendlyRivalryCombatTeamwork = FeatDef(
        id = "combat_friendly_rivalry_combat_teamwork",
        name = "Friendly Rivalry",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "Prerequisite: Human . If you’re the only one threatening a foe and an ally within 30 feet who also has this feat is the only creature threatening a different foe, you gain a +2 morale bonus on your melee attack rolls against the foe that only you are threatening. You gain the bonus only if neither of the qualifying opponents is flat-footed , helpless or otherwise unable to act. You must be able to see your ally to gain the benefit of this feat. If another ally who is not threatening your chosen foe makes any sort of attack against that foe (such as a ranged attack or a spell), you lose this feat’s benefit for 1 round.",
    )
    val frighteningAmbushCombat = FeatDef(
        id = "combat_frightening_ambush_combat",
        name = "Frightening Ambush",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("intimidate", 1),
        ),
        benefit = "Prerequisite: Intimidate 1 rank. As a free action , you can attempt an Intimidate check to demoralize a flat-footed opponent you attack.",
    )
    val frostWarriorCombat = FeatDef(
        id = "combat_frost_warrior_combat",
        name = "Frost Warrior",
        types = setOf(FeatType.COMBAT, FeatType.MONSTER),
        benefit = "Prerequisite: Cold subtype , giant subtype . You naturally transfer the cold of your body to any metal melee weapons you wield, dealing 1d6 additional points of cold damage.",
    )
    val furiousFocusCombat = FeatDef(
        id = "combat_furious_focus_combat",
        name = "Furious Focus",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Str 13, Power Attack , base attack bonus +1. When you are wielding a two-handed weapon or a one-handed weapon with two hands, and using the Power Attack feat, you do not suffer Power Attack’s penalty on melee attack rolls on the first attack you make each turn. You still suffer the penalty on any additional attacks, including attacks of opportunity .",
    )
    val furyOfTheTaintedCombat = FeatDef(
        id = "combat_fury_of_the_tainted_combat",
        name = "Fury of the Tainted",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasClassFeature("barbarian_rage"),
        ),
        benefit = "Prerequisite: Cha 13, rage class feature, tiefling . While raging , you gain a +4 competence bonus on saving throws made against spells and effects with the [good] descriptor.",
    )
    val furySFallCombat = FeatDef(
        id = "combat_fury_s_fall_combat",
        name = "Fury’s Fall",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_trip"),
        ),
        benefit = "Prerequisite: Improved Trip . When making a trip attack , add your Dexterity bonus to your CMB .",
    )
    val furySSnareCombat = FeatDef(
        id = "combat_fury_s_snare_combat",
        name = "Fury’s Snare",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_fury_s_fall_combat"),
            Prerequisite.HasFeat("improved_trip"),
        ),
        benefit = "Prerequisite: Fury’s Fall , Improved Trip . If you successfully use a whip to trip a foe, you can choose to drop your whip . Your tripped target gains the entangled condition. The target can break free of the whip by making a DC 10 Strength check or a DC 15 Escape Artist check (add the enhancement bonus of the whip to these DCs), or by using a full-round action to disentangle himself. Escaping the whip by making a Strength check means the whip gains the broken condition . If the whip has a magical quality such as flaming , apply this quality’s damage to the target every round on your turn.",
    )
    val gangUpCombat = FeatDef(
        id = "combat_gang_up_combat",
        name = "Gang Up",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise . You are considered to be flanking an opponent if at least two of your allies are threatening that opponent, regardless of your actual positioning. You must be positioned opposite an ally to flank an opponent.",
    )
    val gateBreakerCombat = FeatDef(
        id = "combat_gate_breaker_combat",
        name = "Gate Breaker",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("improved_sunder"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Str 13, Improved Sunder , Power Attack , base attack bonus +1. Whenever you would deal damage to an object, you deal normal damage plus an additional amount equal to your Strength modifier. This applies to both unattended objects and those you damage as part of a successful sunder combat maneuver check.",
    )
    val ghostslayerCombat = FeatDef(
        id = "combat_ghostslayer_combat",
        name = "Ghostslayer",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
            Prerequisite.HasSkillRanks("knowledge_religion", 1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, Knowledge (religion) 1 rank. As a swift action , you can imbue a weapon you wield with spiritual energies for 1 round. An imbued weapon damages incorporeal creatures as though it were magical. If the imbued weapon has an enhancement bonus of +2 or greater, it functions as a ghost touch weapon.",
    )
    val giantKillerCombatDwarf = FeatDef(
        id = "combat_giant_killer_combat_dwarf",
        name = "Giant Killer",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("cleave"),
            Prerequisite.HasFeat("combat_goblin_cleaver_combat_dwarf"),
            Prerequisite.HasFeat("combat_orc_hewer_combat_dwarf"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasFeat("strike_back"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Str 13, Cleave , Goblin Cleaver , Orc Hewer , Power Attack , Strike Back , base attack bonus +11, dwarf . This functions as Goblin Cleaver , but your additional attacks can be made against creatures one size category larger than you or smaller. In addition, any such attacks made against humanoids ( giant ) gain a +2 circumstance bonus on attack rolls .",
    )
    val giantslayingTeamCombatTeamwork = FeatDef(
        id = "combat_giantslaying_team_combat_teamwork",
        name = "Giantslaying Team",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Dex 13, Dodge , Mobility , base attack bonus +4, defensive training racial trait. Whenever a foe with the giant subtype you threaten misses with an attack of opportunity against an ally with this feat, you can make a melee attack against that giant as an immediate action .",
    )
    val giantSCrushCombat = FeatDef(
        id = "combat_giant_s_crush_combat",
        name = "Giant’s Crush",
        types = setOf(FeatType.COMBAT, FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasFeat("vital_strike"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Str 13, Power Attack , Vital Strike , base attack bonus +6, giant subtype . If you hit a creature at least one size category smaller than you with a melee attack while using both Power Attack and Vital Strike , the creature that you attacked is also knocked prone . A successful Reflex save negates this effect (DC = 10 + your base attack bonus ). You must choose to use this feat before making the attack roll . This effect stacks with the effect of Giant’s Wallop .",
    )
    val giantSSmashCombat = FeatDef(
        id = "combat_giant_s_smash_combat",
        name = "Giant’s Smash",
        types = setOf(FeatType.COMBAT, FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
        ),
        benefit = "Prerequisite: Str 13, Power Attack , giant subtype . When you attack an inanimate, unattended object, you ignore the first 5 points of its hardness . You also receive a +5 bonus on Strength checks to knock down or break open doors.",
    )
    val giantSWallopCombat = FeatDef(
        id = "combat_giant_s_wallop_combat",
        name = "Giant’s Wallop",
        types = setOf(FeatType.COMBAT, FeatType.MONSTER),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasFeat("vital_strike"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Str 13, Power Attack , Vital Strike , base attack bonus +6, giant subtype . If you hit a creature at least one size category smaller than you with a melee attack while using both Power Attack and Vital Strike , the creature you attacked is also dazed for 1 round. A successful Fortitude save negates this effect (DC = 10 + your base attack bonus ). You must choose to use this feat before making the attack roll . This effect stacks with the effect of Giant’s Crush .",
    )
    val gloomStrikeCombatFetchling = FeatDef(
        id = "combat_gloom_strike_combat_fetchling",
        name = "Gloom Strike",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("blind_fight"),
        ),
        benefit = "Prerequisite: Blind-Fight , fetchling When you are within an area of dim light or darkness, you gain a +1 bonus on attack rolls against enemies that are also within dim light or darkness.",
    )
    val gnomeWeaponFocusCombatGnome = FeatDef(
        id = "combat_gnome_weapon_focus_combat_gnome",
        name = "Gnome Weapon Focus",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, gnome , proficient with all martial weapons. You gain a +1 bonus on attack rolls with gnome weapons (weapons with “gnome” in the title).",
    )
    val goblinCleaverCombatDwarf = FeatDef(
        id = "combat_goblin_cleaver_combat_dwarf",
        name = "Goblin Cleaver",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("cleave"),
            Prerequisite.HasFeat("power_attack"),
        ),
        benefit = "Prerequisite: Str 13, Cleave , Power Attack , dwarf . When using Cleave or Great Cleave , if your initial attack hits, you may take your additional attacks against any creature smaller than you that you threaten; your targets need not be adjacent to one another. Additional attacks you make against humanoids ( goblinoid ) gain a +2 circumstance bonus on attack rolls .",
    )
    val goblinGunslingerCombatGoblin = FeatDef(
        id = "combat_goblin_gunslinger_combat_goblin",
        name = "Goblin Gunslinger",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        benefit = "Prerequisite: Goblin . You can wield Medium firearms without taking the penalty for an inappropriately sized weapon. You take a –2 penalty when using an inappropriately sized weapon.",
    )
    val goreFiendCombat = FeatDef(
        id = "combat_gore_fiend_combat",
        name = "Gore Fiend",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("barbarian_rage"),
        ),
        benefit = "Prerequisite: Half-orc or orc , rage class feature. When you are raging and you confirm a critical hit with a melee weapon or suffer a critical hit yourself (whether by a melee weapon, spell, or ranged weapon), you regain 1 round of rage.",
    )
    val goryFinishCombat = FeatDef(
        id = "combat_gory_finish_combat",
        name = "Gory Finish",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("dazzling_display"),
            Prerequisite.HasFeat("weapon_focus"),
        ),
        benefit = "Prerequisite: Dazzling Display , Weapon Focus . When you use the attack action, you can use a weapon with which you have Weapon Focus to make a single attack at your highest base attack bonus . If you reduce your target to negative hit points , you can spend a swift action to make an Intimidate check to demoralize all foes within 30 feet who could see your attack.",
    )
    val gotYourBackCombatTeamwork = FeatDef(
        id = "combat_got_your_back_combat_teamwork",
        name = "Got Your Back",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise . If you successfully use the aid another action to give an ally who also has this feat a +2 bonus to AC against an opponent’s next attack, the ally is also not considered flanked or flat-footed against that opponent until the beginning of your next turn. You can use aid another to grant an ally a +2 bonus to AC against the next attack from an adjacent foe.",
    )
    val grabbingDragCombat = FeatDef(
        id = "combat_grabbing_drag_combat",
        name = "Grabbing Drag",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_grabbing_style_combat_style"),
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.MinBaseAttackBonus(8),
            Prerequisite.HasClassLevel("brawler", 4),
            Prerequisite.HasClassLevel("monk", 4),
        ),
        benefit = "Prerequisite: Grabbing Style , Improved Grapple ; base attack bonus +8, brawler level 4th, or monk level 4th. When you are using Grabbing Style , if you use the move grapple action, you can move both yourself and a single target that you’re grappling your full speed instead of half your speed. After you have done so, you can use a move action to move yourself and the target of your grapple half your speed without needing to attempt an additional combat maneuver check. You cannot use this feat if you are grappling two targets.",
    )
    val grabbingMasterCombat = FeatDef(
        id = "combat_grabbing_master_combat",
        name = "Grabbing Master",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_grabbing_drag_combat"),
            Prerequisite.HasFeat("combat_grabbing_style_combat_style"),
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.MinBaseAttackBonus(12),
            Prerequisite.HasClassLevel("brawler", 8),
            Prerequisite.HasClassLevel("monk", 8),
        ),
        benefit = "Prerequisite: Grabbing Drag , Grabbing Style , Improved Grapple ; base attack bonus +12, brawler level 8th, or monk level 8th. When you are grabbing two opponents while using Grabbing Style , you can use your grapple to move or damage one or both opponents you are grappling , instead of just one.",
    )
    val grabbingStyleCombatStyle = FeatDef(
        id = "combat_grabbing_style_combat_style",
        name = "Grabbing Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.MinBaseAttackBonus(6),
            Prerequisite.HasClassFeature("monk_flurry_of_blows"),
        ),
        benefit = "Prerequisite: Improved Grapple ; base attack bonus +6, brawler’s flurry class feature, or flurry of blows class feature. When you use this style, you do not take a –4 penalty on combat maneuver checks to grapple a foe with only one hand. Additionally, you do not lose your Dexterity bonus to AC while pinning an opponent. Without two hands free, you take a –4 penalty on the combat maneuver roll to grapple a foe. While pinning a foe, you lose your Dexterity bonus to AC.",
    )
    val gracefulStealCombat = FeatDef(
        id = "combat_graceful_steal_combat",
        name = "Graceful Steal",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("combat_agile_maneuvers_combat"),
            Prerequisite.HasFeat("combat_improved_steal_combat"),
            Prerequisite.HasSkillRanks("sleight_of_hand", 3),
        ),
        benefit = "Prerequisite: Dex 13, Agile Maneuvers , Improved Steal , Sleight of Hand 3 ranks. When attempting Sleight of Hand checks to lift or palm objects, you can use your Combat Maneuver Bonus for a steal combat maneuver in place of your Sleight of Hand modifier, though if you do so, you must use your Dexterity modifier and not your Strength modifier. You can steal items with the steal combat maneuver even if they are hidden in a bag or pack (provided you can reach the item within), but the opponent gains at least a +5 bonus to its CMD (as for a fastened object) in this case.",
    )
    val graspingStrikeCombat = FeatDef(
        id = "combat_grasping_strike_combat",
        name = "Grasping Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("vital_strike"),
            Prerequisite.HasSkillRanks("knowledge_nature", 5),
        ),
        benefit = "Prerequisite: Nature Magic or the ability to cast druid or ranger spells; Vital Strike , Knowledge (nature) 5 ranks. When you use Vital Strike (or Improved Vital Strike or Greater Vital Strike ), you cause the foliage in the area to reach out and entangle your foe (as the condition) if it fails a Reflex save (DC = 10 + 1/2 your character level + your Wisdom modifier). The effect lasts for 1 minute or until the enemy breaks free with a successful Strength check or an Escape Artist check (DC = the effect’s saving throw DC), whichever comes first.",
    )
    val greatHatredCombatGnome = FeatDef(
        id = "combat_great_hatred_combat_gnome",
        name = "Great Hatred",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        benefit = "Prerequisite: Gnome , hatred racial trait. You gain an additional +1 bonus on melee and thrown weapon attacks against targets of your hatred racial trait.",
    )
    val greaterBeastHunterCombat = FeatDef(
        id = "combat_greater_beast_hunter_combat",
        name = "Greater Beast Hunter",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_beast_hunter_combat"),
            Prerequisite.HasFeat("combat_improved_beast_hunter_combat"),
            Prerequisite.MinBaseAttackBonus(6),
            Prerequisite.HasSkillRanks("knowledge_nature", 6),
        ),
        benefit = "Prerequisite: Beast Hunter ; Improved Beast Hunter ; base attack bonus +6; Knowledge (nature) or Survival 6 ranks. If you are surprised by an animal native to the terrain you have chosen for Beast Hunter , you can act normally in the surprise round, though you are still considered flat-footed until it is your turn to act. You also gain a +4 bonus to confirm critical threats against animals native to the terrain you have chosen. If you have selected Beast Hunter multiple times, you gain the benefits of this feat for all of the terrains you have chosen for those feats.",
    )
    val greaterBlindFightCombat = FeatDef(
        id = "combat_greater_blind_fight_combat",
        name = "Greater Blind-Fight",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("perception", 15),
            Prerequisite.HasFeat("combat_improved_blind_fight_combat"),
        ),
        benefit = "Prerequisite: Perception 15 ranks, Improved Blind-Fight . Your melee attacks ignore the miss chance for less than total concealment , and you treat opponents with total concealment as if they had normal concealment (20% miss chance instead of 50%). You may still reroll a miss chance percentile roll as normal. The Greater Blind-Fight feat is of no use against a character who is the subject of a blink spell.",
    )
    val greaterDirtyTrickCombat = FeatDef(
        id = "combat_greater_dirty_trick_combat",
        name = "Greater Dirty Trick",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_improved_dirty_trick_combat"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Dirty Trick , base attack bonus +6. You receive a +2 bonus on checks made to attempt a dirty trick. This bonus stacks with the bonus granted by Improved Dirty Trick . Whenever you successfully perform a dirty trick, the penalty lasts for 1d4 rounds, plus 1 round for every 5 by which your attack exceeds the target’s CMD . In addition, removing the condition requires the target to spend a standard action . The condition imposed by a dirty trick lasts for 1 round plus 1 round for every 5 by which your attack exceeds the target’s CMD . Removing the condition requires the target to spend a move action .",
    )
    val greaterDragCombat = FeatDef(
        id = "combat_greater_drag_combat",
        name = "Greater Drag",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("combat_improved_drag_combat"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Str 13, Improved Drag, Power Attack , base attack bonus +6. You receive a +2 bonus on checks made to drag a foe. This bonus stacks with the bonus granted by Improved Drag . Whenever you drag a foe, his movement provokes attacks of opportunity from all of your allies (but not you). Creatures moved by drag do not provoke attacks of opportunity .",
    )
    val greaterRendingFuryCombat = FeatDef(
        id = "combat_greater_rending_fury_combat",
        name = "Greater Rending Fury",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_improved_rending_fury_combat"),
            Prerequisite.HasFeat("combat_rending_fury_combat"),
            Prerequisite.MinBaseAttackBonus(12),
        ),
        benefit = "Prerequisite: Improved Rending Fury , Rending Fury , base attack bonus +12, rend special attack. Whenever you rend an opponent, you deal 1d6 bleed damage to that opponent. This is an addition to the effects of the rend .",
    )
    val greaterRepositionCombat = FeatDef(
        id = "combat_greater_reposition_combat",
        name = "Greater Reposition",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_improved_reposition_combat"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Reposition, base attack bonus +6. You receive a +2 bonus on checks made to reposition a foe. This bonus stacks with the bonus granted by Improved Reposition . Whenever you reposition a foe, his movement provokes attacks of opportunity from all of your allies (but not you). Creatures moved by reposition do not provoke attacks of opportunity .",
    )
    val greaterShieldSpecializationCombat = FeatDef(
        id = "combat_greater_shield_specialization_combat",
        name = "Greater Shield Specialization",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("greater_shield_focus"),
            Prerequisite.HasFeat("shield_focus"),
            Prerequisite.HasClassLevel("fighter", 12),
        ),
        benefit = "Prerequisite: Proficiency with selected shield, Greater Shield Focus , Shield Focus , Shield Specialization with selected shield, fighter level 12th. Choose one type of shield (buckler, light, heavy, or tower shield) for which you possess the Shield Specialization feat. With the selected shield, you gain a +2 bonus to your Armor Class against critical hit confirmation rolls (this bonus stacks with that from Shield Specialization). In addition, once per day you may negate a critical hit , and damage is instead rolled normally. You can gain this feat multiple times. Its effects do not stack. Each time you take the feat, it applies to a new type of shield.",
    )
    val greaterSnapShotCombat = FeatDef(
        id = "combat_greater_snap_shot_combat",
        name = "Greater Snap Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 17),
            Prerequisite.HasFeat("combat_improved_snap_shot_combat"),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("rapid_shot"),
            Prerequisite.HasFeat("combat_snap_shot_combat"),
            Prerequisite.MinBaseAttackBonus(12),
        ),
        benefit = "Prerequisite: Dex 17, Improved Snap Shot , Point-Blank Shot , Rapid Shot , Snap Shot , base attack bonus +12. Whenever you make an attack of opportunity using a ranged weapon and hit, you gain a +2 bonus on the damage roll and a +2 bonus on rolls to confirm a critical hit with that attack. These bonuses increase to +4 when you have base attack bonus +16, and to +6 when you have base attack bonus +20.",
    )
    val greaterSpringAttackCombat = FeatDef(
        id = "combat_greater_spring_attack_combat",
        name = "Greater Spring Attack",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 17),
            Prerequisite.HasFeat("general_acrobatic_steps"),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("combat_improved_spring_attack_combat"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.HasFeat("nimble_moves"),
            Prerequisite.HasFeat("spring_attack"),
            Prerequisite.MinBaseAttackBonus(16),
        ),
        benefit = "Prerequisite: Dex 17, Acrobatic Steps , Dodge , Improved Spring Attack , Mobility , Nimble Moves , Spring Attack , base attack bonus +16. When you use Spring Attack , you can select three targets to attack during your movement instead of one. The second attack made this way is made at your full base attack bonus – 5, and the third attack made this way is made at your full base attack bonus – 10. All restrictions of Spring Attack apply to each target, and your movement does not provoke attacks of opportunity from any of your targets. You can’t target the same creature more than once. A monk of at least 18th level can select this feat as a monk bonus feat, but only if he has Improved Spring attack and Spring Attack .",
    )
    val greaterStealCombat = FeatDef(
        id = "combat_greater_steal_combat",
        name = "Greater Steal",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_improved_steal_combat"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Steal , base attack bonus +6. You receive a +2 bonus on checks made to steal an item from a foe. This bonus stacks with the bonus granted by Improved Steal . If you successfully steal an item from a foe during combat, it does not notice the theft until after combat is over or if it attempts to use the missing item. Creatures automatically notice items taken from them through the steal combat maneuver .",
    )
    val greaterWeaponOfTheChosenCombat = FeatDef(
        id = "combat_greater_weapon_of_the_chosen_combat",
        name = "Greater Weapon of the Chosen",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_improved_weapon_of_the_chosen_combat"),
            Prerequisite.HasFeat("combat_weapon_of_the_chosen_combat"),
        ),
        benefit = "Prerequisite: Improved Weapon of the Chosen , Weapon Focus with deity’s favored weapon, Weapon of the Chosen , worship and receive spells from a deity. When you use your deity’s favored weapon to attempt a single attack with the attack action, you roll two dice for your attack roll and take the higher result. You do not need to use your Weapon of the Chosen feat to gain this feat’s benefit. As usual, the reroll does not apply to any confirmation rolls.",
    )
    val greaterWhipMasteryCombat = FeatDef(
        id = "combat_greater_whip_mastery_combat",
        name = "Greater Whip Mastery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_improved_whip_mastery_combat"),
            Prerequisite.HasFeat("combat_whip_mastery_combat"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Improved Whip Mastery , Weapon Focus (whip), Whip Mastery , base attack bonus +8. You are so quick with your whip that you never drop it due to a failed disarm or trip combat maneuver attempt. Further, you gain the ability to grapple using your whip. To do so, use the normal grapple rules with the following changes.",
    )
    val greaterWildingStrikeCombat = FeatDef(
        id = "combat_greater_wilding_strike_combat",
        name = "Greater Wilding Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 18),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_improved_wilding_strike_combat"),
            Prerequisite.HasFeat("general_wilding"),
            Prerequisite.HasFeat("combat_wilding_strike_combat"),
            Prerequisite.MinBaseAttackBonus(16),
        ),
        benefit = "Prerequisite: Str 18, Improved Unarmed Strike , Improved Wilding Strike , Wilding , Wilding Strike , base attack bonus +16. The damage die of your unarmed strikes increases to 1d10 (or 1d8 if you are Small). This does not stack with any other effects that increase the damage die of your unarmed strikes, including levels in classes such as monk . Increases to your actual size category (such as enlarge person ) still increase your damage die as normal.",
    )
    val grudgeFighterCombatOrc = FeatDef(
        id = "combat_grudge_fighter_combat_orc",
        name = "Grudge Fighter",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        benefit = "Prerequisite: Orc . You gain a +1 morale bonus on attack and damage rolls made against any creature that attacked you in the current combat.",
    )
    val gruesomeSlaughterCombat = FeatDef(
        id = "combat_gruesome_slaughter_combat",
        name = "Gruesome Slaughter",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("intimidating_prowess"),
            Prerequisite.HasFeat("combat_killing_flourish_combat"),
            Prerequisite.HasSkillRanks("intimidate", 11),
            Prerequisite.HasClassLevel("slayer", 11),
        ),
        benefit = "Prerequisite: Intimidating Prowess , Killing Flourish , Intimidate 11 ranks, slayer level 11th. Creatures you demoralize by using the Killing Flourish feat must succeed at a Fortitude save (DC = 10 + 1/2 your character level + the higher of your Strength or Dexterity modifier) or become sickened for 1 minute.",
    )
    val halflingSlingerCombat = FeatDef(
        id = "combat_halfling_slinger_combat",
        name = "Halfling Slinger",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Halfling . You gain a +1 racial bonus on attack rolls made using a sling.",
    )
    val hamatulaGraspCombat = FeatDef(
        id = "combat_hamatula_grasp_combat",
        name = "Hamatula Grasp",
        types = setOf(FeatType.COMBAT),
        benefit = "You deal terrible damage to impaled foes.",
    )
    val hamatulaStrikeCombat = FeatDef(
        id = "combat_hamatula_strike_combat",
        name = "Hamatula Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.MinBaseAttackBonus(7),
        ),
        benefit = "Prerequisite: Improved Grapple , Strength 13, Base Attack Bonus +7. Whenever you damage an opponent with a piercing weapon, you can immediately make a grapple check; success means the opponent is impaled on your weapon and you both gain the grappled condition. While the opponent is impaled, as an attack action you may make a grapple check on your turn at a -4 penalty to damage the opponent with your weapon, even if your weapon cannot normally be used in a grapple . You can only attack with an unarmed strike, natural weapon, or light weapon against opponents you are grappling .",
    )
    val hamatulatsuCombat = FeatDef(
        id = "combat_hamatulatsu_combat",
        name = "Hamatulatsu",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Prerequisite: Improved Unarmed Strike , Weapon Focus ( unarmed strike ). Your unarmed attacks can deal either bludgeoning or piercing damage. You decide which type of damage you deal whenever you attack a foe, but you may only choose one type at a time. If you critically hit a foe with your unarmed strike while doing piercing damage, the additional pain caused by the strike causes the foe to become sickened for 1 round (or staggered for 1 round if the target is already sickened ). Multiple critical hits in a round against a single foe do not increase the duration of the sickened or staggered condition. Hamatulatsu may be selected as a substitute bonus feat at 6th level by a monk even if the monk does not otherwise meet the prerequisites. This fighting style is normally only taught to women of a specific fighting school. If using the optional Stamina Pool rules , the following trick may be used with this feat. Combat Trick : By spending 5 stamina points, you can treat a hit with an unarmed strike as a critical hit for the purpose of determining the benefits that you gain from Hamatulatsu.",
    )
    val hammerTheGapCombat = FeatDef(
        id = "combat_hammer_the_gap_combat",
        name = "Hammer the Gap",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Base attack bonus +6. When you take a full-attack action, each consecutive hit against the same opponent deals extra damage equal to the number of previous consecutive hits you have made against that opponent this turn. This damage is multiplied on a critical hit .",
    )
    val hardHeadedCombatDwarf = FeatDef(
        id = "combat_hard_headed_combat_dwarf",
        name = "Hard-headed",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, dwarf . You gain a +1 bonus on attack rolls and combat maneuver checks made using a helmet. You receive a +2 bonus on saves against spells and special abilities that cause you to become staggered or stunned .",
    )
    val harryingPartnersCombatTeamwork = FeatDef(
        id = "combat_harrying_partners_combat_teamwork",
        name = "Harrying Partners",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Any teamwork feat , base attack bonus +6. When you successfully use the aid another action to improve the Armor Class or attack roll of an ally who also has this feat, the benefit from aid another lasts until the beginning of your next turn. The bonus granted by aid another either grants your ally a +2 bonus on her next attack roll against an opponent or grants your ally a +2 bonus to AC against that opponent’s next attack made before the beginning of your next turn.",
    )
    val hauntedGnomeCombat = FeatDef(
        id = "combat_haunted_gnome_combat",
        name = "Haunted Gnome",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasSkillRanks("knowledge_arcana", 1),
        ),
        benefit = "Prerequisite: Cha 13, gnome magic racial trait, Knowledge (arcana) 1 rank. You add haunted fey aspect to your list of gnome magic spell-like abilities , and you can use this spell-like ability twice per day.",
    )
    val hauntedGnomeAssaultCombat = FeatDef(
        id = "combat_haunted_gnome_assault_combat",
        name = "Haunted Gnome Assault",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasFeat("combat_haunted_gnome_combat"),
            Prerequisite.HasSkillRanks("knowledge_arcana", 3),
        ),
        benefit = "Prerequisite: Cha 13, gnome magic racial trait, Haunted Gnome , Knowledge (arcana) 3 ranks. You gain one use of your gnome magic that is independent of your gnome magic spell-like abilities . When you wish to cast a gnome magic spell-like ability for which you have no daily uses remaining, you can expend this independent use to do so.",
    )
    val hauntedGnomeShroudCombat = FeatDef(
        id = "combat_haunted_gnome_shroud_combat",
        name = "Haunted Gnome Shroud",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasFeat("combat_haunted_gnome_combat"),
            Prerequisite.HasFeat("combat_haunted_gnome_assault_combat"),
            Prerequisite.HasSkillRanks("knowledge_arcana", 6),
        ),
        benefit = "Prerequisite: Cha 13, gnome magic racial trait, Haunted Gnome , Haunted Gnome Assault , Knowledge (arcana) 6 ranks. You gain another independent use of your gnome magic like that which Haunted Gnome Assault grants. Further, while you are under the effect of haunted fey aspect , you also have concealment (20% miss chance) against an opponent until that opponent deals you damage.",
    )
    val hellcatPounceCombat = FeatDef(
        id = "combat_hellcat_pounce_combat",
        name = "Hellcat Pounce",
        types = setOf(FeatType.COMBAT),
        benefit = "You attack unsuspecting foes twice.",
    )
    val heroicLeaderCombat = FeatDef(
        id = "combat_heroic_leader_combat",
        name = "Heroic Leader",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13; any combat feat ; ability to gain an animal companion , cohort , eidolon , familiar , or mount. Your animal companion , cohort , eidolon , familiar , or mount doesn’t count as threatening your opponent for the purposes of feats that require you to be the only character threatening a target. Allies with Hit Dice equal to or less than 1/2 your own Hit Dice don’t count as threatening opponents for the purposes of such feats.",
    )
    val hexStrikeCombat = FeatDef(
        id = "combat_hex_strike_combat",
        name = "Hex Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("witch_hex"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Prerequisite: Hex class feature, Improved Unarmed Strike . When you gain this feat, choose one hex that you can use to affect no more than one opponent. If you make a successful unarmed strike against an opponent, in addition to dealing your unarmed strike damage, you can use a swift action to deliver the effects of the chosen hex to that opponent. Doing so does not provoke attacks of opportunity . You can take this feat multiple times. Each time you take it, you apply it to a different qualifying hex.",
    )
    val holdTheBladeCombat = FeatDef(
        id = "combat_hold_the_blade_combat",
        name = "Hold the Blade",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_disarm"),
            Prerequisite.MinBaseAttackBonus(10),
        ),
        benefit = "Prerequisite: Improved Disarm , base attack bonus +10. Whenever an enemy deals damage to you with a melee weapon as part of a flanking attack or sneak attack , you can make a combat maneuver check to disarm against that opponent as an immediate action . You must have at least one hand free when you use this feat. When you use this feat, you take a –4 penalty to your AC until your next turn. You can only use this feat once per round.",
    )
    val horrificGorgingCombatMonster = FeatDef(
        id = "combat_horrific_gorging_combat_monster",
        name = "Horrific Gorging",
        types = setOf(FeatType.COMBAT, FeatType.MONSTER),
        benefit = "Prerequisite: Bite attack, Large or larger, swallow whole universal monster ability. As a full-round action , you can completely consume a dead , unconscious , paralyzed , or otherwise helpless humanoid creature that you could normally swallow with your swallow whole ability. When you do, you deal bite damage as a critical hit and swallow the humanoid as your swallow whole special ability.",
    )
    val horseMasterCombat = FeatDef(
        id = "combat_horse_master_combat",
        name = "Horse Master",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("cavalier_expert_trainer"),
            Prerequisite.HasSkillRanks("ride", 6),
        ),
        benefit = "Prerequisite: Expert trainer class feature, Ride 6 ranks. Use your character level to determine your effective druid level for determining the powers and abilities of your mount. You use your cavalier level to determine your effective druid level for determining the powers and abilities of your mount.",
    )
    val impactCriticalShotCombatCritical = FeatDef(
        id = "combat_impact_critical_shot_combat_critical",
        name = "Impact Critical Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Dex 13, Point-Blank Shot , base attack bonus +9. Whenever you score a critical hit with a ranged attack, in addition to the normal damage your attack deals, if your confirmation roll exceeds your opponent’s CMD , you can push your opponent back as if from the bull rush combat maneuver or knock that target prone as if from a trip combat maneuver . If you choose to bull rush , you cannot move with the target. Your maneuver does not provoke an attack of opportunity . You must perform a bull rush combat maneuver to bull rush an opponent, and you must perform a trip combat maneuver to trip an opponent.",
    )
    val impalingCriticalCombatCritical = FeatDef(
        id = "combat_impaling_critical_combat_critical",
        name = "Impaling Critical",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("critical_focus"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Critical Focus , Weapon Specialization with selected piercing melee weapon, base attack bonus +11. Whenever you score a critical hit with the selected piercing melee weapon, you can impale your opponent on your weapon. While your opponent is impaled in this way, each time he starts his turn, you deal damage equal to your weapon’s damage dice plus the extra damage dice from your weapon’s properties. As an immediate action , you can pull your weapon out of your opponent. If your opponent is ever outside your reach, you must spend a free action to let go of your weapon or pull it out of him. Your opponent can also spend a move action to pull your weapon out. When the weapon comes out, your opponent takes damage as if starting his turn impaled. While you impale your opponent with your weapon, you cannot use it to attack, and you must hold on to it.",
    )
    val improvedArmorFocusCombat = FeatDef(
        id = "combat_improved_armor_focus_combat",
        name = "Improved Armor Focus",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_armor_focus_combat"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Armor Focus , base attack bonus +6, proficiency with selected armor. The armor check penalty of the selected armor decreases by 1 (to a minimum of 0). You also use your character level in place of your base attack bonus for the purpose of armor mastery feat prerequisites. You can gain this feat multiple times. Its effects do not stack. Each time you take the feat, it applies to a new type of armor.",
    )
    val improvedAwesomeBlowCombat = FeatDef(
        id = "combat_improved_awesome_blow_combat",
        name = "Improved Awesome Blow",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("combat_awesome_blow"), Prerequisite.HasClassFeature("brawler_awesome_blow"))),
            Prerequisite.HasFeat("power_attack"),
        ),
        benefit = "Prerequisite: Str 13; Awesome Blow or awesome blow class feature; Power Attack You receive a +2 bonus on checks to perform an awesome blow combat maneuver . You also gain a +2 bonus to your combat maneuver defense whenever an opponent tries to perform an awesome blow combat maneuver against you. Whenever you successfully perform an awesome blow combat maneuver , your opponent’s movement provokes attacks of opportunity from all your allies (but not you). Creatures moved by awesome blow do not provoke attacks of opportunity .",
    )
    val improvedBeastHunterCombat = FeatDef(
        id = "combat_improved_beast_hunter_combat",
        name = "Improved Beast Hunter",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_beast_hunter_combat"),
            Prerequisite.MinBaseAttackBonus(3),
            Prerequisite.HasSkillRanks("knowledge_nature", 3),
        ),
        benefit = "Prerequisite: Beast Hunter; base attack bonus +3; Knowledge (nature) or Survival 3 ranks. When fighting animals that are at least one size category larger than you and that are native to the terrain you have chosen with Beast Hunter, you gain a +4 bonus on combat maneuver checks and a +4 to your CMD against such animals ‘ attempts to use combat maneuvers against you. Additionally, you gain a +2 bonus on Reflex saves against attacks by the animal that allow a Reflex save (such as attempting to avoid a trample attack). If you have selected Beast Hunter multiple times, you gain this benefit for all of the terrains you have chosen for those feats.",
    )
    val improvedBlindFightCombat = FeatDef(
        id = "combat_improved_blind_fight_combat",
        name = "Improved Blind-Fight",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("perception", 10),
            Prerequisite.HasFeat("blind_fight"),
        ),
        benefit = "Prerequisite: Perception 10 ranks, Blind-Fight . Your melee attacks ignore the miss chance for less than total concealment . You may still reroll your miss chance percentile roll for total concealment . If you successfully pinpoint an invisible or hidden attacker within 30 feet, that attacker gets no advantages related to hitting you with ranged attacks. That is, you don’t lose your Dexterity bonus to Armor Class , and the attacker doesn’t get the usual +2 bonus for being invisible . The Improved Blind-Fight feat is of no use against a character who is the subject of a blink spell.",
    )
    val improvedBraveryCombat = FeatDef(
        id = "combat_improved_bravery_combat",
        name = "Improved Bravery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, bravery class feature. Add your bravery bonus against all mind-affecting effects instead of just against fear.",
    )
    val improvedChargingHurlerCombat = FeatDef(
        id = "combat_improved_charging_hurler_combat",
        name = "Improved Charging Hurler",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_charging_hurler_combat"),
            Prerequisite.HasFeat("point_blank_shot"),
        ),
        benefit = "Prerequisite: Charging Hurler , Point-Blank Shot . When you use Charging Hurler , your target can be at any range up to your weapon’s maximum range. If your target is within 30 feet, you gain a +2 bonus on damage rolls. Using Charging Hurler requires you to end your movement within 30 feet of your opponent.",
    )
    val improvedCleavingFinishCombat = FeatDef(
        id = "combat_improved_cleaving_finish_combat",
        name = "Improved Cleaving Finish",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("cleave"),
            Prerequisite.HasFeat("combat_cleaving_finish_combat"),
            Prerequisite.HasFeat("great_cleave"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Str 13, Cleave , Cleaving Finish , Great Cleave , Power Attack , base attack bonus +6. You can use Cleaving Finish any number of times per round.",
    )
    val improvedDevastatingStrikeCombat = FeatDef(
        id = "combat_improved_devastating_strike_combat",
        name = "Improved Devastating Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_devastating_strike_combat"),
            Prerequisite.HasFeat("vital_strike"),
            Prerequisite.MinBaseAttackBonus(13),
        ),
        benefit = "Prerequisite: Devastating Strike , Vital Strike , base attack bonus +13. Whenever you use Vital Strike , Improved Vital Strike , or Greater Vital Strike , you gain a bonus on attack rolls to confirm a critical hit equal to the bonus on damage rolls you gain from Devastating Strike.",
    )
    val improvedDirtyTrickCombat = FeatDef(
        id = "combat_improved_dirty_trick_combat",
        name = "Improved Dirty Trick",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise . You do not provoke an attack of opportunity when performing a dirty trick combat maneuver . In addition, you receive a +2 bonus on checks made to attempt a dirty trick. You also receive a +2 bonus to your Combat Maneuver Defense when an opponent tries a dirty trick on you. You provoke an attack of opportunity when performing a dirty trick combat maneuver .",
    )
    val improvedDragCombat = FeatDef(
        id = "combat_improved_drag_combat",
        name = "Improved Drag",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Str 13, Power Attack , base attack bonus +1. You do not provoke an attack of opportunity when performing a drag combat maneuver . In addition, you receive a +2 bonus on checks made to drag a foe. You also receive a +2 bonus to your Combat Maneuver Defense when an opponent tries to drag you. You provoke an attack of opportunity when performing a drag combat maneuver .",
    )
    val improvedFeintingFlurryCombat = FeatDef(
        id = "combat_improved_feinting_flurry_combat",
        name = "Improved Feinting Flurry",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 17),
            Prerequisite.HasClassFeature("monk_flurry_of_blows"),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_feinting_flurry_combat"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Dex 17, flurry of blows class feature, Combat Expertise , Feinting Flurry , base attack bonus +6. While using Feinting Flurry , if you successfully feint , your opponent is denied its Dexterity bonus to AC until the end of your turn. A successful feint causes your opponent to be denied its Dexterity bonus to AC against your next attack.",
    )
    val improvedFuryOfTheTaintedCombat = FeatDef(
        id = "combat_improved_fury_of_the_tainted_combat",
        name = "Improved Fury of the Tainted",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasFeat("combat_fury_of_the_tainted_combat"),
            Prerequisite.MinBaseAttackBonus(8),
            Prerequisite.HasClassFeature("barbarian_rage"),
        ),
        benefit = "Prerequisite: Cha 13, Fury of the Tainted , base attack bonus +8, rage class feature, tiefling . While raging , you gain spell resistance equal to 10 + your class level against spells with the [good] descriptor.",
    )
    val improvedImpalingCriticalCombatCritical = FeatDef(
        id = "combat_improved_impaling_critical_combat_critical",
        name = "Improved Impaling Critical",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_impaling_critical_combat_critical"),
            Prerequisite.HasFeat("critical_focus"),
            Prerequisite.MinBaseAttackBonus(13),
        ),
        benefit = "Prerequisite: Impaling Critical , Critical Focus , Weapon Specialization with selected piercing melee weapon, base attack bonus +13. While you are using Impaling Critical to impale an opponent, and you are still holding onto that weapon, that opponent must succeed at a grapple combat maneuver check against you to pull your weapon out. If you have let go of your weapon, the impaled opponent must spend a standard action to remove the weapon. Until the opponent pulls the weapon out, his speed in all modes is halved and his maneuverability, if any, is reduced by one step. When the weapon comes out, instead of dealing the damage normal for Impaling Critical, you can deal bleed damage equal to your weapon’s damage dice result once per round at the start of that opponent’s turn.",
    )
    val improvedKiThrowCombat = FeatDef(
        id = "combat_improved_ki_throw_combat",
        name = "Improved Ki Throw",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_bull_rush"),
            Prerequisite.HasFeat("combat_ki_throw_combat"),
        ),
        benefit = "Prerequisite: Improved Bull Rush , Ki Throw. When using the Ki Throw feat, you may throw your target into any square you threaten that is occupied by another creature. Make a bull rush combat maneuver check with a –4 penalty against the secondary target. If this check succeeds, the thrown creature lands prone in the secondary target’s square, while the secondary target is pushed back and knocked prone in an adjacent square. If the check fails, the thrown creature lands prone in the nearest square you threaten adjacent to the secondary target. A monk may take this as a bonus feat at 14th level.",
    )
    val improvedLowBlowCombatHalfling = FeatDef(
        id = "combat_improved_low_blow_combat_halfling",
        name = "Improved Low Blow",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Base attack bonus +4, halfling , low-blow racial trait. Your bonus to confirm critical hits against opponents larger than yourself improves to +2. Furthermore, once per day, after you fail to hit with a critical hit confirmation roll, you can reroll the confirmation roll, but must take the new result even if it is worse.",
    )
    val improvedParryCombat = FeatDef(
        id = "combat_improved_parry_combat",
        name = "Improved Parry",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise . Benefit(s) When you successfully parry a foe’s melee attack (with a dueling parry or the parry class feature), your next melee attack against the target does not allow the enemy to apply its Dexterity bonus to AC (if any). This attack must be made before the end of your next turn.",
    )
    val improvedRendingFuryCombat = FeatDef(
        id = "combat_improved_rending_fury_combat",
        name = "Improved Rending Fury",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_rending_fury_combat"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Rending Fury , base attack bonus +9, rend special attack. Whenever you successfully rend an opponent, you deal an extra 1d6 damage. This damage is not multiplied on a critical hit .",
    )
    val improvedRepositionCombat = FeatDef(
        id = "combat_improved_reposition_combat",
        name = "Improved Reposition",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise . You do not provoke an attack of opportunity when performing a reposition combat maneuver . In addition, you receive a +2 bonus on checks made to reposition a foe. You also receive a +2 bonus to your Combat Maneuver Defense when an opponent tries to reposition you. You provoke an attack of opportunity when performing a reposition combat maneuver .",
    )
    val improvedSecondChanceCombat = FeatDef(
        id = "combat_improved_second_chance_combat",
        name = "Improved Second Chance",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_second_chance_combat"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Second Chance , base attack bonus +11. When you reroll a missed attack using the Second Chance feat, you can still make the rest of your attacks that turn, albeit at a –5 penalty to each attack. When using the Second Chance feat, you must normally forgo the rest of your attacks that turn.",
    )
    val improvedShieldFocusCombat = FeatDef(
        id = "combat_improved_shield_focus_combat",
        name = "Improved Shield Focus",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("shield_focus"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Shield Focus , base attack bonus +6. You reduce the armor check penalty of any shield you are using by 1. You also use your character level in place of your base attack bonus for the purpose of shield mastery feat prerequisites.",
    )
    val improvedSidestepCombat = FeatDef(
        id = "combat_improved_sidestep_combat",
        name = "Improved Sidestep",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.HasFeat("combat_sidestep_combat"),
        ),
        benefit = "Prerequisite: Dex 15, Dodge , Mobility , Sidestep . After sidestepping an opponent’s missed attack using the Sidestep feat, you may still take a 5-foot step during your next turn, or you may move up to your full speed if you take an action to move during your next turn. If you use the Sidestep feat, you cannot take a 5-foot step during your next turn.",
    )
    val improvedSnapShotCombat = FeatDef(
        id = "combat_improved_snap_shot_combat",
        name = "Improved Snap Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("rapid_shot"),
            Prerequisite.HasFeat("combat_snap_shot_combat"),
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Dex 15, Point-Blank Shot , Rapid Shot , Snap Shot , Weapon Focus , base attack bonus +9. You threaten an additional 5 feet with Snap Shot . Making a ranged attack provokes attacks of opportunity .",
    )
    val improvedSpringAttackCombat = FeatDef(
        id = "combat_improved_spring_attack_combat",
        name = "Improved Spring Attack",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.HasFeat("nimble_moves"),
            Prerequisite.HasFeat("spring_attack"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Dex 15, Dodge , Mobility , Nimble Moves , Spring Attack , base attack bonus +9. When you use Spring Attack , you can select two targets to attack during your movement instead of one. The second attack made this way is made at your full base attack bonus – 5. All restrictions of Spring Attack apply to both targets, and your movement does not provoke attacks of opportunity from either target. You can’t target the same creature twice. A monk of at least 14th level can select this feat as a monk bonus feat, but only if he has Spring Attack .",
    )
    val improvedStealCombat = FeatDef(
        id = "combat_improved_steal_combat",
        name = "Improved Steal",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise . You do not provoke an attack of opportunity when performing a steal combat maneuver . In addition, you receive a +2 bonus on checks made to steal an item from a foe. You also receive a +2 bonus to your Combat Maneuver Defense when an opponent tries to steal an item from you. You provoke an attack of opportunity when performing a steal combat maneuver .",
    )
    val improvedSurpriseFollowThroughCombatOrcHalfOrc = FeatDef(
        id = "combat_improved_surprise_follow_through_combat_orc_half_orc",
        name = "Improved Surprise Follow-Through",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("cleave"),
            Prerequisite.HasFeat("great_cleave"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasFeat("combat_surprise_follow_through_combat_orc_half_orc"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Str 13, Cleave , Great Cleave , Power Attack , Surprise Follow Through , base attack bonus +8. When using Great Cleave , each opponent you attack on your turn (other than the first) is denied his Dexterity bonus against you.",
    )
    val improvedSwapPlacesCombatTeamwork = FeatDef(
        id = "combat_improved_swap_places_combat_teamwork",
        name = "Improved Swap Places",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_swap_places_combat_teamwork"),
        ),
        benefit = "Prerequisite: Swap Places . When you and your ally use Swap Places , your ally can be up to one size larger or smaller than you, and your movement into the ally’s square does not provoke an attack of opportunity . If your ally cannot fit into the space you had been occupying and there are no available adjacent squares to accommodate the rest of the ally’s space, the ally must squeeze. Alternatively, as part of its movement, the ally can attempt a bull rush combat maneuver against a creature that occupies a space your ally would occupy, but this bull rush cannot move the creature more than 5 feet. Using Swap Places requires you and your ally to be the same size, and your movement into the ally’s square provokes attacks of opportunity .",
    )
    val improvedTwoWeaponFeintCombat = FeatDef(
        id = "combat_improved_two_weapon_feint_combat",
        name = "Improved Two-Weapon Feint",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 17),
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_two_weapon_fighting"),
            Prerequisite.HasFeat("combat_two_weapon_feint_combat"),
            Prerequisite.HasFeat("two_weapon_fighting"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Dex 17, Int 13, Combat Expertise , Improved Two-Weapon Fighting , Two-Weapon Feint , Two-Weapon Fighting , base attack bonus +6. While using Two-Weapon Fighting to make melee attacks, you can forgo your first primary-hand melee attack to make a Bluff check to feint an opponent. If you successfully feint , that opponent is denied his Dexterity bonus to AC until the end of your turn.",
    )
    val improvedWeaponOfTheChosenCombat = FeatDef(
        id = "combat_improved_weapon_of_the_chosen_combat",
        name = "Improved Weapon of the Chosen",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_weapon_of_the_chosen_combat"),
        ),
        benefit = "Prerequisite: Weapon Focus with your deity’s favored weapon, Weapon of the Chosen . This feat acts as Weapon of the Chosen , except you gain the benefits on all attacks until the start of your next turn. Your attacks gain a single alignment component of your deity—either chaotic, evil, good, or lawful—for the purpose of overcoming damage reduction . If your deity is neutral with no other alignment components , your attacks instead overcome damage reduction as though your weapon were both cold iron and silver.",
    )
    val improvedWhipMasteryCombat = FeatDef(
        id = "combat_improved_whip_mastery_combat",
        name = "Improved Whip Mastery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_whip_mastery_combat"),
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Weapon Focus (whip), Whip Mastery , base attack bonus +5. While wielding a whip, you threaten the area of your natural reach plus 5 feet. You can also use a whip to grasp an unattended Small or Tiny object within your whip’s reach and pull that object into your square. To do so, you must hit AC 10 with a melee touch attack . Further, you can use the whip to grasp onto an object within your whip’s reach, using 5 feet of your whip as if it were a grappling hook, allowing you to use the rest of your whip to swing on like a rope. As a free action , you can release the object your whip is grasping, but you cannot use the whip to attack while the whip is grasping an object.",
    )
    val improvedWildingStrikeCombat = FeatDef(
        id = "combat_improved_wilding_strike_combat",
        name = "Improved Wilding Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 16),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("general_wilding"),
            Prerequisite.HasFeat("combat_wilding_strike_combat"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Str 16, Improved Unarmed Strike , Wilding , Wilding Strike , base attack bonus +11. The damage die of your unarmed strikes increases to 1d8 (or 1d6 if you are Small). This does not stack with any other effects that increase the damage die of your unarmed strikes, including levels in classes such as monk . Increases to your actual size category (such as enlarge person ) still increase your damage die as normal.",
    )
    val inHarmSWayCombat = FeatDef(
        id = "combat_in_harm_s_way_combat",
        name = "In Harm’s Way",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_bodyguard_combat"),
        ),
        benefit = "Prerequisite: Bodyguard . While using the aid another action to improve an adjacent ally’s AC , you can intercept a successful attack against that ally as an immediate action , taking full damage from that attack and any associated effects ( bleed , poison, etc.). A creature cannot benefit from this feat more than once per attack.",
    )
    val inciteParanoiaCombat = FeatDef(
        id = "combat_incite_paranoia_combat",
        name = "Incite Paranoia",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("deceitful"),
            Prerequisite.HasFeat("greater_feint"),
            Prerequisite.HasFeat("improved_feint"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Deceitful , Greater Feint , Improved Feint , base attack bonus +6. When you successfully feint in combat, if you succeed by 5 or more, the target no longer provides flanking to its allies and no longer gains or grants the benefits of teamwork feats until the beginning of your next turn.",
    )
    val indomitableMountCombatLocal = FeatDef(
        id = "combat_indomitable_mount_combat_local",
        name = "Indomitable Mount",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("mounted_combat"),
            Prerequisite.HasSkillRanks("handle_animal", 5),
            Prerequisite.HasSkillRanks("ride", 5),
        ),
        benefit = "Prerequisite: Mounted Combat , Handle Animal 5 ranks, Ride 5 ranks. Once per round when your mount must make a saving throw, you can make a Ride check as an immediate action . Your mount makes its save if your Ride check result is greater than the DC of the opponent’s attack.",
    )
    val innerFlameCombatIfrit = FeatDef(
        id = "combat_inner_flame_combat_ifrit",
        name = "Inner Flame",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_scorching_weapons_combat_ifrit"),
            Prerequisite.MinCharacterLevel(7),
        ),
        benefit = "Prerequisite: Scorching Weapons , character level 7th, Ifrit . Your bonus on saves against fire attacks and spells with the fire descriptor or light descriptor increases to +4. When you use Scorching Weapons , the affected weapons deal an additional 1d6 points of fire damage instead of 1, and when you are grappling , you deal this damage to your grappling opponent on your turn.",
    )
    val inspiringBraveryCombat = FeatDef(
        id = "combat_inspiring_bravery_combat",
        name = "Inspiring Bravery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, bravery class feature. As long as you are conscious and not stunned , dazed , or confused , allies within 30 feet who can see and hear you gain your bravery bonus on saving throws against fear.",
    )
    val interceptChargeCombatTeamwork = FeatDef(
        id = "combat_intercept_charge_combat_teamwork",
        name = "Intercept Charge",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "When an opponent charges your ally with this feat, as an immediate action you can move up to your speed toward any square in the path of the charge . If you end your movement in the path of the charge , the opponent must stop when it becomes adjacent to you and then attack you instead of your ally. Your movement from using this feat counts toward your movement on your next turn.",
    )
    val intimidateAnimalsCombat = FeatDef(
        id = "combat_intimidate_animals_combat",
        name = "Intimidate Animals",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_greater_wild_empathy"),
            Prerequisite.HasSkillRanks("intimidate", 5),
            Prerequisite.HasSkillRanks("knowledge_nature", 5),
            Prerequisite.HasClassFeature("ranger_wild_empathy"),
        ),
        benefit = "Prerequisite: Greater Wild Empathy , Intimidate 5 ranks, Knowledge (nature) 5 ranks, wild empathy class feature. You add your Wisdom modifier on Intimidate checks against animals in addition to your Charisma modifier. an animal with 4 or fewer Hit Dice is frightened instead of shaken on a successful Intimidate check to demoralize it.",
    )
    val jabbingDancerCombat = FeatDef(
        id = "combat_jabbing_dancer_combat",
        name = "Jabbing Dancer",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_jabbing_style_combat_style"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.MinBaseAttackBonus(9),
            Prerequisite.HasClassLevel("brawler", 5),
            Prerequisite.HasClassLevel("monk", 5),
        ),
        benefit = "Prerequisite: Dodge , Improved Unarmed Strike , Jabbing Style , Mobility ; base attack bonus +9, brawler level 5th, or monk level 5th. Each time you hit with an unarmed strike while using Jabbing Style , you can move 5 feet without provoking an attack of opportunity as long as you move to a space adjacent to the opponent you hit with the unarmed strike . If you use this feat, you cannot take a 5-foot step during your next turn.",
    )
    val jabbingMasterCombat = FeatDef(
        id = "combat_jabbing_master_combat",
        name = "Jabbing Master",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_jabbing_dancer_combat"),
            Prerequisite.HasFeat("combat_jabbing_style_combat_style"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(12),
            Prerequisite.HasClassLevel("brawler", 8),
            Prerequisite.HasClassLevel("monk", 8),
        ),
        benefit = "Prerequisite: Dodge , Improved Unarmed Strike , Jabbing Dancer , Jabbing Style , Mobility , Power Attack ; base attack bonus +12, brawler level 8th, or monk level 8th. While using Jabbing Style , the extra damage you deal when you hit a single target with two unarmed strikes increases to 2d6, and the extra damage when you hit a single target with three or more unarmed strikes increases to 4d6.",
    )
    val jabbingStyleCombatStyle = FeatDef(
        id = "combat_jabbing_style_combat_style",
        name = "Jabbing Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(6),
            Prerequisite.HasClassFeature("monk_flurry_of_blows"),
        ),
        benefit = "Prerequisite: Improved Unarmed Strike ; base attack bonus +6, brawler’s flurry class feature, or flurry of blows class feature. When you hit a target with an unarmed strike and you have hit that target with an unarmed strike previously that round, you deal an extra 1d6 points of damage to that target.",
    )
    val jaguarPounceCombat = FeatDef(
        id = "combat_jaguar_pounce_combat",
        name = "Jaguar Pounce",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Base attack bonus +4. When making a charge or using Spring Attack against an opponent who is flat-footed or helpless , you treat your first melee attack against that target as if you had the Improved Critical feat.",
    )
    val jawbreakerCombat = FeatDef(
        id = "combat_jawbreaker_combat",
        name = "Jawbreaker",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("stunning_fist"),
            Prerequisite.HasSkillRanks("heal", 6),
        ),
        benefit = "Prerequisite: Improved Unarmed Strike , Stunning Fist , Heal 6 ranks. When you make a successful Stunning Fist attempt against an opponent that is grappled , helpless , or stunned , instead of imparting any other Stunning Fist effect, you can cripple that opponent’s mouth, dealing normal unarmed strike damage and 1d4 points of bleed damage. Until the bleed damage ends, the target is unable to use its mouth to attack, speak clearly, and employ verbal spell components . A creature that is immune to critical hits or that has no discernible mouth is immune to the effects of this feat.",
    )
    val juggleLoadCombat = FeatDef(
        id = "combat_juggle_load_combat",
        name = "Juggle Load",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_ammo_drop_combat"),
            Prerequisite.HasSkillRanks("sleight_of_hand", 1),
        ),
        benefit = "Prerequisite: Ammo Drop , Sleight of Hand 1 rank, proficient with sling. You can load a sling or double sling as a free action. This does not provoke attacks of opportunity . This feat allows you to fire your sling as many times in a full-attack action as you could attack if you were using a bow.",
    )
    val jukeCombat = FeatDef(
        id = "combat_juke_combat",
        name = "Juke",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.HasFeat("combat_sidestep_combat"),
        ),
        benefit = "Prerequisite: Dex 13, Dodge , Mobility , Sidestep . When an opponent charges you, you gain a +4 dodge bonus to your AC. If the charger’s attack roll misses you and his movement ends while he is adjacent to you, you can switch places with the opponent as an immediate action , and he is considered to be flanked by you until the end of your next turn. You can’t use the benefits of Juke if you ready an action to set a weapon with the brace special quality against a charging foe.",
    )
    val justOutOfReachCombat = FeatDef(
        id = "combat_just_out_of_reach_combat",
        name = "Just out of Reach",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
        ),
        benefit = "Prerequisite: Dex 13, Dodge , Mobility . When a foe more than 5 feet away from you makes a melee attack against you using reach, you gain a +4 dodge bonus to your AC against the attack.",
    )
    val kiDiversityCombatFaction = FeatDef(
        id = "combat_ki_diversity_combat_faction",
        name = "Ki Diversity",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("monk_ki_pool"),
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
        ),
        benefit = "Prerequisite: Ki pool class feature, Wis 13, Kusari-Gama 25 TPA. You learn how to channel your ki in a new ability. Choose one of the following ki powers: You can gain this feat multiple times. Its effects do not stack. Each time you take the feat, you may choose an additional ability from the list above. Monks can select this feat as a monk bonus feat.",
    )
    val kiThrowCombat = FeatDef(
        id = "combat_ki_throw_combat",
        name = "Ki Throw",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_trip"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Prerequisite: Improved Trip , Improved Unarmed Strike . On a successful unarmed trip attack against a target your size or smaller, you may throw the target prone in any square you threaten rather than its own square. This movement does not provoke attacks of opportunity , and you cannot throw the creature into a space occupied by other creatures. A monk may gain Ki Throw as a bonus feat at 10th level. A monk with this feat can affect creatures larger than his own size by spending 1 ki point per size category difference.",
    )
    val kickUpCombat = FeatDef(
        id = "combat_kick_up_combat",
        name = "Kick Up",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 12),
            Prerequisite.HasFeat("acrobatic"),
            Prerequisite.HasSkillRanks("acrobatics", 1),
            Prerequisite.HasClassLevel("slayer", 1),
        ),
        benefit = "Prerequisite: Dex 12, Acrobatic , Acrobatics 1 rank; slayer level 1st or swashbuckler level 1st. As long as you have at least one hand free, you can use a swift action to retrieve a single unattended item or weapon that weighs 10 pounds or less from the ground, either in your square or in any adjacent square not occupied or threatened by an enemy. Additionally, when you kick up a weapon and attempt a feint before the end of your turn, you receive a +2 circumstance bonus on the feint attempt.",
    )
    val killingFlourishCombat = FeatDef(
        id = "combat_killing_flourish_combat",
        name = "Killing Flourish",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("intimidating_prowess"),
            Prerequisite.HasSkillRanks("intimidate", 4),
            Prerequisite.HasClassLevel("slayer", 4),
        ),
        benefit = "Prerequisite: Intimidating Prowess , Intimidate 4 ranks, slayer level 4th. When you reduce your target to below 0 hit points with a melee attack, as a swift action you can attempt an Intimidate check to demoralize all foes within 30 feet who can see your attack.",
    )
    val koboldAmbusherCombatKobold = FeatDef(
        id = "combat_kobold_ambusher_combat_kobold",
        name = "Kobold Ambusher",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("stealth", 4),
        ),
        benefit = "Prerequisite: Stealth 4 ranks, kobold . You take no penalty on Stealth checks when you move up to your full speed. You can use the run or charge action and remain hidden, taking a –10 penalty on the check to do so. When moving greater than half speed up to your full speed, you take a –5 penalty on Stealth checks. When you are able to run or charge while using Stealth , you take a –20 penalty on the Stealth check.",
    )
    val koboldSniperCombatKobold = FeatDef(
        id = "combat_kobold_sniper_combat_kobold",
        name = "Kobold Sniper",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("stealth", 1),
        ),
        benefit = "Prerequisite: Stealth 1 rank, kobold . When you are sniping, you only take a –10 penalty on your Stealth checks to stay hidden. You take a –20 penalty on your Stealth check to maintain your obscured location while sniping.",
    )
    val krakenStyleCombatStyle = FeatDef(
        id = "combat_kraken_style_combat_style",
        name = "Kraken Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(3),
        ),
        benefit = "Prerequisite: Wis 13, Improved Grapple , Improved Unarmed Strike , base attack bonus +3 or monk level 3rd. When you succeed at a grapple check while using this style, your opponent takes an amount of bludgeoning damage equal to your Wisdom modifier in addition to any damage your grapple deals, such as when you choose to harm your opponent as part of a successful check to maintain a grapple . In addition, you gain a +2 bonus on combat maneuver checks to maintain a grapple .",
    )
    val krakenThrottleCombatStyle = FeatDef(
        id = "combat_kraken_throttle_combat_style",
        name = "Kraken Throttle",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_kraken_style_combat_style"),
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Wis 13, Improved Grapple , Improved Unarmed Strike , Kraken Style , base attack bonus +5 or monk level 5th. The damage that you deal with the Kraken Style feat on a successful grapple combat maneuver check increases to an amount equal to your Wisdom bonus + 2.",
    )
    val krakenWrackCombatStyle = FeatDef(
        id = "combat_kraken_wrack_combat_style",
        name = "Kraken Wrack",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_kraken_style_combat_style"),
            Prerequisite.MinBaseAttackBonus(7),
        ),
        benefit = "Prerequisite: Wis 13, Improved Grapple , Improved Unarmed Strike , Kraken Style , base attack bonus +7 or monk level 7th. The damage you deal with the Kraken Style feat on a successful grapple combat maneuver check increases to an amount equal to your Wisdom modifier + 4. While using this style, you can crush your opponent when you successfully maintain a grapple instead of choking, damaging, moving, pinning, or tying up your opponent.",
    )
    val kytonCutCombat = FeatDef(
        id = "combat_kyton_cut_combat",
        name = "Kyton Cut",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 17),
            Prerequisite.HasFeat("combat_kyton_shield_combat"),
            Prerequisite.HasFeat("combat_kyton_style_combat_style"),
            Prerequisite.MinBaseAttackBonus(8),
            Prerequisite.HasSkillRanks("knowledge_planes", 3),
            Prerequisite.HasClassFeature("monk_ki_pool"),
        ),
        benefit = "Prerequisite: Wis 17, Exotic Weapon Proficiency ( spiked chain ), Kyton Shield , Kyton Style , base attack bonus +8 or monk level 6th, Knowledge (planes) 3 ranks, ki pool class feature. When using Kyton Style , your spiked chain attacks can be brutal, both to yourself and your foe. Before attempting an attack roll with a spiked chain attack, you can choose to make a Kyton Cut. Before making the attack, you take 1d6 points of nonlethal damage . This damage cannot be avoided or reduced in any way. If you are immune to nonlethal damage , you take normal damage instead. If the attack hits, its target takes an additional 1d6 points of nonlethal damage and a –4 penalty on concentration checks for 1 round. The penalty is a pain effect.",
    )
    val kytonShieldCombat = FeatDef(
        id = "combat_kyton_shield_combat",
        name = "Kyton Shield",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 15),
            Prerequisite.HasFeat("combat_kyton_style_combat_style"),
            Prerequisite.MinBaseAttackBonus(5),
            Prerequisite.HasSkillRanks("knowledge_planes", 3),
            Prerequisite.HasClassFeature("monk_ki_pool"),
        ),
        benefit = "Prerequisite: Wis 15, Exotic Weapon Proficiency ( spiked chain ), Kyton Style , base attack bonus +5, Knowledge (planes) 3 ranks, ki pool class feature. When using Kyton Style , you gain a +1 shield bonus to your Armor Class as long as you are wielding a spiked chain . If the spiked chain is magical, add 1/2 its enhancement bonus to this shield bonus . If the spiked chain has the vicious ability, instead add its full enhancement bonus to the shield bonus .",
    )
    val kytonStyleCombatStyle = FeatDef(
        id = "combat_kyton_style_combat_style",
        name = "Kyton Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasSkillRanks("knowledge_planes", 3),
            Prerequisite.HasClassFeature("monk_ki_pool"),
        ),
        benefit = "Prerequisite: Wis 13, Exotic Weapon Proficiency ( spiked chain ), Knowledge (planes) 3 ranks, ki pool class feature. When using this style, you treat spiked chains as if they had the monk special weapon feature. Additionally, if you have Stunning Fist , you can spend 1 point from your ki pool to make a Stunning Fist attack with your spiked chain instead of an unarmed strike . This still costs a use of Stunning Fist as normal.",
    )
    val landingRollCombat = FeatDef(
        id = "combat_landing_roll_combat",
        name = "Landing Roll",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
        ),
        benefit = "Prerequisite: Dex 13, Dodge , Mobility . If you are tripped , you can spend an immediate action to move 5 feet without provoking an attack of opportunity . This does not count as taking a 5-foot step. You fall prone after this movement.",
    )
    val largeTargetCombat = FeatDef(
        id = "combat_large_target_combat",
        name = "Large Target",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Proficient with sling. Your attacks with all kinds of slings add a +1 bonus on damage rolls for every size category your opponent is larger than you. For example, if you are Small and your opponent Large (a difference of two sizes), you gain a +2 damage bonus. This is considered precision damage and is not multiplied on a critical hit .",
    )
    val latchingHorrorCombatMonster = FeatDef(
        id = "combat_latching_horror_combat_monster",
        name = "Latching Horror",
        types = setOf(FeatType.COMBAT, FeatType.MONSTER),
        benefit = "Prerequisite: Attach universal monster ability. When you use your attach ability, your opponent must succeed at a Will save (DC = 10 + 1/2 your Hit Dice + your Constitution modifier) to avoid becoming shaken while you remain attached. This is a mind-affecting fear effect.",
    )
    val leadFromTheBackCombatGoblin = FeatDef(
        id = "combat_lead_from_the_back_combat_goblin",
        name = "Lead from the Back",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("intimidate", 1),
        ),
        benefit = "Prerequisite: Goblin , Intimidate 1 rank. During any round in which you gain the benefit of cover or concealment against at least one opponent, and you are not threatened by any opponent, you can bark orders and encouragement to your allies as a standard action . Doing so grants all allies within 30 feet a +1 bonus on all weapon damage rolls for 1 round.",
    )
    val leapfrogCombatPerformance = FeatDef(
        id = "combat_leapfrog_combat_performance",
        name = "Leapfrog",
        types = setOf(FeatType.COMBAT, FeatType.PERFORMANCE),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("acrobatics", 3),
        ),
        benefit = "Prerequisite: Acrobatics 3 ranks. Benefit(s) When you spend a swift action to attempt a performance combat check after a successful charge attack or combat maneuver , you gain a +2 bonus on your performance combat check and gain a +4 bonus on your next Acrobatics , Climb , Fly , Ride , or Swim check attempted before the end of your next turn.",
    )
    val leapingEvasionCombat = FeatDef(
        id = "combat_leaping_evasion_combat",
        name = "Leaping Evasion",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("lightning_reflexes"),
            Prerequisite.HasClassFeature("ranger_evasion"),
        ),
        benefit = "Prerequisite: Lightning Reflexes , evasion class feature. When you succeed at a Reflex save against a spell or effect that affects an area, as an immediate action you can attempt an Acrobatics check to jump out of the effect’s area.",
    )
    val letThemComeCombatFaction = FeatDef(
        id = "combat_let_them_come_combat_faction",
        name = "Let Them Come",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Dwarf, Ninth Battalion TPA 25. You treat all one- or two-handed melee weapons as if they had the brace special feature. Only weapons with the brace special feature can be readied against charges.",
    )
    val lightningDrawCombatPanache = FeatDef(
        id = "combat_lightning_draw_combat_panache",
        name = "Lightning Draw",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("quick_draw"),
            Prerequisite.HasClassLevel("swashbuckler", 7),
        ),
        benefit = "Prerequisite: Quick Draw , swashbuckler initiative deed, swashbuckler level 7th. You can spend 1 panache point to draw one or more light or one-handed piercing weapons, whether hidden or not, when you roll initiative , even at the start of a surprise round in which you can’t act. Drawing these weapons does not take an action.",
    )
    val lobShotCombat = FeatDef(
        id = "combat_lob_shot_combat",
        name = "Lob Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("far_shot"),
            Prerequisite.HasFeat("point_blank_shot"),
        ),
        benefit = "Prerequisite: Far Shot , Point-Blank Shot . While making a ranged attack, you can ignore any cover bonuses to AC, including total cover , unless the target also has cover from above, such as a roof or forest canopy. When using this feat, treat your target as if it were one range increment farther away. You can’t use this feat unless you have headroom equal to at least half the attack’s range.",
    )
    val lookoutCombatTeamwork = FeatDef(
        id = "combat_lookout_combat_teamwork",
        name = "Lookout",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "Whenever you are adjacent to an ally who also has this feat, you may act in the surprise round as long as your ally would normally be able to act in the surprise round. If you would normally be denied the ability to act in the surprise round, your initiative is equal to your initiative roll or the roll of your ally –1, whichever is lower. If both you and your ally would be able to act in the surprise round without the aid of this feat, you may take both a standard and a move action (or a full-round action ) during the surprise round.",
    )
    val lowProfileCombat = FeatDef(
        id = "combat_low_profile_combat",
        name = "Low Profile",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
        ),
        benefit = "Prerequisite: Dex 13, Small size or smaller. You gain a +1 dodge bonus to AC against ranged attacks. In addition, you do not provide soft cover to creatures when ranged attacks pass through your square.",
    )
    val luckyStrikeCombatHalfling = FeatDef(
        id = "combat_lucky_strike_combat_halfling",
        name = "Lucky Strike",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Base attack bonus +5, adaptive luck racial trait, halfling . Spend a use of your adaptive luck racial trait to reroll the damage from a single weapon attack. You deal damage equal to the new damage roll, or the original roll, whichever is greater.",
    )
    val madMagicCombat = FeatDef(
        id = "combat_mad_magic_combat",
        name = "Mad Magic",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Bloodrage class feature or perfect clarity rage power . You can cast spells from any class that grants you spells while in a bloodrage, and you keep your rage benefits when using moment of clarity during a rage .",
    )
    val maddeningObliterationCombat = FeatDef(
        id = "combat_maddening_obliteration_combat",
        name = "Maddening Obliteration",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 19),
            Prerequisite.MinAbilityScore(Ability.CHA, 15),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_maddening_strike_combat"),
            Prerequisite.HasFeat("combat_maddening_style_combat_style"),
            Prerequisite.HasFeat("stunning_fist"),
            Prerequisite.HasSkillRanks("knowledge_arcana", 10),
            Prerequisite.HasClassFeature("monk_ki_pool"),
        ),
        benefit = "Prerequisite: Wis 19, Cha 15, Improved Unarmed Strike , Maddening Strike , Maddening Style , Stunning Fist , Knowledge (arcana) 10 ranks, ki pool class feature, nongood alignment . When you damage a living creature with an unarmed strike while using Maddening Style, and you have at least 1 point in your ki pool , that creature suffers a –2 penalty on saving throws against any confusion , madness, and insanity effects (including your Maddening Strike) for 1 round. Additionally, if you reduce a creature to fewer than 0 hit points with a Stunning Fist attack, you can spend 2 points from your ki pool as a free action to obliterate your opponent, reducing their body to fine dust as per disintegrate . A living creature can attempt a Fortitude save (DC = 10 + 1/2 your character level + your Wisdom modifier) to negate this effect. If you are using the sanity system, when you miss with a Maddening Strike , you take 4 points of sanity damage. If you hit, the target takes damage from the unarmed strike plus 8 points of sanity damage (or 4 points of sanity damage on a successful Will save).",
    )
    val maddeningStrikeCombat = FeatDef(
        id = "combat_maddening_strike_combat",
        name = "Maddening Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 17),
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_maddening_style_combat_style"),
            Prerequisite.HasFeat("stunning_fist"),
            Prerequisite.HasSkillRanks("knowledge_arcana", 8),
            Prerequisite.HasClassFeature("monk_ki_pool"),
        ),
        benefit = "Prerequisite: Wis 17, Cha 13, Improved Unarmed Strike , Maddening Style , Stunning Fist , Knowledge (arcana) 8 ranks, ki pool class feature, nongood alignment . As a swift action , you can spend 1 point from your ki pool to imbue the next unarmed strike you make on this turn with the maddening power of the spaces between the stars. If that attack doesn’t hit, you take 2 points of Wisdom damage . If the attack hits, your opponent takes damage from your unarmed strike + 1d4+1 points of Wisdom damage . A successful Will save (DC = 10 + 1/2 your character level + your Wisdom modifier) reduces this to 2 points of Wisdom damage . If you are using the sanity system, when you miss with a Maddening Strike , you take 4 points of sanity damage. If you hit, the target takes damage from the unarmed strike plus 8 points of sanity damage (or 4 points of sanity damage on a successful Will save).",
    )
    val maddeningStyleCombatStyle = FeatDef(
        id = "combat_maddening_style_combat_style",
        name = "Maddening Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 15),
            Prerequisite.MinAbilityScore(Ability.CHA, 11),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("stunning_fist"),
            Prerequisite.HasSkillRanks("knowledge_arcana", 4),
            Prerequisite.HasClassFeature("monk_ki_pool"),
        ),
        benefit = "Prerequisite: Wis 15, Cha 11, Improved Unarmed Strike , Stunning Fist , Knowledge (arcana) 4 ranks, ki pool class feature, nongood alignment . You gain one additional use of Stunning Fist per day. When using this style, if you have at least 1 point in your ki pool , you increase the DCs of your confusion, madness, and insanity effects (including Maddening Strike) by 1. Additionally, when you successfully stun an opponent with your Stunning Fist attack, your target takes 1 point of Wisdom damage . If you are using the sanity rules , when you successfully stun an opponent with your Stunning Fist attack, the target takes 1d4 points of sanity damage instead of 1 point of Wisdom damage .",
    )
    val manifoldStareCombatStare = FeatDef(
        id = "combat_manifold_stare_combat_stare",
        name = "Manifold Stare",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("mesmerist", 3),
            Prerequisite.HasClassFeature("mesmerist_painful_stare"),
        ),
        benefit = "Prerequisite: Mesmerist level 3rd, painful stare class feature. You can trigger your painful stare one additional time per round. This feat can be taken once by a 3rd-level mesmerist , and again when he reaches 9th and 15th levels. Its effects stack. A mesmerist can take this feat in place of a bold stare improvement.",
    )
    val mantisStyleCombatStyle = FeatDef(
        id = "combat_mantis_style_combat_style",
        name = "Mantis Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("stunning_fist"),
            Prerequisite.HasSkillRanks("heal", 3),
        ),
        benefit = "Prerequisite: Improved Unarmed Strike , Stunning Fist , Heal 3 ranks. You gain one additional Stunning Fist attempt per day. While using this style, you gain a +2 bonus to the DC of effects you deliver with your Stunning Fist .",
    )
    val martialDominanceCombat = FeatDef(
        id = "combat_martial_dominance_combat",
        name = "Martial Dominance",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(5),
            Prerequisite.HasSkillRanks("intimidate", 1),
        ),
        benefit = "Prerequisite: Base attack bonus +5, Intimidate 1 rank. You can use your base attack bonus in place of your ranks in Intimidate to determine your Intimidate skill bonus. When you confirm a critical hit against a creature, you can attempt an Intimidate check to demoralize that creature as an immediate action .",
    )
    val martialFocusCombat = FeatDef(
        id = "combat_martial_focus_combat",
        name = "Martial Focus",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Base attack bonus +5. Choose one fighter weapon group. While wielding a weapon from this group with which you are proficient, you gain a +1 bonus on damage rolls. The Martial Focus feat counts as the weapon training class feature with the chosen fighter weapon group for the purpose of weapon mastery feat prerequisites and what weapons you can use with weapon mastery feats .",
    )
    val martialMasteryCombatHuman = FeatDef(
        id = "combat_martial_mastery_combat_human",
        name = "Martial Mastery",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_martial_versatility_combat_human"),
            Prerequisite.HasClassLevel("fighter", 16),
        ),
        benefit = "Prerequisite: Martial Versatility , fighter level 16th, human . Each combat feat you have that applies to a specific weapon (e.g., Weapon Focus ) can be used with all weapons in the same weapon group.",
    )
    val martialVersatilityCombatHuman = FeatDef(
        id = "combat_martial_versatility_combat_human",
        name = "Martial Versatility",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("fighter", 4),
        ),
        benefit = "Prerequisite: Fighter level 4th, human . Choose one combat feat you know that applies to a specific weapon (e.g., Weapon Focus ). You can use that feat with any weapon within the same weapon group. You may take this feat more than once. Each time it applies to a different feat.",
    )
    val massedChargeCombatLocal = FeatDef(
        id = "combat_massed_charge_combat_local",
        name = "Massed Charge",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("mounted_combat"),
            Prerequisite.HasSkillRanks("handle_animal", 1),
            Prerequisite.HasSkillRanks("ride", 6),
        ),
        benefit = "Prerequisite: Mounted Combat, Handle Animal 1 rank, Ride 6 ranks. When mounted on a horse, you and your mount suffer no penalties for squeezing when you share a 10-foot space with another mount and rider with this feat. In addition, you and your mount gain a +2 bonus on CMD versus bull rush, overrun, and trip attempts. Horses and other Large mounts occupy a 10 foot square area. For two horses to share that space requires them to squeeze, halving their movement rate and imposing a -4 penalty on attack rolls and AC.",
    )
    val masterCombatPerformerCombat = FeatDef(
        id = "combat_master_combat_performer_combat",
        name = "Master Combat Performer",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Performing Combatant or at least three performance feats , base attack bonus +6. You can make performance combat checks as a free action . You are proficient in all weapons with the performance special quality.",
    )
    val masterSiegeEngineerCombat = FeatDef(
        id = "combat_master_siege_engineer_combat",
        name = "Master Siege Engineer",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_siege_engineer_combat"),
            Prerequisite.HasSkillRanks("knowledge_engineering", 10),
        ),
        benefit = "Prerequisite: Siege Engineer , Knowledge (engineering) 10 ranks. If you are the crew lead on a siege engine , your crew can use move actions to load a siege engine. When you spend actions to aim a siege engine, you and your crew can use move actions instead of full-round actions to aim the siege engine. Full-round actions are required to load and aim siege engines.",
    )
    val measureFoeCombat = FeatDef(
        id = "combat_measure_foe_combat",
        name = "Measure Foe",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_street_smarts"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Street Smarts , base attack bonus +1. You can attempt a Sense Motive check as a free action to deduce a foe’s martial training after observing the foe’s movements for at least 1 minute or observing the foe’s attacks for at least 2 rounds. You take a –10 penalty on your check if you are observing movements, rather than attacks. The DC equals 20 + the creature’s base attack bonus or 10 + the creature’s Bluff or Disguise modifier, whichever is higher.",
    )
    val measuredResponseCombat = FeatDef(
        id = "combat_measured_response_combat",
        name = "Measured Response",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, worshiper of the associated deity. When you hit an opponent with a melee or ranged weapon attack, you may choose to deal average damage (rounded down), as if you had rolled exactly the average amount on the damage die or dice. You add your damage bonuses and penalties as normal. Source PPC:WMH If using the optional Stamina Pool rules , the following trick may be used with this feat. Combat Trick : You can spend 5 stamina points before making a melee or ranged attack with Measured Response to treat the attack roll’s result as a 10.",
    )
    val mercilessBeatingCombat = FeatDef(
        id = "combat_merciless_beating_combat",
        name = "Merciless Beating",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_gang_up_combat"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Gang Up . Whenever you and two or more allies threaten an opponent, you can choose to forgo your flanking bonus to grant each of your allies a +1 flanking bonus on their attack rolls against the threatened creature. This bonus stacks with any flanking bonuses your allies might already have.",
    )
    val mercilessButcheryCombat = FeatDef(
        id = "combat_merciless_butchery_combat",
        name = "Merciless Butchery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_dastardly_finish_combat"),
            Prerequisite.HasClassFeature("slayer_studied_target"),
        ),
        benefit = "Prerequisite: Dastardly Finish , sneak attack +5d6, studied target class feature. As a standard action that does not provoke attacks of opportunity , you can attempt a coup de grace against a cowering , helpless , or stunned opponent that you have designated as your studied target.",
    )
    val mirrorMoveCombat = FeatDef(
        id = "combat_mirror_move_combat",
        name = "Mirror Move",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , base attack bonus +4. If you are the only character threatening an opponent and that opponent uses a combat feat (including taking an action that benefits from a combat feat , or gaining any bonus to AC, attack rolls , damage rolls, or saving throws from a combat feat ), you can take an immediate action to gain the benefit of that feat until the end of your next turn. You must meet all the feat’s prerequisites. If a feat has a daily use limitation, as does Stunning Fist , any uses of that feat while you’re using Mirror Move count toward that feat’s daily limit for you.",
    )
    val misdirectionAttackCombat = FeatDef(
        id = "combat_misdirection_attack_combat",
        name = "Misdirection Attack",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("deceitful"),
            Prerequisite.HasFeat("combat_misdirection_tactics_combat"),
            Prerequisite.HasSkillRanks("bluff", 10),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Deceitful , Misdirection Redirection , Misdirection Tactics , Bluff 10 ranks. When you successfully use the Misdirection Tactics feat to negate a melee weapon attack, the opponent whose attack you negated provokes an attack of opportunity from you, even though you normally can’t take attacks of opportunity while using the total defense action. This effect is in addition to the effect gained from Misdirection Redirection .",
    )
    val misdirectionTacticsCombat = FeatDef(
        id = "combat_misdirection_tactics_combat",
        name = "Misdirection Tactics",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("deceitful"),
            Prerequisite.HasSkillRanks("bluff", 4),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Deceitful , Bluff 4 ranks. While you are using the total defense action, if a melee attack would still hit your AC, you can attempt a Bluff check with a DC equal to the foe’s attack roll as an immediate action . If you succeed at the check, you negate the attack (treat it as a miss). If the attack still hits, you cannot use this feat against the same opponent for 24 hours.",
    )
    val missileShieldCombat = FeatDef(
        id = "combat_missile_shield_combat",
        name = "Missile Shield",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("shield_focus"),
        ),
        benefit = "Prerequisite: Dex 13, Shield Focus . You must be using a light, heavy, or tower shield to use this feat. Once per round when you would normally be hit with an attack from a ranged weapon (not including spell effects, natural attacks, or massive ranged weapons), you may deflect it so that you take no damage, as if you had the Deflect Arrows feat. You must be aware of the attack and not flat-footed .",
    )
    val mobileBulwarkStyleCombatStyle = FeatDef(
        id = "combat_mobile_bulwark_style_combat_style",
        name = "Mobile Bulwark Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("shield_focus"),
            Prerequisite.HasFeat("tower_shield_proficiency"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Str 13, Shield Focus , Tower Shield Proficiency , base attack bonus +1. While using a tower shield, add the shield’s bonus to AC (including its enhancement bonus ) to your CMD against bull rush and overrun combat maneuvers . While using this style, you can use a tower shield to grant you total cover along one edge of your space as a move action .",
    )
    val mobileFortressCombat = FeatDef(
        id = "combat_mobile_fortress_combat",
        name = "Mobile Fortress",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.HasFeat("combat_mobile_bulwark_style_combat_style"),
            Prerequisite.HasFeat("shield_focus"),
            Prerequisite.HasFeat("tower_shield_proficiency"),
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Str 15, Mobile Bulwark Style , Shield Focus , Tower Shield Proficiency , base attack bonus +4. While using a tower shield, you add half of the shield’s bonus to AC (including its enhancement bonus ) to your touch AC and take only a –1 penalty on attack rolls because of the shield’s encumbrance. While using Mobile Bulwark Style , whenever you would use a tower shield to gain total cover , you also grant any adjacent ally total cover against attacks passing through the selected edge of your space.",
    )
    val mobileStrongholdCombat = FeatDef(
        id = "combat_mobile_stronghold_combat",
        name = "Mobile Stronghold",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 17),
            Prerequisite.HasFeat("combat_mobile_bulwark_style_combat_style"),
            Prerequisite.HasFeat("combat_mobile_fortress_combat"),
            Prerequisite.HasFeat("shield_focus"),
            Prerequisite.HasFeat("tower_shield_proficiency"),
            Prerequisite.MinBaseAttackBonus(7),
        ),
        benefit = "Prerequisite: Str 17, Mobile Bulwark Style , Mobile Fortress , Shield Focus , Tower Shield Proficiency , base attack bonus +7. While using a tower shield, you do not suffer a penalty on attack rolls because of the shield’s encumbrance.",
    )
    val monasticLegacyCombat = FeatDef(
        id = "combat_monastic_legacy_combat",
        name = "Monastic Legacy",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("monk_still_mind"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Prerequisite: Still mind class feature, Improved Unarmed Strike . Add half the levels you have in classes other than monk to your monk level to determine your effective monk level for your base unarmed strike damage. This feat does not make levels in classes other than monk count toward any other monk class features.",
    )
    val monkeyLungeCombat = FeatDef(
        id = "combat_monkey_lunge_combat",
        name = "Monkey Lunge",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("lunge"),
            Prerequisite.HasSkillRanks("acrobatics", 1),
        ),
        benefit = "Prerequisite: Lunge , Acrobatics 1 rank. As a standard action , you can use the Lunge feat to increase the reach of your melee attacks by 5 feet until the end of your turn, without suffering a penalty to your AC . You cannot use this feat if you carry a medium or heavy load. You take a -2 penalty to your AC until your next turn when making a lunge attack.",
    )
    val moonlightStalkerCombat = FeatDef(
        id = "combat_moonlight_stalker_combat",
        name = "Moonlight Stalker",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("blind_fight"),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasSkillRanks("bluff", 3),
        ),
        benefit = "Prerequisite: Int 13, Blind-Fight , Combat Expertise , Bluff 3 ranks, darkvision or low-light vision racial trait. While you have concealment from an opponent, you gain a +2 bonus on attack and damage rolls against that opponent.",
    )
    val moonlightStalkerFeintCombat = FeatDef(
        id = "combat_moonlight_stalker_feint_combat",
        name = "Moonlight Stalker Feint",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("blind_fight"),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_feint"),
            Prerequisite.HasFeat("combat_moonlight_stalker_combat"),
            Prerequisite.HasSkillRanks("bluff", 6),
        ),
        benefit = "Prerequisite: Int 13, Blind-Fight , Combat Expertise , Improved Feint , Moonlight Stalker , Bluff 6 ranks, darkvision or low-light vision racial trait. Once per round, against an opponent from whom you have concealment , you can spend a swift action to make a Bluff check to feint . Feinting is a standard action .",
    )
    val moonlightStalkerMasterCombat = FeatDef(
        id = "combat_moonlight_stalker_master_combat",
        name = "Moonlight Stalker Master",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("blind_fight"),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_feint"),
            Prerequisite.HasFeat("combat_moonlight_stalker_combat"),
            Prerequisite.HasFeat("combat_moonlight_stalker_feint_combat"),
            Prerequisite.HasSkillRanks("bluff", 9),
        ),
        benefit = "Prerequisite: Int 13, Blind-Fight , Combat Expertise , Improved Feint , Moonlight Stalker , Moonlight Stalker Feint , Bluff 9 ranks, darkvision or low-light vision racial trait. While you have concealment , your opponents’ miss chance against you increases by 10%. If an opponent misses you due to your concealment , you can spend an immediate action to move 5 feet, this movement does not provoke attacks of opportunity and does not count as a 5-foot step.",
    )
    val mountedOnslaughtCombatLocal = FeatDef(
        id = "combat_mounted_onslaught_combat_local",
        name = "Mounted Onslaught",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("mounted_combat"),
            Prerequisite.HasFeat("trample"),
            Prerequisite.HasSkillRanks("ride", 5),
        ),
        benefit = "Prerequisite: Mounted Combat , Trample , Ride 5 ranks. On your turn you may overrun more than one creature. Each overrun combat maneuver check beyond the first has a cumulative –5 penalty. If you fail to overrun a target, your movement ends. Your mount may only make a single hoof attack against one target that is knocked prone by your overrun (not one per prone opponent). You can only attempt one overrun per round.",
    )
    val mountedShieldCombat = FeatDef(
        id = "combat_mounted_shield_combat",
        name = "Mounted Shield",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("mounted_combat"),
            Prerequisite.HasFeat("shield_focus"),
        ),
        benefit = "Prerequisite: Mounted Combat , Shield Focus . You may add your base shield bonus (including the bonus from Shield Focus but not including enhancement bonuses) to your mount’s AC . In addition, you may add this bonus when making a Ride check to negate a hit against your mount using the Mounted Combat feat.",
    )
    val mountedSkirmisherCombat = FeatDef(
        id = "combat_mounted_skirmisher_combat",
        name = "Mounted Skirmisher",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("mounted_combat"),
            Prerequisite.HasFeat("combat_trick_riding_combat"),
        ),
        benefit = "Prerequisite: Ride rank 14, Mounted Combat , Trick Riding . If your mount moves its speed or less, you can still take a full-attack action. If your mount moves more than 5 feet, you can only take an attack action.",
    )
    val mudInYourEyeCombat = FeatDef(
        id = "combat_mud_in_your_eye_combat",
        name = "Mud in Your Eye",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("throw_anything"),
        ),
        benefit = "Prerequisite: Throw Anything . As a standard action when in urban or subterranean terrain, you can scoop filth, sewage, mud, or similar grime off a nearby surface and hurl it at a foe as a ranged touch attack with a range increment of 5 feet. If the attack hits, you can immediately attempt a dirty trick combat maneuver against the target as a free action ; this dirty trick can be used only to blind the target. As a ranged touch attack , this action provokes attacks of opportunity , even if your dirty trick attempts normally wouldn’t provoke such attacks (such as via the Improved Dirty Trick feat). A character with favored terrain (as the ranger class feature) can use this feat when in any of his favored terrains in addition to urban and subterranean.",
    )
    val multiweaponFightingCombat = FeatDef(
        id = "combat_multiweapon_fighting_combat",
        name = "Multiweapon Fighting",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
        ),
        benefit = "Prerequisite: Dex 13, three or more hands. Penalties for fighting with multiple weapons are reduced by –2 with the primary hand and by –6 with off hands. A creature without this feat takes a –6 penalty on attacks made with its primary hand and a –10 penalty on attacks made with all of its off hands. (It has one primary hand, and all the others are off hands.) See Two-Weapon Fighting . This feat replaces the Two-Weapon Fighting feat for creatures with more than two arms.",
    )
    val myBladeIsYoursCombatTeamwork = FeatDef(
        id = "combat_my_blade_is_yours_combat_teamwork",
        name = "My Blade Is Yours",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasSkillRanks("sense_motive", 3),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Sense Motive 3 ranks. When adjacent to an ally with this feat who is wielding a weapon with the blocking, disarm , distracting, or trip weapon special feature, you can treat your own weapon as if it also had that feature. If your ally’s weapon has more than one of those features, you choose one feature to emulate at the start of your turn.",
    )
    val naturalJousterCombat = FeatDef(
        id = "combat_natural_jouster_combat",
        name = "Natural Jouster",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Centaur (or any tauric creature at the GM’s discretion) You gain proficiency with the lance. You can wield a lance one-handed as if you were mounted, and you deal double damage with a lance when charging.",
    )
    val neckbreakerCombat = FeatDef(
        id = "combat_neckbreaker_combat",
        name = "Neckbreaker",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_bonebreaker_combat"),
            Prerequisite.HasFeat("greater_grapple"),
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_jawbreaker_combat"),
            Prerequisite.HasFeat("stunning_fist"),
            Prerequisite.HasSkillRanks("heal", 12),
        ),
        benefit = "Prerequisite: Bonebreaker , Greater Grapple , Improved Grapple , Improved Unarmed Strike , Jawbreaker , Stunning Fist , Heal 12 ranks. If you have an opponent your size or smaller helpless or pinned , after you initiate or maintain a grapple , you can make a Stunning Fist attempt at a –5 penalty on the attack roll . If you succeed, you wrench that opponent’s neck, dealing 2d6 Strength or Dexterity damage . If the targeted ability score is reduced to 0, any remaining damage is dealt to that opponent’s Constitution score. A creature that is immune to critical hits or that has no discernible head and neck is immune to the effects of this feat.",
    )
    val netAdeptCombat = FeatDef(
        id = "combat_net_adept_combat",
        name = "Net Adept",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Exotic Weapon Proficiency ( net ), base attack bonus +1. You can treat a net as a one-handed melee reach weapon with a 10-foot reach. Further, you take no penalty on melee attack rolls for using an unfolded net, and you can use one full-round action or two move actions to fold a net. A net is a ranged weapon that imposes a –4 penalty on ranged attack rolls if it is unfolded. Folding a net takes a proficient user 2 rounds.",
    )
    val netManeuveringCombat = FeatDef(
        id = "combat_net_maneuvering_combat",
        name = "Net Maneuvering",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_net_adept_combat"),
            Prerequisite.MinBaseAttackBonus(3),
        ),
        benefit = "Prerequisite: Exotic Weapon Proficiency (net), Net Adept , base attack bonus +3. In melee, you can use a net to trip or disarm opponents instead of entangling them. You gain a +2 bonus on disarm checks made to use a net in this way. Further, if you have an opponent entangled in your net, you can attempt to drag or reposition that opponent as long as he is within your net’s reach or you control the trailing rope on your net.",
    )
    val netTrickeryCombat = FeatDef(
        id = "combat_net_trickery_combat",
        name = "Net Trickery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_net_adept_combat"),
            Prerequisite.HasFeat("combat_net_maneuvering_combat"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Exotic Weapon Proficiency (net), Net Adept , Net Maneuvering , base attack bonus +6. In place of one of your melee attacks, you can use your net to attempt a dirty trick combat maneuver to blind an opponent. If you have an opponent entangled in your net, you can attempt to trip that opponent as long as he is within your net’s reach or you control the trailing rope on your net. You also gain a +2 bonus on drag and reposition combat maneuver checks you make using your net.",
    )
    val netAndTridentCombat = FeatDef(
        id = "combat_net_and_trident_combat",
        name = "Net and Trident",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("combat_net_adept_combat"),
            Prerequisite.HasFeat("two_weapon_fighting"),
        ),
        benefit = "Prerequisite: Dex 15, Exotic Weapon Proficiency (net), Net Adept , Two-Weapon Fighting . You can treat a net as a one-handed ranged weapon, allowing you to wield a light or one-handed melee weapon and still make ranged attacks with your net. When you use your light or one-handed melee weapon to attack an entangled opponent, you gain a +2 bonus on damage rolls and on attack rolls to confirm a critical hit . A net is a two-handed ranged weapon.",
    )
    val nightmareFistCombat = FeatDef(
        id = "combat_nightmare_fist_combat",
        name = "Nightmare Fist",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasSkillRanks("intimidate", 1),
        ),
        benefit = "Prerequisite: Improved Unarmed Strike , Intimidate 1 rank, ability to create magical darkness. While fighting within an area of magical darkness, you gain a +2 bonus on damage rolls with unarmed strikes, or a +4 bonus against opponents that are shaken , frightened , or panicked . You also gain a +2 morale bonus on Acrobatics and Intimidate checks.",
    )
    val nightmareStrikerCombat = FeatDef(
        id = "combat_nightmare_striker_combat",
        name = "Nightmare Striker",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_nightmare_fist_combat"),
            Prerequisite.HasFeat("combat_nightmare_weaver_combat"),
            Prerequisite.HasFeat("stunning_fist"),
            Prerequisite.HasSkillRanks("heal", 5),
        ),
        benefit = "Prerequisite: Improved Unarmed Strike , Nightmare Fist , Nightmare Weaver , Stunning Fist , Heal 5 ranks, ability to cast faerie fire . While a faerie fire you have cast (not one cast from a spell completion or spell trigger item) outlines an opponent, the DC for that opponent to resist your Stunning Fist attempts increases by +2. If you hit an opponent with a Stunning Fist attempt, and that opponent fails her saving throw, you can render the target shaken for 1d2 rounds plus 1 round for every 5 by which the opponent failed her save.",
    )
    val nightmareWeaverCombat = FeatDef(
        id = "combat_nightmare_weaver_combat",
        name = "Nightmare Weaver",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_nightmare_fist_combat"),
            Prerequisite.HasSkillRanks("intimidate", 2),
        ),
        benefit = "Prerequisite: Improved Unarmed Strike , Nightmare Fist , Intimidate 2 ranks, ability to cast darkness . By spending a full-round action to cast darkness , you can also make Intimidate checks to demoralize all foes in the spell’s initial area. This feat counts as Dazzling Display for purposes of qualifying for Deadly Stroke and Shatter Defenses .",
    )
    val nimbleStrikerCombatCatfolk = FeatDef(
        id = "combat_nimble_striker_combat_catfolk",
        name = "Nimble Striker",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Dex 13, base attack bonus +1, catfolk , sprinter racial trait. You do not take a –2 penalty to AC when you use the Cleave feat, Lunge feat, or when you charge .",
    )
    val notoriousVigilanteCombat = FeatDef(
        id = "combat_notorious_vigilante_combat",
        name = "Notorious Vigilante",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("dazzling_display"),
            Prerequisite.HasFeat("weapon_focus"),
        ),
        benefit = "Prerequisite: Dazzling Display , Weapon Focus , any nongood alignment , great renown social talent, proficiency with chosen weapon. Your presence can act as a fast and effective Dazzling Display . As a standard action , you use the benefit of Dazzling Display even when you are not wielding a weapon in which you have Weapon Focus . If you are wielding such a weapon, you gain a +2 bonus on the Intimidate check.",
    )
    val openUpCombatTeamwork = FeatDef(
        id = "combat_open_up_combat_teamwork",
        name = "Open Up",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise . When you successfully use the aid another action to improve the next attack roll against an opponent by an ally who also has this feat, that attack also ignores any Armor Class bonus granted by the opponent’s shield. If both you and your ally also have the Harrying Partners teamwork feat, all of your ally’s attacks made before your next turn ignore the opponent’s Armor Class bonus from a shield.",
    )
    val openingVolleyCombat = FeatDef(
        id = "combat_opening_volley_combat",
        name = "Opening Volley",
        types = setOf(FeatType.COMBAT),
        benefit = "Whenever you deal damage with a ranged attack, you gain a +4 circumstance bonus on the next melee attack roll you make against the opponent. This attack must occur before the end of your next turn.",
    )
    val orcFuryStyleCombatStyle = FeatDef(
        id = "combat_orc_fury_style_combat_style",
        name = "Orc Fury Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_bullying_blow_combat_orc"),
            Prerequisite.HasFeat("intimidating_prowess"),
            Prerequisite.HasSkillRanks("intimidate", 3),
        ),
        benefit = "Prerequisite: Bullying Blow , Intimidating Prowess , Intimidate 3 ranks, weapon familiarity racial trait. While wielding a greataxe , a falchion , or any melee weapon that has “ orc ” in its name, you can use the Bullying Blow feat with the first attack of a full-attack action or as part of a standard action to make one or more attacks (such as with the Cleave feat).",
    )
    val orcHewerCombatDwarf = FeatDef(
        id = "combat_orc_hewer_combat_dwarf",
        name = "Orc Hewer",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("cleave"),
            Prerequisite.HasFeat("combat_goblin_cleaver_combat_dwarf"),
            Prerequisite.HasFeat("power_attack"),
        ),
        benefit = "Prerequisite: Str 13, Cleave , Goblin Cleaver , Power Attack , dwarf . This feat functions as Goblin Cleaver , but your additional attacks can be made against creatures your size or smaller. In addition, any such attacks that you make against humanoids ( orc ) gain a +2 circumstance bonus on attack rolls .",
    )
    val orcWeaponExpertiseCombatOrc = FeatDef(
        id = "combat_orc_weapon_expertise_combat_orc",
        name = "Orc Weapon Expertise",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, orc . When you take this feat, choose one of the benefits below. Whenever you wield a weapon that has “orc” in its name, you gain the benefit you chose so long as you are actually proficient with that weapon. You can gain this feat multiple times. Each time you take this feat, you must choose a different benefit. You may only apply one of these benefits per round (chosen as a free action at the start of your turn).",
    )
    val ostentatiousRagerCombat = FeatDef(
        id = "combat_ostentatious_rager_combat",
        name = "Ostentatious Rager",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("intimidate", 5),
            Prerequisite.HasClassFeature("barbarian_rage"),
        ),
        benefit = "Prerequisite: Intimidate 5 ranks, rage class feature. You can earn money with Intimidate by performing feats of strength and intimidation, exactly as if you were doing so with the Perform skill.",
    )
    val osyluthGuileCombat = FeatDef(
        id = "combat_osyluth_guile_combat",
        name = "Osyluth Guile",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 8),
            Prerequisite.HasFeat("dodge"),
        ),
        benefit = "Prerequisite: Bluff 8 ranks, Dodge . While you are fighting defensively or using the total defense action, select one opponent. Add your Charisma bonus to your AC as a dodge bonus against that opponent’s melee attacks until your next turn. You cannot use this feat if you cannot see the selected opponent.",
    )
    val outflankCombatTeamwork = FeatDef(
        id = "combat_outflank_combat_teamwork",
        name = "Outflank",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Base attack bonus +4. Whenever you and an ally who also has this feat are flanking the same creature, your flanking bonus on attack rolls increases to +4. In addition, whenever you score a critical hit against the flanked creature, it provokes an attack of opportunity from your ally.",
    )
    val outslugSprintCombat = FeatDef(
        id = "combat_outslug_sprint_combat",
        name = "Outslug Sprint",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("lunge"),
            Prerequisite.HasFeat("combat_outslug_style_combat_style"),
            Prerequisite.HasFeat("combat_outslug_weave_combat"),
        ),
        benefit = "Prerequisite: Int 13; Combat Expertise or brawler ‘s cunning class feature; Lunge ; Outslug Style ; Outslug Weave ; Weapon Focus with the chosen weapon. While using Outslug Style , you can move an additional 5 feet when making a 5-foot step.",
    )
    val outslugStyleCombatStyle = FeatDef(
        id = "combat_outslug_style_combat_style",
        name = "Outslug Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
        ),
        benefit = "Prerequisite: Int 13; Combat Expertise or brawler’s cunning class feature; Weapon Focus with the chosen weapon. Choose one weapon from the close fighter weapon group. While using this style, when you take a 5-foot step, you gain a +1 dodge bonus to AC and a +1 bonus on weapon damage rolls with the chosen weapon until the beginning of your next turn. In addition to the chosen weapon, a character with the weapon training (close) or the brawler’s close weapon mastery class feature can use Outslug Style with any close weapon.",
    )
    val outslugWeaveCombat = FeatDef(
        id = "combat_outslug_weave_combat",
        name = "Outslug Weave",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("lunge"),
            Prerequisite.HasFeat("combat_outslug_style_combat_style"),
        ),
        benefit = "Prerequisite: Int 13; Combat Expertise or brawler’s cunning class feature; Lunge ; Outslug Style ; Weapon Focus with the chosen weapon. While using Outslug Style , you don’t take a –2 penalty to your AC when using the Lunge feat. The bonuses to AC and on weapon damage rolls that you gain from Outslug Style increase to +2.",
    )
    val overwatchStyleCombatStyle = FeatDef(
        id = "combat_overwatch_style_combat_style",
        name = "Overwatch Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.HasFeat("precise_shot"),
            Prerequisite.HasFeat("rapid_shot"),
        ),
        benefit = "Prerequisite: Precise Shot , Rapid Shot , Weapon Focus with the chosen weapon. While using this style, as a full-round action you can ready two ranged attacks with the chosen weapon, each with its own triggering event. A character with this feat and the weapon training (bows, crossbows, or firearms) class feature can use Overwatch Style with any bow, crossbow, or firearm , respectively, in addition to the chosen weapon.",
    )
    val overwatchTacticianCombat = FeatDef(
        id = "combat_overwatch_tactician_combat",
        name = "Overwatch Tactician",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_overwatch_style_combat_style"),
            Prerequisite.HasFeat("precise_shot"),
            Prerequisite.HasFeat("rapid_shot"),
        ),
        benefit = "Prerequisite: Overwatch Style , Precise Shot , Rapid Shot , Weapon Focus with the chosen weapon. While using Overwatch Style , you can ready two ranged attacks as a standard action , rather than a full-round action .",
    )
    val overwatchVortexCombat = FeatDef(
        id = "combat_overwatch_vortex_combat",
        name = "Overwatch Vortex",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_overwatch_style_combat_style"),
            Prerequisite.HasFeat("combat_overwatch_tactician_combat"),
            Prerequisite.HasFeat("precise_shot"),
            Prerequisite.HasFeat("rapid_shot"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Overwatch Style , Overwatch Tactician , Precise Shot , Rapid Shot , Weapon Focus with the chosen weapon, base attack bonus +11. While using the Overwatch Style , as a full-round action you can ready up to four ranged attacks, each with its own triggering event. You take a –2 penalty on attack rolls made with these readied actions.",
    )
    val owlDiveCombat = FeatDef(
        id = "combat_owl_dive_combat",
        name = "Owl Dive",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 17),
            Prerequisite.HasFeat("combat_owl_style_combat_style"),
            Prerequisite.HasFeat("combat_owl_swoop_combat"),
            Prerequisite.MinBaseAttackBonus(7),
            Prerequisite.HasSkillRanks("acrobatics", 1),
            Prerequisite.HasSkillRanks("fly", 1),
            Prerequisite.HasSkillRanks("stealth", 1),
        ),
        benefit = "Prerequisite: Dex 17, Owl Style , Owl Swoop , Skill Focus ( Stealth ), base attack bonus +7 or monk level 5th, Acrobatics 1 rank, Fly 1 rank, Stealth 1 rank. While using Owl Style , you can use your base attack bonus in place of your ranks in Fly to determine your Fly skill bonus. You can charge through other creatures’ spaces, but you must make a successful Acrobatics check to move through enemy spaces, as normal. If you fail an Acrobatics check to move through an enemy’s space during a charge, your charge stops just before you enter that enemy’s space; if you threaten that foe, you can make your charge attack against that foe.",
    )
    val owlStyleCombatStyle = FeatDef(
        id = "combat_owl_style_combat_style",
        name = "Owl Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasSkillRanks("stealth", 1),
        ),
        benefit = "Prerequisite: Dex 13, Skill Focus ( Stealth ), Stealth 1 rank. While using this style, you can use your base attack bonus in place of your ranks in Stealth to determine your Stealth skill modifier (as usual, this does not replace your ranks for other purposes, such as determining the effects of Skill Focus ). While in this stance and using Stealth , you can charge at a –10 penalty beyond the penalty you take for using Stealth at full speed (which is typically –5).",
    )
    val owlSwoopCombat = FeatDef(
        id = "combat_owl_swoop_combat",
        name = "Owl Swoop",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("combat_owl_style_combat_style"),
            Prerequisite.HasSkillRanks("acrobatics", 1),
            Prerequisite.HasSkillRanks("stealth", 1),
        ),
        benefit = "Prerequisite: Dex 15, Owl Style , Skill Focus ( Stealth ), Acrobatics 1 rank, Stealth 1 rank. While using Owl Style , you can use your base attack bonus in place of your ranks in Acrobatics to determine your Acrobatics skill bonus. You can attempt Acrobatics checks to move on narrow or slick surfaces and to avoid attacks of opportunity while charging, incurring the same penalties and increased DCs that you usually would apply for moving at full speed.",
    )
    val packIntimidationCombatTeamwork = FeatDef(
        id = "combat_pack_intimidation_combat_teamwork",
        name = "Pack Intimidation",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "Prerequisite: Half-orc , intimidating racial trait. Whenever you use the Intimidate skill to demoralize foes, you gain a +2 circumstance bonus on your check for every ally who also has this feat within 30 feet (maximum +6).",
    )
    val pairedOpportunistsCombatTeamwork = FeatDef(
        id = "combat_paired_opportunists_combat_teamwork",
        name = "Paired Opportunists",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "Whenever you are adjacent to an ally who also has this feat, you receive a +4 circumstance bonus on attacks of opportunity against creatures that you both threaten. Enemies that provoke attacks of opportunity from your ally also provoke attacks of opportunity from you so long as you threaten them (even if the situation or an ability would normally deny you the attack of opportunity ). This does not allow you to take more than one attack of opportunity against a creature for a given action.",
    )
    val paralyzingStrikeCombat = FeatDef(
        id = "combat_paralyzing_strike_combat",
        name = "Paralyzing Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(14),
        ),
        benefit = "Prerequisite: Dex 13, Wis 13, Improved Unarmed Strike , base attack bonus +14. You must declare that you are using this feat before you make your attack roll (thus, a failed attack roll ruins the attempt). Paralyzing Strike forces a foe damaged by your unarmed attack to attempt a Fortitude saving throw (DC = 10 + 1/2 your character level + your Wisdom modifier), in addition to dealing damage normally. A defender who fails this saving throw is paralyzed for 1 round, until just before your next turn. You can attempt to use Paralyzing Strike once per day for every 4 character levels you have, but no more than once per round. Constructs , incorporeal creatures, plants, undead , and creatures that are immune to critical hits cannot be affected by this ability.",
    )
    val partingShotCombat = FeatDef(
        id = "combat_parting_shot_combat",
        name = "Parting Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("shot_on_the_run"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Dex 13, Dodge , Mobility , Point Blank Shot , Shot on the Run , base attack bonus +6. Once per encounter, when using the withdraw action , you can make a single ranged attack at any point during your movement. You cannot attack when using the withdraw action . Starting at 6th level, a ranger with the archery combat style may select Parting Shot as a combat style feat.",
    )
    val passingTrickCombat = FeatDef(
        id = "combat_passing_trick_combat",
        name = "Passing Trick",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("improved_feint"),
            Prerequisite.HasFeat("mobility"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Dodge , Improved Feint , Mobility , size Small or smaller. Whenever you make a successful Acrobatics check to move through an opponent’s space, you can spend a swift action to make a Bluff check against that opponent to feint in combat. If you have the Underfoot feat and the opponent is larger than you, you gain a +2 bonus on the Bluff check this feat allows.",
    )
    val perfectStrikeCombat = FeatDef(
        id = "combat_perfect_strike_combat",
        name = "Perfect Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Dex 13, Wis 13, Improved Unarmed Strike , base attack bonus +8. You must declare that you are using this feat before you make your attack roll (thus a failed attack roll ruins the attempt). You must use one of the following weapons to make the attack: kama, nunchaku, quarterstaff, sai, and siangham. You can roll your attack roll twice and take the higher result. If one of these rolls is a critical threat, the other roll is used as your confirmation roll (your choice if they are both critical threats). You may attempt a perfect attack once per day for every four levels you have attained (but see Special ), and no more than once per round. A weapon master monk or zen archer monk receives Perfect Strike as a bonus feat at 1st level, even if he does not meet the prerequisites. A monk may attempt an perfect strike attack a number of times per day equal to his monk level, plus one more time per day for every four levels he has in classes other than monk .",
    )
    val performanceWeaponMasteryCombat = FeatDef(
        id = "combat_performance_weapon_mastery_combat",
        name = "Performance Weapon Mastery",
        types = setOf(FeatType.COMBAT),
        benefit = "You treat all weapons you are proficient in as if they had the performance weapon quality.",
    )
    val performingCombatantCombat = FeatDef(
        id = "combat_performing_combatant_combat",
        name = "Performing Combatant",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("dazzling_display"),
        ),
        benefit = "Prerequisite: Dazzling Display , any one performance feat . You can make performance combat checks in any combat. When making a performance check outside of performance combat, you can pick a single performance feat to use. You automatically gain any bonus on the performance combat check the feat grants, and then you make a DC 20 performance combat check. On a success, you gain the full effect of the performance feat you chose.",
    )
    val phalanxFormationCombat = FeatDef(
        id = "combat_phalanx_formation_combat",
        name = "Phalanx Formation",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1. When you wield a reach weapon with which you are proficient, allies don’t provide soft cover to opponents you attack with reach. Attacking a target that is beyond another creature, even an ally, can result in the target having soft cover from you.",
    )
    val piercingGrappleCombat = FeatDef(
        id = "combat_piercing_grapple_combat",
        name = "Piercing Grapple",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("quick_draw"),
            Prerequisite.HasSkillRanks("intimidate", 7),
        ),
        benefit = "Prerequisite: Dex 13, Improved Grapple , Improved Unarmed Strike , Quick Draw , Intimidate 7 ranks. You can draw a light or one-handed piercing weapon and stab your opponent with it when you initiate a grapple . You take a –2 penalty on your combat maneuver check to initiate the grapple , but since you pull the weapon out as part of the grapple , you don’t take the usual –4 penalty. If you succeed, you grapple your opponent as normal, and the weapon doesn’t count as being in your hand either for the purposes of the –4 penalty or for dealing damage while maintaining a grapple . If your opponent successfully breaks the grapple , it takes an amount of damage equal to the base weapon damage of the weapon you used to initiate the grapple plus an additional 1d4 points of bleed damage. A successful DC 15 Heal check or any magical healing ends the bleed effect. If you choose to end the grapple , you can opt to not deal the bleed damage, but either way, your opponent still takes the base weapon damage. While maintaining this grapple , you gain a +2 circumstance bonus on all Intimidate checks made against your opponent.",
    )
    val pinDownCombat = FeatDef(
        id = "combat_pin_down_combat",
        name = "Pin Down",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.HasClassLevel("fighter", 11),
        ),
        benefit = "Prerequisite: Combat Reflexes , fighter level 11th. Whenever an opponent you threaten takes a 5-foot step or uses the withdraw action , that opponent provokes an attack of opportunity from you. If the attack hits, you deal no damage, but the targeted creature is prevented from making the move action that granted a 5-foot step or the withdraw action and does not move.",
    )
    val pinningKnockoutCombat = FeatDef(
        id = "combat_pinning_knockout_combat",
        name = "Pinning Knockout",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("greater_grapple"),
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Dex 13, Greater Grapple , Improved Grapple , Improved Unarmed Strike , base attack bonus +9 or monk level 9th. While you have an opponent pinned , when you succeed at a grapple combat maneuver check to deal an opponent nonlethal damage using an unarmed strike or a light or one-handed weapon, double your damage result. Any creature that is immune to critical hits is immune to the effects of this feat.",
    )
    val pinningRendCombat = FeatDef(
        id = "combat_pinning_rend_combat",
        name = "Pinning Rend",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("greater_grapple"),
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Dex 13, Greater Grapple , Improved Grapple , Improved Unarmed Strike , base attack bonus +9 or monk level 9th. While you have an opponent pinned , when you succeed at a grapple combat maneuver check to deal an opponent damage using an unarmed strike or a light or one-handed weapon, that opponent also takes bleed damage equal to your unarmed strike or weapon damage dice. Any creature that is immune to critical hits is immune to the effects of this feat.",
    )
    val pinpointPoisonerCombat = FeatDef(
        id = "combat_pinpoint_poisoner_combat",
        name = "Pinpoint Poisoner",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("alchemist_poison_use"),
            Prerequisite.HasSkillRanks("craft", 6),
            Prerequisite.HasFeat("combat_adder_strike_combat"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("two_weapon_fighting"), Prerequisite.HasClassFeature("monk_flurry_of_blows"))),
        ),
        benefit = "Prerequisite: Poison use class feature , Craft (alchemy) 6 ranks, Adder Strike , Improved Unarmed Strike , Two-Weapon Fighting or flurry of blows class feature. When you use Adder Strike , you can instead poison up to two blowgun darts that you can then use to strike your opponent in melee. (Drawing such darts is a free action .) While holding these darts, you can spend a standard action to attack with one or a full-attack action to attack with both. Such attacks are considered melee touch attacks that deal 1d2 damage plus any bonuses you gain on your normal unarmed strike damage, and they deliver the poison . You can instead throw such darts as if they were shuriken , making your ranged attack rolls against the target’s AC. Applying poison to a weapon or single piece of ammunition is a standard action .",
    )
    val piranhaStrikeCombat = FeatDef(
        id = "combat_piranha_strike_combat",
        name = "Piranha Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("weapon_finesse"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Weapon Finesse , base attack bonus +1. When wielding a light weapon, you can choose to take a -1 penalty on all melee attack rolls and combat maneuver checks to gain a +2 bonus on all melee damage rolls. This bonus to damage is halved (-50%) if you are making an attack with an off-hand weapon or secondary natural weapon. When your base attack bonus reaches +4, and for every 4 points thereafter, the penalty increases by -1 and the bonus on damage rolls increases by +2. You must choose to use this feat before the attack roll , and its effects last until your next turn. The bonus damage does not apply to touch attacks or effects that do not deal hit point damage. This feat cannot be used in conjunction with the Power Attack feat.",
    )
    val pointBlankMasterCombat = FeatDef(
        id = "combat_point_blank_master_combat",
        name = "Point Blank Master",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Weapon Specialization with selected ranged weapon. Choose one type of ranged weapon. You do not provoke attacks of opportunity when firing the selected weapon while threatened . Using a ranged weapon while you are threatened provokes attacks of opportunity . Starting at 6th level, a ranger with the archery combat style may select Point Blank Master as a combat style feat, but he must have Weapon Focus instead of Weapon Specialization in the selected weapon.",
    )
    val preciseStrikeCombatTeamwork = FeatDef(
        id = "combat_precise_strike_combat_teamwork",
        name = "Precise Strike",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Dex 13, base attack bonus +1. Whenever you and an ally who also has this feat are flanking the same the creature, you deal an additional 1d6 points of precision damage with each successful melee attack. This bonus damage stacks with other sources of precision damage, such as sneak attack. This bonus damage is not multiplied on a critical hit .",
    )
    val pressToTheWallCombat = FeatDef(
        id = "combat_press_to_the_wall_combat",
        name = "Press to the Wall",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("step_up"),
            Prerequisite.MinBaseAttackBonus(3),
        ),
        benefit = "Prerequisite: Step Up , base attack bonus +3. If you are the only character threatening an opponent, you can treat solid, immovable objects that occupy a square (such as columns, tree trunks, and walls) and are adjacent to that opponent as allies threatening the opponent when determining whether you flank the foe.",
    )
    val primalStrikeCombat = FeatDef(
        id = "combat_primal_strike_combat",
        name = "Primal Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 17),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Wis 17, Improved Unarmed Strike , base attack bonus +8. Before making an attack roll , you can declare a primal strike. If you do and the attack hits, it deals damage normally and your target must attempt a Fortitude saving throw (DC = 10 + half your character level + your Wisdom modifier). A target who fails this saving throw is confused for 1 round. If you are in an area of primal magic, the confused condition lasts for 1d4 rounds. You can attempt a primal strike attack once per day for every 4 character levels you have (see Special below if you have monk levels), but no more than once per round. A primal strike is a mind-affecting compulsion effect. If you have levels in the monk class, you can make a primal attack a number of times per day equal to your monk level, plus one additional time per day for every 4 levels you have in classes other than monk , though still no more than once per round.",
    )
    val proneShooterCombat = FeatDef(
        id = "combat_prone_shooter_combat",
        name = "Prone Shooter",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1 If you have been prone since the end of your last turn, the penalty to your Armor Class against melee attacks made against you is reduced to –2. In addition, the bonus to your Armor Class against ranged attacks made against you is increased to +6.",
    )
    val proneSlingerCombat = FeatDef(
        id = "combat_prone_slinger_combat",
        name = "Prone Slinger",
        types = setOf(FeatType.COMBAT),
        benefit = "While prone , you can use a sling to make ranged attacks. Crossbows and firearms are the only ranged weapons that can be used while prone .",
    )
    val pummelingBullyCombat = FeatDef(
        id = "combat_pummeling_bully_combat",
        name = "Pummeling Bully",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_improved_reposition_combat"),
            Prerequisite.HasFeat("improved_trip"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_pummeling_style_combat_style"),
            Prerequisite.MinBaseAttackBonus(9),
            Prerequisite.HasClassLevel("brawler", 5),
            Prerequisite.HasClassLevel("monk", 5),
        ),
        benefit = "Prerequisite: Improved Reposition , Improved Trip , Improved Unarmed Strike , Pummeling Style ; base attack bonus +9, brawler level 5th, or monk level 5th. When you use Pummeling Style to make an entire full attack or flurry of blows against a single target, if you hit with any of your attacks, you can attempt a reposition or trip combat maneuver check as a free action .",
    )
    val pummelingChargeCombat = FeatDef(
        id = "combat_pummeling_charge_combat",
        name = "Pummeling Charge",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_pummeling_style_combat_style"),
            Prerequisite.MinBaseAttackBonus(12),
            Prerequisite.HasClassLevel("brawler", 8),
            Prerequisite.HasClassLevel("monk", 8),
        ),
        benefit = "Prerequisite: Improved Unarmed Strike , Pummeling Style ; base attack bonus +12, brawler level 8th, or monk level 8th. You can charge and make a full attack or flurry of blows at the end of your charge as part of the charge action. You can use Pummeling Charge in this way only if all of your attacks qualify for using Pummeling Style against a single target. You cannot make a full attack on a charge.",
    )
    val pummelingStyleCombatStyle = FeatDef(
        id = "combat_pummeling_style_combat_style",
        name = "Pummeling Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(6),
            Prerequisite.HasClassFeature("monk_flurry_of_blows"),
        ),
        benefit = "Prerequisite: Improved Unarmed Strike ; base attack bonus +6, brawler’s flurry class feature, or flurry of blows class feature. Whenever you use a full-attack action or flurry of blows to make multiple attacks against a single opponent with unarmed strikes, total the damage from all hits before applying damage reduction . This ability works only with unarmed strikes, no matter what other abilities you might possess.",
    )
    val punchThroughCombatTeamwork = FeatDef(
        id = "combat_punch_through_combat_teamwork",
        name = "Punch Through",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Base attack bonus +6. As a full-round action , you may make a single attack against a target. If the attack hits and deals damage to the target, all of your allies with this feat ignore up to 5 points of damage reduction against the same target for 1 round. This feat does not apply to damage reduction without a type (such as DR 10/—).",
    )
    val punishingKickCombat = FeatDef(
        id = "combat_punishing_kick_combat",
        name = "Punishing Kick",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Con 13, Wis 13, Improved Unarmed Strike , base attack bonus +8. You must declare that you are using this feat before you make your attack roll (thus a failed attack roll ruins the attempt). On a successful hit, the attack deals damage normally and you can choose to push your target 5 feet or attempt to knock them prone . If you decide to push the target, it is moved 5 feet directly away from you. This movement does not provoke attacks of opportunity , and the target must end this move in a safe space it can stand in. If you decide to attempt to knock the target prone , the target receives a Fortitude saving throw with a DC of 10 + 1/2 your character level + your Wisdom modifier to avoid the effect. You may attempt a punishing kick attack once per day for every four levels you have attained (but see Special ), and no more than once per round. A hungry ghost monk receives Punishing Kick as a bonus feat at 1st level, even if he does not meet the Prerequisites. A monk may attempt a punishing kick attack a number of times per day equal to his monk level, plus one more time per day for every four levels he has in classes other than monk .",
    )
    val pursuitOfGloryCombatTeamwork = FeatDef(
        id = "combat_pursuit_of_glory_combat_teamwork",
        name = "Pursuit of Glory",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "Prerequisite: Human . Whenever you start or end a charge attack in a space adjacent to an ally who also has this feat, you gain a +2 morale bonus on one attack roll you make as part of the charge. Furthermore, you can charge through a space containing an ally who also has this feat.",
    )
    val pushingAssaultCombat = FeatDef(
        id = "combat_pushing_assault_combat",
        name = "Pushing Assault",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Str 15, Power Attack , base attack bonus +1. When you hit a creature your size or smaller with a two-handed weapon attack modified by the Power Attack feat, you can choose to push the target 5 feet directly away from you instead of dealing the extra damage from Power Attack . If you score a critical hit , you can instead push the target 10 feet directly away from you. This movement does not provoke attacks of opportunities, and the target must end this move in a safe space it can stand in. You choose which effect to apply after the attack roll has been made, but before the damage is rolled.",
    )
    val quarterstaffMasterCombat = FeatDef(
        id = "combat_quarterstaff_master_combat",
        name = "Quarterstaff Master",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Weapon Focus ( quarterstaff ), base attack bonus +5. By employing a number of different stances and techniques, you can wield a quarterstaff as a one-handed weapon. At the start of your turn, you decide whether or not you are going to wield the quarterstaff as a one-handed or two-handed weapon. When you wield it as a one-handed weapon, your other hand is free, and you cannot use the staff as a double weapon. You can take the feat Weapon Specialization in the quarterstaff even if you have no levels in fighter .",
    )
    val quickBullRushCombat = FeatDef(
        id = "combat_quick_bull_rush_combat",
        name = "Quick Bull Rush",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("improved_bull_rush"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Str 13, Improved Bull Rush , Power Attack , base attack bonus +6. On your turn, you can perform a single bull rush combat maneuver in place of one of your melee attacks. You must choose the melee attack with the highest base attack bonus to make the bull rush . A bull rush combat maneuver is a standard action .",
    )
    val quickDirtyTrickCombat = FeatDef(
        id = "combat_quick_dirty_trick_combat",
        name = "Quick Dirty Trick",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_improved_dirty_trick_combat"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Dirty Trick , base attack bonus +6. On your turn, you can perform a single dirty trick combat maneuver in place of one of your melee attacks. You must choose the melee attack with the highest base attack bonus to make the dirty trick combat maneuver . A dirty trick combat maneuver is a standard action .",
    )
    val quickDragCombat = FeatDef(
        id = "combat_quick_drag_combat",
        name = "Quick Drag",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("combat_improved_drag_combat"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Str 13, Improved Drag , Power Attack , base attack bonus +6. On your turn, you can perform a single drag combat maneuver in place of one of your melee attacks. You must choose the melee attack with the highest base attack bonus to make the drag . A drag combat maneuver is a standard action .",
    )
    val quickRepositionCombat = FeatDef(
        id = "combat_quick_reposition_combat",
        name = "Quick Reposition",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_improved_reposition_combat"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Reposition , base attack bonus +6. On your turn, you can perform a single reposition combat maneuver in place of one of your melee attacks. You must choose the melee attack with the highest base attack bonus to make the reposition . A reposition combat maneuver is a standard action .",
    )
    val quickStealCombat = FeatDef(
        id = "combat_quick_steal_combat",
        name = "Quick Steal",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_improved_steal_combat"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Steal , base attack bonus +6. On your turn, you can perform a single steal combat maneuver in place of one of your melee attacks. You must choose the melee attack with the highest base attack bonus to make the steal . A steal combat maneuver is a standard action .",
    )
    val quickStowCombat = FeatDef(
        id = "combat_quick_stow_combat",
        name = "Quick Stow",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("quick_draw"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Quick Draw , base attack bonus +1. You do not provoke an attack of opportunity when sheathing a weapon, and you can combine a move action to sheathe a weapon with a regular move action . (You can both stow and draw a weapon as part of the same move action in this way.) If you have the Two-Weapon Fighting feat, you can sheathe two light or one-handed weapons in the time it would normally take to sheathe one.",
    )
    val quickStudyCombat = FeatDef(
        id = "combat_quick_study_combat",
        name = "Quick Study",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasClassLevel("fighter", 10),
        ),
        benefit = "Prerequisite: Int 13, bravery +3 class feature, fighter level 10th. Once per day, you can train with someone who has a combat feat you do not possess to gain that feat. You must train with that person for 8 hours and must meet the feat’s prerequisites to gain it this way. You gain this feat until you learn another one using this feat.",
    )
    val quietDeathCombat = FeatDef(
        id = "combat_quiet_death_combat",
        name = "Quiet Death",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 19),
            Prerequisite.HasSkillRanks("stealth", 10),
            Prerequisite.HasClassLevel("rogue", 10),
        ),
        benefit = "Prerequisite: Dex 19, Stealth 10 ranks, rogue level 10th. When you ambush an enemy or enemies that are unaware of your presence, you can roll a Stealth check with a –5 penalty. The result indicates the Perception DC to hear your attacks (rather than the normal DC of –10 to hear pitched combat) until an opponent’s first action, when the DC returns to –10. Other enemies present can still see the attack; Quiet Death only prevents the sounds of battle from alerting further enemies.",
    )
    val quiveringPalmAdeptCombat = FeatDef(
        id = "combat_quivering_palm_adept_combat",
        name = "Quivering Palm Adept",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("monk_quivering_palm"),
        ),
        benefit = "Prerequisite: Quivering palm class feature. Add +2 to the saving throw DC against your quivering palm attacks.",
    )
    val quiveringPalmVersatilityCombat = FeatDef(
        id = "combat_quivering_palm_versatility_combat",
        name = "Quivering Palm Versatility",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("monk_quivering_palm"),
            Prerequisite.MinBaseAttackBonus(13),
        ),
        benefit = "Prerequisite: Quivering palm class feature, base attack bonus +13. After successfully using your quivering palm attack on a creature, you can produce one of the following effects instead of killing the creature, as long as you do so within a number of days equal to your monk level.",
    )
    val rangedFeintCombat = FeatDef(
        id = "combat_ranged_feint_combat",
        name = "Ranged Feint",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(2),
            Prerequisite.HasSkillRanks("bluff", 3),
        ),
        benefit = "Prerequisite: Base attack bonus +2, Bluff 3 ranks. You can feint with a ranged weapon by throwing a thrown weapon or firing one arrow, bolt, bullet, or other piece of ammunition; this feint takes the same action as normal to feint , but depending on your weapon, you might have to reload or draw another weapon afterward. When you successfully use a ranged feint , you deny that enemy its Dexterity bonus to AC against your ranged attacks as well as your melee attacks for the same duration as normal. If your feints normally deny a foe its Dexterity bonus to AC against attacks other than your own, this applies only against others’ melee attacks. You can feint only with a melee weapon, and only against a creature you threaten with that weapon.",
    )
    val rangedTripCombatTargeting = FeatDef(
        id = "combat_ranged_trip_combat_targeting",
        name = "Ranged Trip",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("deadly_aim"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Dex 13, Deadly Aim , base attack bonus +1. If you are using the optional called shots rules , attacks made with targeting feats count as called shots for the purposes of abilities or effects that modify called shots, such as the Improved Called Shot feat . Benefit(s) : As a full-round action , you can attempt to perform a trip combat maneuver with any ranged weapon at a –2 penalty. Add your Dexterity modifier to your CMB in place of your Strength modifier and apply range penalties to your combat maneuver check, doubling the penalties from range increments. If your target is more than 30 feet away, you take an additional –2 penalty. If the trip attempt is successful, the target also takes damage as if you had made a successful attack with that weapon. You can’t be knocked prone by failing the trip attempt.",
    )
    val rapidGrapplerCombat = FeatDef(
        id = "combat_rapid_grappler_combat",
        name = "Rapid Grappler",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("greater_grapple"),
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Dex 13, Greater Grapple , Improved Grapple , Improved Unarmed Strike , base attack bonus +9 or monk level 9th. Whenever you use Greater Grapple to successfully maintain a grapple as a move action , you can then spend a swift action to make a grapple combat maneuver check at a –5 penalty.",
    )
    val ratCatcherCombat = FeatDef(
        id = "combat_rat_catcher_combat",
        name = "Rat Catcher",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_dungeoneering", 1),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Knowledge (dungeoneering) 1 rank, base attack bonus +1. You gain a +1 dodge bonus against attacks made by creatures at least two size categories smaller than yourself, and gain a +1 bonus to attack and damage rolls against such creatures. Additionally, you take only half damage from swarm attacks, and as a full-round action can make a single attack with a natural or bludgeoning weapon against an adjacent swarm . If the attack hits, you deal half damage to the target, even if the swarm is small enough to normally be immune to such attacks.",
    )
    val rayShieldCombat = FeatDef(
        id = "combat_ray_shield_combat",
        name = "Ray Shield",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("combat_missile_shield_combat"),
            Prerequisite.HasFeat("spellbreaker"),
        ),
        benefit = "Prerequisite: Dex 15, Missile Shield , Spellbreaker . You must be using a light, heavy, or tower shield to use this feat. Once per round when you would normally be hit with a ranged touch attack (including rays and similar magical effects), you may deflect it so that you take no damage from it. your shield suffers the full effects of the spell or effect, if applicable.",
    )
    val readyForAnythingCombat = FeatDef(
        id = "combat_ready_for_anything_combat",
        name = "Ready for Anything",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("alertness"),
            Prerequisite.HasFeat("improved_initiative"),
            Prerequisite.HasFeat("lightning_reflexes"),
            Prerequisite.HasFeat("quick_draw"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Alertness , Improved Initiative , Lightning Reflexes , Quick Draw , base attack bonus +6 or uncanny dodge class feature. You can always act in the surprise round even if you fail a Perception check to notice foes, but you are still considered flat-footed until you take an action.",
    )
    val reboundingLeapCombat = FeatDef(
        id = "combat_rebounding_leap_combat",
        name = "Rebounding Leap",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("acrobatics", 5),
            Prerequisite.HasSkillRanks("ride", 11),
        ),
        benefit = "Prerequisite: Leaping lance class feature, Acrobatics 5 ranks, Ride 11 ranks. When you succeed at the Acrobatics check to jump as part of your leaping lance class feature, you can remount your steed as a swift action .",
    )
    val rebuffingReductionCombat = FeatDef(
        id = "combat_rebuffing_reduction_combat",
        name = "Rebuffing Reduction",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("improved_bull_rush"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Str 13, damage reduction , Improved Bull Rush , Power Attack , base attack bonus +1. Whenever an opponent that is adjacent to you fails to penetrate your DR with a melee attack, you can spend an immediate action to attempt a bull rush combat maneuver against that opponent. If you succeed, you cannot move with the opponent. A bull rush combat maneuver is a standard action .",
    )
    val recklessAimCombat = FeatDef(
        id = "combat_reckless_aim_combat",
        name = "Reckless Aim",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("precise_shot"),
        ),
        benefit = "Prerequisite: Point-Blank Shot , Precise Shot . When you shoot or throw ranged weapons at an opponent engaged in melee, you can choose to take a –1 penalty to your AC and gain a +2 competence bonus on your attack roll . However, when you roll a natural 1 on a ranged attack roll made with this bonus, you automatically hit a random adjacent creature that threatens your intended target.",
    )
    val redirectAttackCombat = FeatDef(
        id = "combat_redirect_attack_combat",
        name = "Redirect Attack",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.MinAbilityScore(Ability.INT, 15),
            Prerequisite.HasFeat("dodge"),
        ),
        benefit = "Prerequisite: Dex 15, Int 15, Dodge . Once per turn, when an opponent only you threaten fails an attack against you, you can redirect the attack to target another foe. The new target must be adjacent to you and within reach of the opponent that missed you. Attempt a combat maneuver check; if the result exceeds both the Combat Maneuver Defense of the opponent who missed you and the Armor Class of the new target, the attack strikes and deals its normal damage.",
    )
    val relentlessShotCombat = FeatDef(
        id = "combat_relentless_shot_combat",
        name = "Relentless Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Point-Blank Shot , base attack bonus +6. When you successfully trip an opponent within 30 feet with a ranged attack, you threaten that opponent until your next turn. You can make attacks of opportunity against that opponent with ranged weapons. While wielding a ranged weapon, you threaten no squares and cannot make attacks of opportunity with that weapon.",
    )
    val relicBreakerCombat = FeatDef(
        id = "combat_relic_breaker_combat",
        name = "Relic Breaker",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("combat_gate_breaker_combat"),
            Prerequisite.HasFeat("improved_sunder"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Str 13, Gate Breaker , Improved Sunder , Power Attack , base attack bonus +1. Whenever you sunder a held object, its bearer must succeed at a Reflex saving throw or the bearer catches on fire (taking 1d6 points of fire damage immediately, and an additional 1d6 points of fire damage each subsequent round the creature fails a Reflex saving throw). When your total Hit Dice reach 5, this damage increases by 1d6, and it increases by 1d6 every 5 levels thereafter, to a maximum of 5d6 at 20th level. The saving throw’s DC is equal to 10 + 1/2 your HD + your Charisma modifier.",
    )
    val rendingClawsCombat = FeatDef(
        id = "combat_rending_claws_combat",
        name = "Rending Claws",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Str 13, two claw natural weapon attacks, base attack bonus +6. If you hit a creature with two claw attacks in the same turn, the second claw attack deals an additional 1d6 points of damage. This damage is precision damage and is not multiplied on a critical hit . You can use this feat once per round.",
    )
    val rendingFuryCombat = FeatDef(
        id = "combat_rending_fury_combat",
        name = "Rending Fury",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Base attack bonus +6, rend special attack. You deal rend damage if you hit with half the normal natural attacks your rend requires.",
    )
    val repositioningStrikeCombat = FeatDef(
        id = "combat_repositioning_strike_combat",
        name = "Repositioning Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_improved_reposition_combat"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Improved Reposition , base attack bonus +9. Whenever you score a critical hit with a melee attack, you can move your opponent, in addition to the normal damage dealt by the attack. If your confirmation roll exceeds your opponent’s CMD , you may move your opponent as if from the reposition combat maneuver . This does not provoke an attack of opportunity . You must perform a reposition combat maneuver to reposition an opponent. You can only apply the effects of one of the following feats to a given critical hit : Bull Rush Strike , Disarming Strike , Repositioning Strike , Sundering Strike , or Tripping Strike . You may choose to use this feat after you make your confirmation roll.",
    )
    val returningThrowCombatTeamwork = FeatDef(
        id = "combat_returning_throw_combat_teamwork",
        name = "Returning Throw",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("precise_shot"),
            Prerequisite.HasSkillRanks("sleight_of_hand", 3),
        ),
        benefit = "Prerequisite: Point-Blank Shot , Precise Shot , Sleight of Hand 3 ranks, goblinoid subtype. Whenever an ally who also has this feat makes an attack with a thrown weapon and misses the target by 4 or less, you can catch the weapon as an immediate action . Both you and your ally must be within 30 feet of the target, and you must be able to trace a line from any part of your space to any part of your ally’s space so that the line passes through the target’s space. As part of the action to catch the weapon, you can throw it at the target of the original attack. If your target has never seen you perform this maneuver before, it is denied its Dexterity bonus to AC against your attack. You must have at least one hand free to use this feat. You must be aware of the attack and not flat-footed .",
    )
    val revelationStrikeCombat = FeatDef(
        id = "combat_revelation_strike_combat",
        name = "Revelation Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("oracle_revelation"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Prerequisite: Revelation class feature, Improved Unarmed Strike . When you gain this feat, choose one revelation that you can use to affect no more than one opponent. If you make a successful unarmed strike against an opponent, in addition to dealing your unarmed strike damage, you can use a swift action to deliver the effects of the chosen revelation to that opponent. Doing so provokes no attacks of opportunity . You can take this feat multiple times. Each time you take it, you apply it to a different qualifying revelation.",
    )
    val reverseFeintCombatOrc = FeatDef(
        id = "combat_reverse_feint_combat_orc",
        name = "Reverse-Feint",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("toughness"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Toughness , base attack bonus +1, orc . As a move action , you can leave a gap in your defenses for one adjacent opponent to use. If the opponent attacks you on its next turn, it gains a +4 bonus on its attack roll . Whether or not the opponent successfully hits, you may attack it as an immediate action with a single melee attack, gaining a +2 bonus on your attack roll .",
    )
    val rhinoChargeCombat = FeatDef(
        id = "combat_rhino_charge_combat",
        name = "Rhino Charge",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasFeat("improved_bull_rush"),
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Power Attack , Improved Bull Rush , base attack bonus +5. You may ready a charge , though you may only move up to your speed on the charge . Charging is a full-round action and allows you to move twice your speed.",
    )
    val riptideAttackCombat = FeatDef(
        id = "combat_riptide_attack_combat",
        name = "Riptide Attack",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_improved_drag_combat"),
            Prerequisite.HasFeat("improved_trip"),
        ),
        benefit = "Prerequisite: Improved Drag , Improved Trip . When you succeed at a trip combat maneuver , you may automatically make a drag combat maneuver against your tripped target as a swift action . Your base attack bonus for the drag check is the same as the base attack bonus you used for the trip check. The drag attempt provokes attacks of opportunity as normal. Source PPC:WMH If using the optional Stamina Pool rules , the following trick may be used with this feat. Combat Trick : By spending 4 stamina points, you can attempt a drag combat maneuver check against any opponent that you successfully trip using Riptide Attack as a free action instead of a swift action .",
    )
    val riskyStrikerCombatHalfling = FeatDef(
        id = "combat_risky_striker_combat_halfling",
        name = "Risky Striker",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, halfling . You can choose to take a –1 penalty to AC to gain a +2 bonus on melee damage rolls against creatures two or more size categories larger than you. When your base attack bonus reaches +4 and every 4 levels thereafter, the penalty increases by –1 and the damage bonus increases by 2. The bonus damage is multiplied in the case of a critical hit . You can only choose to use this feat when you declare that you are making an attack action or a full-attack action with a melee weapon. The effects last until your next turn.",
    )
    val riverRaiderCombat = FeatDef(
        id = "combat_river_raider_combat",
        name = "River Raider",
        types = setOf(FeatType.COMBAT),
        benefit = "You gain a +2 bonus on Swim and Stealth checks while swimming in calm or rough water (but not while swimming in stormy water). In addition, if you’re able to act in a surprise round and you start the surprise round in water, you can take both a move and a standard action . You still cannot take a full-round action during the surprise round. You can take only a move or a standard action if you can act in the surprise round.",
    )
    val rivingStrikeCombat = FeatDef(
        id = "combat_riving_strike_combat",
        name = "Riving Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("arcane_strike"),
        ),
        benefit = "Prerequisite: Arcane Strike , ability to cast arcane spells. If you have a weapon that is augmented by your Arcane Strike feat, when you damage a creature with an attack made with that weapon, that creature takes a –2 penalty on saving throws against spells and spell-like abilities . This effect lasts for 1 round.",
    )
    val rollWithItCombatGoblin = FeatDef(
        id = "combat_roll_with_it_combat_goblin",
        name = "Roll With It",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("acrobatics", 1),
        ),
        benefit = "Prerequisite: Goblin , Acrobatics 1 rank. If you are struck by a melee weapon you can try to convert some or all of that damage into movement that sends you off in an uncontrolled bouncing roll. To do so, you must make an Acrobatics check (DC = 5 + the damage dealt from the attack) as an immediate action . If you succeed in this check, you take no damage from the actual attack but instead convert that damage into movement with each point equating to 1 foot of movement.",
    )
    val rubbleSkirmisherCombat = FeatDef(
        id = "combat_rubble_skirmisher_combat",
        name = "Rubble Skirmisher",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("nimble_moves"),
            Prerequisite.MinBaseAttackBonus(2),
        ),
        benefit = "Prerequisite: Dex 13, Nimble Moves , base attack bonus +2. When you are in a square that has naturally occurring difficult terrain (bushes, rubble, undergrowth, and so forth), you gain a +2 circumstance bonus on combat maneuver checks and to your CMD .",
    )
    val runicChargeCombat = FeatDef(
        id = "combat_runic_charge_combat",
        name = "Runic Charge",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(5),
        ),
        benefit = "Prerequisite: Caster level 5th. As long as two of your hands are free, you can cast a spell with a range of touch and deliver the spell to a single target as part of a charge action. When you do so, you gain a +2 bonus on caster level checks to overcome the target’s spell resistance , and the critical threat range of that touch attack is 19–20. This increased threat range does not stack with similar abilities such as Improved Critical .",
    )
    val ruthlessOpportunistCombatTeamwork = FeatDef(
        id = "combat_ruthless_opportunist_combat_teamwork",
        name = "Ruthless Opportunist",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "Prerequisite: Human . When an ally with this feat hits with an attack of opportunity against an enemy both you and that ally are threatening, you gain a +2 circumstance bonus on your melee attack rolls against that enemy for 1 round.",
    )
    val sabotagingSunderCombat = FeatDef(
        id = "combat_sabotaging_sunder_combat",
        name = "Sabotaging Sunder",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("improved_sunder"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasSkillRanks("disable_device", 7),
        ),
        benefit = "Prerequisite: Str 13, Improved Sunder , Power Attack , Disable Device 7 ranks. As a standard action , you can sabotage an item worn by a foe with a special sunder combat maneuver . You use this maneuver in melee to sabotage an item that is neither held nor hidden in a bag, pack, or other container. A successful sunder attempt deals weapon damage to the sundered item.",
    )
    val saddleShriekerCombatGoblin = FeatDef(
        id = "combat_saddle_shrieker_combat_goblin",
        name = "Saddle Shrieker",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("ride", 1),
        ),
        benefit = "Prerequisite: Goblin , Ride 1 rank. You can choose to take a –1 penalty on all attack rolls and combat maneuver checks to grant your mount a +1 bonus on all attack rolls and damage rolls made with natural weapons . These effects affect you and your mount for 1 round. When your base attack bonus reaches +4, and every 4 points thereafter, this penalty increases by –1 and the bonus to your mount’s attack and damage increases by +1 to a maximum of +5. You must choose to use this feat before making an attack roll .",
    )
    val sapAdeptCombat = FeatDef(
        id = "combat_sap_adept_combat",
        name = "Sap Adept",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Sneak attack +1d6. Whenever you use a bludgeoning weapon to deal nonlethal sneak attack damage, you gain a bonus on your damage roll equal to the number of sneak attack damage dice you rolled.",
    )
    val sapMasterCombat = FeatDef(
        id = "combat_sap_master_combat",
        name = "Sap Master",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_sap_adept_combat"),
        ),
        benefit = "Prerequisite: Sneak attack +3d6, Sap Adept . Whenever you use a bludgeoning weapon to deal nonlethal sneak attack damage to a flat-footed opponent, roll your sneak attack dice twice, totaling the results as your nonlethal sneak attack damage for that attack.",
    )
    val savingShieldCombat = FeatDef(
        id = "combat_saving_shield_combat",
        name = "Saving Shield",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("shield_proficiency"),
        ),
        benefit = "Prerequisite: Shield Proficiency . Whenever an adjacent ally is the target of an attack, you can, as an immediate action , grant that adjacent ally a +2 shield bonus to AC . You must be wielding a light shield, heavy shield, or tower shield to use this feat.",
    )
    val schoolStrikeCombat = FeatDef(
        id = "combat_school_strike_combat",
        name = "School Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Prerequisite: Wizard school class feature, Improved Unarmed Strike . When you gain this feat, choose one arcane school power that you can use to affect no more than one opponent. If you make a successful unarmed strike against an opponent, in addition to dealing your unarmed strike damage, you can use a swift action to deliver the effects of the chosen school power to that opponent. Doing so provokes no attacks of opportunity . You can take this feat multiple times. Each time you take it, you apply it to a different qualifying arcane school power.",
    )
    val scorchingWeaponsCombatIfrit = FeatDef(
        id = "combat_scorching_weapons_combat_ifrit",
        name = "Scorching Weapons",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        benefit = "Prerequisite: Ifrit . You gain a +2 bonus on saving throws against fire attacks and spells with the fire descriptor or light descriptor. As a swift action , you can make up to two held manufactured metallic weapons become red-hot for 1 round, dealing 1 additional point of fire damage with a successful hit. This does not stack with other effects that add fire damage to weapons, such as the flaming weapon special ability.",
    )
    val seaHunterCombatMerfolk = FeatDef(
        id = "combat_sea_hunter_combat_merfolk",
        name = "Sea Hunter",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_expertise"),
        ),
        benefit = "Prerequisite: Combat Expertise , merfolk . When you make a successful melee attack against a swimming target, as a free action you can attempt to knock the target off balance. Treat this as a trip combat maneuver . If you succeed, the target is considered off balance (see Table: Combat Adjustments Underwater ) until it recovers its balance, usually by making a Swim check on its turn. This feat has no effect on creatures with a swim speed, those using magic such as freedom of movement , and creatures that can’t be tripped .",
    )
    val secondChanceCombat = FeatDef(
        id = "combat_second_chance_combat",
        name = "Second Chance",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , base attack bonus +6. When making a full attack , if you miss on your first attack, you can forgo making any other attacks for the rest of your turn to reroll that attack at your highest base attack bonus .",
    )
    val secondWindCombatPerformance = FeatDef(
        id = "combat_second_wind_combat_performance",
        name = "Second Wind",
        types = setOf(FeatType.COMBAT, FeatType.PERFORMANCE),
        prerequisites = listOf(
            Prerequisite.HasFeat("endurance"),
        ),
        benefit = "Prerequisite: Endurance . Benefit(s) When you spend a swift action to attempt a performance combat check, you gain a +2 bonus on your performance combat check, and if you are shaken , sickened , or fatigued , these conditions are suppressed until the end of your next turn.",
    )
    val seethingHatredCombat = FeatDef(
        id = "combat_seething_hatred_combat",
        name = "Seething Hatred",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("slayer_studied_target"),
        ),
        benefit = "Prerequisite: Studied target class feature. Select a creature type from the Ranger Favored Enemies table. When you designate a creature of this type as your studied target and hit it with a melee or ranged weapon attack, your favored target bonus on damage rolls against it is doubled.",
    )
    val seizeAdvantageCombat = FeatDef(
        id = "combat_seize_advantage_combat",
        name = "Seize Advantage",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Opportune parry and riposte deed. When your foe is using Power Attack and you successfully use the opportune parry and riposte deed to parry its attack and then respond with a riposte, you add your foe’s current bonus on damage rolls from Power Attack to your own damage roll, but you do not take the penalty to hit from your foe’s Power Attack .",
    )
    val serpentLashCombat = FeatDef(
        id = "combat_serpent_lash_combat",
        name = "Serpent Lash",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("weapon_finesse"),
        ),
        benefit = "Prerequisite: Weapon Finesse , proficient in whip . As a standard action , you can make a disarm or trip maneuver with your whip . If it succeeds, you can make an additional disarm or trip maneuver with the same bonus against a target adjacent to the first and also within your whip’s reach.",
    )
    val shadowStrikeCombat = FeatDef(
        id = "combat_shadow_strike_combat",
        name = "Shadow Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1. You can deal precision damage, such as sneak attack damage, against targets with concealment (but not total concealment ).",
    )
    val shadowsOfFearCombat = FeatDef(
        id = "combat_shadows_of_fear_combat",
        name = "Shadows of Fear",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Hidden strike +2d8 or sneak attack +2d6. The first time each round that you hit a creature suffering from a fear effect, you can deal hidden strike or sneak attack damage as if you were flanking that creature ( improved uncanny dodge and other effects that prevent flanking also prevent a hidden strike or sneak attack from this feat).",
    )
    val sharpclawCombatRatfolk = FeatDef(
        id = "combat_sharpclaw_combat_ratfolk",
        name = "Sharpclaw",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        benefit = "Prerequisite: Ratfolk . You gain two claw attacks. These are primary natural attacks that deal 1d4 points of damage.",
    )
    val shatterspellCombatDwarf = FeatDef(
        id = "combat_shatterspell_combat_dwarf",
        name = "Shatterspell",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("disruptive"),
            Prerequisite.HasFeat("spellbreaker"),
        ),
        benefit = "Prerequisite: Disruptive , Spellbreaker , dwarf , 10th-level fighter . As a standard action , you can attempt to sunder an ongoing spell effect as if you had the spell sunder rage power . You may use this feat once per day, plus one additional time per day for every 5 points by which your base attack bonus exceeds +10.",
    )
    val shieldGauntletStyleCombatStyle = FeatDef(
        id = "combat_shield_gauntlet_style_combat_style",
        name = "Shield Gauntlet Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        benefit = "Prerequisite: Weapon Focus ( gauntlet or spiked gauntlet ), proficiency with bucklers and light shields. When using this style, if you begin your turn wearing a gauntlet or spiked gauntlet on your off hand, and you are not using that hand to hold or make attacks with any other weapons or shield, you gain a +1 shield bonus to AC. You lose this shield bonus whenever you attack with your gauntlet or hold a weapon or shield in that hand. While receiving this shield bonus to AC, your gauntlet or spiked gauntlet is treated as a buckler for the purpose of using other feats and abilities (though you are also considered to have a free hand). This feat acts as the Improved Unarmed Strike feat for the purpose of satisfying the prerequisites of the Deflect Arrows and Snatch Arrows feats.",
    )
    val shieldSpecializationCombat = FeatDef(
        id = "combat_shield_specialization_combat",
        name = "Shield Specialization",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("shield_focus"),
            Prerequisite.HasClassLevel("fighter", 4),
        ),
        benefit = "Prerequisite: Proficiency with selected shield, Shield Focus , fighter level 4th. Choose one type of shield (buckler, light, heavy, or tower shield). With the selected shield, you gain a +2 bonus to your Armor Class against critical hit confirmation rolls. In addition, you may add your base shield bonus (including the bonus from Shield Focus but not including enhancement bonuses) to your CMD . You can gain this feat multiple times. Its effects do not stack. Each time you take the feat, it applies to a new type of shield.",
    )
    val shieldWallCombatTeamwork = FeatDef(
        id = "combat_shield_wall_combat_teamwork",
        name = "Shield Wall",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasFeat("shield_proficiency"),
        ),
        benefit = "Prerequisite: Shield Proficiency . Whenever you are wielding a shield and are adjacent to an ally wielding a shield who also has this feat, the AC bonus from your shield increases, depending on the shield wielded by your ally.",
    )
    val shieldOfSwingsCombat = FeatDef(
        id = "combat_shield_of_swings_combat",
        name = "Shield of Swings",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Str 13, Power Attack , base attack bonus +1. When you take a full-attack action while wielding a two-handed weapon, you can choose to reduce the damage by 1/2 to gain a +4 shield bonus to AC and CMD until the beginning of your next turn. The reduction in damage applies until the beginning of your next turn.",
    )
    val shieldedGauntletAttackCombat = FeatDef(
        id = "combat_shielded_gauntlet_attack_combat",
        name = "Shielded Gauntlet Attack",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_shield_gauntlet_style_combat_style"),
        ),
        benefit = "Prerequisite: Shield Gauntlet Style , Weapon Focus ( gauntlet or spiked gauntlet ), proficiency with bucklers and light shields. While using Shield Gauntlet Style , you can calculate the damage of your gauntlet or spiked gauntlet using the sacred weapon damage value of a warpriest with a level 4 less than your base attack bonus . The style also allows you to take one attack of opportunity each round that does not count toward your maximum number of attacks of opportunity . This must be used to make an attack with your gauntlet (or spiked gauntlet ), or a disarm or steal combat maneuver . You do not provoke an attack of opportunity for performing either combat maneuver , and you are able to attempt a steal combat maneuver with this attack of opportunity despite the maneuver normally requiring a standard action .",
    )
    val shieldedGauntletMasterCombat = FeatDef(
        id = "combat_shielded_gauntlet_master_combat",
        name = "Shielded Gauntlet Master",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_shielded_gauntlet_attack_combat"),
            Prerequisite.HasFeat("combat_shield_gauntlet_style_combat_style"),
        ),
        benefit = "Prerequisite: Shielded Gauntlet Attack , Shield Gauntlet Style , Weapon Focus ( gauntlet or spiked gauntlet ), proficiency with bucklers and light shields. While using Shield Gauntlet Style , you no longer lose your shield bonus to AC when you attack with your gauntlet (or spiked gauntlet ) or use it to hold a weapon. In addition, you add your gauntlet’s enhancement bonus to the shield bonus to AC granted by this feat as if it were a shield enhancement bonus .",
    )
    val shikigamiManipulationCombat = FeatDef(
        id = "combat_shikigami_manipulation_combat",
        name = "Shikigami Manipulation",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("catch_off_guard"), Prerequisite.HasFeat("throw_anything"))),
            Prerequisite.HasFeat("combat_shikigami_mimicry_combat"),
            Prerequisite.HasFeat("combat_shikigami_style_combat_style"),
            Prerequisite.HasSkillRanks("use_magic_device", 5),
        ),
        benefit = "Prerequisite: Catch Off-Guard or Throw Anything , Shikigami Mimicry , Shikigami Style , Use Magic Device 5 ranks. While using Shikigami Style , you can treat any magical item you’re using as an improvised weapon as if it granted an enhancement bonus on attack and damage rolls equal to the item’s caster level divided by 4 (minimum +1), to a maximum bonus of +5. A character with this feat and Equipment Trick who uses magical equipment to perform a trick can add a bonus equal to the item’s caster level divided by 4 (minimum +1) on skill or combat maneuver checks attempted as part of the trick.",
    )
    val shikigamiMimicryCombat = FeatDef(
        id = "combat_shikigami_mimicry_combat",
        name = "Shikigami Mimicry",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("catch_off_guard"), Prerequisite.HasFeat("throw_anything"))),
            Prerequisite.HasFeat("combat_shikigami_style_combat_style"),
        ),
        benefit = "Prerequisite: Catch Off-Guard or Throw Anything , Shikigami Style . While in Shikigami Style , you can take a –2 penalty on attack rolls to treat an improvised weapon as if it had one of the following weapon special qualities until the start of your next turn: blocking, brace, disarm , distracting, nonlethal , performance, or trip . If the weapon has the fragile special quality or broken condition, you can treat it as if it had the jagged special quality.",
    )
    val shikigamiStyleCombatStyle = FeatDef(
        id = "combat_shikigami_style_combat_style",
        name = "Shikigami Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("catch_off_guard"), Prerequisite.HasFeat("throw_anything"))),
        ),
        benefit = "Prerequisite: Catch Off-Guard or Throw Anything . While in this style, you deal damage with improvised weapons as if they were one size category larger. For every style feat you have that lists Shikigami Style as a prerequisite, treat the improvised weapon as an additional size category larger, to a maximum of three sizes larger than its actual size.",
    )
    val shrapnelStrikeCombat = FeatDef(
        id = "combat_shrapnel_strike_combat",
        name = "Shrapnel Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.HasFeat("improved_sunder"),
            Prerequisite.HasFeat("power_attack"),
        ),
        benefit = "Prerequisite: Str 15, Improved Sunder , Power Attack . When you attempt a Strength check to break an object that can shatter (nothing made of paper, cloth, leather, or other soft, pliable material), you gain a bonus on the Strength check equal to your base attack bonus . If you surpass the object’s break DC, you can send shards of its material f lying out in all directions, dealing an amount of piercing, slashing, and bludgeoning damage equal to 1d4 plus 1 point per point of the object’s hardness to all creatures within 10 feet of the object, including yourself.",
    )
    val shrewdTacticianCombat = FeatDef(
        id = "combat_shrewd_tactician_combat",
        name = "Shrewd Tactician",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("alertness"),
            Prerequisite.HasFeat("combat_reflexes"),
        ),
        benefit = "Prerequisite: Alertness , Combat Reflexes . Opponents do not gain a +2 bonus on attack rolls for flanking you, although they can still sneak attack you. You also gain a +3 bonus on Sense Motive checks made to resist a foe’s Bluff checks to feint in combat. Source PPC:WMH If using the optional Stamina Pool rules , the following trick may be used with this feat. Combat Trick : When an opponent attempts a feint against you, you can spend up to 5 stamina points to increase the DC of the skill check made to feint by 1 per point of stamina spent.",
    )
    val shrugOnCombat = FeatDef(
        id = "combat_shrug_on_combat",
        name = "Shrug On",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, medium armor proficiency. As a full-round action , you can shrug yourself into the largest and most protective section of a suit of armor with which you are proficient. The armor does not grant any magical benefits in this state, and its armor check penalty and maximum Dexterity bonus to AC are both 2 worse than normal. When donned using this feat, medium armor grants a +3 armor bonus , and heavy armor grants a +5 armor bonus .",
    )
    val sidestepCombat = FeatDef(
        id = "combat_sidestep_combat",
        name = "Sidestep",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
        ),
        benefit = "Prerequisite: Dex 13, Dodge , Mobility . Whenever an opponent misses you with a melee attack, you may move 5 feet as an immediate action so long as you remain within that opponent’s threatened area. This movement does not provoke attacks of opportunity . If you take this step, you cannot take a 5-foot step during your next turn. If you take an action to move during your next turn, subtract 5 feet from your total movement.",
    )
    val siegeCommanderCombat = FeatDef(
        id = "combat_siege_commander_combat",
        name = "Siege Commander",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("craft", 5),
            Prerequisite.HasSkillRanks("knowledge_engineering", 1),
        ),
        benefit = "Prerequisite: Craft (siege weapon) 5 ranks, Knowledge (engineering) 5 ranks or Profession (siege engineer) 1 rank. When you lead a siege engine assembly crew, you grant all of its members a +4 competence bonus on checks to assemble or move the weapon. You also halve the time required to assemble a siege engine .",
    )
    val siegeEngineerCombat = FeatDef(
        id = "combat_siege_engineer_combat",
        name = "Siege Engineer",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_engineering", 5),
        ),
        benefit = "Prerequisite: Knowledge (engineering) 5 ranks or Profession (siege engineer) 5 ranks, proficiency with one siege engine . You are considered to be proficient with all siege weapons . Also, when you are crew lead for a siege engine, you do not generate mishaps on the roll of a natural 1. Each siege engine is an exotic weapon.",
    )
    val siegeGunnerCombat = FeatDef(
        id = "combat_siege_gunner_combat",
        name = "Siege Gunner",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_siege_engineer_combat"),
            Prerequisite.HasSkillRanks("profession", 5),
        ),
        benefit = "Prerequisite: Siege Engineer , Profession (siege engineer) 5 ranks. You take no size penalty for aiming a direct-fire siege weapon larger than yourself. If you operate an indirect-fire siege weapon and miss, you misdirect fire by 1 square per range increment. Direct-fire weapons impose a –2 attack roll penalty per size category by which the weapon is larger than the creature aiming it. An indirect-fire weapon that misses misdirects fire by 1d4 squares per range increment.",
    )
    val signatureStrikeTauntCombat = FeatDef(
        id = "combat_signature_strike_taunt_combat",
        name = "Signature Strike Taunt",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("precise_shot"),
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.MinBaseAttackBonus(9),
            Prerequisite.HasSkillRanks("intimidate", 9),
        ),
        benefit = "Prerequisite: Precise Shot , Signature Strike Style , Weapon Focus , base attack bonus +9, Intimidate 9 ranks. Creatures that gain the shaken condition as a result of Signature Strike Style also take a –2 penalty to AC for the duration of the shaken condition that feat causes. While the shaken condition persists, you do not provoke attacks of opportunity when performing combat maneuvers against that target.",
    )
    val signatureStrikeTriumphCombat = FeatDef(
        id = "combat_signature_strike_triumph_combat",
        name = "Signature Strike Triumph",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("precise_shot"),
            Prerequisite.HasFeat("combat_signature_strike_taunt_combat"),
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.MinBaseAttackBonus(11),
            Prerequisite.HasSkillRanks("intimidate", 11),
        ),
        benefit = "Prerequisite: Precise Shot , Signature Strike Style , Signature Strike Taunt , Weapon Focus , base attack bonus +11, Intimidate 11 ranks. When you use Signature Strike Style to give a creature the shaken condition, increase the duration to 1d4+1 rounds. When you confirm a critical hit against a creature marked by your Signature Strike Style , one ally within 60 feet who can see you can attempt a new saving throw against one ongoing effect with the emotion, fear , or mind-affecting descriptor caused by the marked creature.",
    )
    val silentKillCombat = FeatDef(
        id = "combat_silent_kill_combat",
        name = "Silent Kill",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("stealth", 12),
        ),
        benefit = "Prerequisite: Stealth 12 ranks; assassinate advanced slayer talent or ninja master trick. When you kill a creature during a surprise round, you can attempt a Stealth check, opposed by the Perception checks of potential observers, to prevent them from noticing your action and subsequently identifying you as the assailant.",
    )
    val slashingGraceCombat = FeatDef(
        id = "combat_slashing_grace_combat",
        name = "Slashing Grace",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("weapon_finesse"),
        ),
        benefit = "Prerequisite: Dex 13, Weapon Finesse , Weapon Focus with chosen weapon. Choose one kind of light or one-handed slashing weapon (such as the longsword ). When wielding your chosen weapon one-handed, you can treat it as a one-handed piercing melee weapon for all feats and class abilities that require such a weapon (such as a swashbuckler’s or a duelist’s precise strike) and you can add your Dexterity modifier instead of your Strength modifier to that weapon’s damage. The weapon must be one appropriate for your size.",
    )
    val slayerSFeintCombat = FeatDef(
        id = "combat_slayer_s_feint_combat",
        name = "Slayer’s Feint",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("acrobatic"), Prerequisite.HasClassLevel("slayer", 1))),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasSkillRanks("acrobatics", 1),
        ),
        benefit = "Prerequisite: Dex 15, Acrobatic or slayer level 1st, Combat Expertise , Acrobatics 1 rank. You can use Acrobatics instead of Bluff to feint in combat.",
    )
    val sleeperHoldCombat = FeatDef(
        id = "combat_sleeper_hold_combat",
        name = "Sleeper Hold",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("greater_grapple"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Greater Grapple , base attack bonus +8. You must declare that you are using this feat before you make a combat maneuver check to maintain a grapple (thus a failed check to maintain the grapple ruins the attempt). If you maintain a grapple for a number of consecutive rounds equal to your opponent’s Constitution bonus (minimum 1 round), you can attempt to knock out your opponent. The victim must succeed at a Fortitude save (DC 10 + 1/2 your character level + your Str modifier) or else it falls unconscious for 1d4 rounds. Each successive round you attempt this, the target takes a cumulative –1 penalty on its saving throw. When you use this feat, you take an additional –2 penalty to your AC. Creatures that are immune to bleed damage, stunning, or critical hits are immune to this ability.",
    )
    val slidingAxeThrowCombat = FeatDef(
        id = "combat_sliding_axe_throw_combat",
        name = "Sliding Axe Throw",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Dexterity 13, base attack bonus +1. You can choose to take a –2 penalty on a ranged attack roll with an axe, bouncing it or sliding it along the ground. If the target is flat-footed , running, or charging, this attack ignores any bonuses to the target’s AC from its shield. If the attack hits, you may immediately make a trip attempt against the target as a free action. If you fail to trip your opponent, your opponent does not get an attempt to trip you in return.",
    )
    val slidingDashCombat = FeatDef(
        id = "combat_sliding_dash_combat",
        name = "Sliding Dash",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasSkillRanks("bluff", 3),
        ),
        benefit = "Prerequisite: Dex 15, Acrobatics 10 ranks or acrobatic charge class feature, Bluff 3 ranks. When charging, instead of moving to the closest space from which you can attack your target, you can move to the space adjacent to your target and on the other side of it, as long as you move through the closest space from which you can attack the target and through the target’s space to get there. When you move through the target’s space, you must attempt an Acrobatics check with a DC equal to 10 + your opponent’s CMD . Success allows you to move through the target’s space without provoking an attack of opportunity from that target, and when you arrive in the destination space and make your attack, the target is considered flanked for that attack (or the first attack if you have more than one attack on a charge). On a failed check, you instead provoke an attack of opportunity and complete the charge as normal. Whether or not you succeed at the Acrobatics check, you take a –4 penalty to your AC until the start of your turn, instead of the normal –2 penalty. When charging, you must end the movement part of a charge in the closest space in which you can attack your target.",
    )
    val slingFlailCombat = FeatDef(
        id = "combat_sling_flail_combat",
        name = "Sling Flail",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Weapon Focus (sling), base attack bonus +1. You can make melee attacks using your loaded sling, using that weapon’s normal statistics but treating it as a flail. Using a sling in this way does not expend mundane ammunition, but magical or masterwork ammunition loses its special properties after a single hit. Any feats you have that apply when you use a flail also apply when you use a loaded sling as a melee weapon.",
    )
    val smashingCrushCombat = FeatDef(
        id = "combat_smashing_crush_combat",
        name = "Smashing Crush",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("improved_sunder"),
            Prerequisite.HasFeat("combat_smashing_style_combat_style"),
        ),
        benefit = "Prerequisite: Str 13, Improved Sunder , Smashing Style , Weapon Focus with the chosen weapon. While using Smashing Style , if you successfully damage an object with the sunder combat maneuver , you reduce its hardness by 1. An object can’t have its hardness reduced to less than 50% of its normal hardness , and its hardness is restored when the damage dealt by the sunder attack is repaired.",
    )
    val smashingDentCombat = FeatDef(
        id = "combat_smashing_dent_combat",
        name = "Smashing Dent",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("improved_sunder"),
            Prerequisite.HasFeat("combat_smashing_crush_combat"),
            Prerequisite.HasFeat("combat_smashing_style_combat_style"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Str 13, Improved Sunder , Smashing Crush , Smashing Style , Weapon Focus with the chosen weapon, base attack bonus +6. While using Smashing Style , each time you damage a suit of armor with a sunder combat maneuver , you reduce its armor bonus to its Armor Class by 1 and increase its armor check penalty by 1. Armor cannot have its armor bonus to AC reduced to less than 50% of its normal bonus or its armor check penalty more than doubled. These reductions and increases both end when the damage dealt by the sunder is repaired.",
    )
    val smashingStyleCombatStyle = FeatDef(
        id = "combat_smashing_style_combat_style",
        name = "Smashing Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("improved_sunder"),
            Prerequisite.HasFeat("power_attack"),
        ),
        benefit = "Prerequisite: Str 13, Improved Sunder , Power Attack , Weapon Focus with the chosen weapon. Choose one weapon from the axes, hammers, or flails fighter weapon group. While using this style, when you succeed at a sunder combat maneuver check against a suit of armor worn by an opponent, you can immediately attempt a bull rush or trip combat maneuver against that target with the same combat maneuver bonus . This maneuver does not provoke attacks of opportunity . A character with the weapon training (axes, hammers, or flails) class feature can use Smashing Style with any axe, flail , or hammer , respectively, in addition to the chosen weapon.",
    )
    val smitingReversalCombat = FeatDef(
        id = "combat_smiting_reversal_combat",
        name = "Smiting Reversal",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasFeat("toughness"),
        ),
        benefit = "Prerequisite: Power Attack , Toughness . Three times per day after being targeted by the smite attack of an enemy, you can immediately make an attack of opportunity against the target. You gain a bonus on this attack roll equal to your Charisma bonus. If this attack of opportunity hits, you gain a bonus on the damage roll equal to your character level. This attack of opportunity ignores all damage reduction the creature possesses.",
    )
    val snapShotCombat = FeatDef(
        id = "combat_snap_shot_combat",
        name = "Snap Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("rapid_shot"),
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Dex 13, Point-Blank Shot , Rapid Shot , Weapon Focus , base attack bonus +6. While wielding a ranged weapon with which you have Weapon Focus , you threaten squares within 5 feet of you. You can make attacks of opportunity with that ranged weapon. You do not provoke attacks of opportunity when making a ranged attack as an attack of opportunity . While wielding a ranged weapon, you threaten no squares and can make no attacks of opportunity with that weapon.",
    )
    val socialBraveryCombat = FeatDef(
        id = "combat_social_bravery_combat",
        name = "Social Bravery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, bravery class feature. In social situations, your bravado protects you and makes you harder to read. Add your bravery bonus to the DCs of checks to demoralize you, feint against you, change your attitude, or convince you to perform a request (this also applies against Cutting Humiliation and Intoxicating Flattery ). Additionally, add a morale bonus equal to your bravery bonus on Bluff and Intimidate checks.",
    )
    val soloManeuversCombat = FeatDef(
        id = "combat_solo_maneuvers_combat",
        name = "Solo Maneuvers",
        types = setOf(FeatType.COMBAT),
        benefit = "Whenever you are the only one threatening an opponent, you gain a +1 bonus on combat maneuvers against that creature and a +1 bonus to CMD against combat maneuvers made by that creature.",
    )
    val sorcerousStrikeCombat = FeatDef(
        id = "combat_sorcerous_strike_combat",
        name = "Sorcerous Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Prerequisite: Sorcerer bloodline class feature, Improved Unarmed Strike . When you gain this feat, you choose one bloodline power that you can use to affect a single opponent. If you make a successful unarmed strike against an opponent, in addition to dealing your unarmed strike damage, you can spend a swift action to deliver the effects of the chosen bloodline power to that opponent. Doing so provokes no attacks of opportunity .",
    )
    val soulbladeCombat = FeatDef(
        id = "combat_soulblade_combat",
        name = "Soulblade",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_religion", 1),
            Prerequisite.HasSkillRanks("perception", 1),
        ),
        benefit = "Prerequisite: Knowledge (religion) 1 rank, Perception 1 rank. As a standard action , you can make a weapon attack against a haunt . If successful, your attack deals damage equal to your weapon dice plus any enhancement bonus (but not other bonuses, such as those granted by Strength , Weapon Specialization , or class features like sneak attack ). You can use any Vital Strike feat in order to enhance this attack.",
    )
    val soulwreckingStrikeCombat = FeatDef(
        id = "combat_soulwrecking_strike_combat",
        name = "Soulwrecking Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("vital_strike"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Vital Strike , base attack bonus +6. Whenever you use the attack action against a creature that is possessed, both the creature and any creature possessing it are damaged by your attack (the amount of damage includes your weapon’s damage dice, your Strength modifier, weapon special abilities, and so on). The possessing creature can attempt a Will save (DC = 10 + 1/2 your base attack bonus + your Charisma modifier) to halve the damage. Damage Reduction applies normally against this attack, but incorporeal creatures take full damage from this attack as if they were corporeal.",
    )
    val spearDancingReachCombat = FeatDef(
        id = "combat_spear_dancing_reach_combat",
        name = "Spear Dancing Reach",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 17),
            Prerequisite.HasFeat("combat_spear_dancing_spiral_combat"),
            Prerequisite.HasFeat("combat_spear_dancing_style_combat_style"),
            Prerequisite.HasFeat("two_weapon_fighting"),
            Prerequisite.HasFeat("weapon_finesse"),
        ),
        benefit = "Prerequisite: Dex 17, Spear Dancing Spiral , Spear Dancing Style , Two-Weapon Fighting , Weapon Finesse , Weapon Focus with the chosen weapon. While using Spear Dancing Style and making a full attack using the chosen weapon as a double weapon, you can grant the reach special weapon feature to one or both of the weapon’s ends until the end of your turn as a swift action .",
    )
    val spearDancingSpiralCombat = FeatDef(
        id = "combat_spear_dancing_spiral_combat",
        name = "Spear Dancing Spiral",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("combat_spear_dancing_style_combat_style"),
            Prerequisite.HasFeat("two_weapon_fighting"),
            Prerequisite.HasFeat("weapon_finesse"),
        ),
        benefit = "Prerequisite: Dex 15, Spear Dancing Style , Two-Weapon Fighting , Weapon Finesse , Weapon Focus with the chosen weapon. While using Spear Dancing Style , you gain the benefit of Weapon Finesse with the chosen weapon if it is appropriately sized for a creature of your size category. In addition, you can use any feat or ability that functions with a quarterstaff with your chosen weapon.",
    )
    val spearDancingStyleCombatStyle = FeatDef(
        id = "combat_spear_dancing_style_combat_style",
        name = "Spear Dancing Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("two_weapon_fighting"),
        ),
        benefit = "Prerequisite: Dex 13, Two-Weapon Fighting , Weapon Focus with the chosen weapon. Choose one weapon from the polearm or spear fighter weapon groups. While using this style, you grant the chosen weapon the double special weapon feature, using the weapon’s normal statistics for its main-hand end and the statistics of a light mace for its off-hand end. A character with the weapon training (polearms or spears) class feature can use Spear Dancing Style with any polearm or spear , respectively, in addition to the chosen weapon.",
    )
    val spikedDestroyerCombat = FeatDef(
        id = "combat_spiked_destroyer_combat",
        name = "Spiked Destroyer",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Proficient in spiked armor . When you succeed at a bull rush or overrun combat maneuver , you may automatically make an attack roll with your armor spikes against the target of the maneuver as a swift action , using your highest attack bonus . If using the optional Stamina Pool rules , the following trick may be used with this feat. Combat Trick : You can spend 4 stamina points after succeeding at a bull rush or overrun combat maneuver check to use Spiked Destroyer against that target as a free action .",
    )
    val spinningThrowCombat = FeatDef(
        id = "combat_spinning_throw_combat",
        name = "Spinning Throw",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_bull_rush"),
            Prerequisite.HasFeat("improved_trip"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("combat_ki_throw_combat"),
        ),
        benefit = "Prerequisite: Combat Expertise , Improved Bull Rush , Improved Trip , Improved Unarmed Strike , Ki Throw . On a successful unarmed trip combat maneuver against an opponent your size or smaller, you can spend a swift action to attempt a bull rush combat maneuver against that opponent. If your bull rush succeeds, you can move that opponent to any unoccupied square you threaten, then push that opponent the number of 5-foot increments your successful bull rush allows. The target is then knocked prone . If the bull rush fails, you can use the Ki Throw feat as normal. If you also have the Improved Ki Throw feat, a successful bull rush allows you to push the opponent into a space secondary targets occupy. You resolve this effect as if you used the Improved Ki Throw feat to throw the opponent into that space. Per the Ki Throw feat, a monk can use ki to affect creatures larger than himself with this feat.",
    )
    val spitVenomCombatNagaji = FeatDef(
        id = "combat_spit_venom_combat_nagaji",
        name = "Spit Venom",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        benefit = "Prerequisite: Nagaji . As a full-round action , you can spit poison up to 10 feet as a ranged touch attack . If you hit, the target must make a successful Fortitude save or be blinded for 1d6 rounds. The DC of this save is equal to 10 + 1/2 your total Hit Dice + your Constitution modifier. You can use this ability once per day plus one additional time per day for every three Hit Dice you have.",
    )
    val springHeeledReapingCombat = FeatDef(
        id = "combat_spring_heeled_reaping_combat",
        name = "Spring-Heeled Reaping",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 17),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("shot_on_the_run"), Prerequisite.HasFeat("spring_attack"))),
            Prerequisite.HasFeat("combat_spring_heeled_sprint_combat"),
            Prerequisite.HasFeat("combat_spring_heeled_style_combat_style"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Dex 17, Dodge , Mobility , Shot on the Run or Spring Attack , Spring-Heeled Sprint , Spring-Heeled Style , base attack bonus +11, proficiency with light armor. While using Spring-Heeled Style , whenever you use Shot on the Run or Spring Attack , you can attack two different creatures at any point in your movement. Each attack is made at your full attack bonus . Any creature that you attack in melee with this feat cannot make attacks of opportunity against you for that movement, as normal for Spring Attack .",
    )
    val springHeeledSprintCombat = FeatDef(
        id = "combat_spring_heeled_sprint_combat",
        name = "Spring-Heeled Sprint",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("shot_on_the_run"), Prerequisite.HasFeat("spring_attack"))),
            Prerequisite.HasFeat("combat_spring_heeled_style_combat_style"),
            Prerequisite.MinBaseAttackBonus(7),
        ),
        benefit = "Prerequisite: Dex 15, Dodge , Mobility , Shot on the Run or Spring Attack , Spring-Heeled Style , base attack bonus +7, proficiency with light armor. While using Spring-Heeled Style , you can move up to twice your speed when using the Shot on the Run or Spring Attack feats.",
    )
    val springHeeledStyleCombatStyle = FeatDef(
        id = "combat_spring_heeled_style_combat_style",
        name = "Spring-Heeled Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("shot_on_the_run"), Prerequisite.HasFeat("spring_attack"))),
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Dex 13, Dodge , Mobility , Shot on the Run or Spring Attack , base attack bonus +4, proficiency with light armor. If using this style during any round in which you take a move action to move 10 or more feet, you gain a +2 bonus on weapon attack rolls until the start of your next turn. While using this style, you gain the AC bonus feats from Mobility against attacks of opportunity provoked by making a ranged attack or loading a ranged weapon. A character with the armor training class feature can use Spring-Heeled Style while wearing any type of armor with which she is proficient.",
    )
    val stabbingShotCombat = FeatDef(
        id = "combat_stabbing_shot_combat",
        name = "Stabbing Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("rapid_shot"),
        ),
        benefit = "Prerequisite: Rapid Shot , elf . When adjacent to an opponent and making a full-attack action with a longbow or shortbow (including composite bows), you may choose to make a melee attack against that opponent with a drawn arrow rather than firing it. If the attack hits—whether or not it does damage—your target is pushed back 5 feet away from you. You can then fire arrows from your bow normally, at the original target, or at another target within range. This melee attack replaces the extra attack from Rapid Shot , and all of your attack rolls for the round (the melee attack and the ranged attacks) take a –2 penalty. If your initial attack leaves you with no enemies threatening you, you can make the subsequent ranged attack or attacks without provoking attacks of opportunity .",
    )
    val stageCombatantCombat = FeatDef(
        id = "combat_stage_combatant_combat",
        name = "Stage Combatant",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Weapon Focus , base attack bonus +5 When you make an attack with a weapon that you have Weapon Focus in, you take no penalty on the attack roll when you are attempting to make an attack that deals no damage or nonlethal damage . When making attacks that deal no damage or nonlethal damage , you take a –4 penalty on attack rolls .",
    )
    val staggeringFistCombat = FeatDef(
        id = "combat_staggering_fist_combat",
        name = "Staggering Fist",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(2),
        ),
        benefit = "Prerequisite: Dex 13, Wis 13, Improved Unarmed Strike , base attack bonus +2. When you damage a foe with your unarmed attack, you can also cause it to be staggered for 1 round (until just before your next turn). The target can avoid this with a successful Fortitude saving throw (DC = 10 + 1/2 your character level + your Wisdom modifier). You must declare that you are using this feat before you make your attack roll ; thus, a failed attack roll ruins the attempt. You can attempt to use this feat once per day for every 4 character levels you have, but no more than once per round. Constructs , incorporeal creatures, plants, undead , and creatures that are immune to critical hits cannot be affected by this ability.",
    )
    val stanceOfTheXornCombat = FeatDef(
        id = "combat_stance_of_the_xorn_combat",
        name = "Stance of the Xorn",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(3),
        ),
        benefit = "Prerequisite: Wisdom 15, base attack bonus +3. Flanking creatures do not gain a +2 bonus to attack you (this does not prevent you from being sneak attacked or denied your Dexterity bonus). A condition that makes you lose your Dex bonus to AC also makes you lose the benefits of this feat. Flanking opponents gain a +2 flanking bonus to hit.",
    )
    val starryGraceCombat = FeatDef(
        id = "combat_starry_grace_combat",
        name = "Starry Grace",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("weapon_finesse"),
        ),
        benefit = "Prerequisite: Dex 13, Weapon Finesse , Weapon Focus ( starknife ). When wielding a starknife , you can add your Dexterity modifier instead of your Strength modifier to that weapon’s damage. The starknife must be one appropriate for your size. You do not gain this benefit while fighting with two weapons or using flurry of blows , or any time another hand is otherwise occupied.",
    )
    val startlingGetawayCombat = FeatDef(
        id = "combat_startling_getaway_combat",
        name = "Startling Getaway",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Startling appearance class feature. During a surprise round, after taking an attack action to attack a creature unaware of your presence, you can take a move action to move. If you are already capable of taking both a standard and a move action in the surprise round, this feat does not grant you any additional actions. You can take only a single standard or move action during a surprise round.",
    )
    val startossCometCombat = FeatDef(
        id = "combat_startoss_comet_combat",
        name = "Startoss Comet",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("combat_startoss_style_combat_style"),
        ),
        benefit = "Prerequisite: Dex 13, Point-Blank Shot , Startoss Style , Weapon Focus with the chosen weapon. As a standard action , you can make a single ranged thrown weapon attack at your full attack bonus with the chosen weapon. If you hit, you deal damage normally and can make a second attack (at your full attack bonus ) against a target within one range increment of the first. You determine cover for this attack from the first target’s space instead of your space.",
    )
    val startossShowerCombat = FeatDef(
        id = "combat_startoss_shower_combat",
        name = "Startoss Shower",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("combat_startoss_comet_combat"),
            Prerequisite.HasFeat("combat_startoss_style_combat_style"),
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Dex 13, Point-Blank Shot , Startoss Comet , Startoss Style , Weapon Focus with the chosen weapon, base attack bonus +4. When you hit an opponent while using the Startoss Comet feat, you can continue to make attacks against foes that are within one range increment of all previous opponents. You determine cover for each attack from the most recently hit foe’s space instead of your space, and you cannot attack an individual foe more than once during this attack action.",
    )
    val startossStyleCombatStyle = FeatDef(
        id = "combat_startoss_style_combat_style",
        name = "Startoss Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("point_blank_shot"),
        ),
        benefit = "Prerequisite: Dex 13, Point-Blank Shot , Weapon Focus with the chosen weapon. Choose one weapon from the thrown fighter weapon group. While using this style and the chosen weapon, you gain a bonus on damage rolls made with the weapon equal to 2 + 2 per style feat you possess that lists Startoss Style as a prerequisite (maximum +6 damage). In addition to the chosen weapon, a character with this feat and the weapon training (thrown) class feature can use Startoss Style with any thrown weapons that she wields in one hand.",
    )
    val steadfastSlayerCombat = FeatDef(
        id = "combat_steadfast_slayer_combat",
        name = "Steadfast Slayer",
        types = setOf(FeatType.COMBAT),
        benefit = "If you are the only character threatening an opponent and you successfully attack the opponent with a two-handed melee weapon, for each size category larger than you that opponent is, you gain a +2 bonus on your melee damage roll.",
    )
    val steadyEngagementCombat = FeatDef(
        id = "combat_steady_engagement_combat",
        name = "Steady Engagement",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.HasFeat("stand_still"),
        ),
        benefit = "Prerequisite: Combat Reflexes , Stand Still , worshiper of the associated deity. If you use Stand Still to prevent an opponent from moving, you may make a disarm or trip combat maneuver against your target as an immediate action . If using the optional Stamina Pool rules , the following trick may be used with this feat. Combat Trick : You can spend up to 4 stamina points to gain a +1 bonus per stamina point spent on any combat maneuver check that you attempt as part of Steady Engagement.",
    )
    val stepUpAndStrikeCombat = FeatDef(
        id = "combat_step_up_and_strike_combat",
        name = "Step Up and Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("combat_following_step_combat"),
            Prerequisite.HasFeat("step_up"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Dex 13, Following Step , Step Up , base attack bonus +6. When using the Step Up or Following Step feats to follow an adjacent foe, you may also make a single melee attack against that foe at your highest base attack bonus . This attack counts as one of your attacks of opportunity for the round. Using this feat does not count toward the number of actions you can usually take each round. You can usually only take one standard action and one 5-foot step each round.",
    )
    val stickTogetherCombatTeamwork = FeatDef(
        id = "combat_stick_together_combat_teamwork",
        name = "Stick Together",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "When an adjacent ally with this feat moves, you can move up to your speed as an immediate action , as long as your movement ends adjacent to that ally. If you do so, you are staggered on your next turn. This movement provokes attacks of opportunity as normal.",
    )
    val stockStrikerSweepCombat = FeatDef(
        id = "combat_stock_striker_sweep_combat",
        name = "Stock-Striker Sweep",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(7),
        ),
        benefit = "Prerequisite: Stock-Striker Style , base attack bonus +7, pistol-whip gunslinger deed. When you are using Stock-Striker Style and successfully knock a target prone with the pistol-whip deed, as a swift action you can either push the target 5 feet away from you or perform the pistol-whip deed a second time against a foe that is adjacent to the first and within your reach. This second use of pistol-whip costs 0 grit points.",
    )
    val stockStrikerTakedownCombat = FeatDef(
        id = "combat_stock_striker_takedown_combat",
        name = "Stock-Striker Takedown",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("combat_stock_striker_sweep_combat"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Point-Blank Shot , Stock-Striker Style , Stock-Striker Sweep , base attack bonus +9, pistol-whip gunslinger deed. After you knock a target prone with the pistol-whip deed while using Stock-Striker Style, you can fire one barrel of a loaded firearm you’re wielding at the target as a move action ; if your firearm has the scatter weapon quality, you can instead make a scattering shot so long as you include the target in the area of effect. For this attack, you take no attack penalty for making a ranged attack against a prone target, and the critical multiplier of your weapon increases by 1 (to a maximum of ×5).",
    )
    val stranglerCombat = FeatDef(
        id = "combat_strangler_combat",
        name = "Strangler",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Prerequisite: Dex 13, sneak attack +1d6, Improved Grapple , Improved Unarmed Strike . Whenever you successfully maintain a grapple and choose to deal damage, you can spend a swift action to deal your sneak attack damage to the creature you are grappling .",
    )
    val streetCarnageCombat = FeatDef(
        id = "combat_street_carnage_combat",
        name = "Street Carnage",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.HasFeat("improved_bull_rush"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasFeat("combat_street_style_combat_style"),
            Prerequisite.HasFeat("combat_street_sweep_combat"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Str 15, Improved Bull Rush , Improved Unarmed Strike , Power Attack , Street Style , Street Sweep , base attack bonus +8 or monk level 7th. While using Street Style , the critical multiplier of your unarmed strikes becomes ×3, instead of ×2.",
    )
    val streetStyleCombatStyle = FeatDef(
        id = "combat_street_style_combat_style",
        name = "Street Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.HasFeat("improved_bull_rush"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Str 15, Improved Bull Rush , Improved Unarmed Strike , Power Attack , base attack bonus +4 or monk level 3rd. While using this style, once per round as a swift action when you hit a target with an unarmed strike , you can deal an extra 1d6 points of damage and attempt a bull rush combat maneuver against that target. You can enter the style stance for street style only while in urban terrain, and the stance ends immediately if you cease to be in urban terrain.",
    )
    val streetSweepCombat = FeatDef(
        id = "combat_street_sweep_combat",
        name = "Street Sweep",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.HasFeat("improved_bull_rush"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasFeat("combat_street_style_combat_style"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Str 15, Improved Bull Rush , Improved Unarmed Strike , Power Attack , Street Style , base attack bonus +6 or monk level 5th. While using Street Style , the first time each round that you deal damage with an unarmed strike to a foe that you bull rushed with Street Style since the beginning of your last turn, that foe must succeed at a Fortitude save (DC = 10 + your base attack bonus ) or be knocked prone and staggered for 1 round.",
    )
    val structuralStrikeCombatPanache = FeatDef(
        id = "combat_structural_strike_combat_panache",
        name = "Structural Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_engineering", 5),
        ),
        benefit = "Prerequisite: Knowledge (engineering) 5 ranks, precise strike class feature or precise strike deed. When using the duelist’s or swashbuckler’s precise strike, you can make a single strike as a standard action against an opponent that would be otherwise immune to your precise strike damage. If you hit, you deal your precise strike damage as normal against this enemy. When using the swashbuckler’s precise strike deed, you can spend 1 panache point as a swift action to deal your regular precise strike damage on a single attack against an opponent that would typically be immune. If you have both class features, you can use either option in order to apply the full damage from both versions of precise strike.",
    )
    val stunningAssaultCombat = FeatDef(
        id = "combat_stunning_assault_combat",
        name = "Stunning Assault",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(16),
        ),
        benefit = "Prerequisite: Str 13, Power Attack , base attack bonus +16. You can choose to take a –5 penalty on all melee attack rolls and combat maneuver checks to stun targets you hit with your melee attacks for 1 round. A successful Fortitude save negates the effect. The DC of this save is 10 + your base attack bonus . You must choose to use this feat before making the attack roll , and its effects last until your next turn.",
    )
    val stunningFistAdeptCombat = FeatDef(
        id = "combat_stunning_fist_adept_combat",
        name = "Stunning Fist Adept",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("stunning_fist"),
            Prerequisite.MinBaseAttackBonus(3),
        ),
        benefit = "Prerequisite: Stunning Fist , base attack bonus +3. Add +1 to the saving throw DC against your Stunning Fist attacks. This bonus does not stack with feats that grant you bonuses to the DC for saving throws against your Stunning Fist attacks, such as Mantis Style .",
    )
    val stunningIrruptionCombat = FeatDef(
        id = "combat_stunning_irruption_combat",
        name = "Stunning Irruption",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Str 15, Power Attack , base attack bonus +5. Before starting combat, you can attempt to break through a door, window, or wall to enter a room.",
    )
    val stunningPinCombat = FeatDef(
        id = "combat_stunning_pin_combat",
        name = "Stunning Pin",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_grapple"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("stunning_fist"),
        ),
        benefit = "Prerequisite: Improved Grapple , Improved Unarmed Strike , Stunning Fist . Whenever you pin an opponent, you can spend a swift action to make a Stunning Fist attempt against that opponent.",
    )
    val sunderBlessingCombat = FeatDef(
        id = "combat_sunder_blessing_combat",
        name = "Sunder Blessing",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("disruptive"),
            Prerequisite.HasClassLevel("fighter", 8),
        ),
        benefit = "Prerequisite: Disruptive , fighter level 8th. You can attempt to sunder an ongoing divine spell effect or divine spell-like ability by succeeding at a combat maneuver check.",
    )
    val sunderingStrikeCombat = FeatDef(
        id = "combat_sundering_strike_combat",
        name = "Sundering Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("improved_sunder"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Str 13, Improved Sunder , Power Attack , base attack bonus +9. Whenever you score a critical hit with a melee attack, you can sunder your opponent’s weapon, in addition to the normal damage dealt by the attack. If your confirmation roll exceeds your opponent’s CMD , you may deal damage to your opponent’s weapon as if from the sunder combat maneuver (roll normal damage to the weapon separately). This does not provoke an attack of opportunity . You must perform a sunder combat maneuver to sunder an opponent’s weapon. You can only apply the effects of one of the following feats to a given critical hit : Bull Rush Strike, Disarming Strike, Repositioning Strike, Sundering Strike, or Tripping Strike. You may choose to use this feat after you make your confirmation roll.",
    )
    val suppressiveFireCombatTeamwork = FeatDef(
        id = "combat_suppressive_fire_combat_teamwork",
        name = "Suppressive Fire",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasFeat("far_shot"),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("precise_shot"),
        ),
        benefit = "Prerequisite: Far Shot , Point-Blank Shot , Precise Shot , keen senses racial trait. Whenever you damage a target using a ranged attack, that target can’t make attacks of opportunity for 1 round against your allies who also have this feat when they move out of one of the target’s threatened squares.",
    )
    val surpriseFollowThroughCombatOrcHalfOrc = FeatDef(
        id = "combat_surprise_follow_through_combat_orc_half_orc",
        name = "Surprise Follow-Through",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("cleave"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Str 13, Cleave , Power Attack , base attack bonus +1. When using Cleave or Great Cleave , the second foe you attack on your turn is denied its Dexterity bonus against you.",
    )
    val surpriseStrikeCombatHalfling = FeatDef(
        id = "combat_surprise_strike_combat_halfling",
        name = "Surprise Strike",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_cautious_fighter_combat_halfling"),
            Prerequisite.HasFeat("combat_desperate_swing_combat_halfling"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Cautious Fighter , Desperate Swing , base attack bonus +6, halfling . Once per day, when fighting defensively or making an attack of opportunity while taking the total defense action with the Desperate Swing feat, you take no penalty on the attack roll .",
    )
    val swapPlacesCombatTeamwork = FeatDef(
        id = "combat_swap_places_combat_teamwork",
        name = "Swap Places",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        benefit = "Whenever you are adjacent to an ally who also has this feat, you can move into your ally’s square as part of normal movement. At the same time, your ally moves into your previous space as an immediate action . Both you and your ally must be willing and able to move to take advantage of this feat. Your ally must be the same size as you to utilize this feat. Your ally does not provoke an attack of opportunity from this movement, but you provoke as normal. This movement does not count against your ally’s movement on his next turn.",
    )
    val sweepingDodgeCombat = FeatDef(
        id = "combat_sweeping_dodge_combat",
        name = "Sweeping Dodge",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("dodge"),
        ),
        benefit = "Prerequisite: Dex 13, Dodge . Benefit(s) When you make a dueling dodge while wearing a cloak, you gain evasion (as the rogue ability). If a critical hit or sneak attack is scored on you, there is a 25% chance that the critical hit or sneak attack is negated and damage is instead rolled normally. This feat only applies until the attack that triggered the immediate action is resolved. This feat does not stack with the fortification armor special ability or similar effects.",
    )
    val swiftIronStyleCombatStyle = FeatDef(
        id = "combat_swift_iron_style_combat_style",
        name = "Swift Iron Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
        ),
        benefit = "Prerequisite: Str 13, Dex 13, proficiency with medium armor. While using this style, you treat the armor check penalty of your armor as if it were 1 less, and the maximum Dexterity bonus to AC as if it were 1 higher. A character with the armor training class feature can use Swift Iron Style while wearing any type of armor with which she is proficient. These benefits stack with armor training .",
    )
    val swiftRefugeCombat = FeatDef(
        id = "combat_swift_refuge_combat",
        name = "Swift Refuge",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("combat_swift_iron_style_combat_style"),
        ),
        benefit = "Prerequisite: Str 13, Dex 13, Swift Iron Style , proficiency with medium armor. Once per day when using Swift Iron Style , when you’re hit by a weapon, unarmed attack, or natural weapon , you can treat all dice other than the weapon’s base damage dice (including extra dice from sneak attack , critical hit , magic special weapon abilities, and Vital Strike ) as having rolled 1s. You can use this ability a second time per day when your base attack bonus reaches +8, and a third time at +16.",
    )
    val swiftSprintCombat = FeatDef(
        id = "combat_swift_sprint_combat",
        name = "Swift Sprint",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("combat_swift_iron_style_combat_style"),
            Prerequisite.HasFeat("combat_swift_refuge_combat"),
        ),
        benefit = "Prerequisite: Str 13, Dex 13, Swift Iron Style , Swift Refuge , proficiency with medium armor. When you’re charging, running, or taking no action in your turn other than movement, your armor does not reduce your movement.",
    )
    val swordAndPistolCombat = FeatDef(
        id = "combat_sword_and_pistol_combat",
        name = "Sword and Pistol",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("rapid_shot"),
            Prerequisite.HasFeat("combat_snap_shot_combat"),
            Prerequisite.HasFeat("two_weapon_fighting"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Dex 13, Point-Blank Shot , Rapid Shot , Snap Shot , Two-Weapon Fighting , base attack bonus +6. When you use the Two-Weapon Fighting feat while wielding a melee weapon and a crossbow or firearm, your attacks with the crossbow or firearm provoke no attacks of opportunity from foes that you threaten with your melee weapon. Making a ranged attack provokes attacks of opportunity .",
    )
    val swordplayDeflectionCombat = FeatDef(
        id = "combat_swordplay_deflection_combat",
        name = "Swordplay Deflection",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_feint"),
            Prerequisite.HasFeat("combat_swordplay_style_combat_style"),
            Prerequisite.HasFeat("combat_swordplay_upset_combat"),
            Prerequisite.MinBaseAttackBonus(7),
        ),
        benefit = "Prerequisite: Combat Expertise , Improved Feint , Swordplay Style , Swordplay Upset , Weapon Focus with the chosen weapon, base attack bonus +7. While using Swordplay Style , when you make one or more melee attacks, you can forgo a single melee attack to prepare an action to disrupt an opponent’s attack.",
    )
    val swordplayStyleCombatStyle = FeatDef(
        id = "combat_swordplay_style_combat_style",
        name = "Swordplay Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.MinBaseAttackBonus(3),
        ),
        benefit = "Prerequisite: Combat Expertise , Weapon Focus with the chosen weapon, base attack bonus +3. Choose one weapon from the heavy blades or light blades fighter weapon group. While using this style, wielding the chosen weapon, and fighting defensively or using either the total defense action or the Combat Expertise feat, you gain a +1 shield bonus to your Armor Class . In addition, you do not take the penalty on melee attacks from Combat Expertise on the first attack roll you make each turn. You still take the penalty on additional attacks, including attacks of opportunity . A character with the swashbuckler weapon training or weapon training (heavy blades or light blades) class feature can use Swordplay Style with any light or one-handed piercing melee weapon, heavy blade, or light blade, respectively, in addition to the chosen weapon.",
    )
    val swordplayUpsetCombat = FeatDef(
        id = "combat_swordplay_upset_combat",
        name = "Swordplay Upset",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_feint"),
            Prerequisite.HasFeat("combat_swordplay_style_combat_style"),
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Combat Expertise , Improved Feint , Swordplay Style , Weapon Focus with the chosen weapon, base attack bonus +5. While using Swordplay Style , as an immediate action , you can attempt a feint against an opponent that makes a melee attack against you and misses.",
    )
    val sympatheticRageCombatOrcHalfOrc = FeatDef(
        id = "combat_sympathetic_rage_combat_orc_half_orc",
        name = "Sympathetic Rage",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        benefit = "Prerequisite: Half-orc or orc , nonlawful. Whenever you are adjacent to an ally who is raging , you may choose to enter a similar but less powerful rage as a free action on your turn. This weaker rage gives you all the benefits and penalties of a barbarian’s rage , except your morale bonus to Strength and Constitution is only +2. There is no limit to how long you can rage , as long as you remain adjacent to a raging ally (for example, you could take a 5-foot step away from one raging ally toward another raging ally and maintain your rage). As with a barbarian’s rage , when this weaker rage ends, you are fatigued . You cannot use this feat if you are fatigued .",
    )
    val tacticalRepositionCombat = FeatDef(
        id = "combat_tactical_reposition_combat",
        name = "Tactical Reposition",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_improved_reposition_combat"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Reposition . When making a reposition combat maneuver , you can move an enemy into a trap or other hazardous area, such as a pit, wall scythe , or blade barrier . When you do so, the moved enemy is treated as though it had activated the trap or triggered the hazard, and it takes a –2 penalty to AC and on saving throws to mitigate the trap or hazard’s effects. You cannot reposition a foe into an intrinsically dangerous space such as a pit or blade barrier .",
    )
    val tailTerrorCombatKobold = FeatDef(
        id = "combat_tail_terror_combat_kobold",
        name = "Tail Terror",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, kobold . You can make a tail slap attack with your tail. This is a secondary natural attack that deals 1d4 points of bludgeoning damage. Furthermore, you can augment your tail slap attack with a kobold tail attachment. For the purpose of weapon feats, you are considered proficient with all kobold tail attachments.",
    )
    val tangleFeetCombatGoblin = FeatDef(
        id = "combat_tangle_feet_combat_goblin",
        name = "Tangle Feet",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.HasFeat("combat_underfoot_combat"),
        ),
        benefit = "Prerequisite: Dodge , Mobility , Underfoot , Goblin , Small size or smaller. When you successfully make an Acrobatics check to avoid provoking an attack of opportunity from a larger opponent when you move through its threatened area or its space, you can make that opponent lose its balance until the end of its next turn as a free action. While that creature’s balance is lost, if it attempts to move, it must make a successful DC 15 Acrobatics check or fall prone, wasting the move action. You can only affect one creature with this effect each round.",
    )
    val tantrumCombat = FeatDef(
        id = "combat_tantrum_combat",
        name = "Tantrum",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 1),
            Prerequisite.HasClassFeature("barbarian_rage"),
        ),
        benefit = "Prerequisite: Bluff 1 rank, rage class feature, gnome. You may use the Bluff skill to feint while raging. The effect of the feint lasts only until the first time you hit the target.",
    )
    val taskmasterCombatHobgoblin = FeatDef(
        id = "combat_taskmaster_combat_hobgoblin",
        name = "Taskmaster",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_demoralizing_lash_combat_hobgoblin"),
            Prerequisite.HasSkillRanks("intimidate", 5),
        ),
        benefit = "Prerequisite: Demoralizing Lash , Intimidate 5 ranks, Hobgoblin . As a standard action , you spur an ally, who must have fewer Hit Dice than yourself, to reckless effort. For 1 minute, the ally gains a +1 morale bonus on attack rolls , weapon damage rolls, and Will saves against mind-affecting effects. However, the ally also takes a –2 penalty to AC and on skill checks. To affect an unwilling ally, you must succeed at an Intimidate check with the same DC used to demoralize your ally. If you have 10 or more ranks in Intimidate , the morale bonus increases to +2.",
    )
    val teamUpCombat = FeatDef(
        id = "combat_team_up_combat",
        name = "Team Up",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("combat_gang_up_combat"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Gang Up, base attack bonus +6. When you and at least two of your allies are adjacent to an opponent, you can attempt the aid another action as a move action . Aid another is a standard action .",
    )
    val technologyAdeptCombat = FeatDef(
        id = "combat_technology_adept_combat",
        name = "Technology Adept",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("point_blank_shot"),
        ),
        benefit = "Prerequisite: Dex 13, Exotic Weapon Proficiency ( firearms ), Point-Blank Shot When you attack with a technological firearm that consumes charges, the save DC of any effect caused by that firearm increases by 1. If your bonuses from Point-Blank Shot apply, it increases by 2 instead.",
    )
    val telekineticMasteryCombatItemMastery = FeatDef(
        id = "combat_telekinetic_mastery_combat_item_mastery",
        name = "Telekinetic Mastery",
        types = setOf(FeatType.COMBAT, FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 5),
        ),
        benefit = "Prerequisite: Use Magic Device 5 ranks, base Fortitude save bonus +7. You can cause an item that has a transmutation spell of 4th level or higher in its construction requirements to cast telekinesis .",
    )
    val teleportTacticianCombat = FeatDef(
        id = "combat_teleport_tactician_combat",
        name = "Teleport Tactician",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.HasFeat("disruptive"),
            Prerequisite.HasFeat("spellbreaker"),
        ),
        benefit = "Prerequisite: Combat reflexes , Disruptive , Spellbreaker . Any creature using a teleportation effect to enter or leave a square threatened by you provokes an attack of opportunity , even if casting defensively or using a supernatural ability.",
    )
    val terrorizingDisplayCombatHobgoblin = FeatDef(
        id = "combat_terrorizing_display_combat_hobgoblin",
        name = "Terrorizing Display",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("dazzling_display"),
            Prerequisite.HasFeat("combat_demoralizing_lash_combat_hobgoblin"),
            Prerequisite.HasFeat("combat_taskmaster_combat_hobgoblin"),
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.HasSkillRanks("intimidate", 10),
        ),
        benefit = "Prerequisite: Dazzling Display , Demoralizing Lash , Taskmaster , Weapon Focus , Intimidate 10 ranks, Hobgoblin , proficiency with selected weapon. When you use Dazzling Display , in addition to its normal effects, you can use it to spur allies within 30 feet as if you had used the Taskmaster feat. Use the same Intimidate check to determine the effects of Dazzling Display and this feat.",
    )
    val thrillOfTheHuntCombat = FeatDef(
        id = "combat_thrill_of_the_hunt_combat",
        name = "Thrill of the Hunt",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("survival", 1),
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Survival 1 rank; base attack bonus +4 or track class feature. Once per day, when you succeed at a Survival check to find or follow a creature’s tracks, you can designate that creature to be your prize for a number of hours equal to 4 + your ranks in Survival . You gain a +2 morale bonus on Survival checks to follow your prize’s tracks and on weapon damage rolls against your prize. An animal companion can choose this feat as if it were an animal feat.",
    )
    val throatSlicerCombat = FeatDef(
        id = "combat_throat_slicer_combat",
        name = "Throat Slicer",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1. When using a one-handed, light, or natural weapon, you can deliver a coup de grace to an unconscious , bound, or pinned target (though not other kinds of helpless targets) as a standard action .",
    )
    val throwBackArrowsCombat = FeatDef(
        id = "combat_throw_back_arrows_combat",
        name = "Throw Back Arrows",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 17),
            Prerequisite.HasFeat("deflect_arrows"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("snatch_arrows"),
        ),
        benefit = "Prerequisite: Dex 17, Deflect Arrows , Improved Unarmed Strike , Snatch Arrows . When using the Snatch Arrows feat, you can throw a caught piece of ranged ammunition (such as an arrow, bolt, or sling bullet, but not a firearm bullet) as though it were a thrown weapon with a range increment of 20 feet (even though it isn’t your turn). The thrown ammunition deals the normal amount of damage for its type plus your Strength modifier, and you don’t take a penalty for throwing a weapon that isn’t designed to be thrown. This attack provokes attacks of opportunity as normal.",
    )
    val thunderAndFangCombat = FeatDef(
        id = "combat_thunder_and_fang_combat",
        name = "Thunder and Fang",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.HasFeat("two_weapon_fighting"),
        ),
        benefit = "Prerequisite: Str 15, Two-Weapon Fighting , Weapon Focus ( earth breaker ), Weapon Focus ( klar ) You can use an earth breaker as though it were a one-handed weapon. When using an earth breaker in one hand and a klar in your off hand, you retain the shield bonus your klar grants to your Armor Class even when you use it to attack. Treat your klar as a light weapon for the purposes of determining your two-weapon fighting penalty. An earth breaker is a two-handed weapon, preventing the use of a klar in one hand without imposing penalties for using the earth breaker one-handed. A klar can be used either as a one-handed weapon or a shield; it does not grant a bonus to AC during rounds in which it is used as a weapon.",
    )
    val touchOfSerenityCombat = FeatDef(
        id = "combat_touch_of_serenity_combat",
        name = "Touch of Serenity",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 18),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Wis 18, Improved Unarmed Strike , base attack bonus +8. You must declare that you are using this feat before you make your attack roll (thus a failed attack roll ruins the attempt). On a successful hit, the attack deals no damage and bestows no other effect or condition, but the target cannot cast spells or attack (including attacks of opportunity and attacks as immediate actions ) for 1 round unless it succeeds on a Will saving throw with a DC of 10 + 1/2 your character level + your Wisdom modifier. You may attempt a touch of serenity once per day for every four levels you have attained (but see Special ), and no more than once per round. A monk of the lotus receives Touch of Serenity as a bonus feat at 1st level, even if he does not meet the Prerequisites. A monk may attempt a touch of serenity a number of times per day equal to his monk level, plus one more time per day for every four levels he has in classes other than monk .",
    )
    val traditionalWeaponsCombat = FeatDef(
        id = "combat_traditional_weapons_combat",
        name = "Traditional Weapons",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
        ),
        benefit = "Prerequisite: Int 13. You receive a +2 bonus on combat maneuver checks against creatures wielding exotic weapons, firearms, or technological weapons. You also receive a +2 bonus to your CMD whenever an opponent attempts any combat maneuver against you while wielding such a weapon. You gain these bonuses only if you are not wielding an exotic weapon, firearm , or technological weapon .",
    )
    val treeHangerCombatVanara = FeatDef(
        id = "combat_tree_hanger_combat_vanara",
        name = "Tree Hanger",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("acrobatics", 1),
        ),
        benefit = "Prerequisite: Acrobatics 1 rank, vanara . You gain a +2 bonus to your CMD against all trip attacks. If your square has a branch or other sturdy large object that you could hang from, as a swift action you may make a DC 15 Acrobatics check to jump upward and use your tail to hang from that object. While hanging, you can’t be tripped , you ignore the effects of difficult terrain in your square, and you gain a +2 bonus to your CMD against bull rush , drag , and reposition attacks. If you leave that square (including if you are moved against your will), you lose your grip on the object and are no longer hanging. While hanging, you cannot use your tail for anything else.",
    )
    val trickRidingCombat = FeatDef(
        id = "combat_trick_riding_combat",
        name = "Trick Riding",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("ride", 9),
            Prerequisite.HasFeat("mounted_combat"),
        ),
        benefit = "Prerequisite: Ride 9 ranks, Mounted Combat . While wearing light or no armor , you do not need to make Ride skill checks for any task listed in the Ride skill with a DC of 15 or lower. You do not take a –5 penalty for riding a mount bareback. You can make a check using Mounted Combat to negate a hit on your mount twice per round instead of just once.",
    )
    val trickShooterCombat = FeatDef(
        id = "combat_trick_shooter_combat",
        name = "Trick Shooter",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("deadly_aim"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Dex 13, Deadly Aim , base attack bonus +1. You gain a +2 bonus on ranged combat maneuvers . When you attempt to perform a ranged combat maneuver , you can refrain from damaging the target at no penalty.",
    )
    val trippingStaffCombat = FeatDef(
        id = "combat_tripping_staff_combat",
        name = "Tripping Staff",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_trip"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Trip , Weapon Focus ( quarterstaff ), base attack bonus +6. You treat quarterstaves as if they had the trip special feature. If you are a magus with the staff magus archetype, you can use spellstrike on any trip combat maneuver you make with the staff.",
    )
    val trippingStrikeCombat = FeatDef(
        id = "combat_tripping_strike_combat",
        name = "Tripping Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_trip"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Trip , base attack bonus +9. Whenever you score a critical hit with a melee attack, you can trip your opponent, in addition to the normal damage dealt by the attack. If your confirmation roll exceeds your opponent’s CMD , you may knock your opponent prone as if from the trip combat maneuver . This does not provoke an attack of opportunity . If you are tripped during your own trip attempt, you can drop your weapon to avoid being tripped . You must perform a trip combat maneuver to trip an opponent. You can only apply the effects of one of the following feats to a given critical hit : Bull Rush Strike , Disarming Strike , Repositioning Strike , Sundering Strike , or Tripping Strike . You may choose to use this feat after you make your confirmation roll.",
    )
    val trippingTwirlCombat = FeatDef(
        id = "combat_tripping_twirl_combat",
        name = "Tripping Twirl",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_trip"),
            Prerequisite.HasFeat("combat_tripping_staff_combat"),
            Prerequisite.MinBaseAttackBonus(12),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Trip , Tripping Staff , Weapon Focus ( quarterstaff ), Weapon Specialization (quarterstaff ), base attack bonus +12. As a full-round action , while wielding a quarterstaff two-handed, you can attempt a trip combat maneuver against each enemy adjacent to you. If you are a magus with the staff magus archetype, you can use spellstrike on any one trip combat maneuver you make with the staff.",
    )
    val twinThundersCombat = FeatDef(
        id = "combat_twin_thunders_combat",
        name = "Twin Thunders",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("two_weapon_fighting"), Prerequisite.HasClassFeature("monk_flurry_of_blows"))),
        ),
        benefit = "Prerequisite: Dwarf or gnome , defensive training racial trait, Two-Weapon Fighting or flurry of blows class feature, Weapon Focus with both wielded weapons. Once per round, when wielding a bludgeoning weapon in each hand against a creature with the giant subtype, if you hit the creature with your off-hand weapon after you hit with your primary weapon, roll the damage dice for your off-hand weapon twice and add the results together before adding any bonuses. Such extra weapon damage dice are not multiplied on a critical hit .",
    )
    val twinThundersFlurryCombat = FeatDef(
        id = "combat_twin_thunders_flurry_combat",
        name = "Twin Thunders Flurry",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("monk_flurry_of_blows"),
            Prerequisite.HasFeat("combat_twin_thunders_combat"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Dwarf or gnome ; defensive training racial trait; Improved Two-Weapon Fighting and Two-Weapon Fighting , or flurry of blows class feature; Twin Thunders ; Weapon Focus with both wielded weapons; base attack bonus +6. You can trip a creature with the giant subtype of up to Huge size, and you gain a +2 bonus on damage rolls against creatures of the giant subtype. Further, each time you hit a creature of the giant subtype with your off-hand weapon after you hit that creature with your primary weapon, you can deal the extra off-hand weapon damage Twin Thunders grants you.",
    )
    val twinThundersMasterCombat = FeatDef(
        id = "combat_twin_thunders_master_combat",
        name = "Twin Thunders Master",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("monk_flurry_of_blows"),
            Prerequisite.HasFeat("combat_twin_thunders_combat"),
            Prerequisite.HasFeat("combat_twin_thunders_flurry_combat"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Dwarf or gnome ; defensive training racial trait; Improved Two-Weapon Fighting and Two-Weapon Fighting , or flurry of blows class feature; Twin Thunders ; Twin Thunders Flurry ; Weapon Focus with both wielded weapons; base attack bonus +9. Whenever you deal an opponent extra damage with the Twin Thunders feat, that opponent is shaken for 1 round. You also force that opponent to succeed at a Fortitude saving throw (DC 10 + half your level + your Str modifier) or become staggered for 1 round. If you use this feat to render staggered an opponent that is already staggered , you daze that opponent instead. In a similar way, you can stun an opponent that is already dazed .",
    )
    val twinnedFeintCombat = FeatDef(
        id = "combat_twinned_feint_combat",
        name = "Twinned Feint",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13. As a standard action , you can attempt to feint against a foe within your reach. If you succeed at the feint , you can make an additional feint attempt against a foe that is adjacent to the first one and also within reach. You can attempt only one additional feint per action with this feat. When you use this feat, you take a –2 penalty to your AC until your next turn. If you have the Improved Feint feat, you can use this feat as a move action instead.",
    )
    val twoHandedThrowerCombat = FeatDef(
        id = "combat_two_handed_thrower_combat",
        name = "Two-Handed Thrower",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
        ),
        benefit = "Prerequisite: Str 15. Whenever you use two hands to throw a one-handed or two-handed weapon, you gain a bonus on damage rolls equal to 1-1/2 times your Strength bonus. Using two hands to throw any weapon requires only a standard action for you. If you also have the Quick Draw feat, you can throw two-handed weapons at your full normal rate of attacks. You add your Strength bonus on thrown weapon damage, regardless of available hands. Throwing a two-handed weapon is a full-round action .",
    )
    val twoWeaponFeintCombat = FeatDef(
        id = "combat_two_weapon_feint_combat",
        name = "Two-Weapon Feint",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("two_weapon_fighting"),
        ),
        benefit = "Prerequisite: Dex 15, Int 13, Combat Expertise , Two-Weapon Fighting . While using Two-Weapon Fighting to make melee attacks, you can forgo your first primary-hand melee attack to make a Bluff check to feint an opponent.",
    )
    val twoWeaponGraceCombat = FeatDef(
        id = "combat_two_weapon_grace_combat",
        name = "Two-Weapon Grace",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("combat_fencing_grace_combat"),
            Prerequisite.HasFeat("combat_slashing_grace_combat"),
            Prerequisite.HasFeat("combat_starry_grace_combat"),
            Prerequisite.HasFeat("two_weapon_fighting"),
            Prerequisite.HasFeat("weapon_finesse"),
        ),
        benefit = "Prerequisite: Dex 15; Fencing Grace , Slashing Grace , or Starry Grace ; Two-Weapon Fighting ; Weapon Finesse . You can gain the benefit of the Fencing Grace , Slashing Grace , or Starry Grace feats while fighting with two weapons. Your penalties from two-weapon fighting increase by 2 on all attack rolls you make when doing so, and you can’t decrease the penalties to less than –2 even if other abilities would reduce the penalties further. Add 1/2 your Dexterity bonus to damage with your off-hand weapon instead of 1/2 your Strength modifier. If you attack without using your off-hand weapon, you can use the aforementioned feats despite your other hand being occupied. You gain no benefit from the listed feats if you don’t have a free hand.",
    )
    val uncannyDefenseCombatHalfling = FeatDef(
        id = "combat_uncanny_defense_combat_halfling",
        name = "Uncanny Defense",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_cautious_fighter_combat_halfling"),
            Prerequisite.MinBaseAttackBonus(3),
        ),
        benefit = "Prerequisite: Cautious Fighter , base attack bonus +3, halfling . While fighting defensively or taking the total defense action, you gain a bonus on your Reflex saving throws and to your CMD equal to 1/2 of the dodge bonus to AC you gained from taking that action.",
    )
    val underAndOverCombat = FeatDef(
        id = "combat_under_and_over_combat",
        name = "Under and Over",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_agile_maneuvers_combat"),
        ),
        benefit = "Prerequisite: Agile Maneuvers , Small size or smaller. If an opponent larger than you attempts to grapple you and fails, you may make a trip attack as an immediate action against that opponent with a +2 bonus. This does not provoke an attack of opportunity .",
    )
    val underfootCombat = FeatDef(
        id = "combat_underfoot_combat",
        name = "Underfoot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
        ),
        benefit = "Prerequisite: Dodge , Mobility , Small size or smaller. You receive a +4 dodge bonus on Acrobatics checks to move past opponents without provoking attacks of opportunity , so long as they are larger than you. In addition, you gain a +2 dodge bonus to Armor Class against attacks of opportunity caused when you move out of or within a larger opponent’s threatened area (this stacks with the +4 bonus provided by Mobility , for a total bonus of +6).",
    )
    val undersizedMountCombat = FeatDef(
        id = "combat_undersized_mount_combat",
        name = "Undersized Mount",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("ride", 1),
        ),
        benefit = "Prerequisite: Ride 1 rank. You can ride creatures of your size category, although encumbrance or other factors might limit how you can use this ability. Typically a mount suited for you is at least one size category larger than you.",
    )
    val unyieldingFerocityCombat = FeatDef(
        id = "combat_unyielding_ferocity_combat",
        name = "Unyielding Ferocity",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 19),
        ),
        benefit = "Prerequisite: Con 19, ferocity When you are reduced to 0 or fewer hit points, if you remain conscious from your ferocity monster ability, you can make a full attack on your next turn (or your current turn if you are reduced to 0 hit points on your own turn). If you do, you push your body to the point that your mind becomes more primitive, and you can no longer use any Charisma-, Dexterity-, or Intelligence-based skills except Acrobatics , Fly, Intimidate, or Ride, or any ability that requires patience or concentration (such as spellcasting) until your hit points are raised above 0. When using the ferocity ability, you are staggered while you have fewer than 0 hit points and thus can’t make a full attack.",
    )
    val upsettingShieldStyleCombatStyle = FeatDef(
        id = "combat_upsetting_shield_style_combat_style",
        name = "Upsetting Shield Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
        ),
        benefit = "Prerequisite: Dex 13, proficiency with bucklers. You can shield bash with a buckler as if it were a light shield, and you can use the buckler in conjunction with any feats or abilities that normally apply to light shields. While using this style, whenever you successfully deal damage to an opponent with a shield bash using your buckler, that opponent takes a –2 penalty on all attack rolls made against you until the start of your next turn.",
    )
    val upsettingStrikeCombat = FeatDef(
        id = "combat_upsetting_strike_combat",
        name = "Upsetting Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.HasFeat("improved_shield_bash"),
            Prerequisite.HasFeat("combat_upsetting_shield_style_combat_style"),
        ),
        benefit = "Prerequisite: Dex 15, Combat Reflexes , Improved Shield Bash , Upsetting Shield Style , proficiency with bucklers. While you are using Upsetting Shield Style , if a foe is taking a penalty on attack rolls against you as a result of Upsetting Shield Style , and that foe makes a melee attack roll against you that misses your AC by 5 or more, that foe provokes an attack of opportunity from you.",
    )
    val upsettingVengeanceCombat = FeatDef(
        id = "combat_upsetting_vengeance_combat",
        name = "Upsetting Vengeance",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.HasFeat("improved_shield_bash"),
            Prerequisite.HasFeat("combat_upsetting_shield_style_combat_style"),
            Prerequisite.HasFeat("combat_upsetting_strike_combat"),
        ),
        benefit = "Prerequisite: Dex 13, Combat Reflexes , Improved Shield Bash , Upsetting Shield Style , Upsetting Strike , proficiency with bucklers. While using Upsetting Shield Style , the penalty on attack rolls foes take for being hit by your shield bash attack applies to their attacks against any target. If an adjacent foe taking this penalty makes an attack roll against any target and misses the target’s AC by 5 or more, that foe provokes an attack of opportunity from you. You can only make one attack of opportunity against an opponent as a result of this feat or Upsetting Strike each round.",
    )
    val vanguardHustleCombat = FeatDef(
        id = "combat_vanguard_hustle_combat",
        name = "Vanguard Hustle",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("combat_bodyguard_combat"),
            Prerequisite.HasFeat("combat_combat_patrol_combat"),
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.HasFeat("combat_saving_shield_combat"),
            Prerequisite.HasFeat("combat_vanguard_style_combat_style"),
            Prerequisite.HasFeat("combat_vanguard_ward_combat"),
        ),
        benefit = "Prerequisite: Dex 13, Bodyguard , Combat Patrol , Combat Reflexes , Mobility , Saving Shield , Vanguard Style , Vanguard Ward , proficiency with light or heavy shields. Add half of your shield’s enhancement bonus to the shield bonus to AC that you grant to an ally using the Saving Shield feat. While using Vanguard Style , whenever you increase your threatened area with Combat Patrol , your ward retains the bonuses of Vanguard Style as long as he remains within your threatened area, and you can use Bodyguard , Saving Shield , and Vanguard Style whenever an ally that is within this threatened area is the target of an attack.",
    )
    val vanguardStyleCombatStyle = FeatDef(
        id = "combat_vanguard_style_combat_style",
        name = "Vanguard Style",
        types = setOf(FeatType.COMBAT, FeatType.STYLE),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_bodyguard_combat"),
            Prerequisite.HasFeat("combat_reflexes"),
        ),
        benefit = "Prerequisite: Bodyguard , Combat Reflexes , proficiency with light or heavy shields. While using this style, when an adjacent ally is required to make a Reflex saving throw, you can expend a use of an attack of opportunity to attempt the aid another action to improve your ally’s Reflex save. Your ally gains a +2 bonus to all Reflex saves while adjacent to you until the beginning of your next turn.",
    )
    val vanguardWardCombat = FeatDef(
        id = "combat_vanguard_ward_combat",
        name = "Vanguard Ward",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_bodyguard_combat"),
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.HasFeat("combat_vanguard_style_combat_style"),
        ),
        benefit = "Prerequisite: Bodyguard , Combat Reflexes , Vanguard Style , proficiency with light or heavy shields. While using Vanguard Style , when an adjacent ally is attacked or required to make a Reflex saving throw, you can expend a use of an attack of opportunity to use both Bodyguard and Vanguard Style to protect that ally.",
    )
    val vastHatredCombatGnome = FeatDef(
        id = "combat_vast_hatred_combat_gnome",
        name = "Vast Hatred",
        types = setOf(FeatType.COMBAT, FeatType.RACIAL),
        benefit = "Prerequisite: Gnome , hatred racial trait. Select two creature types (and subtypes where appropriate) from the list of potential favored enemies from the ranger class ability. Your +1 attack bonus from the hatred racial trait applies to creatures of the selected types (and subtypes). You may take this feat more than once. Its benefits do not stack. Each time you select this feat, you select two additional creature types to which your hatred racial trait applies.",
    )
    val viciousStompCombat = FeatDef(
        id = "combat_vicious_stomp_combat",
        name = "Vicious Stomp",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Prerequisite: Combat Reflexes , Improved Unarmed Strike . Whenever an opponent falls prone adjacent to you, that opponent provokes an attack of opportunity from you. This attack must be an unarmed strike.",
    )
    val vigilantChargerCombat = FeatDef(
        id = "combat_vigilant_charger_combat",
        name = "Vigilant Charger",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("combat_reflexes"),
        ),
        benefit = "Prerequisite: Str 13, Dex 13, Combat Reflexes . You can ready an action to charge when an enemy enters a specific space you designate. You must be able to charge the square both when you ready the charge and when the readied action triggers, or you cannot attempt the readied action. When you make a readied charge , you can move only up to your speed. You can’t ready an action to charge . Charging allows you to move up to twice your speed.",
    )
    val violentDisplayCombat = FeatDef(
        id = "combat_violent_display_combat",
        name = "Violent Display",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("dazzling_display"),
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Dazzling Display , Weapon Focus , base attack bonus +6. When you land a successful sneak attack or confirm a critical hit against a creature with a weapon with which you have Weapon Focus , you can use Dazzling Display as an immediate action . This feat is available to weretigers, weretiger-kin and those who associate with these creatures.",
    )
    val vulpinePounceCombat = FeatDef(
        id = "combat_vulpine_pounce_combat",
        name = "Vulpine Pounce",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_swift_kitsune_shapechanger"),
            Prerequisite.MinBaseAttackBonus(10),
        ),
        benefit = "Prerequisite: Swift Kitsune Shapechanger , base attack bonus +10, kitsune . A kitsune may select this feat any time she would gain a feat. When you change shape into your kitsune form and use the charge action in the same round, you can make a full attack against your opponent.",
    )
    val warningShotCombat = FeatDef(
        id = "combat_warning_shot_combat",
        name = "Warning Shot",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("precise_shot"),
            Prerequisite.HasFeat("weapon_focus"),
        ),
        benefit = "Prerequisite: Point-Blank Shot , Precise Shot , Weapon Focus , proficiency with the selected weapon. As a standard action , you can make a ranged touch attack using a ranged weapon with which you have Weapon Focus . If successful, instead of dealing damage or applying any other effects of the attack, you may attempt an Intimidate check to demoralize the target as a free action . The target doesn’t need to be within 30 feet, nor does it need to be able to see or hear you.",
    )
    val waveStrikeCombat = FeatDef(
        id = "combat_wave_strike_combat",
        name = "Wave Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 1),
        ),
        benefit = "Prerequisite: Weapon expertise class feature or Quick Draw , Bluff 1 rank. If on your first turn of combat you draw a melee weapon to attack an opponent within your reach, you can spend a swift action to make a Bluff check to feint against that opponent.",
    )
    val weaponVersatilityCombat = FeatDef(
        id = "combat_weapon_versatility_combat",
        name = "Weapon Versatility",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Weapon Focus , base attack bonus +1 When wielding a weapon with which you have Weapon Focus , you can shift your grip as a swift action so that your weapon deals bludgeoning, piercing, or slashing damage instead of the damage type normally dealt by that weapon. You may switch back to the weapon’s normal damage type or another damage type as a swift action .",
    )
    val weaponOfTheChosenCombat = FeatDef(
        id = "combat_weapon_of_the_chosen_combat",
        name = "Weapon of the Chosen",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Weapon Focus with deity’s favored weapon, must worship and receive spells from a deity. As a swift action , you can call upon your deity to guide an attack you make with your deity’s favored weapon. On your next attack in that round with that weapon, your weapon counts as magical for the purpose of overcoming damage reduction or striking an incorporeal creature. If your attack misses because of concealment , you can reroll your miss chance one time to see whether you actually hit.",
    )
    val weatheredWarriorCombat = FeatDef(
        id = "combat_weathered_warrior_combat",
        name = "Weathered Warrior",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("endurance"),
        ),
        benefit = "Prerequisite: Endurance . In areas of strong or severe wind or when affected by wind effects or spells that penalize ranged attacks, you take only half the ranged attack penalty. You can make ranged attacks in windstorm-level winds at a –4 penalty. Strong and severe winds impose –2 and –4 penalties on ranged attack rolls , respectively. Making ranged attacks in windstorms is impossible.",
    )
    val wheelingChargeCombatLocal = FeatDef(
        id = "combat_wheeling_charge_combat_local",
        name = "Wheeling Charge",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("mounted_combat"),
            Prerequisite.HasFeat("ride_by_attack"),
            Prerequisite.HasSkillRanks("ride", 5),
        ),
        benefit = "Prerequisite: Mounted Combat , Ride-By Attack , Ride 5 ranks. When you are mounted and use the charge action, your mount can make one turn of up to 90 degrees as part of the move, as long as each part of the move is at least 10 feet. You may make an attack during any part of this move. Your total movement for the round can’t exceed double your mounted speed. Allied creatures do not impede your charge, though you cannot attack from or end your move in an ally’s space. You cannot turn when making a charge.",
    )
    val whipMasteryCombat = FeatDef(
        id = "combat_whip_mastery_combat",
        name = "Whip Mastery",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(2),
        ),
        benefit = "Prerequisite: Weapon Focus (whip), base attack bonus +2. You no longer provoke attacks of opportunity when attacking with a whip. You can deal lethal damage with a whip, although you can still deal nonlethal damage when you want. Further, you can deal damage with a whip despite a creature’s armor bonus or natural armor bonus . Attacking with a whip provokes attacks of opportunity as if you used a ranged weapon. A whip deals no damage to a creature that has an armor bonus of +1 or natural armor bonus of +3.",
    )
    val whipSlingerCombat = FeatDef(
        id = "combat_whip_slinger_combat",
        name = "Whip-Slinger",
        types = setOf(FeatType.COMBAT),
        benefit = "Prerequisite: Proficient with sling. When wielding a sling, double sling, or halfling sling staff, you threaten areas around you as normal and can make attacks of opportunity with the sling into these threatened areas. The sling deals 1d4 nonlethal bludgeoning damage (1d6 for a Medium wielder), threatens a critical hit on a 20, and deals ×2 damage on a critical hit . If the sling isn’t loaded with ammunition when you make an attack of opportunity , you take a –4 penalty on the attack roll . Slings and double slings are ranged weapons, do not threaten areas, and cannot make attacks of opportunity . A halfling sling staff can be used as a simple melee weapon that deals bludgeoning damage equal to that of a club its size; as a melee weapon, it threatens areas normally and its wielder can make attacks of opportunity with it.",
    )
    val wildingStrikeCombat = FeatDef(
        id = "combat_wilding_strike_combat",
        name = "Wilding Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.HasFeat("general_wilding"),
        ),
        benefit = "Prerequisite: Str 13, Improved Unarmed Strike , Wilding . The damage die of your unarmed strikes increases to 1d6 (or 1d4 if you are Small). This does not stack with any other effects that increase the damage die of your unarmed strikes, including levels in classes such as monk . Increases to your actual size category (such as enlarge person ) still increase your damage die as normal.",
    )
    val winterSStrikeCombat = FeatDef(
        id = "combat_winter_s_strike_combat",
        name = "Winter’s Strike",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("vital_strike"),
            Prerequisite.HasSkillRanks("knowledge_nature", 5),
        ),
        benefit = "Prerequisite: Nature Magic or the ability to cast druid or ranger spells; Vital Strike , Knowledge (nature) 5 ranks. A number of times per day equal to your Wisdom modifier (minimum 1), when you use Vital Strike (or Improved Vital Strike or Greater Vital Strike ), your strike saps the strength of your opponent. The creature hit must succeed at a Fortitude save (DC = 10 + 1/2 your character level + your Wisdom modifier) or become fatigued for a number of rounds equal to your Wisdom modifier (minimum 1). You can choose to use this ability as a free action after you hit the target with the attack. This is a supernatural ability.",
    )
    val witchbreakerCombat = FeatDef(
        id = "combat_witchbreaker_combat",
        name = "Witchbreaker",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasFeat("iron_will"),
        ),
        benefit = "Prerequisite: Iron Will You gain a +2 bonus on saving throws against the hexes , spells, spell-like abilities , and supernatural abilities of hags and witches . In addition, whenever you confirm a critical hit against a hag or a witch , any of your allies affected by a mind-affecting effect from that creature can attempt a new saving throw against the effect as an immediate action .",
    )
    val wittyFeintCombat = FeatDef(
        id = "combat_witty_feint_combat",
        name = "Witty Feint",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 1),
        ),
        benefit = "Prerequisite: Bluff 1 rank, weapon training class feature, gnome . When you successfully feint against an opponent in combat, instead of denying the opponent his Dexterity bonus, you may gain a dodge bonus to your AC against his attacks. This bonus is equal to your weapon training bonus for your current weapon. The bonus lasts until combat ends, you switch opponents, or you switch to a different weapon, whichever comes first.",
    )
    val woodlandWraithCombat = FeatDef(
        id = "combat_woodland_wraith_combat",
        name = "Woodland Wraith",
        types = setOf(FeatType.COMBAT),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Dex 15, Dodge , base attack bonus +6. If you take two actions to move or a withdrawal action in a turn while starting or ending your movement in either naturally occurring difficult terrain (bushes, brambles, etc.) or a space with a natural object providing at least partial cover (a tree, rock, etc.), you gain concealment until you attack, until you move out of that space, or until the end of your next turn, whichever occurs first.",
    )
    val woundedPawGambitCombatTeamwork = FeatDef(
        id = "combat_wounded_paw_gambit_combat_teamwork",
        name = "Wounded Paw Gambit",
        types = setOf(FeatType.COMBAT, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_broken_wing_gambit_combat_teamwork"),
            Prerequisite.HasSkillRanks("bluff", 5),
        ),
        benefit = "Prerequisite: Broken Wing Gambit , Bluff 5 ranks. Whenever you use Broken Wing Gambit and an opponent attacks you as a result, each ally who has this feat and is within 30 feet of that opponent can attempt a ranged attack against it as an immediate action . The ally’s ranged weapon must be in hand, loaded, and ready to be fired or thrown in order to make this attack possible.",
    )

    val all: List<FeatDef> = listOf(
        acrobaticSpellcasterCombat, adderStrikeCombat, advancedArmorTrainingCombat, advancedDefensiveCombatTrainingCombatFaction, advancedWeaponTrainingCombat, agileMaidenCombat,
        agileManeuversCombat, alchemicalStrikeCombat, allConsumingSwingCombat, amateurGunslingerCombat, ambushAwarenessCombat, ambushSenseCombat,
        ambushSquadCombatTeamwork, ammoDropCombat, anatomicalSavantCombat, ancestralEnmityCombat, ancestralWeaponMasteryCombat, animalFerocityCombat,
        ankleBiterCombatGoblin, anticipateDodgeCombat, aquaticCombatantCombat, arcSlingerCombat, archonDiversionCombat, archonJusticeCombat,
        archonStyleCombatStyle, arcingWeaponCombat, armorAdeptCombat, armorFocusCombat, armorTrickCombat, armoredAthleteCombat,
        artfulDodgeCombat, artilleryTeamCombatTeamwork, artistryCombat, asceticFormCombat, asceticStrikeCombat, asceticStyleCombatStyle,
        aweInspiringSmashCombatPerformance, awesomeBlow, awesomeChargeCombat, awesomeThrowCombat, banishingCriticalCombatCritical, bannerOfDoomCombat,
        barrageOfStylesCombatTeamwork, barroomBrawlerCombat, bashingFinishCombat, battleCryCombat, bearSBalanceCombat, beastHunterCombat,
        befuddlingStrikeCombat, betrayalSenseCombat, betrayingBlowCombat, bindingThrowCombat, bladeBinderCombat, bladesAboveAndBelowCombatTeamwork,
        blazingAuraCombatIfrit, belierSBiteCombat, blindedBladeStyleCombatStyle, blindedCompetenceCombat, blindedMasterCombat, blindingFlashCombat,
        blindingSneakAttackCombat, blisteringFeintCombatIfrit, bloodBeakCombatTengu, bloodFeastCombatMonster, bloodSpurtCombat, bloodedArcaneStrikeCombat,
        bloodyAssaultCombat, bloodyVengeanceCombat, bludgeonerCombat, blunderingDefenseCombatHalfling, bodyShieldCombat, bodyguardCombat,
        bonebreakerCombat, boundingHammerCombat, branchPounceCombat, breakGuardCombat, brokenWingGambitCombatTeamwork, brutalCoupDeGraceCombat,
        brutalGrapplerCombatTeamwork, bruteAssaultCombat, bruteStompCombat, bruteStyleCombatStyle, buletteChargeStyleCombatStyle, buletteLeapCombat,
        buletteRampageCombat, bullRushStrikeCombat, bullseyeShotCombat, bullyingBlowCombatOrc, burnItDownCombatTeamwork, butAScratchCombat,
        callOutCombat, cannyTumbleCombat, casterSChampionCombat, catAndMouseCombat, cautiousFighterCombatHalfling, censoringCriticalCombatCritical,
        chainMasteryCombat, dornDergarMasterCombat, chairbreakerCombat, channelingForceCombat, chargeThroughCombat, chargeOfTheRighteousCombat,
        chargingHurlerCombat, choirOfBladesCombatTeamwork, chokeholdCombat, circlingMongooseCombat, circuitousShotCombat, clamberingEscapeCombat,
        clawPounceCombatCatfolk, cleaveThroughCombatDwarf, cleavingFinishCombat, clingingClimberCombat, cloakAndDaggerStyleCombatStyle, cloakAndDaggerSubterfugeCombat,
        cloakAndDaggerTacticsCombat, closeQuartersThrowerCombat, clovenHelmetCombatDwarf, clusteredShotsCombat, cockatriceStrikeCombat, combatPatrolCombat,
        combatStyleMasterCombat, compoundedPainCombat, concentratedFireCombatTeamwork, concentratedSplashCombat, consumeEssenceCombatMonster, coordinatedDefenseCombatTeamwork,
        coordinatedDistractionCombatTeamwork, coordinatedManeuversCombatTeamwork, coordinatedShotCombatTeamwork, cornugonShieldCombat, cornugonSmashCombat, cornugonStunCombat,
        cornugonTripCombat, counterReflexesCombat, counterpunchCombat, coveringDefenseCombat, coveringFireCombatTeamwork, craneRiposteCombat,
        craneStyleCombatStyle, craneWingCombat, cripplingCriticalCombat, criticalFeats, criticalVersatilityCombatHuman, crossbowMasteryCombat,
        crowdControlCombatTeamwork, crowdOfBulliesCombatTeamwork, crusaderSFistCombat, crushingBlowCombat, cudgelerStyleCombatStyle, cudgelerSweepCombatStyle,
        cudgelerTakedownCombatStyle, cunningIntuitionCombat, danceOfChainsCombat, dartingViperCombat, dastardlyFinishCombat, dazingAssaultCombat,
        dazingFistCombat, deadhandInitiateCombat, deadhandMasterCombat, deadhandStyleCombatStyle, deadlyFinishCombat, deadlyGrapplerCombat,
        deadlyStrokeCombat, deathRollCombat, deathFromAboveCombat, deathOrGloryCombat, deathlessInitiateCombat, deathlessMasterCombat,
        deathlessZealotCombat, defensiveWeaponTrainingCombat, demonHunter, demonicNemesisCombat, demoralizingLashCombatHobgoblin, dentedHelmetCombatDwarf,
        dervishDanceCombat, desperateBattler, desperateSwingCombatHalfling, destroyerSBlessingCombatOrcHalfOrc, destructivePersuasionCombat, devastatingStrikeCombat,
        dimensionalAwarenessCombat, dimensionalDisruptionCombat, directedDisarmCombat, dirtyTrickMasterCombat, disarmingStrikeCombat, disconcertingStareCombatStare,
        disengagingFeintCombat, disengagingFlourishCombat, disengagingShotCombat, dishearteningDisplayCombat, disorientingBlowCombat, disruptingFistCombat,
        disruptingShotCombat, distanceThrowerCombat, distractingChargeCombatTeamwork, divaAdvanceCombat, divaStrikeCombat, divaStyleCombatStyle,
        divertHarmCombat, divineAssaultCombat, divineFightingTechniqueCombat, domainStrikeCombat, dragDownCombat, dragonStyleCombat,
        drainingStrikeCombat, dreadfulCarnageCombat, drunkenBrawlerCombat, duelingCapeDeedCombatPanache, duelingMastery, efreetiStanceCombat,
        efreetiStyleCombatStyle, efreetiTouchCombat, eldritchClaws, elementalFistCombat, elementalStrikeCombat, elephantStompCombat,
        elusiveRedirectionCombat, elvenAccuracyCombat, elvenBattleTrainingCombatElf, emptyQuiverFlexibilityCombat, emptyQuiverFlurryCombat, emptyQuiverStyleCombatStyle,
        enforcerCombat, engulfHorrorCombatMonster, engulfRevulsionCombatMonster, enhancedKiThrowCombat, enrageOpponentCombatPanache, equipmentTrickCombat,
        exceptionalPullCombat, explosiveWeaponCombat, exsanguinateCombatMonster, extremePrejudiceCombat, faerieSStrikeCombat, falseOpeningCombat,
        feintingFlurryCombat, fellingEscapeCombat, fellingSmashCombat, fencingGraceCombat, feralCombatTrainingCombat, ferociousTenacityCombat,
        ferociousTenacityCombatOrcHalfOrc, filthyWeaponsCombat, finalEmbraceCombat, finalEmbraceHorrorCombat, finalEmbraceMasterCombat, fireHandCombatGoblin,
        firebrandCombat, flagbearerLocal, flameWarriorCombat, flankingFoilCombat, flingingChargeCombat, focusedDisciplineCombat,
        focusedShotCombat, followingStepCombat, fortifiedArmorTrainingCombat, foxInsightCombat, foxStyleCombatStyle, foxTrickeryCombat,
        friendlyFireManeuversCombatTeamwork, friendlyRivalryCombatTeamwork, frighteningAmbushCombat, frostWarriorCombat, furiousFocusCombat, furyOfTheTaintedCombat,
        furySFallCombat, furySSnareCombat, gangUpCombat, gateBreakerCombat, ghostslayerCombat, giantKillerCombatDwarf,
        giantslayingTeamCombatTeamwork, giantSCrushCombat, giantSSmashCombat, giantSWallopCombat, gloomStrikeCombatFetchling, gnomeWeaponFocusCombatGnome,
        goblinCleaverCombatDwarf, goblinGunslingerCombatGoblin, goreFiendCombat, goryFinishCombat, gotYourBackCombatTeamwork, grabbingDragCombat,
        grabbingMasterCombat, grabbingStyleCombatStyle, gracefulStealCombat, graspingStrikeCombat, greatHatredCombatGnome, greaterBeastHunterCombat,
        greaterBlindFightCombat, greaterDirtyTrickCombat, greaterDragCombat, greaterRendingFuryCombat, greaterRepositionCombat, greaterShieldSpecializationCombat,
        greaterSnapShotCombat, greaterSpringAttackCombat, greaterStealCombat, greaterWeaponOfTheChosenCombat, greaterWhipMasteryCombat, greaterWildingStrikeCombat,
        grudgeFighterCombatOrc, gruesomeSlaughterCombat, halflingSlingerCombat, hamatulaGraspCombat, hamatulaStrikeCombat, hamatulatsuCombat,
        hammerTheGapCombat, hardHeadedCombatDwarf, harryingPartnersCombatTeamwork, hauntedGnomeCombat, hauntedGnomeAssaultCombat, hauntedGnomeShroudCombat,
        hellcatPounceCombat, heroicLeaderCombat, hexStrikeCombat, holdTheBladeCombat, horrificGorgingCombatMonster, horseMasterCombat,
        impactCriticalShotCombatCritical, impalingCriticalCombatCritical, improvedArmorFocusCombat, improvedAwesomeBlowCombat, improvedBeastHunterCombat, improvedBlindFightCombat,
        improvedBraveryCombat, improvedChargingHurlerCombat, improvedCleavingFinishCombat, improvedDevastatingStrikeCombat, improvedDirtyTrickCombat, improvedDragCombat,
        improvedFeintingFlurryCombat, improvedFuryOfTheTaintedCombat, improvedImpalingCriticalCombatCritical, improvedKiThrowCombat, improvedLowBlowCombatHalfling, improvedParryCombat,
        improvedRendingFuryCombat, improvedRepositionCombat, improvedSecondChanceCombat, improvedShieldFocusCombat, improvedSidestepCombat, improvedSnapShotCombat,
        improvedSpringAttackCombat, improvedStealCombat, improvedSurpriseFollowThroughCombatOrcHalfOrc, improvedSwapPlacesCombatTeamwork, improvedTwoWeaponFeintCombat, improvedWeaponOfTheChosenCombat,
        improvedWhipMasteryCombat, improvedWildingStrikeCombat, inHarmSWayCombat, inciteParanoiaCombat, indomitableMountCombatLocal, innerFlameCombatIfrit,
        inspiringBraveryCombat, interceptChargeCombatTeamwork, intimidateAnimalsCombat, jabbingDancerCombat, jabbingMasterCombat, jabbingStyleCombatStyle,
        jaguarPounceCombat, jawbreakerCombat, juggleLoadCombat, jukeCombat, justOutOfReachCombat, kiDiversityCombatFaction,
        kiThrowCombat, kickUpCombat, killingFlourishCombat, koboldAmbusherCombatKobold, koboldSniperCombatKobold, krakenStyleCombatStyle,
        krakenThrottleCombatStyle, krakenWrackCombatStyle, kytonCutCombat, kytonShieldCombat, kytonStyleCombatStyle, landingRollCombat,
        largeTargetCombat, latchingHorrorCombatMonster, leadFromTheBackCombatGoblin, leapfrogCombatPerformance, leapingEvasionCombat, letThemComeCombatFaction,
        lightningDrawCombatPanache, lobShotCombat, lookoutCombatTeamwork, lowProfileCombat, luckyStrikeCombatHalfling, madMagicCombat,
        maddeningObliterationCombat, maddeningStrikeCombat, maddeningStyleCombatStyle, manifoldStareCombatStare, mantisStyleCombatStyle, martialDominanceCombat,
        martialFocusCombat, martialMasteryCombatHuman, martialVersatilityCombatHuman, massedChargeCombatLocal, masterCombatPerformerCombat, masterSiegeEngineerCombat,
        measureFoeCombat, measuredResponseCombat, mercilessBeatingCombat, mercilessButcheryCombat, mirrorMoveCombat, misdirectionAttackCombat,
        misdirectionTacticsCombat, missileShieldCombat, mobileBulwarkStyleCombatStyle, mobileFortressCombat, mobileStrongholdCombat, monasticLegacyCombat,
        monkeyLungeCombat, moonlightStalkerCombat, moonlightStalkerFeintCombat, moonlightStalkerMasterCombat, mountedOnslaughtCombatLocal, mountedShieldCombat,
        mountedSkirmisherCombat, mudInYourEyeCombat, multiweaponFightingCombat, myBladeIsYoursCombatTeamwork, naturalJousterCombat, neckbreakerCombat,
        netAdeptCombat, netManeuveringCombat, netTrickeryCombat, netAndTridentCombat, nightmareFistCombat, nightmareStrikerCombat,
        nightmareWeaverCombat, nimbleStrikerCombatCatfolk, notoriousVigilanteCombat, openUpCombatTeamwork, openingVolleyCombat, orcFuryStyleCombatStyle,
        orcHewerCombatDwarf, orcWeaponExpertiseCombatOrc, ostentatiousRagerCombat, osyluthGuileCombat, outflankCombatTeamwork, outslugSprintCombat,
        outslugStyleCombatStyle, outslugWeaveCombat, overwatchStyleCombatStyle, overwatchTacticianCombat, overwatchVortexCombat, owlDiveCombat,
        owlStyleCombatStyle, owlSwoopCombat, packIntimidationCombatTeamwork, pairedOpportunistsCombatTeamwork, paralyzingStrikeCombat, partingShotCombat,
        passingTrickCombat, perfectStrikeCombat, performanceWeaponMasteryCombat, performingCombatantCombat, phalanxFormationCombat, piercingGrappleCombat,
        pinDownCombat, pinningKnockoutCombat, pinningRendCombat, pinpointPoisonerCombat, piranhaStrikeCombat, pointBlankMasterCombat,
        preciseStrikeCombatTeamwork, pressToTheWallCombat, primalStrikeCombat, proneShooterCombat, proneSlingerCombat, pummelingBullyCombat,
        pummelingChargeCombat, pummelingStyleCombatStyle, punchThroughCombatTeamwork, punishingKickCombat, pursuitOfGloryCombatTeamwork, pushingAssaultCombat,
        quarterstaffMasterCombat, quickBullRushCombat, quickDirtyTrickCombat, quickDragCombat, quickRepositionCombat, quickStealCombat,
        quickStowCombat, quickStudyCombat, quietDeathCombat, quiveringPalmAdeptCombat, quiveringPalmVersatilityCombat, rangedFeintCombat,
        rangedTripCombatTargeting, rapidGrapplerCombat, ratCatcherCombat, rayShieldCombat, readyForAnythingCombat, reboundingLeapCombat,
        rebuffingReductionCombat, recklessAimCombat, redirectAttackCombat, relentlessShotCombat, relicBreakerCombat, rendingClawsCombat,
        rendingFuryCombat, repositioningStrikeCombat, returningThrowCombatTeamwork, revelationStrikeCombat, reverseFeintCombatOrc, rhinoChargeCombat,
        riptideAttackCombat, riskyStrikerCombatHalfling, riverRaiderCombat, rivingStrikeCombat, rollWithItCombatGoblin, rubbleSkirmisherCombat,
        runicChargeCombat, ruthlessOpportunistCombatTeamwork, sabotagingSunderCombat, saddleShriekerCombatGoblin, sapAdeptCombat, sapMasterCombat,
        savingShieldCombat, schoolStrikeCombat, scorchingWeaponsCombatIfrit, seaHunterCombatMerfolk, secondChanceCombat, secondWindCombatPerformance,
        seethingHatredCombat, seizeAdvantageCombat, serpentLashCombat, shadowStrikeCombat, shadowsOfFearCombat, sharpclawCombatRatfolk,
        shatterspellCombatDwarf, shieldGauntletStyleCombatStyle, shieldSpecializationCombat, shieldWallCombatTeamwork, shieldOfSwingsCombat, shieldedGauntletAttackCombat,
        shieldedGauntletMasterCombat, shikigamiManipulationCombat, shikigamiMimicryCombat, shikigamiStyleCombatStyle, shrapnelStrikeCombat, shrewdTacticianCombat,
        shrugOnCombat, sidestepCombat, siegeCommanderCombat, siegeEngineerCombat, siegeGunnerCombat, signatureStrikeTauntCombat,
        signatureStrikeTriumphCombat, silentKillCombat, slashingGraceCombat, slayerSFeintCombat, sleeperHoldCombat, slidingAxeThrowCombat,
        slidingDashCombat, slingFlailCombat, smashingCrushCombat, smashingDentCombat, smashingStyleCombatStyle, smitingReversalCombat,
        snapShotCombat, socialBraveryCombat, soloManeuversCombat, sorcerousStrikeCombat, soulbladeCombat, soulwreckingStrikeCombat,
        spearDancingReachCombat, spearDancingSpiralCombat, spearDancingStyleCombatStyle, spikedDestroyerCombat, spinningThrowCombat, spitVenomCombatNagaji,
        springHeeledReapingCombat, springHeeledSprintCombat, springHeeledStyleCombatStyle, stabbingShotCombat, stageCombatantCombat, staggeringFistCombat,
        stanceOfTheXornCombat, starryGraceCombat, startlingGetawayCombat, startossCometCombat, startossShowerCombat, startossStyleCombatStyle,
        steadfastSlayerCombat, steadyEngagementCombat, stepUpAndStrikeCombat, stickTogetherCombatTeamwork, stockStrikerSweepCombat, stockStrikerTakedownCombat,
        stranglerCombat, streetCarnageCombat, streetStyleCombatStyle, streetSweepCombat, structuralStrikeCombatPanache, stunningAssaultCombat,
        stunningFistAdeptCombat, stunningIrruptionCombat, stunningPinCombat, sunderBlessingCombat, sunderingStrikeCombat, suppressiveFireCombatTeamwork,
        surpriseFollowThroughCombatOrcHalfOrc, surpriseStrikeCombatHalfling, swapPlacesCombatTeamwork, sweepingDodgeCombat, swiftIronStyleCombatStyle, swiftRefugeCombat,
        swiftSprintCombat, swordAndPistolCombat, swordplayDeflectionCombat, swordplayStyleCombatStyle, swordplayUpsetCombat, sympatheticRageCombatOrcHalfOrc,
        tacticalRepositionCombat, tailTerrorCombatKobold, tangleFeetCombatGoblin, tantrumCombat, taskmasterCombatHobgoblin, teamUpCombat,
        technologyAdeptCombat, telekineticMasteryCombatItemMastery, teleportTacticianCombat, terrorizingDisplayCombatHobgoblin, thrillOfTheHuntCombat, throatSlicerCombat,
        throwBackArrowsCombat, thunderAndFangCombat, touchOfSerenityCombat, traditionalWeaponsCombat, treeHangerCombatVanara, trickRidingCombat,
        trickShooterCombat, trippingStaffCombat, trippingStrikeCombat, trippingTwirlCombat, twinThundersCombat, twinThundersFlurryCombat,
        twinThundersMasterCombat, twinnedFeintCombat, twoHandedThrowerCombat, twoWeaponFeintCombat, twoWeaponGraceCombat, uncannyDefenseCombatHalfling,
        underAndOverCombat, underfootCombat, undersizedMountCombat, unyieldingFerocityCombat, upsettingShieldStyleCombatStyle, upsettingStrikeCombat,
        upsettingVengeanceCombat, vanguardHustleCombat, vanguardStyleCombatStyle, vanguardWardCombat, vastHatredCombatGnome, viciousStompCombat,
        vigilantChargerCombat, violentDisplayCombat, vulpinePounceCombat, warningShotCombat, waveStrikeCombat, weaponVersatilityCombat,
        weaponOfTheChosenCombat, weatheredWarriorCombat, wheelingChargeCombatLocal, whipMasteryCombat, whipSlingerCombat, wildingStrikeCombat,
        winterSStrikeCombat, witchbreakerCombat, wittyFeintCombat, woodlandWraithCombat, woundedPawGambitCombatTeamwork,
    )
}

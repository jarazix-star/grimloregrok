package com.grimlore.app.content

import com.grimlore.app.model.MythicPowerDef
import com.grimlore.app.model.Prerequisite

/** Mythic Adventures Chapter 1, Champion path abilities (p. 20-25). Champion's Strike (the
 * one-time 1st-tier choice among Distant Barrage/Fleet Charge/Sudden Attack) and Legendary
 * Champion (fixed 10th-tier capstone) live in MythicPathFeatures.kt instead of here. */
object MythicChampionPowers {
    private fun power(id: String, name: String, description: String, minTier: Int = 1) = MythicPowerDef(
        id = "mythic_champion_$id",
        name = name,
        description = description,
        prerequisites = listOf(Prerequisite.HasMythicTier(minTier)),
        restrictedToPaths = setOf("champion"),
    )

    val all = listOf(
        power(
            "aerial_assault", "Aerial Assault",
            "When making a charge attack, you can expend one use of mythic power to include a single Acrobatics check made to jump, adding 10 feet per tier to the height or distance you jump. You take no falling damage from the height gained as part of this leap. If your attack hits, you may deal an amount of additional damage equal to the falling damage appropriate for the height you reached. Alternatively, you may replace your melee attack from this charge with a grapple check; if you succeed, you bring the creature to the ground with you at the end of your jump, and it takes appropriate falling damage.",
        ),
        power("always_a_chance", "Always a Chance", "You don't automatically miss when you roll a 1 on an attack roll."),
        power(
            "always_armed", "Always Armed",
            "You don't take any penalties from using an improvised weapon. In addition, whenever you confirm a critical hit with an improvised weapon, you can treat its critical multiplier as x3 instead of x2, but the weapon is destroyed.",
        ),
        power(
            "armor_master", "Armor Master",
            "You don't take an armor check penalty or incur an arcane spell failure chance when wearing light armor or using a shield (including a tower shield). In addition, the maximum Dexterity bonus of light armor doesn't apply to you. You can select this ability up to three times. The second time, it also applies to medium armor. The third time, it also applies to heavy armor.",
        ),
        power(
            "backlash", "Backlash",
            "Whenever an adjacent enemy confirms a critical hit against you, that enemy also provokes an attack of opportunity from you. If you have used all of your attacks of opportunity for the round, you may expend one use of mythic power to make this attack of opportunity anyway.",
        ),
        power(
            "blowback", "Blowback",
            "As a standard action, you can expend one use of mythic power to make one melee or ranged attack at your full base attack bonus. If the attack hits, your foe is also knocked directly away from you a distance equal to 10 feet per tier. If the foe strikes a solid object before reaching this distance, it takes 1d6 points of bludgeoning damage for every 10 feet it couldn't travel. If it strikes another creature, both it and the creature it strikes take half this damage.",
        ),
        power(
            "burst_through", "Burst Through",
            "When you charge, you can move through squares containing allies freely, but you must succeed at an overrun combat maneuver check for each opponent that obstructs your path to the target of your charge. If the result exceeds the opponent's CMD, you may move through the opponent's square and continue toward the target without provoking an attack of opportunity. If you fail, your movement ends in the square before that opponent, but you may resolve the charge attack against the foe that stopped you.",
        ),
        power(
            "clean_blade", "Clean Blade",
            "Whenever you score a critical hit, as a free action you can make a ranged touch attack to fling the blood and gore at another opponent within 30 feet. If the touch attack hits, the foe is sickened for a number of rounds equal to your tier. If the touch attack is a critical hit, the foe is also blinded for the same duration. A blinded foe can spend a full-round action to remove the gore and end the blindness.",
        ),
        power(
            "climbing_master", "Climbing Master",
            "You gain a climb speed equal to your base land speed and a +8 racial bonus on Climb checks. If you already have a climb speed, your base climb speed increases by 30 feet. You retain your Dexterity bonus to AC while climbing, and can climb perfectly flat or smooth surfaces, treating them as if they had a Climb DC of 40.",
        ),
        power(
            "crusader", "Crusader",
            "You gain followers as if you had the Leadership feat, adding your tier to your leadership score when determining the number of followers you gain. Whenever you are within 100 feet of such followers, each follower can use the surge ability once per day without needing to expend mythic power, using the same die type as your surge ability. If you have or gain the Leadership feat, you gain followers from both this ability and the Leadership feat.",
        ),
        power(
            "devastating_smash", "Devastating Smash",
            "Whenever you attack a construct or object, treat its hardness (or damage reduction for constructs) as 10 less than normal. Add your tier to damage rolls against constructs and objects. If you expend one use of mythic power as part of an attack against a construct or object, you treat its hardness (or damage reduction) as 0 and add double your tier to damage instead.",
        ),
        power(
            "endless_hatred", "Endless Hatred",
            "You can expend one use of mythic power as a free action to increase all of your favored enemy bonuses by 2 for 1 minute. When you use this ability, for the rest of your turn any attacks you make against a favored enemy bypass all damage reduction. You must have the favored enemy class feature to select this ability.",
        ),
        power(
            "ever_ready", "Ever Ready",
            "Whenever you make an attack of opportunity, you gain a bonus on the attack roll and damage roll equal to your mythic tier. You can make attacks of opportunity while flat-footed, even if you don't have the Combat Reflexes feat. At 3rd, 6th, and 9th tier, the number of attacks of opportunity you can make each round increases by one.",
        ),
        power(
            "flash_of_rage", "Flash of Rage",
            "Whenever you or an ally within 30 feet is struck by a critical hit, you can enter a rage as a free action on your next turn. This rage functions as the barbarian class feature and lasts a number of rounds equal to your tier; you aren't fatigued after it. If you have the rage class feature, these rounds don't count toward your daily uses, you can use abilities that require patience and concentration while raging this way, and these rounds don't count toward fatigue duration. Rounds of rage granted by this ability don't stack, but the duration resets if another critical hit occurs.",
        ),
        power(
            "impossible_speed", "Impossible Speed",
            "Your base land speed increases by 30 feet. In addition, if you expend one use of mythic power, for 1 hour your base land speed increases by 10 feet per mythic tier.",
        ),
        power(
            "imprinting_hand", "Imprinting Hand",
            "By touching a foe with an unarmed strike, natural weapon, or melee touch attack, you can gain knowledge about it, including its weaknesses. As long as the target remains within 1 mile of you, you always know the direction and approximate distance to it, and immediately know any weaknesses or vulnerabilities (including a mythic flaw) it has. You can maintain this connection with only one creature at a time.",
        ),
        power(
            "lesson_learned", "Lesson Learned",
            "Whenever you fail a saving throw against a supernatural or spell-like ability, you gain a +5 bonus on all further saving throws against that ability (including subsequent saves against an ongoing effect, or the same effect from a different source or creature) for a number of minutes equal to your tier. If you fail another saving throw against the same ability, the duration resets but the bonus doesn't stack with itself.",
        ),
        power(
            "limitless_range", "Limitless Range",
            "Multiply the range increment on all of your ranged and thrown weapons by 5 feet, and these weapons no longer have a maximum range increment for you. You can throw any melee weapon as if it had a range increment of 20 feet - this increment isn't multiplied by 5, but the weapon doesn't have a maximum range increment.",
        ),
        power(
            "meat_shield", "Meat Shield",
            "If you're grappling a creature and are attacked with a melee or ranged attack, as an immediate action you can attempt a grapple combat maneuver check against your grappled opponent. If you succeed, the incoming attack targets your grappled opponent instead of you. If you fail, the grappled opponent breaks free and the incoming attack targets you as normal.",
        ),
        power(
            "mounted_maniac", "Mounted Maniac",
            "Whenever you charge a creature while mounted, you can attempt an Intimidate check to demoralize all enemies within 30 feet of your target, adding your tier to the result. If you expend one use of mythic power, any creature demoralized by this ability is frightened instead of shaken.",
        ),
        power(
            "mythic_ki", "Mythic Ki",
            "As a free action, you can expend one use of mythic power to regain 2 points in your ki pool (up to your maximum). For the rest of your turn, your successful attacks with unarmed strikes or monk weapons bypass all damage reduction. You must have the ki pool class feature to select this ability.",
        ),
        power(
            "mythic_rage", "Mythic Rage",
            "As a free action, you can expend one use of mythic power to regain 1/4 your maximum number of rage rounds (minimum 4 rounds). For the rest of your turn, your successful attacks while raging bypass all damage reduction. You must have the rage class feature to select this ability.",
        ),
        power(
            "mythic_smite", "Mythic Smite",
            "As a free action, you can expend one use of mythic power to regain one use of your smite evil ability. For the rest of your turn, your successful attacks against evil creatures bypass all damage reduction. You must have the smite evil class feature to select this ability.",
        ),
        power(
            "mythic_weapon_training", "Mythic Weapon Training",
            "Select one group of weapons from the list of fighter weapon groups. You gain proficiency with all weapons in this group, and can apply feats such as Weapon Focus that require choosing a kind of weapon to all weapons from that group. When wielding a weapon from that group, add your tier to your CMD against disarm and sunder attempts made against that weapon. You can select this ability more than once, each time applying to a different weapon group.",
        ),
        power(
            "punishing_blow", "Punishing Blow",
            "Any opponent you hit with a melee or ranged attack loses the benefits of regeneration and fast healing for 1 round. If you score a critical hit against the target, it also loses the benefit of its damage reduction for 1 round. A creature whose regeneration can't be suppressed or ignored is immune to this effect.",
        ),
        power(
            "sunder_storm", "Sunder Storm",
            "As a full-round action, you can expend one use of mythic power to attempt a sunder combat maneuver against each opponent within reach, selecting one item on each opponent to sunder; the damage ignores item hardness. If you destroy an item this way, you deal 1d6 plus your tier points of piercing damage to its wearer, bypassing all damage reduction.",
        ),
        power(
            "swimming_master", "Swimming Master",
            "You gain a swim speed equal to your base land speed and a +8 racial bonus on Swim checks. If you already have a swim speed, it increases by 30 feet. You can hold your breath for a number of minutes equal to 10 x your Constitution score. If you expend one use of mythic power, for 1 hour your base swim speed increases by 10 feet per mythic tier.",
        ),
        power(
            "tear_apart", "Tear Apart",
            "As a standard action, attempt a sunder combat maneuver check against a foe; if successful, reduce the target's armor bonus, natural armor bonus, or shield bonus (your choice) by half your tier (minimum 1, applying to the enhancement bonus first if present). You can't reduce the bonus below 0. Armor and shields damaged this way can be repaired as if broken; natural armor regains the lost bonus at 1 point/day (lesser restoration restores 1d4, restoration restores all of it).",
        ),
        power(
            "titans_bane", "Titan's Bane",
            "You can move through the space of any creature two or more size categories larger than you without provoking attacks of opportunity, and can share such a creature's space. While doing so, you gain cover against its melee and ranged attacks, and it is considered flat-footed for the purposes of any melee or ranged attacks you make against it.",
        ),
        power(
            "uncanny_grapple", "Uncanny Grapple",
            "Upon making a successful grapple combat maneuver check against a creature you are grappling, you can throw the target up to 10 feet per tier (dealing 1d6 damage per 10 feet if it strikes an object, landing prone), crush it for 1d6 nonlethal damage per tier, or swing it as a two-handed weapon against another adjacent creature (both take 1d8 bludgeoning damage plus 1-1/2x your Strength modifier on a hit).",
        ),
        power(
            "wall_smasher", "Wall Smasher",
            "Whenever you succeed at a bull rush or reposition combat maneuver (or a ki throw), you can smash your opponent against a wall or suitable obstacle within range, dealing unarmed strike damage to both your opponent and the wall. If you expend one use of mythic power, this damage ignores the wall's hardness; if it destroys the wall, the opponent is moved beyond it and falls prone.",
        ),
        power(
            "destroyer", "Destroyer",
            "Whenever you attack an object, including a held or worn item, you ignore any Hardness it might possess. This includes spell effects such as wall of force, but not objects that are also creatures, such as animated objects.",
            minTier = 3,
        ),
        power(
            "elemental_fury", "Elemental Fury",
            "As a move action, you can expend one use of mythic power and pick one energy type (acid, cold, electricity, or fire). For a number of rounds equal to your tier, you are immune to that energy type and all of your melee and ranged attacks deal an extra 1d6 points of damage of that type (3d6 on a critical hit).",
            minTier = 3,
        ),
        power(
            "fleet_warrior", "Fleet Warrior",
            "When making a full attack, you can move up to your speed either before or after your attacks. This movement provokes attacks of opportunity as normal.",
            minTier = 3,
        ),
        power(
            "incredible_parry", "Incredible Parry",
            "You gain the duelist's parry ability, and may expend one use of mythic power to add your tier to the parry roll. If you already have the duelist's parry ability, you can use incredible parry and duelist's parry in the same round, electing to not make two attacks and instead parrying up to two attacks.",
            minTier = 3,
        ),
        power(
            "maneuver_expert", "Maneuver Expert",
            "You do not provoke any attacks of opportunity when you attempt a combat maneuver check. As a free action, you can expend one use of mythic power whenever you attempt a combat maneuver check to gain the benefits of the Improved and Greater feats tied to that maneuver. You must decide to use this ability before making the roll.",
            minTier = 3,
        ),
        power(
            "maximized_critical", "Maximized Critical",
            "Whenever you score a critical hit, the weapon's damage result is always the maximum possible amount you could roll. This doesn't affect other dice added to the damage, such as from sneak attack or the flaming weapon special ability.",
            minTier = 3,
        ),
        power(
            "penetrating_damage", "Penetrating Damage",
            "Whenever you deal damage to a creature with damage reduction, you can overcome one type of damage reduction (chaotic, cold iron, evil, good, lawful, magic, or silver), changeable with each attack. This only aids in overcoming one type; if the creature's DR requires a combination of types, you must overcome the others by other means.",
            minTier = 3,
        ),
        power(
            "precision", "Precision",
            "Whenever you make a full attack, your attack bonus on the additional attacks you gain from a high base attack bonus is 5 higher (never exceeding your base attack bonus). This doesn't reduce penalties from two-weapon fighting or other situational penalties. You can select this ability more than once, each time increasing the bonus by another 5.",
            minTier = 3,
        ),
        power(
            "titans_rage", "Titan's Rage",
            "As a standard action (or free action if you have the rage class feature), you can expend one use of mythic power to increase your size to one size category larger for a number of rounds equal to your tier. This grants a +4 size bonus to Strength and Constitution, a -2 penalty to Dexterity, a +2 natural armor bonus, increases your reach by 5 feet, and increases weapon damage based on the new size. Doesn't stack with other size-altering effects.",
            minTier = 3,
        ),
        power(
            "to_the_death", "To the Death",
            "When below 0 hit points, you don't fall unconscious, but are instead staggered. You lose 1 hit point at the end of each turn when you take a standard action while staggered in this way.",
            minTier = 3,
        ),
        power(
            "unstoppable_shot", "Unstoppable Shot",
            "As a standard action, make a single ranged attack roll and resolve the attack against all targets in a straight line up to the maximum range of your weapon, stopping at any barrier the attack couldn't penetrate. Roll damage once and apply it to each creature hit. Before the attack roll, you can expend one use of mythic power to bend the path of the attack up to two times, up to 90 degrees each, allowing you to shoot around corners or cover.",
            minTier = 3,
        ),
        power(
            "critical_master", "Critical Master",
            "Whenever you roll a critical threat against a non-mythic creature, you automatically confirm the critical hit and deal the maximum amount of damage to that creature. This ability can be selected twice; the second time, it also applies to mythic creatures.",
            minTier = 6,
        ),
        power(
            "fistful_of_daggers", "Fistful of Daggers",
            "When you could make a full attack with thrown weapons, you can instead make a single attack roll at your highest attack bonus and apply the result to any number of creatures in a 30-foot cone, rolling damage once. This attack can't deal precision damage, and you must throw one weapon at each target.",
            minTier = 6,
        ),
        power(
            "perfect_strike", "Perfect Strike",
            "You can expend one use of mythic power as a standard action to deliver a perfect strike at your full base attack bonus. If it hits, it deals double the normal damage, bypassing all damage reduction and hardness. If it's a critical hit, increase the critical multiplier by 1. Can be used together with champion's strike by expending mythic power for each separately.",
            minTier = 6,
        ),
        power(
            "shatter_spells", "Shatter Spells",
            "You can destroy a magical effect by attacking it with an unarmed strike or natural weapon: succeed at a melee touch attack and expend one use of mythic power. If it hits, the creature or effect is subject to targeted greater dispel magic using double your tier as caster level. If you dispel an effect, you suffer no harmful effects from touching it.",
            minTier = 6,
        ),
        power(
            "sweeping_strike", "Sweeping Strike",
            "Whenever you could make a full attack, you may instead make a single attack at your highest attack bonus and apply the results to all opponents within your reach, rolling damage once. This attack can't deal precision damage.",
            minTier = 6,
        ),
    )
}

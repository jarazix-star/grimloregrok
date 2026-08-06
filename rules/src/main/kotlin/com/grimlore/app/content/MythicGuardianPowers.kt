package com.grimlore.app.content

import com.grimlore.app.model.MythicPowerDef
import com.grimlore.app.model.Prerequisite

/** Mythic Adventures Chapter 1, Guardian path abilities (p. 26-31). Guardian's Call (the
 * one-time 1st-tier choice among Absorb Blow/Beast's Fury/Sudden Block) and True Defender
 * (fixed 10th-tier capstone) live in MythicPathFeatures.kt instead of here. */
object MythicGuardianPowers {
    private fun power(id: String, name: String, description: String, minTier: Int = 1) = MythicPowerDef(
        id = "mythic_guardian_$id",
        name = name,
        description = description,
        prerequisites = listOf(Prerequisite.HasMythicTier(minTier)),
        restrictedToPaths = setOf("guardian"),
    )

    val all = listOf(
        power(
            "adamantine_mind", "Adamantine Mind",
            "You gain a bonus equal to your tier on saving throws against mind-affecting effects. Whenever you succeed at a save against a mind-affecting effect, the creature attacking you with that effect must succeed at a Will save (at the same DC) or be stunned for 1 round.",
        ),
        power("additional_call", "Additional Call", "You learn an additional guardian's call ability. You can select this ability twice."),
        power(
            "armor_master", "Armor Master",
            "You don't take an armor check penalty or incur an arcane spell failure chance when wearing light armor or using a shield (including a tower shield). In addition, the maximum Dexterity bonus of light armor doesn't apply to you. You can select this ability up to three times. The second time, it also applies to medium armor. The third time, it also applies to heavy armor.",
        ),
        power(
            "armored_might", "Armored Might",
            "You treat the armor bonus from your armor as 50% higher than normal, to a maximum increase of half your tier (minimum 1).",
        ),
        power(
            "avenging_maneuver", "Avenging Maneuver",
            "Any creature that confirms a critical hit with a melee attack against you provokes an attack of opportunity from you, usable only to attempt a bull rush, disarm, sunder, or trip combat maneuver check, without provoking attacks of opportunity for attempting it.",
        ),
        power(
            "borrow_elements", "Borrow Elements",
            "Whenever you take acid, cold, electricity, fire, or sonic damage, you store an amount of that energy equal to half the damage taken. Whenever you hit with a melee attack, you may expend 5 points from a stored pool to deal an additional 1d6 points of that energy damage. As a standard action, you can expend one use of mythic power to release all stored energy of one type as a 60-foot ray dealing 1d6 damage per 5 points stored. Unused stored energy dissipates 1 minute after you last took energy damage.",
        ),
        power(
            "burst_through", "Burst Through",
            "When you charge, you can move through squares containing allies freely, but you must succeed at an overrun combat maneuver check for each opponent that obstructs your path. If the result exceeds the opponent's CMD, you may move through without provoking an attack of opportunity.",
        ),
        power(
            "draw_fire", "Draw Fire",
            "As an immediate action, when an ally within 30 feet is targeted with a ranged weapon attack, you can have that attack target you instead, treating you as at maximum range if you'd otherwise be out of range. You can use this ability without an immediate action by expending one use of mythic power.",
        ),
        power(
            "empathic_healing", "Empathic Healing",
            "You can expend one use of mythic power to transfer up to 10 points of damage per tier from a touched ally to yourself, healing the target and damaging you (bypassing damage reduction). Alternatively, expend two uses to transfer an ongoing disease or poison from a touched ally to yourself; if you're immune, this destroys the affliction.",
        ),
        power(
            "ever_ready", "Ever Ready",
            "Whenever you make an attack of opportunity, you gain a bonus on the attack and damage rolls equal to your mythic tier. You can make attacks of opportunity while flat-footed, even without Combat Reflexes. At 3rd, 6th, and 9th tier, the number of attacks of opportunity you can make each round increases by one.",
        ),
        power(
            "fast_healing", "Fast Healing",
            "As a swift action, you can expend one use of mythic power to gain fast healing 5 for 1 minute. This ability can be taken a second time at 3rd tier or higher and a third time at 6th tier or higher, each time increasing the fast healing by 5.",
        ),
        power(
            "guardians_shout", "Guardian's Shout",
            "Whenever you attempt a Reflex save to avoid an effect that affects multiple creatures, you can expend one use of mythic power to call out a warning; any allies within 100 feet who can hear you gain a bonus equal to your tier on their saving throws against that effect.",
        ),
        power(
            "immovable", "Immovable",
            "Add your tier to your CMD whenever an enemy attempts a bull rush, drag, reposition, or trip combat maneuver check against you. If the check succeeds, you can expend one use of mythic power as an immediate action to cause it to fail instead.",
        ),
        power(
            "imprinting_hand", "Imprinting Hand",
            "By touching a foe with an unarmed strike, natural weapon, or melee touch attack, you can gain knowledge about it, including its weaknesses. As long as the target remains within 1 mile of you, you always know the direction and approximate distance to it, and immediately know any weaknesses or vulnerabilities (including a mythic flaw) it has. You can maintain this connection with only one creature at a time.",
        ),
        power(
            "knowledgeable_guardian", "Knowledgeable Guardian",
            "Add double your tier as a bonus on Knowledge checks you attempt to identify monsters, including checks to learn special powers and vulnerabilities. As a free action, you can expend one use of mythic power to telepathically share this knowledge with all allies within 100 feet.",
        ),
        power(
            "lesson_learned", "Lesson Learned",
            "Whenever you fail a saving throw against a supernatural or spell-like ability, you gain a +5 bonus on all further saving throws against that ability (including subsequent saves against an ongoing effect, or the same effect from a different source or creature) for a number of minutes equal to your tier. If you fail another saving throw against the same ability, the duration resets but the bonus doesn't stack with itself.",
        ),
        power(
            "mythic_companion", "Mythic Companion",
            "Select one animal companion, cohort, eidolon, familiar, or bonded mount. That creature can use the surge ability a number of times per day equal to your tier, using the same bonus die type as you.",
        ),
        power(
            "mythic_mercy", "Mythic Mercy",
            "When you use the mercy paladin class feature, your caster level check to remove curses, diseases, and poisons automatically succeeds unless the affliction is from a mythic source. If you expend one use of mythic power when using a mercy, you add break enchantment to its effect, using your paladin level as your caster level. You must have the mercy class feature to select this ability.",
        ),
        power(
            "pack_wild_shape", "Pack Wild Shape",
            "When you use the wild shape class feature, you can expend one use of mythic power to select a number of willing allies equal to your tier who take the same animal form as you, dividing the duration evenly (rounded down) among yourself and the affected allies. You must have the wild shape class feature to select this ability.",
        ),
        power(
            "partial_transformation", "Partial Transformation",
            "When using wild shape, you can expend one use of mythic power to only partially transform into or out of animal form, making one such change per round as a free action for the duration of that use. You must have the wild shape class feature to select this ability.",
        ),
        power(
            "quick_recovery", "Quick Recovery",
            "Whenever you are dazed, dazzled, deafened, sickened, or stunned, reduce the duration of that condition by half (minimum 1 round). You can select this ability twice; the second time, it also applies to blinded, nauseated, and paralyzed.",
        ),
        power(
            "raise_animal", "Raise Animal",
            "By burying the corpse of a dead animal companion, familiar, or bonded mount (at least its bones) and expending one use of mythic power, you raise it from the dead overnight. At 1st tier, this functions like raise dead. At 3rd tier, like resurrection. At 6th tier, like true resurrection.",
        ),
        power(
            "ranged_disarm", "Ranged Disarm",
            "You can use a ranged attack to disarm an opponent, attempting a disarm combat maneuver check using your Dexterity modifier instead of Strength, adding your tier to the roll, without provoking attacks of opportunity. If your attack exceeds the target's CMD by 10 or more, it drops items from both hands.",
        ),
        power(
            "relentless_healing", "Relentless Healing",
            "If a creature has died within 1 round, as a free action you can expend one use of mythic power when casting a healing spell or using a healing class feature to apply that healing to the dead creature, potentially returning it to life. Alternatively, expend two uses on a dead creature that could magically heal itself to trigger its most powerful prepared healing magic.",
        ),
        power(
            "retributive_reach", "Retributive Reach",
            "Treat your reach as 5 feet greater than normal for determining whether you can make an attack of opportunity. If a creature provokes within this increased reach, you can expend one use of mythic power to gain a bonus equal to your tier on the attack and damage roll.",
        ),
        power(
            "sacrificial_shield", "Sacrificial Shield",
            "Once per round when you would normally be hit by a weapon attack, you can use your shield to block it, subtracting the shield's hardness and hit points from the damage before applying the rest to yourself. You can expend one use of mythic power to negate any damage dealt to the shield instead.",
        ),
        power(
            "supreme_tracker", "Supreme Tracker",
            "With something that carries a creature's scent, you can expend one use of mythic power to create a supernatural tracking bond, sensing its general direction, distance, and life status as a free action. At 6th tier, you can track the creature even on a different plane.",
        ),
        power(
            "cage_enemy", "Cage Enemy",
            "As an immediate action, you can expend one use of mythic power to hinder opponents until the end of your next turn: any creature moving out of one of your threatened squares provokes an attack of opportunity, and if it hits and deals damage, the creature's movement ends. Alternatively, expend one use as part of a charge to prevent the target from moving itself until your next turn.",
            minTier = 3,
        ),
        power(
            "dimensional_grappler", "Dimensional Grappler",
            "When an opponent you have grappled or pinned attempts to use a teleportation effect, you can attempt a Will save against it even if normally disallowed. If you succeed, you learn the effect's type and destination, and can prevent it (as a quickened dimensional anchor) or accompany the opponent.",
            minTier = 3,
        ),
        power(
            "drive_back", "Drive Back",
            "As a full-round action, you can attempt one bull rush combat maneuver check and apply it to all opponents within reach. If you have Whirlwind Attack, you can attempt a free bull rush against each foe you hit at the same time.",
            minTier = 3,
        ),
        power(
            "earth_protection", "Earth Protection",
            "As long as you're in contact with earth or unworked stone, you can expend one use of mythic power as a standard action to grant yourself and allies within 30 feet DR 10/adamantine for 1 minute.",
            minTier = 3,
        ),
        power(
            "impervious_body", "Impervious Body",
            "You gain DR 5/epic. This ability can be taken a second time at 6th tier or higher and a third time at 9th tier or higher, each time increasing the DR by 5.",
            minTier = 3,
        ),
        power(
            "impervious_companion", "Impervious Companion",
            "Select one animal companion, eidolon, familiar, or bonded mount; it gains any epic damage reduction you have from the impervious body path ability. You must have impervious body to select this ability.",
            minTier = 3,
        ),
        power(
            "incredible_parry", "Incredible Parry",
            "You gain the duelist's parry ability, and may expend one use of mythic power to add your tier to the parry roll. If you already have duelist's parry, you can use both in the same round, electing to not make two attacks and instead parrying up to two attacks.",
            minTier = 3,
        ),
        power(
            "parry_spell", "Parry Spell",
            "As an immediate action, you can expend one use of mythic power to block a single-target spell, ray, or effect (of spell level equal to or lower than your tier) targeting you or an adjacent ally, by making an attack roll as if for an attack of opportunity against the spell's attack roll or save DC.",
            minTier = 3,
        ),
        power(
            "possess_companion", "Possess Companion",
            "You can expend one use of mythic power to project your soul into your animal companion, cohort, eidolon, familiar, or bonded mount as if using magic jar, except the companion's soul remains within its own body, letting you share its knowledge and memories. This lasts until you end it as a standard action.",
            minTier = 3,
        ),
        power(
            "shrug_it_off", "Shrug It Off",
            "Whenever an enemy confirms a critical hit against you or your animal companion, eidolon, familiar, or bonded mount, you can expend one use of mythic power as an immediate action to convert the critical hit into a normal hit.",
            minTier = 3,
        ),
        power(
            "to_the_death", "To the Death",
            "When below 0 hit points, you don't fall unconscious, but are instead staggered. You lose 1 hit point at the end of each turn when you take a standard action while staggered in this way.",
            minTier = 3,
        ),
        power(
            "turn_the_tables", "Turn the Tables",
            "If a creature fails a combat maneuver check made against you, as an immediate action you can expend one use of mythic power to attempt that same maneuver against that creature, with a +10 bonus.",
            minTier = 3,
        ),
        power(
            "cling_to_life", "Cling to Life",
            "When you die, as long as your body remains, you can be healed by any spell or effect that heals damage, though you regain only half the normal hit points. If healed to full, you come back to life with 1 permanent negative level per minute you were dead (removable as normal). If not healed within a number of minutes equal to your character level, your death is permanent.",
            minTier = 6,
        ),
        power(
            "companion_power", "Companion Power",
            "Select one animal companion, eidolon, familiar, or bonded mount. That creature gains any one guardian path ability as if it were a 1st-tier guardian; if that ability requires expending mythic power, the companion can instead use it three times per day.",
            minTier = 6,
        ),
        power(
            "indomitable", "Indomitable",
            "Select one of the following conditions: bleed, blinded, confused, dazed, deafened, entangled, fatigued, frightened, shaken, sickened, or staggered. You are immune to that condition (greater/lesser versions still affect you).",
            minTier = 6,
        ),
        power(
            "invincible_stand", "Invincible Stand",
            "You can expend one use of mythic power as a swift action to gain DR 20/- for a number of rounds equal to your tier. If you choose to move or are moved during this time, this protection immediately ends.",
            minTier = 6,
        ),
        power(
            "mythic_resolve", "Mythic Resolve",
            "Whenever you attempt a saving throw, you can expend one use of mythic power to roll again, taking the highest result of all rolls. Usable only after the initial roll but before results are revealed, requires no action, and can be used while conscious as many times as you have power for.",
            minTier = 6,
        ),
        power(
            "take_the_hit", "Take the Hit",
            "Whenever an adjacent ally takes damage from a melee or ranged attack, as an immediate action you can split the damage: you take half (rounded down) and your ally takes the rest, bypassing your resistances/DR (though the target's own defenses still apply first). You don't suffer any other effects from the attack.",
            minTier = 6,
        ),
    )
}

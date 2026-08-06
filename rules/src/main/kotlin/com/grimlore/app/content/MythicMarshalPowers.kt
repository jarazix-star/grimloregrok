package com.grimlore.app.content

import com.grimlore.app.model.MythicPowerDef
import com.grimlore.app.model.Prerequisite

/** Mythic Adventures Chapter 1, Marshal path abilities (p. 38-43). Marshal's Order (the
 * one-time 1st-tier choice among Advance/Decisive Strike/Rally) and Visionary Commander (fixed
 * 10th-tier capstone) live in MythicPathFeatures.kt instead of here. */
object MythicMarshalPowers {
    private fun power(id: String, name: String, description: String, minTier: Int = 1) = MythicPowerDef(
        id = "mythic_marshal_$id",
        name = name,
        description = description,
        prerequisites = listOf(Prerequisite.HasMythicTier(minTier)),
        restrictedToPaths = setOf("marshal"),
    )

    val all = listOf(
        power("additional_order", "Additional Order", "You learn an additional marshal's order ability. You can select this ability twice."),
        power(
            "assured_skill", "Assured Skill",
            "As a free action before attempting a skill check, you can expend one use of mythic power to roll that check twice, take the higher result, and add your tier to the total.",
        ),
        power(
            "clarion_call", "Clarion Call",
            "As a swift action, you can expend one use of mythic power to grant all allies within 30 feet the constant benefits of your active smite or challenge ability against the same target, for a number of rounds equal to your tier or until combat ends or the target is dead/unconscious.",
        ),
        power(
            "deadly_guidance", "Deadly Guidance",
            "As a swift action, you can expend one use of mythic power to designate an opponent within 30 feet; allies within 30 feet of it gain sneak attack (+1d6) when flanking it or otherwise denying its Dex bonus, for half your tier rounds (minimum 1). You can take this ability up to four times, each adding another 1d6.",
        ),
        power(
            "directed_assault", "Directed Assault",
            "When you confirm a critical hit against an opponent, allies within 30 feet of it add your tier to their critical confirmation rolls against it for a number of rounds equal to your tier. During this time, you can expend one use of mythic power to convert an ally's successful attack (within 30 feet) into a critical threat. Only one opponent can be the focus at a time.",
        ),
        power(
            "distracting_assailant", "Distracting Assailant",
            "Whenever you successfully strike a foe with a melee weapon or natural attack, you can expend one use of mythic power as a swift action: for 1 round, that opponent loses its Dexterity bonus to AC against everyone but you, and allies flanking it gain +4 instead of +2 on attack rolls. Each subsequent hit extends the duration by 1 round.",
        ),
        power(
            "focus", "Focus",
            "Whenever a mythic ally within 30 feet uses the surge ability, it rolls its bonus die twice and takes the higher result.",
        ),
        power(
            "granted_stride", "Granted Stride",
            "Allies within 30 feet who can see and hear you gain the benefits of woodland stride. As a swift action, you can expend one use of mythic power to let allies within 30 feet ignore naturally occurring difficult terrain in your favored terrains for 1 minute per tier. You must have woodland stride and favored terrain to select this ability.",
        ),
        power(
            "greater_surge", "Greater Surge",
            "Treat your tier as 3 higher for determining your mythic surge die (maximum 10th tier). When you gain your 10th tier, your surge die becomes 2d8.",
        ),
        power(
            "helpful_rebuke", "Helpful Rebuke",
            "Whenever an ally within line of sight fails a skill check with a skill you're trained in, you can expend one use of mythic power as an immediate action to let them reroll it with a bonus equal to your tier; succeeding turns the original failure into a success. Usable on untrained skills for two uses of mythic power instead (no tier bonus).",
        ),
        power(
            "heroic_block", "Heroic Block",
            "When an opponent makes a melee attack against an ally, you can expend one use of mythic power as an immediate action to move up to double your speed (or a 5-foot step) to end adjacent to the attacker, then immediately use aid another to grant your ally an AC bonus before the triggering attack resolves. These actions don't count against your turn.",
        ),
        power(
            "inspire_minions", "Inspire Minions",
            "When you use a spell, bardic performance, or class feature to grant a morale or competence bonus, the bonus increases by 2 for creatures with at least 4 fewer Hit Dice than you.",
        ),
        power(
            "inspired_defense", "Inspired Defense",
            "Whenever you use bardic performance to inspire courage, the competence bonus against charm/fear effects instead applies to all saving throws. Expending one use of mythic power when starting the performance adds your tier to this bonus.",
        ),
        power(
            "inspiring_surge", "Inspiring Surge",
            "Each time you use your surge ability, non-mythic allies within 30 feet gain a bonus on attack and damage rolls for their next weapon attack before your next turn: +1 the first time you select this ability, half your tier the second time, and your full tier the third time (up to three selections total).",
        ),
        power(
            "lend_power", "Lend Power",
            "As an immediate action, you can expend one use of mythic power or your confidence ability to grant the benefit of your surge ability to a mythic ally within 30 feet, using your surge die.",
        ),
        power(
            "lightning_performance", "Lightning Performance",
            "You can start a bardic performance as a swift action instead of standard. Expending one use of mythic power lets you start it as a free action instead.",
        ),
        power(
            "loyalty", "Loyalty",
            "You gain Leadership as a bonus feat (or add your tier to your Leadership score if you already have it). Whenever you use your marshal's order ability and your cohort is within 100 feet, you can include it as an additional affected ally.",
        ),
        power(
            "menacing_presence", "Menacing Presence",
            "You can attempt an Intimidate check to influence attitude as a full-round action instead of 1 minute, and to demoralize in combat as a move action. Expending one use of mythic power lets you demoralize all enemies within 30 feet as a standard action (or move action with Dazzling Display).",
        ),
        power(
            "mythic_fascination", "Mythic Fascination",
            "When you use the fascinate or suggestion bardic performance, non-mythic creatures take a penalty on saves equal to half your tier. Expending one use of mythic power when activating the performance extends the penalty to mythic creatures too.",
        ),
        power(
            "painful_gambit", "Painful Gambit",
            "When hit by an attack of opportunity, you can expend one use of mythic power as an immediate action to let all of your allies within melee reach of the attacker make an attack of opportunity against it.",
        ),
        power(
            "perfect_aid", "Perfect Aid",
            "Whenever you successfully use the aid another action, your ally also adds your tier to the bonus. If you use your surge ability on the aid another roll, the surge die result adds to this bonus as well.",
        ),
        power(
            "persuasive_countenance", "Persuasive Countenance",
            "Whenever you encounter a creature whose attitude is at least indifferent, treat its attitude as one step better. If the starting attitude is helpful, you gain a +5 bonus on Diplomacy or Intimidate checks to make requests.",
        ),
        power(
            "press_the_advantage", "Press the Advantage",
            "When an ally within 30 feet confirms a critical hit against a creature you threaten, that creature provokes an attack of opportunity from you. If you hit, all of your allies gain a +2 bonus on attack rolls against it for 1 round.",
        ),
        power(
            "resurging_words", "Resurging Words",
            "After a 10-minute uninterrupted speech to allies within 30 feet, expending one use of mythic power grants them temporary hit points equal to your tier plus Charisma modifier (double if at 1/4 hit points or fewer) and a bonus on fear saves equal to half your tier (minimum 1), lasting 24 hours. Usable once per ally per 24 hours.",
        ),
        power(
            "rise_up", "Rise Up",
            "As a standard action, you can expend one use of mythic power to grant all non-mythic allies within 30 feet one use of the surge ability (using your surge die), usable within a number of rounds equal to your tier. Usable once per ally per 24 hours.",
        ),
        power(
            "shout_of_defiance", "Shout of Defiance",
            "As a standard action, expend one use of mythic power and one use of channel energy or lay on hands to create a 100-foot spread healing allies within it for 1d6 plus double your tier hit points. An ally brought from negative to 0+ hit points can stand from prone without provoking an attack of opportunity.",
        ),
        power(
            "smiting_aura", "Smiting Aura",
            "Whenever you use smite evil, you can expend one use of mythic power to create a 20-foot aura for a number of rounds equal to your tier; any evil creature starting its turn in or moving into it takes damage equal to your tier, unaffected by damage reduction or energy resistance. You must have smite evil to select this ability.",
        ),
        power(
            "stand_tall", "Stand Tall",
            "Before attempting a saving throw against a spell or effect that also targets allies within 30 feet, you can expend one use of mythic power as an immediate action to let those allies use your save result or their own, whichever is higher.",
        ),
        power(
            "tactical_genius", "Tactical Genius",
            "You gain a bonus teamwork feat (meeting all prerequisites); allies within 30 feet count as having it for the purpose of your own bonuses from it. You can select this ability up to three times for additional bonus teamwork feats, and can swap any of them daily by spending 10 minutes and a use of mythic power per feat.",
        ),
        power(
            "unwavering_skill", "Unwavering Skill",
            "You can always take 10 or 20 on class skill checks, even if threatened or in a hazardous situation (only for checks that normally allow taking 10/20).",
        ),
        power(
            "aura_of_perseverance", "Aura of Perseverance",
            "Allies within 30 feet don't become unconscious or disabled at 0 hit points or fewer (until more than 30 feet from you). You can expend one use of mythic power to stabilize all dying allies within 30 feet and let them ignore staggered for a number of rounds equal to your tier.",
            minTier = 3,
        ),
        power(
            "casters_friend", "Caster's Friend",
            "A spellcaster adjacent to you gains a bonus on concentration checks equal to your tier. If they fail one while adjacent to you, you can expend one use of mythic power as an immediate action to let them automatically succeed instead.",
            minTier = 3,
        ),
        power(
            "commanding_presence", "Commanding Presence",
            "You can communicate basic intent through body language and tone alone to those who don't know your language (they need a DC 20 Sense Motive check to understand your responses). Language-dependent spells/abilities can still affect creatures that can't understand you, as long as they can hear you and have Intelligence 1+.",
            minTier = 3,
        ),
        power(
            "confidence", "Confidence",
            "You can call on confidence three times per day to use the surge ability without expending mythic power. You can select this ability up to three times, each granting three more daily uses.",
            minTier = 3,
        ),
        power(
            "demagogue", "Demagogue",
            "In a small town or larger, you can expend one use of mythic power and 4d10 minutes to gather a crowd of (tier + Charisma bonus) x 5 creatures for 1 hour, gaining a +10 competence bonus on Diplomacy/Intimidate checks to direct it. Expend another use to extend it another hour.",
            minTier = 3,
        ),
        power(
            "dispel_fear", "Dispel Fear",
            "As a swift action, you can expend one use of mythic power to end all fear effects on allies within 30 feet, or on one ally within line of sight who can see and hear you.",
            minTier = 3,
        ),
        power(
            "flexible_confidence", "Flexible Confidence",
            "You can expend uses of your confidence ability as uses of mythic power for the purposes of your marshal path abilities.",
            minTier = 3,
        ),
        power(
            "glorious_charge", "Glorious Charge",
            "As an immediate action when you start a charge, you can expend one use of mythic power to let an ally charge immediately after yours completes; additional uses let more allies charge. These charges don't count against the allies' actions.",
            minTier = 3,
        ),
        power(
            "master_of_mercy", "Master of Mercy",
            "If you have the mercy class feature, when you lay on hands you can expend one use of mythic power to apply all mercies of your level or lower instead of just your selected ones. Without the mercy feature, you can instead expend one use as a standard action to remove a condition from a touched creature, using your tier as your paladin level to determine available mercies.",
            minTier = 3,
        ),
        power(
            "master_of_shadows", "Master of Shadows",
            "You and allies within 30 feet roll twice and take the higher result on Stealth checks. As a swift action, you can expend one use of mythic power to add your tier to one ally's next Stealth check within the next minute.",
            minTier = 3,
        ),
        power(
            "mythic_bond", "Mythic Bond",
            "Your hunter's bond ability is more powerful: if bonded with an animal, it gains half your favored enemy bonuses; if bonded with companions, activating the bond is a swift action and grants your full favored enemy bonus instead of half.",
            minTier = 3,
        ),
        power(
            "shared_alertness", "Shared Alertness",
            "Allies within 30 feet who can clearly see and hear you gain your trap sense ability. If you have evasion or improved evasion, you can expend one use of mythic power as an immediate action to grant it to one ally within 30 feet until the start of your next turn.",
            minTier = 3,
        ),
        power(
            "shatter_resilience", "Shatter Resilience",
            "When you hit a creature with damage reduction, you can expend one use of mythic power as part of the attack to lower its DR by an amount equal to your tier (minimum 0) for 1 minute. Multiple uses on the same creature don't stack.",
            minTier = 3,
        ),
        power(
            "words_of_hope", "Words of Hope",
            "As a standard action, expend one use of mythic power to let allies within 30 feet roll twice and take the higher result on one attack roll, save, skill check, or ability check, once per round for half your tier rounds (choosing to roll twice before rolling).",
            minTier = 3,
        ),
        power(
            "beacon_of_hope", "Beacon of Hope",
            "Allies within 30 feet gain a +2 morale bonus against fear/emotion effects and +4 on stabilization checks, and heal extra hit points equal to your tier whenever healed by a spell/effect. Once per day, expend one use of mythic power to end this aura and heal all allies within 30 feet for 1d6 hit points per tier; the aura reactivates 24 hours after being dismissed.",
            minTier = 6,
        ),
        power(
            "castigate", "Castigate",
            "As a swift action, you can expend one use of mythic power to demoralize all opponents within 30 feet who can see and hear you for 1 minute, as if using Intimidate (not language dependent).",
            minTier = 6,
        ),
        power(
            "fight_on", "Fight On",
            "As an immediate action, expend one use of mythic power to let an ally reduced below 0 hit points remain conscious and alive (unable to die from hit point damage) until the start of your next turn; extend by another round for another use as a free action.",
            minTier = 6,
        ),
        power(
            "inspiring_assault", "Inspiring Assault",
            "As a swift action, expend one use of mythic power: for a number of rounds equal to your tier, each ally within 30 feet at the start of its turn can once per turn move up to its speed or make one attack at full BAB as a free action, not counting against its normal actions. Ends early if you fail to damage an opponent on your turn; doesn't stack with haste.",
            minTier = 6,
        ),
        power(
            "surge_of_inspiration", "Surge of Inspiration",
            "As an immediate action, when an ally within line of sight misses an attack or fails a save, you can expend one use of mythic power or your confidence ability to grant them your surge ability's benefit on that roll (using your surge die), applied after the result is known.",
            minTier = 6,
        ),
        power(
            "unswerving_loyalty", "Unswerving Loyalty",
            "You gain immunity to non-mythic mind-affecting effects (though you may choose to be affected). Against a mind-affecting effect from a mythic source, you can expend one use of mythic power as an immediate action to gain immunity to it.",
            minTier = 6,
        ),
        power(
            "words_of_valor", "Words of Valor",
            "As a standard action, expend two uses of mythic power to grant all allies within a 30-foot radius the effects of heroism and immunity to fear for 1 round per tier. Each affected mythic creature can use its surge ability once during this duration without expending mythic power.",
            minTier = 6,
        ),
    )
}

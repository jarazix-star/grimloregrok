package com.grimlore.app.content

import com.grimlore.app.model.ConditionDef
import com.grimlore.app.model.ConditionFlag
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * The standard Pathfinder status conditions (Core Rulebook Appendix 1). Same authoring
 * discipline as [CoreEffects]: only the cleanly-numeric, unconditional part of each condition is
 * modeled via `modifiers`/`flags`. Several real effects are deliberately left as reference text
 * only in `description`, not silently dropped:
 * - Global skill penalties on Shaken/Frightened/Panicked/Sickened use ALL_SKILLS. Their separate
 *   ability-check penalties remain descriptive because the sheet has no standalone ability checks.
 * - Prone's AC is asymmetric (-4 vs. melee, +4 vs. ranged) - the sheet has one AC value, not a
 *   melee/ranged split, so only the melee attack-roll penalty is modeled.
 * - Confused (random behavior), Dazed/Nauseated/Staggered (action-economy restrictions),
 *   Petrified, and Energy Drained (variable negative-level count) have no reliable flat number.
 */
object CoreConditions {
    val all: List<ConditionDef> = listOf(
        ConditionDef(
            id = "blinded",
            name = "Blinded",
            description = "-2 penalty to AC, loses Dex bonus to AC, -4 penalty on most Strength- and " +
                "Dexterity-based skill checks, moves at half speed, and takes a 50% miss chance in melee " +
                "from total concealment (not modeled).",
            modifiers = listOf(StatModifier(StatTarget.ARMOR_CLASS, -2)),
            flags = setOf(ConditionFlag.LOSES_DEX_TO_AC, ConditionFlag.HALVES_SPEED, ConditionFlag.MISS_CHANCE_50),
        ),
        ConditionDef(
            id = "confused",
            name = "Confused",
            description = "Randomly attacks the nearest creature, flees, or acts normally each round " +
                "(roll each round) - no reliable flat modifier to apply.",
        ),
        ConditionDef(
            id = "cowering",
            name = "Cowering",
            description = "Frozen in fear, can take no actions, and loses any Dex bonus to AC.",
            flags = setOf(ConditionFlag.LOSES_DEX_TO_AC, ConditionFlag.CANNOT_ACT),
        ),
        ConditionDef(
            id = "dazed",
            name = "Dazed",
            description = "Can take no actions, but has no penalty to AC and takes no other penalties.",
            flags = setOf(ConditionFlag.CANNOT_ACT),
        ),
        ConditionDef(
            id = "dazzled",
            name = "Dazzled",
            description = "-1 penalty on attack rolls.",
            modifiers = listOf(StatModifier(StatTarget.ATTACK, -1)),
        ),
        ConditionDef(
            id = "deafened",
            name = "Deafened",
            description = "-4 penalty on initiative checks, automatically fails Perception checks based on " +
                "sound, and a 20% chance to fail when casting spells with verbal components (not modeled).",
            modifiers = listOf(StatModifier(StatTarget.INITIATIVE, -4)),
        ),
        ConditionDef(
            id = "entangled",
            name = "Entangled",
            description = "Moves at half speed, can't run or charge, -2 penalty on attack rolls, and -4 " +
                "penalty to Dexterity.",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, -2),
                StatModifier(StatTarget.ABILITY_DEX, -4),
            ),
            flags = setOf(ConditionFlag.HALVES_SPEED, ConditionFlag.CANNOT_RUN_OR_CHARGE),
        ),
        ConditionDef(
            id = "exhausted",
            name = "Exhausted",
            description = "Moves at half speed and takes a -6 penalty to Strength and Dexterity. After 1 " +
                "hour of complete rest, becomes fatigued instead.",
            modifiers = listOf(
                StatModifier(StatTarget.ABILITY_STR, -6),
                StatModifier(StatTarget.ABILITY_DEX, -6),
            ),
            flags = setOf(ConditionFlag.HALVES_SPEED),
        ),
        ConditionDef(
            id = "fascinated",
            name = "Fascinated",
            description = "-4 penalty on skill checks made as reactions, such as Perception checks, and " +
                "can take no actions requiring attention while observing the fascinating effect.",
            modifiers = listOf(StatModifier(StatTarget.SKILL, -4, skillId = "perception")),
        ),
        ConditionDef(
            id = "fatigued",
            name = "Fatigued",
            description = "Can't run or charge, and takes a -2 penalty to Strength and Dexterity.",
            modifiers = listOf(
                StatModifier(StatTarget.ABILITY_STR, -2),
                StatModifier(StatTarget.ABILITY_DEX, -2),
            ),
            flags = setOf(ConditionFlag.CANNOT_RUN_OR_CHARGE),
        ),
        ConditionDef(
            id = "flat_footed",
            name = "Flat-Footed",
            description = "Loses any Dex bonus to AC and can't make attacks of opportunity, except with a " +
                "readied action.",
            flags = setOf(ConditionFlag.LOSES_DEX_TO_AC, ConditionFlag.CANNOT_MAKE_ATTACKS_OF_OPPORTUNITY),
        ),
        ConditionDef(
            id = "frightened",
            name = "Frightened",
            description = "-2 penalty on attack rolls, saving throws, skill checks, and ability checks " +
                "(skill/ability-check penalty not modeled), and must flee from the source of fear if able.",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, -2),
                StatModifier(StatTarget.SAVE_FORTITUDE, -2),
                StatModifier(StatTarget.SAVE_REFLEX, -2),
                StatModifier(StatTarget.SAVE_WILL, -2),
                StatModifier(StatTarget.ALL_SKILLS, -2),
            ),
        ),
        ConditionDef(
            id = "grappled",
            name = "Grappled",
            description = "-2 penalty on attack rolls against anything other than the grappler, -4 penalty " +
                "on most Dexterity-based skill checks, can't move away, and can only attack the creature " +
                "it's grappling (or being grappled by).",
            modifiers = listOf(StatModifier(StatTarget.ATTACK, -2)),
        ),
        ConditionDef(
            id = "helpless",
            name = "Helpless",
            description = "Effective Dexterity of 0 for combat purposes (loses Dex bonus to AC). Melee " +
                "attacks against a helpless target get a +4 bonus (not modeled from the attacker's side); " +
                "can be the target of a coup de grace.",
            flags = setOf(ConditionFlag.LOSES_DEX_TO_AC, ConditionFlag.HELPLESS),
        ),
        ConditionDef(
            id = "nauseated",
            name = "Nauseated",
            description = "Can only take a single move action per turn; can't attack, cast spells, " +
                "concentrate on spells, or do anything requiring attention.",
            flags = setOf(ConditionFlag.SINGLE_ACTION_ONLY, ConditionFlag.CANNOT_ATTACK),
        ),
        ConditionDef(
            id = "panicked",
            name = "Panicked",
            description = "As frightened, but drops anything held and must flee (skill/ability-check penalty " +
                "not modeled); cowers if cornered.",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, -2),
                StatModifier(StatTarget.SAVE_FORTITUDE, -2),
                StatModifier(StatTarget.SAVE_REFLEX, -2),
                StatModifier(StatTarget.SAVE_WILL, -2),
                StatModifier(StatTarget.ALL_SKILLS, -2),
            ),
        ),
        ConditionDef(
            id = "paralyzed",
            name = "Paralyzed",
            description = "Strength and Dexterity effectively reduced to 0 (loses Dex bonus to AC); helpless; " +
                "can't take any action except to attempt to speak. A flying creature that can't hover falls.",
            flags = setOf(ConditionFlag.LOSES_DEX_TO_AC, ConditionFlag.CANNOT_ACT, ConditionFlag.HELPLESS),
        ),
        ConditionDef(
            id = "petrified",
            name = "Petrified",
            description = "Turned to stone and unconscious; effectively no mechanical actions possible - no " +
                "reliable flat modifier to apply.",
        ),
        ConditionDef(
            id = "pinned",
            name = "Pinned",
            description = "Held immobile in a grapple; takes a further -4 penalty to AC against everyone " +
                "except the pinning creature, and loses any Dex bonus to AC.",
            modifiers = listOf(StatModifier(StatTarget.ARMOR_CLASS, -4)),
            flags = setOf(ConditionFlag.LOSES_DEX_TO_AC),
        ),
        ConditionDef(
            id = "prone",
            name = "Prone",
            description = "-4 penalty on melee attack rolls (no penalty on most ranged attacks); +4 AC " +
                "against ranged attacks but -4 AC against melee attacks (the asymmetric AC split isn't " +
                "modeled - only the melee attack-roll penalty is applied here).",
            modifiers = listOf(StatModifier(StatTarget.ATTACK, -4)),
        ),
        ConditionDef(
            id = "shaken",
            name = "Shaken",
            description = "-2 penalty on attack rolls, saving throws, skill checks, and ability checks " +
                "(skill/ability-check penalty not modeled).",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, -2),
                StatModifier(StatTarget.SAVE_FORTITUDE, -2),
                StatModifier(StatTarget.SAVE_REFLEX, -2),
                StatModifier(StatTarget.SAVE_WILL, -2),
                StatModifier(StatTarget.ALL_SKILLS, -2),
            ),
        ),
        ConditionDef(
            id = "sickened",
            name = "Sickened",
            description = "-2 penalty on attack rolls, damage rolls, saving throws, skill checks, and " +
                "ability checks (skill/ability-check penalty not modeled).",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, -2),
                StatModifier(StatTarget.DAMAGE, -2),
                StatModifier(StatTarget.SAVE_FORTITUDE, -2),
                StatModifier(StatTarget.SAVE_REFLEX, -2),
                StatModifier(StatTarget.SAVE_WILL, -2),
                StatModifier(StatTarget.ALL_SKILLS, -2),
            ),
        ),
        ConditionDef(
            id = "staggered",
            name = "Staggered",
            description = "Can take only a single standard action or move action each turn (plus swift/free " +
                "actions); no reliable flat modifier to apply.",
            flags = setOf(ConditionFlag.SINGLE_ACTION_ONLY),
        ),
        ConditionDef(
            id = "stunned",
            name = "Stunned",
            description = "Drops everything held, can't take actions, takes a -2 penalty to AC, and loses " +
                "any Dex bonus to AC.",
            modifiers = listOf(StatModifier(StatTarget.ARMOR_CLASS, -2)),
            flags = setOf(ConditionFlag.LOSES_DEX_TO_AC, ConditionFlag.CANNOT_ACT),
        ),
        ConditionDef(
            id = "unconscious",
            name = "Unconscious",
            description = "Knocked out and helpless; effective Dexterity of 0 for combat purposes.",
            flags = setOf(ConditionFlag.LOSES_DEX_TO_AC, ConditionFlag.CANNOT_ACT, ConditionFlag.HELPLESS),
        ),
        ConditionDef(
            id = "dying",
            name = "Dying",
            description = "At negative hit points (but not dead); unconscious and losing 1 hit point per " +
                "round until stable or dead - no reliable flat modifier to apply.",
            flags = setOf(ConditionFlag.CANNOT_ACT, ConditionFlag.HELPLESS),
        ),
        ConditionDef(
            id = "energy_drained",
            name = "Energy Drained",
            description = "-1 penalty per negative level on attack rolls, saving throws, skill checks, " +
                "and ability checks, plus -5 hit points per negative level - varies by number of negative " +
                "levels, so no fixed modifier is applied here.",
        ),
    )
}

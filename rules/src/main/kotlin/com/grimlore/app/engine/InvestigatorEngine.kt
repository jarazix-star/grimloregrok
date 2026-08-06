package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Investigator (ACG) mechanical package: inspiration pool, studied combat / studied strike,
 * trapfinding Disable Device bonus, and poison resistance saves.
 *
 * Source: https://www.d20pfsrd.com/classes/hybrid-classes/investigator/
 *
 * Inspiration: pool = 1/2 investigator level + Int (min 1). Free on trained Knowledge,
 * Linguistics, and Spellcraft. Attack rolls and saves cost 2 uses (saves are immediate).
 * True Inspiration (20): free on all skills/ability checks; inspiration die becomes 2d6.
 *
 * Studied combat (4+): move action; +1/2 level insight on melee attack and damage vs one
 * target for Int mod rounds (min 1) or until studied strike lands.
 * Studied strike: free action on a successful melee hit vs studied target; precision
 * (level−2)/2 d6 (1d6 at 4th → 9d6 at 20th).
 */
object InvestigatorEngine {
    /** Option pool id for investigator talents (see InvestigatorOptions). */
    const val TALENT_POOL = com.grimlore.app.content.InvestigatorOptions.TALENT_POOL
    const val INSPIRATION_POOL = "investigator_inspiration"
    const val FEATURE_INSPIRATION = "investigator_inspiration"
    const val FEATURE_STUDIED_COMBAT = "investigator_studied_combat"
    const val FEATURE_STUDIED_STRIKE = "investigator_studied_strike"
    const val FEATURE_TRUE_INSPIRATION = "investigator_true_inspiration"
    const val FEATURE_TRAPFINDING = "investigator_trapfinding"
    const val FEATURE_POISON_RESISTANCE = "investigator_poison_resistance"
    const val FEATURE_POISON_IMMUNITY = "investigator_poison_immunity"
    const val FEATURE_KEEN_RECOLLECTION = "investigator_keen_recollection"

    /** Skills that never cost an inspiration use when the investigator is trained. */
    val FREE_INSPIRATION_SKILLS: Set<String> = setOf(
        "knowledge_arcana",
        "knowledge_dungeoneering",
        "knowledge_engineering",
        "knowledge_geography",
        "knowledge_history",
        "knowledge_local",
        "knowledge_nature",
        "knowledge_nobility",
        "knowledge_planes",
        "knowledge_religion",
        "linguistics",
        "spellcraft",
    )

    private val EXPANDED_INSPIRATION_SKILLS = setOf(
        "diplomacy", "heal", "perception", "profession", "sense_motive",
    )
    private val UNDERWORLD_INSPIRATION_SKILLS = setOf(
        "bluff", "disable_device", "disguise", "intimidate", "sleight_of_hand",
    )

    fun selectedTalentIds(character: Character): Set<String> = character.levels
        .flatMap { it.selections[com.grimlore.app.content.InvestigatorOptions.TALENT_SELECTION].orEmpty().keys }
        .toSet()

    fun investigatorLevel(character: Character): Int =
        character.levels.count { it.classId == "investigator" }

    /** Pool size: max(1, floor(level/2) + Int mod). Level 1 with Int 10 → 1. */
    fun inspirationPoolMaximum(level: Int, intMod: Int): Int {
        if (level <= 0) return 0
        return (level / 2 + intMod).coerceAtLeast(1)
    }

    /** Inspiration die expression (True Inspiration upgrades 1d6 → 2d6). */
    fun inspirationDie(features: Set<String>, talents: Set<String> = emptySet()): String {
        val dieSize = if ("investigator_talent_amazing_inspiration" in talents) 8 else 6
        val dice = if (FEATURE_TRUE_INSPIRATION in features) 2 else 1
        return "${dice}d$dieSize"
    }

    /**
     * Cost in pool points. Free skills are free only when [trainedInSkill] is true
     * (or True Inspiration makes all skills free).
     */
    fun inspirationCost(
        features: Set<String>,
        kind: InspirationUse,
        skillId: String? = null,
        trainedInSkill: Boolean = false,
        talents: Set<String> = emptySet(),
    ): Int {
        if (FEATURE_INSPIRATION !in features) return 0
        return when (kind) {
            InspirationUse.SKILL -> {
                val free = FEATURE_TRUE_INSPIRATION in features ||
                    (skillId != null && "investigator_talent_inspired_intelligence" in talents &&
                        skillId in FREE_INSPIRATION_SKILLS) ||
                    (skillId != null && skillId in FREE_INSPIRATION_SKILLS && trainedInSkill) ||
                    (skillId != null && "investigator_talent_expanded_inspiration" in talents &&
                        skillId in EXPANDED_INSPIRATION_SKILLS && trainedInSkill) ||
                    (skillId != null && "investigator_talent_underworld_inspiration" in talents &&
                        skillId in UNDERWORLD_INSPIRATION_SKILLS && trainedInSkill) ||
                    (skillId == "use_magic_device" && "investigator_talent_device_talent" in talents && trainedInSkill)
                if (free) 0 else 1
            }
            InspirationUse.ABILITY -> if (FEATURE_TRUE_INSPIRATION in features) 0 else 1
            InspirationUse.ATTACK, InspirationUse.SAVE ->
                if ("investigator_talent_combat_inspiration" in talents) 1 else 2
        }
    }

    enum class InspirationUse { SKILL, ABILITY, ATTACK, SAVE }

    /** Insight bonus to attack and damage from studied combat: floor(level/2), min 1 at 4+. */
    fun studiedCombatBonus(level: Int): Int {
        if (level < 4) return 0
        return (level / 2).coerceAtLeast(1)
    }

    /** Duration in rounds = Int mod (min 1) while studied combat is active. */
    fun studiedCombatDurationRounds(intMod: Int): Int = intMod.coerceAtLeast(1)

    /**
     * Studied strike precision dice: 1d6 at 4th, +1d6 every 2 levels thereafter
     * → (level − 2) / 2, max 9 at 20th.
     */
    fun studiedStrikeDice(level: Int): Int {
        if (level < 4) return 0
        return ((level - 2) / 2).coerceIn(1, 9)
    }

    fun studiedStrikeDamage(level: Int): String? {
        val dice = studiedStrikeDice(level)
        return if (dice > 0) "${dice}d6 precision" else null
    }

    /** Trapfinding: +½ level (min 1) on Disable Device. */
    fun trapfindingBonus(level: Int): Int {
        if (level <= 0) return 0
        return (level / 2).coerceAtLeast(1)
    }

    /** Poison resistance save bonus (+2/+4/+6), or null when immune / not yet gained. */
    fun poisonResistanceBonus(level: Int, features: Set<String>): Int? {
        if (FEATURE_POISON_IMMUNITY in features) return null
        if (FEATURE_POISON_RESISTANCE !in features) return null
        return when {
            level >= 8 -> 6
            level >= 5 -> 4
            level >= 2 -> 2
            else -> null
        }
    }

    fun isPoisonImmune(features: Set<String>): Boolean = FEATURE_POISON_IMMUNITY in features

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.NIGHT_REST,
        val source: String = "Investigator",
    )

    fun resourcePools(character: Character, intMod: Int, features: Set<String>): List<PoolDef> {
        val level = investigatorLevel(character)
        if (level <= 0) return emptyList()
        val talents = selectedTalentIds(character)
        return buildList {
            if (FEATURE_INSPIRATION in features) {
                val max = inspirationPoolMaximum(level, intMod)
                val die = inspirationDie(features, talents)
                val combatCost = if ("investigator_talent_combat_inspiration" in talents) 1 else 2
                add(
                    PoolDef(
                        id = INSPIRATION_POOL,
                        name = "Inspiration",
                        maximum = max,
                        recoveryText = "Restores after a full night's rest. Free $die on trained " +
                            "Knowledge/Linguistics/Spellcraft; skill/ability usually costs 1; " +
                            "attacks and saves cost $combatCost. Selected talents can expand the " +
                            "free-skill list or improve the die. True Inspiration makes all " +
                            "skills/abilities free.",
                        recovery = ResourceRecovery.NIGHT_REST,
                    ),
                )
            }
        }
    }

    fun resolveModifiers(character: Character, features: Set<String>): List<StatModifier> {
        val level = investigatorLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            if (FEATURE_TRAPFINDING in features) {
                val bonus = trapfindingBonus(level)
                add(
                    StatModifier(
                        StatTarget.SKILL,
                        bonus,
                        skillId = "disable_device",
                        bonusType = BonusType.UNTYPED,
                    ),
                )
                // Perception vs traps is situational; exposed on the trapfinding action.
            }
            poisonResistanceBonus(level, features)?.let { amount ->
                for (save in listOf(
                    StatTarget.SAVE_FORTITUDE,
                    StatTarget.SAVE_REFLEX,
                    StatTarget.SAVE_WILL,
                )) {
                    add(
                        StatModifier(
                            save,
                            amount,
                            bonusType = BonusType.UNTYPED,
                            condition = ModifierCondition.AGAINST_POISON,
                        ),
                    )
                }
            }
        }
    }

    /**
     * Core class actions (inspiration, studied combat/strike) for the live-play surface.
     * [studiedCombatActive] mirrors [Character.investigatorStudiedCombatActive].
     */
    fun classActions(
        character: Character,
        features: Set<String>,
        intMod: Int,
        baseAttackBonus: Int,
        studiedCombatActive: Boolean,
    ): List<ClassOptionActionSummary> {
        val level = investigatorLevel(character)
        if (level <= 0) return emptyList()
        val talents = selectedTalentIds(character)
        return buildList {
            if (FEATURE_INSPIRATION in features) {
                val die = inspirationDie(features, talents)
                val combatCost = inspirationCost(features, InspirationUse.ATTACK, talents = talents)
                val freeNote = if (FEATURE_TRUE_INSPIRATION in features) {
                    "True Inspiration: free on all skills and ability checks; roll $die."
                } else {
                    buildString {
                        append("Free on trained Knowledge, Linguistics, Spellcraft")
                        if ("investigator_talent_inspired_intelligence" in talents) append(" (even untrained via Inspired Intelligence)")
                        if ("investigator_talent_expanded_inspiration" in talents) append(", plus trained Diplomacy, Heal, Perception, Profession, and Sense Motive")
                        if ("investigator_talent_underworld_inspiration" in talents) append(", plus trained Bluff, Disable Device, Disguise, Intimidate, and Sleight of Hand")
                        append(". Other skills/abilities cost 1.")
                    }
                }
                add(
                    ClassOptionActionSummary(
                        id = "investigator_inspiration_skill",
                        category = "Investigator",
                        name = "Inspiration (Skill / Ability)",
                        action = "Free (before or after roll, before result)",
                        resourceId = INSPIRATION_POOL,
                        resourceCost = if (FEATURE_TRUE_INSPIRATION in features) 0 else 1,
                        effect = "Add $die to one skill or ability check. $freeNote Pool max " +
                            "${inspirationPoolMaximum(level, intMod)}.",
                    ),
                )
                add(
                    ClassOptionActionSummary(
                        id = "investigator_inspiration_attack",
                        category = "Investigator",
                        name = "Inspiration (Attack)",
                        action = "Free (after roll, before result)",
                        resourceId = INSPIRATION_POOL,
                        resourceCost = combatCost,
                        effect = "Spend $combatCost inspiration to add $die to one attack roll.",
                    ),
                )
                add(
                    ClassOptionActionSummary(
                        id = "investigator_inspiration_save",
                        category = "Investigator",
                        name = "Inspiration (Save)",
                        action = "Immediate",
                        resourceId = INSPIRATION_POOL,
                        resourceCost = combatCost,
                        effect = "Spend $combatCost inspiration to add $die to one saving throw.",
                    ),
                )
            }
            if (FEATURE_STUDIED_COMBAT in features && level >= 4) {
                val bonus = studiedCombatBonus(level)
                val rounds = studiedCombatDurationRounds(intMod)
                val activeNote = if (studiedCombatActive) {
                    "ACTIVE: +$bonus insight melee attack and +$bonus damage vs studied target " +
                        "($rounds rounds or until studied strike)."
                } else {
                    "Move action to study one visible enemy for $rounds rounds (Int mod, min 1). " +
                        "+$bonus insight on melee attack and damage vs that target. Ends on studied " +
                        "strike or duration. Same target only once per 24 hours unless spending 1 " +
                        "inspiration when studying."
                }
                add(
                    ClassOptionActionSummary(
                        id = "investigator_studied_combat",
                        category = "Investigator",
                        name = "Studied Combat",
                        action = if (studiedCombatActive) {
                            "Active (toggle off to end)"
                        } else if ("investigator_talent_quick_study" in talents) {
                            "Swift"
                        } else {
                            "Move"
                        },
                        resourceId = null,
                        attackBonus = if (studiedCombatActive) baseAttackBonus + bonus else null,
                        damage = if (studiedCombatActive) "+$bonus (studied target)" else null,
                        effect = activeNote,
                    ),
                )
            }
            if (FEATURE_STUDIED_STRIKE in features && level >= 4) {
                val dice = studiedStrikeDice(level)
                add(
                    ClassOptionActionSummary(
                        id = "investigator_studied_strike",
                        category = "Investigator",
                        name = "Studied Strike",
                        action = "Free on hit vs studied target",
                        damage = "${dice}d6 precision",
                        effect = "On a successful melee hit against your studied combat target, deal " +
                            "${dice}d6 precision damage (not multiplied on crit; no sneak-attack " +
                            "immunes). Ends studied combat. Requires seeing a vital spot (no " +
                            "concealment).",
                    ),
                )
            }
            if (FEATURE_TRAPFINDING in features) {
                val bonus = trapfindingBonus(level)
                add(
                    ClassOptionActionSummary(
                        id = "investigator_trapfinding",
                        category = "Investigator",
                        name = "Trapfinding",
                        action = "Passive",
                        effect = "+$bonus on Perception to locate traps and on Disable Device " +
                            "(sheet applies to Disable Device). Can disarm magical traps.",
                    ),
                )
            }
            if (FEATURE_KEEN_RECOLLECTION in features && level >= 3) {
                add(
                    ClassOptionActionSummary(
                        id = "investigator_keen_recollection",
                        category = "Investigator",
                        name = "Keen Recollection",
                        action = "Passive",
                        effect = "May attempt all Knowledge skill checks untrained.",
                    ),
                )
            }
            if (isPoisonImmune(features)) {
                add(
                    ClassOptionActionSummary(
                        id = "investigator_poison_immunity",
                        category = "Investigator",
                        name = "Poison Immunity",
                        action = "Passive",
                        effect = "Immune to poison.",
                    ),
                )
            }
            addAll(talentActions(talents, level, intMod))
        }
    }

    private fun talentActions(talents: Set<String>, level: Int, intMod: Int): List<ClassOptionActionSummary> {
        val strikeDc = 10 + level / 2 + intMod
        val actions = listOf(
            "investigator_talent_inspired_alertness" to ClassOptionActionSummary(
                id = "investigator_talent_inspired_alertness",
                category = "Investigator Talent",
                name = "Inspired Alertness",
                action = "No action when flat-footed",
                resourceId = INSPIRATION_POOL,
                resourceCost = 1,
                effect = "Spend 1 inspiration when you become flat-footed to ignore that condition; must be conscious.",
            ),
            "investigator_talent_empathy" to ClassOptionActionSummary(
                id = "investigator_talent_empathy",
                category = "Investigator Talent",
                name = "Empathy: Surface Thoughts",
                action = "Standard; once/day",
                resourceId = INSPIRATION_POOL,
                resourceCost = 1,
                effect = "One visible/audible creature within 30 feet; Will DC $strikeDc negates. On failure, read surface thoughts for ${level / 2} rounds.",
            ),
            "investigator_talent_inspirational_expertise" to ClassOptionActionSummary(
                id = "investigator_talent_inspirational_expertise",
                category = "Investigator Talent",
                name = "Inspirational Expertise",
                action = "Swift after successful monster identification",
                resourceId = INSPIRATION_POOL,
                resourceCost = 1,
                effect = "Allies within 30 feet who hear you gain +4 insight on attacks against that monster or monster type for 1 round.",
            ),
            "investigator_talent_effortless_aid" to ClassOptionActionSummary(
                id = "investigator_talent_effortless_aid",
                category = "Investigator Talent",
                name = "Effortless Aid",
                action = "Move; or swift for 1 inspiration",
                effect = "Use aid another as a move action. You may spend 1 inspiration to use it as a swift action instead.",
            ),
            "investigator_talent_inspired_intimidator" to ClassOptionActionSummary(
                id = "investigator_talent_inspired_intimidator",
                category = "Investigator Talent",
                name = "Inspired Intimidator",
                action = "After successful demoralize",
                resourceId = INSPIRATION_POOL,
                resourceCost = 1,
                effect = "Increase the Intimidate result by 5 per inspiration spent for determining demoralize duration.",
            ),
            "investigator_talent_studied_defense" to ClassOptionActionSummary(
                id = "investigator_talent_studied_defense",
                category = "Investigator Talent",
                name = "Studied Defense",
                action = "Choose when starting studied combat",
                effect = "Apply the +${studiedCombatBonus(level)} insight bonus to AC against the studied target instead of attack rolls; the damage bonus remains.",
            ),
            "investigator_talent_sapping_offensive" to ClassOptionActionSummary(
                id = "investigator_talent_sapping_offensive",
                category = "Investigator Talent",
                name = "Sapping Offensive",
                action = "On damage against studied target",
                effect = "The target cannot make attacks of opportunity for 1 round. Only one offensive talent applies per attack.",
            ),
            "investigator_talent_sickening_offensive" to ClassOptionActionSummary(
                id = "investigator_talent_sickening_offensive",
                category = "Investigator Talent",
                name = "Sickening Offensive",
                action = "On damage against studied target",
                effect = "The target is sickened for 1 round with no saving throw. Only one offensive talent applies per attack.",
            ),
            "investigator_talent_blinding_strike" to studiedStrikeRider("Blinding Strike", "Fort DC $strikeDc or permanently blinded; success dazzled 1d4 rounds"),
            "investigator_talent_confusing_strike" to studiedStrikeRider("Confusing Strike", "Fort DC $strikeDc or confused 1d4+1 rounds; success 1 round"),
            "investigator_talent_deafening_strike" to studiedStrikeRider("Deafening Strike", "Fort DC $strikeDc or permanently deafened; success 1 round"),
            "investigator_talent_repositioning_strike" to studiedStrikeRider("Repositioning Strike", "Free reposition maneuver without provoking"),
            "investigator_talent_stealing_strike" to studiedStrikeRider("Stealing Strike", "Free steal maneuver without provoking"),
            "investigator_talent_toppling_strike" to studiedStrikeRider("Toppling Strike", "Free trip maneuver without provoking"),
        )
        return actions.filter { it.first in talents }.map { it.second }
    }

    private fun studiedStrikeRider(name: String, effect: String) = ClassOptionActionSummary(
        id = "investigator_talent_${name.lowercase().replace(' ', '_')}",
        category = "Investigator Talent",
        name = name,
        action = "With studied strike (one rider per attack)",
        effect = effect,
    )

    /** Sheet headline numbers when studied combat is toggled on. */
    fun studiedCombatAttackBonus(level: Int, active: Boolean): Int =
        if (active) studiedCombatBonus(level) else 0

    fun studiedCombatDamageBonus(level: Int, active: Boolean): Int =
        if (active) studiedCombatBonus(level) else 0
}

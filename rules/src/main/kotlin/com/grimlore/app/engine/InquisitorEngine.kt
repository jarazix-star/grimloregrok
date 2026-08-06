package com.grimlore.app.engine

import com.grimlore.app.content.InquisitorOptions
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Inquisitor L3 core package: Judgment, Bane, Stern Gaze, Cunning Initiative, Track, Discern Lies.
 * Source: Advanced Player's Guide (2nd Printing), pp. 38-41 (verified via direct PDF extraction,
 * not from memory).
 *
 * Wired into `CharacterSheetEngine`, `DefaultRulesDatabase` (selectable options), and
 * `APGBaseClasses` preferred-judgment grant. Partial-core scope matches
 * `InvestigatorEngine`/`AlchemistEngine`: daily pools and unconditional/always-applicable numeric
 * bonuses. Situational combat-context clauses are documented rather than flattened into permanent
 * sheet modifiers.
 */
object InquisitorEngine {
    const val FEATURE_JUDGMENT = "inquisitor_judgment"
    const val FEATURE_STERN_GAZE = "inquisitor_stern_gaze"
    const val FEATURE_CUNNING_INITIATIVE = "inquisitor_cunning_initiative"
    const val FEATURE_TRACK = "inquisitor_track"
    const val FEATURE_BANE = "inquisitor_bane"
    const val FEATURE_GREATER_BANE = "inquisitor_greater_bane"
    const val FEATURE_DISCERN_LIES = "inquisitor_discern_lies"
    const val FEATURE_MONSTER_LORE = "inquisitor_monster_lore"

    const val JUDGMENT_POOL_ID = "inquisitor_judgment"
    const val BANE_POOL_ID = "inquisitor_bane"
    const val DISCERN_LIES_POOL_ID = "inquisitor_discern_lies"

    fun inquisitorLevel(character: Character): Int =
        character.levels.count { it.classId == "inquisitor" }

    /** Preferred judgment type key (destruction, justice, …) from character selections. */
    fun selectedJudgmentType(character: Character): String? =
        character.levels
            .flatMap { it.selections[InquisitorOptions.JUDGMENT_SELECTION].orEmpty().keys }
            .firstOrNull()
            ?.removePrefix("inquisitor_judgment_")
            ?.takeIf { it.isNotEmpty() && !it.startsWith("resistance_") }

    /** Preferred Resistance energy type (acid/cold/…), used only with Resistance judgment. */
    fun selectedResistanceEnergy(character: Character): String? =
        character.levels
            .flatMap { it.selections[InquisitorOptions.RESISTANCE_ENERGY_SELECTION].orEmpty().keys }
            .firstOrNull()
            ?.removePrefix("inquisitor_judgment_resistance_")
            ?.takeIf { it.isNotEmpty() }

    /** Table 2-3: 1/day at 1st, +1/day at 4th and every 3 levels thereafter (4, 7, 10, 13, 16, 19). */
    fun judgmentUsesPerDay(level: Int): Int = if (level < 1) 0 else 1 + (level - 1) / 3

    /** Second Judgment (8th) and Third Judgment (16th) let one use cover more simultaneous types. */
    fun judgmentSlotCount(level: Int): Int = when {
        level >= 16 -> 3
        level >= 8 -> 2
        level >= 1 -> 1
        else -> 0
    }

    // --- Per-judgment-type scaling (all verified against the book's exact "+1 every N levels" text) ---

    /** Destruction: +1 sacred/profane bonus on weapon damage, +1 per 3 levels. */
    fun destructionBonus(level: Int): Int = if (level < 1) 0 else 1 + (level - 1) / 3

    /** Healing: fast healing 1, +1 per 3 levels. No StatTarget models fast healing yet. */
    fun healingFastHealing(level: Int): Int = if (level < 1) 0 else 1 + (level - 1) / 3

    /** Justice: +1 sacred bonus on attack rolls, +1 per 5 levels. Doubled vs confirming crits at 10th (not modeled). */
    fun justiceAttackBonus(level: Int): Int = if (level < 1) 0 else 1 + (level - 1) / 5

    /** Piercing: +1 sacred bonus on concentration/CL-vs-SR checks, +1 per 3 levels. No StatTarget for those checks yet. */
    fun piercingBonus(level: Int): Int = if (level < 1) 0 else 1 + (level - 1) / 3

    /** Protection: +1 sacred bonus to AC, +1 per 5 levels. Doubled vs confirming crits against the inquisitor at 10th (not modeled). */
    fun protectionAcBonus(level: Int): Int = if (level < 1) 0 else 1 + (level - 1) / 5

    /** Purity: +1 sacred bonus on all saves, +1 per 5 levels. Doubled vs curse/disease/poison at 10th (not modeled). */
    fun purityBonus(level: Int): Int = if (level < 1) 0 else 1 + (level - 1) / 5

    /** Resiliency: DR 1/magic, +1 per 5 levels. */
    fun resiliencyDr(level: Int): Int = if (level < 1) 0 else 1 + (level - 1) / 5

    /**
     * At 10th level Resiliency's DR bypass upgrades from "magic" to an alignment opposite the
     * inquisitor's, chosen deterministically here: evil<->good axis takes priority when the
     * character is non-neutral on it, otherwise chaotic<->lawful; true neutral gets no upgrade
     * (matches "If she is neutral, the inquisitor does not receive this increase").
     */
    fun resiliencyDescriptor(level: Int, alignment: Alignment): String {
        if (level < 10) return "magic"
        return when (alignment) {
            Alignment.LAWFUL_GOOD, Alignment.NEUTRAL_GOOD, Alignment.CHAOTIC_GOOD -> "evil"
            Alignment.LAWFUL_EVIL, Alignment.NEUTRAL_EVIL, Alignment.CHAOTIC_EVIL -> "good"
            Alignment.LAWFUL_NEUTRAL -> "chaotic"
            Alignment.CHAOTIC_NEUTRAL -> "lawful"
            Alignment.TRUE_NEUTRAL -> "magic"
        }
    }

    /** Resistance: 2 points of one chosen energy type, +2 per 3 levels. Energy type is a player choice. */
    fun resistanceAmount(level: Int): Int = if (level < 1) 0 else 2 + 2 * ((level - 1) / 3)

    private val energyTargets: Map<String, StatTarget> = mapOf(
        "acid" to StatTarget.RESISTANCE_ACID,
        "cold" to StatTarget.RESISTANCE_COLD,
        "electricity" to StatTarget.RESISTANCE_ELECTRICITY,
        "fire" to StatTarget.RESISTANCE_FIRE,
        "sonic" to StatTarget.RESISTANCE_SONIC,
    )

    /**
     * Modifiers for one active judgment type. Destruction/Justice/Protection/Purity/Resiliency/
     * Resistance map cleanly onto existing StatTargets; Healing (fast healing) and Piercing
     * (concentration/CL-vs-SR checks) have no matching StatTarget yet and return empty - their
     * numeric value is still available via the dedicated functions above for future wiring.
     * Smiting is weapon-in-hand-dependent, not a sheet-wide modifier, and also returns empty.
     */
    fun judgmentModifiers(
        judgmentType: String,
        level: Int,
        alignment: Alignment,
        resistanceEnergyType: String? = null,
    ): List<StatModifier> = when (judgmentType) {
        "destruction" -> listOf(StatModifier(StatTarget.DAMAGE, destructionBonus(level), bonusType = BonusType.SACRED))
        "justice" -> listOf(StatModifier(StatTarget.ATTACK, justiceAttackBonus(level), bonusType = BonusType.SACRED))
        "protection" -> listOf(StatModifier(StatTarget.ARMOR_CLASS, protectionAcBonus(level), bonusType = BonusType.SACRED))
        "purity" -> listOf(
            StatModifier(StatTarget.SAVE_FORTITUDE, purityBonus(level), bonusType = BonusType.SACRED),
            StatModifier(StatTarget.SAVE_REFLEX, purityBonus(level), bonusType = BonusType.SACRED),
            StatModifier(StatTarget.SAVE_WILL, purityBonus(level), bonusType = BonusType.SACRED),
        )
        "resiliency" -> listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, resiliencyDr(level), descriptor = resiliencyDescriptor(level, alignment)))
        "resistance" -> {
            val target = resistanceEnergyType?.let { energyTargets[it] }
            if (target == null) emptyList() else listOf(StatModifier(target, resistanceAmount(level)))
        }
        else -> emptyList()
    }

    // --- Stern Gaze, Cunning Initiative, Track (2nd) ---

    /** Stern Gaze: morale bonus on Intimidate and Sense Motive equal to 1/2 level (min +1), from 1st level. */
    fun sternGazeBonus(level: Int): Int = if (level < 1) 0 else maxOf(1, level / 2)

    fun sternGazeModifiers(level: Int): List<StatModifier> {
        val bonus = sternGazeBonus(level)
        if (bonus <= 0) return emptyList()
        return listOf(
            StatModifier(StatTarget.SKILL, bonus, skillId = "intimidate", bonusType = BonusType.MORALE),
            StatModifier(StatTarget.SKILL, bonus, skillId = "sense_motive", bonusType = BonusType.MORALE),
        )
    }

    /** Cunning Initiative (2nd level): add Wisdom modifier to initiative, in addition to Dexterity. */
    fun cunningInitiativeModifier(level: Int, wisdomModifier: Int): List<StatModifier> {
        if (level < 2 || wisdomModifier == 0) return emptyList()
        return listOf(StatModifier(StatTarget.INITIATIVE, wisdomModifier, bonusType = BonusType.UNTYPED))
    }

    /**
     * Track (2nd level): half level bonus on Survival checks made to follow or identify tracks
     * specifically, not all Survival uses. No conditional scope exists for "while tracking" yet,
     * so this is exposed as a number for a future consumer rather than a blanket Survival modifier.
     */
    fun trackBonus(level: Int): Int = if (level < 2) 0 else level / 2

    // --- Bane (5th), Discern Lies (5th) ---

    /** Bane (5th level): rounds/day the ability can be active, equal to inquisitor level. Not consecutive. */
    fun baneRoundsPerDay(level: Int): Int = if (level < 5) 0 else level

    /** Bane bonus damage die: 2d6 normally, 4d6 once Greater Bane is gained at 12th. */
    fun baneDamageDie(level: Int): String = when {
        level < 5 -> ""
        level < 12 -> "2d6"
        else -> "4d6"
    }

    /** Discern Lies (5th level, Sp): rounds/day, equal to inquisitor level. Not consecutive. */
    fun discernLiesRoundsPerDay(level: Int): Int = if (level < 5) 0 else level

    // --- Monster Lore (1st): Wisdom mod added on Knowledge checks to identify creature abilities/
    // weaknesses specifically, alongside Intelligence. Situational (which Knowledge check, and only
    // for identification purposes), so exposed only as an availability flag for a future consumer. ---

    fun monsterLoreActive(level: Int): Boolean = level >= 1

    /**
     * Always-on inquisitor modifiers (Stern Gaze, Cunning Initiative) plus preferred judgment
     * **only while** [Character.inquisitorJudgmentActive] is true. Preferred type remains a
     * build-sheet pick (combat re-declare is free); the live toggle is the encounter on/off.
     */
    fun resolveModifiers(character: Character, features: Set<String>, wisdomModifier: Int): List<StatModifier> {
        val level = inquisitorLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            // Honor archetype removals: only apply when the class feature id is still present.
            if (FEATURE_STERN_GAZE in features) {
                addAll(sternGazeModifiers(level))
            }
            if (FEATURE_CUNNING_INITIATIVE in features) {
                addAll(cunningInitiativeModifier(level, wisdomModifier))
            }
            if (FEATURE_JUDGMENT in features && character.inquisitorJudgmentActive) {
                val judgment = selectedJudgmentType(character)
                if (judgment != null) {
                    addAll(
                        judgmentModifiers(
                            judgmentType = judgment,
                            level = level,
                            alignment = character.alignment,
                            resistanceEnergyType = selectedResistanceEnergy(character),
                        ),
                    )
                }
            }
        }
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Inquisitor",
    )

    fun resourcePools(character: Character, features: Set<String>): List<PoolDef> {
        val level = inquisitorLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            if (FEATURE_JUDGMENT in features) {
                add(
                    PoolDef(
                        JUDGMENT_POOL_ID, "Judgment", judgmentUsesPerDay(level),
                        "Uses restore with daily prayer or preparation. " +
                            "One use activates judgment (${judgmentSlotCount(level)} type(s) simultaneous " +
                            "from Second/Third Judgment). Preferred: " +
                            (selectedJudgmentType(character) ?: "unset") + ".",
                    ),
                )
            }
            if (FEATURE_BANE in features) {
                add(
                    PoolDef(
                        BANE_POOL_ID, "Bane", baneRoundsPerDay(level),
                        "Rounds/day = inquisitor level (not consecutive). " +
                            "Weapon gains bane vs chosen creature type (+2 enhancement, ${baneDamageDie(level)}). " +
                            if (FEATURE_GREATER_BANE in features) "Greater Bane at 12th." else "",
                    ),
                )
            }
            if (FEATURE_DISCERN_LIES in features) {
                add(
                    PoolDef(
                        DISCERN_LIES_POOL_ID, "Discern Lies", discernLiesRoundsPerDay(level),
                        "Rounds/day = inquisitor level (not consecutive). Spell-like discern lies.",
                    ),
                )
            }
        }
    }

    fun classActions(
        character: Character,
        features: Set<String>,
        wisdomModifier: Int,
    ): List<ClassOptionActionSummary> {
        val level = inquisitorLevel(character)
        if (level <= 0) return emptyList()
        val preferred = selectedJudgmentType(character)
        return buildList {
            if (FEATURE_JUDGMENT in features) {
                val slots = judgmentSlotCount(level)
                val uses = judgmentUsesPerDay(level)
                val preferNote = preferred?.let { " Preferred: $it." } ?: " Set preferred judgment on the build sheet."
                val activeNote = if (character.inquisitorJudgmentActive) {
                    " ACTIVE — preferred judgment mods are on the sheet."
                } else {
                    " Toggle Judgment on under Active Effects to apply preferred type mods."
                }
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_JUDGMENT,
                        category = "Inquisitor",
                        name = "Judgment",
                        action = if (character.inquisitorJudgmentActive) "Active (swift to start)" else "Swift",
                        resourceId = JUDGMENT_POOL_ID,
                        resourceCost = 1,
                        effect = "Activate judgment for the encounter ($slots simultaneous type(s)). " +
                            "$uses use(s)/day.$preferNote$activeNote",
                    ),
                )
            }
            if (FEATURE_STERN_GAZE in features) {
                val bonus = sternGazeBonus(level)
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_STERN_GAZE,
                        category = "Inquisitor",
                        name = "Stern Gaze",
                        action = "Passive",
                        effect = "+$bonus morale on Intimidate and Sense Motive (½ level, min +1).",
                    ),
                )
            }
            if (FEATURE_CUNNING_INITIATIVE in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_CUNNING_INITIATIVE,
                        category = "Inquisitor",
                        name = "Cunning Initiative",
                        action = "Passive",
                        effect = "Add Wisdom modifier ($wisdomModifier) to initiative in addition to Dexterity.",
                    ),
                )
            }
            if (FEATURE_TRACK in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_TRACK,
                        category = "Inquisitor",
                        name = "Track",
                        action = "Passive (tracking only)",
                        effect = "+${trackBonus(level)} on Survival checks to follow or identify tracks " +
                            "(½ inquisitor level; not all Survival uses).",
                    ),
                )
            }
            if (FEATURE_MONSTER_LORE in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_MONSTER_LORE,
                        category = "Inquisitor",
                        name = "Monster Lore",
                        action = "Passive (identify)",
                        effect = "Add Wisdom modifier in addition to Intelligence on Knowledge checks " +
                            "to identify creature abilities and weaknesses.",
                    ),
                )
            }
            if (FEATURE_BANE in features) {
                val die = baneDamageDie(level)
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_BANE,
                        category = "Inquisitor",
                        name = if (FEATURE_GREATER_BANE in features) "Greater Bane" else "Bane",
                        action = "Swift",
                        resourceId = BANE_POOL_ID,
                        resourceCost = 1,
                        damage = die,
                        effect = "Rounds/day = level (${baneRoundsPerDay(level)}). Weapon becomes bane vs " +
                            "chosen type (+2 enhancement, $die). Not consecutive rounds required.",
                    ),
                )
            }
            if (FEATURE_DISCERN_LIES in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_DISCERN_LIES,
                        category = "Inquisitor",
                        name = "Discern Lies",
                        action = "Immediate (Sp)",
                        resourceId = DISCERN_LIES_POOL_ID,
                        resourceCost = 1,
                        effect = "Rounds/day = level (${discernLiesRoundsPerDay(level)}). Not consecutive.",
                    ),
                )
            }
        }
    }
}

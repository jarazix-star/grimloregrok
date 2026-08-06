package com.grimlore.app.engine

import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Core Rulebook bard Bardic Performance numbers (6th Printing, pp. 35-38, verified via direct PDF
 * extraction, not memory).
 *
 * Partial-core scope, matching the precedent set by `InquisitorEngine.kt`/`SorcererBloodlineEngine.kt`:
 * the rounds/day pool and Inspire Courage's always-computable self/ally buff (the only performance
 * type that resolves to a flat, non-target-specific `StatModifier` while active - every other type
 * either targets a single chosen ally (Inspire Competence/Greatness/Heroics - buffing another
 * character is out of scope for this project's single-character modifier resolution, same
 * documented limitation as Bloodrager's Martyred bloodline power) or is a resource-consuming
 * action against enemies/effects (Countersong, Distraction, Fascinate, Suggestion, Dirge of Doom,
 * Frightening Tune, Mass Suggestion, Deadly Performance - needs an encounter-action resolver this
 * project doesn't have yet). Their level-scaled numbers are still exposed as pure functions so a
 * future consumer doesn't have to re-derive them from the book.
 */
object BardPerformanceEngine {

    fun bardLevel(character: Character): Int =
        character.levels.count { it.classId == "bard" }

    /** Bardic Performance: 4 + Cha mod at 1st, +2 rounds/day per level after. */
    fun roundsPerDay(level: Int, chaModifier: Int): Int =
        if (level < 1) 0 else (4 + chaModifier + 2 * (level - 1)).coerceAtLeast(0)

    /** Starting a performance: standard action below 7th, move action at 7th, swift action at 13th. */
    fun performanceStartAction(level: Int): String = when {
        level >= 13 -> "swift"
        level >= 7 -> "move"
        else -> "standard"
    }

    /** Bardic Knowledge: 1/2 class level (minimum 1) on all Knowledge checks, untrained. */
    fun bardicKnowledgeBonus(level: Int): Int = if (level < 1) 0 else maxOf(1, level / 2)

    /**
     * Bardic Knowledge applies to every Knowledge subskill, which this pure engine can't enumerate
     * (it has no access to `rules.skills`) - callers should fan `bardicKnowledgeBonus` out to every
     * `knowledge_*` skill id at integration time, the same way `sternGazeModifiers` fans out to its
     * two fixed skills.
     */
    fun bardicKnowledgeModifiers(level: Int, knowledgeSkillIds: List<String>): List<StatModifier> {
        val bonus = bardicKnowledgeBonus(level)
        if (bonus <= 0) return emptyList()
        return knowledgeSkillIds.map { StatModifier(StatTarget.SKILL, bonus, skillId = it, bonusType = BonusType.UNTYPED) }
    }

    /** Inspire Courage: +1 at 1st, +1 at 5th and every 6 levels after, capped +4 at 17th. */
    fun inspireCourageBonus(level: Int): Int = when {
        level < 1 -> 0
        level < 5 -> 1
        level < 11 -> 2
        level < 17 -> 3
        else -> 4
    }

    /**
     * Inspire Courage while active: morale bonus vs. charm/fear on saves, competence bonus on
     * attack/weapon damage. AGAINST_ENCHANTMENT approximates "charm effects" (the real scope is
     * narrower - just the charm subschool - but no charm-specific condition exists).
     */
    fun inspireCourageModifiers(level: Int): List<StatModifier> {
        val bonus = inspireCourageBonus(level)
        if (bonus <= 0) return emptyList()
        return listOf(
            StatModifier(StatTarget.SAVE_WILL, bonus, bonusType = BonusType.MORALE, condition = ModifierCondition.AGAINST_FEAR),
            StatModifier(StatTarget.SAVE_WILL, bonus, bonusType = BonusType.MORALE, condition = ModifierCondition.AGAINST_ENCHANTMENT),
            StatModifier(StatTarget.ATTACK, bonus, bonusType = BonusType.COMPETENCE),
            StatModifier(StatTarget.DAMAGE, bonus, bonusType = BonusType.COMPETENCE),
        )
    }

    /** Inspire Competence: +2 at 3rd, +1 per 4 levels beyond 3rd, ally-targeted (not self) - number only. */
    fun inspireCompetenceBonus(level: Int): Int = if (level < 3) 0 else 2 + (level - 3) / 4

    /** Fascinate: 1 target at 1st, +1 per 3 levels beyond 1st. */
    fun fascinateMaxTargets(level: Int): Int = if (level < 1) 0 else 1 + (level - 1) / 3

    /** Inspire Greatness: 1 target (self or ally) at 9th, +1 per 3 levels beyond 9th, capped 4 at 18th. */
    fun inspireGreatnessMaxTargets(level: Int): Int = if (level < 9) 0 else (1 + (level - 9) / 3).coerceAtMost(4)

    /** Inspire Heroics: 1 target at 15th, +1 per 3 levels beyond 15th. */
    fun inspireHeroicsMaxTargets(level: Int): Int = if (level < 15) 0 else 1 + (level - 15) / 3

    /** Lore Master: take 20 on a Knowledge check 1/day at 5th, +1 per 6 levels beyond 5th, capped 3 at 17th. */
    fun loreMasterUsesPerDay(level: Int): Int = if (level < 5) 0 else (1 + (level - 5) / 6).coerceAtMost(3)

    fun jackOfAllTradesUntrainedSkills(level: Int): Boolean = level >= 10
    fun jackOfAllTradesAllSkillsAreClassSkills(level: Int): Boolean = level >= 16
    fun jackOfAllTradesTakeTenAnywhere(level: Int): Boolean = level >= 19

    /** Well-Versed: +4 against bardic performance, sonic, and language-dependent effects. */
    fun wellVersedModifiers(level: Int): List<StatModifier> = if (level < 2) emptyList() else listOf(
        StatModifier(StatTarget.SAVE_FORTITUDE, 4, condition = ModifierCondition.AGAINST_BARDIC_SONIC_LANGUAGE),
        StatModifier(StatTarget.SAVE_REFLEX, 4, condition = ModifierCondition.AGAINST_BARDIC_SONIC_LANGUAGE),
        StatModifier(StatTarget.SAVE_WILL, 4, condition = ModifierCondition.AGAINST_BARDIC_SONIC_LANGUAGE),
    )

    fun performanceSaveDc(level: Int, charismaModifier: Int): Int =
        10 + level / 2 + charismaModifier

    fun classActions(
        level: Int,
        charismaModifier: Int,
        featureIds: Collection<String>,
        selectedOptionIds: Set<String>,
    ): List<ClassOptionActionSummary> = buildList {
        if ("bard_lore_master" in featureIds) add(
            ClassOptionActionSummary(
                id = "bard_lore_master",
                category = "Bard",
                name = "Lore Master",
                action = "Standard (take 20)",
                resourceId = "bard_lore_master",
                effect = "Take 10 on any ranked Knowledge check, or spend a daily use to take 20 as a standard action.",
            ),
        )
        val selected = com.grimlore.app.content.BardPerformances.performances.firstOrNull { option ->
            val minimumLevel = option.prerequisites
                .filterIsInstance<com.grimlore.app.model.Prerequisite.HasClassLevel>()
                .filter { it.classId == "bard" }
                .maxOfOrNull { it.level } ?: 1
            option.id in selectedOptionIds && level >= minimumLevel
        }
        val selectedFeatureId = selected?.id?.removePrefix("bard_performance_")?.let { "bard_$it" }
        if (
            selected != null && "bard_bardic_performance" in featureIds &&
            selectedFeatureId in featureIds
        ) {
            val fixedDc = if (selected.id in setOf(
                    "bard_performance_fascinate",
                    "bard_performance_suggestion",
                    "bard_performance_frightening_tune",
                    "bard_performance_mass_suggestion",
                    "bard_performance_deadly_performance",
                )
            ) performanceSaveDc(level, charismaModifier) else null
            val specializedEffect = when (selected.id) {
                "bard_performance_fascinate" -> "Fascinate up to ${fascinateMaxTargets(level)} creatures; each target negates the effect with a Will save."
                "bard_performance_inspire_competence" -> "One ally gains +${inspireCompetenceBonus(level)} competence on one selected skill check."
                "bard_performance_inspire_greatness" -> "Up to ${inspireGreatnessMaxTargets(level)} targets gain 2d10 temporary HP, +2 competence to attacks, and +1 competence to Fortitude saves."
                "bard_performance_inspire_heroics" -> "Up to ${inspireHeroicsMaxTargets(level)} targets gain +4 morale to saves and +4 dodge AC."
                "bard_performance_soothing_performance" -> "After 4 continuous rounds, heal each affected target 1d8+$level HP and remove fatigued, sickened, and shaken."
                "bard_performance_deadly_performance" -> "One creature within 30 feet that can see and hear for 1 full round must save or die; success leaves it staggered for 1d4 rounds. A successful save grants 24-hour immunity."
                else -> selected.description
            }
            add(
                ClassOptionActionSummary(
                    id = selected.id,
                    category = "Bardic Performance",
                    name = selected.name,
                    action = performanceStartAction(level),
                    resourceId = "bard_performance",
                    saveDc = fixedDc,
                    effect = specializedEffect,
                ),
            )
        }
    }

    /**
     * Modifiers for the actively-maintained performance type. Only "inspire_courage" resolves to a
     * flat StatModifier list - see the class doc comment for why every other type is out of scope.
     */
    fun activePerformanceModifiers(level: Int, activePerformanceType: String?): List<StatModifier> =
        when (activePerformanceType) {
            "inspire_courage" -> inspireCourageModifiers(level)
            else -> emptyList()
        }
}

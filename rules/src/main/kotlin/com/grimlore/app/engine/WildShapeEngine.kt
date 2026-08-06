package com.grimlore.app.engine

import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.Size
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.TransformationDef

/**
 * Core Rulebook druid Wild Shape (6th Printing, pp. 50-51, verified via direct PDF extraction, not
 * memory).
 *
 * Partial-core scope, matching the precedent set by `InquisitorEngine.kt`/`SorcererBloodlineEngine.kt`/
 * `BardPerformanceEngine.kt`/`WizardArcaneSchoolEngine.kt`: the resource pool (uses/day, duration)
 * and the level-gated size/type access tiers are fully verified. Animal, elemental, and plant form
 * libraries live in `Transformations.kt` and are filtered by source string ("Beast Shape" /
 * "Elemental Body" / "Plant Shape") plus the independent size tracks below.
 */
object WildShapeEngine {

    fun druidLevel(character: Character): Int =
        character.levels.count { it.classId == "druid" }

    /**
     * Table 3-7: 1/day at 4th, +1 at 6th and every 2 levels thereafter, reaching 8/day at 18th.
     * At 20th the book replaces this with "at will" rather than a 10th numeric tier - callers must
     * check [atWill] first; this still returns the last real number (8) as a sane fallback for any
     * consumer that doesn't branch on it.
     */
    fun usesPerDay(level: Int): Int = when {
        level < 4 -> 0
        level < 20 -> 1 + (level - 4) / 2
        else -> 8
    }

    fun atWill(level: Int): Boolean = level >= 20

    /** Effect lasts 1 hour per druid level, or until changed back. */
    fun durationHours(level: Int): Int = level.coerceAtLeast(0)

    /**
     * Which animal sizes are wild-shape-eligible at this level: Small/Medium at 4th (beast shape I),
     * +Large/Tiny at 6th (beast shape II), +Huge/Diminutive at 8th (beast shape III). No 5th tier
     * exists for animals - Fine and Colossal are never reachable via Wild Shape.
     */
    fun eligibleAnimalSizes(level: Int): Set<Size> = buildSet {
        if (level >= 4) {
            add(Size.SMALL)
            add(Size.MEDIUM)
        }
        if (level >= 6) {
            add(Size.LARGE)
            add(Size.TINY)
        }
        if (level >= 8) {
            add(Size.HUGE)
            add(Size.DIMINUTIVE)
        }
    }

    /** Elemental sizes unlock later and separately from animal sizes: Small at 6th, Medium at 8th, Large at 10th, Huge at 12th. */
    fun eligibleElementalSizes(level: Int): Set<Size> = buildSet {
        if (level >= 6) add(Size.SMALL)
        if (level >= 8) add(Size.MEDIUM)
        if (level >= 10) add(Size.LARGE)
        if (level >= 12) add(Size.HUGE)
    }

    /** Plant sizes: Small/Medium at 8th, Large at 10th, Huge at 12th. */
    fun eligiblePlantSizes(level: Int): Set<Size> = buildSet {
        if (level >= 8) {
            add(Size.SMALL)
            add(Size.MEDIUM)
        }
        if (level >= 10) add(Size.LARGE)
        if (level >= 12) add(Size.HUGE)
    }

    /**
     * Animal Wild Shape forms: [TransformationDef.source] contains "Beast Shape", size gated by
     * [eligibleAnimalSizes].
     */
    fun eligibleAnimalForms(level: Int, library: List<TransformationDef>): List<TransformationDef> {
        val sizes = eligibleAnimalSizes(level)
        if (sizes.isEmpty()) return emptyList()
        return library.filter {
            it.source.contains("Beast Shape") && it.targetSize != null && it.targetSize in sizes
        }
    }

    /**
     * Elemental Wild Shape forms: source contains "Elemental Body", size gated by
     * [eligibleElementalSizes] (Small 6th / Medium 8th / Large 10th / Huge 12th).
     */
    fun eligibleElementalForms(level: Int, library: List<TransformationDef>): List<TransformationDef> {
        val sizes = eligibleElementalSizes(level)
        if (sizes.isEmpty()) return emptyList()
        return library.filter {
            it.source.contains("Elemental Body") && it.targetSize != null && it.targetSize in sizes
        }
    }

    /**
     * Plant Wild Shape forms: source contains "Plant Shape", size gated by [eligiblePlantSizes]
     * (Small/Medium 8th / Large 10th / Huge 12th).
     */
    fun eligiblePlantForms(level: Int, library: List<TransformationDef>): List<TransformationDef> {
        val sizes = eligiblePlantSizes(level)
        if (sizes.isEmpty()) return emptyList()
        return library.filter {
            it.source.contains("Plant Shape") && it.targetSize != null && it.targetSize in sizes
        }
    }

    /** All Wild Shape–eligible forms (animal + elemental + plant) at this druid level. */
    fun eligibleForms(level: Int, library: List<TransformationDef>): List<TransformationDef> =
        (eligibleAnimalForms(level, library) +
            eligibleElementalForms(level, library) +
            eligiblePlantForms(level, library))
            .distinctBy { it.id }
            .sortedBy { it.name }

    /** Nature Sense (1st): +2 on Knowledge (nature) and Survival, unconditional. */
    fun natureSenseModifiers(level: Int): List<StatModifier> {
        if (level < 1) return emptyList()
        return listOf(
            StatModifier(StatTarget.SKILL, 2, skillId = "knowledge_nature", bonusType = BonusType.UNTYPED),
            StatModifier(StatTarget.SKILL, 2, skillId = "survival", bonusType = BonusType.UNTYPED),
        )
    }

    fun wildEmpathyBonus(level: Int, charismaModifier: Int): Int =
        if (level < 1) 0 else level + charismaModifier

    /** Resist Nature's Lure (4th): +4 vs fey abilities and plant-targeting magic. */
    fun resistNaturesLureBonus(level: Int): Int = if (level < 4) 0 else 4

    fun resistNaturesLureModifiers(level: Int): List<StatModifier> =
        if (level < 4) emptyList() else SavingThrow.entries.map { save ->
            StatModifier(
                target = when (save) {
                    SavingThrow.FORTITUDE -> StatTarget.SAVE_FORTITUDE
                    SavingThrow.REFLEX -> StatTarget.SAVE_REFLEX
                    SavingThrow.WILL -> StatTarget.SAVE_WILL
                },
                amount = 4,
                condition = ModifierCondition.AGAINST_FEY_OR_PLANT_MAGIC,
            )
        }

    fun venomImmunityActive(level: Int): Boolean = level >= 9
    fun thousandFacesActive(level: Int): Boolean = level >= 13
    fun timelessBodyActive(level: Int): Boolean = level >= 15

    fun classActions(
        level: Int,
        charismaModifier: Int,
        featureIds: Collection<String>,
    ): List<ClassOptionActionSummary> = buildList {
        if ("druid_wild_empathy" in featureIds) add(
            ClassOptionActionSummary(
                id = "druid_wild_empathy",
                category = "Druid",
                name = "Wild Empathy",
                action = "Usually 1 minute; within 30 ft.",
                effect = "Roll 1d20+${wildEmpathyBonus(level, charismaModifier)} to improve an animal's attitude; -4 against an Intelligence 1-2 magical beast.",
            ),
        )
        if ("druid_a_thousand_faces" in featureIds) add(
            ClassOptionActionSummary(
                id = "druid_a_thousand_faces",
                category = "Druid",
                name = "A Thousand Faces",
                action = "At will; normal form only",
                effect = "Change appearance as alter self while in normal form.",
            ),
        )
    }
}

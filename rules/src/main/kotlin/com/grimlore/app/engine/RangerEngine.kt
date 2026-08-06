package com.grimlore.app.engine

import com.grimlore.app.content.RANGER_FAVORED_TERRAIN_INCREASE_SELECTION_KEY
import com.grimlore.app.content.RANGER_FAVORED_TERRAIN_SELECTION_KEY
import com.grimlore.app.content.RangerCombatStyles
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/** Core Ranger level-scaled utility, favored terrain, and combat-style helpers. */
object RangerEngine {
    fun trackBonus(level: Int, featureIds: Collection<String>): Int =
        if ("ranger_track" in featureIds) (level / 2).coerceAtLeast(1) else 0

    fun trackModifiers(level: Int, featureIds: Collection<String>): List<StatModifier> =
        trackBonus(level, featureIds).takeIf { it > 0 }?.let { bonus ->
            listOf(
                StatModifier(
                    StatTarget.SKILL,
                    bonus,
                    skillId = "survival",
                    condition = ModifierCondition.TRACKING,
                ),
            )
        }.orEmpty()

    fun wildEmpathyBonus(level: Int, abilityScores: AbilityScores, featureIds: Collection<String>): Int =
        if ("ranger_wild_empathy" in featureIds) level + abilityScores.modifier(Ability.CHA) else 0

    fun quarryAttackBonus(featureIds: Collection<String>): Int = when {
        "ranger_improved_quarry" in featureIds -> 4
        "ranger_quarry" in featureIds -> 2
        else -> 0
    }

    fun quarryModifiers(featureIds: Collection<String>): List<StatModifier> =
        quarryAttackBonus(featureIds).takeIf { it > 0 }?.let { bonus ->
            listOf(
                StatModifier(
                    StatTarget.ATTACK,
                    bonus,
                    bonusType = BonusType.INSIGHT,
                    condition = ModifierCondition.AGAINST_QUARRY,
                ),
            )
        }.orEmpty()

    fun masterHunterDc(level: Int, abilityScores: AbilityScores, featureIds: Collection<String>): Int? =
        if ("ranger_master_hunter" in featureIds) 10 + level / 2 + abilityScores.modifier(Ability.WIS) else null

    fun classActions(
        level: Int,
        featureIds: Collection<String>,
        wisdomModifier: Int,
    ): List<ClassOptionActionSummary> = buildList {
        when {
            "ranger_improved_quarry" in featureIds -> add(
                ClassOptionActionSummary(
                    id = "ranger_improved_quarry",
                    category = "Ranger",
                    name = "Improved Quarry",
                    action = "Free",
                    effect = "Designate one visible favored-enemy creature. Against it, enable the Quarry context for +4 insight to attacks; critical threats confirm automatically. Take 20 to track it at normal speed. One quarry at a time; ending it prevents a new quarry for 24 hours, or wait 10 minutes after it is killed.",
                ),
            )
            "ranger_quarry" in featureIds -> add(
                ClassOptionActionSummary(
                    id = "ranger_quarry",
                    category = "Ranger",
                    name = "Quarry",
                    action = "Standard",
                    effect = "Designate one visible favored-enemy creature. Against it, enable the Quarry context for +2 insight to attacks; critical threats confirm automatically. Take 10 to track it at normal speed. One quarry at a time; ending it prevents a new quarry for 24 hours, or wait 1 hour after it is killed.",
                ),
            )
        }
        if ("ranger_master_hunter" in featureIds) add(
            ClassOptionActionSummary(
                id = "ranger_master_hunter",
                category = "Ranger",
                name = "Master Hunter",
                action = "Standard (single attack)",
                saveDc = 10 + level / 2 + wisdomModifier,
                effect = "Attack one favored enemy at full attack bonus. On a hit, deal damage normally and Fortitude negates death; instead you may deal nonlethal damage equal to its current HP, negated by the same save. Once/day per favored-enemy type and never more than once/24 hours against the same creature. You also track at full speed without penalty.",
            ),
        )
    }

    /**
     * Favored terrain bonuses by terrain option id (+2 at acquisition, +2 per increase).
     * Mirrors favored-enemy acquisition/increase bookkeeping.
     */
    fun favoredTerrainBonuses(character: Character): Map<String, Int> {
        val rangerLevels = character.levels.sortedBy { it.level }.filter { it.classId == "ranger" }
        val acquired = linkedSetOf<String>()
        val bonuses = linkedMapOf<String, Int>()
        rangerLevels.forEach { level ->
            level.selections[RANGER_FAVORED_TERRAIN_SELECTION_KEY]
                .orEmpty()
                .filterValues { it > 0 }
                .keys
                .forEach { terrainId ->
                    if (acquired.add(terrainId)) bonuses[terrainId] = 2
                }
            level.selections[RANGER_FAVORED_TERRAIN_INCREASE_SELECTION_KEY]
                .orEmpty()
                .filterValues { it > 0 }
                .forEach { (terrainId, count) ->
                    if (terrainId in acquired) {
                        bonuses[terrainId] = bonuses.getValue(terrainId) + (2 * count)
                    }
                }
        }
        return bonuses
    }

    /** Highest single terrain bonus (used when IN_FAVORED_TERRAIN is enabled). */
    fun activeFavoredTerrainBonus(character: Character): Int =
        favoredTerrainBonuses(character).values.maxOrNull() ?: 0

    /**
     * Initiative + geography/Perception/Stealth/Survival while [ModifierCondition.IN_FAVORED_TERRAIN]
     * is enabled. Uses the highest selected terrain package when multiple exist.
     */
    fun favoredTerrainModifiers(character: Character, featureIds: Collection<String>): List<StatModifier> {
        if (featureIds.none { it.startsWith("ranger_favored_terrain") }) return emptyList()
        val bonus = activeFavoredTerrainBonus(character)
        if (bonus <= 0) return emptyList()
        return listOf(
            StatModifier(StatTarget.INITIATIVE, bonus, condition = ModifierCondition.IN_FAVORED_TERRAIN),
            StatModifier(StatTarget.SKILL, bonus, skillId = "knowledge_geography", condition = ModifierCondition.IN_FAVORED_TERRAIN),
            StatModifier(StatTarget.SKILL, bonus, skillId = "perception", condition = ModifierCondition.IN_FAVORED_TERRAIN),
            StatModifier(StatTarget.SKILL, bonus, skillId = "stealth", condition = ModifierCondition.IN_FAVORED_TERRAIN),
            StatModifier(StatTarget.SKILL, bonus, skillId = "survival", condition = ModifierCondition.IN_FAVORED_TERRAIN),
        )
    }

    fun selectedCombatStyleId(character: Character): String? =
        character.levels
            .flatMap { it.selections[RangerCombatStyles.STYLE_SELECTION].orEmpty().keys }
            .firstOrNull()

    fun selectedCombatStyleKey(character: Character): String? =
        selectedCombatStyleId(character)?.removePrefix("ranger_combat_style_")
}

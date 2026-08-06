package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.Character
import com.grimlore.app.model.CustomSkillCategory
import com.grimlore.app.model.CustomSkillDefinition
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.SkillDef
import com.grimlore.app.model.SkillId

/** Pathfinder Unchained's fixed background-skill list. */
private val coreBackgroundSkillIds = setOf(
    "appraise",
    "craft",
    "craft_ritual",
    "handle_animal",
    "knowledge_engineering",
    "knowledge_geography",
    "knowledge_history",
    "knowledge_nobility",
    "linguistics",
    "perform",
    "profession",
    "profession_sailor",
    "ritual_lore",
    "sleight_of_hand",
)

fun CustomSkillDefinition.toSkillDef(): SkillDef {
    val subject = specialization.trim()
    val categoryLabel = category.name.lowercase().replaceFirstChar(Char::uppercase)
    val ability = when (category) {
        CustomSkillCategory.PROFESSION -> Ability.WIS
        else -> Ability.INT
    }
    val trainedOnly = category == CustomSkillCategory.KNOWLEDGE ||
        category == CustomSkillCategory.PROFESSION || category == CustomSkillCategory.LORE
    val description = when (category) {
        CustomSkillCategory.KNOWLEDGE -> "Recall information about $subject. This is a custom Knowledge specialization approved by the GM."
        CustomSkillCategory.CRAFT -> "Create, assess, and repair $subject; this specialization uses the Craft rules."
        CustomSkillCategory.PROFESSION -> "Practice and earn income from $subject; this specialization uses the Profession rules."
        CustomSkillCategory.LORE -> "Recall narrow, specialized information about $subject. Lore is always a class skill under Background Skills."
        CustomSkillCategory.ARTISTRY -> "Create enduring artistic work in $subject; this specialization uses the Artistry rules."
    }
    return SkillDef(
        id = id,
        name = "$categoryLabel ($subject)",
        keyAbility = ability,
        trainedOnly = trainedOnly,
        description = description,
    )
}

fun allSkillDefinitions(character: Character, rules: RulesDatabase): Map<SkillId, SkillDef> =
    rules.skills + character.customSkills.associate { it.id to it.toSkillDef() }

fun isBackgroundSkill(skillId: SkillId, character: Character): Boolean {
    if (skillId in coreBackgroundSkillIds) return true
    val custom = character.customSkills.firstOrNull { it.id == skillId } ?: return false
    return when (custom.category) {
        CustomSkillCategory.KNOWLEDGE -> custom.knowledgeIsBackground
        CustomSkillCategory.CRAFT,
        CustomSkillCategory.PROFESSION,
        CustomSkillCategory.LORE,
        CustomSkillCategory.ARTISTRY,
        -> true
    }
}

fun customSkillBaseId(skill: CustomSkillDefinition): SkillId? = when (skill.category) {
    CustomSkillCategory.CRAFT -> "craft"
    CustomSkillCategory.PROFESSION -> "profession"
    CustomSkillCategory.ARTISTRY -> null
    CustomSkillCategory.KNOWLEDGE,
    CustomSkillCategory.LORE,
    -> null
}

/**
 * Converts an established character into the Background Skills variant without changing totals.
 * Up to the new two-rank pool at each level is moved off regular spending, exactly refunding those
 * regular ranks. Disabling performs the reverse operation, preserving every purchased rank.
 */
fun setBackgroundSkillsEnabled(
    character: Character,
    enabled: Boolean,
): Character {
    if (character.backgroundSkillsEnabled == enabled) return character
    val updatedLevels = character.levels.map { level ->
        if (enabled) {
            var capacity = 2
            val regular = level.skillRanks.toMutableMap()
            val background = level.backgroundSkillRanks.toMutableMap()
            regular.entries
                .filter { (skillId, ranks) -> ranks > 0 && isBackgroundSkill(skillId, character) }
                .sortedBy { it.key }
                .forEach { (skillId, ranks) ->
                    if (capacity <= 0) return@forEach
                    val moved = minOf(ranks, capacity)
                    regular[skillId] = ranks - moved
                    if (regular[skillId] == 0) regular.remove(skillId)
                    background[skillId] = (background[skillId] ?: 0) + moved
                    capacity -= moved
                }
            level.copy(skillRanks = regular, backgroundSkillRanks = background)
        } else {
            val regular = level.skillRanks.toMutableMap()
            level.backgroundSkillRanks.forEach { (skillId, ranks) ->
                regular[skillId] = (regular[skillId] ?: 0) + ranks
            }
            level.copy(skillRanks = regular, backgroundSkillRanks = emptyMap())
        }
    }
    return character.copy(backgroundSkillsEnabled = enabled, levels = updatedLevels)
}

fun customSkillOptionId(skillId: SkillId): String = "feat_skill_$skillId"

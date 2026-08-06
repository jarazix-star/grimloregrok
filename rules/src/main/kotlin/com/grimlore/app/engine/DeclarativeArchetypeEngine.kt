package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.ArchetypeMechanicsDef
import com.grimlore.app.model.ArchetypeValueFormula
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterSheet
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.StatModifier

/** Generic, script-free consumer for reviewed archetype mechanic declarations. */
object DeclarativeArchetypeEngine {
    data class SelectedMechanics(
        val classLevel: Int,
        val definition: ArchetypeMechanicsDef,
    )

    fun selected(character: Character, rules: RulesDatabase): List<SelectedMechanics> =
        character.levels.groupBy { it.classId }.flatMap { (_, levels) ->
            val classLevel = levels.size
            levels.minBy { it.level }.archetypeIds.mapNotNull { archetypeId ->
                rules.archetypeMechanics[archetypeId]?.let { SelectedMechanics(classLevel, it) }
            }
        }

    fun resolveValue(
        formula: ArchetypeValueFormula,
        classLevel: Int,
        abilityModifier: (Ability) -> Int = { 0 },
    ): Int {
        val steps = if (formula.levelsPerStep <= 0) {
            0
        } else {
            (classLevel - formula.levelOffset).coerceAtLeast(0) / formula.levelsPerStep
        }
        var value = formula.base + steps * formula.perStep
        formula.abilityModifier?.let { value += abilityModifier(it) }
        formula.minimum?.let { value = value.coerceAtLeast(it) }
        formula.maximum?.let { value = value.coerceAtMost(it) }
        return value
    }

    fun resolveModifiers(
        definition: ArchetypeMechanicsDef,
        classLevel: Int,
        abilityModifier: (Ability) -> Int = { 0 },
    ): List<StatModifier> =
        definition.modifiers.filter { classLevel >= it.minimumLevel }.map { rule ->
                StatModifier(
                    target = rule.target,
                    amount = resolveValue(
                        rule.amount,
                        classLevel,
                        abilityModifier = abilityModifier,
                    ),
                    skillId = rule.skillId,
                    bonusType = rule.bonusType,
                    condition = rule.condition,
                    descriptor = rule.descriptor,
                )
            }

    fun modifiers(character: Character, rules: RulesDatabase): List<StatModifier> =
        selected(character, rules).flatMap { selected ->
            resolveModifiers(selected.definition, selected.classLevel, character.baseAbilityScores::modifier)
        }

    fun grantedFeatIds(character: Character, rules: RulesDatabase): Set<String> =
        selected(character, rules).flatMap { selected ->
            selected.definition.grantedFeats
                .filter { selected.classLevel >= it.minimumLevel }
                .flatMap { it.ids }
        }.toSet()

    fun grantedEffectIds(character: Character, rules: RulesDatabase): Set<String> =
        selected(character, rules).flatMap { selected ->
            selected.definition.grantedEffects
                .filter { selected.classLevel >= it.minimumLevel }
                .flatMap { it.ids }
        }.toSet()

    fun resourceDefinitions(
        character: Character,
        sheet: CharacterSheet,
        rules: RulesDatabase,
    ): List<TrackedResourceDefinition> = selected(character, rules).flatMap { selected ->
        selected.definition.resources.filter { selected.classLevel >= it.minimumLevel }.mapNotNull { rule ->
            val maximum = resolveValue(rule.maximum, selected.classLevel) { ability ->
                Math.floorDiv(sheet.abilityScores[ability] - 10, 2)
            }
            if (maximum <= 0) return@mapNotNull null
            TrackedResourceDefinition(
                id = resourceId(selected.definition.archetypeId, rule.id),
                name = rule.name,
                maximum = maximum,
                recovery = rule.recovery,
                recoveryText = rule.recoveryText,
                source = rules.archetypes[selected.definition.archetypeId]?.name
                    ?: selected.definition.archetypeId,
            )
        }
    }

    fun actions(character: Character, rules: RulesDatabase): List<ClassOptionActionSummary> =
        selected(character, rules).flatMap { selected ->
            val archetypeName = rules.archetypes[selected.definition.archetypeId]?.name
                ?: selected.definition.archetypeId
            selected.definition.actions.filter { selected.classLevel >= it.minimumLevel }.map { rule ->
                ClassOptionActionSummary(
                    id = "archetype:${selected.definition.archetypeId}:${rule.id}",
                    category = "Archetype: $archetypeName",
                    name = rule.name,
                    action = rule.action,
                    resourceId = rule.resourceId?.let { resourceId(selected.definition.archetypeId, it) },
                    resourceCost = rule.resourceCost,
                    effect = rule.effect,
                )
            }
        }

    private fun resourceId(archetypeId: String, localId: String): String =
        "archetype:$archetypeId:$localId"
}

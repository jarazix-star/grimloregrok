package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.ArchetypeActionRule
import com.grimlore.app.model.ArchetypeDef
import com.grimlore.app.model.ArchetypeLevelGrant
import com.grimlore.app.model.ArchetypeMechanicsDef
import com.grimlore.app.model.ArchetypeModifierRule
import com.grimlore.app.model.ArchetypeResourceRule
import com.grimlore.app.model.ArchetypeValueFormula
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.StatTarget
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DeclarativeArchetypeEngineTest {
    private val baseRules = defaultRulesDatabase()
    private val archetype = ArchetypeDef("fighter_declarative_test", "fighter", "Declarative Test")
    private val effectId = baseRules.effects.keys.first()
    private val mechanics = ArchetypeMechanicsDef(
        archetypeId = archetype.id,
        modifiers = listOf(
            ArchetypeModifierRule(
                minimumLevel = 2,
                target = StatTarget.SAVE_WILL,
                amount = ArchetypeValueFormula(base = 1, levelOffset = 2, levelsPerStep = 4, perStep = 1),
            ),
            ArchetypeModifierRule(
                minimumLevel = 5,
                target = StatTarget.COMBAT_MANEUVER_DEFENSE,
                amount = ArchetypeValueFormula(base = 2),
                condition = ModifierCondition.AGAINST_TRIP,
            ),
        ),
        resources = listOf(
            ArchetypeResourceRule(
                id = "focus",
                name = "Archetype Focus",
                minimumLevel = 3,
                maximum = ArchetypeValueFormula(base = 3, abilityModifier = Ability.CHA, minimum = 1),
            ),
        ),
        actions = listOf(
            ArchetypeActionRule(
                id = "focused_strike",
                name = "Focused Strike",
                minimumLevel = 5,
                action = "Swift",
                effect = "Apply the reviewed archetype strike rider.",
                resourceId = "focus",
            ),
        ),
        grantedFeats = listOf(ArchetypeLevelGrant(4, setOf("toughness"))),
        grantedEffects = listOf(ArchetypeLevelGrant(6, setOf(effectId))),
        provenance = "Synthetic regression fixture",
    )
    private val rules = baseRules.copy(
        archetypes = baseRules.archetypes + (archetype.id to archetype),
        archetypeMechanics = baseRules.archetypeMechanics + (archetype.id to mechanics),
    )

    private fun character(withArchetype: Boolean = true) = Character(
        id = "declarative-archetype-test",
        name = "Declarative Archetype Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { if (it == Ability.CHA) 14 else 10 }),
        levels = (1..6).map { level ->
            CharacterLevel(
                level = level,
                classId = "fighter",
                archetypeIds = if (withArchetype && level == 1) setOf(archetype.id) else emptySet(),
            )
        },
    )

    @Test
    fun `formula supports level steps ability modifiers and bounds`() {
        assertEquals(2, DeclarativeArchetypeEngine.resolveValue(
            ArchetypeValueFormula(base = 1, levelOffset = 2, levelsPerStep = 4, perStep = 1),
            classLevel = 6,
        ))
        assertEquals(5, DeclarativeArchetypeEngine.resolveValue(
            ArchetypeValueFormula(base = 3, abilityModifier = Ability.CHA, minimum = 1),
            classLevel = 6,
        ) { 2 })
        assertEquals(4, DeclarativeArchetypeEngine.resolveValue(
            ArchetypeValueFormula(base = 10, maximum = 4),
            classLevel = 20,
        ))
    }

    @Test
    fun `selected declaration feeds sheet modifiers feats effects actions and resources`() {
        val baseline = computeCharacterSheet(character(withArchetype = false), rules)
        val sheet = computeCharacterSheet(character(), rules)

        assertEquals(baseline.savingThrows.getValue(SavingThrow.WILL) + 2,
            sheet.savingThrows.getValue(SavingThrow.WILL))
        assertTrue("toughness" in sheet.feats)
        assertTrue(effectId in sheet.availableEffectIds)

        val action = sheet.classOptionActions.single { it.id.endsWith("focused_strike") }
        assertEquals("archetype:${archetype.id}:focus", action.resourceId)
        val resource = computeTrackedResourceDefinitions(character(), sheet, rules)
            .single { it.id == action.resourceId }
        assertEquals(5, resource.maximum)
        assertEquals(
            auditMechanicalCoverage(baseRules).getValue("archetypes").explicit + 1,
            auditMechanicalCoverage(rules).getValue("archetypes").explicit,
        )
    }

    @Test
    fun `level gates keep higher mechanics off lower level characters`() {
        val low = character().copy(levels = character().levels.take(2))
        val sheet = computeCharacterSheet(low, rules)

        assertTrue(sheet.classOptionActions.none { it.id.endsWith("focused_strike") })
        assertTrue("toughness" !in sheet.feats)
        assertTrue(effectId !in sheet.availableEffectIds)
        assertTrue(computeTrackedResourceDefinitions(low, sheet, rules).none { it.id.contains(archetype.id) })
    }
}

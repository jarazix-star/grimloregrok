package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.TrackedResourceState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ResourceTrackingTest {
    private fun character(
        classId: String,
        level: Int,
        scores: AbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
    ): Character = Character(
        id = "resource-test",
        name = "Tracker",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = scores,
        levels = (1..level).map { CharacterLevel(it, classId) },
    )

    @Test
    fun `barbarian rage is formula backed and archetype aware`() {
        val build = character("barbarian", 5, AbilityScores(Ability.entries.associateWith { if (it == Ability.CON) 16 else 10 }))
        val sheet = computeCharacterSheet(build, defaultRulesDatabase())
        val rage = resolveTrackedResources(build, sheet).single { it.definition.id == "barbarian_rage" }
        assertEquals(15, rage.definition.maximum)
        assertEquals(15, rage.current)
    }

    @Test
    fun `arcanist reservoir restores below maximum`() {
        val build = character("arcanist", 8)
        val sheet = computeCharacterSheet(build, defaultRulesDatabase())
        val reservoir = resolveTrackedResources(build, sheet).single { it.definition.id == "arcanist_reservoir" }
        assertEquals(11, reservoir.definition.maximum)
        assertEquals(7, reservoir.definition.restoredTo)
    }

    @Test
    fun `persisted current and custom counters resolve`() {
        val base = character("fighter", 1)
        val build = base.copy(trackedResources = mapOf(
            "custom:hex" to TrackedResourceState(
                current = 1,
                customName = "Healing Hex",
                customMaximum = 3,
                customRecoveryText = "Restores after daily preparation.",
            ),
        ))
        val resolved = resolveTrackedResources(build, computeCharacterSheet(build, defaultRulesDatabase()))
        assertTrue(resolved.any { it.definition.name == "Healing Hex" && it.current == 1 })
    }

    @Test
    fun `unambiguous selected domain power becomes a tracker`() {
        val scores = AbilityScores(Ability.entries.associateWith { if (it == Ability.WIS) 16 else 10 })
        val base = character("cleric", 1, scores)
        val build = base.copy(levels = base.levels.map { level ->
            level.copy(selections = mapOf("cleric_domain" to mapOf("domain_air" to 1)))
        })
        val rules = defaultRulesDatabase()
        val resources = resolveTrackedResources(build, computeCharacterSheet(build, rules), rules)
        val domain = resources.single { it.definition.id == "domain:domain_air" }
        assertEquals(6, domain.definition.maximum)
        assertEquals("Air power", domain.definition.name)
    }
}

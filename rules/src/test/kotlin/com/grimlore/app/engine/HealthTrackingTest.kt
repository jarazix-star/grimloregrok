package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import org.junit.Assert.assertEquals
import org.junit.Test

class HealthTrackingTest {
    @Test
    fun `manual maximum hit point adjustment is included in the calculated sheet`() {
        val character = Character(
            id = "health-test",
            name = "Health Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            raceAbilityChoices = listOf(Ability.CON),
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(CharacterLevel(level = 1, classId = "fighter")),
            hitPointAdjustment = 7,
        )

        val rules = defaultRulesDatabase()
        val base = computeCharacterSheet(character.copy(hitPointAdjustment = 0), rules)
        val sheet = computeCharacterSheet(character, rules)

        assertEquals(base.hitPoints + 7, sheet.hitPoints)
    }

    @Test
    fun `maximum hit points never fall below one after a negative adjustment`() {
        val character = Character(
            id = "health-floor-test",
            name = "Health Floor Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            raceAbilityChoices = listOf(Ability.CON),
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(CharacterLevel(level = 1, classId = "fighter")),
            hitPointAdjustment = -100,
        )

        assertEquals(1, computeCharacterSheet(character, defaultRulesDatabase()).hitPoints)
    }
}

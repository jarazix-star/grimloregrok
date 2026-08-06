package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import org.junit.Assert.assertEquals
import org.junit.Test

class CoreClericMechanicsTest {
    private val rules = defaultRulesDatabase()

    private fun cleric(level: Int, archetypeId: String? = null) = Character(
        id = "cleric-$level",
        name = "Core Cleric Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            Ability.entries.associateWith { if (it == Ability.CHA) 16 else 12 },
        ),
        levels = (1..level).map { classLevel ->
            CharacterLevel(
                classLevel,
                "cleric",
                archetypeIds = if (classLevel == 1 && archetypeId != null) setOf(archetypeId) else emptySet(),
            )
        },
    )

    @Test
    fun `channel energy scales uses dice and save dc`() {
        val first = computeCharacterSheet(cleric(1), rules)
        val twentieth = computeCharacterSheet(cleric(20), rules)

        assertEquals(6, first.clericChannelEnergyUsesPerDay)
        assertEquals(1, first.clericChannelEnergyDice)
        assertEquals(13, first.clericChannelEnergyDc)
        assertEquals(6, twentieth.clericChannelEnergyUsesPerDay)
        assertEquals(10, twentieth.clericChannelEnergyDice)
        assertEquals(23, twentieth.clericChannelEnergyDc)
    }

    @Test
    fun `archetype replacement suppresses channel energy numbers`() {
        val avatar = computeCharacterSheet(cleric(20, "cleric_avatar"), rules)
        assertEquals(0, avatar.clericChannelEnergyUsesPerDay)
        assertEquals(0, avatar.clericChannelEnergyDice)
        assertEquals(0, avatar.clericChannelEnergyDc)
    }
}

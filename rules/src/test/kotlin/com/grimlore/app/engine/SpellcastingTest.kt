package com.grimlore.app.engine

import com.grimlore.app.content.CoreClasses
import com.grimlore.app.content.CoreFeats
import com.grimlore.app.content.CoreItems
import com.grimlore.app.content.CoreRaces
import com.grimlore.app.content.CoreSkills
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.RulesDatabase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class SpellcastingTest {

    private val rules = RulesDatabase(
        classes = CoreClasses.all.associateBy { it.id },
        archetypes = emptyMap(),
        classFeatures = emptyMap(),
        feats = CoreFeats.all.associateBy { it.id },
        spells = emptyMap(),
        races = CoreRaces.all.associateBy { it.id },
        skills = CoreSkills.all.associateBy { it.id },
        items = CoreItems.all.associateBy { it.id },
        mythicPaths = emptyMap(),
        mythicPowers = emptyMap(),
    )

    private fun wizardWith(intScore: Int, levelCount: Int) = Character(
        id = "spell-test",
        name = "Spell Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            mapOf(
                Ability.STR to 10, Ability.DEX to 10, Ability.CON to 10,
                Ability.INT to intScore, Ability.WIS to 10, Ability.CHA to 10,
            ),
        ),
        levels = (1..levelCount).map { CharacterLevel(level = it, classId = "wizard") },
    )

    @Test
    fun `high spellcasting ability grants bonus spells at qualifying levels`() {
        val sheet = computeCharacterSheet(wizardWith(intScore = 16, levelCount = 3), rules)

        assertEquals(4, sheet.spellsPerDayByLevel.getValue(0))
        assertEquals(3, sheet.spellsPerDayByLevel.getValue(1))
        assertEquals(2, sheet.spellsPerDayByLevel.getValue(2))
        assertEquals(3, sheet.casterLevel)
    }

    @Test
    fun `average ability score grants no bonus spells`() {
        val sheet = computeCharacterSheet(wizardWith(intScore = 10, levelCount = 1), rules)

        assertEquals(3, sheet.spellsPerDayByLevel.getValue(0))
        assertEquals(1, sheet.spellsPerDayByLevel.getValue(1))
    }

    @Test
    fun `bonus spells never appear at a spell level not yet reachable`() {
        val sheet = computeCharacterSheet(wizardWith(intScore = 20, levelCount = 1), rules)

        assertFalse(sheet.spellsPerDayByLevel.containsKey(2))
    }

    @Test
    fun `non-caster classes contribute nothing to caster level`() {
        val character = Character(
            id = "non-caster-level",
            name = "Non Caster",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(
                mapOf(
                    Ability.STR to 14, Ability.DEX to 10, Ability.CON to 10,
                    Ability.INT to 10, Ability.WIS to 10, Ability.CHA to 10,
                ),
            ),
            levels = listOf(
                CharacterLevel(level = 1, classId = "fighter"),
                CharacterLevel(level = 2, classId = "fighter"),
            ),
        )

        val sheet = computeCharacterSheet(character, rules)

        assertEquals(0, sheet.casterLevel)
        assertEquals(emptyMap<Int, Int>(), sheet.spellsPerDayByLevel)
    }
}

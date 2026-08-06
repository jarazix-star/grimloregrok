package com.grimlore.app.engine

import com.grimlore.app.content.CombatTraits
import com.grimlore.app.content.CoreClasses
import com.grimlore.app.content.CoreRaces
import com.grimlore.app.content.CoreSkills
import com.grimlore.app.content.FaithTraits
import com.grimlore.app.content.RaceTraits
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.SavingThrow
import org.junit.Assert.assertEquals
import org.junit.Test

class TraitsTest {

    private val rules = RulesDatabase(
        classes = CoreClasses.all.associateBy { it.id },
        archetypes = emptyMap(),
        classFeatures = emptyMap(),
        feats = emptyMap(),
        spells = emptyMap(),
        races = CoreRaces.all.associateBy { it.id },
        skills = CoreSkills.all.associateBy { it.id },
        items = emptyMap(),
        mythicPaths = emptyMap(),
        mythicPowers = emptyMap(),
        traits = (CombatTraits.all + FaithTraits.all + RaceTraits.all).associateBy { it.id },
    )

    private fun baseCharacter(selectedTraits: Set<String> = emptySet()) = Character(
        id = "test",
        name = "Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            mapOf(
                Ability.STR to 14, Ability.DEX to 12, Ability.CON to 14,
                Ability.INT to 10, Ability.WIS to 10, Ability.CHA to 10,
            ),
        ),
        levels = listOf(CharacterLevel(level = 1, classId = "fighter")),
        selectedTraits = selectedTraits,
    )

    @Test
    fun `traits are permanently active, unlike toggled effects`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val withReactionary = computeCharacterSheet(baseCharacter(setOf("combat_reactionary")), rules)

        assertEquals(baseline.initiative + 2, withReactionary.initiative)
    }

    @Test
    fun `deft dodger and indomitable faith add trait bonuses to their saves`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(setOf("combat_deft_dodger", "faith_indomitable_faith")),
            rules,
        )

        assertEquals(baseline.savingThrows.getValue(SavingThrow.REFLEX) + 1, sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(baseline.savingThrows.getValue(SavingThrow.WILL) + 1, sheet.savingThrows.getValue(SavingThrow.WILL))
    }

    @Test
    fun `skill-targeted trait modifiers only affect the matching skill`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(baseCharacter(setOf("faith_caretaker")), rules)

        assertEquals(baseline.skills.getValue("heal").total + 1, sheet.skills.getValue("heal").total)
        assertEquals(baseline.skills.getValue("survival").total, sheet.skills.getValue("survival").total)
    }

    @Test
    fun `unselected traits contribute nothing`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(baseCharacter(setOf("combat_absolute_loyalty")), rules)

        assertEquals(baseline.initiative, sheet.initiative)
        assertEquals(baseline.savingThrows, sheet.savingThrows)
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.WitchMissingSpells
import com.grimlore.app.content.WitchSpellList
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.ArchetypeDef
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.SpellcastingState
import com.grimlore.app.model.levelForCastingClass
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WitchSpellListTest {
    private val rules = defaultRulesDatabase()

    private fun witch(archetypeId: String? = null) = Character(
        id = "witch-list-test",
        name = "Witch",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 14 }),
        levels = listOf(
            CharacterLevel(
                level = 1,
                classId = "witch",
                archetypeIds = if (archetypeId == null) emptySet() else setOf(archetypeId),
            ),
        ),
        spellcasting = mapOf("witch" to SpellcastingState(knownSpells = setOf("spark"))),
    )

    @Test
    fun `generated Witch list is complete and registered`() {
        assertEquals(658, WitchSpellList.levels.size)
        assertEquals(136, WitchMissingSpells.all.size)
        assertEquals(WitchSpellList.levels.keys, rules.classes.getValue("witch").spellList)
        assertTrue(WitchSpellList.levels.keys.minus(rules.spells.keys).isEmpty())
        assertEquals(0, rules.spells.getValue("spark").levelForCastingClass("witch"))
        val polarMidnight = rules.spells.getValue("polar_midnight")
        assertEquals(9, polarMidnight.levelForCastingClass("witch"))
        assertTrue("cold" in polarMidnight.descriptors)
        assertTrue("darkness" in polarMidnight.descriptors)
        assertFalse("selected_ice_blast_life_leech" in WitchSpellList.levels)
    }

    @Test
    fun `Witch cantrip replacement removes level zero slots and stale selections`() {
        val archetypeId = "test_witch_without_cantrips"
        val testRules = rules.copy(
            archetypes = rules.archetypes + (archetypeId to ArchetypeDef(
                id = archetypeId,
                classId = "witch",
                name = "No Witch cantrips test",
                removesFeaturesEverywhere = setOf("witch_cantrips"),
            )),
        )
        val casting = computeCharacterSheet(witch(archetypeId), testRules)
            .spellcastingByClass.getValue("witch")

        assertFalse(0 in casting.slotsPerDay)
        assertFalse("spark" in casting.knownSpells)
    }
}

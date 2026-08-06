package com.grimlore.app.engine

import com.grimlore.app.content.AntipaladinMissingSpells
import com.grimlore.app.content.AntipaladinSpellList
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.levelForCastingClass
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AntipaladinSpellListTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `generated Antipaladin list is complete and registered`() {
        assertEquals(138, AntipaladinSpellList.levels.size)
        assertEquals(3, AntipaladinMissingSpells.all.size)
        assertEquals(AntipaladinSpellList.levels.keys, rules.classes.getValue("antipaladin").spellList)
        assertTrue(AntipaladinSpellList.levels.keys.minus(rules.spells.keys).isEmpty())
    }

    @Test
    fun `generated Antipaladin spells retain levels and metadata`() {
        val crime = rules.spells.getValue("crime_of_opportunity")
        assertEquals(1, crime.levelForCastingClass("antipaladin"))
        assertEquals("Close", crime.range)

        val sword = rules.spells.getValue("unholy_sword")
        assertEquals(4, sword.levelForCastingClass("antipaladin"))
        assertEquals("Touch", sword.range)
    }
}

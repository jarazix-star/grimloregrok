package com.grimlore.app.engine

import com.grimlore.app.content.ClericMissingSpells
import com.grimlore.app.content.ClericSpellList
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.levelForCastingClass
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ClericSpellListTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `generated Cleric list is complete and inherited by Oracle and Warpriest`() {
        assertEquals(559, ClericSpellList.levels.size)
        assertEquals(32, ClericMissingSpells.all.size)
        assertEquals(ClericSpellList.levels.keys, rules.classes.getValue("cleric").spellList)
        assertEquals(ClericSpellList.levels.keys, rules.classes.getValue("oracle").spellList)
        assertEquals(ClericSpellList.levels.keys, rules.classes.getValue("warpriest").spellList)
        assertTrue(ClericSpellList.levels.keys.minus(rules.spells.keys).isEmpty())
        assertFalse("selected_heal_word" in ClericSpellList.levels)
        assertFalse("burst_positive_energy" in ClericSpellList.levels)
    }

    @Test
    fun `generated divine spells retain levels and metadata`() {
        val communalAirWalk = rules.spells.getValue("air_walk_communal")
        assertEquals(5, communalAirWalk.levelForCastingClass("cleric"))
        assertEquals(5, communalAirWalk.levelForCastingClass("oracle"))
        assertEquals(5, communalAirWalk.levelForCastingClass("warpriest"))
        assertEquals("Touch", communalAirWalk.range)

        val blessing = rules.spells.getValue("blessing_of_courage_and_life")
        assertEquals(2, blessing.levelForCastingClass("cleric"))
        assertEquals("1 minute/level (see below)", blessing.duration)
        assertTrue(computeSpellDice(blessing, 10).any { it.expression == "1d8" })
    }
}

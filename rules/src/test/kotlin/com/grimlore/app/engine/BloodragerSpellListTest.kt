package com.grimlore.app.engine

import com.grimlore.app.content.BloodragerMissingSpells
import com.grimlore.app.content.BloodragerSpellList
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.levelForCastingClass
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BloodragerSpellListTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `generated Bloodrager list is complete and registered`() {
        assertEquals(234, BloodragerSpellList.levelsBySpellId.size)
        assertEquals(10, BloodragerMissingSpells.all.size)
        assertEquals(BloodragerSpellList.spellIds, rules.classes.getValue("bloodrager").spellList)
        assertTrue(BloodragerSpellList.spellIds.minus(rules.spells.keys).isEmpty())
        assertFalse("haste_bloodrager_redundant" in BloodragerSpellList.spellIds)
        assertFalse("river_of_wind_br" in BloodragerSpellList.spellIds)
    }

    @Test
    fun `generated Bloodrager spells retain levels and metadata`() {
        val windyEscape = rules.spells.getValue("windy_escape")
        assertEquals(1, windyEscape.levelForCastingClass("bloodrager"))
        assertEquals("1 immediate action", windyEscape.castingTime)

        val ragingRubble = rules.spells.getValue("raging_rubble")
        assertEquals(3, ragingRubble.levelForCastingClass("bloodrager"))
        assertEquals("Close", ragingRubble.range)
    }
}

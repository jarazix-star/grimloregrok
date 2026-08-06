package com.grimlore.app.engine

import com.grimlore.app.content.ShamanMissingSpells
import com.grimlore.app.content.ShamanSpellList
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.levelForCastingClass
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ShamanSpellListTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `generated Shaman list is complete and registered`() {
        assertEquals(421, ShamanSpellList.levels.size)
        assertEquals(5, ShamanMissingSpells.all.size)
        assertEquals(ShamanSpellList.levels.keys, rules.classes.getValue("shaman").spellList)
        assertTrue(ShamanSpellList.levels.keys.minus(rules.spells.keys).isEmpty())
        assertFalse("selected_spirit_word" in ShamanSpellList.levels)
    }

    @Test
    fun `generated Shaman spells retain levels and metadata`() {
        val font = rules.spells.getValue("font_of_spirit_magic")
        assertEquals(3, font.levelForCastingClass("shaman"))
        assertEquals("30 Ft.", font.range)

        val blade = rules.spells.getValue("spirit_bound_blade")
        assertEquals(4, blade.levelForCastingClass("shaman"))
        assertEquals("Touch", blade.range)
    }
}

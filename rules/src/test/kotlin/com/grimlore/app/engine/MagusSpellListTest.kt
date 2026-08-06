package com.grimlore.app.engine

import com.grimlore.app.content.MagusMissingSpells
import com.grimlore.app.content.MagusSpellList
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.levelForCastingClass
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MagusSpellListTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `generated Magus list is complete and excludes conditional Hexcrafter additions`() {
        assertEquals(284, MagusSpellList.levels.size)
        assertEquals(2, MagusMissingSpells.all.size)
        assertEquals(MagusSpellList.levels.keys, rules.classes.getValue("magus").spellList)
        assertTrue(MagusSpellList.levels.keys.minus(rules.spells.keys).isEmpty())
        assertFalse("hexcrafter_spell_bestow_curse" in MagusSpellList.levels)
        assertFalse("hexcrafter_spell_brand" in MagusSpellList.levels)
    }

    @Test
    fun `generated Magus spells retain class levels and metadata`() {
        val etherealFists = rules.spells.getValue("ethereal_fists")
        assertEquals(4, etherealFists.levelForCastingClass("magus"))
        assertEquals("Personal", etherealFists.range)

        val tacticalAdaptation = rules.spells.getValue("tactical_adaptation")
        assertEquals(3, tacticalAdaptation.levelForCastingClass("magus"))
        assertEquals("1 standard action", tacticalAdaptation.castingTime)
    }
}

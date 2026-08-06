package com.grimlore.app.engine

import com.grimlore.app.content.NatureMissingSpells
import com.grimlore.app.content.NatureSpellLists
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.levelForCastingClass
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NatureSpellListTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `generated Druid and Ranger lists are complete and Hunter inherits their union`() {
        assertEquals(452, NatureSpellLists.druidLevels.size)
        assertEquals(219, NatureSpellLists.rangerLevels.size)
        assertEquals(72, NatureMissingSpells.all.size)
        assertEquals(NatureSpellLists.druidLevels.keys, rules.classes.getValue("druid").spellList)
        assertEquals(NatureSpellLists.rangerLevels.keys, rules.classes.getValue("ranger").spellList)
        assertEquals(
            NatureSpellLists.druidLevels.keys + NatureSpellLists.rangerLevels.keys,
            rules.classes.getValue("hunter").spellList,
        )
        assertTrue(NatureSpellLists.druidLevels.keys.minus(rules.spells.keys).isEmpty())
        assertTrue(NatureSpellLists.rangerLevels.keys.minus(rules.spells.keys).isEmpty())
        assertFalse("selected_nature_word" in NatureSpellLists.druidLevels)
    }

    @Test
    fun `nature spell levels propagate to Hunter using the lower parent level`() {
        val strongJaw = rules.spells.getValue("strong_jaw")
        assertEquals(4, strongJaw.levelForCastingClass("druid"))
        assertEquals(3, strongJaw.levelForCastingClass("ranger"))
        assertEquals(3, strongJaw.levelForCastingClass("hunter"))

        val thornJavelin = rules.spells.getValue("thorn_javelin")
        assertEquals(1, thornJavelin.levelForCastingClass("druid"))
        assertEquals("0 Ft.", thornJavelin.range)
    }
}

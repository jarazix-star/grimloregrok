package com.grimlore.app.engine

import com.grimlore.app.content.AlchemistMissingSpells
import com.grimlore.app.content.AlchemistSpellList
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.levelForCastingClass
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AlchemistSpellListTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `generated Alchemist formula list is complete and inherited by Investigator`() {
        assertEquals(248, AlchemistSpellList.levelsBySpellId.size)
        assertEquals(16, AlchemistMissingSpells.all.size)
        assertEquals(AlchemistSpellList.spellIds, rules.classes.getValue("alchemist").spellList)
        assertEquals(AlchemistSpellList.spellIds, rules.classes.getValue("investigator").spellList)
        assertTrue(AlchemistSpellList.spellIds.minus(rules.spells.keys).isEmpty())
        assertTrue(AlchemistSpellList.spellIds.all { rules.spells.getValue(it).levelForCastingClass("investigator") != null })
    }

    @Test
    fun `generated formulae retain levels and metadata`() {
        val allocation = rules.spells.getValue("alchemical_allocation")
        assertEquals(2, allocation.levelForCastingClass("alchemist"))
        assertEquals(2, allocation.levelForCastingClass("investigator"))
        assertEquals("Personal", allocation.range)

        val mutagenicTouch = rules.spells.getValue("mutagenic_touch")
        assertEquals(4, mutagenicTouch.levelForCastingClass("alchemist"))
        assertEquals("Touch", mutagenicTouch.range)
    }
}

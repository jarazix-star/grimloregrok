package com.grimlore.app.engine

import com.grimlore.app.content.ArcaneMissingSpells
import com.grimlore.app.content.ArcaneSpellLists
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.levelForCastingClass
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ArcaneSpellListTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `generated Sorcerer and Wizard lists are complete and registered`() {
        assertEquals(1090, ArcaneSpellLists.sorcererLevels.size)
        assertEquals(1093, ArcaneSpellLists.wizardLevels.size)
        assertEquals(79, ArcaneMissingSpells.all.size)
        assertEquals(ArcaneSpellLists.sorcererLevels.keys, rules.classes.getValue("sorcerer").spellList)
        assertEquals(ArcaneSpellLists.wizardLevels.keys, rules.classes.getValue("wizard").spellList)
        assertTrue(ArcaneSpellLists.sorcererLevels.keys.minus(rules.spells.keys).isEmpty())
        assertTrue(ArcaneSpellLists.wizardLevels.keys.minus(rules.spells.keys).isEmpty())
        assertFalse("selected_ice_blast_life_leech" in ArcaneSpellLists.sorcererLevels)
        assertFalse("burst_fire_blast" in ArcaneSpellLists.wizardLevels)
    }

    @Test
    fun `generated arcane spells retain levels metadata and scalable dice`() {
        val acidicSpray = rules.spells.getValue("acidic_spray")
        assertEquals(5, acidicSpray.levelForCastingClass("sorcerer"))
        assertEquals(5, acidicSpray.levelForCastingClass("wizard"))
        assertEquals("60 ft.", acidicSpray.range)
        assertTrue("acid" in acidicSpray.descriptors)
        assertTrue(computeSpellDice(acidicSpray, 10).any { it.expression == "10d6" })

        val coldIceStrike = rules.spells.getValue("cold_ice_strike")
        assertEquals(6, coldIceStrike.levelForCastingClass("wizard"))
        assertEquals("1 swift action", coldIceStrike.castingTime)
        assertTrue(computeSpellDice(coldIceStrike, 15).any { it.expression == "15d6" })
    }
}

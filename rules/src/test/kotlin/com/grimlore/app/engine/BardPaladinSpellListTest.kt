package com.grimlore.app.engine

import com.grimlore.app.content.BardPaladinMissingSpells
import com.grimlore.app.content.BardPaladinSpellLists
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.levelForCastingClass
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BardPaladinSpellListTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `generated Bard and Paladin lists are complete and Skald inherits Bard`() {
        assertEquals(488, BardPaladinSpellLists.bardLevels.size)
        assertEquals(171, BardPaladinSpellLists.paladinLevels.size)
        assertEquals(65, BardPaladinMissingSpells.all.size)
        assertEquals(BardPaladinSpellLists.bardLevels.keys, rules.classes.getValue("bard").spellList)
        assertEquals(BardPaladinSpellLists.bardLevels.keys, rules.classes.getValue("skald").spellList)
        assertEquals(BardPaladinSpellLists.paladinLevels.keys, rules.classes.getValue("paladin").spellList)
        assertTrue(BardPaladinSpellLists.bardLevels.keys.minus(rules.spells.keys).isEmpty())
        assertTrue(BardPaladinSpellLists.paladinLevels.keys.minus(rules.spells.keys).isEmpty())
        assertFalse("selected_sound_word" in BardPaladinSpellLists.bardLevels)
    }

    @Test
    fun `generated Bard and Paladin spells retain class levels and metadata`() {
        val allegro = rules.spells.getValue("allegro")
        assertEquals(2, allegro.levelForCastingClass("bard"))
        assertEquals(2, allegro.levelForCastingClass("skald"))
        assertEquals("1 standard action", allegro.castingTime)

        val challengeEvil = rules.spells.getValue("challenge_evil")
        assertEquals(1, challengeEvil.levelForCastingClass("paladin"))
        assertEquals("Close", challengeEvil.range)
    }
}

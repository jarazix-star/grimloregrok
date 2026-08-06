package com.grimlore.app.engine

import com.grimlore.app.content.MythicSpellParityBaseSpells
import com.grimlore.app.content.MythicSpellParityGaps
import com.grimlore.app.content.defaultRulesDatabase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SpellCatalogParityTest {
    @Test
    fun `every mythic spell has an ordinary base and official selector gaps are paired`() {
        val rules = defaultRulesDatabase()

        assertEquals(41, MythicSpellParityBaseSpells.all.size)
        assertEquals(84, MythicSpellParityGaps.all.size)
        assertTrue(rules.mythicSpells.keys.all(rules.spells::containsKey))
        assertTrue(MythicSpellParityBaseSpells.all.all { it.id in rules.mythicSpells })
        assertFalse("form_of_the_dragon_iv" in rules.spells)
        assertFalse("form_of_the_dragon_iv" in rules.mythicSpells)
    }
}

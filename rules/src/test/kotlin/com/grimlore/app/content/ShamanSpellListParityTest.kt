package com.grimlore.app.content

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ShamanSpellListParityTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `every verified supplement entry resolves to the published shaman level`() {
        val missing = HybridSpellLists.shamanSupplementLevels.keys - rules.spells.keys
        assertTrue("Missing underlying Shaman spell definitions: $missing", missing.isEmpty())

        HybridSpellLists.shamanSupplementLevels.forEach { (spellId, expectedLevel) ->
            assertEquals(
                "$spellId Shaman level",
                expectedLevel,
                rules.spells.getValue(spellId).levelsByClass["shaman"],
            )
        }
    }

    @Test
    fun `supplement audit closes all forty one previously missing shaman tags`() {
        assertEquals(41, HybridSpellLists.shamanSupplementLevels.size)
        assertTrue(rules.spells.values.count { "shaman" in it.levelsByClass } >= 300)
    }
}

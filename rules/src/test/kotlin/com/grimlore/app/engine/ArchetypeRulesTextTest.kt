package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ArchetypeRulesTextTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `every imported archetype has complete retained rules text`() {
        // Was 1813; +2 for Drowned Channeler and Quintessentialist, real Spiritualist archetypes
        // added 2026-08-05 after being found missing entirely during the source-parity audit. See
        // CLAUDE_SPIRITUALIST_REMAINING_SOURCE_PACKET_2026-08-05.md.
        assertEquals(1815, rules.archetypes.size)
        assertEquals(rules.archetypes.keys, rules.archetypeRulesText.keys)
        assertTrue(rules.archetypeRulesText.values.all { it.rulesText.isNotBlank() })
        assertTrue(rules.archetypeRulesText.values.all { it.sourceUrl.startsWith("https://") })
        assertTrue(rules.archetypeRulesText.values.all { it.contentHash.matches(Regex("[0-9a-f]{64}")) })
        assertEquals(0, rules.archetypeRulesText.values.sumOf { it.rulesText.count { char -> char == '\uFFFD' } })
    }

    @Test
    fun `rules text contains the feature headings discarded by the first import`() {
        val dancingBlade = rules.archetypeRulesText.getValue("fighter_dancing_blade")
        assertTrue(dancingBlade.headings.any { it.contains("Dancer", ignoreCase = true) })
        assertTrue(dancingBlade.rulesText.contains("Dancer's Finesse", ignoreCase = true) ||
            dancingBlade.rulesText.contains("Dancer’s Finesse", ignoreCase = true))
        assertTrue(dancingBlade.rulesText.contains("replaces", ignoreCase = true))
    }
}

package com.grimlore.app.content

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentToolsAndSkillKitsTest {

    @Test
    fun `every entry has a unique ue_tool_-prefixed id`() {
        val ids = UltimateEquipmentToolsAndSkillKits.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_tool_") })
    }

    @Test
    fun `spot-checked prices and weights match the source table`() {
        val byId = UltimateEquipmentToolsAndSkillKits.all.associateBy { it.id }
        assertEquals(200.0, byId.getValue("ue_tool_forgers_kit").cost, 0.0)
        assertEquals(6.0, byId.getValue("ue_tool_forgers_kit").weight, 0.0)
        assertEquals(0.8, byId.getValue("ue_tool_balancing_pole").cost, 0.0)
    }

    @Test
    fun `Anvil is excluded rather than shipped with a range weight`() {
        assertTrue(UltimateEquipmentToolsAndSkillKits.all.none { it.name.equals("Anvil", ignoreCase = true) })
    }

    @Test
    fun `reprints of Core items are not duplicated, including reordered-name matches`() {
        val names = UltimateEquipmentToolsAndSkillKits.all.map { it.name.lowercase() }
        assertTrue("disguise kit" !in names)
        assertTrue("healer's kit" !in names)
        // Caught only by word-set + price/weight cross-check, not exact name matching.
        assertTrue("masterwork tool" !in names)
        assertTrue("merchant's scale" !in names)
        assertTrue("spellbook" !in names)
    }

    @Test
    fun `wired into the assembled database alongside Core and other Ultimate Equipment items`() {
        val rules = defaultRulesDatabase()
        assertEquals("Abacus", rules.items.getValue("ue_tool_abacus").name)
    }
}

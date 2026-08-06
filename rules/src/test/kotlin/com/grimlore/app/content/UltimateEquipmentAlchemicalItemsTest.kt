package com.grimlore.app.content

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentAlchemicalItemsTest {

    @Test
    fun `every entry has a unique ue_alch_-prefixed id`() {
        val ids = UltimateEquipmentAlchemicalItems.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_alch_") })
    }

    @Test
    fun `spot-checked prices and weights strip the trailing Craft DC correctly`() {
        val byId = UltimateEquipmentAlchemicalItems.all.associateBy { it.id }
        assertEquals(5.0, byId.getValue("ue_alch_alchemical_grease").cost, 0.0)
        assertEquals(1.0, byId.getValue("ue_alch_alchemical_grease").weight, 0.0)
        assertEquals(1.0, byId.getValue("ue_alch_alchemists_kindness").cost, 0.0)
        assertEquals(0.0, byId.getValue("ue_alch_alchemists_kindness").weight, 0.0)
    }

    @Test
    fun `Antitoxin is excluded as a Core reprint`() {
        val names = UltimateEquipmentAlchemicalItems.all.map { it.name.lowercase() }
        assertTrue("antitoxin" !in names)
    }

    @Test
    fun `wired into the assembled database`() {
        val rules = defaultRulesDatabase()
        assertEquals("Bladeguard", rules.items.getValue("ue_alch_bladeguard").name)
    }
}

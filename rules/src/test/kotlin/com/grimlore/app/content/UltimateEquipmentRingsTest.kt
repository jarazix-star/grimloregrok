package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentRingsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, RING category, and ring slot`() {
        val ids = UltimateEquipmentRings.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentRings.all.all { it.category == MagicItemCategory.RING })
        assertTrue(UltimateEquipmentRings.all.all { it.slot == "ring" })
    }

    @Test
    fun `thirty-four new rings, all 34 Core Table 4-1 reprints excluded`() {
        assertEquals(34, UltimateEquipmentRings.all.size)
        val names = UltimateEquipmentRings.all.map { it.name.lowercase() }
        // Sample of the exact Core reprints skipped.
        assertTrue("ring of protection" !in names)
        assertTrue("ring of invisibility" !in names)
        assertTrue("ring of spell storing" !in names)
        assertTrue("ring of wizardry" !in names)
        assertTrue("ring of energy resistance" !in names)
        assertTrue("ring of elemental command" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentRings.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `tiered rings are priced at their cheapest tier with other tiers noted in the description`() {
        val byId = UltimateEquipmentRings.all.associateBy { it.id }

        val innerFortitude = byId.getValue("ue_ring_of_inner_fortitude")
        assertEquals(18000.0, innerFortitude.price, 0.0)
        assertTrue(innerFortitude.description.contains("42,000 gp"))
        assertTrue(innerFortitude.description.contains("66,000 gp"))

        val revelation = byId.getValue("ue_ring_of_revelation")
        assertEquals(10000.0, revelation.price, 0.0)
        assertTrue(revelation.description.contains("16,000 gp"))
        assertTrue(revelation.description.contains("24,000 gp"))
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentRings.all.associateBy { it.id }

        val ringOfReturn = byId.getValue("ue_ring_of_return")
        assertEquals(33600.0, ringOfReturn.price, 0.0)
        assertEquals(7, ringOfReturn.casterLevel)

        val spiritualistRings = byId.getValue("ue_spiritualist_rings")
        assertEquals(70000.0, spiritualistRings.price, 0.0)
        assertEquals(12, spiritualistRings.casterLevel)
        assertTrue(spiritualistRings.description.contains("ghost touch"))
    }

    @Test
    fun `database is wired with the full rings list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentRings.all))
    }
}

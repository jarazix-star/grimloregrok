package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentNeckItemsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, WONDROUS category, and neck slot`() {
        val ids = UltimateEquipmentNeckItems.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentNeckItems.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentNeckItems.all.all { it.slot == "neck" })
    }

    @Test
    fun `thirty-two new neck items, all 14 Core Table 5-10 reprints excluded`() {
        assertEquals(32, UltimateEquipmentNeckItems.all.size)
        val names = UltimateEquipmentNeckItems.all.map { it.name.lowercase() }
        assertTrue("amulet of mighty fists" !in names)
        assertTrue("amulet of natural armor" !in names)
        assertTrue("amulet of the planes" !in names)
        assertTrue("amulet of proof against detection and location" !in names)
        assertTrue("brooch of shielding" !in names)
        assertTrue("hand of glory" !in names)
        assertTrue("hand of the mage" !in names)
        assertTrue("medallion of thoughts" !in names)
        assertTrue("necklace of adaptation" !in names)
        assertTrue("necklace of fireballs" !in names)
        assertTrue("periapt of health" !in names)
        assertTrue("periapt of proof against poison" !in names)
        assertTrue("periapt of wound closure" !in names)
        assertTrue("scarab of protection" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentNeckItems.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `tiered amulet of bullet protection is priced at its cheapest tier with bonusEquivalent set`() {
        val bulletProtection = UltimateEquipmentNeckItems.all.first { it.id == "ue_amulet_of_bullet_protection" }
        assertEquals(1500.0, bulletProtection.price, 0.0)
        assertEquals(1, bulletProtection.bonusEquivalent)
        assertTrue(bulletProtection.description.contains("37,500 gp"))
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentNeckItems.all.associateBy { it.id }

        val netted = byId.getValue("ue_necklace_of_netted_stars")
        assertEquals(42000.0, netted.price, 0.0)
        assertEquals(12, netted.casterLevel)

        val dragonfoe = byId.getValue("ue_dragonfoe_amulet")
        assertEquals(20000.0, dragonfoe.price, 0.0)
        assertTrue(dragonfoe.description.contains("evasion"))
    }

    @Test
    fun `database is wired with the full neck items list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentNeckItems.all))
    }
}

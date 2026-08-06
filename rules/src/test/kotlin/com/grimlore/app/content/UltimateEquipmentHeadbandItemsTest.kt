package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentHeadbandItemsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, WONDROUS category, and headband slot`() {
        val ids = UltimateEquipmentHeadbandItems.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentHeadbandItems.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentHeadbandItems.all.all { it.slot == "headband" })
    }

    @Test
    fun `twenty-four new headband items, all 8 Core Table 5-9 reprints excluded`() {
        assertEquals(24, UltimateEquipmentHeadbandItems.all.size)
        val names = UltimateEquipmentHeadbandItems.all.map { it.name.lowercase() }
        assertTrue("headband of alluring charisma" !in names)
        assertTrue("headband of inspired wisdom" !in names)
        assertTrue("headband of mental prowess" !in names)
        assertTrue("headband of mental superiority" !in names)
        assertTrue("headband of vast intelligence" !in names)
        assertTrue("phylactery of faithfulness" !in names)
        assertTrue("phylactery of negative channeling" !in names)
        assertTrue("phylactery of positive channeling" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentHeadbandItems.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `tiered headbands are priced at their cheapest tier with bonusEquivalent set`() {
        val byId = UltimateEquipmentHeadbandItems.all.associateBy { it.id }

        val aerialAgility = byId.getValue("ue_headband_of_aerial_agility")
        assertEquals(4500.0, aerialAgility.price, 0.0)
        assertEquals(2, aerialAgility.bonusEquivalent)
        assertTrue(aerialAgility.description.contains("81,000 gp"))

        val shifters = byId.getValue("ue_shifters_headband")
        assertEquals(4500.0, shifters.price, 0.0)
        assertEquals(2, shifters.bonusEquivalent)
        assertTrue(shifters.description.contains("39,000 gp"))
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentHeadbandItems.all.associateBy { it.id }

        val soulboundEye = byId.getValue("ue_soulbound_eye")
        assertEquals(30000.0, soulboundEye.price, 0.0)
        assertEquals(16, soulboundEye.casterLevel)
        assertTrue(soulboundEye.description.contains("cursed item"))

        val headbandOfKnucklebones = byId.getValue("ue_headband_of_knucklebones")
        assertEquals(27500.0, headbandOfKnucklebones.price, 0.0)
    }

    @Test
    fun `database is wired with the full headband items list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentHeadbandItems.all))
    }
}

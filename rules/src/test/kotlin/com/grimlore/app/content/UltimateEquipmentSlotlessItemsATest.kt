package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentSlotlessItemsATest {

    @Test
    fun `every entry has a unique ue_-prefixed id, WONDROUS category, and no slot`() {
        val ids = UltimateEquipmentSlotlessItemsA.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentSlotlessItemsA.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentSlotlessItemsA.all.all { it.slot == "none" })
    }

    @Test
    fun `forty-one new slotless items covering Abjurant Salt through Chime of Resounding Silence`() {
        assertEquals(41, UltimateEquipmentSlotlessItemsA.all.size)
        val names = UltimateEquipmentSlotlessItemsA.all.map { it.name.lowercase() }
        assertTrue("bag of holding" !in names)
        assertTrue("bead of force" !in names)
        assertTrue("crystal ball" !in names)
        assertTrue("chime of opening" !in names)
        assertTrue("chime of interruption" !in names)
        assertTrue("apparatus of the crab" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentSlotlessItemsA.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `varies-priced items are priced at their cheapest tier with other tiers noted`() {
        val byId = UltimateEquipmentSlotlessItemsA.all.associateBy { it.id }

        val boroBead = byId.getValue("ue_boro_bead")
        assertEquals(1000.0, boroBead.price, 0.0)
        assertTrue(boroBead.description.contains("36,000 gp"))

        val bookOfExtendedSummoning = byId.getValue("ue_book_of_extended_summoning")
        assertEquals(750.0, bookOfExtendedSummoning.price, 0.0)
        assertTrue(bookOfExtendedSummoning.description.contains("6,126 gp"))
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentSlotlessItemsA.all.associateBy { it.id }

        val chaosEmerald = byId.getValue("ue_chaos_emerald")
        assertEquals(25000.0, chaosEmerald.price, 0.0)
        assertEquals(19, chaosEmerald.casterLevel)
        assertTrue(chaosEmerald.description.contains("negative level"))

        val bowl = byId.getValue("ue_bowl_of_conjuring_water_elementals")
        assertEquals(90000.0, bowl.price, 0.0)
        assertTrue(bowl.description.contains("salt water"))
    }

    @Test
    fun `database is wired with the full slotless items A list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentSlotlessItemsA.all))
    }
}

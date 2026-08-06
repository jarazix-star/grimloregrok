package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentChestItemsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, WONDROUS category, and chest slot`() {
        val ids = UltimateEquipmentChestItems.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentChestItems.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentChestItems.all.all { it.slot == "chest" })
    }

    @Test
    fun `twenty-five new chest items, all 3 Core Table 5-4 reprints excluded`() {
        assertEquals(25, UltimateEquipmentChestItems.all.size)
        val names = UltimateEquipmentChestItems.all.map { it.name.lowercase() }
        assertTrue("mantle of faith" !in names)
        assertTrue("mantle of spell resistance" !in names)
        assertTrue("vest of escape" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentChestItems.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentChestItems.all.associateBy { it.id }

        val poisonersGreater = byId.getValue("ue_poisoners_jacket_greater")
        assertEquals(58000.0, poisonersGreater.price, 0.0)
        assertEquals(15, poisonersGreater.casterLevel)
        assertTrue(poisonersGreater.description.contains("4,000 gp"))

        val mercifulBaldric = byId.getValue("ue_merciful_baldric")
        assertEquals(60000.0, mercifulBaldric.price, 0.0)
        assertEquals("Craft Wondrous Item, Extra Mercy, remove disease, remove curse, creator must be lawful good", mercifulBaldric.prerequisites)

        val bandages = byId.getValue("ue_bandages_of_rapid_recovery")
        assertEquals(200.0, bandages.price, 0.0)
        assertEquals(1, bandages.casterLevel)
    }

    @Test
    fun `database is wired with the full chest items list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentChestItems.all))
    }
}

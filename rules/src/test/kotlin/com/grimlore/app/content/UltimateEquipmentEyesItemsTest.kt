package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentEyesItemsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, WONDROUS category, and eyes slot`() {
        val ids = UltimateEquipmentEyesItems.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentEyesItems.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentEyesItems.all.all { it.slot == "eyes" })
    }

    @Test
    fun `twenty-six new eyes items, all 5 Core Table 5-5 reprints excluded`() {
        assertEquals(26, UltimateEquipmentEyesItems.all.size)
        val names = UltimateEquipmentEyesItems.all.map { it.name.lowercase() }
        assertTrue("eyes of charming" !in names)
        assertTrue("eyes of doom" !in names)
        assertTrue("eyes of the eagle" !in names)
        assertTrue("goggles of minute seeing" !in names)
        assertTrue("goggles of night" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentEyesItems.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentEyesItems.all.associateBy { it.id }

        val truesight = byId.getValue("ue_truesight_goggles")
        assertEquals(184800.0, truesight.price, 0.0)
        assertEquals(11, truesight.casterLevel)

        val sniperGreater = byId.getValue("ue_sniper_goggles_greater")
        assertEquals(50000.0, sniperGreater.price, 0.0)
        assertTrue(sniperGreater.description.contains("any range"))

        val deathwatchEyes = byId.getValue("ue_deathwatch_eyes")
        assertEquals(2000.0, deathwatchEyes.price, 0.0)
        assertEquals(1, deathwatchEyes.casterLevel)
    }

    @Test
    fun `database is wired with the full eyes items list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentEyesItems.all))
    }
}

package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentHandsItemsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, WONDROUS category, and hands slot`() {
        val ids = UltimateEquipmentHandsItems.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentHandsItems.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentHandsItems.all.all { it.slot == "hands" })
    }

    @Test
    fun `thirty-one new hands items, all 4 Core Table 5-7 reprints excluded`() {
        assertEquals(31, UltimateEquipmentHandsItems.all.size)
        val names = UltimateEquipmentHandsItems.all.map { it.name.lowercase() }
        assertTrue("gauntlet of rust" !in names)
        assertTrue("glove of storing" !in names)
        assertTrue("gloves of arrow snaring" !in names)
        assertTrue("gloves of swimming and climbing" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentHandsItems.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentHandsItems.all.associateBy { it.id }

        val weaponmaster = byId.getValue("ue_gauntlets_of_the_weaponmaster")
        assertEquals(110000.0, weaponmaster.price, 0.0)
        assertEquals(10, weaponmaster.casterLevel)
        assertTrue(weaponmaster.description.contains("greater heroism"))

        val talonsOfLeng = byId.getValue("ue_talons_of_leng")
        assertEquals(67000.0, talonsOfLeng.price, 0.0)
        assertEquals(
            "Craft Magic Arms and Armor, Craft Wondrous Item, greater magic fang, insanity",
            talonsOfLeng.prerequisites,
        )

        val assistingGloves = byId.getValue("ue_assisting_gloves")
        assertEquals(180.0, assistingGloves.price, 0.0)
        assertEquals(1, assistingGloves.casterLevel)
    }

    @Test
    fun `database is wired with the full hands items list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentHandsItems.all))
    }
}

package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentSlotlessItemsBTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, WONDROUS category, and no slot`() {
        val ids = UltimateEquipmentSlotlessItemsB.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentSlotlessItemsB.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentSlotlessItemsB.all.all { it.slot == "none" })
    }

    @Test
    fun `thirty-five new slotless items covering Clamor Box through Horn of Battle Clarity`() {
        assertEquals(35, UltimateEquipmentSlotlessItemsB.all.size)
        val names = UltimateEquipmentSlotlessItemsB.all.map { it.name.lowercase() }
        assertTrue("crystal ball" !in names)
        assertTrue("golem manual" !in names)
        assertTrue("figurine of wondrous power" !in names)
        assertTrue("handy haversack" !in names)
        assertTrue("harp of charming" !in names)
        assertTrue("horn of blasting" !in names)
        assertTrue("horn of blasting, greater" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentSlotlessItemsB.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `Goblin Fire Drum priced at cheapest tier with the greater tier noted`() {
        val drum = UltimateEquipmentSlotlessItemsB.all.single { it.id == "ue_goblin_fire_drum" }
        assertEquals(2000.0, drum.price, 0.0)
        assertTrue(drum.description.contains("4,500 gp"))
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentSlotlessItemsB.all.associateBy { it.id }

        val hornOfAntagonism = byId.getValue("ue_horn_of_antagonism")
        assertEquals(20000.0, hornOfAntagonism.price, 0.0)
        assertEquals(3, hornOfAntagonism.casterLevel)
        assertTrue(hornOfAntagonism.description.contains("daze"))

        val drinkingHorn = byId.getValue("ue_drinking_horn_of_bottomless_valor")
        assertEquals(24000.0, drinkingHorn.price, 0.0)
        assertTrue(drinkingHorn.description.contains("enlarge person"))
    }

    @Test
    fun `database is wired with the full slotless items B list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentSlotlessItemsB.all))
    }
}

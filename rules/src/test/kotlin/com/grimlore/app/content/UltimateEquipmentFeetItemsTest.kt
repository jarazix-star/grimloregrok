package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentFeetItemsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, WONDROUS category, and feet slot`() {
        val ids = UltimateEquipmentFeetItems.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentFeetItems.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentFeetItems.all.all { it.slot == "feet" })
    }

    @Test
    fun `thirty-one new feet items, all 9 Core Table 5-6 reprints excluded`() {
        assertEquals(31, UltimateEquipmentFeetItems.all.size)
        val names = UltimateEquipmentFeetItems.all.map { it.name.lowercase() }
        assertTrue("boots of elvenkind" !in names)
        assertTrue("boots of levitation" !in names)
        assertTrue("boots of speed" !in names)
        assertTrue("boots of striding and springing" !in names)
        assertTrue("boots of teleportation" !in names)
        assertTrue("boots of the winterlands" !in names)
        assertTrue("horseshoes of a zephyr" !in names)
        assertTrue("horseshoes of speed" !in names)
        assertTrue("slippers of spider climbing" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentFeetItems.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `tiered horseshoes are priced at their cheapest tier with other tiers noted in the description`() {
        val horseshoes = UltimateEquipmentFeetItems.all.first { it.id == "ue_horseshoes_of_crushing_blows" }
        assertEquals(4000.0, horseshoes.price, 0.0)
        assertEquals(1, horseshoes.bonusEquivalent)
        assertTrue(horseshoes.description.contains("100,000 gp"))
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentFeetItems.all.associateBy { it.id }

        val slippersOfTheTriton = byId.getValue("ue_slippers_of_the_triton")
        assertEquals(56000.0, slippersOfTheTriton.price, 0.0)
        assertEquals(7, slippersOfTheTriton.casterLevel)

        val getawayBoots = byId.getValue("ue_getaway_boots")
        assertEquals(30000.0, getawayBoots.price, 0.0)
        assertEquals(11, getawayBoots.casterLevel)
    }

    @Test
    fun `database is wired with the full feet items list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentFeetItems.all))
    }
}

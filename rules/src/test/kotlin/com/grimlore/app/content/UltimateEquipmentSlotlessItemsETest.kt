package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentSlotlessItemsETest {

    @Test
    fun `every entry has a unique ue_-prefixed id, WONDROUS category, and no slot`() {
        val ids = UltimateEquipmentSlotlessItemsE.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentSlotlessItemsE.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentSlotlessItemsE.all.all { it.slot == "none" })
    }

    @Test
    fun `twenty new slotless items covering Soul Soap through Word Bottle, completing Chapter 5`() {
        assertEquals(20, UltimateEquipmentSlotlessItemsE.all.size)
        val names = UltimateEquipmentSlotlessItemsE.all.map { it.name.lowercase() }
        assertTrue("stone of good luck (luckstone)" !in names)
        assertTrue("sovereign glue" !in names)
        assertTrue("stone salve" !in names)
        assertTrue("sustaining spoon" !in names)
        assertTrue("strand of prayer beads" !in names)
        assertTrue("tome of clear thought" !in names)
        assertTrue("universal solvent" !in names)
        assertTrue("well of many worlds" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentSlotlessItemsE.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `varies-priced items are priced at their cheapest tier with other tiers noted`() {
        val byId = UltimateEquipmentSlotlessItemsE.all.associateBy { it.id }

        val stoneHorse = byId.getValue("ue_stone_horse")
        assertEquals(10000.0, stoneHorse.price, 0.0)
        assertTrue(stoneHorse.description.contains("14,800 gp"))

        val vaporizer = byId.getValue("ue_volatile_vaporizer")
        assertEquals(2200.0, vaporizer.price, 0.0)
        assertTrue(vaporizer.description.contains("3,800 gp"))
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentSlotlessItemsE.all.associateBy { it.id }

        val shackle = byId.getValue("ue_summoning_shackle")
        assertEquals(5000.0, shackle.price, 0.0)
        assertEquals(11, shackle.casterLevel)
        assertTrue(shackle.description.contains("Extend Spell"))

        val bottle = byId.getValue("ue_word_bottle")
        assertEquals(1500.0, bottle.price, 0.0)
        assertTrue(bottle.description.contains("splash weapon"))
    }

    @Test
    fun `database is wired with the full slotless items E list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentSlotlessItemsE.all))
    }
}

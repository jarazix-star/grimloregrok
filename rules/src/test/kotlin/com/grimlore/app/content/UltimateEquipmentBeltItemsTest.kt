package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentBeltItemsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, WONDROUS category, and belt slot`() {
        val ids = UltimateEquipmentBeltItems.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentBeltItems.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentBeltItems.all.all { it.slot == "belt" })
    }

    @Test
    fun `thirty-two new belt items - Core reprints and sidebar-hidden Core duplicates excluded`() {
        assertEquals(32, UltimateEquipmentBeltItems.all.size)
        val names = UltimateEquipmentBeltItems.all.map { it.name.lowercase() }
        assertTrue("belt of dwarvenkind" !in names)
        assertTrue("belt of giant strength" !in names)
        assertTrue("belt of physical perfection" !in names)
        // These two were only found glued into other items' text by an inset sidebar table
        // (never their own header) but are already Core reprints too.
        assertTrue("belt of incredible dexterity" !in names)
        assertTrue("belt of physical might" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentBeltItems.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentBeltItems.all.associateBy { it.id }

        val hurlingGreater = byId.getValue("ue_belt_of_mighty_hurling_greater")
        assertEquals(42000.0, hurlingGreater.price, 0.0)
        assertEquals(12, hurlingGreater.casterLevel)
        assertTrue(hurlingGreater.description.contains("returning"))

        val shadowform = byId.getValue("ue_shadowform_belt")
        assertEquals(110000.0, shadowform.price, 0.0)
        assertEquals(17, shadowform.casterLevel)

        val tumbling = byId.getValue("ue_belt_of_tumbling")
        assertEquals(800.0, tumbling.price, 0.0)
        assertEquals(1, tumbling.casterLevel)
    }

    @Test
    fun `database is wired with the full belt items list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentBeltItems.all))
    }
}

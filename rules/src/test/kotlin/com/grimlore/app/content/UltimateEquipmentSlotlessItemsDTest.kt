package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentSlotlessItemsDTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, WONDROUS category, and no slot`() {
        val ids = UltimateEquipmentSlotlessItemsD.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentSlotlessItemsD.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentSlotlessItemsD.all.all { it.slot == "none" })
    }

    @Test
    fun `twenty-one new slotless items covering Page of Spell Knowledge through Snapleaf`() {
        assertEquals(21, UltimateEquipmentSlotlessItemsD.all.size)
        val names = UltimateEquipmentSlotlessItemsD.all.map { it.name.lowercase() }
        assertTrue("pipes of haunting" !in names)
        assertTrue("pipes of sounding" !in names)
        assertTrue("pipes of the sewers" !in names)
        assertTrue("restorative ointment" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentSlotlessItemsD.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `varies-priced items are priced at their cheapest tier with other tiers noted`() {
        val byId = UltimateEquipmentSlotlessItemsD.all.associateBy { it.id }

        val page = byId.getValue("ue_page_of_spell_knowledge")
        assertEquals(1000.0, page.price, 0.0)
        assertTrue(page.description.contains("81,000 gp"))

        val flask = byId.getValue("ue_preserving_flask")
        assertEquals(1000.0, flask.price, 0.0)
        assertTrue(flask.description.contains("36,000 gp"))
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentSlotlessItemsD.all.associateBy { it.id }

        val vigor = byId.getValue("ue_scabbard_of_vigor")
        assertEquals(1800.0, vigor.price, 0.0)
        assertTrue(vigor.description.contains("+4 for 1 round"))

        val snapleaf = byId.getValue("ue_snapleaf")
        assertEquals(750.0, snapleaf.price, 0.0)
        assertTrue(snapleaf.description.contains("feather fall"))
    }

    @Test
    fun `database is wired with the full slotless items D list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentSlotlessItemsD.all))
    }
}

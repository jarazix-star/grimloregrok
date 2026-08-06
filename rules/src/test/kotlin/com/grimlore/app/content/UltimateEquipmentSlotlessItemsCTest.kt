package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentSlotlessItemsCTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, WONDROUS category, and no slot`() {
        val ids = UltimateEquipmentSlotlessItemsC.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentSlotlessItemsC.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentSlotlessItemsC.all.all { it.slot == "none" })
    }

    @Test
    fun `forty new slotless items covering Horn of Judgment through Ornament of Healing Light`() {
        assertEquals(40, UltimateEquipmentSlotlessItemsC.all.size)
        val names = UltimateEquipmentSlotlessItemsC.all.map { it.name.lowercase() }
        assertTrue("horn of goodness/evil" !in names)
        assertTrue("horn of fog" !in names)
        assertTrue("ioun stone" !in names)
        assertTrue("pearl of power" !in names)
        assertTrue("pearl of the sirines" !in names)
        assertTrue("orb of storms" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentSlotlessItemsC.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `varies-priced items are priced at their cheapest tier with other tiers noted`() {
        val byId = UltimateEquipmentSlotlessItemsC.all.associateBy { it.id }

        val pennon = byId.getValue("ue_knights_pennon")
        assertEquals(2200.0, pennon.price, 0.0)
        assertTrue(pennon.description.contains("4,500 gp"))

        val banner = byId.getValue("ue_lords_banner")
        assertEquals(10000.0, banner.price, 0.0)
        assertTrue(banner.description.contains("100,000 gp"))
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentSlotlessItemsC.all.associateBy { it.id }

        val mirror = byId.getValue("ue_mirror_of_mental_prowess")
        assertEquals(175000.0, mirror.price, 0.0)
        assertEquals(17, mirror.casterLevel)
        assertTrue(mirror.description.contains("legend lore"))

        val bindi = byId.getValue("ue_naga_scale_bindi")
        assertEquals(6600.0, bindi.price, 0.0)
        assertTrue(bindi.description.contains("darkvision"))
    }

    @Test
    fun `database is wired with the full slotless items C list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentSlotlessItemsC.all))
    }
}

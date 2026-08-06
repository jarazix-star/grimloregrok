package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentHeadItemsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, WONDROUS category, and head slot`() {
        val ids = UltimateEquipmentHeadItems.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentHeadItems.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentHeadItems.all.all { it.slot == "head" })
    }

    @Test
    fun `thirty-eight new head items, all 9 Core Table 5-8 reprints excluded`() {
        assertEquals(38, UltimateEquipmentHeadItems.all.size)
        val names = UltimateEquipmentHeadItems.all.map { it.name.lowercase() }
        assertTrue("circlet of persuasion" !in names)
        assertTrue("crown of blasting, minor" !in names)
        assertTrue("crown of blasting, major" !in names)
        assertTrue("hat of disguise" !in names)
        assertTrue("helm of brilliance" !in names)
        assertTrue("helm of telepathy" !in names)
        assertTrue("helm of teleportation" !in names)
        assertTrue("helm of underwater action" !in names)
        assertTrue("mask of the skull" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentHeadItems.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentHeadItems.all.associateBy { it.id }

        val crownOfHeaven = byId.getValue("ue_crown_of_heaven")
        assertEquals(150000.0, crownOfHeaven.price, 0.0)
        assertEquals(10, crownOfHeaven.casterLevel)
        assertTrue(crownOfHeaven.description.contains("regalia of heaven"))

        val helmComprehend = byId.getValue("ue_helm_of_comprehend_languages_and_read_magic")
        assertEquals(5200.0, helmComprehend.price, 0.0)
        assertEquals(4, helmComprehend.casterLevel)

        val maskGiantsGreater = byId.getValue("ue_mask_of_giants_greater")
        assertEquals(90000.0, maskGiantsGreater.price, 0.0)
        assertTrue(maskGiantsGreater.description.contains("lesser mask of giants"))
    }

    @Test
    fun `database is wired with the full head items list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentHeadItems.all))
    }
}

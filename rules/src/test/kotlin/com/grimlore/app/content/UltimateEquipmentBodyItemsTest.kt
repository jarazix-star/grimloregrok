package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentBodyItemsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, WONDROUS category, and body slot`() {
        val ids = UltimateEquipmentBodyItems.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentBodyItems.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentBodyItems.all.all { it.slot == "body" })
    }

    @Test
    fun `twenty-two new body items, all 7 Core Table 5-3 reprints excluded`() {
        assertEquals(22, UltimateEquipmentBodyItems.all.size)
        val names = UltimateEquipmentBodyItems.all.map { it.name.lowercase() }
        assertTrue("robe of blending" !in names)
        assertTrue("robe of bones" !in names)
        assertTrue("robe of eyes" !in names)
        assertTrue("robe of scintillating colors" !in names)
        assertTrue("robe of stars" !in names)
        assertTrue("robe of the archmagi" !in names)
        assertTrue("robe of useful items" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentBodyItems.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentBodyItems.all.associateBy { it.id }

        val bodywrap = byId.getValue("ue_bodywrap_of_mighty_strikes")
        assertEquals(3000.0, bodywrap.price, 0.0)
        assertEquals(1, bodywrap.bonusEquivalent)
        assertTrue(bodywrap.description.contains("147,000 gp"))

        val archmagiEquivalent = byId.getValue("ue_resplendent_robe_of_the_thespian")
        assertEquals(75000.0, archmagiEquivalent.price, 0.0)
        assertEquals(16, archmagiEquivalent.casterLevel)

        val gunmansDuster = byId.getValue("ue_gunmans_duster")
        assertEquals(36000.0, gunmansDuster.price, 0.0)
        assertEquals(12, gunmansDuster.casterLevel)
    }

    @Test
    fun `database is wired with the full body items list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentBodyItems.all))
    }
}

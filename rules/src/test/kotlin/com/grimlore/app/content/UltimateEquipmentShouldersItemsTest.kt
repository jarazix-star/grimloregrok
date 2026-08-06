package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentShouldersItemsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, WONDROUS category, and shoulders slot`() {
        val ids = UltimateEquipmentShouldersItems.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentShouldersItems.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentShouldersItems.all.all { it.slot == "shoulders" })
    }

    @Test
    fun `forty-one new shoulders items, all 10 Core Table 5-11 reprints excluded`() {
        assertEquals(41, UltimateEquipmentShouldersItems.all.size)
        val names = UltimateEquipmentShouldersItems.all.map { it.name.lowercase() }
        assertTrue("cape of the mountebank" !in names)
        assertTrue("cloak of arachnida" !in names)
        assertTrue("cloak of displacement, minor" !in names)
        assertTrue("cloak of displacement, major" !in names)
        assertTrue("cloak of elvenkind" !in names)
        assertTrue("cloak of etherealness" !in names)
        assertTrue("cloak of resistance" !in names)
        assertTrue("cloak of the bat" !in names)
        assertTrue("cloak of the manta ray" !in names)
        assertTrue("wings of flying" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentShouldersItems.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentShouldersItems.all.associateBy { it.id }

        val wyvern = byId.getValue("ue_wyvern_cloak")
        assertEquals(78600.0, wyvern.price, 0.0)
        assertEquals(7, wyvern.casterLevel)

        val stoneMajor = byId.getValue("ue_stone_cloak_major")
        assertEquals(20000.0, stoneMajor.price, 0.0)
        assertTrue(stoneMajor.description.contains("minor stone cloak"))

        val hedgeWizard = byId.getValue("ue_cloak_of_the_hedge_wizard")
        assertEquals(2500.0, hedgeWizard.price, 0.0)
        assertTrue(hedgeWizard.description.contains("eight school-specific"))
    }

    @Test
    fun `database is wired with the full shoulders items list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentShouldersItems.all))
    }
}

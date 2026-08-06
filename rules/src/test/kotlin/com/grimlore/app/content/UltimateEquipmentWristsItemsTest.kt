package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentWristsItemsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, WONDROUS category, and wrists slot`() {
        val ids = UltimateEquipmentWristsItems.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentWristsItems.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentWristsItems.all.all { it.slot == "wrists" })
    }

    @Test
    fun `thirty-two new wrists items, all 5 Core Table 5-12 reprints excluded`() {
        assertEquals(32, UltimateEquipmentWristsItems.all.size)
        val names = UltimateEquipmentWristsItems.all.map { it.name.lowercase() }
        assertTrue("bracelet of friends" !in names)
        assertTrue("bracers of archery, greater" !in names)
        assertTrue("bracers of archery, lesser" !in names)
        assertTrue("bracers of armor" !in names)
        assertTrue("dimensional shackles" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentWristsItems.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `Vambraces of the Genie splits into four distinct elementally-themed entries`() {
        val byId = UltimateEquipmentWristsItems.all.associateBy { it.id }
        val djinni = byId.getValue("ue_vambraces_of_the_genie_djinni")
        val efreeti = byId.getValue("ue_vambraces_of_the_genie_efreeti")
        val marid = byId.getValue("ue_vambraces_of_the_genie_marid")
        val shaitan = byId.getValue("ue_vambraces_of_the_genie_shaitan")

        assertEquals(18900.0, djinni.price, 0.0)
        assertEquals(14400.0, efreeti.price, 0.0)
        assertEquals(18900.0, marid.price, 0.0)
        assertEquals(18900.0, shaitan.price, 0.0)
        assertTrue(djinni.description.contains("gaseous form"))
        assertTrue(efreeti.description.contains("produce flame"))
        assertTrue(marid.description.contains("water breathing"))
        assertTrue(shaitan.description.contains("meld into stone"))
    }

    @Test
    fun `Bracers of Steadiness recovered from the Falcon's Aim sidebar contamination`() {
        val steadiness = UltimateEquipmentWristsItems.all.single { it.id == "ue_bracers_of_steadiness" }
        assertEquals(2000.0, steadiness.price, 0.0)
        assertEquals(1, steadiness.casterLevel)
        assertTrue(steadiness.description.contains("takes 20"))
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentWristsItems.all.associateBy { it.id }

        val shackles = byId.getValue("ue_shackles_of_durance_vile")
        assertEquals(16200.0, shackles.price, 0.0)
        assertEquals(9, shackles.casterLevel)
        assertTrue(shackles.description.contains("dominate person"))

        val charm = byId.getValue("ue_charm_bracelet")
        assertEquals(8000.0, charm.price, 0.0)
        assertTrue(charm.description.contains("Lucky Star"))
    }

    @Test
    fun `database is wired with the full wrists items list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentWristsItems.all))
    }
}

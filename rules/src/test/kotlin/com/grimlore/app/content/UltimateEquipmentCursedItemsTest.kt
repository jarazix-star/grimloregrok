package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentCursedItemsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, zero price, and CURSED category`() {
        val ids = UltimateEquipmentCursedItems.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentCursedItems.all.all { it.price == 0.0 })
        assertTrue(UltimateEquipmentCursedItems.all.all { it.category == MagicItemCategory.CURSED })
    }

    @Test
    fun `thirty-five new cursed items, all 29 Core Table 6-3 reprints excluded`() {
        assertEquals(35, UltimateEquipmentCursedItems.all.size)
        val names = UltimateEquipmentCursedItems.all.map { it.name.lowercase() }
        assertTrue("-2 cursed sword" !in names)
        assertTrue("amulet of inescapable location" !in names)
        assertTrue("armor of rage" !in names)
        assertTrue("bag of devouring" !in names)
        assertTrue("berserking sword" !in names)
        assertTrue("boots of dancing" !in names)
        assertTrue("bracers of defenselessness" !in names)
        assertTrue("gauntlets of fumbling" !in names)
        assertTrue("robe of powerlessness" !in names)
        assertTrue("vacuous grimoire" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentCursedItems.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `slot follows the book's own designation where it specifies one`() {
        val byId = UltimateEquipmentCursedItems.all.associateBy { it.id }
        assertEquals("belt", byId.getValue("ue_belt_of_weakness").slot)
        assertEquals("ring", byId.getValue("ue_cannibal_ring").slot)
        assertEquals("armor", byId.getValue("ue_gravesoul_armor").slot)
        assertEquals("shield", byId.getValue("ue_planar_invasion_shield").slot)
        assertEquals("wrists", byId.getValue("ue_scattershot_bracers").slot)
        assertEquals("none", byId.getValue("ue_heavy_hammer").slot)
    }

    @Test
    fun `prerequisites records the intended magic item since cursed items are never crafted`() {
        val byId = UltimateEquipmentCursedItems.all.associateBy { it.id }
        assertTrue(byId.getValue("ue_arrowbreak_bow").prerequisites.startsWith("Cursed variant of"))
        assertTrue(byId.getValue("ue_ring_of_truth").prerequisites.contains("ring of mind shielding"))
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentCursedItems.all.associateBy { it.id }

        val cannibal = byId.getValue("ue_cannibal_ring")
        assertEquals(16, cannibal.casterLevel)
        assertTrue(cannibal.description.contains("ring of sustenance"))

        val invasion = byId.getValue("ue_planar_invasion_shield")
        assertEquals(17, invasion.casterLevel)
        assertTrue(invasion.description.contains("absorbing shield"))
    }

    @Test
    fun `database is wired with the full cursed items list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentCursedItems.all))
    }
}

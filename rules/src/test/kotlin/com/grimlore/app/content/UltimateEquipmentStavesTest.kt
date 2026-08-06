package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentStavesTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, STAFF category, and none slot`() {
        val ids = UltimateEquipmentStaves.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentStaves.all.all { it.category == MagicItemCategory.STAFF })
        assertTrue(UltimateEquipmentStaves.all.all { it.slot == "none" })
    }

    @Test
    fun `fifty-three new staves, all 21 Core Table 4-6 reprints excluded`() {
        assertEquals(53, UltimateEquipmentStaves.all.size)
        val names = UltimateEquipmentStaves.all.map { it.name.lowercase() }
        // Sample of the exact Core reprints skipped, including the eight school staves.
        assertTrue("staff of power" !in names)
        assertTrue("staff of life" !in names)
        assertTrue("staff of passage" !in names)
        assertTrue("staff of the woodlands" !in names)
        assertTrue("staff of defense" !in names)
        assertTrue("staff of abjuration" !in names)
        assertTrue("staff of necromancy" !in names)
        assertTrue("staff of size alteration" !in names)
        assertTrue("staff of swarming insects" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentStaves.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentStaves.all.associateBy { it.id }

        val hierophant = byId.getValue("ue_staff_of_the_hierophant")
        assertEquals(220000.0, hierophant.price, 0.0)
        assertEquals(15, hierophant.casterLevel)
        assertTrue(hierophant.description.contains("true resurrection"))

        val dragonStaff = byId.getValue("ue_dragon_staff")
        assertEquals(81000.0, dragonStaff.price, 0.0)
        assertEquals(
            "Craft Staff, alter self, dragon's breath, fly, form of the dragon II, protection from energy",
            dragonStaff.prerequisites,
        )

        val minorArcana = byId.getValue("ue_staff_of_minor_arcana")
        assertEquals(8000.0, minorArcana.price, 0.0)
        assertEquals(8, minorArcana.casterLevel)
    }

    @Test
    fun `database is wired with the full staves list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentStaves.all))
    }
}

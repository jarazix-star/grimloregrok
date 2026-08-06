package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentRodsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, ROD category, and rod slot`() {
        val ids = UltimateEquipmentRods.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentRods.all.all { it.category == MagicItemCategory.ROD })
        assertTrue(UltimateEquipmentRods.all.all { it.slot == "rod" })
    }

    @Test
    fun `forty-five new rods - 22 named plus 23 metamagic feats Core never had`() {
        assertEquals(45, UltimateEquipmentRods.all.size)
        val metamagicCount = UltimateEquipmentRods.all.count { it.name.endsWith("Metamagic Rod") }
        assertEquals(23, metamagicCount)
        assertEquals(22, UltimateEquipmentRods.all.size - metamagicCount)
    }

    @Test
    fun `exact Core reprints are not duplicated, including Core's 6 basic metamagic rods`() {
        val names = UltimateEquipmentRods.all.map { it.name.lowercase() }
        assertTrue("rod of absorption" !in names)
        assertTrue("rod of alertness" !in names)
        assertTrue("immovable rod" !in names)
        assertTrue("rod of enemy detection" !in names)
        assertTrue("empower metamagic rod" !in names)
        assertTrue("enlarge metamagic rod" !in names)
        assertTrue("extend metamagic rod" !in names)
        assertTrue("maximize metamagic rod" !in names)
        assertTrue("quicken metamagic rod" !in names)
        assertTrue("silent metamagic rod" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentRods.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `metamagic rods are priced at the normal tier with lesser and greater noted in the description`() {
        val byId = UltimateEquipmentRods.all.associateBy { it.id }

        val quickenLike = byId.getValue("ue_dazing_metamagic_rod")
        assertEquals(54000.0, quickenLike.price, 0.0)
        assertTrue(quickenLike.description.contains("14,000 gp"))
        assertTrue(quickenLike.description.contains("121,500 gp"))

        val merciful = byId.getValue("ue_merciful_metamagic_rod")
        assertEquals(5500.0, merciful.price, 0.0)
        assertTrue(merciful.description.contains("1,500 gp"))
        assertTrue(merciful.description.contains("12,250 gp"))
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentRods.all.associateBy { it.id }

        val dwarvenMight = byId.getValue("ue_rod_of_dwarven_might")
        assertEquals(80000.0, dwarvenMight.price, 0.0)
        assertEquals(19, dwarvenMight.casterLevel)
        assertEquals(
            "Craft Magic Arms and Armor, Craft Rod, bull's strength, creator must be a dwarf",
            dwarvenMight.prerequisites,
        )

        val scepterOfHeaven = byId.getValue("ue_scepter_of_heaven")
        assertEquals(74000.0, scepterOfHeaven.price, 0.0)
        assertTrue(scepterOfHeaven.description.contains("negative level"))
    }

    @Test
    fun `database is wired with the full rods list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentRods.all))
    }
}

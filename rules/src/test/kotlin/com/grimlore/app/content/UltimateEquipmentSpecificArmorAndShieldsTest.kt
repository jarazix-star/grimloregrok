package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentSpecificArmorAndShieldsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id and correct category and slot`() {
        val ids = UltimateEquipmentSpecificArmorAndShields.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentSpecificArmorAndShields.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentSpecificArmorAndShields.all.all { it.slot == "armor" || it.slot == "shield" })
    }

    @Test
    fun `sixty distinct source headers plus six split Giant-Hide Armor variants`() {
        // 34 armor + 26 shield headers extracted from pages 124-133 (all authored), plus
        // Giant-Hide Armor - an inset price-box glued to Forsaken Banded Mail's block rather than
        // its own header - split into the 6 distinctly priced variants the source table lists.
        assertEquals(60 + 6, UltimateEquipmentSpecificArmorAndShields.all.size)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentSpecificArmorAndShields.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `nonmagical special-material items use the no-aura CL-0 sentinel and have no prerequisites`() {
        val byId = UltimateEquipmentSpecificArmorAndShields.all.associateBy { it.id }
        val nonmagical = listOf(
            "ue_adamantine_breastplate", "ue_dragonhide_plate", "ue_dwarven_plate", "ue_elven_chain",
            "ue_mithral_shirt", "ue_darkwood_buckler", "ue_darkwood_shield",
            "ue_living_steel_heavy_shield", "ue_mithral_heavy_shield",
        )
        for (id in nonmagical) {
            val item = byId.getValue(id)
            assertEquals(id, 0, item.casterLevel)
            assertEquals(id, "no aura (nonmagical)", item.auraSchool)
            assertEquals(id, "", item.prerequisites)
        }
    }

    @Test
    fun `Giant-Hide Armor was split into six distinctly priced variants`() {
        val byId = UltimateEquipmentSpecificArmorAndShields.all.associateBy { it.id }
        assertEquals(39165.0, byId.getValue("ue_giant_hide_armor_ogre").price, 0.0)
        assertEquals(46665.0, byId.getValue("ue_giant_hide_armor_hill_giant").price, 0.0)
        assertEquals(54165.0, byId.getValue("ue_giant_hide_armor_stone_fire_frost_giant").price, 0.0)
        assertEquals(59165.0, byId.getValue("ue_giant_hide_armor_troll").price, 0.0)
        assertEquals(69165.0, byId.getValue("ue_giant_hide_armor_cloud_giant").price, 0.0)
        assertEquals(76665.0, byId.getValue("ue_giant_hide_armor_storm_giant").price, 0.0)
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentSpecificArmorAndShields.all.associateBy { it.id }

        val demonArmor = byId.getValue("ue_demon_armor")
        assertEquals(52260.0, demonArmor.price, 0.0)
        assertEquals(13, demonArmor.casterLevel)
        assertEquals("Craft Magic Arms and Armor, contagion", demonArmor.prerequisites)

        val elvenChain = byId.getValue("ue_elven_chain")
        assertEquals(5150.0, elvenChain.price, 0.0)
        assertEquals(0, elvenChain.casterLevel)

        val forceTower = byId.getValue("ue_force_tower")
        assertEquals(46030.0, forceTower.price, 0.0)
        assertEquals(7, forceTower.casterLevel)

        val wyrmslayersShield = byId.getValue("ue_wyrmslayers_shield")
        assertEquals(20170.0, wyrmslayersShield.price, 0.0)
        assertTrue(wyrmslayersShield.description.contains("dragonslayer's shield"))
    }

    @Test
    fun `database is wired with the full armor and shield list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentSpecificArmorAndShields.all))
    }
}

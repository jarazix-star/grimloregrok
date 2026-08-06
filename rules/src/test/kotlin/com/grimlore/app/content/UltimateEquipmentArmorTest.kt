package com.grimlore.app.content

import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.ItemDef
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentArmorTest {

    @Test
    fun `every entry has a unique ue_armor_-prefixed id`() {
        val ids = UltimateEquipmentArmor.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_armor_") })
    }

    @Test
    fun `spot-checked stats match the source table, including the footnote-digit fix on Tower's neighbor rows`() {
        val byId = UltimateEquipmentArmor.all.associateBy { it.id }
        val stoneplate = byId.getValue("ue_armor_stoneplate") as ItemDef.Armor
        assertEquals(1800.0, stoneplate.cost, 0.0)
        assertEquals(75.0, stoneplate.weight, 0.0)
        assertEquals(9, stoneplate.armorBonus)
        assertEquals(1, stoneplate.maxDex)
        assertEquals(-6, stoneplate.armorCheckPenalty)
        assertEquals(35, stoneplate.arcaneSpellFailure)
        assertEquals(ArmorProficiency.HEAVY, stoneplate.proficiency)

        val haramaki = byId.getValue("ue_armor_haramaki") as ItemDef.Armor
        assertNull(haramaki.maxDex)
        assertEquals(ArmorProficiency.LIGHT, haramaki.proficiency)
    }

    @Test
    fun `baseline Core armors and shields are not duplicated`() {
        val names = UltimateEquipmentArmor.all.map { it.name.lowercase() }
        assertTrue("padded" !in names)
        assertTrue("leather" !in names)
        assertTrue("tower" !in names)
        assertTrue("buckler" !in names)
        assertTrue("full plate" !in names)
    }

    @Test
    fun `wired into the assembled database alongside Core armor`() {
        val rules = defaultRulesDatabase()
        val core = rules.items.getValue("breastplate")
        val ue = rules.items.getValue("ue_armor_do_maru")
        assertEquals("Breastplate", core.name)
        assertEquals("Do-maru", ue.name)
    }
}

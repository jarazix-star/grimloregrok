package com.grimlore.app.content

import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.WeaponProficiency
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentWeaponsTest {

    @Test
    fun `every weapon collection has unique ids matching its prefix and proficiency`() {
        val groups = listOf(
            Triple(UltimateEquipmentSimpleWeapons.all, "ue_weapon_simple_", WeaponProficiency.SIMPLE),
            Triple(UltimateEquipmentMartialWeapons.all, "ue_weapon_martial_", WeaponProficiency.MARTIAL),
            Triple(UltimateEquipmentExoticWeapons.all, "ue_weapon_exotic_", WeaponProficiency.EXOTIC),
        )
        for ((weapons, prefix, prof) in groups) {
            val ids = weapons.map { it.id }
            assertEquals(ids.size, ids.toSet().size)
            assertTrue(ids.all { it.startsWith(prefix) })
            assertTrue(weapons.all { (it as ItemDef.Weapon).proficiency == prof })
        }
    }

    @Test
    fun `Punching Dagger is kept distinct from plain Dagger despite matching price weight and damage`() {
        // Regression check for the dedup bug this ingestion caught: price+weight+damage alone
        // would wrongly merge these two weapons, since only their critical range differs.
        val punchingDagger = UltimateEquipmentSimpleWeapons.all.find { it.name == "Punching dagger" }
        assertTrue(punchingDagger == null) // it's a Core reprint (Dagger, Punching), correctly excluded
        val core = defaultRulesDatabase().items.values
            .filterIsInstance<ItemDef.Weapon>()
            .first { it.name == "Dagger, Punching" }
        assertEquals("x3", core.criticalRange)
    }

    @Test
    fun `Unarmed strike and Mancatcher are excluded rather than modeled with guessed values`() {
        val allNew = UltimateEquipmentSimpleWeapons.all + UltimateEquipmentMartialWeapons.all + UltimateEquipmentExoticWeapons.all
        val names = allNew.map { it.name.lowercase() }
        assertTrue("unarmed strike" !in names)
        assertTrue("mancatcher" !in names)
    }

    @Test
    fun `baseline Core weapons are not duplicated across all three proficiency tiers`() {
        val allNew = UltimateEquipmentSimpleWeapons.all + UltimateEquipmentMartialWeapons.all + UltimateEquipmentExoticWeapons.all
        val names = allNew.map { it.name.lowercase() }
        assertTrue("dagger" !in names)
        assertTrue("longsword" !in names)
        assertTrue("kama" !in names)
        assertTrue("shuriken" !in names)
        // Katana itself is genuinely new content (not in Core), so it should be present.
        assertTrue("katana" in names)
    }

    @Test
    fun `spot-checked stats match the source tables`() {
        val katana = UltimateEquipmentExoticWeapons.all.filterIsInstance<ItemDef.Weapon>().first { it.id == "ue_weapon_exotic_katana" }
        assertEquals(50.0, katana.cost, 0.0)
        assertEquals(6.0, katana.weight, 0.0)
        assertEquals("1d8", katana.damage)
        assertEquals("18-20/x2", katana.criticalRange)
        assertEquals(setOf("slashing"), katana.damageTypes)

        val nodachi = UltimateEquipmentMartialWeapons.all.filterIsInstance<ItemDef.Weapon>().first { it.id == "ue_weapon_martial_nodachi" }
        assertEquals("18-20/x2", nodachi.criticalRange)
    }

    @Test
    fun `wired into the assembled database alongside Core weapons`() {
        val rules = defaultRulesDatabase()
        val coreDagger = rules.items.getValue("dagger") as ItemDef.Weapon
        val newKatana = rules.items.getValue("ue_weapon_exotic_katana") as ItemDef.Weapon
        assertEquals("Dagger", coreDagger.name)
        assertEquals("Katana", newKatana.name)
    }

    @Test
    fun `Ammunition entries have unique ids and skip both exact and reordered-name Core reprints`() {
        val ids = UltimateEquipmentAmmunition.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_ammo_") })
        val names = UltimateEquipmentAmmunition.all.map { it.name.lowercase() }
        assertTrue("arrows (20)" !in names)
        assertTrue("blowgun darts" !in names)
        assertTrue("crossbow bolts" !in names)
        assertTrue("sling bullets" !in names)
        assertTrue("kestros dart (10)" in names)
    }
}

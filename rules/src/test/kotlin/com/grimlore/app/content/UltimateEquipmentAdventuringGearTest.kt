package com.grimlore.app.content

import com.grimlore.app.model.ItemDef
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentAdventuringGearTest {

    @Test
    fun `every entry has a unique ue_-prefixed id`() {
        val ids = UltimateEquipmentAdventuringGear.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
    }

    @Test
    fun `spot-checked prices and weights match the source table`() {
        val byId = UltimateEquipmentAdventuringGear.all.associateBy { it.id }
        assertEquals(1000.0, byId.getValue("ue_astrolabe").cost, 0.0)
        assertEquals(6.0, byId.getValue("ue_astrolabe").weight, 0.0)
        assertEquals(2501.0, byId.getValue("ue_cauldron_mithral").cost, 0.0)
        assertEquals(2.5, byId.getValue("ue_cauldron_mithral").weight, 0.0)
        assertEquals(0.5, byId.getValue("ue_air_bladder").weight, 0.0)
        assertEquals(0.01, byId.getValue("ue_chalk").cost, 0.0)
    }

    @Test
    fun `Cavalier's kit is excluded rather than shipped with a corrupted weight`() {
        assertTrue(UltimateEquipmentAdventuringGear.all.none { it.name.contains("Cavalier", ignoreCase = true) })
    }

    @Test
    fun `exact reprints of Core items are not duplicated`() {
        val names = UltimateEquipmentAdventuringGear.all.map { it.name.lowercase() }
        assertTrue("Barrel" !in names)
        assertTrue("torch" !in names)
        assertTrue("bedroll" !in names)
    }

    @Test
    fun `reprints caught only by word-set plus price-weight cross-check are not duplicated`() {
        // These slipped past the original exact/base-name dedup (reordered or extra-qualifier
        // Core names, e.g. "Ladder" vs. Core's "Ladder, 10-Foot") and were removed after a
        // retroactive scan - see CHANGELOG.
        val names = UltimateEquipmentAdventuringGear.all.map { it.name.lowercase() }
        assertTrue("belt pouch" !in names)
        assertTrue("blanket" !in names)
        assertTrue("bottle" !in names)
        assertTrue("fishing net" !in names)
        assertTrue("hourglass (1 hour)" !in names)
        assertTrue("ink" !in names)
        assertTrue("ladder" !in names)
        assertTrue("mirror" !in names)
        assertTrue("oil" !in names)
        assertTrue("pole" !in names)
        assertTrue("rope (50 ft.)" !in names)
        assertTrue("vial" !in names)
    }

    @Test
    fun `a same-named item with different stats is kept as a distinct entry`() {
        val rules = defaultRulesDatabase()
        val coreBackpack = rules.items.getValue("backpack") as ItemDef.Gear
        val masterworkBackpack = rules.items.getValue("ue_backpack_masterwork") as ItemDef.Gear
        assertEquals(2.0, coreBackpack.cost, 0.0)
        assertEquals(50.0, masterworkBackpack.cost, 0.0)
    }

    @Test
    fun `wired into the assembled database alongside Core items`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.items.size > CoreItems.all.size)
        assertEquals("Astrolabe", rules.items.getValue("ue_astrolabe").name)
        // Ultimate Equipment ids never collide with Core's own, so nothing gets silently
        // overwritten by the .associateBy merge in defaultRulesDatabase().
        assertNull(rules.items["astrolabe"])
    }
}

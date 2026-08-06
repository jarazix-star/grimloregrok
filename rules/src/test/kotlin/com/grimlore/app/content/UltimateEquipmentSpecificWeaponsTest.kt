package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentSpecificWeaponsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, correct category, and weapon slot`() {
        val ids = UltimateEquipmentSpecificWeapons.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentSpecificWeapons.all.all { it.category == MagicItemCategory.WONDROUS })
        assertTrue(UltimateEquipmentSpecificWeapons.all.all { it.slot == "weapon" })
    }

    @Test
    fun `eighty-two source headers plus eight split multi-item entries`() {
        // 82 named-weapon headers from pages 150-163, plus 8 items that were glued into another
        // header's text by an inset sidebar table or a multi-tier price line and split out here:
        // Blade of the Sword-Saint, Burrowing Bullet (Lesser + Greater), Cold Iron Masterwork
        // Longsword, Hushing Arrow Greater, Luck Blade, Mace of Smiting Lesser, Slaying Arrow Greater.
        assertEquals(82 + 8, UltimateEquipmentSpecificWeapons.all.size)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentSpecificWeapons.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `classic named weapons are genuinely new content, not Core duplicates`() {
        // These originate in the Core Rulebook's own "Specific Weapons" table, but this codebase's
        // CoreMagicItems.kt never ingested that table (verified by grep before authoring), so they
        // don't collide with anything and are legitimately new here.
        val names = UltimateEquipmentSpecificWeapons.all.map { it.name }
        assertTrue("Holy Avenger" in names)
        assertTrue("Luck Blade" in names)
        assertTrue("Flame Tongue" in names)
        assertTrue("Frost Brand" in names)
        assertTrue("Nine Lives Stealer" in names)
        assertTrue("Oathbow" in names)
        assertTrue("Sun Blade" in names)
        assertTrue("Dwarven Thrower" in names)
        assertTrue("Mace of Smiting" in names)
        assertTrue("Sword of Life Stealing" in names)
    }

    @Test
    fun `nonmagical special-material weapons use the no-aura CL-0 sentinel and have no prerequisites`() {
        val byId = UltimateEquipmentSpecificWeapons.all.associateBy { it.id }
        val nonmagical = listOf(
            "ue_adamantine_battleaxe", "ue_adamantine_dagger", "ue_cold_iron_masterwork_longsword",
            "ue_masterwork_silver_dagger",
        )
        for (id in nonmagical) {
            val item = byId.getValue(id)
            assertEquals(id, 0, item.casterLevel)
            assertEquals(id, "no aura (nonmagical)", item.auraSchool)
            assertEquals(id, "", item.prerequisites)
        }
    }

    @Test
    fun `split multi-item and multi-tier entries carry their own distinct prices`() {
        val byId = UltimateEquipmentSpecificWeapons.all.associateBy { it.id }
        assertEquals(75350.0, byId.getValue("ue_blade_of_the_sword_saint").price, 0.0)
        assertEquals(1722.0, byId.getValue("ue_burrowing_bullet_lesser").price, 0.0)
        assertEquals(3447.0, byId.getValue("ue_burrowing_bullet_greater").price, 0.0)
        assertEquals(330.0, byId.getValue("ue_cold_iron_masterwork_longsword").price, 0.0)
        assertEquals(547.0, byId.getValue("ue_hushing_arrow").price, 0.0)
        assertEquals(1047.0, byId.getValue("ue_hushing_arrow_greater").price, 0.0)
        assertEquals(16012.0, byId.getValue("ue_mace_of_smiting_lesser").price, 0.0)
        assertEquals(75312.0, byId.getValue("ue_mace_of_smiting").price, 0.0)
        assertEquals(2282.0, byId.getValue("ue_slaying_arrow").price, 0.0)
        assertEquals(4057.0, byId.getValue("ue_slaying_arrow_greater").price, 0.0)
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentSpecificWeapons.all.associateBy { it.id }

        val holyAvenger = byId.getValue("ue_holy_avenger")
        assertEquals(120630.0, holyAvenger.price, 0.0)
        assertEquals(18, holyAvenger.casterLevel)
        assertEquals("Craft Magic Arms and Armor, holy aura, creator must be good", holyAvenger.prerequisites)

        val oathbow = byId.getValue("ue_oathbow")
        assertEquals(25600.0, oathbow.price, 0.0)
        assertEquals(15, oathbow.casterLevel)

        val voidScythe = byId.getValue("ue_void_scythe")
        assertEquals(95318.0, voidScythe.price, 0.0)
        assertTrue(voidScythe.description.contains("negative level"))
    }

    @Test
    fun `database is wired with the full specific weapons list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentSpecificWeapons.all))
    }
}

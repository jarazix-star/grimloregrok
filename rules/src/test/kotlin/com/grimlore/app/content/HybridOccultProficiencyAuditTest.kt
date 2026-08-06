package com.grimlore.app.content

import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.WeaponProficiency
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Weapon / armor / shield proficiency audit for ACG hybrids + OA classes
 * (d20pfsrd + PCGen proficiency DESC).
 */
class HybridOccultProficiencyAuditTest {
    private val rules by lazy { defaultRulesDatabase() }

    private fun cls(id: String) = rules.classes.getValue(id)

    @Test
    fun hybridWeaponArmorShield() {
        // Arcanist: simple only, no armor/shield
        assertEquals(setOf(WeaponProficiency.SIMPLE), cls("arcanist").weaponProficiencyCategories)
        assertTrue(cls("arcanist").armorProficiencyCategories.isEmpty())

        // Bloodrager: simple+martial; light/medium/shield; no tower
        assertTrue(WeaponProficiency.MARTIAL in cls("bloodrager").weaponProficiencyCategories)
        assertTrue(ArmorProficiency.SHIELD in cls("bloodrager").armorProficiencyCategories)
        assertFalse(cls("bloodrager").towerShieldProficient)

        // Brawler: simple + handaxe/shortsword/close; light + shield
        assertEquals(setOf(WeaponProficiency.SIMPLE), cls("brawler").weaponProficiencyCategories)
        assertTrue("handaxe" in cls("brawler").specificWeaponProficiencyIds)
        assertTrue("shortsword" in cls("brawler").specificWeaponProficiencyIds)
        assertTrue(ArmorProficiency.LIGHT in cls("brawler").armorProficiencyCategories)
        assertTrue(ArmorProficiency.SHIELD in cls("brawler").armorProficiencyCategories)

        // Hunter: simple+martial; light/medium/shield
        assertTrue(WeaponProficiency.MARTIAL in cls("hunter").weaponProficiencyCategories)
        assertTrue(ArmorProficiency.MEDIUM in cls("hunter").armorProficiencyCategories)
        assertTrue(ArmorProficiency.SHIELD in cls("hunter").armorProficiencyCategories)

        // Investigator: simple + extras; light; no shield
        assertTrue("rapier" in cls("investigator").specificWeaponProficiencyIds)
        assertTrue("crossbow_hand" in cls("investigator").specificWeaponProficiencyIds)
        assertTrue("ue_weapon_martial_sword_cane" in cls("investigator").specificWeaponProficiencyIds)
        assertEquals(setOf(ArmorProficiency.LIGHT), cls("investigator").armorProficiencyCategories)

        // Shaman: simple; light+medium; no shield
        assertEquals(setOf(WeaponProficiency.SIMPLE), cls("shaman").weaponProficiencyCategories)
        assertEquals(
            setOf(ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM),
            cls("shaman").armorProficiencyCategories,
        )

        // Skald / slayer: simple+martial; light/medium/shield
        for (id in listOf("skald", "slayer")) {
            assertTrue(WeaponProficiency.MARTIAL in cls(id).weaponProficiencyCategories)
            assertTrue(ArmorProficiency.SHIELD in cls(id).armorProficiencyCategories)
            assertFalse(cls(id).towerShieldProficient)
        }

        // Swashbuckler: simple+martial; light + shield (buckler approximation)
        assertTrue(WeaponProficiency.MARTIAL in cls("swashbuckler").weaponProficiencyCategories)
        assertTrue(ArmorProficiency.LIGHT in cls("swashbuckler").armorProficiencyCategories)
        assertTrue(ArmorProficiency.SHIELD in cls("swashbuckler").armorProficiencyCategories)

        // Warpriest: simple+martial; all armor + shield
        assertTrue(WeaponProficiency.MARTIAL in cls("warpriest").weaponProficiencyCategories)
        assertTrue(ArmorProficiency.HEAVY in cls("warpriest").armorProficiencyCategories)
        assertTrue(ArmorProficiency.SHIELD in cls("warpriest").armorProficiencyCategories)
    }

    @Test
    fun occultWeaponArmorShield() {
        // Kineticist: simple; light; no shield
        assertEquals(setOf(WeaponProficiency.SIMPLE), cls("kineticist").weaponProficiencyCategories)
        assertEquals(setOf(ArmorProficiency.LIGHT), cls("kineticist").armorProficiencyCategories)

        // Medium: simple; light+medium; no shield
        assertEquals(
            setOf(ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM),
            cls("medium").armorProficiencyCategories,
        )
        assertFalse(ArmorProficiency.SHIELD in cls("medium").armorProficiencyCategories)

        // Mesmerist: simple + hand crossbow/sap/sword cane/whip; light; no shield
        assertTrue("whip" in cls("mesmerist").specificWeaponProficiencyIds)
        assertTrue("crossbow_hand" in cls("mesmerist").specificWeaponProficiencyIds)
        assertEquals(setOf(ArmorProficiency.LIGHT), cls("mesmerist").armorProficiencyCategories)

        // Occultist: simple+martial; light/medium/shield
        assertTrue(WeaponProficiency.MARTIAL in cls("occultist").weaponProficiencyCategories)
        assertTrue(ArmorProficiency.SHIELD in cls("occultist").armorProficiencyCategories)

        // Psychic: simple only, no armor/shield
        assertEquals(setOf(WeaponProficiency.SIMPLE), cls("psychic").weaponProficiencyCategories)
        assertTrue(cls("psychic").armorProficiencyCategories.isEmpty())

        // Spiritualist: simple + kukri/sap/scythe; light
        assertTrue(setOf("kukri", "sap", "scythe").all { it in cls("spiritualist").specificWeaponProficiencyIds })
        assertEquals(setOf(ArmorProficiency.LIGHT), cls("spiritualist").armorProficiencyCategories)
    }

    @Test
    fun noHybridOrOccultGetsTowerShieldByDefault() {
        val ids = listOf(
            "arcanist", "bloodrager", "brawler", "hunter", "investigator", "shaman", "skald",
            "slayer", "swashbuckler", "warpriest",
            "kineticist", "medium", "mesmerist", "occultist", "psychic", "spiritualist",
        )
        for (id in ids) {
            assertFalse(id, cls(id).towerShieldProficient)
        }
    }
}

package com.grimlore.app.content

import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.WeaponProficiency
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Skill ranks, class skills, and weapon/armor proficiencies for CRB base classes
 * and Pathfinder Unchained classes (d20pfsrd + PCGen).
 */
class CoreUnchainedSkillsProficiencyAuditTest {
    private val rules by lazy { defaultRulesDatabase() }

    private fun cls(id: String) = rules.classes.getValue(id)

    @Test
    fun coreSkillPoints() {
        val expected = mapOf(
            "barbarian" to 4,
            "bard" to 6,
            "cleric" to 2,
            "druid" to 4,
            "fighter" to 2,
            "monk" to 4,
            "paladin" to 2,
            "ranger" to 6,
            "rogue" to 8,
            "sorcerer" to 2,
            "wizard" to 2,
        )
        for ((id, pts) in expected) {
            assertEquals(id, pts, cls(id).skillPointsPerLevel)
        }
    }

    @Test
    fun coreClassSkillAnchors() {
        fun has(id: String, vararg skills: String) {
            val set = cls(id).classSkills
            for (s in skills) assertTrue("$id missing $s", s in set)
        }
        has("barbarian", "acrobatics", "intimidate", "survival", "swim")
        has("bard", "perform", "use_magic_device", "spellcraft", "bluff")
        has("cleric", "heal", "knowledge_religion", "spellcraft", "sense_motive")
        has("druid", "knowledge_nature", "survival", "handle_animal", "fly")
        has("fighter", "intimidate", "ride", "climb", "knowledge_engineering")
        has("monk", "acrobatics", "escape_artist", "sense_motive", "stealth")
        has("paladin", "diplomacy", "heal", "knowledge_religion", "ride")
        has("ranger", "stealth", "survival", "handle_animal", "knowledge_geography")
        has("rogue", "disable_device", "stealth", "sleight_of_hand", "use_magic_device")
        has("sorcerer", "bluff", "use_magic_device", "spellcraft", "fly")
        has("wizard", "spellcraft", "knowledge_arcana", "linguistics", "fly")
    }

    @Test
    fun coreWeaponArmorProficiencies() {
        // Fighter: all weapons/armor + tower
        assertTrue(WeaponProficiency.MARTIAL in cls("fighter").weaponProficiencyCategories)
        assertTrue(ArmorProficiency.HEAVY in cls("fighter").armorProficiencyCategories)
        assertTrue(cls("fighter").towerShieldProficient)

        // Barbarian: simple+martial; light/medium/shield; no tower
        assertTrue(WeaponProficiency.MARTIAL in cls("barbarian").weaponProficiencyCategories)
        assertTrue(ArmorProficiency.SHIELD in cls("barbarian").armorProficiencyCategories)
        assertFalse(cls("barbarian").towerShieldProficient)
        assertFalse(ArmorProficiency.HEAVY in cls("barbarian").armorProficiencyCategories)

        // Bard: simple + extras; light + shield
        assertTrue("whip" in cls("bard").specificWeaponProficiencyIds)
        assertTrue(ArmorProficiency.SHIELD in cls("bard").armorProficiencyCategories)

        // Cleric: simple; light+medium+shield — NOT heavy
        assertEquals(setOf(WeaponProficiency.SIMPLE), cls("cleric").weaponProficiencyCategories)
        assertEquals(
            setOf(ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.SHIELD),
            cls("cleric").armorProficiencyCategories,
        )
        assertFalse(ArmorProficiency.HEAVY in cls("cleric").armorProficiencyCategories)

        // Druid: limited weapons; light/medium/shield
        assertTrue(cls("druid").weaponProficiencyCategories.isEmpty())
        assertTrue("scimitar" in cls("druid").specificWeaponProficiencyIds)
        assertTrue(ArmorProficiency.MEDIUM in cls("druid").armorProficiencyCategories)

        // Monk: limited weapons; no armor
        assertTrue(cls("monk").weaponProficiencyCategories.isEmpty())
        assertTrue("kama" in cls("monk").specificWeaponProficiencyIds)
        assertTrue(cls("monk").armorProficiencyCategories.isEmpty())

        // Paladin: simple+martial; all armor + shield; no tower
        assertTrue(ArmorProficiency.HEAVY in cls("paladin").armorProficiencyCategories)
        assertFalse(cls("paladin").towerShieldProficient)

        // Ranger: simple+martial; light/medium/shield
        assertTrue(ArmorProficiency.MEDIUM in cls("ranger").armorProficiencyCategories)

        // Rogue: simple + extras; light
        assertTrue("crossbow_hand" in cls("rogue").specificWeaponProficiencyIds)
        assertEquals(setOf(ArmorProficiency.LIGHT), cls("rogue").armorProficiencyCategories)

        // Sorcerer: simple; no armor
        assertEquals(setOf(WeaponProficiency.SIMPLE), cls("sorcerer").weaponProficiencyCategories)
        assertTrue(cls("sorcerer").armorProficiencyCategories.isEmpty())

        // Wizard: limited weapons; no armor
        assertTrue(cls("wizard").weaponProficiencyCategories.isEmpty())
        assertTrue("quarterstaff" in cls("wizard").specificWeaponProficiencyIds)
        assertTrue(cls("wizard").armorProficiencyCategories.isEmpty())
    }

    @Test
    fun unchainedMatchesCoreSkillsAndProfs() {
        fun assertSameSkillsAndProfs(unchainedId: String, coreId: String) {
            val u = cls(unchainedId)
            val c = cls(coreId)
            assertEquals("$unchainedId skill pts", c.skillPointsPerLevel, u.skillPointsPerLevel)
            assertEquals("$unchainedId skills", c.classSkills, u.classSkills)
            assertEquals(
                "$unchainedId weapons",
                c.weaponProficiencyCategories,
                u.weaponProficiencyCategories,
            )
            assertEquals(
                "$unchainedId armor",
                c.armorProficiencyCategories,
                u.armorProficiencyCategories,
            )
            assertEquals(
                "$unchainedId specific weapons",
                c.specificWeaponProficiencyIds,
                u.specificWeaponProficiencyIds,
            )
            assertEquals(
                "$unchainedId tower",
                c.towerShieldProficient,
                u.towerShieldProficient,
            )
        }
        assertSameSkillsAndProfs(UnchainedClasses.BARBARIAN_ID, "barbarian")
        assertSameSkillsAndProfs(UnchainedClasses.MONK_ID, "monk")
        assertSameSkillsAndProfs(UnchainedClasses.ROGUE_ID, "rogue")
    }

    @Test
    fun unchainedSummonerSkillsAndProfs() {
        val s = cls(UnchainedClasses.SUMMONER_ID)
        assertEquals(2, s.skillPointsPerLevel)
        assertEquals(setOf(WeaponProficiency.SIMPLE), s.weaponProficiencyCategories)
        assertEquals(setOf(ArmorProficiency.LIGHT), s.armorProficiencyCategories)
        // Knowledge (all) expanded + core list anchors
        assertTrue("knowledge_planes" in s.classSkills)
        assertTrue("knowledge_dungeoneering" in s.classSkills)
        assertTrue("spellcraft" in s.classSkills)
        assertTrue("use_magic_device" in s.classSkills)
        assertTrue("fly" in s.classSkills)
        assertFalse(ArmorProficiency.SHIELD in s.armorProficiencyCategories)
    }
}

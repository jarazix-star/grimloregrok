package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentArtifactsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id, zero price, and an artifact category`() {
        val ids = UltimateEquipmentArtifacts.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentArtifacts.all.all { it.price == 0.0 })
        assertTrue(
            UltimateEquipmentArtifacts.all.all {
                it.category == MagicItemCategory.ARTIFACT_MINOR || it.category == MagicItemCategory.ARTIFACT_MAJOR
            },
        )
    }

    @Test
    fun `eleven new minor and thirteen new major artifacts, all 12 Core reprints excluded`() {
        val minor = UltimateEquipmentArtifacts.all.filter { it.category == MagicItemCategory.ARTIFACT_MINOR }
        val major = UltimateEquipmentArtifacts.all.filter { it.category == MagicItemCategory.ARTIFACT_MAJOR }
        assertEquals(11, minor.size)
        assertEquals(13, major.size)
        assertEquals(24, UltimateEquipmentArtifacts.all.size)

        val names = UltimateEquipmentArtifacts.all.map { it.name.lowercase() }
        assertTrue("book of infinite spells" !in names)
        assertTrue("deck of many things" !in names)
        assertTrue("philosopher's stone" !in names)
        assertTrue("sphere of annihilation" !in names)
        assertTrue("staff of the magi" !in names)
        assertTrue("talisman of pure good" !in names)
        assertTrue("talisman of the sphere" !in names)
        assertTrue("talisman of ultimate evil" !in names)
        assertTrue("axe of the dwarvish lords" !in names)
        assertTrue("codex of the infinite planes" !in names)
        assertTrue("the orbs of dragonkind" !in names)
        assertTrue("the shadowstaff" !in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentArtifacts.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `slot follows the book's own designation where it specifies one`() {
        val byId = UltimateEquipmentArtifacts.all.associateBy { it.id }
        assertEquals("head", byId.getValue("ue_crown_of_the_iron_king").slot)
        assertEquals("head", byId.getValue("ue_horns_of_naraga").slot)
        assertEquals("armor", byId.getValue("ue_demon_prince_armor").slot)
        assertEquals("shield", byId.getValue("ue_the_shield_of_the_sun").slot)
        assertEquals("none", byId.getValue("ue_monkeys_paw").slot)
    }

    @Test
    fun `destruction method is folded into prerequisites since artifacts cannot be crafted`() {
        val byId = UltimateEquipmentArtifacts.all.associateBy { it.id }
        assertTrue(byId.getValue("ue_bottle_of_the_bound").prerequisites.startsWith("Destroyed"))
        assertTrue(byId.getValue("ue_skullsoul").prerequisites.contains("Cannot be destroyed"))
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentArtifacts.all.associateBy { it.id }

        val jar = byId.getValue("ue_jar_of_dragons_teeth")
        assertEquals(20, jar.casterLevel)
        assertTrue(jar.description.contains("form of the dragon"))

        val castle = byId.getValue("ue_cloud_castle_of_the_storm_king")
        assertEquals("strong (all schools)", castle.auraSchool)
        assertTrue(castle.description.contains("Leadership"))
    }

    @Test
    fun `database is wired with the full artifacts list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentArtifacts.all))
    }
}

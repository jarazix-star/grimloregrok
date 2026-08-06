package com.grimlore.app.content

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentAnimalsTest {

    @Test
    fun `every entry has a unique ue_animal_-prefixed id and zero weight`() {
        val ids = UltimateEquipmentAnimals.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_animal_") })
        assertTrue(UltimateEquipmentAnimals.all.all { it.weight == 0.0 })
    }

    @Test
    fun `spot-checked prices match the source table`() {
        val byId = UltimateEquipmentAnimals.all.associateBy { it.id }
        assertEquals(8000.0, byId.getValue("ue_animal_griffon_combat_trained").cost, 0.0)
        assertEquals(0.03, byId.getValue("ue_animal_cat").cost, 0.0)
        assertEquals(150.0, byId.getValue("ue_animal_camel").cost, 0.0)
    }

    @Test
    fun `range-priced and tons-denominated animals are excluded rather than guessed at`() {
        val names = UltimateEquipmentAnimals.all.map { it.name.lowercase() }
        assertTrue("goat" !in names)
        assertTrue("pig" !in names)
        assertTrue("cattle" !in names)
        assertTrue("sheep" !in names)
        assertTrue("elephant" !in names)
        assertTrue("mastodon" !in names)
    }

    @Test
    fun `ordinary mounts already in Core are not duplicated`() {
        val names = UltimateEquipmentAnimals.all.map { it.name.lowercase() }
        assertTrue("horse, heavy" !in names)
        assertTrue("pony" !in names)
        assertTrue("donkey or mule" !in names)
        assertTrue("dog, guard" !in names)
        assertTrue("dog, riding" !in names)
    }

    @Test
    fun `wired into the assembled database alongside other Ultimate Equipment items`() {
        val rules = defaultRulesDatabase()
        assertEquals("Griffon (combat trained)", rules.items.getValue("ue_animal_griffon_combat_trained").name)
    }
}

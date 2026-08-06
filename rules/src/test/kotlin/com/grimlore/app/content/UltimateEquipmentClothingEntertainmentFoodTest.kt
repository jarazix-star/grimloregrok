package com.grimlore.app.content

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentClothingEntertainmentFoodTest {

    @Test
    fun `Clothing entries have unique prefixed ids and skip Core reprints`() {
        val ids = UltimateEquipmentClothing.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_clothing_") })
        val names = UltimateEquipmentClothing.all.map { it.name.lowercase() }
        assertTrue("cold-weather outfit" !in names)
        assertTrue("hot weather outfit" in names)
    }

    @Test
    fun `Entertainment games entries have unique prefixed ids`() {
        val ids = UltimateEquipmentEntertainment.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_ent_") })
        assertEquals(14, UltimateEquipmentEntertainment.all.size)
    }

    @Test
    fun `Food and Drink entries have unique prefixed ids and skip the Trail rations reprint`() {
        val ids = UltimateEquipmentFoodAndDrink.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_food_") })
        val names = UltimateEquipmentFoodAndDrink.all.map { it.name.lowercase() }
        assertTrue("trail rations" !in names)
        // Race-specific rations are distinct real items, not reprints.
        assertTrue("dwarven trail rations" in names)
        assertTrue("elven trail rations" in names)
    }

    @Test
    fun `spot-checked prices match the source tables`() {
        val clothing = UltimateEquipmentClothing.all.associateBy { it.id }
        assertEquals(20.0, clothing.getValue("ue_clothing_fire_resistant_boots").cost, 0.0)
        val food = UltimateEquipmentFoodAndDrink.all.associateBy { it.id }
        assertEquals(30.0, food.getValue("ue_food_absinthe_bottle").cost, 0.0)
        assertEquals(1.5, food.getValue("ue_food_absinthe_bottle").weight, 0.0)
    }

    @Test
    fun `wired into the assembled database`() {
        val rules = defaultRulesDatabase()
        assertEquals("Tabard", rules.items.getValue("ue_clothing_tabard").name)
        assertEquals("Dice", rules.items.getValue("ue_ent_dice").name)
        assertEquals("Bread", rules.items.getValue("ue_food_bread").name)
    }
}

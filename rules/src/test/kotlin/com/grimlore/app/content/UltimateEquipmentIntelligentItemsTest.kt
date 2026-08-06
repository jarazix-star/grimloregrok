package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentIntelligentItemsTest {

    @Test
    fun `every entry has a unique ue_-prefixed id and INTELLIGENT category`() {
        val ids = UltimateEquipmentIntelligentItems.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentIntelligentItems.all.all { it.category == MagicItemCategory.INTELLIGENT })
    }

    @Test
    fun `fourteen specific intelligent items, completing the entire Ultimate Equipment sourcebook`() {
        assertEquals(14, UltimateEquipmentIntelligentItems.all.size)
        val names = UltimateEquipmentIntelligentItems.all.map { it.name }
        assertTrue("Rod That Should Not Be (Lesser)" in names)
        assertTrue("Rod That Should Not Be (Greater)" in names)
    }

    @Test
    fun `no id collides with an existing Core or prior Ultimate Equipment magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentIntelligentItems.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `slot follows the underlying item's own type`() {
        val byId = UltimateEquipmentIntelligentItems.all.associateBy { it.id }
        assertEquals("armor", byId.getValue("ue_armor_of_the_shadow_lord").slot)
        assertEquals("shield", byId.getValue("ue_shield_of_the_mage").slot)
        assertEquals("headband", byId.getValue("ue_headband_of_the_sage").slot)
        assertEquals("head", byId.getValue("ue_helmet_of_the_golden_general").slot)
        assertEquals("ring", byId.getValue("ue_obsession_ring").slot)
        assertEquals("none", byId.getValue("ue_singing_sword").slot)
    }

    @Test
    fun `Chomper is priced as a cursed find rather than a purchasable item`() {
        val chomper = UltimateEquipmentIntelligentItems.all.single { it.id == "ue_chomper" }
        assertEquals(0.0, chomper.price, 0.0)
        assertTrue(chomper.prerequisites.startsWith("Cursed variant of"))
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentIntelligentItems.all.associateBy { it.id }

        val sword = byId.getValue("ue_singing_sword")
        assertEquals(165315.0, sword.price, 0.0)
        assertEquals(14, sword.casterLevel)
        assertTrue(sword.description.contains("keen dancing longsword"))

        val greaterRod = byId.getValue("ue_rod_that_should_not_be_greater")
        assertEquals(40000.0, greaterRod.price, 0.0)
        assertTrue(greaterRod.description.contains("four tentacles"))
    }

    @Test
    fun `database is wired with the full intelligent items list`() {
        val rules = defaultRulesDatabase()
        assertTrue(rules.magicItems.values.containsAll(UltimateEquipmentIntelligentItems.all))
    }
}

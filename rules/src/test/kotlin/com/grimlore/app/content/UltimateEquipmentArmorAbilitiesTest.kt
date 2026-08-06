package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentArmorAbilitiesTest {

    @Test
    fun `every entry has a unique ue_-prefixed id and correct category`() {
        val ids = UltimateEquipmentArmorAbilities.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentArmorAbilities.all.all { it.category == MagicItemCategory.ARMOR_ABILITY })
    }

    @Test
    fun `no id collides with an existing Core magic item id`() {
        val rules = defaultRulesDatabase()
        // The wiring itself (a single associateBy map) would silently let a colliding id
        // overwrite Core's version; this proves every new id actually resolves to the new
        // ARMOR_ABILITY entry rather than something pre-existing.
        for (item in UltimateEquipmentArmorAbilities.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `exact Core reprints are not duplicated`() {
        val names = UltimateEquipmentArmorAbilities.all.map { it.name.lowercase() }
        assertTrue("animated" !in names)
        assertTrue("bashing" !in names)
        assertTrue("wild" !in names)
        assertTrue("undead controlling" !in names)
    }

    @Test
    fun `Expeditious is excluded rather than guessed at`() {
        assertTrue(UltimateEquipmentArmorAbilities.all.none { it.name.equals("Expeditious", ignoreCase = true) })
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentArmorAbilities.all.associateBy { it.id }
        val righteous = byId.getValue("ue_righteous")
        assertEquals(27000.0, righteous.price, 0.0)
        assertEquals(10, righteous.casterLevel)
        assertEquals("moderate transmutation", righteous.auraSchool)

        val jousting = byId.getValue("ue_jousting")
        assertEquals(3750.0, jousting.price, 0.0)

        val bashingEquivalent = byId.getValue("ue_impervious")
        assertEquals(1, bashingEquivalent.bonusEquivalent)
    }

    @Test
    fun `same-named armor and weapon abilities get distinct ids rather than colliding`() {
        // Core's weapon-ability "Spell Storing" (id "spell_storing") and this armor-ability
        // "Spell Storing (Armor)" (id "ue_spell_storing_armor") share a display name but are
        // mechanically different items - confirm both resolve independently.
        val rules = defaultRulesDatabase()
        val weaponVersion = rules.magicItems.getValue("spell_storing")
        val armorVersion = rules.magicItems.getValue("ue_spell_storing_armor")
        assertEquals(MagicItemCategory.WEAPON_ABILITY, weaponVersion.category)
        assertEquals(MagicItemCategory.ARMOR_ABILITY, armorVersion.category)
    }
}

package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateEquipmentWeaponAbilitiesTest {

    @Test
    fun `every entry has a unique ue_-prefixed id and correct category`() {
        val ids = UltimateEquipmentWeaponAbilities.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.startsWith("ue_") })
        assertTrue(UltimateEquipmentWeaponAbilities.all.all { it.category == MagicItemCategory.WEAPON_ABILITY })
    }

    @Test
    fun `no id collides with an existing Core or armor-ability magic item id`() {
        val rules = defaultRulesDatabase()
        for (item in UltimateEquipmentWeaponAbilities.all) {
            assertEquals(item.category, rules.magicItems.getValue(item.id).category)
            assertEquals(item.name, rules.magicItems.getValue(item.id).name)
        }
    }

    @Test
    fun `exact Core reprints are not duplicated`() {
        val names = UltimateEquipmentWeaponAbilities.all.map { it.name.lowercase() }
        assertTrue("anarchic" !in names)
        assertTrue("keen" !in names)
        assertTrue("vorpal" !in names)
        assertTrue("flaming" !in names)
    }

    @Test
    fun `same-named armor and weapon abilities get distinct ids rather than colliding`() {
        val rules = defaultRulesDatabase()
        val armorBenevolent = rules.magicItems.getValue("ue_benevolent")
        val weaponBenevolent = rules.magicItems.getValue("ue_benevolent_weapon")
        assertEquals(MagicItemCategory.ARMOR_ABILITY, armorBenevolent.category)
        assertEquals(MagicItemCategory.WEAPON_ABILITY, weaponBenevolent.category)

        val armorImpervious = rules.magicItems.getValue("ue_impervious")
        val weaponImpervious = rules.magicItems.getValue("ue_impervious_weapon")
        assertEquals(MagicItemCategory.ARMOR_ABILITY, armorImpervious.category)
        assertEquals(MagicItemCategory.WEAPON_ABILITY, weaponImpervious.category)

        // Glamered exists a third time too: Core's own armor-ability "glamered".
        val coreGlameredArmor = rules.magicItems.getValue("glamered")
        val weaponGlamered = rules.magicItems.getValue("ue_glamered_weapon")
        assertEquals(MagicItemCategory.ARMOR_ABILITY, coreGlameredArmor.category)
        assertEquals(MagicItemCategory.WEAPON_ABILITY, weaponGlamered.category)
    }

    @Test
    fun `spot-checked stats match the source text`() {
        val byId = UltimateEquipmentWeaponAbilities.all.associateBy { it.id }
        val dueling = byId.getValue("ue_dueling")
        assertEquals(14000.0, dueling.price, 0.0)
        assertEquals(5, dueling.casterLevel)

        val vorpalLike = byId.getValue("ue_nullifying")
        assertEquals(3, vorpalLike.bonusEquivalent)
        assertEquals(12, vorpalLike.casterLevel)
    }
}

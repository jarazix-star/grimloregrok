package com.grimlore.app.engine

import com.grimlore.app.content.CoreClasses
import com.grimlore.app.content.CoreItems
import com.grimlore.app.content.CoreRaces
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.EquipmentEntry
import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.RulesDatabase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SpecialMaterialEngineTest {
    private val rules = RulesDatabase(
        classes = CoreClasses.all.associateBy { it.id },
        archetypes = emptyMap(), classFeatures = emptyMap(), feats = emptyMap(), spells = emptyMap(),
        races = CoreRaces.all.associateBy { it.id }, skills = emptyMap(),
        items = CoreItems.all.associateBy { it.id }, mythicPaths = emptyMap(), mythicPowers = emptyMap(),
    )

    private fun fighter(equipment: List<EquipmentEntry>) = Character(
        id = "materials", name = "Materials", alignment = Alignment.TRUE_NEUTRAL, raceId = "human",
        baseAbilityScores = AbilityScores(mapOf(
            Ability.STR to 18, Ability.DEX to 18, Ability.CON to 12,
            Ability.INT to 10, Ability.WIS to 10, Ability.CHA to 10,
        )),
        levels = listOf(CharacterLevel(1, "fighter")),
        equipment = equipment,
    )

    @Test
    fun `material legality follows the item's primary construction`() {
        val longsword = rules.items.getValue("longsword")
        val quarterstaff = rules.items.getValue("quarterstaff")
        val leather = rules.items.getValue("leather_armor")
        val fullPlate = rules.items.getValue("full_plate")

        assertEquals(
            setOf("adamantine", "cold_iron", "mithral", "alchemical_silver"),
            SpecialMaterialEngine.availableFor(longsword).map { it.id }.toSet(),
        )
        assertEquals(setOf("darkwood"), SpecialMaterialEngine.availableFor(quarterstaff).map { it.id }.toSet())
        assertTrue(SpecialMaterialEngine.availableFor(leather).isEmpty())
        assertEquals(
            setOf("adamantine", "dragonhide", "mithral"),
            SpecialMaterialEngine.availableFor(fullPlate).map { it.id }.toSet(),
        )
        assertNull(SpecialMaterialEngine.profile(quarterstaff, SpecialMaterialEngine.ADAMANTINE))
    }

    @Test
    fun `core weapon material prices and combat properties are exact`() {
        val longsword = rules.items.getValue("longsword") as ItemDef.Weapon
        val dagger = rules.items.getValue("dagger") as ItemDef.Weapon
        val greatsword = rules.items.getValue("greatsword") as ItemDef.Weapon

        val adamantine = SpecialMaterialEngine.profile(longsword, SpecialMaterialEngine.ADAMANTINE)!!
        assertEquals(3_015.0, adamantine.marketPriceGp, 0.0)
        assertEquals(20, adamantine.ignoresHardnessBelow)
        assertEquals(setOf("adamantine"), adamantine.drBypassMaterials)
        assertEquals(1, adamantine.attackBonus)

        assertEquals(30.0, SpecialMaterialEngine.profile(longsword, SpecialMaterialEngine.COLD_IRON)!!.marketPriceGp, 0.0)
        assertEquals(105.0, SpecialMaterialEngine.profile(longsword, SpecialMaterialEngine.ALCHEMICAL_SILVER)!!.marketPriceGp, 0.0)
        assertEquals(22.0, SpecialMaterialEngine.profile(dagger, SpecialMaterialEngine.ALCHEMICAL_SILVER)!!.marketPriceGp, 0.0)
        assertEquals(230.0, SpecialMaterialEngine.profile(greatsword, SpecialMaterialEngine.ALCHEMICAL_SILVER)!!.marketPriceGp, 0.0)
        assertEquals(-1, SpecialMaterialEngine.profile(longsword, SpecialMaterialEngine.ALCHEMICAL_SILVER)!!.damagePenalty)
    }

    @Test
    fun `mithral and adamantine armor alter every derived armor field`() {
        val fullPlate = rules.items.getValue("full_plate") as ItemDef.Armor
        val mithral = SpecialMaterialEngine.profile(fullPlate, SpecialMaterialEngine.MITHRAL)!!
        assertEquals(10_500.0, mithral.marketPriceGp, 0.0)
        assertEquals(25.0, mithral.weight, 0.0)
        assertEquals(-3, mithral.armorCheckPenalty)
        assertEquals(3, mithral.maxDex)
        assertEquals(25, mithral.arcaneSpellFailure)
        assertEquals(ArmorProficiency.MEDIUM, mithral.movementArmorCategory)

        val adamantine = SpecialMaterialEngine.profile(fullPlate, SpecialMaterialEngine.ADAMANTINE)!!
        assertEquals(16_500.0, adamantine.marketPriceGp, 0.0)
        assertEquals(3, adamantine.damageReduction?.amount)
        assertEquals("-", adamantine.damageReduction?.bypass)

        val dragonhide = SpecialMaterialEngine.profile(fullPlate, SpecialMaterialEngine.DRAGONHIDE)!!
        assertEquals(3_300.0, dragonhide.marketPriceGp, 0.0)
    }

    @Test
    fun `darkwood shield and mithral sheet calculations use effective values`() {
        val woodenShield = rules.items.getValue("light_wooden_shield") as ItemDef.Armor
        val darkwood = SpecialMaterialEngine.profile(woodenShield, SpecialMaterialEngine.DARKWOOD)!!
        assertEquals(203.0, darkwood.marketPriceGp, 0.0)
        assertEquals(2.5, darkwood.weight, 0.0)
        assertEquals(0, darkwood.armorCheckPenalty)

        val sheet = computeCharacterSheet(
            fighter(listOf(EquipmentEntry("full_plate", equipped = true, specialMaterialId = SpecialMaterialEngine.MITHRAL))),
            rules,
        )
        assertEquals(25.0, sheet.encumbrance.carriedWeight, 0.0)
        assertEquals(22, sheet.armorClass.normal)
        assertEquals(25, sheet.arcaneSpellFailureChance)
        assertEquals(20, sheet.speed)
    }

    @Test
    fun `adamantine armor contributes typed damage reduction only while equipped`() {
        val equipped = computeCharacterSheet(
            fighter(listOf(EquipmentEntry("full_plate", equipped = true, specialMaterialId = SpecialMaterialEngine.ADAMANTINE))),
            rules,
        )
        val packed = computeCharacterSheet(
            fighter(listOf(EquipmentEntry("full_plate", equipped = false, specialMaterialId = SpecialMaterialEngine.ADAMANTINE))),
            rules,
        )
        assertTrue(equipped.damageReductions.any { it.amount == 3 && it.bypass == "-" })
        assertFalse(packed.damageReductions.any { it.amount == 3 && it.bypass == "-" })
    }

    @Test
    fun `cold iron magic pricing applies its surcharge once`() {
        val longsword = rules.items.getValue("longsword")
        val price = computeMagicArmsArmorPrice(
            longsword,
            enhancementBonus = 1,
            abilities = emptyList(),
            specialMaterialId = SpecialMaterialEngine.COLD_IRON,
        )
        assertTrue(price.isValid)
        assertEquals(4_330.0, price.marketPriceGp, 0.0)
        assertEquals(2_330.0, price.craftingCostGp, 0.0)
        assertNotNull(SpecialMaterialEngine.profile(longsword, SpecialMaterialEngine.COLD_IRON))
    }
}

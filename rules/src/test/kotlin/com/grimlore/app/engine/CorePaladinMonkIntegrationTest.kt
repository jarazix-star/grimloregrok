package com.grimlore.app.engine

import com.grimlore.app.content.PaladinMercies
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.EquipmentEntry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CorePaladinMonkIntegrationTest {
    private val rules = defaultRulesDatabase()

    private fun character(classId: String, level: Int, wis: Int = 10, cha: Int = 10) = Character(
        id = "core-$classId-$level",
        name = "Core $classId",
        alignment = Alignment.LAWFUL_GOOD,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            Ability.entries.associateWith { ability ->
                when (ability) {
                    Ability.WIS -> wis
                    Ability.CHA -> cha
                    Ability.DEX -> 14
                    else -> 10
                }
            },
        ),
        levels = (1..level).map { CharacterLevel(level = it, classId = classId) },
    )

    @Test
    fun `paladin progression reaches the sheet defenses actions and resources`() {
        val paladin = character("paladin", 20, cha = 18)
        val sheet = computeCharacterSheet(paladin, rules)

        assertEquals(7, sheet.paladinSmiteEvilUsesPerDay)
        assertEquals(14, sheet.paladinLayOnHandsUsesPerDay)
        assertEquals(10, sheet.paladinLayOnHandsHealDice)
        assertEquals(10, sheet.paladinChannelEnergyDice)
        assertEquals(24, sheet.paladinChannelEnergyDc)
        assertEquals(6, sheet.paladinDivineBondEnhancementBonus)
        assertEquals(4, sheet.paladinDivineBondUsesPerDay)
        assertTrue(sheet.paladinWeaponsCountAsGoodAligned)
        assertTrue(sheet.damageReductions.any { it.amount == 10 && it.bypass == "evil" })

        val actions = sheet.classOptionActions.associateBy { it.id }
        assertNotNull(actions["paladin_lay_on_hands"])
        assertEquals(2, actions.getValue("paladin_channel_positive_energy").resourceCost)
        assertNotNull(actions["paladin_divine_bond"])

        val resources = computeTrackedResourceDefinitions(paladin, sheet, rules).associateBy { it.id }
        assertEquals(14, resources.getValue("paladin_lay_on_hands").maximum)
        assertEquals(4, resources.getValue("paladin_divine_bond").maximum)
    }

    @Test
    fun `paladin mercy grant validates at its acquisition level`() {
        val paladin = character("paladin", 3).copy(
            levels = (1..3).map { level ->
                CharacterLevel(
                    level = level,
                    classId = "paladin",
                    selections = if (level == 3) {
                        mapOf(PaladinMercies.MERCY_POOL to mapOf("paladin_mercy_fatigued" to 1))
                    } else emptyMap(),
                )
            },
        )
        assertTrue(computeSelectionViolations(paladin, rules).isEmpty())
    }

    @Test
    fun `monk progression reaches armor class movement attacks defenses actions and resources`() {
        val monk = character("monk", 20, wis = 18)
        val sheet = computeCharacterSheet(monk, rules)

        assertEquals("2d10", sheet.monkUnarmedDamageDie)
        assertEquals(9, sheet.monkAcBonus)
        assertEquals(21, sheet.armorClass.normal)
        assertEquals(21, sheet.armorClass.touch)
        assertEquals(19, sheet.armorClass.flatFooted)
        assertEquals(60, sheet.monkFastMovementBonus)
        assertEquals(90, sheet.speed)
        assertEquals(24, sheet.monkStunningFistDc)
        assertEquals(20, sheet.monkStunningFistUsesPerDay)
        assertEquals(20, sheet.monkWholenessOfBodyHealing)
        assertEquals(24, sheet.monkQuiveringPalmDc)
        assertEquals(30, sheet.spellResistance)
        assertTrue(sheet.monkSlowFallUnlimited)
        assertTrue(sheet.naturalAttacks.any { it.name == "Unarmed Strike" && it.damage == "2d10" })

        val actions = sheet.classOptionActions.associateBy { it.id }
        assertNotNull(actions["monk_stunning_fist"])
        assertEquals(2, actions.getValue("monk_wholeness_of_body").resourceCost)
        assertNotNull(actions["monk_quivering_palm"])

        val resources = computeTrackedResourceDefinitions(monk, sheet, rules).associateBy { it.id }
        assertEquals(20, resources.getValue("monk_stunning_fist").maximum)
        assertEquals(1, resources.getValue("monk_quivering_palm").maximum)
    }

    @Test
    fun `armor suppresses core monk armor class and fast movement bonuses`() {
        val armored = character("monk", 8, wis = 18).copy(
            equipment = listOf(EquipmentEntry(itemId = "chain_shirt", equipped = true)),
        )
        val sheet = computeCharacterSheet(armored, rules)
        assertEquals(0, sheet.monkAcBonus)
        assertEquals(0, sheet.monkFastMovementBonus)
        assertFalse(sheet.speed > 30)
    }
}

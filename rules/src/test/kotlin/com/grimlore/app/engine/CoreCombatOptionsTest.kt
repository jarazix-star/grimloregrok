package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.content.withElephantInTheRoomRules
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.HandSlot
import org.junit.Assert.assertEquals
import org.junit.Test

class CoreCombatOptionsTest {
    @Test
    fun `ordinary combat option scale matches core and Hero Lab at BAB 15`() {
        val rules = defaultRulesDatabase()
        val base = fighter15()
        val normal = computeCharacterSheet(base, rules)
        val active = computeCharacterSheet(
            base.copy(powerAttackActive = true, deadlyAimActive = true, combatExpertiseActive = true),
            rules,
        )

        assertEquals(4, active.powerAttackPenalty)
        assertEquals(4, active.deadlyAimPenalty)
        assertEquals(8, active.deadlyAimDamageBonus)
        assertEquals(4, active.combatExpertisePenalty)
        assertEquals(4, active.combatExpertiseAcBonus)
        assertEquals(normal.combatManeuverBonus - 8, active.combatManeuverBonus)
        assertEquals(normal.armorClass.normal + 4, active.armorClass.normal)
        assertEquals(normal.armorClass.touch + 4, active.armorClass.touch)
        assertEquals(normal.armorClass.flatFooted, active.armorClass.flatFooted)
    }

    @Test
    fun `ordinary toggles require their feats and are replaced by Elephant options`() {
        val rules = defaultRulesDatabase()
        val toggledWithoutFeats = fighter15(featIds = emptyList()).copy(
            powerAttackActive = true,
            deadlyAimActive = true,
            combatExpertiseActive = true,
        )
        val absent = computeCharacterSheet(toggledWithoutFeats, rules)
        assertEquals(0, absent.powerAttackPenalty)
        assertEquals(0, absent.deadlyAimPenalty)
        assertEquals(0, absent.combatExpertisePenalty)

        val elephant = computeCharacterSheet(
            fighter15().copy(
                powerAttackActive = true,
                deadlyAimActive = true,
                combatExpertiseActive = true,
            ),
            withElephantInTheRoomRules(rules),
        )
        assertEquals(0, elephant.powerAttackPenalty)
        assertEquals(0, elephant.deadlyAimPenalty)
        assertEquals(0, elephant.combatExpertisePenalty)
    }

    @Test
    fun `combat expertise dodge bonus is lost while flat footed`() {
        val sheet = computeCharacterSheet(
            fighter15().copy(combatExpertiseActive = true, activeConditions = setOf("flat_footed")),
            defaultRulesDatabase(),
        )
        assertEquals(4, sheet.combatExpertisePenalty)
        assertEquals(0, sheet.combatExpertiseAcBonus)
    }

    @Test
    fun `core scaling thresholds and power attack grip multipliers are exact`() {
        assertEquals(0, coreCombatOptionStep(0))
        assertEquals(1, coreCombatOptionStep(1))
        assertEquals(1, coreCombatOptionStep(3))
        assertEquals(2, coreCombatOptionStep(4))
        assertEquals(4, coreCombatOptionStep(15))
        assertEquals(5, coreCombatOptionStep(16))
        assertEquals(6, coreCombatOptionStep(20))
        assertEquals(12, powerAttackWeaponDamageBonus(4, melee = true, HandSlot.BOTH))
        assertEquals(8, powerAttackWeaponDamageBonus(4, melee = true, HandSlot.MAIN))
        assertEquals(4, powerAttackWeaponDamageBonus(4, melee = true, HandSlot.OFF))
        assertEquals(0, powerAttackWeaponDamageBonus(4, melee = false, HandSlot.MAIN))
        assertEquals(8, deadlyAimWeaponDamageBonus(4, ranged = true))
        assertEquals(0, deadlyAimWeaponDamageBonus(4, ranged = false))
    }

    private fun fighter15(
        featIds: List<String> = listOf("power_attack", "deadly_aim", "combat_expertise"),
    ): Character = Character(
        id = "core-combat-options",
        name = "Core Combat Options",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 14 }),
        levels = (1..15).map { level ->
            CharacterLevel(
                level = level,
                classId = "fighter",
                featChoices = if (level == 1) featIds.map { FeatChoice(FeatSlotType.REGULAR, it) } else emptyList(),
            )
        },
    )
}

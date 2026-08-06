package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.ArchetypeMechanicsDef
import com.grimlore.app.model.ArchetypeModifierRule
import com.grimlore.app.model.ArchetypeValueFormula
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.StatTarget
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FighterArchetypeIntegrationTest {
    private val baseRules = defaultRulesDatabase()

    private fun fighter(archetypeId: String, level: Int, contexts: Set<ModifierCondition> = emptySet()) = Character(
        id = "$archetypeId-$level",
        name = "Archetype Fighter",
        alignment = Alignment.LAWFUL_GOOD,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
        levels = (1..level).map { characterLevel ->
            CharacterLevel(
                level = characterLevel,
                classId = "fighter",
                archetypeIds = if (characterLevel == 1) setOf(archetypeId) else emptySet(),
            )
        },
        enabledModifierContexts = contexts,
    )

    @Test
    fun `archer passive and ranged defense modifiers flow through the sheet`() {
        val baseline = computeCharacterSheet(fighter("fighter_archer", 13).copy(
            levels = (1..13).map { CharacterLevel(level = it, classId = "fighter") },
        ), baseRules)
        val off = computeCharacterSheet(fighter("fighter_archer", 13), baseRules)
        val on = computeCharacterSheet(
            fighter("fighter_archer", 13, setOf(ModifierCondition.AGAINST_RANGED_WEAPON)),
            baseRules,
        )

        assertEquals(3, off.skills.getValue("perception").total - baseline.skills.getValue("perception").total)
        assertEquals(baseline.armorClass.normal, off.armorClass.normal)
        assertEquals(2, on.armorClass.normal - off.armorClass.normal)
        assertTrue(ModifierCondition.AGAINST_RANGED_WEAPON in off.availableModifierContexts)
    }

    @Test
    fun `fighter maneuver archetypes expose contextual CMB and CMD bonuses`() {
        val phalanx = computeCharacterSheet(fighter("fighter_phalanx_soldier", 6), baseRules)
        assertEquals(2, phalanx.conditionalCmdBonusByContext[ModifierCondition.AGAINST_BULL_RUSH])
        assertEquals(2, phalanx.conditionalCmdBonusByContext[ModifierCondition.AGAINST_OVERRUN])
        assertEquals(2, phalanx.conditionalCmdBonusByContext[ModifierCondition.AGAINST_TRIP])

        val freeHand = computeCharacterSheet(fighter("fighter_free_hand_fighter", 6), baseRules)
        assertEquals(2, freeHand.conditionalCmbBonusByContext[ModifierCondition.AGAINST_DISARM])
        assertEquals(2, freeHand.conditionalCmdBonusByContext[ModifierCondition.AGAINST_DISARM])
    }

    @Test
    fun `shield and mounted archetype bonuses remain off until their context is enabled`() {
        val shieldOff = computeCharacterSheet(fighter("fighter_shielded_fighter", 19), baseRules)
        val shieldOn = computeCharacterSheet(
            fighter("fighter_shielded_fighter", 19, setOf(ModifierCondition.WIELDING_SHIELD)),
            baseRules,
        )
        assertFalse(shieldOff.damageReductions.any { it.amount == 5 && it.bypass == "-" })
        assertTrue(shieldOn.damageReductions.any { it.amount == 5 && it.bypass == "-" })

        val mountOff = computeCharacterSheet(fighter("fighter_roughrider", 9), baseRules)
        val mountOn = computeCharacterSheet(
            fighter("fighter_roughrider", 9, setOf(ModifierCondition.MOUNTED)),
            baseRules,
        )
        assertEquals(0, mountOff.activeEffectAttackBonus)
        assertEquals(2, mountOn.activeEffectAttackBonus)
        assertEquals(2, mountOn.activeEffectDamageBonus)
    }

    @Test
    fun `declarative archetype conditional modifiers use the same context gate`() {
        val rules = baseRules.copy(
            archetypeMechanics = baseRules.archetypeMechanics + (
                "fighter_archer" to ArchetypeMechanicsDef(
                    archetypeId = "fighter_archer",
                    modifiers = listOf(
                        ArchetypeModifierRule(
                            minimumLevel = 1,
                            target = StatTarget.INITIATIVE,
                            amount = ArchetypeValueFormula(base = 3),
                            condition = ModifierCondition.MOUNTED,
                        ),
                    ),
                    provenance = "test fixture",
                )
                ),
        )
        val off = computeCharacterSheet(fighter("fighter_archer", 1), rules)
        val on = computeCharacterSheet(fighter("fighter_archer", 1, setOf(ModifierCondition.MOUNTED)), rules)
        assertEquals(0, off.initiative)
        assertEquals(3, on.initiative)
        assertTrue(ModifierCondition.MOUNTED in off.availableModifierContexts)
    }
}

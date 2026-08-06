package com.grimlore.app.engine

import com.grimlore.app.content.MindbladeSpellcasting
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MindbladeEngineTest {
    private val rules = defaultRulesDatabase()

    private fun mindblade(level: Int, intelligence: Int = 18) = Character(
        id = "mindblade-engine-$level",
        name = "Mindblade Engine",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { if (it == Ability.INT) intelligence else 12 }),
        levels = (1..level).map { classLevel ->
            CharacterLevel(
                level = classLevel,
                classId = "magus",
                archetypeIds = if (classLevel == 1) setOf(MindbladeSpellcasting.ARCHETYPE_ID) else emptySet(),
            )
        },
    )

    @Test
    fun `psychic pool and enhancement progression match Mindblade levels`() {
        assertEquals(1, MindbladeEngine.poolMaximum(1, -2))
        assertEquals(14, MindbladeEngine.poolMaximum(20, 4))
        assertEquals(listOf(1, 2, 3, 4, 5), listOf(1, 3, 6, 9, 12).map(MindbladeEngine::baseEnhancement))
        assertEquals(0, MindbladeEngine.specialAbilityOnlyBonus(14))
        assertEquals(1, MindbladeEngine.specialAbilityOnlyBonus(15))
        assertEquals(2, MindbladeEngine.specialAbilityOnlyBonus(18))
        assertEquals(3, MindbladeEngine.dualWeaponEnhancement(12))
    }

    @Test
    fun `computed sheet exposes tracked psychic pool and source-correct manifest actions`() {
        val character = mindblade(18)
        val sheet = computeCharacterSheet(character, rules)
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        assertTrue("resource ids=${pools.map { it.id }}", pools.any { it.id == MindbladeEngine.RESOURCE_ID })
        val pool = pools.single { it.id == MindbladeEngine.RESOURCE_ID }

        assertEquals(13, pool.maximum)
        assertFalse(pools.any { it.id == "magus_arcane_pool" })
        val actionIds = sheet.classOptionActions.map { it.id }
        assertTrue("action ids=$actionIds", "mindblade_manifest_light" in actionIds)
        val light = sheet.classOptionActions.single { it.id == "mindblade_manifest_light" }
        assertEquals("Swift", light.action)
        assertEquals(1, light.resourceCost)
        assertTrue(light.effect.contains("+5 enhancement"))
        assertTrue(light.effect.contains("+2 special-ability-only"))
        val dual = sheet.classOptionActions.single { it.id == "mindblade_dual_weapons" }
        assertTrue(dual.effect.contains("+3 enhancement"))
        assertEquals(6, sheet.classOptionActions.single { it.id == "mindblade_dual_manifest_two_handed" }.resourceCost)
        assertEquals(0, sheet.classOptionActions.single { it.id == "mindblade_dismiss_weapon" }.resourceCost)
    }

    @Test
    fun `ordinary Magus receives neither Mindblade pool nor actions`() {
        val ordinary = mindblade(8).copy(
            levels = (1..8).map { CharacterLevel(level = it, classId = "magus") },
        )
        val sheet = computeCharacterSheet(ordinary, rules)

        assertFalse(computeTrackedResourceDefinitions(ordinary, sheet, rules).any { it.id == MindbladeEngine.RESOURCE_ID })
        assertTrue(sheet.classOptionActions.none { it.category == "Mindblade" })
    }
}

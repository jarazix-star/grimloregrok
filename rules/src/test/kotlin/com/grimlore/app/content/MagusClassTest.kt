package com.grimlore.app.content

import com.grimlore.app.engine.computeCharacterSheet
import com.grimlore.app.engine.computeTrackedResourceDefinitions
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MagusClassTest {
    private val rules = defaultRulesDatabase()

    private fun magus(levels: Int, intScore: Int = 16) = Character(
        id = "magus-test",
        name = "Blade Mage",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            Ability.entries.associateWith { if (it == Ability.INT) intScore else 10 },
        ),
        levels = (1..levels).map { CharacterLevel(it, "magus") },
    )

    @Test
    fun `magus class registered with spell table and features`() {
        val def = rules.classes.getValue("magus")
        assertEquals("Magus", def.name)
        assertNotNull(def.spellsPerDayTable[1])
        assertTrue(rules.classFeatures.containsKey("magus_arcane_pool"))
        assertTrue(rules.classFeatures.containsKey("magus_spellstrike"))
        assertTrue(rules.classFeatures.containsKey("magus_true_magus"))
        assertTrue(rules.effects.containsKey("magus_arcane_weapon"))
        assertTrue(rules.selectableOptions.values.any { it.poolId == "magus_arcana" })
    }

    @Test
    fun `arcane pool is half level plus intelligence`() {
        // Level 6, Int 16 (+3): max = 3 + 3 = 6
        val character = magus(6, intScore = 16)
        val sheet = computeCharacterSheet(character, rules)
        val pool = computeTrackedResourceDefinitions(character, sheet, rules)
            .single { it.id == "magus_arcane_pool" }
        assertEquals(6, pool.maximum)
    }

    @Test
    fun `level 20 grants true magus and all arcana slots`() {
        val character = magus(20)
        val sheet = computeCharacterSheet(character, rules)
        assertTrue("magus_true_magus" in sheet.classFeatures)
        assertTrue("magus_greater_spell_access" in sheet.classFeatures)
        assertTrue("magus_spellstrike" in sheet.classFeatures)
        assertEquals(6, sheet.classFeatures.count { it == "magus_arcana" })
    }
}

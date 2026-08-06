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

class GunslingerClassTest {
    private val rules = defaultRulesDatabase()

    private fun gunslinger(levels: Int, wis: Int = 14) = Character(
        id = "gs-test",
        name = "Gritty",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            Ability.entries.associateWith { if (it == Ability.WIS) wis else 10 },
        ),
        levels = (1..levels).map { CharacterLevel(it, "gunslinger") },
    )

    @Test
    fun `gunslinger class and features are registered`() {
        assertNotNull(rules.classes["gunslinger"])
        assertEquals("Gunslinger", rules.classes.getValue("gunslinger").name)
        assertTrue(rules.classFeatures.containsKey("gunslinger_grit"))
        assertTrue(rules.classFeatures.containsKey("gunslinger_deed_deadeye"))
        assertTrue(rules.classFeatures.containsKey("gunslinger_true_grit"))
        assertTrue(rules.effects.containsKey("gunslinger_dodge_move"))
        assertTrue(rules.selectableOptions.values.any { it.poolId == "gunslinger_gun_training" })
    }

    @Test
    fun `level 1 grants grit pool equal to wisdom modifier`() {
        val character = gunslinger(1, wis = 16) // +3
        val sheet = computeCharacterSheet(character, rules)
        assertTrue("gunslinger_grit" in sheet.classFeatures)
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        val grit = pools.single { it.id == "gunslinger_grit" }
        assertEquals(3, grit.maximum)
    }

    @Test
    fun `nimble applies highest dodge bonus only`() {
        val character = gunslinger(10) // nimble +3 at 10th
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.any { it.startsWith("gunslinger_nimble_") })
        // Base 10 + Dex 0 + nimble 3 = at least 13 AC contribution from nimble
        // Human base AC is 10; nimble +3 dodge
        assertTrue("AC should include nimble", sheet.armorClass.normal >= 13)
    }

    @Test
    fun `full progression reaches true grit and all deed tiers`() {
        val character = gunslinger(20)
        val sheet = computeCharacterSheet(character, rules)
        assertTrue("gunslinger_true_grit" in sheet.classFeatures)
        assertTrue("gunslinger_deed_deaths_shot" in sheet.classFeatures)
        assertTrue("gunslinger_nimble_5" in sheet.classFeatures)
        assertTrue("gunslinger_gun_training_4" in sheet.classFeatures)
    }
}

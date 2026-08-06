package com.grimlore.app.engine

import com.grimlore.app.content.RogueTalents
import com.grimlore.app.content.UnchainedClasses
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.Prerequisite
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RogueEngineTest {
    private val rules by lazy { defaultRulesDatabase() }

    private fun rogue(level: Int, selections: Map<Int, String> = emptyMap()) = Character(
        id = "rogue-$level",
        name = "Core Rogue",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            Ability.entries.associateWith { ability -> if (ability == Ability.INT) 14 else 12 },
        ),
        levels = (1..level).map { characterLevel ->
            CharacterLevel(
                level = characterLevel,
                classId = "rogue",
                selections = selections[characterLevel]?.let { optionId ->
                    mapOf("rogue_talent_pick" to mapOf(optionId to 1))
                }.orEmpty(),
            )
        },
    )

    @Test
    fun `magic and dispelling talents carry their published prerequisites`() {
        val byId = RogueTalents.all.associateBy { it.id }
        assertTrue(byId.getValue("rogue_talent_minor_magic").prerequisites.contains(Prerequisite.MinAbilityScore(Ability.INT, 10)))
        assertTrue(byId.getValue("rogue_talent_major_magic").prerequisites.contains(Prerequisite.MinAbilityScore(Ability.INT, 11)))
        assertTrue(byId.getValue("rogue_talent_major_magic").prerequisites.contains(Prerequisite.HasSelection("rogue_talent_minor_magic")))
        assertTrue(byId.getValue("rogue_advanced_talent_dispelling_attack").prerequisites.contains(Prerequisite.HasSelection("rogue_talent_major_magic")))
    }

    @Test
    fun `published repeatable talents are not rejected as duplicate picks`() {
        val character = rogue(
            4,
            mapOf(2 to "rogue_talent_combat_trick", 4 to "rogue_talent_combat_trick"),
        )
        val violations = computeSelectionViolations(character, rules)
        assertFalse(violations.any { it.optionId == "rogue_talent_combat_trick" && "cannot be selected more than once" in it.message })
    }

    @Test
    fun `trapfinding grants its published minimum one at first level`() {
        val features = setOf("rogue_trapfinding")
        assertEquals(1, RogueEngine.trapfindingBonus(features, coreRogueLevel = 1, unchainedRogueLevel = 0))
        val modifiers = RogueEngine.modifiers(features, coreRogueLevel = 1, unchainedRogueLevel = 0)
        assertEquals(
            setOf("perception", "disable_device"),
            modifiers.filter { it.condition == com.grimlore.app.model.ModifierCondition.AGAINST_TRAPS }
                .mapNotNull { it.skillId }
                .toSet(),
        )
        assertTrue(modifiers.filter { it.skillId != null }.all { it.amount == 1 })
    }

    @Test
    fun `improved evasion advanced talent sets the actual sheet defense flag`() {
        val sheet = computeCharacterSheet(
            rogue(10, mapOf(10 to "rogue_advanced_talent_improved_evasion")),
            rules,
        )
        assertTrue(sheet.evasion)
        assertTrue(sheet.improvedEvasion)
        assertTrue(sheet.classOptionActions.any {
            it.id == "rogue_advanced_talent_improved_evasion" && "helpless" in it.effect
        })
    }

    @Test
    fun `advanced talent actions expose exact triggers and dynamic values`() {
        val cripple = RogueEngine.talentAction("rogue_advanced_talent_crippling_strike", 10, 2, 5)
        assertEquals("2 Strength damage", cripple.damage)
        val dispel = RogueEngine.talentAction("rogue_advanced_talent_dispelling_attack", 10, 2, 5)
        assertTrue("1d20+10" in dispel.effect)
        val roll = RogueEngine.talentAction("rogue_advanced_talent_defensive_roll", 10, 2, 5)
        assertNull(roll.saveDc)
        assertTrue("DC equals damage dealt" in roll.effect)
        val mastery = RogueEngine.talentAction("rogue_advanced_talent_skill_mastery", 10, 2, 5)
        assertTrue("Choose 5 skills" in mastery.effect)
    }

    @Test
    fun `twentieth level master strike surfaces its intelligence based resolver`() {
        val sheet = computeCharacterSheet(rogue(20), rules)
        val action = sheet.classOptionActions.single { it.id == "rogue_master_strike" }
        assertEquals(22, action.saveDc)
        assertTrue("sleep 1d4 hours" in action.effect)
        assertTrue("paralysis 2d6 rounds" in action.effect)
        assertTrue("immune for 24 hours" in action.effect)

        val unchainedCharacter = rogue(20).copy(
            id = "unchained-rogue-20",
            levels = (1..20).map { CharacterLevel(it, UnchainedClasses.ROGUE_ID) },
        )
        val unchained = computeCharacterSheet(unchainedCharacter, rules).classOptionActions
            .single { it.id == "rogue_unchained_master_strike" }
        assertEquals(21, unchained.saveDc)
    }
}

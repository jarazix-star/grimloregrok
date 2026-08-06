package com.grimlore.app.engine

import com.grimlore.app.content.UnchainedClasses
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.SavingThrow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CoreRogueDefenseMechanicsTest {
    private val rules = defaultRulesDatabase()

    private fun character(classId: String, level: Int, contexts: Set<ModifierCondition> = emptySet()) = Character(
        id = "$classId-$level",
        name = "Core Defence Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 12 }),
        levels = (1..level).map { CharacterLevel(it, classId) },
        enabledModifierContexts = contexts,
    )

    @Test
    fun `rogue trapfinding and trap sense are level scaled and trap scoped`() {
        val inactive = computeCharacterSheet(character("rogue", 12), rules)
        val active = computeCharacterSheet(
            character("rogue", 12, setOf(ModifierCondition.AGAINST_TRAPS)),
            rules,
        )

        assertEquals(6, inactive.rogueTrapfindingBonus)
        assertEquals(4, inactive.rogueTrapSenseBonus)
        assertEquals(6, active.skills.getValue("perception").total - inactive.skills.getValue("perception").total)
        assertEquals(6, active.skills.getValue("disable_device").total - inactive.skills.getValue("disable_device").total)
        assertEquals(4, active.savingThrows.getValue(SavingThrow.REFLEX) - inactive.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(4, active.armorClass.normal - inactive.armorClass.normal)
        assertTrue(ModifierCondition.AGAINST_TRAPS in inactive.availableModifierContexts)
    }

    @Test
    fun `core class evasion and uncanny dodge flags follow retained features`() {
        val rogueOne = computeCharacterSheet(character("rogue", 1), rules)
        val rogueTwo = computeCharacterSheet(character("rogue", 2), rules)
        val rogueFour = computeCharacterSheet(character("rogue", 4), rules)
        val rogueEight = computeCharacterSheet(character("rogue", 8), rules)
        val rangerSixteen = computeCharacterSheet(character("ranger", 16), rules)

        assertFalse(rogueOne.evasion)
        assertTrue(rogueTwo.evasion)
        assertTrue(rogueFour.uncannyDodge)
        assertTrue(rogueEight.improvedUncannyDodge)
        assertTrue(rangerSixteen.evasion)
        assertTrue(rangerSixteen.improvedEvasion)
    }

    @Test
    fun `unchained rogue receives trapfinding evasion and uncanny dodge`() {
        val sheet = computeCharacterSheet(character(UnchainedClasses.ROGUE_ID, 8), rules)

        assertEquals(4, sheet.rogueTrapfindingBonus)
        assertEquals(0, sheet.rogueTrapSenseBonus)
        assertTrue(sheet.evasion)
        assertTrue(sheet.uncannyDodge)
        assertTrue(sheet.improvedUncannyDodge)
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.SavingThrow
import org.junit.Assert.assertEquals
import org.junit.Test

class HeroLabFeatureParityTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `Testmage combat and loremaster features match Hero Lab`() {
        val startingScores = AbilityScores(
            Ability.entries.associateWith { ability ->
                when (ability) {
                    Ability.INT -> 18
                    Ability.DEX -> 14
                    else -> 10
                }
            },
        )
        fun level(level: Int, classId: String) = CharacterLevel(
            level = level,
            classId = classId,
            abilityIncrease = Ability.INT.takeIf { level % 4 == 0 },
            featChoices = if (level == 1) {
                listOf(FeatChoice(FeatSlotType.REGULAR, "combat_agile_maneuvers_combat"))
            } else {
                emptyList()
            },
        )
        val character = Character(
            id = "herolab-testmage-feature-parity",
            name = "Testmage",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = startingScores,
            raceAbilityChoices = listOf(Ability.DEX),
            fractionalBaseBonuses = true,
            levels = (1..20).map { level(it, "wizard") } +
                (21..30).map { level(it, "loremaster") },
        )

        val sheet = computeCharacterSheet(character, rules)

        assertEquals(16, sheet.abilityScores[Ability.DEX])
        assertEquals(25, sheet.abilityScores[Ability.INT])
        assertEquals(15, sheet.baseAttackBonus)
        assertEquals(3, sheet.initiative)
        assertEquals(13, sheet.armorClass.normal)
        assertEquals(13, sheet.armorClass.touch)
        assertEquals(10, sheet.armorClass.flatFooted)
        assertEquals(10, sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(13, sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(17, sheet.savingThrows.getValue(SavingThrow.WILL))
        assertEquals(18, sheet.combatManeuverBonus)
        assertEquals(28, sheet.combatManeuverDefense)

        val unrankedKnowledge = sheet.skills.getValue("knowledge_arcana")
        assertEquals(12, unrankedKnowledge.total) // Int +7 and Loremaster Lore +5.

        val resources = computeTrackedResourceDefinitions(character, sheet, rules)
        val trueLore = resources.single { it.id == "loremaster_true_lore" }
        assertEquals(1, trueLore.maximum)

        assertEquals(7, sheet.skills.getValue("spellcraft").total)
        val identifyingSheet = computeCharacterSheet(
            character.copy(enabledModifierContexts = setOf(ModifierCondition.IDENTIFY_MAGIC_ITEM)),
            rules,
        )
        assertEquals(17, identifyingSheet.skills.getValue("spellcraft").total)

        val skillBudget = computeSkillBudgetReport(character.copy(backgroundSkillsEnabled = true), rules)
        assertEquals(320, skillBudget.levelBudgets.sumOf { it.pointsAvailable })
        assertEquals(60, skillBudget.levelBudgets.sumOf { it.backgroundPointsAvailable })
    }
}

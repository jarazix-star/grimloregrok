package com.grimlore.app.engine

import com.grimlore.app.content.BardPerformances
import com.grimlore.app.content.InquisitorOptions
import com.grimlore.app.content.SorcererBloodlines
import com.grimlore.app.content.WizardArcaneSchools
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.SavingThrow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * End-to-end regression coverage for the Inquisitor/Sorcerer/Bard/Wizard/Paladin/Monk slices: each
 * has its own dedicated engine test file, but this proves the numbers actually surface through a
 * real [computeCharacterSheet] call on an integrated character rather than only the engine's own
 * inputs.
 */
class IntegrationSpotCheckTest {
    private val rules = defaultRulesDatabase()

    private fun character(classId: String, level: Int, selections: Map<String, Map<String, Int>>) = Character(
        id = "spot-check-$classId",
        name = "Spot Check",
        alignment = Alignment.LAWFUL_GOOD,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 14 }),
        levels = (1..level).map {
            CharacterLevel(level = it, classId = classId, selections = if (it == 1) selections else emptyMap())
        },
    )

    @Test
    fun `inquisitor purity judgment applies a sacred bonus to all three saves`() {
        val c = character(
            "inquisitor",
            5,
            mapOf(InquisitorOptions.JUDGMENT_SELECTION to mapOf("inquisitor_judgment_purity" to 1)),
        )
        val sheet = computeCharacterSheet(c.copy(inquisitorJudgmentActive = true), rules)
        val baseline = computeCharacterSheet(character("inquisitor", 5, emptyMap()), rules)

        // purityBonus(5) = 1 (scales +1 per 5 levels)
        assertEquals(1, sheet.savingThrows.getValue(SavingThrow.FORTITUDE) - baseline.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(1, sheet.savingThrows.getValue(SavingThrow.REFLEX) - baseline.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(1, sheet.savingThrows.getValue(SavingThrow.WILL) - baseline.savingThrows.getValue(SavingThrow.WILL))
    }

    @Test
    fun `sorcerer draconic bloodline grants claws from first level`() {
        val c = character(
            "sorcerer",
            1,
            mapOf(
                SorcererBloodlines.BLOODLINE_SELECTION to mapOf("sorcerer_bloodline_draconic" to 1),
                SorcererBloodlines.DRAGON_TYPE_SELECTION to mapOf("sorcerer_dragon_red" to 1),
            ),
        )
        val sheet = computeCharacterSheet(c, rules)

        assertTrue(sheet.naturalAttacks.isNotEmpty())
        assertTrue(sheet.naturalAttacks.any { it.name.contains("Claw", ignoreCase = true) })
    }

    @Test
    fun `bard inspire courage adds a competence bonus to attack and damage`() {
        val c = character(
            "bard",
            5,
            mapOf(BardPerformances.PERFORMANCE_SELECTION to mapOf("bard_performance_inspire_courage" to 1)),
        )
        val sheet = computeCharacterSheet(c.copy(bardPerformanceActive = true), rules)

        // inspireCourageBonus(5) = +2 (Table 3-3: +1 at 1st-4th, +2 at 5th-10th, +3 at 11th-16th, +4 at 17th+)
        assertEquals(2, sheet.activeEffectAttackBonus)
        assertEquals(2, sheet.activeEffectDamageBonus)
    }

    @Test
    fun `wizard abjuration school grants chosen energy resistance`() {
        val c = character(
            "wizard",
            11,
            mapOf(
                com.grimlore.app.content.WIZARD_SCHOOL_SELECTION_KEY to mapOf("wizard_school_abjuration" to 1),
                com.grimlore.app.content.WIZARD_OPPOSITION_SELECTION_KEY to mapOf(
                    "wizard_opposition_enchantment" to 1,
                    "wizard_opposition_illusion" to 1,
                ),
                com.grimlore.app.content.WIZARD_ARCANE_BOND_SELECTION_KEY to mapOf(
                    com.grimlore.app.content.WIZARD_BONDED_OBJECT_OPTION_ID to 1,
                ),
                WizardArcaneSchools.RESISTANCE_ENERGY_SELECTION to mapOf("wizard_abjuration_resistance_fire" to 1),
            ),
        )
        val sheet = computeCharacterSheet(c, rules)

        // Resistance: 5 at 1st, 10 at 11th.
        assertEquals(10, sheet.energyResistances[com.grimlore.app.model.EnergyType.FIRE])
        assertTrue(computeSelectionViolations(c, rules).isEmpty())
    }

    @Test
    fun `paladin lay on hands channel energy and aura of righteousness DR surface on the sheet`() {
        val c = character("paladin", 17, emptyMap())
        val sheet = computeCharacterSheet(c, rules)

        // Cha mod = +2 (14 Cha). layOnHandsUsesPerDay(17,2) = 17/2 + 2 = 10.
        assertEquals(10, sheet.paladinLayOnHandsUsesPerDay)
        assertEquals(8, sheet.paladinLayOnHandsHealDice)
        // channelPositiveEnergyDiceCount(17) = 1 + (16/2) = 9.
        assertEquals(9, sheet.paladinChannelEnergyDice)
        assertEquals(10 + 8 + 2, sheet.paladinChannelEnergyDc)
        // Aura of Righteousness DR 5/evil at 17th.
        assertTrue(sheet.damageReductions.any { it.amount == 5 && it.bypass == "evil" })
    }

    @Test
    fun `monk unarmored AC bonus fast movement and stunning fist DC surface on the sheet`() {
        val c = character("monk", 8, emptyMap())
        val sheet = computeCharacterSheet(c, rules)

        // Wis mod = +2 (14 Wis). monkAcBonus = wisMod(2) + acBonusAmount(8)=2 -> 4, unarmored/unencumbered.
        assertEquals(4, sheet.monkAcBonus)
        // fastMovementBonus(8) = 20.
        assertEquals(20, sheet.monkFastMovementBonus)
        assertEquals("1d10", sheet.monkUnarmedDamageDie)
        // stunningFistDC(characterLevel=8, wisMod=2) = 10 + 4 + 2 = 16.
        assertEquals(16, sheet.monkStunningFistDc)
    }

    @Test
    fun `oracle sidestep secret substitutes charisma for dexterity on AC and reflex but not CMD`() {
        // Dex 10 (mod +0), Cha 18 (mod +4) - deliberately different so the substitution is visible.
        val scores = Ability.entries.associateWith { 10 }.toMutableMap()
        scores[Ability.CHA] = 18
        val c = Character(
            id = "spot-check-oracle-sidestep",
            name = "Spot Check",
            alignment = Alignment.LAWFUL_GOOD,
            raceId = "human",
            baseAbilityScores = AbilityScores(scores),
            levels = listOf(
                CharacterLevel(
                    level = 1,
                    classId = "oracle",
                    selections = mapOf(
                        "oracle_mystery_pick" to mapOf("oracle_mystery_lore" to 1),
                        "oracle_revelation_pick" to mapOf("oracle_revelation_lore_sidestep_secret" to 1),
                    ),
                ),
            ),
        )
        val sheet = computeCharacterSheet(c, rules)
        val baselineNoCha = computeCharacterSheet(c.copy(baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 })), rules)

        // AC/Reflex should reflect Cha (+4), not Dex (+0) - a +4 swing vs. the all-10s baseline.
        assertEquals(4, sheet.armorClass.normal - baselineNoCha.armorClass.normal)
        assertEquals(4, sheet.savingThrows.getValue(SavingThrow.REFLEX) - baselineNoCha.savingThrows.getValue(SavingThrow.REFLEX))
        // CMD is untouched by Sidestep Secret (only Nature's Whispers swaps CMD) - no Cha swing.
        assertEquals(0, sheet.combatManeuverDefense - baselineNoCha.combatManeuverDefense)
    }
}

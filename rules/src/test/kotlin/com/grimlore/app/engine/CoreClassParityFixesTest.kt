package com.grimlore.app.engine

import com.grimlore.app.content.SorcererBloodlines
import com.grimlore.app.content.WIZARD_BONDED_OBJECT_OPTION_ID
import com.grimlore.app.content.WIZARD_ARCANE_BOND_SELECTION_KEY
import com.grimlore.app.content.WIZARD_FAMILIAR_OPTION_ID
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ActorRole
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.CompanionState
import com.grimlore.app.model.SavingThrow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CoreClassParityFixesTest {
    private val rules = defaultRulesDatabase()

    private fun scores(charisma: Int = 10) = AbilityScores(
        Ability.entries.associateWith { ability -> if (ability == Ability.CHA) charisma else 10 },
    )

    private fun cleric(alignment: Alignment, vararg domains: String) = Character(
        id = "cleric",
        name = "Cleric",
        alignment = alignment,
        raceId = "human",
        baseAbilityScores = scores(),
        levels = listOf(
            CharacterLevel(
                level = 1,
                classId = "cleric",
                selections = mapOf("cleric_domain" to domains.associateWith { 1 }),
            ),
        ),
    )

    @Test
    fun `alignment domains require the matching character alignment axis`() {
        val illegal = computeSelectionViolations(
            cleric(Alignment.NEUTRAL_GOOD, "domain_healing", "domain_evil"),
            rules,
        )
        assertTrue(illegal.any { it.optionId == "domain_evil" && "unmet prerequisites" in it.message })

        val legal = computeSelectionViolations(
            cleric(Alignment.LAWFUL_GOOD, "domain_law", "domain_good"),
            rules,
        )
        assertFalse(legal.any { it.optionId == "domain_law" || it.optionId == "domain_good" })
    }

    @Test
    fun `fascinate exposes the core fixed Will save DC`() {
        val action = BardPerformanceEngine.classActions(
            level = 7,
            charismaModifier = 4,
            featureIds = setOf("bard_bardic_performance", "bard_fascinate"),
            selectedOptionIds = setOf("bard_performance_fascinate"),
        ).single()

        assertEquals(17, action.saveDc)
        assertTrue("Will save" in action.effect)
        assertFalse("opposed" in action.effect)
    }

    @Test
    fun `negative Charisma never turns Divine Grace or Smite Evil into penalties`() {
        fun paladin(charisma: Int) = Character(
            id = "paladin-$charisma",
            name = "Paladin",
            alignment = Alignment.LAWFUL_GOOD,
            raceId = "human",
            baseAbilityScores = scores(charisma),
            levels = (1..4).map { CharacterLevel(it, "paladin") },
            smiteEvilActive = true,
        )

        val neutralCharisma = computeCharacterSheet(paladin(10), rules)
        val negativeCharisma = computeCharacterSheet(paladin(6), rules)
        SavingThrow.entries.forEach { save ->
            assertEquals(neutralCharisma.savingThrows.getValue(save), negativeCharisma.savingThrows.getValue(save))
        }
        assertEquals(0, negativeCharisma.smiteEvilAttackBonus)
        assertEquals(0, negativeCharisma.smiteEvilAcBonus)
        assertEquals(4, negativeCharisma.smiteEvilDamageBonus)
    }

    private fun arcaneSorcerer(bondOptionId: String, level: Int = 3) = Character(
        id = "arcane-sorcerer",
        name = "Arcane Sorcerer",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = scores(16),
        levels = (1..level).map { current ->
            CharacterLevel(
                level = current,
                classId = "sorcerer",
                selections = if (current == 1) mapOf(
                    SorcererBloodlines.BLOODLINE_SELECTION to mapOf("sorcerer_bloodline_arcane" to 1),
                    SorcererBloodlines.ARCANE_BOND_SELECTION to mapOf(bondOptionId to 1),
                ) else emptyMap(),
            )
        },
        portfolioId = "arcane-test",
    )

    @Test
    fun `Arcane bloodline grants a selectable familiar with sorcerer progression`() {
        val owner = arcaneSorcerer(WIZARD_FAMILIAR_OPTION_ID)
        assertFalse(computeSelectionViolations(owner, rules).any {
            it.selectionKey == SorcererBloodlines.ARCANE_BOND_SELECTION
        })
        assertTrue(canCreateFamiliarFor(owner, rules))

        val cat = Character(
            id = "cat",
            name = "Cat",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = scores(),
            actorRole = ActorRole.FAMILIAR,
            portfolioId = "arcane-test",
            companionState = CompanionState(ownerActorId = owner.id, familiarSpeciesId = "cat"),
        )
        val progression = computeCompanionProgression(cat, owner, rules)
        assertNotNull(progression)
        assertTrue(progression!!.ownershipValid)
        assertEquals(3, progression.effectiveLevel)
        assertEquals(3, progression.sourceContributions.getValue("Sorcerer Arcane Bloodline"))
    }

    @Test
    fun `Arcane bloodline bonded object has its distinct daily known-spell resource`() {
        val owner = arcaneSorcerer(WIZARD_BONDED_OBJECT_OPTION_ID)
        assertFalse(canCreateFamiliarFor(owner, rules))
        val resource = computeTrackedResourceDefinitions(owner, computeCharacterSheet(owner, rules), rules)
            .single { it.id == "sorcerer_bonded_object" }
        assertEquals(1, resource.maximum)
        assertTrue("spell known" in resource.recoveryText)
    }

    @Test
    fun `Arcane bloodline and wizard bonds stack only when they name the same bond`() {
        fun multiclass(sorcererBond: String) = Character(
            id = "multiclass-bond",
            name = "Multiclass Bond",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = scores(16),
            levels = listOf(
                CharacterLevel(
                    1,
                    "wizard",
                    selections = mapOf(WIZARD_ARCANE_BOND_SELECTION_KEY to mapOf(WIZARD_FAMILIAR_OPTION_ID to 1)),
                ),
                CharacterLevel(
                    2,
                    "sorcerer",
                    selections = mapOf(
                        SorcererBloodlines.BLOODLINE_SELECTION to mapOf("sorcerer_bloodline_arcane" to 1),
                        SorcererBloodlines.ARCANE_BOND_SELECTION to mapOf(sorcererBond to 1),
                    ),
                ),
            ),
        )

        val sharedFamiliar = multiclass(WIZARD_FAMILIAR_OPTION_ID)
        assertFalse(computeSelectionViolations(sharedFamiliar, rules).any {
            it.selectionKey == SorcererBloodlines.ARCANE_BOND_SELECTION
        })
        assertEquals(2, familiarSourceContributions(sharedFamiliar, rules).values.sum())

        val conflicting = computeSelectionViolations(multiclass(WIZARD_BONDED_OBJECT_OPTION_ID), rules)
        assertTrue(conflicting.any { "must share the same" in it.message })
    }
}

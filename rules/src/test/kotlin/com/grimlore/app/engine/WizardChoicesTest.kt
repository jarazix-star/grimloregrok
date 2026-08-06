package com.grimlore.app.engine

import com.grimlore.app.content.WIZARD_ARCANE_BOND_SELECTION_KEY
import com.grimlore.app.content.WIZARD_BONDED_OBJECT_OPTION_ID
import com.grimlore.app.content.WIZARD_OPPOSITION_SELECTION_KEY
import com.grimlore.app.content.WIZARD_SCHOOL_SELECTION_KEY
import com.grimlore.app.content.WIZARD_UNIVERSALIST_OPTION_ID
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.ArchetypeDef
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.PreparedSpellEntry
import com.grimlore.app.model.SpellcastingState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WizardChoicesTest {
    private val rules = defaultRulesDatabase()

    private fun picks(
        school: String = "wizard_school_evocation",
        opposition: Set<String> = setOf("wizard_opposition_abjuration", "wizard_opposition_conjuration"),
        bond: String = WIZARD_BONDED_OBJECT_OPTION_ID,
    ) = mapOf(
        WIZARD_SCHOOL_SELECTION_KEY to mapOf(school to 1),
        WIZARD_OPPOSITION_SELECTION_KEY to opposition.associateWith { 1 },
        WIZARD_ARCANE_BOND_SELECTION_KEY to mapOf(bond to 1),
    )

    private fun wizard(
        levels: Int = 1,
        selections: Map<String, Map<String, Int>> = picks(),
        state: SpellcastingState = SpellcastingState(),
        bonusFeatId: String? = null,
        archetypeIds: Set<String> = emptySet(),
    ) = Character(
        id = "wizard-choice-test",
        name = "Wizard Choice Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { if (it == Ability.INT) 18 else 10 }),
        levels = (1..levels).map { level ->
            CharacterLevel(
                level = level,
                classId = "wizard",
                archetypeIds = if (level == 1) archetypeIds else emptySet(),
                selections = if (level == 1) selections else emptyMap(),
                featChoices = if (level == 5 && bonusFeatId != null) {
                    listOf(FeatChoice(FeatSlotType.BONUS, bonusFeatId))
                } else emptyList(),
            )
        },
        spellcasting = mapOf("wizard" to state),
    )

    @Test
    fun `specialist gains one school slot at every castable level`() {
        val summary = computeCharacterSheet(wizard(), rules).spellcastingByClass.getValue("wizard")

        assertEquals("wizard_school_evocation", summary.wizardSchoolOptionId)
        assertEquals(3, summary.slotsPerDay.getValue(1))
        assertEquals(1, summary.specialistSlotsByLevel.getValue(0))
        assertEquals(1, summary.specialistSlotsByLevel.getValue(1))
        assertEquals(WIZARD_BONDED_OBJECT_OPTION_ID, summary.wizardArcaneBondOptionId)
    }

    @Test
    fun `universalist gains no school slot and requires no opposition schools`() {
        val universalist = wizard(selections = picks(WIZARD_UNIVERSALIST_OPTION_ID, emptySet()))
        val summary = computeCharacterSheet(universalist, rules).spellcastingByClass.getValue("wizard")

        assertEquals(2, summary.slotsPerDay.getValue(1))
        assertTrue(summary.specialistSlotsByLevel.isEmpty())
        assertTrue(computeSelectionViolations(universalist, rules).isEmpty())
    }

    @Test
    fun `specialist slot only accepts specialist spell and opposition spells cost two slots`() {
        val specialistState = SpellcastingState(
            spellbook = setOf("magic_missile", "shield"),
            preparedSpells = listOf(
                PreparedSpellEntry("school", "magic_missile"),
                PreparedSpellEntry("general-one", "shield"),
                PreparedSpellEntry("general-two", "shield"),
            ),
        )
        val prepared = computeCharacterSheet(wizard(state = specialistState), rules)
            .spellcastingByClass.getValue("wizard").preparedSpells

        assertTrue(prepared[0].legal)
        assertEquals(2, prepared[1].slotCost)
        assertTrue(prepared[1].legal)
        assertFalse(prepared[2].legal)
    }

    @Test
    fun `school and opposition selections enforce wizard relationships`() {
        val sameSchool = wizard(
            selections = picks(opposition = setOf("wizard_opposition_evocation", "wizard_opposition_conjuration")),
        )
        assertTrue(computeSelectionViolations(sameSchool, rules).any {
            it.message.contains("cannot also be an opposition school")
        })

        val universalistWithOpposition = wizard(
            selections = picks(WIZARD_UNIVERSALIST_OPTION_ID, setOf("wizard_opposition_abjuration")),
        )
        assertTrue(computeSelectionViolations(universalistWithOpposition, rules).any {
            it.selectionKey == WIZARD_OPPOSITION_SELECTION_KEY && it.message.contains("allows 0")
        })
    }

    @Test
    fun `wizard bonus feats and bonded object are mechanically constrained`() {
        val invalid = computeFeatPrerequisiteViolations(wizard(levels = 5, bonusFeatId = "toughness"), rules)
        assertTrue(invalid.any { it.detail?.contains("wizard bonus feat") == true })
        assertTrue(computeFeatPrerequisiteViolations(wizard(levels = 5, bonusFeatId = "spell_mastery"), rules).none {
            it.detail?.contains("wizard bonus feat") == true
        })

        val sheet = computeCharacterSheet(wizard(), rules)
        val bond = computeTrackedResourceDefinitions(wizard(), sheet, rules)
            .single { it.id == "wizard_bonded_object" }
        assertEquals(1, bond.maximum)
    }

    @Test
    fun `wizard gains scribe scroll and archetype replacements suppress their consumers`() {
        val base = wizard()
        assertTrue("scribe_scroll" in computeCharacterSheet(base, rules).feats)

        val vrilAdept = wizard(archetypeIds = setOf("wizard_vril_adept"))
        val vrilSheet = computeCharacterSheet(vrilAdept, rules)
        val vrilSpells = vrilSheet.spellcastingByClass.getValue("wizard")
        assertFalse(0 in vrilSpells.slotsPerDay)
        assertEquals(null, vrilSpells.wizardArcaneBondOptionId)
        assertTrue(computeTrackedResourceDefinitions(vrilAdept, vrilSheet, rules).none {
            it.id == "wizard_bonded_object"
        })

        val noSchoolId = "wizard_test_no_school"
        val noSchoolRules = rules.copy(
            archetypes = rules.archetypes + (noSchoolId to ArchetypeDef(
                id = noSchoolId,
                classId = "wizard",
                name = "No School Test",
                removesFeaturesEverywhere = setOf("wizard_arcane_school"),
            )),
        )
        val noSchool = wizard(archetypeIds = setOf(noSchoolId))
        val noSchoolSheet = computeCharacterSheet(noSchool, noSchoolRules)
        val noSchoolSpells = noSchoolSheet.spellcastingByClass.getValue("wizard")
        assertEquals(null, noSchoolSpells.wizardSchoolOptionId)
        assertTrue(noSchoolSpells.wizardOppositionSchoolOptionIds.isEmpty())
        assertTrue(noSchoolSpells.specialistSlotsByLevel.isEmpty())
        assertTrue(computeTrackedResourceDefinitions(noSchool, noSchoolSheet, noSchoolRules).none {
            it.id.startsWith("wizard_") && it.id != "wizard_bonded_object"
        })
    }
}

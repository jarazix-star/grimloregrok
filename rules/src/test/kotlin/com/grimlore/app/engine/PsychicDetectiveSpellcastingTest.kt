package com.grimlore.app.engine

import com.grimlore.app.content.PsychicDetectiveSpellcasting
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.CasterType
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.SpellPreparationSource
import com.grimlore.app.model.SpellcastingState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PsychicDetectiveSpellcastingTest {
    private val rules = defaultRulesDatabase()

    private fun investigator(psychicDetective: Boolean): Character = Character(
        id = if (psychicDetective) "psychic-detective" else "investigator",
        name = "Detective",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { if (it == Ability.INT) 18 else 12 }),
        levels = (1..20).map { level ->
            CharacterLevel(
                level = level,
                classId = "investigator",
                archetypeIds = if (psychicDetective && level == 1) {
                    setOf(PsychicDetectiveSpellcasting.ARCHETYPE_ID)
                } else {
                    emptySet()
                },
            )
        },
        spellcasting = mapOf(
            "investigator" to SpellcastingState(knownSpells = setOf("detect_chaos", "moment_of_prescience")),
        ),
    )

    @Test
    fun `Psychic Detective replaces Investigator extracts with bard progression psychic casting`() {
        val sheet = computeCharacterSheet(investigator(true), rules)
        val casting = sheet.spellcastingByClass.getValue("investigator")

        assertEquals(CasterType.SPONTANEOUS, casting.casterType)
        assertEquals(SpellPreparationSource.SPELLS_KNOWN, casting.preparationSource)
        assertEquals(Ability.INT, casting.castingAbility)
        assertEquals(5, casting.slotsPerDay.getValue(6))
        assertEquals(5, casting.knownSpellLimitByLevel.getValue(6))
        assertEquals(6, casting.availableSpellLevels.getValue("moment_of_prescience"))
        assertEquals(1, casting.availableSpellLevels.getValue("detect_chaos"))
        assertFalse("wish" in casting.availableSpellLevels)
        assertTrue("detect_thoughts" in casting.availableSpellLevels)

        val moment = sheet.spellResolutions.single { it.spellId == "moment_of_prescience" }
        assertEquals(6, moment.spellLevel)
        assertEquals(20, moment.saveDc)
    }

    @Test
    fun `ordinary Investigator retains formula-book prepared casting`() {
        val casting = computeCharacterSheet(investigator(false), rules).spellcastingByClass.getValue("investigator")

        assertEquals(CasterType.PREPARED, casting.casterType)
        assertEquals(SpellPreparationSource.FORMULA_BOOK, casting.preparationSource)
        assertFalse("moment_of_prescience" in casting.availableSpellLevels)
    }

    @Test
    fun `Psychic Detective structural replacements occur at their published levels`() {
        val archetype = rules.archetypes.getValue(PsychicDetectiveSpellcasting.ARCHETYPE_ID)
        assertEquals(PsychicDetectiveSpellcasting.override, archetype.spellcastingOverride)
        assertTrue("investigator_psychic_detective_spell_casting" in archetype.addsFeaturesByLevel.getValue(1))
        assertFalse("investigator_psychic_detective_spell_casting" in archetype.addsFeaturesByLevel[5].orEmpty())
        assertTrue("investigator_investigator_talent" in archetype.removesFeaturesAtLevel.getValue(3))
        assertFalse("investigator_investigator_talent" in archetype.removesFeaturesEverywhere)
    }
}

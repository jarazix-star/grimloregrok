package com.grimlore.app.engine

import com.grimlore.app.content.InvestigatorOptions
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.Prerequisite
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.assertEquals
import org.junit.Test

/** Source-backed ACG investigator-talent eligibility and repeatability regressions. */
class InvestigatorTalentCatalogTest {
    private val rules by lazy { defaultRulesDatabase() }

    private fun investigator(vararg picks: Pair<Int, String>) = Character(
        id = "investigator-talents",
        name = "Investigator",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 14 }),
        levels = (1..(picks.maxOfOrNull { it.first } ?: 1)).map { level ->
            CharacterLevel(
                level = level,
                classId = "investigator",
                selections = picks.firstOrNull { it.first == level }?.second?.let { optionId ->
                    mapOf(InvestigatorOptions.TALENT_SELECTION to mapOf(optionId to 1))
                }.orEmpty(),
            )
        },
    )

    @Test
    fun `high level talents retain their published minimum investigator levels`() {
        val expected = mapOf(
            "investigator_talent_amazing_inspiration" to 7,
            "investigator_talent_blinding_strike" to 17,
            "investigator_talent_combat_inspiration" to 9,
            "investigator_talent_confusing_strike" to 19,
            "investigator_talent_deafening_strike" to 15,
            "investigator_talent_eidetic_recollection" to 11,
            "investigator_talent_empathy" to 5,
            "investigator_talent_hidden_agendas" to 11,
            "investigator_talent_inspirational_expertise" to 7,
            "investigator_talent_repositioning_strike" to 13,
            "investigator_talent_sapping_offensive" to 5,
            "investigator_talent_sickening_offensive" to 7,
            "investigator_talent_stealing_strike" to 13,
            "investigator_talent_studied_defense" to 9,
            "investigator_talent_tenacious_inspiration" to 13,
            "investigator_talent_toppling_strike" to 9,
            "investigator_talent_unconventional_inspiration" to 17,
        )
        expected.forEach { (id, level) ->
            assertTrue(
                "$id should require investigator $level",
                Prerequisite.HasClassLevel("investigator", level) in rules.selectableOptions.getValue(id).prerequisites,
            )
        }
    }

    @Test
    fun `talent-specific prerequisites are typed and validator enforced`() {
        assertTrue(
            Prerequisite.HasSelection("investigator_talent_combat_inspiration") in
                rules.selectableOptions.getValue("investigator_talent_greater_combat_inspiration").prerequisites,
        )
        assertTrue(
            Prerequisite.HasSkillRanks("intimidate", 1) in
                rules.selectableOptions.getValue("investigator_talent_inspired_intimidator").prerequisites,
        )
        assertTrue(
            Prerequisite.HasSkillRanks("perception", 1) in
                rules.selectableOptions.getValue("investigator_talent_perceptive_tracking").prerequisites,
        )

        val tooEarly = investigator(3 to "investigator_talent_amazing_inspiration")
        assertTrue(computeSelectionViolations(tooEarly, rules).any { "unmet prerequisites" in it.message })
    }

    @Test
    fun `repeatable wrapper talents may recur while ordinary talents may not`() {
        val discoveries = investigator(
            3 to "investigator_talent_alchemist_discovery",
            5 to "investigator_talent_alchemist_discovery",
        )
        assertFalse(computeSelectionViolations(discoveries, rules).any { "cannot be selected more than once" in it.message })

        val quickStudy = investigator(
            3 to "investigator_talent_quick_study",
            5 to "investigator_talent_quick_study",
        )
        assertTrue(computeSelectionViolations(quickStudy, rules).any { "cannot be selected more than once" in it.message })
    }

    @Test
    fun `corrected descriptions preserve consequential published effects`() {
        val options = rules.selectableOptions
        assertTrue(options.getValue("investigator_talent_blinding_strike").description.contains("permanent blindness"))
        assertTrue(options.getValue("investigator_talent_confusing_strike").description.contains("1d4+1"))
        assertTrue(options.getValue("investigator_talent_sapping_offensive").description.contains("cannot make attacks of opportunity"))
        assertTrue(options.getValue("investigator_talent_sickening_offensive").description.contains("no saving throw"))
        assertTrue(options.getValue("investigator_talent_underworld_inspiration").description.contains("Intimidate"))
        assertFalse(options.getValue("investigator_talent_underworld_inspiration").description.contains("Escape Artist"))
    }

    @Test
    fun `selected talents change inspiration die costs free skills and studied combat action`() {
        val talents = setOf(
            "investigator_talent_amazing_inspiration",
            "investigator_talent_combat_inspiration",
            "investigator_talent_inspired_intelligence",
            "investigator_talent_underworld_inspiration",
        )
        val features = setOf(InvestigatorEngine.FEATURE_INSPIRATION)
        assertEquals("1d8", InvestigatorEngine.inspirationDie(features, talents))
        assertEquals(1, InvestigatorEngine.inspirationCost(features, InvestigatorEngine.InspirationUse.ATTACK, talents = talents))
        assertEquals(
            0,
            InvestigatorEngine.inspirationCost(
                features,
                InvestigatorEngine.InspirationUse.SKILL,
                skillId = "knowledge_arcana",
                trainedInSkill = false,
                talents = talents,
            ),
        )
        assertEquals(
            0,
            InvestigatorEngine.inspirationCost(
                features,
                InvestigatorEngine.InspirationUse.SKILL,
                skillId = "intimidate",
                trainedInSkill = true,
                talents = talents,
            ),
        )

        val quickStudy = investigator(3 to "investigator_talent_quick_study").copy(
            levels = (1..4).map { level ->
                CharacterLevel(
                    level,
                    "investigator",
                    selections = if (level == 3) {
                        mapOf(InvestigatorOptions.TALENT_SELECTION to mapOf("investigator_talent_quick_study" to 1))
                    } else emptyMap(),
                )
            },
        )
        val action = InvestigatorEngine.classActions(
            quickStudy,
            setOf(InvestigatorEngine.FEATURE_STUDIED_COMBAT),
            intMod = 3,
            baseAttackBonus = 3,
            studiedCombatActive = false,
        ).single { it.id == "investigator_studied_combat" }
        assertEquals("Swift", action.action)
    }

    @Test
    fun `true inspiration and amazing inspiration combine as two d8`() {
        assertEquals(
            "2d8",
            InvestigatorEngine.inspirationDie(
                setOf(InvestigatorEngine.FEATURE_TRUE_INSPIRATION),
                setOf("investigator_talent_amazing_inspiration"),
            ),
        )
    }
}

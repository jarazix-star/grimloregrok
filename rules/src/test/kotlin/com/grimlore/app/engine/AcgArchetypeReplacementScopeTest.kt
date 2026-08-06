package com.grimlore.app.engine

import com.grimlore.app.content.ARCANIST_EXPLOIT_SELECTION_KEY
import com.grimlore.app.content.BrawlerOptions
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import org.junit.Assert.assertEquals
import org.junit.Test

class AcgArchetypeReplacementScopeTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `blade adept retains only non-replaced exploit milestones`() {
        assertEquals(
            listOf(5, 7),
            missingChoiceLevels("arcanist", 9, "arcanist_blade_adept", ARCANIST_EXPLOIT_SELECTION_KEY),
        )
    }

    @Test
    fun `elemental master retains exploit milestones not traded for elemental abilities`() {
        assertEquals(
            listOf(5, 7, 13),
            missingChoiceLevels("arcanist", 15, "arcanist_elemental_master", ARCANIST_EXPLOIT_SELECTION_KEY),
        )
    }

    @Test
    fun `white mage trades only first and ninth level exploits`() {
        assertEquals(
            listOf(3, 5, 7, 11),
            missingChoiceLevels("arcanist", 11, "arcanist_white_mage", ARCANIST_EXPLOIT_SELECTION_KEY),
        )
    }

    @Test
    fun `wild child still chooses every maneuver training milestone`() {
        assertEquals(
            listOf(3, 7, 11, 15, 19),
            missingChoiceLevels("brawler", 20, "brawler_wild_child", BrawlerOptions.MANEUVER_SELECTION),
        )
    }

    @Test
    fun `reviewed arcanist archetypes suppress only source named exploit levels`() {
        val removedByArchetype = mapOf(
            "arcanist_urban_arcanist_arcanist_archetype" to setOf(3, 7, 19),
            "arcanist_magical_tinkerer_arcanist_archetype" to setOf(1),
            "arcanist_covert_mage" to setOf(3, 7, 11),
            "arcanist_penumbral_arcanist_arcanist_archetype" to setOf(1),
            "arcanist_arcane_tinkerer_arcanist_archetype" to setOf(1, 5, 11),
            "arcanist_blade_adept" to setOf(1, 3, 9),
            "arcanist_blood_arcanist" to setOf(1, 3, 9, 15),
            "arcanist_brown_fur_transmuter" to setOf(3, 9),
            "arcanist_collegiate_initiate" to setOf(1, 5, 9, 17),
            "arcanist_eldritch_font" to setOf(3, 7, 13),
            "arcanist_elemental_master" to setOf(1, 3, 9, 11, 15),
            "arcanist_occultist" to setOf(1, 7),
            "arcanist_school_savant" to setOf(1, 3, 7),
            "arcanist_spell_specialist" to setOf(1, 7, 13, 19),
            "arcanist_white_mage" to setOf(1, 9),
            "arcanist_twilight_sage" to setOf(11),
        )
        val ordinaryMilestones = (1..19 step 2).toSet()

        removedByArchetype.forEach { (archetypeId, removedLevels) ->
            assertEquals(
                "$archetypeId exploit milestones",
                (ordinaryMilestones - removedLevels).sorted(),
                missingChoiceLevels("arcanist", 20, archetypeId, ARCANIST_EXPLOIT_SELECTION_KEY),
            )
        }
    }

    private fun missingChoiceLevels(
        classId: String,
        classLevel: Int,
        archetypeId: String,
        selectionKey: String,
    ): List<Int> {
        val character = Character(
            id = "replacement-scope-$archetypeId",
            name = "Replacement Scope",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = (1..classLevel).map { level ->
                CharacterLevel(
                    level = level,
                    classId = classId,
                    archetypeIds = if (level == 1) setOf(archetypeId) else emptySet(),
                )
            },
        )
        return computeSelectionViolations(character, rules)
            .filter { it.selectionKey == selectionKey && it.message.contains("requires") }
            .map { it.level }
    }
}

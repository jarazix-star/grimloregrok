package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.content.ApgSpontaneousMissingSpells
import com.grimlore.app.content.ApgSpontaneousSpellLists
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.ArchetypeDef
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.SpellcastingState
import com.grimlore.app.model.levelForCastingClass
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ApgSpellsKnownTest {
    private val rules = defaultRulesDatabase()

    private fun caster(
        classId: String,
        level: Int,
        knownSpells: Set<String> = emptySet(),
        archetypeId: String? = null,
    ) = Character(
        id = "$classId-$level",
        name = classId,
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 14 }),
        levels = (1..level).map { classLevel ->
            CharacterLevel(
                level = classLevel,
                classId = classId,
                archetypeIds = if (classLevel == 1 && archetypeId != null) setOf(archetypeId) else emptySet(),
            )
        },
        spellcasting = mapOf(classId to SpellcastingState(knownSpells = knownSpells)),
    )

    @Test
    fun `generated APG spontaneous spell lists are registered on their classes`() {
        assertEquals(394, ApgSpontaneousSpellLists.inquisitorLevels.size)
        assertEquals(264, ApgSpontaneousSpellLists.summonerLevels.size)
        assertEquals(208, ApgSpontaneousSpellLists.unchainedSummonerLevels.size)
        assertEquals(ApgSpontaneousSpellLists.inquisitorLevels.keys, rules.classes.getValue("inquisitor").spellList)
        assertEquals(ApgSpontaneousSpellLists.summonerLevels.keys, rules.classes.getValue("summoner").spellList)
        assertEquals(
            ApgSpontaneousSpellLists.unchainedSummonerLevels.keys,
            rules.classes.getValue("summoner_unchained").spellList,
        )
        assertEquals(0, rules.spells.getValue("detect_magic").levelForCastingClass("inquisitor"))
        assertEquals(0, rules.spells.getValue("detect_magic").levelForCastingClass("summoner"))
        assertEquals(0, rules.spells.getValue("detect_magic").levelForCastingClass("summoner_unchained"))
        assertEquals(2, rules.spells.getValue("haste").levelForCastingClass("summoner"))
        assertEquals(3, rules.spells.getValue("haste").levelForCastingClass("summoner_unchained"))
    }

    @Test
    fun `every generated inquisitor and classic summoner spell has an ordinary definition`() {
        assertEquals(155, ApgSpontaneousMissingSpells.all.size)
        assertTrue(ApgSpontaneousSpellLists.inquisitorLevels.keys.minus(rules.spells.keys).isEmpty())
        assertTrue(ApgSpontaneousSpellLists.summonerLevels.keys.minus(rules.spells.keys).isEmpty())
        assertTrue(ApgSpontaneousSpellLists.unchainedSummonerLevels.keys.minus(rules.spells.keys).isEmpty())

        val brand = rules.spells.getValue("brand")
        assertEquals(0, brand.levelForCastingClass("inquisitor"))
        assertEquals("1 standard action", brand.castingTime)
        assertTrue(brand.description.contains("1 point of damage"))

        val evolutionSurge = rules.spells.getValue("evolution_surge")
        assertEquals(3, evolutionSurge.levelForCastingClass("summoner"))
        assertEquals("1 minute/level", evolutionSurge.duration)
        assertTrue(evolutionSurge.description.contains("4 evolution points"))

        val greaterLifeConduit = rules.spells.getValue("life_conduit_greater")
        assertEquals(5, greaterLifeConduit.levelForCastingClass("summoner"))
        assertTrue("healing" in greaterLifeConduit.subschools)
        assertTrue(greaterLifeConduit.description.contains("3d6 hit points"))
    }

    @Test
    fun `inquisitor and summoner use the APG six-level known-spell table`() {
        val levelOneLimits = mapOf(0 to 4, 1 to 2)
        val levelTwentyLimits = mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 5, 6 to 5)

        listOf("inquisitor", "summoner", "summoner_unchained").forEach { classId ->
            val levelOne = computeCharacterSheet(
                caster(classId, 1, setOf("detect_magic", "guidance", "light", "read_magic", "resistance")),
                rules,
            ).spellcastingByClass.getValue(classId)
            assertEquals(levelOneLimits, levelOne.knownSpellLimitByLevel)
            assertEquals(5, levelOne.selectedKnownSpellCountByLevel.getValue(0))
            assertEquals(1, levelOne.knownSpellOverLimitByLevel.getValue(0))

            val levelTwenty = computeCharacterSheet(caster(classId, 20), rules)
                .spellcastingByClass.getValue(classId)
            assertEquals(levelTwentyLimits, levelTwenty.knownSpellLimitByLevel)
        }
    }

    @Test
    fun `orison and cantrip replacements remove level zero limits and stale selections`() {
        val cases = listOf(
            Triple("inquisitor", "inquisitor_orisons", "test_inquisitor_without_orisons"),
            Triple("summoner", "summoner_cantrips", "test_summoner_without_cantrips"),
            Triple(
                "summoner_unchained",
                "summoner_unchained_cantrips",
                "test_unchained_summoner_without_cantrips",
            ),
        )
        cases.forEach { (classId, featureId, archetypeId) ->
            val testRules = rules.copy(
                archetypes = rules.archetypes + (archetypeId to ArchetypeDef(
                    id = archetypeId,
                    classId = classId,
                    name = "No level-zero spells test",
                    removesFeaturesEverywhere = setOf(featureId),
                )),
            )
            val casting = computeCharacterSheet(
                caster(classId, 4, knownSpells = setOf("detect_magic"), archetypeId = archetypeId),
                testRules,
            ).spellcastingByClass.getValue(classId)

            assertFalse(0 in casting.slotsPerDay)
            assertFalse(0 in casting.knownSpellLimitByLevel)
            assertFalse("detect_magic" in casting.knownSpells)
        }
    }
}

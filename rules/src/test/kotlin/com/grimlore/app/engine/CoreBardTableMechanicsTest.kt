package com.grimlore.app.engine

import com.grimlore.app.content.BardPerformances
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.ArchetypeDef
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SpellcastingState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CoreBardTableMechanicsTest {
    private val rules = defaultRulesDatabase()

    private fun bard(
        level: Int,
        performanceId: String = "bard_performance_inspire_courage",
        contexts: Set<ModifierCondition> = emptySet(),
        archetypeId: String? = null,
        knownSpells: Set<String> = emptySet(),
    ) = Character(
        id = "bard-$level",
        name = "Core Bard",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            Ability.entries.associateWith { if (it == Ability.CHA) 16 else 12 },
        ),
        levels = (1..level).map { classLevel ->
            CharacterLevel(
                classLevel,
                "bard",
                archetypeIds = if (classLevel == 1 && archetypeId != null) setOf(archetypeId) else emptySet(),
                selections = if (classLevel == 1) mapOf(
                    BardPerformances.PERFORMANCE_SELECTION to mapOf(performanceId to 1),
                ) else emptyMap(),
            )
        },
        enabledModifierContexts = contexts,
        spellcasting = mapOf("bard" to SpellcastingState(knownSpells = knownSpells)),
    )

    @Test
    fun `bardic knowledge makes knowledge skills untrained and adds half level`() {
        val sheet = computeCharacterSheet(bard(1), rules)
        val arcana = sheet.skills.getValue("knowledge_arcana")
        assertFalse(arcana.trainedOnly)
        assertEquals(2, arcana.total) // +1 Intelligence, +1 Bardic Knowledge.
    }

    @Test
    fun `well versed is a four point contextual bonus to every save`() {
        val inactive = computeCharacterSheet(bard(2), rules)
        val active = computeCharacterSheet(
            bard(2, contexts = setOf(ModifierCondition.AGAINST_BARDIC_SONIC_LANGUAGE)),
            rules,
        )
        assertTrue(ModifierCondition.AGAINST_BARDIC_SONIC_LANGUAGE in inactive.availableModifierContexts)
        SavingThrow.entries.forEach { save ->
            assertEquals(4, active.savingThrows.getValue(save) - inactive.savingThrows.getValue(save))
        }
    }

    @Test
    fun `lore master jack of all trades and deadly performance are operational at twenty`() {
        val character = bard(20, performanceId = "bard_performance_deadly_performance")
        val sheet = computeCharacterSheet(character, rules)
        assertEquals(3, sheet.bardLoreMasterUsesPerDay)
        assertTrue(sheet.bardJackOfAllTradesUntrained)
        assertTrue(sheet.bardJackOfAllTradesAllClassSkills)
        assertTrue(sheet.bardJackOfAllTradesTakeTenAnywhere)

        val lore = sheet.classOptionActions.single { it.id == "bard_lore_master" }
        assertEquals("bard_lore_master", lore.resourceId)
        val deadly = sheet.classOptionActions.single { it.id == "bard_performance_deadly_performance" }
        assertEquals(23, deadly.saveDc)
        assertTrue("staggered for 1d4 rounds" in deadly.effect)
        assertTrue("24-hour immunity" in deadly.effect)

        assertTrue(computeSelectionViolations(character, rules).none {
            it.selectionKey == BardPerformances.PERFORMANCE_SELECTION
        })
        assertEquals(
            3,
            computeTrackedResourceDefinitions(character, sheet, rules)
                .single { it.id == "bard_lore_master" }.maximum,
        )
    }

    @Test
    fun `archetype replacement suppresses well versed and jack of all trades`() {
        val sheet = computeCharacterSheet(
            bard(20, archetypeId = "bard_sublime_bard_archetype"),
            rules,
        )
        assertFalse(sheet.bardJackOfAllTradesUntrained)
        assertFalse(sheet.bardJackOfAllTradesAllClassSkills)
        assertFalse(sheet.bardJackOfAllTradesTakeTenAnywhere)
        assertTrue(ModifierCondition.AGAINST_BARDIC_SONIC_LANGUAGE !in sheet.availableModifierContexts)

        val psychicDancer = computeCharacterSheet(
            bard(
                20,
                performanceId = "bard_performance_deadly_performance",
                archetypeId = "bard_psychic_dancer_bard_archetype",
            ),
            rules,
        )
        assertTrue(psychicDancer.classOptionActions.none {
            it.id == "bard_performance_deadly_performance"
        })
    }

    @Test
    fun `bard spells known progression is enforced at first and twentieth level`() {
        val selectedCantrips = setOf("dancing_lights", "detect_magic", "light", "mage_hand", "read_magic")
        val levelOne = computeCharacterSheet(bard(1, knownSpells = selectedCantrips), rules)
            .spellcastingByClass.getValue("bard")
        assertEquals(mapOf(0 to 4, 1 to 2), levelOne.knownSpellLimitByLevel)
        assertEquals(5, levelOne.selectedKnownSpellCountByLevel.getValue(0))
        assertEquals(1, levelOne.knownSpellOverLimitByLevel.getValue(0))

        val levelTwenty = computeCharacterSheet(bard(20), rules)
            .spellcastingByClass.getValue("bard")
        assertEquals(
            mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 5, 6 to 5),
            levelTwenty.knownSpellLimitByLevel,
        )
    }

    @Test
    fun `archetype replacement can remove bard cantrips and stale selections`() {
        val noCantripsId = "test_bard_without_cantrips"
        val testRules = rules.copy(
            archetypes = rules.archetypes + (noCantripsId to ArchetypeDef(
                id = noCantripsId,
                classId = "bard",
                name = "No Cantrips Test",
                removesFeaturesEverywhere = setOf("bard_cantrips"),
            )),
        )
        val casting = computeCharacterSheet(
            bard(4, archetypeId = noCantripsId, knownSpells = setOf("detect_magic")),
            testRules,
        ).spellcastingByClass.getValue("bard")

        assertFalse(0 in casting.slotsPerDay)
        assertFalse(0 in casting.knownSpellLimitByLevel)
        assertFalse("detect_magic" in casting.knownSpells)
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.MesmeristOptions
import com.grimlore.app.content.MesmeristClass
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.SelectableOptionDef
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies MesmeristEngine's formulas against Occult Adventures p. 40 (direct PDF extraction, not
 * memory). Found and fixed during the 2026-08-05 Grok-occult-work audit follow-up: Mesmerist Trick
 * uses/day was full mesmerist level instead of half (RAW: "1/2 his mesmerist level (minimum 1)
 * plus his Charisma bonus"), and the hypnotic stare penalty had a fabricated jump to -4 at 14th
 * level with no RAW basis (real progression is -2, improving to -3 at 8th, with no further step).
 * Also fixed: the Bold Stare catalog had 3 fabricated entries (Alluring Gaze, Psychic Inhibition,
 * Accuracy) not present anywhere in OA's actual 7-entry list.
 */
class MesmeristEngineTest {
    private val rules by lazy { defaultRulesDatabase() }

    @Test
    fun `trick uses per day is half level not full level`() {
        assertEquals(1 + 2, MesmeristEngine.trickUsesPerDay(1, chaMod = 2))
        assertEquals(4 + 3, MesmeristEngine.trickUsesPerDay(8, chaMod = 3))
        assertEquals(10 + 0, MesmeristEngine.trickUsesPerDay(20, chaMod = -1))
    }

    @Test
    fun `stare penalty is only two tiers, no fabricated jump at 14th`() {
        assertEquals(2, MesmeristEngine.starePenalty(1))
        assertEquals(2, MesmeristEngine.starePenalty(7))
        assertEquals(3, MesmeristEngine.starePenalty(8))
        assertEquals(3, MesmeristEngine.starePenalty(14))
        assertEquals(3, MesmeristEngine.starePenalty(20))
    }

    @Test
    fun `trick save DC and tricks known match OA formulas`() {
        assertEquals(10 + 2 + 3, MesmeristEngine.trickSaveDC(4, chaMod = 3))
        assertEquals(1, MesmeristEngine.tricksKnown(1))
        assertEquals(2, MesmeristEngine.tricksKnown(2))
        assertEquals(2, MesmeristEngine.tricksKnown(3))
        assertEquals(3, MesmeristEngine.tricksKnown(4))
        assertEquals(11, MesmeristEngine.tricksKnown(20))
        val publishedGrants = MesmeristClass.classDef.selectionGrantsByLevel.values.flatten()
            .count { it.selectionKey == MesmeristOptions.TRICK_SELECTION }
        assertEquals(MesmeristEngine.tricksKnown(20), publishedGrants)
    }

    @Test
    fun `base and Cult Master trick catalogs retain their published scopes`() {
        val unsupported = setOf(
            "mesmerist_trick_forced_reposition",
            "mesmerist_trick_mesmeric_seal",
            "mesmerist_trick_spatial_reflection",
            "mesmerist_trick_cursed_weariness",
            "mesmerist_trick_reflect_fear",
        )
        val ids = MesmeristOptions.tricks.filterNot { it.poolId == MesmeristOptions.MASTERFUL_TRICK_POOL }.map { it.id }.toSet()
        assertEquals(17, ids.size)
        assertTrue(unsupported.none { it in MesmeristOptions.all.map(SelectableOptionDef::id) })
        assertEquals(
            setOf(
                "mesmerist_trick_double",
                "mesmerist_trick_extol",
                "mesmerist_trick_avenge_me",
                "mesmerist_trick_die_for_me",
            ),
            MesmeristOptions.cultMasterTricks.mapTo(linkedSetOf(), SelectableOptionDef::id),
        )
    }

    @Test
    fun `bold stare catalog includes OA and Occult Origins devilbane entries`() {
        val names = MesmeristOptions.boldStares.map { it.name }.toSet()
        assertEquals(
            setOf(
                "Allure", "Disorientation", "Psychic Inception", "Sapped Magic", "Sluggishness", "Susceptibility", "Timidity",
                "Devilbane Binding", "Devilbane Dampening", "Devilbane Dismissal", "Devilbane Impediment",
                "Devilbane Mundanity", "Devilbane Withering",
            ),
            names,
        )
        assertTrue(MesmeristOptions.boldStares.first { it.name == "Devilbane Binding" }.description.contains("double"))
        assertTrue(MesmeristOptions.boldStares.first { it.name == "Devilbane Withering" }.description.contains("not doubled"))
    }

    @Test
    fun `painful stare separates ally flat damage from own dice and flat damage`() {
        assertEquals(1, MesmeristEngine.painfulStareFlatDamage(1))
        assertEquals(0, MesmeristEngine.painfulStareDice(1))
        assertEquals("1 precision", MesmeristEngine.painfulStareOwnDamageDisplay(1))
        assertEquals(5, MesmeristEngine.painfulStareFlatDamage(11))
        assertEquals(3, MesmeristEngine.painfulStareDice(11))
        assertEquals("3d6+5 precision", MesmeristEngine.painfulStareOwnDamageDisplay(11))

        val actions = MesmeristEngine.classActions(mesmerist(11), emptySet(), chaMod = 2, bab = 8)
            .associateBy { it.id }
        assertEquals("3d6+5 precision", actions.getValue("mesmerist_painful_stare").damage)
        assertEquals("5 precision", actions.getValue("mesmerist_painful_stare_ally").damage)
        assertTrue(actions.getValue("mesmerist_painful_stare").effect.contains("not multiplied"))
    }

    private fun mesmerist(
        level: Int,
        boldStareIds: Map<Int, String> = emptyMap(),
        archetypeIds: Set<String> = emptySet(),
        trickIds: Map<Int, String> = emptyMap(),
    ) = Character(
        id = "mesmerist-test",
        name = "Mesmerist Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 14 }),
        levels = (1..level).map {
            CharacterLevel(
                level = it,
                classId = "mesmerist",
                archetypeIds = if (it == 1) archetypeIds else emptySet(),
                selections = buildMap {
                    boldStareIds[it]?.let { id ->
                        put(MesmeristOptions.BOLD_STARE_SELECTION, mapOf(id to 1))
                    }
                    trickIds[it]?.let { id ->
                        put(MesmeristOptions.TRICK_SELECTION, mapOf(id to 1))
                    }
                },
            )
        },
    )

    @Test
    fun `Cult Master tricks are rejected for base Mesmerists and accepted for the archetype`() {
        val selection = mapOf(1 to "mesmerist_trick_double")
        val base = mesmerist(1, trickIds = selection)
        val cultMaster = mesmerist(1, archetypeIds = setOf("mesmerist_cult_master"), trickIds = selection)

        assertTrue(computeSelectionViolations(base, rules).any { "unmet prerequisites" in it.message })
        assertTrue(computeSelectionViolations(cultMaster, rules).isEmpty())
    }

    @Test
    fun `selected bold stare names surface on the hypnotic stare action`() {
        val c = mesmerist(7, boldStareIds = mapOf(3 to "mesmerist_bold_disorientation"))
        val mods = MesmeristEngine.classActions(c, setOf("mesmerist_hypnotic_stare"), chaMod = 2, bab = 5)
        val stareAction = mods.single { it.id == "mesmerist_hypnotic_stare" }
        assertTrue(stareAction.effect.contains("Disorientation"))
        assertTrue(stareAction.effect.contains("attack rolls"))
    }

    @Test
    fun `mesmerist actions surface on a real computed sheet`() {
        val c = mesmerist(3, boldStareIds = mapOf(3 to "mesmerist_bold_allure"))
        val sheet = computeCharacterSheet(c, rules)
        assertTrue(sheet.classOptionActions.any { it.id == "mesmerist_hypnotic_stare" && it.effect.contains("Allure") })
        assertTrue(sheet.classOptionActions.any { it.id == "mesmerist_implant_trick" && it.effect.contains("DC 13") })
    }
}

package com.grimlore.app.content

import com.grimlore.app.engine.KineticistEngine
import com.grimlore.app.engine.MediumEngine
import com.grimlore.app.engine.MesmeristEngine
import com.grimlore.app.engine.OccultistEngine
import com.grimlore.app.engine.computeCharacterSheet
import com.grimlore.app.engine.computeTrackedResourceDefinitions
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.StatTarget
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * L3 deep packages for Kineticist, Medium, Mesmerist, Occultist.
 * Psychic/Spiritualist covered by their own tests — not re-owned here.
 */
class OccultClassesDeepTest {
    private val rules = defaultRulesDatabase()

    private fun scores(
        str: Int = 10,
        dex: Int = 12,
        con: Int = 16,
        int: Int = 14,
        wis: Int = 10,
        cha: Int = 14,
    ) = AbilityScores(
        mapOf(
            Ability.STR to str,
            Ability.DEX to dex,
            Ability.CON to con,
            Ability.INT to int,
            Ability.WIS to wis,
            Ability.CHA to cha,
        ),
    )

    private fun leveled(
        classId: String,
        levels: Int,
        selectionsAt1: Map<String, Map<String, Int>> = emptyMap(),
        abilities: AbilityScores = scores(),
    ): Character {
        val levelsList = (1..levels).map { lvl ->
            CharacterLevel(
                level = lvl,
                classId = classId,
                selections = if (lvl == 1) selectionsAt1 else emptyMap(),
            )
        }
        return Character(
            id = "$classId-test",
            name = classId,
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = abilities,
            levels = levelsList,
        )
    }

    @Test
    fun `all six occult classes registered with deep or preserved packages`() {
        listOf("kineticist", "medium", "mesmerist", "occultist", "psychic", "spiritualist").forEach { id ->
            assertNotNull(rules.classes[id])
            assertTrue("$id should have features", rules.classes.getValue(id).classFeaturesByLevel.isNotEmpty())
        }
        // Deep packages replace scrape for the four new ones
        assertEquals(KineticistClass.classDef.hitDie, rules.classes.getValue("kineticist").hitDie)
        assertEquals(MediumClass.classDef.spellcastingAbility, rules.classes.getValue("medium").spellcastingAbility)
        assertEquals(MesmeristClass.classDef.skillPointsPerLevel, rules.classes.getValue("mesmerist").skillPointsPerLevel)
        assertEquals(OccultistClass.classDef.spellcastingAbility, rules.classes.getValue("occultist").spellcastingAbility)
        // Preserve psychic/spiritualist deep packages
        assertTrue(rules.classFeatures.containsKey("psychic_phrenic_pool"))
        assertTrue(rules.classFeatures.containsKey("spiritualist_phantom"))
    }

    @Test
    fun `kineticist burn pool and element selection`() {
        val character = leveled(
            "kineticist",
            6,
            mapOf(
                KineticistElements.ELEMENT_SELECTION to mapOf("kineticist_element_fire" to 1),
                KineticistElements.INFUSION_SELECTION to mapOf("kineticist_infusion_kinetic_blade" to 1),
            ),
            abilities = scores(con = 16),
        )
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.contains("kineticist_burn"))
        assertTrue(sheet.classFeatures.contains("kineticist_elemental_overflow"))
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        val burn = pools.single { it.id == "kineticist_burn" }
        // max burn = 3 + Con(+3) = 6
        assertEquals(6, burn.maximum)
        assertTrue(pools.any { it.id == "kineticist_internal_buffer" })
        assertEquals("fire", KineticistEngine.selectedPrimaryElement(character))
        assertEquals(3, KineticistEngine.blastDamageDice(6)) // 1 + 5/2
    }

    @Test
    fun `medium spirit bonus and surge pool`() {
        val character = leveled(
            "medium",
            8,
            mapOf(MediumSpirits.SPIRIT_SELECTION to mapOf("medium_spirit_champion" to 1)),
            abilities = scores(cha = 16, str = 14),
        )
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.contains("medium_spirit"))
        assertEquals("champion", MediumEngine.selectedSpiritKey(character))
        assertEquals(3, MediumEngine.spiritBonus(8))
        // Spirit Bonus (OA p. 35) applies to attack/damage/Fortitude for Champion, not to the
        // Strength score itself (fixed 2026-08-05 - see MediumEngineTest for the full breakdown).
        assertEquals(14, sheet.abilityScores[Ability.STR])
        val mods = MediumEngine.resolveModifiers(character, setOf("medium_spirit_bonus"), rules)
        assertTrue(mods.any { it.target == StatTarget.SAVE_FORTITUDE && it.amount == 3 })
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        assertTrue(pools.any { it.id == "medium_taboo_free_surges" && it.maximum == 2 })
        assertTrue(pools.none { it.id == "medium_spirit_surge" })
    }

    @Test
    fun `mesmerist tricks and towering ego`() {
        val character = leveled(
            "mesmerist",
            5,
            mapOf(
                MesmeristOptions.TRICK_SELECTION to mapOf("mesmerist_trick_mesmeric_mirror" to 1),
            ),
            abilities = scores(cha = 16),
        )
        // need bold stare at 3 - selection only at 1 in helper; features still present
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.contains("mesmerist_hypnotic_stare"))
        assertTrue(sheet.classFeatures.contains("mesmerist_towering_ego"))
        assertTrue(sheet.classFeatures.contains("mesmerist_manifold_tricks"))
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        val tricks = pools.single { it.id == "mesmerist_tricks" }
        // OA p. 40: 1/2 mesmerist level (min 1) + Cha bonus = 5/2 (=2) + 3 = 5 (fixed 2026-08-05;
        // previously used full level instead of half, giving a wrong 8).
        assertEquals(5, tricks.maximum)
        assertEquals(2, MesmeristEngine.manifoldMaxImplants(5))
    }

    @Test
    fun `occultist mental focus and implements`() {
        val character = leveled(
            "occultist",
            6,
            mapOf(
                OccultistImplements.IMPLEMENT_SELECTION to mapOf(
                    "occultist_implement_abjuration" to 1,
                    "occultist_implement_evocation" to 1,
                ),
                OccultistImplements.FOCUS_POWER_SELECTION to mapOf("occultist_power_energy_ray" to 1),
            ),
            abilities = scores(int = 16),
        )
        // Note: level 1 grant count is 1 implement; test still checks engine with multi selection
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.contains("occultist_mental_focus"))
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        val focus = pools.single { it.id == "occultist_mental_focus" }
        // 6 + Int(+3) = 9
        assertEquals(9, focus.maximum)
        assertTrue(OccultistEngine.selectedImplementKeys(character).contains("abjuration"))
        // Abjuration resonant resistance on saves
        assertTrue(sheet.savingThrows.getValue(com.grimlore.app.model.SavingThrow.WILL) >= 2)
    }

    @Test
    fun `selectable option pools registered`() {
        assertTrue(rules.selectableOptions.values.any { it.poolId == KineticistElements.ELEMENT_POOL })
        assertTrue(rules.selectableOptions.values.any { it.poolId == KineticistElements.INFUSION_POOL })
        assertTrue(rules.selectableOptions.values.any { it.poolId == MediumSpirits.SPIRIT_POOL })
        assertTrue(rules.selectableOptions.values.any { it.poolId == MesmeristOptions.TRICK_POOL })
        assertTrue(rules.selectableOptions.values.any { it.poolId == MesmeristOptions.BOLD_STARE_POOL })
        assertTrue(rules.selectableOptions.values.any { it.poolId == OccultistImplements.IMPLEMENT_POOL })
        assertTrue(rules.selectableOptions.values.any { it.poolId == OccultistImplements.FOCUS_POWER_POOL })
    }
}

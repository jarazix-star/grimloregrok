package com.grimlore.app.engine

import com.grimlore.app.content.KineticistElements
import com.grimlore.app.content.MediumSpirits
import com.grimlore.app.content.MesmeristOptions
import com.grimlore.app.content.OccultistImplements
import com.grimlore.app.content.PsychicAmplifications
import com.grimlore.app.content.PsychicDisciplines
import com.grimlore.app.content.SpiritualistEmotionalFoci
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.Prerequisite
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Deep L3 surface checks for all six Occult Adventures classes:
 * catalogs, resource pools, and classOptionActions on the sheet.
 */
class OccultL3DeepTest {
    private val rules by lazy { defaultRulesDatabase() }

    private fun char(
        classId: String,
        levels: Int,
        selections: Map<String, Map<String, Int>> = emptyMap(),
        wis: Int = 14,
        cha: Int = 14,
        intScore: Int = 14,
        con: Int = 14,
        dex: Int = 14,
    ): Character {
        val levelsList = (1..levels).map { lvl ->
            CharacterLevel(
                level = lvl,
                classId = classId,
                selections = if (lvl == 1) selections else emptyMap(),
            )
        }
        return Character(
            id = "$classId-l3",
            name = classId,
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(
                mapOf(
                    Ability.STR to 10,
                    Ability.DEX to dex,
                    Ability.CON to con,
                    Ability.INT to intScore,
                    Ability.WIS to wis,
                    Ability.CHA to cha,
                ),
            ),
            levels = levelsList,
        )
    }

    @Test
    fun kineticistCatalogAndActions() {
        assertTrue(KineticistElements.infusions.size >= 35)
        assertTrue(KineticistElements.utilities.size >= 20)
        assertTrue(KineticistElements.composites.size >= 8)
        assertTrue(rules.selectableOptions.containsKey("kineticist_infusion_kinetic_blade"))
        assertTrue(rules.selectableOptions.containsKey("kineticist_composite_magma"))

        val base = char(
            "kineticist", 8,
            selections = mapOf(
                KineticistElements.ELEMENT_SELECTION to mapOf("kineticist_element_fire" to 1),
            ),
            con = 16, dex = 14,
        )
        val c = base.copy(
            levels = base.levels.map { level ->
                if (level.level == 7) {
                    level.copy(
                        selections = mapOf(
                            KineticistElements.EXPANDED_ELEMENT_SELECTION to
                                mapOf("kineticist_expanded_fire" to 1),
                        ),
                    )
                } else level
            },
        )
        val sheet = computeCharacterSheet(c, rules)
        val pools = resolveTrackedResources(c, sheet, rules).map { it.definition.id }.toSet()
        assertTrue("kineticist_burn" in pools)
        assertTrue(sheet.classOptionActions.any { it.id == "kineticist_simple_blast" })
        assertTrue(sheet.classOptionActions.any { it.id == "kineticist_gather_power" })
        assertTrue(sheet.classOptionActions.any { it.id == "kineticist_composite_blue_flame" })
        assertEquals(1 + (8 - 1) / 2, KineticistEngine.blastDamageDice(8))
    }

    @Test
    fun mediumSpiritPowersAndActions() {
        assertEquals(6, MediumSpirits.spirits.size)
        assertTrue(MediumSpirits.powerOptions.size >= 20)
        assertTrue(rules.selectableOptions.containsKey("medium_spirit_archmage"))
        assertTrue(rules.selectableOptions.containsKey("medium_power_champion_sudden_attack"))

        val c = char(
            "medium", 6,
            selections = mapOf(
                MediumSpirits.SPIRIT_SELECTION to mapOf("medium_spirit_champion" to 1),
            ),
            cha = 16,
        )
        val sheet = computeCharacterSheet(c, rules)
        assertTrue(sheet.classOptionActions.any { it.id == "medium_spirit_surge" })
        assertTrue(sheet.classOptionActions.any { it.id.contains("sudden_attack") })
        assertTrue(sheet.classOptionActions.any { it.id == "medium_taboo" })
        val pools = resolveTrackedResources(c, sheet, rules).map { it.definition.id }.toSet()
        assertTrue("medium_spirit" in pools)
        assertTrue("medium_taboo_free_surges" in pools)
        assertTrue("medium_spirit_surge" !in pools)
    }

    @Test
    fun mesmeristStareAndTricks() {
        // OA p. 40-45: 17 base regular tricks + 9 base masterful tricks = 26. The separate Cult
        // Master list on p. 96-97 adds Double, Extol, Avenge Me, and Die for Me with a typed
        // archetype prerequisite. Spatial Reflection, Cursed Weariness, and Reflect Fear were the
        // unsupported entries removed during the audit.
        assertEquals(26, MesmeristOptions.tricks.size)
        assertEquals(4, MesmeristOptions.cultMasterTricks.size)
        assertTrue(MesmeristOptions.cultMasterTricks.all {
            Prerequisite.HasArchetype("mesmerist_cult_master") in it.prerequisites
        })
        // OA p. 43-44 has 7 base improvements; Occult Origins p. 13 adds 6 Devilbane Gazes.
        assertEquals(13, MesmeristOptions.boldStares.size)
        val c = char("mesmerist", 5, cha = 16)
        val sheet = computeCharacterSheet(c, rules)
        assertTrue(sheet.classOptionActions.any { it.id == "mesmerist_hypnotic_stare" })
        assertTrue(sheet.classOptionActions.any { it.id == "mesmerist_painful_stare" })
        assertTrue(sheet.classOptionActions.any { it.id == "mesmerist_painful_stare_ally" })
        assertTrue(sheet.classOptionActions.any { it.id == "mesmerist_implant_trick" })
        assertEquals(5 / 3, MesmeristEngine.painfulStareDice(5))
        assertEquals(2, MesmeristEngine.painfulStareFlatDamage(5))
        assertEquals(2, MesmeristEngine.starePenalty(5))
        assertEquals(3, MesmeristEngine.starePenalty(8))
    }

    @Test
    fun occultistFocusCatalogAndActions() {
        assertTrue(OccultistImplements.focusPowers.size >= 45)
        assertEquals(8, OccultistImplements.implements.size)
        val c = char(
            "occultist", 5,
            selections = mapOf(
                OccultistImplements.IMPLEMENT_SELECTION to mapOf(
                    "occultist_implement_evocation" to 1,
                    "occultist_implement_abjuration" to 1,
                ),
            ),
            intScore = 16,
        )
        val sheet = computeCharacterSheet(c, rules)
        assertTrue(sheet.classOptionActions.any { it.id == "occultist_mental_focus" })
        assertTrue(sheet.classOptionActions.any { it.id == "occultist_power_energy_ray" })
        val pools = resolveTrackedResources(c, sheet, rules).map { it.definition.id }.toSet()
        assertTrue("occultist_mental_focus" in pools)
        assertTrue(pools.any { it.startsWith("occultist_invest_") })
    }

    @Test
    fun psychicAmpsAndDisciplineActions() {
        assertTrue(PsychicAmplifications.all.size >= 25)
        assertTrue(PsychicDisciplines.specs.size >= 8)
        val c = char(
            "psychic", 5,
            selections = mapOf(
                PsychicDisciplines.DISCIPLINE_SELECTION to mapOf("psychic_discipline_lore" to 1),
            ),
            wis = 16,
        )
        val sheet = computeCharacterSheet(c, rules)
        assertTrue(sheet.classOptionActions.any { it.id == "psychic_amplification" })
        assertTrue(sheet.classOptionActions.any { it.id == "psychic_phrenic_pool" || it.category == "Psychic" })
        val pools = resolveTrackedResources(c, sheet, rules).map { it.definition.id }.toSet()
        assertTrue("psychic_phrenic_pool" in pools)
    }

    @Test
    fun spiritualistPhantomActions() {
        val c = char(
            "spiritualist", 6,
            selections = mapOf(
                SpiritualistEmotionalFoci.FOCUS_SELECTION to mapOf("spiritualist_focus_anger" to 1),
            ),
            wis = 16,
        )
        val sheet = computeCharacterSheet(c, rules)
        assertTrue(sheet.classOptionActions.any { it.id == "spiritualist_manifest_phantom" })
        assertTrue(sheet.classOptionActions.any { it.id == "spiritualist_phantom_recall" })
        assertTrue(sheet.classOptionActions.any { it.id == "spiritualist_bonded_manifestation" })
    }

    @Test
    fun allSixHaveDeepClassDefsInDatabase() {
        listOf("kineticist", "medium", "mesmerist", "occultist", "psychic", "spiritualist").forEach { id ->
            val def = rules.classes[id]
            assertTrue("$id missing", def != null)
            assertTrue("$id features", def!!.classFeaturesByLevel.isNotEmpty())
        }
    }
}

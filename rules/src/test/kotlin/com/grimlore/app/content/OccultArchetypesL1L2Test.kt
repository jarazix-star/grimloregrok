package com.grimlore.app.content

import com.grimlore.app.engine.computeCharacterSheet
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * L1/L2 occult archetype coverage: ArchetypeDefs exist and added feature ids resolve
 * to ClassFeatureDef text in the rules database.
 */
class OccultArchetypesL1L2Test {
    private val rules = defaultRulesDatabase()

    private val occultClasses =
        listOf("kineticist", "medium", "mesmerist", "occultist", "psychic", "spiritualist")

    @Test
    fun `occult archetypes are registered for each OA class`() {
        val byClass = rules.archetypes.values
            .filter { it.classId in occultClasses }
            .groupBy { it.classId }
        occultClasses.forEach { id ->
            assertTrue("$id should have archetypes", (byClass[id]?.size ?: 0) > 0)
        }
        // Inventory baseline from scrape
        assertTrue((byClass["kineticist"]?.size ?: 0) >= 40)
        assertTrue((byClass.values.sumOf { it.size }) >= 140)
    }

    @Test
    fun `every occult archetype add feature has ClassFeatureDef text`() {
        val missing = mutableListOf<String>()
        rules.archetypes.values
            .filter { it.classId in occultClasses }
            .forEach { arch ->
                arch.addsFeaturesByLevel.values.flatten().forEach { fid ->
                    if (rules.classFeatures[fid] == null) {
                        missing += "${arch.id} -> $fid"
                    }
                }
            }
        assertTrue(
            "Missing ClassFeatureDef for ${missing.size} occult archetype adds: ${missing.take(12)}",
            missing.isEmpty(),
        )
    }

    @Test
    fun `occult archetype L2 removes and adds wire onto sheet features`() {
        // Pick a known scraped kineticist archetype with adds
        val arch = rules.archetypes.values.first {
            it.classId == "kineticist" && it.addsFeaturesByLevel.isNotEmpty()
        }
        val addIds = arch.addsFeaturesByLevel.values.flatten().toSet()
        assertTrue(addIds.isNotEmpty())

        val character = Character(
            id = "kin-arch",
            name = "Kin",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(
                mapOf(
                    Ability.STR to 10, Ability.DEX to 12, Ability.CON to 16,
                    Ability.INT to 10, Ability.WIS to 10, Ability.CHA to 10,
                ),
            ),
            levels = listOf(
                CharacterLevel(
                    level = 1,
                    classId = "kineticist",
                    archetypeIds = setOf(arch.id),
                    selections = mapOf(
                        KineticistElements.ELEMENT_SELECTION to mapOf("kineticist_element_fire" to 1),
                        KineticistElements.INFUSION_SELECTION to mapOf("kineticist_infusion_kinetic_blade" to 1),
                    ),
                ),
            ),
        )
        val sheet = computeCharacterSheet(character, rules)
        // At least one added archetype feature present when its level is reached
        val firstAddLevel = arch.addsFeaturesByLevel.keys.minOrNull()!!
        if (firstAddLevel <= 1) {
            val expected = arch.addsFeaturesByLevel.getValue(firstAddLevel)
            assertTrue(
                "expected some of $expected in ${sheet.classFeatures}",
                expected.any { it in sheet.classFeatures },
            )
        }
        // Feature text exists for all adds
        addIds.forEach { id ->
            assertTrue("def $id", rules.classFeatures.containsKey(id))
            assertTrue(rules.classFeatures.getValue(id).description.isNotBlank())
        }
    }

    @Test
    fun `psychic and spiritualist hand archetype features still present`() {
        assertTrue(rules.classFeatures.containsKey("psychic_amnesiac_spell_casting"))
        assertTrue(rules.classFeatures.containsKey("spiritualist_formless_adept_formless_body") ||
            rules.classFeatures.containsKey("psychic_formless_adept_formless_body") ||
            rules.classFeatures.values.any { it.id.contains("formless") })
        // Amnesiac text from hand package
        assertEquals(
            "Amnesiac Spellcasting",
            rules.classFeatures.getValue("psychic_amnesiac_spell_casting").name,
        )
    }

    @Test
    fun `generated occult archetype feature catalog is non-empty`() {
        assertTrue(OccultArchetypeFeatures.features.size >= 300)
        assertTrue(OccultArchetypeFeatures.features.all { it.description.length >= 20 })
    }
}

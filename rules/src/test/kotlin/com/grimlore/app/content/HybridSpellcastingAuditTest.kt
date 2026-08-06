package com.grimlore.app.content

import com.grimlore.app.model.CasterTradition
import com.grimlore.app.model.CasterType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies ACG hybrid skill ranks, caster types, spell tables, and spell-list tagging
 * after [withVerifiedSpellcasting] / [HybridSpellLists] assembly.
 */
class HybridSpellcastingAuditTest {
    private val rules by lazy { defaultRulesDatabase() }

    private val hybrids = listOf(
        "arcanist", "bloodrager", "brawler", "hunter", "investigator",
        "shaman", "skald", "slayer", "swashbuckler", "warpriest",
    )

    @Test
    fun skillPointsPerLevelMatchAcg() {
        val expected = mapOf(
            "arcanist" to 2,
            "bloodrager" to 4,
            "brawler" to 4,
            "hunter" to 6,
            "investigator" to 6,
            "shaman" to 4,
            "skald" to 4,
            "slayer" to 6,
            "swashbuckler" to 4,
            "warpriest" to 2,
        )
        for ((id, pts) in expected) {
            assertEquals(id, pts, rules.classes.getValue(id).skillPointsPerLevel)
        }
    }

    @Test
    fun classSkillsContainCorePublishedSkills() {
        // Spot-check d20pfsrd class skill anchors (not exhaustive TYPE expansions).
        fun has(id: String, vararg skills: String) {
            val set = rules.classes.getValue(id).classSkills
            for (s in skills) assertTrue("$id missing $s", s in set)
        }
        has("arcanist", "spellcraft", "use_magic_device", "knowledge_arcana", "fly")
        has("bloodrager", "intimidate", "knowledge_arcana", "survival", "swim")
        has("brawler", "acrobatics", "escape_artist", "sense_motive")
        has("hunter", "handle_animal", "knowledge_nature", "survival", "stealth")
        has("investigator", "disable_device", "sense_motive", "spellcraft", "stealth")
        has("shaman", "heal", "knowledge_religion", "spellcraft", "survival")
        has("skald", "perform", "use_magic_device", "intimidate", "spellcraft")
        has("slayer", "stealth", "survival", "bluff", "sense_motive")
        has("swashbuckler", "acrobatics", "bluff", "sleight_of_hand")
        has("warpriest", "knowledge_religion", "spellcraft", "sense_motive")
    }

    @Test
    fun casterTypesAndSpellTables() {
        val arcanist = rules.classes.getValue("arcanist")
        assertEquals(CasterType.HYBRID, arcanist.casterType)
        assertEquals(CasterTradition.ARCANE, arcanist.casterTradition)
        assertTrue(arcanist.spellsPerDayTable.isNotEmpty())
        assertTrue(arcanist.spellsPreparedTable.isNotEmpty())
        // L1: 2 slots of 1st (spontaneous spend) and prepare 4 cantrips + 2 first
        assertEquals(mapOf(1 to 2), arcanist.spellsPerDayTable[1]?.filterKeys { it > 0 })
        assertEquals(4, arcanist.spellsPreparedTable[1]?.get(0))
        assertEquals(2, arcanist.spellsPreparedTable[1]?.get(1))

        val bloodrager = rules.classes.getValue("bloodrager")
        assertEquals(CasterType.SPONTANEOUS, bloodrager.casterType)
        assertEquals(mapOf(1 to 1), bloodrager.spellsPerDayTable[4])
        assertEquals(mapOf(1 to 4, 2 to 4, 3 to 3, 4 to 2), bloodrager.spellsPerDayTable[20])

        val hunter = rules.classes.getValue("hunter")
        assertEquals(CasterType.SPONTANEOUS, hunter.casterType)
        assertEquals(CasterTradition.DIVINE, hunter.casterTradition)
        assertEquals(mapOf(1 to 1), hunter.spellsPerDayTable[1])
        assertEquals(5, hunter.spellsPerDayTable[20]?.get(6))

        val investigator = rules.classes.getValue("investigator")
        assertEquals(CasterType.PREPARED, investigator.casterType)
        assertEquals(CasterTradition.OTHER, investigator.casterTradition)
        assertEquals(mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 5, 6 to 5), investigator.spellsPerDayTable[20])

        val shaman = rules.classes.getValue("shaman")
        assertEquals(CasterType.PREPARED, shaman.casterType)
        // Wizard-style prepared 9-level: L1 = 3 orisons + 1 first-level
        assertEquals(3, shaman.spellsPerDayTable[1]?.get(0))
        assertEquals(1, shaman.spellsPerDayTable[1]?.get(1))
        assertEquals(4, shaman.spellsPerDayTable[20]?.get(9))

        val skald = rules.classes.getValue("skald")
        assertEquals(CasterType.SPONTANEOUS, skald.casterType)
        assertEquals(mapOf(1 to 1), skald.spellsPerDayTable[1])

        val warpriest = rules.classes.getValue("warpriest")
        assertEquals(CasterType.PREPARED, warpriest.casterType)
        assertEquals(3, warpriest.spellsPerDayTable[1]?.get(0))
        assertEquals(5, warpriest.spellsPerDayTable[20]?.get(6))

        // Non-casters
        assertEquals(null, rules.classes.getValue("brawler").casterType)
        assertEquals(null, rules.classes.getValue("slayer").casterType)
        assertEquals(null, rules.classes.getValue("swashbuckler").casterType)
        assertTrue(rules.classes.getValue("brawler").spellsPerDayTable.isEmpty())
    }

    @Test
    fun hybridSpellListsMirrorParents() {
        fun count(classId: String): Int =
            rules.spells.values.count { classId in it.levelsByClass }

        val wizard = count("wizard")
        val arcanist = count("arcanist")
        assertTrue("arcanist ($arcanist) should approach wizard ($wizard)", arcanist >= wizard * 0.9)

        val alchemist = count("alchemist")
        val investigator = count("investigator")
        assertTrue("alchemist formulae list should be substantial, got $alchemist", alchemist >= 50)
        assertTrue(
            "investigator ($investigator) should cover alchemist ($alchemist)",
            investigator >= alchemist,
        )
        // Spot-check common extracts exist on both lists after AlchemistSpellList.applyTo
        fun level(classId: String, spellId: String): Int? =
            rules.spells[spellId]?.levelsByClass?.get(classId)
        assertEquals(1, level("alchemist", "cure_light_wounds"))
        assertEquals(1, level("investigator", "cure_light_wounds"))
        assertEquals(2, level("alchemist", "invisibility"))
        assertEquals(2, level("investigator", "invisibility"))
        assertEquals(3, level("alchemist", "haste"))
        assertEquals(3, level("investigator", "fly"))

        val bard = count("bard")
        val skald = count("skald")
        assertTrue("skald ($skald) should cover bard ($bard)", skald >= bard)

        val cleric = count("cleric")
        val warpriest = count("warpriest")
        assertTrue("warpriest ($warpriest) should cover cleric ($cleric)", warpriest >= cleric)

        val hunter = count("hunter")
        assertTrue("hunter should have a real list, got $hunter", hunter >= 50)

        val bloodrager = count("bloodrager")
        assertTrue("bloodrager list present, got $bloodrager", bloodrager >= 50)

        val shaman = count("shaman")
        assertTrue("shaman should gain tags, got $shaman", shaman >= 20)
    }

    @Test
    fun allHybridsPresent() {
        for (id in hybrids) {
            assertTrue(id, rules.classes.containsKey(id))
        }
    }
}

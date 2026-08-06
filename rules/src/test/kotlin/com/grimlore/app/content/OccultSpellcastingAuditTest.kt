package com.grimlore.app.content

import com.grimlore.app.model.CasterTradition
import com.grimlore.app.model.CasterType
import com.grimlore.app.model.WeaponProficiency
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies OA skill ranks/lists, caster types, spell tables, and spell-list tagging
 * against PCGen OA + d20pfsrd after assembly.
 */
class OccultSpellcastingAuditTest {
    private val rules by lazy { defaultRulesDatabase() }

    private val occult = listOf(
        "kineticist", "medium", "mesmerist", "occultist", "psychic", "spiritualist",
    )

    @Test
    fun skillPointsMatchOa() {
        val expected = mapOf(
            "kineticist" to 4,
            "medium" to 4,
            "mesmerist" to 6,
            "occultist" to 4,
            "psychic" to 2,
            "spiritualist" to 4,
        )
        for ((id, pts) in expected) {
            assertEquals(id, pts, rules.classes.getValue(id).skillPointsPerLevel)
        }
    }

    @Test
    fun classSkillsMatchD20pfsrdAnchors() {
        fun has(id: String, vararg skills: String) {
            val set = rules.classes.getValue(id).classSkills
            for (s in skills) assertTrue("$id missing $s", s in set)
        }
        // Kineticist: no Knowledge skills on the base list (d20pfsrd)
        has("kineticist", "acrobatics", "heal", "intimidate", "perception", "stealth", "use_magic_device")
        has("medium", "bluff", "diplomacy", "knowledge_planes", "spellcraft", "use_magic_device")
        has("mesmerist", "bluff", "disguise", "sense_motive", "sleight_of_hand", "stealth")
        has("occultist", "appraise", "disable_device", "knowledge_history", "spellcraft", "use_magic_device")
        has("psychic", "bluff", "knowledge_arcana", "linguistics", "sense_motive", "spellcraft")
        has("spiritualist", "heal", "intimidate", "knowledge_religion", "spellcraft", "use_magic_device")
    }

    @Test
    fun casterTypesAndSpellTables() {
        val kineticist = rules.classes.getValue("kineticist")
        assertEquals(null, kineticist.casterType)
        assertTrue(kineticist.spellsPerDayTable.isEmpty())

        val medium = rules.classes.getValue("medium")
        assertEquals(CasterType.SPONTANEOUS, medium.casterType)
        assertEquals(CasterTradition.OTHER, medium.casterTradition)
        assertEquals(mapOf(1 to 1), medium.spellsPerDayTable[4])
        assertEquals(mapOf(1 to 4, 2 to 4, 3 to 3, 4 to 2), medium.spellsPerDayTable[20])

        val mesmerist = rules.classes.getValue("mesmerist")
        assertEquals(CasterType.SPONTANEOUS, mesmerist.casterType)
        assertEquals(mapOf(1 to 1), mesmerist.spellsPerDayTable[1])
        assertEquals(5, mesmerist.spellsPerDayTable[20]?.get(6))

        val occultist = rules.classes.getValue("occultist")
        assertEquals(CasterType.SPONTANEOUS, occultist.casterType)
        assertEquals(AbilityInt, occultist.spellcastingAbility)
        assertEquals(mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 5, 6 to 5), occultist.spellsPerDayTable[20])
        assertTrue(WeaponProficiency.MARTIAL in occultist.weaponProficiencyCategories)

        val psychic = rules.classes.getValue("psychic")
        assertEquals(CasterType.SPONTANEOUS, psychic.casterType)
        // Psychic is sorcerer-style unlocks, NOT oracle: L1 = 3 first-level, no 0-level slots
        assertEquals(mapOf(1 to 3), psychic.spellsPerDayTable[1])
        assertEquals(null, psychic.spellsPerDayTable[1]?.get(0))
        assertEquals(mapOf(1 to 6, 2 to 3), psychic.spellsPerDayTable[4])
        assertEquals(6, psychic.spellsPerDayTable[20]?.get(9))

        val spiritualist = rules.classes.getValue("spiritualist")
        assertEquals(CasterType.SPONTANEOUS, spiritualist.casterType)
        assertEquals(mapOf(1 to 1), spiritualist.spellsPerDayTable[1])
        assertEquals(5, spiritualist.spellsPerDayTable[20]?.get(6))
    }

    @Test
    fun spellListsTagged() {
        fun count(classId: String): Int =
            rules.spells.values.count { classId in it.levelsByClass }

        assertTrue("psychic list", count("psychic") >= 100)
        assertTrue("spiritualist list", count("spiritualist") >= 50)
        assertTrue("medium list", count("medium") >= 20)
        assertTrue("mesmerist list", count("mesmerist") >= 30)
        assertTrue("occultist list", count("occultist") >= 50)
        assertEquals(0, count("kineticist"))
    }

    @Test
    fun allOccultPresent() {
        for (id in occult) assertTrue(id, rules.classes.containsKey(id))
    }

    // Local alias so Ability.INT compares cleanly without extra import noise
    private val AbilityInt = com.grimlore.app.model.Ability.INT
}

package com.grimlore.app.engine

import com.grimlore.app.content.OccultBaseMissingSpells
import com.grimlore.app.content.OccultBaseSpellLists
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.levelForCastingClass
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class OccultBaseSpellListTest {
    private val rules = defaultRulesDatabase()

    private val expected = mapOf(
        "medium" to OccultBaseSpellLists.mediumLevels,
        "mesmerist" to OccultBaseSpellLists.mesmeristLevels,
        "occultist" to OccultBaseSpellLists.occultistLevels,
        "psychic" to OccultBaseSpellLists.psychicLevels,
        "spiritualist" to OccultBaseSpellLists.spiritualistLevels,
    )

    @Test
    fun `generated occult lists are complete registered and resolvable`() {
        assertEquals(
            mapOf("medium" to 303, "mesmerist" to 449, "occultist" to 414, "psychic" to 874, "spiritualist" to 330),
            expected.mapValues { it.value.size },
        )
        assertEquals(6, OccultBaseMissingSpells.all.size)
        expected.forEach { (classId, levels) ->
            assertTrue(classId, levels.keys.all { it in rules.classes.getValue(classId).spellList })
            assertTrue(classId, levels.keys.minus(rules.spells.keys).isEmpty())
        }
    }

    @Test
    fun `occult list levels and conditional exclusions remain correct`() {
        assertEquals(2, rules.spells.getValue("accelerate_poison").levelForCastingClass("occultist"))
        assertEquals(1, rules.spells.getValue("detect_thoughts").levelForCastingClass("psychic"))
        assertEquals(2, rules.spells.getValue("haste").levelForCastingClass("medium"))
        assertEquals(1, rules.spells.getValue("charm_person").levelForCastingClass("mesmerist"))
        assertEquals(3, rules.spells.getValue("haste").levelForCastingClass("spiritualist"))

        // Psychic Detective is an Investigator archetype list and must not leak into base Psychic.
        assertFalse("psychic_detective" in rules.classes)
        assertFalse(expected.getValue("psychic").keys.any { it.startsWith("psychic_detective_") })
    }
}

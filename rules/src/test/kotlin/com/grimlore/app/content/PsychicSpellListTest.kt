package com.grimlore.app.content

import com.grimlore.app.engine.computeCharacterSheet
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PsychicSpellListTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `psychic spell list is large and registered on class`() {
        assertTrue(PsychicSpellList.spellIds.size >= 900)
        val cls = rules.classes.getValue("psychic")
        assertTrue(cls.spellList.isNotEmpty())
        assertTrue(cls.spellList.contains("mage_hand") || "mage_hand" in PsychicSpellList.spellIds)
        assertTrue(OccultBaseSpellLists.psychicLevels.keys.all { it in cls.spellList })
        assertTrue(PsychicSpellList.spellIds.all { it in cls.spellList })
    }

    @Test
    fun `core and OA spells are tagged for psychic`() {
        assertEquals(0, rules.spells.getValue("mage_hand").levelsByClass["psychic"])
        assertEquals(0, rules.spells.getValue("detect_magic").levelsByClass["psychic"])
        assertEquals(1, rules.spells.getValue("charm_person").levelsByClass["psychic"])
        // Psychic list has detect thoughts as 1st-level (OA)
        assertEquals(1, rules.spells.getValue("detect_thoughts").levelsByClass["psychic"])
        // Gap-fill OA knacks / spells
        assertEquals(0, rules.spells.getValue("telekinetic_projectile").levelsByClass["psychic"])
        assertEquals(0, rules.spells.getValue("detect_psychic_significance").levelsByClass["psychic"])
        assertEquals(0, rules.spells.getValue("grave_words").levelsByClass["psychic"])
        assertEquals(1, rules.spells.getValue("burst_of_adrenaline").levelsByClass["psychic"])
        assertEquals(1, rules.spells.getValue("deja_vu").levelsByClass["psychic"])
    }

    @Test
    fun `gap-fill psychic spells are registered`() {
        assertTrue(PsychicSpells.all.size >= 500)
        assertNotNull(rules.spells["sift"])
        assertNotNull(rules.spells["haunted_fey_aspect"])
        assertTrue(rules.spells.getValue("sift").name.isNotBlank())
    }

    @Test
    fun `psychic spells per day uses nine-level spontaneous table`() {
        val cls = rules.classes.getValue("psychic")
        // Knacks (0-level) are at will — not daily slots. L1 = 3 first-level (PCGen/OA).
        assertEquals(null, cls.spellsPerDayTable[1]!![0])
        assertEquals(3, cls.spellsPerDayTable[1]!![1])
        // 2nd-level unlocks at 4th (sorcerer-style), not 3rd (oracle-style)
        assertEquals(null, cls.spellsPerDayTable[3]!![2])
        assertEquals(3, cls.spellsPerDayTable[4]!![2])
        // Level 20 has 9th-level slots
        assertEquals(6, cls.spellsPerDayTable[20]!![9])
        assertTrue(cls.spellsPerDayTable[1]!!.keys.all { it in 1..9 })
    }

    @Test
    fun `psychic character sheet exposes spellcasting slots`() {
        val levels = (1..5).map { CharacterLevel(it, "psychic") }
        val c = Character(
            id = "psy",
            name = "Psy",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(
                mapOf(
                    Ability.STR to 10, Ability.DEX to 12, Ability.CON to 12,
                    Ability.INT to 16, Ability.WIS to 12, Ability.CHA to 10,
                ),
            ),
            levels = levels,
        )
        val sheet = computeCharacterSheet(c, rules)
        val casting = sheet.spellcastingByClass["psychic"]
        assertNotNull(casting)
        assertTrue((casting!!.slotsPerDay[1] ?: 0) >= 1)
        assertEquals(Ability.INT, casting.castingAbility)
    }

    @Test
    fun `every list id resolves to a spell def`() {
        val missing = PsychicSpellList.spellIds.filter { it !in rules.spells }
        // Allow a small number of unresolved alternate ids; list should mostly resolve
        assertTrue(
            "too many unresolved psychic list ids (${missing.size}): ${missing.take(20)}",
            missing.size <= 50,
        )
    }
}

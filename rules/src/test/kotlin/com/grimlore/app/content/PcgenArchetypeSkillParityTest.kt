package com.grimlore.app.content

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PcgenArchetypeSkillParityTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `all audited PCGen archetype skill packages are installed`() {
        assertEquals(89, PcgenArchetypeSkillParity.coveredArchetypeIds.size)
        assertTrue(PcgenArchetypeSkillParity.coveredArchetypeIds.all(rules.archetypes::containsKey))
    }

    @Test
    fun `cult leader replaces class skills and raises ranks per level`() {
        val archetype = rules.archetypes.getValue("warpriest_cult_leader")
        assertEquals(4, archetype.skillPointsPerLevelOverride)
        assertEquals(
            setOf(
                "acrobatics", "bluff", "climb", "craft", "diplomacy", "disguise", "escape_artist",
                "heal", "intimidate", "knowledge_local", "knowledge_religion", "perception",
                "profession", "sense_motive", "sleight_of_hand", "spellcraft", "stealth",
            ),
            archetype.replacesClassSkillIds,
        )
    }

    @Test
    fun `spirit guide grants all knowledge without replacing oracle base skills`() {
        val archetype = rules.archetypes.getValue("oracle_spirit_guide")
        assertNull(archetype.replacesClassSkillIds)
        assertEquals(CoreSkills.knowledgeIds, archetype.grantedClassSkillIds)
    }
}

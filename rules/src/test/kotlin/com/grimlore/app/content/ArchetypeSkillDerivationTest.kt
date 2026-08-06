package com.grimlore.app.content

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ArchetypeSkillDerivationTest {
    @Test
    fun `simple class skill grant is derived`() {
        val text = "A berserker gains Acrobatics (Dex), Knowledge (nature) (Int), and Perception (Wis) as class skills."
        val derived = deriveArchetypeClassSkills(text, CoreSkills.all)

        assertEquals(setOf("acrobatics", "knowledge_nature", "perception"), derived)
    }

    @Test
    fun `a negated clause in the same sentence is excluded, not misread as a grant`() {
        val text = "An urban barbarian does not gain Handle Animal (Cha), Knowledge (nature) (Int), or Survival (Wis) " +
            "as class skills; instead, she gains Diplomacy (Cha), Knowledge (local) (Int), Knowledge (nobility) (Int), " +
            "Linguistics (Int), and Profession (Wis) as class skills."
        val derived = deriveArchetypeClassSkills(text, CoreSkills.all)

        assertEquals(
            setOf("diplomacy", "knowledge_local", "knowledge_nobility", "linguistics", "profession"),
            derived,
        )
        assertTrue("handle_animal" !in derived)
        assertTrue("survival" !in derived)
        assertTrue("knowledge_nature" !in derived)
    }

    @Test
    fun `a subtractive grant paired with an additive one in the same sentence keeps only the grant`() {
        val text = "A charger gains Acrobatics, Knowledge (nature), and Survival as class skills, but does not " +
            "gain Climb, Handle Animal, or Ride as class skills."
        val derived = deriveArchetypeClassSkills(text, CoreSkills.all)

        assertEquals(setOf("acrobatics", "knowledge_nature", "survival"), derived)
    }

    @Test
    fun `text with no class skill grant produces nothing`() {
        val text = "This ability replaces the bonus feat gained at 1st level."
        val derived = deriveArchetypeClassSkills(text, CoreSkills.all)

        assertTrue(derived.isEmpty())
    }

    @Test
    fun `derivation is wired into the assembled database`() {
        val rules = defaultRulesDatabase()

        assertEquals(setOf("acrobatics", "knowledge_nature", "perception"), rules.archetypes.getValue("fighter_berserker").grantedClassSkillIds)
        assertTrue(rules.archetypes.values.count { it.grantedClassSkillIds.isNotEmpty() } > 100)
    }
}

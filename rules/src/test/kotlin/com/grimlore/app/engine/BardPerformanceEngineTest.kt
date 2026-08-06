package com.grimlore.app.engine

import com.grimlore.app.model.BonusType
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.StatTarget
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies BardPerformanceEngine's numeric formulas against Core Rulebook (6th Printing),
 * pp. 35-38, Table 3-3 and each performance type's own scaling text.
 */
class BardPerformanceEngineTest {

    @Test
    fun `rounds per day is 4 plus charisma at 1st and 2 more per level after`() {
        assertEquals(7, BardPerformanceEngine.roundsPerDay(1, chaModifier = 3))
        assertEquals(9, BardPerformanceEngine.roundsPerDay(2, chaModifier = 3))
        assertEquals(45, BardPerformanceEngine.roundsPerDay(20, chaModifier = 3))
        assertEquals(0, BardPerformanceEngine.roundsPerDay(0, chaModifier = 3))
        // A negative Cha modifier can't push the pool negative.
        assertEquals(0, BardPerformanceEngine.roundsPerDay(1, chaModifier = -5))
    }

    @Test
    fun `performance start action shortens at 7th and 13th`() {
        assertEquals("standard", BardPerformanceEngine.performanceStartAction(1))
        assertEquals("standard", BardPerformanceEngine.performanceStartAction(6))
        assertEquals("move", BardPerformanceEngine.performanceStartAction(7))
        assertEquals("move", BardPerformanceEngine.performanceStartAction(12))
        assertEquals("swift", BardPerformanceEngine.performanceStartAction(13))
        assertEquals("swift", BardPerformanceEngine.performanceStartAction(20))
    }

    @Test
    fun `bardic knowledge is half level minimum 1`() {
        assertEquals(1, BardPerformanceEngine.bardicKnowledgeBonus(1))
        assertEquals(1, BardPerformanceEngine.bardicKnowledgeBonus(2))
        assertEquals(2, BardPerformanceEngine.bardicKnowledgeBonus(4))
        assertEquals(10, BardPerformanceEngine.bardicKnowledgeBonus(20))

        val mods = BardPerformanceEngine.bardicKnowledgeModifiers(4, listOf("knowledge_arcana", "knowledge_history"))
        assertEquals(2, mods.size)
        assertTrue(mods.all { it.amount == 2 })
        assertEquals(setOf("knowledge_arcana", "knowledge_history"), mods.map { it.skillId }.toSet())
    }

    @Test
    fun `inspire courage matches Table 3-3 exactly at every breakpoint`() {
        val expected = mapOf(1 to 1, 4 to 1, 5 to 2, 10 to 2, 11 to 3, 16 to 3, 17 to 4, 20 to 4)
        expected.forEach { (level, bonus) ->
            assertEquals("level $level", bonus, BardPerformanceEngine.inspireCourageBonus(level))
        }
        assertEquals(0, BardPerformanceEngine.inspireCourageBonus(0))
    }

    @Test
    fun `inspire courage modifiers grant morale saves and competence attack and damage`() {
        val mods = BardPerformanceEngine.inspireCourageModifiers(5)
        assertEquals(4, mods.size)
        val saves = mods.filter { it.target == StatTarget.SAVE_WILL }
        assertEquals(2, saves.size)
        assertTrue(saves.all { it.amount == 2 && it.bonusType == BonusType.MORALE })
        assertEquals(setOf(ModifierCondition.AGAINST_FEAR, ModifierCondition.AGAINST_ENCHANTMENT), saves.map { it.condition }.toSet())

        val attack = mods.first { it.target == StatTarget.ATTACK }
        val damage = mods.first { it.target == StatTarget.DAMAGE }
        assertEquals(2, attack.amount)
        assertEquals(2, damage.amount)
        assertTrue(attack.bonusType == BonusType.COMPETENCE && damage.bonusType == BonusType.COMPETENCE)

        assertEquals(emptyList<Any>(), BardPerformanceEngine.inspireCourageModifiers(0))
    }

    @Test
    fun `active performance modifiers only resolve for inspire courage`() {
        assertEquals(4, BardPerformanceEngine.activePerformanceModifiers(5, "inspire_courage").size)
        assertEquals(emptyList<Any>(), BardPerformanceEngine.activePerformanceModifiers(20, "fascinate"))
        assertEquals(emptyList<Any>(), BardPerformanceEngine.activePerformanceModifiers(20, null))
    }

    @Test
    fun `inspire competence matches the book's own worked breakpoints`() {
        assertEquals(0, BardPerformanceEngine.inspireCompetenceBonus(2))
        assertEquals(2, BardPerformanceEngine.inspireCompetenceBonus(3))
        assertEquals(3, BardPerformanceEngine.inspireCompetenceBonus(7))
        assertEquals(4, BardPerformanceEngine.inspireCompetenceBonus(11))
        assertEquals(5, BardPerformanceEngine.inspireCompetenceBonus(15))
        assertEquals(6, BardPerformanceEngine.inspireCompetenceBonus(19))
    }

    @Test
    fun `fascinate inspire greatness and inspire heroics scale their target counts correctly`() {
        assertEquals(1, BardPerformanceEngine.fascinateMaxTargets(1))
        assertEquals(2, BardPerformanceEngine.fascinateMaxTargets(4))
        assertEquals(7, BardPerformanceEngine.fascinateMaxTargets(19))

        assertEquals(0, BardPerformanceEngine.inspireGreatnessMaxTargets(8))
        assertEquals(1, BardPerformanceEngine.inspireGreatnessMaxTargets(9))
        assertEquals(4, BardPerformanceEngine.inspireGreatnessMaxTargets(18))
        assertEquals(4, BardPerformanceEngine.inspireGreatnessMaxTargets(20)) // capped, not 5

        assertEquals(0, BardPerformanceEngine.inspireHeroicsMaxTargets(14))
        assertEquals(1, BardPerformanceEngine.inspireHeroicsMaxTargets(15))
        assertEquals(2, BardPerformanceEngine.inspireHeroicsMaxTargets(18))
    }

    @Test
    fun `lore master uses per day match the book exactly and cap at 3`() {
        assertEquals(0, BardPerformanceEngine.loreMasterUsesPerDay(4))
        assertEquals(1, BardPerformanceEngine.loreMasterUsesPerDay(5))
        assertEquals(2, BardPerformanceEngine.loreMasterUsesPerDay(11))
        assertEquals(3, BardPerformanceEngine.loreMasterUsesPerDay(17))
        assertEquals(3, BardPerformanceEngine.loreMasterUsesPerDay(20))
    }

    @Test
    fun `jack of all trades flags gate at 10th 16th and 19th`() {
        assertFalse(BardPerformanceEngine.jackOfAllTradesUntrainedSkills(9))
        assertTrue(BardPerformanceEngine.jackOfAllTradesUntrainedSkills(10))
        assertFalse(BardPerformanceEngine.jackOfAllTradesAllSkillsAreClassSkills(15))
        assertTrue(BardPerformanceEngine.jackOfAllTradesAllSkillsAreClassSkills(16))
        assertFalse(BardPerformanceEngine.jackOfAllTradesTakeTenAnywhere(18))
        assertTrue(BardPerformanceEngine.jackOfAllTradesTakeTenAnywhere(19))
    }

    @Test
    fun `bard performance catalog covers all thirteen performance types and nine versatile substitutions`() {
        assertEquals(13, com.grimlore.app.content.BardPerformances.performances.size)
        assertEquals(9, com.grimlore.app.content.BardPerformances.versatilePerformances.size)
    }
}

package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.StatTarget
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies InquisitorEngine's numeric formulas against Advanced Player's Guide (2nd Printing),
 * pp. 38-41, Table 2-3 and each judgment's own "+N every M levels" text - hand-checked values at
 * several levels each, not just the growth formula.
 */
class InquisitorEngineTest {

    @Test
    fun `judgment uses per day matches Table 2-3 exactly`() {
        val expected = mapOf(
            1 to 1, 2 to 1, 3 to 1, 4 to 2, 5 to 2, 6 to 2, 7 to 3, 8 to 3, 9 to 3,
            10 to 4, 11 to 4, 12 to 4, 13 to 5, 14 to 5, 15 to 5, 16 to 6, 17 to 6,
            18 to 6, 19 to 7, 20 to 7,
        )
        expected.forEach { (level, uses) ->
            assertEquals("level $level", uses, InquisitorEngine.judgmentUsesPerDay(level))
        }
        assertEquals(0, InquisitorEngine.judgmentUsesPerDay(0))
    }

    @Test
    fun `judgment slot count reflects second and third judgment`() {
        assertEquals(1, InquisitorEngine.judgmentSlotCount(1))
        assertEquals(1, InquisitorEngine.judgmentSlotCount(7))
        assertEquals(2, InquisitorEngine.judgmentSlotCount(8))
        assertEquals(2, InquisitorEngine.judgmentSlotCount(15))
        assertEquals(3, InquisitorEngine.judgmentSlotCount(16))
        assertEquals(3, InquisitorEngine.judgmentSlotCount(20))
    }

    @Test
    fun `destruction and piercing scale plus one every three levels`() {
        assertEquals(1, InquisitorEngine.destructionBonus(1))
        assertEquals(1, InquisitorEngine.destructionBonus(3))
        assertEquals(2, InquisitorEngine.destructionBonus(4))
        assertEquals(2, InquisitorEngine.destructionBonus(6))
        assertEquals(3, InquisitorEngine.destructionBonus(7))
        assertEquals(7, InquisitorEngine.destructionBonus(20))
        assertEquals(InquisitorEngine.destructionBonus(20), InquisitorEngine.piercingBonus(20))
        assertEquals(InquisitorEngine.destructionBonus(20), InquisitorEngine.healingFastHealing(20))
    }

    @Test
    fun `justice, protection, and purity scale plus one every five levels`() {
        assertEquals(1, InquisitorEngine.justiceAttackBonus(1))
        assertEquals(1, InquisitorEngine.justiceAttackBonus(5))
        assertEquals(2, InquisitorEngine.justiceAttackBonus(6))
        assertEquals(2, InquisitorEngine.justiceAttackBonus(10))
        assertEquals(3, InquisitorEngine.justiceAttackBonus(11))
        assertEquals(4, InquisitorEngine.justiceAttackBonus(20))
        assertEquals(InquisitorEngine.justiceAttackBonus(20), InquisitorEngine.protectionAcBonus(20))
        assertEquals(InquisitorEngine.justiceAttackBonus(20), InquisitorEngine.purityBonus(20))
        assertEquals(InquisitorEngine.justiceAttackBonus(20), InquisitorEngine.resiliencyDr(20))
    }

    @Test
    fun `resistance scales plus two every three levels`() {
        assertEquals(2, InquisitorEngine.resistanceAmount(1))
        assertEquals(2, InquisitorEngine.resistanceAmount(3))
        assertEquals(4, InquisitorEngine.resistanceAmount(4))
        assertEquals(6, InquisitorEngine.resistanceAmount(7))
        assertEquals(14, InquisitorEngine.resistanceAmount(20))
    }

    @Test
    fun `resiliency descriptor stays magic until 10th then flips to the opposite alignment axis`() {
        assertEquals("magic", InquisitorEngine.resiliencyDescriptor(9, Alignment.LAWFUL_GOOD))
        assertEquals("evil", InquisitorEngine.resiliencyDescriptor(10, Alignment.LAWFUL_GOOD))
        assertEquals("good", InquisitorEngine.resiliencyDescriptor(10, Alignment.CHAOTIC_EVIL))
        assertEquals("chaotic", InquisitorEngine.resiliencyDescriptor(10, Alignment.LAWFUL_NEUTRAL))
        assertEquals("lawful", InquisitorEngine.resiliencyDescriptor(10, Alignment.CHAOTIC_NEUTRAL))
        assertEquals("magic", InquisitorEngine.resiliencyDescriptor(10, Alignment.TRUE_NEUTRAL))
    }

    @Test
    fun `judgment modifiers map onto real StatTargets for the types that have one`() {
        val destruction = InquisitorEngine.judgmentModifiers("destruction", 4, Alignment.TRUE_NEUTRAL)
        assertEquals(listOf(StatTarget.DAMAGE to 2), destruction.map { it.target to it.amount })
        assertTrue(destruction.all { it.bonusType == BonusType.SACRED })

        val purity = InquisitorEngine.judgmentModifiers("purity", 6, Alignment.TRUE_NEUTRAL)
        assertEquals(3, purity.size)
        assertEquals(setOf(StatTarget.SAVE_FORTITUDE, StatTarget.SAVE_REFLEX, StatTarget.SAVE_WILL), purity.map { it.target }.toSet())
        assertTrue(purity.all { it.amount == 2 })

        val resistanceNoChoice = InquisitorEngine.judgmentModifiers("resistance", 4, Alignment.TRUE_NEUTRAL)
        assertEquals(emptyList<Any>(), resistanceNoChoice)
        val resistanceFire = InquisitorEngine.judgmentModifiers("resistance", 4, Alignment.TRUE_NEUTRAL, resistanceEnergyType = "fire")
        assertEquals(listOf(StatTarget.RESISTANCE_FIRE to 4), resistanceFire.map { it.target to it.amount })

        // Healing and Piercing have no StatTarget yet - documented gap, not a silent guess.
        assertEquals(emptyList<Any>(), InquisitorEngine.judgmentModifiers("healing", 10, Alignment.TRUE_NEUTRAL))
        assertEquals(emptyList<Any>(), InquisitorEngine.judgmentModifiers("piercing", 10, Alignment.TRUE_NEUTRAL))
        assertEquals(emptyList<Any>(), InquisitorEngine.judgmentModifiers("smiting", 10, Alignment.TRUE_NEUTRAL))
    }

    @Test
    fun `stern gaze grants a morale bonus to intimidate and sense motive from level 1`() {
        val level1 = InquisitorEngine.sternGazeModifiers(1)
        assertEquals(2, level1.size)
        assertTrue(level1.all { it.amount == 1 && it.bonusType == BonusType.MORALE })
        assertEquals(setOf("intimidate", "sense_motive"), level1.map { it.skillId }.toSet())

        assertEquals(1, InquisitorEngine.sternGazeBonus(1))
        assertEquals(1, InquisitorEngine.sternGazeBonus(3))
        assertEquals(2, InquisitorEngine.sternGazeBonus(4))
        assertEquals(10, InquisitorEngine.sternGazeBonus(20))
    }

    @Test
    fun `cunning initiative only applies from 2nd level and only with a nonzero wisdom modifier`() {
        assertEquals(emptyList<Any>(), InquisitorEngine.cunningInitiativeModifier(1, 3))
        assertEquals(emptyList<Any>(), InquisitorEngine.cunningInitiativeModifier(5, 0))
        val mods = InquisitorEngine.cunningInitiativeModifier(2, 3)
        assertEquals(listOf(StatTarget.INITIATIVE to 3), mods.map { it.target to it.amount })
    }

    @Test
    fun `track bonus is half level starting at 2nd`() {
        assertEquals(0, InquisitorEngine.trackBonus(1))
        assertEquals(1, InquisitorEngine.trackBonus(2))
        assertEquals(10, InquisitorEngine.trackBonus(20))
    }

    @Test
    fun `bane and discern lies pools start at 5th level and bane damage die upgrades at 12th`() {
        assertEquals(0, InquisitorEngine.baneRoundsPerDay(4))
        assertEquals(5, InquisitorEngine.baneRoundsPerDay(5))
        assertEquals(20, InquisitorEngine.baneRoundsPerDay(20))
        assertEquals("", InquisitorEngine.baneDamageDie(4))
        assertEquals("2d6", InquisitorEngine.baneDamageDie(5))
        assertEquals("2d6", InquisitorEngine.baneDamageDie(11))
        assertEquals("4d6", InquisitorEngine.baneDamageDie(12))
        assertEquals(0, InquisitorEngine.discernLiesRoundsPerDay(4))
        assertEquals(5, InquisitorEngine.discernLiesRoundsPerDay(5))
    }

    @Test
    fun `monster lore is active from first level`() {
        assertTrue(InquisitorEngine.monsterLoreActive(1))
        assertEquals(false, InquisitorEngine.monsterLoreActive(0))
    }

    @Test
    fun `resolveModifiers applies preferred justice only while judgment toggle is active`() {
        val base = Character(
            id = "inq-resolve",
            name = "Inq",
            alignment = Alignment.LAWFUL_GOOD,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 14 }),
            // Level 2+ so Cunning Initiative applies; preferred judgment stored at 1st.
            levels = listOf(
                CharacterLevel(
                    level = 1,
                    classId = "inquisitor",
                    selections = mapOf(
                        "inquisitor_judgment_choice" to mapOf("inquisitor_judgment_justice" to 1),
                    ),
                ),
                CharacterLevel(level = 2, classId = "inquisitor"),
            ),
        )
        val features = setOf(
            InquisitorEngine.FEATURE_JUDGMENT,
            InquisitorEngine.FEATURE_STERN_GAZE,
            InquisitorEngine.FEATURE_CUNNING_INITIATIVE,
        )
        // Off: Stern Gaze + Cunning Initiative still apply; no judgment attack bonus.
        val off = InquisitorEngine.resolveModifiers(base, features, wisdomModifier = 3)
        assertEquals("justice", InquisitorEngine.selectedJudgmentType(base))
        assertTrue(off.none { it.target == StatTarget.ATTACK && it.bonusType == BonusType.SACRED })
        assertTrue(off.any { it.target == StatTarget.SKILL && it.skillId == "intimidate" && it.amount == 1 })
        assertTrue(off.any { it.target == StatTarget.INITIATIVE && it.amount == 3 })

        // On: preferred justice +1 sacred attack.
        val on = InquisitorEngine.resolveModifiers(
            base.copy(inquisitorJudgmentActive = true),
            features,
            wisdomModifier = 3,
        )
        assertTrue(on.any { it.target == StatTarget.ATTACK && it.amount == 1 && it.bonusType == BonusType.SACRED })
    }

    @Test
    fun `resource pools cover judgment bane and discern lies at 5th`() {
        val character = Character(
            id = "inq-pools",
            name = "Inq",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = (1..5).map { CharacterLevel(level = it, classId = "inquisitor") },
        )
        val features = setOf(
            InquisitorEngine.FEATURE_JUDGMENT,
            InquisitorEngine.FEATURE_BANE,
            InquisitorEngine.FEATURE_DISCERN_LIES,
        )
        val pools = InquisitorEngine.resourcePools(character, features).associateBy { it.id }
        assertEquals(2, pools.getValue(InquisitorEngine.JUDGMENT_POOL_ID).maximum)
        assertEquals(5, pools.getValue(InquisitorEngine.BANE_POOL_ID).maximum)
        assertEquals(5, pools.getValue(InquisitorEngine.DISCERN_LIES_POOL_ID).maximum)
    }
}

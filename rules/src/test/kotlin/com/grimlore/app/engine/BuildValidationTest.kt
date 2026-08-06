package com.grimlore.app.engine

import com.grimlore.app.content.CoreClasses
import com.grimlore.app.content.CoreFeats
import com.grimlore.app.content.CoreItems
import com.grimlore.app.content.CoreRaces
import com.grimlore.app.content.CoreSkills
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.ArchetypeDef
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.FavoredClassBonus
import com.grimlore.app.model.RulesDatabase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BuildValidationTest {

    private val rules = RulesDatabase(
        classes = CoreClasses.all.associateBy { it.id },
        archetypes = emptyMap(),
        classFeatures = emptyMap(),
        feats = CoreFeats.all.associateBy { it.id },
        spells = emptyMap(),
        races = CoreRaces.all.associateBy { it.id },
        skills = CoreSkills.all.associateBy { it.id },
        items = CoreItems.all.associateBy { it.id },
        mythicPaths = emptyMap(),
        mythicPowers = emptyMap(),
    )

    private fun abilityScores(intScore: Int) = AbilityScores(
        mapOf(
            Ability.STR to 10, Ability.DEX to 10, Ability.CON to 10,
            Ability.INT to intScore, Ability.WIS to 10, Ability.CHA to 10,
        ),
    )

    @Test
    fun `skill spending within budget and rank cap produces no violations`() {
        val character = Character(
            id = "budget-valid",
            name = "Budget Valid",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = abilityScores(10),
            levels = listOf(
                CharacterLevel(level = 1, classId = "fighter", skillRanks = mapOf("climb" to 1)),
                CharacterLevel(level = 2, classId = "fighter", skillRanks = mapOf("climb" to 1)),
                CharacterLevel(level = 3, classId = "fighter", skillRanks = mapOf("climb" to 1)),
            ),
        )

        val report = computeSkillBudgetReport(character, rules)

        assertEquals(listOf(3, 3, 3), report.levelBudgets.map { it.pointsAvailable })
        assertEquals(listOf(1, 1, 1), report.levelBudgets.map { it.pointsSpent })
        assertTrue(report.overspentLevels.isEmpty())
        assertTrue(report.rankCapViolations.isEmpty())
    }

    @Test
    fun `overspending points and exceeding rank cap are both flagged`() {
        val character = Character(
            id = "budget-invalid",
            name = "Budget Invalid",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = abilityScores(10),
            levels = listOf(
                CharacterLevel(level = 1, classId = "fighter", skillRanks = mapOf("climb" to 10)),
            ),
        )

        val report = computeSkillBudgetReport(character, rules)

        assertEquals(1, report.overspentLevels.size)
        assertEquals(3, report.overspentLevels.first().pointsAvailable)
        assertEquals(10, report.overspentLevels.first().pointsSpent)

        assertEquals(1, report.rankCapViolations.size)
        val violation = report.rankCapViolations.first()
        assertEquals("climb", violation.skillId)
        assertEquals(10, violation.ranksSoFar)
        assertEquals(1, violation.maxAllowed)
    }

    @Test
    fun `permanent intelligence increases retroactively grant skill points`() {
        val character = Character(
            id = "budget-retroactive",
            name = "Budget Retroactive",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = abilityScores(11),
            levels = listOf(
                CharacterLevel(level = 1, classId = "fighter"),
                CharacterLevel(level = 2, classId = "fighter"),
                CharacterLevel(level = 3, classId = "fighter"),
                CharacterLevel(level = 4, classId = "fighter", abilityIncrease = Ability.INT),
                CharacterLevel(level = 5, classId = "fighter"),
            ),
        )

        val report = computeSkillBudgetReport(character, rules)

        assertEquals(listOf(4, 4, 4, 4, 4), report.levelBudgets.map { it.pointsAvailable })
    }

    @Test
    fun `favored class skill point bonus only applies on a level of the race's actual favored class`() {
        // Dwarf's favored class is Cleric (not Fighter) - the SKILL_POINT bonus on the Fighter
        // level should be ignored, while the same bonus on the Cleric level should count.
        val character = Character(
            id = "favored-skill-wrong-class",
            name = "Favored Skill Wrong Class",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "dwarf",
            baseAbilityScores = abilityScores(10),
            levels = listOf(
                CharacterLevel(level = 1, classId = "fighter", favoredClassBonus = FavoredClassBonus.SKILL_POINT),
                CharacterLevel(level = 2, classId = "cleric", favoredClassBonus = FavoredClassBonus.SKILL_POINT),
            ),
        )

        val report = computeSkillBudgetReport(character, rules)

        assertEquals(listOf(2, 3), report.levelBudgets.map { it.pointsAvailable })
    }

    @Test
    fun `a race with no specific favored class (any) gets the bonus regardless of class`() {
        val character = Character(
            id = "favored-skill-any-class",
            name = "Favored Skill Any Class",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = abilityScores(10),
            levels = listOf(
                CharacterLevel(level = 1, classId = "fighter", favoredClassBonus = FavoredClassBonus.SKILL_POINT),
            ),
        )

        val report = computeSkillBudgetReport(character, rules)

        assertEquals(listOf(4), report.levelBudgets.map { it.pointsAvailable })
    }

    @Test
    fun `archetype skill-point override applies at every level of its class`() {
        val archetype = ArchetypeDef(
            id = "fighter_skilled",
            classId = "fighter",
            name = "Skilled Fighter",
            skillPointsPerLevelOverride = 4,
        )
        val adjustedRules = rules.copy(archetypes = mapOf(archetype.id to archetype))
        val character = Character(
            id = "archetype-skill-budget",
            name = "Archetype Skill Budget",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = abilityScores(10),
            levels = listOf(
                CharacterLevel(level = 1, classId = "fighter", archetypeIds = setOf(archetype.id)),
                CharacterLevel(level = 2, classId = "fighter"),
            ),
        )

        assertEquals(
            listOf(5, 5),
            computeSkillBudgetReport(character, adjustedRules).levelBudgets.map { it.pointsAvailable },
        )
    }
}

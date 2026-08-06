package com.grimlore.app.engine

import com.grimlore.app.content.CoreClasses
import com.grimlore.app.content.CoreFeats
import com.grimlore.app.content.CoreItems
import com.grimlore.app.content.CoreRaces
import com.grimlore.app.content.CoreSkills
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.RulesDatabase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PrerequisiteValidationTest {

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

    private fun fighterWith(str: Int, levels: List<CharacterLevel>) = Character(
        id = "prereq-test",
        name = "Prereq Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            mapOf(
                Ability.STR to str, Ability.DEX to 10, Ability.CON to 10,
                Ability.INT to 10, Ability.WIS to 10, Ability.CHA to 10,
            ),
        ),
        levels = levels,
    )

    @Test
    fun `feat with satisfied prerequisites produces no violation`() {
        val character = fighterWith(
            str = 16,
            levels = listOf(
                CharacterLevel(
                    level = 1,
                    classId = "fighter",
                    featChoices = listOf(FeatChoice(FeatSlotType.BONUS, "power_attack")),
                ),
            ),
        )

        assertTrue(computeFeatPrerequisiteViolations(character, rules).isEmpty())
    }

    @Test
    fun `feat with unmet ability score prerequisite is flagged`() {
        val character = fighterWith(
            str = 10,
            levels = listOf(
                CharacterLevel(
                    level = 1,
                    classId = "fighter",
                    featChoices = listOf(FeatChoice(FeatSlotType.BONUS, "power_attack")),
                ),
            ),
        )

        val violations = computeFeatPrerequisiteViolations(character, rules)

        assertEquals(1, violations.size)
        assertEquals("power_attack", violations.first().featId)
        assertTrue(
            violations.first().unmetPrerequisites.any {
                it is Prerequisite.MinAbilityScore && it.ability == Ability.STR
            },
        )
    }

    @Test
    fun `feat chain resolves once the prerequisite feat was taken at an earlier level`() {
        val character = fighterWith(
            str = 16,
            levels = listOf(
                CharacterLevel(
                    level = 1,
                    classId = "fighter",
                    featChoices = listOf(FeatChoice(FeatSlotType.BONUS, "power_attack")),
                ),
                CharacterLevel(
                    level = 2,
                    classId = "fighter",
                    featChoices = listOf(FeatChoice(FeatSlotType.REGULAR, "cleave")),
                ),
            ),
        )

        assertTrue(computeFeatPrerequisiteViolations(character, rules).isEmpty())
    }

    @Test
    fun `feats chosen at the same level can satisfy each other's prerequisites`() {
        val character = fighterWith(
            str = 16,
            levels = listOf(
                CharacterLevel(
                    level = 1,
                    classId = "fighter",
                    featChoices = listOf(
                        FeatChoice(FeatSlotType.BONUS, "power_attack"),
                        FeatChoice(FeatSlotType.REGULAR, "cleave"),
                    ),
                ),
            ),
        )

        assertTrue(computeFeatPrerequisiteViolations(character, rules).isEmpty())
    }

    @Test
    fun `dodge requires dex 13`() {
        val lowDex = Character(
            id = "dodge-low-dex",
            name = "Dodge Low Dex",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(
                mapOf(
                    Ability.STR to 10, Ability.DEX to 12, Ability.CON to 10,
                    Ability.INT to 10, Ability.WIS to 10, Ability.CHA to 10,
                ),
            ),
            levels = listOf(
                CharacterLevel(
                    level = 1,
                    classId = "fighter",
                    featChoices = listOf(FeatChoice(FeatSlotType.BONUS, "dodge")),
                ),
            ),
        )

        val violations = computeFeatPrerequisiteViolations(lowDex, rules)
        assertEquals(1, violations.size)
        assertEquals("dodge", violations.first().featId)
    }

    @Test
    fun `extra rage requires the barbarian rage class feature`() {
        val nonBarbarian = fighterWith(
            str = 10,
            levels = listOf(
                CharacterLevel(
                    level = 1,
                    classId = "fighter",
                    featChoices = listOf(FeatChoice(FeatSlotType.REGULAR, "extra_rage")),
                ),
            ),
        )
        assertEquals(1, computeFeatPrerequisiteViolations(nonBarbarian, rules).size)

        val barbarian = fighterWith(str = 10, levels = emptyList()).copy(
            levels = listOf(
                CharacterLevel(
                    level = 1,
                    classId = "barbarian",
                    featChoices = listOf(FeatChoice(FeatSlotType.REGULAR, "extra_rage")),
                ),
            ),
        )
        assertTrue(computeFeatPrerequisiteViolations(barbarian, rules).isEmpty())
    }
}

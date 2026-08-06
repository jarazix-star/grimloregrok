package com.grimlore.app.engine

import com.grimlore.app.content.CombatFeats
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.FeatType
import com.grimlore.app.model.FighterFeatExchange
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FighterBonusFeatTest {
    private val rules = defaultRulesDatabase()

    private fun fighterWithBonusFeat(featId: String) = Character(
        id = "fighter-bonus-feat-test-$featId",
        name = "Fighter Bonus Feat Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 14 }),
        levels = listOf(
            CharacterLevel(
                level = 1,
                classId = "fighter",
                featChoices = listOf(FeatChoice(FeatSlotType.BONUS, featId)),
            ),
        ),
    )

    @Test
    fun `fighter bonus feat rejects noncombat feat and accepts combat feat`() {
        val invalid = computeFeatPrerequisiteViolations(fighterWithBonusFeat("toughness"), rules)
        assertTrue(invalid.any { it.detail?.contains("fighter bonus feat must be a combat feat") == true })

        val valid = computeFeatPrerequisiteViolations(fighterWithBonusFeat("power_attack"), rules)
        assertFalse(valid.any { it.detail?.contains("fighter bonus feat must be a combat feat") == true })
    }

    @Test
    fun `every feat in combat catalog is marked combat in final rules database`() {
        val malformedSource = CombatFeats.all
            .filter { FeatType.COMBAT !in it.types }
            .map { it.name }
        val missing = CombatFeats.all.mapNotNull { sourceFeat ->
            rules.feats[sourceFeat.id]
                ?.takeIf { FeatType.COMBAT !in it.types }
                ?.let { sourceFeat.name }
        }

        assertTrue("Combat catalog entries missing their source tag: ${malformedSource.joinToString()}", malformedSource.isEmpty())
        assertTrue("Combat feats missing the Combat tag: ${missing.joinToString()}", missing.isEmpty())
    }

    @Test
    fun `core fighter staples remain classified as combat feats`() {
        val expectedCombatFeatIds = setOf(
            "combat_expertise", "dodge", "improved_initiative", "power_attack",
            "point_blank_shot", "precise_shot", "rapid_shot", "two_weapon_fighting",
            "weapon_finesse", "weapon_focus", "weapon_specialization", "vital_strike",
        )
        val missing = expectedCombatFeatIds.filter { featId ->
            rules.feats[featId]?.types?.contains(FeatType.COMBAT) != true
        }

        assertTrue("Core combat feats missing the Combat tag: ${missing.joinToString()}", missing.isEmpty())
    }

    @Test
    fun `level four exchange removes old fighter bonus feat and applies replacement`() {
        val fighter = fighterWithLevels(
            levels = 4,
            exchanges = mapOf(
                4 to FighterFeatExchange(1, replacementFeatId = "improved_initiative"),
            ),
        )

        val sheet = computeCharacterSheet(fighter, rules)
        assertFalse("dodge" in sheet.feats)
        assertTrue("improved_initiative" in sheet.feats)
        assertEquals(4, sheet.initiative - sheet.abilityScores.modifier(Ability.DEX))
        assertTrue(computeFeatPrerequisiteViolations(fighter, rules).none { it.level == 4 })
    }

    @Test
    fun `exchange rejects wrong level noncombat replacement and removal of prerequisite`() {
        val wrongLevel = fighterWithLevels(
            levels = 3,
            exchanges = mapOf(3 to FighterFeatExchange(1, "improved_initiative")),
        )
        assertTrue(computeFeatPrerequisiteViolations(wrongLevel, rules).any {
            it.detail?.contains("only available at fighter levels") == true
        })

        val noncombat = fighterWithLevels(
            levels = 4,
            exchanges = mapOf(4 to FighterFeatExchange(1, "toughness")),
        )
        assertTrue(computeFeatPrerequisiteViolations(noncombat, rules).any {
            it.detail?.contains("replacement must be a combat feat") == true
        })

        val dependency = fighterWithLevels(
            levels = 4,
            regularFeats = mapOf(3 to "mobility"),
            exchanges = mapOf(4 to FighterFeatExchange(1, "improved_initiative")),
        )
        assertTrue(computeFeatPrerequisiteViolations(dependency, rules).any {
            it.detail?.contains("Mobility requires it") == true
        })
    }

    @Test
    fun `later exchange may replace an earlier replacement using the original slot`() {
        val fighter = fighterWithLevels(
            levels = 8,
            exchanges = mapOf(
                4 to FighterFeatExchange(1, "improved_initiative"),
                8 to FighterFeatExchange(1, "combat_expertise"),
            ),
        )
        val effective = effectiveFeatPicks(fighter).single { it.originCharacterLevel == 1 }

        assertEquals("combat_expertise", effective.choice.featId)
        assertEquals(8, effective.acquisitionCharacterLevel)
        assertFalse("dodge" in computeCharacterSheet(fighter, rules).feats)
        assertFalse("improved_initiative" in computeCharacterSheet(fighter, rules).feats)
    }

    private fun fighterWithLevels(
        levels: Int,
        regularFeats: Map<Int, String> = emptyMap(),
        exchanges: Map<Int, FighterFeatExchange> = emptyMap(),
    ) = Character(
        id = "fighter-exchange-$levels",
        name = "Fighter Exchange Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 16 }),
        levels = (1..levels).map { level ->
            val choices = buildList {
                when (level) {
                    1 -> add(FeatChoice(FeatSlotType.BONUS, "dodge"))
                    2 -> add(FeatChoice(FeatSlotType.BONUS, "power_attack"))
                    4 -> add(FeatChoice(FeatSlotType.BONUS, "weapon_finesse"))
                    6 -> add(FeatChoice(FeatSlotType.BONUS, "improved_unarmed_strike"))
                    8 -> add(FeatChoice(FeatSlotType.BONUS, "combat_reflexes"))
                }
                regularFeats[level]?.let { add(FeatChoice(FeatSlotType.REGULAR, it)) }
            }
            CharacterLevel(
                level = level,
                classId = "fighter",
                featChoices = choices,
                fighterFeatExchange = exchanges[level],
            )
        },
    )
}

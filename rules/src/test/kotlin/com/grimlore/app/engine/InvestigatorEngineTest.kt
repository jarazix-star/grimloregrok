package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.ModifierCondition
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Mechanical coverage for investigator inspiration, studied combat/strike, trapfinding,
 * and poison resistance pools/modifiers.
 */
class InvestigatorEngineTest {
    private val rules by lazy { defaultRulesDatabase() }

    private fun investigator(
        levels: Int,
        intScore: Int = 16,
        studiedCombatActive: Boolean = false,
    ): Character = Character(
        id = "investigator-test",
        name = "Investigator Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            Ability.entries.associateWith { ability ->
                if (ability == Ability.INT) intScore else 10
            },
        ),
        levels = (1..levels).map { lv ->
            CharacterLevel(level = lv, classId = "investigator")
        },
        investigatorStudiedCombatActive = studiedCombatActive,
    )

    @Test
    fun inspirationPoolIsHalfLevelPlusIntMinOne() {
        // L1 Int 16 (+3): max(1, 0+3) = 3
        assertEquals(3, InvestigatorEngine.inspirationPoolMaximum(1, 3))
        // L1 Int 10 (+0): min 1
        assertEquals(1, InvestigatorEngine.inspirationPoolMaximum(1, 0))
        // L10 Int 16: 5+3 = 8
        assertEquals(8, InvestigatorEngine.inspirationPoolMaximum(10, 3))
        // L20 Int 20 (+5): 10+5 = 15
        assertEquals(15, InvestigatorEngine.inspirationPoolMaximum(20, 5))
    }

    @Test
    fun inspirationCostsMatchRules() {
        val base = setOf(InvestigatorEngine.FEATURE_INSPIRATION)
        assertEquals(
            0,
            InvestigatorEngine.inspirationCost(
                base, InvestigatorEngine.InspirationUse.SKILL,
                skillId = "knowledge_local", trainedInSkill = true,
            ),
        )
        assertEquals(
            1,
            InvestigatorEngine.inspirationCost(
                base, InvestigatorEngine.InspirationUse.SKILL,
                skillId = "stealth", trainedInSkill = true,
            ),
        )
        assertEquals(
            1,
            InvestigatorEngine.inspirationCost(
                base, InvestigatorEngine.InspirationUse.SKILL,
                skillId = "knowledge_local", trainedInSkill = false,
            ),
        )
        assertEquals(2, InvestigatorEngine.inspirationCost(base, InvestigatorEngine.InspirationUse.ATTACK))
        assertEquals(2, InvestigatorEngine.inspirationCost(base, InvestigatorEngine.InspirationUse.SAVE))

        val trueInsp = base + InvestigatorEngine.FEATURE_TRUE_INSPIRATION
        assertEquals("2d6", InvestigatorEngine.inspirationDie(trueInsp))
        assertEquals(
            0,
            InvestigatorEngine.inspirationCost(trueInsp, InvestigatorEngine.InspirationUse.SKILL, "stealth", true),
        )
        assertEquals(0, InvestigatorEngine.inspirationCost(trueInsp, InvestigatorEngine.InspirationUse.ABILITY))
        assertEquals(2, InvestigatorEngine.inspirationCost(trueInsp, InvestigatorEngine.InspirationUse.ATTACK))
    }

    @Test
    fun studiedStrikeDiceProgression() {
        assertEquals(0, InvestigatorEngine.studiedStrikeDice(3))
        assertEquals(1, InvestigatorEngine.studiedStrikeDice(4))
        assertEquals(1, InvestigatorEngine.studiedStrikeDice(5))
        assertEquals(2, InvestigatorEngine.studiedStrikeDice(6))
        assertEquals(4, InvestigatorEngine.studiedStrikeDice(10))
        assertEquals(9, InvestigatorEngine.studiedStrikeDice(20))
        assertEquals(2, InvestigatorEngine.studiedCombatBonus(4))
        assertEquals(5, InvestigatorEngine.studiedCombatBonus(10))
        assertEquals(10, InvestigatorEngine.studiedCombatBonus(20))
    }

    @Test
    fun sheetAndResourcePoolAtLevelOne() {
        val character = investigator(1, intScore = 16)
        val sheet = computeCharacterSheet(character, rules)
        assertEquals(3, sheet.investigatorInspirationPool)
        assertEquals(0, sheet.investigatorStudiedStrikeDice)
        assertEquals(0, sheet.investigatorStudiedCombatBonus)

        val resources = resolveTrackedResources(character, sheet, rules)
            .associateBy { it.definition.id }
        assertTrue(resources.containsKey(InvestigatorEngine.INSPIRATION_POOL))
        assertEquals(3, resources.getValue(InvestigatorEngine.INSPIRATION_POOL).definition.maximum)

        val actions = sheet.classOptionActions.filter { it.category == "Investigator" }
        assertTrue(actions.any { it.id == "investigator_inspiration_skill" })
        assertTrue(actions.any { it.id == "investigator_inspiration_attack" })
        assertTrue(actions.any { it.id == "investigator_inspiration_save" })
        assertTrue(actions.any { it.id == "investigator_trapfinding" })
        assertFalse(actions.any { it.id == "investigator_studied_strike" })
    }

    @Test
    fun studiedCombatAndStrikeAtLevelTen() {
        val inactive = investigator(10, intScore = 16, studiedCombatActive = false)
        val active = inactive.copy(investigatorStudiedCombatActive = true)

        val sheetOff = computeCharacterSheet(inactive, rules)
        val sheetOn = computeCharacterSheet(active, rules)

        assertEquals(8, sheetOn.investigatorInspirationPool) // 5 + 3
        assertEquals(4, sheetOn.investigatorStudiedStrikeDice)
        assertEquals(0, sheetOff.investigatorStudiedCombatBonus)
        assertEquals(5, sheetOn.investigatorStudiedCombatBonus)

        val strike = sheetOn.classOptionActions.single { it.id == "investigator_studied_strike" }
        assertEquals("4d6 precision", strike.damage)
        assertTrue(strike.effect.contains("precision"))

        val combat = sheetOn.classOptionActions.single { it.id == "investigator_studied_combat" }
        assertTrue(combat.effect.startsWith("ACTIVE"))
        assertEquals(5, combat.effect.let { Regex("\\+(\\d+) insight").find(it)!!.groupValues[1].toInt() })
    }

    @Test
    fun trueInspirationAndPoisonAtHighLevel() {
        val character = investigator(20, intScore = 18)
        val sheet = computeCharacterSheet(character, rules)
        assertEquals(14, sheet.investigatorInspirationPool) // 10 + 4
        assertEquals(9, sheet.investigatorStudiedStrikeDice)

        val features = sheet.classFeatures.toSet()
        assertTrue(InvestigatorEngine.FEATURE_TRUE_INSPIRATION in features || features.any { "true_inspiration" in it })
        assertTrue(InvestigatorEngine.isPoisonImmune(features))

        val skillAction = sheet.classOptionActions.single { it.id == "investigator_inspiration_skill" }
        assertEquals(0, skillAction.resourceCost)
        assertTrue(skillAction.effect.contains("2d6"))
    }

    @Test
    fun trapfindingAndPoisonResistanceModifiers() {
        val character = investigator(8, intScore = 14)
        val sheet = computeCharacterSheet(character, rules)
        val features = sheet.classFeatures.toSet()
        val mods = InvestigatorEngine.resolveModifiers(character, features)

        val dd = mods.filter { it.skillId == "disable_device" }
        assertEquals(1, dd.size)
        assertEquals(4, dd.single().amount) // 8/2

        val poison = mods.filter { it.condition == ModifierCondition.AGAINST_POISON }
        assertEquals(3, poison.size) // Fort/Ref/Will
        assertTrue(poison.all { it.amount == 6 })
    }

    @Test
    fun pureFormulasUnit() {
        assertEquals(1, InvestigatorEngine.trapfindingBonus(1))
        assertEquals(5, InvestigatorEngine.trapfindingBonus(10))
        assertEquals(2, InvestigatorEngine.poisonResistanceBonus(2, setOf(InvestigatorEngine.FEATURE_POISON_RESISTANCE)))
        assertEquals(4, InvestigatorEngine.poisonResistanceBonus(5, setOf(InvestigatorEngine.FEATURE_POISON_RESISTANCE)))
        assertEquals(null, InvestigatorEngine.poisonResistanceBonus(11, setOf(InvestigatorEngine.FEATURE_POISON_IMMUNITY)))
        assertEquals(null, InvestigatorEngine.poisonResistanceBonus(20, emptySet()))
        assertFalse(InvestigatorEngine.isPoisonImmune(emptySet()))
        assertEquals(1, InvestigatorEngine.studiedCombatDurationRounds(0))
        assertEquals(4, InvestigatorEngine.studiedCombatDurationRounds(4))
    }
}

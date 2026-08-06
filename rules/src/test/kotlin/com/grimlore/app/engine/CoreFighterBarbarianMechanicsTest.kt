package com.grimlore.app.engine

import com.grimlore.app.content.CORE_RAGE_POWER_SELECTION_KEY
import com.grimlore.app.content.CoreRagePowers
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ActiveEffectEntry
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.EquipmentEntry
import com.grimlore.app.model.ModifierCondition
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CoreFighterBarbarianMechanicsTest {
    private val rules = defaultRulesDatabase()
    private val scores = AbilityScores(Ability.entries.associateWith { 14 })

    private fun character(classId: String, count: Int, selections: Map<Int, Map<String, Map<String, Int>>> = emptyMap()) =
        Character(
            id = "$classId-$count",
            name = "Rules Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = scores,
            levels = (1..count).map { CharacterLevel(it, classId, selections = selections[it].orEmpty()) },
        )

    @Test
    fun `fighter armor mastery grants DR only while armor or shield is equipped`() {
        val fighter = character("fighter", 19)
        assertFalse(computeCharacterSheet(fighter, rules).damageReductions.any { it.amount == 5 && it.bypass == "-" })

        val armored = fighter.copy(equipment = listOf(EquipmentEntry(itemId = "chain_shirt", equipped = true)))
        val sheet = computeCharacterSheet(armored, rules)
        assertTrue(sheet.fighterArmorMasteryActive)
        assertTrue(sheet.damageReductions.any { it.amount == 5 && it.bypass == "-" })
    }

    @Test
    fun `fighter weapon mastery requires and resolves one weapon`() {
        val selections = mapOf(20 to mapOf("fighter_weapon_mastery_weapon" to mapOf("feat_weapon_longsword" to 1)))
        val fighter = character("fighter", 20, selections)
        assertEquals("longsword", computeCharacterSheet(fighter, rules).fighterWeaponMasteryWeaponId)
        assertEquals("19-20/x3 (auto-confirm)", fighterWeaponMasteryCritical("19-20/x2", true))

        val missing = computeSelectionViolations(character("fighter", 20), rules)
        assertTrue(missing.any { it.selectionKey == "fighter_weapon_mastery_weapon" })
    }

    @Test
    fun `fighter bravery reaches plus five and remains fear scoped`() {
        val fighter = character("fighter", 18)
        val inactive = computeCharacterSheet(fighter, rules)
        val active = computeCharacterSheet(
            fighter.copy(enabledModifierContexts = setOf(ModifierCondition.AGAINST_FEAR)),
            rules,
        )

        assertEquals(5, inactive.fighterBraveryBonus)
        assertEquals(5, active.savingThrows.getValue(com.grimlore.app.model.SavingThrow.WILL) -
            inactive.savingThrows.getValue(com.grimlore.app.model.SavingThrow.WILL))
        assertTrue(ModifierCondition.AGAINST_FEAR in inactive.availableModifierContexts)
    }

    @Test
    fun `armor training improves armor max dex and check penalty at each retained milestone`() {
        val highDex = AbilityScores(Ability.entries.associateWith { if (it == Ability.DEX) 26 else 14 })
        fun armored(level: Int) = character("fighter", level).copy(
            baseAbilityScores = highDex,
            equipment = listOf(EquipmentEntry(itemId = "chain_shirt", equipped = true)),
        )

        val before = computeCharacterSheet(armored(2), rules)
        val first = computeCharacterSheet(armored(3), rules)
        val fourth = computeCharacterSheet(armored(15), rules)

        assertEquals(0, before.fighterArmorTrainingBonus)
        assertEquals(1, first.fighterArmorTrainingBonus)
        assertEquals(4, fourth.fighterArmorTrainingBonus)
        assertEquals(1, first.armorClass.normal - before.armorClass.normal)
        assertEquals(4, fourth.armorClass.normal - before.armorClass.normal)
        assertEquals(1, first.skills.getValue("acrobatics").total - before.skills.getValue("acrobatics").total)
        assertEquals(2, fourth.skills.getValue("acrobatics").total - before.skills.getValue("acrobatics").total)
    }

    @Test
    fun `fighter archetype replacements suppress only the replaced core milestones`() {
        val archer = character("fighter", 18).copy(
            levels = (1..18).map { classLevel ->
                CharacterLevel(
                    classLevel,
                    "fighter",
                    archetypeIds = if (classLevel == 1) setOf("fighter_archer") else emptySet(),
                )
            },
            equipment = listOf(EquipmentEntry(itemId = "chain_shirt", equipped = true)),
            enabledModifierContexts = setOf(ModifierCondition.AGAINST_FEAR),
        )
        val sheet = computeCharacterSheet(archer, rules)

        assertEquals(0, sheet.fighterBraveryBonus)
        assertEquals(3, sheet.fighterArmorTrainingBonus)
        assertTrue(ModifierCondition.AGAINST_FEAR !in sheet.availableModifierContexts)
    }

    @Test
    fun `database exposes every Core rage power and ten barbarian picks`() {
        assertEquals(28, CoreRagePowers.all.size)
        assertTrue(CoreRagePowers.all.all { it.id in rules.selectableOptions })
        assertEquals(10, rules.classes.getValue("barbarian").selectionGrantsByLevel.size)
    }

    @Test
    fun `rage power level chains and repeat limits validate`() {
        val earlyClearMind = character(
            "barbarian", 2,
            mapOf(2 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.CLEAR_MIND to 1))),
        )
        assertTrue(computeSelectionViolations(earlyClearMind, rules).any { it.optionId == CoreRagePowers.CLEAR_MIND })

        val howlWithoutGlare = character(
            "barbarian", 8,
            mapOf(8 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.TERRIFYING_HOWL to 1))),
        )
        assertTrue(computeSelectionViolations(howlWithoutGlare, rules).any { it.optionId == CoreRagePowers.TERRIFYING_HOWL })

        val tooMuchSwiftFoot = character(
            "barbarian", 8,
            mapOf(
                2 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.SWIFT_FOOT to 1)),
                4 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.SWIFT_FOOT to 1)),
                6 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.SWIFT_FOOT to 1)),
                8 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.SWIFT_FOOT to 1)),
            ),
        )
        assertTrue(computeSelectionViolations(tooMuchSwiftFoot, rules).any { "selection limit" in it.message })
    }

    @Test
    fun `mighty rage and selected powers alter the live sheet`() {
        val powers = mapOf(
            2 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.ANIMAL_FURY to 1)),
            4 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.RAGING_CLIMBER to 1)),
            8 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.INCREASED_DR to 1)),
            10 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.SWIFT_FOOT to 1)),
            12 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.FEARLESS_RAGE to 1)),
            14 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.SUPERSTITION to 1)),
            16 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.INTERNAL_FORTITUDE to 1)),
            18 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.RENEWED_VIGOR to 1)),
            20 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.STRENGTH_SURGE to 1)),
        )
        val raging = character("barbarian", 20, powers).copy(
            activeEffects = listOf(ActiveEffectEntry("rage", effectId = "rage", active = true)),
            activeConditions = setOf("shaken", "nauseated"),
            activeRagePowerIds = setOf(CoreRagePowers.STRENGTH_SURGE),
            enabledModifierContexts = setOf(ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL),
        )
        val sheet = computeCharacterSheet(raging, rules)
        assertEquals(22, sheet.abilityScores[Ability.STR])
        assertEquals(35, sheet.speed)
        assertTrue(sheet.damageReductions.any { it.amount >= 1 && it.bypass == "-" })
        assertTrue(sheet.naturalAttacks.any { it.id == "rage_power_animal_fury_bite" })
        assertTrue(sheet.combatManeuverBonus >= 40)
        assertTrue("shaken" !in raging.activeConditions || com.grimlore.app.model.ConditionFlag.entries.none { it in sheet.activeConditionFlags })
        assertNotNull(sheet.renewedVigorDice)
    }

    @Test
    fun `once per rage and renewed vigor powers receive trackers`() {
        val barbarian = character(
            "barbarian", 12,
            mapOf(
                8 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.CLEAR_MIND to 1)),
                12 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.MIGHTY_SWING to 1)),
                4 to mapOf(CORE_RAGE_POWER_SELECTION_KEY to mapOf(CoreRagePowers.RENEWED_VIGOR to 1)),
            ),
        )
        val sheet = computeCharacterSheet(barbarian, rules)
        val ids = computeTrackedResourceDefinitions(barbarian, sheet, rules).map { it.id }.toSet()
        assertTrue("rage_power:${CoreRagePowers.CLEAR_MIND}" in ids)
        assertTrue("rage_power:${CoreRagePowers.MIGHTY_SWING}" in ids)
        assertTrue("rage_power:${CoreRagePowers.RENEWED_VIGOR}" in ids)
    }
}

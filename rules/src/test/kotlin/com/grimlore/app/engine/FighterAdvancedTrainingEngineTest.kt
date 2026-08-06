package com.grimlore.app.engine

import com.grimlore.app.content.FighterAdvancedTraining
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.DamageReduction
import com.grimlore.app.model.EquipmentEntry
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.SavingThrow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FighterAdvancedTrainingEngineTest {
    private val rules = defaultRulesDatabase()

    private fun fighter(
        level: Int,
        featId: String,
        optionId: String,
        equipment: List<EquipmentEntry> = emptyList(),
        contexts: Set<ModifierCondition> = emptySet(),
    ) = Character(
        id = "fighter-$optionId",
        name = "Advanced Fighter",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 12 }),
        levels = (1..level).map { classLevel ->
            CharacterLevel(
                level = classLevel,
                classId = "fighter",
                featChoices = if (classLevel == level) listOf(
                    FeatChoice(FeatSlotType.REGULAR, featId, optionId),
                ) else emptyList(),
                selections = when (classLevel) {
                    5 -> mapOf("fighter_weapon_training_group" to mapOf("axes" to 1))
                    9 -> mapOf("fighter_weapon_training_group" to mapOf("bows" to 1))
                    13 -> mapOf("fighter_weapon_training_group" to mapOf("hammers" to 1))
                    17 -> mapOf("fighter_weapon_training_group" to mapOf("spears" to 1))
                    else -> emptyMap()
                },
            )
        },
        equipment = equipment,
        enabledModifierContexts = contexts,
    )

    @Test
    fun `reviewed option catalogs are registered on their repeatable feats`() {
        assertEquals(12, FighterAdvancedTraining.armorOptions.size)
        assertEquals(18, FighterAdvancedTraining.weaponOptions.size)
        assertTrue(FighterAdvancedTraining.all.all { it.id in rules.selectableOptions })
        assertEquals(
            FighterAdvancedTraining.ARMOR_POOL,
            rules.feats.getValue("combat_advanced_armor_training_combat").selectionPoolId,
        )
        assertEquals(
            FighterAdvancedTraining.WEAPON_POOL,
            rules.feats.getValue("combat_advanced_weapon_training_combat").selectionPoolId,
        )
    }

    @Test
    fun `armed bravery extends retained bravery to all will saves`() {
        val selected = fighter(
            20,
            "combat_advanced_weapon_training_combat",
            "fighter_awt_armed_bravery",
        )
        val baseline = selected.copy(
            levels = selected.levels.map { it.copy(featChoices = emptyList()) },
        )
        assertEquals(
            5,
            computeCharacterSheet(selected, rules).savingThrows.getValue(SavingThrow.WILL) -
                computeCharacterSheet(baseline, rules).savingThrows.getValue(SavingThrow.WILL),
        )
    }

    @Test
    fun `trained weapon context applies reviewed reflex and live action mechanics`() {
        val selected = fighter(
            17,
            "combat_advanced_weapon_training_combat",
            "fighter_awt_fighters_reflexes",
        )
        val inactive = computeCharacterSheet(selected, rules)
        val active = computeCharacterSheet(
            selected.copy(enabledModifierContexts = setOf(ModifierCondition.WIELDING_TRAINED_WEAPON)),
            rules,
        )
        assertTrue(ModifierCondition.WIELDING_TRAINED_WEAPON in inactive.availableModifierContexts)
        assertEquals(
            4,
            active.savingThrows.getValue(SavingThrow.REFLEX) - inactive.savingThrows.getValue(SavingThrow.REFLEX),
        )
        assertTrue(inactive.classOptionActions.any {
            it.id == "fighter_awt_fighters_reflexes" && it.category == "Advanced Weapon Training"
        })
    }

    @Test
    fun `armored juggernaut consumes equipped armor and armor mastery`() {
        val atEleven = fighter(
            11,
            "combat_advanced_armor_training_combat",
            "fighter_aat_armored_juggernaut",
            equipment = listOf(EquipmentEntry("full_plate", equipped = true)),
        )
        assertTrue(DamageReduction(1, "-") in computeCharacterSheet(atEleven, rules).damageReductions)

        val atTwenty = fighter(
            20,
            "combat_advanced_armor_training_combat",
            "fighter_aat_armored_juggernaut",
            equipment = listOf(EquipmentEntry("full_plate", equipped = true)),
        )
        assertTrue(DamageReduction(5, "-") in computeCharacterSheet(atTwenty, rules).damageReductions)
    }

    @Test
    fun `limited training actions expose exact daily scaling`() {
        val armorAction = FighterAdvancedTrainingEngine.actions(
            19,
            setOf("fighter_aat_armored_sacrifice"),
            4,
        ).single()
        assertTrue("3/day" in armorAction.effect)
        assertEquals("fighter_armored_sacrifice", armorAction.resourceId)

        val weaponAction = FighterAdvancedTrainingEngine.actions(
            17,
            setOf("fighter_awt_weapon_sacrifice"),
            4,
        ).single()
        assertTrue("4/day" in weaponAction.effect)
        assertEquals("fighter_weapon_sacrifice", weaponAction.resourceId)

        val tracked = fighter(
            19,
            "combat_advanced_armor_training_combat",
            "fighter_aat_armored_sacrifice",
        )
        val sheet = computeCharacterSheet(tracked, rules)
        assertEquals(
            3,
            computeTrackedResourceDefinitions(tracked, sheet, rules)
                .single { it.id == "fighter_armored_sacrifice" }.maximum,
        )
    }

    @Test
    fun `feat validation enforces training cadence and weapon master exceptions`() {
        val tooManyArmorPicks = fighter(
            5,
            "combat_advanced_armor_training_combat",
            "fighter_aat_armored_sprint",
        ).let { base ->
            base.copy(
                levels = base.levels.map { level ->
                    if (level.level != 5) level else level.copy(
                        featChoices = listOf(
                            FeatChoice(FeatSlotType.REGULAR, "combat_advanced_armor_training_combat", "fighter_aat_armored_sprint"),
                            FeatChoice(FeatSlotType.BONUS, "combat_advanced_armor_training_combat", "fighter_aat_quick_donning"),
                        ),
                    )
                },
            )
        }
        assertTrue(computeFeatPrerequisiteViolations(tooManyArmorPicks, rules).any {
            it.detail?.contains("once-per-3-fighter-level") == true
        })

        fun weaponMaster(optionId: String) = fighter(
            4,
            "combat_advanced_weapon_training_combat",
            optionId,
        ).let { base ->
            base.copy(
                levels = base.levels.map { level ->
                    level.copy(
                        archetypeIds = if (level.level == 1) setOf("fighter_weapon_master") else emptySet(),
                        featChoices = if (level.level == 4) listOf(
                            FeatChoice(FeatSlotType.BONUS, "combat_advanced_weapon_training_combat", optionId),
                        ) else emptyList(),
                    )
                },
            )
        }
        assertTrue(computeFeatPrerequisiteViolations(weaponMaster("fighter_awt_fighters_reflexes"), rules).isEmpty())
        assertTrue(computeFeatPrerequisiteViolations(weaponMaster("fighter_awt_weapon_specialist"), rules).any {
            it.detail?.contains("cannot select Weapon Specialist") == true
        })
    }
}

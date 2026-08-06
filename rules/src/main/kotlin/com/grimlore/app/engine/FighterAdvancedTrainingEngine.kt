package com.grimlore.app.engine

import com.grimlore.app.content.FighterAdvancedTraining
import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/** Numeric and live-action consumers for reviewed advanced Fighter training options. */
object FighterAdvancedTrainingEngine {
    fun modifiers(
        character: Character,
        rules: RulesDatabase,
        selectedOptionIds: Set<String>,
        featureIds: Collection<String>,
        highestWeaponTrainingBonus: Int,
    ): List<StatModifier> {
        val fighterLevel = character.levels.count { it.classId == "fighter" }
        if (fighterLevel <= 0) return emptyList()
        val armorCategory = character.equipment.asSequence()
            .filter { it.equipped }
            .mapNotNull { it.itemId?.let(rules.items::get) as? ItemDef.Armor }
            .map { it.proficiency }
            .filter { it != ArmorProficiency.SHIELD && it != ArmorProficiency.NONE }
            .maxByOrNull {
                when (it) {
                    ArmorProficiency.HEAVY -> 3
                    ArmorProficiency.MEDIUM -> 2
                    ArmorProficiency.LIGHT -> 1
                    else -> 0
                }
            }
        val trainingContext = ModifierCondition.WIELDING_TRAINED_WEAPON
        return buildList {
            if ("fighter_awt_armed_bravery" in selectedOptionIds) {
                val bravery = FighterEngine.braveryBonus(featureIds)
                if (bravery > 0) add(StatModifier(StatTarget.SAVE_WILL, bravery))
            }
            if ("fighter_awt_combat_maneuver_defense" in selectedOptionIds && highestWeaponTrainingBonus > 0) {
                add(StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, highestWeaponTrainingBonus, condition = trainingContext))
            }
            if ("fighter_awt_dazzling_intimidation" in selectedOptionIds && highestWeaponTrainingBonus > 0) {
                add(StatModifier(StatTarget.SKILL, highestWeaponTrainingBonus, skillId = "intimidate", condition = trainingContext))
            }
            if ("fighter_awt_defensive_weapon_training" in selectedOptionIds && highestWeaponTrainingBonus > 0) {
                val shield = if (highestWeaponTrainingBonus >= 4) 2 else 1
                add(StatModifier(StatTarget.ARMOR_CLASS, shield, bonusType = BonusType.SHIELD, condition = trainingContext))
            }
            if ("fighter_awt_fighters_reflexes" in selectedOptionIds && highestWeaponTrainingBonus > 0) {
                add(StatModifier(StatTarget.SAVE_REFLEX, highestWeaponTrainingBonus, condition = trainingContext))
            }
            if ("fighter_awt_trained_initiative" in selectedOptionIds && highestWeaponTrainingBonus > 0) {
                add(StatModifier(StatTarget.INITIATIVE, highestWeaponTrainingBonus, condition = trainingContext))
            }
            if ("fighter_aat_armored_confidence" in selectedOptionIds && armorCategory != null) {
                val armorBase = when (armorCategory) {
                    ArmorProficiency.LIGHT -> 1
                    ArmorProficiency.MEDIUM -> 2
                    ArmorProficiency.HEAVY -> 3
                    else -> 0
                }
                val amount = armorBase + ((fighterLevel - 3).coerceAtLeast(0) / 4).coerceAtMost(4)
                add(StatModifier(StatTarget.SKILL, amount, skillId = "intimidate"))
            }
            if ("fighter_aat_armored_juggernaut" in selectedOptionIds && armorCategory != null) {
                val qualifies = when (armorCategory) {
                    ArmorProficiency.HEAVY -> true
                    ArmorProficiency.MEDIUM -> fighterLevel >= 7
                    ArmorProficiency.LIGHT -> fighterLevel >= 11
                    else -> false
                }
                if (qualifies) {
                    val amount = if ("fighter_armor_mastery" in featureIds) 5 else 1
                    add(StatModifier(StatTarget.DAMAGE_REDUCTION, amount, descriptor = "-"))
                }
            }
        }
    }

    fun actions(
        fighterLevel: Int,
        selectedOptionIds: Set<String>,
        highestWeaponTrainingBonus: Int,
        baseAttackBonus: Int = fighterLevel,
    ): List<ClassOptionActionSummary> = FighterAdvancedTraining.all
        .filter { it.id in selectedOptionIds }
        .map { option ->
            when (option.id) {
                "fighter_aat_armored_sacrifice" -> ClassOptionActionSummary(
                    option.id, "Advanced Armor Training", option.name, "Immediate",
                    resourceId = "fighter_armored_sacrifice",
                    effect = "Redirect otherwise incapacitating damage to worn armor or a shield at half hardness; ${1 + (if (fighterLevel >= 11) 1 else 0) + (if (fighterLevel >= 19) 1 else 0)}/day.",
                )
                "fighter_aat_steel_headbutt" -> ClassOptionActionSummary(
                    option.id, "Advanced Armor Training", option.name, "As part of full attack",
                    attackBonus = baseAttackBonus - 5,
                    effect = "Make one additional helmet headbutt at BAB -5 while wearing medium or heavy armor; armor material applies but armor enhancement does not.",
                )
                "fighter_awt_inspiring_confidence" -> ClassOptionActionSummary(
                    option.id, "Advanced Weapon Training", option.name, "Swift",
                    resourceId = "fighter_inspiring_confidence",
                    effect = "One ally within 30 feet retries a save against an ongoing fear effect; $highestWeaponTrainingBonus/day.",
                )
                "fighter_awt_weapon_sacrifice" -> ClassOptionActionSummary(
                    option.id, "Advanced Weapon Training", option.name, "Swift or immediate",
                    resourceId = "fighter_weapon_sacrifice",
                    effect = "Redirect otherwise incapacitating damage to a wielded trained-group weapon at half hardness; $highestWeaponTrainingBonus/day.",
                )
                else -> ClassOptionActionSummary(
                    option.id,
                    if (option.poolId == FighterAdvancedTraining.ARMOR_POOL) "Advanced Armor Training" else "Advanced Weapon Training",
                    option.name,
                    "Passive",
                    effect = option.description,
                )
            }
        }
}

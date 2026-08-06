package com.grimlore.app.engine

import com.grimlore.app.model.BonusType
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/** Core Fighter progressions whose repeated source text cannot be compiled as independent bonuses. */
object FighterEngine {
    private val braveryFeature = Regex("fighter_bravery_[1-5]")
    private val armorTrainingFeature = Regex("fighter_armor_training_[1-4]")

    fun isBraveryFeature(featureId: String): Boolean = braveryFeature.matches(featureId)

    /** Each retained Bravery milestone contributes +1; archetype-replaced milestones contribute 0. */
    fun braveryBonus(featureIds: Collection<String>): Int =
        featureIds.count(::isBraveryFeature)

    fun braveryModifiers(featureIds: Collection<String>): List<StatModifier> =
        braveryBonus(featureIds).takeIf { it > 0 }?.let { bonus ->
            listOf(
                StatModifier(
                    target = StatTarget.SAVE_WILL,
                    amount = bonus,
                    bonusType = BonusType.UNTYPED,
                    condition = ModifierCondition.AGAINST_FEAR,
                ),
            )
        }.orEmpty()

    /** Each retained Armor Training milestone improves max Dex and armor ACP by one. */
    fun armorTrainingBonus(featureIds: Collection<String>): Int =
        featureIds.count { armorTrainingFeature.matches(it) }

    fun adjustedArmorMaxDex(maxDex: Int?, trainingBonus: Int): Int? =
        maxDex?.plus(trainingBonus)

    fun adjustedArmorCheckPenalty(penalty: Int, trainingBonus: Int): Int =
        (penalty + trainingBonus).coerceAtMost(0)
}

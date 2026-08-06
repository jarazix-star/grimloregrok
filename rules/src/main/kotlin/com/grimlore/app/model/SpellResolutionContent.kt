package com.grimlore.app.model

/** A roll-ready damage or healing expression computed at the actor's effective caster level. */
data class SpellDiceSummary(
    val diceCount: Int,
    val dieSides: Int,
    val flatBonus: Int = 0,
    val instances: Int = 1,
    val kind: String = "damage",
    val damageType: String? = null,
    val note: String = "",
    val resultMultiplierNumerator: Int = 1,
    val resultMultiplierDenominator: Int = 1,
) {
    val singleExpression: String
        get() = buildString {
            if (diceCount > 0 && dieSides > 0) append(diceCount).append('d').append(dieSides)
            if (flatBonus > 0) {
                if (diceCount > 0 && dieSides > 0) append('+')
                append(flatBonus)
            }
            if (flatBonus < 0) append(flatBonus)
        }

    val displayExpression: String
        get() = if (resultMultiplierNumerator == resultMultiplierDenominator) expression
        else "($expression) × $resultMultiplierNumerator/$resultMultiplierDenominator"

    val expression: String
        get() = if (instances > 1) "$instances × ($singleExpression)" else singleExpression
}

/** One spell as cast by one class; multiclass casters can therefore have different CL/DC rows. */
enum class SpellAttackType { MELEE_TOUCH, RANGED_TOUCH }

data class SpellResolutionSummary(
    val classId: ClassId,
    val spellId: SpellId,
    val spellLevel: Int,
    val casterLevel: Int,
    val saveDc: Int,
    val savingThrow: String,
    val dice: List<SpellDiceSummary> = emptyList(),
    /** Roll-ready replacement expressions for a learned mythic version of this spell. */
    val mythicDice: List<SpellDiceSummary> = emptyList(),
    /** Augmented mythic replacement expressions, when the upgrade has a numeric augmentation. */
    val augmentedMythicDice: List<SpellDiceSummary> = emptyList(),
    val attackType: SpellAttackType? = null,
    /** d20 modifier for checks to overcome spell resistance, including applicable feats. */
    val spellResistanceCheckBonus: Int? = null,
)

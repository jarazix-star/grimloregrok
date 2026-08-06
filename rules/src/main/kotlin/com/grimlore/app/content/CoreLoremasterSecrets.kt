package com.grimlore.app.content

import com.grimlore.app.model.BonusType
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

const val LOREMASTER_SECRET_POOL = "loremaster_secret"
const val LOREMASTER_INSTANT_MASTERY_SKILL_POOL = "loremaster_instant_mastery_skill"
const val LOREMASTER_SECRET_SELECTION_PREFIX = "loremaster_secret_pick_"
const val LOREMASTER_INSTANT_MASTERY_SELECTION_PREFIX = "loremaster_instant_mastery_skill_pick_"

const val LOREMASTER_INSTANT_MASTERY_ID = "loremaster_secret_instant_mastery"
const val LOREMASTER_SECRET_HEALTH_ID = "loremaster_secret_health"
const val LOREMASTER_INNER_STRENGTH_ID = "loremaster_secret_inner_strength"
const val LOREMASTER_TRUE_STAMINA_ID = "loremaster_secret_true_stamina"
const val LOREMASTER_AVOIDANCE_ID = "loremaster_secret_avoidance"
const val LOREMASTER_WEAPON_TRICK_ID = "loremaster_secret_weapon_trick"
const val LOREMASTER_DODGE_TRICK_ID = "loremaster_secret_dodge_trick"
const val LOREMASTER_APPLICABLE_KNOWLEDGE_ID = "loremaster_secret_applicable_knowledge"
const val LOREMASTER_NEWFOUND_ARCANA_ID = "loremaster_secret_newfound_arcana"
const val LOREMASTER_MORE_NEWFOUND_ARCANA_ID = "loremaster_secret_more_newfound_arcana"

/** Core Rulebook (6th printing), printed page 387. */
object CoreLoremasterSecrets {
    val minimumScoreById: Map<String, Int> = mapOf(
        LOREMASTER_INSTANT_MASTERY_ID to 1,
        LOREMASTER_SECRET_HEALTH_ID to 2,
        LOREMASTER_INNER_STRENGTH_ID to 3,
        LOREMASTER_TRUE_STAMINA_ID to 4,
        LOREMASTER_AVOIDANCE_ID to 5,
        LOREMASTER_WEAPON_TRICK_ID to 6,
        LOREMASTER_DODGE_TRICK_ID to 7,
        LOREMASTER_APPLICABLE_KNOWLEDGE_ID to 8,
        LOREMASTER_NEWFOUND_ARCANA_ID to 9,
        LOREMASTER_MORE_NEWFOUND_ARCANA_ID to 10,
    )

    val secrets: List<SelectableOptionDef> = listOf(
        SelectableOptionDef(LOREMASTER_INSTANT_MASTERY_ID, LOREMASTER_SECRET_POOL, "Instant Mastery", "Gain 4 ranks in one skill in which you currently have no ranks."),
        SelectableOptionDef(LOREMASTER_SECRET_HEALTH_ID, LOREMASTER_SECRET_POOL, "Secret Health", "Gain Toughness as a bonus feat.", grantedFeatIds = setOf("toughness")),
        SelectableOptionDef(LOREMASTER_INNER_STRENGTH_ID, LOREMASTER_SECRET_POOL, "Secrets of Inner Strength", "Gain a +2 bonus on Will saves.", modifiers = listOf(StatModifier(StatTarget.SAVE_WILL, 2))),
        SelectableOptionDef(LOREMASTER_TRUE_STAMINA_ID, LOREMASTER_SECRET_POOL, "The Lore of True Stamina", "Gain a +2 bonus on Fortitude saves.", modifiers = listOf(StatModifier(StatTarget.SAVE_FORTITUDE, 2))),
        SelectableOptionDef(LOREMASTER_AVOIDANCE_ID, LOREMASTER_SECRET_POOL, "Secret Knowledge of Avoidance", "Gain a +2 bonus on Reflex saves.", modifiers = listOf(StatModifier(StatTarget.SAVE_REFLEX, 2))),
        SelectableOptionDef(LOREMASTER_WEAPON_TRICK_ID, LOREMASTER_SECRET_POOL, "Weapon Trick", "Gain a +1 bonus on attack rolls.", modifiers = listOf(StatModifier(StatTarget.ATTACK, 1))),
        SelectableOptionDef(
            LOREMASTER_DODGE_TRICK_ID, LOREMASTER_SECRET_POOL, "Dodge Trick", "Gain a +1 dodge bonus to AC.",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 1, bonusType = BonusType.DODGE),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 1, bonusType = BonusType.DODGE),
            ),
        ),
        SelectableOptionDef(LOREMASTER_APPLICABLE_KNOWLEDGE_ID, LOREMASTER_SECRET_POOL, "Applicable Knowledge", "Gain any one feat for which you qualify."),
        SelectableOptionDef(LOREMASTER_NEWFOUND_ARCANA_ID, LOREMASTER_SECRET_POOL, "Newfound Arcana", "Gain one bonus 1st-level spell slot, as if gained through a high ability score."),
        SelectableOptionDef(LOREMASTER_MORE_NEWFOUND_ARCANA_ID, LOREMASTER_SECRET_POOL, "More Newfound Arcana", "Gain one bonus 2nd-level spell slot, as if gained through a high ability score."),
    )

    val instantMasterySkills: List<SelectableOptionDef> = CoreSkills.all.map { skill ->
        SelectableOptionDef(
            id = instantMasterySkillOptionId(skill.id),
            poolId = LOREMASTER_INSTANT_MASTERY_SKILL_POOL,
            name = skill.name,
            description = "Instant Mastery grants 4 ranks in ${skill.name}; the skill must have no paid ranks when chosen.",
            parentOptionId = LOREMASTER_INSTANT_MASTERY_ID,
        )
    }

    val features: List<ClassFeatureDef> = listOf(1, 3, 5, 7, 9).mapIndexed { index, level ->
        ClassFeatureDef(
            id = "loremaster_secret_${index + 1}",
            name = "Secret",
            description = "At Loremaster level $level, choose one unique secret. Eligibility is determined by Loremaster level + Intelligence modifier.",
        )
    }

    val all: List<SelectableOptionDef> = secrets + instantMasterySkills
}

fun loremasterSecretSelectionKey(classLevel: Int): String = "$LOREMASTER_SECRET_SELECTION_PREFIX$classLevel"
fun loremasterInstantMasterySelectionKey(classLevel: Int): String = "$LOREMASTER_INSTANT_MASTERY_SELECTION_PREFIX$classLevel"
fun instantMasterySkillOptionId(skillId: String): String = "loremaster_instant_mastery_skill_$skillId"
fun instantMasterySkillId(optionId: String): String? = optionId.removePrefix("loremaster_instant_mastery_skill_")
    .takeIf { it != optionId }

fun loremasterSecretEligible(optionId: String, loremasterLevel: Int, intelligenceModifier: Int): Boolean =
    loremasterLevel + intelligenceModifier >= (CoreLoremasterSecrets.minimumScoreById[optionId] ?: Int.MAX_VALUE)

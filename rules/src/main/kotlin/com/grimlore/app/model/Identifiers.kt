package com.grimlore.app.model

import kotlinx.serialization.Serializable

typealias ClassId = String
typealias ArchetypeId = String
typealias FeatureId = String
typealias FeatId = String
typealias SpellId = String
typealias RaceId = String
typealias SkillId = String
typealias ItemId = String
typealias MythicPathId = String
typealias MagicItemId = String
typealias CreatureTemplateId = String
typealias TransformationId = String

enum class Ability { STR, DEX, CON, INT, WIS, CHA }

enum class SavingThrow { FORTITUDE, REFLEX, WILL }

enum class Alignment {
    LAWFUL_GOOD, NEUTRAL_GOOD, CHAOTIC_GOOD,
    LAWFUL_NEUTRAL, TRUE_NEUTRAL, CHAOTIC_NEUTRAL,
    LAWFUL_EVIL, NEUTRAL_EVIL, CHAOTIC_EVIL,
}

enum class Size {
    FINE, DIMINUTIVE, TINY, SMALL, MEDIUM, LARGE, HUGE, GARGANTUAN, COLOSSAL
}

enum class BabProgression { FULL, THREE_QUARTER, HALF }

enum class SaveQuality { GOOD, POOR }

enum class CasterType { PREPARED, SPONTANEOUS, HYBRID }

@Serializable
data class AbilityScores(
    val values: Map<Ability, Int>,
) {
    operator fun get(ability: Ability): Int = values.getValue(ability)

    fun modifier(ability: Ability): Int = Math.floorDiv(get(ability) - 10, 2)
}

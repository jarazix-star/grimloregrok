package com.grimlore.app.model

import kotlinx.serialization.Serializable

typealias TraitId = String

enum class TraitCategory {
    COMBAT, FAITH, MAGIC, RACE, SOCIAL, EQUIPMENT, REGIONAL, RELIGION,
    CAMPAIGN, MOUNT, FAMILY, DRAWBACK, THIRD_PARTY,
}

@Serializable
data class TraitDef(
    val id: TraitId,
    val name: String,
    val category: TraitCategory,
    val description: String,
    val source: String = "",
    // Mechanical effect, permanently active whenever this trait is selected. Only curated
    // for a starter set of well-known traits; most of the library is flavor-only for now.
    val modifiers: List<StatModifier> = emptyList(),
    val grantedClassSkillIds: Set<SkillId> = emptySet(),
    val grantedEffectIds: Set<EffectId> = emptySet(),
)

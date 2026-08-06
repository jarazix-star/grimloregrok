package com.grimlore.app.model

import kotlinx.serialization.Serializable

@Serializable
enum class EidolonEvolutionOptionType {
    NONE, ABILITY, ENERGY, SKILL, NATURAL_ATTACK, LIMB_TYPE, ALIGNMENT, FLIGHT_TYPE, BREATH_WEAPON,
}

@Serializable
data class EidolonEvolutionChoice(
    val evolutionId: String,
    val optionId: String? = null,
    /** Extra points buy the explicitly scalable upgrade described by the definition. */
    val extraPoints: Int = 0,
)

data class EidolonEvolutionDef(
    val id: String,
    val name: String,
    val cost: Int,
    val rulesText: String,
    val minimumSummonerLevel: Int = 1,
    val repeatable: Boolean = false,
    val allowedForms: Set<EidolonBaseForm> = emptySet(),
    val requiresEvolutionIds: Set<String> = emptySet(),
    val optionType: EidolonEvolutionOptionType = EidolonEvolutionOptionType.NONE,
    val maximumExtraPoints: Int = 0,
    val extraPointStep: Int = 1,
)

data class EidolonEvolutionBudget(
    val available: Int,
    val spent: Int,
    val violations: List<String>,
) {
    val remaining: Int get() = available - spent
    val valid: Boolean get() = remaining == 0 && violations.isEmpty()
}

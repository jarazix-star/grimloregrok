package com.grimlore.app.model

import kotlinx.serialization.Serializable

typealias ConditionId = String

/**
 * Non-numeric condition effects that can't be expressed as a flat [StatModifier] - Pathfinder's
 * "loses Dex bonus to AC" and "moves at half speed" aren't additive penalties, they override how
 * an already-computed value is used. Resolved directly in `computeArmorClass`/`computeCharacterSheet`
 * (the same treatment [Character.smiteEvilActive] gets), not through the generic modifier cascade.
 */
enum class ConditionFlag {
    LOSES_DEX_TO_AC,
    HALVES_SPEED,
    CANNOT_ACT,
    CANNOT_ATTACK,
    CANNOT_RUN_OR_CHARGE,
    CANNOT_MAKE_ATTACKS_OF_OPPORTUNITY,
    HELPLESS,
    SINGLE_ACTION_ONLY,
    MISS_CHANCE_50,
}

/**
 * A standard Pathfinder status condition (Core Rulebook Appendix 1) a player can toggle on/off.
 * Like [EffectDef], only the cleanly-numeric part of each condition's effect is modeled via
 * [modifiers]/[flags] - conditions with no reliable numeric effect (Confused's random behavior,
 * Nauseated/Staggered/Dazed's action-economy restrictions, Petrified, Energy Drained's
 * variable-count penalties) are reference text only via [description], the same "structured where
 * possible, honest text where not" treatment used throughout this project for scraped feats/traits.
 * Global skill-check penalties use [StatTarget.ALL_SKILLS]. Ability-check-only penalties remain
 * reference text because the current sheet does not expose a standalone ability-check result.
 */
@Serializable
data class ConditionDef(
    val id: ConditionId,
    val name: String,
    val description: String,
    val modifiers: List<StatModifier> = emptyList(),
    val flags: Set<ConditionFlag> = emptySet(),
)

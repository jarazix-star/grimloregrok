package com.grimlore.app.model

import kotlinx.serialization.Serializable

/**
 * Identifies a named pool of pickable options tied to a class feature - "cleric_domain",
 * "witch_hex", "rogue_talent", "ranger_favored_enemy", "fighter_weapon_training_group", etc.
 * Plain String rather than an enum so new pools (a future class's talent list, an archetype's
 * own option pool) can be added as pure content without a model change.
 */
typealias SelectionPoolId = String

/**
 * A class-level opportunity to choose one or more entries from one or more option pools.
 * [selectionKey] is the stable key stored in [CharacterLevel.selections]; it is deliberately
 * separate from [optionPoolIds] so a 10th-level witch pick can offer both ordinary and major
 * hexes while still occupying a single "witch hex" choice on that level.
 */
@Serializable
data class SelectionGrant(
    val selectionKey: SelectionPoolId,
    val optionPoolIds: Set<SelectionPoolId>,
    val label: String,
    val count: Int = 1,
    val sourceFeatureId: FeatureId? = null,
    /** Show and validate this nested grant only while the named parent option is selected. */
    val requiresSelectedOptionId: String? = null,
    /** Optional subset of [optionPoolIds]; empty retains every option in those pools. */
    val allowedOptionIds: Set<String> = emptySet(),
)

/**
 * One pickable option within a [SelectionPoolId] - a cleric domain, a witch hex, a rogue talent,
 * a favored-enemy creature type, a fighter weapon training group, an oracle mystery/revelation,
 * etc. This is the generalized replacement for the never-wired [ChoiceSelection]/[FeatureChoice]
 * scaffolding: a real `RulesDatabase.selectableOptions` map backs it, [CharacterLevel.selections]
 * records what a character actually picked, and the engine folds [modifiers] into the same
 * cascade [EffectDef]/[TraitDef] already use.
 *
 * Same authoring discipline as everywhere else in this project: numeric effects that fit the
 * existing [StatModifier]/[StatTarget] system are modeled directly; effects too varied for a flat
 * modifier (most granted powers, spell-like abilities, save-DC-based hex/talent abilities) are
 * reference text only via [description], not guessed at.
 */
@Serializable
data class SelectableOptionDef(
    val id: String,
    val poolId: SelectionPoolId,
    val name: String,
    val description: String,
    val modifiers: List<StatModifier> = emptyList(),
    val grantedFeatIds: Set<FeatId> = emptySet(),
    val grantedClassSkillIds: Set<SkillId> = emptySet(),
    val prerequisites: List<Prerequisite> = emptyList(),
    // Only meaningful for revelations, which belong to one specific oracle mystery - lets the
    // picker filter a mystery's revelation list down to what the character actually qualifies for.
    val parentOptionId: String? = null,
    // Subdomains and similar replacements are selected instead of this option, not beneath it.
    val replacesOptionId: String? = null,
    // Only meaningful for cleric/inquisitor domains: the domain's 9-level spell list (level -> an
    // id already in RulesDatabase.spells - domain spells are the same spells every other caster
    // uses, just always available to a cleric who picked that domain, not new spell content).
    val grantedSpellsByLevel: Map<Int, SpellId> = emptyMap(),
)

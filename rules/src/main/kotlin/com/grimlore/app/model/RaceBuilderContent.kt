package com.grimlore.app.model

import kotlinx.serialization.Serializable

/**
 * Advanced Race Guide Chapter 4 "Race Builder" - buy racial qualities/traits with Race Points
 * (RP) to assemble a custom race instead of picking a pre-built one. A **starter set**, not the
 * full ~150-entry catalog (confirmed with the user): every mandatory quality category (Type,
 * Size, Base Speed, Language) is fully covered so a build is always completable, plus a
 * representative spread of optional traits across every trait category, verified against the
 * source PDF page-by-page rather than reconstructed from memory.
 *
 * ABILITY_SCORE_QUALITY is deliberately reference-only: the book's 10 quality options each branch
 * on "pick physical or mental, then pick which score(s)" in book-specific ways that don't reduce
 * to one structured shape. A custom race's actual ability modifiers are entered directly (the
 * same free-form add-a-modifier pattern already used for custom weapon/armor enchantments)
 * informed by reading the matching quality's description, rather than guessing at a generalized
 * encoding for all ten branches.
 */
@Serializable
enum class RaceBuilderCategory {
    TYPE, SIZE, BASE_SPEED, ABILITY_SCORE_QUALITY, LANGUAGE,
    ABILITY_SCORE_TRAIT, DEFENSE, FEAT_AND_SKILL, MAGICAL, MOVEMENT, OFFENSE, SENSES,
}

@Serializable
data class RaceBuilderTraitDef(
    val id: String,
    val name: String,
    val category: RaceBuilderCategory,
    val rpCost: Int,
    val prerequisites: String = "",
    val description: String,
    // Only meaningful for SIZE-category entries.
    val size: Size? = null,
    // Only meaningful for BASE_SPEED-category entries (an absolute speed, e.g. 30 or 20) or
    // MOVEMENT traits that add to speed (a delta, e.g. Fast's +10).
    val baseSpeed: Int? = null,
    val speedDelta: Int = 0,
    // Only populated for the small set of ABILITY_SCORE_TRAIT entries with one unambiguous
    // effect (Advanced Strength, etc.) - see the class doc comment for why the broader Ability
    // Score Quality category isn't modeled this way.
    val abilityModifiers: Map<Ability, Int> = emptyMap(),
    val modifiers: List<StatModifier> = emptyList(),
)

/**
 * A player's picks from the starter-set catalog above. The four quality ids are mandatory -
 * every category always has a zero-RP option, so a build is never blocked on picking one.
 * Persisted directly on [Character] for custom-race characters so the synthetic [RaceDef] can be
 * rebuilt (via `buildCustomRace` in the engine module) on every app launch, since the assembled
 * race itself is only registered in the in-memory rules database for the life of the process.
 */
@Serializable
data class RaceBuilderSelection(
    val name: String,
    val typeTraitId: String,
    val sizeTraitId: String,
    val baseSpeedTraitId: String,
    val languageTraitId: String,
    val abilityModifiers: Map<Ability, Int> = emptyMap(),
    val optionalTraitIds: Set<String> = emptySet(),
)

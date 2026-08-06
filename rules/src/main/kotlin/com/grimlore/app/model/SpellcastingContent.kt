package com.grimlore.app.model

import kotlinx.serialization.Serializable

enum class SpellPreparationSource { SPELLBOOK, FULL_CLASS_LIST, FAMILIAR, FORMULA_BOOK, SPELLS_KNOWN }

/** The cure/inflict family a neutral cleric chose at 1st level. Good and evil clerics are forced. */
enum class ClericSpontaneousMode { CURE, INFLICT }

@Serializable
data class MetamagicApplication(
    val featId: FeatId,
    // Used only by Heighten Spell; null for fixed-adjustment metamagic feats.
    val heightenedToLevel: Int? = null,
)

@Serializable
data class PreparedSpellEntry(
    val id: String,
    val spellId: SpellId,
    val metamagic: List<MetamagicApplication> = emptyList(),
    val expended: Boolean = false,
    /** Cleric/druid dedicated domain slot. It cannot be sacrificed for spontaneous conversion. */
    val domainSlot: Boolean = false,
)

@Serializable
data class SpellCastEntry(
    val id: String,
    val spellId: SpellId,
    val metamagic: List<MetamagicApplication> = emptyList(),
    /** Prepared entry sacrificed to power this different spell (currently Cleric cure/inflict). */
    val convertedFromPreparedEntryId: String? = null,
    /** Slot level supplied by the sacrificed preparation; may exceed the converted spell's level. */
    val slotLevelOverride: Int? = null,
)

/** Persistent, per-class casting ledger. Old saves remain compatible because every field defaults. */
@Serializable
data class SpellcastingState(
    val knownSpells: Set<SpellId> = emptySet(),
    val spellbook: Set<SpellId> = emptySet(),
    val preparedSpells: List<PreparedSpellEntry> = emptyList(),
    val castsToday: List<SpellCastEntry> = emptyList(),
    val casterLevelAdjustment: Int = 0,
    val spellDcAdjustment: Int = 0,
    /** Needed only for morally neutral clerics; good/evil alignment determines the mode. */
    val clericSpontaneousMode: ClericSpontaneousMode? = null,
)

data class PreparedSpellSummary(
    val entry: PreparedSpellEntry,
    val baseSpellLevel: Int,
    val effectiveSpellLevel: Int,
    val slotLevel: Int,
    val saveDc: Int,
    val legal: Boolean,
    val slotCost: Int = 1,
)

data class SpellCastSummary(
    val entry: SpellCastEntry,
    val baseSpellLevel: Int,
    val effectiveSpellLevel: Int,
    val slotLevel: Int,
    val saveDc: Int,
    val legal: Boolean,
)

data class SpellcastingSummary(
    val classId: ClassId,
    val casterTradition: CasterTradition,
    val casterType: CasterType,
    val preparationSource: SpellPreparationSource,
    val castingAbility: Ability,
    val casterLevel: Int,
    val slotsPerDay: Map<Int, Int>,
    val preparationLimitByLevel: Map<Int, Int>,
    val usedSlotsByLevel: Map<Int, Int>,
    val remainingSlotsByLevel: Map<Int, Int>,
    val saveDcBySpellLevel: Map<Int, Int>,
    val knownSpells: Set<SpellId>,
    val spellbook: Set<SpellId>,
    val preparedSpells: List<PreparedSpellSummary>,
    val castsToday: List<SpellCastSummary>,
    val wizardSchoolOptionId: String? = null,
    val wizardOppositionSchoolOptionIds: Set<String> = emptySet(),
    val wizardArcaneBondOptionId: String? = null,
    val specialistSlotsByLevel: Map<Int, Int> = emptyMap(),
    /** Spells usable spontaneously from a prepared caster's dedicated bonus-slot channel. */
    val bonusSpontaneousSpells: Set<SpellId> = emptySet(),
    /** Dedicated bonus slots, kept separate so they cannot be filled during normal preparation. */
    val bonusSpontaneousSlotsByLevel: Map<Int, Int> = emptyMap(),
    val bonusSpontaneousUsedByLevel: Map<Int, Int> = emptyMap(),
    val bonusSpontaneousRemainingByLevel: Map<Int, Int> = emptyMap(),
    val clericSpontaneousMode: ClericSpontaneousMode? = null,
    val clericSpontaneousSpells: Set<SpellId> = emptySet(),
    /** Domain spells available to this Cleric or domain-bonded Druid. */
    val domainSpells: Set<SpellId> = emptySet(),
    /** Published limits for player-selected spells known; bonus bloodline/discipline spells do not consume these limits. */
    val knownSpellLimitByLevel: Map<Int, Int> = emptyMap(),
    val selectedKnownSpellCountByLevel: Map<Int, Int> = emptyMap(),
    val knownSpellOverLimitByLevel: Map<Int, Int> = emptyMap(),
    val bonusKnownSpells: Set<SpellId> = emptySet(),
    /** Effective class/archetype spell list with the level used by this casting surface. */
    val availableSpellLevels: Map<SpellId, Int> = emptyMap(),
    /** Character-specific minimum casting time imposed by an archetype or active rule. */
    val minimumCastingTime: String? = null,
    /** Non-null when this character's owner-side casting is currently unavailable. */
    val castingDisabledReason: String? = null,
)

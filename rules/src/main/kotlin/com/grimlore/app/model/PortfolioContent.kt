package com.grimlore.app.model

import kotlinx.serialization.Serializable

@Serializable
enum class ActorRole {
    PLAYER_CHARACTER,
    FAMILIAR,
    ANIMAL_COMPANION,
    COHORT,
    EIDOLON,
    /** Spiritualist phantom companion (OA CLASS:Phantom progression). */
    PHANTOM,
    OTHER,
}

/** Fully manifested phantom form while outside the spiritualist's consciousness. */
@Serializable
enum class PhantomManifestationForm {
    /** Material ectoplasm: natural armor, phase lurch, Heal-skill repair. */
    ECTOPLASMIC,
    /** Incorporeal: deflection AC, incorporeal traits; flight at master level 9+. */
    INCORPOREAL,
}

@Serializable
enum class EidolonBaseForm { BIPED, QUADRUPED, SERPENTINE }

/** The APG package whose free evolutions are already included in its starting statistics. */
data class EidolonBaseFormDef(
    val form: EidolonBaseForm,
    val name: String,
    val size: Size,
    val movementSpeeds: Map<MovementMode, Int>,
    val naturalArmorBonus: Int,
    val abilityScores: AbilityScores,
    val naturalAttacks: List<NaturalAttackDef>,
    val goodSaves: Set<SavingThrow>,
    val freeEvolutionIds: List<String>,
)

/** Core Rulebook Animal Choices: take the species' listed advancement package, or replace the
 * entire listed 4th/7th-level benefit with +2 Dexterity and +2 Constitution. */
@Serializable
enum class AnimalCompanionAdvancementChoice { STANDARD, DEXTERITY_AND_CONSTITUTION }

@Serializable
data class AnimalCompanionFeatChoice(
    /** Racial Hit Die at which this ordinary creature feat slot was gained (1, 3, 5, ...). */
    val hitDie: Int,
    val featId: FeatId? = null,
    val optionId: String? = null,
)

@Serializable
data class EidolonFeatChoice(
    /** Eidolon racial Hit Die at which this ordinary feat slot was gained (1, 3, 5, ...). */
    val hitDie: Int,
    val featId: FeatId? = null,
    val optionId: String? = null,
)

@Serializable
data class PhantomFeatChoice(
    /** Phantom racial Hit Die at which this ordinary feat slot was gained (1, 3, 5, ...). */
    val hitDie: Int,
    val featId: FeatId? = null,
    val optionId: String? = null,
)

@Serializable
data class CompanionState(
    val ownerActorId: String,
    val effectiveLevelOverride: Int? = null,
    val eidolonBaseForm: EidolonBaseForm? = null,
    val eidolonEvolutions: List<EidolonEvolutionChoice> = emptyList(),
    /** Four additional eidolon class skills chosen when the eidolon is first created. */
    val eidolonAdditionalClassSkillIds: Set<SkillId> = emptySet(),
    /** Eidolon skill ranks are creature-HD ranks and do not live on CharacterLevel records. */
    val eidolonSkillRanks: Map<SkillId, Int> = emptyMap(),
    /** Ordinary creature feat slots granted by the eidolon's racial Hit Dice. */
    val eidolonFeatChoices: List<EidolonFeatChoice> = emptyList(),
    /** Keyed by the Summoner level that grants the increase: 5, 10, or 15. */
    val eidolonAbilityIncreases: Map<Int, Ability> = emptyMap(),
    /** Null preserves legacy companion saves; new animal companions always select a species. */
    val animalCompanionSpeciesId: AnimalCompanionSpeciesId? = null,
    val animalCompanionAdvancementChoice: AnimalCompanionAdvancementChoice =
        AnimalCompanionAdvancementChoice.STANDARD,
    /** Total allocated ranks, capped by the companion's HD and the table's Skills column. */
    val animalCompanionSkillRanks: Map<SkillId, Int> = emptyMap(),
    /** Creature feat slots are HD-based rather than character-level records. */
    val animalCompanionFeatChoices: List<AnimalCompanionFeatChoice> = emptyList(),
    /** Keyed by the racial-HD threshold that granted the increase: 4, 8, 12, or 16. */
    val animalCompanionAbilityIncreases: Map<Int, Ability> = emptyMap(),
    /** The original creature's racial/monster base saves. Familiars compare each of these against
     * the master's corresponding base save before adding the familiar's own ability modifier. */
    val familiarSpeciesId: FamiliarSpeciesId? = null,
    val familiarNativeBaseSavingThrows: Map<SavingThrow, Int> = emptyMap(),
    /** Alertness applies to the master only while this familiar is within arm's reach. */
    val familiarWithinArmsReach: Boolean = true,
    /**
     * Fully manifested form of a spiritualist phantom. When the phantom is harbored in
     * consciousness or banished, form is ignored for sheet stats of a phantom actor.
     */
    val phantomManifestationForm: PhantomManifestationForm = PhantomManifestationForm.ECTOPLASMIC,
    /** A phantom is its spiritualist's size or one category smaller (also one larger if Small-). */
    val phantomSize: Size? = null,
    /** One additional phantom class skill selected at creation. */
    val phantomAdditionalClassSkillId: SkillId? = null,
    /** Phantom skill ranks (creature HD ranks; not CharacterLevel records). */
    val phantomSkillRanks: Map<SkillId, Int> = emptyMap(),
    /** Ordinary creature feat slots granted by the phantom's racial Hit Dice. */
    val phantomFeatChoices: List<PhantomFeatChoice> = emptyList(),
    /** Keyed by spiritualist class level that grants the increase: 5, 10, or 15. */
    val phantomAbilityIncreases: Map<Int, Ability> = emptyMap(),
    /**
     * Current hit points of the phantom while tracked as a portfolio actor. Null means
     * "full max" until first damage. Used for spiritual bond and manifestation state.
     */
    val phantomCurrentHitPoints: Int? = null,
    val notes: String = "",
)

/** Rules-derived progression for one linked actor at its owner's current level. */
data class CompanionProgressionSummary(
    val role: ActorRole,
    val effectiveLevel: Int,
    val hitDice: Int? = null,
    val baseAttackBonus: Int? = null,
    val baseSavingThrows: Map<SavingThrow, Int> = emptyMap(),
    val naturalArmorBonus: Int = 0,
    val abilityModifiers: Map<Ability, Int> = emptyMap(),
    val hitPointsOverride: Int? = null,
    val intelligenceScore: Int? = null,
    val bonusTricks: Int = 0,
    val skillRanksAvailable: Int = 0,
    val featSlots: Int = 0,
    /** Automatic companion feats, such as those granted by a phantom's emotional focus. */
    val grantedFeatIds: Set<FeatId> = emptySet(),
    val abilityIncreaseHitDice: List<Int> = emptyList(),
    val abilityIncreaseLevels: List<Int> = emptyList(),
    val evolutionPool: Int = 0,
    val eidolonBaseForm: EidolonBaseForm? = null,
    val freeEvolutionIds: List<String> = emptyList(),
    val naturalAttacks: List<NaturalAttackDef> = emptyList(),
    val effectiveSize: Size? = null,
    val evolutionPointsSpent: Int = 0,
    val evolutionViolations: List<String> = emptyList(),
    val evolutionModifiers: List<StatModifier> = emptyList(),
    val buildViolations: List<String> = emptyList(),
    val maximumNaturalAttacks: Int? = null,
    val maximumCohortLevel: Int? = null,
    val animalCompanionSpeciesId: AnimalCompanionSpeciesId? = null,
    val animalCompanionSpeciesName: String? = null,
    val familiarSpeciesId: FamiliarSpeciesId? = null,
    val familiarSpeciesName: String? = null,
    val movementSpeeds: Map<MovementMode, Int> = emptyMap(),
    val specialAbilities: List<String> = emptyList(),
    val hasEvasion: Boolean = false,
    val hasDevotion: Boolean = false,
    val hasMultiattack: Boolean = false,
    val hasImprovedEvasion: Boolean = false,
    /** Effective-level contribution by validated owning feature. Empty means the owner has no
     * configured class feature, domain, revelation, feat, or explicit override granting this actor. */
    val sourceContributions: Map<String, Int> = emptyMap(),
    val ownershipValid: Boolean = true,
    val nativeBaseSavingThrows: Map<SavingThrow, Int> = emptyMap(),
    val masterBaseSavingThrows: Map<SavingThrow, Int> = emptyMap(),
    val nativeSkillRanks: Map<SkillId, Int> = emptyMap(),
    val inheritedMasterSkillRanks: Map<SkillId, Int> = emptyMap(),
    val hasAlertness: Boolean = false,
    val darkvisionRangeFeet: Int? = null,
    val hasLink: Boolean = false,
    val hasShareSpells: Boolean = false,
    val hasEmpathicLink: Boolean = false,
    val hasDeliverTouchSpells: Boolean = false,
    val hasSpeakWithMaster: Boolean = false,
    val hasSpeakWithAnimalsOfItsKind: Boolean = false,
    val spellResistance: Int? = null,
    val scryUsesPerDay: Int = 0,
    /** Spiritualist phantom: ectoplasmic vs incorporeal full manifestation. */
    val phantomManifestationForm: PhantomManifestationForm? = null,
    /** Phantom table slam damage string for Medium (e.g. "1d6", "2d6"); size-adjust separately. */
    val phantomSlamDamage: String? = null,
    /** Armor bonus column (NA when ectoplasmic; deflection when incorporeal). */
    val phantomArmorBonus: Int = 0,
    /** Emotional focus key driving good saves / Str-focus slam. */
    val phantomEmotionalFocusKey: String? = null,
    /** Spiritual bond (master 14+): excess damage can shunt to phantom while it has HP. */
    val hasSpiritualBond: Boolean = false,
    /** Deliver-touch range in feet (30 at 3rd, 50 at 12th). */
    val deliverTouchRangeFeet: Int? = null,
)

data class PortfolioActorSheet(
    val actor: Character,
    val sheet: CharacterSheet,
    val progression: CompanionProgressionSummary? = null,
)

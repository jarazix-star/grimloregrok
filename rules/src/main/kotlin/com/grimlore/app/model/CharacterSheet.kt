package com.grimlore.app.model

import kotlinx.serialization.Serializable

enum class EncumbranceLevel { LIGHT, MEDIUM, HEAVY, OVERLOADED }

@Serializable
enum class EnergyType { ACID, COLD, ELECTRICITY, FIRE, SONIC }

data class DamageReduction(
    val amount: Int,
    val bypass: String,
)

data class EncumbranceResult(
    val carriedWeight: Double,
    val lightLoad: Double,
    val mediumLoad: Double,
    val heavyLoad: Double,
    val level: EncumbranceLevel,
)

data class ArmorClassBreakdown(
    val normal: Int,
    val touch: Int,
    val flatFooted: Int,
)

data class SkillResult(
    val ranks: Int,
    val total: Int,
    val isClassSkill: Boolean,
    /**
     * Whether ranks are required to attempt the skill. False when Jack of All Trades (10th+)
     * (or similar) allows untrained use of normally trained-only skills.
     */
    val trainedOnly: Boolean = false,
)

data class ArcanistExploitActionSummary(
    val id: String,
    val name: String,
    val reservoirCost: Int? = null,
    val action: String,
    val attackBonus: Int? = null,
    val damage: String? = null,
    val saveDc: Int? = null,
    val effect: String,
)

/** A calculated live-play surface for a selected class option. Rules that need a target,
 * encounter position, or GM adjudication still expose their exact actionable numbers here
 * without being misapplied as permanent sheet modifiers. */
data class ClassOptionActionSummary(
    val id: String,
    val category: String,
    val name: String,
    val action: String,
    val resourceId: String? = null,
    val resourceCost: Int = 1,
    val attackBonus: Int? = null,
    val damage: String? = null,
    val saveDc: Int? = null,
    val effect: String,
    /** Secondary costs consumed by one activation (for abilities gated by both daily uses and a pool). */
    val additionalResourceCosts: Map<String, Int> = emptyMap(),
)

data class CharacterSheet(
    val characterLevel: Int,
    val abilityScores: AbilityScores,
    val baseAttackBonus: Int,
    val combatManeuverBonus: Int,
    val combatManeuverDefense: Int,
    val savingThrows: Map<SavingThrow, Int>,
    val armorClass: ArmorClassBreakdown,
    /** Total spell-failure chance from currently equipped armor and shields after materials. */
    val arcaneSpellFailureChance: Int = 0,
    val encumbrance: EncumbranceResult,
    val hitPoints: Int,
    val energyResistances: Map<EnergyType, Int> = emptyMap(),
    val damageReductions: List<DamageReduction> = emptyList(),
    /** Familiar and creature spell resistance, when the calculated actor has it. */
    val spellResistance: Int? = null,
    /**
     * Absolute magnitude of negative HP at which the character dies (Core: Con score;
     * Hard to Kill: 2× Con). Current HP is [hitPoints] − damageTaken; death when current ≤ −[deathThreshold].
     */
    val deathThreshold: Int = 0,
    val initiative: Int,
    val speed: Int,
    val movementSpeeds: Map<MovementMode, Int> = emptyMap(),
    /** Calculated non-racial senses granted by classes, templates, and active forms. */
    val specialSenses: List<String> = emptyList(),
    /** Machine-readable defensive abilities for save/damage consumers and live-play display. */
    val evasion: Boolean = false,
    val improvedEvasion: Boolean = false,
    val uncannyDodge: Boolean = false,
    val improvedUncannyDodge: Boolean = false,
    val devotionSaveBonus: Int = 0,
    val skills: Map<SkillId, SkillResult>,
    val feats: List<FeatId>,
    val classFeatures: List<FeatureId>,
    val mythicTier: Int,
    val mythicPathId: MythicPathId? = null,
    val mythicPowerPointsMax: Int = 0,
    val mythicSurgeDie: SurgeDie? = null,
    /** Daily legendary-power uses for bonded legendary items (0 if none). */
    val legendaryPowerPointsMax: Int = 0,
    /** Non-automatic legendary ability slots granted by Legendary Item / Heirloom path picks. */
    val legendaryAbilitySlots: Int = 0,
    val casterLevel: Int,
    /** Highest calculated caster level among classes with the ARCANE tradition. */
    val arcaneCasterLevel: Int = 0,
    val spellsPerDayByLevel: Map<Int, Int>,
    val spellsKnownOrPrepared: List<SpellId>,
    // Previously feature-ID labels only; now real computed numbers.
    val monkKiPool: Int = 0,
    val monkUnarmedDamageDie: String = "",
    val monkAcBonus: Int = 0,
    val monkFastMovementBonus: Int = 0,
    val monkStunningFistDc: Int = 0,
    val monkStunningFistUsesPerDay: Int = 0,
    val monkWholenessOfBodyHealing: Int = 0,
    val monkQuiveringPalmDc: Int? = null,
    val monkSlowFallDistanceFeet: Int? = null,
    val monkSlowFallUnlimited: Boolean = false,
    // Kept as a quick progression summary; the actual per-group bonuses (including automatic
    // advancement of earlier groups) are in weaponTrainingBonusByGroup below.
    val fighterBraveryBonus: Int = 0,
    val fighterArmorTrainingBonus: Int = 0,
    val fighterWeaponTrainingBonus: Int = 0,
    val weaponTrainingBonusByGroup: Map<String, Int> = emptyMap(),
    val fighterWeaponMasteryWeaponId: ItemId? = null,
    val fighterArmorMasteryActive: Boolean = false,
    val paladinSmiteEvilUsesPerDay: Int = 0,
    val paladinLayOnHandsUsesPerDay: Int = 0,
    val paladinLayOnHandsHealDice: Int = 0,
    val paladinChannelEnergyDice: Int = 0,
    val paladinChannelEnergyDc: Int = 0,
    val paladinDivineBondEnhancementBonus: Int = 0,
    val paladinDivineBondUsesPerDay: Int = 0,
    val paladinWeaponsCountAsGoodAligned: Boolean = false,
    val clericChannelEnergyUsesPerDay: Int = 0,
    val clericChannelEnergyDice: Int = 0,
    val clericChannelEnergyDc: Int = 0,
    // Kept as a quick acquisition summary; each chosen type and its separately allocated +2
    // increases are represented in favoredEnemyBonusByType below.
    val rangerFavoredEnemyPicks: Int = 0,
    val favoredEnemyBonusByType: Map<String, Int> = emptyMap(),
    /** Favored terrain option id → bonus (+2 base, +2 per increase). */
    val favoredTerrainBonusByType: Map<String, Int> = emptyMap(),
    /** Selected combat style option id (e.g. ranger_combat_style_archery), if any. */
    val rangerCombatStyleId: String? = null,
    val rangerTrackBonus: Int = 0,
    val rangerWildEmpathyBonus: Int = 0,
    val rangerQuarryAttackBonus: Int = 0,
    val rangerMasterHunterDc: Int? = null,
    val rogueSneakAttackDice: Int = 0,
    val rogueTrapfindingBonus: Int = 0,
    val rogueTrapSenseBonus: Int = 0,
    /** Investigator inspiration pool maximum (½ level + Int, min 1). 0 if not an investigator. */
    val investigatorInspirationPool: Int = 0,
    /** Insight bonus from studied combat (½ investigator level); 0 unless toggled active. */
    val investigatorStudiedCombatBonus: Int = 0,
    /** Studied strike precision dice (1 at 4th → 9 at 20th). */
    val investigatorStudiedStrikeDice: Int = 0,
    /** Alchemist bombs per day (level + Int). 0 if no bomb feature. */
    val alchemistBombsPerDay: Int = 0,
    /** Alchemist bomb damage dice on a direct hit (1 at 1st → 10 at 19th). */
    val alchemistBombDamageDice: Int = 0,
    /** Inquisitor judgment uses/day (Table 2-3). 0 if not an inquisitor. */
    val inquisitorJudgmentUsesPerDay: Int = 0,
    /** Simultaneous judgment types (1; 2 at 8th; 3 at 16th). */
    val inquisitorJudgmentSlotCount: Int = 0,
    /** Preferred judgment type key (destruction, justice, …), if selected. */
    val inquisitorPreferredJudgment: String? = null,
    /** True while judgment encounter toggle is on (mods applied). */
    val inquisitorJudgmentActive: Boolean = false,
    /** Bane rounds/day (= level from 5th). 0 before Bane. */
    val inquisitorBaneRoundsPerDay: Int = 0,
    /** Bane damage die ("2d6" / "4d6" Greater); empty when unavailable. */
    val inquisitorBaneDamageDie: String = "",
    /** Discern Lies rounds/day (= level from 5th). */
    val inquisitorDiscernLiesRoundsPerDay: Int = 0,
    /** Selected oracle mystery option id, if any. */
    val oracleMysteryId: String? = null,
    /** Selected oracle curse option id, if any. */
    val oracleCurseId: String? = null,
    /** Effective oracle curse level (oracle + half non-oracle levels). */
    val oracleCurseLevel: Int = 0,
    /** Revelation save DC (10 + ½ oracle level + Cha). 0 if not an oracle. */
    val oracleRevelationSaveDc: Int = 0,
    /** Selected witch patron option id, if any. */
    val witchPatronId: String? = null,
    /** Hex save DC (10 + ½ witch level + Int). 0 if not a witch. */
    val witchHexSaveDc: Int = 0,
    /** Summon Monster SLA uses/day (3 + Cha). 0 if not a summoner. */
    val summonerSummonMonsterUsesPerDay: Int = 0,
    /** Highest summon monster roman power (I–IX) for the SLA. Empty if unavailable. */
    val summonerSummonMonsterPower: String = "",
    /** Bond Senses rounds/day (= level from 2nd). */
    val summonerBondSensesRoundsPerDay: Int = 0,
    /** Maker's Call uses/day (from 6th). */
    val summonerMakersCallUsesPerDay: Int = 0,
    /** Eidolon evolution pool points at current summoner level. */
    val summonerEvolutionPool: Int = 0,
    /** Selected cavalier order option id, if any. */
    val cavalierOrderId: String? = null,
    /** Challenge uses/day (1 + floor((level−1)/3)). */
    val cavalierChallengeUsesPerDay: Int = 0,
    /** Extra melee damage vs challenge target (= level). */
    val cavalierChallengeDamageBonus: Int = 0,
    /** Banner morale bonus on saves vs fear (from 5th). */
    val cavalierBannerFearBonus: Int = 0,
    /** Tactician uses/day. */
    val cavalierTacticianUsesPerDay: Int = 0,
    /** Preferred/active bardic performance type key (inspire_courage, fascinate, …). */
    val bardActivePerformance: String? = null,
    /** Lore Master take-20 uses/day (1 at 5th, max 3 at 17th). */
    val bardLoreMasterUsesPerDay: Int = 0,
    /** Jack of All Trades 10th: use all skills untrained. */
    val bardJackOfAllTradesUntrained: Boolean = false,
    /** Jack of All Trades 16th: all skills are class skills. */
    val bardJackOfAllTradesAllClassSkills: Boolean = false,
    /** Jack of All Trades 19th: take 10 with any skill even when normally prohibited. */
    val bardJackOfAllTradesTakeTenAnywhere: Boolean = false,
    /** Action to start a performance: standard / move / swift. Empty if not a bard. */
    val bardPerformanceStartAction: String = "",
    /** Abjuration Energy Absorption pool (3× level from 6th). 0 otherwise. */
    val wizardEnergyAbsorptionPerDay: Int = 0,
    /** Preferred abjuration resistance energy key (acid/cold/…), if set. */
    val wizardResistanceEnergy: String? = null,
    /** Druid Wild Shape uses/day (Table 3-7). 0 before 4th. At 20th use [wildShapeAtWill]. */
    val wildShapeUsesPerDay: Int = 0,
    /** True at 20th: Wild Shape is usable at will. */
    val wildShapeAtWill: Boolean = false,
    /** Wild Shape duration in hours (= druid level). */
    val wildShapeDurationHours: Int = 0,
    /** Transformation ids currently legal as Wild Shape forms (animal + elemental + plant). */
    val wildShapeEligibleFormIds: Set<String> = emptySet(),
    /** Wild Empathy check bonus (= Druid level + Charisma modifier). */
    val druidWildEmpathyBonus: Int = 0,
    val druidWoodlandStrideActive: Boolean = false,
    val druidTracklessStepActive: Boolean = false,
    /** Resist Nature's Lure save bonus; applied through AGAINST_FEY_OR_PLANT_MAGIC. */
    val resistNaturesLureBonus: Int = 0,
    val druidVenomImmunityActive: Boolean = false,
    val druidThousandFacesActive: Boolean = false,
    val druidTimelessBodyActive: Boolean = false,
    val rageActive: Boolean = false,
    val selectedRagePowerIds: Set<String> = emptySet(),
    val renewedVigorDice: String? = null,
    val terrifyingHowlDc: Int? = null,
    val selectedArcanistExploitIds: Set<String> = emptySet(),
    val arcanistExploitSaveDc: Int? = null,
    val arcanistReservoirSpellBoostBonus: Int = 0,
    val arcanistExploitActions: List<ArcanistExploitActionSummary> = emptyList(),
    val classOptionActions: List<ClassOptionActionSummary> = emptyList(),
    val sorcererBloodlineEffectiveLevelBonus: Int = 0,
    // Only nonzero when Character.smiteEvilActive is set and the character has paladin
    // levels. Conditional on the smited target (evil), so intentionally not folded into
    // armorClass/baseAttackBonus above - those apply to every attack/AC, this doesn't.
    val smiteEvilAttackBonus: Int = 0,
    val smiteEvilDamageBonus: Int = 0,
    val smiteEvilAcBonus: Int = 0,
    /** Active ordinary Core combat-feat values; zero when the feat or toggle is absent. */
    val powerAttackPenalty: Int = 0,
    val deadlyAimPenalty: Int = 0,
    val deadlyAimDamageBonus: Int = 0,
    val combatExpertisePenalty: Int = 0,
    val combatExpertiseAcBonus: Int = 0,
    /** Active Elephant combat-option values; zero when the overlay or toggle is off. */
    val elephantRiskyStrikePenalty: Int = 0,
    val elephantDefensiveStancePenalty: Int = 0,
    val elephantDefensiveStanceAcBonus: Int = 0,
    // Sum of StatTarget.ATTACK/DAMAGE across active Character.activeEffects (e.g. Bless,
    // Haste). Unlike smite evil these are unconditional, but attack/damage rolls are
    // computed per-weapon in the UI rather than as one sheet-wide number, so they're
    // exposed here for the UI to add in rather than folded into a single field.
    val activeEffectAttackBonus: Int = 0,
    val activeEffectDamageBonus: Int = 0,
    // Curated toggles granted by known/prepared spells, feats, traits, archetypes, or equipped
    // gear. These are suggestions/available actions, not automatically active effects.
    val availableEffectIds: Set<EffectId> = emptySet(),
    val spellcastingByClass: Map<ClassId, SpellcastingSummary> = emptyMap(),
    val spellResolutions: List<SpellResolutionSummary> = emptyList(),
    // Machine-readable restrictions contributed by currently active status conditions.
    val activeConditionFlags: Set<ConditionFlag> = emptySet(),
    /**
     * Conditional combat contexts this build can toggle (from compiled mythic/feat modifiers
     * that are not ALWAYS). Empty when nothing is scoped.
     */
    val availableModifierContexts: Set<ModifierCondition> = emptySet(),
    /** Context-only maneuver bonuses not already included unless that context is enabled. */
    val conditionalCmbBonusByContext: Map<ModifierCondition, Int> = emptyMap(),
    val conditionalCmdBonusByContext: Map<ModifierCondition, Int> = emptyMap(),
    val effectiveSize: Size = Size.MEDIUM,
    val activeTransformationName: String? = null,
    val appliedTemplateNames: List<String> = emptyList(),
    val naturalAttacks: List<NaturalAttackSummary> = emptyList(),
    val equipmentMelded: Boolean = false,
    val attackSizeModifier: Int = 0,
    val companionProgression: CompanionProgressionSummary? = null,
    // Weapon/armor proficiency, unioned across every class taken (multiclass) plus the
    // proficiency-granting feats whose scope is unambiguous (Simple Weapon Proficiency, Shield
    // Proficiency, Tower Shield Proficiency). Martial/Exotic Weapon Proficiency are deliberately
    // excluded: those feats don't record *which* weapon was chosen (no selection pool wired to
    // them yet), so folding them in would either apply to every weapon in the category (wrong) or
    // require guessing - same "don't compute what isn't structurally knowable" rule as elsewhere.
    val weaponProficiencyCategories: Set<WeaponProficiency> = emptySet(),
    val specificWeaponProficiencyIds: Set<ItemId> = emptySet(),
    val armorProficiencyCategories: Set<ArmorProficiency> = emptySet(),
    val towerShieldProficient: Boolean = false,
    /** Includes rules-catalog skills plus this character's custom specializations. */
    val skillDefinitions: Map<SkillId, SkillDef> = emptyMap(),
)

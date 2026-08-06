package com.grimlore.app.model

import kotlinx.serialization.Serializable

enum class FeatSlotType {
    REGULAR, BONUS, CLASS_GRANTED, GODLING_LEVEL_ONE, LOREMASTER_APPLICABLE_KNOWLEDGE,
    ARCANIST_ITEM_CRAFTING, ARCANIST_METAMAGIC_KNOWLEDGE, ARCANIST_GREATER_METAMAGIC_KNOWLEDGE,
    ROGUE_COMBAT_TRICK, ROGUE_WEAPON_TRAINING, ROGUE_ADVANCED_FEAT,
}
enum class FavoredClassBonus { HIT_POINT, SKILL_POINT, OTHER }

@Serializable
enum class CustomSkillCategory { KNOWLEDGE, CRAFT, PROFESSION, LORE, ARTISTRY }

/** A character-owned specialization that becomes a first-class SkillId on the sheet. */
@Serializable
data class CustomSkillDefinition(
    val id: SkillId,
    val category: CustomSkillCategory,
    val specialization: String,
    /** Custom Knowledge subjects can be classified by the GM as adventuring or background. */
    val knowledgeIsBackground: Boolean = false,
    /** Manual class-skill override, primarily for campaign-defined Knowledge subjects. */
    val alwaysClassSkill: Boolean = false,
)

@Serializable
sealed class ChoiceSelection {
    @Serializable
    data class Single(val optionId: String) : ChoiceSelection()

    @Serializable
    data class Multiple(val optionIds: Set<String>) : ChoiceSelection()
}

@Serializable
data class FeatChoice(
    val slot: FeatSlotType,
    val featId: FeatId?,
    /** Option chosen for feats whose definition declares a selection pool. */
    val optionId: String? = null,
)

/**
 * The optional fighter bonus-feat exchange gained at fighter levels 4, 8, 12, 16, and 20.
 * [sourceCharacterLevel] identifies the original fighter bonus-feat slot, so later exchanges can
 * replace an earlier replacement without rewriting character history.
 */
@Serializable
data class FighterFeatExchange(
    val sourceCharacterLevel: Int,
    val replacementFeatId: FeatId? = null,
    val replacementOptionId: String? = null,
)

@Serializable
data class CharacterLevel(
    val level: Int,
    val classId: ClassId,
    val archetypeIds: Set<ArchetypeId> = emptySet(),
    val hitPointsRolled: Int? = null,
    val favoredClassBonus: FavoredClassBonus? = null,
    // Only meaningful when favoredClassBonus == OTHER: which of the race's
    // FavoredClassOption entries (for this level's class) was chosen.
    val favoredClassOptionId: String? = null,
    val abilityIncrease: Ability? = null,
    val featChoices: List<FeatChoice> = emptyList(),
    val fighterFeatExchange: FighterFeatExchange? = null,
    val skillRanks: Map<SkillId, Int> = emptyMap(),
    /** Ranks paid from Pathfinder Unchained's separate two-per-level background pool. */
    val backgroundSkillRanks: Map<SkillId, Int> = emptyMap(),
    val featureChoices: Map<FeatureId, ChoiceSelection> = emptyMap(),
    val spellsSelected: Set<SpellId> = emptySet(),
    // Generalized "pick from a class-feature option pool" choices made at this level - domains,
    // hexes, rogue talents, discoveries, favored enemies, weapon training groups, oracle
    // mysteries/revelations, etc. Keyed by SelectionPoolId; the value maps a chosen option's id
    // to how many times it's been picked (almost always 1; repeatable allocation slots use a
    // separate selection key so acquisition choices remain distinct and validate correctly).
    val selections: Map<SelectionPoolId, Map<String, Int>> = emptyMap(),
)

@Serializable
data class MythicTierChoice(
    val tier: Int,
    val pathId: MythicPathId,
    // Every tier grants one path ability choice, from either that path's own list or the
    // universal path abilities list (Prerequisite/restrictedToPaths on MythicPowerDef already
    // distinguish which; the player's pick is the same single field either way).
    val pathAbilityChoice: FeatureId? = null,
    // Base Mythic Abilities: an ability score increase at 2nd/4th/6th/8th/10th tier, and a
    // mythic (or qualifying non-mythic) bonus feat at 1st/3rd/5th/7th/9th tier.
    val abilityIncrease: Ability? = null,
    val mythicFeatChoice: FeatId? = null,
    /** Option attached to a parameterized mythic feat (school, skill, weapon/group, energy, etc.). */
    val mythicFeatOptionId: String? = null,
    // Some paths grant a one-time signature choice at 1st tier (e.g. Archmage Arcana: pick
    // Arcane Surge, Mage Strike, or Wild Arcana, permanently). Real text for each option lives
    // in RulesDatabase.classFeatures like any other named feature; null for paths/tiers with no
    // such choice.
    val pathArcanaChoice: FeatureId? = null,
)

/**
 * A player-maintained reminder for a mythic DC/caster-level bonus the engine has no modifier
 * target for (e.g. "add your tier to the Will save DC to command undead"). [classId] is
 * optional context for which of the character's classes it's relevant to, not a computed
 * lookup - the sheet just displays [label] next to the computed tier/half-tier number.
 */
@Serializable
data class MythicDcNote(
    val id: String,
    val label: String,
    val classId: ClassId? = null,
    val halfTier: Boolean = false,
)

/**
 * One toggleable buff a character has added to their sheet - either a
 * reference into the curated [EffectDef] library ([effectId] set) or a
 * player-defined one ([effectId] null, [customModifiers] used instead).
 * Adding an entry doesn't turn it on; [active] does, and only active entries
 * feed into `computeCharacterSheet`.
 */
@Serializable
data class ActiveEffectEntry(
    val id: String,
    val effectId: EffectId? = null,
    val customName: String = "",
    val customModifiers: List<StatModifier> = emptyList(),
    val active: Boolean = false,
    // Explicitly selected situational clauses for this effect. ALWAYS never needs storing.
    val enabledConditions: Set<ModifierCondition> = emptySet(),
    // Per-entry values for EffectDef.adjustments; absent keys use the definition's default.
    val adjustments: Map<String, Int> = emptyMap(),
    // Null means the effect is not charge-tracked. Values are persisted for save compatibility.
    val chargesRemaining: Int? = null,
    val chargesMaximum: Int? = null,
    // Optional encounter context shown in the live header and Effects surface.
    val duration: String = "",
    val source: String = "",
)

enum class HandSlot { MAIN, OFF, BOTH }

@Serializable
enum class ArcanistReservoirBoost { NONE, CASTER_LEVEL, SAVE_DC }

/** How an inventory row entered the character's wealth ledger. Null on EquipmentEntry preserves
 * legacy saves whose acquisition cost was never recorded. */
@Serializable
enum class ItemAcquisitionMode { FREE, FULL_PRICE, CRAFTED_HALF_PRICE }

// Exactly one of itemId/magicItemId is set - a mundane ItemDef reference or a standalone
// MagicItemDef reference (a ring, wondrous item, etc. with no mundane base item).
@Serializable
data class EquipmentEntry(
    val itemId: ItemId? = null,
    val quantity: Int = 1,
    val equipped: Boolean = false,
    /** Optional special construction material (for example adamantine or mithral). Stable string
     * ids keep older saves compatible and allow later sourcebooks to extend the catalog. */
    val specialMaterialId: String? = null,
    // Only meaningful for ItemDef.Weapon entries - which hand(s) it's wielded in.
    // Armor/shields/gear/magic items stay on the plain `equipped` flag.
    val handSlot: HandSlot? = null,
    val magicItemId: MagicItemId? = null,
    // Turns a mundane Weapon/Armor entry (itemId set) into a custom magic item not in the
    // curated MagicItemDef library - e.g. a player-made "+2 Flaming Longsword". Only meaningful
    // alongside itemId; ignored for magicItemId entries, which use the curated item's own name/
    // modifiers instead. enhancementBonus adds directly to that weapon's attack/damage rolls or
    // that armor's AC bonus (computeArmorClass/the sheet's per-weapon display) - never to every
    // weapon at once, unlike a StatTarget.ATTACK/DAMAGE effect. customModifiers covers anything
    // else the enchantment grants (e.g. a resistance bonus) and folds into the sheet permanently
    // while equipped, the same way a curated magic item's modifiers do.
    val customMagicName: String = "",
    val enhancementBonus: Int = 0,
    val customModifiers: List<StatModifier> = emptyList(),
    // Curated weapon/armor special abilities (MagicItemCategory.WEAPON_ABILITY/ARMOR_ABILITY,
    // e.g. Flaming, Shadow) attached to this enchanted item - picked from the real Core catalog
    // rather than freehand like customModifiers. Only meaningful alongside itemId, same as the
    // enchantment fields above. Each selected ability's own `modifiers` (e.g. Shadow's Stealth
    // bonus) fold into the sheet while equipped, same as customModifiers; abilities whose effect
    // isn't a flat StatModifier (e.g. Flaming's extra fire damage die) aren't summed into any
    // total - see MagicItemDef.bonusDamageDice for display-only structured text instead.
    val specialAbilityIds: Set<MagicItemId> = emptySet(),
    // Energy Resistance armor abilities require one energy choice per selected ability.
    // Keeping the choice on the item allows two suits of armor to protect against different
    // energies without inventing duplicate catalog records.
    val specialAbilityEnergyTypes: Map<MagicItemId, EnergyType> = emptyMap(),
    // Live-play item context. Null charge values mean the item is not charge-tracked.
    val activation: String = "",
    val chargesRemaining: Int? = null,
    val chargesMaximum: Int? = null,
    // Build-time wealth provenance only. Live Inventory deliberately does not operate this field.
    val acquisitionMode: ItemAcquisitionMode? = null,
    val acquisitionCostGp: Double? = null,
)

/** Persisted coin carried by this actor. Defaults keep existing character saves compatible. */
@Serializable
data class CurrencyPouch(
    val copper: Int = 0,
    val silver: Int = 0,
    val gold: Int = 0,
    val platinum: Int = 0,
)

@Serializable
data class HealthSnapshot(
    val damageTaken: Int = 0,
    val temporaryHitPoints: Int = 0,
    val nonlethalDamage: Int = 0,
    val hitPointAdjustment: Int = 0,
)

@Serializable
data class ActiveConditionMetadata(
    val duration: String = "",
    val source: String = "",
)

@Serializable
enum class ResourceRecovery { DAILY_PREPARATION, NIGHT_REST, MANUAL }

/** Persisted live-play state for a calculated or player-defined limited resource. */
@Serializable
data class TrackedResourceState(
    val current: Int,
    // These fields are populated for custom resources. Calculated resources get their display
    // definition from the rules engine so leveling and ability-score changes cannot stale them.
    val customName: String = "",
    val customMaximum: Int? = null,
    val customRecovery: ResourceRecovery = ResourceRecovery.MANUAL,
    val customRecoveryText: String = "",
)

@Serializable
data class ResourceSnapshot(
    val resourceId: String,
    val previousCurrent: Int,
    /** Optional second pool changed by the same atomic operation (for linked resource transfers). */
    val linkedResourceId: String? = null,
    val linkedPreviousCurrent: Int? = null,
)

@Serializable
data class Character(
    val id: String,
    val name: String,
    // Blank selects the first class's standard token (or the neutral fallback). Stable string ids
    // keep saves independent of Android drawable resource numbers.
    val portraitTokenId: String = "",
    val playerName: String = "",
    val alignment: Alignment,
    val raceId: RaceId,
    // Non-null only when raceId is a synthetic ARG Race Builder race (raceId starts with
    // "custom_"). The built RaceDef itself only lives in the in-memory rules database for the
    // life of the process, so this is what lets CharacterRepository re-derive and re-register it
    // via buildCustomRace() on every app launch.
    val customRaceSelection: RaceBuilderSelection? = null,
    val selectedAlternateTraits: Set<FeatureId> = emptySet(),
    val raceAbilityChoices: List<Ability> = emptyList(),
    val baseAbilityScores: AbilityScores,
    val description: String = "",
    val notes: String = "",
    val selectedTraits: Set<TraitId> = emptySet(),
    val tags: Set<String> = emptySet(),
    val patronDeity: PatronDeity? = null,
    /** Optional Pathfinder Unchained multiclass rule; disabled by default. */
    val fractionalBaseBonuses: Boolean = false,
    /** Pathfinder Unchained Background Skills; persisted so exported builds retain their ruleset. */
    val backgroundSkillsEnabled: Boolean = false,
    val customSkills: List<CustomSkillDefinition> = emptyList(),
    val levels: List<CharacterLevel> = emptyList(),
    val mythicTiers: List<MythicTierChoice> = emptyList(),
    /** Null for ordinary characters; non-null activates the campaign Godling package. */
    val godlingProfile: GodlingProfile? = null,
    // Player-maintained notes for the many Mythic Adventures DC/caster-level bonuses ("add your
    // tier to the Will save DC to command undead") that have no StatTarget to compute into - the
    // app can't apply these automatically, so it tracks the label and lets the player read the
    // computed number off the sheet instead of doing the math by hand at the table.
    val mythicDcNotes: List<MythicDcNote> = emptyList(),
    /** Bonded legendary items from the Legendary Item / Heirloom path abilities. */
    val legendaryItems: List<LegendaryItemBond> = emptyList(),
    /**
     * Mythic spell upgrades this character has learned (via Mythic Spellcasting / Mythic Spell Lore).
     * Cast-as-mythic is limited to ids in this set. Capacity is [maxKnownMythicSpells] in MythicEngine.
     */
    val knownMythicSpellIds: Set<SpellId> = emptySet(),
    val equipment: List<EquipmentEntry> = emptyList(),
    // Only this carried pouch contributes to encumbrance. Stable storage keys in storedCurrency
    // cover bank/chest holdings and owned extradimensional containers without pretending that
    // stored wealth is loose in the adventurer's pack.
    val currency: CurrencyPouch = CurrencyPouch(),
    val storedCurrency: Map<String, CurrencyPouch> = emptyMap(),
    // Damage accumulated against the computed max hit points (CharacterSheet.hitPoints).
    // Current HP = hitPoints - damageTaken; can exceed max HP to represent negative/dying.
    val damageTaken: Int = 0,
    val temporaryHitPoints: Int = 0,
    val nonlethalDamage: Int = 0,
    // Manual live-play adjustment applied after calculated class/race/Mythic hit points.
    val hitPointAdjustment: Int = 0,
    // Newest first; live health changes retain a short persisted undo trail.
    val healthHistory: List<HealthSnapshot> = emptyList(),
    val activeEffects: List<ActiveEffectEntry> = emptyList(),
    // Smite Evil's bonuses scale with paladin level and Charisma and only apply against
    // the smited target, so it's a dedicated toggle rather than an ActiveEffectEntry -
    // see computeCharacterSheet's smiteEvilAttackBonus/damageBonus/acBonus.
    val smiteEvilActive: Boolean = false,
    /**
     * Investigator studied combat vs a single target (move action). Sheet applies
     * insight attack/damage only while this is true; studied strike ends the study.
     */
    val investigatorStudiedCombatActive: Boolean = false,
    /**
     * Secondary physical ability for greater mutagen (+2) or true mutagen (+6).
     * Must differ from the primary chosen by the active mutagen effect id.
     * Grand mutagen does not need this (non-primaries both get +4).
     */
    val alchemistMutagenSecondary: Ability? = null,
    /** Slayer studied-target bonuses active (vs designated targets). */
    val slayerStudiedTargetActive: Boolean = false,
    /**
     * Inquisitor judgment is active for the encounter. Preferred judgment type is still chosen
     * on the build sheet; sheet modifiers apply only while this is true.
     */
    val inquisitorJudgmentActive: Boolean = false,
    /**
     * Cavalier challenge is active vs a designated target. Extra melee damage (= level) and the
     * −2 AC (except vs target) apply only while this is true.
     */
    val cavalierChallengeActive: Boolean = false,
    /**
     * Bardic performance is currently maintained. Preferred performance type is chosen on the
     * build sheet; Inspire Courage sheet mods apply only while this is true and type matches.
     */
    val bardPerformanceActive: Boolean = false,
    // Ordinary Core combat-feat modes. The sheet engine feat-gates these persisted toggles and
    // ignores them under Elephant, whose Risky Strike/Defensive Stance replacements are used.
    val powerAttackActive: Boolean = false,
    val deadlyAimActive: Boolean = false,
    val combatExpertiseActive: Boolean = false,
    /** One-round/move-action rage powers currently asserted on the live Actions surface. */
    val activeRagePowerIds: Set<String> = emptySet(),
    /** Applied to the next Arcanist spell cast; casting spends 1 reservoir point and clears it. */
    val arcanistReservoirBoost: ArcanistReservoirBoost = ArcanistReservoirBoost.NONE,
    // The Elephant in the Room replaces Power Attack/Deadly Aim and Combat Expertise with
    // two BAB-scaled combat options available to every character. These persisted live-play
    // toggles are ignored unless the active RulesDatabase carries that optional ruleset.
    val elephantRiskyStrikeActive: Boolean = false,
    val elephantDefensiveStanceActive: Boolean = false,
    /** Elephant nonlethal mode removes the lethal-weapon attack penalty but prevents crit confirms. */
    val elephantNonlethalAttacksActive: Boolean = false,
    // Standard Pathfinder status conditions (Shaken, Prone, Flat-Footed, etc.) currently
    // affecting this character - see ConditionDef/ConditionFlag for how these feed the sheet.
    val activeConditions: Set<ConditionId> = emptySet(),
    // Optional encounter context for active conditions; kept separate so legacy condition sets
    // remain the authoritative mechanical toggles and old saves deserialize unchanged.
    val activeConditionMetadata: Map<ConditionId, ActiveConditionMetadata> = emptyMap(),
    /**
     * Combat contexts that activate conditional [StatModifier]s from feats/path abilities
     * (e.g. "CMD against trip"). Only non-[ModifierCondition.ALWAYS] modifiers consult this set.
     */
    val enabledModifierContexts: Set<ModifierCondition> = emptySet(),
    // Per-class spellbooks/known spells, preparation, cast expenditure, and manual CL/DC
    // adjustments. Legacy CharacterLevel.spellsSelected is still read for old save files.
    val spellcasting: Map<ClassId, SpellcastingState> = emptyMap(),
    // Permanent acquired/inherited templates stack; only one polymorph/shapechange form can be
    // active at once, matching the polymorph subschool replacement rule.
    val appliedTemplateIds: Set<CreatureTemplateId> = emptySet(),
    val activeTransformation: ActiveTransformation? = null,
    // Blank portfolioId is the legacy representation and resolves to this actor's own id.
    // Linked actors are stored as ordinary full Character records in the same portfolio.
    val portfolioId: String = "",
    val actorRole: ActorRole = ActorRole.PLAYER_CHARACTER,
    val companionState: CompanionState? = null,
    // Newest first and capped by the live-play UI. Defaults preserve every existing save file.
    val rollHistory: List<RollResult> = emptyList(),
    // Resource ids beginning with "custom:" are player-defined; all others are stable engine ids.
    val trackedResources: Map<String, TrackedResourceState> = emptyMap(),
    // Newest first; each use/restore operation can be undone independently of health history.
    val resourceHistory: List<ResourceSnapshot> = emptyList(),
    // Stable ids for the live-play Favorites strip. Action ids use typed prefixes for weapons,
    // skills, saves, maneuvers, resources, and effects; spell ids remain rules-database SpellIds.
    // Defaults preserve existing character files.
    val favoriteActionIds: Set<String> = emptySet(),
    val favoriteSpellIds: Set<SpellId> = emptySet(),
    // Per-page live-play block ordering, edited only from Build mode. Unknown/missing block ids
    // are normalized against LivePlayLayout so newer app versions remain save-compatible.
    val livePlayBlockOrder: Map<String, List<String>> = emptyMap(),
)

package com.grimlore.app.engine

import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.FeatureId
import com.grimlore.app.model.MythicPathId
import com.grimlore.app.model.MythicPowerDef
import com.grimlore.app.model.MythicSpellDef
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.SurgeDie

/** Base Mythic Abilities feature ids (Table 1-1), always-on once the tier threshold is met -
 * same "id resolves to real text via RulesDatabase.classFeatures" pattern as class features. */
private val BASE_MYTHIC_FEATURES_BY_TIER = mapOf(
    1 to listOf("mythic_hard_to_kill", "mythic_power", "mythic_surge"),
    2 to listOf("mythic_amazing_initiative"),
    3 to listOf("mythic_recuperation"),
    5 to listOf("mythic_saving_throws"),
    7 to listOf("mythic_force_of_will"),
    8 to listOf("mythic_unstoppable"),
    9 to listOf("mythic_immortal"),
    10 to listOf("mythic_legendary_hero"),
)

fun computeMythicTier(character: Character): Int = character.mythicTiers.maxOfOrNull { it.tier } ?: 0

/** 3 + double the tier (5 at 1st, 7 at 2nd, ... 23 at 10th); 0 for a non-mythic character. */
fun mythicPowerPointsForTier(tier: Int): Int = if (tier <= 0) 0 else 3 + 2 * tier

/** Universal path ability and mythic feat that each grant +2 uses of mythic power/day. */
const val EXTRA_MYTHIC_POWER_ABILITY_ID = "mythic_universal_extra_mythic_power"
const val EXTRA_MYTHIC_POWER_FEAT_ID = "mythic_extra_mythic_power"

/**
 * How many times Extra Mythic Power has been taken (path ability picks and/or the mythic feat).
 * Each pick grants +2 daily uses; the path ability may be taken up to three times.
 */
fun countExtraMythicPowerPicks(character: Character): Int {
    val pathPicks = character.mythicTiers.count { it.pathAbilityChoice == EXTRA_MYTHIC_POWER_ABILITY_ID }
    val featPicks = character.mythicTiers.count { it.mythicFeatChoice == EXTRA_MYTHIC_POWER_FEAT_ID } +
        character.levels.count { level ->
            level.featChoices.any { it.featId == EXTRA_MYTHIC_POWER_FEAT_ID }
        }
    return pathPicks + featPicks
}

/** Base pool for [tier] plus +2 per Extra Mythic Power pick. */
fun computeMythicPowerPointsMax(character: Character): Int {
    if (character.godlingProfile != null) return GodlingRules.mythicPowerPoints(character)
    val tier = computeMythicTier(character)
    if (tier <= 0) return 0
    return mythicPowerPointsForTier(tier) + countExtraMythicPowerPicks(character) * 2
}

fun mythicSurgeDieForTier(tier: Int): SurgeDie? = when {
    tier <= 0 -> null
    tier < 4 -> SurgeDie.D6
    tier < 7 -> SurgeDie.D8
    tier < 10 -> SurgeDie.D10
    else -> SurgeDie.D12
}

const val HARD_TO_KILL_FEATURE_ID = "mythic_hard_to_kill"
const val RECUPERATION_FEATURE_ID = "mythic_recuperation"

/** True when Hard to Kill is active (always-on at 1st tier+). */
fun hasHardToKill(featureIds: Collection<FeatureId>): Boolean =
    HARD_TO_KILL_FEATURE_ID in featureIds

/** True when Recuperation is active (3rd tier+). */
fun hasRecuperation(featureIds: Collection<FeatureId>): Boolean =
    RECUPERATION_FEATURE_ID in featureIds

/**
 * Absolute magnitude of negative hit points at which the character dies.
 * Core rule: Constitution score. Hard to Kill: double Constitution score.
 */
fun computeDeathThreshold(constitutionScore: Int, hardToKill: Boolean): Int {
    val con = constitutionScore.coerceAtLeast(1)
    return if (hardToKill) con * 2 else con
}

/**
 * Hit-point recovery from an 8-hour rest. With Recuperation (tier 3+), the character is
 * restored to full hit points; otherwise Core natural healing of [characterLevel] HP.
 * Returns the new [damageTaken] value (0 = full HP).
 */
fun nightRestDamageTaken(
    damageTaken: Int,
    characterLevel: Int,
    recuperation: Boolean,
): Int = if (recuperation) {
    0
} else {
    (damageTaken - characterLevel.coerceAtLeast(1)).coerceAtLeast(0)
}

const val LEGENDARY_HERO_FEATURE_ID = "mythic_legendary_hero"

/** True when Legendary Hero is active (10th tier). */
fun hasLegendaryHero(featureIds: Collection<FeatureId>): Boolean =
    LEGENDARY_HERO_FEATURE_ID in featureIds

/**
 * Recuperation's 1-hour rest: heal half max hit points (rounded down). Returns new damageTaken.
 * Costs 1 use of mythic power and restores daily class features (caller handles both).
 */
fun recuperationHourRestDamageTaken(damageTaken: Int, maxHitPoints: Int): Int {
    val heal = (maxHitPoints.coerceAtLeast(1)) / 2
    return (damageTaken - heal).coerceAtLeast(0)
}

/** Mythic power restored by waiting one hour with Legendary Hero (capped by caller at max). */
fun legendaryHeroHourlyPowerGain(featureIds: Collection<FeatureId>): Int =
    if (hasLegendaryHero(featureIds)) 1 else 0

/** Whether a Recuperation hour rest can be started (ability present and ≥1 power remaining). */
fun canUseRecuperationHourRest(
    featureIds: Collection<FeatureId>,
    mythicPowerRemaining: Int,
): Boolean = hasRecuperation(featureIds) && mythicPowerRemaining > 0

fun computeMythicFeatureIds(character: Character, rules: RulesDatabase): List<FeatureId> {
    val tier = computeMythicTier(character)
    if (tier <= 0) return emptyList()
    val base = BASE_MYTHIC_FEATURES_BY_TIER.filterKeys { it <= tier }.values.flatten()
    val pathId = character.mythicTiers.firstOrNull()?.pathId
    val pathDef = pathId?.let { rules.mythicPaths[it] }
    val pathFixed = pathDef?.tierFeaturesByTier?.filterKeys { it <= tier }?.values.orEmpty().flatten()
    val chosen = character.mythicTiers.mapNotNull { it.pathAbilityChoice }
    val arcana = character.mythicTiers.mapNotNull { it.pathArcanaChoice }
    return base + pathFixed + chosen + arcana
}

fun computeMythicBonusHitPoints(character: Character, rules: RulesDatabase): Int {
    val tier = computeMythicTier(character)
    if (tier <= 0) return 0
    val pathId = character.mythicTiers.firstOrNull()?.pathId ?: return 0
    val pathDef = rules.mythicPaths[pathId] ?: return 0
    return tier * pathDef.bonusHitPointsPerTier
}

/** Odd tiers (1/3/5/7/9) grant a mythic (or qualifying) bonus feat. */
fun mythicTierGrantsFeat(tier: Int): Boolean = tier in setOf(1, 3, 5, 7, 9)

/** Even tiers (2/4/6/8/10) grant an ability score increase. */
fun mythicTierGrantsAbilityIncrease(tier: Int): Boolean = tier in setOf(2, 4, 6, 8, 10)

/**
 * 1st-tier signature choices (Archmage Arcana, Champion's Strike, Bound Pact, etc.).
 * Capstones and other automatic path features live on [MythicPathDef.tierFeaturesByTier] instead.
 */
private val SIGNATURE_FEATURE_PREFIXES: Map<String, String> = mapOf(
    "archmage" to "archmage_arcana_",
    "champion" to "champion_strike_",
    "guardian" to "guardian_call_",
    "hierophant" to "hierophant_surge_",
    "marshal" to "marshal_order_",
    "trickster" to "trickster_attack_",
    "bound" to "bound_pact_",
    "mystic" to "mystic_secret_",
    "reluctant_hero" to "reluctant_heroics_",
    "genius" to "genius_idea_",
    "living_saint" to "living_saint_fate_",
    "stranger" to "stranger_maneuver_",
)

fun signatureChoicesForPath(pathId: MythicPathId, rules: RulesDatabase): List<ClassFeatureDef> {
    val prefix = SIGNATURE_FEATURE_PREFIXES[pathId] ?: return emptyList()
    return rules.classFeatures.values
        .filter { it.id.startsWith(prefix) }
        .sortedBy { it.name }
}

/** Path ability ids that grant a legendary item bond (Legendary Item + Heirloom variants). */
val LEGENDARY_ITEM_PATH_ABILITY_IDS: Set<FeatureId> = setOf(
    "mythic_universal_legendary_item",
    "mythic_codex_bound_heirloom",
    "mythic_codex_mystic_heirloom_mystic",
    "mythic_codex_reluctant_hero_heirloom_reluctant",
    "mythic_hh_stranger_heirloom",
)

/**
 * Path abilities that may be selected more than once. Value is the maximum number of times
 * the id may appear across tiers.
 */
private val MULTI_TAKE_PATH_ABILITY_MAX: Map<FeatureId, Int> = mapOf(
    "mythic_universal_legendary_item" to 3,
    "mythic_universal_extra_mythic_power" to 3,
    "mythic_universal_extra_mythic_feat" to 5,
) + LEGENDARY_ITEM_PATH_ABILITY_IDS.filter { it != "mythic_universal_legendary_item" }
    .associateWith { 3 }

private fun pathAbilityTakeMax(powerId: FeatureId): Int =
    MULTI_TAKE_PATH_ABILITY_MAX[powerId] ?: 1

private fun isLegendaryItemPathAbility(powerId: FeatureId): Boolean =
    powerId in LEGENDARY_ITEM_PATH_ABILITY_IDS

/**
 * Path abilities legal for [pathId] at [tier]: path-restricted or universal, meeting the
 * ability's minimum mythic tier. Multi-take abilities remain available until their max is
 * reached (see [alreadyChosenCounts]). [currentChoice] always still appears.
 */
fun availableMythicPathAbilities(
    pathId: MythicPathId,
    tier: Int,
    rules: RulesDatabase,
    alreadyChosen: Set<FeatureId> = emptySet(),
    currentChoice: FeatureId? = null,
    alreadyChosenCounts: Map<FeatureId, Int> = alreadyChosen.associateWith { 1 },
): List<MythicPowerDef> {
    return rules.mythicPowers.values
        .filter { power ->
            val pathOk = power.restrictedToPaths.isEmpty() || pathId in power.restrictedToPaths
            if (!pathOk) return@filter false
            val minTier = power.prerequisites
                .filterIsInstance<Prerequisite.HasMythicTier>()
                .maxOfOrNull { it.tier } ?: 1
            if (tier < minTier) return@filter false
            // Legendary Item / Heirloom: 2nd take needs 3rd tier, 3rd take needs 6th tier.
            if (isLegendaryItemPathAbility(power.id)) {
                val priorTakes = alreadyChosenCounts[power.id] ?: 0
                val nextTakeNumber = if (power.id == currentChoice) {
                    priorTakes.coerceAtLeast(1)
                } else {
                    priorTakes + 1
                }
                val requiredTier = when {
                    nextTakeNumber <= 1 -> 1
                    nextTakeNumber == 2 -> 3
                    else -> 6
                }
                if (tier < requiredTier && power.id != currentChoice) return@filter false
            }
            if (power.id == currentChoice) return@filter true
            val taken = alreadyChosenCounts[power.id] ?: 0
            taken < pathAbilityTakeMax(power.id)
        }
        .sortedBy { it.name }
}

// --- Legendary items -----------------------------------------------------------

/** How many times Legendary Item / Heirloom path abilities have been taken. */
fun countLegendaryItemPathPicks(character: Character): Int =
    character.mythicTiers.count { it.pathAbilityChoice in LEGENDARY_ITEM_PATH_ABILITY_IDS }

/**
 * Non-automatic legendary ability slots: min(tier, cap) where cap is 3 / 6 / 10 by number of
 * Legendary Item path picks (0 → no slots).
 */
fun maxLegendaryAbilitySlots(character: Character): Int {
    val picks = countLegendaryItemPathPicks(character)
    if (picks <= 0) return 0
    val tier = computeMythicTier(character)
    val cap = when {
        picks >= 3 -> 10
        picks >= 2 -> 6
        else -> 3
    }
    return minOf(tier, cap)
}

/** Daily legendary power uses: 2 + half tier (minimum 2) when the character has a bond. */
fun legendaryPowerPointsForTier(tier: Int): Int =
    if (tier <= 0) 0 else 2 + tier / 2

// --- P3 multi-item pools / Resonant Regalia / narrative abilities -----------------

const val LEGENDARY_RESONANT_REGALIA_ID = "mythic_minis_legendary_resonant_regalia"
const val LEGENDARY_FLEXIBLE_ID = "legendary_flexible"
const val LEGENDARY_REJUVENATING_ID = "legendary_rejuvenating"
const val LEGENDARY_EVERLASTING_ID = "legendary_everlasting"
const val LEGENDARY_ETERNAL_BOND_ID = "legendary_eternal_bond"
const val LEGENDARY_SOUL_SAFE_ID = "mythic_minis_legendary_soul_safe"
const val LEGENDARY_INTELLIGENT_ID = "legendary_intelligent"
const val LEGENDARY_MIGHTY_SERVANT_ID = "mythic_minis_legendary_mighty_servant"
const val LEGENDARY_SOUL_DRINKER_ID = "mythic_minis_legendary_soul_drinker"

/** Abilities that require the bond's [LegendaryItemBond.isArtifact] flag. */
val ARTIFACT_GATED_LEGENDARY_ABILITY_IDS: Set<FeatureId> = setOf(
    LEGENDARY_MIGHTY_SERVANT_ID,
    LEGENDARY_SOUL_DRINKER_ID,
    LEGENDARY_SOUL_SAFE_ID,
)

/** Shared resonant pool id when 2+ Resonant Regalia items are active. */
const val LEGENDARY_POWER_RESONANT_RESOURCE_ID = "legendary_power:resonant"

fun legendaryPowerResourceId(bondId: String): String = "legendary_power:$bondId"

fun isLegendaryPowerResourceId(id: String): Boolean =
    id == "legendary_power" || id.startsWith("legendary_power:")

/** Per-bond ability slot budget (same formula as legacy character-wide max). */
fun maxLegendaryAbilitySlotsPerBond(character: Character): Int = maxLegendaryAbilitySlots(character)

/** True when this bond has Resonant Regalia and is currently usable. */
fun isResonantRegaliaActive(character: Character, bond: com.grimlore.app.model.LegendaryItemBond): Boolean =
    LEGENDARY_RESONANT_REGALIA_ID in bond.abilityIds && isLegendaryBondUsable(character, bond)

/** Usable bonds that participate in a Resonant Regalia set (need 2+ to activate sharing). */
fun resonantRegaliaSet(character: Character): List<com.grimlore.app.model.LegendaryItemBond> {
    val candidates = character.legendaryItems.filter { isResonantRegaliaActive(character, it) }
    return if (candidates.size >= 2) candidates else emptyList()
}

/**
 * Resource id used to spend legendary power for [bond].
 * Resonant set (2+ active) shares [LEGENDARY_POWER_RESONANT_RESOURCE_ID].
 */
fun legendaryPowerResourceIdForBond(
    character: Character,
    bond: com.grimlore.app.model.LegendaryItemBond,
): String {
    val resonant = resonantRegaliaSet(character)
    return if (resonant.any { it.id == bond.id }) {
        LEGENDARY_POWER_RESONANT_RESOURCE_ID
    } else {
        legendaryPowerResourceId(bond.id)
    }
}

/**
 * Max legendary power for a single bond (or shared resonant pool contribution rules).
 * Base 2+tier/2; Everlasting adds +1 per two mythic tiers (min +1) as extra daily uses.
 * Resonant shared pool: base + number of active resonant items.
 */
fun legendaryPowerMaxForBond(character: Character, bond: com.grimlore.app.model.LegendaryItemBond): Int {
    val tier = computeMythicTier(character)
    if (tier <= 0) return 0
    var max = legendaryPowerPointsForTier(tier)
    if (LEGENDARY_EVERLASTING_ID in bond.abilityIds) {
        max += (tier / 2).coerceAtLeast(1)
    }
    return max
}

/** Max for the shared resonant pool when active. */
fun legendaryPowerMaxResonant(character: Character): Int {
    val set = resonantRegaliaSet(character)
    if (set.isEmpty()) return 0
    val tier = computeMythicTier(character)
    if (tier <= 0) return 0
    // Shared pool: base uses + 1 per item in the set while worn together.
    val base = legendaryPowerPointsForTier(tier)
    val everlastingExtra = set.maxOf { bond ->
        if (LEGENDARY_EVERLASTING_ID in bond.abilityIds) (tier / 2).coerceAtLeast(1) else 0
    }
    return base + set.size + everlastingExtra
}

/**
 * Total legendary power across all pools (for sheet summary).
 * Resonant set counted once; other bonds individually.
 */
fun computeLegendaryPowerPointsMax(character: Character): Int {
    if (character.legendaryItems.isEmpty() && countLegendaryItemPathPicks(character) <= 0) return 0
    if (computeMythicTier(character) <= 0 || countLegendaryItemPathPicks(character) <= 0) return 0
    if (character.legendaryItems.isEmpty()) {
        // Path picks without configured bonds: show base pool as planning hint.
        return legendaryPowerPointsForTier(computeMythicTier(character))
    }
    val resonant = resonantRegaliaSet(character).map { it.id }.toSet()
    var total = 0
    if (resonant.isNotEmpty()) {
        total += legendaryPowerMaxResonant(character)
    }
    for (bond in character.legendaryItems) {
        if (bond.id in resonant) continue
        total += legendaryPowerMaxForBond(character, bond)
    }
    return total
}

/**
 * Definitions of all legendary power resource pools for tracking.
 * Each entry: resourceId, display name, maximum.
 */
fun legendaryPowerPoolDefinitions(
    character: Character,
): List<Triple<String, String, Int>> {
    if (character.legendaryItems.isEmpty()) {
        if (countLegendaryItemPathPicks(character) > 0 && computeMythicTier(character) > 0) {
            return listOf(
                Triple(
                    "legendary_power",
                    "Legendary Power",
                    legendaryPowerPointsForTier(computeMythicTier(character)),
                ),
            )
        }
        return emptyList()
    }
    val resonant = resonantRegaliaSet(character)
    val resonantIds = resonant.map { it.id }.toSet()
    val out = ArrayList<Triple<String, String, Int>>()
    if (resonant.isNotEmpty()) {
        val names = resonant.joinToString(" + ") { it.name }
        out += Triple(
            LEGENDARY_POWER_RESONANT_RESOURCE_ID,
            "Legendary Power (Resonant: $names)",
            legendaryPowerMaxResonant(character),
        )
    }
    for (bond in character.legendaryItems) {
        if (bond.id in resonantIds) continue
        out += Triple(
            legendaryPowerResourceId(bond.id),
            "Legendary Power (${bond.name})",
            legendaryPowerMaxForBond(character, bond),
        )
    }
    return out
}

/** Sum of remaining legendary power across pools (legacy `legendary_power` included for migration). */
fun totalLegendaryPowerRemaining(
    character: Character,
    tracked: List<TrackedResource>,
): Int {
    val byId = tracked.associate { it.definition.id to it.current }
    var total = byId["legendary_power"] ?: 0
    for ((id, _, _) in legendaryPowerPoolDefinitions(character)) {
        if (id == "legendary_power") continue
        total += byId[id] ?: 0
    }
    return total
}

/**
 * Remaining power for spending on [bond] (resonant shared or per-bond).
 * Falls back to legacy `legendary_power` if per-bond keys are empty.
 */
fun legendaryPowerRemainingForBond(
    character: Character,
    bond: com.grimlore.app.model.LegendaryItemBond,
    tracked: List<TrackedResource>,
): Int {
    val byId = tracked.associate { it.definition.id to it.current }
    val id = legendaryPowerResourceIdForBond(character, bond)
    val specific = byId[id]
    if (specific != null) return specific
    return byId["legendary_power"] ?: 0
}

/** Best bond to pay Mythic Bond / generic legendary costs: prefer Mythic Bond + most remaining. */
fun preferredLegendarySpendBond(
    character: Character,
    tracked: List<TrackedResource>,
    requireMythicBond: Boolean = false,
): com.grimlore.app.model.LegendaryItemBond? {
    return character.legendaryItems
        .filter { isLegendaryBondUsable(character, it) }
        .filter { !requireMythicBond || LEGENDARY_MYTHIC_BOND_ABILITY_ID in it.abilityIds }
        .maxByOrNull { legendaryPowerRemainingForBond(character, it, tracked) }
}

/** Intelligent item Ego score: 5 + twice mythic tier. */
fun legendaryIntelligentEgo(character: Character): Int {
    val tier = computeMythicTier(character)
    if (tier <= 0) return 0
    return 5 + 2 * tier
}

/** Rejuvenating heal amount: tier × character level. */
fun legendaryRejuvenatingHealAmount(character: Character): Int {
    val tier = computeMythicTier(character)
    val level = character.levels.size.coerceAtLeast(1)
    return tier * level
}

fun hasLegendaryAbility(bond: com.grimlore.app.model.LegendaryItemBond, abilityId: FeatureId): Boolean =
    abilityId in bond.abilityIds

fun hasLegendaryItemAccess(character: Character): Boolean =
    countLegendaryItemPathPicks(character) > 0

/**
 * Pickable (non-automatic) legendary abilities legal at [tier].
 * [alreadyPickedCounts] supports stackable picks (e.g. Powerful) via multi-take.
 * [bondIsArtifact] gates artifact-required abilities.
 */
fun availableLegendaryItemAbilities(
    rules: RulesDatabase,
    tier: Int,
    alreadyPicked: Set<FeatureId> = emptySet(),
    currentChoice: FeatureId? = null,
    alreadyPickedCounts: Map<FeatureId, Int> = alreadyPicked.associateWith { 1 },
    maxPowerfulStacks: Int = 5,
    bondIsArtifact: Boolean = false,
): List<com.grimlore.app.model.LegendaryItemAbilityDef> =
    rules.legendaryItemAbilities.values
        .filter { ability ->
            if (ability.automatic) return@filter false
            if (tier < ability.minTier) return@filter false
            if (ability.id in ARTIFACT_GATED_LEGENDARY_ABILITY_IDS && !bondIsArtifact) {
                return@filter false
            }
            if (ability.id == currentChoice) return@filter true
            val taken = alreadyPickedCounts[ability.id] ?: 0
            if (ability.id in STACKABLE_LEGENDARY_ABILITY_IDS) {
                taken < maxPowerfulStacks
            } else {
                ability.id !in alreadyPicked
            }
        }
        .sortedBy { it.name }

fun automaticLegendaryItemAbilities(rules: RulesDatabase): List<com.grimlore.app.model.LegendaryItemAbilityDef> =
    rules.legendaryItemAbilities.values.filter { it.automatic }.sortedBy { it.name }

/** Universal path ability: learn and cast mythic upgrades of spells you already know. */
const val MYTHIC_SPELLCASTING_POWER_ID = "mythic_universal_mythic_spellcasting"

/**
 * Whether this character can learn/cast mythic spell upgrades at all: Mythic Spellcasting path
 * ability and/or Mythic Spell Lore (mythic). Individual spells must still be in
 * [Character.knownMythicSpellIds].
 */
fun canCastMythicSpells(character: Character, rules: RulesDatabase): Boolean {
    if (computeMythicTier(character) <= 0) return false
    return countMythicSpellLearningBatches(character, rules) > 0
}

/** How many times Mythic Spellcasting path ability was taken. */
fun countMythicSpellcastingPicks(character: Character): Int =
    character.mythicTiers.count { it.pathAbilityChoice == MYTHIC_SPELLCASTING_POWER_ID }

/** Mythic Spell Lore (mythic) and similar lore feats that grant learned mythic spells. */
fun countMythicSpellLorePicks(character: Character): Int {
    val featIds = effectiveFeatChoices(character).mapNotNull { it.featId } +
        character.mythicTiers.mapNotNull { it.mythicFeatChoice }
    return featIds.count { id ->
        id == "mythic_mythic_spell_lore" ||
            id.contains("mythic_spell_lore") ||
            (id.endsWith("spell_lore") && id.contains("mythic"))
    }
}

/**
 * Learning "batches": each Mythic Spellcasting take or Spell Lore feat grants a pool of size
 * equal to current mythic tier (book: learn a number equal to your tier per take).
 */
fun countMythicSpellLearningBatches(character: Character, rules: RulesDatabase): Int {
    val batches = countMythicSpellcastingPicks(character) + countMythicSpellLorePicks(character)
    if (batches > 0) return batches
    // Legacy: path feature id present without counting (shouldn't happen) — still check features.
    val mythicFeatures = computeMythicFeatureIds(character, rules).toSet()
    return if (MYTHIC_SPELLCASTING_POWER_ID in mythicFeatures) 1 else 0
}

/** Maximum mythic spell upgrades the character may know: tier × learning batches. */
fun maxKnownMythicSpells(character: Character, rules: RulesDatabase): Int {
    val tier = computeMythicTier(character)
    if (tier <= 0) return 0
    val batches = countMythicSpellLearningBatches(character, rules)
    return tier * batches
}

fun knownMythicSpellCount(character: Character): Int = character.knownMythicSpellIds.size

fun canLearnMoreMythicSpells(character: Character, rules: RulesDatabase): Boolean =
    knownMythicSpellCount(character) < maxKnownMythicSpells(character, rules)

fun hasLearnedMythicSpell(character: Character, spellId: String): Boolean =
    spellId in character.knownMythicSpellIds

/**
 * Whether [spellId] can be added to the known mythic list: character can learn mythic spells,
 * an upgrade exists, slots remain (or already known), and the non-mythic spell is on the sheet
 * is left to the UI (known/prepared).
 */
fun canToggleMythicSpellKnown(
    character: Character,
    rules: RulesDatabase,
    spellId: String,
): Boolean {
    if (!canCastMythicSpells(character, rules)) return false
    if (mythicSpellUpgrade(spellId, rules) == null) return false
    if (hasLearnedMythicSpell(character, spellId)) return true
    return canLearnMoreMythicSpells(character, rules)
}

fun mythicSpellUpgrade(spellId: String, rules: RulesDatabase): MythicSpellDef? =
    rules.mythicSpells[spellId]

/**
 * Whether [spellId] can be cast as mythic right now: learned, upgrade exists, power remaining.
 */
fun canCastSpellAsMythic(
    character: Character,
    rules: RulesDatabase,
    spellId: String,
    mythicPowerRemaining: Int,
    powerCost: Int = 1,
): Boolean {
    if (powerCost <= 0 || mythicPowerRemaining < powerCost) return false
    if (!canCastMythicSpells(character, rules)) return false
    if (!hasLearnedMythicSpell(character, spellId)) return false
    return mythicSpellUpgrade(spellId, rules) != null
}

const val AMAZING_INITIATIVE_FEATURE_ID = "mythic_amazing_initiative"

fun hasAmazingInitiative(featureIds: Collection<FeatureId>): Boolean =
    AMAZING_INITIATIVE_FEATURE_ID in featureIds

/** Notice text after spending power for Amazing Initiative's extra standard action. */
fun formatAmazingInitiativeActionNotice(tier: Int): String =
    "Amazing Initiative — Extra Standard Action\n\n" +
        "As a free action on your turn, you expend one use of mythic power to take an additional " +
        "standard action during that turn. This additional standard action can't be used to cast " +
        "a spell. You can't gain an extra action in this way more than once per round.\n\n" +
        "(Your mythic tier is $tier.)"

/**
 * Generic player-facing notice after spending mythic power on a named ability (path powers,
 * Display of X, etc.).
 */
fun formatMythicPowerSpendNotice(abilityName: String, description: String, cost: Int = 1): String =
    buildString {
        append(abilityName)
        if (cost != 1) append(" (−$cost mythic power)") else append(" (−1 mythic power)")
        append("\n\n")
        append(description)
    }

/**
 * Whether Legendary Surge can apply given remaining power.
 * Prefer [isLegendarySurgeEligibleForRoll] for roll-context gating (P2).
 */
fun canUseLegendarySurge(character: Character, rules: RulesDatabase, legendaryPowerRemaining: Int): Boolean {
    if (legendaryPowerRemaining <= 0) return false
    if (character.legendaryItems.isEmpty()) return false
    if (countLegendaryItemPathPicks(character) <= 0) return false
    // Legendary Surge is automatic on every bonded item.
    if (!rules.legendaryItemAbilities.values.any { it.automatic && it.id.contains("surge") }) return false
    // At least one bond must be usable (worn/wielded or unlinked).
    return character.legendaryItems.any { isLegendaryBondUsable(character, it) }
}

/** Combined eligibility: power remaining + item-purpose roll context. */
fun canUseLegendarySurgeOnRoll(
    character: Character,
    rules: RulesDatabase,
    legendaryPowerRemaining: Int,
    result: com.grimlore.app.model.RollResult,
): Boolean = canUseLegendarySurge(character, rules, legendaryPowerRemaining) &&
    isLegendarySurgeEligibleForRoll(character, rules, result)

/** Ability id for Mythic Bond (spend legendary power in place of mythic power). */
const val LEGENDARY_MYTHIC_BOND_ABILITY_ID = "legendary_mythic_bond"
const val LEGENDARY_POWERFUL_ABILITY_ID = "legendary_powerful"
const val LEGENDARY_FORTIFICATION_ABILITY_ID = "legendary_fortification"
const val LEGENDARY_RETURNING_ABILITY_ID = "legendary_returning"

/** Abilities that may be taken more than once on one bond (stack). */
val STACKABLE_LEGENDARY_ABILITY_IDS: Set<FeatureId> = setOf(LEGENDARY_POWERFUL_ABILITY_ID)

/** True when any bonded item has the Mythic Bond legendary ability. */
fun hasMythicBond(character: Character): Boolean =
    character.legendaryItems.any { LEGENDARY_MYTHIC_BOND_ABILITY_ID in it.abilityIds }

/** How many times [abilityId] appears on [bond]. */
fun countAbilityOnBond(bond: com.grimlore.app.model.LegendaryItemBond, abilityId: FeatureId): Int =
    bond.abilityIds.count { it == abilityId }

/**
 * Whether the character currently has the bonded item available (worn/wielded).
 * Unlinked bonds (no equipmentIndex) are always treated as available.
 */
fun isLegendaryBondUsable(character: Character, bond: com.grimlore.app.model.LegendaryItemBond): Boolean {
    val idx = bond.equipmentIndex ?: return true
    val entry = character.equipment.getOrNull(idx) ?: return false
    return entry.equipped
}

/** Linked equipment entry for a bond, if any. */
fun bondEquipment(
    character: Character,
    bond: com.grimlore.app.model.LegendaryItemBond,
): com.grimlore.app.model.EquipmentEntry? =
    bond.equipmentIndex?.let { character.equipment.getOrNull(it) }

fun isWeaponEquipment(entry: com.grimlore.app.model.EquipmentEntry?, rules: RulesDatabase): Boolean =
    entry?.itemId?.let { rules.items[it] } is com.grimlore.app.model.ItemDef.Weapon

fun isArmorOrShieldEquipment(entry: com.grimlore.app.model.EquipmentEntry?, rules: RulesDatabase): Boolean =
    entry?.itemId?.let { rules.items[it] } is com.grimlore.app.model.ItemDef.Armor

/** Display name for linked gear, or bond name. */
fun legendaryBondDisplayName(
    character: Character,
    bond: com.grimlore.app.model.LegendaryItemBond,
    rules: RulesDatabase,
): String {
    val entry = bondEquipment(character, bond) ?: return bond.name
    if (entry.customMagicName.isNotBlank()) return entry.customMagicName
    entry.itemId?.let { id -> rules.items[id]?.name?.let { return it } }
    entry.magicItemId?.let { id -> rules.magicItems[id]?.name?.let { return it } }
    return bond.name
}

/** +1 enhancement per Powerful pick on a bond linked to this equipment index (cap total enh at +6). */
fun legendaryPowerfulBonus(character: Character, equipmentIndex: Int): Int {
    var bonus = 0
    for (bond in character.legendaryItems) {
        if (bond.equipmentIndex != equipmentIndex) continue
        bonus += countAbilityOnBond(bond, LEGENDARY_POWERFUL_ABILITY_ID)
    }
    return bonus
}

/**
 * Effective enhancement for an equipment row: base enhancement + Powerful stacks, max +6.
 */
fun effectiveEquipmentEnhancement(
    character: Character,
    equipmentIndex: Int,
    baseEnhancement: Int,
): Int = (baseEnhancement + legendaryPowerfulBonus(character, equipmentIndex)).coerceAtMost(6)

/** Light fortification (25%) if Fortification is on a bond linked to this gear. */
fun legendaryFortificationChance(character: Character, equipmentIndex: Int): Int {
    for (bond in character.legendaryItems) {
        if (bond.equipmentIndex != equipmentIndex) continue
        if (LEGENDARY_FORTIFICATION_ABILITY_ID in bond.abilityIds) return 25
    }
    return 0
}

fun legendaryHasReturning(character: Character, equipmentIndex: Int): Boolean =
    character.legendaryItems.any {
        it.equipmentIndex == equipmentIndex && LEGENDARY_RETURNING_ABILITY_ID in it.abilityIds
    }

/**
 * Legendary Surge eligibility for a completed roll (P2: item purpose context).
 * - ATTACK: usable weapon bond whose name matches the roll title (or any usable weapon bond if unlinked)
 * - SAVING_THROW: usable armor/shield bond
 * - Unlinked bonds: ATTACK or SAVING_THROW only (not skills/initiative)
 */
fun isLegendarySurgeEligibleForRoll(
    character: Character,
    rules: RulesDatabase,
    result: com.grimlore.app.model.RollResult,
): Boolean {
    if (!isSurgeEligible(result)) return false
    if (character.legendaryItems.isEmpty()) return false
    if (countLegendaryItemPathPicks(character) <= 0) return false
    val source = result.request.source
    val title = result.request.title.lowercase()
    return character.legendaryItems.any { bond ->
        if (!isLegendaryBondUsable(character, bond)) return@any false
        val entry = bondEquipment(character, bond)
        when (source) {
            com.grimlore.app.model.RollSource.ATTACK -> {
                when {
                    entry == null -> true // unlinked: allow attack surges
                    isWeaponEquipment(entry, rules) -> {
                        val name = legendaryBondDisplayName(character, bond, rules).lowercase()
                        title.contains(name) || name.split(' ').any { it.length > 3 && it in title }
                    }
                    else -> false
                }
            }
            com.grimlore.app.model.RollSource.SAVING_THROW -> {
                entry == null || isArmorOrShieldEquipment(entry, rules)
            }
            else -> false
        }
    }
}

/**
 * Whether a legendary-item ability is a player spend (expend legendary power) rather than a
 * passive/automatic effect. Automatic base abilities (Legendary Power / Surge) are excluded —
 * Surge is handled on the roll banner.
 */
fun isLegendaryAbilityPowerSpend(ability: com.grimlore.app.model.LegendaryItemAbilityDef): Boolean {
    if (ability.automatic) return false
    // Mythic Bond enables paying other costs with LP; it is not itself a spend button.
    if (ability.id == LEGENDARY_MYTHIC_BOND_ABILITY_ID) return false
    val d = ability.description.lowercase()
    // "expend … legendary power" / "expend uses of this item's legendary power"
    if ("expend" !in d) return false
    return "legendary power" in d || "legendary powers" in d
}

/** Parse spend cost from ability text; defaults to 1 when expend is present. */
fun legendaryAbilitySpendCost(ability: com.grimlore.app.model.LegendaryItemAbilityDef): Int {
    val d = ability.description.lowercase()
    return when {
        "two uses" in d || "2 uses" in d || "expend two" in d -> 2
        else -> 1
    }
}

/**
 * Bonded pickable abilities that cost legendary power, for live Spend buttons.
 * Each entry is (bondId, bondName, ability).
 */
fun spendableLegendaryAbilityEntries(
    character: Character,
    rules: RulesDatabase,
): List<Triple<String, String, com.grimlore.app.model.LegendaryItemAbilityDef>> {
    val out = ArrayList<Triple<String, String, com.grimlore.app.model.LegendaryItemAbilityDef>>()
    for (bond in character.legendaryItems) {
        for (abilityId in bond.abilityIds) {
            val ability = rules.legendaryItemAbilities[abilityId] ?: continue
            if (isLegendaryAbilityPowerSpend(ability)) {
                out += Triple(bond.id, bond.name, ability)
            }
        }
    }
    return out
}

/** Notice after spending legendary power on a bonded ability. */
fun formatLegendaryPowerSpendNotice(
    itemName: String,
    abilityName: String,
    description: String,
    cost: Int = 1,
): String = buildString {
    append(itemName)
    append(" — ")
    append(abilityName)
    if (cost != 1) append(" (−$cost legendary power)") else append(" (−1 legendary power)")
    append("\n\n")
    append(description)
}

/** Basic mythic cast costs 1 use; augmented versions often cost 2+ (caller supplies). */
fun mythicCastPowerCost(augmented: Boolean): Int = if (augmented) 2 else 1

/**
 * Player-facing notice after a mythic cast: upgrade text plus optional augmented line when
 * the character's tier qualifies.
 */
fun formatMythicCastNotice(
    spellName: String,
    upgrade: MythicSpellDef,
    characterTier: Int,
    augmented: Boolean,
): String = buildString {
    append("Mythic $spellName")
    if (augmented) append(" (Augmented)")
    append("\n\n")
    append(upgrade.mythicEffect)
    val aug = upgrade.augmentedEffect
    if (aug != null) {
        val minTier = upgrade.augmentedMinTier
        if (augmented && (minTier == null || characterTier >= minTier)) {
            append("\n\nAugmented")
            if (minTier != null) append(" (${minTier}${tierOrdinal(minTier)})")
            append(": ")
            append(aug)
        } else if (!augmented) {
            append("\n\n(Augmented version available")
            if (minTier != null) append(" at ${minTier}${tierOrdinal(minTier)} tier")
            append(" — costs extra mythic power.)")
        }
    }
}

private fun tierOrdinal(n: Int): String = when (n) {
    1 -> "st"
    2 -> "nd"
    3 -> "rd"
    else -> "th"
}

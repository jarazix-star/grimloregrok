package com.grimlore.app.engine

import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterSheet
import com.grimlore.app.model.FeatId
import com.grimlore.app.model.FeatType
import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef
import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.SkillId
import com.grimlore.app.model.SpellId
import com.grimlore.app.content.WizardArcaneDiscoveries
import kotlin.math.ceil
import kotlin.math.max

data class MagicArmsArmorPrice(
    val effectiveBonus: Int,
    val magicBasePriceGp: Double,
    val mundaneMasterworkItemCostGp: Double,
    val marketPriceGp: Double,
    val craftingCostGp: Double,
    val casterLevel: Int,
    val prerequisites: String,
    val validationMessages: List<String>,
) {
    val isValid: Boolean get() = validationMessages.isEmpty()
}

data class ItemCraftingPlan(
    val marketPriceGp: Double,
    val materialCostGp: Double,
    val baseDc: Int,
    val checkDc: Int,
    val normalWorkDays: Int,
    val acceleratedWorkDays: Int,
    val acceleratedDc: Int,
    val requiredFeatIds: Set<FeatId>,
    val missingRequiredFeatIds: Set<FeatId>,
    val missingBypassableRequirements: List<String>,
    val missingHardRequirements: List<String>,
    val manualRequirements: List<String>,
    val recommendedSkillId: SkillId,
    val recommendedSkillBonus: Int,
    val isMythicItem: Boolean = false,
    val mythicCreationFeatId: FeatId? = null,
    val mythicNormalWorkDays: Int = normalWorkDays,
    val mythicAcceleratedWorkDays: Int = acceleratedWorkDays,
    val mythicPowerUsesNormal: Int = 0,
    val mythicPowerUsesAccelerated: Int = 0,
    val mythicSpecialBenefits: List<String> = emptyList(),
    val arcaneBuilderApplied: Boolean = false,
) {
    val canCraft: Boolean
        get() = requiredFeatIds.isNotEmpty() && missingRequiredFeatIds.isEmpty() && missingHardRequirements.isEmpty()
}

/** Legendary Games' Mythic Craft Construct adjustments. Constructs are actors rather than
 * inventory rows in Grimlore, so this calculator is shared-engine infrastructure for the future
 * construct builder instead of pretending a construct is carried equipment. */
data class MythicConstructCraftingPlan(
    val adjustedPriceGp: Double,
    val adjustedDc: Int,
    val dailyProgressGp: Double,
    val workDays: Int,
    val craftingCheckBonus: Int,
    val mythicPowerPerDay: Int,
    val totalMythicPowerUses: Int,
)

private val categoryCreationFeat = mapOf(
    MagicItemCategory.ARMOR_ABILITY to "craft_magic_arms_and_armor",
    MagicItemCategory.WEAPON_ABILITY to "craft_magic_arms_and_armor",
    MagicItemCategory.POTION to "brew_potion",
    MagicItemCategory.RING to "forge_ring",
    MagicItemCategory.ROD to "craft_rod",
    MagicItemCategory.SCROLL to "scribe_scroll",
    MagicItemCategory.STAFF to "craft_staff",
    MagicItemCategory.WAND to "craft_wand",
    MagicItemCategory.WONDROUS to "craft_wondrous_item",
)

fun requiredItemCreationFeatId(category: MagicItemCategory): FeatId? = categoryCreationFeat[category]

private fun mythicItemCreationFeatIds(baseFeatId: FeatId): List<FeatId> = listOf(
    "mythic_hh_feat_$baseFeatId",
    "mythic_rgg_feat_$baseFeatId",
)

private fun mythicCreationBenefits(category: MagicItemCategory): List<String> = when (category) {
    MagicItemCategory.POTION -> listOf("Potions may contain spells above 3rd level.")
    MagicItemCategory.WEAPON_ABILITY, MagicItemCategory.ARMOR_ABILITY -> listOf(
        "Spend 2 mythic power to reassign magic properties for 1 hour; retain at least +1 and do not exceed the original price.",
    )
    MagicItemCategory.ROD -> listOf("Constant or command-word items can function while held instead of occupying their normal body slot.")
    MagicItemCategory.STAFF -> listOf(
        "Items created at caster level 8 or higher may function at the user's character level when their effects scale with caster level.",
    )
    MagicItemCategory.WAND -> listOf("A wand may be created as a 3/day item instead of holding 50 charges, for the same cost and time.")
    MagicItemCategory.WONDROUS -> listOf(
        "Eligible items can be reshaped or combined using the feat's 20%, 40%, or 100% price-based alteration rules.",
    )
    MagicItemCategory.RING -> listOf(
        "A completed ring can be imbued with one qualifying personal ability per 3 mythic tiers (minimum one), using the feat's artifact and loss rules.",
    )
    MagicItemCategory.SCROLL -> listOf("Created scrolls can be activated while carried without being held.")
    else -> emptyList()
}

fun computeMythicConstructCraftingPlan(
    basePriceGp: Double,
    baseDc: Int,
    mythicTier: Int,
    mythicRank: Int = 0,
    sentient: Boolean = false,
): MythicConstructCraftingPlan {
    require(basePriceGp >= 0.0) { "Construct price cannot be negative" }
    require(baseDc >= 0) { "Construct DC cannot be negative" }
    require(mythicTier >= 1) { "Mythic Craft Construct requires a mythic tier" }
    require(mythicRank >= 0) { "Mythic rank cannot be negative" }
    val priceMultiplier = 1.0 + (if (mythicRank > 0) mythicRank * 0.5 else 0.0) + (if (sentient) 1.0 else 0.0)
    val adjustedPrice = basePriceGp * priceMultiplier
    val adjustedDc = baseDc + (if (mythicRank > 0) 5 + mythicRank else 0) + (if (sentient) 5 else 0)
    val dailyProgress = mythicTier.coerceAtMost(10) * 1_000.0
    val days = max(1, ceil(adjustedPrice / dailyProgress).toInt())
    val powerPerDay = mythicRank
    return MythicConstructCraftingPlan(
        adjustedPriceGp = adjustedPrice,
        adjustedDc = adjustedDc,
        dailyProgressGp = dailyProgress,
        workDays = days,
        craftingCheckBonus = mythicTier,
        mythicPowerPerDay = powerPerDay,
        totalMythicPowerUses = powerPerDay * days,
    )
}

/** Master Craftsman substitutes the selected Craft/Profession ranks for caster level when using
 * Craft Magic Arms and Armor or Craft Wondrous Item. Grimlore's current feat model does not yet
 * store that skill choice, so the higher eligible rank count is used and surfaced in the UI. */
fun effectiveItemCreationCasterLevel(sheet: CharacterSheet): Int {
    val masterCraftsmanRanks = if ("master_craftsman" in sheet.feats) {
        sheet.skills.entries
            .filter { (skillId, _) ->
                val name = sheet.skillDefinitions[skillId]?.name.orEmpty()
                skillId == "craft" || skillId == "profession" ||
                    name.startsWith("Craft (") || name.startsWith("Profession (")
            }
            .maxOfOrNull { it.value.ranks } ?: 0
    } else {
        0
    }
    return max(sheet.casterLevel, masterCraftsmanRanks)
}

/** Core +equivalent pricing for a custom magic weapon, armor, or shield. */
fun computeMagicArmsArmorPrice(
    baseItem: ItemDef,
    enhancementBonus: Int,
    abilities: Collection<MagicItemDef>,
    specialMaterialId: String? = null,
): MagicArmsArmorPrice {
    val isWeapon = baseItem is ItemDef.Weapon
    val isArmor = baseItem is ItemDef.Armor
    require(isWeapon || isArmor) { "Only weapons, armor, and shields use enhancement-equivalent pricing" }
    val equivalentAbilities = abilities.mapNotNull { it.bonusEquivalent }
    val flatPricedAbilities = abilities.filter { it.bonusEquivalent == null }.sumOf { it.price }
    val effectiveBonus = enhancementBonus + equivalentAbilities.sum()
    val material = SpecialMaterialEngine.profile(baseItem, specialMaterialId)
    val messages = buildList {
        if (specialMaterialId != null && material == null) add("The selected material is not legal for this item.")
        if (enhancementBonus !in 0..5) add("Enhancement bonus must be between +0 and +5.")
        if (abilities.isNotEmpty() && enhancementBonus < 1) add("Special abilities require at least a +1 enhancement bonus.")
        if (effectiveBonus > 10) add("Total effective bonus cannot exceed +10.")
        if (effectiveBonus <= 0 && abilities.isEmpty()) add("Choose an enhancement bonus or special ability.")
    }
    val masterworkSurcharge = if (material?.masterworkIncluded == true) 0.0 else if (isWeapon) 300.0 else 150.0
    val multiplier = if (isWeapon) 2_000.0 else 1_000.0
    val itemCost = (material?.marketPriceGp ?: baseItem.cost) + masterworkSurcharge
    val magicBasePrice = effectiveBonus * effectiveBonus * multiplier + flatPricedAbilities +
        if (effectiveBonus > 0 || abilities.isNotEmpty()) material?.magicEnhancementPriceSurchargeGp ?: 0.0 else 0.0
    val marketPrice = itemCost + magicBasePrice
    val craftingCost = itemCost + magicBasePrice / 2.0
    val casterLevel = max(1, max(enhancementBonus * 3, abilities.maxOfOrNull { it.casterLevel } ?: 0))
    val prerequisites = buildList {
        add("Craft Magic Arms and Armor")
        addAll(abilities.map { it.prerequisites }.filter { it.isNotBlank() })
    }.distinct().joinToString(", ")
    return MagicArmsArmorPrice(
        effectiveBonus,
        magicBasePrice,
        itemCost,
        marketPrice,
        craftingCost,
        casterLevel,
        prerequisites,
        messages,
    )
}

/**
 * Core magic-item creation math. The item-creation feat itself can never be bypassed. Missing
 * ordinary prerequisites raise the Spellcraft/Craft DC by 5 each. Spell-completion and
 * spell-trigger items keep their spell requirement hard, as required by the Core rules.
 */
fun computeMagicItemCraftingPlan(
    item: MagicItemDef,
    character: Character,
    sheet: CharacterSheet,
    rules: RulesDatabase,
    additionalBypassedPrerequisites: Int = 0,
): ItemCraftingPlan {
    val ownedFeatIds = sheet.feats.toSet()
    val prerequisiteText = item.craftingPrerequisiteText()
    val isMythicItem = prerequisiteText.containsWholeRuleName("Mythic Crafter")
    val requiredFeatIds = buildSet {
        requiredItemCreationFeatId(item.category)?.let(::add)
        rules.feats.values
            .asSequence()
            .filter { FeatType.ITEM_CREATION in it.types }
            .filter { prerequisiteText.containsWholeRuleName(it.name) }
            .mapTo(this) { it.id }
        if (isMythicItem) add("mythic_mythic_crafter")
    }
    val knownSpellIds = buildSet {
        addAll(sheet.spellsKnownOrPrepared)
        character.spellcasting.values.forEach { state ->
            addAll(state.knownSpells)
            addAll(state.spellbook)
            addAll(state.preparedSpells.map { it.spellId })
        }
        character.levels.forEach { addAll(it.spellsSelected) }
    }
    val spellGroups = spellRequirementGroups(prerequisiteText, rules)
    val hardSpellCategory = item.category in setOf(
        MagicItemCategory.POTION,
        MagicItemCategory.SCROLL,
        MagicItemCategory.STAFF,
        MagicItemCategory.WAND,
    )
    val missingSpellGroups = spellGroups.filter { group -> group.none { it in knownSpellIds } }
    val missingLabels = missingSpellGroups.map { group ->
        group.joinToString(" or ") { rules.spells[it]?.name ?: it }
    }
    val manualRequirements = manualRequirementClauses(prerequisiteText, requiredFeatIds, spellGroups, rules)
    val bypassable = if (hardSpellCategory) emptyList() else missingLabels
    val hard = if (hardSpellCategory) missingLabels else emptyList()
    val extraMissing = additionalBypassedPrerequisites.coerceAtLeast(0)
    val baseDc = 5 + item.casterLevel
    val price = item.price.coerceAtLeast(0.0)
    val spellcraft = sheet.skills["spellcraft"]?.takeIf { it.ranks > 0 }?.total ?: Int.MIN_VALUE
    val bestCraft = sheet.skills.entries
        .filter { (skillId, _) ->
            val name = sheet.skillDefinitions[skillId]?.name.orEmpty()
            skillId == "craft" || name.startsWith("Craft (")
        }
        .maxByOrNull { it.value.total }
    val craft = bestCraft?.value?.total ?: 0
    val recommendedSkill = if (spellcraft >= craft) "spellcraft" else bestCraft?.key ?: "craft"
    val mythicCrafterBonus = if ("mythic_mythic_crafter" in ownedFeatIds && !isMythicItem) 5 else 0
    val baseCreationFeatId = requiredItemCreationFeatId(item.category)
    val mythicCreationFeatId = baseCreationFeatId
        ?.let(::mythicItemCreationFeatIds)
        ?.firstOrNull { it in ownedFeatIds }
    val workDays = max(1, ceil(price / 1_000.0).toInt())
    val acceleratedDays = max(1, ceil(price / 2_000.0).toInt())
    val mythicNormalDays = if (mythicCreationFeatId != null) max(1, ceil(price / 2_000.0).toInt()) else workDays
    val mythicAcceleratedDays = if (mythicCreationFeatId != null) max(1, ceil(price / 4_000.0).toInt()) else acceleratedDays
    val arcaneBuilderApplied = character.levels.flatMap { it.featChoices }.any {
        it.featId == WizardArcaneDiscoveries.ARCANE_BUILDER &&
            it.optionId == WizardArcaneDiscoveries.categoryOptionId(item.category)
    }
    fun discoveryTime(days: Int) = if (arcaneBuilderApplied) max(1, ceil(days * 0.75).toInt()) else days
    return ItemCraftingPlan(
        marketPriceGp = price,
        materialCostGp = price / 2.0,
        baseDc = baseDc,
        checkDc = baseDc + 5 * (bypassable.size + extraMissing),
        normalWorkDays = discoveryTime(workDays),
        acceleratedWorkDays = discoveryTime(acceleratedDays),
        acceleratedDc = baseDc + 5 * (bypassable.size + extraMissing) + 5,
        requiredFeatIds = requiredFeatIds,
        missingRequiredFeatIds = requiredFeatIds - ownedFeatIds,
        missingBypassableRequirements = bypassable,
        missingHardRequirements = hard,
        manualRequirements = manualRequirements,
        recommendedSkillId = recommendedSkill,
        recommendedSkillBonus = max(spellcraft, craft) + mythicCrafterBonus + if (arcaneBuilderApplied) 4 else 0,
        isMythicItem = isMythicItem,
        mythicCreationFeatId = mythicCreationFeatId,
        mythicNormalWorkDays = discoveryTime(mythicNormalDays),
        mythicAcceleratedWorkDays = discoveryTime(mythicAcceleratedDays),
        mythicPowerUsesNormal = if (mythicCreationFeatId != null) mythicNormalDays else 0,
        mythicPowerUsesAccelerated = if (mythicCreationFeatId != null) mythicAcceleratedDays else 0,
        mythicSpecialBenefits = if (mythicCreationFeatId != null) mythicCreationBenefits(item.category) else emptyList(),
        arcaneBuilderApplied = arcaneBuilderApplied,
    )
}

private fun MagicItemDef.craftingPrerequisiteText(): String {
    if (prerequisites.isNotBlank()) return prerequisites
    val marker = "Construction Requirements"
    if (!description.contains(marker, ignoreCase = true)) return ""
    return description.substringAfterLast(marker, "")
        .substringAfter(';', description.substringAfterLast(marker, ""))
        .trim()
}

private fun spellRequirementGroups(text: String, rules: RulesDatabase): List<Set<SpellId>> {
    if (text.isBlank()) return emptyList()
    val clauses = text.split(',').map { it.trim() }.filter { it.isNotBlank() }
    val groups = mutableListOf<MutableSet<SpellId>>()
    for (clause in clauses) {
        val matchedSpells = rules.spells.values.filter { clause.containsWholeRuleName(it.name) }
        val spells = matchedSpells
            .filterNot { candidate ->
                matchedSpells.any { other ->
                    other.id != candidate.id && other.name.length > candidate.name.length &&
                        other.name.containsWholeRuleName(candidate.name)
                }
            }
            .map { it.id }
            .toMutableSet()
        if (spells.isEmpty()) continue
        val alternatives = " or " in clause.lowercase() || clause.lowercase().startsWith("or ")
        if (alternatives && groups.isNotEmpty()) groups.last().addAll(spells) else groups += spells
    }
    return groups.map { it.toSet() }.distinct()
}

private fun manualRequirementClauses(
    text: String,
    requiredFeatIds: Set<FeatId>,
    spellGroups: List<Set<SpellId>>,
    rules: RulesDatabase,
): List<String> {
    if (text.isBlank()) return emptyList()
    val removableNames = buildList {
        addAll(requiredFeatIds.mapNotNull { rules.feats[it]?.name })
        if ("mythic_mythic_crafter" in requiredFeatIds) add("Mythic Crafter")
        addAll(spellGroups.flatten().mapNotNull { rules.spells[it]?.name })
    }
    return text.split(',')
        .map { clause ->
            removableNames.fold(clause) { remaining, name ->
                remaining.replace(Regex(Regex.escape(name), RegexOption.IGNORE_CASE), "")
            }
                .replace(Regex("(?i)\\b(and|or)\\b"), " ")
                .replace(Regex("\\s+"), " ")
                .trim(' ', '.', ';')
        }
        .filter { it.isNotBlank() }
        .distinct()
}

private fun String.containsWholeRuleName(name: String): Boolean {
    val haystack = lowercase()
    val needle = name.lowercase()
    var start = haystack.indexOf(needle)
    while (start >= 0) {
        val end = start + needle.length
        val left = start == 0 || !haystack[start - 1].isLetterOrDigit()
        val right = end == haystack.length || !haystack[end].isLetterOrDigit()
        if (left && right) return true
        start = haystack.indexOf(needle, start + 1)
    }
    return false
}

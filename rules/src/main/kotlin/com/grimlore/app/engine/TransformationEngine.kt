package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.ActiveTransformation
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.NaturalAttackDef
import com.grimlore.app.model.NaturalAttackKind
import com.grimlore.app.model.NaturalAttackRole
import com.grimlore.app.model.NaturalAttackSummary
import com.grimlore.app.model.RaceDef
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.Size
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

data class ResolvedTransformationState(
    val size: Size,
    val name: String? = null,
    val templateNames: List<String> = emptyList(),
    val modifiers: List<StatModifier> = emptyList(),
    val baseSpeed: Int,
    val naturalAttacks: List<NaturalAttackDef> = emptyList(),
    val equipmentMelded: Boolean = false,
)

fun shiftSize(size: Size, steps: Int): Size =
    Size.entries[(size.ordinal + steps).coerceIn(0, Size.entries.lastIndex)]

fun sizeAttackModifier(size: Size): Int = when (size) {
    Size.FINE -> 8
    Size.DIMINUTIVE -> 4
    Size.TINY -> 2
    Size.SMALL -> 1
    Size.MEDIUM -> 0
    Size.LARGE -> -1
    Size.HUGE -> -2
    Size.GARGANTUAN -> -4
    Size.COLOSSAL -> -8
}

private fun abilityTarget(ability: Ability): StatTarget = when (ability) {
    Ability.STR -> StatTarget.ABILITY_STR
    Ability.DEX -> StatTarget.ABILITY_DEX
    Ability.CON -> StatTarget.ABILITY_CON
    Ability.INT -> StatTarget.ABILITY_INT
    Ability.WIS -> StatTarget.ABILITY_WIS
    Ability.CHA -> StatTarget.ABILITY_CHA
}

private fun naturalArmorModifiers(amount: Int): List<StatModifier> = if (amount == 0) emptyList() else listOf(
    StatModifier(StatTarget.ARMOR_CLASS, amount, bonusType = BonusType.NATURAL_ARMOR),
    StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, amount, bonusType = BonusType.NATURAL_ARMOR),
)

fun resolveTransformationState(character: Character, rules: RulesDatabase, race: RaceDef): ResolvedTransformationState {
    val templates = character.appliedTemplateIds.mapNotNull { rules.creatureTemplates[it] }
    val active = character.activeTransformation
    val definition = active?.transformationId?.let { rules.transformations[it] }

    var size = shiftSize(race.size, templates.sumOf { it.sizeChangeSteps })
    if (definition?.targetSize != null) {
        size = definition.targetSize
    } else if (definition != null) {
        size = shiftSize(size, definition.sizeChangeSteps)
    }
    active?.customTargetSize?.let { size = it }

    val templateModifiers = templates.flatMap { template ->
        template.abilityModifiers.map { (ability, amount) -> StatModifier(abilityTarget(ability), amount) } +
            naturalArmorModifiers(template.naturalArmorBonus) +
            template.modifiers +
            listOfNotNull(template.speedModifier.takeIf { it != 0 }?.let { StatModifier(StatTarget.SPEED, it) })
    }
    val formModifiers = buildList {
        definition?.abilityModifiers.orEmpty().forEach { (ability, amount) -> add(StatModifier(abilityTarget(ability), amount)) }
        addAll(naturalArmorModifiers(definition?.naturalArmorBonus ?: 0))
        addAll(definition?.modifiers.orEmpty())
        active?.customAbilityModifiers.orEmpty().forEach { (ability, amount) -> add(StatModifier(abilityTarget(ability), amount)) }
        addAll(naturalArmorModifiers(active?.customNaturalArmorBonus ?: 0))
    }

    val baseAttacks = race.naturalAttacks + templates.flatMap { it.grantedNaturalAttacks }
    val formAttacks = if (active == null) emptyList() else {
        if (definition != null) definition.naturalAttacks + active.customNaturalAttacks else active.customNaturalAttacks
    }
    val naturalAttacks = if (active != null && definition?.replacesNaturalAttacks != false) formAttacks else baseAttacks + formAttacks

    return ResolvedTransformationState(
        size = size,
        name = active?.customName?.takeIf { it.isNotBlank() } ?: definition?.name,
        templateNames = templates.map { it.name }.sorted(),
        modifiers = templateModifiers + formModifiers,
        baseSpeed = active?.customBaseSpeed ?: definition?.baseSpeed ?: race.baseSpeed,
        naturalAttacks = naturalAttacks,
        equipmentMelded = active?.equipmentMelded ?: definition?.equipmentMelded ?: false,
    )
}

fun computeNaturalAttacks(
    attacks: List<NaturalAttackDef>,
    size: Size,
    baseAttackBonus: Int,
    strengthModifier: Int,
    effectAttackBonus: Int,
    effectDamageBonus: Int,
    riskyStrikeStep: Int = 0,
    attackAbilityModifier: Int = strengthModifier,
    secondaryAttackPenalty: Int = -5,
    grantExtraPrimaryAttack: Boolean = false,
    improvedDamageKinds: Set<NaturalAttackKind> = emptySet(),
    focusedAttackKinds: Set<NaturalAttackKind> = emptySet(),
): List<NaturalAttackSummary> {
    val totalAttackCount = attacks.sumOf { it.count }
    val summaries = attacks.map { attack ->
        // The universal natural-attack table defines these attack forms as secondary when a
        // creature has other natural weapons. A creature with only one natural weapon always
        // treats it as primary, regardless of its form.
        val effectiveRole = if (
            totalAttackCount > 1 && attack.kind in setOf(
                NaturalAttackKind.HOOF,
                NaturalAttackKind.TAIL,
                NaturalAttackKind.TENTACLE,
                NaturalAttackKind.WING,
            )
        ) NaturalAttackRole.SECONDARY else attack.role
        val appliedSecondaryPenalty = if (totalAttackCount >= 3) secondaryAttackPenalty else -5
        val secondaryPenalty = if (effectiveRole == NaturalAttackRole.SECONDARY) appliedSecondaryPenalty else 0
        val strengthMultiplier = if (
            effectiveRole == NaturalAttackRole.SECONDARY && attack.strengthMultiplier == 1.0
        ) 0.5 else attack.strengthMultiplier
        val baseDamage = attack.damageBySize[size] ?: attack.damageBySize[Size.MEDIUM] ?: "?"
        NaturalAttackSummary(
        id = attack.id,
        name = attack.name,
        count = attack.count,
        role = effectiveRole,
        attackBonus = baseAttackBonus + attackAbilityModifier + sizeAttackModifier(size) + secondaryPenalty +
            (if (attack.kind in focusedAttackKinds) 1 else 0) +
            attack.attackBonus + effectAttackBonus,
        damage = if (attack.kind in improvedDamageKinds) increaseNaturalAttackDamage(baseDamage) else baseDamage,
        damageBonus = (strengthModifier * strengthMultiplier).toInt() + attack.damageBonus + effectDamageBonus +
            when (effectiveRole) {
                NaturalAttackRole.PRIMARY -> if (strengthMultiplier >= 1.5) riskyStrikeStep * 3 else riskyStrikeStep * 2
                NaturalAttackRole.SECONDARY -> riskyStrikeStep
            },
        damageTypes = attack.damageTypes,
        notes = attack.notes,
    )
    }
    if (!grantExtraPrimaryAttack || totalAttackCount >= 3) return summaries
    val primary = summaries.firstOrNull { it.role == NaturalAttackRole.PRIMARY } ?: summaries.firstOrNull()
        ?: return summaries
    return summaries + primary.copy(
        id = "${primary.id}_multiattack",
        name = "${primary.name} (Multiattack)",
        count = 1,
        attackBonus = primary.attackBonus - 5,
    )
}

private val NATURAL_ATTACK_DAMAGE_STEPS = listOf(
    "1d2", "1d3", "1d4", "1d6", "1d8", "2d6", "3d6", "4d6", "6d6", "8d6", "12d6",
)

internal fun increaseNaturalAttackDamage(damage: String): String {
    val index = NATURAL_ATTACK_DAMAGE_STEPS.indexOf(damage)
    return if (index < 0 || index == NATURAL_ATTACK_DAMAGE_STEPS.lastIndex) damage
    else NATURAL_ATTACK_DAMAGE_STEPS[index + 1]
}

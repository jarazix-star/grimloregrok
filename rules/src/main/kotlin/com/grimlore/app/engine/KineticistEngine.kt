package com.grimlore.app.engine

import com.grimlore.app.content.KineticistElements
import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Kineticist burn, overflow, element defense hooks, and blast/metakinesis actions.
 * PCGen: Kineticist ~ Burn / Elemental Overflow / Internal Buffer / blasts.
 */
object KineticistEngine {
    fun kineticistLevel(character: Character): Int =
        character.levels.count { it.classId == "kineticist" }

    fun selectedPrimaryElement(character: Character): String? {
        val id = selectedPrimaryElementOptionId(character) ?: return null
        return KineticistElements.elementKeyFromOptionId(id)
    }

    private fun selectedPrimaryElementOptionId(character: Character): String? = character.levels
            .flatMap { it.selections[KineticistElements.ELEMENT_SELECTION].orEmpty().keys }
            .firstOrNull { it.startsWith("kineticist_element_") && !it.startsWith("kineticist_expanded_") }

    fun selectedPrimaryBlast(character: Character): KineticistElements.BlastSpec? =
        selectedPrimaryElementOptionId(character)?.let(KineticistElements::simpleBlastFromElementOptionId)

    fun selectedExpandedElements(character: Character): Set<String> =
        character.levels
            .flatMap { it.selections[KineticistElements.EXPANDED_ELEMENT_SELECTION].orEmpty().keys }
            .mapNotNull(KineticistElements::expandedElementKeyFromOptionId)
            .toSet()

    fun ownedSimpleBlastIds(character: Character): Set<String> = buildSet {
        selectedPrimaryElementOptionId(character)
            ?.let(KineticistElements::simpleBlastFromElementOptionId)
            ?.let { add(it.id) }
        character.levels
            .flatMap { it.selections[KineticistElements.EXPANDED_ELEMENT_SELECTION].orEmpty().keys }
            .mapNotNull(KineticistElements::simpleBlastFromExpandedOptionId)
            .forEach { add(it.id) }
    }

    fun selectedInfusions(character: Character): List<KineticistElements.WildTalentSpec> =
        character.levels
            .flatMap { it.selections[KineticistElements.INFUSION_SELECTION].orEmpty().keys }
            .distinct()
            .mapNotNull(KineticistElements.infusionSpecById::get)

    fun selectedUtilities(character: Character): List<KineticistElements.WildTalentSpec> =
        character.levels
            .flatMap { it.selections[KineticistElements.UTILITY_SELECTION].orEmpty().keys }
            .distinct()
            .mapNotNull(KineticistElements.utilitySpecById::get)

    /** Infusion Specialization (OA): reduce total infusion burn by 1 at 5th, +1 every 3 levels. */
    fun infusionSpecializationReduction(level: Int): Int =
        if (level < 5) 0 else 1 + (level - 5) / 3

    fun effectiveInfusionBurn(level: Int, baseBurn: Int): Int =
        (baseBurn - infusionSpecializationReduction(level)).coerceAtLeast(0)

    fun eligibleCompositeBlasts(character: Character): List<KineticistElements.CompositeBlastSpec> {
        if (kineticistLevel(character) < 7) return emptyList()
        val ownedBlasts = ownedSimpleBlastIds(character)
        val primary = selectedPrimaryElement(character)
        val expanded = selectedExpandedElements(character)
        return KineticistElements.compositeSpecs.filter { spec ->
            spec.requiredBlastIds.all { it in ownedBlasts } &&
                (spec.requiredPrimaryElement == null || spec.requiredPrimaryElement == primary) &&
                (spec.requiredExpandedElement == null || spec.requiredExpandedElement in expanded) &&
                (!spec.boostsAnotherBlast || expanded.isNotEmpty())
        }
    }

    fun maxBurn(character: Character, conMod: Int): Int {
        val level = kineticistLevel(character)
        if (level <= 0) return 0
        return (3 + conMod).coerceAtLeast(1)
    }

    fun acceptedBurn(character: Character, conMod: Int): Int {
        val maximum = maxBurn(character, conMod)
        val remaining = character.trackedResources["kineticist_burn"]?.current ?: maximum
        return (maximum - remaining.coerceIn(0, maximum)).coerceAtLeast(0)
    }

    /** OA Elemental Overflow: attack bonus equals accepted burn, capped at +1 per 3 levels. */
    fun overflowAttackBonus(level: Int, burnPoints: Int): Int =
        if (level < 3 || burnPoints <= 0) 0 else burnPoints.coerceAtMost(level / 3)

    fun overflowDamageBonus(level: Int, burnPoints: Int): Int =
        2 * overflowAttackBonus(level, burnPoints)

    fun selectedOverflowAbilityOrder(character: Character): List<Ability> = listOfNotNull(
        character.levels
            .flatMap { it.selections[KineticistElements.OVERFLOW_FIRST_SELECTION].orEmpty().keys }
            .firstOrNull()
            ?.let(KineticistElements::overflowAbilityFromOptionId),
        character.levels
            .flatMap { it.selections[KineticistElements.OVERFLOW_SECOND_SELECTION].orEmpty().keys }
            .firstOrNull()
            ?.let(KineticistElements::overflowAbilityFromOptionId),
    ).distinct()

    /** Size bonuses from Elemental Overflow at 3/5/7 accepted burn thresholds. */
    fun overflowAbilityBonuses(level: Int, burnPoints: Int, order: List<Ability>): Map<Ability, Int> {
        if (order.size < 2) return emptyMap()
        val first = order[0]
        val second = order[1]
        val third = listOf(Ability.STR, Ability.DEX, Ability.CON).first { it != first && it != second }
        return when {
            level >= 16 && burnPoints >= 7 -> mapOf(first to 6, second to 4, third to 2)
            level >= 11 && burnPoints >= 5 -> mapOf(first to 4, second to 2, third to 2)
            level >= 6 && burnPoints >= 3 -> mapOf(first to 2, second to 2)
            else -> emptyMap()
        }
    }

    fun blastDamageDice(level: Int): Int {
        if (level <= 0) return 0
        return 1 + (level - 1) / 2
    }

    /**
     * Kinetic Blasts (OA p. 15-16). Physical blasts: 1d6+1 per die (the flat bonus scales 1-for-1
     * with dice count) + full Constitution modifier. Energy blasts: 1d6 per die, no per-die flat
     * bonus, + half Constitution modifier (rounded down, matching PF1e's standard round-toward-
     * negative-infinity convention for negative modifiers).
     */
    fun blastDamageFlatBonus(level: Int, conMod: Int, isPhysical: Boolean): Int {
        val dice = blastDamageDice(level)
        return if (isPhysical) dice + conMod else Math.floorDiv(conMod, 2)
    }

    /** Formatted damage string, e.g. "4d6+6" (physical) or "4d6+2" (energy), "4d6-1" if negative. */
    fun blastDamageDisplay(level: Int, conMod: Int, isPhysical: Boolean): String {
        val dice = blastDamageDice(level)
        val flat = blastDamageFlatBonus(level, conMod, isPhysical)
        return damageDisplay(dice, flat)
    }

    private fun damageDisplay(dice: Int, flat: Int): String = when {
        flat > 0 -> "${dice}d6+$flat"
        flat < 0 -> "${dice}d6$flat"
        else -> "${dice}d6"
    }

    fun internalBufferMax(level: Int): Int = when {
        level >= 16 -> 3
        level >= 11 -> 2
        level >= 6 -> 1
        else -> 0
    }

    fun resolveModifiers(character: Character, features: Set<String>, conMod: Int): List<StatModifier> = buildList {
        val level = kineticistLevel(character)
        if (level <= 0) return@buildList
        val burnPoints = acceptedBurn(character, conMod)
        if ("kineticist_elemental_overflow" in features) {
            overflowAbilityBonuses(level, burnPoints, selectedOverflowAbilityOrder(character)).forEach { (ability, amount) ->
                val target = when (ability) {
                    Ability.STR -> StatTarget.ABILITY_STR
                    Ability.DEX -> StatTarget.ABILITY_DEX
                    Ability.CON -> StatTarget.ABILITY_CON
                    else -> return@forEach
                }
                add(StatModifier(target, amount, bonusType = BonusType.SIZE))
            }
        }
        if ("kineticist_elemental_defense" !in features || level < 2) return@buildList
        val element = selectedPrimaryElement(character)
        if (element == "water") {
            // Shroud defaults to its shield form until a persistent armor/shield mode is modeled.
            val shield = 2 + (level - 2) / 4
            add(StatModifier(StatTarget.ARMOR_CLASS, shield, bonusType = BonusType.SHIELD))
            add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, shield, bonusType = BonusType.SHIELD))
        }
        if (element == "earth") {
            val dr = 1 + (level - 2) / 2
            add(StatModifier(StatTarget.DAMAGE_REDUCTION, dr, descriptor = "adamantine"))
        }
    }

    fun elementalDefenseEffect(element: String?, level: Int): String? {
        if (level < 2) return null
        return when (element) {
            "aether" -> "Force Ward: $level temporary HP, regenerating 1 per minute. Burn invested in the ward increases its maximum by ${level / 2} per point."
            "air" -> "Enveloping Winds: ${20 + 5 * ((level - 2) / 5)}% miss chance against physical ranged attacks. Invested burn adds 5% per point, maximum 75%."
            "earth" -> "Flesh of Stone: DR ${1 + (level - 2) / 2}/adamantine. Invested burn adds 1 DR per point, capped at kineticist level."
            "fire" -> {
                val retaliation = (level / 4).coerceAtLeast(1)
                "Searing Flesh: $retaliation fire damage to creatures or weapons striking with natural attacks or unarmed strikes; $retaliation x2 to grapplers."
            }
            "water" -> {
                val increase = (level - 2) / 4
                "Shroud of Water: choose +${4 + increase} armor AC or +${2 + increase} shield AC; change form as a standard action."
            }
            else -> null
        }
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.NIGHT_REST,
        val source: String = "Kineticist",
    )

    fun resourcePools(character: Character, conMod: Int, features: Set<String>): List<PoolDef> {
        val level = kineticistLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            add(
                PoolDef(
                    "kineticist_burn",
                    "Burn",
                    maxBurn(character, conMod),
                    "Nonlethal burn points accepted (max 3+Con). Each point deals nonlethal = kineticist level. Clears after full rest.",
                    recovery = ResourceRecovery.NIGHT_REST,
                ),
            )
            val buf = internalBufferMax(level)
            if (buf > 0 && "kineticist_internal_buffer" in features) {
                add(
                    PoolDef(
                        "kineticist_internal_buffer",
                        "Internal Buffer",
                        buf,
                        "Stored burn you can spend without accepting more nonlethal.",
                        recovery = ResourceRecovery.NIGHT_REST,
                    ),
                )
            }
            add(
                PoolDef(
                    "kineticist_kinetic_blast",
                    "Kinetic Blast",
                    1,
                    "At-will simple blast (${blastDamageDice(level)}d6 base dice). Track usage only if desired; normally unlimited.",
                    recovery = ResourceRecovery.MANUAL,
                ),
            )
        }
    }

    fun nonlethalFromBurn(level: Int, burnPointsAccepted: Int): Int =
        (level * burnPointsAccepted).coerceAtLeast(0)

    fun classActions(
        character: Character,
        features: Set<String>,
        conMod: Int,
        bab: Int,
        dexMod: Int,
    ): List<ClassOptionActionSummary> {
        val level = kineticistLevel(character)
        if (level <= 0) return emptyList()
        val element = selectedPrimaryElement(character)
        val elementSpec = KineticistElements.elements.firstOrNull { it.key == element }
        val blastSpec = selectedPrimaryBlast(character) ?: elementSpec?.let {
            KineticistElements.simpleBlastsForElement(it.key).firstOrNull()
        }
        val elementName = elementSpec?.name ?: "element"
        val blastName = blastSpec?.name ?: "Kinetic Blast"
        val dmgType = blastSpec?.damageType ?: "energy"
        val isPhysical = blastSpec?.isPhysical ?: true
        val damageDisplay = blastDamageDisplay(level, conMod, isPhysical)
        val burnPoints = acceptedBurn(character, conMod)
        val overflowAttack = if ("kineticist_elemental_overflow" in features) overflowAttackBonus(level, burnPoints) else 0
        val overflowDamage = if ("kineticist_elemental_overflow" in features) overflowDamageBonus(level, burnPoints) else 0
        val attackBonus = bab + dexMod + overflowAttack
        val attackType = if (isPhysical) "ranged attack" else "ranged touch"
        return buildList {
            add(
                ClassOptionActionSummary(
                    id = "kineticist_simple_blast",
                    category = "Kineticist",
                    name = blastName,
                    action = "Standard ($attackType)",
                    attackBonus = attackBonus,
                    damage = "${appendFlatBonus(damageDisplay, overflowDamage)} ($dmgType)",
                    effect = "At-will simple blast ($elementName). Add infusions for burn. " +
                        "Burn max ${maxBurn(character, conMod)}/day (nonlethal = level per point).",
                ),
            )
            if ("kineticist_elemental_defense" in features) {
                elementalDefenseEffect(element, level)?.let { defenseEffect ->
                    add(
                        ClassOptionActionSummary(
                            id = "kineticist_elemental_defense_${element ?: "unknown"}",
                            category = "Kineticist",
                            name = elementSpec?.defenseName ?: "Elemental Defense",
                            action = if (element == "water") "Passive / standard to switch" else "Passive",
                            effect = defenseEffect,
                        ),
                    )
                }
            }
            add(
                ClassOptionActionSummary(
                    id = "kineticist_gather_power",
                    category = "Kineticist",
                    name = "Gather Power",
                    action = "Move / Full-round",
                    effect = "Reduce burn cost of next blast infusion by 1 (move) or more (full-round / levels). " +
                        "Cannot reduce below 0. Ends if you take damage (concentration).",
                ),
            )
            if (level >= 5 || "kineticist_metakinesis" in features) {
                add(
                    ClassOptionActionSummary(
                        id = "kineticist_metakinesis",
                        category = "Kineticist",
                        name = "Metakinesis",
                        action = "With blast",
                        resourceId = "kineticist_burn",
                        resourceCost = 1,
                        effect = "Spend burn to empower/maximize/quicken blasts as you level " +
                            "(Empower@5, Maximize@9, Quicken@13, etc.).",
                ),
                )
            }
            if (level >= 3 && "kineticist_elemental_overflow" in features) {
                val abilities = overflowAbilityBonuses(level, burnPoints, selectedOverflowAbilityOrder(character))
                add(
                    ClassOptionActionSummary(
                        id = "kineticist_elemental_overflow",
                        category = "Kineticist",
                        name = "Elemental Overflow",
                        action = "Passive (while burned)",
                        effect = "Current accepted burn $burnPoints: +$overflowAttack blast attack, +$overflowDamage blast damage." +
                            (if (abilities.isEmpty()) " Physical size bonuses begin at 3 burn (and require two ability priorities)." else
                                " Size bonuses: ${abilities.entries.joinToString { "+${it.value} ${it.key.name}" }}."),
                    ),
                )
            }
            for (composite in eligibleCompositeBlasts(character)) {
                val cost = (composite.burn - if (level >= 16) 1 else 0).coerceAtLeast(0)
                if (composite.boostsAnotherBlast) {
                    val simpleBonus = blastDamageDice(level)
                    val compositeBonus = 2 * simpleBonus
                    add(
                        ClassOptionActionSummary(
                            id = composite.id,
                            category = "Kineticist Composite Blast",
                            name = composite.name,
                            action = "With another kinetic blast",
                            damage = "+$simpleBonus damage to a simple blast${if (level >= 15) "; +$compositeBonus to a composite for +1 additional burn" else ""}",
                            resourceId = "kineticist_burn",
                            resourceCost = cost,
                            effect = composite.description,
                        ),
                    )
                    continue
                }
                val dice = if (composite.usesSimpleEnergyDamage) {
                    blastDamageDice(level)
                } else {
                    2 * blastDamageDice(level)
                }
                val flat = (if (composite.isPhysical) dice + conMod else Math.floorDiv(conMod, 2)) + overflowDamage
                add(
                    ClassOptionActionSummary(
                        id = composite.id,
                        category = "Kineticist Composite Blast",
                        name = composite.name,
                        action = "Standard (${if (composite.isPhysical) "ranged attack" else "ranged touch"})",
                        attackBonus = attackBonus,
                        damage = "${damageDisplay(dice, flat)} (${composite.damageType})",
                        resourceId = "kineticist_burn",
                        resourceCost = cost,
                        effect = "${composite.description} ${if (level >= 16) "Composite Specialization reduces burn to $cost." else "Burn ${composite.burn}."}",
                    ),
                )
            }
            for (infusion in selectedInfusions(character)) {
                val cost = effectiveInfusionBurn(level, infusion.burn)
                add(
                    ClassOptionActionSummary(
                        id = infusion.id,
                        category = "Kineticist Infusion",
                        name = infusion.name,
                        action = "With kinetic blast",
                        resourceId = "kineticist_burn".takeIf { cost > 0 },
                        resourceCost = cost,
                        effect = buildString {
                            append(infusion.description)
                            append(" Base burn ${infusion.burn}")
                            if (cost != infusion.burn) append("; Infusion Specialization reduces this to $cost")
                            append('.')
                            if (infusion.allowedElements.isNotEmpty()) {
                                append(" Elements: ${infusion.allowedElements.sorted().joinToString()}.")
                            }
                        },
                    ),
                )
            }
            for (utility in selectedUtilities(character)) {
                add(
                    ClassOptionActionSummary(
                        id = utility.id,
                        category = "Kineticist Utility Wild Talent",
                        name = utility.name,
                        action = "Varies",
                        resourceId = "kineticist_burn".takeIf { utility.burn > 0 },
                        resourceCost = utility.burn,
                        effect = buildString {
                            append(utility.description)
                            append(" Burn ${utility.burn}.")
                            if (utility.allowedElements.isNotEmpty()) {
                                append(" Elements: ${utility.allowedElements.sorted().joinToString()}.")
                            }
                        },
                    ),
                )
            }
        }
    }

    private fun appendFlatBonus(expression: String, extra: Int): String {
        if (extra == 0) return expression
        val match = Regex("^(\\d+)d6([+-]\\d+)?$").matchEntire(expression) ?: return "$expression+$extra"
        val dice = match.groupValues[1].toInt()
        val base = match.groupValues[2].takeIf { it.isNotBlank() }?.toInt() ?: 0
        return damageDisplay(dice, base + extra)
    }
}

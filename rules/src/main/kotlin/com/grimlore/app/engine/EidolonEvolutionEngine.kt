package com.grimlore.app.engine

import com.grimlore.app.content.EidolonBaseForms
import com.grimlore.app.content.EidolonEvolutions
import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.EidolonBaseFormDef
import com.grimlore.app.model.EidolonEvolutionBudget
import com.grimlore.app.model.EidolonEvolutionChoice
import com.grimlore.app.model.EidolonEvolutionDef
import com.grimlore.app.model.EidolonEvolutionOptionType
import com.grimlore.app.model.EnergyType
import com.grimlore.app.model.MovementMode
import com.grimlore.app.model.NaturalAttackDef
import com.grimlore.app.model.NaturalAttackKind
import com.grimlore.app.model.NaturalAttackRole
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.Size
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

data class EidolonEvolutionResolution(
    val size: Size,
    val abilityModifiers: Map<Ability, Int>,
    val naturalArmorBonus: Int,
    val movementSpeeds: Map<MovementMode, Int>,
    val naturalAttacks: List<NaturalAttackDef>,
    val specialAbilities: List<String>,
    val modifiers: List<StatModifier>,
    val spellResistance: Int? = null,
    val budget: EidolonEvolutionBudget,
)

private fun baseEvolutionIds(form: EidolonBaseFormDef): Set<String> = buildSet {
    form.freeEvolutionIds.forEach { id ->
        add(id)
        if (id.startsWith("limbs_")) add("limbs")
        if (id == "reach_bite") add("reach")
    }
}

private fun choiceCost(
    choice: EidolonEvolutionChoice,
    definition: EidolonEvolutionDef,
    largeSelected: Boolean,
): Int {
    val optionSurcharge = when {
        definition.id == "flight" && choice.optionId == "magic" -> 2
        definition.id == "ability_increase" && largeSelected &&
            choice.optionId in setOf(Ability.STR.name, Ability.CON.name) -> 2
        else -> 0
    }
    return definition.cost + optionSurcharge + choice.extraPoints
}

private fun optionIsValid(choice: EidolonEvolutionChoice, definition: EidolonEvolutionDef, rules: RulesDatabase): Boolean =
    when (definition.optionType) {
        EidolonEvolutionOptionType.NONE -> choice.optionId == null
        EidolonEvolutionOptionType.ABILITY -> choice.optionId in Ability.entries.map { it.name }
        EidolonEvolutionOptionType.ENERGY -> choice.optionId in EnergyType.entries.map { it.name }
        EidolonEvolutionOptionType.SKILL -> choice.optionId in rules.skills
        EidolonEvolutionOptionType.NATURAL_ATTACK -> !choice.optionId.isNullOrBlank()
        EidolonEvolutionOptionType.LIMB_TYPE -> choice.optionId in setOf("arms", "legs")
        EidolonEvolutionOptionType.ALIGNMENT -> choice.optionId in setOf("chaotic", "evil", "good", "lawful")
        EidolonEvolutionOptionType.FLIGHT_TYPE -> choice.optionId in setOf("wings", "magic")
        EidolonEvolutionOptionType.BREATH_WEAPON -> choice.optionId?.let { option ->
            val parts = option.split(':')
            parts.size == 2 && parts[0] in setOf("acid", "cold", "electricity", "fire") &&
                parts[1] in setOf("cone", "line")
        } == true
    }

private fun attack(
    id: String,
    name: String,
    kind: NaturalAttackKind,
    medium: String,
    large: String,
    huge: String,
    count: Int = 1,
    role: NaturalAttackRole = NaturalAttackRole.PRIMARY,
) = NaturalAttackDef(
    id = id,
    name = name,
    kind = kind,
    count = count,
    role = role,
    damageBySize = mapOf(Size.MEDIUM to medium, Size.LARGE to large, Size.HUGE to huge),
)

private fun appendAttackNote(attacks: List<NaturalAttackDef>, attackId: String?, note: String): List<NaturalAttackDef> =
    attacks.map { attack ->
        if (attack.id == attackId || attack.kind.name.equals(attackId, ignoreCase = true)) {
            attack.copy(notes = listOf(attack.notes, note).filter(String::isNotBlank).joinToString("; "))
        } else attack
    }

private fun hasAttack(attacks: List<NaturalAttackDef>, attackId: String?): Boolean =
    attacks.any { attack -> attack.id == attackId || attack.kind.name.equals(attackId, ignoreCase = true) }

private fun alignmentPermitsDamageReduction(character: Character, bypassAlignment: String?): Boolean = when (bypassAlignment) {
    "good" -> character.alignment.name.endsWith("EVIL")
    "evil" -> character.alignment.name.endsWith("GOOD")
    "lawful" -> character.alignment.name.startsWith("CHAOTIC")
    "chaotic" -> character.alignment.name.startsWith("LAWFUL")
    else -> false
}

private fun resistanceTarget(energy: String?): StatTarget? = when (energy) {
    EnergyType.ACID.name -> StatTarget.RESISTANCE_ACID
    EnergyType.COLD.name -> StatTarget.RESISTANCE_COLD
    EnergyType.ELECTRICITY.name -> StatTarget.RESISTANCE_ELECTRICITY
    EnergyType.FIRE.name -> StatTarget.RESISTANCE_FIRE
    EnergyType.SONIC.name -> StatTarget.RESISTANCE_SONIC
    else -> null
}

fun resolveEidolonEvolutions(
    character: Character,
    summonerLevel: Int,
    evolutionPool: Int,
    maximumNaturalAttacks: Int,
    rules: RulesDatabase,
): EidolonEvolutionResolution {
    val form = EidolonBaseForms.definition(character.companionState?.eidolonBaseForm)
    val choices = character.companionState?.eidolonEvolutions.orEmpty()
    val definitions = choices.map { EidolonEvolutions.byId[it.evolutionId] }
    val selectedIds = baseEvolutionIds(form) + choices.map { it.evolutionId }
    val largeChoice = choices.firstOrNull { it.evolutionId == "large" }
    val huge = largeChoice?.extraPoints == 6
    val large = largeChoice != null
    val violations = mutableListOf<String>()
    var spent = 0

    choices.forEachIndexed { index, choice ->
        val definition = definitions[index]
        if (definition == null) {
            violations += "Unknown evolution: ${choice.evolutionId}."
            return@forEachIndexed
        }
        spent += choiceCost(choice, definition, large)
        if (summonerLevel < definition.minimumSummonerLevel) {
            violations += "${definition.name} requires summoner level ${definition.minimumSummonerLevel}."
        }
        if (definition.allowedForms.isNotEmpty() && form.form !in definition.allowedForms) {
            violations += "${definition.name} is not available to the ${form.name} base form."
        }
        val missing = definition.requiresEvolutionIds - selectedIds
        if (missing.isNotEmpty()) violations += "${definition.name} requires ${missing.joinToString()}."
        if (!optionIsValid(choice, definition, rules)) violations += "${definition.name} has an invalid or missing option."
        if (choice.extraPoints !in 0..definition.maximumExtraPoints ||
            choice.extraPoints % definition.extraPointStep != 0
        ) violations += "${definition.name} has an invalid extra-point upgrade."
        if (choice.extraPoints > 0 && definition.id == "damage_reduction" && summonerLevel < 12) {
            violations += "Damage Reduction 10 requires summoner level 12."
        }
        if (definition.id == "large" && choice.extraPoints == 6 && summonerLevel < 13) {
            violations += "Huge requires summoner level 13."
        }
        if (definition.id == "damage_reduction" && !alignmentPermitsDamageReduction(character, choice.optionId)) {
            violations += "Damage Reduction must be bypassed by an alignment opposite the eidolon's alignment."
        }
    }

    choices.groupBy { it.evolutionId }.forEach { (id, selected) ->
        val definition = EidolonEvolutions.byId[id] ?: return@forEach
        if (!definition.repeatable && selected.size > 1) violations += "${definition.name} cannot be selected more than once."
        val duplicateOptions = selected.mapNotNull { it.optionId }.groupingBy { it }.eachCount().filterValues { it > 1 }
        if (duplicateOptions.isNotEmpty() && definition.optionType in setOf(
                EidolonEvolutionOptionType.ENERGY,
                EidolonEvolutionOptionType.SKILL,
                EidolonEvolutionOptionType.NATURAL_ATTACK,
            )
        ) violations += "${definition.name} cannot apply repeatedly to the same option."
    }
    val improvedArmorLimit = 1 + summonerLevel / 5
    if (choices.count { it.evolutionId == "improved_natural_armor" } > improvedArmorLimit) {
        violations += "Improved Natural Armor can be selected at most $improvedArmorLimit time(s) at this level."
    }
    choices.filter { it.evolutionId == "ability_increase" }.groupBy { it.optionId }.forEach { (ability, selected) ->
        val limit = 1 + summonerLevel / 6
        if (selected.size > limit) violations += "Ability Increase ($ability) can be selected at most $limit time(s)."
    }
    if (spent != evolutionPool) {
        violations += if (spent > evolutionPool) {
            "Evolution budget exceeded by ${spent - evolutionPool} point(s)."
        } else {
            "${evolutionPool - spent} evolution point(s) remain unspent."
        }
    }

    var size = when { huge -> Size.HUGE; large -> Size.LARGE; else -> form.size }
    val abilityModifiers = mutableMapOf<Ability, Int>()
    var naturalArmor = form.naturalArmorBonus
    val movement = form.movementSpeeds.toMutableMap()
    var attacks = form.naturalAttacks
    val special = mutableListOf<String>()
    val modifiers = mutableListOf<StatModifier>()
    var spellResistance: Int? = null
    fun addAbility(ability: Ability, amount: Int) {
        abilityModifiers[ability] = abilityModifiers.getOrDefault(ability, 0) + amount
    }

    if (large) {
        addAbility(Ability.STR, if (huge) 16 else 8)
        addAbility(Ability.CON, if (huge) 8 else 4)
        addAbility(Ability.DEX, if (huge) -4 else -2)
        naturalArmor += if (huge) 5 else 2
        modifiers += StatModifier(StatTarget.SKILL, if (huge) -4 else -2, "fly")
        modifiers += StatModifier(StatTarget.SKILL, if (huge) -8 else -4, "stealth")
        special += if (huge) "Huge evolution" else "Large evolution"
    }

    choices.filter { it.evolutionId == "ability_increase" }.forEach { choice ->
        runCatching { Ability.valueOf(choice.optionId.orEmpty()) }.getOrNull()?.let { addAbility(it, 2) }
    }

    val eidolonHitDice = (summonerLevel * 3 + 3) / 4
    fun finalScore(ability: Ability): Int = character.baseAbilityScores[ability] + abilityModifiers.getOrDefault(ability, 0)
    fun abilityModifier(ability: Ability): Int = Math.floorDiv(finalScore(ability) - 10, 2)

    val addedAttackCounters = mutableMapOf<String, Int>()
    choices.forEach { choice ->
        val definition = EidolonEvolutions.byId[choice.evolutionId] ?: return@forEach
        when (definition.id) {
            "ability_increase" -> Unit
            "improved_natural_armor" -> naturalArmor += 2
            "limbs" -> if (choice.optionId == "legs") movement[MovementMode.LAND] = (movement[MovementMode.LAND] ?: 0) + 10
            "climb" -> movement[MovementMode.CLIMB] = if (MovementMode.CLIMB !in movement) {
                movement[MovementMode.LAND] ?: 0
            } else movement.getValue(MovementMode.CLIMB) + 20
            "swim" -> movement[MovementMode.SWIM] = if (MovementMode.SWIM !in movement) {
                movement[MovementMode.LAND] ?: 0
            } else movement.getValue(MovementMode.SWIM) + 20
            "flight" -> {
                movement[MovementMode.FLY] = (movement[MovementMode.LAND] ?: 0) + choice.extraPoints * 20
                special += if (choice.optionId == "magic") "Magical flight (perfect)" else "Winged flight"
            }
            "burrow" -> movement[MovementMode.BURROW] = (movement[MovementMode.LAND] ?: 0) / 2
            "bite" -> {
                val existing = attacks.indexOfFirst { it.kind == NaturalAttackKind.BITE }
                if (existing >= 0) attacks = attacks.mapIndexed { i, attack ->
                    if (i == existing) attack.copy(strengthMultiplier = 1.5) else attack
                } else attacks = attacks + attack("eidolon_evolution_bite", "Bite", NaturalAttackKind.BITE, "1d6", "1d8", "2d6")
            }
            "claws" -> {
                val index = addedAttackCounters.merge("claws", 1, Int::plus) ?: 1
                attacks += attack("eidolon_evolution_claws_$index", "Claws", NaturalAttackKind.CLAW, "1d4", "1d6", "1d8", count = 2)
            }
            "pincers" -> {
                val index = addedAttackCounters.merge("pincers", 1, Int::plus) ?: 1
                attacks += attack("eidolon_evolution_pincers_$index", "Pincers", NaturalAttackKind.OTHER, "1d6", "1d8", "2d6", count = 2, role = NaturalAttackRole.SECONDARY)
            }
            "slam" -> {
                val index = addedAttackCounters.merge("slam", 1, Int::plus) ?: 1
                attacks += attack("eidolon_evolution_slam_$index", "Slam", NaturalAttackKind.SLAM, "1d8", "2d6", "2d8")
            }
            "sting" -> {
                val index = addedAttackCounters.merge("sting", 1, Int::plus) ?: 1
                attacks += attack("eidolon_evolution_sting_$index", "Sting", NaturalAttackKind.STING, "1d4", "1d6", "1d8")
            }
            "tail_slap" -> {
                val index = addedAttackCounters.merge("tail_slap", 1, Int::plus) ?: 1
                attacks += attack("eidolon_evolution_tail_slap_$index", "Tail Slap", NaturalAttackKind.TAIL, "1d6", "1d8", "2d6", role = NaturalAttackRole.SECONDARY)
            }
            "tentacle" -> {
                val index = addedAttackCounters.merge("tentacle", 1, Int::plus) ?: 1
                attacks += attack("eidolon_evolution_tentacle_$index", "Tentacle", NaturalAttackKind.TENTACLE, "1d4", "1d6", "1d8", role = NaturalAttackRole.SECONDARY)
            }
            "wing_buffet" -> attacks += attack("eidolon_evolution_wing_buffet", "Wing Buffet", NaturalAttackKind.WING, "1d4", "1d6", "1d8", count = 2, role = NaturalAttackRole.SECONDARY)
            "gore" -> attacks += attack("eidolon_evolution_gore", "Gore", NaturalAttackKind.GORE, "1d6", "1d8", "2d6")
            "improved_damage" -> attacks = attacks.map { attack ->
                if (attack.id == choice.optionId || attack.kind.name.equals(choice.optionId, true)) {
                    attack.copy(damageBySize = attack.damageBySize.mapValues { increaseNaturalAttackDamage(it.value) })
                } else attack
            }
            "reach" -> attacks = appendAttackNote(attacks, choice.optionId, "Reach +5 ft.")
            "pull" -> attacks = appendAttackNote(attacks, choice.optionId, "Pull 5 ft. after successful CMB")
            "push" -> attacks = appendAttackNote(attacks, choice.optionId, "Push 5 ft. after successful CMB")
            "grab" -> attacks = appendAttackNote(attacks, choice.optionId, "Grab; +4 CMB to grapple")
            "trip" -> attacks = appendAttackNote(attacks, choice.optionId ?: "BITE", "Trip on hit")
            "poison" -> attacks = appendAttackNote(
                attacks,
                choice.optionId,
                "Poison: Fort DC ${10 + eidolonHitDice / 2 + abilityModifier(Ability.CON)}; 1d4 ${if (choice.extraPoints >= 2) "Con" else "Str"}",
            )
            "energy_attacks" -> attacks = attacks.map { attack ->
                attack.copy(notes = listOf(attack.notes, "+1d6 ${choice.optionId?.lowercase()} damage").filter(String::isNotBlank).joinToString("; "))
            }
            "resistance" -> resistanceTarget(choice.optionId)?.let { target ->
                modifiers += StatModifier(target, when { summonerLevel >= 10 -> 15; summonerLevel >= 5 -> 10; else -> 5 })
            }
            "immunity" -> resistanceTarget(choice.optionId)?.let { modifiers += StatModifier(it, 30) }
            "skilled" -> choice.optionId?.let { modifiers += StatModifier(StatTarget.SKILL, 8, it, BonusType.RACIAL) }
            "tail" -> modifiers += StatModifier(StatTarget.SKILL, 2, "acrobatics", BonusType.RACIAL)
            "damage_reduction" -> modifiers += StatModifier(
                StatTarget.DAMAGE_REDUCTION,
                if (choice.extraPoints >= 2) 10 else 5,
                descriptor = choice.optionId,
            )
            "spell_resistance" -> spellResistance = 11 + summonerLevel
            "breath_weapon" -> special += "Breath weapon ${choice.optionId}: ${eidolonHitDice}d6, Reflex DC ${10 + eidolonHitDice / 2 + abilityModifier(Ability.CON)} half, ${1 + choice.extraPoints}/day"
            "fast_healing" -> special += "Fast healing ${1 + choice.extraPoints / 2}"
            else -> special += definition.name
        }
    }


    choices.filter { choice ->
        EidolonEvolutions.byId[choice.evolutionId]?.optionType == EidolonEvolutionOptionType.NATURAL_ATTACK
    }.forEach { choice ->
        if (!hasAttack(attacks, choice.optionId)) {
            violations += "${EidolonEvolutions.byId.getValue(choice.evolutionId).name} must select an existing natural attack."
        }
    }
    choices.firstOrNull { it.evolutionId == "wing_buffet" }?.let {
        if (choices.none { choice -> choice.evolutionId == "flight" && choice.optionId == "wings" }) {
            violations += "Wing Buffet requires winged flight."
        }
    }
    choices.filter { it.evolutionId == "poison" }.forEach { choice ->
        val target = attacks.firstOrNull { it.id == choice.optionId || it.kind.name.equals(choice.optionId, true) }
        if (target?.kind !in setOf(NaturalAttackKind.BITE, NaturalAttackKind.STING)) {
            violations += "Poison can apply only to a bite or sting attack."
        }
    }
    choices.firstOrNull { it.evolutionId == "swallow_whole" }?.let {
        val grabTargets = choices.filter { choice -> choice.evolutionId == "grab" }.mapNotNull { choice -> choice.optionId }
        if (attacks.none { attack ->
                attack.kind == NaturalAttackKind.BITE && grabTargets.any { target -> target == attack.id || target.equals("BITE", true) }
            }
        ) violations += "Swallow Whole requires grab applied to a bite attack."
    }
    choices.filter { it.evolutionId == "pull" }.forEach { choice ->
        val hasReachEvolution = choices.any { it.evolutionId == "reach" && it.optionId == choice.optionId }
        val hasFreeBiteReach = form.freeEvolutionIds.contains("reach_bite") &&
            attacks.any { it.kind == NaturalAttackKind.BITE && (it.id == choice.optionId || choice.optionId.equals("BITE", true)) }
        val hasLargeBipedReach = size >= Size.LARGE && form.form == com.grimlore.app.model.EidolonBaseForm.BIPED
        if (!hasReachEvolution && !hasFreeBiteReach && !hasLargeBipedReach) {
            violations += "Pull requires an attack with at least 10 feet of reach."
        }
    }
    if (choices.any { it.evolutionId == "magic_attacks" }) {
        val alignmentNote = if (summonerLevel >= 10) " and the eidolon's alignment" else ""
        attacks = attacks.map { attack ->
            attack.copy(notes = listOf(attack.notes, "Counts as magic$alignmentNote for overcoming DR").filter(String::isNotBlank).joinToString("; "))
        }
    }

    val attackCount = attacks.sumOf { it.count } + if (choices.any { it.evolutionId == "rake" }) 1 else 0
    if (attackCount > maximumNaturalAttacks) {
        violations += "Natural attack maximum exceeded: $attackCount selected, $maximumNaturalAttacks allowed."
    }

    return EidolonEvolutionResolution(
        size = size,
        abilityModifiers = abilityModifiers,
        naturalArmorBonus = naturalArmor,
        movementSpeeds = movement,
        naturalAttacks = attacks,
        specialAbilities = special.distinct(),
        modifiers = modifiers,
        spellResistance = spellResistance,
        budget = EidolonEvolutionBudget(evolutionPool, spent, violations.distinct()),
    )
}

fun eidolonEvolutionOptionIds(
    definition: EidolonEvolutionDef,
    currentAttacks: List<NaturalAttackDef>,
    rules: RulesDatabase,
): List<Pair<String, String?>> = when (definition.optionType) {
    EidolonEvolutionOptionType.NONE -> listOf("No additional choice" to null)
    EidolonEvolutionOptionType.ABILITY -> Ability.entries.map { it.name to it.name }
    EidolonEvolutionOptionType.ENERGY -> EnergyType.entries.map { it.name.lowercase().replaceFirstChar(Char::uppercase) to it.name }
    EidolonEvolutionOptionType.SKILL -> rules.skills.values.sortedBy { it.name }.map { it.name to it.id }
    EidolonEvolutionOptionType.NATURAL_ATTACK -> currentAttacks.map { it.name to it.id }.distinct()
    EidolonEvolutionOptionType.LIMB_TYPE -> listOf("Arms" to "arms", "Legs" to "legs")
    EidolonEvolutionOptionType.ALIGNMENT -> listOf("Chaotic" to "chaotic", "Evil" to "evil", "Good" to "good", "Lawful" to "lawful")
    EidolonEvolutionOptionType.FLIGHT_TYPE -> listOf("Wings" to "wings", "Magic (+2 points)" to "magic")
    EidolonEvolutionOptionType.BREATH_WEAPON -> listOf("acid", "cold", "electricity", "fire").flatMap { energy ->
        listOf("${energy.replaceFirstChar(Char::uppercase)} cone" to "$energy:cone", "${energy.replaceFirstChar(Char::uppercase)} line" to "$energy:line")
    }
}

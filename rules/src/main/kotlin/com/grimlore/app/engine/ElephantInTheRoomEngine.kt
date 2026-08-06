package com.grimlore.app.engine

import com.grimlore.app.content.ELEPHANT_ROGUE_FINESSE_GROUP_SELECTION
import com.grimlore.app.content.CORE_WEAPON_SELECTION_PREFIX
import com.grimlore.app.content.usesElephantInTheRoomRules
import com.grimlore.app.model.HandSlot
import com.grimlore.app.model.Ability
import com.grimlore.app.model.Character
import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.RulesDatabase

/** BAB-scaled magnitude shared by Risky Strike and Defensive Stance. */
fun elephantCombatOptionStep(baseAttackBonus: Int): Int = when {
    baseAttackBonus < 1 -> 0
    baseAttackBonus < 4 -> 1
    else -> 1 + (baseAttackBonus / 4)
}

/** Risky Strike damage after the source's off-hand/two-handed multipliers. */
fun elephantRiskyStrikeWeaponDamageBonus(
    step: Int,
    melee: Boolean,
    handSlot: HandSlot?,
): Int = when {
    step <= 0 -> 0
    handSlot == HandSlot.BOTH -> step * 3
    melee && handSlot == HandSlot.OFF -> step
    else -> step * 2
}

/** Greater Two-Weapon Fighting's consolidated off-hand sequence. */
fun elephantGreaterTwoWeaponOffHandBonuses(baseAttackBonus: Int): List<Int> = when {
    baseAttackBonus < 1 -> emptyList()
    baseAttackBonus < 6 -> listOf(baseAttackBonus)
    baseAttackBonus < 11 -> listOf(baseAttackBonus, baseAttackBonus - 5)
    else -> listOf(baseAttackBonus, baseAttackBonus - 5, baseAttackBonus - 10)
}

/** Core two-weapon penalties after Elephant's consolidated feat chain. */
fun elephantTwoWeaponPenalty(
    hasTwoWeaponFighting: Boolean,
    offHandIsLight: Boolean,
    handSlot: HandSlot?,
): Int = when {
    handSlot == HandSlot.BOTH -> 0
    hasTwoWeaponFighting -> if (offHandIsLight) -2 else -4
    handSlot == HandSlot.OFF -> if (offHandIsLight) -8 else -10
    else -> if (offHandIsLight) -4 else -6
}

/** Attack ability after Elephant's baseline finesse/agile equipment rewrite. */
fun elephantWeaponAttackAbility(
    weapon: ItemDef.Weapon,
    strengthModifier: Int,
    dexterityModifier: Int,
    elephantRules: Boolean,
    hasWeaponFinesse: Boolean = false,
): Ability = when {
    weapon.rangeIncrementFeet != null -> Ability.DEX
    (elephantRules || hasWeaponFinesse) &&
        (weapon.finesse || weapon.agile || weapon.name.lowercase() in CORE_FINESSE_WEAPON_NAMES) &&
        dexterityModifier > strengthModifier -> Ability.DEX
    else -> Ability.STR
}

/** Core Weapon Finesse covers light weapons plus this named exception set. The imported mundane
 * item rows predate the finesse flag, so retain the authoritative Core list at the consumer. */
private val CORE_FINESSE_WEAPON_NAMES = setOf(
    "gauntlet", "spiked gauntlet", "dagger", "punching dagger", "spiked armor",
    "light shield", "light spiked shield", "sap", "short sword", "kama", "nunchaku",
    "sai", "siangham", "light mace", "sickle", "throwing axe", "light pick", "handaxe",
    "light hammer", "kukri", "starknife", "unarmed strike", "rapier", "spiked chain", "whip",
    "elven curve blade",
)

data class ElephantWeaponGroupBonuses(
    val attack: Int = 0,
    val damage: Int = 0,
    val doublesCriticalRange: Boolean = false,
)

/** Bonuses from Elephant feats that select a fighter weapon group instead of one weapon. */
fun elephantWeaponGroupBonuses(
    character: Character,
    weapon: ItemDef.Weapon,
    rules: RulesDatabase,
): ElephantWeaponGroupBonuses {
    if (weapon.weaponGroups.isEmpty()) return ElephantWeaponGroupBonuses()
    var attack = 0
    var damage = 0
    var critical = false
    val choices = effectiveFeatChoices(character)
    fun matchesWeapon(optionId: String?): Boolean = when {
        optionId == null -> false
        optionId.startsWith(CORE_WEAPON_SELECTION_PREFIX) ->
            optionId.removePrefix(CORE_WEAPON_SELECTION_PREFIX) == weapon.id
        else -> optionId in weapon.weaponGroups
    }
    fun has(featId: String, groupId: String): Boolean = choices.any {
        it.featId == featId && it.optionId == groupId
    }
    choices.forEach { choice ->
        val selectedGroup = choice.optionId ?: return@forEach
        if (!matchesWeapon(selectedGroup)) return@forEach
        when (choice.featId) {
            "weapon_focus" -> attack += 1
            "greater_weapon_focus" -> if (has("weapon_focus", selectedGroup)) attack += 1
            "weapon_specialization" -> if (has("weapon_focus", selectedGroup)) damage += 2
            "greater_weapon_specialization" -> if (
                has("greater_weapon_focus", selectedGroup) && has("weapon_specialization", selectedGroup)
            ) damage += 2
            "improved_critical" -> critical = true
        }
    }
    val mythicTier = character.mythicTiers.size
    character.mythicTiers.forEach { choice ->
        val selectedGroup = choice.mythicFeatOptionId ?: return@forEach
        if (!matchesWeapon(selectedGroup)) return@forEach
        when (choice.mythicFeatChoice) {
            "mythic_weapon_focus" -> {
                if (has("weapon_focus", selectedGroup)) attack += 1
                if (has("greater_weapon_focus", selectedGroup)) attack += 1
            }
            "mythic_weapon_specialization" -> if (has("weapon_specialization", selectedGroup)) {
                damage += mythicTier / 2
            }
        }
    }
    return ElephantWeaponGroupBonuses(attack, damage, critical)
}

/** Dexterity-to-damage from Mythic Weapon Finesse. The mythic feat enhances the ordinary feat;
 * it therefore applies only to weapons that the ordinary Weapon Finesse attack rule accepts. */
fun mythicWeaponFinesseDamageBonus(
    character: Character,
    weapon: ItemDef.Weapon,
    strengthModifier: Int,
    dexterityModifier: Int,
    handSlot: HandSlot?,
): Int? {
    val hasBase = effectiveFeatChoices(character).any { it.featId == "weapon_finesse" }
    val hasMythic = character.mythicTiers.any { it.mythicFeatChoice == "mythic_weapon_finesse" }
    val finesseWeapon = weapon.finesse || weapon.agile || weapon.name.lowercase() in CORE_FINESSE_WEAPON_NAMES
    if (!hasBase || !hasMythic || !finesseWeapon || dexterityModifier <= strengthModifier) return null
    val multiplier = when (handSlot) {
        HandSlot.BOTH -> 1.5
        HandSlot.OFF -> 0.5
        else -> 1.0
    }
    return kotlin.math.floor(dexterityModifier * multiplier).toInt()
}

/** Legal option ids for feats whose prerequisites are tied to the same selected weapon group. */
fun elephantLegalWeaponGroupOptions(
    featId: String,
    character: Character,
    sheet: com.grimlore.app.model.CharacterSheet,
    rules: RulesDatabase,
): Set<String>? {
    val choices = effectiveFeatChoices(character)
    fun groupsFor(selectedFeatId: String): Set<String> = choices
        .filter { it.featId == selectedFeatId }
        .mapNotNull { it.optionId }
        .toSet()
    val proficientGroups by lazy {
        rules.items.values.filterIsInstance<ItemDef.Weapon>()
            .filter { elephantIsProficientWithWeapon(character, sheet, it, rules) }
            .flatMap { it.weaponGroups }
            .toSet()
    }
    val coreWeaponOptions by lazy {
        rules.selectableOptions.values.filter { it.poolId == "feat_weapon" }.associateBy { option ->
            option.id.removePrefix(CORE_WEAPON_SELECTION_PREFIX)
        }
    }
    fun coreSelectionsFor(selectedFeatId: String): Set<String> = choices
        .filter { it.featId == selectedFeatId && it.optionId?.startsWith(CORE_WEAPON_SELECTION_PREFIX) == true }
        .mapNotNull { it.optionId }
        .toSet()
    if (!rules.usesElephantInTheRoomRules()) {
        val proficientWeaponIds = coreWeaponOptions.keys.filterTo(mutableSetOf()) { weaponId ->
            val weapon = rules.items[weaponId] as? ItemDef.Weapon ?: return@filterTo false
            isProficientWithWeapon(sheet, weapon) || choices.any { choice ->
                choice.optionId == "$CORE_WEAPON_SELECTION_PREFIX$weaponId" &&
                    choice.featId in setOf("martial_weapon_proficiency", "exotic_weapon_proficiency")
            }
        }
        fun optionsForWeaponIds(ids: Set<String>): Set<String> = ids.mapTo(mutableSetOf()) {
            "$CORE_WEAPON_SELECTION_PREFIX$it"
        }
        return when (featId) {
            "martial_weapon_proficiency" -> coreWeaponOptions.keys.filterTo(mutableSetOf()) {
                (rules.items[it] as? ItemDef.Weapon)?.proficiency == com.grimlore.app.model.WeaponProficiency.MARTIAL
            }.let(::optionsForWeaponIds)
            "exotic_weapon_proficiency" -> coreWeaponOptions.keys.filterTo(mutableSetOf()) {
                (rules.items[it] as? ItemDef.Weapon)?.proficiency == com.grimlore.app.model.WeaponProficiency.EXOTIC
            }.let(::optionsForWeaponIds)
            "weapon_focus", "improved_critical" -> optionsForWeaponIds(proficientWeaponIds)
            "greater_weapon_focus", "weapon_specialization" -> coreSelectionsFor("weapon_focus")
            "greater_weapon_specialization" ->
                coreSelectionsFor("greater_weapon_focus") intersect coreSelectionsFor("weapon_specialization")
            else -> null
        }
    }
    return when (featId) {
        "weapon_proficiency" -> rules.selectableOptions.values
            .filter { it.poolId == "fighter_weapon_training_group" }
            .map { it.id }
            .toSet()
        "weapon_focus", "improved_critical" -> proficientGroups
        "greater_weapon_focus", "weapon_specialization" -> groupsFor("weapon_focus")
        "greater_weapon_specialization" -> groupsFor("weapon_specialization") intersect groupsFor("greater_weapon_focus")
        "point_blank_master" -> groupsFor("weapon_specialization") intersect setOf("bows", "crossbows", "thrown")
        "rapid_reload" -> buildSet {
            if ("crossbows" in proficientGroups) add("elephant_rapid_reload_crossbows")
            if ("thrown" in proficientGroups) add("elephant_rapid_reload_thrown")
        }
        else -> null
    }
}

/** Standard class proficiency plus Elephant's group-based Weapon Proficiency feat. */
fun elephantIsProficientWithWeapon(
    character: Character,
    sheet: com.grimlore.app.model.CharacterSheet,
    weapon: ItemDef.Weapon,
    rules: RulesDatabase,
): Boolean {
    if (isProficientWithWeapon(sheet, weapon)) return true
    return effectiveFeatChoices(character).any { choice ->
        (choice.featId == "weapon_proficiency" && choice.optionId in weapon.weaponGroups) ||
            (choice.featId in setOf("martial_weapon_proficiency", "exotic_weapon_proficiency") &&
                choice.optionId == "$CORE_WEAPON_SELECTION_PREFIX${weapon.id}")
    }
}

/** Unchained rogue finesse training changes melee damage to Dexterity for each selected group. */
fun elephantRogueFinesseDamageBonus(
    character: Character,
    weapon: ItemDef.Weapon,
    dexterityModifier: Int,
): Int? {
    if (!weapon.finesse && !weapon.agile) return null
    val selectedGroups = character.levels.flatMap { level ->
        level.selections[ELEPHANT_ROGUE_FINESSE_GROUP_SELECTION].orEmpty().keys
    }.toSet()
    return if (selectedGroups.any { it in weapon.weaponGroups }) dexterityModifier else null
}

fun elephantCriticalRange(criticalRange: String, doubles: Boolean): String {
    if (!doubles) return criticalRange
    val match = Regex("^(\\d+)(?:-(\\d+))?/(.+)$").matchEntire(criticalRange.trim()) ?: return criticalRange
    val lower = match.groupValues[1].toInt()
    val multiplier = match.groupValues[3]
    val currentThreatCount = 21 - lower
    val doubledLower = (21 - currentThreatCount * 2).coerceAtLeast(2)
    return if (doubledLower == 20) "20/$multiplier" else "$doubledLower-20/$multiplier"
}

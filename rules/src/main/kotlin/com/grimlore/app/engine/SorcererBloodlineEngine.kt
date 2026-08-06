package com.grimlore.app.engine

import com.grimlore.app.content.SorcererBloodlines
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.NaturalAttackDef
import com.grimlore.app.model.NaturalAttackKind
import com.grimlore.app.model.NaturalAttackRole
import com.grimlore.app.model.Size
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Core Rulebook sorcerer bloodline power resolution (6th Printing, pp. 71-77, verified via direct
 * PDF extraction, not memory). Mirrors [BloodragerBloodlineEngine]'s architecture: bloodline
 * powers are constant (not gated behind any toggle, unlike bloodrager's while-raging powers -
 * sorcerer bloodline powers are always on once gained).
 *
 * Partial-core scope, matching the precedent set by `InvestigatorEngine.kt`/`InquisitorEngine.kt`:
 * flat/always-applicable numeric bonuses and natural attacks. Resource-pool abilities that deal
 * variable damage or grant a situational action (rays, breath weapons, touch attacks, teleport-like
 * escapes, rerolls) are documented in comments rather than turned into permanent sheet modifiers -
 * they need an encounter-action resolver this project doesn't have yet. "Immunity" bloodline
 * powers are approximated as resistance 30 (no immunity StatTarget exists), matching the exact
 * approximation already used throughout `BloodragerBloodlineEngine`.
 */
object SorcererBloodlineEngine {

    fun sorcererLevel(character: Character): Int =
        character.levels.count { it.classId == "sorcerer" }

    /** Blood of Dragons stacks every Dragon Disciple level with Sorcerer for bloodline powers. */
    fun effectiveBloodlineLevel(character: Character): Int =
        sorcererLevel(character) + character.levels.count { it.classId == "dragon_disciple" }

    fun selectedBloodlineKey(character: Character): String? {
        val optionId = character.levels
            .flatMap { it.selections[SorcererBloodlines.BLOODLINE_SELECTION].orEmpty().keys }
            .firstOrNull()
            ?: return "draconic".takeIf { character.levels.any { it.classId == "dragon_disciple" } }
        return SorcererBloodlines.bloodlineKeyFromOptionId(optionId)
    }

    fun selectedDragonType(character: Character): String? =
        character.levels
            .flatMap { it.selections[SorcererBloodlines.DRAGON_TYPE_SELECTION].orEmpty().keys }
            .firstOrNull()
            ?.removePrefix("sorcerer_dragon_")

    fun selectedElement(character: Character): String? =
        character.levels
            .flatMap { it.selections[SorcererBloodlines.ELEMENT_SELECTION].orEmpty().keys }
            .firstOrNull()
            ?.removePrefix("sorcerer_element_")

    private data class EnergyProfile(val resistTarget: StatTarget, val label: String)

    private val dragonEnergy: Map<String, EnergyProfile> = mapOf(
        "black" to EnergyProfile(StatTarget.RESISTANCE_ACID, "acid"),
        "blue" to EnergyProfile(StatTarget.RESISTANCE_ELECTRICITY, "electricity"),
        "green" to EnergyProfile(StatTarget.RESISTANCE_ACID, "acid"),
        "red" to EnergyProfile(StatTarget.RESISTANCE_FIRE, "fire"),
        "white" to EnergyProfile(StatTarget.RESISTANCE_COLD, "cold"),
        "brass" to EnergyProfile(StatTarget.RESISTANCE_FIRE, "fire"),
        "bronze" to EnergyProfile(StatTarget.RESISTANCE_ELECTRICITY, "electricity"),
        "copper" to EnergyProfile(StatTarget.RESISTANCE_ACID, "acid"),
        "gold" to EnergyProfile(StatTarget.RESISTANCE_FIRE, "fire"),
        "silver" to EnergyProfile(StatTarget.RESISTANCE_COLD, "cold"),
    )

    private val elementalEnergy: Map<String, EnergyProfile> = mapOf(
        "air" to EnergyProfile(StatTarget.RESISTANCE_ELECTRICITY, "electricity"),
        "earth" to EnergyProfile(StatTarget.RESISTANCE_ACID, "acid"),
        "fire" to EnergyProfile(StatTarget.RESISTANCE_FIRE, "fire"),
        "water" to EnergyProfile(StatTarget.RESISTANCE_COLD, "cold"),
    )

    /** Full modifier set for the character's selected bloodline at their current sorcerer level. */
    fun resolveModifiers(character: Character): List<StatModifier> {
        val level = effectiveBloodlineLevel(character)
        if (level <= 0) return emptyList()
        val key = selectedBloodlineKey(character) ?: return emptyList()
        return when (key) {
            "aberrant" -> aberrant(level)
            "abyssal" -> abyssal(level)
            "arcane" -> emptyList() // Entirely resource/action-based (arcane bond, metamagic adept, new arcana, school power, apotheosis) - no always-on flat bonus in the book text.
            "celestial" -> celestial(level)
            "destined" -> destined(level)
            "draconic" -> draconic(level, selectedDragonType(character))
            "elemental" -> elemental(level, selectedElement(character))
            "fey" -> fey(level)
            "infernal" -> infernal(level)
            "undead" -> undead(level)
            else -> emptyList()
        }
    }

    /** Aberrant's Alien Resistance (15th): SR = level + 10. Not a StatModifier - CharacterSheet.spellResistance is a raw field. */
    fun spellResistance(character: Character): Int? {
        val level = effectiveBloodlineLevel(character)
        if (level < 15) return null
        if (selectedBloodlineKey(character) != "aberrant") return null
        return level + 10
    }

    /** Abyssal (1st) / Draconic (1st) claws. Rounds/day = 3 + Cha mod; not consecutive. */
    fun clawsRoundsPerDay(character: Character, chaModifier: Int): Int {
        val level = effectiveBloodlineLevel(character)
        val key = selectedBloodlineKey(character)
        if (level < 1 || (key != "abyssal" && key != "draconic")) return 0
        return (3 + chaModifier).coerceAtLeast(0)
    }

    fun naturalAttacks(character: Character): List<NaturalAttackDef> {
        val level = effectiveBloodlineLevel(character)
        if (level < 1) return emptyList()
        return when (selectedBloodlineKey(character)) {
            "abyssal" -> listOf(claws("abyssal", level, flaming = level >= 11))
            "draconic" -> {
                val energy = selectedDragonType(character)?.let { dragonEnergy[it]?.label }
                listOf(claws("draconic", level, energyExtra = if (level >= 11) energy else null))
            }
            else -> emptyList()
        }
    }

    private fun clawDamage(level: Int): Map<Size, String> {
        val med = if (level >= 7) "1d6" else "1d4"
        val small = if (level >= 7) "1d4" else "1d3"
        return mapOf(
            Size.FINE to "1", Size.DIMINUTIVE to "1", Size.TINY to "1d2",
            Size.SMALL to small, Size.MEDIUM to med,
            Size.LARGE to if (level >= 7) "1d8" else "1d6",
            Size.HUGE to if (level >= 7) "2d6" else "1d8",
            Size.GARGANTUAN to "2d8", Size.COLOSSAL to "3d6",
        )
    }

    private fun claws(bloodline: String, level: Int, flaming: Boolean = false, energyExtra: String? = null): NaturalAttackDef {
        val extra = when {
            flaming -> " +1d6 fire"
            energyExtra != null -> " +1d6 $energyExtra"
            else -> ""
        }
        val magic = if (level >= 5) " (magic)" else ""
        return NaturalAttackDef(
            id = "sorcerer_${bloodline}_claws",
            name = "Claws$magic$extra",
            kind = NaturalAttackKind.CLAW,
            count = 2,
            role = NaturalAttackRole.PRIMARY,
            damageBySize = clawDamage(level),
            damageTypes = setOf("slashing"),
        )
    }

    // -------------------------------------------------------------------------
    // Per-bloodline always-on modifiers
    // -------------------------------------------------------------------------

    private fun aberrant(level: Int): List<StatModifier> = buildList {
        // Acidic Ray (1st, resource+action), Long Limbs (3rd, touch-attack reach), Unusual Anatomy
        // (9th, 25%/50% crit/sneak ignore chance) have no matching StatTarget/mechanic - text only.
        // Alien Resistance (15th) is spell resistance - see spellResistance(), not a StatModifier.
        if (level >= 20) {
            add(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "-"))
            // Immunity to critical hits/sneak attack has no StatTarget - text only.
        }
    }

    private fun abyssal(level: Int): List<StatModifier> = buildList {
        if (level >= 3) {
            add(StatModifier(StatTarget.RESISTANCE_ELECTRICITY, if (level >= 9) 10 else 5))
            add(StatModifier(StatTarget.SAVE_FORTITUDE, if (level >= 9) 4 else 2, condition = ModifierCondition.AGAINST_POISON))
        }
        if (level >= 9) {
            val str = when {
                level >= 17 -> 6
                level >= 13 -> 4
                else -> 2
            }
            add(StatModifier(StatTarget.ABILITY_STR, str, bonusType = BonusType.INHERENT))
        }
        if (level >= 20) {
            add(StatModifier(StatTarget.RESISTANCE_ACID, 10))
            add(StatModifier(StatTarget.RESISTANCE_COLD, 10))
            add(StatModifier(StatTarget.RESISTANCE_FIRE, 10))
            add(StatModifier(StatTarget.RESISTANCE_ELECTRICITY, 30)) // immunity stand-in
            // Poison immunity and telepathy have no StatTarget - text only.
        }
    }

    private fun celestial(level: Int): List<StatModifier> = buildList {
        if (level >= 3) {
            val r = if (level >= 9) 10 else 5
            add(StatModifier(StatTarget.RESISTANCE_ACID, r))
            add(StatModifier(StatTarget.RESISTANCE_COLD, r))
        }
        if (level >= 20) {
            add(StatModifier(StatTarget.RESISTANCE_ACID, 30)) // immunity stand-in
            add(StatModifier(StatTarget.RESISTANCE_COLD, 30)) // immunity stand-in
            add(StatModifier(StatTarget.RESISTANCE_ELECTRICITY, 10))
            add(StatModifier(StatTarget.RESISTANCE_FIRE, 10))
            add(StatModifier(StatTarget.SAVE_FORTITUDE, 4, condition = ModifierCondition.AGAINST_POISON))
            // Petrification immunity has no StatTarget - text only.
        }
    }

    /** Fated: +1 luck at 3rd, +1 every 4 levels from 7th, capped +5 at 19th (verified against the book's own worked example). */
    fun fatedBonus(level: Int): Int = when {
        level < 3 -> 0
        level < 7 -> 1
        else -> (2 + (level - 7) / 4).coerceAtMost(5)
    }

    private fun destined(level: Int): List<StatModifier> = buildList {
        val bonus = fatedBonus(level)
        if (bonus <= 0) return@buildList
        add(StatModifier(StatTarget.SAVE_FORTITUDE, bonus, bonusType = BonusType.LUCK))
        add(StatModifier(StatTarget.SAVE_REFLEX, bonus, bonusType = BonusType.LUCK))
        add(StatModifier(StatTarget.SAVE_WILL, bonus, bonusType = BonusType.LUCK))
        // AC luck bonus applies only during surprise rounds / while unaware of an attack -
        // FLAT_FOOTED is the closest existing condition to "unaware of an attack".
        add(StatModifier(StatTarget.ARMOR_CLASS, bonus, bonusType = BonusType.LUCK, condition = ModifierCondition.FLAT_FOOTED))
        add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, bonus, bonusType = BonusType.LUCK, condition = ModifierCondition.FLAT_FOOTED))
    }

    private fun draconic(level: Int, dragonType: String?): List<StatModifier> = buildList {
        val energy = dragonType?.let { dragonEnergy[it] }
        if (level >= 3) {
            val nat = when {
                level >= 15 -> 4
                level >= 9 -> 2
                else -> 1
            }
            add(StatModifier(StatTarget.ARMOR_CLASS, nat, bonusType = BonusType.NATURAL_ARMOR))
            add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, nat, bonusType = BonusType.NATURAL_ARMOR))
            if (energy != null) {
                add(StatModifier(energy.resistTarget, if (level >= 9) 10 else 5))
            }
        }
        if (level >= 20 && energy != null) {
            add(StatModifier(energy.resistTarget, 30)) // immunity stand-in
            // Paralysis/sleep immunity and blindsense have no StatTarget - text only.
        }
    }

    private fun elemental(level: Int, elementType: String?): List<StatModifier> = buildList {
        val energy = elementType?.let { elementalEnergy[it] }
        if (level >= 3 && energy != null) {
            add(StatModifier(energy.resistTarget, if (level >= 9) 20 else 10))
        }
        if (level >= 15 && elementType == "fire") {
            // Only fire's "+30 ft base speed" maps onto the existing SPEED target; air/earth/water
            // grant fly/burrow/swim movement types this project doesn't model as separate fields yet.
            add(StatModifier(StatTarget.SPEED, 30, bonusType = BonusType.ENHANCEMENT))
        }
        if (level >= 20 && energy != null) {
            add(StatModifier(energy.resistTarget, 30)) // immunity stand-in
            // Sneak attack/critical hit immunity has no StatTarget - text only.
        }
    }

    private fun fey(level: Int): List<StatModifier> = buildList {
        if (level >= 20) {
            add(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "cold iron"))
            // Poison immunity has no StatTarget - text only.
        }
    }

    private fun infernal(level: Int): List<StatModifier> = buildList {
        if (level >= 3) {
            add(StatModifier(StatTarget.RESISTANCE_FIRE, if (level >= 9) 10 else 5))
            add(StatModifier(StatTarget.SAVE_FORTITUDE, if (level >= 9) 4 else 2, condition = ModifierCondition.AGAINST_POISON))
        }
        if (level >= 20) {
            add(StatModifier(StatTarget.RESISTANCE_ACID, 10))
            add(StatModifier(StatTarget.RESISTANCE_COLD, 10))
            add(StatModifier(StatTarget.RESISTANCE_FIRE, 30)) // immunity stand-in
            // Poison immunity and 60-ft darkvision have no StatTarget - text only.
        }
    }

    private fun undead(level: Int): List<StatModifier> = buildList {
        if (level >= 3) {
            add(StatModifier(StatTarget.RESISTANCE_COLD, if (level >= 9) 10 else 5))
            // "DR 5/- (10/- at 9th) against nonlethal damage only" can't be represented - the
            // descriptor field is a bypass type, not a damage-type restriction.
        }
        if (level >= 20) {
            add(StatModifier(StatTarget.RESISTANCE_COLD, 30)) // immunity stand-in
            add(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "-"))
            // Real text is "+4 vs spells/SLAs cast by undead specifically" - broader than this
            // condition (any spell-or-supernatural source), same approximation already used by
            // BloodragerBloodlineEngine's own undead bloodline for the identical clause.
            add(StatModifier(StatTarget.SAVE_WILL, 4, condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL))
            // Nonlethal/paralysis/sleep immunity has no StatTarget - text only.
        }
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.BloodragerBloodlines
import com.grimlore.app.content.BloodragerClass
import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.NaturalAttackDef
import com.grimlore.app.model.NaturalAttackKind
import com.grimlore.app.model.NaturalAttackRole
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.Size
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * In-depth mechanical resolution for bloodrager bloodline powers.
 *
 * Sheet-applicable pieces (modifiers, natural attacks, tracked uses) are modeled here.
 * Pure action/SLA text remains on ClassFeatureDef descriptions.
 */
object BloodragerBloodlineEngine {

    data class EnergyProfile(val resistTarget: StatTarget, val damageLabel: String)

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

    fun bloodragerLevel(character: Character): Int =
        character.levels.count { it.classId == "bloodrager" }

    fun bloodrageActive(character: Character): Boolean =
        character.activeEffects.any { it.active && it.effectId == BloodragerClass.BLOODRAGE_EFFECT_ID }

    fun selectedBloodlineKey(character: Character): String? {
        val optionId = character.levels
            .flatMap { it.selections[BloodragerBloodlines.BLOODLINE_SELECTION].orEmpty().keys }
            .firstOrNull() ?: return null
        return BloodragerBloodlines.bloodlineKeyFromOptionId(optionId)
    }

    /** Crossblooded second bloodline key, if selected. */
    fun selectedSecondaryBloodlineKey(character: Character): String? {
        val optionId = character.levels
            .flatMap {
                it.selections[BloodragerArchetypeEngine.CROSSBLOODED_SECOND_BLOODLINE].orEmpty().keys
            }
            .firstOrNull() ?: return null
        return BloodragerBloodlines.bloodlineKeyFromOptionId(optionId)
    }

    /**
     * Active bloodline keys for sheet resolution: primary always; secondary if crossblooded.
     * Primalist-suppressed tiers skip that tier's power modifiers.
     */
    fun activeBloodlineKeys(character: Character): List<String> {
        val primary = selectedBloodlineKey(character) ?: return emptyList()
        val secondary = selectedSecondaryBloodlineKey(character)
        return if (
            secondary != null &&
            BloodragerArchetypeEngine.has(character, BloodragerArchetypeEngine.CROSSBLOODED_ID)
        ) {
            listOf(primary, secondary).distinct()
        } else {
            listOf(primary)
        }
    }

    fun selectedDragonType(character: Character): String? =
        character.levels
            .flatMap { it.selections[BloodragerBloodlines.DRAGON_TYPE_SELECTION].orEmpty().keys }
            .firstOrNull()
            ?.removePrefix("bloodrager_dragon_")

    fun selectedElementalType(character: Character): String? =
        character.levels
            .flatMap { it.selections[BloodragerBloodlines.ELEMENTAL_TYPE_SELECTION].orEmpty().keys }
            .firstOrNull()
            ?.removePrefix("bloodrager_elemental_")

    /** Whether a bloodline power tier applies for this character (primalist / crossblooded). */
    private fun powerTierActive(character: Character, bloodlineKey: String, tier: Int): Boolean {
        val suppressed = BloodragerArchetypeEngine.primalistSuppressedPowerLevels(character)
        if (tier in suppressed) return false
        if (!BloodragerArchetypeEngine.has(character, BloodragerArchetypeEngine.CROSSBLOODED_ID)) {
            return true
        }
        // Crossblooded: both 1st-level powers; later tiers only the chosen bloodline.
        if (tier == 1) return true
        val chosen = BloodragerArchetypeEngine.crossbloodedPowerBloodlineAt(character, tier)
            ?: selectedBloodlineKey(character)
        return chosen == bloodlineKey
    }

    /**
     * Full bloodline modifier set: constant capstones always; bloodraging powers only while raging.
     * Caller already applied base bloodrage Str/Con/Will/AC; this adds bloodline deltas on top.
     * Honors primalist rage-power trades and crossblooded dual bloodlines.
     */
    fun resolveModifiers(
        character: Character,
        features: Set<String>,
        bloodrageActive: Boolean,
    ): List<StatModifier> = buildList {
        val level = bloodragerLevel(character)
        if (level <= 0) return@buildList
        val keys = activeBloodlineKeys(character)
        if (keys.isEmpty()) return@buildList
        val raging = bloodrageActive

        keys.forEach { key ->
            BloodragerBloodlines.specs.firstOrNull { it.key == key }?.powers?.forEach { power ->
                if (power.level > level) return@forEach
                if (!powerTierActive(character, key, power.level)) return@forEach
                if (power.whileBloodraging && !raging) return@forEach
                if (!power.whileBloodraging || raging) addAll(power.modifiers)
            }
            if (powerTierActive(character, key, 1) || level >= 4) {
                // Per-key matrix; filter internal levels via powerTierActive where needed.
                addAll(resolveKeyModifiers(character, key, level, raging, features))
            }
        }
    }

    private fun resolveKeyModifiers(
        character: Character,
        key: String,
        level: Int,
        raging: Boolean,
        features: Set<String>,
    ): List<StatModifier> {
        // Capstone (20) and tier gates: skip entire key matrix only when no tiers apply.
        fun t(tier: Int) = powerTierActive(character, key, tier)
        // Rebuild with tier-aware wrappers for major level gates.
        return when (key) {
            "aberrant" -> if (t(4) || t(20)) aberrant(level, raging).filter {
                // coarse: keep all if any relevant tier
                true
            } else emptyList()
            "abyssal" -> if (t(1) || t(8) || t(12) || t(16) || t(20)) abyssal(level, raging, features) else emptyList()
            "aquatic" -> if (t(1) || t(4) || t(8) || t(12) || t(20)) aquatic(level, raging) else emptyList()
            "arcane" -> if (t(1) || t(12)) arcane(level, raging) else emptyList()
            "black_blood" -> if (t(1) || t(8) || t(12) || t(20)) blackBlood(level, raging) else emptyList()
            "celestial" -> if (t(4) || t(8) || t(16) || t(20)) celestial(level, raging) else emptyList()
            "destined" -> if (t(4)) destined(level, raging) else emptyList()
            "draconic" -> if (t(1) || t(4) || t(8) || t(12) || t(16) || t(20)) {
                draconic(level, raging, selectedDragonType(character))
            } else emptyList()
            "elemental" -> if (t(1) || t(4) || t(8) || t(12) || t(20)) {
                elemental(level, raging, selectedElementalType(character))
            } else emptyList()
            "fey" -> if (t(4) || t(8) || t(12) || t(20)) fey(level, raging) else emptyList()
            "hag" -> if (t(1) || t(12) || t(20)) hag(level, raging) else emptyList()
            "infernal" -> if (t(1) || t(4) || t(12) || t(20)) infernal(level, raging) else emptyList()
            "kyton" -> if (t(1) || t(20)) kyton(level, raging) else emptyList()
            "martyred" -> if (t(1) || t(16) || t(20)) martyred(level, raging) else emptyList()
            "medusa" -> if (t(1) || t(16)) medusa(level, raging) else emptyList()
            "phoenix" -> if (t(1) || t(12) || t(20)) phoenix(level, raging) else emptyList()
            "salamander" -> if (t(1) || t(4) || t(8) || t(20)) salamander(level, raging) else emptyList()
            "shadow" -> if (t(4) || t(12) || t(16) || t(20)) shadow(level, raging) else emptyList()
            "shapechanger" -> if (t(1) || t(8) || t(12)) shapechanger(level, raging) else emptyList()
            "sphinx" -> if (t(4) || t(12) || t(20)) sphinx(level, raging) else emptyList()
            "undead" -> if (t(8) || t(20)) undead(level, raging) else emptyList()
            "verdant" -> if (t(4) || t(8) || t(12) || t(20)) verdant(level, raging) else emptyList()
            "vestige" -> if (t(4) || t(8) || t(20)) vestige(level, raging) else emptyList()
            else -> emptyList()
        }
    }

    /** Natural attacks granted by bloodline while bloodraging (or constantly at capstones). */
    fun naturalAttacks(character: Character, features: Set<String>): List<NaturalAttackDef> {
        val level = bloodragerLevel(character)
        if (level <= 0) return emptyList()
        val raging = bloodrageActive(character)
        return activeBloodlineKeys(character).flatMap { key ->
            when (key) {
                "abyssal" -> if (raging && powerTierActive(character, key, 1)) {
                    listOf(
                        bloodlineClaws(
                            "abyssal", level,
                            flaming = level >= 12 && powerTierActive(character, key, 12),
                        ),
                    )
                } else emptyList()
                "draconic" -> if (raging && powerTierActive(character, key, 1)) {
                    val energy = selectedDragonType(character)?.let { dragonEnergy[it]?.damageLabel }
                    listOf(
                        bloodlineClaws(
                            "draconic", level,
                            energyExtra = if (level >= 12 && powerTierActive(character, key, 12)) energy else null,
                        ),
                    )
                } else emptyList()
                "hag" -> when {
                    level >= 20 && powerTierActive(character, key, 20) ->
                        listOf(bloodlineClaws("hag", level.coerceAtLeast(1), always = true))
                    raging && level >= 1 && powerTierActive(character, key, 1) ->
                        listOf(bloodlineClaws("hag", level))
                    else -> emptyList()
                }
                "shapechanger" -> if (raging && powerTierActive(character, key, 1)) listOf(
                    bloodlineClaws("shapechanger", level),
                    bloodlineBite("shapechanger", level),
                ) else emptyList()
                "sphinx" -> if (raging && level >= 4 && powerTierActive(character, key, 4)) {
                    listOf(bloodlineClaws("sphinx", level))
                } else emptyList()
                else -> emptyList()
            }
        }.also {
            @Suppress("UNUSED_EXPRESSION")
            features
        }
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Bloodrager bloodline",
    )

    fun resourcePools(character: Character, conMod: Int, features: Set<String>): List<PoolDef> {
        val level = bloodragerLevel(character)
        if (level <= 0) return emptyList()
        val key = selectedBloodlineKey(character) ?: return emptyList()
        return buildList {
            when (key) {
                "draconic" -> if (level >= 8) {
                    val uses = when {
                        level >= 20 -> 3
                        level >= 16 -> 2
                        else -> 1
                    }
                    add(
                        PoolDef(
                            "bloodrager_draconic_breath", "Dragon Breath", uses,
                            "Restores with daily preparation. 1d6/level energy damage (Ref half).",
                        ),
                    )
                }
                "elemental" -> if (level >= 1) {
                    add(
                        PoolDef(
                            "bloodrager_elemental_strikes", "Elemental Strikes",
                            (3 + conMod).coerceAtLeast(1),
                            "Restores with daily preparation. Swift: charge melee with energy for 1 round.",
                        ),
                    )
                }
                "destined" -> {
                    if (level >= 1) add(
                        PoolDef(
                            "bloodrager_destined_strike", "Destined Strike",
                            conMod.coerceAtLeast(1),
                            "Restores when a bloodrage begins (Con mod uses per bloodrage).",
                            recovery = ResourceRecovery.MANUAL,
                        ),
                    )
                    if (level >= 12) add(
                        PoolDef(
                            "bloodrager_defy_death", "Defy Death", 1,
                            "Restores with daily preparation. Once per day while bloodraging, Fort to stay at 1 HP.",
                        ),
                    )
                }
                "arcane" -> {
                    // No daily pool; buffs are free on entering rage
                }
                "phoenix" -> if (level >= 4) add(
                    PoolDef(
                        "bloodrager_self_resurrection", "Self-Resurrection", 1,
                        "Restores after 1 week. When killed, return at −1 HP after 1 round if not disintegrated.",
                        recovery = ResourceRecovery.MANUAL,
                    ),
                )
                "undead" -> if (level >= 12) add(
                    PoolDef(
                        "bloodrager_frightful_roar", "Frightful Roar", 1,
                        "Restores with daily preparation.",
                    ),
                )
                "abyssal" -> if (level >= 16) {
                    // Demonic aura is free while raging once chosen — no pool
                }
                "fey", "celestial", "infernal" -> { /* wings/haste free while raging */ }
            }
            @Suppress("UNUSED_VARIABLE")
            val unused = features
        }
    }

    // -------------------------------------------------------------------------
    // Per-bloodline mechanics
    // -------------------------------------------------------------------------

    private fun aberrant(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging && level >= 4) {
            // Reach is not a StatTarget; approximate with slight CMB for grapple/trip at extended range
            add(StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, 1, bonusType = BonusType.UNTYPED))
        }
        if (level >= 20) {
            add(StatModifier(StatTarget.DAMAGE_REDUCTION, 1, descriptor = "-"))
        }
    }

    private fun abyssal(level: Int, raging: Boolean, features: Set<String>): List<StatModifier> = buildList {
        if (!raging) return@buildList
        if (level >= 8) {
            val resist = if (level >= 16) 10 else 5
            add(StatModifier(StatTarget.RESISTANCE_ACID, resist))
            add(StatModifier(StatTarget.RESISTANCE_COLD, resist))
            add(StatModifier(StatTarget.RESISTANCE_FIRE, resist))
        }
        // Abyssal Bloodrage Str increase + AC −4 are folded into base bloodrage morale in CharacterSheetEngine
        // so morale bonuses stack correctly (same bonus type does not double).
        @Suppress("UNUSED_VARIABLE")
        val unusedFeatures = features
    }

    private fun aquatic(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging) {
            if (level >= 1) {
                add(StatModifier(StatTarget.SKILL, 8, skillId = "swim", bonusType = BonusType.UNTYPED))
            }
            if (level >= 4) {
                val bonus = 1 + (level - 4) / 4
                add(StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, bonus, bonusType = BonusType.UNTYPED, condition = ModifierCondition.AGAINST_BULL_RUSH))
                add(StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, bonus, bonusType = BonusType.UNTYPED, condition = ModifierCondition.AGAINST_TRIP))
                add(StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, bonus, bonusType = BonusType.UNTYPED, condition = ModifierCondition.AGAINST_BULL_RUSH))
                add(StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, bonus, bonusType = BonusType.UNTYPED, condition = ModifierCondition.AGAINST_TRIP))
            }
            if (level >= 8) {
                add(StatModifier(StatTarget.RESISTANCE_COLD, if (level >= 16) 20 else 10))
            }
            if (level >= 12) {
                // +1d6 cold ≈ +3.5 average; use +3 damage while raging as sheet approximation
                add(StatModifier(StatTarget.DAMAGE, 3, bonusType = BonusType.UNTYPED))
            }
        }
        if (level >= 20) {
            add(StatModifier(StatTarget.RESISTANCE_COLD, 30)) // immunity stand-in
            add(StatModifier(StatTarget.SKILL, 8, skillId = "swim", bonusType = BonusType.UNTYPED))
            add(StatModifier(StatTarget.SPEED, 10, bonusType = BonusType.ENHANCEMENT))
        }
    }

    private fun arcane(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging && level >= 1) {
            // Disruptive presence: no flat sheet number; slight initiative as focus approximation is wrong.
            // Leave combat-text only for disruptive.
        }
        if (level >= 12) {
            // Caster's scourge: +Dex AoOs — model as +1 initiative for alertness approximation is bad.
            // Use Reflex competence as reaction speed.
            add(StatModifier(StatTarget.SAVE_REFLEX, 1, bonusType = BonusType.COMPETENCE))
        }
    }

    private fun blackBlood(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging) {
            if (level >= 1) add(StatModifier(StatTarget.RESISTANCE_COLD, 5))
            if (level >= 8) {
                add(StatModifier(StatTarget.RESISTANCE_COLD, 10))
                add(
                    StatModifier(
                        StatTarget.SAVE_WILL, 2, bonusType = BonusType.UNTYPED,
                        condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL,
                    ),
                )
            }
            if (level >= 12) {
                add(StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.NATURAL_ARMOR))
                add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 2, bonusType = BonusType.NATURAL_ARMOR))
            }
        }
        if (level >= 20) {
            add(StatModifier(StatTarget.RESISTANCE_COLD, 30))
            add(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "-"))
        }
    }

    private fun celestial(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging) {
            if (level >= 4) {
                val r = if (level >= 12) 10 else 5
                add(StatModifier(StatTarget.RESISTANCE_ACID, r))
                add(StatModifier(StatTarget.RESISTANCE_COLD, r))
            }
            if (level >= 8) {
                add(
                    StatModifier(
                        StatTarget.SAVE_WILL, 2, bonusType = BonusType.MORALE,
                        condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL,
                    ),
                )
            }
            if (level >= 16) {
                add(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "evil"))
            }
        }
        if (level >= 20) {
            add(StatModifier(StatTarget.RESISTANCE_ACID, 30))
            add(StatModifier(StatTarget.RESISTANCE_COLD, 30))
            add(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "evil"))
        }
    }

    private fun destined(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging && level >= 4) {
            // +1 luck AC/saves at 4th, +1 every 4 levels (max +5 at 20)
            val luck = (1 + (level - 4) / 4).coerceIn(1, 5)
            add(StatModifier(StatTarget.ARMOR_CLASS, luck, bonusType = BonusType.LUCK))
            add(StatModifier(StatTarget.TOUCH_ARMOR_CLASS, luck, bonusType = BonusType.LUCK))
            add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, luck, bonusType = BonusType.LUCK))
            add(StatModifier(StatTarget.SAVE_FORTITUDE, luck, bonusType = BonusType.LUCK))
            add(StatModifier(StatTarget.SAVE_REFLEX, luck, bonusType = BonusType.LUCK))
            add(StatModifier(StatTarget.SAVE_WILL, luck, bonusType = BonusType.LUCK))
        }
        // Certain Blow (crit confirmation) is table-resolved, not a flat attack bonus.
    }

    private fun draconic(level: Int, raging: Boolean, dragonType: String?): List<StatModifier> = buildList {
        val energy = dragonType?.let { dragonEnergy[it] }
        if (raging && level >= 4) {
            val nat = when {
                level >= 16 -> 4
                level >= 8 -> 2
                else -> 1
            }
            add(StatModifier(StatTarget.ARMOR_CLASS, nat, bonusType = BonusType.NATURAL_ARMOR))
            add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, nat, bonusType = BonusType.NATURAL_ARMOR))
            if (energy != null) {
                val resist = when {
                    level >= 16 -> 20
                    level >= 8 -> 10
                    else -> 5
                }
                add(StatModifier(energy.resistTarget, resist))
            }
            if (level >= 12) {
                // Energy claws: +1d6 ≈ +3 damage
                add(StatModifier(StatTarget.DAMAGE, 3, bonusType = BonusType.UNTYPED))
            }
        }
        if (level >= 20 && energy != null) {
            add(StatModifier(energy.resistTarget, 30))
        }
    }

    private fun elemental(level: Int, raging: Boolean, elementalType: String?): List<StatModifier> = buildList {
        val energy = elementalType?.let { elementalEnergy[it] } ?: elementalEnergy.getValue("fire")
        if (raging) {
            if (level >= 4) {
                add(StatModifier(energy.resistTarget, if (level >= 12) 20 else 10))
            }
            if (level >= 8) {
                when (elementalType) {
                    "fire" -> add(StatModifier(StatTarget.SPEED, 30, bonusType = BonusType.ENHANCEMENT))
                    "air" -> add(StatModifier(StatTarget.SPEED, 20, bonusType = BonusType.ENHANCEMENT))
                    "water" -> add(StatModifier(StatTarget.SKILL, 8, skillId = "swim", bonusType = BonusType.UNTYPED))
                    "earth" -> {
                        add(StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, 2, bonusType = BonusType.UNTYPED))
                        add(StatModifier(StatTarget.SAVE_FORTITUDE, 1, bonusType = BonusType.UNTYPED))
                    }
                }
            }
            if (level >= 12) {
                add(StatModifier(StatTarget.DAMAGE, 3, bonusType = BonusType.UNTYPED))
            }
        }
        if (level >= 20) {
            add(StatModifier(energy.resistTarget, 30))
        }
    }

    private fun fey(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging) {
            if (level >= 4) {
                // Leaping charger: always running start → +4 Acrobatics jump approximation
                add(StatModifier(StatTarget.SKILL, 4, skillId = "acrobatics", bonusType = BonusType.UNTYPED))
            }
            if (level >= 8) {
                // Blurring movement: 20% miss ≈ +2 dodge while "moving" — apply dodge +2
                add(StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.DODGE))
                add(StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 2, bonusType = BonusType.DODGE))
            }
            if (level >= 12) {
                // Quickling bloodrage = haste: +1 attack, +1 Reflex, +30 speed
                add(StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.UNTYPED))
                add(StatModifier(StatTarget.SAVE_REFLEX, 1, bonusType = BonusType.UNTYPED))
                add(StatModifier(StatTarget.SPEED, 30, bonusType = BonusType.ENHANCEMENT))
            }
        }
        if (level >= 20) {
            add(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "cold iron"))
        }
    }

    private fun hag(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging || level >= 20) {
            val nat = if (level >= 20) 4 else if (level >= 1) 1 else 0
            if (nat > 0) {
                add(StatModifier(StatTarget.ARMOR_CLASS, nat, bonusType = BonusType.NATURAL_ARMOR))
                add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, nat, bonusType = BonusType.NATURAL_ARMOR))
            }
        }
        if (raging && level >= 12) {
            add(StatModifier(StatTarget.SKILL, 10, skillId = "stealth", bonusType = BonusType.UNTYPED))
        }
    }

    private fun infernal(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging) {
            if (level >= 1) add(StatModifier(StatTarget.DAMAGE, 3, bonusType = BonusType.UNTYPED)) // +1d6 fire
            if (level >= 4) {
                val fire = if (level >= 12) 10 else 5
                add(StatModifier(StatTarget.RESISTANCE_FIRE, fire))
                add(
                    StatModifier(
                        StatTarget.SAVE_FORTITUDE, 2, bonusType = BonusType.UNTYPED,
                        condition = ModifierCondition.AGAINST_POISON,
                    ),
                )
            }
        }
        if (level >= 20) {
            add(StatModifier(StatTarget.RESISTANCE_FIRE, 30))
            add(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "good"))
        }
    }

    private fun kyton(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging && level >= 1) {
            // Chain mastery: +1 CMB disarm/trip with chain
            add(StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, 1, bonusType = BonusType.UNTYPED, condition = ModifierCondition.AGAINST_DISARM))
            add(StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, 1, bonusType = BonusType.UNTYPED, condition = ModifierCondition.AGAINST_TRIP))
        }
        if (level >= 20) {
            add(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "silver or good"))
        }
    }

    private fun martyred(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging && level >= 1) {
            // Sacrificial boon stacks morale attack — model baseline +1 that grows with damage taken (min +1)
            add(StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.MORALE))
        }
        if (raging && level >= 16) {
            add(StatModifier(StatTarget.DAMAGE, 6, bonusType = BonusType.UNTYPED, condition = ModifierCondition.AGAINST_EVIL)) // +2d6 vs evil outsiders ~7, use 6
        }
        if (level >= 20) {
            // death ward–like: +4 vs death is approximate
            add(
                StatModifier(
                    StatTarget.SAVE_FORTITUDE, 4, bonusType = BonusType.UNTYPED,
                    condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL,
                ),
            )
        }
    }

    private fun medusa(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging && level >= 1) {
            add(
                StatModifier(
                    StatTarget.SAVE_FORTITUDE, 2, bonusType = BonusType.UNTYPED,
                    condition = ModifierCondition.AGAINST_POISON,
                ),
            )
        }
        if (raging && level >= 16) {
            add(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "adamantine"))
            add(StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.NATURAL_ARMOR))
            add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 2, bonusType = BonusType.NATURAL_ARMOR))
        }
    }

    private fun phoenix(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging) {
            if (level >= 1) add(StatModifier(StatTarget.SPEED, 10, bonusType = BonusType.ENHANCEMENT))
            if (level >= 1) add(StatModifier(StatTarget.RESISTANCE_FIRE, 5))
            if (level >= 12) add(StatModifier(StatTarget.RESISTANCE_FIRE, 10))
        }
        if (level >= 20) {
            add(StatModifier(StatTarget.RESISTANCE_FIRE, 30))
            // fast healing 5 not a StatTarget
        }
    }

    private fun salamander(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging) {
            if (level >= 1) {
                add(StatModifier(StatTarget.RESISTANCE_FIRE, 5))
                add(StatModifier(StatTarget.DAMAGE, 1, bonusType = BonusType.UNTYPED))
            }
            if (level >= 4) {
                add(StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.NATURAL_ARMOR))
                add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 2, bonusType = BonusType.NATURAL_ARMOR))
            }
            if (level >= 8) add(StatModifier(StatTarget.DAMAGE, 3, bonusType = BonusType.UNTYPED))
        }
        if (level >= 20) {
            add(StatModifier(StatTarget.RESISTANCE_FIRE, 30))
            add(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "-"))
        }
    }

    private fun shadow(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging) {
            if (level >= 4) add(StatModifier(StatTarget.SKILL, 2, skillId = "stealth", bonusType = BonusType.UNTYPED))
            if (level >= 12) {
                // 50% miss while moving in dim light ≈ +2 dodge
                add(StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.DODGE))
                add(StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 2, bonusType = BonusType.DODGE))
            }
            if (level >= 16) add(StatModifier(StatTarget.DAMAGE, 6, bonusType = BonusType.UNTYPED, condition = ModifierCondition.AGAINST_GOOD))
        }
        if (level >= 20) add(StatModifier(StatTarget.RESISTANCE_COLD, 20))
    }

    private fun shapechanger(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging && level >= 8) {
            // 50% fortification approximation: DR 5/—
            add(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "-"))
            add(StatModifier(StatTarget.SKILL, 2, skillId = "escape_artist", bonusType = BonusType.UNTYPED))
        }
        if (raging && level >= 12) {
            // Adaptive anatomy: resistance 10 of choice — default fire if no selection
            add(StatModifier(StatTarget.RESISTANCE_FIRE, 10))
        }
    }

    private fun sphinx(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging && level >= 12) {
            // Desert endurance
            add(StatModifier(StatTarget.SAVE_FORTITUDE, 2, bonusType = BonusType.UNTYPED))
        }
        if (level >= 20) {
            add(StatModifier(StatTarget.ABILITY_INT, 4, bonusType = BonusType.UNTYPED))
        }
    }

    private fun undead(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging) {
            if (level >= 8) {
                add(StatModifier(StatTarget.RESISTANCE_COLD, 10))
                add(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "-"))
            }
        }
        if (level >= 20) {
            add(StatModifier(StatTarget.RESISTANCE_COLD, 20))
            add(
                StatModifier(
                    StatTarget.SAVE_WILL, 4, bonusType = BonusType.UNTYPED,
                    condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL,
                ),
            )
        }
    }

    private fun verdant(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging) {
            if (level >= 4) {
                add(StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, 4, bonusType = BonusType.UNTYPED, condition = ModifierCondition.AGAINST_BULL_RUSH))
                add(StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, 4, bonusType = BonusType.UNTYPED, condition = ModifierCondition.AGAINST_TRIP))
            }
            if (level >= 8) {
                add(StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.NATURAL_ARMOR))
                add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 2, bonusType = BonusType.NATURAL_ARMOR))
            }
            if (level >= 12) {
                // Enlarge person: +2 Str, −2 Dex, +1 size nat? use ability + size attack −1
                add(StatModifier(StatTarget.ABILITY_STR, 2, bonusType = BonusType.SIZE))
                add(StatModifier(StatTarget.ABILITY_DEX, -2, bonusType = BonusType.SIZE))
                add(StatModifier(StatTarget.ATTACK, -1, bonusType = BonusType.SIZE))
                add(StatModifier(StatTarget.ARMOR_CLASS, -1, bonusType = BonusType.SIZE))
            }
        }
        if (level >= 20) {
            add(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "slashing"))
        }
    }

    private fun vestige(level: Int, raging: Boolean): List<StatModifier> = buildList {
        if (raging) {
            if (level >= 4) {
                val bonus = 1 + (level - 4) / 4
                add(StatModifier(StatTarget.ATTACK, bonus, bonusType = BonusType.COMPETENCE))
                add(StatModifier(StatTarget.DAMAGE, bonus, bonusType = BonusType.COMPETENCE))
            }
            if (level >= 8) {
                add(StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION))
                add(StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION))
                add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION))
            }
        }
        if (level >= 20) {
            add(
                StatModifier(
                    StatTarget.SAVE_FORTITUDE, 4, bonusType = BonusType.UNTYPED,
                    condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL,
                ),
            )
        }
    }

    // -------------------------------------------------------------------------
    // Natural attacks
    // -------------------------------------------------------------------------

    private fun clawDamage(level: Int): Map<Size, String> {
        // Abyssal/draconic: 1d6 (1d4 Small) to 1d8 (1d6 Small) at 8th
        val med = if (level >= 8) "1d8" else "1d6"
        val small = if (level >= 8) "1d6" else "1d4"
        return mapOf(
            Size.FINE to "1", Size.DIMINUTIVE to "1d2", Size.TINY to "1d3",
            Size.SMALL to small, Size.MEDIUM to med,
            Size.LARGE to if (level >= 8) "2d6" else "1d8",
            Size.HUGE to if (level >= 8) "2d8" else "2d6",
            Size.GARGANTUAN to "3d6", Size.COLOSSAL to "4d6",
        )
    }

    private fun bloodlineClaws(
        bloodline: String,
        level: Int,
        flaming: Boolean = false,
        energyExtra: String? = null,
        always: Boolean = false,
    ): NaturalAttackDef {
        val extra = when {
            flaming -> " +1d6 fire"
            energyExtra != null -> " +1d6 $energyExtra"
            else -> ""
        }
        val magic = if (level >= 4) " (magic)" else ""
        return NaturalAttackDef(
            id = "bloodrager_${bloodline}_claws",
            name = "Claws$magic$extra" + if (always) " (constant)" else " (bloodrage)",
            kind = NaturalAttackKind.CLAW,
            count = 2,
            role = NaturalAttackRole.PRIMARY,
            damageBySize = clawDamage(level),
            damageTypes = setOf("slashing", "bludgeoning"),
        )
    }

    private fun bloodlineBite(bloodline: String, level: Int): NaturalAttackDef =
        NaturalAttackDef(
            id = "bloodrager_${bloodline}_bite",
            name = "Bite (bloodrage)",
            kind = NaturalAttackKind.BITE,
            count = 1,
            role = NaturalAttackRole.PRIMARY,
            damageBySize = mapOf(
                Size.FINE to "1", Size.DIMINUTIVE to "1d2", Size.TINY to "1d3",
                Size.SMALL to "1d4", Size.MEDIUM to "1d6", Size.LARGE to "1d8",
                Size.HUGE to "2d6", Size.GARGANTUAN to "2d8", Size.COLOSSAL to "4d6",
            ),
            damageTypes = setOf("piercing", "slashing", "bludgeoning"),
        )
}

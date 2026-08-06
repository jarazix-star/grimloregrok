package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Alchemist bombs + mutagens (APG).
 *
 * Source: https://www.d20pfsrd.com/classes/base-classes/alchemist/
 *
 * **Bombs:** level+Int uses/day; Nd6+Int fire; splash min; Throw Anything +1 attack.
 * **Mutagen:** prepare dose(s); drink as standard → alchemical physical bonus, paired mental
 * penalty, natural armor. Tiers: base → greater → grand → true. Feral natural attacks while
 * active are handled in CharacterSheetEngine.
 */
object AlchemistEngine {
    const val BOMB_POOL = "alchemist_bombs"
    const val MUTAGEN_POOL = "alchemist_mutagen"
    const val FEATURE_BOMB = "alchemist_bomb"
    const val FEATURE_THROW_ANYTHING = "alchemist_throw_anything"
    const val FEATURE_MUTAGEN = "alchemist_mutagen"
    const val FEATURE_PERSISTENT_MUTAGEN = "alchemist_persistent_mutagen"

    const val DISCOVERY_GREATER_MUTAGEN = "alchemist_discovery_greater_mutagen"
    const val DISCOVERY_GRAND_MUTAGEN = "alchemist_discovery_grand_mutagen"
    const val DISCOVERY_TRUE_MUTAGEN = "alchemist_grand_discovery_true_mutagen"
    const val DISCOVERY_FERAL_MUTAGEN = "alchemist_discovery_feral_mutagen"
    const val DISCOVERY_INFUSE_MUTAGEN = "alchemist_discovery_infuse_mutagen"

    val MUTAGEN_EFFECT_IDS: Set<String> = setOf(
        "alchemist_mutagen_strength",
        "alchemist_mutagen_dexterity",
        "alchemist_mutagen_constitution",
    )

    enum class MutagenTier { BASE, GREATER, GRAND, TRUE }

    private val physicalAbilities = listOf(Ability.STR, Ability.DEX, Ability.CON)

    private fun pairedMental(physical: Ability): Ability = when (physical) {
        Ability.STR -> Ability.INT
        Ability.DEX -> Ability.WIS
        Ability.CON -> Ability.CHA
        else -> Ability.INT
    }

    private fun abilityToStat(ability: Ability): StatTarget = when (ability) {
        Ability.STR -> StatTarget.ABILITY_STR
        Ability.DEX -> StatTarget.ABILITY_DEX
        Ability.CON -> StatTarget.ABILITY_CON
        Ability.INT -> StatTarget.ABILITY_INT
        Ability.WIS -> StatTarget.ABILITY_WIS
        Ability.CHA -> StatTarget.ABILITY_CHA
    }

    fun primaryPhysicalFromEffectId(effectId: String?): Ability? = when (effectId) {
        "alchemist_mutagen_strength" -> Ability.STR
        "alchemist_mutagen_dexterity" -> Ability.DEX
        "alchemist_mutagen_constitution" -> Ability.CON
        else -> null
    }

    fun isMutagenEffectId(effectId: String?): Boolean =
        effectId != null && effectId in MUTAGEN_EFFECT_IDS

    fun mutagenTier(selectedOptionIds: Set<String>): MutagenTier = when {
        DISCOVERY_TRUE_MUTAGEN in selectedOptionIds -> MutagenTier.TRUE
        DISCOVERY_GRAND_MUTAGEN in selectedOptionIds -> MutagenTier.GRAND
        DISCOVERY_GREATER_MUTAGEN in selectedOptionIds -> MutagenTier.GREATER
        else -> MutagenTier.BASE
    }

    /** Duration in minutes: 10 min/level, or 60 min/level with Persistent Mutagen (14th). */
    fun mutagenDurationMinutes(level: Int, features: Set<String>): Int {
        if (level <= 0) return 0
        val perLevel = if (FEATURE_PERSISTENT_MUTAGEN in features) 60 else 10
        return perLevel * level
    }

    /** Prepared doses: 1, or 2 with Infuse Mutagen. */
    fun mutagenDosesPerDay(selectedOptionIds: Set<String>): Int =
        if (DISCOVERY_INFUSE_MUTAGEN in selectedOptionIds) 2 else 1

    /**
     * Sheet modifiers while a mutagen effect is active.
     * [primary] from the active effect id; [secondary] from [Character.alchemistMutagenSecondary]
     * for greater/grand's second physical ability. True Mutagen grants +8 to all three and ignores
     * the primary/secondary ordering.
     */
    fun mutagenModifiers(
        primary: Ability,
        secondary: Ability?,
        tier: MutagenTier,
    ): List<StatModifier> {
        val bonuses = physicalBonuses(primary, secondary, tier)
        val mentalPenalties = mentalPenalties(primary, secondary, tier)
        val naturalArmor = mutagenNaturalArmorBonus(tier)
        return buildList {
            for ((ability, amount) in bonuses) {
                if (amount != 0) {
                    add(StatModifier(abilityToStat(ability), amount, bonusType = BonusType.ALCHEMICAL))
                }
            }
            for ((ability, amount) in mentalPenalties) {
                if (amount != 0) {
                    add(StatModifier(abilityToStat(ability), amount, bonusType = BonusType.ALCHEMICAL))
                }
            }
            add(StatModifier(StatTarget.ARMOR_CLASS, naturalArmor, bonusType = BonusType.NATURAL_ARMOR))
            add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, naturalArmor, bonusType = BonusType.NATURAL_ARMOR))
        }
    }

    /** Map physical ability → alchemical bonus. */
    fun physicalBonuses(
        primary: Ability,
        secondary: Ability?,
        tier: MutagenTier,
    ): Map<Ability, Int> {
        val prim = if (primary in physicalAbilities) primary else Ability.STR
        val sec = secondary?.takeIf { it in physicalAbilities && it != prim }
        return when (tier) {
            MutagenTier.BASE -> mapOf(prim to 4)
            MutagenTier.GREATER -> {
                val s = sec ?: physicalAbilities.first { it != prim }
                mapOf(prim to 6, s to 4)
            }
            MutagenTier.GRAND -> {
                val s = sec ?: physicalAbilities.first { it != prim }
                val third = physicalAbilities.first { it != prim && it != s }
                mapOf(prim to 8, s to 6, third to 4)
            }
            MutagenTier.TRUE -> physicalAbilities.associateWith { 8 }
        }
    }

    fun mutagenNaturalArmorBonus(tier: MutagenTier): Int = when (tier) {
        MutagenTier.BASE -> 2
        MutagenTier.GREATER -> 4
        MutagenTier.GRAND -> 6
        MutagenTier.TRUE -> 8
    }

    fun mentalPenalties(
        primary: Ability,
        secondary: Ability?,
        tier: MutagenTier,
    ): Map<Ability, Int> {
        val prim = if (primary in physicalAbilities) primary else Ability.STR
        return when (tier) {
            MutagenTier.BASE -> mapOf(pairedMental(prim) to -2)
            MutagenTier.GREATER -> {
                val s = secondary?.takeIf { it in physicalAbilities && it != prim }
                    ?: physicalAbilities.first { it != prim }
                mapOf(pairedMental(prim) to -2, pairedMental(s) to -2)
            }
            MutagenTier.GRAND, MutagenTier.TRUE -> mapOf(
                Ability.INT to -2,
                Ability.WIS to -2,
                Ability.CHA to -2,
            )
        }
    }

    fun mutagenSummaryText(
        primary: Ability,
        secondary: Ability?,
        tier: MutagenTier,
        durationMinutes: Int,
    ): String {
        val phys = physicalBonuses(primary, secondary, tier)
            .entries.joinToString(", ") { "+${it.value} ${it.key.name}" }
        val ment = mentalPenalties(primary, secondary, tier)
            .entries.joinToString(", ") { "${it.value} ${it.key.name}" }
        val na = mutagenNaturalArmorBonus(tier)
        val tierName = when (tier) {
            MutagenTier.BASE -> "Mutagen"
            MutagenTier.GREATER -> "Greater Mutagen"
            MutagenTier.GRAND -> "Grand Mutagen"
            MutagenTier.TRUE -> "True Mutagen"
        }
        return "$tierName: $phys; $ment; +$na natural armor. Duration $durationMinutes minutes. " +
            "Non-alchemist drinker: Fort or nauseated 1 hour (no benefit)."
    }

    /** Discoveries that replace bomb energy type (mutually exclusive on one throw). */
    val ENERGY_BOMB_DISCOVERIES: Map<String, String> = mapOf(
        "alchemist_discovery_acid_bomb" to "acid",
        "alchemist_discovery_concussive_bomb" to "sonic",
        "alchemist_discovery_force_bomb" to "force",
        "alchemist_discovery_frost_bomb" to "cold",
        "alchemist_discovery_shock_bomb" to "electricity",
    )

    /** Discoveries that change delivery / side effects but still spend bomb uses. */
    val SPECIAL_BOMB_DISCOVERIES: Set<String> = setOf(
        "alchemist_discovery_smoke_bomb",
        "alchemist_discovery_stink_bomb",
        "alchemist_discovery_poison_bomb",
        "alchemist_discovery_inferno_bomb",
        "alchemist_discovery_delayed_bomb",
        "alchemist_discovery_sticky_bomb",
        "alchemist_discovery_explosive_bomb",
        "alchemist_discovery_dispelling_bomb",
        "alchemist_discovery_madness_bomb",
    )

    fun alchemistLevel(character: Character): Int =
        character.levels.count { it.classId == "alchemist" }

    /** Bombs per day = level + Int (can be low if Int is negative; floor at 1 when feature present). */
    fun bombsPerDay(level: Int, intMod: Int): Int {
        if (level <= 0) return 0
        return (level + intMod).coerceAtLeast(1)
    }

    /**
     * Damage dice on a direct hit: 1d6 at 1st, +1d6 at every odd level thereafter
     * (3/5/7/…/19) → 1 + (level−1)/2, max 10.
     */
    fun bombDamageDice(level: Int): Int {
        if (level <= 0) return 0
        return (1 + (level - 1) / 2).coerceAtMost(10)
    }

    fun bombSaveDc(level: Int, intMod: Int): Int =
        10 + level / 2 + intMod

    /** Splash = minimum direct damage (dice count + Int), not rolled. */
    fun splashDamage(level: Int, intMod: Int): Int =
        bombDamageDice(level) + intMod

    /** Throw Anything +1 circumstance on thrown splash weapons (including bombs). */
    fun throwAnythingAttackBonus(features: Set<String>): Int =
        if (FEATURE_THROW_ANYTHING in features || FEATURE_BOMB in features) 1 else 0

    fun directHitDamageString(level: Int, intMod: Int, energyType: String = "fire"): String {
        val dice = bombDamageDice(level)
        val dieSize = if (energyType == "sonic" || energyType == "force") 4 else 6
        val bonus = intMod
        val bonusStr = when {
            bonus > 0 -> "+$bonus"
            bonus < 0 -> "$bonus"
            else -> ""
        }
        return "${dice}d$dieSize$bonusStr $energyType"
    }

    fun isEnergyBombDiscovery(optionId: String): Boolean = optionId in ENERGY_BOMB_DISCOVERIES

    fun isSpecialBombDiscovery(optionId: String): Boolean = optionId in SPECIAL_BOMB_DISCOVERIES

    /** True only for energy-type bomb discoveries (not precise_bombs / fast_bombs / etc.). */
    fun isBombThrowDiscovery(optionId: String): Boolean =
        isEnergyBombDiscovery(optionId) || isSpecialBombDiscovery(optionId)

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Alchemist",
    )

    fun resourcePools(
        character: Character,
        intMod: Int,
        features: Set<String>,
        selectedOptionIds: Set<String> = emptySet(),
    ): List<PoolDef> {
        val level = alchemistLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            if (FEATURE_BOMB in features) {
                val max = bombsPerDay(level, intMod)
                val dice = bombDamageDice(level)
                add(
                    PoolDef(
                        id = BOMB_POOL,
                        name = "Bombs",
                        maximum = max,
                        recoveryText = "Restores after preparing extracts and catalysts for the day " +
                            "(level + Int). Direct hit ${dice}d6+Int fire; splash min damage, Reflex half.",
                        recovery = ResourceRecovery.DAILY_PREPARATION,
                    ),
                )
            }
            if (FEATURE_MUTAGEN in features) {
                val doses = mutagenDosesPerDay(selectedOptionIds)
                val duration = mutagenDurationMinutes(level, features)
                val tier = mutagenTier(selectedOptionIds)
                val infuseNote = if (doses > 1) "; Infuse Mutagen" else ""
                add(
                    PoolDef(
                        id = MUTAGEN_POOL,
                        name = "Mutagen",
                        maximum = doses,
                        recoveryText = "Prepared doses per day ($doses$infuseNote). " +
                            "Drink as standard action; duration $duration minutes. " +
                            "Tier: ${tier.name.lowercase()}. Only one mutagen active at a time.",
                        recovery = ResourceRecovery.DAILY_PREPARATION,
                    ),
                )
            }
        }
    }

    /**
     * Core bomb throw + mutagen drink + discovery bomb variants for the live-play surface.
     * [rangedTouchAttackBonus] should already include BAB + Dex + size + effects (no Throw Anything).
     */
    fun classActions(
        character: Character,
        features: Set<String>,
        selectedOptionIds: Set<String>,
        intMod: Int,
        rangedTouchAttackBonus: Int,
    ): List<ClassOptionActionSummary> {
        val level = alchemistLevel(character)
        if (level <= 0) return emptyList()

        return buildList {
            addAll(mutagenClassActions(character, features, selectedOptionIds, level))

            if (FEATURE_BOMB !in features) return@buildList

            val attack = rangedTouchAttackBonus + throwAnythingAttackBonus(features)
            val dc = bombSaveDc(level, intMod)
            val splash = splashDamage(level, intMod)
            val dice = bombDamageDice(level)
            val rangeInc = 20

            // Base fire bomb — always available with the class feature
            add(
                ClassOptionActionSummary(
                    id = "alchemist_bomb",
                    category = "Alchemist",
                    name = "Bomb",
                    action = "Standard; ranged touch, ${rangeInc}-ft. increment",
                    resourceId = BOMB_POOL,
                    resourceCost = 1,
                    attackBonus = attack,
                    damage = directHitDamageString(level, intMod, "fire"),
                    saveDc = dc,
                    effect = "Throw Splash Weapon. Direct hit ${directHitDamageString(level, intMod)}; " +
                        "splash $splash fire (Reflex half DC $dc). Provokes. Catalysts prepared daily " +
                        "(level+Int = $level+$intMod). Extra dice not multiplied on crit.",
                ),
            )

            if ("alchemist_discovery_fast_bombs" in selectedOptionIds) {
                add(
                    ClassOptionActionSummary(
                        id = "alchemist_discovery_fast_bombs",
                        category = "Alchemist",
                        name = "Fast Bombs",
                        action = "Full-round (full attack with bombs)",
                        resourceId = BOMB_POOL,
                        resourceCost = 1,
                        attackBonus = attack,
                        damage = directHitDamageString(level, intMod),
                        saveDc = dc,
                        effect = "Create and throw bombs as a full-attack with a ranged weapon " +
                            "(iteratives, Rapid Shot, TWF, haste apply). Each bomb costs 1 use.",
                    ),
                )
            }
            if ("alchemist_discovery_precise_bombs" in selectedOptionIds) {
                add(
                    ClassOptionActionSummary(
                        id = "alchemist_discovery_precise_bombs",
                        category = "Alchemist",
                        name = "Precise Bombs",
                        action = "Passive with bomb",
                        effect = "When you throw a bomb, exclude up to ${intMod.coerceAtLeast(0)} " +
                            "squares from splash damage (Int modifier).",
                    ),
                )
            }

            for ((optionId, energy) in ENERGY_BOMB_DISCOVERIES) {
                if (optionId !in selectedOptionIds) continue
                val name = when (energy) {
                    "acid" -> "Acid Bomb"
                    "sonic" -> "Concussive Bomb"
                    "force" -> "Force Bomb"
                    "cold" -> "Frost Bomb"
                    "electricity" -> "Shock Bomb"
                    else -> "Bomb ($energy)"
                }
                val side = when (energy) {
                    "acid" -> "Direct target takes ${dice}d6 acid again next round."
                    "sonic" -> "Direct target Fort DC $dc or deafened 1 minute."
                    "force" -> "Direct target Reflex DC $dc or knocked prone."
                    "cold" -> "Direct target Fort DC $dc or staggered 1 round."
                    "electricity" -> "Direct target Fort DC $dc or dazzled 1d4 rounds."
                    else -> ""
                }
                add(
                    ClassOptionActionSummary(
                        id = optionId,
                        category = "Alchemist",
                        name = name,
                        action = "Standard; ranged touch, ${rangeInc}-ft. increment",
                        resourceId = BOMB_POOL,
                        resourceCost = 1,
                        attackBonus = attack,
                        damage = directHitDamageString(level, intMod, energy),
                        saveDc = dc,
                        effect = "Energy bomb discovery (does not stack with other * bomb discoveries). " +
                            "Splash $splash $energy (Reflex half DC $dc). $side",
                    ),
                )
            }

            for (optionId in SPECIAL_BOMB_DISCOVERIES) {
                if (optionId !in selectedOptionIds) continue
                add(specialBombAction(optionId, level, intMod, attack, dc, splash, dice, rangeInc))
            }
        }
    }

    private fun specialBombAction(
        optionId: String,
        level: Int,
        intMod: Int,
        attack: Int,
        dc: Int,
        splash: Int,
        dice: Int,
        rangeInc: Int,
    ): ClassOptionActionSummary {
        val baseDmg = directHitDamageString(level, intMod)
        return when (optionId) {
            "alchemist_discovery_smoke_bomb" -> ClassOptionActionSummary(
                id = optionId, category = "Alchemist", name = "Smoke Bomb",
                action = "Standard; ranged touch, ${rangeInc}-ft. increment",
                resourceId = BOMB_POOL, resourceCost = 1, attackBonus = attack,
                damage = baseDmg, saveDc = dc,
                effect = "Deals normal bomb damage and creates fog cloud (as the spell) in the " +
                    "area for 1 round/level. Splash $splash fire (Reflex half DC $dc).",
            )
            "alchemist_discovery_stink_bomb" -> ClassOptionActionSummary(
                id = optionId, category = "Alchemist", name = "Stink Bomb",
                action = "Standard; ranged touch, ${rangeInc}-ft. increment",
                resourceId = BOMB_POOL, resourceCost = 1, attackBonus = attack,
                damage = baseDmg, saveDc = dc,
                effect = "As smoke bomb, but fog is stinking cloud (Fort DC $dc). Requires Smoke Bomb.",
            )
            "alchemist_discovery_poison_bomb" -> ClassOptionActionSummary(
                id = optionId, category = "Alchemist", name = "Poison Bomb",
                action = "Standard; ranged touch, ${rangeInc}-ft. increment",
                resourceId = BOMB_POOL, resourceCost = 1, attackBonus = attack,
                damage = baseDmg, saveDc = dc,
                effect = "As smoke bomb, but cloud is cloudkill (Fort DC $dc). Requires Smoke Bomb.",
            )
            "alchemist_discovery_inferno_bomb" -> ClassOptionActionSummary(
                id = optionId, category = "Alchemist", name = "Inferno Bomb",
                action = "Standard; ranged touch, ${rangeInc}-ft. increment",
                resourceId = BOMB_POOL, resourceCost = 1, attackBonus = attack,
                damage = baseDmg, saveDc = dc,
                effect = "As smoke bomb, but cloud is incendiary cloud. Requires Smoke Bomb.",
            )
            "alchemist_discovery_delayed_bomb" -> ClassOptionActionSummary(
                id = optionId, category = "Alchemist", name = "Delayed Bomb",
                action = "Standard; place (detonates later)",
                resourceId = BOMB_POOL, resourceCost = 1, attackBonus = attack,
                damage = baseDmg, saveDc = dc,
                effect = "Place a bomb that detonates after a chosen delay (up to level rounds). " +
                    "Detonation uses normal bomb damage/splash DC $dc.",
            )
            "alchemist_discovery_sticky_bomb" -> ClassOptionActionSummary(
                id = optionId, category = "Alchemist", name = "Sticky Bomb",
                action = "Standard; ranged touch, ${rangeInc}-ft. increment",
                resourceId = BOMB_POOL, resourceCost = 1, attackBonus = attack,
                damage = baseDmg, saveDc = dc,
                effect = "Direct hit also deals splash damage again next round. Splash $splash.",
            )
            "alchemist_discovery_explosive_bomb" -> ClassOptionActionSummary(
                id = optionId, category = "Alchemist", name = "Explosive Bomb",
                action = "Standard; ranged touch, ${rangeInc}-ft. increment",
                resourceId = BOMB_POOL, resourceCost = 1, attackBonus = attack,
                damage = baseDmg, saveDc = dc,
                effect = "Splash radius 10 ft. (not 5). Creatures that take a direct hit catch fire " +
                    "(1d6, as alchemist's fire).",
            )
            "alchemist_discovery_dispelling_bomb" -> ClassOptionActionSummary(
                id = optionId, category = "Alchemist", name = "Dispelling Bomb",
                action = "Standard; ranged touch, ${rangeInc}-ft. increment",
                resourceId = BOMB_POOL, resourceCost = 1, attackBonus = attack,
                damage = baseDmg, saveDc = dc,
                effect = "Direct hit also attempts targeted dispel magic (CL = alchemist level $level).",
            )
            "alchemist_discovery_madness_bomb" -> ClassOptionActionSummary(
                id = optionId, category = "Alchemist", name = "Madness Bomb",
                action = "Standard; ranged touch, ${rangeInc}-ft. increment",
                resourceId = BOMB_POOL, resourceCost = 1, attackBonus = attack,
                damage = buildString {
                    append("${(dice - 2).coerceAtLeast(0)}d6")
                    if (intMod > 0) append("+$intMod") else if (intMod < 0) append(intMod)
                    append(" fire + 1d4 Wis")
                },
                saveDc = dc,
                effect = "Reduce normal bomb damage by 2d6 and deal 1d4 Wisdom damage. Each " +
                    "madness bomb that hit the target in the last 24 hours reduces that Wisdom " +
                    "damage by 1 (minimum 1). Splash $splash fire (Reflex half DC $dc).",
            )
            else -> ClassOptionActionSummary(
                id = optionId, category = "Alchemist", name = "Bomb Discovery",
                action = "Standard; ranged touch",
                resourceId = BOMB_POOL, resourceCost = 1,
                damage = baseDmg, saveDc = dc,
                effect = "Special bomb discovery.",
            )
        }
    }

    private fun mutagenClassActions(
        character: Character,
        features: Set<String>,
        selectedOptionIds: Set<String>,
        level: Int,
    ): List<ClassOptionActionSummary> {
        if (FEATURE_MUTAGEN !in features) return emptyList()
        val tier = mutagenTier(selectedOptionIds)
        val duration = mutagenDurationMinutes(level, features)
        val secondary = character.alchemistMutagenSecondary
        val feral = DISCOVERY_FERAL_MUTAGEN in selectedOptionIds
        val feralNote = if (feral) " Feral: two claws + bite while mutagen is active." else ""
        val secondaryNote = when (tier) {
            MutagenTier.GREATER ->
                " Set Character.alchemistMutagenSecondary for the +2 physical " +
                    "(defaults to first non-primary if unset)."
            MutagenTier.TRUE ->
                " Set Character.alchemistMutagenSecondary for the +6 physical " +
                    "(remaining gets +4)."
            else -> ""
        }

        fun drink(effectId: String, primary: Ability, name: String) = ClassOptionActionSummary(
            id = effectId,
            category = "Alchemist",
            name = "Drink $name",
            action = "Standard",
            resourceId = MUTAGEN_POOL,
            resourceCost = 1,
            effect = mutagenSummaryText(primary, secondary, tier, duration) +
                secondaryNote + feralNote +
                " Activate effect $effectId (ends any prior mutagen).",
        )

        return listOf(
            drink("alchemist_mutagen_strength", Ability.STR, "Strength Mutagen"),
            drink("alchemist_mutagen_dexterity", Ability.DEX, "Dexterity Mutagen"),
            drink("alchemist_mutagen_constitution", Ability.CON, "Constitution Mutagen"),
        )
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.CavalierOrders
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Cavalier L3 package: Challenge, Banner, Tactician, Charge line, Expert Trainer, and **order
 * abilities** (2nd / 8th / 15th automatic from the selected APG order).
 *
 * Source: Advanced Player's Guide cavalier + six core orders (AoN / APG pp. 34–37).
 * Mount: animal companion via [PortfolioEngine] (`cavalier_mount`).
 */
object CavalierEngine {
    const val FEATURE_CHALLENGE = "cavalier_challenge"
    const val FEATURE_MOUNT = "cavalier_mount"
    const val FEATURE_ORDER = "cavalier_order"
    const val FEATURE_TACTICIAN = "cavalier_tactician"
    const val FEATURE_CHARGE = "cavalier_cavaliers_charge"
    const val FEATURE_EXPERT_TRAINER = "cavalier_expert_trainer"
    const val FEATURE_BANNER = "cavalier_banner"
    const val FEATURE_GREATER_TACTICIAN = "cavalier_greater_tactician"
    const val FEATURE_MIGHTY_CHARGE = "cavalier_mighty_charge"
    const val FEATURE_DEMANDING = "cavalier_demanding_challenge"
    const val FEATURE_GREATER_BANNER = "cavalier_greater_banner"
    const val FEATURE_MASTER_TACTICIAN = "cavalier_master_tactician"
    const val FEATURE_SUPREME_CHARGE = "cavalier_supreme_charge"

    const val CHALLENGE_POOL_ID = "cavalier_challenge"
    const val TACTICIAN_POOL_ID = "cavalier_tactician"

    fun cavalierLevel(character: Character): Int =
        character.levels.count { it.classId == "cavalier" }

    fun selectedOrderId(character: Character): String? =
        character.levels
            .flatMap { it.selections[CavalierOrders.SELECTION].orEmpty().keys }
            .firstOrNull()

    fun selectedOrderKey(character: Character): String? =
        selectedOrderId(character)?.removePrefix("cavalier_order_")?.takeIf { it.isNotEmpty() }

    fun orderDef(character: Character) = CavalierOrders.defForKey(selectedOrderKey(character))

    /** Abilities unlocked for the current order at the current cavalier level. */
    fun activeOrderAbilities(character: Character): List<CavalierOrders.AbilityDef> {
        val level = cavalierLevel(character)
        val def = orderDef(character) ?: return emptyList()
        return listOf(def.ability2, def.ability8, def.ability15).filter { level >= it.minimumLevel }
    }

    fun grantedFeatIds(character: Character): List<String> =
        activeOrderAbilities(character).flatMap { it.grantedFeatIds }

    /** Challenge uses/day: 1 at 1st, +1 every 3 levels (max 7 at 19th). */
    fun challengeUsesPerDay(level: Int): Int = if (level < 1) 0 else 1 + (level - 1) / 3

    fun challengeDamageBonus(level: Int): Int = level.coerceAtLeast(0)

    fun challengeAcPenalty(): Int = -2

    /** Order challenge rider magnitude: +1, +1 per 4 levels. */
    fun orderChallengeRiderBonus(level: Int): Int = CavalierOrders.challengeRiderBonus(level)

    fun bannerFearBonus(level: Int): Int = when {
        level < 5 -> 0
        level >= 20 -> 5
        level >= 15 -> 4
        level >= 10 -> 3
        else -> 2
    }

    fun bannerChargeAttackBonus(level: Int): Int = when {
        level < 5 -> 0
        level >= 20 -> 4
        level >= 15 -> 3
        level >= 10 -> 2
        else -> 1
    }

    fun greaterBannerCharmBonus(level: Int): Int = if (level >= 14) 2 else 0

    fun tacticianUsesPerDay(level: Int): Int = when {
        level < 1 -> 0
        else -> 1 + level / 5
    }

    fun tacticianDurationRounds(level: Int): Int = if (level < 1) 0 else 3 + level / 2

    fun expertTrainerBonus(level: Int): Int = if (level < 4) 0 else level / 2

    fun cavaliersChargeAttackBonus(level: Int): Int = if (level >= 3) 4 else 0

    /** Dragon Aid Allies bonus: +3 at 2nd, +1 at 8/14/20. */
    fun aidAlliesBonus(level: Int): Int = when {
        level < 2 -> 0
        level >= 20 -> 6
        level >= 14 -> 5
        level >= 8 -> 4
        else -> 3
    }

    /** Shield Resolute: convert N lethal→nonlethal per hit in heavy armor. */
    fun resoluteConvertAmount(level: Int): Int = when {
        level < 2 -> 0
        level >= 18 -> 5
        level >= 14 -> 4
        level >= 10 -> 3
        level >= 6 -> 2
        else -> 1
    }

    /** Star For the Faith uses: 1 at 8th, +1 at 12/16/20. */
    fun forTheFaithUsesPerDay(level: Int): Int = when {
        level < 8 -> 0
        else -> 1 + (level - 8) / 4
    }

    /** Half-level skill boosts from orders (min +1 when active). */
    fun orderHalfLevelBonus(level: Int): Int = if (level < 1) 0 else maxOf(1, level / 2)

    fun byMyHonorSaveTarget(character: Character): StatTarget {
        val pick = character.levels
            .flatMap { it.selections[CavalierOrders.HONOR_SAVE_SELECTION].orEmpty().keys }
            .firstOrNull()
        return when (pick) {
            "cavalier_order_sword_honor_fortitude" -> StatTarget.SAVE_FORTITUDE
            "cavalier_order_sword_honor_reflex" -> StatTarget.SAVE_REFLEX
            "cavalier_order_sword_honor_will" -> StatTarget.SAVE_WILL
            else -> StatTarget.SAVE_WILL // default until the optional pick is made
        }
    }

    fun resolveModifiers(character: Character, features: Set<String>): List<StatModifier> {
        val level = cavalierLevel(character)
        if (level <= 0) return emptyList()
        val orderKey = selectedOrderKey(character)
        val half = orderHalfLevelBonus(level)
        return buildList {
            // Challenge: extra melee damage vs target ≈ general DAMAGE while toggled (target
            // restriction is live-play context); −2 AC is blanket on the sheet (real rule voids it
            // only vs the challenged foe — same approximation as other single-target modes).
            if ((FEATURE_CHALLENGE in features || level >= 1) && character.cavalierChallengeActive) {
                val dmg = challengeDamageBonus(level)
                if (dmg > 0) {
                    add(StatModifier(StatTarget.DAMAGE, dmg, bonusType = BonusType.UNTYPED))
                }
                add(StatModifier(StatTarget.ARMOR_CLASS, challengeAcPenalty(), bonusType = BonusType.UNTYPED))
                add(StatModifier(StatTarget.TOUCH_ARMOR_CLASS, challengeAcPenalty(), bonusType = BonusType.UNTYPED))
            }
            if (FEATURE_EXPERT_TRAINER in features || level >= 4) {
                val bonus = expertTrainerBonus(level)
                if (bonus > 0) {
                    add(
                        StatModifier(
                            StatTarget.SKILL, bonus, skillId = "handle_animal",
                            bonusType = BonusType.UNTYPED,
                        ),
                    )
                }
            }
            if (FEATURE_BANNER in features || level >= 5) {
                val fear = bannerFearBonus(level)
                if (fear > 0) {
                    for (save in listOf(
                        StatTarget.SAVE_FORTITUDE,
                        StatTarget.SAVE_REFLEX,
                        StatTarget.SAVE_WILL,
                    )) {
                        add(
                            StatModifier(
                                save, fear, bonusType = BonusType.MORALE,
                                condition = ModifierCondition.AGAINST_FEAR,
                            ),
                        )
                    }
                }
                val charm = greaterBannerCharmBonus(level)
                if (charm > 0 && (FEATURE_GREATER_BANNER in features || level >= 14)) {
                    for (save in listOf(
                        StatTarget.SAVE_FORTITUDE,
                        StatTarget.SAVE_REFLEX,
                        StatTarget.SAVE_WILL,
                    )) {
                        add(
                            StatModifier(
                                save, charm, bonusType = BonusType.MORALE,
                                condition = ModifierCondition.AGAINST_ENCHANTMENT,
                            ),
                        )
                    }
                }
            }

            // Order skill riders (always-on approximations of situational bonuses).
            when (orderKey) {
                "dragon" -> if (level >= 1) {
                    add(StatModifier(StatTarget.SKILL, half, skillId = "survival", bonusType = BonusType.UNTYPED))
                }
                "lion" -> if (level >= 1) {
                    add(
                        StatModifier(
                            StatTarget.SKILL, half, skillId = "knowledge_nobility",
                            bonusType = BonusType.UNTYPED,
                        ),
                    )
                }
                "shield" -> if (level >= 1) {
                    add(StatModifier(StatTarget.SKILL, half, skillId = "heal", bonusType = BonusType.UNTYPED))
                }
                "star" -> if (level >= 1) {
                    add(
                        StatModifier(
                            StatTarget.SKILL, half, skillId = "knowledge_religion",
                            bonusType = BonusType.UNTYPED,
                        ),
                    )
                }
                "sword" -> {
                    if (level >= 1) {
                        add(
                            StatModifier(
                                StatTarget.SKILL, half, skillId = "sense_motive",
                                bonusType = BonusType.COMPETENCE,
                            ),
                        )
                    }
                    // By My Honor (2nd): +2 morale on chosen save
                    if (level >= 2) {
                        add(
                            StatModifier(
                                byMyHonorSaveTarget(character), 2,
                                bonusType = BonusType.MORALE,
                            ),
                        )
                    }
                }
            }
        }
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Cavalier",
    )

    fun resourcePools(character: Character, features: Set<String>): List<PoolDef> {
        val level = cavalierLevel(character)
        if (level <= 0) return emptyList()
        val orderKey = selectedOrderKey(character)
        return buildList {
            if (FEATURE_CHALLENGE in features || level >= 1) {
                val rider = orderDef(character)?.let {
                    " Order: ${it.challengeRider.replace("+N", "+${orderChallengeRiderBonus(level)}")}."
                }.orEmpty()
                add(
                    PoolDef(
                        CHALLENGE_POOL_ID, "Challenge",
                        challengeUsesPerDay(level),
                        "Swift; extra melee damage = level (${challengeDamageBonus(level)}); " +
                            "−2 AC except vs target.$rider" +
                            if (FEATURE_DEMANDING in features || level >= 12) {
                                " Demanding: target −2 AC vs others while you threaten it."
                            } else {
                                ""
                            },
                    ),
                )
            }
            if (FEATURE_TACTICIAN in features || level >= 1) {
                add(
                    PoolDef(
                        TACTICIAN_POOL_ID, "Tactician",
                        tacticianUsesPerDay(level),
                        "Grant teamwork feat(s) to allies in 30 ft for ${tacticianDurationRounds(level)} rounds.",
                    ),
                )
            }
            // Order ability pools
            when (orderKey) {
                "cockatrice" -> if (level >= 15) {
                    add(
                        PoolDef(
                            "cavalier_order_moment_of_triumph", "Moment of Triumph", 1,
                            "Free 1/day: 1 round competence = Cha mod on checks/attacks/damage/saves/skills/AC; auto-confirm crits.",
                            source = "Order of the Cockatrice",
                        ),
                    )
                }
                "star" -> {
                    if (level >= 2) {
                        add(
                            PoolDef(
                                "cavalier_order_calling", "Calling", 4,
                                "Standard prayer: within 1 minute apply Cha-mod competence once per roll type (ability/attack/save/skill). 4/day total.",
                                source = "Order of the Star",
                            ),
                        )
                    }
                    if (level >= 8) {
                        add(
                            PoolDef(
                                "cavalier_order_for_the_faith", "For the Faith",
                                forTheFaithUsesPerDay(level),
                                "Free: morale on attacks = Cha mod for 1 round; same-faith allies within 30 ft get half (min +1).",
                                source = "Order of the Star",
                            ),
                        )
                    }
                }
                "sword" -> if (level >= 15) {
                    add(
                        PoolDef(
                            "cavalier_order_knights_challenge", "Knight's Challenge", 1,
                            "1/day special challenge: +Cha on attack and damage vs target; +4 circumstance to confirm crits.",
                            source = "Order of the Sword",
                        ),
                    )
                }
            }
        }
    }

    fun classActions(
        character: Character,
        features: Set<String>,
        chaMod: Int = 0,
    ): List<ClassOptionActionSummary> {
        val level = cavalierLevel(character)
        if (level <= 0) return emptyList()
        val order = selectedOrderKey(character)
        val def = orderDef(character)
        val riderN = orderChallengeRiderBonus(level)
        return buildList {
            if (FEATURE_ORDER in features || level >= 1) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_ORDER,
                        category = "Cavalier",
                        name = def?.let { "Order of the ${it.name}" } ?: "Order (unselected)",
                        action = "Passive",
                        effect = def?.let {
                            "${it.edicts} Challenge: ${it.challengeRider.replace("+N", "+$riderN")}. " +
                                it.skillBonusNote
                        } ?: "Select an order at 1st for skills, edicts, challenge rider, and abilities.",
                    ),
                )
            }
            if (FEATURE_CHALLENGE in features || level >= 1) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_CHALLENGE,
                        category = "Cavalier",
                        name = "Challenge",
                        action = "Swift",
                        resourceId = CHALLENGE_POOL_ID,
                        resourceCost = 1,
                        damage = "+${challengeDamageBonus(level)} (melee vs target)",
                        effect = buildString {
                            append("${challengeUsesPerDay(level)} uses/day. Extra damage = level; −2 AC except vs target.")
                            def?.let { append(" ${it.challengeRider.replace("+N", "+$riderN")}") }
                            if (character.cavalierChallengeActive) {
                                append(" ACTIVE — damage and AC penalty are on the sheet.")
                            } else {
                                append(" Toggle Challenge on under Active Effects to apply.")
                            }
                        },
                    ),
                )
            }
            if (FEATURE_MOUNT in features || level >= 1) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_MOUNT,
                        category = "Cavalier",
                        name = "Mount",
                        action = "Passive companion",
                        effect = "Druid companion using cavalier level as effective druid level. Combat-trained; no share spells.",
                    ),
                )
            }
            if (FEATURE_TACTICIAN in features || level >= 1) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_TACTICIAN,
                        category = "Cavalier",
                        name = when {
                            FEATURE_MASTER_TACTICIAN in features || level >= 17 -> "Master Tactician"
                            FEATURE_GREATER_TACTICIAN in features || level >= 9 -> "Greater Tactician"
                            else -> "Tactician"
                        },
                        action = if (level >= 9) "Swift" else "Standard",
                        resourceId = TACTICIAN_POOL_ID,
                        resourceCost = 1,
                        effect = "${tacticianUsesPerDay(level)} uses/day; ${tacticianDurationRounds(level)} rounds; 30 ft.",
                    ),
                )
            }
            if (FEATURE_CHARGE in features || level >= 3) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_CHARGE,
                        category = "Cavalier",
                        name = "Cavalier's Charge",
                        action = "Mounted charge",
                        effect = "+4 melee on mounted charge; no AC penalty after charge.",
                    ),
                )
            }
            if (FEATURE_EXPERT_TRAINER in features || level >= 4) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_EXPERT_TRAINER,
                        category = "Cavalier",
                        name = "Expert Trainer",
                        action = "Passive",
                        effect = "+${expertTrainerBonus(level)} Handle Animal with mounts; faster training.",
                    ),
                )
            }
            if (FEATURE_BANNER in features || level >= 5) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_BANNER,
                        category = "Cavalier",
                        name = if (level >= 14) "Greater Banner" else "Banner",
                        action = "Passive (displayed)",
                        effect = "Allies 60 ft: +${bannerFearBonus(level)} morale vs fear; " +
                            "+${bannerChargeAttackBonus(level)} morale on charge attacks." +
                            if (level >= 14) " Greater: +2 morale vs charm/compulsion; wave for extra save 1/day." else "",
                    ),
                )
            }
            if (FEATURE_MIGHTY_CHARGE in features || level >= 11) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_MIGHTY_CHARGE,
                        category = "Cavalier",
                        name = "Mighty Charge",
                        action = "Mounted charge",
                        effect = "Double threat range on mounted charge; free bull rush/disarm/sunder/trip on hit.",
                    ),
                )
            }
            if (FEATURE_DEMANDING in features || level >= 12) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_DEMANDING,
                        category = "Cavalier",
                        name = "Demanding Challenge",
                        action = "With Challenge",
                        effect = "Challenge target −2 AC vs others while you threaten it.",
                    ),
                )
            }
            if (FEATURE_SUPREME_CHARGE in features || level >= 20) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_SUPREME_CHARGE,
                        category = "Cavalier",
                        name = "Supreme Charge",
                        action = "Mounted charge",
                        effect = "Double damage (triple lance); crit stuns 1d4 (Will → staggered); DC 10+BAB.",
                    ),
                )
            }

            // Order abilities (2 / 8 / 15)
            for (ability in activeOrderAbilities(character)) {
                val (action, resourceId, effectExtra) = orderAbilityActionMeta(
                    orderKey = order,
                    ability = ability,
                    level = level,
                    chaMod = chaMod,
                )
                add(
                    ClassOptionActionSummary(
                        id = "cavalier_order_${order}_${ability.id}",
                        category = "Cavalier Order",
                        name = ability.name,
                        action = action,
                        resourceId = resourceId,
                        resourceCost = if (resourceId != null) 1 else 0,
                        effect = ability.description + effectExtra,
                    ),
                )
            }
        }
    }

    private fun orderAbilityActionMeta(
        orderKey: String?,
        ability: CavalierOrders.AbilityDef,
        level: Int,
        chaMod: Int,
    ): Triple<String, String?, String> {
        val chaNote = if (chaMod != 0) " (Cha mod $chaMod)" else ""
        return when (ability.id) {
            "braggart" -> Triple("Standard", null, " Bonus feat: Dazzling Display.")
            "steal_glory" -> Triple("Attack of opportunity", null, "")
            "moment_of_triumph" -> Triple(
                "Free",
                "cavalier_order_moment_of_triumph",
                chaNote,
            )
            "aid_allies" -> Triple(
                "Passive (aid another)",
                null,
                " Current bonus +${aidAlliesBonus(level)}.",
            )
            "strategy" -> Triple("Standard (1/combat per ally)", null, "")
            "act_as_one" -> Triple("Standard (1/combat)", null, "")
            "lions_call" -> Triple("Standard", null, chaNote)
            "for_the_king" -> Triple("Swift (1/combat)", null, chaNote)
            "shield_of_the_liege" -> Triple("Passive / Immediate", null, "")
            "resolute" -> Triple(
                "Passive (heavy armor)",
                null,
                " Convert ${resoluteConvertAmount(level)} lethal→nonlethal per hit.",
            )
            "stem_the_tide" -> Triple("Passive / attack", null, " Bonus feat: Stand Still.")
            "protect_the_meek" -> Triple("Immediate", null, "")
            "calling" -> Triple(
                "Standard",
                "cavalier_order_calling",
                chaNote,
            )
            "for_the_faith" -> Triple(
                "Free",
                "cavalier_order_for_the_faith",
                " ${forTheFaithUsesPerDay(level)}/day.$chaNote",
            )
            "retribution" -> Triple("Attack of opportunity (1/round)", null, "")
            "by_my_honor" -> Triple(
                "Passive",
                null,
                " +2 morale on chosen save while alignment held.",
            )
            "mounted_mastery" -> Triple("Passive (mounted)", null, "")
            "knights_challenge" -> Triple(
                "Swift",
                "cavalier_order_knights_challenge",
                chaNote,
            )
            else -> Triple("See text", null, "")
        }
    }
}

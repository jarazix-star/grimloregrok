package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * L3 mechanical packages for ACG hybrids that previously graded L3 FAIL:
 * brawler, hunter, shaman, skald, slayer, warpriest.
 *
 * Partial-core scope: daily pools, headline sheet numbers, live-play actions, and
 * unconditional modifiers. Not full talent/blessing/spirit catalogs.
 *
 * Sources: d20pfsrd hybrid class pages (ACG).
 */

// ── Brawler ─────────────────────────────────────────────────────────────────

object BrawlerEngine {
    const val FLEX_POOL = "brawler_martial_flexibility"
    const val KNOCKOUT_POOL = "brawler_knockout"
    const val FEATURE_FLEX = "brawler_martial_flexibility"
    const val FEATURE_KNOCKOUT = "brawler_knockout"
    const val FEATURE_AC = "brawler_ac_bonus"
    const val FEATURE_FLURRY = "brawler_brawlers_flurry"
    const val FEATURE_UNARMED = "brawler_unarmed_strike"
    const val MANEUVER_SELECTION = "brawler_maneuver_training_choice"

    private val maneuverConditions = mapOf(
        "brawler_maneuver_bull_rush" to ModifierCondition.AGAINST_BULL_RUSH,
        "brawler_maneuver_dirty_trick" to ModifierCondition.AGAINST_DIRTY_TRICK,
        "brawler_maneuver_disarm" to ModifierCondition.AGAINST_DISARM,
        "brawler_maneuver_drag" to ModifierCondition.AGAINST_DRAG,
        "brawler_maneuver_grapple" to ModifierCondition.AGAINST_GRAPPLE,
        "brawler_maneuver_overrun" to ModifierCondition.AGAINST_OVERRUN,
        "brawler_maneuver_reposition" to ModifierCondition.AGAINST_REPOSITION,
        "brawler_maneuver_steal" to ModifierCondition.AGAINST_STEAL,
        "brawler_maneuver_sunder" to ModifierCondition.AGAINST_SUNDER,
        "brawler_maneuver_trip" to ModifierCondition.AGAINST_TRIP,
    )

    private val trainingLevels = listOf(3, 7, 11, 15, 19)

    fun brawlerLevel(character: Character) = character.levels.count { it.classId == "brawler" }

    /** Uses/day: 3 + ½ level (min 1). */
    fun martialFlexibilityUses(level: Int): Int =
        if (level <= 0) 0 else (3 + level / 2).coerceAtLeast(1)

    /** Knockout uses: 1 at 4th, +1 at 10th and 16th. */
    fun knockoutUses(level: Int): Int = when {
        level < 4 -> 0
        level < 10 -> 1
        level < 16 -> 2
        else -> 3
    }

    /** Dodge AC when light/no armor: +1@4, +2@9, +3@13, +4@18. */
    fun acBonus(level: Int): Int = when {
        level >= 18 -> 4
        level >= 13 -> 3
        level >= 9 -> 2
        level >= 4 -> 1
        else -> 0
    }

    /** Medium unarmed damage die string. */
    fun unarmedDamage(level: Int): String = when {
        level >= 20 -> "2d10"
        level >= 16 -> "2d8"
        level >= 12 -> "2d6"
        level >= 8 -> "1d10"
        level >= 4 -> "1d8"
        else -> "1d6"
    }

    fun knockoutDc(level: Int, strOrDexMod: Int): Int = 10 + level / 2 + strOrDexMod

    /**
     * Each new maneuver-training milestone grants +1 with its new maneuver and increases every
     * previously trained maneuver by +1. The bonus applies to both CMB and CMD for that maneuver.
     */
    fun maneuverTrainingModifiers(character: Character, features: Set<String>): List<StatModifier> {
        if ("brawler_maneuver_training" !in features) return emptyList()
        val classLevels = character.levels.filter { it.classId == "brawler" }.sortedBy { it.level }
        val currentLevel = classLevels.size
        return classLevels.mapIndexedNotNull { index, characterLevel ->
            val relativeLevel = index + 1
            if (relativeLevel !in trainingLevels) return@mapIndexedNotNull null
            val optionId = characterLevel.selections[MANEUVER_SELECTION].orEmpty().keys.singleOrNull()
                ?: return@mapIndexedNotNull null
            val condition = maneuverConditions[optionId] ?: return@mapIndexedNotNull null
            val laterMilestones = trainingLevels.count { it > relativeLevel && it <= currentLevel }
            condition to (1 + laterMilestones)
        }.flatMap { (condition, bonus) ->
            listOf(
                StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, bonus, condition = condition),
                StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, bonus, condition = condition),
            )
        }
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Brawler",
    )

    fun resourcePools(character: Character, features: Set<String>): List<PoolDef> {
        val level = brawlerLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            if (FEATURE_FLEX in features) {
                add(
                    PoolDef(
                        FLEX_POOL, "Martial Flexibility", martialFlexibilityUses(level),
                        "Gain a combat feat for 1 minute (move action; improves at 6/10/12/20). " +
                            "Restores with daily preparation.",
                    ),
                )
            }
            if (FEATURE_KNOCKOUT in features && level >= 4) {
                add(
                    PoolDef(
                        KNOCKOUT_POOL, "Knockout", knockoutUses(level),
                        "1/day at 4th, 2/day at 10th, 3/day at 16th. Fort DC 10+½ level+Str/Dex or unconscious 1d6 rounds.",
                    ),
                )
            }
        }
    }

    fun classActions(
        character: Character,
        features: Set<String>,
        strMod: Int,
        dexMod: Int,
        bab: Int,
    ): List<ClassOptionActionSummary> {
        val level = brawlerLevel(character)
        if (level <= 0) return emptyList()
        val best = maxOf(strMod, dexMod)
        return buildList {
            if (FEATURE_FLEX in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_FLEX, category = "Brawler", name = "Martial Flexibility",
                        action = when {
                            level >= 20 -> "Swift (any number of feats)"
                            level >= 12 -> "Immediate (1) / Swift (3)"
                            level >= 10 -> "Free (1) / Swift (2) / Move (3)"
                            level >= 6 -> "Swift (1) / Move (2)"
                            else -> "Move"
                        },
                        resourceId = FLEX_POOL, resourceCost = 1,
                        effect = "Gain combat feat(s) you meet prereqs for, 1 minute. Uses/day: " +
                            "${martialFlexibilityUses(level)}.",
                    ),
                )
            }
            if (FEATURE_FLURRY in features && level >= 2) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_FLURRY, category = "Brawler", name = "Brawler's Flurry",
                        action = "Full-round",
                        attackBonus = bab,
                        damage = unarmedDamage(level) + "+Str (full to all attacks)",
                        effect = "TWF with unarmed/close/monk weapons; full Str to all attacks. " +
                            "ITWF@8, GTWF@15. Unarmed Medium: ${unarmedDamage(level)}.",
                    ),
                )
            }
            if (FEATURE_KNOCKOUT in features && level >= 4) {
                val dc = knockoutDc(level, best)
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_KNOCKOUT, category = "Brawler", name = "Knockout",
                        action = "With melee attack (announce before roll)",
                        resourceId = KNOCKOUT_POOL, resourceCost = 1,
                        attackBonus = bab + best,
                        saveDc = dc,
                        effect = "On hit dealing damage: Fort DC $dc or unconscious 1d6 rounds. " +
                            "Immune to crits/nonlethal immune creatures. Uses: ${knockoutUses(level)}/day.",
                    ),
                )
            }
            if (FEATURE_UNARMED in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_UNARMED, category = "Brawler", name = "Unarmed Strike",
                        action = "Passive",
                        damage = unarmedDamage(level),
                        effect = "IUS; lethal or nonlethal at will; full Str; Medium die ${unarmedDamage(level)}.",
                    ),
                )
            }
        }
    }
}

// ── Hunter ──────────────────────────────────────────────────────────────────

object HunterEngine {
    const val FOCUS_POOL = "hunter_animal_focus"
    const val FEATURE_FOCUS = "hunter_animal_focus"
    const val FEATURE_SECOND = "hunter_second_animal_focus"
    const val FEATURE_COMPANION = "hunter_animal_companion"
    const val FEATURE_TEAMWORK = "hunter_teamwork_feat"

    fun hunterLevel(character: Character) = character.levels.count { it.classId == "hunter" }

    /** Minutes/day of animal focus = hunter level. */
    fun animalFocusMinutes(level: Int): Int = level.coerceAtLeast(0)

    /** Enhancement focus bonus for Bear, Bull, and Tiger. */
    fun focusBonus(level: Int): Int = when {
        level >= 15 -> 6
        level >= 8 -> 4
        level >= 1 -> 2
        else -> 0
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Hunter",
    )

    fun resourcePools(character: Character, features: Set<String>): List<PoolDef> {
        val level = hunterLevel(character)
        if (level <= 0 || FEATURE_FOCUS !in features) return emptyList()
        val minutes = animalFocusMinutes(level)
        val second = FEATURE_SECOND in features
        return listOf(
            PoolDef(
                FOCUS_POOL, "Animal Focus", minutes,
                "Minutes/day = hunter level (1-minute increments). Apply as swift (self) or move (companion). " +
                    "Aspect bonuses scale with level (+2/+4/+6). " +
                    if (second) "Second simultaneous focus from 8th." else "One focus at a time until 8th.",
            ),
        )
    }

    fun classActions(character: Character, features: Set<String>): List<ClassOptionActionSummary> {
        val level = hunterLevel(character)
        if (level <= 0) return emptyList()
        val bonus = focusBonus(level)
        return buildList {
            if (FEATURE_FOCUS in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_FOCUS, category = "Hunter", name = "Animal Focus",
                        action = "Swift (self) / Move (companion)",
                        resourceId = FOCUS_POOL, resourceCost = 1,
                        effect = "Spend 1 minute of focus. Aspects: " +
                            com.grimlore.app.content.HunterOptions.animalFoci.joinToString { it.name } +
                            ". Ability-score aspects grant +$bonus enhancement; skill aspects grant " +
                            "+${bonus + 2} competence. " +
                            "${animalFocusMinutes(level)} minutes/day.",
                    ),
                )
            }
            if (FEATURE_COMPANION in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_COMPANION, category = "Hunter", name = "Animal Companion",
                        action = "Passive",
                        effect = "Druid companion using hunter level as effective druid level. " +
                            "Precise Companion / Hunter Tactics share teamwork feats.",
                    ),
                )
            }
            if (FEATURE_TEAMWORK in features) {
                add(
                    ClassOptionActionSummary(
                        id = "hunter_teamwork_feat", category = "Hunter", name = "Teamwork Feat",
                        action = "Passive / grant",
                        effect = "Bonus teamwork feats at 3rd and every 3 levels; companion gains feats " +
                            "you have via Hunter Tactics.",
                    ),
                )
            }
        }
    }
}

// ── Shaman ──────────────────────────────────────────────────────────────────

object ShamanEngine {
    const val FEATURE_SPIRIT = "shaman_spirit"
    const val FEATURE_HEX = "shaman_hex"
    const val FEATURE_WANDERING = "shaman_wandering_spirit"
    const val FEATURE_SPIRIT_MAGIC = "shaman_spirit_magic"
    const val FEATURE_SPIRIT_ANIMAL = "shaman_spirit_animal"

    fun shamanLevel(character: Character) = character.levels.count { it.classId == "shaman" }

    fun hexDc(level: Int, wisMod: Int): Int = 10 + level / 2 + wisMod

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Shaman",
    )

    /**
     * Wandering spirit: reselect each day (1 "prep" use as tracker for daily choice).
     * Hex limits belong to the selected hex and are intentionally not pooled here.
     */
    fun resourcePools(character: Character, features: Set<String>): List<PoolDef> {
        val level = shamanLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            if (FEATURE_WANDERING in features) {
                add(
                    PoolDef(
                        "shaman_wandering_spirit", "Wandering Spirit", 1,
                        "Each day after rest, select a wandering spirit (not your primary). " +
                            "Gains spirit ability progression for that day.",
                    ),
                )
            }
            // Individual hexes own their limits (many are at-will with a per-target cooldown).
            // A shared pool based on the number of hexes known would create fictitious uses.
        }
    }

    fun classActions(character: Character, features: Set<String>, wisMod: Int): List<ClassOptionActionSummary> {
        val level = shamanLevel(character)
        if (level <= 0) return emptyList()
        val dc = hexDc(level, wisMod)
        return buildList {
            if (FEATURE_SPIRIT in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_SPIRIT, category = "Shaman", name = "Spirit",
                        action = "Passive",
                        effect = "Primary spirit grants spirit ability, spirit hex options, and spirit " +
                            "magic spells known. Select at 1st level.",
                    ),
                )
            }
            if (FEATURE_SPIRIT_MAGIC in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_SPIRIT_MAGIC, category = "Shaman", name = "Spirit Magic",
                        action = "Cast (uses shaman spell slot)",
                        effect = "Spontaneously cast a spell from your spirit magic list using a shaman " +
                            "spell slot of equal level (does not need to be prepared).",
                    ),
                )
            }
            if (FEATURE_HEX in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_HEX, category = "Shaman", name = "Hex",
                        action = "Varies (often standard)",
                        saveDc = dc,
                        effect = "Hex save DC $dc. Gain hexes as you level (spirit + shaman hexes).",
                    ),
                )
            }
            if (FEATURE_SPIRIT_ANIMAL in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_SPIRIT_ANIMAL, category = "Shaman", name = "Spirit Animal",
                        action = "Passive",
                        effect = "Familiar-like spirit animal with spirit-specific ability.",
                    ),
                )
            }
        }
    }
}

// ── Skald ───────────────────────────────────────────────────────────────────

object SkaldEngine {
    const val SONG_POOL = "skald_raging_song"
    const val FEATURE_SONG = "skald_raging_song"
    const val FEATURE_INSPIRED = "skald_inspired_rage"
    const val FEATURE_KENNING = "skald_spell_kenning"
    const val FEATURE_DR = "skald_dr"
    const val FEATURE_RAGE_POWER = "skald_rage_power"

    fun skaldLevel(character: Character) = character.levels.count { it.classId == "skald" }

    /** Rounds/day: 3 + Cha + 2 × (level − 1) after 1st. */
    fun ragingSongRounds(level: Int, chaMod: Int): Int {
        if (level <= 0) return 0
        return (3 + chaMod.coerceAtLeast(0) + 2 * (level - 1)).coerceAtLeast(1)
    }

    fun inspiredRageStrCon(level: Int): Int = when {
        level >= 16 -> 6
        level >= 8 -> 4
        else -> 2
    }

    fun inspiredRageWill(level: Int): Int = if (level <= 0) 0 else 1 + level / 4

    fun damageReduction(level: Int): Int = when {
        level >= 19 -> 3
        level >= 14 -> 2
        level >= 9 -> 1
        else -> 0
    }

    fun spellKenningUses(level: Int): Int = when {
        level >= 17 -> 3
        level >= 11 -> 2
        level >= 5 -> 1
        else -> 0
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Skald",
    )

    fun resourcePools(character: Character, chaMod: Int, features: Set<String>): List<PoolDef> {
        val level = skaldLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            if (FEATURE_SONG in features || FEATURE_INSPIRED in features) {
                add(
                    PoolDef(
                        SONG_POOL, "Raging Song", ragingSongRounds(level, chaMod),
                        "Rounds/day = 3 + Cha + 2×(level−1). Maintain as free action. " +
                            "Start standard (move@7, swift@13).",
                    ),
                )
            }
            val kenning = spellKenningUses(level)
            if (kenning > 0 && FEATURE_KENNING in features) {
                add(
                    PoolDef(
                        "skald_spell_kenning", "Spell Kenning", kenning,
                        "Cast a bard/cleric/sorcerer-wizard spell using a skald slot (min full-round). " +
                            "1/day at 5th, 2/day at 11th, 3/day at 17th.",
                    ),
                )
            }
        }
    }

    fun resolveModifiers(character: Character, features: Set<String>): List<StatModifier> {
        val level = skaldLevel(character)
        if (level <= 0) return emptyList()
        val dr = damageReduction(level)
        if (dr <= 0 || FEATURE_DR !in features) return emptyList()
        return listOf(
            StatModifier(StatTarget.DAMAGE_REDUCTION, dr, descriptor = "—"),
        )
    }

    fun classActions(character: Character, features: Set<String>, chaMod: Int): List<ClassOptionActionSummary> {
        val level = skaldLevel(character)
        if (level <= 0) return emptyList()
        val strCon = inspiredRageStrCon(level)
        val will = inspiredRageWill(level)
        return buildList {
            if (FEATURE_INSPIRED in features || FEATURE_SONG in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_INSPIRED, category = "Skald", name = "Inspired Rage",
                        action = "Start raging song (standard; faster later)",
                        resourceId = SONG_POOL, resourceCost = 1,
                        effect = "Allies who accept: +$strCon morale Str/Con, +$will Will, −1 AC. " +
                            "Skill/ability limits for allies (not skald). No fatigue after. " +
                            "Rounds: ${ragingSongRounds(level, chaMod)}/day.",
                    ),
                )
            }
            if (FEATURE_RAGE_POWER in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_RAGE_POWER, category = "Skald", name = "Rage Power",
                        action = "With inspired rage",
                        effect = "Grant selected rage powers to allies under inspired rage " +
                            "(skald level as barbarian level). No standard-action activation powers.",
                    ),
                )
            }
            if (spellKenningUses(level) > 0 && FEATURE_KENNING in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_KENNING, category = "Skald", name = "Spell Kenning",
                        action = "Full-round (min)",
                        resourceId = "skald_spell_kenning", resourceCost = 1,
                        effect = "Expend skald slot to cast bard/cleric/sorc-wiz spell of that level. " +
                            "${spellKenningUses(level)}/day.",
                    ),
                )
            }
        }
    }
}

// ── Slayer ──────────────────────────────────────────────────────────────────

object SlayerEngine {
    const val FEATURE_STUDIED = "slayer_studied_target"
    const val FEATURE_SNEAK = "slayer_sneak_attack"
    const val FEATURE_STALKER = "slayer_stalker"
    const val FEATURE_QUARRY = "slayer_quarry"

    fun slayerLevel(character: Character) = character.levels.count { it.classId == "slayer" }

    /** Studied target bonus: +1 at 1st, +2 at 5, +3 at 10, +4 at 15, +5 at 20. */
    fun studiedTargetBonus(level: Int): Int = when {
        level >= 20 -> 5
        level >= 15 -> 4
        level >= 10 -> 3
        level >= 5 -> 2
        level >= 1 -> 1
        else -> 0
    }

    /** Max simultaneous studied targets: 1, +1 at 5/10/15/20. */
    fun studiedTargetCount(level: Int): Int = studiedTargetBonus(level).coerceAtLeast(1)

    /** Sneak attack dice: 1d6 at 3rd, +1d6 every 3 levels. */
    fun sneakAttackDice(level: Int): Int = if (level < 3) 0 else (level / 3)

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.MANUAL,
        val source: String = "Slayer",
    )

    fun resourcePools(character: Character, features: Set<String>): List<PoolDef> {
        val level = slayerLevel(character)
        if (level <= 0 || FEATURE_STUDIED !in features) return emptyList()
        return listOf(
            PoolDef(
                "slayer_studied_target", "Studied Target slots", studiedTargetCount(level),
                "Max simultaneous studied targets. Move action (swift at 7th with Stalker). " +
                    "Bonus +${studiedTargetBonus(level)} attack/damage/Bluff/Knowledge/Perception/" +
                    "Sense Motive/Survival vs targets. Manual tracking of who is studied.",
                recovery = ResourceRecovery.MANUAL,
            ),
        )
    }

    fun classActions(
        character: Character,
        features: Set<String>,
        studiedActive: Boolean,
        bab: Int,
    ): List<ClassOptionActionSummary> {
        val level = slayerLevel(character)
        if (level <= 0) return emptyList()
        val bonus = studiedTargetBonus(level)
        val dice = sneakAttackDice(level)
        return buildList {
            if (FEATURE_STUDIED in features) {
                val studiedEffect = if (studiedActive) {
                    "ACTIVE: +$bonus attack, damage, and relevant skills vs studied targets " +
                        "(up to ${studiedTargetCount(level)})."
                } else {
                    "Study a target: +$bonus insight attack/damage and skill checks vs them. " +
                        "Max ${studiedTargetCount(level)} targets."
                }
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_STUDIED, category = "Slayer", name = "Studied Target",
                        action = if (level >= 7) "Swift (Stalker)" else "Move",
                        resourceId = "slayer_studied_target", resourceCost = 0,
                        attackBonus = if (studiedActive) bab + bonus else null,
                        damage = if (studiedActive) "+$bonus vs studied" else null,
                        effect = studiedEffect,
                    ),
                )
            }
            if (dice > 0 && FEATURE_SNEAK in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_SNEAK, category = "Slayer", name = "Sneak Attack",
                        action = "With attack (flank or denied Dex)",
                        damage = "${dice}d6 precision",
                        effect = "Precision ${dice}d6 when flanking or target denied Dex to AC.",
                    ),
                )
            }
            if (FEATURE_QUARRY in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_QUARRY, category = "Slayer", name = "Quarry",
                        action = "Standard",
                        effect = "Designate quarry among studied targets: +2 attack, track at full speed, " +
                            "crit range improved (see feature). 1 quarry at a time.",
                    ),
                )
            }
        }
    }
}

// ── Warpriest ───────────────────────────────────────────────────────────────

object WarpriestEngine {
    const val FERVOR_POOL = "warpriest_fervor"
    const val SACRED_WEAPON_POOL = "warpriest_sacred_weapon_rounds"
    const val SACRED_ARMOR_POOL = "warpriest_sacred_armor_minutes"
    const val FEATURE_FERVOR = "warpriest_fervor"
    const val FEATURE_SACRED_WEAPON = "warpriest_sacred_weapon"
    const val FEATURE_SACRED_ARMOR = "warpriest_sacred_armor"
    const val FEATURE_BLESSINGS = "warpriest_blessings"
    const val FEATURE_CHANNEL = "warpriest_channel_energy"

    fun warpriestLevel(character: Character) = character.levels.count { it.classId == "warpriest" }

    /** Fervor uses: ½ level + Wis (min 1) from 2nd. */
    fun fervorUses(level: Int, wisMod: Int): Int {
        if (level < 2) return 0
        return (level / 2 + wisMod).coerceAtLeast(1)
    }

    fun fervorHealDice(level: Int): Int = 1 + (level - 2).coerceAtLeast(0) / 3 // 1d6 at 2, +1d6 every 3

    /** Sacred weapon enhancement: +1 at 4, +2 at 8, +3 at 12, +4 at 16, +5 at 20. */
    fun sacredWeaponBonus(level: Int): Int = when {
        level >= 20 -> 5
        level >= 16 -> 4
        level >= 12 -> 3
        level >= 8 -> 2
        level >= 4 -> 1
        else -> 0
    }

    fun sacredArmorBonus(level: Int): Int = when {
        level >= 19 -> 5
        level >= 16 -> 4
        level >= 13 -> 3
        level >= 10 -> 2
        level >= 7 -> 1
        else -> 0
    }

    /** Blessing major uses share fervor-like: 3 + ½ level. */
    fun blessingUses(level: Int): Int = if (level <= 0) 0 else (3 + level / 2)

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Warpriest",
    )

    fun resourcePools(character: Character, wisMod: Int, features: Set<String>): List<PoolDef> {
        val level = warpriestLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            if (FEATURE_FERVOR in features) {
                val uses = fervorUses(level, wisMod)
                if (uses > 0) {
                    add(
                        PoolDef(
                            FERVOR_POOL, "Fervor", uses,
                            "½ level + Wis/day. Swift: heal self ${fervorHealDice(level)}d6 or cast a " +
                                "harmless prepared warpriest spell on self as a swift action (expends slot). " +
                                "Also powers some blessings.",
                        ),
                    )
                }
            }
            if (FEATURE_BLESSINGS in features) {
                add(
                    PoolDef(
                        "warpriest_blessings", "Blessings", blessingUses(level),
                        "Minor blessings from 1st; major from 10th. Uses/day = 3 + ½ level. " +
                            "Restores with daily prayer.",
                    ),
                )
            }
            if (FEATURE_SACRED_WEAPON in features && sacredWeaponBonus(level) > 0) {
                add(
                    PoolDef(
                        SACRED_WEAPON_POOL, "Sacred Weapon", level,
                        "Rounds/day equal warpriest level; rounds need not be consecutive. " +
                            "Activate one sacred weapon as a swift action.",
                    ),
                )
            }
            if (FEATURE_SACRED_ARMOR in features && sacredArmorBonus(level) > 0) {
                add(
                    PoolDef(
                        SACRED_ARMOR_POOL, "Sacred Armor", level,
                        "Minutes/day equal warpriest level, spent in 1-minute increments. " +
                            "Activate as a swift action.",
                    ),
                )
            }
            // Channel Energy spends two uses from Fervor; it has no independent pool.
        }
    }

    fun classActions(character: Character, features: Set<String>, wisMod: Int): List<ClassOptionActionSummary> {
        val level = warpriestLevel(character)
        if (level <= 0) return emptyList()
        val sw = sacredWeaponBonus(level)
        val sa = sacredArmorBonus(level)
        val healDice = fervorHealDice(level)
        return buildList {
            if (FEATURE_FERVOR in features && fervorUses(level, wisMod) > 0) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_FERVOR, category = "Warpriest", name = "Fervor",
                        action = "Standard (touch) / Swift (self)",
                        resourceId = FERVOR_POOL, resourceCost = 1,
                        damage = "${healDice}d6 healing or harm",
                        effect = "Heal or harm by touch for ${healDice}d6; self-healing is swift. " +
                            "Alternatively cast a prepared warpriest " +
                            "spell targeting only you as a swift action (expends the spell). " +
                            "${fervorUses(level, wisMod)}/day.",
                    ),
                )
            }
            if (FEATURE_SACRED_WEAPON in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_SACRED_WEAPON, category = "Warpriest", name = "Sacred Weapon",
                        action = "Swift",
                        resourceId = SACRED_WEAPON_POOL.takeIf { sw > 0 },
                        resourceCost = if (sw > 0) 1 else 0,
                        effect = if (sw > 0) {
                            "Enhance deity's favored weapon (or focus weapon): +$sw enhancement " +
                                "for 1 round per resource spent (scales 4/8/12/16/20). Damage die steps with level " +
                                "when using sacred weapon damage."
                        } else {
                            "Deal sacred weapon damage dice with focus weapon (1st). Enhancement " +
                                "bonus begins at 4th."
                        },
                    ),
                )
            }
            if (sa > 0 && FEATURE_SACRED_ARMOR in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_SACRED_ARMOR, category = "Warpriest", name = "Sacred Armor",
                        action = "Swift",
                        resourceId = SACRED_ARMOR_POOL, resourceCost = 1,
                        effect = "Armor gains +$sa enhancement; spend 1 minute from the daily pool.",
                    ),
                )
            }
            if (FEATURE_BLESSINGS in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_BLESSINGS, category = "Warpriest", name = "Blessings",
                        action = "Swift (typical)",
                        resourceId = "warpriest_blessings", resourceCost = 1,
                        effect = "Two blessings of your deity (or domains). Minor from 1st; major 10th. " +
                            "${blessingUses(level)} uses/day. Catalog: WarpriestOptions blessings.",
                    ),
                )
            }
            if (FEATURE_CHANNEL in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_CHANNEL, category = "Warpriest", name = "Channel Energy",
                        action = "Standard",
                        resourceId = FERVOR_POOL, resourceCost = 2,
                        damage = "${healDice}d6 positive/negative energy",
                        saveDc = 10 + level / 2 + wisMod,
                        effect = "30-foot burst; expend 2 fervor. Heal or damage according to " +
                            "channel choice; Will half when damaging.",
                    ),
                )
            }
        }
    }
}

// ── Swashbuckler ────────────────────────────────────────────────────────────

object SwashbucklerEngine {
    const val PANACHE_POOL = "swashbuckler_panache"
    const val FEATURE_PANACHE = "swashbuckler_panache"
    const val FEATURE_DEEDS = "swashbuckler_deeds"
    const val FEATURE_CHARMED = "swashbuckler_charmed_life"
    const val FEATURE_NIMBLE = "swashbuckler_nimble"
    const val FEATURE_FINESSE = "swashbuckler_swashbuckler_finesse"
    const val FEATURE_WEAPON_TRAINING = "swashbuckler_swashbuckler_weapon_training"

    fun swashbucklerLevel(character: Character) =
        character.levels.count { it.classId == "swashbuckler" }

    /** Panache pool maximum = Charisma modifier (min 1). */
    fun panacheMaximum(chaMod: Int): Int = chaMod.coerceAtLeast(1)

    /** Charmed Life uses/day: 3 at 2nd, +1 at 6/10/14/18. */
    fun charmedLifeUses(level: Int): Int = when {
        level < 2 -> 0
        level < 6 -> 3
        level < 10 -> 4
        level < 14 -> 5
        level < 18 -> 6
        else -> 7
    }

    /** Nimble dodge AC: +1 at 3rd, +1 every 4 levels (7/11/15/19). */
    fun nimbleBonus(level: Int): Int = when {
        level >= 19 -> 5
        level >= 15 -> 4
        level >= 11 -> 3
        level >= 7 -> 2
        level >= 3 -> 1
        else -> 0
    }

    /** Weapon training bonus: +1 at 5th, +1 every 4 levels. */
    fun weaponTrainingBonus(level: Int): Int = when {
        level >= 17 -> 4
        level >= 13 -> 3
        level >= 9 -> 2
        level >= 5 -> 1
        else -> 0
    }

    /** Precise Strike precision dice = swashbuckler level (while ≥1 panache). */
    fun preciseStrikeDamage(level: Int): String =
        if (level <= 0) "—" else "${level}"

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Swashbuckler",
    )

    fun resourcePools(character: Character, chaMod: Int, features: Set<String>): List<PoolDef> {
        val level = swashbucklerLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            if (FEATURE_PANACHE in features) {
                add(
                    PoolDef(
                        PANACHE_POOL, "Panache", panacheMaximum(chaMod),
                        "Maximum = Cha modifier (min 1). Restores with daily preparation. " +
                            "Regain 1 panache on a critical hit or killing blow with a light or " +
                            "one-handed piercing melee weapon.",
                    ),
                )
            }
            val cl = charmedLifeUses(level)
            if (cl > 0 && FEATURE_CHARMED in features) {
                add(
                    PoolDef(
                        "swashbuckler_charmed_life", "Charmed Life", cl,
                        "Add Cha to a saving throw as an immediate action before the roll. " +
                            "$cl/day (3 at 2nd, +1 at 6/10/14/18).",
                    ),
                )
            }
        }
    }

    fun resolveModifiers(character: Character, features: Set<String>): List<StatModifier> {
        val level = swashbucklerLevel(character)
        if (level <= 0) return emptyList()
        val nimble = nimbleBonus(level)
        if (nimble <= 0 || FEATURE_NIMBLE !in features) return emptyList()
        return listOf(
            StatModifier(StatTarget.ARMOR_CLASS, nimble, bonusType = BonusType.DODGE),
            StatModifier(StatTarget.TOUCH_ARMOR_CLASS, nimble, bonusType = BonusType.DODGE),
        )
    }

    fun classActions(
        character: Character,
        features: Set<String>,
        chaMod: Int,
        bab: Int,
    ): List<ClassOptionActionSummary> {
        val level = swashbucklerLevel(character)
        if (level <= 0) return emptyList()
        val deeds = com.grimlore.app.content.SwashbucklerOptions.deedsAvailableAt(level)
        return buildList {
            if (FEATURE_PANACHE in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_PANACHE, category = "Swashbuckler", name = "Panache",
                        action = "Resource",
                        resourceId = PANACHE_POOL, resourceCost = 0,
                        effect = "Pool ${panacheMaximum(chaMod)}. Fuels deeds. Regain on crit/kill " +
                            "with light or one-handed piercing melee.",
                    ),
                )
            }
            if (FEATURE_FINESSE in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_FINESSE, category = "Swashbuckler", name = "Swashbuckler Finesse",
                        action = "Passive",
                        effect = "Weapon Finesse with light or one-handed piercing melee weapons; " +
                            "use Cha instead of Int for Combat Expertise prerequisites.",
                    ),
                )
            }
            val wt = weaponTrainingBonus(level)
            if (wt > 0 && FEATURE_WEAPON_TRAINING in features) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_WEAPON_TRAINING, category = "Swashbuckler",
                        name = "Swashbuckler Weapon Training",
                        action = "Passive",
                        attackBonus = bab + wt,
                        damage = "+$wt",
                        effect = "+$wt attack and damage with light or one-handed piercing melee weapons.",
                    ),
                )
            }
            if (FEATURE_CHARMED in features && charmedLifeUses(level) > 0) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_CHARMED, category = "Swashbuckler", name = "Charmed Life",
                        action = "Immediate (before roll)",
                        resourceId = "swashbuckler_charmed_life", resourceCost = 1,
                        effect = "Add Cha ($chaMod) to one saving throw. " +
                            "${charmedLifeUses(level)}/day.",
                    ),
                )
            }
            // Headline deeds as live actions (full catalog is SwashbucklerOptions.deedSpecs).
            for (deed in deeds.takeIf { FEATURE_DEEDS in features }.orEmpty()) {
                val cost = when {
                    deed.id.endsWith("stunning_stab") -> 2
                    deed.id.contains("precise_strike") ||
                        deed.id.contains("kip_up") ||
                        deed.id.contains("initiative") ||
                        deed.id.contains("evasive") ||
                        deed.id.contains("grace") ||
                        deed.id.contains("subtle") ||
                        deed.id.contains("edge") -> 0
                    else -> 1
                }
                add(
                    ClassOptionActionSummary(
                        id = deed.id, category = "Swashbuckler Deed", name = deed.name,
                        action = when {
                            deed.minLevel >= 15 && deed.id.contains("perfect") -> "Full-round"
                            deed.id.contains("dodging") || deed.id.contains("parry") -> "Immediate"
                            deed.id.contains("precise") -> "Passive (with panache)"
                            else -> "Varies"
                        },
                        resourceId = if (cost > 0) PANACHE_POOL else null,
                        resourceCost = cost,
                        damage = if (deed.id.contains("precise_strike")) {
                            "+${preciseStrikeDamage(level)} precision"
                        } else {
                            null
                        },
                        effect = deed.description,
                    ),
                )
            }
        }
    }
}

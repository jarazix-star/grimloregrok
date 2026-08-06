package com.grimlore.app.engine

import com.grimlore.app.content.UnchainedClasses
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Summoner L3 partial-core package for **classic APG summoner** and shared formulas used by
 * Unchained pools/actions.
 *
 * Eidolon progression (HD, evolutions, base forms) remains in [PortfolioEngine] /
 * [EidolonEvolutionEngine] / [EidolonProgressionEngine]. This engine owns summoner-side daily
 * resources and class-action surfaces: Summon Monster SLA, Bond Senses, Maker's Call,
 * Transposition, Merge Forms, Twin Eidolon, Shield Ally notes, Aspect notes.
 *
 * Sources: Advanced Player's Guide (summoner); Unchained summoner feature text for pool parity.
 */
object SummonerEngine {
    const val CLASS_ID = "summoner"
    const val UNCHAINED_ID = UnchainedClasses.SUMMONER_ID

    // Classic feature ids
    const val FEATURE_EIDOLON = "summoner_eidolon"
    const val FEATURE_LIFE_LINK = "summoner_life_link"
    const val FEATURE_SUMMON_MONSTER = "summoner_summon_monster"
    const val FEATURE_BOND_SENSES = "summoner_bond_senses"
    const val FEATURE_SHIELD_ALLY = "summoner_shield_ally"
    const val FEATURE_MAKERS_CALL = "summoner_makers_call"
    const val FEATURE_TRANSPOSITION = "summoner_transposition"
    const val FEATURE_ASPECT = "summoner_aspect"
    const val FEATURE_GREATER_SHIELD = "summoner_greater_shield_ally"
    const val FEATURE_LIFE_BOND = "summoner_life_bond"
    const val FEATURE_MERGE_FORMS = "summoner_merge_forms"
    const val FEATURE_GREATER_ASPECT = "summoner_greater_aspect"
    const val FEATURE_GATE = "summoner_gate"
    const val FEATURE_TWIN = "summoner_twin_eidolon"
    const val FEATURE_BROOD_EIDOLONS = "summoner_broodmaster_eidolon_brood"
    const val FEATURE_MASTER_LESSER_EIDOLON = "summoner_master_summoner_lesser_eidolon"
    const val FEATURE_MASTER_SUMMONING = "summoner_master_summoner_summoning_mastery"
    const val FEATURE_SYNTH_FUSED_EIDOLON = "summoner_synthesist_fused_eidolon"

    // Unchained feature ids
    const val U_FEATURE_SUMMON = "summoner_unchained_summon_monster"
    const val U_FEATURE_BOND = "summoner_unchained_bond_senses"
    const val U_FEATURE_MAKERS = "summoner_unchained_makers_call"
    const val U_FEATURE_MERGE = "summoner_unchained_merge_forms"
    const val U_FEATURE_TWIN = "summoner_unchained_twin_eidolon"
    const val U_FEATURE_SHIELD = "summoner_unchained_shield_ally"
    const val U_FEATURE_GREATER_SHIELD = "summoner_unchained_greater_shield_ally"
    const val U_FEATURE_ASPECT = "summoner_unchained_aspect"
    const val U_FEATURE_GREATER_ASPECT = "summoner_unchained_greater_aspect"
    const val U_FEATURE_LIFE_LINK = "summoner_unchained_life_link"
    const val U_FEATURE_LIFE_BOND = "summoner_unchained_life_bond"
    const val U_FEATURE_TRANSPOSITION = "summoner_unchained_transposition"
    const val U_FEATURE_EIDOLON = "summoner_unchained_eidolon"
    const val U_FEATURE_GATE = "summoner_unchained_gate"

    /** Combined summoner levels (classic + unchained). Rare dual-track builds add both. */
    fun summonerLevel(character: Character): Int =
        character.levels.count { it.classId == CLASS_ID || it.classId == UNCHAINED_ID }

    fun classicLevel(character: Character): Int =
        character.levels.count { it.classId == CLASS_ID }

    fun unchainedLevel(character: Character): Int =
        character.levels.count { it.classId == UNCHAINED_ID }

    fun isUnchained(character: Character): Boolean = unchainedLevel(character) > 0

    /**
     * APG Table: evolution points by summoner level (index = level).
     * 1→3 … 20→26 (matches [PortfolioEngine] private table).
     */
    val EVOLUTION_POINTS_BY_LEVEL: List<Int> = listOf(
        0, 3, 4, 5, 7, 8, 9, 10, 11, 13, 14, 15, 16, 17, 19, 20, 21, 22, 23, 25, 26,
    )

    fun evolutionPool(level: Int): Int =
        EVOLUTION_POINTS_BY_LEVEL.getOrElse(level.coerceIn(0, 20)) { 0 }

    /**
     * Effective level used by the summoner-side evolution budget. Standard, fused, and brood
     * eidolons use full level; Master Summoner's lesser eidolon uses half level (minimum 1).
     * Alternate eidolon replacements remain at zero until their own progression is modeled.
     */
    fun evolutionPoolLevel(character: Character, features: Set<String>): Int {
        val classic = classicLevel(character)
        val classicEffective = when {
            FEATURE_EIDOLON in features -> classic
            FEATURE_MASTER_LESSER_EIDOLON in features && classic > 0 -> (classic / 2).coerceAtLeast(1)
            FEATURE_SYNTH_FUSED_EIDOLON in features || FEATURE_BROOD_EIDOLONS in features -> classic
            else -> 0
        }
        val unchained = unchainedLevel(character).takeIf { U_FEATURE_EIDOLON in features } ?: 0
        return maxOf(classicEffective, unchained)
    }

    /** Summon Monster SLA uses/day = 3 + Cha (min 1). */
    fun summonMonsterUsesPerDay(chaMod: Int): Int = (3 + chaMod).coerceAtLeast(1)

    /** Ultimate Magic Master Summoner replacement: 5 + Cha uses/day. */
    fun summoningMasteryUsesPerDay(chaMod: Int): Int = (5 + chaMod).coerceAtLeast(0)

    /**
     * Highest summon monster roman numeral available: I at 1st, +1 every 2 levels (II at 3rd … IX at 17th).
     * At 19th classic can use gate or SM IX; report 9 for SLA power.
     */
    fun summonMonsterMaxSpellLevel(summonerLevel: Int): Int = when {
        summonerLevel < 1 -> 0
        summonerLevel >= 17 -> 9
        else -> 1 + (summonerLevel - 1) / 2
    }

    fun summonMonsterRoman(summonerLevel: Int): String {
        val n = summonMonsterMaxSpellLevel(summonerLevel)
        return listOf("", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX").getOrElse(n) { "IX" }
    }

    /** Bond Senses: rounds/day = summoner level (from 2nd). */
    fun bondSensesRoundsPerDay(level: Int): Int = if (level < 2) 0 else level

    /** Maker's Call: 1/day at 6th, +1 every 4 levels (10, 14, 18). */
    fun makersCallUsesPerDay(level: Int): Int =
        if (level < 6) 0 else 1 + (level - 6) / 4

    /** Merge Forms: rounds/day = level (from 16th). */
    fun mergeFormsRoundsPerDay(level: Int): Int = if (level < 16) 0 else level

    /** Twin Eidolon: minutes/day = level (from 20th). */
    fun twinEidolonMinutesPerDay(level: Int): Int = if (level < 20) 0 else level

    /** Aspect: max evolution points divertable to summoner (2; Greater Aspect 6). */
    fun aspectMaxPoints(features: Set<String>): Int = when {
        FEATURE_GREATER_ASPECT in features || U_FEATURE_GREATER_ASPECT in features -> 6
        FEATURE_ASPECT in features || U_FEATURE_ASPECT in features -> 2
        else -> 0
    }

    /**
     * Shield Ally bonuses while within eidolon reach (combat adjacency — not always-on sheet mods).
     * Greater: summoner +4 shield AC / +4 circumstance saves; allies +2.
     */
    fun shieldAllySummonerBonus(features: Set<String>): Int = when {
        FEATURE_GREATER_SHIELD in features || U_FEATURE_GREATER_SHIELD in features -> 4
        FEATURE_SHIELD_ALLY in features || U_FEATURE_SHIELD in features -> 2
        else -> 0
    }

    /**
     * Optional always-on approximation when [Character] flags shield ally active — not modeled as a
     * Character field yet; exposed for consumers that pass an active flag.
     */
    fun shieldAllyModifiers(active: Boolean, features: Set<String>): List<StatModifier> {
        if (!active) return emptyList()
        val bonus = shieldAllySummonerBonus(features)
        if (bonus <= 0) return emptyList()
        return listOf(
            StatModifier(StatTarget.ARMOR_CLASS, bonus, bonusType = BonusType.SHIELD),
            StatModifier(StatTarget.SAVE_FORTITUDE, bonus, bonusType = BonusType.CIRCUMSTANCE),
            StatModifier(StatTarget.SAVE_REFLEX, bonus, bonusType = BonusType.CIRCUMSTANCE),
            StatModifier(StatTarget.SAVE_WILL, bonus, bonusType = BonusType.CIRCUMSTANCE),
        )
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String,
    )

    /**
     * Resource pools for classic and/or unchained summoner levels present on the character.
     * Ids keep classic vs unchained prefixes so live-play ledgers do not collide.
     */
    fun resourcePools(
        character: Character,
        features: Set<String>,
        chaMod: Int,
    ): List<PoolDef> {
        val classic = classicLevel(character)
        val unchained = unchainedLevel(character)
        return buildList {
            if (classic > 0) {
                if (FEATURE_SUMMON_MONSTER in features) {
                    add(
                        PoolDef(
                            "summoner_summon_monster", "Summon Monster",
                            summonMonsterUsesPerDay(chaMod),
                            "Restores with daily preparation. Usable only while eidolon is not summoned. " +
                                "SLA power: summon monster ${summonMonsterRoman(classic)} " +
                                "(1 min/level).",
                            source = "Summoner (APG)",
                        ),
                    )
                }
                if (FEATURE_MASTER_SUMMONING in features) {
                    add(
                        PoolDef(
                            "summoner_master_summoning_mastery", "Summoning Mastery",
                            summoningMasteryUsesPerDay(chaMod),
                            "Restores with daily preparation. SLA power: summon monster ${summonMonsterRoman(classic)}. " +
                                "May be used while the lesser eidolon is summoned, but only one summon may then remain active.",
                            source = "Master Summoner (Ultimate Magic)",
                        ),
                    )
                }
                if (FEATURE_BOND_SENSES in features) {
                    add(
                        PoolDef(
                            "summoner_bond_senses", "Bond Senses",
                            bondSensesRoundsPerDay(classic),
                            "Rounds/day = summoner level. Share eidolon senses (same plane).",
                            source = "Summoner (APG)",
                        ),
                    )
                }
                if (FEATURE_MAKERS_CALL in features) {
                    add(
                        PoolDef(
                            "summoner_makers_call", "Maker's Call",
                            makersCallUsesPerDay(classic),
                            "Uses restore with daily preparation. Call eidolon as dimension door.",
                            source = "Summoner (APG)",
                        ),
                    )
                }
                if (FEATURE_MERGE_FORMS in features) {
                    add(
                        PoolDef(
                            "summoner_merge_forms", "Merge Forms",
                            mergeFormsRoundsPerDay(classic),
                            "Rounds/day = summoner level. Full-round to merge with eidolon.",
                            source = "Summoner (APG)",
                        ),
                    )
                }
                if (FEATURE_TWIN in features) {
                    add(
                        PoolDef(
                            "summoner_twin_eidolon", "Twin Eidolon",
                            twinEidolonMinutesPerDay(classic),
                            "Minutes/day = level (1-minute increments). Assume eidolon form.",
                            source = "Summoner (APG)",
                        ),
                    )
                }
            }
            if (unchained > 0) {
                if (U_FEATURE_SUMMON in features) {
                    add(
                        PoolDef(
                            "summoner_unchained_summon_monster", "Summon Monster",
                            summonMonsterUsesPerDay(chaMod),
                            "Restores with daily preparation. Usable only while eidolon is not summoned. " +
                                "Power scales by level (${summonMonsterRoman(unchained)}).",
                            source = "Summoner (Unchained)",
                        ),
                    )
                }
                if (U_FEATURE_BOND in features) {
                    add(
                        PoolDef(
                            "summoner_unchained_bond_senses", "Bond Senses",
                            bondSensesRoundsPerDay(unchained),
                            "Rounds restore with daily preparation.",
                            source = "Summoner (Unchained)",
                        ),
                    )
                }
                if (U_FEATURE_MAKERS in features) {
                    add(
                        PoolDef(
                            "summoner_unchained_makers_call", "Maker's Call",
                            makersCallUsesPerDay(unchained),
                            "Uses restore with daily preparation.",
                            source = "Summoner (Unchained)",
                        ),
                    )
                }
                if (U_FEATURE_MERGE in features) {
                    add(
                        PoolDef(
                            "summoner_unchained_merge_forms", "Merge Forms",
                            mergeFormsRoundsPerDay(unchained),
                            "Rounds restore with daily preparation.",
                            source = "Summoner (Unchained)",
                        ),
                    )
                }
                if (U_FEATURE_TWIN in features) {
                    add(
                        PoolDef(
                            "summoner_unchained_twin_eidolon", "Twin Eidolon",
                            twinEidolonMinutesPerDay(unchained),
                            "Minutes restore with daily preparation (1-minute increments).",
                            source = "Summoner (Unchained)",
                        ),
                    )
                }
            }
        }
    }

    fun classActions(
        character: Character,
        features: Set<String>,
        chaMod: Int,
    ): List<ClassOptionActionSummary> {
        val classic = classicLevel(character)
        val unchained = unchainedLevel(character)
        val level = summonerLevel(character)
        if (level <= 0) return emptyList()
        // Prefer classic labels when classic levels exist; otherwise unchained feature set.
        val useClassic = classic > 0
        val lvl = if (useClassic) classic else unchained
        val f = features

        fun has(classicId: String, unchainedId: String): Boolean =
            if (useClassic) classicId in f else unchainedId in f

        return buildList {
            if (has(FEATURE_EIDOLON, U_FEATURE_EIDOLON)) {
                add(
                    ClassOptionActionSummary(
                        id = if (useClassic) FEATURE_EIDOLON else U_FEATURE_EIDOLON,
                        category = "Summoner",
                        name = "Eidolon",
                        action = "1-minute ritual",
                        effect = "Summon linked eidolon. Evolution pool ${evolutionPool(lvl)} at level $lvl. " +
                            "Banished if summoner unconscious/asleep/killed. See portfolio eidolon actor.",
                    ),
                )
            }
            if (has(FEATURE_LIFE_LINK, U_FEATURE_LIFE_LINK)) {
                add(
                    ClassOptionActionSummary(
                        id = if (useClassic) FEATURE_LIFE_LINK else U_FEATURE_LIFE_LINK,
                        category = "Summoner",
                        name = "Life Link",
                        action = "Reaction / passive range",
                        effect = "Sacrifice HP as reaction to prevent eidolon banishing from damage. " +
                            "Eidolon free within 100 ft; farther distances cost summoner HP/round.",
                    ),
                )
            }
            if (has(FEATURE_SUMMON_MONSTER, U_FEATURE_SUMMON)) {
                val poolId = if (useClassic) "summoner_summon_monster" else "summoner_unchained_summon_monster"
                add(
                    ClassOptionActionSummary(
                        id = if (useClassic) FEATURE_SUMMON_MONSTER else U_FEATURE_SUMMON,
                        category = "Summoner",
                        name = "Summon Monster ${summonMonsterRoman(lvl)}",
                        action = "Standard (Sp)",
                        resourceId = poolId,
                        resourceCost = 1,
                        effect = "${summonMonsterUsesPerDay(chaMod)} uses/day (3+Cha). " +
                            "Only while eidolon is not summoned. Duration 1 min/level.",
                    ),
                )
            }
            if (useClassic && FEATURE_MASTER_SUMMONING in f) {
                add(
                    ClassOptionActionSummary(
                        id = FEATURE_MASTER_SUMMONING,
                        category = "Summoner",
                        name = "Summoning Mastery",
                        action = "Standard action",
                        resourceId = "summoner_master_summoning_mastery",
                        effect = "${summoningMasteryUsesPerDay(chaMod)} uses/day (5+Cha). Cast summon monster " +
                            "${summonMonsterRoman(classic)} as a spell-like ability. " +
                            "Usable while the lesser eidolon is present; only one summon may then remain active.",
                    ),
                )
            }
            if (has(FEATURE_BOND_SENSES, U_FEATURE_BOND)) {
                val poolId = if (useClassic) "summoner_bond_senses" else "summoner_unchained_bond_senses"
                add(
                    ClassOptionActionSummary(
                        id = if (useClassic) FEATURE_BOND_SENSES else U_FEATURE_BOND,
                        category = "Summoner",
                        name = "Bond Senses",
                        action = "Standard",
                        resourceId = poolId,
                        resourceCost = 1,
                        effect = "${bondSensesRoundsPerDay(lvl)} rounds/day. Share eidolon senses (same plane).",
                    ),
                )
            }
            if (has(FEATURE_SHIELD_ALLY, U_FEATURE_SHIELD) ||
                has(FEATURE_GREATER_SHIELD, U_FEATURE_GREATER_SHIELD)) {
                val bonus = shieldAllySummonerBonus(f)
                add(
                    ClassOptionActionSummary(
                        id = if (useClassic) FEATURE_SHIELD_ALLY else U_FEATURE_SHIELD,
                        category = "Summoner",
                        name = if (bonus >= 4) "Greater Shield Ally" else "Shield Ally",
                        action = "Passive (within eidolon reach)",
                        effect = "+$bonus shield AC and +$bonus circumstance on saves while within " +
                            "eidolon's reach (eidolon not grappled/helpless/etc.)." +
                            if (bonus >= 4) " Allies in reach gain +2." else "",
                    ),
                )
            }
            if (has(FEATURE_MAKERS_CALL, U_FEATURE_MAKERS)) {
                val poolId = if (useClassic) "summoner_makers_call" else "summoner_unchained_makers_call"
                add(
                    ClassOptionActionSummary(
                        id = if (useClassic) FEATURE_MAKERS_CALL else U_FEATURE_MAKERS,
                        category = "Summoner",
                        name = "Maker's Call",
                        action = "Standard",
                        resourceId = poolId,
                        resourceCost = 1,
                        effect = "${makersCallUsesPerDay(lvl)} uses/day. Dimension door eidolon to you (CL = level).",
                    ),
                )
            }
            if (has(FEATURE_TRANSPOSITION, U_FEATURE_TRANSPOSITION)) {
                add(
                    ClassOptionActionSummary(
                        id = if (useClassic) FEATURE_TRANSPOSITION else U_FEATURE_TRANSPOSITION,
                        category = "Summoner",
                        name = "Transposition",
                        action = "Standard (uses Maker's Call)",
                        resourceId = if (useClassic) "summoner_makers_call" else "summoner_unchained_makers_call",
                        resourceCost = 1,
                        effect = "Spend a Maker's Call use to swap places with the eidolon.",
                    ),
                )
            }
            if (has(FEATURE_ASPECT, U_FEATURE_ASPECT) ||
                has(FEATURE_GREATER_ASPECT, U_FEATURE_GREATER_ASPECT)) {
                val maxPts = aspectMaxPoints(f)
                add(
                    ClassOptionActionSummary(
                        id = if (useClassic) FEATURE_ASPECT else U_FEATURE_ASPECT,
                        category = "Summoner",
                        name = if (maxPts >= 6) "Greater Aspect" else "Aspect",
                        action = "Build choice",
                        effect = "Divert up to $maxPts evolution point(s) from the eidolon to yourself " +
                            "(not ability increase evolutions).",
                    ),
                )
            }
            if (has(FEATURE_LIFE_BOND, U_FEATURE_LIFE_BOND)) {
                add(
                    ClassOptionActionSummary(
                        id = if (useClassic) FEATURE_LIFE_BOND else U_FEATURE_LIFE_BOND,
                        category = "Summoner",
                        name = "Life Bond",
                        action = "Passive",
                        effect = "While eidolon has ≥1 HP, damage that would drop you below 0 transfers " +
                            "to the eidolon 1 HP at a time.",
                    ),
                )
            }
            if (has(FEATURE_MERGE_FORMS, U_FEATURE_MERGE)) {
                val poolId = if (useClassic) "summoner_merge_forms" else "summoner_unchained_merge_forms"
                add(
                    ClassOptionActionSummary(
                        id = if (useClassic) FEATURE_MERGE_FORMS else U_FEATURE_MERGE,
                        category = "Summoner",
                        name = "Merge Forms",
                        action = "Full-round",
                        resourceId = poolId,
                        resourceCost = 1,
                        effect = "${mergeFormsRoundsPerDay(lvl)} rounds/day. Merge with eidolon; end as swift.",
                    ),
                )
            }
            if (has(FEATURE_GATE, U_FEATURE_GATE)) {
                add(
                    ClassOptionActionSummary(
                        id = if (useClassic) FEATURE_GATE else U_FEATURE_GATE,
                        category = "Summoner",
                        name = "Gate",
                        action = "With Summon Monster SLA",
                        effect = "Use summon monster SLA as gate (pay material components) or SM IX.",
                    ),
                )
            }
            if (has(FEATURE_TWIN, U_FEATURE_TWIN)) {
                val poolId = if (useClassic) "summoner_twin_eidolon" else "summoner_unchained_twin_eidolon"
                add(
                    ClassOptionActionSummary(
                        id = if (useClassic) FEATURE_TWIN else U_FEATURE_TWIN,
                        category = "Summoner",
                        name = "Twin Eidolon",
                        action = "Standard",
                        resourceId = poolId,
                        resourceCost = 1,
                        effect = "${twinEidolonMinutesPerDay(lvl)} minutes/day. Assume eidolon form and evolutions.",
                    ),
                )
            }
        }
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.OracleOptions
import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Oracle L3 partial-core package: mystery/curse selection helpers, always-on revelation and curse
 * modifiers, revelation daily pools, revelation save DC, and class-action surfaces.
 *
 * Source: Advanced Player's Guide (oracle class + mysteries/curses/revelations). Catalog data lives
 * in [OracleOptions]; mystery bonus spells are already computed by
 * [computeOracleMysterySpells] in CharacterSheetEngine.
 *
 * Partial-core scope (matches Investigator/Inquisitor): daily pools + unconditional numeric sheet
 * bonuses. Sidestep Secret / Nature's Whispers Cha→AC|Reflex|CMD remain special-cased in the sheet
 * assembly path (they rewrite Dex-derived defense, not additive StatModifiers). Situational
 * combat powers stay as actions/pools rather than permanent modifiers.
 */
object OracleEngine {
    const val MYSTERY_SELECTION = "oracle_mystery_pick"
    const val CURSE_SELECTION = "oracle_curse_pick"
    const val REVELATION_SELECTION = "oracle_revelation_pick"

    fun oracleLevel(character: Character): Int =
        character.levels.count { it.classId == "oracle" }

    /**
     * Effective curse level: oracle levels + half of non-oracle levels/HD (APG oracle's curse).
     * Approximated as total character levels not in oracle / 2.
     */
    fun curseLevel(character: Character): Int {
        val oracle = oracleLevel(character)
        if (oracle <= 0) return 0
        val other = (character.levels.size - oracle).coerceAtLeast(0)
        return oracle + other / 2
    }

    fun selectedMysteryId(character: Character): String? =
        character.levels
            .flatMap { it.selections[MYSTERY_SELECTION].orEmpty().keys }
            .firstOrNull()

    fun selectedCurseId(character: Character): String? =
        character.levels
            .flatMap { it.selections[CURSE_SELECTION].orEmpty().keys }
            .firstOrNull()

    fun selectedRevelationIds(character: Character): Set<String> =
        character.levels
            .flatMap { it.selections[REVELATION_SELECTION].orEmpty().keys }
            .toSet()

    /** Mystery key without `oracle_mystery_` prefix (battle, lore, …). */
    fun selectedMysteryKey(character: Character): String? =
        selectedMysteryId(character)?.removePrefix("oracle_mystery_")?.takeIf { it.isNotEmpty() }

    /** Curse key without `oracle_curse_` prefix. */
    fun selectedCurseKey(character: Character): String? =
        selectedCurseId(character)?.removePrefix("oracle_curse_")?.takeIf { it.isNotEmpty() }

    /** Revelation save DC: 10 + ½ oracle level + Cha. */
    fun revelationSaveDc(oracleLevel: Int, chaMod: Int): Int =
        if (oracleLevel < 1) 0 else 10 + oracleLevel / 2 + chaMod

    // ── Elemental skin resistance (Flame/Stone/Waves/Wind) ──────────────────

    fun elementalSkinResistance(oracleLevel: Int): Int = when {
        oracleLevel >= 11 -> 20
        oracleLevel >= 5 -> 10
        oracleLevel >= 1 -> 5
        else -> 0
    }

    /** Mental Acuity (Lore): +1 Int at 7th, +1 every 3 levels thereafter. */
    fun mentalAcuityBonus(oracleLevel: Int): Int =
        if (oracleLevel < 7) 0 else 1 + (oracleLevel - 7) / 3

    // ── Curse modifiers ─────────────────────────────────────────────────────

    /**
     * Always-on numeric curse penalties/bonuses. Vision ranges, immunities, and language
     * restrictions are documented on class actions / sheet fields rather than flattened incorrectly.
     */
    fun curseModifiers(curseId: String, curseLevel: Int, baseLandSpeed: Int = 30): List<StatModifier> =
        when (curseId) {
            "oracle_curse_lame" -> {
                // APG: −10 if base speed ≥ 30, else −5.
                val penalty = if (baseLandSpeed >= 30) -10 else -5
                listOf(StatModifier(StatTarget.SPEED, penalty))
            }
            "oracle_curse_deaf" -> {
                val initiativePenalty = when {
                    curseLevel >= 10 -> 0
                    curseLevel >= 5 -> -2
                    else -> -4
                }
                buildList {
                    if (initiativePenalty != 0) {
                        add(StatModifier(StatTarget.INITIATIVE, initiativePenalty))
                    }
                    // At 5th+: +3 competence on Perception that does not rely on hearing
                    // (sheet approximates as Perception; pure hearing checks are situational).
                    if (curseLevel >= 5) {
                        add(
                            StatModifier(
                                StatTarget.SKILL, 3, skillId = "perception",
                                bonusType = BonusType.COMPETENCE,
                            ),
                        )
                    }
                }
            }
            "oracle_curse_wasting" -> buildList {
                listOf("bluff", "diplomacy", "disguise", "handle_animal", "perform", "use_magic_device")
                    .forEach { add(StatModifier(StatTarget.SKILL, -4, skillId = it)) }
                // APG: +4 competence on saves vs disease from 1st (no dedicated disease condition;
                // poison is the closest conditional bucket available — disease immunity at 10th is
                // action-text only). Prefer not mislabeling poison; leave disease as action note.
            }
            else -> emptyList() // clouded_vision, haunted, tongues: non-numeric / spell grants
        }

    fun curseVisionRangeFeet(curseId: String, curseLevel: Int): Int? =
        if (curseId != "oracle_curse_clouded_vision") null
        else if (curseLevel >= 5) 60 else 30

    fun curseSummaryText(curseId: String, curseLevel: Int): String = when (curseId) {
        "oracle_curse_clouded_vision" -> {
            val vision = curseVisionRangeFeet(curseId, curseLevel) ?: 30
            buildString {
                append("Vision $vision ft (darkvision). ")
                if (curseLevel >= 10) append("Blindsense 30 ft. ")
                if (curseLevel >= 15) append("Blindsight 15 ft.")
            }
        }
        "oracle_curse_deaf" -> buildString {
            append("Deaf (Silent Spell free on all spells). ")
            when {
                curseLevel >= 15 -> append("Tremorsense 30 ft; no initiative penalty; scent.")
                curseLevel >= 10 -> append("Scent; no initiative penalty.")
                curseLevel >= 5 -> append("−2 initiative; +3 Perception (non-hearing).")
                else -> append("−4 initiative.")
            }
        }
        "oracle_curse_haunted" -> buildString {
            append("Retrieve stored items as standard; dropped items land 10 ft away. ")
            append("Bonus spells: mage hand, ghost sound")
            if (curseLevel >= 5) append("; levitate, minor image")
            if (curseLevel >= 10) append("; telekinesis")
            if (curseLevel >= 15) append("; reverse gravity")
            append(".")
        }
        "oracle_curse_lame" -> buildString {
            append("Speed −10 ft (−5 if base <30); never reduced by encumbrance. ")
            if (curseLevel >= 5) append("Immune fatigued. ")
            if (curseLevel >= 10) append("Speed never reduced by armor. ")
            if (curseLevel >= 15) append("Immune exhausted.")
        }
        "oracle_curse_tongues" -> buildString {
            append("In combat: only speak/understand selected planar language. ")
            if (curseLevel >= 5) append("Second combat language. ")
            if (curseLevel >= 10) append("Understand any spoken language. ")
            if (curseLevel >= 15) append("Speak any language (combat speech still restricted).")
        }
        "oracle_curse_wasting" -> buildString {
            append("−4 Cha skills except Intimidate; +4 competence vs disease. ")
            if (curseLevel >= 5) append("Immune sickened. ")
            if (curseLevel >= 10) append("Immune disease. ")
            if (curseLevel >= 15) append("Immune nauseated.")
        }
        else -> "Oracle's curse (see selection description)."
    }

    // ── Revelation always-on modifiers ──────────────────────────────────────

    fun revelationModifiers(selectedOptionIds: Set<String>, oracleLevel: Int): List<StatModifier> =
        buildList {
            if ("oracle_revelation_lore_mental_acuity" in selectedOptionIds) {
                val bonus = mentalAcuityBonus(oracleLevel)
                if (bonus > 0) add(StatModifier(StatTarget.ABILITY_INT, bonus))
            }
            if ("oracle_revelation_flame_cinder_dance" in selectedOptionIds) {
                add(StatModifier(StatTarget.SPEED, 10))
            }
            mapOf(
                "oracle_revelation_flame_molten_skin" to StatTarget.RESISTANCE_FIRE,
                "oracle_revelation_stone_acid_skin" to StatTarget.RESISTANCE_ACID,
                "oracle_revelation_waves_icy_skin" to StatTarget.RESISTANCE_COLD,
                "oracle_revelation_wind_spark_skin" to StatTarget.RESISTANCE_ELECTRICITY,
            ).forEach { (id, target) ->
                if (id in selectedOptionIds) {
                    add(StatModifier(target, elementalSkinResistance(oracleLevel)))
                }
            }
            // Near Death (Bones): insight saves vs disease/mind-affecting/poison; expand at 7th;
            // +4 at 11th. Model poison with AGAINST_POISON; other conditions are action text.
            if ("oracle_revelation_bones_near_death" in selectedOptionIds) {
                val amount = if (oracleLevel >= 11) 4 else 2
                for (save in listOf(
                    StatTarget.SAVE_FORTITUDE,
                    StatTarget.SAVE_REFLEX,
                    StatTarget.SAVE_WILL,
                )) {
                    add(
                        StatModifier(
                            save, amount, bonusType = BonusType.INSIGHT,
                            condition = ModifierCondition.AGAINST_POISON,
                        ),
                    )
                }
            }
            // Stone Stability: +4 CMD vs bull rush/trip/etc. — trip/bull rush conditions exist.
            if ("oracle_revelation_stone_stone_stability" in selectedOptionIds) {
                for (cond in listOf(
                    ModifierCondition.AGAINST_TRIP,
                    ModifierCondition.AGAINST_BULL_RUSH,
                    ModifierCondition.AGAINST_OVERRUN,
                    ModifierCondition.AGAINST_REPOSITION,
                )) {
                    add(
                        StatModifier(
                            StatTarget.COMBAT_MANEUVER_DEFENSE, 4,
                            bonusType = BonusType.UNTYPED,
                            condition = cond,
                        ),
                    )
                }
            }
            // Healing Hands: +half level on Heal (competence).
            if ("oracle_revelation_life_healing_hands" in selectedOptionIds && oracleLevel >= 1) {
                add(
                    StatModifier(
                        StatTarget.SKILL, (oracleLevel / 2).coerceAtLeast(1),
                        skillId = "heal", bonusType = BonusType.COMPETENCE,
                    ),
                )
            }
            // Lore Keeper: use Cha instead of Int for Knowledge — not a flat skill bonus; action text.
        }

    /**
     * Full oracle modifier set for the sheet cascade (curse + revelations).
     * Sidestep Secret / Nature's Whispers are **not** included (handled in sheet AC/Reflex path).
     */
    fun resolveModifiers(
        character: Character,
        selectedOptionIds: Set<String>,
        baseLandSpeed: Int = 30,
    ): List<StatModifier> {
        val level = oracleLevel(character)
        if (level <= 0) return emptyList()
        val curseLvl = curseLevel(character)
        return buildList {
            selectedCurseId(character)?.let { curseId ->
                addAll(curseModifiers(curseId, curseLvl, baseLandSpeed))
            }
            // Also honor curse option ids present only in the flat selected set (tests sometimes
            // only set revelation_pick without full mystery; curse uses curse_pick).
            selectedOptionIds.filter { it.startsWith("oracle_curse_") }.forEach { curseId ->
                if (selectedCurseId(character) == null) {
                    addAll(curseModifiers(curseId, curseLvl, baseLandSpeed))
                }
            }
            addAll(revelationModifiers(selectedOptionIds, level))
        }
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Oracle revelation",
    )

    fun resourcePools(
        character: Character,
        selectedOptionIds: Set<String>,
        chaMod: Int,
        optionName: (String) -> String = { it },
    ): List<PoolDef> {
        val oracle = oracleLevel(character)
        if (oracle <= 0) return emptyList()
        return buildList {
            val dailyById = mapOf(
                "oracle_revelation_battle_battlecry" to (1 + oracle / 5),
                "oracle_revelation_battle_battlefield_clarity" to
                    (1 + (if (oracle >= 7) 1 else 0) + (if (oracle >= 15) 1 else 0)),
                "oracle_revelation_battle_surprising_charge" to
                    (1 + (if (oracle >= 7) 1 else 0) + (if (oracle >= 15) 1 else 0)),
                "oracle_revelation_battle_iron_skin" to (if (oracle >= 15) 2 else 1),
                "oracle_revelation_bones_raise_the_dead" to (1 + if (oracle >= 10) 1 else 0),
                "oracle_revelation_bones_soul_siphon" to
                    (1 + if (oracle >= 11) 1 + (oracle - 11) / 4 else 0),
                "oracle_revelation_flame_fire_breath" to (1 + oracle / 5),
                "oracle_revelation_flame_firestorm" to 1,
                "oracle_revelation_flame_heat_aura" to (1 + oracle / 5),
                "oracle_revelation_stone_shard_explosion" to (1 + oracle / 5),
                "oracle_revelation_waves_blizzard" to 1,
                "oracle_revelation_wind_lightning_breath" to (1 + oracle / 5),
                "oracle_revelation_wind_thunderburst" to (1 + oracle / 5),
            )
            dailyById.filterKeys { it in selectedOptionIds }.forEach { (id, maximum) ->
                add(
                    PoolDef(
                        id = "revelation:$id",
                        name = optionName(id),
                        maximum = maximum,
                        recoveryText = "Uses restore with daily prayer or preparation.",
                    ),
                )
            }
            // Touch revelations: 3 + Cha uses/day
            setOf(
                "oracle_revelation_flame_touch_of_flame",
                "oracle_revelation_stone_touch_of_acid",
                "oracle_revelation_waves_wintry_touch",
                "oracle_revelation_wind_touch_of_electricity",
                "oracle_revelation_bones_deaths_touch",
            ).filter { it in selectedOptionIds }.forEach { id ->
                add(
                    PoolDef(
                        id = "revelation:$id",
                        name = optionName(id),
                        maximum = (3 + chaMod).coerceAtLeast(1),
                        recoveryText = "Uses restore with daily prayer or preparation.",
                    ),
                )
            }
            // Life Channel revelation: 3 + Cha like cleric channel
            if ("oracle_revelation_life_channel" in selectedOptionIds) {
                add(
                    PoolDef(
                        id = "oracle_life_channel",
                        name = "Channel Energy (Life)",
                        maximum = (3 + chaMod).coerceAtLeast(1),
                        recoveryText = "Uses restore with daily prayer or preparation.",
                        source = "Life mystery revelation",
                    ),
                )
            }
            // Bones Undead Servitude channel for Command Undead only
            if ("oracle_revelation_bones_undead_servitude" in selectedOptionIds) {
                add(
                    PoolDef(
                        id = "oracle_undead_servitude",
                        name = "Command Undead (channel)",
                        maximum = (3 + chaMod).coerceAtLeast(1),
                        recoveryText = "Channel negative energy only for Command Undead. Restores with daily prayer.",
                        source = "Bones mystery revelation",
                    ),
                )
            }
            // Armor of bones / ice armor / air barrier / coat of many stars: hours/day = oracle level
            mapOf(
                "oracle_revelation_bones_armor_of_bones" to "Armor of Bones",
                "oracle_revelation_waves_ice_armor" to "Ice Armor",
                "oracle_revelation_wind_air_barrier" to "Air Barrier",
                "oracle_revelation_heavens_coat_of_many_stars" to "Coat of Many Stars",
            ).forEach { (id, name) ->
                if (id in selectedOptionIds) {
                    add(
                        PoolDef(
                            id = "revelation:$id",
                            name = name,
                            maximum = oracle,
                            recoveryText = "Hours/day = oracle level (1-hour increments).",
                        ),
                    )
                }
            }
        }
    }

    /** Scaling armor bonus for bone/ice/air/star armors while active (hours pool). */
    fun conjuredArmorBonus(oracleLevel: Int): Int {
        // +4 at 1st, +2 at 7th and every 4 levels thereafter (7, 11, 15, 19) → +4/+6/+8/+10/+12
        if (oracleLevel < 1) return 0
        var bonus = 4
        var step = 7
        while (step <= oracleLevel) {
            bonus += 2
            step += 4
        }
        return bonus
    }

    fun classActions(
        character: Character,
        selectedOptionIds: Set<String>,
        chaMod: Int,
        baseAttackBonus: Int = 0,
        rangedTouchAttackBonus: Int = 0,
        optionName: (String) -> String = { id -> id },
    ): List<ClassOptionActionSummary> {
        val level = oracleLevel(character)
        if (level <= 0) return emptyList()
        val dc = revelationSaveDc(level, chaMod)
        val diceCount = (level / 2).coerceAtLeast(1)
        val mystery = selectedMysteryKey(character)
        val curseId = selectedCurseId(character)
        val curseLvl = curseLevel(character)

        return buildList {
            if (mystery != null) {
                add(
                    ClassOptionActionSummary(
                        id = "oracle_mystery",
                        category = "Oracle",
                        name = "Mystery (${mystery.replace('_', ' ')})",
                        action = "Passive",
                        effect = "Bonus class skills + mystery spells at even levels. " +
                            "Revelations at 1/3/7/11/15/19. Final revelation at 20th. " +
                            "Revelation DC $dc.",
                    ),
                )
            }
            if (curseId != null) {
                add(
                    ClassOptionActionSummary(
                        id = curseId,
                        category = "Oracle",
                        name = "Oracle's Curse",
                        action = "Passive (curse level $curseLvl)",
                        effect = curseSummaryText(curseId, curseLvl),
                    ),
                )
            }

            // Specialized combat revelations (mirrors former CharacterSheetEngine.revelationAction)
            fun rev(
                id: String,
                action: String,
                resource: String? = "revelation:$id",
                attack: Int? = null,
                damage: String? = null,
                saveDc: Int? = null,
                effect: String = "",
            ) {
                if (id !in selectedOptionIds) return
                add(
                    ClassOptionActionSummary(
                        id = id,
                        category = "Oracle Revelation",
                        name = optionName(id),
                        action = action,
                        resourceId = resource,
                        resourceCost = if (resource != null) 1 else 0,
                        attackBonus = attack,
                        damage = damage,
                        saveDc = saveDc,
                        effect = effect,
                    ),
                )
            }

            rev(
                "oracle_revelation_flame_touch_of_flame", "Standard; melee touch",
                attack = baseAttackBonus, damage = "1d6+${level / 2} fire",
            )
            rev(
                "oracle_revelation_stone_touch_of_acid", "Standard; melee touch",
                attack = baseAttackBonus, damage = "1d6+${level / 2} acid",
            )
            rev(
                "oracle_revelation_waves_wintry_touch", "Standard; melee touch",
                attack = baseAttackBonus, damage = "1d6+${level / 2} cold",
            )
            rev(
                "oracle_revelation_wind_touch_of_electricity", "Standard; melee touch",
                attack = baseAttackBonus, damage = "1d6+${level / 2} electricity",
            )
            rev(
                "oracle_revelation_bones_deaths_touch", "Standard; melee touch",
                attack = baseAttackBonus, damage = "1d6+${level / 2} negative",
            )
            rev(
                "oracle_revelation_flame_fire_breath", "Standard; 15-ft. cone",
                damage = "${level}d4 fire", saveDc = dc, effect = "Reflex half.",
            )
            rev(
                "oracle_revelation_flame_heat_aura", "Swift; 10-ft. emanation",
                damage = "${diceCount}d4 fire", saveDc = dc,
                effect = "Reflex half; 20% concealment until next turn.",
            )
            rev(
                "oracle_revelation_flame_firestorm", "Standard; shaped 10-ft. cubes",
                damage = "${level}d6 fire", saveDc = dc,
                effect = "Reflex half; lasts Cha-mod rounds.",
            )
            rev(
                "oracle_revelation_stone_shard_explosion", "Swift; 10-ft. burst",
                damage = "${diceCount}d6 piercing", saveDc = dc,
                effect = "Reflex half; difficult terrain until next turn.",
            )
            rev(
                "oracle_revelation_waves_blizzard", "Standard; shaped 10-ft. cubes",
                damage = "${level}d4 cold", saveDc = dc,
                effect = "Reflex half; concealment and icy terrain for duration.",
            )
            rev(
                "oracle_revelation_bones_soul_siphon", "Standard; ranged touch, 30 ft.",
                attack = rangedTouchAttackBonus,
                effect = "1 temporary negative level; heal $level HP.",
            )
            rev(
                "oracle_revelation_battle_battlecry", "Standard",
                effect = "+${if (level >= 10) 2 else 1} morale attack/skills/saves for Cha-mod rounds " +
                    "to allies in 100 ft. ${1 + level / 5}/day.",
            )
            rev(
                "oracle_revelation_life_channel", "Standard",
                resource = "oracle_life_channel",
                effect = "Channel positive energy as a cleric of your oracle level. " +
                    "${(3 + chaMod).coerceAtLeast(1)} uses/day.",
            )

            // Conjured armor actions
            mapOf(
                "oracle_revelation_bones_armor_of_bones" to "Armor of Bones",
                "oracle_revelation_waves_ice_armor" to "Ice Armor",
                "oracle_revelation_wind_air_barrier" to "Air Barrier",
                "oracle_revelation_heavens_coat_of_many_stars" to "Coat of Many Stars",
            ).forEach { (id, name) ->
                if (id in selectedOptionIds) {
                    val armor = conjuredArmorBonus(level)
                    add(
                        ClassOptionActionSummary(
                            id = id, category = "Oracle Revelation", name = name,
                            action = "Standard (hours/day)",
                            resourceId = "revelation:$id", resourceCost = 1,
                            effect = "+$armor armor bonus for 1 hour (pool = oracle level hours/day).",
                        ),
                    )
                }
            }

            // Always-on passives worth listing
            if ("oracle_revelation_lore_sidestep_secret" in selectedOptionIds) {
                add(
                    ClassOptionActionSummary(
                        id = "oracle_revelation_lore_sidestep_secret",
                        category = "Oracle Revelation",
                        name = "Sidestep Secret",
                        action = "Passive",
                        effect = "Use Cha instead of Dex for AC and Reflex saves.",
                    ),
                )
            }
            if ("oracle_revelation_nature_natures_whispers" in selectedOptionIds) {
                add(
                    ClassOptionActionSummary(
                        id = "oracle_revelation_nature_natures_whispers",
                        category = "Oracle Revelation",
                        name = "Nature's Whispers",
                        action = "Passive",
                        effect = "Use Cha instead of Dex for AC and CMD.",
                    ),
                )
            }
            if ("oracle_revelation_battle_skill_at_arms" in selectedOptionIds) {
                add(
                    ClassOptionActionSummary(
                        id = "oracle_revelation_battle_skill_at_arms",
                        category = "Oracle Revelation",
                        name = "Skill at Arms",
                        action = "Passive",
                        effect = "Proficiency with all martial weapons and heavy armor.",
                    ),
                )
            }
        }
    }
}

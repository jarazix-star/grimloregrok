package com.grimlore.app.engine

import com.grimlore.app.content.PsychicAmplifications
import com.grimlore.app.content.PsychicClass
import com.grimlore.app.content.PsychicDisciplines
import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Mechanical resolution for psychic discipline powers, phrenic pool, and related sheet hooks.
 */
object PsychicEngine {

    fun psychicLevel(character: Character): Int =
        character.levels.count { it.classId == "psychic" }

    fun selectedDisciplineKey(character: Character): String? {
        val optionId = character.levels
            .flatMap { it.selections[PsychicDisciplines.DISCIPLINE_SELECTION].orEmpty().keys }
            .firstOrNull() ?: return null
        return PsychicDisciplines.disciplineKeyFromOptionId(optionId)
    }

    fun selectedDiscipline(character: Character) =
        selectedDisciplineKey(character)?.let { key -> PsychicDisciplines.specs.firstOrNull { it.key == key } }

    fun phrenicAbility(character: Character): Ability =
        selectedDiscipline(character)?.phrenicAbility ?: Ability.CHA

    fun phrenicPoolMaximum(character: Character, sheetModifier: (Ability) -> Int): Int {
        val level = psychicLevel(character)
        if (level <= 0) return 0
        val abil = phrenicAbility(character)
        val agitatingCognizance = if (
            selectedDisciplineKey(character) == "rivethun" && !rivethunMetamorphosisActive(character)
        ) 1 else 0
        return ((level / 2) + sheetModifier(abil) + agitatingCognizance).coerceAtLeast(1)
    }

    fun selectedAmplificationIds(character: Character): Set<String> = buildSet {
        character.levels.forEach { level ->
            level.selections[PsychicAmplifications.SELECTION].orEmpty().keys.forEach { add(it) }
        }
    }

    fun injectedPowerFeatureIds(character: Character): List<String> {
        val level = psychicLevel(character)
        if (level <= 0) return emptyList()
        val key = selectedDisciplineKey(character) ?: return emptyList()
        return PsychicDisciplines.powerIdsFor(key, level)
    }

    fun grantedFeatIds(character: Character): Set<String> = buildSet {
        if (selectedDisciplineKey(character) == "superiority" && psychicLevel(character) >= 5) {
            add("metamagic_reach_spell_metamagic")
        }
        if (selectedDisciplineKey(character) == "warp" && psychicLevel(character) >= 5) {
            add("deflect_arrows")
        }
    }

    private val rivethunMetamorphosisEffectIds = setOf(
        PsychicClass.RIVETHUN_METAMORPHOSIS_STR_EFFECT_ID,
        PsychicClass.RIVETHUN_METAMORPHOSIS_DEX_EFFECT_ID,
        PsychicClass.RIVETHUN_METAMORPHOSIS_CON_EFFECT_ID,
    )

    private fun activeEffectIds(character: Character): Set<String> =
        character.activeEffects.filter { it.active }.mapNotNull { it.effectId }.toSet()

    private fun rivethunMetamorphosisActive(character: Character): Boolean =
        activeEffectIds(character).any { it in rivethunMetamorphosisEffectIds }

    fun resolveModifiers(character: Character, features: Set<String>, rules: RulesDatabase): List<StatModifier> = buildList {
        val level = psychicLevel(character)
        if (level <= 0) return@buildList
        val key = selectedDisciplineKey(character) ?: return@buildList
        val spec = PsychicDisciplines.specs.firstOrNull { it.key == key } ?: return@buildList

        // Spec-authored power modifiers
        spec.powers.forEach { power ->
            if (power.level <= level) addAll(power.modifiers)
        }

        // Self-Perfection AC bonus: Wis to AC when unarmored (approximate always-on; UI can note armor loss)
        if (key == "self_perfection" && level >= 1) {
            // Applied in CharacterSheetEngine with live Wis mod
        }

        // Faith resilience scales
        if (key == "faith" && level >= 5) {
            val bonus = 2 + ((level - 5) / 5)
            add(StatModifier(StatTarget.SAVE_FORTITUDE, bonus, bonusType = BonusType.RESISTANCE))
            add(StatModifier(StatTarget.SAVE_REFLEX, bonus, bonusType = BonusType.RESISTANCE))
            add(StatModifier(StatTarget.SAVE_WILL, bonus, bonusType = BonusType.RESISTANCE))
        }

        // Symbiosis: One with Nature.
        if (key == "symbiosis" && level >= 1) {
            add(StatModifier(StatTarget.SKILL, 2, skillId = "knowledge_nature", bonusType = BonusType.INSIGHT))
        }

        // Rebirth: Past-Life Memories.
        if (key == "rebirth" && level >= 1) {
            val bonus = maxOf(1, level / 2)
            rules.skills.values.filter { it.id.startsWith("knowledge_") }.forEach { skill ->
                add(StatModifier(StatTarget.SKILL, bonus, skillId = skill.id, bonusType = BonusType.UNTYPED))
            }
        }

        if (key == "rivethun" && level >= 1) {
            val bonus = 1 + level / 5
            val active = activeEffectIds(character)
            when {
                PsychicClass.RIVETHUN_METAMORPHOSIS_STR_EFFECT_ID in active ->
                    add(StatModifier(StatTarget.ABILITY_STR, bonus, bonusType = BonusType.ENHANCEMENT))
                PsychicClass.RIVETHUN_METAMORPHOSIS_DEX_EFFECT_ID in active ->
                    add(StatModifier(StatTarget.ABILITY_DEX, bonus, bonusType = BonusType.ENHANCEMENT))
                PsychicClass.RIVETHUN_METAMORPHOSIS_CON_EFFECT_ID in active ->
                    add(StatModifier(StatTarget.ABILITY_CON, bonus, bonusType = BonusType.ENHANCEMENT))
            }
        }

        if (
            key == "shadow" && level >= 13 &&
            PsychicClass.SHADOW_ADUMBRATION_EFFECT_ID in activeEffectIds(character)
        ) {
            add(StatModifier(StatTarget.SKILL, level / 2, skillId = "stealth", bonusType = BonusType.UNTYPED))
        }

        // Voidborn resistances at 13
        if (key == "voidborn" && level >= 13) {
            add(StatModifier(StatTarget.RESISTANCE_COLD, 10))
            add(StatModifier(StatTarget.RESISTANCE_FIRE, 10))
        }

        // Dark half / psychic rage handled via active effects on Character
        @Suppress("UNUSED_VARIABLE")
        val unused = features
    }

    fun survivalInstinctDeathBonus(character: Character, wisMod: Int): Int =
        if (selectedDisciplineKey(character) == "ferocity" && psychicLevel(character) >= 1) {
            maxOf(1, wisMod)
        } else 0

    fun canUseKnowledgeUntrained(character: Character): Boolean =
        selectedDisciplineKey(character) == "rebirth" && psychicLevel(character) >= 1

    fun selfPerfectionAcBonus(character: Character, wisMod: Int): List<StatModifier> {
        if (selectedDisciplineKey(character) != "self_perfection") return emptyList()
        if (psychicLevel(character) < 1) return emptyList()
        val bonus = wisMod.coerceAtLeast(0)
        if (bonus == 0) return emptyList()
        return listOf(
            StatModifier(StatTarget.ARMOR_CLASS, bonus, bonusType = BonusType.UNTYPED),
            StatModifier(StatTarget.TOUCH_ARMOR_CLASS, bonus, bonusType = BonusType.UNTYPED),
            StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, bonus, bonusType = BonusType.UNTYPED),
            StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, bonus, bonusType = BonusType.UNTYPED),
        )
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Psychic",
    )

    fun resourcePools(
        character: Character,
        sheetModifier: (Ability) -> Int,
        features: Set<String>,
        skipPhrenicPool: Boolean = false,
    ): List<PoolDef> {
        val level = psychicLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            val hasPhrenic = !skipPhrenicPool &&
                ("psychic_phrenic_pool" in features || selectedDisciplineKey(character) != null)
            if (hasPhrenic) {
                val max = phrenicPoolMaximum(character, sheetModifier)
                val abil = phrenicAbility(character).name
                add(
                    PoolDef(
                        "psychic_phrenic_pool", "Phrenic Pool", max,
                        "Restores after 8 hours of rest or meditation. Maximum = 1/2 psychic level + $abil modifier.",
                        recovery = ResourceRecovery.NIGHT_REST,
                        source = "Psychic phrenic pool",
                    ),
                )
            }
            if ("psychic_detect_thoughts" in features && level >= 2) {
                add(PoolDef("psychic_detect_thoughts", "Detect Thoughts", 1, "Once per day (or expend a 1st+ slot).", source = "Psychic"))
            }
            if ("psychic_telepathic_bond" in features && level >= 9) {
                add(PoolDef("psychic_telepathic_bond", "Telepathic Bond", 1, "Once per day (or expend a 4th+ slot).", source = "Psychic"))
            }
            // Discipline daily powers
            val spec = selectedDiscipline(character)
            if (spec != null) {
                spec.powers.filter { it.level <= level }.forEach { power ->
                    val uses = when {
                        power.fixedDailyUses != null && power.dailyUsesAbility != null ->
                            power.fixedDailyUses + sheetModifier(power.dailyUsesAbility).coerceAtLeast(0)
                        power.fixedDailyUses != null -> power.fixedDailyUses
                        power.dailyUsesAbility != null -> sheetModifier(power.dailyUsesAbility).coerceAtLeast(1)
                        else -> null
                    }
                    if (uses != null && uses > 0) {
                        add(
                            PoolDef(
                                "psychic_power_${spec.key}_${power.key}",
                                power.name,
                                uses,
                                "Discipline power daily uses. Recover with daily preparation.",
                                source = "${spec.name} discipline",
                            ),
                        )
                    }
                }
                // Dark half rounds
                if (spec.key == "abomination" && level >= 1) {
                    val rounds = 3 + (level / 2) + sheetModifier(Ability.CHA).coerceAtLeast(0)
                    add(PoolDef("psychic_dark_half_rounds", "Dark Half Rounds", rounds.coerceAtLeast(1),
                        "Rounds of dark half per day.", recovery = ResourceRecovery.NIGHT_REST, source = "Abomination"))
                }
                if (spec.key == "ferocity" && level >= 13) {
                    add(PoolDef("psychic_primal_fury_rounds", "Primal Fury Rounds", level,
                        "One transformation round per point; fatigue lasts twice the rounds used.",
                        recovery = ResourceRecovery.NIGHT_REST, source = "Ferocity"))
                }
                if (spec.key == "self_perfection" && level >= 5) {
                    val dice = 3 + ((level - 5) / 2)
                    add(PoolDef("psychic_bodily_purge", "Bodily Purge Dice", dice.coerceAtLeast(1),
                        "d8 dice for self-healing / restoration effects.", source = "Self-Perfection"))
                }
                if (spec.key == "symbiosis" && level >= 5) {
                    val uses = ((level - 1) / 4).coerceAtLeast(1)
                    add(PoolDef("psychic_power_symbiosis_bionetwork", "Bionetwork", uses,
                        "Ten-minute plant-network uses; recover with daily preparation.", source = "Symbiosis"))
                }
                if (spec.key == "faith" && level >= 13) {
                    add(PoolDef("psychic_prayer_aura_rounds", "Prayer Aura Rounds", level,
                        "One round of prayer aura per point; recover with daily preparation.", source = "Faith"))
                }
                if (spec.key == "rapport" && level >= 1) {
                    val uses = 1 + (level / 4)
                    add(PoolDef("psychic_emotional_push_uses", "Emotional Push", uses,
                        "Immediate-action save bonuses; recover with daily preparation.", source = "Rapport"))
                }
                if (spec.key == "warp" && level >= 13) {
                    add(PoolDef("psychic_warp_sidestep_feet", "Sidestep Distance", level * 10,
                        "Spend in 5-foot increments; recover with daily preparation.", source = "Warp"))
                }
            }
        }
    }

    fun classActions(
        character: Character,
        features: Set<String>,
        sheetModifier: (Ability) -> Int,
    ): List<ClassOptionActionSummary> {
        val level = psychicLevel(character)
        if (level <= 0) return emptyList()
        val disc = selectedDiscipline(character)
        val amps = selectedAmplificationIds(character)
        return buildList {
            if ("psychic_phrenic_pool" in features || disc != null) {
                add(
                    ClassOptionActionSummary(
                        id = "psychic_phrenic_pool",
                        category = "Psychic",
                        name = "Phrenic Pool",
                        action = "Resource",
                        resourceId = "psychic_phrenic_pool",
                        resourceCost = 0,
                        effect = "Max ${phrenicPoolMaximum(character, sheetModifier)} " +
                            "(½ level + ${phrenicAbility(character).name}). Spend when casting to activate amplifications.",
                    ),
                )
            }
            add(
                ClassOptionActionSummary(
                    id = "psychic_amplification",
                    category = "Psychic",
                    name = "Phrenic Amplification",
                    action = "With spell (linked)",
                    resourceId = "psychic_phrenic_pool",
                    resourceCost = 1,
                    effect = "Apply one amplification when casting a psychic spell. " +
                        "Catalog ${PsychicAmplifications.all.size} (ordinary + major). " +
                        "Known/selected: ${amps.size.coerceAtLeast(0)}.",
                ),
            )
            if (level >= 11 || "psychic_major_amplifications" in features) {
                add(
                    ClassOptionActionSummary(
                        id = "psychic_major_amplification",
                        category = "Psychic",
                        name = "Major Amplification",
                        action = "With spell (linked)",
                        resourceId = "psychic_phrenic_pool",
                        resourceCost = 2,
                        effect = "From 11th, major amps may fill ordinary slots. Higher point costs.",
                    ),
                )
            }
            disc?.powers?.filter { it.level <= level }?.forEach { power ->
                val dailyResourceId = if (power.dailyUsesAbility != null || power.fixedDailyUses != null) {
                    "psychic_power_${disc.key}_${power.key}"
                } else null
                val phrenicCost = when (power.key) {
                    "patient_insight", "empty_mind", "at_arms_length", "magical_hoarder", "enhanced_senses",
                    "power_from_pageantry", "force_of_habit", "unrivaled_focus", "turn_aside" -> 1
                    "resurgence", "physical_regression" -> 2
                    else -> 0
                }
                val resourceId = when (power.key) {
                    "wave_of_gloom" -> "psychic_power_sorrow_despair"
                    "primal_fury" -> "psychic_primal_fury_rounds"
                    "bionetwork" -> "psychic_power_symbiosis_bionetwork"
                    "prayer_aura" -> "psychic_prayer_aura_rounds"
                    "emotional_push" -> "psychic_emotional_push_uses"
                    "sidestep" -> "psychic_warp_sidestep_feet"
                    else -> dailyResourceId ?: if (phrenicCost > 0) "psychic_phrenic_pool" else null
                }
                val resourceCost = when {
                    power.key == "physical_regression" || power.key == "primal_fury" -> 1
                    power.key == "sidestep" -> 5
                    phrenicCost > 0 -> phrenicCost
                    else -> 1
                }
                val additionalCosts = if (power.key == "physical_regression") {
                    mapOf("psychic_phrenic_pool" to 2)
                } else emptyMap()
                val action = when (power.key) {
                    "painful_reminder" -> "Swift"
                    "expanded_awareness", "focused_trance" -> "Move"
                    "patient_insight" -> "Before check"
                    "empty_mind" -> "Free"
                    "despair", "self_assurance", "magical_hoarder", "emotional_push" -> "Immediate"
                    "wave_of_gloom" -> "Standard"
                    "at_arms_length" -> "With Reach Spell"
                    "enhanced_senses", "animal_mastery", "animate_tree", "physical_regression" -> "Standard"
                    "resurgence" -> "Immediate"
                    "primal_fury", "prayer_aura" -> "Free / round"
                    "lingering_spirits" -> "Swift"
                    "emotional_bond" -> "10 minutes"
                    "share_memory" -> "At will"
                    "team_player", "shared_skill", "spiritual_bulwark", "phantasmal_assault", "deity" -> "Passive / build"
                    "divine_energy" -> "When casting"
                    "power_from_pageantry" -> "Full-round cast"
                    "force_of_habit" -> "With concentration spell"
                    "unrivaled_focus" -> "Before concentration check"
                    "metamorphosis", "spirit_channeling", "greater_channeling" -> "Build / long rest"
                    "twilight_influence" -> "When casting"
                    "dark_defense", "adumbration", "planar_scent" -> "Passive / toggle"
                    "rift_reach", "sidestep" -> "Move"
                    "turn_aside" -> "Immediate"
                    "bionetwork" -> "10 minutes"
                    else -> "Varies"
                }
                val damage = when (power.key) {
                    "painful_reminder" -> when {
                        level >= 15 -> "3d6 nonlethal"
                        level >= 8 -> "2d6 nonlethal"
                        else -> "1d6 nonlethal"
                    }
                    "resurgence" -> if (level >= 10) "3d8+$level healing" else "1d8+$level healing"
                    else -> null
                }
                val saveDc = when (power.key) {
                    "wave_of_gloom", "agonizing_wound" -> 10 + level / 2 + sheetModifier(Ability.CHA)
                    "animal_mastery" -> 10 + level / 2 + sheetModifier(Ability.CHA)
                    else -> null
                }
                val computedEffect = when (power.key) {
                    "despair" -> "-${minOf(4, 1 + (level - 1) / 6)} on the qualifying roll; failure restores 1 phrenic point."
                    "self_assurance" -> "+${maxOf(1, level / 2)} morale on the selected roll; success restores 1 phrenic point."
                    "wave_of_gloom" -> "Expend one Despair use; 30-ft. Will save or -${minOf(4, 1 + (level - 1) / 6)} for 1d4 minutes."
                    else -> power.description
                }
                add(
                    ClassOptionActionSummary(
                        id = "psychic_power_${disc.key}_${power.key}",
                        category = "Psychic Discipline",
                        name = power.name,
                        action = action,
                        resourceId = resourceId,
                        resourceCost = resourceCost,
                        additionalResourceCosts = additionalCosts,
                        damage = damage,
                        saveDc = saveDc,
                        effect = computedEffect,
                    ),
                )
            }
            if (disc != null) {
                add(
                    ClassOptionActionSummary(
                        id = "psychic_discipline",
                        category = "Psychic",
                        name = "Discipline: ${disc.name}",
                        action = "Passive",
                        effect = "${disc.summary} Phrenic ability ${disc.phrenicAbility.name}. " +
                            "Bonus spells and powers scale with level.",
                    ),
                )
            }
            // Psi-tech discoveries (placeholder catalog surface for deep L3 tracking)
            if (level >= 11 || "psychic_psi_tech" in features) {
                add(
                    ClassOptionActionSummary(
                        id = "psychic_psi_tech",
                        category = "Psychic",
                        name = "Psi-Tech Discovery",
                        action = "Passive / selection",
                        effect = "Optional discovery path (OA expansions). Track as future selection pool " +
                            "psychic_psi_tech; not all discoveries mechanical yet.",
                    ),
                )
            }
            if (level >= 20 || "psychic_phrenic_mastery" in features) {
                add(
                    ClassOptionActionSummary(
                        id = "psychic_phrenic_mastery",
                        category = "Psychic",
                        name = "Phrenic Mastery (alt capstone)",
                        action = "Passive",
                        effect = "Alternative 20th: greater phrenic pool and amp mastery options.",
                    ),
                )
            }
        }
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.SpiritualistClass
import com.grimlore.app.content.SpiritualistEmotionalFoci
import com.grimlore.app.model.ActorRole
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.CompanionState
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.PhantomManifestationForm
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Mechanical resolution for spiritualist phantom focus, shared consciousness,
 * bonded manifestation, resource pools, and phantom portfolio actor helpers.
 *
 * Full phantom HD/BAB/slam/form progression lives in [PhantomProgressionEngine] and
 * is wired through [computeCompanionProgression] / [ActorRole.PHANTOM].
 */
object SpiritualistEngine {

    fun spiritualistLevel(character: Character): Int =
        character.levels.count { it.classId == "spiritualist" }

    fun selectedFocusKey(character: Character): String? {
        val optionId = character.levels
            .flatMap { it.selections[SpiritualistEmotionalFoci.FOCUS_SELECTION].orEmpty().keys }
            .firstOrNull() ?: return null
        return SpiritualistEmotionalFoci.focusKeyFromOptionId(optionId)
    }

    fun selectedSecondFocusKey(character: Character): String? {
        val optionId = character.levels
            .flatMap { it.selections[SpiritualistEmotionalFoci.SECOND_FOCUS_SELECTION].orEmpty().keys }
            .firstOrNull() ?: return null
        return SpiritualistEmotionalFoci.focusKeyFromOptionId(optionId)
    }

    fun selectedFocus(character: Character) =
        selectedFocusKey(character)?.let { key -> SpiritualistEmotionalFoci.specs.firstOrNull { it.key == key } }

    fun hasPotentPhantom(character: Character): Boolean =
        character.levels.any {
            it.selections[SpiritualistClass.POTENT_PHANTOM_SELECTION]
                .orEmpty()
                .containsKey(SpiritualistClass.POTENT_PHANTOM_OPTION)
        }

    fun phantomManifested(character: Character): Boolean =
        character.activeEffects.any {
            it.active && it.effectId == SpiritualistClass.PHANTOM_MANIFESTED_EFFECT
        }

    fun bondedEctoActive(character: Character): Boolean =
        character.activeEffects.any {
            it.active && it.effectId == SpiritualistClass.BONDED_MANIFESTATION_ECTO_EFFECT
        }

    fun bondedIncorpActive(character: Character): Boolean =
        character.activeEffects.any {
            it.active && it.effectId == SpiritualistClass.BONDED_MANIFESTATION_INCORP_EFFECT
        }

    fun sharedConsciousnessActive(character: Character, features: Set<String>): Boolean {
        if (spiritualistLevel(character) <= 0) return false
        if ("spiritualist_shared_consciousness" !in features && "spiritualist_fused_consciousness" !in features) {
            return false
        }
        if ("spiritualist_fused_consciousness" in features) return true
        return !phantomManifested(character)
    }

    fun injectedPowerFeatureIds(character: Character): List<String> {
        val level = spiritualistLevel(character)
        if (level <= 0) return emptyList()
        val keys = buildList {
            selectedFocusKey(character)?.let { add(it) }
            if (hasPotentPhantom(character) && level >= 20) {
                selectedSecondFocusKey(character)?.let { add(it) }
            }
        }
        return keys.flatMap { SpiritualistEmotionalFoci.powerIdsFor(it, level) }.distinct()
    }

    fun mindAffectingBonus(character: Character, features: Set<String>): Int {
        if (!sharedConsciousnessActive(character, features)) return 0
        val level = spiritualistLevel(character)
        return if (level >= 12) 8 else 4
    }

    fun bondedManifestationRounds(character: Character, features: Set<String>): Int {
        val level = spiritualistLevel(character)
        if (level < 3 || "spiritualist_bonded_manifestation" !in features) return 0
        return if ("spiritualist_dual_bond" in features || level >= 17) {
            3 + 2 * level
        } else {
            3 + level
        }
    }

    fun phantomRecallUses(character: Character, features: Set<String>): Int {
        val level = spiritualistLevel(character)
        if (level < 6 || "spiritualist_phantom_recall" !in features) return 0
        return 1 + ((level - 6) / 4)
    }

    fun calmSpiritUses(character: Character, features: Set<String>): Int {
        val level = spiritualistLevel(character)
        if (level < 7 || "spiritualist_calm_spirit" !in features) return 0
        return 1 + ((level - 7) / 4)
    }

    /**
     * @param phantomForm The manifested phantom's current form (ectoplasmic/incorporeal), when
     * known. Spiritual Interference / Greater Spiritual Interference (OA p. 76-77) grant
     * *different* bonuses depending on this - ectoplasmic grants a shield AC bonus plus a
     * circumstance bonus on *all* saves (while the phantom is within melee reach); incorporeal
     * grants *no* AC bonus at all, only a circumstance bonus vs. mind-affecting effects specifically
     * (while the phantom is within 30 ft). Defaults to `null`, which is treated as ectoplasmic (the
     * previous, form-blind behavior) for callers without portfolio context.
     */
    fun resolveModifiers(
        character: Character,
        features: Set<String>,
        phantomForm: com.grimlore.app.model.PhantomManifestationForm? = null,
    ): List<StatModifier> = buildList {
        val level = spiritualistLevel(character)
        if (level <= 0) return@buildList

        val mindBonus = mindAffectingBonus(character, features)
        if (mindBonus > 0) {
            add(
                StatModifier(
                    StatTarget.SAVE_WILL, mindBonus, bonusType = BonusType.UNTYPED,
                    condition = ModifierCondition.AGAINST_MIND_AFFECTING,
                ),
            )
            add(
                StatModifier(
                    StatTarget.SAVE_FORTITUDE, mindBonus, bonusType = BonusType.UNTYPED,
                    condition = ModifierCondition.AGAINST_MIND_AFFECTING,
                ),
            )
            add(
                StatModifier(
                    StatTarget.SAVE_REFLEX, mindBonus, bonusType = BonusType.UNTYPED,
                    condition = ModifierCondition.AGAINST_MIND_AFFECTING,
                ),
            )
        }

        if (sharedConsciousnessActive(character, features)) {
            selectedFocus(character)?.skillFocusSkillIds?.forEach { skill ->
                add(StatModifier(StatTarget.SKILL, 3, skillId = skill, bonusType = BonusType.COMPETENCE))
            }
            if (hasPotentPhantom(character) && level >= 20) {
                selectedSecondFocusKey(character)?.let { key ->
                    SpiritualistEmotionalFoci.specs.firstOrNull { it.key == key }?.skillFocusSkillIds?.forEach { skill ->
                        add(StatModifier(StatTarget.SKILL, 3, skillId = skill, bonusType = BonusType.COMPETENCE))
                    }
                }
            }
            if (selectedFocusKey(character) == "dedication") {
                add(StatModifier(StatTarget.SAVE_WILL, 2, bonusType = BonusType.UNTYPED))
            }
        }

        if (phantomManifested(character) && level >= 4 && "spiritualist_spiritual_interference" in features) {
            val greater = "spiritualist_greater_spiritual_interference" in features
            val incorporeal = phantomForm == com.grimlore.app.model.PhantomManifestationForm.INCORPOREAL
            if (incorporeal) {
                // Incorporeal: circumstance bonus vs. mind-affecting only, no AC bonus.
                val bonus = if (greater) 4 else 2
                add(
                    StatModifier(
                        StatTarget.SAVE_WILL, bonus, bonusType = BonusType.CIRCUMSTANCE,
                        condition = ModifierCondition.AGAINST_MIND_AFFECTING,
                    ),
                )
                add(
                    StatModifier(
                        StatTarget.SAVE_FORTITUDE, bonus, bonusType = BonusType.CIRCUMSTANCE,
                        condition = ModifierCondition.AGAINST_MIND_AFFECTING,
                    ),
                )
                add(
                    StatModifier(
                        StatTarget.SAVE_REFLEX, bonus, bonusType = BonusType.CIRCUMSTANCE,
                        condition = ModifierCondition.AGAINST_MIND_AFFECTING,
                    ),
                )
            } else {
                // Ectoplasmic (or unknown - treated as ectoplasmic, see doc comment): shield AC
                // bonus plus a circumstance bonus on all saves.
                val shield = if (greater) 4 else 2
                add(StatModifier(StatTarget.ARMOR_CLASS, shield, bonusType = BonusType.SHIELD))
                add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, shield, bonusType = BonusType.SHIELD))
                add(StatModifier(StatTarget.SAVE_FORTITUDE, shield, bonusType = BonusType.CIRCUMSTANCE))
                add(StatModifier(StatTarget.SAVE_REFLEX, shield, bonusType = BonusType.CIRCUMSTANCE))
                add(StatModifier(StatTarget.SAVE_WILL, shield, bonusType = BonusType.CIRCUMSTANCE))
            }
        }

        if (bondedEctoActive(character) && level >= 13) {
            add(StatModifier(StatTarget.ARMOR_CLASS, 6, bonusType = BonusType.ARMOR))
            add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 6, bonusType = BonusType.ARMOR))
        }

        // "Pride" removed 2026-08-05 audit follow-up: no Paizo/PCGen source was found (see
        // content/SpiritualistEmotionalFoci.kt's source-audit comment). The +1 insight AC modifier that was
        // here modeled a fabricated "Vainglorious Defense" power that doesn't exist.
        // Zeal's real 1st-level power (Ruthless Combatant, OA p. 84) is an expanded crit range on
        // slam attacks, not a flat +2 initiative - that modifier was also based on fabricated
        // power text and has been removed rather than left wrong.
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Spiritualist",
    )

    /**
     * Portfolio actor for a spiritualist's phantom (two-actor system).
     * Use [computeCompanionProgression] with this actor + the spiritualist owner for HD/BAB/HP.
     */
    fun createPhantomActor(
        owner: Character,
        phantomId: String = "${owner.id}-phantom",
        form: PhantomManifestationForm = PhantomManifestationForm.ECTOPLASMIC,
        name: String = "Phantom",
    ): Character = Character(
        id = phantomId,
        name = name,
        alignment = owner.alignment,
        raceId = "human", // replaced by phantom race facade in sheet pipeline
        baseAbilityScores = PhantomProgressionEngine.BASE_ABILITY_SCORES,
        levels = emptyList(),
        actorRole = ActorRole.PHANTOM,
        companionState = CompanionState(
            ownerActorId = owner.id,
            phantomManifestationForm = form,
        ),
    )

    /** Spiritual Bond damage shunt (master 14+). See [PhantomProgressionEngine.applySpiritualBondDamage]. */
    fun applySpiritualBond(
        owner: Character,
        phantomActor: Character,
        damageToMaster: Int,
        masterCurrentHp: Int,
        rules: RulesDatabase,
    ): Pair<Int, Int> {
        val level = spiritualistLevel(owner)
        if (level < 14) return damageToMaster to 0
        val progression = computePhantomProgression(phantomActor, owner, rules)
        if (progression?.hasSpiritualBond != true) return damageToMaster to 0
        val maxHp = progression.let {
            // Approximate max HP the same way the sheet does for d10 HD companions.
            val hd = it.hitDice ?: return damageToMaster to 0
            val conMod = (PhantomProgressionEngine.BASE_ABILITY_SCORES[com.grimlore.app.model.Ability.CON] +
                it.abilityModifiers.getOrDefault(com.grimlore.app.model.Ability.CON, 0) - 10) / 2
            maxOf(hd, hd * 11 / 2 + hd * conMod)
        }
        val phantomHp = PhantomProgressionEngine.resolveCurrentHitPoints(phantomActor, maxHp)
        val conScore = PhantomProgressionEngine.BASE_ABILITY_SCORES[com.grimlore.app.model.Ability.CON] +
            (progression.abilityModifiers[com.grimlore.app.model.Ability.CON] ?: 0)
        return PhantomProgressionEngine.applySpiritualBondDamage(
            damageToMaster = damageToMaster,
            masterCurrentHp = masterCurrentHp,
            phantomCurrentHp = phantomHp,
            phantomConScore = conScore,
            spiritualBondActive = true,
        )
    }

    fun resourcePools(character: Character, features: Set<String>): List<PoolDef> {
        val level = spiritualistLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            if ("spiritualist_phantom" in features || selectedFocusKey(character) != null) {
                add(
                    PoolDef(
                        "spiritualist_phantom",
                        "Phantom Manifestation",
                        1,
                        "Phantom available to fully manifest as portfolio actor (ActorRole.PHANTOM). " +
                            "Banished 24h if slain/tether broken. Switch ecto/incorp as full-round while manifested.",
                        recovery = ResourceRecovery.NIGHT_REST,
                        source = "Phantom",
                    ),
                )
            }
            val bonded = bondedManifestationRounds(character, features)
            if (bonded > 0) {
                add(
                    PoolDef(
                        "spiritualist_bonded_manifestation",
                        "Bonded Manifestation",
                        bonded,
                        "Rounds/day of bonded manifestation (3 + level, or 3 + 2x level with Dual Bond).",
                        recovery = ResourceRecovery.NIGHT_REST,
                    ),
                )
            }
            if ("spiritualist_bonded_senses" in features && level >= 2) {
                add(
                    PoolDef(
                        "spiritualist_bonded_senses",
                        "Bonded Senses",
                        level,
                        "Rounds/day sharing phantom senses.",
                        recovery = ResourceRecovery.NIGHT_REST,
                    ),
                )
            }
            val recall = phantomRecallUses(character, features)
            if (recall > 0) {
                add(PoolDef("spiritualist_phantom_recall", "Phantom Recall", recall, "Swift/immediate call phantom (as dimension door)."))
            }
            val calm = calmSpiritUses(character, features)
            if (calm > 0) {
                add(PoolDef("spiritualist_calm_spirit", "Calm Spirit", calm, "Calm spirit SLA uses/day."))
            }
            if ("spiritualist_see_invisibility" in features && level >= 9) {
                add(PoolDef("spiritualist_see_invisibility", "See Invisibility", 1, "1/day see invisibility (10 minutes)."))
            }
            if ("spiritualist_call_spirit" in features && level >= 16) {
                add(PoolDef("spiritualist_call_spirit", "Call Spirit", 1, "1/day call spirit SLA."))
            }
            if ("spiritualist_shared_consciousness" in features || "spiritualist_fused_consciousness" in features) {
                add(
                    PoolDef(
                        "spiritualist_shunt_mind_affecting",
                        "Shunt Mind-Affecting",
                        1,
                        "1/day shunt a failed mind-affecting save into the phantom.",
                        recovery = ResourceRecovery.NIGHT_REST,
                    ),
                )
            }
            val focusKeys = buildList {
                selectedFocusKey(character)?.let { add(it) }
                if (hasPotentPhantom(character)) selectedSecondFocusKey(character)?.let { add(it) }
            }
            for (key in focusKeys) {
                val spec = SpiritualistEmotionalFoci.specs.firstOrNull { it.key == key } ?: continue
                for (power in spec.powers) {
                    if (power.level > level) continue
                    val uses = power.fixedDailyUses ?: continue
                    if (uses > 0) {
                        add(
                            PoolDef(
                                "spiritualist_power_${key}_${power.key}",
                                power.name,
                                uses,
                                "Emotional focus power daily uses (${spec.name}).",
                                source = "${spec.name} focus",
                            ),
                        )
                    }
                }
            }
        }
    }

    fun classActions(
        character: Character,
        features: Set<String>,
    ): List<ClassOptionActionSummary> {
        val level = spiritualistLevel(character)
        if (level <= 0) return emptyList()
        val focus = selectedFocus(character)
        val quintessentialist = SpiritualistArchetypeEngine.has(
            character,
            SpiritualistArchetypeEngine.QUINTESSENTIALIST,
        )
        val manifested = phantomManifested(character)
        return buildList {
            add(
                ClassOptionActionSummary(
                    id = if (quintessentialist) {
                        "spiritualist_quintessentialist_exemplar"
                    } else {
                        "spiritualist_manifest_phantom"
                    },
                    category = if (quintessentialist) "Quintessentialist" else "Spiritualist",
                    name = if (quintessentialist) {
                        if (manifested) "Dismiss Exemplar" else "Manifest Exemplar"
                    } else {
                        "Manifest Phantom"
                    },
                    action = if (quintessentialist) {
                        if (manifested) "Standard" else "Full-round"
                    } else {
                        "1 minute ritual / Standard (return)"
                    },
                    resourceId = "spiritualist_phantom",
                    resourceCost = 0,
                    damage = if (quintessentialist && manifested) {
                        "1d6 to quintessentialist each round"
                    } else {
                        null
                    },
                    effect = if (quintessentialist) {
                        if (manifested) {
                            "Exemplar is manifested: quintessentialist has -2 to all ability scores, " +
                                "cannot cast spells, and takes 1d6 unpreventable damage each round. " +
                                "The exemplar may cast from the shared spells known and slots."
                        } else {
                            "Fully manifest the exemplar. While manifested, apply -2 to every ability, " +
                                "the owner cannot cast, and the owner takes 1d6 unpreventable damage each round."
                        }
                    } else {
                        "Fully manifest as portfolio ActorRole.PHANTOM (ecto or incorp). " +
                            "Focus: ${focus?.name ?: "—"}. HD/BAB/slam from PhantomProgressionEngine."
                    },
                ),
            )
            add(
                ClassOptionActionSummary(
                    id = "spiritualist_switch_form",
                    category = "Spiritualist",
                    name = "Switch Phantom Form",
                    action = "Full-round (while manifested)",
                    effect = "Change ectoplasmic ↔ incorporeal. Drop worn items on form change.",
                ),
            )
            if (level >= 3 && "spiritualist_bonded_manifestation" in features) {
                add(
                    ClassOptionActionSummary(
                        id = "spiritualist_bonded_manifestation",
                        category = "Spiritualist",
                        name = "Bonded Manifestation",
                        action = "Swift",
                        resourceId = "spiritualist_bonded_manifestation",
                        resourceCost = 1,
                        effect = "Partial ecto/incorp while phantom is in consciousness. " +
                            "${bondedManifestationRounds(character, features)} rounds/day.",
                    ),
                )
            }
            if (level >= 6) {
                add(
                    ClassOptionActionSummary(
                        id = "spiritualist_phantom_recall",
                        category = "Spiritualist",
                        name = "Phantom Recall",
                        action = "Swift / Immediate",
                        resourceId = "spiritualist_phantom_recall",
                        resourceCost = 1,
                        effect = "Call phantom as dimension door. ${phantomRecallUses(character, features)}/day.",
                    ),
                )
            }
            if (level >= 14 && "spiritualist_spiritual_bond" in features) {
                add(
                    ClassOptionActionSummary(
                        id = "spiritualist_spiritual_bond",
                        category = "Spiritualist",
                        name = "Spiritual Bond",
                        action = "Passive",
                        effect = "Damage that would drop you below 0 HP transfers to the phantom " +
                            "while it has hit points (see PhantomProgressionEngine.applySpiritualBondDamage).",
                    ),
                )
            }
            focus?.powers?.filter { it.level <= level }?.forEach { power ->
                add(
                    ClassOptionActionSummary(
                        id = "spiritualist_focus_${focus.key}_${power.key}",
                        category = "Phantom Focus",
                        name = power.name,
                        action = "Varies",
                        effect = power.description,
                    ),
                )
            }
            addAll(SpiritualistArchetypeEngine.classActions(character))
        }
    }
}

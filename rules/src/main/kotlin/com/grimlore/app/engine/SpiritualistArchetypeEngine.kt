package com.grimlore.app.engine

import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Mechanical hooks for Paizo spiritualist archetypes (ArchetypeDefs in OccultArchetypes2).
 */
object SpiritualistArchetypeEngine {
    const val FATED_GUIDE = "spiritualist_fated_guide"
    const val EXCITER = "spiritualist_exciter"
    const val ECTOPLASMATIST = "spiritualist_ectoplasmatist"
    const val FRACTURED_MIND = "spiritualist_fractured_mind"
    const val GEIST_CHANNELER = "spiritualist_geist_channeler"
    const val GRIM_APOSTLE = "spiritualist_grim_apostle_spiritualist_archetype"
    const val HAG_HAUNTED = "spiritualist_hag_haunted"
    const val HAUNTED = "spiritualist_haunted"
    const val INVOLUTIONIST = "spiritualist_involutionist"
    const val ONMYOJI = "spiritualist_onmyoji"
    const val NECROLOGIST = "spiritualist_necrologist"
    const val PHANTOM_BLADE = "spiritualist_phantom_blade"
    const val PLAGUE_EATER = "spiritualist_plague_eater"
    const val SCOURGE = "spiritualist_scourge"
    const val SEEKER = "spiritualist_seeker_of_enlightenment"
    const val PRIEST_FALLEN = "spiritualist_priest_of_the_fallen"
    const val SHADOW_CALLER = "spiritualist_shadow_caller"
    const val SOUL_WARDEN = "spiritualist_soul_warden"
    const val SPIRIT_FUSE = "spiritualist_spirit_fuse"
    const val USHER = "spiritualist_usher_of_lost_souls"
    const val TOTEM = "spiritualist_totem_spiritualist"
    const val WARD = "spiritualist_ward_spiritualist"
    const val ZEITGEIST = "spiritualist_zeitgeist_binder"
    const val ENVOY = "spiritualist_envoy"
    const val FIENDBLOOD = "spiritualist_fiendblood_conjurer_tiefling_racial_spiritualist_archetype"
    const val HOLYBLOOD = "spiritualist_holyblood_conjurer_aasimar_racial_spiritualist_archetype"
    const val WINTER_BOUND = "spiritualist_winter_bound_spiritualist_archetype"
    const val DROWNED_CHANNELER = "spiritualist_drowned_channeler"
    const val QUINTESSENTIALIST = "spiritualist_quintessentialist"

    // Drowned Channeler (Aquatic Adventures p.52) and Quintessentialist (Distant Realms p.53)
    // added 2026-08-05: real Paizo archetypes found missing entirely during the source-parity
    // audit. See CLAUDE_SPIRITUALIST_REMAINING_SOURCE_PACKET_2026-08-05.md.
    val ALL_IDS: Set<String> = setOf(
        FATED_GUIDE, EXCITER, ECTOPLASMATIST, FRACTURED_MIND, GEIST_CHANNELER, GRIM_APOSTLE,
        HAG_HAUNTED, HAUNTED, INVOLUTIONIST, ONMYOJI, NECROLOGIST, PHANTOM_BLADE, PLAGUE_EATER,
        SCOURGE, SEEKER, PRIEST_FALLEN, SHADOW_CALLER, SOUL_WARDEN, SPIRIT_FUSE, USHER, TOTEM,
        WARD, ZEITGEIST, ENVOY, FIENDBLOOD, HOLYBLOOD, WINTER_BOUND, DROWNED_CHANNELER,
        QUINTESSENTIALIST,
    )

    fun archetypeIds(character: Character): Set<String> =
        character.levels.flatMap { it.archetypeIds }.toSet()

    fun has(character: Character, id: String) = id in archetypeIds(character)

    fun spiritualistLevel(character: Character) =
        character.levels.count { it.classId == "spiritualist" }

    fun replacesPhantom(character: Character): Boolean {
        val ids = archetypeIds(character)
        return EXCITER in ids || ECTOPLASMATIST in ids || PHANTOM_BLADE in ids ||
            SOUL_WARDEN in ids || PRIEST_FALLEN in ids || SHADOW_CALLER in ids ||
            PLAGUE_EATER in ids || DROWNED_CHANNELER in ids || QUINTESSENTIALIST in ids
    }

    fun resolveModifiers(character: Character, features: Set<String>): List<StatModifier> = buildList {
        val level = spiritualistLevel(character)
        if (level <= 0) return@buildList

        if (has(character, EXCITER) && "spiritualist_exciter_fast_movement" in features) {
            add(StatModifier(StatTarget.SPEED, 10))
        }
        // Perfect Passion (OA archetype text via d20pfsrd, verified 2026-08-05) grants no stat
        // bonus at all: it lets the exciter cast psychic spells with an emotion component, cast
        // them defensively, and make concentration checks, while in rapture. There is nothing here
        // to represent as a StatModifier; the previous +2 Will save was fabricated and is removed.
        if (has(character, ECTOPLASMATIST) && level >= 4) {
            // Ectoplasmic Armor (verified via d20pfsrd 2026-08-05): +4 armor bonus at 4th level,
            // increasing to +6 (and ghost touch) at 12th. There is no 8th-level +5 step; the
            // previous three-tier formula fabricated one.
            val armor = if (level >= 12) 6 else 4
            add(StatModifier(StatTarget.ARMOR_CLASS, armor, bonusType = BonusType.ARMOR))
            add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, armor, bonusType = BonusType.ARMOR))
        }
        // Fractured Mind grants no additive DC bonus. Its ArchetypeDef carries the typed Charisma
        // casting override consumed by the shared spellcasting engine.
        if (has(character, ONMYOJI) && level >= 1) {
            // Spiritual Resistance (verified via d20pfsrd 2026-08-05): +2 on saves vs. spell-like
            // and supernatural abilities of fey, outsiders, and incorporeal undead starting 1st
            // level (not gated behind 6th as before), +1 every 6 levels to a max of +5 at 18th.
            // Modeled here against Will only and against the broader AGAINST_SPELL_OR_SUPERNATURAL
            // condition (no fey/outsider/incorporeal-undead-scoped condition exists in
            // ModifierCondition, and the real ability applies to whichever save is triggered, not
            // just Will) — a known simplification, same convention already used elsewhere in this
            // file. Also omits the "phantom confined in consciousness" gating condition.
            val bonus = 2 + (level / 6).coerceAtMost(3)
            add(
                StatModifier(
                    StatTarget.SAVE_WILL, bonus, bonusType = BonusType.RESISTANCE,
                    condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL,
                ),
            )
        }
        // Necrologist's class features (Spellcasting, Shared Consciousness, Undead Phantom, Cling
        // of the Grave, Bonded Manifestation, Channel Energy, Unnatural Aura, Channel Resistance,
        // Necropsychic Conduit, Lifedrinker — see SpiritualistArchetypes.kt) include no skill bonus
        // of any kind (verified via d20pfsrd 2026-08-05). The previous +2 Intimidate was fabricated
        // and is removed outright.
        if (has(character, PHANTOM_BLADE) && level >= 1) {
            // Alertness (verified via d20pfsrd 2026-08-05): while wielding/harboring her phantom
            // weapon, the phantom blade gains the Alertness feat, i.e. +2 Perception and +2 Sense
            // Motive — not an Initiative bonus as before. The "wielding/harboring" gating condition
            // isn't modeled (applied unconditionally), matching this file's existing simplification
            // convention for narrow item-state gates.
            add(StatModifier(StatTarget.SKILL, 2, skillId = "perception", bonusType = BonusType.UNTYPED))
            add(StatModifier(StatTarget.SKILL, 2, skillId = "sense_motive", bonusType = BonusType.UNTYPED))
        }
        if (has(character, PLAGUE_EATER) && level >= 4) {
            // Spiritual Inoculation (verified via d20pfsrd 2026-08-05): +4 circumstance bonus on
            // saves against disease, not +2 untyped vs. the broader spell-or-supernatural scope.
            add(
                StatModifier(
                    StatTarget.SAVE_FORTITUDE,
                    4,
                    bonusType = BonusType.CIRCUMSTANCE,
                    condition = ModifierCondition.AGAINST_DISEASE,
                ),
            )
        }
        if (has(character, SEEKER)) {
            // Disciple's Doctrine p.22, Echoes of Expertise: the level bonus on the two
            // emotional-focus skills is unconditional. Only the save bonus depends on the
            // phantom being confined until Echoes of Mastery at 10th level.
            SpiritualistEngine.selectedFocus(character)?.skillFocusSkillIds?.forEach { skillId ->
                add(
                    StatModifier(
                        StatTarget.SKILL,
                        level,
                        skillId = skillId,
                        bonusType = BonusType.UNTYPED,
                    ),
                )
            }
            if (!SpiritualistEngine.phantomManifested(character) || level >= 10) {
                val saveBonus = if (level >= 12) 4 else 2
                listOf(
                    StatTarget.SAVE_FORTITUDE,
                    StatTarget.SAVE_REFLEX,
                    StatTarget.SAVE_WILL,
                ).forEach { save ->
                    add(
                        StatModifier(
                            save,
                            saveBonus,
                            bonusType = BonusType.UNTYPED,
                            condition = ModifierCondition.AGAINST_MIND_AFFECTING,
                        ),
                    )
                }
            }
        }
        if (has(character, QUINTESSENTIALIST) && SpiritualistEngine.phantomManifested(character)) {
            // Distant Realms p.53, Exemplar: projecting the exemplar imposes -2 to every ability.
            // Because ability targets feed derived statistics, these penalties also update saves,
            // AC, skills, attacks, hit points, spell DCs, and bonus slots as appropriate.
            listOf(
                StatTarget.ABILITY_STR,
                StatTarget.ABILITY_DEX,
                StatTarget.ABILITY_CON,
                StatTarget.ABILITY_INT,
                StatTarget.ABILITY_WIS,
                StatTarget.ABILITY_CHA,
            ).forEach { ability ->
                add(StatModifier(ability, -2, bonusType = BonusType.UNTYPED))
            }
        }
        // Scourge's Endure Torment (verified via d20pfsrd 2026-08-05) grants a +4 save bonus
        // against staggered/stunned effects to the scourge's PHANTOM, not a Fortitude bonus to the
        // spiritualist herself. That belongs on the phantom's own stat block (PhantomProgressionEngine.kt,
        // outside this file's scope), not here — the previous +2 Fortitude bonus on the character
        // was simply wrong (wrong target and wrong value) and is removed rather than half-fixed.
        // Seeker of Enlightenment's Knowledge of the Ancestors (verified via d20pfsrd 2026-08-05)
        // grants legend lore as a 1/day spell-like ability at 16th level, not a flat +2 to three
        // Knowledge skills at 7th as before — that formula matched no real Seeker feature name and
        // was fabricated; removed rather than half-fixed. Not a StatModifier, so nothing replaces
        // it here. (Echoes of Mastery/Echoes of Expertise may be the intended skill-bonus features
        // but weren't verified this pass — flagged as a follow-up.)
        if (has(character, SHADOW_CALLER) && level >= 7) {
            // Umbral Shroud (verified via d20pfsrd 2026-08-05): +4 Stealth starting 7th level, not
            // +2 from 1st as before. It's an aura for allies within 10 ft; applied here to the
            // shadow caller herself as a simplification (no aura-radius/ally-targeting model here).
            add(StatModifier(StatTarget.SKILL, 4, skillId = "stealth", bonusType = BonusType.UNTYPED))
        }
        if (has(character, USHER) && level >= 2) {
            // Spirit Senses (verified via d20pfsrd 2026-08-05): bonus equal to half spiritualist
            // level (not a flat +2) on Perception vs. haunts/incorporeal creatures and Sense Motive
            // vs. possession/enchantment/curse/magical-control specifically. The narrow "vs. X"
            // scoping isn't modeled (no matching ModifierCondition); applied as a general skill
            // bonus, same simplification convention as elsewhere in this file.
            val bonus = (level / 2).coerceAtLeast(1)
            add(StatModifier(StatTarget.SKILL, bonus, skillId = "perception", bonusType = BonusType.UNTYPED))
            add(StatModifier(StatTarget.SKILL, bonus, skillId = "sense_motive", bonusType = BonusType.UNTYPED))
        }
        if (has(character, WINTER_BOUND)) {
            // Winter Bound (Wayfinder #17, verified via web search 2026-08-05): cold resistance 5
            // at 4th level, increasing to 10 at 9th — not a flat 5 from 1st level as before. (1st
            // level actually grants endure elements vs. cold as a constant SLA, not a resistance
            // value; not modeled here since it isn't a StatModifier.)
            if (level >= 9) {
                add(StatModifier(StatTarget.RESISTANCE_COLD, 10))
            } else if (level >= 4) {
                add(StatModifier(StatTarget.RESISTANCE_COLD, 5))
            }
        }
        if (has(character, ENVOY) && level >= 1) {
            // The alien spirit grants Skill Focus in both skills while confined in consciousness.
            // The confinement state is not modeled, so expose the correct +3 untyped feat bonus.
            add(StatModifier(StatTarget.SKILL, 3, skillId = "diplomacy", bonusType = BonusType.UNTYPED))
            add(StatModifier(StatTarget.SKILL, 3, skillId = "intimidate", bonusType = BonusType.UNTYPED))
        }
        @Suppress("UNUSED_VARIABLE")
        val unused = features
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Spiritualist archetype",
    )

    fun resourcePools(
        character: Character,
        features: Set<String>,
        chaMod: Int = 0,
        phantomChaMod: Int? = null,
    ): List<PoolDef> {
        val level = spiritualistLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            if (has(character, EXCITER) && level >= 1) {
                add(
                    PoolDef(
                        "spiritualist_exciter_rapture", "Rapture", (4 + level).coerceAtLeast(1),
                        "Rounds of emotional rapture per day.",
                        recovery = ResourceRecovery.NIGHT_REST, source = "Exciter",
                    ),
                )
            }
            if (has(character, PHANTOM_BLADE) && level >= 5) {
                add(
                    PoolDef(
                        "spiritualist_ectoplasmic_pool", "Ectoplasmic Pool", (level / 2) + 1,
                        "Points for phantom blade weapon abilities.", source = "Phantom Blade",
                    ),
                )
            }
            if (has(character, NECROLOGIST) && level >= 4) {
                add(PoolDef("spiritualist_necrologist_channel", "Channel Energy", 4,
                    "Negative channel uses.", source = "Necrologist"))
            }
            if (has(character, PRIEST_FALLEN) && level >= 3) {
                // Heroes of Golarion p.17: uses/day = the priest's Charisma modifier (minimum 1).
                add(PoolDef("spiritualist_priest_channel", "Channel Energy", chaMod.coerceAtLeast(1),
                    "Channel energy uses.", source = "Priest of the Fallen"))
            }
            if (has(character, USHER) && level >= 1) {
                add(PoolDef("spiritualist_etheric_channel", "Etheric Channel", 4,
                    "Channel to harm undead / affect haunts.", source = "Usher of Lost Souls"))
            }
            if (has(character, SPIRIT_FUSE) && level >= 5) {
                // Spirit Fuse keys uses to the PHANTOM'S Charisma modifier. Without a linked
                // phantom value, expose the minimum instead of substituting the owner's score.
                add(PoolDef("spiritualist_spirit_burst", "Spirit Burst", (phantomChaMod ?: 1).coerceAtLeast(1),
                    "Uses equal the linked phantom's Charisma modifier (minimum 1).", source = "Spirit Fuse"))
            }
            if (has(character, SPIRIT_FUSE) && level >= 17) {
                add(PoolDef("spiritualist_spirit_ray", "Spirit Ray", (3 + (phantomChaMod ?: -2)).coerceAtLeast(1),
                    "Uses equal 3 + the linked phantom's Charisma modifier (minimum 1).", source = "Spirit Fuse"))
            }
            if (has(character, SOUL_WARDEN) && level >= 8) {
                add(PoolDef("spiritualist_phantom_elegy", "Phantom Elegy", 1,
                    "1/day phantom elegy effect.", source = "Soul Warden"))
            }
            if (has(character, PLAGUE_EATER) && level >= 5) {
                add(PoolDef("spiritualist_remove_sickness", "Remove Sickness", 1 + (level - 5) / 4,
                    "Remove sickness SLA uses.", source = "Plague Eater"))
            }
            if (has(character, SCOURGE) && level >= 7) {
                add(PoolDef("spiritualist_inflict_pain", "Inflict Pain", 1 + (level - 7) / 4,
                    "Inflict pain SLA uses.", source = "Scourge"))
            }
            if (has(character, GEIST_CHANNELER) && level >= 5) {
                add(PoolDef("spiritualist_unnerving_touch", "Unnerving Touch", 3,
                    "Unnerving touch uses/day.", source = "Geist Channeler"))
            }
            if (has(character, SHADOW_CALLER) && level >= 6) {
                add(PoolDef("spiritualist_shadow_jump", "Shadow Jump", 1 + level / 4,
                    "Shadow jump uses.", source = "Shadow Caller"))
            }
            if (has(character, FRACTURED_MIND) && level >= 5) {
                add(PoolDef("spiritualist_emotional_power", "Emotional Power", 1 + (level - 5) / 4,
                    "Emotional power uses/day.", source = "Fractured Mind"))
            }
            if (has(character, SEEKER)) {
                add(
                    PoolDef(
                        "spiritualist_seeker_expertise_knowledge",
                        "Echoes of Expertise",
                        1,
                        "Once per day add spiritualist level to any Knowledge check, trained or untrained.",
                        source = "Seeker of Enlightenment",
                    ),
                )
                if (level >= 7) {
                    add(
                        PoolDef(
                            "spiritualist_seeker_karmic_insight",
                            "Karmic Insight",
                            1 + (level - 7) / 4,
                            "Augury spell-like ability uses per day.",
                            source = "Seeker of Enlightenment",
                        ),
                    )
                }
                if (level >= 9) {
                    add(
                        PoolDef(
                            "spiritualist_seeker_pinpoint_influence",
                            "Pinpoint Influence",
                            1,
                            "Locate object spell-like ability use per day.",
                            source = "Seeker of Enlightenment",
                        ),
                    )
                }
                if (level >= 10) {
                    add(
                        PoolDef(
                            "spiritualist_seeker_echoes_mastery",
                            "Echoes of Mastery",
                            1,
                            "Once per day take 20 on any Knowledge check, trained or untrained.",
                            source = "Seeker of Enlightenment",
                        ),
                    )
                }
                if (level >= 16) {
                    add(
                        PoolDef(
                            "spiritualist_seeker_knowledge_ancestors",
                            "Knowledge of the Ancestors",
                            1,
                            "Legend lore spell-like ability use per day.",
                            source = "Seeker of Enlightenment",
                        ),
                    )
                }
            }
            @Suppress("UNUSED_VARIABLE")
            val unused = features
        }
    }

    fun usesCharismaCasting(character: Character): Boolean = has(character, FRACTURED_MIND)

    fun classActions(character: Character): List<ClassOptionActionSummary> {
        val level = spiritualistLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            if (has(character, SEEKER)) {
                val focusSkills = SpiritualistEngine.selectedFocus(character)
                    ?.skillFocusSkillIds
                    .orEmpty()
                    .joinToString(" and ")
                    .ifBlank { "the two emotional-focus skills" }
                add(
                    ClassOptionActionSummary(
                        id = "spiritualist_seeker_expertise_knowledge",
                        category = "Seeker of Enlightenment",
                        name = "Echoes of Expertise - Knowledge",
                        action = "Free",
                        resourceId = "spiritualist_seeker_expertise_knowledge",
                        effect = "Add +$level to any one Knowledge check, trained or untrained. " +
                            "The permanent +$level bonus applies to $focusSkills.",
                    ),
                )
                if (level >= 5) {
                    add(
                        ClassOptionActionSummary(
                            id = "spiritualist_seeker_words_past",
                            category = "Seeker of Enlightenment",
                            name = "Words of the Past",
                            action = "Spell-like ability; at will",
                            resourceCost = 0,
                            effect = "Cast comprehend languages at caster level $level.",
                        ),
                    )
                }
                if (level >= 7) {
                    add(
                        ClassOptionActionSummary(
                            id = "spiritualist_seeker_karmic_insight",
                            category = "Seeker of Enlightenment",
                            name = "Karmic Insight",
                            action = "Spell-like ability",
                            resourceId = "spiritualist_seeker_karmic_insight",
                            effect = "Cast augury at caster level $level.",
                        ),
                    )
                }
                if (level >= 9) {
                    add(
                        ClassOptionActionSummary(
                            id = "spiritualist_seeker_pinpoint_influence",
                            category = "Seeker of Enlightenment",
                            name = "Pinpoint Influence",
                            action = "Spell-like ability",
                            resourceId = "spiritualist_seeker_pinpoint_influence",
                            effect = "Cast locate object at caster level $level with a 10-minute duration.",
                        ),
                    )
                }
                if (level >= 10) {
                    add(
                        ClassOptionActionSummary(
                            id = "spiritualist_seeker_echoes_mastery",
                            category = "Seeker of Enlightenment",
                            name = "Echoes of Mastery - Take 20",
                            action = "Use with Knowledge check",
                            resourceId = "spiritualist_seeker_echoes_mastery",
                            effect = "Take 20 on any Knowledge check, trained or untrained.",
                        ),
                    )
                }
                if (level >= 16) {
                    add(
                        ClassOptionActionSummary(
                            id = "spiritualist_seeker_knowledge_ancestors",
                            category = "Seeker of Enlightenment",
                            name = "Knowledge of the Ancestors",
                            action = "Spell-like ability",
                            resourceId = "spiritualist_seeker_knowledge_ancestors",
                            effect = "Cast legend lore at caster level $level.",
                        ),
                    )
                }
            }
            if (has(character, QUINTESSENTIALIST)) {
                val manifested = SpiritualistEngine.phantomManifested(character)
                add(
                    ClassOptionActionSummary(
                        id = "spiritualist_quintessentialist_unfocused_spellcasting",
                        category = "Quintessentialist",
                        name = "Unfocused Spellcasting",
                        action = "Passive",
                        resourceCost = 0,
                        effect = if (manifested) {
                            "Owner spellcasting is unavailable while the exemplar is manifested."
                        } else {
                            "Every spell cast by the quintessentialist has a minimum casting time of 1 round."
                        },
                    ),
                )
            }
        }
    }

    fun usesDivineCasting(character: Character): Boolean =
        has(character, ONMYOJI) || has(character, INVOLUTIONIST)
}

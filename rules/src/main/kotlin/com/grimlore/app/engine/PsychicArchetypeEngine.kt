package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Mechanical hooks for Paizo psychic archetypes.
 * ArchetypeDefs live in OccultArchetypes2; ClassFeatureDefs in PsychicArchetypes.
 */
object PsychicArchetypeEngine {
    const val AMNESIAC = "psychic_amnesiac"
    const val DREAM_DISCIPLE = "psychic_dream_disciple_psychic_archetype"
    const val DUELIST = "psychic_psychic_duelist"
    const val MUTATION_MIND = "psychic_mutation_mind"
    const val FORMLESS = "psychic_formless_adept"
    const val STARSEEKER = "psychic_esoteric_starseeker_psychic_archetype"
    const val MARAUDER = "psychic_psychic_marauder"
    const val TERROR = "psychic_terror_weaver"
    const val WILDEPATH = "psychic_wildepath_psychic_archetype"

    /** All known Paizo psychic archetype ids. */
    val ALL_IDS: Set<String> = setOf(
        AMNESIAC, DREAM_DISCIPLE, DUELIST, MUTATION_MIND, FORMLESS,
        STARSEEKER, MARAUDER, TERROR, WILDEPATH,
    )

    fun archetypeIds(character: Character): Set<String> =
        character.levels.flatMap { it.archetypeIds }.toSet()

    fun has(character: Character, id: String) = id in archetypeIds(character)

    fun psychicLevel(character: Character) = character.levels.count { it.classId == "psychic" }

    fun resolveModifiers(character: Character, features: Set<String>): List<StatModifier> = buildList {
        val level = psychicLevel(character)
        if (level <= 0) return@buildList

        // Dream Disciple: Lucid Dreamer (+2 vs sleep/dream — modeled as mind-affecting/supernatural)
        if (has(character, DREAM_DISCIPLE) && level >= 3) {
            add(
                StatModifier(
                    StatTarget.SAVE_WILL, 2, bonusType = BonusType.UNTYPED,
                    condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL,
                ),
            )
        }
        // Psychic Duelist: Psychic Duel Acumen
        if (has(character, DUELIST) && level >= 4) {
            add(StatModifier(StatTarget.INITIATIVE, 2, bonusType = BonusType.UNTYPED))
        }
        // Psychic Marauder: Skewed Mentality + Aura of Insanity + Unreal Understanding
        if (has(character, MARAUDER) && level >= 2) {
            add(
                StatModifier(
                    StatTarget.SAVE_WILL, 2, bonusType = BonusType.UNTYPED,
                    condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL,
                ),
            )
        }
        if (has(character, MARAUDER) && level >= 3) {
            // Aura of insanity: enemies −1 Will — approximate as +1 own mind-affecting DC
            add(StatModifier(StatTarget.SPELL_DC, 1, bonusType = BonusType.UNTYPED))
        }
        if (has(character, MARAUDER) && level >= 20) {
            add(StatModifier(StatTarget.SPELL_DC, 2, bonusType = BonusType.UNTYPED))
        }
        // Terror Weaver: Manipulation
        if (has(character, TERROR) && level >= 2) {
            add(StatModifier(StatTarget.SKILL, 2, skillId = "bluff", bonusType = BonusType.UNTYPED))
            add(StatModifier(StatTarget.SKILL, 2, skillId = "intimidate", bonusType = BonusType.UNTYPED))
        }
        // Wildepath: Know the Land
        if (has(character, WILDEPATH) && level >= 9) {
            add(StatModifier(StatTarget.SKILL, 4, skillId = "survival", bonusType = BonusType.COMPETENCE))
            add(StatModifier(StatTarget.SKILL, 4, skillId = "knowledge_nature", bonusType = BonusType.COMPETENCE))
        }
        // Mutation Mind: temporary mutations approximated as permanent natural armor steps
        if (has(character, MUTATION_MIND) && level >= 3) {
            add(StatModifier(StatTarget.ARMOR_CLASS, 1, bonusType = BonusType.NATURAL_ARMOR))
            add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 1, bonusType = BonusType.NATURAL_ARMOR))
        }
        if (has(character, MUTATION_MIND) && level >= 11) {
            add(StatModifier(StatTarget.ARMOR_CLASS, 1, bonusType = BonusType.NATURAL_ARMOR))
            add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 1, bonusType = BonusType.NATURAL_ARMOR))
        }
        // Formless Adept blurred body dodge is on ClassFeatureDef modifiers when feature is present.
        @Suppress("UNUSED_VARIABLE")
        val unused = features
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Psychic archetype",
    )

    fun resourcePools(
        character: Character,
        sheetModifier: (Ability) -> Int,
        features: Set<String>,
    ): List<PoolDef> {
        val level = psychicLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            if (has(character, FORMLESS) && level >= 1) {
                // Formless pool replaces phrenic: 1/2 level + Cha
                val max = ((level / 2) + sheetModifier(Ability.CHA)).coerceAtLeast(1)
                add(
                    PoolDef(
                        "psychic_formless_pool",
                        "Formless Pool",
                        max,
                        "Formless adept pool (replaces phrenic pool). Maximum = 1/2 psychic level + Cha. Restores with daily preparation.",
                        recovery = ResourceRecovery.NIGHT_REST,
                        source = "Formless Adept",
                    ),
                )
            }
            if (has(character, AMNESIAC) && level >= 1) {
                add(
                    PoolDef(
                        "psychic_spell_recollection",
                        "Spell Recollection",
                        3,
                        "Full-round action + 1 phrenic point to temporarily recall a psychic spell of a level you can cast.",
                        source = "Amnesiac",
                    ),
                )
            }
            if (has(character, STARSEEKER) && level >= 11) {
                add(
                    PoolDef(
                        "psychic_written_in_stars",
                        "Written in the Stars",
                        1,
                        "Once per day gain 1d4 insight bonus to CL or a skill check.",
                        source = "Esoteric Starseeker",
                    ),
                )
            }
            if (has(character, DREAM_DISCIPLE) && level >= 5) {
                add(
                    PoolDef(
                        "psychic_truth_in_dreams",
                        "Truth in Dreams",
                        1,
                        "Once per day gain information through dreams as if using divination.",
                        source = "Dream Disciple",
                    ),
                )
            }
            if (has(character, WILDEPATH) && level >= 9) {
                add(
                    PoolDef(
                        "psychic_know_the_land",
                        "Know the Land",
                        1,
                        "Commune with nature once per day.",
                        source = "Wildepath",
                    ),
                )
            }
            if (has(character, DUELIST) && level >= 1) {
                add(
                    PoolDef(
                        "psychic_thought_form",
                        "Thought-Form",
                        1,
                        "Manifest faithful thought-form creature (active while maintained).",
                        recovery = ResourceRecovery.MANUAL,
                        source = "Psychic Duelist",
                    ),
                )
            }
            if (has(character, MUTATION_MIND) && level >= 7) {
                add(
                    PoolDef(
                        "psychic_phrenic_empowerment",
                        "Phrenic Empowerment",
                        1,
                        "Once per day reduce an amplification cost by 1 (minimum 1).",
                        source = "Mutation Mind",
                    ),
                )
            }
            if (has(character, TERROR) && level >= 9) {
                add(
                    PoolDef(
                        "psychic_aura_of_intimidation",
                        "Aura of Intimidation",
                        1,
                        "Enemies within 10 ft shaken on failed Will (once per creature per day tracked loosely).",
                        source = "Terror Weaver",
                    ),
                )
            }
            @Suppress("UNUSED_VARIABLE")
            val unused = features
        }
    }

    /** Formless adept replaces standard phrenic pool with formless pool. */
    fun replacesPhrenicPool(character: Character): Boolean = has(character, FORMLESS)

    /**
     * Archetypes that replace phrenic amplification selections entirely
     * (sourceFeatureId filtering also handles this via removesFeaturesEverywhere).
     */
    fun suppressesAmplifications(character: Character): Boolean {
        val ids = archetypeIds(character)
        return DREAM_DISCIPLE in ids || DUELIST in ids || MUTATION_MIND in ids ||
            FORMLESS in ids || STARSEEKER in ids || MARAUDER in ids ||
            TERROR in ids || WILDEPATH in ids
    }
}

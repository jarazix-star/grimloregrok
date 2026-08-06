package com.grimlore.app.engine

import com.grimlore.app.content.MesmeristOptions
import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Mesmerist pools and sheet modifiers (stare/tricks/towering ego).
 */
object MesmeristEngine {
    fun mesmeristLevel(character: Character) = character.levels.count { it.classId == "mesmerist" }

    /** Bold Stare improvements the character has actually selected, in pick order. */
    fun selectedBoldStares(character: Character) =
        character.levels
            .flatMap { it.selections[MesmeristOptions.BOLD_STARE_SELECTION].orEmpty().keys }
            .mapNotNull { id -> MesmeristOptions.boldStares.firstOrNull { it.id == id } }

    fun selectedBoldStareNames(character: Character): List<String> = selectedBoldStares(character).map { it.name }

    /**
     * DC for any mesmerist trick or masterful trick that calls for a save/skill check (OA p. 40):
     * 10 + 1/2 mesmerist level + Cha modifier.
     */
    fun trickSaveDC(level: Int, chaMod: Int): Int = 10 + level / 2 + chaMod

    /**
     * Trick uses/day is a separate limit from tricks *known* (OA p. 41: "The mesmerist knows one
     * trick at 1st level, and learns another trick at 2nd level and every 2 levels thereafter, to
     * a maximum of 11 tricks at 20th level"). MesmeristClass already publishes one selection grant
     * at each of those levels; this formula is retained as an executable parity oracle for that
     * content progression.
     */
    fun tricksKnown(level: Int): Int = if (level < 1) 0 else (1 + level / 2).coerceAtMost(11)

    /** Mesmerist Trick (OA p. 40): 1/2 mesmerist level (min 1) + Cha bonus. */
    fun trickUsesPerDay(level: Int, chaMod: Int): Int =
        ((level / 2).coerceAtLeast(1) + chaMod.coerceAtLeast(0))

    fun touchTreatmentUses(level: Int, chaMod: Int): Int {
        if (level < 3) return 0
        return (3 + chaMod.coerceAtLeast(0)).coerceAtLeast(1)
    }

    fun manifoldMaxImplants(level: Int): Int = when {
        level >= 17 -> 5
        level >= 13 -> 4
        level >= 9 -> 3
        level >= 5 -> 2
        else -> 1
    }

    /** Ally-triggered Painful Stare damage: half mesmerist level, minimum 1. */
    fun painfulStareFlatDamage(level: Int): Int = (level / 2).coerceAtLeast(1)

    /** Additional dice when the mesmerist triggers Painful Stare on their own attack. */
    fun painfulStareDice(level: Int): Int = (level / 3).coerceAtLeast(0)

    fun painfulStareOwnDamageDisplay(level: Int): String {
        val flat = painfulStareFlatDamage(level)
        val dice = painfulStareDice(level)
        return if (dice == 0) "$flat precision" else "${dice}d6+$flat precision"
    }

    fun consummateLiarBonus(level: Int): Int = (level / 2).coerceAtLeast(1)

    fun resolveModifiers(character: Character, features: Set<String>): List<StatModifier> = buildList {
        val level = mesmeristLevel(character)
        if (level <= 0) return@buildList
        if ("mesmerist_consummate_liar" in features) {
            val bonus = consummateLiarBonus(level)
            // Base feature already has +1; add remaining
            if (bonus > 1) {
                add(StatModifier(StatTarget.SKILL, bonus - 1, skillId = "bluff", bonusType = BonusType.INSIGHT))
            }
        }
        // Towering Ego: Cha to Will — applied with live Cha in sheet path via untyped when Cha known
        // Approximate using base Cha here; CharacterSheetEngine may re-sum
        if ("mesmerist_towering_ego" in features && level >= 2) {
            val cha = character.baseAbilityScores.modifier(Ability.CHA).coerceAtLeast(0)
            if (cha > 0) {
                add(StatModifier(StatTarget.SAVE_WILL, cha, bonusType = BonusType.UNTYPED))
            }
        }
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Mesmerist",
    )

    fun resourcePools(character: Character, chaMod: Int, features: Set<String>): List<PoolDef> {
        val level = mesmeristLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            if ("mesmerist_mesmerist_trick" in features) {
                add(
                    PoolDef(
                        "mesmerist_tricks",
                        "Mesmerist Tricks",
                        trickUsesPerDay(level, chaMod),
                        "Implant tricks per day (1/2 level + Cha). Max simultaneous implants: ${manifoldMaxImplants(level)}.",
                        recovery = ResourceRecovery.NIGHT_REST,
                    ),
                )
            }
            if ("mesmerist_touch_treatment" in features && level >= 3) {
                add(
                    PoolDef(
                        "mesmerist_touch_treatment",
                        "Touch Treatment",
                        touchTreatmentUses(level, chaMod),
                        "Remove conditions by touch (power scales with level).",
                        recovery = ResourceRecovery.NIGHT_REST,
                    ),
                )
            }
            if ("mesmerist_hypnotic_stare" in features) {
                add(
                    PoolDef(
                        "mesmerist_hypnotic_stare",
                        "Hypnotic Stare",
                        1,
                        "One active stare target (swift to assign). Will penalty −2 (improves later).",
                        recovery = ResourceRecovery.MANUAL,
                    ),
                )
            }
            @Suppress("UNUSED_VARIABLE")
            val unused = features
            @Suppress("UNUSED_VARIABLE")
            val opts = MesmeristOptions.TRICK_POOL
        }
    }

    /**
     * Hypnotic Stare Will-save penalty (OA p. 40): -2, improving to -3 at 8th level. There is no
     * further increase at higher levels - a fabricated `level >= 14 -> 4` branch was removed
     * during the 2026-08-05 Grok-occult-work audit follow-up (no RAW basis found anywhere in the
     * class's text or table).
     */
    fun starePenalty(level: Int): Int = if (level >= 8) 3 else 2

    fun classActions(
        character: Character,
        features: Set<String>,
        chaMod: Int,
        bab: Int,
    ): List<ClassOptionActionSummary> {
        val level = mesmeristLevel(character)
        if (level <= 0) return emptyList()
        val flatPain = painfulStareFlatDamage(level)
        val ownPain = painfulStareOwnDamageDisplay(level)
        val penalty = starePenalty(level)
        val boldStares = selectedBoldStares(character)
        return buildList {
            if ("mesmerist_hypnotic_stare" in features || level >= 1) {
                add(
                    ClassOptionActionSummary(
                        id = "mesmerist_hypnotic_stare",
                        category = "Mesmerist",
                        name = "Hypnotic Stare",
                        action = "Swift (assign target)",
                        resourceId = "mesmerist_hypnotic_stare",
                        resourceCost = 0,
                        effect = "One active stare target within 30 ft. −$penalty Will (mind-affecting)." +
                            if (boldStares.isEmpty()) {
                                " No bold stare selected yet."
                            } else {
                                " Selected bold stare: ${boldStares.joinToString("; ") { "${it.name}: ${it.description}" }}"
                            },
                    ),
                )
            }
            if ("mesmerist_painful_stare" in features || level >= 1) {
                add(
                    ClassOptionActionSummary(
                        id = "mesmerist_painful_stare",
                        category = "Mesmerist",
                        name = "Painful Stare (Own Hit)",
                        action = "Free (after your damaging hit)",
                        damage = ownPain,
                        effect = "Add $ownPain against your hypnotic-stare target. Precision damage; " +
                            "not multiplied on a critical hit; shares the once-per-round trigger.",
                    ),
                )
                add(
                    ClassOptionActionSummary(
                        id = "mesmerist_painful_stare_ally",
                        category = "Mesmerist",
                        name = "Painful Stare (Ally Hit)",
                        action = "Free (after an ally's damaging hit)",
                        damage = "$flatPain precision",
                        effect = "Add $flatPain precision damage against your hypnotic-stare target. " +
                            "Not multiplied on a critical hit; shares the once-per-round trigger.",
                    ),
                )
            }
            if ("mesmerist_mesmerist_trick" in features || level >= 1) {
                add(
                    ClassOptionActionSummary(
                        id = "mesmerist_implant_trick",
                        category = "Mesmerist",
                        name = "Implant Trick",
                        action = "Standard",
                        resourceId = "mesmerist_tricks",
                        resourceCost = 1,
                        effect = "Implant a known trick (save/check DC ${trickSaveDC(level, chaMod)}). " +
                            "Uses/day ${trickUsesPerDay(level, chaMod)}; max simultaneous implants " +
                            "${manifoldMaxImplants(level)}.",
                    ),
                )
            }
            if ("mesmerist_touch_treatment" in features && level >= 3) {
                add(
                    ClassOptionActionSummary(
                        id = "mesmerist_touch_treatment",
                        category = "Mesmerist",
                        name = "Touch Treatment",
                        action = "Standard (touch)",
                        resourceId = "mesmerist_touch_treatment",
                        resourceCost = 1,
                        effect = "Remove conditions by touch (mild → greater as you level). " +
                            "${touchTreatmentUses(level, chaMod)}/day.",
                    ),
                )
            }
            if (level >= 2 && "mesmerist_towering_ego" in features) {
                add(
                    ClassOptionActionSummary(
                        id = "mesmerist_towering_ego",
                        category = "Mesmerist",
                        name = "Towering Ego",
                        action = "Passive",
                        effect = "Add Cha to Will saves (sheet applies).",
                    ),
                )
            }
        }
    }
}

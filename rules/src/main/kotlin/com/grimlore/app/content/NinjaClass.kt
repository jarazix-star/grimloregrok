package com.grimlore.app.content

import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.BabProgression
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.ClassDef
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.EffectDef
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.SelectionGrant
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.WeaponProficiency

/**
 * Ninja alternate class (Ultimate Combat) — rogue alternate; cannot multiclass with rogue.
 * Source: https://www.d20pfsrd.com/classes/alternate-classes/ninja/
 */
object NinjaClass {
    val classDef = ClassDef(
        id = "ninja",
        name = "Ninja",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.GOOD,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        skillPointsPerLevel = 8,
        classSkills = setOf(
            "acrobatics", "appraise", "bluff", "climb", "craft", "diplomacy", "disable_device",
            "disguise", "escape_artist", "intimidate", "knowledge_local", "knowledge_nobility",
            "linguistics", "perception", "perform", "profession", "sense_motive", "sleight_of_hand",
            "stealth", "swim", "use_magic_device",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        specificWeaponProficiencyIds = setOf(
            "kama", "katana", "kusarigama", "nunchaku", "sai", "shortbow", "shortsword",
            "shuriken", "siangham", "wakizashi",
        ),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT),
        classFeaturesByLevel = mapOf(
            1 to listOf("ninja_poison_use", "ninja_sneak_attack"),
            2 to listOf("ninja_ki_pool", "ninja_trick"),
            3 to listOf("ninja_no_trace_1", "ninja_sneak_attack"),
            4 to listOf("ninja_trick", "ninja_uncanny_dodge"),
            5 to listOf("ninja_sneak_attack"),
            6 to listOf("ninja_light_steps", "ninja_trick", "ninja_no_trace_2"),
            7 to listOf("ninja_sneak_attack"),
            8 to listOf("ninja_improved_uncanny_dodge", "ninja_trick"),
            9 to listOf("ninja_no_trace_3", "ninja_sneak_attack"),
            10 to listOf("ninja_master_tricks", "ninja_trick"),
            11 to listOf("ninja_sneak_attack"),
            12 to listOf("ninja_trick", "ninja_no_trace_4"),
            13 to listOf("ninja_sneak_attack"),
            14 to listOf("ninja_trick"),
            15 to listOf("ninja_no_trace_5", "ninja_sneak_attack"),
            16 to listOf("ninja_trick"),
            17 to listOf("ninja_sneak_attack"),
            18 to listOf("ninja_trick", "ninja_no_trace_6"),
            19 to listOf("ninja_sneak_attack"),
            20 to listOf("ninja_hidden_master", "ninja_trick"),
        ),
        selectionGrantsByLevel = (2..20 step 2).associateWith { lvl ->
            listOf(
                SelectionGrant(
                    selectionKey = "ninja_trick_pick",
                    optionPoolIds = if (lvl >= 10) setOf("ninja_trick", "ninja_master_trick") else setOf("ninja_trick"),
                    label = if (lvl >= 10) "Ninja or Master Trick" else "Ninja Trick",
                    sourceFeatureId = "ninja_trick",
                ),
            )
        },
    )

    val features: List<ClassFeatureDef> = listOf(
        ClassFeatureDef(
            id = "ninja_poison_use",
            name = "Poison Use",
            description = "At 1st level, a ninja is trained in the use of poison and cannot accidentally poison " +
                "herself when applying poison to a weapon.",
        ),
        ClassFeatureDef(
            id = "ninja_sneak_attack",
            name = "Sneak Attack",
            description = "Extra precision damage when the target is denied Dex to AC or flanked: +1d6 at 1st, " +
                "+1d6 every two ninja levels thereafter (max +10d6 at 19th). Ranged only within 30 feet. Not " +
                "multiplied on a critical hit.",
        ),
        ClassFeatureDef(
            id = "ninja_ki_pool",
            name = "Ki Pool (Su)",
            description = "At 2nd level, ki points = 1/2 ninja level + Charisma modifier. While at least 1 ki: " +
                "Acrobatics jumps count as running start; at 10th, jump DCs halved. Spend 1 ki (swift): extra attack " +
                "on full attack, +20 ft speed 1 round, or +4 insight Stealth 1 round. Restores after 8 hours rest.",
            grantedEffectIds = setOf("ninja_ki_speed", "ninja_ki_stealth"),
        ),
        ClassFeatureDef(
            id = "ninja_trick",
            name = "Ninja Trick",
            description = "At 2nd level and every 2 levels thereafter, select a ninja trick. Master tricks available " +
                "from 10th level.",
        ),
        // No Trace ranks: amount resolved in CharacterSheetEngine from highest ninja_no_trace_N.
        ClassFeatureDef(
            id = "ninja_no_trace_1",
            name = "No Trace +1 (Ex)",
            description = "Tracking DC vs the ninja increases by +1; +1 insight on Disguise and on opposed Stealth " +
                "when stationary for at least 1 round. Increases every three levels. Engine applies highest rank only.",
        ),
        ClassFeatureDef(
            id = "ninja_no_trace_2",
            name = "No Trace +2 (Ex)",
            description = "No Trace bonuses increase to +2.",
        ),
        ClassFeatureDef(
            id = "ninja_no_trace_3",
            name = "No Trace +3 (Ex)",
            description = "No Trace bonuses increase to +3.",
        ),
        ClassFeatureDef(
            id = "ninja_no_trace_4",
            name = "No Trace +4 (Ex)",
            description = "No Trace bonuses increase to +4.",
        ),
        ClassFeatureDef(
            id = "ninja_no_trace_5",
            name = "No Trace +5 (Ex)",
            description = "No Trace bonuses increase to +5.",
        ),
        ClassFeatureDef(
            id = "ninja_no_trace_6",
            name = "No Trace +6 (Ex)",
            description = "No Trace bonuses increase to +6.",
        ),
        ClassFeatureDef(
            id = "ninja_uncanny_dodge",
            name = "Uncanny Dodge (Ex)",
            description = "Cannot be caught flat-footed; does not lose Dex to AC vs invisible attackers. Still " +
                "loses Dex if immobilized or successfully feinted.",
        ),
        ClassFeatureDef(
            id = "ninja_light_steps",
            name = "Light Steps (Ex)",
            description = "As a full-round action, move up to twice speed ignoring difficult terrain; any surface " +
                "supports her (water, lava, thin branches). Must end on a supporting surface. Ignores location-trigger " +
                "mechanical traps and surface hazards while moving this way.",
        ),
        ClassFeatureDef(
            id = "ninja_improved_uncanny_dodge",
            name = "Improved Uncanny Dodge (Ex)",
            description = "Cannot be flanked. Denies sneak attack via flanking unless attacker has at least four " +
                "more ninja/rogue levels.",
        ),
        ClassFeatureDef(
            id = "ninja_master_tricks",
            name = "Master Tricks",
            description = "At 10th level and every two levels thereafter, may select a master trick in place of a " +
                "ninja trick.",
        ),
        ClassFeatureDef(
            id = "ninja_hidden_master",
            name = "Hidden Master (Su)",
            description = "At 20th level, as a standard action spend 3 ki to cast greater invisibility on self " +
                "(undetectable by see invisibility, invisibility purge, or true seeing). When dealing sneak attack, " +
                "may sacrifice dice for an equal ability-score penalty for 1 minute (min score 1).",
        ),
    )

    val effects: List<EffectDef> = listOf(
        EffectDef(
            id = "ninja_ki_speed",
            name = "Ki Speed",
            source = "Ninja Ki Pool",
            description = "Spent 1 ki: +20 feet speed for 1 round.",
            modifiers = listOf(StatModifier(StatTarget.SPEED, 20, bonusType = BonusType.ENHANCEMENT)),
        ),
        EffectDef(
            id = "ninja_ki_stealth",
            name = "Ki Stealth",
            source = "Ninja Ki Pool",
            description = "Spent 1 ki: +4 insight bonus on Stealth for 1 round.",
            modifiers = listOf(
                StatModifier(StatTarget.SKILL, 4, skillId = "stealth", bonusType = BonusType.INSIGHT),
            ),
        ),
    )

    /** Starter ninja tricks (expand from full list later). */
    val trickOptions: List<SelectableOptionDef> = listOf(
        "acrobatic_master", "bleeding_attack", "chameleon", "combat_trick", "fast_stealth",
        "flurry_of_stars", "forgotten_trick", "high_jumper", "poison_bomb", "shadow_clone",
        "slow_metabolism", "smoke_bomb", "snatch_arrows", "sudden_disguise", "vanishing_trick",
        "wall_climber", "weapon_training",
    ).map { id ->
        SelectableOptionDef(
            id = "ninja_trick_$id",
            poolId = "ninja_trick",
            name = id.split('_').joinToString(" ") { it.replaceFirstChar(Char::titlecase) },
            description = "Ninja trick: $id. See d20pfsrd ninja tricks for full rules.",
        )
    }

    val masterTrickOptions: List<SelectableOptionDef> = listOf(
        "assassin_presence", "deadly_range", "evasion", "feat", "ghost_step",
        "improved_evasion", "master_of_disguise", "see_the_unseen", "unbound_steps",
    ).map { id ->
        SelectableOptionDef(
            id = "ninja_master_trick_$id",
            poolId = "ninja_master_trick",
            name = id.split('_').joinToString(" ") { it.replaceFirstChar(Char::titlecase) },
            description = "Master ninja trick: $id. See d20pfsrd ninja master tricks.",
        )
    }
}

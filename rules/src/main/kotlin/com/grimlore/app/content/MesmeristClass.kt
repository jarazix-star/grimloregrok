package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.BabProgression
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.CasterTradition
import com.grimlore.app.model.CasterType
import com.grimlore.app.model.ClassDef
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SelectionGrant
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.WeaponProficiency

/**
 * Mesmerist (Occult Adventures) mechanical package.
 * Sources: d20pfsrd OA mesmerist; PCGen oa_abilities_class / trick categories.
 * Respects existing OccultArchetypes1/2 mesmerist archetypes (structure already scraped).
 */
object MesmeristClass {
    val classDef = ClassDef(
        id = "mesmerist",
        name = "Mesmerist",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.GOOD,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 6,
        classSkills = setOf(
            "appraise", "bluff", "craft", "diplomacy", "disguise", "escape_artist", "intimidate",
            "knowledge_arcana", "knowledge_dungeoneering", "knowledge_history", "knowledge_local",
            "knowledge_nobility", "knowledge_religion", "linguistics", "perception", "perform",
            "profession", "sense_motive", "sleight_of_hand", "spellcraft", "stealth", "use_magic_device",
        ),
        // Simple + hand crossbow, sap, sword cane, whip; light armor; no shields
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        specificWeaponProficiencyIds = setOf(
            "crossbow_hand", "sap", "ue_weapon_martial_sword_cane", "whip",
        ),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT),
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.CHA,
        casterTradition = CasterTradition.OTHER,
        // Same 6-level curve as spiritualist/warpriest-style spontaneous
        spellsPerDayTable = mapOf(
            1 to mapOf(1 to 1),
            2 to mapOf(1 to 2),
            3 to mapOf(1 to 3),
            4 to mapOf(1 to 3, 2 to 1),
            5 to mapOf(1 to 4, 2 to 2),
            6 to mapOf(1 to 4, 2 to 3),
            7 to mapOf(1 to 4, 2 to 3, 3 to 1),
            8 to mapOf(1 to 4, 2 to 4, 3 to 2),
            9 to mapOf(1 to 5, 2 to 4, 3 to 3),
            10 to mapOf(1 to 5, 2 to 4, 3 to 3, 4 to 1),
            11 to mapOf(1 to 5, 2 to 4, 3 to 4, 4 to 2),
            12 to mapOf(1 to 5, 2 to 5, 3 to 4, 4 to 3),
            13 to mapOf(1 to 5, 2 to 5, 3 to 4, 4 to 3, 5 to 1),
            14 to mapOf(1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 2),
            15 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 3),
            16 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 3, 6 to 1),
            17 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 4, 6 to 2),
            18 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 4, 6 to 3),
            19 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 5, 6 to 4),
            20 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 5, 6 to 5),
        ),
        classFeaturesByLevel = mapOf(
            1 to listOf(
                "mesmerist_consummate_liar", "mesmerist_hypnotic_stare", "mesmerist_knacks",
                "mesmerist_mesmerist_trick", "mesmerist_painful_stare", "mesmerist_spellcasting",
            ),
            2 to listOf("mesmerist_mesmerist_trick", "mesmerist_towering_ego"),
            3 to listOf("mesmerist_bold_stare", "mesmerist_touch_treatment"),
            4 to listOf("mesmerist_mesmerist_trick"),
            5 to listOf("mesmerist_manifold_tricks", "mesmerist_mental_potency"),
            6 to listOf("mesmerist_mesmerist_trick", "mesmerist_touch_treatment"),
            7 to listOf("mesmerist_bold_stare"),
            8 to listOf("mesmerist_hypnotic_stare", "mesmerist_mesmerist_trick"),
            9 to listOf("mesmerist_manifold_tricks"),
            10 to listOf("mesmerist_mesmerist_trick", "mesmerist_touch_treatment"),
            11 to listOf("mesmerist_bold_stare", "mesmerist_glib_lie"),
            12 to listOf("mesmerist_masterful_tricks", "mesmerist_mesmerist_trick"),
            13 to listOf("mesmerist_manifold_tricks"),
            14 to listOf("mesmerist_mesmerist_trick", "mesmerist_touch_treatment"),
            15 to listOf("mesmerist_bold_stare"),
            16 to listOf("mesmerist_mesmerist_trick"),
            17 to listOf("mesmerist_manifold_tricks"),
            18 to listOf("mesmerist_mesmerist_trick"),
            19 to listOf("mesmerist_bold_stare"),
            20 to listOf("mesmerist_mesmerist_trick", "mesmerist_rule_minds"),
        ),
        selectionGrantsByLevel = mapOf(
            1 to listOf(
                SelectionGrant(
                    MesmeristOptions.TRICK_SELECTION,
                    setOf(MesmeristOptions.TRICK_POOL, MesmeristOptions.MASTERFUL_TRICK_POOL),
                    "Mesmerist Trick",
                    sourceFeatureId = "mesmerist_mesmerist_trick",
                ),
            ),
            2 to listOf(
                SelectionGrant(
                    MesmeristOptions.TRICK_SELECTION,
                    setOf(MesmeristOptions.TRICK_POOL, MesmeristOptions.MASTERFUL_TRICK_POOL),
                    "Mesmerist Trick",
                    sourceFeatureId = "mesmerist_mesmerist_trick",
                ),
            ),
            3 to listOf(
                SelectionGrant(
                    MesmeristOptions.BOLD_STARE_SELECTION,
                    setOf(MesmeristOptions.BOLD_STARE_POOL),
                    "Bold Stare",
                    sourceFeatureId = "mesmerist_bold_stare",
                ),
            ),
            4 to listOf(
                SelectionGrant(
                    MesmeristOptions.TRICK_SELECTION,
                    setOf(MesmeristOptions.TRICK_POOL, MesmeristOptions.MASTERFUL_TRICK_POOL),
                    "Mesmerist Trick",
                    sourceFeatureId = "mesmerist_mesmerist_trick",
                ),
            ),
            6 to listOf(
                SelectionGrant(
                    MesmeristOptions.TRICK_SELECTION,
                    setOf(MesmeristOptions.TRICK_POOL, MesmeristOptions.MASTERFUL_TRICK_POOL),
                    "Mesmerist Trick",
                    sourceFeatureId = "mesmerist_mesmerist_trick",
                ),
            ),
            7 to listOf(
                SelectionGrant(
                    MesmeristOptions.BOLD_STARE_SELECTION,
                    setOf(MesmeristOptions.BOLD_STARE_POOL),
                    "Bold Stare",
                    sourceFeatureId = "mesmerist_bold_stare",
                ),
            ),
            8 to listOf(
                SelectionGrant(
                    MesmeristOptions.TRICK_SELECTION,
                    setOf(MesmeristOptions.TRICK_POOL, MesmeristOptions.MASTERFUL_TRICK_POOL),
                    "Mesmerist Trick",
                    sourceFeatureId = "mesmerist_mesmerist_trick",
                ),
            ),
            10 to listOf(
                SelectionGrant(
                    MesmeristOptions.TRICK_SELECTION,
                    setOf(MesmeristOptions.TRICK_POOL, MesmeristOptions.MASTERFUL_TRICK_POOL),
                    "Mesmerist Trick",
                    sourceFeatureId = "mesmerist_mesmerist_trick",
                ),
            ),
            11 to listOf(
                SelectionGrant(
                    MesmeristOptions.BOLD_STARE_SELECTION,
                    setOf(MesmeristOptions.BOLD_STARE_POOL),
                    "Bold Stare",
                    sourceFeatureId = "mesmerist_bold_stare",
                ),
            ),
            12 to listOf(
                SelectionGrant(
                    MesmeristOptions.TRICK_SELECTION,
                    setOf(MesmeristOptions.TRICK_POOL, MesmeristOptions.MASTERFUL_TRICK_POOL),
                    "Mesmerist Trick",
                    sourceFeatureId = "mesmerist_mesmerist_trick",
                ),
            ),
            14 to listOf(
                SelectionGrant(
                    MesmeristOptions.TRICK_SELECTION,
                    setOf(MesmeristOptions.TRICK_POOL, MesmeristOptions.MASTERFUL_TRICK_POOL),
                    "Mesmerist Trick",
                    sourceFeatureId = "mesmerist_mesmerist_trick",
                ),
            ),
            15 to listOf(
                SelectionGrant(
                    MesmeristOptions.BOLD_STARE_SELECTION,
                    setOf(MesmeristOptions.BOLD_STARE_POOL),
                    "Bold Stare",
                    sourceFeatureId = "mesmerist_bold_stare",
                ),
            ),
            16 to listOf(
                SelectionGrant(
                    MesmeristOptions.TRICK_SELECTION,
                    setOf(MesmeristOptions.TRICK_POOL, MesmeristOptions.MASTERFUL_TRICK_POOL),
                    "Mesmerist Trick",
                    sourceFeatureId = "mesmerist_mesmerist_trick",
                ),
            ),
            18 to listOf(
                SelectionGrant(
                    MesmeristOptions.TRICK_SELECTION,
                    setOf(MesmeristOptions.TRICK_POOL, MesmeristOptions.MASTERFUL_TRICK_POOL),
                    "Mesmerist Trick",
                    sourceFeatureId = "mesmerist_mesmerist_trick",
                ),
            ),
            19 to listOf(
                SelectionGrant(
                    MesmeristOptions.BOLD_STARE_SELECTION,
                    setOf(MesmeristOptions.BOLD_STARE_POOL),
                    "Bold Stare",
                    sourceFeatureId = "mesmerist_bold_stare",
                ),
            ),
            20 to listOf(
                SelectionGrant(
                    MesmeristOptions.TRICK_SELECTION,
                    setOf(MesmeristOptions.TRICK_POOL, MesmeristOptions.MASTERFUL_TRICK_POOL),
                    "Mesmerist Trick",
                    sourceFeatureId = "mesmerist_mesmerist_trick",
                ),
            ),
        ),
    )

    val features: List<ClassFeatureDef> = listOf(
        ClassFeatureDef(
            id = "mesmerist_spellcasting",
            name = "Spellcasting",
            description = "Spontaneous psychic spells (Cha), 6-level progression.",
        ),
        ClassFeatureDef(
            id = "mesmerist_knacks",
            name = "Knacks",
            description = "0-level psychic spells at will.",
        ),
        ClassFeatureDef(
            id = "mesmerist_consummate_liar",
            name = "Consummate Liar",
            description = "Add ½ mesmerist level (min 1) as insight bonus on Bluff; counts as Improved Feint for prereqs.",
            modifiers = listOf(
                // Base +1; engine adds scaling
                StatModifier(StatTarget.SKILL, 1, skillId = "bluff", bonusType = BonusType.INSIGHT),
            ),
        ),
        ClassFeatureDef(
            id = "mesmerist_hypnotic_stare",
            name = "Hypnotic Stare (Su)",
            description = "Swift: target within 30 ft takes −2 on Will (improves later). One stare target at a time.",
        ),
        ClassFeatureDef(
            id = "mesmerist_painful_stare",
            name = "Painful Stare (Su)",
            description = "When stare target takes damage, add precision damage (scales). 1/round free; more as free action with limits.",
        ),
        ClassFeatureDef(
            id = "mesmerist_mesmerist_trick",
            name = "Mesmerist Trick (Su)",
            description = "Implant tricks (1/2 mesmerist level, minimum 1, + Cha bonus uses/day). " +
                "Save/check DC is 10 + 1/2 level + Cha. Selection pool: mesmerist_trick.",
        ),
        ClassFeatureDef(
            id = "mesmerist_towering_ego",
            name = "Towering Ego (Su)",
            description = "Add Cha to Will saves (replaces bare Cha if better).",
        ),
        ClassFeatureDef(
            id = "mesmerist_bold_stare",
            name = "Bold Stare (Su)",
            description = "Improve hypnotic stare with a bold stare improvement. Selection: mesmerist_bold_stare_choice.",
        ),
        ClassFeatureDef(
            id = "mesmerist_touch_treatment",
            name = "Touch Treatment (Su)",
            description = "Remove conditions with a touch (minor/moderate/greater/complete as levels rise). Uses/day = 3 + Cha.",
        ),
        ClassFeatureDef(
            id = "mesmerist_manifold_tricks",
            name = "Manifold Tricks (Su)",
            description = "Maintain more implanted tricks simultaneously (2, then more at higher levels).",
        ),
        ClassFeatureDef(
            id = "mesmerist_mental_potency",
            name = "Mental Potency (Ex)",
            description = "Mind-affecting mesmerist spells affect +1 HD / higher ability damage steps as you level.",
        ),
        ClassFeatureDef(
            id = "mesmerist_glib_lie",
            name = "Glib Lie (Su)",
            description = "Truth-detecting magic must succeed on a CL check vs 15 + level to detect your lies.",
        ),
        ClassFeatureDef(
            id = "mesmerist_masterful_tricks",
            name = "Masterful Tricks (Su)",
            description = "May select masterful tricks; implant more advanced effects.",
        ),
        ClassFeatureDef(
            id = "mesmerist_rule_minds",
            name = "Rule Minds (Su)",
            description = "Capstone: dominate / lasting mental control options using stare and tricks.",
        ),
    )

    val selectableOptions = MesmeristOptions.all
}

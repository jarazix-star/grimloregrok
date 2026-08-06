package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.BabProgression
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.CasterTradition
import com.grimlore.app.model.CasterType
import com.grimlore.app.model.ClassDef
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.EffectDef
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.SelectionGrant
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.WeaponProficiency

/**
 * Spiritualist (Occult Adventures) full mechanical package.
 * Source: https://www.d20pfsrd.com/alternative-rule-systems/paizo-rules-systems/occult-adventures/occult-classes/spiritualist/
 */
object SpiritualistClass {
    const val BONDED_MANIFESTATION_ECTO_EFFECT = "spiritualist_bonded_manifestation_ectoplasmic"
    const val BONDED_MANIFESTATION_INCORP_EFFECT = "spiritualist_bonded_manifestation_incorporeal"
    const val PHANTOM_MANIFESTED_EFFECT = "spiritualist_phantom_manifested"
    const val SHARED_CONSCIOUSNESS_ACTIVE = "spiritualist_shared_consciousness_active"
    const val POTENT_PHANTOM_SELECTION = "spiritualist_potent_phantom_choice"
    const val POTENT_PHANTOM_OPTION = "spiritualist_potent_phantom"
    const val POTENT_PHANTOM_POOL = "spiritualist_potent_phantom"

    val classDef = ClassDef(
        id = "spiritualist",
        name = "Spiritualist",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "bluff", "craft", "fly", "heal", "intimidate",
            "knowledge_arcana", "knowledge_dungeoneering", "knowledge_engineering",
            "knowledge_geography", "knowledge_history", "knowledge_local", "knowledge_nature",
            "knowledge_nobility", "knowledge_planes", "knowledge_religion",
            "linguistics", "profession", "sense_motive", "spellcraft", "use_magic_device",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        specificWeaponProficiencyIds = setOf("kukri", "sap", "scythe"),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT),
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.WIS,
        casterTradition = CasterTradition.OTHER,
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
        spellList = SpiritualistSpellList.spellIds,
        classFeaturesByLevel = mapOf(
            1 to listOf(
                "spiritualist_etheric_tether",
                "spiritualist_knacks",
                "spiritualist_phantom",
                "spiritualist_shared_consciousness",
                "spiritualist_spellcasting",
            ),
            2 to listOf("spiritualist_bonded_senses"),
            3 to listOf("spiritualist_bonded_manifestation"),
            4 to listOf("spiritualist_spiritual_interference"),
            5 to listOf("spiritualist_detect_undead"),
            6 to listOf("spiritualist_phantom_recall"),
            7 to listOf("spiritualist_calm_spirit"),
            8 to listOf("spiritualist_bonded_manifestation_increase"),
            9 to listOf("spiritualist_see_invisibility"),
            10 to listOf("spiritualist_fused_consciousness", "spiritualist_phantom_recall"),
            11 to listOf("spiritualist_calm_spirit"),
            12 to listOf("spiritualist_greater_spiritual_interference"),
            13 to listOf("spiritualist_bonded_manifestation_increase"),
            14 to listOf("spiritualist_phantom_recall", "spiritualist_spiritual_bond"),
            15 to listOf("spiritualist_calm_spirit"),
            16 to listOf("spiritualist_call_spirit"),
            17 to listOf("spiritualist_dual_bond"),
            18 to listOf("spiritualist_bonded_manifestation_increase", "spiritualist_phantom_recall"),
            19 to listOf("spiritualist_calm_spirit"),
            20 to listOf("spiritualist_empowered_consciousness"),
        ),
        selectionGrantsByLevel = mapOf(
            1 to listOf(
                SelectionGrant(
                    SpiritualistEmotionalFoci.FOCUS_SELECTION,
                    setOf(SpiritualistEmotionalFoci.FOCUS_POOL),
                    "Phantom Emotional Focus",
                    sourceFeatureId = "spiritualist_phantom",
                ),
            ),
            20 to listOf(
                SelectionGrant(
                    POTENT_PHANTOM_SELECTION,
                    setOf(POTENT_PHANTOM_POOL),
                    "Alternate Capstone: Potent Phantom",
                    sourceFeatureId = "spiritualist_empowered_consciousness",
                ),
                SelectionGrant(
                    SpiritualistEmotionalFoci.SECOND_FOCUS_SELECTION,
                    setOf(SpiritualistEmotionalFoci.SECOND_FOCUS_POOL),
                    "Potent Phantom Second Focus",
                    sourceFeatureId = "spiritualist_empowered_consciousness",
                ),
            ),
        ),
    )

    val features: List<ClassFeatureDef> = listOf(
        ClassFeatureDef(
            id = "spiritualist_spellcasting",
            name = "Spellcasting",
            description = "Cast psychic spiritualist spells spontaneously (Wisdom-based). 6-level progression. Knacks (0-level) at will.",
        ),
        ClassFeatureDef(
            id = "spiritualist_knacks",
            name = "Knacks",
            description = "0-level psychic spells known do not consume slots and may be cast at will. Begin with four knacks.",
        ),
        ClassFeatureDef(
            id = "spiritualist_phantom",
            name = "Phantom",
            description = "Bond with a phantom spirit that can be confined in consciousness or fully manifested as ectoplasmic or incorporeal. " +
                "Choose an emotional focus at 1st level (selection: spiritualist_emotional_focus_choice). " +
                "Phantom statistics scale with spiritualist level (HD, BAB, armor, slam, specials).",
        ),
        ClassFeatureDef(
            id = "spiritualist_shared_consciousness",
            name = "Shared Consciousness (Su)",
            description = "While phantom is confined: Skill Focus in two focus skills; +4 vs mind-affecting (+8 at 12th). " +
                "1/day shunt a failed mind-affecting save into the phantom (lose focus bonuses while effect lasts).",
        ),
        ClassFeatureDef(
            id = "spiritualist_etheric_tether",
            name = "Etheric Tether (Su)",
            description = "Manifest phantom within tether range (50 ft stable; ectoplasmic stretch to 100 ft with concentration). " +
                "May sacrifice HP 1:1 to prevent phantom banishing damage.",
        ),
        ClassFeatureDef(
            id = "spiritualist_bonded_senses",
            name = "Bonded Senses (Su)",
            description = "Share manifested phantom's senses as a standard action for rounds/day = spiritualist level.",
        ),
        ClassFeatureDef(
            id = "spiritualist_bonded_manifestation",
            name = "Bonded Manifestation (Su)",
            description = "Swift: while phantom confined, partially manifest ectoplasmic or incorporeal form for rounds/day = 3 + level. " +
                "Ecto: +4 shield AC (tendrils at 8, +6 armor at 13, full-attack tendrils at 18). " +
                "Incorp: concealment vs ranged (ghost touch at 8, invis 1 rd at 13, incorporeal + fly 30 at 18).",
        ),
        ClassFeatureDef(
            id = "spiritualist_bonded_manifestation_increase",
            name = "Bonded Manifestation Increase",
            description = "Bonded manifestation gains additional abilities at 8th, 13th, and 18th level.",
        ),
        ClassFeatureDef(
            id = "spiritualist_spiritual_interference",
            name = "Spiritual Interference (Ex or Su)",
            description = "Within ectoplasmic phantom reach: +2 shield AC and +2 circumstance saves. " +
                "Within 30 ft of incorporeal phantom: +2 circumstance vs mind-affecting.",
        ),
        ClassFeatureDef(
            id = "spiritualist_detect_undead",
            name = "Detect Undead (Sp)",
            description = "At will detect undead SLA (CL = spiritualist level).",
        ),
        ClassFeatureDef(
            id = "spiritualist_phantom_recall",
            name = "Phantom Recall (Su)",
            description = "Swift/immediate: call manifested phantom adjacent or into consciousness (as dimension door). " +
                "1/day at 6th, +1/day per 4 levels thereafter (2@10, 3@14, 4@18).",
        ),
        ClassFeatureDef(
            id = "spiritualist_calm_spirit",
            name = "Calm Spirit (Sp)",
            description = "Calm spirit SLA 1/day at 7th, +1/day every 4 levels (2@11, 3@15, 4@19).",
        ),
        ClassFeatureDef(
            id = "spiritualist_see_invisibility",
            name = "See Invisibility (Sp)",
            description = "See invisibility 1/day as SLA (duration 10 minutes).",
        ),
        ClassFeatureDef(
            id = "spiritualist_fused_consciousness",
            name = "Fused Consciousness (Su)",
            description = "Always gain bonded senses while phantom manifested; gain focus skill ranks and mind-affecting bonus even while manifested; " +
                "may shunt mind-affecting while manifested (phantom returns to consciousness).",
        ),
        ClassFeatureDef(
            id = "spiritualist_greater_spiritual_interference",
            name = "Greater Spiritual Interference (Ex or Su)",
            description = "Allies within ectoplasmic phantom reach gain +2 shield AC and +2 saves; spiritualist bonuses rise to +4. " +
                "Incorporeal: allies +2 vs mind-affecting within 30 ft; spiritualist +4.",
        ),
        ClassFeatureDef(
            id = "spiritualist_spiritual_bond",
            name = "Spiritual Bond (Su)",
            description = "While phantom has 1+ HP, damage that would drop spiritualist below 0 transfers to phantom first.",
        ),
        ClassFeatureDef(
            id = "spiritualist_call_spirit",
            name = "Call Spirit (Sp)",
            description = "Call spirit 1/day as a spell-like ability.",
        ),
        ClassFeatureDef(
            id = "spiritualist_dual_bond",
            name = "Dual Bond (Su)",
            description = "Bonded manifestation rounds/day = 3 + twice spiritualist level.",
        ),
        ClassFeatureDef(
            id = "spiritualist_empowered_consciousness",
            name = "Empowered Consciousness (Su)",
            description = "While phantom confined: immune to mind-affecting and possession effects. " +
                "Alternate capstone Potent Phantom: gain a second emotional focus.",
        ),
        ClassFeatureDef(
            id = "spiritualist_potent_phantom",
            name = "Potent Phantom (Su)",
            description = "Alternate 20th-level capstone: phantom gains a second emotional focus (skills and powers).",
        ),
    ) + SpiritualistEmotionalFoci.powerFeatures + SpiritualistArchetypes.features

    val effects: List<EffectDef> = listOf(
        EffectDef(
            id = BONDED_MANIFESTATION_ECTO_EFFECT,
            name = "Bonded Manifestation (Ectoplasmic)",
            source = "Spiritualist",
            description = "Ectoplasmic bonded manifestation active: +4 shield AC (base).",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 4, bonusType = BonusType.SHIELD),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 4, bonusType = BonusType.SHIELD),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 4, bonusType = BonusType.SHIELD),
            ),
        ),
        EffectDef(
            id = BONDED_MANIFESTATION_INCORP_EFFECT,
            name = "Bonded Manifestation (Incorporeal)",
            source = "Spiritualist",
            description = "Incorporeal bonded manifestation: concealment vs ranged; higher levels add ghost touch/invisibility/incorporeal.",
            modifiers = emptyList(),
        ),
        EffectDef(
            id = PHANTOM_MANIFESTED_EFFECT,
            name = "Phantom Fully Manifested",
            source = "Spiritualist",
            description = "Phantom is fully manifested (not confined). Shared consciousness bonuses off unless fused consciousness.",
            modifiers = emptyList(),
        ),
        EffectDef(
            id = SHARED_CONSCIOUSNESS_ACTIVE,
            name = "Shared Consciousness",
            source = "Spiritualist",
            description = "Phantom confined: mind-affecting save bonus active.",
            modifiers = listOf(
                StatModifier(
                    StatTarget.SAVE_WILL, 4, bonusType = BonusType.UNTYPED,
                    condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL,
                ),
            ),
        ),
    )

    val potentPhantomOption = SelectableOptionDef(
        id = POTENT_PHANTOM_OPTION,
        poolId = POTENT_PHANTOM_POOL,
        name = "Potent Phantom (Alternate Capstone)",
        description = "Replace Empowered Consciousness immunity with a second emotional focus on the phantom.",
    )

    val selectableOptions: List<SelectableOptionDef> =
        SpiritualistEmotionalFoci.allSelectableOptions + listOf(potentPhantomOption)
}

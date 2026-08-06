package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.BabProgression
import com.grimlore.app.model.CasterTradition
import com.grimlore.app.model.CasterType
import com.grimlore.app.model.ClassDef
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.EffectDef
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SelectionGrant
import com.grimlore.app.model.WeaponProficiency

/**
 * Psychic (Occult Adventures) full mechanical package.
 * Source: https://www.d20pfsrd.com/alternative-rule-systems/paizo-rules-systems/occult-adventures/occult-classes/psychic/
 */
object PsychicClass {
    const val DARK_HALF_EFFECT_ID = "psychic_dark_half"
    const val PSYCHIC_RAGE_EFFECT_ID = "psychic_ferocity_rage"
    const val RIVETHUN_METAMORPHOSIS_STR_EFFECT_ID = "psychic_rivethun_metamorphosis_str"
    const val RIVETHUN_METAMORPHOSIS_DEX_EFFECT_ID = "psychic_rivethun_metamorphosis_dex"
    const val RIVETHUN_METAMORPHOSIS_CON_EFFECT_ID = "psychic_rivethun_metamorphosis_con"
    const val SHADOW_CONCEALMENT_EFFECT_ID = "psychic_shadow_concealment"
    const val SHADOW_TOTAL_CONCEALMENT_EFFECT_ID = "psychic_shadow_total_concealment"
    const val SHADOW_ADUMBRATION_EFFECT_ID = "psychic_shadow_adumbration"
    const val REMADE_SELF_SELECTION = "psychic_remade_self_choice"
    const val REMADE_SELF_POOL = "psychic_remade_self"

    val classDef = ClassDef(
        id = "psychic",
        name = "Psychic",
        hitDie = 6,
        babProgression = BabProgression.HALF,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 2,
        classSkills = setOf(
            "bluff", "craft", "diplomacy", "fly", "intimidate",
            "knowledge_arcana", "knowledge_dungeoneering", "knowledge_engineering",
            "knowledge_geography", "knowledge_history", "knowledge_local", "knowledge_nature",
            "knowledge_nobility", "knowledge_planes", "knowledge_religion",
            "linguistics", "perception", "profession", "sense_motive", "spellcraft",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        armorProficiencyCategories = emptySet(),
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.INT,
        casterTradition = CasterTradition.OTHER,
        spellsPerDayTable = SpellcastingProgressions.psychicNineLevel,
        spellList = PsychicSpellList.spellIds,
        classFeaturesByLevel = mapOf(
            1 to listOf(
                "psychic_psychic_discipline",
                "psychic_discipline_power",
                "psychic_discipline_spell",
                "psychic_knacks",
                "psychic_phrenic_amplification",
                "psychic_phrenic_pool",
                "psychic_spellcasting",
            ),
            2 to listOf("psychic_detect_thoughts"),
            3 to listOf("psychic_phrenic_amplification"),
            4 to listOf("psychic_discipline_spell"),
            5 to listOf("psychic_discipline_power"),
            6 to listOf("psychic_discipline_spell"),
            7 to listOf("psychic_phrenic_amplification"),
            8 to listOf("psychic_discipline_spell"),
            9 to listOf("psychic_telepathic_bond"),
            10 to listOf("psychic_discipline_spell"),
            11 to listOf("psychic_major_amplifications", "psychic_phrenic_amplification"),
            12 to listOf("psychic_discipline_spell"),
            13 to listOf("psychic_discipline_power"),
            14 to listOf("psychic_discipline_spell"),
            15 to listOf("psychic_phrenic_amplification"),
            16 to listOf("psychic_discipline_spell"),
            17 to listOf("psychic_telepathy"),
            18 to listOf("psychic_discipline_spell"),
            19 to listOf("psychic_phrenic_amplification"),
            20 to listOf("psychic_remade_self"),
        ),
        selectionGrantsByLevel = mapOf(
            1 to listOf(
                SelectionGrant(
                    PsychicDisciplines.DISCIPLINE_SELECTION,
                    setOf(PsychicDisciplines.DISCIPLINE_POOL),
                    "Psychic Discipline",
                    sourceFeatureId = "psychic_psychic_discipline",
                ),
                SelectionGrant(
                    PsychicAmplifications.SELECTION,
                    setOf(PsychicAmplifications.POOL, PsychicAmplifications.MAJOR_POOL),
                    "Phrenic Amplification",
                    sourceFeatureId = "psychic_phrenic_amplification",
                ),
            ),
            3 to listOf(
                SelectionGrant(
                    PsychicAmplifications.SELECTION,
                    setOf(PsychicAmplifications.POOL, PsychicAmplifications.MAJOR_POOL),
                    "Phrenic Amplification",
                    sourceFeatureId = "psychic_phrenic_amplification",
                ),
            ),
            7 to listOf(
                SelectionGrant(
                    PsychicAmplifications.SELECTION,
                    setOf(PsychicAmplifications.POOL, PsychicAmplifications.MAJOR_POOL),
                    "Phrenic Amplification",
                    sourceFeatureId = "psychic_phrenic_amplification",
                ),
            ),
            11 to listOf(
                SelectionGrant(
                    PsychicAmplifications.SELECTION,
                    setOf(PsychicAmplifications.POOL, PsychicAmplifications.MAJOR_POOL),
                    "Phrenic Amplification",
                    sourceFeatureId = "psychic_phrenic_amplification",
                ),
            ),
            15 to listOf(
                SelectionGrant(
                    PsychicAmplifications.SELECTION,
                    setOf(PsychicAmplifications.POOL, PsychicAmplifications.MAJOR_POOL),
                    "Phrenic Amplification",
                    sourceFeatureId = "psychic_phrenic_amplification",
                ),
            ),
            19 to listOf(
                SelectionGrant(
                    PsychicAmplifications.SELECTION,
                    setOf(PsychicAmplifications.POOL, PsychicAmplifications.MAJOR_POOL),
                    "Phrenic Amplification",
                    sourceFeatureId = "psychic_phrenic_amplification",
                ),
            ),
            20 to listOf(
                SelectionGrant(
                    REMADE_SELF_SELECTION,
                    setOf(REMADE_SELF_POOL),
                    "Remade Self Constant SLA",
                    sourceFeatureId = "psychic_remade_self",
                ),
            ),
        ),
    )

    val remadeSelfOptions = listOf(
        "arcane_sight", "fly", "haste", "heroism", "nondetection", "tongues",
    ).map { spell ->
        com.grimlore.app.model.SelectableOptionDef(
            id = "psychic_remade_self_$spell",
            poolId = REMADE_SELF_POOL,
            name = "Remade Self: ${spell.replace('_', ' ')}",
            description = "Constant spell-like ability: $spell. While active, link one 1-point amplification free when casting psychic spells.",
        )
    }

    val features: List<ClassFeatureDef> = listOf(
        ClassFeatureDef(
            id = "psychic_psychic_discipline",
            name = "Psychic Discipline",
            description = "At 1st level choose a psychic discipline. It grants powers at 1st, 5th, and 13th; " +
                "bonus spells at 1st and every even level from 4th to 18th; and determines whether phrenic pool " +
                "uses Wisdom or Charisma. Selection pool: psychic_discipline.",
        ),
        ClassFeatureDef(
            id = "psychic_discipline_power",
            name = "Discipline Power",
            description = "Gain the discipline power for your selected discipline at this level " +
                "(injected as psychic_<discipline>_* feature ids).",
        ),
        ClassFeatureDef(
            id = "psychic_discipline_spell",
            name = "Discipline Spell",
            description = "Add the discipline bonus spell for this level to spells known " +
                "(via discipline option grantedSpellsByLevel at 1/4/6/8/10/12/14/16/18).",
        ),
        ClassFeatureDef(
            id = "psychic_knacks",
            name = "Knacks",
            description = "0-level psychic spells (knacks) do not consume spell slots and may be cast at will. " +
                "Begin play with four knacks known.",
        ),
        ClassFeatureDef(
            id = "psychic_phrenic_pool",
            name = "Phrenic Pool (Su)",
            description = "Pool = half psychic level + Wis or Cha modifier (by discipline). " +
                "Replenishes after 8 hours rest. Spend points to power phrenic amplifications. " +
                "Tracked as psychic_phrenic_pool.",
        ),
        ClassFeatureDef(
            id = "psychic_spellcasting",
            name = "Spellcasting",
            description = "Cast psychic spells spontaneously (Int-based). Full 9-level progression. " +
                "Psychic magic uses thought and emotion components instead of verbal/somatic.",
        ),
        ClassFeatureDef(
            id = "psychic_detect_thoughts",
            name = "Detect Thoughts (Sp)",
            description = "1/day detect thoughts SLA; may expend a 1st+ spell slot to cast it. " +
                "If known as a spell, may replace it with another 1st-level spell.",
        ),
        ClassFeatureDef(
            id = "psychic_telepathic_bond",
            name = "Telepathic Bond (Sp)",
            description = "1/day telepathic bond SLA (must include yourself); may expend a 4th+ slot to cast it.",
        ),
        ClassFeatureDef(
            id = "psychic_telepathy",
            name = "Telepathy (Su)",
            description = "Mentally communicate with any creature within 100 feet that has a language.",
        ),
        ClassFeatureDef(
            id = "psychic_remade_self",
            name = "Remade Self (Sp)",
            description = "Choose arcane sight, fly, haste, heroism, nondetection, or tongues as a constant SLA. " +
                "While active, may link one 1-point amplification free when casting. Selection: psychic_remade_self_choice.",
        ),
    ) + PsychicAmplifications.features + PsychicDisciplines.powerFeatures + PsychicArchetypes.features

    val effects: List<EffectDef> = listOf(
        EffectDef(
            id = DARK_HALF_EFFECT_ID,
            name = "Dark Half",
            source = "Abomination Discipline",
            description = "Abomination dark half active: +1 spell DCs (table), +2 morale Will, fear immunity.",
            modifiers = listOf(
                com.grimlore.app.model.StatModifier(com.grimlore.app.model.StatTarget.SAVE_WILL, 2, bonusType = com.grimlore.app.model.BonusType.MORALE),
                com.grimlore.app.model.StatModifier(com.grimlore.app.model.StatTarget.SPELL_DC, 1),
            ),
        ),
        EffectDef(
            id = PSYCHIC_RAGE_EFFECT_ID,
            name = "Psychic Rage",
            source = "Ferocity Discipline",
            description = "Ferocity psychic rage: +2 morale Str, -2 AC.",
            modifiers = listOf(
                com.grimlore.app.model.StatModifier(com.grimlore.app.model.StatTarget.ABILITY_STR, 2, bonusType = com.grimlore.app.model.BonusType.MORALE),
                com.grimlore.app.model.StatModifier(com.grimlore.app.model.StatTarget.ARMOR_CLASS, -2),
                com.grimlore.app.model.StatModifier(com.grimlore.app.model.StatTarget.TOUCH_ARMOR_CLASS, -2),
                com.grimlore.app.model.StatModifier(com.grimlore.app.model.StatTarget.FLAT_FOOTED_ARMOR_CLASS, -2),
            ),
        ),
        EffectDef(
            id = RIVETHUN_METAMORPHOSIS_STR_EFFECT_ID,
            name = "Rivethun Metamorphosis — Strength",
            source = "Rivethun Discipline",
            description = "Metamorphosed form; engine applies the level-scaled enhancement bonus to Strength and suppresses Agitating Cognizance's extra phrenic point.",
        ),
        EffectDef(
            id = RIVETHUN_METAMORPHOSIS_DEX_EFFECT_ID,
            name = "Rivethun Metamorphosis — Dexterity",
            source = "Rivethun Discipline",
            description = "Metamorphosed form; engine applies the level-scaled enhancement bonus to Dexterity and suppresses Agitating Cognizance's extra phrenic point.",
        ),
        EffectDef(
            id = RIVETHUN_METAMORPHOSIS_CON_EFFECT_ID,
            name = "Rivethun Metamorphosis — Constitution",
            source = "Rivethun Discipline",
            description = "Metamorphosed form; engine applies the level-scaled enhancement bonus to Constitution and suppresses Agitating Cognizance's extra phrenic point.",
        ),
        EffectDef(
            id = SHADOW_CONCEALMENT_EFFECT_ID,
            name = "Shadow Dark Defense — Concealment",
            source = "Shadow Discipline",
            description = "+2 deflection AC against attacks for which you have concealment.",
            modifiers = listOf(
                com.grimlore.app.model.StatModifier(com.grimlore.app.model.StatTarget.ARMOR_CLASS, 2, bonusType = com.grimlore.app.model.BonusType.DEFLECTION),
                com.grimlore.app.model.StatModifier(com.grimlore.app.model.StatTarget.TOUCH_ARMOR_CLASS, 2, bonusType = com.grimlore.app.model.BonusType.DEFLECTION),
                com.grimlore.app.model.StatModifier(com.grimlore.app.model.StatTarget.FLAT_FOOTED_ARMOR_CLASS, 2, bonusType = com.grimlore.app.model.BonusType.DEFLECTION),
            ),
        ),
        EffectDef(
            id = SHADOW_TOTAL_CONCEALMENT_EFFECT_ID,
            name = "Shadow Dark Defense — Total Concealment",
            source = "Shadow Discipline",
            description = "+4 deflection AC against attacks for which you have total concealment.",
            modifiers = listOf(
                com.grimlore.app.model.StatModifier(com.grimlore.app.model.StatTarget.ARMOR_CLASS, 4, bonusType = com.grimlore.app.model.BonusType.DEFLECTION),
                com.grimlore.app.model.StatModifier(com.grimlore.app.model.StatTarget.TOUCH_ARMOR_CLASS, 4, bonusType = com.grimlore.app.model.BonusType.DEFLECTION),
                com.grimlore.app.model.StatModifier(com.grimlore.app.model.StatTarget.FLAT_FOOTED_ARMOR_CLASS, 4, bonusType = com.grimlore.app.model.BonusType.DEFLECTION),
            ),
        ),
        EffectDef(
            id = SHADOW_ADUMBRATION_EFFECT_ID,
            name = "Shadow Adumbration",
            source = "Shadow Discipline",
            description = "Enable while within 10 feet of another shadow and outside bright light; engine applies half psychic level to Stealth.",
        ),
    )

    val selectableOptions = PsychicDisciplines.allSelectableOptions +
        PsychicAmplifications.all + remadeSelfOptions
}

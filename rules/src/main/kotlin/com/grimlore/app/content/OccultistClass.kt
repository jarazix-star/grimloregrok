package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.BabProgression
import com.grimlore.app.model.CasterTradition
import com.grimlore.app.model.CasterType
import com.grimlore.app.model.ClassDef
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SelectionGrant
import com.grimlore.app.model.WeaponProficiency

/**
 * Occultist (Occult Adventures) mechanical package.
 * Mental focus pool + implement schools + focus powers.
 * Sources: d20pfsrd OA occultist; PCGen oa_abilities_class implement focus keys.
 */
object OccultistClass {
    val classDef = ClassDef(
        id = "occultist",
        name = "Occultist",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "appraise", "craft", "diplomacy", "disable_device", "disguise", "fly",
            "knowledge_arcana", "knowledge_engineering", "knowledge_history", "knowledge_planes",
            "knowledge_religion", "linguistics", "perception", "profession", "sense_motive",
            "sleight_of_hand", "spellcraft", "use_magic_device",
        ),
        // d20pfsrd: simple and martial weapons
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.SHIELD),
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.INT,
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
        classFeaturesByLevel = mapOf(
            1 to listOf(
                "occultist_focus_powers", "occultist_implements", "occultist_knacks",
                "occultist_mental_focus", "occultist_spellcasting",
            ),
            2 to listOf("occultist_implements", "occultist_magic_item_skill", "occultist_object_reading"),
            3 to listOf("occultist_focus_power"),
            4 to listOf("occultist_shift_focus"),
            5 to listOf("occultist_aura_sight", "occultist_focus_power"),
            6 to listOf("occultist_implements"),
            7 to listOf("occultist_focus_power"),
            8 to listOf("occultist_magic_circles", "occultist_outside_contact"),
            9 to listOf("occultist_focus_power"),
            10 to listOf("occultist_implements"),
            11 to listOf("occultist_focus_power"),
            12 to listOf("occultist_binding_circles", "occultist_outside_contact"),
            13 to listOf("occultist_focus_power"),
            14 to listOf("occultist_implements"),
            15 to listOf("occultist_focus_power"),
            16 to listOf("occultist_fast_circles", "occultist_outside_contact"),
            17 to listOf("occultist_focus_power"),
            18 to listOf("occultist_implements"),
            19 to listOf("occultist_focus_power"),
            20 to listOf("occultist_implement_mastery", "occultist_outside_contact"),
        ),
        selectionGrantsByLevel = mapOf(
            1 to listOf(
                SelectionGrant(
                    OccultistImplements.IMPLEMENT_SELECTION,
                    setOf(OccultistImplements.IMPLEMENT_POOL),
                    "Implement School",
                    count = 2,
                    sourceFeatureId = "occultist_implements",
                ),
                SelectionGrant(
                    OccultistImplements.FOCUS_POWER_SELECTION,
                    setOf(OccultistImplements.FOCUS_POWER_POOL),
                    "Focus Power",
                    sourceFeatureId = "occultist_focus_powers",
                ),
                SelectionGrant(
                    OccultistImplements.PHYSICAL_ENHANCEMENT_SELECTION,
                    setOf(OccultistImplements.PHYSICAL_ENHANCEMENT_POOL),
                    "Physical Enhancement Ability (used only with a transmutation implement)",
                    sourceFeatureId = "occultist_implements",
                ),
            ),
            2 to listOf(
                SelectionGrant(
                    OccultistImplements.IMPLEMENT_SELECTION,
                    setOf(OccultistImplements.IMPLEMENT_POOL),
                    "Implement School",
                    sourceFeatureId = "occultist_implements",
                ),
            ),
            3 to listOf(
                SelectionGrant(
                    OccultistImplements.FOCUS_POWER_SELECTION,
                    setOf(OccultistImplements.FOCUS_POWER_POOL),
                    "Focus Power",
                    sourceFeatureId = "occultist_focus_power",
                ),
            ),
            5 to listOf(
                SelectionGrant(
                    OccultistImplements.FOCUS_POWER_SELECTION,
                    setOf(OccultistImplements.FOCUS_POWER_POOL),
                    "Focus Power",
                    sourceFeatureId = "occultist_focus_power",
                ),
            ),
            6 to listOf(
                SelectionGrant(
                    OccultistImplements.IMPLEMENT_SELECTION,
                    setOf(OccultistImplements.IMPLEMENT_POOL),
                    "Implement School",
                    sourceFeatureId = "occultist_implements",
                ),
            ),
            7 to listOf(
                SelectionGrant(
                    OccultistImplements.FOCUS_POWER_SELECTION,
                    setOf(OccultistImplements.FOCUS_POWER_POOL),
                    "Focus Power",
                    sourceFeatureId = "occultist_focus_power",
                ),
            ),
            9 to listOf(
                SelectionGrant(
                    OccultistImplements.FOCUS_POWER_SELECTION,
                    setOf(OccultistImplements.FOCUS_POWER_POOL),
                    "Focus Power",
                    sourceFeatureId = "occultist_focus_power",
                ),
            ),
            10 to listOf(
                SelectionGrant(
                    OccultistImplements.IMPLEMENT_SELECTION,
                    setOf(OccultistImplements.IMPLEMENT_POOL),
                    "Implement School",
                    sourceFeatureId = "occultist_implements",
                ),
            ),
            11 to listOf(
                SelectionGrant(
                    OccultistImplements.FOCUS_POWER_SELECTION,
                    setOf(OccultistImplements.FOCUS_POWER_POOL),
                    "Focus Power",
                    sourceFeatureId = "occultist_focus_power",
                ),
            ),
            13 to listOf(
                SelectionGrant(
                    OccultistImplements.FOCUS_POWER_SELECTION,
                    setOf(OccultistImplements.FOCUS_POWER_POOL),
                    "Focus Power",
                    sourceFeatureId = "occultist_focus_power",
                ),
            ),
            14 to listOf(
                SelectionGrant(
                    OccultistImplements.IMPLEMENT_SELECTION,
                    setOf(OccultistImplements.IMPLEMENT_POOL),
                    "Implement School",
                    sourceFeatureId = "occultist_implements",
                ),
            ),
            15 to listOf(
                SelectionGrant(
                    OccultistImplements.FOCUS_POWER_SELECTION,
                    setOf(OccultistImplements.FOCUS_POWER_POOL),
                    "Focus Power",
                    sourceFeatureId = "occultist_focus_power",
                ),
            ),
            17 to listOf(
                SelectionGrant(
                    OccultistImplements.FOCUS_POWER_SELECTION,
                    setOf(OccultistImplements.FOCUS_POWER_POOL),
                    "Focus Power",
                    sourceFeatureId = "occultist_focus_power",
                ),
            ),
            18 to listOf(
                SelectionGrant(
                    OccultistImplements.IMPLEMENT_SELECTION,
                    setOf(OccultistImplements.IMPLEMENT_POOL),
                    "Implement School",
                    sourceFeatureId = "occultist_implements",
                ),
            ),
            19 to listOf(
                SelectionGrant(
                    OccultistImplements.FOCUS_POWER_SELECTION,
                    setOf(OccultistImplements.FOCUS_POWER_POOL),
                    "Focus Power",
                    sourceFeatureId = "occultist_focus_power",
                ),
            ),
            20 to listOf(
                SelectionGrant(
                    OccultistImplements.IMPLEMENT_MASTERY_SELECTION,
                    setOf(OccultistImplements.IMPLEMENT_MASTERY_POOL),
                    "Implement Mastery",
                    sourceFeatureId = "occultist_implement_mastery",
                ),
            ),
        ),
    )

    val features: List<ClassFeatureDef> = listOf(
        ClassFeatureDef("occultist_spellcasting", "Spellcasting", "Spontaneous psychic spells (Int), 6-level progression. Spells known tied to implement schools."),
        ClassFeatureDef("occultist_knacks", "Knacks", "0-level spells at will from implement schools."),
        ClassFeatureDef("occultist_implements", "Implements (Su)", "Choose two implement schools at 1st level, another at 2nd, then every 4 levels. Each school grants its resonant power and base focus power. Selection: occultist_implement_choice."),
        ClassFeatureDef("occultist_mental_focus", "Mental Focus (Su)", "Pool = level + Int mod. Invest into implements each day for resonant powers; spend for focus powers."),
        ClassFeatureDef("occultist_focus_powers", "Focus Powers (Su)", "Learn focus powers (base from implements + extras). DCs 10 + ½ level + Int."),
        ClassFeatureDef("occultist_focus_power", "Focus Power", "Gain an additional focus power."),
        ClassFeatureDef("occultist_magic_item_skill", "Magic Item Skill (Ex)", "+½ occultist level on Use Magic Device checks."),
        ClassFeatureDef("occultist_object_reading", "Object Reading (Su)", "Read psychic impressions from objects (psychometry)."),
        ClassFeatureDef("occultist_shift_focus", "Shift Focus (Su)", "Move mental focus between implements (losing some points)."),
        ClassFeatureDef("occultist_aura_sight", "Aura Sight (Sp)", "Read auras as the spell-like ability."),
        ClassFeatureDef("occultist_magic_circles", "Magic Circles (Su)", "Create magic circles with focus."),
        ClassFeatureDef("occultist_outside_contact", "Outside Contact (Su)", "Contact outsiders; improve binding options as you level."),
        ClassFeatureDef("occultist_binding_circles", "Binding Circles (Su)", "Improved planar binding circles."),
        ClassFeatureDef("occultist_fast_circles", "Fast Circles (Su)", "Create circles more quickly."),
        ClassFeatureDef("occultist_implement_mastery", "Implement Mastery (Su)", "Master one selected implement school: +4 focus-power DC, treat occultist level as 4 higher for its effects and durations, gain 4 school-locked mental focus, and add 20 hardness while focus remains invested."),
    )

    val selectableOptions = OccultistImplements.allSelectableOptions
}

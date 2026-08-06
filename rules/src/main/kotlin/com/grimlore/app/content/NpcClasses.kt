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
import com.grimlore.app.model.WeaponProficiency

/**
 * Core NPC classes (adept, aristocrat, commoner, expert, warrior).
 * Sources: https://www.d20pfsrd.com/classes/npc-classes/
 */
object NpcClasses {
    private val adeptSpells: Map<Int, Map<Int, Int>> = mapOf(
        1 to mapOf(0 to 3, 1 to 1),
        2 to mapOf(0 to 3, 1 to 1),
        3 to mapOf(0 to 3, 1 to 2),
        4 to mapOf(0 to 3, 1 to 2, 2 to 0),
        5 to mapOf(0 to 3, 1 to 2, 2 to 1),
        6 to mapOf(0 to 3, 1 to 2, 2 to 1),
        7 to mapOf(0 to 3, 1 to 3, 2 to 2),
        8 to mapOf(0 to 3, 1 to 3, 2 to 2, 3 to 0),
        9 to mapOf(0 to 3, 1 to 3, 2 to 2, 3 to 1),
        10 to mapOf(0 to 3, 1 to 3, 2 to 2, 3 to 1),
        11 to mapOf(0 to 3, 1 to 3, 2 to 3, 3 to 2),
        12 to mapOf(0 to 3, 1 to 3, 2 to 3, 3 to 2, 4 to 0),
        13 to mapOf(0 to 3, 1 to 3, 2 to 3, 3 to 2, 4 to 1),
        14 to mapOf(0 to 3, 1 to 3, 2 to 3, 3 to 2, 4 to 1),
        15 to mapOf(0 to 3, 1 to 3, 2 to 3, 3 to 3, 4 to 2),
        16 to mapOf(0 to 3, 1 to 3, 2 to 3, 3 to 3, 4 to 2, 5 to 0),
        17 to mapOf(0 to 3, 1 to 3, 2 to 3, 3 to 3, 4 to 2, 5 to 1),
        18 to mapOf(0 to 3, 1 to 3, 2 to 3, 3 to 3, 4 to 2, 5 to 1),
        19 to mapOf(0 to 3, 1 to 3, 2 to 3, 3 to 3, 4 to 3, 5 to 2),
        20 to mapOf(0 to 3, 1 to 3, 2 to 3, 3 to 3, 4 to 3, 5 to 2),
    )

    val adept = ClassDef(
        id = "adept",
        name = "Adept",
        hitDie = 6,
        babProgression = BabProgression.HALF,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 2,
        classSkills = setOf(
            "craft", "handle_animal", "heal", "knowledge_arcana", "knowledge_dungeoneering",
            "knowledge_engineering", "knowledge_geography", "knowledge_history", "knowledge_local",
            "knowledge_nature", "knowledge_nobility", "knowledge_planes", "knowledge_religion",
            "profession", "spellcraft", "survival",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        casterType = CasterType.PREPARED,
        spellcastingAbility = Ability.WIS,
        casterTradition = CasterTradition.DIVINE,
        spellsPerDayTable = adeptSpells,
        classFeaturesByLevel = mapOf(
            1 to listOf("adept_spells"),
            2 to listOf("adept_summon_familiar"),
        ),
    )

    val aristocrat = ClassDef(
        id = "aristocrat",
        name = "Aristocrat",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "appraise", "bluff", "craft", "diplomacy", "disguise", "handle_animal", "intimidate",
            "knowledge_history", "knowledge_local", "knowledge_nobility", "linguistics",
            "perception", "perform", "profession", "ride", "sense_motive", "swim", "survival",
        ) + CoreSkills.knowledgeIds,
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        armorProficiencyCategories = setOf(
            ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.HEAVY, ArmorProficiency.SHIELD,
        ),
        classFeaturesByLevel = mapOf(
            1 to listOf("aristocrat_proficiencies"),
        ),
    )

    val commoner = ClassDef(
        id = "commoner",
        name = "Commoner",
        hitDie = 6,
        babProgression = BabProgression.HALF,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        skillPointsPerLevel = 2,
        classSkills = setOf("climb", "craft", "handle_animal", "perception", "profession", "ride", "swim"),
        // Simple weapons only via feature (one simple weapon proficiency by book).
        classFeaturesByLevel = mapOf(
            1 to listOf("commoner_simple_weapon"),
        ),
    )

    val expert = ClassDef(
        id = "expert",
        name = "Expert",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 6,
        // Expert picks any 10 skills as class skills — modeled as empty set + feature grant note.
        classSkills = emptySet(),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT),
        classFeaturesByLevel = mapOf(
            1 to listOf("expert_class_skills"),
        ),
    )

    val warrior = ClassDef(
        id = "warrior",
        name = "Warrior",
        hitDie = 10,
        babProgression = BabProgression.FULL,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        skillPointsPerLevel = 2,
        classSkills = setOf(
            "climb", "craft", "handle_animal", "intimidate", "profession", "ride", "swim",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        armorProficiencyCategories = setOf(
            ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.HEAVY, ArmorProficiency.SHIELD,
        ),
        towerShieldProficient = true,
        classFeaturesByLevel = mapOf(
            1 to listOf("warrior_proficiencies"),
        ),
    )

    val all: List<ClassDef> = listOf(adept, aristocrat, commoner, expert, warrior)

    val features: List<ClassFeatureDef> = listOf(
        ClassFeatureDef(
            id = "adept_spells",
            name = "Spells",
            description = "An adept casts divine spells from the adept spell list, prepared with Wisdom. " +
                "Cannot spontaneously convert prepared spells to cure/inflict. Spells-per-day table is on ClassDef.",
        ),
        ClassFeatureDef(
            id = "adept_summon_familiar",
            name = "Summon Familiar",
            description = "At 2nd level, an adept can call a familiar, as a wizard using the arcane bond (familiar) ability.",
        ),
        ClassFeatureDef(
            id = "aristocrat_proficiencies",
            name = "Weapon and Armor Proficiency",
            description = "Aristocrats are proficient with all simple and martial weapons and with all armor " +
                "(heavy, medium, and light) and shields (including tower shields).",
        ),
        ClassFeatureDef(
            id = "commoner_simple_weapon",
            name = "Weapon and Armor Proficiency",
            description = "The commoner is proficient with one simple weapon. He is not proficient with any other " +
                "weapons, nor is he proficient with any type of armor or shield.",
        ),
        ClassFeatureDef(
            id = "expert_class_skills",
            name = "Class Skills",
            description = "The expert can choose any ten skills to be class skills. Proficient with simple weapons " +
                "and light armor.",
            // Editor should present a 10-skill pick; structural skill ranks still use skillPointsPerLevel.
        ),
        ClassFeatureDef(
            id = "warrior_proficiencies",
            name = "Weapon and Armor Proficiency",
            description = "Warriors are proficient with all simple and martial weapons and with all armor " +
                "(heavy, medium, and light) and shields (including tower shields).",
        ),
    )
}

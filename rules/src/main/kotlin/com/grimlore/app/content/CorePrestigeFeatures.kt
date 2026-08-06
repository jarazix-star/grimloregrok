package com.grimlore.app.content

import com.grimlore.app.model.ClassFeatureDef

/** Readable Core prestige feature definitions promoted as their mechanics are implemented. */
object CorePrestigeFeatures {
    val dragonDisciple: List<ClassFeatureDef> = listOf(
        ClassFeatureDef("dragon_disciple_blood_of_dragons", "Blood of Dragons", "Dragon Disciple levels stack with Sorcerer levels for draconic bloodline powers; without Sorcerer levels, gain those powers using Dragon Disciple level."),
        ClassFeatureDef("dragon_disciple_natural_armor_1", "Natural Armor Increase", "+1 stacking natural armor at 1st level."),
        ClassFeatureDef("dragon_disciple_ability_boost_str", "Ability Boost (Strength)", "+2 Strength at 2nd level."),
        ClassFeatureDef("dragon_disciple_bloodline_feat", "Bloodline Feat", "Choose a feat from the draconic bloodline bonus-feat list."),
        ClassFeatureDef("dragon_disciple_dragon_bite", "Dragon Bite", "While draconic claws are active, gain a primary bite adding 1-1/2 Strength; it gains 1d6 energy damage at 6th."),
        ClassFeatureDef("dragon_disciple_breath_weapon", "Breath Weapon", "Gain the draconic bloodline breath weapon even before its normal bloodline level."),
        ClassFeatureDef("dragon_disciple_ability_boost_str_2", "Ability Boost (Strength)", "+2 Strength at 4th level."),
        ClassFeatureDef("dragon_disciple_natural_armor_2", "Natural Armor Increase", "Natural armor increases by another +1 at 4th level."),
        ClassFeatureDef("dragon_disciple_blindsense_30", "Blindsense", "Gain blindsense 30 feet at 5th level."),
        ClassFeatureDef("dragon_disciple_bloodline_feat_2", "Bloodline Feat", "Choose a second feat from the draconic bloodline bonus-feat list."),
        ClassFeatureDef("dragon_disciple_ability_boost_con", "Ability Boost (Constitution)", "+2 Constitution at 6th level."),
        ClassFeatureDef("dragon_disciple_dragon_form_1_day", "Dragon Form", "Use form of the dragon I once per day at 7th level."),
        ClassFeatureDef("dragon_disciple_natural_armor_3", "Natural Armor Increase", "Natural armor increases by another +1 at 7th level."),
        ClassFeatureDef("dragon_disciple_ability_boost_int", "Ability Boost (Intelligence)", "+2 Intelligence at 8th level."),
        ClassFeatureDef("dragon_disciple_bloodline_feat_3", "Bloodline Feat", "Choose a third feat from the draconic bloodline bonus-feat list."),
        ClassFeatureDef("dragon_disciple_wings", "Wings", "Grow wings for a 90-foot fly speed with average maneuverability."),
        ClassFeatureDef("dragon_disciple_blindsense_60", "Blindsense", "Blindsense increases to 60 feet at 10th level."),
        ClassFeatureDef("dragon_disciple_dragon_form_2_day", "Greater Dragon Form", "Use form of the dragon II twice per day at 10th level."),
    )

    val all: List<ClassFeatureDef> = dragonDisciple
}

package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef

/**
 * Core Rulebook ranger combat styles plus all five Advanced Player's Guide expansions.
 * The chosen style grants one bonus-feat selection at 2nd, 6th, 10th, 14th, and 18th level.
 * Each option grants the real feat while bypassing its ordinary prerequisites, as the class
 * feature requires. CharacterSheetEngine suppresses these granted feats in heavy armor.
 */
object RangerCombatStyles {
    const val STYLE_POOL = "ranger_combat_style"
    const val STYLE_SELECTION = "ranger_combat_style_choice"
    const val FEAT_POOL = "ranger_combat_style_feat"
    const val FEAT_SELECTION = "ranger_combat_style_feat_choice"

    private fun style(id: String, name: String, description: String) = SelectableOptionDef(
        id = "ranger_combat_style_$id",
        poolId = STYLE_POOL,
        name = name,
        description = "$description Benefits apply only in light, medium, or no armor.",
        prerequisites = listOf(Prerequisite.HasClassLevel("ranger", 2)),
    )

    val styles: List<SelectableOptionDef> = listOf(
        style("archery", "Archery", "Bow combat (Core Rulebook)."),
        style("two_weapon", "Two-Weapon Combat", "Two-weapon combat (Core Rulebook)."),
        style("crossbow", "Crossbow", "Crossbow combat (Advanced Player's Guide)."),
        style("mounted", "Mounted Combat", "Mounted combat (Advanced Player's Guide)."),
        style("natural_weapon", "Natural Weapon", "Natural attacks (Advanced Player's Guide)."),
        style("two_handed", "Two-Handed Weapon", "Two-handed weapons (Advanced Player's Guide)."),
        style("weapon_and_shield", "Weapon and Shield", "Weapon-and-shield combat (Advanced Player's Guide)."),
    )

    private fun styleFeat(
        styleKey: String,
        featId: String,
        name: String,
        minRangerLevel: Int,
    ) = SelectableOptionDef(
        id = "ranger_style_feat_${styleKey}_$featId",
        poolId = FEAT_POOL,
        name = name,
        description = "${styles.first { it.id == "ranger_combat_style_$styleKey" }.name} style ($minRangerLevel+).",
        grantedFeatIds = setOf(featId),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("ranger", minRangerLevel),
            Prerequisite.HasSelection("ranger_combat_style_$styleKey"),
        ),
    )

    val styleFeats: List<SelectableOptionDef> = buildList {
        // Core Rulebook: archery.
        add(styleFeat("archery", "far_shot", "Far Shot", 2))
        add(styleFeat("archery", "point_blank_shot", "Point-Blank Shot", 2))
        add(styleFeat("archery", "precise_shot", "Precise Shot", 2))
        add(styleFeat("archery", "rapid_shot", "Rapid Shot", 2))
        add(styleFeat("archery", "improved_precise_shot", "Improved Precise Shot", 6))
        add(styleFeat("archery", "manyshot", "Manyshot", 6))
        add(styleFeat("archery", "pinpoint_targeting", "Pinpoint Targeting", 10))
        add(styleFeat("archery", "shot_on_the_run", "Shot on the Run", 10))

        // Core Rulebook: two-weapon combat.
        add(styleFeat("two_weapon", "double_slice", "Double Slice", 2))
        add(styleFeat("two_weapon", "improved_shield_bash", "Improved Shield Bash", 2))
        add(styleFeat("two_weapon", "quick_draw", "Quick Draw", 2))
        add(styleFeat("two_weapon", "two_weapon_fighting", "Two-Weapon Fighting", 2))
        add(styleFeat("two_weapon", "improved_two_weapon_fighting", "Improved Two-Weapon Fighting", 6))
        add(styleFeat("two_weapon", "two_weapon_defense", "Two-Weapon Defense", 6))
        add(styleFeat("two_weapon", "greater_two_weapon_fighting", "Greater Two-Weapon Fighting", 10))
        add(styleFeat("two_weapon", "two_weapon_rend", "Two-Weapon Rend", 10))

        // Advanced Player's Guide p.124: crossbow.
        add(styleFeat("crossbow", "deadly_aim", "Deadly Aim", 2))
        add(styleFeat("crossbow", "combat_focused_shot_combat", "Focused Shot", 2))
        add(styleFeat("crossbow", "precise_shot", "Precise Shot", 2))
        add(styleFeat("crossbow", "rapid_reload", "Rapid Reload", 2))
        add(styleFeat("crossbow", "combat_crossbow_mastery_combat", "Crossbow Mastery", 6))
        add(styleFeat("crossbow", "improved_precise_shot", "Improved Precise Shot", 6))
        add(styleFeat("crossbow", "pinpoint_targeting", "Pinpoint Targeting", 10))
        add(styleFeat("crossbow", "shot_on_the_run", "Shot on the Run", 10))

        // Advanced Player's Guide p.124: mounted combat.
        add(styleFeat("mounted", "mounted_combat", "Mounted Combat", 2))
        add(styleFeat("mounted", "mounted_archery", "Mounted Archery", 2))
        add(styleFeat("mounted", "ride_by_attack", "Ride-By Attack", 2))
        add(styleFeat("mounted", "combat_trick_riding_combat", "Trick Riding", 2))
        add(styleFeat("mounted", "combat_mounted_shield_combat", "Mounted Shield", 6))
        add(styleFeat("mounted", "spirited_charge", "Spirited Charge", 6))
        add(styleFeat("mounted", "combat_mounted_skirmisher_combat", "Mounted Skirmisher", 10))
        add(styleFeat("mounted", "unseat", "Unseat", 10))

        // Advanced Player's Guide p.124: natural weapon.
        add(styleFeat("natural_weapon", "general_aspect_of_the_beast", "Aspect of the Beast", 2))
        add(styleFeat("natural_weapon", "monster_improved_natural_attack", "Improved Natural Attack", 2))
        add(styleFeat("natural_weapon", "combat_rending_claws_combat", "Rending Claws", 2))
        add(styleFeat("natural_weapon", "weapon_focus", "Weapon Focus", 2))
        add(styleFeat("natural_weapon", "combat_eldritch_claws", "Eldritch Claws", 6))
        add(styleFeat("natural_weapon", "vital_strike", "Vital Strike", 6))
        add(styleFeat("natural_weapon", "monster_multiattack_combat", "Multiattack", 10))
        add(styleFeat("natural_weapon", "improved_vital_strike", "Improved Vital Strike", 10))

        // Advanced Player's Guide p.124: two-handed weapon.
        add(styleFeat("two_handed", "cleave", "Cleave", 2))
        add(styleFeat("two_handed", "power_attack", "Power Attack", 2))
        add(styleFeat("two_handed", "combat_pushing_assault_combat", "Pushing Assault", 2))
        add(styleFeat("two_handed", "combat_shield_of_swings_combat", "Shield of Swings", 2))
        add(styleFeat("two_handed", "combat_furious_focus_combat", "Furious Focus", 6))
        add(styleFeat("two_handed", "great_cleave", "Great Cleave", 6))
        add(styleFeat("two_handed", "combat_dreadful_carnage_combat", "Dreadful Carnage", 10))
        add(styleFeat("two_handed", "improved_sunder", "Improved Sunder", 10))

        // Advanced Player's Guide p.124: weapon and shield.
        add(styleFeat("weapon_and_shield", "improved_shield_bash", "Improved Shield Bash", 2))
        add(styleFeat("weapon_and_shield", "shield_focus", "Shield Focus", 2))
        add(styleFeat("weapon_and_shield", "shield_slam", "Shield Slam", 2))
        add(styleFeat("weapon_and_shield", "two_weapon_fighting", "Two-Weapon Fighting", 2))
        add(styleFeat("weapon_and_shield", "combat_saving_shield_combat", "Saving Shield", 6))
        add(styleFeat("weapon_and_shield", "shield_master", "Shield Master", 6))
        add(styleFeat("weapon_and_shield", "combat_bashing_finish_combat", "Bashing Finish", 10))
        add(styleFeat("weapon_and_shield", "greater_shield_focus", "Greater Shield Focus", 10))
    }

    val all: List<SelectableOptionDef> = styles + styleFeats
}

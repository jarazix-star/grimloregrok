package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef

/** Reviewed Armor Master's Handbook and Weapon Master's Handbook fighter training catalogs. */
object FighterAdvancedTraining {
    const val ARMOR_POOL = "fighter_advanced_armor_training"
    const val WEAPON_POOL = "fighter_advanced_weapon_training"

    private fun armor(id: String, name: String, description: String) =
        SelectableOptionDef("fighter_aat_$id", ARMOR_POOL, name, description)

    private fun weapon(
        id: String,
        name: String,
        description: String,
        prerequisites: List<Prerequisite> = emptyList(),
    ) = SelectableOptionDef("fighter_awt_$id", WEAPON_POOL, name, description, prerequisites = prerequisites)

    val armorOptions = listOf(
        armor("adaptable_training", "Adaptable Training", "Use total BAB in place of ranks for one eligible skill and make it a class skill; may be chosen up to four times."),
        armor("armor_specialization", "Armor Specialization", "Choose one proficient armor type; while wearing it, add one-quarter fighter level to its armor bonus, subject to the light +3, medium +4, or heavy +5 cap."),
        armor("armored_confidence", "Armored Confidence", "While armored, gain a scaling bonus to Intimidate and half that amount to the DC to demoralize you."),
        armor("armored_juggernaut", "Armored Juggernaut", "Gain armor- and level-dependent DR/- while conscious and able to act; it stacks with adamantine armor but not other DR."),
        armor("armored_master", "Armored Master", "Gain one qualifying armor mastery or shield mastery feat."),
        armor("armored_sacrifice", "Armored Sacrifice", "As an immediate action, redirect otherwise incapacitating damage from yourself or an adjacent ally to worn armor or a wielded shield; 1/day, plus one use at fighter 11 and 19."),
        armor("armored_sprint", "Armored Sprint", "Gain Run; heavy armor counts one category lighter when determining run speed."),
        armor("critical_deflection", "Critical Deflection", "While wearing armor or using a shield, gain a scaling AC bonus against critical-confirmation rolls."),
        armor("master_armorer", "Master Armorer", "Use total BAB in place of Craft (armor) ranks and count as having Master Craftsman and Craft Magic Arms and Armor only when creating magic armor."),
        armor("quick_donning", "Quick Donning", "Don and remove armor faster, correct hastily donned armor, or temporarily trade part of its armor bonus for checks to escape restraints."),
        armor("steel_headbutt", "Steel Headbutt", "While wearing medium or heavy armor, add a helmet headbutt at BAB -5 to a full attack; damage depends on size and armor category."),
        armor("unmoving", "Unmoving", "Choose one maneuver other than sunder; while armored or using a shield, gain armor-dependent CMD against it."),
    )

    val weaponOptions = listOf(
        weapon("abundant_tactics", "Abundant Tactics", "Add the associated weapon-training bonus to the daily uses of one limited-use combat feat."),
        weapon("armed_bravery", "Armed Bravery", "Apply Bravery to all Will saves and add twice the Bravery bonus to the DC to demoralize you.", listOf(Prerequisite.HasClassFeature("fighter_bravery_1"))),
        weapon("combat_competence", "Combat Competence", "Reduce nonproficiency penalties with the associated group by its weapon-training bonus; become proficient when the penalty reaches 0."),
        weapon("combat_maneuver_defense", "Combat Maneuver Defense", "While wielding the associated group, apply its weapon-training bonus to CMD against every combat maneuver."),
        weapon("dazzling_intimidation", "Dazzling Intimidation", "Apply the associated weapon-training bonus to Intimidate, demoralize as a move action, and use Dazzling Display as a standard action."),
        weapon("defensive_weapon_training", "Defensive Weapon Training", "While wielding the associated group, gain a +1 shield bonus to AC (+2 when its training bonus reaches +4), plus half the weapon's enhancement bonus."),
        weapon("fighters_finesse", "Fighter's Finesse", "Apply Weapon Finesse to every melee weapon in the associated group.", listOf(Prerequisite.HasFeat("weapon_finesse"))),
        weapon("fighters_reflexes", "Fighter's Reflexes", "While able to use Dexterity to AC, apply the associated weapon-training bonus to Reflex saves."),
        weapon("fighters_tactics", "Fighter's Tactics", "Allies count as having your teamwork feats only when determining whether you receive their bonuses."),
        weapon("focused_weapon", "Focused Weapon", "Choose a Weapon Focus weapon in the associated group and use the warpriest sacred-weapon damage table with fighter level."),
        weapon("inspiring_confidence", "Inspiring Confidence", "A number of times per day equal to the highest weapon-training bonus, let an ally within 30 feet retry a save against an ongoing fear effect as a swift action."),
        weapon("trained_grace", "Trained Grace", "When using Dexterity to attack and Strength to damage with a finesse weapon, double the associated weapon-training damage bonus.", listOf(Prerequisite.HasFeat("weapon_finesse"))),
        weapon("trained_initiative", "Trained Initiative", "Apply the associated weapon-training bonus to initiative while wielding or able to draw a weapon from that group."),
        weapon("trained_throw", "Trained Throw", "When throwing a weapon using Dexterity to attack and Strength to damage, double the associated weapon-training damage bonus."),
        weapon("versatile_training", "Versatile Training", "Use total BAB in place of ranks for two skills associated with the chosen weapon group and make them class skills; may be chosen twice."),
        weapon("weapon_mastery", "Weapon Mastery", "Gain one qualifying weapon mastery feat."),
        weapon("weapon_sacrifice", "Weapon Sacrifice", "As a swift or immediate action, redirect otherwise incapacitating damage to a wielded weapon from the associated group; daily uses equal that group's training bonus."),
        weapon("weapon_specialist", "Weapon Specialist", "Extend a number of weapon-specific combat feats equal to the associated training bonus across legal weapons in that group."),
    )

    val all = armorOptions + weaponOptions
}

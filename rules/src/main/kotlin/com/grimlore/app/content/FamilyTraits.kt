package com.grimlore.app.content

import com.grimlore.app.model.TraitCategory
import com.grimlore.app.model.TraitDef

object FamilyTraits {
    val betrayalOfTrustFamily = TraitDef(
        id = "family_betrayal_of_trust_family",
        name = "Betrayal of Trust (Family)",
        category = TraitCategory.FAMILY,
        description = "Benefit(s) : You gain a +2 trait bonus on Bluff checks, increasing to +4 on checks specifically made to conceal or deny your infidelity.",
        source = "Pathfinder Player Companion: Cohorts and Companions",
    )
    val bloodResonanceFamily = TraitDef(
        id = "family_blood_resonance_family",
        name = "Blood Resonance (Family)",
        category = TraitCategory.FAMILY,
        description = "Benefit(s) : Select one racial, inherited template (such as half-dragon ), or bloodline ability you can currently use at least three times each day. Once per day when you are within 60 feet of another character with this family trait who shares the race, template, or bloodline , you can use the selected ability without it counting against your normal daily limit.",
        source = "Pathfinder Player Companion: Cohorts and Companions",
    )
    val familyResemblanceFamily = TraitDef(
        id = "family_family_resemblance_family",
        name = "Family Resemblance (Family)",
        category = TraitCategory.FAMILY,
        description = "Benefit(s) : You gain a +4 trait bonus on Diplomacy checks made to improve the attitude of a creature that has a friendly or helpful attitude toward another member of your family, and a +2 bonus on Disguise checks to look like a specific member of your family. You also take a –2 penalty on Disguise checks to look like anyone who is not a member of your family.",
        source = "Pathfinder Player Companion: Cohorts and Companions",
    )
    val familyTradeFamily = TraitDef(
        id = "family_family_trade_family",
        name = "Family Trade (Family)",
        category = TraitCategory.FAMILY,
        description = "Benefit(s) : Choose one skill. All family members with this trait must choose the same skill and it is always a class skill for you. When you are within 60 feet of a family member with this trait, you gain a +2 trait bonus on checks with this skill.",
        source = "Pathfinder Player Companion: Cohorts and Companions",
    )
    val honorBoundFamily = TraitDef(
        id = "family_honor_bound_family",
        name = "Honor-Bound (Family)",
        category = TraitCategory.FAMILY,
        description = "Benefit(s) : Once per day, when you are within 60 feet of another character with this trait, you can gain a +1 trait bonus on a single saving throw or skill check when progress toward the goal is directly at stake (at the GM’s discretion).",
        source = "Pathfinder Player Companion: Cohorts and Companions",
    )
    val rivalryFamily = TraitDef(
        id = "family_rivalry_family",
        name = "Rivalry (Family)",
        category = TraitCategory.FAMILY,
        description = "Benefit(s) : If you see a family member with this trait within 60 feet of you fail a combat maneuver check or a skill check, you gain a +1 trait bonus on checks to perform the same combat maneuver or use the same skill for 1 round.",
        source = "Pathfinder Player Companion: Cohorts and Companions",
    )
    val tightBondsFamily = TraitDef(
        id = "family_tight_bonds_family",
        name = "Tight Bonds (Family)",
        category = TraitCategory.FAMILY,
        description = "Your partner or partners must also have this trait. Benefit(s) : You gain a +1 trait bonus on Will saves against charm and compulsion effects if a partner is within 60 feet, increasing to +3 against a command to compromise your relationship or harm a partner.",
        source = "Pathfinder Player Companion: Cohorts and Companions",
    )

    val all: List<TraitDef> = listOf(
        betrayalOfTrustFamily, bloodResonanceFamily, familyResemblanceFamily, familyTradeFamily, honorBoundFamily, rivalryFamily,
        tightBondsFamily,
    )
}

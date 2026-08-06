package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType

object ItemMasteryFeats {
    val abilityMasteryItemMastery = FeatDef(
        id = "item_mastery_ability_mastery_item_mastery",
        name = "Ability Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 3),
        ),
        benefit = "Prerequisite: Use Magic Device 3 ranks, base Fortitude saving throw bonus +4. Once per day, you can focus your thoughts for 10 minutes on a suit of magic armor or a wondrous item that has a transmutation spell of 2nd level or higher listed in its construction requirements and that occupies a slot on your body. At the end of the meditation, you gain a +2 enhancement bonus to one ability score of your choice. This benefit lasts for 24 hours. You must wear the item in order to gain this benefit; if the item is removed before this feat’s benefit ends, the benefit is immediately lost and cannot be regained until 24 hours have passed since the feat’s last activation. You can gain only one benefit from this feat at a time.",
    )
    val compulsionMasteryItemMastery = FeatDef(
        id = "item_mastery_compulsion_mastery_item_mastery",
        name = "Compulsion Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 3),
        ),
        benefit = "Prerequisite: Use Magic Device 3 ranks, base Fortitude save bonus +6. You can cast suggestion as per the spell by using an item that has an enchantment spell of 3rd level or higher in its construction requirements.",
    )
    val concealmentMasteryItemMastery = FeatDef(
        id = "item_mastery_concealment_mastery_item_mastery",
        name = "Concealment Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("stealth", 3),
            Prerequisite.HasSkillRanks("use_magic_device", 3),
        ),
        benefit = "Prerequisite: Stealth 3 ranks, Use Magic Device 3 ranks, base Fortitude saving throw bonus +3. You can cause an item that has an illusion spell of 1st level or higher listed in its construction requirements to cast vanish . If you have 7 ranks in both Stealth and Use Magic Device , you can instead cause an item that has an illusion spell of 2nd level or higher listed in its construction requirements to cast either invisibility or undetectable alignment . You can use this feat once per day, plus an additional time per day when your base Fortitude save bonus reaches +9 and +12.",
    )
    val curativeMasteryItemMastery = FeatDef(
        id = "item_mastery_curative_mastery_item_mastery",
        name = "Curative Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 1),
        ),
        benefit = "Prerequisite: Use Magic Device 1 rank, base Fortitude bonus +2. You can cause an item that has a 1st-level or higher conjuration spell listed in its construction requirements to cast cure light wounds as a spell-like ability , using the item’s caster level as the spell’s caster level . You can use this feat once per day, plus one additional time per day when your base Fortitude save bonus reaches +4, +6, +8, +10, and +12.",
    )
    val curseMasteryItemMastery = FeatDef(
        id = "item_mastery_curse_mastery_item_mastery",
        name = "Curse Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 3),
        ),
        benefit = "Prerequisite: Use Magic Device 3 ranks, base Fortitude save bonus +6. You can cause an item that has a necromancy spell of 3rd level or higher in its construction requirements to cast bestow curse .",
    )
    val dispelMasteryItemMastery = FeatDef(
        id = "item_mastery_dispel_mastery_item_mastery",
        name = "Dispel Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 3),
        ),
        benefit = "Prerequisite: Use Magic Device 3 ranks, base Fortitude save bonus +6. You can cause an item that has an abjuration spell of 2nd level or higher in its construction requirements to cast dispel magic , but only to perform a targeted dispel.",
    )
    val energyMasteryItemMastery = FeatDef(
        id = "item_mastery_energy_mastery_item_mastery",
        name = "Energy Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 1),
        ),
        benefit = "Prerequisite: Use Magic Device 1 rank, base Fortitude save bonus +4. You can cause an item that has a 1st level or higher evocation spell with the acid, cold, electricity, or fire descriptor in its construction requirements to cast burning hands . The spell has the energy descriptor from the appropriate requirement spell and deals that type of damage instead of fire damage.",
    )
    val flightMasteryItemMastery = FeatDef(
        id = "item_mastery_flight_mastery_item_mastery",
        name = "Flight Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 3),
        ),
        benefit = "Prerequisite: Use Magic Device 3 ranks, base Fortitude save bonus +6. You can cause an item that has a transmutation spell of 2nd level or higher listed in its construction requirements to cast fly . If the item is a suit of armor you are wearing, you can use the item’s enhancement bonus in place of your Dexterity modifier on Fly skill checks while the spell lasts.",
    )
    val forceShieldMasteryItemMastery = FeatDef(
        id = "item_mastery_force_shield_mastery_item_mastery",
        name = "Force Shield Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 3),
        ),
        benefit = "Prerequisite: Use Magic Device 3 ranks, base Fortitude saving throw bonus +3. You can cause an item that has an abjuration spell of 1st level or higher listed in its construction requirements to create a magical effect that functions like shield , except the shield bonus to AC gained is equal to 1/3 your base Fortitude save bonus (minimum +1). You can use this feat once per day, plus an additional time per day when your base Fortitude save bonus reaches +6, +9, and +12.",
    )
    val illusionMasteryItemMastery = FeatDef(
        id = "item_mastery_illusion_mastery_item_mastery",
        name = "Illusion Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 2),
        ),
        benefit = "Prerequisite: Use Magic Device 2 ranks, base Fortitude save bonus +4. You can cause an item that has an illusion spell of 1st level or higher in its construction requirements to cast minor image .",
    )
    val implementMasteryItemMastery = FeatDef(
        id = "item_mastery_implement_mastery_item_mastery",
        name = "Implement Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("occultist_implements"),
            Prerequisite.HasClassFeature("occultist_mental_focus"),
        ),
        benefit = "Prerequisite: Implements class feature, mental focus class feature. For the purposes of using item mastery feats, you treat your implements as magic items with all spells that you know from each implement’s associated implement school functioning as their effective construction requirements. When using an implement to activate an item mastery feat, you can spend a number of points of mental focus equal to half of the feat’s base Fortitude save bonus prerequisite to activate the feat without counting the use against the item mastery feat’s total number of daily uses. An occultist who has this feat can select item mastery feats in place of focus powers, provided he meets the feats’ prerequisites.",
    )
    val racialItemMasteryItemMastery = FeatDef(
        id = "item_mastery_racial_item_mastery_item_mastery",
        name = "Racial Item Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 6),
        ),
        benefit = "Prerequisite: Use Magic Device 6 ranks, base Fortitude saving throw bonus +3. You can focus on an item associated with your race to use a racial spell-like ability that you have without expending any uses per day from that spell-like ability . A racial spell-like ability is any spell-like ability that you have gained from a racial trait, from a feat or trait that lists your race as a prerequisite, or from a class option or archetype that is available only to members of your race. You must use an item with a spell in its construction requirement that belongs to the same school and is at least of the same level as the spell-like ability that you wish to use. You can use this feat once per day, plus an additional time per day when your base Fortitude save bonus reaches +9 and +12.",
    )
    val resistanceMasteryItemMastery = FeatDef(
        id = "item_mastery_resistance_mastery_item_mastery",
        name = "Resistance Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 3),
        ),
        benefit = "Prerequisite: Use Magic Device 3 ranks, base Fortitude saving throw bonus +3. Once per day, you can meditate for 10 minutes in order to use magic armor or a wondrous item that has an abjuration spell of 2nd level or higher listed in its construction requirements and that occupies a slot on your body to gain a defensive benefit. This benefit can be either a +1 resistance bonus on all saving throws or 5 points of energy resistance against one energy type ( acid , cold, electricity, fire, or sonic). This benefit lasts for 24 hours. You must wear the item in order to gain this benefit; if the item is removed before this feat’s benefit ends, the benefit is immediately lost and cannot be regained until 24 hours have passed since the feat’s last activation. The resistance bonus granted by this feat increases by 1 or the energy resistance increases by 5 when your base Fortitude save bonus reaches +6, +9, and +12. You can gain only one benefit from this feat at a time.",
    )
    val restorationMasteryItemMastery = FeatDef(
        id = "item_mastery_restoration_mastery_item_mastery",
        name = "Restoration Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("heal", 5),
            Prerequisite.HasSkillRanks("use_magic_device", 5),
        ),
        benefit = "Prerequisite: Heal 5 ranks, Use Magic Device 5 ranks, base Fortitude saving throw bonus +3. You can cause an item that has a conjuration ( healing ) spell of 2nd level or higher listed in its construction requirements to cast lesser restoration . If you have 9 ranks in both Heal and Use Magic Device , you can instead cause an item that has a conjuration ( healing ) spell of 3rd level or higher listed in its construction requirements to cast either remove blindness/deafness or remove paralysis . You can use this feat once per day, plus an additional time per day when your base Fortitude save bonus reaches +9 and +12.",
    )
    val symbolicMasteryItemMastery = FeatDef(
        id = "item_mastery_symbolic_mastery_item_mastery",
        name = "Symbolic Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 4),
        ),
        benefit = "Prerequisite: Use Magic Device 4 ranks, base Fortitude saving throw bonus +2. A number of times per day equal to your base Fortitude save bonus, you can cause a holy symbol of a deity you worship and whose alignment is the same as yours to unleash a harmful magical attack called a symbolic bolt. This attack can be delivered via touch or a ray, as a standard action . A melee symbolic bolt requires a melee touch attack that doesn’t provoke attacks of opportunity , and a ranged symbolic bolt is a ranged attack with a range of 30 feet. A symbolic bolt deals damage equal to 1d6 + 1/2 your total number of ranks in the Use Magic Device skill. You choose the type of damage dealt by your symbolic bolt each time you use this feat from those offered by the cleric domains granted by the deity whose holy symbol you use. The types of damage (and the cleric domains that grant them) are acid ( Earth , Magic , Rune ), cold ( Darkness , Magic , Rune , Void , Water , Weather ), electricity ( Air , Magic , Rune , Weather ), fire ( Destruction , Fire , Magic , Rune ), negative energy ( Death , Destruction , Void ), positive energy ( Glory , Healing , Repose , Sun ), sonic ( Magic , Rune , Weather ), and untyped (any). If a symbolic bolt is used to deal untyped damage, the bolt’s damage is reduced to an amount equal to 1d3 + 1/2 your total number of ranks in Use Magic Device .",
    )
    val teleportationMasteryItemMastery = FeatDef(
        id = "item_mastery_teleportation_mastery_item_mastery",
        name = "Teleportation Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 4),
        ),
        benefit = "Prerequisite: Use Magic Device 4 ranks, base Fortitude save bonus +6. You can cause an item that has a conjuration spell of 3rd level or higher in its construction requirements to cast dimension door .",
    )
    val visionMasteryItemMastery = FeatDef(
        id = "item_mastery_vision_mastery_item_mastery",
        name = "Vision Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 2),
        ),
        benefit = "Prerequisite: Use Magic Device 2 ranks, base Fortitude save bonus +4. You can cause an item that has a divination spell of 1st level or higher in its construction requirements to cast either darkvision or see invisibility .",
    )
    val weaponEvokerMasteryItemMastery = FeatDef(
        id = "item_mastery_weapon_evoker_mastery_item_mastery",
        name = "Weapon Evoker Mastery",
        types = setOf(FeatType.ITEM_MASTERY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 2),
        ),
        benefit = "Prerequisite: Use Magic Device 2 ranks, base Fortitude saving throw bonus +3. As a swift action while wielding a magic weapon with a weapon special ability that deals extra acid , cold, fire, electricity, or sonic damage on a hit, you deal an additional 1d4 points of damage of the same type with each hit you make with that weapon for 1 round.",
    )

    val all: List<FeatDef> = listOf(
        abilityMasteryItemMastery, compulsionMasteryItemMastery, concealmentMasteryItemMastery, curativeMasteryItemMastery, curseMasteryItemMastery, dispelMasteryItemMastery,
        energyMasteryItemMastery, flightMasteryItemMastery, forceShieldMasteryItemMastery, illusionMasteryItemMastery, implementMasteryItemMastery, racialItemMasteryItemMastery,
        resistanceMasteryItemMastery, restorationMasteryItemMastery, symbolicMasteryItemMastery, teleportationMasteryItemMastery, visionMasteryItemMastery, weaponEvokerMasteryItemMastery,
    )
}

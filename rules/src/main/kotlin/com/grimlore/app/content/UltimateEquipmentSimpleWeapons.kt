package com.grimlore.app.content

import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.WeaponProficiency

/**
 * Ultimate Equipment (2nd Printing) Chapter 1 "Simple Weapons" (Table 1-4, pages 16-17) - the
 * exotic weapons not already in Core (Battle aspergillum, Brass knuckles, Cestus, Wooden stake,
 * Mere club, Bayonet, Boar spear, Underwater heavy/light crossbow). Every baseline Core simple
 * weapon on this table (Dagger, Gauntlet, Mace, Sickle, Club, Morningstar, Shortspear,
 * Longspear, Quarterstaff, Spear, Blowgun, Dart, Crossbow, Javelin, Sling) is an exact reprint
 * and was excluded by cross-checking name + cost + weight + Medium damage + critical range
 * against CoreContent.kt - the last two catch same-priced-and-weighted-but-different weapons
 * like Punching Dagger vs. plain Dagger that a looser check would wrongly merge. "Unarmed
 * strike" is excluded outright: it's not a purchasable item even in Core's own model (every
 * character can already make one; only feats reference it). Fighter weapon-training groups
 * (weaponGroups) aren't set: this table doesn't list them, and Core's own values were hand-
 * curated per weapon rather than derived, so no source exists to derive them from here either.
 */
object UltimateEquipmentSimpleWeapons {
    val ueWeaponSimpleBattleAspergillum = ItemDef.Weapon(id = "ue_weapon_simple_battle_aspergillum", name = "Battle aspergillum", cost = 5.0, weight = 4.0, damage = "1d6", criticalRange = "x2", damageTypes = setOf("bludgeoning"), proficiency = WeaponProficiency.SIMPLE)
    val ueWeaponSimpleBrassKnuckles = ItemDef.Weapon(id = "ue_weapon_simple_brass_knuckles", name = "Brass knuckles", cost = 1.0, weight = 1.0, damage = "1d3", criticalRange = "x2", damageTypes = setOf("bludgeoning"), proficiency = WeaponProficiency.SIMPLE)
    val ueWeaponSimpleCestus = ItemDef.Weapon(id = "ue_weapon_simple_cestus", name = "Cestus", cost = 5.0, weight = 1.0, damage = "1d4", criticalRange = "19-20/x2", damageTypes = setOf("bludgeoning", "piercing"), proficiency = WeaponProficiency.SIMPLE)
    val ueWeaponSimpleWoodenStake = ItemDef.Weapon(id = "ue_weapon_simple_wooden_stake", name = "Wooden stake", cost = 0.0, weight = 1.0, damage = "1d4", criticalRange = "x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.SIMPLE, rangeIncrementFeet = 10)
    val ueWeaponSimpleMereClub = ItemDef.Weapon(id = "ue_weapon_simple_mere_club", name = "Mere club", cost = 2.0, weight = 2.0, damage = "1d4", criticalRange = "x2", damageTypes = setOf("bludgeoning", "piercing"), proficiency = WeaponProficiency.SIMPLE)
    val ueWeaponSimpleBayonet = ItemDef.Weapon(id = "ue_weapon_simple_bayonet", name = "Bayonet", cost = 5.0, weight = 1.0, damage = "1d6", criticalRange = "x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.SIMPLE)
    val ueWeaponSimpleBoarSpear = ItemDef.Weapon(id = "ue_weapon_simple_boar_spear", name = "Boar spear", cost = 5.0, weight = 8.0, damage = "1d8", criticalRange = "x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.SIMPLE)
    val ueWeaponSimpleUnderwaterHeavyCrossbow = ItemDef.Weapon(id = "ue_weapon_simple_underwater_heavy_crossbow", name = "Underwater heavy crossbow", cost = 100.0, weight = 8.0, damage = "1d10", criticalRange = "19-20/x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.SIMPLE, rangeIncrementFeet = 120)
    val ueWeaponSimpleUnderwaterLightCrossbow = ItemDef.Weapon(id = "ue_weapon_simple_underwater_light_crossbow", name = "Underwater light crossbow", cost = 70.0, weight = 4.0, damage = "1d8", criticalRange = "19-20/x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.SIMPLE, rangeIncrementFeet = 80)

    val all: List<ItemDef> = listOf(
        ueWeaponSimpleBattleAspergillum, ueWeaponSimpleBrassKnuckles, ueWeaponSimpleCestus, ueWeaponSimpleWoodenStake,
        ueWeaponSimpleMereClub, ueWeaponSimpleBayonet, ueWeaponSimpleBoarSpear, ueWeaponSimpleUnderwaterHeavyCrossbow,
        ueWeaponSimpleUnderwaterLightCrossbow,
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.ItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 1 "Armor" (Table 1-1: Armor and Shields, page 9)
 * - the exotic/cultural armor and shield variants not already in Core (Haramaki, Do-maru,
 * O-yoroi, Kikko, Kusari gusoku, Lamellar in five materials, Klar, Madu, quickdraw shields,
 * etc.). All 18 baseline Core armors/shields on this table (Padded, Leather, Chain Shirt,
 * Breastplate, Full Plate, Buckler, Tower Shield, etc.) are exact reprints and were excluded
 * by cross-checking name + cost + weight against CoreContent.kt. "EXTRAS" (Armor Spikes,
 * Locked Gauntlet, Shield Spikes) are addon-price modifications to existing gear, not
 * standalone items, and are already in Core under their own absolute prices - skipped.
 * "Armor for Unusual Creatures" (Table 1-2, non-humanoid mount barding) is out of scope for
 * this pass.
 */
object UltimateEquipmentArmor {
    val ueArmorHaramaki = ItemDef.Armor(id = "ue_armor_haramaki", name = "Haramaki", cost = 3.0, weight = 1.0, armorBonus = 1, maxDex = null, armorCheckPenalty = 0, arcaneSpellFailure = 0, proficiency = ArmorProficiency.LIGHT)
    val ueArmorQuiltedCloth = ItemDef.Armor(id = "ue_armor_quilted_cloth", name = "Quilted cloth", cost = 100.0, weight = 15.0, armorBonus = 1, maxDex = 8, armorCheckPenalty = 0, arcaneSpellFailure = 10, proficiency = ArmorProficiency.LIGHT)
    val ueArmorSilkenCeremonial = ItemDef.Armor(id = "ue_armor_silken_ceremonial", name = "Silken ceremonial", cost = 30.0, weight = 4.0, armorBonus = 1, maxDex = null, armorCheckPenalty = 0, arcaneSpellFailure = 0, proficiency = ArmorProficiency.LIGHT)
    val ueArmorLamellarCuirass = ItemDef.Armor(id = "ue_armor_lamellar_cuirass", name = "Lamellar cuirass", cost = 15.0, weight = 8.0, armorBonus = 2, maxDex = 4, armorCheckPenalty = 0, arcaneSpellFailure = 5, proficiency = ArmorProficiency.LIGHT)
    val ueArmorParade = ItemDef.Armor(id = "ue_armor_parade", name = "Parade", cost = 25.0, weight = 20.0, armorBonus = 3, maxDex = 5, armorCheckPenalty = -1, arcaneSpellFailure = 15, proficiency = ArmorProficiency.LIGHT)
    val ueArmorWooden = ItemDef.Armor(id = "ue_armor_wooden", name = "Wooden", cost = 20.0, weight = 25.0, armorBonus = 3, maxDex = 3, armorCheckPenalty = -1, arcaneSpellFailure = 15, proficiency = ArmorProficiency.LIGHT)
    val ueArmorLamellarLeather = ItemDef.Armor(id = "ue_armor_lamellar_leather", name = "Lamellar (leather)", cost = 60.0, weight = 25.0, armorBonus = 4, maxDex = 3, armorCheckPenalty = -2, arcaneSpellFailure = 20, proficiency = ArmorProficiency.LIGHT)
    val ueArmorArmoredCoat = ItemDef.Armor(id = "ue_armor_armored_coat", name = "Armored coat", cost = 50.0, weight = 20.0, armorBonus = 4, maxDex = 3, armorCheckPenalty = -2, arcaneSpellFailure = 20, proficiency = ArmorProficiency.MEDIUM)
    val ueArmorDoMaru = ItemDef.Armor(id = "ue_armor_do_maru", name = "Do-maru", cost = 200.0, weight = 30.0, armorBonus = 5, maxDex = 4, armorCheckPenalty = -4, arcaneSpellFailure = 25, proficiency = ArmorProficiency.MEDIUM)
    val ueArmorKikko = ItemDef.Armor(id = "ue_armor_kikko", name = "Kikko", cost = 250.0, weight = 25.0, armorBonus = 5, maxDex = 4, armorCheckPenalty = -3, arcaneSpellFailure = 20, proficiency = ArmorProficiency.MEDIUM)
    val ueArmorLamellarHorn = ItemDef.Armor(id = "ue_armor_lamellar_horn", name = "Lamellar (horn)", cost = 100.0, weight = 30.0, armorBonus = 5, maxDex = 3, armorCheckPenalty = -4, arcaneSpellFailure = 25, proficiency = ArmorProficiency.MEDIUM)
    val ueArmorAgileBreastplate = ItemDef.Armor(id = "ue_armor_agile_breastplate", name = "Agile breastplate", cost = 400.0, weight = 25.0, armorBonus = 6, maxDex = 3, armorCheckPenalty = -4, arcaneSpellFailure = 25, proficiency = ArmorProficiency.MEDIUM)
    val ueArmorFourMirror = ItemDef.Armor(id = "ue_armor_four_mirror", name = "Four-mirror", cost = 125.0, weight = 45.0, armorBonus = 6, maxDex = 2, armorCheckPenalty = -5, arcaneSpellFailure = 30, proficiency = ArmorProficiency.MEDIUM)
    val ueArmorLamellarSteel = ItemDef.Armor(id = "ue_armor_lamellar_steel", name = "Lamellar (steel)", cost = 150.0, weight = 35.0, armorBonus = 6, maxDex = 3, armorCheckPenalty = -5, arcaneSpellFailure = 25, proficiency = ArmorProficiency.MEDIUM)
    val ueArmorMountainPattern = ItemDef.Armor(id = "ue_armor_mountain_pattern", name = "Mountain pattern", cost = 250.0, weight = 40.0, armorBonus = 6, maxDex = 3, armorCheckPenalty = -4, arcaneSpellFailure = 30, proficiency = ArmorProficiency.MEDIUM)
    val ueArmorKusariGusoku = ItemDef.Armor(id = "ue_armor_kusari_gusoku", name = "Kusari gusoku", cost = 350.0, weight = 45.0, armorBonus = 7, maxDex = 1, armorCheckPenalty = -7, arcaneSpellFailure = 35, proficiency = ArmorProficiency.HEAVY)
    val ueArmorLamellarIron = ItemDef.Armor(id = "ue_armor_lamellar_iron", name = "Lamellar (iron)", cost = 200.0, weight = 50.0, armorBonus = 7, maxDex = 0, armorCheckPenalty = -7, arcaneSpellFailure = 40, proficiency = ArmorProficiency.HEAVY)
    val ueArmorTatamiDo = ItemDef.Armor(id = "ue_armor_tatami_do", name = "Tatami-do", cost = 1000.0, weight = 45.0, armorBonus = 7, maxDex = 3, armorCheckPenalty = -6, arcaneSpellFailure = 35, proficiency = ArmorProficiency.HEAVY)
    val ueArmorAgileHalfPlate = ItemDef.Armor(id = "ue_armor_agile_half_plate", name = "Agile half-plate", cost = 850.0, weight = 55.0, armorBonus = 8, maxDex = 0, armorCheckPenalty = -7, arcaneSpellFailure = 40, proficiency = ArmorProficiency.HEAVY)
    val ueArmorLamellarStone = ItemDef.Armor(id = "ue_armor_lamellar_stone", name = "Lamellar (stone)", cost = 500.0, weight = 45.0, armorBonus = 8, maxDex = 0, armorCheckPenalty = -7, arcaneSpellFailure = 40, proficiency = ArmorProficiency.HEAVY)
    val ueArmorOYoroi = ItemDef.Armor(id = "ue_armor_o_yoroi", name = "O-yoroi", cost = 1700.0, weight = 45.0, armorBonus = 8, maxDex = 2, armorCheckPenalty = -6, arcaneSpellFailure = 35, proficiency = ArmorProficiency.HEAVY)
    val ueArmorStoneplate = ItemDef.Armor(id = "ue_armor_stoneplate", name = "Stoneplate", cost = 1800.0, weight = 75.0, armorBonus = 9, maxDex = 1, armorCheckPenalty = -6, arcaneSpellFailure = 35, proficiency = ArmorProficiency.HEAVY)
    val ueArmorKlar = ItemDef.Armor(id = "ue_armor_klar", name = "Klar", cost = 12.0, weight = 6.0, armorBonus = 1, maxDex = null, armorCheckPenalty = -1, arcaneSpellFailure = 5, proficiency = ArmorProficiency.SHIELD)
    val ueArmorLightSteelQuickdraw = ItemDef.Armor(id = "ue_armor_light_steel_quickdraw", name = "Light steel quickdraw", cost = 59.0, weight = 7.0, armorBonus = 1, maxDex = null, armorCheckPenalty = -2, arcaneSpellFailure = 5, proficiency = ArmorProficiency.SHIELD)
    val ueArmorLightWoodenQuickdraw = ItemDef.Armor(id = "ue_armor_light_wooden_quickdraw", name = "Light wooden quickdraw", cost = 53.0, weight = 6.0, armorBonus = 1, maxDex = null, armorCheckPenalty = -2, arcaneSpellFailure = 5, proficiency = ArmorProficiency.SHIELD)
    val ueArmorMaduLeather = ItemDef.Armor(id = "ue_armor_madu_leather", name = "Madu (leather)", cost = 40.0, weight = 5.0, armorBonus = 1, maxDex = null, armorCheckPenalty = -2, arcaneSpellFailure = 5, proficiency = ArmorProficiency.SHIELD)
    val ueArmorMaduSteel = ItemDef.Armor(id = "ue_armor_madu_steel", name = "Madu (steel)", cost = 50.0, weight = 6.0, armorBonus = 1, maxDex = null, armorCheckPenalty = -2, arcaneSpellFailure = 5, proficiency = ArmorProficiency.SHIELD)

    val all: List<ItemDef> = listOf(
        ueArmorHaramaki, ueArmorQuiltedCloth, ueArmorSilkenCeremonial, ueArmorLamellarCuirass,
        ueArmorParade, ueArmorWooden, ueArmorLamellarLeather, ueArmorArmoredCoat,
        ueArmorDoMaru, ueArmorKikko, ueArmorLamellarHorn, ueArmorAgileBreastplate,
        ueArmorFourMirror, ueArmorLamellarSteel, ueArmorMountainPattern, ueArmorKusariGusoku,
        ueArmorLamellarIron, ueArmorTatamiDo, ueArmorAgileHalfPlate, ueArmorLamellarStone,
        ueArmorOYoroi, ueArmorStoneplate, ueArmorKlar, ueArmorLightSteelQuickdraw,
        ueArmorLightWoodenQuickdraw, ueArmorMaduLeather, ueArmorMaduSteel,
    )
}

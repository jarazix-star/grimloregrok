package com.grimlore.app.content

import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.WeaponProficiency

/**
 * Ultimate Equipment (2nd Printing) Chapter 1 "Martial Weapons" (Table 1-5, pages 18-19) - the
 * exotic weapons not already in Core. All 31 baseline Core martial weapons on this table
 * (Handaxe, Kukri, Longsword, Rapier, Scimitar, Trident, Warhammer, Falchion, Glaive, Greataxe,
 * Greatsword, Halberd, Lance, Longbow, Shortbow, etc.) are exact reprints, excluded the same way
 * as the Simple Weapons slice (name + cost + weight + Medium damage + critical range against
 * CoreContent.kt). Four shield-as-weapon rows (Light/Heavy Shield, Spiked Light/Heavy Shield)
 * use a dual price (base/spiked) the source table doesn't split into two rows, and one row
 * (Spiked armor) is an addon-price armor modification rather than a standalone weapon - both
 * shapes don't fit a single ItemDef.Weapon entry and are skipped. "Klar" appears here too (a
 * shield usable as a weapon) as a second, distinct entry from UltimateEquipmentArmor's Klar -
 * that's intentional, matching the real book's dual armor/weapon stat blocks for buckler-like
 * shields.
 */
object UltimateEquipmentMartialWeapons {
    val ueWeaponMartialButterflySword = ItemDef.Weapon(id = "ue_weapon_martial_butterfly_sword", name = "Butterfly sword", cost = 20.0, weight = 1.0, damage = "1d4", criticalRange = "19-20/x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialDogslicer = ItemDef.Weapon(id = "ue_weapon_martial_dogslicer", name = "Dogslicer", cost = 8.0, weight = 1.0, damage = "1d6", criticalRange = "19-20/x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialGladius = ItemDef.Weapon(id = "ue_weapon_martial_gladius", name = "Gladius", cost = 15.0, weight = 3.0, damage = "1d6", criticalRange = "19-20/x2", damageTypes = setOf("piercing", "slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialIronBrush = ItemDef.Weapon(id = "ue_weapon_martial_iron_brush", name = "Iron brush", cost = 2.0, weight = 0.0, damage = "1d3", criticalRange = "x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.MARTIAL, rangeIncrementFeet = 10)
    val ueWeaponMartialJutte = ItemDef.Weapon(id = "ue_weapon_martial_jutte", name = "Jutte", cost = 8.0, weight = 1.0, damage = "1d6", criticalRange = "x2", damageTypes = setOf("bludgeoning"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialKerambit = ItemDef.Weapon(id = "ue_weapon_martial_kerambit", name = "Kerambit", cost = 2.0, weight = 0.0, damage = "1d3", criticalRange = "x3", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialLungchuanTamo = ItemDef.Weapon(id = "ue_weapon_martial_lungchuan_tamo", name = "Lungchuan tamo", cost = 5.0, weight = 1.0, damage = "1d4", criticalRange = "x2", damageTypes = setOf("piercing", "slashing"), proficiency = WeaponProficiency.MARTIAL, rangeIncrementFeet = 10)
    val ueWeaponMartialShangGou = ItemDef.Weapon(id = "ue_weapon_martial_shang_gou", name = "Shang gou", cost = 6.0, weight = 1.0, damage = "1d4", criticalRange = "x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialTonfa = ItemDef.Weapon(id = "ue_weapon_martial_tonfa", name = "Tonfa", cost = 1.0, weight = 1.0, damage = "1d6", criticalRange = "x2", damageTypes = setOf("bludgeoning"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialWushuDart = ItemDef.Weapon(id = "ue_weapon_martial_wushu_dart", name = "Wushu dart", cost = 0.2, weight = 0.0, damage = "1d3", criticalRange = "x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.MARTIAL, rangeIncrementFeet = 10)
    val ueWeaponMartialDoubleChickenSaber = ItemDef.Weapon(id = "ue_weapon_martial_double_chicken_saber", name = "Double chicken saber", cost = 12.0, weight = 3.0, damage = "1d6", criticalRange = "19-20/x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialKlar = ItemDef.Weapon(id = "ue_weapon_martial_klar", name = "Klar", cost = 12.0, weight = 6.0, damage = "1d6", criticalRange = "x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialNineRingBroadsword = ItemDef.Weapon(id = "ue_weapon_martial_nine_ring_broadsword", name = "Nine-ring broadsword", cost = 15.0, weight = 4.0, damage = "1d8", criticalRange = "x3", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialScizore = ItemDef.Weapon(id = "ue_weapon_martial_scizore", name = "Scizore", cost = 20.0, weight = 3.0, damage = "1d10", criticalRange = "x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialSibat = ItemDef.Weapon(id = "ue_weapon_martial_sibat", name = "Sibat", cost = 2.0, weight = 2.0, damage = "1d6", criticalRange = "x3", damageTypes = setOf("piercing", "slashing"), proficiency = WeaponProficiency.MARTIAL, rangeIncrementFeet = 10)
    val ueWeaponMartialSwordCane = ItemDef.Weapon(id = "ue_weapon_martial_sword_cane", name = "Sword cane", cost = 45.0, weight = 4.0, damage = "1d6", criticalRange = "x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialTerbutje = ItemDef.Weapon(id = "ue_weapon_martial_terbutje", name = "Terbutje", cost = 5.0, weight = 2.0, damage = "1d8", criticalRange = "19-20/x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialBardiche = ItemDef.Weapon(id = "ue_weapon_martial_bardiche", name = "Bardiche", cost = 13.0, weight = 14.0, damage = "1d10", criticalRange = "19-20/x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialBecDeCorbin = ItemDef.Weapon(id = "ue_weapon_martial_bec_de_corbin", name = "Bec de corbin", cost = 15.0, weight = 12.0, damage = "1d10", criticalRange = "x3", damageTypes = setOf("bludgeoning", "piercing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialBill = ItemDef.Weapon(id = "ue_weapon_martial_bill", name = "Bill", cost = 11.0, weight = 11.0, damage = "1d8", criticalRange = "x3", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialEarthBreaker = ItemDef.Weapon(id = "ue_weapon_martial_earth_breaker", name = "Earth breaker", cost = 40.0, weight = 14.0, damage = "2d6", criticalRange = "x3", damageTypes = setOf("bludgeoning"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialGlaiveGuisarme = ItemDef.Weapon(id = "ue_weapon_martial_glaive_guisarme", name = "Glaive-guisarme", cost = 12.0, weight = 10.0, damage = "1d10", criticalRange = "x3", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialHookedLance = ItemDef.Weapon(id = "ue_weapon_martial_hooked_lance", name = "Hooked lance", cost = 3.0, weight = 10.0, damage = "1d8", criticalRange = "x4", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialHorsechopper = ItemDef.Weapon(id = "ue_weapon_martial_horsechopper", name = "Horsechopper", cost = 10.0, weight = 12.0, damage = "1d10", criticalRange = "x3", damageTypes = setOf("piercing", "slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialLucerneHammer = ItemDef.Weapon(id = "ue_weapon_martial_lucerne_hammer", name = "Lucerne hammer", cost = 15.0, weight = 12.0, damage = "1d12", criticalRange = "x2", damageTypes = setOf("bludgeoning", "piercing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialMattock = ItemDef.Weapon(id = "ue_weapon_martial_mattock", name = "Mattock", cost = 12.0, weight = 12.0, damage = "2d4", criticalRange = "x4", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialMonksSpade = ItemDef.Weapon(id = "ue_weapon_martial_monks_spade", name = "Monk's spade", cost = 20.0, weight = 12.0, damage = "1d6/1d6", criticalRange = "x2", damageTypes = setOf("bludgeoning", "piercing", "slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialNaginata = ItemDef.Weapon(id = "ue_weapon_martial_naginata", name = "Naginata", cost = 35.0, weight = 9.0, damage = "1d8", criticalRange = "x4", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialNodachi = ItemDef.Weapon(id = "ue_weapon_martial_nodachi", name = "Nodachi", cost = 60.0, weight = 8.0, damage = "1d10", criticalRange = "18-20/x2", damageTypes = setOf("piercing", "slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialOgreHook = ItemDef.Weapon(id = "ue_weapon_martial_ogre_hook", name = "Ogre hook", cost = 24.0, weight = 10.0, damage = "1d10", criticalRange = "x3", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialRhomphaia = ItemDef.Weapon(id = "ue_weapon_martial_rhomphaia", name = "Rhomphaia", cost = 15.0, weight = 10.0, damage = "2d4", criticalRange = "x3", damageTypes = setOf("piercing", "slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialSansetsukon = ItemDef.Weapon(id = "ue_weapon_martial_sansetsukon", name = "Sansetsukon", cost = 8.0, weight = 3.0, damage = "1d10", criticalRange = "19-20/x2", damageTypes = setOf("bludgeoning"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialTepoztopilli = ItemDef.Weapon(id = "ue_weapon_martial_tepoztopilli", name = "Tepoztopilli", cost = 8.0, weight = 8.0, damage = "1d10", criticalRange = "19-20/x2", damageTypes = setOf("piercing", "slashing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialTigerFork = ItemDef.Weapon(id = "ue_weapon_martial_tiger_fork", name = "Tiger fork", cost = 5.0, weight = 8.0, damage = "1d8", criticalRange = "x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialTriPointDoubleEdgedSword = ItemDef.Weapon(id = "ue_weapon_martial_tri_point_double_edged_sword", name = "Tri-point double-edged sword", cost = 12.0, weight = 14.0, damage = "1d10", criticalRange = "x3", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.MARTIAL)
    val ueWeaponMartialAmentum = ItemDef.Weapon(id = "ue_weapon_martial_amentum", name = "Amentum", cost = 0.0, weight = 1.0, damage = "1d6", criticalRange = "x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.MARTIAL, rangeIncrementFeet = 50)
    val ueWeaponMartialAtlatl = ItemDef.Weapon(id = "ue_weapon_martial_atlatl", name = "Atlatl", cost = 2.0, weight = 2.0, damage = "1d6", criticalRange = "x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.MARTIAL, rangeIncrementFeet = 50)
    val ueWeaponMartialChakram = ItemDef.Weapon(id = "ue_weapon_martial_chakram", name = "Chakram", cost = 1.0, weight = 1.0, damage = "1d8", criticalRange = "x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.MARTIAL, rangeIncrementFeet = 30)
    val ueWeaponMartialHungaMunga = ItemDef.Weapon(id = "ue_weapon_martial_hunga_munga", name = "Hunga munga", cost = 4.0, weight = 3.0, damage = "1d6", criticalRange = "x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.MARTIAL, rangeIncrementFeet = 15)
    val ueWeaponMartialPilum = ItemDef.Weapon(id = "ue_weapon_martial_pilum", name = "Pilum", cost = 5.0, weight = 4.0, damage = "1d8", criticalRange = "x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.MARTIAL, rangeIncrementFeet = 20)
    val ueWeaponMartialTubeArrowShooter = ItemDef.Weapon(id = "ue_weapon_martial_tube_arrow_shooter", name = "Tube arrow shooter", cost = 3.0, weight = 0.5, damage = "1d4", criticalRange = "x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.MARTIAL, rangeIncrementFeet = 40)

    val all: List<ItemDef> = listOf(
        ueWeaponMartialButterflySword, ueWeaponMartialDogslicer, ueWeaponMartialGladius, ueWeaponMartialIronBrush,
        ueWeaponMartialJutte, ueWeaponMartialKerambit, ueWeaponMartialLungchuanTamo, ueWeaponMartialShangGou,
        ueWeaponMartialTonfa, ueWeaponMartialWushuDart, ueWeaponMartialDoubleChickenSaber, ueWeaponMartialKlar,
        ueWeaponMartialNineRingBroadsword, ueWeaponMartialScizore, ueWeaponMartialSibat, ueWeaponMartialSwordCane,
        ueWeaponMartialTerbutje, ueWeaponMartialBardiche, ueWeaponMartialBecDeCorbin, ueWeaponMartialBill,
        ueWeaponMartialEarthBreaker, ueWeaponMartialGlaiveGuisarme, ueWeaponMartialHookedLance, ueWeaponMartialHorsechopper,
        ueWeaponMartialLucerneHammer, ueWeaponMartialMattock, ueWeaponMartialMonksSpade, ueWeaponMartialNaginata,
        ueWeaponMartialNodachi, ueWeaponMartialOgreHook, ueWeaponMartialRhomphaia, ueWeaponMartialSansetsukon,
        ueWeaponMartialTepoztopilli, ueWeaponMartialTigerFork, ueWeaponMartialTriPointDoubleEdgedSword, ueWeaponMartialAmentum,
        ueWeaponMartialAtlatl, ueWeaponMartialChakram, ueWeaponMartialHungaMunga, ueWeaponMartialPilum,
        ueWeaponMartialTubeArrowShooter,
    )
}

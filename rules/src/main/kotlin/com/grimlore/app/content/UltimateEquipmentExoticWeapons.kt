package com.grimlore.app.content

import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.WeaponProficiency

/**
 * Ultimate Equipment (2nd Printing) Chapter 1 "Exotic Weapons" (Table 1-6, pages 20-21) - the
 * weapons not already in Core (Aklys, Katana, Bo staff, Kusarigama, Meteor hammer, Bolas,
 * Boomerang, Hand crossbow, etc.). Baseline Core exotic weapons on this table (Kama, Nunchaku,
 * Bastard sword, Dwarven waraxe, Spiked chain, Whip, Sawtooth sabre, Elven curve blade, Dwarven
 * urgrosh, Orc double axe, Two-bladed sword, Shuriken, etc.) are exact reprints, excluded the
 * same way as the Simple/Martial slices. "Madu (leather/steel)" (dual price) and "Throwing
 * shield" (addon price) don't fit a single ItemDef.Weapon entry, same reasoning as the Martial
 * slice's shield-as-weapon rows. "Mancatcher" is excluded outright: its Critical column is
 * itself a dash (it's a grapple-only weapon with no normal critical multiplier), leaving no
 * sensible value for criticalRange rather than one to guess at. "Kyoketsu shoge" is excluded:
 * its Type column lists three damage types ("B, S, or P") in a comma-separated form this
 * table's parser doesn't handle, and guessing at which combination is real risks getting it
 * wrong.
 */
object UltimateEquipmentExoticWeapons {
    val ueWeaponExoticAklys = ItemDef.Weapon(id = "ue_weapon_exotic_aklys", name = "Aklys", cost = 5.0, weight = 2.0, damage = "1d6", criticalRange = "x2", damageTypes = setOf("bludgeoning"), proficiency = WeaponProficiency.EXOTIC, rangeIncrementFeet = 20)
    val ueWeaponExoticDanBong = ItemDef.Weapon(id = "ue_weapon_exotic_dan_bong", name = "Dan bong", cost = 0.1, weight = 0.0, damage = "1d3", criticalRange = "19-20/x2", damageTypes = setOf("bludgeoning"), proficiency = WeaponProficiency.EXOTIC, rangeIncrementFeet = 10)
    val ueWeaponExoticEmeiPiercer = ItemDef.Weapon(id = "ue_weapon_exotic_emei_piercer", name = "Emei piercer", cost = 3.0, weight = 0.0, damage = "1d3", criticalRange = "19-20/x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticFightingFan = ItemDef.Weapon(id = "ue_weapon_exotic_fighting_fan", name = "Fighting fan", cost = 5.0, weight = 0.0, damage = "1d4", criticalRange = "x3", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticKnuckleAxe = ItemDef.Weapon(id = "ue_weapon_exotic_knuckle_axe", name = "Knuckle axe", cost = 9.0, weight = 2.0, damage = "1d6", criticalRange = "x3", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticPata = ItemDef.Weapon(id = "ue_weapon_exotic_pata", name = "Pata", cost = 14.0, weight = 3.0, damage = "1d6", criticalRange = "x3", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticQuadrens = ItemDef.Weapon(id = "ue_weapon_exotic_quadrens", name = "Quadrens", cost = 8.0, weight = 2.0, damage = "1d6", criticalRange = "19-20/x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticScorpionWhip = ItemDef.Weapon(id = "ue_weapon_exotic_scorpion_whip", name = "Scorpion whip", cost = 5.0, weight = 3.0, damage = "1d4", criticalRange = "x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticSica = ItemDef.Weapon(id = "ue_weapon_exotic_sica", name = "Sica", cost = 10.0, weight = 2.0, damage = "1d6", criticalRange = "x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticSwordbreakerDagger = ItemDef.Weapon(id = "ue_weapon_exotic_swordbreaker_dagger", name = "Swordbreaker dagger", cost = 10.0, weight = 3.0, damage = "1d4", criticalRange = "x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticTekkoKagi = ItemDef.Weapon(id = "ue_weapon_exotic_tekko_kagi", name = "Tekko-kagi", cost = 2.0, weight = 0.0, damage = "1d3", criticalRange = "x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticWakizashi = ItemDef.Weapon(id = "ue_weapon_exotic_wakizashi", name = "Wakizashi", cost = 35.0, weight = 2.0, damage = "1d6", criticalRange = "18-20/x2", damageTypes = setOf("piercing", "slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticFalcata = ItemDef.Weapon(id = "ue_weapon_exotic_falcata", name = "Falcata", cost = 18.0, weight = 4.0, damage = "1d8", criticalRange = "19-20/x3", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticGreatTerbutje = ItemDef.Weapon(id = "ue_weapon_exotic_great_terbutje", name = "Great terbutje", cost = 12.0, weight = 4.0, damage = "1d10", criticalRange = "19-20/x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticHookedAxe = ItemDef.Weapon(id = "ue_weapon_exotic_hooked_axe", name = "Hooked axe", cost = 20.0, weight = 7.0, damage = "1d8", criticalRange = "x3", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticKatana = ItemDef.Weapon(id = "ue_weapon_exotic_katana", name = "Katana", cost = 50.0, weight = 6.0, damage = "1d8", criticalRange = "18-20/x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticKhopesh = ItemDef.Weapon(id = "ue_weapon_exotic_khopesh", name = "Khopesh", cost = 20.0, weight = 8.0, damage = "1d8", criticalRange = "19-20/x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticNineSectionWhip = ItemDef.Weapon(id = "ue_weapon_exotic_nine_section_whip", name = "Nine-section whip", cost = 8.0, weight = 3.0, damage = "1d8", criticalRange = "19-20/x2", damageTypes = setOf("bludgeoning"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticRhokaSword = ItemDef.Weapon(id = "ue_weapon_exotic_rhoka_sword", name = "Rhoka sword", cost = 25.0, weight = 6.0, damage = "1d8", criticalRange = "18-20/x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticSawtoothSabre = ItemDef.Weapon(id = "ue_weapon_exotic_sawtooth_sabre", name = "Sawtooth sabre", cost = 35.0, weight = 2.0, damage = "1d8", criticalRange = "19-20/x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticShotel = ItemDef.Weapon(id = "ue_weapon_exotic_shotel", name = "Shotel", cost = 30.0, weight = 3.0, damage = "1d8", criticalRange = "x3", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticTaiaha = ItemDef.Weapon(id = "ue_weapon_exotic_taiaha", name = "Taiaha", cost = 10.0, weight = 8.0, damage = "1d10/1d6", criticalRange = "x2/x3", damageTypes = setOf("bludgeoning", "piercing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticTempleSword = ItemDef.Weapon(id = "ue_weapon_exotic_temple_sword", name = "Temple sword", cost = 30.0, weight = 3.0, damage = "1d8", criticalRange = "19-20/x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticUrumi = ItemDef.Weapon(id = "ue_weapon_exotic_urumi", name = "Urumi", cost = 30.0, weight = 6.0, damage = "1d8", criticalRange = "18-20/x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticWahaika = ItemDef.Weapon(id = "ue_weapon_exotic_wahaika", name = "Wahaika", cost = 3.0, weight = 3.0, damage = "1d6", criticalRange = "x2", damageTypes = setOf("bludgeoning"), proficiency = WeaponProficiency.EXOTIC, rangeIncrementFeet = 10)
    val ueWeaponExoticBoStaff = ItemDef.Weapon(id = "ue_weapon_exotic_bo_staff", name = "Bo staff", cost = 1.0, weight = 3.0, damage = "1d6/1d6", criticalRange = "x2", damageTypes = setOf("bludgeoning"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticChainSpear = ItemDef.Weapon(id = "ue_weapon_exotic_chain_spear", name = "Chain spear", cost = 15.0, weight = 13.0, damage = "1d6/1d6", criticalRange = "x2", damageTypes = setOf("piercing", "slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticDoubleWalkingStickKatana = ItemDef.Weapon(id = "ue_weapon_exotic_double_walking_stick_katana", name = "Double walking stick katana", cost = 50.0, weight = 6.0, damage = "1d6", criticalRange = "19-20/x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticDoubleChainedKama = ItemDef.Weapon(id = "ue_weapon_exotic_double_chained_kama", name = "Double-chained kama", cost = 8.0, weight = 4.0, damage = "1d6/1d6", criticalRange = "x2", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticFlyingBlade = ItemDef.Weapon(id = "ue_weapon_exotic_flying_blade", name = "Flying blade", cost = 40.0, weight = 12.0, damage = "1d12", criticalRange = "x3", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticHarpoon = ItemDef.Weapon(id = "ue_weapon_exotic_harpoon", name = "Harpoon", cost = 5.0, weight = 16.0, damage = "1d8", criticalRange = "x3", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.EXOTIC, rangeIncrementFeet = 10)
    val ueWeaponExoticKusarigama = ItemDef.Weapon(id = "ue_weapon_exotic_kusarigama", name = "Kusarigama", cost = 12.0, weight = 3.0, damage = "1d3/1d6", criticalRange = "x2", damageTypes = setOf("bludgeoning", "slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticMeteorHammer = ItemDef.Weapon(id = "ue_weapon_exotic_meteor_hammer", name = "Meteor hammer", cost = 10.0, weight = 10.0, damage = "1d8", criticalRange = "x2", damageTypes = setOf("bludgeoning"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticSevenBranchedSword = ItemDef.Weapon(id = "ue_weapon_exotic_seven_branched_sword", name = "Seven-branched sword", cost = 50.0, weight = 7.0, damage = "1d10", criticalRange = "x3", damageTypes = setOf("slashing"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticTetsubo = ItemDef.Weapon(id = "ue_weapon_exotic_tetsubo", name = "Tetsubo", cost = 20.0, weight = 10.0, damage = "1d10", criticalRange = "x4", damageTypes = setOf("bludgeoning"), proficiency = WeaponProficiency.EXOTIC)
    val ueWeaponExoticBoomerang = ItemDef.Weapon(id = "ue_weapon_exotic_boomerang", name = "Boomerang", cost = 3.0, weight = 3.0, damage = "1d6", criticalRange = "x2", damageTypes = setOf("bludgeoning"), proficiency = WeaponProficiency.EXOTIC, rangeIncrementFeet = 30)
    val ueWeaponExoticDoubleCrossbow = ItemDef.Weapon(id = "ue_weapon_exotic_double_crossbow", name = "Double crossbow", cost = 300.0, weight = 18.0, damage = "1d8", criticalRange = "19-20/x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.EXOTIC, rangeIncrementFeet = 80)
    val ueWeaponExoticKestros = ItemDef.Weapon(id = "ue_weapon_exotic_kestros", name = "Kestros", cost = 1.0, weight = 1.0, damage = "1d8", criticalRange = "x3", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.EXOTIC, rangeIncrementFeet = 50)
    val ueWeaponExoticRepeatingHandCrossbow = ItemDef.Weapon(id = "ue_weapon_exotic_repeating_hand_crossbow", name = "Repeating hand crossbow", cost = 800.0, weight = 4.0, damage = "1d4", criticalRange = "19-20/x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.EXOTIC, rangeIncrementFeet = 30)
    val ueWeaponExoticRopeDart = ItemDef.Weapon(id = "ue_weapon_exotic_rope_dart", name = "Rope dart", cost = 1.0, weight = 0.0, damage = "1d4", criticalRange = "x2", damageTypes = setOf("piercing"), proficiency = WeaponProficiency.EXOTIC, rangeIncrementFeet = 20)

    val all: List<ItemDef> = listOf(
        ueWeaponExoticAklys, ueWeaponExoticDanBong, ueWeaponExoticEmeiPiercer, ueWeaponExoticFightingFan,
        ueWeaponExoticKnuckleAxe, ueWeaponExoticPata, ueWeaponExoticQuadrens, ueWeaponExoticScorpionWhip,
        ueWeaponExoticSica, ueWeaponExoticSwordbreakerDagger, ueWeaponExoticTekkoKagi, ueWeaponExoticWakizashi,
        ueWeaponExoticFalcata, ueWeaponExoticGreatTerbutje, ueWeaponExoticHookedAxe, ueWeaponExoticKatana,
        ueWeaponExoticKhopesh, ueWeaponExoticNineSectionWhip, ueWeaponExoticRhokaSword, ueWeaponExoticSawtoothSabre,
        ueWeaponExoticShotel, ueWeaponExoticTaiaha, ueWeaponExoticTempleSword, ueWeaponExoticUrumi,
        ueWeaponExoticWahaika, ueWeaponExoticBoStaff, ueWeaponExoticChainSpear, ueWeaponExoticDoubleWalkingStickKatana,
        ueWeaponExoticDoubleChainedKama, ueWeaponExoticFlyingBlade, ueWeaponExoticHarpoon, ueWeaponExoticKusarigama,
        ueWeaponExoticMeteorHammer, ueWeaponExoticSevenBranchedSword, ueWeaponExoticTetsubo, ueWeaponExoticBoomerang,
        ueWeaponExoticDoubleCrossbow, ueWeaponExoticKestros, ueWeaponExoticRepeatingHandCrossbow, ueWeaponExoticRopeDart,
    )
}

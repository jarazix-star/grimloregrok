package com.grimlore.app.content

import com.grimlore.app.model.ItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 1 "Ammunition" (Table 1-7, page 22). "Arrows (20)"
 * is an exact Core reprint; "Blowgun darts", "Crossbow bolts", and "Sling bullets" are
 * reordered-name Core reprints (Core's "Darts, Blowgun"/"Bolts, Crossbow"/"Bullets, Sling")
 * caught by the word-set + price/weight cross-check.
 */
object UltimateEquipmentAmmunition {
    val ueAmmoAtlatlDart = ItemDef.Gear(id = "ue_ammo_atlatl_dart", name = "Atlatl dart", cost = 1.0, weight = 2.0)
    val ueAmmoBambooShaftArrows10 = ItemDef.Gear(id = "ue_ammo_bamboo_shaft_arrows_10", name = "Bamboo shaft arrows (10)", cost = 1.0, weight = 0.5)
    val ueAmmoBluntArrows20 = ItemDef.Gear(id = "ue_ammo_blunt_arrows_20", name = "Blunt arrows (20)", cost = 2.0, weight = 3.0)
    val ueAmmoFlightArrows20 = ItemDef.Gear(id = "ue_ammo_flight_arrows_20", name = "Flight arrows (20)", cost = 2.0, weight = 3.0)
    val ueAmmoKestrosDart10 = ItemDef.Gear(id = "ue_ammo_kestros_dart_10", name = "Kestros dart (10)", cost = 5.0, weight = 5.0)
    val ueAmmoRepeatingCrossbowBolts5 = ItemDef.Gear(id = "ue_ammo_repeating_crossbow_bolts_5", name = "Repeating crossbow bolts (5)", cost = 1.0, weight = 1.0)
    val ueAmmoSmokeArrow = ItemDef.Gear(id = "ue_ammo_smoke_arrow", name = "Smoke arrow", cost = 10.0, weight = 0.0)
    val ueAmmoWhistlingArrows20 = ItemDef.Gear(id = "ue_ammo_whistling_arrows_20", name = "Whistling arrows (20)", cost = 2.0, weight = 3.0)

    val all: List<ItemDef> = listOf(
        ueAmmoAtlatlDart, ueAmmoBambooShaftArrows10, ueAmmoBluntArrows20, ueAmmoFlightArrows20, ueAmmoKestrosDart10, ueAmmoRepeatingCrossbowBolts5,
        ueAmmoSmokeArrow, ueAmmoWhistlingArrows20,
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.ItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 2 "Alchemical Remedies" (page 101) and "Alchemical
 * Tools" (page 103). Trailing Craft DC numbers from the source table are stripped before
 * parsing (not modeled - matches the project's existing DC-less treatment of Core's own
 * alchemical items). "Antitoxin" excluded as a reprint of Core's "Antitoxin (vial)".
 * "Alchemical Weapons" (page 107) and "Poisons" (page 111) are deliberately not covered:
 * both tables use damage/onset/frequency/cure columns instead of a weight column, which
 * ItemDef.Gear has no field for and Core's own precedent doesn't model either.
 */
object UltimateEquipmentAlchemicalItems {
    val ueAlchAlchemicalGrease = ItemDef.Gear(id = "ue_alch_alchemical_grease", name = "Alchemical grease", cost = 5.0, weight = 1.0)
    val ueAlchAlchemistsKindness = ItemDef.Gear(id = "ue_alch_alchemists_kindness", name = "Alchemist's kindness", cost = 1.0, weight = 0.0)
    val ueAlchAntiplague = ItemDef.Gear(id = "ue_alch_antiplague", name = "Antiplague", cost = 50.0, weight = 0.0)
    val ueAlchBladeguard = ItemDef.Gear(id = "ue_alch_bladeguard", name = "Bladeguard", cost = 40.0, weight = 0.0)
    val ueAlchFireWardGel = ItemDef.Gear(id = "ue_alch_fire_ward_gel", name = "Fire ward gel", cost = 150.0, weight = 1.0)
    val ueAlchFrostWardGel = ItemDef.Gear(id = "ue_alch_frost_ward_gel", name = "Frost ward gel", cost = 150.0, weight = 1.0)
    val ueAlchMeditationTea = ItemDef.Gear(id = "ue_alch_meditation_tea", name = "Meditation tea", cost = 30.0, weight = 0.0)
    val ueAlchPadzahr = ItemDef.Gear(id = "ue_alch_padzahr", name = "Padzahr", cost = 80.0, weight = 0.0)
    val ueAlchSmellingSalts = ItemDef.Gear(id = "ue_alch_smelling_salts", name = "Smelling salts", cost = 25.0, weight = 0.0)
    val ueAlchSootheSyrup = ItemDef.Gear(id = "ue_alch_soothe_syrup", name = "Soothe syrup", cost = 25.0, weight = 0.5)
    val ueAlchSoulStimulant = ItemDef.Gear(id = "ue_alch_soul_stimulant", name = "Soul stimulant", cost = 300.0, weight = 0.0)
    val ueAlchTrollOil = ItemDef.Gear(id = "ue_alch_troll_oil", name = "Troll oil", cost = 50.0, weight = 1.0)
    val ueAlchTwitchTonic = ItemDef.Gear(id = "ue_alch_twitch_tonic", name = "Twitch tonic", cost = 45.0, weight = 0.0)
    val ueAlchVerminRepellent = ItemDef.Gear(id = "ue_alch_vermin_repellent", name = "Vermin repellent", cost = 5.0, weight = 0.0)
    val ueAlchWismuthSalix = ItemDef.Gear(id = "ue_alch_wismuth_salix", name = "Wismuth salix", cost = 30.0, weight = 0.0)
    val ueAlchAlchemicalCement = ItemDef.Gear(id = "ue_alch_alchemical_cement", name = "Alchemical cement", cost = 5.0, weight = 2.0)
    val ueAlchAlchemicalGlue = ItemDef.Gear(id = "ue_alch_alchemical_glue", name = "Alchemical glue", cost = 20.0, weight = 0.5)
    val ueAlchAlchemicalGlueAccelerant = ItemDef.Gear(id = "ue_alch_alchemical_glue_accelerant", name = "Alchemical glue accelerant", cost = 25.0, weight = 0.0)
    val ueAlchAlchemicalSolvent = ItemDef.Gear(id = "ue_alch_alchemical_solvent", name = "Alchemical solvent", cost = 20.0, weight = 0.5)
    val ueAlchArmorOintment = ItemDef.Gear(id = "ue_alch_armor_ointment", name = "Armor ointment", cost = 30.0, weight = 1.0)
    val ueAlchBlackfireClay = ItemDef.Gear(id = "ue_alch_blackfire_clay", name = "Blackfire clay", cost = 20.0, weight = 10.0)
    val ueAlchBloodblock = ItemDef.Gear(id = "ue_alch_bloodblock", name = "Bloodblock", cost = 25.0, weight = 0.0)
    val ueAlchBuoyantBalloon = ItemDef.Gear(id = "ue_alch_buoyant_balloon", name = "Buoyant balloon", cost = 10.0, weight = 1.0)
    val ueAlchCandlerod = ItemDef.Gear(id = "ue_alch_candlerod", name = "Candlerod", cost = 1.0, weight = 1.0)
    val ueAlchCastingPlaster = ItemDef.Gear(id = "ue_alch_casting_plaster", name = "Casting plaster", cost = 0.5, weight = 5.0)
    val ueAlchChillCream = ItemDef.Gear(id = "ue_alch_chill_cream", name = "Chill cream", cost = 15.0, weight = 1.0)
    val ueAlchDefoliant = ItemDef.Gear(id = "ue_alch_defoliant", name = "Defoliant", cost = 30.0, weight = 0.0)
    val ueAlchEmbalmingFluid = ItemDef.Gear(id = "ue_alch_embalming_fluid", name = "Embalming fluid", cost = 50.0, weight = 10.0)
    val ueAlchFoamingPowder = ItemDef.Gear(id = "ue_alch_foaming_powder", name = "Foaming powder", cost = 10.0, weight = 1.0)
    val ueAlchGlowingInk = ItemDef.Gear(id = "ue_alch_glowing_ink", name = "Glowing ink", cost = 5.0, weight = 0.0)
    val ueAlchImpactFoam = ItemDef.Gear(id = "ue_alch_impact_foam", name = "Impact foam", cost = 25.0, weight = 1.0)
    val ueAlchInvisibleInkSimple = ItemDef.Gear(id = "ue_alch_invisible_ink_simple", name = "Invisible ink (simple)", cost = 2.0, weight = 0.0)
    val ueAlchInvisibleInkAverage = ItemDef.Gear(id = "ue_alch_invisible_ink_average", name = "Invisible ink (average)", cost = 10.0, weight = 0.0)
    val ueAlchInvisibleInkGood = ItemDef.Gear(id = "ue_alch_invisible_ink_good", name = "Invisible ink (good)", cost = 25.0, weight = 0.0)
    val ueAlchInvisibleInkSuperior = ItemDef.Gear(id = "ue_alch_invisible_ink_superior", name = "Invisible ink (superior)", cost = 75.0, weight = 0.0)
    val ueAlchLightDetector = ItemDef.Gear(id = "ue_alch_light_detector", name = "Light detector", cost = 1.0, weight = 0.0)
    val ueAlchMarkerDye = ItemDef.Gear(id = "ue_alch_marker_dye", name = "Marker dye", cost = 15.0, weight = 1.0)
    val ueAlchMendingPaste = ItemDef.Gear(id = "ue_alch_mending_paste", name = "Mending paste", cost = 25.0, weight = 0.5)
    val ueAlchNushadir = ItemDef.Gear(id = "ue_alch_nushadir", name = "Nushadir", cost = 10.0, weight = 1.0)
    val ueAlchRustingPowder = ItemDef.Gear(id = "ue_alch_rusting_powder", name = "Rusting powder", cost = 60.0, weight = 0.0)
    val ueAlchScentCloak = ItemDef.Gear(id = "ue_alch_scent_cloak", name = "Scent cloak", cost = 20.0, weight = 2.0)
    val ueAlchSmokePellet = ItemDef.Gear(id = "ue_alch_smoke_pellet", name = "Smoke pellet", cost = 25.0, weight = 0.0)
    val ueAlchTindertwig = ItemDef.Gear(id = "ue_alch_tindertwig", name = "Tindertwig", cost = 1.0, weight = 0.0)
    val ueAlchWaterPurificationSponge = ItemDef.Gear(id = "ue_alch_water_purification_sponge", name = "Water purification sponge", cost = 25.0, weight = 1.0)
    val ueAlchWeaponBlanchAdamantine = ItemDef.Gear(id = "ue_alch_weapon_blanch_adamantine", name = "Weapon blanch (adamantine)", cost = 100.0, weight = 0.5)
    val ueAlchWeaponBlanchColdIron = ItemDef.Gear(id = "ue_alch_weapon_blanch_cold_iron", name = "Weapon blanch (cold iron)", cost = 20.0, weight = 0.5)
    val ueAlchWeaponBlanchSilver = ItemDef.Gear(id = "ue_alch_weapon_blanch_silver", name = "Weapon blanch (silver)", cost = 5.0, weight = 0.5)

    val all: List<ItemDef> = listOf(
        ueAlchAlchemicalGrease, ueAlchAlchemistsKindness, ueAlchAntiplague, ueAlchBladeguard, ueAlchFireWardGel, ueAlchFrostWardGel,
        ueAlchMeditationTea, ueAlchPadzahr, ueAlchSmellingSalts, ueAlchSootheSyrup, ueAlchSoulStimulant, ueAlchTrollOil,
        ueAlchTwitchTonic, ueAlchVerminRepellent, ueAlchWismuthSalix, ueAlchAlchemicalCement, ueAlchAlchemicalGlue, ueAlchAlchemicalGlueAccelerant,
        ueAlchAlchemicalSolvent, ueAlchArmorOintment, ueAlchBlackfireClay, ueAlchBloodblock, ueAlchBuoyantBalloon, ueAlchCandlerod,
        ueAlchCastingPlaster, ueAlchChillCream, ueAlchDefoliant, ueAlchEmbalmingFluid, ueAlchFoamingPowder, ueAlchGlowingInk,
        ueAlchImpactFoam, ueAlchInvisibleInkSimple, ueAlchInvisibleInkAverage, ueAlchInvisibleInkGood, ueAlchInvisibleInkSuperior, ueAlchLightDetector,
        ueAlchMarkerDye, ueAlchMendingPaste, ueAlchNushadir, ueAlchRustingPowder, ueAlchScentCloak, ueAlchSmokePellet,
        ueAlchTindertwig, ueAlchWaterPurificationSponge, ueAlchWeaponBlanchAdamantine, ueAlchWeaponBlanchColdIron, ueAlchWeaponBlanchSilver,
    )
}

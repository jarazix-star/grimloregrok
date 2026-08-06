package com.grimlore.app.content

import com.grimlore.app.model.ItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 2 "Tools and Skill Kits" (Table 2-2, pages 76-78).
 * Same transcription policy as UltimateEquipmentAdventuringGear.kt: name/cost/weight only (no
 * description field on ItemDef.Gear). True reprints of existing Core items are skipped, including
 * three caught only by a word-set + price/weight cross-check rather than exact name matching
 * (Masterwork tool = Core's Tool, Masterwork; Merchant's scale = Core's Scale, Merchant's;
 * Spellbook = Core's Spellbook, Wizard's (blank), all identical price and weight). One item
 * (Anvil) excluded because its table weight is a range (10-100 lbs) rather than a single value.
 */
object UltimateEquipmentToolsAndSkillKits {
    val ueToolAbacus = ItemDef.Gear(id = "ue_tool_abacus", name = "Abacus", cost = 2.0, weight = 2.0)
    val ueToolAlchemyCraftingKit = ItemDef.Gear(id = "ue_tool_alchemy_crafting_kit", name = "Alchemy crafting kit", cost = 25.0, weight = 50.0)
    val ueToolAntidoteKit = ItemDef.Gear(id = "ue_tool_antidote_kit", name = "Antidote kit", cost = 100.0, weight = 3.0)
    val ueToolBalancingPole = ItemDef.Gear(id = "ue_tool_balancing_pole", name = "Balancing pole", cost = 0.8, weight = 12.0)
    val ueToolBearTrap = ItemDef.Gear(id = "ue_tool_bear_trap", name = "Bear trap", cost = 2.0, weight = 10.0)
    val ueToolBellows = ItemDef.Gear(id = "ue_tool_bellows", name = "Bellows", cost = 1.0, weight = 3.0)
    val ueToolFootprintBook = ItemDef.Gear(id = "ue_tool_footprint_book", name = "Footprint book", cost = 50.0, weight = 3.0)
    val ueToolForgersKit = ItemDef.Gear(id = "ue_tool_forgers_kit", name = "Forger's kit", cost = 200.0, weight = 6.0)
    val ueToolFormulaBook = ItemDef.Gear(id = "ue_tool_formula_book", name = "Formula book", cost = 15.0, weight = 3.0)
    val ueToolFortuneTellersDeckCommon = ItemDef.Gear(id = "ue_tool_fortune_tellers_deck_common", name = "Fortune-teller's deck, common", cost = 1.0, weight = 0.5)
    val ueToolFortuneTellersDeckQuality = ItemDef.Gear(id = "ue_tool_fortune_tellers_deck_quality", name = "Fortune-teller's deck, quality", cost = 25.0, weight = 1.0)
    val ueToolFortuneTellersDeckMasterwork = ItemDef.Gear(id = "ue_tool_fortune_tellers_deck_masterwork", name = "Fortune-teller's deck, masterwork", cost = 50.0, weight = 1.0)
    val ueToolJugglersKit = ItemDef.Gear(id = "ue_tool_jugglers_kit", name = "Juggler's kit", cost = 15.0, weight = 10.0)
    val ueToolLeechingKit = ItemDef.Gear(id = "ue_tool_leeching_kit", name = "Leeching kit", cost = 5.0, weight = 5.0)
    val ueToolMapmakersKit = ItemDef.Gear(id = "ue_tool_mapmakers_kit", name = "Mapmaker's kit", cost = 10.0, weight = 2.0)
    val ueToolMidwifesKit = ItemDef.Gear(id = "ue_tool_midwifes_kit", name = "Midwife's kit", cost = 10.0, weight = 2.0)
    val ueToolParasol = ItemDef.Gear(id = "ue_tool_parasol", name = "Parasol", cost = 1.0, weight = 2.0)
    val ueToolParasolUmbrella = ItemDef.Gear(id = "ue_tool_parasol_umbrella", name = "Parasol (umbrella)", cost = 2.0, weight = 3.0)
    val ueToolPortableAlchemistsLab = ItemDef.Gear(id = "ue_tool_portable_alchemists_lab", name = "Portable alchemist's lab", cost = 75.0, weight = 20.0)
    val ueToolPortableAltar = ItemDef.Gear(id = "ue_tool_portable_altar", name = "Portable altar", cost = 250.0, weight = 40.0)
    val ueToolPortraitBook = ItemDef.Gear(id = "ue_tool_portrait_book", name = "Portrait book", cost = 10.0, weight = 3.0)
    val ueToolStretcher = ItemDef.Gear(id = "ue_tool_stretcher", name = "Stretcher", cost = 1.0, weight = 10.0)
    val ueToolSurgeonsTools = ItemDef.Gear(id = "ue_tool_surgeons_tools", name = "Surgeon's tools", cost = 20.0, weight = 5.0)
    val ueToolSymptomKit = ItemDef.Gear(id = "ue_tool_symptom_kit", name = "Symptom kit", cost = 25.0, weight = 5.0)
    val ueToolTravelingFormulaBook = ItemDef.Gear(id = "ue_tool_traveling_formula_book", name = "Traveling formula book", cost = 10.0, weight = 1.0)
    val ueToolTravelingSpellbook = ItemDef.Gear(id = "ue_tool_traveling_spellbook", name = "Traveling spellbook", cost = 10.0, weight = 1.0)
    val ueToolVeterinariansKit = ItemDef.Gear(id = "ue_tool_veterinarians_kit", name = "Veterinarian's kit", cost = 25.0, weight = 1.0)

    val all: List<ItemDef> = listOf(
        ueToolAbacus, ueToolAlchemyCraftingKit, ueToolAntidoteKit, ueToolBalancingPole, ueToolBearTrap, ueToolBellows,
        ueToolFootprintBook, ueToolForgersKit, ueToolFormulaBook, ueToolFortuneTellersDeckCommon, ueToolFortuneTellersDeckQuality, ueToolFortuneTellersDeckMasterwork,
        ueToolJugglersKit, ueToolLeechingKit, ueToolMapmakersKit, ueToolMidwifesKit, ueToolParasol, ueToolParasolUmbrella,
        ueToolPortableAlchemistsLab, ueToolPortableAltar, ueToolPortraitBook, ueToolStretcher, ueToolSurgeonsTools, ueToolSymptomKit,
        ueToolTravelingFormulaBook, ueToolTravelingSpellbook, ueToolVeterinariansKit,
    )
}

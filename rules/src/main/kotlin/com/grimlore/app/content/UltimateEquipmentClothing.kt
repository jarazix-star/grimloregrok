package com.grimlore.app.content

import com.grimlore.app.model.ItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 2 "Clothing" (page 89). Same transcription policy as
 * the rest of this ingestion: name/cost/weight only, true Core reprints skipped (most of the
 * named "outfits" - Artisan's, Cleric's vestments, Cold-Weather, Courtier's, Entertainer's,
 * Explorer's, Monk's, Noble's, Peasant's, Royal, Scholar's, Traveler's - are already in
 * CoreItems). Range-priced entries (Caul, Decorative trim, Hat, Hennin, Mask, Monster mask,
 * Reversible cloak, Scarf, Wig) and one addon-price item (Tear-away clothing, a modification cost
 * rather than a standalone item) are excluded rather than guessed at.
 */
object UltimateEquipmentClothing {
    val ueClothingCleats = ItemDef.Gear(id = "ue_clothing_cleats", name = "Cleats", cost = 5.0, weight = 2.0)
    val ueClothingDivingSuit = ItemDef.Gear(id = "ue_clothing_diving_suit", name = "Diving suit", cost = 10.0, weight = 2.0)
    val ueClothingFireResistantBoots = ItemDef.Gear(id = "ue_clothing_fire_resistant_boots", name = "Fire-resistant boots", cost = 20.0, weight = 2.0)
    val ueClothingFurs = ItemDef.Gear(id = "ue_clothing_furs", name = "Furs", cost = 12.0, weight = 5.0)
    val ueClothingHotWeatherOutfit = ItemDef.Gear(id = "ue_clothing_hot_weather_outfit", name = "Hot weather outfit", cost = 8.0, weight = 4.0)
    val ueClothingIceSkates = ItemDef.Gear(id = "ue_clothing_ice_skates", name = "Ice skates", cost = 1.0, weight = 2.0)
    val ueClothingKilt = ItemDef.Gear(id = "ue_clothing_kilt", name = "Kilt", cost = 0.2, weight = 1.0)
    val ueClothingPatchworkCloak = ItemDef.Gear(id = "ue_clothing_patchwork_cloak", name = "Patchwork cloak", cost = 5.0, weight = 0.5)
    val ueClothingPickpocketsOutfit = ItemDef.Gear(id = "ue_clothing_pickpockets_outfit", name = "Pickpocket's outfit", cost = 5.0, weight = 3.0)
    val ueClothingPocketedScarf = ItemDef.Gear(id = "ue_clothing_pocketed_scarf", name = "Pocketed scarf", cost = 8.0, weight = 0.5)
    val ueClothingPoncho = ItemDef.Gear(id = "ue_clothing_poncho", name = "Poncho", cost = 0.5, weight = 2.0)
    val ueClothingReinforcedScarf = ItemDef.Gear(id = "ue_clothing_reinforced_scarf", name = "Reinforced scarf", cost = 10.0, weight = 1.0)
    val ueClothingSkis = ItemDef.Gear(id = "ue_clothing_skis", name = "Skis", cost = 5.0, weight = 20.0)
    val ueClothingSnowshoes = ItemDef.Gear(id = "ue_clothing_snowshoes", name = "Snowshoes", cost = 5.0, weight = 4.0)
    val ueClothingSoldiersUniform = ItemDef.Gear(id = "ue_clothing_soldiers_uniform", name = "Soldier's uniform", cost = 1.0, weight = 5.0)
    val ueClothingTabard = ItemDef.Gear(id = "ue_clothing_tabard", name = "Tabard", cost = 5.0, weight = 1.0)

    val all: List<ItemDef> = listOf(
        ueClothingCleats, ueClothingDivingSuit, ueClothingFireResistantBoots, ueClothingFurs, ueClothingHotWeatherOutfit, ueClothingIceSkates,
        ueClothingKilt, ueClothingPatchworkCloak, ueClothingPickpocketsOutfit, ueClothingPocketedScarf, ueClothingPoncho, ueClothingReinforcedScarf,
        ueClothingSkis, ueClothingSnowshoes, ueClothingSoldiersUniform, ueClothingTabard,
    )
}

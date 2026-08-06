package com.grimlore.app.content

import com.grimlore.app.model.ItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 2 "Entertainment and Trade Goods", games sub-table
 * only (page 92). The Trade Goods sub-table (page 93) is deliberately not covered: its rows are
 * keyed by price with several comma-separated commodities sharing one row ("1 cp: Guinea pig,
 * rat, wheat (1 lb.)"), a shape that doesn't reduce to one name/cost/weight ItemDef.Gear entry
 * per row, and raw trade commodities aren't really inventory equipment anyway.
 */
object UltimateEquipmentEntertainment {
    val ueEntBall2In = ItemDef.Gear(id = "ue_ent_ball_2_in", name = "Ball (2 in.)", cost = 0.08, weight = 0.0)
    val ueEntBall5In = ItemDef.Gear(id = "ue_ent_ball_5_in", name = "Ball (5 in.)", cost = 0.2, weight = 0.0)
    val ueEntBall10In = ItemDef.Gear(id = "ue_ent_ball_10_in", name = "Ball (10 in.)", cost = 6.0, weight = 1.0)
    val ueEntBilliardsGear = ItemDef.Gear(id = "ue_ent_billiards_gear", name = "Billiards gear", cost = 0.5, weight = 8.0)
    val ueEntCroquetSet = ItemDef.Gear(id = "ue_ent_croquet_set", name = "Croquet set", cost = 0.5, weight = 10.0)
    val ueEntDartboardSet = ItemDef.Gear(id = "ue_ent_dartboard_set", name = "Dartboard set", cost = 0.5, weight = 10.0)
    val ueEntDice = ItemDef.Gear(id = "ue_ent_dice", name = "Dice", cost = 0.1, weight = 0.0)
    val ueEntHorseshoesGame = ItemDef.Gear(id = "ue_ent_horseshoes_game", name = "Horseshoes game", cost = 0.5, weight = 3.0)
    val ueEntLoadedDiceAverage = ItemDef.Gear(id = "ue_ent_loaded_dice_average", name = "Loaded dice, average", cost = 10.0, weight = 0.0)
    val ueEntLoadedDiceSuperior = ItemDef.Gear(id = "ue_ent_loaded_dice_superior", name = "Loaded dice, superior", cost = 50.0, weight = 0.0)
    val ueEntMarkedCards = ItemDef.Gear(id = "ue_ent_marked_cards", name = "Marked cards", cost = 1.0, weight = 1.0)
    val ueEntPoloGear = ItemDef.Gear(id = "ue_ent_polo_gear", name = "Polo gear", cost = 0.5, weight = 5.0)
    val ueEntRoundersGear = ItemDef.Gear(id = "ue_ent_rounders_gear", name = "Rounders gear", cost = 0.1, weight = 0.5)
    val ueEntTennisGear = ItemDef.Gear(id = "ue_ent_tennis_gear", name = "Tennis gear", cost = 0.3, weight = 3.0)

    val all: List<ItemDef> = listOf(
        ueEntBall2In, ueEntBall5In, ueEntBall10In, ueEntBilliardsGear, ueEntCroquetSet, ueEntDartboardSet,
        ueEntDice, ueEntHorseshoesGame, ueEntLoadedDiceAverage, ueEntLoadedDiceSuperior, ueEntMarkedCards, ueEntPoloGear,
        ueEntRoundersGear, ueEntTennisGear,
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.ItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 2 "Adventuring Gear" (Table 2-1, pages 56-58),
 * the first slice of the book's ingestion - see CHANGELOG for scope notes. Every entry is
 * transcribed directly from the price table (name/cost/weight only - ItemDef.Gear carries no
 * description field, matching Core's own mundane-gear entries). Items that exactly reprint an
 * existing Core Rulebook item (same name and price/weight) are skipped rather than duplicated;
 * same-named items with different stats (e.g. "Backpack, masterwork") are kept as distinct
 * entries. One item (Cavalier's kit) was excluded outright: the PDF's text layer renders its
 * weight as a corrupted "112" with no plausible reconstruction from context, so it's left out
 * rather than guessed at. A dozen more true reprints only caught later by a word-set +
 * price/weight cross-check (e.g. "Belt pouch" = Core's "Pouch, Belt (empty)", "Ladder" = Core's
 * "Ladder, 10-Foot") were removed after the fact - see CHANGELOG.
 */
object UltimateEquipmentAdventuringGear {
    val ueAirBladder = ItemDef.Gear(id = "ue_air_bladder", name = "Air bladder", cost = 0.1, weight = 0.5)
    val ueAlchemistsKit = ItemDef.Gear(id = "ue_alchemists_kit", name = "Alchemist's kit", cost = 40.0, weight = 24.0)
    val ueAnimalGlue = ItemDef.Gear(id = "ue_animal_glue", name = "Animal glue", cost = 0.5, weight = 0.5)
    val ueAreaMap = ItemDef.Gear(id = "ue_area_map", name = "Area map", cost = 50.0, weight = 2.0)
    val ueAstrolabe = ItemDef.Gear(id = "ue_astrolabe", name = "Astrolabe", cost = 1000.0, weight = 6.0)
    val ueBackpackMasterwork = ItemDef.Gear(id = "ue_backpack_masterwork", name = "Backpack, masterwork", cost = 50.0, weight = 4.0)
    val ueBandolier = ItemDef.Gear(id = "ue_bandolier", name = "Bandolier", cost = 0.5, weight = 0.0)
    val ueBarbariansKit = ItemDef.Gear(id = "ue_barbarians_kit", name = "Barbarian's kit", cost = 9.0, weight = 26.0)
    val ueBarbedVest = ItemDef.Gear(id = "ue_barbed_vest", name = "Barbed vest", cost = 10.0, weight = 4.0)
    val ueBardsKit = ItemDef.Gear(id = "ue_bards_kit", name = "Bard's kit", cost = 41.0, weight = 33.5)
    val ueBellNet = ItemDef.Gear(id = "ue_bell_net", name = "Bell net", cost = 2.0, weight = 2.0)
    val ueBlueBook = ItemDef.Gear(id = "ue_blue_book", name = "Blue book", cost = 5.0, weight = 1.0)
    val ueBookOfLetters = ItemDef.Gear(id = "ue_book_of_letters", name = "Book of letters", cost = 50.0, weight = 3.0)
    val ueBreakawayChains = ItemDef.Gear(id = "ue_breakaway_chains", name = "Breakaway chains", cost = 65.0, weight = 2.0)
    val ueBullseyeLantern = ItemDef.Gear(id = "ue_bullseye_lantern", name = "Bullseye lantern", cost = 12.0, weight = 3.0)
    val ueBuoyCommon = ItemDef.Gear(id = "ue_buoy_common", name = "Buoy, common", cost = 0.5, weight = 16.0)
    val ueBuoySuperior = ItemDef.Gear(id = "ue_buoy_superior", name = "Buoy, superior", cost = 10.0, weight = 30.0)
    val ueButterflyNet = ItemDef.Gear(id = "ue_butterfly_net", name = "Butterfly net", cost = 5.0, weight = 2.0)
    val ueCamouflageNetting = ItemDef.Gear(id = "ue_camouflage_netting", name = "Camouflage netting", cost = 20.0, weight = 5.0)
    val ueCampsiteKit = ItemDef.Gear(id = "ue_campsite_kit", name = "Campsite kit", cost = 12.0, weight = 80.0)
    val ueCandleLamp = ItemDef.Gear(id = "ue_candle_lamp", name = "Candle lamp", cost = 5.0, weight = 1.0)
    val ueCandlestick = ItemDef.Gear(id = "ue_candlestick", name = "Candlestick", cost = 0.01, weight = 0.5)
    val ueCanteen = ItemDef.Gear(id = "ue_canteen", name = "Canteen", cost = 2.0, weight = 1.0)
    val ueCanvasSqYd = ItemDef.Gear(id = "ue_canvas_sq_yd", name = "Canvas (sq. yd.)", cost = 0.1, weight = 1.0)
    val ueCauldron = ItemDef.Gear(id = "ue_cauldron", name = "Cauldron", cost = 1.0, weight = 5.0)
    val ueCauldronMithral = ItemDef.Gear(id = "ue_cauldron_mithral", name = "Cauldron, mithral", cost = 2501.0, weight = 2.5)
    val ueChain10Ft = ItemDef.Gear(id = "ue_chain_10_ft", name = "Chain (10 ft.)", cost = 30.0, weight = 2.0)
    val ueChalk = ItemDef.Gear(id = "ue_chalk", name = "Chalk", cost = 0.01, weight = 0.0)
    val ueChalkboard = ItemDef.Gear(id = "ue_chalkboard", name = "Chalkboard", cost = 1.0, weight = 2.0)
    val ueChestMedium = ItemDef.Gear(id = "ue_chest_medium", name = "Chest, medium", cost = 5.0, weight = 50.0)
    val ueChestLarge = ItemDef.Gear(id = "ue_chest_large", name = "Chest, large", cost = 10.0, weight = 100.0)
    val ueChestHuge = ItemDef.Gear(id = "ue_chest_huge", name = "Chest, huge", cost = 25.0, weight = 250.0)
    val ueChirurgeonsKit = ItemDef.Gear(id = "ue_chirurgeons_kit", name = "Chirurgeon's kit", cost = 400.0, weight = 4.0)
    val ueChroniclersKit = ItemDef.Gear(id = "ue_chroniclers_kit", name = "Chronicler's kit", cost = 40.0, weight = 4.5)
    val ueClay = ItemDef.Gear(id = "ue_clay", name = "Clay", cost = 0.1, weight = 1.0)
    val ueClericsKit = ItemDef.Gear(id = "ue_clerics_kit", name = "Cleric's kit", cost = 16.0, weight = 32.0)
    val ueCoffeePot = ItemDef.Gear(id = "ue_coffee_pot", name = "Coffee pot", cost = 3.0, weight = 4.0)
    val ueCoffinCommon = ItemDef.Gear(id = "ue_coffin_common", name = "Coffin, common", cost = 10.0, weight = 30.0)
    val ueCoffinOrnate = ItemDef.Gear(id = "ue_coffin_ornate", name = "Coffin, ornate", cost = 100.0, weight = 50.0)
    val ueCollapsibleBathtub = ItemDef.Gear(id = "ue_collapsible_bathtub", name = "Collapsible bathtub", cost = 15.0, weight = 20.0)
    val ueCollapsiblePlank = ItemDef.Gear(id = "ue_collapsible_plank", name = "Collapsible plank", cost = 0.4, weight = 10.0)
    val ueCompass = ItemDef.Gear(id = "ue_compass", name = "Compass", cost = 10.0, weight = 0.5)
    val ueCookingKit = ItemDef.Gear(id = "ue_cooking_kit", name = "Cooking kit", cost = 3.0, weight = 16.0)
    val ueCopyOfAKey = ItemDef.Gear(id = "ue_copy_of_a_key", name = "Copy of a key", cost = 1.0, weight = 0.0)
    val ueCot = ItemDef.Gear(id = "ue_cot", name = "Cot", cost = 1.0, weight = 30.0)
    val ueCypherBooks = ItemDef.Gear(id = "ue_cypher_books", name = "Cypher books", cost = 150.0, weight = 2.0)
    val ueDragonslayersKit = ItemDef.Gear(id = "ue_dragonslayers_kit", name = "Dragonslayer's kit", cost = 485.0, weight = 64.0)
    val ueDrill = ItemDef.Gear(id = "ue_drill", name = "Drill", cost = 0.5, weight = 1.0)
    val ueDruidsKit = ItemDef.Gear(id = "ue_druids_kit", name = "Druid's kit", cost = 14.0, weight = 44.0)
    val ueDungeoneeringKitCommon = ItemDef.Gear(id = "ue_dungeoneering_kit_common", name = "Dungeoneering kit, common", cost = 15.0, weight = 25.0)
    val ueDungeoneeringKitDeluxe = ItemDef.Gear(id = "ue_dungeoneering_kit_deluxe", name = "Dungeoneering kit, deluxe", cost = 130.0, weight = 15.0)
    val ueEarTrumpet = ItemDef.Gear(id = "ue_ear_trumpet", name = "Ear trumpet", cost = 5.0, weight = 2.0)
    val ueEarplugs = ItemDef.Gear(id = "ue_earplugs", name = "Earplugs", cost = 0.03, weight = 0.0)
    val ueEntertainersKit = ItemDef.Gear(id = "ue_entertainers_kit", name = "Entertainer's kit", cost = 0.5, weight = 3.0)
    val ueFakeFootprintShoes = ItemDef.Gear(id = "ue_fake_footprint_shoes", name = "Fake footprint shoes", cost = 5.0, weight = 2.0)
    val ueFalseManacles = ItemDef.Gear(id = "ue_false_manacles", name = "False manacles", cost = 65.0, weight = 2.0)
    val ueFalseBottomedChest = ItemDef.Gear(id = "ue_false_bottomed_chest", name = "False-bottomed chest", cost = 52.0, weight = 25.0)
    val ueFalseBottomedCup = ItemDef.Gear(id = "ue_false_bottomed_cup", name = "False-bottomed cup", cost = 1.0, weight = 0.0)
    val ueFalseBottomedScabbard = ItemDef.Gear(id = "ue_false_bottomed_scabbard", name = "False-bottomed scabbard", cost = 45.0, weight = 1.0)
    val ueFamiliarSatchel = ItemDef.Gear(id = "ue_familiar_satchel", name = "Familiar satchel", cost = 25.0, weight = 6.0)
    val ueFightersKit = ItemDef.Gear(id = "ue_fighters_kit", name = "Fighter's kit", cost = 9.0, weight = 29.0)
    val ueFilterHood = ItemDef.Gear(id = "ue_filter_hood", name = "Filter hood", cost = 10.0, weight = 4.0)
    val ueFirewoodPerDay = ItemDef.Gear(id = "ue_firewood_per_day", name = "Firewood (per day)", cost = 0.01, weight = 20.0)
    val ueFishhook = ItemDef.Gear(id = "ue_fishhook", name = "Fishhook", cost = 0.1, weight = 0.0)
    val ueFishingKit = ItemDef.Gear(id = "ue_fishing_kit", name = "Fishing kit", cost = 0.5, weight = 3.0)
    val ueFlask = ItemDef.Gear(id = "ue_flask", name = "Flask", cost = 0.03, weight = 1.5)
    val ueFoldingChair = ItemDef.Gear(id = "ue_folding_chair", name = "Folding chair", cost = 2.0, weight = 10.0)
    val ueFoldingLadder = ItemDef.Gear(id = "ue_folding_ladder", name = "Folding ladder", cost = 2.0, weight = 16.0)
    val ueFoldingPole = ItemDef.Gear(id = "ue_folding_pole", name = "Folding pole", cost = 0.2, weight = 10.0)
    val ueFoldingTable = ItemDef.Gear(id = "ue_folding_table", name = "Folding table", cost = 10.0, weight = 20.0)
    val ueGamblersKitCommon = ItemDef.Gear(id = "ue_gamblers_kit_common", name = "Gambler's kit, common", cost = 75.0, weight = 5.0)
    val ueGamblersKitCheating = ItemDef.Gear(id = "ue_gamblers_kit_cheating", name = "Gambler's kit, cheating", cost = 300.0, weight = 5.0)
    val ueGearMaintenanceKit = ItemDef.Gear(id = "ue_gear_maintenance_kit", name = "Gear maintenance kit", cost = 5.0, weight = 2.0)
    val ueGlassCutter = ItemDef.Gear(id = "ue_glass_cutter", name = "Glass cutter", cost = 5.0, weight = 0.0)
    val ueGluePaper = ItemDef.Gear(id = "ue_glue_paper", name = "Glue paper", cost = 0.1, weight = 0.0)
    val ueGrapplingArrow = ItemDef.Gear(id = "ue_grappling_arrow", name = "Grappling arrow", cost = 1.0, weight = 0.5)
    val ueGrapplingHookMithral = ItemDef.Gear(id = "ue_grappling_hook_mithral", name = "Grappling hook, mithral", cost = 2001.0, weight = 2.0)
    val ueGroomingKit = ItemDef.Gear(id = "ue_grooming_kit", name = "Grooming kit", cost = 1.0, weight = 2.0)
    val ueGunslingersKit = ItemDef.Gear(id = "ue_gunslingers_kit", name = "Gunslinger's kit", cost = 26.0, weight = 31.0)
    val ueGunsmithsKit = ItemDef.Gear(id = "ue_gunsmiths_kit", name = "Gunsmith's kit", cost = 15.0, weight = 2.0)
    val ueHammer = ItemDef.Gear(id = "ue_hammer", name = "Hammer", cost = 0.5, weight = 2.0)
    val ueHammock = ItemDef.Gear(id = "ue_hammock", name = "Hammock", cost = 0.1, weight = 3.0)
    val ueHarrowDeck = ItemDef.Gear(id = "ue_harrow_deck", name = "Harrow deck", cost = 100.0, weight = 0.0)
    val ueHelmetCandle = ItemDef.Gear(id = "ue_helmet_candle", name = "Helmet candle", cost = 2.0, weight = 4.0)
    val ueHeritageBook = ItemDef.Gear(id = "ue_heritage_book", name = "Heritage book", cost = 50.0, weight = 2.0)
    val ueHipFlask = ItemDef.Gear(id = "ue_hip_flask", name = "Hip flask", cost = 1.0, weight = 0.5)
    val ueHollowedPommel = ItemDef.Gear(id = "ue_hollowed_pommel", name = "Hollowed pommel", cost = 5.0, weight = 0.0)
    val ueHolySymbolIron = ItemDef.Gear(id = "ue_holy_symbol_iron", name = "Holy symbol, iron", cost = 5.0, weight = 1.0)
    val ueHolySymbolGold = ItemDef.Gear(id = "ue_holy_symbol_gold", name = "Holy symbol, gold", cost = 100.0, weight = 1.0)
    val ueHolySymbolPlatinum = ItemDef.Gear(id = "ue_holy_symbol_platinum", name = "Holy symbol, platinum", cost = 500.0, weight = 1.0)
    val ueHolySymbolTattoo = ItemDef.Gear(id = "ue_holy_symbol_tattoo", name = "Holy symbol, tattoo", cost = 100.0, weight = 0.0)
    val ueHoodedLantern = ItemDef.Gear(id = "ue_hooded_lantern", name = "Hooded lantern", cost = 7.0, weight = 2.0)
    val ueHourglass6Seconds = ItemDef.Gear(id = "ue_hourglass_6_seconds", name = "Hourglass (6 seconds)", cost = 10.0, weight = 0.0)
    val ueHourglass1Minute = ItemDef.Gear(id = "ue_hourglass_1_minute", name = "Hourglass (1 minute)", cost = 20.0, weight = 0.5)
    val ueInquisitorsKit = ItemDef.Gear(id = "ue_inquisitors_kit", name = "Inquisitor's kit", cost = 30.0, weight = 34.0)
    val ueIronSpike = ItemDef.Gear(id = "ue_iron_spike", name = "Iron spike", cost = 0.05, weight = 1.0)
    val ueIronVial = ItemDef.Gear(id = "ue_iron_vial", name = "Iron vial", cost = 0.1, weight = 1.0)
    val ueJournal = ItemDef.Gear(id = "ue_journal", name = "Journal", cost = 10.0, weight = 1.0)
    val ueJug = ItemDef.Gear(id = "ue_jug", name = "Jug", cost = 0.03, weight = 9.0)
    val ueMagnet = ItemDef.Gear(id = "ue_magnet", name = "Magnet", cost = 0.5, weight = 0.5)
    val ueMagussKit = ItemDef.Gear(id = "ue_maguss_kit", name = "Magus's kit", cost = 22.0, weight = 31.0)
    val ueManaclesMithral = ItemDef.Gear(id = "ue_manacles_mithral", name = "Manacles, mithral", cost = 2015.0, weight = 2.0)
    val ueMarbles = ItemDef.Gear(id = "ue_marbles", name = "Marbles", cost = 0.1, weight = 2.0)
    val ueMessKit = ItemDef.Gear(id = "ue_mess_kit", name = "Mess kit", cost = 0.2, weight = 1.0)
    val ueMinersPick = ItemDef.Gear(id = "ue_miners_pick", name = "Miner's pick", cost = 3.0, weight = 10.0)
    val ueMockArmor = ItemDef.Gear(id = "ue_mock_armor", name = "Mock armor", cost = 90.0, weight = 10.0)
    val ueMonksKit = ItemDef.Gear(id = "ue_monks_kit", name = "Monk's kit", cost = 8.0, weight = 22.0)
    val ueMugTankard = ItemDef.Gear(id = "ue_mug_tankard", name = "Mug/tankard", cost = 0.02, weight = 1.0)
    val ueOraclesKit = ItemDef.Gear(id = "ue_oracles_kit", name = "Oracle's kit", cost = 9.0, weight = 29.0)
    val uePaladinsKit = ItemDef.Gear(id = "ue_paladins_kit", name = "Paladin's kit", cost = 11.0, weight = 30.0)
    val uePathfindersKit = ItemDef.Gear(id = "ue_pathfinders_kit", name = "Pathfinder's kit", cost = 12.0, weight = 22.0)
    val uePerfumeCologne = ItemDef.Gear(id = "ue_perfume_cologne", name = "Perfume/cologne", cost = 5.0, weight = 0.0)
    val uePeriscope = ItemDef.Gear(id = "ue_periscope", name = "Periscope", cost = 20.0, weight = 4.0)
    val uePitcher = ItemDef.Gear(id = "ue_pitcher", name = "Pitcher", cost = 0.02, weight = 5.0)
    val uePoisoningSheath = ItemDef.Gear(id = "ue_poisoning_sheath", name = "Poisoning sheath", cost = 50.0, weight = 1.0)
    val uePortableBridge = ItemDef.Gear(id = "ue_portable_bridge", name = "Portable bridge", cost = 200.0, weight = 60.0)
    val uePortableRam = ItemDef.Gear(id = "ue_portable_ram", name = "Portable ram", cost = 10.0, weight = 20.0)
    val uePotCommon = ItemDef.Gear(id = "ue_pot_common", name = "Pot, common", cost = 0.8, weight = 4.0)
    val uePotMithral = ItemDef.Gear(id = "ue_pot_mithral", name = "Pot, mithral", cost = 2001.0, weight = 2.0)
    val uePowder = ItemDef.Gear(id = "ue_powder", name = "Powder", cost = 0.01, weight = 0.5)
    val uePowderHorn = ItemDef.Gear(id = "ue_powder_horn", name = "Powder horn", cost = 3.0, weight = 1.0)
    val ueProstheticArm = ItemDef.Gear(id = "ue_prosthetic_arm", name = "Prosthetic (arm)", cost = 10.0, weight = 3.0)
    val ueProstheticFoot = ItemDef.Gear(id = "ue_prosthetic_foot", name = "Prosthetic (foot)", cost = 1.0, weight = 2.0)
    val ueProstheticHand = ItemDef.Gear(id = "ue_prosthetic_hand", name = "Prosthetic (hand)", cost = 1.0, weight = 1.0)
    val ueProstheticLeg = ItemDef.Gear(id = "ue_prosthetic_leg", name = "Prosthetic (leg)", cost = 20.0, weight = 6.0)
    val uePyrographyKit = ItemDef.Gear(id = "ue_pyrography_kit", name = "Pyrography kit", cost = 1.0, weight = 2.0)
    val ueRangersKit = ItemDef.Gear(id = "ue_rangers_kit", name = "Ranger's kit", cost = 9.0, weight = 28.0)
    val ueRicePaperSheet = ItemDef.Gear(id = "ue_rice_paper_sheet", name = "Rice paper (sheet)", cost = 0.05, weight = 0.0)
    val ueRidingKitCommon = ItemDef.Gear(id = "ue_riding_kit_common", name = "Riding kit, common", cost = 16.0, weight = 54.0)
    val ueRidingKitExoticMount = ItemDef.Gear(id = "ue_riding_kit_exotic_mount", name = "Riding kit, exotic mount", cost = 36.0, weight = 59.0)
    val ueRoguesKit = ItemDef.Gear(id = "ue_rogues_kit", name = "Rogue's kit", cost = 50.0, weight = 37.0)
    val ueSaw = ItemDef.Gear(id = "ue_saw", name = "Saw", cost = 0.04, weight = 2.0)
    val ueScrivenersKit = ItemDef.Gear(id = "ue_scriveners_kit", name = "Scrivener's kit", cost = 2.0, weight = 1.0)
    val ueScrollBox = ItemDef.Gear(id = "ue_scroll_box", name = "Scroll box", cost = 5.0, weight = 1.0)
    val ueScrollCase = ItemDef.Gear(id = "ue_scroll_case", name = "Scroll case", cost = 1.0, weight = 0.5)
    val ueSentryMannequin = ItemDef.Gear(id = "ue_sentry_mannequin", name = "Sentry mannequin", cost = 30.0, weight = 35.0)
    val ueSextant = ItemDef.Gear(id = "ue_sextant", name = "Sextant", cost = 500.0, weight = 2.0)
    val ueShavingKit = ItemDef.Gear(id = "ue_shaving_kit", name = "Shaving kit", cost = 1.5, weight = 0.5)
    val ueShieldSconce = ItemDef.Gear(id = "ue_shield_sconce", name = "Shield sconce", cost = 1.0, weight = 0.5)
    val ueShovelCommon = ItemDef.Gear(id = "ue_shovel_common", name = "Shovel, common", cost = 2.0, weight = 8.0)
    val ueShovelFolding = ItemDef.Gear(id = "ue_shovel_folding", name = "Shovel, folding", cost = 10.0, weight = 12.0)
    val ueSignalHorn = ItemDef.Gear(id = "ue_signal_horn", name = "Signal horn", cost = 1.0, weight = 2.0)
    val ueSilentWhistle = ItemDef.Gear(id = "ue_silent_whistle", name = "Silent whistle", cost = 0.9, weight = 0.0)
    val ueSilkRope50Ft = ItemDef.Gear(id = "ue_silk_rope_50_ft", name = "Silk rope (50 ft.)", cost = 10.0, weight = 5.0)
    val ueSkeletonKey = ItemDef.Gear(id = "ue_skeleton_key", name = "Skeleton key", cost = 85.0, weight = 0.0)
    val ueSkilletCommon = ItemDef.Gear(id = "ue_skillet_common", name = "Skillet, common", cost = 0.8, weight = 4.0)
    val ueSkilletMithral = ItemDef.Gear(id = "ue_skillet_mithral", name = "Skillet, mithral", cost = 2001.0, weight = 2.0)
    val ueSmokedGoggles = ItemDef.Gear(id = "ue_smoked_goggles", name = "Smoked goggles", cost = 10.0, weight = 0.0)
    val ueSnorkelCommon = ItemDef.Gear(id = "ue_snorkel_common", name = "Snorkel, common", cost = 0.5, weight = 0.0)
    val ueSnorkelMasterwork = ItemDef.Gear(id = "ue_snorkel_masterwork", name = "Snorkel, masterwork", cost = 5.0, weight = 0.0)
    val ueSoap = ItemDef.Gear(id = "ue_soap", name = "Soap", cost = 0.01, weight = 0.5)
    val ueSorcerersKit = ItemDef.Gear(id = "ue_sorcerers_kit", name = "Sorcerer's kit", cost = 8.0, weight = 19.0)
    val ueSpelunkingKit = ItemDef.Gear(id = "ue_spelunking_kit", name = "Spelunking kit", cost = 174.0, weight = 32.0)
    val ueSpidersSilkRope50Ft = ItemDef.Gear(id = "ue_spiders_silk_rope_50_ft", name = "Spider's silk rope (50 ft.)", cost = 100.0, weight = 4.0)
    val ueStationery = ItemDef.Gear(id = "ue_stationery", name = "Stationery", cost = 1.0, weight = 0.0)
    val ueStiltsCommon = ItemDef.Gear(id = "ue_stilts_common", name = "Stilts, common", cost = 0.2, weight = 10.0)
    val ueStiltsMasterwork = ItemDef.Gear(id = "ue_stilts_masterwork", name = "Stilts, masterwork", cost = 5.0, weight = 10.0)
    val ueStoveCan = ItemDef.Gear(id = "ue_stove_can", name = "Stove can", cost = 10.0, weight = 1.0)
    val ueStringOrTwine50Ft = ItemDef.Gear(id = "ue_string_or_twine_50_ft", name = "String or twine (50 ft.)", cost = 0.01, weight = 0.5)
    val ueSummonersKit = ItemDef.Gear(id = "ue_summoners_kit", name = "Summoner's kit", cost = 8.0, weight = 19.0)
    val ueSurvivalKitCommon = ItemDef.Gear(id = "ue_survival_kit_common", name = "Survival kit, common", cost = 5.0, weight = 4.0)
    val ueSurvivalKitMasterwork = ItemDef.Gear(id = "ue_survival_kit_masterwork", name = "Survival kit, masterwork", cost = 50.0, weight = 5.0)
    val ueSwarmsuit = ItemDef.Gear(id = "ue_swarmsuit", name = "Swarmsuit", cost = 20.0, weight = 10.0)
    val ueTeapot = ItemDef.Gear(id = "ue_teapot", name = "Teapot", cost = 0.1, weight = 1.0)
    val ueTentMedium = ItemDef.Gear(id = "ue_tent_medium", name = "Tent, medium", cost = 15.0, weight = 30.0)
    val ueTentLarge = ItemDef.Gear(id = "ue_tent_large", name = "Tent, large", cost = 30.0, weight = 40.0)
    val ueTentPavilion = ItemDef.Gear(id = "ue_tent_pavilion", name = "Tent, pavilion", cost = 100.0, weight = 50.0)
    val ueThurible = ItemDef.Gear(id = "ue_thurible", name = "Thurible", cost = 50.0, weight = 3.0)
    val ueTravelersDictionary = ItemDef.Gear(id = "ue_travelers_dictionary", name = "Traveler's dictionary", cost = 50.0, weight = 2.0)
    val ueTrollSlayersKit = ItemDef.Gear(id = "ue_troll_slayers_kit", name = "Troll slayer's kit", cost = 30.0, weight = 17.0)
    val ueUndeadSlayersKit = ItemDef.Gear(id = "ue_undead_slayers_kit", name = "Undead slayer's kit", cost = 402.0, weight = 7.0)
    val ueWaffleIronCommon = ItemDef.Gear(id = "ue_waffle_iron_common", name = "Waffle iron, common", cost = 1.0, weight = 5.0)
    val ueWaffleIronMithral = ItemDef.Gear(id = "ue_waffle_iron_mithral", name = "Waffle iron, mithral", cost = 2501.0, weight = 2.5)
    val ueWaterproofBag = ItemDef.Gear(id = "ue_waterproof_bag", name = "Waterproof bag", cost = 0.5, weight = 0.5)
    val ueWaterskin = ItemDef.Gear(id = "ue_waterskin", name = "Waterskin", cost = 1.0, weight = 4.0)
    val ueWaxKeyBlank = ItemDef.Gear(id = "ue_wax_key_blank", name = "Wax key blank", cost = 15.0, weight = 0.5)
    val ueWeaponCord = ItemDef.Gear(id = "ue_weapon_cord", name = "Weapon cord", cost = 0.1, weight = 0.0)
    val ueWire = ItemDef.Gear(id = "ue_wire", name = "Wire", cost = 5.0, weight = 0.5)
    val ueWireSawCommon = ItemDef.Gear(id = "ue_wire_saw_common", name = "Wire saw, common", cost = 30.0, weight = 0.0)
    val ueWireSawAdamantine = ItemDef.Gear(id = "ue_wire_saw_adamantine", name = "Wire saw, adamantine", cost = 150.0, weight = 0.0)
    val ueWitchsKit = ItemDef.Gear(id = "ue_witchs_kit", name = "Witch's kit", cost = 21.0, weight = 21.0)
    val ueWizardsKit = ItemDef.Gear(id = "ue_wizards_kit", name = "Wizard's kit", cost = 21.0, weight = 21.0)
    val ueWristSheath = ItemDef.Gear(id = "ue_wrist_sheath", name = "Wrist sheath", cost = 1.0, weight = 1.0)

    val all: List<ItemDef> = listOf(
        ueAirBladder, ueAlchemistsKit, ueAnimalGlue, ueAreaMap, ueAstrolabe, ueBackpackMasterwork,
        ueBandolier, ueBarbariansKit, ueBarbedVest, ueBardsKit, ueBellNet,
        ueBlueBook, ueBookOfLetters, ueBreakawayChains, ueBullseyeLantern,
        ueBuoyCommon, ueBuoySuperior, ueButterflyNet, ueCamouflageNetting, ueCampsiteKit, ueCandleLamp,
        ueCandlestick, ueCanteen, ueCanvasSqYd, ueCauldron, ueCauldronMithral, ueChain10Ft,
        ueChalk, ueChalkboard, ueChestMedium, ueChestLarge, ueChestHuge, ueChirurgeonsKit,
        ueChroniclersKit, ueClay, ueClericsKit, ueCoffeePot, ueCoffinCommon, ueCoffinOrnate,
        ueCollapsibleBathtub, ueCollapsiblePlank, ueCompass, ueCookingKit, ueCopyOfAKey, ueCot,
        ueCypherBooks, ueDragonslayersKit, ueDrill, ueDruidsKit, ueDungeoneeringKitCommon, ueDungeoneeringKitDeluxe,
        ueEarTrumpet, ueEarplugs, ueEntertainersKit, ueFakeFootprintShoes, ueFalseManacles, ueFalseBottomedChest,
        ueFalseBottomedCup, ueFalseBottomedScabbard, ueFamiliarSatchel, ueFightersKit, ueFilterHood, ueFirewoodPerDay,
        ueFishhook, ueFishingKit, ueFlask, ueFoldingChair, ueFoldingLadder,
        ueFoldingPole, ueFoldingTable, ueGamblersKitCommon, ueGamblersKitCheating, ueGearMaintenanceKit, ueGlassCutter,
        ueGluePaper, ueGrapplingArrow, ueGrapplingHookMithral, ueGroomingKit, ueGunslingersKit, ueGunsmithsKit,
        ueHammer, ueHammock, ueHarrowDeck, ueHelmetCandle, ueHeritageBook, ueHipFlask,
        ueHollowedPommel, ueHolySymbolIron, ueHolySymbolGold, ueHolySymbolPlatinum, ueHolySymbolTattoo, ueHoodedLantern,
        ueHourglass6Seconds, ueHourglass1Minute, ueInquisitorsKit, ueIronSpike,
        ueIronVial, ueJournal, ueJug, ueMagnet, ueMagussKit,
        ueManaclesMithral, ueMarbles, ueMessKit, ueMinersPick, ueMockArmor,
        ueMonksKit, ueMugTankard, ueOraclesKit, uePaladinsKit, uePathfindersKit,
        uePerfumeCologne, uePeriscope, uePitcher, uePoisoningSheath, uePortableBridge,
        uePortableRam, uePotCommon, uePotMithral, uePowder, uePowderHorn, ueProstheticArm,
        ueProstheticFoot, ueProstheticHand, ueProstheticLeg, uePyrographyKit, ueRangersKit, ueRicePaperSheet,
        ueRidingKitCommon, ueRidingKitExoticMount, ueRoguesKit, ueSaw, ueScrivenersKit,
        ueScrollBox, ueScrollCase, ueSentryMannequin, ueSextant, ueShavingKit, ueShieldSconce,
        ueShovelCommon, ueShovelFolding, ueSignalHorn, ueSilentWhistle, ueSilkRope50Ft, ueSkeletonKey,
        ueSkilletCommon, ueSkilletMithral, ueSmokedGoggles, ueSnorkelCommon, ueSnorkelMasterwork, ueSoap,
        ueSorcerersKit, ueSpelunkingKit, ueSpidersSilkRope50Ft, ueStationery, ueStiltsCommon, ueStiltsMasterwork,
        ueStoveCan, ueStringOrTwine50Ft, ueSummonersKit, ueSurvivalKitCommon, ueSurvivalKitMasterwork, ueSwarmsuit,
        ueTeapot, ueTentMedium, ueTentLarge, ueTentPavilion, ueThurible, ueTravelersDictionary,
        ueTrollSlayersKit, ueUndeadSlayersKit, ueWaffleIronCommon, ueWaffleIronMithral, ueWaterproofBag,
        ueWaterskin, ueWaxKeyBlank, ueWeaponCord, ueWire, ueWireSawCommon, ueWireSawAdamantine,
        ueWitchsKit, ueWizardsKit, ueWristSheath,
    )
}

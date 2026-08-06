package com.grimlore.app.content

import com.grimlore.app.model.ItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 2 "Animals and Transports" (Tables 2-3 through 2-6,
 * pages 80-81) - the exotic pets, hunting/guard animals, farm animals, and mounts not already in
 * Core (dogs, hawks, camels, elephants, griffons, hippogriffs, etc.). Weight is forced to 0.0 for
 * every entry, matching Core's own animal-pricing convention (see e.g. CoreItems.horseHeavy) - an
 * animal isn't carried, so encumbrance weight doesn't apply; this also means ordinary reprints
 * (Horse, Pony, Donkey or Mule) fall out of the automated dedup naturally once compared at
 * weight 0. Range-priced entries (Goat, Pig, Cattle, Sheep) and "tons"-denominated ones
 * (Elephant, Mastodon) are skipped rather than guessed at. Table 2-7 "Animal-Related Gear" and
 * Table 2-8 "Transport" are deliberately not covered here: cross-checking found Table 2-7 is
 * entirely a reprint of Core's own saddle/barding/harness entries (already in CoreItems), and
 * Table 2-8's vehicles use a cost-per-mile second column rather than a weight, which doesn't fit
 * ItemDef.Gear's shape.
 */
object UltimateEquipmentAnimals {
    val ueAnimalBadger = ItemDef.Gear(id = "ue_animal_badger", name = "Badger", cost = 15.0, weight = 0.0)
    val ueAnimalBat = ItemDef.Gear(id = "ue_animal_bat", name = "Bat", cost = 5.0, weight = 0.0)
    val ueAnimalCat = ItemDef.Gear(id = "ue_animal_cat", name = "Cat", cost = 0.03, weight = 0.0)
    val ueAnimalCatHunting = ItemDef.Gear(id = "ue_animal_cat_hunting", name = "Cat, hunting", cost = 100.0, weight = 0.0)
    val ueAnimalCentipedeHouse = ItemDef.Gear(id = "ue_animal_centipede_house", name = "Centipede, house", cost = 0.01, weight = 0.0)
    val ueAnimalCrab = ItemDef.Gear(id = "ue_animal_crab", name = "Crab", cost = 20.0, weight = 0.0)
    val ueAnimalDogLap = ItemDef.Gear(id = "ue_animal_dog_lap", name = "Dog, lap", cost = 15.0, weight = 0.0)
    val ueAnimalDonkeyRat = ItemDef.Gear(id = "ue_animal_donkey_rat", name = "Donkey rat", cost = 1.0, weight = 0.0)
    val ueAnimalFox = ItemDef.Gear(id = "ue_animal_fox", name = "Fox", cost = 8.0, weight = 0.0)
    val ueAnimalHedgehog = ItemDef.Gear(id = "ue_animal_hedgehog", name = "Hedgehog", cost = 5.0, weight = 0.0)
    val ueAnimalLizard = ItemDef.Gear(id = "ue_animal_lizard", name = "Lizard", cost = 0.05, weight = 0.0)
    val ueAnimalMonkey = ItemDef.Gear(id = "ue_animal_monkey", name = "Monkey", cost = 3.0, weight = 0.0)
    val ueAnimalOctopus = ItemDef.Gear(id = "ue_animal_octopus", name = "Octopus", cost = 25.0, weight = 0.0)
    val ueAnimalOtter = ItemDef.Gear(id = "ue_animal_otter", name = "Otter", cost = 20.0, weight = 0.0)
    val ueAnimalOwl = ItemDef.Gear(id = "ue_animal_owl", name = "Owl", cost = 20.0, weight = 0.0)
    val ueAnimalParrot = ItemDef.Gear(id = "ue_animal_parrot", name = "Parrot", cost = 50.0, weight = 0.0)
    val ueAnimalPseudodragon = ItemDef.Gear(id = "ue_animal_pseudodragon", name = "Pseudodragon", cost = 200.0, weight = 0.0)
    val ueAnimalRabbit = ItemDef.Gear(id = "ue_animal_rabbit", name = "Rabbit", cost = 2.0, weight = 0.0)
    val ueAnimalRaccoon = ItemDef.Gear(id = "ue_animal_raccoon", name = "Raccoon", cost = 5.0, weight = 0.0)
    val ueAnimalRat = ItemDef.Gear(id = "ue_animal_rat", name = "Rat", cost = 0.01, weight = 0.0)
    val ueAnimalRatDire = ItemDef.Gear(id = "ue_animal_rat_dire", name = "Rat, dire", cost = 5.0, weight = 0.0)
    val ueAnimalRaven = ItemDef.Gear(id = "ue_animal_raven", name = "Raven", cost = 2.0, weight = 0.0)
    val ueAnimalScorpionGreensting = ItemDef.Gear(id = "ue_animal_scorpion_greensting", name = "Scorpion, greensting", cost = 15.0, weight = 0.0)
    val ueAnimalSkunk = ItemDef.Gear(id = "ue_animal_skunk", name = "Skunk", cost = 10.0, weight = 0.0)
    val ueAnimalSnakeConstrictor = ItemDef.Gear(id = "ue_animal_snake_constrictor", name = "Snake, constrictor", cost = 5.0, weight = 0.0)
    val ueAnimalSnakeViper = ItemDef.Gear(id = "ue_animal_snake_viper", name = "Snake, viper", cost = 5.0, weight = 0.0)
    val ueAnimalSquirrelCommon = ItemDef.Gear(id = "ue_animal_squirrel_common", name = "Squirrel, common", cost = 1.0, weight = 0.0)
    val ueAnimalSquirrelFlying = ItemDef.Gear(id = "ue_animal_squirrel_flying", name = "Squirrel, flying", cost = 20.0, weight = 0.0)
    val ueAnimalSpider = ItemDef.Gear(id = "ue_animal_spider", name = "Spider", cost = 25.0, weight = 0.0)
    val ueAnimalStirge = ItemDef.Gear(id = "ue_animal_stirge", name = "Stirge", cost = 20.0, weight = 0.0)
    val ueAnimalThrush = ItemDef.Gear(id = "ue_animal_thrush", name = "Thrush", cost = 0.1, weight = 0.0)
    val ueAnimalToad = ItemDef.Gear(id = "ue_animal_toad", name = "Toad", cost = 0.02, weight = 0.0)
    val ueAnimalTurtle = ItemDef.Gear(id = "ue_animal_turtle", name = "Turtle", cost = 3.0, weight = 0.0)
    val ueAnimalWeasel = ItemDef.Gear(id = "ue_animal_weasel", name = "Weasel", cost = 2.0, weight = 0.0)
    val ueAnimalAxeBeakCombatTrained = ItemDef.Gear(id = "ue_animal_axe_beak_combat_trained", name = "Axe beak (combat trained)", cost = 1500.0, weight = 0.0)
    val ueAnimalAxeBeakEgg = ItemDef.Gear(id = "ue_animal_axe_beak_egg", name = "Axe beak egg", cost = 1000.0, weight = 0.0)
    val ueAnimalFalcon = ItemDef.Gear(id = "ue_animal_falcon", name = "Falcon", cost = 40.0, weight = 0.0)
    val ueAnimalHawk = ItemDef.Gear(id = "ue_animal_hawk", name = "Hawk", cost = 18.0, weight = 0.0)
    val ueAnimalCamel = ItemDef.Gear(id = "ue_animal_camel", name = "Camel", cost = 150.0, weight = 0.0)
    val ueAnimalChicken = ItemDef.Gear(id = "ue_animal_chicken", name = "Chicken", cost = 1.0, weight = 0.0)
    val ueAnimalDuck = ItemDef.Gear(id = "ue_animal_duck", name = "Duck", cost = 2.0, weight = 0.0)
    val ueAnimalYak = ItemDef.Gear(id = "ue_animal_yak", name = "Yak", cost = 24.0, weight = 0.0)
    val ueAnimalDireBatRiding = ItemDef.Gear(id = "ue_animal_dire_bat_riding", name = "Dire bat, riding", cost = 300.0, weight = 0.0)
    val ueAnimalDireBatRidingCombatTrained = ItemDef.Gear(id = "ue_animal_dire_bat_riding_combat_trained", name = "Dire bat, riding (combat trained)", cost = 450.0, weight = 0.0)
    val ueAnimalGeckoRiding = ItemDef.Gear(id = "ue_animal_gecko_riding", name = "Gecko, riding", cost = 300.0, weight = 0.0)
    val ueAnimalGeckoRidingCombatTrained = ItemDef.Gear(id = "ue_animal_gecko_riding_combat_trained", name = "Gecko, riding (combat trained)", cost = 400.0, weight = 0.0)
    val ueAnimalGriffonCombatTrained = ItemDef.Gear(id = "ue_animal_griffon_combat_trained", name = "Griffon (combat trained)", cost = 8000.0, weight = 0.0)
    val ueAnimalGriffonEgg = ItemDef.Gear(id = "ue_animal_griffon_egg", name = "Griffon egg", cost = 3500.0, weight = 0.0)
    val ueAnimalHippogriffCombatTrained = ItemDef.Gear(id = "ue_animal_hippogriff_combat_trained", name = "Hippogriff (combat trained)", cost = 5000.0, weight = 0.0)
    val ueAnimalHippogriffEgg = ItemDef.Gear(id = "ue_animal_hippogriff_egg", name = "Hippogriff egg", cost = 200.0, weight = 0.0)

    val all: List<ItemDef> = listOf(
        ueAnimalBadger, ueAnimalBat, ueAnimalCat, ueAnimalCatHunting, ueAnimalCentipedeHouse, ueAnimalCrab,
        ueAnimalDogLap, ueAnimalDonkeyRat, ueAnimalFox, ueAnimalHedgehog, ueAnimalLizard, ueAnimalMonkey,
        ueAnimalOctopus, ueAnimalOtter, ueAnimalOwl, ueAnimalParrot, ueAnimalPseudodragon, ueAnimalRabbit,
        ueAnimalRaccoon, ueAnimalRat, ueAnimalRatDire, ueAnimalRaven, ueAnimalScorpionGreensting, ueAnimalSkunk,
        ueAnimalSnakeConstrictor, ueAnimalSnakeViper, ueAnimalSquirrelCommon, ueAnimalSquirrelFlying, ueAnimalSpider, ueAnimalStirge,
        ueAnimalThrush, ueAnimalToad, ueAnimalTurtle, ueAnimalWeasel, ueAnimalAxeBeakCombatTrained, ueAnimalAxeBeakEgg,
        ueAnimalFalcon, ueAnimalHawk, ueAnimalCamel, ueAnimalChicken, ueAnimalDuck, ueAnimalYak,
        ueAnimalDireBatRiding, ueAnimalDireBatRidingCombatTrained, ueAnimalGeckoRiding, ueAnimalGeckoRidingCombatTrained, ueAnimalGriffonCombatTrained, ueAnimalGriffonEgg,
        ueAnimalHippogriffCombatTrained, ueAnimalHippogriffEgg,
    )
}

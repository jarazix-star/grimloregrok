package com.grimlore.app.content

import com.grimlore.app.model.SelectableOptionDef

/**
 * Fighter Weapon Training's 14 weapon groups (Core Rulebook). Each `id` matches the string used
 * in `ItemDef.Weapon.weaponGroups`, so the engine can look up which equipped weapons benefit from
 * a given group pick - see `computeCharacterSheet`'s `weaponTrainingBonusByGroup`. No `modifiers`
 * here: each milestone adds a new group and automatically advances previously chosen groups, so
 * the progression is computed directly rather than folded through the generic modifier cascade.
 */
const val FIGHTER_WEAPON_TRAINING_SELECTION_KEY = "fighter_weapon_training_group"

object WeaponTrainingGroups {
    private const val POOL = FIGHTER_WEAPON_TRAINING_SELECTION_KEY

    val all: List<SelectableOptionDef> = listOf(
        SelectableOptionDef(
            id = "axes", poolId = POOL, name = "Axes",
            description = "Battleaxe, dwarven waraxe, greataxe, handaxe, heavy pick, light pick, orc double axe, throwing axe.",
        ),
        SelectableOptionDef(
            id = "blades_heavy", poolId = POOL, name = "Blades, Heavy",
            description = "Bastard sword, elven curve blade, falchion, greatsword, longsword, scimitar, scythe, two-bladed sword.",
        ),
        SelectableOptionDef(
            id = "blades_light", poolId = POOL, name = "Blades, Light",
            description = "Dagger, kama, kukri, rapier, sickle, starknife, short sword.",
        ),
        SelectableOptionDef(
            id = "bows", poolId = POOL, name = "Bows",
            description = "Composite longbow, composite shortbow, longbow, shortbow.",
        ),
        SelectableOptionDef(
            id = "close", poolId = POOL, name = "Close",
            description = "Gauntlet, heavy shield, light shield, punching dagger, sap, spiked armor, spiked gauntlet, spiked shield, unarmed strike.",
        ),
        SelectableOptionDef(
            id = "crossbows", poolId = POOL, name = "Crossbows",
            description = "Hand crossbow, heavy crossbow, light crossbow, heavy repeating crossbow, light repeating crossbow.",
        ),
        SelectableOptionDef(
            id = "double", poolId = POOL, name = "Double",
            description = "Dire flail, dwarven urgrosh, gnome hooked hammer, orc double axe, quarterstaff, two-bladed sword.",
        ),
        SelectableOptionDef(
            id = "flails", poolId = POOL, name = "Flails",
            description = "Dire flail, flail, heavy flail, morningstar, nunchaku, spiked chain, whip.",
        ),
        SelectableOptionDef(
            id = "hammers", poolId = POOL, name = "Hammers",
            description = "Club, greatclub, heavy mace, light hammer, light mace, warhammer.",
        ),
        SelectableOptionDef(
            id = "monk", poolId = POOL, name = "Monk",
            description = "Kama, nunchaku, quarterstaff, sai, shuriken, siangham, unarmed strike, and other monk weapons.",
        ),
        SelectableOptionDef(
            id = "natural", poolId = POOL, name = "Natural",
            description = "Unarmed strike and all natural weapons, such as bite, claw, gore, tail, and wing.",
        ),
        SelectableOptionDef(
            id = "polearms", poolId = POOL, name = "Polearms",
            description = "Bardiche, bec de corbin, bill, fauchard, glaive, glaive-guisarme, guisarme, halberd, ranseur.",
        ),
        SelectableOptionDef(
            id = "spears", poolId = POOL, name = "Spears",
            description = "Javelin, lance, longspear, shortspear, spear, trident.",
        ),
        SelectableOptionDef(
            id = "thrown", poolId = POOL, name = "Thrown",
            description = "Axe, blowgun, bolas, club, dagger, dart, javelin, halfling sling staff, net, shortspear, shuriken, sling, spear, starknife, trident.",
        ),
    )
}

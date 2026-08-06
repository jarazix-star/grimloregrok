package com.grimlore.app.content

import com.grimlore.app.model.SelectableOptionDef

/** Core choices that determine whether a class actually owns an animal companion. */
object CoreCompanionChoices {
    const val DRUID_NATURE_BOND_POOL = "druid_nature_bond"
    const val DRUID_ANIMAL_COMPANION = "druid_nature_bond_animal_companion"
    const val DRUID_DOMAIN = "druid_nature_bond_domain"
    const val DRUID_DOMAIN_SELECTION = "druid_nature_bond_domain_choice"
    val DRUID_DOMAIN_OPTION_IDS = setOf(
        "domain_air",
        "domain_animal",
        "domain_earth",
        "domain_fire",
        "domain_plant",
        "domain_water",
        "domain_weather",
    )
    const val RANGER_HUNTERS_BOND_POOL = "ranger_hunters_bond"
    const val RANGER_ANIMAL_COMPANION = "ranger_hunters_bond_animal_companion"
    const val RANGER_COMPANIONS = "ranger_hunters_bond_companions"
    const val PALADIN_DIVINE_BOND_POOL = "paladin_divine_bond"
    const val PALADIN_MOUNT = "paladin_divine_bond_mount"
    const val PALADIN_WEAPON = "paladin_divine_bond_weapon"

    val all = listOf(
        SelectableOptionDef(DRUID_ANIMAL_COMPANION, DRUID_NATURE_BOND_POOL, "Animal Companion", "Gain an animal companion using full druid level as effective druid level."),
        SelectableOptionDef(DRUID_DOMAIN, DRUID_NATURE_BOND_POOL, "Cleric Domain", "Choose a permitted cleric domain instead of an animal companion."),
        SelectableOptionDef(RANGER_ANIMAL_COMPANION, RANGER_HUNTERS_BOND_POOL, "Animal Companion", "Gain an animal companion at effective druid level equal to ranger level - 3."),
        SelectableOptionDef(RANGER_COMPANIONS, RANGER_HUNTERS_BOND_POOL, "Bond with Companions", "Share favored-enemy bonuses with allies; this does not grant an animal companion."),
        SelectableOptionDef(PALADIN_MOUNT, PALADIN_DIVINE_BOND_POOL, "Divine Mount", "Gain a bonded mount that advances as an animal companion using paladin level."),
        SelectableOptionDef(PALADIN_WEAPON, PALADIN_DIVINE_BOND_POOL, "Divine Weapon Bond", "Bond with a weapon; this does not grant an animal companion."),
    )
}

package com.grimlore.app.engine

import com.grimlore.app.content.UnchainedClasses
import com.grimlore.app.model.Character
import com.grimlore.app.model.ItemDef

/**
 * Unchained rogue Finesse Training: Dexterity to melee damage with selected weapon types.
 * Separate from Elephant-in-the-Room (which rewrites core rogue via weapon groups when toggled).
 */
fun unchainedRogueFinesseDamageBonus(
    character: Character,
    weapon: ItemDef.Weapon,
    dexterityModifier: Int,
): Int? {
    if (character.levels.none { it.classId == UnchainedClasses.ROGUE_ID }) return null
    val selectedWeaponIds = character.levels.flatMap { level ->
        level.selections[UnchainedClasses.FINESSE_WEAPON_SELECTION].orEmpty().keys
    }.map { optionId ->
        optionId.removePrefix("rogue_unchained_finesse_")
    }.toSet()
    if (selectedWeaponIds.isEmpty()) return null
    // Match by weapon id or unarmed_strike special case.
    val weaponKey = weapon.id
    val matches = weaponKey in selectedWeaponIds ||
        ("unarmed_strike" in selectedWeaponIds && weaponKey.contains("unarmed"))
    return if (matches) dexterityModifier else null
}

/** Prefer unchained training, then Elephant group-based training. */
fun finesseTrainingDamageBonus(
    character: Character,
    weapon: ItemDef.Weapon,
    dexterityModifier: Int,
): Int? = unchainedRogueFinesseDamageBonus(character, weapon, dexterityModifier)
    ?: elephantRogueFinesseDamageBonus(character, weapon, dexterityModifier)

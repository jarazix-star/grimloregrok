package com.grimlore.app.engine

import com.grimlore.app.model.HandSlot

/** Core feat scaling shared by Power Attack, Deadly Aim, and Combat Expertise. */
fun coreCombatOptionStep(baseAttackBonus: Int): Int = when {
    baseAttackBonus < 1 -> 0
    baseAttackBonus < 4 -> 1
    else -> 1 + (baseAttackBonus / 4)
}

/** Power Attack's ordinary damage bonus after the off-hand/two-handed multipliers. */
fun powerAttackWeaponDamageBonus(step: Int, melee: Boolean, handSlot: HandSlot?): Int = when {
    step <= 0 || !melee -> 0
    handSlot == HandSlot.BOTH -> step * 3
    handSlot == HandSlot.OFF -> step
    else -> step * 2
}

/** Deadly Aim adds two points of ranged-weapon damage per point of attack penalty. */
fun deadlyAimWeaponDamageBonus(step: Int, ranged: Boolean): Int = if (ranged) step * 2 else 0

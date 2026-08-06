package com.grimlore.app.engine

import com.grimlore.app.model.ActiveEffectEntry
import com.grimlore.app.model.EffectDef
import com.grimlore.app.model.ModifierCondition

/** Creates a persisted entry with every adjustable/default resource value initialized. */
fun createActiveEffectEntry(id: String, effect: EffectDef): ActiveEffectEntry = ActiveEffectEntry(
    id = id,
    effectId = effect.id,
    active = true,
    adjustments = effect.adjustments.associate { it.id to it.defaultValue },
    chargesRemaining = effect.charges?.maximum,
    chargesMaximum = effect.charges?.maximum,
)

fun setEffectCondition(
    entry: ActiveEffectEntry,
    condition: ModifierCondition,
    enabled: Boolean,
): ActiveEffectEntry = entry.copy(
    enabledConditions = if (enabled) entry.enabledConditions + condition else entry.enabledConditions - condition,
)

fun setEffectAdjustment(entry: ActiveEffectEntry, effect: EffectDef?, adjustmentId: String, value: Int): ActiveEffectEntry {
    val definition = effect?.adjustments?.firstOrNull { it.id == adjustmentId }
    val normalized = definition?.let { value.coerceIn(it.minimum, it.maximum) } ?: value
    return entry.copy(adjustments = entry.adjustments + (adjustmentId to normalized))
}

fun consumeEffectCharge(entry: ActiveEffectEntry, effect: EffectDef? = null): ActiveEffectEntry {
    val remaining = entry.chargesRemaining ?: return entry
    val cost = effect?.charges?.costPerUse ?: 1
    return entry.copy(chargesRemaining = (remaining - cost).coerceAtLeast(0))
}

fun resetEffectCharges(entry: ActiveEffectEntry): ActiveEffectEntry =
    entry.copy(chargesRemaining = entry.chargesMaximum)

package com.grimlore.app.model

import kotlinx.serialization.Serializable

/**
 * Campaign-neutral patron record. Named Pathfinder deity catalogs include Product Identity, so the
 * shared engine persists player/campaign supplied identity while keeping the executable favored
 * weapon reference strongly typed against Grimlore's item catalog.
 */
@Serializable
data class PatronDeity(
    val name: String = "",
    val favoredWeaponId: ItemId? = null,
    /** Optional so campaign philosophies and legacy saves remain valid. */
    val alignment: Alignment? = null,
)

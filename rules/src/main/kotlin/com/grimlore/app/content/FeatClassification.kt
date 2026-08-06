package com.grimlore.app.content

import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType

/**
 * Restores the authoritative combat classification from the imported combat-feat catalog.
 *
 * A feat can be repeated in another source collection (Core, racial, or a later supplement), and
 * the final `associateBy` winner must not lose its Combat tag merely because that duplicate was
 * imported with a narrower type set. Matching both stable id and display name also covers older
 * imports whose generated ids changed while their published feat name did not.
 */
private val authoritativeCombatFeatIds = CombatFeats.all.mapTo(hashSetOf()) { it.id }
private val authoritativeCombatFeatNames = CombatFeats.all.mapTo(hashSetOf()) { it.name.lowercase() }

internal fun withCombatFeatClassification(feat: FeatDef): FeatDef =
    if (
        FeatType.COMBAT !in feat.types &&
        (feat.id in authoritativeCombatFeatIds || feat.name.lowercase() in authoritativeCombatFeatNames)
    ) {
        feat.copy(types = feat.types + FeatType.COMBAT)
    } else {
        feat
    }

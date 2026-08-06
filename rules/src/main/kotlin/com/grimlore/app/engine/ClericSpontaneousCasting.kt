package com.grimlore.app.engine

import com.grimlore.app.model.Alignment
import com.grimlore.app.model.ClericSpontaneousMode
import com.grimlore.app.model.SpellId

/** Core Cleric spontaneous cure/inflict conversion rules, kept independent of the Android UI. */
object ClericSpontaneousCasting {
    private val cureByLevel = mapOf(
        1 to "cure_light_wounds",
        2 to "cure_moderate_wounds",
        3 to "cure_serious_wounds",
        4 to "cure_critical_wounds",
        5 to "cure_light_wounds_mass",
        6 to "cure_moderate_wounds_mass",
        7 to "cure_serious_wounds_mass",
        8 to "cure_critical_wounds_mass",
    )
    private val inflictByLevel = mapOf(
        1 to "inflict_light_wounds",
        2 to "inflict_moderate_wounds",
        3 to "inflict_serious_wounds",
        4 to "inflict_critical_wounds",
        5 to "inflict_light_wounds_mass",
        6 to "inflict_moderate_wounds_mass",
        7 to "inflict_serious_wounds_mass",
        8 to "inflict_critical_wounds_mass",
    )

    fun forcedMode(alignment: Alignment, deityAlignment: Alignment? = null): ClericSpontaneousMode? = when (alignment) {
        Alignment.LAWFUL_GOOD, Alignment.NEUTRAL_GOOD, Alignment.CHAOTIC_GOOD -> ClericSpontaneousMode.CURE
        Alignment.LAWFUL_EVIL, Alignment.NEUTRAL_EVIL, Alignment.CHAOTIC_EVIL -> ClericSpontaneousMode.INFLICT
        else -> when (deityAlignment) {
            Alignment.LAWFUL_GOOD, Alignment.NEUTRAL_GOOD, Alignment.CHAOTIC_GOOD -> ClericSpontaneousMode.CURE
            Alignment.LAWFUL_EVIL, Alignment.NEUTRAL_EVIL, Alignment.CHAOTIC_EVIL -> ClericSpontaneousMode.INFLICT
            else -> null
        }
    }

    fun resolvedMode(
        alignment: Alignment,
        neutralChoice: ClericSpontaneousMode?,
        deityAlignment: Alignment? = null,
    ): ClericSpontaneousMode? = forcedMode(alignment, deityAlignment) ?: neutralChoice

    fun spells(mode: ClericSpontaneousMode?): Map<Int, SpellId> = when (mode) {
        ClericSpontaneousMode.CURE -> cureByLevel
        ClericSpontaneousMode.INFLICT -> inflictByLevel
        null -> emptyMap()
    }
}

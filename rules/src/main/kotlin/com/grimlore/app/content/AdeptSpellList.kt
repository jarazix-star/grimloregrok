package com.grimlore.app.content

import com.grimlore.app.model.SpellDef

/** Generated Core NPC Adept spell levels from the declared-OGL Paizo PCGen class table. */
object AdeptSpellList {
    val levels: Map<String, Int> = mapOf(
        "aid" to 2,
        "animal_trance" to 2,
        "animate_dead" to 3,
        "baleful_polymorph" to 5,
        "bears_endurance" to 2,
        "bestow_curse" to 3,
        "bless" to 1,
        "break_enchantment" to 5,
        "bulls_strength" to 2,
        "burning_hands" to 1,
        "cats_grace" to 2,
        "cause_fear" to 1,
        "command" to 1,
        "commune" to 5,
        "comprehend_languages" to 1,
        "contagion" to 3,
        "continual_flame" to 3,
        "create_water" to 0,
        "cure_critical_wounds" to 4,
        "cure_light_wounds" to 1,
        "cure_moderate_wounds" to 2,
        "cure_serious_wounds" to 3,
        "darkness" to 2,
        "daylight" to 3,
        "deeper_darkness" to 3,
        "delay_poison" to 2,
        "detect_chaos" to 1,
        "detect_evil" to 1,
        "detect_good" to 1,
        "detect_law" to 1,
        "detect_magic" to 0,
        "endure_elements" to 1,
        "ghost_sound" to 0,
        "guidance" to 0,
        "heal" to 5,
        "invisibility" to 2,
        "light" to 0,
        "lightning_bolt" to 3,
        "major_creation" to 5,
        "mending" to 0,
        "minor_creation" to 4,
        "mirror_image" to 2,
        "neutralize_poison" to 3,
        "obscuring_mist" to 1,
        "polymorph" to 4,
        "protection_from_chaos" to 1,
        "protection_from_evil" to 1,
        "protection_from_good" to 1,
        "protection_from_law" to 1,
        "purify_food_and_drink" to 0,
        "raise_dead" to 5,
        "read_magic" to 0,
        "remove_curse" to 3,
        "remove_disease" to 3,
        "resist_energy" to 2,
        "restoration" to 4,
        "scorching_ray" to 2,
        "see_invisibility" to 2,
        "sleep" to 1,
        "stabilize" to 0,
        "stoneskin" to 4,
        "tongues" to 3,
        "touch_of_fatigue" to 0,
        "true_seeing" to 5,
        "wall_of_fire" to 4,
        "wall_of_stone" to 5,
        "web" to 2,
    )

    fun applyTo(spells: Map<String, SpellDef>): Map<String, SpellDef> =
        spells.mapValues { (id, spell) ->
            val level = levels[id]
            if (level == null || "adept" in spell.levelsByClass) spell
            else spell.copy(levelsByClass = spell.levelsByClass + ("adept" to level))
        }
}

package com.grimlore.app.content

import com.grimlore.app.model.SelectableOptionDef

/**
 * Witch patron themes from Advanced Player's Guide (PZO1115) pp. 70–71.
 * [grantedSpellsByLevel] keys are patron-spell ordinals 1–9 (unlocked at witch levels
 * 2/4/6/8/10/12/14/16/18), matching the oracle mystery-spell convention.
 *
 * Spell ids follow Core/APG corpus naming; a few APG-only spells may not yet have SpellDefs
 * (still stored so patrons stay complete when the corpus grows).
 */
object WitchPatrons {
    const val POOL = "witch_patron"
    const val SELECTION = "witch_patron_pick"

    private fun patron(id: String, name: String, spells: List<String>) = SelectableOptionDef(
        id = "witch_patron_$id",
        poolId = POOL,
        name = name,
        description = "Patron theme: $name. Bonus spells at even witch levels (2nd–18th) are " +
            "added to the familiar's stored spells.",
        grantedSpellsByLevel = spells.mapIndexed { index, spellId -> (index + 1) to spellId }.toMap(),
    )

    /** The 12 original APG patron themes. */
    val patrons: List<SelectableOptionDef> = listOf(
        patron(
            "agility", "Agility",
            listOf(
                "jump", "cats_grace", "haste", "freedom_of_movement", "polymorph",
                "cats_grace_mass", "ethereal_jaunt", "animal_shapes", "shapechange",
            ),
        ),
        patron(
            "animals", "Animals",
            listOf(
                "charm_animal", "speak_with_animals", "dominate_animal", "summon_natures_ally_iv",
                "animal_growth", "antilife_shell", "beast_shape_iv", "animal_shapes",
                "summon_natures_ally_ix",
            ),
        ),
        patron(
            "deception", "Deception",
            listOf(
                "ventriloquism", "invisibility", "blink", "confusion", "passwall",
                "programmed_image", "invisibility_mass", "scintillating_pattern", "time_stop",
            ),
        ),
        patron(
            "elements", "Elements",
            listOf(
                "shocking_grasp", "flaming_sphere", "fireball", "wall_of_ice", "flame_strike",
                "freezing_sphere", "vortex", "fire_storm", "meteor_swarm",
            ),
        ),
        patron(
            "endurance", "Endurance",
            listOf(
                "endure_elements", "bears_endurance", "protection_from_energy", "spell_immunity",
                "spell_resistance", "bears_endurance_mass", "restoration_greater", "iron_body",
                "miracle",
            ),
        ),
        patron(
            "plague", "Plague",
            listOf(
                "detect_undead", "command_undead", "contagion", "animate_dead", "giant_vermin",
                "create_undead", "control_undead", "create_greater_undead", "energy_drain",
            ),
        ),
        patron(
            "shadow", "Shadow",
            listOf(
                "silent_image", "darkness", "deeper_darkness", "shadow_conjuration",
                "shadow_evocation", "shadow_walk", "shadow_conjuration_greater",
                "shadow_evocation_greater", "shades",
            ),
        ),
        patron(
            "strength", "Strength",
            listOf(
                "divine_favor", "bulls_strength", "magic_weapon_greater", "divine_power",
                "righteous_might", "bulls_strength_mass", "giant_form_i", "giant_form_ii",
                "shapechange",
            ),
        ),
        patron(
            "transformation", "Transformation",
            listOf(
                "jump", "bears_endurance", "beast_shape_i", "beast_shape_ii", "beast_shape_iii",
                "form_of_the_dragon_i", "form_of_the_dragon_ii", "form_of_the_dragon_iii",
                "shapechange",
            ),
        ),
        patron(
            "trickery", "Trickery",
            listOf(
                "animate_rope", "mirror_image", "major_image", "hallucinatory_terrain",
                "mirage_arcana", "mislead", "reverse_gravity", "screen", "time_stop",
            ),
        ),
        patron(
            "water", "Water",
            listOf(
                // APG: bless water / curse water at 2nd — store bless_water as primary.
                "bless_water", "slipstream", "water_breathing", "control_water", "geyser",
                "elemental_body_iii", "elemental_body_iv", "seamantle", "tsunami",
            ),
        ),
        patron(
            "wisdom", "Wisdom",
            listOf(
                "shield_of_faith", "owls_wisdom", "magic_vestment", "globe_of_invulnerability_lesser",
                "dream", "globe_of_invulnerability", "spell_turning", "protection_from_spells",
                "mages_disjunction",
            ),
        ),
    )

    val all: List<SelectableOptionDef> = patrons
}

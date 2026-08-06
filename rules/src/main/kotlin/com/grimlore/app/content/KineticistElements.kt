package com.grimlore.app.content

import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Ability

/**
 * Kineticist elemental focus + simple blast/defense hooks (OA).
 * PCGen: Kineticist ~ Elemental Focus / Burn / Kinetic Blast categories.
 * d20pfsrd: occult-classes/kineticist
 */
object KineticistElements {
    const val ELEMENT_POOL = "kineticist_elemental_focus"
    const val EXPANDED_ELEMENT_POOL = "kineticist_expanded_element"
    const val ELEMENT_SELECTION = "kineticist_elemental_focus_choice"
    const val EXPANDED_ELEMENT_SELECTION = "kineticist_expanded_element_choice"
    const val INFUSION_POOL = "kineticist_infusion"
    const val INFUSION_SELECTION = "kineticist_infusion_choice"
    const val UTILITY_POOL = "kineticist_utility_wild_talent"
    const val UTILITY_SELECTION = "kineticist_utility_wild_talent_choice"
    const val COMPOSITE_POOL = "kineticist_composite_blast"
    const val COMPOSITE_SELECTION = "kineticist_composite_blast_choice"
    const val OVERFLOW_ABILITY_POOL = "kineticist_overflow_ability"
    const val OVERFLOW_FIRST_SELECTION = "kineticist_overflow_first_ability_choice"
    const val OVERFLOW_SECOND_SELECTION = "kineticist_overflow_second_ability_choice"

    data class BlastSpec(
        val id: String,
        val name: String,
        val damageType: String,
        val isPhysical: Boolean,
    )

    data class CompositeBlastSpec(
        val id: String,
        val name: String,
        val description: String,
        val damageType: String,
        val isPhysical: Boolean,
        val requiredBlastIds: Set<String> = emptySet(),
        val requiredPrimaryElement: String? = null,
        val requiredExpandedElement: String? = null,
        val burn: Int = 2,
        /** Force Blast is explicitly a simple-energy-blast damage exception. */
        val usesSimpleEnergyDamage: Boolean = false,
        /** Aetheric Boost modifies another blast instead of making its own attack. */
        val boostsAnotherBlast: Boolean = false,
    )

    data class ElementSpec(
        val key: String,
        val name: String,
        val summary: String,
        val simpleBlastId: String,
        val simpleBlastName: String,
        val damageType: String,
        val defenseName: String,
        val defenseSummary: String,
        /**
         * Physical blasts (p. 15-16, OA): damage = 1d6+1 (die and flat bonus both scale together)
         * + full Con modifier. Energy blasts: damage = 1d6 (no per-die flat bonus) + half Con
         * modifier (rounded down). Aether/Earth are physical; Air/Fire/Water are energy - verified
         * against the class's own "Kinetic Blasts" text, not guessed from [damageType]'s wording
         * (e.g. Aether's "bludgeoning (force)" reads energy-like but is RAW physical).
         */
        val blastIsPhysical: Boolean,
    )

    val elements: List<ElementSpec> = listOf(
        ElementSpec("aether", "Aether", "Force and telekinetic aether.", "telekinetic_blast", "Telekinetic Blast", "bludgeoning (force)", "Force Ward", "Temp HP buffer scaling with level.", blastIsPhysical = true),
        ElementSpec("air", "Air", "Electricity and air.", "electric_blast", "Electric Blast", "electricity", "Enveloping Winds", "Ranged attack miss chance / wind wall-like defenses.", blastIsPhysical = false),
        ElementSpec("earth", "Earth", "Bludgeoning earth and acid options.", "earth_blast", "Earth Blast", "bludgeoning", "Flesh of Stone", "DR/adamantine scaling.", blastIsPhysical = true),
        ElementSpec("fire", "Fire", "Fire damage and heat.", "fire_blast", "Fire Blast", "fire", "Searing Flesh", "Retaliatory fire damage against natural attacks, unarmed strikes, grapplers, and striking weapons.", blastIsPhysical = false),
        ElementSpec("water", "Water", "Cold and bludgeoning water.", "cold_blast", "Cold Blast", "cold", "Shroud of Water", "Choose a scaling armor or shield bonus from the water shroud.", blastIsPhysical = false),
    )

    /**
     * Elements with multiple legal 1st-level simple blasts. The existing element option remains
     * the default blast id for save compatibility; these variants are additional choices in the
     * same one-pick elemental-focus pool.
     */
    private val additionalSimpleBlasts: Map<String, List<BlastSpec>> = mapOf(
        "air" to listOf(BlastSpec("air_blast", "Air Blast", "bludgeoning", isPhysical = true)),
        "water" to listOf(BlastSpec("water_blast", "Water Blast", "bludgeoning", isPhysical = true)),
    )

    fun simpleBlastsForElement(elementKey: String): List<BlastSpec> {
        val element = elements.firstOrNull { it.key == elementKey } ?: return emptyList()
        return listOf(
            BlastSpec(
                id = element.simpleBlastId,
                name = element.simpleBlastName,
                damageType = element.damageType,
                isPhysical = element.blastIsPhysical,
            ),
        ) + additionalSimpleBlasts[elementKey].orEmpty()
    }

    private fun elementalFocusOptionId(element: ElementSpec, blast: BlastSpec): String =
        if (blast.id == element.simpleBlastId) {
            "kineticist_element_${element.key}"
        } else {
            "kineticist_element_${element.key}_${blast.id}"
        }

    private fun expandedElementOptionId(element: ElementSpec, blast: BlastSpec): String =
        if (blast.id == element.simpleBlastId) {
            "kineticist_expanded_${element.key}"
        } else {
            "kineticist_expanded_${element.key}_${blast.id}"
        }

    fun elementKeyFromOptionId(optionId: String): String? {
        return elements.firstOrNull { element ->
            simpleBlastsForElement(element.key).any { blast ->
                elementalFocusOptionId(element, blast) == optionId
            }
        }?.key
    }

    fun simpleBlastFromElementOptionId(optionId: String): BlastSpec? = elements.firstNotNullOfOrNull { element ->
        simpleBlastsForElement(element.key).firstOrNull { blast ->
            elementalFocusOptionId(element, blast) == optionId
        }
    }

    fun expandedElementKeyFromOptionId(optionId: String): String? = elements.firstOrNull { element ->
        simpleBlastsForElement(element.key).any { blast -> expandedElementOptionId(element, blast) == optionId }
    }?.key

    fun simpleBlastFromExpandedOptionId(optionId: String): BlastSpec? = elements.firstNotNullOfOrNull { element ->
        simpleBlastsForElement(element.key).firstOrNull { blast -> expandedElementOptionId(element, blast) == optionId }
    }

    val elementOptions: List<SelectableOptionDef> = elements.flatMap { e ->
        val blasts = simpleBlastsForElement(e.key)
        blasts.map { blast ->
            SelectableOptionDef(
                id = elementalFocusOptionId(e, blast),
                poolId = ELEMENT_POOL,
                name = if (blasts.size == 1) e.name else "${e.name} - ${blast.name}",
                description = "${e.summary} Simple blast: ${blast.name} (${blast.damageType}; ${if (blast.isPhysical) "physical, normal AC" else "energy, touch AC"}). Defense: ${e.defenseName}.",
            )
        }
    }

    val expandedElementOptions: List<SelectableOptionDef> = elements.flatMap { e ->
        val blasts = simpleBlastsForElement(e.key)
        blasts.map { blast ->
            SelectableOptionDef(
                id = expandedElementOptionId(e, blast),
                poolId = EXPANDED_ELEMENT_POOL,
                name = "Expanded Element: ${e.name}${if (blasts.size > 1) " - ${blast.name}" else ""}",
                description = "Gain ${e.name} and ${blast.name} as an expanded element/simple blast (composite blasts unlock when eligible).",
                prerequisites = listOf(Prerequisite.HasClassLevel("kineticist", 7)),
            )
        }
    }

    data class WildTalentSpec(
        val id: String,
        val name: String,
        val description: String,
        val minLevel: Int,
        val burn: Int,
        val allowedElements: Set<String> = emptySet(),
        val requiredOptionIds: Set<String> = emptySet(),
        val anyRequiredOptionIds: Set<String> = emptySet(),
    )

    private fun elementPrerequisite(allowedElements: Set<String>): Prerequisite? {
        if (allowedElements.isEmpty()) return null
        val options = elements
            .filter { it.key in allowedElements }
            .flatMap { element ->
                simpleBlastsForElement(element.key).flatMap { blast ->
                    listOf(
                        Prerequisite.HasSelection(elementalFocusOptionId(element, blast)),
                        Prerequisite.HasSelection(expandedElementOptionId(element, blast)),
                    )
                }
            }
        return Prerequisite.AnyOf(options)
    }

    private fun WildTalentSpec.toOption(poolId: String): SelectableOptionDef = SelectableOptionDef(
        id = id,
        poolId = poolId,
        name = name,
        description = "$description Wild talent level $minLevel; burn $burn; " +
            if (allowedElements.isEmpty()) "universal." else "elements: ${allowedElements.sorted().joinToString()}.",
        prerequisites = buildList {
            // OA: talent level is spell-like, not class level. A kineticist normally qualifies at
            // twice the talent level; the starting infusion is the explicit 1st-level exception.
            val requiredClassLevel = if (minLevel == 1) 1 else minLevel * 2
            add(Prerequisite.HasClassLevel("kineticist", requiredClassLevel))
            elementPrerequisite(allowedElements)?.let(::add)
            requiredOptionIds.forEach { add(Prerequisite.HasSelection(it)) }
            if (anyRequiredOptionIds.isNotEmpty()) {
                add(Prerequisite.AnyOf(anyRequiredOptionIds.map { Prerequisite.HasSelection(it) }))
            }
        },
    )

    val infusionSpecs: List<WildTalentSpec> = listOf(
        WildTalentSpec("kineticist_infusion_bowling_infusion", "Bowling Infusion", "Blast can trip the target (CMB with Con).", 2, 2, setOf("aether", "earth")),
        WildTalentSpec("kineticist_infusion_brilliant_infusion", "Brilliant Infusion", "Blast ignores cover and concealment partially.", 6, 4, setOf("fire")),
        WildTalentSpec("kineticist_infusion_burning_infusion", "Burning Infusion", "Fire blasts catch targets on fire.", 1, 1, setOf("fire")),
        WildTalentSpec("kineticist_infusion_chain", "Chain", "Electric blasts arc to secondary targets.", 5, 3, setOf("air")),
        WildTalentSpec("kineticist_infusion_chilling_infusion", "Chilling Infusion", "Cold blasts can stagger.", 5, 3, setOf("water")),
        WildTalentSpec("kineticist_infusion_cloud", "Cloud", "Shape blast into a lingering cloud.", 7, 4, setOf("air", "water")),
        WildTalentSpec("kineticist_infusion_cyclone", "Cyclone", "Air blast whirlwind form.", 4, 3, setOf("air")),
        WildTalentSpec("kineticist_infusion_deadly_earth", "Deadly Earth", "Create an earth blast field.", 6, 4, setOf("earth")),
        WildTalentSpec("kineticist_infusion_disintegrating_infusion", "Disintegrating Infusion", "Aether blast disintegrates objects and creatures.", 6, 4, setOf("aether")),
        WildTalentSpec("kineticist_infusion_draining_infusion", "Draining Infusion", "Blast drains elemental energy.", 1, 1),
        WildTalentSpec("kineticist_infusion_entangling_infusion", "Entangling Infusion", "Blast can entangle.", 2, 2, setOf("earth", "water")),
        WildTalentSpec("kineticist_infusion_eruption", "Eruption", "Cylinder blast form.", 3, 2, setOf("fire")),
        WildTalentSpec("kineticist_infusion_explosion", "Explosion", "Burst form centered on a point.", 7, 4, setOf("fire")),
        WildTalentSpec("kineticist_infusion_extended_range", "Extended Range", "Increase blast range.", 1, 1),
        WildTalentSpec("kineticist_infusion_extreme_range", "Extreme Range", "Increase blast range further.", 3, 2),
        WildTalentSpec("kineticist_infusion_fan_of_flames", "Fan of Flames", "Cone form for fire blasts.", 1, 1, setOf("fire")),
        WildTalentSpec("kineticist_infusion_flash_infusion", "Flash Infusion", "Blast can dazzle or blind.", 4, 3, setOf("fire")),
        WildTalentSpec("kineticist_infusion_flurry_of_blasts", "Flurry of Blasts", "Multiple lower-damage blasts.", 3, 2),
        WildTalentSpec("kineticist_infusion_foe_throw", "Foe Throw", "Telekinetic blast throws a creature.", 3, 2, setOf("aether")),
        WildTalentSpec("kineticist_infusion_force_hook", "Force Hook", "Aether hook pulls you toward the target.", 3, 2, setOf("aether")),
        WildTalentSpec("kineticist_infusion_fragmentation", "Fragmentation", "Burst secondary damage around the target.", 7, 4, setOf("earth", "water")),
        WildTalentSpec("kineticist_infusion_grappling_infusion", "Grappling Infusion", "Blast can grapple.", 5, 3),
        WildTalentSpec("kineticist_infusion_gusting_infusion", "Gusting Infusion", "Air blast impedes ranged attacks.", 1, 1, setOf("air")),
        WildTalentSpec("kineticist_infusion_impale", "Impale", "Piercing line blast form.", 3, 2, setOf("earth", "water")),
        WildTalentSpec("kineticist_infusion_kinetic_blade", "Kinetic Blade", "Form a light melee weapon from your blast.", 1, 1),
        WildTalentSpec("kineticist_infusion_kinetic_fist", "Kinetic Fist", "Empower unarmed strikes with kinetic energy.", 1, 1),
        WildTalentSpec("kineticist_infusion_kinetic_whip", "Kinetic Whip", "Give kinetic blade reach and attacks of opportunity.", 3, 2),
        WildTalentSpec("kineticist_infusion_magnetic_infusion", "Magnetic Infusion", "Magnetize a target against metal attacks.", 3, 2, setOf("air", "earth")),
        WildTalentSpec("kineticist_infusion_many_throw", "Many Throw", "Multiple telekinetic missiles.", 8, 4, setOf("aether")),
        WildTalentSpec("kineticist_infusion_mobile_blast", "Mobile Blast", "Move a sustained blast zone.", 3, 2),
        WildTalentSpec("kineticist_infusion_pure_flame_infusion", "Pure-Flame Infusion", "Fire ignores resistance and spell resistance.", 7, 4, setOf("fire")),
        WildTalentSpec("kineticist_infusion_pushing_infusion", "Pushing Infusion", "Bull rush with the blast.", 1, 1, setOf("aether", "air", "earth", "water")),
        WildTalentSpec("kineticist_infusion_quenching_infusion", "Quenching Infusion", "Water extinguishes fire effects.", 1, 1, setOf("water")),
        WildTalentSpec("kineticist_infusion_rare_metal_infusion", "Rare-Metal Infusion", "Metal blast counts as a chosen special material.", 3, 2, setOf("earth")),
        WildTalentSpec("kineticist_infusion_snake", "Snake", "Bend the blast around barriers.", 3, 2),
        WildTalentSpec("kineticist_infusion_spray", "Spray", "Cone spray form.", 4, 3, setOf("water")),
        WildTalentSpec("kineticist_infusion_thundering_infusion", "Thundering Infusion", "Thunder rider on an air blast.", 1, 1, setOf("air")),
        WildTalentSpec("kineticist_infusion_torrent", "Torrent", "Thirty-foot line form.", 3, 2, setOf("air", "fire", "water")),
        WildTalentSpec("kineticist_infusion_unraveling_infusion", "Unraveling Infusion", "Dispel magic effects on hit.", 5, 3, setOf("fire")),
        WildTalentSpec("kineticist_infusion_wall", "Wall", "Create a wall of kinetic energy.", 5, 3),
        WildTalentSpec("kineticist_infusion_blade_rush", "Blade Rush", "Move to a target and attack with kinetic blade.", 2, 2),
        WildTalentSpec("kineticist_infusion_focused_blast", "Focused Blast", "Trade blast damage for improved accuracy.", 2, 2),
        WildTalentSpec("kineticist_infusion_spindle", "Spindle", "Attack every creature along a line.", 2, 2),
        WildTalentSpec("kineticist_infusion_blade_whirlwind", "Blade Whirlwind", "Kinetic blade attack against nearby creatures.", 5, 3),
        WildTalentSpec("kineticist_infusion_whip_hurricane", "Whip Hurricane", "Threaten an expanded area with kinetic whip.", 6, 4),
        WildTalentSpec("kineticist_infusion_telekinetic_boomerang", "Telekinetic Boomerang", "Throw a held weapon that returns.", 1, 1, setOf("aether")),
        WildTalentSpec("kineticist_infusion_elemental_trap", "Elemental Trap", "Set a blast-powered elemental trap.", 3, 2),
        WildTalentSpec("kineticist_infusion_tremor", "Tremor", "Create a localized earth tremor.", 5, 3, setOf("earth")),
    )
    val infusions: List<SelectableOptionDef> = infusionSpecs.map { it.toOption(INFUSION_POOL) }
    val infusionSpecById: Map<String, WildTalentSpec> = infusionSpecs.associateBy { it.id }

    val utilitySpecs: List<WildTalentSpec> = listOf(
        WildTalentSpec("kineticist_util_aerial_adaptation", "Aerial Adaptation", "Adapt comfortably to altitude and thin air.", 1, 0, setOf("air")),
        WildTalentSpec("kineticist_util_aerial_evasion", "Aerial Evasion", "Improve evasive protection while airborne.", 3, 1, setOf("air")),
        WildTalentSpec("kineticist_util_aether_puppet", "Aether Puppet", "Manipulate a creature telekinetically.", 5, 0, setOf("aether")),
        WildTalentSpec("kineticist_util_air_cushion", "Air Cushion", "Soften falls with air.", 1, 0, setOf("air")),
        WildTalentSpec("kineticist_util_air_shroud", "Air Shroud", "Surround yourself with breathable air.", 1, 0, setOf("air")),
        WildTalentSpec("kineticist_util_air_shroud_greater", "Air Shroud, Greater", "Extend air shroud protection to others.", 5, 0, setOf("air"), requiredOptionIds = setOf("kineticist_util_air_shroud")),
        WildTalentSpec("kineticist_util_air_s_leap", "Air's Leap", "Improve jumping and soften falls.", 1, 0, setOf("air")),
        WildTalentSpec("kineticist_util_air_s_reach", "Air's Reach", "Extend the reach of aerokinetic effects.", 1, 0, setOf("air")),
        WildTalentSpec("kineticist_util_basic_aerokinesis", "Basic Aerokinesis", "Perform minor manipulations of air.", 1, 0, setOf("air")),
        WildTalentSpec("kineticist_util_basic_geokinesis", "Basic Geokinesis", "Perform minor manipulations of earth.", 1, 0, setOf("earth")),
        WildTalentSpec("kineticist_util_basic_hydrokinesis", "Basic Hydrokinesis", "Perform minor manipulations of water.", 1, 0, setOf("water")),
        WildTalentSpec("kineticist_util_basic_pyrokinesis", "Basic Pyrokinesis", "Perform minor manipulations of fire.", 1, 0, setOf("fire")),
        WildTalentSpec("kineticist_util_basic_telekinesis", "Basic Telekinesis", "Manipulate unattended objects at range.", 1, 0, setOf("aether")),
        WildTalentSpec("kineticist_util_celerity", "Celerity", "Grant a short speed burst.", 3, 0, setOf("air")),
        WildTalentSpec("kineticist_util_cold_adaptation", "Cold Adaptation", "Gain scaling cold resistance.", 1, 0, setOf("fire", "water")),
        WildTalentSpec("kineticist_util_cold_snap", "Cold Snap", "Project an aura of severe cold.", 3, 1, setOf("water"), requiredOptionIds = setOf("kineticist_util_cold_adaptation")),
        WildTalentSpec("kineticist_util_earth_climb", "Earth Climb", "Climb earthen and stone surfaces.", 2, 0, setOf("earth")),
        WildTalentSpec("kineticist_util_earth_glide", "Earth Glide", "Move through earth and stone.", 5, 0, setOf("earth"), requiredOptionIds = setOf("kineticist_util_earth_climb")),
        WildTalentSpec("kineticist_util_earth_walk", "Earth Walk", "Ignore difficult natural earth terrain.", 1, 0, setOf("earth")),
        WildTalentSpec("kineticist_util_elemental_grip", "Elemental Grip", "Restrain a creature with elemental force.", 3, 0),
        WildTalentSpec("kineticist_util_enduring_earth", "Enduring Earth", "Extend the duration of geokinetic creations.", 4, 0, setOf("earth")),
        WildTalentSpec("kineticist_util_engulfing_winds", "Engulfing Winds", "Extend enveloping winds to nearby allies.", 3, 0, setOf("air")),
        WildTalentSpec("kineticist_util_expanded_defense", "Expanded Defense", "Gain the defensive talent of an expanded element.", 4, 0),
        WildTalentSpec("kineticist_util_fire_sculptor", "Fire Sculptor", "Shape and move existing fire.", 1, 0, setOf("fire")),
        WildTalentSpec("kineticist_util_fire_s_fury", "Fire's Fury", "Increase fire blast damage.", 1, 0, setOf("fire")),
        // Preserve the legacy id so existing saves migrate cleanly; the source name is Firesight.
        WildTalentSpec("kineticist_util_heatsight", "Firesight", "See through flame and smoke.", 3, 0, setOf("fire")),
        WildTalentSpec("kineticist_util_flame_jet", "Flame Jet", "Fly briefly on a jet of flame.", 3, 0, setOf("fire")),
        WildTalentSpec("kineticist_util_flame_jet_greater", "Flame Jet, Greater", "Gain sustained flight on a jet of flame.", 5, 0, setOf("fire"), requiredOptionIds = setOf("kineticist_util_flame_jet")),
        WildTalentSpec("kineticist_util_flame_shield", "Flame Shield", "Surround yourself with a defensive fire shield.", 5, 1, setOf("fire")),
        WildTalentSpec("kineticist_util_force_barrier", "Force Barrier", "Project your force ward as a barrier.", 5, 0, setOf("aether")),
        WildTalentSpec("kineticist_util_from_the_ashes", "From the Ashes", "Return to life in a burst of flame.", 9, 2, setOf("fire")),
        WildTalentSpec("kineticist_util_heat_adaptation", "Heat Adaptation", "Gain scaling fire resistance.", 1, 0, setOf("fire", "water")),
        WildTalentSpec("kineticist_util_heat_wave", "Heat Wave", "Project an aura of severe heat.", 3, 1, setOf("fire"), requiredOptionIds = setOf("kineticist_util_heat_adaptation")),
        WildTalentSpec("kineticist_util_ice_path", "Ice Path", "Create a temporary path of ice.", 5, 1),
        WildTalentSpec("kineticist_util_ice_sculptor", "Ice Sculptor", "Shape existing ice.", 4, 0, setOf("water")),
        WildTalentSpec("kineticist_util_icewalker", "Icewalker", "Move safely across ice and snow.", 1, 0, setOf("water")),
        WildTalentSpec("kineticist_util_jagged_flesh", "Jagged Flesh", "Grow damaging stone projections.", 3, 1, setOf("earth")),
        WildTalentSpec("kineticist_util_kinetic_cover", "Kinetic Cover", "Create cover from your element.", 1, 0, setOf("aether", "earth", "water")),
        WildTalentSpec("kineticist_util_kinetic_form", "Kinetic Form", "Increase your size with elemental matter.", 5, 1),
        WildTalentSpec("kineticist_util_kinetic_healer", "Kinetic Healer", "Heal a touched creature by accepting burn.", 1, 1, setOf("aether", "water")),
        WildTalentSpec("kineticist_util_reverse_shift", "Reverse Shift", "Return a creature from planar displacement.", 8, 0, setOf("air")),
        WildTalentSpec("kineticist_util_ride_the_blast", "Ride the Blast", "Travel along the path of your blast.", 6, 0),
        WildTalentSpec("kineticist_util_searing_flame", "Searing Flame", "Burning infusion reduces fire resistance.", 2, 0, setOf("fire"), requiredOptionIds = setOf("kineticist_infusion_burning_infusion")),
        WildTalentSpec("kineticist_util_seismic_master", "Seismic Master", "Create earthquake-like effects.", 9, 0, setOf("earth")),
        WildTalentSpec("kineticist_util_self_telekinesis", "Self Telekinesis", "Move yourself through the air telekinetically.", 3, 0, setOf("aether")),
        WildTalentSpec("kineticist_util_self_telekinesis_greater", "Self Telekinesis, Greater", "Gain stronger sustained telekinetic flight.", 5, 0, setOf("aether"), requiredOptionIds = setOf("kineticist_util_self_telekinesis")),
        WildTalentSpec("kineticist_util_shift_earth", "Shift Earth", "Move and reshape earth.", 4, 0, setOf("earth"), requiredOptionIds = setOf("kineticist_util_kinetic_cover")),
        WildTalentSpec("kineticist_util_shift_earth_greater", "Shift Earth, Greater", "Move a much greater volume of earth.", 7, 0, setOf("earth"), requiredOptionIds = setOf("kineticist_util_kinetic_cover", "kineticist_util_shift_earth")),
        WildTalentSpec("kineticist_util_shimmering_mirage", "Shimmering Mirage", "Distort your outline with a watery mirage.", 5, 1, setOf("water")),
        WildTalentSpec("kineticist_util_skilled_kineticist", "Skilled Kineticist", "Gain element-associated skill benefits.", 1, 0),
        WildTalentSpec("kineticist_util_skilled_kineticist_greater", "Skilled Kineticist, Greater", "Improve skilled kineticist's benefits.", 2, 0, requiredOptionIds = setOf("kineticist_util_skilled_kineticist")),
        WildTalentSpec("kineticist_util_slick", "Slick", "Create slippery surfaces.", 1, 0, setOf("water")),
        WildTalentSpec("kineticist_util_smoke_storm", "Smoke Storm", "Fill an area with smoke.", 3, 0, setOf("fire")),
        WildTalentSpec("kineticist_util_spark_of_life", "Spark of Life", "Create a temporary elemental creature.", 5, 0),
        WildTalentSpec("kineticist_util_spell_deflection", "Spell Deflection", "Deflect hostile spells telekinetically.", 7, 0, setOf("aether")),
        WildTalentSpec("kineticist_util_stone_sculptor", "Stone Sculptor", "Shape existing stone.", 5, 0, setOf("earth")),
        WildTalentSpec("kineticist_util_suffocate", "Suffocate", "Deprive a creature of breathable air.", 6, 0, setOf("aether", "air", "water")),
        WildTalentSpec("kineticist_util_telekinetic_deflection", "Telekinetic Deflection", "Turn aside attacks with telekinetic force.", 8, 0, setOf("aether")),
        WildTalentSpec("kineticist_util_telekinetic_finesse", "Telekinetic Finesse", "Perform delicate tasks telekinetically.", 1, 0, setOf("aether")),
        // Preserve the legacy id; its level and effect identify the source talent Telekinetic Globe.
        WildTalentSpec("kineticist_util_greater_telekinesis", "Telekinetic Globe", "Create and move a globe of force.", 8, 0, setOf("aether"), requiredOptionIds = setOf("kineticist_util_force_barrier")),
        WildTalentSpec("kineticist_util_telekinetic_haul", "Telekinetic Haul", "Move much heavier objects telekinetically.", 2, 0, setOf("aether"), requiredOptionIds = setOf("kineticist_util_basic_telekinesis")),
        WildTalentSpec("kineticist_util_telekinetic_invisibility", "Telekinetic Invisibility", "Hide a creature by bending light telekinetically.", 3, 0, setOf("aether")),
        WildTalentSpec("kineticist_util_telekinetic_maneuvers", "Telekinetic Maneuvers", "Perform combat maneuvers at range.", 4, 0, setOf("aether")),
        WildTalentSpec("kineticist_util_tidal_wave", "Tidal Wave", "Create a devastating wave of water.", 9, 1, setOf("water")),
        WildTalentSpec("kineticist_util_touchsight", "Touchsight", "Sense nearby creatures and objects telekinetically.", 3, 0, setOf("aether")),
        WildTalentSpec("kineticist_util_touchsight_reactive", "Touchsight, Reactive", "Trigger touchsight instantly when threatened.", 5, 0, setOf("aether"), requiredOptionIds = setOf("kineticist_util_touchsight")),
        WildTalentSpec("kineticist_util_trail_of_flames", "Trail of Flames", "Leave a damaging trail of fire as you move.", 5, 0, setOf("fire")),
        WildTalentSpec("kineticist_util_tremorsense", "Tremorsense", "Gain tremorsense while touching earth.", 3, 0, setOf("earth")),
        WildTalentSpec("kineticist_util_tremorsense_greater", "Tremorsense, Greater", "Extend the range and utility of tremorsense.", 5, 0, setOf("earth"), requiredOptionIds = setOf("kineticist_util_tremorsense")),
        WildTalentSpec("kineticist_util_veil_of_mists", "Veil of Mists", "Conceal an area with mist.", 2, 0, setOf("water")),
        WildTalentSpec("kineticist_util_voice_of_the_wind", "Voice of the Wind", "Carry messages on the wind.", 1, 0, setOf("air")),
        WildTalentSpec("kineticist_util_water_manipulator", "Water Manipulator", "Manipulate larger quantities of water.", 3, 0, setOf("water"), requiredOptionIds = setOf("kineticist_util_kinetic_cover")),
        WildTalentSpec("kineticist_util_waterdancer", "Waterdancer", "Move with increased grace in water.", 3, 0, setOf("water")),
        WildTalentSpec("kineticist_util_waterdancer_greater", "Waterdancer, Greater", "Gain stronger aquatic movement.", 5, 0, setOf("water"), requiredOptionIds = setOf("kineticist_util_waterdancer")),
        WildTalentSpec("kineticist_util_watersense", "Watersense", "Sense creatures through water.", 4, 0, setOf("water")),
        WildTalentSpec("kineticist_util_weather_master", "Weather Master", "Control local weather.", 8, 0, setOf("air")),
        WildTalentSpec("kineticist_util_wind_manipulator", "Wind Manipulator", "Control powerful wind effects.", 6, 0, setOf("air"), requiredOptionIds = setOf("kineticist_util_engulfing_winds")),
        WildTalentSpec("kineticist_util_windsight", "Windsight", "Sense creatures through moving air.", 3, 0, setOf("air")),
        WildTalentSpec("kineticist_util_windsight_greater", "Windsight, Greater", "Extend the range and clarity of windsight.", 5, 0, setOf("air"), requiredOptionIds = setOf("kineticist_util_windsight")),
        WildTalentSpec("kineticist_util_wings_of_air", "Wings of Air", "Gain sustained flight.", 3, 0, setOf("air"), anyRequiredOptionIds = setOf("kineticist_util_air_cushion", "kineticist_util_air_s_leap")),
    )
    val utilities: List<SelectableOptionDef> = utilitySpecs.map { it.toOption(UTILITY_POOL) }
    val utilitySpecById: Map<String, WildTalentSpec> = utilitySpecs.associateBy { it.id }


    val compositeSpecs: List<CompositeBlastSpec> = listOf(
        CompositeBlastSpec("kineticist_composite_aetheric_boost", "Aetheric Boost", "Add 1 damage per die to a known blast; from 15th, may boost a composite for +1 additional burn.", "same as boosted blast", false, requiredBlastIds = setOf("telekinetic_blast"), boostsAnotherBlast = true),
        CompositeBlastSpec("kineticist_composite_blizzard", "Blizzard Blast", "Directed blizzard.", "half piercing, half cold", true, requiredBlastIds = setOf("air_blast", "cold_blast")),
        CompositeBlastSpec("kineticist_composite_blue_flame", "Blue Flame Blast", "Concentrated intense blue flame.", "fire", false, requiredPrimaryElement = "fire", requiredExpandedElement = "fire"),
        CompositeBlastSpec("kineticist_composite_charged_water", "Charged Water Blast", "Electrically charged water.", "half bludgeoning, half electricity", true, requiredBlastIds = setOf("electric_blast", "water_blast")),
        CompositeBlastSpec("kineticist_composite_force", "Force Blast", "Burst of force; exceptionally uses simple energy-blast damage.", "force", false, requiredPrimaryElement = "aether", requiredExpandedElement = "aether", usesSimpleEnergyDamage = true),
        CompositeBlastSpec("kineticist_composite_ice", "Ice Blast", "Chilling icicle.", "half piercing, half cold", true, requiredPrimaryElement = "water", requiredExpandedElement = "water"),
        CompositeBlastSpec("kineticist_composite_magma", "Magma Blast", "Superheated earth.", "half bludgeoning, half fire", true, requiredBlastIds = setOf("earth_blast", "fire_blast")),
        CompositeBlastSpec("kineticist_composite_metal", "Metal Blast", "Metal clumps, shards, or blades.", "bludgeoning, piercing, or slashing", true, requiredPrimaryElement = "earth", requiredExpandedElement = "earth"),
        CompositeBlastSpec("kineticist_composite_mud", "Mud Blast", "Ball of mud.", "bludgeoning", true, requiredBlastIds = setOf("earth_blast", "water_blast")),
        CompositeBlastSpec("kineticist_composite_plasma", "Plasma Blast", "Superheated gust.", "half bludgeoning, half fire", true, requiredBlastIds = setOf("air_blast", "fire_blast")),
        CompositeBlastSpec("kineticist_composite_sandstorm", "Sandstorm Blast", "Flensing gust of sand.", "piercing and slashing", true, requiredBlastIds = setOf("air_blast", "earth_blast")),
        CompositeBlastSpec("kineticist_composite_steam", "Steam Blast", "Superheated water.", "half bludgeoning, half fire", true, requiredBlastIds = setOf("fire_blast", "water_blast")),
        CompositeBlastSpec("kineticist_composite_thunderstorm", "Thunderstorm Blast", "Air crackling with electricity.", "half bludgeoning, half electricity", true, requiredPrimaryElement = "air", requiredExpandedElement = "air"),
    )

    val composites: List<SelectableOptionDef> = compositeSpecs.map { spec ->
        SelectableOptionDef(
            id = spec.id,
            poolId = COMPOSITE_POOL,
            name = spec.name,
            description = "${spec.description} ${if (spec.isPhysical) "Physical composite" else "Energy/special composite"}; ${spec.damageType}; burn ${spec.burn}.",
            prerequisites = listOf(Prerequisite.HasClassLevel("kineticist", 7)),
        )
    }

    val overflowAbilityOptions: List<SelectableOptionDef> = listOf(
        Ability.STR to "Strength",
        Ability.DEX to "Dexterity",
        Ability.CON to "Constitution",
    ).map { (ability, name) ->
        SelectableOptionDef(
            id = "kineticist_overflow_${ability.name.lowercase()}",
            poolId = OVERFLOW_ABILITY_POOL,
            name = name,
            description = "Elemental Overflow physical-ability priority: $name.",
            prerequisites = listOf(Prerequisite.HasClassLevel("kineticist", 6)),
        )
    }

    fun overflowAbilityFromOptionId(optionId: String): Ability? = when (optionId) {
        "kineticist_overflow_str" -> Ability.STR
        "kineticist_overflow_dex" -> Ability.DEX
        "kineticist_overflow_con" -> Ability.CON
        else -> null
    }

    val allSelectableOptions: List<SelectableOptionDef> =
        elementOptions + expandedElementOptions + infusions + utilities + composites + overflowAbilityOptions

    val defenseFeatures: List<ClassFeatureDef> = elements.map { e ->
        ClassFeatureDef(
            id = "kineticist_defense_${e.key}",
            name = "${e.name}: ${e.defenseName}",
            description = "Elemental defense wild talent. ${e.defenseSummary}",
        )
    }
}

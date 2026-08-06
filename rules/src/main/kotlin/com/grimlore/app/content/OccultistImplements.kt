package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.SpellSchool

/**
 * Occultist implement schools and representative focus powers (OA).
 * PCGen: Occultist Mental Focus / implement focus categories.
 */
object OccultistImplements {
    const val IMPLEMENT_POOL = "occultist_implement"
    const val IMPLEMENT_SELECTION = "occultist_implement_choice"
    const val FOCUS_POWER_POOL = "occultist_focus_power"
    const val FOCUS_POWER_SELECTION = "occultist_focus_power_choice"
    const val PHYSICAL_ENHANCEMENT_POOL = "occultist_physical_enhancement_ability"
    const val PHYSICAL_ENHANCEMENT_SELECTION = "occultist_physical_enhancement_ability_choice"
    const val IMPLEMENT_MASTERY_POOL = "occultist_implement_mastery"
    const val IMPLEMENT_MASTERY_SELECTION = "occultist_implement_mastery_choice"

    data class ImplementSpec(
        val key: String,
        val name: String,
        val school: SpellSchool,
        val resonantPower: String,
        val baseFocusPower: String,
    )

    val implements: List<ImplementSpec> = listOf(
        ImplementSpec("abjuration", "Abjuration", SpellSchool.ABJURATION, "Warding talisman (+resistance saves)", "Mind Barrier"),
        ImplementSpec("conjuration", "Conjuration", SpellSchool.CONJURATION, "Casting focus (conjuration CL)", "Servitor"),
        ImplementSpec("divination", "Divination", SpellSchool.DIVINATION, "Third eye (perception/initiative)", "Sudden Insight"),
        ImplementSpec("enchantment", "Enchantment", SpellSchool.ENCHANTMENT, "Glorious presence (social)", "Cloud Mind"),
        ImplementSpec("evocation", "Evocation", SpellSchool.EVOCATION, "Intense focus (evocation damage)", "Energy Ray"),
        ImplementSpec("illusion", "Illusion", SpellSchool.ILLUSION, "Distortion (concealment)", "Minor Figment"),
        ImplementSpec("necromancy", "Necromancy", SpellSchool.NECROMANCY, "Necromantic focus", "Mind Fear"),
        ImplementSpec("transmutation", "Transmutation", SpellSchool.TRANSMUTATION, "Physical enhancement (Str/Dex/Con)", "Legacy Weapon"),
    )

    fun keyFromOptionId(optionId: String): String? =
        optionId.removePrefix("occultist_implement_").takeIf { optionId.startsWith("occultist_implement_") }

    val implementOptions: List<SelectableOptionDef> = implements.map { impl ->
        SelectableOptionDef(
            id = "occultist_implement_${impl.key}",
            poolId = IMPLEMENT_POOL,
            name = "${impl.name} Implement",
            description = "School: ${impl.school.name}. Resonant: ${impl.resonantPower}. Base focus power: ${impl.baseFocusPower}.",
        )
    }

    val implementMasteryOptions: List<SelectableOptionDef> = implements.map { impl ->
        SelectableOptionDef(
            id = "occultist_mastery_${impl.key}",
            poolId = IMPLEMENT_MASTERY_POOL,
            name = "${impl.name} Implement Mastery",
            description = "Master the selected ${impl.name.lowercase()} implement school: +4 focus-power DC, treat occultist level as 4 higher for its effects and durations, and gain 4 mental focus that must remain invested in that school.",
            prerequisites = listOf(Prerequisite.HasSelection("occultist_implement_${impl.key}")),
        )
    }

    fun masteryKeyFromOptionId(optionId: String): String? =
        optionId.removePrefix("occultist_mastery_").takeIf { optionId.startsWith("occultist_mastery_") }

    val physicalEnhancementOptions: List<SelectableOptionDef> = listOf(
        SelectableOptionDef("occultist_physical_enhancement_strength", PHYSICAL_ENHANCEMENT_POOL, "Strength", "Apply Physical Enhancement to Strength when focus is invested in a transmutation implement."),
        SelectableOptionDef("occultist_physical_enhancement_dexterity", PHYSICAL_ENHANCEMENT_POOL, "Dexterity", "Apply Physical Enhancement to Dexterity when focus is invested in a transmutation implement."),
        SelectableOptionDef("occultist_physical_enhancement_constitution", PHYSICAL_ENHANCEMENT_POOL, "Constitution", "Apply Physical Enhancement to Constitution when focus is invested in a transmutation implement."),
    )

    private fun power(id: String, name: String, description: String, minLevel: Int = 1) =
        SelectableOptionDef(
            id = id,
            poolId = FOCUS_POWER_POOL,
            name = name,
            description = description,
            prerequisites = if (minLevel > 1) listOf(Prerequisite.HasClassLevel("occultist", minLevel)) else emptyList(),
        )

    val focusPowers: List<SelectableOptionDef> = listOf(
        power("occultist_power_aegis", "Aegis", "Abjuration: shield/AC ward (1 focus).", 1),
        power("occultist_power_energy_shield", "Energy Shield", "Abjuration: energy resistance (1 focus).", 3),
        power("occultist_power_globe_of_negation", "Globe of Negation", "Abjuration sphere (3 focus).", 11),
        power("occultist_power_loci_sentry", "Loci Sentry", "Abjuration alarm/ward (1 focus).", 1),
        power("occultist_power_planar_ward", "Planar Ward", "Abjuration against outsiders (2 focus).", 1),
        power("occultist_power_unraveling", "Unraveling", "Abjuration targeted dispel (1 focus).", 5),
        power("occultist_power_mind_barrier", "Mind Barrier", "Abjuration: temp hp absorb (1 focus).", 1),
        power("occultist_power_conjure_implement", "Conjure Implement", "Conjuration: summon implement (1 focus).", 1),
        power("occultist_power_flesh_mend", "Flesh Mend", "Conjuration healing (1 focus).", 3),
        power("occultist_power_mind_steed", "Mind Steed", "Conjuration mount (1 focus; +1 for flight at 9th).", 1),
        power("occultist_power_psychic_fog", "Psychic Fog", "Conjuration fog (1 focus).", 3),
        power("occultist_power_purge_corruption", "Purge Corruption", "Conjuration poison or disease removal (1 focus).", 5),
        power("occultist_power_side_step", "Side Step", "Conjuration short teleport (1 focus).", 7),
        power("occultist_power_servitor", "Servitor", "Conjuration: minor servitor (1+ focus).", 1),
        power("occultist_power_danger_sight", "Danger Sight", "Divination: insight AC/saves (1 focus).", 3),
        power("occultist_power_future_gaze", "Future Gaze", "Divination augury-like (1 focus).", 1),
        power("occultist_power_mind_eye", "Mind Eye", "Divination sensor (1 focus).", 5),
        power("occultist_power_object_seer", "Object Seer", "Divination psychometry (1 focus).", 7),
        power("occultist_power_powerful_connection", "Powerful Connection", "Divination connection enhancement (1 focus).", 1),
        power("occultist_power_watchful_eye", "Watchful Eye", "Divination surveillance (1 focus).", 1),
        power("occultist_power_sudden_insight", "Sudden Insight", "Divination: insight on one roll (1 focus).", 1),
        power("occultist_power_binding_pattern", "Binding Pattern", "Enchantment bind (1 focus).", 7),
        power("occultist_power_forced_alliance", "Forced Alliance", "Enchantment charm ally (1 focus for same type, 2 otherwise).", 5),
        power("occultist_power_inspired_assault", "Inspired Assault", "Enchantment attack bonus (1 focus).", 1),
        power("occultist_power_mental_discord", "Mental Discord", "Enchantment confusion pressure (1 focus).", 1),
        power("occultist_power_mind_slumber", "Mind Slumber", "Enchantment sleep (1 focus).", 3),
        power("occultist_power_obey", "Obey", "Enchantment command (1 focus).", 1),
        power("occultist_power_cloud_mind", "Cloud Mind", "Enchantment cloud a mind (1 focus).", 1),
        power("occultist_power_energy_blast", "Energy Blast", "Evocation area energy (2 focus).", 5),
        power("occultist_power_energy_ray", "Energy Ray", "Evocation: ranged touch energy ray (1 focus).", 1),
        power("occultist_power_energy_ward", "Energy Ward", "Evocation reactive ward (1 focus).", 7),
        power("occultist_power_light_matrix", "Light Matrix", "Evocation light control (1 focus; attack option at 5th).", 1),
        power("occultist_power_radiance", "Radiance", "Evocation bright radiance (1 focus).", 1),
        power("occultist_power_shape_mastery", "Shape Mastery", "Evocation: spend up to Int focus to exclude that many squares from an area spell.", 1),
        power("occultist_power_wall_of_power", "Wall of Power", "Evocation wall (1 focus).", 9),
        power("occultist_power_cloak_image", "Cloak Image", "Illusion disguise (1 focus).", 1),
        power("occultist_power_color_beam", "Color Beam", "Illusion color spray-like (1 focus).", 1),
        power("occultist_power_masquerade", "Masquerade", "Illusion copied appearance (1 focus; +1 to target another at 7th).", 7),
        power("occultist_power_mirage", "Mirage", "Illusion terrain (1 focus).", 5),
        power("occultist_power_shadow_beast", "Shadow Beast", "Illusion shadow creature (1 focus).", 9),
        power("occultist_power_unseen", "Unseen", "Illusion invisibility-like (1 self, 2 adjacent ally).", 3),
        power("occultist_power_minor_figment", "Minor Figment", "Illusion minor image (1 focus).", 1),
        power("occultist_power_flesh_rot", "Flesh Rot", "Necromancy damage/ability (1 focus).", 3),
        power("occultist_power_necromantic_servant", "Necromantic Servant", "Necromancy undead servant (1 focus).", 1),
        power("occultist_power_pain_wave", "Pain Wave", "Necromancy pain burst (1 focus).", 7),
        power("occultist_power_psychic_curse", "Psychic Curse", "Necromancy curse (1 focus).", 5),
        power("occultist_power_soulbound_puppet", "Soulbound Puppet", "Necromancy puppet (1 focus).", 1),
        power("occultist_power_spirit_shroud", "Spirit Shroud", "Necromancy shroud (1 focus).", 3),
        power("occultist_power_mind_fear", "Mind Fear", "Necromancy fear (1 focus).", 1),
        power("occultist_power_mind_over_gravity", "Mind Over Gravity", "Transmutation flight (1 focus).", 7),
        power("occultist_power_philosophers_touch", "Philosopher's Touch", "Transmutation temporary material property (1 focus).", 1),
        power("occultist_power_quickness", "Quickness", "Transmutation haste-like effect (1 focus).", 5),
        power("occultist_power_size_alteration", "Size Alteration", "Transmutation enlarge/reduce (1 focus).", 1),
        power("occultist_power_sudden_speed", "Sudden Speed", "Transmutation speed burst (1 focus).", 1),
        power("occultist_power_telekinetic_mastery", "Telekinetic Mastery", "Transmutation telekinesis (1 focus).", 9),
        power("occultist_power_legacy_weapon", "Legacy Weapon", "Transmutation enhance weapon (1 focus).", 1),
    )

    val basePowerIdByImplement: Map<String, String> = mapOf(
        "abjuration" to "occultist_power_mind_barrier",
        "conjuration" to "occultist_power_servitor",
        "divination" to "occultist_power_sudden_insight",
        "enchantment" to "occultist_power_cloud_mind",
        "evocation" to "occultist_power_energy_ray",
        "illusion" to "occultist_power_minor_figment",
        "necromancy" to "occultist_power_mind_fear",
        "transmutation" to "occultist_power_legacy_weapon",
    )

    private val powerIdsByImplement: Map<String, Set<String>> = mapOf(
        "abjuration" to setOf("aegis", "energy_shield", "globe_of_negation", "loci_sentry", "planar_ward", "unraveling", "mind_barrier"),
        "conjuration" to setOf("conjure_implement", "flesh_mend", "mind_steed", "psychic_fog", "purge_corruption", "side_step", "servitor"),
        "divination" to setOf("danger_sight", "future_gaze", "mind_eye", "object_seer", "powerful_connection", "watchful_eye", "sudden_insight"),
        "enchantment" to setOf("binding_pattern", "forced_alliance", "inspired_assault", "mental_discord", "mind_slumber", "obey", "cloud_mind"),
        "evocation" to setOf("energy_blast", "energy_ray", "energy_ward", "light_matrix", "radiance", "shape_mastery", "wall_of_power"),
        "illusion" to setOf("cloak_image", "color_beam", "masquerade", "mirage", "shadow_beast", "unseen", "minor_figment"),
        "necromancy" to setOf("flesh_rot", "necromantic_servant", "pain_wave", "psychic_curse", "soulbound_puppet", "spirit_shroud", "mind_fear"),
        "transmutation" to setOf("mind_over_gravity", "philosophers_touch", "quickness", "size_alteration", "sudden_speed", "telekinetic_mastery", "legacy_weapon"),
    ).mapValues { (_, suffixes) -> suffixes.mapTo(mutableSetOf()) { "occultist_power_$it" } }

    val implementByPowerId: Map<String, String> = buildMap {
        powerIdsByImplement.forEach { (implement, ids) -> ids.forEach { put(it, implement) } }
    }

    fun implementForPowerId(powerId: String): String? = implementByPowerId[powerId]

    fun basePowerIds(implementKeys: Collection<String>): Set<String> =
        implementKeys.mapNotNullTo(mutableSetOf()) { basePowerIdByImplement[it] }

    val allSelectableOptions: List<SelectableOptionDef> =
        implementOptions + implementMasteryOptions + focusPowers + physicalEnhancementOptions
}

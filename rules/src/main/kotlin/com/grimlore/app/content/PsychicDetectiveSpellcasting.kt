package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.ArchetypeDef
import com.grimlore.app.model.ArchetypeSpellcastingOverride
import com.grimlore.app.model.CasterTradition
import com.grimlore.app.model.CasterType

/** Occult Adventures pp.119-120: full Psychic Detective replacement casting contract. */
object PsychicDetectiveSpellcasting {
    const val ARCHETYPE_ID = "investigator_psychic_detective"

    private val additionalLevels = mapOf(
        "detect_chaos" to 1,
        "detect_evil" to 1,
        "detect_good" to 1,
        "detect_law" to 1,
        "find_traps" to 1,
        "calm_spirit" to 3,
        "daylight" to 3,
        "modify_memory" to 4,
        "banishment" to 6,
        "moment_of_prescience" to 6,
        "scrying_greater" to 6,
    )

    val spellLevels: Map<String, Int> = buildMap {
        PsychicSpellList.levelsBySpellId.filterValues { it <= 6 }.forEach(::put)
        OccultSpellLists.psychicSpellLevels.filterValues { it <= 6 }.forEach(::put)
        OccultBaseSpellLists.psychicLevels.filterValues { it <= 6 }.forEach(::put)
        additionalLevels.forEach(::put)
    }

    val override = ArchetypeSpellcastingOverride(
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.INT,
        casterTradition = CasterTradition.OTHER,
        spellLevels = spellLevels,
        spellsPerDayTable = SpellcastingProgressions.sixLevelSpontaneous,
        spellsKnownTable = SpellcastingProgressions.sixLevelSpellsKnown,
    )

    fun applyTo(archetype: ArchetypeDef): ArchetypeDef {
        if (archetype.id != ARCHETYPE_ID) return archetype
        val additions = archetype.addsFeaturesByLevel
            .mapValues { (_, ids) -> ids.filterNot { it == "investigator_psychic_detective_spell_casting" } }
            .filterValues { it.isNotEmpty() }
            .toMutableMap()
        additions[1] = additions[1].orEmpty() + "investigator_psychic_detective_spell_casting"
        return archetype.copy(
            removesFeaturesEverywhere = archetype.removesFeaturesEverywhere - "investigator_investigator_talent",
            removesFeaturesAtLevel = archetype.removesFeaturesAtLevel +
                (3 to (archetype.removesFeaturesAtLevel[3].orEmpty() + "investigator_investigator_talent")),
            addsFeaturesByLevel = additions,
            spellcastingOverride = override,
        )
    }
}

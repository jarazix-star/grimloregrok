package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.ArchetypeDef
import com.grimlore.app.model.ArchetypeSpellcastingOverride
import com.grimlore.app.model.CasterTradition
import com.grimlore.app.model.CasterType
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.SelectionGrant

/** Occult Adventures pp.121-122: Mindblade Magus archetype and replacement casting contract. */
object MindbladeSpellcasting {
    const val ARCHETYPE_ID = "magus_mindblade"
    const val PSYCHIC_ACCESS_POOL = "mindblade_psychic_access_spell"
    const val PSYCHIC_ACCESS_OPTION_PREFIX = "mindblade_psychic_access:"

    private val accessLevels = mapOf(4 to 2, 7 to 3, 11 to 4, 14 to 5, 19 to 6)

    val psychicAccessOptions: List<SelectableOptionDef> = PsychicSpellList.levelsBySpellId
        .filterValues { it <= 6 }
        .map { (spellId, spellLevel) ->
            SelectableOptionDef(
                id = "$PSYCHIC_ACCESS_OPTION_PREFIX$spellId",
                poolId = PSYCHIC_ACCESS_POOL,
                name = spellId.split('_').joinToString(" ") { word -> word.replaceFirstChar(Char::titlecase) },
                description = "Psychic $spellLevel spell. Psychic Access adds it to the Mindblade's Magus list at level $spellLevel.",
            )
        }

    private fun accessSelectionKey(level: Int) = "mindblade_psychic_access_$level"

    private fun accessGrant(level: Int, maxSpellLevel: Int) = SelectionGrant(
        selectionKey = accessSelectionKey(level),
        optionPoolIds = setOf(PSYCHIC_ACCESS_POOL),
        label = "Psychic Access spells",
        count = 2,
        sourceFeatureId = "magus_mindblade_psychic_access",
        allowedOptionIds = psychicAccessOptions.filter { option ->
            val spellId = option.id.removePrefix(PSYCHIC_ACCESS_OPTION_PREFIX)
            PsychicSpellList.levelsBySpellId[spellId] in 0..maxSpellLevel
        }.mapTo(linkedSetOf()) { it.id },
    )

    fun selectedPsychicAccessSpellLevels(character: com.grimlore.app.model.Character): Map<String, Int> =
        character.levels.asSequence()
            .filter { it.classId == "magus" }
            .flatMap { level ->
                level.selections.values.asSequence().flatMap { it.keys.asSequence() }
            }
            .filter { it.startsWith(PSYCHIC_ACCESS_OPTION_PREFIX) }
            .map { it.removePrefix(PSYCHIC_ACCESS_OPTION_PREFIX) }
            .distinct()
            .mapNotNull { spellId -> PsychicSpellList.levelsBySpellId[spellId]?.let { spellId to it } }
            .toMap()

    val override = ArchetypeSpellcastingOverride(
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.INT,
        casterTradition = CasterTradition.OTHER,
        spellLevels = MagusSpellList.levels,
        spellsPerDayTable = SpellcastingProgressions.sixLevelSpontaneous,
        spellsKnownTable = SpellcastingProgressions.sixLevelSpellsKnown,
    )

    val archetype = ArchetypeDef(
        id = ARCHETYPE_ID,
        classId = "magus",
        name = "Mindblade",
        description = "A mindblade blends psychic talent and martial skill, forming weapons with her mind.",
        removesFeaturesEverywhere = setOf(
            "magus_arcane_pool",
            "magus_cantrips",
            "magus_spellbook",
            "magus_spell_recall",
            "magus_knowledge_pool",
            "magus_medium_armor",
            "magus_improved_spell_combat",
            "magus_improved_spell_recall",
            "magus_heavy_armor",
            "magus_greater_spell_combat",
            "magus_greater_spell_access",
        ),
        addsFeaturesByLevel = mapOf(
            1 to listOf("magus_mindblade_spells", "magus_mindblade_psychic_pool"),
            4 to listOf("magus_mindblade_psychic_access"),
            7 to listOf("magus_mindblade_dual_weapons"),
            8 to listOf("magus_mindblade_rapid_manifest"),
            13 to listOf("magus_mindblade_dual_manifest"),
        ),
        selectionGrantsByLevel = accessLevels.mapValues { (level, maxSpellLevel) ->
            listOf(accessGrant(level, maxSpellLevel))
        },
        spellcastingOverride = override,
    )

    val features = listOf(
        ClassFeatureDef(
            id = "magus_mindblade_spells",
            name = "Mindblade Spells",
            description = "Casts magus-list spells spontaneously as psychic spells using Intelligence. " +
                "Uses the Bard spells-per-day and spells-known progressions, including 0-level knacks.",
        ),
        ClassFeatureDef(
            id = "magus_mindblade_psychic_pool",
            name = "Psychic Pool (Su)",
            description = "A psychic counterpart to arcane pool. Spend 1, 2, or 3 points as a standard action " +
                "to manifest a light, one-handed, or two-handed melee weapon; committed points return when it vanishes.",
        ),
        ClassFeatureDef(
            id = "magus_mindblade_psychic_access",
            name = "Psychic Access (Su)",
            description = "At 4th level and again at 7th, 11th, 14th, and 19th, add two Psychic-list spells " +
                "of levels the mindblade can cast to the magus spell list at the same spell level.",
        ),
        ClassFeatureDef(
            id = "magus_mindblade_dual_weapons",
            name = "Dual Weapons (Su)",
            description = "Maintain two psychic weapons or a psychic double weapon and use spell combat while " +
                "two-weapon fighting; the manifested weapons use the archetype's reduced enhancement progression.",
        ),
        ClassFeatureDef(
            id = "magus_mindblade_rapid_manifest",
            name = "Rapid Manifest (Su)",
            description = "At 8th level, manifest a psychic weapon as a swift action.",
        ),
        ClassFeatureDef(
            id = "magus_mindblade_dual_manifest",
            name = "Dual Manifest (Su)",
            description = "At 13th level, manifest two psychic weapons with the same action and use spell combat " +
                "while wielding one weapon two-handed.",
        ),
    )
}

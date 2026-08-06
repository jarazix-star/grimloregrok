package com.grimlore.app.content

import com.grimlore.app.model.Character
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.SelectionGrant

/** Occult Adventures pp. 34–36: Archmage Arcana and Divine Surge altered casting. */
object MediumSpiritCasting {
    const val ARCHMAGE_POOL = "medium_archmage_bonus_spell"
    const val HIEROPHANT_POOL = "medium_hierophant_bonus_spell"
    private const val ARCHMAGE_PREFIX = "medium_archmage_spell:"
    private const val HIEROPHANT_PREFIX = "medium_hierophant_spell:"
    const val ENERGY_FONT_POLARITY_POOL = "medium_energy_font_polarity"
    const val ENERGY_FONT_POLARITY_SELECTION = "medium_energy_font_polarity"
    const val ENERGY_FONT_POSITIVE = "medium_energy_font_positive"
    const val ENERGY_FONT_NEGATIVE = "medium_energy_font_negative"

    private val unlocks = linkedMapOf(1 to listOf(0, 1), 4 to listOf(2), 7 to listOf(3), 10 to listOf(4), 13 to listOf(5), 16 to listOf(6))

    private val arcaneLevelsBySpell: Map<String, Set<Int>> = buildMap<String, MutableSet<Int>> {
        ArcaneSpellLists.sorcererLevels.forEach { (spellId, level) -> getOrPut(spellId) { mutableSetOf() }.add(level) }
        ArcaneSpellLists.wizardLevels.forEach { (spellId, level) -> getOrPut(spellId) { mutableSetOf() }.add(level) }
    }

    val archmageOptions: List<SelectableOptionDef> = arcaneLevelsBySpell.entries
        .flatMap { (spellId, levels) -> levels.filter { it in 0..6 }.map { level -> spellOption(ARCHMAGE_PREFIX, ARCHMAGE_POOL, spellId, level, "Sorcerer/wizard") } }
        .distinctBy { it.id }

    val hierophantOptions: List<SelectableOptionDef> = ClericSpellList.levels.entries
        .filter { it.value in 0..6 }
        .map { (spellId, level) -> spellOption(HIEROPHANT_PREFIX, HIEROPHANT_POOL, spellId, level, "Cleric/oracle") }

    private val energyFontOptions = listOf(
        SelectableOptionDef(
            id = ENERGY_FONT_POSITIVE,
            poolId = ENERGY_FONT_POLARITY_POOL,
            name = "Positive Energy",
            description = "Channel positive energy and add the cure spell of every level you can cast to the Medium spell list and spells known.",
        ),
        SelectableOptionDef(
            id = ENERGY_FONT_NEGATIVE,
            poolId = ENERGY_FONT_POLARITY_POOL,
            name = "Negative Energy",
            description = "Channel negative energy and add the inflict spell of every level you can cast to the Medium spell list and spells known.",
        ),
    )

    val allOptions: List<SelectableOptionDef> = archmageOptions + hierophantOptions + energyFontOptions

    val selectionGrantsByClassLevel: Map<Int, List<SelectionGrant>> = buildMap {
        unlocks.forEach { (classLevel, spellLevels) ->
            put(classLevel, spellLevels.flatMap { spellLevel ->
                listOf(
                    grant("archmage", spellLevel, ARCHMAGE_POOL, ARCHMAGE_PREFIX, archmageOptions),
                    grant("hierophant", spellLevel, HIEROPHANT_POOL, HIEROPHANT_PREFIX, hierophantOptions),
                )
            })
        }
        put(6, listOf(
            SelectionGrant(
                selectionKey = ENERGY_FONT_POLARITY_SELECTION,
                optionPoolIds = setOf(ENERGY_FONT_POLARITY_POOL),
                label = "Energy Font polarity",
                sourceFeatureId = "medium_spirit_power",
                requiresSelectedOptionId = "medium_spirit_hierophant",
            ),
        ))
    }

    fun usesMesmeristSlots(character: Character): Boolean =
        selectedSpiritKey(character) in setOf("archmage", "hierophant")

    fun selectedBonusSpellLevels(character: Character): Map<String, Int> {
        val prefix = when (selectedSpiritKey(character)) {
            "archmage" -> ARCHMAGE_PREFIX
            "hierophant" -> HIEROPHANT_PREFIX
            else -> return emptyMap()
        }
        return character.levels.asSequence()
            .filter { it.classId == "medium" }
            .flatMap { it.selections.values.asSequence().flatMap { selections -> selections.keys.asSequence() } }
            .filter { it.startsWith(prefix) }
            .mapNotNull { optionId -> parseOption(prefix, optionId) }
            .distinctBy { it.first }
            .toMap()
    }

    fun energyFontPolarity(character: Character): String? {
        if (selectedSpiritKey(character) != "hierophant" || mediumLevel(character) < 6) return null
        return character.levels.asSequence()
            .filter { it.classId == "medium" }
            .flatMap { it.selections[ENERGY_FONT_POLARITY_SELECTION].orEmpty().keys.asSequence() }
            .firstOrNull { it == ENERGY_FONT_POSITIVE || it == ENERGY_FONT_NEGATIVE }
    }

    fun energyFontSpellLevels(character: Character): Map<String, Int> {
        val spellPrefix = when (energyFontPolarity(character)) {
            ENERGY_FONT_POSITIVE -> "cure_"
            ENERGY_FONT_NEGATIVE -> "inflict_"
            else -> return emptyMap()
        }
        val maximumSpellLevel = when (mediumLevel(character)) {
            in 16..Int.MAX_VALUE -> 6
            in 13..15 -> 5
            in 10..12 -> 4
            in 7..9 -> 3
            in 4..6 -> 2
            else -> 1
        }
        return ClericSpellList.levels
            .filter { (spellId, spellLevel) ->
                spellId.startsWith(spellPrefix) && "_wounds" in spellId && spellLevel in 1..maximumSpellLevel
            }
    }

    private fun mediumLevel(character: Character): Int = character.levels.count { it.classId == "medium" }

    private fun selectedSpiritKey(character: Character): String? = character.levels.asSequence()
        .filter { it.classId == "medium" }
        .flatMap { it.selections[MediumSpirits.SPIRIT_SELECTION].orEmpty().keys.asSequence() }
        .mapNotNull(MediumSpirits::keyFromOptionId)
        .firstOrNull()

    private fun spellOption(prefix: String, pool: String, spellId: String, spellLevel: Int, listName: String) =
        SelectableOptionDef(
            id = "$prefix$spellLevel:$spellId",
            poolId = pool,
            name = spellId.split('_').joinToString(" ") { it.replaceFirstChar(Char::titlecase) },
            description = "$listName level-$spellLevel spell; added to the Medium spell list and spells known while this spirit is channeled.",
        )

    private fun grant(
        spirit: String,
        spellLevel: Int,
        pool: String,
        prefix: String,
        options: List<SelectableOptionDef>,
    ) = SelectionGrant(
        selectionKey = "medium_${spirit}_bonus_spell_$spellLevel",
        optionPoolIds = setOf(pool),
        label = "${spirit.replaceFirstChar(Char::titlecase)} level-$spellLevel bonus spell",
        sourceFeatureId = "medium_spirit_power",
        requiresSelectedOptionId = "medium_spirit_$spirit",
        allowedOptionIds = options.filter { it.id.startsWith("$prefix$spellLevel:") }.mapTo(linkedSetOf()) { it.id },
    )

    private fun parseOption(prefix: String, optionId: String): Pair<String, Int>? {
        val parts = optionId.removePrefix(prefix).split(':', limit = 2)
        val level = parts.getOrNull(0)?.toIntOrNull() ?: return null
        val spellId = parts.getOrNull(1)?.takeIf(String::isNotBlank) ?: return null
        return spellId to level
    }
}

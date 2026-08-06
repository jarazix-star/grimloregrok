package com.grimlore.app.engine

import com.grimlore.app.content.MediumSpiritCasting
import com.grimlore.app.content.MediumSpirits
import com.grimlore.app.content.SpellcastingProgressions
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MediumSpiritCastingTest {
    private val rules by lazy { defaultRulesDatabase() }

    private fun medium(
        level: Int,
        spirit: String,
        selectionsByClassLevel: Map<Int, Map<String, Map<String, Int>>> = emptyMap(),
    ) = Character(
        id = "medium-casting-$spirit-$level",
        name = "Medium Casting Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
        levels = (1..level).map { classLevel ->
            CharacterLevel(
                level = classLevel,
                classId = "medium",
                selections = (if (classLevel == 1) {
                    mapOf(MediumSpirits.SPIRIT_SELECTION to mapOf("medium_spirit_$spirit" to 1))
                } else emptyMap()) + selectionsByClassLevel[classLevel].orEmpty(),
            )
        },
    )

    @Test
    fun `medium and mesmerist use their published spells known tables`() {
        val medium = rules.classes.getValue("medium")
        val mesmerist = rules.classes.getValue("mesmerist")
        assertEquals(mapOf(0 to 2), medium.spellsKnownTable.getValue(1))
        assertEquals(mapOf(0 to 6, 1 to 5, 2 to 4, 3 to 2), medium.spellsKnownTable.getValue(10))
        assertEquals(mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 5), medium.spellsKnownTable.getValue(20))
        assertEquals(SpellcastingProgressions.sixLevelSpellsKnown, mesmerist.spellsKnownTable)
    }

    @Test
    fun `archmage uses mesmerist slots and one selected arcane spell known per castable level`() {
        val character = medium(
            level = 10,
            spirit = "archmage",
            selectionsByClassLevel = mapOf(
                1 to mapOf(
                    "medium_archmage_bonus_spell_0" to mapOf("medium_archmage_spell:0:detect_magic" to 1),
                    "medium_archmage_bonus_spell_1" to mapOf("medium_archmage_spell:1:magic_missile" to 1),
                ),
                4 to mapOf("medium_archmage_bonus_spell_2" to mapOf("medium_archmage_spell:2:invisibility" to 1)),
                7 to mapOf("medium_archmage_bonus_spell_3" to mapOf("medium_archmage_spell:3:fireball" to 1)),
                10 to mapOf("medium_archmage_bonus_spell_4" to mapOf("medium_archmage_spell:4:dimension_door" to 1)),
            ),
        )
        assertTrue(computeSelectionViolations(character, rules).isEmpty())
        val casting = computeCharacterSheet(character, rules).spellcastingByClass.getValue("medium")

        assertEquals(mapOf(1 to 5, 2 to 4, 3 to 3, 4 to 1), casting.slotsPerDay)
        assertEquals(mapOf(0 to 6, 1 to 5, 2 to 4, 3 to 2), casting.knownSpellLimitByLevel)
        assertEquals(
            mapOf("detect_magic" to 0, "magic_missile" to 1, "invisibility" to 2, "fireball" to 3, "dimension_door" to 4),
            MediumSpiritCasting.selectedBonusSpellLevels(character),
        )
        assertTrue(casting.knownSpells.containsAll(setOf("detect_magic", "magic_missile", "invisibility", "fireball", "dimension_door")))
        assertTrue(casting.bonusKnownSpells.containsAll(setOf("detect_magic", "magic_missile", "invisibility", "fireball", "dimension_door")))
        assertEquals(4, casting.availableSpellLevels.getValue("dimension_door"))
        assertTrue(casting.knownSpellOverLimitByLevel.isEmpty())
    }

    @Test
    fun `bonus spirit spells are inactive when a different legend is channeled`() {
        val staleSelection = mapOf(
            1 to mapOf("medium_archmage_bonus_spell_1" to mapOf("medium_archmage_spell:1:magic_missile" to 1)),
        )
        val champion = medium(4, "champion", staleSelection)
        assertTrue(MediumSpiritCasting.selectedBonusSpellLevels(champion).isEmpty())
        val casting = computeCharacterSheet(champion, rules).spellcastingByClass.getValue("medium")
        assertTrue("magic_missile" !in casting.knownSpells)
        assertEquals(mapOf(1 to 1), casting.slotsPerDay)
    }

    @Test
    fun `energy font polarity grants matching spells at every castable level`() {
        val positive = medium(
            level = 10,
            spirit = "hierophant",
            selectionsByClassLevel = mapOf(
                1 to mapOf(
                    "medium_hierophant_bonus_spell_0" to mapOf("medium_hierophant_spell:0:guidance" to 1),
                    "medium_hierophant_bonus_spell_1" to mapOf("medium_hierophant_spell:1:bless" to 1),
                ),
                4 to mapOf("medium_hierophant_bonus_spell_2" to mapOf("medium_hierophant_spell:2:aid" to 1)),
                6 to mapOf(
                    MediumSpiritCasting.ENERGY_FONT_POLARITY_SELECTION to
                        mapOf(MediumSpiritCasting.ENERGY_FONT_POSITIVE to 1),
                ),
                7 to mapOf("medium_hierophant_bonus_spell_3" to mapOf("medium_hierophant_spell:3:prayer" to 1)),
                10 to mapOf("medium_hierophant_bonus_spell_4" to mapOf("medium_hierophant_spell:4:divine_power" to 1)),
            ),
        )
        val violations = computeSelectionViolations(positive, rules)
        assertTrue(violations.toString(), violations.isEmpty())
        val positiveCasting = computeCharacterSheet(positive, rules).spellcastingByClass.getValue("medium")
        val cureSpells = mapOf(
            "cure_light_wounds" to 1,
            "cure_moderate_wounds" to 2,
            "cure_serious_wounds" to 3,
            "cure_critical_wounds" to 4,
        )
        assertEquals(cureSpells, MediumSpiritCasting.energyFontSpellLevels(positive))
        assertTrue(positiveCasting.knownSpells.containsAll(cureSpells.keys))
        assertTrue(positiveCasting.bonusKnownSpells.containsAll(cureSpells.keys))
        assertEquals(4, positiveCasting.availableSpellLevels.getValue("cure_critical_wounds"))

        val negative = positive.copy(
            levels = positive.levels.map { classLevel ->
                if (classLevel.level != 6) classLevel else classLevel.copy(
                    selections = mapOf(
                        MediumSpiritCasting.ENERGY_FONT_POLARITY_SELECTION to
                            mapOf(MediumSpiritCasting.ENERGY_FONT_NEGATIVE to 1),
                    ),
                )
            },
        )
        val inflictSpells = mapOf(
            "inflict_light_wounds" to 1,
            "inflict_moderate_wounds" to 2,
            "inflict_serious_wounds" to 3,
            "inflict_critical_wounds" to 4,
        )
        assertEquals(inflictSpells, MediumSpiritCasting.energyFontSpellLevels(negative))
        assertTrue(computeCharacterSheet(negative, rules).spellcastingByClass.getValue("medium").knownSpells.containsAll(inflictSpells.keys))

        val level16Positive = medium(
            level = 16,
            spirit = "hierophant",
            selectionsByClassLevel = mapOf(
                6 to mapOf(
                    MediumSpiritCasting.ENERGY_FONT_POLARITY_SELECTION to
                        mapOf(MediumSpiritCasting.ENERGY_FONT_POSITIVE to 1),
                ),
            ),
        )
        assertEquals(
            setOf(
                "cure_light_wounds",
                "cure_moderate_wounds",
                "cure_serious_wounds",
                "cure_critical_wounds",
                "cure_light_wounds_mass",
                "cure_moderate_wounds_mass",
            ),
            MediumSpiritCasting.energyFontSpellLevels(level16Positive).keys,
        )
    }
}

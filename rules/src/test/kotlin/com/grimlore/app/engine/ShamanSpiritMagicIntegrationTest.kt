package com.grimlore.app.engine

import com.grimlore.app.content.ShamanOptions
import com.grimlore.app.content.ShamanSpiritMagic
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.SpellCastEntry
import com.grimlore.app.model.SpellcastingState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ShamanSpiritMagicIntegrationTest {
    private val rules = defaultRulesDatabase()

    private fun shaman(casts: List<SpellCastEntry> = emptyList(), archetypeId: String? = null) = Character(
        id = "spirit-magic-shaman",
        name = "Spirit Speaker",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { if (it == Ability.WIS) 18 else 10 }),
        levels = (1..5).map { level ->
            CharacterLevel(
                level = level,
                classId = "shaman",
                archetypeIds = if (level == 1 && archetypeId != null) setOf(archetypeId) else emptySet(),
                selections = when (level) {
                    1 -> mapOf(ShamanOptions.SPIRIT_SELECTION to mapOf("shaman_spirit_battle" to 1))
                    4 -> mapOf(
                        ShamanOptions.WANDERING_SPIRIT_SELECTION to
                            mapOf("shaman_wandering_spirit_flame" to 1),
                    )
                    else -> emptyMap()
                },
            )
        },
        spellcasting = mapOf("shaman" to SpellcastingState(castsToday = casts)),
    )

    @Test
    fun `primary and wandering spirit spells share one spontaneous slot at each castable level`() {
        val summary = computeCharacterSheet(shaman(), rules).spellcastingByClass.getValue("shaman")

        assertEquals(mapOf(1 to 1, 2 to 1, 3 to 1), summary.bonusSpontaneousSlotsByLevel)
        assertTrue(summary.bonusSpontaneousSpells.containsAll(setOf("enlarge_person", "fog_cloud", "magic_vestment")))
        assertTrue("burning_hands" in summary.bonusSpontaneousSpells)
        assertTrue("fireball" in summary.bonusSpontaneousSpells)
    }

    @Test
    fun `spirit magic casts consume their dedicated slot without consuming prepared slots`() {
        val before = computeCharacterSheet(shaman(), rules).spellcastingByClass.getValue("shaman")
        val after = computeCharacterSheet(
            shaman(listOf(SpellCastEntry("cast-1", "enlarge_person"))),
            rules,
        ).spellcastingByClass.getValue("shaman")

        assertEquals(1, after.bonusSpontaneousUsedByLevel[1])
        assertEquals(0, after.bonusSpontaneousRemainingByLevel[1])
        assertEquals(before.remainingSlotsByLevel, after.remainingSlotsByLevel)
        assertTrue(after.castsToday.single().legal)
    }

    @Test
    fun `a second same-level spirit cast is illegal after the shared slot is spent`() {
        val summary = computeCharacterSheet(
            shaman(
                listOf(
                    SpellCastEntry("cast-1", "enlarge_person"),
                    SpellCastEntry("cast-2", "burning_hands"),
                ),
            ),
            rules,
        ).spellcastingByClass.getValue("shaman")

        assertTrue(summary.castsToday.first().legal)
        assertFalse(summary.castsToday.last().legal)
        assertEquals(0, summary.bonusSpontaneousRemainingByLevel[1])
    }

    @Test
    fun `archetypes that replace spirit magic do not retain its slots or spells`() {
        val summary = computeCharacterSheet(shaman(archetypeId = "shaman_jiuweihu_kitsune"), rules)
            .spellcastingByClass.getValue("shaman")

        assertTrue(summary.bonusSpontaneousSlotsByLevel.isEmpty())
        assertTrue(summary.bonusSpontaneousSpells.isEmpty())
    }

    @Test
    fun `every core spirit has a complete nine-level declared list`() {
        assertEquals(10, ShamanSpiritMagic.spellsBySpirit.size)
        assertTrue(ShamanSpiritMagic.spellsBySpirit.values.all { it.keys == (1..9).toSet() })
        val missingDefinitions = ShamanSpiritMagic.spellsBySpirit.values
            .flatMap { it.values }
            .filterNot(rules.spells::containsKey)
            .toSet()
        assertTrue("Missing underlying spirit-magic spells: $missingDefinitions", missingDefinitions.isEmpty())
    }
}

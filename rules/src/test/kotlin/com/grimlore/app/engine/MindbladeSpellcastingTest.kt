package com.grimlore.app.engine

import com.grimlore.app.content.MindbladeSpellcasting
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.CasterType
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.PreparedSpellEntry
import com.grimlore.app.model.SpellPreparationSource
import com.grimlore.app.model.SpellcastingState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MindbladeSpellcastingTest {
    private val rules = defaultRulesDatabase()

    private fun magus(mindblade: Boolean): Character = Character(
        id = if (mindblade) "mindblade" else "magus",
        name = "Mindblade Audit",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { if (it == Ability.INT) 18 else 12 }),
        levels = (1..20).map { level ->
            CharacterLevel(
                level = level,
                classId = "magus",
                archetypeIds = if (mindblade && level == 1) setOf(MindbladeSpellcasting.ARCHETYPE_ID) else emptySet(),
            )
        },
        spellcasting = mapOf(
            "magus" to if (mindblade) {
                SpellcastingState(knownSpells = setOf("acid_splash", "disintegrate"))
            } else {
                SpellcastingState(
                    spellbook = setOf("acid_splash", "disintegrate"),
                    preparedSpells = listOf(PreparedSpellEntry("prepared-disintegrate", "disintegrate")),
                )
            },
        ),
    )

    @Test
    fun `Mindblade uses Intelligence psychic spontaneous Bard progression on the Magus list`() {
        val sheet = computeCharacterSheet(magus(true), rules)
        val casting = sheet.spellcastingByClass.getValue("magus")

        assertEquals(CasterType.SPONTANEOUS, casting.casterType)
        assertEquals(SpellPreparationSource.SPELLS_KNOWN, casting.preparationSource)
        assertEquals(Ability.INT, casting.castingAbility)
        assertFalse(0 in casting.slotsPerDay)
        assertEquals(6, casting.knownSpellLimitByLevel.getValue(0))
        assertEquals(5, casting.slotsPerDay.getValue(6))
        assertEquals(5, casting.knownSpellLimitByLevel.getValue(6))
        assertEquals(6, casting.availableSpellLevels.getValue("disintegrate"))

        val disintegrate = sheet.spellResolutions.single { it.spellId == "disintegrate" }
        assertEquals(6, disintegrate.spellLevel)
        assertEquals(20, disintegrate.saveDc)
    }

    @Test
    fun `ordinary Magus remains a prepared arcane spellbook caster`() {
        val casting = computeCharacterSheet(magus(false), rules).spellcastingByClass.getValue("magus")

        assertEquals(CasterType.PREPARED, casting.casterType)
        assertEquals(SpellPreparationSource.SPELLBOOK, casting.preparationSource)
        assertTrue(casting.knownSpellLimitByLevel.isEmpty())
    }

    @Test
    fun `Mindblade replacement features suppress the published Magus features they replace`() {
        val features = computeCharacterSheet(magus(true), rules).classFeatures.toSet()

        assertTrue("magus_mindblade_spells" in features)
        assertTrue("magus_mindblade_dual_manifest" in features)
        assertFalse("magus_arcane_pool" in features)
        assertFalse("magus_spellbook" in features)
        assertFalse("magus_medium_armor" in features)
        assertFalse("magus_heavy_armor" in features)
        assertFalse("magus_greater_spell_access" in features)
    }

    @Test
    fun `Psychic Access grants two level-legal spell choices at each published level`() {
        val archetype = rules.archetypes.getValue(MindbladeSpellcasting.ARCHETYPE_ID)
        assertTrue(MindbladeSpellcasting.psychicAccessOptions.all { option ->
            option.id.removePrefix(MindbladeSpellcasting.PSYCHIC_ACCESS_OPTION_PREFIX) in rules.spells
        })
        assertEquals(setOf(4, 7, 11, 14, 19), archetype.selectionGrantsByLevel.keys)
        archetype.selectionGrantsByLevel.forEach { (classLevel, grants) ->
            val grant = grants.single()
            assertEquals(2, grant.count)
            val expectedMaximum = mapOf(4 to 2, 7 to 3, 11 to 4, 14 to 5, 19 to 6).getValue(classLevel)
            assertTrue(grant.allowedOptionIds.isNotEmpty())
            assertTrue(grant.allowedOptionIds.all { optionId ->
                val spellId = optionId.removePrefix(MindbladeSpellcasting.PSYCHIC_ACCESS_OPTION_PREFIX)
                com.grimlore.app.content.PsychicSpellList.levelsBySpellId.getValue(spellId) <= expectedMaximum
            })
        }
    }

    @Test
    fun `selected Psychic Access spell joins the Mindblade list at its Psychic level`() {
        val base = magus(true)
        val optionId = "${MindbladeSpellcasting.PSYCHIC_ACCESS_OPTION_PREFIX}mind_thrust_i"
        val selected = base.copy(
            levels = base.levels.map { level ->
                if (level.level == 4) level.copy(
                    selections = mapOf("mindblade_psychic_access_4" to mapOf(optionId to 1)),
                ) else level
            },
            spellcasting = base.spellcasting + ("magus" to base.spellcasting.getValue("magus").copy(
                knownSpells = base.spellcasting.getValue("magus").knownSpells + "mind_thrust_i",
            )),
        )

        val sheet = computeCharacterSheet(selected, rules)
        assertEquals(1, sheet.spellcastingByClass.getValue("magus").availableSpellLevels.getValue("mind_thrust_i"))
        assertEquals(1, sheet.spellResolutions.single { it.spellId == "mind_thrust_i" }.spellLevel)
    }

    @Test
    fun `Psychic Access rejects spells above the grant's castable level`() {
        val base = magus(true).copy(levels = magus(true).levels.take(4))
        val illegalOption = "${MindbladeSpellcasting.PSYCHIC_ACCESS_OPTION_PREFIX}ego_whip_i"
        val illegal = base.copy(levels = base.levels.map { level ->
            if (level.level == 4) level.copy(
                selections = mapOf("mindblade_psychic_access_4" to mapOf(illegalOption to 1)),
            ) else level
        })

        assertTrue(computeSelectionViolations(illegal, rules).any { it.optionId == illegalOption })
    }
}

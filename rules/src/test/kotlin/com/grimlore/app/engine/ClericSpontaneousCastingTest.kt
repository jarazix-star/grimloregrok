package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.ClericSpontaneousMode
import com.grimlore.app.model.PreparedSpellEntry
import com.grimlore.app.model.PatronDeity
import com.grimlore.app.model.SpellCastEntry
import com.grimlore.app.model.SpellcastingState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ClericSpontaneousCastingTest {
    private val rules = defaultRulesDatabase()

    private fun cleric(
        level: Int,
        alignment: Alignment,
        state: SpellcastingState = SpellcastingState(),
        domains: Set<String> = emptySet(),
        deityAlignment: Alignment? = null,
    ) = Character(
        id = "cleric-spontaneous-test",
        name = "Cleric Spontaneous Test",
        alignment = alignment,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { if (it == Ability.WIS) 18 else 10 }),
        levels = (1..level).map { classLevel ->
            CharacterLevel(
                level = classLevel,
                classId = "cleric",
                selections = if (classLevel == 1 && domains.isNotEmpty()) {
                    mapOf("cleric_domain" to domains.associateWith { 1 })
                } else emptyMap(),
            )
        },
        spellcasting = mapOf("cleric" to state),
        patronDeity = deityAlignment?.let { PatronDeity(name = "Test Deity", alignment = it) },
    )

    @Test
    fun `alignment forces cure or inflict while neutral clerics retain their choice`() {
        val good = computeCharacterSheet(cleric(1, Alignment.LAWFUL_GOOD), rules).spellcastingByClass.getValue("cleric")
        val evil = computeCharacterSheet(cleric(1, Alignment.CHAOTIC_EVIL), rules).spellcastingByClass.getValue("cleric")
        val unchosen = computeCharacterSheet(cleric(1, Alignment.TRUE_NEUTRAL), rules).spellcastingByClass.getValue("cleric")
        val chosen = computeCharacterSheet(
            cleric(1, Alignment.TRUE_NEUTRAL, SpellcastingState(clericSpontaneousMode = ClericSpontaneousMode.INFLICT)),
            rules,
        ).spellcastingByClass.getValue("cleric")

        assertEquals(ClericSpontaneousMode.CURE, good.clericSpontaneousMode)
        assertTrue("cure_light_wounds" in good.clericSpontaneousSpells)
        assertEquals(ClericSpontaneousMode.INFLICT, evil.clericSpontaneousMode)
        assertTrue("inflict_light_wounds" in evil.clericSpontaneousSpells)
        assertNull(unchosen.clericSpontaneousMode)
        assertTrue(unchosen.clericSpontaneousSpells.isEmpty())
        assertEquals(ClericSpontaneousMode.INFLICT, chosen.clericSpontaneousMode)
    }

    @Test
    fun `neutral clerics follow a non-neutral deity spontaneous conversion`() {
        val attemptedInflict = SpellcastingState(clericSpontaneousMode = ClericSpontaneousMode.INFLICT)
        val attemptedCure = SpellcastingState(clericSpontaneousMode = ClericSpontaneousMode.CURE)

        val goodDeity = computeCharacterSheet(
            cleric(1, Alignment.TRUE_NEUTRAL, attemptedInflict, deityAlignment = Alignment.NEUTRAL_GOOD),
            rules,
        ).spellcastingByClass.getValue("cleric")
        val evilDeity = computeCharacterSheet(
            cleric(1, Alignment.LAWFUL_NEUTRAL, attemptedCure, deityAlignment = Alignment.LAWFUL_EVIL),
            rules,
        ).spellcastingByClass.getValue("cleric")
        val neutralDeity = computeCharacterSheet(
            cleric(1, Alignment.CHAOTIC_NEUTRAL, attemptedInflict, deityAlignment = Alignment.TRUE_NEUTRAL),
            rules,
        ).spellcastingByClass.getValue("cleric")

        assertEquals(ClericSpontaneousMode.CURE, goodDeity.clericSpontaneousMode)
        assertTrue("cure_light_wounds" in goodDeity.clericSpontaneousSpells)
        assertEquals(ClericSpontaneousMode.INFLICT, evilDeity.clericSpontaneousMode)
        assertTrue("inflict_light_wounds" in evilDeity.clericSpontaneousSpells)
        assertEquals(ClericSpontaneousMode.INFLICT, neutralDeity.clericSpontaneousMode)
    }

    @Test
    fun `conversion spends its actual prepared source and resolves the cure spell`() {
        val state = SpellcastingState(
            preparedSpells = listOf(PreparedSpellEntry("source", "cure_serious_wounds", expended = true)),
            castsToday = listOf(
                SpellCastEntry(
                    id = "conversion",
                    spellId = "cure_light_wounds",
                    convertedFromPreparedEntryId = "source",
                    slotLevelOverride = 3,
                ),
            ),
        )
        val sheet = computeCharacterSheet(cleric(5, Alignment.NEUTRAL_GOOD, state), rules)
        val casting = sheet.spellcastingByClass.getValue("cleric")
        val cast = casting.castsToday.single()

        assertTrue(cast.legal)
        assertEquals(1, cast.baseSpellLevel)
        assertEquals(3, cast.slotLevel)
        assertEquals(1, casting.usedSlotsByLevel.getValue(3))
        assertTrue(sheet.spellResolutions.any { it.classId == "cleric" && it.spellId == "cure_light_wounds" })
    }

    @Test
    fun `domain preparations wrong families duplicate sources and undersized sources are rejected`() {
        fun cast(source: PreparedSpellEntry, spellId: String, slotLevel: Int, duplicate: Boolean = false): List<Boolean> {
            val entries = buildList {
                add(SpellCastEntry("one", spellId, convertedFromPreparedEntryId = source.id, slotLevelOverride = slotLevel))
                if (duplicate) add(SpellCastEntry("two", spellId, convertedFromPreparedEntryId = source.id, slotLevelOverride = slotLevel))
            }
            val state = SpellcastingState(preparedSpells = listOf(source), castsToday = entries)
            return computeCharacterSheet(
                cleric(5, Alignment.NEUTRAL_GOOD, state, domains = setOf("domain_healing")), rules,
            ).spellcastingByClass.getValue("cleric").castsToday.map { it.legal }
        }

        assertFalse(cast(PreparedSpellEntry("domain", "cure_serious_wounds", expended = true, domainSlot = true), "cure_light_wounds", 3).single())
        assertFalse(cast(PreparedSpellEntry("wrong", "cure_serious_wounds", expended = true), "inflict_light_wounds", 3).single())
        assertFalse(cast(PreparedSpellEntry("small", "cure_light_wounds", expended = true), "cure_moderate_wounds", 1).single())
        assertEquals(listOf(true, false), cast(PreparedSpellEntry("repeat", "cure_serious_wounds", expended = true), "cure_light_wounds", 3, duplicate = true))
    }

    @Test
    fun `cleric domain slot is separate from general preparations`() {
        val state = SpellcastingState(
            preparedSpells = listOf(
                PreparedSpellEntry("general-one", "bless"),
                PreparedSpellEntry("general-two", "divine_favor"),
                PreparedSpellEntry("domain", "cure_light_wounds", domainSlot = true),
                PreparedSpellEntry("general-overflow", "shield_of_faith"),
            ),
        )
        val prepared = computeCharacterSheet(
            cleric(1, Alignment.NEUTRAL_GOOD, state, domains = setOf("domain_healing")), rules,
        ).spellcastingByClass.getValue("cleric").preparedSpells.associateBy { it.entry.id }

        assertTrue(prepared.getValue("general-one").legal)
        assertTrue(prepared.getValue("general-two").legal)
        assertTrue(prepared.getValue("domain").legal)
        assertFalse(prepared.getValue("general-overflow").legal)
    }

    @Test
    fun `domain-only spells use the selected domains granted level`() {
        val state = SpellcastingState(
            preparedSpells = listOf(PreparedSpellEntry("fire-domain", "fireball", domainSlot = true)),
        )
        val sheet = computeCharacterSheet(
            cleric(5, Alignment.NEUTRAL_GOOD, state, domains = setOf("domain_fire")), rules,
        )
        val prepared = sheet.spellcastingByClass.getValue("cleric").preparedSpells.single()

        assertTrue(prepared.legal)
        assertEquals(3, prepared.baseSpellLevel)
        assertTrue(sheet.spellResolutions.any { it.classId == "cleric" && it.spellId == "fireball" && it.spellLevel == 3 })
    }
}

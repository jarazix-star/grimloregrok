package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.FeatType
import com.grimlore.app.model.MetamagicApplication
import com.grimlore.app.model.PreparedSpellEntry
import com.grimlore.app.model.SpellCastEntry
import com.grimlore.app.model.SpellPreparationSource
import com.grimlore.app.model.SpellcastingState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlinx.serialization.json.Json

class SpellcastingEngineTest {
    private val rules = defaultRulesDatabase()

    private fun caster(
        classId: String,
        levels: Int,
        castingAbility: Ability,
        score: Int = 18,
        state: SpellcastingState = SpellcastingState(),
        featIds: Set<String> = emptySet(),
    ): Character {
        val characterLevels = (1..levels).map { level ->
            CharacterLevel(
                level = level,
                classId = classId,
                featChoices = if (level == 1) featIds.map { FeatChoice(FeatSlotType.REGULAR, it) } else emptyList(),
            )
        }
        return Character(
            id = "caster-test",
            name = "Caster Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { if (it == castingAbility) score else 10 }),
            levels = characterLevels,
            spellcasting = mapOf(classId to state),
        )
    }

    @Test
    fun `bonus spell formula supports multiple bonus slots`() {
        assertEquals(0, bonusSpellsForAbility(8, 0))
        assertEquals(2, bonusSpellsForAbility(5, 1))
        assertEquals(1, bonusSpellsForAbility(5, 2))
        assertEquals(0, bonusSpellsForAbility(1, 2))
    }

    @Test
    fun `wizard spellbook preparation DC and expenditure are tracked`() {
        val state = SpellcastingState(
            spellbook = setOf("magic_missile"),
            preparedSpells = listOf(
                PreparedSpellEntry("one", "magic_missile", expended = true),
                PreparedSpellEntry("two", "magic_missile"),
                PreparedSpellEntry("three", "magic_missile"),
            ),
        )
        val summary = computeCharacterSheet(caster("wizard", 1, Ability.INT, state = state), rules)
            .spellcastingByClass.getValue("wizard")

        assertEquals(SpellPreparationSource.SPELLBOOK, summary.preparationSource)
        assertEquals(2, summary.slotsPerDay.getValue(1))
        assertEquals(15, summary.saveDcBySpellLevel.getValue(1))
        assertEquals(1, summary.usedSlotsByLevel.getValue(1))
        assertEquals(1, summary.remainingSlotsByLevel.getValue(1))
        assertTrue(summary.preparedSpells[0].legal)
        assertTrue(summary.preparedSpells[1].legal)
        assertFalse(summary.preparedSpells[2].legal)
    }

    @Test
    fun `spell absent from a wizard spellbook cannot be prepared`() {
        val state = SpellcastingState(preparedSpells = listOf(PreparedSpellEntry("one", "magic_missile")))
        val prepared = computeCharacterSheet(caster("wizard", 1, Ability.INT, state = state), rules)
            .spellcastingByClass.getValue("wizard").preparedSpells.single()
        assertFalse(prepared.legal)
    }

    @Test
    fun `spontaneous casts consume slots and reject overcasting while cantrips remain at will`() {
        val casts = (1..5).map { SpellCastEntry("cast-$it", "magic_missile") } +
            (1..3).map { SpellCastEntry("cantrip-$it", "detect_magic") }
        val state = SpellcastingState(
            knownSpells = setOf("magic_missile", "detect_magic"),
            castsToday = casts,
        )
        val summary = computeCharacterSheet(caster("sorcerer", 1, Ability.CHA, state = state), rules)
            .spellcastingByClass.getValue("sorcerer")

        assertEquals(4, summary.slotsPerDay.getValue(1))
        assertEquals(5, summary.usedSlotsByLevel.getValue(1))
        assertEquals(0, summary.remainingSlotsByLevel.getValue(1))
        assertTrue(summary.castsToday.take(4).all { it.legal })
        assertFalse(summary.castsToday[4].legal)
        assertTrue(summary.castsToday.takeLast(3).all { it.legal })
    }

    @Test
    fun `arcanist prepares a limited spellbook suite then spends slots spontaneously`() {
        val state = SpellcastingState(
            spellbook = setOf("magic_missile"),
            preparedSpells = listOf(
                PreparedSpellEntry("one", "magic_missile"),
                PreparedSpellEntry("two", "magic_missile"),
                PreparedSpellEntry("three", "magic_missile"),
            ),
            castsToday = (1..4).map { SpellCastEntry("cast-$it", "magic_missile") },
        )
        val summary = computeCharacterSheet(caster("arcanist", 1, Ability.INT, state = state), rules)
            .spellcastingByClass.getValue("arcanist")

        assertEquals(Ability.INT, summary.castingAbility)
        assertEquals(15, summary.saveDcBySpellLevel.getValue(1))
        assertEquals(SpellPreparationSource.SPELLBOOK, summary.preparationSource)
        assertEquals(2, summary.preparationLimitByLevel.getValue(1))
        assertEquals(3, summary.slotsPerDay.getValue(1))
        assertTrue(summary.preparedSpells.take(2).all { it.legal })
        assertFalse(summary.preparedSpells[2].legal)
        assertTrue(summary.castsToday.take(3).all { it.legal })
        assertFalse(summary.castsToday[3].legal)
        assertEquals(0, summary.remainingSlotsByLevel.getValue(1))
    }

    @Test
    fun `arcanist uses Intelligence and the complete published spells per day table`() {
        val arcanist = rules.classes.getValue("arcanist")
        val expected = mapOf(
            1 to mapOf(1 to 2),
            2 to mapOf(1 to 3),
            3 to mapOf(1 to 4),
            4 to mapOf(1 to 4, 2 to 2),
            5 to mapOf(1 to 4, 2 to 3),
            6 to mapOf(1 to 4, 2 to 4, 3 to 2),
            7 to mapOf(1 to 4, 2 to 4, 3 to 3),
            8 to mapOf(1 to 4, 2 to 4, 3 to 4, 4 to 2),
            9 to mapOf(1 to 4, 2 to 4, 3 to 4, 4 to 3),
            10 to mapOf(1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 2),
            11 to mapOf(1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 3),
            12 to mapOf(1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 2),
            13 to mapOf(1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 3),
            14 to mapOf(1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 4, 7 to 2),
            15 to mapOf(1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 4, 7 to 3),
            16 to mapOf(1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 4, 7 to 4, 8 to 2),
            17 to mapOf(1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 4, 7 to 4, 8 to 3),
            18 to mapOf(1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 4, 7 to 4, 8 to 4, 9 to 2),
            19 to mapOf(1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 4, 7 to 4, 8 to 4, 9 to 3),
            20 to mapOf(1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 4, 7 to 4, 8 to 4, 9 to 4),
        )

        assertEquals(Ability.INT, arcanist.spellcastingAbility)
        assertTrue(arcanist.spellsPerDayTable.values.all { it[0] == 0 })
        assertEquals(expected, arcanist.spellsPerDayTable.mapValues { (_, slots) -> slots - 0 })
    }

    @Test
    fun `scraper damaged caster tables and casting modes are normalized`() {
        assertEquals(1, rules.classes.getValue("oracle").spellsPerDayTable.getValue(1).keys.max())
        assertEquals(1, rules.classes.getValue("witch").spellsPerDayTable.getValue(1).keys.max())
        assertEquals(com.grimlore.app.model.CasterType.PREPARED, rules.classes.getValue("shaman").casterType)
        assertEquals(1, rules.classes.getValue("warpriest").spellsPerDayTable.getValue(1).keys.max())
        assertEquals(Ability.INT, rules.classes.getValue("psychic").spellcastingAbility)
    }

    @Test
    fun `metamagic raises slot level while only heighten raises save DC`() {
        val state = SpellcastingState(
            spellbook = setOf("magic_missile"),
            preparedSpells = listOf(
                PreparedSpellEntry("empowered", "magic_missile", listOf(MetamagicApplication("empower_spell"))),
                PreparedSpellEntry(
                    "heightened",
                    "magic_missile",
                    listOf(MetamagicApplication("heighten_spell", 3), MetamagicApplication("empower_spell")),
                ),
            ),
        )
        val summary = computeCharacterSheet(
            caster("wizard", 9, Ability.INT, state = state, featIds = setOf("empower_spell", "heighten_spell")),
            rules,
        ).spellcastingByClass.getValue("wizard")

        assertEquals(3, summary.preparedSpells[0].slotLevel)
        assertEquals(1, summary.preparedSpells[0].effectiveSpellLevel)
        assertEquals(15, summary.preparedSpells[0].saveDc)
        assertEquals(5, summary.preparedSpells[1].slotLevel)
        assertEquals(3, summary.preparedSpells[1].effectiveSpellLevel)
        assertEquals(17, summary.preparedSpells[1].saveDc)
        assertTrue(summary.preparedSpells.all { it.legal })
    }

    @Test
    fun `unowned metamagic feat and impossible slot are illegal`() {
        val state = SpellcastingState(
            knownSpells = setOf("magic_missile"),
            castsToday = listOf(SpellCastEntry("quick", "magic_missile", listOf(MetamagicApplication("quicken_spell")))),
        )
        val cast = computeCharacterSheet(caster("sorcerer", 1, Ability.CHA, state = state), rules)
            .spellcastingByClass.getValue("sorcerer").castsToday.single()
        assertFalse(cast.legal)
    }

    @Test
    fun `caster level and DC adjustments apply per class`() {
        val state = SpellcastingState(casterLevelAdjustment = 2, spellDcAdjustment = 1)
        val summary = computeCharacterSheet(caster("wizard", 3, Ability.INT, state = state), rules)
            .spellcastingByClass.getValue("wizard")
        assertEquals(5, summary.casterLevel)
        assertEquals(16, summary.saveDcBySpellLevel.getValue(1))
    }

    @Test
    fun `casting ledger survives JSON round trip and old saves default safely`() {
        val state = SpellcastingState(
            knownSpells = setOf("magic_missile"),
            preparedSpells = listOf(PreparedSpellEntry("source", "magic_missile", expended = true, domainSlot = true)),
            castsToday = listOf(
                SpellCastEntry(
                    "cast", "magic_missile",
                    convertedFromPreparedEntryId = "source",
                    slotLevelOverride = 2,
                ),
            ),
            casterLevelAdjustment = 1,
            clericSpontaneousMode = com.grimlore.app.model.ClericSpontaneousMode.CURE,
        )
        val original = caster("sorcerer", 1, Ability.CHA, state = state)
        val json = Json { prettyPrint = true; ignoreUnknownKeys = true }
        val restored = json.decodeFromString(Character.serializer(), json.encodeToString(Character.serializer(), original))
        assertEquals(original.spellcasting, restored.spellcasting)

        val legacy = json.decodeFromString(
            Character.serializer(),
            """{"id":"legacy","name":"Legacy","alignment":"TRUE_NEUTRAL","raceId":"human","baseAbilityScores":{"values":{"STR":10,"DEX":10,"CON":10,"INT":10,"WIS":10,"CHA":10}}}""",
        )
        assertTrue(legacy.spellcasting.isEmpty())
    }

    @Test
    fun `imported metamagic with explicit level increase is structured`() {
        val structured = rules.feats.values.count { FeatType.METAMAGIC in it.types && it.metamagicLevelAdjustment != null }
        assertTrue(structured >= 50)
        assertEquals(1, rules.feats.getValue("metamagic_aquatic_spell_metamagic").metamagicLevelAdjustment)
    }

    @Test
    fun `base class casting tables never grant impossibly high spell levels`() {
        val impossible = rules.classes.values.filter { !it.isPrestigeClass }.flatMap { classDef ->
            classDef.spellsPerDayTable.flatMap { (classLevel, slots) ->
                slots.keys.filter { spellLevel -> spellLevel > (classLevel + 1) / 2 }
                    .map { spellLevel -> "${classDef.id} $classLevel->$spellLevel" }
            }
        }
        assertTrue("Impossible spell progression: ${impossible.joinToString()}", impossible.isEmpty())
    }
}

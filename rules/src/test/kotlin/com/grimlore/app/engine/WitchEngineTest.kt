package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.content.WitchHexes
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.StatTarget
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Witch L3 package: hex DC, patron catalog, patron spells at even levels, cauldron/nails.
 * Sources: APG witch class + 12 original patrons (AoN/APG pp. 70–71).
 */
class WitchEngineTest {

    private fun witch(
        levels: Int,
        selectionsAt1: Map<String, Map<String, Int>> = emptyMap(),
        intScore: Int = 16,
    ): Character = Character(
        id = "witch-test",
        name = "Witch",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            Ability.entries.associateWith { if (it == Ability.INT) intScore else 10 },
        ),
        levels = (1..levels).map { lvl ->
            CharacterLevel(
                level = lvl,
                classId = "witch",
                selections = if (lvl == 1) selectionsAt1 else emptyMap(),
            )
        },
    )

    @Test
    fun `hex save DC is 10 plus half level plus Int`() {
        assertEquals(0, WitchEngine.hexSaveDc(0, 3))
        // Level 5, Int +3 → 10 + 2 + 3 = 15
        assertEquals(15, WitchEngine.hexSaveDc(5, 3))
        // Level 1, Int +4 → 10 + 0 + 4 = 14
        assertEquals(14, WitchEngine.hexSaveDc(1, 4))
    }

    @Test
    fun `evil eye and ward scale at 8th and 16th`() {
        assertEquals(2, WitchEngine.evilEyePenalty(1))
        assertEquals(2, WitchEngine.evilEyePenalty(7))
        assertEquals(4, WitchEngine.evilEyePenalty(8))
        assertEquals(2, WitchEngine.wardBonus(1))
        assertEquals(3, WitchEngine.wardBonus(8))
        assertEquals(4, WitchEngine.wardBonus(16))
    }

    @Test
    fun `catalog has twelve APG patrons and thirty three hex options`() {
        val rules = defaultRulesDatabase()
        val patrons = rules.selectableOptions.values.count { it.poolId == "witch_patron" }
        val hexes = WitchHexes.all.count { it.poolId == "witch_hex" }
        val major = WitchHexes.all.count { it.poolId == "witch_major_hex" }
        val grand = WitchHexes.all.count { it.poolId == "witch_grand_hex" }
        assertEquals(12, patrons)
        assertEquals(16, hexes)
        assertEquals(12, major)
        assertEquals(5, grand)
        assertTrue(rules.selectableOptions.containsKey("witch_patron_agility"))
        assertTrue(rules.classes.getValue("witch").selectionGrantsByLevel[1].orEmpty()
            .any { it.selectionKey == "witch_patron_pick" })
    }

    @Test
    fun `patron spells unlock at even levels like oracle mystery spells`() {
        val rules = defaultRulesDatabase()
        val character = witch(
            4,
            selectionsAt1 = mapOf(
                "witch_patron_pick" to mapOf("witch_patron_agility" to 1),
                "witch_hex_pick" to mapOf("witch_hex_cackle" to 1),
            ),
        )
        val sheet = computeCharacterSheet(character, rules)
        // Level 4 → 2 patron ordinals: jump, cats_grace
        assertTrue("jump" in sheet.spellsKnownOrPrepared || sheet.spellcastingByClass["witch"] != null)
        val known = sheet.spellcastingByClass["witch"]?.knownSpells.orEmpty()
        // Patron spells are granted into the familiar-backed known set for prepared casters.
        assertTrue(
            "expected jump and cats_grace among known/prepared; got $known",
            "jump" in known && "cats_grace" in known,
        )
        // More robust: recompute via sheet field
        assertEquals("witch_patron_agility", sheet.witchPatronId)
        // Cha not used; Int 16 → +3; level 4 → 10 + 2 + 3 = 15
        assertEquals(15, sheet.witchHexSaveDc)
    }

    @Test
    fun `cauldron grants craft insight and nails grant claws`() {
        val character = witch(
            5,
            selectionsAt1 = mapOf(
                "witch_hex_pick" to mapOf(
                    "witch_hex_cauldron" to 1,
                    // only one pick at 1st — use multi-level hex picks via level list below
                ),
            ),
        )
        // Build with cauldron at 1 and nails at 2
        val multi = Character(
            id = "witch-hexes",
            name = "Witch",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(
                CharacterLevel(
                    1, "witch",
                    selections = mapOf("witch_hex_pick" to mapOf("witch_hex_cauldron" to 1)),
                ),
                CharacterLevel(
                    2, "witch",
                    selections = mapOf("witch_hex_pick" to mapOf("witch_hex_nails" to 1)),
                ),
                CharacterLevel(3, "witch"),
                CharacterLevel(4, "witch"),
                CharacterLevel(5, "witch"),
            ),
        )
        val mods = WitchEngine.resolveModifiers(
            multi,
            setOf("witch_hex_cauldron", "witch_hex_nails"),
        )
        assertTrue(mods.any {
            it.target == StatTarget.SKILL && it.skillId == "craft" && it.amount == 4 &&
                it.bonusType == BonusType.INSIGHT
        })
        val nails = WitchEngine.nailsNaturalAttacks(5, setOf("witch_hex_nails"))
        assertEquals(1, nails.size)
        assertEquals(2, nails.single().count)
        assertTrue(nails.single().notes.contains("magic"))

        val sheet = computeCharacterSheet(multi, defaultRulesDatabase())
        assertTrue(sheet.naturalAttacks.any { it.name.contains("Nails", ignoreCase = true) })
        assertTrue(sheet.classOptionActions.any { it.id == "witch_hex_cauldron" || it.name == "Cauldron" })
    }

    @Test
    fun `flight resource pools appear from 3rd and 5th`() {
        val character = witch(
            5,
            selectionsAt1 = mapOf(
                "witch_hex_pick" to mapOf("witch_hex_flight" to 1),
            ),
        )
        val pools = WitchEngine.resourcePools(character, setOf("witch_hex_flight"))
            .associateBy { it.id }
        assertEquals(1, pools.getValue("witch_hex_levitate").maximum)
        assertEquals(5, pools.getValue("witch_hex_fly").maximum)
    }

    @Test
    fun `common hex action text exposes exact APG duration and tier scaling`() {
        val selected = setOf(
            "witch_hex_evil_eye", "witch_hex_fortune", "witch_hex_misfortune",
            "witch_hex_charm", "witch_hex_tongues", "witch_hex_cauldron",
        )
        val actions = WitchEngine.classActions(witch(16), selected, intMod = 4).associateBy { it.id }

        assertTrue("for 7 rounds" in actions.getValue("witch_hex_evil_eye").effect)
        assertTrue("for 3 rounds" in actions.getValue("witch_hex_fortune").effect)
        assertTrue("for 3 rounds" in actions.getValue("witch_hex_misfortune").effect)
        assertTrue("2 step(s)" in actions.getValue("witch_hex_charm").effect)
        assertTrue("Understand any spoken language" in actions.getValue("witch_hex_tongues").effect)
        assertTrue("also speak any language" in actions.getValue("witch_hex_tongues").effect)
        assertFalse("9th" in actions.getValue("witch_hex_tongues").effect)
        assertTrue("+4 insight" in actions.getValue("witch_hex_cauldron").effect)

        assertEquals(1, WitchEngine.fortuneMisfortuneRounds(7))
        assertEquals(2, WitchEngine.fortuneMisfortuneRounds(8))
        assertEquals(3, WitchEngine.fortuneMisfortuneRounds(16))
    }
}

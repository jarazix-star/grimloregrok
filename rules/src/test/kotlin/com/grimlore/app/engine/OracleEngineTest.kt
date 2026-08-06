package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.content.OracleOptions
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.ArchetypeDef
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.SpellcastingState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Oracle L3 package formulas vs Advanced Player's Guide (curse level, revelation DC,
 * elemental skins, mental acuity, conjured armor scaling).
 */
class OracleEngineTest {

    private fun oracleCharacter(
        levels: Int,
        selectionsAt1: Map<String, Map<String, Int>> = emptyMap(),
        cha: Int = 14,
        archetypeId: String? = null,
        knownSpells: Set<String> = emptySet(),
    ): Character = Character(
        id = "oracle-test",
        name = "Oracle",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            Ability.entries.associateWith { if (it == Ability.CHA) cha else 10 },
        ),
        levels = (1..levels).map { lvl ->
            CharacterLevel(
                level = lvl,
                classId = "oracle",
                archetypeIds = if (lvl == 1 && archetypeId != null) setOf(archetypeId) else emptySet(),
                selections = if (lvl == 1) selectionsAt1 else emptyMap(),
            )
        },
        spellcasting = mapOf("oracle" to SpellcastingState(knownSpells = knownSpells)),
    )

    @Test
    fun `curse level adds half non-oracle levels`() {
        val pure = oracleCharacter(10)
        assertEquals(10, OracleEngine.curseLevel(pure))

        val multiclass = Character(
            id = "mc",
            name = "MC",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(
                CharacterLevel(1, "oracle"),
                CharacterLevel(2, "oracle"),
                CharacterLevel(3, "oracle"),
                CharacterLevel(4, "fighter"),
                CharacterLevel(5, "fighter"),
            ),
        )
        // 3 oracle + floor(2/2) = 4
        assertEquals(4, OracleEngine.curseLevel(multiclass))
    }

    @Test
    fun `revelation save DC is 10 plus half level plus Cha`() {
        assertEquals(0, OracleEngine.revelationSaveDc(0, 4))
        // Level 5, Cha +4 → 10 + 2 + 4 = 16
        assertEquals(16, OracleEngine.revelationSaveDc(5, 4))
        // Level 1, Cha +2 → 10 + 0 + 2 = 12
        assertEquals(12, OracleEngine.revelationSaveDc(1, 2))
    }

    @Test
    fun `elemental skin and mental acuity scale correctly`() {
        assertEquals(5, OracleEngine.elementalSkinResistance(1))
        assertEquals(5, OracleEngine.elementalSkinResistance(4))
        assertEquals(10, OracleEngine.elementalSkinResistance(5))
        assertEquals(10, OracleEngine.elementalSkinResistance(10))
        assertEquals(20, OracleEngine.elementalSkinResistance(11))

        assertEquals(0, OracleEngine.mentalAcuityBonus(6))
        assertEquals(1, OracleEngine.mentalAcuityBonus(7))
        assertEquals(1, OracleEngine.mentalAcuityBonus(9))
        assertEquals(2, OracleEngine.mentalAcuityBonus(10))
        assertEquals(5, OracleEngine.mentalAcuityBonus(19))
    }

    @Test
    fun `conjured armor bonus is plus 4 then plus 2 every 4 levels from 7th`() {
        assertEquals(4, OracleEngine.conjuredArmorBonus(1))
        assertEquals(4, OracleEngine.conjuredArmorBonus(6))
        assertEquals(6, OracleEngine.conjuredArmorBonus(7))
        assertEquals(8, OracleEngine.conjuredArmorBonus(11))
        assertEquals(10, OracleEngine.conjuredArmorBonus(15))
        assertEquals(12, OracleEngine.conjuredArmorBonus(19))
    }

    @Test
    fun `deaf and lame curse modifiers match APG gates`() {
        val deaf1 = OracleEngine.curseModifiers("oracle_curse_deaf", curseLevel = 1)
        assertTrue(deaf1.any { it.target == StatTarget.INITIATIVE && it.amount == -4 })

        val deaf5 = OracleEngine.curseModifiers("oracle_curse_deaf", curseLevel = 5)
        assertTrue(deaf5.any { it.target == StatTarget.INITIATIVE && it.amount == -2 })
        assertTrue(deaf5.any { it.target == StatTarget.SKILL && it.skillId == "perception" && it.amount == 3 })

        val deaf10 = OracleEngine.curseModifiers("oracle_curse_deaf", curseLevel = 10)
        assertTrue(deaf10.none { it.target == StatTarget.INITIATIVE && it.amount != 0 })

        val lame = OracleEngine.curseModifiers("oracle_curse_lame", curseLevel = 1, baseLandSpeed = 30)
        assertEquals(-10, lame.single { it.target == StatTarget.SPEED }.amount)
        val lameSlow = OracleEngine.curseModifiers("oracle_curse_lame", curseLevel = 1, baseLandSpeed = 20)
        assertEquals(-5, lameSlow.single { it.target == StatTarget.SPEED }.amount)
    }

    @Test
    fun `resource pools include battlecry and touch uses`() {
        val character = oracleCharacter(
            10,
            selectionsAt1 = mapOf(
                "oracle_revelation_pick" to mapOf(
                    "oracle_revelation_battle_battlecry" to 1,
                    "oracle_revelation_flame_touch_of_flame" to 1,
                ),
            ),
            cha = 16, // +3
        )
        val selected = setOf(
            "oracle_revelation_battle_battlecry",
            "oracle_revelation_flame_touch_of_flame",
        )
        val pools = OracleEngine.resourcePools(character, selected, chaMod = 3)
            .associateBy { it.id }
        assertEquals(1 + 10 / 5, pools.getValue("revelation:oracle_revelation_battle_battlecry").maximum)
        assertEquals(6, pools.getValue("revelation:oracle_revelation_flame_touch_of_flame").maximum)
    }

    @Test
    fun `sheet surfaces mystery curse level and revelation DC`() {
        val rules = defaultRulesDatabase()
        val character = oracleCharacter(
            5,
            selectionsAt1 = mapOf(
                "oracle_mystery_pick" to mapOf("oracle_mystery_flame" to 1),
                "oracle_curse_pick" to mapOf("oracle_curse_clouded_vision" to 1),
                "oracle_revelation_pick" to mapOf("oracle_revelation_flame_molten_skin" to 1),
            ),
            cha = 16,
        )
        val sheet = computeCharacterSheet(character, rules)
        assertEquals("oracle_mystery_flame", sheet.oracleMysteryId)
        assertEquals("oracle_curse_clouded_vision", sheet.oracleCurseId)
        assertEquals(5, sheet.oracleCurseLevel)
        // Cha 16 → +3; level 5 → 10 + 2 + 3 = 15
        assertEquals(15, sheet.oracleRevelationSaveDc)
        // Fire resistance 10 at 5th via molten skin
        val fireRes = sheet.energyResistances.entries.firstOrNull {
            it.key.name.contains("FIRE", ignoreCase = true)
        }?.value
        assertEquals(10, fireRes)
        assertTrue(sheet.classOptionActions.any { it.id == "oracle_mystery" || it.name.contains("Mystery") })
        assertTrue(sheet.classOptionActions.any { it.id == "oracle_curse_clouded_vision" })
    }

    @Test
    fun `catalog has ten APG mysteries and six core curses`() {
        val rules = defaultRulesDatabase()
        val mysteries = OracleOptions.mysteries.size
        val curses = OracleOptions.curses.size
        val revelations = OracleOptions.revelations.size
        assertEquals(10, mysteries)
        assertEquals(6, curses)
        assertTrue("expected ~100 revelations, got $revelations", revelations >= 90)
    }

    @Test
    fun `oracle casting tables use the APG slot and known spell progressions`() {
        val rules = defaultRulesDatabase()
        val levelOne = computeCharacterSheet(
            oracleCharacter(1, cha = 10, knownSpells = setOf("detect_magic", "light", "read_magic", "stabilize", "guidance")),
            rules,
        ).spellcastingByClass.getValue("oracle")
        assertEquals(mapOf(0 to 4, 1 to 3), levelOne.slotsPerDay)
        assertEquals(mapOf(0 to 4, 1 to 2), levelOne.knownSpellLimitByLevel)
        assertEquals(1, levelOne.knownSpellOverLimitByLevel.getValue(0))

        val levelThree = computeCharacterSheet(oracleCharacter(3, cha = 10), rules)
            .spellcastingByClass.getValue("oracle")
        assertFalse(2 in levelThree.slotsPerDay)

        val levelFour = computeCharacterSheet(oracleCharacter(4, cha = 10), rules)
            .spellcastingByClass.getValue("oracle")
        assertEquals(mapOf(0 to 4, 1 to 6, 2 to 3), levelFour.slotsPerDay)
        assertEquals(mapOf(0 to 6, 1 to 3, 2 to 1), levelFour.knownSpellLimitByLevel)

        val levelTwenty = computeCharacterSheet(oracleCharacter(20), rules)
            .spellcastingByClass.getValue("oracle")
        assertEquals(
            mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 3, 8 to 3, 9 to 3),
            levelTwenty.knownSpellLimitByLevel,
        )
    }

    @Test
    fun `oracle replacement gates suppress orisons and mystery bonus spells`() {
        val archetypeId = "test_oracle_without_orisons_or_mystery_spells"
        val baseRules = defaultRulesDatabase()
        val rules = baseRules.copy(
            archetypes = baseRules.archetypes + (archetypeId to ArchetypeDef(
                id = archetypeId,
                classId = "oracle",
                name = "Oracle Replacement Test",
                removesFeaturesEverywhere = setOf("oracle_orisons", "oracle_mystery_spell"),
            )),
        )
        val casting = computeCharacterSheet(
            oracleCharacter(
                levels = 6,
                selectionsAt1 = mapOf("oracle_mystery_pick" to mapOf("oracle_mystery_battle" to 1)),
                archetypeId = archetypeId,
                knownSpells = setOf("detect_magic"),
            ),
            rules,
        ).spellcastingByClass.getValue("oracle")

        assertFalse(0 in casting.slotsPerDay)
        assertFalse(0 in casting.knownSpellLimitByLevel)
        assertFalse("detect_magic" in casting.knownSpells)
        assertTrue(casting.bonusKnownSpells.isEmpty())
    }
}

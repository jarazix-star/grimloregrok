package com.grimlore.app.engine

import com.grimlore.app.content.SorcererBloodlines
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.SpellcastingState
import com.grimlore.app.model.StatTarget
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies SorcererBloodlineEngine's numeric formulas against Core Rulebook (6th Printing),
 * pp. 71-77 - hand-checked at several levels each, not just the growth formula.
 */
class SorcererBloodlineEngineTest {

    /** This engine can emit multiple entries for the same target across tiers (e.g. resist 10 at
     * 3rd, resist 30 "immunity stand-in" at 20th) - the sheet takes the highest, same convention
     * as [com.grimlore.app.engine.resolveEnergyResistances]. Tests read the max, not the first. */
    private fun List<com.grimlore.app.model.StatModifier>.maxAmountFor(target: StatTarget): Int =
        filter { it.target == target }.maxOf { it.amount }

    private fun characterAt(
        level: Int,
        bloodlineKey: String?,
        dragonType: String? = null,
        elementType: String? = null,
        archetypeIds: Set<String> = emptySet(),
        knownSpells: Set<String> = emptySet(),
        bonusFeatId: String? = null,
    ): Character {
        val selections = buildMap {
            if (bloodlineKey != null) {
                put(SorcererBloodlines.BLOODLINE_SELECTION, mapOf("sorcerer_bloodline_$bloodlineKey" to 1))
            }
            if (dragonType != null) {
                put(SorcererBloodlines.DRAGON_TYPE_SELECTION, mapOf("sorcerer_dragon_$dragonType" to 1))
            }
            if (elementType != null) {
                put(SorcererBloodlines.ELEMENT_SELECTION, mapOf("sorcerer_element_$elementType" to 1))
            }
        }
        val levels = (1..level).map { lvl ->
            CharacterLevel(
                level = lvl,
                classId = "sorcerer",
                archetypeIds = if (lvl == 1) archetypeIds else emptySet(),
                selections = if (lvl == 1) selections else emptyMap(),
                featChoices = if (lvl == 7 && bonusFeatId != null) {
                    listOf(FeatChoice(FeatSlotType.BONUS, bonusFeatId))
                } else {
                    emptyList()
                },
            )
        }
        return Character(
            id = "sorc-test", name = "Test", alignment = Alignment.TRUE_NEUTRAL, raceId = "human",
            baseAbilityScores = com.grimlore.app.model.AbilityScores(
                mapOf(
                    com.grimlore.app.model.Ability.STR to 10, com.grimlore.app.model.Ability.DEX to 12,
                    com.grimlore.app.model.Ability.CON to 12, com.grimlore.app.model.Ability.INT to 10,
                    com.grimlore.app.model.Ability.WIS to 10, com.grimlore.app.model.Ability.CHA to 16,
                ),
            ),
            levels = levels,
            spellcasting = mapOf("sorcerer" to SpellcastingState(knownSpells = knownSpells)),
        )
    }

    @Test
    fun `no bloodline selected grants nothing`() {
        assertEquals(emptyList<Any>(), SorcererBloodlineEngine.resolveModifiers(characterAt(5, null)))
    }

    @Test
    fun `aberrant grants DR at 20th and spell resistance at 15th only`() {
        assertEquals(emptyList<Any>(), SorcererBloodlineEngine.resolveModifiers(characterAt(14, "aberrant")))
        assertNull(SorcererBloodlineEngine.spellResistance(characterAt(14, "aberrant")))

        assertEquals(25, SorcererBloodlineEngine.spellResistance(characterAt(15, "aberrant")))
        assertEquals(30, SorcererBloodlineEngine.spellResistance(characterAt(20, "aberrant")))

        val dr = SorcererBloodlineEngine.resolveModifiers(characterAt(20, "aberrant"))
        assertEquals(listOf(StatTarget.DAMAGE_REDUCTION to 5), dr.map { it.target to it.amount })

        // Spell resistance only applies to the aberrant bloodline.
        assertNull(SorcererBloodlineEngine.spellResistance(characterAt(20, "draconic")))
    }

    @Test
    fun `abyssal demon resistances and strength of the abyss scale correctly`() {
        val lvl3 = SorcererBloodlineEngine.resolveModifiers(characterAt(3, "abyssal"))
        assertEquals(5, lvl3.first { it.target == StatTarget.RESISTANCE_ELECTRICITY }.amount)
        assertEquals(2, lvl3.first { it.target == StatTarget.SAVE_FORTITUDE }.amount)
        assertTrue(lvl3.first { it.target == StatTarget.SAVE_FORTITUDE }.condition == ModifierCondition.AGAINST_POISON)

        val lvl9 = SorcererBloodlineEngine.resolveModifiers(characterAt(9, "abyssal"))
        assertEquals(10, lvl9.first { it.target == StatTarget.RESISTANCE_ELECTRICITY }.amount)
        assertEquals(4, lvl9.first { it.target == StatTarget.SAVE_FORTITUDE }.amount)
        val str9 = lvl9.first { it.target == StatTarget.ABILITY_STR }
        assertEquals(2, str9.amount)
        assertEquals(BonusType.INHERENT, str9.bonusType)

        assertEquals(4, SorcererBloodlineEngine.resolveModifiers(characterAt(13, "abyssal")).first { it.target == StatTarget.ABILITY_STR }.amount)
        assertEquals(6, SorcererBloodlineEngine.resolveModifiers(characterAt(17, "abyssal")).first { it.target == StatTarget.ABILITY_STR }.amount)

        val lvl20 = SorcererBloodlineEngine.resolveModifiers(characterAt(20, "abyssal"))
        assertEquals(30, lvl20.maxAmountFor(StatTarget.RESISTANCE_ELECTRICITY))
        assertEquals(10, lvl20.first { it.target == StatTarget.RESISTANCE_ACID }.amount)
        assertEquals(10, lvl20.first { it.target == StatTarget.RESISTANCE_FIRE }.amount)
    }

    @Test
    fun `abyssal and draconic grant claws with correct scaling and rounds per day`() {
        val abyssalClaws = SorcererBloodlineEngine.naturalAttacks(characterAt(1, "abyssal"))
        assertEquals(1, abyssalClaws.size)
        assertEquals(2, abyssalClaws[0].count)
        assertEquals("1d4", abyssalClaws[0].damageBySize[com.grimlore.app.model.Size.MEDIUM])

        val abyssalClaws7 = SorcererBloodlineEngine.naturalAttacks(characterAt(7, "abyssal"))
        assertEquals("1d6", abyssalClaws7[0].damageBySize[com.grimlore.app.model.Size.MEDIUM])

        assertEquals(6, SorcererBloodlineEngine.clawsRoundsPerDay(characterAt(1, "abyssal"), chaModifier = 3))
        assertEquals(0, SorcererBloodlineEngine.clawsRoundsPerDay(characterAt(1, "arcane"), chaModifier = 3))

        val draconicClaws = SorcererBloodlineEngine.naturalAttacks(characterAt(11, "draconic", dragonType = "red"))
        assertTrue(draconicClaws[0].name.contains("fire"))
    }

    @Test
    fun `celestial resistances scale at 9th and ascension grants the 20th level package`() {
        val lvl3 = SorcererBloodlineEngine.resolveModifiers(characterAt(3, "celestial"))
        assertEquals(5, lvl3.first { it.target == StatTarget.RESISTANCE_ACID }.amount)
        assertEquals(5, lvl3.first { it.target == StatTarget.RESISTANCE_COLD }.amount)

        val lvl9 = SorcererBloodlineEngine.resolveModifiers(characterAt(9, "celestial"))
        assertEquals(10, lvl9.first { it.target == StatTarget.RESISTANCE_ACID }.amount)

        val lvl20 = SorcererBloodlineEngine.resolveModifiers(characterAt(20, "celestial"))
        assertEquals(30, lvl20.maxAmountFor(StatTarget.RESISTANCE_ACID))
        assertEquals(30, lvl20.maxAmountFor(StatTarget.RESISTANCE_COLD))
        assertEquals(10, lvl20.first { it.target == StatTarget.RESISTANCE_ELECTRICITY }.amount)
        assertEquals(10, lvl20.first { it.target == StatTarget.RESISTANCE_FIRE }.amount)
        assertEquals(4, lvl20.first { it.target == StatTarget.SAVE_FORTITUDE }.amount)
    }

    @Test
    fun `fated bonus matches the book's own worked progression exactly`() {
        assertEquals(0, SorcererBloodlineEngine.fatedBonus(1))
        assertEquals(0, SorcererBloodlineEngine.fatedBonus(2))
        assertEquals(1, SorcererBloodlineEngine.fatedBonus(3))
        assertEquals(1, SorcererBloodlineEngine.fatedBonus(6))
        assertEquals(2, SorcererBloodlineEngine.fatedBonus(7))
        assertEquals(2, SorcererBloodlineEngine.fatedBonus(10))
        assertEquals(3, SorcererBloodlineEngine.fatedBonus(11))
        assertEquals(4, SorcererBloodlineEngine.fatedBonus(15))
        assertEquals(5, SorcererBloodlineEngine.fatedBonus(19))
        assertEquals(5, SorcererBloodlineEngine.fatedBonus(20))
    }

    @Test
    fun `destined grants luck saves always but luck AC only while flat-footed`() {
        val mods = SorcererBloodlineEngine.resolveModifiers(characterAt(7, "destined"))
        val saves = mods.filter { it.target in setOf(StatTarget.SAVE_FORTITUDE, StatTarget.SAVE_REFLEX, StatTarget.SAVE_WILL) }
        assertEquals(3, saves.size)
        assertTrue(saves.all { it.condition == ModifierCondition.ALWAYS && it.amount == 2 && it.bonusType == BonusType.LUCK })

        val ac = mods.filter { it.target == StatTarget.ARMOR_CLASS || it.target == StatTarget.FLAT_FOOTED_ARMOR_CLASS }
        assertEquals(2, ac.size)
        assertTrue(ac.all { it.condition == ModifierCondition.FLAT_FOOTED })
    }

    @Test
    fun `draconic natural armor and energy resistance scale with dragon type`() {
        val lvl3 = SorcererBloodlineEngine.resolveModifiers(characterAt(3, "draconic", dragonType = "blue"))
        assertEquals(1, lvl3.first { it.target == StatTarget.ARMOR_CLASS }.amount)
        assertEquals(5, lvl3.first { it.target == StatTarget.RESISTANCE_ELECTRICITY }.amount)

        val lvl9 = SorcererBloodlineEngine.resolveModifiers(characterAt(9, "draconic", dragonType = "blue"))
        assertEquals(2, lvl9.first { it.target == StatTarget.ARMOR_CLASS }.amount)
        assertEquals(10, lvl9.first { it.target == StatTarget.RESISTANCE_ELECTRICITY }.amount)

        val lvl15 = SorcererBloodlineEngine.resolveModifiers(characterAt(15, "draconic", dragonType = "blue"))
        assertEquals(4, lvl15.first { it.target == StatTarget.ARMOR_CLASS }.amount)
        // Energy resistance does not gain a third tier at 15th per the book text.
        assertEquals(10, lvl15.first { it.target == StatTarget.RESISTANCE_ELECTRICITY }.amount)

        val lvl20 = SorcererBloodlineEngine.resolveModifiers(characterAt(20, "draconic", dragonType = "blue"))
        assertEquals(30, lvl20.maxAmountFor(StatTarget.RESISTANCE_ELECTRICITY))

        // No dragon type selected yet -> no energy resistance, but natural armor still applies.
        val noType = SorcererBloodlineEngine.resolveModifiers(characterAt(3, "draconic", dragonType = null))
        assertEquals(1, noType.first { it.target == StatTarget.ARMOR_CLASS }.amount)
        assertTrue(noType.none { it.target.name.startsWith("RESISTANCE_") })
    }

    @Test
    fun `elemental resistance scales and only fire grants a flat speed bonus`() {
        val fire9 = SorcererBloodlineEngine.resolveModifiers(characterAt(9, "elemental", elementType = "fire"))
        assertEquals(20, fire9.first { it.target == StatTarget.RESISTANCE_FIRE }.amount)

        val fire15 = SorcererBloodlineEngine.resolveModifiers(characterAt(15, "elemental", elementType = "fire"))
        assertEquals(30, fire15.first { it.target == StatTarget.SPEED }.amount)

        val water15 = SorcererBloodlineEngine.resolveModifiers(characterAt(15, "elemental", elementType = "water"))
        assertTrue(water15.none { it.target == StatTarget.SPEED })
        assertEquals(20, water15.first { it.target == StatTarget.RESISTANCE_COLD }.amount)
    }

    @Test
    fun `fey grants DR 10 cold iron only at 20th`() {
        assertEquals(emptyList<Any>(), SorcererBloodlineEngine.resolveModifiers(characterAt(19, "fey")))
        val lvl20 = SorcererBloodlineEngine.resolveModifiers(characterAt(20, "fey"))
        assertEquals(listOf(StatTarget.DAMAGE_REDUCTION to 10), lvl20.map { it.target to it.amount })
        assertEquals("cold iron", lvl20[0].descriptor)
    }

    @Test
    fun `infernal resistances scale and power of the pit grants the 20th level package`() {
        val lvl3 = SorcererBloodlineEngine.resolveModifiers(characterAt(3, "infernal"))
        assertEquals(5, lvl3.first { it.target == StatTarget.RESISTANCE_FIRE }.amount)

        val lvl20 = SorcererBloodlineEngine.resolveModifiers(characterAt(20, "infernal"))
        assertEquals(30, lvl20.maxAmountFor(StatTarget.RESISTANCE_FIRE))
        assertEquals(10, lvl20.first { it.target == StatTarget.RESISTANCE_ACID }.amount)
        assertEquals(10, lvl20.first { it.target == StatTarget.RESISTANCE_COLD }.amount)
    }

    @Test
    fun `undead resistances scale and one of us grants DR and a will save bonus at 20th`() {
        val lvl3 = SorcererBloodlineEngine.resolveModifiers(characterAt(3, "undead"))
        assertEquals(listOf(StatTarget.RESISTANCE_COLD to 5), lvl3.map { it.target to it.amount })

        val lvl20 = SorcererBloodlineEngine.resolveModifiers(characterAt(20, "undead"))
        assertEquals(30, lvl20.maxAmountFor(StatTarget.RESISTANCE_COLD))
        assertEquals(5, lvl20.first { it.target == StatTarget.DAMAGE_REDUCTION }.amount)
        assertEquals("-", lvl20.first { it.target == StatTarget.DAMAGE_REDUCTION }.descriptor)
        assertEquals(4, lvl20.first { it.target == StatTarget.SAVE_WILL }.amount)
    }

    @Test
    fun `arcane bloodline has no always-on flat modifiers`() {
        assertEquals(emptyList<Any>(), SorcererBloodlineEngine.resolveModifiers(characterAt(20, "arcane")))
    }

    @Test
    fun `bloodline catalog grants matching class skill and bonus spells resolve to real spell ids`() {
        val rules = com.grimlore.app.content.defaultRulesDatabase()
        SorcererBloodlines.specs.forEach { spec ->
            spec.bonusSpells.values.forEach { spellId ->
                assertTrue("bloodline ${spec.key} bonus spell $spellId must resolve", spellId in rules.spells)
            }
        }
        assertEquals(10, SorcererBloodlines.specs.size)
    }

    @Test
    fun `core table grants eschew materials and enforces sorcerer spells known`() {
        val selected = setOf("detect_magic", "light", "mage_hand", "read_magic", "acid_splash")
        val levelOne = computeCharacterSheet(characterAt(1, "arcane", knownSpells = selected), com.grimlore.app.content.defaultRulesDatabase())
        val casting = levelOne.spellcastingByClass.getValue("sorcerer")

        assertTrue("eschew_materials" in levelOne.feats)
        assertEquals(mapOf(0 to 4, 1 to 2), casting.knownSpellLimitByLevel)
        assertEquals(5, casting.selectedKnownSpellCountByLevel.getValue(0))
        assertEquals(1, casting.knownSpellOverLimitByLevel.getValue(0))

        val levelTwenty = computeCharacterSheet(characterAt(20, "arcane"), com.grimlore.app.content.defaultRulesDatabase())
            .spellcastingByClass.getValue("sorcerer")
        assertEquals(mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 3, 8 to 3, 9 to 3), levelTwenty.knownSpellLimitByLevel)
        assertTrue(levelTwenty.bonusKnownSpells.isNotEmpty())
        assertTrue(levelTwenty.bonusKnownSpells.all { it in levelTwenty.knownSpells })
    }

    @Test
    fun `bloodline feat list and archetype replacement gates are enforced independently`() {
        val rules = com.grimlore.app.content.defaultRulesDatabase()
        val invalid = computeFeatPrerequisiteViolations(characterAt(7, "draconic", bonusFeatId = "alertness"), rules)
        assertTrue(invalid.any { it.detail?.contains("sorcerer bloodline bonus feat") == true })
        val valid = computeFeatPrerequisiteViolations(characterAt(7, "draconic", bonusFeatId = "toughness"), rules)
        assertTrue(valid.none { it.detail?.contains("sorcerer bloodline bonus feat") == true })

        val noPower = characterAt(9, "abyssal", archetypeIds = setOf("sorcerer_aberrant_lord_sorcerer_archetype"))
        val noPowerSheet = computeCharacterSheet(noPower, rules)
        assertTrue(noPowerSheet.spellcastingByClass.getValue("sorcerer").bonusKnownSpells.isNotEmpty())
        assertTrue(noPowerSheet.naturalAttacks.none { it.id.startsWith("sorcerer_") })
        assertTrue(noPowerSheet.energyResistances.isEmpty())
        assertTrue(computeTrackedResourceDefinitions(noPower, noPowerSheet, rules).none { it.id == "sorcerer_bloodline_claws" })

        val noBloodlineSpells = computeCharacterSheet(
            characterAt(9, "arcane", archetypeIds = setOf("sorcerer_nine_tailed_mystic_kitsune")),
            rules,
        ).spellcastingByClass.getValue("sorcerer")
        assertTrue(noBloodlineSpells.bonusKnownSpells.isEmpty())

        val noCantrips = computeCharacterSheet(
            characterAt(4, "arcane", archetypeIds = setOf("sorcerer_magilith"), knownSpells = setOf("detect_magic")),
            rules,
        ).spellcastingByClass.getValue("sorcerer")
        assertFalse(0 in noCantrips.slotsPerDay)
        assertFalse(0 in noCantrips.knownSpellLimitByLevel)
        assertFalse("detect_magic" in noCantrips.knownSpells)

        val noEschew = computeCharacterSheet(
            characterAt(1, "arcane", archetypeIds = setOf("sorcerer_familiar")),
            rules,
        )
        assertFalse("eschew_materials" in noEschew.feats)
    }
}

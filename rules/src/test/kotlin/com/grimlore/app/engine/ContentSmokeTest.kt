package com.grimlore.app.engine

import com.grimlore.app.content.CoreClasses
import com.grimlore.app.content.CoreFeats
import com.grimlore.app.content.CoreItems
import com.grimlore.app.content.CoreRaces
import com.grimlore.app.content.CoreSkills
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.SavingThrow
import org.junit.Assert.assertEquals
import org.junit.Test

class ContentSmokeTest {

    private val rules = RulesDatabase(
        classes = CoreClasses.all.associateBy { it.id },
        archetypes = emptyMap(),
        classFeatures = emptyMap(),
        feats = CoreFeats.all.associateBy { it.id },
        spells = emptyMap(),
        races = CoreRaces.all.associateBy { it.id },
        skills = CoreSkills.all.associateBy { it.id },
        items = CoreItems.all.associateBy { it.id },
        mythicPaths = emptyMap(),
        mythicPowers = emptyMap(),
    )

    private fun flatScores(value: Int) = AbilityScores(Ability.entries.associateWith { value })

    private fun scoresWith(ability: Ability, value: Int) = AbilityScores(
        Ability.entries.associateWith { if (it == ability) value else 10 },
    )

    @Test
    fun `rogue follows three-quarter bab and good reflex, poor fort and will`() {
        val character = Character(
            id = "rogue-smoke",
            name = "Rogue Smoke",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = flatScores(10),
            levels = (1..4).map { CharacterLevel(level = it, classId = "rogue") },
        )
        val sheet = computeCharacterSheet(character, rules)

        assertEquals(3, sheet.baseAttackBonus)
        assertEquals(4, sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(1, sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(1, sheet.savingThrows.getValue(SavingThrow.WILL))
    }

    @Test
    fun `cleric casts from a wisdom-based spells-per-day table`() {
        val character = Character(
            id = "cleric-smoke",
            name = "Cleric Smoke",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(
                mapOf(
                    Ability.STR to 10, Ability.DEX to 10, Ability.CON to 10,
                    Ability.INT to 10, Ability.WIS to 16, Ability.CHA to 10,
                ),
            ),
            levels = (1..3).map { CharacterLevel(level = it, classId = "cleric") },
        )
        val sheet = computeCharacterSheet(character, rules)

        // Base {0:4,1:2,2:1} + WIS-mod(3) bonus spells at levels 1-2 + 1 domain slot per level (1-2, not cantrips).
        assertEquals(4, sheet.spellsPerDayByLevel.getValue(0))
        assertEquals(4, sheet.spellsPerDayByLevel.getValue(1))
        assertEquals(3, sheet.spellsPerDayByLevel.getValue(2))
        assertEquals(3, sheet.casterLevel)
    }

    private fun singleClassCharacter(id: String, classId: String, abilityScores: AbilityScores, levelCount: Int) =
        Character(
            id = id,
            name = id,
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = abilityScores,
            levels = (1..levelCount).map { CharacterLevel(level = it, classId = classId) },
        )

    @Test
    fun `bard is a three-quarter bab spontaneous charisma caster with good ref and will`() {
        val sheet = computeCharacterSheet(
            singleClassCharacter("bard-smoke", "bard", scoresWith(Ability.CHA, 16), 5),
            rules,
        )

        assertEquals(3, sheet.baseAttackBonus)
        assertEquals(1, sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(4, sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(4, sheet.savingThrows.getValue(SavingThrow.WILL))
        assertEquals(5, sheet.spellsPerDayByLevel.getValue(1))
        assertEquals(3, sheet.spellsPerDayByLevel.getValue(2))
    }

    @Test
    fun `ranger is a full bab wisdom caster with good fort and ref`() {
        val sheet = computeCharacterSheet(
            singleClassCharacter("ranger-smoke", "ranger", scoresWith(Ability.WIS, 16), 9),
            rules,
        )

        assertEquals(9, sheet.baseAttackBonus)
        assertEquals(6, sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(6, sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(6, sheet.savingThrows.getValue(SavingThrow.WILL))
        assertEquals(3, sheet.spellsPerDayByLevel.getValue(1))
        assertEquals(2, sheet.spellsPerDayByLevel.getValue(2))
    }

    @Test
    fun `druid shares the nine-level caster table and has good fort and will`() {
        val sheet = computeCharacterSheet(
            singleClassCharacter("druid-smoke", "druid", scoresWith(Ability.WIS, 16), 4),
            rules,
        )

        assertEquals(3, sheet.baseAttackBonus)
        assertEquals(4, sheet.spellsPerDayByLevel.getValue(0))
        assertEquals(4, sheet.spellsPerDayByLevel.getValue(1))
        assertEquals(3, sheet.spellsPerDayByLevel.getValue(2))
    }

    @Test
    fun `monk has all three good saves`() {
        val sheet = computeCharacterSheet(
            singleClassCharacter("monk-smoke", "monk", flatScores(10), 6),
            rules,
        )

        assertEquals(4, sheet.baseAttackBonus)
        assertEquals(5, sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(5, sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(5, sheet.savingThrows.getValue(SavingThrow.WILL))
    }

    @Test
    fun `paladin is a full bab charisma caster sharing the four-level table`() {
        val sheet = computeCharacterSheet(
            singleClassCharacter("paladin-smoke", "paladin", scoresWith(Ability.CHA, 16), 9),
            rules,
        )

        assertEquals(9, sheet.baseAttackBonus)
        // +3 on every save vs. the base class progression is Divine Grace (paladin level 2+
        // adds the Charisma modifier, here +3 from CHA 16, to all saves).
        assertEquals(9, sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(6, sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(9, sheet.savingThrows.getValue(SavingThrow.WILL))
        assertEquals(3, sheet.spellsPerDayByLevel.getValue(1))
        assertEquals(2, sheet.spellsPerDayByLevel.getValue(2))
    }

    @Test
    fun `sorcerer spell progression and ability bonus slots are computed`() {
        val sheet = computeCharacterSheet(
            singleClassCharacter("sorcerer-smoke", "sorcerer", scoresWith(Ability.CHA, 16), 6),
            rules,
        )

        assertEquals(3, sheet.baseAttackBonus)
        assertEquals(2, sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(2, sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(5, sheet.savingThrows.getValue(SavingThrow.WILL))
        assertEquals(6, sheet.spellsPerDayByLevel.getValue(0))
        assertEquals(7, sheet.spellsPerDayByLevel.getValue(1))
        assertEquals(6, sheet.spellsPerDayByLevel.getValue(2))
    }

    @Test
    fun `a small race applies its size modifier to ac and combat maneuvers`() {
        val character = Character(
            id = "halfling-smoke",
            name = "Halfling Smoke",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "halfling",
            baseAbilityScores = flatScores(10),
            levels = listOf(CharacterLevel(level = 1, classId = "fighter")),
        )
        val sheet = computeCharacterSheet(character, rules)

        assertEquals(8, sheet.abilityScores[Ability.STR])
        assertEquals(12, sheet.abilityScores[Ability.DEX])
        assertEquals(12, sheet.armorClass.normal)
        assertEquals(-1, sheet.combatManeuverBonus)
        assertEquals(10, sheet.combatManeuverDefense)
    }
}

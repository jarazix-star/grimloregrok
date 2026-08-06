package com.grimlore.app.engine

import com.grimlore.app.content.AdeptSpellList
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.levelForCastingClass
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AdeptSpellListTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `Core Adept list is complete registered and resolvable`() {
        assertEquals(67, AdeptSpellList.levels.size)
        assertEquals(AdeptSpellList.levels.keys, rules.classes.getValue("adept").spellList)
        assertTrue(AdeptSpellList.levels.keys.minus(rules.spells.keys).isEmpty())
        assertEquals(0, rules.spells.getValue("create_water").levelForCastingClass("adept"))
        assertEquals(5, rules.spells.getValue("true_seeing").levelForCastingClass("adept"))
    }

    @Test
    fun `Adept character exposes prepared divine spellcasting`() {
        val character = Character(
            id = "adept-20",
            name = "Adept",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 16 }),
            levels = (1..20).map { CharacterLevel(it, "adept") },
        )

        val casting = computeCharacterSheet(character, rules).spellcastingByClass.getValue("adept")

        assertEquals(20, casting.casterLevel)
        assertEquals(2, casting.slotsPerDay.getValue(5))
        assertEquals(Ability.WIS, casting.castingAbility)
    }
}

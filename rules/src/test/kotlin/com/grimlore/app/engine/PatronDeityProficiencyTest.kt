package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.PatronDeity
import kotlinx.serialization.json.Json
import org.junit.Assert.assertFalse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PatronDeityProficiencyTest {
    private val rules = defaultRulesDatabase()

    private fun character(classId: String, patron: PatronDeity?) = Character(
        id = "patron-$classId",
        name = "Patron Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
        levels = listOf(CharacterLevel(1, classId)),
        patronDeity = patron,
    )

    @Test
    fun `divine weapon classes gain their patron favored weapon proficiency`() {
        val patron = PatronDeity("The Lash", "whip")
        for (classId in listOf("cleric", "inquisitor", "warpriest")) {
            val sheet = computeCharacterSheet(character(classId, patron), rules)
            assertTrue("$classId should gain whip proficiency", "whip" in sheet.specificWeaponProficiencyIds)
            assertTrue(isProficientWithWeapon(sheet, rules.items.getValue("whip") as com.grimlore.app.model.ItemDef.Weapon))
        }
    }

    @Test
    fun `favored weapon does not grant proficiency without a patron or qualifying class`() {
        assertFalse("whip" in computeCharacterSheet(character("wizard", PatronDeity("The Lash", "whip")), rules).specificWeaponProficiencyIds)
        assertFalse("whip" in computeCharacterSheet(character("cleric", PatronDeity("", "whip")), rules).specificWeaponProficiencyIds)
        assertFalse("whip" in computeCharacterSheet(character("cleric", PatronDeity("The Lash", "not_an_item")), rules).specificWeaponProficiencyIds)
    }

    @Test
    fun `patron profile survives save serialization and old saves default safely`() {
        val json = Json { ignoreUnknownKeys = true }
        val original = character("cleric", PatronDeity("The Lash", "whip", Alignment.LAWFUL_EVIL))
        val restored = json.decodeFromString(Character.serializer(), json.encodeToString(Character.serializer(), original))
        assertTrue(restored.patronDeity == original.patronDeity)

        val legacyPatron = json.decodeFromString(
            Character.serializer(),
            json.encodeToString(Character.serializer(), character("cleric", PatronDeity("Old Patron", "whip")))
                .replace(",\"alignment\":null", ""),
        )
        assertEquals("Old Patron", legacyPatron.patronDeity?.name)
        assertEquals(null, legacyPatron.patronDeity?.alignment)

        val legacy = json.decodeFromString(
            Character.serializer(),
            """{"id":"legacy","name":"Legacy","alignment":"TRUE_NEUTRAL","raceId":"human","baseAbilityScores":{"values":{"STR":10,"DEX":10,"CON":10,"INT":10,"WIS":10,"CHA":10}}}""",
        )
        assertTrue(legacy.patronDeity == null)
    }
}

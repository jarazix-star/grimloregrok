package com.grimlore.app.content

import com.grimlore.app.engine.computeCharacterSheet
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.WeaponProficiency
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies the archetype weapon/armor proficiency delta fields added to [com.grimlore.app.model.ArchetypeDef]
 * ([ArchetypeDef.removesWeaponProficiencyCategories], [ArchetypeDef.addsArmorProficiencyCategories], etc.)
 * actually flow through to a computed [com.grimlore.app.model.CharacterSheet] via
 * `CharacterSheetEngine`'s proficiency resolution. Previously these deltas existed only as
 * archetype description prose with no mechanical effect.
 */
class ArchetypeProficiencyWiringTest {
    private val rules = defaultRulesDatabase()

    private fun scores() = AbilityScores(
        mapOf(
            Ability.STR to 16, Ability.DEX to 12, Ability.CON to 14,
            Ability.INT to 10, Ability.WIS to 10, Ability.CHA to 14,
        ),
    )

    private fun characterAt(classId: String, levels: Int, archetypeId: String): Character {
        val levelsList = (1..levels).map { lvl ->
            CharacterLevel(
                level = lvl,
                classId = classId,
                archetypeIds = if (lvl == 1) setOf(archetypeId) else emptySet(),
            )
        }
        return Character(
            id = "archetype-prof-test",
            name = "Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = scores(),
            levels = levelsList,
        )
    }

    @Test
    fun `fighter cad loses medium, heavy, and tower shield proficiency`() {
        val sheet = computeCharacterSheet(characterAt("fighter", 1, "fighter_cad"), rules)
        assertFalse(sheet.armorProficiencyCategories.contains(ArmorProficiency.MEDIUM))
        assertFalse(sheet.armorProficiencyCategories.contains(ArmorProficiency.HEAVY))
        assertFalse(sheet.towerShieldProficient)
        // Light armor and shields (non-tower) are untouched.
        assertTrue(sheet.armorProficiencyCategories.contains(ArmorProficiency.LIGHT))
    }

    @Test
    fun `fighter beast hunter gains net proficiency and loses heavy armor and tower shields`() {
        val sheet = computeCharacterSheet(characterAt("fighter", 1, "fighter_beast_hunter"), rules)
        assertTrue(sheet.specificWeaponProficiencyIds.contains("net"))
        assertFalse(sheet.armorProficiencyCategories.contains(ArmorProficiency.MEDIUM))
        assertFalse(sheet.armorProficiencyCategories.contains(ArmorProficiency.HEAVY))
        assertFalse(sheet.towerShieldProficient)
    }

    @Test
    fun `fighter siege engineer loses martial weapons and most armor but keeps simple weapons`() {
        val sheet = computeCharacterSheet(characterAt("fighter", 1, "fighter_siege_engineer"), rules)
        assertFalse(sheet.weaponProficiencyCategories.contains(WeaponProficiency.MARTIAL))
        assertTrue(sheet.weaponProficiencyCategories.contains(WeaponProficiency.SIMPLE))
        assertFalse(sheet.armorProficiencyCategories.contains(ArmorProficiency.MEDIUM))
        assertFalse(sheet.armorProficiencyCategories.contains(ArmorProficiency.HEAVY))
        assertFalse(sheet.armorProficiencyCategories.contains(ArmorProficiency.SHIELD))
        assertFalse(sheet.towerShieldProficient)
    }

    @Test
    fun `cleric ascetic swaps full simple weapon proficiency for a curated list and loses shields`() {
        val sheet = computeCharacterSheet(characterAt("cleric", 1, "cleric_ascetic"), rules)
        assertFalse(sheet.weaponProficiencyCategories.contains(WeaponProficiency.SIMPLE))
        assertTrue(sheet.specificWeaponProficiencyIds.contains("club"))
        assertTrue(sheet.specificWeaponProficiencyIds.contains("quarterstaff"))
        assertFalse(sheet.armorProficiencyCategories.contains(ArmorProficiency.SHIELD))
    }

    @Test
    fun `barbarian ulfhander loses all armor proficiency`() {
        val sheet = computeCharacterSheet(characterAt("barbarian", 1, "barbarian_ulfhander"), rules)
        assertTrue(sheet.armorProficiencyCategories.isEmpty())
    }

    @Test
    fun `warpriest sacred fist replaces weapon and armor proficiency with a monk-like list`() {
        val sheet = computeCharacterSheet(characterAt("warpriest", 1, "warpriest_sacred_fist"), rules)
        assertFalse(sheet.weaponProficiencyCategories.contains(WeaponProficiency.SIMPLE))
        assertFalse(sheet.weaponProficiencyCategories.contains(WeaponProficiency.MARTIAL))
        assertTrue(sheet.specificWeaponProficiencyIds.contains("kama"))
        assertTrue(sheet.armorProficiencyCategories.isEmpty())
    }

    @Test
    fun `an archetype with no proficiency deltas leaves the base class proficiencies untouched`() {
        val withArchetype = computeCharacterSheet(characterAt("fighter", 1, "fighter_dancing_blade"), rules)
        val withoutArchetype = computeCharacterSheet(
            Character(
                id = "archetype-prof-test-2",
                name = "Test",
                alignment = Alignment.TRUE_NEUTRAL,
                raceId = "human",
                baseAbilityScores = scores(),
                levels = listOf(CharacterLevel(level = 1, classId = "fighter")),
            ),
            rules,
        )
        assertEquals(withoutArchetype.armorProficiencyCategories, withArchetype.armorProficiencyCategories)
        assertEquals(withoutArchetype.weaponProficiencyCategories, withArchetype.weaponProficiencyCategories)
        assertEquals(withoutArchetype.towerShieldProficient, withArchetype.towerShieldProficient)
    }
}

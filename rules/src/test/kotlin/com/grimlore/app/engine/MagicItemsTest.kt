package com.grimlore.app.engine

import com.grimlore.app.content.CoreClasses
import com.grimlore.app.content.CoreMagicItems
import com.grimlore.app.content.CoreRaces
import com.grimlore.app.content.CoreSkills
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.EquipmentEntry
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.SavingThrow
import org.junit.Assert.assertEquals
import org.junit.Test

class MagicItemsTest {

    private val rules = RulesDatabase(
        classes = CoreClasses.all.associateBy { it.id },
        archetypes = emptyMap(),
        classFeatures = emptyMap(),
        feats = emptyMap(),
        spells = emptyMap(),
        races = CoreRaces.all.associateBy { it.id },
        skills = CoreSkills.all.associateBy { it.id },
        items = emptyMap(),
        mythicPaths = emptyMap(),
        mythicPowers = emptyMap(),
        magicItems = CoreMagicItems.all.associateBy { it.id },
    )

    private fun baseCharacter(equipment: List<EquipmentEntry> = emptyList()) = Character(
        id = "test",
        name = "Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            mapOf(
                Ability.STR to 14, Ability.DEX to 12, Ability.CON to 14,
                Ability.INT to 10, Ability.WIS to 10, Ability.CHA to 10,
            ),
        ),
        levels = listOf(CharacterLevel(level = 1, classId = "fighter")),
        equipment = equipment,
    )

    @Test
    fun `equipped ring of protection adds deflection to all three AC values`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(listOf(EquipmentEntry(magicItemId = "ring_of_protection", equipped = true))),
            rules,
        )

        assertEquals(baseline.armorClass.normal + 1, sheet.armorClass.normal)
        assertEquals(baseline.armorClass.touch + 1, sheet.armorClass.touch)
        assertEquals(baseline.armorClass.flatFooted + 1, sheet.armorClass.flatFooted)
    }

    @Test
    fun `unequipped magic items contribute nothing`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(listOf(EquipmentEntry(magicItemId = "ring_of_protection", equipped = false))),
            rules,
        )

        assertEquals(baseline.armorClass.normal, sheet.armorClass.normal)
    }

    @Test
    fun `belt of giant strength cascades into CMB via the ability score`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(listOf(EquipmentEntry(magicItemId = "belt_of_giant_strength", equipped = true))),
            rules,
        )

        assertEquals(baseline.abilityScores[Ability.STR] + 2, sheet.abilityScores[Ability.STR])
        assertEquals(baseline.combatManeuverBonus + 1, sheet.combatManeuverBonus) // +2 Str = +1 modifier
    }

    @Test
    fun `cloak of resistance adds to all three saves`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(listOf(EquipmentEntry(magicItemId = "cloak_of_resistance", equipped = true))),
            rules,
        )

        assertEquals(baseline.savingThrows.getValue(SavingThrow.FORTITUDE) + 1, sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(baseline.savingThrows.getValue(SavingThrow.REFLEX) + 1, sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(baseline.savingThrows.getValue(SavingThrow.WILL) + 1, sheet.savingThrows.getValue(SavingThrow.WILL))
    }

    @Test
    fun `ioun stone deep red sphere adds Dexterity`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(listOf(EquipmentEntry(magicItemId = "ioun_stone_deep_red_sphere", equipped = true))),
            rules,
        )

        assertEquals(baseline.abilityScores[Ability.DEX] + 2, sheet.abilityScores[Ability.DEX])
    }

    @Test
    fun `ioun stone dusty rose prism adds insight AC to all three values`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(listOf(EquipmentEntry(magicItemId = "ioun_stone_dusty_rose_prism", equipped = true))),
            rules,
        )

        assertEquals(baseline.armorClass.normal + 1, sheet.armorClass.normal)
        assertEquals(baseline.armorClass.touch + 1, sheet.armorClass.touch)
        assertEquals(baseline.armorClass.flatFooted + 1, sheet.armorClass.flatFooted)
    }

    @Test
    fun `ring of climbing adds a flat Climb bonus`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(listOf(EquipmentEntry(magicItemId = "ring_of_climbing", equipped = true))),
            rules,
        )

        assertEquals(baseline.skills.getValue("climb").total + 5, sheet.skills.getValue("climb").total)
        assertEquals(baseline.skills.getValue("swim").total, sheet.skills.getValue("swim").total)
    }

    @Test
    fun `circlet of persuasion bonuses every Charisma-keyed skill`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(listOf(EquipmentEntry(magicItemId = "circlet_of_persuasion", equipped = true))),
            rules,
        )

        for (skillId in listOf("bluff", "diplomacy", "disguise", "handle_animal", "intimidate", "perform", "use_magic_device")) {
            assertEquals(baseline.skills.getValue(skillId).total + 3, sheet.skills.getValue(skillId).total)
        }
        assertEquals(baseline.skills.getValue("stealth").total, sheet.skills.getValue("stealth").total)
    }

    @Test
    fun `boots of striding and springing add speed and a skill bonus together`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(listOf(EquipmentEntry(magicItemId = "boots_of_striding_and_springing", equipped = true))),
            rules,
        )

        assertEquals(baseline.speed + 10, sheet.speed)
        assertEquals(baseline.skills.getValue("acrobatics").total + 5, sheet.skills.getValue("acrobatics").total)
    }

    @Test
    fun `belt of physical perfection adds all three physical ability scores`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(listOf(EquipmentEntry(magicItemId = "belt_of_physical_perfection", equipped = true))),
            rules,
        )

        assertEquals(baseline.abilityScores[Ability.STR] + 2, sheet.abilityScores[Ability.STR])
        assertEquals(baseline.abilityScores[Ability.DEX] + 2, sheet.abilityScores[Ability.DEX])
        assertEquals(baseline.abilityScores[Ability.CON] + 2, sheet.abilityScores[Ability.CON])
    }

    @Test
    fun `headband of mental superiority adds all three mental ability scores`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(listOf(EquipmentEntry(magicItemId = "headband_of_mental_superiority", equipped = true))),
            rules,
        )

        assertEquals(baseline.abilityScores[Ability.INT] + 2, sheet.abilityScores[Ability.INT])
        assertEquals(baseline.abilityScores[Ability.WIS] + 2, sheet.abilityScores[Ability.WIS])
        assertEquals(baseline.abilityScores[Ability.CHA] + 2, sheet.abilityScores[Ability.CHA])
    }

    @Test
    fun `gloves of swimming and climbing bonus both skills`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(listOf(EquipmentEntry(magicItemId = "gloves_of_swimming_and_climbing", equipped = true))),
            rules,
        )

        assertEquals(baseline.skills.getValue("swim").total + 5, sheet.skills.getValue("swim").total)
        assertEquals(baseline.skills.getValue("climb").total + 5, sheet.skills.getValue("climb").total)
    }

    @Test
    fun `a custom-enchanted armor's selected special ability applies its skill bonus`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(
                listOf(
                    EquipmentEntry(itemId = "studded_leather", equipped = true, specialAbilityIds = setOf("shadow")),
                ),
            ),
            rules,
        )

        assertEquals(baseline.skills.getValue("stealth").total + 5, sheet.skills.getValue("stealth").total)
    }

    @Test
    fun `an unequipped item's special ability contributes nothing`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(
                listOf(
                    EquipmentEntry(itemId = "studded_leather", equipped = false, specialAbilityIds = setOf("shadow")),
                ),
            ),
            rules,
        )

        assertEquals(baseline.skills.getValue("stealth").total, sheet.skills.getValue("stealth").total)
    }

    @Test
    fun `eyes of the eagle bonus Perception`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(listOf(EquipmentEntry(magicItemId = "eyes_of_the_eagle", equipped = true))),
            rules,
        )

        assertEquals(baseline.skills.getValue("perception").total + 5, sheet.skills.getValue("perception").total)
    }
}

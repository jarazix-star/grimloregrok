package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.ArchetypeDef
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.EquipmentEntry
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.TraitCategory
import com.grimlore.app.model.TraitDef
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ImportedMechanicsTest {
    private val rules = defaultRulesDatabase()

    private fun character(
        levels: List<CharacterLevel> = listOf(CharacterLevel(1, "fighter")),
        traits: Set<String> = emptySet(),
        equipment: List<EquipmentEntry> = emptyList(),
    ) = Character(
        id = "imported-mechanics-test",
        name = "Imported Mechanics Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
        levels = levels,
        selectedTraits = traits,
        equipment = equipment,
    )

    @Test
    fun `unambiguous imported trait bonus and class skill are compiled`() {
        val level = CharacterLevel(1, "fighter", skillRanks = mapOf("bluff" to 1))
        val baseline = computeCharacterSheet(character(levels = listOf(level)), rules)
        val sheet = computeCharacterSheet(
            character(levels = listOf(level), traits = setOf("regional_advocate_for_the_empire_regional")),
            rules,
        )

        assertFalse(baseline.skills.getValue("bluff").isClassSkill)
        assertTrue(sheet.skills.getValue("bluff").isClassSkill)
        assertEquals(baseline.skills.getValue("bluff").total + 4, sheet.skills.getValue("bluff").total)
    }

    @Test
    fun `situational imported trait is not made globally active`() {
        val baseline = computeCharacterSheet(character(), rules)
        val sheet = computeCharacterSheet(
            character(traits = setOf("regional_acupuncturist_regional")),
            rules,
        )

        assertEquals(baseline.savingThrows, sheet.savingThrows)
    }

    @Test
    fun `unambiguous imported feat skill bonus is applied`() {
        val baseLevel = CharacterLevel(1, "fighter", skillRanks = mapOf("intimidate" to 1))
        val featLevel = baseLevel.copy(
            featChoices = listOf(FeatChoice(FeatSlotType.REGULAR, "racial_draconic_terror_wyvaran")),
        )
        val baseline = computeCharacterSheet(character(levels = listOf(baseLevel)), rules)
        val sheet = computeCharacterSheet(character(levels = listOf(featLevel)), rules)

        assertEquals(baseline.skills.getValue("intimidate").total + 2, sheet.skills.getValue("intimidate").total)
    }

    @Test
    fun `restricted skill use is not compiled as an unconditional feat bonus`() {
        val feat = rules.feats.getValue("racial_unsettling_foe_gnoll")
        val compiled = compilePassiveMechanics(feat.benefit, rules.skills.values)

        assertTrue(compiled.modifiers.none { it.target == StatTarget.SKILL && it.skillId == "intimidate" })
    }

    @Test
    fun `known spell exposes matching curated toggle without activating it`() {
        val wizard = CharacterLevel(1, "wizard", spellsSelected = setOf("mage_armor"))
        val sheet = computeCharacterSheet(character(levels = listOf(wizard)), rules)

        assertTrue("mage_armor" in sheet.availableEffectIds)
        assertEquals(10, sheet.armorClass.normal)
    }

    @Test
    fun `structured archetype and gear hooks feed the shared modifier cascade`() {
        val archetype = ArchetypeDef(
            id = "test_mechanical_archetype",
            classId = "fighter",
            name = "Mechanical Test",
            modifiersByLevel = mapOf(1 to listOf(StatModifier(StatTarget.SAVE_WILL, 2))),
        )
        val gear = ItemDef.Gear(
            id = "test_mechanical_gear",
            name = "Mechanical Gear",
            cost = 0.0,
            weight = 0.0,
            modifiers = listOf(StatModifier(StatTarget.INITIATIVE, 1)),
        )
        val mechanicalRules = rules.copy(
            archetypes = rules.archetypes + (archetype.id to archetype),
            items = rules.items + (gear.id to gear),
        )
        val baseline = computeCharacterSheet(character(), mechanicalRules)
        val level = CharacterLevel(1, "fighter", archetypeIds = setOf(archetype.id))
        val sheet = computeCharacterSheet(
            character(
                levels = listOf(level),
                equipment = listOf(EquipmentEntry(itemId = gear.id, equipped = true)),
            ),
            mechanicalRules,
        )

        assertEquals(baseline.savingThrows.getValue(com.grimlore.app.model.SavingThrow.WILL) + 2,
            sheet.savingThrows.getValue(com.grimlore.app.model.SavingThrow.WILL))
        assertEquals(baseline.initiative + 1, sheet.initiative)
    }

    @Test
    fun `mechanical coverage audit distinguishes executable structural and reference records`() {
        val coverage = auditMechanicalCoverage(rules)
        println("MECHANICAL_COVERAGE=" + coverage.entries.joinToString(";") { (name, value) ->
            "$name:${value.total},${value.explicit},${value.conservativelyCompiled},${value.structuralOnly},${value.referenceOnly}"
        })

        assertTrue(coverage.getValue("feats").conservativelyCompiled > 0)
        assertTrue(coverage.getValue("traits").conservativelyCompiled > 0)
        assertTrue(coverage.getValue("classFeatures").conservativelyCompiled > 0)
        assertTrue(coverage.getValue("mythicPowers").conservativelyCompiled > 0)
        assertTrue(coverage.getValue("archetypes").structuralOnly > 0)
        assertTrue(coverage.getValue("spells").explicit > 0)
        assertTrue(coverage.getValue("mundaneItems").explicit > 0)
        assertTrue(coverage.getValue("magicItems").explicit > 0)
    }

    @Test
    fun `tier bonus equal phrasing compiles for skills and cmd`() {
        val skills = rules.skills.values
        val skillCompiled = compilePassiveMechanics(
            "You gain a bonus equal to your tier on Perception checks.",
            skills,
            tierAmount = 6,
        )
        assertTrue(skillCompiled.modifiers.any { it.target == StatTarget.SKILL && it.skillId == "perception" && it.amount == 6 })

        val reverse = compilePassiveMechanics(
            "Gain a competence bonus on Stealth checks equal to half your tier.",
            skills,
            tierAmount = 6,
        )
        assertTrue(reverse.modifiers.any { it.target == StatTarget.SKILL && it.skillId == "stealth" && it.amount == 3 })

        val cmd = compilePassiveMechanics(
            "Add half your tier to your CMD.",
            skills,
            tierAmount = 4,
        )
        assertTrue(cmd.modifiers.any { it.target == StatTarget.COMBAT_MANEUVER_DEFENSE && it.amount == 2 })

        val situational = compilePassiveMechanics(
            "Gain a bonus equal to your tier on Intimidate checks against non-mythic creatures.",
            skills,
            tierAmount = 6,
        )
        assertTrue(situational.modifiers.none { it.skillId == "intimidate" })
    }

    @Test
    fun `enduring armor compiles its tier scaled armor bonus`() {
        val compiled = compilePassiveMechanics(
            "This armor grants you an armor bonus to AC equal to 3 + your tier.",
            rules.skills.values,
            tierAmount = 1,
        )

        assertTrue(compiled.modifiers.any {
            it.target == StatTarget.ARMOR_CLASS && it.amount == 4 && it.bonusType == BonusType.ARMOR
        })
        assertTrue(compiled.modifiers.any {
            it.target == StatTarget.FLAT_FOOTED_ARMOR_CLASS &&
                it.amount == 4 &&
                it.bonusType == BonusType.ARMOR
        })
    }

    @Test
    fun `scoped trip bonuses compile as conditional cmd and cmb`() {
        val skills = rules.skills.values
        val compiled = compilePassiveMechanics(
            "Gain a bonus equal to half your tier on trip checks and to CMD against trip, stacking with the non-mythic feat.",
            skills,
            tierAmount = 4,
        )
        assertTrue(
            compiled.modifiers.any {
                it.target == StatTarget.COMBAT_MANEUVER_BONUS &&
                    it.amount == 2 &&
                    it.condition == com.grimlore.app.model.ModifierCondition.AGAINST_TRIP
            },
        )
        assertTrue(
            compiled.modifiers.any {
                it.target == StatTarget.COMBAT_MANEUVER_DEFENSE &&
                    it.amount == 2 &&
                    it.condition == com.grimlore.app.model.ModifierCondition.AGAINST_TRIP
            },
        )
    }

    @Test
    fun `unconditional speed bonus phrasing compiles, conditional phrasing does not`() {
        val skills = rules.skills.values

        val flat = compilePassiveMechanics("Your base land speed increases by 10 feet.", skills)
        assertTrue(flat.modifiers.any { it.target == StatTarget.SPEED && it.amount == 10 })

        val flying = compilePassiveMechanics("Your racial fly speed increases by 10 feet.", skills)
        assertTrue(flying.modifiers.any { it.target == StatTarget.SPEED && it.amount == 10 })

        val conditional = compilePassiveMechanics(
            "If you already have a climb speed, your base climb speed increases by 30 feet.",
            skills,
        )
        assertTrue(conditional.modifiers.none { it.target == StatTarget.SPEED })
    }

    @Test
    fun `newly added conditional markers suppress otherwise-matching bonus phrasing`() {
        val skills = rules.skills.values

        val asLongAs = compilePassiveMechanics(
            "As long as you wield only a light weapon, you gain a +2 bonus on Acrobatics checks.",
            skills,
        )
        assertTrue(asLongAs.modifiers.none { it.skillId == "acrobatics" })

        val provided = compilePassiveMechanics(
            "You gain a +2 bonus on Diplomacy checks, provided you are wearing your guild's insignia.",
            skills,
        )
        assertTrue(provided.modifiers.none { it.skillId == "diplomacy" })

        val until = compilePassiveMechanics(
            "You gain a +2 bonus on Stealth checks until the end of your next turn.",
            skills,
        )
        assertTrue(until.modifiers.none { it.skillId == "stealth" })

        // Sanity check: an ordinary unconditional bonus with none of these words still compiles.
        val flat = compilePassiveMechanics("You gain a +2 bonus on Bluff checks.", skills)
        assertTrue(flat.modifiers.any { it.skillId == "bluff" })
    }

    @Test
    fun `same-type trait bonuses do not stack`() {
        val first = TraitDef(
            id = "test_trait_one",
            name = "Test Trait One",
            category = TraitCategory.SOCIAL,
            description = "Test.",
            modifiers = listOf(StatModifier(StatTarget.SKILL, 1, "bluff")),
        )
        val second = first.copy(id = "test_trait_two", name = "Test Trait Two")
        val typedRules = rules.copy(traits = rules.traits + mapOf(first.id to first, second.id to second))
        val level = CharacterLevel(1, "fighter", skillRanks = mapOf("bluff" to 1))
        val baseline = computeCharacterSheet(character(levels = listOf(level)), typedRules)
        val sheet = computeCharacterSheet(
            character(levels = listOf(level), traits = setOf(first.id, second.id)),
            typedRules,
        )

        assertEquals(baseline.skills.getValue("bluff").total + 1, sheet.skills.getValue("bluff").total)
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.CorePrestigeClasses
import com.grimlore.app.content.SorcererBloodlines
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.MovementMode
import com.grimlore.app.model.SpellcastingState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** Core Rulebook Dragon Disciple live-mechanics integration. */
class DragonDiscipleEngineTest {
    private val rules = defaultRulesDatabase()
    private val scores = AbilityScores(
        mapOf(
            Ability.STR to 10,
            Ability.DEX to 10,
            Ability.CON to 10,
            Ability.INT to 10,
            Ability.WIS to 10,
            Ability.CHA to 18,
        ),
    )

    private fun sorcererDisciple(
        sorcererLevels: Int = 5,
        discipleLevels: Int = 10,
        dragonType: String = "red",
        discipleFeat: String? = null,
    ): Character {
        val sorcerer = (1..sorcererLevels).map { level ->
            CharacterLevel(
                level = level,
                classId = "sorcerer",
                selections = if (level == 1) {
                    mapOf(
                        SorcererBloodlines.BLOODLINE_SELECTION to
                            mapOf("sorcerer_bloodline_draconic" to 1),
                        SorcererBloodlines.DRAGON_TYPE_SELECTION to
                            mapOf("sorcerer_dragon_$dragonType" to 1),
                    )
                } else emptyMap(),
            )
        }
        val disciple = (1..discipleLevels).map { relativeLevel ->
            CharacterLevel(
                level = sorcererLevels + relativeLevel,
                classId = "dragon_disciple",
                featChoices = if (relativeLevel == 2 && discipleFeat != null) {
                    listOf(FeatChoice(FeatSlotType.BONUS, discipleFeat))
                } else emptyList(),
            )
        }
        return Character(
            id = "dragon-disciple-test",
            name = "Dragon Disciple Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = scores,
            levels = sorcerer + disciple,
            spellcasting = mapOf("sorcerer" to SpellcastingState()),
        )
    }

    @Test
    fun `full progression reaches the sheet through typed consumers`() {
        val character = sorcererDisciple()
        val sheet = computeCharacterSheet(character, rules)

        assertEquals(14, sheet.abilityScores[Ability.STR])
        assertEquals(12, sheet.abilityScores[Ability.CON])
        assertEquals(12, sheet.abilityScores[Ability.INT])
        assertEquals(17, sheet.armorClass.normal)
        assertEquals(10, sheet.energyResistances.values.single())
        assertEquals(90, sheet.movementSpeeds[MovementMode.FLY])
        assertEquals(listOf("Blindsense 60 ft."), sheet.specialSenses)
        assertEquals(10, sheet.sorcererBloodlineEffectiveLevelBonus)
        assertEquals(12, sheet.spellcastingByClass.getValue("sorcerer").casterLevel)

        assertTrue(sheet.naturalAttacks.any { it.id == "sorcerer_draconic_claws" && "fire" in it.name })
        assertTrue(sheet.naturalAttacks.any {
            it.id == "dragon_disciple_bite" && it.damageBonus == 3 && "1d6 fire" in it.notes
        })

        val actions = sheet.classOptionActions.associateBy { it.id }
        val breath = actions.getValue("dragon_disciple_breath_weapon")
        assertEquals("15d6 fire", breath.damage)
        assertEquals(21, breath.saveDc)
        assertTrue("30-ft. cone" in breath.action)
        assertNotNull(actions["dragon_disciple_dragon_form"])
        assertNotNull(actions["dragon_disciple_wings"])

        val resources = computeTrackedResourceDefinitions(character, sheet, rules).associateBy { it.id }
        assertEquals(1, resources.getValue(DragonDiscipleEngine.BREATH_RESOURCE).maximum)
        assertEquals(2, resources.getValue(DragonDiscipleEngine.FORM_RESOURCE).maximum)
    }

    @Test
    fun `breakpoints grant stacking armor abilities bite senses and actions`() {
        val levelOne = computeCharacterSheet(sorcererDisciple(discipleLevels = 1), rules)
        assertEquals(12, levelOne.armorClass.normal)
        assertTrue(levelOne.naturalAttacks.none { it.id == "dragon_disciple_bite" })

        val levelFour = computeCharacterSheet(sorcererDisciple(discipleLevels = 4), rules)
        assertEquals(14, levelFour.abilityScores[Ability.STR])
        assertEquals(14, levelFour.armorClass.normal)
        assertTrue(levelFour.naturalAttacks.any { it.id == "dragon_disciple_bite" })
        assertTrue(levelFour.classOptionActions.any { it.id == "dragon_disciple_breath_weapon" })

        val levelFive = computeCharacterSheet(sorcererDisciple(discipleLevels = 5), rules)
        assertEquals(listOf("Blindsense 30 ft."), levelFive.specialSenses)
        assertTrue(levelFive.classOptionActions.none { it.id == "dragon_disciple_dragon_form" })

        val levelSeven = computeCharacterSheet(sorcererDisciple(discipleLevels = 7), rules)
        assertEquals(15, levelSeven.armorClass.normal)
        assertTrue(levelSeven.classOptionActions.any { it.id == "dragon_disciple_dragon_form" })
    }

    @Test
    fun `disciple without sorcerer levels uses draconic powers and can choose a dragon type`() {
        val character = Character(
            id = "bard-disciple",
            name = "Bard Disciple",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = scores,
            levels = (1..3).map { relativeLevel ->
                CharacterLevel(
                    level = relativeLevel,
                    classId = "dragon_disciple",
                    selections = if (relativeLevel == 1) {
                        mapOf(
                            SorcererBloodlines.DRAGON_TYPE_SELECTION to mapOf("sorcerer_dragon_blue" to 1),
                        )
                    } else emptyMap(),
                )
            },
        )
        val sheet = computeCharacterSheet(character, rules)

        assertEquals("draconic", SorcererBloodlineEngine.selectedBloodlineKey(character))
        val selectionViolations = computeSelectionViolations(character, rules)
        assertTrue(selectionViolations.toString(), selectionViolations.isEmpty())
        assertEquals(5, sheet.energyResistances.values.single())
        assertEquals("3d6 electricity", sheet.classOptionActions
            .single { it.id == "dragon_disciple_breath_weapon" }.damage)
    }

    @Test
    fun `bloodline feat slots use only the draconic list`() {
        assertTrue(SorcererBloodlines.isBloodlineBonusFeat(sorcererDisciple(), "great_fortitude"))
        assertTrue(!SorcererBloodlines.isBloodlineBonusFeat(sorcererDisciple(), "dodge"))

        val invalid = computeFeatPrerequisiteViolations(
            sorcererDisciple(discipleLevels = 2, discipleFeat = "dodge"),
            rules,
        )
        assertTrue(invalid.any { it.detail?.contains("Dragon Disciple bloodline feat") == true })
        assertTrue(
            computeFeatPrerequisiteViolations(
                sorcererDisciple(discipleLevels = 2, discipleFeat = "great_fortitude"),
                rules,
            ).none { it.detail?.contains("Dragon Disciple bloodline feat") == true },
        )
    }

    @Test
    fun `feature catalog and dragon type grant are registered`() {
        CorePrestigeClasses.dragonDisciple.classFeaturesByLevel.values.flatten().forEach { featureId ->
            assertNotNull("missing feature definition $featureId", rules.classFeatures[featureId])
        }
        assertEquals(
            SorcererBloodlines.DRAGON_TYPE_SELECTION,
            CorePrestigeClasses.dragonDisciple.selectionGrantsByLevel.getValue(1).single().selectionKey,
        )
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.LOREMASTER_APPLICABLE_KNOWLEDGE_ID
import com.grimlore.app.content.LOREMASTER_DODGE_TRICK_ID
import com.grimlore.app.content.LOREMASTER_INNER_STRENGTH_ID
import com.grimlore.app.content.LOREMASTER_INSTANT_MASTERY_ID
import com.grimlore.app.content.LOREMASTER_MORE_NEWFOUND_ARCANA_ID
import com.grimlore.app.content.LOREMASTER_NEWFOUND_ARCANA_ID
import com.grimlore.app.content.LOREMASTER_SECRET_HEALTH_ID
import com.grimlore.app.content.LOREMASTER_TRUE_STAMINA_ID
import com.grimlore.app.content.LOREMASTER_WEAPON_TRICK_ID
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.content.instantMasterySkillOptionId
import com.grimlore.app.content.loremasterInstantMasterySelectionKey
import com.grimlore.app.content.loremasterSecretSelectionKey
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.SavingThrow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LoremasterSecretsTest {
    private val rules = defaultRulesDatabase()

    @Test
    fun `five unique secrets apply saves attack AC and Toughness mechanically`() {
        val base = loremaster10()
        val selected = withSecrets(
            base,
            mapOf(
                1 to LOREMASTER_SECRET_HEALTH_ID,
                3 to LOREMASTER_INNER_STRENGTH_ID,
                5 to LOREMASTER_TRUE_STAMINA_ID,
                7 to LOREMASTER_WEAPON_TRICK_ID,
                9 to LOREMASTER_DODGE_TRICK_ID,
            ),
        )
        val ordinary = computeCharacterSheet(base, rules)
        val sheet = computeCharacterSheet(selected, rules)

        val violations = computeSelectionViolations(selected, rules)
            .filter { it.selectionKey.startsWith("loremaster_") }
        assertTrue(violations.toString(), violations.isEmpty())
        assertEquals(ordinary.hitPoints + 20, sheet.hitPoints)
        assertEquals(ordinary.savingThrows.getValue(SavingThrow.WILL) + 2, sheet.savingThrows.getValue(SavingThrow.WILL))
        assertEquals(ordinary.savingThrows.getValue(SavingThrow.FORTITUDE) + 2, sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(ordinary.activeEffectAttackBonus + 1, sheet.activeEffectAttackBonus)
        assertEquals(ordinary.armorClass.normal + 1, sheet.armorClass.normal)
        assertEquals(ordinary.armorClass.touch + 1, sheet.armorClass.touch)
        assertEquals(ordinary.armorClass.flatFooted, sheet.armorClass.flatFooted)

        val flatFooted = computeCharacterSheet(selected.copy(activeConditions = setOf("flat_footed")), rules)
        val ordinaryFlatFooted = computeCharacterSheet(base.copy(activeConditions = setOf("flat_footed")), rules)
        assertEquals(ordinaryFlatFooted.armorClass.normal, flatFooted.armorClass.normal)
        assertEquals(ordinaryFlatFooted.armorClass.touch, flatFooted.armorClass.touch)
    }

    @Test
    fun `instant mastery grants four ranks only to a previously unranked skill`() {
        val selected = withSecrets(loremaster10(), mapOf(1 to LOREMASTER_INSTANT_MASTERY_ID)).let { character ->
            updateLoremasterLevel(character, 1) { level ->
                level.copy(
                    selections = level.selections + (
                        loremasterInstantMasterySelectionKey(1) to
                            mapOf(instantMasterySkillOptionId("appraise") to 1)
                        ),
                )
            }
        }
        assertTrue(computeSelectionViolations(selected, rules).none { it.optionId == LOREMASTER_INSTANT_MASTERY_ID })
        assertEquals(4, computeCharacterSheet(selected, rules).skills.getValue("appraise").ranks)

        val alreadyRanked = selected.copy(levels = selected.levels.map { level ->
            if (level.level == 1) level.copy(skillRanks = mapOf("appraise" to 1)) else level
        })
        assertTrue(computeSelectionViolations(alreadyRanked, rules).any { "no ranks" in it.message })
    }

    @Test
    fun `applicable knowledge requires and grants one qualifying feat`() {
        val withoutFeat = withSecrets(loremaster10(), mapOf(7 to LOREMASTER_APPLICABLE_KNOWLEDGE_ID))
        assertTrue(computeSelectionViolations(withoutFeat, rules).any { "requires one qualifying feat" in it.message })

        val withFeat = updateLoremasterLevel(withoutFeat, 7) { level ->
            level.copy(featChoices = level.featChoices + FeatChoice(
                FeatSlotType.LOREMASTER_APPLICABLE_KNOWLEDGE,
                "alertness",
            ))
        }
        assertTrue(computeSelectionViolations(withFeat, rules).none { "Applicable Knowledge" in it.message })
        assertTrue(computeFeatPrerequisiteViolations(withFeat, rules).isEmpty())
        assertTrue("alertness" in computeCharacterSheet(withFeat, rules).feats)
    }

    @Test
    fun `newfound arcana secrets add first and second level slots to advanced caster`() {
        val base = loremaster10()
        val selected = withSecrets(
            base,
            mapOf(7 to LOREMASTER_NEWFOUND_ARCANA_ID, 9 to LOREMASTER_MORE_NEWFOUND_ARCANA_ID),
        )
        val ordinary = computeCharacterSheet(base, rules).spellcastingByClass.getValue("wizard")
        val casting = computeCharacterSheet(selected, rules).spellcastingByClass.getValue("wizard")
        assertEquals(ordinary.slotsPerDay.getValue(1) + 1, casting.slotsPerDay.getValue(1))
        assertEquals(ordinary.slotsPerDay.getValue(2) + 1, casting.slotsPerDay.getValue(2))
    }

    @Test
    fun `level plus Intelligence gates secrets and no secret can be repeated`() {
        val lowInt = loremaster10(intelligence = 10)
        val tooEarly = withSecrets(lowInt, mapOf(1 to LOREMASTER_WEAPON_TRICK_ID))
        assertTrue(computeSelectionViolations(tooEarly, rules).any { "level + Intelligence modifier 6" in it.message })

        val repeated = withSecrets(
            loremaster10(),
            mapOf(1 to LOREMASTER_INSTANT_MASTERY_ID, 3 to LOREMASTER_INSTANT_MASTERY_ID),
        )
        assertTrue(computeSelectionViolations(repeated, rules).any { "cannot be selected more than once" in it.message })
    }

    private fun loremaster10(intelligence: Int = 14): Character = Character(
        id = "loremaster-secrets",
        name = "Loremaster Secrets",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { if (it == Ability.INT) intelligence else 12 }),
        levels = (1..10).map { CharacterLevel(it, "wizard") } +
            (11..20).map { CharacterLevel(it, "loremaster") },
    )

    private fun withSecrets(character: Character, secretsByClassLevel: Map<Int, String>): Character =
        secretsByClassLevel.entries.fold(character) { updated, (classLevel, secretId) ->
            updateLoremasterLevel(updated, classLevel) { level ->
                level.copy(selections = level.selections + (loremasterSecretSelectionKey(classLevel) to mapOf(secretId to 1)))
            }
        }

    private fun updateLoremasterLevel(
        character: Character,
        classLevel: Int,
        transform: (CharacterLevel) -> CharacterLevel,
    ): Character {
        val targetGlobalLevel = character.levels.filter { it.classId == "loremaster" }.sortedBy { it.level }[classLevel - 1].level
        return character.copy(levels = character.levels.map { if (it.level == targetGlobalLevel) transform(it) else it })
    }
}

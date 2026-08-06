package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ActiveTransformation
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.EquipmentEntry
import com.grimlore.app.model.NaturalAttackRole
import com.grimlore.app.model.Size
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TransformationEngineTest {
    private val rules = defaultRulesDatabase()

    private fun character(
        transformationId: String? = null,
        templates: Set<String> = emptySet(),
        equipment: List<EquipmentEntry> = emptyList(),
    ) = Character(
        id = "transformation-test",
        name = "Transformation Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
        levels = listOf(CharacterLevel(1, "fighter")),
        equipment = equipment,
        appliedTemplateIds = templates,
        activeTransformation = transformationId?.let { ActiveTransformation(transformationId = it) },
    )

    @Test
    fun `enlarge person changes size ability scores AC CMB and CMD`() {
        val baseline = computeCharacterSheet(character(), rules)
        val enlarged = computeCharacterSheet(character("enlarge_person"), rules)

        assertEquals(Size.LARGE, enlarged.effectiveSize)
        assertEquals(12, enlarged.abilityScores[Ability.STR])
        assertEquals(8, enlarged.abilityScores[Ability.DEX])
        assertEquals(baseline.armorClass.normal - 2, enlarged.armorClass.normal)
        assertEquals(baseline.combatManeuverBonus + 2, enlarged.combatManeuverBonus)
        assertEquals(baseline.combatManeuverDefense + 1, enlarged.combatManeuverDefense)
        assertEquals(baseline.skills.getValue("stealth").total - 5, enlarged.skills.getValue("stealth").total)
    }

    @Test
    fun `beast form melds equipment and produces transformed natural attacks`() {
        val bear = computeCharacterSheet(
            character(
                transformationId = "beast_shape_brown_bear",
                equipment = listOf(EquipmentEntry(itemId = "breastplate", equipped = true)),
            ),
            rules,
        )

        assertEquals("Beast Shape: Brown Bear", bear.activeTransformationName)
        assertEquals(Size.LARGE, bear.effectiveSize)
        assertEquals(14, bear.abilityScores[Ability.STR])
        assertEquals(8, bear.abilityScores[Ability.DEX])
        assertEquals(12, bear.armorClass.normal) // 10 -1 Dex -1 size +4 natural armor; breastplate melded
        assertEquals(4, bear.combatManeuverBonus)
        assertTrue(bear.equipmentMelded)
        assertEquals(2, bear.naturalAttacks.size)
        val bite = bear.naturalAttacks.first { it.name == "Bite" }
        val claws = bear.naturalAttacks.first { it.name == "Claw" }
        assertEquals(1, bite.count)
        assertEquals("1d8", bite.damage)
        assertEquals(2, bite.attackBonus)
        assertEquals(2, claws.count)
        assertEquals("1d6", claws.damage)
    }

    @Test
    fun `dragon secondary attacks use minus five and half Strength damage`() {
        val dragon = computeCharacterSheet(character("form_of_the_dragon_i"), rules)
        val bite = dragon.naturalAttacks.first { it.name == "Bite" }
        val wing = dragon.naturalAttacks.first { it.name == "Wing" }

        assertEquals(NaturalAttackRole.PRIMARY, bite.role)
        assertEquals(NaturalAttackRole.SECONDARY, wing.role)
        assertEquals(bite.attackBonus - 5, wing.attackBonus)
        assertEquals(2, bite.damageBonus)
        assertEquals(1, wing.damageBonus)
    }

    @Test
    fun `templates stack independently from the single active form`() {
        val transformed = computeCharacterSheet(
            character("beast_shape_wolf", templates = setOf("advanced_template")),
            rules,
        )

        assertEquals(listOf("Advanced Creature"), transformed.appliedTemplateNames)
        assertEquals(16, transformed.abilityScores[Ability.STR]) // advanced +4 and wolf form +2
        assertEquals("Beast Shape: Wolf", transformed.activeTransformationName)
        assertEquals(14, transformed.armorClass.normal) // Dex +2, natural armor uses highest +2, size 0
    }

    @Test
    fun `size shifts clamp at valid creature size boundaries`() {
        assertEquals(Size.FINE, shiftSize(Size.FINE, -10))
        assertEquals(Size.COLOSSAL, shiftSize(Size.COLOSSAL, 10))
        assertEquals(Size.HUGE, shiftSize(Size.MEDIUM, 2))
    }

    @Test
    fun `legacy character JSON defaults to original form with no templates`() {
        val original = character()
        val encoded = Json.encodeToString(Character.serializer(), original)
            .replace(",\"appliedTemplateIds\":[]", "")
            .replace(",\"activeTransformation\":null", "")
        val restored = Json.decodeFromString(Character.serializer(), encoded)

        assertTrue(restored.appliedTemplateIds.isEmpty())
        assertEquals(null, restored.activeTransformation)
        assertFalse(computeCharacterSheet(restored, rules).equipmentMelded)
    }
}

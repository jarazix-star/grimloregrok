package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.DamageReduction
import com.grimlore.app.model.EnergyType
import com.grimlore.app.model.EquipmentEntry
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import org.junit.Assert.assertEquals
import org.junit.Test

class DefensiveStatsTest {
    private val rules = defaultRulesDatabase()

    private fun character(
        raceId: String = "human",
        equipment: List<EquipmentEntry> = emptyList(),
        classId: String = "fighter",
        classLevel: Int = 1,
    ) = Character(
        id = "defence-test",
        name = "Defence Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = raceId,
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
        levels = (1..classLevel).map { CharacterLevel(level = it, classId = classId) },
        equipment = equipment,
    )

    @Test
    fun `energy resistance armor ability uses its selected energy and tier`() {
        val sheet = computeCharacterSheet(
            character(
                equipment = listOf(
                    EquipmentEntry(
                        itemId = "studded_leather",
                        equipped = true,
                        specialAbilityIds = setOf("energy_resistance_improved"),
                        specialAbilityEnergyTypes = mapOf("energy_resistance_improved" to EnergyType.COLD),
                    ),
                ),
            ),
            rules,
        )

        assertEquals(20, sheet.energyResistances[EnergyType.COLD])
        assertEquals(null, sheet.energyResistances[EnergyType.FIRE])
    }

    @Test
    fun `overlapping resistance uses the highest value rather than stacking`() {
        val sheet = computeCharacterSheet(
            character(
                raceId = "ifrit",
                equipment = listOf(
                    EquipmentEntry(
                        itemId = "studded_leather",
                        equipped = true,
                        specialAbilityIds = setOf("energy_resistance"),
                        specialAbilityEnergyTypes = mapOf("energy_resistance" to EnergyType.FIRE),
                    ),
                ),
            ),
            rules,
        )

        assertEquals(10, sheet.energyResistances[EnergyType.FIRE])
    }

    @Test
    fun `racial energy resistances feed the same sheet model`() {
        val sheet = computeCharacterSheet(character(raceId = "aasimar"), rules)

        assertEquals(5, sheet.energyResistances[EnergyType.ACID])
        assertEquals(5, sheet.energyResistances[EnergyType.COLD])
        assertEquals(5, sheet.energyResistances[EnergyType.ELECTRICITY])
    }

    @Test
    fun `invulnerability armor ability grants DR five magic`() {
        val sheet = computeCharacterSheet(
            character(
                equipment = listOf(
                    EquipmentEntry(
                        itemId = "studded_leather",
                        equipped = true,
                        specialAbilityIds = setOf("invulnerability"),
                    ),
                ),
            ),
            rules,
        )

        assertEquals(listOf(DamageReduction(5, "magic")), sheet.damageReductions)
    }

    @Test
    fun `distinct DR clauses coexist while duplicate clauses take the highest`() {
        val sheet = computeCharacterSheet(
            character(
                equipment = listOf(
                    EquipmentEntry(
                        itemId = "studded_leather",
                        equipped = true,
                        customModifiers = listOf(
                            StatModifier(StatTarget.DAMAGE_REDUCTION, 2, descriptor = "silver"),
                            StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "silver"),
                            StatModifier(StatTarget.DAMAGE_REDUCTION, 3, descriptor = "-"),
                        ),
                    ),
                ),
            ),
            rules,
        )

        assertEquals(listOf(DamageReduction(5, "silver"), DamageReduction(3, "-")), sheet.damageReductions)
    }

    @Test
    fun `barbarian damage reduction progression feeds defenses`() {
        val seventh = computeCharacterSheet(character(classId = "barbarian", classLevel = 7), rules)
        val nineteenth = computeCharacterSheet(character(classId = "barbarian", classLevel = 19), rules)

        assertEquals(listOf(DamageReduction(1, "-")), seventh.damageReductions)
        assertEquals(listOf(DamageReduction(5, "-")), nineteenth.damageReductions)
    }

    @Test
    fun `monk perfect self feeds defenses`() {
        val sheet = computeCharacterSheet(character(classId = "monk", classLevel = 20), rules)

        assertEquals(listOf(DamageReduction(10, "chaotic")), sheet.damageReductions)
    }
}

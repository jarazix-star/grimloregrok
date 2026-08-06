package com.grimlore.app.engine

import com.grimlore.app.content.CORE_WEAPON_SELECTION_PREFIX
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.ItemDef
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CoreMechanicsPassTest {
    private val rules = defaultRulesDatabase()

    private fun character(
        classId: String,
        levels: Int,
        feats: List<FeatChoice> = emptyList(),
        skillRanks: Map<String, Int> = emptyMap(),
        archetypeId: String? = null,
        strength: Int = 10,
        dexterity: Int = 18,
        constitution: Int = 14,
    ) = Character(
        id = "core-pass-$classId-$levels",
        name = "Core Pass",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            Ability.entries.associateWith { ability ->
                when (ability) {
                    Ability.STR -> strength
                    Ability.DEX -> dexterity
                    Ability.CON -> constitution
                    else -> 10
                }
            },
        ),
        levels = (1..levels).map { level ->
            CharacterLevel(
                level = level,
                classId = classId,
                archetypeIds = if (level == 1 && archetypeId != null) setOf(archetypeId) else emptySet(),
                featChoices = if (level == 1) feats else emptyList(),
                skillRanks = if (level == 1) skillRanks else emptyMap(),
            )
        },
    )

    @Test
    fun `ordinary weapon choices drive proficiency focus specialization critical and finesse math`() {
        val longsword = rules.items.values.filterIsInstance<ItemDef.Weapon>().first { it.name == "Longsword" }
        val rapier = rules.items.values.filterIsInstance<ItemDef.Weapon>().first { it.name == "Rapier" }
        val longswordOption = "$CORE_WEAPON_SELECTION_PREFIX${longsword.id}"
        val feats = listOf(
            FeatChoice(FeatSlotType.REGULAR, "martial_weapon_proficiency", longswordOption),
            FeatChoice(FeatSlotType.BONUS, "weapon_focus", longswordOption),
            FeatChoice(FeatSlotType.CLASS_GRANTED, "greater_weapon_focus", longswordOption),
            FeatChoice(FeatSlotType.BONUS, "weapon_specialization", longswordOption),
            FeatChoice(FeatSlotType.REGULAR, "greater_weapon_specialization", longswordOption),
            FeatChoice(FeatSlotType.REGULAR, "improved_critical", longswordOption),
            FeatChoice(FeatSlotType.REGULAR, "weapon_finesse"),
        )
        val character = character("wizard", 12, feats)
        val sheet = computeCharacterSheet(character, rules)

        assertTrue(longsword.id in sheet.specificWeaponProficiencyIds)
        assertTrue(elephantIsProficientWithWeapon(character, sheet, longsword, rules))
        assertEquals(
            ElephantWeaponGroupBonuses(attack = 2, damage = 4, doublesCriticalRange = true),
            elephantWeaponGroupBonuses(character, longsword, rules),
        )
        assertEquals(Ability.DEX, elephantWeaponAttackAbility(rapier, 0, 4, false, hasWeaponFinesse = true))
    }

    @Test
    fun `defensive combat training uses total hit dice in CMD`() {
        val baseline = character("wizard", 10)
        val trained = character(
            "wizard",
            10,
            listOf(FeatChoice(FeatSlotType.REGULAR, "defensive_combat_training")),
        )

        assertEquals(
            5,
            computeCharacterSheet(trained, rules).combatManeuverDefense -
                computeCharacterSheet(baseline, rules).combatManeuverDefense,
        )
    }

    @Test
    fun `paired skill feats scale from two to four at ten ranks`() {
        val nineRanks = character(
            "fighter", 10,
            listOf(FeatChoice(FeatSlotType.REGULAR, "alertness")),
            skillRanks = mapOf("perception" to 9),
        )
        val tenRanks = nineRanks.copy(
            levels = nineRanks.levels.mapIndexed { index, level ->
                if (index == 0) level.copy(skillRanks = mapOf("perception" to 10)) else level
            },
        )
        val noFeat = nineRanks.copy(levels = nineRanks.levels.map { it.copy(featChoices = emptyList()) })

        assertEquals(2, computeCharacterSheet(nineRanks, rules).skills.getValue("perception").total -
            computeCharacterSheet(noFeat, rules).skills.getValue("perception").total)
        assertEquals(4, computeCharacterSheet(tenRanks, rules).skills.getValue("perception").total -
            computeCharacterSheet(noFeat, rules).skills.getValue("perception").total - 1)
    }

    @Test
    fun `extra rage expands the tracked core pool`() {
        val baseline = character("barbarian", 5)
        val extra = character(
            "barbarian", 5,
            listOf(FeatChoice(FeatSlotType.REGULAR, "extra_rage")),
        )
        val baselineSheet = computeCharacterSheet(baseline, rules)
        val extraSheet = computeCharacterSheet(extra, rules)
        val basePool = computeTrackedResourceDefinitions(baseline, baselineSheet, rules)
            .single { it.id == "barbarian_rage" }
        val extraPool = computeTrackedResourceDefinitions(extra, extraSheet, rules)
            .single { it.id == "barbarian_rage" }

        assertEquals(6, extraPool.maximum - basePool.maximum)
    }

    @Test
    fun `archetype passive recovery respects the granted feature level`() {
        val levelOne = character("fighter", 1, archetypeId = "fighter_archer")
        val levelTwo = character("fighter", 2, archetypeId = "fighter_archer")
        val ordinaryTwo = character("fighter", 2)

        assertEquals(
            computeCharacterSheet(ordinaryTwo, rules).skills.getValue("perception").total,
            computeCharacterSheet(levelOne, rules).skills.getValue("perception").total,
        )
        assertEquals(
            1,
            computeCharacterSheet(levelTwo, rules).skills.getValue("perception").total -
                computeCharacterSheet(ordinaryTwo, rules).skills.getValue("perception").total,
        )
    }
}

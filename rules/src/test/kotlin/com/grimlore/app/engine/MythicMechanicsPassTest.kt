package com.grimlore.app.engine

import com.grimlore.app.content.CORE_WEAPON_SELECTION_POOL
import com.grimlore.app.content.CORE_WEAPON_SELECTION_PREFIX
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.EquipmentEntry
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.HandSlot
import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.MythicTierChoice
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MythicMechanicsPassTest {
    private val rules = defaultRulesDatabase()

    private fun character(
        classId: String,
        levels: Int,
        feats: List<FeatChoice>,
        mythicFeats: Map<Int, Pair<String, String?>>,
    ) = Character(
        id = "mythic-mechanics-pass",
        name = "Mythic Mechanics Pass",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { ability ->
            when (ability) {
                Ability.STR -> 10
                Ability.DEX -> 18
                Ability.CON -> 14
                else -> 12
            }
        }),
        levels = (1..levels).map { level ->
            CharacterLevel(
                level = level,
                classId = classId,
                featChoices = if (level == 1) feats else emptyList(),
            )
        },
        mythicTiers = (1..(mythicFeats.keys.maxOrNull() ?: 1)).map { tier ->
            val choice = mythicFeats[tier]
            MythicTierChoice(
                tier = tier,
                pathId = "champion",
                mythicFeatChoice = choice?.first,
                mythicFeatOptionId = choice?.second,
            )
        },
    )

    @Test
    fun `ordinary mythic weapon feats select one weapon and affect only that weapon`() {
        val longsword = rules.items.values.filterIsInstance<ItemDef.Weapon>().first { it.name == "Longsword" }
        val dagger = rules.items.values.filterIsInstance<ItemDef.Weapon>().first { it.name == "Dagger" }
        val option = "$CORE_WEAPON_SELECTION_PREFIX${longsword.id}"
        val character = character(
            classId = "fighter",
            levels = 12,
            feats = listOf(
                FeatChoice(FeatSlotType.REGULAR, "weapon_focus", option),
                FeatChoice(FeatSlotType.BONUS, "greater_weapon_focus", option),
                FeatChoice(FeatSlotType.CLASS_GRANTED, "weapon_specialization", option),
            ),
            mythicFeats = mapOf(
                1 to ("mythic_weapon_focus" to option),
                3 to ("mythic_weapon_specialization" to option),
            ),
        )

        assertEquals(CORE_WEAPON_SELECTION_POOL, rules.feats.getValue("mythic_weapon_focus").selectionPoolId)
        assertEquals(ElephantWeaponGroupBonuses(attack = 4, damage = 3), elephantWeaponGroupBonuses(character, longsword, rules))
        assertEquals(ElephantWeaponGroupBonuses(), elephantWeaponGroupBonuses(character, dagger, rules))
        assertTrue(computeMythicFeatPrerequisiteViolations(character, rules).isEmpty())
    }

    @Test
    fun `mythic extra rage expands the pool and advertises its recovery action`() {
        val core = character(
            "barbarian", 5,
            feats = listOf(FeatChoice(FeatSlotType.REGULAR, "extra_rage")),
            mythicFeats = emptyMap(),
        )
        val mythic = character(
            "barbarian", 5,
            feats = listOf(FeatChoice(FeatSlotType.REGULAR, "extra_rage")),
            mythicFeats = mapOf(1 to ("mythic_hh_feat_extra_rage" to null)),
        )
        val corePool = computeTrackedResourceDefinitions(core, computeCharacterSheet(core, rules), rules)
            .single { it.id == "barbarian_rage" }
        val mythicPool = computeTrackedResourceDefinitions(mythic, computeCharacterSheet(mythic, rules), rules)
            .single { it.id == "barbarian_rage" }

        assertEquals(8, mythicPool.maximum - corePool.maximum)
        assertTrue(mythicPool.recoveryText.contains("regain 2 spent rounds"))
    }

    @Test
    fun `mythic weapon finesse uses dexterity for melee damage`() {
        val rapier = rules.items.values.filterIsInstance<ItemDef.Weapon>().first { it.name == "Rapier" }
        val character = character(
            "fighter", 1,
            feats = listOf(FeatChoice(FeatSlotType.REGULAR, "weapon_finesse")),
            mythicFeats = mapOf(1 to ("mythic_weapon_finesse" to null)),
        )

        assertEquals(4, mythicWeaponFinesseDamageBonus(character, rapier, 0, 4, HandSlot.MAIN))
        assertEquals(6, mythicWeaponFinesseDamageBonus(character, rapier, 0, 4, HandSlot.BOTH))
    }

    @Test
    fun `mythic armor proficiency adds half mundane armor to CMD`() {
        val baseline = character(
            "fighter", 1,
            feats = listOf(FeatChoice(FeatSlotType.REGULAR, "armor_proficiency_heavy")),
            mythicFeats = emptyMap(),
        ).copy(equipment = listOf(EquipmentEntry("full_plate", equipped = true)))
        val mythic = baseline.copy(
            mythicTiers = listOf(
                MythicTierChoice(
                    tier = 1,
                    pathId = "guardian",
                    mythicFeatChoice = "mythic_rgg_feat_armor_proficiency_heavy",
                ),
            ),
        )

        assertEquals(
            4,
            computeCharacterSheet(mythic, rules).combatManeuverDefense -
                computeCharacterSheet(baseline, rules).combatManeuverDefense,
        )
    }

    @Test
    fun `agile maneuvers and its mythic feat calculate dexterity then both abilities`() {
        val base = character(
            "fighter", 4,
            feats = listOf(FeatChoice(FeatSlotType.REGULAR, "combat_agile_maneuvers_combat")),
            mythicFeats = emptyMap(),
        ).let { character ->
            character.copy(baseAbilityScores = AbilityScores(character.baseAbilityScores.values + (Ability.STR to 14)))
        }
        val mythic = base.copy(
            mythicTiers = (1..5).map { tier ->
                MythicTierChoice(
                    tier = tier,
                    pathId = "champion",
                    mythicFeatChoice = if (tier == 5) "mythic_hh_feat_agile_maneuvers" else null,
                )
            },
        )
        val noFeat = base.copy(levels = base.levels.map { it.copy(featChoices = emptyList()) })

        assertEquals(2, computeCharacterSheet(base, rules).combatManeuverBonus - computeCharacterSheet(noFeat, rules).combatManeuverBonus)
        assertEquals(2, computeCharacterSheet(mythic, rules).combatManeuverBonus - computeCharacterSheet(base, rules).combatManeuverBonus)
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.SavingThrow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ClassSelectionMechanicsTest {
    private val rules = defaultRulesDatabase()

    private fun character(
        classId: String,
        levels: Int,
        scores: Map<Ability, Int> = Ability.entries.associateWith { 10 },
        selections: Map<Int, Map<String, Map<String, Int>>> = emptyMap(),
    ) = Character(
        id = "selection-test-$classId",
        name = "Selection Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(scores),
        levels = (1..levels).map { level ->
            CharacterLevel(level, classId, selections = selections[level].orEmpty())
        },
    )

    @Test
    fun `every class choice slot resolves to a populated option pool`() {
        val grants = rules.classes.values.flatMap { it.selectionGrantsByLevel.values }.flatten()
        assertTrue(grants.isNotEmpty())
        for (grant in grants) {
            assertTrue(
                "No options for ${grant.selectionKey}: ${grant.optionPoolIds}",
                rules.selectableOptions.values.any { it.poolId in grant.optionPoolIds },
            )
            assertTrue("Invalid pick count for ${grant.selectionKey}", grant.count > 0)
        }
        val missingGrantedSpells = rules.selectableOptions.values
            .flatMap { it.grantedSpellsByLevel.values }
            .filterNot { it in rules.spells }
            .distinct()
        assertEquals("Every granted spell must resolve to real spell content", emptyList<String>(), missingGrantedSpells)
    }

    @Test
    fun `cleric must choose exactly two legal domains`() {
        val valid = character(
            "cleric", 1,
            selections = mapOf(1 to mapOf("cleric_domain" to mapOf("domain_air" to 1, "domain_fire" to 1))),
        )
        assertTrue(computeSelectionViolations(valid, rules).isEmpty())

        val incomplete = character(
            "cleric", 1,
            selections = mapOf(1 to mapOf("cleric_domain" to mapOf("domain_air" to 1))),
        )
        assertTrue(computeSelectionViolations(incomplete, rules).any { "requires 2" in it.message })
    }

    @Test
    fun `witch major and grand hex level gates are enforced`() {
        val illegalMajor = character(
            "witch", 1,
            selections = mapOf(1 to mapOf("witch_hex_pick" to mapOf("witch_major_hex_agony" to 1))),
        )
        val violations = computeSelectionViolations(illegalMajor, rules)
        assertTrue(violations.any { "not legal" in it.message || "unmet prerequisites" in it.message })

        val grand = rules.selectableOptions.getValue("witch_grand_hex_death_curse")
        assertTrue(grand.prerequisites.any { it is com.grimlore.app.model.Prerequisite.HasClassLevel && it.level == 18 })
    }

    @Test
    fun `rogue talent dependencies and fixed bonus feat work`() {
        val finesse = character(
            "rogue", 2,
            selections = mapOf(2 to mapOf("rogue_talent_pick" to mapOf("rogue_talent_finesse_rogue" to 1))),
        )
        assertTrue("weapon_finesse" in computeCharacterSheet(finesse, rules).feats)

        val majorWithoutMinor = character(
            "rogue", 2,
            selections = mapOf(2 to mapOf("rogue_talent_pick" to mapOf("rogue_talent_major_magic" to 1))),
        )
        assertTrue(computeSelectionViolations(majorWithoutMinor, rules).any { "unmet prerequisites" in it.message })
    }

    @Test
    fun `alchemist dependencies and passive grand discovery modifier work`() {
        val invalid = character(
            "alchemist", 16,
            selections = mapOf(16 to mapOf("alchemist_discovery_pick" to mapOf("alchemist_discovery_eternal_potion" to 1))),
        )
        assertTrue(computeSelectionViolations(invalid, rules).any { it.optionId == "alchemist_discovery_eternal_potion" })

        val awakened = character(
            "alchemist", 20,
            selections = mapOf(
                20 to mapOf(
                    "alchemist_discovery_pick" to mapOf("alchemist_discovery_acid_bomb" to 1, "alchemist_discovery_frost_bomb" to 1),
                    "alchemist_grand_discovery_pick" to mapOf("alchemist_grand_discovery_awakened_intellect" to 1),
                ),
            ),
        )
        assertEquals(12, computeCharacterSheet(awakened, rules).abilityScores[Ability.INT])
    }

    @Test
    fun `oracle mystery grants class skills and rejects another mysterys revelation`() {
        val battleOracle = character(
            "oracle", 1,
            selections = mapOf(
                1 to mapOf(
                    "oracle_mystery_pick" to mapOf("oracle_mystery_battle" to 1),
                    "oracle_curse_pick" to mapOf("oracle_curse_clouded_vision" to 1),
                    "oracle_revelation_pick" to mapOf("oracle_revelation_battle_skill_at_arms" to 1),
                ),
            ),
        )
        assertTrue(computeCharacterSheet(battleOracle, rules).skills.getValue("perception").isClassSkill)

        val wrongRevelation = battleOracle.copy(
            levels = listOf(
                battleOracle.levels.single().copy(
                    selections = battleOracle.levels.single().selections +
                        ("oracle_revelation_pick" to mapOf("oracle_revelation_waves_water_sight" to 1)),
                ),
            ),
        )
        assertTrue(computeSelectionViolations(wrongRevelation, rules).any { "selected parent" in it.message })
    }

    @Test
    fun `changing oracle mystery removes incompatible revelations`() {
        val original = character(
            "oracle", 1,
            selections = mapOf(
                1 to mapOf(
                    "oracle_mystery_pick" to mapOf("oracle_mystery_battle" to 1),
                    "oracle_curse_pick" to mapOf("oracle_curse_clouded_vision" to 1),
                    "oracle_revelation_pick" to mapOf("oracle_revelation_battle_skill_at_arms" to 1),
                ),
            ),
        )
        val changed = original.copy(
            levels = listOf(
                original.levels.single().copy(
                    selections = original.levels.single().selections +
                        ("oracle_mystery_pick" to mapOf("oracle_mystery_waves" to 1)),
                ),
            ),
        )
        val sanitized = sanitizeDependentSelections(changed, rules)
        assertTrue(sanitized.levels.single().selections.getValue("oracle_revelation_pick").isEmpty())
    }

    @Test
    fun `oracle passive revelations substitute charisma and scale intelligence`() {
        val scores = Ability.entries.associateWith { 10 }.toMutableMap().apply {
            this[Ability.DEX] = 8
            this[Ability.CHA] = 18
        }
        val sidestep = character(
            "oracle", 7, scores,
            selections = mapOf(1 to mapOf("oracle_revelation_pick" to mapOf("oracle_revelation_lore_sidestep_secret" to 1))),
        )
        val sidestepSheet = computeCharacterSheet(sidestep, rules)
        assertEquals(14, sidestepSheet.armorClass.normal)
        assertEquals(6, sidestepSheet.savingThrows.getValue(SavingThrow.REFLEX))

        val acuity = character(
            "oracle", 19,
            selections = mapOf(7 to mapOf("oracle_revelation_pick" to mapOf("oracle_revelation_lore_mental_acuity" to 1))),
        )
        assertEquals(15, computeCharacterSheet(acuity, rules).abilityScores[Ability.INT])
    }

    @Test
    fun `oracle curses apply their always on penalties with curse level scaling`() {
        val lame = character(
            "oracle", 1,
            selections = mapOf(1 to mapOf("oracle_curse_pick" to mapOf("oracle_curse_lame" to 1))),
        )
        assertEquals(20, computeCharacterSheet(lame, rules).speed)

        val deafOne = character(
            "oracle", 1,
            selections = mapOf(1 to mapOf("oracle_curse_pick" to mapOf("oracle_curse_deaf" to 1))),
        )
        assertEquals(-4, computeCharacterSheet(deafOne, rules).initiative)

        val deafTen = character(
            "oracle", 10,
            selections = mapOf(1 to mapOf("oracle_curse_pick" to mapOf("oracle_curse_deaf" to 1))),
        )
        assertEquals(0, computeCharacterSheet(deafTen, rules).initiative)

        val wasting = character(
            "oracle", 1,
            selections = mapOf(1 to mapOf("oracle_curse_pick" to mapOf("oracle_curse_wasting" to 1))),
        )
        val wastingSheet = computeCharacterSheet(wasting, rules)
        assertEquals(-4, wastingSheet.skills.getValue("diplomacy").total)
        assertEquals(0, wastingSheet.skills.getValue("intimidate").total)
    }

    @Test
    fun `fighter weapon training advances earlier groups and requires a new group`() {
        val fighter = character(
            "fighter", 17,
            selections = mapOf(
                5 to mapOf("fighter_weapon_training_group" to mapOf("axes" to 1)),
                9 to mapOf("fighter_weapon_training_group" to mapOf("bows" to 1)),
                13 to mapOf("fighter_weapon_training_group" to mapOf("blades_light" to 1)),
                17 to mapOf("fighter_weapon_training_group" to mapOf("hammers" to 1)),
            ),
        )
        assertTrue(computeSelectionViolations(fighter, rules).isEmpty())
        assertEquals(
            mapOf("axes" to 4, "bows" to 3, "blades_light" to 2, "hammers" to 1),
            computeCharacterSheet(fighter, rules).weaponTrainingBonusByGroup,
        )

        val duplicateGroup = character(
            "fighter", 9,
            selections = mapOf(
                5 to mapOf("fighter_weapon_training_group" to mapOf("axes" to 1)),
                9 to mapOf("fighter_weapon_training_group" to mapOf("axes" to 1)),
            ),
        )
        assertTrue(computeSelectionViolations(duplicateGroup, rules).any { "cannot be selected more than once" in it.message })

        val replacedNinthLevelTraining = character(
            "fighter", 13,
            selections = mapOf(
                5 to mapOf("fighter_weapon_training_group" to mapOf("axes" to 1)),
                9 to mapOf("fighter_weapon_training_group" to mapOf("bows" to 1)),
                13 to mapOf("fighter_weapon_training_group" to mapOf("blades_light" to 1)),
            ),
        ).let { base ->
            base.copy(levels = base.levels.map { level ->
                if (level.level == 1) level.copy(archetypeIds = setOf("fighter_devoted_defender_fighter_archetype")) else level
            })
        }
        assertEquals(
            mapOf("axes" to 2, "blades_light" to 1),
            computeCharacterSheet(replacedNinthLevelTraining, rules).weaponTrainingBonusByGroup,
        )
    }

    @Test
    fun `ranger milestones grant a new enemy and a separately assignable increase`() {
        val ranger = character(
            "ranger", 10,
            selections = mapOf(
                1 to mapOf("ranger_favored_enemy" to mapOf("undead" to 1)),
                2 to mapOf(
                    "ranger_combat_style_choice" to mapOf("ranger_combat_style_archery" to 1),
                    "ranger_combat_style_feat_choice" to mapOf("ranger_style_feat_archery_rapid_shot" to 1),
                ),
                3 to mapOf("ranger_favored_terrain" to mapOf("terrain_forest" to 1)),
                4 to mapOf("ranger_hunters_bond" to mapOf("ranger_hunters_bond_companions" to 1)),
                5 to mapOf(
                    "ranger_favored_enemy" to mapOf("humanoid_orc" to 1),
                    "ranger_favored_enemy_increase" to mapOf("undead" to 1),
                ),
                6 to mapOf(
                    "ranger_combat_style_feat_choice" to mapOf("ranger_style_feat_archery_manyshot" to 1),
                ),
                8 to mapOf(
                    "ranger_favored_terrain" to mapOf("terrain_mountain" to 1),
                    "ranger_favored_terrain_increase" to mapOf("terrain_forest" to 1),
                ),
                10 to mapOf(
                    "ranger_favored_enemy" to mapOf("dragon" to 1),
                    "ranger_favored_enemy_increase" to mapOf("dragon" to 1),
                    "ranger_combat_style_feat_choice" to mapOf("ranger_style_feat_archery_pinpoint_targeting" to 1),
                ),
            ),
        )
        assertTrue(computeSelectionViolations(ranger, rules).isEmpty())
        assertEquals(
            mapOf("undead" to 4, "humanoid_orc" to 2, "dragon" to 4),
            computeCharacterSheet(ranger, rules).favoredEnemyBonusByType,
        )
    }

    @Test
    fun `ranger increase must target an acquired enemy and later milestones require both choices`() {
        val invalidTarget = character(
            "ranger", 5,
            selections = mapOf(
                1 to mapOf("ranger_favored_enemy" to mapOf("undead" to 1)),
                5 to mapOf(
                    "ranger_favored_enemy" to mapOf("humanoid_orc" to 1),
                    "ranger_favored_enemy_increase" to mapOf("dragon" to 1),
                ),
            ),
        )
        assertTrue(computeSelectionViolations(invalidTarget, rules).any { "must first be selected" in it.message })

        val missingIncrease = character(
            "ranger", 5,
            selections = mapOf(
                1 to mapOf("ranger_favored_enemy" to mapOf("undead" to 1)),
                5 to mapOf("ranger_favored_enemy" to mapOf("humanoid_orc" to 1)),
            ),
        )
        assertTrue(computeSelectionViolations(missingIncrease, rules).any {
            it.selectionKey == "ranger_favored_enemy_increase" && "requires 1 choice" in it.message
        })

        val replacedFavoredEnemy = invalidTarget.copy(levels = invalidTarget.levels.map { level ->
            if (level.level == 1) level.copy(archetypeIds = setOf("ranger_dual_style_ranger")) else level
        })
        assertTrue(computeCharacterSheet(replacedFavoredEnemy, rules).favoredEnemyBonusByType.isEmpty())
    }
}

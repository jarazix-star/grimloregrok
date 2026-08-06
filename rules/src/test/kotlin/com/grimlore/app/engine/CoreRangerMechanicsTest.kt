package com.grimlore.app.engine

import com.grimlore.app.content.RANGER_FAVORED_TERRAIN_INCREASE_SELECTION_KEY
import com.grimlore.app.content.RANGER_FAVORED_TERRAIN_SELECTION_KEY
import com.grimlore.app.content.RangerCombatStyles
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.EquipmentEntry
import com.grimlore.app.model.ModifierCondition
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CoreRangerMechanicsTest {
    private val rules = defaultRulesDatabase()

    private fun ranger(
        level: Int,
        contexts: Set<ModifierCondition> = emptySet(),
        archetypeId: String? = null,
        levelSelections: Map<Int, Map<String, Map<String, Int>>> = emptyMap(),
    ) = Character(
        id = "ranger-$level",
        name = "Core Ranger Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            Ability.entries.associateWith {
                when (it) {
                    Ability.WIS -> 14
                    Ability.CHA -> 8
                    else -> 12
                }
            },
        ),
        levels = (1..level).map { classLevel ->
            CharacterLevel(
                classLevel,
                "ranger",
                archetypeIds = if (classLevel == 1 && archetypeId != null) setOf(archetypeId) else emptySet(),
                selections = levelSelections[classLevel].orEmpty(),
            )
        },
        enabledModifierContexts = contexts,
    )

    @Test
    fun `track wild empathy quarry and master hunter expose their core numbers`() {
        val inactive = computeCharacterSheet(ranger(20), rules)
        val tracking = computeCharacterSheet(ranger(20, setOf(ModifierCondition.TRACKING)), rules)

        assertEquals(10, inactive.rangerTrackBonus)
        assertEquals(19, inactive.rangerWildEmpathyBonus)
        assertEquals(4, inactive.rangerQuarryAttackBonus)
        assertEquals(22, inactive.rangerMasterHunterDc)
        assertEquals(10, tracking.skills.getValue("survival").total - inactive.skills.getValue("survival").total)
        assertTrue(ModifierCondition.TRACKING in inactive.availableModifierContexts)
    }

    @Test
    fun `track grants its published minimum one at first level`() {
        val inactive = computeCharacterSheet(ranger(1), rules)
        val active = computeCharacterSheet(ranger(1, setOf(ModifierCondition.TRACKING)), rules)

        assertEquals(1, inactive.rangerTrackBonus)
        assertEquals(1, active.skills.getValue("survival").total - inactive.skills.getValue("survival").total)
    }

    @Test
    fun `quarry improves from two to four at the published milestones`() {
        assertEquals(0, computeCharacterSheet(ranger(10), rules).rangerQuarryAttackBonus)
        assertEquals(2, computeCharacterSheet(ranger(11), rules).rangerQuarryAttackBonus)
        assertEquals(4, computeCharacterSheet(ranger(19), rules).rangerQuarryAttackBonus)
    }

    @Test
    fun `quarry context modifies attacks and its action exposes targeting rules`() {
        val inactive = computeCharacterSheet(ranger(19), rules)
        val active = computeCharacterSheet(
            ranger(19, setOf(ModifierCondition.AGAINST_QUARRY)),
            rules,
        )
        assertTrue(ModifierCondition.AGAINST_QUARRY in inactive.availableModifierContexts)
        assertEquals(4, active.activeEffectAttackBonus - inactive.activeEffectAttackBonus)

        val improved = inactive.classOptionActions.single { it.id == "ranger_improved_quarry" }
        assertEquals("Free", improved.action)
        assertTrue("Take 20" in improved.effect)
        assertTrue("10 minutes" in improved.effect)
        assertTrue("+4 insight" in improved.effect)

        val ordinary = computeCharacterSheet(ranger(11), rules).classOptionActions
            .single { it.id == "ranger_quarry" }
        assertEquals("Standard", ordinary.action)
        assertTrue("Take 10" in ordinary.effect)
        assertTrue("1 hour" in ordinary.effect)
    }

    @Test
    fun `master hunter resolver uses wisdom and preserves per-type limits`() {
        val action = computeCharacterSheet(ranger(20), rules).classOptionActions
            .single { it.id == "ranger_master_hunter" }
        assertEquals(22, action.saveDc)
        assertTrue("nonlethal damage equal to its current HP" in action.effect)
        assertTrue("Once/day per favored-enemy type" in action.effect)
        assertTrue("once/24 hours" in action.effect)

        val bountyHunter = computeCharacterSheet(
            ranger(20, archetypeId = "ranger_bounty_hunter_ranger_archetype"),
            rules,
        )
        assertNull(bountyHunter.classOptionActions.firstOrNull {
            it.id in setOf("ranger_quarry", "ranger_improved_quarry", "ranger_master_hunter")
        })
        assertTrue(ModifierCondition.AGAINST_QUARRY !in bountyHunter.availableModifierContexts)
    }

    @Test
    fun `archetype replacement suppresses track and wild empathy consumers`() {
        val sheet = computeCharacterSheet(
            ranger(20, setOf(ModifierCondition.TRACKING), archetypeId = "ranger_yojimbo"),
            rules,
        )

        assertEquals(0, sheet.rangerTrackBonus)
        assertEquals(0, sheet.rangerWildEmpathyBonus)
        assertTrue(ModifierCondition.TRACKING !in sheet.availableModifierContexts)
    }

    @Test
    fun `favored terrain catalog and grants are registered`() {
        assertTrue(rules.selectableOptions.containsKey("terrain_forest"))
        assertTrue(rules.selectableOptions.containsKey("ranger_combat_style_archery"))
        assertTrue(rules.selectableOptions.containsKey("ranger_style_feat_archery_rapid_shot"))
        assertEquals(7, RangerCombatStyles.styles.size)
        val missingStyleFeatIds = RangerCombatStyles.styleFeats
            .flatMap { it.grantedFeatIds }
            .filterNot(rules.feats::containsKey)
            .distinct()
        assertTrue("Missing ranger style feat definitions: $missingStyleFeatIds", missingStyleFeatIds.isEmpty())
        val rangerClass = rules.classes.getValue("ranger")
        assertTrue(rangerClass.selectionGrantsByLevel[3].orEmpty().any { it.selectionKey == RANGER_FAVORED_TERRAIN_SELECTION_KEY })
        assertTrue(rangerClass.selectionGrantsByLevel[3].orEmpty().none { it.selectionKey == RANGER_FAVORED_TERRAIN_INCREASE_SELECTION_KEY })
        assertTrue(rangerClass.selectionGrantsByLevel[8].orEmpty().any { it.selectionKey == RANGER_FAVORED_TERRAIN_INCREASE_SELECTION_KEY })
        assertTrue(rangerClass.selectionGrantsByLevel[2].orEmpty().any { it.selectionKey == RangerCombatStyles.STYLE_SELECTION })
        assertTrue(rangerClass.selectionGrantsByLevel[6].orEmpty().any { it.selectionKey == RangerCombatStyles.FEAT_SELECTION })
    }

    @Test
    fun `favored terrain bonuses acquire and increase like favored enemy`() {
        val character = ranger(
            level = 8,
            levelSelections = mapOf(
                3 to mapOf(RANGER_FAVORED_TERRAIN_SELECTION_KEY to mapOf("terrain_forest" to 1)),
                8 to mapOf(
                    RANGER_FAVORED_TERRAIN_SELECTION_KEY to mapOf("terrain_mountain" to 1),
                    RANGER_FAVORED_TERRAIN_INCREASE_SELECTION_KEY to mapOf("terrain_forest" to 1),
                ),
            ),
        )
        val bonuses = RangerEngine.favoredTerrainBonuses(character)
        assertEquals(4, bonuses["terrain_forest"])
        assertEquals(2, bonuses["terrain_mountain"])
        assertEquals(4, RangerEngine.activeFavoredTerrainBonus(character))

        val inactive = computeCharacterSheet(character, rules)
        assertEquals(mapOf("terrain_forest" to 4, "terrain_mountain" to 2), inactive.favoredTerrainBonusByType)
        assertTrue(ModifierCondition.IN_FAVORED_TERRAIN in inactive.availableModifierContexts)

        val active = computeCharacterSheet(
            character.copy(enabledModifierContexts = setOf(ModifierCondition.IN_FAVORED_TERRAIN)),
            rules,
        )
        // Initiative base is Dex mod (+1 for 12 Dex); terrain adds +4.
        assertEquals(inactive.initiative + 4, active.initiative)
        assertEquals(
            4,
            active.skills.getValue("stealth").total - inactive.skills.getValue("stealth").total,
        )
    }

    @Test
    fun `combat style selection grants feats without normal prerequisites`() {
        val character = ranger(
            level = 2,
            levelSelections = mapOf(
                2 to mapOf(
                    RangerCombatStyles.STYLE_SELECTION to mapOf("ranger_combat_style_archery" to 1),
                    RangerCombatStyles.FEAT_SELECTION to mapOf("ranger_style_feat_archery_rapid_shot" to 1),
                ),
            ),
        )
        val sheet = computeCharacterSheet(character, rules)
        assertEquals("ranger_combat_style_archery", sheet.rangerCombatStyleId)
        assertTrue("rapid_shot" in sheet.feats)
        assertNotNull(rules.selectableOptions["ranger_style_feat_archery_rapid_shot"])

        val armored = computeCharacterSheet(
            character.copy(equipment = listOf(EquipmentEntry("full_plate", equipped = true))),
            rules,
        )
        assertTrue("rapid_shot" !in armored.feats)
    }
}

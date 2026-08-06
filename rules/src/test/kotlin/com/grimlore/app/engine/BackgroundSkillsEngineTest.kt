package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.CustomSkillCategory
import com.grimlore.app.model.CustomSkillDefinition
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BackgroundSkillsEngineTest {
    private val rules = defaultRulesDatabase()

    private fun character(
        enabled: Boolean = true,
        customSkills: List<CustomSkillDefinition> = emptyList(),
        levels: List<CharacterLevel> = listOf(CharacterLevel(1, "wizard")),
    ) = Character(
        id = "background-skills",
        name = "Background Skills",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { if (it == Ability.INT) 14 else 10 }),
        backgroundSkillsEnabled = enabled,
        customSkills = customSkills,
        levels = levels,
    )

    @Test
    fun `background rules grant exactly two separate ranks per level without first-level multiplication`() {
        val build = character(
            levels = listOf(
                CharacterLevel(1, "wizard", backgroundSkillRanks = mapOf("appraise" to 1, "craft" to 1)),
                CharacterLevel(2, "wizard", backgroundSkillRanks = mapOf("profession" to 1)),
            ),
        )

        val report = computeSkillBudgetReport(build, rules)

        assertEquals(listOf(5, 5), report.levelBudgets.map { it.pointsAvailable })
        assertEquals(listOf(2, 2), report.levelBudgets.map { it.backgroundPointsAvailable })
        assertEquals(listOf(2, 1), report.levelBudgets.map { it.backgroundPointsSpent })
        assertTrue(report.overspentLevels.isEmpty())
    }

    @Test
    fun `background pool rejects adventuring skills and rank cap combines both pools`() {
        val build = character(
            levels = listOf(
                CharacterLevel(
                    1,
                    "wizard",
                    skillRanks = mapOf("appraise" to 1),
                    backgroundSkillRanks = mapOf("appraise" to 1, "perception" to 1),
                ),
            ),
        )

        val report = computeSkillBudgetReport(build, rules)

        assertEquals(listOf("perception"), report.invalidBackgroundAllocations.map { it.skillId })
        assertEquals(1, report.rankCapViolations.size)
        assertEquals("appraise", report.rankCapViolations.single().skillId)
        assertEquals(2, report.rankCapViolations.single().ranksSoFar)
    }

    @Test
    fun `enabling converts eligible regular ranks and disabling preserves them`() {
        val original = character(
            enabled = false,
            levels = listOf(
                CharacterLevel(1, "wizard", skillRanks = mapOf("craft" to 1, "knowledge_arcana" to 1)),
            ),
        )

        val enabled = setBackgroundSkillsEnabled(original, true)
        assertEquals(mapOf("knowledge_arcana" to 1), enabled.levels.single().skillRanks)
        assertEquals(mapOf("craft" to 1), enabled.levels.single().backgroundSkillRanks)

        val disabled = setBackgroundSkillsEnabled(enabled, false)
        assertFalse(disabled.backgroundSkillsEnabled)
        assertEquals(mapOf("knowledge_arcana" to 1, "craft" to 1), disabled.levels.single().skillRanks)
        assertTrue(disabled.levels.single().backgroundSkillRanks.isEmpty())
    }

    @Test
    fun `custom Craft Lore Artistry Profession and Knowledge become calculated skills`() {
        val custom = listOf(
            CustomSkillDefinition("custom_craft", CustomSkillCategory.CRAFT, "Clockwork"),
            CustomSkillDefinition("custom_lore", CustomSkillCategory.LORE, "Nysian Gods"),
            CustomSkillDefinition("custom_artistry", CustomSkillCategory.ARTISTRY, "Playwriting"),
            CustomSkillDefinition("custom_profession", CustomSkillCategory.PROFESSION, "Sailor"),
            CustomSkillDefinition(
                "custom_knowledge",
                CustomSkillCategory.KNOWLEDGE,
                "Nightmare Realms",
                knowledgeIsBackground = true,
                alwaysClassSkill = true,
            ),
        )
        val build = character(
            customSkills = custom,
            levels = listOf(
                CharacterLevel(
                    1,
                    "wizard",
                    backgroundSkillRanks = custom.associate { it.id to 1 },
                ),
            ),
        )

        val sheet = computeCharacterSheet(build, rules)

        assertEquals(5, custom.count { it.id in sheet.skills })
        assertEquals(6, sheet.skills.getValue("custom_craft").total) // 1 rank + Int 2 + class 3
        assertEquals(6, sheet.skills.getValue("custom_lore").total)
        assertEquals(6, sheet.skills.getValue("custom_artistry").total)
        assertEquals(4, sheet.skills.getValue("custom_profession").total) // inherits the class's Profession status
        assertEquals(6, sheet.skills.getValue("custom_knowledge").total)
        assertEquals("Artistry (Playwriting)", sheet.skillDefinitions.getValue("custom_artistry").name)
    }

    @Test
    fun `Skill Focus can target a custom specialization`() {
        val custom = CustomSkillDefinition("custom_lore", CustomSkillCategory.LORE, "Pirate Codes")
        val build = character(
            customSkills = listOf(custom),
            levels = listOf(
                CharacterLevel(
                    1,
                    "wizard",
                    backgroundSkillRanks = mapOf(custom.id to 1),
                    featChoices = listOf(
                        FeatChoice(FeatSlotType.REGULAR, "skill_focus", customSkillOptionId(custom.id)),
                    ),
                ),
            ),
        )

        val sheet = computeCharacterSheet(build, rules)

        assertEquals(9, sheet.skills.getValue(custom.id).total)
        assertTrue(computeFeatPrerequisiteViolations(build, rules).isEmpty())
    }

    @Test
    fun `background setting custom definitions and both rank pools survive serialization`() {
        val original = character(
            customSkills = listOf(
                CustomSkillDefinition("custom_lore", CustomSkillCategory.LORE, "Pirate Codes"),
            ),
            levels = listOf(
                CharacterLevel(
                    1,
                    "wizard",
                    skillRanks = mapOf("knowledge_arcana" to 1),
                    backgroundSkillRanks = mapOf("custom_lore" to 1),
                ),
            ),
        )

        val json = Json { ignoreUnknownKeys = true }
        val restored = json.decodeFromString(
            Character.serializer(),
            json.encodeToString(Character.serializer(), original),
        )

        assertTrue(restored.backgroundSkillsEnabled)
        assertEquals(original.customSkills, restored.customSkills)
        assertEquals(original.levels.single().skillRanks, restored.levels.single().skillRanks)
        assertEquals(original.levels.single().backgroundSkillRanks, restored.levels.single().backgroundSkillRanks)
    }
}

package com.grimlore.app.content

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PcgenSkillParityTest {
    @Test
    fun `core knowledge-all classes expose every knowledge skill`() {
        val classes = listOf(
            CorePrestigeClasses.arcaneTrickster,
            CorePrestigeClasses.dragonDisciple,
            CorePrestigeClasses.loremaster,
            CorePrestigeClasses.pathfinderChronicler,
            NpcClasses.aristocrat,
        )

        classes.forEach { classDef ->
            assertTrue(
                "${classDef.name} must treat every Knowledge skill as a class skill",
                classDef.classSkills.containsAll(CoreSkills.knowledgeIds),
            )
        }
    }

    @Test
    fun `duelist class skills match the core table`() {
        assertEquals(
            setOf("acrobatics", "bluff", "escape_artist", "perception", "perform", "sense_motive"),
            CorePrestigeClasses.duelist.classSkills,
        )
    }

    @Test
    fun `nature warden class skills match the advanced players guide table`() {
        assertEquals(
            setOf(
                "handle_animal", "heal", "knowledge_geography", "knowledge_nature", "perception",
                "ride", "sense_motive", "survival", "swim",
            ),
            OtherPrestigeClasses1.all.single { it.id == "nature_warden" }.classSkills,
        )
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.SavingThrow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HybridArchetypeMechanicsIntegrationTest {
    private val rules = defaultRulesDatabase()

    private fun character(
        classId: String,
        level: Int,
        archetypeId: String? = null,
        contexts: Set<ModifierCondition> = emptySet(),
    ) = Character(
        id = "$classId-$level-${archetypeId ?: "base"}",
        name = "Archetype Audit",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
        levels = (1..level).map { classLevel ->
            CharacterLevel(
                level = classLevel,
                classId = classId,
                archetypeIds = if (classLevel == 1 && archetypeId != null) setOf(archetypeId) else emptySet(),
            )
        },
        enabledModifierContexts = contexts,
    )

    private fun skillDelta(classId: String, level: Int, archetypeId: String, skillId: String): Int {
        val baseline = computeCharacterSheet(character(classId, level), rules)
        val selected = computeCharacterSheet(character(classId, level, archetypeId), rules)
        return selected.skills.getValue(skillId).total - baseline.skills.getValue(skillId).total
    }

    @Test
    fun `reviewed bonus feats arrive at their actual archetype levels`() {
        assertTrue("improved_unarmed_strike" in
            computeCharacterSheet(character("bloodrager", 1, "bloodrager_bloody_knuckled_rowdy"), rules).feats)
        assertTrue("improved_unarmed_strike" !in
            computeCharacterSheet(character("hunter", 1, "hunter_treestrider"), rules).feats)
        assertTrue("improved_unarmed_strike" in
            computeCharacterSheet(character("hunter", 2, "hunter_treestrider"), rules).feats)
        assertTrue("craft_magic_arms_and_armor" in
            computeCharacterSheet(character("skald", 7, "skald_war_drummer"), rules).feats)
        assertTrue("shield_focus" in
            computeCharacterSheet(character("warpriest", 1, "warpriest_bulwark"), rules).feats)
    }

    @Test
    fun `second reviewed feat batch preserves each published level gate`() {
        fun feats(classId: String, level: Int, archetypeId: String) =
            computeCharacterSheet(character(classId, level, archetypeId), rules).feats

        assertTrue("improved_overrun" !in feats("brawler", 1, "brawler_living_avalanche"))
        assertTrue("improved_overrun" in feats("brawler", 2, "brawler_living_avalanche"))
        assertTrue("improved_bull_rush" !in feats("brawler", 4, "brawler_living_avalanche"))
        assertTrue("improved_bull_rush" in feats("brawler", 5, "brawler_living_avalanche"))

        assertTrue("improved_sunder" !in feats("investigator", 1, "investigator_demolitionist"))
        assertTrue("improved_sunder" in feats("investigator", 2, "investigator_demolitionist"))
        assertTrue("general_learn_ranger_trap" !in feats("slayer", 5, "slayer_bloody_jake"))
        assertTrue("general_learn_ranger_trap" in feats("slayer", 6, "slayer_bloody_jake"))

        assertTrue("dodge" in feats("swashbuckler", 1, "swashbuckler_courser"))
        assertTrue("spring_attack" !in feats("swashbuckler", 3, "swashbuckler_courser"))
        assertTrue("spring_attack" in feats("swashbuckler", 4, "swashbuckler_courser"))
        assertTrue("improved_shield_bash" in feats("warpriest", 1, "warpriest_shieldbearer"))
    }

    @Test
    fun `malice binder steal training is level gated and context scoped`() {
        val first = computeCharacterSheet(character("investigator", 1, "investigator_malice_binder"), rules)
        val seventh = computeCharacterSheet(character("investigator", 7, "investigator_malice_binder"), rules)
        val eighthOff = computeCharacterSheet(character("investigator", 8, "investigator_malice_binder"), rules)
        val eighthOn = computeCharacterSheet(
            character(
                "investigator",
                8,
                "investigator_malice_binder",
                setOf(ModifierCondition.AGAINST_STEAL),
            ),
            rules,
        )

        assertTrue("combat_improved_steal_combat" in first.feats)
        assertTrue("combat_quick_steal_combat" !in seventh.feats)
        assertTrue("combat_quick_steal_combat" in eighthOff.feats)
        assertEquals(2, eighthOn.combatManeuverBonus - eighthOff.combatManeuverBonus)
        assertTrue(ModifierCondition.AGAINST_STEAL in eighthOff.availableModifierContexts)
    }

    @Test
    fun `tarot student grants psychic sensitivity and its three class skills`() {
        fun withRanks(archetypeId: String?) = character("arcanist", 1, archetypeId).copy(
            levels = listOf(
                CharacterLevel(
                    level = 1,
                    classId = "arcanist",
                    archetypeIds = if (archetypeId == null) emptySet() else setOf(archetypeId),
                    skillRanks = mapOf("diplomacy" to 1, "perception" to 1, "sense_motive" to 1),
                ),
            ),
        )
        val baseline = computeCharacterSheet(withRanks(null), rules)
        val selected = computeCharacterSheet(withRanks("arcanist_tarot_student"), rules)

        assertTrue("general_psychic_sensitivity" in selected.feats)
        listOf("diplomacy", "perception", "sense_motive").forEach { skillId ->
            assertEquals(3, selected.skills.getValue(skillId).total - baseline.skills.getValue(skillId).total)
        }
    }

    @Test
    fun `hag riven scarred hide scales at every published milestone without candidate double count`() {
        listOf(6 to 0, 7 to 1, 10 to 2, 13 to 3, 16 to 4, 19 to 5).forEach { (level, expected) ->
            val baseline = computeCharacterSheet(character("bloodrager", level), rules)
            val selected = computeCharacterSheet(character("bloodrager", level, "bloodrager_hag_riven"), rules)
            assertEquals("level $level normal AC", expected, selected.armorClass.normal - baseline.armorClass.normal)
            assertEquals(
                "level $level flat-footed AC",
                expected,
                selected.armorClass.flatFooted - baseline.armorClass.flatFooted,
            )
        }
    }

    @Test
    fun `relentless inspector keen mind scales perception and will together`() {
        listOf(3 to 1, 9 to 2, 15 to 3).forEach { (level, expected) ->
            val baseline = computeCharacterSheet(character("investigator", level), rules)
            val selected = computeCharacterSheet(
                character("investigator", level, "investigator_relentless_inspector"),
                rules,
            )
            assertEquals(expected, selected.skills.getValue("perception").total - baseline.skills.getValue("perception").total)
            assertEquals(
                expected,
                selected.savingThrows.getValue(SavingThrow.WILL) - baseline.savingThrows.getValue(SavingThrow.WILL),
            )
        }
    }

    @Test
    fun `quick tongued and well hidden use reviewed scaling and skill channels`() {
        assertEquals(1, skillDelta("swashbuckler", 2, "swashbuckler_daring_infiltrator", "bluff"))
        assertEquals(2, skillDelta("swashbuckler", 6, "swashbuckler_daring_infiltrator", "bluff"))
        assertEquals(3, skillDelta("swashbuckler", 10, "swashbuckler_daring_infiltrator", "bluff"))
        assertEquals(2, skillDelta("warpriest", 1, "warpriest_cult_leader", "disguise"))
        assertEquals(2, skillDelta("warpriest", 1, "warpriest_cult_leader", "stealth"))
    }

    @Test
    fun `jinyiwei celestial insight is scoped and scales for enchantments and illusions`() {
        val off = computeCharacterSheet(character("investigator", 18, "investigator_jinyiwei"), rules)
        val enchantment = computeCharacterSheet(
            character(
                "investigator",
                18,
                "investigator_jinyiwei",
                setOf(ModifierCondition.AGAINST_ENCHANTMENT),
            ),
            rules,
        )
        val illusion = computeCharacterSheet(
            character(
                "investigator",
                18,
                "investigator_jinyiwei",
                setOf(ModifierCondition.AGAINST_ILLUSION),
            ),
            rules,
        )

        SavingThrow.entries.forEach { save ->
            assertEquals(6, enchantment.savingThrows.getValue(save) - off.savingThrows.getValue(save))
            assertEquals(6, illusion.savingThrows.getValue(save) - off.savingThrows.getValue(save))
        }
        assertTrue(ModifierCondition.AGAINST_ENCHANTMENT in off.availableModifierContexts)
        assertTrue(ModifierCondition.AGAINST_ILLUSION in off.availableModifierContexts)
    }

    @Test
    fun `runtime registry contains only reviewed declarations with resolvable sources`() {
        assertEquals(16, rules.archetypeMechanics.size)
        rules.archetypeMechanics.forEach { (archetypeId, mechanics) ->
            assertTrue(archetypeId in rules.archetypes)
            assertTrue(mechanics.provenance.isNotBlank())
            assertTrue(mechanics.sourceFeatureIds.isNotEmpty())
            mechanics.grantedFeats.flatMap { it.ids }.forEach { featId -> assertTrue(featId in rules.feats) }
        }
    }
}

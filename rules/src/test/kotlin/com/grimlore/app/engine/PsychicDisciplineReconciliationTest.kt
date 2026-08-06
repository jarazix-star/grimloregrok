package com.grimlore.app.engine

import com.grimlore.app.content.PsychicDisciplines
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.ActiveEffectEntry
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.SavingThrow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PsychicDisciplineReconciliationTest {
    private val rules by lazy { defaultRulesDatabase() }

    private fun psychic(level: Int, discipline: String, cha: Int = 18, wis: Int = 18) = Character(
        id = "psychic-$discipline-$level",
        name = "Psychic Discipline Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith {
            when (it) {
                Ability.CHA -> cha
                Ability.WIS -> wis
                else -> 10
            }
        }),
        levels = (1..level).map { classLevel ->
            CharacterLevel(
                level = classLevel,
                classId = "psychic",
                selections = if (classLevel == 1) mapOf(
                    PsychicDisciplines.DISCIPLINE_SELECTION to mapOf("psychic_discipline_$discipline" to 1),
                ) else emptyMap(),
            )
        },
    )

    @Test
    fun `reconciled discipline spells are distinct and backed by real spell definitions`() {
        val keys = setOf("pain", "enlightenment", "sorrow", "superiority")
        val disciplines = PsychicDisciplines.specs.filter { it.key in keys }
        disciplines.forEach { discipline ->
            assertEquals("${discipline.name} duplicate bonus spell", 9, discipline.bonusSpells.values.toSet().size)
        }
        val missingSpells = disciplines.flatMap { it.bonusSpells.values }.filterNot(rules.spells::containsKey).toSet()
        assertTrue("Missing discipline spells: $missingSpells", missingSpells.isEmpty())
        assertEquals("pain_strike_mass", PsychicDisciplines.specs.single { it.key == "pain" }.bonusSpells.getValue(8))
        assertEquals("acute_senses", PsychicDisciplines.specs.single { it.key == "enlightenment" }.bonusSpells.getValue(1))
        assertEquals("sanctuary", PsychicDisciplines.specs.single { it.key == "sorrow" }.bonusSpells.getValue(1))
        assertEquals("moment_of_greatness", PsychicDisciplines.specs.single { it.key == "superiority" }.bonusSpells.getValue(1))
    }

    @Test
    fun `painful reminder exposes scaling dice and daily use tracker`() {
        val character = psychic(15, "pain")
        val sheet = computeCharacterSheet(character, rules)
        val reminder = sheet.classOptionActions.single { it.id == "psychic_power_pain_painful_reminder" }
        assertEquals("Swift", reminder.action)
        assertEquals("3d6 nonlethal", reminder.damage)
        assertEquals("psychic_power_pain_painful_reminder", reminder.resourceId)
        val resource = resolveTrackedResources(character, sheet, rules)
            .single { it.definition.id == "psychic_power_pain_painful_reminder" }
        assertEquals(7, resource.definition.maximum)
    }

    @Test
    fun `enlightenment and sorrow powers spend the correct pools`() {
        val enlightenment = psychic(13, "enlightenment")
        val enlightenmentSheet = computeCharacterSheet(enlightenment, rules)
        assertEquals(
            "psychic_phrenic_pool",
            enlightenmentSheet.classOptionActions.single { it.id == "psychic_power_enlightenment_empty_mind" }.resourceId,
        )
        assertEquals(
            "psychic_power_enlightenment_expanded_awareness",
            enlightenmentSheet.classOptionActions.single { it.id == "psychic_power_enlightenment_expanded_awareness" }.resourceId,
        )

        val sorrow = psychic(13, "sorrow")
        val sorrowSheet = computeCharacterSheet(sorrow, rules)
        val wave = sorrowSheet.classOptionActions.single { it.id == "psychic_power_sorrow_wave_of_gloom" }
        assertEquals("psychic_power_sorrow_despair", wave.resourceId)
        assertEquals(20, wave.saveDc)
        assertTrue("psychic_sorrow_melancholy" !in sorrowSheet.classFeatures)
        assertTrue("psychic_sorrow_despair" in sorrowSheet.classFeatures)
    }

    @Test
    fun `superiority grants Reach Spell at level five and uses typed resources`() {
        val character = psychic(13, "superiority")
        val sheet = computeCharacterSheet(character, rules)
        assertTrue("metamagic_reach_spell_metamagic" in sheet.feats)
        val assurance = sheet.classOptionActions.single { it.id == "psychic_power_superiority_self_assurance" }
        assertEquals("psychic_power_superiority_self_assurance", assurance.resourceId)
        assertTrue(assurance.effect.startsWith("+6 morale"))
        val hoarder = sheet.classOptionActions.single { it.id == "psychic_power_superiority_magical_hoarder" }
        assertEquals("psychic_phrenic_pool", hoarder.resourceId)
    }

    @Test
    fun `ferocity uses Wisdom and exposes survival and primal fury progression`() {
        val character = psychic(13, "ferocity")
        val discipline = PsychicDisciplines.specs.single { it.key == "ferocity" }
        assertEquals(Ability.WIS, discipline.phrenicAbility)
        assertEquals("anticipate_peril", discipline.bonusSpells.getValue(1))
        assertEquals("foresight", discipline.bonusSpells.getValue(18))
        assertEquals(
            listOf("enhanced_senses", "survival_instinct", "ferocity", "primal_fury"),
            discipline.powers.map { it.key },
        )
        val sheet = computeCharacterSheet(character, rules)
        assertEquals(14, sheet.deathThreshold)
        val fury = sheet.classOptionActions.single { it.id == "psychic_power_ferocity_primal_fury" }
        assertEquals("psychic_primal_fury_rounds", fury.resourceId)
        assertEquals(13, resolveTrackedResources(character, sheet, rules)
            .single { it.definition.id == "psychic_primal_fury_rounds" }.definition.maximum)
        assertTrue("psychic_ferocity_psychic_rage" !in sheet.classFeatures)
    }

    @Test
    fun `rebirth grants past life knowledge and dual cost survival actions`() {
        val character = psychic(13, "rebirth")
        val discipline = PsychicDisciplines.specs.single { it.key == "rebirth" }
        assertEquals(Ability.CHA, discipline.phrenicAbility)
        assertEquals("burst_of_insight", discipline.bonusSpells.getValue(1))
        val sheet = computeCharacterSheet(character, rules)
        assertEquals(6, sheet.skills.getValue("knowledge_arcana").total)
        assertTrue(!sheet.skills.getValue("knowledge_arcana").trainedOnly)
        val resurgence = sheet.classOptionActions.single { it.id == "psychic_power_rebirth_resurgence" }
        assertEquals("psychic_phrenic_pool", resurgence.resourceId)
        assertEquals(2, resurgence.resourceCost)
        assertEquals("3d8+13 healing", resurgence.damage)
        val regression = sheet.classOptionActions.single { it.id == "psychic_power_rebirth_physical_regression" }
        assertEquals("psychic_power_rebirth_physical_regression", regression.resourceId)
        assertEquals(mapOf("psychic_phrenic_pool" to 2), regression.additionalResourceCosts)
    }

    @Test
    fun `symbiosis uses Charisma and tracks its actual powers`() {
        val character = psychic(13, "symbiosis")
        val discipline = PsychicDisciplines.specs.single { it.key == "symbiosis" }
        assertEquals(Ability.CHA, discipline.phrenicAbility)
        assertEquals(
            listOf("animal_mastery", "one_with_nature", "bionetwork", "animate_tree"),
            discipline.powers.map { it.key },
        )
        val sheet = computeCharacterSheet(character, rules)
        assertEquals(10, sheet.armorClass.normal)
        assertEquals(2, sheet.skills.getValue("knowledge_nature").total)
        val mastery = sheet.classOptionActions.single { it.id == "psychic_power_symbiosis_animal_mastery" }
        assertEquals(20, mastery.saveDc)
        val resources = resolveTrackedResources(character, sheet, rules).associateBy { it.definition.id }
        assertEquals(7, resources.getValue("psychic_power_symbiosis_animal_mastery").definition.maximum)
        assertEquals(3, resources.getValue("psychic_power_symbiosis_bionetwork").definition.maximum)
        assertEquals(7, resources.getValue("psychic_power_symbiosis_animate_tree").definition.maximum)
    }

    @Test
    fun `second reconciliation batch has complete spell dependencies`() {
        val keys = setOf("ferocity", "rebirth", "symbiosis")
        val missing = PsychicDisciplines.specs.filter { it.key in keys }
            .flatMap { it.bonusSpells.values }
            .filterNot(rules.spells::containsKey)
            .toSet()
        assertTrue("Missing discipline spells: $missing", missing.isEmpty())
    }

    @Test
    fun `haunted replaces fabricated powers with source backed spirit mechanics`() {
        val discipline = PsychicDisciplines.specs.single { it.key == "haunted" }
        assertEquals(
            listOf("lingering_spirits", "spiritual_bulwark", "phantasmal_assault"),
            discipline.powers.map { it.key },
        )
        assertEquals("detect_undead", discipline.bonusSpells.getValue(1))
        assertEquals("possession_greater", discipline.bonusSpells.getValue(16))
        assertEquals("etherealness", discipline.bonusSpells.getValue(18))

        val sheet = computeCharacterSheet(psychic(13, "haunted"), rules)
        val lingering = sheet.classOptionActions.single { it.id == "psychic_power_haunted_lingering_spirits" }
        assertEquals("Swift", lingering.action)
        assertEquals("psychic_power_haunted_lingering_spirits", lingering.resourceId)
        val resources = resolveTrackedResources(psychic(13, "haunted"), sheet, rules)
        assertEquals(7, resources.single { it.definition.id == lingering.resourceId }.definition.maximum)
        assertEquals(0, sheet.skills.getValue("knowledge_religion").total)
    }

    @Test
    fun `faith separates divine energy and scales resilience and prayer aura`() {
        val discipline = PsychicDisciplines.specs.single { it.key == "faith" }
        assertEquals(
            listOf("deity", "divine_energy", "resilience_of_the_faithful", "prayer_aura"),
            discipline.powers.map { it.key },
        )
        assertEquals("scrying_greater", discipline.bonusSpells.getValue(14))
        assertEquals("planar_ally_greater", discipline.bonusSpells.getValue(16))

        val character = psychic(15, "faith")
        val sheet = computeCharacterSheet(character, rules)
        assertEquals(9, sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(9, sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(17, sheet.savingThrows.getValue(SavingThrow.WILL))
        val aura = sheet.classOptionActions.single { it.id == "psychic_power_faith_prayer_aura" }
        assertEquals("psychic_prayer_aura_rounds", aura.resourceId)
        assertEquals(15, resolveTrackedResources(character, sheet, rules)
            .single { it.definition.id == "psychic_prayer_aura_rounds" }.definition.maximum)
    }

    @Test
    fun `rapport exposes corrected spells and scaling emotional push`() {
        val discipline = PsychicDisciplines.specs.single { it.key == "rapport" }
        assertEquals("geas_lesser", discipline.bonusSpells.getValue(8))
        assertEquals("hold_person_mass", discipline.bonusSpells.getValue(14))
        assertEquals("charm_monster_mass", discipline.bonusSpells.getValue(16))

        val character = psychic(13, "rapport")
        val sheet = computeCharacterSheet(character, rules)
        val push = sheet.classOptionActions.single { it.id == "psychic_power_rapport_emotional_push" }
        assertEquals("Immediate", push.action)
        assertEquals("psychic_emotional_push_uses", push.resourceId)
        assertEquals(4, resolveTrackedResources(character, sheet, rules)
            .single { it.definition.id == "psychic_emotional_push_uses" }.definition.maximum)
        assertTrue(sheet.classOptionActions.single { it.id == "psychic_power_rapport_team_player" }
            .effect.contains("13th"))
    }

    @Test
    fun `third reconciliation batch has complete spell dependencies`() {
        val keys = setOf("haunted", "faith", "rapport")
        val missing = PsychicDisciplines.specs.filter { it.key in keys }
            .flatMap { it.bonusSpells.values }
            .filterNot(rules.spells::containsKey)
            .toSet()
        assertTrue("Missing discipline spells: $missing", missing.isEmpty())
    }

    @Test
    fun `all four previously absent Paizo disciplines are registered with complete spells`() {
        val keys = setOf("pageantry", "rivethun", "shadow", "warp")
        val disciplines = PsychicDisciplines.specs.filter { it.key in keys }
        assertEquals(keys, disciplines.map { it.key }.toSet())
        assertTrue(disciplines.all { it.bonusSpells.size == 9 })
        val missing = disciplines.flatMap { it.bonusSpells.values }.filterNot(rules.spells::containsKey).toSet()
        assertTrue("Missing discipline spells: $missing", missing.isEmpty())
        assertEquals(Ability.CHA, disciplines.single { it.key == "pageantry" }.phrenicAbility)
        assertEquals(Ability.CHA, disciplines.single { it.key == "rivethun" }.phrenicAbility)
        assertEquals(Ability.WIS, disciplines.single { it.key == "shadow" }.phrenicAbility)
        assertEquals(Ability.CHA, disciplines.single { it.key == "warp" }.phrenicAbility)
    }

    @Test
    fun `pageantry exposes one point casting and concentration operations`() {
        val sheet = computeCharacterSheet(psychic(13, "pageantry"), rules)
        listOf("power_from_pageantry", "force_of_habit", "unrivaled_focus").forEach { key ->
            val action = sheet.classOptionActions.single { it.id == "psychic_power_pageantry_$key" }
            assertEquals("psychic_phrenic_pool", action.resourceId)
            assertEquals(1, action.resourceCost)
        }
        assertEquals(8, rules.spells.getValue("divine_vessel").levelsByClass.getValue("psychic"))
    }

    @Test
    fun `rivethun metamorphosis changes ability and suppresses cognizance point`() {
        val base = psychic(13, "rivethun")
        val baseSheet = computeCharacterSheet(base, rules)
        assertEquals(11, resolveTrackedResources(base, baseSheet, rules)
            .single { it.definition.id == "psychic_phrenic_pool" }.definition.maximum)

        val altered = base.copy(activeEffects = listOf(ActiveEffectEntry(
            id = "rivethun-strength",
            effectId = com.grimlore.app.content.PsychicClass.RIVETHUN_METAMORPHOSIS_STR_EFFECT_ID,
            active = true,
        )))
        val alteredSheet = computeCharacterSheet(altered, rules)
        assertEquals(13, alteredSheet.abilityScores[Ability.STR])
        assertEquals(10, resolveTrackedResources(altered, alteredSheet, rules)
            .single { it.definition.id == "psychic_phrenic_pool" }.definition.maximum)
    }

    @Test
    fun `shadow adumbration is conditional and level scaled`() {
        val base = psychic(13, "shadow")
        assertEquals(0, computeCharacterSheet(base, rules).skills.getValue("stealth").total)
        val active = base.copy(activeEffects = listOf(ActiveEffectEntry(
            id = "shadow-adumbration",
            effectId = com.grimlore.app.content.PsychicClass.SHADOW_ADUMBRATION_EFFECT_ID,
            active = true,
        )))
        assertEquals(6, computeCharacterSheet(active, rules).skills.getValue("stealth").total)
    }

    @Test
    fun `warp grants deflect arrows and tracks reach and sidestep`() {
        val character = psychic(15, "warp")
        val sheet = computeCharacterSheet(character, rules)
        assertTrue("deflect_arrows" in sheet.feats)
        val resources = resolveTrackedResources(character, sheet, rules).associateBy { it.definition.id }
        assertEquals(7, resources.getValue("psychic_power_warp_rift_reach").definition.maximum)
        assertEquals(150, resources.getValue("psychic_warp_sidestep_feet").definition.maximum)
        val sidestep = sheet.classOptionActions.single { it.id == "psychic_power_warp_sidestep" }
        assertEquals("psychic_warp_sidestep_feet", sidestep.resourceId)
        assertEquals(5, sidestep.resourceCost)
        val turnAside = sheet.classOptionActions.single { it.id == "psychic_power_warp_turn_aside" }
        assertEquals("psychic_phrenic_pool", turnAside.resourceId)
    }
}

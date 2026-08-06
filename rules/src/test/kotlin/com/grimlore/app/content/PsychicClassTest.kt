package com.grimlore.app.content

import com.grimlore.app.engine.PsychicArchetypeEngine
import com.grimlore.app.engine.PsychicEngine
import com.grimlore.app.engine.computeCharacterSheet
import com.grimlore.app.engine.computeSelectionViolations
import com.grimlore.app.engine.computeTrackedResourceDefinitions
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ActiveEffectEntry
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PsychicClassTest {
    private val rules = defaultRulesDatabase()

    private fun scores(
        int: Int = 16,
        wis: Int = 14,
        cha: Int = 14,
    ) = AbilityScores(
        mapOf(
            Ability.STR to 10,
            Ability.DEX to 12,
            Ability.CON to 12,
            Ability.INT to int,
            Ability.WIS to wis,
            Ability.CHA to cha,
        ),
    )

    private fun psychic(
        levels: Int,
        discipline: String = "faith",
        abilities: AbilityScores = scores(),
        archetypeIds: Set<String> = emptySet(),
        amplifications: List<String> = emptyList(),
        darkHalf: Boolean = false,
        psychicRage: Boolean = false,
    ): Character {
        val ampAt = mapOf(
            1 to amplifications.getOrNull(0),
            3 to amplifications.getOrNull(1),
            7 to amplifications.getOrNull(2),
            11 to amplifications.getOrNull(3),
            15 to amplifications.getOrNull(4),
            19 to amplifications.getOrNull(5),
        )
        val levelsList = (1..levels).map { lvl ->
            val selections = mutableMapOf<String, Map<String, Int>>()
            if (lvl == 1 && discipline.isNotEmpty() &&
                PsychicArchetypeEngine.FORMLESS !in archetypeIds
            ) {
                selections[PsychicDisciplines.DISCIPLINE_SELECTION] = mapOf(
                    "psychic_discipline_$discipline" to 1,
                )
            }
            ampAt[lvl]?.let { ampId ->
                selections[PsychicAmplifications.SELECTION] = mapOf(ampId to 1)
            }
            CharacterLevel(
                level = lvl,
                classId = "psychic",
                archetypeIds = if (lvl == 1) archetypeIds else emptySet(),
                selections = selections,
            )
        }
        val effects = buildList {
            if (darkHalf) {
                add(ActiveEffectEntry(id = "dh", effectId = PsychicClass.DARK_HALF_EFFECT_ID, active = true))
            }
            if (psychicRage) {
                add(ActiveEffectEntry(id = "pr", effectId = PsychicClass.PSYCHIC_RAGE_EFFECT_ID, active = true))
            }
        }
        return Character(
            id = "psy-test",
            name = "Mind",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = abilities,
            levels = levelsList,
            activeEffects = effects,
        )
    }

    @Test
    fun `psychic class is fully registered`() {
        val cls = rules.classes.getValue("psychic")
        assertEquals(6, cls.hitDie)
        assertEquals(Ability.INT, cls.spellcastingAbility)
        assertTrue(cls.spellList.isNotEmpty())
        assertTrue(rules.classFeatures.containsKey("psychic_phrenic_pool"))
        assertTrue(rules.classFeatures.containsKey("psychic_phrenic_amplification"))
        assertTrue(rules.classFeatures.containsKey("psychic_psychic_discipline"))
        assertTrue(rules.effects.containsKey(PsychicClass.DARK_HALF_EFFECT_ID))
        assertTrue(rules.effects.containsKey(PsychicClass.PSYCHIC_RAGE_EFFECT_ID))
        assertTrue(rules.selectableOptions.values.any { it.poolId == PsychicDisciplines.DISCIPLINE_POOL })
        assertTrue(rules.selectableOptions.values.any { it.poolId == PsychicAmplifications.POOL })
        assertTrue(rules.selectableOptions.values.any { it.poolId == PsychicAmplifications.MAJOR_POOL })
        assertEquals(25, PsychicDisciplines.specs.size) // includes all 20 installed Paizo disciplines plus 5 quarantined persisted ids
        assertTrue(PsychicAmplifications.ordinary.isNotEmpty())
        assertTrue(PsychicAmplifications.major.isNotEmpty())
    }

    @Test
    fun `all psychic archetypes registered`() {
        PsychicArchetypeEngine.ALL_IDS.forEach { id ->
            val arch = rules.archetypes[id]
            assertNotNull("missing archetype $id", arch)
            assertEquals("psychic", arch!!.classId)
            assertTrue("$id should add features", arch.addsFeaturesByLevel.isNotEmpty())
        }
        PsychicArchetypes.features.forEach { feat ->
            assertTrue("missing feature ${feat.id}", rules.classFeatures.containsKey(feat.id))
        }
    }

    @Test
    fun `phrenic pool uses half level plus discipline ability`() {
        // Faith uses Wis; Wis 14 = +2; level 5 → floor(5/2)+2 = 4
        val character = psychic(5, discipline = "faith", abilities = scores(wis = 14, cha = 18))
        val sheet = computeCharacterSheet(character, rules)
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        val pool = pools.single { it.id == "psychic_phrenic_pool" }
        assertEquals(4, pool.maximum)
        assertEquals(Ability.WIS, PsychicEngine.phrenicAbility(character))
    }

    @Test
    fun `abomination discipline uses cha for phrenic pool`() {
        // Cha 16 = +3; level 4 → 2+3 = 5
        val character = psychic(4, discipline = "abomination", abilities = scores(wis = 10, cha = 16))
        assertEquals(Ability.CHA, PsychicEngine.phrenicAbility(character))
        val sheet = computeCharacterSheet(character, rules)
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        assertEquals(5, pools.single { it.id == "psychic_phrenic_pool" }.maximum)
    }

    @Test
    fun `discipline powers inject at correct levels`() {
        val character = psychic(13, discipline = "abomination")
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.contains("psychic_abomination_dark_half"))
        assertTrue(sheet.classFeatures.contains("psychic_abomination_morphic_form"))
        assertTrue(sheet.classFeatures.contains("psychic_abomination_psychic_safeguard"))
    }

    @Test
    fun `discipline bonus spells grant to spells known`() {
        val character = psychic(8, discipline = "faith")
        val sheet = computeCharacterSheet(character, rules)
        val casting = sheet.spellcastingByClass.getValue("psychic")
        val known = casting.knownSpells
        // Faith: bless@1, spiritual_weapon@4, magic_vestment@6, guardian_of_faith@8
        assertTrue("expected bless in $known", known.any { it.contains("bless") })
        assertTrue(
            "expected spiritual_weapon in $known",
            known.any { it.contains("spiritual") || it == "spiritual_weapon" },
        )
    }

    @Test
    fun `faith resilience scales saves`() {
        val character = psychic(5, discipline = "faith")
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.contains("psychic_faith_resilience_of_the_faithful"))
        // +2 resistance on all saves from power modifiers
        assertTrue(sheet.savingThrows.getValue(com.grimlore.app.model.SavingThrow.FORTITUDE) >= 2)
    }

    @Test
    fun `self perfection applies wis to ac`() {
        // Wis 16 = +3 AC
        val character = psychic(1, discipline = "self_perfection", abilities = scores(wis = 16))
        val sheet = computeCharacterSheet(character, rules)
        // Base 10 + Dex 1 + Wis 3 = 14 touch/normal at least
        assertTrue(
            "AC should include Wis, got ${sheet.armorClass.normal}",
            sheet.armorClass.normal >= 14,
        )
    }

    @Test
    fun `dark half and psychic rage effects apply`() {
        val dark = psychic(3, discipline = "abomination", darkHalf = true)
        val darkSheet = computeCharacterSheet(dark, rules)
        assertTrue(darkSheet.savingThrows.getValue(com.grimlore.app.model.SavingThrow.WILL) >= 2)

        val rage = psychic(3, discipline = "ferocity", psychicRage = true, abilities = scores())
        val rageSheet = computeCharacterSheet(rage, rules)
        assertEquals(12, rageSheet.abilityScores[Ability.STR]) // 10 + 2 morale
    }

    @Test
    fun `amplification selections available and validated`() {
        val character = psychic(
            3,
            discipline = "lore",
            amplifications = listOf(
                "psychic_amp_intense_focus",
                "psychic_amp_overpowering_mind",
            ),
        )
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.contains("psychic_phrenic_amplification"))
        val violations = computeSelectionViolations(character, rules)
        assertTrue(
            "unexpected violations: $violations",
            violations.none { it.selectionKey == PsychicAmplifications.SELECTION },
        )
    }

    @Test
    fun `formless adept replaces phrenic with formless pool`() {
        val character = psychic(
            5,
            discipline = "",
            abilities = scores(cha = 16),
            archetypeIds = setOf(PsychicArchetypeEngine.FORMLESS),
        )
        val sheet = computeCharacterSheet(character, rules)
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        assertTrue(pools.none { it.id == "psychic_phrenic_pool" })
        val formless = pools.single { it.id == "psychic_formless_pool" }
        // level 5 / 2 + Cha(+3) = 2+3 = 5
        assertEquals(5, formless.maximum)
        assertTrue(sheet.classFeatures.contains("psychic_formless_adept_formless_body"))
        assertFalse(sheet.classFeatures.contains("psychic_phrenic_pool"))
        assertFalse(sheet.classFeatures.contains("psychic_psychic_discipline"))
    }

    @Test
    fun `mutation mind suppresses amplifications and grants mutation bonuses`() {
        val character = psychic(
            11,
            discipline = "pain",
            archetypeIds = setOf(PsychicArchetypeEngine.MUTATION_MIND),
        )
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.contains("psychic_mutation_mind_bodily_mutations"))
        assertTrue(sheet.classFeatures.contains("psychic_mutation_mind_improved_bodily_mutations"))
        assertFalse(sheet.classFeatures.contains("psychic_phrenic_amplification"))
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        assertTrue(pools.any { it.id == "psychic_phrenic_empowerment" })
        // +2 natural armor (1 at 3, +1 at 11)
        assertTrue(sheet.armorClass.normal >= 12)
    }

    @Test
    fun `psychic duelist grants thought-form and initiative`() {
        val character = psychic(
            4,
            discipline = "rapport",
            archetypeIds = setOf(PsychicArchetypeEngine.DUELIST),
        )
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.contains("psychic_psychic_duelist_faithful_creature"))
        assertTrue(sheet.classFeatures.contains("psychic_psychic_duelist_psychic_duel_acumen"))
        assertEquals(3, sheet.initiative) // Dex +1 + duel +2
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        assertTrue(pools.any { it.id == "psychic_thought_form" })
    }

    @Test
    fun `marauder and terror weaver modifiers and pools`() {
        val marauder = psychic(
            3,
            discipline = "voidborn",
            archetypeIds = setOf(PsychicArchetypeEngine.MARAUDER),
        )
        val mSheet = computeCharacterSheet(marauder, rules)
        assertTrue(mSheet.classFeatures.contains("psychic_psychic_marauder_skewed_mentality"))
        assertTrue(mSheet.classFeatures.contains("psychic_psychic_marauder_aura_of_insanity"))

        val terror = psychic(
            9,
            discipline = "superiority",
            archetypeIds = setOf(PsychicArchetypeEngine.TERROR),
        )
        val tSheet = computeCharacterSheet(terror, rules)
        assertTrue(tSheet.classFeatures.contains("psychic_terror_weaver_manipulation"))
        val pools = computeTrackedResourceDefinitions(terror, tSheet, rules)
        assertTrue(pools.any { it.id == "psychic_aura_of_intimidation" })
    }

    @Test
    fun `wildepath and starseeker pools`() {
        val wilde = psychic(
            9,
            discipline = "symbiosis",
            archetypeIds = setOf(PsychicArchetypeEngine.WILDEPATH),
        )
        val wSheet = computeCharacterSheet(wilde, rules)
        assertTrue(wSheet.classFeatures.contains("psychic_wildepath_psychic_archetype_know_the_land"))
        val wPools = computeTrackedResourceDefinitions(wilde, wSheet, rules)
        assertTrue(wPools.any { it.id == "psychic_know_the_land" })

        val star = psychic(
            11,
            discipline = "enlightenment",
            archetypeIds = setOf(PsychicArchetypeEngine.STARSEEKER),
        )
        val sSheet = computeCharacterSheet(star, rules)
        assertTrue(sSheet.classFeatures.contains("psychic_esoteric_starseeker_psychic_archetype_written_in_the_stars"))
        val sPools = computeTrackedResourceDefinitions(star, sSheet, rules)
        assertTrue(sPools.any { it.id == "psychic_written_in_stars" })
    }

    @Test
    fun `amnesiac gains spell recollection pool`() {
        val character = psychic(
            1,
            discipline = "dream",
            archetypeIds = setOf(PsychicArchetypeEngine.AMNESIAC),
        )
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.contains("psychic_amnesiac_spell_casting"))
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        assertTrue(pools.any { it.id == "psychic_spell_recollection" })
        // Amnesiac keeps amplifications and phrenic pool
        assertTrue(pools.any { it.id == "psychic_phrenic_pool" })
    }

    @Test
    fun `dream disciple features and truth in dreams pool`() {
        val character = psychic(
            5,
            discipline = "dream",
            archetypeIds = setOf(PsychicArchetypeEngine.DREAM_DISCIPLE),
        )
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.contains("psychic_dream_disciple_psychic_archetype_lucid_dreamer"))
        assertTrue(sheet.classFeatures.contains("psychic_dream_disciple_psychic_archetype_truth_in_dreams"))
        assertFalse(sheet.classFeatures.contains("psychic_phrenic_amplification"))
        // Discipline powers removed by archetype
        assertFalse(sheet.classFeatures.contains("psychic_dream_dream_leech"))
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        assertTrue(pools.any { it.id == "psychic_truth_in_dreams" })
    }

    @Test
    fun `abomination dark half rounds pool scales`() {
        val character = psychic(4, discipline = "abomination", abilities = scores(cha = 14))
        val sheet = computeCharacterSheet(character, rules)
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        // 3 + level/2 + Cha(+2) = 3+2+2 = 7
        assertEquals(7, pools.single { it.id == "psychic_dark_half_rounds" }.maximum)
    }

    @Test
    fun `major amplifications unlock at 11`() {
        assertTrue(rules.classFeatures.containsKey("psychic_major_amplifications"))
        val character = psychic(11, discipline = "lore")
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.contains("psychic_major_amplifications"))
        assertTrue(rules.selectableOptions.values.any {
            it.poolId == PsychicAmplifications.MAJOR_POOL && it.id.startsWith("psychic_major_")
        })
    }
}

package com.grimlore.app.content

import com.grimlore.app.engine.computeCharacterSheet
import com.grimlore.app.engine.computeTrackedResourceDefinitions
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ActiveEffectEntry
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.SpellcastingState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BloodragerClassTest {
    private val rules = defaultRulesDatabase()

    private fun scores(con: Int = 14, cha: Int = 14, str: Int = 16) = AbilityScores(
        mapOf(
            Ability.STR to str,
            Ability.DEX to 12,
            Ability.CON to con,
            Ability.INT to 10,
            Ability.WIS to 10,
            Ability.CHA to cha,
        ),
    )

    private fun bloodrager(
        levels: Int,
        bloodline: String = "abyssal",
        abilities: AbilityScores = scores(),
        bloodrage: Boolean = false,
        knownSpells: Set<String> = emptySet(),
    ): Character {
        val levelsList = (1..levels).map { lvl ->
            if (lvl == 1) {
                CharacterLevel(
                    level = 1,
                    classId = "bloodrager",
                    selections = mapOf(
                        BloodragerBloodlines.BLOODLINE_SELECTION to mapOf(
                            "bloodrager_bloodline_$bloodline" to 1,
                        ),
                    ),
                )
            } else {
                CharacterLevel(lvl, "bloodrager")
            }
        }
        return Character(
            id = "br-test",
            name = "Rager",
            alignment = Alignment.CHAOTIC_NEUTRAL,
            raceId = "human",
            baseAbilityScores = abilities,
            levels = levelsList,
            activeEffects = if (bloodrage) {
                listOf(ActiveEffectEntry(id = "br", effectId = BloodragerClass.BLOODRAGE_EFFECT_ID, active = true))
            } else {
                emptyList()
            },
            spellcasting = mapOf("bloodrager" to SpellcastingState(knownSpells = knownSpells)),
        )
    }

    @Test
    fun `bloodrager class is fully registered`() {
        val cls = rules.classes.getValue("bloodrager")
        assertEquals(10, cls.hitDie)
        assertNotNull(cls.casterType)
        assertTrue(cls.spellList.isNotEmpty())
        assertTrue(rules.classFeatures.containsKey("bloodrager_bloodrage"))
        assertTrue(rules.effects.containsKey(BloodragerClass.BLOODRAGE_EFFECT_ID))
        assertTrue(rules.selectableOptions.values.any { it.poolId == BloodragerBloodlines.BLOODLINE_POOL })
        assertEquals(23, BloodragerBloodlines.specs.size)
    }

    @Test
    fun `bloodrage pool and static resource`() {
        val character = bloodrager(5, abilities = scores(con = 16)) // +3
        val sheet = computeCharacterSheet(character, rules)
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        val pool = pools.single { it.id == "bloodrager_bloodrage" }
        // 4 + 3 + 2*4 = 15
        assertEquals(15, pool.maximum)
    }

    @Test
    fun `bloodrage scales strength and will`() {
        val base = bloodrager(1, bloodrage = true, abilities = scores(str = 16, con = 14))
        val sheet1 = computeCharacterSheet(base, rules)
        assertEquals(20, sheet1.abilityScores[Ability.STR]) // +4
        assertEquals(18, sheet1.abilityScores[Ability.CON]) // +4

        val greater = bloodrager(11, bloodrage = true, abilities = scores(str = 16, con = 14))
        val sheetG = computeCharacterSheet(greater, rules)
        assertTrue("greater bloodrage", "bloodrager_greater_bloodrage" in sheetG.classFeatures)
        assertEquals(22, sheetG.abilityScores[Ability.STR]) // +6
    }

    @Test
    fun `abyssal bloodline powers inject and resistances apply while bloodraging`() {
        val character = bloodrager(8, bloodline = "abyssal", bloodrage = true)
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.any { it == "bloodrager_abyssal_claws" })
        assertTrue(sheet.classFeatures.any { it == "bloodrager_abyssal_demon_resistances" })
        assertEquals(5, sheet.energyResistances[com.grimlore.app.model.EnergyType.ACID])
        assertEquals(5, sheet.energyResistances[com.grimlore.app.model.EnergyType.FIRE])
    }

    @Test
    fun `damage reduction ranks apply`() {
        val character = bloodrager(19)
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.any { it == "bloodrager_damage_reduction_5" })
        assertTrue(sheet.damageReductions.any { it.amount >= 5 })
    }

    @Test
    fun `spell list tags bloodrager on core spells`() {
        val burning = rules.spells.getValue("burning_hands")
        assertEquals(1, burning.levelsByClass["bloodrager"])
        val haste = rules.spells.getValue("haste")
        assertEquals(3, haste.levelsByClass["bloodrager"])
        val stoneskin = rules.spells["stoneskin"]
        if (stoneskin != null) {
            assertEquals(4, stoneskin.levelsByClass["bloodrager"])
        }
    }

    @Test
    fun `bloodrager spells known are limited without counting bloodline grants`() {
        val levelFour = computeCharacterSheet(
            bloodrager(4, knownSpells = setOf("burning_hands", "chill_touch", "enlarge_person")),
            rules,
        ).spellcastingByClass.getValue("bloodrager")
        assertEquals(mapOf(1 to 2), levelFour.knownSpellLimitByLevel)
        assertEquals(3, levelFour.selectedKnownSpellCountByLevel.getValue(1))
        assertEquals(1, levelFour.knownSpellOverLimitByLevel.getValue(1))

        val levelTwenty = computeCharacterSheet(bloodrager(20), rules)
            .spellcastingByClass.getValue("bloodrager")
        assertEquals(mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 5), levelTwenty.knownSpellLimitByLevel)
        assertTrue(levelTwenty.bonusKnownSpells.isNotEmpty())
        assertTrue(levelTwenty.bonusKnownSpells.all { it in levelTwenty.knownSpells })
    }

    @Test
    fun `ACG gap-fill bloodrager spells are registered with bloodrager levels`() {
        assertTrue(BloodragerAcgSpells.all.size >= 100)
        val bladeLash = rules.spells.getValue("blade_lash")
        assertEquals(1, bladeLash.levelsByClass["bloodrager"])
        assertEquals("Blade Lash", bladeLash.name)
        assertEquals(1, rules.spells.getValue("long_arm").levelsByClass["bloodrager"])
        assertEquals(1, rules.spells.getValue("frostbite").levelsByClass["bloodrager"])
        assertEquals(2, rules.spells.getValue("ablative_barrier").levelsByClass["bloodrager"])
        assertEquals(2, rules.spells.getValue("frigid_touch").levelsByClass["bloodrager"])
        assertEquals(3, rules.spells.getValue("burst_of_speed").levelsByClass["bloodrager"])
        assertEquals(3, rules.spells.getValue("force_punch").levelsByClass["bloodrager"])
        assertEquals(4, rules.spells.getValue("dragons_breath").levelsByClass["bloodrager"])
        assertEquals(4, rules.spells.getValue("elemental_body_i").levelsByClass["bloodrager"])
        // Included via CoreSpells.all + BloodragerSpellList
        assertTrue("blade_lash" in BloodragerSpellList.spellIds)
        assertTrue(rules.classes.getValue("bloodrager").spellList.contains("blade_lash"))
    }

    @Test
    fun `primalist and crossblooded archetypes registered`() {
        assertNotNull(rules.archetypes["bloodrager_primalist"])
        assertNotNull(rules.archetypes["bloodrager_crossblooded_rager"])
        assertTrue(rules.classFeatures.containsKey("bloodrager_primalist_primal_choices"))
    }

    @Test
    fun `all paizo bloodlines have six powers`() {
        BloodragerBloodlines.specs.forEach { spec ->
            assertEquals("${spec.name} should have 6 powers", 6, spec.powers.size)
            assertEquals(setOf(1, 4, 8, 12, 16, 20), spec.powers.map { it.level }.toSet())
        }
    }

    @Test
    fun `abyssal claws appear while bloodraging and scale with abyssal bloodrage`() {
        val character = bloodrager(12, bloodline = "abyssal", bloodrage = true, abilities = scores(str = 16, con = 14))
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.naturalAttacks.any { it.id == "bloodrager_abyssal_claws" })
        // Base bloodrage +6 Str (greater at 11+) plus abyssal +2 at 12th = +8 → 24
        assertEquals(24, sheet.abilityScores[Ability.STR])
        // AC penalty −4 total (base −2 + abyssal −2)
        assertTrue("AC should reflect −4 bloodrage", sheet.armorClass.normal <= 10)
    }

    @Test
    fun `draconic bloodline uses dragon type for energy resistance`() {
        val character = bloodrager(8, bloodline = "draconic", bloodrage = true).copy(
            levels = listOf(
                CharacterLevel(
                    1, "bloodrager",
                    selections = mapOf(
                        BloodragerBloodlines.BLOODLINE_SELECTION to mapOf("bloodrager_bloodline_draconic" to 1),
                        BloodragerBloodlines.DRAGON_TYPE_SELECTION to mapOf("bloodrager_dragon_red" to 1),
                    ),
                ),
            ) + (2..8).map { CharacterLevel(it, "bloodrager") },
            activeEffects = listOf(
                ActiveEffectEntry(id = "br", effectId = BloodragerClass.BLOODRAGE_EFFECT_ID, active = true),
            ),
        )
        val sheet = computeCharacterSheet(character, rules)
        assertEquals(10, sheet.energyResistances[com.grimlore.app.model.EnergyType.FIRE])
        assertTrue(sheet.naturalAttacks.any { it.id == "bloodrager_draconic_claws" })
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        assertTrue(pools.any { it.id == "bloodrager_draconic_breath" && it.maximum == 1 })
    }

    @Test
    fun `fey quickling bloodrage applies haste-like bonuses`() {
        val character = bloodrager(12, bloodline = "fey", bloodrage = true)
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.any { it == "bloodrager_fey_quickling_bloodrage" })
        // Haste-like: +30 enhancement speed on top of base 30 human
        assertTrue("expected haste speed, got ${sheet.speed}", sheet.speed >= 60)
        assertTrue(sheet.activeEffectAttackBonus >= 1)
    }

    @Test
    fun `destined fated bloodrager luck bonuses while raging`() {
        val character = bloodrager(8, bloodline = "destined", bloodrage = true)
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.any { it == "bloodrager_destined_fated_bloodrager" })
        // Luck +2 AC at 8th offsets bloodrage −2 AC → at least base 10 (dex 12 → +1 = 11 before other)
        // Compare to non-destined same build: destined should be higher AC while raging.
        val baseline = bloodrager(8, bloodline = "abyssal", bloodrage = true)
        val baseSheet = computeCharacterSheet(baseline, rules)
        assertTrue(
            "destined AC ${sheet.armorClass.normal} should beat abyssal raging AC ${baseSheet.armorClass.normal}",
            sheet.armorClass.normal > baseSheet.armorClass.normal,
        )
    }

    @Test
    fun `capstone constant powers apply outside bloodrage`() {
        val character = bloodrager(20, bloodline = "abyssal", bloodrage = false)
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.any { it == "bloodrager_abyssal_demonic_immunities" })
        // Not raging: no claws
        assertTrue(sheet.naturalAttacks.none { it.id == "bloodrager_abyssal_claws" })
    }

    @Test
    fun `elemental strikes resource scales with constitution`() {
        val character = bloodrager(4, bloodline = "elemental", abilities = scores(con = 16)).copy(
            levels = listOf(
                CharacterLevel(
                    1, "bloodrager",
                    selections = mapOf(
                        BloodragerBloodlines.BLOODLINE_SELECTION to mapOf("bloodrager_bloodline_elemental" to 1),
                        BloodragerBloodlines.ELEMENTAL_TYPE_SELECTION to mapOf("bloodrager_elemental_fire" to 1),
                    ),
                ),
            ) + (2..4).map { CharacterLevel(it, "bloodrager") },
        )
        val sheet = computeCharacterSheet(character, rules)
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        // 3 + Con(+3) = 6
        assertEquals(6, pools.single { it.id == "bloodrager_elemental_strikes" }.maximum)
    }

    @Test
    fun `bloodline bonus feat feature is on the class table at 6 9 12 15 18`() {
        val cls = rules.classes.getValue("bloodrager")
        listOf(6, 9, 12, 15, 18).forEach { lvl ->
            assertTrue(
                "level $lvl should grant bloodline bonus feat",
                cls.classFeaturesByLevel[lvl].orEmpty().any {
                    it.contains("bloodline") && it.contains("feat")
                },
            )
        }
        assertTrue(rules.classFeatures.containsKey("bloodrager_bloodline_bonus_feat"))
        assertTrue(
            "abyssal list should include power_attack",
            "power_attack" in BloodragerBloodlines.bonusFeatIdsForBloodline("abyssal"),
        )
        val character = bloodrager(6, bloodline = "abyssal")
        assertTrue(BloodragerBloodlines.isBloodlineBonusFeat(character, "power_attack"))
        assertTrue(BloodragerBloodlines.isBloodlineBonusFeat(character, "toughness"))
        assertTrue(
            "cleave is abyssal-only, not on destinied",
            !BloodragerBloodlines.isBloodlineBonusFeat(
                bloodrager(6, bloodline = "destined"),
                "cleave",
            ),
        )
        // Sheet shows the feature id at 6th
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(
            sheet.classFeatures.any {
                it == "bloodrager_bloodline_bonus_feat" || it == "bloodrager_bloodline_feat"
            },
        )
    }

    @Test
    fun `steelblood and spelleater archetype pools and heavy armor`() {
        val steel = bloodrager(7, bloodline = "abyssal").copy(
            levels = (1..7).map { lvl ->
                CharacterLevel(
                    level = lvl,
                    classId = "bloodrager",
                    archetypeIds = setOf("bloodrager_steelblood"),
                    selections = if (lvl == 1) {
                        mapOf(
                            BloodragerBloodlines.BLOODLINE_SELECTION to mapOf("bloodrager_bloodline_abyssal" to 1),
                        )
                    } else emptyMap(),
                )
            },
        )
        val steelSheet = computeCharacterSheet(steel, rules)
        assertTrue(com.grimlore.app.model.ArmorProficiency.HEAVY in steelSheet.armorProficiencyCategories)
        val steelPools = computeTrackedResourceDefinitions(steel, steelSheet, rules)
        assertTrue(steelPools.any { it.id == "bloodrager_blood_deflection" })

        val eater = bloodrager(5, bloodline = "abyssal", bloodrage = true).copy(
            levels = (1..5).map { lvl ->
                CharacterLevel(
                    level = lvl,
                    classId = "bloodrager",
                    archetypeIds = setOf("bloodrager_spelleater"),
                    selections = if (lvl == 1) {
                        mapOf(
                            BloodragerBloodlines.BLOODLINE_SELECTION to mapOf("bloodrager_bloodline_abyssal" to 1),
                        )
                    } else emptyMap(),
                )
            },
            activeEffects = listOf(
                ActiveEffectEntry(id = "br", effectId = BloodragerClass.BLOODRAGE_EFFECT_ID, active = true),
            ),
        )
        val eaterSheet = computeCharacterSheet(eater, rules)
        val eaterPools = computeTrackedResourceDefinitions(eater, eaterSheet, rules)
        assertTrue(eaterPools.any { it.id == "bloodrager_blood_of_life" })
        assertTrue(eaterPools.any { it.id == "bloodrager_spell_eating" })
    }

    @Test
    fun `urban controlled bloodrage grants full str bonus no ac penalty`() {
        val character = bloodrager(1, bloodrage = true, abilities = scores(str = 16, con = 14)).copy(
            levels = listOf(
                CharacterLevel(
                    1, "bloodrager",
                    archetypeIds = setOf("bloodrager_urban_bloodrager"),
                    selections = mapOf(
                        BloodragerBloodlines.BLOODLINE_SELECTION to mapOf("bloodrager_bloodline_abyssal" to 1),
                    ),
                ),
            ),
            activeEffects = listOf(
                ActiveEffectEntry(id = "br", effectId = BloodragerClass.BLOODRAGE_EFFECT_ID, active = true),
            ),
        )
        val sheet = computeCharacterSheet(character, rules)
        // +4 Str only (not Con), no AC penalty
        assertEquals(20, sheet.abilityScores[Ability.STR])
        assertEquals(14, sheet.abilityScores[Ability.CON])
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AlchemistEngineTest {
    private val rules by lazy { defaultRulesDatabase() }

    private fun alchemist(
        levels: Int,
        intScore: Int = 16,
        dexScore: Int = 10,
        selections: Map<Int, Map<String, Map<String, Int>>> = emptyMap(),
    ): Character = Character(
        id = "alchemist-bomb-test",
        name = "Bomb Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            Ability.entries.associateWith { ability ->
                when (ability) {
                    Ability.INT -> intScore
                    Ability.DEX -> dexScore
                    else -> 10
                }
            },
        ),
        levels = (1..levels).map { lv ->
            CharacterLevel(
                level = lv,
                classId = "alchemist",
                selections = selections[lv].orEmpty(),
            )
        },
    )

    @Test
    fun bombDiceAndPoolFormulas() {
        assertEquals(1, AlchemistEngine.bombDamageDice(1))
        assertEquals(1, AlchemistEngine.bombDamageDice(2))
        assertEquals(2, AlchemistEngine.bombDamageDice(3))
        assertEquals(4, AlchemistEngine.bombDamageDice(8))
        assertEquals(10, AlchemistEngine.bombDamageDice(19))
        assertEquals(10, AlchemistEngine.bombDamageDice(20))

        assertEquals(4, AlchemistEngine.bombsPerDay(1, 3)) // L1 Int 16
        assertEquals(12, AlchemistEngine.bombsPerDay(8, 4))
        assertEquals(1, AlchemistEngine.bombsPerDay(1, -5)) // floor at 1

        assertEquals(18, AlchemistEngine.bombSaveDc(8, 4))
        assertEquals(8, AlchemistEngine.splashDamage(8, 4)) // 4 dice + 4 Int
    }

    @Test
    fun levelOneBaseBombActionAndPool() {
        val character = alchemist(1, intScore = 16)
        val sheet = computeCharacterSheet(character, rules)

        assertEquals(4, sheet.alchemistBombsPerDay)
        assertEquals(1, sheet.alchemistBombDamageDice)

        val bombs = resolveTrackedResources(character, sheet, rules)
            .single { it.definition.id == AlchemistEngine.BOMB_POOL }
        assertEquals(4, bombs.definition.maximum)

        val bomb = sheet.classOptionActions.single { it.id == "alchemist_bomb" }
        assertEquals("1d6+3 fire", bomb.damage)
        assertEquals(AlchemistEngine.BOMB_POOL, bomb.resourceId)
        assertEquals(1, bomb.resourceCost)
        // BAB 0 + Dex 0 + Throw Anything +1
        assertEquals(1, bomb.attackBonus)
        assertEquals(13, bomb.saveDc) // 10 + 0 + 3
        assertTrue(bomb.effect.contains("splash"))
    }

    @Test
    fun energyDiscoveriesScaleWithLevelEight() {
        val character = alchemist(
            8, intScore = 18,
            selections = mapOf(
                2 to mapOf("alchemist_discovery_pick" to mapOf("alchemist_discovery_acid_bomb" to 1)),
                4 to mapOf("alchemist_discovery_pick" to mapOf("alchemist_discovery_precise_bombs" to 1)),
                6 to mapOf("alchemist_discovery_pick" to mapOf("alchemist_discovery_concussive_bomb" to 1)),
                8 to mapOf("alchemist_discovery_pick" to mapOf("alchemist_discovery_force_bomb" to 1)),
            ),
        )
        val sheet = computeCharacterSheet(character, rules)
        val actions = sheet.classOptionActions.associateBy { it.id }

        assertEquals("4d6+4 fire", actions.getValue("alchemist_bomb").damage)
        assertEquals("4d6+4 acid", actions.getValue("alchemist_discovery_acid_bomb").damage)
        assertEquals("4d4+4 sonic", actions.getValue("alchemist_discovery_concussive_bomb").damage)
        assertEquals("4d4+4 force", actions.getValue("alchemist_discovery_force_bomb").damage)
        assertEquals(18, actions.getValue("alchemist_discovery_acid_bomb").saveDc)
        // BAB 6 + Dex 0 + Throw Anything 1
        assertEquals(7, actions.getValue("alchemist_discovery_acid_bomb").attackBonus)

        // precise_bombs is passive, not a throw
        val precise = actions.getValue("alchemist_discovery_precise_bombs")
        assertEquals("Passive with bomb", precise.action)
        assertEquals(null, precise.damage)

        val bombs = resolveTrackedResources(character, sheet, rules)
            .single { it.definition.id == AlchemistEngine.BOMB_POOL }
        assertEquals(12, bombs.definition.maximum)
    }

    @Test
    fun preciseBombsIsNotClassifiedAsEnergyThrow() {
        assertFalse(AlchemistEngine.isEnergyBombDiscovery("alchemist_discovery_precise_bombs"))
        assertFalse(AlchemistEngine.isBombThrowDiscovery("alchemist_discovery_precise_bombs"))
        assertTrue(AlchemistEngine.isEnergyBombDiscovery("alchemist_discovery_acid_bomb"))
    }

    @Test
    fun madnessBombReducesNormalDiceInsteadOfChangingTheirSize() {
        val action = AlchemistEngine.classActions(
            character = alchemist(12),
            features = setOf(AlchemistEngine.FEATURE_BOMB),
            selectedOptionIds = setOf("alchemist_discovery_madness_bomb"),
            intMod = 3,
            rangedTouchAttackBonus = 9,
        ).single { it.id == "alchemist_discovery_madness_bomb" }

        assertEquals("4d6+3 fire + 1d4 Wis", action.damage)
        assertTrue("Reduce normal bomb damage by 2d6" in action.effect)
        assertFalse("halves Wis" in action.effect)
    }

    @Test
    fun baseMutagenModifiersAndDrinkActions() {
        val character = alchemist(4, intScore = 16).copy(
            activeEffects = listOf(
                com.grimlore.app.model.ActiveEffectEntry(
                    "mutagen",
                    effectId = "alchemist_mutagen_strength",
                    active = true,
                ),
            ),
        )
        val sheet = computeCharacterSheet(character, rules)
        // STR 10+4=14, INT 16-2=14, natural armor via AC
        assertEquals(14, sheet.abilityScores[Ability.STR])
        assertEquals(14, sheet.abilityScores[Ability.INT])

        val drinks = sheet.classOptionActions.filter { it.id.startsWith("alchemist_mutagen_") }
        assertEquals(3, drinks.size)
        assertTrue(drinks.all { it.resourceId == AlchemistEngine.MUTAGEN_POOL })

        val pool = resolveTrackedResources(character, sheet, rules)
            .single { it.definition.id == AlchemistEngine.MUTAGEN_POOL }
        assertEquals(1, pool.definition.maximum)
        assertEquals(40, AlchemistEngine.mutagenDurationMinutes(4, setOf(AlchemistEngine.FEATURE_MUTAGEN)))
    }

    @Test
    fun greaterMutagenTwoPhysicals() {
        val character = alchemist(
            12, intScore = 18,
            selections = mapOf(
                12 to mapOf(
                    "alchemist_discovery_pick" to mapOf(AlchemistEngine.DISCOVERY_GREATER_MUTAGEN to 1),
                ),
            ),
        ).copy(
            alchemistMutagenSecondary = Ability.DEX,
            activeEffects = listOf(
                com.grimlore.app.model.ActiveEffectEntry(
                    "mutagen",
                    effectId = "alchemist_mutagen_strength",
                    active = true,
                ),
            ),
        )
        val sheet = computeCharacterSheet(character, rules)
        // STR +6, DEX +4, INT -2, WIS -2
        assertEquals(16, sheet.abilityScores[Ability.STR]) // 10+6
        assertEquals(14, sheet.abilityScores[Ability.DEX]) // 10+4
        assertEquals(16, sheet.abilityScores[Ability.INT]) // 18-2
        assertEquals(8, sheet.abilityScores[Ability.WIS]) // 10-2
        assertEquals(4, AlchemistEngine.mutagenNaturalArmorBonus(AlchemistEngine.MutagenTier.GREATER))
    }

    @Test
    fun grandAndTrueMutagenTiers() {
        assertEquals(
            mapOf(Ability.STR to 8, Ability.DEX to 6, Ability.CON to 4),
            AlchemistEngine.physicalBonuses(Ability.STR, Ability.DEX, AlchemistEngine.MutagenTier.GRAND),
        )
        assertEquals(
            mapOf(Ability.STR to 8, Ability.DEX to 8, Ability.CON to 8),
            AlchemistEngine.physicalBonuses(Ability.STR, Ability.DEX, AlchemistEngine.MutagenTier.TRUE),
        )
        assertEquals(
            8,
            AlchemistEngine.mutagenModifiers(Ability.STR, null, AlchemistEngine.MutagenTier.TRUE)
                .first { it.target == com.grimlore.app.model.StatTarget.ARMOR_CLASS }.amount,
        )
        assertEquals(
            720, // 60 min/level × 12
            AlchemistEngine.mutagenDurationMinutes(
                12,
                setOf(AlchemistEngine.FEATURE_MUTAGEN, AlchemistEngine.FEATURE_PERSISTENT_MUTAGEN),
            ),
        )
        assertEquals(2, AlchemistEngine.mutagenDosesPerDay(setOf(AlchemistEngine.DISCOVERY_INFUSE_MUTAGEN)))
    }

    @Test
    fun feralMutagenStillGrantsNaturalAttacks() {
        val character = alchemist(
            2, intScore = 16,
            selections = mapOf(
                2 to mapOf(
                    "alchemist_discovery_pick" to mapOf(AlchemistEngine.DISCOVERY_FERAL_MUTAGEN to 1),
                ),
            ),
        ).copy(
            activeEffects = listOf(
                com.grimlore.app.model.ActiveEffectEntry(
                    "mutagen",
                    effectId = "alchemist_mutagen_strength",
                    active = true,
                ),
            ),
        )
        val sheet = computeCharacterSheet(character, rules)
        assertEquals(3, sheet.naturalAttacks.sumOf { it.count })
    }
}

package com.grimlore.app.engine

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies KineticistEngine's blast damage formulas against Occult Adventures p. 15-16 (direct
 * PDF extraction, not memory). Found and fixed during the 2026-08-05 Grok-occult-work audit: the
 * previous implementation only tracked dice count and displayed a literal "+Con" placeholder
 * string instead of a computed flat bonus, and didn't distinguish physical vs. energy blasts,
 * whose flat-bonus math differs (full Con mod + a per-die +1, vs. half Con mod and no per-die +1).
 */
class KineticistEngineTest {

    @Test
    fun `physical blast damage adds a per-die flat bonus plus full constitution modifier`() {
        // 1st level: 1d6+1 + Con mod.
        assertEquals(1, KineticistEngine.blastDamageDice(1))
        assertEquals(1 + 3, KineticistEngine.blastDamageFlatBonus(1, conMod = 3, isPhysical = true))
        assertEquals("1d6+4", KineticistEngine.blastDamageDisplay(1, conMod = 3, isPhysical = true))

        // 8th level: dice = 1 + 7/2 = 4; physical flat = 4 dice + Con mod.
        assertEquals(4, KineticistEngine.blastDamageDice(8))
        assertEquals(4 + 3, KineticistEngine.blastDamageFlatBonus(8, conMod = 3, isPhysical = true))
        assertEquals("4d6+7", KineticistEngine.blastDamageDisplay(8, conMod = 3, isPhysical = true))
    }

    @Test
    fun `energy blast damage has no per-die flat bonus and only half constitution modifier`() {
        // 8th level, Con mod +3: energy flat = floor(3/2) = 1, no per-die bonus.
        assertEquals(1, KineticistEngine.blastDamageFlatBonus(8, conMod = 3, isPhysical = false))
        assertEquals("4d6+1", KineticistEngine.blastDamageDisplay(8, conMod = 3, isPhysical = false))

        // Negative Con mod rounds toward negative infinity (PF1e convention): -1/2 -> -1.
        assertEquals(-1, KineticistEngine.blastDamageFlatBonus(8, conMod = -1, isPhysical = false))
        assertEquals("4d6-1", KineticistEngine.blastDamageDisplay(8, conMod = -1, isPhysical = false))
    }

    @Test
    fun `zero flat bonus omits the plus sign`() {
        assertEquals("1d6", KineticistEngine.blastDamageDisplay(1, conMod = 0, isPhysical = false))
    }

    @Test
    fun `element blast types match Occult Adventures Kinetic Blasts entries`() {
        val byElement = com.grimlore.app.content.KineticistElements.elements.associate { element ->
            element.key to com.grimlore.app.content.KineticistElements.simpleBlastsForElement(element.key)
        }
        assertEquals(listOf("Telekinetic Blast"), byElement.getValue("aether").map { it.name })
        assertEquals(setOf("Electric Blast", "Air Blast"), byElement.getValue("air").map { it.name }.toSet())
        assertEquals(listOf("Earth Blast"), byElement.getValue("earth").map { it.name })
        assertEquals(listOf("Fire Blast"), byElement.getValue("fire").map { it.name })
        assertEquals(setOf("Cold Blast", "Water Blast"), byElement.getValue("water").map { it.name }.toSet())
        assertEquals(false, byElement.getValue("air").first { it.name == "Electric Blast" }.isPhysical)
        assertEquals(true, byElement.getValue("air").first { it.name == "Air Blast" }.isPhysical)
    }

    @Test
    fun `air and water physical blast variants are selectable without breaking legacy option ids`() {
        val options = com.grimlore.app.content.KineticistElements.elementOptions.associateBy { it.id }
        assertEquals("Electric Blast", com.grimlore.app.content.KineticistElements.simpleBlastFromElementOptionId("kineticist_element_air")?.name)
        assertEquals("Cold Blast", com.grimlore.app.content.KineticistElements.simpleBlastFromElementOptionId("kineticist_element_water")?.name)
        assertEquals("Air Blast", com.grimlore.app.content.KineticistElements.simpleBlastFromElementOptionId("kineticist_element_air_air_blast")?.name)
        assertEquals("Water Blast", com.grimlore.app.content.KineticistElements.simpleBlastFromElementOptionId("kineticist_element_water_water_blast")?.name)
        assertEquals(7, options.size)
        assertEquals(
            setOf(com.grimlore.app.content.KineticistElements.ELEMENT_POOL),
            options.values.map { it.poolId }.toSet(),
        )
        assertEquals(
            setOf(com.grimlore.app.content.KineticistElements.EXPANDED_ELEMENT_POOL),
            com.grimlore.app.content.KineticistElements.expandedElementOptions.map { it.poolId }.toSet(),
        )

        val airPhysical = com.grimlore.app.model.Character(
            id = "air-physical",
            name = "Air Kineticist",
            alignment = com.grimlore.app.model.Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = com.grimlore.app.model.AbilityScores(
                com.grimlore.app.model.Ability.entries.associateWith { 14 },
            ),
            levels = listOf(
                com.grimlore.app.model.CharacterLevel(
                    1,
                    "kineticist",
                    selections = mapOf(
                        com.grimlore.app.content.KineticistElements.ELEMENT_SELECTION to
                            mapOf("kineticist_element_air_air_blast" to 1),
                    ),
                ),
            ),
        )
        val action = KineticistEngine.classActions(airPhysical, emptySet(), 2, 0, 2).first()
        assertEquals("Air Blast", action.name)
        assertEquals("Standard (ranged attack)", action.action)
    }

    @Test
    fun `expanded element must grant an unowned blast when its element has one`() {
        fun character(expandedOption: String) = com.grimlore.app.model.Character(
            id = "expanded-air",
            name = "Expanded Air",
            alignment = com.grimlore.app.model.Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = com.grimlore.app.model.AbilityScores(
                com.grimlore.app.model.Ability.entries.associateWith { 14 },
            ),
            levels = (1..7).map { level ->
                com.grimlore.app.model.CharacterLevel(
                    level,
                    "kineticist",
                    selections = when (level) {
                        1 -> mapOf(
                            com.grimlore.app.content.KineticistElements.ELEMENT_SELECTION to
                                mapOf("kineticist_element_air" to 1),
                        )
                        7 -> mapOf(
                            com.grimlore.app.content.KineticistElements.EXPANDED_ELEMENT_SELECTION to
                                mapOf(expandedOption to 1),
                        )
                        else -> emptyMap()
                    },
                )
            },
        )
        val rules = com.grimlore.app.content.defaultRulesDatabase()
        val duplicate = computeSelectionViolations(character("kineticist_expanded_air"), rules)
        assertTrue(duplicate.any { it.optionId == "kineticist_expanded_air" && "not already known" in it.message })
        val otherBlast = computeSelectionViolations(character("kineticist_expanded_air_air_blast"), rules)
        assertFalse(otherBlast.any { it.optionId == "kineticist_expanded_air_air_blast" && "not already known" in it.message })
    }

    @Test
    fun `composite catalog is complete typed and eligibility driven`() {
        assertEquals(13, com.grimlore.app.content.KineticistElements.compositeSpecs.size)
        val specs = com.grimlore.app.content.KineticistElements.compositeSpecs.associateBy { it.id }
        assertTrue(specs.getValue("kineticist_composite_blizzard").isPhysical)
        assertFalse(specs.getValue("kineticist_composite_blue_flame").isPhysical)
        assertTrue(specs.getValue("kineticist_composite_force").usesSimpleEnergyDamage)
        assertTrue(specs.getValue("kineticist_composite_aetheric_boost").boostsAnotherBlast)

        fun kineticist(primary: String, expanded: String, level: Int = 7) =
            com.grimlore.app.model.Character(
                id = "composite-$primary-$expanded",
                name = "Composite Kineticist",
                alignment = com.grimlore.app.model.Alignment.TRUE_NEUTRAL,
                raceId = "human",
                baseAbilityScores = com.grimlore.app.model.AbilityScores(
                    com.grimlore.app.model.Ability.entries.associateWith { 14 },
                ),
                levels = (1..level).map { current ->
                    com.grimlore.app.model.CharacterLevel(
                        current,
                        "kineticist",
                        selections = when (current) {
                            1 -> mapOf(
                                com.grimlore.app.content.KineticistElements.ELEMENT_SELECTION to mapOf(primary to 1),
                            )
                            7 -> mapOf(
                                com.grimlore.app.content.KineticistElements.EXPANDED_ELEMENT_SELECTION to mapOf(expanded to 1),
                            )
                            else -> emptyMap()
                        },
                    )
                },
            )

        val fire = kineticist("kineticist_element_fire", "kineticist_expanded_fire")
        assertEquals(
            listOf("kineticist_composite_blue_flame"),
            KineticistEngine.eligibleCompositeBlasts(fire).map { it.id },
        )
        val blueFlame = KineticistEngine.classActions(fire, emptySet(), 2, 5, 2)
            .single { it.id == "kineticist_composite_blue_flame" }
        assertEquals("Standard (ranged touch)", blueFlame.action)
        assertEquals("8d6+1 (fire)", blueFlame.damage)
        assertEquals(2, blueFlame.resourceCost)

        val air = kineticist("kineticist_element_air", "kineticist_expanded_air_air_blast")
        assertTrue(KineticistEngine.eligibleCompositeBlasts(air).any { it.id == "kineticist_composite_thunderstorm" })
        val thunderstorm = KineticistEngine.classActions(air, emptySet(), 2, 5, 2)
            .single { it.id == "kineticist_composite_thunderstorm" }
        assertEquals("Standard (ranged attack)", thunderstorm.action)
        assertEquals("8d6+10 (half bludgeoning, half electricity)", thunderstorm.damage)

        val specialized = kineticist("kineticist_element_fire", "kineticist_expanded_fire", level = 16)
        assertEquals(
            1,
            KineticistEngine.classActions(specialized, emptySet(), 2, 12, 2)
                .single { it.id == "kineticist_composite_blue_flame" }.resourceCost,
        )
    }

    @Test
    fun `elemental overflow derives from accepted burn and chosen physical ability priority`() {
        assertEquals(0, KineticistEngine.overflowAttackBonus(2, 3))
        assertEquals(1, KineticistEngine.overflowAttackBonus(3, 3))
        assertEquals(2, KineticistEngine.overflowAttackBonus(6, 3))
        assertEquals(4, KineticistEngine.overflowDamageBonus(6, 3))
        assertEquals(
            mapOf(com.grimlore.app.model.Ability.STR to 2, com.grimlore.app.model.Ability.DEX to 2),
            KineticistEngine.overflowAbilityBonuses(
                6,
                3,
                listOf(com.grimlore.app.model.Ability.STR, com.grimlore.app.model.Ability.DEX),
            ),
        )
        assertEquals(
            mapOf(
                com.grimlore.app.model.Ability.CON to 6,
                com.grimlore.app.model.Ability.DEX to 4,
                com.grimlore.app.model.Ability.STR to 2,
            ),
            KineticistEngine.overflowAbilityBonuses(
                16,
                7,
                listOf(com.grimlore.app.model.Ability.CON, com.grimlore.app.model.Ability.DEX),
            ),
        )

        val levels = (1..6).map { level ->
            com.grimlore.app.model.CharacterLevel(
                level,
                "kineticist",
                selections = when (level) {
                    1 -> mapOf(
                        com.grimlore.app.content.KineticistElements.ELEMENT_SELECTION to mapOf("kineticist_element_fire" to 1),
                    )
                    6 -> mapOf(
                        com.grimlore.app.content.KineticistElements.OVERFLOW_FIRST_SELECTION to mapOf("kineticist_overflow_str" to 1),
                        com.grimlore.app.content.KineticistElements.OVERFLOW_SECOND_SELECTION to mapOf("kineticist_overflow_dex" to 1),
                    )
                    else -> emptyMap()
                },
            )
        }
        val burned = com.grimlore.app.model.Character(
            id = "burned-kineticist",
            name = "Burned Kineticist",
            alignment = com.grimlore.app.model.Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = com.grimlore.app.model.AbilityScores(
                com.grimlore.app.model.Ability.entries.associateWith { 14 },
            ),
            levels = levels,
            trackedResources = mapOf(
                "kineticist_burn" to com.grimlore.app.model.TrackedResourceState(current = 2),
            ),
        )
        assertEquals(3, KineticistEngine.acceptedBurn(burned, conMod = 2))
        val action = KineticistEngine.classActions(
            burned,
            setOf("kineticist_elemental_overflow"),
            conMod = 2,
            bab = 4,
            dexMod = 2,
        ).first()
        assertEquals(8, action.attackBonus)
        assertEquals("3d6+5 (fire)", action.damage)
        val modifiers = KineticistEngine.resolveModifiers(
            burned,
            setOf("kineticist_elemental_overflow"),
            conMod = 2,
        )
        assertTrue(modifiers.any { it.target == com.grimlore.app.model.StatTarget.ABILITY_STR && it.amount == 2 })
        assertTrue(modifiers.any { it.target == com.grimlore.app.model.StatTarget.ABILITY_DEX && it.amount == 2 })

        val rested = burned.copy(trackedResources = emptyMap())
        assertEquals(0, KineticistEngine.acceptedBurn(rested, conMod = 2))
        val restedModifiers = KineticistEngine.resolveModifiers(rested, setOf("kineticist_elemental_overflow"), 2)
        assertTrue(restedModifiers.none {
            it.target in setOf(
                com.grimlore.app.model.StatTarget.ABILITY_STR,
                com.grimlore.app.model.StatTarget.ABILITY_DEX,
                com.grimlore.app.model.StatTarget.ABILITY_CON,
            )
        })
    }

    @Test
    fun `elemental overflow ability priorities must be different`() {
        val character = com.grimlore.app.model.Character(
            id = "overflow-priority",
            name = "Overflow Priority",
            alignment = com.grimlore.app.model.Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = com.grimlore.app.model.AbilityScores(
                com.grimlore.app.model.Ability.entries.associateWith { 14 },
            ),
            levels = (1..6).map { level ->
                com.grimlore.app.model.CharacterLevel(
                    level,
                    "kineticist",
                    selections = when (level) {
                        1 -> mapOf(
                            com.grimlore.app.content.KineticistElements.ELEMENT_SELECTION to mapOf("kineticist_element_fire" to 1),
                        )
                        6 -> mapOf(
                            com.grimlore.app.content.KineticistElements.OVERFLOW_FIRST_SELECTION to mapOf("kineticist_overflow_str" to 1),
                            com.grimlore.app.content.KineticistElements.OVERFLOW_SECOND_SELECTION to mapOf("kineticist_overflow_str" to 1),
                        )
                        else -> emptyMap()
                    },
                )
            },
        )
        val violations = computeSelectionViolations(character, com.grimlore.app.content.defaultRulesDatabase())
        assertTrue(violations.any { "two different physical abilities" in it.message })
    }

    @Test
    fun `physical blast action targets normal AC while energy blast targets touch AC`() {
        fun kineticist(element: String) = com.grimlore.app.model.Character(
            id = "kineticist-$element",
            name = "Kineticist",
            alignment = com.grimlore.app.model.Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = com.grimlore.app.model.AbilityScores(
                com.grimlore.app.model.Ability.entries.associateWith { 14 },
            ),
            levels = listOf(
                com.grimlore.app.model.CharacterLevel(
                    level = 1,
                    classId = "kineticist",
                    selections = mapOf(
                        com.grimlore.app.content.KineticistElements.ELEMENT_SELECTION to
                            mapOf("kineticist_element_$element" to 1),
                    ),
                ),
            ),
        )
        val physical = KineticistEngine.classActions(kineticist("earth"), emptySet(), 2, 0, 2).first()
        val energy = KineticistEngine.classActions(kineticist("fire"), emptySet(), 2, 0, 2).first()
        assertEquals("Standard (ranged attack)", physical.action)
        assertEquals("Standard (ranged touch)", energy.action)
    }

    @Test
    fun `elemental defenses use their actual defense mechanics instead of energy resistance approximations`() {
        fun kineticist(element: String, level: Int) = com.grimlore.app.model.Character(
            id = "defense-$element",
            name = "Defense Kineticist",
            alignment = com.grimlore.app.model.Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = com.grimlore.app.model.AbilityScores(
                com.grimlore.app.model.Ability.entries.associateWith { 14 },
            ),
            levels = (1..level).map { classLevel ->
                com.grimlore.app.model.CharacterLevel(
                    level = classLevel,
                    classId = "kineticist",
                    selections = if (classLevel == 1) {
                        mapOf(
                            com.grimlore.app.content.KineticistElements.ELEMENT_SELECTION to
                                mapOf("kineticist_element_$element" to 1),
                        )
                    } else {
                        emptyMap()
                    },
                )
            },
        )
        val defenseFeature = setOf("kineticist_elemental_defense")
        val earth = KineticistEngine.resolveModifiers(kineticist("earth", 10), defenseFeature, 2)
        assertTrue(earth.any {
            it.target == com.grimlore.app.model.StatTarget.DAMAGE_REDUCTION &&
                it.amount == 5 && it.descriptor == "adamantine"
        })
        assertTrue(earth.none { it.bonusType == com.grimlore.app.model.BonusType.NATURAL_ARMOR })

        val water = KineticistEngine.resolveModifiers(kineticist("water", 10), defenseFeature, 2)
        assertTrue(water.any {
            it.target == com.grimlore.app.model.StatTarget.ARMOR_CLASS &&
                it.amount == 4 && it.bonusType == com.grimlore.app.model.BonusType.SHIELD
        })
        assertTrue(water.none { it.target == com.grimlore.app.model.StatTarget.TOUCH_ARMOR_CLASS })

        for (element in listOf("air", "fire")) {
            val modifiers = KineticistEngine.resolveModifiers(kineticist(element, 10), defenseFeature, 2)
            assertTrue(modifiers.none {
                it.target in setOf(
                    com.grimlore.app.model.StatTarget.RESISTANCE_FIRE,
                    com.grimlore.app.model.StatTarget.RESISTANCE_COLD,
                    com.grimlore.app.model.StatTarget.RESISTANCE_ELECTRICITY,
                )
            })
        }
        for (element in listOf("aether", "air", "earth", "fire", "water")) {
            assertTrue(KineticistEngine.elementalDefenseEffect(element, 10)?.isNotBlank() == true)
        }
    }

    @Test
    fun `wild talent catalog carries source level burn and element restrictions`() {
        val infusions = com.grimlore.app.content.KineticistElements.infusionSpecById
        assertEquals(48, infusions.size)
        assertEquals(2, infusions.getValue("kineticist_infusion_bowling_infusion").minLevel)
        assertEquals(2, infusions.getValue("kineticist_infusion_bowling_infusion").burn)
        assertEquals(setOf("aether", "earth"), infusions.getValue("kineticist_infusion_bowling_infusion").allowedElements)
        assertEquals(3, infusions.getValue("kineticist_infusion_torrent").minLevel)
        assertEquals(setOf("air", "fire", "water"), infusions.getValue("kineticist_infusion_torrent").allowedElements)
        assertEquals(1, infusions.getValue("kineticist_infusion_kinetic_blade").burn)

        val utilities = com.grimlore.app.content.KineticistElements.utilitySpecById
        assertEquals(80, utilities.size)
        assertEquals("Firesight", utilities.getValue("kineticist_util_heatsight").name)
        assertEquals(3, utilities.getValue("kineticist_util_heatsight").minLevel)
        assertEquals(1, utilities.getValue("kineticist_util_flame_shield").burn)
        assertEquals(8, utilities.getValue("kineticist_util_weather_master").minLevel)
    }

    @Test
    fun `wild talent prerequisites enforce elemental focus`() {
        fun kineticist(element: String) = com.grimlore.app.model.Character(
            id = "wild-talent-$element",
            name = "Wild Talent Test",
            alignment = com.grimlore.app.model.Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = com.grimlore.app.model.AbilityScores(
                com.grimlore.app.model.Ability.entries.associateWith { 14 },
            ),
            levels = (1..5).map { level ->
                com.grimlore.app.model.CharacterLevel(
                    level,
                    "kineticist",
                    selections = when (level) {
                        1 -> mapOf(
                            com.grimlore.app.content.KineticistElements.ELEMENT_SELECTION to
                                mapOf("kineticist_element_$element" to 1),
                        )
                        5 -> mapOf(
                            com.grimlore.app.content.KineticistElements.INFUSION_SELECTION to
                                mapOf("kineticist_infusion_bowling_infusion" to 1),
                        )
                        else -> emptyMap()
                    },
                )
            },
        )

        val rules = com.grimlore.app.content.defaultRulesDatabase()
        assertTrue(computeSelectionViolations(kineticist("fire"), rules).any {
            it.optionId == "kineticist_infusion_bowling_infusion"
        })
        assertFalse(computeSelectionViolations(kineticist("earth"), rules).any {
            it.optionId == "kineticist_infusion_bowling_infusion"
        })
    }

    @Test
    fun `selected wild talents become live actions with correct burn`() {
        val character = com.grimlore.app.model.Character(
            id = "wild-talent-actions",
            name = "Wild Talent Actions",
            alignment = com.grimlore.app.model.Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = com.grimlore.app.model.AbilityScores(
                com.grimlore.app.model.Ability.entries.associateWith { 14 },
            ),
            levels = (1..10).map { level ->
                com.grimlore.app.model.CharacterLevel(
                    level,
                    "kineticist",
                    selections = when (level) {
                        1 -> mapOf(
                            com.grimlore.app.content.KineticistElements.ELEMENT_SELECTION to
                                mapOf("kineticist_element_fire" to 1),
                            com.grimlore.app.content.KineticistElements.INFUSION_SELECTION to
                                mapOf("kineticist_infusion_kinetic_blade" to 1),
                        )
                        9 -> mapOf(
                            com.grimlore.app.content.KineticistElements.INFUSION_SELECTION to
                                mapOf("kineticist_infusion_flash_infusion" to 1),
                        )
                        10 -> mapOf(
                            com.grimlore.app.content.KineticistElements.UTILITY_SELECTION to
                                mapOf("kineticist_util_flame_shield" to 1),
                        )
                        else -> emptyMap()
                    },
                )
            },
        )

        assertEquals(2, KineticistEngine.infusionSpecializationReduction(10))
        val actions = KineticistEngine.classActions(character, emptySet(), conMod = 3, bab = 8, dexMod = 2)
            .associateBy { it.id }
        assertEquals(0, actions.getValue("kineticist_infusion_kinetic_blade").resourceCost)
        assertEquals(null, actions.getValue("kineticist_infusion_kinetic_blade").resourceId)
        assertEquals(1, actions.getValue("kineticist_infusion_flash_infusion").resourceCost)
        assertEquals("kineticist_burn", actions.getValue("kineticist_infusion_flash_infusion").resourceId)
        assertEquals(1, actions.getValue("kineticist_util_flame_shield").resourceCost)
        assertEquals("kineticist_burn", actions.getValue("kineticist_util_flame_shield").resourceId)
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.TrackedResourceState
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.Prerequisite
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies OccultistEngine's Energy Ray damage formula against Occult Adventures p. 55 (direct
 * PDF extraction, not memory). Found and fixed during the 2026-08-05 Grok-occult-work audit: the
 * previous implementation showed a flat, un-level-scaled text description ("Ranged touch energy
 * (1 focus)") with no damage number at all.
 */
class OccultistEngineTest {

    private fun occultist(
        level: Int,
        implementIds: Set<String> = emptySet(),
        focusPowerId: String? = null,
        physicalEnhancementOptionId: String? = null,
        masteryOptionId: String? = null,
        trackedResources: Map<String, TrackedResourceState> = emptyMap(),
    ) = Character(
        id = "occultist-$level",
        name = "Occultist Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 14 }),
        levels = (1..level).map { classLevel ->
            CharacterLevel(
                level = classLevel,
                classId = "occultist",
                selections = buildMap {
                    if (classLevel == 1 && implementIds.isNotEmpty()) put(
                        com.grimlore.app.content.OccultistImplements.IMPLEMENT_SELECTION,
                        implementIds.associateWith { 1 },
                    )
                    val focusSelectionLevel = if (level % 2 == 1) level else (level - 1).coerceAtLeast(1)
                    if (classLevel == focusSelectionLevel && focusPowerId != null) put(
                        com.grimlore.app.content.OccultistImplements.FOCUS_POWER_SELECTION,
                        mapOf(focusPowerId to 1),
                    )
                    if (classLevel == 1 && physicalEnhancementOptionId != null) put(
                        com.grimlore.app.content.OccultistImplements.PHYSICAL_ENHANCEMENT_SELECTION,
                        mapOf(physicalEnhancementOptionId to 1),
                    )
                    if (classLevel == 20 && masteryOptionId != null) put(
                        com.grimlore.app.content.OccultistImplements.IMPLEMENT_MASTERY_SELECTION,
                        mapOf(masteryOptionId to 1),
                    )
                },
            )
        },
        trackedResources = trackedResources,
    )

    @Test
    fun `energy ray dice scale every two levels and cap at 10d6`() {
        assertEquals(1, OccultistEngine.energyRayDamageDice(1))
        assertEquals(2, OccultistEngine.energyRayDamageDice(3))
        assertEquals(3, OccultistEngine.energyRayDamageDice(5))
        assertEquals(10, OccultistEngine.energyRayDamageDice(19))
        assertEquals(10, OccultistEngine.energyRayDamageDice(20))
        assertEquals(0, OccultistEngine.energyRayDamageDice(0))
    }

    @Test
    fun `focus powers spend from their implement and use source base costs`() {
        assertEquals("occultist_invest_evocation", OccultistEngine.focusPowerResourceId("occultist_power_energy_ray"))
        assertEquals("occultist_invest_illusion", OccultistEngine.focusPowerResourceId("occultist_power_shadow_beast"))
        assertEquals(3, OccultistEngine.focusPowerBaseCost("occultist_power_globe_of_negation"))
        assertEquals(2, OccultistEngine.focusPowerBaseCost("occultist_power_planar_ward"))
        assertEquals(2, OccultistEngine.focusPowerBaseCost("occultist_power_energy_blast"))
        assertEquals(1, OccultistEngine.focusPowerBaseCost("occultist_power_shadow_beast"))
        assertEquals(1, OccultistEngine.focusPowerBaseCost("occultist_power_soulbound_puppet"))
        assertEquals(1, OccultistEngine.focusPowerBaseCost("occultist_power_telekinetic_mastery"))
        assertEquals(1, OccultistEngine.focusPowerBaseCost("occultist_power_unseen"))
    }

    @Test
    fun `core focus power minimum levels match Occult Adventures`() {
        fun minimum(id: String): Int = com.grimlore.app.content.OccultistImplements.focusPowers
            .single { it.id == id }
            .prerequisites
            .filterIsInstance<Prerequisite.HasClassLevel>()
            .singleOrNull()?.level ?: 1

        val expected = mapOf(
            "occultist_power_energy_shield" to 3,
            "occultist_power_flesh_mend" to 3,
            "occultist_power_side_step" to 7,
            "occultist_power_danger_sight" to 3,
            "occultist_power_mind_eye" to 5,
            "occultist_power_object_seer" to 7,
            "occultist_power_binding_pattern" to 7,
            "occultist_power_energy_ward" to 7,
            "occultist_power_wall_of_power" to 9,
            "occultist_power_shadow_beast" to 9,
            "occultist_power_pain_wave" to 7,
            "occultist_power_telekinetic_mastery" to 9,
        )
        expected.forEach { (id, level) -> assertEquals("minimum for $id", level, minimum(id)) }
        assertEquals(1, minimum("occultist_power_planar_ward"))
        assertEquals(1, minimum("occultist_power_necromantic_servant"))
        assertEquals(1, minimum("occultist_power_size_alteration"))
        assertEquals(1, minimum("occultist_power_light_matrix"))
        assertTrue(com.grimlore.app.content.OccultistImplements.focusPowers.none {
            it.id == "occultist_power_read_future" || it.id == "occultist_power_quill"
        })
    }

    @Test
    fun `all 56 source focus powers expose operational live mechanics`() {
        val implements = com.grimlore.app.content.OccultistImplements.implementOptions.map { it.id }.toSet()
        val powers = com.grimlore.app.content.OccultistImplements.focusPowers.map { it.id }.toSet()
        assertEquals(56, powers.size)
        val base = occultist(level = 20, implementIds = implements)
        val first = base.levels.first().copy(
            selections = base.levels.first().selections + mapOf(
                com.grimlore.app.content.OccultistImplements.FOCUS_POWER_SELECTION to powers.associateWith { 1 },
            ),
        )
        val character = base.copy(levels = listOf(first) + base.levels.drop(1))

        val actions = OccultistEngine.classActions(
            character = character,
            features = emptySet(),
            intMod = 2,
            meleeTouchAttackBonus = 17,
            rangedTouchAttackBonus = 19,
        ).filter { it.category == "Occultist Focus Power" }

        assertEquals(powers, actions.map { it.id }.toSet())
        assertEquals(56, actions.size)
        assertTrue(actions.none { it.action == "Varies" || it.effect.isBlank() })
        assertTrue(actions.all { it.resourceId == OccultistEngine.focusPowerResourceId(it.id) })

        val byId = actions.associateBy { it.id }
        assertEquals(19, byId.getValue("occultist_power_energy_ray").attackBonus)
        assertEquals("10d6 energy", byId.getValue("occultist_power_energy_ray").damage)
        assertEquals(19, byId.getValue("occultist_power_color_beam").attackBonus)
        assertEquals(22, byId.getValue("occultist_power_color_beam").saveDc)
        assertEquals(17, byId.getValue("occultist_power_flesh_rot").attackBonus)
        assertEquals("5d8+20", byId.getValue("occultist_power_flesh_rot").damage)
        assertEquals("5d8+20 healing", byId.getValue("occultist_power_flesh_mend").damage)
        assertEquals("2d6+20 energy to each creature passing through", byId.getValue("occultist_power_wall_of_power").damage)
        assertEquals(17, byId.getValue("occultist_power_light_matrix").attackBonus)
        assertEquals(22, byId.getValue("occultist_power_light_matrix").saveDc)
        assertEquals(1, byId.getValue("occultist_power_mirage").resourceCost)
        assertEquals(1, byId.getValue("occultist_power_unraveling").resourceCost)
        assertEquals(1, byId.getValue("occultist_power_purge_corruption").resourceCost)
    }

    @Test
    fun `implement mastery selects an owned school and scales its powers and focus`() {
        val rules = defaultRulesDatabase()
        val grant = rules.classes.getValue("occultist").selectionGrantsByLevel.getValue(20)
            .single { it.selectionKey == com.grimlore.app.content.OccultistImplements.IMPLEMENT_MASTERY_SELECTION }
        assertEquals(1, grant.count)
        val option = rules.selectableOptions.getValue("occultist_mastery_evocation")
        assertTrue(option.prerequisites.contains(Prerequisite.HasSelection("occultist_implement_evocation")))

        val character = occultist(
            level = 20,
            implementIds = setOf("occultist_implement_evocation", "occultist_implement_abjuration"),
            focusPowerId = "occultist_power_wall_of_power",
            masteryOptionId = "occultist_mastery_evocation",
        )
        assertTrue(
            computeSelectionViolations(character, rules).none {
                it.selectionKey == com.grimlore.app.content.OccultistImplements.IMPLEMENT_MASTERY_SELECTION
            },
        )
        assertEquals(setOf("evocation"), OccultistEngine.selectedMasteredImplementKeys(character))
        assertEquals(26, OccultistEngine.totalMentalFocusMaximum(character, 2))
        assertEquals(4, OccultistEngine.investedFocus(character, "evocation"))
        assertEquals(22, OccultistEngine.uninvestedFocus(character, 20, 2))
        assertEquals(26, OccultistEngine.focusAccountingTotal(character, 20, 2))

        val pools = OccultistEngine.resourcePools(character, 2, setOf("occultist_mental_focus"))
        val uninvested = pools.single { it.id == "occultist_mental_focus" }
        val mastered = pools.single { it.id == "occultist_invest_evocation" }
        assertEquals(22, uninvested.maximum)
        assertEquals(22, uninvested.restoredTo)
        assertEquals(26, mastered.maximum)
        assertEquals(4, mastered.restoredTo)

        val actions = OccultistEngine.classActions(character, emptySet(), intMod = 2)
        val wall = actions.single { it.id == "occultist_power_wall_of_power" }
        assertEquals("2d6+24 energy to each creature passing through", wall.damage)
        val ray = actions.single { it.id == "occultist_power_energy_ray" }
        assertEquals("10d6+2 energy", ray.damage)

        val invested = OccultistEngine.investMentalFocus(character, "evocation", 3, 2)
        assertEquals(7, OccultistEngine.investedFocus(invested, "evocation"))
        assertEquals(19, OccultistEngine.uninvestedFocus(invested, 20, 2))
        assertEquals(26, OccultistEngine.focusAccountingTotal(invested, 20, 2))
    }

    @Test
    fun `evocation intense focus augments energy ray and blast`() {
        val character = occultist(
            level = 5,
            implementIds = setOf("occultist_implement_evocation"),
            focusPowerId = "occultist_power_energy_blast",
            trackedResources = mapOf("occultist_invest_evocation" to TrackedResourceState(4)),
        )
        val actions = OccultistEngine.classActions(character, emptySet(), intMod = 2)
        val ray = actions.single { it.id == "occultist_power_energy_ray" }
        assertEquals("3d6+2 energy", ray.damage)
        assertEquals("occultist_invest_evocation", ray.resourceId)
        assertEquals(1, ray.resourceCost)
        val blast = actions.single { it.id == "occultist_power_energy_blast" }
        assertEquals("5d6+2 energy", blast.damage)
        assertEquals(2, blast.resourceCost)
    }

    @Test
    fun `magic item skill applies only to use magic device, not spellcraft`() {
        val character = Character(
            id = "occultist-test",
            name = "Occultist Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = (1..4).map { CharacterLevel(level = it, classId = "occultist") },
        )
        val mods = OccultistEngine.resolveModifiers(character, setOf("occultist_magic_item_skill"))
        assertEquals(listOf(StatTarget.SKILL), mods.map { it.target })
        assertEquals("use_magic_device", mods.single().skillId)
        assertTrue(mods.none { it.skillId == "spellcraft" })
    }

    @Test
    fun `first level grants two implements and each selected implement grants its base focus power`() {
        val rules = defaultRulesDatabase()
        assertEquals(
            com.grimlore.app.content.OccultistImplements.focusPowers.map { it.id }.toSet(),
            com.grimlore.app.content.OccultistImplements.implementByPowerId.keys,
        )
        val firstGrant = rules.classes.getValue("occultist").selectionGrantsByLevel.getValue(1)
            .first { it.selectionKey == com.grimlore.app.content.OccultistImplements.IMPLEMENT_SELECTION }
        assertEquals(2, firstGrant.count)

        val character = occultist(
            level = 1,
            implementIds = setOf("occultist_implement_abjuration", "occultist_implement_evocation"),
            focusPowerId = "occultist_power_energy_shield",
        )
        assertEquals(
            setOf("occultist_power_mind_barrier", "occultist_power_energy_ray", "occultist_power_energy_shield"),
            OccultistEngine.ownedFocusPowerIds(character),
        )
        val actions = OccultistEngine.classActions(character, setOf("occultist_mental_focus"), intMod = 2)
        assertTrue(actions.any { it.id == "occultist_power_mind_barrier" && "Prevent 2 damage" in it.effect })
        assertTrue(actions.any { it.id == "occultist_power_energy_ray" && it.damage == "1d6 energy" })
        assertTrue(actions.any { it.id == "occultist_power_energy_shield" })
        assertTrue(actions.none { it.id == "occultist_power_sudden_insight" })
    }

    @Test
    fun `focus powers require their implement school`() {
        val character = occultist(
            level = 1,
            implementIds = setOf("occultist_implement_abjuration", "occultist_implement_evocation"),
            focusPowerId = "occultist_power_sudden_insight",
        )
        val violations = computeSelectionViolations(character, defaultRulesDatabase())
        assertTrue(violations.any { "requires a selected divination implement school" in it.message })
    }

    @Test
    fun `resonant modifiers derive from actual invested focus`() {
        val character = occultist(
            level = 10,
            implementIds = setOf(
                "occultist_implement_abjuration",
                "occultist_implement_divination",
                "occultist_implement_enchantment",
                "occultist_implement_transmutation",
            ),
            physicalEnhancementOptionId = "occultist_physical_enhancement_strength",
            trackedResources = mapOf(
                "occultist_invest_abjuration" to TrackedResourceState(6),
                "occultist_invest_divination" to TrackedResourceState(4),
                "occultist_invest_enchantment" to TrackedResourceState(6),
                "occultist_invest_transmutation" to TrackedResourceState(6),
            ),
        )
        val mods = OccultistEngine.resolveModifiers(character, emptySet(), defaultRulesDatabase())
        assertTrue(mods.any { it.target == StatTarget.SAVE_WILL && it.amount == 3 })
        assertTrue(mods.any { it.skillId == "perception" && it.amount == 2 })
        assertTrue(mods.any { it.skillId == "diplomacy" && it.amount == 3 })
        assertTrue(mods.any { it.target == StatTarget.ABILITY_STR && it.amount == 4 })
        assertTrue(mods.none { it.target == StatTarget.INITIATIVE })

        val uninvested = character.copy(trackedResources = emptyMap())
        assertTrue(OccultistEngine.resolveModifiers(uninvested, emptySet(), defaultRulesDatabase()).isEmpty())
        val pools = OccultistEngine.resourcePools(uninvested, intMod = 2, features = emptySet())
        assertTrue(pools.filter { it.id.startsWith("occultist_invest_") }.all {
            it.restoredTo == 0 && it.recovery == ResourceRecovery.DAILY_PREPARATION
        })
    }

    @Test
    fun `conditional resonant powers calculate from invested focus`() {
        assertEquals(4, OccultistEngine.castingFocusDurationBonus(level = 10, invested = 8))
        assertEquals(30, OccultistEngine.distortionMissChance(level = 10, invested = 6))
        assertEquals(50, OccultistEngine.distortionMissChance(level = 20, invested = 20))
        assertEquals(16, OccultistEngine.necromanticFocusAdditionalHd(level = 10, invested = 8))
        assertEquals(2, OccultistEngine.necromanticFocusUndeadSavePenalty(invested = 8))

        val character = occultist(
            level = 10,
            implementIds = setOf(
                "occultist_implement_conjuration",
                "occultist_implement_illusion",
                "occultist_implement_necromancy",
            ),
            trackedResources = mapOf(
                "occultist_invest_conjuration" to TrackedResourceState(8),
                "occultist_invest_illusion" to TrackedResourceState(6),
                "occultist_invest_necromancy" to TrackedResourceState(8),
            ),
        )
        val actions = OccultistEngine.classActions(character, emptySet(), intMod = 2).associateBy { it.id }
        assertTrue(actions.getValue("occultist_resonant_casting_focus").effect.contains("+4 caster level"))
        assertTrue(actions.getValue("occultist_resonant_distortion").effect.contains("30% concealment"))
        assertTrue(actions.getValue("occultist_resonant_necromantic_focus").effect.contains("+16 HD"))
        assertTrue(actions.getValue("occultist_resonant_necromantic_focus").effect.contains("-2 on saves"))
    }

    @Test
    fun `physical enhancement choice is required only with transmutation`() {
        val missing = occultist(
            level = 1,
            implementIds = setOf("occultist_implement_abjuration", "occultist_implement_transmutation"),
        )
        assertTrue(computeSelectionViolations(missing, defaultRulesDatabase()).any {
            it.selectionKey == com.grimlore.app.content.OccultistImplements.PHYSICAL_ENHANCEMENT_SELECTION
        })

        val withoutTransmutation = occultist(
            level = 1,
            implementIds = setOf("occultist_implement_abjuration", "occultist_implement_evocation"),
        )
        assertTrue(computeSelectionViolations(withoutTransmutation, defaultRulesDatabase()).none {
            it.selectionKey == com.grimlore.app.content.OccultistImplements.PHYSICAL_ENHANCEMENT_SELECTION
        })
    }

    @Test
    fun `focus accounting reports uninvested plus stored focus`() {
        val character = occultist(
            level = 5,
            implementIds = setOf("occultist_implement_abjuration", "occultist_implement_evocation"),
            trackedResources = mapOf(
                "occultist_mental_focus" to TrackedResourceState(2),
                "occultist_invest_abjuration" to TrackedResourceState(3),
                "occultist_invest_evocation" to TrackedResourceState(2),
            ),
        )
        assertEquals(5, OccultistEngine.investedFocusTotal(character))
        assertEquals(7, OccultistEngine.focusAccountingTotal(character, level = 5, intMod = 2))
        assertTrue(OccultistEngine.classActions(character, emptySet(), 2)
            .single { it.id == "occultist_resonant" }.effect.contains("Uninvested 2; stored 5; maximum 7"))
    }

    @Test
    fun `mental focus investment transfers atomically and records linked undo state`() {
        val base = occultist(
            level = 5,
            implementIds = setOf("occultist_implement_abjuration", "occultist_implement_evocation"),
        )
        val invested = OccultistEngine.investMentalFocus(base, "evocation", requestedPoints = 3, intMod = 2)
        assertEquals(4, invested.trackedResources.getValue("occultist_mental_focus").current)
        assertEquals(3, invested.trackedResources.getValue("occultist_invest_evocation").current)
        val snapshot = invested.resourceHistory.first()
        assertEquals("occultist_invest_evocation", snapshot.resourceId)
        assertEquals(0, snapshot.previousCurrent)
        assertEquals("occultist_mental_focus", snapshot.linkedResourceId)
        assertEquals(7, snapshot.linkedPreviousCurrent)

        val all = OccultistEngine.investMentalFocus(invested, "evocation", requestedPoints = 99, intMod = 2)
        assertEquals(0, all.trackedResources.getValue("occultist_mental_focus").current)
        assertEquals(7, all.trackedResources.getValue("occultist_invest_evocation").current)
        assertEquals(7, OccultistEngine.focusAccountingTotal(all, 5, 2))
    }

    @Test
    fun `legacy implement allocations infer only the remaining uninvested focus`() {
        val legacy = occultist(
            level = 5,
            implementIds = setOf("occultist_implement_abjuration", "occultist_implement_evocation"),
            trackedResources = mapOf("occultist_invest_evocation" to TrackedResourceState(3)),
        )
        assertEquals(4, OccultistEngine.uninvestedFocus(legacy, 5, 2))
        val sheet = computeCharacterSheet(legacy, defaultRulesDatabase())
        val resources = resolveTrackedResources(legacy, sheet, defaultRulesDatabase()).associateBy { it.definition.id }
        assertEquals(4, resources.getValue("occultist_mental_focus").current)
        assertEquals(3, resources.getValue("occultist_invest_evocation").current)
    }
}

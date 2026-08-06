package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ActiveEffectEntry
import com.grimlore.app.model.ActorRole
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.CompanionState
import com.grimlore.app.model.EnergyType
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ClassChoiceConsumerTest {
    private val rules = defaultRulesDatabase()

    private fun character(
        classId: String,
        levels: Int,
        selections: Map<Int, Map<String, Map<String, Int>>> = emptyMap(),
        featChoices: Map<Int, List<FeatChoice>> = emptyMap(),
        int: Int = 10,
        wis: Int = 10,
        cha: Int = 10,
    ) = Character(
        id = "$classId-consumer-test",
        name = "Class Consumer Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { ability ->
            when (ability) {
                Ability.INT -> int
                Ability.WIS -> wis
                Ability.CHA -> cha
                else -> 10
            }
        }),
        levels = (1..levels).map { level ->
            CharacterLevel(
                level = level,
                classId = classId,
                selections = selections[level].orEmpty(),
                featChoices = featChoices[level].orEmpty(),
            )
        },
    )

    @Test
    fun `domains feed permanent defenses movement actions and resources`() {
        val cleric = character(
            "cleric", 12, wis = 18,
            selections = mapOf(1 to mapOf("cleric_domain" to mapOf("domain_fire" to 1, "domain_travel" to 1))),
        )
        val sheet = computeCharacterSheet(cleric, rules)
        val fire = sheet.classOptionActions.single { it.id == "domain_fire" }
        val resources = resolveTrackedResources(cleric, sheet, rules).associateBy { it.definition.id }

        assertEquals(40, sheet.speed)
        assertEquals(20, sheet.energyResistances[EnergyType.FIRE])
        assertEquals("1d6+6 fire", fire.damage)
        assertEquals(7, resources.getValue("domain:domain_fire").definition.maximum)
    }

    @Test
    fun `every core domain has a typed primary power and an exact pool when applicable`() {
        val selections = rules.selectableOptions.values
            .filter { it.poolId == "cleric_domain" && it.id in CoreDomainEngine.supportedOptionIds }
            .associate { it.id to 1 }
        val cleric = character(
            "cleric", 10, wis = 18,
            selections = mapOf(1 to mapOf("cleric_domain" to selections)),
        )
        val sheet = computeCharacterSheet(cleric, rules)
        val allActions = sheet.classOptionActions
        val actions = allActions.filter { it.id in CoreDomainEngine.supportedOptionIds }
        val resources = resolveTrackedResources(cleric, sheet, rules).associateBy { it.definition.id }

        assertEquals(33, CoreDomainEngine.supportedOptionIds.size)
        assertEquals(CoreDomainEngine.supportedOptionIds, actions.map { it.id }.toSet())
        assertTrue(actions.none { it.action == "Domain power" })
        assertEquals("1d6+5 nonlethal", actions.single { it.id == "domain_weather" }.damage)
        assertEquals("1d6+10 nonlethal healing", actions.single { it.id == "domain_community" }.damage)
        assertEquals("miracle", rules.selectableOptions.getValue("domain_community").grantedSpellsByLevel.getValue(9))
        assertEquals("Standard; melee touch", actions.single { it.id == "domain_chaos" }.action)
        assertEquals(7, actions.single { it.id == "domain_artifice" }.attackBonus)
        assertEquals(7, resources.getValue("domain:domain_weather").definition.maximum)
        assertEquals(10, resources.getValue("domain:domain_weather:secondary").definition.maximum)
        assertEquals(1, resources.getValue("domain:domain_community:secondary").definition.maximum)
        assertEquals(20, resources.getValue("domain:domain_travel:secondary").definition.maximum)
        assertEquals(5, resources.getValue("domain:domain_darkness:secondary").definition.maximum)
        assertEquals("Lightning Lord", resources.getValue("domain:domain_weather:secondary").definition.name)
        assertEquals(19, allActions.single { it.id == "domain_glory:secondary" }.saveDc)
        assertEquals("Immediate", allActions.single { it.id == "domain_community:secondary" }.action)
        assertTrue("1d6 + 5 piercing" in allActions.single { it.id == "domain_plant:secondary" }.effect)
        assertTrue("take 10 damage" in allActions.single { it.id == "domain_sun:secondary" }.effect)
        assertTrue("leadership" in sheet.feats)
        assertTrue("domain:domain_sun" !in resources)
    }

    @Test
    fun `oracle revelations expose scaled attacks saves resistances and daily uses`() {
        val oracle = character(
            "oracle", 11, cha = 18,
            selections = mapOf(
                1 to mapOf(
                    "oracle_mystery_pick" to mapOf("oracle_mystery_flame" to 1),
                    "oracle_revelation_pick" to mapOf("oracle_revelation_flame_molten_skin" to 1),
                ),
                3 to mapOf("oracle_revelation_pick" to mapOf("oracle_revelation_flame_fire_breath" to 1)),
                7 to mapOf("oracle_revelation_pick" to mapOf("oracle_revelation_flame_touch_of_flame" to 1)),
                11 to mapOf("oracle_revelation_pick" to mapOf("oracle_revelation_flame_firestorm" to 1)),
            ),
        )
        val sheet = computeCharacterSheet(oracle, rules)
        val actions = sheet.classOptionActions.associateBy { it.id }
        val resources = resolveTrackedResources(oracle, sheet, rules).associateBy { it.definition.id }

        assertEquals(20, sheet.energyResistances[EnergyType.FIRE])
        assertEquals("11d4 fire", actions.getValue("oracle_revelation_flame_fire_breath").damage)
        assertEquals(19, actions.getValue("oracle_revelation_flame_fire_breath").saveDc)
        assertEquals(3, resources.getValue("revelation:oracle_revelation_flame_fire_breath").definition.maximum)
        assertEquals(7, resources.getValue("revelation:oracle_revelation_flame_touch_of_flame").definition.maximum)
    }

    @Test
    fun `rogue talent consumers require granted feats and track limited abilities`() {
        val missingCombatFeat = character(
            "rogue", 2,
            selections = mapOf(2 to mapOf("rogue_talent_pick" to mapOf("rogue_talent_combat_trick" to 1))),
        )
        assertTrue(computeSelectionViolations(missingCombatFeat, rules).any { "requires a feat choice" in it.message })

        val rogue = character(
            "rogue", 6, int = 16,
            selections = mapOf(
                2 to mapOf("rogue_talent_pick" to mapOf("rogue_talent_resiliency" to 1)),
                4 to mapOf("rogue_talent_pick" to mapOf("rogue_talent_minor_magic" to 1)),
                6 to mapOf("rogue_talent_pick" to mapOf("rogue_talent_major_magic" to 1)),
            ),
        )
        val sheet = computeCharacterSheet(rogue, rules)
        val actions = sheet.classOptionActions.associateBy { it.id }
        val resources = resolveTrackedResources(rogue, sheet, rules).associateBy { it.definition.id }

        assertEquals("6 temporary HP", actions.getValue("rogue_talent_resiliency").damage)
        assertEquals(13, actions.getValue("rogue_talent_minor_magic").saveDc)
        assertEquals(14, actions.getValue("rogue_talent_major_magic").saveDc)
        assertEquals(1, resources.getValue("rogue_resiliency").definition.maximum)
        assertEquals(3, resources.getValue("rogue_minor_magic").definition.maximum)
        assertEquals(2, resources.getValue("rogue_major_magic").definition.maximum)
    }

    @Test
    fun `alchemist bomb discoveries share calculated bomb attack damage dc and ledger`() {
        val alchemist = character(
            "alchemist", 8, int = 18,
            selections = mapOf(
                2 to mapOf("alchemist_discovery_pick" to mapOf("alchemist_discovery_acid_bomb" to 1)),
                4 to mapOf("alchemist_discovery_pick" to mapOf("alchemist_discovery_precise_bombs" to 1)),
                6 to mapOf("alchemist_discovery_pick" to mapOf("alchemist_discovery_concussive_bomb" to 1)),
                8 to mapOf("alchemist_discovery_pick" to mapOf("alchemist_discovery_force_bomb" to 1)),
            ),
        )
        val sheet = computeCharacterSheet(alchemist, rules)
        val actions = sheet.classOptionActions.associateBy { it.id }
        val acid = actions.getValue("alchemist_discovery_acid_bomb")
        val force = actions.getValue("alchemist_discovery_force_bomb")
        val bombs = resolveTrackedResources(alchemist, sheet, rules).single { it.definition.id == "alchemist_bombs" }

        assertEquals("4d6+4 acid", acid.damage)
        assertEquals("4d4+4 force", force.damage)
        assertEquals(18, acid.saveDc)
        assertEquals(7, acid.attackBonus)
        assertEquals(12, bombs.definition.maximum)
    }

    @Test
    fun `mutagen is an operable effect and feral mutagen grants natural attacks while active`() {
        val alchemist = character(
            "alchemist", 2, int = 16,
            selections = mapOf(2 to mapOf("alchemist_discovery_pick" to mapOf("alchemist_discovery_feral_mutagen" to 1))),
        ).copy(activeEffects = listOf(ActiveEffectEntry("mutagen-test", effectId = "alchemist_mutagen_strength", active = true)))
        val sheet = computeCharacterSheet(alchemist, rules)

        assertTrue("alchemist_mutagen_strength" in sheet.availableEffectIds)
        assertEquals(14, sheet.abilityScores[Ability.STR])
        assertEquals(14, sheet.abilityScores[Ability.INT])
        assertEquals(3, sheet.naturalAttacks.sumOf { it.count })
    }

    @Test
    fun `magus arcana expose pool actions and bonus feats are constrained`() {
        val magus = character(
            "magus", 5, int = 18,
            selections = mapOf(3 to mapOf("magus_arcana_pick" to mapOf("magus_arcana_arcane_accuracy" to 1))),
            featChoices = mapOf(5 to listOf(FeatChoice(FeatSlotType.BONUS, "toughness"))),
        )
        val sheet = computeCharacterSheet(magus, rules)
        val accuracy = sheet.classOptionActions.single { it.id == "magus_arcana_arcane_accuracy" }

        assertEquals("magus_arcane_pool", accuracy.resourceId)
        assertTrue("+4 insight" in accuracy.effect)
        assertTrue(computeFeatPrerequisiteViolations(magus, rules).any {
            it.detail?.contains("magus bonus feat") == true
        })
    }

    @Test
    fun `domain revelation and magus arcana advance portfolio companions`() {
        val animalOwner = character(
            "cleric", 8,
            selections = mapOf(1 to mapOf("cleric_domain" to mapOf("domain_animal" to 1, "domain_fire" to 1))),
        )
        val companion = character("fighter", 1).copy(
            id = "companion", actorRole = ActorRole.ANIMAL_COMPANION,
            companionState = CompanionState(ownerActorId = animalOwner.id),
        )
        assertEquals(5, computeCompanionProgression(companion, animalOwner, rules)?.effectiveLevel)

        val magusOwner = character(
            "magus", 6,
            selections = mapOf(3 to mapOf("magus_arcana_pick" to mapOf("magus_arcana_familiar" to 1))),
        )
        val familiar = companion.copy(id = "familiar", actorRole = ActorRole.FAMILIAR)
        assertEquals(6, computeCompanionProgression(familiar, magusOwner, rules)?.effectiveLevel)
    }
}

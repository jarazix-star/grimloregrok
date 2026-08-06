package com.grimlore.app.engine

import com.grimlore.app.content.ApgSubdomains
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.content.CoreRagePowers
import com.grimlore.app.content.selectedCoreRagePowerCounts
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ApgSubdomainEngineTest {
    private val rules = defaultRulesDatabase()

    private fun cleric(selections: Map<String, Int>) = Character(
        id = "apg-subdomain-test",
        name = "APG Subdomain Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { if (it == Ability.WIS) 18 else 10 }),
        levels = (1..10).map { level ->
            CharacterLevel(
                level,
                "cleric",
                selections = if (level == 1) mapOf("cleric_domain" to selections) else emptyMap(),
            )
        },
    )

    @Test
    fun `reviewed APG subdomains expose replacement actions spells and exact pools`() {
        val character = cleric(ApgSubdomainEngine.supportedOptionIds.associateWith { 1 })
        val sheet = computeCharacterSheet(character, rules)
        val actions = sheet.classOptionActions.filter { it.id in ApgSubdomainEngine.supportedOptionIds }
            .associateBy { it.id }
        val resources = resolveTrackedResources(character, sheet, rules).associateBy { it.definition.id }

        assertEquals(61, ApgSubdomainEngine.supportedOptionIds.size)
        assertEquals(ApgSubdomainEngine.supportedOptionIds, actions.keys)
        assertEquals(19, actions.getValue("domain_ash_subdomain").saveDc)
        assertTrue("50-ft.-radius" in actions.getValue("domain_catastrophe_subdomain").effect)
        assertEquals(7, resources.getValue("domain:domain_arcane_subdomain").definition.maximum)
        assertEquals(1, resources.getValue("domain:domain_blood_subdomain").definition.maximum)
        assertEquals(10, resources.getValue("domain:domain_caves_subdomain").definition.maximum)
        assertEquals(10, resources.getValue("domain:domain_cloud_subdomain").definition.maximum)
        assertEquals(2, resources.getValue("domain:domain_day_subdomain").definition.maximum)
        assertEquals(1, resources.getValue("domain:domain_defense_subdomain").definition.maximum)
        assertEquals(7, resources.getValue("domain:domain_demon_subdomain_chaos").definition.maximum)
        assertEquals(7, resources.getValue("domain:domain_devil_subdomain_evil").definition.maximum)
        assertEquals(1, resources.getValue("domain:domain_fate_subdomain").definition.maximum)
        assertEquals(7, resources.getValue("domain:domain_ferocity_subdomain").definition.maximum)
        assertTrue("domain:domain_feather_subdomain" !in resources)
        assertEquals(10, resources.getValue("domain:domain_heroism_subdomain").definition.maximum)
        assertEquals(1, resources.getValue("domain:domain_home_subdomain").definition.maximum)
        assertEquals(10, resources.getValue("domain:domain_ice_subdomain").definition.maximum)
        assertEquals(7, resources.getValue("domain:domain_inevitable_subdomain").definition.maximum)
        assertTrue("domain:domain_language_subdomain" !in resources)
        assertTrue("domain:domain_leadership_subdomain" !in resources)
        assertEquals(10, resources.getValue("domain:domain_loss_subdomain").definition.maximum)
        assertEquals(1, resources.getValue("domain:domain_martyr_subdomain").definition.maximum)
        assertEquals(1, resources.getValue("domain:domain_murder_subdomain").definition.maximum)
        assertEquals(10, resources.getValue("domain:domain_protean_subdomain").definition.maximum)
        assertEquals(1, resources.getValue("domain:domain_purity_subdomain").definition.maximum)
        assertEquals(10, resources.getValue("domain:domain_rage_subdomain").definition.maximum)
        assertEquals(1, resources.getValue("domain:domain_resolve_subdomain").definition.maximum)
        assertEquals(1, resources.getValue("domain:domain_resurrection_subdomain").definition.maximum)
        assertEquals(2, resources.getValue("domain:domain_revolution_subdomain").definition.maximum)
        assertEquals(7, resources.getValue("domain:domain_smoke_subdomain").definition.maximum)
        assertEquals("Wall of Ashes", resources.getValue("domain:domain_ash_subdomain").definition.name)
        assertEquals("2d6 electricity/round", actions.getValue("domain_cloud_subdomain").damage)
        assertEquals(19, actions.getValue("domain_daemon_subdomain").saveDc)
        assertEquals(7, actions.getValue("domain_devil_subdomain_evil").attackBonus)
        assertEquals("+5 melee damage", actions.getValue("domain_ferocity_subdomain").damage)
        assertEquals(null, actions.getValue("domain_feather_subdomain").resourceId)
        assertTrue("+20 ft." in actions.getValue("domain_fur_subdomain").effect)
        assertTrue("25-ft.-radius" in actions.getValue("domain_home_subdomain").effect)
        assertEquals(19, actions.getValue("domain_inevitable_subdomain").saveDc)
        assertTrue("4 allies" in actions.getValue("domain_leadership_subdomain").effect)
        assertEquals(19, actions.getValue("domain_light_subdomain").saveDc)
        assertEquals(19, actions.getValue("domain_loss_subdomain").saveDc)
        assertEquals(19, actions.getValue("domain_love_subdomain").saveDc)
        assertEquals(19, actions.getValue("domain_lust_subdomain").saveDc)
        assertEquals("5 bleed", actions.getValue("domain_murder_subdomain").damage)
        assertEquals(7, actions.getValue("domain_nightmare_subdomain").attackBonus)
        assertEquals(14, actions.getValue("domain_oceans_subdomain").attackBonus)
        assertEquals(19, actions.getValue("domain_protean_subdomain").saveDc)
        assertTrue("effective barbarian level 5" in actions.getValue("domain_rage_subdomain").effect)
        assertTrue("10 + Wisdom" in actions.getValue("domain_resolve_subdomain").effect)
        assertTrue("5 hp" in actions.getValue("domain_resurrection_subdomain").effect)
        assertTrue("10 hours" in actions.getValue("domain_seasons_subdomain").effect)
        assertEquals("fiery_body", rules.selectableOptions.getValue("domain_ash_subdomain").grantedSpellsByLevel.getValue(9))
        assertEquals("rest_eternal", rules.selectableOptions.getValue("domain_ancestors_subdomain").grantedSpellsByLevel.getValue(4))
        assertEquals(9, rules.selectableOptions.getValue("domain_ancestors_subdomain").grantedSpellsByLevel.size)
        assertEquals(4, rules.spells.getValue("rest_eternal").levelsByClass.getValue("cleric"))
        assertEquals("create_pit", rules.selectableOptions.getValue("domain_caves_subdomain").grantedSpellsByLevel.getValue(2))
        assertEquals("spiked_pit", rules.selectableOptions.getValue("domain_caves_subdomain").grantedSpellsByLevel.getValue(3))
        assertEquals("hungry_pit", rules.selectableOptions.getValue("domain_caves_subdomain").grantedSpellsByLevel.getValue(6))
        assertEquals(9, rules.selectableOptions.getValue("domain_caves_subdomain").grantedSpellsByLevel.size)
        assertEquals(2, rules.spells.getValue("create_pit").levelsByClass.getValue("wizard"))
        assertEquals(3, rules.spells.getValue("spiked_pit").levelsByClass.getValue("summoner"))
        assertEquals(5, rules.spells.getValue("hungry_pit").levelsByClass.getValue("sorcerer"))
        assertEquals(5, rules.spells.getValue("cleanse").levelsByClass.getValue("cleric"))
        assertEquals(3, rules.spells.getValue("borrow_fortune").levelsByClass.getValue("oracle"))
        assertEquals(7, rules.spells.getValue("fly_mass").levelsByClass.getValue("wizard"))
        assertEquals("true_strike", rules.selectableOptions.getValue("domain_fate_subdomain").grantedSpellsByLevel.getValue(1))
        assertEquals("augury", rules.selectableOptions.getValue("domain_fate_subdomain").grantedSpellsByLevel.getValue(2))
        assertEquals("borrow_fortune", rules.selectableOptions.getValue("domain_fate_subdomain").grantedSpellsByLevel.getValue(3))
        assertEquals("miracle", rules.selectableOptions.getValue("domain_fate_subdomain").grantedSpellsByLevel.getValue(9))
        assertEquals(9, rules.selectableOptions.getValue("domain_fate_subdomain").grantedSpellsByLevel.size)
        assertEquals("share_language", rules.selectableOptions.getValue("domain_language_subdomain").grantedSpellsByLevel.getValue(2))
        assertEquals("sacrificial_oath", rules.selectableOptions.getValue("domain_martyr_subdomain").grantedSpellsByLevel.getValue(6))
        assertEquals(2, rules.spells.getValue("share_language").levelsByClass.getValue("cleric"))
        assertEquals(6, rules.spells.getValue("brilliant_inspiration").levelsByClass.getValue("bard"))
        assertEquals(8, rules.spells.getValue("euphoric_tranquility").levelsByClass.getValue("cleric"))
        assertEquals(4, rules.spells.getValue("sacrificial_oath").levelsByClass.getValue("paladin"))
        assertEquals("cloak_of_dreams", rules.selectableOptions.getValue("domain_nightmare_subdomain").grantedSpellsByLevel.getValue(6))
        assertEquals(5, rules.spells.getValue("suffocation").levelsByClass.getValue("wizard"))
        assertEquals(9, rules.spells.getValue("suffocation_mass").levelsByClass.getValue("witch"))
        assertEquals(5, rules.spells.getValue("cloak_of_dreams").levelsByClass.getValue("bard"))
        assertEquals(9, sheet.skills.getValue("perception").total)
        assertEquals("domain_fire", rules.selectableOptions.getValue("domain_ash_subdomain").replacesOptionId)
        assertTrue(ApgSubdomains.reviewed.keys.all { "Detailed mechanics require source review" !in rules.selectableOptions.getValue(it).description })
    }

    @Test
    fun `subdomain cannot occupy the second domain slot beside its associated domain`() {
        val invalid = cleric(mapOf("domain_fire" to 1, "domain_ash_subdomain" to 1))
        val violations = computeSelectionViolations(invalid, rules)

        assertTrue(violations.any { it.optionId == "domain_ash_subdomain" && "replaces Fire" in it.message })
    }

    @Test
    fun `rage subdomain grants only level-free rage powers at cleric 12 and 16`() {
        fun rageCleric(powerAt12: String? = null, includeLevel16: Boolean = false): Character {
            val maximum = if (includeLevel16) 16 else 12
            return cleric(emptyMap()).copy(
                levels = (1..maximum).map { classLevel ->
                    CharacterLevel(
                        level = classLevel,
                        classId = "cleric",
                        selections = buildMap {
                            if (classLevel == 1) put("cleric_domain", mapOf("domain_rage_subdomain" to 1))
                            if (classLevel == 12 && powerAt12 != null) {
                                put(ApgSubdomainEngine.RAGE_POWER_SELECTION_KEY, mapOf(powerAt12 to 1))
                            }
                        },
                    )
                },
            )
        }

        val grants12 = ApgSubdomainEngine.additionalSelectionGrants(
            "cleric", 12, setOf("domain_rage_subdomain"),
        )
        val grants16 = ApgSubdomainEngine.additionalSelectionGrants(
            "cleric", 16, setOf("domain_rage_subdomain"),
        )
        assertEquals(1, grants12.single().count)
        assertEquals(1, grants16.single().count)
        assertTrue(ApgSubdomainEngine.isEligibleRagePower(rules.selectableOptions.getValue(CoreRagePowers.ANIMAL_FURY)))
        assertTrue(!ApgSubdomainEngine.isEligibleRagePower(rules.selectableOptions.getValue(CoreRagePowers.CLEAR_MIND)))

        val missing = computeSelectionViolations(rageCleric(), rules)
        assertTrue(missing.any { it.level == 12 && it.selectionKey == ApgSubdomainEngine.RAGE_POWER_SELECTION_KEY })

        val legal = rageCleric(CoreRagePowers.ANIMAL_FURY)
        assertTrue(computeSelectionViolations(legal, rules).none { it.level == 12 })
        assertEquals(1, selectedCoreRagePowerCounts(legal).getValue(CoreRagePowers.ANIMAL_FURY))

        val illegal = computeSelectionViolations(rageCleric(CoreRagePowers.CLEAR_MIND), rules)
        assertTrue(illegal.any { it.optionId == CoreRagePowers.CLEAR_MIND && "level requirement" in it.message })
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.CoreCompanionChoices
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.PreparedSpellEntry
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SpellcastingState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CoreDruidTableMechanicsTest {
    private val rules = defaultRulesDatabase()

    private fun druid(
        level: Int,
        natureBondOption: String = CoreCompanionChoices.DRUID_ANIMAL_COMPANION,
        domainOption: String? = null,
        archetypeId: String? = null,
        contexts: Set<ModifierCondition> = emptySet(),
        spellcastingState: SpellcastingState = SpellcastingState(),
    ) = Character(
        id = "druid-$level",
        name = "Core Druid",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            Ability.entries.associateWith { ability ->
                when (ability) {
                    Ability.WIS -> 18
                    Ability.CHA -> 16
                    else -> 12
                }
            },
        ),
        levels = (1..level).map { classLevel ->
            CharacterLevel(
                level = classLevel,
                classId = "druid",
                archetypeIds = if (classLevel == 1 && archetypeId != null) setOf(archetypeId) else emptySet(),
                selections = if (classLevel == 1) buildMap {
                    put(
                        CoreCompanionChoices.DRUID_NATURE_BOND_POOL,
                        mapOf(natureBondOption to 1),
                    )
                    domainOption?.let {
                        put(CoreCompanionChoices.DRUID_DOMAIN_SELECTION, mapOf(it to 1))
                    }
                } else emptyMap(),
            )
        },
        spellcasting = mapOf("druid" to spellcastingState),
        enabledModifierContexts = contexts,
    )

    @Test
    fun `nested druid domain choice is required only for the domain nature bond`() {
        assertTrue(computeSelectionViolations(druid(1), rules).none {
            it.selectionKey == CoreCompanionChoices.DRUID_DOMAIN_SELECTION
        })

        val missing = computeSelectionViolations(
            druid(1, natureBondOption = CoreCompanionChoices.DRUID_DOMAIN),
            rules,
        )
        assertTrue(missing.any { it.selectionKey == CoreCompanionChoices.DRUID_DOMAIN_SELECTION })

        val legal = druid(
            1,
            natureBondOption = CoreCompanionChoices.DRUID_DOMAIN,
            domainOption = "domain_air",
        )
        assertTrue(computeSelectionViolations(legal, rules).none {
            it.selectionKey == CoreCompanionChoices.DRUID_DOMAIN_SELECTION
        })

        val illegalDomain = druid(
            1,
            natureBondOption = CoreCompanionChoices.DRUID_DOMAIN,
            domainOption = "domain_chaos",
        )
        assertTrue(computeSelectionViolations(illegalDomain, rules).any {
            it.selectionKey == CoreCompanionChoices.DRUID_DOMAIN_SELECTION &&
                it.message.contains("restricted choice slot")
        })
    }

    @Test
    fun `domain bonded druid gains domain spells powers resources and dedicated slots`() {
        val domainDruid = druid(
            5,
            natureBondOption = CoreCompanionChoices.DRUID_DOMAIN,
            domainOption = "domain_fire",
            spellcastingState = SpellcastingState(
                preparedSpells = listOf(
                    PreparedSpellEntry("fire-domain", "fireball", domainSlot = true),
                ),
            ),
        )
        val domainSheet = computeCharacterSheet(domainDruid, rules)
        val animalSheet = computeCharacterSheet(druid(5), rules)
        val casting = domainSheet.spellcastingByClass.getValue("druid")
        val prepared = casting.preparedSpells.single()

        assertTrue("fireball" in casting.domainSpells)
        assertTrue(prepared.legal)
        assertEquals(3, prepared.baseSpellLevel)
        (1..3).forEach { spellLevel ->
            assertEquals(
                animalSheet.spellcastingByClass.getValue("druid").slotsPerDay.getValue(spellLevel) + 1,
                casting.slotsPerDay.getValue(spellLevel),
            )
        }
        assertEquals(5, domainEffectiveLevelForOption(domainDruid, "domain_fire", rules))
        assertTrue(domainSheet.classOptionActions.any {
            it.id == "domain_fire" && it.damage == "1d6+2 fire"
        })
        assertEquals(
            7,
            computeTrackedResourceDefinitions(domainDruid, domainSheet, rules)
                .single { it.id == "domain:domain_fire" }.maximum,
        )

        val replaced = druid(
            5,
            natureBondOption = CoreCompanionChoices.DRUID_DOMAIN,
            domainOption = "domain_fire",
            archetypeId = "druid_beastshaper",
        )
        val replacedSheet = computeCharacterSheet(replaced, rules)
        assertTrue(replacedSheet.spellcastingByClass.getValue("druid").domainSpells.isEmpty())
        assertTrue(replacedSheet.classOptionActions.none { it.id == "domain_fire" })
        assertTrue(computeTrackedResourceDefinitions(replaced, replacedSheet, rules).none {
            it.id == "domain:domain_fire"
        })
    }

    @Test
    fun `remaining core table features are numeric visible and archetype replacement aware`() {
        val inactive = computeCharacterSheet(druid(15), rules)
        val active = computeCharacterSheet(
            druid(15, contexts = setOf(ModifierCondition.AGAINST_FEY_OR_PLANT_MAGIC)),
            rules,
        )

        assertEquals(18, inactive.druidWildEmpathyBonus)
        assertTrue(inactive.druidWoodlandStrideActive)
        assertTrue(inactive.druidTracklessStepActive)
        assertEquals(4, inactive.resistNaturesLureBonus)
        assertTrue(inactive.druidVenomImmunityActive)
        assertTrue(inactive.druidThousandFacesActive)
        assertTrue(inactive.druidTimelessBodyActive)
        SavingThrow.entries.forEach { save ->
            assertEquals(4, active.savingThrows.getValue(save) - inactive.savingThrows.getValue(save))
        }
        assertTrue(inactive.classOptionActions.any {
            it.id == "druid_wild_empathy" && "1d20+18" in it.effect
        })
        assertTrue(inactive.classOptionActions.any { it.id == "druid_a_thousand_faces" })

        val replaced = computeCharacterSheet(
            druid(15, archetypeId = "druid_sunsoul_druid_archetype"),
            rules,
        )
        assertEquals(0, replaced.druidWildEmpathyBonus)
        assertFalse(replaced.druidTracklessStepActive)
        assertFalse(replaced.druidThousandFacesActive)
        assertFalse(replaced.druidTimelessBodyActive)
        assertTrue(replaced.classOptionActions.none { it.id == "druid_wild_empathy" })

        val noWildShape = computeCharacterSheet(
            druid(15, archetypeId = "druid_beastshaper"),
            rules,
        )
        assertEquals(0, noWildShape.wildShapeUsesPerDay)
        assertTrue(noWildShape.wildShapeEligibleFormIds.isEmpty())
        assertTrue(noWildShape.classOptionActions.none { it.id == "druid_wild_shape" })
    }
}

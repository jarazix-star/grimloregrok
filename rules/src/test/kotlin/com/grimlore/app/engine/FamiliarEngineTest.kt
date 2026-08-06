package com.grimlore.app.engine

import com.grimlore.app.content.WIZARD_ARCANE_BOND_SELECTION_KEY
import com.grimlore.app.content.WIZARD_FAMILIAR_OPTION_ID
import com.grimlore.app.content.ARCANIST_EXPLOIT_SELECTION_KEY
import com.grimlore.app.content.ArcanistExploits
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.ActorRole
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.CompanionState
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.startingAbilityScores
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FamiliarEngineTest {
    private val rules = defaultRulesDatabase()

    private fun wizard(level: Int, rankedSkill: String? = null): Character = Character(
        id = "master",
        name = "Master",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = com.grimlore.app.model.AbilityScores(Ability.entries.associateWith { 10 }),
        levels = (1..level).map { current ->
            CharacterLevel(
                level = current,
                classId = "wizard",
                skillRanks = rankedSkill?.let { mapOf(it to 1) }.orEmpty(),
                selections = if (current == 1) {
                    mapOf(WIZARD_ARCANE_BOND_SELECTION_KEY to mapOf(WIZARD_FAMILIAR_OPTION_ID to 1))
                } else emptyMap(),
            )
        },
        portfolioId = "test",
    )

    private fun familiar(speciesId: String, withinArmsReach: Boolean = true): Character {
        val species = rules.familiarSpecies.getValue(speciesId)
        return Character(
            id = "familiar",
            name = species.name,
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = species.startingAbilityScores(),
            levels = emptyList(),
            portfolioId = "test",
            actorRole = ActorRole.FAMILIAR,
            companionState = CompanionState(
                ownerActorId = "master",
                familiarSpeciesId = speciesId,
                familiarWithinArmsReach = withinArmsReach,
            ),
        )
    }

    @Test
    fun `core catalog retains all eleven familiar animals and native statistics`() {
        assertEquals(53, rules.familiarSpecies.size)
        assertEquals(42, rules.familiarSpecies.values.count { it.requiresImprovedFamiliar })
        val bat = rules.familiarSpecies.getValue("bat")
        assertEquals(1, bat.abilityScores.getValue(Ability.STR))
        assertEquals(40, bat.movementSpeeds.getValue(com.grimlore.app.model.MovementMode.FLY))
        assertEquals("1d3", bat.naturalAttacks.single().damageBySize.getValue(com.grimlore.app.model.Size.DIMINUTIVE))
        assertEquals(1, rules.familiarSpecies.getValue("viper").naturalArmorBonus)
        assertTrue(rules.familiarSpecies.getValue("raven").canSpeakOneMasterLanguage)
    }

    private fun withImprovedFamiliar(owner: Character): Character = owner.copy(
        levels = owner.levels.map { level ->
            if (level.level == 3) level.copy(
                featChoices = level.featChoices + FeatChoice(FeatSlotType.REGULAR, "improved_familiar"),
            ) else level
        },
    )

    @Test
    fun `improved familiar feat requires an active familiar-granting source`() {
        val bondedObjectWizard = wizard(7).copy(levels = wizard(7).levels.map { level ->
            if (level.level == 1) level.copy(
                selections = mapOf(WIZARD_ARCANE_BOND_SELECTION_KEY to mapOf("wizard_arcane_bond_object" to 1)),
            ) else level
        })
        val invalid = withImprovedFamiliar(bondedObjectWizard)
        assertTrue(computeFeatPrerequisiteViolations(invalid, rules).any { it.featId == "improved_familiar" })

        val valid = withImprovedFamiliar(wizard(7))
        assertFalse(computeFeatPrerequisiteViolations(valid, rules).any { it.featId == "improved_familiar" })

        val tooLow = wizard(1).copy(levels = wizard(1).levels.map { level ->
            level.copy(featChoices = listOf(FeatChoice(FeatSlotType.REGULAR, "improved_familiar")))
        })
        assertTrue(computeFeatPrerequisiteViolations(tooLow, rules).any { it.featId == "improved_familiar" })
    }

    @Test
    fun `catalog enforces arcane caster level and one-step alignment on both axes`() {
        val level3 = withImprovedFamiliar(wizard(3))
        val level7 = withImprovedFamiliar(wizard(7))
        assertTrue(legalFamiliarSpeciesFor(level3, rules).any { it.id == "celestial_hawk" })
        assertFalse(legalFamiliarSpeciesFor(level3, rules).any { it.id == "small_air_elemental" })
        assertFalse(legalFamiliarSpeciesFor(level3, rules).any { it.id == "imp" })
        assertTrue(legalFamiliarSpeciesFor(level7, rules).any { it.id == "imp" })

        val lawfulGood = level7.copy(alignment = Alignment.LAWFUL_GOOD)
        assertFalse(legalFamiliarSpeciesFor(lawfulGood, rules).any { it.id == "imp" })
        assertTrue(legalFamiliarSpeciesFor(lawfulGood, rules).any { it.id == "pseudodragon" })
        assertTrue(familiarAlignmentCompatible(Alignment.TRUE_NEUTRAL, Alignment.LAWFUL_EVIL))
        assertFalse(familiarAlignmentCompatible(Alignment.CHAOTIC_GOOD, Alignment.LAWFUL_EVIL))
    }

    @Test
    fun `illegal improved species invalidates progression and nonanimals do not gain animal speech`() {
        val tooLow = withImprovedFamiliar(wizard(3))
        assertFalse(computeCompanionProgression(familiar("imp"), tooLow, rules)!!.ownershipValid)

        val valid = withImprovedFamiliar(wizard(7)).copy(alignment = Alignment.LAWFUL_NEUTRAL)
        val impProgression = computeCompanionProgression(familiar("imp"), valid, rules)!!
        assertTrue(impProgression.ownershipValid)
        assertFalse(impProgression.hasSpeakWithAnimalsOfItsKind)
        assertFalse(impProgression.specialAbilities.any { it.startsWith("Speak with Animals") })
    }

    @Test
    fun `familiar uses better master or native ranks with its own ability and class skills`() {
        val master = wizard(5, "perception")
        val cat = familiar("cat")
        val result = computePortfolioSheets(listOf(master, cat), rules).getValue(cat.id)

        assertEquals(5, result.progression!!.inheritedMasterSkillRanks["perception"])
        assertEquals(1, result.progression!!.nativeSkillRanks["perception"])
        assertEquals(9, result.sheet.skills.getValue("perception").total) // 5 ranks + 1 Wis + 3 class
        assertEquals(14, result.sheet.skills.getValue("stealth").total) // native Bestiary total
        assertEquals(30, result.sheet.movementSpeeds.getValue(com.grimlore.app.model.MovementMode.LAND))
        assertEquals(2, result.sheet.naturalAttacks.size)
    }

    @Test
    fun `familiar abilities unlock at exact master levels`() {
        val level1 = computeCompanionProgression(familiar("bat"), wizard(1), rules)!!
        assertTrue(level1.hasAlertness)
        assertTrue(level1.hasImprovedEvasion)
        assertTrue(level1.hasShareSpells)
        assertTrue(level1.hasEmpathicLink)
        assertFalse(level1.hasDeliverTouchSpells)

        assertTrue(computeCompanionProgression(familiar("bat"), wizard(3), rules)!!.hasDeliverTouchSpells)
        assertTrue(computeCompanionProgression(familiar("bat"), wizard(5), rules)!!.hasSpeakWithMaster)
        assertTrue(computeCompanionProgression(familiar("bat"), wizard(7), rules)!!.hasSpeakWithAnimalsOfItsKind)
        assertEquals(16, computeCompanionProgression(familiar("bat"), wizard(11), rules)!!.spellResistance)
        val level13Sheet = computePortfolioSheets(listOf(wizard(13), familiar("bat")), rules).getValue("familiar").sheet
        assertEquals(1, level13Sheet.companionProgression!!.scryUsesPerDay)
        assertEquals(
            1,
            computeTrackedResourceDefinitions(familiar("bat"), level13Sheet, rules)
                .single { it.id == "familiar_scry" }.maximum,
        )
    }

    @Test
    fun `master receives species benefit and arm reach gated Alertness`() {
        val master = wizard(5, "perception")
        val nearbyToad = familiar("toad", withinArmsReach = true)
        val farToad = familiar("toad", withinArmsReach = false)
        val base = computeCharacterSheet(master, rules)
        val nearby = computePortfolioSheets(listOf(master, nearbyToad), rules).getValue(master.id).sheet
        val far = computePortfolioSheets(listOf(master, farToad), rules).getValue(master.id).sheet

        assertEquals(base.hitPoints + 3, nearby.hitPoints)
        assertEquals(base.skills.getValue("perception").total + 2, nearby.skills.getValue("perception").total)
        assertEquals(base.skills.getValue("perception").total, far.skills.getValue("perception").total)
    }

    @Test
    fun `wizard bonded object does not validate familiar ownership`() {
        val owner = wizard(5).copy(levels = wizard(5).levels.map { level ->
            if (level.level == 1) level.copy(
                selections = mapOf(WIZARD_ARCANE_BOND_SELECTION_KEY to mapOf("wizard_arcane_bond_object" to 1)),
            ) else level
        })
        val progression = computeCompanionProgression(familiar("cat"), owner, rules)!!
        assertEquals(0, progression.effectiveLevel)
        assertFalse(progression.ownershipValid)
        assertFalse(canCreateFamiliarFor(owner, rules))
    }

    @Test
    fun `ordinary sorcerer and arcanist levels do not grant or advance a familiar`() {
        fun owner(classId: String) = wizard(8).copy(
            levels = (1..8).map { CharacterLevel(it, classId) },
        )
        listOf(owner("sorcerer"), owner("arcanist")).forEach { ordinaryCaster ->
            val progression = computeCompanionProgression(familiar("cat"), ordinaryCaster, rules)!!
            assertEquals(0, progression.effectiveLevel)
            assertTrue(progression.sourceContributions.isEmpty())
            assertFalse(progression.ownershipValid)
            assertFalse(canCreateFamiliarFor(ordinaryCaster, rules))
        }
    }

    @Test
    fun `arcanist levels count only after selecting the Familiar exploit`() {
        val ordinary = wizard(8).copy(levels = (1..8).map { CharacterLevel(it, "arcanist") })
        val withExploit = ordinary.copy(levels = ordinary.levels.map { level ->
            if (level.level == 1) level.copy(
                selections = mapOf(
                    ARCANIST_EXPLOIT_SELECTION_KEY to mapOf(ArcanistExploits.FAMILIAR to 1),
                ),
            ) else level
        })
        val progression = computeCompanionProgression(familiar("cat"), withExploit, rules)!!
        assertEquals(8, progression.effectiveLevel)
        assertEquals(mapOf("Arcanist Familiar exploit" to 8), progression.sourceContributions)
        assertTrue(canCreateFamiliarFor(withExploit, rules))
    }

    @Test
    fun `shaman spirit animal grants familiar ownership and full shaman progression`() {
        val shaman = wizard(10).copy(
            levels = (1..10).map { level -> CharacterLevel(level, "shaman") },
        )
        val sheet = computeCharacterSheet(shaman, rules)
        val progression = computeCompanionProgression(familiar("cat"), shaman, rules)!!

        assertTrue(canAcquireFamiliar(shaman, sheet))
        assertTrue(canCreateFamiliarFor(shaman, rules))
        assertEquals(10, progression.effectiveLevel)
        assertEquals(mapOf("Shaman Spirit Animal" to 10), progression.sourceContributions)
        assertTrue(progression.ownershipValid)
        assertTrue(progression.hasDeliverTouchSpells)
    }

    @Test
    fun `shaman archetype that removes spirit animal cannot create or advance one`() {
        val shaman = wizard(10).copy(
            levels = (1..10).map { level ->
                CharacterLevel(
                    level = level,
                    classId = "shaman",
                    archetypeIds = if (level == 1) setOf("shaman_crystal_tender") else emptySet(),
                )
            },
        )
        val sheet = computeCharacterSheet(shaman, rules)
        val progression = computeCompanionProgression(familiar("cat"), shaman, rules)!!

        assertFalse(canAcquireFamiliar(shaman, sheet))
        assertFalse(canCreateFamiliarFor(shaman, rules))
        assertEquals(0, progression.effectiveLevel)
        assertTrue(progression.sourceContributions.isEmpty())
        assertFalse(progression.ownershipValid)
    }

    @Test
    fun `shaman spirit animal stacks with familiar granting class levels`() {
        val multiclass = wizard(8).copy(
            levels = (1..5).map { level -> CharacterLevel(level, "shaman") } +
                (6..8).map { level -> CharacterLevel(level, "witch") },
        )
        val progression = computeCompanionProgression(familiar("cat"), multiclass, rules)!!

        assertEquals(8, progression.effectiveLevel)
        assertEquals(5, progression.sourceContributions.getValue("Shaman Spirit Animal"))
        assertEquals(3, progression.sourceContributions.getValue("Witch's Familiar"))
        assertTrue(progression.ownershipValid)
    }

    @Test
    fun `explicit override is the only manual bypass for a caster without a familiar source`() {
        val sorcerer = wizard(8).copy(levels = (1..8).map { CharacterLevel(it, "sorcerer") })
        assertFalse(canCreateFamiliarFor(sorcerer, rules))
        assertTrue(canCreateFamiliarFor(sorcerer, rules, effectiveLevelOverride = 8))
    }
}

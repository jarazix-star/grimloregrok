package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.content.CoreCompanionChoices
import com.grimlore.app.content.WIZARD_ARCANE_BOND_SELECTION_KEY
import com.grimlore.app.content.WIZARD_FAMILIAR_OPTION_ID
import com.grimlore.app.content.eidolonStartingAbilityScores
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ActorRole
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.CompanionState
import com.grimlore.app.model.EidolonBaseForm
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.MovementMode
import com.grimlore.app.model.SavingThrow
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PortfolioEngineTest {
    private val rules = defaultRulesDatabase()

    private fun actor(
        id: String,
        role: ActorRole = ActorRole.PLAYER_CHARACTER,
        classId: String? = null,
        levels: Int = 0,
        ownerId: String? = null,
        effectiveLevelOverride: Int? = null,
    ) = Character(
        id = id,
        name = id,
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
        levels = if (classId == null) emptyList() else (1..levels).map { CharacterLevel(it, classId) },
        portfolioId = "portfolio",
        actorRole = role,
        companionState = ownerId?.let { CompanionState(it, effectiveLevelOverride) },
    )

    private fun Character.select(level: Int, pool: String, option: String): Character = copy(
        levels = levels.map { entry ->
            if (entry.level == level) entry.copy(selections = entry.selections + (pool to mapOf(option to 1))) else entry
        },
    )

    @Test
    fun `familiar inherits master BAB saves and half hit points`() {
        val owner = actor("wizard", classId = "wizard", levels = 5).select(
            1, WIZARD_ARCANE_BOND_SELECTION_KEY, WIZARD_FAMILIAR_OPTION_ID,
        )
        val familiar = actor("familiar", ActorRole.FAMILIAR, ownerId = owner.id).copy(
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { ability ->
                if (ability == Ability.DEX) 14 else 10
            }),
            companionState = CompanionState(
                ownerActorId = owner.id,
                familiarSpeciesId = "cat",
                familiarNativeBaseSavingThrows = mapOf(
                    SavingThrow.FORTITUDE to 2,
                    SavingThrow.REFLEX to 3,
                    SavingThrow.WILL to 0,
                ),
            ),
        )
        val result = computePortfolioSheets(listOf(owner, familiar), rules).getValue(familiar.id)
        val progression = result.progression!!

        assertEquals(5, progression.effectiveLevel)
        assertEquals(2, progression.baseAttackBonus)
        assertEquals(3, progression.naturalArmorBonus)
        assertEquals(8, progression.intelligenceScore)
        assertEquals(2, progression.baseSavingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(3, progression.baseSavingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(4, progression.baseSavingThrows.getValue(SavingThrow.WILL))
        assertEquals(2, result.sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(5, result.sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(4, result.sheet.savingThrows.getValue(SavingThrow.WILL))
        assertEquals(computeCharacterSheet(owner, rules).hitPoints / 2, result.sheet.hitPoints)
        assertEquals(2, result.sheet.baseAttackBonus)
        assertEquals(8, result.sheet.abilityScores[Ability.INT])
    }

    @Test
    fun `animal companion progression drives HD BAB saves armor abilities and tricks`() {
        val owner = actor("druid", classId = "druid", levels = 6).select(
            1,
            CoreCompanionChoices.DRUID_NATURE_BOND_POOL,
            CoreCompanionChoices.DRUID_ANIMAL_COMPANION,
        )
        val companion = actor("wolf", ActorRole.ANIMAL_COMPANION, ownerId = owner.id)
        val result = computePortfolioSheets(listOf(owner, companion), rules).getValue(companion.id)
        val progression = result.progression!!

        assertEquals(6, progression.effectiveLevel)
        assertEquals(6, progression.hitDice)
        assertEquals(4, progression.baseAttackBonus)
        assertEquals(5, progression.baseSavingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(2, progression.baseSavingThrows.getValue(SavingThrow.WILL))
        assertEquals(4, progression.naturalArmorBonus)
        assertEquals(2, progression.abilityModifiers.getValue(Ability.STR))
        assertEquals(3, progression.bonusTricks)
        assertEquals(27, result.sheet.hitPoints)
        assertEquals(15, result.sheet.armorClass.normal)

        val secondLevel = computePortfolioSheets(
            listOf(owner, companion.copy(companionState = CompanionState(owner.id, 2))),
            rules,
        ).getValue(companion.id).progression!!
        assertEquals(3, secondLevel.hitDice)
        assertEquals(0, secondLevel.naturalArmorBonus)
        assertEquals(1, secondLevel.bonusTricks)
    }

    @Test
    fun `ranger levels require the animal companion hunters bond choice`() {
        val companion = actor("wolf", ActorRole.ANIMAL_COMPANION, ownerId = "ranger")
        val noChoice = actor("ranger", classId = "ranger", levels = 10)
        val allyBond = noChoice.select(4, CoreCompanionChoices.RANGER_HUNTERS_BOND_POOL, CoreCompanionChoices.RANGER_COMPANIONS)
        val animalBond = noChoice.select(4, CoreCompanionChoices.RANGER_HUNTERS_BOND_POOL, CoreCompanionChoices.RANGER_ANIMAL_COMPANION)

        listOf(noChoice, allyBond).forEach { owner ->
            val progression = computePortfolioSheets(listOf(owner, companion), rules).getValue(companion.id).progression!!
            assertEquals(0, progression.effectiveLevel)
            assertTrue(!progression.ownershipValid)
        }
        val progression = computePortfolioSheets(listOf(animalBond, companion), rules).getValue(companion.id).progression!!
        assertEquals(7, progression.effectiveLevel)
        assertEquals(7, progression.sourceContributions["Ranger Hunter's Bond"])
        assertTrue(progression.ownershipValid)
    }

    @Test
    fun `animal domain and other represented companion sources contribute only when owned`() {
        val companion = actor("wolf", ActorRole.ANIMAL_COMPANION, ownerId = "owner")
        fun progression(owner: Character) = computePortfolioSheets(
            listOf(owner.copy(id = "owner"), companion), rules,
        ).getValue(companion.id).progression!!

        val cleric = actor("owner", classId = "cleric", levels = 10)
        assertEquals(0, progression(cleric).effectiveLevel)
        assertEquals(7, progression(cleric.select(1, "cleric_domain", "domain_animal")).effectiveLevel)

        val inquisitor = actor("owner", classId = "inquisitor", levels = 8)
        assertEquals(5, progression(inquisitor.select(1, "cleric_domain", "domain_animal")).effectiveLevel)

        val oracle = actor("owner", classId = "oracle", levels = 9)
        assertEquals(9, progression(oracle.select(1, "oracle_revelation", "oracle_revelation_nature_bonded_mount")).effectiveLevel)

        val hunter = actor("owner", classId = "hunter", levels = 8)
        assertEquals(8, progression(hunter).effectiveLevel)

        val cavalier = actor("owner", classId = "cavalier", levels = 6)
        assertEquals(6, progression(cavalier).effectiveLevel)

        val samurai = actor("owner", classId = "samurai", levels = 6)
        assertEquals(6, progression(samurai).effectiveLevel)

        val sacredHuntsmaster = actor("owner", classId = "inquisitor", levels = 6).copy(
            levels = (1..6).map { level -> CharacterLevel(level, "inquisitor", archetypeIds = setOf("inquisitor_sacred_huntsmaster")) },
        )
        assertEquals(6, progression(sacredHuntsmaster).effectiveLevel)

        val paladin = actor("owner", classId = "paladin", levels = 8)
        assertEquals(0, progression(paladin).effectiveLevel)
        assertEquals(8, progression(paladin.select(5, CoreCompanionChoices.PALADIN_DIVINE_BOND_POOL, CoreCompanionChoices.PALADIN_MOUNT)).effectiveLevel)

        val animalAlly = actor("owner", classId = "fighter", levels = 7).copy(
            levels = (1..7).map { level ->
                CharacterLevel(
                    level,
                    "fighter",
                    featChoices = if (level == 7) listOf(FeatChoice(FeatSlotType.REGULAR, "general_animal_ally")) else emptyList(),
                )
            },
        )
        assertEquals(4, progression(animalAlly).effectiveLevel)
    }

    @Test
    fun `eidolon progression supplies combat HD evolutions and attack limit`() {
        val owner = actor("summoner", classId = "summoner", levels = 9)
        val eidolon = actor("eidolon", ActorRole.EIDOLON, ownerId = owner.id)
        val progression = computePortfolioSheets(listOf(owner, eidolon), rules).getValue(eidolon.id).progression!!

        assertEquals(9, progression.effectiveLevel)
        assertEquals(7, progression.hitDice)
        assertEquals(7, progression.baseAttackBonus)
        assertEquals(8, progression.naturalArmorBonus)
        assertEquals(3, progression.abilityModifiers.getValue(Ability.STR))
        assertEquals(13, progression.evolutionPool)
        assertEquals(5, progression.maximumNaturalAttacks)

        val biped = eidolon.copy(companionState = CompanionState(owner.id, eidolonBaseForm = EidolonBaseForm.BIPED))
        val bipedProgression = computePortfolioSheets(listOf(owner, biped), rules).getValue(biped.id).progression!!
        assertEquals(5, bipedProgression.baseSavingThrows.getValue(SavingThrow.WILL))
        assertEquals(2, bipedProgression.baseSavingThrows.getValue(SavingThrow.REFLEX))
    }

    @Test
    fun `each eidolon base form supplies its complete APG starting package`() {
        val owner = actor("summoner", classId = "summoner", levels = 1)

        fun result(form: EidolonBaseForm) = actor("eidolon", ActorRole.EIDOLON, ownerId = owner.id).copy(
            baseAbilityScores = eidolonStartingAbilityScores(form),
            companionState = CompanionState(owner.id, eidolonBaseForm = form),
        ).let { eidolon -> computePortfolioSheets(listOf(owner, eidolon), rules).getValue(eidolon.id) }

        val biped = result(EidolonBaseForm.BIPED)
        assertEquals(30, biped.sheet.speed)
        assertEquals(2, biped.progression!!.naturalArmorBonus)
        assertEquals(13, biped.sheet.armorClass.normal) // 10 +1 Dex +2 natural armor
        assertEquals(16, biped.sheet.abilityScores[Ability.STR])
        assertEquals(2, biped.sheet.naturalAttacks.single().count)
        assertEquals("1d4", biped.sheet.naturalAttacks.single().damage)
        assertEquals(listOf("claws", "limbs_arms", "limbs_legs"), biped.progression!!.freeEvolutionIds)

        val quadruped = result(EidolonBaseForm.QUADRUPED)
        assertEquals(40, quadruped.sheet.speed)
        assertEquals("Bite", quadruped.sheet.naturalAttacks.single().name)
        assertEquals("1d6", quadruped.sheet.naturalAttacks.single().damage)
        assertEquals(listOf("bite", "limbs_legs", "limbs_legs"), quadruped.progression!!.freeEvolutionIds)

        val serpentine = result(EidolonBaseForm.SERPENTINE)
        assertEquals(20, serpentine.sheet.speed)
        assertEquals(20, serpentine.sheet.movementSpeeds.getValue(MovementMode.CLIMB))
        assertEquals(listOf("Bite", "Tail Slap"), serpentine.sheet.naturalAttacks.map { it.name })
        assertTrue(serpentine.sheet.naturalAttacks.first().notes.contains("Reach 10 ft."))
        assertEquals(
            listOf("bite", "climb", "reach_bite", "tail", "tail_slap"),
            serpentine.progression!!.freeEvolutionIds,
        )
        assertEquals(2, serpentine.progression!!.naturalArmorBonus)
    }

    @Test
    fun `cohort remains a full actor and reports leadership level ceiling`() {
        val owner = actor("leader", classId = "fighter", levels = 10)
        val cohort = actor("cohort", ActorRole.COHORT, classId = "rogue", levels = 8, ownerId = owner.id)
        val result = computePortfolioSheets(listOf(owner, cohort), rules).getValue(cohort.id)

        assertEquals(8, result.progression!!.maximumCohortLevel)
        assertEquals(8, result.sheet.characterLevel)
        assertEquals(6, result.sheet.baseAttackBonus)
    }

    @Test
    fun `unlinked and legacy actors remain ordinary standalone characters`() {
        val legacy = actor("legacy").copy(portfolioId = "", actorRole = ActorRole.PLAYER_CHARACTER, companionState = null)
        assertEquals(legacy.id, legacy.effectivePortfolioId())
        assertNull(computePortfolioSheets(listOf(legacy), rules).getValue(legacy.id).progression)

        val encoded = Json.encodeToString(Character.serializer(), legacy)
        val restored = Json.decodeFromString(Character.serializer(), encoded)
        assertTrue(restored.portfolioId.isBlank())
        assertEquals(ActorRole.PLAYER_CHARACTER, restored.actorRole)
        assertNull(restored.companionState)
    }
}

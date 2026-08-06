package com.grimlore.app.engine

import com.grimlore.app.content.AnimalCompanionSpeciesCatalog
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.content.CoreCompanionChoices
import com.grimlore.app.model.Ability
import com.grimlore.app.model.ActorRole
import com.grimlore.app.model.AnimalCompanionAdvancementChoice
import com.grimlore.app.model.AnimalCompanionFeatChoice
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.CompanionState
import com.grimlore.app.model.MovementMode
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.Size
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AnimalCompanionSpeciesTest {
    private val rules = defaultRulesDatabase()

    private fun owner(level: Int) = Character(
        id = "druid",
        name = "Druid",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = com.grimlore.app.model.AbilityScores(Ability.entries.associateWith { 10 }),
        levels = (1..level).map {
            CharacterLevel(
                it,
                "druid",
                selections = if (it == 1) mapOf(
                    CoreCompanionChoices.DRUID_NATURE_BOND_POOL to mapOf(CoreCompanionChoices.DRUID_ANIMAL_COMPANION to 1),
                ) else emptyMap(),
            )
        },
        portfolioId = "test-portfolio",
    )

    private fun companion(speciesId: String, owner: Character): Character {
        val species = rules.animalCompanionSpecies.getValue(speciesId)
        return Character(
            id = speciesId,
            name = species.name,
            alignment = Alignment.TRUE_NEUTRAL,
            // Character's legacy race field remains required for save compatibility, but the
            // companion species facade must replace it completely during sheet calculation.
            raceId = "human",
            baseAbilityScores = species.startingAbilityScores(),
            portfolioId = owner.portfolioId,
            actorRole = ActorRole.ANIMAL_COMPANION,
            companionState = CompanionState(
                ownerActorId = owner.id,
                animalCompanionSpeciesId = species.id,
            ),
        )
    }

    @Test
    fun `catalog contains every first-party Archives of Nethys companion block`() {
        val species = AnimalCompanionSpeciesCatalog.all

        assertEquals(214, species.size)
        assertEquals(species.size, species.map { it.id }.distinct().size)
        assertTrue(species.all { it.source.isNotBlank() })
        assertTrue(species.all { it.movementSpeeds.isNotEmpty() })
        assertTrue(species.all { it.naturalAttacks.isNotEmpty() })
        assertTrue(species.all { definition -> Ability.entries.all { it in definition.abilityScores } })
        assertTrue(species.all { it.advancement != null })
    }

    @Test
    fun `wolf begins with published statistics and companion table progression`() {
        val owner = owner(1)
        val result = computePortfolioSheets(
            listOf(owner, companion("animal_companion_wolf", owner)),
            rules,
        ).getValue("animal_companion_wolf")

        assertEquals(13, result.sheet.abilityScores[Ability.STR])
        assertEquals(15, result.sheet.abilityScores[Ability.DEX])
        assertEquals(15, result.sheet.abilityScores[Ability.CON])
        assertEquals(Size.MEDIUM, result.sheet.effectiveSize)
        assertEquals(50, result.sheet.speed)
        assertEquals(50, result.sheet.movementSpeeds[MovementMode.LAND])
        assertEquals(2, result.progression!!.naturalArmorBonus)
        assertEquals(14, result.sheet.armorClass.normal)
        assertEquals(13, result.sheet.hitPoints)
        assertEquals(listOf("Link", "Share Spells"), result.progression!!.specialAbilities.takeLast(2))

        val bite = result.sheet.naturalAttacks.single()
        assertEquals("Bite", bite.name)
        assertEquals(1, bite.count)
        assertEquals(2, bite.attackBonus)
        assertEquals("1d6", bite.damage)
        assertEquals(1, bite.damageBonus)
        assertTrue(bite.notes.contains("trip"))
    }

    @Test
    fun `wolf seventh-level advancement composes with the companion table`() {
        val owner = owner(7)
        val result = computePortfolioSheets(
            listOf(owner, companion("animal_companion_wolf", owner)),
            rules,
        ).getValue("animal_companion_wolf")

        assertEquals(Size.LARGE, result.sheet.effectiveSize)
        assertEquals(23, result.sheet.abilityScores[Ability.STR])
        assertEquals(15, result.sheet.abilityScores[Ability.DEX])
        assertEquals(19, result.sheet.abilityScores[Ability.CON])
        assertEquals(8, result.progression!!.naturalArmorBonus)
        assertEquals(19, result.sheet.armorClass.normal)
        assertEquals(51, result.sheet.hitPoints)
        assertEquals("1d8", result.sheet.naturalAttacks.single().damage)
        assertEquals(9, result.sheet.naturalAttacks.single().attackBonus)
        assertEquals(9, result.sheet.naturalAttacks.single().damageBonus)
        assertTrue("Evasion" in result.progression!!.specialAbilities)
        assertTrue("Devotion" in result.progression!!.specialAbilities)
    }

    @Test
    fun `aquatic and multiattack species retain their distinct movement and attacks`() {
        val owner = owner(1)
        val sharkResult = computePortfolioSheets(
            listOf(owner, companion("animal_companion_shark", owner)),
            rules,
        ).getValue("animal_companion_shark")
        assertEquals(0, sharkResult.sheet.speed)
        assertFalse(MovementMode.LAND in sharkResult.sheet.movementSpeeds)
        assertEquals(60, sharkResult.sheet.movementSpeeds[MovementMode.SWIM])

        val apeResult = computePortfolioSheets(
            listOf(owner, companion("animal_companion_ape", owner)),
            rules,
        ).getValue("animal_companion_ape")
        assertEquals(30, apeResult.sheet.movementSpeeds[MovementMode.CLIMB])
        assertEquals(2, apeResult.sheet.naturalAttacks.size)
        assertEquals(2, apeResult.sheet.naturalAttacks.first { it.name == "Claws" }.count)
        assertNotNull(apeResult.progression?.animalCompanionSpeciesName)
    }

    @Test
    fun `ninth-level multiattack adds the published fallback attack when needed`() {
        val owner = owner(9)
        val wolfResult = computePortfolioSheets(
            listOf(owner, companion("animal_companion_wolf", owner)),
            rules,
        ).getValue("animal_companion_wolf")

        assertEquals(2, wolfResult.sheet.naturalAttacks.size)
        val primary = wolfResult.sheet.naturalAttacks.first { it.name == "Bite" }
        val fallback = wolfResult.sheet.naturalAttacks.first { it.name == "Bite (Multiattack)" }
        assertEquals(primary.attackBonus - 5, fallback.attackBonus)

        val apeResult = computePortfolioSheets(
            listOf(owner, companion("animal_companion_ape", owner)),
            rules,
        ).getValue("animal_companion_ape")
        assertEquals(2, apeResult.sheet.naturalAttacks.size)
        assertEquals(3, apeResult.sheet.naturalAttacks.sumOf { it.count })
    }

    @Test
    fun `advancement package can be replaced by dexterity and constitution`() {
        val owner = owner(7)
        val alternate = companion("animal_companion_wolf", owner).let { actor ->
            actor.copy(companionState = actor.companionState!!.copy(
                animalCompanionAdvancementChoice = AnimalCompanionAdvancementChoice.DEXTERITY_AND_CONSTITUTION,
            ))
        }
        val result = computePortfolioSheets(listOf(owner, alternate), rules).getValue(alternate.id)

        assertEquals(Size.MEDIUM, result.sheet.effectiveSize)
        assertEquals(15, result.sheet.abilityScores[Ability.STR])
        assertEquals(19, result.sheet.abilityScores[Ability.DEX])
        assertEquals(17, result.sheet.abilityScores[Ability.CON])
        assertEquals("1d6", result.sheet.naturalAttacks.single().damage)
        assertFalse(result.progression!!.specialAbilities.any { it.contains("Large", ignoreCase = true) })
    }

    @Test
    fun `hit dice grant selectable ability increases skill ranks and feat slots`() {
        val owner = owner(9)
        val trained = companion("animal_companion_wolf", owner).let { actor ->
            actor.copy(companionState = actor.companionState!!.copy(
                animalCompanionAbilityIncreases = mapOf(4 to Ability.INT, 8 to Ability.INT),
                animalCompanionSkillRanks = mapOf("perception" to 7, "stealth" to 1),
                animalCompanionFeatChoices = listOf(
                    AnimalCompanionFeatChoice(1, "monster_improved_natural_armor"),
                    AnimalCompanionFeatChoice(3, "monster_improved_natural_attack", "natural_attack_kind:BITE"),
                    AnimalCompanionFeatChoice(5, "toughness"),
                    AnimalCompanionFeatChoice(7, "weapon_focus", "natural_attack_kind:BITE"),
                ),
            ))
        }
        val result = computePortfolioSheets(listOf(owner, trained), rules).getValue(trained.id)
        val withoutFeats = computePortfolioSheets(
            listOf(owner, trained.copy(companionState = trained.companionState!!.copy(animalCompanionFeatChoices = emptyList()))),
            rules,
        ).getValue(trained.id)

        assertEquals(listOf(4, 8), result.progression!!.abilityIncreaseHitDice)
        assertEquals(8, result.progression!!.skillRanksAvailable)
        assertEquals(result.progression!!.hitDice, result.sheet.characterLevel)
        assertEquals(4, result.progression!!.featSlots)
        assertEquals(4, result.sheet.abilityScores[Ability.INT])
        assertEquals(7, result.sheet.skills.getValue("perception").ranks)
        assertTrue(result.sheet.skills.getValue("perception").isClassSkill)
        assertEquals("2d6", result.sheet.naturalAttacks.first { it.name == "Bite" }.damage)
        assertEquals(withoutFeats.sheet.naturalAttacks.first { it.name == "Bite" }.attackBonus + 1,
            result.sheet.naturalAttacks.first { it.name == "Bite" }.attackBonus)
        assertEquals(withoutFeats.sheet.armorClass.normal + 1, result.sheet.armorClass.normal)
        assertEquals(withoutFeats.sheet.hitPoints + 8, result.sheet.hitPoints)
    }

    @Test
    fun `evasion devotion and improved evasion become operational at table levels`() {
        val levelSixOwner = owner(6)
        val levelSix = companion("animal_companion_wolf", levelSixOwner)
        val base = computePortfolioSheets(listOf(levelSixOwner, levelSix), rules).getValue(levelSix.id)
        val againstEnchantment = levelSix.copy(
            enabledModifierContexts = setOf(ModifierCondition.AGAINST_ENCHANTMENT),
        )
        val defended = computePortfolioSheets(listOf(levelSixOwner, againstEnchantment), rules).getValue(levelSix.id)

        assertTrue(base.sheet.evasion)
        assertFalse(base.sheet.improvedEvasion)
        assertEquals(4, base.sheet.devotionSaveBonus)
        assertTrue(ModifierCondition.AGAINST_ENCHANTMENT in base.sheet.availableModifierContexts)
        assertEquals(
            base.sheet.savingThrows.getValue(SavingThrow.WILL) + 4,
            defended.sheet.savingThrows.getValue(SavingThrow.WILL),
        )

        val levelFifteenOwner = owner(15)
        val levelFifteen = companion("animal_companion_wolf", levelFifteenOwner)
        val advanced = computePortfolioSheets(listOf(levelFifteenOwner, levelFifteen), rules).getValue(levelFifteen.id)
        assertTrue(advanced.sheet.improvedEvasion)
    }

    @Test
    fun `animal intelligence feat list rank budget and hit die cap are enforced by the engine`() {
        val owner = owner(1)
        val invalid = companion("animal_companion_wolf", owner).let { actor ->
            actor.copy(companionState = actor.companionState!!.copy(
                animalCompanionSkillRanks = mapOf("bluff" to 2, "perception" to 99),
                animalCompanionFeatChoices = listOf(AnimalCompanionFeatChoice(1, "alertness")),
            ))
        }
        val result = computePortfolioSheets(listOf(owner, invalid), rules).getValue(invalid.id)

        assertEquals(2, result.progression!!.skillRanksAvailable)
        assertEquals(2, result.sheet.skills.getValue("perception").ranks)
        assertEquals(0, result.sheet.skills.getValue("bluff").ranks)
        assertFalse("alertness" in result.sheet.feats)
    }
}

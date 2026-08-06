package com.grimlore.app.engine

import com.grimlore.app.content.EidolonEvolutions
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.content.eidolonStartingAbilityScores
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ActorRole
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.CompanionState
import com.grimlore.app.model.EidolonBaseForm
import com.grimlore.app.model.EidolonEvolutionChoice
import com.grimlore.app.model.EnergyType
import com.grimlore.app.model.Size
import com.grimlore.app.model.WeaponProficiency
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class EidolonEvolutionEngineTest {
    private val rules = defaultRulesDatabase()

    private fun owner(level: Int) = Character(
        id = "summoner",
        name = "Summoner",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
        levels = (1..level).map { CharacterLevel(it, "summoner") },
        portfolioId = "test",
    )

    private fun eidolon(
        form: EidolonBaseForm,
        choices: List<EidolonEvolutionChoice>,
    ) = Character(
        id = "eidolon",
        name = "Eidolon",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = eidolonStartingAbilityScores(form),
        levels = emptyList(),
        portfolioId = "test",
        actorRole = ActorRole.EIDOLON,
        companionState = CompanionState("summoner", eidolonBaseForm = form, eidolonEvolutions = choices),
    )

    @Test
    fun `catalog contains every APG evolution at its published point tier`() {
        assertEquals(49, EidolonEvolutions.all.size)
        assertEquals(mapOf(1 to 23, 2 to 15, 3 to 6, 4 to 5), EidolonEvolutions.all.groupingBy { it.cost }.eachCount())
        assertEquals(9, EidolonEvolutions.byId.getValue("breath_weapon").minimumSummonerLevel)
        assertEquals(11, EidolonEvolutions.byId.getValue("blindsight").minimumSummonerLevel)
        assertTrue(EidolonBaseForm.QUADRUPED in EidolonEvolutions.byId.getValue("pounce").allowedForms)
    }

    @Test
    fun `exact budget applies armor resistance and skilled mechanics`() {
        val actor = eidolon(EidolonBaseForm.QUADRUPED, listOf(
            EidolonEvolutionChoice("improved_natural_armor"),
            EidolonEvolutionChoice("resistance", EnergyType.FIRE.name),
            EidolonEvolutionChoice("skilled", "perception"),
        ))
        val result = computePortfolioSheets(listOf(owner(1), actor), rules).getValue(actor.id)
        assertEquals(3, result.progression!!.evolutionPointsSpent)
        assertTrue(result.progression!!.evolutionViolations.isEmpty())
        assertEquals(4, result.progression!!.naturalArmorBonus)
        assertEquals(5, result.sheet.energyResistances.getValue(EnergyType.FIRE))
        assertEquals(8, result.sheet.skills.getValue("perception").total)
    }

    @Test
    fun `level form dependency and natural attack limits produce validation errors`() {
        val biped = eidolon(EidolonBaseForm.BIPED, listOf(
            EidolonEvolutionChoice("pounce"),
            EidolonEvolutionChoice("blindsight"),
            EidolonEvolutionChoice("claws"),
        ))
        val violations = computePortfolioSheets(listOf(owner(1), biped), rules)
            .getValue(biped.id).progression!!.evolutionViolations
        assertTrue(violations.any { "not available" in it })
        assertTrue(violations.any { "summoner level 11" in it })
        assertTrue(violations.any { "requires blindsense" in it })
        assertTrue(violations.any { "Natural attack maximum exceeded" in it })
    }

    @Test
    fun `large and ability increase cascade through size abilities armor and damage`() {
        val actor = eidolon(EidolonBaseForm.BIPED, listOf(
            EidolonEvolutionChoice("large"),
            EidolonEvolutionChoice("ability_increase", Ability.STR.name),
            EidolonEvolutionChoice("resistance", EnergyType.COLD.name),
            EidolonEvolutionChoice("skilled", "perception"),
            EidolonEvolutionChoice("magic_attacks"),
        ))
        val result = computePortfolioSheets(listOf(owner(8), actor), rules).getValue(actor.id)
        assertTrue(result.progression!!.evolutionViolations.isEmpty())
        assertEquals(11, result.progression!!.evolutionPointsSpent)
        assertEquals(Size.LARGE, result.sheet.effectiveSize)
        assertEquals(29, result.sheet.abilityScores[Ability.STR])
        assertEquals(10, result.progression!!.naturalArmorBonus)
        assertEquals("1d6", result.sheet.naturalAttacks.single().damage)
    }

    @Test
    fun `movement attacks upgrades and serialization remain operational`() {
        val actor = eidolon(EidolonBaseForm.SERPENTINE, listOf(
            EidolonEvolutionChoice("flight", "wings", extraPoints = 1),
            EidolonEvolutionChoice("energy_attacks", EnergyType.FIRE.name),
            EidolonEvolutionChoice("gills"),
            EidolonEvolutionChoice("resistance", EnergyType.ACID.name),
            EidolonEvolutionChoice("skilled", "stealth"),
        ))
        val restored = Json.decodeFromString(Character.serializer(), Json.encodeToString(Character.serializer(), actor))
        assertEquals(actor.companionState!!.eidolonEvolutions, restored.companionState!!.eidolonEvolutions)

        val result = computePortfolioSheets(listOf(owner(5), restored), rules).getValue(actor.id)
        assertEquals(40, result.sheet.movementSpeeds.getValue(com.grimlore.app.model.MovementMode.FLY))
        assertTrue(result.sheet.naturalAttacks.all { "+1d6 fire damage" in it.notes })
        assertTrue(result.progression!!.specialAbilities.any { it == "Gills" })
    }

    @Test
    fun `advanced prerequisites and weapon training are mechanically enforced`() {
        val actor = eidolon(EidolonBaseForm.BIPED, listOf(
            EidolonEvolutionChoice("flight", "magic"),
            EidolonEvolutionChoice("wing_buffet"),
            EidolonEvolutionChoice("damage_reduction", "good"),
            EidolonEvolutionChoice("weapon_training", extraPoints = 2),
        )).copy(alignment = Alignment.LAWFUL_EVIL)
        val result = computePortfolioSheets(listOf(owner(12), actor), rules).getValue(actor.id)

        assertTrue(result.progression!!.evolutionViolations.any { "winged flight" in it })
        assertTrue(WeaponProficiency.SIMPLE in result.sheet.weaponProficiencyCategories)
        assertTrue(WeaponProficiency.MARTIAL in result.sheet.weaponProficiencyCategories)
        assertEquals(5, result.sheet.damageReductions.single().amount)
        assertEquals("good", result.sheet.damageReductions.single().bypass)
    }

    @Test
    fun `huge poison and pull selections validate their exact APG gates`() {
        val actor = eidolon(EidolonBaseForm.BIPED, listOf(
            EidolonEvolutionChoice("large", extraPoints = 6),
            EidolonEvolutionChoice("poison", "eidolon_evolution_claws_1"),
            EidolonEvolutionChoice("pull", "eidolon_evolution_claws_1"),
        ))
        val violations = computePortfolioSheets(listOf(owner(12), actor), rules)
            .getValue(actor.id).progression!!.evolutionViolations

        assertTrue(violations.any { "summoner level 13" in it })
        assertTrue(violations.any { "bite or sting" in it })

        val shortReach = eidolon(EidolonBaseForm.QUADRUPED, listOf(
            EidolonEvolutionChoice("pull", "eidolon_base_quadruped_bite"),
        ))
        val shortReachViolations = computePortfolioSheets(listOf(owner(12), shortReach), rules)
            .getValue(shortReach.id).progression!!.evolutionViolations
        assertTrue(shortReachViolations.any { "10 feet of reach" in it })
    }
}

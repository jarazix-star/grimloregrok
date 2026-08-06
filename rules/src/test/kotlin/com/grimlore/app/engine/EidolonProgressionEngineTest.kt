package com.grimlore.app.engine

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
import com.grimlore.app.model.EidolonFeatChoice
import com.grimlore.app.model.EquipmentEntry
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class EidolonProgressionEngineTest {
    private val rules = defaultRulesDatabase()

    private fun owner(level: Int) = Character(
        id = "summoner",
        name = "Summoner",
        alignment = Alignment.NEUTRAL_GOOD,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
        levels = (1..level).map { CharacterLevel(it, "summoner") },
        portfolioId = "eidolon-progression",
    )

    private fun eidolon(state: CompanionState = CompanionState("summoner")) = Character(
        id = "eidolon",
        name = "Eidolon",
        alignment = Alignment.NEUTRAL_GOOD,
        raceId = "human",
        baseAbilityScores = eidolonStartingAbilityScores(EidolonBaseForm.BIPED),
        levels = emptyList(),
        portfolioId = "eidolon-progression",
        actorRole = ActorRole.EIDOLON,
        companionState = state.copy(eidolonBaseForm = EidolonBaseForm.BIPED),
    )

    private fun result(level: Int, actor: Character = eidolon()) =
        computePortfolioSheets(listOf(owner(level), actor), rules).getValue(actor.id)

    @Test
    fun `APG skill feat ability and special progressions use exact thresholds`() {
        val first = result(1).progression!!
        assertEquals(1, first.hitDice)
        assertEquals(4, first.skillRanksAvailable)
        assertEquals(1, first.featSlots)
        assertEquals(60, first.darkvisionRangeFeet)
        assertTrue(first.hasLink)
        assertTrue(first.hasShareSpells)
        assertFalse(first.hasEvasion)

        assertTrue(result(2).progression!!.hasEvasion)
        assertEquals(listOf(5), result(5).progression!!.abilityIncreaseLevels)
        assertTrue(result(6).progression!!.hasDevotion)
        assertTrue(result(9).progression!!.hasMultiattack)
        assertFalse(result(13).progression!!.hasImprovedEvasion)
        assertTrue(result(14).progression!!.hasImprovedEvasion)
        assertEquals(listOf(5, 10, 15), result(20).progression!!.abilityIncreaseLevels)
        assertEquals(8, result(20).progression!!.featSlots)
        assertEquals(60, result(20).progression!!.skillRanksAvailable)
        assertEquals(15, result(20).sheet.characterLevel)
    }

    @Test
    fun `selected Intelligence increases recalculate the APG rank budget`() {
        val actor = eidolon(CompanionState(
            ownerActorId = "summoner",
            eidolonAbilityIncreases = mapOf(5 to Ability.INT),
        ))
        val result = result(5, actor)
        assertEquals(8, result.sheet.abilityScores[Ability.INT])
        assertEquals(20, result.progression!!.skillRanksAvailable)
    }

    @Test
    fun `eidolon ranks additional class skills and feat mechanics feed the sheet`() {
        val actor = eidolon(CompanionState(
            ownerActorId = "summoner",
            eidolonAdditionalClassSkillIds = setOf("acrobatics", "climb", "fly", "intimidate"),
            eidolonSkillRanks = mapOf("acrobatics" to 7, "perception" to 7),
            eidolonFeatChoices = listOf(
                EidolonFeatChoice(1, "weapon_focus", "natural_attack_kind:CLAW"),
                EidolonFeatChoice(3, "skill_focus", "feat_skill_perception"),
            ),
        ))
        val result = result(9, actor)

        assertEquals(7, result.sheet.skills.getValue("acrobatics").ranks)
        assertTrue(result.sheet.skills.getValue("acrobatics").isClassSkill)
        assertEquals(7, result.sheet.skills.getValue("perception").ranks)
        assertEquals(3, result.sheet.skills.getValue("perception").total -
            result(9, eidolon(actor.companionState!!.copy(eidolonFeatChoices = emptyList())))
                .sheet.skills.getValue("perception").total)
        assertTrue("weapon_focus" in result.sheet.feats)
        assertEquals(7, result.sheet.characterLevel)
        assertEquals(4, result.progression!!.featSlots)
        assertEquals(28, result.progression!!.skillRanksAvailable)
        assertEquals(1, result.sheet.naturalAttacks.first().attackBonus -
            result(9, eidolon(actor.companionState!!.copy(eidolonFeatChoices = emptyList())))
                .sheet.naturalAttacks.first().attackBonus)
    }

    @Test
    fun `Multiattack applies its APG fallback when the eidolon has fewer than three attacks`() {
        val attacks = result(9).sheet.naturalAttacks
        assertEquals(2, attacks.first().count)
        assertTrue(attacks.any { it.name.contains("Multiattack") && it.attackBonus == attacks.first().attackBonus - 5 })
    }

    @Test
    fun `invalid eidolon allocations are reported and persisted`() {
        val actor = eidolon(CompanionState(
            ownerActorId = "summoner",
            eidolonAdditionalClassSkillIds = setOf("acrobatics", "climb", "diplomacy", "heal", "intimidate"),
            eidolonSkillRanks = mapOf("perception" to 9),
            eidolonFeatChoices = listOf(EidolonFeatChoice(9, "toughness")),
            eidolonAbilityIncreases = mapOf(10 to Ability.CON),
        ))
        val restored = Json.decodeFromString(Character.serializer(), Json.encodeToString(Character.serializer(), actor))
        assertEquals(actor.companionState, restored.companionState)

        val violations = result(1, restored).progression!!.buildViolations
        assertTrue(violations.any { "only four" in it })
        assertTrue(violations.any { "exceed" in it })
        assertTrue(violations.any { "HD cap" in it })
        assertTrue(violations.any { "feat slot" in it })
        assertTrue(violations.any { "not currently available" in it })
    }

    @Test
    fun `Link validates magic item slots across Summoner and eidolon`() {
        val linkedOwner = owner(1).copy(equipment = listOf(
            EquipmentEntry(magicItemId = "ring_of_protection", equipped = true),
            EquipmentEntry(magicItemId = "ring_of_protection", equipped = true),
        ))
        val actor = eidolon().copy(equipment = listOf(
            EquipmentEntry(magicItemId = "ring_of_protection", equipped = true),
        ))
        val violations = computePortfolioSheets(listOf(linkedOwner, actor), rules)
            .getValue(actor.id).progression!!.buildViolations
        assertTrue(violations.any { "Link shares the ring" in it && "3 equipped" in it })
    }
}

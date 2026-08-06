package com.grimlore.app.engine

import com.grimlore.app.content.UnchainedClasses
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
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Classic/Unchained summoner L3 formulas: SM uses, bond senses, maker's call, evolution pool,
 * and portfolio eidolon level for both class ids.
 */
class SummonerEngineTest {

    private fun classic(level: Int, cha: Int = 16) = Character(
        id = "summoner",
        name = "Summoner",
        alignment = Alignment.NEUTRAL_GOOD,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            Ability.entries.associateWith { if (it == Ability.CHA) cha else 10 },
        ),
        levels = (1..level).map { CharacterLevel(it, "summoner") },
        portfolioId = "summoner-test",
    )

    private fun unchained(level: Int, cha: Int = 16) = Character(
        id = "u-summoner",
        name = "Unchained Summoner",
        alignment = Alignment.NEUTRAL_GOOD,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            Ability.entries.associateWith { if (it == Ability.CHA) cha else 10 },
        ),
        levels = (1..level).map { CharacterLevel(it, UnchainedClasses.SUMMONER_ID) },
        portfolioId = "u-summoner-test",
    )

    private fun withArchetype(character: Character, archetypeId: String): Character = character.copy(
        levels = character.levels.mapIndexed { index, level ->
            if (index == 0) level.copy(archetypeIds = setOf(archetypeId)) else level
        },
    )

    private fun eidolonFor(owner: Character) = Character(
        id = "${owner.id}-eidolon",
        name = "Eidolon",
        alignment = Alignment.NEUTRAL_GOOD,
        raceId = "human",
        baseAbilityScores = eidolonStartingAbilityScores(EidolonBaseForm.BIPED),
        levels = emptyList(),
        portfolioId = owner.portfolioId,
        actorRole = ActorRole.EIDOLON,
        companionState = CompanionState(
            ownerActorId = owner.id,
            eidolonBaseForm = EidolonBaseForm.BIPED,
        ),
    )

    @Test
    fun `summon monster uses and roman power scale correctly`() {
        assertEquals(6, SummonerEngine.summonMonsterUsesPerDay(3)) // 3+3
        assertEquals(1, SummonerEngine.summonMonsterUsesPerDay(-5))
        assertEquals("I", SummonerEngine.summonMonsterRoman(1))
        assertEquals("I", SummonerEngine.summonMonsterRoman(2))
        assertEquals("II", SummonerEngine.summonMonsterRoman(3))
        assertEquals("V", SummonerEngine.summonMonsterRoman(9))
        assertEquals("IX", SummonerEngine.summonMonsterRoman(17))
        assertEquals("IX", SummonerEngine.summonMonsterRoman(20))
    }

    @Test
    fun `bond senses makers call merge and twin thresholds`() {
        assertEquals(0, SummonerEngine.bondSensesRoundsPerDay(1))
        assertEquals(5, SummonerEngine.bondSensesRoundsPerDay(5))
        assertEquals(0, SummonerEngine.makersCallUsesPerDay(5))
        assertEquals(1, SummonerEngine.makersCallUsesPerDay(6))
        assertEquals(2, SummonerEngine.makersCallUsesPerDay(10))
        assertEquals(3, SummonerEngine.makersCallUsesPerDay(14))
        assertEquals(4, SummonerEngine.makersCallUsesPerDay(18))
        assertEquals(0, SummonerEngine.mergeFormsRoundsPerDay(15))
        assertEquals(16, SummonerEngine.mergeFormsRoundsPerDay(16))
        assertEquals(0, SummonerEngine.twinEidolonMinutesPerDay(19))
        assertEquals(20, SummonerEngine.twinEidolonMinutesPerDay(20))
    }

    @Test
    fun `evolution pool matches APG table`() {
        assertEquals(3, SummonerEngine.evolutionPool(1))
        assertEquals(4, SummonerEngine.evolutionPool(2))
        assertEquals(7, SummonerEngine.evolutionPool(4))
        assertEquals(14, SummonerEngine.evolutionPool(10))
        assertEquals(26, SummonerEngine.evolutionPool(20))
    }

    @Test
    fun `classic sheet surfaces pools and actions`() {
        val rules = defaultRulesDatabase()
        val character = classic(6, cha = 16) // +3 Cha
        val sheet = computeCharacterSheet(character, rules)
        assertEquals(6, sheet.summonerSummonMonsterUsesPerDay)
        assertEquals("III", sheet.summonerSummonMonsterPower) // level 6 → III? 1+(6-1)/2 = 3 → III
        assertEquals(6, sheet.summonerBondSensesRoundsPerDay)
        assertEquals(1, sheet.summonerMakersCallUsesPerDay)
        assertEquals(9, sheet.summonerEvolutionPool)
        val ids = sheet.classOptionActions.map { it.id }.toSet()
        assertTrue(ids.contains("summoner_summon_monster") || ids.any { "summon" in it })
        assertTrue(ids.contains("summoner_makers_call") || ids.any { "makers" in it })
        assertTrue(ids.contains("summoner_eidolon") || ids.any { "eidolon" in it.lowercase() })
    }

    @Test
    fun `resource pools include classic and unchained ids without collision`() {
        val classicPools = SummonerEngine.resourcePools(
            classic(6),
            features = setOf(
                SummonerEngine.FEATURE_SUMMON_MONSTER,
                SummonerEngine.FEATURE_BOND_SENSES,
                SummonerEngine.FEATURE_MAKERS_CALL,
            ),
            chaMod = 3,
        ).map { it.id }.toSet()
        assertTrue("summoner_summon_monster" in classicPools)
        assertTrue("summoner_bond_senses" in classicPools)
        assertTrue("summoner_makers_call" in classicPools)

        val uPools = SummonerEngine.resourcePools(
            unchained(6),
            features = setOf(
                SummonerEngine.U_FEATURE_SUMMON,
                SummonerEngine.U_FEATURE_BOND,
                SummonerEngine.U_FEATURE_MAKERS,
            ),
            chaMod = 3,
        ).map { it.id }.toSet()
        assertTrue("summoner_unchained_summon_monster" in uPools)
        assertTrue("summoner_unchained_makers_call" in uPools)
    }

    @Test
    fun `portfolio eidolon level works for unchained summoner`() {
        val rules = defaultRulesDatabase()
        val owner = unchained(5)
        val eidolon = eidolonFor(owner)
        val sheet = computePortfolioSheets(listOf(owner, eidolon), rules).getValue(eidolon.id)
        assertEquals(5, sheet.progression!!.effectiveLevel)
        assertEquals(SummonerEngine.evolutionPool(5), sheet.progression!!.evolutionPool)
    }

    @Test
    fun `shield ally bonuses`() {
        assertEquals(0, SummonerEngine.shieldAllySummonerBonus(emptySet()))
        assertEquals(2, SummonerEngine.shieldAllySummonerBonus(setOf(SummonerEngine.FEATURE_SHIELD_ALLY)))
        assertEquals(4, SummonerEngine.shieldAllySummonerBonus(setOf(SummonerEngine.FEATURE_GREATER_SHIELD)))
        assertEquals(0, SummonerEngine.aspectMaxPoints(emptySet()))
        assertEquals(2, SummonerEngine.aspectMaxPoints(setOf(SummonerEngine.FEATURE_ASPECT)))
        assertEquals(6, SummonerEngine.aspectMaxPoints(setOf(SummonerEngine.FEATURE_GREATER_ASPECT)))
    }

    @Test
    fun `counter summoner suppresses only replaced standard abilities`() {
        val rules = defaultRulesDatabase()
        val character = withArchetype(classic(20), "summoner_counter_summoner")
        val sheet = computeCharacterSheet(character, rules)
        val actionIds = sheet.classOptionActions.map { it.id }.toSet()
        val poolIds = SummonerEngine.resourcePools(character, sheet.classFeatures.toSet(), chaMod = 3)
            .map { it.id }.toSet()

        assertEquals(0, sheet.summonerSummonMonsterUsesPerDay)
        assertEquals("", sheet.summonerSummonMonsterPower)
        assertEquals(0, sheet.summonerBondSensesRoundsPerDay)
        assertEquals(26, sheet.summonerEvolutionPool)
        assertFalse(SummonerEngine.FEATURE_SUMMON_MONSTER in actionIds)
        assertFalse(SummonerEngine.FEATURE_BOND_SENSES in actionIds)
        assertFalse(SummonerEngine.FEATURE_ASPECT in actionIds)
        assertFalse(SummonerEngine.FEATURE_GREATER_ASPECT in actionIds)
        assertFalse("summoner_summon_monster" in poolIds)
        assertFalse("summoner_bond_senses" in poolIds)
        assertTrue(SummonerEngine.FEATURE_EIDOLON in actionIds)
        val eidolon = eidolonFor(character)
        assertEquals(20, computePortfolioSheets(listOf(character, eidolon), rules).getValue(eidolon.id).progression!!.effectiveLevel)
    }

    @Test
    fun `master summoner does not retain standard eidolon or summon monster`() {
        val rules = defaultRulesDatabase()
        val character = withArchetype(classic(20), "summoner_master_summoner")
        val sheet = computeCharacterSheet(character, rules)
        val actionIds = sheet.classOptionActions.map { it.id }.toSet()
        val poolIds = SummonerEngine.resourcePools(character, sheet.classFeatures.toSet(), chaMod = 3)
            .map { it.id }.toSet()

        assertEquals(8, sheet.summonerSummonMonsterUsesPerDay)
        assertEquals("IX", sheet.summonerSummonMonsterPower)
        assertEquals(14, sheet.summonerEvolutionPool)
        assertFalse(SummonerEngine.FEATURE_EIDOLON in actionIds)
        assertFalse(SummonerEngine.FEATURE_SUMMON_MONSTER in actionIds)
        assertFalse("summoner_summon_monster" in poolIds)
        assertTrue(SummonerEngine.FEATURE_MASTER_SUMMONING in actionIds)
        assertTrue("summoner_master_summoning_mastery" in poolIds)
        val eidolon = eidolonFor(character)
        assertEquals(10, computePortfolioSheets(listOf(character, eidolon), rules).getValue(eidolon.id).progression!!.effectiveLevel)
    }

    @Test
    fun `synthesist suppresses standard eidolon and bond surfaces but retains summon monster`() {
        val rules = defaultRulesDatabase()
        val character = withArchetype(classic(20), "summoner_synthesist")
        val sheet = computeCharacterSheet(character, rules)
        val actionIds = sheet.classOptionActions.map { it.id }.toSet()

        assertEquals(26, sheet.summonerEvolutionPool)
        assertEquals(6, sheet.summonerSummonMonsterUsesPerDay)
        assertFalse(SummonerEngine.FEATURE_EIDOLON in actionIds)
        assertFalse(SummonerEngine.FEATURE_BOND_SENSES in actionIds)
        assertFalse(SummonerEngine.FEATURE_SHIELD_ALLY in actionIds)
        assertFalse(SummonerEngine.FEATURE_LIFE_LINK in actionIds)
        assertFalse(SummonerEngine.FEATURE_LIFE_BOND in actionIds)
        assertFalse(SummonerEngine.FEATURE_MERGE_FORMS in actionIds)
        assertTrue(SummonerEngine.FEATURE_SUMMON_MONSTER in actionIds)
        val eidolon = eidolonFor(character)
        assertEquals(0, computePortfolioSheets(listOf(character, eidolon), rules).getValue(eidolon.id).progression!!.effectiveLevel)
    }

    @Test
    fun `broodmaster retains the shared evolution budget without granting a standard eidolon actor`() {
        val rules = defaultRulesDatabase()
        val character = withArchetype(classic(20), "summoner_broodmaster")
        val sheet = computeCharacterSheet(character, rules)
        val eidolon = eidolonFor(character)

        assertEquals(26, sheet.summonerEvolutionPool)
        assertFalse(SummonerEngine.FEATURE_EIDOLON in sheet.classFeatures)
        assertEquals(0, computePortfolioSheets(listOf(character, eidolon), rules).getValue(eidolon.id).progression!!.effectiveLevel)
    }
}

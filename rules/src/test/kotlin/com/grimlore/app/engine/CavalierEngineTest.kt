package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.StatTarget
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Cavalier L3: challenge uses, banner scaling, tactician, order catalog, sheet wiring.
 * Source: Advanced Player's Guide cavalier class table.
 */
class CavalierEngineTest {

    private fun cavalier(
        level: Int,
        orderId: String? = "cavalier_order_dragon",
    ) = Character(
        id = "cav-test",
        name = "Cavalier",
        alignment = Alignment.LAWFUL_GOOD,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 14 }),
        levels = (1..level).map { lvl ->
            CharacterLevel(
                level = lvl,
                classId = "cavalier",
                selections = if (lvl == 1 && orderId != null) {
                    mapOf("cavalier_order_pick" to mapOf(orderId to 1))
                } else {
                    emptyMap()
                },
            )
        },
    )

    @Test
    fun `challenge uses match APG table`() {
        val expected = mapOf(
            1 to 1, 2 to 1, 3 to 1, 4 to 2, 5 to 2, 6 to 2, 7 to 3, 8 to 3, 9 to 3,
            10 to 4, 11 to 4, 12 to 4, 13 to 5, 14 to 5, 15 to 5, 16 to 6, 17 to 6,
            18 to 6, 19 to 7, 20 to 7,
        )
        expected.forEach { (level, uses) ->
            assertEquals("level $level", uses, CavalierEngine.challengeUsesPerDay(level))
        }
        assertEquals(20, CavalierEngine.challengeDamageBonus(20))
    }

    @Test
    fun `banner and tactician scale`() {
        assertEquals(0, CavalierEngine.bannerFearBonus(4))
        assertEquals(2, CavalierEngine.bannerFearBonus(5))
        assertEquals(3, CavalierEngine.bannerFearBonus(10))
        assertEquals(4, CavalierEngine.bannerFearBonus(15))
        assertEquals(5, CavalierEngine.bannerFearBonus(20))
        assertEquals(1, CavalierEngine.bannerChargeAttackBonus(5))
        assertEquals(4, CavalierEngine.bannerChargeAttackBonus(20))
        assertEquals(2, CavalierEngine.greaterBannerCharmBonus(14))

        assertEquals(1, CavalierEngine.tacticianUsesPerDay(1))
        assertEquals(2, CavalierEngine.tacticianUsesPerDay(5))
        assertEquals(3, CavalierEngine.tacticianUsesPerDay(10))
        assertEquals(5, CavalierEngine.tacticianUsesPerDay(20))
        assertEquals(3 + 5 / 2, CavalierEngine.tacticianDurationRounds(5))
    }

    @Test
    fun `expert trainer half level from 4th`() {
        assertEquals(0, CavalierEngine.expertTrainerBonus(3))
        assertEquals(2, CavalierEngine.expertTrainerBonus(4))
        assertEquals(10, CavalierEngine.expertTrainerBonus(20))
    }

    @Test
    fun `six APG orders registered with grant`() {
        val rules = defaultRulesDatabase()
        val orders = rules.selectableOptions.values.count { it.poolId == "cavalier_order" }
        assertEquals(6, orders)
        assertTrue(rules.selectableOptions.containsKey("cavalier_order_dragon"))
        val grants = rules.classes.getValue("cavalier").selectionGrantsByLevel[1].orEmpty()
        assertTrue(grants.any { it.selectionKey == "cavalier_order_pick" })
    }

    @Test
    fun `sheet surfaces challenge banner and order skills`() {
        val rules = defaultRulesDatabase()
        val character = cavalier(5, "cavalier_order_dragon")
        val sheet = computeCharacterSheet(character, rules)
        assertEquals("cavalier_order_dragon", sheet.cavalierOrderId)
        assertEquals(2, sheet.cavalierChallengeUsesPerDay)
        // Damage headline is 0 until the live challenge toggle is on.
        assertEquals(0, sheet.cavalierChallengeDamageBonus)
        assertEquals(
            5,
            computeCharacterSheet(character.copy(cavalierChallengeActive = true), rules)
                .cavalierChallengeDamageBonus,
        )
        assertEquals(2, sheet.cavalierBannerFearBonus)
        assertEquals(2, sheet.cavalierTacticianUsesPerDay)
        // Order of the Dragon: Perception and Survival as class skills
        assertTrue(sheet.skills.getValue("perception").isClassSkill)
        assertTrue(sheet.skills.getValue("survival").isClassSkill)
        val ids = sheet.classOptionActions.map { it.id }.toSet()
        assertTrue(ids.contains("cavalier_challenge"))
        assertTrue(ids.contains("cavalier_banner"))
        assertTrue(ids.contains("cavalier_mount"))
    }

    @Test
    fun `resolveModifiers apply banner fear and expert trainer`() {
        val character = cavalier(5)
        val features = setOf(
            CavalierEngine.FEATURE_BANNER,
            CavalierEngine.FEATURE_EXPERT_TRAINER,
        )
        val mods = CavalierEngine.resolveModifiers(character, features)
        assertTrue(
            mods.any {
                it.target == StatTarget.SAVE_WILL &&
                    it.amount == 2 &&
                    it.condition == ModifierCondition.AGAINST_FEAR
            },
        )
        assertTrue(
            mods.any {
                it.target == StatTarget.SKILL &&
                    it.skillId == "handle_animal" &&
                    it.amount == 2
            },
        )
    }

    @Test
    fun `challenge damage and ac penalty only while challenge toggle is active`() {
        val features = setOf(CavalierEngine.FEATURE_CHALLENGE)
        val off = CavalierEngine.resolveModifiers(cavalier(5), features)
        assertTrue(off.none { it.target == StatTarget.DAMAGE })
        assertTrue(off.none { it.target == StatTarget.ARMOR_CLASS && it.amount == -2 })

        val on = CavalierEngine.resolveModifiers(
            cavalier(5).copy(cavalierChallengeActive = true),
            features,
        )
        assertTrue(on.any { it.target == StatTarget.DAMAGE && it.amount == 5 })
        assertTrue(on.any { it.target == StatTarget.ARMOR_CLASS && it.amount == -2 })
    }

    @Test
    fun `resource pools challenge and tactician`() {
        val character = cavalier(10)
        val pools = CavalierEngine.resourcePools(
            character,
            setOf(CavalierEngine.FEATURE_CHALLENGE, CavalierEngine.FEATURE_TACTICIAN),
        ).associateBy { it.id }
        assertEquals(4, pools.getValue(CavalierEngine.CHALLENGE_POOL_ID).maximum)
        assertEquals(3, pools.getValue(CavalierEngine.TACTICIAN_POOL_ID).maximum)
    }

    @Test
    fun `order abilities unlock at 2 8 and 15 for dragon`() {
        val at1 = CavalierEngine.activeOrderAbilities(cavalier(1, "cavalier_order_dragon"))
        assertTrue(at1.isEmpty())
        val at2 = CavalierEngine.activeOrderAbilities(cavalier(2, "cavalier_order_dragon"))
        assertEquals(listOf("aid_allies"), at2.map { it.id })
        assertEquals(3, CavalierEngine.aidAlliesBonus(2))
        assertEquals(4, CavalierEngine.aidAlliesBonus(8))
        assertEquals(5, CavalierEngine.aidAlliesBonus(14))
        val at8 = CavalierEngine.activeOrderAbilities(cavalier(8, "cavalier_order_dragon"))
        assertEquals(listOf("aid_allies", "strategy"), at8.map { it.id })
        val at15 = CavalierEngine.activeOrderAbilities(cavalier(15, "cavalier_order_dragon"))
        assertEquals(listOf("aid_allies", "strategy", "act_as_one"), at15.map { it.id })
        val actions = CavalierEngine.classActions(
            cavalier(15, "cavalier_order_dragon"),
            features = emptySet(),
        )
        assertTrue(actions.any { it.id == "cavalier_order_dragon_act_as_one" })
    }

    @Test
    fun `challenge rider scales plus 1 per 4 levels`() {
        assertEquals(1, CavalierEngine.orderChallengeRiderBonus(1))
        assertEquals(1, CavalierEngine.orderChallengeRiderBonus(4))
        assertEquals(2, CavalierEngine.orderChallengeRiderBonus(5))
        assertEquals(3, CavalierEngine.orderChallengeRiderBonus(9))
        assertEquals(5, CavalierEngine.orderChallengeRiderBonus(17))
    }

    @Test
    fun `cockatrice grants dazzling display at 2nd and moment of triumph pool at 15th`() {
        val at2 = cavalier(2, "cavalier_order_cockatrice")
        assertEquals(listOf("dazzling_display"), CavalierEngine.grantedFeatIds(at2))
        val pools15 = CavalierEngine.resourcePools(
            cavalier(15, "cavalier_order_cockatrice"),
            emptySet(),
        )
        assertTrue(pools15.any { it.id == "cavalier_order_moment_of_triumph" && it.maximum == 1 })
    }

    @Test
    fun `shield resolute and star for the faith scale`() {
        assertEquals(1, CavalierEngine.resoluteConvertAmount(2))
        assertEquals(2, CavalierEngine.resoluteConvertAmount(6))
        assertEquals(3, CavalierEngine.resoluteConvertAmount(10))
        assertEquals(0, CavalierEngine.forTheFaithUsesPerDay(7))
        assertEquals(1, CavalierEngine.forTheFaithUsesPerDay(8))
        assertEquals(2, CavalierEngine.forTheFaithUsesPerDay(12))
        assertEquals(3, CavalierEngine.forTheFaithUsesPerDay(16))
    }

    @Test
    fun `sword by my honor applies chosen save`() {
        val character = Character(
            id = "sword",
            name = "Sword",
            alignment = Alignment.LAWFUL_GOOD,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(
                CharacterLevel(
                    1, "cavalier",
                    selections = mapOf(
                        "cavalier_order_pick" to mapOf("cavalier_order_sword" to 1),
                    ),
                ),
                CharacterLevel(
                    2, "cavalier",
                    selections = mapOf(
                        "cavalier_order_sword_honor_save_pick" to
                            mapOf("cavalier_order_sword_honor_fortitude" to 1),
                    ),
                ),
            ),
        )
        assertEquals(StatTarget.SAVE_FORTITUDE, CavalierEngine.byMyHonorSaveTarget(character))
        val mods = CavalierEngine.resolveModifiers(character, emptySet())
        assertTrue(
            mods.any {
                it.target == StatTarget.SAVE_FORTITUDE &&
                    it.amount == 2 &&
                    it.bonusType == BonusType.MORALE
            },
        )
        assertTrue(CavalierEngine.grantedFeatIds(cavalier(8, "cavalier_order_shield")).contains("stand_still"))
    }
}

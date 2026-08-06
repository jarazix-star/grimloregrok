package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.FeatType
import com.grimlore.app.model.MythicTierChoice
import com.grimlore.app.model.Prerequisite
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MythicFeatMechanicsTest {
    private val rules = defaultRulesDatabase()

    private fun character(
        feats: List<FeatChoice> = emptyList(),
        mythicFeatId: String? = null,
        mythicOptionId: String? = null,
    ) = Character(
        id = "mythic-feat-validation",
        name = "Mythic Feat Validation",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 14 }),
        levels = listOf(CharacterLevel(1, "fighter", featChoices = feats)),
        mythicTiers = listOf(
            MythicTierChoice(
                tier = 1,
                pathId = "champion",
                mythicFeatChoice = mythicFeatId,
                mythicFeatOptionId = mythicOptionId,
            ),
        ),
    )

    @Test
    fun `core mythic requires text becomes an executable feat prerequisite`() {
        val feat = rules.feats.getValue("mythic_improved_initiative")

        assertTrue(feat.prerequisites.contains(Prerequisite.HasFeat("improved_initiative")))
        val invalid = character(mythicFeatId = feat.id)
        assertTrue(computeMythicFeatPrerequisiteViolations(invalid, rules).single()
            .unmetPrerequisites.contains(Prerequisite.HasFeat("improved_initiative")))

        val valid = character(
            feats = listOf(FeatChoice(FeatSlotType.REGULAR, "improved_initiative")),
            mythicFeatId = feat.id,
        )
        assertTrue(computeMythicFeatPrerequisiteViolations(valid, rules).isEmpty())
    }

    @Test
    fun `recovered mythic feat links are valid and preserve alternative requirements`() {
        val allFeatIds = rules.feats.keys
        val linked = rules.feats.values.flatMap { feat ->
            feat.prerequisites.flatMap { prerequisite ->
                when (prerequisite) {
                    is Prerequisite.HasFeat -> listOf(prerequisite.featId)
                    is Prerequisite.AnyOf -> prerequisite.options.mapNotNull { (it as? Prerequisite.HasFeat)?.featId }
                    else -> emptyList()
                }
            }
        }
        assertTrue(linked.all { it in allFeatIds })
        val mythicFeats = rules.feats.values.filter { FeatType.MYTHIC in it.types }
        val structuredMythic = mythicFeats.count { it.prerequisites.isNotEmpty() }
        println("MYTHIC_FEAT_PREREQUISITE_COVERAGE=$structuredMythic/${mythicFeats.size}")
        assertTrue("expected broad mythic prerequisite coverage, got $structuredMythic", structuredMythic >= 100)

        val markedForGlory = rules.feats.getValue("mythic_marked_for_glory")
        val alternatives = markedForGlory.prerequisites.filterIsInstance<Prerequisite.AnyOf>()
            .flatMap { it.options }
            .filterIsInstance<Prerequisite.HasFeat>()
            .map { it.featId }
            .toSet()
        assertTrue(setOf("great_fortitude", "iron_will", "lightning_reflexes").all { it in alternatives })
        assertTrue(rules.feats.getValue("mythic_drink_is_life").prerequisites.containsAll(listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 19),
            Prerequisite.HasMythicTier(3),
        )))
        assertTrue(rules.feats.getValue("mythic_lucky_surge").prerequisites.containsAll(listOf(
            Prerequisite.HasFeat("mythic_potent_surge"),
            Prerequisite.HasMythicTier(3),
        )))
    }

    @Test
    fun `spell focus choices enforce pool and same school chains`() {
        val evocation = "spell_school_evocation"
        val illusion = "spell_school_illusion"
        val missingOrdinarySchool = character(
            feats = listOf(
                FeatChoice(FeatSlotType.REGULAR, "spell_focus", evocation),
                FeatChoice(FeatSlotType.BONUS, "greater_spell_focus", illusion),
            ),
        )
        assertTrue(computeFeatPrerequisiteViolations(missingOrdinarySchool, rules).single().detail
            ?.contains("already chosen", ignoreCase = true) == true)

        val missingMythicOption = character(
            feats = listOf(FeatChoice(FeatSlotType.REGULAR, "spell_focus", evocation)),
            mythicFeatId = "mythic_spell_focus",
        )
        assertTrue(computeMythicFeatPrerequisiteViolations(missingMythicOption, rules).single().detail
            ?.contains("Select an option") == true)

        val mismatchedMythicSchool = missingMythicOption.copy(
            mythicTiers = listOf(
                MythicTierChoice(
                    tier = 1,
                    pathId = "champion",
                    mythicFeatChoice = "mythic_spell_focus",
                    mythicFeatOptionId = illusion,
                ),
            ),
        )
        assertTrue(computeMythicFeatPrerequisiteViolations(mismatchedMythicSchool, rules).single().detail
            ?.contains("already chosen", ignoreCase = true) == true)

        val legal = missingMythicOption.copy(
            mythicTiers = listOf(
                MythicTierChoice(
                    tier = 1,
                    pathId = "champion",
                    mythicFeatChoice = "mythic_spell_focus",
                    mythicFeatOptionId = evocation,
                ),
            ),
        )
        assertEquals(emptyList<FeatPrerequisiteViolation>(), computeMythicFeatPrerequisiteViolations(legal, rules))
    }

    @Test
    fun `core and mythic feat sheet bonuses are operational`() {
        val tiers = (1..4).map { tier ->
            MythicTierChoice(
                tier = tier,
                pathId = "champion",
                mythicFeatChoice = when (tier) {
                    1 -> "mythic_improved_initiative"
                    3 -> "mythic_toughness"
                    else -> null
                },
            )
        }
        val hero = character(
            feats = listOf(
                FeatChoice(FeatSlotType.REGULAR, "improved_initiative"),
                FeatChoice(FeatSlotType.BONUS, "toughness"),
            ),
        ).copy(mythicTiers = tiers)
        val mundane = hero.copy(mythicTiers = emptyList())

        val mundaneSheet = computeCharacterSheet(mundane, rules)
        val mythicSheet = computeCharacterSheet(hero, rules)
        // Tier 4 adds +4 from Amazing Initiative and +4 from Improved Initiative (Mythic).
        assertEquals(8, mythicSheet.initiative - mundaneSheet.initiative)
        // Mythic path HP is separate; compare only the additional doubled Toughness contribution.
        assertEquals(
            computeMythicBonusHitPoints(hero, rules) + 3,
            mythicSheet.hitPoints - mundaneSheet.hitPoints,
        )
    }

    @Test
    fun `skill focus selection scales and mythic selection follows the same skill`() {
        val skillOption = "feat_skill_perception"
        val levels = (1..10).map { level ->
            CharacterLevel(
                level = level,
                classId = "fighter",
                featChoices = if (level == 1) {
                    listOf(FeatChoice(FeatSlotType.REGULAR, "skill_focus", skillOption))
                } else emptyList(),
                skillRanks = mapOf("perception" to 1),
            )
        }
        val hero = character().copy(
            levels = levels,
            mythicTiers = listOf(
                MythicTierChoice(
                    tier = 1,
                    pathId = "champion",
                    mythicFeatChoice = "mythic_skill_focus",
                    mythicFeatOptionId = skillOption,
                ),
            ),
        )
        val withoutFocus = hero.copy(
            levels = levels.map { it.copy(featChoices = emptyList()) },
            mythicTiers = emptyList(),
        )

        assertEquals(
            6,
            computeCharacterSheet(hero, rules).skills.getValue("perception").total -
                computeCharacterSheet(withoutFocus, rules).skills.getValue("perception").total,
        )
        assertTrue(computeMythicFeatPrerequisiteViolations(hero, rules).isEmpty())
        val mismatch = hero.copy(
            mythicTiers = listOf(
                MythicTierChoice(
                    tier = 1,
                    pathId = "champion",
                    mythicFeatChoice = "mythic_skill_focus",
                    mythicFeatOptionId = "feat_skill_stealth",
                ),
            ),
        )
        assertTrue(computeMythicFeatPrerequisiteViolations(mismatch, rules).single().detail
            ?.contains("already chosen", ignoreCase = true) == true)
    }
}

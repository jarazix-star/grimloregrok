package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.GODLING_NEUTRAL_PATH_ID
import com.grimlore.app.model.GodlingAncestorType
import com.grimlore.app.model.GodlingBloodlineStrength
import com.grimlore.app.model.GodlingDeityTemplate
import com.grimlore.app.model.GodlingProfile
import com.grimlore.app.model.MythicTierChoice
import com.grimlore.app.model.SurgeDie
import com.grimlore.app.model.EnergyType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GodlingRulesTest {
    @Test
    fun `catalog mirrors all Hero Lab powers and campaign flaws`() {
        assertEquals(61, GodlingRules.catalog.godlyPowers.size)
        assertEquals(102, GodlingRules.catalog.fatalFlaws.size)
        assertTrue(GodlingRules.fatalFlawsById.getValue("xCFF101").name.contains("Paranoia"))
        assertEquals("Misjudging Intentions", GodlingRules.fatalFlawsById.getValue("xCFF102").name)
    }

    @Test
    fun `demigod progression and CR 26 mythic pool are independent from tier`() {
        val character = baseCharacter(
            level = 10,
            profile = GodlingProfile(
                bloodlineStrength = GodlingBloodlineStrength.DEMIGOD,
                ancestorType = GodlingAncestorType.MAJOR_GOD,
                selectedGodlyPowerIds = listOf("mCdxS1Str", "mCdxWings"),
                selectedFatalFlawIds = listOf("xCFF001", "xCFF002", "xCFF003"),
            ),
            mythicTiers = (1..4).map { tier ->
                MythicTierChoice(
                    tier = tier,
                    pathId = GODLING_NEUTRAL_PATH_ID,
                    pathAbilityChoice = if (tier <= 2) "ability-$tier" else null,
                    mythicFeatChoice = if (tier == 1) "mythic_test" else null,
                )
            },
        )

        val summary = GodlingRules.evaluate(character)!!
        assertEquals(30, summary.fatalFlawDc)
        assertEquals(3, summary.fatalFlawsEarned)
        assertEquals(2, summary.godlyPowerSlots)
        assertEquals(9, summary.mythicPowerPoints) // 2*2 powers + 2*2 abilities + 1 feat
        assertEquals(SurgeDie.D8, summary.surgeDie)
    }

    @Test
    fun `champion template and reliable godly powers modify the calculated sheet`() {
        val character = baseCharacter(
            level = 10,
            profile = GodlingProfile(
                bloodlineStrength = GodlingBloodlineStrength.DEMIGOD,
                ancestorType = GodlingAncestorType.DRAGON,
                selectedGodlyPowerIds = listOf("mCdxS1Str", "mCdxNatArm", "mCdxRstFir", "mCdxRst2"),
                deityTemplate = GodlingDeityTemplate.GODS_CHAMPION,
            ),
        )
        val sheet = computeCharacterSheet(character, defaultRulesDatabase())

        assertEquals(18, sheet.abilityScores[Ability.STR]) // +4 Stats 1, +4 Champion
        assertEquals(14, sheet.abilityScores[Ability.DEX]) // +4 Champion
        assertEquals(5, sheet.armorClass.normal - sheet.armorClass.touch) // +3 natural power, +2 template
        assertEquals(15, sheet.energyResistances.getValue(EnergyType.FIRE))
        assertEquals(10, sheet.damageReductions.first { it.bypass == "epic" }.amount)
        assertEquals(4, GodlingRules.evaluate(character)!!.godlyPowerSlots) // two normal + Champion two
        assertTrue(sheet.skills.getValue("perception").isClassSkill)
    }

    private fun baseCharacter(
        level: Int,
        profile: GodlingProfile,
        mythicTiers: List<MythicTierChoice> = emptyList(),
    ) = Character(
        id = "godling-test",
        name = "Godling Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
        levels = (1..level).map { CharacterLevel(it, "fighter") },
        fractionalBaseBonuses = true,
        mythicTiers = mythicTiers,
        godlingProfile = profile,
    )
}

package com.grimlore.app.content

import com.grimlore.app.engine.computeCharacterSheet
import com.grimlore.app.engine.computeTrackedResourceDefinitions
import com.grimlore.app.engine.finesseTrainingDamageBonus
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ActiveEffectEntry
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.BabProgression
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class UnchainedClassesTest {
    private val rules = defaultRulesDatabase()

    private fun scores(str: Int = 10, dex: Int = 10, con: Int = 14, int: Int = 10, wis: Int = 14, cha: Int = 12) =
        AbilityScores(
            mapOf(
                Ability.STR to str,
                Ability.DEX to dex,
                Ability.CON to con,
                Ability.INT to int,
                Ability.WIS to wis,
                Ability.CHA to cha,
            ),
        )

    private fun leveled(classId: String, levels: Int, abilities: AbilityScores = scores()) = Character(
        id = "uc-test",
        name = "Unchained",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = abilities,
        levels = (1..levels).map { CharacterLevel(it, classId) },
    )

    @Test
    fun `all four unchained classes are registered as separate ids`() {
        assertEquals("Barbarian (Unchained)", rules.classes.getValue(UnchainedClasses.BARBARIAN_ID).name)
        assertEquals("Monk (Unchained)", rules.classes.getValue(UnchainedClasses.MONK_ID).name)
        assertEquals("Rogue (Unchained)", rules.classes.getValue(UnchainedClasses.ROGUE_ID).name)
        assertEquals("Summoner (Unchained)", rules.classes.getValue(UnchainedClasses.SUMMONER_ID).name)
        // Distinct from core classes
        assertTrue(rules.classes.containsKey("barbarian"))
        assertTrue(rules.classes.containsKey("monk"))
        assertTrue(rules.classes.containsKey("rogue"))
        assertTrue(rules.classes.containsKey("summoner"))
    }

    @Test
    fun `unchained barbarian has d12 full bab and static rage mechanics`() {
        val cls = rules.classes.getValue(UnchainedClasses.BARBARIAN_ID)
        assertEquals(12, cls.hitDie)
        assertEquals(BabProgression.FULL, cls.babProgression)
        assertEquals(SaveQuality.GOOD, cls.saveProgression[SavingThrow.FORTITUDE])
        assertTrue(rules.classFeatures.containsKey("barbarian_unchained_rage"))
        assertTrue(rules.classFeatures.containsKey("barbarian_unchained_danger_sense_1"))
        assertTrue(rules.effects.containsKey(UnchainedClasses.RAGE_EFFECT_ID))

        val character = leveled(UnchainedClasses.BARBARIAN_ID, 1, scores(con = 14))
        val sheet = computeCharacterSheet(character, rules)
        assertTrue("barbarian_unchained_rage" in sheet.classFeatures)
        assertTrue("barbarian_unchained_fast_movement" in sheet.classFeatures)
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        val rage = pools.single { it.id == "barbarian_unchained_rage" }
        // 4 + Con(+2) = 6 at 1st
        assertEquals(6, rage.maximum)
    }

    @Test
    fun `unchained rage applies static bonuses not strength constitution`() {
        val character = leveled(UnchainedClasses.BARBARIAN_ID, 11, scores(str = 16, con = 14)).copy(
            activeEffects = listOf(
                ActiveEffectEntry(id = "rage-uc", effectId = UnchainedClasses.RAGE_EFFECT_ID, active = true),
            ),
        )
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.rageActive)
        // Greater rage at 11th: +3 attack/damage/Will, no Str/Con from unchained rage
        assertEquals(16, sheet.abilityScores[Ability.STR])
        assertEquals(14, sheet.abilityScores[Ability.CON])
        assertTrue("greater rage", "barbarian_unchained_greater_rage" in sheet.classFeatures)
        assertTrue(sheet.activeEffectAttackBonus >= 3)
    }

    @Test
    fun `unchained barbarian DR and danger sense scale`() {
        val character = leveled(UnchainedClasses.BARBARIAN_ID, 19)
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.any { it == "barbarian_unchained_damage_reduction_5" })
        assertTrue(sheet.classFeatures.any { it == "barbarian_unchained_danger_sense_6" })
        assertTrue(sheet.damageReductions.any { it.amount >= 5 && it.bypass == "-" })
    }

    @Test
    fun `unchained monk is full bab d10 with ki at 3rd`() {
        val cls = rules.classes.getValue(UnchainedClasses.MONK_ID)
        assertEquals(10, cls.hitDie)
        assertEquals(BabProgression.FULL, cls.babProgression)
        assertEquals(SaveQuality.POOR, cls.saveProgression[SavingThrow.WILL])
        assertEquals(SaveQuality.GOOD, cls.saveProgression[SavingThrow.FORTITUDE])

        val at2 = leveled(UnchainedClasses.MONK_ID, 2, scores(wis = 16))
        val sheet2 = computeCharacterSheet(at2, rules)
        assertEquals(0, sheet2.monkKiPool)

        val at3 = leveled(UnchainedClasses.MONK_ID, 3, scores(wis = 16))
        val sheet3 = computeCharacterSheet(at3, rules)
        // 3/2 + 3 = 1+3 = 4
        assertEquals(4, sheet3.monkKiPool)
        val pools = computeTrackedResourceDefinitions(at3, sheet3, rules)
        assertTrue(pools.any { it.id == "monk_ki" && it.maximum == 4 })
    }

    @Test
    fun `unchained monk grants ki powers style strikes and perfect self`() {
        val character = leveled(UnchainedClasses.MONK_ID, 20, scores(wis = 18))
        val sheet = computeCharacterSheet(character, rules)
        assertTrue("monk_unchained_perfect_self" in sheet.classFeatures)
        assertTrue("monk_unchained_flawless_mind" in sheet.classFeatures)
        assertTrue(sheet.damageReductions.any { it.amount == 10 && it.bypass == "chaotic" })
        assertTrue(rules.selectableOptions.values.any { it.poolId == UnchainedClasses.KI_POWER_POOL })
        assertTrue(rules.selectableOptions.values.any { it.poolId == UnchainedClasses.STYLE_STRIKE_POOL })
        // AC bonus progressive +5 at 20 + Wis +4
        assertTrue("AC includes monk bonus", sheet.armorClass.normal >= 10 + 4 + 5)
    }

    @Test
    fun `unchained rogue has finesse training debilitating injury and edge`() {
        assertTrue(rules.classFeatures.containsKey("rogue_unchained_finesse_training"))
        assertTrue(rules.classFeatures.containsKey("rogue_unchained_debilitating_injury"))
        assertTrue(rules.classFeatures.containsKey("rogue_unchained_rogues_edge"))
        assertTrue(rules.effects.containsKey("rogue_unchained_debilitate_bewildered"))

        val character = leveled(UnchainedClasses.ROGUE_ID, 5, scores(dex = 18)).copy(
            levels = listOf(
                CharacterLevel(1, UnchainedClasses.ROGUE_ID),
                CharacterLevel(2, UnchainedClasses.ROGUE_ID),
                CharacterLevel(
                    3, UnchainedClasses.ROGUE_ID,
                    selections = mapOf(
                        UnchainedClasses.FINESSE_WEAPON_SELECTION to mapOf("rogue_unchained_finesse_rapier" to 1),
                    ),
                ),
                CharacterLevel(4, UnchainedClasses.ROGUE_ID),
                CharacterLevel(5, UnchainedClasses.ROGUE_ID),
            ),
        )
        val sheet = computeCharacterSheet(character, rules)
        assertTrue("weapon_finesse" in sheet.feats)
        assertEquals(3, sheet.rogueSneakAttackDice) // 1st,3rd,5th
        assertTrue("rogue_unchained_debilitating_injury" in sheet.classFeatures)
        assertTrue("rogue_unchained_rogues_edge" in sheet.classFeatures)
        assertTrue("rogue_unchained_danger_sense_1" in sheet.classFeatures)

        val rapier = rules.items.values.filterIsInstance<ItemDef.Weapon>().first { it.id == "rapier" }
        assertEquals(4, finesseTrainingDamageBonus(character, rapier, 4))
    }

    @Test
    fun `unchained summoner has subtype selection and summon pools`() {
        val cls = rules.classes.getValue(UnchainedClasses.SUMMONER_ID)
        assertNotNull(cls.casterType)
        assertEquals(Ability.CHA, cls.spellcastingAbility)
        assertTrue(rules.classFeatures.containsKey("summoner_unchained_eidolon"))
        assertTrue(rules.selectableOptions.values.any { it.poolId == UnchainedClasses.EIDOLON_SUBTYPE_POOL })

        val character = leveled(UnchainedClasses.SUMMONER_ID, 6, scores(cha = 16))
        val sheet = computeCharacterSheet(character, rules)
        assertTrue("summoner_unchained_makers_call" in sheet.classFeatures)
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        assertTrue(pools.any { it.id == "summoner_unchained_summon_monster" && it.maximum == 6 }) // 3+Cha3
        assertTrue(pools.any { it.id == "summoner_unchained_bond_senses" && it.maximum == 6 })
        assertTrue(pools.any { it.id == "summoner_unchained_makers_call" && it.maximum == 1 })
    }

    @Test
    fun `full progression feature counts for all four classes`() {
        listOf(
            UnchainedClasses.BARBARIAN_ID to "barbarian_unchained_mighty_rage",
            UnchainedClasses.MONK_ID to "monk_unchained_perfect_self",
            UnchainedClasses.ROGUE_ID to "rogue_unchained_master_strike",
            UnchainedClasses.SUMMONER_ID to "summoner_unchained_twin_eidolon",
        ).forEach { (classId, capstone) ->
            val sheet = computeCharacterSheet(leveled(classId, 20), rules)
            assertTrue("$capstone missing for $classId", capstone in sheet.classFeatures)
        }
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.MediumSpirits
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.StatTarget
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies MediumEngine's spirit bonus formula and targeting against Occult Adventures p. 32,
 * 34-37 (direct PDF extraction, not memory). Found and fixed during the 2026-08-05 Grok-occult-
 * work audit: the previous implementation applied the spirit bonus as a flat boost to the
 * governing ability *score* (e.g. +bonus Strength for Champion), when RAW actually scopes it to a
 * specific list of checks/rolls/saves per legend - a materially different, over-broad effect that
 * would have also wrongly inflated skill points, bonus spells, and carrying capacity.
 */
class MediumEngineTest {
    private val rules by lazy { defaultRulesDatabase() }

    @Test
    fun `spirit bonus scales at 1st and every 4 levels thereafter`() {
        assertEquals(1, MediumEngine.spiritBonus(1))
        assertEquals(1, MediumEngine.spiritBonus(3))
        assertEquals(2, MediumEngine.spiritBonus(4))
        assertEquals(3, MediumEngine.spiritBonus(8))
        assertEquals(4, MediumEngine.spiritBonus(12))
        assertEquals(5, MediumEngine.spiritBonus(16))
        assertEquals(6, MediumEngine.spiritBonus(20))
    }

    @Test
    fun `spirit surge die advances only at tenth and twentieth level`() {
        assertEquals("1d6", MediumEngine.spiritSurgeDie(1))
        assertEquals("1d6", MediumEngine.spiritSurgeDie(9))
        assertEquals("1d8", MediumEngine.spiritSurgeDie(10))
        assertEquals("1d8", MediumEngine.spiritSurgeDie(19))
        assertEquals("1d10", MediumEngine.spiritSurgeDie(20))
    }

    private fun medium(
        level: Int,
        spiritKey: String,
        extraSelections: Map<String, Map<String, Int>> = emptyMap(),
    ) = Character(
        id = "medium-test",
        name = "Medium Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
        levels = (1..level).map {
            CharacterLevel(
                level = it,
                classId = "medium",
                selections = if (it == 1) {
                    mapOf(MediumSpirits.SPIRIT_SELECTION to mapOf("medium_spirit_$spiritKey" to 1)) + extraSelections
                } else {
                    emptyMap()
                },
            )
        },
    )

    @Test
    fun `champion spirit bonus applies to attack damage and fortitude, not to strength score`() {
        val features = setOf("medium_spirit_bonus")
        val mods = MediumEngine.resolveModifiers(medium(4, "champion"), features, rules)
        assertTrue(mods.any { it.target == StatTarget.ATTACK })
        assertTrue(mods.any { it.target == StatTarget.DAMAGE })
        assertTrue(mods.any { it.target == StatTarget.SAVE_FORTITUDE })
        assertTrue(mods.any { it.target == StatTarget.SKILL && it.skillId == "climb" })
        assertTrue(mods.all { it.amount == 2 })
        assertTrue(mods.none { it.target == StatTarget.ABILITY_STR })
    }

    @Test
    fun `guardian spirit bonus applies to AC and fortitude and reflex`() {
        val mods = MediumEngine.resolveModifiers(medium(4, "guardian"), setOf("medium_spirit_bonus"), rules)
        assertEquals(
            setOf(StatTarget.ARMOR_CLASS, StatTarget.TOUCH_ARMOR_CLASS, StatTarget.SAVE_FORTITUDE, StatTarget.SAVE_REFLEX),
            mods.map { it.target }.toSet(),
        )
    }

    @Test
    fun `trickster spirit bonus applies to reflex and every skill`() {
        val mods = MediumEngine.resolveModifiers(medium(4, "trickster"), setOf("medium_spirit_bonus"), rules)
        assertEquals(setOf(StatTarget.SAVE_REFLEX, StatTarget.ALL_SKILLS), mods.map { it.target }.toSet())
    }

    @Test
    fun `hierophant spirit bonus applies only to will saves`() {
        val mods = MediumEngine.resolveModifiers(medium(4, "hierophant"), setOf("medium_spirit_bonus"), rules)
        assertTrue(mods.any { it.target == StatTarget.SAVE_WILL })
        assertTrue(mods.any { it.target == StatTarget.SKILL && it.skillId == "perception" })
    }

    @Test
    fun `archmage and marshal apply to intelligence and charisma based skills`() {
        val archmage = MediumEngine.resolveModifiers(medium(4, "archmage"), setOf("medium_spirit_bonus"), rules)
        val marshal = MediumEngine.resolveModifiers(medium(4, "marshal"), setOf("medium_spirit_bonus"), rules)
        assertTrue(archmage.any { it.target == StatTarget.SKILL && it.skillId == "knowledge_arcana" })
        assertTrue(marshal.any { it.target == StatTarget.SKILL && it.skillId == "diplomacy" })
    }

    @Test
    fun `champion spirit bonus surfaces on a real computed sheet and features are actually granted`() {
        val c = medium(4, "champion")
        val sheet = computeCharacterSheet(c, rules)
        val plainMediumBaseline = computeCharacterSheet(medium(4, "champion").copy(levels = c.levels.map { it.copy(selections = emptyMap()) }), rules)
        assertEquals(
            2,
            sheet.savingThrows.getValue(com.grimlore.app.model.SavingThrow.FORTITUDE) -
                plainMediumBaseline.savingThrows.getValue(com.grimlore.app.model.SavingThrow.FORTITUDE),
        )
    }

    @Test
    fun `spirit catalog uses the published lesser intermediate greater and supreme ladders`() {
        val bySpirit = MediumSpirits.spirits.associate { spirit ->
            spirit.key to spirit.powers.map { it.key to it.minLevel }
        }
        assertEquals(
            listOf("archmage_arcana" to 1, "archmage_surge" to 6, "wild_arcana" to 11, "legendary_archmage" to 17),
            bySpirit.getValue("archmage"),
        )
        assertEquals(
            listOf("champions_prowess" to 1, "sudden_attack" to 6, "fleet_charge" to 11, "legendary_champion" to 17),
            bySpirit.getValue("champion"),
        )
        assertEquals(
            listOf("guardians_shield" to 1, "absorb_blow" to 6, "sudden_block" to 11, "legendary_guardian" to 17),
            bySpirit.getValue("guardian"),
        )
        assertEquals(
            listOf("divine_surge" to 1, "energy_font" to 6, "overflowing_grace" to 11, "legendary_hierophant" to 17),
            bySpirit.getValue("hierophant"),
        )
        assertEquals(
            listOf("marshals_order" to 1, "inspiring_call" to 6, "decisive_strike" to 11, "legendary_marshal" to 17),
            bySpirit.getValue("marshal"),
        )
        assertEquals(
            listOf("tricksters_edge" to 1, "surprise_strike" to 6, "transfer_magic" to 11, "legendary_trickster" to 17),
            bySpirit.getValue("trickster"),
        )
    }

    @Test
    fun `guardian absorb blow grants half level DR and all five energy resistances`() {
        val mods = MediumEngine.resolveModifiers(medium(6, "guardian"), setOf("medium_spirit_bonus"), rules)
        assertTrue(mods.any { it.target == StatTarget.DAMAGE_REDUCTION && it.amount == 3 && it.descriptor == "-" })
        assertEquals(
            setOf(
                StatTarget.RESISTANCE_ACID,
                StatTarget.RESISTANCE_COLD,
                StatTarget.RESISTANCE_ELECTRICITY,
                StatTarget.RESISTANCE_FIRE,
                StatTarget.RESISTANCE_SONIC,
            ),
            mods.filter { it.target.name.startsWith("RESISTANCE_") }.map { it.target }.toSet(),
        )
        assertTrue(mods.filter { it.target.name.startsWith("RESISTANCE_") }.all { it.amount == 3 })
    }

    @Test
    fun `influence and taboo trackers use published starting state instead of fake surge uses`() {
        val pools = MediumEngine.resourcePools(medium(6, "hierophant"), chaMod = 2, features = setOf("medium_taboo"))
        val influence = pools.single { it.id == "medium_spirit" }
        assertEquals(5, influence.maximum)
        assertEquals(1, influence.restoredTo)
        assertEquals(2, pools.single { it.id == "medium_taboo_free_surges" }.maximum)
        assertEquals(3, pools.single { it.id == "medium_energy_font" }.maximum)
        assertTrue(pools.none { it.id == "medium_spirit_surge" })
    }

    @Test
    fun `numeric spirit actions expose channel dice DC precision dice and free taboo surge`() {
        val hierophantActions = MediumEngine.classActions(medium(6, "hierophant"), setOf("medium_taboo", "medium_spirit_surge"), chaMod = 2)
        val font = hierophantActions.single { it.id == "medium_power_hierophant_energy_font" }
        assertEquals("3d6 positive/negative", font.damage)
        assertEquals(15, font.saveDc)
        assertEquals("medium_energy_font", font.resourceId)
        assertTrue(hierophantActions.any { it.id == "medium_spirit_surge_taboo" && it.resourceId == "medium_taboo_free_surges" })

        val tricksterActions = MediumEngine.classActions(medium(6, "trickster"), setOf("medium_spirit_surge"), chaMod = 2)
        assertEquals("2d6 precision", tricksterActions.single { it.id == "medium_power_trickster_surprise_strike" }.damage)
        assertTrue(MediumEngine.classActions(medium(1, "champion"), setOf("medium_spirit_surge"), 2).none {
            it.id == "medium_power_champion_sudden_attack"
        })
        assertTrue(MediumEngine.classActions(medium(6, "champion"), setOf("medium_spirit_surge"), 2).any {
            it.id == "medium_power_champion_sudden_attack"
        })
    }

    @Test
    fun `lesser champion guardian and trickster powers alter the computed sheet`() {
        val champion = medium(
            1,
            "champion",
            mapOf(MediumSpirits.CHAMPION_EXOTIC_SELECTION to mapOf("feat_weapon_sword_bastard" to 1)),
        )
        val championSheet = computeCharacterSheet(champion, rules)
        assertTrue(com.grimlore.app.model.WeaponProficiency.MARTIAL in championSheet.weaponProficiencyCategories)
        assertTrue("sword_bastard" in championSheet.specificWeaponProficiencyIds)

        val guardianSheet = computeCharacterSheet(medium(1, "guardian"), rules)
        assertTrue(com.grimlore.app.model.ArmorProficiency.HEAVY in guardianSheet.armorProficiencyCategories)
        assertTrue(com.grimlore.app.model.ArmorProficiency.SHIELD in guardianSheet.armorProficiencyCategories)
        assertTrue(guardianSheet.towerShieldProficient)

        val trickster = medium(
            4,
            "trickster",
            mapOf(
                MediumSpirits.TRICKSTER_EDGE_SELECTION to mapOf(
                    "feat_skill_stealth" to 1,
                    "feat_skill_perception" to 1,
                ),
            ),
        )
        val tricksterSheet = computeCharacterSheet(trickster, rules)
        val stealth = tricksterSheet.skills.getValue("stealth")
        assertEquals(4, stealth.ranks)
        assertTrue(stealth.isClassSkill)
        assertEquals(9, stealth.total)
    }

    @Test
    fun `legendary trickster keeps at-will polymorph separate from daily chosen result`() {
        val actions = MediumEngine.classActions(medium(17, "trickster"), setOf("medium_spirit_surge"), 2)
        val result = actions.single { it.id == "medium_power_trickster_legendary_trickster" }
        assertEquals("medium_legendary_spirit", result.resourceId)
        assertEquals(1, result.resourceCost)
        val polymorph = actions.single { it.id == "medium_power_trickster_legendary_trickster_polymorph" }
        assertEquals("At will", polymorph.action)
        assertEquals(null, polymorph.resourceId)
        assertEquals(0, polymorph.resourceCost)
    }
}

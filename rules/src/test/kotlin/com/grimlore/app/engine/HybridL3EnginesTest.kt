package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.EquipmentEntry
import com.grimlore.app.model.ModifierCondition
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Smoke coverage for hybrid L3 engines (brawler, hunter, shaman, skald, slayer, warpriest).
 */
class HybridL3EnginesTest {
    private val rules by lazy { defaultRulesDatabase() }

    private fun char(
        classId: String,
        levels: Int,
        cha: Int = 14,
        wis: Int = 14,
        str: Int = 14,
        slayerStudied: Boolean = false,
    ) = Character(
        id = "$classId-l3",
        name = classId,
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            Ability.entries.associateWith {
                when (it) {
                    Ability.CHA -> cha
                    Ability.WIS -> wis
                    Ability.STR -> str
                    else -> 10
                }
            },
        ),
        levels = (1..levels).map { CharacterLevel(level = it, classId = classId) },
        slayerStudiedTargetActive = slayerStudied,
    )

    @Test
    fun brawlerPoolsAndActions() {
        val c = char("brawler", 8)
        val sheet = computeCharacterSheet(c, rules)
        val pools = resolveTrackedResources(c, sheet, rules).map { it.definition.id }.toSet()
        assertTrue(BrawlerEngine.FLEX_POOL in pools)
        assertTrue(BrawlerEngine.KNOCKOUT_POOL in pools)
        assertEquals(7, BrawlerEngine.martialFlexibilityUses(8)) // 3+4
        assertEquals(1, BrawlerEngine.knockoutUses(8))
        assertEquals(1, BrawlerEngine.acBonus(8))
        assertTrue(sheet.classOptionActions.any { it.id == "brawler_martial_flexibility" })
        assertTrue(sheet.classOptionActions.any { it.id == "brawler_brawlers_flurry" })
    }

    @Test
    fun hunterAnimalFocusMinutes() {
        assertEquals(4, HunterEngine.focusBonus(14))
        assertEquals(6, HunterEngine.focusBonus(15))
        val c = char("hunter", 10)
        val sheet = computeCharacterSheet(c, rules)
        val focus = resolveTrackedResources(c, sheet, rules)
            .single { it.definition.id == HunterEngine.FOCUS_POOL }
        assertEquals(10, focus.definition.maximum)
        assertTrue(sheet.classOptionActions.any { it.id == "hunter_animal_focus" })
    }

    @Test
    fun shamanHexDcAndPools() {
        assertEquals(19, ShamanEngine.hexDc(10, 4)) // 10 + 5 + 4
        val c = char("shaman", 6, wis = 18)
        val sheet = computeCharacterSheet(c, rules)
        val pools = resolveTrackedResources(c, sheet, rules).map { it.definition.id }.toSet()
        assertFalse("shaman_hex" in pools)
        assertTrue("shaman_wandering_spirit" in pools)
        assertTrue(sheet.classOptionActions.any { it.id == "shaman_hex" })
    }

    @Test
    fun skaldRagingSongRoundsAndDr() {
        // L5 Cha 14 (+2): 3+2+2*4 = 13
        assertEquals(13, SkaldEngine.ragingSongRounds(5, 2))
        assertEquals(1, SkaldEngine.damageReduction(9))
        assertEquals(1, SkaldEngine.inspiredRageWill(3))
        assertEquals(2, SkaldEngine.inspiredRageWill(4))
        assertEquals(3, SkaldEngine.inspiredRageWill(8))
        val c = char("skald", 9, cha = 16)
        val sheet = computeCharacterSheet(c, rules)
        val song = resolveTrackedResources(c, sheet, rules)
            .single { it.definition.id == SkaldEngine.SONG_POOL }
        assertTrue(song.definition.maximum >= 10)
        assertTrue(sheet.classOptionActions.any { it.id == "skald_inspired_rage" })
        assertTrue(
            sheet.damageReductions.any { it.amount >= 1 },
        )
    }

    @Test
    fun slayerStudiedAndSneak() {
        assertEquals(1, SlayerEngine.sneakAttackDice(3))
        assertEquals(3, SlayerEngine.sneakAttackDice(10))
        assertEquals(2, SlayerEngine.studiedTargetBonus(5))
        val c = char("slayer", 10, slayerStudied = true)
        val sheet = computeCharacterSheet(c, rules)
        val studied = resolveTrackedResources(c, sheet, rules)
            .single { it.definition.id == "slayer_studied_target" }
        assertEquals(3, studied.definition.maximum)
        val action = sheet.classOptionActions.single { it.id == "slayer_studied_target" }
        assertTrue(action.effect.startsWith("ACTIVE"))
        assertTrue(sheet.classOptionActions.any { it.id == "slayer_sneak_attack" })
    }

    @Test
    fun warpriestFervorAndSacredWeapon() {
        // L8 Wis 16 (+3): fervor = 4+3 = 7
        assertEquals(7, WarpriestEngine.fervorUses(8, 3))
        assertEquals(2, WarpriestEngine.sacredWeaponBonus(8))
        val c = char("warpriest", 8, wis = 16)
        val sheet = computeCharacterSheet(c, rules)
        val fervor = resolveTrackedResources(c, sheet, rules)
            .single { it.definition.id == WarpriestEngine.FERVOR_POOL }
        assertEquals(7, fervor.definition.maximum)
        val sacredWeapon = resolveTrackedResources(c, sheet, rules)
            .single { it.definition.id == WarpriestEngine.SACRED_WEAPON_POOL }
        val sacredArmor = resolveTrackedResources(c, sheet, rules)
            .single { it.definition.id == WarpriestEngine.SACRED_ARMOR_POOL }
        assertEquals(8, sacredWeapon.definition.maximum)
        assertEquals(8, sacredArmor.definition.maximum)
        assertFalse(resolveTrackedResources(c, sheet, rules).any {
            it.definition.id == "warpriest_channel_energy"
        })
        assertTrue(sheet.classOptionActions.any { it.id == "warpriest_fervor" })
        assertTrue(sheet.classOptionActions.any { it.id == "warpriest_sacred_weapon" })
        assertEquals(
            WarpriestEngine.SACRED_WEAPON_POOL,
            sheet.classOptionActions.single { it.id == "warpriest_sacred_weapon" }.resourceId,
        )
        assertEquals(
            WarpriestEngine.SACRED_ARMOR_POOL,
            sheet.classOptionActions.single { it.id == "warpriest_sacred_armor" }.resourceId,
        )
        val channel = sheet.classOptionActions.single { it.id == "warpriest_channel_energy" }
        assertEquals(WarpriestEngine.FERVOR_POOL, channel.resourceId)
        assertEquals(2, channel.resourceCost)
    }

    @Test
    fun swashbucklerPanacheDeedsAndCharmedLife() {
        assertEquals(3, SwashbucklerEngine.charmedLifeUses(2))
        assertEquals(5, SwashbucklerEngine.charmedLifeUses(10))
        assertEquals(1, SwashbucklerEngine.nimbleBonus(3))
        assertEquals(2, SwashbucklerEngine.weaponTrainingBonus(9))
        val c = char("swashbuckler", 7, cha = 16)
        val sheet = computeCharacterSheet(c, rules)
        val pools = resolveTrackedResources(c, sheet, rules).map { it.definition.id }.toSet()
        assertTrue(SwashbucklerEngine.PANACHE_POOL in pools)
        assertTrue("swashbuckler_charmed_life" in pools)
        assertTrue(sheet.classOptionActions.any { it.id == "swashbuckler_panache" })
        assertTrue(sheet.classOptionActions.any { it.id.startsWith("swashbuckler_deed_") })
        // L7 unlocks derring-do, dodging, parry, kip-up, menacing, precise, initiative, grace, feint, targeted
        assertTrue(com.grimlore.app.content.SwashbucklerOptions.deedsAvailableAt(7).size >= 10)
    }

    @Test
    fun deepClassDefsExposeSelectionGrants() {
        val hunter = rules.classes.getValue("hunter")
        assertFalse(hunter.selectionGrantsByLevel.values.flatten().any {
            it.selectionKey == com.grimlore.app.content.HunterOptions.ANIMAL_FOCUS_SELECTION
        })
        val inv = rules.classes.getValue("investigator")
        assertTrue(inv.selectionGrantsByLevel[3].orEmpty().any {
            it.sourceFeatureId == "investigator_investigator_talent"
        })
        val shaman = rules.classes.getValue("shaman")
        assertTrue(shaman.selectionGrantsByLevel[1].orEmpty().any {
            it.optionPoolIds.contains("shaman_spirit")
        })
        assertFalse(shaman.selectionGrantsByLevel[4].orEmpty().any {
            it.selectionKey == com.grimlore.app.content.ShamanOptions.WANDERING_SPIRIT_SELECTION
        })
        val war = rules.classes.getValue("warpriest")
        assertEquals(2, war.selectionGrantsByLevel[1]!!.first { it.label == "Blessing" }.count)
        val slayer = rules.classes.getValue("slayer")
        assertTrue(slayer.selectionGrantsByLevel[10].orEmpty().any {
            it.optionPoolIds.contains("slayer_advanced_talent")
        })
    }

    @Test
    fun hybridOptionCatalogsRegistered() {
        assertTrue(rules.selectableOptions.containsKey("hunter_focus_bat"))
        assertTrue(rules.selectableOptions.containsKey("investigator_talent_quick_study"))
        assertTrue(rules.selectableOptions.containsKey("shaman_spirit_life"))
        assertTrue(rules.selectableOptions.containsKey("slayer_talent_bleeding_attack"))
        assertTrue(rules.selectableOptions.containsKey("warpriest_blessing_war"))
        assertTrue(rules.selectableOptions.containsKey("brawler_maneuver_trip"))
        assertTrue(rules.selectableOptions.containsKey("swashbuckler_deed_precise_strike"))
        assertTrue(rules.selectableOptions.containsKey("skald_versatile_oratory"))
        // Catalog size floor (ACG core options across hybrids)
        val hybridIds = rules.selectableOptions.keys.filter {
            it.startsWith("hunter_focus_") ||
                it.startsWith("investigator_talent_") ||
                it.startsWith("shaman_") ||
                it.startsWith("slayer_talent_") ||
                it.startsWith("slayer_advanced_") ||
                it.startsWith("warpriest_blessing_") ||
                it.startsWith("brawler_maneuver_") ||
                it.startsWith("swashbuckler_deed_") ||
                it.startsWith("skald_versatile_")
        }
        assertTrue(hybridIds.size >= 140)
    }

    @Test
    fun brawlerAcBonusHonorsArmorLoadAndIncapacitationRules() {
        val unarmored = char("brawler", 4)
        val active = computeCharacterSheet(unarmored, rules)
        val helpless = computeCharacterSheet(unarmored.copy(activeConditions = setOf("helpless")), rules)
        assertEquals(1, active.armorClass.normal - helpless.armorClass.normal)
        assertEquals(1, active.armorClass.touch - helpless.armorClass.touch)
        assertEquals(1, active.combatManeuverDefense - helpless.combatManeuverDefense)

        val lightArmor = unarmored.copy(equipment = listOf(EquipmentEntry("chain_shirt", equipped = true)))
        val lightActive = computeCharacterSheet(lightArmor, rules)
        val lightHelpless = computeCharacterSheet(lightArmor.copy(activeConditions = setOf("helpless")), rules)
        assertEquals(1, lightActive.armorClass.normal - lightHelpless.armorClass.normal)

        val shield = unarmored.copy(equipment = listOf(EquipmentEntry("heavy_steel_shield", equipped = true)))
        val shieldActive = computeCharacterSheet(shield, rules)
        val shieldHelpless = computeCharacterSheet(shield.copy(activeConditions = setOf("helpless")), rules)
        assertEquals(0, shieldActive.armorClass.normal - shieldHelpless.armorClass.normal)
    }

    @Test
    fun brawlerManeuverTrainingScalesEachChosenManeuver() {
        val base = char("brawler", 11)
        val choices = mapOf(
            3 to "brawler_maneuver_trip",
            7 to "brawler_maneuver_grapple",
            11 to "brawler_maneuver_drag",
        )
        val character = base.copy(
            levels = base.levels.map { level ->
                level.copy(
                    selections = choices[level.level]?.let { optionId ->
                        mapOf(BrawlerEngine.MANEUVER_SELECTION to mapOf(optionId to 1))
                    }.orEmpty(),
                )
            },
        )
        val modifiers = BrawlerEngine.maneuverTrainingModifiers(
            character,
            setOf("brawler_maneuver_training"),
        )
        fun cmb(condition: ModifierCondition) = modifiers.single {
            it.target == com.grimlore.app.model.StatTarget.COMBAT_MANEUVER_BONUS && it.condition == condition
        }.amount
        assertEquals(3, cmb(ModifierCondition.AGAINST_TRIP))
        assertEquals(2, cmb(ModifierCondition.AGAINST_GRAPPLE))
        assertEquals(1, cmb(ModifierCondition.AGAINST_DRAG))

        val sheet = computeCharacterSheet(character, rules)
        assertEquals(3, sheet.conditionalCmbBonusByContext[ModifierCondition.AGAINST_TRIP])
        assertEquals(2, sheet.conditionalCmdBonusByContext[ModifierCondition.AGAINST_GRAPPLE])
        assertEquals(1, sheet.conditionalCmbBonusByContext[ModifierCondition.AGAINST_DRAG])
    }

    @Test
    fun removedHybridFeaturesDoNotLeakBackByClassLevel() {
        assertTrue(HunterEngine.classActions(char("hunter", 20), emptySet()).isEmpty())
        assertTrue(ShamanEngine.classActions(char("shaman", 20), emptySet(), 5).isEmpty())
        assertTrue(SkaldEngine.classActions(char("skald", 20), emptySet(), 5).isEmpty())
        assertTrue(SlayerEngine.classActions(char("slayer", 20), emptySet(), false, 15).isEmpty())
        assertTrue(WarpriestEngine.classActions(char("warpriest", 20), emptySet(), 5).isEmpty())
        assertTrue(SwashbucklerEngine.classActions(char("swashbuckler", 20), emptySet(), 5, 20).isEmpty())
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef
import com.grimlore.app.model.SpellcastingState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ItemCraftingEngineTest {
    private val rules = defaultRulesDatabase()

    private fun wizard(feats: Set<String> = emptySet(), spells: Set<String> = emptySet()): Character = Character(
        id = "item-crafter",
        name = "Item Crafter",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { if (it == Ability.INT) 22 else 12 }),
        levels = (1..20).map { level ->
            CharacterLevel(
                level = level,
                classId = "wizard",
                featChoices = if (level == 1) feats.map { FeatChoice(FeatSlotType.REGULAR, it) } else emptyList(),
                skillRanks = if (level == 1) mapOf("spellcraft" to 20, "craft" to 5) else emptyMap(),
            )
        },
        spellcasting = mapOf("wizard" to SpellcastingState(spellbook = spells)),
    )

    @Test
    fun `each craftable magic item category maps to its non-bypassable creation feat`() {
        assertEquals("craft_magic_arms_and_armor", requiredItemCreationFeatId(MagicItemCategory.WEAPON_ABILITY))
        assertEquals("craft_magic_arms_and_armor", requiredItemCreationFeatId(MagicItemCategory.ARMOR_ABILITY))
        assertEquals("brew_potion", requiredItemCreationFeatId(MagicItemCategory.POTION))
        assertEquals("forge_ring", requiredItemCreationFeatId(MagicItemCategory.RING))
        assertEquals("craft_rod", requiredItemCreationFeatId(MagicItemCategory.ROD))
        assertEquals("scribe_scroll", requiredItemCreationFeatId(MagicItemCategory.SCROLL))
        assertEquals("craft_staff", requiredItemCreationFeatId(MagicItemCategory.STAFF))
        assertEquals("craft_wand", requiredItemCreationFeatId(MagicItemCategory.WAND))
        assertEquals("craft_wondrous_item", requiredItemCreationFeatId(MagicItemCategory.WONDROUS))
        assertEquals(null, requiredItemCreationFeatId(MagicItemCategory.ARTIFACT_MAJOR))
    }

    @Test
    fun `ring plan enforces Forge Ring and computes core price DC and time`() {
        val character = wizard()
        val item = rules.magicItems.getValue("ring_of_protection")
        val plan = computeMagicItemCraftingPlan(item, character, computeCharacterSheet(character, rules), rules)

        assertEquals(setOf("forge_ring"), plan.requiredFeatIds)
        assertEquals(setOf("forge_ring"), plan.missingRequiredFeatIds)
        assertFalse(plan.canCraft)
        assertEquals(2_000.0, plan.marketPriceGp, 0.0)
        assertEquals(1_000.0, plan.materialCostGp, 0.0)
        assertEquals(10, plan.baseDc)
        assertEquals(15, plan.checkDc) // missing shield of faith is bypassed at +5
        assertEquals(2, plan.normalWorkDays)
        assertEquals(1, plan.acceleratedWorkDays)
        assertEquals(20, plan.acceleratedDc)
    }

    @Test
    fun `known prerequisite spell removes its DC surcharge without substring false positives`() {
        val character = wizard(setOf("forge_ring"), setOf("shield_of_faith"))
        val item = rules.magicItems.getValue("ring_of_protection")
        val plan = computeMagicItemCraftingPlan(item, character, computeCharacterSheet(character, rules), rules)

        assertTrue(plan.canCraft)
        assertEquals(emptyList<String>(), plan.missingBypassableRequirements)
        assertEquals(10, plan.checkDc)
        assertTrue(plan.manualRequirements.any { "caster level" in it.lowercase() })
    }

    @Test
    fun `staff spell requirements are hard and additional bypasses add five DC each`() {
        val character = wizard(setOf("craft_staff"))
        val item = rules.magicItems.getValue("staff_of_healing")
        val plan = computeMagicItemCraftingPlan(
            item,
            character,
            computeCharacterSheet(character, rules),
            rules,
            additionalBypassedPrerequisites = 2,
        )

        assertFalse(plan.canCraft)
        assertTrue(plan.missingHardRequirements.isNotEmpty())
        assertEquals(plan.baseDc + 10, plan.checkDc)
        assertEquals(plan.checkDc + 5, plan.acceleratedDc)
    }

    @Test
    fun `custom magic weapon pricing uses masterwork base and squared effective bonus`() {
        val longsword = rules.items.getValue("longsword")
        val flaming = rules.magicItems.values.first { it.name == "Flaming" }
        val price = computeMagicArmsArmorPrice(longsword, enhancementBonus = 1, abilities = listOf(flaming))

        assertTrue(price.isValid)
        assertEquals(2, price.effectiveBonus)
        assertEquals(8_315.0, price.marketPriceGp, 0.0) // 15 base + 300 masterwork + (+2)^2 x 2,000
        assertEquals(4_315.0, price.craftingCostGp, 0.0) // masterwork item + half the 8,000 gp magic base
        assertTrue("Craft Magic Arms and Armor" in price.prerequisites)
    }

    @Test
    fun `special ability without plus one is rejected`() {
        val longsword = rules.items.getValue("longsword")
        val flaming = rules.magicItems.values.first { it.name == "Flaming" }
        val price = computeMagicArmsArmorPrice(longsword, enhancementBonus = 0, abilities = listOf(flaming))

        assertFalse(price.isValid)
        assertTrue(price.validationMessages.any { "+1 enhancement" in it })
    }

    @Test
    fun `Mythic Crafter adds five to nonmythic creation checks`() {
        val ordinary = wizard(setOf("forge_ring"), setOf("shield_of_faith"))
        val mythic = wizard(setOf("forge_ring", "mythic_mythic_crafter"), setOf("shield_of_faith"))
        val item = rules.magicItems.getValue("ring_of_protection")
        val ordinaryPlan = computeMagicItemCraftingPlan(item, ordinary, computeCharacterSheet(ordinary, rules), rules)
        val mythicPlan = computeMagicItemCraftingPlan(item, mythic, computeCharacterSheet(mythic, rules), rules)

        assertEquals(ordinaryPlan.recommendedSkillBonus + 5, mythicPlan.recommendedSkillBonus)
    }

    @Test
    fun `each mythic item creation feat adds one extra work block per day`() {
        val cases = listOf(
            MagicItemCategory.POTION to "brew_potion",
            MagicItemCategory.WEAPON_ABILITY to "craft_magic_arms_and_armor",
            MagicItemCategory.ARMOR_ABILITY to "craft_magic_arms_and_armor",
            MagicItemCategory.RING to "forge_ring",
            MagicItemCategory.ROD to "craft_rod",
            MagicItemCategory.SCROLL to "scribe_scroll",
            MagicItemCategory.STAFF to "craft_staff",
            MagicItemCategory.WAND to "craft_wand",
            MagicItemCategory.WONDROUS to "craft_wondrous_item",
        )
        for ((category, baseFeatId) in cases) {
            val character = wizard(setOf(baseFeatId, "mythic_hh_feat_$baseFeatId"))
            val item = MagicItemDef(
                id = "test_$baseFeatId",
                name = "Test ${category.name}",
                category = category,
                casterLevel = 5,
                auraSchool = "test",
                price = 10_000.0,
                prerequisites = rules.feats.getValue(baseFeatId).name,
                description = "Test item",
            )

            val plan = computeMagicItemCraftingPlan(item, character, computeCharacterSheet(character, rules), rules)

            assertEquals(category.name, "mythic_hh_feat_$baseFeatId", plan.mythicCreationFeatId)
            assertEquals(category.name, 10, plan.normalWorkDays)
            assertEquals(category.name, 5, plan.mythicNormalWorkDays)
            assertEquals(category.name, 3, plan.mythicAcceleratedWorkDays)
            assertEquals(category.name, 5, plan.mythicPowerUsesNormal)
            assertTrue(category.name, plan.mythicSpecialBenefits.isNotEmpty())
        }
    }

    @Test
    fun `RGG duplicate mythic creation feats receive the same mechanical acceleration`() {
        val character = wizard(setOf("craft_wondrous_item", "mythic_rgg_feat_craft_wondrous_item"))
        val item = rules.magicItems.getValue("ring_of_protection").copy(
            category = MagicItemCategory.WONDROUS,
            prerequisites = "Craft Wondrous Item, shield of faith",
            price = 8_000.0,
        )

        val plan = computeMagicItemCraftingPlan(item, character, computeCharacterSheet(character, rules), rules)

        assertEquals("mythic_rgg_feat_craft_wondrous_item", plan.mythicCreationFeatId)
        assertEquals(4, plan.mythicNormalWorkDays)
        assertEquals(2, plan.mythicAcceleratedWorkDays)
    }

    @Test
    fun `mythic catalog items require Mythic Crafter and do not receive its nonmythic bonus`() {
        val item = rules.magicItems.getValue("hh_force_shield_pin")
        val withoutMythicCrafter = wizard(setOf("craft_wondrous_item"), setOf("shield"))
        val withMythicCrafter = wizard(
            setOf("craft_wondrous_item", "mythic_mythic_crafter"),
            setOf("shield"),
        )
        val ordinary = computeMagicItemCraftingPlan(
            item,
            withoutMythicCrafter,
            computeCharacterSheet(withoutMythicCrafter, rules),
            rules,
        )
        val mythic = computeMagicItemCraftingPlan(
            item,
            withMythicCrafter,
            computeCharacterSheet(withMythicCrafter, rules),
            rules,
        )

        assertTrue(ordinary.isMythicItem)
        assertEquals(setOf("mythic_mythic_crafter"), ordinary.missingRequiredFeatIds)
        assertFalse(ordinary.canCraft)
        assertTrue(mythic.canCraft)
        assertEquals(ordinary.recommendedSkillBonus, mythic.recommendedSkillBonus)
        assertFalse(mythic.manualRequirements.any { "mythic crafter" in it.lowercase() })
    }

    @Test
    fun `Mythic Craft Construct applies tier progress mythic template and sentience adjustments`() {
        val plan = computeMythicConstructCraftingPlan(
            basePriceGp = 20_000.0,
            baseDc = 18,
            mythicTier = 4,
            mythicRank = 2,
            sentient = true,
        )

        assertEquals(60_000.0, plan.adjustedPriceGp, 0.0) // +100% mythic rank, +100% sentience
        assertEquals(30, plan.adjustedDc) // +5 + rank, then +5 sentience
        assertEquals(4_000.0, plan.dailyProgressGp, 0.0)
        assertEquals(15, plan.workDays)
        assertEquals(4, plan.craftingCheckBonus)
        assertEquals(2, plan.mythicPowerPerDay)
        assertEquals(30, plan.totalMythicPowerUses)
    }
}

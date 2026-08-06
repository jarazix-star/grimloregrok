package com.grimlore.app.engine

import com.grimlore.app.content.GodlingCampaignItems
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.content.withGodlingCampaignRules
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.EquipmentEntry
import com.grimlore.app.model.GodlingAncestorType
import com.grimlore.app.model.GodlingBloodlineStrength
import com.grimlore.app.model.GodlingProfile
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GodlingCampaignItemsTest {
    private val rules = withGodlingCampaignRules(defaultRulesDatabase())

    @Test
    fun `overlay contains every project authored Hero Lab item`() {
        assertEquals(13, GodlingCampaignItems.all.size)
        assertEquals(GodlingCampaignItems.all.map { it.id }.toSet(), GodlingCampaignItems.heroLabThingIds.keys)
        assertTrue(GodlingCampaignItems.all.all { rules.magicItems[it.id] == it })
        assertTrue("ritual_lore" in rules.skills)
        assertTrue("craft_ritual" in rules.skills)
        assertTrue("profession_sailor" in rules.skills)
    }

    @Test
    fun `equipped artifacts grant typed mechanics feats features and resources`() {
        val character = baseCharacter().copy(
            equipment = listOf(
                EquipmentEntry(magicItemId = "codex_belt_physical_perfection_8", equipped = true),
                EquipmentEntry(magicItemId = "codex_gloves_sense_vitals", equipped = true),
                EquipmentEntry(magicItemId = "codex_hermes_earrings_arcane_refrain", equipped = true),
                EquipmentEntry(magicItemId = "codex_ring_suzerain", equipped = true),
                EquipmentEntry(magicItemId = "codex_cyclops_helm_tattoo", equipped = true),
            ),
        )
        val sheet = computeCharacterSheet(character, rules)
        val resources = computeTrackedResourceDefinitions(character, sheet, rules)

        assertEquals(18, sheet.abilityScores[Ability.STR])
        assertEquals(5, sheet.rogueSneakAttackDice)
        assertTrue("quicken_spell" in sheet.feats)
        assertTrue("codex_evasion" in sheet.classFeatures)
        assertEquals(9, sheet.initiative) // +4 Dex modifier from belt, +5 competence from ring
        assertTrue(resources.any { it.name == "Cyclops Tattoo Flash of Insight" && it.maximum == 1 })
    }

    @Test
    fun `eyebrow piercing raises fatal flaw DC and exposes tracked spell focus`() {
        val character = baseCharacter().copy(
            godlingProfile = GodlingProfile(
                GodlingBloodlineStrength.DEMIGOD,
                ancestorType = GodlingAncestorType.MAJOR_GOD,
            ),
            equipment = listOf(
                EquipmentEntry(magicItemId = "codex_eyebrow_piercing_confidence", equipped = true),
            ),
        )
        val sheet = computeCharacterSheet(character, rules)
        assertEquals(26, GodlingRules.evaluate(character)!!.fatalFlawDc)
        assertTrue(computeTrackedResourceDefinitions(character, sheet, rules).any {
            it.name == "Eyebrow Piercing Spell Focus" && it.maximum == 2
        })
    }

    private fun baseCharacter() = Character(
        id = "campaign-item-test",
        name = "Campaign Item Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
        levels = listOf(CharacterLevel(1, "fighter")),
    )
}

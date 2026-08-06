package com.grimlore.app.engine

import com.grimlore.app.content.CoreClasses
import com.grimlore.app.content.CoreItems
import com.grimlore.app.content.CoreRaces
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.EquipmentEntry
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import org.junit.Assert.assertEquals
import org.junit.Test

class CustomEnchantmentTest {

    private val rules = RulesDatabase(
        classes = CoreClasses.all.associateBy { it.id },
        archetypes = emptyMap(),
        classFeatures = emptyMap(),
        feats = emptyMap(),
        spells = emptyMap(),
        races = CoreRaces.all.associateBy { it.id },
        skills = emptyMap(),
        items = CoreItems.all.associateBy { it.id },
        mythicPaths = emptyMap(),
        mythicPowers = emptyMap(),
    )

    private fun baseCharacter(equipment: List<EquipmentEntry> = emptyList()) = Character(
        id = "test",
        name = "Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            mapOf(
                Ability.STR to 14, Ability.DEX to 12, Ability.CON to 14,
                Ability.INT to 10, Ability.WIS to 10, Ability.CHA to 10,
            ),
        ),
        levels = listOf(CharacterLevel(level = 1, classId = "fighter")),
        equipment = equipment,
    )

    @Test
    fun `a custom-enchanted armor's enhancement bonus adds to AC and flat-footed but not touch`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(listOf(EquipmentEntry(itemId = "breastplate", equipped = true, enhancementBonus = 2))),
            rules,
        )

        assertEquals(baseline.armorClass.normal + 8, sheet.armorClass.normal) // 6 base + 2 enhancement
        assertEquals(baseline.armorClass.touch, sheet.armorClass.touch)
        assertEquals(baseline.armorClass.flatFooted + 8, sheet.armorClass.flatFooted)
    }

    @Test
    fun `a shield's enhancement bonus stacks onto its own armor bonus, not the body armor's`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(
                listOf(
                    EquipmentEntry(itemId = "breastplate", equipped = true),
                    EquipmentEntry(itemId = "heavy_steel_shield", equipped = true, enhancementBonus = 1),
                ),
            ),
            rules,
        )

        assertEquals(baseline.armorClass.normal + 6 + 3, sheet.armorClass.normal) // breastplate 6 + shield 2+1
    }

    @Test
    fun `a weapon's enhancement bonus does not leak into the sheet-wide attack or damage bonus`() {
        val sheet = computeCharacterSheet(
            baseCharacter(listOf(EquipmentEntry(itemId = "longsword", equipped = true, handSlot = null, enhancementBonus = 3))),
            rules,
        )

        // Per-weapon bonuses are applied in the UI's per-weapon display, not the sheet-wide
        // activeEffectAttackBonus/activeEffectDamageBonus fields (those are for effects that
        // apply to every attack, unlike a single enchanted weapon's own bonus).
        assertEquals(0, sheet.activeEffectAttackBonus)
        assertEquals(0, sheet.activeEffectDamageBonus)
    }

    @Test
    fun `custom modifiers on an equipped enchanted item are permanent, like a magic item`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(
                listOf(
                    EquipmentEntry(
                        itemId = "breastplate",
                        equipped = true,
                        customMagicName = "Breastplate of the Stalwart",
                        customModifiers = listOf(StatModifier(StatTarget.SAVE_WILL, 1)),
                    ),
                ),
            ),
            rules,
        )

        assertEquals(baseline.savingThrows.getValue(SavingThrow.WILL) + 1, sheet.savingThrows.getValue(SavingThrow.WILL))
    }

    @Test
    fun `an unequipped enchanted item contributes nothing`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(
                listOf(
                    EquipmentEntry(
                        itemId = "breastplate",
                        equipped = false,
                        enhancementBonus = 5,
                        customModifiers = listOf(StatModifier(StatTarget.SAVE_WILL, 1)),
                    ),
                ),
            ),
            rules,
        )

        assertEquals(baseline.armorClass.normal, sheet.armorClass.normal)
        assertEquals(baseline.savingThrows.getValue(SavingThrow.WILL), sheet.savingThrows.getValue(SavingThrow.WILL))
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.CoreClasses
import com.grimlore.app.content.CoreEffects
import com.grimlore.app.content.CoreRaces
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ActiveEffectEntry
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.EffectAdjustmentDef
import com.grimlore.app.model.EffectChargeDef
import com.grimlore.app.model.EffectDef
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import org.junit.Assert.assertEquals
import org.junit.Test
import kotlinx.serialization.json.Json

class ActiveEffectsTest {

    private val rules = RulesDatabase(
        classes = CoreClasses.all.associateBy { it.id },
        archetypes = emptyMap(),
        classFeatures = emptyMap(),
        feats = emptyMap(),
        spells = emptyMap(),
        races = CoreRaces.all.associateBy { it.id },
        skills = emptyMap(),
        items = emptyMap(),
        mythicPaths = emptyMap(),
        mythicPowers = emptyMap(),
        effects = CoreEffects.all.associateBy { it.id },
    )

    private fun baseCharacter(
        activeEffects: List<ActiveEffectEntry> = emptyList(),
        smiteEvilActive: Boolean = false,
        levels: List<CharacterLevel> = listOf(CharacterLevel(level = 1, classId = "fighter")),
    ) = Character(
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
        levels = levels,
        activeEffects = activeEffects,
        smiteEvilActive = smiteEvilActive,
    )

    @Test
    fun `rage cascades ability score bonuses into HP, saves, and CMB`() {
        val barbarianLevels = listOf(CharacterLevel(level = 1, classId = "barbarian"))
        val withoutRage = computeCharacterSheet(baseCharacter(levels = barbarianLevels), rules)

        val withRage = computeCharacterSheet(
            baseCharacter(
                activeEffects = listOf(ActiveEffectEntry(id = "1", effectId = "rage", active = true)),
                levels = barbarianLevels,
            ),
            rules,
        )

        assertEquals(18, withRage.abilityScores[Ability.STR])
        assertEquals(18, withRage.abilityScores[Ability.CON])
        assertEquals(withoutRage.hitPoints + 2, withRage.hitPoints) // +4 CON = +2 modifier, x1 level
        assertEquals(withoutRage.savingThrows.getValue(SavingThrow.WILL) + 2, withRage.savingThrows.getValue(SavingThrow.WILL))
        assertEquals(withoutRage.combatManeuverBonus + 2, withRage.combatManeuverBonus) // +4 STR = +2 modifier
        assertEquals(withoutRage.armorClass.normal - 2, withRage.armorClass.normal)
        assertEquals(withoutRage.armorClass.touch - 2, withRage.armorClass.touch)
        assertEquals(withoutRage.armorClass.flatFooted - 2, withRage.armorClass.flatFooted)
    }

    @Test
    fun `inactive effect entries contribute nothing`() {
        val sheet = computeCharacterSheet(
            baseCharacter(
                activeEffects = listOf(ActiveEffectEntry(id = "1", effectId = "rage", active = false)),
            ),
            rules,
        )
        val baseline = computeCharacterSheet(baseCharacter(), rules)

        assertEquals(baseline.abilityScores[Ability.STR], sheet.abilityScores[Ability.STR])
        assertEquals(baseline.armorClass.normal, sheet.armorClass.normal)
    }

    @Test
    fun `mage armor bonus does not apply to touch AC`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(
                activeEffects = listOf(ActiveEffectEntry(id = "1", effectId = "mage_armor", active = true)),
            ),
            rules,
        )

        assertEquals(baseline.armorClass.normal + 4, sheet.armorClass.normal)
        assertEquals(baseline.armorClass.flatFooted + 4, sheet.armorClass.flatFooted)
        assertEquals(baseline.armorClass.touch, sheet.armorClass.touch)
    }

    @Test
    fun `custom effect applies arbitrary modifiers`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val sheet = computeCharacterSheet(
            baseCharacter(
                activeEffects = listOf(
                    ActiveEffectEntry(
                        id = "1",
                        customName = "Potion of Heroism",
                        customModifiers = listOf(
                            StatModifier(StatTarget.ATTACK, 2),
                            StatModifier(StatTarget.SAVE_WILL, 2),
                        ),
                        active = true,
                    ),
                ),
            ),
            rules,
        )

        assertEquals(2, sheet.activeEffectAttackBonus)
        assertEquals(baseline.savingThrows.getValue(SavingThrow.WILL) + 2, sheet.savingThrows.getValue(SavingThrow.WILL))
    }

    @Test
    fun `smite evil only applies with paladin levels and active toggle`() {
        val fighterWithToggleOn = computeCharacterSheet(baseCharacter(smiteEvilActive = true), rules)
        assertEquals(0, fighterWithToggleOn.smiteEvilAttackBonus)
        assertEquals(0, fighterWithToggleOn.smiteEvilDamageBonus)
        assertEquals(0, fighterWithToggleOn.smiteEvilAcBonus)

        val paladinLevels = (1..4).map { CharacterLevel(level = it, classId = "paladin") }

        val paladinToggleOff = computeCharacterSheet(baseCharacter(levels = paladinLevels), rules)
        assertEquals(0, paladinToggleOff.smiteEvilAttackBonus)

        val paladinToggleOn = computeCharacterSheet(
            baseCharacter(levels = paladinLevels, smiteEvilActive = true),
            rules,
        )
        assertEquals(0, paladinToggleOn.smiteEvilAttackBonus) // CHA 10 = +0 modifier
        assertEquals(4, paladinToggleOn.smiteEvilDamageBonus) // paladin level
        assertEquals(0, paladinToggleOn.smiteEvilAcBonus)
    }

    private fun paladinWithCharisma(charisma: Int, levels: Int) = Character(
        id = "paladin-divine-grace",
        name = "Test Paladin",
        alignment = Alignment.LAWFUL_GOOD,
        raceId = "human",
        baseAbilityScores = AbilityScores(
            mapOf(
                Ability.STR to 14, Ability.DEX to 12, Ability.CON to 14,
                Ability.INT to 10, Ability.WIS to 10, Ability.CHA to charisma,
            ),
        ),
        levels = (1..levels).map { CharacterLevel(level = it, classId = "paladin") },
    )

    @Test
    fun `divine grace adds Charisma to saves starting at paladin level 2, not level 1`() {
        val level1 = computeCharacterSheet(paladinWithCharisma(16, levels = 1), rules)
        val level1NoGrace = computeCharacterSheet(paladinWithCharisma(10, levels = 1), rules)
        // At level 1 (before Divine Grace), a +3 CHA modifier shouldn't appear in saves at all -
        // the two characters differ only in Charisma, so their saves should be identical.
        assertEquals(level1NoGrace.savingThrows.getValue(SavingThrow.FORTITUDE), level1.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(level1NoGrace.savingThrows.getValue(SavingThrow.WILL), level1.savingThrows.getValue(SavingThrow.WILL))

        val level2 = computeCharacterSheet(paladinWithCharisma(16, levels = 2), rules)
        val level2NoGrace = computeCharacterSheet(paladinWithCharisma(10, levels = 2), rules)
        // From level 2 on, the +3 CHA modifier (16 vs. 10) should show up on every save.
        assertEquals(level2NoGrace.savingThrows.getValue(SavingThrow.FORTITUDE) + 3, level2.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(level2NoGrace.savingThrows.getValue(SavingThrow.REFLEX) + 3, level2.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(level2NoGrace.savingThrows.getValue(SavingThrow.WILL) + 3, level2.savingThrows.getValue(SavingThrow.WILL))
    }

    @Test
    fun `ki speed and ki dodge apply their flat bonuses`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)

        val withKiSpeed = computeCharacterSheet(
            baseCharacter(activeEffects = listOf(ActiveEffectEntry(id = "1", effectId = "ki_speed", active = true))),
            rules,
        )
        assertEquals(baseline.speed + 20, withKiSpeed.speed)

        val withKiDodge = computeCharacterSheet(
            baseCharacter(activeEffects = listOf(ActiveEffectEntry(id = "1", effectId = "ki_dodge", active = true))),
            rules,
        )
        assertEquals(baseline.armorClass.normal + 4, withKiDodge.armorClass.normal)
        assertEquals(baseline.armorClass.touch + 4, withKiDodge.armorClass.touch)
        assertEquals(baseline.armorClass.flatFooted, withKiDodge.armorClass.flatFooted)
    }

    @Test
    fun `typed bonuses use Pathfinder stacking while dodge and circumstance stack`() {
        val sheet = computeCharacterSheet(
            baseCharacter(activeEffects = listOf(
                ActiveEffectEntry(
                    id = "typed",
                    customModifiers = listOf(
                        StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.MORALE),
                        StatModifier(StatTarget.ATTACK, 3, bonusType = BonusType.MORALE),
                        StatModifier(StatTarget.ATTACK, 2, bonusType = BonusType.LUCK),
                        StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.CIRCUMSTANCE),
                        StatModifier(StatTarget.ATTACK, 2, bonusType = BonusType.CIRCUMSTANCE),
                        StatModifier(StatTarget.ARMOR_CLASS, 1, bonusType = BonusType.DODGE),
                        StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.DODGE),
                    ),
                    active = true,
                ),
            )),
            rules,
        )

        assertEquals(8, sheet.activeEffectAttackBonus) // morale 3 + luck 2 + circumstances 1 + 2
        assertEquals(14, sheet.armorClass.normal) // base 11 + both dodge bonuses
    }

    @Test
    fun `conditional modifiers require their explicit context toggle`() {
        val fearWard = EffectDef(
            id = "fear_ward",
            name = "Fear Ward",
            modifiers = listOf(
                StatModifier(
                    StatTarget.SAVE_WILL,
                    4,
                    bonusType = BonusType.MORALE,
                    condition = ModifierCondition.AGAINST_FEAR,
                ),
            ),
        )
        val contextualRules = rules.copy(effects = rules.effects + (fearWard.id to fearWard))
        val baseline = computeCharacterSheet(baseCharacter(), contextualRules)
        val inactiveContext = computeCharacterSheet(
            baseCharacter(activeEffects = listOf(ActiveEffectEntry("ward", fearWard.id, active = true))),
            contextualRules,
        )
        val activeContext = computeCharacterSheet(
            baseCharacter(activeEffects = listOf(
                ActiveEffectEntry(
                    "ward",
                    fearWard.id,
                    active = true,
                    enabledConditions = setOf(ModifierCondition.AGAINST_FEAR),
                ),
            )),
            contextualRules,
        )

        assertEquals(baseline.savingThrows, inactiveContext.savingThrows)
        assertEquals(
            baseline.savingThrows.getValue(SavingThrow.WILL) + 4,
            activeContext.savingThrows.getValue(SavingThrow.WILL),
        )
    }

    @Test
    fun `greater magic weapon scales its enhancement bonus via adjustment`() {
        val sheet = computeCharacterSheet(
            baseCharacter(
                activeEffects = listOf(
                    ActiveEffectEntry(
                        id = "1",
                        effectId = "magic_weapon_greater",
                        active = true,
                        adjustments = mapOf("bonus" to 3),
                    ),
                ),
            ),
            rules,
        )
        val baseline = computeCharacterSheet(baseCharacter(), rules)

        assertEquals(baseline.activeEffectAttackBonus + 3, sheet.activeEffectAttackBonus)
    }

    @Test
    fun `protection from evil only applies when the Against evil context is enabled`() {
        val baseline = computeCharacterSheet(baseCharacter(), rules)
        val inactiveContext = computeCharacterSheet(
            baseCharacter(activeEffects = listOf(ActiveEffectEntry("1", "protection_from_evil", active = true))),
            rules,
        )
        val activeContext = computeCharacterSheet(
            baseCharacter(
                activeEffects = listOf(
                    ActiveEffectEntry(
                        "1",
                        "protection_from_evil",
                        active = true,
                        enabledConditions = setOf(ModifierCondition.AGAINST_EVIL),
                    ),
                ),
            ),
            rules,
        )

        assertEquals(baseline.armorClass.normal, inactiveContext.armorClass.normal)
        assertEquals(baseline.armorClass.normal + 2, activeContext.armorClass.normal)
        assertEquals(baseline.armorClass.touch + 2, activeContext.armorClass.touch)
        assertEquals(baseline.armorClass.flatFooted + 2, activeContext.armorClass.flatFooted)
        assertEquals(
            baseline.savingThrows.getValue(SavingThrow.FORTITUDE) + 2,
            activeContext.savingThrows.getValue(SavingThrow.FORTITUDE),
        )
    }

    @Test
    fun `protection from law is scoped to the Against lawful context, not evil`() {
        val activeAgainstEvilOnly = computeCharacterSheet(
            baseCharacter(
                activeEffects = listOf(
                    ActiveEffectEntry(
                        "1",
                        "protection_from_law",
                        active = true,
                        enabledConditions = setOf(ModifierCondition.AGAINST_EVIL),
                    ),
                ),
            ),
            rules,
        )
        val activeAgainstLawful = computeCharacterSheet(
            baseCharacter(
                activeEffects = listOf(
                    ActiveEffectEntry(
                        "1",
                        "protection_from_law",
                        active = true,
                        enabledConditions = setOf(ModifierCondition.AGAINST_LAWFUL),
                    ),
                ),
            ),
            rules,
        )
        val baseline = computeCharacterSheet(baseCharacter(), rules)

        assertEquals(baseline.armorClass.normal, activeAgainstEvilOnly.armorClass.normal)
        assertEquals(baseline.armorClass.normal + 2, activeAgainstLawful.armorClass.normal)
    }

    @Test
    fun `effect adjustments replace and clamp linked modifier amounts`() {
        val scalable = EffectDef(
            id = "scalable",
            name = "Scalable",
            modifiers = listOf(StatModifier(StatTarget.ATTACK, 1, adjustmentId = "bonus")),
            adjustments = listOf(EffectAdjustmentDef("bonus", "Bonus", 1, 1, 5)),
        )
        val adjustedRules = rules.copy(effects = rules.effects + (scalable.id to scalable))
        val entry = createActiveEffectEntry("scaled", scalable)
        val defaultSheet = computeCharacterSheet(baseCharacter(activeEffects = listOf(entry)), adjustedRules)
        val raisedSheet = computeCharacterSheet(
            baseCharacter(activeEffects = listOf(setEffectAdjustment(entry, scalable, "bonus", 99))),
            adjustedRules,
        )

        assertEquals(1, defaultSheet.activeEffectAttackBonus)
        assertEquals(5, raisedSheet.activeEffectAttackBonus)
    }

    @Test
    fun `charge tracking consumes to zero and resets without changing the effect toggle`() {
        val charged = EffectDef(
            id = "charged",
            name = "Charged",
            charges = EffectChargeDef(name = "Uses", maximum = 3, costPerUse = 2),
        )
        val entry = createActiveEffectEntry("charge-entry", charged)
        val once = consumeEffectCharge(entry, charged)
        val twice = consumeEffectCharge(once, charged)

        assertEquals(3, entry.chargesRemaining)
        assertEquals(1, once.chargesRemaining)
        assertEquals(0, twice.chargesRemaining)
        assertEquals(true, twice.active)
        assertEquals(3, resetEffectCharges(twice).chargesRemaining)
    }

    @Test
    fun `legacy active effect JSON receives backward compatible defaults`() {
        val entry = Json.decodeFromString<ActiveEffectEntry>(
            """{"id":"legacy","effectId":"bless","active":true}""",
        )

        assertEquals(emptySet<ModifierCondition>(), entry.enabledConditions)
        assertEquals(emptyMap<String, Int>(), entry.adjustments)
        assertEquals(null, entry.chargesRemaining)
        assertEquals(null, entry.chargesMaximum)
    }
}

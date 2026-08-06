package com.grimlore.app.content

import com.grimlore.app.engine.computeCharacterSheet
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ActiveEffectEntry
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.EnergyType
import com.grimlore.app.model.EquipmentEntry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies the DR/energy-resistance mechanical wiring newly added to Core spells, Bloodrager
 * bloodline powers, a Monk (Unchained) ki power, and a handful of Core magic items - previously
 * all flavor-text only (see [CoreEffects]'s resist/protection/righteous-might variants, and the
 * modifiers added directly in BloodragerBloodlines.kt/BloodragerClass.kt/CoreMagicItems.kt/
 * UltimateEquipmentSpecificArmorAndShields.kt).
 *
 * Base-class DR (Barbarian, Bloodrager, Fighter Armor Mastery, Monk Perfect Self, both chained and
 * unchained) turned out to already be correctly wired in `CharacterSheetEngine.kt` via dedicated
 * regex/exact-id matching (`BARBARIAN_DR_FEATURE`, `BLOODRAGER_DR_FEATURE`, the
 * `fighter_armor_mastery`/`monk_perfect_self` checks) - not discovered until a first pass at adding
 * `modifiers` directly to those `ClassFeatureDef`s duplicated it and, for Fighter's correctly
 * *conditional* (armor/shield equipped) Armor Mastery, actively conflicted with the real behavior
 * (see `CoreFighterBarbarianMechanicsTest`). That duplicate work was reverted; this file covers only
 * what was genuinely unwired.
 */
class DamageReductionResistanceWiringTest {
    private val rules = defaultRulesDatabase()

    private fun scores() = AbilityScores(
        mapOf(
            Ability.STR to 16, Ability.DEX to 12, Ability.CON to 14,
            Ability.INT to 10, Ability.WIS to 10, Ability.CHA to 14,
        ),
    )

    private fun characterAt(
        classId: String,
        levels: Int,
        equipment: List<EquipmentEntry> = emptyList(),
        activeEffects: List<ActiveEffectEntry> = emptyList(),
        levelSelections: Map<Int, Map<String, Map<String, Int>>> = emptyMap(),
    ): Character {
        val levelsList = (1..levels).map { lvl ->
            CharacterLevel(level = lvl, classId = classId, selections = levelSelections[lvl].orEmpty())
        }
        return Character(
            id = "dr-test",
            name = "Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = scores(),
            levels = levelsList,
            equipment = equipment,
            activeEffects = activeEffects,
        )
    }

    // --- Spells (CoreEffects.kt) ---

    @Test
    fun `resist energy applies to only the activated energy-type variant`() {
        val sheet = computeCharacterSheet(
            characterAt("wizard", 1, activeEffects = listOf(ActiveEffectEntry(id = "1", effectId = "resist_energy_fire", active = true))),
            rules,
        )
        assertEquals(10, sheet.energyResistances[EnergyType.FIRE])
        assertEquals(null, sheet.energyResistances[EnergyType.COLD])
    }

    @Test
    fun `resist energy scales via its adjustment`() {
        val sheet = computeCharacterSheet(
            characterAt(
                "wizard", 1,
                activeEffects = listOf(
                    ActiveEffectEntry(id = "1", effectId = "resist_energy_acid", active = true, adjustments = mapOf("amount" to 30)),
                ),
            ),
            rules,
        )
        assertEquals(30, sheet.energyResistances[EnergyType.ACID])
    }

    @Test
    fun `stoneskin grants DR 10 adamantine via the same-id auto-matched effect`() {
        val sheet = computeCharacterSheet(
            characterAt("wizard", 1, activeEffects = listOf(ActiveEffectEntry(id = "1", effectId = "stoneskin", active = true))),
            rules,
        )
        assertEquals(listOf(com.grimlore.app.model.DamageReduction(10, "adamantine")), sheet.damageReductions)
    }

    @Test
    fun `righteous might grants DR bypassed by the opposite of the caster's alignment`() {
        val goodCaster = computeCharacterSheet(
            characterAt("cleric", 1, activeEffects = listOf(ActiveEffectEntry(id = "1", effectId = "righteous_might_good_caster", active = true))),
            rules,
        )
        assertEquals(listOf(com.grimlore.app.model.DamageReduction(5, "evil")), goodCaster.damageReductions)

        val evilCaster = computeCharacterSheet(
            characterAt("cleric", 1, activeEffects = listOf(ActiveEffectEntry(id = "1", effectId = "righteous_might_evil_caster", active = true))),
            rules,
        )
        assertEquals(listOf(com.grimlore.app.model.DamageReduction(5, "good")), evilCaster.damageReductions)
    }

    @Test
    fun `protection from energy tracks an absorption pool instead of a flat resistance`() {
        val entry = ActiveEffectEntry(id = "1", effectId = "protection_from_energy_cold", active = true)
        val sheet = computeCharacterSheet(characterAt("wizard", 1, activeEffects = listOf(entry)), rules)

        assertEquals(null, sheet.energyResistances[EnergyType.COLD])
        assertEquals(emptyList<com.grimlore.app.model.DamageReduction>(), sheet.damageReductions)
        val effect = rules.effects.getValue("protection_from_energy_cold")
        assertEquals(120, effect.charges?.maximum)
    }

    // --- Bloodrager bloodline powers (BloodragerBloodlines.kt) ---

    @Test
    fun `fey apotheosis is a constant bloodline capstone independent of bloodrage`() {
        val sheet = computeCharacterSheet(
            characterAt(
                "bloodrager", 20,
                levelSelections = mapOf(1 to mapOf(BloodragerBloodlines.BLOODLINE_SELECTION to mapOf("bloodrager_bloodline_fey" to 1))),
            ),
            rules,
        )
        assertTrue(sheet.damageReductions.contains(com.grimlore.app.model.DamageReduction(10, "cold iron")))
    }

    @Test
    fun `infernal resistance only applies while bloodraging`() {
        val notRaging = computeCharacterSheet(
            characterAt(
                "bloodrager", 4,
                levelSelections = mapOf(1 to mapOf(BloodragerBloodlines.BLOODLINE_SELECTION to mapOf("bloodrager_bloodline_infernal" to 1))),
            ),
            rules,
        )
        assertEquals(null, notRaging.energyResistances[EnergyType.FIRE])

        val raging = computeCharacterSheet(
            characterAt(
                "bloodrager", 4,
                levelSelections = mapOf(1 to mapOf(BloodragerBloodlines.BLOODLINE_SELECTION to mapOf("bloodrager_bloodline_infernal" to 1))),
                activeEffects = listOf(ActiveEffectEntry(id = "br", effectId = BloodragerClass.BLOODRAGE_EFFECT_ID, active = true)),
            ),
            rules,
        )
        assertEquals(5, raging.energyResistances[EnergyType.FIRE])
    }

    @Test
    fun `draconic resistance is a manually toggled variant since dragon type is a player choice`() {
        val sheet = computeCharacterSheet(
            characterAt(
                "bloodrager", 4,
                levelSelections = mapOf(1 to mapOf(BloodragerBloodlines.BLOODLINE_SELECTION to mapOf("bloodrager_bloodline_draconic" to 1))),
                activeEffects = listOf(
                    ActiveEffectEntry(id = "br", effectId = BloodragerClass.BLOODRAGE_EFFECT_ID, active = true),
                    ActiveEffectEntry(id = "dr", effectId = "bloodrager_draconic_resistance_cold", active = true),
                ),
            ),
            rules,
        )
        assertEquals(5, sheet.energyResistances[EnergyType.COLD])
    }

    // --- Unchained Monk ki power ---

    @Test
    fun `diamond resilience ki power is manually addable as a standalone toggle`() {
        val sheet = computeCharacterSheet(
            characterAt(
                "monk_unchained", 12,
                activeEffects = listOf(ActiveEffectEntry(id = "1", effectId = "monk_unchained_diamond_resilience", active = true)),
            ),
            rules,
        )
        assertTrue(sheet.damageReductions.contains(com.grimlore.app.model.DamageReduction(2, "-")))
    }

    // --- Magic items ---

    @Test
    fun `adamantine breastplate grants DR 2 when equipped`() {
        val sheet = computeCharacterSheet(
            characterAt("fighter", 1, equipment = listOf(EquipmentEntry(magicItemId = "ue_adamantine_breastplate", equipped = true))),
            rules,
        )
        assertEquals(listOf(com.grimlore.app.model.DamageReduction(2, "-")), sheet.damageReductions)
    }

    @Test
    fun `unequipped adamantine armor grants nothing`() {
        val sheet = computeCharacterSheet(
            characterAt("fighter", 1, equipment = listOf(EquipmentEntry(magicItemId = "ue_adamantine_breastplate", equipped = false))),
            rules,
        )
        assertEquals(emptyList<com.grimlore.app.model.DamageReduction>(), sheet.damageReductions)
    }

    @Test
    fun `energy resistance armor ability reuses the Resist Energy toggle effects`() {
        val sheet = computeCharacterSheet(
            characterAt(
                "fighter", 1,
                equipment = listOf(EquipmentEntry(magicItemId = "energy_resistance_greater", equipped = true)),
                activeEffects = listOf(
                    ActiveEffectEntry(id = "1", effectId = "resist_energy_sonic", active = true, adjustments = mapOf("amount" to 30)),
                ),
            ),
            rules,
        )
        assertEquals(30, sheet.energyResistances[EnergyType.SONIC])
    }
}

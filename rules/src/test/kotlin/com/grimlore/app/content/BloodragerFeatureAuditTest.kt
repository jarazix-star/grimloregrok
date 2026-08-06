package com.grimlore.app.content

import com.grimlore.app.engine.computeCharacterSheet
import com.grimlore.app.engine.computeTrackedResourceDefinitions
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ActiveEffectEntry
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.CasterType
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BloodragerFeatureAuditTest {
    private val rules = defaultRulesDatabase()

    private fun scores() = AbilityScores(
        mapOf(
            Ability.STR to 16, Ability.DEX to 12, Ability.CON to 14,
            Ability.INT to 10, Ability.WIS to 10, Ability.CHA to 14,
        ),
    )

    @Test
    fun `all core class feature ids have defs`() {
        val cls = rules.classes.getValue("bloodrager")
        val ids = cls.classFeaturesByLevel.values.flatten().distinct()
        val missing = ids.filter { it !in rules.classFeatures }
        assertTrue("missing defs: $missing", missing.isEmpty())
    }

    @Test
    fun `class table covers every Paizo core feature`() {
        val cls = rules.classes.getValue("bloodrager")
        val all = cls.classFeaturesByLevel.values.flatten().toSet()
        val expected = listOf(
            "bloodrager_bloodline", "bloodrager_bloodline_power", "bloodrager_bloodrage",
            "bloodrager_fast_movement", "bloodrager_uncanny_dodge", "bloodrager_blood_sanctuary",
            "bloodrager_blood_casting", "bloodrager_eschew_materials", "bloodrager_spellcasting",
            "bloodrager_improved_uncanny_dodge", "bloodrager_bloodline_bonus_feat",
            "bloodrager_bloodline_spell", "bloodrager_damage_reduction_1",
            "bloodrager_greater_bloodrage", "bloodrager_indomitable_will",
            "bloodrager_tireless_bloodrage", "bloodrager_mighty_bloodrage",
            "bloodrager_empowered_bloodrage",
        )
        expected.forEach { id ->
            assertTrue("expected $id on class table", id in all)
        }
    }

    @Test
    fun `all bloodline bonus spells exist in spell corpus`() {
        val missing = mutableListOf<String>()
        BloodragerBloodlines.specs.forEach { spec ->
            spec.bonusSpells.forEach { (lvl, spell) ->
                if (spell !in rules.spells) missing += "${spec.key}@$lvl=$spell"
            }
        }
        assertTrue("missing spells: $missing", missing.isEmpty())
    }

    @Test
    fun `bloodline spells appear in known spells at thresholds`() {
        val levels = (1..16).map { lvl ->
            if (lvl == 1) {
                CharacterLevel(
                    1, "bloodrager",
                    selections = mapOf(
                        BloodragerBloodlines.BLOODLINE_SELECTION to mapOf(
                            "bloodrager_bloodline_abyssal" to 1,
                        ),
                    ),
                )
            } else {
                CharacterLevel(lvl, "bloodrager")
            }
        }
        val c = Character(
            id = "audit", name = "A", alignment = Alignment.CHAOTIC_NEUTRAL, raceId = "human",
            baseAbilityScores = scores(),
            levels = levels,
        )
        val sheet = computeCharacterSheet(c, rules)
        val casting = sheet.spellcastingByClass["bloodrager"]
        assertNotNull(casting)
        val known = casting!!.knownSpells
        assertTrue("expected ray_of_enfeeblement in $known", "ray_of_enfeeblement" in known)
        assertTrue("expected bulls_strength in $known", "bulls_strength" in known)
        assertTrue("expected rage in $known", "rage" in known)
        assertTrue("expected stoneskin in $known", "stoneskin" in known)
    }

    @Test
    fun `empowered bloodrage alternate capstone registered`() {
        assertTrue(rules.classFeatures.containsKey("bloodrager_empowered_bloodrage"))
        assertTrue(rules.selectableOptions.containsKey(BloodragerClass.EMPOWERED_BLOODRAGE_OPTION))
        assertEquals(6, BloodragerClass.spellsKnownByLevel.getValue(20)[1])
        assertEquals(5, BloodragerClass.spellsKnownByLevel.getValue(20)[4])
    }

    @Test
    fun `spells known progression and casting basics`() {
        val cls = rules.classes.getValue("bloodrager")
        assertTrue(cls.spellsPerDayTable.isNotEmpty())
        assertEquals(CasterType.SPONTANEOUS, cls.casterType)
        assertEquals(Ability.CHA, cls.spellcastingAbility)
        assertEquals(10, cls.hitDie)
        assertEquals(4, cls.skillPointsPerLevel)
    }

    @Test
    fun `greater bloodrage free spell pool and bloodrage scales`() {
        val levels = (1..11).map { lvl ->
            if (lvl == 1) {
                CharacterLevel(
                    1, "bloodrager",
                    selections = mapOf(
                        BloodragerBloodlines.BLOODLINE_SELECTION to mapOf(
                            "bloodrager_bloodline_abyssal" to 1,
                        ),
                    ),
                )
            } else CharacterLevel(lvl, "bloodrager")
        }
        val c = Character(
            id = "g", name = "G", alignment = Alignment.CHAOTIC_NEUTRAL, raceId = "human",
            baseAbilityScores = scores(),
            levels = levels,
            activeEffects = listOf(
                ActiveEffectEntry(id = "br", effectId = BloodragerClass.BLOODRAGE_EFFECT_ID, active = true),
            ),
        )
        val sheet = computeCharacterSheet(c, rules)
        assertEquals(22, sheet.abilityScores[Ability.STR]) // 16+6 greater
        val pools = computeTrackedResourceDefinitions(c, sheet, rules)
        assertTrue(pools.any { it.id == "bloodrager_rage_free_spell" && it.maximum == 1 })
    }

    @Test
    fun `eschew materials granted at 4th`() {
        val levels = (1..4).map { lvl ->
            if (lvl == 1) {
                CharacterLevel(
                    1, "bloodrager",
                    selections = mapOf(
                        BloodragerBloodlines.BLOODLINE_SELECTION to mapOf(
                            "bloodrager_bloodline_abyssal" to 1,
                        ),
                    ),
                )
            } else CharacterLevel(lvl, "bloodrager")
        }
        val c = Character(
            id = "e", name = "E", alignment = Alignment.CHAOTIC_NEUTRAL, raceId = "human",
            baseAbilityScores = scores(),
            levels = levels,
        )
        val sheet = computeCharacterSheet(c, rules)
        assertTrue("bloodrager_eschew_materials" in sheet.classFeatures)
        assertTrue("eschew_materials" in sheet.feats)
    }

    @Test
    fun `shadow_step exists for kyton bloodline`() {
        assertNotNull(rules.spells["shadow_step"])
        assertEquals(4, rules.spells.getValue("shadow_step").levelsByClass["bloodrager"])
    }

    @Test
    fun `twenty three paizo bloodlines fully powered`() {
        assertEquals(23, BloodragerBloodlines.specs.size)
        BloodragerBloodlines.specs.forEach { spec ->
            assertEquals(6, spec.powers.size)
            assertTrue(spec.bonusFeatIds.isNotEmpty())
            assertEquals(4, spec.bonusSpells.size)
        }
    }
}

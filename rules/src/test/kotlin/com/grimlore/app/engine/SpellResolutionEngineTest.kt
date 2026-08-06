package com.grimlore.app.engine

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.PreparedSpellEntry
import com.grimlore.app.model.SpellcastingState
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.MythicTierChoice
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import com.grimlore.app.model.SpellAttackType

class SpellResolutionEngineTest {
    @Test
    fun `touch attack spells expose a typed roll requirement`() {
        assertEquals(SpellAttackType.RANGED_TOUCH, spellAttackType(rules.spells.getValue("acid_arrow")))
        assertEquals(SpellAttackType.RANGED_TOUCH, spellAttackType(rules.spells.getValue("scorching_ray")))
        assertEquals(null, spellAttackType(rules.spells.getValue("fireball")))
    }

    private val rules = defaultRulesDatabase()

    @Test
    fun `per level damage observes caster level and dice cap`() {
        val fireball = rules.spells.getValue("fireball")
        assertEquals("5d6", computeSpellDice(fireball, 5).single().expression)
        assertEquals("10d6", computeSpellDice(fireball, 15).single().expression)
        assertEquals("15d6", computeSpellDice(rules.spells.getValue("cone_of_cold"), 18).single().expression)
        assertEquals("40d6", computeSpellDice(rules.spells.getValue("disintegrate"), 20).single().expression)
    }

    @Test
    fun `flat caster level bonus and healing are bounded`() {
        val cure = computeSpellDice(rules.spells.getValue("cure_light_wounds"), 12).single()
        assertEquals("1d8+5", cure.expression)
        assertEquals("healing", cure.kind)
        assertEquals("damage to undead", cure.note)
    }

    @Test
    fun `multi projectile spells expose roll ready instances`() {
        assertEquals("5 × (1d4+1)", computeSpellDice(rules.spells.getValue("magic_missile"), 9).single().expression)
        assertEquals("3 × (4d6)", computeSpellDice(rules.spells.getValue("scorching_ray"), 11).single().expression)
        assertEquals("4 × (2d4)", computeSpellDice(rules.spells.getValue("acid_arrow"), 9).single().expression)
        val chain = computeSpellDice(rules.spells.getValue("chain_lightning"), 12)
        assertEquals("12d6", chain[0].expression)
        assertEquals("12 × (6d6)", chain[1].expression)
    }

    @Test
    fun `character sheet publishes class specific CL DC and damage`() {
        val character = Character(
            id = "resolution-caster",
            name = "Resolution Caster",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { if (it == Ability.INT) 18 else 10 }),
            levels = (1..5).map { CharacterLevel(it, "wizard") },
            spellcasting = mapOf(
                "wizard" to SpellcastingState(
                    spellbook = setOf("fireball"),
                    preparedSpells = listOf(PreparedSpellEntry("fireball-prepared", "fireball")),
                    casterLevelAdjustment = 3,
                    spellDcAdjustment = 2,
                ),
            ),
        )
        val sheet = computeCharacterSheet(character, rules)
        val resolution = sheet.spellResolutions.single { it.spellId == "fireball" }

        assertEquals(8, resolution.casterLevel)
        assertEquals(19, resolution.saveDc)
        assertEquals("8d6", resolution.dice.single().expression)
        assertTrue("fireball" in sheet.spellsKnownOrPrepared)
    }

    @Test
    fun `healing domain empowers cure spell healing at sixth level`() {
        val character = Character(
            id = "healing-domain-caster",
            name = "Healing Domain Caster",
            alignment = Alignment.NEUTRAL_GOOD,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { if (it == Ability.WIS) 18 else 10 }),
            levels = (1..6).map { level ->
                CharacterLevel(
                    level,
                    "cleric",
                    selections = if (level == 1) mapOf("cleric_domain" to mapOf("domain_healing" to 1)) else emptyMap(),
                )
            },
            spellcasting = mapOf(
                "cleric" to SpellcastingState(
                    preparedSpells = listOf(PreparedSpellEntry("cure-prepared", "cure_serious_wounds")),
                ),
            ),
        )
        val cure = computeCharacterSheet(character, rules).spellResolutions
            .single { it.classId == "cleric" && it.spellId == "cure_serious_wounds" }
            .dice.single()

        assertEquals("3d8+6", cure.expression)
        assertEquals("(3d8+6) × 3/2", cure.displayExpression)
        assertEquals(3, cure.resultMultiplierNumerator)
        assertEquals(2, cure.resultMultiplierDenominator)
        assertTrue("Healer's Blessing" in cure.note)
    }

    @Test
    fun `mythic spell dice replace ordinary expressions and preserve augment scaling`() {
        val fireball = rules.spells.getValue("fireball")
        val upgrade = rules.mythicSpells.getValue("fireball")

        assertEquals("10d10", computeMythicSpellDice(fireball, upgrade, 15, 6).single().expression)
        assertEquals("15d10", computeMythicSpellDice(fireball, upgrade, 15, 6, augmented = true).single().expression)
        val missiles = computeMythicSpellDice(
            rules.spells.getValue("magic_missile"),
            rules.mythicSpells.getValue("magic_missile"),
            9,
            4,
        ).single()
        assertEquals(5, missiles.instances)
        assertEquals("2d4+1", missiles.singleExpression)
        assertEquals(
            10,
            computeMythicSpellDice(
                rules.spells.getValue("magic_missile"),
                rules.mythicSpells.getValue("magic_missile"),
                9,
                4,
                augmented = true,
            ).single().instances,
        )
        assertEquals(
            listOf("2d10", "6d10"),
            computeMythicSpellDice(
                rules.spells.getValue("meteor_swarm"),
                rules.mythicSpells.getValue("meteor_swarm"),
                20,
                10,
            ).map { it.expression },
        )
        assertTrue(
            computeMythicSpellDice(
                rules.spells.getValue("disintegrate"),
                rules.mythicSpells.getValue("disintegrate"),
                20,
                6,
                augmented = true,
            ).all { it.instances == 2 },
        )
        assertEquals(
            "225",
            computeMythicSpellDice(
                rules.spells.getValue("heal"),
                rules.mythicSpells.getValue("heal"),
                20,
                6,
            ).single().expression,
        )
    }

    @Test
    fun `spell focus family and penetration publish executable spell numbers`() {
        val levels = (1..5).map { level ->
            CharacterLevel(
                level,
                "wizard",
                featChoices = when (level) {
                    1 -> listOf(FeatChoice(FeatSlotType.REGULAR, "spell_focus", "spell_school_evocation"))
                    3 -> listOf(FeatChoice(FeatSlotType.REGULAR, "greater_spell_focus", "spell_school_evocation"))
                    5 -> listOf(
                        FeatChoice(FeatSlotType.REGULAR, "spell_penetration"),
                        FeatChoice(FeatSlotType.BONUS, "greater_spell_penetration"),
                    )
                    else -> emptyList()
                },
            )
        }
        val tiers = (1..4).map { tier ->
            MythicTierChoice(
                tier,
                "archmage",
                mythicFeatChoice = if (tier == 1) "mythic_spell_focus" else if (tier == 3) "mythic_spell_penetration" else null,
                mythicFeatOptionId = if (tier == 1) "spell_school_evocation" else null,
            )
        }
        val character = Character(
            id = "mythic-spell-numbers",
            name = "Mythic Spell Numbers",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { if (it == Ability.INT) 18 else 10 }),
            levels = levels,
            mythicTiers = tiers,
            spellcasting = mapOf(
                "wizard" to SpellcastingState(
                    spellbook = setOf("fireball"),
                    preparedSpells = listOf(PreparedSpellEntry("fireball-prepared", "fireball")),
                ),
            ),
        )
        val resolution = computeCharacterSheet(character, rules).spellResolutions.single { it.spellId == "fireball" }

        // Base 10 + level 3 + Int 4 = 17; Spell Focus + Greater are each doubled by Mythic Spell Focus.
        assertEquals(21, resolution.saveDc)
        // CL 5 + ordinary Spell Penetration 4 + full tier 4 (Greater is present).
        assertEquals(13, resolution.spellResistanceCheckBonus)
        assertEquals("5d10", resolution.mythicDice.single().expression)
    }

    @Test
    fun `mythic corpus publishes a broad set of roll ready upgrades`() {
        val resolved = rules.mythicSpells.values.mapNotNull { upgrade ->
            val spell = rules.spells[upgrade.spellId] ?: return@mapNotNull null
            computeMythicSpellDice(spell, upgrade, casterLevel = 15, mythicTier = 6)
                .takeIf { it.isNotEmpty() }
                ?.let { spell.id to it }
        }
        println("MYTHIC_SPELL_DICE_COVERAGE=${resolved.size}/${rules.mythicSpells.size}")
        assertTrue("expected broad mythic spell dice coverage, got ${resolved.size}", resolved.size >= 30)
        assertTrue(resolved.all { (_, dice) ->
            dice.all { (it.diceCount > 0 && it.dieSides > 0) || it.flatBonus > 0 }
        })
    }

    @Test
    fun `corpus compiler only emits usable positive dice`() {
        val resolved = rules.spells.values.mapNotNull { spell ->
            computeSpellDice(spell, 10).takeIf { it.isNotEmpty() }?.let { spell.id to it }
        }
        assertTrue("expected broad damage coverage, got ${resolved.size}", resolved.size >= 60)
        assertTrue(resolved.all { (_, dice) ->
            dice.all { it.diceCount > 0 && it.dieSides > 0 && it.instances > 0 }
        })
    }
}

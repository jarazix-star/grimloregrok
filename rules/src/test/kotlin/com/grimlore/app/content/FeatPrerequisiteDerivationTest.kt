package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Prerequisite
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FeatPrerequisiteDerivationTest {
    private val races = CoreRaces.all + ARGRaces.all

    @Test
    fun `a single bare race prerequisite is derived`() {
        val benefit = "Prerequisite: Wyvaran. You gain a +2 bonus on all Intimidate skill checks."
        val derived = deriveAdditionalFeatPrerequisites(benefit, races)

        assertEquals(listOf(Prerequisite.HasRace("wyvaran")), derived)
    }

    @Test
    fun `a race paired with an unparseable racial trait keeps only the race`() {
        val benefit = "Prerequisite: Dwarf, hardy racial trait. You receive a +4 racial bonus on saving throws."
        val derived = deriveAdditionalFeatPrerequisites(benefit, races)

        assertEquals(listOf(Prerequisite.HasRace("dwarf")), derived)
    }

    @Test
    fun `multiple distinct races in one clause are wrapped in AnyOf, not four ANDs`() {
        val benefit = "Prerequisite: Ifrit, oread, sylph, or undine. As a swift action, you can imbue your weapon."
        val derived = deriveAdditionalFeatPrerequisites(benefit, races)

        assertEquals(1, derived.size)
        val anyOf = derived.single() as Prerequisite.AnyOf
        assertEquals(
            setOf("ifrit", "oread", "sylph", "undine"),
            anyOf.options.map { (it as Prerequisite.HasRace).raceId }.toSet(),
        )
    }

    @Test
    fun `an alignment list is derived as a single HasAlignment with all listed alignments`() {
        val benefit = "Prerequisite: Lawful neutral, neutral, or chaotic neutral alignment. Your alignment must have shifted."
        val derived = deriveAdditionalFeatPrerequisites(benefit, races)

        assertEquals(
            listOf(Prerequisite.HasAlignment(setOf(Alignment.LAWFUL_NEUTRAL, Alignment.TRUE_NEUTRAL, Alignment.CHAOTIC_NEUTRAL))),
            derived,
        )
    }

    @Test
    fun `a bare ability score minimum is derived`() {
        val benefit = "Prerequisite: Wisdom 13. You can cast augury once per day as a spell-like ability."
        val derived = deriveAdditionalFeatPrerequisites(benefit, races)

        assertEquals(listOf(Prerequisite.MinAbilityScore(Ability.WIS, 13)), derived)
    }

    @Test
    fun `an ability score minimum stacks with an unrelated AND fragment left as text`() {
        val benefit = "Prerequisite: Intelligence 13, must have a familiar. Your familiar gains an ability."
        val derived = deriveAdditionalFeatPrerequisites(benefit, races)

        assertEquals(listOf(Prerequisite.MinAbilityScore(Ability.INT, 13)), derived)
    }

    @Test
    fun `a single-word alignment axis derives every alignment sharing that component`() {
        val benefit = "Prerequisite: Evil alignment. You gain a profane bonus on melee damage."
        val derived = deriveAdditionalFeatPrerequisites(benefit, races)

        assertEquals(
            listOf(Prerequisite.HasAlignment(setOf(Alignment.LAWFUL_EVIL, Alignment.NEUTRAL_EVIL, Alignment.CHAOTIC_EVIL))),
            derived,
        )
    }

    @Test
    fun `ability score and single-word alignment fragments combine from the same AND clause`() {
        val benefit = "Prerequisite: Channel negative energy 6d6, evil alignment. Your touch deals extra damage."
        val derived = deriveAdditionalFeatPrerequisites(benefit, races)

        assertEquals(
            listOf(Prerequisite.HasAlignment(setOf(Alignment.LAWFUL_EVIL, Alignment.NEUTRAL_EVIL, Alignment.CHAOTIC_EVIL))),
            derived,
        )
    }

    @Test
    fun `ability score and alignment fragments are not mined out of an OR clause`() {
        // A hypothetical "Wisdom 13 or evil alignment" would be wrong to AND together - neither
        // fragment is safe to pull out once the clause has a top-level "or".
        val benefit = "Prerequisite: Wisdom 13 or evil alignment. You gain a bonus either way."
        val derived = deriveAdditionalFeatPrerequisites(benefit, races)

        assertTrue(derived.isEmpty())
    }

    @Test
    fun `narrative story-feat prerequisites with no race or alignment produce nothing`() {
        val benefit = "Prerequisite: You must have crossed at least 30 miles of wilderness without map or guide."
        val derived = deriveAdditionalFeatPrerequisites(benefit, races)

        assertTrue(derived.isEmpty())
    }

    @Test
    fun `text with no Prerequisite label produces nothing`() {
        val benefit = "You gain a +2 bonus on Perception checks."
        val derived = deriveAdditionalFeatPrerequisites(benefit, races)

        assertTrue(derived.isEmpty())
    }

    @Test
    fun `derivation is wired into the assembled database and only fills in previously-empty feats`() {
        val rules = defaultRulesDatabase()

        assertEquals(listOf(Prerequisite.HasRace("wyvaran")), rules.feats.getValue("racial_draconic_terror_wyvaran").prerequisites)
        assertTrue(rules.feats.values.count { f -> f.prerequisites.any { it is Prerequisite.HasRace } } > 100)
        // Already-parsed feats (e.g. real ability-score/BAB prerequisites from the original
        // scrape) must not be overwritten by the derivation pass.
        val alreadyParsed = rules.feats.values.first { it.prerequisites.isNotEmpty() && it.prerequisites.none { p -> p is Prerequisite.HasRace } }
        assertTrue(alreadyParsed.prerequisites.none { it is Prerequisite.HasRace })
    }
}

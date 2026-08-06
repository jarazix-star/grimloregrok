package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PcgenMajorOptionCatalogTest {
    @Test
    fun `generated major option catalog has the audited family populations`() {
        assertEquals(
            mapOf(
                "alchemist_discovery" to 125,
                "alchemist_grand_discovery" to 6,
                "arcanist_exploit" to 29,
                "arcanist_greater_exploit" to 17,
                "domain" to 143,
                "oracle_mystery" to 17,
                "oracle_revelation" to 168,
                "rage_power" to 169,
                "rogue_advanced_talent" to 35,
                "rogue_talent" to 82,
                "witch_grand_hex" to 8,
                "witch_hex" to 63,
                "witch_major_hex" to 16,
            ),
            PcgenMajorOptionCatalog.countsByFamily,
        )
        assertEquals(878, PcgenMajorOptionCatalog.catalog.entries.size)
        assertEquals(878, PcgenMajorOptionCatalog.catalog.entries.map { it.id }.toSet().size)
        assertTrue(PcgenMajorOptionCatalog.catalog.entries.all { it.sourceHash.length == 64 })
    }

    @Test
    fun `generated revelations point to installed mysteries and domains retain spell lists`() {
        val rules = defaultRulesDatabase()
        val generatedRevelations = PcgenMajorOptionCatalog.catalog.entries.filter { it.family == "oracle_revelation" }
        assertTrue(generatedRevelations.all { it.parentOptionId in rules.selectableOptions })
        val generatedMysteries = PcgenMajorOptionCatalog.catalog.entries.filter { it.family == "oracle_mystery" }
        assertTrue(generatedMysteries.all { it.grantedSpellsByLevel.size + it.unresolvedGrantedSpellsByLevel.size == 9 })

        val generatedDomains = PcgenMajorOptionCatalog.catalog.entries.filter { it.family == "domain" }
        assertTrue(generatedDomains.all { it.grantedSpellsByLevel.isNotEmpty() })
        assertTrue(generatedDomains.sumOf { it.grantedSpellsByLevel.size + it.unresolvedGrantedSpellsByLevel.size } >= 1_100)
    }

    @Test
    fun `reviewed definitions override generated records and tier gates remain executable`() {
        val rules = defaultRulesDatabase()
        assertEquals(
            "Sneak attacks can cause ongoing bleed damage equal to the number of sneak attack dice.",
            rules.selectableOptions.getValue("rogue_talent_bleeding_attack").description,
        )
        assertTrue(
            rules.selectableOptions.getValue("witch_major_hex_agony").prerequisites.any {
                it == Prerequisite.HasClassLevel("witch", 10)
            },
        )
        assertTrue(
            rules.selectableOptions.getValue("arcanist_greater_exploit_spell_thief").prerequisites.any {
                it == Prerequisite.HasClassLevel("arcanist", 11)
            },
        )
        assertTrue(
            rules.selectableOptions.getValue("alchemist_discovery_arms_of_achaekek").prerequisites.any {
                it == Prerequisite.HasArchetype("alchemist_crimson_chymist")
            },
        )
    }
}

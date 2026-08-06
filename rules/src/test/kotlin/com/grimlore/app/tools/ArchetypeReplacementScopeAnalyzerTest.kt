package com.grimlore.app.tools

import com.grimlore.app.content.defaultRulesDatabase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ArchetypeReplacementScopeAnalyzerTest {
    @Test
    fun `level scoped and altered recurring replacements are review candidates only`() {
        val rules = defaultRulesDatabase()
        val originalBladeAdept = rules.archetypes.getValue("arcanist_blade_adept")
        val originalWildChild = rules.archetypes.getValue("brawler_wild_child")
        val intentionallyBrokenRules = rules.copy(
            archetypes = rules.archetypes + mapOf(
                originalBladeAdept.id to originalBladeAdept.copy(
                    removesFeaturesAtLevel = emptyMap(),
                    removesFeaturesEverywhere = setOf("arcanist_arcanist_exploit"),
                ),
                originalWildChild.id to originalWildChild.copy(
                    removesFeaturesEverywhere = originalWildChild.removesFeaturesEverywhere +
                        "brawler_maneuver_training",
                ),
            ),
        )

        val report = ArchetypeReplacementScopeAnalyzer.analyze(intentionallyBrokenRules)
        val blade = report.findings.singleOrNull {
            it.archetypeId == originalBladeAdept.id && it.featureId == "arcanist_arcanist_exploit"
        } ?: error("Blade Adept finding missing; findings=${report.findings}")
        val wildChild = report.findings.singleOrNull {
            it.archetypeId == originalWildChild.id && it.featureId == "brawler_maneuver_training"
        } ?: error("Wild Child finding missing; findings=${report.findings}")

        assertEquals(ReplacementScopeFindingKind.LEVEL_SCOPED_REPLACEMENT, blade.kind)
        assertEquals(listOf(1, 3, 9), blade.sourceNamedLevels)
        assertEquals(ReplacementScopeFindingKind.ALTERED_NOT_REPLACED, wildChild.kind)
        assertTrue(wildChild.sourceNamedLevels.isEmpty())
        assertTrue("arcanist_arcanist_exploit" in intentionallyBrokenRules.archetypes.getValue(originalBladeAdept.id).removesFeaturesEverywhere)
        assertFalse("arcanist_arcanist_exploit" in rules.archetypes.getValue(originalBladeAdept.id).removesFeaturesEverywhere)
    }
}

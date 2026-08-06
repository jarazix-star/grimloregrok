package com.grimlore.app.tools

import com.grimlore.app.content.defaultRulesDatabase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ArchetypeMechanicsCandidateAnalyzerTest {
    @Test
    fun `candidate audit covers retained archetypes and preserves review boundary`() {
        val rules = defaultRulesDatabase()
        val report = ArchetypeMechanicsCandidateAnalyzer.analyze(rules)

        assertEquals(rules.archetypes.size, report.archetypeCount)
        assertTrue(report.featureSectionCount > 0)
        assertTrue(report.candidateCount > 0)
        assertTrue(report.highConfidenceCount > 0)
        assertTrue(report.reviewCount > 0)
        assertTrue(report.familyCounts.getValue("PASSIVE_MODIFIER") > 0)
        assertTrue(report.familyCounts.getValue("ACTIVATED_ACTION") > 0)
        assertTrue(report.familyCounts.getValue("SPELLCASTING") > 0)
        assertTrue(report.candidates.all { it.declaration.provenance.contains("sha256=") })
    }
}

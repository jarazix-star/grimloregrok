package com.grimlore.app.tools

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.RulesDatabase
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

@Serializable
enum class ReplacementScopeFindingKind {
    LEVEL_SCOPED_REPLACEMENT,
    ALTERED_NOT_REPLACED,
}

@Serializable
data class ArchetypeReplacementScopeFinding(
    val archetypeId: String,
    val classId: String,
    val featureId: String,
    val featureName: String,
    val kind: ReplacementScopeFindingKind,
    val recurringClassLevels: List<Int>,
    val sourceNamedLevels: List<Int> = emptyList(),
    val evidence: List<String>,
    val recommendation: String,
)

@Serializable
data class ArchetypeReplacementScopeReport(
    val globallyRemovedRecurringFeatureCount: Int,
    val findingCount: Int,
    val findings: List<ArchetypeReplacementScopeFinding>,
)

/**
 * Finds imported global removals that retained source text proves are narrower. This is an audit
 * tool, not a rules importer: it emits review candidates and never mutates or auto-promotes an
 * archetype. A source reviewer must still confirm each proposed level set before editing content.
 */
object ArchetypeReplacementScopeAnalyzer {
    private val sentenceBoundary = Regex("(?<=[.!?])\\s+")
    private val ordinal = Regex("\\b(\\d{1,2})(?:st|nd|rd|th)\\b", RegexOption.IGNORE_CASE)

    fun analyze(rules: RulesDatabase): ArchetypeReplacementScopeReport {
        var globalRecurringRemovalCount = 0
        val findings = rules.archetypes.values.sortedBy { it.id }.flatMap { archetype ->
            val classDef = rules.classes[archetype.classId] ?: return@flatMap emptyList()
            val source = rules.archetypeRulesText[archetype.id] ?: return@flatMap emptyList()
            archetype.removesFeaturesEverywhere.mapNotNull { featureId ->
                val recurringLevels = classDef.classFeaturesByLevel.entries
                    .filter { featureId in it.value }
                    .map { it.key }
                    .sorted()
                if (recurringLevels.size < 2) return@mapNotNull null
                globalRecurringRemovalCount++

                val featureName = rules.classFeatures[featureId]?.name
                    ?: featureId.substringAfter("${archetype.classId}_").replace('_', ' ')
                // Imported feature display names occasionally include a rank or parenthetical
                // suffix. Match both that label and the stable id's class-relative tail.
                val featureTokens = setOf(
                    normalize(featureName),
                    normalize(featureId.substringAfter("${archetype.classId}_").replace('_', ' ')),
                ).filterTo(linkedSetOf()) { it.isNotBlank() }
                val relevant = source.rulesText.split(sentenceBoundary).filter { sentence ->
                    val normalized = normalize(sentence)
                    featureTokens.any(normalized::contains) &&
                        (normalized.contains("replace") || normalized.contains("alter"))
                }
                val replacementEvidence = relevant.filter { sentence ->
                    val normalized = normalize(sentence)
                    normalized.contains("replace") &&
                        (normalized.contains("gainedat") || normalized.contains("gainedon"))
                }
                val namedLevels = replacementEvidence.flatMap { sentence ->
                    ordinal.findAll(sentence).map { it.groupValues[1].toInt() }.toList()
                }.filter { it in recurringLevels }.distinct().sorted()

                when {
                    namedLevels.isNotEmpty() && namedLevels.size < recurringLevels.size ->
                        ArchetypeReplacementScopeFinding(
                            archetypeId = archetype.id,
                            classId = archetype.classId,
                            featureId = featureId,
                            featureName = featureName,
                            kind = ReplacementScopeFindingKind.LEVEL_SCOPED_REPLACEMENT,
                            recurringClassLevels = recurringLevels,
                            sourceNamedLevels = namedLevels,
                            evidence = replacementEvidence.map(::compact),
                            recommendation = "Move this feature from removesFeaturesEverywhere to " +
                                "removesFeaturesAtLevel at the source-named levels after review.",
                        )
                    relevant.any { normalize(it).contains("alter") } && replacementEvidence.isEmpty() ->
                        ArchetypeReplacementScopeFinding(
                            archetypeId = archetype.id,
                            classId = archetype.classId,
                            featureId = featureId,
                            featureName = featureName,
                            kind = ReplacementScopeFindingKind.ALTERED_NOT_REPLACED,
                            recurringClassLevels = recurringLevels,
                            evidence = relevant.filter { normalize(it).contains("alter") }.map(::compact),
                            recommendation = "Remove the global-removal declaration after source review; " +
                                "model the alteration in a dedicated consumer if it changes mechanics.",
                        )
                    else -> null
                }
            }
        }
        return ArchetypeReplacementScopeReport(
            globallyRemovedRecurringFeatureCount = globalRecurringRemovalCount,
            findingCount = findings.size,
            findings = findings,
        )
    }

    private fun normalize(value: String): String =
        value.lowercase().replace(Regex("[^a-z0-9]+"), "")

    private fun compact(value: String): String = value.replace(Regex("\\s+"), " ").trim().take(800)
}

fun main(args: Array<String>) {
    val output = File(args.firstOrNull() ?: "build/reports/archetypes/replacement-scope-candidates.json")
    val report = ArchetypeReplacementScopeAnalyzer.analyze(defaultRulesDatabase())
    output.parentFile?.mkdirs()
    output.writeText(Json { prettyPrint = true }.encodeToString(report) + "\n", Charsets.UTF_8)
    println(
        "globalRecurringRemovals=${report.globallyRemovedRecurringFeatureCount} " +
            "findings=${report.findingCount} output=${output.absolutePath}",
    )
}

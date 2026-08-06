package com.grimlore.app.tools

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.engine.compilePassiveMechanics
import com.grimlore.app.model.Ability
import com.grimlore.app.model.ArchetypeLevelGrant
import com.grimlore.app.model.ArchetypeMechanicsDef
import com.grimlore.app.model.ArchetypeModifierRule
import com.grimlore.app.model.ArchetypeResourceRule
import com.grimlore.app.model.ArchetypeRulesTextDef
import com.grimlore.app.model.ArchetypeValueFormula
import com.grimlore.app.model.RulesDatabase
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

@Serializable
data class ArchetypeMechanicsCandidate(
    val archetypeId: String,
    val classId: String,
    val featureId: String,
    val minimumLevel: Int,
    val heading: String,
    val families: Set<String>,
    val confidence: String,
    val evidence: String,
    val declaration: ArchetypeMechanicsDef,
    val reviewReasons: List<String> = emptyList(),
)

@Serializable
data class ArchetypeMechanicsCandidateReport(
    val archetypeCount: Int,
    val featureSectionCount: Int,
    val candidateCount: Int,
    val highConfidenceCount: Int,
    val reviewCount: Int,
    val familyCounts: Map<String, Int>,
    val candidates: List<ArchetypeMechanicsCandidate>,
)

/**
 * Converts recurring, narrow feature families to reviewable typed declarations. Nothing produced
 * here is loaded by the rules engine automatically; reviewed records must be promoted into
 * archetype_mechanics.json. This preserves provenance and prevents regex guesses becoming rules.
 */
object ArchetypeMechanicsCandidateAnalyzer {
    private val resourceFormula = Regex(
        """(?i)\b(\d+)\s*\+\s*(Strength|Dexterity|Constitution|Intelligence|Wisdom|Charisma)(?:\s+score)?\s+modifier\s+(?:times|rounds|uses)?\s*(?:per day|/day)\b""",
    )
    private val bonusFeat = Regex(
        """(?i)\b(?:gains?|receives?)\s+([A-Z][A-Za-z' -]{1,60}?)\s+as\s+(?:an?\s+)?bonus feat\b""",
    )
    private val actionMarker = Regex("""(?i)\b(swift|immediate|standard|move|free|full-round) action\b""")
    private val conditionalMarker = Regex("""(?i)\b(while|when|whenever|against|if|during|mounted|wielding)\b""")

    fun analyze(rules: RulesDatabase): ArchetypeMechanicsCandidateReport {
        val featIdsByName = rules.feats.values.associateBy({ normalize(it.name) }, { it.id })
        val candidates = rules.archetypes.values.sortedBy { it.id }.flatMap { archetype ->
            val source = rules.archetypeRulesText[archetype.id] ?: return@flatMap emptyList()
            featureSections(archetype.addsFeaturesByLevel, source).map { section ->
                val normalizedText = section.text
                    .replace(Regex("(?i)\\b(?:he|she|it) gains\\b"), "you gain")
                    .replace(Regex("(?i)\\b(?:an?|the) [a-z][a-z' -]{0,40} gains\\b"), "you gain")
                val compiled = compilePassiveMechanics(normalizedText, rules.skills.values)
                val modifierRules = compiled.modifiers.map { modifier ->
                    ArchetypeModifierRule(
                        minimumLevel = section.level,
                        target = modifier.target,
                        amount = ArchetypeValueFormula(base = modifier.amount),
                        skillId = modifier.skillId,
                        bonusType = modifier.bonusType,
                        condition = modifier.condition,
                        descriptor = modifier.descriptor,
                    )
                }
                val resources = resourceFormula.findAll(section.text).mapIndexed { index, match ->
                    ArchetypeResourceRule(
                        id = "${normalizeId(section.featureId)}_${index + 1}",
                        name = section.heading.substringBefore('(').trim(),
                        minimumLevel = section.level,
                        maximum = ArchetypeValueFormula(
                            base = match.groupValues[1].toInt(),
                            abilityModifier = ability(match.groupValues[2]),
                            minimum = 1,
                        ),
                    )
                }.toList()
                val featIds = bonusFeat.findAll(section.text).mapNotNull { match ->
                    featIdsByName[normalize(match.groupValues[1])]
                }.toSet()
                val families = buildSet {
                    if (modifierRules.isNotEmpty()) add("PASSIVE_MODIFIER")
                    if (resources.isNotEmpty()) add("ABILITY_RESOURCE")
                    if (featIds.isNotEmpty()) add("BONUS_FEAT")
                    if (actionMarker.containsMatchIn(section.text)) add("ACTIVATED_ACTION")
                    if (conditionalMarker.containsMatchIn(section.text)) add("CONDITIONAL_RULE")
                    if (Regex("(?i)natural attack|claw|bite|gore").containsMatchIn(section.text)) add("NATURAL_ATTACK")
                    if (Regex("(?i)size category|becomes (?:small|medium|large|huge)").containsMatchIn(section.text)) add("SIZE_CHANGE")
                    if (Regex("(?i)spellcasting|spells per day|caster level").containsMatchIn(section.text)) add("SPELLCASTING")
                    if (Regex("(?i)animal companion|familiar|eidolon|mount").containsMatchIn(section.text)) add("LINKED_ACTOR")
                }
                val reasons = buildList {
                    if (families.isEmpty()) add("No supported mechanic family recognized")
                    if ("ACTIVATED_ACTION" in families) add("Action text requires effect/DC/target review")
                    if ("CONDITIONAL_RULE" in families && modifierRules.isEmpty()) add("Conditional scope requires a typed condition")
                    if (families.any { it in setOf("NATURAL_ATTACK", "SIZE_CHANGE", "SPELLCASTING", "LINKED_ACTOR") }) {
                        add("Requires a specialized family consumer")
                    }
                }
                val executable = modifierRules.isNotEmpty() || resources.isNotEmpty() || featIds.isNotEmpty()
                val confidence = if (executable && reasons.isEmpty()) "HIGH" else "REVIEW"
                ArchetypeMechanicsCandidate(
                    archetypeId = archetype.id,
                    classId = archetype.classId,
                    featureId = section.featureId,
                    minimumLevel = section.level,
                    heading = section.heading,
                    families = families,
                    confidence = confidence,
                    evidence = section.text.replace(Regex("\\s+"), " ").trim().take(600),
                    declaration = ArchetypeMechanicsDef(
                        archetypeId = archetype.id,
                        modifiers = modifierRules,
                        resources = resources,
                        grantedFeats = if (featIds.isEmpty()) emptyList()
                        else listOf(ArchetypeLevelGrant(section.level, featIds)),
                        sourceFeatureIds = setOf(section.featureId),
                        provenance = "${source.sourceUrl}#${section.heading}; sha256=${source.contentHash}",
                    ),
                    reviewReasons = reasons,
                )
            }
        }
        val familyCounts = candidates.flatMap { it.families }.groupingBy { it }.eachCount().toSortedMap()
        return ArchetypeMechanicsCandidateReport(
            archetypeCount = rules.archetypes.size,
            featureSectionCount = candidates.size,
            candidateCount = candidates.count { candidate ->
                candidate.declaration.modifiers.isNotEmpty() || candidate.declaration.resources.isNotEmpty() ||
                    candidate.declaration.grantedFeats.isNotEmpty()
            },
            highConfidenceCount = candidates.count { it.confidence == "HIGH" },
            reviewCount = candidates.count { it.confidence == "REVIEW" },
            familyCounts = familyCounts,
            candidates = candidates,
        )
    }

    private data class FeatureSection(
        val level: Int,
        val featureId: String,
        val heading: String,
        val text: String,
    )

    private fun featureSections(
        addsByLevel: Map<Int, List<String>>,
        source: ArchetypeRulesTextDef,
    ): List<FeatureSection> {
        val headings = source.headings.drop(1)
        val lowerText = source.rulesText.lowercase()
        val starts = headings.mapNotNull { heading ->
            val start = lowerText.lastIndexOf(heading.lowercase())
            if (start < 0) null else heading to start
        }.sortedBy { it.second }
        return addsByLevel.toSortedMap().flatMap { (level, featureIds) ->
            featureIds.mapNotNull { featureId ->
                val normalizedId = normalize(featureId)
                val index = starts.indexOfLast { (heading, _) ->
                    val normalizedHeading = normalize(heading.substringBefore('('))
                    normalizedHeading.isNotBlank() && normalizedId.endsWith(normalizedHeading)
                }
                if (index < 0) return@mapNotNull null
                val start = starts[index].second
                val end = starts.getOrNull(index + 1)?.second ?: source.rulesText.length
                FeatureSection(level, featureId, starts[index].first, source.rulesText.substring(start, end))
            }
        }
    }

    private fun normalize(value: String): String = value.lowercase().replace(Regex("[^a-z0-9]+"), "").trim()
    private fun normalizeId(value: String): String = value.lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_')
    private fun ability(value: String): Ability = when (value.lowercase()) {
        "strength" -> Ability.STR
        "dexterity" -> Ability.DEX
        "constitution" -> Ability.CON
        "intelligence" -> Ability.INT
        "wisdom" -> Ability.WIS
        else -> Ability.CHA
    }
}

fun main(args: Array<String>) {
    val output = File(args.firstOrNull() ?: "build/reports/archetypes/mechanics-candidates.json")
    val report = ArchetypeMechanicsCandidateAnalyzer.analyze(defaultRulesDatabase())
    output.parentFile?.mkdirs()
    output.writeText(Json { prettyPrint = true }.encodeToString(report) + "\n", Charsets.UTF_8)
    println(
        "archetypes=${report.archetypeCount} sections=${report.featureSectionCount} " +
            "typedCandidates=${report.candidateCount} highConfidence=${report.highConfidenceCount} " +
            "review=${report.reviewCount} output=${output.absolutePath}",
    )
}

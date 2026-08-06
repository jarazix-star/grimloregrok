package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.RaceDef

/**
 * Recovers a *partial* structured prerequisite from the "Prerequisite: ..." text still embedded
 * in a feat's `benefit` even when the one-time scraper couldn't parse it - see
 * CONTENT_WORKFLOW.md: the unparsed remainder is "overwhelmingly race requirements..., arcane/
 * divine-tradition-only requirements..., and narrative conditions..., none of which have a
 * Prerequisite variant in the model." This only handles the two categories that are both common
 * and cleanly checkable against data Grimlore already has (race, alignment) - narrative "you must
 * have witnessed a grave injustice" story-feat conditions stay text-only by design (the book
 * itself requires GM adjudication for those, not a data gap). Same "derive from text at assembly
 * time, don't hand-edit dozens of content files" approach as ArchetypeSkillDerivation.kt.
 *
 * Deliberately partial, not exhaustive: a multi-part clause like "Gnome, gnome magic racial
 * trait" only yields the race check - the racial-trait half has no structured representation to
 * derive into, so it's left for a human to read in the benefit text, same as before. This mirrors
 * the original scraper's own "777 fully covered, the rest partial" precedent rather than
 * requiring 100% clause coverage before adding anything.
 *
 * Also covers bare ability-score minimums ("Wisdom 13") and single-word alignment axes ("Good
 * alignment", "Evil alignment") - both cleanly checkable with existing [Prerequisite] variants.
 * A follow-up survey of the ~276 feats still left unparsed after this file's first pass found
 * only ~4% (11 feats) fit any additional safe structural pattern - the rest is genuinely
 * background/story text, ambiguous generic-skill references ("Knowledge 3 ranks (see special)"),
 * or other-feat/class-feature prose too varied to match against ids reliably - confirming the
 * gap-list's original assessment that this pool is mostly intractable, not under-explored.
 */
private val PREREQUISITE_CLAUSE = Regex("""(?i)Prerequisites?:\s*(.+?)\.(?:\s|$)""")

private val ABILITY_NAMES = mapOf(
    "strength" to Ability.STR,
    "dexterity" to Ability.DEX,
    "constitution" to Ability.CON,
    "intelligence" to Ability.INT,
    "wisdom" to Ability.WIS,
    "charisma" to Ability.CHA,
)
private val ABILITY_SCORE_PATTERN =
    Regex("""(?i)\b(${ABILITY_NAMES.keys.joinToString("|")})\s+(\d{1,2})\b""")

private val SINGLE_ALIGNMENT_AXES = mapOf(
    "good" to setOf(Alignment.LAWFUL_GOOD, Alignment.NEUTRAL_GOOD, Alignment.CHAOTIC_GOOD),
    "evil" to setOf(Alignment.LAWFUL_EVIL, Alignment.NEUTRAL_EVIL, Alignment.CHAOTIC_EVIL),
    "lawful" to setOf(Alignment.LAWFUL_GOOD, Alignment.LAWFUL_NEUTRAL, Alignment.LAWFUL_EVIL),
    "chaotic" to setOf(Alignment.CHAOTIC_GOOD, Alignment.CHAOTIC_NEUTRAL, Alignment.CHAOTIC_EVIL),
)
private val SINGLE_ALIGNMENT_PATTERN =
    Regex("""(?i)\b(${SINGLE_ALIGNMENT_AXES.keys.joinToString("|")})\s+alignment\b""")

/** True when the clause has an "or" outside a matched race/alignment run, i.e. is unsafe to mine
 * further for AND-combined fragments (a fragment might really only apply to one OR-branch). */
private fun hasUnrelatedOr(clause: String): Boolean = Regex("""(?i)\bor\b""").containsMatchIn(clause)

private val ALIGNMENT_NAMES = mapOf(
    "lawful good" to Alignment.LAWFUL_GOOD,
    "neutral good" to Alignment.NEUTRAL_GOOD,
    "chaotic good" to Alignment.CHAOTIC_GOOD,
    "lawful neutral" to Alignment.LAWFUL_NEUTRAL,
    "true neutral" to Alignment.TRUE_NEUTRAL,
    "chaotic neutral" to Alignment.CHAOTIC_NEUTRAL,
    "lawful evil" to Alignment.LAWFUL_EVIL,
    "neutral evil" to Alignment.NEUTRAL_EVIL,
    "chaotic evil" to Alignment.CHAOTIC_EVIL,
    // Bare "neutral" only ever appears alongside lawful/chaotic-neutral in these lists
    // ("Lawful neutral, neutral, or chaotic neutral alignment") where it means true neutral.
    "neutral" to Alignment.TRUE_NEUTRAL,
)

private fun splitTopLevelClauses(text: String): List<String> =
    text.replace(Regex("""\s+or\s+"""), ", ")
        .split(",")
        .map { it.trim() }
        .filter { it.isNotEmpty() }

fun deriveAdditionalFeatPrerequisites(benefit: String, races: Collection<RaceDef>): List<Prerequisite> {
    val clause = PREREQUISITE_CLAUSE.find(benefit)?.groupValues?.get(1) ?: return emptyList()
    val derived = mutableListOf<Prerequisite>()

    if (clause.trim().endsWith("alignment", ignoreCase = true)) {
        val withoutSuffix = clause.trim().dropLast("alignment".length).trim()
        val tokens = splitTopLevelClauses(withoutSuffix).map { it.lowercase() }
        val matched = tokens.mapNotNull { ALIGNMENT_NAMES[it] }
        if (tokens.isNotEmpty() && matched.size == tokens.size) {
            derived += Prerequisite.HasAlignment(matched.toSet())
        }
    }

    // A character can only ever have one race, so two-or-more distinct races matched within the
    // same clause always mean "any of these" (e.g. "Ifrit, oread, sylph, or undine") even when
    // the source text's use of commas-vs-"or" would otherwise be ambiguous between AND and OR -
    // there's no real feat that requires being two races simultaneously, so this reads the
    // domain constraint instead of trying to fully disambiguate the prose.
    val matchedRaces = splitTopLevelClauses(clause)
        .mapNotNull { sub -> races.firstOrNull { it.name.equals(sub, ignoreCase = true) } }
        .distinct()
    when (matchedRaces.size) {
        0 -> {}
        1 -> derived += Prerequisite.HasRace(matchedRaces[0].id)
        else -> derived += Prerequisite.AnyOf(matchedRaces.map { Prerequisite.HasRace(it.id) })
    }

    // Both fragments below are only safe to mine when the whole clause is a plain AND list (no
    // top-level "or") - otherwise a fragment might belong to just one OR-branch, which is exactly
    // the trap the multi-race AnyOf fix above exists to avoid repeating.
    if (!hasUnrelatedOr(clause)) {
        for (match in ABILITY_SCORE_PATTERN.findAll(clause)) {
            val ability = ABILITY_NAMES.getValue(match.groupValues[1].lowercase())
            derived += Prerequisite.MinAbilityScore(ability, match.groupValues[2].toInt())
        }
        if (derived.none { it is Prerequisite.HasAlignment }) {
            SINGLE_ALIGNMENT_PATTERN.find(clause)?.let { match ->
                derived += Prerequisite.HasAlignment(SINGLE_ALIGNMENT_AXES.getValue(match.groupValues[1].lowercase()))
            }
        }
    }

    return derived
}

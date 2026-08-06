package com.grimlore.app.content

import com.grimlore.app.model.SkillDef
import com.grimlore.app.model.SkillId

/**
 * Recovers archetype class-skill grants from the retained rules text. The original archetype
 * scraper never parsed this - see CONTENT_WORKFLOW.md's note that "archetypes that change class
 * skills or weapon/armor proficiencies aren't captured at all" - so every archetype's
 * `grantedClassSkillIds` starts empty even though real archetypes commonly grant one or more.
 * Deliberately narrow, same discipline as `compilePassiveMechanics`: only the common,
 * unambiguous "gains X (, Y) (and Z) as class skill(s)" phrasing is matched. A "does not gain X
 * as a class skill" clause paired with a real grant in the same sentence (e.g.
 * cavalier_charger_centaur: "gains Acrobatics... as class skills, but does not gain Climb...
 * as class skills") is explicitly excluded by checking the text immediately before each match for
 * a negation, rather than misreading the excluded skills as granted.
 */
private val CLASS_SKILL_GRANT = Regex("""(?i)\bgains? ([A-Z][^.]*?) as (?:a )?class skills?\b""")

fun deriveArchetypeClassSkills(rulesText: String, skills: Collection<SkillDef>): Set<SkillId> {
    val granted = mutableSetOf<SkillId>()
    for (match in CLASS_SKILL_GRANT.findAll(rulesText)) {
        val precedingText = rulesText.substring(maxOf(0, match.range.first - 20), match.range.first)
        if (precedingText.contains("not", ignoreCase = true)) continue
        val listText = match.groupValues[1]
        skills.filter { skill -> containsSkillNameToken(listText, skill) }
            .forEach { granted += it.id }
    }
    return granted
}

private fun containsSkillNameToken(text: String, skill: SkillDef): Boolean {
    val escaped = Regex.escape(skill.name)
    return Regex("(?i)(?<![a-z])$escaped(?![a-z])").containsMatchIn(text)
}

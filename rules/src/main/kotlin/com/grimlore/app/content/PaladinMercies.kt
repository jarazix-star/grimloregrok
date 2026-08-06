package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef

/**
 * Core Rulebook paladin Mercy catalog (6th Printing, pp. 61-62, verified via direct PDF
 * extraction, not memory). Each mercy adds an effect to the paladin's lay on hands ability;
 * mercies are cumulative and, once chosen, can't be changed. Numeric lay-on-hands healing/uses
 * scaling lives in [com.grimlore.app.engine.PaladinEngine]; this file is catalog-only.
 *
 * 15 mercy types total (3 unlocked at 3rd, 3 more at 6th, 5 more at 9th, 4 more at 12th; no new
 * types unlock at the 15th/18th pick levels, just two more picks from the existing 15). Three
 * mercies require an earlier mercy already selected (Exhausted needs Fatigued, Frightened
 * needs Shaken, Nauseated needs Sickened) - modeled with [Prerequisite.HasSelection] against the
 * prerequisite mercy's option id, the same mechanism already used elsewhere for choice-depends-on-
 * choice gating.
 *
 * Three mercies additionally make lay on hands act as a named spell effect (Diseased -> remove
 * disease, Cursed -> remove curse, Poisoned -> neutralize poison, all at the paladin's level as
 * caster level) - reference text only via [SelectableOptionDef.description], not wired as a real
 * spell-effect grant; no consumer in this project currently derives "this class feature also casts
 * spell X as an SLA rider" from a selection, so guessing at that plumbing would be worse than
 * documenting it plainly, consistent with how narrow riders are handled for every other slice this
 * session (e.g. Sorcerer bloodline resistance types, Wizard school choices).
 */
object PaladinMercies {
    const val MERCY_POOL = "paladin_mercy"
    const val MERCY_SELECTION = "paladin_mercy_choice"

    private fun mercy(id: String, name: String, minLevel: Int, description: String, requires: String? = null) =
        SelectableOptionDef(
            id = "paladin_mercy_$id",
            poolId = MERCY_POOL,
            name = name,
            description = description,
            prerequisites = buildList {
                add(Prerequisite.HasClassLevel("paladin", minLevel))
                if (requires != null) add(Prerequisite.HasSelection("paladin_mercy_$requires"))
            },
        )

    val mercies: List<SelectableOptionDef> = listOf(
        // 3rd level
        mercy("fatigued", "Fatigued", 3, "The target is no longer fatigued."),
        mercy("shaken", "Shaken", 3, "The target is no longer shaken."),
        mercy("sickened", "Sickened", 3, "The target is no longer sickened."),
        // 6th level
        mercy("dazed", "Dazed", 6, "The target is no longer dazed."),
        mercy(
            "diseased", "Diseased", 6,
            "Lay on hands also acts as remove disease, using the paladin's level as the caster level.",
        ),
        mercy("staggered", "Staggered", 6, "The target is no longer staggered, unless at exactly 0 hit points."),
        // 9th level
        mercy(
            "cursed", "Cursed", 9,
            "Lay on hands also acts as remove curse, using the paladin's level as the caster level.",
        ),
        mercy("exhausted", "Exhausted", 9, "The target is no longer exhausted.", requires = "fatigued"),
        mercy("frightened", "Frightened", 9, "The target is no longer frightened.", requires = "shaken"),
        mercy("nauseated", "Nauseated", 9, "The target is no longer nauseated.", requires = "sickened"),
        mercy(
            "poisoned", "Poisoned", 9,
            "Lay on hands also acts as neutralize poison, using the paladin's level as the caster level.",
        ),
        // 12th level
        mercy("blinded", "Blinded", 12, "The target is no longer blinded."),
        mercy("deafened", "Deafened", 12, "The target is no longer deafened."),
        mercy("paralyzed", "Paralyzed", 12, "The target is no longer paralyzed."),
        mercy("stunned", "Stunned", 12, "The target is no longer stunned."),
    )
}

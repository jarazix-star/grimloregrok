package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef

/**
 * Core Rulebook bard Bardic Performance types and Versatile Performance substitutions (6th
 * Printing, pp. 35-38, verified via direct PDF extraction, not memory). Catalog/selection data
 * only; [com.grimlore.app.engine.BardPerformanceEngine] holds the level-scaled numbers, since most
 * performance types are action-based effects on other creatures rather than a fixed self modifier.
 */
object BardPerformances {
    const val PERFORMANCE_POOL = "bard_performance"
    const val PERFORMANCE_SELECTION = "bard_performance_active"
    const val VERSATILE_POOL = "bard_versatile_performance"
    const val VERSATILE_SELECTION = "bard_versatile_performance_choice"

    private fun performance(id: String, name: String, minLevel: Int, description: String) =
        SelectableOptionDef(
            id = "bard_performance_$id",
            poolId = PERFORMANCE_POOL,
            name = name,
            description = description,
            prerequisites = listOf(Prerequisite.HasClassLevel("bard", minLevel)),
        )

    /** The one bardic performance type active this round (standard action to start, free to maintain). */
    val performances: List<SelectableOptionDef> = listOf(
        performance("countersong", "Countersong", 1, "Perform check vs. sonic/language-dependent magical attacks within 30 ft, in place of the target's save if higher."),
        performance("distraction", "Distraction", 1, "Perform check vs. illusion (pattern)/(figment) attacks within 30 ft, in place of the target's save if higher."),
        performance("fascinate", "Fascinate", 1, "Fascinates creatures within 90 ft (Will negates); 1 additional target per 3 levels beyond 1st."),
        performance("inspire_courage", "Inspire Courage", 1, "Allies who can perceive the performance gain a morale bonus on saves vs. charm/fear and a competence bonus on attack/weapon damage rolls."),
        performance("inspire_competence", "Inspire Competence", 3, "One ally within 30 ft who can hear gains a competence bonus on skill checks with one chosen skill."),
        performance("suggestion", "Suggestion", 6, "Suggestion (as the spell) to an already-fascinated creature; does not consume performance rounds."),
        performance("dirge_of_doom", "Dirge of Doom", 8, "Enemies within 30 ft who can see/hear become shaken for as long as they remain in range."),
        performance("inspire_greatness", "Inspire Greatness", 9, "Self or one willing ally within 30 ft gains 2 bonus Hit Dice, temp HP, +2 competence attack, +1 competence Fort; 1 additional target per 3 levels beyond 9th, max 4 at 18th."),
        performance("soothing_performance", "Soothing Performance", 12, "4 rounds of continuous performance acts as mass cure serious wounds and removes fatigued/sickened/shaken on all who remain in range."),
        performance("frightening_tune", "Frightening Tune", 14, "Enemies within 30 ft who can hear must save (Will) or become frightened and flee while they can still hear the performance."),
        performance("inspire_heroics", "Inspire Heroics", 15, "Self or one ally within 30 ft gains +4 morale on saves and +4 dodge AC; 1 additional target per 3 levels beyond 15th."),
        performance("mass_suggestion", "Mass Suggestion", 18, "As suggestion, but to every already-fascinated creature simultaneously."),
        performance("deadly_performance", "Deadly Performance", 20, "One enemy within 30 ft who can see/hear for 1 full round must save (Will) or die; success staggers for 1d4 rounds instead."),
    )

    private fun versatile(id: String, name: String, skills: String) =
        SelectableOptionDef(
            id = "bard_versatile_$id",
            poolId = VERSATILE_POOL,
            name = name,
            description = "Use Perform ($name) in place of $skills.",
            prerequisites = listOf(Prerequisite.HasClassLevel("bard", 2)),
        )

    /** Substitutes total Perform bonus for the associated skill's bonus (2nd level, +1 pick every 4 levels after). */
    val versatilePerformances: List<SelectableOptionDef> = listOf(
        versatile("act", "Act", "Bluff and Disguise"),
        versatile("comedy", "Comedy", "Bluff and Intimidate"),
        versatile("dance", "Dance", "Acrobatics and Fly"),
        versatile("keyboard", "Keyboard Instruments", "Diplomacy and Intimidate"),
        versatile("oratory", "Oratory", "Diplomacy and Sense Motive"),
        versatile("percussion", "Percussion", "Handle Animal and Intimidate"),
        versatile("sing", "Sing", "Bluff and Sense Motive"),
        versatile("string", "String", "Bluff and Diplomacy"),
        versatile("wind", "Wind", "Diplomacy and Handle Animal"),
    )

    val all: List<SelectableOptionDef> = performances + versatilePerformances
}

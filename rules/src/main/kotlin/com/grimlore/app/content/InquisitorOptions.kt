package com.grimlore.app.content

import com.grimlore.app.model.SelectableOptionDef

/**
 * Inquisitor Judgment types and Resistance energy choices (Advanced Player's Guide, 2nd Printing,
 * pp. 38-41). Pure catalog data; level-scaled bonuses live in
 * [com.grimlore.app.engine.InquisitorEngine].
 *
 * Wired into [DefaultRulesDatabase] selectable options and the inquisitor ClassDef preferred-
 * judgment grant (see `handoffs/class-audit/WORK_QUEUE.md`).
 */
object InquisitorOptions {
    const val JUDGMENT_POOL = "inquisitor_judgment"
    const val JUDGMENT_SELECTION = "inquisitor_judgment_choice"

    /** Energy type for Resistance judgment (chosen when the judgment is declared / preferred). */
    const val RESISTANCE_ENERGY_POOL = "inquisitor_judgment_resistance_energy"
    const val RESISTANCE_ENERGY_SELECTION = "inquisitor_judgment_resistance_energy"

    private fun judgment(id: String, name: String, description: String) =
        SelectableOptionDef(id = "inquisitor_judgment_$id", poolId = JUDGMENT_POOL, name = name, description = description)

    val judgments: List<SelectableOptionDef> = listOf(
        judgment("destruction", "Destruction", "+1 sacred (or profane, if evil) bonus on all weapon damage rolls, +1 per 3 inquisitor levels."),
        judgment("healing", "Healing", "Fast healing 1, +1 per 3 inquisitor levels. No StatTarget models fast healing yet - see InquisitorEngine.healingFastHealing."),
        judgment("justice", "Justice", "+1 sacred bonus on attack rolls, +1 per 5 levels. Doubled on checks to confirm critical hits at 10th level (situational, not modeled)."),
        judgment("piercing", "Piercing", "+1 sacred bonus on concentration checks and caster level checks to overcome spell resistance, +1 per 3 levels. No StatTarget for concentration/SR checks yet."),
        judgment("protection", "Protection", "+1 sacred bonus to AC, +1 per 5 levels. Doubled vs confirming crits against the inquisitor at 10th level (situational, not modeled)."),
        judgment("purity", "Purity", "+1 sacred bonus on all saving throws, +1 per 5 levels. Doubled against curses/diseases/poisons at 10th level (situational, not modeled)."),
        judgment("resiliency", "Resiliency", "DR 1/magic, +1 per 5 levels; DR bypass upgrades to an alignment opposite the inquisitor's at 10th level (none if true neutral)."),
        judgment("resistance", "Resistance", "2 points of energy resistance in one chosen energy type, +2 per 3 levels. Energy type is chosen when the judgment is declared."),
        judgment("smiting", "Smiting", "Weapon counts as magic to bypass DR; also counts as one alignment type at 6th level and adamantine at 10th level. Weapon-in-hand-dependent; not a flat sheet number."),
    )

    private fun resistanceEnergy(id: String, name: String) =
        SelectableOptionDef(
            id = "inquisitor_judgment_resistance_$id",
            poolId = RESISTANCE_ENERGY_POOL,
            name = name,
            description = "Preferred energy type for Resistance judgment ($name).",
        )

    val resistanceEnergies: List<SelectableOptionDef> = listOf(
        resistanceEnergy("acid", "Acid"),
        resistanceEnergy("cold", "Cold"),
        resistanceEnergy("electricity", "Electricity"),
        resistanceEnergy("fire", "Fire"),
        resistanceEnergy("sonic", "Sonic"),
    )

    val all: List<SelectableOptionDef> = judgments + resistanceEnergies
}

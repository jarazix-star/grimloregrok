package com.grimlore.app.content

import com.grimlore.app.model.EffectDef
import com.grimlore.app.model.SelectableOptionDef

/**
 * Core Rulebook wizard Arcane School powers (6th Printing, pp. 79-82, verified via direct PDF
 * extraction, not memory). Which school is selected already lives in `CoreWizardChoices.kt`
 * (`WIZARD_SCHOOL_POOL`/`WIZARD_SCHOOL_SELECTION_KEY`, consumed by
 * `Character.wizardSpecialistSchool()` in `WizardChoicesEngine.kt`) - this file only adds the two
 * player choices the powers themselves need (Abjuration's resisted energy type, Transmutation's
 * enhanced ability score, both changeable daily per RAW) plus reference descriptions. Level-scaled
 * numbers live in [com.grimlore.app.engine.WizardArcaneSchoolEngine].
 */
object WizardArcaneSchools {
    const val RESISTANCE_ENERGY_POOL = "wizard_abjuration_resistance_energy"
    const val RESISTANCE_ENERGY_SELECTION = "wizard_abjuration_resistance_energy_choice"
    const val PHYSICAL_ABILITY_POOL = "wizard_transmutation_physical_ability"
    const val PHYSICAL_ABILITY_SELECTION = "wizard_transmutation_physical_ability_choice"
    /** Toggle id for Abjuration Protective Ward (scaling AC applied by the engine while active). */
    const val PROTECTIVE_WARD_EFFECT_ID = "wizard_protective_ward"

    private fun resistanceEnergy(id: String, name: String) =
        SelectableOptionDef(
            id = "wizard_abjuration_resistance_$id",
            poolId = RESISTANCE_ENERGY_POOL,
            name = name,
            description = "Abjuration's Resistance power: energy type resisted (chosen when preparing spells, changeable daily).",
        )

    val resistanceEnergies: List<SelectableOptionDef> = listOf(
        resistanceEnergy("acid", "Acid"),
        resistanceEnergy("cold", "Cold"),
        resistanceEnergy("electricity", "Electricity"),
        resistanceEnergy("fire", "Fire"),
        resistanceEnergy("sonic", "Sonic"),
    )

    private fun physicalAbility(id: String, name: String) =
        SelectableOptionDef(
            id = "wizard_transmutation_physical_$id",
            poolId = PHYSICAL_ABILITY_POOL,
            name = name,
            description = "Transmutation's Physical Enhancement power: ability score enhanced (chosen when preparing spells, changeable daily).",
        )

    val physicalAbilities: List<SelectableOptionDef> = listOf(
        physicalAbility("str", "Strength"),
        physicalAbility("dex", "Dexterity"),
        physicalAbility("con", "Constitution"),
    )

    /** Reference-only descriptions of each school's three (two for Universalist) powers, for a future picker UI. */
    data class SchoolPowerSummary(val schoolKey: String, val powers: List<String>)

    val schoolPowerSummaries: List<SchoolPowerSummary> = listOf(
        SchoolPowerSummary(
            "abjuration",
            listOf(
                "Resistance (1st): energy resistance 5 (10 at 11th, immunity at 20th) to a chosen type, changeable daily.",
                "Protective Ward (1st): standard action, 10-ft radius deflection AC field for allies including you, Int mod rounds, 3+Int mod/day.",
                "Energy Absorption (6th): 3x wizard level energy-damage absorption pool per day.",
            ),
        ),
        SchoolPowerSummary(
            "conjuration",
            listOf(
                "Summoner's Charm (1st): +1/2 level rounds duration on summoning spells (permanent at 20th, one at a time).",
                "Acid Dart (1st): ranged touch acid damage, 3+Int mod/day.",
                "Dimensional Steps (8th): teleport 30 ft/level per day.",
            ),
        ),
        SchoolPowerSummary(
            "divination",
            listOf(
                "Forewarned (1st): always act in the surprise round; initiative bonus = 1/2 level (min +1), auto-20 at 20th.",
                "Diviner's Fortune (1st): touch an ally for an insight bonus on attacks/checks/saves, 3+Int mod/day.",
                "Scrying Adept (8th): permanent detect scrying; scried subjects treated as more familiar.",
            ),
        ),
        SchoolPowerSummary(
            "enchantment",
            listOf(
                "Enchanting Smile (1st): +2 enhancement on Bluff/Diplomacy/Intimidate, scaling to +6 at 20th.",
                "Dazing Touch (1st): melee touch dazes a living creature, 3+Int mod/day.",
                "Aura of Despair (8th): 30-ft aura, enemies take -2 on checks/attacks/damage/saves, wizard-level rounds/day.",
            ),
        ),
        SchoolPowerSummary(
            "evocation",
            listOf(
                "Intense Spells (1st): +1/2 level (min +1) damage on evocation spells that deal hp damage.",
                "Force Missile (1st): as magic missile, 1d4 + Intense Spells bonus, 3+Int mod/day.",
                "Elemental Wall (8th): wall of fire-like energy wall, wizard-level rounds/day.",
            ),
        ),
        SchoolPowerSummary(
            "illusion",
            listOf(
                "Extended Illusions (1st): concentration-duration illusions persist 1/2 level extra rounds after concentration ends.",
                "Blinding Ray (1st): ranged touch blinds/dazzles, 3+Int mod/day.",
                "Invisibility Field (8th): greater-invisibility as a swift action, wizard-level rounds/day.",
            ),
        ),
        SchoolPowerSummary(
            "necromancy",
            listOf(
                "Power over Undead (1st): bonus Command Undead or Turn Undead feat, 3+Int mod uses/day.",
                "Grave Touch (1st): melee touch shakens (frightens if lower HD), 3+Int mod/day.",
                "Life Sight (8th): living/undead blindsight, range scaling with level, wizard-level rounds/day.",
            ),
        ),
        SchoolPowerSummary(
            "transmutation",
            listOf(
                "Physical Enhancement (1st): +1 enhancement to a chosen physical score, scaling to +5 at 20th (two scores at 20th).",
                "Telekinetic Fist (1st): ranged touch bludgeoning force damage, 3+Int mod/day.",
                "Change Shape (8th): as beast shape II/elemental body I (III/II at 12th), wizard-level rounds/day.",
            ),
        ),
        SchoolPowerSummary(
            "universal",
            listOf(
                "Hand of the Apprentice (1st): melee weapon ranged attack at 30 ft using Int mod, 3+Int mod/day.",
                "Metamagic Mastery (8th): apply a known metamagic feat without increasing casting time, 1/day at 8th + 1 per 2 levels beyond.",
            ),
        ),
    )

    val all: List<SelectableOptionDef> = resistanceEnergies + physicalAbilities

    /** Empty modifiers: AC scaling is level-driven in [com.grimlore.app.engine.WizardArcaneSchoolEngine]. */
    val effects: List<EffectDef> = listOf(
        EffectDef(
            id = PROTECTIVE_WARD_EFFECT_ID,
            name = "Protective Ward",
            source = "Abjuration School",
            description = "10-ft radius deflection AC field for allies (including you). " +
                "Uses/day = 3 + Int mod; duration = Int mod rounds. " +
                "Sheet applies level-scaled deflection while this effect is active.",
        ),
    )
}

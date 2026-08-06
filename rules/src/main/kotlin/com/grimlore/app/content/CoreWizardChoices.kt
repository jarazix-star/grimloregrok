package com.grimlore.app.content

import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.SpellSchool

const val WIZARD_SCHOOL_POOL = "wizard_school"
const val WIZARD_OPPOSITION_SCHOOL_POOL = "wizard_opposition_school"
const val WIZARD_ARCANE_BOND_POOL = "wizard_arcane_bond"

const val WIZARD_SCHOOL_SELECTION_KEY = "wizard_school"
const val WIZARD_OPPOSITION_SELECTION_KEY = "wizard_opposition_schools"
const val WIZARD_ARCANE_BOND_SELECTION_KEY = "wizard_arcane_bond"

const val WIZARD_UNIVERSALIST_OPTION_ID = "wizard_school_universal"
const val WIZARD_BONDED_OBJECT_OPTION_ID = "wizard_arcane_bond_object"
const val WIZARD_FAMILIAR_OPTION_ID = "wizard_arcane_bond_familiar"

/** Core wizard choices. Focused-school subschools remain a later content overlay. */
object CoreWizardChoices {
    val features: List<ClassFeatureDef> = listOf(
        ClassFeatureDef(
            id = "wizard_arcane_school",
            name = "Arcane School",
            description = "A wizard may specialize in one school of magic or remain a universalist. A specialist chooses two opposition schools and gains one additional spell slot of every spell level the wizard can cast, including cantrips; the additional slot must prepare a spell from the specialist school. Preparing an opposition-school spell uses two slots of that spell's level.",
        ),
        ClassFeatureDef(
            id = "wizard_arcane_bond",
            name = "Arcane Bond",
            description = "Choose a familiar or a bonded object. A bonded object lets the wizard cast one spell from the spellbook once per day without preparing it.",
        ),
        ClassFeatureDef(
            id = "wizard_cantrips",
            name = "Cantrips",
            description = "Prepare 0-level wizard spells. Casting a prepared cantrip does not expend it.",
        ),
        ClassFeatureDef(
            id = "wizard_scribe_scroll",
            name = "Scribe Scroll",
            description = "Gain Scribe Scroll as a bonus feat at 1st level.",
        ),
        ClassFeatureDef(
            id = "wizard_bonus_feat",
            name = "Bonus Feat",
            description = "At 5th level and every 5 wizard levels thereafter, choose an item creation feat, metamagic feat, Spell Mastery, or an eligible arcane discovery.",
        ),
    )

    val schools: List<SelectableOptionDef> = SpellSchool.entries.map { school ->
        val schoolName = school.name.lowercase().replaceFirstChar(Char::uppercase)
        SelectableOptionDef(
            id = "wizard_school_${school.name.lowercase()}",
            poolId = WIZARD_SCHOOL_POOL,
            name = if (school == SpellSchool.UNIVERSAL) "Universalist" else schoolName,
            description = if (school == SpellSchool.UNIVERSAL) {
                "Study all schools equally. A universalist gains no specialist spell slot and chooses no opposition schools."
            } else {
                "Specialize in $schoolName. Gain one additional spell slot at every spell level you can cast; that slot must prepare a $schoolName spell. Choose two opposition schools."
            },
        )
    }

    val oppositionSchools: List<SelectableOptionDef> = SpellSchool.entries
        .filterNot { it == SpellSchool.UNIVERSAL }
        .map { school ->
            val schoolName = school.name.lowercase().replaceFirstChar(Char::uppercase)
            SelectableOptionDef(
                id = "wizard_opposition_${school.name.lowercase()}",
                poolId = WIZARD_OPPOSITION_SCHOOL_POOL,
                name = schoolName,
                description = "$schoolName is an opposition school. Preparing one of its spells uses two spell slots of that level.",
            )
        }

    val arcaneBonds: List<SelectableOptionDef> = listOf(
        SelectableOptionDef(
            id = WIZARD_FAMILIAR_OPTION_ID,
            poolId = WIZARD_ARCANE_BOND_POOL,
            name = "Familiar",
            description = "Form an arcane bond with a familiar. The familiar uses the portfolio companion system and stores the wizard's spells as described by the familiar rules.",
        ),
        SelectableOptionDef(
            id = WIZARD_BONDED_OBJECT_OPTION_ID,
            poolId = WIZARD_ARCANE_BOND_POOL,
            name = "Bonded Object",
            description = "Bond with an amulet, ring, staff, wand, or weapon. Once per day, cast one spell from the spellbook even if it was not prepared.",
        ),
    )

    val all: List<SelectableOptionDef> = schools + oppositionSchools + arcaneBonds
}

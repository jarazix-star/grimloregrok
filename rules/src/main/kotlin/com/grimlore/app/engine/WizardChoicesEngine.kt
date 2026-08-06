package com.grimlore.app.engine

import com.grimlore.app.content.WIZARD_ARCANE_BOND_SELECTION_KEY
import com.grimlore.app.content.WIZARD_OPPOSITION_SELECTION_KEY
import com.grimlore.app.content.WIZARD_SCHOOL_SELECTION_KEY
import com.grimlore.app.content.WIZARD_UNIVERSALIST_OPTION_ID
import com.grimlore.app.model.Character
import com.grimlore.app.model.SpellSchool

private fun Character.selectedOptionIds(selectionKey: String): Set<String> =
    levels.flatMap { it.selections[selectionKey].orEmpty().keys }.toSet()

fun Character.wizardSchoolOptionId(): String? =
    selectedOptionIds(WIZARD_SCHOOL_SELECTION_KEY).singleOrNull()

fun Character.wizardSpecialistSchool(): SpellSchool? = wizardSchoolOptionId()
    ?.takeUnless { it == WIZARD_UNIVERSALIST_OPTION_ID }
    ?.removePrefix("wizard_school_")
    ?.uppercase()
    ?.let { runCatching { SpellSchool.valueOf(it) }.getOrNull() }

fun Character.wizardOppositionSchools(): Set<SpellSchool> =
    selectedOptionIds(WIZARD_OPPOSITION_SELECTION_KEY).mapNotNullTo(mutableSetOf()) { optionId ->
        optionId.removePrefix("wizard_opposition_").uppercase()
            .let { runCatching { SpellSchool.valueOf(it) }.getOrNull() }
    }

fun Character.wizardArcaneBondOptionId(): String? =
    selectedOptionIds(WIZARD_ARCANE_BOND_SELECTION_KEY).singleOrNull()

fun Character.sorcererArcaneBondOptionId(): String? =
    selectedOptionIds(com.grimlore.app.content.SorcererBloodlines.ARCANE_BOND_SELECTION).singleOrNull()

fun wizardSchoolCode(optionId: String): String? = when {
    optionId.startsWith("wizard_school_") -> optionId.removePrefix("wizard_school_")
    optionId.startsWith("wizard_opposition_") -> optionId.removePrefix("wizard_opposition_")
    else -> null
}

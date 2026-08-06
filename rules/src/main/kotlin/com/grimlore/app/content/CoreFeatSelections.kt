package com.grimlore.app.content

import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.SpellSchool
import com.grimlore.app.model.ItemDef

const val SPELL_SCHOOL_SELECTION_POOL = "spell_school"
const val SKILL_FOCUS_SELECTION_POOL = "feat_skill_focus"
const val CORE_WEAPON_SELECTION_POOL = "feat_weapon"
const val CORE_WEAPON_SELECTION_PREFIX = "feat_weapon_"

/** Stable options shared by Spell Focus, Greater Spell Focus, and Mythic Spell Focus. */
object CoreFeatSelections {
    val spellSchools: List<SelectableOptionDef> = SpellSchool.entries.map { school ->
        SelectableOptionDef(
            id = "spell_school_${school.name.lowercase()}",
            poolId = SPELL_SCHOOL_SELECTION_POOL,
            name = school.name.lowercase().replaceFirstChar(Char::uppercase),
            description = "Spells of the ${school.name.lowercase()} school.",
        )
    }

    val skills: List<SelectableOptionDef> = CoreSkills.all.map { skill ->
        SelectableOptionDef(
            id = "feat_skill_${skill.id}",
            poolId = SKILL_FOCUS_SELECTION_POOL,
            name = skill.name,
            description = "Apply Skill Focus to ${skill.name}.",
        )
    }

    /** Individual-weapon choices used by ordinary Pathfinder. Elephant replaces the same feats'
     * selection pool with fighter weapon groups when that optional rules overlay is active. */
    val weapons: List<SelectableOptionDef> = CoreItems.all.filterIsInstance<ItemDef.Weapon>().map { weapon ->
        SelectableOptionDef(
            id = "$CORE_WEAPON_SELECTION_PREFIX${weapon.id}",
            poolId = CORE_WEAPON_SELECTION_POOL,
            name = weapon.name,
            description = "This feat applies to ${weapon.name}.",
        )
    }
}

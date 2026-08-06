package com.grimlore.app.content

import com.grimlore.app.model.SpellDef
import com.grimlore.app.model.SpellSchool

/** Missing ordinary Paizo spells required by the Antipaladin base list. */
object AntipaladinMissingSpells {
    val all: List<SpellDef> = listOf(
        SpellDef(
            id = "blade_of_dark_triumph",
            name = "Blade of Dark Triumph",
            school = SpellSchool.TRANSMUTATION,
            subschools = emptySet(),
            descriptors = setOf("evil"),
            levelsByClass = mapOf("antipaladin" to 3),
            castingTime = "1 standard action",
            range = "Touch",
            duration = "1 minute/level",
            savingThrow = "Will negates (harmless)",
            spellResistance = "No",
            description = "Bonded weapon gains ghost touch.",
        ),
        SpellDef(
            id = "crime_of_opportunity",
            name = "Crime of Opportunity",
            school = SpellSchool.ENCHANTMENT,
            subschools = setOf("compulsion"),
            descriptors = setOf("mind-affecting"),
            levelsByClass = mapOf("antipaladin" to 1, "mesmerist" to 1),
            castingTime = "1 standard action",
            range = "Close",
            duration = "1 round",
            savingThrow = "Will negates",
            spellResistance = "Yes",
            description = "Compel a target to take a criminal action.",
        ),
        SpellDef(
            id = "unholy_sword",
            name = "Unholy Sword",
            school = SpellSchool.EVOCATION,
            subschools = emptySet(),
            descriptors = setOf("evil"),
            levelsByClass = mapOf("antipaladin" to 4),
            castingTime = "1 standard action",
            range = "Touch",
            duration = "1 round/level",
            savingThrow = "None",
            spellResistance = "No",
            description = "Weapon becomes +5, deals +2d6 damage vs. good.",
        )
    )
}

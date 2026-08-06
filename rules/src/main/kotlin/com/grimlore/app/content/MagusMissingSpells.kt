package com.grimlore.app.content

import com.grimlore.app.model.SpellDef
import com.grimlore.app.model.SpellSchool

/** Missing ordinary Paizo spells required by the Magus base list. */
object MagusMissingSpells {
    val all: List<SpellDef> = listOf(
        SpellDef(
            id = "ethereal_fists",
            name = "Ethereal Fists",
            school = SpellSchool.TRANSMUTATION,
            subschools = emptySet(),
            descriptors = emptySet(),
            levelsByClass = mapOf("magus" to 4, "spiritualist" to 3),
            castingTime = "1 standard action",
            range = "Personal",
            duration = "1 minute/level (D)",
            savingThrow = "None",
            spellResistance = "No",
            description = "Your claws, unarmed strikes, and touch spells affect ethereal creatures.",
        ),
        SpellDef(
            id = "tactical_adaptation",
            name = "Tactical Adaptation",
            school = SpellSchool.TRANSMUTATION,
            subschools = emptySet(),
            descriptors = emptySet(),
            levelsByClass = mapOf("magus" to 3),
            castingTime = "1 standard action",
            range = "Personal",
            duration = "1 minute/level",
            savingThrow = "none",
            spellResistance = "no",
            description = "This spell was developed by an Aldori Academy student after several weeks of observing (and occasionally joining) Restov barroom brawls. You draw on your mind's hidden reserves, instantaneously mastering advanced combat techniques. When you cast this spell, choose a combat feat. You must meet all prerequisites for this feat, treating your Magus level as your base attack bonus for this purpose. For the duration of this spell, you are treated as if you had the chosen feat. Once you cast this spell, you cannot change the chosen feat (or any decisions related to that feat) for additional castings of this spell on the same day. A creature can benefit from only one tactical adaptation spell at a time. [Spell Focus] a gold and sapphire ring worth 500 gp, which the caster must wear for the spell's duration. This spell does not stack with other effects that grant temporary feats, such as martial flexibility and paragon surge.",
        )
    )
}

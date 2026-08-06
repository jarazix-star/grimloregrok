package com.grimlore.app.content

import com.grimlore.app.model.SpellDef
import com.grimlore.app.model.SpellSchool

/** Missing ordinary Paizo spells required by the Shaman base list. */
object ShamanMissingSpells {
    val all: List<SpellDef> = listOf(
        SpellDef(
            id = "fins_to_feet",
            name = "Fins to Feet",
            school = SpellSchool.TRANSMUTATION,
            subschools = setOf("polymorph"),
            descriptors = emptySet(),
            levelsByClass = mapOf("druid" to 3, "shaman" to 3, "sorcerer" to 3, "witch" to 3, "wizard" to 3),
            castingTime = "1 standard action",
            range = "Touch",
            duration = "1 hour/level",
            savingThrow = "None",
            spellResistance = "Yes",
            description = "You transform the target's fins, flippers, or tail into legs and feet, allowing it to walk on land. The target loses its swim speed but gains a base speed appropriate for a humanoid of its size (speed 30 if a Medium or larger creature, speed 20 if Small). If the creature is immersed in water for 1 round, the transformation reverts, allowing it to swim normally. One round after leaving the water, the transformation occurs again, allowing it to walk. This spell only works on merfolk, tritons, seals, fish, and other creatures whose bodies or limbs are used mainly for swimming and are not suitable for walking. It does not give the target the ability to breathe air.",
        ),
        SpellDef(
            id = "font_of_spirit_magic",
            name = "Font of Spirit Magic",
            school = SpellSchool.CONJURATION,
            subschools = emptySet(),
            descriptors = setOf("creation"),
            levelsByClass = mapOf("shaman" to 3),
            castingTime = "1 standard action",
            range = "30 Ft.",
            duration = "concentration + 1 round/level",
            savingThrow = "Will negates (harmless)",
            spellResistance = "no",
            description = "When allies cast your spirit's spells, they gain other bonuses.",
        ),
        SpellDef(
            id = "sense_spirit_magic",
            name = "Sense Spirit Magic",
            school = SpellSchool.DIVINATION,
            subschools = emptySet(),
            descriptors = emptySet(),
            levelsByClass = mapOf("shaman" to 1),
            castingTime = "1 standard action",
            range = "Personal",
            duration = "24 hours",
            savingThrow = "none",
            spellResistance = "no",
            description = "Gain bonuses on identifying and resisting spells associated with your spirits.",
        ),
        SpellDef(
            id = "spirit_bound_blade",
            name = "Spirit-Bound Blade",
            school = SpellSchool.EVOCATION,
            subschools = emptySet(),
            descriptors = emptySet(),
            levelsByClass = mapOf("medium" to 4, "shaman" to 4, "spiritualist" to 3),
            castingTime = "1 standard action",
            range = "Touch",
            duration = "1 minute/level",
            savingThrow = "Will negates (harmless, object)",
            spellResistance = "No",
            description = "Give a weapon ghost touch and another ability tied to an emotion.",
        ),
        SpellDef(
            id = "ward_of_the_season",
            name = "Ward of the Season",
            school = SpellSchool.ABJURATION,
            subschools = emptySet(),
            descriptors = emptySet(),
            levelsByClass = mapOf("cleric" to 4, "druid" to 3, "ranger" to 3, "shaman" to 3, "witch" to 3),
            castingTime = "1 standard action",
            range = "Touch",
            duration = "1 hour/level",
            savingThrow = "Will negates (harmless)",
            spellResistance = "No",
            description = "This spell harnesses the power of the seasons to protect the target and grant a number of bonuses. This spell has one of four different effects. The caster of the spell can select any one of the following four effects, but can change the effect as a standard action that reduces the total remaining duration by 1 hour. Spring: The target is wrapped in light vines, culminating in a crown of bright, beautiful flowers. While the spell remains in effect, the target is immune to bleed effects and regains 1 hit point per round whenever below 0 hit points, as long as the target is still alive. This stabilizes the target. For each hit point restored in this way, the spell's total remaining duration is reduced by 1 hour. Summer: The target is surrounded by tiny motes of light. While the spell remains in effect, the target's base speed increases 10 feet. The target may instead increase its base speed by 30 feet for 1 round by reducing the spell's total remaining duration by 1 hour. Fall: A cloak of autumn leaves appears on the target. While the spell remains in effect, the target gains a +2 morale bonus on Fortitude saves. The target can decide to roll twice on any saving throw against disease or poison and take the higher result by reducing the spell's total remaining duration by 1 hour. Winter: A flutter of snow and crisp air surrounds the target. While this spell remains in effect, the target automatically succeeds at Acrobatics skill checks made to avoid falling while moving across slick or narrow surfaces. The target can move freely through difficult terrain for 1 round by reducing the spell's remaining duration by 1 hour. Difficult terrain created by magic affects the target normally.",
        )
    )
}

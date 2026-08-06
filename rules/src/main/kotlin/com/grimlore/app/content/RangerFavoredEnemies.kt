package com.grimlore.app.content

import com.grimlore.app.model.SelectableOptionDef

/**
 * Ranger's favored enemy creature types (Core Rulebook Table: Ranger Favored Enemies). Humanoid
 * and Outsider require picking a subtype, so each subtype is modeled as its own selectable option
 * rather than a sub-picker - simpler, and matches how the rest of this pool works (one option =
 * one pickable thing). No `modifiers` here: the +2/+4/+6... bonus only applies against that
 * specific creature type, not to every roll, so it's exposed as `CharacterSheet.
 * favoredEnemyBonusByType` (computed from pick counts) rather than folded through the generic
 * StatModifier cascade - the same "conditional, not global" treatment Smite Evil gets. Later
 * milestones use a separate increase selection key so a Ranger receives both a new enemy and a
 * freely assigned +2 increase.
 */
const val RANGER_FAVORED_ENEMY_SELECTION_KEY = "ranger_favored_enemy"
const val RANGER_FAVORED_ENEMY_INCREASE_SELECTION_KEY = "ranger_favored_enemy_increase"

object RangerFavoredEnemies {
    private const val POOL = RANGER_FAVORED_ENEMY_SELECTION_KEY

    val all: List<SelectableOptionDef> = listOf(
        SelectableOptionDef(id = "aberration", poolId = POOL, name = "Aberration", description = "+2 on Bluff, Knowledge, Perception, Sense Motive, and Survival checks against aberrations, and +2 on weapon attack and damage rolls against them."),
        SelectableOptionDef(id = "animal", poolId = POOL, name = "Animal", description = "+2 on Bluff, Knowledge, Perception, Sense Motive, and Survival checks against animals, and +2 on weapon attack and damage rolls against them."),
        SelectableOptionDef(id = "construct", poolId = POOL, name = "Construct", description = "+2 on Bluff, Knowledge, Perception, Sense Motive, and Survival checks against constructs, and +2 on weapon attack and damage rolls against them."),
        SelectableOptionDef(id = "dragon", poolId = POOL, name = "Dragon", description = "+2 on Bluff, Knowledge, Perception, Sense Motive, and Survival checks against dragons, and +2 on weapon attack and damage rolls against them."),
        SelectableOptionDef(id = "fey", poolId = POOL, name = "Fey", description = "+2 on Bluff, Knowledge, Perception, Sense Motive, and Survival checks against fey, and +2 on weapon attack and damage rolls against them."),
        SelectableOptionDef(id = "magical_beast", poolId = POOL, name = "Magical Beast", description = "+2 on Bluff, Knowledge, Perception, Sense Motive, and Survival checks against magical beasts, and +2 on weapon attack and damage rolls against them."),
        SelectableOptionDef(id = "monstrous_humanoid", poolId = POOL, name = "Monstrous Humanoid", description = "+2 on Bluff, Knowledge, Perception, Sense Motive, and Survival checks against monstrous humanoids, and +2 on weapon attack and damage rolls against them."),
        SelectableOptionDef(id = "ooze", poolId = POOL, name = "Ooze", description = "+2 on Bluff, Knowledge, Perception, Sense Motive, and Survival checks against oozes, and +2 on weapon attack and damage rolls against them."),
        SelectableOptionDef(id = "plant", poolId = POOL, name = "Plant", description = "+2 on Bluff, Knowledge, Perception, Sense Motive, and Survival checks against plants, and +2 on weapon attack and damage rolls against them."),
        SelectableOptionDef(id = "undead", poolId = POOL, name = "Undead", description = "+2 on Bluff, Knowledge, Perception, Sense Motive, and Survival checks against undead, and +2 on weapon attack and damage rolls against them."),
        SelectableOptionDef(id = "vermin", poolId = POOL, name = "Vermin", description = "+2 on Bluff, Knowledge, Perception, Sense Motive, and Survival checks against vermin, and +2 on weapon attack and damage rolls against them."),
        // Humanoid subtypes
        SelectableOptionDef(id = "humanoid_aquatic", poolId = POOL, name = "Humanoid (Aquatic)", description = "+2 vs. aquatic humanoids (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "humanoid_dwarf", poolId = POOL, name = "Humanoid (Dwarf)", description = "+2 vs. dwarves (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "humanoid_elf", poolId = POOL, name = "Humanoid (Elf)", description = "+2 vs. elves (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "humanoid_giant", poolId = POOL, name = "Humanoid (Giant)", description = "+2 vs. giants (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "humanoid_gnoll", poolId = POOL, name = "Humanoid (Gnoll)", description = "+2 vs. gnolls (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "humanoid_gnome", poolId = POOL, name = "Humanoid (Gnome)", description = "+2 vs. gnomes (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "humanoid_goblinoid", poolId = POOL, name = "Humanoid (Goblinoid)", description = "+2 vs. goblinoids (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "humanoid_halfling", poolId = POOL, name = "Humanoid (Halfling)", description = "+2 vs. halflings (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "humanoid_human", poolId = POOL, name = "Humanoid (Human)", description = "+2 vs. humans (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "humanoid_orc", poolId = POOL, name = "Humanoid (Orc)", description = "+2 vs. orcs (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "humanoid_reptilian", poolId = POOL, name = "Humanoid (Reptilian)", description = "+2 vs. reptilian humanoids (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "humanoid_other", poolId = POOL, name = "Humanoid (Other)", description = "+2 vs. a humanoid subtype not otherwise listed (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        // Outsider subtypes
        SelectableOptionDef(id = "outsider_air", poolId = POOL, name = "Outsider (Air)", description = "+2 vs. air outsiders (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "outsider_chaotic", poolId = POOL, name = "Outsider (Chaotic)", description = "+2 vs. chaotic outsiders (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "outsider_earth", poolId = POOL, name = "Outsider (Earth)", description = "+2 vs. earth outsiders (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "outsider_evil", poolId = POOL, name = "Outsider (Evil)", description = "+2 vs. evil outsiders (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "outsider_fire", poolId = POOL, name = "Outsider (Fire)", description = "+2 vs. fire outsiders (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "outsider_good", poolId = POOL, name = "Outsider (Good)", description = "+2 vs. good outsiders (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "outsider_lawful", poolId = POOL, name = "Outsider (Lawful)", description = "+2 vs. lawful outsiders (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "outsider_native", poolId = POOL, name = "Outsider (Native)", description = "+2 vs. native outsiders (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
        SelectableOptionDef(id = "outsider_water", poolId = POOL, name = "Outsider (Water)", description = "+2 vs. water outsiders (Bluff/Knowledge/Perception/Sense Motive/Survival, plus weapon attack and damage rolls)."),
    )
}

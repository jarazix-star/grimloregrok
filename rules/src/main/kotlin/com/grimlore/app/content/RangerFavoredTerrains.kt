package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef

/**
 * Ranger Favored Terrain catalog (Core Rulebook Table: Ranger Favored Terrains).
 *
 * Same pattern as [RangerFavoredEnemies]: bonuses are terrain-conditional, so they surface as
 * `CharacterSheet.favoredTerrainBonusByType` rather than always-on StatModifiers. When the player
 * enables [com.grimlore.app.model.ModifierCondition.IN_FAVORED_TERRAIN], the engine applies the
 * highest selected terrain package (initiative + Knowledge geography / Perception / Stealth /
 * Survival).
 *
 * New terrain at 3rd; additional terrain + one +2 increase at 8th/13th/18th.
 */
const val RANGER_FAVORED_TERRAIN_SELECTION_KEY = "ranger_favored_terrain"
const val RANGER_FAVORED_TERRAIN_INCREASE_SELECTION_KEY = "ranger_favored_terrain_increase"

object RangerFavoredTerrains {
    private const val POOL = RANGER_FAVORED_TERRAIN_SELECTION_KEY

    private fun terrain(id: String, name: String, note: String) = SelectableOptionDef(
        id = id,
        poolId = POOL,
        name = name,
        description = "+2 initiative and +2 on Knowledge (geography), Perception, Stealth, and Survival " +
            "while in $note. Leave no trail (optional). $note",
        prerequisites = listOf(Prerequisite.HasClassLevel("ranger", 3)),
    )

    val all: List<SelectableOptionDef> = listOf(
        terrain("terrain_cold", "Cold", "ice, glaciers, snow, and tundra."),
        terrain("terrain_desert", "Desert", "sand and wastelands."),
        terrain("terrain_forest", "Forest", "coniferous and deciduous woods."),
        terrain("terrain_jungle", "Jungle", "tropical forests and dense undergrowth."),
        terrain("terrain_mountain", "Mountain", "mountains and hills."),
        terrain("terrain_plains", "Plains", "grasslands and farmlands."),
        terrain("terrain_planes", "Planes", "one plane other than the Material Plane (chosen when picked)."),
        terrain("terrain_swamp", "Swamp", "marshes and bogs."),
        terrain("terrain_underground", "Underground", "caves and dungeons."),
        terrain("terrain_urban", "Urban", "buildings, streets, and sewers."),
        terrain("terrain_water", "Water", "above and below the surface."),
    )
}

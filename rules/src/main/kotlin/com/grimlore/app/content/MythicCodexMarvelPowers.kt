package com.grimlore.app.content

import com.grimlore.app.model.MythicPowerDef
import com.grimlore.app.model.Prerequisite

/**
 * Mythic Character Codex (Legendary Games, 2019), Chapter 6 "Mythic Marvels" (p. 359-367) -
 * almost entirely a GM-facing worldbuilding subsystem (Trial/Incidental Marvels, Mythic Trials,
    * cursed-item tables), same exclusion as Mythic Kingdoms (Chapter 5) and Mythic Adventures' own
 * GM-only chapters. The one player-facing exception is "Mythic Marvel Path Abilities" (p. 366-367):
 * 11 new universal path abilities (available to any mythic path) themed around leaving a lasting
 * mark on the world, authored here.
 */
object MythicCodexMarvelPowers {
    private fun power(id: String, name: String, description: String, minTier: Int = 1) = MythicPowerDef(
        id = "mythic_codex_marvel_$id",
        name = name,
        description = description,
        prerequisites = listOf(Prerequisite.HasMythicTier(minTier)),
    )

    val all = listOf(
        // 1st-tier
        power(
            "perilous_presence", "Perilous Presence",
            "You can cast mage hand, ghost sound (DC 10 + Charisma modifier), and unseen servant at will. Expending two uses of mythic power, you can curse the nearby l and by casting minor perilous demesne or any other perilous demesne spell of a level up to your tier.",
        ),
        power(
            "profound_vitality", "Profound Vitality",
            "Whenever you cast a healing or conjuration spell of at least 1st level, or expend one use of mythic power as a standard action, you can fill a 20-foot-radius circle within 30 feet with plant life of your choosing (light or heavy undergrowth, or merely decorative growth with no mechanical effect).",
        ),
        power(
            "sculptor", "Sculptor",
            "As a swift action, expend one use of mythic power to produce the effect of expeditious excavation. At 2nd tier, a standard action instead replicates stone shape; at 4th tier, wall of stone. Save DC = 10 + your tier + the highest of your Intelligence/Wisdom/Charisma modifier.",
        ),
        power(
            "sweeping_strike", "Sweeping Strike",
            "Attacking into or moving out of a 5-foot square of difficult terrain clears it (expending one use of mythic power if the terrain needed 4 squares of movement to enter); attacking into or moving out of a normal 5-foot square can instead expend one use of mythic power to knock debris loose and make it difficult terrain, GM permitting based on the surroundings.",
        ),
        power(
            "tremendous_breath", "Tremendous Breath",
            "As a standard action, expend one use of mythic power to produce mythic gust of wind or wind wall (duration: concentration, wind wall must border your space and can be repositioned adjacent as you move). Beyond 1st tier, the gust of wind's strength steps up at each odd tier (hurricane at 3rd, tornado at 5th), affecting larger creatures and objects. Save DC = 10 + your tier + the highest of your Intelligence/Wisdom/Charisma modifier.",
        ),
        // 3rd-tier
        power(
            "blazing_speed", "Blazing Speed",
            "Your base l and speed increases by 30 feet. Running or charging, you can leave a 5-foot-wide trail of fire behind you (1d6 fire damage per tier to anything entering it, burning for 1 hour per tier and able to ignite flammables); expending one use of mythic power extends this option to any movement until your next turn.",
            minTier = 3,
        ),
        power(
            "burrower", "Burrower",
            "You gain a burrow speed of 15 feet, leaving a half-space-wide tunnel behind you (except through loose sand/mud) that lets others breathe within it. You can only burrow through sand/earth/mud/loose stone at first; solid stone at 5th tier; and hardness-10-or-less metal at 7th tier.",
            minTier = 3,
        ),
        power(
            "masterful_maker", "Masterful Maker",
            "As a standard action, expend one use of mythic power to produce the effect of fabricate. One additional use lets you create an elixir/potion/scroll (meeting its normal prerequisites, including spell slots and a skill check); three additional uses instead create a wand. At 6th tier, two uses of mythic power as a full-round action replicate polymorph any object. Save DC = 10 + your tier + the highest of your Intelligence/Wisdom/Charisma modifier.",
            minTier = 3,
        ),
        // 6th-tier
        power(
            "earth_shatterer", "Earth Shatterer",
            "As a standard action, expend one use of mythic power to produce the effect of earthquake or mythic move earth; two uses instead replicate curse of night. At 8th tier, three uses replicate a lasting cursed earth; at 9th tier, three uses instead replicate a lasting curse of fell seasons (either lasts until you lay the same curse again elsewhere). Save DC = 10 + your tier + the highest of your Intelligence/Wisdom/Charisma modifier.",
            minTier = 6,
        ),
        power(
            "move_mountains", "Move Mountains",
            "As a full-round action, expend one use of mythic power to move up to a 30-foot cube of earth/stone per round (within 1,000 feet) for up to 10 minutes. Expending an additional use lets you hurl a cube as a thrown weapon (range increment 200 feet, full-round action) at a point, filling a 60-foot-radius circle with rubble: creatures in the area take 3d6 damage per tier and are knocked prone (Reflex DC 10 + your rank + Strength modifier halves damage and avoids prone; a struck direct target automatically fails this save), with prone/trapped creatures needing a DC 15 Strength or Escape Artist check (move action) to escape.",
            minTier = 6,
        ),
        power(
            "wind_rider", "Wind Rider",
            "As a standard action, expend one use of mythic power to produce control winds or whirlwind, staying within 5 feet of the effect (or it goes uncontrolled for 1d3 rounds, then dissipates - regainable as a standard action without resetting its remaining duration). While within 5 feet of your own whirlwind, you gain a fly speed of 30 feet with perfect maneuverability and +8 Fly. Save DC = 10 + your tier + the highest of your Intelligence/Wisdom/Charisma modifier.",
            minTier = 6,
        ),
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.MythicPowerDef
import com.grimlore.app.model.Prerequisite

/** Mythic Minis path-ability PDFs (Legendary Games). Only entries not already present
 * from Mythic Adventures / Hero's Handbook / Character Codex (deduped by ability name). */
object MythicMinisPathPowers {
    private fun power(id: String, name: String, description: String, minTier: Int, paths: Set<String>) = MythicPowerDef(
        id = "mythic_minis_$id",
        name = name,
        description = description,
        prerequisites = listOf(Prerequisite.HasMythicTier(minTier)),
        restrictedToPaths = paths,
    )

    val all = listOf(
        power("guardian_flanking_foil", "Flanking Foil",
            "You gain the ability to dance deftly in between foes surrounding you, gaining a dodge bonus to your Armor Class equal to one-half your mythic tier (minimum +1) whenever you are flanked. If a creature flanking you attacks you and misses, you gain this bonus on your next attack roll against that creature.", minTier = 1, paths = setOf("guardian")),
        power("marshal_irresistible_authority", "Irresistible Authority",
            "You can use charm person, command, enthrall, and forbid action at will as spell-like abilities, and you can expend one use of your mythic power to use control summoned creature, greater command, greater forbid action, or geas/quest as spell-like abilities. Any creature with a language can understand your commands when you use these abilities, but you do not otherwise gain fluency in other languages. You can expend one additional use of mythic power to use the mythic version of one of these spells, or to use the non-mythic version as a swift action. Your caster level for these abilities is equal to twice your mythic tier, and the save DCs are Charisma-based.", minTier = 6, paths = setOf("marshal")),
        power("marshal_resurging_speech", "Resurging Speech",
            "You can use your resurging words path ability as a fullround action. If you spend one minute delivering a resurging speech, you remove the fatigued condition from all allies within 30 feet, and you may choose to heal damage to your allies in place of granting temporary hit points; the amount of hit points is unchanged. If you spend 10 minutes delivering your resurgent speech, you also remove the exhausted condition, and your allies gain both healing of hit point damage and temporary hit points equal to your mythic tier plus your Charisma modifier. You must have the resurging words marshal path ability to select this ability.", minTier = 6, paths = setOf("marshal")),
    )
}

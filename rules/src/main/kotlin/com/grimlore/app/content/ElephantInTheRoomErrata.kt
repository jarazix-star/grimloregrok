package com.grimlore.app.content

/** Complete data tables from the 2021 class and bestiary appendices. */
object ElephantInTheRoomErrata {
    val animalCompanionFeatNames: Set<String> = setOf(
        "Acrobatic", "Armor Proficiency (Light)", "Armor Proficiency (Medium)",
        "Armor Proficiency (Heavy)", "Athletic", "Blind-Fight", "Combat Reflexes", "Diehard",
        "Dodge", "Endurance", "Great Fortitude", "Improved Initiative", "Improved Natural Attack",
        "Intimidating Prowess", "Iron Will", "Lightning Reflexes", "Powerful Maneuvers", "Run",
        "Skill Focus", "Spring Attack", "Stealthy", "Toughness", "Weapon Focus",
    )

    val unchainedMonkBonusFeatsByMinimumLevel: Map<Int, Set<String>> = mapOf(
        1 to setOf("Catch Off-Guard", "Combat Reflexes", "Deflect Arrows", "Dodge", "Scorpion Stance"),
        6 to setOf("Deft Maneuvers", "Gorgon's Fist", "Greater Grapple", "Powerful Maneuvers"),
        10 to setOf("Improved Critical", "Medusa's Wrath", "Snatch Arrows", "Spring Attack"),
    )

    fun unchainedMonkBonusFeatNamesAtLevel(level: Int): Set<String> =
        unchainedMonkBonusFeatsByMinimumLevel.filterKeys { it <= level }.values.flatten().toSet()

    val sorcererBloodlineFeatReplacementByOldName: Map<String, String> = mapOf(
        "Combat Expertise" to "Deft Maneuvers",
        "Improved Bull Rush" to "Greater Bull Rush",
        "Improved Disarm" to "Greater Disarm",
        "Improved Feint" to "Greater Feint",
        "Improved Grapple" to "Greater Grapple",
        "Improved Overrun" to "Greater Overrun",
        "Improved Sunder" to "Greater Sunder",
        "Improved Trip" to "Greater Trip",
        "Improved Unarmed Strike" to "Unarmed Combatant",
        "Mobility" to "Spring Attack",
        "Power Attack" to "Powerful Maneuvers",
        "Weapon Finesse" to "Agile Combatant",
    )

    val bestiaryFeatReplacementByOldName: Map<String, String> = mapOf(
        "Combat Expertise" to "Deft Maneuvers",
        "Deadly Aim" to "Far Shot",
        "Greater Two-Weapon Fighting" to "Double Slice",
        "Improved Bull Rush" to "Greater Bull Rush",
        "Improved Disarm" to "Greater Disarm",
        "Improved Feint" to "Greater Feint",
        "Improved Grapple" to "Greater Grapple",
        "Improved Overrun" to "Greater Overrun",
        "Improved Sunder" to "Greater Sunder",
        "Improved Trip" to "Greater Trip",
        "Improved Two-Weapon Fighting" to "Greater Two-Weapon Fighting",
        "Improved Unarmed Strike" to "Unarmed Combatant",
        "Point-Blank Shot" to "Precise Shot",
        "Power Attack" to "Powerful Maneuvers",
        "Precise Shot" to "Point-Blank Shot",
        "Stand Still" to "Greater Hamstring",
        "Weapon Finesse" to "Agile Combatant",
    )

    /** Deterministic form of the appendix's two conditional swaps. */
    fun bestiaryReplacement(oldName: String, existingFeatNames: Set<String>): String? = when (oldName) {
        "Mobility" -> if ("Dodge" in existingFeatNames && "Spring Attack" in existingFeatNames) {
            "Whirlwind Attack"
        } else {
            "Spring Attack"
        }
        "Throw Anything" -> if ("Catch Off-Guard" in existingFeatNames) {
            "Improvised Weapon Mastery"
        } else {
            "Catch Off-Guard"
        }
        else -> bestiaryFeatReplacementByOldName[oldName]
    }
}

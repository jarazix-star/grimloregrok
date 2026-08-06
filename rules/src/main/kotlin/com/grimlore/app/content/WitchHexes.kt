package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef

/**
 * Advanced Player's Guide witch hexes (16 hex / 12 major / 5 grand).
 * Numeric and action mechanics live in [com.grimlore.app.engine.WitchEngine];
 * patrons are [WitchPatrons]. Tier prerequisites are structured for the picker.
 */
object WitchHexes {
    const val HEX = "witch_hex"
    const val MAJOR = "witch_major_hex"
    const val GRAND = "witch_grand_hex"
    const val HEX_SELECTION = "witch_hex_pick"

    private fun hex(id: String, name: String, description: String) =
        SelectableOptionDef("witch_hex_$id", HEX, name, description)

    private fun major(id: String, name: String, description: String) = SelectableOptionDef(
        "witch_major_hex_$id", MAJOR, name, description,
        prerequisites = listOf(Prerequisite.HasClassLevel("witch", 10)),
    )

    private fun grand(id: String, name: String, description: String) = SelectableOptionDef(
        "witch_grand_hex_$id", GRAND, name, description,
        prerequisites = listOf(Prerequisite.HasClassLevel("witch", 18)),
    )

    val all = listOf(
        hex("blight", "Blight", "Curse a plant or plot of land; affected plants wither and creatures of the plant type take penalties."),
        hex("cackle", "Cackle", "As a move action, extend the duration of nearby agony, charm, evil eye, fortune, and misfortune hexes by 1 round."),
        hex("cauldron", "Cauldron", "Gain Brew Potion as a bonus feat and a competence bonus on Craft (alchemy) checks."),
        hex("charm", "Charm", "Improve one creature's attitude for a number of rounds equal to the witch's Intelligence modifier."),
        hex("coven", "Coven", "Count as a hag for joining a hag's coven and use aid another to increase another coven member's caster level."),
        hex("disguise", "Disguise", "Change appearance as disguise self for a number of hours per day equal to witch level."),
        hex("evil_eye", "Evil Eye", "Impose a penalty on one creature's AC, ability checks, attack rolls, saving throws, or skill checks."),
        hex("flight", "Flight", "Gain feather fall at will, then levitate and eventually fly for limited daily durations as witch level increases."),
        hex("fortune", "Fortune", "Allow a creature to roll twice and take the better result on one attack roll, ability check, skill check, or saving throw each round."),
        hex("healing", "Healing", "Touch a creature to heal it as cure light wounds, improving to cure moderate wounds at 5th level; once per creature per day."),
        hex("misfortune", "Misfortune", "Force a creature to roll twice and take the worse result on attack rolls, ability checks, skill checks, and saving throws."),
        hex("nails", "Nails", "Fingernails become natural claw attacks and count as magic weapons at 5th level."),
        hex("prehensile_hair", "Prehensile Hair", "Use magically animated hair as a reach natural attack, using Intelligence in place of Strength."),
        hex("slumber", "Slumber", "Cause a creature to fall asleep as the sleep spell, with no Hit Die limit; once per creature per day."),
        hex("tongues", "Tongues", "Understand one spoken language for minutes per day, gaining more languages and eventually tongues as level increases."),
        hex("ward", "Ward", "Grant one creature a deflection bonus to AC and resistance bonus on saves until it is hit or fails a save."),

        major("agony", "Agony", "Sicken and then nauseate a creature for a number of rounds; once per creature per day."),
        major("hags_eye", "Hag's Eye", "Create a magic sensor through which the witch or her coven can see."),
        major("hoarfrost", "Hoarfrost", "Cover a creature in supernatural frost that deals Constitution damage over time."),
        major("ice_tomb", "Ice Tomb", "Entomb a creature in ice, paralyzing it and blocking line of effect until the ice is destroyed."),
        major("infectious_blight", "Infectious Blight", "Spread the witch's blight hex from an affected area to another nearby plot of land."),
        major("major_healing", "Major Healing", "Heal a touched creature as cure serious wounds, improving to cure critical wounds at 15th level."),
        major("nightmares", "Nightmares", "Send debilitating nightmares as the nightmare spell."),
        major("retribution", "Retribution", "Cause a creature that harms another to take half of the damage it dealt."),
        major("speak_in_dreams", "Speak in Dreams", "Enter a creature's dream and communicate as the dream spell."),
        major("vision", "Vision", "Receive information as legend lore, but the casting time is only 1 minute."),
        major("waxen_image", "Waxen Image", "Create a wax duplicate used to control or harm the represented creature."),
        major("weather_control", "Weather Control", "Alter the weather as control weather, with a limited daily duration."),

        grand("death_curse", "Death Curse", "Curse a creature with escalating penalties that can culminate in death."),
        grand("eternal_slumber", "Eternal Slumber", "Place a creature into permanent sleep that can be ended only under special conditions."),
        grand("forced_reincarnation", "Forced Reincarnation", "Kill and immediately reincarnate a creature into a new body."),
        grand("life_giver", "Life Giver", "Restore a dead creature to life as resurrection, with limited frequency."),
        grand("natural_disaster", "Natural Disaster", "Call down a catastrophic combination of severe weather and earthquake effects."),
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Mythic Hero's Handbook Chapter 4: Mythic Magic Items (p. 250-266). 29 of the chapter's 32
 * items are reprints already correctly authored in [MythicMinisMagicItems] (Mythic Minis was
 * published first; the Handbook compiled several existing Minis items alongside new ones) -
 * re-added here would just be true duplicates. Only the 3 items genuinely new to this book are
 * included. The original version of this file was corrupted by a PDF-extraction/column-jumbling
 * bug: item names were replaced with adjacent stat-block field labels (e.g. "Aura strong
 * evocation" stored as a name), and price/casterLevel/slot were hardcoded placeholders rather
 * than the real parsed values - rebuilt from the source PDF (2026-08-04).
 */
object MythicHeroHandbookMagicItems {
    val all = listOf(
        MagicItemDef(
            id = "hh_force_shield_pin",
            name = "Force Shield Pin",
            category = MagicItemCategory.WONDROUS,
            casterLevel = 5,
            auraSchool = "faint abjuration and evocation",
            price = 7000.0,
            slot = "see text",
            description = "This silver stick-pin is crafted in the shape of a curved kite shield and can be attached to a normal or magical cloak, hat, headband, or garment in the chest slot; it does not take up an item slot of its own but it must be worn in order to function. It functions similarly to a brooch of shielding, but it can absorb an unlimited amount of damage from non-mythic magic missiles. If the wearer is targeted with mythic magic missiles, the force shield pin absorbs that damage as well, and it can absorb up to 101 points of damage before being destroyed. A mythic wearer can expend a mythic surge directly into the force shield pin to restore a number of hit points of absorption capacity equal to the result of the surge die, up to a maximum of 101 hit points. The wearer can command the pin to create a shield once per day, and can expend mythic power to command the pin to create an additional shield for an adjacent ally or a shield for herself even if she has already used that ability's daily use. Alternatively, she can create a shield emanation that lasts 5 rounds and protects the wearer and all allies adjacent to her. The wearer can expend an additional use of mythic power to use mythic shield. Construction Requirements: Cost 3,500 gp; Craft Wondrous Item, Mythic Crafter, shield.",
        ),
        MagicItemDef(
            id = "hh_earthenport_plate",
            name = "Earthenport Plate",
            category = MagicItemCategory.WONDROUS,
            casterLevel = 18,
            auraSchool = "strong abjuration",
            price = 70350.0,
            slot = "armor",
            description = "This hulking suit of oversized armor is +3 stoneplate crafted of shining stone engraved with dwarven runes and effigies in relief. Activating the full power of the armor requires deciphering the runic engravings in Dwarven and Terran, requiring fluency in those languages as well as a DC 25 Linguistics check. Mythic creatures may add their rank or tier to this check, and dwarves may add twice their mythic rank or tier. Once these checks are made, the wearer can expend one use of mythic power while chanting for 1 minute to imbue the armor with either the invulnerability, titanic, or wild armor property for 24 hours. This ritual can be repeated at any time to switch the armor's special ability to a different one of those listed. If the armor is taken off and another creature puts it on, the ability is lost unless the ritual is repeated by the new wearer. In addition, a creature who has unlocked the armor's power can perform a different chant to traverse great distances from one point on a natural stone or earthen surface to another. Activating this earthenport is a full-round action that can be used once per day, though a mythic wearer can use this ability more than once per day by expending one use of its mythic power for each additional use. When the rune is recited, the earth at the wearer's feet is riven apart, affecting a 10-foot-radius spread centered on the wearer as soften earth and stone as the wearer (and any companions teleporting with her) sink into the earth. This sinking takes 1 round, during which time the wearer and any companions cannot move and are considered grappled but gain improved cover against all attacks. Once they have sunk into the ground, they are whisked away to their destination as if using teleport, though their destination must be on a surface of natural, unworked earth or stone. If the departure or arrival location is affected by a non-mythic effect that blocks teleportation, the wearer can expend one use of mythic power to attempt a caster level check (adding her mythic tier as a bonus on the check) against a DC of 15 plus the caster level of the effect in order to breach that effect. The ground at the destination is also affected as soften earth and stone and the wearer and any companions rise slowly out of the ground, taking 1 round, during which they cannot move and are considered grappled but also have improved cover, as above. If a mythic character wearing the armor is a dwarf, any dwarf traveling via this earthenport gains DR/adamantine equal to twice the wearer's mythic rank or tier and spell resistance equal to 15 plus the wearer's mythic rank or tier while performing this earthenport. Construction Requirements: Cost 36,150 gp; Craft Magic Arms and Armor, Mythic Crafter, baleful polymorph, enlarge person, soften earth and stone, stoneskin, transport via plants.",
        ),
        MagicItemDef(
            id = "hh_midnight_beacon",
            name = "Midnight Beacon",
            category = MagicItemCategory.ARTIFACT_MAJOR,
            casterLevel = 7,
            auraSchool = "moderate evocation and necromancy",
            price = 0.0,
            slot = "none",
            prerequisites = "Major artifact; not for sale",
            description = "Int 10, Wis 12, Cha 20, Ego 23, AL NE. This black iron lantern is 2 feet tall and a foot in diameter, with a skull-shaped hinged shutter inset with eyes of onyx. When the shutter is opened, the midnight beacon radiates darkness (as the spell) in a 20-foot cone-shaped spread. A creature wielding the midnight beacon can see through any darkness the lantern creates. The midnight beacon possesses darkvision and ordinary senses with a range of 60 feet and can speak Common. It possesses 10 ranks of Intimidate and can cast detect undead 3/day and desecrate and animate dead 1/day each. The beacon has the special purpose of defending and protecting the undead, and it grants continuous death ward to its wielder as long as it is working to further that goal. The midnight beacon can cast death ward at will on an adjacent evil creature as a standard action, persisting only as long as that creature remains within 20 feet of the beacon; it can dismiss any or all death ward effects it has created as a standard action. Its legendary surges can modify Intelligence, Wisdom, and Charisma-based skill checks, and it has the adroit (Intimidate), eternal bond, everlasting, intelligent, powerful, and unyielding legendary abilities. In the hands of a mythic wielder, the beacon can create a 20-foot cone of deeper darkness rather than darkness, and expending one use of mythic power fills a 60-foot-radius spread or a 120-foot cone with that darkness for a number of rounds equal to the wielder's mythic tier. In the hands of an evil mythic wielder, the beacon also reveals its greatest power: the wielder may expend one use of mythic power to emit a pulse of necromantic power that calls all undead within 300 feet toward it (mindless non-mythic undead automatically heed the summons; mythic or intelligent undead may attempt a DC 14 Will save to resist), moving at their maximum speed toward the beacon for a number of rounds equal to the wielder's mythic tier, as if compelled by a suggestion. Once called undead come within 30 feet, the wielder can expend one use of mythic power to command them as if possessing the Command Undead feat (treating the wielder's Hit Dice as cleric level), or two uses to instead duplicate the Mythic Command Undead feat. Undead called but not controlled typically attack any living creatures they encounter. Construction Requirements: Cost 28,000 gp; Craft Wondrous Item, Mythic Crafter, Command Undead, animate dead, darkness, death ward, deeper darkness, desecrate, detect undead.",
        ),
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.MythicSpellDef

/** Mythic Magic: Core Spells the MN section of its "Mythic Spells (A-Z)" chapter.
 * Auto-continued from Claude's AB/CD/EH batches. Cross-referenced to CoreSpells ids.
 */
object MythicMagicCoreSpellsMN {
    val all = listOf(
        MythicSpellDef(
            "mage_hand",
            "Increase the weight of the object you can lift by a number of pounds equal to your mythic tier, and you can pick up magical items with a mythic mage hand. As a move action, you can move an object up to 30 feet.",
        ),
        MythicSpellDef(
            "magic_aura",
            "The duration increases to one year per caster level. In addition, add your mythic tier to the Will save DC to determine that the mytic magic aura is false.",
        ),
        MythicSpellDef(
            "magic_circle_against_chaos",
            "As mythic magic circle against evil, except against chaotic creatures.",
        ),
        MythicSpellDef(
            "magic_circle_against_evil",
            "The deflection bonus to AC and resistance bonus on saves increases to +4, and you add your mythic tier to caster level checks to overcome the spell resistance of called or summoned evil creatures. Each round an evil summoned creature begins its turn within the magic circle against evil, it takes damage 1d6 points of damage per 2 caster levels (Will negates). This spell overlaps and does not stack with mythic protection from evil.",
            "If you expend two uses of mythic power, any evil creature beginning its turn within the magic circle against evil takes damage equal to your mythic tier (Will negates). This damage stacks with the damage taken by evil summoned creatures. 61",
            3,
        ),
        MythicSpellDef(
            "magic_circle_against_good",
            "As mythic magic circle against evil, except against good creatures.",
        ),
        MythicSpellDef(
            "magic_circle_against_law",
            "As mythic magic circle against evil, except against lawful creatures.",
        ),
        MythicSpellDef(
            "magic_jar",
            "You can possess a non-mythic creature even if it is protected by a non-mythic effect that would normally block possession, including a non-mythic antimagic field. If the target of your possession is a mythic creature protected by a non-mythic effect, or a non-mythic creature protected by a mythic effect, you can overcome that protection with a caster level check against a DC of 15 plus that effect’s caster level. You cannot possess a mythic creature protected by a mythic effect that blocks possession.",
        ),
        MythicSpellDef(
            "magic_mouth",
            "The spell’s duration is changed to permanent, and you can add 5 additional words to the message spoken by the mythic magic mouth for every two mythic tiers. A mythic magic mouth bypasses non-mythic magical darkness or illusions (including invisibility) when determining whether it is triggered.",
            "If you expend two uses of mythic power, you can implant a sonic or language-dependent spell whose level does not exceed half your mythic tier into the mythic magic mouth. This spell is triggered as part of the triggering of the mythic magic mouth. Used in this way, a mythic magic mouth is permanent until discharged and is considered a magical trap with a Perception and Disable Device DC of 27 plus your mythic tier.",
        ),
        MythicSpellDef(
            "magic_stone",
            "Each stone deals 1d10+1 points of damage on a hit (2d10+2 against undead). In addition, a magic stone flashes brightly when striking an undead creature, causing the target to become dazzled for 1 round (Will negates).",
        ),
        MythicSpellDef(
            "magic_weapon",
            "You may affect one additional weapon for every two mythic tiers. Casting the spell and touching multiple weapons is a full-round action.",
        ),
        MythicSpellDef(
            "major_creation",
            "You may choose to increase the duration of the vegetable matter, stone, crystal, or base metal items you create to 1 day/level, precious metals or gems to 1 hour/level, or rare metals to 1 minute/ level; or you may increase the volume of material created to 10 cubic feet per level. Add your mythic tier to Craft checks to make complex items.",
            "If you expend two uses of mythic power, you can increase the duration and the volume of material as described above.",
        ),
        MythicSpellDef(
            "major_image",
            "The duration increases to concentration plus 10 minutes per level and the area to 12 10-foot cubes plus one 10-foot cube per caster level.",
            "If you expend two uses of mythic power, The duration increases to concentration plus 1 hour per level and the area to a 150-foot-radius emanation. An augmented mythic major image cannot move.",
            6,
        ),
        MythicSpellDef(
            "mark_of_justice",
            "When the mythic mark of justice is activated, it has the effect of mythic bestow curse. It can be removed by non-mythic break enchantment, limited wish, miracle, or wish only if its caster level is equal to or higher than your caster level. Non-mythic remove curse cannot remove a mythic mark of justice.",
        ),
        MythicSpellDef(
            "meld_into_stone",
            "You gain tremorsense with a range of 10 feet plus 5 feet per mythic tier while melded into the stone, and you can see objects and creatures adjacent to the stone where you are hiding.",
            "If you expend two uses of mythic power, you can exit through a different surface of the stone than the one you entered. You may exit up to 10 feet away from the place you entered, plus 10 feet per 3 tiers beyond 3rd. The place where you exit, and all intervening stone through which you pass, must be large enough to accommodate your body.",
            3,
        ),
        MythicSpellDef(
            "mending",
            "You restore 1d8 hit points to the target item, and you can repair magical items with this spell as long as your caster level plus your mythic tier equals or exceeds the item’s caster level.",
        ),
        MythicSpellDef(
            "message",
            "Nearby creatures cannot hear your whispered messages. In addition, you can send messages through magical silence with a caster level check against a DC of 15 plus the caster level of the silence effect. You can send mythic message through lead sheeting with a caster level check (DC 20 plus 5 per inch of thickness). You can penetrate 3 feet of wood or dirt, 1 foot of stone, or 1 inch of common metal with a caster level check (DC 15 plus 5 for each multiple of that thickness).",
        ),
        MythicSpellDef(
            "mind_blank",
            "You gain immunity to non-mythic mind-affecting effects. A non-mythic creature trying to use a mind-affecting effect on the target is dazed for a number of rounds equal to your mythic tier (Will negates).",
        ),
        MythicSpellDef(
            "mind_fog",
            "Increase the radius and height of the effect by 10 feet, plus 10 feet per 3 mythic tiers, and increase the duration of the effect for a number of rounds equal to your mythic tier.",
            "If you expend two uses of mythic power, increase the penalty to Wisdom checks and Will saves by an amount equal to onehalf your mythic tier. This penalty also applies on Wisdom-based skill checks. In addition, the mythic mind fog cannot be blown away by wind effects unless they affect the entire cloud. Even if they do, the mythic mind fog reforms 1 minute after it disperses.",
            3,
        ),
        MythicSpellDef(
            "minor_creation",
            "You may choose to increase the duration of the items you create to 1 day/level or increase the volume of material created to 10 cubic feet per level. Add your mythic tier to Craft checks to make complex items.",
            "If you expend two uses of mythic power, you can increase the duration and the volume of material as described above.",
        ),
        MythicSpellDef(
            "minor_image",
            "The duration increases to concentration plus 1 minute per level and the area to 10 10-foot cubes plus one 10-foot cube per caster level.",
            "If you expend two uses of mythic power, The duration increases to concentration plus 10 minutes per level and the area to a 100-foot-radius emanation. An augmented mythic minor image cannot move.",
            6,
        ),
        MythicSpellDef(
            "miracle",
            "You can use mythic miracle to duplicate any mythic spell you have prepared, and by expending one additional use of mythic power you can cast the mythic version of any cleric spell of 8th level or lower or any other spell of 7th level or lower that you don’t know or you know but do have not prepared. You can use mythic miracle to negate the effects of a harmful permanent or instantaneous spell effect for one creature. By expending a second use of mythic power, you instead can cast mythic miracle as an immediate action to undo an effect harmful to you or your allies such as the following: negate all effects of a non-mythic spell; negate all effects of a mythic spell whose level does not exceed your mythic tier minus 1; negate one attack (including physical attacks and extraordinary or supernatural abilities); or rescue a character from a dangerous or lethal event or occurrence that does not fit the above categories, such as falling from a great height, being buried in lava, etc. You can also make more powerful requests of your deity as described in the miracle spell description in the Pathfinder Roleplaying Game Core Rulebook. These effects are always subject to GM discretion and the nature and alignment of your deity, but can be used to achieve even greater feats of power than a normal miracle. Augment: If you expend two uses of mythic power as a swift action immediately prior to casting a mythic miracle, you can determine the will of your deity and the likely outcome of the mythic miracle as if you had cast a mythic augury. If you are at least 3rd mythic tier and expend three uses of mythic power, you instead gain the benefit of a mythic divination related to your intended mythic miracle. If you are at least 6th mythic tier and expend four uses of mythic power, you instead may ask questions about your intended mythic miracle as if you had cast mythic commune. Augment (7th): If you expend two uses of mythic power, you can cast a silent, stilled mythic miracle, even if you would otherwise be unable to take actions (though not if you dead).",
        ),
        MythicSpellDef(
            "mirage_arcana",
            "The duration increases to concentration plus 1 day per level and increase the area by a number of 20-foot cubes equal to your mythic tier.",
            "If you expend two uses of mythic power, add the shadow descriptor to the spell, and any solid terrain or structures you create are quasi-real. These structures can be climbed just as normal terrain or structures can. Regardless of their appearance, illusory objects, materials, and terrain features you create have hardness 0, and each 5-foot cube has hit points equal to your caster level. If destroyed, these illusory materials dissolve into nothingness, dealing no damage from caveins, avalanches, etc. You cannot create open space where none exists, but you can cover existing open space or liquid surfaces with your mythic mirage arcane, making it appear solid and even allowing creatures to walk across.",
            6,
        ),
        MythicSpellDef(
            "misdirection",
            "Rather than redirecting detection to an object or creature within range, you can choose the results that will register on divination spells that reveal auras. Creatures using non-mythic are not allowed a saving throw to reveal the deception.",
        ),
        MythicSpellDef(
            "mnemonic_enhancer",
            "You can regain any spell of 4th level or lower that you have cast within a number of previous rounds equal to your mythic tier, restoring it instantly to your mind. If you expended uses of your mythic power to cast or augment that spell, you regain one use of your mythic power, which may only be used to cast or augment the same spell. Alternatively, you can prepare up to four additional levels of spells, or to prepare a single spell of up to 3rd level for which you know the mythic version. When you cast that spell, the cost in mythic power to cast or augment that spell is reduced by one, to a minimum of zero.",
        ),
        MythicSpellDef(
            "moment_of_prescience",
            "You can activate your insight bonus a number of times equal to one-half your mythic tier. Each time you activate the mythic moment of prescience, the bonus is reduced by 50% from the previous bonus.",
        ),
        MythicSpellDef(
            "mount",
            "The horse or pony you summon is considered a mythic creature for the purpose of spells and effects. It gains bonus hit points equal to your mythic tier and also gains the benefits of the mythic version of the Endurance feat (as described in Chapter 2 of Pathfinder Roleplaying Game Mythic Adventures), though it gains no other mythic abilities.",
            "If you expend two uses of mythic power, you can grant your pony or horse the agile or invincible mythic simple template. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures. If you are using Mythic Monsters: Mounts from Legendary Games, you can instead expend two uses of mythic power to summon an advanced mythic pony or advanced mythic light horse.",
            3,
        ),
        MythicSpellDef(
            "neutralize_poison",
            "You automatically neutralize non-mythic poisons, including poisons created by non-mythic spells, poison on non-mythic traps, or the poison of non-mythic creatures. If you cast this spell on a non-mythic creature, it receives no saving throw to resist having its poison neutralized.",
        ),
        MythicSpellDef(
            "nondetection",
            "A non-mythic divination spell whose level is lower than your mythic tier minus 1 automatically fails if its caster level is lower than your caster level. If its caster level is equal to or higher than your caster level, add your mythic tier to the DC to overcome your mythic nondetection.",
            "If you expend two uses of your mythic power, you can target a number of creatures and objects equal to your mythic tier.",
        ),
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.MythicSpellDef

/** Mythic Magic: Core Spells the IL section of its "Mythic Spells (A-Z)" chapter.
 * Auto-continued from Claude's AB/CD/EH batches. Cross-referenced to CoreSpells ids.
 */
object MythicMagicCoreSpellsIL {
    val all = listOf(
        MythicSpellDef(
            "identify",
            "You add twice your mythic tier on Spellcraft checks made to identify the properties and command words of magic items in your possession. In addition, you can identify the properties of any magical item not in your possession that is within the area of effect by concentrating on it as a standard action, adding your mythic tier to the Spellcraft check.",
            "If you expend two uses of mythic power, you can identify one power of an artifact by succeeding at a caster level check against a DC equal to 10 plus twice the artifact’s caster level. Learning one property of an artifact expends the spell.",
            6,
        ),
        MythicSpellDef(
            "illusory_script",
            "The duration increases to permanent, and it cannot be dispelled unless the caster level of the dispeller exceeds yours. If more than one creature is present when the mythic illusory script is read by an unauthorized person, all creatures within 10 feet are affected by the suggestion.",
        ),
        MythicSpellDef(
            "illusory_wall",
            "A mythic illusory wall cannot be detected as magical or an illusion by non-mythic divinations unless the caster succeeds at a caster level check with a DC of 11 plus your caster level plus your mythic tier. Add your mythic tier to the caster level check DC to dispel the mythic illusory wall.",
            "If you expend two uses of mythic power, you can create an additional 1-ft. by 10-ft. by 10-ft. section of mythic illusory wall, plus one additional section per 3 mythic tiers after 1st.",
        ),
        MythicSpellDef(
            "imbue_with_spell_ability",
            "You can imbue a total number of spell levels equal to your mythic tier, in addition to the spells normally allowed. You can imbue spells up to 4th level, though the maximum level of spell you imbue cannot exceed one-half the target’s Hit Dice, and the total number of spell levels cannot exceed its Hit Dice. You can imbue the target with mythic spells that you know, including augmented versions of mythic spells for which you qualify. If the target is mythic, it may use its own mythic power to cast or augment these mythic spells. If it chooses not to spend its mythic power to do so, the spell takes effect as an ordinary spell. If the target is not mythic (or if it is mythic but does not wish to expend its own mythic power), you can imbue one or more points of your mythic power into the target, who may use this mythic power only to cast or augment the imbued mythic spells. Your pool of mythic power is reduced by one point until the recipient uses all of the imbued mythic spells or until you dismiss the spell.",
        ),
        MythicSpellDef(
            "implosion",
            "The damage inflicted is increased to 15 points per caster level, and you may target objects rather than creatures.",
        ),
        MythicSpellDef(
            "imprisonment",
            "You can affect more than one creature within a 10-foot burst, as long as the total number of Hit Dice of creatures you affect does not exceed your caster level plus your mythic tier. You can select which creatures in the area you wish to affect. A non-mythic freedom spell cast at the spot releases one of the trapped creatures at random unless one of them is named specifically. A mythic freedom spell frees all trapped creatures.",
        ),
        MythicSpellDef(
            "incendiary_cloud",
            "The damage dealt increases to 6d10 points of damage per round, and the acrid, choking smoke sickens living creatures that fail their saving throw for as long as they remain within the cloud and for 1d6 minutes thereafter.",
            "If you expend two uses of mythic power, you increase the radius and height of the cloud to 10 feet times your mythic tier, and the mythic incendiary cloud bypasses fire resistance and fire immunity.",
            3,
        ),
        MythicSpellDef(
            "inflict_critical_wounds_mass",
            "The damage dealt increases to 8d8 points of damage plus 2 points per caster level (maximum +80). Additionally, each living creature you target is sickened for a number of rounds equal to your caster level if it fails its saving throw. Undead you target gain a +4 profane bonus on attack rolls, weapon damage rolls, and saving throws for 1 round.",
        ),
        MythicSpellDef(
            "inflict_light_wounds_mass",
            "The damage dealt increases to 2d8 points of damage plus 2 points per caster level (maximum +50). Additionally, each living creature you target is sickened for a number of rounds equal to your caster level if it fails its saving throw. Undead you target gain a +1 profane bonus on attack rolls, weapon damage rolls, and saving throws for 1 round.",
        ),
        MythicSpellDef(
            "inflict_moderate_wounds_mass",
            "The damage dealt increases to 4d8 points of damage plus 2 points per caster level (maximum +60). Additionally, each living creature you target is sickened for a number of rounds equal to your caster level if it fails its saving throw. Undead you target gain a +2 profane bonus on attack rolls, weapon damage rolls, and saving throws for 1 round.",
        ),
        MythicSpellDef(
            "inflict_serious_wounds_mass",
            "The damage dealt increases to 6d8 points of damage plus 2 points per caster level (maximum +70). Additionally, each living creature you target is sickened for a number of rounds equal to your caster level if it fails its saving throw. Undead you target gain a +3 profane bonus on attack rolls, weapon damage rolls, and saving throws for 1 round.",
        ),
        MythicSpellDef(
            "insanity",
            "An affected creature behaves as if under the effects of a mythic confusion spell, as described in Chapter 3 of Pathfinder Roleplaying Game Mythic Adventures.",
        ),
        MythicSpellDef(
            "insect_plague",
            "The wasp swarms you summon gain the agile mythic simple template, as described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures. In addition, as a move action you can direct one wasp swarm to move and as a full-round action you may direct all wasp swarms to move. They do not move other than as you direct them. A mythic insect swarm obscures the vision of creatures inside it as fog cloud, providing concealment (20% miss chance) against targets within 5 feet and total concealment (50% miss chance) beyond 5 feet. Creatures outside a mythic insect swarm can attack creatures within it with no miss chance.",
        ),
        MythicSpellDef(
            "instant_summons",
            "You can cast this spell on an item without first casting arcane mark, and you can summon an item weighing up to 10 pounds times your mythic tier, with a longest dimension equal to 5 feet plus your mythic tier. The spell cannot be dispelled by any non-mythic means unless the dispelling creature’s caster level equals or exceeds yours. You cannot summon an item that is worn or carried by a mythic creature, but you can summon an item worn or carried by a non-mythic creature if that creature fails a Will save. In addition, you may use this spell to teleport even while you or the item is subject to a non-mythic effect that blocks teleportation or summoning, such as antimagic field, dimensional anchor, dimensional lock, or forbiddance, with a successful caster level check against a DC of 15 plus the caster level of the effect, adding your mythic tier as a bonus to the check.",
            "If you expend two uses of mythic power, you can cast this spell even if the material component is not in your possession (though it still shatters when you cast the spell). Augmented (6th): If you expend two uses of mythic power, you can reduce the cost of the material component to 100 gp. In addition, a non-mythic creature gains no saving throw to block your summons of the item. A mythic creature in possession of your item can block the summons with a Will save, as described above.",
        ),
        MythicSpellDef(
            "interposing_hand",
            "Add your mythic tier as a deflection bonus to the hand’s Armor Class and to the DC for caster level checks to dispel it. A mythic interposing hand grants a +2 bonus on Reflex saves against any effect created by your chosen opponent. In addition, a mythic interposing hand offers partial cover against enemies adjacent to your chosen opponent, providing a +2 cover bonus to Armor Class and a +1 bonus on Reflex saves against attacks by them. A mythic interposing hand takes damage from a disintegrate spell but is not automatically destroyed by it.",
            "If you expend two uses of mythic power, a mythic interposing hand provides improved cover against the chosen opponent, granting a +8 cover bonus to Armor Class and a +4 bonus on Reflex saves, as well as improved evasion against effects created by that opponent. Used in this way, a mythic interposing hand does not provide cover against attackers adjacent to your chosen opponent.",
        ),
        MythicSpellDef(
            "invisibility_greater",
            "This spell includes the benefits of mythic invisibility, as described in Chapter 3 of Pathfinder Roleplaying Game Mythic Adventures, but it cannot be dispelled, penetrated, or revealed by non-mythic spells of 3rd level or less, including dispel magic and invisibility purge.",
        ),
        MythicSpellDef(
            "invisibility_mass",
            "All creatures are affected as mythic invisibility, as described in Chapter 3 of Pathfinder Roleplaying Game Mythic Adventures. All creatures affected by mythic mass invisibility can see one another.",
            "If you expend two uses of mythic power, a number of creatures equal to your mythic tier can attack without disrupting the invisibility of the remaining creatures (though they become visible themselves). Once the number of creatures that have attacked exceeds your mythic tier, the spell ends. Augmented (3rd): If you expend one additional use of mythic power, all creatures made invisible by this spell become undetectable by blindsense, blindsight, scent, or tremorsense.",
        ),
        MythicSpellDef(
            "invisibility_purge",
            "This spell functions as an area dispel (as dispel magic) on all forms of invisibility, with a bonus to the caster level check to dispel equal to your mythic tier against non-mythic forms of invisibility. Supernatural invisibility effects are not dispelled but are suppressed within the area.",
        ),
        MythicSpellDef(
            "invisibility_sphere",
            "This spell includes the benefits of mythic invisibility, as described in Chapter 3 of Pathfinder Roleplaying Game Mythic Adventures. In addition, affected creatures that become visible on exiting the mythic invisibility sphere become invisible again if they later return to it. If the subject of the spell is a mythic creature, it may expend one use of mythic power to make a creature entering the area invisible, as if it had been within the spell’s area of effect at the time it was cast.",
        ),
        MythicSpellDef(
            "iron_body",
            "Your enhancement bonus to Strength is increased to +8 and your Dexterity penalty is reduced to -4, and your damage reduction becomes DR 15/ adamantine and epic. Your unarmed attack deals damage equal to a greatclub sized for you and this counts as adamantine, cold iron, and magic for the purpose of overcoming damage reduction.",
            "If you expend two uses of mythic power, you can cast this spell with a range of touch (Fortitude negates (harmless), SR yes).",
        ),
        MythicSpellDef(
            "ironwood",
            "You gain a bonus equal to your mythic tier to Craft checks related to creating items out of ironwood, and increase the hardness and hit points of any items you create by an amount equal to your mythic tier.",
            "If you expend two uses of mythic power while making only half as much ironwood as the spell would normally allow, increase the enhancement bonus you grant to any weapon, shield, or suit of armor so created by onethird your mythic tier.",
            3,
        ),
        MythicSpellDef(
            "jump",
            "Increase the bonus on Acrobatics checks made to jump by 5 times your mythic rank. The target of this spell is always considered to have a running start. If the target intentionally jumps down from a height on his turn as a move action, he may make an Acrobatics check to jump, reducing the effective falling distance by a number of feet equal to the result of his Acrobatics check to determine falling damage. If his jump check equals or exceeds the distance fallen, he takes no damage and lands on his feet.",
        ),
        MythicSpellDef(
            "keen_edge",
            "Increase the target weapon’s critical multiplier by 1. This does not stack with the mythic version of the Improved Critical feat.",
        ),
        MythicSpellDef(
            "know_direction",
            "You may choose for the spell to reveal the direction to a commonly known location within a number of miles equal to your caster level plus your mythic tier times 10. This location must be commonly known, such as a city or other settlement or a natural feature such as a mountain or river, with a Knowledge (geography), Knowledge (local), or Knowledge (nature) DC no greater than 10 plus your mythic tier unless you have previously visited that location.",
        ),
        MythicSpellDef(
            "legend_lore",
            "The casting time is always the minimum possible based on the information you are trying to acquire. You gain a bonus equal to your mythic tier on all Knowledge checks related to the subject of study, and you gain a bonus equal to one-half your mythic tier on caster level checks and the save DC of any divination spell you 59 59 cast to learn more about the same creature after casting mythic legend lore. The effect of any divination about the subject of this spell is doubled as if using the Extend Spell feat.",
        ),
        MythicSpellDef(
            "light",
            "Your mythic light sheds normal light in a 30foot radius and increases the light level by one step for an additional 30 feet, and the duration is increased to one hour per level.",
            "You can cast mythic light as an immediate action to counter or dispel any darkness spell by spending a number of additional uses of mythic power equal to the level of the darkness spell.",
        ),
        MythicSpellDef(
            "liveoak",
            "You can have a number of mythic liveoak spells in effect equal to your mythic tier, and the caster level check DC to dispel this effect with any non-mythic effect is increased by an amount equal to your mythic tier. While in its inanimate tree form, your mythic liveoak adds your mythic tier to its hardness and gains spell resistance of 12 plus your caster level to resist spells that specifically affect plants; this spell resistance is increased by your mythic tier against non-mythic effects.",
            "If you expend two uses of mythic power, when your mythic liveoak animates into treant form it is considered a mythic creature and gains DR 10/epic and slashing instead of DR 10/slashing.",
        ),
        MythicSpellDef(
            "locate_creature",
            "Increase the range to 1 mile per level, and running water does not block the effect. You gain a bonus equal to your mythic tier on Perception checks made to oppose Disguise or Stealth checks by the creature you are attempting to locate. You can also locate creatures protected by non-mythic effects such as nondetection, private sanctum, mind blank, and polymorph effects with a caster level check with a DC of 11 plus the caster level of the effect, or through lead sheeting with a DC 20 caster level check, plus 5 per inch of thickness. If an effect already allows a caster level check or saving throw to penetrate its protection, add your mythic tier on this check or saving throw.",
        ),
        MythicSpellDef(
            "locate_object",
            "Increase the range to 1 mile per level, and running water does not block the effect. You gain a bonus equal to your mythic tier to Perception checks to find or notice the item you seek by ordinary observation, including recognizing a disguised or camouflaged object for what it really is. You can also detect items hidden or disguised by non-mythic effects such as nondetection, polymorph any object, or sequester with a caster level check with a DC of 11 plus the caster level of the effect, or through lead sheeting with a DC 20 caster level check, plus 5 per inch of thickness. If an effect already allows a caster level check or saving throw to penetrate its protection, add your mythic tier on this check or saving throw.",
        ),
        MythicSpellDef(
            "longstrider",
            "The speed bonus from this spell increases to 15 feet (and to 20 feet at 5th tier).",
            "If you expend two uses of mythic power, you can cast this spell on a number of creatures equal to your mythic tier.",
        ),
        MythicSpellDef(
            "lullaby",
            "Increase the radius of the spell’s area of effect by 5 feet times your mythic tier. You may exclude yourself plus a number of creatures equal to your mythic tier from the effect.",
            "If you expend three uses of mythic power, you affect all creatures within 1 mile.",
            6,
        ),
    )
}

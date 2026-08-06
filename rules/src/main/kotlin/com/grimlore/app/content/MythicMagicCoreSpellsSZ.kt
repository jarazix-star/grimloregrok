package com.grimlore.app.content

import com.grimlore.app.model.MythicSpellDef

/** Mythic Magic: Core Spells the SZ section of its "Mythic Spells (A-Z)" chapter.
 * Auto-continued from Claude's AB/CD/EH batches. Cross-referenced to CoreSpells ids.
 */
object MythicMagicCoreSpellsSZ {
    val all = listOf(
        MythicSpellDef(
            "scare",
            "You can affect one additional creature, plus one per 3 mythic tiers, and you increase the maximum Hit Dice of creatures you can affect by your mythic tier. Creatures failing their save are panicked instead of frightened.",
        ),
        MythicSpellDef(
            "scintillating_pattern",
            "The total Hit Dice of creatures affected is equal to your caster level plus your mythic tier, and you add one-half your mythic tier to the Hit Die limits to determine how creatures are affected by the mythic scintillating pattern. Augment: If you expend two uses of mythic power, you use the normal Hit Die limits to determine how creatures are affected but affect a total number of Hit Dice of creatures equal to your mythic tier plus twice your caster level.",
        ),
        MythicSpellDef(
            "screen",
            "Increase the area to one 100-foot cube per level. The illusion created by a mythic screen cannot be detected or dispelled by non-mythic spells or non-mythic creatures.",
        ),
        MythicSpellDef(
            "scrying",
            "You can see and hear the target and its surroundings within 15 feet plus 5 feet for every three mythic tiers. Your chance to successfully cast detect chaos, detect evil, detect good, detect law, detect magic, and message through the scrying sensor is increased by 5% times your mythic tier. In addition, you can penetrate non-mythic protections from divination with a caster level check with a DC of 11 plus the caster level of the protective effect. If the protective spell already allows such a caster level check, you gain a bonus on the check equal to your mythic tier.",
            "If you expend two uses of your mythic power, you can attempt to cast other divination spells through the scrying sensor. The companion divination spell’s level cannot exceed half your mythic tier, and its chance of successfully being cast through the sensor is determined as for the spells noted above, but is reduced by 10% per level of the divination.",
            3,
        ),
        MythicSpellDef(
            "sculpt_sound",
            "Each target of this spell can be given a different sound, and as a standard action you may change the sounds that any or all of the targets within range make. You may grant a bonus or inflict a penalty equal to your mythic tier on Stealth checks made by the targets. You may use this spell to alter a creature’s voice to sound like someone or something else, granting a bonus equal to one-half your mythic tier on Bluff and Disguise checks related to impersonating that individual or that type of creature. 75",
            "If you expend two uses of mythic power, you can deaden targets’ ability to receive sound, deafening them. Creatures that successfully save are not deafened but take a penalty equal to your mythic tier on hearing-based Perception checks. This effect can be removed by any effect that removes deafness.",
        ),
        MythicSpellDef(
            "secret_chest",
            "The chest can hold 2 cu. ft. of goods/caster level and the duration is increased to 1 year. After 1 year, there is a cumulative chance of 5% per week that the chest is irretrievably lost. Once you have recalled the chest you can send it away again as a standard action. You can recall the chest a number of times equal to your mythic tier.",
        ),
        MythicSpellDef(
            "secret_page",
            "You can inscribe one page per mythic tier onto a single mythic secret page, which cannot be detected by non-mythic divinations or dispelled by non-mythic means. Mythic divinations detect a mythic secret page only if the caster succeeds at a caster level check with a DC of 11 plus your caster level plus your mythic tier. The same DC applies for dispelling attempts by mythic creatures or effects.",
            "If you expend two uses of mythic power, you can place a curse upon the mythic secret page, affecting any creature that does not speak the command word as bestow curse. If you expend three uses of mythic power, it affects them as mythic bestow curse.",
            3,
        ),
        MythicSpellDef(
            "secure_shelter",
            "Add your mythic tier to the hardness, break DC, and Disable Device DC, caster level check DC to dispel, and saving throws of the mythic secure shelter, including its door, floor, roof, walls, and windows. In addition, you may increase the length, width, or height of the secure shelter by 5 feet per mythic tier, with additional bunks equal to twice your mythic tier.",
            "If you expend two uses of mythic power, you can implant a harmful spell into the mythic secure shelter to harm intruders, as if using a glyph of warding to create a spell glyph. The level of this companion spell cannot exceed onehalf your mythic tier.",
        ),
        MythicSpellDef(
            "see_invisibility",
            "You can cast this spell on another creature as if it had a range of touch (Will save negates [harmless], SR yes). If you cast it on yourself, you can perceive creatures using mythic invisibility. In addition, if creatures are using a magical effect to obtain a miss chance due to concealment, such as blur, displacement, obscuring mist, or magical darkness, you reduce that miss chance by 5% times your mythic tier. If this reduces the miss chance to zero or less, creatures protected by that effect are not considered to have concealment from you. You do not reduce a miss chance from non-magical effects, environments, or conditions, nor from effects other than concealment, such as a blink spell.",
        ),
        MythicSpellDef(
            "seeming",
            "This spell functions as mythic disguise self for a number of creatures equal to your caster level, lasting for 24 hours. You may choose the appearance of each creature you affect, and can change the appearance of any affected creature within range as a standard action. In addition, you may choose to allow an affected creature to change its own disguise, as if it had cast mythic disguise self.",
        ),
        MythicSpellDef(
            "sepia_snake_sigil",
            "Add your mythic tier to the Perception and Disable Device DC to find or remove a mythic sepia snake sigil as a magical trap and to the caster level check DC to dispel it. It cannot be removed with a non-mythic erase spell. A mythic sepia snake sigil can be triggered a number of times equal to your mythic tier before being discharged.",
        ),
        MythicSpellDef(
            "sequester",
            "The size of the object you can affect increases to one 5-foot cube per level and the duration increases to 1 week per level. You can cast this spell multiple times to sequester an object or structure too large to be covered by a single spell. Non-mythic objects are not allowed a saving throw to resist the mythic sequester.",
        ),
        MythicSpellDef(
            "shades",
            "As mythic shadow conjuration.",
        ),
        MythicSpellDef(
            "shadow_conjuration",
            "Your quasi-real spells are 10% more real than normal (to a maximum of 100%), and non-mythic creatures take a penalty equal to one-half your mythic tier to their Will save to disbelieve the illusory part of the effect.",
            "If you expend two uses of mythic power, your quasi-real spells are 20% more real than normal (to a maximum of 100%).",
        ),
        MythicSpellDef(
            "shadow_conjuration_greater",
            "As mythic shadow conjuration.",
        ),
        MythicSpellDef(
            "shadow_evocation",
            "As mythic shadow conjuration.",
        ),
        MythicSpellDef(
            "shadow_evocation_greater",
            "As mythic shadow conjuration.",
        ),
        MythicSpellDef(
            "shadow_walk",
            "At the end of your journey through the Plane of Shadow, you and the creatures accompanying you can manifest as living shadows while remaining on the Material Plane for a total of one minute for each full hour remaining of the spell’s duration. In shadow form, the targets become incorporeal and gain a fly speed of 30 feet (perfect maneuverability) and darkvision 60 feet, but they gain the light blindness special quality. They take a -4 penalty to saving throws against effects with the light descriptor, and they take full damage from such effects as if they were force effects. Incorporeal creatures have no Strength score and forfeit all armor, shield, and natural armor bonuses (including their enhancement bonuses) to Armor Class. Creatures can transform from their material form to shadow form and vice versa, taking 5 rounds. Mythic creatures using this spell can expend one use of their own mythic power to switch to or from shadow form as a full-round action.",
            "If you expend two uses of your mythic power, the targets of this spell gain total concealment (50% miss chance) while on the Plane of Shadow or in any conditions of dim light or darkness. In addition, they do not gain the light blindness special quality while in shadow form.",
            5,
        ),
        MythicSpellDef(
            "shambler",
            "You may add either the invincible or savage mythic simple template to the shambling mounds you create with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures. 77",
            "If you expend two uses of mythic power, you also add the giant simple template to the shambling mounds you create. Augmented (6th): If you expend two uses of mythic power, you add both the invincible and the savage mythic simple templates.",
        ),
        MythicSpellDef(
            "shapechange",
            "You can duplicate the effect of monstrous physique III, undead anatomy IV, vermin shape II, or the highest-level version of any analogous series of spells that allow a caster to polymorph into a different creature type. Ability score bonuses granted by any polymorph spell you duplicate are increased by 2, ability score penalties are reduced by 2, and increases to natural armor bonus to AC are increased by 1 (granting a +1 bonus if the spell normally grants no bonus). In addition, you may change the range of this spell to touch and target one creature you touch rather than yourself. If the target is a mythic creature, it can spend one use of its own mythic power to shift into a different form allowed by the spell as an immediate action.",
            "If you expend two uses of mythic power, you increase the ability score bonuses granted by the spell by 4 rather than by 2. In addition, you can cast this spell on a number of creatures you touch equal to your mythic tier.",
            4,
        ),
        MythicSpellDef(
            "shield",
            "A mythic shield provides a +6 shield bonus to Armor Class and reflects magic missile attacks directed at you back at their caster.",
        ),
        MythicSpellDef(
            "shield_of_law",
            "Warded creatures gain a +6 deflection bonus to Armor Class and a +6 resistance bonus on saving throws and spell resistance of 25 plus your mythic tier against spells with the chaotic descriptor or that are cast by chaotic creatures. A chaotic creature attempting to possess or exercise mental control over a protected creature takes 1d6 points of damage per 2 caster levels (maximum 10d6) from mental feedback (Will negates). Finally, a chaotic creature that succeeds on a melee attack against a warded creature is affected as the mythic slow spell (Will negates, using the mythic shield of law’s DC), as described in Pathfinder Roleplaying Game Mythic Adventures.",
        ),
        MythicSpellDef(
            "shillelagh",
            "Your mythic shillelagh gains a +2 enhancement bonus to attack and damage rolls, increasing to +3 at 4th mythic tier and +4 at 8th mythic tier. In addition, it becomes entwined with sharp thorns and vines that attach it to you. It deals bludgeoning and piercing damage, and if the mythic shillelagh is dropped or disarmed you can retrieve it as if using a weapon cord.",
            "If you expend two uses of mythic power, you can imbue one of the following weapon special properties into your mythic shillelagh: bane (animals, fey, plants, and vermin only), flaming, frost, shock, thundering. Augmented (6th): If you expend two uses of mythic power, you can imbue one of the following weapon properties instead of those gained at 3rd mythic tier: bane (any), flaming burst, icy burst, shocking burst, spell storing.",
            3,
        ),
        MythicSpellDef(
            "shout_greater",
            "The damage dealt increases to 10d10 points of sonic damage (or 1d10 points of sonic damage per caster level, maximum 20d10, against exposed brittle or crystalline objects or crystalline creatures). Creatures failing their save are stunned for 1d3 rounds and permanently deafened, while those that successfully save take half damage and are deafened for 4d6 rounds. Crystalline creatures take an additional 1d10 points of sonic damage per round for a number of rounds equal to your mythic tier due to destructive harmonic vibrations.",
            "If you expend two uses of mythic power, you can make a caster level check to dispel any magical silence effects and any spells that provide resistance or immunity to sonic damage within the area. Add your mythic tier to this caster level check against non-mythic effects. If an effect of this type is dispelled, it provides no protection against the mythic greater shout.",
        ),
        MythicSpellDef(
            "shrink_item",
            "You can shrink a number of non-magical items equal to your mythic tier or a single magical item. If you target a single non-magical item, the duration changes to permanent.",
        ),
        MythicSpellDef(
            "simulacrum",
            "The mythic simulacrum has DR 10/epic. If you make a simulacrum of yourself, you have a telepathic link with the simulacrum as long as it is within 100 miles of you on the same plane.",
        ),
        MythicSpellDef(
            "slay_living",
            "The damage dealt increases to 12d10 points of damage +2 points per caster level plus 1d6 points of Constitution damage. On a successful save, the target takes 3d10 points of damage +1 point per caster level plus 1d3 points of Constitution damage.",
        ),
        MythicSpellDef(
            "sleet_storm",
            "Add your mythic tier to the DC of Acrobatics checks to move within the area. A mythic sleet storm is treated as an area of extreme cold, as described in the Pathfinder Roleplaying Game Core Rulebook. Creatures remaining prone for more than 1 round within a mythic sleet storm are coated in clinging ice and become entangled as if struck by a tanglefoot bag.",
        ),
        MythicSpellDef(
            "snare",
            "Increase the Perception and Disable Device DCs to find and disarm a mythic snare by your mythic tier, as well as to the Escape Artist or Strength check DCs to escape from it. Add your mythic tier to the mythic snare’s Armor Class, hardness, and hit points. A mythic snare deals 1d6 points of damage per round even if not attached to a tree, and 1d10 points of damage per round if attached to a tree; you may designate this damage to be lethal or nonlethal when you cast the spell. A creature trapped by a mythic snare cannot speak or cast spells with verbal components.",
            "If you expend two uses of mythic power, a mythic snare strangles its target, reducing the number of rounds it can hold its breath by 1d6 rounds for every round it remains entangled. If this reduces the number of rounds the creature can hold its breath to zero, the target must begin making suffocation checks every round, with a penalty equal to one-half your mythic tier.",
            2,
        ),
        MythicSpellDef(
            "soften_earth_and_stone",
            "You reduce the hardness and hit points of any earthen or stone object or structure by an amount equal to your mythic tier. You can also target a non-mythic creature with the earth subtype or that is a construct composed of earth or stone. If the target fails a Fortitude save, its 79 79 natural armor bonus, hardness, and DR/adamantine (if it has it) is reduced by an amount equal to one-half your mythic tier for 1 minute.",
        ),
        MythicSpellDef(
            "song_of_discord",
            "The chance that affected creatures will attack the nearest creature increases by 5% times your mythic tier. In addition, creatures attacking their allies gain a morale bonus on attack and damage rolls equal to one-half your mythic tier. Creatures casting spells or using spell-like abilities to attack their allies gain the same bonus on concentration checks and on caster level checks to overcome spell resistance, but only when casting harmful spells.",
        ),
        MythicSpellDef(
            "soul_bind",
            "You can trap a soul that has been dead up to 1 hour per level. In addition, when you cast this spell on a non-mythic creature, you reduce the cost of the black sapphire component by 1,000 gp times your mythic tier (minimum 1,000 gp). Add your mythic tier to the hardness and hit points of the gem used in this spell, as well as to the caster level check DC to dispel this spell.",
        ),
        MythicSpellDef(
            "sound_burst",
            "The damage dealt increases to 2d6 plus your mythic tier, and creatures in the area are deafened for a number of rounds equal to half your mythic tier (reduced to 1 round with a successful Fortitude save).",
        ),
        MythicSpellDef(
            "speak_with_animals",
            "You gain a bonus equal to your mythic tier on Bluff, Diplomacy, Handle Animal, Intimidate, Sense Motive, and wild empathy checks with animals, and when using a language-dependent effect on an animal you increase the caster level and save DC of the effect by 1.",
            "If you expend two uses of mythic power, you can make one suggestion (as the spell) to an animal at any point during the spell’s duration.",
            3,
        ),
        MythicSpellDef(
            "speak_with_dead",
            "You gain a bonus equal to your mythic tier on Sense Motive checks to oppose the Bluff check of a dead spirit that attempts to deceive you. In addition, you can cast this spell to ask questions of an undead creature, though the undead creature must be restrained, controlled, or friendly to you and remain within 10 feet of you during the spell’s entire casting time.",
            "If you expend two uses of mythic power, you can cast this spell without any physical remains of the deceased creature, though if you are not at its grave site or the place of its death it gains a +4 bonus to its Will save.",
            3,
        ),
        MythicSpellDef(
            "speak_with_plants",
            "You gain a bonus equal to your mythic tier on Bluff, Diplomacy, Intimidate, and Sense Motive checks with plants, and when using a language-dependent effect on a plant creature you increase the caster level and save DC of the effect by 1.",
            "If you expend two uses of mythic power, you can make one suggestion (as the spell) to a plant creature at any point during the spell’s duration.",
            3,
        ),
        MythicSpellDef(
            "spectral_hand",
            "Add your mythic tier to the natural armor bonus of your mythic spectral hand. The h and also gains a number of temporary hit points equal to twice your mythic tier.",
            "If you expend two uses of mythic power, the level of spells you can deliver through a mythic spectral h and is increased by one for every 2 mythic tiers.",
            2,
        ),
        MythicSpellDef(
            "spell_immunity",
            "You may choose a number of additional spells to which the target is immune equal to one-half your mythic tier. In addition, if the target is about to be affected by a spell of 4th level or lower to which it is not immune, as an immediate action the target may choose to become immune to that spell by forfeiting a number of spells previously chosen when casting this spell equal to the level of the new spell to which it is becoming immune.",
        ),
        MythicSpellDef(
            "spell_immunity_greater",
            "As mythic spell immunity, but you may gain immunity to spells up to 8th level.",
        ),
        MythicSpellDef(
            "spell_resistance",
            "You add your mythic tier to the target’s spell resistance against non-mythic spells.",
        ),
        MythicSpellDef(
            "spell_turning",
            "Add your mythic tier to the number of spell levels that can be reflected.",
        ),
        MythicSpellDef(
            "spellstaff",
            "You can store a number of spells in your spellstaff up to one-half your mythic tier, as long as the total number of spell levels stored within it does not exceed your caster level plus your mythic tier.",
        ),
        MythicSpellDef(
            "spike_growth",
            "The damage increases to 2d4 points of damage plus 1 point of bleed damage. Add your mythic tier to the Perception DC to notice the mythic spike growth.",
            "If you expend two uses of mythic power, a creature failing a Reflex save against mythic spike growth becomes entangled and unable to move. An entangled creature can break free as a move action with a Strength check or Escape Artist check against a DC equal to the spell’s save DC plus your mythic tier.",
        ),
        MythicSpellDef(
            "stabilize",
            "You can cast this spell as an immediate action. You immediately end any bleed effect from a non-mythic source affecting the target, as long as the target is below 0 hit points.",
        ),
        MythicSpellDef(
            "statue",
            "Add your mythic tier to the hardness of the subject’s statue form, and the subject can take on Stealth checks to hide in plain sight as an ordinary statue, adding your mythic tier on any Stealth checks it makes in rocky environments or areas where other statues are present. In addition, the subject can change into its mythic statue form as an immediate action. In addition, the target may choose to shrink or enlarge itself by one size category when it assumes mythic statue form. When it returns to its normal form, it resumes its normal size. The subject cannot enlarge itself into an space occupied by another creature or object.",
            "If you expend two uses of mythic power, the subject’s skin becomes stone-like even in its normal form, granting it DR/adamantine equal to your mythic tier.",
        ),
        MythicSpellDef(
            "status",
            "You are aware of the hit point level of your comrades as the deathwatch spell as well as their conditions and status effects. In addition, when a comrade linked by this spell fails a saving throw that causes them to gain one of the listed conditions, as an immediate action you can spend one use of your mythic power to add your surge die to their saving throw. If your comrade has already used a mythic surge to add to their saving throw, they can use your roll or theirs, whichever is higher, but the surges do not stack.",
        ),
        MythicSpellDef(
            "stone_tell",
            "You gain the ability to converse with any creature with the earth subtype as though you shared a common language, and you increase the caster level and save DC of any language-dependent effect you use against a creature with the earth subtype by 1. In addition, your intuitive communion with the stone grants you the stonecunning racial ability as if you were a dwarf. If you already have stonecunning or improved stonecunning, the bonuses for that ability are doubled. You also gain tremorsense with a range of 10 feet, plus 5 feet times your mythic tier, and as a move action you can converse with the stone to gain a description of any creature you detect with your tremorsense. If you are underground or in a building made primarily of stone, nearby stones shout a warning to you if you trigger a trap, granting you a dodge bonus to AC and a bonus to Reflex saving throws equal to one-half your mythic tier. 81",
        ),
        MythicSpellDef(
            "stone_to_flesh",
            "You can restore a number of petrified creatures equal to your mythic tier to their normal state, and such creatures add your mythic tier as a bonus to their Fortitude save to survive the process. If you target a stone object, increase the length and diameter of the cylinder you can affect by a number of feet equal to your mythic tier.",
        ),
        MythicSpellDef(
            "suggestion_mass",
            "This spell loses the language-dependent descriptor and can affect a number of targets equal to your caster level plus your mythic tier. All targets must be within range, but they need not be within 30 feet of each other.",
            "If you expend two uses of mythic power as a full -round action, you can cast this spell and implant a number of different mythic suggestions equal to your mythic tier. You decide which target receives which suggestion, but each creature can be targeted with only one of your suggestions with each casting of the spell.",
        ),
        MythicSpellDef(
            "summon_instrument",
            "Your summoned instruments can be played by anyone, and their melodies are so sweet that they provide a bonus to Perform checks equal to one-half your mythic tier.",
            "If you expend two uses of mythic power, you can summon a quasi-real instrument too large for you to carry, such as a piano or organ. The instrument must appear on a solid surface strong enough to support it, and it disappears if you summon another larger-than-normal instrument. Creatures can push the instrument aside with a DC 10 Strength check. The instrument has hardness 0 and hit points equal to your mythic tier, and dissolves into nothingness if destroyed.",
        ),
        MythicSpellDef(
            "summon_monster_i",
            "The monsters you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can apply the entropic or resolute simple template in place of the celestial or fiendish template.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "summon_monster_ii",
            "The monsters you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can apply the entropic or resolute simple template in place of the celestial or fiendish template.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "summon_monster_iii",
            "The monsters you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can apply the entropic or resolute simple template in place of the celestial or fiendish template.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "summon_monster_iv",
            "The monsters you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can apply the entropic or resolute simple template in place of the celestial or fiendish template.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "summon_monster_v",
            "The monsters you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can apply the entropic or resolute simple template in place of the celestial or fiendish template.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "summon_monster_vi",
            "The monsters you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can apply the entropic or resolute simple template in place of the celestial or fiendish template.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "summon_monster_vii",
            "The monsters you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can apply the entropic or resolute simple template in place of the celestial or fiendish template.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "summon_monster_viii",
            "The monsters you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can apply the entropic or resolute simple template in place of the celestial or fiendish template.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "summon_monster_ix",
            "The monsters you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can apply the entropic or resolute simple template in place of the celestial or fiendish template.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "sunburst",
            "The damage dealt increases to 6d8 points of damage, 12d8 against creatures to which sunlight is harmful or unnatural, and 1d8 points of damage per level (maximum 25d8) against undead, fungi, molds, oozes, and slimes. Creatures that succeed on their saving throws are blinded for at least 1 round; they may attempt a new save each round at the end of their turn to reduce the effect to dazzled. A new save is allowed each round to remove the dazzled condition. Creatures that fail their saving throws are fatigued by sunstroke, and their eyes are completely destroyed by the blast, requiring a regenerate spell to restore sight; remove blindness is ineffective.",
        ),
        MythicSpellDef(
            "symbol_of_death",
            "The hit point limit for this spell is increased by 10 hit points times your mythic tier. In addition, the saving throw for this spell becomes Fortitude partial, and creatures that successfully save against the symbol gain a temporary negative level that lasts a number of hours equal to your mythic tier. In addition, the bodies of non-mythic creatures that fail their saving throw are consumed in an eruption of divine energy, as the destruction spell. Add your mythic tier to the DC to find or disarm a mythic symbol of death and to the DC of the caster level check to remove the symbol with a non-mythic dispel magic.",
        ),
        MythicSpellDef(
            "symbol_of_fear",
            "The saving throw for this spell becomes Will partial, and creatures that successfully save against the symbol become shaken for as long as they remain within 60 feet. In addition, non-mythic creatures that fail their saving throw take 1d4 points of Wisdom damage in addition to the symbol’s normal effects. Add your mythic tier to the DC to find or disarm a mythic symbol of fear and to the DC of the caster level check to remove the symbol with a non-mythic dispel magic.",
        ),
        MythicSpellDef(
            "symbol_of_insanity",
            "The saving throw for this spell becomes Will partial, and creatures that successfully save against the symbol become fascinated for at least 1 round. They can make a saving throw at the end of each turn to end the fascinated effect, and it also ends if their line of sight to the symbol is blocked or if they move or are moved more than 60 feet from the symbol. Creatures that fail their saving throw are affected as mythic confusion, as described in Pathfinder Roleplaying Game Mythic Adventures, and non-mythic creatures that fail their saving throw are also take 1d4 points of Intelligence damage. Add your mythic tier to the DC to find or disarm a mythic symbol of insanity and to the DC of the caster level check to remove the symbol with a non-mythic dispel magic.",
        ),
        MythicSpellDef(
            "symbol_of_pain",
            "The saving throw for this spell becomes Fortitude partial, and creatures that successfully save against the symbol take a -2 penalty to attack rolls, skill checks, and ability checks as long as they remain within 60 feet. In addition, creatures that fail their saving throw become sickened by pain in addition to the symbol’s normal effects. Add your mythic tier to the DC to find or disarm a mythic symbol of pain and to the DC of the caster level check to remove the symbol with a non-mythic dispel magic.",
        ),
        MythicSpellDef(
            "symbol_of_persuasion",
            "The saving throw for this spell becomes Will partial, and creatures that successfully save against the symbol take a -2 penalty to Wisdom checks, Wisdom-based skill checks, and Will saves for as long as they remain within 60 feet. In addition, non-mythic creatures that fail their saving throw take 1d4 points of Charisma damage in addition to the symbol’s normal effects. Add your mythic tier to the DC to find or disarm a mythic symbol of persuasion and to the DC of the caster level check to remove the symbol with a non-mythic dispel magic.",
        ),
        MythicSpellDef(
            "symbol_of_sleep",
            "The saving throw for this spell becomes Will partial, and creatures below the Hit Die limit that successfully save against the symbol become fatigued for as long as they remain within 60. The Hit Die limit to be affected by a mythic symbol of sleep is equal to 10 plus your mythic tier. Creatures above this limit cannot be put to sleep by the symbol but do become fatigued on a failed Will save. Add your mythic tier to the DC to find or disarm a mythic symbol of sleep and to the DC of the caster level check to remove the symbol with a non-mythic dispel magic.",
        ),
        MythicSpellDef(
            "symbol_of_stunning",
            "The saving throw for this spell becomes Will partial, and creatures that successfully save against the symbol become staggered for at least 1 round. They can make a new saving throw each round at the end of their turn to remove this condition, and it is immediately removed if they move more 83 83 than 60 feet from the mythic symbol of stunning. Non-mythic creatures that fail their saving throw are staggered in the same fashion after the duration of their stun expires. Add your mythic tier to the DC to find or disarm a mythic symbol of stunning and to the DC of the caster level check to remove the symbol with a non-mythic dispel magic.",
        ),
        MythicSpellDef(
            "symbol_of_weakness",
            "The saving throw for this spell becomes Fortitude partial. Creatures failing their save take 3d10 points of Strength damage, and non-mythic creatures also become fatigued. Creatures that successfully save take 1 point of Strength damage each round that they begin their turn within 60 feet. Add your mythic tier to the DC to find or disarm a mythic symbol of weakness and to the DC of the caster level check to remove the symbol with a non-mythic dispel magic.",
        ),
        MythicSpellDef(
            "sympathetic_vibration",
            "The casting time decreases to 1 round and the damage dealt increases to 2d12 points of damage per round.",
        ),
        MythicSpellDef(
            "sympathy",
            "You can choose an additional number of alignments or specific kinds of creatures equal to half your mythic tier to affect with this spell. Alternatively, mythic sympathy can be cast to affect all creatures of one creature type (and subtype, if a humanoid or outsider). Creatures that fail their saves and are forced to leave the area or object (or that succeed at their initial save but fail a subsequent save) are affected as crushing despair until they return to it. Mythic sympathy cannot be dispelled by a non-mythic effect unless the caster level of the dispelling caster equals or exceeds yours.",
        ),
        MythicSpellDef(
            "telekinetic_sphere",
            "Add your mythic tier to your caster level for determining the diameter of the sphere. You can move up to 5,000 pounds plus 1,000 pounds per mythic tier of creatures and objects by concentration. The distance you can move the sphere each round increases by 5 feet per mythic tier.",
        ),
        MythicSpellDef(
            "telepathic_bond",
            "You may link the minds of a number of additional creatures equal to one-half your mythic tier. Linked creatures gain a +4 bonus from flanking or the aid another action when that bonus is provided by a creature with which it shares a mythic telepathic bond. Creatures can sense the direction of any other creature sharing their bond by concentrating as a move action. If a bonded creature is affected by a non-mythic mind-affecting effect, all creatures in the mythic telepathic bond are immediately aware of it, and they gain a bonus equal to your mythic tier on Sense Motive checks to notice if another bonded creature and has been charmed or dominated by a mythic effect or mythic creature.",
        ),
        MythicSpellDef(
            "teleport",
            "You may teleport willing creatures within 5 feet times your mythic tier, without needing to touch them. In addition, when rolling to see if you arrive on target, you may roll twice and select the better result.",
            "If you expend one additional use of mythic power, all targets of the spell can teleport back to their point of origin after a time interval you specify, up one round per mythic tier. Creatures that are dead at that point in time are not teleported back, nor are any items they carry. Augmented (3rd): If you expend two uses of mythic power, you may teleport one additional willing creature of any size per 3 mythic tiers.",
        ),
        MythicSpellDef(
            "teleport_greater",
            "You may teleport willing creatures within 5 feet times your mythic tier, without needing to touch them. In addition, if you are within 1 mile per caster level of the destination, you can attempt to teleport into an area that is warded by a non-mythic effect that blocks teleportation, such as antimagic field, dimensional lock, or forbiddance by making a caster level check with a DC of 15 plus the caster level of the effect, adding your mythic tier to the caster level check.",
            "If you expend one additional use of mythic power, all targets of the spell can teleport back to their point of origin after a time interval you specify, up one round per mythic tier. Creatures that are dead at that point in time are not teleported back, nor are any items they carry. Augment (3rd): If you expend two uses of mythic power, you may teleport one additional willing creature of any size per 3 mythic tiers.",
        ),
        MythicSpellDef(
            "teleport_object",
            "You can teleport one touched object of up to 500 lbs. per level and up to 10 cubic feet per level. Alternatively, you can teleport a number of objects equal to your mythic tier whose total weight does not exceed 100 lbs. per level. If you teleport the target object into the Ethereal Plane, the faint magical aura cannot be detected by non-mythic means and you add your mythic tier to the caster level check DC to dispel the effect and retrieve the vanished item. Objects you teleport with this spell must be free-standing; you cannot teleport a portion of a larger structure or object, nor can you teleport an object that contains creatures.",
            "If you expend two uses of mythic power, you can teleport a touched object of any weight, as long as it fits within one 10foot cube per level. You may teleport one additional unattended object of the same size that is within 60 feet for every two uses of mythic power you expend. If you are at least 9th mythic tier and expend five uses of mythic power, you can teleport an object of any weight as long as it fits within a cube that is 10 feet per level on each side.",
            6,
        ),
        MythicSpellDef(
            "teleportation_circle",
            "A mythic teleportation circle has a radius of 10 feet, plus 5 feet per 5 mythic tiers. Add your mythic tier to the Perception and Disable Device DC to find or disarm the trap, as well as to the DC to dispel the mythic teleportation circle.",
            "If you expend two uses of mythic power, the mythic teleportation circle allows two-way travel.",
            6,
        ),
        MythicSpellDef(
            "temporal_stasis",
            "You can cast this spell as an immediate action upon yourself or an adjacent ally. If you cast this spell upon an unwilling target, add your mythic tier to the caster level check to dispel the effect.",
            "If you expend two uses of mythic power, you can affect a number of targets equal to one-half your mythic tier within close range (25 ft. + 5 ft./2 levels).",
        ),
        MythicSpellDef(
            "tiny_hut",
            "Increase the highest temperature and decrease the lowest temperature your mythic tiny hut can withstand by 5 degrees per mythic tier. For example, a mythic tiny hut created by a 6th-tier caster could withstand temperatures as low as -30 degrees and as high as 130 degrees. A mythic tiny hut can withstand winds up to hurricane force, but tornado-force winds (175+ mph) destroy it.",
            "If you expend two uses of mythic power, your mythic tiny hut blocks out magical precipitation or weather effects created by spells of up to 3rd level, increasing by 1 spell level for every 2 mythic tiers.",
        ),
        MythicSpellDef(
            "tongues",
            "The target gains the ability to communicate simultaneously in a number of languages equal to your mythic tier. Its voice cuts clearly through ambient noise, granting a bonus equal to twice your mythic tier to Perception checks to hear its speech, and its voice is so commanding that the caster level and save DC of any language-dependent effects it uses are increased by 1",
        ),
        MythicSpellDef(
            "touch_of_fatigue",
            "You deal 1 point of Strength damage to the target if it fails its saving throw. 85",
        ),
        MythicSpellDef(
            "touch_of_idiocy",
            "Increase the penalty to Intelligence, Wisdom, and Charisma scores to 1d10. When the spell ends, whether due to being dispelled or its duration expiring, the target takes 1 point of Intelligence, Wisdom, and Charisma damage (Will negates this ability damage).",
        ),
        MythicSpellDef(
            "transmute_metal_to_wood",
            "Add your mythic tier to caster level checks to overcome the effective spell resistance of non-mythic magical items made of metal. Constructs made of metal within the area of effect are treated as magical items for the purpose of effective spell resistance (even if normally immune to magic, such as golems). If the construct does not have a caster level, its effective spell resistance is equal to 20 + its Hit Dice. A metal construct transmuted to wood loses 5 points of hardness or damage reduction and a -2 penalty to attack rolls, damage rolls, and Armor Class, and it gains vulnerability to fire.",
        ),
        MythicSpellDef(
            "transmute_mud_to_rock",
            "You can cause the mud to surge into any adjacent square, causing any creature in those squares to become entangled (Reflex negates) in the mud which then hardens into stone. Creatures trapped in the stone that try to break free must break the stone with a Strength check (DC 20 plus one-half your caster level plus your mythic tier) or smash through the stone (hardness 8 plus one-half your mythic tier, hit points 5 times your caster level).",
            "If you expend two uses of your mythic power, you can crudely sculpt the area of mud before solidifying it into stone, making pillars, troughs, pits, and walls up to 10 feet high or 10 feet deep. Creatures standing in an area that you turn into a pit gain a DC 20 Reflex save to escape to the edge of the pit if it is within 10 feet. This movement does not provoke attacks of opportunity.",
        ),
        MythicSpellDef(
            "transmute_rock_to_mud",
            "You can affect worked stone with this spell, though the volume you can affect is reduced to two one-foot cubes per mythic tier times your caster level. If you use this spell to create a cavein in a natural tunnel or cavern, it deals 8d10 points of damage to creatures caught beneath it and creatures failing their Reflex save are pinned and must hold their breath or begin to suffocate. They can escape the mud with a Strength check, Escape Artist check, or Swim check with a DC of 10 plus your caster level plus your mythic tier.",
            "If you expend two uses of your mythic power, you can affect two 5-foot cubes per mythic tier times your caster level of worked stone.",
            7,
        ),
        MythicSpellDef(
            "transport_via_plants",
            "You can transport yourself and other creatures through plants one size category smaller than you, plus an additional size category smaller for every 3 mythic tiers. A Medium-sized druid could travel through a Small plant at 1st mythic tier, Tiny at 3rd, Diminutive at 6th, and Fine at 9th mythic tier.",
            "If you expend two uses of mythic power, you may transport one additional willing creature of any size per 3 mythic tiers.",
            3,
        ),
        MythicSpellDef(
            "trap_the_soul",
            "If you use the spell completion version of this spell, the gem does not shatter if the target’s save or spell resistance is successful in avoiding the effect. In addition, when you cast this spell on a non-mythic creature, you reduce the cost of the black sapphire component by 1,000 gp times your mythic tier (minimum 1,000 gp). Add your mythic tier to the hardness and hit points of the gem used in this spell, as well as to the caster level check DC to dispel this spell.",
        ),
        MythicSpellDef(
            "tree_shape",
            "Add your mythic tier to the natural armor bonus to AC you gain while in tree shape. In addition, you can resume your normal form as a free action and then switch back into mythic tree shape a number of times equal to your mythic tier during the spell’s duration. You can assume the form of a different tree, shrub, or tree trunk each time you resume tree shape.",
        ),
        MythicSpellDef(
            "tree_stride",
            "Add your mythic tier to the number of times you can move into a tree (and pass from one tree to another). You can move into and out of a tree as part of a single move action, whether you move out of it physically or by transporting to a different tree. If a tree you occupy is killed or burned, you can expend one use of mythic power as an immediate action to exit the tree or transport yourself into another tree before you are slain as well, though the shock of this near-death experience deals 1d6 points of Constitution damage.",
        ),
        MythicSpellDef(
            "true_resurrection",
            "You can cast this spell with a less costly material component by spending one use of your mythic power for every 5,000 gp by which you reduce the value of the diamond material component (to a minimum of 5,000 gp).",
            "If you expend two uses of your mythic power, you can cast this spell with a casting time of 1 round. Augmented (6th): If you expend three uses of your mythic power, you can cast this spell on yourself as an immediate action when you are killed.",
        ),
        MythicSpellDef(
            "true_seeing",
            "The target gains the ability to see through natural or magical fog and weather effects and grants a bonus equal to your mythic tier to all Perception checks. In addition, you can penetrate non-mythic protections from divination with a caster level check with a DC of 11 plus the caster level of the protective effect. If the protective spell already allows such a caster level check, you gain a bonus on the check equal to your mythic tier.",
            "If you expend two uses of your mythic power, you can cast this spell without a costly material component.",
            3,
        ),
        MythicSpellDef(
            "undeath_to_death",
            "The number of Hit Dice of undead creatures that you can destroy increases to 1d6 per caster level (maximum 20d6). Add your mythic tier to the maximum HD of undead creatures that can be affected by the spell.",
            "If you expend two uses of mythic power, undead creatures that succeed on their saves take 1d6 points of damage per tier. 87",
            6,
        ),
        MythicSpellDef(
            "undetectable_alignment",
            "If the target of this spell takes damage from an effect that harms them because of their alignment, such as a holy weapon or chaos hammer spell, that damage is reduced by an amount equal to your mythic tier.",
        ),
        MythicSpellDef(
            "unhallow",
            "The area is increased to a 60-foot radius and the target site is warded by a mythic magic circle against good effect, and the DC to resist negative channeled energy is increased by an additional amount equal to half your mythic tier, while the DC to resist positive channeled energy is decreased by an additional amount equal to half your mythic tier.",
            "If you expend two uses of mythic power per level of the companion spell you attach to mythic unhallow, that companion spell is made permanent instead of lasting only one year.",
            3,
        ),
        MythicSpellDef(
            "unholy_aura",
            "Warded creatures gain a +6 deflection bonus to Armor Class and a +6 resistance bonus on saving throws and spell resistance of 25 plus your mythic tier against good spells and spells cast by good creatures. A good creature attempting to possess or exercise mental control over a protected creature takes 1d6 points of damage per 2 caster levels (maximum 10d6) from mental feedback (Will negates). Finally, a good creature that succeeds on a melee attack against a warded creature takes 1d10 points of Strength damage (Fortitude negates).",
        ),
        MythicSpellDef(
            "unseen_servant",
            "Add your mythic tier to the Strength score and hit points of the mythic unseen servant. In addition, you can imbue your mythic unseen servant with a number of skill ranks equal to your mythic tier. You cannot imbue ranks in a skill in which you do not have ranks, and the mythic unseen servant can have a maximum of half the number of ranks that you have in each skill. A mythic unseen servant has no class skills and has ability modifiers of +0 for all ability scores except Strength.",
        ),
        MythicSpellDef(
            "veil",
            "Add your mythic tier to any Disguise checks you make as part of this spell. In addition, this illusion cannot be detected or penetrated by non-mythic divination effects unless their caster succeeds at a caster level check with a DC of 15 plus your caster level plus your mythic tier. Add your mythic tier to the Will disbelief DC for non-mythic creatures to see through a mythic veil.",
        ),
        MythicSpellDef(
            "ventriloquism",
            "You may cause any language-dependent or sonic effect you create to originate from any point within range of mythic ventriloquism. Treat that point as your location for determining the range and area of any such effects.",
            "If you expend two uses of mythic power, you eliminate the verbal component of this spell, and while this spell is in effect you can cast spells even while in an area of magical silence, as long as an area outside the silence is within range of your mythic ventriloquism.",
        ),
        MythicSpellDef(
            "virtue",
            "The target gains temporary hit points equal to 1 + one-half your mythic tier.",
        ),
        MythicSpellDef(
            "vision",
            "As mythic legend lore, but you also add your mythic tier to the caster level check if you cast this spell when the person, place, or object is present at the time of casting. You are fatigued for only 1 hour after casting the spell.",
        ),
        MythicSpellDef(
            "wail_of_the_banshee",
            "The damage dealt increases to 15 points of per level of the caster, and creatures failing their save are permanently deafened and cower in fear for at least 1 round. Cowering creatures can save again each round at the end of their turn to recover from cowering. Creatures that succeed on their saving throw are deafened and shaken for a number of rounds equal to your mythic tier. Creatures deafened by this spell can still hear (and be affected by) this spell or the wail of an actual banshee.",
            "If you expend two uses of mythic power, you can make a caster level check to dispel all magical silence effects in the area, as well as any spell effects that grant protection against or immunity to death effects or fear effects. This includes effects that provide saving throw bonuses that apply specifically against death and fear effects, but not save bonuses that apply against all effects. Any effects that are dispelled provide no protection against the mythic wail of the banshee.",
        ),
        MythicSpellDef(
            "warp_wood",
            "Add your mythic tier to the number of Small objects you can target with this spell. The target objects can be anywhere within range and need not be within a 20-foot radius.",
            "If you expend two uses of mythic power, you can target plant creatures or constructs made of wood with this spell, based on their size as if they were objects, dealing 1d4 points of Dexterity damage (Will negates).",
        ),
        MythicSpellDef(
            "water_breathing",
            "This spell provides a bonus to Swim checks equal to your mythic tier, and any pressure damage or nonlethal cold damage dealt to a creature using this spell by exposure to deep water (or effects that duplicate deep water) is reduced by an amount equal to your mythic tier.",
            "If you expend two uses of mythic power, creatures gain a swim speed equal to one-half their l and speed. At the 6th mythic tier, they gain a swim speed equal to their l and speed.",
            3,
        ),
        MythicSpellDef(
            "water_walk",
            "While standing on a liquid surface, creatures using this spell gain a bonus on Acrobatics checks and to their combat maneuver defense against bull rush, drag, reposition, and trip combat maneuvers equal to one-half your mythic tier. In addition, damage caused by walking across a dangerous liquid surface such as molten lava is reduced by an amount equal to your mythic tier.",
        ),
        MythicSpellDef(
            "waves_of_exhaustion",
            "Non-mythic creatures become exhausted even if they are normally immune to exhaustion and take 1d3 points of Strength and Dexterity drain. If already exhausted, they are staggered for a number of rounds equal to your mythic tier. Mythic creatures become exhausted and take 1d3 points of Strength and Dexterity damage; if already exhausted, they take ability damage but are not otherwise affected.",
        ),
        MythicSpellDef(
            "waves_of_fatigue",
            "Non-mythic creatures become fatigued even if they are normally immune to fatigue and take 1d2 points of Strength and Dexterity drain. Non-mythic creatures that are already fatigued become exhausted. Mythic creatures become fatigued and take 1d2 points of Strength and Dexterity damage; if already fatigued, they take the ability damage but do not become exhausted.",
        ),
        MythicSpellDef(
            "weird",
            "This spell affects all targets as mythic phantasmal killer, as described in Chapter 3 of Pathfinder Roleplaying Game Mythic Adventures.",
        ),
        MythicSpellDef(
            "whispering_wind",
            "The range increases to 10 miles per level and add 5 words per mythic tier to the message your mythic whispering wind can deliver.",
        ),
        MythicSpellDef(
            "wind_walk",
            "Creatures made gaseous with this spell are treated as if using mythic gaseous form, as described in Pathfinder Roleplaying Game Mythic Adventures, though they can also be blown along at up to 600 feet per round as the wind walk spell. Creatures using mythic wind walk have total concealment (50% miss chance) when within or adjacent to an area of natural or magical fog or mist. Mythic creatures affected by this spell can expend one use of their own mythic power to transition from gaseous form to normal (or the reverse) as a full-round action. 89",
            "If you expend two uses of mythic power, the targets of this spell gain the ability to see through mist, fog, smoke, and similar obscurement without impairment. This ability persists only while in gaseous form.",
        ),
        MythicSpellDef(
            "wind_wall",
            "The miss chance for ranged weapons other than arrows and bolts that pass through the wind wall is increased to 50%. Giant-thrown boulders, siege engine projectiles, and similar massive ranged weapons passing through the wind wall have a 20% miss chance.",
            "If you expend two uses of mythic power, giant-thrown boulders, siege engine projectiles, and similar massive ranged weapons passing through the wind wall have a 50% miss chance while smaller ranged weapons are automatically deflected. In addition, Medium and smaller creatures cannot pass through the wind wall unless they succeed on a DC 10 Strength check or DC 20 Fly check; this check is made as part of their movement and does not require a separate action.",
            3,
        ),
        MythicSpellDef(
            "wood_shape",
            "You can maintain concentration on mythic wood shape for a number of rounds equal to your caster level. Each round after the first, you can shape 5 additional cubic feet of wood, with an instantaneous duration. The percentage chance that an item with moving parts won’t work is decreased by 5% times your mythic tier (minimum 0%).",
        ),
        MythicSpellDef(
            "word_of_recall",
            "You may add your mythic tier to concentration checks made to cast this spell defensively. You can use this spell to teleport into an area that you have warded against teleportation without needing to make a check. In addition, you may use this spell to teleport even while subject to a non-mythic effect that blocks teleportation, such as antimagic field, dimensional anchor, dimensional lock, or forbiddance, with a successful caster level check against a DC of 15 plus the caster level of the effect, adding your mythic tier as a bonus to the check.",
        ),
        MythicSpellDef(
            "zone_of_silence",
            "You can cast this spell on another creature with a range of touch (Will negates (harmless), SR yes). The subject of the spell can dismiss its effects. In addition, if an effect would deal sonic damage to creatures within the mythic zone of silence, that sonic damage is converted into a deflective energy field of compressed sound that grants creatures within the mythic zone of silence a +2 circumstance bonus to Armor Class and on Reflex saves. This energy field discharges one hit point of stored sonic damage each round. In addition, if a hostile creature enters a mythic zone of silence, as an immediate action the subject of the spell can discharge some or all of the remaining sonic damage, dealing that sonic damage to the hostile creature (Fortitude half). If the hostile creature fails its saving throw, it is deafened for 2d6 rounds.",
        ),
        MythicSpellDef(
            "zone_of_truth",
            "All Bluff checks within the zone of truth have a penalty equal to your mythic tier. This penalty is halved for creatures that succeed on their Will save.",
        ),
    )
}

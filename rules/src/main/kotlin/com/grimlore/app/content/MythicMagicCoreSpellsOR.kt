package com.grimlore.app.content

import com.grimlore.app.model.MythicSpellDef

/** Mythic Magic: Core Spells the OR section of its "Mythic Spells (A-Z)" chapter.
 * Auto-continued from Claude's AB/CD/EH batches. Cross-referenced to CoreSpells ids.
 */
object MythicMagicCoreSpellsOR {
    val all = listOf(
        MythicSpellDef(
            "obscure_object",
            "The duration of this spell is increased to 24 hours, and you make the target object difficult to find by normal observation, with a penalty equal to your mythic tier on Perception checks to notice the object (including checks made to recognize a disguised or camouflaged object for what it truly is).",
        ),
        MythicSpellDef(
            "open_close",
            "Increase the weight of the object you can affect to 50 pounds per mythic tier. In addition, you can use this spell to assist a creature trying to open a closure, granting a +2 circumstance bonus to their Strength check or Disable Device check, or that is trying to close (or hold closed) an opening held open by another creature, granting a +2 bonus to their opposed Strength check to push or hold the door closed. This bonus increases by 1 for every 3 mythic tiers you have. 65",
        ),
        MythicSpellDef(
            "overland_flight",
            "The fly speed increases to 60 feet (or 40 feet if wearing medium or heavy armor, or if carrying a medium or heavy load), with an additional bonus on Fly checks equal to your mythic tier. If you cast this spell on a mount, its rider gains a bonus equal to your mythic tier on Ride checks to avoid being dismounted. The subject can cover 96 miles in an 8-hour period of flight (or 64 miles at a speed of 40 feet). The subject is treated as one size larger than its actual size for the purpose of being checked or blown away by strong winds.",
        ),
        MythicSpellDef(
            "pass_without_trace",
            "When in natural surroundings (not urban or constructed dungeon areas), the subjects of this spell take no penalty to Stealth while moving faster than half speed, though they cannot use Stealth while attacking, running, or charging.",
            "If you expend two uses of your mythic power, all targets of the spell gain a bonus equal to one-half your mythic tier to saving throws against divination spells while in natural surroundings.",
        ),
        MythicSpellDef(
            "passwall",
            "You can create a mythic passwall through walls made of metal, treating each inch of thickness as 5 feet of stone. Add 5 feet times one-half your mythic tier to the depth of the passage you create. Rather than increasing the passage’s depth, you can add a number of feet equal to your mythic tier to its height and width.",
        ),
        MythicSpellDef(
            "permanent_image",
            "Increase the area to one 20-foot cube per caster level. A mythic permanent image is not disrupted by being attacked or interacted with, and it does not detect as magical or illusory to any form of non-mythic divination unless the caster succeeds at a caster level check with a DC of 11 plus your caster level plus your mythic tier. Add your mythic tier to the DC of caster level checks made to dispel a mythic permanent image, and if dispelled by a non-mythic effect the mythic permanent image returns 24 hours later.",
            "If you expend two uses of mythic power, increase the area to a 200-foot-radius emanation, and it cannot be detected or revealed as an illusion by non-mythic effects, including senses like blindsight and tremorsense.",
            6,
        ),
        MythicSpellDef(
            "persistent_image",
            "This functions as mythic major image, but it follows a script determined by you, including intelligible speech. In addition, the illusion adapts to changing conditions. Illusory creatures and objects show damage if attacked and appear to react naturally, apparently “dying” and falling to the ground if dealt damage. You may include a number of specific triggered variations equal to your mythic tier wherein the scripted illusion changes if the trigger action you stipulate occurs. Each triggered variation in your programmed script lasts one minute, and can be set to trigger as a magic mouth spell.",
        ),
        MythicSpellDef(
            "phantom_trap",
            "A mythic phantom trap cannot be detected as illusory by non-mythic divinations unless the caster succeeds at a caster level check with a DC equal to 15 plus your caster level plus your mythic tier. In addition, any creature who “finds” the phantom trap becomes obsessed with figuring out how to disarm it, becoming fascinated for a number of minutes equal to your mythic tier (Will negates). This is an illusion (pattern) effect.",
            "If you expend two uses of mythic power, when a mythic phantom trap is discovered the creature that finds it and any of their allies become shaken as long as they remain within 10 feet of the object upon which the spell was cast (Will negates).",
        ),
        MythicSpellDef(
            "phase_door",
            "You extend the length of the mythic phase door by 5 feet per mythic tier, and you add your mythic tier to the number of times the mythic phase door can be used. You can take creatures larger than Medium through a mythic phase door, spending one additional use per size category above Medium.",
        ),
        MythicSpellDef(
            "planar_ally",
            "As mythic lesser planar ally, but you can call one or more non-mythic outsiders or extraplanar creatures whose Hit Dice total no more than 12 plus half your mythic tier, or one or more mythic outsiders or extraplanar creatures whose Hit Dice total or less.",
        ),
        MythicSpellDef(
            "planar_ally_greater",
            "As mythic lesser planar ally, but you can call one or more non-mythic outsiders or extraplanar creatures whose Hit Dice total no more than 18 plus half your mythic tier, or one or more mythic outsiders or extraplanar creatures whose Hit Dice total or less.",
        ),
        MythicSpellDef(
            "planar_ally_lesser",
            "You can call a non-mythic outsider or extraplanar creature whose Hit Dice are up to 6 plus half your mythic tier, and the payment required for such a creature is reduced by half. Alternatively, you can call a mythic outsider or extraplanar creature of 6 Hit Dice or less. You cannot call creatures with class levels or templates except for the celestial, entropic, fiendish, or resolute simple templates. Creatures to which you apply one of these templates are treated as having 1 Hit Die more than normal for the purpose of your Hit Die limit.",
        ),
        MythicSpellDef(
            "planar_binding",
            "As mythic lesser planar binding, but you can call one or more non-mythic outsiders or extraplanar creatures whose Hit Dice total no more than 12 plus half your mythic tier, or one or more mythic outsiders whose Hit Dice total or less.",
        ),
        MythicSpellDef(
            "planar_binding_greater",
            "As mythic lesser planar binding, but you can call one or more non-mythic outsiders or extraplanar creatures whose Hit Dice total no more than 18 plus your mythic tier, or one or more mythic outsiders whose Hit Dice total or less. 67",
        ),
        MythicSpellDef(
            "planar_binding_lesser",
            "You can call a non-mythic outsider or extraplanar creature whose Hit Dice are up to 6 plus half your mythic tier. Alternatively, you can call a mythic outsider of 6 Hit Dice or less. You cannot call creatures with class levels or templates except for the celestial, entropic, fiendish, or resolute simple templates. Creatures to which you apply one of these templates are treated as having 1 Hit Die more than normal for the purpose of your Hit Die limit. Add your mythic tier to the DC of Charisma checks a trapped creature uses to try to break free and on your opposed Charisma checks to negotiate for the creature’s service, as well as on caster level checks made to overcome a trapped creature’s spell resistance if it attempts to break free from your binding.",
        ),
        MythicSpellDef(
            "plant_growth",
            "When you use this spell to cause enrichment, plants’ potential productivity over the next year is doubled within a radius of one mile per two mythic tiers. When you cast it to cause overgrowth, you affect a circle with a radius of 100 feet times your mythic tier (150 feet per tier for a semicircle, 200 feet per tier for a quarter-circle), and the increase to save DC for plant-enhancing spells lasts 1 year. Non-mythic diminish plants and blight do not affect plants within the area unless the caster makes a caster level check with a DC of 11 plus your caster level plus your mythic tier.",
            "If you expend two uses of your mythic power, you can cast this spell on a Gargantuan or smaller creature of the plant type, granting that creature the same benefits an animal gains from animal growth. Augmented (6th): If you expend two uses of mythic power, you can increase the radius of overgrowth to one mile times your mythic tier (1.5 miles per tier for a semicircle, 2 miles per tier for a quarter-circle). PLANT SHAPE (ALL) Each mythic plant shape spell is a separate spell, meaning you must select each separately as a mythic spell and you must first know the standard version of the spell you select, though you need not know lower-level plant shape spells to learn their higher-level versions. Mythic plant shape increases any ability score bonuses and reduces any ability score penalties granted by the standard version by 2 and increases the natural armor bonus the spell provides by 1 (granting a +1 bonus if the spell normally grants no bonus). In addition, you may change the range of this spell to touch and target one creature you touch rather than yourself. The subject of this spell can resume its normal form and then shift back into the same assumed form without ending the spell; however, the spell’s duration continues to elapse while the target is in its own form. If the subject is a mythic creature, it can spend one use of its own mythic power as a full-round action to shift into a different form allowed by the spell. Augmented (4th): If you expend two uses of mythic power, you increase the ability score bonuses granted by the spell by 4 rather than by 2. In addition, you can cast this spell on a number of creatures you touch equal to your mythic tier.",
        ),
        MythicSpellDef(
            "poison",
            "The poison you create deals 1d4 points of Constitution damage per round for a number of rounds equal to 6 plus one-half your mythic tier, and ending the poison’s effect requires two consecutive successful saving throws. In addition, you can choose for your poison to deal Strength or Dexterity damage rather than Constitution damage. Non-mythic delay poison, heal, neutralize poison, and similar effects have no effect on mythic poison unless the caster makes a successful caster level check with a DC equal to the poison’s save DC plus one-half your mythic tier.",
        ),
        MythicSpellDef(
            "polymorph",
            "In addition to the usual forms, you can polymorph the target into a monstrous humanoid (as monstrous physique I, undead (as undead anatomy I), or vermin (as vermin shape I), and at the GM’s option into other forms allowed by similar spells of the polymorph subschool of 4th level or lower that allow polymorphing into a single specific creature type. Mythic polymorph increases any ability score bonuses and reduces any ability score penalties granted by the standard version by 2 and increases the natural armor bonus the spell provides by 1 (granting a +1 bonus if the spell normally grants no bonus). The subject of this spell can resume its normal form and then shift back into the same assumed form without ending the spell; however, the spell’s duration continues to elapse while the target is in its own form. If the subject is a mythic creature, it can spend one use of its own mythic power as a full-round action to shift into a different form of the same creature type.",
                "If you expend two uses of mythic power, you increase the ability score bonuses granted by the spell by 4 rather than by 2. In addition, you can cast this spell on a number of creatures you touch equal to your mythic tier.",
                4,
            ),
            MythicSpellDef(
                "polymorph_any_object",
                "Add one-half your mythic tier to the duration factor of objects or creatures you target with this spell. You can polymorph a suit of magical armor into a different type of armor, a magical shield into a different type of shield, or a magical weapon into a different type of weapon. A magical rod that functions as a magical weapon can be affected in this way, though this affects only its properties as a weapon, not its other magical abilities. Any magical abilities that are invalid for the new item type are lost permanently. If the new form has a higher price than the item’s original form, crushed gemstones equal in value to the difference in price must be added to the material component of the spell. At the GM’s option, mythic polymorph any object also may be used to transmute wearable wondrous items into items with the same ability but that can be worn in a different body slot. This spell has no effect on artifacts. By expending two uses of mythic power, you may use mythic polymorph any object to duplicate the mythic versions of baleful polymorph, greater polymorph, flesh to stone, stone to flesh, transmute mud to rock, transmute metal to wood, or transmute rock to mud.",
            ),
            MythicSpellDef(
                "polymorph_greater",
                "As mythic polymorph, but in addition to the listed forms the subject can also be polymorphed into a monstrous humanoid (as monstrous physique IV), undead (as undead anatomy III), or vermin (as vermin shape II), and at the GM’s option into other forms allowed by similar spells of the polymorph subschool of 6th level or lower that allow polymorphing into a single specific creature type.",
            ),
            MythicSpellDef(
                "prestidigitation",
                "You can affect an area up to 1 cubic foot per mythic tier or move an object up to 1 pound per mythic tier. Using mythic prestidigitation to rapidly shift the color and appearance of small objects on or around your person grants you a competence bonus equal to one-half your mythic tier on Disguise, Perform, and Sleight of Hand checks. In addition, you can discharge this spell as part of making a Craft or Profession check to provide you a +2 competence bonus on that check. This ends the spell.",
            ),
            MythicSpellDef(
                "prismatic_wall",
                "The size of the wall increases to 10 ft./level wide, 3 ft./level high and the duration increases to 1 hour/level. Creatures with fewer Hit Dice than 8 plus your mythic tier who look at a mythic prismatic wall from within 20 feet are blinded permanently. When you cast the spell, you can designate one creature per mythic tier to share your immunity to the wall’s effects.",
                "If you expend two uses of mythic power, creatures beginning their turn within 5 feet of a mythic prismatic wall are affected as prismatic spray. The save DC of this prismatic spray is the same as the DC of the mythic prismatic wall. At 8th mythic tier, you may instead expend three uses of mythic power to increase the range of this effect to 10 feet. 69",
                4,
            ),
            MythicSpellDef(
                "produce_flame",
                "The damage dealt increases to 1d10 points of fire damage +1 point per caster level (maximum +10). In addition, the target’s square is filled with flames until the beginning of your next turn. Any creature within or entering that square catches on fire (DC 15 Reflex negates).",
                "If you expend two uses of mythic power, the spell creates a 5-foot-radius burst of flames (at least one square must be occupied by the target of your ranged touch or melee touch attack). Creatures within this burst take splash damage equal to one-half your caster level and all squares in this burst are filled with flames as above.",
            ),
            MythicSpellDef(
                "programmed_image",
                "Increase area to one 20-foot cube per caster level, and your mythic programmed image can be triggered a number of times equal to your mythic tier. If a mythic programmed image is dispelled while the illusion is active, only that activation is dispelled. It can still be triggered again the next time its triggering condition is met. The spell can be permanently dispelled while the illusion is not active, but only if the dispeller’s caster level exceeds yours.",
            ),
            MythicSpellDef(
                "project_image",
                "Your image can persist for a number of rounds equal to one-half your tier when you do not have line of effect to it. You cannot direct its actions during any round during which you lose line of effect, but if you re-establish line of effect before the above number of rounds elapses you can again make use of it. These rounds do not need to be consecutive.",
                "If you expend two uses of mythic power, you can cause your image to become semisolid for a number of rounds equal to one-half your mythic tier. In this form, your image can manipulate objects as if it had a Strength score equal to your mythic tier. During a round in which your image is semisolid, as a move action you can try to h and a magical object or item to another creature; this has a 50% chance of delivering the real item, causing it to disappear from your person. If this roll fails, the item remains on your person and you h and over an illusory duplicate that dissolves at the end of your turn. You can make physical attacks in this form, though your attacks are only quasi-real, dealing 20% normal damage.",
                2,
            ),
            MythicSpellDef(
                "protection_from_energy",
                "The spell absorbs 20 points per level of energy damage of the selected type before being discharged. In addition, if the target of the spell is a mythic creature and takes damage of a different energy type than the type chosen when the spell was cast, it may spend one use of its mythic power as an immediate action to switch the energy type of the protection from energy spell to the type of energy used in that attack. This reduces the remaining damage-absorbing capacity of the protection form energy spell by 50%; this reduction is applied before applying the damage from the attack.",
            ),
            MythicSpellDef(
                "protection_from_spells",
                "The targets of this spell can attempt saving throws against spells that normally allow no save, though resistance bonuses to saving throws (including from this spell) do not apply to such saving throws. A successful saving throw halves any hit point damage, ability damage, ability drain, or negative levels; any other effects of the spell are negated.",
                "If you expend two uses of mythic power, choose one type of saving throw: Fortitude, Reflex, or Will. If a protected creature would normally suffer a reduced effect when it successfully saves against a spell requiring a save of that type, the spell has no effect instead.",
            ),
            MythicSpellDef(
                "prying_eyes",
                "The duration increases to 2 hours/level and add your mythic tier to the Armor Class of your mythic prying eyes. The mythic prying eyes gain darkvision with a range of 20 feet plus 10 feet per mythic tier.",
                "If you expend two uses of mythic power, you can send a number of eyes equal to your mythic tier back out after that eye has returned to you and reported.",
            ),
            MythicSpellDef(
                "prying_eyes_greater",
                "This spell gains the benefits of mythic prying eyes, but you also add your mythic tier to the hit points of each eye.",
                "If you expend two uses of mythic powers, whenever one of your mythic greater prying eyes makes a Perception check, roll twice and take the higher result.",
            ),
            MythicSpellDef(
                "purify_food_and_drink",
                "The food and drink affected by this spell are so nourishing and refreshing that creatures need to eat and drink only half the normal amount to be fully sustained. In addition, creatures eating and drinking this food gain a +1 bonus to saving throws against becoming exhausted, fatigued, nauseated, or sickened for a number of hours equal to your mythic tier.",
            ),
            MythicSpellDef(
                "pyrotechnics",
                "You can cast this spell without a fire source. If you have a fire source, increase the radius of blinding from your fireworks or of the smoke cloud you create by 5 feet times your mythic tier. You can extinguish magical fires with this spell if the level of the fire spell is lower than your mythic tier. A fire creature used as the fire source for this spell takes 1d6 points of damage per 2 caster levels.",
                "If you expend two uses of mythic power, change the saving throw to Will partial and Fortitude partial. Creatures succeeding on their saving throw against blindness from your fireworks are dazzled instead for 1d4+1 rounds. Creatures succeeding on their saving throw against your smoke take a -2 penalty to Strength and Dexterity for 1d4+1 rounds. If creatures fail their saving throws, add one-half your mythic tier to the number of rounds they are blinded or take a penalty to Strength and Dexterity.",
            ),
            MythicSpellDef(
                "quench",
                "Increase the damage dealt to a target with the fire subtype to 1d10 points of damage per level (maximum 10d10). If using the spell to dispel a fire effect, add your mythic tier to the caster level check. If using the spell to suppress the abilities of a magic item that creates or controls flame, you can target a number of items equal to your mythic tier; if you target only a single item, add your mythic tier to the number of hours its abilities are suppressed if it fails its Will save.",
            ),
            MythicSpellDef(
                "rage",
                "You can affect one additional creature per mythic tier. In addition, if affected creatures take damage while mythic rage is in effect, the bonuses provided by this spell are doubled.",
                "If you expend two uses of mythic power, all affected creatures gain the ferocity special quality and can fight on at 0 or fewer hit points, to a maximum hit point total equal to their Constitution plus your mythic tier.",
            ),
            MythicSpellDef(
                "rainbow_pattern",
                "Add your mythic tier to the number of Hit Dice you affect, and you may choose the order in which they are affected. In addition, if fascinated creatures witness an action that would normally break the fascinated effect, it instead simply grants a new Will save to break the fascinated effect. If a fascinated creature is attacked, their fascination is ended after the attack is resolved, but this does not affect the fascination of other creatures.",
            ),
            MythicSpellDef(
                "raise_dead",
                "You can raise a creature that has been dead a number of days equal to your caster level plus your mythic tier. If the target was a spellcaster, reduce the chance of losing any prepared spells or spell slots by 5% times your mythic tier. In addition, you can cast this spell with a less costly material component by spending one use of your mythic power for every 1,000 gp by which you reduce the value of the diamond material component 71 71 (to a minimum of 1,000 gp). If you use a 5,000 gp diamond, the target returns to life with only one permanent negative level rather than two.",
                "If you expend five uses of your mythic power, you can cast this spell with no costly material component. If you use a 5,000 gp diamond, the target returns to life with no permanent negative levels.",
                3,
            ),
            MythicSpellDef(
                "ray_of_exhaustion",
                "Non-mythic creatures are not allowed a saving throw against a mythic ray of exhaustion. If the target is already exhausted, it takes 1d4 points of nonlethal damage per caster level (maximum 10d4).",
            ),
            MythicSpellDef(
                "ray_of_frost",
                "The damage dealt increases to 1d6 points of cold damage. Alternatively, you can target a 5-foot square of floor or wall, making it an icy surface for a number of rounds equal to your mythic tier. Creatures entering that square can move through it at half speed (as though it was difficult terrain) by making an Acrobatics check with a DC of 10 plus your mythic tier. Creatures failing this check stop their movement in that square; creatures failing by 5 or more fall prone in that square. Creatures gain a +4 bonus to this check for each size category larger than Medium.",
            ),
            MythicSpellDef(
                "read_magic",
                "You can read magical writings at a rate of one page (250 words) per round. In addition, you gain a bonus equal to one-half your mythic tier on caster level checks, Spellcraft checks, and Use Magic Device checks made to use magical scrolls or other written magical items and on Perception and Spellcraft checks made to find and identify magical glyphs, symbols, and similar written magical traps.",
            ),
            MythicSpellDef(
                "reduce_animal",
                "The target animal can be of any size and is reduced in size by two categories, to a minimum of Fine. It takes a -4 size penalty to Strength and a -4 penalty to natural armor (to a minimum of 0), and it gains a +4 size bonus to Dexterity, and its size modifiers to attack rolls, Armor Class, CMB, CMD, and Stealth are changed commensurate with its new size. Its weight is reduced to 1/16 normal and its natural attack damage is reduced by two die sizes.",
                "If you expend two uses of mythic power, you can target an unwilling animal. Augmented (4th): If you expend one additional use of mythic power, you affect a number of animals equal to one-half your mythic tier.",
            ),
            MythicSpellDef(
                "reduce_person_mass",
                "This spell functions like mythic reduce person, as described in Chapter 3 of Pathfinder Roleplaying Game Mythic Adventures, but you can target one creature per level anywhere within range; they do not need to be within 30 feet of each other.",
            ),
            MythicSpellDef(
                "refuge",
                "A mythic refuge can be triggered even if the user is unable to speak or in an area of magical silence, and dispel magic cannot dispel the spell unless its caster level is equal to or greater than your caster level. When the item is broken, the teleportation effect (whether it brings the user to you or you to the user) bypasses any warding against teleportation that you have created. In addition, a mythic refuge allows teleportation into or out of non-mythic effects that block teleportation, such as antimagic field, dimensional anchor, dimensional lock, or forbiddance, with a successful caster level check against a DC of 15 plus the caster level of the effect, adding your mythic tier as a bonus to the check.",
            ),
            MythicSpellDef(
                "reincarnate",
                "You can target a creature that has been dead a number of weeks equal to your mythic tier. If the target was a spellcaster, reduce the chance of losing any prepared spells or spell slots by 5% times your mythic tier.",
                "If you expend two uses of mythic power, the caster may roll twice to determine the race of your new body and choose which result to accept. Augmented (4th): If you expend four uses of mythic power, you can cast the spell with no expensive material component. If you do provide 1,000 gp worth of oils, the target is returned to life with no negative levels.",
            ),
            MythicSpellDef(
                "remove_blindness_deafness",
                "You remove any of the following conditions currently affecting the target: blinded, dazzled, deafened. In addition, for one hour after receiving the spell the target gains a bonus equal to half your mythic tier on saving throws against effects that cause any of those conditions.",
            ),
            MythicSpellDef(
                "remove_curse",
                "You can remove any non-mythic curse, enchantment, or transmutation effect without requiring a caster level check. Add your mythic tier to your caster level check when trying to remove a mythic curse. If you cast this spell upon a cursed item, the item is destroyed if it fails a Will save.",
                "If you expend two uses of mythic power, if you successfully remove a curse you can target the original caster with the curse. The original caster must be on the same plane and can save against the effect at its original save DC.",
                5,
            ),
            MythicSpellDef(
                "remove_disease",
                "You automatically remove non-mythic diseases, including diseases created by non-mythic spells; non-mythic molds, slimes, and similar hazards; or the disease special attacks of non-mythic creatures. If you cast this spell on a non-mythic creature that has an extraordinary or supernatural ability that causes disease or the nauseated or sickened condition, that ability is suppressed for a number of hours equal to your caster level plus your mythic tier.",
                "If you expend two uses of your mythic power, you can remove supernatural diseases that are also curses, such as lycanthropy and mummy rot, with a successful caster level check against a DC equal to 15 plus the Hit Dice of the creature that caused the disease. A successful check eliminates both the disease and the curse.",
            ),
            MythicSpellDef(
                "remove_fear",
                "The duration of this spell is increased by a number of minutes equal to your mythic tier. In addition, any non-mythic fear effects that affect the target(s) of this spell are reduced in severity by one step (panicked becomes frightened, frightened becomes shaken, shaken becomes no effect).",
            ),
            MythicSpellDef(
                "remove_paralysis",
                "You may remove the stunned condition from creatures in addition to the paralyzed and staggered conditions.",
            ),
            MythicSpellDef(
                "repel_metal_or_stone",
                "The weight of loose metal objects you can move increases to 1000 pounds plus 500 pounds times your mythic tier, and the size of fixed metal objects you can move increases to 4 inches in diameter plus 2 inches times your mythic tier.",
                "At any time during the spell’s duration, if you are within or adjacent to the spell’s area you can expend one use of your mythic power as a swift action to reposition the spell to affect a different area.",
            ),
            MythicSpellDef(
                "repel_vermin",
                "You repel not only creatures of the vermin type but also oozes, creatures with the swarm subtype, and Diminutive or Fine creature regardless of their type, and you add your mythic tier to the Hit Die limit of creatures that are completely repelled. Creatures whose Hit Dice exceed this limit can penetrate the barrier with a successful Will save but take 2d6 points of damage and are sickened during any round they begin their turn inside the barrier.",
            ),
            MythicSpellDef(
                "repulsion",
                "Creatures that fail their save are targeted each round on your turn with a bull rush combat maneuver, with a combat maneuver bonus equal to your caster level plus your ability modifier in your primary casting ability score. For non-mythic creatures, add your mythic tier to this bonus. 73",
                "If you expend two uses of mythic power, non-mythic creatures that succeed on their saving throws are subject to the above bull rush effect unless they spend a move action each round to steady themselves. If you are at least 6th mythic tier and expend three uses of mythic power, the bull rush effect also applies to mythic creatures that succeed on their saving throws.",
                3,
            ),
            MythicSpellDef(
                "resilient_sphere",
                "Add your mythic tier to your caster level for determining the diameter of the sphere and The duration increases to 10 minutes per level. You can move a mythic resilient sphere along the ground at a speed of 30 feet per round as a move action. The sphere cannot move through spaces occupied by other objects or creatures, nor can it squeeze through spaces narrower than its diameter or cross gaps larger than half its diameter. It can roll up inclines of 45 degrees or less at half speed. On downhill slopes, you can move it up to 60 feet per round as a move action or you can allow it to roll freely. A rolling mythic resilient sphere moves downhill at 60 feet per round, not fast enough to damage its contents or any creature or object it impacts.",
            ),
            MythicSpellDef(
                "resistance",
                "The duration increases to a number of minutes equal to your caster level plus your mythic tier.",
                "If you expend two uses of mythic power, the duration is increased to a number of hours equal to your caster level plus your mythic tier. Augmented (3rd): If you expend one additional use of mythic power, you increase the resistance bonus on saving throws by an amount equal to one-third your mythic tier.",
            ),
            MythicSpellDef(
                "restoration",
                "You can cast this spell without a costly material component. Alternatively, if you use 100 gp worth of diamond dust as the material component you remove all temporary ability penalties, ability damage, and ability drain from the target, as well as removing exhaustion and fatigue and dispelling all temporary negative levels. If you use 1000 gp worth of diamond dust, you remove a number of permanent negative levels equal to one-half your mythic tier. This spell cannot be used to remove negative levels from a target more than once within a one-week period.",
                "If you spend two uses of mythic power, you can cast this spell with a casting time of 1 round. Augmented (3rd): If you expend two uses of mythic power, you can use this spell to remove permanent negative levels even if this spell has been used to remove one or more negative levels previously in the same one-week period.",
            ),
            MythicSpellDef(
                "restoration_greater",
                "You can cast this spell with a less costly material component by spending one use of your mythic power for every 1,000 gp by which you reduce the value of the diamond material component (to a minimum of 1,000 gp). This spell negates all harmful mind-affecting effects affecting the target, in addition to the normal effects of the spell.",
                "If you expend two uses of your mythic power, you can cast this spell with a casting time of 1 round. Augmented (6th): If you expend three uses of your mythic power, you can cast this spell on yourself as an immediate action when you are affected by any effect that this spell can cure.",
            ),
            MythicSpellDef(
                "restoration_lesser",
                "You may remove 2d4 points of ability damage from one ability score or 1d4 points of ability damage from two ability scores. In addition, you can remove the fatigued or exhausted condition from the target.",
                "If you expend two uses of your mythic power, you can cast this spell as a standard action.",
            ),
            MythicSpellDef(
                "resurrection",
                "You can cast this spell with a less costly material component by spending one use of your mythic power for every 2,000 gp by which you reduce the value of the diamond material component (to a minimum of 2,000 gp). If you use a 10,000 gp diamond, the target returns to life with only no permanent negative level.",
                "If you expend five uses of your mythic power, you can cast this spell with no costly material component, returning the target to life with no permanent negative level.",
                3,
            ),
            MythicSpellDef(
                "righteous_might",
                "Your size increases by two categories, to a maximum of Huge. You gain a +6 size bonus to Strength and Constitution and a take a -4 penalty to your Dexterity and a penalty to attack rolls and Armor Class appropriate to your new size. A Medium humanoid whose size increases to Huge has a space of 15 feet by 15 feet and a natural reach of 10 feet. Your enhancement bonus to natural armor increases to +4.",
                "If you expend two uses of your mythic power, you gain a natural reach of 15 feet and your size bonus to Strength increases to +8. If you are at least 6th mythic tier and expend three uses of your mythic power, your size bonus to Constitution increases to +8 and your damage reduction becomes DR 5 or 10/evil and epic (if you normally channel positive energy) or DR 5 or 10/good and epic (if you normally channel negative energy).",
                3,
            ),
            MythicSpellDef(
                "rope_trick",
                "A mythic rope trick can hold a number of creatures equal to 8 plus twice your mythic tier. The duration increases to 2 hours per caster level. In addition, if you are within a mythic rope trick spell that is about to end, either by the expiration of its duration or being dispelled, you can expend one use of mythic power as an immediate action to extend the spell’s effect by two hours.",
            ),
            MythicSpellDef(
                "rusting_grasp",
                "The area you effect is increased to a 5-foot radius, increased by a number of feet equal to your mythic tier. If you attack a suit of armor, add one-half your mythic tier to the number of points of AC destroyed with a successful melee touch. If you attack a metallic creature, you deal 3d10 points of damage, +2 per caster level (maximum +30).",
                "If you expend two uses of mythic power, you can affect non-mythic magical items made of metal.",
                3,
            ),
        )
    }

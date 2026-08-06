package com.grimlore.app.content

import com.grimlore.app.model.MythicSpellDef

/**
 * Official Mythic Adventures upgrades found by the PCGen all-spell parity audit.
 * Text was verified against the user's local PZO1126 PDF; the source PDF remains outside Git.
 */
object MythicSpellParityGaps {
    val all: List<MythicSpellDef> = listOf(
        MythicSpellDef(
            spellId = "ablative_barrier",
            mythicEffect = "Add half your tier to the spell’s armor bonus. Add half your tier to the amount of lethal damage from each attack that is converted to nonlethal damage and to the DR against nonlethal damage. Add half your tier to your caster level when determining how much damage the spell converts before it’s discharged.",
        ),
        MythicSpellDef(
            spellId = "animal_aspect",
            mythicEffect = "You gain low-light vision, a +2 size bonus to the physical ability score of your choice, and a +1 enhancement bonus to your natural armor. Alternatively, you may cast the non-mythic form of this spell on a touched willing creature.",
        ),
        MythicSpellDef(
            spellId = "animate_plants",
            mythicEffect = "As animate objects.",
        ),
        MythicSpellDef(
            spellId = "anticipate_peril",
            mythicEffect = "Add your tier to the spell’s initiative bonus and the maximum initiative bonus the spell can grant.",
        ),
        MythicSpellDef(
            spellId = "arboreal_hammer",
            mythicEffect = "You animate two branches instead of one, allowing the tree to attack twice per round. Add your tier to your caster level when determining the tree’s Strength score. A creature struck by both slam attacks in the same round must succeed at a Fortitude save against the spell’s DC or be staggered for 1 round.",
            augmentedEffect = "If you expend two uses of mythic power, the tree attempts three slam attacks per round and its slams bypass all damage reduction. A creature struck by all three slam attacks in the same round is stunned for 1 round and staggered for 1d4 rounds after the stun ends. A successful Fortitude save negates the stun and reduces the duration of being staggered by half.",
            augmentedMinTier = 7,
        ),
        MythicSpellDef(
            spellId = "arcane_cannon",
            mythicEffect = "The cannon deals 6d10 points of damage on a successful hit. Add your tier to the cannon’s hardness and your tier × 5 to its hit points. Its conductive property can channel any spell with a range of touch (you have to expend only one spell for this, not two). You may cast a spell with an energy descriptor on the cannon. If you do, for a number of rounds equal to the spell’s level, half the cannon’s damage is untyped damage and the other half is energy damage of the spell’s type. Casting a spell with a different energy descriptor onto the cannon replaces its current energy type with that of the new spell.",
        ),
        MythicSpellDef(
            spellId = "battle_trance",
            mythicEffect = "The number of temporary hit points you gain increases to 2d6 + your caster level (maximum +10) + your tier. The morale bonus on saving throws against mind-affecting effects increases to +6.",
            augmentedEffect = "If you expend two uses of mythic power, you gain a +4 morale bonus to Strength, immunity to non- mythic mind-affecting effects, and DR 5/epic.",
            augmentedMinTier = 5,
        ),
        MythicSpellDef(
            spellId = "battlemind_link",
            mythicEffect = "When you cast this spell, if your linked ally uses a mythic path ability against a creature, you can use the same path ability against that creature as if you had it yourself, and your linked ally can likewise use any path abilities you use against a creature (even if that ally isn’t mythic). For example, if you’re a champion attacking a frost giant using the precision path ability, your linked ally can use your precision ability when she attacks that frost giant. If a path ability requires expending uses of mythic power or any other cost, your linked ally must expend that cost for you to use the ability.",
        ),
        MythicSpellDef(
            spellId = "black_mark",
            mythicEffect = "Any time the cursed creature travels on or in the water more than 1 mile from shore, each day it (or the vessel it’s on) is attacked by one or more aquatic or water monsters, as if summoned by summon nature’s ally VII (caster level 13th).",
        ),
        MythicSpellDef(
            spellId = "blessing_of_fervor",
            mythicEffect = "Affected creatures can choose two of the spell’s bonuses each round rather than one.",
        ),
        MythicSpellDef(
            spellId = "blinding_ray",
            mythicEffect = "On a successful saving throw, the target is dazzled for 1 round. On a failed saving throw, the target is instead blinded for 1d4 rounds. A target with light blindness, light sensitivity, or any other vulnerability to light is instead blinded for 1d4 rounds on a successful saving throw and permanently blinded on a failed saving throw.",
        ),
        MythicSpellDef(
            spellId = "blistering_invective",
            mythicEffect = "Enemies that are demoralized by your Intimidate check take 2d8 points of fire damage and catch fire (no saving throw). Any Reflex save attempted to extinguish the flames automatically fails as long as the creature remains demoralized by your Intimidate check.",
            augmentedEffect = "If you expend two uses of mythic power, the spell doesn’t have the language-dependent descriptor and you don’t take a penalty on your Intimidate check to demoralize creatures that are larger than you.",
            augmentedMinTier = 5,
        ),
        MythicSpellDef(
            spellId = "blood_crow_strike",
            mythicEffect = "Unarmed strikes attempted with this spell are treated as if you had the Improved Critical (unarmed strike) feat. Use your tier plus your monk level (if any) when determining your unarmed strike damage for this spell. Fire damage from this spell bypasses fire resistance.",
        ),
        MythicSpellDef(
            spellId = "boiling_blood",
            mythicEffect = "A target that fails its save takes 1d3 points of fire damage per round. If a target has the orc subtype, it also gains fire resistance 5.",
            augmentedEffect = "If you expend two uses of mythic power, you can affect allies as though they had the orc subtype.",
        ),
        MythicSpellDef(
            spellId = "break",
            mythicEffect = "You can target up to 1 Medium or smaller object per caster level.",
            augmentedEffect = "If you expend two uses of mythic power, target objects gain the broken condition on a successful save and are destroyed on a failed save. This doesn’t affect mythic objects or objects held or carried by mythic creatures.",
            augmentedMinTier = 3,
        ),
        MythicSpellDef(
            spellId = "burning_gaze",
            mythicEffect = "You may focus your burning gaze on a creature or object as a move action instead of as a standard action. The target takes 1d8 points of fire damage for failing its save and for each round it’s on fire.",
            augmentedEffect = "If you expend two uses of mythic power, once during the spell’s duration you can, as a full-round action, direct your burning gaze at up to one creature per caster level.",
        ),
        MythicSpellDef(
            spellId = "burrow",
            mythicEffect = "The target can breathe underground while burrowing. If you’re 3rd tier, the burrow speed increases to 20 feet through sand, soil, or gravel, and to 10 feet through stone. At 6th tier, these speeds increase to 30 feet and 15 feet respectively. At 9th tier, these speeds increase to 40 feet and 20 feet.",
            augmentedEffect = "If you expend two uses of mythic power, the burrowing creature may leave behind an open tunnel with a diameter equal to half its space. When the spell’s effect ends, this tunnel closes up immediately.",
            augmentedMinTier = 3,
        ),
        MythicSpellDef(
            spellId = "call_animal",
            mythicEffect = "You can call up to one animal per 2 caster levels. Animals that answer your call have a starting attitude of friendly. Add your tier to Handle Animal checks attempted to influence these animals. You may use this spell to call magical beasts with Intelligence 1 or 2, but they can attempt Will saving throws (with a +4 bonus) to resist the spell.",
        ),
        MythicSpellDef(
            spellId = "cape_of_wasps",
            mythicEffect = "The wasp swarm fills a 15-foot-by-15-foot space centered on you (or on 1 of your squares, if your space is larger than 1 square). Creatures in the area of the swarm are affected by it normally (including the swarm’s distraction ability). Add your tier to the swarm’s distraction DC. When you use the swarm to fly, it fills only your space, your fly speed is 30 feet (average maneuverability), and the swarm still provides partial concealment against ranged attacks.",
        ),
        MythicSpellDef(
            spellId = "chord_of_shards",
            mythicEffect = "The damage dealt increases to 2d8 points of piercing damage and bypasses all damage reduction. Any creature damaged by the shards takes 1d8 points of sonic damage.",
        ),
        MythicSpellDef(
            spellId = "companion_mind_link",
            mythicEffect = "Your animal companion understands complex instructions transmitted by the spell. It can perform any trick (even one it doesn’t know) as well as any activity that could be understood by a creature with an Intelligence score of 8.",
        ),
        MythicSpellDef(
            spellId = "conjure_black_pudding",
            mythicEffect = "The black pudding has fast healing equal to your tier, as do any puddings that split off from it. The black puddings from this spell never attack you, though they’re otherwise uncontrolled and might attack your allies if there are no other obvious opponents.",
            augmentedEffect = "If you expend two uses of mythic power, the pudding gains the savage mythic template (see page 224). Puddings that split off from the giant pudding don't gain the template.",
            augmentedMinTier = 6,
        ),
        MythicSpellDef(
            spellId = "cup_of_dust",
            mythicEffect = "On a failed save, the target immediately takes 1d6 points of nonlethal damage per tier. Add your tier to the DC of any further Constitution checks the target attempts to resist dehydration as part of this spell’s effects. While the curse is in effect, the target gains no benefit from any spell, effect, or item that requires drinking, such as potions and elixirs (though these are still used up when the target drinks them).",
        ),
        MythicSpellDef(
            spellId = "damnation_stride",
            mythicEffect = "The burst of fire created reeks of sulfur and brimstone and also acts like stinking cloud (with the same duration as that spell and a separate Fortitude save).",
            augmentedEffect = "If you expend two uses of mythic power, you bring one unwilling adjacent creature with you. You may bring additional creatures, but each must be adjacent to you and each requires you to expend one additional use of mythic power. These creatures must first attempt a saving throw against the burst of flame and stinking cloud, then can attempt a Will saving throw to resist being teleported with you.",
            augmentedMinTier = 6,
        ),
        MythicSpellDef(
            spellId = "daybreak_arrow",
            mythicEffect = "The additional damage to undead and creatures harmed by sunlight increases to 1d8. The affected ammunition is entirely composed of radiant energy, and bypasses all damage resistance from undead targets and those harmed by sunlight. The duration of the sunrod light effect increases to 1 minute.",
        ),
        MythicSpellDef(
            spellId = "defile_armor",
            mythicEffect = "You gain DR 5/good while wearing the target armor. While using your judgment or smite ability, this improves to DR 10/good.",
            augmentedEffect = "If you expend two uses of mythic power, while you use your judgment or smite, add half your tier to your AC as a profane bonus.",
            augmentedMinTier = 3,
        ),
        MythicSpellDef(
            spellId = "devolution",
            mythicEffect = "The saving throw changes to Will (partial). If it succeeds at its save, the eidolon loses one evolution, chosen at random.",
        ),
        MythicSpellDef(
            spellId = "discordant_blast",
            mythicEffect = "The damage dealt increases to 5d6 points of sonic damage, and you gain a +2 bonus on combat maneuver checks to the bull rush opponents. The spell can penetrate non-mythic magical silence and dispels any non-mythic silence effect of 4th level or lower.",
        ),
        MythicSpellDef(
            spellId = "disfiguring_touch",
            mythicEffect = "The target takes two different penalties (chosen from the same list) instead of one.",
            augmentedEffect = "If you expend two uses of mythic power, the target also gains the fatigued condition because of its painful disfigurement. If this fatigue is negated without removing the curse, it returns after 1 hour.",
        ),
        MythicSpellDef(
            spellId = "divine_pursuit",
            mythicEffect = "The speed of the movement form provided by the spell increases by 30 feet. This adjustment is treated as an enhancement bonus. You gain a bonus on Perception and Survival skill checks attempted against the selected creature. This is a sacred bonus if you’re good or a profane bonus if you’re evil; if you’re neutral, choose either the sacred or profane bonus.",
        ),
        MythicSpellDef(
            spellId = "draconic_reservoir",
            mythicEffect = "The amount of energy damage the spell absorbs increases to 10 points per caster level (maximum 100 points). The energy damage from the weapons improves as if using a corrosive burst, flaming burst, icy burst, or shocking burst weapon.",
            augmentedEffect = "If you expend two uses of mythic power, spending a swift action applies the energy damage to any number of creatures the target hits this round, not just the first.",
            augmentedMinTier = 3,
        ),
        MythicSpellDef(
            spellId = "dragons_breath",
            mythicEffect = "The spell’s duration changes to 1 minute/level or until discharged. You can use the breath weapon up to three times during this duration. On the round you cast the spell, using the breath weapon is a free action; later uses require a standard action. You must wait 1d4 rounds between each use of the breath weapon. All uses for a particular casting have the same range, area, and energy type. You can have only one dragon’s breath spell in effect at a time; casting a new one ends the previous one.",
        ),
        MythicSpellDef(
            spellId = "dust_of_twilight",
            mythicEffect = "A creature that fails its Fortitude save against the spell must also succeed at a Will save at the same DC or fall asleep (as the sleep spell). Creatures that succeed at their saves are merely drowsy (as the lullaby spell).",
            augmentedEffect = "If you expend two uses of mythic power, add half your tier to the level of light spells mythic dust of twilight dispels.",
        ),
        MythicSpellDef(
            spellId = "ear_piercing_scream",
            mythicEffect = "The damage dealt increases to 1d8 points of sonic damage per 2 caster levels (maximum 5d8) and the duration that creatures in the area are dazed is a number of rounds equal to your tier.",
            augmentedEffect = "If you expend two uses of mythic power, the spell affects a 30-foot cone rather than a single target.",
            augmentedMinTier = 3,
        ),
        MythicSpellDef(
            spellId = "enemy_hammer",
            mythicEffect = "The target becomes entangled whether or not it succeeds at its saving throw. When using the target as a weapon, add half your tier to your attack roll, and add your tier to the damage roll.",
            augmentedEffect = "If you expend two uses of mythic power, when you use the target to hit a creature, you can attempt a free bull rush combat maneuver against that creature. Your CMB for this maneuver is equal to your attack bonus for mythic enemy hammer, except you add your tier instead of half your tier.",
            augmentedMinTier = 3,
        ),
        MythicSpellDef(
            spellId = "feast_of_ashes",
            mythicEffect = "On a failed save, the target immediately takes 1d6 points of nonlethal damage per tier. Add your tier to the DC of any further Constitution checks the target attempts to resist the effects of starvation as part of this spell’s effects. While the curse is in effect, the target gains no benefit from any spell, effect, or item that requires eating, such as the food from a heroes’ feast spell (though the food is still used up when the target eats it).",
        ),
        MythicSpellDef(
            spellId = "fire_snake",
            mythicEffect = "The damage dealt increases to 1d10 points of damage per level (maximum 15d10). Any creature that fails its saving throw against the spell is grappled by a snake made of fire that lasts for 1 round per caster level. The snake can be dispelled, but not attacked. A grappled creature takes 1d10 points of fire damage on your turn each round. The snake’s CMB is equal to your caster level plus your tier, and its CMD is equal to its CMB + 10.",
            augmentedEffect = "If you expend two uses of mythic power, the maximum damage increases to 20d10, and any creature that fails its saving throw against the spell is pinned instead of grappled.",
            augmentedMinTier = 6,
        ),
        MythicSpellDef(
            spellId = "firestream",
            mythicEffect = "The damage dealt increases to 2d10 points of fire damage. Any creature that fails its saving throw also catches fire (Core Rulebook 444). The continuous line of fire pushes against all creatures, making them treat the spell’s area as difficult terrain.",
            augmentedEffect = "If you expend two uses of mythic power, you create a second line of fire using your other hand. If you overlap the lines, creatures in the overlap must attempt two saving throws and take the lower result, but don’t take damage from both lines. You may stop either line of fire as a free action on your turn, but once you stop maintaining a line, you must cast mythic firestream again to recreate it.",
            augmentedMinTier = 4,
        ),
        MythicSpellDef(
            spellId = "flames_of_the_faithful",
            mythicEffect = "The fire damage dealt by this spell bypasses fire resistance and fire immunity. On a successful critical hit, the target catches on fire (Core Rulebook 444).",
        ),
        MythicSpellDef(
            spellId = "force_punch",
            mythicEffect = "The damage dealt increases to 1d6 points of force damage per caster level (maximum 10d6). If moving the target would push it into another creature’s space and it has at least 10 feet of distance remaining, you can attempt to overrun the other creature, adding your tier on the combat maneuver check. For each creature you overrun with the target, reduce the distance the target moves by 5 feet. If moving the target would push it into a solid obstacle (such as a wall or tree), the target takes damage as if it had fallen the distance pushed.",
            augmentedEffect = "If you expend two uses of mythic power, you can cast this spell as a ranged touch attack with a range of close (25 feet + 5 feet per 2 caster levels), and the target is treated as two size categories smaller for the purpose of determining the total distance pushed.",
            augmentedMinTier = 3,
        ),
        MythicSpellDef(
            spellId = "form_of_the_dragon_ii",
            mythicEffect = "Each mythic form of the dragon spell must be learned individually, and you must know the respective non-mythic form of the dragon spell to learn its mythic version. You don’t have to learn them in order, and aren’t required to know a lower-level mythic form of the dragon spell before you learn a higher-level one (for example, you can learn mythic form of the dragon II if you know form of the dragon II, even if you don’t know mythic form of the dragon I). Each mythic form of the dragon spell adds the following benefits to its respective non-mythic version. The spell’s bonuses to ability scores increase by 2, the natural armor bonus increases by 1, and the breath weapon damage increases to 10d6. All of the dragon form’s natural attacks increase by one step (see Improved Natural Attack on page 315 of the Pathfinder RPG Bestiary).",
            augmentedEffect = "If you expend two uses of mythic power, the ability score bonuses increase by an additional 2. During each casting of the spell, you can revert to your normal form or back to your dragon form without ending the spell a number of times equal to your tier.",
            augmentedMinTier = 3,
        ),
        MythicSpellDef(
            spellId = "form_of_the_dragon_iii",
            mythicEffect = "Each mythic form of the dragon spell must be learned individually, and you must know the respective non-mythic form of the dragon spell to learn its mythic version. You don’t have to learn them in order, and aren’t required to know a lower-level mythic form of the dragon spell before you learn a higher-level one (for example, you can learn mythic form of the dragon II if you know form of the dragon II, even if you don’t know mythic form of the dragon I). Each mythic form of the dragon spell adds the following benefits to its respective non-mythic version. The spell’s bonuses to ability scores increase by 2, the natural armor bonus increases by 1, and the breath weapon damage increases to 10d6. All of the dragon form’s natural attacks increase by one step (see Improved Natural Attack on page 315 of the Pathfinder RPG Bestiary).",
            augmentedEffect = "If you expend two uses of mythic power, the ability score bonuses increase by an additional 2. During each casting of the spell, you can revert to your normal form or back to your dragon form without ending the spell a number of times equal to your tier.",
            augmentedMinTier = 3,
        ),
        MythicSpellDef(
            spellId = "healing_thief",
            mythicEffect = "Instead of stealing half the target’s healing, you steal all of it. The amount of damage you steal before the spell is discharged increases to 10 points per caster level (maximum 100 points).",
            augmentedEffect = "If you expend two uses of mythic power, the range of the spell changes to close (25 feet + 5 feet per 2 caster levels). If the target has fast healing or regeneration, you steal half of its fast healing or regeneration. Healing from these abilities count toward the maximum healing stolen before the spell is discharged.",
            augmentedMinTier = 3,
        ),
        MythicSpellDef(
            spellId = "hex_ward",
            mythicEffect = "The target gains immunity to one witch hex (but not a major hex or grand hex) of your choice.",
            augmentedEffect = "If you expend two uses of mythic power, instead of granting immunity to one witch hex, you can grant immunity to two hexes or one major hex. If you’re at least 6th tier and expend three uses of mythic power, you instead grant immunity to three hexes, two major hexes, or one grand hex.",
            augmentedMinTier = 3,
        ),
        MythicSpellDef(
            spellId = "hydraulic_push",
            mythicEffect = "The water is boiling hot or freezing cold, dealing 1d6 points of fire or cold damage per 2 caster levels. Add your tier to your CMB for the spell.",
        ),
        MythicSpellDef(
            spellId = "hydraulic_torrent",
            mythicEffect = "The water is boiling hot or freezing cold, dealing 1d6 points of fire or cold damage per 2 caster levels. Add your tier to your CMB for the spell and on the Strength check to destroy immovable targets.",
            augmentedEffect = "If you expend two uses of mythic power, the spell can extinguish magical fires as if using a targeted dispel magic. Freezing cold water hardens into ice on the ground (Core Rulebook 442), lasting as long as prevailing conditions allow. Boiling hot water turns into steam, creating an area of concealing mist (equivalent to obscuring mist) that fills the affected squares and all squares adjacent to the line of the spell.",
            augmentedMinTier = 3,
        ),
        MythicSpellDef(
            spellId = "ill_omen",
            mythicEffect = "For the target’s unlucky d20 rolls, it must roll three times and take the lowest result. Spending a move action to utter a prayer or good luck charm allows the target to roll twice instead of three times.",
            augmentedEffect = "If you expend two uses of mythic power, you afflict the target with especially foul luck. Any natural 20 it rolls counts as a natural 1 instead.",
            augmentedMinTier = 4,
        ),
        MythicSpellDef(
            spellId = "jitterbugs",
            mythicEffect = "Starting on the second round of the spell, the affected target must succeed at a Fortitude save on your turn or be nauseated for 1 round, as if distracted by an actual swarm.",
        ),
        MythicSpellDef(
            spellId = "know_the_enemy",
            mythicEffect = "The insight bonus increases to +15 plus your tier. If the check is successful, you gain a +5 insight bonus on your next attack roll or saving throw against a creature of that type, as long as the roll occurs within 24 hours of casting the spell.",
        ),
        MythicSpellDef(
            spellId = "lightning_arc",
            mythicEffect = "The damage dealt increases to 1d8 points of electricity damage per caster level (maximum 15d8). A target that fails its save is blinded by the flash for 1 round and deafened by thunder for 1d4 rounds.",
            augmentedEffect = "If you expend two uses of mythic power, the two targets can be up to 120 feet apart, the lightning can turn once up to 90 degrees to connect the targets, and the spell’s electrical damage bypasses electricity resistance and electricity immunity.",
            augmentedMinTier = 6,
        ),
        MythicSpellDef(
            spellId = "mages_disjunction",
            mythicEffect = "The duration increases to 10 minutes per caster level. The chance to destroy an antimagic field increases to 2% per caster level.",
        ),
        MythicSpellDef(
            spellId = "memory_lapse",
            mythicEffect = "The target forgets an additional round, back to the beginning of the turn before its last turn.",
            augmentedEffect = "If you expend two uses of mythic power, you can spend 1 round implanting a false memory in the affected target. This false memory is limited to events that could have occurred during the time it just forgot, as if using modify memory but limited to that short period of time. For example, you couldn’t implant the memory of a lengthy conversation, as that couldn’t happen in the forgotten length of time. The target can attempt a Will saving throw (DC equal to the mythic memory lapse DC plus your tier) to resist this implanted memory. Success means no memory is implanted, but the target still forgets the allotted time.",
            augmentedMinTier = 3,
        ),
        MythicSpellDef(
            spellId = "mighty_fist_of_the_earth",
            mythicEffect = "Add your tier to the rock’s attack roll and damage roll. Increase the critical multiplier of the attack by 1 (maximum ×4).",
        ),
        MythicSpellDef(
            spellId = "monstrous_physique_i",
            mythicEffect = "Each mythic monstrous physique spell must be learned individually, and you must know the respective non-mythic monstrous physique spell to learn its mythic version. You don’t have to learn them in order, and aren’t required to know a lower-level mythic monstrous physique spell before you learn a higher-level one (for example, you can learn mythic monstrous physique II if you know monstrous physique II, even if you don’t know mythic monstrous physique I). Each mythic monstrous physique spell adds the following benefits to its respective non-mythic version. The spell’s bonuses to ability scores increase by 2 each, the natural armor bonus increases by 1, and the ability score penalties decrease by 2 each (minimum penalty of 0). Alternatively, you can cast this spell on another willing creature, changing the range to touch and the target to one creature.",
            augmentedEffect = "If you expend two uses of mythic power, the ability score bonuses increase by an additional 2. Additionally, you can cast this spell on other willing creatures, changing the range to touch and the target to one creature per tier.",
            augmentedMinTier = 4,
        ),
        MythicSpellDef(
            spellId = "monstrous_physique_ii",
            mythicEffect = "Each mythic monstrous physique spell must be learned individually, and you must know the respective non-mythic monstrous physique spell to learn its mythic version. You don’t have to learn them in order, and aren’t required to know a lower-level mythic monstrous physique spell before you learn a higher-level one (for example, you can learn mythic monstrous physique II if you know monstrous physique II, even if you don’t know mythic monstrous physique I). Each mythic monstrous physique spell adds the following benefits to its respective non-mythic version. The spell’s bonuses to ability scores increase by 2 each, the natural armor bonus increases by 1, and the ability score penalties decrease by 2 each (minimum penalty of 0). Alternatively, you can cast this spell on another willing creature, changing the range to touch and the target to one creature.",
            augmentedEffect = "If you expend two uses of mythic power, the ability score bonuses increase by an additional 2. Additionally, you can cast this spell on other willing creatures, changing the range to touch and the target to one creature per tier.",
            augmentedMinTier = 4,
        ),
        MythicSpellDef(
            spellId = "monstrous_physique_iii",
            mythicEffect = "Each mythic monstrous physique spell must be learned individually, and you must know the respective non-mythic monstrous physique spell to learn its mythic version. You don’t have to learn them in order, and aren’t required to know a lower-level mythic monstrous physique spell before you learn a higher-level one (for example, you can learn mythic monstrous physique II if you know monstrous physique II, even if you don’t know mythic monstrous physique I). Each mythic monstrous physique spell adds the following benefits to its respective non-mythic version. The spell’s bonuses to ability scores increase by 2 each, the natural armor bonus increases by 1, and the ability score penalties decrease by 2 each (minimum penalty of 0). Alternatively, you can cast this spell on another willing creature, changing the range to touch and the target to one creature.",
            augmentedEffect = "If you expend two uses of mythic power, the ability score bonuses increase by an additional 2. Additionally, you can cast this spell on other willing creatures, changing the range to touch and the target to one creature per tier.",
            augmentedMinTier = 4,
        ),
        MythicSpellDef(
            spellId = "monstrous_physique_iv",
            mythicEffect = "Each mythic monstrous physique spell must be learned individually, and you must know the respective non-mythic monstrous physique spell to learn its mythic version. You don’t have to learn them in order, and aren’t required to know a lower-level mythic monstrous physique spell before you learn a higher-level one (for example, you can learn mythic monstrous physique II if you know monstrous physique II, even if you don’t know mythic monstrous physique I). Each mythic monstrous physique spell adds the following benefits to its respective non-mythic version. The spell’s bonuses to ability scores increase by 2 each, the natural armor bonus increases by 1, and the ability score penalties decrease by 2 each (minimum penalty of 0). Alternatively, you can cast this spell on another willing creature, changing the range to touch and the target to one creature.",
            augmentedEffect = "If you expend two uses of mythic power, the ability score bonuses increase by an additional 2. Additionally, you can cast this spell on other willing creatures, changing the range to touch and the target to one creature per tier.",
            augmentedMinTier = 4,
        ),
        MythicSpellDef(
            spellId = "murderous_command",
            mythicEffect = "This spell lasts for a number of rounds equal to your tier. Each round after the first, the target can attempt a new saving throw at the beginning of its turn to break free of the spell.",
            augmentedEffect = "If you expend two uses of mythic power, the target attacks its nearest ally with its most powerful spell, spell-like ability, or supernatural ability. If it has no such ability, it attacks the ally with a melee weapon or natural weapon as normal and gains a +4 morale bonus on the attack and damage rolls.",
        ),
        MythicSpellDef(
            spellId = "named_bullet",
            mythicEffect = "Increase the critical multiplier of the target weapon by 1 (maximum ×4).",
            augmentedEffect = "If you expend two uses of mythic power, the target ammunition or weapon returns to the creature that shot or threw it just before that creature’s next turn (similar to a returning weapon). The spell isn’t discharged until the target is used to attempt a second attack against the named creature. Ammunition that hits is destroyed and doesn’t return.",
            augmentedMinTier = 2,
        ),
        MythicSpellDef(
            spellId = "oath_of_peace",
            mythicEffect = "You don’t provoke attacks of opportunity when you attempt Heal checks, cast targeted spells with the harmless descriptor, or use positive energy effects to heal living creatures.",
        ),
        MythicSpellDef(
            spellId = "orb_of_the_void",
            mythicEffect = "A creature that fails its save against the orb gains 2 negative levels rather than 1. A successful Fortitude save reduces this to 1 negative level.",
            augmentedEffect = "If you expend two uses of mythic power, the orb doesn’t automatically stop when in enters a space with a living creature, but the saving throw DC decreases by 2 for each creature after the first it affects each round. An individual creature can be affected by the orb of the void only once per round, even if the orb moves through its space more than once.",
            augmentedMinTier = 6,
        ),
        MythicSpellDef(
            spellId = "pernicious_poison",
            mythicEffect = "The number of successful saving throws needed to cure a poison increases by one. If the poison deals ability damage on a failed saving throw, that ability damage increases by 1.",
            augmentedEffect = "If you expend two uses of mythic power, the target’s penalty on saves against poison increases to –8, and the penalty for attempting to cure the target with skill or magic increases to –8. If you expend three uses of mythic power, the poison bypasses the creature’s poison immunity (this doesn’t affect poison immunity from not having a Constitution score).",
            augmentedMinTier = 6,
        ),
        MythicSpellDef(
            spellId = "pillar_of_life",
            mythicEffect = "The damage healed increases to 3d8 points of damage + 1 point per caster level (maximum +20). The damage dealt to undead increases to 1d8 points of damage per caster level (maximum 10d8), or 2d6 points of damage per caster level for undead vulnerable to bright light (maximum 20d6). If a dead creature is brought into the pillar’s square and that creature could be revived by breath of life, the pillar of life ends and the creature returns to life as per breath of life.",
        ),
        MythicSpellDef(
            spellId = "pox_pustules",
            mythicEffect = "The Dexterity penalty increases to –6. The target takes 1 point of bleed damage each round. If the target spends a move action scratching, increase its bleed damage each round by 1. If the bleeding is stopped, scratching causes it to start again at 1 point of bleed per round.",
        ),
        MythicSpellDef(
            spellId = "resonating_word",
            mythicEffect = "The damage dealt increases to 8d6 points on the 1st and 2nd rounds and 15d6 on the 3rd round. The target takes a –4 penalty on saving throws against all sonic effects.",
        ),
        MythicSpellDef(
            spellId = "ricochet_shot",
            mythicEffect = "If the attack hits the secondary target, the wielder can select a tertiary target within 20 feet of the secondary target. This functions like a ricochet off the primary target. The tertiary target must be a different creature than the primary target.",
            augmentedEffect = "If you expend two uses of mythic power, the secondary and tertiary attacks gain the enhancement bonus and magic qualities of the attack against the primary target.",
            augmentedMinTier = 3,
        ),
        MythicSpellDef(
            spellId = "sacred_bond",
            mythicEffect = "The range at which you and the target can cast conjuration (healing) spells on each other increases to medium (100 feet + 10 feet per caster level). When you or the target uses the sacred bond to cast a healing spell on the other, the caster also heals a number of hit points equal to the minimum amount the spell can heal.",
            augmentedEffect = "If you expend two uses of mythic power, casting a healing spell through the link heals the caster the normal amount instead of the minimum amount. You and the target can use the link to heal each other with targeted healing abilities such as lay on hands. Unlike with healing spells, a character using a healing ability in this way doesn’t heal herself.",
            augmentedMinTier = 6,
        ),
        MythicSpellDef(
            spellId = "sanctify_armor",
            mythicEffect = "You gain DR 5/evil while wearing the target armor. While you’re using your judgment or smite ability, this improves to DR 10/evil.",
            augmentedEffect = "If you expend two uses of mythic power, when you use judgment or smite, add half your tier to your AC as a sacred bonus.",
            augmentedMinTier = 3,
        ),
        MythicSpellDef(
            spellId = "sands_of_time",
            mythicEffect = "You age the target by two categories instead of one. The damage dealt to objects, constructs, and undead increases to 5d6 points of damage + 1 point per caster level (maximum +20).",
            augmentedEffect = "If you expend four uses of mythic power, the duration changes to instantaneous. If the target is a living creature, its age increases to venerable, regardless of its current age. A non-mythic creature receives no saving throw against this, but a mythic creature can attempt a Fortitude save against the spell’s DC to reduce the duration to 10 minutes per level and the effect to two age categories instead of automatically changing to venerable. If the target is an object, construct, or undead, it takes 30 points of damage per caster level. A mythic creature that succeeds at a Fortitude takes only half damage.",
            augmentedMinTier = 8,
        ),
        MythicSpellDef(
            spellId = "saving_finale",
            mythicEffect = "Add your tier as a bonus on the saving throw reroll.",
        ),
        MythicSpellDef(
            spellId = "scorching_ash_form",
            mythicEffect = "The damage dealt increases to 3d6 points of fire damage. This otherwise makes the same changes as mythic gaseous form.",
            augmentedEffect = "If you expend two uses of mythic power, the target can shift into or out of scorching ash form as a move action.",
        ),
        MythicSpellDef(
            spellId = "scouring_winds",
            mythicEffect = "The spell’s damage increases to 4d8 points of piercing damage. Any creature in the area at the start of your turn must succeed at a Reflex save or be blinded for as long as it remains in the area and for 1d4 rounds after it leaves.",
            augmentedEffect = "If you expend two uses of mythic power, the sandstorm’s radius and height each increase to 40 feet, and the damage dealt increases to 6d8 points of piercing damage. Each round, you can either move the storm up to 50 feet as a move action or up to 10 feet as a swift action.",
            augmentedMinTier = 5,
        ),
        MythicSpellDef(
            spellId = "shadow_anchor",
            mythicEffect = "Add your tier to the CMD of the shadow tether. A creature attempting to escape the shadow tether using planar travel or teleportation must succeed at a Will saving throw or be shunted to the Plane of Shadow instead of its intended destination, as if it had cast shadow walk (if the target could not reach the Shadow Plane from its current location using shadow walk, this aspect of the spell has no effect).",
        ),
        MythicSpellDef(
            spellId = "shadow_weapon",
            mythicEffect = "Add your tier to your caster level when determining what enhancement bonus or weapon special abilities the weapon can have. The weapon deals half damage to creatures that disbelieve in it and to objects, instead of only 1 point. You can spend a swift action to transform the weapon into a dull black metal ring on your finger, or to return it from its ring form to its weapon form in your hand.",
        ),
        MythicSpellDef(
            spellId = "strangling_hair",
            mythicEffect = "You may use your hair to attempt dirty trick, disarm, steal, or trip combat maneuvers instead of grapple combat maneuvers. Add your tier to combat maneuver checks attempted with your hair and to your hair’s damage rolls made as part of a grapple.",
        ),
        MythicSpellDef(
            spellId = "sun_metal",
            mythicEffect = "The additional damage dealt by the weapon increases to 1d6 points of fire damage. Any creature struck by the weapon is dazzled for 1 round (no saving throw). On a critical hit, the target is blinded for 1 round (Fortitude negates, DC equal to the DC of the spell).",
        ),
        MythicSpellDef(
            spellId = "surmount_affliction",
            mythicEffect = "You can cast this spell with no verbal or somatic component, and even if you’re helpless (but not unconscious). You temporarily overcome a number of additional harmful conditions equal to half your tier.",
            augmentedEffect = "If you expend three uses of mythic power, you become immune to all afflictions the spell can normally overcome. In addition, you overcome (but do not become immune to) one of the following conditions: exhausted, nauseated, panicked, petrified, staggered, and stunned.",
            augmentedMinTier = 7,
        ),
        MythicSpellDef(
            spellId = "theft_ward",
            mythicEffect = "Add your tier to the Perception check bonus. Add your tier to your CMD against disarm and steal combat maneuvers attempted against the item.",
        ),
        MythicSpellDef(
            spellId = "touch_injection",
            mythicEffect = "Add half your tier to the DC of a poison or potion you inject into another creature with this spell. If you do this with a substance that grants a skill bonus, add your tier to that skill bonus.",
        ),
        MythicSpellDef(
            spellId = "true_form",
            mythicEffect = "The spell’s target changes to up to one creature per 2 caster levels. If a target is a creature that has the ability to change shape between a specific set of forms (such as a barghest or lycanthrope), you may choose which form the creature takes. To force such a creature into a form, you must have either seen it in that form or succeeded at an appropriate Knowledge check to know the creature has the ability to take that form.",
            augmentedEffect = "If you expend three uses of mythic power, the spell creates an area affecting all shapechanging creatures. The range changes to 30 feet and the spell affects all creatures in a 30-foot radius around you. Each creature must attempt a saving throw against the spell every round it remains in the area.",
            augmentedMinTier = 6,
        ),
        MythicSpellDef(
            spellId = "tsunami",
            mythicEffect = "The wave increases to 20 feet wide per caster level and 3 feet tall per caster level. The damage dealt to those struck by the wave increases to 12d6 points of bludgeoning damage. Add your tier to the wave’s special combat maneuver check. The damage dealt to those that fail to escape the wave increases to 6d8 points of bludgeoning damage.",
            augmentedEffect = "If you expend three uses of mythic power, you create a truly monstrous wave. The wave increases to 20 feet deep, 20 feet wide per caster level, and 5 feet tall per caster level. The duration of the effect increases to 10 rounds, and the speed of the wave increases to 120 feet per round on the surface of the water and 60 feet per round on land or underwater.",
            augmentedMinTier = 5,
        ),
        MythicSpellDef(
            spellId = "unshakable_chill",
            mythicEffect = "On a failed save, the target immediately takes 1d6 points of nonlethal cold damage per tier. Add your tier to the DC of any other Fortitude saves the target attempts to resist severe cold as",
        ),
        MythicSpellDef(
            spellId = "vomit_twin",
            mythicEffect = "Any spell you cast that has a range of touch, close, medium, or long can originate from the twin instead of you. The twin gains a deflection bonus to AC equal to your tier, and has hit points equal to double your caster level. The twin can attempt attacks of opportunity using your base attack bonus, but has no ability score modifiers, skills, or feats. It threatens an area appropriate for your size and wields a copy of the weapon you were wielding when you cast mythic vomit twin. If the twin’s weapon is destroyed or disarmed, on your turn the twin generates a new weapon from its own substance. Its attacks deal damage using that weapon’s die type.",
            augmentedEffect = "If you expend two uses of mythic power, you create two copies when you cast the spell, and both can be active at the same time. If you instead expend three uses of mythic power, you create three copies when you cast the spell, and all three can be active at the same time.",
            augmentedMinTier = 5,
        ),
        MythicSpellDef(
            spellId = "walk_through_space",
            mythicEffect = "You can teleport as either a move action or a swift action, but never more than once per round. If you expend a move action and a swift action, you may teleport up to 60 feet.",
        )
    )
}

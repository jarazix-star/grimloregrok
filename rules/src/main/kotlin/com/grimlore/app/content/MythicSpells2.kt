package com.grimlore.app.content

import com.grimlore.app.model.MythicSpellDef

/**
 * Mythic Adventures Chapter 3, "Mythic Spell Descriptions" continued (p. 92-112, Dominate Person
 * through Word of Chaos) - the rest of the alphabet after MythicSpells.kt's first pass. Same
 * discipline: only spells that already exist in Grimlore's database get an entry here; mythic
 * versions of Ultimate Combat/Ultimate Magic/APG/ARG spells Grimlore hasn't ingested yet (e.g.
 * Dust of Twilight, Sacred Bond, Sanctify Armor) are left out rather than creating unreachable
 * orphaned data.
 */
object MythicSpells2 {
    val all = listOf(
        MythicSpellDef(
            "dominate_person",
            "The Sense Motive DC to notice your target is dominated increases by double your tier. You can give orders even if the target is protected by non-mythic effects that block magical control (such as protection from evil). Against a mythic effect, you can attempt a caster level check (DC 15 + the effect's caster level, adding your tier, opposed by the caster's tier as a DC bonus) to overcome it. If the target succeeds at its Will save to break your control, you can expend one use of mythic power as an immediate action to force it to reroll and use the lower result.",
        ),
        MythicSpellDef(
            "dream",
            "You or the messenger may ask the dreamer questions as if using speak with dead to speak with a corpse. An unwilling dreamer can resist with a Will save (as speak with dead, using the DC dream would have if it allowed a save). Answers remain brief and cryptic.",
        ),
        MythicSpellDef(
            "earthquake",
            "Damage to structures increases by 10 per tier. Damage from cave-ins/landslides increases to 10d8. Damage to those pinned beneath rubble increases to 1d10 per minute. Add your tier to the DC of concentration and Constitution checks caused by this spell.",
            "If you expend two uses of mythic power, the spell lasts an additional round and the spread's radius increases by 20 feet. Each round it remains in effect, you may expend another use of mythic power on your turn to continue it 1 more round and extend the radius another 20 feet.",
            8,
        ),
        MythicSpellDef(
            "elemental_body_i",
            "Each mythic elemental body spell must be learned individually (you must know the matching non-mythic spell), though not in order. The spell's ability score bonuses increase by 2, natural armor bonus increases by 1, and ability penalties decrease by 2 (minimum 0). There's a 50% chance any critical hit or sneak attack against you is treated as a normal hit, as if wearing medium fortification armor.",
            "If you expend two uses of mythic power, the ability score bonuses increase by an additional 2. A number of times equal to your tier, you can add half your tier to the DC of one spell you cast with an energy descriptor matching your elemental type (air: electricity, earth: acid, fire: fire, water: cold).",
            3,
        ),
        MythicSpellDef(
            "elemental_body_ii",
            "Each mythic elemental body spell must be learned individually (you must know the matching non-mythic spell), though not in order. The spell's ability score bonuses increase by 2, natural armor bonus increases by 1, and ability penalties decrease by 2 (minimum 0). There's a 50% chance any critical hit or sneak attack against you is treated as a normal hit, as if wearing medium fortification armor.",
            "If you expend two uses of mythic power, the ability score bonuses increase by an additional 2. A number of times equal to your tier, you can add half your tier to the DC of one spell you cast with an energy descriptor matching your elemental type (air: electricity, earth: acid, fire: fire, water: cold).",
            3,
        ),
        MythicSpellDef(
            "endure_elements",
            "The target changes to one creature touched per level. Affected creatures gain cold resistance 5 and fire resistance 5, aren't slowed by snow, ignore Perception/ranged-attack penalties from hail/rain/sleet/snow, and treat wind as one category weaker.",
        ),
        MythicSpellDef(
            "enervation",
            "The negative levels inflicted increase to 1d6, and the target is sickened for 24 hours. An undead struck by the ray gains 1d6×5 temporary hit points for a number of hours equal to your caster level.",
            "If you expend two uses of mythic power, any creature attempting to remove the target's negative levels must succeed at a caster level check (DC 10 + your caster level + your tier).",
            3,
        ),
        MythicSpellDef(
            "enlarge_person",
            "You can increase the target's size by up to two categories (maximum Huge). Growing two sizes multiplies weight by 25, grants a +4 size bonus to Strength, and imposes a -4 size penalty to Dexterity and -2 on attack rolls/AC. A Medium humanoid grown to Huge has a 15-foot space and 10-foot reach. Mythic enlarge person counters and dispels mythic reduce person.",
        ),
        MythicSpellDef(
            "entangle",
            "The spell functions even in areas without vegetation, sprouting plants from the ground that can reach creatures up to 10 feet in the air. Affected plants sprout thorns dealing 1d6 damage each round to creatures in the area.",
        ),
        MythicSpellDef(
            "entropic_shield",
            "When a ranged attack misses because of this spell, there's a 50% chance it's redirected back at the attacker (using the same attack roll result) instead of just being deflected.",
        ),
        MythicSpellDef(
            "expeditious_retreat",
            "The speed bonus increases to 40 feet. Add your tier to Acrobatics checks to avoid attacks of opportunity from movement, and to your AC against an attack of opportunity your movement provokes.",
        ),
        MythicSpellDef(
            "faerie_fire",
            "Outlined creatures are dazzled. The spell outlines figment illusions of caster level equal to or less than your tier in the burst, revealing them as illusions.",
            "If you expend two uses of mythic power, each creature in the burst must succeed at a Fortitude save or be blinded for 1 round.",
            2,
        ),
        MythicSpellDef(
            "false_life",
            "Temporary hit points increase to 2d8 + 2 per caster level (maximum +20). As an immediate action after an attack hits and damage is rolled (but before you take it), you can dismiss the spell's remaining duration to prevent 1 point of Strength/Dexterity/Constitution damage per 10 remaining temporary hit points.",
        ),
        MythicSpellDef(
            "feather_fall",
            "The spell affects one additional target per level, and targets don't need to be within 20 feet of each other.",
            "If you expend two uses of mythic power, targets fall at normal (unslowed) speed but land safely, creating a 10-foot burst of force dealing 1d6 damage per caster level (maximum 5d6, Reflex half, DC = feather fall's DC) on landing; the falling targets themselves are unaffected by the blast.",
            4,
        ),
        MythicSpellDef(
            "finger_of_death",
            "Damage increases to 15 per caster level plus 1d8 Constitution damage. A creature that succeeds at its save instead takes 3d8 + 1 per caster level, 1d4 Constitution damage, and is staggered for 1 round.",
        ),
        MythicSpellDef(
            "fire_seeds",
            "Each acorn's damage increases to 1d6 fire per caster level (maximum 20d6 total, 10d6 per acorn). Each holly berry's damage increases to 2d6 + 2 per caster level. A creature failing its Reflex save against either catches fire, taking 2d6 fire damage per round until extinguished (using the spell's save DC).",
        ),
        MythicSpellDef(
            "fire_shield",
            "Damage to attackers increases to 1d8 + 1 per caster level (maximum +15). A chill shield grants fire immunity; a warm shield grants cold immunity.",
        ),
        MythicSpellDef(
            "fire_storm",
            "Damage increases to 1d8 per caster level (maximum 20d8); half is fire damage, half is divine energy bypassing fire resistance/immunity. You can exclude animals from damage as you already can plants.",
            "If you expend two uses of mythic power, choose a creature type (and subtype, if humanoid/outsider) to exclude from the spell entirely; each additional use of mythic power excludes another type.",
            8,
        ),
        MythicSpellDef(
            "fireball",
            "Damage increases to 1d10 fire per caster level (maximum 10d10). A creature failing its Reflex save catches fire, taking 2d6 fire damage per round until extinguished (using the spell's DC).",
            "If you expend two uses of mythic power, maximum damage increases to 20d10, the area becomes a 40-foot radius, and fire damage bypasses fire resistance and immunity.",
            6,
        ),
        MythicSpellDef(
            "flame_blade",
            "The blade's damage increases to 2d6 fire + 1 per caster level (maximum +20) and threatens a critical on 18-20 as an actual scimitar would.",
            "If you expend two uses of mythic power, the blade threatens a critical on 15-20 and bypasses hardness, fire resistance, and fire immunity.",
            3,
        ),
        MythicSpellDef(
            "flame_strike",
            "Damage increases to 1d8 per caster level (maximum 15d8), and the area becomes a 20-foot-radius, 40-foot-high cylinder. You may have the divine half of the damage affect only one specific creature type, as the bane weapon quality.",
        ),
        MythicSpellDef(
            "flesh_to_stone",
            "A creature that succeeds at its save is partially petrified, slowed (as slow) for a number of rounds equal to your tier (or until it spends a full-round action breaking free, taking 5d10 damage to itself). The spell can affect objects and undead primarily made of flesh or bone (such as corpses/zombies), though not the target's gear.",
            "If you expend two uses of mythic power, any Large or smaller creature fully petrified by the spell immediately animates and follows your commands, as if you had cast animate objects.",
            9,
        ),
        MythicSpellDef(
            "floating_disk",
            "The disk lasts 2 hours per caster level and carries up to 200 pounds per caster level. It always keeps pace with you regardless of your speed. Objects on it count as weightless gear for teleportation purposes. As a free action, you can reshape it between a concave disk and a 4-gallon bucket-like shape.",
        ),
        MythicSpellDef(
            "fly",
            "The fly speed becomes 120 feet (80 feet in medium/heavy armor or with a medium/heavy load) with perfect maneuverability. When the duration expires, the target gets feather fall for a number of rounds equal to your caster level.",
            "If you expend two uses of mythic power, the target adds your tier on Reflex saves and as a dodge bonus to AC while flying.",
            3,
        ),
        MythicSpellDef(
            "fog_cloud",
            "The fog's radius increases to 50 feet.",
            "If you expend two uses of mythic power, the radius becomes 500 feet and height 100 feet, resistant to wind unless the wind covers the whole area. At 6th tier, expending three uses instead increases range/radius to 1 mile and height to 500 feet, with the same wind resistance.",
            3,
        ),
        MythicSpellDef(
            "foresight",
            "The insight bonus increases to +3. If cast on another creature, you and the target are both warned simultaneously and both gain the spell's insight bonus.",
        ),
        MythicSpellDef(
            "form_of_the_dragon_i",
            "Each mythic form of the dragon spell must be learned individually (you must know the matching non-mythic spell), though not in order. Ability score bonuses increase by 2, natural armor bonus increases by 1, and breath weapon damage increases to 10d6. All natural attacks increase by one step (Improved Natural Attack).",
            "If you expend two uses of mythic power, the ability score bonuses increase by an additional 2, and you can revert between normal and dragon form without ending the spell a number of times equal to your tier.",
            3,
        ),
        MythicSpellDef(
            "gaseous_form",
            "Damage reduction changes to DR 10/epic and magic, and fly speed increases to 30 feet. As a free action, the target can expand to double its normal space/height (blocking vision like obscuring mist) and return to normal size.",
            "If you expend two uses of mythic power, the target can shift into or out of gaseous form as a move action.",
        ),
        MythicSpellDef(
            "giant_vermin",
            "The transformed vermin gain DR 5/magic and either the advanced or giant creature template.",
            "If you expend two uses of mythic power, transformed vermin also gain the agile or savage mythic template for the spell's duration. At 9th tier, expending three uses instead makes the duration instantaneous (permanent giant size); you lose control after a number of days equal to your tier unless you have another means of control, though the creature template stays.",
            6,
        ),
        MythicSpellDef(
            "globe_of_invulnerability",
            "Add half your tier to the level of non-mythic spells the globe excludes. The globe excludes mythic spells of 4th level or lower.",
        ),
        MythicSpellDef(
            "glyph_of_warding",
            "Add your tier to the DC to detect or disable the glyph. Blast glyph damage increases to 1d6 per caster level (maximum 20d6). Add half your tier to the maximum spell level you can store.",
        ),
        MythicSpellDef(
            "goodberry",
            "Each berry provides a full day's nourishment and counts as 1 hour of complete rest for removing exhaustion, fatigue, or nonlethal damage.",
            "If cast to affect only one berry, you can imbue it with any harmless prepared druid spell (maximum level equal to half your tier, expending one use of mythic power per spell level in addition to the base cost); eating the berry triggers the spell as if you'd cast it on the eater, similar to imbue with spell ability.",
            2,
        ),
        MythicSpellDef(
            "grease",
            "Cast on an area, add your tier to the Acrobatics DC to move through it. Cast on armor/clothing, add your tier to Escape Artist checks, grapple-escape maneuver checks, and CMD against being grappled.",
            "You can expend two uses of mythic power to make the grease flammable (igniting from any candle-sized flame): an ignited greased area deals 1d3 fire damage per turn (with a chance to catch fire); an ignited greased creature takes 2d6 fire damage (with a chance to catch fire, DC increased by your tier).",
        ),
        MythicSpellDef(
            "guards_and_wards",
            "You're alerted whenever a creature enters the warded area (as mental alarm) while on the same plane. You can concentrate to observe the area at will as arcane eye, with the sensor appearing where you designated at casting. You can place two of the five listed minor effects instead of one.",
            "You can place additional effects (black tentacles, targeted dispel magic, entangle, explosive runes, or slow at set points) within the warded area, one use of mythic power per additional effect.",
            3,
        ),
        MythicSpellDef(
            "gust_of_wind",
            "Wind force increases to windstorm speed (~70 mph); all described effects affect creatures one size larger. Ranged attacks can't be made in the area, and it automatically blows out unprotected flames (75% chance for protected ones).",
            "If you expend two uses of mythic power, the spell lasts 1 additional round and range increases by 30 feet; as a swift action at the start of your turn, expend another use to extend duration and range again.",
            2,
        ),
        MythicSpellDef(
            "harm",
            "Damage increases to 15 per caster level (maximum 225).",
            "If you expend two uses of mythic power, the spell also acts as poison.",
        ),
        MythicSpellDef(
            "haste",
            "Affected creatures gain an additional move action each round, and the speed increase becomes 50 feet (maximum triple normal speed for that movement type).",
            "If you expend two uses of mythic power, the speed increase becomes 70 feet with no speed cap, and a creature moving at least 30 feet on its turn can travel across liquid as if solid (taking only half damage from contact-damaging liquids).",
            3,
        ),
        MythicSpellDef(
            "heal",
            "Damage cured increases to 15 per caster level (maximum 225).",
            "If you expend two uses of mythic power, the spell also acts as restoration.",
        ),
        MythicSpellDef(
            "heat_metal",
            "Damage increases to 1d8 fire on rounds 2 and 6 and 2d8 fire on rounds 3-5. A creature taking fire damage from the spell must succeed at a Reflex save or catch fire.",
        ),
        MythicSpellDef(
            "heroism",
            "The morale bonus increases to +4 and applies to all checks, attack rolls, saves, and weapon damage rolls. Adjacent allies gain a +4 morale bonus against fear.",
            "If you expend two uses of mythic power, the target gains one additional attack per full attack (as haste), usable a number of times equal to your tier.",
            3,
        ),
        MythicSpellDef(
            "hideous_laughter",
            "A creature of a different type than you gets no save bonus. The target takes 1d6 nonlethal damage each round it laughs. After a failed initial save, it must succeed at two follow-up full-round-action saves to end the spell; succeeding at only one stops the damage but not the incapacitation.",
            "If you expend two uses of mythic power, the laughter becomes contagious: allies within 30 feet who can hear it must save or become sickened until the target stops laughing (ending if they move away or can't hear it for a full round).",
        ),
        MythicSpellDef(
            "hold_portal",
            "The target portal can be as large as 30 square feet per caster level. A creature forcing it open must first succeed at a Will save (mind-affecting) against the spell's DC or be unable to open it.",
        ),
        MythicSpellDef(
            "holy_smite",
            "Damage to evil outsiders increases to 1d10 per caster level (maximum 10d10); damage to other evil creatures increases to 1d12 per 2 caster levels (maximum 5d12). Blinded duration increases to 2 rounds (1 round on a successful save).",
        ),
        MythicSpellDef(
            "holy_word",
            "When determining the spell's effect on non-mythic creatures, add your tier to your caster level. Nongood creatures that fail their saves also take a -4 penalty on attack rolls and saves, and their spell resistance decreases by 5, for as long as the other effects last.",
        ),
        MythicSpellDef(
            "ice_storm",
            "Bludgeoning damage increases to 4d8 and cold damage to 3d6. The ground becomes icy/hailstone-covered as grease (5+ fire damage to a square melts it, negating the effect).",
            "If you expend two uses of mythic power, one creature in the area is paralyzed (as hold person) and gains vulnerability to fire while paralyzed.",
            6,
        ),
        MythicSpellDef(
            "inflict_critical_wounds",
            "Damage increases to 8d8 + 2 per caster level (maximum +40). A living target that fails its save is sickened for 1 round per caster level (maximum 20 rounds).",
        ),
        MythicSpellDef(
            "inflict_light_wounds",
            "Damage increases to 2d8 + 2 per caster level (maximum +10). A living target that fails its save is sickened for 1 round per caster level (maximum 5 rounds).",
        ),
        MythicSpellDef(
            "inflict_moderate_wounds",
            "Damage increases to 4d8 + 2 per caster level (maximum +20). A living target that fails its save is sickened for 1 round per caster level (maximum 10 rounds).",
        ),
        MythicSpellDef(
            "inflict_serious_wounds",
            "Damage increases to 6d8 + 2 per caster level (maximum +30). A living target that fails its save is sickened for 1 round per caster level (maximum 15 rounds).",
        ),
        MythicSpellDef(
            "invisibility",
            "The invisible target can't be detected with detect magic or similar aura-detecting spells. The invisibility can't be penetrated, revealed, or dispelled by spells of 2nd level or lower (though true seeing and dust of appearance still work).",
            "If you expend two uses of mythic power, the target is also undetectable by blindsense, blindsight, scent, and tremorsense.",
            3,
        ),
        MythicSpellDef(
            "irresistible_dance",
            "You choose an unending dance (new save each round, failure extends duration by 1 round) or a dance of death (-4 on attacks/saves/checks, 1d4 Con damage per round). Either way, as a move action you can puppet the target through a half-speed move along a path you specify (requiring line of sight and Medium range), which provokes attacks of opportunity and doesn't count against the target's own movement. Can't move a target that succeeded its initial save.",
        ),
        MythicSpellDef(
            "knock",
            "Unlocks up to three means of closure instead of two, and automatically opens simple/average-quality locks with no caster level check. Against an arcane lock, you get a free dispel attempt (as targeted dispel magic, adding your tier).",
            "You can expend two uses of mythic power to target one locked item per tier at once, unlocking up to four closures each, freely dispelling arcane lock on each, and auto-opening up to good-quality locks. Trapped doors reveal their trap's general nature without triggering it (and stay unlocked but closed). A barred gate/portcullis counts as two locked doors.",
            3,
        ),
        MythicSpellDef(
            "levitate",
            "You can affect a number of targets up to your caster level (maximum 100 lb. per caster level total), directing them all identically with a move action.",
            "If you expend 10 uses of mythic power, you permanently levitate a 5-foot cube of rock (movable 20 feet per move action); touching cubes can be moved together as one, and each supports ~1,000 lb., useful as bridge/foundation material.",
            8,
        ),
        MythicSpellDef(
            "lightning_bolt",
            "Damage increases to 1d8 electricity per caster level (maximum 10d8). A creature that fails its save is staggered for 1 round.",
            "If you expend two uses of mythic power, you can bend the line once up to 90 degrees, and a creature that fails its save is stunned for 1 round instead.",
            3,
        ),
        MythicSpellDef(
            "limited_wish",
            "When duplicating another spell, you can duplicate a mythic spell you know/have prepared; if not, expending a second use of mythic power lets you duplicate the mythic version anyway.",
            "If you expend two uses of mythic power, you can cast a silent, stilled mythic limited wish even while helpless (but not unconscious).",
        ),
        MythicSpellDef(
            "mage_armor",
            "The armor bonus increases to +6. There's a 50% chance any critical hit or sneak attack is negated and treated as a normal hit, as if wearing moderate fortification armor.",
        ),
        MythicSpellDef(
            "magic_fang",
            "The spell affects an additional number of the target's natural weapons equal to your tier.",
        ),
        MythicSpellDef(
            "magic_fang_greater",
            "Functions like mythic magic fang. You can add one weapon special ability (flaming, frost, keen, merciful, shock, or thundering) to affected natural attacks/unarmed strikes, choosing only one per casting.",
            "If you expend two uses of mythic power, you can reduce the enhancement bonus by 1 to add two of those abilities, or one of flaming burst/icy burst/shocking burst instead.",
            5,
        ),
        MythicSpellDef(
            "magic_missile",
            "Each missile's damage increases to 2d4+1, and missiles bypass shield and similar spell-blocking effects.",
            "If you expend two uses of mythic power, the spell creates double the normal number of missiles (affecting up to 10 creatures), range increases to line of sight, and it bypasses spell resistance and spell immunity.",
            4,
        ),
        MythicSpellDef(
            "magic_vestment",
            "You can add one armor (or shield) special ability to the target, with a base price modifier no greater than +1 enhancement bonus or 4,000 gp.",
            "If you expend two uses of mythic power, you can add any number of special abilities totaling no more than a +2 enhancement bonus or 15,000 gp.",
            3,
        ),
        MythicSpellDef(
            "magic_weapon_greater",
            "You can add one weapon special ability (flaming, frost, keen, merciful, shock, or thundering) to the weapon.",
            "If you expend two uses of mythic power, you can reduce the enhancement bonus by 1 to add two of those, or one of anarchic/axiomatic/flaming burst/holy/icy burst/shocking burst/unholy instead.",
            5,
        ),
        MythicSpellDef(
            "make_whole",
            "Damage repaired on a construct increases to 2d6 per caster level (maximum 10d6), and grants it a +2 enhancement bonus to an ability score for 24 hours. Repairing a magic item only requires your caster level to equal the item's, not double it.",
        ),
        MythicSpellDef(
            "maze",
            "A spectral minotaur hunts the trapped target; every round it fails to escape, it takes 2d8 + your tier piercing/slashing damage from the phantom.",
        ),
        MythicSpellDef(
            "meteor_swarm",
            "Meteors travel in a line from you to the target point, dealing 2d10 bludgeoning damage (Fortitude negates prone) to creatures in the path before exploding for 6d10 fire damage (failed Reflex also knocks prone and deafens for 1d4 rounds).",
            "If you expend two uses of mythic power, path damage increases to 4d10 and explosion damage to 10d10, with the fire damage bypassing fire resistance and immunity.",
            10,
        ),
        MythicSpellDef(
            "mirror_image",
            "The maximum number of images increases to 12. Destroying an image flashes light; a creature that destroys one must succeed at a Will save or be dazzled for 1 round.",
        ),
        MythicSpellDef(
            "mislead",
            "You create one illusory double per 5 caster levels in your square or an adjacent one, each given a simple telepathic programmed task. You can change a double's task with a swift/move/standard action and concentration.",
            "If you expend two uses of mythic power, the spell also grants the benefits of augmented mythic invisibility instead of greater invisibility.",
            4,
        ),
        MythicSpellDef(
            "modify_memory",
            "You can modify an additional 5 minutes of memory per tier, splittable across multiple memories (minimum 5 minutes each).",
            "If you expend four uses of mythic power, instead of altering the target's memory you alter everyone else's memory of the target (only the target saves) - the target becomes a stranger to the world, their deeds attributed to others. You can exempt a number of creatures up to your tier. Written records are unaffected unless you expend six more uses (records on other planes are always unaffected).",
            8,
        ),
        MythicSpellDef(
            "move_earth",
            "Each full round of casting reshapes a 25-foot-square area up to 10 feet deep. Creatures on/under the reshaped ground are knocked prone and moved to the nearest square outside the area (a successful Reflex save avoids prone but not the displacement).",
        ),
        MythicSpellDef(
            "nightmare",
            "Damage increases to 4d6, and the target is also shaken for 24 hours.",
            "If you expend enough uses of mythic power (one per spell level, in addition to the base cost, maximum level equal to half your tier), you can deliver a mind-affecting spell through the nightmare, affecting only the target, either immediately or on waking.",
            6,
        ),
        MythicSpellDef(
            "obscuring_mist",
            "Range increases to 50 feet, and the cloud's radius and height both increase to 50 feet.",
            "If you expend two uses of mythic power, range/radius increase to 500 feet and height to 100 feet, wind-resistant unless the whole area is affected, with burned-away mist returning in 1d4 rounds. At 6th tier, expending three uses instead extends range/radius to 1 mile and height to 500 feet, with the same resistance.",
            3,
        ),
        MythicSpellDef(
            "orders_wrath",
            "Damage to chaotic outsiders increases to 1d10 per caster level (maximum 10d10); damage to other chaotic creatures increases to 1d12 per 2 caster levels (maximum 5d12). Dazed duration increases to 2 rounds (1 round on a successful save).",
        ),
        MythicSpellDef(
            "phantasmal_killer",
            "If the target fails its Will save but succeeds at its Fortitude save, it's dazed until your next turn instead, then must attempt another Fortitude save: success deals 3d6 damage, failure kills it from fear.",
            "If you expend two uses of mythic power, the spell can affect a living target immune to fear, illusions, or mind-affecting effects.",
            6,
        ),
        MythicSpellDef(
            "phantom_steed",
            "The rider automatically succeeds at Ride checks to stay mounted. The mount's hit points increase to 10 + 2 per caster level, and speed to 30 feet per 2 caster levels (maximum 150 feet).",
            "If you expend two uses of mythic power, the steed becomes incorporeal (though its rider can interact with it normally).",
            3,
        ),
        MythicSpellDef(
            "plane_shift",
            "If you've been to the destination and are familiar with a location there, you can arrive on target at that spot with everyone transported.",
            "If you expend two uses of mythic power, transported creatures gain the effects of a planar adaptation spell for 1 hour on arrival.",
        ),
        MythicSpellDef(
            "polar_ray",
            "Damage increases to 1d8 cold per caster level (maximum 25d8) plus 1d6 Dexterity drain. A damaged target is partially encased in ice, halving its speed until the ice is destroyed (Strength/dispel check against the spell's DC, or 1 point of bludgeoning/fire damage per caster level); cold/incorporeal subtype or grapple immunity grants immunity to this part.",
        ),
        MythicSpellDef(
            "power_word_blind",
            "Treat the target's current hit points as lowered by 5× your tier for determining the spell's effect (permanently blinding it if low enough). A target with too many hit points instead treats all opponents as if it had 20% concealment for 1d4 rounds.",
            "If you expend two uses of mythic power, the effect lingers until the start of your next turn: if the target's hit points drop into a lower category during that time, the spell reapplies at the new category (hit point regain doesn't undo this).",
            3,
        ),
        MythicSpellDef(
            "power_word_kill",
            "Treat the target's current hit points as lowered by 5× your tier for determining the spell's effect (instantly killing it if low enough). A target with too many hit points instead becomes exhausted.",
            "If you expend four uses of mythic power, the effect lingers until the start of your next turn: if the target's hit points later drop enough to have been killed by the spell, it's instantly slain then.",
            6,
        ),
        MythicSpellDef(
            "power_word_stun",
            "Treat the target's current hit points as lowered by 5× your tier for determining the spell's effect (also extending the stun by an additional 2d4 rounds if it applies). A target with too many hit points instead becomes dazed for 1 round.",
            "If you expend three uses of mythic power, the effect lingers until the start of your next turn: if the target's hit points later drop into a lower category, the spell reapplies (extending the stun) at the new category.",
            6,
        ),
        MythicSpellDef(
            "prayer",
            "The luck bonus increases to +2 (enemy penalty to -2). On casting, affected allies immediately heal hit points equal to double your tier, and affected enemies immediately take damage equal to double your tier.",
        ),
        MythicSpellDef(
            "prismatic_sphere",
            "Casting also creates a prismatic spray radiating from one point on the sphere directly away from you, using the same save DC as the sphere.",
        ),
        MythicSpellDef(
            "prismatic_spray",
            "Automatically blinds creatures with up to 12 Hit Dice (instead of 8). Also attempts one bull rush (CMB = caster level + highest of Int/Wis/Cha modifier, no attack of opportunity) applied to each creature in the area.",
            "If you expend two uses of mythic power, the cone becomes a line; creatures in it are struck by two beams (three on a rolled 8), and the spell bypasses energy resistance and immunity.",
            6,
        ),
        MythicSpellDef(
            "protection_from_arrows",
            "Damage reduction increases to 15/magic, and the maximum damage prevented increases to 15 per caster level (maximum 150). If it prevents all damage from an attack, the projectile/weapon rebounds on the attacker using the same attack roll (destroyed if the attacker is also protected by mythic protection from arrows and it fully absorbs the rebound).",
        ),
        MythicSpellDef(
            "protection_from_chaos",
            "As mythic protection from evil, except it protects against chaotic creatures.",
        ),
        MythicSpellDef(
            "protection_from_evil",
            "AC/save bonuses increase to +4. An evil creature attempting to possess or mentally control the target must succeed at a Will save against the spell or take 1d6 damage per 2 caster levels (maximum 5d6) from mental feedback; a creature using spell resistance to bypass the protection instead saves or takes this damage each round it attacks the protected target.",
        ),
        MythicSpellDef(
            "protection_from_good",
            "As mythic protection from evil, except it protects against good creatures.",
        ),
        MythicSpellDef(
            "protection_from_law",
            "As mythic protection from evil, except it protects against lawful creatures.",
        ),
        MythicSpellDef(
            "ray_of_enfeeblement",
            "The Strength penalty increases to 1d8 + 1 per 2 caster levels (maximum +10). A target that fails its save is also fatigued.",
        ),
        MythicSpellDef(
            "reduce_person",
            "You can decrease the target's size by up to two categories (minimum Tiny). Shrinking two sizes divides weight by 16 and grants a +4 size bonus to Dexterity, a -4 size penalty to Strength, and +2 on attack rolls/AC. A Medium or Small humanoid shrunk to Tiny has a 2-1/2-foot space and no reach. Mythic reduce person counters and dispels mythic enlarge person.",
        ),
        MythicSpellDef(
            "regenerate",
            "Casting time changes to 1 standard action, targeting one living creature or corpse touched. Removes blinded/dazzled/deafened. The target gains regeneration equal to your tier (overcome by acid and fire) for 1 round per caster level. If the target died from amputation/decapitation within the past round, the spell regenerates lost parts and revives it (as breath of life), treating it as having negative hp equal to its Constitution.",
        ),
        MythicSpellDef(
            "repel_wood",
            "Casting time changes to 1 immediate action. You may cause one affected wooden object up to 5 inches in diameter to splinter and break.",
            "If you expend two uses of mythic power, the area becomes a 60-foot cone-shaped emanation from you.",
            3,
        ),
        MythicSpellDef(
            "resist_energy",
            "The target gains a +4 bonus on saves against damage of the chosen energy type. Once per round as a free action, it can grant one adjacent ally energy resistance 5 against that type for 1 round (10 at caster level 7, 15 at caster level 11).",
        ),
        MythicSpellDef(
            "reverse_gravity",
            "Creatures in (or entering) the area must succeed at a Fortitude save or be nauseated.",
            "If you expend three uses of mythic power, once per round as a move action you can select one creature or attached object (weighing no more than 100 lb. per caster level) that succeeded its Reflex save and force it to attempt a Fortitude save, pulling it upward on a failure.",
            8,
        ),
        MythicSpellDef(
            "sanctuary",
            "If an attacker succeeds its Will save to attack the target, add your tier to the target's AC against that attack. If the target heals another creature, that creature gains non-mythic sanctuary for 1 round (broken by attacking, and doesn't retrigger from further healing that round).",
            "If you expend two uses of mythic power, you can extend non-mythic sanctuary's benefit to a number of additional creatures within reach equal to half your tier.",
            2,
        ),
        MythicSpellDef(
            "scorching_ray",
            "Each ray's damage increases to 6d6 fire. The first ray bypasses fire resistance and immunity.",
        ),
        MythicSpellDef(
            "searing_light",
            "Damage increases to 1d6 per caster level (maximum 10d6). Damage to undead increases to 1d8 per caster level (maximum 10d8, or 2d6 per caster level/20d6 maximum if vulnerable to bright light); damage to constructs increases to 1d8 per 2 caster levels (maximum 5d8). Light-sensitive creatures take their weakness's penalty for 1 round after being struck.",
        ),
        MythicSpellDef(
            "sending",
            "You can contact a number of additional creatures equal to your tier, all receiving the same message and able to reply only to you.",
            "If you expend two uses of mythic power, you can send to unfamiliar creatures described in general/specific terms or restrictions (using the same recipient count); if more creatures match than you can reach, the closest ones receive it.",
            3,
        ),
        MythicSpellDef(
            "shatter",
            "Add your tier to your caster level for the maximum object weight affected. Against a crystalline creature, damage increases to 1d8 sonic per caster level (maximum 10d8); you can target a single magical object as if crystalline. Destroying an object or damaging a crystalline creature scatters shards that act as caltrops.",
        ),
        MythicSpellDef(
            "shield_of_faith",
            "Add half your tier to the spell's deflection bonus.",
        ),
        MythicSpellDef(
            "shield_other",
            "Range increases to long (400 ft. + 40 ft./caster level). Subtract your tier from damage transmitted to you through the link (minimum 1 hp). When you use surge to modify a save against an effect also affecting your linked ally, the ally applies your surge die result too (using whichever of your/its own surge result is higher if it also surges).",
        ),
        MythicSpellDef(
            "shocking_grasp",
            "Damage increases to 1d8 electricity per caster level (maximum 5d8). Against a metal-armored or metal target, you can attempt a free grapple maneuver (or against a metal weapon, a free disarm), neither provoking attacks of opportunity.",
            "If you expend two uses of mythic power and the free grapple/disarm succeeds, the target is staggered until your next turn (an electricity effect).",
        ),
        MythicSpellDef(
            "shout",
            "Deafened duration increases to 4d6 rounds and damage to 5d8 sonic. Damage to crystalline creatures/exposed brittle objects increases to 1d8 sonic per caster level (maximum 15d8); crystalline creatures also take 4 sonic damage on your turn for a number of rounds equal to your tier.",
        ),
        MythicSpellDef(
            "silence",
            "Also cuts off telepathy within the area. You can choose immunity for yourself and up to one creature per tier at casting; immune creatures are still subject to sonic effects normally.",
        ),
        MythicSpellDef(
            "silent_image",
            "Duration increases to concentration + 1 round per caster level, and the figment can be as large as 8 + 1 per caster level 10-foot cubes.",
            "If you expend two uses of mythic power, duration becomes concentration + 1 minute per caster level and the figment can be a 50-foot emanation (though it can't move).",
            6,
        ),
        MythicSpellDef(
            "sleep",
            "Affects up to 8 HD of creatures, and you choose the order affected. Effects that would auto-wake a sleeper instead grant a new Will save to wake.",
            "If you expend three uses of mythic power, you can target all living creatures with 8 HD or fewer within a 1-mile radius (excluding up to your tier of them); those that fail sleep for a number of days equal to your tier.",
            8,
        ),
        MythicSpellDef(
            "slow",
            "The attack/Reflex/AC penalty increases to -2, and affected creatures move at 1/4 speed. One selected affected creature is denied its Dexterity bonus to AC.",
        ),
        MythicSpellDef(
            "solid_fog",
            "The melee attack/damage penalty increases to -4, and the cloud's radius and height increase to 50 feet.",
            "The augmented version has the same additional benefits as augmented mythic fog cloud.",
        ),
        MythicSpellDef(
            "spider_climb",
            "The target gains a climb speed equal to its base land speed or 30 feet (whichever is higher), can run while climbing, and needs only one free hand. It moves freely across webs/adhesives of 2nd level or less (including tanglefoot bags) as if under freedom of movement.",
        ),
        MythicSpellDef(
            "spike_stones",
            "Damage increases to 2d6 piercing plus 1 bleed. Add your tier to the DC to detect the magical trap.",
        ),
        MythicSpellDef(
            "spiritual_weapon",
            "The weapon gains one weapon special ability of your choice (flaming, frost, keen, merciful, shock, or thundering). You can redirect it to a new target as a swift action instead of a move action.",
        ),
        MythicSpellDef(
            "stinking_cloud",
            "Creatures that succeed at their save are sickened while in the cloud and for 1d4+1 rounds after leaving; those that fail stay sickened for 1 hour after leaving.",
        ),
        MythicSpellDef(
            "stone_shape",
            "Duration changes to 1 round/level (plus instantaneous shaping). Each round after casting, you can spend a standard action to shape 5 more cubic feet of touched stone; shaped stone doesn't revert when the spell ends.",
        ),
        MythicSpellDef(
            "stoneskin",
            "The target gains a +4 bonus on saves against disease, poison, and stun effects. There's a 50% chance any critical hit or sneak attack against it is treated as a normal hit, as if wearing medium fortification armor.",
        ),
        MythicSpellDef(
            "storm_of_vengeance",
            "Acid damage increases to 1d8; lightning damage increases to 10d8. You can call a lightning bolt on rounds 2 and 4 as well (same as round 3), and can strike the same target more than once per casting (but not more than once per round).",
            "If you expend three uses of mythic power, the storm's radius increases to 1,000 feet, structures take 1d10 damage per round (bypassing hardness), and you can call one extra bolt in rounds 2/4 and three extra in round 3.",
            7,
        ),
        MythicSpellDef(
            "suggestion",
            "Loses the language-dependent descriptor, and can target one or more living creatures within a 10-foot-radius burst.",
        ),
        MythicSpellDef(
            "summon_swarm",
            "The swarm gains the advanced simple template. A rat or spider swarm leaves a filth/ichor trail acting as grease for 1 round after passing, and exposes creatures moving through it to the swarm's disease/poison (with prone creatures at -4 on the save); a bat swarm leaves a similar 2-round trail without disease/poison.",
        ),
        MythicSpellDef(
            "sunbeam",
            "You call one beam per 2 caster levels (instead of 3). Damage increases to 4d8; damage to undead/fungi/mold/oozes/slimes increases to 1d8 per caster level (maximum 20d8). A creature that saves successfully is still dazzled for 1 minute.",
            "If you expend three uses of mythic power, the first beam persists for 1 round per 2 caster levels dealing maximum damage on the round cast; creatures in it can only save against the blindness, not the damage.",
            9,
        ),
        MythicSpellDef(
            "telekinesis",
            "Duration changes to 1 round per level. You can spend a move action to use the sustained-force or combat-maneuver effects.",
        ),
        MythicSpellDef(
            "time_stop",
            "You can select a number of creatures up to half your tier within close range to also act during the stopped time for the same duration you do, and you can all interact with each other normally while time is stopped for everyone else.",
            "If you expend three uses of mythic power, apparent duration increases to 1 hour per level; you and affected creatures gain no benefit from rest or sleep during this time.",
            10,
        ),
        MythicSpellDef(
            "transformation",
            "You can still cast spells and use spell trigger/completion items, but only of a level equal to or less than your tier. You gain temporary hit points equal to your caster level.",
        ),
        MythicSpellDef(
            "true_strike",
            "The affected attack bypasses all damage reduction.",
            "If you expend two uses of mythic power, you gain a +10 insight bonus on your second attack that round and +5 on your third (which can occur on your turn or another's, such as an attack of opportunity).",
            2,
        ),
        MythicSpellDef(
            "unholy_blight",
            "Damage to good outsiders increases to 1d10 per caster level (maximum 10d10); damage to other good creatures increases to 1d12 per 2 caster levels (maximum 5d12). Sickened duration increases to 2d4 rounds (a successful save instead slows the creature for 1 round).",
        ),
        MythicSpellDef(
            "vampiric_touch",
            "Damage increases to 1d8 per 2 caster levels (maximum 10d8). The delivering touch attack threatens a critical on 19-20 (doesn't stack with other threat-range increases). If the damage kills the target, you gain fast healing 5 for a number of rounds equal to its Hit Dice.",
        ),
        MythicSpellDef(
            "wall_of_fire",
            "Damage increases to 2d6 fire within 10 feet, 1d6 fire between 10-20 feet, and 2d8 + 1 per caster level (maximum +20) to anything passing through. Anyone passing through or within 5 feet when created must save or catch fire (using the spell's DC to extinguish).",
            "If you expend two uses of mythic power, you can move the wall 5 feet in any direction as a move action; moving it into a fireproof barrier destroys the overlapping section.",
            5,
        ),
        MythicSpellDef(
            "wall_of_force",
            "Hardness increases to 40, hit points to 30 per caster level. A non-mythic disintegrate or rod of cancellation only negates a 10-foot-square section for 1 round before it reforms. One side (your choice) repels creatures within 5 feet as repulsion (using the DC wall of force would have if it allowed a save).",
        ),
        MythicSpellDef(
            "wall_of_ice",
            "Hit points increase to 5 per inch of thickness. Add your tier to the Strength check DC to break through. Damage to those stepping through increases to 1d8 cold + 1 per caster level, and they must succeed at a Fortitude save or be staggered for 1d4 rounds.",
            "If you expend two uses of mythic power, the wall grows protruding icicles: touching, striking, or breaking through deals 1d6 cold, 1d6 piercing, and 1 bleed damage.",
            5,
        ),
        MythicSpellDef(
            "wall_of_iron",
            "The wall is 1 inch thick per 2 caster levels. An unattached wall has a 75% chance to fall in your chosen direction (-5 DC to push that way, +5 to push the other way).",
            "If you expend two uses of mythic power, one side gains a magnetic charge (lasting 1 hour per tier) that attempts a combat maneuver check (CMB = caster level + tier) each round to pull metal-carrying creatures within 10 feet 5 feet closer (+5 CMB if already within 5 feet); a successful pull from within 5 feet grapples the creature against the wall, escapable by dropping the metal or a Strength check (DC 10 + the wall's CMB).",
            7,
        ),
        MythicSpellDef(
            "wall_of_stone",
            "The wall is 1 inch thick per 2 caster levels, and hardness increases to 12.",
            "If you expend two uses of mythic power, the wall becomes impassable to ethereal travel, passwall, and phase door, and immune to non-mythic disintegrate/shatter/sympathetic vibration and other stone-specific effects (earthquake, soften earth and stone, transmute rock to mud).",
            7,
        ),
        MythicSpellDef(
            "wall_of_thorns",
            "Damage increases to 30 minus the creature's AC. Any adjacent creature is automatically grappled, taking 2d6 damage (half bludgeoning, half piercing) at the start of each turn grappled. The wall's CMD for escape purposes is 10 + your caster level + your tier.",
            "If you expend two uses of mythic power, the wall also automatically grapples creatures other than you within 10 feet, dealing 2d6 bleed damage to the grappled and automatically pinning any that don't escape by their next turn.",
            6,
        ),
        MythicSpellDef(
            "web",
            "The webs contain a spider swarm per 10-foot-by-10-foot area; creatures caught in or moving through are attacked by the swarm(s). Destroying the web in an area destroys its swarm; destroying all the web destroys all swarms.",
            "If you expend two uses of mythic power, the webs expand to a 50-foot-radius spread, spanning gaps between anchor points; abilities that grant immunity to non-mythic webs instead grant a +5 bonus on saves/combat maneuvers/Escape Artist checks against this version.",
            5,
        ),
        MythicSpellDef(
            "whirlwind",
            "The cyclone becomes 15 feet wide at the base, 40 feet wide at top, and 40 feet tall; its Large-or-smaller effect extends to Huge creatures (damage increases to 3d8), and its Medium-or-smaller effect extends to Large creatures (per-turn damage increases to 2d6).",
            "If you expend three uses of mythic power, the cyclone grows to 50/150/150 feet; all sizes touched take 8d8 damage (Reflex negates), trapped creatures take 6d6 per round, unattended objects under 30 feet are swept up, and it creates severe wind within 20 feet and strong wind within 40.",
            8,
        ),
        MythicSpellDef(
            "wish",
            "When duplicating another spell, you can duplicate a mythic spell you know/have prepared, or expend a second use of mythic power to duplicate the mythic version of a spell you don't. You can also, by expending additional uses of mythic power: remove additional afflictions when curing injuries; negate the target's permanent negative level when reviving the dead; or alter fate by casting as an immediate action before a d20 roll to choose its result.",
            "If you expend two uses of mythic power, you can cast a silent, stilled mythic wish even while helpless (but not unconscious).",
        ),
        MythicSpellDef(
            "word_of_chaos",
            "When determining the spell's effect on non-mythic creatures, add your tier to your caster level. Nonchaotic creatures that fail their saves also take a -4 penalty on attack rolls and saves, and their spell resistance decreases by 5, for as long as the other effects last.",
        ),
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.MythicSpellDef

/**
 * Mythic Adventures Chapter 3, "Mythic Spell Descriptions" (p. 84-112). A mythic spell isn't a
 * new spell known - casting one of these existing spells while expending a use of mythic power
 * (via the mythic spellcasting universal path ability or the Mythic Spell Lore feat) upgrades it
 * per the effect described here. Covers the Core Rulebook spells this book gives a mythic version
 * to, alphabetically through "Dominate Person"; the rest of the alphabet is in [MythicSpells2],
 * and the book's "New Spells" section is in [MythicNewSpells]. Many mythic versions in the book
 * target Advanced Player's Guide/Ultimate Combat/Ultimate Magic/Advanced Race Guide spells
 * Grimlore hasn't ingested yet (e.g. Ablative Barrier, Blistering Invective, Burrow) and are
 * deliberately left out rather than creating unreachable orphaned data - same discipline as
 * FavoredClassOptions.
 */
object MythicSpells {
    val all = listOf(
        MythicSpellDef(
            "animate_dead",
            "Add your tier to your caster level when determining how many Hit Dice of undead you can animate with a single casting (this doesn't increase the total HD you can control). By expending a second use of mythic power, you can ignore the material component cost.",
            "If you expend two uses of mythic power, any skeletons or zombies you create gain either the agile or savage mythic template for a number of days equal to your tier. Alternatively, if you're 8th tier and expend 10 uses of mythic power, any skeletons you create permanently gain the mythic skeleton template.",
            6,
        ),
        MythicSpellDef(
            "animate_objects",
            "Animated objects you create get the maximum number of hit points per level, gain a +4 bonus to Strength, and have 1-1/2 times the normal number of construction points.",
        ),
        MythicSpellDef(
            "antimagic_field",
            "Select a number of spell schools equal to half your tier. Spells and effects of the chosen schools are unaffected by the antimagic field.",
        ),
        MythicSpellDef(
            "baleful_polymorph",
            "The saving throw changes to Fortitude (partial) and Will (partial); a failed Fortitude save automatically fails the Will save too, and a shapechanger that fails can't shift out of its new form. A creature that succeeds at the Fortitude save is still partially transformed, taking on cosmetic features and shrinking one size category closer to the animal's size for 1 minute per level.",
            "If you expend four uses of mythic power, the spell also affects all other creatures with 8 HD or fewer in a 1-mile radius, transforming them into Small or smaller local animals. You can exempt a number of creatures up to your tier.",
            9,
        ),
        MythicSpellDef(
            "bane",
            "The -1 penalty applies to attack rolls, weapon damage rolls, and all saving throws. Each affected creature must roll its next attack roll or saving throw twice and take the lower result.",
        ),
        MythicSpellDef(
            "barkskin",
            "The target also gains DR/magic equal to double the enhancement bonus the spell grants to natural armor.",
            "If you expend two uses of mythic power, the spell grants DR/epic instead of DR/magic.",
            6,
        ),
        MythicSpellDef(
            "black_tentacles",
            "Add your tier to the tentacles' base attack bonus. The tentacles deal an additional 2d6 acid damage on a successful grapple.",
            "If you expend two uses of mythic power, the spell creates twice as many tentacles in the same area (each creature is attacked twice per round). The tentacles can grapple creatures normally immune to grappling from a non-mythic source, though at a -5 penalty on the combat maneuver check.",
            6,
        ),
        MythicSpellDef(
            "blade_barrier",
            "You may cast this spell as an immediate action. The barrier's damage increases to 1d8 per caster level (maximum 20d8).",
            "If you expend two uses of mythic power, you can spend a move action to move the barrier up to 10 feet in any direction (keeping the same shape and orientation); a creature in its new path can save to avoid it as if newly created there.",
            3,
        ),
        MythicSpellDef(
            "blasphemy",
            "When determining the spell's effect on non-mythic creatures, add your tier to your caster level. Nonevil creatures that fail their save take a -4 penalty on attack rolls and saves, and their spell resistance decreases by 5, for as long as the spell's other effects last.",
        ),
        MythicSpellDef(
            "bless",
            "The +1 morale bonus applies to attack rolls, weapon damage rolls, and all saving throws. Once during the spell's duration, an affected creature can roll an attack roll or saving throw twice and take the higher result (must decide before the first roll).",
        ),
        MythicSpellDef(
            "blindness_deafness",
            "You can cause the target to be both blinded and deafened simultaneously, attempting a separate saving throw against each effect.",
        ),
        MythicSpellDef(
            "blink",
            "You may spend a move action to remain corporeal or incorporeal until the end of your turn (resuming the normal blinking pattern afterward).",
            "If you expend two uses of mythic power, you can spend either a swift or move action for this effect instead.",
            3,
        ),
        MythicSpellDef(
            "break_enchantment",
            "Against non-mythic effects, the spell automatically succeeds without a caster level check. Against mythic effects, add your tier to the caster level check. The maximum spell level this can remove is 5 + half your tier.",
            "If you expend two uses of mythic power, you can apply a removed enchantment, transmutation, or curse back onto the creature that originally cast it (if a valid target on your plane), who gets a save at the effect's original DC.",
            7,
        ),
        MythicSpellDef(
            "breath_of_life",
            "The spell heals 5d12 damage + 1 per caster level (maximum +25), and can revive a creature dead of hit point damage within the past 2 rounds. If slain by a death effect that allowed a save, the creature gets another save against that effect; success revives it at -10 hp plus the amount healed.",
            "If you expend two uses of mythic power, you can target up to one creature per caster level within 30 feet, or alternatively target one creature dead for up to your caster level in rounds.",
            9,
        ),
        MythicSpellDef(
            "burning_hands",
            "The range increases to 20 feet, and the damage increases to 1d6 fire per caster level (maximum 5d6).",
        ),
        MythicSpellDef(
            "call_lightning",
            "Each bolt's damage increases to 3d10 (5d10 outdoors in stormy weather), half electricity and half sonic. Creatures that succeed at their save are dazzled and deafened for 1 round; those that fail are dazzled and deafened for 1 minute.",
        ),
        MythicSpellDef(
            "chain_lightning",
            "The spell deals 1d10 damage per caster level (maximum 20d10), the save DC isn't reduced for secondary targets, and secondary targets need only be within 30 feet of any other target (not necessarily the primary one).",
        ),
        MythicSpellDef(
            "changestaff",
            "The treant-like creature created is a mythic creature and gains DR 10/epic and slashing instead of DR 10/slashing.",
            "If you expend two uses of mythic power, the creature gains the savage mythic template.",
            7,
        ),
        MythicSpellDef(
            "chaos_hammer",
            "Damage to lawful outsiders increases to 1d10 per caster level (maximum 10d10); damage to other lawful creatures increases to 1d12 per 2 caster levels (maximum 5d12). The slow duration increases to 2d6 rounds, and lawful creatures that succeed at their save are still slowed for 1 round.",
        ),
        MythicSpellDef(
            "chill_metal",
            "Damage increases to 1d8 cold on rounds 2 and 6, and 2d8 cold on rounds 3-5. Each round a creature takes cold damage, it also takes 1 point of Dexterity damage (Fortitude negates).",
        ),
        MythicSpellDef(
            "circle_of_death",
            "The Hit Dice worth of creatures killed increases to 1d6 per caster level (maximum 20d6), and you add your tier to the maximum HD of an affected creature.",
            "If you expend two uses of mythic power, creatures that succeed at their save still take 1d6 damage per tier.",
            6,
        ),
        MythicSpellDef(
            "cloudkill",
            "As a move action, you can move the cloud 10 feet in any direction. Add your tier to the spell's level and Hit Dice categories for determining its effect on creatures.",
            "If you expend two uses of mythic power, the spell bypasses the poison immunity of living creatures.",
            6,
        ),
        MythicSpellDef(
            "color_spray",
            "The range increases to 30 feet. Add half your tier to the spell's Hit Dice categories for determining effects, and creatures that succeed at their saves are dazzled for 1 minute.",
        ),
        MythicSpellDef(
            "command",
            "You can target up to one creature per level, all receiving the same command. Creatures that succeed at their save are staggered for 1 round (a mind-affecting effect).",
        ),
        MythicSpellDef(
            "cone_of_cold",
            "The damage increases to 1d10 cold per caster level (maximum 15d10). A creature that fails its save is partially encased in ice, halving its speed until the ice is destroyed (a Strength or dispel check against the spell's DC, or bludgeoning/fire damage equal to 1 per caster level); creatures with the cold or incorporeal subtype, or immunity to grappling, are immune to this part.",
            "You can expend two uses of mythic power to transform the cold into a barrage of hailstones/icicles/shards - half the damage becomes your choice of bludgeoning, piercing, or slashing, the rest stays cold.",
        ),
        MythicSpellDef(
            "confusion",
            "Roll on the mythic confusion table instead of the normal one at the start of each subject's turn (01-25: acts normally at -2 on attacks/checks; 26-50: babbles, -4 AC; 51-75: attacks self for 2d8 + Str mod; 76-100: attacks nearest ally, familiars counting as allies).",
            "If you expend two uses of mythic power, force one affected creature per round to roll on the table twice and take the higher (worse) result.",
        ),
        MythicSpellDef(
            "consecrate",
            "Select one alignment component you have (chaotic, good, or lawful). The spell's penalty on attack rolls, damage rolls, and saves also affects outsiders with the opposite alignment subtype, as if they were undead.",
        ),
        MythicSpellDef(
            "contagion",
            "The affected target is highly contagious: any creature it touches, or that touches it with natural weapons/unarmed strikes, must save (at DC -4 from the spell's normal DC) or contract the disease. The target can't spread it back to you.",
            "If you expend five uses of mythic power, the spell targets every living creature within a 1-mile radius (you may exempt one creature per caster level in your line of sight).",
            7,
        ),
        MythicSpellDef(
            "contingency",
            "You can cast this on yourself or another willing creature as if it had a range of touch (a companion spell placed on another creature must be one you cast, not theirs). A target can have only one contingency active unless it also knows mythic contingency. You can have 1 + half your tier companion spells on yourself.",
            "If you expend two uses of mythic power, the casting time becomes 1 full round plus the companion spell's casting time, but the duration drops to 1 hour per level or until discharged.",
            5,
        ),
        MythicSpellDef(
            "control_weather",
            "The casting time changes to 1 standard action and the duration doubles; weather changes after 11 minus your tier rounds.",
            "If you expend two uses of mythic power, you can create weather of any type regardless of season, and it changes after just 1 round.",
            6,
        ),
        MythicSpellDef(
            "cure_critical_wounds",
            "Damage cured increases to 8d8 + 2 per caster level (maximum +40), and cures up to 4 points of the target's choice of ability damage on a living creature.",
        ),
        MythicSpellDef(
            "cure_light_wounds",
            "Damage cured increases to 2d8 + 2 per caster level (maximum +10), and cures up to 1 point of the target's choice of ability damage on a living creature.",
        ),
        MythicSpellDef(
            "cure_moderate_wounds",
            "Damage cured increases to 4d8 + 2 per caster level (maximum +20), and cures up to 2 points of the target's choice of ability damage on a living creature.",
        ),
        MythicSpellDef(
            "cure_serious_wounds",
            "Damage cured increases to 6d8 + 2 per caster level (maximum +30), and cures up to 3 points of the target's choice of ability damage on a living creature.",
        ),
        MythicSpellDef(
            "darkness",
            "Illumination in the area drops to darkness regardless of existing conditions, and non-mythic spells/effects can't raise the light level there. Creatures with darkvision see as well as a human does in dim light within it. Creatures in the area take a -2 penalty on fear saves.",
        ),
        MythicSpellDef(
            "daylight",
            "Illumination in the additional 60-foot radius rises to at least normal light regardless of existing conditions. Creatures normally penalized by bright light take double those penalties here; all other creatures gain a +2 circumstance bonus on Perception checks and fear saves while in the area.",
        ),
        MythicSpellDef(
            "death_knell",
            "Range increases to close (25 ft. + 5 ft./2 caster levels). Temporary hp gained increases to 2d8, the Strength enhancement bonus to +4, and you also gain a +4 enhancement bonus to Dexterity.",
            "If you expend two uses of mythic power, the casting time drops to 1 immediate action, and you may target a creature you killed on your last turn as though still alive, with no save allowed.",
            3,
        ),
        MythicSpellDef(
            "deep_slumber",
            "Works like mythic sleep but affects up to 20 HD of creatures. Alternatively, target one creature instead of an area, increasing the duration to 1 hour per level.",
            "If you expend two uses of mythic power, affected creatures can be woken only by mythic effects. At 5th tier, expending three uses instead extends the duration to 10 years per tier; expending four uses grants both effects. Creatures sleeping for years age and breathe normally but don't need to eat or drink.",
            5,
        ),
        MythicSpellDef(
            "desecrate",
            "Select one alignment component you have (chaotic, evil, or lawful). Outsiders with the opposite alignment subtype take a -1 penalty on attack rolls, damage rolls, and saves in the area.",
        ),
        MythicSpellDef(
            "detect_scrying",
            "You automatically get a visual image of the creature scrying you, and (if it's using a non-mythic means) an accurate sense of its direction and distance. You automatically succeed at caster level checks to overcome nondetection or similar effects (other than mind blank) blocking detection.",
            "If you learn the scrying creature's direction and distance, you can cast a mind-affecting spell through the sensor at it as an immediate action (expending mythic power uses equal to that spell's level). If you expend two uses of mythic power, even mind blank fails to stop your detection, and teleporting to the creature within 1 minute arrives on target with no error, bypassing non-mythic anti-teleport effects (or you can compel it to teleport to you, Will DC 10 + double your tier).",
            6,
        ),
        MythicSpellDef(
            "dictum",
            "When determining the spell's effect on non-mythic creatures, add your tier to your caster level. Nonlawful creatures that fail their save also take a -4 penalty on attack rolls and saves, and their spell resistance decreases by 5, for as long as the spell's other effects last.",
        ),
        MythicSpellDef(
            "dimension_door",
            "Duration changes to 1 round per 2 caster levels, creating a temporary invisible one-way portal in your square; you pass through immediately and can't bring other creatures. When casting, you can designate a number of creatures up to your caster level who can also see and use the portal (though a creature that does so can't act again until its next turn).",
        ),
        MythicSpellDef(
            "dimensional_lock",
            "The spell doesn't interfere with your own extradimensional travel spells and effects.",
            "If you expend two uses of mythic power, designate a location you're very familiar with on the same plane; any creature trying to teleport into the spell's area from outside is redirected there instead (a Spellcraft check against your caster level lets it notice the redirection, though not the destination, and abort the spell instead of teleporting).",
            4,
        ),
        MythicSpellDef(
            "disintegrate",
            "Damage increases to 3d6 per caster level (maximum 60d6) plus 1d4 Constitution damage. A creature that succeeds at its save instead takes 5d8 damage plus 1 Constitution damage. A creature reduced to 0 Constitution is entirely disintegrated.",
            "If you expend two uses of mythic power, you fire two rays. Alternatively, fire only one ray, but a non-mythic creature that fails its save against it is automatically disintegrated regardless of current hp.",
            7,
        ),
        MythicSpellDef(
            "dispel_magic",
            "As a targeted dispel, this can end two spells affecting the target instead of one; if at least one is dispelled, you heal 1d4 per spell level dispelled (only the highest-level spell counts if you dispel two). Used to counterspell, roll your dispel check twice and take the higher result.",
        ),
        MythicSpellDef(
            "divine_favor",
            "You also gain the luck bonus on saving throws and skill checks. Alternatively, you can cast this on another willing creature instead, changing the range to touch.",
        ),
    )
}

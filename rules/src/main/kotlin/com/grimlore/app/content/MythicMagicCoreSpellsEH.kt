package com.grimlore.app.content

import com.grimlore.app.model.MythicSpellDef

/** Mythic Magic: Core Spells the E-H section of its "Mythic Spells (A-Z)" chapter. See
 * MythicMagicCoreSpellsAB.kt for the file-level discipline note. */
object MythicMagicCoreSpellsEH {
    private const val SHAPE_FAMILY_BASE =
    "Each mythic form-changing spell in its family is learned separately (requiring the matching non-mythic spell first, though not lower-level versions). Ability score bonuses increase by 2 and penalties decrease by 2 (min 0); natural armor bonus increases by 1 (min +1). May instead target one touched creature at touch range. The subject can revert to its own form then shift back into the same assumed form without ending the spell (duration still elapses). A mythic subject can spend one use of its own mythic power as a full-round action to shift into a different allowed form."
    private const val SHAPE_FAMILY_AUGMENTED =
    "If you expend two uses of mythic power, ability score bonuses increase by 4 instead of 2, and you can target a number of touched creatures equal to your tier."

    val all = listOf(
        MythicSpellDef(
            "eagles_splendor",
            "The target gains a Charisma-check bonus equal to half your tier, and once during the duration may take on a Charisma or Charisma-based skill check (treated as trained).",
            "If you expend two uses of mythic power, the enhancement bonus to Charisma increases to +6 instead of +4.",
            6,
        ),
        MythicSpellDef(
            "eagles_splendor_mass",
            "As mythic eagle's splendor, but affecting one creature per level within range, not necessarily within 30 feet of each other.",
        ),
        MythicSpellDef(
            "elemental_body_iii",
            "$SHAPE_FAMILY_BASE The subject can also speak and understand its assumed elemental type's language.",
            SHAPE_FAMILY_AUGMENTED,
            4,
        ),
        MythicSpellDef(
            "elemental_body_iv",
            "$SHAPE_FAMILY_BASE The subject can also speak and understand its assumed elemental type's language.",
            SHAPE_FAMILY_AUGMENTED,
            4,
        ),
        MythicSpellDef(
            "elemental_swarm",
            "Summoned elementals count as mythic creatures with one use of mythic power and the surge ability (add 1d6 to a single die roll); no other mythic abilities.",
            "If you expend two uses of mythic power, the elementals gain the agile, invincible, or savage mythic simple template.",
            6,
        ),
        MythicSpellDef(
            "energy_drain",
            "Negative levels inflicted increase to 2d6; the target is sickened for a number of days equal to your tier. A struck undead gains 2d6x5 temporary hit points and +2 profane on attack/damage/saves for 1 hour.",
        ),
        MythicSpellDef(
            "enlarge_person_mass",
            "Functions as mythic enlarge person, but targets any creatures within range, not necessarily within 30 feet of each other.",
        ),
        MythicSpellDef(
            "enthrall",
            "Cast a prepared companion mind-affecting spell (level up to half your tier) as part of your speech/performance; it affects only creatures that failed their save against enthrall, taking effect when enthrall ends (duration expiry, dispel, disruption, or abandonment).",
            "If you expend two uses of mythic power per level of the companion spell, it affects every creature that failed against enthrall, even if it normally targets only one creature.",
            6,
        ),
        MythicSpellDef(
            "erase",
            "Erase non-mythic illusory script or a symbol by touch (not their mythic versions). Erase a mythic or non-mythic arcane mark/explosive runes/glyph of warding/sepia snake sigil anywhere in range, adding your tier to the caster level check.",
            "If you expend two uses of mythic power, use it as an immediate action when a creature in range attempts to read a spell from a scroll.",
        ),
        MythicSpellDef(
            "ethereal_jaunt",
            "Shift into the Material Plane as mythic blink; at 3rd tier+, spend two uses of mythic power for blink's augmented effect. While fully ethereal, gain energy resistance equal to twice your tier against force effects.",
        ),
        MythicSpellDef(
            "etherealness",
            "Affected creatures can shift into the Material Plane as mythic blink; 3rd-tier-or-higher mythic creatures can spend two uses of mythic power for blink's augmented effect. While fully ethereal, they gain energy resistance equal to twice your tier against force effects.",
        ),
        MythicSpellDef(
            "explosive_runes",
            "Damage increases to 6d10 force; a creature failing its save (or getting none) is pushed 5 feet per tier directly away, landing prone. A creature blasted into another object/creature deals/takes 5d6 bludgeoning (reduced 1d6 per 10 feet of movement) to both. Add your tier to the find/disarm and dispel DCs.",
        ),
        MythicSpellDef(
            "eyebite",
            "Functions as a gaze attack affecting all creatures within 5 feet plus 5 feet per 2 tiers; exclude a number of creatures equal to your tier from the gaze.",
        ),
        MythicSpellDef(
            "fabricate",
            "Volume convertible increases to 100 cubic ft./level (10 cubic ft./level of mineral matter); casting takes 1 round per 100 cubic feet. Add your tier to Craft checks for item quality. Repair a damaged object/construct instead, healing 10/caster level (max 150) in 1 round regardless of size.",
            "If you expend two uses of mythic power, instantly increase an existing item's hardness by half your tier and hit points by your tier, up to double the normal values for its size/material.",
        ),
        MythicSpellDef(
            "false_vision",
            "Duration increases to 1 day/level. A scrying creature sees a self-playing programmed image for your caster level plus tier in rounds, instead of a major image.",
        ),
        MythicSpellDef(
            "fear",
            "Choose which creatures in the area are affected. Non-mythic fear-immune creatures can be affected too (+2 circumstance on their save). The terror lingers: affected creatures must save again the next time they sleep or suffer a nightmare (as the spell).",
        ),
        MythicSpellDef(
            "feeblemind",
            "Save becomes Will partial: a successful save still confuses and shakes for 1 round, then shaken for half your tier in rounds.",
        ),
        MythicSpellDef(
            "find_the_path",
            "The target gains immunity to maze and similar direction-scrambling effects, plus half your tier on saves against illusions hiding the route. Overcome non-mythic divination protection on the destination with a caster level check (DC 11 + the protection's caster level, +your tier if it already allows one).",
        ),
        MythicSpellDef(
            "find_traps",
            "The target gains an additional Perception bonus equal to half your tier for finding traps. A trap sense bonus increases by 1, and its save bonus applies to all saves, not just Reflex.",
        ),
        MythicSpellDef(
            "fire_trap",
            "Damage increases to 2d4 fire +2/caster level (max +40); add your tier to the find/disarm and dispel DCs. It can trigger a number of times equal to your tier before being spent, and re-triggers each round the condition persists.",
        ),
        MythicSpellDef(
            "flame_arrow",
            "Struck creatures catch fire (Reflex negates). A critical hit deals 3d6 fire instead of 1d6, bypassing fire resistance/immunity.",
        ),
        MythicSpellDef(
            "flaming_sphere",
            "Damage increases to 3d10 fire, and the save changes from Reflex negates to Reflex half.",
            "If you expend two uses of mythic power, it doesn't stop on entering a creature's square but affects all creatures in its line of movement (save DC drops by 2 per creature after the first; each creature affected only once per round).",
            3,
        ),
        MythicSpellDef(
            "flare",
            "A failed save blinds for 1 round and dazzles for 1 minute per tier; even a successful save still dazzles for 1 round.",
        ),
        MythicSpellDef(
            "forbiddance",
            "Damage increases to 12d10 or 6d10. An extraplanar creature entering by any planar-travel/teleport/summon/call effect takes the damage and is banished home on a failed Will save.",
        ),
        MythicSpellDef(
            "forcecage",
            "The cage's hardness is 40 with 30 hp/caster level. A non-mythic disintegrate or rod of cancellation only suppresses it for 1 round before it repairs. The barred-cage version grants improved cover (+8 AC, +4 Reflex, improved evasion against effects from outside).",
            "If you expend two uses of mythic power, an unwilling trapped creature is entangled by force shackles as long as it remains inside.",
        ),
        MythicSpellDef(
            "forceful_hand",
            "Add your tier as a deflection bonus to its AC, CMB, CMD, and the dispel DC. It can perform both bull rush and drag maneuvers. It takes damage from disintegrate but isn't automatically destroyed.",
            "If you expend two uses of mythic power, it can maneuver against two adjacent Medium-or-smaller creatures at once (both affected, using the higher CMD, if it beats both; only one if it beats only one).",
        ),
        MythicSpellDef(
            "foxs_cunning",
            "The target gains an Intelligence-check bonus equal to half your tier, and once during the duration may roll twice on an Intelligence or Intelligence-based skill check (treated as trained), keeping the better.",
            "If you expend two uses of mythic power, the enhancement bonus to Intelligence increases to +6 instead of +4.",
            6,
        ),
        MythicSpellDef(
            "foxs_cunning_mass",
            "As mythic fox's cunning, but affecting one creature per level within range, not necessarily within 30 feet of each other.",
        ),
        MythicSpellDef(
            "freedom",
            "Cast as a standard action, affect a number of creatures equal to your tier; cast as an immediate action, affect a single creature.",
            "If you expend two uses of mythic power, the effect becomes both instantaneous (removing the listed conditions) and grants 1 round/level of immunity to them.",
        ),
        MythicSpellDef(
            "freedom_of_movement",
            "The target ignores difficult terrain's movement penalty entirely and can take 5-foot steps within it.",
        ),
        MythicSpellDef(
            "freezing_sphere",
            "Damage increases to 1d10 cold/level (max 15d10); water-subtype creatures take 1d12/level (max 15d12) and are staggered for 1d8 rounds. Delay firing it up to your tier in minutes. Cast over water, it freezes it to a depth of 1 foot per 2 tiers.",
        ),
        MythicSpellDef(
            "gate",
            "For planar travel: increase its size by 5 feet per tier and the time you can keep it open by your tier in rounds; if you stop concentrating, it stays open your tier in rounds longer (dismissible as a standard action). For calling: add your tier to the HD of non-mythic creatures callable, or call mythic creatures up to 2 HD per caster level (a controlled mythic creature can save each round to break free).",
            "If you expend two uses of mythic power, keep a planar-travel gate open for caster level plus tier in minutes. At 6th tier+, expending three uses instead extends it to caster level plus tier in hours.",
            3,
        ),
        MythicSpellDef(
            "geas_lesser",
            "Increase its HD limit by your tier; affect one or more creatures in a 10-foot burst whose total HD doesn't exceed the limit (lowest-HD/closest-to-center first; leftover HD wasted). The maximum ability penalty for disobeying increases by half your tier. Add your tier to the DC to remove it with non-mythic break enchantment/remove curse.",
        ),
        MythicSpellDef(
            "geas_quest",
            "The maximum ability penalty for disobeying increases by your tier. Removable by a non-mythic limited wish/miracle/wish only if that caster's level meets or exceeds yours; non-mythic remove curse has no effect.",
        ),
        MythicSpellDef(
            "gentle_repose",
            "Target one additional corpse per tier; protected corpses gain hardness equal to your tier.",
            "If you expend two uses of mythic power, cast it on a mindless corporeal undead to permanently preserve its flesh, entangling it in the process (Will negates; a new save each turn's end can break free).",
            3,
        ),
        MythicSpellDef(
            "ghost_sound",
            "Creates eerie sounds affecting all living creatures within a 10-foot burst anywhere in range; a failed save imposes -2 on Perception, concentration, and Will saves against fear.",
        ),
        MythicSpellDef(
            "ghoul_touch",
            "Add your tier to the paralysis duration; the target's stench also nauseates and sickens nearby creatures (Fortitude negates, new save each turn's end one success removes nauseated, a second removes sickened).",
            "If you expend two uses of mythic power, make one attack per round with it, up to half your tier additional attacks after the first.",
            2,
        ),
        MythicSpellDef(
            "giant_form_i",
            "$SHAPE_FAMILY_BASE The subject can also speak and understand Giant.",
            SHAPE_FAMILY_AUGMENTED,
            4,
        ),
        MythicSpellDef(
            "giant_form_ii",
            "$SHAPE_FAMILY_BASE The subject can also speak and understand Giant.",
            SHAPE_FAMILY_AUGMENTED,
            4,
        ),
        MythicSpellDef(
            "glibness",
            "Add your tier to Bluff checks to convince others of truthfulness. Non-mythic lie-detection/truth-compelling effects don't work on you; mythic ones work only if the user beats a caster level check (DC 15 + your caster level).",
        ),
        MythicSpellDef(
            "glitterdust",
            "Can reveal a target hidden by mythic invisibility. Save becomes Will partial (blinding only): a successful save still dazzles with a 20% miss chance against attacked targets (removable by a second successful save, with a third removing dazzled entirely).",
            "If you expend two uses of mythic power, it also acts as dust of appearance within the area.",
            6,
        ),
        MythicSpellDef(
            "globe_of_invulnerability_lesser",
            "Add a third of your tier to the level of non-mythic spells it excludes. It excludes mythic spells of 3rd level or lower.",
        ),
        MythicSpellDef(
            "glyph_of_warding_greater",
            "Add your tier to the find/disarm DC. A blast glyph's damage increases to 1d8/caster level (max 20d8). A spell glyph's max storable spell level increases by half your tier.",
        ),
        MythicSpellDef(
            "good_hope",
            "Affect additional targets equal to your tier, chosen anywhere in range (not necessarily within 30 feet of each other). A target failing a save against a non-mythic fear/emotion effect can reroll it as an immediate action (must keep the second result). Can't be countered/dispelled by non-mythic crushing despair.",
            "If you expend two uses of mythic power, its morale bonus increases by a third of your tier.",
            3,
        ),
        MythicSpellDef(
            "grasping_hand",
            "Add your tier as a deflection bonus to its AC, CMB, CMD, and the dispel DC. It can perform drag/reposition/trip in addition to its normal maneuvers. It takes damage from disintegrate but isn't automatically destroyed.",
            "If you expend two uses of mythic power, it can maneuver against two adjacent Medium-or-smaller creatures at once (both affected, using the higher CMD, if it beats both; only one if it beats only one).",
        ),
        MythicSpellDef(
            "guidance",
            "Its competence bonus increases by half your tier, and its duration increases to a number of minutes equal to your tier (still usable only once).",
        ),
        MythicSpellDef(
            "hallow",
            "Its area increases to a 60-foot radius, warded by a mythic magic circle against evil; the DC to resist positive channeled energy increases by half your tier, and to resist negative energy decreases by half your tier.",
            "If you expend two uses of mythic power per level of the attached companion spell, that companion spell becomes permanent instead of lasting one year.",
            3,
        ),
        MythicSpellDef(
            "hallucinatory_terrain",
            "Duration increases to 1 day/level; add half your tier to the disbelieve DC for non-mythic creatures.",
            "Increase the area to a radius of 1 mile per tier.",
            6,
        ),
        MythicSpellDef(
            "halt_undead",
            "If a held undead's immobilization breaks from damage, it's staggered until the end of its next turn. Immobilize one additional undead per 3 tiers, targetable anywhere in range (not necessarily within 30 feet of each other).",
        ),
        MythicSpellDef(
            "heal_mass",
            "Each target is affected as mythic heal.",
        ),
        MythicSpellDef(
            "heal_mount",
            "Functions as mythic heal, but only on a paladin's divine bonded creature (including archetype/replacement variants).",
        ),
        MythicSpellDef(
            "helping_hand",
            "The h and can search up to 5 plus your tier miles for the designated creature. A creature following it home gains +2 circumstance on Acrobatics/Climb/Fly/Ride/Swim to follow, +2 circumstance on Perception/Survival to notice hazards, and +2 insight AC during surprise rounds.",
        ),
        MythicSpellDef(
            "heroes_feast",
            "Diners gain mythic remove disease and mythic neutralize poison, plus 2d8+1/caster level (max +20) temporary hit points, +1 morale on attack/damage/saves, and 12-hour immunity to non-mythic fear and poison.",
        ),
        MythicSpellDef(
            "heroism_greater",
            "The target gains +6 morale on attack/saves/skills, immunity to fear/emotion/compulsion, and temporary hit points equal to caster level plus twice your tier. Adjacent allies gain fear immunity and +2 morale on attack/saves/skills.",
            "If you expend two uses of mythic power, the target may roll twice and keep the better on a number of attack rolls/saves/skill checks/mythic surges equal to your tier (free action, declared before rolling; unused rolls are wasted at spell's end).",
        ),
        MythicSpellDef(
            "hide_from_animals",
            "Duration increases to 1 hour/level; hidden creatures stay unseen even if touched by an animal. A hidden creature that attacks an animal loses the hiding effect for itself only.",
        ),
        MythicSpellDef(
            "hide_from_undead",
            "Intelligent undead with HD at or under your tier get no save to see through it.",
        ),
        MythicSpellDef(
            "hold_animal",
            "A paralyzed animal that later succeeds its save becomes slowed instead (a second success ends the slow).",
            "If you expend two uses of mythic power, paralyze one additional animal per 3 tiers.",
            3,
        ),
        MythicSpellDef(
            "hold_monster",
            "A paralyzed creature that later succeeds its save becomes slowed instead (a second success ends the slow).",
            "If you expend two uses of mythic power, paralyze one additional target per 3 tiers.",
            3,
        ),
        MythicSpellDef(
            "hold_monster_mass",
            "As mythic hold monster, but targeting any number of creatures anywhere in range, not necessarily within 30 feet of each other.",
        ),
        MythicSpellDef(
            "hold_person",
            "A paralyzed creature that later succeeds its save becomes slowed instead (a second success ends the slow).",
            "If you expend two uses of mythic power, paralyze one additional target per 3 tiers.",
            3,
        ),
        MythicSpellDef(
            "hold_person_mass",
            "As mythic hold person, but targeting any number of humanoids anywhere in range, not necessarily within 30 feet of each other.",
        ),
        MythicSpellDef(
            "holy_aura",
            "Warded creatures gain +6 deflection AC and +6 resistance on saves, plus SR 25 + your tier against evil spells/casters. An evil creature possessing/mentally controlling a warded creature takes 1d6 per 2 caster levels (max 10d6) feedback damage (Will negates). An evil creature that melee-hits a warded creature is both blinded and deafened as mythic blindness/deafness (separate Fortitude saves against each).",
        ),
        MythicSpellDef(
            "holy_sword",
            "Cast on a melee or ranged weapon; the weapon radiates a mythic magic circle against evil, granting SR 20 + your tier within it against evil spells/casters. Stacks with divine bond enhancement on the same weapon; usable on a mount's natural weapon with divine bond (mount).",
        ),
        MythicSpellDef(
            "horrid_wilting",
            "Damage increases to 1d10/level (max 20d10); failed saves also fatigue with dehydration. Water elementals/plant creatures take 1d12/level (max 20d12) and become exhausted on a failed save (half damage and fatigued on success).",
        ),
        MythicSpellDef(
            "hypnotic_pattern",
            "Duration increases by your tier in rounds; affects 2d6 plus caster level plus tier HD of creatures. Affected creatures stay dazzled the whole time they remain in the area, regardless of their save.",
            "If you expend two uses of mythic power, the pattern deals 1d4 Intelligence/Wisdom/Charisma damage (your choice) when a creature's fascination ends (halved on a successful Will save).",
            3,
        ),
        MythicSpellDef(
            "hypnotism",
            "Duration increases by your tier in rounds; affects HD of creatures increased by your tier. Creatures failing their save take a penalty equal to half your tier (min -1) against your other mind-affecting effects. An offensive mind-affecting ability breaks the fascination, but only after it activates.",
            "If you expend two uses of mythic power, implant a second, undetected companion compulsion (spell level under your tier) that delays up to your caster level in hours before triggering (as magic mouth); an extra use of mythic power makes it undetectable to non-mythic effects. Delay extends to a day/caster level at 3rd tier+, a year/caster level at 6th tier+, and indefinitely at 9th tier+. Separately, expending three uses of mythic power (6th tier+) makes the companion compulsion re-trigger up to your tier times instead of once.",
        ),
    )
}

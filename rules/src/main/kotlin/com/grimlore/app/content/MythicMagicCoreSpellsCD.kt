package com.grimlore.app.content

import com.grimlore.app.model.MythicSpellDef

/** Mythic Magic: Core Spells the C-D section of its "Mythic Spells (A-Z)" chapter. See
 * MythicMagicCoreSpellsAB.kt for the file-level discipline note. */
object MythicMagicCoreSpellsCD {
    val all = listOf(
        MythicSpellDef(
            "call_lightning_storm",
            "Each bolt's damage increases to 5d10 (10d8 outdoors in stormy weather), half electricity/half sonic. Failed saves stun and blind for 1 round, then dazzle/deafen for 1 minute; successful saves still dazzle/deafen for half your tier in rounds.",
        ),
        MythicSpellDef(
            "calm_animals",
            "Increase the HD it can calm by your tier; targets need only be within range, not within 30 feet of each other. Wild empathy can be used as part of the same standard action used to cast it, with a bonus equal to your tier.",
        ),
        MythicSpellDef(
            "calm_emotions",
            "It lasts for half your tier in rounds after you stop concentrating (ending immediately if you attack).",
            "If you expend two uses of mythic power, it acts as an area dispel magic against confusion/fear/emotion-descriptor effects and morale bonuses; ending a supernatural effect of these types needs a caster level check (+half your tier) against DC 15 + the creator's HD.",
            3,
        ),
        MythicSpellDef(
            "cats_grace",
            "The target gains a Dexterity-check bonus equal to half its tier, and once during the duration may ignore a prone-causing effect as a free action.",
            "If you expend two uses of mythic power, the enhancement bonus to Dexterity increases to +6 instead of +4.",
            6,
        ),
        MythicSpellDef(
            "cats_grace_mass",
            "As mythic cat's grace, but affecting one creature per level, not necessarily within 30 feet of each other.",
        ),
        MythicSpellDef(
            "cause_fear",
            "Add your tier to its HD limit (e.g. a 3rd-tier character affects up to 8 HD). For creatures of 5 or fewer HD, add half your tier in rounds to the duration.",
        ),
        MythicSpellDef(
            "charm_animal",
            "As mythic charm person, but affecting animals.",
            "If you expend two uses of mythic power, the duration increases to 1 day/level.",
        ),
        MythicSpellDef(
            "charm_monster",
            "As mythic charm person, but without creature-type or size restrictions.",
        ),
        MythicSpellDef(
            "charm_monster_mass",
            "As mythic charm monster, but add twice your tier to the HD of creatures you may charm.",
        ),
        MythicSpellDef(
            "charm_person",
            "Add your tier to Charisma checks to convince the target, and it understands your commands/suggestions as if sharing a language (though you can't otherwise communicate). Add your tier to the Sense Motive DC to notice the charm.",
            "If you expend two uses of mythic power, the duration increases to 1 day/level.",
        ),
        MythicSpellDef(
            "chill_touch",
            "Damage increases to 2d4 plus 1d2 Strength damage on a failed save. Instead of one attack per level, discharge it as a single attack dealing 1d4/level (max 10d4) plus 1d4 Strength damage on a failed save. Touched undead become panicked for 1 minute per caster level.",
        ),
        MythicSpellDef(
            "clairaudience_clairvoyance",
            "Scrying into a naturally darkened area extends your sight by 5 feet per tier (half that in magical darkness from a 3rd-level-or-lower spell). Scry through a non-mythic scrying ward with a caster level check (+your tier) against DC 11 + the ward's caster level.",
        ),
        MythicSpellDef(
            "clenched_fist",
            "Add your tier on the fist's attack/damage, and each attack functions as Awesome Blow. Add your tier as a deflection bonus to its AC, CMB, CMD, and the dispel DC. It takes damage from disintegrate but isn't automatically destroyed by it.",
            "If you expend two uses of mythic power, the fist becomes Huge (Str 37, Dex 8; attack = caster level + tier + Wisdom bonus + 13 Str 2 size, 2d6+13+tier damage; AC 18 -1 Dex +11 natural -2 size plus deflection = tier; CMB = caster level + tier + 15; CMD = caster level + tier + 24). Separately, expending two uses of mythic power (three if also Huge) grants it bonus feats by tier: 3rd Improved Critical, 5th Critical Focus, 7th Staggering Critical, 9th Stunning Critical.",
            3,
        ),
        MythicSpellDef(
            "cloak_of_chaos",
            "Warded creatures gain +6 deflection AC and +6 resistance on saves, plus SR 25 + your tier against lawful spells/casters. A lawful creature possessing/mentally controlling a warded creature takes 1d6 per 2 caster levels (max 10d6) feedback damage (Will negates). A lawful creature that melee-hits a warded creature suffers mythic confusion for 1 round (Will negates).",
        ),
        MythicSpellDef(
            "clone",
            "Using a cubic inch of flesh from a dead doppelganger lets you make a blank clone that can host any Small/Medium humanoid soul willing to inhabit it; it takes on the soul's original body features but gains the shapechanger subtype in addition to its own.",
            "If you expend two uses of mythic power, the clone's growing time is reduced by half your tier in months (0 months means it grows in 24 hours instead).",
            2,
        ),
        MythicSpellDef(
            "command_greater",
            "Creatures that succeed their save (initially or in a later round) become staggered and remain so until they succeed a second save in a later round.",
        ),
        MythicSpellDef(
            "command_plants",
            "Add your tier to Charisma checks to convince the target, and increase the total HD of plant creatures you can control by twice your tier.",
        ),
        MythicSpellDef(
            "command_undead",
            "Duration increases to a week per level. A non-mythic undead automatically obeys non-suicidal/non-obviously-harmful orders. If your mythic rank exceeds an undead's mythic tier/rank, add the difference to Charisma checks to comm and it.",
            "If you expend two uses of mythic power, issue commands telepathically to the undead within one mile (one-way).",
            3,
        ),
        MythicSpellDef(
            "commune",
            "Ask additional yes/no questions equal to your tier, or ask one question for an answer up to caster level plus twice your tier words long.",
            "If you expend two uses of mythic power, cast it without a material component. At 6th tier+, expending three uses of mythic power lets you cast it as a full-round action.",
            3,
        ),
        MythicSpellDef(
            "commune_with_nature",
            "Gain 3 plus your tier pieces of information; its detection range becomes 1 mile (100 ft. underground) times caster level plus tier. Select one revealed location/creature to observe as clairaudience/clairvoyance or scrying for as long as you concentrate, up to your tier in rounds.",
            "If you expend two uses of mythic power, observe multiple revealed creatures/locations, switching between them as a swift action each round (can't re-observe one that already saved successfully).",
        ),
        MythicSpellDef(
            "comprehend_languages",
            "Add half your tier to Linguistics checks; read non-magical writing at one page per round instead of per minute. Expend remaining duration to speak/write in an unknown language, losing 1 minute of duration per word.",
        ),
        MythicSpellDef(
            "confusion_lesser",
            "Affects a single living creature as mythic confusion.",
            "If you expend two uses of mythic power, the duration increases by 1 round per 2 tiers.",
        ),
        MythicSpellDef(
            "contact_other_plane",
            "Ask one extra question per tier, and subtract your tier from the percentile roll for answer truthfulness. Asking only one question skips the save, and Lie/Random Answer results count as Don't Know. Add your tier to the Intelligence check to avoid Int/Cha decrease.",
        ),
        MythicSpellDef(
            "continual_flame",
            "Its normal-light radius increases by 5 feet per 2 tiers, its bright-light radius by 5 feet per tier. It also grants +2 circumstance on Constitution checks/Fortitude saves/Survival checks against cold within its normal-light radius.",
        ),
        MythicSpellDef(
            "control_plants",
            "Add twice your tier to the total HD of plant creatures you can control (need only be within range, not 30 feet of each other). Controlled plants gain a morale bonus equal to half your tier on attack/damage/saves/skill/ability checks.",
        ),
        MythicSpellDef(
            "control_undead",
            "Add twice your tier to the HD of undead you can control; targets need only be within range. Save becomes Will partial: a successful save still shakes the undead for your tier in rounds (even if normally fear-immune); a failed save controls it, and it becomes panicked for your tier in rounds once the spell ends (new save each round to end panic).",
        ),
        MythicSpellDef(
            "control_water",
            "The area increases to 20 ft./level square, 5 ft./level deep; choose to make water churning/rough (Swim penalty = your tier) or placid/smooth (Swim bonus = your tier). Cast on water elementals/water-subtype creatures, it duplicates mythic slow.",
            "If you expend two uses of mythic power, the area increases to 100 ft./level square, 10 ft./level deep (or 10x10 ft./level with 100 ft./level depth). At 6th tier+, expending three uses of mythic power increases it to 1 mile/level square, 100 ft./level deep (or 100x100 ft./level with 1000 ft./level depth).",
            3,
        ),
        MythicSpellDef(
            "control_winds",
            "The Strength/Fly check DC to avoid being checked/blown increases by your tier; ranged attack penalties increase by half your tier.",
            "If you expend two uses of mythic power, non-mythic air-descriptor spells/spell-like abilities (except calling/summoning) fail in the area unless the caster beats a caster level check (DC 11 + your caster level, +your tier if the caster is non-mythic).",
            3,
        ),
        MythicSpellDef(
            "create_food_and_water",
            "The food is highly nourishing: eating/drinking it for 10 minutes removes fatigued and reduces exhausted to fatigued. You can create a sumptuous feast instead of bl and fare (only foods you've personally eaten, nothing harmful; GM may require Profession (cook)/Spellcraft DC 10-30 for rare fare).",
        ),
        MythicSpellDef(
            "create_undead",
            "Create any corporeal, non-extraplanar undead of CR up to caster level -10. Expend two uses of mythic power to apply the advanced or giant simple template (doubling the material cost).",
            "Expend one use of mythic power per point of the undead's adjusted CR (including template adjustments) to apply the agile, invincible, or savage mythic simple template instead (tripling the material cost).",
            3,
        ),
        MythicSpellDef(
            "create_greater_undead",
            "Create any incorporeal or extraplanar undead of CR up to caster level -9. Expend two uses of mythic power to apply the advanced or giant simple template (doubling the material cost).",
            "Expend one use of mythic power per point of the undead's adjusted CR (including template adjustments) to apply the agile, invincible, or savage mythic simple template instead (tripling the material cost).",
            3,
        ),
        MythicSpellDef(
            "create_water",
            "Create one cubic foot (8 gallons) of water per level. Poured as a downpour on a fire-subtype creature, it deals damage equal to your tier (Reflex negates). Can extinguish a Medium-or-smaller nonmagical fire with 50% + 5%/caster level chance.",
        ),
        MythicSpellDef(
            "creeping_doom",
            "The centipede swarms deal 4d10 with their swarm attack. Prone creatures take double damage and a save penalty equal to half your tier against distraction/poison. Swarms gain the savage mythic simple template and can be commanded as a move action.",
            "If you expend two uses of mythic power, creatures damaged become entangled while in the swarm plus half your tier in rounds after, taking 2d10 plus 1 bleed each round entangled (clinging centipedes removable as a full-round action with a Reflex save).",
        ),
        MythicSpellDef(
            "crushing_despair",
            "Choose which creatures in the area are affected; save becomes Will partial (a success still affects them for half your tier in rounds). In combat, affected creatures must save each round or become staggered (consecutive failures become nauseated, then dazed after three+). Can't be countered/dispelled by non-mythic good hope.",
            "If you expend three uses of mythic power, affect every living creature within 1 mile for your tier in days (excluding yourself and up to your tier of others).",
            8,
        ),
        MythicSpellDef(
            "crushing_hand",
            "Add your tier as a deflection bonus to its AC, CMB, CMD, and the dispel DC. It can drag/reposition/trip in addition to its normal maneuvers, dealing damage on any successful maneuver including pinning/moving grapples. It takes damage from disintegrate but isn't automatically destroyed. Expend one use of mythic power as a swift action when it attacks a freedom-of-movement target to attempt a dispel magic caster level check against that effect.",
            "If you expend two uses of mythic power, it gains the smother special attack.",
        ),
        MythicSpellDef(
            "cure_critical_wounds_mass",
            "Healing increases to 8d8+2/caster level (max +80); each target also heals 4 points of ability damage (type chosen per target). An undead target that fails its save is dazzled for your caster level in rounds.",
        ),
        MythicSpellDef(
            "cure_light_wounds_mass",
            "Healing increases to 2d8+2/caster level (max +50); each target also heals 1 point of ability damage (type chosen per target). An undead target that fails its save is dazzled for your caster level in rounds.",
        ),
        MythicSpellDef(
            "cure_moderate_wounds_mass",
            "Healing increases to 4d8+2/caster level (max +60); each target also heals 2 points of ability damage (type chosen per target). An undead target that fails its save is dazzled for your caster level in rounds.",
        ),
        MythicSpellDef(
            "cure_serious_wounds_mass",
            "Healing increases to 6d8+2/caster level (max +70); each target also heals 3 points of ability damage (type chosen per target). An undead target that fails its save is dazzled for your caster level in rounds.",
        ),
        MythicSpellDef(
            "curse_water",
            "The unholy water deals 4d4 to good outsiders and 2d4 to good-deity paladins/clerics. It loses potency (becoming ordinary unholy water) after a number of days equal to your tier.",
        ),
        MythicSpellDef(
            "dancing_lights",
            "Create one additional light per tier, each adding 5 feet to the normal-light radius. Form the lights into letters/numbers as a move action to spell messages. As a swift action, sacrifice one or more lights to flash and dazzle creatures in the area for that many rounds (halved with a Reflex save).",
        ),
        MythicSpellDef(
            "darkvision",
            "Range increases to 120 feet, stacking with existing darkvision. See through 10 feet plus 5 feet per tier of magical darkness.",
            "If you expend two uses of mythic power, the range becomes equal to the target's line of sight.",
            3,
        ),
        MythicSpellDef(
            "daze",
            "Increase its HD limit by half your tier. Affect one or more creatures in a 5-foot burst instead of a single target (lowest-HD creatures affected first; leftover HD wasted).",
        ),
        MythicSpellDef(
            "daze_monster",
            "Increase its HD limit by your tier. Affect one or more creatures in a 10-foot burst instead of a single target (lowest-HD first; leftover HD wasted).",
            "If you expend two uses of mythic power, the duration increases by half your tier in rounds.",
            2,
        ),
        MythicSpellDef(
            "death_ward",
            "The target is immune to non-mythic death effects; against a mythic death effect that allows a save, it rolls twice and keeps the better.",
            "If you expend two uses of mythic power, any undead or death/energy-drain/negative-energy-delivering creature that touches the target (melee attacks included) takes feedback damage equal to your tier (no save) each touch.",
            3,
        ),
        MythicSpellDef(
            "deathwatch",
            "Also discern Normal health (90%+ hp), Fair health (30-90%), or Poor health (under 30%). Also reveals temporary/permanent negative levels and Constitution damage/drain.",
        ),
        MythicSpellDef(
            "deeper_darkness",
            "Light level drops three steps (even bright light becomes darkness). Non-mythic darkvision can't penetrate it; mythic darkvision's range is halved. Non-mythic light spells can't counter/dispel it.",
        ),
        MythicSpellDef(
            "delay_poison",
            "After it expires, the target gains a save bonus equal to half your tier against poisons still in its system, plus the same bonus on Heal checks to treat it and caster level checks to neutralize it.",
        ),
        MythicSpellDef(
            "delayed_blast_fireball",
            "Damage increases to 1d10/level (max 20d10); creatures failing their save catch fire, taking 2d6/round (extinguish DC = spell's save DC). Delay the burst up to 1 hour per tier; expend one use of mythic power as a standard action to move the bead up to 40 feet or detonate it early.",
            "If you expend two uses of mythic power, it can detonate multiple times (up to once per 2 tiers, at half damage each, 1 minute apart). Separately, expending two uses of mythic power (6th tier+) increases damage to 1d12/level and area to a 40-foot burst that ignores fire resistance/immunity.",
            3,
        ),
        MythicSpellDef(
            "demand",
            "Functions as mythic sending but also conveys a suggestion to each target; every creature gets the same message and suggestion.",
            "If you expend two uses of mythic power, each suggestion takes effect as a mythic suggestion.",
            6,
        ),
        MythicSpellDef(
            "destruction",
            "Damage increases to 15/caster level plus 2 Strength/Dexterity/Constitution damage. A successful save still deals 10d10 plus 2 points of one physical ability score's damage (your choice).",
        ),
        MythicSpellDef(
            "detect_animals_or_plants",
            "Stop concentrating without ending the spell (no information while not concentrating; resume any number of times within the duration). Each time you concentrate, specify a number of animal/plant kinds equal to your tier + 1, learning all simultaneously.",
        ),
        MythicSpellDef(
            "detect_chaos",
            "As mythic detect evil, but detecting chaotic auras.",
        ),
        MythicSpellDef(
            "detect_evil",
            "Stop concentrating without ending the spell (no information while not concentrating; resume any number of times). On the third round, determine the aura's specific source (item/spell/undead/outsider/aligned class feature/etc.). Penetrate non-mythic divination blocks with a caster level check (DC 11 + the effect's caster level), lead sheeting (DC 20 + 5/inch), or 3 ft. wood/dirt, 1 ft. stone, 1 in. metal (DC 15 + 5/multiple); add your tier to the check or save if the blocking effect is non-mythic or already allows one.",
            "If you expend two uses of mythic power, overwhelming auras become visible to everyone at the start of your first scanning turn; strong at the end of that turn, moderate at the end of the second round, faint at the end of the third. Auras on invisible subjects stay invisible, and you still need line of sight.",
        ),
        MythicSpellDef(
            "detect_good",
            "As mythic detect evil, but detecting good auras.",
        ),
        MythicSpellDef(
            "detect_law",
            "As mythic detect evil, but detecting lawful auras.",
        ),
        MythicSpellDef(
            "detect_magic",
            "Stop concentrating without ending the spell (no information while not concentrating; resume any number of times). Add your tier to Knowledge (arcana) checks to determine the school detected. Penetrate non-mythic divination blocks with a caster level check (DC 11 + the effect's caster level), lead sheeting (DC 20 + 5/inch), or 3 ft. wood/dirt, 1 ft. stone, 1 in. metal (DC 15 + 5/multiple); add your tier to the check or save if the blocking effect is non-mythic or already allows one.",
            "If you expend two uses of mythic power, overwhelming auras become visible to everyone at the start of your first scanning turn; strong at the end of that turn, moderate at the end of the second round, faint at the end of the third (anyone who can see them may roll Knowledge (arcana) to identify the school). Auras on invisible subjects stay invisible, and you still need line of sight.",
        ),
        MythicSpellDef(
            "detect_poison",
            "Add your tier to the Wisdom/Craft (alchemy) check to identify a detected poison; on success, gain +2 circumstance on Heal checks to treat it or caster level checks to neutralize it.",
        ),
        MythicSpellDef(
            "detect_secret_doors",
            "While not concentrating, it still functions in a 10-foot emanation around you. Add half your tier on Perception checks against traps on detected secret doors. Concentrate as a swift action for subsequent-round information. Penetrate divination blocks with a caster level check (DC 11 + effect's caster level), lead sheeting (DC 20 + 5/inch), or 3 ft. wood/dirt, 1 ft. stone, 1 in. metal (DC 15 + 5/multiple); add your tier if the block is non-mythic or already allows a check.",
        ),
        MythicSpellDef(
            "detect_snares_and_pits",
            "Functions continuously without concentration; concentrate as a swift action for extra information. Gain your tier on Perception/Disable Device checks against snare/pit traps while active. Aiding another on such a check adds half your tier to the bonus you grant.",
        ),
        MythicSpellDef(
            "detect_thoughts",
            "Add half your tier to Sense Motive checks against any creature (your full tier if simultaneously reading its surface thoughts). A creature failing its save can be asked one question per 2 caster levels, as speak with dead but via mental probing; it gets a new save after each question to shut you out. Penetrate divination blocks with a caster level check (DC 11 + effect's caster level), lead sheeting (DC 20 + 5/inch), or 3 ft. wood/dirt, 1 ft. stone, 1 in. metal (DC 15 + 5/multiple); add your tier if the block is non-mythic or already allows a check.",
        ),
        MythicSpellDef(
            "detect_undead",
            "Add your tier to Knowledge (religion) checks to identify detected undead. Detect incorporeal undead even hiding inside objects too thick for normal detection.",
        ),
        MythicSpellDef(
            "dimensional_anchor",
            "Add your tier to caster level checks to overcome a non-mythic target's SR. If the target attempts extradimensional travel, it becomes entangled for your tier in rounds (no save). A non-mythic incorporeal target loses its pass-through ability and takes full (not half) damage from magic/magic weapons.",
            "If you expend two uses of mythic power, target one additional creature per 2 tiers.",
            2,
        ),
        MythicSpellDef(
            "diminish_plants",
            "As stunt growth, reduce productivity to 1/12 normal over a year within a radius of 1 mile per 2 tiers. As prune growth, affect a circle of radius 100 ft. times your tier (150 ft./tier semicircle, 200 ft./tier quarter-circle), automatically dispelling mythic and non-mythic plant-enhancing spells like entangle/plant growth/wall of thorns in the area.",
            "If you expend two uses of mythic power, plant creatures in the prune-growth area become fatigued (mythic) or exhausted (non-mythic); summoned ones can be dismissed with a caster level check (DC 11 + the summon's caster level). Separately, expending two uses of mythic power (6th tier+) increases prune growth's radius to 1 mile per tier (1.5/tier semicircle, 2/tier quarter-circle).",
        ),
        MythicSpellDef(
            "discern_lies",
            "Add twice your tier on Sense Motive vs. Bluff, Linguistics to detect forgeries, and Perception vs. Disguise/Sleight of Hand. Penetrate non-mythic divination protections with a caster level check (DC 11 + the protection's caster level; add your tier if it already allows such a check).",
        ),
        MythicSpellDef(
            "discern_location",
            "Overcome a non-mythic mind blank or similar with a caster level check (DC 11 + its caster level). Track the target as mythic find the path for your caster level in rounds, continuing to follow it if it moves.",
            "If you expend two uses of mythic power, the find-the-path effect lasts your caster level in minutes instead. At 6th tier+, expending three uses of mythic power extends it to your caster level in hours.",
            3,
        ),
        MythicSpellDef(
            "disguise_self",
            "Add your tier to Disguise checks. Change your disguise as a full-round action (each change reduces your Disguise bonus by 2, min +2).",
        ),
        MythicSpellDef(
            "dismissal",
            "A non-mythic extraplanar target gets no save and always returns to its own plane. A mythic target still saves, but add your tier to caster level checks to overcome its SR.",
        ),
        MythicSpellDef(
            "dispel_chaos",
            "As dispel evil, but affecting chaotic creatures/spells, with an insight bonus dispelling a chaotic (or chaotic-cast enchantment) spell.",
        ),
        MythicSpellDef(
            "dispel_evil",
            "Its deflection bonus against evil creatures increases to +6. Driving back an evil extraplanar creature grants half your tier on the touch attack and the SR-overcoming caster level check. A non-mythic evil extraplanar target gets no save. Dispelling an evil spell/enchantment grants the (formerly) affected creature(s) a +2 (single target) or +1 (area/multiple) sacred bonus on attacks/skills/ability checks/saves for 1 round.",
        ),
        MythicSpellDef(
            "dispel_good",
            "As dispel evil, but affecting good creatures/spells, with a profane bonus dispelling a good (or good-cast enchantment) spell.",
        ),
        MythicSpellDef(
            "dispel_law",
            "As dispel evil, but affecting lawful creatures/spells, with a luck bonus dispelling a lawful (or lawful-cast enchantment) spell.",
        ),
        MythicSpellDef(
            "dispel_magic_greater",
            "Dispelling/removing a curse from a non-mythic spell lets you roll the caster level check twice, keeping the better. Failing a check against a mythic spell lets you expend one more use of mythic power as a free action to reroll (once per spell/creature). Counterspelling a non-mythic spell auto-succeeds; a successful counterspell heals 1d4/spell level (non-mythic) or 1d6/spell level (mythic).",
            "If you have it prepared, expend two uses of mythic power to cast and counterspell with it as an immediate action.",
            6,
        ),
        MythicSpellDef(
            "displacement",
            "The subject's image appears 5 feet off from its true location. Before it acts in combat, attacks against the image miss automatically if it's Medium or smaller. After it acts (or always if larger than Medium), it can be targeted normally but with an extra 5% miss chance per 2 tiers.",
        ),
        MythicSpellDef(
            "disrupt_undead",
            "Damage increases to 2d6.",
            "If you expend two uses of mythic power, target one additional undead per 3 tiers (separate attack rolls).",
            3,
        ),
        MythicSpellDef(
            "disrupting_weapon",
            "The weapon's critical multiplier against undead increases by 1, and the wielder can ignore DR equal to your tier against a struck undead.",
            "If you expend two uses of mythic power, the weapon gains ghost touch or undead bane. At 6th tier+, expending three uses of mythic power grants both.",
            3,
        ),
        MythicSpellDef(
            "divination",
            "Add twice your tier to the success percentage (max 90% + your tier). No costly offering required; useful advice can concern events up to your tier in weeks away.",
        ),
        MythicSpellDef(
            "divine_power",
            "Its luck bonus increases by +1 more to attack/weapon damage/Strength checks/Strength skills, and temporary hit points increase to twice your caster level.",
            "If you expend two uses of mythic power, the luck bonus increases by an additional +1 per 3 tiers past 1st, and temporary hit points become twice your tier plus twice your caster level.",
            4,
        ),
        MythicSpellDef(
            "dominate_animal",
            "Communicate with the dominated animal as speak with animals; issuing a new command is a swift action. Override a non-mythic protection-from-evil-like block with a caster level check (DC 15 + its caster level, +your tier). The Sense Motive DC to notice domination increases by your tier. As a full-round action, receive its sensory input until your next turn (fascinated; a scrying effect).",
            "If you expend two uses of mythic power, the duration increases to 1 minute/level. At 3rd tier+, expending two uses instead extends it to 1 day/level and lets you receive sensory input as a move action (dazzled instead of fascinated); at 6th tier+, two uses extends it to 1 day/level with sensory input as a swift action with no ill effect.",
            3,
        ),
        MythicSpellDef(
            "dominate_monster",
            "Issuing a new comm and is a swift action. As a full-round action, send/receive a telepathic message as sending. Override a non-mythic protection-from-evil-like block with a caster level check (DC 15 + its caster level, +your tier). The Sense Motive DC to notice domination increases by your tier.",
        ),
        MythicSpellDef(
            "doom",
            "Becomes an undispellable curse effect. While it lasts, the target must save against any effect granting a morale bonus, even a harmless one (not effects allowing no save).",
        ),
    )
}

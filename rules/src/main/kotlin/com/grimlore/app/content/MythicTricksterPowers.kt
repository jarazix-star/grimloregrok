package com.grimlore.app.content

import com.grimlore.app.model.MythicPowerDef
import com.grimlore.app.model.Prerequisite

/** Mythic Adventures Chapter 1, Trickster path abilities (p. 44-49). Trickster Attack (the
 * one-time 1st-tier choice among Deadly Throw/Fleet Charge/Surprise Strike) and Supreme
 * Trickster (fixed 10th-tier capstone) live in MythicPathFeatures.kt instead of here. */
object MythicTricksterPowers {
    private fun power(id: String, name: String, description: String, minTier: Int = 1) = MythicPowerDef(
        id = "mythic_trickster_$id",
        name = name,
        description = description,
        prerequisites = listOf(Prerequisite.HasMythicTier(minTier)),
        restrictedToPaths = setOf("trickster"),
    )

    val all = listOf(
        power("additional_trick", "Additional Trick", "You learn an additional trickster attack ability. You can select this ability twice."),
        power(
            "assured_drinker", "Assured Drinker",
            "You don't provoke attacks of opportunity when drinking an elixir, extract, or potion. As a swift action, you can expend one use of mythic power to retrieve and drink one.",
        ),
        power(
            "assured_skill", "Assured Skill",
            "As a free action before rolling a skill check, you can expend one use of mythic power to roll it twice, take the higher result, and add your tier to the total.",
        ),
        power(
            "astounding_disable", "Astounding Disable",
            "Whenever you use Disable Device to disarm a trap or open a lock, doing so is only a move action and doesn't provoke attacks of opportunity.",
        ),
        power(
            "clown", "Clown",
            "As a standard action, you can expend one use of mythic power to make one creature laugh uncontrollably as hideous laughter (save DC 10 + tier + Charisma modifier). Outside combat, it can affect any number of creatures in a burst with radius 10 feet per tier.",
        ),
        power(
            "combat_trickery", "Combat Trickery",
            "You can make a single combat maneuver check using your Bluff modifier in place of CMB, applying the result to all adjacent opponents independently as a bull rush, drag, or reposition maneuver of your choice per target.",
        ),
        power(
            "control_the_mindless", "Control the Mindless",
            "As a standard action, make a Knowledge (arcana) check against a mindless construct's CMD, or Knowledge (religion) against mindless undead. If you equal or exceed it, you can give the creature an order lasting 1 round (+1 round per 5 you beat the DC by). Expending one use of mythic power converts the duration from rounds to minutes.",
        ),
        power(
            "crime_spree", "Crime Spree",
            "Outside combat, as a standard action you can attempt two Sleight of Hand checks to steal items (at a -5 penalty each). In combat, expend one use of mythic power as a standard action to attempt a steal combat maneuver against each creature within reach you choose, without provoking attacks of opportunity.",
        ),
        power(
            "deadly_dodge", "Deadly Dodge",
            "As a swift action, expend one use of mythic power for a +4 dodge bonus to AC until your next turn. During this time, whenever a creature misses you with a melee attack, it provokes an attack of opportunity from you, or you can force it to reroll the attack against a different adjacent creature of your choice.",
        ),
        power(
            "defensive_move", "Defensive Move",
            "Once per round, designate one opponent; your movement (unless through its space) doesn't provoke attacks of opportunity from it. You can select this ability more than once, each time designating one additional opponent.",
        ),
        power(
            "enhance_magic_items", "Enhance Magic Items",
            "Add half your tier to the caster level of potions, scrolls, staves, and wands you use. When using a staff or wand, you may activate the item by expending one use of mythic power instead of one of the item's charges.",
        ),
        power(
            "ghostly_performance", "Ghostly Performance",
            "You don't need to spend an action to maintain bardic performance (usable while paralyzed or stunned, though it ends if unconscious or dead). Once a performance ends, its effects linger for a number of rounds equal to your tier, stacking with other duration-extending abilities.",
        ),
        power(
            "impeccable_balance", "Impeccable Balance",
            "You automatically succeed at Acrobatics checks to walk narrow ledges, never take penalties for obstructed/slippery/sloped/unsteady surfaces, and move at full speed across them. You also gain a +10 bonus to CMD against trip attacks.",
        ),
        power(
            "improbable_prestidigitation", "Improbable Prestidigitation",
            "You can attempt a Sleight of Hand check (can take 10 or 20) to hide or retrieve objects in a personal extradimensional space holding up to 1 cubic foot of material per tier. Storing is a swift action; retrieving is a move action. Expending one use of mythic power as a swift action retrieves any number of items at once.",
        ),
        power(
            "inspire_minions", "Inspire Minions",
            "When you use a spell, bardic performance, or class feature to grant a morale or competence bonus, the bonus increases by 2 for creatures with at least 4 Hit Dice fewer than you.",
        ),
        power(
            "master_dilettante", "Master Dilettante",
            "You gain a competence bonus equal to your tier on all untrained skill checks, and can attempt any skill check untrained even if it normally can't be used that way.",
        ),
        power(
            "master_of_escape", "Master of Escape",
            "While entangled, grappled, paralyzed, pinned, staggered, or stunned by a spell or effect, once per round as a free action you can attempt an Escape Artist check (DC equal to the effect's save DC) to end that condition on yourself.",
        ),
        power(
            "nimble_glide", "Nimble Glide",
            "Whenever you fall, you take no damage and land on your feet, falling at 150 feet/round and moving up to 5 feet horizontally per 10 feet fallen.",
        ),
        power(
            "no_one_of_consequence", "No One of Consequence",
            "Creatures struggle to recall details about time spent with you (Will save DC 10 + tier + Charisma modifier to recall more than vague details), and you're under a permanent nondetection effect (caster level = character level + tier) you can end or resume as a swift action.",
        ),
        power(
            "path_dabbling", "Path Dabbling",
            "Select one path ability from another mythic path. You must meet any other requirements that ability has, including a minimum tier restriction.",
        ),
        power(
            "persuasive_countenance", "Persuasive Countenance",
            "Whenever you encounter a creature whose attitude is at least indifferent, treat its attitude as one step better. If the starting attitude is helpful, you gain a +5 bonus on Diplomacy or Intimidate checks to make requests.",
        ),
        power(
            "ranged_disable", "Ranged Disable",
            "As a standard action, use a thrown weapon (30 feet) or reach weapon (your reach) to attempt a Disable Device check at a -5 penalty, unable to take 10. Expending one use of mythic power ignores the penalty and lets you attempt it in place of an attack.",
        ),
        power(
            "ricochet", "Ricochet",
            "Whenever a creature has cover from your ranged attack, you can deflect the shot off a nearby surface to bypass the cover bonus. You can attack a creature with total concealment if you know its square, with a 50% miss chance.",
        ),
        power(
            "shadow_stealth", "Shadow Stealth",
            "In darkness, you move at full speed without a Stealth penalty. As a move action, expend one use of mythic power to teleport between areas of darkness within 100 feet as greater teleport, requiring line of effect.",
        ),
        power(
            "subtle_magic", "Subtle Magic",
            "Whenever you cast a spell or activate a spell trigger/completion item, you can attempt an opposed Bluff vs. Sense Motive check; those who fail don't realize you did so (unless the effect is obvious). Magical auras on you and your carried items (except artifacts) can't be detected.",
        ),
        power(
            "supreme_stealth", "Supreme Stealth",
            "Choose blindsight, scent, or tremorsense; creatures using that sense can't automatically detect you and must make Perception checks as normal. You can select this ability up to three times for different senses.",
        ),
        power(
            "this_might_just_work", "This Might Just Work",
            "You can attempt a skill check with a class skill in place of another skill using the same ability score, taking a -5 penalty and unable to take 10 or 20.",
        ),
        power(
            "thwart_detection", "Thwart Detection",
            "You can bypass magical constructs, spells, and traps meant to restrict entry to certain creatures, as long as you're aware of their existence. Expending one use of mythic power per effect lets you bring a number of allies equal to your tier along, as long as they stay within 10 feet of you.",
        ),
        power(
            "titans_bane", "Titan's Bane",
            "You can move through the space of any creature two or more size categories larger than you without provoking attacks of opportunity, and can share such a creature's space, gaining cover against its attacks while it's flat-footed against yours.",
        ),
        power(
            "transfer_magic", "Transfer Magic",
            "As a standard action, expend one use of mythic power and make a melee touch attack to transfer the highest-level active magical effect from the target to yourself, ending it on them and continuing it on you with the remaining duration. Can't transfer continuous magic item bonuses.",
        ),
        power(
            "trap_taker", "Trap Taker",
            "You can use Use Magic Device instead of Disable Device on magical traps. Beating the DC by 5+ lets you leave the trap in place but bypassable by you/allies, or redirected to trigger on its creator instead. Expending one use of mythic power lets you relocate the trap within 100 feet in line of sight.",
        ),
        power(
            "treacherous_critical", "Treacherous Critical",
            "On a critical threat, you can attempt a free combat maneuver check (adding your tier to the confirmation roll) instead of dealing extra damage; if it equals or exceeds the opponent's CMD, the attack deals normal damage and you get a free dirty trick, disarm, reposition, or trip maneuver using that same roll.",
        ),
        power(
            "unwavering_skill", "Unwavering Skill",
            "You can always take 10 or 20 on class skill checks, even if threatened or in a hazardous situation (only for checks that normally allow it).",
        ),
        power(
            "wall_run", "Wall Run",
            "You can travel across vertical surfaces as if they were floors (surface must support your weight). If your movement doesn't end on a horizontal surface, you fall unless another ability lets you remain in place.",
        ),
        power(
            "combat_saboteur", "Combat Saboteur",
            "As a sunder combat maneuver (no attack of opportunity provoked, +tier to CMB), you can give the broken condition to a single item an opponent is wielding or carrying without dealing damage to it. Removable with 1 minute of work or instantly with mending.",
            minTier = 3,
        ),
        power(
            "critical_skill", "Critical Skill",
            "Whenever you roll a natural 20 on a skill check, the task takes half the normal time (or one action category faster), or the GM may grant an added benefit instead.",
            minTier = 3,
        ),
        power(
            "fickle_attack", "Fickle Attack",
            "Whenever you roll damage for a melee or ranged attack, treat natural 1s on the damage dice as the highest possible value. Selectable up to three times, each time extending this to also cover 2s, then 3s.",
            minTier = 3,
        ),
        power(
            "menacing_whisper", "Menacing Whisper",
            "Adjacent to a creature that can't see you but can hear you, as a swift action you can attempt an Intimidate check to demoralize it, or expend one use of mythic power to instead give it a suggestion (save DC 10 + tier + Charisma modifier).",
            minTier = 3,
        ),
        power(
            "mirror_dodge", "Mirror Dodge",
            "When hit by a melee or ranged attack, expend one use of mythic power as an immediate action to replace yourself with an illusory duplicate and teleport to an open square within 30 feet, taking no damage. Requires line of effect to the destination.",
            minTier = 3,
        ),
        power(
            "perfect_lie", "Perfect Lie",
            "When telling a lie, you can expend one use of mythic power to make it indiscernible from truth by both Sense Motive and magic, unless obvious proof of falsehood exists.",
            minTier = 3,
        ),
        power(
            "perfect_mimic", "Perfect Mimic",
            "You can use Disguise as a full-round action, and familiarity-based bonuses to see through your disguise are halved. Expending one use of mythic power lets you read the impersonated creature's mind (as detect thoughts, range 1 mile, Will save DC 10 + tier + Charisma modifier to negate), granting a further +10 on opposed Disguise checks.",
            minTier = 3,
        ),
        power(
            "sardonic_wit", "Sardonic Wit",
            "As a move action, expend one use of mythic power to remove a single non-instantaneous, non-permanent mind-affecting effect from one creature within 30 feet.",
            minTier = 3,
        ),
        power(
            "vanishing_move", "Vanishing Move",
            "As a swift action, become invisible until the end of your turn (ends if you do anything but move). Expending one use of mythic power instead grants greater invisibility using double your tier as caster level.",
            minTier = 3,
        ),
        power(
            "class_mimic", "Class Mimic",
            "As a standard action, expend one use of mythic power and touch a willing creature to copy one of its class features for 10 minutes per tier, using its level for level-based effects. Can't copy limited-use-per-day or companion-based abilities. Only one active at a time; can't copy the same ability twice in one day.",
            minTier = 6,
        ),
        power(
            "enduring_elixir", "Enduring Elixir",
            "Whenever you drink an elixir, extract, or potion with a duration of 10 minutes per level or longer, you can change its duration to 1 day. Only one such extended item active at a time. At 9th tier, you can select this a second time to extend items with 1 minute per level or longer instead.",
            minTier = 6,
        ),
        power(
            "precision_critical", "Precision Critical",
            "Whenever you score a critical hit, double any extra precision damage dice (such as sneak attack), not multiplied further by the weapon's critical modifier.",
            minTier = 6,
        ),
        power(
            "slayers_cyclone", "Slayer's Cyclone",
            "As a full-round action, make a single melee attack at your highest BAB against a flat-footed target; if you hit, you can then move and attack another flat-footed target, continuing until you miss, hit a non-flat-footed target, or repeat a target, without moving more than double your speed total.",
            minTier = 6,
        ),
        power(
            "steal_power", "Steal Power",
            "As a standard action, make a melee touch attack against a creature with at least one use of mythic power; if it hits, make an opposed d20 roll (adding your tier). If you win, the target loses one use of mythic power and you gain one. Usable once per creature per day.",
            minTier = 6,
        ),
        power(
            "unending_performance", "Unending Performance",
            "Whenever you grant a morale or competence bonus via spell, bardic performance, or class feature, you can designate one affected creature to keep the bonus for up to 24 hours. Only one creature can be designated at a time.",
            minTier = 6,
        ),
    )
}

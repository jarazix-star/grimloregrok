package com.grimlore.app.content

import com.grimlore.app.model.MythicSpellDef

/**
 * Mythic Magic: Core Spells (Legendary Games) the A-B section of its alphabetical "Mythic
 * Spells (A-Z)" chapter (p. 28+). Unlike Mythic Character Codex's Chapter 4, this book's whole
 * premise is "every Core Rulebook spell that Mythic Adventures itself didn't already cover" -
 * every entry here was cross-referenced against rules.spells by name and matched (the book's own
    * scope claim held up: 444/444 headers found real Grimlore spells once "(All)"-grouped entries
    * like Beast Shape were expanded to each spell-level id Grimlore has). See MythicSpells.kt for the
 * official-book precedent this follows: augmentedEffect/augmentedMinTier only set when the book
 * gives an explicit "Augmented (Nth):" tier; a bare "Augmented:" with no stated tier omits minTier.
 */
object MythicMagicCoreSpellsAB {
    val all = listOf(
        MythicSpellDef(
            "acid_arrow",
            "Damage increases to 2d8 with 1d8 splash damage to adjacent creatures. Damaged creatures take the same damage again each round for 1 round per 3 caster levels. No splash damage if the ranged touch misses.",
        ),
        MythicSpellDef(
            "acid_fog",
            "Damage increases to 4d6 acid; otherwise functions as mythic solid fog.",
            "If you expend two uses of mythic power, each round as a move action you may dissipate and reform the fog up to 40 feet away, dealing its damage before or after moving it (not both).",
            3,
        ),
        MythicSpellDef(
            "acid_splash",
            "Add half your tier to the damage dealt; all creatures adjacent to the target take 1 point of splash damage.",
            "If you expend two uses of mythic power, creatures damaged by it take the same acid damage again on your turn one round later.",
        ),
        MythicSpellDef(
            "aid",
            "Its morale bonus applies to attack rolls, weapon damage, and all saving throws; its temporary hit points increase to 2d6+2/caster level (max +20). Failing a save against fear lets the subject discharge the spell's remaining duration to negate that fear effect.",
        ),
        MythicSpellDef(
            "air_walk",
            "The target walks straight up at half speed or straight down at normal speed, unimpeded by non-mythic winds under windstorm strength; at windstorm+ strength, it's blown only 5 feet per 10 mph the wind exceeds 50 mph.",
        ),
        MythicSpellDef(
            "alarm",
            "Duration increases to 1 day per level; you hear the mental alarm anywhere on the same plane. The audible alarm's range increases by 30 feet per tier.",
        ),
        MythicSpellDef(
            "align_weapon",
            "The weapon gains +1 sacred (good) or profane (evil) on attack/damage against the opposite alignment (lawful/chaotic weapons choose either when cast). Against a struck creature with multiple matching damage-reduction types, reduce that DR by your tier even beyond what the weapon would normally overcome.",
            "If you expend two uses of mythic power, grant the weapon the anarchic, axiomatic, holy, or unholy property for the duration.",
            6,
        ),
        MythicSpellDef(
            "alter_self",
            "Change shape an additional number of times equal to your tier. Alternatively cast it on a willing touched target; it can revert to its own form and shift back into the same assumed form without ending the spell (duration still elapses). A mythic target can spend one use of its own mythic power as a full-round action to shift into a different humanoid form.",
            "If you expend two uses of mythic power, the duration increases to 1 hour/level.",
            3,
        ),
        MythicSpellDef(
            "analyze_dweomer",
            "Non-mythic magic items automatically fail their save to resist it. Each round, examine a number of creatures or objects equal to half your tier.",
        ),
        MythicSpellDef(
            "animal_growth",
            "Grant +10 size Strength, +6 size Constitution, and no Dexterity penalty. Add half your tier to the normal +2 natural armor bonus.",
        ),
        MythicSpellDef(
            "animal_messenger",
            "Implant a verbal message with a trigger condition, as magic mouth. The messenger travels to your designated location and waits until the spell expires or the message delivers, needing no food/drink/sleep, and gains DR/epic plus a Stealth bonus equal to your tier.",
            "If you expend two uses of mythic power, the messenger gains the agile mythic simple template.",
            3,
        ),
        MythicSpellDef(
            "animal_shapes",
            "Affect a number of targets equal to your caster level plus tier. Polymorphed creatures gain the benefits of mythic beast shape III, and can transition to/from animal form as a move action any number of times during the duration.",
        ),
        MythicSpellDef(
            "animal_trance",
            "Add your tier to the HD of animals you can fascinate; fascinated animals remain so for a number of rounds equal to your tier after you stop concentrating.",
            "If you expend two uses of mythic power, it also affects magical beasts and vermin (including mindless vermin).",
        ),
        MythicSpellDef(
            "animate_rope",
            "The rope can extend and attack a target anywhere within range. Add your tier to its AC, hardness, break DC, and the concentration DC it imposes on an entangled spellcaster. It gains hit points equal to your caster level plus tier.",
        ),
        MythicSpellDef(
            "antilife_shell",
            "Add your tier to caster level checks to overcome the SR of non-mythic creatures trying to enter it. Even on a failed check, a living creature (other than you/familiar/companion) starting its turn inside takes damage equal to your tier (no save; non-mythic creatures take double).",
        ),
        MythicSpellDef(
            "antipathy",
            "Choose additional alignments/creature kinds equal to half your tier, or select a single creature type (and subtype) to affect all of it. A creature that fails its save but is forced to stay becomes sickened and shaken for as long as it remains, even if normally immune. Can't be dispelled by a non-mythic effect unless the dispeler's caster level matches or exceeds yours.",
        ),
        MythicSpellDef(
            "antiplant_shell",
            "Plant-manipulating spells/effects have no effect within it. Add your tier to caster level checks to overcome entering plant creatures' SR; even on a failed check, plant creatures starting their turn inside take damage equal to your tier (double for non-mythic) and a save penalty equal to half your tier.",
        ),
        MythicSpellDef(
            "arcane_eye",
            "Duration increases to 10 minutes/level. Assign it to follow a creature or a direction without concentrating; you must resume concentrating to see through it, but it keeps following your last instruction meanwhile.",
            "If you expend two uses of mythic power, it sees with true seeing.",
            3,
        ),
        MythicSpellDef(
            "arcane_lock",
            "Add your tier to any lock's DC (a lockless object needs a DC 30 Strength or Disable Device check). A creature that fails to open a warded door takes 2d6 force damage (Reflex negates, SR applies).",
        ),
        MythicSpellDef(
            "arcane_mark",
            "Whenever a creature reads the mark, you get a fleeting mental impression of its face (glancing isn't enough; unintelligent creatures don't trigger it). This scrying effect can trigger a number of times equal to your tier before the spell discharges.",
        ),
        MythicSpellDef(
            "arcane_sight",
            "Know the location, power, and school of every magical aura in sight; expend one use of mythic power to identify a creature's most powerful available spell or spell-like ability (random if tied). Requires mythic permanency to make permanent.",
        ),
        MythicSpellDef(
            "arcane_sight_greater",
            "Concentrating on a specific creature within 120 feet as a standard action, expend two uses of mythic power to identify every spell and spell-like ability it currently has available.",
        ),
        MythicSpellDef(
            "astral_projection",
            "Bring additional companions equal to your tier; the caster level check to dispel it increases by your tier. If a mythic creature's astral body is killed, it may expend one use of mythic power to take only one permanent negative level instead of two.",
            "If you expend one additional use of mythic power per creature, surround each left-behind physical body in its own wall of force lasting as long as the spell (unless destroyed).",
            6,
        ),
        MythicSpellDef(
            "atonement",
            "The target is treated as wearing a phylactery of faithfulness for a day per caster level, gaining a bonus equal to half your tier against charm/compulsion from creatures opposed to it on the good-evil or lawful-chaotic axis.",
        ),
        MythicSpellDef(
            "augury",
            "Add twice your tier to the success percentage. When an augury indicates a mixed harmful/beneficial outcome, gain a sense of its relative degree of danger or benefit.",
        ),
        MythicSpellDef(
            "awaken",
            "The awakened tree/animal gains a +2 inherent bonus to a chosen ability score and counts as a mythic creature for spells/effects (no mythic abilities).",
            "The awakened creature gains the divine or invincible mythic simple template.",
            6,
        ),
        MythicSpellDef(
            "banishment",
            "Add your tier to the HD of creatures you can affect. Non-mythic extraplanar creatures get no save; mythic creatures still save, but add your tier to caster level checks to overcome their SR.",
        ),
        MythicSpellDef(
            "bears_endurance",
            "The target gains a Constitution-check bonus equal to half its tier, and once during the duration may ignore a fatigue-causing effect as a free action.",
            "If you expend two uses of mythic power, the enhancement bonus to Constitution increases to +6 instead of +4.",
            6,
        ),
        MythicSpellDef(
            "bears_endurance_mass",
            "As mythic bear's endurance, but affecting one creature per level within range, not necessarily within 30 feet of each other.",
        ),
        MythicSpellDef(
            "beast_shape_i",
            "Each mythic beast shape spell is learned separately (requiring the matching non-mythic spell first, though not lower beast shape levels). Ability score bonuses increase by 2 and penalties decrease by 2 (min 0); natural armor bonus increases by 1 (min +1). May instead target one touched creature at touch range. The subject can speak with animals of its assumed kind, and can revert to its own form then shift back into the same assumed form without ending the spell (duration still elapses). A mythic subject can spend one use of its own mythic power as a full-round action to shift into a different allowed form.",
            "If you expend two uses of mythic power, ability score bonuses increase by 4 instead of 2, and you can target a number of touched creatures equal to your tier.",
            4,
        ),
        MythicSpellDef(
            "beast_shape_ii",
            "Each mythic beast shape spell is learned separately (requiring the matching non-mythic spell first, though not lower beast shape levels). Ability score bonuses increase by 2 and penalties decrease by 2 (min 0); natural armor bonus increases by 1 (min +1). May instead target one touched creature at touch range. The subject can speak with animals of its assumed kind, and can revert to its own form then shift back into the same assumed form without ending the spell (duration still elapses). A mythic subject can spend one use of its own mythic power as a full-round action to shift into a different allowed form.",
            "If you expend two uses of mythic power, ability score bonuses increase by 4 instead of 2, and you can target a number of touched creatures equal to your tier.",
            4,
        ),
        MythicSpellDef(
            "beast_shape_iii",
            "Each mythic beast shape spell is learned separately (requiring the matching non-mythic spell first, though not lower beast shape levels). Ability score bonuses increase by 2 and penalties decrease by 2 (min 0); natural armor bonus increases by 1 (min +1). May instead target one touched creature at touch range. The subject can speak with animals of its assumed kind, and can revert to its own form then shift back into the same assumed form without ending the spell (duration still elapses). A mythic subject can spend one use of its own mythic power as a full-round action to shift into a different allowed form.",
            "If you expend two uses of mythic power, ability score bonuses increase by 4 instead of 2, and you can target a number of touched creatures equal to your tier.",
            4,
        ),
        MythicSpellDef(
            "beast_shape_iv",
            "Each mythic beast shape spell is learned separately (requiring the matching non-mythic spell first, though not lower beast shape levels). Ability score bonuses increase by 2 and penalties decrease by 2 (min 0); natural armor bonus increases by 1 (min +1). May instead target one touched creature at touch range. The subject can speak with animals of its assumed kind, and can revert to its own form then shift back into the same assumed form without ending the spell (duration still elapses). A mythic subject can spend one use of its own mythic power as a full-round action to shift into a different allowed form.",
            "If you expend two uses of mythic power, ability score bonuses increase by 4 instead of 2, and you can target a number of touched creatures equal to your tier.",
            4,
        ),
        MythicSpellDef(
            "bestow_curse",
            "Its attack/save/ability-check/skill-check penalty or ability score decrease increases by half your tier. The chance the target can take no actions increases by 5% per tier (max 100%). The DC of a caster level check to remove it via break enchantment/remove curse increases by your tier.",
        ),
        MythicSpellDef(
            "binding",
            "Add your tier to your effective caster level for determining whether a non-mythic target gets a Will save and how long it lasts. Cast cooperatively with up to 6 plus half your tier assistants. Only affected by a non-mythic antimagic field/mage's disjunction if that caster's level exceeds yours.",
        ),
        MythicSpellDef(
            "bleed",
            "Castable as an immediate action.",
            "If you expend two uses of mythic power, target a creature at 0+ hp currently taking bleed damage, increasing that bleed by half your tier (doesn't affect ability-damage or non-hp bleed effects).",
        ),
        MythicSpellDef(
            "bless_water",
            "The holy water deals 4d4 to undead/evil outsiders and 2d4 to antipaladins/evil clerics. It loses potency (becoming ordinary holy water) after a number of days equal to your tier.",
        ),
        MythicSpellDef(
            "bless_weapon",
            "The weapon gains +1 sacred on attack/damage against evil creatures, and bypasses a number of DR points (other than DR/magic or DR/good) equal to your tier when striking an evil creature.",
            "If you expend two uses of mythic power, the weapon's DR-bypass extends to DR/epic and DR/-; expending two more uses grants the weapon the holy special ability.",
            6,
        ),
        MythicSpellDef(
            "blight",
            "The target plant creature takes 1d10/caster level (max 15d10); a non-mythic plant that fails its save is destroyed regardless of hit points.",
            "If you expend two uses of mythic power, its area becomes a 5-foot burst or 10-foot cone affecting all plants/plant creatures within, growing 5 feet at 5th and 10th tier.",
        ),
        MythicSpellDef(
            "blur",
            "Its miss chance increases by 5%, plus another 5% per 3 tiers.",
        ),
        MythicSpellDef(
            "bulls_strength",
            "The target gains a Strength-check bonus equal to half its tier, and its carrying capacity doubles.",
            "If you expend two uses of mythic power, the enhancement bonus to Strength increases to +6 instead of +4.",
            6,
        ),
        MythicSpellDef(
            "bulls_strength_mass",
            "As mythic bull's strength, but affecting one creature per level within range, not necessarily within 30 feet of each other.",
        ),
    )
}

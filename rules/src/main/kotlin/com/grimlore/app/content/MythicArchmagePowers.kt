package com.grimlore.app.content

import com.grimlore.app.model.MythicPowerDef
import com.grimlore.app.model.Prerequisite

/** Mythic Adventures Chapter 1, Archmage path abilities (p. 14-19). Archmage Arcana (the
 * one-time 1st-tier choice among Arcane Surge/Mage Strike/Wild Arcana) and True Archmage (the
 * fixed 10th-tier capstone) are named/automatic features, not repeatable picks, so they live in
 * MythicPathFeatures.kt instead of here. */
object MythicArchmagePowers {
    private fun power(id: String, name: String, description: String, minTier: Int = 1) = MythicPowerDef(
        id = "mythic_archmage_$id",
        name = name,
        description = description,
        prerequisites = listOf(Prerequisite.HasMythicTier(minTier)),
        restrictedToPaths = setOf("archmage"),
    )

    val all = listOf(
        power(
            "abundant_casting", "Abundant Casting",
            "Whenever you cast a spell that specifically targets a limited number of targets (such as \"one creature/level\" or \"one or more creatures\"), add your tier to the number of targets the spell can affect. Alternatively, you can expend one use of mythic power when casting a spell that affects only one target to have the spell affect an additional target. If the spell requires you to succeed at a melee touch attack, you must hold the charge in order to make a second touch attack.",
        ),
        power(
            "arcane_endurance", "Arcane Endurance",
            "Treat your caster level as 4 higher when determining the duration of spells you cast. This doesn't alter any other variable effects of the spell.",
        ),
        power(
            "bloodline_intensity", "Bloodline Intensity",
            "Your mythic power intensifies your sorcerer bloodline. Select an additional bloodline feat from your bloodline's list of feats. You must meet the prerequisites for that feat. You can also cast each of your bloodline spells once per day without them counting toward the number of spells you can cast per day. You must have the bloodline class feature to select this ability.",
        ),
        power(
            "competent_caster", "Competent Caster",
            "You automatically succeed at concentration checks to cast arcane spells. This ability doesn't apply to spells of the highest spell level you can cast.",
        ),
        power(
            "coupled_arcana", "Coupled Arcana",
            "Whenever you spend a standard action, move action, or swift action to activate an arcane school power, bardic performance, bloodline power, hex, or magus arcana, you can also activate an ability that uses mythic power as a free action. The mythic ability you activate must require the same action type as the other ability you activated or faster.",
        ),
        power(
            "crafting_mastery", "Crafting Mastery",
            "You can craft any magic item as if you had the necessary item creation feats. If you actually have the item creation feat needed for a magic item you're crafting, whenever you attempt a skill check to create that item, roll twice and use the higher result, and you make twice as much progress on the item for any time spent. This ability does not reduce the item's cost or any other requirements.",
        ),
        power(
            "deep_understanding", "Deep Understanding",
            "You automatically identify any arcane spell cast within 60 feet of you if it's on your class's spell list and you're of a high enough level to cast it. Whenever you attempt to identify a non-artifact magic item using detect magic, you automatically learn its properties and command words in the first round of the spell (no Spellcraft roll needed), but you can't automatically determine whether it's cursed.",
        ),
        power(
            "eldritch_breach", "Eldritch Breach",
            "You are adept at breaching magical defenses and overcoming resistance to your magic. When attempting a caster level check to dispel an effect, overcome spell resistance, or otherwise determine whether your magic affects a target, roll twice and take the higher result.",
        ),
        power(
            "elemental_bond", "Elemental Bond",
            "Select one elemental plane: air, earth, fire, or water. Whenever you cast a spell with a descriptor matching that plane, add your tier to your caster level for that spell. You gain resistance 10 against an energy type associated with your chosen plane - electricity for air, acid for earth, fire for fire, and cold for water. At 6th tier, this resistance increases to 20. At 9th tier, this resistance increases to 30.",
        ),
        power(
            "enduring_armor", "Enduring Armor",
            "You are protected by armor made of force. This armor grants you an armor bonus to AC equal to 3 + your tier. This ability is an abjuration effect with a spell level equal to your tier. If this armor is dispelled or otherwise ended, you can reactivate it as a swift action.",
        ),
        power(
            "energy_conversion", "Energy Conversion",
            "Whenever you cast a spell with the acid, cold, electricity, or fire descriptor, you can expend one use of mythic power to switch the energy type to a different one of those energy types. If the spell normally has its original energy type as a descriptor, it loses that descriptor and gains the new type as a descriptor. All other effects of the spell remain unchanged.",
        ),
        power(
            "enhance_magic_items", "Enhance Magic Items",
            "Your mythic presence enhances the power of certain magic items. Add half your tier to the caster level of potions, scrolls, staves, and wands you use. When using a staff or wand, you may activate the item by expending one use of mythic power instead of one of the item's charges.",
        ),
        power(
            "flash_of_omniscience", "Flash of Omniscience",
            "When you take 10 on any Intelligence-based skill check, add your tier to the result. As a free action, you can expend one use of mythic power to ask one question as if using divination. The base chance for a correct answer is 70% + your highest arcane caster level + your tier (maximum 100%). The answer doesn't come from a divine agent, but from your own native understanding; therefore, the answer is never cryptic. If you don't get a correct answer, it's like failing a Knowledge check, and you can't use this ability on this question again.",
        ),
        power(
            "flexible_counterspell", "Flexible Counterspell",
            "As an immediate action, you can expend one use of mythic power to attempt to counter a spell. This ability otherwise works like readying an action to counter a spell, except instead of using the exact spell or dispel magic, you can instead expend a spell or spell slot of a level equal to or higher than the target spell.",
        ),
        power(
            "flexible_school", "Flexible School",
            "Select one wizard arcane school that is not your arcane school. You gain powers from that arcane school, treating your tier as your wizard level for the purposes of these powers. Once you have chosen the arcane school, it cannot be changed. You cannot select an arcane school that is one of your opposition schools. You must have the arcane school class feature to select this ability. You can choose this ability up to three times, each time selecting another arcane school other than your own.",
        ),
        power(
            "greater_familiar_link", "Greater Familiar Link",
            "You have bound yourself so deeply to your familiar that your life forces are intertwined. Anytime you or your familiar takes damage, you may split the damage evenly between you and your familiar as if using shield other. Using this ability doesn't require an action, but it works only if you're conscious and both you and your familiar are alive. You must have a familiar to select this ability.",
        ),
        power(
            "harmonious_mage", "Harmonious Mage",
            "Select two opposition schools. These are no longer opposition schools for you; preparing spells from one of these schools now only requires one spell slot of the appropriate level instead of two, and you no longer take the -4 Spellcraft penalty for crafting items from an opposition school. You must have the arcane school class ability to select this ability, and your arcane school can't be universal.",
        ),
        power(
            "mythic_bloodline", "Mythic Bloodline",
            "When determining the effects of your bloodline powers, you're considered 4 levels higher. This increases the effects of powers you have access to, but doesn't grant you powers at a lower level than normal. If you have a sorcerer bloodline power that can be used multiple times per day, you gain a number of extra uses of that power equal to half your tier (minimum 1). You must have the bloodline class feature to select this ability.",
        ),
        power(
            "mythic_hexes", "Mythic Hexes",
            "Your hexes are more effective against non-mythic targets. When you use a hex that requires a saving throw against a non-mythic target, that target is automatically affected for 1 round (which doesn't count toward the hex's duration) and can't attempt a saving throw to resist the hex. On your turn the next round, the creature attempts its saving throw as normal; if it succeeds, it breaks free of the hex, otherwise it's affected as normal. You must have the hex class feature to select this ability. You can select this ability twice; the second time, it also affects your major hexes.",
        ),
        power(
            "mythic_school", "Mythic School",
            "When determining the effects of your arcane school powers, you're considered 4 levels higher. This increases the effects of powers you have access to, but doesn't grant you powers at a lower level than normal. If you have an arcane school power that can be used multiple times per day, you gain a number of extra uses of that power equal to half your tier (minimum 1). You must have the arcane school class feature to select this ability.",
        ),
        power(
            "perfect_preparation", "Perfect Preparation",
            "You no longer need to prepare spells from a spellbook (if you're a magus or wizard) or a familiar (if you're a witch). You still must spend the normal amount of time preparing spells. You may keep or discard your spellbook or familiar.",
        ),
        power(
            "rapid_preparation", "Rapid Preparation",
            "You can prepare a spell in an open spell slot in only 1 minute instead of the normal 15 minutes. You can prepare spells in all of your available spell slots in only 15 minutes instead of the normal 1 hour. As a swift action, you can expend one use of mythic power to instantly prepare one spell in an open spell slot.",
        ),
        power(
            "resilient_arcana", "Resilient Arcana",
            "Your spells and effects become more difficult to identify and dispel. Add your tier to the DC of any checks to identify your spells, recognize them as they are being cast, or dispel them using dispel magic or similar effects.",
        ),
        power(
            "sensory_link", "Sensory Link",
            "As a standard action, you can see and hear through your familiar's eyes and ears. While using this ability, you can't see or hear using your normal senses. You can speak through your familiar using any language you know, even if the familiar can't normally speak. You may end the link and restore your own senses as a standard action. While linked, you can expend one use of mythic power to cast a spell and have it originate from your familiar instead of you. You must have a familiar to select this ability.",
        ),
        power(
            "shifting_mastery", "Shifting Mastery",
            "Whenever you cast or use an arcane polymorph spell, you can grant the target the ability to expend 1 minute of the spell's duration to assume another form allowed by the spell as a standard action, as often as it likes for the duration of the spell. If you're the target, you can change forms as a swift action instead. If you expend one use of mythic power when you cast the spell, you can also grant the target the ability to assume the shape of one specific individual that the spell could duplicate. This specific creature must be known to you, but it doesn't have to be known by the target. The target gains a +10 bonus on Disguise checks to pass as that individual.",
        ),
        power(
            "speedy_summons", "Speedy Summons",
            "When you cast a summon monster spell, the casting time is 1 standard action instead of 1 round. If you expend one use of mythic power, the casting time becomes 1 swift action. If you're a summoner, as a full-round action you can expend one use of mythic power to summon your eidolon. You must be at least 3rd tier to select this ability.",
        ),
        power(
            "spellbane_counterstrike", "Spellbane Counterstrike",
            "When you successfully counter a spell, you can move up to your speed as part of the counterspell action, as long as you end your movement with the target of the counterspell within melee reach. Your movement from this ability doesn't count toward your total movement for the round. If the target's casting would have provoked an attack of opportunity, you can immediately take an attack of opportunity against the target.",
        ),
        power(
            "telekinetic_master", "Telekinetic Master",
            "You can use mage hand or open/close at will as a standard action, and you can affect unattended magical objects with mage hand. The weight limit for these abilities increases by 5 pounds per tier. Treat your caster level as 2 levels higher when casting levitate, telekinesis, and similar spells.",
        ),
        power(
            "throw_spell", "Throw Spell",
            "When casting a melee touch spell, you can expend one use of mythic power to throw that spell as a ranged touch attack. The range of this thrown spell is 10 feet per tier. If the spell allows you to make multiple melee touch attacks, you may make any number of the attacks as melee touch attacks and throw the rest as you see fit.",
        ),
        power(
            "arcane_metamastery", "Arcane Metamastery",
            "As a swift action, you can expend one use of mythic power and pick any one metamagic feat you know that increases the slot level of the spell by 0 or 1 levels. For the next 10 rounds, you can apply this metamagic feat to any arcane spell you cast without increasing the spell slot used or casting time (including from a scroll, staff, or wand). You can't have more than one use of this ability active at a time; using it again ends any previous use. You can select this ability more than once; each time, the maximum spell slot level increase of the metamagic feat you can choose goes up by 1, to a maximum of 4.",
            minTier = 3,
        ),
        power(
            "arcane_potency", "Arcane Potency",
            "Choose one of your arcane spellcasting classes. You gain four bonus 1st-level arcane spell slots for that class. This ability doesn't change your number of spells known. You can select this ability more than once; if you choose the same class again, you gain four bonus 2nd-level slots, then 3rd-level, and so on. This ability can't grant you bonus spells for a spell level you don't have the ability to cast.",
            minTier = 3,
        ),
        power(
            "bloodline_immunity", "Bloodline Immunity",
            "You don't take damage or suffer harmful effects from spells on your bloodline spell list, even ones you aren't of a high enough level to cast. If you're targeted by any of these spells, as an immediate action you can expend one use of mythic power to turn the spell back upon the original caster as if using spell turning. Beneficial effects of spells on your bloodline spell list affect you normally. You must have the bloodline class feature to select this ability.",
            minTier = 3,
        ),
        power(
            "component_freedom", "Component Freedom",
            "When you cast an arcane spell, you can ignore one component of the spell: focus, material, somatic, or verbal. You can ignore a focus or material component only if its total value is equal to or less than 100 gp x your tier. You can select this ability more than once; each time, the number of components you may ignore for each spell you cast increases by 1.",
            minTier = 3,
        ),
        power(
            "eldritch_flight", "Eldritch Flight",
            "You gain a bonus on Fly checks equal to your tier. As a standard action, you can expend one use of mythic power to fly (as the fly spell) for a number of minutes equal to your tier. At 6th tier, you instead gain a supernatural fly speed of 60 feet (40 feet if you wear medium or heavy armor, or are carrying a medium or heavy load).",
            minTier = 3,
        ),
        power(
            "many_forms", "Many Forms",
            "You can alter your appearance at will as if using alter self. You can expend one use of mythic power to change shape as if using polymorph, with a duration of 1 minute per tier. Your caster level for this ability is a number equal to 10 + your tier. At 6th tier, the duration of the polymorph ability increases to 10 minutes per tier.",
            minTier = 3,
        ),
        power(
            "mirror_dodge", "Mirror Dodge",
            "When hit by a melee or ranged attack, you can expend one use of mythic power as an immediate action to replace yourself with an illusory duplicate and teleport to any open square within 30 feet of your current position. You take no damage from this attack, which instead destroys your illusory duplicate. Using this ability requires a line of effect to the square into which you teleport.",
            minTier = 3,
        ),
        power(
            "mythic_spellpower", "Mythic Spellpower",
            "You have a pool of magical power you can draw upon for casting mythic spells. Up to twice per day, you can use this power to cast a mythic spell without expending any uses of mythic power. You can select this ability up to three times; each time, you gain two additional uses of this ability per day.",
            minTier = 3,
        ),
        power(
            "reverse_scrying", "Reverse Scrying",
            "When you notice a scrying sensor created by a scrying magical effect, you can expend one use of mythic power as a standard action to use that sensor to observe its creator. If the initial scrying effect allows the target a saving throw, the sensor's creator can attempt a saving throw with a DC equal to 10 plus double your tier to realize you are attempting to observe it and block this attempt. If your reverse scrying goes unnoticed, you can expend an additional use of mythic power to control what the caster perceives, as if you had cast false vision with a duration of concentration and a caster level equal to double your tier.",
            minTier = 3,
        ),
        power(
            "spell_sieve", "Spell Sieve",
            "If you successfully counterspell an arcane spell that is on your spell list and of a level you can cast, you can absorb the countered spell's power and use it for your own purposes. On your next turn, you can cast that spell as a spell-like ability using your arcane spellcaster level as the caster level.",
            minTier = 3,
        ),
        power(
            "tangible_illusion", "Tangible Illusion",
            "As a full-round action, you can expend one use of mythic power to temporarily transform a single object created by an illusion spell that you cast into a physical, nonmagical version of that object. The object lasts for 10 minutes per tier, after which it reverts to being an illusion (or vanishes, if the duration of the original illusion has expired). You must touch the illusion to use this ability, and the object can be no larger than 5 cubic feet per tier.",
            minTier = 3,
        ),
        power(
            "channel_power", "Channel Power",
            "You can expend one use of mythic power when casting an arcane spell to increase its damage by 50%. If the spell has a duration greater than 1 round, the duration doubles. Any saves required by the spell take a -4 penalty, although for mythic creatures, this penalty is reduced to -2. This spell ignores any spell resistance the targets have, although targets immune to the spell or to magic still retain that protection.",
            minTier = 6,
        ),
        power(
            "divine_knowledge", "Divine Knowledge",
            "Choose three 1st-level spells from the cleric spell list or three 1st-level spells from the druid spell list. You can add those spells to your spellbook (if you're a magus or wizard) or familiar (if you're a witch) for free and can cast those spells as if they were arcane spells on your class list. You can select this ability up to three times; each time, you choose three more spells from the same class's spell list, and the highest spell level you can select from increases by 1 (up to 2nd level the second time and up to 3rd level the third time). You must be a magus, witch, or wizard to select this ability.",
            minTier = 6,
        ),
        power(
            "eldritch_reciprocation", "Eldritch Reciprocation",
            "When you are hit by or fail a saving throw against an arcane spell that deals hit point damage, as an immediate action you can choose to take damage as if that spell were affected by the Maximize Spell feat. If the spell's damage can't be increased by Maximize Spell or is already under its effect, you instead take double damage from it. The spell's damage ignores your spell resistance, energy resistance, energy immunities, and other protections against damage. If you take at least 25 points of damage from the spell, you regain one use of mythic power.",
            minTier = 6,
        ),
        power(
            "sanctum", "Sanctum",
            "By concentrating for 1 minute without interruption, you conjure the door to your own personal extradimensional sanctum, similar to mage's magnificent mansion. The sanctum takes up a space equal to six 20-foot cubes per tier, shapeable when you first create it. The sanctum is permanent and persistent, so you can store objects within it and retrieve them on future visits. The sanctum includes one unseen servant per tier. When you conjure the sanctum's door, you decide which creatures can see and use it. The door remains until you dismiss it as a standard action with unlimited range as long as you are on the same plane as the door. As a full-round action, your familiar can enter or leave the sanctum from any square adjacent to you, without using the conjured door.",
            minTier = 6,
        ),
    )
}

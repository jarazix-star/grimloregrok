package com.grimlore.app.content

import com.grimlore.app.model.MythicPowerDef
import com.grimlore.app.model.Prerequisite

/** Mythic Adventures Chapter 1, "Universal Path Abilities" (p. 50-51) - available to every
 * mythic path regardless of which one a character chose (restrictedToPaths stays empty). */
object MythicUniversalPowers {
    private fun power(id: String, name: String, description: String, minTier: Int = 1) = MythicPowerDef(
        id = "mythic_universal_$id",
        name = name,
        description = description,
        prerequisites = listOf(Prerequisite.HasMythicTier(minTier)),
    )

    val all = listOf(
        power(
            "commune_with_power", "Commune with Power",
            "Once per day, in a special ritual that requires you to spend 1 hour of uninterrupted meditation, you can commune with the source of your power. This acts as the commune spell, using your tier as your caster level. The source of your power may be limited in the knowledge it possesses or can deliver, as decided upon by the GM.",
        ),
        power(
            "display_of_charisma", "Display of Charisma",
            "As a free action, you can expend one use of mythic power to attempt a feat of Charisma, gaining a +20 circumstance bonus on one Charisma-based skill check or Charisma ability check.",
        ),
        power(
            "display_of_constitution", "Display of Constitution",
            "As a free action, you can expend one use of mythic power to attempt a feat of Constitution, gaining a +20 circumstance bonus on one Constitution ability check. Alternatively, you can use this ability to apply a +20 circumstance bonus to your Constitution score for a number of hours equal to your mythic tier for the purpose of making Constitution checks against heat, cold, fatigue, and exhaustion.",
        ),
        power(
            "display_of_dexterity", "Display of Dexterity",
            "As a free action, you can expend one use of mythic power to attempt a feat of Dexterity, gaining a +20 circumstance bonus on one Dexterity-based skill check or Dexterity ability check.",
        ),
        power(
            "display_of_intelligence", "Display of Intelligence",
            "As a free action, you can expend one use of mythic power to attempt a feat of Intelligence, gaining a +20 circumstance bonus on one Intelligence-based skill check or Intelligence ability check.",
        ),
        power(
            "display_of_strength", "Display of Strength",
            "As a free action, you can expend one use of mythic power to attempt a feat of Strength, gaining a +20 circumstance bonus on one Strength-based skill check or Strength ability check. Alternatively, you can use this ability to apply a +20 circumstance bonus to your Strength score for a number of hours equal to your mythic tier for the purpose of determining your carrying capacity.",
        ),
        power(
            "display_of_wisdom", "Display of Wisdom",
            "As a free action, you can expend one use of mythic power to attempt a feat of Wisdom, gaining a +20 circumstance bonus on one Wisdom-based skill check or Wisdom ability check.",
        ),
        power(
            "extra_mythic_feat", "Extra Mythic Feat",
            "You gain an extra mythic feat. You can take this ability a number of times equal to half your mythic tier (minimum 1). Each time you do, you gain another mythic feat.",
        ),
        power(
            "extra_mythic_power", "Extra Mythic Power",
            "You can call upon your mythic power two additional times per day. You can select this ability up to three times.",
        ),
        power(
            "legendary_item", "Legendary Item",
            "You gain a legendary item. This item grants a number of abilities equal to your tier (maximum 3). At 3rd tier, you can select this ability again, increasing the maximum to six abilities and causing the item to become a lesser artifact. At 6th tier, you can select this ability again, increasing the maximum to 10 abilities; the item then becomes a greater artifact.",
        ),
        power(
            "longevity", "Longevity",
            "Upon taking this ability, you can no longer die from old age. If you have penalties to your physical ability scores due to aging, you no longer take those penalties. You still continue to age, and you gain all the benefits to your mental ability scores.",
        ),
        power(
            "mythic_craft", "Mythic Craft",
            "When you use the Craft skill to create an item, you double the progress each check provides. In addition, you can make an item masterwork simply by paying for the cost, and don't need to increase the time to create the item or attempt additional checks. Add your tier to any skill checks associated with making magic items.",
        ),
        power(
            "mythic_spellcasting", "Mythic Spellcasting",
            "You can learn a number of mythic spells equal to your tier and can expend mythic power when casting them to enhance the results. To select a mythic spell, you must be able to cast the non-mythic version or have it on your list of spells known. Every time you gain a new tier, you can select an additional mythic spell. You can take this ability up to three times. Each additional time you take it, you can select an additional number of spells equal to your tier and you gain one additional mythic spell whenever you gain a tier.",
        ),
        power(
            "mythic_sustenance", "Mythic Sustenance",
            "Your mythic power is enough to sustain you. You no longer need to eat, drink, or breathe to live. You're immune to inhaled poisons and any spell or effect that requires breathing, though you are still affected by any food or drink you intake.",
        ),
        power(
            "pierce_the_darkness", "Pierce the Darkness",
            "You gain permanent darkvision with a 60-foot range, as the universal monster ability. If you possess darkvision, the range increases by 60 feet.",
        ),
        power(
            "beyond_morality", "Beyond Morality",
            "You have no alignment. You can become a member of any class, even one with an alignment requirement, and can never lose your membership because of a change in alignment. If you violate the code of ethics of any of your classes, you might still lose access to certain features of such classes, subject to GM discretion. Attempts to detect your alignment don't return any results. If a class restricts you from casting spells with an alignment descriptor, you can cast such spells without restrictions or repercussions. If you're the target of a spell or effect that is based on alignment, you're treated as the most favorable alignment when determining the spell's effect on you. Any effects that alter alignment have no effect on you. If you lose this effect, you revert to your previous alignment.",
            minTier = 3,
        ),
        power(
            "divine_source", "Divine Source",
            "You can grant divine spells to those who follow your cause, allowing them to select you as their deity for the purposes of determining their spells and domains. Select two domains upon taking this ability. These domains must be alignment domains matching your alignment if possible, unless your alignment is neutral. You grant access to these domains as if you were a deity. Creatures that gain spells from you don't receive any spells per day of levels higher than your tier; they lose those spell slots. In addition, you can cast spells from domains you grant as long as their level is equal to or less than your tier. Each day as a spell-like ability, you can cast one spell of each level equal to or less than your tier (selecting from those available to you from your divine source domains). If you're a cleric or you venerate a deity, you may change your spell domains to those you grant others. At 6th tier and 9th tier, you can select this ability again, adding one domain and two subdomains to your list each time and adding their spells to the list of those that you can cast.",
            minTier = 3,
        ),
        power(
            "enhanced_ability", "Enhanced Ability",
            "You gain a permanent +2 bonus to one ability score of your choice. You can select this path ability up to six times. Each time you do, it must apply to a different ability score.",
            minTier = 3,
        ),
        power(
            "fearless", "Fearless",
            "Few things in the world still inspire fear in you. You are immune to all fear effects from non-mythic sources. Fear effects from mythic sources count as mythic for the purposes of this ability.",
            minTier = 3,
        ),
        power(
            "pure_body", "Pure Body",
            "Your body is so pure that you're immune to all non-mythic diseases and poisons. Diseases and poisons from mythic sources count as mythic for the purposes of this ability.",
            minTier = 3,
        ),
        power(
            "pure_destiny", "Pure Destiny",
            "Your mythic destiny is guided by providence. You're immune to all non-mythic curses and compulsions. Curses and compulsions from mythic sources count as mythic for the purposes of this ability.",
            minTier = 3,
        ),
        power(
            "pure_senses", "Pure Senses",
            "Your senses are extraordinarily keen. You're immune to blindness and deafness caused by non-mythic sources. Such effects from mythic sources count as mythic for the purposes of this ability.",
            minTier = 3,
        ),
        power(
            "sleepless", "Sleepless",
            "You no longer require sleep, don't become fatigued or exhausted from lack of sleep, and are immune to sleep effects. If you have abilities or class features that require rest before they can be regained, you can choose to regain them once per day by spending 1 hour in uninterrupted meditation.",
            minTier = 3,
        ),
        power(
            "ultimate_versatility", "Ultimate Versatility",
            "Once per day, you can temporarily change one decision made for one of your class features. This change lasts for a number of minutes equal to your tier. During this time, you're treated as if you had always had the new class feature. This doesn't affect any prepared spells or spells you have already cast. If the new ability is limited in its uses per day, you receive half the normal number of uses (minimum 1). When this ability ends, your previous choice returns with the same number of uses as before you used this ability. If you use this ability to change a class feature that grants access to spells, you lose access to any spells from the old choice but don't gain the ability to cast new spells; when the effect ends, the previous spells return. You can use this ability to change a feat or skill if you receive it from a class feature, but any other abilities that rely on the missing feat or skill as a prerequisite don't function while this ability is in effect.",
            minTier = 3,
        ),
        power(
            "unchanging", "Unchanging",
            "Your form is so stable that you become immune to non-mythic polymorph and petrification effects. Polymorph and petrification from mythic sources count as mythic for the purposes of this ability.",
            minTier = 3,
        ),
        power(
            "farwalker", "Farwalker",
            "The boundaries of the Material Plane mean little to you. You can plane shift once per day, using double your tier as your caster level. You can take this ability twice. When you take it a second time, you can use this ability three times per day.",
            minTier = 6,
        ),
        power(
            "mythic_presence", "Mythic Presence",
            "By expending one use of mythic power, you gain an effect similar to frightful presence, except that creatures are affected according to their tier (or rank, in the case of monsters) instead of their Hit Dice. Non-mythic creatures that fail their saves are panicked for 1 minute, and those that succeed are shaken for 1 minute. Creatures with a mythic tier or rank equal to or less than your tier are unaffected if they succeed, and are shaken for 1 minute if they fail. Creatures with a mythic tier or rank higher than yours are unaffected. The Will save against your mythic presence equals 10 + your tier + your Charisma modifier. This ability lasts for 1 minute and has a range of 30 feet.",
            minTier = 6,
        ),
        power(
            "mythic_sight", "Mythic Sight",
            "When you take this ability, you gain blindsense out to a range of 30 feet. You can take this ability twice. The second time you take it, you can see illusions and magical deceptions for what they truly are, as if using true seeing. This ability doesn't apply to illusions and magical effects that were cast by other mythic creatures or that are affecting other mythic creatures. If this ability is dispelled, you can resume it as a free action.",
            minTier = 6,
        ),
        power(
            "tongues", "Tongues",
            "You can understand and speak any language, as the tongues spell. If this ability is dispelled, you can resume it as a free action.",
            minTier = 6,
        ),
    )
}

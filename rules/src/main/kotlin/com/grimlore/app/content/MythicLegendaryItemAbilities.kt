package com.grimlore.app.content

import com.grimlore.app.model.LegendaryItemAbilityDef

/**
 * Mythic Adventures Chapter 5 legendary-item ability catalog (player-facing picks), plus
 * Mythic Minis 60 extras. Automatic base abilities (Legendary Power / Legendary Surge) are
 * always present on a bonded legendary item and do not consume ability slots.
 */
object MythicLegendaryItemAbilities {
    private fun ability(
        id: String,
        name: String,
        description: String,
        minTier: Int = 1,
        automatic: Boolean = false,
    ) = LegendaryItemAbilityDef(
        id = "legendary_$id",
        name = name,
        description = description,
        minTier = minTier,
        automatic = automatic,
    )

    val all: List<LegendaryItemAbilityDef> = listOf(
        ability(
            "power", "Legendary Power",
            "This item has a pool of legendary power with a number of uses equal to 2 + half your mythic tier (minimum 2). These uses refresh each day.",
            automatic = true,
        ),
        ability(
            "surge", "Legendary Surge",
            "As a free action, the item can expend one use of legendary power to add the result of your surge die to a roll made as part of using the item for its purpose (an attack with a weapon, a save while wearing armor, and so on).",
            automatic = true,
        ),
        ability(
            "eternal_bond", "Eternal Bond",
            "You are permanently bonded to this item. If it is destroyed, it reforms in 24 hours in your possession (or nearby if you are dead). Only you can use its legendary abilities.",
        ),
        ability(
            "mythic_bond", "Mythic Bond",
            "You can expend uses of this item's legendary power in place of your own mythic power to activate path abilities, mythic feats, and other mythic abilities that cost mythic power, as long as you are wearing or wielding the item.",
        ),
        ability(
            "intelligent", "Intelligent",
            "The item is an intelligent magic item (see the Core Rulebook). Its Ego score is 5 + twice your mythic tier, and its alignment matches yours. It has the standard senses of an intelligent item and can communicate with you telepathically while you wear or wield it.",
        ),
        ability(
            "undetectable", "Undetectable",
            "The item is constantly under the effect of nondetection (CL equal to 10 + your mythic tier). You can suppress or resume this ability as a free action.",
        ),
        ability(
            "unstoppable", "Unstoppable",
            "When you fail a saving throw while wearing or wielding this item, you can expend one use of legendary power as an immediate action to reroll the save. You must take the second result, even if it is worse.",
        ),
        ability(
            "returning", "Returning",
            "If this item is a weapon, it gains the returning special ability. If it is not a weapon, as a free action you can expend one use of legendary power to call it to your hand from up to 100 feet away if you have line of effect.",
        ),
        ability(
            "fearsome", "Fearsome",
            "When you confirm a critical hit with this weapon (or strike a foe while wearing this armor), you can expend one use of legendary power as a free action to demoralize that foe as if you had succeeded at an Intimidate check, adding your mythic tier as a bonus on the check.",
        ),
        ability(
            "fortification", "Fortification",
            "This armor or shield grants light fortification (25% chance to ignore critical hits and sneak attack). You can expend one use of legendary power as an immediate action when critically hit or sneak attacked to treat the fortification chance as 100% against that attack.",
        ),
        ability(
            "powerful", "Powerful",
            "The enhancement bonus of this weapon, armor, or shield increases by 1 (maximum +6). This ability can be selected more than once; its effects stack.",
        ),
        ability(
            "upgradable", "Upgradable",
            "You can improve this item as if you had the appropriate item creation feats, using your mythic tier as your caster level and paying only half the usual cost in gold and XP (if any).",
        ),
        ability(
            "everlasting", "Everlasting",
            "This item has unlimited charges if it is a charged item, or its daily-use abilities can be used one additional time per day per two mythic tiers you possess (minimum +1).",
        ),
        ability(
            "rejuvenating", "Rejuvenating",
            "Once per day when you rest for at least 8 hours while this item is in your possession, you regain a number of hit points equal to your mythic tier × your character level. You can expend one use of legendary power to use this ability after only 1 hour of rest.",
        ),
        ability(
            "relentless", "Relentless",
            "When you miss with an attack using this weapon, you can expend one use of legendary power as a free action to reroll the attack. You must take the second result.",
        ),
        ability(
            "flexible", "Flexible",
            "Once per day, you can reassign one non-automatic legendary ability on this item to a different legendary ability you qualify for. This takes 1 hour of concentration.",
        ),
        // Mythic Minis 60 extras (ids kept stable for any existing references).
        LegendaryItemAbilityDef(
            id = "mythic_minis_legendary_inestimable_beauty",
            name = "Inestimable Beauty",
            description = "Your item is a matchless masterwork. It gains the impervious quality as if it were a weapon with an enhancement bonus equal to one-half your mythic tier (minimum 1). When you wear or wield it you can use bardic performance (distraction or fascinate), using your mythic tier as your bard level (stacking with any bardic performance class levels). You can expend one use of the item's legendary power to use enthrall or hypnotic pattern (CL = HD + tier), or two uses for the mythic version.",
        ),
        LegendaryItemAbilityDef(
            id = "mythic_minis_legendary_mighty_servant",
            name = "Mighty Servant",
            description = "As a standard action, your legendary item can assume the form of a Small construct (Medium for 1 legendary power, Large for 2). It acts as an animated object of its size, is mythic, and its natural weapons overcome DR/epic. Build points equal half your tier (minimum 1); spend mythic power to increase them. Hardness increases by 2× tier and it gains 10 HP per tier. Requires intelligent legendary ability and minor/major artifact status.",
            minTier = 1,
        ),
        LegendaryItemAbilityDef(
            id = "mythic_minis_legendary_resonant_regalia",
            name = "Resonant Regalia",
            description = "At 3rd tier+, split legendary power with a second bonded item. Both gain this ability and share a resonant power that functions only when both are worn/wielded. Daily legendary power is shared (with +1 per item when worn together). Surge die increases while both are worn. At 6th tier+ a third item can join the set.",
            minTier = 3,
        ),
        LegendaryItemAbilityDef(
            id = "mythic_minis_legendary_soul_drinker",
            name = "Soul Drinker",
            description = "When this weapon reduces a creature below 0 hit points, the target is affected as death knell (CL = 2× tier). You gain the benefits only if the target's CR equals or exceeds your tier (stacking capped). Requires a weapon that is a minor or major artifact.",
        ),
        LegendaryItemAbilityDef(
            id = "mythic_minis_legendary_soul_safe",
            name = "Soul Safe",
            description = "Unless this item is destroyed, you cannot be permanently slain; your body reforms near the item in 24 hours if you are killed. You may expend legendary power to negate death effects or energy drain while wearing/wielding it. Requires Eternal Bond and minor/major artifact status. This is a persistent ability.",
        ),
    )
}

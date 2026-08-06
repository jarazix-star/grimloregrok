package com.grimlore.app.content

import com.grimlore.app.model.MythicSpellDef

/**
 * Mythic Magic: Core Spells - manual apostrophe-header pass for Core spell ids whose PDF
 * headers use curly apostrophes (Owl's Wisdom, Mage's *, Summon Nature's Ally I-IX).
 * Mage's Disjunction is listed in the book's class tables but has no body entry in the PDF
 * (no page number in the 9th-level index) and is deliberately omitted rather than invented.
 */
object MythicMagicCoreSpellsApostrophe {
    val all = listOf(
        MythicSpellDef(
            "owls_wisdom",
            "Your target gains a bonus to Wisdom checks equal to half your mythic tier, and once during the spell's duration the target can elect to reroll a Wisdom-based skill check or Will save. This reroll must be used immediately after the result of the first roll is determined, and the reroll must be used even if it is worse than the original roll.",
            "If you expend two uses of mythic power, the target gains a +6 enhancement bonus to its Wisdom score rather than +4.",
            6,
        ),
        MythicSpellDef(
            "owls_wisdom_mass",
            "As mythic owl's wisdom, but affecting one creature per level, no two of which can be more than 30 ft. apart.",
        ),
        MythicSpellDef(
            "mages_faithful_hound",
            "A mythic mage's faithful hound sees with true seeing while on guard. When it attacks, it adds your mythic tier to its attack roll and deals 2d10+3 points of damage. When it hits, it can attempt a drag combat maneuver as a free action that does not provoke attacks of opportunity. It uses your caster level plus your mythic tier plus your ability modifier in your primary casting ability score to determine its CMB for this maneuver. If the maneuver succeeds, it drags its target in a random direction away from the location it was set to guard and then immediately returns to its guard position.",
        ),
        MythicSpellDef(
            "mages_lucubration",
            "You instantly prepare any one spell of 6th level or lower that you have used during the past 24 hours. Alternatively, you can instantly prepare any spell you know whose level does not exceed one-half your mythic tier, even if you have not used that spell. A spell you prepare with mythic mage's lucubration is treated as if prepared with the Eschew Materials feat.",
        ),
        MythicSpellDef(
            "mages_magnificent_mansion",
            "Extend the duration to one day per level, and the mansion creates sufficient food and drink to supply 20 creatures per caster level for as long as they remain within the mythic mage's magnificent mansion.",
            "If you expend two uses of mythic power, the mythic mage's magnificent mansion contains a one-way window looking back at the location where the spell is cast, allowing anyone inside the mansion to observe that location as if using clairaudience/clairvoyance.",
        ),
        MythicSpellDef(
            "mages_private_sanctum",
            "You may choose to make the boundary of the spell invisible, allowing vision into the mythic mage's private sanctum but masking the presence of the spell to ordinary observation and rendering its magical aura undetectable by non-mythic effects. You may affect the normal area while extending the duration by a number of days equal to your mythic tier.",
            "If you expend two uses of mythic power, you increase the area to one 100-foot cube per caster level.",
        ),
        MythicSpellDef(
            "mages_sword",
            "The damage dealt increases to 4d10 plus the weapon's enhancement bonus. In addition, for every 3 mythic tiers you possess you can increase the enhancement bonus of your mythic mage's sword by +1, or you may choose one or more of the following special weapon properties to add to your mythic mage's sword: corrosive, corrosive burst, flaming, flaming burst, frost, icy burst, keen, shock, shocking burst, speed, thundering, or wounding.",
        ),
        MythicSpellDef(
            "summon_natures_ally_i",
            "The creatures you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can summon creatures with the young or giant simple template, treating them as creatures on the summon nature's ally creature list one level lower (young template) or higher (giant template) than normal.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "summon_natures_ally_ii",
            "The creatures you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can summon creatures with the young or giant simple template, treating them as creatures on the summon nature's ally creature list one level lower (young template) or higher (giant template) than normal.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "summon_natures_ally_iii",
            "The creatures you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can summon creatures with the young or giant simple template, treating them as creatures on the summon nature's ally creature list one level lower (young template) or higher (giant template) than normal.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "summon_natures_ally_iv",
            "The creatures you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can summon creatures with the young or giant simple template, treating them as creatures on the summon nature's ally creature list one level lower (young template) or higher (giant template) than normal.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "summon_natures_ally_v",
            "The creatures you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can summon creatures with the young or giant simple template, treating them as creatures on the summon nature's ally creature list one level lower (young template) or higher (giant template) than normal.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "summon_natures_ally_vi",
            "The creatures you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can summon creatures with the young or giant simple template, treating them as creatures on the summon nature's ally creature list one level lower (young template) or higher (giant template) than normal.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "summon_natures_ally_vii",
            "The creatures you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can summon creatures with the young or giant simple template, treating them as creatures on the summon nature's ally creature list one level lower (young template) or higher (giant template) than normal.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "summon_natures_ally_viii",
            "The creatures you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can summon creatures with the young or giant simple template, treating them as creatures on the summon nature's ally creature list one level lower (young template) or higher (giant template) than normal.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
        MythicSpellDef(
            "summon_natures_ally_ix",
            "The creatures you summon are considered mythic creatures and gain one use of mythic power and the surge ability, which they can use to add 1d6 to a single die roll. Your summoned monsters gain no other mythic abilities. In addition, you can summon creatures with the young or giant simple template, treating them as creatures on the summon nature's ally creature list one level lower (young template) or higher (giant template) than normal.",
            "If you expend two uses of mythic power, you can add the agile, invincible, or savage mythic simple template to creatures you summon with this spell. These templates are described in the Mythic Monster Advancement section of Chapter 6 in Pathfinder Roleplaying Game Mythic Adventures.",
            6,
        ),
    )
}

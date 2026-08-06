package com.grimlore.app.content

import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType

/** Mythic Character Codex Chapter 3 "Mythic Feats" - the D section (p. 149-154). See
 * MythicCodexFeatsAB.kt for the file-level discipline note. */
object MythicCodexFeatsD {
    private fun mythic(id: String, name: String, benefit: String) = FeatDef(
        id = "mythic_codex_feat_$id",
        name = "$name (Mythic)",
        types = setOf(FeatType.MYTHIC),
        benefit = benefit,
    )

    val all = listOf(
        mythic("darkness_trick", "Darkness Trick", "Requires Darkness Trick. Illumination-linked weapon abilities (flaming, brilliant energy, etc.) still work with the weapon's light inactive, just shedding no light. Expend one use of mythic power to instead make it radiate darkness (light level down one step in a 20-foot radius, treated as a 0-level spell, lasting until you end it). Whenever you activate the weapon's light, expend one use of mythic power as a free action to flash bright light, forcing a Fortitude save (DC 10 + tier + Charisma modifier) on everyone within 30 feet or be dazzled for 1 minute."),
        mythic("dazing_fist", "Dazing Fist", "Requires Dazing Fist. Its DC increases by half your tier, and it's usable multiple times per round. As a free action, expend one use of mythic power to use it without spending a daily use."),
        mythic("deadhand_initiate", "Deadhand Initiate", "Requires Deadhand Initiate. Using Deadhand Style, succeeding a fear save lets you expend one use of mythic power to redirect that fear effect back at its source (which still gets its own save/SR, plus +4 if it's a mythic creature)."),
        mythic("deadhand_master", "Deadhand Master", "Requires Deadhand Master. Inflicting negative levels with it, you can expend one use of mythic power alongside the normal ki cost: the target must succeed a Fortitude save (DC 10 + half HD + Wisdom modifier) or those negative levels become permanent (still applying temporarily either way, still needing its normal later save). You gain 5 temporary hit points whenever you inflict negative levels this way."),
        mythic("deadhand_style", "Deadhand Style", "Requires Deadhand Style. Spending ki to empower an unarmed strike, expend one use of mythic power to make targets that fail their save by 5+ frightened instead of shaken."),
        mythic("deadly_trap", "Deadly Trap", "Requires Deadly Trap. An attack-roll trap that confirms a critical hit instantly kills the non-mythic creature it damaged most."),
        mythic("deep_diver", "Deep Diver", "Requires Deep Diver. Take minimum falling damage diving into water. Underwater sight distance doubles, and a downward (45°+) swim move covers double distance. Expend one use of mythic power as a swift action for 1 hour of immunity to pressure damage and automatic success on breath-holding Constitution checks."),
        mythic("deft_catcher", "Deft Catcher", "Requires Deft Catcher. Usable as a free action whenever you'd drop an item; as an immediate action, add your tier to the Sleight of Hand check. Usable even panicked/stunned/unconscious/etc. (DC +10 in that case). Failing the check by 10+ lets you expend one use of mythic power as a free action to avoid falling prone anyway."),
        mythic("delay_blast", "Delay Blast", "Requires Delay Blast. Trigger a 1-5-round delayed blast as a swift action instead of standard; triggering it as a standard action instead lets you re-choose its targets/infusions/shape/origin point (not its total burn cost). Add your tier to the dispel DC while delayed. Expend one use of mythic power when delaying it to extend the delay up to your tier in hours."),
        mythic("desert_dweller", "Desert Dweller", "Requires Desert Dweller. Treat hot environments as one step less severe. Add half your tier to its bonuses. After failing a thirst Constitution check, expend one use of mythic power to succeed automatically instead."),
        mythic("disable_dweomer", "Disable Dweomer", "Requires Disable Dweomer. Add half your tier to its Disable Device bonus (your full tier, plus a 1d4-round attempt instead of 2d4, for one use of mythic power)."),
        mythic("disciplinary_devotee", "Disciplinary Devotee", "Requires Disciplinary Devotee. Its bonus increases to +2. Expend one use of mythic power to add a third your tier (min 1) more and boost your discipline spells' save DCs for 1 minute."),
        mythic("disconcerting_knowledge", "Disconcerting Knowledge", "Requires Disconcerting Knowledge. Usable against any base CR (not just CR 2+). Demoralizing, roll both Intimidate and the matching Knowledge check and use the higher; if both succeed, treat the result as 5 higher."),
        mythic("disheartening_display", "Disheartening Display", "Requires Disheartening Display. Expend one use of mythic power to affect an already-affected (non-cowering) creature again within the same 24 hours, bypassing the normal once-per-24-hours limit."),
        mythic("disrupting_fist", "Disrupting Fist", "Requires Disrupting Fist. Destroying undead you strike with it costs only one use of channel energy. As a swift action, expend one use of mythic power to wreathe yourself in anti-undead energy, dealing an extra 1d6 damage to undead with unarmed strikes for 1 minute."),
        mythic("distant_delivery", "Distant Delivery", "Requires Distant Delivery. Your phantom's touch-spell delivery range increases by 5 feet per tier."),
        mythic("distracting_charge", "Distracting Charge", "Requires Distracting Charge. Add half your tier to its bonus."),
        mythic("diva_advance", "Diva Advance", "Requires Diva Advance. Feint one creature as a free action (once per round) while maintaining a performance. Expend one use of mythic power to add half your tier on weapon attacks against creatures you've feinted this way during the current performance."),
        mythic("diva_strike", "Diva Strike", "Requires Diva Strike. Add your tier to your Charisma for its bonus damage. Feint as a swift action while performing. Expend one use of mythic power to add half your tier on weapon attacks against feinted targets during the current performance."),
        mythic("diva_style", "Diva Style", "Requires Diva Style. Gain +2 on Perform checks to feint in combat. Expend one use of mythic power (declared before rolling) to treat such a Perform check as a natural 20."),
        mythic("divine_protection", "Divine Protection", "Requires Divine Protection. Usable a number of extra times per day equal to your tier, each application covering all saves until your next turn ends. If your Charisma is already added to all saves (e.g. divine grace), instead gain +1 on a save each use."),
        mythic("draining_strike", "Draining Strike", "Requires Draining Strike. Its DC increases by half your tier, and it's usable multiple times per round. As a free action, expend one use of mythic power to use it without spending a daily use."),
        mythic("drunkards_recovery", "Drunkard's Recovery", "Requires Drunkard's Recovery. Given a sip of alcohol while dying, heal hp equal to your surge die plus your Constitution modifier and gain one chosen benefit of polypurpose panacea. Administering a drink to an ally as a standard action, expend one use of mythic power to extend the feat's benefit to them for that drink. Expend one use of mythic power on any drink for the effect of lesser restoration, or on a conjuration (healing) spell cast on you after drinking to make it apply as its mythic version - usable even unconscious or otherwise unable to act, and without needing to be dying."),
        mythic("dual_enhancement", "Dual Enhancement", "Requires Dual Enhancement. Expend one use of mythic power to apply weapon special abilities to the second weapon (or double weapon head) at no extra cost."),
        mythic("dueling_cape_deed", "Dueling Cape Deed", "Requires Dueling Cape Deed. Expend one use of mythic power instead of 1 panache to entangle a foe with your cape, increasing the entangled penalties and concentration DC by half your tier; the cape's hit points also increase by your tier."),
    )
}

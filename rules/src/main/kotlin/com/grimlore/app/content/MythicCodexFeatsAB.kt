package com.grimlore.app.content

import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType

/**
 * Mythic Character Codex (Legendary Games, 2019), Chapter 3 "Mythic Feats" (p. 128-239) -
 * mythic versions of feats from across the whole Pathfinder catalog (Core plus every
    * sourcebook), organized alphabetically. Only entries whose non-mythic prerequisite feat
 * already exists in Grimlore's feat database (verified by name against `rules.feats` before
    * authoring) are included - the book covers a huge number of 3rd-party/late-sourcebook feats
 * Grimlore hasn't ingested, deliberately left out rather than creating orphaned data, same
 * discipline as `MythicFeats.kt`/`MythicSpells2.kt`. This file covers A-B; later letters live
 * in their own files given the sheer size of this chapter (~120 pages, ~500+ entries total).
 */
object MythicCodexFeatsAB {
    private fun mythic(id: String, name: String, benefit: String) = FeatDef(
        id = "mythic_codex_feat_$id",
        name = "$name (Mythic)",
        types = setOf(FeatType.MYTHIC),
        benefit = benefit,
    )

    val all = listOf(
        mythic("aberrant_tumor", "Aberrant Tumor", "Requires Aberrant Tumor. You may select any familiar allowed to wizards (even Small and vermin) as your tumor familiar, which also gains one alchemist discovery (bitter pill, chameleon, deadly excretions, nauseating flesh, preserve organs, tentacle, vestigial arm, or wings, limited by your equivalent alchemist level); you gain the discovery's benefits in place of the tumor familiar while it's attached."),
        mythic("absorb_spirit", "Absorb Spirit", "Requires Absorb Spirit. You gain your tier on Will saves/Constitution checks from this feat. Succeeding the daily Constitution check while harboring a haunt/incorporeal undead's essence costs no Constitution/Wisdom damage instead of 1 each; three straight successes reduce the check to weekly for that spirit. You can also use this on any incorporeal undead at 0 hp within 30 feet (not just ones with rejuvenation) - doing so destroys it if you ever release its essence."),
        mythic("acrobatic_spellcaster", "Acrobatic Spellcaster", "Requires Acrobatic Spellcaster. You can substitute an Acrobatics check for a defensive-casting concentration check (declared before rolling). Casting a spell with a casting time of 1 standard action or more, you can expend one use of mythic power to move up to your speed as part of that action."),
        mythic("agent_of_fear", "Agent of Fear", "Requires Agent of Fear. The save bonus a repeat target gains against your frightening/stunning appearance is capped at +4. As a swift action, expend one use of mythic power to reset that bonus to +0 for one creature within 60 feet, treating it as no longer alert to you for those class features if it currently can't detect you."),
        mythic("agile_maiden", "Agile Maiden", "Requires Agile Maiden. You may treat your special plate as light, medium, or heavy armor (whichever benefits a given class feature, like evasion or nimble) while still counting as heavy armor for all other purposes."),
        mythic("alter_binary_mindscape", "Alter Binary Mindscape", "Requires Alter Binary Mindscape. Your opponent's defensive manifestations cost 2 additional (wasted) manifestation points, and other manifestations cost 1 additional wasted point. When an opponent's offensive manifestation would blind/confuse/daze/entangle/nauseate/shake you, you can spend manifestation points equal to that manifestation's cost as an immediate action to negate it."),
        mythic("amateur_investigator", "Amateur Investigator", "Requires Amateur Investigator. You gain an investigator talent (meeting its prerequisites using your character level as investigator level; an ability needing a resource/feature you lack is inert until you gain it). Special: gaining the inspiration class feature lets you trade this for Mythic Extra Inspiration or Mythic Extra Investigator Talent."),
        mythic("ambush_awareness", "Ambush Awareness", "Requires Ambush Awareness. When benefiting from Ambush Awareness, you may expend one use of mythic power to take any single action instead of a total defense action."),
        mythic("ancestral_enmity", "Ancestral Enmity", "Requires Ancestral Enmity. Your ancestral enmity bonus increases by +2, and now also applies to damage rolls and AC."),
        mythic("animal_call", "Animal Call", "Requires Animal Call. Add your tier to the Animal Call Bluff check; on success, expend one use of mythic power to attract every animal of that species within 100 feet and make them friendly to you (not your allies)."),
        mythic("animal_disguise", "Animal Disguise", "Requires Animal Disguise. A number of times per day equal to 3 + your tier, you can actually assume the disguised animal's form as polymorph (a supernatural ability), each use lasting 1 minute per character level."),
        mythic("animal_ferocity", "Animal Ferocity", "Requires Animal Ferocity. Benefiting from Animal Ferocity, expend one or more uses of mythic power as part of an attack roll for a +5 bonus per use expended."),
        mythic("animal_soul", "Animal Soul", "Requires Animal Soul. Spells/effects for animals, animal companions, or special mounts can affect you, and effects for your creature type can affect your animal companion even outside its normal type restrictions. Expend one use of mythic power to let your companion benefit from a racial/class effect that modifies spells cast only on you."),
        mythic("anticipate_dodge", "Anticipate Dodge", "Requires Anticipate Dodge. You know the target's dodge bonus. Add half your tier to all bonuses the feat grants."),
        mythic("aquatic_combatant", "Aquatic Combatant", "Requires Aquatic Combatant. Any round you make a melee attack, you have a swim speed equal to your base speed (attack before or after moving), compatible with movement-affecting feats like Spring Attack."),
        mythic("aquatic_spell", "Aquatic Spell", "Requires Aquatic Spell. Expend one use of mythic power to cast a spell as an aquatic spell without preparing it in advance, extra casting time, or a higher spell slot."),
        mythic("apocalyptic_spell", "Apocalyptic Spell", "Requires Apocalyptic Spell. Add half your tier to the spell's Climb/Fly/Swim penalties in its area, and your tier to the duration of its difficult-terrain/skill penalties. Expend one use of mythic power to have the terrain spawn a hostile monster fitting the terrain that attacks anyone present (roll on that terrain's casual encounter table)."),
        mythic("archon_diversion", "Archon Diversion", "Requires Archon Diversion. Divert two attacks per round while using Archon Style; expend one use of mythic power to add half your tier to that number (allies still only get one attack of opportunity each per round from Archon Diversion/Justice)."),
        mythic("archon_justice", "Archon Justice", "Requires Archon Justice. Activate the AC-bonus effect as a free action once per round (not stackable with also using it as a swift/move action). Expend one use of mythic power to grant allies making an attack of opportunity against a diverted foe a bonus equal to half your tier."),
        mythic("archon_style", "Archon Style", "Requires Archon Style. Choose to ignore the feat's AC penalty, or increase adjacent allies' dodge bonus by +2, at the start of your round or when assuming the style."),
        mythic("arctic_adaptation", "Arctic Adaptation", "Requires Arctic Adaptation. Add half your tier to all of the feat's bonuses; treat cold environments as two steps less severe. Dying from non-magical cold, you can spend uses of mythic power to instead fall into deep slumber, surviving cold/starvation/thirst/suffocation for decades equal to uses spent - waking unharmed if warmed in time, or dying if the time runs out."),
        mythic("aura_flare", "Aura Flare", "Requires Aura Flare. You can flare your aura more than once daily by expending mythic power (1 use the 2nd time, +1 more each subsequent time). It now affects all non-evil (negative channeling) or non-good (positive channeling) creatures; true-neutral targets get +4 on their save and half duration (min 1 round, rounded down). With a strong aura, a failed Fortitude save now causes exhaustion instead of fatigue (still 1d4 rounds)."),
        mythic("authoritative_spell", "Authoritative Spell", "Requires Authoritative Spell. The target can't perform the restricted action type for rounds equal to your tier. Alternatively, extend a save to other creatures within 30 feet of the target - a failure blocks the same action type until their next turn without applying the base spell's other effects."),
        mythic("awesome_charge", "Awesome Charge", "Requires Awesome Charge. Your charge target is affected as Mythic Awesome Blow; if you already have that feat, the knockback distance doubles and the stun duration doubles."),
        mythic("barroom_brawler", "Barroom Brawler", "Requires Barroom Brawler. Your character level counts as both fighter and monk level for the feat's temporary bonus feat. At 8th tier gain two combat feats at once with it; at 10th tier, three."),
        mythic("battle_cry", "Battle Cry", "Requires Battle Cry. The bonuses your battle cry grants double. Extend the effect by 1 additional minute per use of mythic power spent."),
        mythic("beast_hunter", "Beast Hunter", "Requires Beast Hunter. Add half your tier to all of its bonuses. Expend one use of mythic power to add your tier again to its insight bonus for one round of attacks. Special: takeable multiple times, each adding another favored terrain."),
        mythic("befuddling_strike", "Befuddling Strike", "Requires Befuddling Strike. Its DC increases by half your tier, and it's usable multiple times per round. As a free action, expend one use of mythic power to use it without spending a daily use."),
    )
}

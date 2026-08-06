package com.grimlore.app.content

import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType

/** Mythic Character Codex Chapter 3 "Mythic Feats" - continuation of the B section (Betrayal
    * Sense through But a Scratch). See MythicCodexFeatsAB.kt for the file-level discipline note. */
object MythicCodexFeatsAB2 {
    private fun mythic(id: String, name: String, benefit: String) = FeatDef(
        id = "mythic_codex_feat_$id",
        name = "$name (Mythic)",
        types = setOf(FeatType.MYTHIC),
        benefit = benefit,
    )

    val all = listOf(
        mythic("betrayal_sense", "Betrayal Sense", "Requires Betrayal Sense. You automatically get a Perception check to pierce a disguised creature's disguise, and a Sense Motive check to learn of an intended surprise attack against you (the GM may roll these secretly). If both you and an opponent could act in a surprise round, expend one use of mythic power to prevent all opponents of a lower tier from acting in it."),
        mythic("blasting_charge", "Blasting Charge", "Requires Blasting Charge. Add your tier to the feat's bonus damage; expend one use of mythic power to double that added damage instead of adding it once."),
        mythic("blazing_aura", "Blazing Aura", "Requires Blazing Aura. Your fire aura lasts rounds equal to your tier; a successful melee attacker takes 2d6 + your Knowledge (planes) ranks in fire damage. Activating it is a move action (or a swift action with 9+ Knowledge (planes) ranks)."),
        mythic("blessed_striker", "Blessed Striker", "Requires Blessed Striker. All your attacks count as both magic and epic for overcoming damage reduction."),
        mythic("blissful_spell", "Blissful Spell", "Requires Blissful Spell. A creature hit by (or failing its save against) an offensive mythic blissful spell loses all beneficial rage/raging song/rage power effects; a beneficial blissful spell instead dispels an ongoing negative emotion effect."),
        mythic("blood_spurt", "Blood Spurt", "Requires Blood Spurt. Your blood spray can hit a 15-foot cone (30 feet for one use of mythic power) from a square adjacent to you instead of a single creature (including a bleed-inflicting melee attacker in the area); ranged bleed attacks now trigger it too, targetable at anyone adjacent to you. You can inflict 1d6 non-bleed self-damage instead of 1 bleed damage to trigger it."),
        mythic("blooded_arcane_strike", "Blooded Arcane Strike", "Requires Blooded Arcane Strike. Using Arcane Strike or Mythic Arcane Strike while bloodraging makes its effects linger for half your tier in rounds after the bloodrage ends."),
        mythic("blustering_bluff", "Blustering Bluff", "Requires Blustering Bluff. Reduce the impossible-lie Bluff penalty by an additional 5. A successfully bluffed creature no longer automatically catches on after 1d6×10 minutes - only when presented with contradicting evidence or claims (even a mere suggestion suffices)."),
        mythic("bookish_rogue", "Bookish Rogue", "Requires Bookish Rogue. Studying a spellbook, swap a spell known via minor/major magic for a sorcerer/wizard spell of a level up to your tier, or a cleric/oracle spell up to half your tier, from that spellbook (permanent until changed again)."),
        mythic("boon_companion", "Boon Companion", "Requires Boon Companion. Use your character level as your effective druid level for one companion/familiar's ability calculations (choose which if applied to more than one; a replacement creature can inherit it). Special: selectable once per non-mythic Boon Companion taken, each applying to a different companion."),
        mythic("branch_pounce", "Branch Pounce", "Requires Branch Pounce. Charging by jumping down, deal falling damage plus an immediate trip attempt (+1 CMB per 10 feet fallen); treat your fall as 10 feet shorter, +10 more per tier. On a miss, expend one use of mythic power to avoid falling prone and reduce falling damage by 1d6 per tier."),
        mythic("brilliant_planner", "Brilliant Planner", "Requires Brilliant Planner. Your brilliant-plan fund can hold up to 500 gp per character level; enacting the plan takes a full-round action instead of 10 minutes. Expend one use of mythic power plus 10 gp from the fund to incorporate up to 8 hours of unskilled hired labor into the plan (if a plausible time frame exists since your last refill)."),
        mythic("brilliant_spell_preparation", "Brilliant Spell Preparation", "Requires Brilliant Spell Preparation. Preparing into its open slots is a move action, for any spell level you can cast (not just the normal cap). Expending one use of mythic power when preparing spells lets you leave one slot open per level you can cast instead of just one total; using Recuperation to regain slots converts those open slots back to normal unless you spend another use of mythic power."),
        mythic("brutal_coup_de_grace", "Brutal Coup de Grace", "Requires Brutal Coup de Grace. Non-mythic targets failing their Will save (or mythic targets failing by 5+) become frightened for 1 minute instead of shaken. Killing a mythic target with a coup de grace using the chosen weapon regains one use of mythic power (capped at your tier per day)."),
        mythic("brute_assault", "Brute Assault", "Requires Brute Assault. Its Strength damage increases to 1d8+1 (1d3 on a successful Fortitude save). Using Brute Style, knocking a foe prone via overrun/trip lets you expend one use of mythic power to cripple its legs: standing up requires an Acrobatics or Strength check (DC 10 + your BAB) or it falls prone again (each fall/st and potentially provoking)."),
        mythic("brute_stomp", "Brute Stomp", "Requires Brute Stomp. A Brute Stomp bonus attack's unarmed strike gains increased critical threat range equal to a third your tier (rounded down, min 1), not stacking with other threat-range increases."),
        mythic("brute_style", "Brute Style", "Requires Brute Style. Using Brute Style, a successful unarmed strike against a prone creature deals an extra 1d6 damage."),
        mythic("bully_breed", "Bully Breed", "Requires Bully Breed. The first time each round your animal companion damages a creature in a full attack, expend one use of mythic power to let it demoralize that foe via Intimidate as a swift action (+your tier); it also gets +half your tier on other demoralize attempts, and its aid another on your Intimidate checks (demoralize or otherwise) grants +4 instead of +2."),
        mythic("but_a_scratch", "But a Scratch", "Requires But a Scratch. Usable against ranged critical hits too, with the Bluff DC reduced by 1 per 10 feet of attacker distance. A successfully shaken target's duration increases by 1 round per 2 tiers - but a further critical hit, or any hit dealing more than a fifth of your max hp, ends the effect early."),
    )
}

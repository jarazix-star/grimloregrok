package com.grimlore.app.content

import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef

/** Phrenic amplifications + major amplifications for the Psychic (OA). */
object PsychicAmplifications {
    const val POOL = "psychic_phrenic_amplification"
    const val MAJOR_POOL = "psychic_major_amplification"
    const val SELECTION = "psychic_phrenic_amplification_choice"

    private fun amp(id: String, name: String, description: String, minLevel: Int = 1) =
        SelectableOptionDef(
            id = id,
            poolId = POOL,
            name = name,
            description = description,
            prerequisites = if (minLevel > 1) listOf(Prerequisite.HasClassLevel("psychic", minLevel)) else emptyList(),
        )

    private fun major(id: String, name: String, description: String, minLevel: Int = 11) =
        SelectableOptionDef(
            id = id,
            poolId = MAJOR_POOL,
            name = name,
            description = description,
            prerequisites = listOf(Prerequisite.HasClassLevel("psychic", minLevel)),
        )

    val ordinary: List<SelectableOptionDef> = listOf(
        amp("psychic_amp_biokinetic_healing", "Biokinetic Healing", "When casting a linked transmutation spell, spend 1 phrenic point to regain 2 HP per level of the linked spell."),
        amp("psychic_amp_complex_countermeasure", "Complex Countermeasure", "Spend 1 point to +2 (or 2 points for +4) on DCs of concentration/CL checks enemies attempt vs the linked spell (dispel, identify, etc.)."),
        amp("psychic_amp_conjured_armor", "Conjured Armor", "Spend 1 point: summoned/called creature gains +2 deflection AC (scales to +3 at 8th, +4 at 15th). Conjuration (summoning/calling) only."),
        amp("psychic_amp_defensive_prognostication", "Defensive Prognostication", "Spend 1 point with a divination for +2 insight AC for rounds = spell level (2 points for +4). Divination only."),
        amp("psychic_amp_dragons_breath_focus", "Dragon's Breath Focus", "Spend 2 points to change a linked line/burst spell into a 30-ft cone breath from your mouth."),
        amp("psychic_amp_focused_force", "Focused Force", "Spend 1 point to step up force damage die size on a force-damage spell (d4→d6→d8→d10→d12). Force damage only."),
        amp("psychic_amp_intense_focus", "Intense Focus", "Spend 1 point for +2 on concentration checks for the linked spell (2 points for +4)."),
        amp("psychic_amp_minds_eye", "Mind's Eye", "Spend 2 points for +4 insight on a ranged attack roll with a spell; +1 more point to ignore cover (not total cover)."),
        amp("psychic_amp_mindshield", "Mindshield", "Spend 1 point to give one linked-spell target +2 morale Will for 1 rd/level (max 10); 2 points for +4. Can pay per additional target."),
        amp("psychic_amp_mindtouch", "Mindtouch", "Spend 1 point to detect surface thoughts of a target hit/failed save by the linked spell (as detect thoughts 3rd round). +1 point per extra target."),
        amp("psychic_amp_ongoing_defense", "Ongoing Defense", "Spend 1 point when casting intellect fortress, mental barrier, thought shield, or tower of iron will to extend duration by 1 round."),
        amp("psychic_amp_overpowering_mind", "Overpowering Mind", "Spend 2 points for +1 Will DC on a mind-affecting Will spell (4 for +2 at 8th; 6 for +3 at 15th)."),
        amp("psychic_amp_perfect_body", "Perfect Body", "Spend 1 point with a linked transmutation to gain +2 on your next Fort or Reflex save."),
        amp("psychic_amp_phrenic_strike", "Phrenic Strike", "While you have ≥1 phrenic point, deliver a touch spell with an unarmed strike instead of a touch attack."),
        amp("psychic_amp_psychic_defense", "Psychic Defense", "Spend 1 point with a linked spell during a social encounter for +4 on your next Bluff, Diplomacy, Intimidate, or Sense Motive check."),
        amp("psychic_amp_psychofeedback", "Psychofeedback", "Spend 2 points to sacrifice a linked 2nd+ spell for +1 enhancement to Str, Dex, or Con per spell level for 1 min/level."),
        amp("psychic_amp_relentless_casting", "Relentless Casting", "Spend 1 point to roll twice on CL checks to overcome SR for the linked spell and take the better."),
        amp("psychic_amp_telempathic_restoration", "Telempathic Restoration", "When casting telepathic bond, spend 1 point to transfer dazed/frightened/panicked/shaken/stunned from a bond target to yourself."),
        amp("psychic_amp_transfer_fear", "Transfer Fear", "When you successfully affect a target with fear, spend 1 point to remove a fear effect from yourself or a telepathic ally."),
        amp("psychic_amp_undercast_surge", "Undercast Surge", "When undercasting, spend 2 points per spell level increased to cast a higher known version using a lower slot. Undercast spells only."),
        amp("psychic_amp_whisper_of_ancients", "Whisper of Ancients", "Spend 1 point with a linked divination for +2 on associated skill checks (2 points for +4)."),
        amp("psychic_amp_will_of_the_dead", "Will of the Dead", "Spend 2 points so a mind-affecting linked spell can affect undead (including mindless). Mind-affecting only."),
    )

    val major: List<SelectableOptionDef> = listOf(
        major("psychic_major_deflection_field", "Deflection Field", "Spend 2 points when casting a spell that grants you deflection AC: auto-reflect the first ranged miss while the spell lasts (original attack + CL circumstance)."),
        major("psychic_major_dispelling_pulse", "Dispelling Pulse", "Spend 3 points: target hit/failed save is also targeted by dispel magic (spell level ≤ linked)."),
        major("psychic_major_dual_amplification", "Dual Amplification", "Spend 1 + full cost of two amplifications to apply both to the same linked spell."),
        major("psychic_major_mimic_metamagic", "Mimic Metamagic", "Choose two metamagic feats. Spend 2× level increase to apply one without raising slot/cast time. Selectable multiple times (two more feats each)."),
        major("psychic_major_space_rending_spell", "Space-Rending Spell", "Spend points to teleport 10 ft per point (as dimension door) when casting; max points = linked spell level."),
        major("psychic_major_subordinate_spell", "Subordinate Spell", "With a ≥5th-level ≥standard-action linked spell, spend 3+2×sub level to also cast a self-only subordinate spell (≤ linked−5)."),
        major("psychic_major_synaptic_shock", "Synaptic Shock", "Spend 1+ points with a mind-affecting multi-target spell to confuse a target for 1 round after (or immediately on successful save)."),
        major("psychic_major_telepathic_targeting", "Telepathic Targeting", "Spend 2 points to target a telepathic-contact creature with a mind-affecting spell of touch+ range even out of normal range."),
        major("psychic_major_turning_shield", "Turning Shield", "Spend points equal to linked spell level to gain spell turning for 1 rd/level (levels turned = linked spell level)."),
    )

    val all: List<SelectableOptionDef> = ordinary + major

    val features: List<ClassFeatureDef> = listOf(
        ClassFeatureDef(
            id = "psychic_phrenic_amplification",
            name = "Phrenic Amplification",
            description = "Learn one phrenic amplification at 1st, 3rd, and every 4 levels thereafter (7/11/15/19). " +
                "Activate at most one amplification when casting a psychic spell by spending phrenic points. " +
                "Selection pool: psychic_phrenic_amplification (major pool also available from 11th).",
        ),
        ClassFeatureDef(
            id = "psychic_major_amplifications",
            name = "Major Amplifications",
            description = "From 11th level, you may select major amplifications in place of ordinary phrenic amplifications.",
        ),
    )
}

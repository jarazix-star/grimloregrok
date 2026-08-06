package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef

/**
 * Mesmerist tricks and bold stare improvements (Occult Adventures).
 * PCGen: Mesmerist Trick Choice / bold stare categories.
 * d20pfsrd: occult-classes/mesmerist
 */
object MesmeristOptions {
    const val TRICK_POOL = "mesmerist_trick"
    const val TRICK_SELECTION = "mesmerist_trick_choice"
    const val BOLD_STARE_POOL = "mesmerist_bold_stare"
    const val BOLD_STARE_SELECTION = "mesmerist_bold_stare_choice"
    const val MASTERFUL_TRICK_POOL = "mesmerist_masterful_trick"

    private fun trick(
        id: String,
        name: String,
        description: String,
        minLevel: Int = 1,
        masterful: Boolean = false,
        prerequisites: List<Prerequisite> = emptyList(),
    ) =
        SelectableOptionDef(
            id = id,
            poolId = if (masterful) MASTERFUL_TRICK_POOL else TRICK_POOL,
            name = name,
            description = description,
            prerequisites = buildList {
                if (minLevel > 1) add(Prerequisite.HasClassLevel("mesmerist", minLevel))
                addAll(prerequisites)
            },
        )

    private fun bold(id: String, name: String, description: String, minLevel: Int = 3) =
        SelectableOptionDef(
            id = id,
            poolId = BOLD_STARE_POOL,
            name = name,
            description = description,
            prerequisites = listOf(Prerequisite.HasClassLevel("mesmerist", minLevel)),
        )

    private fun devilbane(id: String, name: String, description: String, doublesAgainstOutsiders: Boolean = true) =
        bold(
            id,
            name,
            description + if (doublesAgainstOutsiders) {
                " Against outsiders, double this improvement's hypnotic-stare penalty (not the base Will penalty)."
            } else {
                " This improvement applies only to outsiders and is not doubled."
            },
        )

        // OA p. 40-43 (direct PDF extraction, not memory), 2026-08-05 Grok-occult-work audit
        // follow-up: this list previously had 4 fabricated tricks with no basis anywhere in the
        // text ("Forced Reposition", "Mesmeric Seal", "Double", "Extol" - confirmed absent by
        // reading the full alphabetical trick list straight through and finding no gap where they
        // would fall) - same class of bug as the 3 fabricated Bold Stares fixed alongside this.
        // The real regular-trick list is exactly these 17 entries.
    val tricks: List<SelectableOptionDef> = listOf(
        trick("mesmerist_trick_astounding_avoidance", "Astounding Avoidance", "Trigger: subject about to attempt a save vs. an attack/spell that deals half damage on success. Subject takes no damage on a success; at 12th level, half damage even on a failure. Doesn't stack with evasion/stalwart.", 1),
        trick("mesmerist_trick_compel_alacrity", "Compel Alacrity", "Trigger: subject begins her turn within an enemy's reach. Subject moves 10 ft (+5 ft per 5 mesmerist levels, max 30 ft) as a free action without provoking, up to her speed; doesn't count against normal movement.", 1),
        trick("mesmerist_trick_false_flanker", "False Flanker", "Trigger: subject moves into or starts her turn threatening an enemy. An illusory duplicate of the mesmerist appears adjacent to that enemy, counting as a flanking partner (can't attack); disappears at end of turn. Illusion (figment), disbelievable.", 1),
        trick("mesmerist_trick_fearsome_guise", "Fearsome Guise", "While implanted, subject looks like someone else (as disguise self). Trigger: subject attacks a creature - she briefly appears monstrous and the mesmerist attempts an Intimidate check to demoralize that target. Illusion (glamer).", 1),
        trick("mesmerist_trick_gift_of_will", "Gift of Will", "Trigger: subject attempts a Will save or Sense Motive check, or is targeted by an Intimidate check to demoralize her. Uses the mesmerist's Will bonus for the save, or adds his Cha bonus as a morale bonus (or to the DC). Can't be implanted on the mesmerist himself.", 1),
        trick("mesmerist_trick_levitation_buffer", "Levitation Buffer", "Trigger: enemy moves adjacent to subject, or subject starts turn adjacent to enemies. Lift them (half speed, -4 CMD vs. bull rush/drag/reposition, Will negates, 1 round) or bull rush them away (CMB = mesmerist level + Cha mod).", 1),
        trick("mesmerist_trick_linked_reaction", "Linked Reaction", "Trigger: subject or mesmerist is surprised while the other isn't. Both can act in the surprise round. Can't be implanted on the mesmerist himself.", 1),
        trick("mesmerist_trick_mask_misery", "Mask Misery", "Trigger: subject gains a minor condition (fascinated/shaken). Ignores it for 1d4 rounds, then takes full effect. Adds moderate conditions and fully negates (not just delays) minor conditions at 6th level.", 1),
        trick("mesmerist_trick_meek_facade", "Meek Facade", "Trigger: subject misses an attack. Attacker must target only the subject and subject gains +2 dodge AC vs. that attacker for 1 round (+1 per 5 mesmerist levels). Mind-affecting compulsion.", 1),
        trick("mesmerist_trick_mesmeric_mirror", "Mesmeric Mirror", "Trigger: subject is attacked or targeted by an attack-roll spell. One mirror-image duplicate appears (as mirror image); +1 image per 5 mesmerist levels, max 5 at 20th. Images last 1 minute/level. Illusion (figment).", 1),
        trick("mesmerist_trick_mesmeric_pantomime", "Mesmeric Pantomime", "Trigger: subject attempts a Str- or Dex-based skill check. Subject uses the mesmerist's skill bonus, or gains a morale bonus equal to the mesmerist's Cha bonus, whichever is higher. Can't be implanted on the mesmerist himself.", 1),
        trick("mesmerist_trick_misdirection", "Misdirection", "Trigger: subject attacks or uses an attack-roll spell. Mesmerist attempts a Bluff check to feint (works on non-melee attacks too); on success the target is denied its Dex bonus to AC against that attack only. Illusion (glamer).", 1),
        trick("mesmerist_trick_psychosomatic_surge", "Psychosomatic Surge", "Trigger: subject takes damage. Grants 1d8 + 1/2 mesmerist level temporary HP (1 hour or until discharged); an additional 1d8 if the damage would have dropped the subject to 0 hp or fewer.", 1),
        trick("mesmerist_trick_reflection_of_weakness", "Reflection of Weakness", "Trigger: an enemy's attack/spell deals ability damage/drain/bleed, or a minor/moderate condition, to the subject. Reduces that damage by 2 (min 0) and deals 2 ability damage back to the attacker (Will negates), or inflicts a minor/moderate condition on the attacker for 1 round instead (Will negates).", 1),
        trick("mesmerist_trick_shadow_splinter", "Shadow Splinter", "Trigger: subject takes damage from an attack. Reduces that damage by 3 + Cha modifier and redirects the reduced amount to another creature in range via a disbelievable shadow illusion (Will negates).", 1),
        trick("mesmerist_trick_spectral_smoke", "Spectral Smoke", "Trigger: subject is targeted by an attack or attack-roll spell. Fog-cloud-like smoke (as fog cloud, but works underwater, unaffected by wind) fills a 10-ft radius for 1 round/level; disbelievable illusion (figment). Radius grows +5 ft per 5 levels, max 30 ft at 20th.", 1),
        trick("mesmerist_trick_vanish_arrow", "Vanish Arrow", "Trigger: subject targeted by a ranged attack, before the roll. Mesmerist opposes with Sleight of Hand vs. the attacker's Perception; success auto-misses that attack (only one attack of a full attack) and steals the projectile.", 1),
        // Masterful tricks (OA p. 44-45, direct PDF extraction, not memory), re-verified 2026-08-05
        // by reading the complete "Masterful Tricks (Su)" section continuously (header through
        // "Rule Minds"/"MESMERIST SPELLS", no page gaps) after an earlier pass in this same audit
        // made a real error elsewhere in this file by not reading that carefully (see the
        // Spiritualist Emotional Foci correction in the occult audit handoffs). The real list is
        // exactly these 9 entries. "Spatial Reflection", "Cursed Weariness", and "Reflect Fear"
        // do not appear anywhere in the section or PCGen's Pathfinder corpus and were removed.
        trick("mesmerist_trick_avian_escape", "Avian Escape", "Trigger: subject takes damage from an attack. Subject transforms into a Tiny bird (as beast shape III, raven statistics). Polymorph effect.", 12, masterful = true),
        trick("mesmerist_trick_cursed_sanction", "Cursed Sanction", "Trigger: subject is attacked or targeted by an attack-roll spell. Attacker takes -4 on attack rolls, saves, ability checks, and skill checks for 1 min/mesmerist level (Will negates); applies to the triggering attack roll. Curse effect.", 12, masterful = true),
        trick("mesmerist_trick_faked_death", "Faked Death", "Trigger: subject is damaged by an attack. Subject appears to fall dead (programmed image) but turns invisible for mesmerist-level rounds or until she attacks. Illusion effects (figment + glamer), disbelievable.", 12, masterful = true),
        trick("mesmerist_trick_free_in_body", "Free in Body", "Trigger: subject begins her turn grappled or impeded (paralysis, solid fog, slow, web, etc.). Gains the benefits of freedom of movement for 1 minute.", 12, masterful = true),
        trick("mesmerist_trick_greater_mask_misery", "Greater Mask Misery", "As Mask Misery, but can also be used to ignore greater conditions. Requires the Mask Misery trick.", 12, masterful = true),
        trick("mesmerist_trick_mental_fallback", "Mental Fallback", "Trigger: subject is affected by an enemy's charm or compulsion effect. Subject acts as though the mesmerist cast it instead, ignoring any chosen penalties/conditions, for mesmerist-level rounds or the effect's duration. Can't be implanted on the mesmerist himself.", 12, masterful = true),
        trick("mesmerist_trick_spatial_switch", "Spatial Switch", "Trigger: an enemy moves adjacent to or attacks the subject or the mesmerist (within 100 ft of each other). They swap positions (before an attack resolves, if that's the trigger). Can't be implanted on the mesmerist himself. Conjuration (teleportation).", 12, masterful = true),
        trick("mesmerist_trick_spell_anticipation", "Spell Anticipation", "Couples a known spell (1 standard action or less, single-target) with the trick by expending a slot when implanted. Trigger: subject is targeted by an enemy spellcaster's spell - the coupled spell strikes the caster instead, if in range.", 12, masterful = true),
        trick("mesmerist_trick_vision_of_blood", "Vision of Blood", "Trigger: subject hits with a weapon/natural weapon/unarmed attack. Target must succeed at a Will save or be stunned for 1 round (no save if the triggering attack was a critical hit).", 12, masterful = true),
    )

    /**
     * Cult Master additions (OA p. 96-97). These are real archetype-only choices, not part of the
     * base p. 40-45 Mesmerist list. Keeping them in the ordinary/masterful pools with a typed
     * archetype prerequisite expands the existing Mesmerist Trick picker only for Cult Masters.
     */
    val cultMasterTricks: List<SelectableOptionDef> = listOf(
        trick(
            "mesmerist_trick_double",
            "Double",
            "Trigger: the cult master is targeted by an attack while adjacent to the implanted cohort or follower. The attack has a 50% miss chance; on a miss it targets the subject instead. Illusion (glamer).",
            prerequisites = listOf(Prerequisite.HasArchetype("mesmerist_cult_master")),
        ),
        trick(
            "mesmerist_trick_extol",
            "Extol",
            "Trigger: the cult master attempts Diplomacy within 60 feet of the implanted cohort or follower. The subject aids another; success grants +4 on the cult master's check. Enchantment (compulsion).",
            prerequisites = listOf(Prerequisite.HasArchetype("mesmerist_cult_master")),
        ),
        trick(
            "mesmerist_trick_avenge_me",
            "Avenge Me",
            "Trigger: the cult master takes attack damage within 60 feet of the implanted follower. The subject is affected as rage for 1 round per mesmerist level.",
            minLevel = 12,
            masterful = true,
            prerequisites = listOf(Prerequisite.HasArchetype("mesmerist_cult_master")),
        ),
        trick(
            "mesmerist_trick_die_for_me",
            "Die for Me",
            "Trigger: the cult master would take hit point damage while within 60 feet of the implanted cohort or follower. Half the damage is psychically transferred to the subject. Enchantment (compulsion).",
            minLevel = 12,
            masterful = true,
            prerequisites = listOf(Prerequisite.HasArchetype("mesmerist_cult_master")),
        ),
    )

    /**
     * Bold Stare improvements (OA p. 43-44, verified via direct PDF extraction, not memory). The
     * real list is exactly these 7 - "Alluring Gaze", "Psychic Inhibition", and "Accuracy" from
     * the previous catalog do not exist in OA and were removed during the 2026-08-05
     * Grok-occult-work audit follow-up (same class of fabricated-content bug found in the Medium
     * spirit power ladders). Every entry here extends the hypnotic stare's existing Will-save
     * penalty to an additional check/roll made by the *target* of the stare - this is an
     * enemy-facing debuff, not a bonus to the mesmerist's own sheet, so (like Aura of Courage's
     * ally-facing bonus or Inspire Competence) it's out of scope for this project's
     * single-character `StatModifier` resolution; see [MesmeristEngine] for how the selected
     * stare's real effect is surfaced as reference text on the Hypnotic Stare action instead.
     */
    val boldStares: List<SelectableOptionDef> = listOf(
        bold("mesmerist_bold_allure", "Allure", "The hypnotic stare penalty also applies on the target's initiative checks and Perception checks.", 3),
        bold("mesmerist_bold_disorientation", "Disorientation", "The hypnotic stare penalty also applies on the target's attack rolls.", 3),
        bold("mesmerist_bold_psychic_inception", "Psychic Inception", "The stare can affect mindless/mind-affecting-immune creatures (+2 save, 50% chance/round to ignore).", 3),
        bold("mesmerist_bold_sapped_magic", "Sapped Magic", "The hypnotic stare penalty also applies to the target's spell/SLA save DCs and its spell resistance.", 3),
        bold("mesmerist_bold_sluggishness", "Sluggishness", "The target's speeds are reduced by 5 ft. (min 5 ft.); the stare penalty also applies to its Reflex saves.", 3),
        bold("mesmerist_bold_susceptibility", "Susceptibility", "The stare penalty also applies to the target's Sense Motive vs. Bluff, and to Diplomacy/Intimidate DCs against it.", 3),
        bold("mesmerist_bold_timidity", "Timidity", "The hypnotic stare penalty also applies to the target's damage rolls.", 3),
        // Occult Origins p. 13: these are ordinary 3rd-level bold-stare choices. Their doubled
        // outsider penalty is enemy-facing and therefore surfaced on the stare action rather than
        // incorrectly applied as a modifier to the mesmerist's own sheet.
        devilbane("mesmerist_bold_devilbane_binding", "Devilbane Binding", "The stare penalty applies to Charisma checks to escape planar binding and to spell resistance against planar binding."),
        devilbane("mesmerist_bold_devilbane_dampening", "Devilbane Dampening", "Choose one energy type when the stare begins; its penalty applies to the target's resistance to that energy."),
        devilbane("mesmerist_bold_devilbane_dismissal", "Devilbane Dismissal", "Halve the duration of conjuration (summoning) spells the target casts or that currently affect it."),
        devilbane("mesmerist_bold_devilbane_impediment", "Devilbane Impediment", "The target must succeed at concentration DC 15 + spell level to activate a spell-like ability; failure expends it."),
        devilbane("mesmerist_bold_devilbane_mundanity", "Devilbane Mundanity", "The stare penalty applies to spell resistance and does not stack with Sapped Magic."),
        devilbane("mesmerist_bold_devilbane_withering", "Devilbane Withering", "The stare penalty applies to attack and damage rolls.", doublesAgainstOutsiders = false),
    )

    val all: List<SelectableOptionDef> = tricks + cultMasterTricks + boldStares
}

package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.StatModifier

/** Psychic disciplines (Paizo) — d20pfsrd / Occult Adventures. */
object PsychicDisciplines {
    const val DISCIPLINE_POOL = "psychic_discipline"
    const val DISCIPLINE_SELECTION = "psychic_discipline_choice"

    data class PowerSpec(
        val key: String,
        val name: String,
        val level: Int,
        val description: String,
        val modifiers: List<StatModifier> = emptyList(),
        val dailyUsesAbility: Ability? = null,
        val fixedDailyUses: Int? = null,
        val poolBonus: Boolean = false,
    )

    data class DisciplineSpec(
        val key: String,
        val name: String,
        val summary: String,
        val phrenicAbility: Ability,
        val bonusSpells: Map<Int, String>,
        val powers: List<PowerSpec>,
    )

    private fun d(key: String, name: String, summary: String, pool: Ability, spells: Map<Int, String>, powers: List<PowerSpec>) =
        DisciplineSpec(key, name, summary, pool, spells, powers)

    private fun p(key: String, name: String, level: Int, description: String, modifiers: List<StatModifier> = emptyList(), dailyUsesAbility: Ability? = null, fixedDailyUses: Int? = null, poolBonus: Boolean = false) =
        PowerSpec(key, name, level, description, modifiers, dailyUsesAbility, fixedDailyUses, poolBonus)

    val specs: List<DisciplineSpec> = listOf(
        d("abomination", "Abomination", "Monstrous influence fuels a cruel dark half.", Ability.CHA,
            mapOf(1 to "ray_of_enfeeblement", 4 to "alter_self", 6 to "excruciating_deformation", 8 to "black_tentacles", 10 to "explode_head", 12 to "repulsion", 14 to "insanity", 16 to "orb_of_the_void", 18 to "telekinetic_storm"),
            listOf(
                p("dark_half", "Dark Half", 1, "Swift: enter dark half for rounds per day equal to 3 + half level + Cha. Plus 1 spell DCs, plus 2 morale Will, fear immunity; damaging spells add bleed."),
                p("morphic_form", "Morphic Form", 5, "While dark half: DR 5 with random bypass type each entry."),
                p("psychic_safeguard", "Psychic Safeguard", 13, "SR 8 plus CL; while dark half SR 16 plus CL."),
            )),
        d("dream", "Dream", "Journey through dreams to expand consciousness.", Ability.CHA,
            mapOf(1 to "sleep", 4 to "oneiric_horror", 6 to "deep_slumber", 8 to "sleepwalk", 10 to "nightmare", 12 to "cloak_of_dreams", 14 to "ethereal_jaunt", 16 to "dream_voyage", 18 to "microcosm"),
            listOf(
                p("dream_leech", "Dream Leech", 1, "Swift vs adjacent sleeper: Will or plus 4 next social check and regain 1 phrenic. Cha uses per day.", dailyUsesAbility = Ability.CHA, poolBonus = true),
                p("oneiromancy", "Oneiromancy", 1, "Plant attitude or service in a sleeper. 3 plus Cha uses per day.", dailyUsesAbility = Ability.CHA, fixedDailyUses = 3),
                p("mind_heist", "Mind Heist", 5, "Detect thoughts on adjacent sleeper; Cha uses per day.", dailyUsesAbility = Ability.CHA),
                p("waking_dream", "Waking Dream", 13, "Control a sleeper within 30 ft (magic jar-like); Cha uses per day.", dailyUsesAbility = Ability.CHA),
            )),
        d("faith", "Faith", "Belief in a higher power fuels psychic might.", Ability.WIS,
            mapOf(1 to "bless", 4 to "spiritual_weapon", 6 to "magic_vestment", 8 to "guardian_of_faith", 10 to "commune", 12 to "psychic_surgery", 14 to "scrying_greater", 16 to "planar_ally_greater", 18 to "miracle"),
            listOf(
                p("deity", "Deity", 1, "Choose a deity whose alignment is within one step of your own; violating this restriction suppresses your discipline powers and spells until your alignment or deity changes."),
                p("divine_energy", "Divine Energy", 1, "Spontaneously convert one Psychic spell per spell level per day into the equivalent cure or inflict spell, chosen by alignment. Each conversion restores 1 phrenic point, up to your Wisdom modifier per day.", poolBonus = true),
                p("resilience_of_the_faithful", "Resilience of the Faithful", 5, "Gain a +2 resistance bonus on all saves, increasing by +1 at 10th level and every 5 psychic levels thereafter."),
                p("prayer_aura", "Prayer Aura", 13, "Free action: emanate prayer for psychic-level rounds per day. Creatures opposed to your deity's alignment take a -2 penalty instead of prayer's normal -1 penalty."),
            )),
        d("lore", "Lore", "Study and occult treatises empower the mind.", Ability.WIS,
            mapOf(1 to "comprehend_languages", 4 to "hypercognition", 6 to "dispel_magic", 8 to "mind_probe", 10 to "retrocognition", 12 to "legend_lore", 14 to "arcane_sight", 16 to "moment_of_prescience", 18 to "divide_mind"),
            listOf(
                p("illuminating_answers", "Illuminating Answers", 1, "Question magic regains 1 phrenic (max Wis per day).", poolBonus = true),
                p("mnemonic_cache", "Mnemonic Cache", 1, "Perfect memory store for text and speech, scales with level."),
                p("superior_automatic_writing", "Superior Automatic Writing", 5, "Use level plus Wis as Linguistics ranks for automatic writing."),
                p("memory_palace", "Memory Palace", 13, "Once per day memory library; plus 4 Knowledge while studying."),
            )),
        d("pageantry", "Pageantry", "Intricate ritual and practiced performance focus psychic power.", Ability.CHA,
            mapOf(1 to "bless", 4 to "calm_emotions", 6 to "slow", 8 to "overwhelming_presence", 10 to "seeming", 12 to "heroes_feast", 14 to "mages_magnificent_mansion", 16 to "divine_vessel", 18 to "heroic_invocation"),
            listOf(
                p("ritual_unity", "Ritual Unity", 1, "Gain +2 on skill checks made as part of occult rituals. A successful DC 20 aid another check grants +4 instead of +2 and restores 1 phrenic point."),
                p("power_from_pageantry", "Power from Pageantry", 1, "Spend 1 phrenic point when casting a standard-action-or-faster spell to extend its casting time to 1 full round and increase caster level and save DC by 2."),
                p("force_of_habit", "Force of Habit", 5, "Spend 1 phrenic point when casting a concentration spell to maintain it as a swift action and cast other psychic spells while concentrating."),
                p("unrivaled_focus", "Unrivaled Focus", 13, "Before a concentration check, spend 1 phrenic point to treat the die roll as 20."),
            )),
        d("pain", "Pain", "Suffering unlocks blocked psychic energy.", Ability.CHA,
            mapOf(1 to "persuasive_goad", 4 to "pain_strike", 6 to "vampiric_touch", 8 to "pain_strike_mass", 10 to "synapse_overload", 12 to "inflict_pain_mass", 14 to "waves_of_exhaustion", 16 to "horrid_wilting", 18 to "suffocation_mass"),
            listOf(
                p("painful_reminder", "Painful Reminder", 1, "Swift: deal 1d6 nonlethal damage to an enemy damaged by your spell since your previous turn; 2d6 at 8th and 3d6 at 15th. 3 plus Cha uses per day.", dailyUsesAbility = Ability.CHA, fixedDailyUses = 3),
                p("power_from_pain", "Power from Pain", 1, "If reminder deals 5 or more damage, regain 1 phrenic (max Wis per day).", poolBonus = true),
                p("live_on", "Live On", 5, "Lay on hands as paladin of level minus 3 (self only)."),
                p("agonizing_wound", "Agonizing Wound", 13, "Damaging spells can frighten or sicken (Will). 3 plus Cha per day.", dailyUsesAbility = Ability.CHA, fixedDailyUses = 3),
            )),
        d("psychedelia", "Psychedelia", "Hallucinogens expand and warp the mind.", Ability.WIS,
            mapOf(1 to "polypurpose_panacea", 4 to "mad_hallucination", 6 to "synesthesia", 8 to "confusion", 10 to "mirage_arcana", 12 to "joyful_rapture", 14 to "waves_of_ecstasy", 16 to "euphoric_tranquility", 18 to "astral_projection"),
            listOf(
                p("drug_resistance", "Drug Resistance", 1, "Half ability damage from drugs; plus 4 vs addiction."),
                p("cognatogen", "Cognatogen", 1, "Once per day mutagen-like mixture for a mental ability score."),
                p("warped_brain", "Warped Brain", 5, "Mind-affecting casters against you must Will or be nauseated 1 round."),
                p("hallucinogenic_aura", "Hallucinogenic Aura", 13, "30-ft aura: Will or confused 1d4 rounds."),
            )),
        d("rapport", "Rapport", "Bonds with others unlock telepathic strength.", Ability.CHA,
            mapOf(1 to "charm_person", 4 to "enthrall", 6 to "coordinated_effort", 8 to "geas_lesser", 10 to "telepathy", 12 to "battlemind_link", 14 to "hold_person_mass", 16 to "charm_monster_mass", 18 to "overwhelming_presence"),
            listOf(
                p("emotional_bond", "Emotional Bond", 1, "Spend 10 minutes to bond with up to your Charisma modifier allies until you next regain spells, become unconscious, or dismiss the bond. At 4th level the bond also functions as status."),
                p("emotional_push", "Emotional Push", 1, "Immediate: you or an emotional-bond subject gains your Charisma modifier on one saving throw. A successful save restores 1 phrenic point. Uses per day equal 1 plus one per 4 psychic levels.", poolBonus = true),
                p("share_memory", "Share Memory", 5, "At will, share one memory with a willing target."),
                p("team_player", "Team Player", 5, "Gain a bonus teamwork feat at 5th level and another at 13th level; you must meet their prerequisites."),
                p("shared_skill", "Shared Skill", 13, "When creating an emotional bond, choose one Intelligence- or Charisma-based Psychic class skill; bonded allies can use your skill bonus in place of their own."),
            )),
        d("rivethun", "Rivethun", "Painful self-knowledge empowers metamorphosis and spirit channeling.", Ability.CHA,
            mapOf(1 to "heightened_awareness", 4 to "bears_endurance", 6 to "aura_sight", 8 to "persistent_vigor", 10 to "true_seeing", 12 to "thought_shield_v", 14 to "mind_blank", 16 to "iron_body", 18 to "akashic_form"),
            listOf(
                p("agitating_cognizance", "Agitating Cognizance", 1, "Increase maximum phrenic pool by 1 whenever you are not maintaining or assuming a metamorphosis form."),
                p("metamorphosis", "Metamorphosis", 1, "Meditate 1 hour and transform over 24 hours, gaining a +1 enhancement bonus plus +1 per 5 psychic levels to Strength, Dexterity, or Constitution. Spend 1 phrenic point for Small/Medium size or an alter self ability; that form lasts psychic-level hours."),
                p("spirit_channeling", "Spirit Channeling", 5, "While metamorphosed, host a shaman wandering spirit and gain its 1st-level spirit ability."),
                p("greater_channeling", "Greater Channeling", 13, "While metamorphosed, also gain the hosted wandering spirit's greater spirit ability."),
            )),
        d("self_perfection", "Self-Perfection", "Hone body and mind in balance.", Ability.WIS,
            mapOf(1 to "expeditious_retreat", 4 to "bears_endurance", 6 to "haste", 8 to "freedom_of_movement", 10 to "echolocation", 12 to "transformation", 14 to "ethereal_jaunt", 16 to "iron_body", 18 to "akashic_form"),
            listOf(
                p("ac_bonus", "AC Bonus", 1, "Unarmored and unencumbered: add Wis to AC and CMD (engine applies)."),
                p("physical_push", "Physical Push", 1, "Add Wis to a Str, Dex, or Con check Wis times per day; success regains 1 phrenic.", dailyUsesAbility = Ability.WIS, poolBonus = true),
                p("bodily_purge", "Bodily Purge", 5, "Daily d8 heal pool: 3 dice plus 1 per 2 levels after 5th."),
                p("pure_body", "Pure Body", 13, "Immunity to disease and poison."),
            )),
        d("shadow", "Shadow", "The boundary between light and darkness conceals and empowers you.", Ability.WIS,
            mapOf(1 to "blurred_movement", 4 to "fear_the_sun", 6 to "deeper_darkness", 8 to "shadow_step", 10 to "shadow_evocation", 12 to "shadow_walk", 14 to "lunar_veil", 16 to "umbral_strike", 18 to "polar_midnight"),
            listOf(
                p("twilight_influence", "Twilight Influence", 1, "Convert up to one Psychic spell of each spell level per day into the corresponding Darkness domain spell. Each conversion restores 1 phrenic point, up to your Wisdom modifier per day."),
                p("dark_defense", "Dark Defense", 5, "Gain +2 deflection AC against attacks for which you have concealment, or +4 with total concealment."),
                p("adumbration", "Adumbration", 13, "In non-bright light, gain half psychic level on Stealth and use Stealth while observed without cover or concealment when within 10 feet of another shadow."),
            )),
        d("tranquility", "Tranquility", "Peaceful meditation opens psychic flow.", Ability.WIS,
            mapOf(1 to "telempathic_projection", 4 to "silence", 6 to "mantle_of_calm", 8 to "daze", 10 to "serenity", 12 to "psychic_surgery", 14 to "mind_blank", 16 to "euphoric_tranquility", 18 to "time_stop"),
            listOf(
                p("mental_placidity", "Mental Placidity", 1, "Immediate plus 2 Will (plus 4 vs enchantment). Success regains 1 phrenic. Wis per day.", dailyUsesAbility = Ability.WIS, poolBonus = true),
                p("calming_presence", "Calming Presence", 5, "Calm emotions SLA Wis times per day.", dailyUsesAbility = Ability.WIS),
                p("purge_disquiet", "Purge Disquiet", 13, "Immune to fear and confused; can suppress fear on one ally."),
            )),
        d("warp", "Warp", "Ranatagi training senses and tears openings in reality.", Ability.CHA,
            mapOf(1 to "entropic_shield", 4 to "apport_object", 6 to "displacement", 8 to "dimension_door", 10 to "dismissal", 12 to "ethereal_jaunt", 14 to "teleport_greater", 16 to "dimensional_lock", 18 to "interplanetary_teleport"),
            listOf(
                p("planar_scent", "Planar Scent", 1, "Constant detect magic limited to calling, summoning, teleportation, and shadow effects; gain +2 insight on Spellcraft checks to identify them."),
                p("rift_reach", "Rift Reach", 1, "Move action: open a one-handed portal for psychic-level rounds, reaching 10 feet (20 at 11th, 30 at 15th). Uses per day equal 3 + Charisma modifier.", dailyUsesAbility = Ability.CHA, fixedDailyUses = 3),
                p("turn_aside", "Turn Aside", 5, "Gain Deflect Arrows. Immediate: spend 1 phrenic point for +4 deflection AC against one ranged attack."),
                p("sidestep", "Sidestep", 13, "Move action: teleport in 5-foot increments, up to 10 feet per psychic level per day, without provoking; transporting allies spends the same distance for each creature."),
            )),
        d("bleaching", "Bleaching", "Gnomish bleaching and entropy of self.", Ability.WIS,
            mapOf(1 to "ray_of_enfeeblement", 4 to "blindness_deafness", 6 to "ray_of_exhaustion", 8 to "enervation", 10 to "waves_of_fatigue", 12 to "circle_of_death", 14 to "finger_of_death", 16 to "horrid_wilting", 18 to "energy_drain"),
            listOf(
                p("fading_self", "Fading Self", 1, "Resistance to mind-affecting; temporary phrenic when taking ability drain."),
                p("entropic_touch", "Entropic Touch", 5, "Touch deals scaling negative energy."),
                p("hollowed_mind", "Hollowed Mind", 13, "Plus 2 Will vs mind-affecting; partial emotion immunity."),
            )),
        d("enlightenment", "Enlightenment", "Philosophical insight and pure reason.", Ability.WIS,
            mapOf(1 to "acute_senses", 4 to "identify", 6 to "clairaudience_clairvoyance", 8 to "thoughtsense", 10 to "atonement", 12 to "arcane_sight_greater", 14 to "circle_of_clarity", 16 to "protection_from_spells", 18 to "overwhelming_presence"),
            listOf(
                p("expanded_awareness", "Expanded Awareness", 1, "Move: gain blindsense 10 ft., darkvision 30 ft., low-light vision, or scent for 1 round per psychic level; see in darkness or thoughtsense at 11th, lifesense at 15th. Wis uses per day.", dailyUsesAbility = Ability.WIS),
                p("patient_insight", "Patient Insight", 1, "Spend 1 phrenic point to roll a Heal, Knowledge, Sense Motive, or Survival check twice and take the higher result."),
                p("focused_trance", "Focused Trance", 5, "Enter a 1d6-round trance; psychic-level bonus on saves against sonic effects and gaze attacks, then one Appraise, Knowledge, or Spellcraft check at +20 circumstance. Wis uses per day.", dailyUsesAbility = Ability.WIS),
                p("empty_mind", "Empty Mind", 13, "Free: spend 1 phrenic point to remove blinded, confused, dazed, deafened, staggered, or stunned from yourself."),
            )),
        d("ferocity", "Ferocity", "Animalistic instinct sharpens the senses and refuses death.", Ability.WIS,
            mapOf(1 to "anticipate_peril", 4 to "bulls_strength", 6 to "heroism", 8 to "freedom_of_movement", 10 to "stoneskin", 12 to "transformation", 14 to "arcane_sight_greater", 16 to "mind_blank", 18 to "foresight"),
            listOf(
                p("enhanced_senses", "Enhanced Senses", 1, "Gain scent. Standard: spend 1 phrenic point for blindsense 30 ft. for 1 minute; at 11th blindsense is continuous and the spend grants blindsight 30 ft. instead."),
                p("survival_instinct", "Survival Instinct", 1, "Add Wisdom bonus (minimum +1) to Constitution for your death threshold and to Constitution checks to stabilize or regain consciousness."),
                p("ferocity", "Ferocity", 5, "Gain ferocity. At 0 or fewer hit points gain +4 morale Strength and Dexterity and +2 morale Fortitude; at 8th you are not staggered and automatically stabilize."),
                p("primal_fury", "Primal Fury", 13, "Free: transformation for psychic-level rounds per day; ending causes fatigue for twice the rounds used."),
            )),
        d("hag_called", "Hag-Called", "Coven bargains taint the mind.", Ability.CHA,
            mapOf(1 to "disguise_self", 4 to "alter_self", 6 to "bestow_curse", 8 to "charm_monster", 10 to "baleful_polymorph", 12 to "eyebite", 14 to "insanity", 16 to "trap_the_soul", 18 to "dominate_monster"),
            listOf(
                p("coven_casting", "Coven Casting", 1, "Spend 1 phrenic to grant nearby ally plus 1 CL or DC."),
                p("hexing_glare", "Hexing Glare", 5, "Gaze: shaken 1 round. Cha per day.", dailyUsesAbility = Ability.CHA),
                p("coven_queen", "Coven Queen", 13, "Once per day share a mind-affecting spell with Cha allies within 30 ft."),
            )),
        d("haunted", "Haunted", "Spirits cling to and empower you.", Ability.CHA,
            mapOf(1 to "detect_undead", 4 to "calm_spirit", 6 to "halt_undead", 8 to "speak_with_haunt", 10 to "disrupting_weapon", 12 to "undeath_to_death", 14 to "ethereal_jaunt", 16 to "possession_greater", 18 to "etherealness"),
            listOf(
                p("lingering_spirits", "Lingering Spirits", 1, "Swift action: use mage hand, ghost sound, grave words, or telekinetic projectile as a spell-like ability. Uses per day equal 3 + Charisma modifier.", dailyUsesAbility = Ability.CHA, fixedDailyUses = 3),
                p("spiritual_bulwark", "Spiritual Bulwark", 5, "Add your Charisma modifier on saving throws against haunts, incorporeal undead or outsiders, and possession effects."),
                p("phantasmal_assault", "Phantasmal Assault", 13, "Mind-affecting spells that deal only psychic damage can affect haunts and undead and count as positive energy; a possessing entity takes -4 on its save when the target is possessed."),
            )),
        d("mindtech", "Mindtech", "Merge psychic power with high technology.", Ability.INT,
            mapOf(1 to "mending", 4 to "make_whole", 6 to "dispel_magic", 8 to "greater_make_whole", 10 to "telekinesis", 12 to "disintegrate", 14 to "ethereal_jaunt", 16 to "mind_blank", 18 to "time_stop"),
            listOf(
                p("tech_affinity", "Tech Affinity", 1, "Plus 2 Disable Device and Knowledge engineering; spend phrenic to power devices."),
                p("logic_circuit", "Logic Circuit", 5, "Divinations plus 2 CL; success may regain 1 phrenic once per day.", poolBonus = true),
                p("synthetic_mind", "Synthetic Mind", 13, "Immune to confusion and insanity; plus 4 vs mind-affecting."),
            )),
        d("rebirth", "Rebirth", "Past lives contribute knowledge, magic, and former bodies.", Ability.CHA,
            mapOf(1 to "burst_of_insight", 4 to "false_life", 6 to "contact_other_plane", 8 to "ancestral_memory", 10 to "reincarnate", 12 to "transformation", 14 to "ethereal_jaunt", 16 to "bilocation", 18 to "akashic_form"),
            listOf(
                p("past_life_memories", "Past-Life Memories", 1, "Add half psychic level (minimum +1) to all Knowledge checks and attempt all Knowledge checks untrained."),
                p("mnemonic_esoterica", "Mnemonic Esoterica", 1, "Choose another spellcasting class; each day add one of its spells, one level below your maximum, to your Psychic list and spells known for 24 hours."),
                p("resurgence", "Resurgence", 5, "Immediate when damage would reduce you to 0 or fewer hit points: spend 2 phrenic to heal 1d8 + psychic level, increasing to 3d8 + level at 10th; stabilize if still negative and heal allies if the attack still kills you."),
                p("physical_regression", "Physical Regression", 13, "Standard once/day: spend 2 phrenic to polymorph into a previous incarnation for 10 minutes per caster level.", fixedDailyUses = 1),
            )),
        d("sorrow", "Sorrow", "Grief and melancholy power empathy.", Ability.CHA,
            mapOf(1 to "sanctuary", 4 to "silence", 6 to "nondetection", 8 to "crushing_despair", 10 to "mind_fog", 12 to "eyebite", 14 to "sequester", 16 to "maze", 18 to "imprisonment"),
            listOf(
                p("numb_to_the_pain", "Numb to the Pain", 1, "Morale bonus equal to your Charisma bonus (maximum psychic level) on saves against mind-affecting effects."),
                p("despair", "Despair", 1, "Immediate before a creature within 30 ft. rolls: impose -1 on an attack, fear save, or skill check; improves by 1 every 6 levels to -4. If it fails, regain 1 phrenic point. 3 plus Cha uses per day.", dailyUsesAbility = Ability.CHA, fixedDailyUses = 3, poolBonus = true),
                p("wave_of_gloom", "Wave of Gloom", 5, "Standard: expend one Despair use; creatures within 30 ft. save or take the Despair penalty on attacks, fear saves, and skills for 1d4 minutes."),
                p("fortress_of_sorrow", "Fortress of Sorrow", 13, "Create one permanent lesser demiplane refuge; enter once per day and return once per day.", fixedDailyUses = 1),
            )),
        d("spirit_channeler", "Spirit Channeler", "Medium-like spirits ride your psyche.", Ability.CHA,
            mapOf(1 to "detect_undead", 4 to "spiritual_weapon", 6 to "speak_with_dead", 8 to "possession", 10 to "planar_binding", 12 to "planar_binding", 14 to "ethereal_jaunt", 16 to "trap_the_soul", 18 to "astral_projection"),
            listOf(
                p("spirit_bond", "Spirit Bond", 1, "Daily spirit influence: plus 1 CL with a school or plus 2 related skills."),
                p("channel_spirit", "Channel Spirit", 5, "Channel a minor spirit ability 1 min per level, Cha per day.", dailyUsesAbility = Ability.CHA),
                p("spirit_mastery", "Spirit Mastery", 13, "While channeling: SR 12 plus level vs possession and mind control."),
            )),
        d("superiority", "Superiority", "Absolute confidence dominates lesser minds.", Ability.CHA,
            mapOf(1 to "moment_of_greatness", 4 to "deflect_blame", 6 to "unflappable_mien", 8 to "majestic_image", 10 to "mages_private_sanctum", 12 to "transformation", 14 to "project_image", 16 to "clone", 18 to "overwhelming_presence"),
            listOf(
                p("self_assurance", "Self-Assurance", 1, "Immediate before rolling: gain a morale bonus equal to half psychic level (minimum 1) on one ability check, attack, save, or skill check; success restores 1 phrenic. Cha uses per day.", dailyUsesAbility = Ability.CHA, poolBonus = true),
                p("at_arms_length", "At Arm's Length", 5, "Gain Reach Spell. When applying it, spend 1 phrenic point per range-category increase to avoid increasing the spell slot level."),
                p("magical_hoarder", "Magical Hoarder", 13, "Immediate: spend 1 phrenic point to join a beneficial spell cast within 30 ft.; +1 if outside normal range, or +2 for a personal spell. Instantaneous and permanent spells are excluded."),
            )),
        d("symbiosis", "Symbiosis", "Thoughts permeate surrounding animals and plant life.", Ability.CHA,
            mapOf(1 to "hide_from_animals", 4 to "hold_animal", 6 to "dominate_animal", 8 to "command_plants", 10 to "awaken", 12 to "liveoak", 14 to "scrying_greater", 16 to "control_plants", 18 to "dominate_monster"),
            listOf(
                p("animal_mastery", "Animal Mastery", 1, "Standard: share the senses of a visible animal with Hit Dice no greater than psychic level for up to level hours and level miles; at 7th you can control it as dominate animal. 3 plus Cha uses/day.", dailyUsesAbility = Ability.CHA, fixedDailyUses = 3),
                p("one_with_nature", "One with Nature", 1, "Detect animals or plants at will and +2 insight Knowledge (nature), increasing to +4 to identify matching creatures while detecting; speak with identified animals at 7th."),
                p("bionetwork", "Bionetwork", 5, "Ten minutes: use nearby plant life to clairaudience/clairvoyance or scry within a level-scaled radius; uses/day scale every 4 levels after 1st."),
                p("animate_tree", "Animate Tree", 13, "Standard: animate a tree within 180 ft. for 10 minutes per psychic level; 3 plus Cha trees/day, with simultaneous control scaling after 13th.", dailyUsesAbility = Ability.CHA, fixedDailyUses = 3),
            )),
        d("voidborn", "Voidborn", "The dark tapestry whispers through you.", Ability.CHA,
            mapOf(1 to "confusion_lesser", 4 to "touch_of_idiocy", 6 to "displacement", 8 to "black_tentacles", 10 to "contact_other_plane", 12 to "phantasmal_web", 14 to "insanity", 16 to "orb_of_the_void", 18 to "interplanetary_teleport"),
            listOf(
                p("star_madness", "Star Madness", 1, "Confusion and insanity DCs plus 1; may take 1 Wis damage to regain 1 phrenic.", poolBonus = true),
                p("void_gaze", "Void Gaze", 5, "Gaze: shaken 1d4 rounds. Cha per day.", dailyUsesAbility = Ability.CHA),
                p("between_stars", "Between Stars", 13, "Once per day dimension door; resistance 10 cold and fire."),
            )),
    )

    fun powerFeatureId(disciplineKey: String, powerKey: String) = "psychic_${disciplineKey}_$powerKey"

    fun disciplineKeyFromOptionId(optionId: String): String? =
        optionId.removePrefix("psychic_discipline_").takeIf { optionId.startsWith("psychic_discipline_") }

    fun powerIdsFor(disciplineKey: String, psychicLevel: Int): List<String> =
        specs.firstOrNull { it.key == disciplineKey }?.powers
            ?.filter { it.level <= psychicLevel }
            ?.map { powerFeatureId(disciplineKey, it.key) }
            .orEmpty()

    val disciplineOptions: List<SelectableOptionDef> = specs.map { spec ->
        SelectableOptionDef(
            id = "psychic_discipline_${spec.key}",
            poolId = DISCIPLINE_POOL,
            name = spec.name,
            description = buildString {
                append(spec.summary)
                append(" Phrenic pool ability: ${spec.phrenicAbility.name}.")
                append(" Bonus spells: ")
                append(spec.bonusSpells.entries.sortedBy { it.key }.joinToString { (lvl, sp) ->
                    "${sp.replace('_', ' ')} (${lvl}th)"
                })
                append(".")
            },
            grantedSpellsByLevel = spec.bonusSpells,
        )
    }

    val powerFeatures: List<ClassFeatureDef> = specs.flatMap { spec ->
        spec.powers.map { power ->
            ClassFeatureDef(
                id = powerFeatureId(spec.key, power.key),
                name = "${spec.name}: ${power.name}",
                description = "Discipline power (psychic ${power.level}+). ${power.description}",
                modifiers = power.modifiers,
            )
        }
    }

    val allSelectableOptions: List<SelectableOptionDef> = disciplineOptions
}

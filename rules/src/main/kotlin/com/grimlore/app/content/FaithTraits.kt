package com.grimlore.app.content

import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.TraitCategory
import com.grimlore.app.model.TraitDef

object FaithTraits {
    val acclimatizeAlignmentFaith = TraitDef(
        id = "faith_acclimatize_alignment_faith",
        name = "Acclimatize Alignment",
        category = TraitCategory.FAITH,
        description = "Like a climber ascending a mountain, you gradually grow acclimatized to an opposing planar alignment . For each consecutive day you remain on a mildly aligned plane that opposes your alignment , reduce your penalty on Charisma -based checks by 1, to a minimum of 0. This does not affect the penalty from a strongly aligned plane.",
        source = "Pathfinder Player Companion: Plane-Hopper’s Handbook",
    )
    val acolyteOfApocryphaFaith = TraitDef(
        id = "faith_acolyte_of_apocrypha_faith",
        name = "Acolyte of Apocrypha",
        category = TraitCategory.FAITH,
        description = "A divine spellcaster who studies an apocrypha, or who studies under a scholar well versed in such a text, can gain access to unusual subdomains associated with a deity. A domain-using PC can gain access to one of these subdomains via this trait. An NPC does not need such a trait, provided that the NPC has a flavorful background that explains how he or she came in contact with the apocryphal information. Benefit(s) : Your religious studies hinged on teachings rarely recognized by your faith. You can select one of the apocryphal subdomains detailed below, provided the subdomain is associated with your patron deity. In some cases, you can select a subdomain associated with a deity despite that deity not offering the associated domain—these exceptions are noted with an asterisk (*), and you gain domain powers and domain spells from the associated domain as usual, even though your deity normally doesn’t grant access to that domain.",
        source = "Pathfinder Player Companion: Divine Anthology",
    )
    val apprenticeFaith = TraitDef(
        id = "faith_apprentice_faith",
        name = "Apprentice",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : Select a single 0-level spell from the sorcerer / wizard spell list. You can cast this spell 1 time per day as a spell-like ability .",
        source = "Pathfinder Player Companion: Divine Anthology",
    )
    val arcaneScholarFaith = TraitDef(
        id = "faith_arcane_scholar_faith",
        name = "Arcane Scholar",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : Choose either Knowledge (arcana) or Spellcraft ; you gain a +1 trait bonus on that skill and it is a class skill for you.",
        source = "Pathfinder Player Companion: Divine Anthology",
    )
    val authoritarian = TraitDef(
        id = "faith_authoritarian",
        name = "Authoritarian",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : As long as you are acting in the service of a liege or leader you recognize as legitimate, you gain a +2 trait bonus on saving throws against fear and compulsion effects.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val beaconOfFaith = TraitDef(
        id = "faith_beacon_of_faith",
        name = "Beacon of Faith",
        category = TraitCategory.FAITH,
        description = "Once per day as a free action , you may treat your caster level as if it were 2 levels higher when using one of the granted powers of your domain or inquisition, or when casting one of your domain spells.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val birthmark = TraitDef(
        id = "faith_birthmark",
        name = "Birthmark",
        category = TraitCategory.FAITH,
        description = "This birthmark can serve you as a divine focus for casting spells, and as a physical manifestation of your faith, and it increases your devotion to your god. You gain a +2 trait bonus on all saving throws against charm and compulsion effects.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val blessed = TraitDef(
        id = "faith_blessed",
        name = "Blessed",
        category = TraitCategory.FAITH,
        description = "Once per day as a swift action , you gain a +1 trait bonus on all saving throws for 1 round.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val blessedTouchFaith = TraitDef(
        id = "faith_blessed_touch_faith",
        name = "Blessed Touch",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : You heal 1 additional point of damage when using lay on hands , channeling energy, or casting a cure spell.",
    )
    val called = TraitDef(
        id = "faith_called",
        name = "Called",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : Once per day upon rolling a natural 1 on an attack roll , you may reroll the die and take the second result instead.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val canonOfCoinFaith = TraitDef(
        id = "faith_canon_of_coin_faith",
        name = "Canon of Coin",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : Appraise is a class skill for you. So long as you are carrying coins worth an amount equal to at least 100 gp per character level you have, you gain a +1 trait bonus on Will saves. This bonus increases to +2 against effects that would force you to discard, drop, or give away coins, gems, or trade goods in your possession.",
        source = "Pathfinder Player Companion: Merchant’s Manifest",
    )
    val caretaker = TraitDef(
        id = "faith_caretaker",
        name = "Caretaker",
        category = TraitCategory.FAITH,
        description = "You gain a +1 trait bonus on Heal checks, and Heal is always a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "heal")),
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val childOfTheTemple = TraitDef(
        id = "faith_child_of_the_temple",
        name = "Child of the Temple",
        category = TraitCategory.FAITH,
        description = "You gain a +1 trait bonus on Knowledge (nobility) and Knowledge (religion) checks, and one of these skills (your choice) is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val chosenOneFaith = TraitDef(
        id = "faith_chosen_one_faith",
        name = "Chosen One",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : You may cast light once per day as a spell-like ability ( caster level 1st), and you begin play with a masterwork longsword . In addition, whenever light is cast upon this sword, the radius of light and its duration is doubled.",
    )
    val crusaderFaith = TraitDef(
        id = "faith_crusader_faith",
        name = "Crusader",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : You gain a +1 trait bonus on attack rolls against outsiders with the chaotic subtype.",
        source = "Pathfinder Player Companion: Divine Anthology",
    )
    val darkestBeforeDawnFaith = TraitDef(
        id = "faith_darkest_before_dawn_faith",
        name = "Darkest Before Dawn",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : You gain a +2 trait bonus on saving throws against spells with the emotion, fear , or pain descriptor . Once per day, you can increase this bonus to +4 for a single save, but you must make this decision before you attempt the saving throw.",
        source = "Pathfinder Player Companion: Divine Anthology",
    )
    val defyMadnessOldCults = TraitDef(
        id = "faith_defy_madness_old_cults",
        name = "Defy Madness (Old Cults)",
        category = TraitCategory.FAITH,
        description = "You gain a +1 trait bonus on any saving throws against confusion, insanity, madness, and Wisdom damage and drain.",
    )
    val devotedHealer = TraitDef(
        id = "faith_devoted_healer",
        name = "Devoted Healer",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : Whenever you take 20 on a Heal check to treat deadly wounds, you restore an additional 1d4 hit points to those you aid.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val devoteeOfTheGreen = TraitDef(
        id = "faith_devotee_of_the_green",
        name = "Devotee of the Green",
        category = TraitCategory.FAITH,
        description = "You gain a +1 trait bonus on Knowledge (geography) and Knowledge (nature) checks, and one of these skills (your choice) is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val disdainfulDefender = TraitDef(
        id = "faith_disdainful_defender",
        name = "Disdainful Defender",
        category = TraitCategory.FAITH,
        description = "You gain a +2 trait bonus on all Will saves you attempt against divine spells. This bonus does not apply against divine spells cast by a caster who worships the same deity you do.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val doggedFaith = TraitDef(
        id = "faith_dogged_faith",
        name = "Dogged",
        category = TraitCategory.FAITH,
        description = "Once per day when you roll a natural 1 on an attack roll , saving throw, skill check, or ability check, you gain a +1 trait bonus on any one roll you attempt before the end of the next round.",
        source = "Pathfinder Player Companion: Disciple’s Doctrine",
    )
    val easeOfFaith = TraitDef(
        id = "faith_ease_of_faith",
        name = "Ease of Faith",
        category = TraitCategory.FAITH,
        description = "You gain a +1 bonus on Diplomacy checks, and Diplomacy is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val empyrealPantheonFaith = TraitDef(
        id = "faith_empyreal_pantheon_faith",
        name = "Empyreal Pantheon",
        category = TraitCategory.FAITH,
        description = "Select either the law or chaos alignment descriptor. You may cast spells with that descriptor, even if your alignment or that of your god would normally not allow it. Doing so applies the good descriptor to the spell if it does not already apply.",
        source = "Pathfinder Campaign Setting: Distant Shores",
    )
    val exaltedOfTheSocietyClericPathfinderSociety = TraitDef(
        id = "faith_exalted_of_the_society_cleric_pathfinder_society",
        name = "Exalted of the Society (Cleric, Society)",
        category = TraitCategory.FAITH,
        description = "You may channel energy 1 additional time per day.",
        source = "PCh:FG",
    )
    val faithfulFeedbackAnyReligion = TraitDef(
        id = "faith_faithful_feedback_any_religion",
        name = "Faithful Feedback (any religion)",
        category = TraitCategory.FAITH,
        description = "Whenever you cast a spell belonging to the healing subschool on someone of your religion, increase the hit points healed by +1.",
    )
    val fateSFavored = TraitDef(
        id = "faith_fate_s_favored",
        name = "Fate’s Favored",
        category = TraitCategory.FAITH,
        description = "Whenever you are under the effect of a luck bonus of any kind, that bonus increases by 1.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val fearlessDefiance = TraitDef(
        id = "faith_fearless_defiance",
        name = "Fearless Defiance",
        category = TraitCategory.FAITH,
        description = "You gain a +1 trait bonus on all saving throws against fear effects. In addition, if you successfully save against such an effect, you receive a +1 trait bonus on attack rolls against your favored enemies for 1 round.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val firstMemoriesGnomeFaith = TraitDef(
        id = "faith_first_memories_gnome_faith",
        name = "First Memories (Gnome)",
        category = TraitCategory.FAITH,
        description = "You do not gain the normal list of spell-like abilities for the gnome magic racial trait. Instead, if you have a Wisdom of 11 of higher, you gain the following spell-like abilities:",
        source = "Pathfinder Companion: Gnomes of Golarion",
    )
    val focusedDisciple = TraitDef(
        id = "faith_focused_disciple",
        name = "Focused Disciple",
        category = TraitCategory.FAITH,
        description = "You gain a +2 trait bonus on saving throws against charm and compulsion effects.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val godclawDiscipleFaith = TraitDef(
        id = "faith_godclaw_disciple_faith",
        name = "Godclaw Disciple",
        category = TraitCategory.FAITH,
        description = "You worship the amalgamation of lawful deities known as the Godclaw. You gain a +2 trait bonus on Knowledge (religion) checks related to lawful deities, their clergy, their mythology, and their tenets. Additionally, Knowledge (religion) is a class skill for you. You must be of a lawful alignment to take this trait.",
        source = "Pathfinder Campaign Setting: Path of the Hellknight",
    )
    val heedfulReadinessFaith = TraitDef(
        id = "faith_heedful_readiness_faith",
        name = "Heedful Readiness",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : Once per day, you can add your Wisdom modifier to an initiative check.",
        source = "Pathfinder Player Companion: Divine Anthology",
    )
    val hellKnightInquisitorFaith = TraitDef(
        id = "faith_hell_knight_inquisitor_faith",
        name = "Hell Knight Inquisitor",
        category = TraitCategory.FAITH,
        description = "Order of the Chain : These Hell Knights prioritize capturing criminals and meting out strict justice. Order of the Gate : Hell Knights of the Gate use magic to pursue order and justice and to prevent crime. Order of the Godclaw : These Hell Knights brandish their faith as a weapon against chaos. Order of the Nail : Hell Knights of the Nail seek to stamp out the disorder of the wilds and defend frontier towns. Order of the Pyre : Hell Knights of the Pyre hunt cultists and crush all trappings of chaotic faiths. Order of the Rack : Hell Knights of the Rack seek to repress corruptive knowledge. Order of the Scourge : Hell Knights of the Scourge patiently root out corruption and organized crime.",
        source = "Pathfinder Campaign Setting: Path of the Hellknight",
    )
    val hereticsCautionFaith = TraitDef(
        id = "faith_heretics_caution_faith",
        name = "Heretic’s Caution",
        category = TraitCategory.FAITH,
        description = "You gain a +1 trait bonus on Bluff checks. This bonus increases to +3 on Bluff checks opposed by religious authorities’ Sense Motive checks.",
        source = "Pathfinder Player Companion: Disciple’s Doctrine",
    )
    val historyOfHeresy = TraitDef(
        id = "faith_history_of_heresy",
        name = "History of Heresy",
        category = TraitCategory.FAITH,
        description = "As long as you do not possess any levels in a class that grants divine spellcasting power, you gain a +1 trait bonus on all saving throws against divine spells.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val honest = TraitDef(
        id = "faith_honest",
        name = "Honest",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : You gain a +1 trait bonus on Diplomacy checks. This bonus increases to +2 when the Diplomacy check is made to influence those who are already friendly or helpful toward you.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val imperfectRecallFaith = TraitDef(
        id = "faith_imperfect_recall_faith",
        name = "Imperfect Recall",
        category = TraitCategory.FAITH,
        description = "Once per day while you are in danger or distracted, you gain a +3 bonus on a single Knowledge skill check.",
        source = "Pathfinder Player Companion: Disciple’s Doctrine",
    )
    val indomitableFaith = TraitDef(
        id = "faith_indomitable_faith",
        name = "Indomitable Faith",
        category = TraitCategory.FAITH,
        description = "You gain a +1 trait bonus on Will saves.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
        modifiers = listOf(StatModifier(StatTarget.SAVE_WILL, 1)),
    )
    val inspired = TraitDef(
        id = "faith_inspired",
        name = "Inspired",
        category = TraitCategory.FAITH,
        description = "Once per day as a free action , roll twice and take the better result on a skill check or ability check.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val irrepressible = TraitDef(
        id = "faith_irrepressible",
        name = "Irrepressible",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : You can use your Charisma modifier in place of your Wisdom modifier when attempting Will saving throws against charm and compulsion effects.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val loyaltyAcrossLifetimes = TraitDef(
        id = "faith_loyalty_across_lifetimes",
        name = "Loyalty across Lifetimes",
        category = TraitCategory.FAITH,
        description = "Your eidolon treats its Constitution score as if it were 2 points higher for the purposes of determining when its negative hit point total sends it back to its home plane. In addition, your eidolon gains a +1 trait bonus on Will saves against enchantment spells and effects.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val martialManuscript = TraitDef(
        id = "faith_martial_manuscript",
        name = "Martial Manuscript",
        category = TraitCategory.FAITH,
        description = "You gain a +2 trait bonus on rolls to confirm critical hits when you’re using an unarmed strike or monk weapon.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val maskedFaith = TraitDef(
        id = "faith_masked_faith",
        name = "Masked",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : Once per day, when attempting a Disguise check, roll twice and take the better result.",
        source = "Pathfinder Player Companion: Divine Anthology",
    )
    val meditativeRestFaith = TraitDef(
        id = "faith_meditative_rest_faith",
        name = "Meditative Rest",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : When you rest, you ignore the first time you are interrupted during that rest for the purposes of determining how long you need to rest in full to regain the capacity to regain spells, provided the interruption lasts no more than 15 minutes. If you cast spells during this interruption, you don’t count these against your daily limit of spells when you wake and prepare spells.",
        source = "Pathfinder Player Companion: Divine Anthology",
    )
    val mysteryInitiate = TraitDef(
        id = "faith_mystery_initiate",
        name = "Mystery Initiate",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : Once per day, you may reroll any Knowledge skill check. You must decide to use this ability after the first roll is made but before the results are revealed. You must take the second result, even if it is worse.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val naturalRitualistFaith = TraitDef(
        id = "faith_natural_ritualist_faith",
        name = "Natural Ritualist",
        category = TraitCategory.FAITH,
        description = "Once per week, you can build a small shrine of natural materials and pay your respects in a ritual that takes 15 minutes. Spellcasters can do this as part of their daily spell preparation. You gain a +2 trait bonus on Knowledge (nature) and Survival checks for 24 hours.",
        source = "Pathfinder Player Companion: Disciple’s Doctrine",
    )
    val necroticAuraWhisperingWay = TraitDef(
        id = "faith_necrotic_aura_whispering_way",
        name = "Necrotic Aura",
        category = TraitCategory.FAITH,
        description = "You gain a +1 trait bonus on saving throws against spells from the necromancy school or any effect that deals negative energy damage.",
    )
    val oathbound = TraitDef(
        id = "faith_oathbound",
        name = "Oathbound",
        category = TraitCategory.FAITH,
        description = "Once per day, you may reroll a saving throw against a charm or compulsion effect. You must take the second result even if it is worse.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val omen = TraitDef(
        id = "faith_omen",
        name = "Omen",
        category = TraitCategory.FAITH,
        description = "You gain a +1 trait bonus on Intimidate checks, and Intimidate is always a class skill for you. Once per day, you may attempt to demoralize an opponent as a swift action .",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "intimidate")),
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val pactServantFaith = TraitDef(
        id = "faith_pact_servant_faith",
        name = "Pact Servant",
        category = TraitCategory.FAITH,
        description = "You may treat Asmodeus as if he were a lawful neutral deity for the purposes of determining your own alignment as a cleric , inquisitor , or other divine spellcaster. You may not select the evil domain unless your own alignment also contains an evil aspect.",
        source = "Pathfinder Campaign Setting: Distant Shores",
    )
    val patientCalm = TraitDef(
        id = "faith_patient_calm",
        name = "Patient Calm",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : Choose one Craft or Profession skill. Whenever you take 10 with that skill, determine the result as if you had rolled a 12 instead of a 10.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val perpetualCompanion = TraitDef(
        id = "faith_perpetual_companion",
        name = "Perpetual Companion",
        category = TraitCategory.FAITH,
        description = "You gain a +2 trait bonus on all saving throws against fear effects whenever your eidolon is within 30 feet.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val planarSavant = TraitDef(
        id = "faith_planar_savant",
        name = "Planar Savant",
        category = TraitCategory.FAITH,
        description = "You may use your Charisma modifier when making Knowledge (planes) checks instead of your Intelligence modifier.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val principled = TraitDef(
        id = "faith_principled",
        name = "Principled",
        category = TraitCategory.FAITH,
        description = "You take a –2 penalty on Bluff checks and gain a +2 trait bonus on saving throws against charm , compulsion , and emotion effects.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val prophesied = TraitDef(
        id = "faith_prophesied",
        name = "Prophesied",
        category = TraitCategory.FAITH,
        description = "You gain a +1 trait bonus on Diplomacy checks and Intimidate checks when interacting with anyone familiar with you or your reputation.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val redeemerFaith = TraitDef(
        id = "faith_redeemer_faith",
        name = "Redeemer",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : When acting as a sponsor for an evil creature seeking redemption, your patience and kindness grant the creature a +3 bonus on its save rather than a +1 bonus.",
    )
    val reincarnated = TraitDef(
        id = "faith_reincarnated",
        name = "Reincarnated",
        category = TraitCategory.FAITH,
        description = "You gain a +2 trait bonus on saving throws against fear and death effects.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val riverAcumenFaith = TraitDef(
        id = "faith_river_acumen_faith",
        name = "River Acumen",
        category = TraitCategory.FAITH,
        description = "Benefit(s) You gain a +2 trait bonus on Swim checks in rivers or streams, and a +2 trait bonus on Survival checks to forage for food in or near a river or stream.",
        source = "Pathfinder Player Companion: People of the River",
    )
    val sacredConduit = TraitDef(
        id = "faith_sacred_conduit",
        name = "Sacred Conduit",
        category = TraitCategory.FAITH,
        description = "Whenever you channel energy , you gain a +1 trait bonus to the save DC of your channeled energy.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val sacredTouch = TraitDef(
        id = "faith_sacred_touch",
        name = "Sacred Touch",
        category = TraitCategory.FAITH,
        description = "As a standard action , you may automatically stabilize a dying creature merely by touching it.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val stClydwellSWardMendevCrusaders = TraitDef(
        id = "faith_st_clydwell_s_ward_mendev_crusaders",
        name = "Saint’s Ward (Crusaders)",
        category = TraitCategory.FAITH,
        description = "As a standard action, you can recite a holy chant that affects demons as if you were under the effect of a sanctuary spell (caster level equal to 1/2 your Hit Dice + your Charisma modifier).",
    )
    val scholarOfTheGreatBeyond = TraitDef(
        id = "faith_scholar_of_the_great_beyond",
        name = "Scholar of the Great Beyond",
        category = TraitCategory.FAITH,
        description = "You gain a +1 trait bonus on Knowledge (history) and Knowledge (planes) checks, and one of these skills (your choice) is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val schooledInquisitor = TraitDef(
        id = "faith_schooled_inquisitor",
        name = "Schooled Inquisitor",
        category = TraitCategory.FAITH,
        description = "You gain a +2 trait bonus on all Knowledge (planes) and Knowledge (religion) checks made to identify the abilities and weaknesses of creatures.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val secretKeeperFaith = TraitDef(
        id = "faith_secret_keeper_faith",
        name = "Secret Keeper",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : You gain a +3 trait bonus on Bluff checks when they are opposed by another’s Sense Motive check.",
        source = "Pathfinder Player Companion: Divine Anthology",
    )
    val selfSustainingFaith = TraitDef(
        id = "faith_self_sustaining_faith",
        name = "Self-Sustaining",
        category = TraitCategory.FAITH,
        description = "When you gain this trait, choose one of the following 0-level spells: create water , mending , purify food and drink , or stabilize . You can cast this spell once per day as a spell-like ability , using your character level as your caster level . Once chosen, this selection can’t change.",
        source = "Pathfinder Player Companion: Disciple’s Doctrine",
    )
    val spellIntuition = TraitDef(
        id = "faith_spell_intuition",
        name = "Spell Intuition",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : You gain a +1 trait bonus on Spellcraft checks, and Spellcraft becomes a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "spellcraft")),
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val spiritSense = TraitDef(
        id = "faith_spirit_sense",
        name = "Spirit Sense",
        category = TraitCategory.FAITH,
        description = "You gain a +2 trait bonus on Perception checks to avoid being surprised and to detect invisible or incorporeal creatures.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val stalwartOfTheSocietyPaladinPathfinderSociety = TraitDef(
        id = "faith_stalwart_of_the_society_paladin_pathfinder_society",
        name = "Stalwart of the Society (Paladin, Society)",
        category = TraitCategory.FAITH,
        description = "Your aura of courage class ability grants an additional +1 trait bonus on saving throws against fear effects.",
        source = "PCh:FG",
    )
    val strengthOfSubmissionFaith = TraitDef(
        id = "faith_strength_of_submission_faith",
        name = "Strength of Submission",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : Whenever you are under the effects of a compulsion effect, you gain a +1 trait bonus on attack and damage rolls.",
        source = "Pathfinder Player Companion: Divine Anthology",
    )
    val studentOfHistoryFaith = TraitDef(
        id = "faith_student_of_history_faith",
        name = "Student of History",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : You gain a +1 trait bonus on Knowledge (history) checks, and Knowledge (history) is a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "knowledge_history")),
        source = "Pathfinder Player Companion: Divine Anthology",
    )
    val tirelessAvenger = TraitDef(
        id = "faith_tireless_avenger",
        name = "Tireless Avenger",
        category = TraitCategory.FAITH,
        description = "When you’re in pursuit of one of your favored enemies , the DC for the Constitution check to avoid taking lethal damage during a forced march is 10 + 1 per extra hour, instead of 10 + 2 per extra hour.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val totemAspectFaith = TraitDef(
        id = "faith_totem_aspect_faith",
        name = "Totem Aspect",
        category = TraitCategory.FAITH,
        description = "You call upon your totem to grant you power. You gain a unique totem aspect that replaces one of the animal aspects granted to you by the animal focus feature. You must be a hunter or have access to the animal aspect class feature to select this trait, and you must choose the totem to which you belong. You gain access to the totem aspect listed for that clan, and you lose access to the animal aspect listed. Once made, this choice cannot be changed.",
        source = "Pathfinder Player Companion: Disciple’s Doctrine",
    )
    val traditionalistFaith = TraitDef(
        id = "faith_traditionalist_faith",
        name = "Traditionalist",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : You gain a +1 trait bonus on Knowledge (nobility) checks, and Knowledge (nobility) is a class skill for you.",
        source = "Pathfinder Player Companion: Divine Anthology",
    )
    val undauntedFaith = TraitDef(
        id = "faith_undaunted_faith",
        name = "Undaunted",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : You increase the DC to demoralize you with an Intimidate check by 2.",
        source = "Pathfinder Player Companion: Divine Anthology",
    )
    val unnaturalPresenceOldCults = TraitDef(
        id = "faith_unnatural_presence_old_cults",
        name = "Unnatural Presence (Old Cults)",
        category = TraitCategory.FAITH,
        description = "You can use your Intimidate skill to demoralize animals and vermin; Intimidate is a class skill for you.",
    )
    val unshackledFaith = TraitDef(
        id = "faith_unshackled_faith",
        name = "Unshackled",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : You gain a +1 trait bonus on Escape Artist checks, and Escape Artist is a class skill for you.",
        source = "Pathfinder Player Companion: Divine Anthology",
    )
    val untrainedScholarFaith = TraitDef(
        id = "faith_untrained_scholar_faith",
        name = "Untrained Scholar",
        category = TraitCategory.FAITH,
        description = "Benefit(s) : Once per day, you can attempt a Knowledge (geography), Knowledge (history) or Knowledge (local) check untrained with a +2 trait bonus .",
        source = "Pathfinder Player Companion: Divine Anthology",
    )
    val wandererSShroud = TraitDef(
        id = "faith_wanderer_s_shroud",
        name = "Wanderer’s Shroud",
        category = TraitCategory.FAITH,
        description = "Efforts to use the Diplomacy skill to gather information about you take a –1 penalty, and you gain a +1 trait bonus on all saving throws against scrying and mind-reading effects that allow saving throws.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val zealot = TraitDef(
        id = "faith_zealot",
        name = "Zealot (Gnome)",
        category = TraitCategory.FAITH,
        description = "Prerequisite: You must match the alignment of your chosen deity exactly. You gain a +1 trait bonus on Knowledge (religion) checks, and that skill is a class skill for you. As long as you remain completely faithful to the tenets of your faith (as determined by the GM), you never suffer from the Bleaching.",
        source = "Pathfinder Companion: Gnomes of Golarion",
    )
    val zealousStriker = TraitDef(
        id = "faith_zealous_striker",
        name = "Zealous Striker",
        category = TraitCategory.FAITH,
        description = "While you have the destruction judgment active, you gain a +1 trait bonus on damage rolls when attacking a foe who can cast divine spells and worships a different deity than you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )

    val all: List<TraitDef> = listOf(
        acclimatizeAlignmentFaith, acolyteOfApocryphaFaith, apprenticeFaith, arcaneScholarFaith, authoritarian, beaconOfFaith,
        birthmark, blessed, blessedTouchFaith, called, canonOfCoinFaith, caretaker,
        childOfTheTemple, chosenOneFaith, crusaderFaith, darkestBeforeDawnFaith, defyMadnessOldCults, devotedHealer,
        devoteeOfTheGreen, disdainfulDefender, doggedFaith, easeOfFaith, empyrealPantheonFaith, exaltedOfTheSocietyClericPathfinderSociety,
        faithfulFeedbackAnyReligion, fateSFavored, fearlessDefiance, firstMemoriesGnomeFaith, focusedDisciple, godclawDiscipleFaith,
        heedfulReadinessFaith, hellKnightInquisitorFaith, hereticsCautionFaith, historyOfHeresy, honest, imperfectRecallFaith,
        indomitableFaith, inspired, irrepressible, loyaltyAcrossLifetimes, martialManuscript, maskedFaith,
        meditativeRestFaith, mysteryInitiate, naturalRitualistFaith, necroticAuraWhisperingWay, oathbound, omen,
        pactServantFaith, patientCalm, perpetualCompanion, planarSavant, principled, prophesied,
        redeemerFaith, reincarnated, riverAcumenFaith, sacredConduit, sacredTouch, stClydwellSWardMendevCrusaders,
        scholarOfTheGreatBeyond, schooledInquisitor, secretKeeperFaith, selfSustainingFaith, spellIntuition, spiritSense,
        stalwartOfTheSocietyPaladinPathfinderSociety, strengthOfSubmissionFaith, studentOfHistoryFaith, tirelessAvenger, totemAspectFaith, traditionalistFaith,
        undauntedFaith, unnaturalPresenceOldCults, unshackledFaith, untrainedScholarFaith, wandererSShroud, zealot,
        zealousStriker,
    )
}

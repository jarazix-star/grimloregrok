package com.grimlore.app.content

import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.TraitCategory
import com.grimlore.app.model.TraitDef

object SocialTraits {
    val acrobat = TraitDef(
        id = "social_acrobat",
        name = "Acrobat",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 bonus on Acrobatics checks, and you take only a –2 penalty instead of the normal – 5 penalty when using the Climb skill to attempt an accelerated climb.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val adopted = TraitDef(
        id = "social_adopted",
        name = "Adopted",
        category = TraitCategory.SOCIAL,
        description = "As a result, you picked up a race trait from your adoptive parents and society, and may immediately select a race trait from your adoptive parents’ race.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val affableSocial = TraitDef(
        id = "social_affable_social",
        name = "Affable",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Diplomacy checks to gather information, and can do so in half the normal time. In addition, Diplomacy and Knowledge (local) are always class skills for you.",
    )
    val ambitious = TraitDef(
        id = "social_ambitious",
        name = "Ambitious",
        category = TraitCategory.SOCIAL,
        description = "You gain a +4 trait bonus on Diplomacy checks made to influence creatures with at least 5 Hit Dice more than you possess.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val amiableBlunderSocial = TraitDef(
        id = "social_amiable_blunder_social",
        name = "Amiable Blunder",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : Once per day when you fail a Diplomacy check by 5 or more and would cause an NPC’s attitude toward you to worsen, you can immediately attempt another Diplomacy check against the same DC as a free action . If you succeed at this second Diplomacy check, the character’s attitude doesn’t change, as though you had failed the original check by 4 or less.",
        source = "Pathfinder Player Companion: Champions of Balance",
    )
    val amiableBriberSocial = TraitDef(
        id = "social_amiable_briber_social",
        name = "Amiable Briber",
        category = TraitCategory.SOCIAL,
        description = "Your attempts to bribe others usually come off as playful or as a gag. The first time someone refuses a bribe you offer, that person’s attitude toward you doesn’t worsen, even if the offer would normally offend the person (as though you had failed a Diplomacy check by 5 or more).",
        source = "Pathfinder Player Companion: Adventurer’s Armory 2",
    )
    val ancestralArmorSocialTrait = TraitDef(
        id = "social_ancestral_armor_social_trait",
        name = "Ancestral Armor",
        category = TraitCategory.SOCIAL,
        description = "You begin play with a set of masterwork armor of your choice. You must be proficient in wearing this armor , and the armor’s total cost cannot exceed 300 gp.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val artisan = TraitDef(
        id = "social_artisan",
        name = "Artisan",
        category = TraitCategory.SOCIAL,
        description = "You gain a +2 trait bonus on a single Craft skill (your choice).",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val avidReader = TraitDef(
        id = "social_avid_reader",
        name = "Avid Reader",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : Choose one Knowledge skill. You can always choose to take 10 on checks with the chosen Knowledge skill, even when distracted or threatened .",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val balancedDeterminationSocial = TraitDef(
        id = "social_balanced_determination_social",
        name = "Balanced Determination",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : Once per day, before attempting a saving throw against a spell ability originating from another creature, you can invoke the determination of those dragons . You take 10 on the saving throw (treat the d20 die result as if it were a 10).",
        source = "Pathfinder Player Companion: Legacy of Dragons",
    )
    val bastard = TraitDef(
        id = "social_bastard",
        name = "Bastard",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Sense Motive checks, and Sense Motive is always a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "sense_motive")),
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val beastBond = TraitDef(
        id = "social_beast_bond",
        name = "Beast Bond",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 bonus on Handle Animal checks and Ride checks. One of these skills (your choice) is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val beastkin = TraitDef(
        id = "social_beastkin",
        name = "Beastkin",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) You gain a +1 trait bonus on Survival checks and can use speak with animals as a spell-like ability at will to communicate with the type of animal that raised you.",
        source = "Pathfinder Player Companion: Heroes of the Wild",
    )
    val bruisingIntellect = TraitDef(
        id = "social_bruising_intellect",
        name = "Bruising Intellect",
        category = TraitCategory.SOCIAL,
        description = "Intimidate is always a class skill for you, and you may use your Intelligence modifier when making Intimidate checks instead of your Charisma modifier.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val bully = TraitDef(
        id = "social_bully",
        name = "Bully",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Intimidate checks, and Intimidate is always a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "intimidate")),
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val calculatedBribe = TraitDef(
        id = "social_calculated_bribe",
        name = "Calculated Bribe",
        category = TraitCategory.SOCIAL,
        description = "Once per day while haggling with a merchant or striking a bargain with another intelligent creature, you can spend a number of gold pieces equal to your level × 10 in order to reroll a Diplomacy check you just made, before the results are revealed. You must take the result of the reroll, even if it’s worse than the original roll. In addition, you begin play with a set of extravagant noble’s clothes worth 100 gp.",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val canter = TraitDef(
        id = "social_canter",
        name = "Canter",
        category = TraitCategory.SOCIAL,
        description = "Anyone who attempts to use Bluff to deliver a secret message to you gains a +5 bonus on her Bluff check. When you attempt to intercept a secret message using Sense Motive , you gain a +5 trait bonus on the attempt.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val charming = TraitDef(
        id = "social_charming",
        name = "Charming",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus when you use Bluff or Diplomacy on a character that is (or could be) sexually attracted to you, and a +1 trait bonus to the save DC of any language-dependent spell you cast on such characters or creatures.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val childOfTheStreets = TraitDef(
        id = "social_child_of_the_streets",
        name = "Child of the Streets",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Sleight of Hand checks, and Sleight of Hand is always a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "sleight_of_hand")),
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val chipOnTheShoulderSocial = TraitDef(
        id = "social_chip_on_the_shoulder_social",
        name = "Chip on the Shoulder",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : Whenever a creature fails an Intimidate check against you, you gain a +2 trait bonus on your next Intimidate check against that creature and Intimidate is a class skill for you.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val civilized = TraitDef(
        id = "social_civilized",
        name = "Civilized",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Knowledge (nobility) checks and Knowledge (local) checks. Knowledge (local) is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val cleverWordplay = TraitDef(
        id = "social_clever_wordplay",
        name = "Clever Wordplay",
        category = TraitCategory.SOCIAL,
        description = "Choose one Charisma -based skill. You attempt checks with that skill using your Intelligence modifier instead of your Charisma modifier.",
    )
    val collectorGnomeSocial = TraitDef(
        id = "social_collector_gnome_social",
        name = "Collector (Gnome)",
        category = TraitCategory.SOCIAL,
        description = "Select one of the following skills:",
        source = "Pathfinder Companion: Gnomes of Golarion",
    )
    val competitive = TraitDef(
        id = "social_competitive",
        name = "Competitive",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : Whenever another creature within 30 feet attempts a skill check and you attempt a check with the same skill before the start of that creature’s next turn, you gain a +1 trait bonus on your check (this includes attempting an opposed skill check against the creature).",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val contagiousMettle = TraitDef(
        id = "social_contagious_mettle",
        name = "Contagious Mettle",
        category = TraitCategory.SOCIAL,
        description = "If you follow this code, you gain a +1 trait bonus on Will saves against fear. In addition, any allies adjacent to you receive a +1 morale bonus on Will saves against fear.",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val convincingLiar = TraitDef(
        id = "social_convincing_liar",
        name = "Convincing Liar",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Bluff or Intimidate checks and one of these skills (your choice) is a class skill for you.",
    )
    val criminal = TraitDef(
        id = "social_criminal",
        name = "Criminal",
        category = TraitCategory.SOCIAL,
        description = "Select one of the following skills: Disable Device , Intimidate , or Sleight of Hand . You gain a +1 trait bonus on that skill, and it is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val cuttingCondescensionSocial = TraitDef(
        id = "social_cutting_condescension_social",
        name = "Cutting Condescension",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Intimidate checks to force a creature to act friendly towards you, and can attempt such checks in half the normal time.",
        source = "Pathfinder Player Companion: Heroes of the Street",
    )
    val cynicalEarSocial = TraitDef(
        id = "social_cynical_ear_social",
        name = "Cynical Ear",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : Add 2 when determining your Hit Dice for Intimidate checks, and increase the DC or all Diplomacy checks against you by 2.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val destinedDiplomat = TraitDef(
        id = "social_destined_diplomat",
        name = "Destined Diplomat",
        category = TraitCategory.SOCIAL,
        description = "You gain a +2 trait bonus on Diplomacy checks toward outsiders , and Diplomacy is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val detectDisobedienceSocial = TraitDef(
        id = "social_detect_disobedience_social",
        name = "Detect Disobedience",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Sense Motive checks to detect when an underling is trying to hide something from you, and can attempt such checks instead of Perception checks to notice and react to a subordinate’s surprise attack against you.",
        source = "Pathfinder Player Companion: Champions of Corruption",
    )
    val dismantleOrder = TraitDef(
        id = "social_dismantle_order",
        name = "Dismantle Order",
        category = TraitCategory.SOCIAL,
        description = "Once per day, you can use detect law as a spell-like ability ( caster level 1st). If you have levels in a class that can cast detect law , your caster level for this spell-like ability is equal to that class level.",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val doublespeakSocial = TraitDef(
        id = "social_doublespeak_social",
        name = "Doublespeak",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Bluff checks to pass along secret messages.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val draconicDestinySocial = TraitDef(
        id = "social_draconic_destiny_social",
        name = "Draconic Destiny",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : When dying , you gain a +2 trait bonus on Constitution checks to become stable . In addition, you die from hit point loss only once your hit points equal or exceed a negative amount equal to your Constitution score + 2.",
        source = "Pathfinder Player Companion: Legacy of Dragons",
    )
    val dragonPactSocial = TraitDef(
        id = "social_dragon_pact_social",
        name = "Dragon Pact",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : Choose one category of true dragon (chromatic, metallic, primal, etc.). You gain a +1 trait bonus on Diplomacy checks against that category of dragon and a +1 trait bonus on Intimidate checks against all creatures of the dragon type that are not of the same category of true dragon .",
        source = "Pathfinder Player Companion: Legacy of Dragons",
    )
    val dragonHuntedSocial = TraitDef(
        id = "social_dragon_hunted_social",
        name = "Dragon-Hunted",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Will saves against fear effects, and against any saving throw from a spell or effect created by a dragon.",
        source = "Pathfinder Player Companion: Legacy of Dragons",
    )
    val drakeAnatomistSocial = TraitDef(
        id = "social_drake_anatomist_social",
        name = "Drake Anatomist",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +1 trait bonus on damage rolls against creatures with the dragon creature type, and a +2 trait bonus on Knowledge (arcana) checks to identify dragons and their special powers and vulnerabilities .",
        source = "Pathfinder Player Companion: Legacy of Dragons",
    )
    val drakeTrainedSocial = TraitDef(
        id = "social_drake_trained_social",
        name = "Drake-Trained",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Perception checks, and a +1 trait bonus on skill checks attempted as part of trying to influence a dragon.",
        source = "Pathfinder Player Companion: Legacy of Dragons",
    )
    val ecumenicalSocial = TraitDef(
        id = "social_ecumenical_social",
        name = "Ecumenical",
        category = TraitCategory.SOCIAL,
        description = "You gain a +2 trait bonus on Knowledge (religion) checks involving entities other than the most influential gods. You also gain a +2 trait bonus on Diplomacy checks to influence worshipers of such entities.",
        source = "Pathfinder Player Companion: Disciple’s Doctrine",
    )
    val elementalNegotiatorSocial = TraitDef(
        id = "social_elemental_negotiator_social",
        name = "Elemental Negotiator",
        category = TraitCategory.SOCIAL,
        description = "You have traveled to the Elemental Planes under the protection of a powerful group of merchants or spellcasters.",
        source = "Pathfinder Player Companion: Elemental Master’s Handbook",
    )
    val enemyOfSlavers = TraitDef(
        id = "social_enemy_of_slavers",
        name = "Enemy of Slavers",
        category = TraitCategory.SOCIAL,
        description = "You gain a +2 trait bonus on Diplomacy and Intimidate checks made to sway the minds of slavers and anyone who otherwise keeps innocent people against their will.",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val etymologistGnomeSocial = TraitDef(
        id = "social_etymologist_gnome_social",
        name = "Etymologist (Gnome)",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Linguistics checks, know one additional bonus language, and treat Linguistics as a class skill.",
        source = "Pathfinder Companion: Gnomes of Golarion",
    )
    val excellentPenmanshipSocialTrait = TraitDef(
        id = "social_excellent_penmanship_social_trait",
        name = "Excellent Penmanship",
        category = TraitCategory.SOCIAL,
        description = "You are a master of calligraphy.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val explorerGnomeSocial = TraitDef(
        id = "social_explorer_gnome_social",
        name = "Explorer (Gnome)",
        category = TraitCategory.SOCIAL,
        description = "At the beginning of each character level, select one desired terrain type from the following list:",
        source = "Pathfinder Companion: Gnomes of Golarion",
    )
    val fastTalker = TraitDef(
        id = "social_fast_talker",
        name = "Fast-Talker",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Bluff checks, and Bluff is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "bluff")),
    )
    val feralSpeech = TraitDef(
        id = "social_feral_speech",
        name = "Feral Speech",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) You gain one of the following languages of your choice as a bonus language: Aklo, Aquan, Auran, Giant, Ignan, or Sylvan.",
        source = "Pathfinder Player Companion: Heroes of the Wild",
    )
    val freeSpirit = TraitDef(
        id = "social_free_spirit",
        name = "Free Spirit",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +1 trait bonus on saving throws against language-dependent and effects with the sonic descriptor . In addition, the DC to Intimidate you increases by 2.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val friendInEveryTown = TraitDef(
        id = "social_friend_in_every_town",
        name = "Friend in Every Town",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on all Knowledge (local) checks and Diplomacy checks. One of these skills (your choice) is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val friendsInHighPlaces = TraitDef(
        id = "social_friends_in_high_places",
        name = "Friends in High Places",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : Whenever you are in an area in which you have used the Diplomacy skill to gather information, you gain a +1 trait bonus on Diplomacy and Intimidate checks. This bonus increases to +2 when dealing with government officials.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val friendsInLowPlacesSocial = TraitDef(
        id = "social_friends_in_low_places_social",
        name = "Friends in Low Places",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : Gathering information in lower quarters, such as vice dens and poorer districts, takes you 1d2 hours (instead of 1d4 hours). In addition, the attitudes of any destitute or impoverished NPCs you interact with begin one step closer to helpful.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val furyOfTheRedSocial = TraitDef(
        id = "social_fury_of_the_red_social",
        name = "Fury of the Red",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : If you ever take a class that requires you to select a draconic heritage, you must select a red dragon as your type. After successfully completing a charge attack, you gain a +2 trait bonus on Will saves for a full round.",
        source = "Pathfinder Player Companion: Legacy of Dragons",
    )
    val gestureExpertiseSocialTrait = TraitDef(
        id = "social_gesture_expertise_social_trait",
        name = "Gesture Expertise",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) You can use a sign language or gestural system to send complex messages quickly in combat, and with a successful DC 15 Linguistics check, you can express yourself clearly enough to communicate basic messages to people who do not understand your gestures. You gain a +2 trait bonus to send secret messages via gestures using the Bluff skill, and to understand gestures with the Linguistics skill.",
        source = "Pathfinder Player Companion: Black Markets",
    )
    val giftedSmugglerSocial = TraitDef(
        id = "social_gifted_smuggler_social",
        name = "Gifted Smuggler",
        category = TraitCategory.SOCIAL,
        description = "You have a knack for hiding goods on your person. Any small object you attempt to hide on your body is treated as an extraordinarily small object for the purpose of Sleight of Hand checks.",
        source = "Pathfinder Player Companion: Adventurer’s Armory 2",
    )
    val businessmanGnomeSocial = TraitDef(
        id = "social_businessman_gnome_social",
        name = "Gnomish Alchemist",
        category = TraitCategory.SOCIAL,
        description = "You gain a +2 trait bonus on all Craft (alchemy) checks.",
        source = "Pathfinder Companion: Gnomes of Golarion",
    )
    val gregarious = TraitDef(
        id = "social_gregarious",
        name = "Gregarious",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : Once per day, when you attempt a Diplomacy check to improve a creature’s attitude toward you, you may choose to reroll the check after the first roll is made but before the results are revealed. You must take the second result, even if it is worse.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val griefFilled = TraitDef(
        id = "social_grief_filled",
        name = "Grief-Filled",
        category = TraitCategory.SOCIAL,
        description = "You gain a +2 trait bonus on all saving throws against emotion spells and effects.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val grimOptimi = TraitDef(
        id = "social_grim_optimi",
        name = "Grim Optimism",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : As a standard action , you can joke about a troublesome situation to lighten the load of dealing with it for yourself and others. You and all allies within 30 feet who can hear you gain a +2 morale bonus on saving throws against fear and pain effects for 1d4 rounds. A character cannot benefit from this effect more than once in 24 hours.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val hardlyAFoolSocial = TraitDef(
        id = "social_hardly_a_fool_social",
        name = "Hardly a Fool",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Sense Motive checks and a +1 trait bonus on saving throws against illusion effects.",
    )
    val harvester = TraitDef(
        id = "social_harvester",
        name = "Harvester",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Profession (tanner) or Profession ( trapper ) checks, and you may make these checks as if you were trained in the skill even if you have no ranks. Additionally, you do not risk poisoning yourself whenever you handle or apply poison taken from a venomous creature.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val hellknightAncestry = TraitDef(
        id = "social_hellknight_ancestry",
        name = "Hell Knight Ancestry",
        category = TraitCategory.SOCIAL,
        description = "Join Our Discord!",
        source = "Pathfinder Chronicles – Cheliax: Empire of Devils",
    )
    val hunterSBlood = TraitDef(
        id = "social_hunter_s_blood",
        name = "Hunter’s Blood",
        category = TraitCategory.SOCIAL,
        description = "You earn a +1 trait bonus on Diplomacy when used to gather information, Knowledge (religion), and Survival when used for tracking when related to an undead quarry. Choose one as these as a class skill. The undead have a +1 bonus on any roll to learn about you, as your family’s fame precedes you.",
    )
    val imposingScion = TraitDef(
        id = "social_imposing_scion",
        name = "Imposing Scion",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Intimidate checks. If your bloodline is keyed to a specific creature type, your trait bonus increases to +2 when interacting with creatures of that type.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val inexorableAuthoritySocial = TraitDef(
        id = "social_inexorable_authority_social",
        name = "Inexorable Authority",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Intimidate checks when enforcing or pronouncing a lawful judgment that you’re legitimately deputed to enforce or pronounce.",
        source = "Pathfinder Player Companion: Champions of Balance",
    )
    val influence = TraitDef(
        id = "social_influence",
        name = "Influence",
        category = TraitCategory.SOCIAL,
        description = "Choose one of the following skills: Diplomacy , Intimidate , or Sense Motive . You gain a +1 trait bonus on that skill, and it is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val keenEarSocial = TraitDef(
        id = "social_keen_ear_social",
        name = "Keen Ear",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You can always take 10 on Perception checks, even when stress and distractions would normally prevent you from doing so.",
        source = "Pathfinder Player Companion: Heroes of the Street",
    )
    val kingInWaitingSocial = TraitDef(
        id = "social_king_in_waiting_social",
        name = "King in Waiting",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +1 trait bonus on saves to resist curses and spells with the curse descriptor and a +3 trait bonus on saves to resist curses originating from a linnorm .",
        source = "Pathfinder Player Companion: Legacy of Dragons",
    )
    val knowingTheEnemy = TraitDef(
        id = "social_knowing_the_enemy",
        name = "Knowing the Enemy",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on checks with the Knowledge skill corresponding to your first favored enemy choice, and that Knowledge skill is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val lawEnforcer = TraitDef(
        id = "social_law_enforcer",
        name = "Law Enforcer",
        category = TraitCategory.SOCIAL,
        description = "You receive a +2 bonus on Sense Motive checks to gain a hunch from social situations, and begin play with a pair of masterwork manacles.",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val lifeOfToil = TraitDef(
        id = "social_life_of_toil",
        name = "Life of Toil",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Fortitude saves.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val lostNobility = TraitDef(
        id = "social_lost_nobility",
        name = "Lost Nobility",
        category = TraitCategory.SOCIAL,
        description = "Join Our Discord!",
        source = "Pathfinder Chronicles – Cheliax: Empire of Devils",
    )
    val maestroOfSociety = TraitDef(
        id = "social_maestro_of_society",
        name = "Maestro of the Society (Bard, Society)",
        category = TraitCategory.SOCIAL,
        description = "Prerequisite: You must have the bardic performance class feature. You may use bardic performance 3 additional rounds per day.",
    )
    val markedByUnknownForcesSocial = TraitDef(
        id = "social_marked_by_unknown_forces_social",
        name = "Marked by Unknown Forces",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You may cast light three times per day as a spell-like ability , but this ability only targets the palm of your hand, and it manifests as a glowing sigil representing your ominous birth—a holy or unholy symbol, a demonic symbol, or perhaps some other distinctive marking established by you and your GM. Those who recognize this symbol have a starting attitude toward you of one step closer to friendly (if they are followers of or scholars studying the sign) or one step closer to hostile (if they are opposed to the sign or its followers).",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val masterMessengerSocial = TraitDef(
        id = "social_master_messenger_social",
        name = "Master Messenger",
        category = TraitCategory.SOCIAL,
        description = "Your secret messages are rarely misunderstood. If you fail your Bluff check to pass a simple message by 5 or more, you deliver no message instead of delivering the wrong message.",
        source = "Pathfinder Player Companion: Adventurer’s Armory 2",
    )
    val mediatorSocial = TraitDef(
        id = "social_mediator_social",
        name = "Mediator",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You receive a +1 trait bonus on Diplomacy checks. In addition, you receive a +1 trait bonus to the DC of any charm or compulsion effect that does not provide ongoing control and results in peaceful acts, such as calm emotions , sleep , or a suggestion to lay down arms.",
    )
    val memorable = TraitDef(
        id = "social_memorable",
        name = "Memorable",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : When you modify a character’s attitude with the Diplomacy or Intimidate skill, the attitude change lasts 1-1/2 times longer than it otherwise would. Whenever you create a fear or mind-affecting effect that imposes a penalty or bonus with a duration of at least 2 rounds, it lasts 1 additional round after it would normally end.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val mentored = TraitDef(
        id = "social_mentored",
        name = "Mentored",
        category = TraitCategory.SOCIAL,
        description = "Choose a single Craft , Perform , or Profession skill. You gain a +1 trait bonus on checks with that skill. You also gain a +1 trait bonus when you aid another ‘s skill check with any skill.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val mercenary = TraitDef(
        id = "social_mercenary",
        name = "Mercenary",
        category = TraitCategory.SOCIAL,
        description = "You gain a +2 trait bonus on Diplomacy , Intimidate , and Sense Motive checks made while negotiating payment for a quest or a service that you provide.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val merchant = TraitDef(
        id = "social_merchant",
        name = "Merchant",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on any Appraise and Sense Motive checks you attempt while bargaining for the price of goods. Appraise is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val mockGladiatorSocial = TraitDef(
        id = "social_mock_gladiator_social",
        name = "Mock Gladiator",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You take no penalty on attack rolls when dealing nonlethal damage with that weapon, and once per day if you score a critical hit with the weapon, you can immediately attempt an Intimidate check to demoralize your target.",
        source = "Pathfinder Player Companion: Heroes of the Street",
    )
    val naturalBornLeader = TraitDef(
        id = "social_natural_born_leader",
        name = "Natural-Born Leader",
        category = TraitCategory.SOCIAL,
        description = "All cohorts, followers, or summoned creatures under your leadership gain a +1 morale bonus on Will saves to avoid mind-affecting effects. If you ever take the Leadership feat, you gain a +1 trait bonus to your Leadership score.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val nobleSavage = TraitDef(
        id = "social_noble_savage",
        name = "Noble Savage",
        category = TraitCategory.SOCIAL,
        description = "You gain a +2 trait bonus on Diplomacy and Perform checks when dealing with people of high social standing.",
    )
    val nonchalantThuggery = TraitDef(
        id = "social_nonchalant_thuggery",
        name = "Nonchalant Thuggery",
        category = TraitCategory.SOCIAL,
        description = "Join Our Discord!",
        source = "Pathfinder Chronicles – Cheliax: Empire of Devils",
    )
    val ordinary = TraitDef(
        id = "social_ordinary",
        name = "Ordinary",
        category = TraitCategory.SOCIAL,
        description = "You gain a + 4 trait bonus on Stealth checks whenever you attempt to hide in a crowd.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val orphaned = TraitDef(
        id = "social_orphaned",
        name = "Orphaned",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Survival checks, and Survival is always a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "survival")),
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val outsiderEnemySocialTrait = TraitDef(
        id = "social_outsider_enemy_social_trait",
        name = "Outsider Enemy",
        category = TraitCategory.SOCIAL,
        description = "One of your ancestors was a conjurer who specialized in binding outsiders of a particular type. You have inherited some of his skills, but also some of his enemies.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val packSavvySocial = TraitDef(
        id = "social_pack_savvy_social",
        name = "Pack Savvy",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +3 trait bonus on Charisma -based skill checks when dealing with gnolls .",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val passionateInertiaSocial = TraitDef(
        id = "social_passionate_inertia_social",
        name = "Passionate Inertia",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Will saves to resist having your mind changed about something, but you take a –1 penalty on Will saves to resist temptation and compulsions you might reasonably be already inclined toward.",
        source = "Pathfinder Player Companion: Champions of Corruption",
    )
    val povertyStricken = TraitDef(
        id = "social_poverty_stricken",
        name = "Poverty-Stricken",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 bonus on Survival checks, and Survival is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val practicedDisruptorSocial = TraitDef(
        id = "social_practiced_disruptor_social",
        name = "Practiced Disruptor",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You can attempt Knowledge (arcana) checks untrained; if you have ranks in that skill, you instead gain a +1 trait bonus on those checks. The concentration DC to cast a spell defensively in your threatened area increases by 1.",
        source = "Pathfinder Player Companion: Heroes of the Street",
    )
    val princessFemale = TraitDef(
        id = "social_princess_female",
        name = "Prince/Princess",
        category = TraitCategory.SOCIAL,
        description = "Join Our Discord!",
        source = "Pathfinder Companion: Qadira, Gateway to the East",
    )
    val questingHellKnightSocial = TraitDef(
        id = "social_questing_hell_knight_social",
        name = "Questing Hell Knight",
        category = TraitCategory.SOCIAL,
        description = "You are a quick study when it comes to local laws. Once per day, you can attempt a Knowledge (local) check untrained to recall information about local laws, rulers, and popular locations. Additionally, you gain a +1 trait bonus on Knowledge (local) checks, and Knowledge (local) is a class skill for you. You must be of a lawful alignment to take this trait.",
        source = "Pathfinder Campaign Setting: Path of the Hellknight",
    )
    val relicProof = TraitDef(
        id = "social_relic_proof",
        name = "Relic-Proof",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on saving throws against effects produced by spell completion and spell trigger items.",
    )
    val restForTheWickedSocial = TraitDef(
        id = "social_rest_for_the_wicked_social",
        name = "Rest for the Wicked",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You heal temporary ability damage at a rate of 3 points per day of complete bed rest. A normal night of rest (8 hours) still heals you at a rate of only 1 point of temporary ability damage per night of rest.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val richParents = TraitDef(
        id = "social_rich_parents",
        name = "Rich Parents",
        category = TraitCategory.SOCIAL,
        description = "Your starting wealth increases to 900 gp.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val ruggedDragonHunterSocial = TraitDef(
        id = "social_rugged_dragon_hunter_social",
        name = "Rugged Dragon Hunter",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Survival checks to track dragons . If you have the favored terrain class ability, add a +1 bonus to check for skills affected by this ability, as long as you’re using these skills in regards to a dragon.",
        source = "Pathfinder Player Companion: Legacy of Dragons",
    )
    val savage = TraitDef(
        id = "social_savage",
        name = "Savage",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Knowledge (nature) checks and a +1 trait bonus on Survival checks to get along in the wild. Knowledge (nature) is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val savant = TraitDef(
        id = "social_savant",
        name = "Savant",
        category = TraitCategory.SOCIAL,
        description = "Choose a performance type. You gain a +2 trait bonus on all Perform checks made using that performance type. Perform is always a class skill for you.",
    )
    val seafaringReputationSocial = TraitDef(
        id = "social_seafaring_reputation_social",
        name = "Seafaring Reputation (Social)",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Diplomacy and Intimidate checks against sailors and residents of regions that know of your crew or ship.",
        source = "Pathfinder Player Companion: Heroes of the Street",
    )
    val secretKeeper = TraitDef(
        id = "social_secret_keeper",
        name = "Secret-Keeper",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Bluff checks and a +1 trait bonus on saving throws against divinations , domination effects, and effects that would compel you to speak the truth.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val seeker = TraitDef(
        id = "social_seeker",
        name = "Seeker",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Perception checks, and Perception is always a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "perception")),
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val selfReliant = TraitDef(
        id = "social_self_reliant",
        name = "Self-Reliant",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) When attempting Craft checks, you take no penalty when using improvised tools. At the GM’s discretion, you can attempt certain Craft checks even when no tools are available, though you take a –2 penalty.",
        source = "Pathfinder Player Companion: Heroes of the Wild",
    )
    val signatureMovesSocial = TraitDef(
        id = "social_signature_moves_social",
        name = "Signature Moves",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : Your starting equipment includes a single masterwork item worth less than 900 gp, and you gain a +1 trait bonus on Bluff and Intimidate checks while wielding this item in one or both hands.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val simpleDisciple = TraitDef(
        id = "social_simple_disciple",
        name = "Simple Disciple",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on checks with a Profession or Craft skill of your choice.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val snowbound = TraitDef(
        id = "social_snowbound",
        name = "Snowbound",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +1 trait bonus on saving throws against cold effects and a +2 trait bonus on Fortitude saves against the effects of cold weather.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val studentOfPhilosophy = TraitDef(
        id = "social_student_of_philosophy",
        name = "Student of Philosophy",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You can use your Intelligence modifier in place of your Charisma modifier on Diplomacy checks to persuade others and on Bluff checks to convince others that a lie is true. (This trait does not affect Diplomacy checks to gather information or Bluff checks to feint in combat).",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val styleSage = TraitDef(
        id = "social_style_sage",
        name = "Style Sage",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on checks with your choice of either Knowledge (local) or Knowledge (history), and the one you choose is always a class skill for you. In addition, you gain a +1 trait bonus on Diplomacy checks made to gather information about any person with levels in monk .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val subjectiveTruthSocial = TraitDef(
        id = "social_subjective_truth_social",
        name = "Subjective Truth",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Bluff checks to lie, provided the person you’re lying to has never known you to lie to him. Failing this check counts as being caught in a lie by the target, negating any future use of this bonus against that person.",
        source = "Pathfinder Player Companion: Champions of Corruption",
    )
    val supportive = TraitDef(
        id = "social_supportive",
        name = "Supportive",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +1 trait bonus on skill checks to use the aid another action.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val suspicious = TraitDef(
        id = "social_suspicious",
        name = "Suspicious",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Sense Motive checks, and Sense Motive is always a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "sense_motive")),
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val talented = TraitDef(
        id = "social_talented",
        name = "Talented",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on checks with a single Perform skill (your choice), and all Perform skills are always class skills for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val tirelessLogic = TraitDef(
        id = "social_tireless_logic",
        name = "Tireless Logic",
        category = TraitCategory.SOCIAL,
        description = "Once per day when you make an Intelligence -based skill check or ability check, you can roll twice and take the better result.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val tropicalUpbringing = TraitDef(
        id = "social_tropical_upbringing",
        name = "Tropical Upbringing",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +1 trait bonus on saving throws against fire effects and a +2 trait bonus on Fortitude saves against the effects of hot weather.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val trustworthy = TraitDef(
        id = "social_trustworthy",
        name = "Trustworthy",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Bluff checks made to fool someone. You also gain a +1 trait bonus on Diplomacy checks, and Diplomacy is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val truthSAgent = TraitDef(
        id = "social_truth_s_agent",
        name = "Truth’s Agent",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on all Diplomacy checks made to gather information and all Knowledge (local) checks. Knowledge (local) is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val unabashedGallSocial = TraitDef(
        id = "social_unabashed_gall_social",
        name = "Unabashed Gall",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : Whenever you commit an unexpected and outrageously unlawful act (such as knowingly destroying or stealing something) that would elicit a hostile response from another creature, you may attempt a Bluff check opposed by the opponent’s Sense Motive check. If you’re successful, you and any allies who were willfully expecting your unlawful deed may act in a surprise round. For each ally willfully expecting your unlawful deed, you take a cumulative –2 penalty on your Bluff check. If your Bluff check fails, there is no surprise round. Regardless of whether your Bluff check succeeds, you and any allies willfully taking advantage of your unlawful deed treat your initiative checks for the duration of combat as though you had each rolled a 1.",
        source = "Pathfinder Player Companion: Champions of Balance",
    )
    val unintentionalLinguist = TraitDef(
        id = "social_unintentional_linguist",
        name = "Unintentional Linguist",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on all Linguistics checks, and you begin play knowing one of the following languages (in addition to those granted by your race and Intelligence modifier): Abyssal, Aquan, Celestial, Ignan, Infernal, Protean, or Terran.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val unnaturalRevenge = TraitDef(
        id = "social_unnatural_revenge",
        name = "Unnatural Revenge",
        category = TraitCategory.SOCIAL,
        description = "You gain a +2 trait bonus on all Intimidate checks against creatures of the animal , fey , or plant type, and Intimidate is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val unpredictable = TraitDef(
        id = "social_unpredictable",
        name = "Unpredictable",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Bluff checks, and Bluff is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val untappedPotentialSocial = TraitDef(
        id = "social_untapped_potential_social",
        name = "Untapped Potential",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : Once per day, you can cast detect psychic significance or telekinetic projectile as a spell-like ability , with a caster level equal to your character level.",
        source = "Pathfinder Player Companion: Legacy of Dragons",
    )
    val unwelcomeBusinessSocial = TraitDef(
        id = "social_unwelcome_business_social",
        name = "Unwelcome Business",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Disguise or Sleight of Hand checks, and that skill becomes a class skill for you. In addition, choose one humanoid species; you ignore the –2 penalty on Disguise checks to disguise yourself as a member of that species.",
        source = "Pathfinder Player Companion: Merchant’s Manifest",
    )
    val veiledDisciple = TraitDef(
        id = "social_veiled_disciple",
        name = "Veiled Disciple",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on Bluff checks made to pass secret messages and a +1 trait bonus on saving throws against charm and compulsion effects.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val vigilantSpycatcherSocial = TraitDef(
        id = "social_vigilant_spycatcher_social",
        name = "Vigilant Spycatcher",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : If you roll less than 10 on Perception checks to see through disguises, determine your result as if you had rolled 10.",
        source = "Pathfinder Player Companion: Heroes of the Street",
    )
    val wanderlust = TraitDef(
        id = "social_wanderlust",
        name = "Wanderlust",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : Treat your base land speed as 10 feet higher when determining your overland speed.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val wastelandVagrantSocial = TraitDef(
        id = "social_wasteland_vagrant_social",
        name = "Wasteland Vagrant",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : When you gain this trait, pick one type of wasteland from the following list: blighted, Abyssal, desert, or waterlogged. You gain a +2 trait bonus on Survival checks in that type of wasteland terrain. (The GM determines whether terrain falls into the chosen type of wasteland.) Once you choose a type of wasteland terrain to gain this benefit in, you cannot change it later.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val weatheredEmissary = TraitDef(
        id = "social_weathered_emissary",
        name = "Weathered Emissary",
        category = TraitCategory.SOCIAL,
        description = "You gain a +1 trait bonus on all Linguistics and Survival checks, and Linguistics is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val wickedLeaderSocial = TraitDef(
        id = "social_wicked_leader_social",
        name = "Wicked Leader",
        category = TraitCategory.SOCIAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Charisma checks against evil creatures.",
    )
    val withoutAPast = TraitDef(
        id = "social_without_a_past",
        name = "Without a Past",
        category = TraitCategory.SOCIAL,
        description = "You earn +1 trait bonus to Bluff and Linguistics when used to forge documents, and choose one as a class skill.",
    )
    val worldly = TraitDef(
        id = "social_worldly",
        name = "Worldly",
        category = TraitCategory.SOCIAL,
        description = "Once per day when attempting a skill check for a skill you’re untrained in, you can roll twice and take the better result.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )

    val all: List<TraitDef> = listOf(
        acrobat, adopted, affableSocial, ambitious, amiableBlunderSocial, amiableBriberSocial,
        ancestralArmorSocialTrait, artisan, avidReader, balancedDeterminationSocial, bastard, beastBond,
        beastkin, bruisingIntellect, bully, calculatedBribe, canter, charming,
        childOfTheStreets, chipOnTheShoulderSocial, civilized, cleverWordplay, collectorGnomeSocial, competitive,
        contagiousMettle, convincingLiar, criminal, cuttingCondescensionSocial, cynicalEarSocial, destinedDiplomat,
        detectDisobedienceSocial, dismantleOrder, doublespeakSocial, draconicDestinySocial, dragonPactSocial, dragonHuntedSocial,
        drakeAnatomistSocial, drakeTrainedSocial, ecumenicalSocial, elementalNegotiatorSocial, enemyOfSlavers, etymologistGnomeSocial,
        excellentPenmanshipSocialTrait, explorerGnomeSocial, fastTalker, feralSpeech, freeSpirit, friendInEveryTown,
        friendsInHighPlaces, friendsInLowPlacesSocial, furyOfTheRedSocial, gestureExpertiseSocialTrait, giftedSmugglerSocial, businessmanGnomeSocial,
        gregarious, griefFilled, grimOptimi, hardlyAFoolSocial, harvester, hellknightAncestry,
        hunterSBlood, imposingScion, inexorableAuthoritySocial, influence, keenEarSocial, kingInWaitingSocial,
        knowingTheEnemy, lawEnforcer, lifeOfToil, lostNobility, maestroOfSociety, markedByUnknownForcesSocial,
        masterMessengerSocial, mediatorSocial, memorable, mentored, mercenary, merchant,
        mockGladiatorSocial, naturalBornLeader, nobleSavage, nonchalantThuggery, ordinary, orphaned,
        outsiderEnemySocialTrait, packSavvySocial, passionateInertiaSocial, povertyStricken, practicedDisruptorSocial, princessFemale,
        questingHellKnightSocial, relicProof, restForTheWickedSocial, richParents, ruggedDragonHunterSocial, savage,
        savant, seafaringReputationSocial, secretKeeper, seeker, selfReliant, signatureMovesSocial,
        simpleDisciple, snowbound, studentOfPhilosophy, styleSage, subjectiveTruthSocial, supportive,
        suspicious, talented, tirelessLogic, tropicalUpbringing, trustworthy, truthSAgent,
        unabashedGallSocial, unintentionalLinguist, unnaturalRevenge, unpredictable, untappedPotentialSocial, unwelcomeBusinessSocial,
        veiledDisciple, vigilantSpycatcherSocial, wanderlust, wastelandVagrantSocial, weatheredEmissary, wickedLeaderSocial,
        withoutAPast, worldly,
    )
}

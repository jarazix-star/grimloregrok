package com.grimlore.app.content

import com.grimlore.app.model.TraitCategory
import com.grimlore.app.model.TraitDef

object Drawbacks {
    val anxious = TraitDef(
        id = "drawback_anxious",
        name = "Anxious",
        category = TraitCategory.DRAWBACK,
        description = "You take a –2 penalty on Diplomacy checks and must speak slowly due to the concentration required. Unless stated otherwise, you are assumed to not be speaking at a volume above a whisper.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val attached = TraitDef(
        id = "drawback_attached",
        name = "Attached",
        category = TraitCategory.DRAWBACK,
        description = "The GM chooses the object of your attachment. Whenever the object of your attachment is either threatened, in danger, or in someone else’s possession, you take a –1 penalty on Will saves and a –2 penalty on saves against fear effects. If the person or object to which you’re attached is ever lost, killed, or destroyed, exchange this drawback for the Doubt drawback.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val avarice = TraitDef(
        id = "drawback_avarice",
        name = "Avarice",
        category = TraitCategory.DRAWBACK,
        description = "Whenever monetary treasure is divided, you must end up with a greater share of that treasure than your companions or you’re wracked with feelings of jealousy and ill will. When treasure is divided, if you do not end up with at least 10% more treasure than any other individual companion does, you have a hard time being helpful to your allies. You become irritable, and can’t take the aid another action for the next week.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val betrayed = TraitDef(
        id = "drawback_betrayed",
        name = "Betrayed",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) : You can roll twice and take the lower result on Sense Motive checks to get hunches. You cannot reroll this result, even if you have another ability that would normally allow you to do so.",
        source = "Pathfinder Player Companion: Spymaster’s Handbook",
    )
    val bitter = TraitDef(
        id = "drawback_bitter",
        name = "Bitter",
        category = TraitCategory.DRAWBACK,
        description = "When you receive healing from an ally’s class feature, spell, or spell-like ability , reduce the amount of that healing by 1 hit point.",
        source = "Pathfinder Player Companion: Antihero’s Handbook",
    )
    val burned = TraitDef(
        id = "drawback_burned",
        name = "Burned",
        category = TraitCategory.DRAWBACK,
        description = "You take a –1 penalty on saving throws against fire effects.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val condescending = TraitDef(
        id = "drawback_condescending",
        name = "Condescending",
        category = TraitCategory.DRAWBACK,
        description = "You take a –5 penalty on Diplomacy and Intimidate checks to improve other creatures’ attitudes toward you.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val cowardly = TraitDef(
        id = "drawback_cowardly",
        name = "Cowardly",
        category = TraitCategory.DRAWBACK,
        description = "Your base speed when frightened and fleeing increases by 5 feet, and the penalties you take from having the cowering , frightened , panicked , or shaken conditions increase by 1. If you would normally be immune to fear , you do not take these penalties but instead lose your immunity to fear (regardless of its source).",
        source = "Pathfinder Player Companion: Antihero’s Handbook",
    )
    val cruelty = TraitDef(
        id = "drawback_cruelty",
        name = "Cruelty",
        category = TraitCategory.DRAWBACK,
        description = "Whenever you are engaged in combat and there are dying or helpless foes within 30 feet, you take a –2 penalty on attack rolls against foes who are neither dying nor helpless .",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val dependent = TraitDef(
        id = "drawback_dependent",
        name = "Dependent",
        category = TraitCategory.DRAWBACK,
        description = "Whenever you fail a Diplomacy check, you become shaken for 1 hour.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val doubt = TraitDef(
        id = "drawback_doubt",
        name = "Doubt",
        category = TraitCategory.DRAWBACK,
        description = "Whenever you fail a skill or ability check, you take a –4 penalty on that type of skill or ability check for the next hour.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val emptyMask = TraitDef(
        id = "drawback_empty_mask",
        name = "Empty Mask",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) : You take a –1 penalty on Will saving throws against compulsions. This penalty increases to –2 against foes who know your true identity.",
        source = "Pathfinder Player Companion: Spymaster’s Handbook",
    )
    val entomophobe = TraitDef(
        id = "drawback_entomophobe",
        name = "Entomophobe",
        category = TraitCategory.DRAWBACK,
        description = "You take a –2 penalty on attacks against vermin , and you take a –2 penalty on saving throws against the nauseated condition of a swarm’s distraction ability.",
        source = "Pathfinder Player Companion: Antihero’s Handbook",
    )
    val envy = TraitDef(
        id = "drawback_envy",
        name = "Envy",
        category = TraitCategory.DRAWBACK,
        description = "For each day you spend without stealing at least 10 gp worth of valuables or other wealth, attempt a DC 20 Will save. If you fail, you take a cumulative –1 penalty on Will and Reflex saving throws and concentration checks (up to a –5 penalty). If you succeed, the penalty is reset to 0.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val familyTies = TraitDef(
        id = "drawback_family_ties",
        name = "Family Ties",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) When a family member makes a request of you, you must fulfill that request or take a –2 penalty on all Wisdom – and Charisma -based ability checks and skill checks until you either do what was requested or succeed at a DC 20 Will saving throw, which you can attempt once per day at the start of each day. You can’t take this drawback if you have no family. If you ever lose your family or lose contact with your family, exchange this drawback for the Doubt drawback.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val feyTaken = TraitDef(
        id = "drawback_fey_taken",
        name = "Fey-Taken",
        category = TraitCategory.DRAWBACK,
        description = "You take a –2 penalty on saving throws against disease , illusions, and poison of all kinds, as well as against the spells, spell-like abilities , and supernatural abilities of fey .",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val forgetful = TraitDef(
        id = "drawback_forgetful",
        name = "Forgetful",
        category = TraitCategory.DRAWBACK,
        description = "Whenever you leave a location you have been at for longer than 1 hour, you must attempt a DC 10 Wisdom check. If you fail, you leave behind one random mundane item (a purse of money counts as an item).",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val foulBrand = TraitDef(
        id = "drawback_foul_brand",
        name = "Foul Brand",
        category = TraitCategory.DRAWBACK,
        description = "You have the symbol of an evil deity burned into your flesh. If the symbol is on your hand, you take a –1 penalty on Disable Device , Disguise , and Sleight of Hand checks. If the symbol is on your face, you take a –2 penalty on Bluff , Diplomacy , and Disguise checks.",
        source = "Pathfinder Player Companion: Champions of Corruption",
    )
    val guiltyFraud = TraitDef(
        id = "drawback_guilty_fraud",
        name = "Guilty Fraud",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) : You take a –4 penalty on Bluff checks against creatures with an attitude toward you of indifferent or better.",
        source = "Pathfinder Player Companion: Spymaster’s Handbook",
    )
    val haunted = TraitDef(
        id = "drawback_haunted",
        name = "Haunted",
        category = TraitCategory.DRAWBACK,
        description = "You take a –2 penalty on saves against spells with the evil descriptor .",
        source = "Pathfinder Player Companion: Antihero’s Handbook",
    )
    val hauntingRegret = TraitDef(
        id = "drawback_haunting_regret",
        name = "Haunting Regret",
        category = TraitCategory.DRAWBACK,
        description = "You take a –2 penalty on saving throws against the distraction ability of swarms and mind-affecting effects and on concentration checks.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val headstrong = TraitDef(
        id = "drawback_headstrong",
        name = "Headstrong",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) Whenever you witness an action or hear an argument that contradicts your alignment , you must attempt to stop or correct that action or argument. If you either don’t try to stop it or fail in your attempt to stop it (as adjudicated by the GM), you are shaken for 1 hour.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val hedonistic = TraitDef(
        id = "drawback_hedonistic",
        name = "Hedonistic",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) Whenever you spend a day without gaining reward or treasure (at least 10 or more gold pieces) or spending an hour on entertainment or pleasure, attempt a DC 20 Fortitude save at the end of that day. If you fail, you begin the next day fatigued . This fatigue lasts 4 hours, or until you receive a reward or sufficient entertainment or pleasure.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val helpless = TraitDef(
        id = "drawback_helpless",
        name = "Helpless",
        category = TraitCategory.DRAWBACK,
        description = "The first time per combat encounter that an ally within 30 feet falls unconscious or dies as the result of an attack, you are dazed until the end of your next turn.",
        source = "Pathfinder Player Companion: Antihero’s Handbook",
    )
    val impatient = TraitDef(
        id = "drawback_impatient",
        name = "Impatient",
        category = TraitCategory.DRAWBACK,
        description = "You can’t delay or ready actions, and if you are the last of your allies to act in a round of combat, you take a –1 penalty on ability checks, attack rolls , saving throws, and skill checks.",
        source = "Pathfinder Player Companion: Antihero’s Handbook",
    )
    val infamous = TraitDef(
        id = "drawback_infamous",
        name = "Infamous",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) : You and your apparent allies take a –4 penalty on Diplomacy checks to interact with law-abiding citizens (except enemies of the authority that accused you).",
        source = "Pathfinder Player Companion: Spymaster’s Handbook",
    )
    val informationOverload = TraitDef(
        id = "drawback_information_overload",
        name = "Information Overload",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) : You take a –2 penalty on all Knowledge checks, and if you fail a Knowledge check by 5 or more, you can recall information that is diametrically opposed to the truth.",
        source = "Pathfinder Player Companion: Spymaster’s Handbook",
    )
    val insatiable = TraitDef(
        id = "drawback_insatiable",
        name = "Insatiable",
        category = TraitCategory.DRAWBACK,
        description = "Goods and services cost you 10% more (and can’t be paid for by allies), and you need twice as much food and liquid as normal for the purposes of preventing starvation and thirst.",
        source = "Pathfinder Player Companion: Antihero’s Handbook",
    )
    val lonely = TraitDef(
        id = "drawback_lonely",
        name = "Lonely",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) : You take a –2 penalty on Sense Motive checks and on Perception checks to see through disguises, and on saving throws against charm spells and spell-like abilities .",
        source = "Pathfinder Player Companion: Spymaster’s Handbook",
    )
    val loner = TraitDef(
        id = "drawback_loner",
        name = "Loner",
        category = TraitCategory.DRAWBACK,
        description = "You take a –1 penalty to AC and on attack rolls while adjacent to allies or when taking the aid another action.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val lovesick = TraitDef(
        id = "drawback_lovesick",
        name = "Lovesick",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) The person is chosen by your GM (with consideration to your roll on Table: Romantic Relationships if you used the background generator ). At the start of each day, if you are away from this person you take a –2 penalty on initiative checks and Perception checks. If you ever lose or fall out of love with this person, exchange this drawback for the Doubt drawback.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val magicalKlutz = TraitDef(
        id = "drawback_magical_klutz",
        name = "Magical Klutz",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) : You roll twice and take the lower result on Use Magic Device checks to activate items blindly and on Reflex saving throws against effects produced by magic items.",
        source = "Pathfinder Player Companion: Spymaster’s Handbook",
    )
    val markOfSlavery = TraitDef(
        id = "drawback_mark_of_slavery",
        name = "Mark of Slavery",
        category = TraitCategory.DRAWBACK,
        description = "Whenever you fail a skill check, you take a –2 penalty on any skill check or attack roll you attempt before the end of your next turn unless it is a part of retrying the failed skill check.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val meticulous = TraitDef(
        id = "drawback_meticulous",
        name = "Meticulous",
        category = TraitCategory.DRAWBACK,
        description = "You take a –2 penalty on skill checks for skills with which you’re untrained.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val misbegotten = TraitDef(
        id = "drawback_misbegotten",
        name = "Misbegotten",
        category = TraitCategory.DRAWBACK,
        description = "You take a –2 penalty on all Dexterity -based skill checks.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val naive = TraitDef(
        id = "drawback_naive",
        name = "Naive",
        category = TraitCategory.DRAWBACK,
        description = "You take a –2 penalty to AC against attacks with improvised weapons and a –2 penalty to CMD against dirty trick combat maneuvers .",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val nervous = TraitDef(
        id = "drawback_nervous",
        name = "Nervous",
        category = TraitCategory.DRAWBACK,
        description = "Whenever you take 10 on an ability check or skill check that imparts any penalty for failure (aside from wasted time), you treat your check as if you had rolled an 8 instead of a 10, even if you are able to take your time.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val oblivious = TraitDef(
        id = "drawback_oblivious",
        name = "Oblivious",
        category = TraitCategory.DRAWBACK,
        description = "You take a –2 penalty on Sense Motive and sight-based Perception checks.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val occultBargain = TraitDef(
        id = "drawback_occult_bargain",
        name = "Occult Bargain",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) : You take a –1 penalty on concentration checks, and you must invoke the entity’s name by word or text each day or be unable to regain spell slots that day. You must be able to cast 0-level and 1st-level spells as a class feature to select this drawback.",
        source = "Pathfinder Player Companion: Spymaster’s Handbook",
    )
    val oppressiveExpectations = TraitDef(
        id = "drawback_oppressive_expectations",
        name = "Oppressive Expectations",
        category = TraitCategory.DRAWBACK,
        description = "You were raised with the belief that your family was special, and that those of your status always succeed at whatever they do. Due to your concern about upholding the family name and your memories of the consequences for disappointing them (such as violence or unsettling disapproval), you are easily frustrated.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val overprotective = TraitDef(
        id = "drawback_overprotective",
        name = "Overprotective",
        category = TraitCategory.DRAWBACK,
        description = "If one of your allies should fall unconscious from hit point damage, you take a –2 penalty on attack rolls and skill checks as long as you are farther than 10 feet away from your fallen ally.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val paranoid = TraitDef(
        id = "drawback_paranoid",
        name = "Paranoid",
        category = TraitCategory.DRAWBACK,
        description = "Anyone who attempts an aid another action of any type to assist you must succeed at a DC 15 check instead of the normal DC 10 check.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val powerHungry = TraitDef(
        id = "drawback_power_hungry",
        name = "Power-Hungry",
        category = TraitCategory.DRAWBACK,
        description = "You take a –2 penalty on Will saving throws against charm and compulsion effects if the creature creating the effect promises wealth or power.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val pride = TraitDef(
        id = "drawback_pride",
        name = "Pride",
        category = TraitCategory.DRAWBACK,
        description = "When someone threatens, accuses, or challenges you, you take a –2 penalty on Diplomacy checks and Sense Motive checks involving that creature until the creature apologizes to you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val provincial = TraitDef(
        id = "drawback_provincial",
        name = "Provincial",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) You take a –2 penalty on Diplomacy checks and Sense Motive checks made against all creatures whose religion or alignment differs from your own.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val righteousIndignation = TraitDef(
        id = "drawback_righteous_indignation",
        name = "Righteous Indignation",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) : Whenever a foe provokes an attack of opportunity from you, you must take it unless you succeed at a Will save against a DC equal to 10 + your level. You take a –1 penalty on Will saving throws against spells with the emotion descriptor that do not also have the fear descriptor .",
        source = "Pathfinder Player Companion: Spymaster’s Handbook",
    )
    val scarred = TraitDef(
        id = "drawback_scarred",
        name = "Scarred",
        category = TraitCategory.DRAWBACK,
        description = "You take a –5 penalty on Disguise checks and a –2 penalty on Bluff checks.",
        source = "Pathfinder Player Companion: Antihero’s Handbook",
    )
    val secretShame = TraitDef(
        id = "drawback_secret_shame",
        name = "Secret Shame",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) : You take a –1 penalty on saving throws against fear effects, and the DC of any Intimidate check to demoralize you is reduced by 1. If you would normally be immune to fear , you do not take these penalties, but instead lose your immunity to fear (regardless of its source).",
        source = "Pathfinder Player Companion: Spymaster’s Handbook",
    )
    val selfDoubting = TraitDef(
        id = "drawback_self_doubting",
        name = "Self-Doubting",
        category = TraitCategory.DRAWBACK,
        description = "The first time each day that you fail a Will saving throw or skill check, you take a –2 penalty on the next Will saving throw or skill check of that kind.",
        source = "Pathfinder Player Companion: Antihero’s Handbook",
    )
    val sentimental = TraitDef(
        id = "drawback_sentimental",
        name = "Sentimental",
        category = TraitCategory.DRAWBACK,
        description = "You take a –2 penalty on Perception checks to avoid being surprised and on Reflex saving throws to avoid traps or hazards.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val shadowScarred = TraitDef(
        id = "drawback_shadow_scarred",
        name = "Shadow-Scarred",
        category = TraitCategory.DRAWBACK,
        description = "Whenever you are in an area of dim light or darkness, you take a –1 penalty on saving throws.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val sheltered = TraitDef(
        id = "drawback_sheltered",
        name = "Sheltered",
        category = TraitCategory.DRAWBACK,
        description = "Whenever you have less than half your maximum hit points , you are shaken .",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val sleepy = TraitDef(
        id = "drawback_sleepy",
        name = "Sleepy",
        category = TraitCategory.DRAWBACK,
        description = "You take a –2 penalty on saving throws against sleep effects.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val spooked = TraitDef(
        id = "drawback_spooked",
        name = "Spooked",
        category = TraitCategory.DRAWBACK,
        description = "Whenever you perceive a fey , outsider , or undead from within 60 feet, you become shaken for 1d4 rounds unless you succeed at a Will save with a DC equal to 15 + the creature’s Charisma modifier. Immunity to fear effects does not allow you to forgo this saving throw; even if you are immune to fear , you must roll the Will saving throw for this drawback when applicable, albeit with a +4 bonus.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val stigmatized = TraitDef(
        id = "drawback_stigmatized",
        name = "Stigmatized",
        category = TraitCategory.DRAWBACK,
        description = "You take a –3 penalty on Diplomacy checks to gather information or improve a creature’s attitude.",
        source = "Pathfinder Player Companion: Antihero’s Handbook",
    )
    val superstitious = TraitDef(
        id = "drawback_superstitious",
        name = "Superstitious",
        category = TraitCategory.DRAWBACK,
        description = "Whenever you are affected with a harmless spell, there is a 50% chance that you must roll a saving throw to prevent that effect, even if it would benefit you. This does not apply to harmless spells cast by you upon yourself.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val taintedSpirit = TraitDef(
        id = "drawback_tainted_spirit",
        name = "Tainted Spirit",
        category = TraitCategory.DRAWBACK,
        description = "At the end of any combat, you must attempt a Fortitude saving throw. The DC is 10 + the number of rounds you acted in combat. If you fail this save, you become fatigued for 10 minutes per round you acted during that encounter.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val tooManySecrets = TraitDef(
        id = "drawback_too_many_secrets",
        name = "Too Many Secrets",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) : You take a –2 penalty on Bluff checks and saving throws against illusions.",
        source = "Pathfinder Player Companion: Spymaster’s Handbook",
    )
    val umbralUnmasking = TraitDef(
        id = "drawback_umbral_unmasking",
        name = "Umbral Unmasking",
        category = TraitCategory.DRAWBACK,
        description = "You cast no shadow whatsoever, or the shadow you do have is monstrous. Under normal lighted conditions, this is not hard to observe—but uncommon to notice. Creatures that succeed at a DC 15 Wisdom check notice it plainly (an additional Perception check may be required based on environmental conditions). This telltale sign of wickedness cannot be concealed by misdirection , nondetection , or illusions, except those that also affect shadows (such as invisibility ).",
    )
    val unlearned = TraitDef(
        id = "drawback_unlearned",
        name = "Unlearned",
        category = TraitCategory.DRAWBACK,
        description = "Choose one Knowledge skill. You cannot attempt untrained Knowledge checks with any other Knowledge skills, even if the check’s DC is 10 or lower. If you have access to a library that covers a specific Knowledge skill, you may attempt an untrained Knowledge check with a –2 penalty.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val vain = TraitDef(
        id = "drawback_vain",
        name = "Vain",
        category = TraitCategory.DRAWBACK,
        description = "Whenever you fail an opposed Charisma -based check, you take a –2 penalty on all Charisma -based checks for the next 24 hours.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val vainglory = TraitDef(
        id = "drawback_vainglory",
        name = "Vainglory",
        category = TraitCategory.DRAWBACK,
        description = "Effect(s) : You take a –1 penalty on Bluff , Disguise , and Stealth checks, and the save DC of any illusion you create is 1 lower than normal.",
        source = "Pathfinder Player Companion: Spymaster’s Handbook",
    )
    val wardedAgainstNature = TraitDef(
        id = "drawback_warded_against_nature",
        name = "Warded Against Nature",
        category = TraitCategory.DRAWBACK,
        description = "Animals do not willingly approach within 30 feet of you, unless you or the animal’s master succeeds at a DC 20 Handle Animal , Ride , or wild empathy check. Animal companions, familiars, and mounts granted by your class abilities are immune to this effect.",
    )
    val xenophobic = TraitDef(
        id = "drawback_xenophobic",
        name = "Xenophobic",
        category = TraitCategory.DRAWBACK,
        description = "You take a –2 penalty on Diplomacy and Sense Motive checks made against creatures of a different race or from a different culture.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val zealous = TraitDef(
        id = "drawback_zealous",
        name = "Zealous",
        category = TraitCategory.DRAWBACK,
        description = "When you attack a creature that you know worships a different religion than you do, you take a –5 penalty on the attack roll and a +2 trait bonus on the damage roll with your first attack.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )

    val all: List<TraitDef> = listOf(
        anxious, attached, avarice, betrayed, bitter, burned,
        condescending, cowardly, cruelty, dependent, doubt, emptyMask,
        entomophobe, envy, familyTies, feyTaken, forgetful, foulBrand,
        guiltyFraud, haunted, hauntingRegret, headstrong, hedonistic, helpless,
        impatient, infamous, informationOverload, insatiable, lonely, loner,
        lovesick, magicalKlutz, markOfSlavery, meticulous, misbegotten, naive,
        nervous, oblivious, occultBargain, oppressiveExpectations, overprotective, paranoid,
        powerHungry, pride, provincial, righteousIndignation, scarred, secretShame,
        selfDoubting, sentimental, shadowScarred, sheltered, sleepy, spooked,
        stigmatized, superstitious, taintedSpirit, tooManySecrets, umbralUnmasking, unlearned,
        vain, vainglory, wardedAgainstNature, xenophobic, zealous,
    )
}

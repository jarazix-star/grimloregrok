package com.grimlore.app.content

import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.TraitCategory
import com.grimlore.app.model.TraitDef

object ReligionTraits {
    val aShiningBeacon = TraitDef(
        id = "religion_a_shining_beacon",
        name = "A Shining Beacon",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You deal an amount of additional damage equal to your weapon’s critical hit modifier when you score a successful critical hit with a weapon against a demon . This damage is added only after the damage is totaled, and is not multiplied by the critical hit multiplier.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val accidentResistant = TraitDef(
        id = "religion_accident_resistant",
        name = "Accident Resistant",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Reflex saves when denied your Dexterity bonus or during a surprise round.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val adventurousImbiber = TraitDef(
        id = "religion_adventurous_imbiber",
        name = "Adventurous Imbiber",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on saving throws against poison .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val affinityForTheElements = TraitDef(
        id = "religion_affinity_for_the_elements",
        name = "Affinity for the Elements",
        category = TraitCategory.RELIGION,
        description = "Choose an elemental lord to worship; once chosen, it cannot be changed. Benefit(s) Add 1 to the DC of saving throws made to resist the effects of spells cast by you that have either the air, earth, fire, or water descriptor, depending on which elemental lord you worship.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val agentOfChance = TraitDef(
        id = "religion_agent_of_chance",
        name = "Agent of Chance",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Once per day, you can allow an adjacent ally to reroll a skill check as an immediate action before the result is revealed. The ally must take the second roll, even if it is worse.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val alluring = TraitDef(
        id = "religion_alluring",
        name = "Alluring",
        category = TraitCategory.RELIGION,
        description = "You receive a +2 trait bonus on Diplomacy checks with those who find you attractive. You can use daze once per day as a spell-like ability , with a caster Level equal to your character level.",
    )
    val alwaysThreatening = TraitDef(
        id = "religion_always_threatening",
        name = "Always Threatening",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) As a move action , you can draw a light, concealed weapon for which you have Weapon Focus . If you have the Quick Draw feat, drawing this weapon is a free action .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val ambassadorSunGoddess = TraitDef(
        id = "religion_ambassador_sun_goddess",
        name = "Ambassador",
        category = TraitCategory.RELIGION,
        description = "Your natural abilities at mediation and compromise manifested at a young age. For as long as you can remember, you were always more able to solve disputes and carefully settle violent disagreements than others.",
        source = "Pathfinder Companion: Taldor, Echoes of Glory",
    )
    val arcaneDepth = TraitDef(
        id = "religion_arcane_depth",
        name = "Arcane Depth",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a bonus of either +1 on Spellcraft checks or +2 on Knowledge (arcana) checks. You must choose which bonus you receive when you take the trait; once chosen, it cannot be changed.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val backstabber = TraitDef(
        id = "religion_backstabber",
        name = "Backstabber",
        category = TraitCategory.RELIGION,
        description = "When you hit a foe you are flanking , you deal an additional 1 point of damage (this damage is added to your base damage, and is multiplied on a critical hit ). This additional damage is a trait bonus.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val battlefieldCaster = TraitDef(
        id = "religion_battlefield_caster",
        name = "Battlefield Caster",
        category = TraitCategory.RELIGION,
        description = "You receive a +1 trait bonus on concentration checks to cast defensively and a +1 trait bonus to AC against attacks provoked by or readied against spellcasting.",
    )
    val battlefieldSurgeon = TraitDef(
        id = "religion_battlefield_surgeon",
        name = "Battlefield Surgeon",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Heal is a class skill for you, and you can use the treat deadly wounds aspect of Heal 1 additional time per creature per day.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val bestialWrath = TraitDef(
        id = "religion_bestial_wrath",
        name = "Bestial Wrath",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on critical confirmation rolls.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val bladeOfMercyGoddessOfDawn = TraitDef(
        id = "religion_blade_of_mercy_goddess_of_dawn",
        name = "Blade of Mercy (3.5)",
        category = TraitCategory.RELIGION,
        description = "worship of the associated Deity When striking to inflict nonlethal damage with any slashing weapon, you do not take the normal –4 penalty on your attack roll , and gain a +1 trait bonus to any nonlethal damage you inflict with a slashing weapon.",
    )
    val blessedOrphan = TraitDef(
        id = "religion_blessed_orphan",
        name = "Blessed Orphan",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Once per day, you gain a +1 trait bonus on any saving throw. You must use this ability after the roll is made but before the result is revealed.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val blessingOfTheFeast = TraitDef(
        id = "religion_blessing_of_the_feast",
        name = "Blessing of the Feast",
        category = TraitCategory.RELIGION,
        description = "Prerequisite: Worship a god or goddess of blood, cannibalism, or vampires Benefit(s) Whenever you eat the flesh or drink the blood of another creature of your own kind—a full-round action that provokes attacks of opportunity— you gain the favor of your god or goddess and receive a +1 natural armor bonus for 1 minute/level. You can only receive this benefit once per day.",
        source = "Pathfinder Companion: Orcs of Golarion",
    )
    val brokenMind = TraitDef(
        id = "religion_broken_mind",
        name = "Broken Mind",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on saving throws against madness and confusion effects.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val buildersInsightReligion = TraitDef(
        id = "religion_builders_insight_religion",
        name = "Builder’s Insight",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) : You gain a +2 trait bonus on caster level checks to overcome the spell resistance of constructs .",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val callForHelp = TraitDef(
        id = "religion_call_for_help",
        name = "Call for Help",
        category = TraitCategory.RELIGION,
        description = "When you take the total defense action, allies gain a +1 trait bonus on rolls made against a creature threatening you.",
    )
    val centered = TraitDef(
        id = "religion_centered",
        name = "Centered",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on saving throws against charm and compulsion effects, and the DC of any attempts to use the Intimidate skill on you increases by 1.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val childOfNature = TraitDef(
        id = "religion_child_of_nature",
        name = "Child of Nature",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Survival checks, and Survival is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val childOfNature2 = TraitDef(
        id = "religion_child_of_nature_2",
        name = "Child of Nature",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Survival checks to find food and water, and a +1 trait bonus on Knowledge (Nature) checks.",
    )
    val cleansingLight = TraitDef(
        id = "religion_cleansing_light",
        name = "Cleansing Light",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) When dealing damage to undead with your channel energy ability, you can reroll any damage die roll that results in a natural 1.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val cleansingTheTwistedGoddessOfDawn = TraitDef(
        id = "religion_cleansing_the_twisted_goddess_of_dawn",
        name = "Cleansing the Twisted",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus to slashing weapon damage against all aberrations .",
    )
    val clockworkSurgeonReligionTrait = TraitDef(
        id = "religion_clockwork_surgeon_religion_trait",
        name = "Clockwork Surgeon",
        category = TraitCategory.RELIGION,
        description = "Thanks to your medical innovations, you can perform especially comprehensive or speedy surgeries.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val contractMaster = TraitDef(
        id = "religion_contract_master",
        name = "Contract Master",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Linguistics checks, and Linguistics is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val corpseCannibal = TraitDef(
        id = "religion_corpse_cannibal",
        name = "Corpse Cannibal",
        category = TraitCategory.RELIGION,
        description = "You gain a +2 trait bonus on Fortitude saves against diseases and can gain sustenance from rotting flesh with no negative side effects.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val corpseHunter = TraitDef(
        id = "religion_corpse_hunter",
        name = "Corpse Hunter",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on attacks made against undead .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val courtesan = TraitDef(
        id = "religion_courtesan",
        name = "Courtesan",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus on Sense Motive checks and Diplomacy checks to gather information, and one of these skills (your choice) is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val covenantOfAbaddon = TraitDef(
        id = "religion_covenant_of_abaddon",
        name = "Covenant of Abaddon",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Fortitude saving throws against level-draining effects.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val dawnRenewal = TraitDef(
        id = "religion_dawn_renewal",
        name = "Dawn Renewal",
        category = TraitCategory.RELIGION,
        description = "When you use the Heal skill to provide long-term care, your patients heal an extra 2 hit points at sunrise.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val deadeyeBowman = TraitDef(
        id = "religion_deadeye_bowman",
        name = "Deadeye Bowman",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) When you are using a longbow , if only a single creature is providing soft cover to your target, your target does not receive the +4 bonus to AC.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val deathspeaker = TraitDef(
        id = "religion_deathspeaker",
        name = "Deathspeaker",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Diplomacy checks when dealing with undead , as well as a +2 trait bonus on Charisma checks to influence undead (such as with the command undead spell).",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val deckFighter = TraitDef(
        id = "religion_deck_fighter",
        name = "Deck Fighter",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on attacks of opportunity when fighting aboard a ship.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val deepWounding = TraitDef(
        id = "religion_deep_wounding",
        name = "Deep Wounding",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) When you deal bleed damage with a melee weapon, a successful DC 20 Heal check is required to stop the bleed damage. Magical healing stops the damage as normal.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val defensiveStrategist = TraitDef(
        id = "religion_defensive_strategist",
        name = "Defensive Strategist",
        category = TraitCategory.RELIGION,
        description = "Prerequisite: must worship associated deity Benefit(s) : You aren’t flat-footed during a surprise round that you don’t get to act in or before you get to act at the start of a battle.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val deformed = TraitDef(
        id = "religion_deformed",
        name = "Deformed",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Intimidate checks, and Intimidate is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val asmodeanDemonHunterRulerOfHell = TraitDef(
        id = "religion_asmodean_demon_hunter_ruler_of_hell",
        name = "Demon Hunter",
        category = TraitCategory.RELIGION,
        description = "You gain a +3 trait bonus on Knowledge (planes) checks about demons and a +2 trait bonus on Will saves against mind-affecting spells and effects from demons .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val demonicPersuasion = TraitDef(
        id = "religion_demonic_persuasion",
        name = "Demonic Persuasion",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Diplomacy and Intimidate checks when dealing with creatures of the demon subtype.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val demoralizingPresence = TraitDef(
        id = "religion_demoralizing_presence",
        name = "Demoralizing Presence",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Intimidate checks made to demoralize opponents.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val denialOfFate = TraitDef(
        id = "religion_denial_of_fate",
        name = "Denial of Fate",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Once per day while you are below 0 hit points , at the start of your turn you can choose to stabilize without needing to succeed at a Constitution check.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val destructiveBlows = TraitDef(
        id = "religion_destructive_blows",
        name = "Destructive Blows",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Strength checks to break objects, as well as on combat maneuver checks to sunder .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val devoteeOfADeadGodAFallenGod = TraitDef(
        id = "religion_devotee_of_a_dead_god_a_fallen_god",
        name = "Devotee of a Dead God",
        category = TraitCategory.RELIGION,
        description = "Join Our Discord!",
        source = "Pathfinder Companion: Taldor, Echoes of Glory",
    )
    val diseasedHeart = TraitDef(
        id = "religion_diseased_heart",
        name = "Diseased Heart",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Any creature that performs a blood drain or swallow whole attack on you must succeed at a Fortitude saving throw (DC = 10 + your character level + your Constitution modifier) or become infected with filth fever. This is a poison effect.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val faithfulArtist = TraitDef(
        id = "religion_faithful_artist",
        name = "Divine Artist",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus to one Perform skill, and Perform is always a class skill for you.",
    )
    val divineConnection = TraitDef(
        id = "religion_divine_connection",
        name = "Divine Connection",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Once per day when casting a divine spell, you can speak or whisper the name of your deity in place of using a divine focus.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val divineWarriorGoddessOfValor = TraitDef(
        id = "religion_divine_warrior_goddess_of_valor",
        name = "Divine Warrior",
        category = TraitCategory.RELIGION,
        description = "Whenever you cast a divine spell that affects any melee weapons, choose one of those weapons; it gains a +1 trait bonus on damage rolls for the duration of the spell.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val dragonTracker = TraitDef(
        id = "religion_dragon_tracker",
        name = "Dragon Tracker",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Survival checks to track dragons , and you can track a dragon with Survival untrained if the check’s DC is 15 or lower.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val dragonslayer = TraitDef(
        id = "religion_dragonslayer",
        name = "Dragonslayer",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on attack rolls against creatures of the dragon type.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val earForMusic = TraitDef(
        id = "religion_ear_for_music",
        name = "Ear for Music",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus on one category of Perform checks and a +2 trait bonus on Knowledge (local) checks that deal with the local art or music scene.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val elementalResilience = TraitDef(
        id = "religion_elemental_resilience",
        name = "Elemental Resilience",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on saving throws against spells with that descriptor. Once the energy type is chosen, it cannot be changed.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val elvenPolytheist = TraitDef(
        id = "religion_elven_polytheist",
        name = "Elven Polytheist",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Knowledge (religion) skill checks, and Knowledge (religion) is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val emptyHeartFullHeart = TraitDef(
        id = "religion_empty_heart_full_heart",
        name = "Empty Heart, Full Heart",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on saving throws against charm effects, and targets of your charm spells take a –1 penalty on their saving throws.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val empyrealFocus = TraitDef(
        id = "religion_empyreal_focus",
        name = "Empyreal Focus",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Once per day, before you attempt a skill check, you gain a +2 trait bonus on that skill check.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val enchantingConniver = TraitDef(
        id = "religion_enchanting_conniver",
        name = "Enchanting Conniver",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Bluff and Diplomacy checks against creatures affected by one of your charm or compulsion effects.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val eternalUnderstanding = TraitDef(
        id = "religion_eternal_understanding",
        name = "Eternal Understanding",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You can attempt Knowledge checks with a DC of 15 or lower untrained.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val extendedToil = TraitDef(
        id = "religion_extended_toil",
        name = "Extended Toil",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) When you cast a spell that creates a loyal servant to fulfill a specific or mindless task (such as unseen servant , mount , or spiritual weapon , but not summon monster spells), you may choose to increase its duration by 50%. This does not stack with the Extend Spell feat. The effect weakens the spell, however; dispel checks against spells you cast in this manner gain a +4 bonus.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val eyeForQuality = TraitDef(
        id = "religion_eye_for_quality",
        name = "Eye for Quality",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Appraise checks, you don’t suffer the effects of failing such checks by 5 or more, and Appraise is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val eyeOfTheFather = TraitDef(
        id = "religion_eye_of_the_father",
        name = "Eye of the Father",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Choose one Craft skill; you gain a +1 trait bonus on Craft checks of the selected type.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val eyesAndEarsOfTheCityGodOfCommerce = TraitDef(
        id = "religion_eyes_and_ears_of_the_city_god_of_commerce",
        name = "Eyes and Ears of the City",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus on Perception checks, and Perception is always a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "perception")),
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val eyesOfTheWild = TraitDef(
        id = "religion_eyes_of_the_wild",
        name = "Eyes of the Wild",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Perception checks in natural settings.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val faithfulArtist1 = TraitDef(
        id = "religion_faithful_artist_1",
        name = "Faithful Artist",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Choose one Perform skill; you gain a +1 trait bonus on Perform checks of the selected type, and Perform is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val faithfulOfTheDeadGod = TraitDef(
        id = "religion_faithful_of_the_dead_god",
        name = "Faithful of the Dead God",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus on Diplomacy checks; this bonus increases to +3 if you are dealing with a follower of a dead god.",
    )
    val fatalTrapper = TraitDef(
        id = "religion_fatal_trapper",
        name = "Fatal Trapper",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Craft (traps) checks, as well as a +1 trait bonus on Disable Device checks to disable traps.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val favoredPrey = TraitDef(
        id = "religion_favored_prey",
        name = "Favored Prey",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on damage rolls when making bow attacks against a creature whose tracks you have successfully followed in the last hour.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val fiendishConfidence = TraitDef(
        id = "religion_fiendish_confidence",
        name = "Fiendish Confidence",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Intimidate checks, and Intimidate is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val flameOfTheDawn = TraitDef(
        id = "religion_flame_of_the_dawn",
        name = "Flame of the Dawn",
        category = TraitCategory.RELIGION,
        description = "Whenever you score a critical hit with a scimitar , you deal 2 additional points of fire damage to your target.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val flamesOfHell = TraitDef(
        id = "religion_flames_of_hell",
        name = "Flames of Hell",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Add 1 to the DC of saving throws made to resist the effects of your channel energy ability.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val flounderer = TraitDef(
        id = "religion_flounderer",
        name = "Flounderer",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus on Swim checks, and can hold your breath for a number of rounds equal to three times your Constitution score before you risk drowning.",
    )
    val empyrealFocusEmpyrealLords = TraitDef(
        id = "religion_empyreal_focus_empyreal_lords",
        name = "Focus on Freedom",
        category = TraitCategory.RELIGION,
        description = "Once per day, before you make a skill check, you can use this boon to grant that skill check a +2 trait bonus.",
    )
    val followerOfTheStarsReligion = TraitDef(
        id = "religion_follower_of_the_stars_religion",
        name = "Follower of the Stars (Religion)",
        category = TraitCategory.RELIGION,
        description = "You gain a +4 trait bonus when using Survival to navigate under clear skies.",
    )
    val forgesFlameReligion = TraitDef(
        id = "religion_forges_flame_religion",
        name = "Forge’s Flame",
        category = TraitCategory.RELIGION,
        description = "Your faith fans the passionate flames of war in your heart.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val fortifiedDrinker = TraitDef(
        id = "religion_fortified_drinker",
        name = "Fortified Drinker",
        category = TraitCategory.RELIGION,
        description = "Whenever you imbibe any alcoholic beverage, you gain a +2 trait bonus on saves against mind-affecting effects for 1 hour.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val frighteningSpeed = TraitDef(
        id = "religion_frightening_speed",
        name = "Frightening Speed",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Once per day during a combat encounter, you can move an additional 5 feet as a part of a move action without penalty.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val fruitsOfYourLaborReligionTrait = TraitDef(
        id = "religion_fruits_of_your_labor_religion_trait",
        name = "Fruits of Your Labor",
        category = TraitCategory.RELIGION,
        description = "You take pride in providing for your community. Once per day you can serve a meal comprising food you have produced, purchased, or foraged to yourself and up to six other creatures. Serving and consuming this meal takes 10 minutes, during which the other participants can also partake in light activity such as conversation, reading, and keeping watch. Each creature regains 1d3 hit points at the end of the meal, and gains a +1 trait bonus on its next d20 roll using the aid another action to assist other creatures who consumed the meal. The +1 trait bonus lasts 24 hours, and a creature can gain that bonus on its next d20 roll to assist other creatures from this trait only once per day.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val furiousVengeance = TraitDef(
        id = "religion_furious_vengeance",
        name = "Furious Vengeance",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Once per day as an immediate action , you gain a +1 trait bonus on a single attack roll . In addition, if the target has damaged you within the last round, you deal 1 additional point of damage on a successful hit. You must choose to use this ability before making the attack roll .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val giftedMedium = TraitDef(
        id = "religion_gifted_medium",
        name = "Gifted Medium",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on your caster level when using divinations to reach out to other entities, such as commune or speak with dead .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val goodDreams = TraitDef(
        id = "religion_good_dreams",
        name = "Good Dreams",
        category = TraitCategory.RELIGION,
        description = "Each time you sleep, the GM tells you of a dangerous dream you had. Once per day, if you have to make a saving throw against a threat related or similar to that dream, you can roll twice and take the more favorable result. If you do not encounter circumstances similar to the threat or situation you dreamed, this trait has no effect that day.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val goodNatured = TraitDef(
        id = "religion_good_natured",
        name = "Good-Natured",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on saving throws against fear effects.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val guardianOfTheForge = TraitDef(
        id = "religion_guardian_of_the_forge",
        name = "Guardian of the Forge",
        category = TraitCategory.RELIGION,
        description = "You receive a +1 trait bonus on Knowledge (engineering) and Knowledge (history) checks. One of these skills (your choice) is a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val hatredOfTheGods = TraitDef(
        id = "religion_hatred_of_the_gods",
        name = "Hatred of the Gods",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on saving throws made against divine spells.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val holySchemer = TraitDef(
        id = "religion_holy_schemer",
        name = "Holy Schemer",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You receive a +1 trait bonus on Sense Motive checks, and Sense Motive is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val honeyTongued = TraitDef(
        id = "religion_honey_tongued",
        name = "Honey-Tongued",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Diplomacy or Bluff checks when dealing with agents of the law, such as judges, guards, and paladins .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val honeyedWords = TraitDef(
        id = "religion_honeyed_words",
        name = "Honeyed Words",
        category = TraitCategory.RELIGION,
        description = "You receive a +1 trait bonus on Diplomacy checks. In addition, you receive a +1 trait bonus to the DC of any charm or compulsion that does not provide ongoing control and results in peaceful acts, such as calm emotions , sleep , or a suggestion to lay down arms.",
    )
    val illuminator = TraitDef(
        id = "religion_illuminator",
        name = "Illuminator",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Diplomacy checks, and Diplomacy is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val inheritorsImmunityReligion = TraitDef(
        id = "religion_inheritors_immunity_religion",
        name = "Inheritor’s Immunity",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) : Once per day, you can reroll a saving throw against a disease or poison . You must take the second result, even if it is worse.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val innerBeauty = TraitDef(
        id = "religion_inner_beauty",
        name = "Inner Beauty",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Once per day when you manifest your faith in your deity, you gain a + 4 trait bonus on a single Bluff , Craft , Diplomacy , or Perform skill check. You must choose to use this trait immediately after rolling the skill check but before the result is revealed by the GM.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val inoculated = TraitDef(
        id = "religion_inoculated",
        name = "Inoculated",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on saving throws against disease effects.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val inspiringLeader = TraitDef(
        id = "religion_inspiring_leader",
        name = "Inspiring Leader",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) When you cast a spell that grants allies a morale bonus , you cast that spell at +1 caster level .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val intenseArtist = TraitDef(
        id = "religion_intense_artist",
        name = "Intense Artist",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Choose two Perform skills; you gain a +1 trait bonus on Perform checks of the selected types, and Perform is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val ironGrip = TraitDef(
        id = "religion_iron_grip",
        name = "Iron Grip",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus to your CMD against disarm attempts.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val knowTheLand = TraitDef(
        id = "religion_know_the_land",
        name = "Know the Land",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Knowledge (nature) and Survival checks, and one of these skills is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val lessonsOfFaith = TraitDef(
        id = "religion_lessons_of_faith",
        name = "Lessons of Faith",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Once per day before the result of a saving throw is known, you can reroll that saving throw. You must take the second result even if it is worse.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val liarSTongue = TraitDef(
        id = "religion_liar_s_tongue",
        name = "Liar’s Tongue",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Bluff checks, and Bluff is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val lightSleeper = TraitDef(
        id = "religion_light_sleeper",
        name = "Light Sleeper",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Your modifier to Perception DCs when sleeping is +5 instead of +10.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val lightBringer = TraitDef(
        id = "religion_light_bringer",
        name = "Light-Bringer",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Once per day, you can use light as a spell-like ability . Your caster level is equal to your character level.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val loreseekerLissala = TraitDef(
        id = "religion_loreseeker_lissala",
        name = "Loreseeker",
        category = TraitCategory.RELIGION,
        description = "You gain a +2 trait bonus on Spellcraft checks made to identify magical items.",
    )
    val loverOfTheLaw = TraitDef(
        id = "religion_lover_of_the_law",
        name = "Lover of the Law",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You receive a +1 trait bonus on saving throws against charm and compulsion effects, and may attempt a new saving throw with an additional +1 bonus (for a total of +2) if you are directed to break the law.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val loyalBond = TraitDef(
        id = "religion_loyal_bond",
        name = "Loyal Bond",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) When you cast spells that offer protection to an ally at your expense (such as shield other ) or spells whose duration is divided when shared among many (such as water breathing or any of the communal spells), you do so at +1 caster level .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val magicIsLifeGodOfMagic = TraitDef(
        id = "religion_magic_is_life_god_of_magic",
        name = "Magic is Life",
        category = TraitCategory.RELIGION,
        description = "As long as you are under the effects of a spell, you gain a +2 trait bonus on saving throws against death effects. If you are reduced to negative hit points while you are under the effects of any spell, you automatically confirm stabilization checks to stop bleeding.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val magicSMight = TraitDef(
        id = "religion_magic_s_might",
        name = "Magic’s Might",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on caster level checks to overcome spell resistance .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val motherSRage = TraitDef(
        id = "religion_mother_s_rage",
        name = "Mother’s Rage",
        category = TraitCategory.RELIGION,
        description = "Prerequisite: Must worship a god or goddess of Madness, Monsters or Nightmares Benefit(s) You receive a +1 trait bonus on Survival checks, and you treat your caster level as +1 higher when summoning creatures.",
        source = "Pathfinder Companion: Orcs of Golarion",
    )
    val motherSTeeth = TraitDef(
        id = "religion_mother_s_teeth",
        name = "Mother’s Teeth",
        category = TraitCategory.RELIGION,
        description = "You can make a bite attack for 1d2 points of damage as a secondary attack.",
    )
    val naturalPhilosopher = TraitDef(
        id = "religion_natural_philosopher",
        name = "Natural Philosopher",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You can attempt Knowledge (geography) and Knowledge (nature) checks as if you were trained.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val nimbleFingersKeenMind = TraitDef(
        id = "religion_nimble_fingers_keen_mind",
        name = "Nimble Fingers, Keen Mind",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Disable Device checks, and Disable Device is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val openerOfDoors = TraitDef(
        id = "religion_opener_of_doors",
        name = "Opener of Doors",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Perception checks to find secret doors.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val opportuneSlayer = TraitDef(
        id = "religion_opportune_slayer",
        name = "Opportune Slayer",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on damage rolls against those you hit with attacks of opportunity .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val opportunistic = TraitDef(
        id = "religion_opportunistic",
        name = "Opportunistic",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus on attacks of opportunity when using a dagger, sword, or whip.",
    )
    val painIsPleasure = TraitDef(
        id = "religion_pain_is_pleasure",
        name = "Pain Is Pleasure",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus on Fortitude and Will saves whenever you have fewer than half your maximum number of hit points .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val elvenPantheistAnyElvenDeity = TraitDef(
        id = "religion_elven_pantheist_any_elven_deity",
        name = "Pantheist",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus on all Knowledge (religion) skill checks, and Knowledge (religion) is always a class skill for you.",
    )
    val sovyrianPantheistAnyElvenDeity = TraitDef(
        id = "religion_sovyrian_pantheist_any_elven_deity",
        name = "Pantheist",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus on Knowledge (history) checks to recognize or evaluate art, Knowledge (architecture and engineering) checks, Survival checks to hunt game, Constitution checks to run, and Spellcraft checks involving crystals or gems.",
    )
    val patientOptimistGoddessOfTravel = TraitDef(
        id = "religion_patient_optimist_goddess_of_travel",
        name = "Patient Optimist",
        category = TraitCategory.RELIGION,
        description = "You gain a +2 trait bonus on Diplomacy checks to influence hostile or unfriendly creatures, and if you fail at such an attempt, you may retry it once.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val peaceKeeper = TraitDef(
        id = "religion_peace_keeper",
        name = "Peace Maker",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Diplomacy checks, and Diplomacy is a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "diplomacy")),
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val pirateQueensStrengthReligion = TraitDef(
        id = "religion_pirate_queens_strength_religion",
        name = "Pirate Queen’s Strength",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) : Once per day when attempting a Swim check, you can treat the water as if it were one category calmer (as if stormy water were rough water or rough water were calm water).",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val planarWayfarerReligionTrait = TraitDef(
        id = "religion_planar_wayfarer_religion_trait",
        name = "Planar Wayfarer",
        category = TraitCategory.RELIGION,
        description = "The countless natural hazards of the planes cannot deter you from witnessing their grandeur.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val poisonousSlayer = TraitDef(
        id = "religion_poisonous_slayer",
        name = "Poisonous Slayer",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on attack rolls when you are wielding a weapon treated with poison .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val potentConcoctions = TraitDef(
        id = "religion_potent_concoctions",
        name = "Potent Concoctions",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Choose any two poisons ; when you attempt to inflict either of these poisons on an enemy, the DC to resist it increases by 1.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val practicedDeception = TraitDef(
        id = "religion_practiced_deception",
        name = "Practiced Deception",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Disguise checks, and you can apply and remove a disguise in half the normal time.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val propitiation = TraitDef(
        id = "religion_propitiation",
        name = "Propitiation",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on that skill until the start of the next day.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val prostitute = TraitDef(
        id = "religion_prostitute",
        name = "Prostitute",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus on Sense Motive checks and Diplomacy checks to gather information, and one of these skills (your choice) is always a class skill for you. .",
        source = "Advanced Player’s Guide",
    )
    val protectiveFaith = TraitDef(
        id = "religion_protective_faith",
        name = "Protective Faith",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) When you use the aid another action to grant your ally a bonus to AC, you grant a +3 bonus to AC instead of the normal +2.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val provider = TraitDef(
        id = "religion_provider",
        name = "Provider",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus on any d20 roll to acquire food or water for others. Though this bonus most often applies to Survival checks, it could also apply to attacking monsters that are safe and nutritious to eat (mainly animals and plants). However, your god takes a dim view of waste and of those who scorn his favor, and if you abuse this gift (for example, by using the bonus to defeat a bear, then only eating one bite of it), he punishes you with a –2 penalty on attacks, checks, and saves for 24 hours.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val purityOfFaith = TraitDef(
        id = "religion_purity_of_faith",
        name = "Purity of Faith",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Will saving throws and a +1 trait bonus on saving throws against spells and effects originating from an outsider with the evil subtype.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val recklessLuck = TraitDef(
        id = "religion_reckless_luck",
        name = "Reckless Luck",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) When you make a charge attack in the surprise round or first round of combat, you gain a +2 trait bonus to your AC for 1 round.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val regalPresence = TraitDef(
        id = "religion_regal_presence",
        name = "Regal Presence",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Diplomacy checks, and Diplomacy is a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "diplomacy")),
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val rejectedEmperorReligionTrait = TraitDef(
        id = "religion_rejected_emperor_religion_trait",
        name = "Rejected Emperor",
        category = TraitCategory.RELIGION,
        description = "You may use Knowledge (nobility) or Knowledge (religion) in place of Knowledge (planes) to identify outsiders , and nonevil outsiders you encounter begin with an attitude that is one step better than normal.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val resigned = TraitDef(
        id = "religion_resigned",
        name = "Resigned",
        category = TraitCategory.RELIGION,
        description = "You receive a +1 trait bonus when retrying a previously failed skill check or ability check, as well as when taking 20 on skill checks and ability checks.",
    )
    val restlessHungerVenkelvore = TraitDef(
        id = "religion_restless_hunger_venkelvore",
        name = "Restless Hunger",
        category = TraitCategory.RELIGION,
        description = "If you have a piece of food (or something a goblin might consider food), you can quickly eat it as part of a charge attack once per day. Doing so increases your speed by 10 feet for 1 round.",
    )
    val riverFreedom = TraitDef(
        id = "religion_river_freedom",
        name = "River Freedom",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) While touching flowing water, you gain a +2 trait bonus on saving throws against effects that would hamper your movement.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val sacredAvenger = TraitDef(
        id = "religion_sacred_avenger",
        name = "Sacred Avenger",
        category = TraitCategory.RELIGION,
        description = "When a creature damages you with a weapon, on your next turn you gain a +1 trait bonus on weapon damage against that creature. If this creature is a noted racial or favored enemy this bonus increases to +2.",
    )
    val sacredOrienteerReligionTrait = TraitDef(
        id = "religion_sacred_orienteer_religion_trait",
        name = "Sacred Orienteer",
        category = TraitCategory.RELIGION,
        description = "You have traveled far with only your compass and faith as your guides.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val sacredSmasher = TraitDef(
        id = "religion_sacred_smasher",
        name = "Sacred Smasher",
        category = TraitCategory.RELIGION,
        description = "Prerequisite: Must worship a god or goddess of Madness, Monsters or Nightmares Benefit(s) Whenever you make an attempt to break an object, you receive a +2 trait bonus on your Strength check.",
        source = "Pathfinder Companion: Orcs of Golarion",
    )
    val scalyAlly = TraitDef(
        id = "religion_scaly_ally",
        name = "Scaly Ally",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Diplomacy checks involving reptiles or those of draconic blood, whether they are good-aligned or not.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val searingBeacon = TraitDef(
        id = "religion_searing_beacon",
        name = "Searing Beacon",
        category = TraitCategory.RELIGION,
        description = "You deal additional precision damage equal to your Wisdom modifier when you score a critical hit with a melee weapon against an undead opponent.",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val lessonsOfChaldiraChaldiraZuzaristan = TraitDef(
        id = "religion_lessons_of_chaldira_chaldira_zuzaristan",
        name = "Second Chance",
        category = TraitCategory.RELIGION,
        description = "Once per day, when you fail a saving throw , you can reroll the saving throw . You must take the second result even if it is worse.",
    )
    val secretKnowledge = TraitDef(
        id = "religion_secret_knowledge",
        name = "Secret Knowledge",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a permanent +2 trait bonus on checks with that skill, and it is a class skill for you. Once this skill is chosen, it cannot be changed.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val seerOfReality = TraitDef(
        id = "religion_seer_of_reality",
        name = "Seer of Reality",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on saving throws against illusion magic.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val selfSacrifice = TraitDef(
        id = "religion_self_sacrifice",
        name = "Self-Sacrifice",
        category = TraitCategory.RELIGION,
        description = "As a move action , you can use your own body to grant soft cover to an adjacent ally regardless of the difference in your respective sizes.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val senseOfOrder = TraitDef(
        id = "religion_sense_of_order",
        name = "Sense of Order",
        category = TraitCategory.RELIGION,
        description = "You gain a +3 trait bonus on any Perception check made to identify any changes to a location that have occurred since you last visited it.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val sensingImperfection = TraitDef(
        id = "religion_sensing_imperfection",
        name = "Sensing Imperfection",
        category = TraitCategory.RELIGION,
        description = "Sense Motive is a class skill for you, and you gain a +1 trait bonus on Sense Motive checks.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val serpentineSqueeze = TraitDef(
        id = "religion_serpentine_squeeze",
        name = "Serpentine Squeeze",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on combat maneuver checks to grapple a foe, as well as a +1 trait bonus to your CMD whenever an opponent tries to grapple you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val shadowCaster = TraitDef(
        id = "religion_shadow_caster",
        name = "Shadow Caster",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +4 trait bonus on concentration checks when casting spells with the darkness, pain, or shadow descriptor .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val shadowWhispers = TraitDef(
        id = "religion_shadow_whispers",
        name = "Shadow Whispers",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus on Knowledge (local) checks and a +2 trait bonus on Intimidate checks made to demoralize opponents.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val shaperOfReality = TraitDef(
        id = "religion_shaper_of_reality",
        name = "Shaper of Reality",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Once per day, you can cast either a conjuration spell or a transmutation spell at +1 caster level .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val sharedAncestorsReligionTrait = TraitDef(
        id = "religion_shared_ancestors_religion_trait",
        name = "Shared Ancestors",
        category = TraitCategory.RELIGION,
        description = "Through your detailed study of your own lineage, you can better understand and honor even your most distant relatives.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val shieldTrained = TraitDef(
        id = "religion_shield_trained",
        name = "Shield-Trained",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Heavy and light shields are considered simple weapons rather than martial weapons for you. Heavy shields are considered light weapons for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val spiritGuide = TraitDef(
        id = "religion_spirit_guide",
        name = "Spirit Guide",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Knowledge (religion) checks, and Knowledge (religion) is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val spiritTalker = TraitDef(
        id = "religion_spirit_talker",
        name = "Spirit Talker",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 racial bonus on Will saves against divine spells and spell-like effects employed against you by clerics or paladins of non-shamanistic gods or faiths but you suffer a -1 penalty on Will saves against divine spells cast by devotees of shamanistic faiths.",
    )
    val splitSecondDefense = TraitDef(
        id = "religion_split_second_defense",
        name = "Split-Second Defense",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) When you are the target of an attack by an opponent that is flanking you, as an immediate action once per day you can foil that opponent’s attack. For that attack, the opponent does not gain any of the bonuses or effects that are associated with flanking .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val stabilizingTouch = TraitDef(
        id = "religion_stabilizing_touch",
        name = "Stabilizing Touch",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Once per day, you can use stabilize as a spell-like ability , but with a range of touch .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val starchild = TraitDef(
        id = "religion_starchild",
        name = "Starchild",
        category = TraitCategory.RELIGION,
        description = "You can automatically determine where true north is. You gain a + 4 trait bonus on Survival checks to avoid becoming lost.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val steadyStrength = TraitDef(
        id = "religion_steady_strength",
        name = "Steady Strength",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) When you wear medium or heavy armor , your armor check penalty on Strength-based skills is reduced by 2.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val stoicOptimism = TraitDef(
        id = "religion_stoic_optimism",
        name = "Stoic Optimism",
        category = TraitCategory.RELIGION,
        description = "You receive a +2 trait bonus on saving throws against fear effects.",
    )
    val strengthOfTheBarghest = TraitDef(
        id = "religion_strength_of_the_barghest",
        name = "Strength of the Barghest",
        category = TraitCategory.RELIGION,
        description = "Once per day as a free action , you can gain a +2 trait bonus on any Strength check or Strength -based skill check.",
    )
    val strengthOfTheSunGoddessOfDawn = TraitDef(
        id = "religion_strength_of_the_sun_goddess_of_dawn",
        name = "Strength of the Sun",
        category = TraitCategory.RELIGION,
        description = "During the day, you gain a +1 trait bonus on all Charisma -based checks.",
    )
    val strengthSFanfare = TraitDef(
        id = "religion_strength_s_fanfare",
        name = "Strength’s Fanfare",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) When you are the subject of any sonic effect that grants a morale bonus on attack or damage rolls, you also gain a +1 trait bonus on Strength-based skill checks; on combat maneuver checks to bull rush , grapple , and reposition ; and to your CMD against those combat maneuvers .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val strictJudgment = TraitDef(
        id = "religion_strict_judgment",
        name = "Strict Judgment",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Any spells you cast that prescribe certain behaviors with a consequence for breaking these directives (such as mark of justice or geas ) have their save DC increased by 1.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val stripTheVeils = TraitDef(
        id = "religion_strip_the_veils",
        name = "Strip the Veils",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Sense Motive checks, and Sense Motive is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val strongHeart = TraitDef(
        id = "religion_strong_heart",
        name = "Strong Heart",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on saves against fear effects, and the DC of Intimidate checks against you increases by 2.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val strongSwimmer = TraitDef(
        id = "religion_strong_swimmer",
        name = "Strong Swimmer",
        category = TraitCategory.RELIGION,
        description = "You gain a +2 trait bonus on all Swim checks, and can hold your breath for an extra 2 rounds when underwater.",
    )
    val strongWilled = TraitDef(
        id = "religion_strong_willed",
        name = "Strong Willed",
        category = TraitCategory.RELIGION,
        description = "You receive a +2 trait bonus on saving throws against charm and compulsion effects.",
    )
    val structuralKnowledge = TraitDef(
        id = "religion_structural_knowledge",
        name = "Structural Knowledge",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Knowledge (engineering) checks, and Knowledge (engineering) is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val talentedOrganizer = TraitDef(
        id = "religion_talented_organizer",
        name = "Talented Organizer",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Sense Motive skill checks, and Sense Motive is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val theCityProtectsGodOfCommerce = TraitDef(
        id = "religion_the_city_protects_god_of_commerce",
        name = "The City Protects",
        category = TraitCategory.RELIGION,
        description = "In any settlement, you gain a +2 trait bonus against fear effects. If you fail a save against a fear effect, you may make a new save each round you remain in the city to overcome the fear effect as long as the fear effect persists. If you are a paladin , this ability to make additional saves to overcome fear extends to all allies within your aura of courage.",
    )
    val theFlexingArm = TraitDef(
        id = "religion_the_flexing_arm",
        name = "The Flexing Arm",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You can use Strength instead of Dexterity as your base ability for Escape Artist skill checks to free yourself from bondage. Additionally, you gain a +1 trait bonus on such Escape Artist checks.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val thirstForKnowledge = TraitDef(
        id = "religion_thirst_for_knowledge",
        name = "Thirst for Knowledge",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Linguistics checks, and Linguistics is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val thrillSeeker = TraitDef(
        id = "religion_thrill_seeker",
        name = "Thrill-Seeker",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Once per day, when you attempt an Acrobatics check, you can roll twice and take the better result. You must choose to use this ability before making the check.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val toilcrafterDwarfReligionTrait = TraitDef(
        id = "religion_toilcrafter_dwarf_religion_trait",
        name = "Toilcrafter",
        category = TraitCategory.RELIGION,
        description = "Choose one Craft or Profession skill in which you have at least 1 rank. Ranks in your chosen skill count as your caster level for the purpose of qualifying for the Craft Magic Arms and Armor feat. You may craft +1 armor , weapons, or shields (with no special qualities), substituting your rank in the chosen skill for your caster level. You must use the chosen skill for the check to create the item. Crafting in this fashion takes twice as long as normal. These items cannot be upgraded with new abilities.",
    )
    val undeadSlayer = TraitDef(
        id = "religion_undead_slayer",
        name = "Undead Slayer",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus on weapon damage rolls against undead .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val underSiegeSunGoddess = TraitDef(
        id = "religion_under_siege_sun_goddess",
        name = "Under Siege",
        category = TraitCategory.RELIGION,
        description = "Join Our Discord!",
        source = "Pathfinder Companion: Taldor, Echoes of Glory",
    )
    val underlyingPrinciples = TraitDef(
        id = "religion_underlying_principles",
        name = "Underlying Principles",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on Use Magic Device checks, and Use Magic Device is a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val unhingedMentality = TraitDef(
        id = "religion_unhinged_mentality",
        name = "Unhinged Mentality",
        category = TraitCategory.RELIGION,
        description = "This madness gives you a +2 trait bonus on saves against confusion , insanity , and fear effects.",
    )
    val unspeakableBond = TraitDef(
        id = "religion_unspeakable_bond",
        name = "Unspeakable Bond",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Diplomacy checks when dealing with creatures of the aberration type.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val unswayingLove = TraitDef(
        id = "religion_unswaying_love",
        name = "Unswaying Love",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on saving throws against charm or compulsion effects.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val veilsUponVeils = TraitDef(
        id = "religion_veils_upon_veils",
        name = "Veils upon Veils",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) Once per day when casting an illusion spell, you can do so at +1 caster level .",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val venomDrenched = TraitDef(
        id = "religion_venom_drenched",
        name = "Venom-Drenched",
        category = TraitCategory.RELIGION,
        description = "You are immune to one specific nonmagical poison. If you ingest a dose of that poison (even if it is a contact, inhaled, or injury poison ), it remains in your system for 24 hours; any creature that bites you during that time is subject to the poison’s effects.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val veteranOfBattle = TraitDef(
        id = "religion_veteran_of_battle",
        name = "Veteran of Battle",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus on initiative checks, and if you are able to act during a surprise round, you may draw a weapon (but not a potion or magic item) as a free action during that round.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val vindictiveStrike = TraitDef(
        id = "religion_vindictive_strike",
        name = "Vindictive Strike",
        category = TraitCategory.RELIGION,
        description = "Once per day during a combat encounter, you can choose to gain a +1 trait bonus on a single attack roll against the creature that last hit you.",
    )
    val voiceOfMonsters = TraitDef(
        id = "religion_voice_of_monsters",
        name = "Voice of Monsters",
        category = TraitCategory.RELIGION,
        description = "Once per day, you can cast speak with animals . When you cast this spell, it can affect animals (as normal) as well as aberrations and magical beasts with an Intelligence of 2 or lower.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val waspWhisperer = TraitDef(
        id = "religion_wasp_whisperer",
        name = "Wasp Whisperer",
        category = TraitCategory.RELIGION,
        description = "You gain a +1 trait bonus on Fortitude saving throws against poison . You may make Diplomacy checks (or wild empathy checks if you are a druid or ranger ) to improve a Hostile or Unfriendly insectile vermin’s attitude toward Indifferent.",
        source = "Pathfinder Companion: Elves of Golarion",
    )
    val wavesSightReligion = TraitDef(
        id = "religion_waves_sight_religion",
        name = "Wave’s Sight",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) : You can see normally up to 5 feet away in areas of non-magical fog, mist, rain, or similar conditions (such as the spray of a waterfall). Your sight is still obscured beyond 5 feet as normal in these conditions.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val weddedBliss = TraitDef(
        id = "religion_wedded_bliss",
        name = "Wedded Bliss",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on saving throws against charm and compulsion effects.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val wellPrepared = TraitDef(
        id = "religion_well_prepared",
        name = "Well-Prepared",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +1 trait bonus on attack rolls made as part of a readied action, and a +1 trait bonus on caster level checks when casting a spell as a readied action.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val wisdomInTheFleshGodOfPerfection = TraitDef(
        id = "religion_wisdom_in_the_flesh_god_of_perfection",
        name = "Wisdom in the Flesh",
        category = TraitCategory.RELIGION,
        description = "Select any Strength -, Constitution -, or Dexterity -based skill. You may make checks with that skill using your Wisdom modifier instead of the skill’s normal ability score. That skill is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val wiseTeacher = TraitDef(
        id = "religion_wise_teacher",
        name = "Wise Teacher",
        category = TraitCategory.RELIGION,
        description = "If you have 4 or more ranks in Survival or Knowledge (Nature), when you aid another with these skills, you grant a +4 bonus on the check you are aiding instead of the normal +2.",
    )
    val wolfCub = TraitDef(
        id = "religion_wolf_cub",
        name = "Wolf Cub",
        category = TraitCategory.RELIGION,
        description = "Once per day as a standard action , you can take a deep breath through your nose to gain the scent ability for 1 minute.",
    )
    val worthlessPawn = TraitDef(
        id = "religion_worthless_pawn",
        name = "Worthless Pawn",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You may prepare and cast spells whose alignment is in opposition to your patron’s, but doing so causes you to take 1 point of Wisdom damage per spell level when the spell is cast. This does not permit you to use spell trigger or completion items of opposing alignments.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )
    val wreckingWrath = TraitDef(
        id = "religion_wrecking_wrath",
        name = "Wrecking Wrath",
        category = TraitCategory.RELIGION,
        description = "Once per day, after successful hitting a foe with a melee weapon, you can add your Strength modifier to the damage roll a second time (your Strength modifier is not doubled if you are using a two-handed weapon). Doing so has a 25% chance of giving your weapon the broken condition.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val wronged = TraitDef(
        id = "religion_wronged",
        name = "Wronged",
        category = TraitCategory.RELIGION,
        description = "Benefit(s) You gain a +2 trait bonus on Sense Motive checks against male creatures of your race, and the DC for men to intimidate you increases by 2.",
        source = "Pathfinder Campaign Setting: Inner Sea Gods",
    )

    val all: List<TraitDef> = listOf(
        aShiningBeacon, accidentResistant, adventurousImbiber, affinityForTheElements, agentOfChance, alluring,
        alwaysThreatening, ambassadorSunGoddess, arcaneDepth, backstabber, battlefieldCaster, battlefieldSurgeon,
        bestialWrath, bladeOfMercyGoddessOfDawn, blessedOrphan, blessingOfTheFeast, brokenMind, buildersInsightReligion,
        callForHelp, centered, childOfNature, childOfNature2, cleansingLight, cleansingTheTwistedGoddessOfDawn,
        clockworkSurgeonReligionTrait, contractMaster, corpseCannibal, corpseHunter, courtesan, covenantOfAbaddon,
        dawnRenewal, deadeyeBowman, deathspeaker, deckFighter, deepWounding, defensiveStrategist,
        deformed, asmodeanDemonHunterRulerOfHell, demonicPersuasion, demoralizingPresence, denialOfFate, destructiveBlows,
        devoteeOfADeadGodAFallenGod, diseasedHeart, faithfulArtist, divineConnection, divineWarriorGoddessOfValor, dragonTracker,
        dragonslayer, earForMusic, elementalResilience, elvenPolytheist, emptyHeartFullHeart, empyrealFocus,
        enchantingConniver, eternalUnderstanding, extendedToil, eyeForQuality, eyeOfTheFather, eyesAndEarsOfTheCityGodOfCommerce,
        eyesOfTheWild, faithfulArtist1, faithfulOfTheDeadGod, fatalTrapper, favoredPrey, fiendishConfidence,
        flameOfTheDawn, flamesOfHell, flounderer, empyrealFocusEmpyrealLords, followerOfTheStarsReligion, forgesFlameReligion,
        fortifiedDrinker, frighteningSpeed, fruitsOfYourLaborReligionTrait, furiousVengeance, giftedMedium, goodDreams,
        goodNatured, guardianOfTheForge, hatredOfTheGods, holySchemer, honeyTongued, honeyedWords,
        illuminator, inheritorsImmunityReligion, innerBeauty, inoculated, inspiringLeader, intenseArtist,
        ironGrip, knowTheLand, lessonsOfFaith, liarSTongue, lightSleeper, lightBringer,
        loreseekerLissala, loverOfTheLaw, loyalBond, magicIsLifeGodOfMagic, magicSMight, motherSRage,
        motherSTeeth, naturalPhilosopher, nimbleFingersKeenMind, openerOfDoors, opportuneSlayer, opportunistic,
        painIsPleasure, elvenPantheistAnyElvenDeity, sovyrianPantheistAnyElvenDeity, patientOptimistGoddessOfTravel, peaceKeeper, pirateQueensStrengthReligion,
        planarWayfarerReligionTrait, poisonousSlayer, potentConcoctions, practicedDeception, propitiation, prostitute,
        protectiveFaith, provider, purityOfFaith, recklessLuck, regalPresence, rejectedEmperorReligionTrait,
        resigned, restlessHungerVenkelvore, riverFreedom, sacredAvenger, sacredOrienteerReligionTrait, sacredSmasher,
        scalyAlly, searingBeacon, lessonsOfChaldiraChaldiraZuzaristan, secretKnowledge, seerOfReality, selfSacrifice,
        senseOfOrder, sensingImperfection, serpentineSqueeze, shadowCaster, shadowWhispers, shaperOfReality,
        sharedAncestorsReligionTrait, shieldTrained, spiritGuide, spiritTalker, splitSecondDefense, stabilizingTouch,
        starchild, steadyStrength, stoicOptimism, strengthOfTheBarghest, strengthOfTheSunGoddessOfDawn, strengthSFanfare,
        strictJudgment, stripTheVeils, strongHeart, strongSwimmer, strongWilled, structuralKnowledge,
        talentedOrganizer, theCityProtectsGodOfCommerce, theFlexingArm, thirstForKnowledge, thrillSeeker, toilcrafterDwarfReligionTrait,
        undeadSlayer, underSiegeSunGoddess, underlyingPrinciples, unhingedMentality, unspeakableBond, unswayingLove,
        veilsUponVeils, venomDrenched, veteranOfBattle, vindictiveStrike, voiceOfMonsters, waspWhisperer,
        wavesSightReligion, weddedBliss, wellPrepared, wisdomInTheFleshGodOfPerfection, wiseTeacher, wolfCub,
        worthlessPawn, wreckingWrath, wronged,
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.TraitCategory
import com.grimlore.app.model.TraitDef

object RaceTraits {
    val adaptableFlattererFetchling = TraitDef(
        id = "race_adaptable_flatterer_fetchling",
        name = "Adaptable Flatterer (Fetchling)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on Bluff checks and on attack rolls against opponents who are denied their Dexterity bonus to AC against you.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val adriftAasimar = TraitDef(
        id = "race_adrift_aasimar",
        name = "Adrift (Aasimar)",
        category = TraitCategory.RACE,
        description = "You receive a +1 trait bonus on saving throws made to resist charm and compulsion effects.",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val adroitKasatha = TraitDef(
        id = "race_adroit_kasatha",
        name = "Adroit (Kasatha)",
        category = TraitCategory.RACE,
        description = "Benefit(s) If one of your hands is free and your base attack bonus is +1 or higher, you can draw a weapon as a free action combined with any move action including move actions to direct spells, manipulate items, stand up, and so on).",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val advantageousDistraction = TraitDef(
        id = "race_advantageous_distraction",
        name = "Advantageous Distraction (Goblin)",
        category = TraitCategory.RACE,
        description = "Once per day as a swift action , you can be momentarily distracted in combat—ducking an axe swing to inspect a toadstool, or stooping behind a tree to lick some bark and accidentally avoiding an arrow, and so on. When you activate this ability, you gain a +2 dodge bonus to your AC for 1 round.",
        source = "Pathfinder Player Companion: Goblins of Golarion",
    )
    val adventurousExplorerSongO = TraitDef(
        id = "race_adventurous_explorer_song_o",
        name = "Adventurous Explorer",
        category = TraitCategory.RACE,
        description = "When frightened or shaken , you only take a -1 penalty on your rolls instead of -2.",
    )
    val aerialObserverSylph = TraitDef(
        id = "race_aerial_observer_sylph",
        name = "Aerial Observer (Sylph)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +2 trait bonus on Perception checks while you are at least 30 feet above ground level.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val alchemicalBreathKoboldGreenScaled = TraitDef(
        id = "race_alchemical_breath_kobold_green_scaled",
        name = "Alchemical Breath (Kobold, Green-Scaled)",
        category = TraitCategory.RACE,
        description = "As a member of a green kobold tribe, you begin play with three pieces of the choking smoke variety of alchemical coal. Eating one of these pellets allows you to exhale noxious vapors, damaging and sickening your enemies. These pellets do not count against your starting character wealth.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val almostHuman = TraitDef(
        id = "race_almost_human",
        name = "Almost Human (Half-Orc)",
        category = TraitCategory.RACE,
        description = "You gain a + 4 trait bonus on Disguise checks to pass as human , and Disguise is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val amongHumansKitsune = TraitDef(
        id = "race_among_humans_kitsune",
        name = "Among Humans (Kitsune)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +2 trait bonus on Disguise checks to appear human while assuming your specific human form with the change shape racial trait, and Disguise is always a class skill for you.",
        source = "Pathfinder Player Companion: Dirty Tactics Toolbox",
    )
    val animalFriendGnome = TraitDef(
        id = "race_animal_friend_gnome",
        name = "Animal Friend (Gnome)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Will saving throws as long as an animal (Tiny or larger, must be at least indifferent toward you) is within 30 feet, and Handle Animal is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val animalisticAffliction = TraitDef(
        id = "race_animalistic_affliction",
        name = "Animalistic Affliction",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Handle Animal and wild empathy checks.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val anticipateEvilTiefling = TraitDef(
        id = "race_anticipate_evil_tiefling",
        name = "Anticipate Evil (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on opposed Dexterity -based skill checks against outsiders with the evil subtype. In addition, when your initiative is tied with such creatures, you always act first regardless of which of you has a higher initiative modifier.",
    )
    val arcaneDabblerElfRacialTrait = TraitDef(
        id = "race_arcane_dabbler_elf_racial_trait",
        name = "Arcane Dabbler (Elf)",
        category = TraitCategory.RACE,
        description = "Choose a 0-level arcane spell. You may cast that spell once per day as a spell-like ability. Your caster level is equal to your highest class level in a spellcasting class; if you have no caster level, it functions at CL 1st. The spell-like ability’s save DC is Intelligence – or Charisma -based (chosen when you select this trait).",
    )
    val arcaneProdigyDrow = TraitDef(
        id = "race_arcane_prodigy_drow",
        name = "Arcane Prodigy (Drow)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Drow Benefit(s) Once per day as an immediate action , you can double the duration of one of your racial spell-like abilities , as if using the Extend Spell metamagic feat .",
        source = "Pathfinder Player Companion: Agents of Evil",
    )
    val arcaneStudent = TraitDef(
        id = "race_arcane_student",
        name = "Arcane Student",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Knowledge (arcana) and Spellcraft checks, and you may make these checks untrained.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val armsMasterTieflingFaultspawn = TraitDef(
        id = "race_arms_master_tiefling_faultspawn",
        name = "Arms Master (Tiefling)",
        category = TraitCategory.RACE,
        description = "You take a –2 penalty on attack rolls made with weapons with which you are not proficient instead of the normal –4.",
    )
    val artisticDilettante = TraitDef(
        id = "race_artistic_dilettante",
        name = "Artistic Dilettante",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Appraise checks, and on checks for one Craft skill of your choice.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val aspiringBardHuman = TraitDef(
        id = "race_aspiring_bard_human",
        name = "Aspiring Bard (Human)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus to one category of Perform checks and a +2 trait bonus to any Knowledge (local) checks that deal with the local music scene.",
        source = "Pathfinder Companion: Taldor, Echoes of Glory",
    )
    val assimilatedNative = TraitDef(
        id = "race_assimilated_native",
        name = "Assimilated Native",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Intimidate checks to influence natives, but you suffer a -2 on Diplomacy checks to influence them.",
    )
    val auspiciousTattoo = TraitDef(
        id = "race_auspicious_tattoo",
        name = "Auspicious Tattoo",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Will saving throws.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val balloonHeaded = TraitDef(
        id = "race_balloon_headed",
        name = "Balloon Headed (Goblin)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Perception checks, and Perception is always a class skill for you. Any Escape Artist checks that requires you to squeeze your head through a tight space take a –8 penalty.",
        source = "Pathfinder Player Companion: Goblins of Golarion",
    )
    val baubleFascinationRatfolk = TraitDef(
        id = "race_bauble_fascination_ratfolk",
        name = "Bauble Fascination (Ratfolk)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on Use Magic Device checks, and Use Magic Device is always a class skill for you.",
        source = "Pathfinder Player Companion: Dirty Tactics Toolbox",
    )
    val beastBullyTiefling = TraitDef(
        id = "race_beast_bully_tiefling",
        name = "Beast Bully (Tiefling)",
        category = TraitCategory.RACE,
        description = "You can make an Intimidate check instead of a Handle Animal check when trying to handle or push an animal .",
    )
    val bentBodyTieflingBeastbrood = TraitDef(
        id = "race_bent_body_tiefling_beastbrood",
        name = "Bent Body (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus to CMD when resisting grapple attempts.",
    )
    val bigBonedTieflingHungerseed = TraitDef(
        id = "race_big_boned_tiefling_hungerseed",
        name = "Big Boned (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on combat maneuver checks made to overrun opponents, as well as a +1 trait bonus to your CMD against trip attempts.",
    )
    val bigEars = TraitDef(
        id = "race_big_ears",
        name = "Big Ears (Goblin)",
        category = TraitCategory.RACE,
        description = "While this might not quite be the case, you gain a +2 bonus on all Perception checks made to hear noises. Additionally, you can hear noises that normally only dogs or other animals can hear, like the sound of a dog whistle.",
        source = "Pathfinder Player Companion: Goblins of Golarion",
    )
    val bitterHeartChangeling = TraitDef(
        id = "race_bitter_heart_changeling",
        name = "Bitter Heart (Changeling)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Changeling Benefit(s) You gain a +2 trait bonus to confirm critical hits.",
        source = "Pathfinder Player Companion: Agents of Evil",
    )
    val bladeBravado = TraitDef(
        id = "race_blade_bravado",
        name = "Blade Bravado",
        category = TraitCategory.RACE,
        description = "When wielding a one-handed weapon and nothing in your off hand, you gain a +1 trait bonus on Acrobatics and Bluff checks.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val blessingOfDarknessTiefling = TraitDef(
        id = "race_blessing_of_darkness_tiefling",
        name = "Blessing of Darkness (Tiefling)",
        category = TraitCategory.RACE,
        description = "Whenever a spellcaster capable of channeling negative energy casts a beneficial spell on you, she acts as if she were one level higher for the purpose of determining that spell’s effects.",
    )
    val bloodAlgorithmAndroid = TraitDef(
        id = "race_blood_algorithm_android",
        name = "Blood Algorithm (Android)",
        category = TraitCategory.RACE,
        description = "Benefit(s) You gain a +2 trait bonus on saving throws against spells with the pain descriptor . Additionally, once per day when you are healed by a spell that targets constructs (such as a make whole spell), you heal 1 extra hit point per level of the spell.",
        source = "Pathfinder Player Companion: People of the River",
    )
    val bloodStalkerTieflingHellspawn = TraitDef(
        id = "race_blood_stalker_tiefling_hellspawn",
        name = "Blood Stalker (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +4 trait bonus on Survival checks made to track or follow a trail so long as you have dealt damage to the creature you are hunting within the last week.",
    )
    val bloodOfDragons = TraitDef(
        id = "race_blood_of_dragons",
        name = "Blood of Dragons",
        category = TraitCategory.RACE,
        description = "Choose one of the following: gain a +1 trait bonus on Perception checks, gain low-light vision , or gain a +2 trait bonus on saving throws against effects that cause sleep or paralysis .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val boarResilienceWereboarKin = TraitDef(
        id = "race_boar_resilience_wereboar_kin",
        name = "Boar Resilience (Wereboar-kin)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Wereboar-kin Benefit(s) You are unimpaired by being at exactly 0 hit points . In addition, you can ignore the Endurance prerequisite for the Diehard feat.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val bogScampKoboldBlackScaled = TraitDef(
        id = "race_bog_scamp_kobold_black_scaled",
        name = "Bog Scamp (Kobold, Black-Scaled)",
        category = TraitCategory.RACE,
        description = "You can swim through a deep bog at up to half your speed as a move action , instead of the normal quarter speed. Failing a swim check while in a deep bog doesn’t cause you to go underwater, even if you fail by 5 or more, though such a failure still results in a lack of progress.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val bornDamnedTiefling = TraitDef(
        id = "race_born_damned_tiefling",
        name = "Born Damned (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on saving throws against curses and magical effects that produce curses. You gain a +2 trait bonus on saving throws against spells and effects that have the [ curse ] descriptor.",
    )
    val bornInTheLightDhampir = TraitDef(
        id = "race_born_in_the_light_dhampir",
        name = "Born in the Light (Dhampir)",
        category = TraitCategory.RACE,
        description = "You gain a +2 bonus on checks and saves affected by the Endurance feat (this bonus does not stack with the bonus granted by the Endurance feat). When your light sensitivity causes you to become dazzled, you do not take the –1 penalty on sight-based Perception checks.",
        source = "Pathfinder Player Companion: Blood of the Night",
    )
    val bornToTheWaterIjo = TraitDef(
        id = "race_born_to_the_water_ijo",
        name = "Born to the Water",
        category = TraitCategory.RACE,
        description = "You gain a +1 bonus on Swim checks and only need to make Swim checks once every 2 hours to avoid fatigue , instead of once each hour.",
    )
    val bouncy = TraitDef(
        id = "race_bouncy",
        name = "Bouncy (Goblin)",
        category = TraitCategory.RACE,
        description = "Whenever you take falling damage, the first 1d6 points of lethal damage suffered in the fall are automatically converted to nonlethal damage . You also gain a +2 trait bonus on all Reflex saves made to avoid unexpected falls.",
        source = "Pathfinder Player Companion: Goblins of Golarion",
    )
    val bralaniSStepAasimarMusetouched = TraitDef(
        id = "race_bralani_s_step_aasimar_musetouched",
        name = "Bralani’s Step (Aasimar)",
        category = TraitCategory.RACE,
        description = "Once per day, you may move an additional 5 feet as part of a move action .",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val bredForWar = TraitDef(
        id = "race_bred_for_war",
        name = "Bred for War",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Intimidate checks and a +1 trait bonus on your CMB because of your great size. You must be at least 6 feet tall.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val brewmaster = TraitDef(
        id = "race_brewmaster",
        name = "Brewmaster (Dwarf)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Profession (brewer) and Craft (alchemy) checks, but you take a –1 penalty on Diplomacy checks made to change the attitude of dwarves who know that your family has shared brewing secrets with non-dwarves.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val bruteHalfOrc = TraitDef(
        id = "race_brute_half_orc",
        name = "Brute (Half-Orc)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Intimidate checks, and Intimidate is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val buriedAnxietyTieflingSpitespawn = TraitDef(
        id = "race_buried_anxiety_tiefling_spitespawn",
        name = "Buried Anxiety (Tiefling)",
        category = TraitCategory.RACE,
        description = "Pick a specific sort of object, color, sound, or similar relatively common phenomena. You gain a +2 trait bonus on saving throws made to resist fear effects except when you can see, hear, smell, or taste that which unnerves you.",
    )
    val burnishedSkinAasimarEmberkin = TraitDef(
        id = "race_burnished_skin_aasimar_emberkin",
        name = "Burnished Skin (Aasimar)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on saving throws made to disbelieve illusions.",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val businessVenturerRatfolk = TraitDef(
        id = "race_business_venturer_ratfolk",
        name = "Business Venturer (Ratfolk)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on Appraise , Knowledge (local), and Profession (merchant) checks, and one of these skills (your choice) is a class skill for you.",
        source = "Pathfinder Player Companion: Dirty Tactics Toolbox",
    )
    val brastlewarkBusinessmanGnome = TraitDef(
        id = "race_brastlewark_businessman_gnome",
        name = "Businessman (Gnome)",
        category = TraitCategory.RACE,
        description = "Join Our Discord!",
        source = "Pathfinder Chronicles – Cheliax: Empire of Devils",
    )
    val canopyProwlerCatfolk = TraitDef(
        id = "race_canopy_prowler_catfolk",
        name = "Canopy Prowler (Catfolk)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on Climb checks, and Climb is always a class skill for you. If you possess the climber racial trait, you also gain a +1 trait bonus on Stealth checks while climbing.",
        source = "Pathfinder Player Companion: Dirty Tactics Toolbox",
    )
    val caravanDroverHalfOrc = TraitDef(
        id = "race_caravan_drover_half_orc",
        name = "Caravan Drover (Half-orc)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You treat whips as martial weapons, and up to 10 animals and humanoids traveling with you can hustle or make a forced march for 1 hour longer than normal before taking nonlethal damage and becoming fatigued .",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val carefullyHiddenHuman = TraitDef(
        id = "race_carefully_hidden_human",
        name = "Carefully Hidden (Human)",
        category = TraitCategory.RACE,
        description = "Your life as a member of an unpopular ethnic group has given you an uncanny knack for avoiding detection.",
        source = "Pathfinder Companion: Taldor, Echoes of Glory",
    )
    val carnationScalesKobold = TraitDef(
        id = "race_carnation_scales_kobold",
        name = "Carnation Scales (Kobold)",
        category = TraitCategory.RACE,
        description = "You gain a +1 bonus on Survival checks, and Survival is always a class skill for you. Most kobolds with carnation scales also have the day raider alternate racial trait.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val celestialCommunityRacialAasimar = TraitDef(
        id = "race_celestial_community_racial_aasimar",
        name = "Celestial Community (Racial, Aasimar)",
        category = TraitCategory.RACE,
        description = "You may expend your once per day spell-like ability to spontaneously cast cure light wounds (CL equal to your character level), but doing so is draining and you take an amount of nonlethal damage equal to half the number of hit points you heal.",
        source = "Pathfinder Campaign Setting: Distant Shores",
    )
    val celestialTrackerAasimarAngelkin = TraitDef(
        id = "race_celestial_tracker_aasimar_angelkin",
        name = "Celestial Tracker (Aasimar)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Survival checks made to follow tracks. In addition, you treat trails as being up to 24 hours fresher than they actually are when using the Survival skill to follow tracks.",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val cellularMatch = TraitDef(
        id = "race_cellular_match",
        name = "Cellular Match",
        category = TraitCategory.RACE,
        description = "Whenever you are affected by a polymorph spell or effect, your nanites adjust completely at a molecular level. For the duration of the polymorph effect, you are treated as only a humanoid for the purpose of effects that target creatures by type. For example, a ranger’s favored enemy bonus against constructs wouldn’t apply to you while you are polymorphed, but nor would spells such as make whole .",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val cellularMatchAndroid = TraitDef(
        id = "race_cellular_match_android",
        name = "Cellular Match (Android)",
        category = TraitCategory.RACE,
        description = "Benefit(s) Whenever you are affected by a polymorph spell or effect, your nanites adjust completely at a molecular level. For the duration of the polymorph effect, you are treated as only a humanoid for the purpose of effects that target creatures by type. For example, a ranger’s favored enemy bonus against constructs wouldn’t apply to you while you are polymorphed, but nor would spells such as make whole . This trait modifies part of the android’s constructed racial trait, but otherwise that trait is unchanged a polymorphed android still can’t gain morale bonuses, is still immune to fear , and so on).",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val centaurVengeanceCentaur = TraitDef(
        id = "race_centaur_vengeance_centaur",
        name = "Centaur Vengeance (Centaur)",
        category = TraitCategory.RACE,
        description = "You gain a +2 bonus on saving throws against any dragon’s frightful presence .",
        source = "Pathfinder Player Companion: Dragonslayer’s Handbook",
    )
    val chainMasterTieflingShackleborn = TraitDef(
        id = "race_chain_master_tiefling_shackleborn",
        name = "Chain Master (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on combat maneuver checks made to trip opponents with a spiked chain or whip .",
    )
    val traitRaceChildOfZolurket = TraitDef(
        id = "race_trait_race_child_of_zolurket",
        name = "Child of Platinum (Dwarf)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus to weapon damage against undead .",
    )
    val clearheaded = TraitDef(
        id = "race_clearheaded",
        name = "Clearheaded (Dwarf)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on opposed checks against the Bluff and Disguise skills and a +1 trait bonus on saving throws against illusion effects.",
    )
    val clergyMemberAasimar = TraitDef(
        id = "race_clergy_member_aasimar",
        name = "Clergy Member (Aasimar)",
        category = TraitCategory.RACE,
        description = "You receive a +1 trait bonus on Diplomacy checks when interacting with ordained members of your religion, and once per week you can request aid from a temple of your faith. The GM has final say in what sort of aid you can reasonably request, but in general you may ask for the casting of a 1st-level spell or for a non-magical item worth 50 gp or less.",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val coldFortitudeKoboldWhiteScaled = TraitDef(
        id = "race_cold_fortitude_kobold_white_scaled",
        name = "Cold Fortitude (Kobold, White-Scaled)",
        category = TraitCategory.RACE,
        description = "You gain a +4 trait bonus on Fortitude saving throws against nonlethal cold damage.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val colonialEntitlement = TraitDef(
        id = "race_colonial_entitlement",
        name = "Colonial Entitlement",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Intimidate checks against primitives.",
    )
    val colonialSympathizer = TraitDef(
        id = "race_colonial_sympathizer",
        name = "Colonial Sympathizer",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Bluff and Diplomacy checks involving colonials and others with this trait.",
    )
    val colorThief = TraitDef(
        id = "race_color_thief",
        name = "Color Thief (Goblin)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Stealth checks, providing you wear only light armor or no armor.",
        source = "Pathfinder Player Companion: Goblins of Golarion",
    )
    val creativeManipulatorChangeling = TraitDef(
        id = "race_creative_manipulator_changeling",
        name = "Creative Manipulator (Changeling)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : Once per day, you may reroll a Charisma check you just made. You must take the result of the second roll, even if it is worse.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val creativeRealityRacialGanzi = TraitDef(
        id = "race_creative_reality_racial_ganzi",
        name = "Creative Reality (Racial, Ganzi)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Bluff checks, which increases to +5 when attempting to convince someone an honest answer is a falsehood.",
        source = "Pathfinder Campaign Setting: Distant Shores",
    )
    val crocodileSwimWerecrocodileKin = TraitDef(
        id = "race_crocodile_swim_werecrocodile_kin",
        name = "Crocodile Swim (Werecrocodile-kin)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Werecrocodile-kin Benefit(s) You gain a +2 trait bonus on Swim and Stealth checks while moving at half speed or less and mostly or completely underwater. One of these skills (your choice) becomes a class skill for you.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val cruelRagerHalfOrc = TraitDef(
        id = "race_cruel_rager_half_orc",
        name = "Cruel Rager (Half-orc)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Half-orc Benefit(s) If you successfully confirm a critical hit against an enemy while raging , you regain 1 round of rage. This can occur only once per rage .",
        source = "Pathfinder Player Companion: Agents of Evil",
    )
    val curseInTheBloodSkinwalker = TraitDef(
        id = "race_curse_in_the_blood_skinwalker",
        name = "Curse in the Blood (Skinwalker)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on saving throws against curses. You treat your caster level as 1 higher when casting spells and spell-like abilities with the curse descriptor .",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val darkMagicAffinityTiefling = TraitDef(
        id = "race_dark_magic_affinity_tiefling",
        name = "Dark Magic Affinity (Tiefling)",
        category = TraitCategory.RACE,
        description = "Whenever you cast a spell with the [ evil ] descriptor, you act as if you were one level higher for the purpose of determining that spell’s effects.",
    )
    val deadlyRushTieflingPitborn = TraitDef(
        id = "race_deadly_rush_tiefling_pitborn",
        name = "Deadly Rush (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on critical hit confirmation rolls made as part of a charge .",
    )
    val deathkeeperDwarf = TraitDef(
        id = "race_deathkeeper_dwarf",
        name = "Deathkeeper (Dwarf)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on saving throws against the supernatural abilities of undead creatures.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val deathtouched = TraitDef(
        id = "race_deathtouched",
        name = "Deathtouched (Bloodline)",
        category = TraitCategory.RACE,
        description = "You gain either a +1 trait bonus on Fortitude saving throws or a +2 trait bonus on saving throws against mind-affecting effects (your choice).",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val deathSDeputyTieflingGrimspawn = TraitDef(
        id = "race_death_s_deputy_tiefling_grimspawn",
        name = "Death’s Deputy (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on the damage dealt for any attack that would already reduce your target to negative hit points without this trait.",
    )
    val deepMarker = TraitDef(
        id = "race_deep_marker",
        name = "Deep Marker (Dwarf)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Survival checks, and a +1 trait bonus on saving throws against fear effects.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "survival")),
    )
    val destinedPioneerHuman = TraitDef(
        id = "race_destined_pioneer_human",
        name = "Destined Pioneer (Human)",
        category = TraitCategory.RACE,
        description = "Benefit(s) Choose a terrain from the ranger’s list of favored terrains. Once selected, this choice cannot be changed.",
        source = "Pathfinder Player Companion: People of the River",
    )
    val dilettanteArtistElf = TraitDef(
        id = "race_dilettante_artist_elf",
        name = "Dilettante Artist (Elf)",
        category = TraitCategory.RACE,
        description = "Art for you is a social gateway and you use it to influence and penetrate high society.",
        source = "Pathfinder Companion: Taldor, Echoes of Glory",
    )
    val divineTheMysteryHuman = TraitDef(
        id = "race_divine_the_mystery_human",
        name = "Divine the Mystery (Human)",
        category = TraitCategory.RACE,
        description = "Benefit(s) You gain a +2 trait bonus on Knowledge (engineering) checks to identify creatures with the robot subtype and relics of technology. When using Bluff to feint against an intelligent construct , you do not take a penalty for feinting against a non- humanoid .",
        source = "Pathfinder Player Companion: People of the River",
    )
    val dogSniffHate = TraitDef(
        id = "race_dog_sniff_hate",
        name = "Dog-Sniff-Hate (Goblin)",
        category = TraitCategory.RACE,
        description = "You gain the scent special quality but only against canine creatures, like dogs or wolves, including monstrous hounds such as hell hounds , yeth hounds , and even werewolves . You gain a +2 trait bonus on attack rolls against dogs you can smell.",
        source = "Pathfinder Player Companion: Goblins of Golarion",
    )
    val dowsingSuli = TraitDef(
        id = "race_dowsing_suli",
        name = "Dowsing (Suli)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on Survival checks. Whenever you succeed at a Survival check to follow tracks in desert terrain, you can always tell how long ago the tracks were made (though supernatural abilities and spells still impede this ability as appropriate).",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val draconicEchoKoboldBlueScaled = TraitDef(
        id = "race_draconic_echo_kobold_blue_scaled",
        name = "Draconic Echo (Kobold, Blue-Scaled)",
        category = TraitCategory.RACE,
        description = "You are able to cast ghost sound twice per day as a spell-like ability . The caster level for this effect is equal to your character level. This spell-like ability’s save DC is Intelligence -based.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val draconicLineageRace = TraitDef(
        id = "race_draconic_lineage_race",
        name = "Draconic Lineage (Race)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on saving throws against fear and against any effect created by a creature of the dragon type. If you gain a bloodrager or sorcerer bloodline , you must choose draconic.",
        source = "Pathfinder Player Companion: Legacy of Dragons",
    )
    val dualbornSuli = TraitDef(
        id = "race_dualborn_suli",
        name = "Dualborn (Suli)",
        category = TraitCategory.RACE,
        description = "Benefit(s) You gain racial energy resistance only to the energy types you choose, and not to others. When using your elemental assault ability, you can only sheath your arms in the energy types selected, but you can choose to sheath your primary hand with one of the selected energy types and your off-hand with the other. Attacks made with each hand (or a weapon held in each hand) deal bonus energy damage of the selected type. While wielding a two-handed weapon, half of the bonus energy damage is one energy type and half is the other.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val durableChangeWerebearOrWerebearKin = TraitDef(
        id = "race_durable_change_werebear_or_werebear_kin",
        name = "Durable Change (Werebear-kin)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Werebear-kin Benefit(s) When you use your change shape ability, you can choose to gain the benefits of the Endurance feat rather than gaining a special ability.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val earthsenseOread = TraitDef(
        id = "race_earthsense_oread",
        name = "Earthsense (Oread)",
        category = TraitCategory.RACE,
        description = "Benefit(s) As a swift action , you can gain tremorsense to a range of 60 feet until the beginning of your next turn. You can use this ability once per day at 1st level, plus one additional time per day at 5th level and every 5 levels thereafter, to a maximum of five times per day at 20th level.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val elaborateTrapperKoboldBlueScaled = TraitDef(
        id = "race_elaborate_trapper_kobold_blue_scaled",
        name = "Elaborate Trapper (Kobold, Blue-Scaled)",
        category = TraitCategory.RACE,
        description = "When creating a trap , if your Craft ( trap ) roll exceeds the DC of the check by 5 or more, that trap’s Disable Device DC increases by 2.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val elvenReflexesHalfElf = TraitDef(
        id = "race_elven_reflexes_half_elf",
        name = "Elven Reflexes (Half-Elf)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on initiative checks.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
        modifiers = listOf(StatModifier(StatTarget.INITIATIVE, 2)),
    )
    val elvenSerenityRacialTraitHalfElfRaisedByElves = TraitDef(
        id = "race_elven_serenity_racial_trait_half_elf_raised_by_elves",
        name = "Elven Serenity (Half-Elf raised by Elves)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +2 trait bonus on Diplomacy and Handle Animal checks to calm other creatures. You need not speak the same language to attempt a Diplomacy check in this manner.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val enduringHeritageTiefling = TraitDef(
        id = "race_enduring_heritage_tiefling",
        name = "Enduring Heritage (Tiefling)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Tiefling Benefit(s) You can channel your evil ancestry to take advantage of any effects for which such an identity would matter (such as detect evil ). You detect as an evil outsider with the same number of HD as you possess. You can begin or end this effect as a swift action . You can maintain this effect for a number of rounds per day equal to your HD.",
        source = "Pathfinder Player Companion: Agents of Evil",
    )
    val enlightenedWarriorAasimarIdyllkin = TraitDef(
        id = "race_enlightened_warrior_aasimar_idyllkin",
        name = "Enlightened Warrior (Aasimar)",
        category = TraitCategory.RACE,
        description = "You may take levels in monk even while maintaining a neutral or neutral good alignment.",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val ethicalLeaderAasimar = TraitDef(
        id = "race_ethical_leader_aasimar",
        name = "Ethical Leader (Aasimar)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus to your Leadership score if all your cohorts and followers have an alignment within one step of your alignment .",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val everHome = TraitDef(
        id = "race_ever_home",
        name = "Ever Home",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Knowledge (geography) and Sleight of Hand checks.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val everWaryTiefling = TraitDef(
        id = "race_ever_wary_tiefling",
        name = "Ever Wary (Tiefling)",
        category = TraitCategory.RACE,
        description = "During the surprise round and before your first action in combat, you can apply half your Dexterity bonus (if any) to your AC. You still count as flat-footed for the purposes of attacks and effects.",
    )
    val expertDistractorIfrit = TraitDef(
        id = "race_expert_distractor_ifrit",
        name = "Expert Distractor (Ifrit)",
        category = TraitCategory.RACE,
        description = "Benefit(s) Whenever you damage an opponent that is casting a spell with a melee attack that deals fire damage (such as a flaming weapon or a torch ), the DC of the concentration check for your opponent to cast the spell is equal to 10 + the non-fire damage dealt + double the fire damage dealt + the spell’s level (instead of just 10 + the damage dealt + the spell’s level).",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val eyesOfTheSunHuman = TraitDef(
        id = "race_eyes_of_the_sun_human",
        name = "Eyes of the Sun (Human)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on saving throws against effects that would cause you to become dazzled or blinded , and once per day when you would be dazzled or blinded by an effect, you can reduce the duration of that effect by half (minimum 1 round). You cannot use this ability if you are already dazzled or blinded or if you have the light sensitivity or light blindness special quality.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val failedApprenticeHalfElf = TraitDef(
        id = "race_failed_apprentice_half_elf",
        name = "Failed Apprentice (Half-Elf)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on saves against arcane spells.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val faithHealerAasimar = TraitDef(
        id = "race_faith_healer_aasimar",
        name = "Faith Healer (Aasimar)",
        category = TraitCategory.RACE,
        description = "You can make a Heal check weekly to earn money as though making a Profession check. In addition, you gain a +1 trait bonus on Heal checks.",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val familyConnectionsTiefling = TraitDef(
        id = "race_family_connections_tiefling",
        name = "Family Connections (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Bluff and Diplomacy checks made against outsiders belonging to the evil subtype.",
    )
    val fanaticHuman = TraitDef(
        id = "race_fanatic_human",
        name = "Fanatic (Human)",
        category = TraitCategory.RACE,
        description = "Your years spent in libraries reading every musty tome you could find about ancient lost civilizations has given you insight into the subjects of history and the arcane.",
        source = "Pathfinder Companion: Taldor, Echoes of Glory",
    )
    val felineInstinctWeretigerOrWeretigerKin = TraitDef(
        id = "race_feline_instinct_weretiger_or_weretiger_kin",
        name = "Feline Instinct (Weretiger or Weretiger-kin)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Weretiger or Weretiger-kin Benefit(s) In any combat in which you act during the surprise round, you gain a +3 trait bonus on your initiative check.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val fiendBlood = TraitDef(
        id = "race_fiend_blood",
        name = "Fiend Blood (Bloodline)",
        category = TraitCategory.RACE,
        description = "Choose one of the following skills: Bluff , Intimidate , or Knowledge (planes). You gain a +1 trait bonus on checks with that skill, and it is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val fiendishSniperTiefling = TraitDef(
        id = "race_fiendish_sniper_tiefling",
        name = "Fiendish Sniper (Tiefling)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +5 trait bonus on Stealth checks following a sniping attack.",
        source = "Pathfinder Player Companion: Dirty Tactics Toolbox",
    )
    val fieryGlareIfrit = TraitDef(
        id = "race_fiery_glare_ifrit",
        name = "Fiery Glare (Ifrit)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You can always take 10 on Intimidate checks, even in combat.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val fightWithTheFlockWerebatOrWerebatKin = TraitDef(
        id = "race_fight_with_the_flock_werebat_or_werebat_kin",
        name = "Fight with the Flock (Werebat or Werebat-kin)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Werebat or Werebat-kin Benefit(s) As long as you are within 10 feet of at least two allies, you gain a +1 trait bonus on Intimidate checks and attack rolls to make attack of opportunity .",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val finalEmbraceDhampir = TraitDef(
        id = "race_final_embrace_dhampir",
        name = "Final Embrace (Dhampir)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on grapple combat maneuver checks to pin an opponent.",
        source = "Pathfinder Player Companion: Blood of the Night",
    )
    val finishTheFightRacialTraitHalfOrcRaisedByOrcs = TraitDef(
        id = "race_finish_the_fight_racial_trait_half_orc_raised_by_orcs",
        name = "Finish the Fight (Half-Orc raised by Orcs)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on attack rolls against opponents you already injured in the past 24 hours.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val fireTonguedKoboldRedScaled = TraitDef(
        id = "race_fire_tongued_kobold_red_scaled",
        name = "Fire-Tongued (Kobold, Red-Scaled)",
        category = TraitCategory.RACE,
        description = "In addition to speaking Draconic, you begin play with the ability to speak Ignan.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val firebugKoboldRedScaled = TraitDef(
        id = "race_firebug_kobold_red_scaled",
        name = "Firebug (Kobold, Red-Scaled)",
        category = TraitCategory.RACE,
        description = "You are able to cast spark three times per day as a spell-like ability . The caster level is equal to your character level. This spell-like ability’s save DC is Intelligence -based.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val flairForDestructionTieflingPitborn = TraitDef(
        id = "race_flair_for_destruction_tiefling_pitborn",
        name = "Flair for Destruction (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on weapon damage rolls made against objects and constructs .",
    )
    val followingBreezeSylph = TraitDef(
        id = "race_following_breeze_sylph",
        name = "Following Breeze (Sylph)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : As long as you get a running start, you gain a +2 trait bonus on Acrobatics checks made to jump. Your speed increases by 5 feet when you use the run action.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val forestSensesGnome = TraitDef(
        id = "race_forest_senses_gnome",
        name = "Forest Senses (Gnome)",
        category = TraitCategory.RACE,
        description = "Benefit(s) When in any unsettled, uncivilized terrain, you gain a +2 trait bonus on Perception checks to act during a surprise round, and take no penalty on Perception checks while sleeping.",
        source = "Pathfinder Player Companion: Heroes of the Wild",
    )
    val traitRaceElfForlorn = TraitDef(
        id = "race_trait_race_elf_forlorn",
        name = "Forlorn (Elf)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Fortitude saving throws.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val foulBelch = TraitDef(
        id = "race_foul_belch",
        name = "Foul Belch (Goblin)",
        category = TraitCategory.RACE,
        description = "Once per day as a standard action , you can force a particularly odious belch at a single opponent within 5 feet. The character affected must make a DC 12 Fortitude save or be sickened for 1d6 rounds. The save DC is Constitution -based.",
        source = "Pathfinder Player Companion: Goblins of Golarion",
    )
    val freedSlaveBellflowerNetworkHalfling = TraitDef(
        id = "race_freed_slave_bellflower_network_halfling",
        name = "Freed Slave (Halfling)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Diplomacy and Knowledge (nobility) checks and Knowledge (nobility) is a class skill for you.",
    )
    val freedomFighterHalfling = TraitDef(
        id = "race_freedom_fighter_halfling",
        name = "Freedom Fighter (Halfling)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on any skill check or attack roll made during the process of escaping capture or in helping a slave escape bondage, and Escape Artist is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val friendlessTiefling = TraitDef(
        id = "race_friendless_tiefling",
        name = "Friendless (Tiefling)",
        category = TraitCategory.RACE,
        description = "You can make Heal checks on yourself for the purposes of treating deadly wounds, diseases, and poisons.",
    )
    val frostSpitterKoboldWhiteScaled = TraitDef(
        id = "race_frost_spitter_kobold_white_scaled",
        name = "Frost Spitter (Kobold, White-Scaled)",
        category = TraitCategory.RACE,
        description = "Once per day, you can quickly exhale to produce a frigid cloud of dense fog that quickly sinks to the ground. This freezing mist covers a 10-foot-square area with slippery ice that’s as difficult to traverse as an ice sheet.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val traitRaceHumanGenieBlood = TraitDef(
        id = "race_trait_race_human_genie_blood",
        name = "Genie Blood (Human)",
        category = TraitCategory.RACE,
        description = "Select an element (air, earth, fire, or water). You gain a +1 trait bonus on saving throws against attacks that utilize that element (cold for air, acid for earth, fire for fire, and electricity for water), and gain a +1 trait bonus on Bluff , Diplomacy , Intimidate , and Sense Motive checks made against creatures of that subtype.",
    )
    val glibBarristerChelaxian = TraitDef(
        id = "race_glib_barrister_chelaxian",
        name = "Glib Barrister",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Linguistics checks to create forgeries.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val goblinFoolhardiness = TraitDef(
        id = "race_goblin_foolhardiness",
        name = "Goblin Foolhardiness (Goblin)",
        category = TraitCategory.RACE,
        description = "When facing an enemy that’s larger than you are, if you have no allies in any adjacent squares, your posturing, bravado, and cussing grant you a +1 trait bonus on attack rolls with non-reach melee weapons.",
        source = "Pathfinder Player Companion: Goblins of Golarion",
    )
    val godScornTieflingFoulspawn = TraitDef(
        id = "race_god_scorn_tiefling_foulspawn",
        name = "God Scorn (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on saving throws against divine spells.",
    )
    val goldenScalesKobold = TraitDef(
        id = "race_golden_scales_kobold",
        name = "Golden Scales (Kobold)",
        category = TraitCategory.RACE,
        description = "You take a –1 penalty on Bluff checks and Diplomacy checks when dealing with other kobolds , but a +2 bonus on Bluff checks and Diplomacy checks when dealing with non- reptilian humanoids .",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val goldsniffer = TraitDef(
        id = "race_goldsniffer",
        name = "Goldsniffer (Dwarf)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Perception checks related to metals, jewels, and gemstones.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val goodInfluenceAasimarLawbringers = TraitDef(
        id = "race_good_influence_aasimar_lawbringers",
        name = "Good Influence (Aasimar)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Diplomacy checks when attempting to persuade a nongood creature to make a decision that benefits the cause of good, and when persuading a nonlawful creature to make a decision in line with the laws of the region.",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val grounded = TraitDef(
        id = "race_grounded",
        name = "Grounded (Dwarf)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on balance-related Acrobatics checks, and a +1 trait bonus on Reflex saves.",
    )
    val halfForgottenSecretsDhampirAjibachanas = TraitDef(
        id = "race_half_forgotten_secrets_dhampir_ajibachanas",
        name = "Half-Forgotten Secrets (Dhampir)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on checks with two Knowledge skills of your choice, and one of these skills becomes a class skill.",
        source = "Pathfinder Player Companion: Blood of the Night",
    )
    val harrowBorn = TraitDef(
        id = "race_harrow_born",
        name = "Harrow Born",
        category = TraitCategory.RACE,
        description = "You start play with a harrow deck passed down from a relative. Because of your skill with fortune-telling, you gain a +1 trait bonus on initiative checks.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val harrowChosen = TraitDef(
        id = "race_harrow_chosen",
        name = "Harrow Chosen (Human)",
        category = TraitCategory.RACE,
        description = "You begin play with your family’s heirloom harrow deck. If you use this specific harrow deck as an additional focus component when you cast a divination spell, your caster level is treated as being 2 levels higher. Additionally, twice per week, you can spend 10 minutes consulting this harrow deck on a particular action to gain the effects of the spell augury as a spellcaster of your character level. No one other than you gains these benefits from this harrow deck. If your harrow deck is destroyed, it cannot be replaced. However, by returning to your family, paying 300 gp on materials, and spending 1 week immersed in the songs and stories of your people, you can create a new harrow deck that grants half the benefits of the lost heirloom.",
    )
    val heatFortitudeKoboldRedScaled = TraitDef(
        id = "race_heat_fortitude_kobold_red_scaled",
        name = "Heat Fortitude (Kobold, Red-Scaled)",
        category = TraitCategory.RACE,
        description = "You gain a +4 trait bonus on Fortitude saving throws against nonlethal damage from heat.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val helpful = TraitDef(
        id = "race_helpful",
        name = "Helpful (Halfling)",
        category = TraitCategory.RACE,
        description = "Whenever you successfully perform an aid another action, you grant your ally a +4 bonus instead of the normal +2.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val historianHuman = TraitDef(
        id = "race_historian_human",
        name = "Historian (Human)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Knowledge (history) checks and bardic knowledge checks, and Knowledge (history) is always a class skill for you.",
    )
    val horseLordKeleshite = TraitDef(
        id = "race_horse_lord_keleshite",
        name = "Horse Lord",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Handle Animal checks, and a +1 trait bonus on Ride checks. This trait applies only to horses.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val iceWalkerKellid = TraitDef(
        id = "race_ice_walker_kellid",
        name = "Ice Walker",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on saving throws against attacks that deal cold damage. Furthermore, you may ignore the Acrobatics penalty for ice and can move across ice at normal speed.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val icyMementosKoboldWhiteScaled = TraitDef(
        id = "race_icy_mementos_kobold_white_scaled",
        name = "Icy Mementos (Kobold, White-Scaled)",
        category = TraitCategory.RACE,
        description = "You begin play with three bottles of liquid ice. These don’t count against your starting character wealth.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val illusionObsessionGnome = TraitDef(
        id = "race_illusion_obsession_gnome",
        name = "Illusion Obsession (Gnome)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus to your caster level when casting illusions in the figment subschool.",
        source = "Pathfinder Player Companion: Dirty Tactics Toolbox",
    )
    val inciterTiefling = TraitDef(
        id = "race_inciter_tiefling",
        name = "Inciter (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Bluff checks made to convince creatures to attack each other.",
    )
    val industriousGnome = TraitDef(
        id = "race_industrious_gnome",
        name = "Industrious (Gnome)",
        category = TraitCategory.RACE,
        description = "Benefit(s) When you successfully use the aid another action to aid an ally’s Craft or Profession check, that character gains an additional +1 trait bonus on the check (in addition to the +2 bonus normally granted for successfully aiding another).",
        source = "Pathfinder Player Companion: People of the River",
    )
    val infernalInfluenceHuman = TraitDef(
        id = "race_infernal_influence_human",
        name = "Infernal Influence (Human)",
        category = TraitCategory.RACE,
        description = "Join Our Discord!",
        source = "Pathfinder Chronicles – Cheliax: Empire of Devils",
    )
    val inheritor = TraitDef(
        id = "race_inheritor",
        name = "Inheritor",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Knowledge (history) checks and a +2 trait bonus on Appraise checks related to objects of ancient origin or made to identify ioun stones .",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val inheritorGillman = TraitDef(
        id = "race_inheritor_gillman",
        name = "Inheritor (Gillman)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : Whenever you use the aid another action to aid an adjacent ally, increase the bonus you grant your ally by 1. This is a trait bonus .",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val innocentAasimar = TraitDef(
        id = "race_innocent_aasimar",
        name = "Innocent (Aasimar)",
        category = TraitCategory.RACE,
        description = "When you make a Bluff check to tell a lie, your target always wants to believe you, granting you the standard +5 bonus on your Bluff check. This bonus only applies if the lie you tell is either believable or unlikely.",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val inquisitiveBantererCatfolk = TraitDef(
        id = "race_inquisitive_banterer_catfolk",
        name = "Inquisitive Banterer (Catfolk)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on Diplomacy checks. In addition, you can use Diplomacy to gather information in 1d2 hours instead of 1d4.",
        source = "Pathfinder Player Companion: Dirty Tactics Toolbox",
    )
    val instantFriendshipSuli = TraitDef(
        id = "race_instant_friendship_suli",
        name = "Instant Friendship (Suli)",
        category = TraitCategory.RACE,
        description = "Benefit(s) Once per day, you can treat an Intimidate roll to improve a creature’s attitude toward you as if you had used Diplomacy instead.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val inuredToDiseaseWereratKin = TraitDef(
        id = "race_inured_to_disease_wererat_kin",
        name = "Inured to Disease (Wererat-kin)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Wererat-kin Benefit(s) You gain a +2 trait bonus on Fortitude saving throws against diseases.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val ironControlRacialTraitHalfOrcRaisedByHumans = TraitDef(
        id = "race_iron_control_racial_trait_half_orc_raised_by_humans",
        name = "Iron Control (Half-Orc raised by Humans)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : Whenever you’re confused and roll to determine behavior in a given round, subtract 10 from the result.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val keeperOfTheAncestralScrollsTian = TraitDef(
        id = "race_keeper_of_the_ancestral_scrolls_tian",
        name = "Keeper of the Ancestral Scrolls",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Knowledge (history), and Knowledge (nobility) checks, and one of these skills (your choice) is always a class skill for you.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val koboldFaithKobold = TraitDef(
        id = "race_kobold_faith_kobold",
        name = "Kobold Faith (Kobold)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +2 trait bonus on Diplomacy checks when dealing with other kobolds . Additionally, if your deity grants the Artifice, Earth, or Trickery domain , then your kobold faith unlocks a corresponding subdomain: Trap, Radiation, or Ambush.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val koboldHerbalistKoboldGreenScaled = TraitDef(
        id = "race_kobold_herbalist_kobold_green_scaled",
        name = "Kobold Herbalist (Kobold, Green-Scaled)",
        category = TraitCategory.RACE,
        description = "Once per day, you can attempt a DC 20 Survival check instead of a Craft (alchemy) check to create a single dose of scent cloak without paying any cost for raw materials. Any scent cloak created using this method must be used within 24 hours, or it becomes inert.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val lanternSpiritAasimarLawbringers = TraitDef(
        id = "race_lantern_spirit_aasimar_lawbringers",
        name = "Lantern Spirit (Aasimar)",
        category = TraitCategory.RACE,
        description = "You feel a strange sense of nostalgia whenever you use your continual flame spell-like ability , and can use it as a move action instead of a standard action .",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val lastingFerociousnessHalfOrc = TraitDef(
        id = "race_lasting_ferociousness_half_orc",
        name = "Lasting Ferociousness (Half-orc)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Half-orc Benefit(s) Increase the number of rounds you can act as disabled from your orc ferocity racial trait to 2 rounds.",
        source = "Pathfinder Player Companion: Agents of Evil",
    )
    val latentPsionHuman = TraitDef(
        id = "race_latent_psion_human",
        name = "Latent Psion (Human)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on saves against mind-affecting effects.",
    )
    val traitRaceHalfOrcLegacyOfSand = TraitDef(
        id = "race_trait_race_half_orc_legacy_of_sand",
        name = "Legacy of Sand (Half-Orc)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on all Will saving throws.",
    )
    val lettered = TraitDef(
        id = "race_lettered",
        name = "Lettered (Halfling)",
        category = TraitCategory.RACE,
        description = "Linguistics is a class skill for you, and you gain a +1 trait bonus on Linguistics checks made for the purpose of deciphering writing in an unfamiliar language. You never draw a false conclusion if you fail your Linguistics check; instead, you simply realize you cannot make sense of the writing.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val lightningBlessedKoboldBlueScaled = TraitDef(
        id = "race_lightning_blessed_kobold_blue_scaled",
        name = "Lightning-Blessed (Kobold, Blue-Scaled)",
        category = TraitCategory.RACE,
        description = "You begin play with three vials of bottled lighting. These don’t count against your starting character wealth.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val lillendSHarpAasimarMusetouched = TraitDef(
        id = "race_lillend_s_harp_aasimar_musetouched",
        name = "Lillend’s Harp (Aasimar)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Perform (string) checks. This bonus increases to +2 when you make a Perform check as part of a bardic performance .",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val linguisticGeniusDhampirRuShi = TraitDef(
        id = "race_linguistic_genius_dhampir_ru_shi",
        name = "Linguistic Genius (Dhampir)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Linguistics checks, and learn to speak and read one additional language from your list of racial languages. Linguistics is always a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "linguistics")),
        source = "Pathfinder Player Companion: Blood of the Night",
    )
    val liquidTonguedKoboldBlueScaled = TraitDef(
        id = "race_liquid_tongued_kobold_blue_scaled",
        name = "Liquid-Tongued (Kobold, Blue-Scaled)",
        category = TraitCategory.RACE,
        description = "In addition to speaking Draconic, you begin play with the ability to speak Aquan.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val lycanthropicBloodlustWerewolfKin = TraitDef(
        id = "race_lycanthropic_bloodlust_werewolf_kin",
        name = "Lycanthropic Bloodlust (Werewolf-kin)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Werewolf-kin Benefit(s) Once per day, when you deal damage to a foe with a natural attack , you may gain 1d6 temporary hit points as an immediate action . These temporary hit points last for 1 minute.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val magicInTheBloodChangeling = TraitDef(
        id = "race_magic_in_the_blood_changeling",
        name = "Magic in the Blood (Changeling)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Changeling Benefit(s) Select one of the following spells: bleed , create water , dancing lights , detect good , ghost sound , putrefy food and drink . You can cast this spell three times per day as a spell-like ability .",
        source = "Pathfinder Player Companion: Agents of Evil",
    )
    val malignInstrumentTiefling = TraitDef(
        id = "race_malign_instrument_tiefling",
        name = "Malign Instrument (Tiefling)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Tiefling Benefit(s) Select a good-aligned deity. Add 1 to the DCs of your spells’ saves when targeting a good-aligned outsider or divine spellcaster who serves that deity.",
        source = "Pathfinder Player Companion: Agents of Evil",
    )
    val maridSFuryUndine = TraitDef(
        id = "race_marid_s_fury_undine",
        name = "Marid’s Fury (Undine)",
        category = TraitCategory.RACE,
        description = "Benefit(s) When you use your hydraulic push spell-like ability , it can extinguish magical fires as well as non-magical fires as long as you succeed at an opposed caster level check (the DC is equal to 11 + the magical fire’s caster level ).",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val markedByNaturesMagic = TraitDef(
        id = "race_marked_by_natures_magic",
        name = "Marked by Nature’s Magic (Skinwalker)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Skinwalker Benefit(s) You gain a +1 trait bonus on Knowledge (nature) checks involving fey and on Diplomacy checks to influence fey. Knowledge (nature) is always a class skill for you.",
        source = "Pathfinder Campaign Setting: Inner Sea Races",
    )
    val marketRatKeleshite = TraitDef(
        id = "race_market_rat_keleshite",
        name = "Market Rat",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Appraise and Knowledge (local) checks.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val martyrSBloodAasimar = TraitDef(
        id = "race_martyr_s_blood_aasimar",
        name = "Martyr’s Blood (Aasimar)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : As long as your current hit point total is less than half of your maximum hit points possible, you gain a +1 trait bonus on attack rolls against evil foes.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val masterOfTheSuddenStrikeTian = TraitDef(
        id = "race_master_of_the_sudden_strike_tian",
        name = "Master of the Sudden Strike",
        category = TraitCategory.RACE,
        description = "When you wield a masterwork version of any sword if you act before your opponent during the surprise round, you gain a +2 trait bonus on weapon damage rolls for the surprise round only. This additional damage is precision damage.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val masterfulDemeanorHuman = TraitDef(
        id = "race_masterful_demeanor_human",
        name = "Masterful Demeanor (Human)",
        category = TraitCategory.RACE,
        description = "Join Our Discord!",
        source = "Pathfinder Chronicles – Cheliax: Empire of Devils",
    )
    val masteryOfFormSkinwalker = TraitDef(
        id = "race_mastery_of_form_skinwalker",
        name = "Mastery of Form (Skinwalker)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Skinwalker Benefit(s) You gain a +2 trait bonus on saving throws against polymorph effects.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val militantMerchantDwarf = TraitDef(
        id = "race_militant_merchant_dwarf",
        name = "Militant Merchant (Dwarf)",
        category = TraitCategory.RACE,
        description = "You know what it takes to get your goods to market and will stop at nothing to protect your products. Years of fending off thieves, cutthroats, and brigands have given you a sixth sense when it comes to danger.",
        source = "Pathfinder Companion: Taldor, Echoes of Glory",
    )
    val mindTrapperDhampirSvetocher = TraitDef(
        id = "race_mind_trapper_dhampir_svetocher",
        name = "Mind Trapper (Dhampir)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Charisma checks to convince an ally enchanted by one of your charm spells (such as charm person or charm monster ) to do things it wouldn’t normally do.",
        source = "Pathfinder Player Companion: Blood of the Night",
    )
    val motherlessTiefling = TraitDef(
        id = "race_motherless_tiefling",
        name = "Motherless (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Bluff and Disguise checks made for the purpose of making you seem injured, sickly, or weak in some other way.",
    )
    val naniteRevivalAndroid = TraitDef(
        id = "race_nanite_revival_android",
        name = "Nanite Revival (Android)",
        category = TraitCategory.RACE,
        description = "Benefit(s) Once per day as an immediate action , you can command your nanites to stabilize you while you are dying , even while unconscious or helpless . This does not count as a use of your nanite surge ability.",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val neutralizingGutRaceTiefling = TraitDef(
        id = "race_neutralizing_gut_race_tiefling",
        name = "Neutralizing Gut (Race, Tiefling)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +2 trait bonus on saving throws against contact and inhaled poisons, and a +3 trait bonus on saving throws against ingested poisons.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val nineTailedScionKitsune = TraitDef(
        id = "race_nine_tailed_scion_kitsune",
        name = "Nine-Tailed Scion (Kitsune)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on caster level checks for your racial spell-like abilities as well as those from the Magical Tail feat. Additionally, you can select Magical Tail as a bonus feat whenever your favored class grants you a bonus bloodline feat, combat feat , or metamagic feat instead of the normal type of feat granted by that class. You cannot exchange specific feats granted by a class or race for Magical Tail in this manner; for instance, a monk cannot exchange his Stunning Fist feat for Magical Tail .",
        source = "Pathfinder Player Companion: Dirty Tactics Toolbox",
    )
    val nomadicBasO = TraitDef(
        id = "race_nomadic_bas_o",
        name = "Nomadic",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Knowledge (geography) and Survival checks, and one of these skills (your choice) is always a class skill for you.",
    )
    val numerologicalGiftDhampirRuShi = TraitDef(
        id = "race_numerological_gift_dhampir_ru_shi",
        name = "Numerological Gift (Dhampir)",
        category = TraitCategory.RACE,
        description = "When you select this trait, roll 3d6. The resulting number becomes your numerological totem and can never be changed. Once per day, when you roll your totem number on a d20 (such as an attack roll , save, or skill check), you may treat that roll as if you had rolled a natural 20 on the die.",
        source = "Pathfinder Player Companion: Blood of the Night",
    )
    val oldBeforeYourTimeDhampirAncientBorn = TraitDef(
        id = "race_old_before_your_time_dhampir_ancient_born",
        name = "Old Before Your Time (Dhampir)",
        category = TraitCategory.RACE,
        description = "Any creature trying to discern your true age must make a Perception or Sense Motive check opposed by your Bluff check; you gain a +5 trait bonus on This check. You gain a +2 trait bonus on Disguise checks if your disguise makes you look at least one age category older, and ignore the check penalty for disguising yourself as a different age category while doing so.",
        source = "Pathfinder Player Companion: Blood of the Night",
    )
    val oozeDefenseKoboldBlackScaled = TraitDef(
        id = "race_ooze_defense_kobold_black_scaled",
        name = "Ooze Defense (Kobold, Black-Scaled)",
        category = TraitCategory.RACE,
        description = "You begin play with three alkali flasks. These don’t count against your starting character wealth.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val openHandAndMind = TraitDef(
        id = "race_open_hand_and_mind",
        name = "Open Hand and Mind",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Acrobatics and Knowledge (religion) checks. If you have a ki pool , once per day as a swift action , you may channel your ki during an unarmed strike , gaining a +2 trait bonus on one damage roll. This additional damage is precision damage.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val operaticChelaxian = TraitDef(
        id = "race_operatic_chelaxian",
        name = "Operatic",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Perform (sing) checks. Furthermore you have memorized the works of many sung in an ancient tongue (choose an ancient language), granting you a +2 trait bonus on Linguistics checks when trying to decipher the chosen language.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val outcast = TraitDef(
        id = "race_outcast",
        name = "Outcast (Half-Orc)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Survival skill checks, and Survival is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val painArtistTieflingShackleborn = TraitDef(
        id = "race_pain_artist_tiefling_shackleborn",
        name = "Pain Artist (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Intimidate checks made against helpless creatures.",
    )
    val pearlDiverHalfElf = TraitDef(
        id = "race_pearl_diver_half_elf",
        name = "Pearl Diver (Half-elf)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +2 trait bonus on Perception checks while underwater and can hold your breath for a number of rounds equal to three times your Constitution score before you risk drowning.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val perfectServant = TraitDef(
        id = "race_perfect_servant",
        name = "Perfect Servant (Halfling)",
        category = TraitCategory.RACE,
        description = "You gain a +3 trait bonus on Diplomacy checks made to influence anyone with at least one level of Aristocrat .",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val persuasiveElf = TraitDef(
        id = "race_persuasive_elf",
        name = "Persuasive (Elf)",
        category = TraitCategory.RACE,
        description = "Benefit(s) You gain a +1 trait bonus on Diplomacy checks. This bonus increases to +3 against creatures with the elf subtype. You speak precisely and persuasively, especially among your own kind . Benefit(s) You gain a +1 trait bonus on Diplomacy checks. This bonus increases to +3 against creatures of your race or subtype .",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val planarNegotiatorAasimar = TraitDef(
        id = "race_planar_negotiator_aasimar",
        name = "Planar Negotiator (Aasimar)",
        category = TraitCategory.RACE,
        description = "Whenever you cast lesser planar ally , planar ally , or greater planar ally , you receive a 10% discount on the monetary cost required by the summoned outsiders . This bonus has no effect on services the outsiders may demand in order to strike a bargain.",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val planetarSVisionsAasimarAngelkin = TraitDef(
        id = "race_planetar_s_visions_aasimar_angelkin",
        name = "Planetar’s Visions (Aasimar)",
        category = TraitCategory.RACE,
        description = "Whenever you succeed at a critical hit with a melee weapon against an evil outsider , you ignore an amount of the outsider’s damage reduction (if any) equal to the critical multiplier of your weapon (this cannot reduce a creature’s damage reduction to below 0).",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val poisonousUpbringingDrow = TraitDef(
        id = "race_poisonous_upbringing_drow",
        name = "Poisonous Upbringing (Drow)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Drow Benefit(s) You gain a +2 trait bonus on all saves to resist poison effects.",
        source = "Pathfinder Player Companion: Agents of Evil",
    )
    val practicedImpressionSuli = TraitDef(
        id = "race_practiced_impression_suli",
        name = "Practiced Impression (Suli)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +2 trait bonus on Diplomacy checks made against NPCs whom you have known for less than 1 hour.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val pragmaticPolytheistHuman = TraitDef(
        id = "race_pragmatic_polytheist_human",
        name = "Pragmatic Polytheist (Human)",
        category = TraitCategory.RACE,
        description = "Benefit(s) You gain a +1 trait bonus on Knowledge (religion) checks and can make Knowledge (religion) checks as if trained. Once per day, you can cast resistance on yourself as a spell-like ability cast at your highest caster level (CL 1st if you have no caster level ).",
        source = "Pathfinder Player Companion: People of the River",
    )
    val pranksterGnome = TraitDef(
        id = "race_prankster_gnome",
        name = "Prankster (Gnome)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on dirty trick combat maneuver checks. You also gain a +1 trait bonus to your CMD when an opponent attempts a dirty trick combat maneuver check against you. If you succeed at a dirty trick combat maneuver check against a flat-footed opponent, increase the duration of the condition caused by 1 round.",
        source = "Pathfinder Player Companion: Dirty Tactics Toolbox",
    )
    val prayerBreakerTieflingFaultspawn = TraitDef(
        id = "race_prayer_breaker_tiefling_faultspawn",
        name = "Prayer Breaker (Tiefling)",
        category = TraitCategory.RACE,
        description = "If a divine spellcaster makes a concentration check to avoid losing a spell because of an injury you caused, increase the DC of that check by +2.",
    )
    val precisionHearingWerebatOrWerebatKin = TraitDef(
        id = "race_precision_hearing_werebat_or_werebat_kin",
        name = "Precision Hearing (Werebat or Werebat-kin)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Werebat or Werebat-kin Benefit(s) Whenever you succeed at a Perception check to hear a creature you can’t see and your check exceeds the DC by 10 or more, you can pinpoint the exact square where the sound originated.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val prideOfTheDiamondEmpireHuman = TraitDef(
        id = "race_pride_of_the_diamond_empire_human",
        name = "Pride of the Diamond Empire (Human)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : If you succeed at a Will saving throw against a fear effect that would result in a lesser effect on a successful save (such as causing you to become shaken instead of panicked ), you are instead unaffected.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val pridefulTemperTiefling = TraitDef(
        id = "race_prideful_temper_tiefling",
        name = "Prideful Temper (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on attack rolls made against creatures that have insulted you until you actually succeed in dealing damage.",
    )
    val prolongMagicTiefling = TraitDef(
        id = "race_prolong_magic_tiefling",
        name = "Prolong Magic (Tiefling)",
        category = TraitCategory.RACE,
        description = "Whenever you use a spell-like ability gained through your tiefling heritage, it automatically acts as if affected by the Extend Spell metamagic feat .",
    )
    val proudTribesman = TraitDef(
        id = "race_proud_tribesman",
        name = "Proud Tribesman",
        category = TraitCategory.RACE,
        description = "You gain a +2 bonus on checks to Intimidate colonialists.",
    )
    val providentialPassenger = TraitDef(
        id = "race_providential_passenger",
        name = "Providential Passenger (Halfling)",
        category = TraitCategory.RACE,
        description = "Improve the starting attitude that ship captains, caravan leaders, and those with similar sorts of responsibilities have toward you by one step.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val purpleScalesKobold = TraitDef(
        id = "race_purple_scales_kobold",
        name = "Purple Scales (Kobold)",
        category = TraitCategory.RACE,
        description = "In addition to speaking Draconic, you begin play with the ability to speak one of the following: Aklo, Dwarven, Goblin, or Undercommon.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val pustular = TraitDef(
        id = "race_pustular",
        name = "Pustular (Goblin)",
        category = TraitCategory.RACE,
        description = "Whenever you’re subjected to an effect that causes the sickened condition, you may make two saving throws to avoid the effect (if a saving throw is allowed), taking the better of the two results as your actual saving throw.",
        source = "Pathfinder Player Companion: Goblins of Golarion",
    )
    val pyromancerAasimarEmberkin = TraitDef(
        id = "race_pyromancer_aasimar_emberkin",
        name = "Pyromancer (Aasimar)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on damage rolls for any spell you cast with the fire descriptor . Spells that do not deal damage do not benefit from this trait.",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val rapscallionGnome = TraitDef(
        id = "race_rapscallion_gnome",
        name = "Rapscallion (Gnome)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Escape Artist checks and a +1 trait bonus on initiative checks.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val ratSqueezeWereratKin = TraitDef(
        id = "race_rat_squeeze_wererat_kin",
        name = "Rat Squeeze (Wererat-kin)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Wererat-kin Benefit(s) Whenever you use your skinwalker ability to change shape into your bestial form, you can squeeze through narrow spaces at least half as wide as your normal space without slowing your movement; each move into or through a narrow space counts as 1 square, though you still take all the normal penalties associated with squeezing.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val relicHunterHuman = TraitDef(
        id = "race_relic_hunter_human",
        name = "Relic Hunter (Human)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on Appraise and Knowledge (history) checks made to examine ruined buildings more than 1,000 years old as well as any ruined objects found in them. If such an item is magical, you gain a +1 trait bonus on Spellcraft checks to identify its properties and Use Magical Device checks to activate it.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val repelSinTieflingMotherless = TraitDef(
        id = "race_repel_sin_tiefling_motherless",
        name = "Repel Sin (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on saving throws made against spells and effects with the [evil] descriptor.",
    )
    val repulsiveTieflingFoulspawn = TraitDef(
        id = "race_repulsive_tiefling_foulspawn",
        name = "Repulsive (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on combat maneuver checks made to overrun and reposition opponents.",
    )
    val revivingRestWerebearKin = TraitDef(
        id = "race_reviving_rest_werebear_kin",
        name = "Reviving Rest (Werebear-kin)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Werebear-kin Benefit(s) Whenever you undergo complete bed rest for 24 hours, you recover an amount of hit points equal to three times your character level.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val rudeSongs = TraitDef(
        id = "race_rude_songs",
        name = "Rude Songs (Goblin)",
        category = TraitCategory.RACE,
        description = "Providing an opponent can hear and understand you, you gain a +2 trait bonus on all Perform (song) checks. Perform is always a class skill for you.",
        source = "Pathfinder Player Companion: Goblins of Golarion",
    )
    val ruthless = TraitDef(
        id = "race_ruthless",
        name = "Ruthless (Dwarf)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on attack rolls to confirm critical hits.",
    )
    val sandyAmbushOread = TraitDef(
        id = "race_sandy_ambush_oread",
        name = "Sandy Ambush (Oread)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : When prone in desert terrain, you gain a +2 trait bonus on Stealth checks and take only a –2 penalty on attack rolls (rather than –4) when attacking from prone .",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val scamperRaceRatfolk = TraitDef(
        id = "race_scamper_race_ratfolk",
        name = "Scamper (Race, Ratfolk)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : During the first round of combat in which you can act, you ignore difficult terrain and gain an additional 5 feet of movement. This benefit does not apply when you are carrying a medium or heavier load.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val scholarOfRuinsHuman = TraitDef(
        id = "race_scholar_of_ruins_human",
        name = "Scholar of Ruins (Human)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Knowledge (geography) and Knowledge (dungeoneering) checks. One of these skills (your choice) is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val scrapper = TraitDef(
        id = "race_scrapper",
        name = "Scrapper (Half-Orc)",
        category = TraitCategory.RACE,
        description = "You receive a +1 trait bonus on all Intimidate checks made to demoralize opponents and a +1 trait bonus on all Perception checks to avoid being surprised.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val scrounger = TraitDef(
        id = "race_scrounger",
        name = "Scrounger (Halfling)",
        category = TraitCategory.RACE,
        description = "You can buy objects with the broken condition at half price (instead of the normal three-quarters price). The value of the unbroken version of these objects cannot exceed four times your character level. The price you pay for this object can never exceed more than twice your character level in gp (for example, at 5th level you can spend up to 10 gp on a broken object, meaning you can buy any object that, if not broken , has a value of 20 gp or less).",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val seekerOfBrightness = TraitDef(
        id = "race_seeker_of_brightness",
        name = "Seeker of Brightness (Elf)",
        category = TraitCategory.RACE,
        description = "Choose a Knowledge skill; you gain a +1 trait bonus on Knowledge checks of that type and on Perception checks.",
    )
    val selectiveHealthAasimar = TraitDef(
        id = "race_selective_health_aasimar",
        name = "Selective Health (Aasimar)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Fortitude saves against diseases. However, whenever you must make a Fortitude saving throw against a disease inflicted by an undead creature or evil outsider (such as mummy rot or a vrock ‘s spores), you do not gain this bonus, and instead take a –2 penalty on your Fortitude save.",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val sensualGracesDhampirSvetocher = TraitDef(
        id = "race_sensual_graces_dhampir_svetocher",
        name = "Sensual Graces (Dhampir)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Bluff checks made against humanoids who would be attracted to you.",
        source = "Pathfinder Player Companion: Blood of the Night",
    )
    val shadowStabberTiefling = TraitDef(
        id = "race_shadow_stabber_tiefling",
        name = "Shadow Stabber (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on melee weapon damage rolls made against foes that cannot see you.",
    )
    val shadowStalkerFetchling = TraitDef(
        id = "race_shadow_stalker_fetchling",
        name = "Shadow Stalker (Fetchling)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Fetchling Benefit(s) Increase the miss chance gained from your shadow blending ability by 5%.",
        source = "Pathfinder Player Companion: Agents of Evil",
    )
    val sharedCurseWerewolfKin = TraitDef(
        id = "race_shared_curse_werewolf_kin",
        name = "Shared Curse (Werewolf-kin)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Werewolf-kin Benefit(s) Once per day as a standard action , you can share a portion of your accursed heritage with a willing ally by dealing 1 point of damage to that ally with a natural weapon . The ally gains a natural bite attack, as if from your skinwalker ability, for 2 rounds.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val sharkchildWeresharkKin = TraitDef(
        id = "race_sharkchild_wereshark_kin",
        name = "Sharkchild (Wereshark-kin)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Wereshark-kin Benefit(s) You gain a +1 trait bonus on Swim checks. As long as you have a swim speed (such as that granted by your bestial form), you can use the run action to move up to five times your swim speed while swimming straight down from or straight up toward the surface of the water.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val shieldBearer = TraitDef(
        id = "race_shield_bearer",
        name = "Shield Bearer",
        category = TraitCategory.RACE,
        description = "When performing a shield bash, you deal 1 additional point of damage. Also, once per day on your turn as a free action , you may provide one adjacent ally a +2 trait bonus to his Armor Class . This bonus lasts for 1 round, so long as you and the target remain adjacent to one another. You can only use this ability if you are using a shield. You retain your shield bonus to your armor class when using this ability.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val shiftTheBlameTieflingSpitespawn = TraitDef(
        id = "race_shift_the_blame_tiefling_spitespawn",
        name = "Shift the Blame (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Bluff and Diplomacy checks made to convince someone that another person is actually at fault for your actions.",
    )
    val shorelineSkirmisherWeresharkKin = TraitDef(
        id = "race_shoreline_skirmisher_wereshark_kin",
        name = "Shoreline Skirmisher (Wereshark-kin)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Wereshark-kin Benefit(s) You gain a +2 trait bonus on combat maneuver checks as long as you or your opponent is on sand or in water at least 6 inches deep.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val skaterSBalanceKoboldWhiteScaled = TraitDef(
        id = "race_skater_s_balance_kobold_white_scaled",
        name = "Skater’s Balance (Kobold, White-Scaled)",
        category = TraitCategory.RACE,
        description = "You don’t need to spend extra movement to enter a square of an ice sheet, and the DCs of your Acrobatics checks on ice sheets don’t increase by 5.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val skilledTelepathLashunta = TraitDef(
        id = "race_skilled_telepath_lashunta",
        name = "Skilled Telepath (Lashunta)",
        category = TraitCategory.RACE,
        description = "Benefit(s) The range of your limited telepathy racial ability increases by 5 feet.",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val slaveSmugglerHalfling = TraitDef(
        id = "race_slave_smuggler_halfling",
        name = "Slave Smuggler (Halfling)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : When hiding a Medium or smaller creature from an opponent actively searching you or your cargo, both you and the creature to be smuggled can attempt Stealth checks and select the higher of the two results for your smuggled ally to use while hiding.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val slaverOmbo = TraitDef(
        id = "race_slaver_ombo",
        name = "Slaver",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Intimidate checks to influence primitives, but you suffer a -2 penalty on Bluff or Diplomacy checks to influence them.",
    )
    val slipperyStepUndine = TraitDef(
        id = "race_slippery_step_undine",
        name = "Slippery Step (Undine)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You are always considered to have firm footing when fighting underwater, and you gain a +2 trait bonus on Acrobatics checks and Climb checks on wet surfaces or in wet terrain, including bogs, standing or running water, or a storm-tossed ship.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val slitheringStrideKoboldGreenScaled = TraitDef(
        id = "race_slithering_stride_kobold_green_scaled",
        name = "Slithering Stride (Kobold, Green-Scaled)",
        category = TraitCategory.RACE,
        description = "For 3 rounds per day, you can move through light or heavy undergrowth at full speed. This ability doesn’t work in terrain that has been magically manipulated to impede motion.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val smokeResistantKoboldRedScaled = TraitDef(
        id = "race_smoke_resistant_kobold_red_scaled",
        name = "Smoke Resistant (Kobold, Red-Scaled)",
        category = TraitCategory.RACE,
        description = "Your vision isn’t impaired by non-magical smoke, and you gain a +5 trait bonus on Fortitude saves to avoid coughing and choking because of smoke inhalation. This trait confers no benefits against magically created smoke, such as that produced by pyrotechnics .",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val snakeHaterAasimarPlumekith = TraitDef(
        id = "race_snake_hater_aasimar_plumekith",
        name = "Snake Hater (Aasimar)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Knowledge (dungeoneering) checks and Knowledge (dungeoneering) is always a class skill for you.",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val snapIgnitionIfrit = TraitDef(
        id = "race_snap_ignition_ifrit",
        name = "Snap Ignition (Ifrit)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : As a full-round action , you can produce a small flame at the end of your finger that ignites combustible materials as a tindertwig. Alternatively, you can maintain a flame equivalent to a candle by spending a standard action each round to concentrate on it.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val sneakySwimmerKoboldBlackScaled = TraitDef(
        id = "race_sneaky_swimmer_kobold_black_scaled",
        name = "Sneaky Swimmer (Kobold, Black-Scaled)",
        category = TraitCategory.RACE,
        description = "Increase the number of rounds you can hold your breath underwater by an amount equal to your Constitution score. You gain a +2 bonus on Stealth checks in swamps and in underwater environments.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val soulEaterTieflingGrimspawn = TraitDef(
        id = "race_soul_eater_tiefling_grimspawn",
        name = "Soul Eater (Tiefling)",
        category = TraitCategory.RACE,
        description = "Whenever you use a coup de grace action to kill a creature (either by damage or through a failed Fortitude save), you gain a number of temporary hit points equal to half your character level (minimum 1) for 1 minute. These temporary hit points do not stack with multiple coups de grace.",
    )
    val speechOfTheWildsAasimarIdyllkin = TraitDef(
        id = "race_speech_of_the_wilds_aasimar_idyllkin",
        name = "Speech of the Wilds (Aasimar)",
        category = TraitCategory.RACE,
        description = "You can speak one extra language.",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val spellcastersAnathemaRaceDwarf = TraitDef(
        id = "race_spellcasters_anathema_race_dwarf",
        name = "Spellcaster’s Anathema (Race, Dwarf)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on attack rolls against arcane spellcasters.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val sphinxfriendHuman = TraitDef(
        id = "race_sphinxfriend_human",
        name = "Sphinxfriend (Human)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : As a result of your experiences, you gain a +1 trait bonus on Diplomacy checks, Linguistics skill checks made to decipher writing in an unfamiliar language, and Sense Motive checks made to discern secret messages.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val spideryClimberKasatha = TraitDef(
        id = "race_spidery_climber_kasatha",
        name = "Spidery Climber (Kasatha)",
        category = TraitCategory.RACE,
        description = "Benefit(s) You gain a +1 trait bonus on Climb checks. In addition, as long as you have two hands free, the DC to catch yourself on a wall while falling is equal to the wall’s DC + 10, and the DC to catch yourself on a slope is equal to the slope’s DC + 5.",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val spiritsInTheStoneHuman = TraitDef(
        id = "race_spirits_in_the_stone_human",
        name = "Spirits in the Stone (Human)",
        category = TraitCategory.RACE,
        description = "Whenever you’re in ruins, you gain a +2 trait bonus on Initiative checks and a +1 trait bonus on saving throws against traps and natural hazards.",
    )
    val stargazer = TraitDef(
        id = "race_stargazer",
        name = "Stargazer",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Knowledge (geography) and Survival checks.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val statuesqueOread = TraitDef(
        id = "race_statuesque_oread",
        name = "Statuesque (Oread)",
        category = TraitCategory.RACE,
        description = "Benefit(s) Disguise becomes a class skill for you, and you gain a +2 trait bonus on Disguise checks to disguise yourself as a statue made of a specific type of stone, such as marble, sandstone, or alabaster. Furthermore, you take none of the penalties normally associated with disguising yourself as a different type of creature. You must choose the type of stone you resemble when you take this trait; once chosen, it cannot be changed.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val stoicDignityOread = TraitDef(
        id = "race_stoic_dignity_oread",
        name = "Stoic Dignity (Oread)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : As long as you are conscious, you and all allies within 10 feet gain a +1 bonus on saving throws against mind-affecting effects you are not already suffering from. This is a trait bonus for you and a morale bonus for your allies.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val strengthOfBodyWereboarKin = TraitDef(
        id = "race_strength_of_body_wereboar_kin",
        name = "Strength of Body (Wereboar-kin)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Wereboar-kin Benefit(s) Once per day, you can use your Strength modifier in place of your Constitution modifier on a single Fortitude saving throw. You must announce that you are using this ability before you roll the saving throw.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val successfulShirkerHalfling = TraitDef(
        id = "race_successful_shirker_halfling",
        name = "Successful Shirker (Halfling)",
        category = TraitCategory.RACE,
        description = "Join Our Discord!",
        source = "Pathfinder Chronicles – Cheliax: Empire of Devils",
    )
    val suicidalTiefling = TraitDef(
        id = "race_suicidal_tiefling",
        name = "Suicidal (Tiefling)",
        category = TraitCategory.RACE,
        description = "Once per day, as an immediate action , you can make yourself the target of any attack originally directed against a creature occupying an adjacent square.",
    )
    val superiorClutchTieflingHungerseed = TraitDef(
        id = "race_superior_clutch_tiefling_hungerseed",
        name = "Superior Clutch (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on damage rolls when using weapons intended for creatures of a larger size.",
    )
    val superstitious = TraitDef(
        id = "race_superstitious",
        name = "Superstitious",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on saving throws against arcane spells.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val survivalistHuman = TraitDef(
        id = "race_survivalist_human",
        name = "Survivalist (Human)",
        category = TraitCategory.RACE,
        description = "Benefit(s) You gain a +1 trait bonus on saving throws against natural environmental hazards.",
        source = "Pathfinder Player Companion: Heroes of the Wild",
    )
    val tactileTelekinesisLashunta = TraitDef(
        id = "race_tactile_telekinesis_lashunta",
        name = "Tactile Telekinesis (Lashunta)",
        category = TraitCategory.RACE,
        description = "Benefit(s) Once per day as a swift action , you can add a trait bonus equal to your Intelligence modifier on Strength checks and Strength -based skill checks you attempt before the beginning of your next turn.",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val varisianTattooVarisia = TraitDef(
        id = "race_varisian_tattoo_varisia",
        name = "Tattooed Mystic (Human)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Human Benefit(s) You gain a +1 trait bonus on saving throws against charm and compulsion effects. Additionally, you are proficient with bladed scarves and starknives.",
    )
    val tempterSTongueTiefling = TraitDef(
        id = "race_tempter_s_tongue_tiefling",
        name = "Tempter’s Tongue (Tiefling)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on Diplomacy checks and on opposed Charisma checks to influence creatures you have charmed (such as with charm person ).",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val terrifyingLungeWerecrocodileKin = TraitDef(
        id = "race_terrifying_lunge_werecrocodile_kin",
        name = "Terrifying Lunge (Werecrocodile-kin)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Werecrocodile-kin Benefit(s) Once per day, when you hit a flat-footed foe with a melee attack, you can make an Intimidate check to demoralize that foe as a swift action . Intimidate becomes a class skill for you.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val thoroughbredHuman = TraitDef(
        id = "race_thoroughbred_human",
        name = "Thoroughbred (Human)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : If you gain a horse as an animal companion or mount as one of your class abilities, its base speed increases by 5 feet and it gains a bonus trick that does not count against the normal limit of tricks known by the animal .",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val thrallSpotterDhampirAncientBorn = TraitDef(
        id = "race_thrall_spotter_dhampir_ancient_born",
        name = "Thrall Spotter (Dhampir)",
        category = TraitCategory.RACE,
        description = "You gain a +5 trait bonus on Sense Motive checks made to determine whether a creature is acting under the effects of a charm or compulsion .",
        source = "Pathfinder Player Companion: Blood of the Night",
    )
    val thunderbornSylph = TraitDef(
        id = "race_thunderborn_sylph",
        name = "Thunderborn (Sylph)",
        category = TraitCategory.RACE,
        description = "Benefit(s) Once per day when you cast a spell that deals electricity damage, you can choose to make half of the damage electricity damage and the other half sonic damage.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val tigerSClawWeretigerOrWeretigerKin = TraitDef(
        id = "race_tiger_s_claw_weretiger_or_weretiger_kin",
        name = "Tiger’s Claw (Weretiger or Weretiger-kin)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Weretiger or Weretiger-kin Benefit(s) Whenever you use the charge action, you gain a +1 trait bonus on your weapon damage roll.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val tongueOfManyTowns = TraitDef(
        id = "race_tongue_of_many_towns",
        name = "Tongue of Many Towns",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on two of the following skills: Diplomacy , Knowledge (local), and Linguistics .",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val toughSkinTieflingBeastbrood = TraitDef(
        id = "race_tough_skin_tiefling_beastbrood",
        name = "Tough Skin (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus to AC when opponents attempt to confirm critical hits with either bludgeoning or slashing weapons.",
    )
    val toxophiliteAasimarPlumekith = TraitDef(
        id = "race_toxophilite_aasimar_plumekith",
        name = "Toxophilite (Aasimar)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on attack rolls made to confirm critical hits with bows.",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val tradeTalkRacialTraitHalfElfRaisedByHumans = TraitDef(
        id = "race_trade_talk_racial_trait_half_elf_raised_by_humans",
        name = "Trade Talk (Half-elf raised by Humans)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on checks with the chosen skill, and a +1 trait bonus on Bluff and Sense Motive checks when dealing with people in the context of that craft or profession.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val trailblazer = TraitDef(
        id = "race_trailblazer",
        name = "Trailblazer",
        category = TraitCategory.RACE,
        description = "While traversing any wilderness, you gain a +1 trait bonus on Survival checks, and gain a +1 trait bonus on Fortitude saving throws against diseases.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val transitionalTriaxian = TraitDef(
        id = "race_transitional_triaxian",
        name = "Transitional (Triaxian)",
        category = TraitCategory.RACE,
        description = "Benefit(s) Once per day when you attempt a Survival check to predict the weather, you can add a trait bonus equal to 3 + 1/2 your character level. In addition, you gain a +1 trait bonus on Fortitude saves against the effects of cold and hot weather.",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val traumaticShiftSkinwalker = TraitDef(
        id = "race_traumatic_shift_skinwalker",
        name = "Traumatic Shift (Skinwalker)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Skinwalker Benefit(s) You gain a +1 trait bonus on Bluff checks, and Bluff becomes a class skill for you.",
        source = "Pathfinder Player Companion: Blood of the Moon",
    )
    val triaxianDragonslayerTriaxian = TraitDef(
        id = "race_triaxian_dragonslayer_triaxian",
        name = "Triaxian Dragonslayer (Triaxian)",
        category = TraitCategory.RACE,
        description = "Benefit(s) You receive a +2 trait bonus on saving throws against the spells and spell-like abilities of dragons and a +1 trait bonus on caster level checks to overcome dragons’ spell resistance .",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val triflerVarisianWanderersVarisianHuman = TraitDef(
        id = "race_trifler_varisian_wanderers_varisian_human",
        name = "Trifler",
        category = TraitCategory.RACE,
        description = "You may cast prestidigitation three times per day as a spell-like ability. This spell-like ability is cast at your highest caster level; if you have no caster level, it functions at CL 1st.",
    )
    val tropicalBotanistElf = TraitDef(
        id = "race_tropical_botanist_elf",
        name = "Tropical Botanist (Elf)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on Knowledge (nature) checks to locate or identify plants and on saving throws against the extraordinary abilities of plants.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val tunnelFighter = TraitDef(
        id = "race_tunnel_fighter",
        name = "Tunnel Fighter (Dwarf)",
        category = TraitCategory.RACE,
        description = "While underground, you receive a +2 trait bonus on initiative checks and a +1 trait bonus on weapon damage rolls for critical hits (this damage is multiplied on a critical hit ).",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val tusked = TraitDef(
        id = "race_tusked",
        name = "Tusked",
        category = TraitCategory.RACE,
        description = "Requirement(s) Half-Orc , Orc Benefit(s) Huge, sharp tusks bulge from your mouth, and you receive a bite attack (1d4 damage for Medium characters). If used as part of a full attack action, the bite attack is made at your full base attack bonus –5.",
        source = "Pathfinder Companion: Orcs of Golarion",
    )
    val twilightZealTiefling = TraitDef(
        id = "race_twilight_zeal_tiefling",
        name = "Twilight Zeal (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Will saving throws when in dim light or darkness.",
    )
    val uglySwine = TraitDef(
        id = "race_ugly_swine",
        name = "Ugly Swine (Goblin)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Disguise checks, and Disguise is a class skill for you.",
        source = "Pathfinder Player Companion: Goblins of Golarion",
    )
    val undeadSlayerDhampir = TraitDef(
        id = "race_undead_slayer_dhampir",
        name = "Undead Slayer (Dhampir)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +1 trait bonus on attack and damage rolls against undead creatures.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val underlingTiefling = TraitDef(
        id = "race_underling_tiefling",
        name = "Underling (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Bluff and Diplomacy checks made to either join or imply that you already belong to an evil organization.",
    )
    val undineLoyaltyUndine = TraitDef(
        id = "race_undine_loyalty_undine",
        name = "Undine Loyalty (Undine)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : Choose one teamwork feat that requires an ally with the same feat to be adjacent to you. You may benefit from that teamwork feat as long as you have an ally within 10 feet of you (though your ally does not benefit from the teamwork feat unless it also has this trait or a similar ability).",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val unearthSecretsTieflingHellspawn = TraitDef(
        id = "race_unearth_secrets_tiefling_hellspawn",
        name = "Unearth Secrets (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on Sense Motive checks when trying to get a hunch that might reveal a target’s hidden vice, dark impulse, or any other craving it would not want publicly revealed.",
    )
    val unflappableArroganceIfrit = TraitDef(
        id = "race_unflappable_arrogance_ifrit",
        name = "Unflappable Arrogance (Ifrit)",
        category = TraitCategory.RACE,
        description = "Benefit(s) The DC to demoralize you with the Intimidate skill increases by 5. If an opponent’s Intimidate check would be high enough to cause you to become demoralized for more than 1 round, you are instead demoralized for only 1 round.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val unidentifiableAppealDhampirAjibachana = TraitDef(
        id = "race_unidentifiable_appeal_dhampir_ajibachana",
        name = "Unidentifiable Appeal (Dhampir)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Disguise checks and a +1 trait bonus on Diplomacy checks made to influence those who would be attracted to you.",
        source = "Pathfinder Player Companion: Blood of the Night",
    )
    val verminWranglerGnome = TraitDef(
        id = "race_vermin_wrangler_gnome",
        name = "Vermin Wrangler (Gnome)",
        category = TraitCategory.RACE,
        description = "Benefit(s) : You gain a +2 trait bonus on Knowledge (dungeoneering) checks to identify vermin and on saving throws against vermin’s extraordinary abilities .",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val vileKissTieflingMotherless = TraitDef(
        id = "race_vile_kiss_tiefling_motherless",
        name = "Vile Kiss (Tiefling)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on combat maneuver checks to perform a dirty trick combat maneuver for the purpose of making your opponent sickened .",
    )
    val voiceOfVelvet = TraitDef(
        id = "race_voice_of_velvet",
        name = "Voice of Velvet",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Diplomacy and Perform (oratory) checks.",
        source = "Pathfinder Player Companion: Humans of Golarion",
    )
    val warriorOfOld = TraitDef(
        id = "race_warrior_of_old",
        name = "Warrior of Old (Elf)",
        category = TraitCategory.RACE,
        description = "You gain a +2 trait bonus on initiative checks.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val warsmith = TraitDef(
        id = "race_warsmith",
        name = "Warsmith (Dwarf)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus to damage rolls against creatures and objects made primarily of clay, crystal, earth, metal, or stone. Knowledge (engineering) is a class skill for you.",
    )
    val waryAasimar = TraitDef(
        id = "race_wary_aasimar",
        name = "Wary (Aasimar)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Disguise and Sense Motive checks.",
        source = "Pathfinder Player Companion: Blood of Angels",
    )
    val wastelandHunterHuman = TraitDef(
        id = "race_wasteland_hunter_human",
        name = "Wasteland Hunter (Human)",
        category = TraitCategory.RACE,
        description = "Benefit(s) Whenever you throw a club , shortspear , spear , or javelin , reduce the penalty for throwing the weapon beyond its initial range increment by 2 (to a minimum penalty of 0).",
        source = "Pathfinder Player Companion: People of the River",
    )
    val weatheredFetchling = TraitDef(
        id = "race_weathered_fetchling",
        name = "Weathered (Fetchling)",
        category = TraitCategory.RACE,
        description = "Prerequisite: Fetchling Benefit(s) Because of your natural resistances, you gain a +2 trait bonus on saves to resist cold or electricity effects and hazards.",
        source = "Pathfinder Player Companion: Agents of Evil",
    )
    val wellInformedHalfling = TraitDef(
        id = "race_well_informed_halfling",
        name = "Well-Informed (Halfling)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Diplomacy checks to gather information and Knowledge (local) checks. One of these skills (your choice) is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val whiteoutUndine = TraitDef(
        id = "race_whiteout_undine",
        name = "Whiteout (Undine)",
        category = TraitCategory.RACE,
        description = "Benefit(s) In areas of non-magical fog, rain, snow, or similar conditions (such as the spray of a waterfall), you gain the effects of concealment , but with a miss chance of 10%. If the precipitation would already grant you concealment , the miss chances stack.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val wildDomesticatorHalfElf = TraitDef(
        id = "race_wild_domesticator_half_elf",
        name = "Wild Domesticator (Half-elf)",
        category = TraitCategory.RACE,
        description = "Benefit(s) Handle Animal is always a class skill for you.",
        source = "Pathfinder Player Companion: Heroes of the Wild",
    )
    val wildFerocityHalfOrc = TraitDef(
        id = "race_wild_ferocity_half_orc",
        name = "Wild Ferocity (Half-orc)",
        category = TraitCategory.RACE,
        description = "Benefit(s) While in this terrain type, taking a standard action while disabled does not cause you to take the normal 1 point of damage. You can use this trait when acting as if disabled despite having a negative hit point total as a result of orc ferocity or the Diehard feat.",
        source = "Pathfinder Player Companion: Heroes of the Wild",
    )
    val wildShadowHalfling = TraitDef(
        id = "race_wild_shadow_halfling",
        name = "Wild Shadow (Halfling)",
        category = TraitCategory.RACE,
        description = "Benefit(s) You can attempt Stealth checks in this terrain in normal light without having cover or being invisible . You still can’t attempt Stealth checks in areas of bright light without invisibility or cover .",
        source = "Pathfinder Player Companion: Heroes of the Wild",
    )
    val wildStrideElf = TraitDef(
        id = "race_wild_stride_elf",
        name = "Wild Stride (Elf)",
        category = TraitCategory.RACE,
        description = "Benefit(s) You can move through naturally occurring difficult terrain without any penalty while within your favored terrain . Terrain created or modified by magic or traps affects you normally.",
        source = "Pathfinder Player Companion: Heroes of the Wild",
    )
    val windCarriedVoicesSylph = TraitDef(
        id = "race_wind_carried_voices_sylph",
        name = "Wind-Carried Voices (Sylph)",
        category = TraitCategory.RACE,
        description = "Benefit(s) You gain a +1 trait bonus on Sense Motive checks to tell when someone is lying to you. Additionally, at will, as long as you are outdoors or in an area where there is noticeable air movement, you can whisper to any creature from up to 30 feet away. You can only designate one person in sight to hear your voice, and nearby creatures can hear these messages with a successful DC 20 Perception check. This is an extraordinary ability that otherwise functions as message .",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val worldTravelerHuman = TraitDef(
        id = "race_world_traveler_human",
        name = "World Traveler (Human)",
        category = TraitCategory.RACE,
        description = "Select one of the following skills: Diplomacy , Knowledge (local), or Sense Motive . You gain a +1 trait bonus on checks with that skill, and it is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val youthfulMischief = TraitDef(
        id = "race_youthful_mischief",
        name = "Youthful Mischief (Elf)",
        category = TraitCategory.RACE,
        description = "You gain a +1 trait bonus on Reflex saves.",
    )
    val zestForBattle = TraitDef(
        id = "race_zest_for_battle",
        name = "Zest for Battle (Dwarf)",
        category = TraitCategory.RACE,
        description = "Whenever you have a morale bonus to weapon attack rolls, you also receive a +1 trait bonus on weapon damage rolls.",
    )

    val all: List<TraitDef> = listOf(
        adaptableFlattererFetchling, adriftAasimar, adroitKasatha, advantageousDistraction, adventurousExplorerSongO, aerialObserverSylph,
        alchemicalBreathKoboldGreenScaled, almostHuman, amongHumansKitsune, animalFriendGnome, animalisticAffliction, anticipateEvilTiefling,
        arcaneDabblerElfRacialTrait, arcaneProdigyDrow, arcaneStudent, armsMasterTieflingFaultspawn, artisticDilettante, aspiringBardHuman,
        assimilatedNative, auspiciousTattoo, balloonHeaded, baubleFascinationRatfolk, beastBullyTiefling, bentBodyTieflingBeastbrood,
        bigBonedTieflingHungerseed, bigEars, bitterHeartChangeling, bladeBravado, blessingOfDarknessTiefling, bloodAlgorithmAndroid,
        bloodStalkerTieflingHellspawn, bloodOfDragons, boarResilienceWereboarKin, bogScampKoboldBlackScaled, bornDamnedTiefling, bornInTheLightDhampir,
        bornToTheWaterIjo, bouncy, bralaniSStepAasimarMusetouched, bredForWar, brewmaster, bruteHalfOrc,
        buriedAnxietyTieflingSpitespawn, burnishedSkinAasimarEmberkin, businessVenturerRatfolk, brastlewarkBusinessmanGnome, canopyProwlerCatfolk, caravanDroverHalfOrc,
        carefullyHiddenHuman, carnationScalesKobold, celestialCommunityRacialAasimar, celestialTrackerAasimarAngelkin, cellularMatch, cellularMatchAndroid,
        centaurVengeanceCentaur, chainMasterTieflingShackleborn, traitRaceChildOfZolurket, clearheaded, clergyMemberAasimar, coldFortitudeKoboldWhiteScaled,
        colonialEntitlement, colonialSympathizer, colorThief, creativeManipulatorChangeling, creativeRealityRacialGanzi, crocodileSwimWerecrocodileKin,
        cruelRagerHalfOrc, curseInTheBloodSkinwalker, darkMagicAffinityTiefling, deadlyRushTieflingPitborn, deathkeeperDwarf, deathtouched,
        deathSDeputyTieflingGrimspawn, deepMarker, destinedPioneerHuman, dilettanteArtistElf, divineTheMysteryHuman, dogSniffHate,
        dowsingSuli, draconicEchoKoboldBlueScaled, draconicLineageRace, dualbornSuli, durableChangeWerebearOrWerebearKin, earthsenseOread,
        elaborateTrapperKoboldBlueScaled, elvenReflexesHalfElf, elvenSerenityRacialTraitHalfElfRaisedByElves, enduringHeritageTiefling, enlightenedWarriorAasimarIdyllkin, ethicalLeaderAasimar,
        everHome, everWaryTiefling, expertDistractorIfrit, eyesOfTheSunHuman, failedApprenticeHalfElf, faithHealerAasimar,
        familyConnectionsTiefling, fanaticHuman, felineInstinctWeretigerOrWeretigerKin, fiendBlood, fiendishSniperTiefling, fieryGlareIfrit,
        fightWithTheFlockWerebatOrWerebatKin, finalEmbraceDhampir, finishTheFightRacialTraitHalfOrcRaisedByOrcs, fireTonguedKoboldRedScaled, firebugKoboldRedScaled, flairForDestructionTieflingPitborn,
        followingBreezeSylph, forestSensesGnome, traitRaceElfForlorn, foulBelch, freedSlaveBellflowerNetworkHalfling, freedomFighterHalfling,
        friendlessTiefling, frostSpitterKoboldWhiteScaled, traitRaceHumanGenieBlood, glibBarristerChelaxian, goblinFoolhardiness, godScornTieflingFoulspawn,
        goldenScalesKobold, goldsniffer, goodInfluenceAasimarLawbringers, grounded, halfForgottenSecretsDhampirAjibachanas, harrowBorn,
        harrowChosen, heatFortitudeKoboldRedScaled, helpful, historianHuman, horseLordKeleshite, iceWalkerKellid,
        icyMementosKoboldWhiteScaled, illusionObsessionGnome, inciterTiefling, industriousGnome, infernalInfluenceHuman, inheritor,
        inheritorGillman, innocentAasimar, inquisitiveBantererCatfolk, instantFriendshipSuli, inuredToDiseaseWereratKin, ironControlRacialTraitHalfOrcRaisedByHumans,
        keeperOfTheAncestralScrollsTian, koboldFaithKobold, koboldHerbalistKoboldGreenScaled, lanternSpiritAasimarLawbringers, lastingFerociousnessHalfOrc, latentPsionHuman,
        traitRaceHalfOrcLegacyOfSand, lettered, lightningBlessedKoboldBlueScaled, lillendSHarpAasimarMusetouched, linguisticGeniusDhampirRuShi, liquidTonguedKoboldBlueScaled,
        lycanthropicBloodlustWerewolfKin, magicInTheBloodChangeling, malignInstrumentTiefling, maridSFuryUndine, markedByNaturesMagic, marketRatKeleshite,
        martyrSBloodAasimar, masterOfTheSuddenStrikeTian, masterfulDemeanorHuman, masteryOfFormSkinwalker, militantMerchantDwarf, mindTrapperDhampirSvetocher,
        motherlessTiefling, naniteRevivalAndroid, neutralizingGutRaceTiefling, nineTailedScionKitsune, nomadicBasO, numerologicalGiftDhampirRuShi,
        oldBeforeYourTimeDhampirAncientBorn, oozeDefenseKoboldBlackScaled, openHandAndMind, operaticChelaxian, outcast, painArtistTieflingShackleborn,
        pearlDiverHalfElf, perfectServant, persuasiveElf, planarNegotiatorAasimar, planetarSVisionsAasimarAngelkin, poisonousUpbringingDrow,
        practicedImpressionSuli, pragmaticPolytheistHuman, pranksterGnome, prayerBreakerTieflingFaultspawn, precisionHearingWerebatOrWerebatKin, prideOfTheDiamondEmpireHuman,
        pridefulTemperTiefling, prolongMagicTiefling, proudTribesman, providentialPassenger, purpleScalesKobold, pustular,
        pyromancerAasimarEmberkin, rapscallionGnome, ratSqueezeWereratKin, relicHunterHuman, repelSinTieflingMotherless, repulsiveTieflingFoulspawn,
        revivingRestWerebearKin, rudeSongs, ruthless, sandyAmbushOread, scamperRaceRatfolk, scholarOfRuinsHuman,
        scrapper, scrounger, seekerOfBrightness, selectiveHealthAasimar, sensualGracesDhampirSvetocher, shadowStabberTiefling,
        shadowStalkerFetchling, sharedCurseWerewolfKin, sharkchildWeresharkKin, shieldBearer, shiftTheBlameTieflingSpitespawn, shorelineSkirmisherWeresharkKin,
        skaterSBalanceKoboldWhiteScaled, skilledTelepathLashunta, slaveSmugglerHalfling, slaverOmbo, slipperyStepUndine, slitheringStrideKoboldGreenScaled,
        smokeResistantKoboldRedScaled, snakeHaterAasimarPlumekith, snapIgnitionIfrit, sneakySwimmerKoboldBlackScaled, soulEaterTieflingGrimspawn, speechOfTheWildsAasimarIdyllkin,
        spellcastersAnathemaRaceDwarf, sphinxfriendHuman, spideryClimberKasatha, spiritsInTheStoneHuman, stargazer, statuesqueOread,
        stoicDignityOread, strengthOfBodyWereboarKin, successfulShirkerHalfling, suicidalTiefling, superiorClutchTieflingHungerseed, superstitious,
        survivalistHuman, tactileTelekinesisLashunta, varisianTattooVarisia, tempterSTongueTiefling, terrifyingLungeWerecrocodileKin, thoroughbredHuman,
        thrallSpotterDhampirAncientBorn, thunderbornSylph, tigerSClawWeretigerOrWeretigerKin, tongueOfManyTowns, toughSkinTieflingBeastbrood, toxophiliteAasimarPlumekith,
        tradeTalkRacialTraitHalfElfRaisedByHumans, trailblazer, transitionalTriaxian, traumaticShiftSkinwalker, triaxianDragonslayerTriaxian, triflerVarisianWanderersVarisianHuman,
        tropicalBotanistElf, tunnelFighter, tusked, twilightZealTiefling, uglySwine, undeadSlayerDhampir,
        underlingTiefling, undineLoyaltyUndine, unearthSecretsTieflingHellspawn, unflappableArroganceIfrit, unidentifiableAppealDhampirAjibachana, verminWranglerGnome,
        vileKissTieflingMotherless, voiceOfVelvet, warriorOfOld, warsmith, waryAasimar, wastelandHunterHuman,
        weatheredFetchling, wellInformedHalfling, whiteoutUndine, wildDomesticatorHalfElf, wildFerocityHalfOrc, wildShadowHalfling,
        wildStrideElf, windCarriedVoicesSylph, worldTravelerHuman, youthfulMischief, zestForBattle,
    )
}

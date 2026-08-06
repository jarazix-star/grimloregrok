package com.grimlore.app.content

import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.TraitCategory
import com.grimlore.app.model.TraitDef

object CampaignTraits {
    val adaptiveMagic = TraitDef(
        id = "campaign_adaptive_magic",
        name = "Adaptive Magic",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Knowledge (arcana) and Use Magic Device checks, Use Magic Device is a class skill for you.",
    )
    val againstTheLeague = TraitDef(
        id = "campaign_against_the_league",
        name = "Against the League",
        category = TraitCategory.CAMPAIGN,
        description = "Benefit(s) Choose either weapons or spells. If you choose weapons, you gain a +2 trait bonus on all damage rolls made against targets you know are associated with the League. If you choose spells, increase the save DC of your spells by 1 when you target such a foe.",
    )
    val alabasterOutcast = TraitDef(
        id = "campaign_alabaster_outcast",
        name = "Alabaster Outcast",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Diplomacy and Intimidate checks made within the city.",
    )
    val ancientExplorer = TraitDef(
        id = "campaign_ancient_explorer",
        name = "Ancient Explorer",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Knowledge (history) and Knowledge (local) checks, and one of these skills is a class skill for you. In addition, you gain Cyclops or Polyglot as a bonus language.",
    )
    val barroomTalespinner = TraitDef(
        id = "campaign_barroom_talespinner",
        name = "Barroom Talespinner",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Diplomacy checks and one category of Perform checks, and one of these skills is a class skill for you. In addition, once per week you can make a DC 15 Knowledge (local) or Intelligence check to see if you know a popular legendary pirate tale, the telling of which grants you a +1 trait bonus on checks made to influence NPCs on the ship.",
    )
    val bastard = TraitDef(
        id = "campaign_bastard",
        name = "Bastard",
        category = TraitCategory.CAMPAIGN,
        description = "You take a –1 penalty on all Charisma -based skill checks made when dealing with members of nobility but gain a +1 trait bonus on Will saves as a result of your stubbornness and individuality. (The penalty aspect of this trait is removed if you ever manage to establish yourself as a true noble.)",
    )
    val bestFriend = TraitDef(
        id = "campaign_best_friend",
        name = "Best Friend",
        category = TraitCategory.CAMPAIGN,
        description = "Choose An NPC You and the chosen NPC are best friends. You gain a +1 trait bonus on all attack rolls against foes that threaten your friend as well as one of the following (depending on the NPC chosen, consult your GM for specifics):",
    )
    val blackSheep = TraitDef(
        id = "campaign_black_sheep",
        name = "Black Sheep",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Knowledge (local) checks, and Knowledge (local) is a class skill for you. In addition, you can choose any one notorious citizen from below as an ally; depending on the person you pick, you’ll get different benefits. You start the game with 400 gp worth of poison , and the apothecarist will continue to sell you poison as long as you don’t spread the word. Choose one of the following skills: Bluff , Sleight of Hand , or Stealth . Your work for him gives you a +1 trait bonus on that skill, and it is always a class skill for you.",
        source = "Advanced Player’s Guide",
    )
    val bloodOfPharaohs = TraitDef(
        id = "campaign_blood_of_pharaohs",
        name = "Blood of Pharaohs",
        category = TraitCategory.CAMPAIGN,
        description = "Benefit(s) : You gain a +1 trait bonus on Will saves. You also gain a +1 trait bonus on Knowledge (nobility) checks and that skill is always a class skill for you. In addition, you may choose an ancient language as one of your bonus languages.",
    )
    val boardedA = TraitDef(
        id = "campaign_boarded_a",
        name = "Boarded (A)",
        category = TraitCategory.CAMPAIGN,
        description = "You begin with a detailed map of a very large jungle (this grants +2 competence bonus on all Knowledge [geography] checks made regarding this region) and 200 gp worth of mundane equipment to aid your exploration of the jungle.",
    )
    val boardedB = TraitDef(
        id = "campaign_boarded_b",
        name = "Boarded (B)",
        category = TraitCategory.CAMPAIGN,
        description = "You gain Polyglot as a bonus language and receive a +1 trait bonus on all Knowledge (nature) checks regarding the jungle.",
    )
    val boardedC = TraitDef(
        id = "campaign_boarded_c",
        name = "Boarded (C)",
        category = TraitCategory.CAMPAIGN,
        description = "Your last home was a dangerous land of pirates and treachery, but also of fantastic opportunity. A life of weal and woe on the sea and amid the pirate controlled lands has toughened you to a variety of hardships.",
    )
    val boardedInVarisia = TraitDef(
        id = "campaign_boarded_in_varisia",
        name = "Boarded (D)",
        category = TraitCategory.CAMPAIGN,
        description = "Traveling from lands far to the north, you likely have little experience with the jungle, its denizens, or its strange forces. Just as the lands are wild and exotic to you, so are you to them.",
    )
    val boardedInMediogalti = TraitDef(
        id = "campaign_boarded_in_mediogalti",
        name = "Boarded (E)",
        category = TraitCategory.CAMPAIGN,
        description = "Your familiarity with subtle slayings and toxins grants you a +2 trait bonus on all saves against poison.",
    )
    val brigand = TraitDef(
        id = "campaign_brigand",
        name = "Brigand",
        category = TraitCategory.CAMPAIGN,
        description = "You begin with an extra 100 gp in ill-gotten gains. You also gain a +1 trait bonus on Bluff , Diplomacy , Intimidate , and Sense Motive checks when dealing with brigands, thieves, bandits, and their ilk.",
    )
    val buccaneerSBlood = TraitDef(
        id = "campaign_buccaneer_s_blood",
        name = "Buccaneer’s Blood",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Intimidate and Profession (sailor) checks. In addition, you gain a one-time +1 trait bonus to your Disrepute and Infamy scores.",
    )
    val caravanGuard = TraitDef(
        id = "campaign_caravan_guard",
        name = "Caravan Guard",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Survival checks, and Survival becomes a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "survival")),
    )
    val chanceEncounterCampaignMythicTrickster = TraitDef(
        id = "campaign_chance_encounter_campaign_mythic_trickster",
        name = "Chance Encounter (Campaign; Mythic [Trickster])",
        category = TraitCategory.CAMPAIGN,
        description = "Warning! Mythic traits are a bit more powerful than most traits—this is intentional, as these traits help to set up a character’s mythic background! Mythic traits are intended for use with Mythic characters. Once per day, if you fail an Acrobatics , Bluff , Disguise , Sleight of Hand , or Stealth check, you may immediately re-roll that check as a free action . You must take the second result, even if it is worse.",
    )
    val chanceSavior = TraitDef(
        id = "campaign_chance_savior",
        name = "Chance Savior",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +2 trait bonus on Initiative checks.",
    )
    val childOfInfamy = TraitDef(
        id = "campaign_child_of_infamy",
        name = "Child of Infamy",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Perform (act) skill checks, and the skill is always considered a class skill for you. Furthermore, you begin play with an additional 300 gp.",
    )
    val childOfTheCrusadesCampaignMythicMarshal = TraitDef(
        id = "campaign_child_of_the_crusades_campaign_mythic_marshal",
        name = "Child of the Crusades (Campaign; Mythic [Marshal])",
        category = TraitCategory.CAMPAIGN,
        description = "Warning! Mythic traits are a bit more powerful than most traits—this is intentional, as these traits help to set up a character’s mythic background! Mythic traits are intended for use with Mythic characters. Once per day when you fail a saving throw against an effect created by a demon that would possess or incapacitate you mentally, you may immediately reroll that saving throw as a free action . You must take the second result, even if it is worse.",
    )
    val childhoodCrush = TraitDef(
        id = "campaign_childhood_crush",
        name = "Childhood Crush",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on all attack rolls against foes that threaten your crush. Once per day, you may attempt to earn a kind word or a smile from the NPC whom you have a crush on by making a DC 15 Charisma check. If you’re successful, the elation and joy at the attention gives you a +1 trait bonus on all saving throws for the remainder of the day. If you’re ever lucky enough to win the NPC’s love, this +1 trait bonus on saving throws applies at all times, as long as your relationship remains active.",
    )
    val colonial = TraitDef(
        id = "campaign_colonial",
        name = "Colonial",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Knowledge (local) checks relating to settlements and politics and a +1 trait bonus on saving throws against disease.",
    )
    val conspiracyHunter = TraitDef(
        id = "campaign_conspiracy_hunter",
        name = "Conspiracy Hunter",
        category = TraitCategory.CAMPAIGN,
        description = "Choose one of the following skills: Bluff, Diplomacy, Knowledge (local), Perception, Sense Motive, or Stealth. You gain a +1 trait bonus on this skill and it is always considered a class skill for you.",
    )
    val devoteeOfTheOldGods = TraitDef(
        id = "campaign_devotee_of_the_old_gods",
        name = "Devotee of the Old Gods",
        category = TraitCategory.CAMPAIGN,
        description = "Benefit(s) : You gain a +1 trait bonus on Knowledge (history) and Knowledge (religion) checks, and one of those skills is always a class skill for you. In addition, your faith in the old gods grants you a +1 trait bonus on saving throws against divine magic.",
    )
    val diabolistRaised = TraitDef(
        id = "campaign_diabolist_raised",
        name = "Diabolist Raised",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 bonus on Bluff, Diplomacy, Intimidate, and Sense Motive checks made against nobility of a specific city or region, and a +1 bonus on all saving throws made against mind-affecting attacks from devils.",
    )
    val docksideBrawler = TraitDef(
        id = "campaign_dockside_brawler",
        name = "Dockside Brawler",
        category = TraitCategory.CAMPAIGN,
        description = "Fortunately, you were able to conceal your brass knuckles when you were press-ganged, and you begin the campaign with them, regardless of your starting circumstances. You gain a +1 trait bonus on damage rolls with brass knuckles and improvised weapons.",
    )
    val drugAddict = TraitDef(
        id = "campaign_drug_addict",
        name = "Drug Addict",
        category = TraitCategory.CAMPAIGN,
        description = "The addict is a friend or lover who might or might not have survived the overdose. Your research into the drug scene and local politics has given you a respectable education in street knowledge. You gain a +2 bonus on Knowledge (local) checks or Diplomacy checks to Gather Information (choose one when selecting this trait). Personal Addiction : You were the addict. You blame the crimelord for your brush with death and hate how his drugs are causing similar problems among other youths. Fortunately, your body recovers quickly from toxins, and you have a +1 bonus on Fortitude saving throws.",
    )
    val earningYourFreedom = TraitDef(
        id = "campaign_earning_your_freedom",
        name = "Earning Your Freedom",
        category = TraitCategory.CAMPAIGN,
        description = "Choose one of the three categories of saving throw (Fortitude, Reflex, or Will); you gain a +1 trait bonus on all saving throws of that type.",
    )
    val exchangeAgent = TraitDef(
        id = "campaign_exchange_agent",
        name = "Exchange Agent",
        category = TraitCategory.CAMPAIGN,
        description = "You gain one language as a bonus language.",
    )
    val exposedToAwfulnessCampaignMythicGuardian = TraitDef(
        id = "campaign_exposed_to_awfulness_campaign_mythic_guardian",
        name = "Exposed to Awfulness (Campaign; Mythic [Guardian])",
        category = TraitCategory.CAMPAIGN,
        description = "Warning! Mythic traits are a bit more powerful than most traits—this is intentional, as these traits help to set up a character’s mythic background! Mythic traits are intended for use with Mythic characters. Once per day when you fail a saving throw against an effect created by a demon that would kill or incapacitate you physically, you can immediately reroll that saving throw as a free action . You must take the second result, even if it is worse.",
    )
    val eyeForPlunder = TraitDef(
        id = "campaign_eye_for_plunder",
        name = "Eye for Plunder",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Appraise and Perception checks to find concealed or secret objects (including doors and traps). In addition, you begin the campaign with a selection mundane trade goods worth 50 gp that you were able to scrounge together during your first day on the ship.",
    )
    val favoredSonDaughter = TraitDef(
        id = "campaign_favored_son_daughter",
        name = "Favored Son/Daughter",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Knowledge (local) checks, and Knowledge (local) is always a class skill for you. In addition, you can choose any one law-abiding citizen from below as an ally; depending on the person you pick, you’ll get different benefits. You gain an additional 10% over the amount of gp you normally would get from selling off treasure. The benefits of being close friends with the town sheriff are extensive, and you can call in favors from him once per game session. A favor can either get you out of a legal jam, hook you up with a town guard for help, or give you a onetime +10 bonus on a Bluff , Diplomacy , or Intimidate check made against any local person.",
    )
    val findingHaleen = TraitDef(
        id = "campaign_finding_haleen",
        name = "Finding Your Kin (3.5E)",
        category = TraitCategory.CAMPAIGN,
        description = "an NPC and a class. The chosen class is always a favored class to you, and your dedication to it is such that every time you take a level in the class, you gain +1 hit point and 1 additional skill point over and above what you would normally gain. If multiple PCs take this trait, they should be siblings who were both protected and raised by the chosen NPC.",
    )
    val westcrownFirebrand = TraitDef(
        id = "campaign_westcrown_firebrand",
        name = "Firebrand",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Initiative checks, and if you act in a surprise round, you gain a +1 trait bonus on all attack rolls.",
        modifiers = listOf(StatModifier(StatTarget.INITIATIVE, 1)),
    )
    val foolsForFriends = TraitDef(
        id = "campaign_fools_for_friends",
        name = "Fools for Friends",
        category = TraitCategory.CAMPAIGN,
        description = "Whenever you take the aid another action to help an ally, or whenever an ally aids you in this manner, a successful check grants an additional +1 trait bonus to the check for which aid was being rendered. Additionally, as long as one of your friends is within 30 feet, you gain a +1 trait bonus on all saving throws against charm and compulsion effects.",
    )
    val foreignOpportunist = TraitDef(
        id = "campaign_foreign_opportunist",
        name = "Foreign Opportunist",
        category = TraitCategory.CAMPAIGN,
        description = "Benefit(s) : You gain a +2 trait bonus on Appraise checks, and Appraise is always a class skill for you. In addition, your contacts in the antiquities markets allow you to sell relics for 60% of their listed price, rather than the normal 50% value. What is considered an ancient relic is left to the GM’s discretion.",
    )
    val formerAssassin = TraitDef(
        id = "campaign_former_assassin",
        name = "Former Assassin",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +2 trait bonus on Bluff checks to pass hidden messages. Also, anytime you deliver a coup de grace , you deal an additional 1d6 points of damage.",
    )
    val fosterChild = TraitDef(
        id = "campaign_foster_child",
        name = "Foster Child",
        category = TraitCategory.CAMPAIGN,
        description = "Choose any Knowledge skill—you gain a +2 bonus on skill checks with that Knowledge skill, and it becomes a class skill for you. In addition, you gain a +1 trait bonus on all attack rolls against foes that threaten your adoptive mother.",
    )
    val framed = TraitDef(
        id = "campaign_framed",
        name = "Framed",
        category = TraitCategory.CAMPAIGN,
        description = "The person framed was a family member, perhaps a father or brother. You managed to trick the fisherman into revealing the truth with your skilled tongue, and thus gain a +2 bonus on Bluff checks. Dropout : You were the one accused. Although you were eventually freed when a friend confronted the fisherman and got the truth, the damage had been done. You were forced to leave your school or church. As a result, you were forced to self-train and promised yourself you would become better at your chosen profession despite the spurning of your peers. You gain a +2 bonus on Spellcraft checks.",
    )
    val friendOfTheFamily = TraitDef(
        id = "campaign_friend_of_the_family",
        name = "Friend of the Family",
        category = TraitCategory.CAMPAIGN,
        description = "As long as your family friend remains alive, you gain a +1 trait bonus on Perception checks, and Perception becomes a class skill for you. In addition, you gain a +1 trait bonus on all attack rolls against foes that threaten your family friend.",
    )
    val getTheCargoThrough = TraitDef(
        id = "campaign_get_the_cargo_through",
        name = "Get the Cargo Through",
        category = TraitCategory.CAMPAIGN,
        description = "Your character’s history as a merchant or mercenary has earned her a respectable living, and you begin the campaign with an additional 300 gp in starting wealth.",
    )
    val gnollKiller = TraitDef(
        id = "campaign_gnoll_killer",
        name = "Gnoll Killer",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on attack rolls and weapon damage rolls made against gnolls . If you are a barbarian and you’re fighting gnolls , your rage lasts 1 round longer than normal. If you’re a ranger and you select humanoid ( gnoll ) as a favored enemy , your trait bonus on attack rolls and weapon damage rolls against gnolls increases to +2. If you’re a spellcaster, you gain a +1 trait bonus to spell save DCs for damaging spells against gnolls .",
    )
    val heroWorship = TraitDef(
        id = "campaign_hero_worship",
        name = "Hero Worship",
        category = TraitCategory.CAMPAIGN,
        description = "You admire an NPC as a hero to respect and attempt to model your life after.",
    )
    val infernalBastard = TraitDef(
        id = "campaign_infernal_bastard",
        name = "Infernal Bastard",
        category = TraitCategory.CAMPAIGN,
        description = "Prerequisite: Tiefling. You lack a tiefling’s standard resistances to cold, electricity, and fire—instead, you merely have a +2 bonus on all saving throws made against these effects. Likewise, you do not have the ability to use darkness as a spell-like ability once per day—instead, you may choose any one 0-level spell that you can instead use at will as a spell-like ability.",
    )
    val inquisitiveArchaeologist = TraitDef(
        id = "campaign_inquisitive_archaeologist",
        name = "Inquisitive Archaeologist",
        category = TraitCategory.CAMPAIGN,
        description = "Benefit(s) : You gain a +2 trait bonus on Knowledge (engineering) checks, and that skill is always a class skill for you. In addition, you gain a +2 trait bonus on Perception checks to find concealed or secret doors in ancient structures.",
    )
    val inspiredByGreatness = TraitDef(
        id = "campaign_inspired_by_greatness",
        name = "Inspired by Greatness",
        category = TraitCategory.CAMPAIGN,
        description = "Choose one spell you can cast. From now on, you always cast this spell at +1 caster level.",
    )
    val intoEnemyTerritory = TraitDef(
        id = "campaign_into_enemy_territory",
        name = "Into Enemy Territory",
        category = TraitCategory.CAMPAIGN,
        description = "Choose Fortitude , Reflex , or Will . You gain a +1 trait bonus on saving throws of that type.",
    )
    val jungleScholar = TraitDef(
        id = "campaign_jungle_scholar",
        name = "Jungle Scholar",
        category = TraitCategory.CAMPAIGN,
        description = "You gain Polyglot as a bonus language and receive a +1 trait bonus on all Knowledge (history) checks regarding the jungle.",
    )
    val localTies = TraitDef(
        id = "campaign_local_ties",
        name = "Local Ties",
        category = TraitCategory.CAMPAIGN,
        description = "Benefit(s) Choose Disable Device or Knowledge (engineering). You gain a +1 trait bonus on checks with this skill, and it is a class skill for you. In addition, you are treated as if you possessed the Technologist feat for the purposes of resolving checks associated with that skill. If you gain the Technologist feat, your trait bonus for the selected skill increases to +3.",
    )
    val lookingForWork = TraitDef(
        id = "campaign_looking_for_work",
        name = "Looking for Work",
        category = TraitCategory.CAMPAIGN,
        description = "Choose one of the following skills: Bluff , Craft (any), Diplomacy , Intimidate , Perform (any), Profession (gambler), or Perception . You gain a +1 trait bonus in that skill, and that skill is always considered a class skill for you.",
    )
    val loveLost = TraitDef(
        id = "campaign_love_lost",
        name = "Love Lost",
        category = TraitCategory.CAMPAIGN,
        description = "The murder victim was your only surviving parent. You had to grow up fast to take care of your siblings or to handle your family’s matters and were forced from an early age to support yourself. You gain a +2 bonus on one of the following skills: Craft, Perform, or Profession. Widowed : The murder victim was a lover. With your lover’s death, a part of you died as well, leaving you haunted, grim, and prone to dark musings. You gain a +2 bonus on Intimidate checks.",
    )
    val makingGoodOnPromises = TraitDef(
        id = "campaign_making_good_on_promises",
        name = "Making Good on Promises",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +2 trait bonus on saves against fear effects.",
    )
    val missingChild = TraitDef(
        id = "campaign_missing_child",
        name = "Missing Child",
        category = TraitCategory.CAMPAIGN,
        description = "The missing child is a brother or sister. Although everyone else has given up hope, you believe your sibling still lives out there. Your constant search for the missing sibling has developed into great skill at rumor mongering and finding information from others. Diplomacy and Sense Motive are always class skills for you. Missing Son or Daughter : The missing child is your own son or daughter, a niece or nephew, or the son or daughter of your superior or employer and one you had been charged with protecting. The child was abducted during a trip to the market or some other daily event. Long hours spent searching for rumors and your stubborn will to continue grant you a +1 bonus on Will saves.",
    )
    val missionary = TraitDef(
        id = "campaign_missionary",
        name = "Missionary",
        category = TraitCategory.CAMPAIGN,
        description = "Choose one of the following skills: Bluff , Diplomacy , Intimidate , Knowledge (religion), Perform (any), or Sense Motive . You gain a +1 trait bonus on checks using that skill, and it is always considered a class skill for you.",
    )
    val monumentScholar = TraitDef(
        id = "campaign_monument_scholar",
        name = "Monument Scholar",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Knowledge (history) checks made in your home city . This bonus increases to +2 if the check relates to that city. Additionally, you gain a +2 trait bonus on any skill check made to receive a boon from one of the cities magically imbued monuments.",
    )
    val mummyCursed = TraitDef(
        id = "campaign_mummy_cursed",
        name = "Mummy-Cursed",
        category = TraitCategory.CAMPAIGN,
        description = "Benefit(s) : You gain a +2 trait bonus on saving throws against curses and curse effects (including mummy rot and spells with the curse descriptor ) and a +2 trait bonus on saving throws against a mummy’s aura of despair.",
    )
    val native = TraitDef(
        id = "campaign_native",
        name = "Native",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Sense Motive checks, and Sense Motive is a class skill for you. In addition, your familiarity with the pirate’s life allows you to make untrained Knowledge (local) checks regarding pirates or the region.",
    )
    val naturalBornSailor = TraitDef(
        id = "campaign_natural_born_sailor",
        name = "Natural Born Sailor",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Perception and Profession (sailor) checks. In addition, once per week you can reroll a Profession (sailor) check and take the higher result (you must announce that you are using this ability before the results of the check are known).",
    )
    val necropolisNative = TraitDef(
        id = "campaign_necropolis_native",
        name = "Necropolis Native",
        category = TraitCategory.CAMPAIGN,
        description = "Benefit(s) : You gain a +2 trait bonus on saves against fear effects. In addition, your knowledge of the city grants you a +1 trait bonus on Knowledge (local) checks, and that skill is always a class skill for you.",
    )
    val nobleBorn = TraitDef(
        id = "campaign_noble_born",
        name = "Noble Born",
        category = TraitCategory.CAMPAIGN,
        description = "Choose one of the following:",
    )
    val nontraditionalNative = TraitDef(
        id = "campaign_nontraditional_native",
        name = "Nontraditional Native",
        category = TraitCategory.CAMPAIGN,
        description = "You gain either:",
    )
    val onThePayroll = TraitDef(
        id = "campaign_on_the_payroll",
        name = "On the Payroll",
        category = TraitCategory.CAMPAIGN,
        description = "You begin play with an additional 150 gp in starting wealth.",
    )
    val optimisticGambler = TraitDef(
        id = "campaign_optimistic_gambler",
        name = "Optimistic Gambler (3.5E)",
        category = TraitCategory.CAMPAIGN,
        description = "Effects that grant you morale bonuses persist 1d4 rounds longer than they normally would as a result.",
    )
    val outlander = TraitDef(
        id = "campaign_outlander",
        name = "Outlander",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Knowledge (arcana) checks, and Knowledge (arcana) is a class skill for you. If you cast arcane spells, pick three spells on your spell list. You are particularly adept at casting these spells, so they function at +1 caster level when you cast them, and their save DCs (if any) gain a +1 bonus. You gain a +2 trait bonus on Initiative checks. You gain a +1 trait bonus on Knowledge (religion) checks, and Knowledge (religion) is a class skill for you. If you cast divine spells, pick three spells on your spell list. You are particularly adept at casting these spells, so they function at +1 caster level when you cast them, and their save DCs (if any) gain a +1 bonus.",
    )
    val pegLeg = TraitDef(
        id = "campaign_peg_leg",
        name = "Peg Leg",
        category = TraitCategory.CAMPAIGN,
        description = "You’ve had to learn to deal with the pain of your injury as well, and you gain a +1 trait bonus on Fortitude saves. Ever since your accident you’ve hated sharks , and you also gain a +1 trait bonus on damage rolls against sharks and other animals with the aquatic subtype.",
    )
    val pioneer = TraitDef(
        id = "campaign_pioneer",
        name = "Pioneer",
        category = TraitCategory.CAMPAIGN,
        description = "You begin play with a horse. Also, choose one of the following skills: Climb , Handle Animal , Knowledge (nature), Perception , Ride , Survival , or Swim —you gain a +1 trait bonus on this skill.",
    )
    val reclaimingYourRoots = TraitDef(
        id = "campaign_reclaiming_your_roots",
        name = "Reclaiming your Roots",
        category = TraitCategory.CAMPAIGN,
        description = "You begin play with one of: a piece of jewelry worth 350 gp, a masterwork weapon or armor worth no more than 350 gp, or a wand containing any 1st-level spell (CL 1st) with 20 charges remaining.",
    )
    val rescued = TraitDef(
        id = "campaign_rescued",
        name = "Rescued",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on all attack rolls against foes that threaten your savior as well as one of the following:",
    )
    val researchingTheBlot = TraitDef(
        id = "campaign_researching_the_blot",
        name = "Researching the Blot",
        category = TraitCategory.CAMPAIGN,
        description = "You can use Spellcraft to identify magic items in the same way you can use Spellcraft to identify a potion . The DC to identify a magic item is equal to 20 + the item’s caster level .",
    )
    val resurrected = TraitDef(
        id = "campaign_resurrected",
        name = "Resurrected",
        category = TraitCategory.CAMPAIGN,
        description = "Benefit(s) : You gain a +2 trait bonus on saving throws against death effects. In addition, you do not die until your hit points drop to a negative amount equal to or lower than your Constitution score + 4.",
    )
    val rostlander = TraitDef(
        id = "campaign_rostlander",
        name = "River Lander",
        category = TraitCategory.CAMPAIGN,
        description = "Your hardy nature grants you a +1 trait bonus on all Fortitude saves.",
    )
    val robotSlayer = TraitDef(
        id = "campaign_robot_slayer",
        name = "Robot Slayer",
        category = TraitCategory.CAMPAIGN,
        description = "Benefit(s) You gain a +1 trait bonus on attack rolls against robots and a +1 dodge bonus to AC against attacks made by robots.",
    )
    val ruinRaider = TraitDef(
        id = "campaign_ruin_raider",
        name = "Ruin Raider",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Appraise checks. Additionally, you gain a +4 bonus on Perception checks made to distinguish statue-like creatures (like caryatid columns and gargoyles ) from actual sculptures.",
    )
    val runebornCampaignMythicArchmage = TraitDef(
        id = "campaign_runeborn_campaign_mythic_archmage",
        name = "Runeborn (Campaign; Mythic [Archmage])",
        category = TraitCategory.CAMPAIGN,
        description = "Warning! Mythic traits are a bit more powerful than most traits—this is intentional, as these traits help to set up a character’s mythic background! Mythic traits are intended for use with Mythic characters. You gain a +2 trait bonus on concentration checks.",
    )
    val scoutingForFiends = TraitDef(
        id = "campaign_scouting_for_fiends",
        name = "Scouting for Fiends",
        category = TraitCategory.CAMPAIGN,
        description = "Your near-obsessive hatred of all things fiendish grants you a +1 trait bonus on all attack rolls made against foes you know to be evil outsiders .",
    )
    val seekingAdventure = TraitDef(
        id = "campaign_seeking_adventure",
        name = "Seeking Adventure",
        category = TraitCategory.CAMPAIGN,
        description = "You begin the game with your own wayfinder , a loan from your venture-captain. You’ve promised to pay your venture captain 500 gp for the wayfinder some day, but for now it’s yours to use. A wayfinder is a magical compass that grants you a +2 circumstance bonus on Survival checks to avoid becoming lost, and can be commanded to emit light as the spell (CL 5th) as a standard action .",
    )
    val serpentRunner = TraitDef(
        id = "campaign_serpent_runner",
        name = "Serpent Runner",
        category = TraitCategory.CAMPAIGN,
        description = "Choose one of the following benefits:",
    )
    val shadowChild = TraitDef(
        id = "campaign_shadow_child",
        name = "Shadow Child",
        category = TraitCategory.CAMPAIGN,
        description = "When attacking targets in areas of dim light, you do not suffer the standard 20% miss chance on attack rolls for being in the poorly lit area.",
    )
    val jenivereCrew = TraitDef(
        id = "campaign_jenivere_crew",
        name = "Ship’s Crew",
        category = TraitCategory.CAMPAIGN,
        description = "Whether you joined the crew with the hope of one day captaining your own ship, as the means of paying your way to a foreign port with sweat and blood, or as a slave or indentured servant, you now call a ship home.",
    )
    val shipSSurgeon = TraitDef(
        id = "campaign_ship_s_surgeon",
        name = "Ship’s Surgeon",
        category = TraitCategory.CAMPAIGN,
        description = "You begin play with a fully stocked healer’s kit and gain a +1 trait bonus on Craft (carpentry) and Heal checks, and Heal is a class skill for you.",
    )
    val skymetalSmith = TraitDef(
        id = "campaign_skymetal_smith",
        name = "Skymetal Smith",
        category = TraitCategory.CAMPAIGN,
        description = "Benefit(s) The item is nothing more than a valuable art object worth 100 gp. You can sell it to gain an additional 100 gp when creating your character, but if you keep it, your pride in its crafting grants you a +2 trait bonus on Will saving throws made against emotion and fear effects. You lose this bonus if you willingly sell or give up the item, but if it is destroyed or lost through no fault of your own, you retain a +1 trait bonus on such Will saves.",
    )
    val sphinxRiddler = TraitDef(
        id = "campaign_sphinx_riddler",
        name = "Sphinx Riddler",
        category = TraitCategory.CAMPAIGN,
        description = "Benefit(s) : Like so many others, you’ve come to to explore its ancient necropolis, but you’ve also heard that sphinxes occasionally visit a sphinx-shaped ruin in the city—perhaps you’ll have the chance to meet and talk with a sphinx yourself! You gain a +1 trait bonus on Bluff and Diplomacy checks against sphinxes, and a +1 trait bonus on any skill check to decipher a puzzle or riddle. In addition, you may choose Sphinx as one of your bonus languages.",
    )
    val stargazer = TraitDef(
        id = "campaign_stargazer",
        name = "Stargazer",
        category = TraitCategory.CAMPAIGN,
        description = "Benefit(s) You gain a +2 trait bonus on Knowledge checks to identify alien monsters’ abilities and weaknesses. In addition, you gain a +1 trait bonus on Knowledge (geography) checks, and this skill is a class skill for you. You are treated as if you possessed the Technologist feat for the purposes of resolving checks to identify an alien creature using a Knowledge skill and for all Knowledge (geography) checks. If you already possess the Technologist feat, then your trait bonus on Knowledge (geography) checks increases to +3.",
    )
    val stolenFuryCampaignMythicChampion = TraitDef(
        id = "campaign_stolen_fury_campaign_mythic_champion",
        name = "Stolen Fury (Campaign; Mythic [Champion])",
        category = TraitCategory.CAMPAIGN,
        description = "Warning! Mythic traits are a bit more powerful than most traits—this is intentional, as these traits help to set up a character’s mythic background! Mythic traits are intended for use with Mythic characters. When you face demons in combat, those energies bolster your fury, granting you a +2 trait bonus on all combat maneuver checks against demons .",
    )
    val stowaway = TraitDef(
        id = "campaign_stowaway",
        name = "Stowaway",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Stealth checks and Survival checks to find food.",
    )
    val studentSurvivalist = TraitDef(
        id = "campaign_student_survivalist",
        name = "Student Survivalist",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +2 trait bonus on all Survival checks, and Survival is a class skill for you. In addition, you gain a +1 trait bonus on all attack rolls against foes that threaten your mentor.",
    )
    val subjectOfStudy = TraitDef(
        id = "campaign_subject_of_study",
        name = "Subject of Study",
        category = TraitCategory.CAMPAIGN,
        description = "Choose a non- humanoid creature type (and subtype if outsider). You gain a +1 bonus on damage rolls against creatures of this type.",
    )
    val swordScion = TraitDef(
        id = "campaign_sword_scion",
        name = "Sword Scion",
        category = TraitCategory.CAMPAIGN,
        description = "You begin play with a longsword or dueling sword and gain a +1 trait bonus on all attacks and combat maneuvers made with such weapons.",
    )
    val teacherSPet = TraitDef(
        id = "campaign_teacher_s_pet",
        name = "Teacher’s Pet",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +2 trait bonus to one Knowledge skill of your choosing and consider it a class skill.",
    )
    val technicalArchaeologist = TraitDef(
        id = "campaign_technical_archaeologist",
        name = "Technical Archaeologist",
        category = TraitCategory.CAMPAIGN,
        description = "Benefit(s) You gain an additional language. In addition, you possess a knack for technological items; when you use a timeworn technological item , roll twice when determining any glitches the item might cause and choose which result to use as your actual result. Talk to your GM for more information about resolving glitches.",
    )
    val thePathfinderSExile = TraitDef(
        id = "campaign_the_pathfinder_s_exile",
        name = "The Pathfinder’s Exile",
        category = TraitCategory.CAMPAIGN,
        description = "You have a battered and tarnished, yet still functional wayfinder . You’ve promised yourself to pay back your unknown contact the 500 gp cost of the item someday, but until then, it’s yours to use.",
    )
    val touchedByDivinityCampaignMythicHierophant = TraitDef(
        id = "campaign_touched_by_divinity_campaign_mythic_hierophant",
        name = "Touched by Divinity (Campaign; Mythic [Hierophant])",
        category = TraitCategory.CAMPAIGN,
        description = "Warning! Mythic traits are a bit more powerful than most traits—this is intentional, as these traits help to set up a character’s mythic background! Mythic traits are intended for use with Mythic characters. You gain the use of that domain’s 1st-level domain spell as a spell-like ability usable once per day (CL equals your character level).",
    )
    val touchedByTheSea = TraitDef(
        id = "campaign_touched_by_the_sea",
        name = "Touched by the Sea",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on Swim checks and Swim is a class skill for you. In addition, penalties on attack rolls made underwater are lessened by 1.",
    )
    val issian = TraitDef(
        id = "campaign_issian",
        name = "Tough Minded",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on all Will saves made to resist mind-affecting effects.",
    )
    val trapFinder = TraitDef(
        id = "campaign_trap_finder",
        name = "Trap Finder",
        category = TraitCategory.CAMPAIGN,
        description = "Benefit(s) : You gain a +1 trait bonus on Disable Device checks, and that skill is always a class skill for you. In addition, you can use Disable Device to disarm magic traps, like a rogue .",
    )
    val undeadCrusader = TraitDef(
        id = "campaign_undead_crusader",
        name = "Undead Crusader",
        category = TraitCategory.CAMPAIGN,
        description = "Benefit(s) : You gain a +1 trait bonus on damage rolls against undead creatures. In addition, you gain a +1 trait bonus on Knowledge (religion) checks, and that skill is always a class skill for you.",
    )
    val unhappyChildhood = TraitDef(
        id = "campaign_unhappy_childhood",
        name = "Unhappy Childhood",
        category = TraitCategory.CAMPAIGN,
        description = "The crimelord tortured you and left you for dead on a garbage heap after you made one too many errors. Your scars and memories have honed your reaction speed and make you rather jumpy. You gain a +1 bonus on Reflex saves. Religious : You found a holy symbol of the god you worship today while on a job for the crimelord and, intrigued by it, you snuck off to attend services. When he found out, he beat you to within an inch of your life and broke your holy symbol. Your faith let you block out the pain, and you escaped his control and took shelter in the church, where you spent the rest of your youth. You gain a +2 bonus on Concentration checks.",
    )
    val youngerSibling = TraitDef(
        id = "campaign_younger_sibling",
        name = "Younger Sibling",
        category = TraitCategory.CAMPAIGN,
        description = "You gain a +1 trait bonus on all attack rolls against foes that threaten your older sibling as well as one of the following: Although you’re a younger sibling of an established NPC, this doesn’t necessarily lock you in to being the same race as that NPC—if you’re a different race or ethnicity than the NPC you choose as your older sister or brother, you were adopted into the family by your parents.",
    )

    val all: List<TraitDef> = listOf(
        adaptiveMagic, againstTheLeague, alabasterOutcast, ancientExplorer, barroomTalespinner, bastard,
        bestFriend, blackSheep, bloodOfPharaohs, boardedA, boardedB, boardedC,
        boardedInVarisia, boardedInMediogalti, brigand, buccaneerSBlood, caravanGuard, chanceEncounterCampaignMythicTrickster,
        chanceSavior, childOfInfamy, childOfTheCrusadesCampaignMythicMarshal, childhoodCrush, colonial, conspiracyHunter,
        devoteeOfTheOldGods, diabolistRaised, docksideBrawler, drugAddict, earningYourFreedom, exchangeAgent,
        exposedToAwfulnessCampaignMythicGuardian, eyeForPlunder, favoredSonDaughter, findingHaleen, westcrownFirebrand, foolsForFriends,
        foreignOpportunist, formerAssassin, fosterChild, framed, friendOfTheFamily, getTheCargoThrough,
        gnollKiller, heroWorship, infernalBastard, inquisitiveArchaeologist, inspiredByGreatness, intoEnemyTerritory,
        jungleScholar, localTies, lookingForWork, loveLost, makingGoodOnPromises, missingChild,
        missionary, monumentScholar, mummyCursed, native, naturalBornSailor, necropolisNative,
        nobleBorn, nontraditionalNative, onThePayroll, optimisticGambler, outlander, pegLeg,
        pioneer, reclaimingYourRoots, rescued, researchingTheBlot, resurrected, rostlander,
        robotSlayer, ruinRaider, runebornCampaignMythicArchmage, scoutingForFiends, seekingAdventure, serpentRunner,
        shadowChild, jenivereCrew, shipSSurgeon, skymetalSmith, sphinxRiddler, stargazer,
        stolenFuryCampaignMythicChampion, stowaway, studentSurvivalist, subjectOfStudy, swordScion, teacherSPet,
        technicalArchaeologist, thePathfinderSExile, touchedByDivinityCampaignMythicHierophant, touchedByTheSea, issian, trapFinder,
        undeadCrusader, unhappyChildhood, youngerSibling,
    )
}

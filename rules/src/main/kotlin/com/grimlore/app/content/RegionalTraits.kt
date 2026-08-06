package com.grimlore.app.content

import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.TraitCategory
import com.grimlore.app.model.TraitDef

object RegionalTraits {
    val aberrationHunterRegional = TraitDef(
        id = "regional_aberration_hunter_regional",
        name = "Aberration Hunter",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on attacks of opportunity against aberrations .",
    )
    val abyssalEavesdropperRegional = TraitDef(
        id = "regional_abyssal_eavesdropper_regional",
        name = "Abyssal Eavesdropper",
        category = TraitCategory.REGIONAL,
        description = "You add Abyssal to your list of languages known, though you take a –2 penalty on Diplomacy , Intimidate , and Bluff checks made while speaking Abyssal, as well as a –2 penalty on Linguistics checks made to read Abyssal text. If you gain Abyssal as a language again at a later time (such as by taking a rank in Linguistics and selecting Abyssal as a learned language), these skill check penalties become +2 trait bonuses instead.",
        source = "Pathfinder Player Companion: Demon Hunter’s Handbook",
    )
    val acupuncturistRegional = TraitDef(
        id = "regional_acupuncturist_regional",
        name = "Acupuncturist",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on all Fortitude saves made against poison effects.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val addictRegional = TraitDef(
        id = "regional_addict_regional",
        name = "Addict",
        category = TraitCategory.REGIONAL,
        description = "You start with only half of the normal starting cash, but your knowledge of the addicts lifestyle grants you a +1 trait bonus on Bluff , Knowledge (local), and Sense Motive checks.",
    )
    val advocateForTheEmpireRegional = TraitDef(
        id = "regional_advocate_for_the_empire_regional",
        name = "Advocate for the Empire",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Bluff checks, and Bluff becomes a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "bluff")),
    )
    val agentOfTheSultanaPlaneOfEarth = TraitDef(
        id = "regional_agent_of_the_sultana_plane_of_earth",
        name = "Agent of the Sultana (Plane of Earth)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +2 trait bonus on Disable Device checks to disarm any traps that you know deal f ire damage, and you gain a +2 trait bonus on attack rolls to confirm critical hits against creatures with the fire subtype.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val airshipCaptainPlaneOfAir = TraitDef(
        id = "regional_airship_captain_plane_of_air",
        name = "Airship Captain (Plane of Air)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +2 trait bonus on Wisdom checks to move in a plane with subjective directional gravity (see planar rules ) and a +2 trait bonus on driving checks (see the vehicle rules ).",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val alabasterOdalisque = TraitDef(
        id = "regional_alabaster_odalisque",
        name = "Alabaster Odalisque",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +1 trait bonus on two Charisma -based skills of your choice. In addition, once per day as a swift action , you can brush your fingers against a closed door or stone wall up to 1 foot thick. Doing so allows you to ignore penalties on Perception checks to listen through the designated object for 1 minute.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val alchemicalFenceRegional = TraitDef(
        id = "regional_alchemical_fence_regional",
        name = "Alchemical Fence (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : When determining whether a given potion is available in a settlement, there is a 90% chance that it is available if it is within the settlement’s base value for available magic items rather than a 75% chance. Additionally, when you use Diplomacy to gather information about a topic related to alchemy or poisons (including making poisons), you gain a +3 trait bonus on the check.",
    )
    val alchemicalProdigy = TraitDef(
        id = "regional_alchemical_prodigy",
        name = "Alchemical Prodigy (Newer Version)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : If you have the alchemy class feature, your alchemist level is considered 1 higher when calculating the duration of your extracts.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val alchemicalProdigyRegional = TraitDef(
        id = "regional_alchemical_prodigy_regional",
        name = "Alchemical Prodigy (Older Version)",
        category = TraitCategory.REGIONAL,
        description = "Choose one 1st-level spell from the bard , cleric , druid , or sorcerer/wizard spell list. If you have the Brew Potion feat, you may create potions of this spell as if it were on your spell list.",
        source = "Pathfinder Companion: Qadira, Gateway to the East",
    )
    val alchemistsApprentice = TraitDef(
        id = "regional_alchemists_apprentice",
        name = "Alchemists Apprentice",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) Upon imbibing a potion containing a spell on your formula list of a spell level you are capable of casting, you can attempt a Spellcraft check (DC 15 + extract level). On a success, you can immediately add the spell to your formula book.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val alienExperiment = TraitDef(
        id = "regional_alien_experiment",
        name = "Alien Experiment",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +1 trait bonus on saving throws against pain effects and the spell-like abilities of undead .",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val alienFerocity = TraitDef(
        id = "regional_alien_ferocity",
        name = "Alien Ferocity",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) Once per day, the first time you are brought below 0 hit points but not killed, you can fight on for 1 more round as if disabled . At the end of your next turn, unless brought to above 0 hit points , you immediately fall unconscious and begin dying .",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val alienOriginsStrangeMonument = TraitDef(
        id = "regional_alien_origins_strange_monument",
        name = "Alien Origins (Strange Monument)",
        category = TraitCategory.REGIONAL,
        description = "You start play with a unique compass that doesn’t point north and is riddled with indecipherable alien markings—the only object you have that you know to be tied to your home. In addition, your inscrutable mannerisms give you a +2 trait bonus on opposed Bluff checks.",
        source = "Pathfinder Player Companion: Dungeoneer’s Handbook",
    )
    val alienTradition = TraitDef(
        id = "regional_alien_tradition",
        name = "Alien Tradition",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) Choose disease or cold. You gain a +2 trait bonus on saves against spells and spell-like abilities with the chosen descriptor. If you choose disease , you gain the bonus on Fortitude saves against non-magical diseases as well.",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val altruisticDiplomat = TraitDef(
        id = "regional_altruistic_diplomat",
        name = "Altruistic Diplomat",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on Diplomacy checks. You must be Lawful Good, Neutral Good, or Chaotic Good to take this trait.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val ancestralWeapon = TraitDef(
        id = "regional_ancestral_weapon",
        name = "Ancestral Weapon",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) Select either cold iron or silver. You begin play with a masterwork melee weapon made of the material of your choice. You must be proficient with this weapon, and its combined cost cannot exceed 500 gp.",
        source = "Pathfinder Player Companion: People of the River",
    )
    val antiquitiesSmugglerRegional = TraitDef(
        id = "regional_antiquities_smuggler_regional",
        name = "Antiquities Smuggler",
        category = TraitCategory.REGIONAL,
        description = "Choose one of the following skills: Appraise , Bluff , or Sleight of Hand .",
    )
    val anuliEngineerRegional = TraitDef(
        id = "regional_anuli_engineer_regional",
        name = "Anuli Engineer",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 bonus on Perception checks to notice unusual stonework, traps, and hidden doors in worked stone and artificial constructions. Knowledge (engineering) is always a class skill for you.",
        source = "Pathfinder Campaign Setting: Distant Shores",
    )
    val aquaticSurvivalistPlaneOfWater = TraitDef(
        id = "regional_aquatic_survivalist_plane_of_water",
        name = "Aquatic Survivalist (Plane of Water)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +2 trait bonus on Stealth checks while underwater. Once per day, you can attempt a Stealth check to hide in plain sight (as the ranger class feature of the same name) while underwater. This is only effective against creatures that rely on blindsense , blindsight , or tremorsense . Creatures with other senses perceive you normally.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val arbiter = TraitDef(
        id = "regional_arbiter",
        name = "Arbiter",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 bonus on all Knowledge checks to find a legitimate way to avoid, negate, or escape an existing obligation.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val arcaneDabblerRegional = TraitDef(
        id = "regional_arcane_dabbler_regional",
        name = "Arcane Dabbler",
        category = TraitCategory.REGIONAL,
        description = "Select two non-harmful arcane cantrips. You can cast these two cantrips once per day each (caster level 1st).",
    )
    val arcaneGraduateRegional = TraitDef(
        id = "regional_arcane_graduate_regional",
        name = "Arcane Graduate",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on concentration checks when casting arcane spells.",
    )
    val armorMasterRegional = TraitDef(
        id = "regional_armor_master_regional",
        name = "Armor Master",
        category = TraitCategory.REGIONAL,
        description = "When you wear armor of any sort, reduce the armor check penalty by 1, to a minimum penalty of 0.",
    )
    val artifactHunterRegional = TraitDef(
        id = "regional_artifact_hunter_regional",
        name = "Artifact Hunter",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge (geography) and Knowledge (history) checks, and one of them is always a class skill for you.",
    )
    val ashBaneRegionalWastelands = TraitDef(
        id = "regional_ash_bane_regional_wastelands",
        name = "Ash Bane (Regional, Wastelands)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Fortitude saving throws to resist the disease abilities of ash giants and creatures with the vermin type. In addition, you gain a +1 trait bonus on melee attack rolls against vermin .",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val aspiringHellknightRegional = TraitDef(
        id = "regional_aspiring_hellknight_regional",
        name = "Aspiring Hell Knight",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Intimidate checks, and Intimidate is always a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "intimidate")),
    )
    val awakenedFromStasis = TraitDef(
        id = "regional_awakened_from_stasis",
        name = "Awakened from Stasis",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) As a side effect of your stasis, you gain all the benefits of 8 hours of sleep in only 2 hours. This allows a spellcaster who must rest to prepare spells to do so after only 2 hours, but does not allow a spellcaster to prepare spells more than once per day.",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val balancedEducationRegional = TraitDef(
        id = "regional_balanced_education_regional",
        name = "Balanced Education",
        category = TraitCategory.REGIONAL,
        description = "Once per day, you can draw on this training to apply a physical ability modifier to a skill check instead of its usual mental ability modifier, or apply a mental ability modifier to a skill check instead of its usual physical ability modifier. You can only exchange ability modifiers between the following pairings: Strength with Intelligence , Dexterity with Wisdom , and Constitution with Charisma .",
        source = "Pathfinder Campaign Setting: Distant Shores",
    )
    val banditRegionalRiverKingdoms = TraitDef(
        id = "regional_bandit_regional_river_kingdoms",
        name = "Bandit",
        category = TraitCategory.REGIONAL,
        description = "Choose one of the following skills: Escape Artist , Intimidate , or Stealth .",
    )
    val bandit = TraitDef(
        id = "regional_bandit",
        name = "Bandit",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) Choose one Profession skill and one ability score other than Wisdom . You add that ability score’s modifier in addition to your Wisdom modifier on checks with the chosen Profession skill.",
        source = "Pathfinder Player Companion: People of the River",
    )
    val beachcomberRegionCoastalOrRiver = TraitDef(
        id = "regional_beachcomber_region_coastal_or_river",
        name = "Beachcomber (Region, Coastal or River)",
        category = TraitCategory.REGIONAL,
        description = "You have a knack for finding what you need as it washes ashore. Once per week, if you spend 8 hours in a single day searching along a shoreline, you can attempt a Survival check. You find any combination of mundane objects whose value in gold pieces is less than or equal to the result of the check, in a usable (if somewhat waterlogged) condition.",
    )
    val betrayedExNobleCityOfBrass = TraitDef(
        id = "regional_betrayed_ex_noble_city_of_brass",
        name = "Betrayed Ex-Noble (City of Brass)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) Whenever an enemy attempts to feint against you in combat, the DC to do so is equal to 10 + your base attack bonus + your Wisdom modifier, or 10 + your Intimidate bonus, whichever is higher.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val blackEagleRecruit = TraitDef(
        id = "regional_black_eagle_recruit",
        name = "Black Eagle Recruit",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +1 trait bonus on saves against fear effects; this bonus increases to +3 if an evil outsider caused the effect.",
        source = "Pathfinder Player Companion: People of the River",
    )
    val blightedPhysiology = TraitDef(
        id = "regional_blighted_physiology",
        name = "Blighted Physiology",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +1 natural armor bonus to AC, but your body does not work as a normal creature’s would. You become sickened for 1 round anytime you receive magical healing .",
        source = "Pathfinder Player Companion: People of the River",
    )
    val bloodPotionBrewerRegional = TraitDef(
        id = "regional_blood_potion_brewer_regional",
        name = "Blood Potion Brewer (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Twice per day when you brew a potion, you can add some of an enemy’s blood to the mixture. When you do, the potion’s caster level is treated as 1 higher when you drink it for the purpose of determining the duration of the potion’s effects. This ability has no effect if another creature drinks the potion . This trait does not grant the ability to brew potions.",
    )
    val bloodSteed = TraitDef(
        id = "regional_blood_steed",
        name = "Blood Steed",
        category = TraitCategory.REGIONAL,
        description = "You begin play with a combat trained light horse . While riding this horse bareback, you are treated as though you were riding it with a riding saddle (placing any actual saddle upon the horse negates this benefit). The horse can fend for itself outside of settlements in all but the most hostile environments. If whistled for outside of a community, the horse typically arrives within 1d6 minutes. If your horse is slain, you may receive a new horse by returning to your clan and performing a vigil for its spirit (a rite that costs 100 gp in rare herbs and incense).",
    )
    val bloodedDwarfRegionalTrait = TraitDef(
        id = "regional_blooded_dwarf_regional_trait",
        name = "Blooded (Dwarf)",
        category = TraitCategory.REGIONAL,
        description = "You receive a +1 trait bonus on weapon damage rolls against giants , goblins , and orcs .",
    )
    val borderGuardRegional = TraitDef(
        id = "regional_border_guard_regional",
        name = "Border Guard",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on rolls to confirm critical hits against foes with the aquatic subtype.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val bloodriderRegional = TraitDef(
        id = "regional_bloodrider_regional",
        name = "Born Rider",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Handle Animal and Ride checks.",
    )
    val bornUnderTheGreenStar = TraitDef(
        id = "regional_born_under_the_green_star",
        name = "Born under the Green Star",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You treat your caster level as 1 higher when casting spells and spell-like abilities with the mind-affecting descriptor .",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val bountyHunterRegional = TraitDef(
        id = "regional_bounty_hunter_regional",
        name = "Bounty Hunter",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Survival checks to find or follow tracks, and a +1 trait bonus on Perception checks to avoid being surprised.",
    )
    val braveRegional = TraitDef(
        id = "regional_brave_regional",
        name = "Brave",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on saving throws against fear effects.",
    )
    val braveWordsRegionalTrait = TraitDef(
        id = "regional_brave_words_regional_trait",
        name = "Brave Words (Regional Trait)",
        category = TraitCategory.REGIONAL,
        description = "You inherit your forebears’ ability to fight off terror with bragging or insults. As a swift action , when you have the frightened condition, you can function as if you only have the shaken condition for 1 round by shouting at the source of your fear. You must be able to see the source of the fear condition. You can use this trait only once per fear effect. This trait grants no benefits against the shaken or panicked conditions.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val briarBanditForest = TraitDef(
        id = "regional_briar_bandit_forest",
        name = "Briar Bandit (Forest)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : When in overgrown areas, you gain a +2 trait bonus on Stealth checks and a +1 trait bonus on damage rolls with sneak attacks .",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val buildersApprentice = TraitDef(
        id = "regional_builders_apprentice",
        name = "Builders Apprentice",
        category = TraitCategory.REGIONAL,
        description = "Join Our Discord!",
        source = "Pathfinder Chronicles – Cheliax: Empire of Devils",
    )
    val candidateForPerfectionRegional = TraitDef(
        id = "regional_candidate_for_perfection_regional",
        name = "Candidate for Perfection",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on attack of opportunity attack rolls made with unarmed strikes.",
    )
    val cavalryRiderRegional = TraitDef(
        id = "regional_cavalry_rider_regional",
        name = "Cavalry Rider",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Ride checks, and Ride is always a class skill for you.",
    )
    val channelTheEarthPlaneOfEarth = TraitDef(
        id = "regional_channel_the_earth_plane_of_earth",
        name = "Channel the Earth (Plane of Earth)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) Whenever you channel positive energy to heal living creatures, affected targets gain a +2 profane bonus to CMD to resist bull rush , reposition , and trip combat maneuvers . Alternately, if you channel negative energy to harm living creatures, affected targets take a –2 penalty to CMD against such combat maneuvers .",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val charauKaSlayerRegional = TraitDef(
        id = "regional_charau_ka_slayer_regional",
        name = "Charau-Ka Slayer",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus to AC against attacks made with thrown weapons.",
        source = "Pathfinder Player Companion: Demon Hunter’s Handbook",
    )
    val chargerRegional = TraitDef(
        id = "regional_charger_regional",
        name = "Charger",
        category = TraitCategory.REGIONAL,
        description = "When charging, add 10 feet to your base speed.",
    )
    val cheapToFeedOsirionVarisia = TraitDef(
        id = "regional_cheap_to_feed_osirion_varisia",
        name = "Cheap to Feed",
        category = TraitCategory.REGIONAL,
        description = "You gain a +3 trait bonus on Bluff checks made in order to gain food, water, or shelter.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val childOfTheCrusadesRegionalMendev = TraitDef(
        id = "regional_child_of_the_crusades_regional_mendev",
        name = "Child of the Crusades",
        category = TraitCategory.REGIONAL,
        description = "You have inherited their indomitable spirit, and you gain a +2 trait bonus on all saves against fear.",
    )
    val childOfTheNecropolis = TraitDef(
        id = "regional_child_of_the_necropolis",
        name = "Child of the Necropolis",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Your effective cleric level is 1 higher for the purposes of channeling positive energy to damage undead . Your effective cleric level cannot exceed your character level.",
        source = "Pathfinder Player Companion: Undead Slayer's Handbook",
    )
    val chivalrousRegionalTaldor = TraitDef(
        id = "regional_chivalrous_regional_taldor",
        name = "Chivalrous",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Diplomacy and Knowledge (history) checks.",
    )
    val chosenChildPoLi = TraitDef(
        id = "regional_chosen_child_po_li",
        name = "Chosen Child",
        category = TraitCategory.REGIONAL,
        description = "Your starting money increases by 900 gp.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val alkenstarDefenderRegionalManaWastes = TraitDef(
        id = "regional_alkenstar_defender_regional_mana_wastes",
        name = "City Defender",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on all rolls to confirm critical hits with ranged weapons.",
    )
    val clanArtisanXaHoi = TraitDef(
        id = "regional_clan_artisan_xa_hoi",
        name = "Clan Artisan",
        category = TraitCategory.REGIONAL,
        description = "One Craft skill. You gain a +2 trait bonus on checks with the chosen skill, and it becomes a class skill for you.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val cliffJumper = TraitDef(
        id = "regional_cliff_jumper",
        name = "Cliff Jumper",
        category = TraitCategory.REGIONAL,
        description = "Join Our Discord!",
        source = "Pathfinder Chronicles – Cheliax: Empire of Devils",
    )
    val cliffStriderRegional = TraitDef(
        id = "regional_cliff_strider_regional",
        name = "Cliff Strider (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : As a move action while climbing, you can climb 5 feet without provoking an attack of opportunity , even if you don’t have a climb speed.",
        source = "Pathfinder Player Companion: Heroes from the Fringe",
    )
    val cliffMaster = TraitDef(
        id = "regional_cliff_master",
        name = "Cliff-Master",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on all Climb and Survival checks.",
        source = "Pathfinder Player Companion: Goblins of Golarion",
    )
    val clumsySlave = TraitDef(
        id = "regional_clumsy_slave",
        name = "Clumsy Slave",
        category = TraitCategory.REGIONAL,
        description = "The first time you attack someone with an attack that deals nonlethal damage , your target must make a Sense Motive opposed by your Bluff check minus the damage dealt to realize you actually intended to harm him; failure means he believe the injury was an accident on your part instead (though he may still want to punish you for it).",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val coinHoarderDwarfRegionalTrait = TraitDef(
        id = "regional_coin_hoarder_dwarf_regional_trait",
        name = "Coin Hoarder (Dwarf)",
        category = TraitCategory.REGIONAL,
        description = "Your starting cash increases to 500 gp",
    )
    val coincunningJanderhoff = TraitDef(
        id = "regional_coincunning_janderhoff",
        name = "Coincunning",
        category = TraitCategory.REGIONAL,
        description = "You receive a +2 trait bonus on Perception checks to notice coins, gems, jewelry, and valuable trade goods. You gain a chance to notice such goods whenever you pass within 10 feet of them, whether or not you are actively looking.",
    )
    val coldHeart = TraitDef(
        id = "regional_cold_heart",
        name = "Cold Heart",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on saving throws against spells and effects with the emotion descriptor .",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val coldResilience = TraitDef(
        id = "regional_cold_resilience",
        name = "Cold Resilience",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +4 trait bonus on saves to avoid nonlethal damage from cold environments. In addition, you begin play with a cold-weather outfit at no cost.",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val commercialSavvyRegional = TraitDef(
        id = "regional_commercial_savvy_regional",
        name = "Commercial Savvy",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Whenever you buy from or sell to a merchant, you treat a settlement’s Base Value and Purchase Limit as 10% higher.",
        source = "Pathfinder Player Companion: Champions of Balance",
    )
    val communityMinded = TraitDef(
        id = "regional_community_minded",
        name = "Community-Minded",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Any morale bonuses you confer upon your allies through your own abilities or spells last 2 additional rounds.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val confidanteToTheOppressed = TraitDef(
        id = "regional_confidante_to_the_oppressed",
        name = "Confidante to the Oppressed",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on Diplomacy checks to improve the attitude of oppressed, enslaved, or imprisoned subjects, and unless they have reason to distrust you, their starting attitude toward you is at least indifferent, if not better.",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val conscientiousMinerJinin = TraitDef(
        id = "regional_conscientious_miner_jinin",
        name = "Conscientious Miner",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Appraise checks, and a +1 trait bonus on Profession (miner) checks. In addition, Profession (miner) becomes a class skill for you.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val constructCrafter = TraitDef(
        id = "regional_construct_crafter",
        name = "Construct Crafter",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Craft (alchemy) checks.",
    )
    val corpseDodger = TraitDef(
        id = "regional_corpse_dodger",
        name = "Corpse Dodger",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Once per day, you can cast hide from undead as a spell-like ability . The casting time is a swift action and the caster level for this effect is always 1st; this ability is otherwise identical to the spell.",
        source = "Pathfinder Player Companion: Undead Slayer's Handbook",
    )
    val cosmopolitanGoka = TraitDef(
        id = "regional_cosmopolitan_goka",
        name = "Cosmopolitan",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Linguistics checks, and Linguistics becomes a class skill for you.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val crusaderRoadAcolyte = TraitDef(
        id = "regional_crusader_road_acolyte",
        name = "Crusader Road Acolyte",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : If you trained with hell knights, you gain a +1 trait bonus on saving throws against chaotic spells and the spell-like abilities of chaotic outsiders .",
        source = "Pathfinder Player Companion: People of the River",
    )
    val crusaderTacticianRegional = TraitDef(
        id = "regional_crusader_tactician_regional",
        name = "Crusader Tactician",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge (engineering) and Knowledge (nobility) checks, and one of these skills is always a class skill for you.",
    )
    val cynicRegionalMendev = TraitDef(
        id = "regional_cynic_regional_mendev",
        name = "Cynic",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Sense Motive checks, and Sense Motive is always a class skill for you.",
    )
    val cypherResistanceRiddleport = TraitDef(
        id = "regional_cypher_resistance_riddleport",
        name = "Cypher Resistance",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on saving throws against spells with the word “glyph” or “symbol” in their name.",
    )
    val darkblightSurvivorRegional = TraitDef(
        id = "regional_darkblight_survivor_regional",
        name = "Darkblight Survivor (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Fortitude saving throws against diseases and poisons inflicted by fey , plants, and forest-related hazards.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val traitRegionalDealer = TraitDef(
        id = "regional_trait_regional_dealer",
        name = "Dealer",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Sleight of Hand checks, and Sleight of Hand is always a class skill for you.",
    )
    val deepseaNative = TraitDef(
        id = "regional_deepsea_native",
        name = "Deepsea Native",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +2 trait bonus on Knowledge checks to identify aquatic monsters. Anytime you are looking through water and would take a penalty on vision-based Perception checks due to murkiness or other natural circumstances, reduce the penalty by 2.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val demonEradicator = TraitDef(
        id = "regional_demon_eradicator",
        name = "Demon Eradicator",
        category = TraitCategory.REGIONAL,
        description = "Anytime an outsider with the demon subtype must make a Will save against one of your spells, increase the DC of that save by +1.",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val demonSlayer = TraitDef(
        id = "regional_demon_slayer",
        name = "Demon Slayer",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on weapon damage against demons, evil fey , and plants and animals corrupted by evil.",
    )
    val demonProofMindRegional = TraitDef(
        id = "regional_demon_proof_mind_regional",
        name = "Demon-Proof Mind",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on saving throws against the mind-affecting effects of evil outsiders .",
        source = "Pathfinder Player Companion: Demon Hunter’s Handbook",
    )
    val desertChildDesert = TraitDef(
        id = "regional_desert_child_desert",
        name = "Desert Child (Desert)",
        category = TraitCategory.REGIONAL,
        description = "You gain a + 4 trait bonus on saving throws made to resist the effects of being in hot conditions and a +1 trait bonus on saving throws against fire effects.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val desertNomadRegionalThuvia = TraitDef(
        id = "regional_desert_nomad_regional_thuvia",
        name = "Desert Nomad",
        category = TraitCategory.REGIONAL,
        description = "You gain a +4 trait bonus on any saving throws made to resist the effects of being in hot conditions, and a +1 trait bonus on all saving throws against fire effects.",
    )
    val destinedForGreatnessLargeCity = TraitDef(
        id = "regional_destined_for_greatness_large_city",
        name = "Destined For Greatness (Large City)",
        category = TraitCategory.REGIONAL,
        description = "You start with a kit worth no more than 300 gp, and the expendable contents of the kit are automatically restored to their original capacity at no cost to you whenever you enter a settlement with a population of at least 2,500.",
        source = "Pathfinder Player Companion: Dungeoneer’s Handbook",
    )
    val devoteeOfTheHolyPropheciesRegional = TraitDef(
        id = "regional_devotee_of_the_holy_prophecies_regional",
        name = "Devotee of the Holy Prophecies",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Appraise checks, and a +1 trait bonus on Bluff checks when trying to make a deal with nonbelievers.",
    )
    val underbridgeDweller = TraitDef(
        id = "regional_underbridge_dweller",
        name = "Dim Seer",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on Perception checks in dim light, and Perception is always a class skill for you.",
    )
    val jungleDiplomatTheValashmaiJungle = TraitDef(
        id = "regional_jungle_diplomat_the_valashmai_jungle",
        name = "Diplomat",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Diplomacy and Sense Motive checks.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val disbelieverRegional = TraitDef(
        id = "regional_disbeliever_regional",
        name = "Disbeliever",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on saving throws against divine spells, but you must make a saving throw even when that magic is beneficial to you.",
    )
    val passionateBelieverPoLi = TraitDef(
        id = "regional_passionate_believer_po_li",
        name = "Disbeliever",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on saving throws against divine spells.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val discerningBeliefsZiHa = TraitDef(
        id = "regional_discerning_beliefs_zi_ha",
        name = "Discerning Beliefs",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on saving throws to disbelieve illusions.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val diseaseResistant = TraitDef(
        id = "regional_disease_resistant",
        name = "Disease Resistant",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +1 trait bonus on saving throws against curses and diseases, including magical diseases.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val oaganDiverRegionalTheSoddenLands = TraitDef(
        id = "regional_oagan_diver_regional_the_sodden_lands",
        name = "Diver",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Swim checks, and Swim is always a class skill for you.",
    )
    val divineDeceiverRegional = TraitDef(
        id = "regional_divine_deceiver_regional",
        name = "Divine Deceiver",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Once per day as a full-round action , you can sacrifice a prepared arcane spell or spell slot to manifest healing magic. This acts as cure light wounds , except you heal 1d6 points of damage per level of the spell or spell slot sacrificed (maximum 5d6) and the hit points healed are temporary (lasting 1 hour).",
    )
    val dominatorRegional = TraitDef(
        id = "regional_dominator_regional",
        name = "Dominator",
        category = TraitCategory.REGIONAL,
        description = "You receive a +2 trait bonus on all attempts to demoralize an opponent in combat using the Intimidate skill.",
    )
    val draconicVigil = TraitDef(
        id = "regional_draconic_vigil",
        name = "Draconic Vigil",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 bonus on initiative rolls when entering combat against creatures of the dragon type or humanoids of the orc subtype.",
        source = "Pathfinder Player Companion: Dragonslayer’s Handbook",
    )
    val dreadfulForethoughtRegional = TraitDef(
        id = "regional_dreadful_forethought_regional",
        name = "Dreadful Forethought",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge (nobility) and Knowledge (planes) checks.",
        source = "Pathfinder Player Companion: Demon Hunter’s Handbook",
    )
    val dungeonDwellerAnySubterraneanDungeon = TraitDef(
        id = "regional_dungeon_dweller_any_subterranean_dungeon",
        name = "Dungeon Dweller (Any Subterranean Dungeon)",
        category = TraitCategory.REGIONAL,
        description = "You start with one additional language chosen from the following list: Aklo, Dark Folk, Draconic, Goblin, Necril, Orc, or Undercommon. In addition, whenever you must attempt a Survival check to avoid getting lost in a dungeon, you may roll the check twice and take the better result.",
        source = "Pathfinder Player Companion: Dungeoneer’s Handbook",
    )
    val traitRegionalDuskwalkerAgent = TraitDef(
        id = "regional_trait_regional_duskwalker_agent",
        name = "Dusk Agent",
        category = TraitCategory.REGIONAL,
        description = "You have quite a bit more spending cash than most others of your age as a result, and start with twice the normal amount of starting gold.",
    )
    val duskDancer = TraitDef(
        id = "regional_dusk_dancer",
        name = "Dusk Dancer",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on Reflex saves in dim light or darkness.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val elementalEndowmentRegional = TraitDef(
        id = "regional_elemental_endowment_regional",
        name = "Elemental Endowment",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : As an immediate action , once per day when you cast a spell with the air, earth, fire, or water descriptor, you can gain a number of temporary hit points equal to the spell’s level. This effect lasts for 1 minute.",
        source = "Pathfinder Player Companion: Champions of Balance",
    )
    val elementalPupilRegionalQadira = TraitDef(
        id = "regional_elemental_pupil_regional_qadira",
        name = "Elemental Pupil",
        category = TraitCategory.REGIONAL,
        description = "Choose one of the following energy types: acid, cold, electricity, or fire. When casting a spell of 1st level or higher that deals damage of your chosen energy type, the spell deals 1 extra point of damage of this type.",
        source = "Pathfinder Companion: Qadira, Gateway to the East",
    )
    val elvenBitternessRegional = TraitDef(
        id = "regional_elven_bitterness_regional",
        name = "Elven Bitterness",
        category = TraitCategory.REGIONAL,
        description = "When you cast an enchantment spell on a chaotic evil outsider , the DC of that spell is increased by 2.",
        source = "Pathfinder Player Companion: Demon Hunter’s Handbook",
    )
    val emissaryKaerMaga = TraitDef(
        id = "regional_emissary_kaer_maga",
        name = "Emissary",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on Diplomacy checks when dealing with aberrations , monstrous humanoids , undead , and creatures with the giant subtype.",
    )
    val enemyOfTheDeadRegional = TraitDef(
        id = "regional_enemy_of_the_dead_regional",
        name = "Enemy of the Dead",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on saving throws against any spells or spell-like abilities from an undead creature.",
    )
    val engineerRegional = TraitDef(
        id = "regional_engineer_regional",
        name = "Engineer (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : When you’re wielding a broken early firearm , the amount your misfire value increases by is reduced by 1.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val equalityForAll = TraitDef(
        id = "regional_equality_for_all",
        name = "Equality for All",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus to your CMB and your CMD when facing opponents who are at least two sizes larger than you.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val evidentSupporterRegional = TraitDef(
        id = "regional_evident_supporter_regional",
        name = "Evident Supporter",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : The Sense Motive DC needed for a city guard, a politician, or other governmental functionary in a large town or larger settlement to gain a hunch about your trustworthiness is 25 (instead of 20). On a failed check, you’re seen as trustworthy regardless of the situation.",
        source = "Pathfinder Player Companion: Champions of Balance",
    )
    val exhibitionFighterRegionalTrait = TraitDef(
        id = "regional_exhibition_fighter_regional_trait",
        name = "Exhibition Fighter (Regional Trait)",
        category = TraitCategory.REGIONAL,
        description = "You fight at your best in martial arts tournaments. While others may attempt to cheat or chafe against the constraints placed upon them, you thrive under such limitations.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val exiledScholar = TraitDef(
        id = "regional_exiled_scholar",
        name = "Exiled Scholar",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Knowledge (arcana) and (religion) checks. In addition, choose one Knowledge skill; you can attempt untrained checks with this skill as long as the DC is lower than 15.",
        source = "Pathfinder Player Companion: Undead Slayer's Handbook",
    )
    val expertSmugglerRegional = TraitDef(
        id = "regional_expert_smuggler_regional",
        name = "Expert Smuggler",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Other creatures never gain the +4 bonus on their Perception checks (opposed by your Sleight of Hand check) while frisking you.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val eyeOfTheFalcon = TraitDef(
        id = "regional_eye_of_the_falcon",
        name = "Eye of the Falcon",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on saving throws against illusion ( phantasm ) spells and a +1 trait bonus on Sense Motive checks to know when you are being lied to, so long as you are face to face with the speaker in question.",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val famedPerformer = TraitDef(
        id = "regional_famed_performer",
        name = "Famed Performer",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Once per day when you start a bardic performance , you can increase the DC of the saving throw to resist your performance’s effects by 1. This effect lasts until you switch performances or end your performance.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val feyWise = TraitDef(
        id = "regional_fey_wise",
        name = "Fey-Wise",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +1 trait bonus on saving throws against the spell-like and supernatural abilities of fey and a +1 trait bonus on Sense Motive checks against fey .",
        source = "Pathfinder Player Companion: People of the River",
    )
    val fieryDominancePlaneOfFire = TraitDef(
        id = "regional_fiery_dominance_plane_of_fire",
        name = "Fiery Dominance (Plane of Fire)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +1 trait bonus on Intimidate checks against humanoids of a subtype different from your own (or all non- human humanoids , if you are not a humanoid ), and the DC for such creatures to demoralize you with Intimidate is 2 higher than usual.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val fixer = TraitDef(
        id = "regional_fixer",
        name = "Fixer",
        category = TraitCategory.REGIONAL,
        description = "Once per day, you can tinker with a broken object to allow anyone who uses it to ignore the penalties for its broken condition for 24 hours (this does not affect the object’s hit points ). At the end of this time, it regains the broken condition (but you can use this trait on it over and over again).",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val flotsamCoastline = TraitDef(
        id = "regional_flotsam_coastline",
        name = "Flotsam (Coastline)",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 bonus on Reflex saves against spells and effects with the fire descriptor .",
        source = "Pathfinder Player Companion: Dragonslayer’s Handbook",
    )
    val footstepsOfTheNorthRegional = TraitDef(
        id = "regional_footsteps_of_the_north_regional",
        name = "Footsteps of the North (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Fortitude saving throws to resist the effects of cold weather. Survival is a class skill for you, and you gain a bonus language native to northern people.",
        source = "Pathfinder Player Companion: Merchant’s Manifest",
    )
    val forbiddenKnowledge = TraitDef(
        id = "regional_forbidden_knowledge",
        name = "Forbidden Knowledge",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Anytime you would roll a Knowledge (planes) check, you may roll a Knowledge (history) or Knowledge (religion) check instead.",
        source = "Pathfinder Player Companion: Undead Slayer’s Handbook",
    )
    val freePeopleRegional = TraitDef(
        id = "regional_free_people_regional",
        name = "Free People (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Sense Motive checks and on Will saves against mind-affecting effects.",
        source = "Pathfinder Player Companion: Heroes from the Fringe",
    )
    val freedSlaveKatapesh = TraitDef(
        id = "regional_freed_slave_katapesh",
        name = "Freed Slave",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Fortitude saves.",
    )
    val freedSlaveRegional = TraitDef(
        id = "regional_freed_slave_regional",
        name = "Freed Slave",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Will saves.",
    )
    val freedomFighterRegional = TraitDef(
        id = "regional_freedom_fighter_regional",
        name = "Freedom Fighter",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on attack and damage rolls against slavers or any creature holding someone against their will.",
    )
    val freedomFighterShokuro = TraitDef(
        id = "regional_freedom_fighter_shokuro",
        name = "Freedom Fighter",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on attacks made with improvised weapons. If you do not possess the Catch Off-Guard or Throw Anything feats, you still take penalties on these attack rolls as normal.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val friendOfTheDeadRegional = TraitDef(
        id = "regional_friend_of_the_dead_regional",
        name = "Friend of the Dead",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on Diplomacy checks against sentient undead .",
    )
    val friendOfTheFeyRegionalLandsOfTheLinnormKings = TraitDef(
        id = "regional_friend_of_the_fey_regional_lands_of_the_linnorm_kings",
        name = "Friend of the Fey",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on Diplomacy checks against fey creatures.",
    )
    val frontierForged = TraitDef(
        id = "regional_frontier_forged",
        name = "Frontier-Forged (Any Frontier Area)",
        category = TraitCategory.REGIONAL,
        description = "You receive a +1 trait bonus on Perception checks and a +1 bonus on Survival checks made to get along in the wild.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val frostbornDwarfRegionalTrait = TraitDef(
        id = "regional_frostborn_dwarf_regional_trait",
        name = "Frostborn",
        category = TraitCategory.REGIONAL,
        description = "You gain a +4 trait bonus on any savings throws made to resist the effects of cold environments, as well as a +1 trait bonus on all saving throws against cold effects.",
    )
    val fruitMerchantRegionJungle = TraitDef(
        id = "regional_fruit_merchant_region_jungle",
        name = "Fruit Merchant (Region, Jungle)",
        category = TraitCategory.REGIONAL,
        description = "When bartering for mundane items like food, water, and clothing, you can purchase supplies for 10% less and sell them for 10% more.",
    )
    val gallantImposter = TraitDef(
        id = "regional_gallant_imposter",
        name = "Gallant Imposter",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge (nobility) and Knowledge (religion) checks. In addition, you gain a +2 trait bonus on both Disguise and Bluff checks while attempting to impersonate a knight.",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val dumpSalvager = TraitDef(
        id = "regional_dump_salvager",
        name = "Garbage Picker",
        category = TraitCategory.REGIONAL,
        description = "You gain a +3 trait bonus on Perception checks to search for concealed items.",
        source = "Pathfinder Chronicles – Cheliax: Empire of Devils",
    )
    val kyoninGatekeeperKyonin = TraitDef(
        id = "regional_kyonin_gatekeeper_kyonin",
        name = "Gate Keeper (Elf)",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Spellcraft checks to identify teleportation magic and a +1 trait bonus to caster level checks when casting teleportation spells. You know the proper commands to operate a particular elf gate (most likely an often used elf gate, but at the GM’s discretion it may be a less popular or out-of-the-way elf gate).",
    )
    val genieCallerRegionalQadira = TraitDef(
        id = "regional_genie_caller_regional_qadira",
        name = "Genie-Caller",
        category = TraitCategory.REGIONAL,
        description = "Once per day, you may cast one conjuration (summoning) spell as if your caster level were 2 higher than normal.",
    )
    val ghostSurvivor = TraitDef(
        id = "regional_ghost_survivor",
        name = "Ghost Survivor",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Knowledge (religion) checks to identify incorporeal undead and a +2 trait bonus on Fortitude saving throws against effects that inflict negative levels .",
        source = "Pathfinder Player Companion: Undead Slayer's Handbook",
    )
    val ghoulishAffinity = TraitDef(
        id = "regional_ghoulish_affinity",
        name = "Ghoulish Affinity",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Perception checks to notice undead disguised as living creatures, and a +2 trait bonus on Fortitude saves against diseases and poisons inflicted by undead .",
        source = "Pathfinder Player Companion: Undead Slayer’s Handbook",
    )
    val gladiatorialAlumnus = TraitDef(
        id = "regional_gladiatorial_alumnus",
        name = "Gladiatorial Alumnus",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +1 trait bonus on performance combat checks and a +1 trait bonus on combat maneuver checks to perform the selected maneuver.",
        source = "Pathfinder Player Companion: People of the River",
    )
    val gloryOfOldDwarfRegionalTrait = TraitDef(
        id = "regional_glory_of_old_dwarf_regional_trait",
        name = "Glory of Old (Dwarf)",
        category = TraitCategory.REGIONAL,
        description = "You receive a +1 trait bonus on saving throws against spells, spell-like abilities, and poison.",
    )
    val gravelwalkerUsuallyUnderWarmMountains = TraitDef(
        id = "regional_gravelwalker_usually_under_warm_mountains",
        name = "Gravelwalker (Usually Under Warm Mountains)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You can move normally through such obstructed spaces, and can run or charge though them with a successful Acrobatics check.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val merchantOfKatheerQadiraRegionalTrait = TraitDef(
        id = "regional_merchant_of_katheer_qadira_regional_trait",
        name = "Great Market Merchant",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus to Appraise checks, and Appraise is always a class skill for you.",
    )
    val gritGogglesUsuallyUnderDeserts = TraitDef(
        id = "regional_grit_goggles_usually_under_deserts",
        name = "Grit Goggles (Usually Under Deserts)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +2 trait bonus against being blinded by foreign objects (such as from a Dirty Trick combat maneuver ) and you halve any reductions in visibility from the environment (such as from certain storms) and their corresponding penalties. For example, if you were in a sandstorm that normally reduces visibility to 25 feet and imparts a –4 penalty on Perception checks, you reduce visibility to 50 feet and take only a –2 penalty on Perception checks.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val militiaAmanandar = TraitDef(
        id = "regional_militia_amanandar",
        name = "Group Fighter",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on attacks made while flanking an opponent.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val guerillaDtangMa = TraitDef(
        id = "regional_guerilla_dtang_ma",
        name = "Guerilla",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge (nature) checks as well as Survival checks made in the rainforest. One of these skills becomes a class skill for you.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val guideOfTheStreetsRegional = TraitDef(
        id = "regional_guide_of_the_streets_regional",
        name = "Guide of the Streets",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Initiative checks and Knowledge (local) checks.",
    )
    val heartOfClayLingshen = TraitDef(
        id = "regional_heart_of_clay_lingshen",
        name = "Heart of Clay",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Fortitude saves.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val heavenlyTouchTianjing = TraitDef(
        id = "regional_heavenly_touch_tianjing",
        name = "Heavenly Touch",
        category = TraitCategory.REGIONAL,
        description = "At will, you can touch a dying creature to stabilize it as a standard action .",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val quainMartialArtistQuain = TraitDef(
        id = "regional_quain_martial_artist_quain",
        name = "Heavy Hitter",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on damage rolls made with unarmed attacks.",
    )
    val highlanderHillsOrMountains = TraitDef(
        id = "regional_highlander_hills_or_mountains",
        name = "Highlander (Hills or Mountains)",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Stealth checks, and Stealth is always a class skill for you. This trait bonus increases to +2 in hilly or rocky areas.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val hobgoblinSlayer = TraitDef(
        id = "regional_hobgoblin_slayer",
        name = "Hobgoblin Slayer",
        category = TraitCategory.REGIONAL,
        description = "Whenever you’re within 60 feet of an enemy hobgoblin , you gain a +1 trait bonus on all weapon damage rolls.",
    )
    val holyTattoo = TraitDef(
        id = "regional_holy_tattoo",
        name = "Holy Tattoo",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Your holy symbol tattoo functions in all ways as a holy symbol . When you use your holy symbol tattoo to keep a vampire at bay, the DC for the vampire to overcome its revulsion is 28 (rather than the normal 25).",
        source = "Pathfinder Player Companion: Undead Slayer’s Handbook",
    )
    val honeyedTongueAmanandar = TraitDef(
        id = "regional_honeyed_tongue_amanandar",
        name = "Honeyed Tongue",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Diplomacy checks, and Diplomacy becomes a class skill for you.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val humbleBeginningsVarisiaSmallerSettlements = TraitDef(
        id = "regional_humble_beginnings_varisia_smaller_settlements",
        name = "Humble Beginnings",
        category = TraitCategory.REGIONAL,
        description = "Choose one of the following: boot, bucket, frying pan, mug, rolling pin, spade, or stool. You are treated as having the Catch Off-Guard feat when wielding the chosen item. (These items should all be considered improvised melee weapons that deal 1d4 points of bludgeoning damage.)",
    )
    val whisperWoodsHunter = TraitDef(
        id = "regional_whisper_woods_hunter",
        name = "Hunter of Outsiders",
        category = TraitCategory.REGIONAL,
        description = "Join Our Discord!",
        source = "Pathfinder Chronicles – Cheliax: Empire of Devils",
    )
    val imperialSoldierRegionalMolthune = TraitDef(
        id = "regional_imperial_soldier_regional_molthune",
        name = "Imperial Soldier",
        category = TraitCategory.REGIONAL,
        description = "Choose one of the following skills: Heal , Intimidate , or Ride .",
    )
    val inspiringSpeakerRegionalGalt = TraitDef(
        id = "regional_inspiring_speaker_regional_galt",
        name = "Inspiring Speaker",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Bluff and Diplomacy checks when addressing crowds of 10 people or more.",
    )
    val instigatorOfRebellionMinkai = TraitDef(
        id = "regional_instigator_of_rebellion_minkai",
        name = "Instigator of Rebellion",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Diplomacy and Intimidate checks.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val ironLungsUsuallyUnderMarshlands = TraitDef(
        id = "regional_iron_lungs_usually_under_marshlands",
        name = "Iron Lungs (Usually Under Marshlands)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You can hold your breath for twice as long and gain a +2 trait bonus on saving throws against the effects of inhaled poisons.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val ironMind = TraitDef(
        id = "regional_iron_mind",
        name = "Iron Mind",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on saving throws against spells and effects that would reduce your Intelligence score or cause you to forget something.",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val jungleGuideRegionalSargava = TraitDef(
        id = "regional_jungle_guide_regional_sargava",
        name = "Jungle Guide",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Handle Animal checks, and a +1 trait bonus on Survival checks in jungle terrain. One of these skills is a class skill for you.",
    )
    val jungleWalkerRegional = TraitDef(
        id = "regional_jungle_walker_regional",
        name = "Jungle Walker",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on Survival checks in jungle terrain.",
    )
    val justiciarRegional = TraitDef(
        id = "regional_justiciar_regional",
        name = "Justiciar",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Diplomacy and Knowledge (local) checks to settle disputes or arbitrate laws. Once per day if you succeed at an Intimidate check to demoralize a foe who has repudiated or ignored a pronounced judgment you’ve made, you may choose to cause the creature to be sickened instead of shaken . The duration of the effect remains the same.",
        source = "Pathfinder Player Companion: Champions of Balance",
    )
    val kamiTalkerTheForestOfSpirits = TraitDef(
        id = "regional_kami_talker_the_forest_of_spirits",
        name = "Kami Talker",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on Diplomacy and Intimidate checks made against outsiders that have the native subtype.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val keeperOfTheVeilRegionalQadira = TraitDef(
        id = "regional_keeper_of_the_veil_regional_qadira",
        name = "Keeper of the Veil",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 competence bonus on Bluff and Disguise checks, and one of these skills (your choice) is always a class skill for you.",
        source = "Pathfinder Companion: Qadira, Gateway to the East",
    )
    val lairSnakeDragonSLair = TraitDef(
        id = "regional_lair_snake_dragon_s_lair",
        name = "Lair Snake (Dragon’s Lair)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Appraise checks, and your starting wealth increases by 200 gp.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val languageScholarRegional = TraitDef(
        id = "regional_language_scholar_regional",
        name = "Language Scholar (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain an ancient language as a bonus language, and you gain a +2 trait bonus on Appraise and Use Magic Device checks when attempting to identify or use artifacts.",
        source = "Pathfinder Player Companion: Heroes from the Fringe",
    )
    val ustalavicNobleRegionalUstalav = TraitDef(
        id = "regional_ustalavic_noble_regional_ustalav",
        name = "Lesser Noble",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Diplomacy and Knowledge (nobility) checks. In addition, your starting money is increased by 100 gp— your “birthright,” such as it is.",
    )
    val lightSleeper = TraitDef(
        id = "regional_light_sleeper",
        name = "Light Sleeper",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You need to sleep only 4 hours to get a full night’s rest (restoring 1 hit point per character level). You do not receive extra benefits for sleeping additional hours, and you must still rest for 24 hours to receive the benefits of complete bed rest.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val riderOfPareshRegionalQadira = TraitDef(
        id = "regional_rider_of_paresh_regional_qadira",
        name = "Lightning Rider",
        category = TraitCategory.REGIONAL,
        description = "When mounted and making a charge , your mount’s speed is increased by 10 feet. You must have the Mounted Combat feat to take this trait.",
    )
    val liquidHealingRegional = TraitDef(
        id = "regional_liquid_healing_regional",
        name = "Liquid Healing (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Whenever you consume a potion that heals any number of hit points , you heal 2 additional hit points .",
    )
    val localKnowItAllVarisia = TraitDef(
        id = "regional_local_know_it_all_varisia",
        name = "Local Know-It-All",
        category = TraitCategory.REGIONAL,
        description = "Choose a community that you’ve lived in for at least 5 years. You gain a +2 trait bonus on Knowledge (local) checks related to that community.",
    )
    val logRoller = TraitDef(
        id = "regional_log_roller",
        name = "Log Roller (Forest)",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Acrobatics checks and a +1 trait bonus to your CMB when attempting to resist trip attacks.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val roofRacerKorvosa = TraitDef(
        id = "regional_roof_racer_korvosa",
        name = "Long Jumper",
        category = TraitCategory.REGIONAL,
        description = "When using the Acrobatics skill to make a long jump, you treat the DC of the skill check as if the distance being jumped were 5 feet shorter than it actually is.",
    )
    val lostRoleModelSettlementNearAFamousDungeon = TraitDef(
        id = "regional_lost_role_model_settlement_near_a_famous_dungeon",
        name = "Lost Role Model (Settlement Near A Famous Dungeon)",
        category = TraitCategory.REGIONAL,
        description = "On the last day you ever saw your hero, the adventurer gave you a unique dungeon guide worth no more than 750 gp and with an accuracy modifier of no greater than +2.",
        source = "Pathfinder Player Companion: Dungeoneer’s Handbook",
    )
    val winnerSLuckRiddleport = TraitDef(
        id = "regional_winner_s_luck_riddleport",
        name = "Lucky Turnabout",
        category = TraitCategory.REGIONAL,
        description = "Whenever you succeed at a Reflex saving throw, you may draw a weapon as an immediate action , or a hidden weapon as a move action .",
    )
    val mammothMasterRegionalRealmOfTheMammothLords = TraitDef(
        id = "regional_mammoth_master_regional_realm_of_the_mammoth_lords",
        name = "Mammoth Master",
        category = TraitCategory.REGIONAL,
        description = "You gain a +4 trait bonus on Handle Animal checks related to these creatures.",
    )
    val iadaranIllusionistRegionalKyonin = TraitDef(
        id = "regional_iadaran_illusionist_regional_kyonin",
        name = "Master Illusionist",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on caster level checks with illusion spells and a +1 trait bonus on Will saves to disbelieve illusions.",
    )
    val masterOfPeaksTheWallOfHeaven = TraitDef(
        id = "regional_master_of_peaks_the_wall_of_heaven",
        name = "Master of Peaks",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on Fortitude saving throws made against the effects of cold dangers and altitude sickness.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val mechanicalExpertiseRegional = TraitDef(
        id = "regional_mechanical_expertise_regional",
        name = "Mechanical Expertise (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Select one of the following skills: Craft (any), Disable Device , or Knowledge (engineering). You gain a +1 trait bonus on checks with that skill, and it is always a class skill for you.",
        source = "Pathfinder Player Companion: Heroes from the Fringe",
    )
    val merchantSChildRegionalKatapesh = TraitDef(
        id = "regional_merchant_s_child_regional_katapesh",
        name = "Merchant’s Child",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Appraise checks, and Appraise is always a class skill for you.",
    )
    val metamagicMaster = TraitDef(
        id = "regional_metamagic_master",
        name = "Metamagic Master",
        category = TraitCategory.REGIONAL,
        description = "A spell of 3rd level or below. When you use the chosen spell with a metamagic feat , it uses up a spell slot one level lower than it normally would.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val nirmathiMilitiaRegionalNirmathas = TraitDef(
        id = "regional_nirmathi_militia_regional_nirmathas",
        name = "Militia",
        category = TraitCategory.REGIONAL,
        description = "Select one of the following skills: Profession (soldier), Ride , or Survival .",
    )
    val militiaVeteran = TraitDef(
        id = "regional_militia_veteran",
        name = "Militia Veteran (Any Town or Village)",
        category = TraitCategory.REGIONAL,
        description = "Select one of the following skills: Profession (soldier), Ride , or Survival . You gain a +1 trait bonus on checks with that skill, and it is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val szaezanCragsMinerBachuan = TraitDef(
        id = "regional_szaezan_crags_miner_bachuan",
        name = "Miner",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Appraise checks, and Appraise becomes a class skill for you.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val mordantHeritageRegionalTheSteamingSea = TraitDef(
        id = "regional_mordant_heritage_regional_the_steaming_sea",
        name = "Mordant Heritage",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Swim checks and a +1 trait bonus on saving throws against enchantment effects.",
    )
    val mountainGuideRegionalFiveKingsMountains = TraitDef(
        id = "regional_mountain_guide_regional_five_kings_mountains",
        name = "Mountain Guide",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge (geography) and Survival checks when in mountainous areas, and Knowledge (geography) is always a class skill for you.",
    )
    val hwanArtistHwanggot = TraitDef(
        id = "regional_hwan_artist_hwanggot",
        name = "Natural Artist",
        category = TraitCategory.REGIONAL,
        description = "One Perform skill. You gain a +1 trait bonus on checks with the chosen performance skill, and it becomes a class skill for you.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val naturalClimber = TraitDef(
        id = "regional_natural_climber",
        name = "Natural Climber",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on Acrobatics and Climb checks while climbing trees.",
        source = "Pathfinder Player Companion: Goblins of Golarion",
    )
    val naturalistRegionalTrait = TraitDef(
        id = "regional_naturalist_regional_trait",
        name = "Naturalist (Regional Trait)",
        category = TraitCategory.REGIONAL,
        description = "Your ancestors taught you the importance of using what nature provides.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val trenchNavigatorXidao = TraitDef(
        id = "regional_trench_navigator_xidao",
        name = "Navigator",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge (geography) checks, and a +1 trait bonus on Profession (sailor) checks. One of these skills becomes a class skill for you.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val necrotoxinResistanceRegional = TraitDef(
        id = "regional_necrotoxin_resistance_regional",
        name = "Necrotoxin Resistance (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +3 trait bonus on saving throws against disease and poison abilities and effects inflicted by creatures of the undead type (such as ghoul fever or a vargouille’s poison ).",
    )
    val nobleRegional = TraitDef(
        id = "regional_noble_regional",
        name = "Noble",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge (nobility) and Sense Motive checks.",
    )
    val nobleInExile = TraitDef(
        id = "regional_noble_in_exile",
        name = "Noble-in-Exile",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +1 trait bonus on Diplomacy checks while interacting with aristocrats and nobles, and a +1 trait bonus on Intimidate checks while interacting with commoners.",
        source = "Pathfinder Player Companion: People of the River",
    )
    val numerologist = TraitDef(
        id = "regional_numerologist",
        name = "Numerologist",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Once per day, you can attempt a Perception check while studying a trap (a standard action ). The DC of this check is equal to the Disable Device DC of the trap – 5. If you succeed, you identify the DC necessary to disable the trap , as well as the DC of the Reflex save (if any) to avoid its effects.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val obsequiousMorselRegional = TraitDef(
        id = "regional_obsequious_morsel_regional",
        name = "Obsequious Morsel",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Once per day as a swift action , you can use sanctuary as a spell-like ability ( caster level = your highest caster level , or 1st if you have no caster level ), with a DC equal to 10 + 1/2 your caster level (minimum 0) + your Charisma modifier. Only undead must save to attack you (other creature types are not affected).",
        source = "Pathfinder Player Companion: Champions of Corruption",
    )
    val observantArcherAquaticOrigin = TraitDef(
        id = "regional_observant_archer_aquatic_origin",
        name = "Observant Archer (Aquatic origin)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +1 trait bonus on ranged attack rolls when your target is at least 10 feet above or below you.",
        source = "Pathfinder Player Companion: Heroes from the Fringe",
    )
    val offspringOfTheAscension = TraitDef(
        id = "regional_offspring_of_the_ascension",
        name = "Offspring of the Ascension",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +1 trait bonus on Will saves against fear effects. Any time you become confused , reduce the duration of the effect by a number of rounds equal to your Wisdom modifier to a minimum of 1 round of confusion).",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val onGuard = TraitDef(
        id = "regional_on_guard",
        name = "On Guard",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus to Initiative checks, and if you are able to act during the surprise round of an encounter, you can draw a weapon (but not a potion or magic item) as a free action during that round.",
        source = "Pathfinder Companion: Qadira, Gateway to the East",
    )
    val oneOnOneDuelist = TraitDef(
        id = "regional_one_on_one_duelist",
        name = "One-on-One Duelist",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +1 trait bonus on damage rolls when you are the only one threatening your opponent.",
        source = "Pathfinder Player Companion: People of the River",
    )
    val openMindedExplorerRegional = TraitDef(
        id = "regional_open_minded_explorer_regional",
        name = "Open-Minded Explorer",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Diplomacy checks. This bonus increases to +2 when you’re speaking the racial or ethnic language of the target creature.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val orcImpaler = TraitDef(
        id = "regional_orc_impaler",
        name = "Orc Impaler",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on rolls to confirm critical hits made as part of a charge. This bonus increases to +3 if the critical hit is made against a creature with the orc subtype.",
        source = "Pathfinder Player Companion: Knights of the Inner Sea",
    )
    val isgeriOrphanRegionalIsger = TraitDef(
        id = "regional_isgeri_orphan_regional_isger",
        name = "Orphan",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Fortitude saves.",
    )
    val palmPotionRegional = TraitDef(
        id = "regional_palm_potion_regional",
        name = "Palm Potion (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You have mastered these techniques; whenever you consume a potion, you can attempt a Sleight of Hand check with a +2 trait bonus opposed by onlookers’ Perception checks to hide the fact that you are drinking a potion (as if you were using Sleight of Hand to hide an object). The observer’s success doesn’t prevent you from drinking the potion , just from doing so unnoticed. This does not hide any visible effects that the potion might have on you, only the physical act of drinking the potion .",
    )
    val hermeanParagonRegionalTheSteamingSea = TraitDef(
        id = "regional_hermean_paragon_regional_the_steaming_sea",
        name = "Paragon of Speed",
        category = TraitCategory.REGIONAL,
        description = "You are quicker than normal members of your race, and gain a +2 trait bonus on Initiative checks.",
    )
    val pearlDiverXidao = TraitDef(
        id = "regional_pearl_diver_xidao",
        name = "Pearl Diver",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Appraise and Swim checks.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val perseveranceRegionalFiveKingsMountains = TraitDef(
        id = "regional_perseverance_regional_five_kings_mountains",
        name = "Perseverance",
        category = TraitCategory.REGIONAL,
        description = "When you have more than one Will saving throw to overcome an effect (such as from greater command or hold person , or by using the good fortune ability of the Luck domain), you receive a +3 trait bonus on the extra Will saves against that effect.",
    )
    val goblinPirate = TraitDef(
        id = "regional_goblin_pirate",
        name = "Pirate",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Profession (sailor) and Swim checks, and Swim is always a class skill for you. You might also have a peg leg or a hook for a hand, but that’s not so helpful.",
        source = "Pathfinder Player Companion: Goblins of Golarion",
    )
    val pirate = TraitDef(
        id = "regional_pirate",
        name = "Pirate",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge (geography) checks and Profession (sailor) checks, and one of these skills becomes a class skill for you.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val plainsman = TraitDef(
        id = "regional_plainsman",
        name = "Plainsman",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on all Knowledge (geography) and Survival checks regarding the plains.",
    )
    val planarHistorianPlaneOfWater = TraitDef(
        id = "regional_planar_historian_plane_of_water",
        name = "Planar Historian (Plane of Water)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +2 trait bonus on Knowledge (planes) checks to identify outsiders with the water subtype. In addition, you treat your caster level as 1 higher when casting conjuration ( summoning ) spells to summon outsiders with the water subtype.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val planarNegotiatorRegional = TraitDef(
        id = "regional_planar_negotiator_regional",
        name = "Planar Negotiator",
        category = TraitCategory.REGIONAL,
        description = "When dealing with an outsider within one step of your alignment , you gain a +1 trait bonus on Diplomacy and Sense Motive checks. Increase these bonuses to +2 if you and the outsider worship the same deity.",
        source = "Pathfinder Player Companion: Demon Hunter’s Handbook",
    )
    val planarScholarPlaneOfAir = TraitDef(
        id = "regional_planar_scholar_plane_of_air",
        name = "Planar Scholar (Plane of Air)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Knowledge (planes) checks and checks made with one other Knowledge skill of your choice. This bonus increases to +3 when used to identify a creature with the air subtype. Knowledge (planes) becomes a class skill for you, and your bonus language options at 1st level include Auran. This choice is in addition to the bonus languages available to the character because of her race.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val poisonConnoisseurRegional = TraitDef(
        id = "regional_poison_connoisseur_regional",
        name = "Poison Connoisseur (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +2 trait bonus on saving throws against ingested poisons. Additionally, you can cast detect poison as a spell-like ability once per day, using your character level as your caster level .",
    )
    val poisonedBladeResistanceRegional = TraitDef(
        id = "regional_poisoned_blade_resistance_regional",
        name = "Poisoned Blade Resistance (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Fortitude saving throws against injury poisons. Additionally, you are immune to one specific non-magical injury poison . You must choose this poison when you choose this trait and cannot change it.",
    )
    val pompAndPageantry = TraitDef(
        id = "regional_pomp_and_pageantry",
        name = "Pomp and Pageantry",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Acrobatics , Diplomacy , Handle Animal , Intimidate , Perform , and Ride checks with class skills if you spend twice as long as it normally takes to make that check.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val dtangMaBloodlineDtangMa = TraitDef(
        id = "regional_dtang_ma_bloodline_dtang_ma",
        name = "Powerful Bloodline",
        category = TraitCategory.REGIONAL,
        description = "One of the following sorcerer bloodlines : fey , maestro , starsoul , or stormborn . Once per day, you may use one of your bloodline powers as if your sorcerer level were 1 higher than normal. This trait does not give you access to bloodline powers whose level requirements you do not yet meet.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val precociousSpellcaster = TraitDef(
        id = "regional_precocious_spellcaster",
        name = "Precocious Spellcaster",
        category = TraitCategory.REGIONAL,
        description = "Before you even began your training as a spellcaster, you spent a great deal of time studying cantrips and simple spells on your own. Because of this, you developed some innate magical abilities without any outside guidance.",
        source = "Pathfinder Companion: Taldor, Echoes of Glory",
    )
    val privilegedSlaveKaoling = TraitDef(
        id = "regional_privileged_slave_kaoling",
        name = "Privileged Slave",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Bluff checks, and Bluff becomes a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "bluff")),
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val shenmenProspectorShenmen = TraitDef(
        id = "regional_shenmen_prospector_shenmen",
        name = "Prospector",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Appraise and Knowledge (dungeoneering) checks.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val purchasedLoyaltyRegional = TraitDef(
        id = "regional_purchased_loyalty_regional",
        name = "Purchased Loyalty",
        category = TraitCategory.REGIONAL,
        description = "Once per day, when protecting someone who has bought your services, you may roll twice when making a Will save against charm effects and take the better result.",
    )
    val pureLegionRecruit = TraitDef(
        id = "regional_pure_legion_recruit",
        name = "Pure Legion Recruit",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Perception checks to see through disguises and mundane attempts to conceal religious iconography or dress. You also gain a +2 trait bonus on Sense Motive checks to see through lies about a target’s religious beliefs and to understand secret messages relating to the gods.",
        source = "Pathfinder Player Companion: People of the Sands",
    )
    val quickImprovisation = TraitDef(
        id = "regional_quick_improvisation",
        name = "Quick Improvisation",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) Once per day after you attempt a Perform check and before the results of the roll are revealed by the GM, you can attempt a Bluff check and use the result of that check in place of your Perform check. You must use the result of that Bluff check, even if it is lower.",
        source = "Pathfinder Player Companion: People of the River",
    )
    val xaHoiSoldierXaHoi = TraitDef(
        id = "regional_xa_hoi_soldier_xa_hoi",
        name = "Quick Reactor",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Reflex saves.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val rabbleRebelGalt = TraitDef(
        id = "regional_rabble_rebel_galt",
        name = "Rabble Rebel",
        category = TraitCategory.REGIONAL,
        description = "If you have at least three allies threatening your opponent, you gain a +2 bonus on Bluff checks to feint him and a +2 bonus on Sleight of Hand checks against him.",
        source = "Pathfinder Player Companion: Halflings of Golarion",
    )
    val rancher = TraitDef(
        id = "regional_rancher",
        name = "Rancher",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +1 trait bonus on Handle Animal checks and Handle Animal is a class skill for you. Your animal companion or bonded mount gains a permanent +3 trait bonus to its maximum hit point total.",
        source = "Pathfinder Player Companion: People of the River",
    )
    val rebelLeaderShokuro = TraitDef(
        id = "regional_rebel_leader_shokuro",
        name = "Rebel Leader",
        category = TraitCategory.REGIONAL,
        description = "If you take the Leadership feat, you receive a +1 trait bonus to your Leadership score.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val acolyteOfRazmirRegionalRazmiran = TraitDef(
        id = "regional_acolyte_of_razmir_regional_razmiran",
        name = "Reformed Acolyte",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge (local) and Knowledge (religion) checks, and one of these skills is always a class skill for you.",
    )
    val regionalInfluenceVarisia = TraitDef(
        id = "regional_regional_influence_varisia",
        name = "Regional Influence",
        category = TraitCategory.REGIONAL,
        description = "Determine the city-state of which your home is a holding.",
    )
    val regionalRecluseVarisia = TraitDef(
        id = "regional_regional_recluse_varisia",
        name = "Regional Recluse",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Survival checks and one of the following benefits.",
    )
    val lingshenSFinestLingshen = TraitDef(
        id = "regional_lingshen_s_finest_lingshen",
        name = "Region’s Finest",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on all rolls to confirm critical hits.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val jungleResilienceNagajor = TraitDef(
        id = "regional_jungle_resilience_nagajor",
        name = "Resilient",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on Fortitude saves against poison effects.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val resoluteRegional = TraitDef(
        id = "regional_resolute_regional",
        name = "Resolute",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Will saves against mind-affecting effects, and on Fortitude saves against drugs or poisons.",
    )
    val resourcefulAlchemyRegional = TraitDef(
        id = "regional_resourceful_alchemy_regional",
        name = "Resourceful Alchemy (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Craft (alchemy) skill checks. This bonus increases to +3 when you are using Craft (alchemy) to craft an alchemical item.",
    )
    val resourcefulScavengerRegional = TraitDef(
        id = "regional_resourceful_scavenger_regional",
        name = "Resourceful Scavenger (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Perception checks when you search a location for valuables or resources. Appraise is always a class skill for you.",
        source = "Pathfinder Player Companion: Heroes from the Fringe",
    )
    val riceRunnerWanshou = TraitDef(
        id = "regional_rice_runner_wanshou",
        name = "Rice Runner",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Acrobatics checks, and Acrobatics becomes a class skill for you.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val riverRat = TraitDef(
        id = "regional_river_rat",
        name = "River Rat (Marsh or River)",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on damage rolls with a dagger and a +1 trait bonus on Swim checks. Swim is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val riverfolkRegionalRiverKingdoms = TraitDef(
        id = "regional_riverfolk_regional_river_kingdoms",
        name = "Riverfolk",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on Profession (sailor) checks and any skill checks involving rope use.",
    )
    val runawaySlaveRegional = TraitDef(
        id = "regional_runaway_slave_regional",
        name = "Runaway Slave",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on saves against fear effects and gain low-light vision 10 feet. If you already have low-light vision , its range extends by 10 feet.",
        source = "Pathfinder Player Companion: Demon Hunter’s Handbook",
    )
    val savageBreakerKorvosa = TraitDef(
        id = "regional_savage_breaker_korvosa",
        name = "Savage Breaker",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on combat maneuver checks made to sunder simple or primitive armor and weapons, or any other equipment the GM deems “barbarian-made.”",
    )
    val traitRegionalSavannahChild = TraitDef(
        id = "regional_trait_regional_savannah_child",
        name = "Savannah Child (Plains)",
        category = TraitCategory.REGIONAL,
        description = "Pick one of the following skills: Handle Animal , Knowledge (nature), or Ride . You gain a +1 trait bonus on checks with that skill, and it is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val seaSouled = TraitDef(
        id = "regional_sea_souled",
        name = "Sea-Souled (Coastline or Island)",
        category = TraitCategory.REGIONAL,
        description = "You receive a +1 trait bonus on Swim checks, and you can always take 10 while Swimming.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val seafarerRegional = TraitDef(
        id = "regional_seafarer_regional",
        name = "Seafarer",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge (nature) and Knowledge (geography) checks while on the ocean. You also gain a +1 trait bonus on Swim checks, and Swim is always a class skill for you.",
    )
    val seasonedClimberTheWallOfHeaven = TraitDef(
        id = "regional_seasoned_climber_the_wall_of_heaven",
        name = "Seasoned Climber",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Climb checks, and Climb becomes a class skill for you.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val secretCultistRegional = TraitDef(
        id = "regional_secret_cultist_regional",
        name = "Secret Cultist",
        category = TraitCategory.REGIONAL,
        description = "You gain a +5 trait bonus on Bluff checks to receive secret messages, and a +5 trait bonus on Sense Motive checks to intercept secret messages from others of your faith.",
    )
    val seekerOfPortals = TraitDef(
        id = "regional_seeker_of_portals",
        name = "Seeker of Portals",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +1 trait bonus on Knowledge (history) checks and Perception checks to notice secret doors, and Knowledge (history) becomes a class skill for you.",
        source = "Pathfinder Player Companion: People of the River",
    )
    val shadowcasterRegional = TraitDef(
        id = "regional_shadowcaster_regional",
        name = "Shadowcaster",
        category = TraitCategory.REGIONAL,
        description = "Choose one spell with the shadow descriptor—from this point on, whenever you cast this spell, its effect manifest at +1 caster level.",
    )
    val shadowsightRegional = TraitDef(
        id = "regional_shadowsight_regional",
        name = "Shadowsight",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : As a swift action once per day, your eyes can pierce the surrounding darkness—you gain the benefit of low-light vision for a number of rounds equal to your level.",
        source = "Pathfinder Player Companion: Champions of Corruption",
    )
    val sharpEyesRegionTundra = TraitDef(
        id = "regional_sharp_eyes_region_tundra",
        name = "Sharp Eyes (Region, Tundra)",
        category = TraitCategory.REGIONAL,
        description = "You are immune to the dazzled condition.",
    )
    val secretOfTheImpossibleKingdomRegionalJalmeray = TraitDef(
        id = "regional_secret_of_the_impossible_kingdom_regional_jalmeray",
        name = "Signature Spell",
        category = TraitCategory.REGIONAL,
        description = "Pick one spell when you choose this trait—from this point on, whenever you cast that spell, you do so at +1 caster level.",
    )
    val uskwoodHunterRegionalNidal = TraitDef(
        id = "regional_uskwood_hunter_regional_nidal",
        name = "Silent Hunter",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Stealth checks, and Stealth is always a class skill for you.",
    )
    val silvertonguedEunuchQuain = TraitDef(
        id = "regional_silvertongued_eunuch_quain",
        name = "Silvertongued",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge (nobility) and Diplomacy checks.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val skySpiritWorshiperShaguang = TraitDef(
        id = "regional_sky_spirit_worshiper_shaguang",
        name = "Sky Spirit Worshiper",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on saves against fear effects.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val skymetalAffinity = TraitDef(
        id = "regional_skymetal_affinity",
        name = "Skymetal Affinity",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +2 trait bonus on Fortitude saves against the negative effects of skymetals, as well as a +2 trait bonus on Craft checks made to create weapons or armor out of skymetals.",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val slayerOfTheDeep = TraitDef(
        id = "regional_slayer_of_the_deep",
        name = "Slayer of the Deep",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on damage rolls made against creatures of the aberration type.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val undermarketSmugglerGoka = TraitDef(
        id = "regional_undermarket_smuggler_goka",
        name = "Smuggler",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Bluff and Sleight of Hand checks.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val snakeBleederNagajor = TraitDef(
        id = "regional_snake_bleeder_nagajor",
        name = "Snake Bleeder",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on Craft (alchemy) checks when brewing poisons, and Craft (alchemy) becomes a class skill for you.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val snakeHandlerRegional = TraitDef(
        id = "regional_snake_handler_regional",
        name = "Snake Handler (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +2 bonus on Fortitude saves against poison . Handle Animal is always a class skill for you.",
        source = "Pathfinder Player Companion: Heroes from the Fringe",
    )
    val snowstrideUsuallyUnderColdMountains = TraitDef(
        id = "regional_snowstride_usually_under_cold_mountains",
        name = "Snowstride (Usually Under Cold Mountains)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Acrobatics checks made on slippery surfaces and enables you to trip or bull rush opponents two size categories larger than you instead of just one.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val soddenChildRegional = TraitDef(
        id = "regional_sodden_child_regional",
        name = "Sodden Child (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You move normally through shallow bogs (as long as the terrain hasn’t been magically manipulated) but are still affected by deep bogs as normal.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val soldierOfTheFaithRegionalRazmiran = TraitDef(
        id = "regional_soldier_of_the_faith_regional_razmiran",
        name = "Soldier of the Faith",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Intimidate checks, and Intimidate is always a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "intimidate")),
    )
    val solidarityCityOfBrass = TraitDef(
        id = "regional_solidarity_city_of_brass",
        name = "Solidarity (City of Brass)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) Any time you successfully use the aid another action to help an ally succeed at a Bluff or Escape Artist check, you add a +3 bonus to this check (rather than a +2 bonus).",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val sophisticatedCitizenRegional = TraitDef(
        id = "regional_sophisticated_citizen_regional",
        name = "Sophisticated Citizen (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Choose Knowledge (geography), Knowledge (local), or Sense Motive ; that skill is a class skill for you. In addition, you know one additional bonus language.",
        source = "Pathfinder Player Companion: Merchant’s Manifest",
    )
    val soundOfMindZiHa = TraitDef(
        id = "regional_sound_of_mind_zi_ha",
        name = "Sound of Mind",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on saving throws against mind-affecting effects.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val spellDuelProdigyRegional = TraitDef(
        id = "regional_spell_duel_prodigy_regional",
        name = "Spell Duel Prodigy",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +2 trait bonus on Spellcraft checks to identify a spell as it is being cast and on dispel checks to counterspell a spell.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val spellpiercerRegional = TraitDef(
        id = "regional_spellpiercer_regional",
        name = "Spellpiercer",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on concentration checks when spellcasting.",
    )
    val spiritualForesterTheForestOfSpirits = TraitDef(
        id = "regional_spiritual_forester_the_forest_of_spirits",
        name = "Spiritual Forester",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge (nature) and Knowledge (planes) checks, and one of these skills becomes a class skill for you.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val logRollerForest = TraitDef(
        id = "regional_log_roller_forest",
        name = "Stable",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Acrobatics checks and a +1 trait bonus to your CMB when attempting to resist trip attacks.",
        source = "Advanced Player’s Guide",
    )
    val starReaderRegional = TraitDef(
        id = "regional_star_reader_regional",
        name = "Star Reader (Regional)",
        category = TraitCategory.REGIONAL,
        description = "While under starlight, the caster level of all your divination spells is increased by 1. If the target of your spell is a demon , the caster level is increased by 2.",
        source = "Pathfinder Player Companion: Demon Hunter’s Handbook",
    )
    val stargazerRegionalTrait = TraitDef(
        id = "regional_stargazer_regional_trait",
        name = "Stargazer (Regional Trait)",
        category = TraitCategory.REGIONAL,
        description = "Having spent your youth staring at the night sky, you gain a +1 trait bonus on Knowledge (arcana) and Knowledge (nature) checks. One of these skills becomes a class skill for you.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val stormHunterHongal = TraitDef(
        id = "regional_storm_hunter_hongal",
        name = "Storm Hunter",
        category = TraitCategory.REGIONAL,
        description = "When fighting in windy weather, you treat the wind category as one level lower for the purposes of determining penalties on ranged attacks made with normal weapons.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val stormPilot = TraitDef(
        id = "regional_storm_pilot",
        name = "Storm Pilot",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +2 trait bonus on Profession (sailor) checks, and you treat the wind force of environmental wind effects (see Table: Wind Effects) as one step less powerful for the purposes of determining any penalties on ranged attacks and Fly checks as well as whether you would be checked or blown away.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val stormrunnerRegional = TraitDef(
        id = "regional_stormrunner_regional",
        name = "Stormrunner",
        category = TraitCategory.REGIONAL,
        description = "You’re accustomed to the pitch and yaw of sailing vessels, even in a storm, and gain a +2 trait bonus on Acrobatics checks to keep your footing on uneven ground or unsteady surfaces.",
    )
    val streamNomadUsuallyUnderRivers = TraitDef(
        id = "regional_stream_nomad_usually_under_rivers",
        name = "Stream Nomad (Usually Under Rivers)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Swim checks, and Swim is always a class skill for you. You increase the speed of any raft, barge, keelboat, or rowboat you pilot by 4 miles per day (1/2 mile per hour).",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val strongStomachRegionSwamp = TraitDef(
        id = "regional_strong_stomach_region_swamp",
        name = "Strong Stomach (Region, Swamp)",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on saving throws against poison , and you can safely eat raw fish and game without any effort spent cooking or cleaning them.",
    )
    val suckInYourGutAny = TraitDef(
        id = "regional_suck_in_your_gut_any",
        name = "Suck In Your Gut (Any)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You’re able to move normally when squeezing and take only a –2 penalty on attack rolls and to AC.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val sunOrchidHarvesterGrasslands = TraitDef(
        id = "regional_sun_orchid_harvester_grasslands",
        name = "Sun Orchid Harvester (Grasslands)",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 bonus on Knowledge (nature) and Survival checks made in desert environments.",
        source = "Pathfinder Player Companion: Dragonslayer’s Handbook",
    )
    val superstitiousRegionalRealmOfTheMammothLords = TraitDef(
        id = "regional_superstitious_regional_realm_of_the_mammoth_lords",
        name = "Superstitious",
        category = TraitCategory.REGIONAL,
        description = "As long as you do not possess any levels in a class that grants arcane spellcasting power, you gain a +1 trait bonus on all saving throws against arcane spells.",
    )
    val superstitiousWardRegionalUstalav = TraitDef(
        id = "regional_superstitious_ward_regional_ustalav",
        name = "Superstitious Ward",
        category = TraitCategory.REGIONAL,
        description = "You may cast disrupt undead once per day as a spell-like ability . This is cast at your highest caster level gained; if you have no caster level, it functions at CL 1st.",
    )
    val surefootedAscentRegionHillOrMountain = TraitDef(
        id = "regional_surefooted_ascent_region_hill_or_mountain",
        name = "Surefooted Ascent (Region, Hill or Mountain)",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Acrobatics and Climb checks.",
    )
    val surfaceStranger = TraitDef(
        id = "regional_surface_stranger",
        name = "Surface Stranger (Underground)",
        category = TraitCategory.REGIONAL,
        description = "Your miss chance for concealment or total concealment due to either mundane or magical darkness decreases by 10%. You are dazzled for 1 round when you are suddenly exposed to bright light.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val bellflowertiller = TraitDef(
        id = "regional_bellflowertiller",
        name = "Survivalist",
        category = TraitCategory.REGIONAL,
        description = "You gain a +5 trait bonus on all Survival skill checks made to get along in the wild, travel in severe weather, keep from getting lost, or predict the weather.",
    )
    val manaWastesSurvivalistRegionalManaWastes = TraitDef(
        id = "regional_mana_wastes_survivalist_regional_mana_wastes",
        name = "Survivalist",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Fortitude saves.",
    )
    val survivor = TraitDef(
        id = "regional_survivor",
        name = "Survivor",
        category = TraitCategory.REGIONAL,
        description = "Years of living in violent squalor have sharpened your senses and given you an ardent distrust of humanity.",
        source = "Pathfinder Companion: Taldor, Echoes of Glory",
    )
    val swampRebelWanshou = TraitDef(
        id = "regional_swamp_rebel_wanshou",
        name = "Swamp Rebel",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on Stealth checks in swampy terrain, and Stealth becomes a class skill for you.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val swampSurvivorMarshlands = TraitDef(
        id = "regional_swamp_survivor_marshlands",
        name = "Swamp Survivor (Marshlands)",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 bonus on Survival checks to find fresh water, and magical liquids in your possession gain a +2 bonus on Will saves to avoid being corrupted or otherwise spoiled.",
        source = "Pathfinder Player Companion: Dragonslayer’s Handbook",
    )
    val swordlordSPageRegional = TraitDef(
        id = "regional_swordlord_s_page_regional",
        name = "Swordsman’s Page",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 attack bonus to confirm critical hits when using an edged weapon you are proficient with.",
    )
    val talentedBlacksmith = TraitDef(
        id = "regional_talented_blacksmith",
        name = "Talented Blacksmith",
        category = TraitCategory.REGIONAL,
        description = "Either Craft (armor) or Craft (weapons). You gain a +1 trait bonus on the chosen skill, and it becomes a class skill for you.",
    )
    val tangleGuerrillaRegional = TraitDef(
        id = "regional_tangle_guerrilla_regional",
        name = "Tangle Guerrilla (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You can use this trap once per day within a forest. The DC for your trap is equal to 10 + half your character level + your Wisdom modifier (minimum +0), and it lasts for 1 day. If you are not a ranger , you can set only extraordinary traps with this feat; like all extraordinary ranger traps, this decreases the trap DC by 2.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val varisianWandererRegionalVarisia = TraitDef(
        id = "regional_varisian_wanderer_regional_varisia",
        name = "Tattooed Wanderer",
        category = TraitCategory.REGIONAL,
        description = "Choose one of the following skills: Perform (choose one type), Profession (fortuneteller), or Sleight of Hand .",
    )
    val technicTinkererRegional = TraitDef(
        id = "regional_technic_tinkerer_regional",
        name = "Technic Tinkerer",
        category = TraitCategory.REGIONAL,
        description = "Choose a 0-level spell. You may cast that spell once per day as a spell-like ability . This is cast at your highest caster level gained; if you have no caster level, it functions at CL 1st.",
    )
    val technologicalBrewmasterRegional = TraitDef(
        id = "regional_technological_brewmaster_regional",
        name = "Technological Brewmaster (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : When brewing a potion, you can increase its base creation cost by 10% to brew it in half the normal amount of time. This trait does not grant the ability to brew potions.",
    )
    val tianjingTempleGuardTianjing = TraitDef(
        id = "regional_tianjing_temple_guard_tianjing",
        name = "Temple Guard",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on attacks of opportunity made with polearm weapons.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val theVesselBetween = TraitDef(
        id = "regional_the_vessel_between",
        name = "The Vessel Between",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +1 trait bonus on attack rolls that would deal sneak attack damage on a hit.",
        source = "Pathfinder Player Companion: People of the River",
    )
    val thoughtfulWishMakerPlaneOfFire = TraitDef(
        id = "regional_thoughtful_wish_maker_plane_of_fire",
        name = "Thoughtful Wish-Maker (Plane of Fire)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +2 trait bonus on Sense Motive checks. Furthermore, if you succeed at a DC 25 Sense Motive check prior to making any wish granted by an outsider , you become aware of your wish’s potential pitfalls. If you succeed at this check by 5 or more, you figure out how to word your wish in such a way that your words are not twisted.",
        source = "Pathfinder Player Companion: Blood of the Elements",
    )
    val touchedByTheSkyRegional = TraitDef(
        id = "regional_touched_by_the_sky_regional",
        name = "Touch of the Gods",
        category = TraitCategory.REGIONAL,
        description = "You have the ability to stabilize a dying creature with a touch as a standard action .",
    )
    val townGossipVarisia = TraitDef(
        id = "regional_town_gossip_varisia",
        name = "Town Gossip",
        category = TraitCategory.REGIONAL,
        description = "Choose a community that you’ve lived in for at least 5 years. You gain a +2 trait bonus on Diplomacy checks while in that community.",
    )
    val venicaanMedic = TraitDef(
        id = "regional_venicaan_medic",
        name = "Trained Medic",
        category = TraitCategory.REGIONAL,
        description = "Join Our Discord!",
        source = "Pathfinder Companion: Qadira, Gateway to the East",
    )
    val trapSavvyAny = TraitDef(
        id = "regional_trap_savvy_any",
        name = "Trap Savvy (Any)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +1 trait bonus on Craft (traps) checks, and gain a +1 bonus to AC against attacks by traps or on saving throws against effects created by traps.",
        source = "Pathfinder Player Companion: Kobolds of Golarion",
    )
    val thuvianMerchantRegionalThuvia = TraitDef(
        id = "regional_thuvian_merchant_regional_thuvia",
        name = "Traveling Merchant",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Appraise , Bluff , and Sense Motive checks made for business deals and transactions.",
    )
    val tribesmanRegional = TraitDef(
        id = "regional_tribesman_regional",
        name = "Tribesman",
        category = TraitCategory.REGIONAL,
        description = "Choose one of the following skills: Climb , Survival , or Swim .",
    )
    val kwanlaiBelieverKwanlai = TraitDef(
        id = "regional_kwanlai_believer_kwanlai",
        name = "True Believer",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on concentration checks made while casting divine spells.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val trueNameCallerRegional = TraitDef(
        id = "regional_true_name_caller_regional",
        name = "True Name Caller (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Choose a plane other than the Material Plane . When attempting to discover the true name of an outsider from the chosen plane, you halve the amount of research time required and gain a +4 trait bonus on the Knowledge (planes) check made to learn the outsider’s name.",
        source = "Pathfinder Player Companion: Demon Hunter’s Handbook",
    )
    val tundraChild = TraitDef(
        id = "regional_tundra_child",
        name = "Tundra Child (Tundra or Cold Regions)",
        category = TraitCategory.REGIONAL,
        description = "You gain a +4 trait bonus on saving throws made to resist the effects of being in cold conditions and a +1 trait bonus on saving throws against cold effects.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val underworldExplorer = TraitDef(
        id = "regional_underworld_explorer",
        name = "Underworld Explorer",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge (dungeoneering) checks, and a +1 trait bonus on Survival checks made in a specific area. One of these skills becomes class skill for you.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val unflinchingFaith = TraitDef(
        id = "regional_unflinching_faith",
        name = "Unflinching Faith",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Once per day, you may reroll a Will saving throw made against an attack or effect that originates from an undead creature. You must decide to use this trait after the first saving throw is rolled, but before the results are revealed. You must take the result of the second roll, even if it is lower.",
        source = "Pathfinder Player Companion: Undead Slayer's Handbook",
    )
    val traitRegionalNightstallUrchin = TraitDef(
        id = "regional_trait_regional_nightstall_urchin",
        name = "Urchin",
        category = TraitCategory.REGIONAL,
        description = "You gain a +2 trait bonus on saves against fear effects, and when you do make a successful save against a fear effect, the resulting rush of bravado grants you a +1 trait bonus on attack rolls and all skill checks for the next minute.",
    )
    val vagabondChild = TraitDef(
        id = "regional_vagabond_child",
        name = "Vagabond Child (Urban)",
        category = TraitCategory.REGIONAL,
        description = "Select one of the following skills: Disable Device , Escape Artist , or Sleight of Hand . You gain a +1 trait bonus on checks with that skill, and it is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val valashmaiVeteranTheValashmaiJungle = TraitDef(
        id = "regional_valashmai_veteran_the_valashmai_jungle",
        name = "Veteran Jungle Guide",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Perception checks, and a +1 trait bonus on Survival checks in jungle terrain. One of these skills becomes a class skill for you.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val vikingBloodRegional = TraitDef(
        id = "regional_viking_blood_regional",
        name = "Viking Blood",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Intimidate checks, and Intimidate is always a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "intimidate")),
    )
    val voidChild = TraitDef(
        id = "regional_void_child",
        name = "Void Child",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +1 trait bonus on saves against fear; this bonus increases to +2 whenever you are 30 feet or farther from your nearest ally.",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val walkingWardRegionalQadira = TraitDef(
        id = "regional_walking_ward_regional_qadira",
        name = "Walking Ward",
        category = TraitCategory.REGIONAL,
        description = "Choose one of the following energy types: acid, cold, electricity, or fire; you gain a +1 bonus on saving throws against spells that deal damage of this type or have this subtype.",
        source = "Pathfinder Companion: Qadira, Gateway to the East",
    )
    val wardbreakerRegional = TraitDef(
        id = "regional_wardbreaker_regional",
        name = "Wardbreaker",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : Once per day, you can attempt a melee touch attack against an opponent that you believe has a deflection bonus to AC. If your attack is successful, your foe’s deflection bonus to AC is halved (to a minimum of +0) for a number of rounds equal to your Charisma modifier. You can use this ability twice per day at 10th level and three times per day at 20th level.",
    )
    val warriorPoetDwarfRegionalTrait = TraitDef(
        id = "regional_warrior_poet_dwarf_regional_trait",
        name = "Warrior Poet",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge checks related to dwarves (dwarven history, dwarven construction, and so on) and a +1 trait bonus on Fortitude saves in any round in which you use a bardic performance ability.",
    )
    val wary = TraitDef(
        id = "regional_wary",
        name = "Wary",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) You gain a +1 trait bonus on opposed Perception and Sense Motive checks. One of these skills is always a class skill for you.",
        source = "Pathfinder Player Companion: People of the River",
    )
    val mutabiQiExplorerShaguang = TraitDef(
        id = "regional_mutabi_qi_explorer_shaguang",
        name = "Wastes Explorer",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge (geography) checks and Survival checks made in the desert.",
        source = "Pathfinder Player Companion: Dragon Empires Primer",
    )
    val wealthyDabbler = TraitDef(
        id = "regional_wealthy_dabbler",
        name = "Wealthy Dabbler",
        category = TraitCategory.REGIONAL,
        description = "You select two non-harmful arcane cantrips. You can cast these two cantrips once per day each ( caster level 1st). If you have levels in a class that can cast these cantrips, your caster level for these cantrips is equal to that class level.",
        source = "Pathfinder Companion: Taldor, Echoes of Glory",
    )
    val weedResistanceRegional = TraitDef(
        id = "regional_weed_resistance_regional",
        name = "Weed Resistance (Regional)",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +3 trait bonus on saving throws against poison and disease abilities and effects inflicted by creatures of the plant type (such as a basidirond’s spores).",
    )
    val wellBred = TraitDef(
        id = "regional_well_bred",
        name = "Well Bred",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Knowledge (history) and Knowledge (religion) checks but take a –1 penalty on all Sense Motive checks.",
        source = "Pathfinder Player Companion: Dragonslayer’s Handbook",
    )
    val wharfRat = TraitDef(
        id = "regional_wharf_rat",
        name = "Wharf Rat",
        category = TraitCategory.REGIONAL,
        description = "Join Our Discord!",
        source = "Pathfinder Chronicles – Cheliax: Empire of Devils",
    )
    val wholeHeartedRegional = TraitDef(
        id = "regional_whole_hearted_regional",
        name = "Whole-Hearted",
        category = TraitCategory.REGIONAL,
        description = "Benefit(s) : You gain a +2 trait bonus on saving throws against charms and compulsions.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val windspeakerRegionDesert = TraitDef(
        id = "regional_windspeaker_region_desert",
        name = "Windspeaker (Region, Desert)",
        category = TraitCategory.REGIONAL,
        description = "You have a keen sense for weather patterns, and you always know 8 hours in advance when naturally occurring winds will reach high speeds.",
    )
    val winterWarriorRegionalIrrisen = TraitDef(
        id = "regional_winter_warrior_regional_irrisen",
        name = "Winter Warrior",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Stealth and Survival checks in ice- or snow-covered terrain.",
    )
    val winterSSoulRegionalIrrisen = TraitDef(
        id = "regional_winter_s_soul_regional_irrisen",
        name = "Winter’s Soul",
        category = TraitCategory.REGIONAL,
        description = "You may cast ray of frost once per day as a spell-like ability . This is cast at your highest caster level gained; if you have no caster level, it functions at CL 1st.",
    )
    val fangwoodDiplomatRegionalNirmathas = TraitDef(
        id = "regional_fangwood_diplomat_regional_nirmathas",
        name = "Woodland Diplomat",
        category = TraitCategory.REGIONAL,
        description = "You gain a +1 trait bonus on Diplomacy checks, and Diplomacy is always a class skill for you.",
    )

    val all: List<TraitDef> = listOf(
        aberrationHunterRegional, abyssalEavesdropperRegional, acupuncturistRegional, addictRegional, advocateForTheEmpireRegional, agentOfTheSultanaPlaneOfEarth,
        airshipCaptainPlaneOfAir, alabasterOdalisque, alchemicalFenceRegional, alchemicalProdigy, alchemicalProdigyRegional, alchemistsApprentice,
        alienExperiment, alienFerocity, alienOriginsStrangeMonument, alienTradition, altruisticDiplomat, ancestralWeapon,
        antiquitiesSmugglerRegional, anuliEngineerRegional, aquaticSurvivalistPlaneOfWater, arbiter, arcaneDabblerRegional, arcaneGraduateRegional,
        armorMasterRegional, artifactHunterRegional, ashBaneRegionalWastelands, aspiringHellknightRegional, awakenedFromStasis, balancedEducationRegional,
        banditRegionalRiverKingdoms, bandit, beachcomberRegionCoastalOrRiver, betrayedExNobleCityOfBrass, blackEagleRecruit, blightedPhysiology,
        bloodPotionBrewerRegional, bloodSteed, bloodedDwarfRegionalTrait, borderGuardRegional, bloodriderRegional, bornUnderTheGreenStar,
        bountyHunterRegional, braveRegional, braveWordsRegionalTrait, briarBanditForest, buildersApprentice, candidateForPerfectionRegional,
        cavalryRiderRegional, channelTheEarthPlaneOfEarth, charauKaSlayerRegional, chargerRegional, cheapToFeedOsirionVarisia, childOfTheCrusadesRegionalMendev,
        childOfTheNecropolis, chivalrousRegionalTaldor, chosenChildPoLi, alkenstarDefenderRegionalManaWastes, clanArtisanXaHoi, cliffJumper,
        cliffStriderRegional, cliffMaster, clumsySlave, coinHoarderDwarfRegionalTrait, coincunningJanderhoff, coldHeart,
        coldResilience, commercialSavvyRegional, communityMinded, confidanteToTheOppressed, conscientiousMinerJinin, constructCrafter,
        corpseDodger, cosmopolitanGoka, crusaderRoadAcolyte, crusaderTacticianRegional, cynicRegionalMendev, cypherResistanceRiddleport,
        darkblightSurvivorRegional, traitRegionalDealer, deepseaNative, demonEradicator, demonSlayer, demonProofMindRegional,
        desertChildDesert, desertNomadRegionalThuvia, destinedForGreatnessLargeCity, devoteeOfTheHolyPropheciesRegional, underbridgeDweller, jungleDiplomatTheValashmaiJungle,
        disbelieverRegional, passionateBelieverPoLi, discerningBeliefsZiHa, diseaseResistant, oaganDiverRegionalTheSoddenLands, divineDeceiverRegional,
        dominatorRegional, draconicVigil, dreadfulForethoughtRegional, dungeonDwellerAnySubterraneanDungeon, traitRegionalDuskwalkerAgent, duskDancer,
        elementalEndowmentRegional, elementalPupilRegionalQadira, elvenBitternessRegional, emissaryKaerMaga, enemyOfTheDeadRegional, engineerRegional,
        equalityForAll, evidentSupporterRegional, exhibitionFighterRegionalTrait, exiledScholar, expertSmugglerRegional, eyeOfTheFalcon,
        famedPerformer, feyWise, fieryDominancePlaneOfFire, fixer, flotsamCoastline, footstepsOfTheNorthRegional,
        forbiddenKnowledge, freePeopleRegional, freedSlaveKatapesh, freedSlaveRegional, freedomFighterRegional, freedomFighterShokuro,
        friendOfTheDeadRegional, friendOfTheFeyRegionalLandsOfTheLinnormKings, frontierForged, frostbornDwarfRegionalTrait, fruitMerchantRegionJungle, gallantImposter,
        dumpSalvager, kyoninGatekeeperKyonin, genieCallerRegionalQadira, ghostSurvivor, ghoulishAffinity, gladiatorialAlumnus,
        gloryOfOldDwarfRegionalTrait, gravelwalkerUsuallyUnderWarmMountains, merchantOfKatheerQadiraRegionalTrait, gritGogglesUsuallyUnderDeserts, militiaAmanandar, guerillaDtangMa,
        guideOfTheStreetsRegional, heartOfClayLingshen, heavenlyTouchTianjing, quainMartialArtistQuain, highlanderHillsOrMountains, hobgoblinSlayer,
        holyTattoo, honeyedTongueAmanandar, humbleBeginningsVarisiaSmallerSettlements, whisperWoodsHunter, imperialSoldierRegionalMolthune, inspiringSpeakerRegionalGalt,
        instigatorOfRebellionMinkai, ironLungsUsuallyUnderMarshlands, ironMind, jungleGuideRegionalSargava, jungleWalkerRegional, justiciarRegional,
        kamiTalkerTheForestOfSpirits, keeperOfTheVeilRegionalQadira, lairSnakeDragonSLair, languageScholarRegional, ustalavicNobleRegionalUstalav, lightSleeper,
        riderOfPareshRegionalQadira, liquidHealingRegional, localKnowItAllVarisia, logRoller, roofRacerKorvosa, lostRoleModelSettlementNearAFamousDungeon,
        winnerSLuckRiddleport, mammothMasterRegionalRealmOfTheMammothLords, iadaranIllusionistRegionalKyonin, masterOfPeaksTheWallOfHeaven, mechanicalExpertiseRegional, merchantSChildRegionalKatapesh,
        metamagicMaster, nirmathiMilitiaRegionalNirmathas, militiaVeteran, szaezanCragsMinerBachuan, mordantHeritageRegionalTheSteamingSea, mountainGuideRegionalFiveKingsMountains,
        hwanArtistHwanggot, naturalClimber, naturalistRegionalTrait, trenchNavigatorXidao, necrotoxinResistanceRegional, nobleRegional,
        nobleInExile, numerologist, obsequiousMorselRegional, observantArcherAquaticOrigin, offspringOfTheAscension, onGuard,
        oneOnOneDuelist, openMindedExplorerRegional, orcImpaler, isgeriOrphanRegionalIsger, palmPotionRegional, hermeanParagonRegionalTheSteamingSea,
        pearlDiverXidao, perseveranceRegionalFiveKingsMountains, goblinPirate, pirate, plainsman, planarHistorianPlaneOfWater,
        planarNegotiatorRegional, planarScholarPlaneOfAir, poisonConnoisseurRegional, poisonedBladeResistanceRegional, pompAndPageantry, dtangMaBloodlineDtangMa,
        precociousSpellcaster, privilegedSlaveKaoling, shenmenProspectorShenmen, purchasedLoyaltyRegional, pureLegionRecruit, quickImprovisation,
        xaHoiSoldierXaHoi, rabbleRebelGalt, rancher, rebelLeaderShokuro, acolyteOfRazmirRegionalRazmiran, regionalInfluenceVarisia,
        regionalRecluseVarisia, lingshenSFinestLingshen, jungleResilienceNagajor, resoluteRegional, resourcefulAlchemyRegional, resourcefulScavengerRegional,
        riceRunnerWanshou, riverRat, riverfolkRegionalRiverKingdoms, runawaySlaveRegional, savageBreakerKorvosa, traitRegionalSavannahChild,
        seaSouled, seafarerRegional, seasonedClimberTheWallOfHeaven, secretCultistRegional, seekerOfPortals, shadowcasterRegional,
        shadowsightRegional, sharpEyesRegionTundra, secretOfTheImpossibleKingdomRegionalJalmeray, uskwoodHunterRegionalNidal, silvertonguedEunuchQuain, skySpiritWorshiperShaguang,
        skymetalAffinity, slayerOfTheDeep, undermarketSmugglerGoka, snakeBleederNagajor, snakeHandlerRegional, snowstrideUsuallyUnderColdMountains,
        soddenChildRegional, soldierOfTheFaithRegionalRazmiran, solidarityCityOfBrass, sophisticatedCitizenRegional, soundOfMindZiHa, spellDuelProdigyRegional,
        spellpiercerRegional, spiritualForesterTheForestOfSpirits, logRollerForest, starReaderRegional, stargazerRegionalTrait, stormHunterHongal,
        stormPilot, stormrunnerRegional, streamNomadUsuallyUnderRivers, strongStomachRegionSwamp, suckInYourGutAny, sunOrchidHarvesterGrasslands,
        superstitiousRegionalRealmOfTheMammothLords, superstitiousWardRegionalUstalav, surefootedAscentRegionHillOrMountain, surfaceStranger, bellflowertiller, manaWastesSurvivalistRegionalManaWastes,
        survivor, swampRebelWanshou, swampSurvivorMarshlands, swordlordSPageRegional, talentedBlacksmith, tangleGuerrillaRegional,
        varisianWandererRegionalVarisia, technicTinkererRegional, technologicalBrewmasterRegional, tianjingTempleGuardTianjing, theVesselBetween, thoughtfulWishMakerPlaneOfFire,
        touchedByTheSkyRegional, townGossipVarisia, venicaanMedic, trapSavvyAny, thuvianMerchantRegionalThuvia, tribesmanRegional,
        kwanlaiBelieverKwanlai, trueNameCallerRegional, tundraChild, underworldExplorer, unflinchingFaith, traitRegionalNightstallUrchin,
        vagabondChild, valashmaiVeteranTheValashmaiJungle, vikingBloodRegional, voidChild, walkingWardRegionalQadira, wardbreakerRegional,
        warriorPoetDwarfRegionalTrait, wary, mutabiQiExplorerShaguang, wealthyDabbler, weedResistanceRegional, wellBred,
        wharfRat, wholeHeartedRegional, windspeakerRegionDesert, winterWarriorRegionalIrrisen, winterSSoulRegionalIrrisen, fangwoodDiplomatRegionalNirmathas,
    )
}

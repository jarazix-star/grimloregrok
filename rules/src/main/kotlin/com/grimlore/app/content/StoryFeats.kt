package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType

object StoryFeats {
    val accursedStory = FeatDef(
        id = "story_accursed_story",
        name = "Accursed",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must carry a curse that can be lifted only by a quest or similar great undertaking, or have the Cursed Birth background. You gain spell resistance equal to 5 + your character level, as the curse interferes with all magic. Unlike most spell resistance , it can’t voluntarily be lowered, though your own spells and magic items still automatically affect you. Goal : Your curse is lifted or you are able to purge the corruption of your fiendish blood (the circumstances of either vary widely based on the nature of the curse, and are up to the GM). Completion Benefit : You lose the spell resistance described above. You gain spell resistance equal to 11 + your character level, but only against harmful enchantment , necromancy , and transmutation spells and spell-like abilities your aura resists further attempts to curse you. Harmless spells automatically bypass this spell resistance whether you desire it or not. This spell resistance can be voluntarily lowered.",
    )
    val apotheosisStory = FeatDef(
        id = "story_apotheosis_story",
        name = "Apotheosis",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have had direct contact with a deity or godlike being, or have been risen from the dead at the personal behest of a deity or godlike being. You gain a +2 bonus on Constitution checks to stabilize while dying . Anytime you or an ally who worships the god that contacted you casts augury or a similar effect, your chance of receiving a meaningful reply is increased by 5% (to a maximum of 95%). Goal : You must be acknowledged by another divine being (directly or through a representative) as a peer, even if only a minor one. Completion Benefit(s) : Once per day as an immediate action , you can cause any die roll made by a creature within 100 feet of you to be rerolled. You choose which result you prefer. You must decide to use this ability after the first roll is made but before the results are revealed by the GM. Suggested Traits : Called, Fortunate, Inspiring.",
    )
    val arisenStory = FeatDef(
        id = "story_arisen_story",
        name = "Arisen",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have been slain and brought back from the dead , or have the Left to Die or Cursed Birth background. You don’t die until your negative hit point total is equal to or greater than 4 + your Constitution score. Once per day as a standard action , you can force yourself to carry on by strength of will alone, gaining 1 temporary hit point per hit die. These temporary hit points last for 10 minutes. You die when your negative hit point total is equal to or greater than your Constitution score. Goal : You meet in person and hear the words of your deity or your deity’s chosen herald. If you worship a pantheon of deities, you must meet and hear a member of that pantheon… a herald does not suffice in this case. If you worship no specific deity, you must hear the words of an appropriate entity of the GM’s choice. Completion Benefit : You gain a +2 bonus on saving throws against death effects and fear effects. In addition, the caster level of any conjuration ( healing ) spell that is cast on you increases by 1 for the purposes of its effects on you alone.",
    )
    val artifactHunterStory = FeatDef(
        id = "story_artifact_hunter_story",
        name = "Artifact Hunter",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have come within sight of a legendary artifact at some point in your past. You gain a +2 bonus on Use Magic Device checks when emulating a class feature, ability score, race, or alignment . If you have 10 or more ranks in Use Magic Device , this bonus increases to +4. In addition, once per day, instead of attempting a Use Magic Device check normally, you can choose to determine the result as if you had rolled a 15. If you have 10 or more ranks in Use Magic Device , you can use this ability twice per day. Goal : Claim ownership of an artifact. Completion Benefit(s) : You learn how to coax the most out of your magic items. Three times per day when you activate a use-activated or command word magic item, you can increase the item’s effective caster level by +2 as a free action . You can use this ability once per round. Suggested Traits : Dangerously Curious , Fortunate, Secret-Keeper.",
    )
    val ascendantStory = FeatDef(
        id = "story_ascendant_story",
        name = "Ascendant",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have the Secret Shame drawback or the Bastard-Born background, and you must also have no publicly known faults or made any indisputable mistakes that could humiliate or cast down a figure of high station. You and your apparent allies gain a +2 bonus on skill checks to gain influence or request a favor. This bonus no longer applies on checks against a person or organization once you fail a skill check to gain influence over or request a favor from that person or organization. Additionally, the DC of Sense Motive checks to get hunches about you and your apparent allies increases by 2. Goal : Achieve a position in a high social class (such as the nobility) or an esteemed military position (such as general) without any substantiated rumors impugning your reputation. If your secret is exposed, you can replace this feat with Redemption after 1 month without meeting that feat’s prerequisite. Completion Benefit : You no longer lose this feat’s bonus for failing a skill check. Your Bluff checks to maintain a good reputation are always at worst unlikely (if not believable), and Bluff checks attempted by others to spoil your reputation are always at best unlikely (if not harder to believe).",
    )
    val battlefieldHealerStory = FeatDef(
        id = "story_battlefield_healer_story",
        name = "Battlefield Healer",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must successfully cast a conjuration ( healing ) spell on an ally after being hit by an attack of opportunity , or have the Battle, Chaplain, or Healed background. When attempting a concentration check caused by receiving damage (including ongoing damage), you reduce the damage taken by 50% for the purposes of determining the concentration check DC. Goal : Over time, provoke at least 20 attacks of opportunity for casting conjuration ( healing ) spells on allies. These spells don’t have to succeed to count. Completion Benefit : You automatically succeed at concentration checks for conjuration ( healing ) spells caused by taking damage.",
    )
    val betrayedStory = FeatDef(
        id = "story_betrayed_story",
        name = "Betrayed",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have had a valuable item (worth at least 1,000 gp per character level) stolen by a former ally, have been left for dead by a former ally, or have the Wrong Enemy background. When you are in a harmful area of effect created by an ally (through a spell or other means), you can roll your saving throw twice and take the better result. If you do so, your shaken trust means you do not provide flanking bonuses to any allies for 1 hour. Goal : Track down the people who betrayed you, and either bring them to justice or slay them. At the GM’s discretion, certain members of this group can be spared if they provide important information leading to more prominent targets. Completion Benefit(s) : You grow more confident in reading others, if not exactly more trusting of them. Your allies and enemies no longer provide cover bonuses on attacks you make against other creatures. You also gain a 20% miss chance against any attacks of opportunity made against you, as long as an ally is threatening the creature making the attack.",
    )
    val blessedStory = FeatDef(
        id = "story_blessed_story",
        name = "Blessed",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have had friendly contact with a good outsider that would qualify as a challenging foe, be a sorcerer with the celestial bloodline , or have direct celestial ancestry (such as by being an aasimar ). You gain a +2 bonus on Charisma -based checks involving good-aligned outsiders and a +1 bonus to the DC of spells and spell-like abilities you use against such creatures. You take a –2 penalty on Charisma -based checks involving evil-aligned outsiders . Goal : Thwart or decisively defeat an evil creature that qualifies as a challenging foe, but show mercy and then convert that creature toward good. Completion Benefit(s) : You gain the benefit of protection from evil as a constant spell-like ability . In addition, you gain a +2 bonus on caster level checks against evilaligned outsiders . Suggested Traits : Indomitable Faith, Inspiring, Memorable.",
    )
    val championStory = FeatDef(
        id = "story_champion_story",
        name = "Champion",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have defeated a single challenging foe without any aid from another, or have the Champion of a God, Champion of the People, Competition Champion, or Gladiator background. As a swift action , you can declare a single combat challenge to one foe within 50 feet and in line of sight. Upon doing so, you gain a +1 bonus on attack rolls and a +1 dodge bonus to AC against that foe as long as no one else threatens that opponent or until the single combat challenge ends. If another combatant attacks you or your foe, the challenge ends and you take a -2 penalty on attack rolls and to AC for 1 round. Though you can declare a single combat challenge at will, once you declare it on a foe you can’t declare it on the same foe for another 24 hours. Goal : Defeat an appropriate number of challenging foes in single combat. These combats must not be interrupted by other creatures, and the foes must not have already been substantially injured or impaired prior to combat with you. Completion Benefit : Your bonuses for single combat increase to +2. In addition, any confirmed critical hits you make against such a foe deal an additional 1d6 points of damage.",
    )
    val childOfTwoWorldsStory = FeatDef(
        id = "story_child_of_two_worlds_story",
        name = "Child of Two Worlds",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: Whether through an elixir of two worlds or other means, one of your parents was aquatic and the other was a land-dweller. You are mostly a normal member of your race, except as stated in this feat. You must select this feat at 1st level, and you can’t have other feats, traits, or abilities that specify your bloodline such as Racial Heritage. Thematically appropriate backgrounds include Adopted Outside Your Race, Bastard Born, Death in the Family, One of a Kind, and The Relative. You gain a land speed of 10 feet if you are aquatic; if you aren’t aquatic, you gain a +4 racial bonus on Swim checks that doesn’t stack with the bonus for having a swim speed. Goal : You must live among your other parent’s race (the aquatic parent if you are a land-dweller or the land-dwelling parent if you are aquatic), learning to adapt to their strange world and culture until others of that race truly accept you. It isn’t enough to simply find a member of the appropriate race and badger or sweet-talk them until they agree to accept you; you must perform significant rites of passage and form real bonds with members of your other parent’s race. Completion Benefit : You gain the amphibious subtype (and the aquatic subtype, if you don’t have it) and can breathe both water and air with equal ease. As a swift action, you can transform your feet into a tail fin (gaining a swim speed of 40 feet) or your tail fin into feet (gaining a land speed of 30 feet), changing back and forth as often as you wish.",
    )
    val conciliatorStory = FeatDef(
        id = "story_conciliator_story",
        name = "Conciliator",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: Must have successfully requested that the opposing sides of a violent encounter pause for parley. You can attempt a Diplomacy check to make a request of an enemy even if he is unfriendly or hostile, but only to request a pause in combat (which requires you and your apparent allies to take no attacks or hostile actions for 1 round prior to the request) or to request that he uses only nonlethal attacks (which requires you and your apparent allies to have made no attacks or used only nonlethal attacks against him for the past 24 hours). The DC is equal to 15 + the target’s CR + the target’s Wisdom modifier; it is modified by any other factors that would impact a Diplomacy check to make a request. Goal : Thwart an appropriate number of challenging foes with dialogue, nonviolent favors, and verbal duels. Completion Benefit : Your allies can benefit from this feat any number of times per day.",
    )
    val crisisOfConscienceStory = FeatDef(
        id = "story_crisis_of_conscience_story",
        name = "Crisis of Conscience",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: Lawful neutral, neutral, or chaotic neutral alignment . Your alignment must have shifted from either good or evil at least once since 1st level or the last time you completed this feat (see Special). You are an enigma unto those who cleave to notions of morality as guiding life principles. Habits and mannerisms from your past life send subtly confusing signals to those trying to read you. Whenever another character attempts to discern your alignment , loyalties, or intentions (including via magical effects such as detect thoughts and when you are using Bluff to send a secret message or feint ), you gain a +2 bonus on opposed skill checks and on Will saving throws to resist such effects. Goal : Resolve your conscience with an act of decisive good or evil that shifts your alignment accordingly. Acts of decisive good include dedicating your worldly wealth to a noble cause or charitable institution, risking death for the sake of others, or another notable sacrifice for a greater good. Acts of decisive evil include reducing a city to penury and starvation, murdering or terrorizing innocents, or other, darker deeds. Completion Benefit : If your alignment changes from good to evil or evil to good, you know how to entice others down your path. While you retain this alignment , you gain a +2 bonus on Charisma – and Wisdom -based skill checks made to interact with a sentient creature of your previous (and now opposite) moral alignment . This bonus increases to +4 if success would cause the target to act against its moral alignment (at the GM’s discretion). If it does so, you retain this bonus when interacting with that target until its moral alignment is the same as yours. If you’ve already completed this feat by changing to the opposite moral alignment and have since returned to being morally neutral, you may take this feat a second time. You gain no additional basic benefits, but if you complete this feat’s goal a second time by crossing back to your original alignment , you gain additional completion benefits—you gain the second completion benefit, and can apply the first benefit against good and evil creatures.",
    )
    val cursedLoveStory = FeatDef(
        id = "story_cursed_love_story",
        name = "Cursed Love",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have a romantic interest who has fallen to some dark influence and rejects you out of shame or fear of newfound capabilities, or must have the Bad Romance or Temptation background. You are well versed in a dark society’s way of thinking and in weathering abuse. Select a form of corruption that your lover fell to or willingly embraced: evil divine casters, evil arcane casters, undead creatures, or humanoid creatures with the shapeshifter subtype. You gain a +2 bonus on Diplomacy and Sense Motive checks when dealing with such creatures, and a +2 bonus on saving throws to resist any effects that would spread their corruption to you (such as a vampire’s create spawn ability or a werewolf’s curse of lycanthropy ). Once per day, when you would normally be reduced below 0 hit points by an attack from such a creature, you instead immediately gain a number of temporary hit points equal to half your character level. Goal : Find a way to be with your lover in a permanent fashion, either by persuading your lover to reject the influence of evil or by willingly embracing the same corruption. Completion Benefit(s) : You no longer suffer abuse from those with whom your lover associates, and instead command a measure of their respect.",
    )
    val damnedStory = FeatDef(
        id = "story_damned_story",
        name = "Damned",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have had friendly contact with an evil-aligned outsider that would qualify as a challenging foe, have a fiend-related sorcerous bloodline such as abyssal or infernal, have direct fiendish ancestry (such as being a tiefling or half-fiend ), or have the Fiend Raised or The Fiend background. You gain a +2 bonus on Charisma -based checks involving evil-aligned outsiders and +1 bonus to the DC of spells and spell-like abilities you use against such creatures. You take a -2 penalty on Charisma -based checks involving good-aligned outsiders . Goal : Successfully trade your soul to an evil outsider . Completion Benefit : You gain a +2 enhancement bonus to an ability score of your choice. This enhancement bonus can’t be dispelled or removed save by the direct intervention of a deity, and counts as a supernatural ability. In addition, you gain a +2 bonus on caster level checks (including dispel checks and checks to bypass spell resistance ) against good-aligned outsiders . If you die while under the effects of this agreement, you can’t be brought back from the dead unless the evil outsider permits it. You lose your completion benefits immediately and permanently if you renege on the arrangement by which you traded your soul, though you keep the feat’s basic benefits. Suggested Traits : Domineering, History of Heresy, Magical Flair.",
    )
    val deadInsideStory = FeatDef(
        id = "story_dead_inside_story",
        name = "Dead Inside",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have failed your saving throws against at least five different emotion-manipulating spells or your saving throw against a supernatural creature’s fear effect (such as a dragon’s frightful presence ), or you have the Sunless or Sole Survivor background. When you are the target of a spell or spell-like ability with the emotion or fear descriptor , you can roll your saving throw twice and take the better result. Goal : You overcome your detached state by taking part in an important emotional event, such as finding true love or taking great pleasure in an act of unrepentant evil. Completion Benefit(s) : You master your emotions. You can ignore any morale bonuses or penalties applied to you by outside forces, though other emotion-based effects (such as the shaken condition or an elixir of love ) still affect you if you fail a saving throw against them.",
    )
    val denyTheReaperStory = FeatDef(
        id = "story_deny_the_reaper_story",
        name = "Deny the Reaper",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have witnessed the death of a close companion in battle… a death that could have been prevented, such as from bleeding, failure to stabilize , or ongoing poison damage… or have the Death in the Family or The War background. You gain a +2 bonus on Heal checks. If you have 10 or more ranks in Heal , this bonus increases to +4. You can apply first aid as a move action and don’t take a penalty when treating deadly wounds without a healing kit . Goal : Bring an ally back from the dead , including by using breath of life or reincarnate . Completion Benefit : You and each ally within 10 feet of you gain a +2 bonus on saves against death effects. In addition, once per day you can spontaneously convert any 5th-level or higher conjuration ( healing ) spell into breath of life .",
    )
    val dragonTouchedStory = FeatDef(
        id = "story_dragon_touched_story",
        name = "Dragon-Touched",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have been knocked unconscious in an encounter with a challenging draconic foe or have a regional background tied to a specific dragon (such as those presented in this section or a similar trait). Choose one kind of dragon (such as blue, green, or silver). You gain a +2 bonus on Reflex saves against the breath weapons of dragons of the chosen kind, as well as a +1 bonus on attack rolls and a +1 dodge bonus to AC against members of the same dragon kind. Goal : Defeat the specific dragon linked to your prerequisite. Completion Benefit : You gain the ability to select a new dragon kind whenever you wish. You must first defeat a member of the selected kind with a CR equal to or greater than your character level. In addition, you gain a +2 bonus on initiative checks when facing a dragon of your selected kind.",
    )
    val dynastyFounderStory = FeatDef(
        id = "story_dynasty_founder_story",
        name = "Dynasty Founder",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have lived in the chosen city for at least 1 year or be the heir of a former city leader. You gain followers as if you had the Leadership feat, although you cannot attract followers of a level higher than your level – 2. If you also have the Leadership feat, increase your Leadership score by 3 for the purpose of determining how many followers you have. Goal : Thwart all rivals to rulership over the chosen region, including at least one challenging foe. Completion Benefit(s) : You gain control of the settlement (see the settlement rules). Upon gaining this benefit and once per year thereafter, you can attempt to alter the settlement in one of the following ways by attempting a DC 25 Diplomacy check modified by the settlement’s Society modifier or a DC 25 Intimidate check modified by its Law modifier: For groups using the kingdom-building rules, you can optionally use the rules for establishing a settlement to complete the goal of this story feat. Suggested Traits : Domineering, Inspiring, Natural- Born Leader.",
    )
    val eldritchResearcherStory = FeatDef(
        id = "story_eldritch_researcher_story",
        name = "Eldritch Researcher",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have created a new spell, or have The Way Things Work background. When casting a spell you’ve created, add 1 to your caster level . In addition, you gain a +2 bonus on Spellcraft checks. If you have 10 or more ranks in Spellcraft , this bonus increases to +4 . Goal : Create a new spell of at least 6th level. Completion Benefit : The save DCs for any spells you create increase by 1 when you cast them. In addition, when applying metamagic feats to self-created spells, reduce the total level adjustment by 1. You can’t reduce metamagic costs to lower than the spell’s original level in this manner. For a self-created spell to benefit from this feat, it must be a truly novel spell. Spells slightly altered from the original (for example, delayed blast fireball as compared to fireball ) gain no benefit. Alchemists can benefit from this feat as though their formulae and extracts were spells.",
    )
    val enemyCultStory = FeatDef(
        id = "story_enemy_cult_story",
        name = "Enemy Cult",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have encountered a cult whose general alignment is opposite to yours on at least one axis or who threatened your beliefs or way of life, or you must have the Angelic Encounter, the False Witness, The Omen, or the Terrible Secret background. Choose an appropriate detect chaos/evil/good/law spell that would aid you in opposing your chosen enemy cult. Goal : Thwart the enemy cult, whose leader must be a challenging foe. You must deal that cult leader a decisive defeat, and additionally eradicate the cult or drive the cult from the area. Completion Benefit(s) : You gain a +2 resistance bonus on saving throws against evil creatures and a +2 deflection bonus to AC against evil creatures’ attacks. These bonuses double against evil summoned creatures.",
    )
    val explorerStory = FeatDef(
        id = "story_explorer_story",
        name = "Explorer",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have crossed at least 30 miles of wilderness without map or guide. You can provide twice as much food and water for other people when attempting a Survival check to get along in the wild. In addition, you gain a +2 bonus on all Knowledge (geography) checks. If you have 10 or more ranks in Knowledge (geography), increase your bonus to +4. Goal : Cross through a dangerous place without a map or a guide knowledgeable about the area, stopping for no longer than 16 hours at a time, and along the way overcome an appropriate number of natural hazards, obstacles, and/or enemies, at least one of which must qualify as a challenging foe. Completion Benefit(s) : You and one ally per 3 ranks of Survival can move overland without being slowed by difficult terrain (allies must remain within 30 feet of you to be affected). Once per day, you can make a preternaturally accurate estimate regarding your path, as if you had cast find the path on yourself ( caster level equals your character level). Suggested Traits : Grim Optimism, Resilient, Wanderlust.",
    )
    val fearlessZealStory = FeatDef(
        id = "story_fearless_zeal_story",
        name = "Fearless Zeal",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must be ordained as a sacred (or profane) champion of your faith by a high-ranking member of its clergy, or have the Devoted, Faith-Bringer, or Moral Debt background. Such an honor goes above and beyond the normal oaths required of a cleric or paladin . Once per day, you can add a +2 bonus on any single attack roll , caster level check, saving throw, or skill check. You must choose to add this bonus after the die has been rolled and success or failure determined, but before any results (such as damage) are rolled and applied. If you have 10 or more levels or hit dice, this bonus increases to +4 . Goal : Die in pursuit of your faith’s goals and be brought back to life. If you die in circumstances that don’t involve your faith, you gain no benefit. If your GM permits, you can instead remain dead and create a new PC inspired by your heroic sacrifice. Completion Benefit : If you died and came back, you become a living symbol of faith. Once per day as a standard action , you can inspire those who share your faith to great effort, granting them a +2 morale bonus on attack rolls and saving throws for 1 minute. This is a mind-affecting , language-dependent effect. If you create a new character inspired by your previous character, the new PC receives a +2 bonus to a single ability score. This ability score can’t be one that already has a racial bonus . The new PC can later take this feat if he meets the prerequisite.",
    )
    val feralHeartStory = FeatDef(
        id = "story_feral_heart_story",
        name = "Feral Heart",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have reverted to savage behavior through a traumatic event or extended period in the wilderness, or have the Raised by Beasts background. Whenever you receive a morale bonus on Strength or attack rolls (such as from heroism or the barbarian rage class feature), you receive a +2 bonus on Dexterity – and Strength -based ability and skill checks and a +1 bonus on Reflex saves until the morale bonus effect ends. Goal : Woo and then marry or otherwise enter into a committed relationship with a person from a civilized culture. This relationship must be forged in love, not bought or coerced. Completion Benefit : Delay the penalties for the exhausted , fatigued , shaken , and sickened conditions for 1 round after first receiving them. If you already have the condition in question and it is applied again, this feat provides no benefit. Despite ignoring the penalties you do still have the condition. For example, if you become shaken again while benefiting from this feat, you become frightened as normal.",
    )
    val foeslayerStory = FeatDef(
        id = "story_foeslayer_story",
        name = "Foeslayer",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have been defeated and robbed of at least half your possessions by a particular group of humanoids or monstrous humanoids , or have the An Eye for an Eye, Hated Foe, Raiders, or Vengeance background. You may choose a specific race, such as duergar , or a broader group, such as goblinoids. At the GM’s option, you may instead choose residents of a particular country, settlement, or tribe. The save DCs for your spells or abilities increase by 1 when you use them against the chosen group, and you gain a +1 dodge bonus to AC against their attacks. Goal : Slay an appropriate number of challenging foes. Completion Benefit : You gain the benefits of the Improved Critical feat on attacks made against members of your chosen race. Your dodge bonus to AC against such foes increases to +2.",
    )
    val forgottenPastStory = FeatDef(
        id = "story_forgotten_past_story",
        name = "Forgotten Past",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have suffered permanent memory loss or have the Reincarnated background. The duration of mind-affecting spells (even beneficial ones) is halved for you, to a minimum of 1 round. Your inquisitive nature gives you a +2 bonus on Perception checks. If you have 10 or more ranks in Perception , this bonus increases to + 4 . Goal : Regain a major portion of your lost memories. The exact means varies, possibly requiring a wish , assistance from a divine being, reliving a past life, or confronting the situation that led to your memory loss. This process must involve encountering a challenging foe, though possibly in ways other than direct confrontation. Completion Benefit : You roll twice whenever you attempt a saving throw against a mind-affecting effect, keeping the better result. Restoration of memories by means less significant than miracle or wish does not qualify for the prerequisite.",
    )
    val ghostGuideStory = FeatDef(
        id = "story_ghost_guide_story",
        name = "Ghost Guide",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You have encountered a ghost or haunt , or have the Bones, the Died, the Raised Among the Dead, or The Dead One background. Whenever you communicate with a ghost or haunt , whether while adventuring or through use of spells such as call spirit, speak with haunt, and speak with dead , or seances and talking boards, you gain a +2 bonus on Diplomacy and Sense Motive checks. The GM can also extend this benefit to any intelligent undead creature that has an interest in being laid to rest. If you have more than 10 ranks in either these skills, you instead gain a +4 bonus on the appropriate skill. Goal : Lay an appropriate number of ghosts , haunts , and other undead creatures to rest. Laying to rest means fulfilling the actions described on a haunt’s destruction line or doing what is required to prevent a ghost’s rejuvenation . Completion Benefit(s) : You retain the normal benefit.",
    )
    val giantVendettaStory = FeatDef(
        id = "story_giant_vendetta_story",
        name = "Giant Vendetta",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have been knocked unconscious in an encounter with a challenging giant foe or have a regional background trait tied to giants . Choose one kind of giant (such as hill or stone); you must choose a kind of giant that allows you to qualify for this feat. You gain a +1 bonus on attack rolls against giants of that kind. You also gain a +1 bonus on Knowledge (local) checks regarding giants of that kind and can attempt those Knowledge checks untrained. In addition, you gain a +1 dodge bonus to AC against all giants . Goal : Defeat a giant of the chosen kind that is a challenging foe. Completion Benefit : You gain a +1 bonus on initiative checks when facing a giant of any kind, which increases to +2 against giants of the selected kind. Whenever you defeat a giant of any kind that is a challenging foe, the benefits of this feat that apply only to a specific kind of giant now also apply to giants of the kind you defeated.",
    )
    val glimpseBeyondStory = FeatDef(
        id = "story_glimpse_beyond_story",
        name = "Glimpse Beyond",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have faced an undead , evil outsider , or aberration with a CR greater than your level +4 , or have the Raised Among the Dead or The Dead One background. You gain a +2 bonus on Knowledge (dungeoneering) checks to identify the vulnerabilities and powers of aberrations , Knowledge (planes) checks to identify the vulnerabilities and powers of evil outsiders , and Knowledge (religion) checks to identify the vulnerabilities and powers of undead , and you can make such checks untrained. If you have 10 or more ranks in any of these Knowledge skills, the bonus increases to + 4 for the appropriate skill. In addition, you gain a +2 bonus on saves against fear effects. Goal : Be killed or driven insane (as determined by the GM) by an aberration , evil outsider , or undead . This leaves your mind permanently marked. Completion Benefit : Any sane creature that attempts to read your thoughts takes 1d6 points of Wisdom damage ( Will DC 10 + 1/2 your level + your Charisma modified negates). In addition, the effect of any ability damage , ability drain , or penalty to your Intelligence , Wisdom , or Charisma is halved (minimum 1). You take a -2 penalty on Will saving throws. Whenever you roll a save against a mind-affecting effect, roll twice and keep the better result.",
    )
    val gruesomeButcherStory = FeatDef(
        id = "story_gruesome_butcher_story",
        name = "Gruesome Butcher",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have been rendered unconscious and left for dead on a battlefield between warring factions or have the Child Soldier or Drafted background. Select a particular nation, organization, or humanoid subtype. You gain a +4 bonus on Sense Motive checks to determine whether a given creature is affiliated with that group and a +4 bonus on Bluff and Diplomacy checks to conceal your animosity toward members of that group. Goal : Deliver the killing blow to a number of your hated foes whose combined Hit Dice total is equal to 10 × your current character level. Completion Benefit(s) : You gain a +2 bonus on Bluff , Knowledge , Perception , Sense Motive , and Survival checks against foes of your selected type, and a +2 bonus on weapon attack and damage rolls against them. These bonuses stack with a ranger’s favored enemy bonuses. By meeting the goal of this feat, your name becomes known to your enemy. Creatures of your chosen enemy faction gain a +1 morale bonus on attack and damage rolls against you should they become aware of your identity with a successful Knowledge (local) check (DC = 10 + your character level).",
    )
    val inerrantJusticeStory = FeatDef(
        id = "story_inerrant_justice_story",
        name = "Inerrant Justice",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: Must have witnessed or suffered a grave injustice that went unpunished, or have the An Eye for an Eye or the Raiders background. If the offender is not a challenging foe, it either advances to become one or allies with one or more creatures who are. Once per day, you can choose to take the maximum possible weapon damage die roll rather than rolling when you hit a foe that is unaware of you or considers you an ally. Goal : Decisively defeat or slay the offender without killing any innocents in the process. You can complete the goal after killing innocents if you receive an atonement spell. Completion Benefit : You can use this feat’s benefit once per combat.",
    )
    val infiltratorStory = FeatDef(
        id = "story_infiltrator_story",
        name = "Infiltrator",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: Must have adopted an assumed or secret identity associated with an enemy organization. Once per day when you succeed at a saving throw to negate a divination, you learn what the divination would have revealed and can spend an immediate action to cause the divination to return appropriate false information you imagine that would fit with your cover identity. Goal : Thwart the organization you have infiltrated, defeating or turning to your cause an appropriate number of challenging foes in the process. Completion Benefit : Whenever a spell or spell-like ability would reveal information about you, you can attempt a Will saving throw. If your saving throw is successful, the spell reveals nothing about you. You can use this feat’s benefits to instead give false information, as detailed above.",
    )
    val innocentBloodStory = FeatDef(
        id = "story_innocent_blood_story",
        name = "Innocent Blood",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must slay at least 50 intelligent noncombatants for either your own personal gain or for no cause at all, or have the Bloodthirsty, First Kill, or The Kill background. You gain a +2 bonus on Intimidate checks. If you have 10 or more ranks in Intimidate , this bonus increases to +4. Each time you slay an intelligent creature, you gain a +1 bonus on attack rolls and caster level checks for 1 minute (this bonus does not stack with itself). Goal : Slay at least 200 more intelligent noncombatants, then slay a challenging foe that seeks to either bring you to justice for your crimes or usurp your position. Completion Benefit : Any shaken creature takes double the normal penalties when attacking you, making saves against your abilities, or resolving skill checks with you as a target.",
    )
    val liberatorStory = FeatDef(
        id = "story_liberator_story",
        name = "Liberator",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have been enslaved for at least 6 months, or have the Imprisoned or Kidnapped background. You gain a +1 bonus on attack rolls , weapon damage rolls, and skill checks when your actions would directly lead to freeing prisoners or slaves. Goal : Free at least 200 slaves through perilous rescues (not merely buying them at market). Completion Benefit : You gain the ability to inspire others through your dedication to your cause. Allies within 20 feet receive your Liberator feat bonuses when working with you to free prisoners or slaves. In addition, as a standard action you can inspire slaves and former slaves within 120 feet, giving them temporary hit points equal to 1/2 your character level and a +1 bonus on saving throws. These benefits last for 1 hour, and a given creature can receive this benefit only once per day. These are mind-affecting effects, and the inspiring bonus is language-dependent . Suggested Traits : Reactionary, Secret-Keeper, Supportive.",
    )
    val lostLegacyStory = FeatDef(
        id = "story_lost_legacy_story",
        name = "Lost Legacy",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: Your family must have claim to an inherited title or position that no longer belongs to them, or have the Dishonored Family background. You can take this feat even if you have no knowledge of this lost family title. You gain a +1 bonus on Charisma -based ability checks and skill checks. Goal : Regain your family’s lost claim, either for yourself or another in your family. In the process of completing this claim, you must decisively defeat a challenging foe that seeks to deny your birthright. Completion Benefit : You gain a +1 bonus on Wisdom ability checks, Wisdom -based skill checks, and Will saving throws. If you manage to regain your position without defeating a challenging foe, you may still complete this story feat at a later date if a suitable challenging foe attempts to steal your birthright again.",
    )
    val magicalEnigmaStory = FeatDef(
        id = "story_magical_enigma_story",
        name = "Magical Enigma",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: Bloodline, eidolon , mystery, phantom, spirit animal, or witch’s familiar class feature and you must have an unknown secret about your magic or family history (even if you do not yet know the topic of the secret) or have the One of a Kind, the Outsider’s Lineage, or the Unknown background. Select a class feature from the following list: one bloodline power , eidolon evolutions, one revelation, phantom abilities, spirit animal, or witch’s familiar . The feature must be from a class you have at least 1 level in, and you must have the class feature. You can treat either your class level as being 1 higher, or your Intelligence , Wisdom , or Charisma score as 2 higher, for the purpose of calculating the effect of the selected power. This impacts only the calculations of your existing powers that are based on class level or the appropriate ability score. Goal : Learn and verify the chosen magic secret for your family, defeating a challenging foe in the process. Completion Benefit : Select one Knowledge skill or the Use Magic Device skill. This is now a class skill for you.",
    )
    val magnumOpusStory = FeatDef(
        id = "story_magnum_opus_story",
        name = "Magnum Opus",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must either have sold five or more self-created works of art worth a total of at least 5,000 gp, have performed at least five performances for audiences of 50 or more while achieving a great performance result or better on your Perform check, or have the Virtuoso background. Choose a single Craft or Perform skill. Whenever you take 10 with this skill, treat your die result as a 15 instead. Goal : Either sell a single self-created work of art for at least 25,000 gp, perform at least 10 performances for audiences of 100 or more while achieving an extraordinary result or better, or win the artistic patronage of the ruler of a country or city of at least 100,000 people. In each case, you must achieve this using the skill chosen above. Completion Benefit : You gain a +5 bonus on skill checks made with your chosen skill, and a +2 bonus on all other Craft and Perform checks for which you have at least 1 rank.",
    )
    val monumentBuilderStory = FeatDef(
        id = "story_monument_builder_story",
        name = "Monument Builder",
        types = setOf(FeatType.STORY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_engineering", 1),
        ),
        benefit = "Prerequisite: Knowledge (engineering) 1 rank, and you must have built a structure worth at least 5,000 gp. When you supervise a construction project or do the construction yourself, reduce your raw material costs by 10%. You gain a +2 bonus on Knowledge (engineering) checks. If you have 10 or more ranks in Knowledge (engineering), this bonus increases to +4. Goal : Design and construct a building worth at least 100,000 gp with great personal significance to you. For example, you might construct a new temple for your god on the site where an old temple was destroyed, or an academy for students to unlock the secrets of the universe. Completion Benefit : The value of any past and future buildings you construct (including the building constructed to achieve your goal) increases by 10% as your reputation spreads. In addition, you and your workers complete double the normal amount of work in a given time interval when you supervise a construction project.",
    )
    val nationBuilderStory = FeatDef(
        id = "story_nation_builder_story",
        name = "Nation Builder",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have explored and claimed an area of at least 100 square miles. When in either unclaimed wilderness or land under your own control, you receive a +2 bonus on Perception checks, Stealth checks, and Survival checks. If you have 10 or more ranks in one of these skills, the bonus on that skill increases to +4 . Goal : Explore and conquer an area of at least 1,000 square miles, in the process decisively defeating a challenging foe. You must also lay claim to the land either in your own name or in the name of a leader you directly report to, and establish a stronghold or other fortification to defend it. Completion Benefit : You gain a +2 bonus on initiative checks, attack rolls , and saving throws while in the area you have claimed.",
    )
    val nemesisStory = FeatDef(
        id = "story_nemesis_story",
        name = "Nemesis",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have at least one enemy who wishes to cause you great harm. If you have multiple enemies, the GM may keep the specific nemesis secret, or have many of your enemies work together against you. If your nemesis is not already a challenging foe, it either advances in strength to become a challenging foe or allies with others to achieve a higher challenge rating. Having a nemesis drives you to excel in training. For each new level you gain in a favored class, including the level you gained when you chose this feat, you can choose two benefits instead of one. One of these benefits must be either a bonus hit point or a bonus skill point, even if other options are available. Goal : Slay your nemesis. Causing your nemesis’s death through your direct actions qualifies even if you do not strike the fatal blow, but another killing your nemesis without your involvement doesn’t count. Completion Benefit : You gain a +2 inherent bonus to an ability score of your choice. In addition, you may retroactively apply your extra favored class benefit to the favored class levels you gained before taking this feat. Thwarting your plans becomes an all-consuming goal for your nemesis. Your nemesis gains a +2 bonus on attack rolls and damage rolls against you. Whatever you try to achieve, your nemesis seeks to tear down.",
    )
    val objectOfLegendStory = FeatDef(
        id = "story_object_of_legend_story",
        name = "Object of Legend",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have some highly personal stake in attaining the object of your quest as determined collectively by you and the GM—such as needing an ancestral weapon to exact your revenge against a known betrayer, seeking to destroy the artifact that caused your family’s downfall generations ago, or attempting to behead a monster that ravaged your homeland during your youth. When you gain this feat, select one of the quest objects on this page, or devise a quest object with your GM based on the quest objects presented in this section. Goal : Attain the object of your quest, as determined by you and the GM upon taking this feat. This likely means decidedly obtaining the item for yourself, though in some cases (such as when the quest object is more abstract or intangible) this might mean slaying a certain foe, achieving a certain honor, or completing some other set of predetermined objectives. Completion Benefit(s) : You gain renown throughout a region, perhaps even an entire continent. You are sung of in bardic tales and can be the subject of spells such as legend lore , regardless of your actual level. Commoners in nearby lands know of your deeds, and your reputation precedes you in numerous lands. In addition, you gain a specific benefit keyed to the object of your quest. See the quest objects in this section for examples of completion benefits when devising your own quest objects for use with this feat. This feat may be taken more than once. Each time it is taken, select a new quest object to strive for. As with all story feats, a character cannot take this feat again until she has completed the goal of the feat’s first iteration. Completion Benefit(s) : As long as you wield the Axe of the Dwarvish Lords , you gain a +4 bonus on Charisma -based skill checks with dwarves . Completion Benefit(s) : You gain favored enemy ( dragon ) +2, as the ranger class feature of the same name. This bonus stacks with favored enemy bonuses granted by other sources. Completion Benefit(s) : You gain a +2 bonus on saves against Strength , Dexterity , and Constitution damage . Completion Benefit(s) : You gain a +4 bonus on Stability checks and control checks while using the kingdom building rules. Completion Benefit(s) : You gain the completion benefits of the Blessed story feat.",
    )
    val otherworldyInfluenceStory = FeatDef(
        id = "story_otherworldy_influence_story",
        name = "Otherworldy Influence",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have refused an evil creature with at least 15 Hit Dice who offered gifts or assistance, have refused an evil creature offering to cast a spell of 7th-level or higher on your behalf, or have the Planar Offering background. When negotiating with evil outsiders , you gain a +2 bonus on Bluff and Diplomacy checks. You gain an amount of spell resistance equal to 5 + your character level against spells and spell-like abilities originating from outsiders with the evil subtype. Goal : Receive a boon from an evil creature that is equivalent in value to a month’s service or an 8th-level spell without becoming indebted to the creature or giving up anything in return. This cannot be the result of magical compulsion . Completion Benefit(s) : You gain an amount of spell resistance equal to 5 + your character level against spells or spell-like abilities originating from outsiders .",
    )
    val overachieverStory = FeatDef(
        id = "story_overachiever_story",
        name = "Overachiever",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have been defeated by the same individual, organization, or creature type at least four times, or have the Boarding School or Humiliated background. You take only half the normal penalties from exhaustion . Choose one skill upon selecting this feat. Once per day, you can forgo rest to study or practice, gaining a +3 bonus on all checks attempted with your selected skill for 24 hours but becoming fatigued in the process. If you rest to recover from this fatigue , this bonus ends (but not if you recover from your fatigue in other ways, such as via lesser restoration ). Forgoing rest for this purpose does not interfere with a spellcaster’s ability to prepare spells. Goal : You must utterly humiliate a member of your hated group by besting that creature at an activity for which it is known or in which it takes pride. This opponent’s Hit Dice must exceed your current character level by at least 1. Completion Benefit(s) : Each time you forgo rest to study or practice, you can apply this feat’s +3 bonus to a different skill.",
    )
    val planarTravelerStory = FeatDef(
        id = "story_planar_traveler_story",
        name = "Planar Traveler",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must be related to an outsider or have been born on a plane other than the Material Plane . You gain a +2 bonus on Survival checks when outside your home plane. You can identify portals and other planar connections as well as where they lead by sight or touch with a successful DC 20 Perception check. Goal : Spend at least 24 consecutive hours on three different planes of existence other than your home plane or more than a month on a single plane other than your home plane. Demiplanes do not count for the purposes of fulfilling this goal. Completion Benefit(s) : Whenever you cast a spell or use a magic item to travel to another plane, you always arrive exactly where you had intended. In addition, when identifying portals with the first benefit of this feat, you gain a glimpse of what you would see, hear, and smell upon arriving on the other end of the portal. Suggested Traits : Fey Protection, Scholar of the Great Beyond, Wanderlust.",
    )
    val prophetStory = FeatDef(
        id = "story_prophet_story",
        name = "Prophet",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: Ability to cast divine spells, and you must either have received a vision from your god (or another appropriate supernatural entity) or have the Marked by the Gods background. If you are nonevil and worship a nonevil deity, whenever you cast a beneficial spell on an ally you gain a +1 sacred bonus to AC for 1 round per spell level. If you are evil or worship an evil deity, whenever you cast a harmful spell on an enemy you gain a +1 profane bonus to AC for 1 round per spell level. Casting a spell on yourself does not count unless it also affects an ally. Goal : Convert an appropriate number of creatures to the worship of your deity. Completion Benefit : Your bonus to AC for casting beneficial or harmful spells on allies increases to +2, and the bonus also applies on saving throws for the same duration. Suggested Traits : Called, Ease of Faith, Mystery Initiate.",
    )
    val protectorOfThePeopleStory = FeatDef(
        id = "story_protector_of_the_people_story",
        name = "Protector of the People",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: Your community has come under persecution and requires considerable defense, or you have the Raiders, the Righting a Wrong, The War, or The Way Things Work background. You temporarily gain the Craft Construct feat for the purposes of building one golem to satisfy the goal of this story feat. You do not need to meet Craft Construct’s prerequisites, and it can’t be used as a prerequisite for any other crafting endeavor. Goal : Craft a golem of CR 5 or greater and donate it to your community for its defense against persecution. Completion Benefit(s) : You gain Craft Construct as a bonus feat without meeting its prerequisites and can use it for any purpose. The cost to build any construct that normally costs less than the cost of your donated golem is permanently reduced by 10%; the cost of the base materials is not reduced, however.",
    )
    val puppetMasterStory = FeatDef(
        id = "story_puppet_master_story",
        name = "Puppet Master",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have survived an encounter with a challenging foe without suffering significant harm by striking a deal (regardless of whether the deal was with the challenging foe or not), or have the Boss , the Liege Lord , or the Well-Connected Friend background. If you succeed at a Diplomacy check to make a request of a creature by 5 or more, the DCs of additional requests you attempt increase by 1 per request, rather than 5. Goal : Either thwart or decisively defeat an appropriate number of challenging foes as a direct result of bargains you have struck or control at least three leaders of settlements of at least 2,000 residents or similarly influential administrators for at least 6 months without being publicly exposed. Completion Benefit : If you succeed at a Diplomacy check to make a request of a creature, the DCs of additional requests you attempt increase by 1 per request, rather than 5.",
    )
    val redemptionStory = FeatDef(
        id = "story_redemption_story",
        name = "Redemption",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have lost class features by violating the code of conduct of a class that possesses such a code, or have the Dishonored Family background. As an immediate action , you can add a +1 bonus to the result of an ability check, attack roll , saving throw, or skill check you have just rolled by becoming shaken for 1 minute. You must choose before the result is revealed. Goal : Regain any lost class features and complete a quest to prove your worth. In the course of completing this quest, you must decisively defeat a challenging foe. The quest should relate in some fashion to the transgression that removed your class abilities or led to you being disgraced. Completion Benefit : You gain the ability to reroll a failed saving throw once per day. You must keep the result of the second roll, even if it is lower.",
    )
    val rivalStory = FeatDef(
        id = "story_rival_story",
        name = "Rival",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have at least one enemy who wishes to outdo you. If you have multiple rivals, the GM may keep the specific rival secret, or have many of your enemies work together against you. If your rival is not already a challenging foe, it either advances to become one or allies itself with others one or more creatures who are. Your striving pushes you to become ever more skillful. When you gain this feat, and every 2 character levels thereafter, either you gain 1 skill point or your Fame score increases by 1 (if your game uses the reputation and Fame system). Goal : Thwart your rival without anyone else directly interfering. Achieving your rival’s goal before her in a manner that humiliates her or completely steals her glory through your direct actions also qualifies. Completion Benefit : Once per day, you can take 20 on a single skill check as a standard action if the skill check is one that would allow you to take 20 . Thwarting you becomes an all-consuming goal for your rival. Your rival gains a +2 bonus on initiative checks, saving throws, and skill checks against you. Your rival attempts to steal or undermine accomplishments which you strive to achieve.",
    )
    val shamedStory = FeatDef(
        id = "story_shamed_story",
        name = "Shamed",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have been publicly embarrassed, or must have the Bastard Born background. If the embarrassment didn’t cause significant harm to your personal honor or social standing, it does not qualify for the feat prerequisites. The humiliation doesn’t need to have been unjustified. Being observed drives you to excel. When you’re in a conflict that is being observed by others not involved in the conflict, you gain a +1 bonus on attack rolls and skill checks. Goal : You can complete this goal in one of two fashions. First, thwart a chosen foe in a fashion that clearly establishes your superiority to the general public. Second, prove your worth another way, like gaining a title or becoming the chosen hero of a region. Completion Benefit : Your newfound confidence gives you temporary hit points equal to your character level. These temporary hit points last until lost and refresh any time you rest long enough for natural healing to occur, whether or not any healing actually occurs.",
    )
    val strongholdStory = FeatDef(
        id = "story_stronghold_story",
        name = "Stronghold",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have the Leadership feat and must lead at least 10 combat-capable followers (such as fighters or rangers ). You can spend a move action to give battle orders to your troops, granting creatures under your command within 60 feet your choice of a +1 morale bonus on attack rolls , a +1 dodge bonus to AC, or a +1 bonus on a single type of saving throw. All creatures must receive the same benefit. You can’t use this benefit on allies not under your command. This is a language-dependent , mind-affecting effect. Goal : Build or capture a stronghold capable of housing a force of at least 200 troops, and staff it with at least 100 combat-capable soldiers (or the equivalent) under your command. You must also provide food and water sufficient to survive at least a 6-month siege and a gold reserve sufficient for at least 6 months of wages if your troops require pay. Completion Benefit : Your battle order bonuses improve to +2, and the range of your orders increases to 120 feet. In addition, you can give two different orders to your troops. For example, you could grant your archers +2 on attack rolls while your front line gains a +2 bonus to AC.",
    )
    val supernaturalSpyStory = FeatDef(
        id = "story_supernatural_spy_story",
        name = "Supernatural Spy",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: Alchemist discovery, arcane discovery, arcanist exploit, or magus arcana class feature and you must either have observed a created magical effect you could not understand or have the Master Craftsman or the Unquenchable Hunger for Knowledge background. Treat your Intelligence , Wisdom , or Charisma score as 2 higher for the purpose of calculating the effects and save DCs of one of the following class features: alchemist discoveries, arcane discoveries, arcanist exploits, or magus arcana . You select both the ability score and class feature to be affected when you select this feat, and the choice cannot be changed. This increases the potency of the abilities but does not grant access to additional abilities. Goal : Learn a great supernatural secret, connected in some manner to an aspect of the class feature you selected with this story feat. Completion Benefit : When calculating the effect of the class feature selected with this feat, you treat your class level for the relevant class as 2 higher. This does not impact when you gain access to additional abilities tied to that class feature, only the effectiveness of abilities from the feature you already have.",
    )
    val thiefOfLegendStory = FeatDef(
        id = "story_thief_of_legend_story",
        name = "Thief of Legend",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have stolen at least 1,000 gp worth of treasure without being caught and kept mementos of these thefts worth at least 500 gp, or have the Greed background. Once per day when you attempt a Disable Device check to open a lock or Sleight of Hand check to pick a pocket, you can roll twice and take the better result. Goal : Steal a famous and well-guarded treasure worth at least 50,000 gp while leaving no evidence of your involvement behind. The treasure must be protected by a mix of at least 8 traps or challenging foes. Any guardians need not be defeated, merely bypassed. You don’t need to keep the treasure, and you can boast of the theft afterward. Completion Benefit : You gain the ability to reactively disarm a trap . When you trigger a trap , you can attempt a Disable Device check with a -5 penalty to interrupt the trap ‘s function, leaving it still armed but effectively preventing it from activating. You can use this ability a number of times per day equal to 3 + your Intelligence modifier. Since the trap is still armed, it might activate again if you don’t immediately back away or otherwise avoid repeating the act that set it off the first time.",
    )
    val townTamerStory = FeatDef(
        id = "story_town_tamer_story",
        name = "Town Tamer",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have 5 ranks in Intimidate and a personal motivation to clean up a particular town (such as an old friend calling in a favor, or seeking a place to settle down), or you must have the Bounty Hunter or Champion of the People background. Choose a particular settlement. When you’re in your chosen settlement, the DC of Intimidate checks made against you increases by 10. You gain a +1 bonus on attack rolls and a +1 dodge bonus to AC against undesirable elements like criminals or ruffians in your chosen settlement. This bonus increases to +2 for combat maneuver checks. Goal : Defeat 10 more troublemakers in your chosen settlement with a CR equal to your character level or higher, and in the process eliminate a serious criminal threat or otherwise clean up the streets. Completion Benefit : You gain the ability to designate a new chosen settlement as often as you wish. You must first live in a settlement for 1 week to make it your chosen settlement. In addition, you gain a +2 bonus on initiative checks and a +1 bonus on saving throws when in your chosen settlement.",
    )
    val trueLoveStory = FeatDef(
        id = "story_true_love_story",
        name = "True Love",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have found love with a person you can’t be with, have a current lover, or have the Current Lover, For Love, or The Lover background. Possible complications include distance, your love being with another, your feelings being unrequited, or your relationship being forbidden. You add 1 to the save DC and caster level of your spells and spell-like abilities with the emotion descriptor . In addition, you gain a +2 bonus on Sense Motive checks. If you have 10 or more ranks in Sense Motive , this bonus increases to +4. Goal : Find a way to be with your true love (even if you can’t formally wed). Completion Benefit : The inspiration of knowing your love waits for your return gives you a +2 bonus on attack rolls , saving throws, and skill checks whenever you are below a quarter of your total hit points (not counting any temporary hit points ). You lose this completion benefit if your relationship with your true love comes to an end for any reason, including death. At the GM’s discretion, you can find true love with a person other than the one you designated when you chose this feat. In this case, the love you initially chose was wrong for you, but this became obvious only when you found the one truly meant for you.",
    )
    val truthSeekerStory = FeatDef(
        id = "story_truth_seeker_story",
        name = "Truth-Seeker",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have visited a ruin or forgotten place that has been abandoned for at least five times as long as you’ve been alive. You gain a +2 bonus on all Knowledge (history) checks. If you have 10 or more ranks in Knowledge (history), this bonus increases to +4. Goal : You must discover, explore, and publicly reveal an important secret that has been unknown to the world for at least 100 years. Completion Benefit(s) : Whenever you pass within 10 feet of a secret door, you receive an immediate Perception check to notice the passage. This check should be made in secret by the GM. In addition, whenever you attempt a Will save to disbelieve an illusion , you may roll twice and take the better result. Suggested Traits : Avid Reader, Mystery Initiate, Skeptic.",
    )
    val twistedLoveStory = FeatDef(
        id = "story_twisted_love_story",
        name = "Twisted Love",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You resemble a lost loved one of an evil creature who would otherwise be a challenging foe. The likeness is close enough for you to be mistaken as the former loved one’s reincarnation, or you might be that loved one reborn in a new life. Alternately, the creature might be a former lover who has become evil and wishes to resume the relationship. This unwanted relationship must be contrary to your alignment or long-term goals. Thematically appropriate backgrounds include Born out of Time, Current Lover, Reincarnated, The Lover, and Troubled First Love. You gain a +2 bonus on saving throws against enchantment effects and a +2 bonus on Bluff and Diplomacy checks to influence your would-be love or her minions and servants. Goal : You must break the heart of your pursuer in a dramatic and significant manner. This requires you to interact closely and frequently enough with the entity to cause her to become emotionally compromised or vulnerable. A simple rebuff or refusal of her affections is insufficient to satisfy this goal and might only further drive the obsessed creature to capture you, cast charm spells upon you, corrupt you, or transform you in a way that would make you more sympathetic to her. Completion Benefit(s) : You retain your +2 bonus on saving throws against enchantment effects. If you succeed at a Will save against such an effect, the caster does not learn that you succeeded at your saving throw (effects such as detect magic and analyze dweomer still work normally).",
    )
    val unforgottenStory = FeatDef(
        id = "story_unforgotten_story",
        name = "Unforgotten",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have a close relative, spouse, or other person dear to your heart who never returned from a journey, was captured, or otherwise vanished with little trace, or you have the Major Disaster background. Your dogged determination reduces any nonlethal damage you take by 1 point, to a minimum of 1 point of nonlethal damage . You also gain a +1 bonus on Will saves. Goal : Find your lost loved one alive, and in the process, decisively defeat a challenging foe who kept you apart. Completion Benefit : You gain a +1 bonus on all saving throws, replacing the +1 bonus on Will saves. If you find your loved one dead, you lose all benefits from this feat until you put the body and possibly soul to proper rest. Putting the body to rest restores the completion benefit, but you don’t regain the ability to reduce nonlethal damage .",
    )
    val vengeanceStory = FeatDef(
        id = "story_vengeance_story",
        name = "Vengeance",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have a close family member or other loved one slain by a specific challenging foe or that foe’s minions, or have the Raiders or Vengeance background. You gain a +1 bonus on saving throws , attack rolls , and weapon damage rolls against your chosen foe and known minions of that foe. Goal : Thwart your chosen foe. Completion Benefit : You gain a +1 bonus on all saving throws . This bonus stacks with this feat’s bonus against your foe and its minions, should they survive.",
    )
    val wilyWarriorStory = FeatDef(
        id = "story_wily_warrior_story",
        name = "Wily Warrior",
        types = setOf(FeatType.STORY),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 1),
            Prerequisite.HasSkillRanks("sense_motive", 1),
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Bluff 1 rank, Sense Motive 1 rank, base attack bonus +1, or you must have the Military Strategist background. Once per day, you can use your ranks in Sense Motive in place of your total Will saving throw modifier when attempting a Will save. You must decide to use this ability prior to attempting the saving throw. Goal : Thwart an appropriate number of challenging foes after getting a negative hunch about them when they attempted to deceive you or after ambushing them. Completion Benefit : The DC of Bluff and Intimidate checks attempted against you increase by 5.",
    )
    val wretchedCuratorStory = FeatDef(
        id = "story_wretched_curator_story",
        name = "Wretched Curator",
        types = setOf(FeatType.STORY),
        benefit = "Prerequisite: You must have purchased a scroll or spellbook containing a spell with the evil descriptor in a place where such dealings are illegal, or must have the Secret Society Inductee or Diabolical Upbringing background. You can always purchase potions and scrolls of spells with the evil descriptor at a 10% discount, even if they are not normally available in a settlement because of its size or the local laws. You gain a +4 bonus on Knowledge (arcana), Spellcraft , and Use Magic Device checks related to spells with the evil descriptor or evil written works. Goal : You must own scrolls of spells with the evil descriptor or tomes of forbidden lore worth a total of 50 gp per character level, and be the primary caster of a successful occult ritual of at least 5th level that has the evil descriptor . Completion Benefit(s) : Every time you cast a spell with the evil descriptor , you can remove that descriptor from the spell and treat yourself as a neutral-aligned caster for the purpose of determining the spell’s effects, circumventing defenses such as protection from evil and preventing detection via detect evil and similar effects. If you cast a spell with the evil descriptor and do not remove that descriptor, you instead gain 2 temporary hit points per spell level.",
    )

    val all: List<FeatDef> = listOf(
        accursedStory, apotheosisStory, arisenStory, artifactHunterStory, ascendantStory, battlefieldHealerStory,
        betrayedStory, blessedStory, championStory, childOfTwoWorldsStory, conciliatorStory, crisisOfConscienceStory,
        cursedLoveStory, damnedStory, deadInsideStory, denyTheReaperStory, dragonTouchedStory, dynastyFounderStory,
        eldritchResearcherStory, enemyCultStory, explorerStory, fearlessZealStory, feralHeartStory, foeslayerStory,
        forgottenPastStory, ghostGuideStory, giantVendettaStory, glimpseBeyondStory, gruesomeButcherStory, inerrantJusticeStory,
        infiltratorStory, innocentBloodStory, liberatorStory, lostLegacyStory, magicalEnigmaStory, magnumOpusStory,
        monumentBuilderStory, nationBuilderStory, nemesisStory, objectOfLegendStory, otherworldyInfluenceStory, overachieverStory,
        planarTravelerStory, prophetStory, protectorOfThePeopleStory, puppetMasterStory, redemptionStory, rivalStory,
        shamedStory, strongholdStory, supernaturalSpyStory, thiefOfLegendStory, townTamerStory, trueLoveStory,
        truthSeekerStory, twistedLoveStory, unforgottenStory, vengeanceStory, wilyWarriorStory, wretchedCuratorStory,
    )
}

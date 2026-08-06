package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType

object AchievementFeats {
    val allGnollsMustDieAchievement = FeatDef(
        id = "achievement_all_gnolls_must_die_achievement",
        name = "All Gnolls Must Die",
        types = setOf(FeatType.ACHIEVEMENT),
        benefit = "Prerequisite: Deliver the killing blow to 20 gnolls, hyenas, dire hyenas, werehyenas, jackalweres, or minions of an evil god or goddess. As long as you carry some sort of trophy harvested from a gnoll (a necklace of ears, a set of teeth, a magic weapon taken from a chieftain, etc.), you gain a +2 morale bonus on all Will saves. You also gain a +2 competence bonus on attack roll s and weapon damage rolls against gnolls, hyenas, dire hyenas, werehyenas, jackalweres, and minions of evil gods.",
    )
    val chainbreakerAchievement = FeatDef(
        id = "achievement_chainbreaker_achievement",
        name = "Chainbreaker",
        types = setOf(FeatType.ACHIEVEMENT),
        benefit = "Prerequisite: Over the course of at least five different occasions, free a cumulative total of 50+ sentient beings held in unjust captivity. When in combat with an opponent that you know owns or trades in slaves, once per round you may add a bonus to damage rolls for a melee attack, ranged attack, or targeted spell against that opponent. This bonus damage is +1 for every four Hit Dice you have.",
    )
    val devilSFoeAchievement = FeatDef(
        id = "achievement_devil_s_foe_achievement",
        name = "Devil’s Foe",
        types = setOf(FeatType.ACHIEVEMENT),
        benefit = "Prerequisite: Face 10 different devils in combat and take damage or suffer some other sort of injury from five or more attacks made by each one without falling unconscious , fleeing, or otherwise becoming unable to strike back at them. Your attacks count as Good -aligned for the purposes of bypassing the damage reduction of devils.",
    )
    val flameTestedSurvivorAchievement = FeatDef(
        id = "achievement_flame_tested_survivor_achievement",
        name = "Flame-Tested Survivor",
        types = setOf(FeatType.ACHIEVEMENT),
        benefit = "Prerequisite: Knocked unconscious or killed by fire damage at least 10 times. Your history with fire has attracted the attention of a powerful but mysterious guardian spirit from the Elemental Plane of Water. This spirit grants you fire resistance 5, and you gain a +2 bonus on all saving throws made to resist fire effects.",
    )
    val giftedMesmeristAchievement = FeatDef(
        id = "achievement_gifted_mesmerist_achievement",
        name = "Gifted Mesmerist",
        types = setOf(FeatType.ACHIEVEMENT),
        benefit = "Prerequisite: Successfully affect 25 different targets with charm or compulsion spells. Choose any one charm or compulsion spell you can cast. You can use this spell once per day as a spell-like ability. Your caster level and DC for this spell-like ability is the same as if you were casting the spell. Each time you gain a level in a spellcasting class, you may replace your current charm or compulsion spell-like ability with a new one.",
    )
    val graverisenAchievement = FeatDef(
        id = "achievement_graverisen_achievement",
        name = "Grave-Risen",
        types = setOf(FeatType.ACHIEVEMENT),
        benefit = "Prerequisite: Die and be brought back at least twice. You gain a single-use supernatural ability to save yourself from death. The next time you would be killed, you may use this ability, leaving you alive and otherwise unaffected by the attack that would have killed you, even against effects with no saving throw. This does not require an action, and works even if you are helpless or unconscious . If you die and are brought back to life, you gain another single use of this ability. You can only have one use of this ability unspent at any time; any others you might accrue beyond the first are lost.",
    )
    val healerSTouchAchievement = FeatDef(
        id = "achievement_healer_s_touch_achievement",
        name = "Healer’s Touch",
        types = setOf(FeatType.ACHIEVEMENT),
        benefit = "Prerequisite: Cure a cumulative total of 1,000 points of damage for other creatures using healing spells. Dealing damage slows progress toward this goal achievement; for every 1 point of damage you deal to another creature, reduce your cumulative healing total by 2. When you cast a healing spell to heal a target other than yourself, the spell is maximized as though using the Maximize Spell effect. This does not increase your casting time for the spell. When you cast a healing spell to damage a target, the spell is not maximized but its saving throw DC increases by +4. There may be an opposite version of this feat allowing casters using negative energy to heal undead.",
    )
    val historyOfScarsAchievement = FeatDef(
        id = "achievement_history_of_scars_achievement",
        name = "History of Scars",
        types = setOf(FeatType.ACHIEVEMENT),
        benefit = "Prerequisite: Take a cumulative total of 1,000 points of damage. Magical healing offsets this running total; for every 5 points of magical healing you receive, reduce your cumulative damage total by 1. Your thick scars impart a –2 penalty on all Charisma -based skill checks, but increase your natural armor bonus by +2.",
    )
    val knightsCandidateAchievement = FeatDef(
        id = "achievement_knights_candidate_achievement",
        name = "Knights Candidate",
        types = setOf(FeatType.ACHIEVEMENT),
        prerequisites = listOf(
            Prerequisite.MinCharacterLevel(5),
        ),
        benefit = "Prerequisite: Character level 5th, convince four different knights and either a member of the council or a town mayor to write letters of commendation on your behalf. Choose one order of knights you hope to join. You gain a specific benefit based on this choice.",
    )
    val liftingHandsOfGod = FeatDef(
        id = "achievement_lifting_hands_of_god",
        name = "Lifting Hands of God",
        types = setOf(FeatType.ACHIEVEMENT),
        benefit = "Prerequisite: Take at least 10d6 falling damage on three different occasions and survive. When you cast a healing spell on an unharmed creature, it briefly manifests as a pair of wings made of golden light. The spell’s duration becomes “1 hour or until discharged.” For the next hour, the spell remains on the target, triggering automatically as a swift action if the creature takes damage or experiences an effect that the spell could cure, mitigate, or remove (which causes the wings of light to appear briefly).",
    )
    val relentlessButcherAchievement = FeatDef(
        id = "achievement_relentless_butcher_achievement",
        name = "Relentless Butcher",
        types = setOf(FeatType.ACHIEVEMENT),
        benefit = "Prerequisite: Confirm at least 50 critical hits. When you confirm a critical hit, that opponent must make a Fortitude save (DC = 10 + your Strength or Dexterity modifier) or be stunned for 1 round.",
    )

    val all: List<FeatDef> = listOf(
        allGnollsMustDieAchievement, chainbreakerAchievement, devilSFoeAchievement, flameTestedSurvivorAchievement, giftedMesmeristAchievement, graverisenAchievement,
        healerSTouchAchievement, historyOfScarsAchievement, knightsCandidateAchievement, liftingHandsOfGod, relentlessButcherAchievement,
    )
}

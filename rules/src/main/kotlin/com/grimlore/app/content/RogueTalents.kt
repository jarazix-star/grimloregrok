package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef

/** Core Rulebook rogue talents and advanced talents. Nested selections (a spell, weapon, skill,
 * or bonus feat chosen by a talent) are retained in rules text pending dependent-choice support. */
object RogueTalents {
    const val TALENT = "rogue_talent"
    const val ADVANCED = "rogue_advanced_talent"

    val repeatableTalentIds: Set<String> = setOf(
        "rogue_talent_combat_trick",
        "rogue_talent_minor_magic",
        "rogue_talent_major_magic",
        "rogue_advanced_talent_feat",
        "rogue_advanced_talent_skill_mastery",
    )

    private fun talent(
        id: String,
        name: String,
        description: String,
        prerequisites: List<Prerequisite> = emptyList(),
        grantedFeatIds: Set<String> = emptySet(),
    ) = SelectableOptionDef(
        "rogue_talent_$id", TALENT, name, description,
        grantedFeatIds = grantedFeatIds,
        prerequisites = prerequisites,
    )

    private fun advanced(
        id: String,
        name: String,
        description: String,
        prerequisites: List<Prerequisite> = emptyList(),
    ) = SelectableOptionDef(
        "rogue_advanced_talent_$id", ADVANCED, name, description,
        prerequisites = listOf(
            Prerequisite.AnyOf(
                listOf(
                    Prerequisite.HasClassLevel("rogue", 10),
                    Prerequisite.HasClassLevel(UnchainedClasses.ROGUE_ID, 10),
                ),
            ),
        ) + prerequisites,
    )

    val all = listOf(
        talent("bleeding_attack", "Bleeding Attack", "Sneak attacks can cause ongoing bleed damage equal to the number of sneak attack dice."),
        talent("combat_trick", "Combat Trick", "Gain one combat feat for which the rogue qualifies."),
        talent("fast_stealth", "Fast Stealth", "Move at full speed while using Stealth without the normal penalty."),
        talent("finesse_rogue", "Finesse Rogue", "Gain Weapon Finesse as a bonus feat.", grantedFeatIds = setOf("weapon_finesse")),
        talent("ledge_walker", "Ledge Walker", "Move along narrow surfaces at full speed without becoming flat-footed while balancing."),
        talent("major_magic", "Major Magic", "Cast one chosen 1st-level sorcerer/wizard spell as a spell-like ability twice per day; caster level equals rogue level and save DC is 11 + Intelligence modifier.", prerequisites = listOf(Prerequisite.HasSelection("rogue_talent_minor_magic"), Prerequisite.MinAbilityScore(Ability.INT, 11))),
        talent("minor_magic", "Minor Magic", "Cast one chosen 0-level sorcerer/wizard spell as a spell-like ability three times per day; caster level equals rogue level and save DC is 10 + Intelligence modifier.", prerequisites = listOf(Prerequisite.MinAbilityScore(Ability.INT, 10))),
        talent("quick_disable", "Quick Disable", "Disable a trap in half the normal time, with a minimum of 1 round."),
        talent("resiliency", "Resiliency", "Once per day when reduced below 0 hit points, gain temporary hit points equal to rogue level."),
        talent("rogue_crawl", "Rogue Crawl", "Move at half speed while prone; this movement provokes normally, and crawling cannot include a 5-foot step."),
        talent("slow_reactions", "Slow Reactions", "A creature damaged by the rogue's sneak attack cannot make attacks of opportunity for 1 round."),
        talent("stand_up", "Stand Up", "Stand from prone as a free action that still provokes attacks of opportunity."),
        talent("surprise_attack", "Surprise Attack", "During the surprise round, treat opponents as flat-footed even if they have already acted."),
        talent("trap_spotter", "Trap Spotter", "Receive an automatic Perception check to notice traps when within 10 feet."),
        talent("weapon_training", "Weapon Training", "Gain Weapon Focus with one weapon as a bonus feat."),

        advanced("crippling_strike", "Crippling Strike", "Sneak attacks deal 2 points of Strength damage."),
        advanced("defensive_roll", "Defensive Roll", "Once per day, attempt a Reflex save to take half damage from a blow that would reduce the rogue to 0 or fewer hit points."),
        advanced("dispelling_attack", "Dispelling Attack", "A creature damaged by sneak attack is affected by targeted dispel magic against its lowest-level active spell; caster level equals rogue level.", prerequisites = listOf(Prerequisite.HasSelection("rogue_talent_major_magic"))),
        advanced("feat", "Feat", "Gain any feat for which the rogue qualifies."),
        advanced("improved_evasion", "Improved Evasion", "Take no damage on a successful Reflex save and only half damage on a failed save."),
        advanced("opportunist", "Opportunist", "Once per round, make an attack of opportunity against a creature just damaged in melee by an ally."),
        advanced("skill_mastery", "Skill Mastery", "Choose a number of skills equal to 3 + Intelligence modifier and take 10 with them even under stress."),
        advanced("slippery_mind", "Slippery Mind", "Retry a failed saving throw against an enchantment 1 round later."),
    )
}

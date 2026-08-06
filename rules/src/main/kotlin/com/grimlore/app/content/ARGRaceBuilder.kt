package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.RaceBuilderCategory
import com.grimlore.app.model.RaceBuilderTraitDef
import com.grimlore.app.model.Size
import com.grimlore.app.model.SkillId
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Advanced Race Guide Chapter 4 Race Builder - starter-set catalog (see RaceBuilderContent.kt's
 * doc comment for scope). Every RP cost and description below is verified against the source PDF
 * (2nd printing) page-by-page, not reconstructed from memory.
 */
object ARGRaceBuilder {
    private fun trait(
        id: String,
        name: String,
        category: RaceBuilderCategory,
        rpCost: Int,
        description: String,
        prerequisites: String = "",
        size: Size? = null,
        baseSpeed: Int? = null,
        speedDelta: Int = 0,
        abilityModifiers: Map<Ability, Int> = emptyMap(),
        modifiers: List<StatModifier> = emptyList(),
    ) = RaceBuilderTraitDef(id, name, category, rpCost, prerequisites, description, size, baseSpeed, speedDelta, abilityModifiers, modifiers)

    private fun skillBonus(amount: Int, skillId: SkillId) = listOf(StatModifier(StatTarget.SKILL, amount, skillId, BonusType.RACIAL))

    // --- Type (mandatory quality) ---------------------------------------------------------
    private val types = listOf(
        trait("type_aberration", "Aberration", RaceBuilderCategory.TYPE, 3, "Aberrations have the darkvision 60 feet racial trait. Aberrations breathe, eat, and sleep."),
        trait("type_construct", "Construct", RaceBuilderCategory.TYPE, 20, "No Constitution score (treated as 10). Low-light vision and darkvision 60 feet. Immune to mind-affecting effects, most Fortitude-save effects, ability damage/drain, fatigue, exhaustion, energy drain, nonlethal damage, and death from massive damage (destroyed at 0 hp instead). Cannot be raised or resurrected. Gains bonus hit points by size (Small +10, Medium +20, Large +30). Doesn't breathe, eat, or sleep unless choosing to for a beneficial effect."),
        trait("type_dragon", "Dragon", RaceBuilderCategory.TYPE, 10, "Dragons have the darkvision 60 feet and low-light vision racial traits. Dragons are immune to magical sleep effects and paralysis effects. Dragons breathe, eat, and sleep."),
        trait("type_fey", "Fey", RaceBuilderCategory.TYPE, 2, "Fey have the low-light vision racial trait. Fey breathe, eat, and sleep."),
        trait("type_half_construct", "Half-Construct", RaceBuilderCategory.TYPE, 7, "+2 racial bonus on saves against disease, mind-affecting effects, poison, and effects causing exhaustion or fatigue. Cannot be raised or resurrected. Doesn't breathe, eat, or sleep unless choosing to for a beneficial effect. Can be added to any type except construct/undead as a subtype."),
        trait("type_half_undead", "Half-Undead", RaceBuilderCategory.TYPE, 5, "Darkvision 60 feet. +2 racial bonus on saves against disease and mind-affecting effects. No penalty from energy drain (though still killable by accrued negative levels equal to or exceeding Hit Dice); negative levels are removed after 24 hours without an additional save. Harmed by positive energy, healed by negative energy. Can be added to any type except construct/undead as a subtype."),
        trait("type_humanoid", "Humanoid", RaceBuilderCategory.TYPE, 0, "Humanoids breathe, eat, and sleep. Requires picking at least one subtype (e.g. human, elf, goblinoid) to match the race being built."),
        trait("type_monstrous_humanoid", "Monstrous Humanoid", RaceBuilderCategory.TYPE, 3, "Monstrous humanoids have the darkvision 60 feet racial trait. Monstrous humanoids breathe, eat, and sleep."),
        trait("type_outsider_native", "Outsider (Native)", RaceBuilderCategory.TYPE, 3, "Native outsiders have the darkvision 60 feet racial trait. Native outsiders breathe, eat, and sleep. Optionally tied to a single Outer Plane (e.g. tieflings to Abaddon/the Abyss/Hell), which can serve as a prerequisite for other racial traits."),
        trait("type_plant", "Plant", RaceBuilderCategory.TYPE, 10, "Plants have the low-light vision racial trait. Immune to mind-affecting effects, paralysis, poison, polymorph, sleep effects, and stunning. Breathe and eat, but don't need to sleep unless choosing to for a beneficial effect."),
        trait("type_undead", "Undead", RaceBuilderCategory.TYPE, 16, "No Constitution score (uses Charisma in its place for hp/Fort saves/Con-based abilities). Darkvision 60 feet. Immune to mind-affecting effects, bleed damage, death effects, disease, paralysis, poison, sleep effects, stunning, nonlethal damage, ability drain/damage to Con/Dex/Str, exhaustion, fatigue, and most Fortitude-save effects. Harmed by positive energy, healed by negative energy. Not affected by raise dead/reincarnate (resurrection/true resurrection can restore it to life). Doesn't breathe, eat, or sleep unless choosing to for a beneficial effect."),
    )

    // --- Size (mandatory quality) ---------------------------------------------------------
    private val sizes = listOf(
        trait("size_tiny", "Tiny", RaceBuilderCategory.SIZE, 4, "+2 size bonus to Dex, -2 size penalty to Str, +2 size bonus to AC and attack rolls, -2 to CMB/CMD, +8 size bonus on Stealth. 0 ft. natural reach; up to four Tiny characters share a square.", prerequisites = "Aberration, construct, dragon, fey, outsider (native), or plant type", size = Size.TINY),
        trait("size_small", "Small", RaceBuilderCategory.SIZE, 0, "+1 size bonus to AC and attack rolls, -1 to CMB/CMD, +4 size bonus on Stealth.", size = Size.SMALL),
        trait("size_medium", "Medium", RaceBuilderCategory.SIZE, 0, "No size bonuses or penalties.", size = Size.MEDIUM),
        trait("size_large", "Large", RaceBuilderCategory.SIZE, 7, "+2 size bonus to Str, -2 size penalty to Dex, -1 size penalty to AC and attack rolls, +1 to CMB/CMD, -4 size penalty on Stealth. 10-by-10-ft. space, 5 ft. reach.", prerequisites = "Humanoids taking this quality must have the giant subtype", size = Size.LARGE),
    )

    // --- Base Speed (mandatory quality) ----------------------------------------------------
    private val baseSpeeds = listOf(
        trait("speed_normal", "Normal Speed", RaceBuilderCategory.BASE_SPEED, 0, "Base speed of 30 feet.", baseSpeed = 30),
        trait("speed_slow", "Slow Speed", RaceBuilderCategory.BASE_SPEED, -1, "Base speed of 20 feet. If Medium, speed is never modified by armor or encumbrance.", baseSpeed = 20),
    )

    // --- Ability Score Quality (mandatory quality; reference-only, see model doc comment) --
    private val abilityScoreQualities = listOf(
        trait("ability_quality_advanced", "Advanced", RaceBuilderCategory.ABILITY_SCORE_QUALITY, 4, "Pick physical or mental ability scores: +2 to all three, +4 to one of the other type, -2 to one other of the other type.", prerequisites = "Advanced or monstrous power level"),
        trait("ability_quality_flexible", "Flexible", RaceBuilderCategory.ABILITY_SCORE_QUALITY, 2, "+2 to any two ability scores."),
        trait("ability_quality_greater_paragon", "Greater Paragon", RaceBuilderCategory.ABILITY_SCORE_QUALITY, 2, "+4 to one ability score, -2 to one physical ability score, -2 to one mental ability score."),
        trait("ability_quality_greater_weakness", "Greater Weakness", RaceBuilderCategory.ABILITY_SCORE_QUALITY, -3, "Pick physical or mental ability scores: -4 to one, -2 to another, +2 to the other type."),
        trait("ability_quality_human_heritage", "Human Heritage", RaceBuilderCategory.ABILITY_SCORE_QUALITY, 0, "+2 to any single ability score, chosen individually by each member at character creation.", prerequisites = "Human subtype"),
        trait("ability_quality_mixed_weakness", "Mixed Weakness", RaceBuilderCategory.ABILITY_SCORE_QUALITY, -2, "Pick physical or mental ability scores: +2/-2 within that type, and +2/-4 within the other type."),
        trait("ability_quality_paragon", "Paragon", RaceBuilderCategory.ABILITY_SCORE_QUALITY, 1, "+4 to a single ability score, -2 to all ability scores of the other category (all physical or all mental)."),
        trait("ability_quality_specialized", "Specialized", RaceBuilderCategory.ABILITY_SCORE_QUALITY, 1, "Pick physical or mental ability scores: +2 to two of that type, -2 to one of the other type."),
        trait("ability_quality_standard", "Standard", RaceBuilderCategory.ABILITY_SCORE_QUALITY, 0, "+2 to one physical ability score, +2 to one mental ability score, -2 to any other ability score."),
        trait("ability_quality_weakness", "Weakness", RaceBuilderCategory.ABILITY_SCORE_QUALITY, -1, "+2 to one physical ability score, +2 to one mental ability score, -4 to any other ability score."),
    )

    // --- Language (mandatory quality) ------------------------------------------------------
    private val languages = listOf(
        trait("language_standard", "Standard", RaceBuilderCategory.LANGUAGE, 0, "Starts with Common plus racial language (if any); choose up to seven bonus languages."),
        trait("language_xenophobic", "Xenophobic", RaceBuilderCategory.LANGUAGE, 0, "Starts with racial language only (or Common if none); choose up to four bonus languages, one of which must be Common."),
        trait("language_linguist", "Linguist", RaceBuilderCategory.LANGUAGE, 1, "Starts with Common plus racial language (if any); high-Intelligence members can learn any language (except secret languages)."),
    )

    // --- Ability Score Racial Traits (optional; the only ability-modifying traits with one
    // unambiguous effect - see the model's doc comment for why the Quality category above isn't
    // similarly structured) ---
    private val abilityScoreTraits = listOf(
        trait("ability_trait_advanced_str", "Advanced Strength", RaceBuilderCategory.ABILITY_SCORE_TRAIT, 4, "+2 racial bonus to Strength.", abilityModifiers = mapOf(Ability.STR to 2)),
        trait("ability_trait_advanced_dex", "Advanced Dexterity", RaceBuilderCategory.ABILITY_SCORE_TRAIT, 4, "+2 racial bonus to Dexterity.", abilityModifiers = mapOf(Ability.DEX to 2)),
        trait("ability_trait_advanced_con", "Advanced Constitution", RaceBuilderCategory.ABILITY_SCORE_TRAIT, 4, "+2 racial bonus to Constitution.", abilityModifiers = mapOf(Ability.CON to 2)),
        trait("ability_trait_advanced_int", "Advanced Intelligence", RaceBuilderCategory.ABILITY_SCORE_TRAIT, 4, "+2 racial bonus to Intelligence.", abilityModifiers = mapOf(Ability.INT to 2)),
        trait("ability_trait_advanced_wis", "Advanced Wisdom", RaceBuilderCategory.ABILITY_SCORE_TRAIT, 4, "+2 racial bonus to Wisdom.", abilityModifiers = mapOf(Ability.WIS to 2)),
        trait("ability_trait_advanced_cha", "Advanced Charisma", RaceBuilderCategory.ABILITY_SCORE_TRAIT, 4, "+2 racial bonus to Charisma.", abilityModifiers = mapOf(Ability.CHA to 2)),
    )

    // --- Defense Racial Traits (optional) ---------------------------------------------------
    private val defenseTraits = listOf(
        trait("defense_natural_armor", "Natural Armor", RaceBuilderCategory.DEFENSE, 2, "+1 natural armor bonus to AC.", modifiers = listOf(StatModifier(StatTarget.ARMOR_CLASS, 1, bonusType = BonusType.NATURAL_ARMOR), StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 1, bonusType = BonusType.NATURAL_ARMOR))),
        trait("defense_defensive_training_greater", "Defensive Training, Greater", RaceBuilderCategory.DEFENSE, 4, "+2 dodge bonus to AC.", modifiers = listOf(StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.DODGE), StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 2, bonusType = BonusType.DODGE))),
        trait("defense_battle_hardened", "Battle-Hardened", RaceBuilderCategory.DEFENSE, 4, "+1 bonus to CMD.", modifiers = listOf(StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, 1))),
        trait("defense_fearless", "Fearless", RaceBuilderCategory.DEFENSE, 1, "+2 racial bonus on all saving throws against fear effects. Stacks with lucky (greater or lesser)."),
        trait("defense_lucky_lesser", "Lucky, Lesser", RaceBuilderCategory.DEFENSE, 2, "+1 racial bonus on all saving throws.", modifiers = listOf(StatModifier(StatTarget.SAVE_FORTITUDE, 1, bonusType = BonusType.LUCK), StatModifier(StatTarget.SAVE_REFLEX, 1, bonusType = BonusType.LUCK), StatModifier(StatTarget.SAVE_WILL, 1, bonusType = BonusType.LUCK))),
        trait("defense_lucky_greater", "Lucky, Greater", RaceBuilderCategory.DEFENSE, 4, "+2 racial bonus on all saving throws.", modifiers = listOf(StatModifier(StatTarget.SAVE_FORTITUDE, 2, bonusType = BonusType.LUCK), StatModifier(StatTarget.SAVE_REFLEX, 2, bonusType = BonusType.LUCK), StatModifier(StatTarget.SAVE_WILL, 2, bonusType = BonusType.LUCK))),
        trait("defense_resistant", "Resistant", RaceBuilderCategory.DEFENSE, 2, "+2 racial bonus on saving throws against mind-affecting effects and poison."),
        trait("defense_hardy", "Hardy", RaceBuilderCategory.DEFENSE, 3, "+2 racial bonus on saving throws against poison, spells, and spell-like abilities.", prerequisites = "At least a +2 racial bonus to Constitution"),
        trait("defense_illusion_resistance", "Illusion Resistance", RaceBuilderCategory.DEFENSE, 1, "+2 racial bonus on saving throws against illusion spells or effects."),
        trait("defense_poison_resistance", "Poison Resistance", RaceBuilderCategory.DEFENSE, 3, "Racial bonus on saving throws against poison effects equal to the race's Hit Dice."),
        trait("defense_spell_resistance_lesser", "Spell Resistance, Lesser", RaceBuilderCategory.DEFENSE, 2, "Spell resistance equal to 6 + character level."),
        trait("defense_spell_resistance_greater", "Spell Resistance, Greater", RaceBuilderCategory.DEFENSE, 3, "Spell resistance equal to 11 + character level."),
        trait("defense_stability", "Stability", RaceBuilderCategory.DEFENSE, 1, "+4 racial bonus to CMD when resisting bull rush or trip attempts while standing on the ground."),
        trait("defense_damage_reduction", "Damage Reduction", RaceBuilderCategory.DEFENSE, 4, "DR 5/magic (can be increased to DR 10/magic for +2 RP; the bypass type can be changed to an alignment for +2 RP if the race is a native outsider tied to the matching plane)."),
        trait("defense_fast_healing", "Fast Healing", RaceBuilderCategory.DEFENSE, 6, "Regains 1 hit point each round, like fast healing. Doesn't restore hp lost from starvation/thirst/suffocation or regrow lost parts; continues even below 0 hp until death."),
    )

    // --- Feat and Skill Racial Traits (optional) --------------------------------------------
    private val featAndSkillTraits = listOf(
        trait("featskill_skill_bonus", "Skill Bonus", RaceBuilderCategory.FEAT_AND_SKILL, 2, "Pick a single skill: +2 racial bonus on checks with it. (Alternatively two related skills at +1 each - not modeled here, pick the single-skill option.) Can be taken up to three times for different skills."),
        trait("featskill_skilled", "Skilled", RaceBuilderCategory.FEAT_AND_SKILL, 4, "+1 additional skill rank at 1st level and +1 additional skill rank every level thereafter."),
        trait("featskill_skill_training", "Skill Training", RaceBuilderCategory.FEAT_AND_SKILL, 1, "Pick up to two skills; they are always class skills for members of this race."),
        trait("featskill_stalker", "Stalker", RaceBuilderCategory.FEAT_AND_SKILL, 1, "Perception and Stealth are always class skills."),
        trait("featskill_flexible_bonus_feat", "Flexible Bonus Feat", RaceBuilderCategory.FEAT_AND_SKILL, 4, "Members select one extra feat at 1st level."),
        trait("featskill_static_bonus_feat", "Static Bonus Feat", RaceBuilderCategory.FEAT_AND_SKILL, 2, "Choose one feat with no prerequisites; all members gain it as a bonus feat at 1st level."),
        trait("featskill_focused_study", "Focused Study", RaceBuilderCategory.FEAT_AND_SKILL, 4, "Gain Skill Focus (chosen skill) as a bonus feat at 1st, 8th, and 16th level."),
        trait("featskill_nimble_attacks", "Nimble Attacks", RaceBuilderCategory.FEAT_AND_SKILL, 2, "Gain Weapon Finesse as a bonus feat."),
        trait("featskill_quick_reactions", "Quick Reactions", RaceBuilderCategory.FEAT_AND_SKILL, 2, "Gain Improved Initiative as a bonus feat."),
        trait("featskill_shards_of_the_past", "Shards of the Past", RaceBuilderCategory.FEAT_AND_SKILL, 5, "Pick two skills: +2 racial bonus on both, and both are always class skills."),
        trait("featskill_silver_tongued", "Silver Tongued", RaceBuilderCategory.FEAT_AND_SKILL, 3, "+2 bonus on Diplomacy and Bluff checks; Diplomacy attitude shifts can move up to three steps instead of two.", modifiers = skillBonus(2, "diplomacy") + skillBonus(2, "bluff")),
        trait("featskill_water_child", "Water Child", RaceBuilderCategory.FEAT_AND_SKILL, 4, "+4 racial bonus on Swim checks, can always take 10 while swimming, may choose Aquan as a bonus language.", modifiers = skillBonus(4, "swim")),
    )

    // --- Magical Racial Traits (optional; mostly narrative spell-like-ability grants, left as
    // reference text - see the model's "only compile what's safe" discipline) ---
    private val magicalTraits = listOf(
        trait("magical_arcane_focus", "Arcane Focus", RaceBuilderCategory.MAGICAL, 1, "+2 racial bonus on concentration checks to cast arcane spells defensively."),
        trait("magical_change_shape_lesser", "Change Shape, Lesser", RaceBuilderCategory.MAGICAL, 3, "Supernatural ability to assume the appearance of a single static humanoid form of the race's size, as alter self but without adjusting ability scores; +10 racial bonus on Disguise checks to appear as that person.", prerequisites = "Aberration, dragon, fey, humanoid, or monstrous humanoid type"),
        trait("magical_change_shape_greater", "Change Shape, Greater", RaceBuilderCategory.MAGICAL, 6, "Supernatural ability to assume the appearance of any Small or Medium humanoid, as alter self, without adjusting ability scores.", prerequisites = "Aberration, dragon, fey, humanoid, or monstrous humanoid type"),
        trait("magical_dreamspeaker", "Dreamspeaker", RaceBuilderCategory.MAGICAL, 2, "+1 to save DCs of divination spells and sleep-effect spells cast. Cha 15+ members can cast dream once per day as a spell-like ability."),
        trait("magical_envoy", "Envoy", RaceBuilderCategory.MAGICAL, 1, "Int 11+ members gain comprehend languages, detect magic, detect poison, and read magic, each 1/day as spell-like abilities."),
        trait("magical_object_of_desire", "Object of Desire", RaceBuilderCategory.MAGICAL, 1, "+1 caster level when casting charm person and charm monster."),
        trait("magical_spell_like_ability_lesser", "Spell-Like Ability, Lesser", RaceBuilderCategory.MAGICAL, 1, "Choose a 2nd-level or lower spell that doesn't attack or deal damage; usable once per day as a spell-like ability at character level. Costs RP equal to the spell's level (minimum 1); can be taken up to three times for different spells."),
        trait("magical_spell_like_ability_greater", "Spell-Like Ability, Greater", RaceBuilderCategory.MAGICAL, 3, "Choose a 3rd- or 4th-level spell that doesn't attack or deal damage; usable once per day as a spell-like ability at character level. Costs RP equal to the spell's level; can be taken up to three times for different spells."),
        trait("magical_constant_spell_like_divination", "Constant Spell-Like Divination", RaceBuilderCategory.MAGICAL, 3, "Choose detect magic, detect poison, detect secret doors, or detect undead; usable as a constant spell-like ability at character level."),
    )

    // --- Movement Racial Traits (optional) --------------------------------------------------
    private val movementTraits = listOf(
        trait("movement_fast", "Fast", RaceBuilderCategory.MOVEMENT, 1, "+10 ft. bonus to base speed. Can be taken more than once; each additional time costs +1 RP more and stacks.", prerequisites = "Normal speed", speedDelta = 10),
        trait("movement_climb", "Climb", RaceBuilderCategory.MOVEMENT, 2, "Climb speed of 20 feet, granting the usual +8 racial bonus on Climb checks."),
        trait("movement_swim", "Swim", RaceBuilderCategory.MOVEMENT, 2, "Swim speed of 30 feet, granting the usual +8 racial bonus on Swim checks."),
        trait("movement_burrow", "Burrow", RaceBuilderCategory.MOVEMENT, 3, "Burrow speed of 20 feet. Can be taken twice; the second time increases it to 30 feet.", prerequisites = "Normal speed"),
        trait("movement_flight", "Flight", RaceBuilderCategory.MOVEMENT, 4, "Fly speed of 30 feet, clumsy maneuverability. Can be taken more than once; each additional 2 RP adds +10 ft. and improves maneuverability by one step."),
        trait("movement_sprinter", "Sprinter", RaceBuilderCategory.MOVEMENT, 1, "+10 ft. racial bonus to speed when charging, running, or withdrawing.", prerequisites = "Normal speed"),
        trait("movement_vestigial_wings", "Vestigial Wings", RaceBuilderCategory.MOVEMENT, 2, "Wings that don't allow flight alone but aid flight from other sources; +4 racial bonus on Fly checks.", modifiers = skillBonus(4, "fly")),
        trait("movement_gliding_wings", "Gliding Wings", RaceBuilderCategory.MOVEMENT, 3, "Takes no falling damage (as constant nonmagical feather fall) and can glide 5 ft. horizontally per 1 ft. fallen at 60 ft./round; cannot gain height unaided."),
        trait("movement_mountaineer", "Mountaineer", RaceBuilderCategory.MOVEMENT, 1, "Immune to altitude sickness; doesn't lose Dex bonus to AC while climbing or on narrow/slippery surfaces."),
        trait("movement_terrain_stride", "Terrain Stride", RaceBuilderCategory.MOVEMENT, 1, "Choose a ranger favored terrain; moves through natural difficult terrain there at normal speed (magically altered terrain still affects them).", prerequisites = "Normal speed"),
    )

    // --- Offense Racial Traits (optional) ---------------------------------------------------
    private val offenseTraits = listOf(
        trait("offense_bite", "Bite", RaceBuilderCategory.OFFENSE, 1, "Natural bite attack dealing damage as a creature two size categories smaller (1d2 Small, 1d3 Medium, etc.); primary attack, or secondary if wielding manufactured weapons. Can be taken twice; the second increases damage by one size category.", prerequisites = "Small or larger size"),
        trait("offense_claws", "Claws", RaceBuilderCategory.OFFENSE, 2, "A pair of natural claw attacks."),
        trait("offense_gatecrasher", "Gatecrasher", RaceBuilderCategory.OFFENSE, 2, "+2 racial bonus on Strength checks to break objects and on combat maneuver checks to sunder."),
        trait("offense_hatred", "Hatred", RaceBuilderCategory.OFFENSE, 1, "Choose two humanoid/outsider subtypes or one other creature type; +1 racial bonus on attack rolls against them."),
        trait("offense_poison_use", "Poison Use", RaceBuilderCategory.OFFENSE, 1, "Never risks accidentally poisoning itself when applying poison to a weapon."),
        trait("offense_relentless", "Relentless", RaceBuilderCategory.OFFENSE, 1, "+2 bonus on combat maneuver checks to bull rush or overrun."),
        trait("offense_ferocity", "Ferocity", RaceBuilderCategory.OFFENSE, 4, "Can keep fighting below 0 hp (staggered, losing 1 hp/round) until hp reaches a negative amount equal to Constitution score."),
        trait("offense_reach", "Reach", RaceBuilderCategory.OFFENSE, 1, "Natural reach increases by 5 feet (for a Medium creature)."),
    )

    // --- Senses Racial Traits (optional) ----------------------------------------------------
    private val sensesTraits = listOf(
        trait("senses_darkvision", "Darkvision", RaceBuilderCategory.SENSES, 2, "Darkvision 60 feet. Free if already granted by the race's type."),
        trait("senses_low_light_vision", "Low-Light Vision", RaceBuilderCategory.SENSES, 1, "Low-light vision. Free if already granted by the race's type."),
    )

    val all: List<RaceBuilderTraitDef> =
        types + sizes + baseSpeeds + abilityScoreQualities + languages +
            abilityScoreTraits + defenseTraits + featAndSkillTraits + magicalTraits +
            movementTraits + offenseTraits + sensesTraits

    // Registered into RulesDatabase.classFeatures so a built custom race's traits get real
    // name/description text in the rule-detail UI, the same as any other racial standardTrait.
    val classFeatures: List<ClassFeatureDef> = all.map { entry ->
        ClassFeatureDef(id = entry.id, name = entry.name, description = entry.description, modifiers = entry.modifiers)
    }
}

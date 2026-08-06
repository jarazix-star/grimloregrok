package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.BabProgression
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.SelectionGrant
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/** 2021 The Elephant in the Room: Feat Taxes in Pathfinder optional rules overlay. */
const val ELEPHANT_IN_THE_ROOM_RULESET_ID = "elephant_in_the_room_2021"

private fun combatFeat(
    id: String,
    name: String,
    benefit: String,
    prerequisites: List<Prerequisite> = emptyList(),
    modifiers: List<StatModifier> = emptyList(),
    stacks: Boolean = false,
    selectionPoolId: String? = null,
): FeatDef = FeatDef(
    id = id,
    name = name,
    types = setOf(FeatType.COMBAT),
    prerequisites = prerequisites,
    benefit = benefit,
    modifiers = modifiers,
    stacks = stacks,
    selectionPoolId = selectionPoolId,
)

private fun scopedManeuverBonus(vararg conditions: ModifierCondition): List<StatModifier> =
    conditions.flatMap { condition ->
        listOf(
            StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, 2, condition = condition),
            StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, 2, condition = condition),
        )
    }

/** Hand-authored definitions whose benefits or prerequisites differ from the ordinary catalog. */
object ElephantInTheRoomFeats {
    private val dex13 = Prerequisite.MinAbilityScore(Ability.DEX, 13)
    private val str13 = Prerequisite.MinAbilityScore(Ability.STR, 13)

    val all: List<FeatDef> = listOf(
        combatFeat(
            "agile_combatant", "Agile Combatant",
            "Use Dexterity instead of Strength to calculate CMB. Finesse weapons already allow Dexterity for disarm, sunder, and trip without this feat.",
        ),
        combatFeat(
            "deft_maneuvers", "Deft Maneuvers",
            "Do not provoke with disarm or trip; gain +2 on those checks and defenses, and feint as a move action.",
            listOf(dex13),
            scopedManeuverBonus(ModifierCondition.AGAINST_DISARM, ModifierCondition.AGAINST_TRIP),
        ),
        combatFeat(
            "greater_hamstring", "Greater Hamstring",
            "Gain an additional +2 on hamstring checks. A foe hamstrung by your attack of opportunity cannot move for the rest of its turn.",
            listOf(str13, Prerequisite.HasFeat("powerful_maneuvers"), Prerequisite.MinBaseAttackBonus(6)),
            scopedManeuverBonus(ModifierCondition.AGAINST_HAMSTRING),
        ),
        combatFeat(
            "iron_guard", "Iron Guard",
            "While wielding a heavy or tower shield, gain evasion even in armor heavier than light.",
            listOf(
                Prerequisite.HasFeat("shield_focus"),
                Prerequisite.HasFeat("shield_proficiency"),
                Prerequisite.MinBaseAttackBonus(6),
            ),
        ),
        combatFeat(
            "powerful_maneuvers", "Powerful Maneuvers",
            "Do not provoke with bull rush, hamstring, overrun, or sunder; gain +2 on those checks and defenses. Overrun targets cannot choose to avoid you.",
            listOf(str13, Prerequisite.MinBaseAttackBonus(1)),
            scopedManeuverBonus(
                ModifierCondition.AGAINST_BULL_RUSH,
                ModifierCondition.AGAINST_HAMSTRING,
                ModifierCondition.AGAINST_OVERRUN,
                ModifierCondition.AGAINST_SUNDER,
            ),
        ),
        FeatDef(
            id = "powerful_stride",
            name = "Powerful Stride",
            types = setOf(FeatType.GENERAL),
            prerequisites = listOf(
                Prerequisite.MinAbilityScore(Ability.STR, 15), dex13, Prerequisite.HasFeat("nimble_moves"),
            ),
            benefit = "Once per day, take a 10-foot step instead of a 5-foot step.",
        ),
        combatFeat(
            "savage_charge", "Savage Charge",
            "Apply Vital Strike as part of a charge or Spring Attack.",
            listOf(
                Prerequisite.MinAbilityScore(Ability.STR, 15),
                Prerequisite.HasFeat("spring_attack"),
                Prerequisite.HasFeat("vital_strike"),
                Prerequisite.MinBaseAttackBonus(8),
            ),
        ),
        combatFeat(
            "scorpion_stance", "Scorpion Stance",
            "Use bull rush, hamstring, overrun, or trip against foes up to two size categories larger; count as one size larger while grappling.",
            listOf(
                Prerequisite.HasFeat("unarmed_combatant"),
                Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("deft_maneuvers"), Prerequisite.HasFeat("powerful_maneuvers"))),
            ),
        ),
        combatFeat(
            "unarmed_combatant", "Unarmed Combatant",
            "Count as armed while unarmed, deal lethal or nonlethal unarmed damage, and gain +2 on grapple checks and defenses without provoking.",
            listOf(dex13),
            scopedManeuverBonus(ModifierCondition.AGAINST_GRAPPLE),
        ),
        combatFeat(
            "weapon_proficiency", "Weapon Proficiency",
            "Choose one fighter weapon group; use every weapon in that group without the nonproficiency penalty.",
            stacks = true,
            selectionPoolId = ELEPHANT_WEAPON_GROUP_POOL,
        ),
        combatFeat(
            "whirling_cleave", "Whirling Cleave",
            "Take one 5-foot step during a Cleave or Great Cleave sequence.",
            listOf(
                str13,
                Prerequisite.HasFeat("cleave"),
                Prerequisite.HasFeat("great_cleave"),
                Prerequisite.MinBaseAttackBonus(6),
            ),
        ),

        // Altered feats.
        combatFeat(
            "catch_off_guard", "Catch Off-Guard",
            "Ignore improvised-weapon penalties, treat unarmed foes as flat-footed against them, and gain +1 with thrown splash weapons.",
            listOf(dex13, Prerequisite.HasFeat("unarmed_combatant")),
        ),
        combatFeat(
            "deflect_arrows", "Deflect Arrows",
            "Once per round, deflect a ranged weapon attack while unarmed or using a shield.",
            listOf(
                dex13,
                Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("unarmed_combatant"), Prerequisite.HasFeat("shield_focus"))),
            ),
        ),
        combatFeat(
            "dodge", "Dodge",
            "Gain +1 dodge AC, increasing to +5 against attacks of opportunity caused by movement.",
            listOf(dex13),
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 1, bonusType = BonusType.DODGE),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 1, bonusType = BonusType.DODGE),
                StatModifier(StatTarget.ARMOR_CLASS, 4, bonusType = BonusType.DODGE, condition = ModifierCondition.AGAINST_MOVEMENT_AOO),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 4, bonusType = BonusType.DODGE, condition = ModifierCondition.AGAINST_MOVEMENT_AOO),
            ),
        ),
        combatFeat(
            "greater_shield_focus", "Greater Shield Focus",
            "Increase your shield AC by another +1; Shield Focus's ranged bonus also protects against ranged touch attacks.",
            listOf(
                Prerequisite.HasFeat("shield_focus"),
                Prerequisite.HasFeat("shield_proficiency"),
                Prerequisite.MinBaseAttackBonus(1),
                Prerequisite.HasClassLevel("fighter", 8),
            ),
            modifiers = listOf(
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 5, bonusType = BonusType.SHIELD, condition = ModifierCondition.AGAINST_RANGED_TOUCH),
            ),
        ),
        combatFeat(
            "greater_two_weapon_fighting", "Greater Two-Weapon Fighting",
            "Gain a second off-hand attack at -5; at BAB +11 gain a third at -10.",
            listOf(Prerequisite.MinAbilityScore(Ability.DEX, 15), Prerequisite.HasFeat("two_weapon_fighting"), Prerequisite.MinBaseAttackBonus(6)),
        ),
        combatFeat(
            "improvised_weapon_mastery", "Improvised Weapon Mastery",
            "Increase improvised-weapon damage and critical potential; Catch Off-Guard already removes attack penalties.",
            listOf(
                Prerequisite.HasFeat("unarmed_combatant"),
                Prerequisite.HasFeat("catch_off_guard"),
                Prerequisite.MinBaseAttackBonus(6),
            ),
        ),
        FeatDef(
            id = "natural_spell",
            name = "Natural Spell",
            types = setOf(FeatType.GENERAL),
            prerequisites = listOf(
                Prerequisite.MinAbilityScore(Ability.WIS, 13),
                Prerequisite.AnyOf(listOf(Prerequisite.HasClassFeature("wild_shape"), Prerequisite.HasClassFeature("change_shape"))),
            ),
            benefit = "Cast spells while using wild shape or the wizard change shape class feature.",
        ),
        combatFeat(
            "rapid_reload", "Rapid Reload",
            "Reload the selected crossbow faster; slings and sling staves can be reloaded as a free action.",
            stacks = true,
            selectionPoolId = ELEPHANT_RAPID_RELOAD_GROUP_POOL,
        ),
        combatFeat(
            "shield_focus", "Shield Focus",
            "Increase shield AC by +1; this becomes +5 against ranged weapon attacks.",
            listOf(Prerequisite.HasFeat("shield_proficiency"), Prerequisite.MinBaseAttackBonus(1)),
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 4, bonusType = BonusType.SHIELD, condition = ModifierCondition.AGAINST_RANGED_WEAPON),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 4, bonusType = BonusType.SHIELD, condition = ModifierCondition.AGAINST_RANGED_WEAPON),
            ),
        ),
        combatFeat(
            "two_weapon_fighting", "Two-Weapon Fighting",
            "Reduce two-weapon penalties. Finesse and agile weapons use Dexterity without requiring Weapon Finesse.",
            listOf(Prerequisite.MinAbilityScore(Ability.DEX, 15)),
        ),

        // Advanced Player's Guide feats explicitly incorporated by the 2021 ruleset.
        FeatDef(
            "elemental_focus", "Elemental Focus", setOf(FeatType.GENERAL),
            benefit = "+1 to spell save DCs for one selected energy type.", stacks = true,
            selectionPoolId = ELEPHANT_ENERGY_TYPE_POOL,
        ),
        FeatDef(
            "elemental_spell", "Elemental Spell", setOf(FeatType.METAMAGIC),
            benefit = "Change a spell's energy damage to one selected energy type.",
            stacks = true,
            // The 2021 Elephant text explicitly removes the APG's slot-level increase.
            metamagicLevelAdjustment = 0,
            selectionPoolId = ELEPHANT_ENERGY_TYPE_POOL,
        ),
        FeatDef(
            "extra_rogue_talent", "Extra Rogue Talent", setOf(FeatType.GENERAL),
            prerequisites = listOf(Prerequisite.HasClassFeature("rogue_talent")),
            benefit = "Gain one additional rogue talent.", stacks = true,
            selectionPoolId = "rogue_talent",
        ),
        FeatDef(
            "greater_elemental_focus", "Greater Elemental Focus", setOf(FeatType.GENERAL),
            prerequisites = listOf(Prerequisite.HasFeat("elemental_focus")),
            benefit = "An additional +1 to spell save DCs for an energy type selected with Elemental Focus.",
            stacks = true,
            selectionPoolId = ELEPHANT_ENERGY_TYPE_POOL,
        ),
        combatFeat(
            "parting_shot", "Parting Shot",
            "Once per encounter, make one ranged attack during a withdraw action.",
            listOf(
                dex13,
                Prerequisite.HasFeat("dodge"),
                Prerequisite.HasFeat("shot_on_the_run"),
                Prerequisite.MinBaseAttackBonus(6),
            ),
        ),
        combatFeat(
            "point_blank_master", "Point-Blank Master",
            "Choose a ranged weapon group with Weapon Specialization; attacks with that group no longer provoke.",
            listOf(Prerequisite.HasFeat("weapon_specialization")),
            stacks = true,
            selectionPoolId = ELEPHANT_WEAPON_GROUP_POOL,
        ),
    )
}

const val ELEPHANT_WEAPON_GROUP_POOL = "fighter_weapon_training_group"
const val ELEPHANT_ENERGY_TYPE_POOL = "elephant_energy_type"
const val ELEPHANT_RAPID_RELOAD_GROUP_POOL = "elephant_rapid_reload_group"

private val elephantEnergyOptions = listOf("acid", "cold", "electricity", "fire").map { energy ->
    SelectableOptionDef(
        id = "elephant_energy_$energy",
        poolId = ELEPHANT_ENERGY_TYPE_POOL,
        name = energy.replaceFirstChar { it.uppercase() },
        description = "The selected energy type for Elephant feat effects.",
    )
}

private val elephantRapidReloadOptions = listOf(
    "crossbows" to "Crossbows",
    "thrown" to "Thrown (slings and sling staves)",
).map { (groupId, label) ->
    SelectableOptionDef(
        id = "elephant_rapid_reload_$groupId",
        poolId = ELEPHANT_RAPID_RELOAD_GROUP_POOL,
        name = label,
        description = "Rapid Reload applies to this fighter weapon group.",
    )
}

private const val ELEPHANT_RANGER_STYLE_POOL = "elephant_ranger_style"
private const val ELEPHANT_RANGER_STYLE_FEAT_2_POOL = "elephant_ranger_style_feat_2"
private const val ELEPHANT_RANGER_STYLE_FEAT_6_POOL = "elephant_ranger_style_feat_6"
private const val ELEPHANT_RANGER_STYLE_FEAT_10_POOL = "elephant_ranger_style_feat_10"
const val ELEPHANT_ROGUE_FINESSE_GROUP_SELECTION = "elephant_rogue_finesse_training_group"

private val elephantRangerStyleOptions = listOf(
    SelectableOptionDef(
        "elephant_ranger_archery_style", ELEPHANT_RANGER_STYLE_POOL, "Archery",
        "Use the Elephant archery combat-style lists at ranger levels 2, 6, and 10.",
    ),
    SelectableOptionDef(
        "elephant_ranger_two_weapon_style", ELEPHANT_RANGER_STYLE_POOL, "Two-Weapon Combat",
        "Use the Elephant two-weapon combat-style lists at ranger levels 2, 6, and 10.",
    ),
)

private fun rangerStyleFeatOption(style: String, pool: String, featId: String, label: String) = SelectableOptionDef(
    id = "elephant_ranger_${style}_${featId}_$pool",
    poolId = pool,
    name = label,
    description = "Granted as an Elephant ranger $style combat-style feat without its normal prerequisites.",
    grantedFeatIds = setOf(featId),
    parentOptionId = "elephant_ranger_${style}_style",
)

private val elephantRangerFeatOptions = buildList {
    listOf(
        "far_shot" to "Far Shot", "point_blank_shot" to "Point-Blank Shot",
        "precise_shot" to "Precise Shot", "rapid_reload" to "Rapid Reload", "rapid_shot" to "Rapid Shot",
    ).forEach { (id, name) -> add(rangerStyleFeatOption("archery", ELEPHANT_RANGER_STYLE_FEAT_2_POOL, id, name)) }
    listOf(
        "improved_precise_shot" to "Improved Precise Shot", "manyshot" to "Manyshot",
        "parting_shot" to "Parting Shot", "point_blank_master" to "Point-Blank Master",
    ).forEach { (id, name) -> add(rangerStyleFeatOption("archery", ELEPHANT_RANGER_STYLE_FEAT_6_POOL, id, name)) }
    listOf(
        "pinpoint_targeting" to "Pinpoint Targeting", "shot_on_the_run" to "Shot on the Run",
    ).forEach { (id, name) -> add(rangerStyleFeatOption("archery", ELEPHANT_RANGER_STYLE_FEAT_10_POOL, id, name)) }

    listOf(
        "double_slice" to "Double Slice", "improved_shield_bash" to "Improved Shield Bash",
        "quick_draw" to "Quick Draw", "shield_focus" to "Shield Focus", "two_weapon_fighting" to "Two-Weapon Fighting",
    ).forEach { (id, name) -> add(rangerStyleFeatOption("two_weapon", ELEPHANT_RANGER_STYLE_FEAT_2_POOL, id, name)) }
    listOf(
        "greater_two_weapon_fighting" to "Greater Two-Weapon Fighting", "two_weapon_defense" to "Two-Weapon Defense",
    ).forEach { (id, name) -> add(rangerStyleFeatOption("two_weapon", ELEPHANT_RANGER_STYLE_FEAT_6_POOL, id, name)) }
    listOf(
        "shield_slam" to "Shield Slam", "two_weapon_rend" to "Two-Weapon Rend",
    ).forEach { (id, name) -> add(rangerStyleFeatOption("two_weapon", ELEPHANT_RANGER_STYLE_FEAT_10_POOL, id, name)) }
}

private fun elephantRangerSelectionGrants(level: Int): List<SelectionGrant> {
    val pools = when {
        level >= 10 -> setOf(ELEPHANT_RANGER_STYLE_FEAT_2_POOL, ELEPHANT_RANGER_STYLE_FEAT_6_POOL, ELEPHANT_RANGER_STYLE_FEAT_10_POOL)
        level >= 6 -> setOf(ELEPHANT_RANGER_STYLE_FEAT_2_POOL, ELEPHANT_RANGER_STYLE_FEAT_6_POOL)
        else -> setOf(ELEPHANT_RANGER_STYLE_FEAT_2_POOL)
    }
    return buildList {
        if (level == 2) add(SelectionGrant("elephant_ranger_style", setOf(ELEPHANT_RANGER_STYLE_POOL), "Combat Style", sourceFeatureId = "ranger_combat_style_feat"))
        add(SelectionGrant("elephant_ranger_style_feat_$level", pools, "Combat Style Feat", sourceFeatureId = "ranger_combat_style_feat"))
    }
}

private val elephantClassFeatures = listOf(
    ClassFeatureDef(
        "elephant_monk_unarmed_combatant", "Unarmed Combatant",
        "At 1st level the unchained monk gains Unarmed Combatant as the bonus feat for unarmed strike.",
    ),
    ClassFeatureDef(
        "elephant_monk_ki_power", "Ki Power",
        "At 4th level and every 2 levels thereafter, select one unchained monk ki power.",
    ),
    ClassFeatureDef(
        "elephant_monk_style_strike", "Style Strike",
        "Select a style strike at 5th level and every 4 levels thereafter; use one per round, increasing to two at 15th.",
    ),
    ClassFeatureDef(
        "elephant_rogue_finesse_training", "Finesse Training",
        "Gain Deft Maneuvers at 1st level. At 3rd, 11th, and 19th level choose a fighter weapon group; finesse or agile melee weapons in it use Dexterity for damage.",
    ),
    ClassFeatureDef(
        "elephant_rogue_debilitating_injury", "Debilitating Injury",
        "At 4th level, sneak attacks can bewilder, disorient, or hamper the target until the end of the rogue's next turn.",
    ),
    ClassFeatureDef(
        "elephant_rogue_edge", "Rogue's Edge",
        "At 5th level and every 5 levels thereafter, gain a skill unlock with one chosen skill.",
    ),
    ClassFeatureDef(
        "monk_ki_strike", "Ki Strike",
        "Unarmed strikes progressively count as magic, cold iron and silver, lawful, and adamantine.",
    ),
    ClassFeatureDef(
        "monk_flawless_mind", "Flawless Mind",
        "Roll Will saves twice and take the better result; retry long-duration failed Will saves hourly.",
    ),
) + (1..6).map { rank ->
    ClassFeatureDef(
        "rogue_danger_sense_$rank", "Danger Sense +$rank",
        "+$rank on Reflex saves and AC against traps and on Perception checks to avoid surprise.",
    )
}

private val elephantMonkFeaturesByLevel = mapOf(
    1 to listOf("monk_bonus_feat", "monk_flurry_of_blows", "monk_stunning_fist", "monk_unarmed_strike", "elephant_monk_unarmed_combatant"),
    2 to listOf("monk_bonus_feat", "monk_evasion"),
    3 to listOf("monk_fast_movement", "monk_ki_pool"),
    4 to listOf("elephant_monk_ki_power", "monk_still_mind"),
    5 to listOf("monk_purity_of_body", "elephant_monk_style_strike"),
    6 to listOf("monk_bonus_feat", "elephant_monk_ki_power"),
    7 to listOf("monk_ki_strike"),
    8 to listOf("elephant_monk_ki_power"),
    9 to listOf("monk_improved_evasion", "elephant_monk_style_strike"),
    10 to listOf("monk_bonus_feat", "elephant_monk_ki_power", "monk_ki_strike"),
    11 to listOf("monk_flurry_of_blows"),
    12 to listOf("elephant_monk_ki_power"),
    13 to listOf("elephant_monk_style_strike", "monk_tongue_of_sun_and_moon"),
    14 to listOf("monk_bonus_feat", "elephant_monk_ki_power"),
    15 to listOf("elephant_monk_style_strike"),
    16 to listOf("elephant_monk_ki_power", "monk_ki_strike"),
    17 to listOf("elephant_monk_style_strike", "monk_timeless_body"),
    18 to listOf("monk_bonus_feat", "elephant_monk_ki_power"),
    19 to listOf("monk_flawless_mind"),
    20 to listOf("elephant_monk_ki_power", "monk_perfect_self"),
)

private fun elephantRogueFeaturesByLevel(): Map<Int, List<String>> = (1..20).associateWith { level ->
    buildList {
        if (level == 1) addAll(listOf("rogue_sneak_attack", "rogue_trapfinding", "elephant_rogue_finesse_training"))
        if (level > 1 && level % 2 == 1) add("rogue_sneak_attack")
        if (level % 3 == 0) add("rogue_danger_sense_${level / 3}")
        if (level >= 2 && level % 2 == 0) add("rogue_talent")
        if (level == 2) add("rogue_evasion")
        if (level in setOf(3, 11, 19)) add("elephant_rogue_finesse_training")
        if (level == 4) addAll(listOf("elephant_rogue_debilitating_injury", "rogue_uncanny_dodge"))
        if (level == 8) add("rogue_improved_uncanny_dodge")
        if (level == 10) add("rogue_advanced_talents")
        if (level in setOf(5, 10, 15, 20)) add("elephant_rogue_edge")
        if (level == 20) add("rogue_master_strike")
    }
}

private val removedFeatNames = setOf(
    "combat expertise", "deadly aim", "exotic weapon proficiency", "improved bull rush",
    "improved disarm", "improved feint", "improved grapple", "improved overrun",
    "improved sunder", "improved trip", "improved two weapon fighting",
    "improved unarmed strike", "martial weapon proficiency", "mobility", "power attack",
    "scorpion style", "stand still", "throw anything", "weapon finesse",
)

private val replacementPrerequisiteByName = mapOf(
    "combat expertise" to Prerequisite.HasFeat("deft_maneuvers"),
    "deadly aim" to Prerequisite.MinBaseAttackBonus(1),
    "exotic weapon proficiency" to Prerequisite.HasFeat("weapon_proficiency"),
    "improved bull rush" to Prerequisite.HasFeat("powerful_maneuvers"),
    "improved disarm" to Prerequisite.HasFeat("deft_maneuvers"),
    "improved feint" to Prerequisite.HasFeat("deft_maneuvers"),
    "improved grapple" to Prerequisite.HasFeat("unarmed_combatant"),
    "improved overrun" to Prerequisite.HasFeat("powerful_maneuvers"),
    "improved sunder" to Prerequisite.HasFeat("powerful_maneuvers"),
    "improved trip" to Prerequisite.HasFeat("deft_maneuvers"),
    "improved two weapon fighting" to Prerequisite.HasFeat("greater_two_weapon_fighting"),
    "improved unarmed strike" to Prerequisite.HasFeat("unarmed_combatant"),
    "martial weapon proficiency" to Prerequisite.HasFeat("weapon_proficiency"),
    "mobility" to Prerequisite.HasFeat("dodge"),
    "power attack" to Prerequisite.MinBaseAttackBonus(1),
    "scorpion style" to Prerequisite.HasFeat("scorpion_stance"),
    "stand still" to Prerequisite.HasFeat("greater_hamstring"),
    "throw anything" to Prerequisite.HasFeat("catch_off_guard"),
)

private fun normalizedFeatName(name: String): String = name
    .lowercase()
    .replace(Regex("[^a-z0-9]+"), " ")
    .trim()

private val elephantAuthoredFeatIdByName: Map<String, String> by lazy {
    ElephantInTheRoomFeats.all.associate { normalizedFeatName(it.name) to it.id }
}

private val elephantPrerequisiteOverrides = mapOf(
    // The Bestiary appendix explicitly replaces both Power Attack and Improved Bull Rush with
    // Powerful Maneuvers here; it does not retain the generic BAB +1 Power Attack stand-in.
    "awesome blow" to listOf(
        Prerequisite.MinAbilityScore(Ability.STR, 25),
        Prerequisite.HasFeat("powerful_maneuvers"),
    ),
    "cleave" to listOf(str13(), Prerequisite.MinBaseAttackBonus(1)),
    "great cleave" to listOf(str13(), Prerequisite.HasFeat("cleave"), Prerequisite.MinBaseAttackBonus(4)),
    "spring attack" to listOf(dex13(), Prerequisite.HasFeat("dodge"), Prerequisite.MinBaseAttackBonus(4)),
    "whirlwind attack" to listOf(dex13(), Prerequisite.HasFeat("combat_reflexes"), Prerequisite.HasFeat("spring_attack"), Prerequisite.MinBaseAttackBonus(4)),
    "far shot" to listOf(Prerequisite.HasFeat("precise_shot")),
    "improved precise shot" to listOf(Prerequisite.MinAbilityScore(Ability.DEX, 19), Prerequisite.HasFeat("precise_shot"), Prerequisite.MinBaseAttackBonus(11)),
    "pinpoint targeting" to listOf(Prerequisite.HasFeat("improved_precise_shot"), Prerequisite.MinBaseAttackBonus(16)),
    "point blank shot" to listOf(Prerequisite.HasFeat("precise_shot")),
    "precise shot" to emptyList(),
    "shot on the run" to listOf(dex13(), Prerequisite.HasFeat("dodge"), Prerequisite.HasFeat("precise_shot"), Prerequisite.MinBaseAttackBonus(4)),
    "rapid shot" to listOf(dex13(), Prerequisite.HasFeat("precise_shot")),
    "manyshot" to listOf(Prerequisite.MinAbilityScore(Ability.DEX, 17), Prerequisite.HasFeat("rapid_shot"), Prerequisite.MinBaseAttackBonus(6)),
    "shield slam" to listOf(Prerequisite.HasFeat("improved_shield_bash"), Prerequisite.HasFeat("two_weapon_fighting"), Prerequisite.MinBaseAttackBonus(6)),
    "shield master" to listOf(Prerequisite.HasFeat("shield_slam"), Prerequisite.MinBaseAttackBonus(11)),
    "double slice" to listOf(Prerequisite.HasFeat("two_weapon_fighting")),
    "two weapon rend" to listOf(Prerequisite.HasFeat("double_slice"), Prerequisite.HasFeat("greater_two_weapon_fighting"), Prerequisite.MinBaseAttackBonus(11)),
    "two weapon defense" to listOf(Prerequisite.MinAbilityScore(Ability.DEX, 15), Prerequisite.HasFeat("two_weapon_fighting")),
    "greater grapple" to listOf(Prerequisite.HasFeat("unarmed_combatant"), Prerequisite.MinBaseAttackBonus(6)),
    "gorgons fist" to listOf(Prerequisite.HasFeat("scorpion_stance"), Prerequisite.MinBaseAttackBonus(6)),
    "medusas wrath" to listOf(Prerequisite.HasFeat("gorgons_fist"), Prerequisite.MinBaseAttackBonus(11)),
    "stunning fist" to listOf(dex13(), Prerequisite.MinAbilityScore(Ability.WIS, 13), Prerequisite.HasFeat("unarmed_combatant"), Prerequisite.MinBaseAttackBonus(8)),
    "weapon focus" to listOf(Prerequisite.MinBaseAttackBonus(1)),
    "dazzling display" to listOf(Prerequisite.HasFeat("weapon_focus")),
    "greater weapon focus" to listOf(
        Prerequisite.HasFeat("weapon_focus"),
        Prerequisite.MinBaseAttackBonus(1),
        Prerequisite.HasClassLevel("fighter", 8),
    ),
    "penetrating strike" to listOf(Prerequisite.HasFeat("weapon_focus"), Prerequisite.HasClassLevel("fighter", 12)),
    "greater penetrating strike" to listOf(
        Prerequisite.HasFeat("penetrating_strike"),
        Prerequisite.HasFeat("weapon_focus"),
        Prerequisite.HasClassLevel("fighter", 16),
    ),
    "weapon specialization" to listOf(Prerequisite.HasFeat("weapon_focus"), Prerequisite.HasClassLevel("fighter", 4)),
    "greater weapon specialization" to listOf(
        Prerequisite.HasFeat("greater_weapon_focus"),
        Prerequisite.HasFeat("weapon_specialization"),
        Prerequisite.HasClassLevel("fighter", 12),
    ),
)

private fun str13() = Prerequisite.MinAbilityScore(Ability.STR, 13)
private fun dex13() = Prerequisite.MinAbilityScore(Ability.DEX, 13)

private val weaponGroupFeatNames = setOf(
    "weapon proficiency", "weapon focus", "greater weapon focus", "weapon specialization",
    "greater weapon specialization", "improved critical", "point blank master",
)

private val finesseWeaponNames = setOf(
    "gauntlet", "spiked gauntlet", "dagger", "punching dagger", "spiked armor", "light shield",
    "light spiked shield", "sap", "short sword", "kama", "nunchaku", "sai", "siangham",
    "light mace", "sickle", "throwing axe", "light pick", "handaxe", "light hammer", "kukri",
    "starknife", "unarmed strike",
)

private val agileWeaponNames = setOf("elven curve blade", "rapier", "spiked chain", "whip")

private fun rewritePrerequisite(prerequisite: Prerequisite, base: RulesDatabase): Prerequisite? = when (prerequisite) {
    is Prerequisite.HasFeat -> {
        val name = base.feats[prerequisite.featId]?.name?.let(::normalizedFeatName)
        when {
            name == "weapon finesse" -> null // Finesse attacks are a baseline equipment rule.
            name != null && name in elephantAuthoredFeatIdByName -> Prerequisite.HasFeat(elephantAuthoredFeatIdByName.getValue(name))
            name != null && name in replacementPrerequisiteByName -> replacementPrerequisiteByName.getValue(name)
            else -> prerequisite
        }
    }
    is Prerequisite.AnyOf -> prerequisite.options
        .mapNotNull { rewritePrerequisite(it, base) }
        .takeIf { it.isNotEmpty() }
        ?.let(Prerequisite::AnyOf)
    else -> prerequisite
}

/**
 * Return a complete alternate database. The base instance is never mutated: ordinary Pathfinder
 * and the Elephant rules can therefore coexist in one process and be selected from Settings.
 */
fun withElephantInTheRoomRules(base: RulesDatabase): RulesDatabase {
    val authored = ElephantInTheRoomFeats.all
    val authoredNames = authored.map { normalizedFeatName(it.name) }.toSet()
    val retained = base.feats.values
        .filterNot { normalizedFeatName(it.name) in removedFeatNames }
        .filterNot { normalizedFeatName(it.name) in authoredNames }
        .map { feat ->
            val normalizedName = normalizedFeatName(feat.name)
            val selectionName = normalizedName.removeSuffix(" mythic")
            feat.copy(
                prerequisites = elephantPrerequisiteOverrides[normalizedName]
                    ?: feat.prerequisites.mapNotNull { rewritePrerequisite(it, base) }.distinct(),
                selectionPoolId = if (selectionName in weaponGroupFeatNames) ELEPHANT_WEAPON_GROUP_POOL else feat.selectionPoolId,
                stacks = feat.stacks || selectionName in weaponGroupFeatNames,
                benefit = when (normalizedName) {
                    "weapon focus" -> "+1 on attack rolls with one selected fighter weapon group."
                    "greater weapon focus" -> "An additional +1 on attack rolls with the selected fighter weapon group."
                    "weapon specialization" -> "+2 damage with one selected fighter weapon group."
                    "greater weapon specialization" -> "An additional +2 damage with the selected fighter weapon group."
                    "improved critical" -> "Double the threat range of one selected fighter weapon group."
                    else -> feat.benefit
                },
            )
        }
    val items = base.items.mapValues { (_, item) ->
        if (item !is ItemDef.Weapon) item else {
            val normalizedName = normalizedFeatName(item.name)
            item.copy(
                finesse = normalizedName in finesseWeaponNames,
                agile = normalizedName in agileWeaponNames,
            )
        }
    }
    val classes = base.classes.mapValues { (_, classDef) -> when (classDef.id) {
        "monk" -> classDef.copy(
            name = "Monk (Unchained)",
            hitDie = 10,
            babProgression = BabProgression.FULL,
            saveProgression = classDef.saveProgression + (SavingThrow.WILL to SaveQuality.POOR),
            classFeaturesByLevel = elephantMonkFeaturesByLevel,
        )
        "rogue" -> {
            val finesseGrants = setOf(3, 11, 19).associateWith {
                listOf(
                    SelectionGrant(
                        selectionKey = ELEPHANT_ROGUE_FINESSE_GROUP_SELECTION,
                        optionPoolIds = setOf(ELEPHANT_WEAPON_GROUP_POOL),
                        label = "Finesse Training Weapon Group",
                        sourceFeatureId = "elephant_rogue_finesse_training",
                    ),
                )
            }
            classDef.copy(
                name = "Rogue (Unchained)",
                classFeaturesByLevel = elephantRogueFeaturesByLevel(),
                selectionGrantsByLevel = classDef.selectionGrantsByLevel + finesseGrants,
            )
        }
        "ranger" -> {
            val grants = classDef.selectionGrantsByLevel.toMutableMap()
            listOf(2, 6, 10, 14, 18).forEach { level ->
                grants[level] = grants[level].orEmpty() + elephantRangerSelectionGrants(level)
            }
            classDef.copy(selectionGrantsByLevel = grants)
        }
        else -> classDef
    } }
    return base.copy(
        classes = classes,
        classFeatures = base.classFeatures + elephantClassFeatures.associateBy { it.id },
        feats = (retained + authored).associateBy { it.id },
        items = items,
        selectableOptions = base.selectableOptions +
            (elephantEnergyOptions + elephantRapidReloadOptions + elephantRangerStyleOptions + elephantRangerFeatOptions)
                .associateBy { it.id },
        ruleSetIds = base.ruleSetIds + ELEPHANT_IN_THE_ROOM_RULESET_ID,
    )
}

fun RulesDatabase.usesElephantInTheRoomRules(): Boolean = ELEPHANT_IN_THE_ROOM_RULESET_ID in ruleSetIds

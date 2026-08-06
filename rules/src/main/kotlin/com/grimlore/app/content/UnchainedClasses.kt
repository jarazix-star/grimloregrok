package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.BabProgression
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.CasterTradition
import com.grimlore.app.model.CasterType
import com.grimlore.app.model.ClassDef
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.EffectDef
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.SelectionGrant
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.WeaponProficiency

/**
 * Pathfinder Unchained base classes as **separate** class ids (not Elephant-in-the-Room overlays).
 *
 * Sources:
 * - https://www.d20pfsrd.com/classes/unchained-classes/barbarian-unchained/
 * - https://www.d20pfsrd.com/classes/unchained-classes/monk-unchained/
 * - https://www.d20pfsrd.com/classes/unchained-classes/rogue-unchained/
 * - https://www.d20pfsrd.com/classes/unchained-classes/summoner-unchained/
 *
 * Elephant-in-the-Room remains a toggleable alternate ruleset that rewrites core monk/rogue;
 * these classes are always available alongside Core barbarian/monk/rogue/summoner.
 */
object UnchainedClasses {
    const val BARBARIAN_ID = "barbarian_unchained"
    const val MONK_ID = "monk_unchained"
    const val ROGUE_ID = "rogue_unchained"
    const val SUMMONER_ID = "summoner_unchained"

    const val RAGE_EFFECT_ID = "unchained_rage"
    const val RAGE_POWER_SELECTION_KEY = CORE_RAGE_POWER_SELECTION_KEY

    const val KI_POWER_POOL = "monk_unchained_ki_power"
    const val KI_POWER_SELECTION = "monk_unchained_ki_power_pick"
    const val STYLE_STRIKE_POOL = "monk_unchained_style_strike"
    const val STYLE_STRIKE_SELECTION = "monk_unchained_style_strike_pick"

    const val FINESSE_WEAPON_POOL = "rogue_unchained_finesse_weapon"
    const val FINESSE_WEAPON_SELECTION = "rogue_unchained_finesse_training_weapon"
    const val ROGUES_EDGE_POOL = "rogue_unchained_edge_skill"
    const val ROGUES_EDGE_SELECTION = "rogue_unchained_edge_pick"

    const val EIDOLON_SUBTYPE_POOL = "summoner_unchained_eidolon_subtype"
    const val EIDOLON_SUBTYPE_SELECTION = "summoner_unchained_eidolon_subtype_pick"

    // -------------------------------------------------------------------------
    // Spells / day tables
    // -------------------------------------------------------------------------

    /** Same spontaneous 6-level progression as standard summoner. */
    private val summonerSpellsPerDay: Map<Int, Map<Int, Int>> = mapOf(
        1 to mapOf(1 to 1),
        2 to mapOf(1 to 2),
        3 to mapOf(1 to 3),
        4 to mapOf(1 to 3, 2 to 1),
        5 to mapOf(1 to 4, 2 to 2),
        6 to mapOf(1 to 4, 2 to 3),
        7 to mapOf(1 to 4, 2 to 3, 3 to 1),
        8 to mapOf(1 to 4, 2 to 4, 3 to 2),
        9 to mapOf(1 to 5, 2 to 4, 3 to 3),
        10 to mapOf(1 to 5, 2 to 4, 3 to 3, 4 to 1),
        11 to mapOf(1 to 5, 2 to 4, 3 to 4, 4 to 2),
        12 to mapOf(1 to 5, 2 to 5, 3 to 4, 4 to 3),
        13 to mapOf(1 to 5, 2 to 5, 3 to 4, 4 to 3, 5 to 1),
        14 to mapOf(1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 2),
        15 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 3),
        16 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 3, 6 to 1),
        17 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 4, 6 to 2),
        18 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 4, 6 to 3),
        19 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 5, 6 to 4),
        20 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 5, 6 to 5),
    )

    // =========================================================================
    // Barbarian (Unchained)
    // =========================================================================

    val barbarian = ClassDef(
        id = BARBARIAN_ID,
        name = "Barbarian (Unchained)",
        hitDie = 12,
        babProgression = BabProgression.FULL,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "acrobatics", "climb", "craft", "handle_animal", "intimidate",
            "knowledge_nature", "perception", "ride", "survival", "swim",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.SHIELD),
        classFeaturesByLevel = mapOf(
            1 to listOf("barbarian_unchained_fast_movement", "barbarian_unchained_rage"),
            2 to listOf("barbarian_unchained_rage_power", "barbarian_unchained_uncanny_dodge"),
            3 to listOf("barbarian_unchained_danger_sense_1"),
            4 to listOf("barbarian_unchained_rage_power"),
            5 to listOf("barbarian_unchained_improved_uncanny_dodge"),
            6 to listOf("barbarian_unchained_rage_power", "barbarian_unchained_danger_sense_2"),
            7 to listOf("barbarian_unchained_damage_reduction_1"),
            8 to listOf("barbarian_unchained_rage_power"),
            9 to listOf("barbarian_unchained_danger_sense_3"),
            10 to listOf("barbarian_unchained_damage_reduction_2", "barbarian_unchained_rage_power"),
            11 to listOf("barbarian_unchained_greater_rage"),
            12 to listOf("barbarian_unchained_rage_power", "barbarian_unchained_danger_sense_4"),
            13 to listOf("barbarian_unchained_damage_reduction_3"),
            14 to listOf("barbarian_unchained_indomitable_will", "barbarian_unchained_rage_power"),
            15 to listOf("barbarian_unchained_danger_sense_5"),
            16 to listOf("barbarian_unchained_damage_reduction_4", "barbarian_unchained_rage_power"),
            17 to listOf("barbarian_unchained_tireless_rage"),
            18 to listOf("barbarian_unchained_rage_power", "barbarian_unchained_danger_sense_6"),
            19 to listOf("barbarian_unchained_damage_reduction_5"),
            20 to listOf("barbarian_unchained_mighty_rage", "barbarian_unchained_rage_power"),
        ),
        selectionGrantsByLevel = (2..20 step 2).associateWith {
            listOf(
                SelectionGrant(
                    RAGE_POWER_SELECTION_KEY,
                    setOf(CORE_RAGE_POWER_POOL),
                    "Rage Power",
                    sourceFeatureId = "barbarian_unchained_rage_power",
                ),
            )
        },
    )

    private val barbarianFeatures = listOf(
        ClassFeatureDef(
            id = "barbarian_unchained_fast_movement",
            name = "Fast Movement (Ex)",
            description = "Base speed +10 feet when wearing no armor, light, or medium armor and not carrying a " +
                "heavy load. Applied before load/armor speed adjustments; stacks with other base-speed bonuses.",
            modifiers = listOf(StatModifier(StatTarget.SPEED, 10, bonusType = BonusType.ENHANCEMENT)),
        ),
        ClassFeatureDef(
            id = "barbarian_unchained_rage",
            name = "Rage (Ex)",
            description = "Rounds/day = 4 + Con modifier, +2 rounds per level after 1st. Free action to enter/end. " +
                "While raging: +2 melee attack, melee/thrown damage, and Will saves; −2 AC; temporary HP equal to " +
                "2 × Hit Dice (lost first; vanish when rage ends; not replenished if re-entered within 1 minute). " +
                "Cannot use Cha/Dex/Int skills except Acrobatics, Fly, Intimidate, Ride, or abilities requiring " +
                "patience/concentration. Fatigued 1 minute after rage (unless Tireless Rage). Tracked as " +
                "barbarian_unchained_rage resource; toggle effect unchained_rage. Static bonuses scale with " +
                "Greater/Mighty Rage in the sheet engine (not ability-score boosts).",
            grantedEffectIds = setOf(RAGE_EFFECT_ID),
        ),
        ClassFeatureDef(
            id = "barbarian_unchained_rage_power",
            name = "Rage Power",
            description = "At 2nd level and every 2 levels thereafter, select a rage power. Benefits apply only while " +
                "raging. Uses the core rage-power option pool (shared with Core barbarian).",
        ),
        ClassFeatureDef(
            id = "barbarian_unchained_uncanny_dodge",
            name = "Uncanny Dodge (Ex)",
            description = "Cannot be caught flat-footed; does not lose Dex to AC if immobilized. Still loses Dex if " +
                "successfully feinted. If already has uncanny dodge from another class, gains improved uncanny dodge.",
        ),
        ClassFeatureDef(
            id = "barbarian_unchained_improved_uncanny_dodge",
            name = "Improved Uncanny Dodge (Ex)",
            description = "Cannot be flanked. Deny sneak attack from flanking unless attacker has ≥4 more levels in " +
                "a sneak-attack class than the barbarian's barbarian levels. Stacks with other uncanny dodge classes " +
                "for the flanking threshold.",
        ),
        ClassFeatureDef(
            id = "barbarian_unchained_greater_rage",
            name = "Greater Rage (Ex)",
            description = "While raging, bonuses on melee attack, melee/thrown damage, and Will saves increase to +3; " +
                "temporary HP when entering rage increase to 3 per Hit Die. Engine scales unchained_rage automatically.",
        ),
        ClassFeatureDef(
            id = "barbarian_unchained_indomitable_will",
            name = "Indomitable Will (Ex)",
            description = "While raging, +4 bonus on Will saves vs enchantment spells and effects. Stacks with rage's " +
                "Will bonus.",
            // Applied only while unchained rage active — engine adds when greater feature present during rage.
        ),
        ClassFeatureDef(
            id = "barbarian_unchained_tireless_rage",
            name = "Tireless Rage (Ex)",
            description = "No longer fatigued after rage. If re-entering rage within 1 minute, gain no temporary HP.",
        ),
        ClassFeatureDef(
            id = "barbarian_unchained_mighty_rage",
            name = "Mighty Rage (Ex)",
            description = "While raging, bonuses on melee attack, melee/thrown damage, and Will saves increase to +4; " +
                "temporary HP when entering rage increase to 4 per Hit Die.",
        ),
    ) + (1..6).map { rank ->
        ClassFeatureDef(
            id = "barbarian_unchained_danger_sense_$rank",
            name = "Danger Sense +$rank (Ex)",
            description = "+$rank on Reflex saves vs traps, +$rank dodge AC vs trap attacks, and +$rank on Perception " +
                "checks to avoid surprise. Counts as trap sense for prerequisites/archetypes; stacks with trap sense " +
                "from other classes. Engine applies highest rank only (Perception always; trap clauses situational).",
        )
    } + (1..5).map { amount ->
        ClassFeatureDef(
            id = "barbarian_unchained_damage_reduction_$amount",
            name = "Damage Reduction $amount/— (Ex)",
            description = "DR $amount/— against weapon and natural attacks. Engine applies highest rank only.",
        )
    }

    // =========================================================================
    // Monk (Unchained)
    // =========================================================================

    val monk = ClassDef(
        id = MONK_ID,
        name = "Monk (Unchained)",
        hitDie = 10,
        babProgression = BabProgression.FULL,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.GOOD,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "acrobatics", "climb", "craft", "escape_artist", "intimidate", "knowledge_history",
            "knowledge_religion", "perception", "perform", "profession", "ride", "sense_motive",
            "stealth", "swim",
        ),
        specificWeaponProficiencyIds = setOf(
            "club", "crossbow_light", "crossbow_heavy", "dagger", "handaxe", "javelin", "kama",
            "nunchaku", "quarterstaff", "sai", "shortspear", "shortsword", "shuriken", "siangham",
            "sling", "spear",
        ),
        classFeaturesByLevel = mapOf(
            1 to listOf(
                "monk_unchained_bonus_feat",
                "monk_unchained_flurry_of_blows",
                "monk_unchained_stunning_fist",
                "monk_unchained_unarmed_strike",
                "monk_unchained_ac_bonus",
            ),
            2 to listOf("monk_unchained_bonus_feat", "monk_unchained_evasion"),
            3 to listOf(
                "monk_unchained_fast_movement",
                "monk_unchained_ki_pool",
                "monk_unchained_ki_strike_magic",
            ),
            4 to listOf("monk_unchained_ki_power", "monk_unchained_still_mind", "monk_unchained_ac_bonus"),
            5 to listOf("monk_unchained_purity_of_body", "monk_unchained_style_strike"),
            6 to listOf("monk_unchained_bonus_feat", "monk_unchained_ki_power"),
            7 to listOf("monk_unchained_ki_strike_cold_iron_silver"),
            8 to listOf("monk_unchained_ki_power", "monk_unchained_ac_bonus"),
            9 to listOf("monk_unchained_improved_evasion", "monk_unchained_style_strike"),
            10 to listOf(
                "monk_unchained_bonus_feat",
                "monk_unchained_ki_power",
                "monk_unchained_ki_strike_lawful",
            ),
            11 to listOf("monk_unchained_flurry_of_blows_2"),
            12 to listOf("monk_unchained_ki_power", "monk_unchained_ac_bonus"),
            13 to listOf("monk_unchained_style_strike", "monk_unchained_tongue_of_sun_and_moon"),
            14 to listOf("monk_unchained_bonus_feat", "monk_unchained_ki_power"),
            15 to listOf("monk_unchained_style_strike_2"),
            16 to listOf(
                "monk_unchained_ki_power",
                "monk_unchained_ki_strike_adamantine",
                "monk_unchained_ac_bonus",
            ),
            17 to listOf("monk_unchained_style_strike", "monk_unchained_timeless_body"),
            18 to listOf("monk_unchained_bonus_feat", "monk_unchained_ki_power"),
            19 to listOf("monk_unchained_flawless_mind"),
            20 to listOf("monk_unchained_ki_power", "monk_unchained_perfect_self", "monk_unchained_ac_bonus"),
        ),
        selectionGrantsByLevel = buildMap {
            listOf(4, 6, 8, 10, 12, 14, 16, 18, 20).forEach { lvl ->
                put(
                    lvl,
                    listOf(
                        SelectionGrant(
                            KI_POWER_SELECTION,
                            setOf(KI_POWER_POOL),
                            "Ki Power",
                            sourceFeatureId = "monk_unchained_ki_power",
                        ),
                    ),
                )
            }
            listOf(5, 9, 13, 17).forEach { lvl ->
                val existing = get(lvl).orEmpty()
                put(
                    lvl,
                    existing + SelectionGrant(
                        STYLE_STRIKE_SELECTION,
                        setOf(STYLE_STRIKE_POOL),
                        "Style Strike",
                        sourceFeatureId = "monk_unchained_style_strike",
                    ),
                )
            }
        },
    )

    private val monkFeatures = listOf(
        ClassFeatureDef(
            id = "monk_unchained_ac_bonus",
            name = "AC Bonus (Ex)",
            description = "When unarmored and unencumbered, add Wisdom modifier (if any) to AC and CMD. Also gain " +
                "+1 AC/CMD at 4th level, +1 every 4 levels thereafter (max +5 at 20th). Applies vs touch and when " +
                "flat-footed. Lost when immobilized/helpless, wearing armor, using a shield, or carrying medium/heavy " +
                "load. Engine resolves Wis + level bonus when unarmored.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_bonus_feat",
            name = "Bonus Feat",
            description = "At 1st, 2nd, and every 4 levels thereafter, select a bonus feat from the unchained monk " +
                "list (Catch Off-Guard, Combat Reflexes, Deflect Arrows, Dodge, Improved Grapple, Scorpion Style, " +
                "Throw Anything; expanded lists at 6th and 10th). Need not meet prerequisites.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_flurry_of_blows",
            name = "Flurry of Blows (Ex)",
            description = "As a full-attack action, make one additional attack at highest BAB with unarmed strikes " +
                "or monk weapons. Stacks with haste and similar. No two-weapon fighting penalties; no extra attacks " +
                "from dual-wielding beyond flurry/haste/BAB. Lost in armor or with medium/heavy load.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_flurry_of_blows_2",
            name = "Flurry of Blows (Extra Attack)",
            description = "At 11th level, flurry grants a second additional attack at highest BAB (stacks with the " +
                "1st-level flurry attack and haste).",
        ),
        ClassFeatureDef(
            id = "monk_unchained_stunning_fist",
            name = "Stunning Fist",
            description = "Gain Stunning Fist as a bonus feat. At 4th and every 4 levels, may replace stun with " +
                "fatigued (4th), sickened 1 minute (8th), staggered 1d6+1 rounds (12th), permanent blind/deaf (16th), " +
                "or paralyzed 1d6+1 rounds (20th). Choose condition before the attack roll.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_unarmed_strike",
            name = "Unarmed Strike",
            description = "Gain Improved Unarmed Strike. Unarmed strikes with hands full; no off-hand; full Str to " +
                "damage; lethal or nonlethal at will. Treated as manufactured and natural weapon for enhancement " +
                "effects. Damage by level (Medium): 1d6 (1–3), 1d8 (4–7), 1d10 (8–11), 2d6 (12–15), 2d8 (16–19), " +
                "2d10 (20th).",
        ),
        ClassFeatureDef(
            id = "monk_unchained_evasion",
            name = "Evasion (Ex)",
            description = "On a successful Reflex save that would deal half damage, take no damage. Light or no " +
                "armor only; not while helpless.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_fast_movement",
            name = "Fast Movement (Ex)",
            description = "Enhancement bonus to land speed: +10 at 3rd, +20 at 6th, +30 at 9th, +40 at 12th, " +
                "+50 at 15th, +60 at 18th. Lost in armor or with medium/heavy load. Engine applies by level.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_ki_pool",
            name = "Ki Pool (Su)",
            description = "At 3rd level, ki points = 1/2 monk level + Wisdom modifier (min 1). While ≥1 ki: ki strike " +
                "active. Spend 1 ki (swift) for an extra unarmed strike at highest BAB on a flurry (stacks with flurry " +
                "and haste). Restores after 8 hours rest/meditation. Tracked as monk_unchained_ki resource.",
            grantedEffectIds = setOf("ki_speed", "ki_dodge"),
        ),
        ClassFeatureDef(
            id = "monk_unchained_ki_strike_magic",
            name = "Ki Strike (Magic)",
            description = "While ≥1 ki, unarmed strikes count as magic for overcoming DR.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_ki_strike_cold_iron_silver",
            name = "Ki Strike (Cold Iron/Silver)",
            description = "At 7th level, unarmed strikes also count as cold iron and silver for overcoming DR.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_ki_strike_lawful",
            name = "Ki Strike (Lawful)",
            description = "At 10th level, unarmed strikes also count as lawful for overcoming DR.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_ki_strike_adamantine",
            name = "Ki Strike (Adamantine)",
            description = "At 16th level, unarmed strikes also count as adamantine for overcoming DR and hardness.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_ki_power",
            name = "Ki Power (Su)",
            description = "At 4th level and every 2 levels thereafter, select one ki power. Spend ki to activate " +
                "many powers. Once selected, cannot be changed. See unchained monk ki power pool.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_still_mind",
            name = "Still Mind (Ex)",
            description = "+2 bonus on saving throws against enchantment spells and effects.",
            modifiers = listOf(
                StatModifier(
                    StatTarget.SAVE_WILL, 2, bonusType = BonusType.UNTYPED,
                    condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL,
                ),
            ),
        ),
        ClassFeatureDef(
            id = "monk_unchained_purity_of_body",
            name = "Purity of Body (Ex)",
            description = "Immunity to all diseases, including supernatural and magical diseases.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_style_strike",
            name = "Style Strike (Ex)",
            description = "At 5th level and every 4 levels thereafter, learn a style strike. On a flurry, designate " +
                "one unarmed strike as a style strike (two at 15th). Choose before the attack roll.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_style_strike_2",
            name = "Style Strike (2/round)",
            description = "At 15th level, may designate up to two unarmed strikes each flurry as style strikes " +
                "(each may be a different type).",
        ),
        ClassFeatureDef(
            id = "monk_unchained_improved_evasion",
            name = "Improved Evasion (Ex)",
            description = "On a failed Reflex save that would deal half damage, take only half damage.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_tongue_of_sun_and_moon",
            name = "Tongue of the Sun and Moon (Ex)",
            description = "Can speak with any living creature.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_timeless_body",
            name = "Timeless Body (Ex)",
            description = "No longer takes ability score penalties for aging and cannot be magically aged. " +
                "Bonuses still accrue; dies of old age when time is up.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_flawless_mind",
            name = "Flawless Mind (Ex)",
            description = "Roll twice on Will saves and take the better result. If failing a Will save against an " +
                "effect with a duration greater than 1 hour, may attempt a new save each hour to end it.",
        ),
        ClassFeatureDef(
            id = "monk_unchained_perfect_self",
            name = "Perfect Self",
            description = "Become a native outsider (not subject to spells that affect humanoids only). Gain " +
                "DR 10/chaotic. Engine applies DR 10/chaotic.",
        ),
    )

    // =========================================================================
    // Rogue (Unchained)
    // =========================================================================

    val rogue = ClassDef(
        id = ROGUE_ID,
        name = "Rogue (Unchained)",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.GOOD,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        skillPointsPerLevel = 8,
        classSkills = setOf(
            "acrobatics", "appraise", "bluff", "climb", "craft", "diplomacy", "disable_device",
            "disguise", "escape_artist", "intimidate", "knowledge_dungeoneering", "knowledge_local",
            "linguistics", "perception", "perform", "profession", "sense_motive",
            "sleight_of_hand", "stealth", "swim", "use_magic_device",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        specificWeaponProficiencyIds = setOf("crossbow_hand", "rapier", "sap", "shortbow", "shortsword"),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT),
        classFeaturesByLevel = mapOf(
            1 to listOf(
                "rogue_unchained_finesse_training",
                "rogue_unchained_sneak_attack",
                "rogue_unchained_trapfinding",
            ),
            2 to listOf("rogue_unchained_evasion", "rogue_unchained_talent"),
            3 to listOf(
                "rogue_unchained_danger_sense_1",
                "rogue_unchained_finesse_training",
                "rogue_unchained_sneak_attack",
            ),
            4 to listOf(
                "rogue_unchained_debilitating_injury",
                "rogue_unchained_talent",
                "rogue_unchained_uncanny_dodge",
            ),
            5 to listOf("rogue_unchained_rogues_edge", "rogue_unchained_sneak_attack"),
            6 to listOf("rogue_unchained_danger_sense_2", "rogue_unchained_talent"),
            7 to listOf("rogue_unchained_sneak_attack"),
            8 to listOf("rogue_unchained_improved_uncanny_dodge", "rogue_unchained_talent"),
            9 to listOf("rogue_unchained_danger_sense_3", "rogue_unchained_sneak_attack"),
            10 to listOf(
                "rogue_unchained_advanced_talents",
                "rogue_unchained_talent",
                "rogue_unchained_rogues_edge",
            ),
            11 to listOf("rogue_unchained_finesse_training", "rogue_unchained_sneak_attack"),
            12 to listOf("rogue_unchained_danger_sense_4", "rogue_unchained_talent"),
            13 to listOf("rogue_unchained_sneak_attack"),
            14 to listOf("rogue_unchained_talent"),
            15 to listOf(
                "rogue_unchained_danger_sense_5",
                "rogue_unchained_rogues_edge",
                "rogue_unchained_sneak_attack",
            ),
            16 to listOf("rogue_unchained_talent"),
            17 to listOf("rogue_unchained_sneak_attack"),
            18 to listOf("rogue_unchained_danger_sense_6", "rogue_unchained_talent"),
            19 to listOf("rogue_unchained_finesse_training", "rogue_unchained_sneak_attack"),
            20 to listOf(
                "rogue_unchained_master_strike",
                "rogue_unchained_talent",
                "rogue_unchained_rogues_edge",
            ),
        ),
        selectionGrantsByLevel = buildMap {
            (2..20 step 2).forEach { lvl ->
                put(
                    lvl,
                    listOf(
                        SelectionGrant(
                            selectionKey = "rogue_talent_pick",
                            optionPoolIds = if (lvl >= 10) {
                                setOf(RogueTalents.TALENT, RogueTalents.ADVANCED)
                            } else {
                                setOf(RogueTalents.TALENT)
                            },
                            label = if (lvl >= 10) "Rogue or Advanced Talent" else "Rogue Talent",
                            sourceFeatureId = "rogue_unchained_talent",
                        ),
                    ),
                )
            }
            listOf(3, 11, 19).forEach { lvl ->
                val existing = get(lvl).orEmpty()
                put(
                    lvl,
                    existing + SelectionGrant(
                        FINESSE_WEAPON_SELECTION,
                        setOf(FINESSE_WEAPON_POOL),
                        "Finesse Training Weapon",
                        sourceFeatureId = "rogue_unchained_finesse_training",
                    ),
                )
            }
            listOf(5, 10, 15, 20).forEach { lvl ->
                val existing = get(lvl).orEmpty()
                put(
                    lvl,
                    existing + SelectionGrant(
                        ROGUES_EDGE_SELECTION,
                        setOf(ROGUES_EDGE_POOL),
                        "Rogue's Edge Skill",
                        sourceFeatureId = "rogue_unchained_rogues_edge",
                    ),
                )
            }
        },
    )

    private val rogueFeatures = listOf(
        ClassFeatureDef(
            id = "rogue_unchained_sneak_attack",
            name = "Sneak Attack",
            description = "Extra precision damage when target is denied Dex to AC or flanked: +1d6 at 1st, +1d6 " +
                "every 2 rogue levels thereafter (max +10d6 at 19th). Ranged only within 30 feet. Not multiplied on " +
                "a critical. Engine tracks dice from unchained rogue levels.",
        ),
        ClassFeatureDef(
            id = "rogue_unchained_trapfinding",
            name = "Trapfinding",
            description = "Add 1/2 level (min +1) on Perception to find traps and on Disable Device. Can disarm " +
                "magic traps.",
        ),
        ClassFeatureDef(
            id = "rogue_unchained_finesse_training",
            name = "Finesse Training (Ex)",
            description = "At 1st level, gain Weapon Finesse as a bonus feat (engine grants weapon_finesse). At 3rd, " +
                "11th, and 19th, select one Weapon Finesse–compatible weapon type; add Dex instead of Str to melee " +
                "damage with that weapon. If an effect would prevent Str to damage, Dex is also not added.",
        ),
        ClassFeatureDef(
            id = "rogue_unchained_evasion",
            name = "Evasion (Ex)",
            description = "On a successful Reflex save that would deal half damage, take no damage. Light or no " +
                "armor only; not while helpless.",
        ),
        ClassFeatureDef(
            id = "rogue_unchained_talent",
            name = "Rogue Talent",
            description = "At 2nd level and every 2 levels thereafter, select a rogue talent. Advanced talents from " +
                "10th. Uses core rogue talent pools.",
        ),
        ClassFeatureDef(
            id = "rogue_unchained_debilitating_injury",
            name = "Debilitating Injury (Ex)",
            description = "When dealing sneak attack damage, may also apply one penalty for 1 round: " +
                "Bewildered (−2 AC, extra −2 vs this rogue; extra −2 at 10th/16th vs this rogue), " +
                "Disoriented (−2 attacks, extra −2 vs this rogue; scales at 10th/16th), or " +
                "Hampered (half speed, min 5 ft; no 5-foot steps). One penalty at a time; new replaces old. " +
                "Healing removes the penalty. Toggle effects for live play.",
            grantedEffectIds = setOf(
                "rogue_unchained_debilitate_bewildered",
                "rogue_unchained_debilitate_disoriented",
                "rogue_unchained_debilitate_hampered",
            ),
        ),
        ClassFeatureDef(
            id = "rogue_unchained_uncanny_dodge",
            name = "Uncanny Dodge (Ex)",
            description = "Cannot be caught flat-footed; does not lose Dex to AC vs invisible attackers. Still loses " +
                "Dex if immobilized or successfully feinted.",
        ),
        ClassFeatureDef(
            id = "rogue_unchained_rogues_edge",
            name = "Rogue's Edge (Ex)",
            description = "At 5th, 10th, 15th, and 20th level, select a skill and gain skill unlock powers for that " +
                "skill based on ranks. Selection pool: rogue_unchained_edge_skill.",
        ),
        ClassFeatureDef(
            id = "rogue_unchained_improved_uncanny_dodge",
            name = "Improved Uncanny Dodge (Ex)",
            description = "Cannot be flanked. Deny sneak attack from flanking unless attacker has ≥4 more rogue " +
                "levels. Levels in classes granting uncanny dodge stack for the threshold.",
        ),
        ClassFeatureDef(
            id = "rogue_unchained_advanced_talents",
            name = "Advanced Talents",
            description = "From 10th level, may select advanced rogue talents in place of rogue talents.",
        ),
        ClassFeatureDef(
            id = "rogue_unchained_master_strike",
            name = "Master Strike (Ex)",
            description = "When dealing sneak attack damage, may force sleep 1d4 hours, paralysis 2d6 rounds, or " +
                "death (Fort negates, DC 10 + 1/2 rogue level + Dex). One attempt per creature per 24 hours. " +
                "Creatures immune to sneak attack are immune.",
        ),
    ) + (1..6).map { rank ->
        ClassFeatureDef(
            id = "rogue_unchained_danger_sense_$rank",
            name = "Danger Sense +$rank (Ex)",
            description = "+$rank on Reflex vs traps, +$rank dodge AC vs trap attacks, +$rank Perception to avoid " +
                "surprise. Counts as trap sense for prerequisites; stacks with trap sense from other classes. " +
                "Engine applies highest rank.",
        )
    }

    // =========================================================================
    // Summoner (Unchained)
    // =========================================================================

    val summoner = ClassDef(
        id = SUMMONER_ID,
        name = "Summoner (Unchained)",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 2,
        classSkills = setOf(
            "craft", "fly", "handle_animal", "knowledge_arcana", "knowledge_dungeoneering",
            "knowledge_engineering", "knowledge_geography", "knowledge_history", "knowledge_local",
            "knowledge_nature", "knowledge_nobility", "knowledge_planes", "knowledge_religion",
            "linguistics", "profession", "ride", "spellcraft", "use_magic_device",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT),
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.CHA,
        casterTradition = CasterTradition.ARCANE,
        spellsPerDayTable = summonerSpellsPerDay,
        classFeaturesByLevel = mapOf(
            1 to listOf(
                "summoner_unchained_cantrips",
                "summoner_unchained_eidolon",
                "summoner_unchained_life_link",
                "summoner_unchained_summon_monster",
            ),
            2 to listOf("summoner_unchained_bond_senses"),
            3 to listOf("summoner_unchained_summon_monster"),
            4 to listOf("summoner_unchained_shield_ally"),
            5 to listOf("summoner_unchained_summon_monster"),
            6 to listOf("summoner_unchained_makers_call"),
            7 to listOf("summoner_unchained_summon_monster"),
            8 to listOf("summoner_unchained_transposition"),
            9 to listOf("summoner_unchained_summon_monster"),
            10 to listOf("summoner_unchained_aspect"),
            11 to listOf("summoner_unchained_summon_monster"),
            12 to listOf("summoner_unchained_greater_shield_ally"),
            13 to listOf("summoner_unchained_summon_monster"),
            14 to listOf("summoner_unchained_life_bond"),
            15 to listOf("summoner_unchained_summon_monster"),
            16 to listOf("summoner_unchained_merge_forms"),
            17 to listOf("summoner_unchained_summon_monster"),
            18 to listOf("summoner_unchained_greater_aspect"),
            19 to listOf("summoner_unchained_gate"),
            20 to listOf("summoner_unchained_twin_eidolon"),
        ),
        selectionGrantsByLevel = mapOf(
            1 to listOf(
                SelectionGrant(
                    EIDOLON_SUBTYPE_SELECTION,
                    setOf(EIDOLON_SUBTYPE_POOL),
                    "Eidolon Subtype",
                    sourceFeatureId = "summoner_unchained_eidolon",
                ),
            ),
        ),
    )

    private val summonerFeatures = listOf(
        ClassFeatureDef(
            id = "summoner_unchained_cantrips",
            name = "Cantrips",
            description = "Know and cast 0-level spells from the unchained summoner spell list at will (do not " +
                "consume slots). Spell list differs from standard summoner (see d20pfsrd unchained summoner list).",
        ),
        ClassFeatureDef(
            id = "summoner_unchained_eidolon",
            name = "Eidolon",
            description = "Summon a linked outsider eidolon (1-minute ritual). Choose a subtype at 1st level " +
                "(angel, demon, elemental, etc.) that shapes base evolutions and alignment (within one step of " +
                "summoner). Eidolon HD, saves, skills, feats, and evolution pool scale with summoner level. " +
                "Not dismissed by dispel magic; dismissal/banishment work. Banished if summoner unconscious, " +
                "asleep, or killed. Selection: eidolon subtype pool.",
        ),
        ClassFeatureDef(
            id = "summoner_unchained_life_link",
            name = "Life Link (Su)",
            description = "As a reaction when eidolon would be sent home by damage, sacrifice any number of HP " +
                "(no action) to prevent that much damage. Distance penalties: beyond 100 ft (50% max/current HP), " +
                "1,000 ft (75%), 10,000 ft (banished). Lost current HP from distance do not restore when closer.",
        ),
        ClassFeatureDef(
            id = "summoner_unchained_summon_monster",
            name = "Summon Monster (Sp)",
            description = "Cast summon monster I as SLA 3 + Cha times/day, only while eidolon is not summoned. " +
                "Standard action; duration 1 min/level. Power increases every 2 levels (II at 3rd … IX at 17th; " +
                "gate or SM IX at 19th). One active summon at a time. Tracked as summoner_unchained_summon_monster " +
                "resource pool.",
        ),
        ClassFeatureDef(
            id = "summoner_unchained_bond_senses",
            name = "Bond Senses (Su)",
            description = "As a standard action, share eidolon senses for rounds/day = summoner level. Same plane " +
                "only; end as free action. Tracked as summoner_unchained_bond_senses resource.",
        ),
        ClassFeatureDef(
            id = "summoner_unchained_shield_ally",
            name = "Shield Ally (Ex)",
            description = "While within eidolon's reach (and eidolon not grappled/helpless/paralyzed/stunned/" +
                "unconscious), summoner gains +2 shield bonus to AC and +2 circumstance on saves. Toggle " +
                "summoner_unchained_shield_ally when adjacent.",
            grantedEffectIds = setOf("summoner_unchained_shield_ally"),
        ),
        ClassFeatureDef(
            id = "summoner_unchained_makers_call",
            name = "Maker's Call (Su)",
            description = "As standard action, call eidolon as dimension door (CL = summoner level) to adjacent " +
                "square. 1/day at 6th +1/day every 4 levels. Tracked as summoner_unchained_makers_call resource.",
        ),
        ClassFeatureDef(
            id = "summoner_unchained_transposition",
            name = "Transposition (Su)",
            description = "Use maker's call to swap places with the eidolon instead.",
        ),
        ClassFeatureDef(
            id = "summoner_unchained_aspect",
            name = "Aspect (Su)",
            description = "Divert up to 2 evolution points from the eidolon to the summoner (not ability increase; " +
                "must meet requirements except subtype if eidolon meets them).",
        ),
        ClassFeatureDef(
            id = "summoner_unchained_greater_shield_ally",
            name = "Greater Shield Ally (Su)",
            description = "Allies within eidolon reach gain +2 shield AC and +2 circumstance saves; for the " +
                "summoner these bonuses are +4. Toggle summoner_unchained_greater_shield_ally.",
            grantedEffectIds = setOf("summoner_unchained_greater_shield_ally"),
        ),
        ClassFeatureDef(
            id = "summoner_unchained_life_bond",
            name = "Life Bond (Su)",
            description = "While eidolon has ≥1 HP, damage that would drop summoner below 0 is transferred to the " +
                "eidolon 1 HP at a time until eidolon reaches −Con or damage is absorbed.",
        ),
        ClassFeatureDef(
            id = "summoner_unchained_merge_forms",
            name = "Merge Forms (Su)",
            description = "Full-round action to merge with eidolon (gear included) for rounds/day = level. " +
                "Summoner protected and cannot be targeted; can cast by controlling eidolon. End as swift. " +
                "If eidolon banished while merged, eject for 4d6 and stun 1 round. Resource: " +
                "summoner_unchained_merge_forms.",
        ),
        ClassFeatureDef(
            id = "summoner_unchained_greater_aspect",
            name = "Greater Aspect (Su)",
            description = "Divert up to 6 evolution points; eidolon loses 1 point per 2 diverted (round up).",
        ),
        ClassFeatureDef(
            id = "summoner_unchained_gate",
            name = "Gate (Sp)",
            description = "At 19th level, summon monster SLA can be used as gate (pay material components) or " +
                "summon monster IX.",
        ),
        ClassFeatureDef(
            id = "summoner_unchained_twin_eidolon",
            name = "Twin Eidolon (Su)",
            description = "As standard action, assume eidolon's form/evolutions for minutes/day = level (1-minute " +
                "increments). Str/Dex/Con become eidolon base scores; lose racial traits/natural attacks for " +
                "evolutions; keep class features. End as free action.",
        ),
    )

    // =========================================================================
    // Aggregates: features, effects, selectable options
    // =========================================================================

    val allClasses: List<ClassDef> = listOf(barbarian, monk, rogue, summoner)

    val features: List<ClassFeatureDef> =
        barbarianFeatures + monkFeatures + rogueFeatures + summonerFeatures

    val effects: List<EffectDef> = listOf(
        EffectDef(
            id = RAGE_EFFECT_ID,
            name = "Rage (Unchained)",
            source = "Barbarian (Unchained)",
            description = "Static rage: +2 (or +3 Greater / +4 Mighty) melee attack, melee/thrown damage, and Will; " +
                "−2 AC; temporary HP = 2/3/4 × HD when entering (engine scales attack/damage/Will; temp HP tracked " +
                "at table). Not ability-score boosts. Fatigue after ending unless Tireless Rage.",
            modifiers = listOf(
                // Base +2; engine replaces/scales when greater/mighty present so these are placeholders
                // only if engine path is skipped — engine path is authoritative while active.
                StatModifier(StatTarget.ATTACK, 2, bonusType = BonusType.UNTYPED),
                StatModifier(StatTarget.DAMAGE, 2, bonusType = BonusType.UNTYPED),
                StatModifier(StatTarget.SAVE_WILL, 2, bonusType = BonusType.UNTYPED),
                StatModifier(StatTarget.ARMOR_CLASS, -2),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, -2),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, -2),
            ),
        ),
        EffectDef(
            id = "rogue_unchained_debilitate_bewildered",
            name = "Debilitating Injury: Bewildered",
            source = "Rogue (Unchained)",
            description = "Target −2 AC (−4 or worse vs this rogue at higher levels). 1 round; healing clears.",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, -2),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, -2),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, -2),
            ),
        ),
        EffectDef(
            id = "rogue_unchained_debilitate_disoriented",
            name = "Debilitating Injury: Disoriented",
            source = "Rogue (Unchained)",
            description = "Target −2 on attack rolls (extra vs this rogue at higher levels). 1 round.",
            modifiers = listOf(StatModifier(StatTarget.ATTACK, -2)),
        ),
        EffectDef(
            id = "rogue_unchained_debilitate_hampered",
            name = "Debilitating Injury: Hampered",
            source = "Rogue (Unchained)",
            description = "Target's speeds halved (min 5 ft); no 5-foot steps. 1 round.",
            modifiers = listOf(StatModifier(StatTarget.SPEED, -15)), // table approximation for medium 30→15
        ),
        EffectDef(
            id = "summoner_unchained_shield_ally",
            name = "Shield Ally",
            source = "Summoner (Unchained)",
            description = "Within eidolon reach: +2 shield AC, +2 circumstance saves.",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.SHIELD),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 2, bonusType = BonusType.SHIELD),
                StatModifier(StatTarget.SAVE_FORTITUDE, 2, bonusType = BonusType.CIRCUMSTANCE),
                StatModifier(StatTarget.SAVE_REFLEX, 2, bonusType = BonusType.CIRCUMSTANCE),
                StatModifier(StatTarget.SAVE_WILL, 2, bonusType = BonusType.CIRCUMSTANCE),
            ),
        ),
        EffectDef(
            id = "summoner_unchained_greater_shield_ally",
            name = "Greater Shield Ally (Summoner)",
            source = "Summoner (Unchained)",
            description = "Summoner within eidolon reach: +4 shield AC, +4 circumstance saves.",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 4, bonusType = BonusType.SHIELD),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 4, bonusType = BonusType.SHIELD),
                StatModifier(StatTarget.SAVE_FORTITUDE, 4, bonusType = BonusType.CIRCUMSTANCE),
                StatModifier(StatTarget.SAVE_REFLEX, 4, bonusType = BonusType.CIRCUMSTANCE),
                StatModifier(StatTarget.SAVE_WILL, 4, bonusType = BonusType.CIRCUMSTANCE),
            ),
        ),
        EffectDef(
            id = "monk_unchained_sudden_speed",
            name = "Sudden Speed",
            source = "Monk (Unchained) Ki Power",
            description = "Spent 1 ki: +30 ft base land speed for 1 minute.",
            modifiers = listOf(StatModifier(StatTarget.SPEED, 30, bonusType = BonusType.ENHANCEMENT)),
        ),
        EffectDef(
            id = "monk_unchained_furious_defense",
            name = "Furious Defense",
            source = "Monk (Unchained) Ki Power",
            description = "Spent 1 ki as immediate: +4 dodge AC until end of next turn.",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 4, bonusType = BonusType.DODGE),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 4, bonusType = BonusType.DODGE),
            ),
        ),
    )

    private fun kiPower(
        id: String,
        name: String,
        description: String,
        minLevel: Int = 4,
        grantedEffectIds: Set<String> = emptySet(),
    ) = SelectableOptionDef(
        id = "monk_unchained_ki_$id",
        poolId = KI_POWER_POOL,
        name = name,
        description = description,
        prerequisites = listOf(Prerequisite.HasClassLevel(MONK_ID, minLevel)),
        // grantedEffectIds not on SelectableOptionDef for effects — powers grant via description / effect list
    ).let { opt ->
        // SelectableOptionDef has no grantedEffectIds field for effects; keep description-only for spends.
        opt
    }

    val kiPowerOptions: List<SelectableOptionDef> = listOf(
        kiPower(
            "empty_body", "Empty Body",
            "Move action, 3 ki: etherealness 1 minute (self only). CL = monk level.", 4,
        ),
        kiPower(
            "feather_balance", "Feather Balance",
            "Swift, 1 ki: treat Acrobatics balance checks as natural 20 for 1 minute.", 4,
        ),
        kiPower(
            "high_jump", "High Jump",
            "Always add monk level on Acrobatics to jump; always running start. Swift 1 ki: +20 jump 1 round.", 4,
        ),
        kiPower(
            "ki_metabolism", "Ki Metabolism",
            "While ≥1 ki: eat/drink 1/4 as often, 2 hours sleep, hold breath 1 hour/Con. Move 1 ki: suspended animation.", 4,
        ),
        kiPower(
            "ki_range", "Ki Range",
            "Swift 1 ki: +20 ft range increment on thrown monk weapons 1 round.", 4,
        ),
        kiPower(
            "slow_fall", "Slow Fall",
            "1 ki while within arm's reach of a wall: no fall damage (feather fall) for that fall.", 4,
        ),
        kiPower(
            "sudden_speed", "Sudden Speed",
            "Swift 1 ki: +30 ft land speed for 1 minute. Toggle monk_unchained_sudden_speed.", 4,
        ),
        kiPower(
            "wholeness_of_body", "Wholeness of Body",
            "Standard, 2 ki: heal 1d8 + monk level.", 4,
        ),
        kiPower(
            "diamond_mind", "Diamond Mind",
            "Swift 1 ki: suppress fear as remove fear (CL = level). 2 ki even while frightened/panicked.", 6,
        ),
        kiPower(
            "elemental_fury", "Elemental Fury",
            "Choose acid/cold/electricity/fire. Swift 1 ki: unarmed deal +1d6 of that type for 1/2 level rounds.", 6,
        ),
        kiPower(
            "water_sprint", "Water Sprint",
            "Swift 1 ki: water walk for 1 minute/level.", 6,
        ),
        kiPower(
            "furious_defense", "Furious Defense",
            "Immediate 1 ki: +4 dodge AC until end of next turn. Toggle monk_unchained_furious_defense.", 7,
        ),
        kiPower(
            "abundant_step", "Abundant Step",
            "Move action, 2 ki: dimension door (self only). CL = monk level.", 8,
        ),
        kiPower(
            "diamond_body", "Diamond Body",
            "1 ki: neutralize poison on self (CL = level), one poison per use.", 8,
        ),
        kiPower(
            "light_steps", "Light Steps",
            "Requires Feather Balance. While feather balance active: ignore difficult terrain; cross weak surfaces " +
                "(not liquids).", 8,
        ),
        kiPower(
            "wind_jump", "Wind Jump",
            "Requires High Jump. Move 1 ki: fly speed = land speed (perfect) for 1 minute; end each round on solid ground.", 8,
        ),
        kiPower(
            "diamond_resilience", "Diamond Resilience",
            "Swift 1 ki: DR 2/— (4/— at 16th, 6/— at 19th) for 1 minute.", 12,
        ),
        kiPower(
            "diamond_soul", "Diamond Soul",
            "Swift 2 ki: SR = monk level + 10 for level rounds.", 12,
        ),
        kiPower(
            "quivering_palm", "Quivering Palm",
            "Standard 4 ki before attack: set death vibration (Fort DC 10+1/2 level+Wis) usable within level days. One active.", 16,
        ),
        kiPower(
            "elemental_burst", "Elemental Burst",
            "Requires Elemental Fury. 4 ki: 30-ft cone 20d6 of chosen energy (Ref half, DC 10+1/2 level+Wis).", 18,
        ),
    )

    val styleStrikeOptions: List<SelectableOptionDef> = listOf(
        "defensive_spin" to "Defensive Spin: on hit with fist, +4 dodge AC vs that foe until your next turn.",
        "elbow_smash" to "Elbow Smash: on fist hit, extra attack at −5 dealing nonlethal only.",
        "flying_kick" to "Flying Kick: before kick attack, move up to fast-movement bonus (provokes).",
        "foot_stomp" to "Foot Stomp: on kick hit, foe must stay adjacent until your next turn or break free (CMD).",
        "hammerblow" to "Hammerblow: both hands free; on fist hit roll unarmed damage twice before modifiers.",
        "head_butt" to "Head-Butt: on hit vs same-size or smaller, free CMB to stagger 1 round (−8 vs different type).",
        "knockback_kick" to "Knockback Kick: on kick hit, free CMB to push foe 10 ft +10 ft/5 over CMD (max = fast movement).",
        "leg_sweep" to "Leg Sweep: on hit, free trip attempt using that attack's BAB.",
        "spin_kick" to "Spin Kick: on kick hit, free dirty trick (blinded) attempt.",
        "shattering_punch" to "Shattering Punch: on fist hit, free sunder attempt; ignores 1 hardness/level.",
    ).map { (id, desc) ->
        SelectableOptionDef(
            id = "monk_unchained_style_$id",
            poolId = STYLE_STRIKE_POOL,
            name = id.split('_').joinToString(" ") { it.replaceFirstChar(Char::uppercase) },
            description = desc,
            prerequisites = listOf(Prerequisite.HasClassLevel(MONK_ID, 5)),
        )
    }

    val finesseWeaponOptions: List<SelectableOptionDef> = listOf(
        "dagger", "rapier", "shortsword", "sap", "whip", "starknife", "elven_curve_blade",
        "sword_cane", "spiked_chain", "unarmed_strike",
    ).map { weaponId ->
        SelectableOptionDef(
            id = "rogue_unchained_finesse_$weaponId",
            poolId = FINESSE_WEAPON_POOL,
            name = weaponId.split('_').joinToString(" ") { it.replaceFirstChar(Char::uppercase) },
            description = "Finesse Training: add Dexterity (not Strength) to melee damage with this weapon type.",
        )
    }

    val roguesEdgeOptions: List<SelectableOptionDef> = listOf(
        "acrobatics", "appraise", "bluff", "climb", "craft", "diplomacy", "disable_device",
        "disguise", "escape_artist", "fly", "handle_animal", "heal", "intimidate",
        "knowledge_arcana", "knowledge_dungeoneering", "knowledge_engineering", "knowledge_geography",
        "knowledge_history", "knowledge_local", "knowledge_nature", "knowledge_nobility",
        "knowledge_planes", "knowledge_religion", "linguistics", "perception", "perform",
        "profession", "ride", "sense_motive", "sleight_of_hand", "spellcraft", "stealth",
        "survival", "swim", "use_magic_device",
    ).map { skillId ->
        SelectableOptionDef(
            id = "rogue_unchained_edge_$skillId",
            poolId = ROGUES_EDGE_POOL,
            name = skillId.split('_').joinToString(" ") { it.replaceFirstChar(Char::uppercase) },
            description = "Rogue's Edge: gain Unchained skill unlock powers for $skillId based on ranks in that skill.",
        )
    }

    val eidolonSubtypeOptions: List<SelectableOptionDef> = listOf(
        "agathion", "angel", "archon", "azata", "daemon", "demodand", "demon", "devil",
        "div", "elemental", "genie", "inevitable", "kami", "kyton", "protean", "psychopomp",
        "qlippoth", "rakshasa", "shade",
    ).map { subtype ->
        SelectableOptionDef(
            id = "summoner_unchained_subtype_$subtype",
            poolId = EIDOLON_SUBTYPE_POOL,
            name = subtype.replaceFirstChar(Char::uppercase),
            description = "Eidolon subtype: $subtype. Determines base form options, free evolutions, and alignment " +
                "constraints (must be within one step of summoner). See Unchained eidolon subtype tables.",
        )
    }

    val allSelectableOptions: List<SelectableOptionDef> =
        kiPowerOptions + styleStrikeOptions + finesseWeaponOptions + roguesEdgeOptions + eidolonSubtypeOptions
}

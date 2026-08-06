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
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.SelectionGrant
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.WeaponProficiency

/**
 * Pathfinder magus (Ultimate Magic) — full class table + mechanical feature defs.
 * Source: https://www.d20pfsrd.com/classes/base-classes/magus/
 */
object MagusClass {
    /** 6-level prepared arcane caster (cantrips through 6th). */
    private val spellsPerDay: Map<Int, Map<Int, Int>> = mapOf(
        1 to mapOf(0 to 3, 1 to 1),
        2 to mapOf(0 to 4, 1 to 2),
        3 to mapOf(0 to 4, 1 to 3),
        4 to mapOf(0 to 4, 1 to 3, 2 to 1),
        5 to mapOf(0 to 4, 1 to 4, 2 to 2),
        6 to mapOf(0 to 5, 1 to 4, 2 to 3),
        7 to mapOf(0 to 5, 1 to 4, 2 to 3, 3 to 1),
        8 to mapOf(0 to 5, 1 to 4, 2 to 4, 3 to 2),
        9 to mapOf(0 to 5, 1 to 5, 2 to 4, 3 to 3),
        10 to mapOf(0 to 5, 1 to 5, 2 to 4, 3 to 3, 4 to 1),
        11 to mapOf(0 to 5, 1 to 5, 2 to 4, 3 to 4, 4 to 2),
        12 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 4, 4 to 3),
        13 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 4, 4 to 3, 5 to 1),
        14 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 2),
        15 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 3),
        16 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 3, 6 to 1),
        17 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 4, 6 to 2),
        18 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 4, 6 to 3),
        19 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 5, 6 to 4),
        20 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 5, 6 to 5),
    )

    val classDef = ClassDef(
        id = "magus",
        name = "Magus",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 2,
        classSkills = setOf(
            "climb", "craft", "fly", "intimidate", "knowledge_arcana", "knowledge_dungeoneering",
            "knowledge_planes", "profession", "ride", "spellcraft", "swim", "use_magic_device",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT),
        casterType = CasterType.PREPARED,
        spellcastingAbility = Ability.INT,
        casterTradition = CasterTradition.ARCANE,
        spellsPerDayTable = spellsPerDay,
        classFeaturesByLevel = mapOf(
            1 to listOf(
                "magus_arcane_pool",
                "magus_cantrips",
                "magus_spell_combat",
                "magus_spellbook",
            ),
            2 to listOf("magus_spellstrike"),
            3 to listOf("magus_arcana"),
            4 to listOf("magus_spell_recall"),
            5 to listOf("magus_bonus_feat"),
            6 to listOf("magus_arcana"),
            7 to listOf("magus_knowledge_pool", "magus_medium_armor"),
            8 to listOf("magus_improved_spell_combat"),
            9 to listOf("magus_arcana"),
            10 to listOf("magus_fighter_training"),
            11 to listOf("magus_bonus_feat", "magus_improved_spell_recall"),
            12 to listOf("magus_arcana"),
            13 to listOf("magus_heavy_armor"),
            14 to listOf("magus_greater_spell_combat"),
            15 to listOf("magus_arcana"),
            16 to listOf("magus_counterstrike"),
            17 to listOf("magus_bonus_feat"),
            18 to listOf("magus_arcana"),
            19 to listOf("magus_greater_spell_access"),
            20 to listOf("magus_true_magus"),
        ),
        selectionGrantsByLevel = mapOf(
            3 to listOf(SelectionGrant("magus_arcana_pick", setOf("magus_arcana"), "Magus Arcana", sourceFeatureId = "magus_arcana")),
            6 to listOf(SelectionGrant("magus_arcana_pick", setOf("magus_arcana"), "Magus Arcana", sourceFeatureId = "magus_arcana")),
            9 to listOf(SelectionGrant("magus_arcana_pick", setOf("magus_arcana"), "Magus Arcana", sourceFeatureId = "magus_arcana")),
            12 to listOf(SelectionGrant("magus_arcana_pick", setOf("magus_arcana"), "Magus Arcana", sourceFeatureId = "magus_arcana")),
            15 to listOf(SelectionGrant("magus_arcana_pick", setOf("magus_arcana"), "Magus Arcana", sourceFeatureId = "magus_arcana")),
            18 to listOf(SelectionGrant("magus_arcana_pick", setOf("magus_arcana"), "Magus Arcana", sourceFeatureId = "magus_arcana")),
        ),
    )

    val features: List<ClassFeatureDef> = listOf(
        ClassFeatureDef(
            id = "magus_cantrips",
            name = "Cantrips",
            description = "A magus can prepare a number of cantrips (0-level spells) each day as noted on the " +
                "spells-per-day table. These spells are cast like any other spell but are not expended when cast.",
        ),
        ClassFeatureDef(
            id = "magus_spellbook",
            name = "Spellbooks",
            description = "A magus must study his spellbook each day to prepare spells. Begins with all 0-level " +
                "magus spells plus three 1st-level magus spells of his choice, plus additional 1st-level spells " +
                "equal to his Intelligence modifier. Gains two new magus spells each level.",
        ),
        ClassFeatureDef(
            id = "magus_arcane_pool",
            name = "Arcane Pool (Su)",
            description = "Reservoir of arcane energy equal to 1/2 magus level (minimum 1) + Intelligence modifier. " +
                "Refreshes when preparing spells. As a swift action, expend 1 point to grant a held weapon a +1 " +
                "enhancement bonus for 1 minute (+1 per four levels beyond 1st, max +5 at 17th). At 5th level, " +
                "bonuses may buy weapon properties (dancing, flaming, flaming burst, frost, icy burst, keen, shock, " +
                "shocking burst, speed, vorpal). Only one weapon at a time. Tracked as magus_arcane_pool resource.",
            grantedEffectIds = setOf("magus_arcane_weapon"),
        ),
        ClassFeatureDef(
            id = "magus_spell_combat",
            name = "Spell Combat (Ex)",
            description = "As a full-round action with a free hand and a light or one-handed melee weapon, make all " +
                "melee attacks at −2 and cast a magus spell with casting time of 1 standard action (attack rolls " +
                "from the spell also take −2). May take an additional attack penalty up to Int bonus to gain the " +
                "same amount as a circumstance bonus on the concentration check when casting defensively.",
        ),
        ClassFeatureDef(
            id = "magus_spellstrike",
            name = "Spellstrike (Su)",
            description = "At 2nd level, when casting a touch spell from the magus list, deliver it through a melee " +
                "weapon attack instead of a free touch attack. On hit, weapon damage plus spell effects. Critical " +
                "uses weapon threat range; spell effect is always ×2 on a critical.",
        ),
        ClassFeatureDef(
            id = "magus_arcana",
            name = "Magus Arcana",
            description = "At 3rd level and every three levels thereafter, select one magus arcana. Unless noted, " +
                "each arcana may be selected only once. Arcana that affect spells only modify magus-list spells " +
                "unless otherwise noted.",
        ),
        ClassFeatureDef(
            id = "magus_spell_recall",
            name = "Spell Recall (Su)",
            description = "At 4th level, as a swift action recall a prepared and cast magus spell by expending " +
                "arcane pool points equal to the spell's level (minimum 1). The spell is prepared again.",
        ),
        ClassFeatureDef(
            id = "magus_bonus_feat",
            name = "Bonus Feat",
            description = "At 5th, 11th, and 17th level, gain a bonus combat, item creation, or metamagic feat " +
                "(must meet prerequisites).",
        ),
        ClassFeatureDef(
            id = "magus_knowledge_pool",
            name = "Knowledge Pool (Su)",
            description = "At 7th level, when preparing spells, expend up to Int bonus points from the arcane pool. " +
                "For each point, treat one spell from the magus list as if in the spellbook for that day only.",
        ),
        ClassFeatureDef(
            id = "magus_medium_armor",
            name = "Medium Armor (Ex)",
            description = "At 7th level, gain medium armor proficiency. Cast magus spells in medium armor without " +
                "arcane spell failure. Heavy armor and shields still cause failure as normal.",
        ),
        ClassFeatureDef(
            id = "magus_improved_spell_combat",
            name = "Improved Spell Combat (Ex)",
            description = "At 8th level, when using spell combat, gain a +2 circumstance bonus on concentration " +
                "checks in addition to any bonus from an attack-penalty trade.",
        ),
        ClassFeatureDef(
            id = "magus_fighter_training",
            name = "Fighter Training (Ex)",
            description = "At 10th level, count half magus level as fighter level for feat prerequisites. Stacks " +
                "with actual fighter levels.",
        ),
        ClassFeatureDef(
            id = "magus_improved_spell_recall",
            name = "Improved Spell Recall (Su)",
            description = "At 11th level, spell recall costs half the spell's level (min 1) in pool points. " +
                "Alternatively, as a swift action prepare any same-level spell from the spellbook by spending " +
                "pool equal to spell level (min 1); no metamagic on spells prepared this way.",
        ),
        ClassFeatureDef(
            id = "magus_heavy_armor",
            name = "Heavy Armor (Ex)",
            description = "At 13th level, gain heavy armor proficiency. Cast magus spells in heavy armor without " +
                "arcane spell failure. Shields still cause failure as normal.",
        ),
        ClassFeatureDef(
            id = "magus_greater_spell_combat",
            name = "Greater Spell Combat (Ex)",
            description = "At 14th level, when using spell combat, the concentration check bonus equals double the " +
                "attack penalty taken.",
        ),
        ClassFeatureDef(
            id = "magus_counterstrike",
            name = "Counterstrike (Ex)",
            description = "At 16th level, whenever an enemy within reach successfully casts a spell defensively, " +
                "that enemy provokes an attack of opportunity after the spell is complete (cannot disrupt the spell).",
        ),
        ClassFeatureDef(
            id = "magus_greater_spell_access",
            name = "Greater Spell Access (Su)",
            description = "At 19th level, add 14 wizard spells (two each of levels 0–6 not already on the magus " +
                "list) to the spellbook as magus spells. Ignore somatic components for these spells.",
        ),
        ClassFeatureDef(
            id = "magus_true_magus",
            name = "True Magus (Su)",
            description = "At 20th level, when using spell combat, no concentration check is required to cast " +
                "defensively. If the spell targets the same creature as the melee attacks, choose one: +2 to the " +
                "spell's save DC, +2 circumstance on caster level checks to overcome SR, or +2 circumstance on " +
                "attack rolls against that target this turn.",
            grantedEffectIds = setOf("magus_true_magus_focus"),
        ),
    )

    val effects: List<EffectDef> = listOf(
        EffectDef(
            id = "magus_arcane_weapon",
            name = "Arcane Pool Weapon",
            source = "Magus Arcane Pool",
            description = "Expended 1 arcane pool point: held weapon gains enhancement for 1 minute. Adjust bonus " +
                "to match magus level (+1 at 1st, +2 at 5th, +3 at 9th, +4 at 13th, +5 at 17th).",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.ENHANCEMENT, adjustmentId = "arcane_enh"),
                StatModifier(StatTarget.DAMAGE, 1, bonusType = BonusType.ENHANCEMENT, adjustmentId = "arcane_enh"),
            ),
            adjustments = listOf(
                com.grimlore.app.model.EffectAdjustmentDef(
                    id = "arcane_enh",
                    name = "Enhancement",
                    defaultValue = 1,
                    minimum = 1,
                    maximum = 5,
                ),
            ),
        ),
        EffectDef(
            id = "magus_true_magus_focus",
            name = "True Magus Focus",
            source = "True Magus",
            description = "+2 circumstance bonus on attack rolls against the shared spell/melee target this turn " +
                "(one of the three True Magus choices).",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 2, bonusType = BonusType.CIRCUMSTANCE),
            ),
        ),
    )

    /** Core / common magus arcana (pool id magus_arcana). Expand later from full d20pfsrd list. */
    val arcanaOptions: List<SelectableOptionDef> = listOf(
        SelectableOptionDef(
            id = "magus_arcana_arcane_accuracy",
            poolId = "magus_arcana",
            name = "Arcane Accuracy",
            description = "Spend 1 arcane pool point as a swift action to gain an insight bonus equal to Int " +
                "modifier on all attack rolls until end of turn.",
        ),
        SelectableOptionDef(
            id = "magus_arcana_close_range",
            poolId = "magus_arcana",
            name = "Close Range",
            description = "Deliver rays and ranged touch attacks as melee touch attacks within 30 feet using " +
                "spellstrike when applicable.",
        ),
        SelectableOptionDef(
            id = "magus_arcana_critical_strike",
            poolId = "magus_arcana",
            name = "Critical Strike",
            description = "Whenever you score a critical hit, you may cast a spell as a free action as part of " +
                "that attack (costs arcane pool points equal to spell level).",
        ),
        SelectableOptionDef(
            id = "magus_arcana_empowered_magic",
            poolId = "magus_arcana",
            name = "Empowered Magic",
            description = "Spend 1 arcane pool point as a free action to apply Empower Spell to a magus spell " +
                "without increasing level or casting time (1/day).",
        ),
        SelectableOptionDef(
            id = "magus_arcana_familiar",
            poolId = "magus_arcana",
            name = "Familiar",
            description = "Gain a familiar as a wizard of magus level. Levels stack with other familiar-granting " +
                "classes for familiar abilities.",
        ),
        SelectableOptionDef(
            id = "magus_arcana_hasted_assault",
            poolId = "magus_arcana",
            name = "Hasted Assault",
            description = "Spend 1 arcane pool point as a swift action to gain haste for a number of rounds equal " +
                "to Int modifier.",
        ),
        SelectableOptionDef(
            id = "magus_arcana_maneuver_mastery",
            poolId = "magus_arcana",
            name = "Maneuver Mastery",
            description = "Select one combat maneuver. Use magus level in place of base attack bonus when " +
                "calculating CMB for that maneuver.",
        ),
        SelectableOptionDef(
            id = "magus_arcana_maximized_magic",
            poolId = "magus_arcana",
            name = "Maximized Magic",
            description = "Spend 1 arcane pool point as a free action to apply Maximize Spell to a magus spell " +
                "without increasing level or casting time (1/day).",
        ),
        SelectableOptionDef(
            id = "magus_arcana_pool_strike",
            poolId = "magus_arcana",
            name = "Pool Strike",
            description = "As a standard action, spend 1 arcane pool point to make a melee touch attack dealing " +
                "1d6 force damage + 1d6 per two magus levels (max 10d6).",
        ),
        SelectableOptionDef(
            id = "magus_arcana_quickened_magic",
            poolId = "magus_arcana",
            name = "Quickened Magic",
            description = "Spend 1 arcane pool point as a free action to apply Quicken Spell to a magus spell " +
                "without increasing level (1/day).",
        ),
        SelectableOptionDef(
            id = "magus_arcana_reflection",
            poolId = "magus_arcana",
            name = "Reflection",
            description = "Spend 1 or more arcane pool points as an immediate action to attempt to reflect a spell " +
                "targeting only you (as spell turning).",
        ),
        SelectableOptionDef(
            id = "magus_arcana_spell_blending",
            poolId = "magus_arcana",
            name = "Spell Blending",
            description = "Add one wizard spell of a level you can cast to your magus spell list and spellbook. " +
                "May be selected multiple times.",
        ),
        SelectableOptionDef(
            id = "magus_arcana_spell_shield",
            poolId = "magus_arcana",
            name = "Spell Shield",
            description = "Spend 1 arcane pool point as an immediate action to gain a shield bonus to AC equal to " +
                "Int modifier until end of your next turn.",
        ),
        SelectableOptionDef(
            id = "magus_arcana_wand_wielder",
            poolId = "magus_arcana",
            name = "Wand Wielder",
            description = "The magus can activate a wand or staff in place of casting a spell when using spell combat.",
        ),
    )
}

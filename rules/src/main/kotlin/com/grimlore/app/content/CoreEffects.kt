package com.grimlore.app.content

import com.grimlore.app.model.EffectDef
import com.grimlore.app.model.EffectAdjustmentDef
import com.grimlore.app.model.EffectChargeDef
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * A starter set of common toggleable effects (class features and spells)
 * players reach for constantly during play. Each is authored using only the
 * unconditional part of its real benefit - conditional bonuses (Bless's
 * fear-save bonus, Haste's flat-footed exclusion nuance) are left out rather
 * than guessed at; anything not covered here can be added as a custom effect
 * from the character sheet. Smite Evil isn't included - its bonuses scale
 * with paladin level and Charisma and only apply against the smited target,
 * so it's handled as a dedicated computed toggle in the engine instead of a
 * flat-modifier effect.
 */
object CoreEffects {
    /**
     * Resist Energy lets the caster choose one energy type per casting - one fixed StatModifier
     * can't represent that, so all five are listed on the spell's effectIds and the player toggles
     * only the one matching their actual casting. Scales 10/20/30 by caster level (7th/11th) via
     * the shared "amount" adjustment.
     */
    private val resistEnergyVariants: List<EffectDef> = listOf(
        StatTarget.RESISTANCE_ACID to "Acid",
        StatTarget.RESISTANCE_COLD to "Cold",
        StatTarget.RESISTANCE_ELECTRICITY to "Electricity",
        StatTarget.RESISTANCE_FIRE to "Fire",
        StatTarget.RESISTANCE_SONIC to "Sonic",
    ).map { (target, label) ->
        EffectDef(
            id = "resist_energy_${label.lowercase()}",
            name = "Resist Energy ($label)",
            source = "Spell",
            description = "Resistance 10 (20 at CL 7, 30 at CL 11) against $label energy. One of five " +
                "energy-type variants of Resist Energy - only activate the one matching what you cast.",
            modifiers = listOf(StatModifier(target, 10, adjustmentId = "amount")),
            adjustments = listOf(EffectAdjustmentDef("amount", "Resistance", 10, 10, 30)),
        )
    }

    /**
     * Protection from Energy blocks all damage of one chosen energy type until a pool (12/caster
     * level, max 120) is exhausted - not a flat per-hit reduction, so it doesn't use a
     * RESISTANCE_* modifier at all (that would wrongly make it permanent and unlimited). The
     * charge count instead tracks the absorption pool for manual bookkeeping; set the maximum to
     * your own 12/CL before relying on it, since the sheet doesn't auto-scale it to caster level.
     */
    private val protectionFromEnergyVariants: List<EffectDef> = listOf("Acid", "Cold", "Electricity", "Fire", "Sonic").map { label ->
        EffectDef(
            id = "protection_from_energy_${label.lowercase()}",
            name = "Protection from Energy ($label)",
            source = "Spell",
            description = "Absorbs all $label damage until 12 points/caster level (max 120) have been absorbed, " +
                "then ends. One of five energy-type variants - only activate the one matching what you cast. " +
                "Charges track the absorption pool manually; the sheet doesn't compute or auto-scale the true " +
                "starting total for your caster level.",
            charges = EffectChargeDef(name = "Damage absorbed (of up to 120)", maximum = 120),
        )
    }

    /**
     * Righteous Might grants DR bypassed by the caster's opposed alignment (good casters get
     * DR/evil, evil casters get DR/good) - two variants since a single modifier can't branch on
     * the caster's own alignment. Scales 5 to 10 at CL 15 via the shared adjustment.
     */
    private val righteousMightVariants: List<EffectDef> = listOf(
        "good_caster" to "evil",
        "evil_caster" to "good",
    ).map { (variant, bypass) ->
        EffectDef(
            id = "righteous_might_$variant",
            name = "Righteous Might (${if (variant == "good_caster") "Good" else "Evil"} Caster)",
            source = "Spell",
            description = "DR 5/$bypass (10/$bypass at CL 15). The spell's other effects (doubled size, +4 " +
                "Str/Con, -2 Dex, +2 natural armor) aren't modeled here.",
            modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = bypass, adjustmentId = "amount")),
            adjustments = listOf(EffectAdjustmentDef("amount", "DR amount", 5, 5, 10)),
        )
    }

    val all: List<EffectDef> = listOf(
        EffectDef(
            id = "rage",
            name = "Rage",
            source = "Barbarian Class Feature",
            description = "Activates the Barbarian rage progression and selected Core rage powers. " +
                "Greater Rage and Mighty Rage scale the bonuses automatically.",
            modifiers = listOf(
                StatModifier(StatTarget.ABILITY_STR, 4, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.ABILITY_CON, 4, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.SAVE_WILL, 2, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.ARMOR_CLASS, -2),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, -2),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, -2),
            ),
        ),
        EffectDef(
            id = "ki_speed",
            name = "Ki Speed",
            source = "Monk Class Feature (Ki Pool)",
            description = "Spend 1 ki point for +20 ft. to speed for 1 round. Costs a ki point the character " +
                "sheet doesn't deduct - available from monk level 4 on, per the ki pool size already shown " +
                "on the Combat tab.",
            modifiers = listOf(StatModifier(StatTarget.SPEED, 20, bonusType = BonusType.ENHANCEMENT)),
        ),
        EffectDef(
            id = "ki_dodge",
            name = "Ki Dodge",
            source = "Monk Class Feature (Ki Pool)",
            description = "Spend 1 ki point for a +4 dodge bonus to AC for 1 round. Doesn't apply to " +
                "flat-footed AC (dodge bonuses are lost while flat-footed). Costs a ki point the character " +
                "sheet doesn't deduct.",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 4, bonusType = BonusType.DODGE),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 4, bonusType = BonusType.DODGE),
            ),
        ),
        EffectDef(
            id = "monk_unchained_diamond_resilience",
            name = "Diamond Resilience",
            source = "Monk (Unchained) Ki Power",
            description = "Spend 1 ki point (swift action) for DR 2/- for 1 minute (4/- at 16th, 6/- at 19th - " +
                "not auto-tracked, only the base value is applied). Costs a ki point the character sheet " +
                "doesn't deduct. Not auto-suggested (SelectableOptionDef has no grantedEffectIds field to link " +
                "ki powers to effects) - add manually once you've taken this ki power.",
            modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 2, descriptor = "-")),
        ),
        EffectDef(
            id = "mage_armor",
            name = "Mage Armor",
            source = "Spell",
            description = "+4 armor bonus to AC. Doesn't apply to touch AC.",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 4, bonusType = BonusType.ARMOR),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 4, bonusType = BonusType.ARMOR),
            ),
        ),
        EffectDef(
            id = "shield",
            name = "Shield",
            source = "Spell",
            description = "+4 shield bonus to AC (also blocks magic missile, not modeled). Doesn't apply to touch AC.",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 4, bonusType = BonusType.SHIELD),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 4, bonusType = BonusType.SHIELD),
            ),
        ),
        EffectDef(
            id = "bless",
            name = "Bless",
            source = "Spell",
            description = "+1 morale bonus on attack rolls and, when the Against fear context is enabled, " +
                "+1 morale bonus on saves against fear.",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.SAVE_FORTITUDE, 1, bonusType = BonusType.MORALE, condition = ModifierCondition.AGAINST_FEAR),
                StatModifier(StatTarget.SAVE_REFLEX, 1, bonusType = BonusType.MORALE, condition = ModifierCondition.AGAINST_FEAR),
                StatModifier(StatTarget.SAVE_WILL, 1, bonusType = BonusType.MORALE, condition = ModifierCondition.AGAINST_FEAR),
            ),
        ),
        EffectDef(
            id = "haste",
            name = "Haste",
            source = "Spell",
            description = "+1 attack, +1 dodge bonus to AC, +1 Reflex saves, +30 ft speed. The dodge bonus " +
                "is excluded from flat-footed AC; the extra attack at full BAB isn't modeled.",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 1),
                StatModifier(StatTarget.ARMOR_CLASS, 1, bonusType = BonusType.DODGE),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 1, bonusType = BonusType.DODGE),
                StatModifier(StatTarget.SAVE_REFLEX, 1, bonusType = BonusType.DODGE),
                StatModifier(StatTarget.SPEED, 30, bonusType = BonusType.ENHANCEMENT),
            ),
        ),
        EffectDef(
            id = "barkskin",
            name = "Barkskin",
            source = "Spell",
            description = "+2 natural armor bonus to AC (flat; the real spell scales with caster level). " +
                "Doesn't apply to touch AC.",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.NATURAL_ARMOR, adjustmentId = "bonus"),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 2, bonusType = BonusType.NATURAL_ARMOR, adjustmentId = "bonus"),
            ),
            adjustments = listOf(EffectAdjustmentDef("bonus", "Natural armor bonus", 2, 2, 5)),
        ),
        EffectDef(
            id = "bulls_strength",
            name = "Bull's Strength",
            source = "Spell",
            description = "+4 enhancement bonus to Strength.",
            modifiers = listOf(StatModifier(StatTarget.ABILITY_STR, 4, bonusType = BonusType.ENHANCEMENT)),
        ),
        EffectDef(
            id = "cats_grace",
            name = "Cat's Grace",
            source = "Spell",
            description = "+4 enhancement bonus to Dexterity.",
            modifiers = listOf(StatModifier(StatTarget.ABILITY_DEX, 4, bonusType = BonusType.ENHANCEMENT)),
        ),
        EffectDef(
            id = "bears_endurance",
            name = "Bear's Endurance",
            source = "Spell",
            description = "+4 enhancement bonus to Constitution.",
            modifiers = listOf(StatModifier(StatTarget.ABILITY_CON, 4, bonusType = BonusType.ENHANCEMENT)),
        ),
        EffectDef(
            id = "foxs_cunning",
            name = "Fox's Cunning",
            source = "Spell",
            description = "+4 enhancement bonus to Intelligence.",
            modifiers = listOf(StatModifier(StatTarget.ABILITY_INT, 4, bonusType = BonusType.ENHANCEMENT)),
        ),
        EffectDef(
            id = "owls_wisdom",
            name = "Owl's Wisdom",
            source = "Spell",
            description = "+4 enhancement bonus to Wisdom.",
            modifiers = listOf(StatModifier(StatTarget.ABILITY_WIS, 4, bonusType = BonusType.ENHANCEMENT)),
        ),
        EffectDef(
            id = "eagles_splendor",
            name = "Eagle's Splendor",
            source = "Spell",
            description = "+4 enhancement bonus to Charisma.",
            modifiers = listOf(StatModifier(StatTarget.ABILITY_CHA, 4, bonusType = BonusType.ENHANCEMENT)),
        ),
        EffectDef(
            id = "resistance",
            name = "Resistance",
            source = "Spell",
            description = "+1 resistance bonus on all saving throws.",
            modifiers = listOf(
                StatModifier(StatTarget.SAVE_FORTITUDE, 1, bonusType = BonusType.RESISTANCE),
                StatModifier(StatTarget.SAVE_REFLEX, 1, bonusType = BonusType.RESISTANCE),
                StatModifier(StatTarget.SAVE_WILL, 1, bonusType = BonusType.RESISTANCE),
            ),
        ),
        EffectDef(
            id = "shield_of_faith",
            name = "Shield of Faith",
            source = "Spell",
            description = "+2 deflection bonus to AC (flat; the real spell scales to +5 at CL 18). Deflection " +
                "applies to touch and flat-footed AC too, unlike armor/shield/natural armor bonuses.",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION, adjustmentId = "bonus"),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION, adjustmentId = "bonus"),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION, adjustmentId = "bonus"),
            ),
            adjustments = listOf(EffectAdjustmentDef("bonus", "Deflection bonus", 2, 2, 5)),
        ),
        EffectDef(
            id = "longstrider",
            name = "Longstrider",
            source = "Spell",
            description = "+10 ft. enhancement bonus to base speed.",
            modifiers = listOf(StatModifier(StatTarget.SPEED, 10, bonusType = BonusType.ENHANCEMENT)),
        ),
        EffectDef(
            id = "magic_fang",
            name = "Magic Fang",
            source = "Spell",
            description = "+1 enhancement bonus on attack and damage rolls. The real spell only affects one " +
                "natural weapon or unarmed strike; applied here to all attacks as a simplification.",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.ENHANCEMENT),
                StatModifier(StatTarget.DAMAGE, 1, bonusType = BonusType.ENHANCEMENT),
            ),
        ),
        EffectDef(
            id = "magic_weapon",
            name = "Magic Weapon",
            source = "Spell",
            description = "+1 enhancement bonus on attack and damage rolls. The real spell only affects one " +
                "weapon; applied here to all attacks as a simplification.",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.ENHANCEMENT),
                StatModifier(StatTarget.DAMAGE, 1, bonusType = BonusType.ENHANCEMENT),
            ),
        ),
        EffectDef(
            id = "magic_vestment",
            name = "Magic Vestment",
            source = "Spell",
            description = "+1 enhancement bonus to AC (flat; the real spell scales to +5 at CL 16, and only " +
                "affects armor/shield enhancement, not touch AC).",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 1, bonusType = BonusType.ENHANCEMENT, adjustmentId = "bonus"),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 1, bonusType = BonusType.ENHANCEMENT, adjustmentId = "bonus"),
            ),
            adjustments = listOf(EffectAdjustmentDef("bonus", "Enhancement bonus", 1, 1, 5)),
        ),
        EffectDef(
            id = "divine_favor",
            name = "Divine Favor",
            source = "Spell",
            description = "+1 luck bonus on attack and weapon damage rolls (flat; the real spell scales to +3 at CL 9).",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.LUCK, adjustmentId = "bonus"),
                StatModifier(StatTarget.DAMAGE, 1, bonusType = BonusType.LUCK, adjustmentId = "bonus"),
            ),
            adjustments = listOf(EffectAdjustmentDef("bonus", "Luck bonus", 1, 1, 3)),
        ),
        EffectDef(
            id = "aid",
            name = "Aid",
            source = "Spell",
            description = "+1 morale bonus on attack rolls and, when the Against fear context is enabled, " +
                "+1 morale bonus on saves against fear. Temporary hit points aren't modeled.",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.SAVE_FORTITUDE, 1, bonusType = BonusType.MORALE, condition = ModifierCondition.AGAINST_FEAR),
                StatModifier(StatTarget.SAVE_REFLEX, 1, bonusType = BonusType.MORALE, condition = ModifierCondition.AGAINST_FEAR),
                StatModifier(StatTarget.SAVE_WILL, 1, bonusType = BonusType.MORALE, condition = ModifierCondition.AGAINST_FEAR),
            ),
        ),
        EffectDef(
            id = "heroism",
            name = "Heroism",
            source = "Spell",
            description = "+2 morale bonus on attack rolls and saving throws. The additional bonus on " +
                "ability and skill checks isn't modeled.",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 2, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.SAVE_FORTITUDE, 2, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.SAVE_REFLEX, 2, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.SAVE_WILL, 2, bonusType = BonusType.MORALE),
            ),
        ),
        EffectDef(
            id = "divine_power",
            name = "Divine Power",
            source = "Spell",
            description = "+1 luck bonus on attack and weapon damage rolls (flat; the real spell scales to +6 " +
                "at CL 18). The temporary hit points and extra attack aren't modeled.",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.LUCK, adjustmentId = "bonus"),
                StatModifier(StatTarget.DAMAGE, 1, bonusType = BonusType.LUCK, adjustmentId = "bonus"),
            ),
            adjustments = listOf(EffectAdjustmentDef("bonus", "Luck bonus", 1, 1, 6)),
        ),
        EffectDef(
            id = "prayer",
            name = "Prayer",
            source = "Spell",
            description = "+1 luck bonus on your own attack, weapon damage, and saving throw rolls. The " +
                "matching bonus to allies and penalty to enemies within the burst aren't modeled.",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.LUCK),
                StatModifier(StatTarget.DAMAGE, 1, bonusType = BonusType.LUCK),
                StatModifier(StatTarget.SAVE_FORTITUDE, 1, bonusType = BonusType.LUCK),
                StatModifier(StatTarget.SAVE_REFLEX, 1, bonusType = BonusType.LUCK),
                StatModifier(StatTarget.SAVE_WILL, 1, bonusType = BonusType.LUCK),
            ),
        ),
        EffectDef(
            id = "foresight",
            name = "Foresight",
            source = "Spell",
            description = "+2 insight bonus to AC and Reflex saves. Never being surprised or flat-footed isn't modeled.",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.INSIGHT),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 2, bonusType = BonusType.INSIGHT),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 2, bonusType = BonusType.INSIGHT),
                StatModifier(StatTarget.SAVE_REFLEX, 2, bonusType = BonusType.INSIGHT),
            ),
        ),
        EffectDef(
            id = "true_strike",
            name = "True Strike",
            source = "Spell",
            description = "+20 insight bonus on your next single attack roll. Only applies to one attack " +
                "(toggle off after using it) - the sheet doesn't limit this to a single roll for you.",
            modifiers = listOf(StatModifier(StatTarget.ATTACK, 20, bonusType = BonusType.INSIGHT)),
        ),
        EffectDef(
            id = "heroism_greater",
            name = "Heroism, Greater",
            source = "Spell",
            description = "As heroism, but +4 morale bonus on attack rolls and saving throws. Immunity to " +
                "fear and the temporary hit points aren't modeled.",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 4, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.SAVE_FORTITUDE, 4, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.SAVE_REFLEX, 4, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.SAVE_WILL, 4, bonusType = BonusType.MORALE),
            ),
        ),
        EffectDef(
            id = "magic_fang_greater",
            name = "Magic Fang, Greater",
            source = "Spell",
            description = "As magic fang, but +1 enhancement bonus per four caster levels (max +5). The real " +
                "spell only affects one creature's natural weapons; applied here to all attacks as a " +
                "simplification, same as magic fang.",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.ENHANCEMENT, adjustmentId = "bonus"),
                StatModifier(StatTarget.DAMAGE, 1, bonusType = BonusType.ENHANCEMENT, adjustmentId = "bonus"),
            ),
            adjustments = listOf(EffectAdjustmentDef("bonus", "Enhancement bonus", 1, 1, 5)),
        ),
        EffectDef(
            id = "magic_weapon_greater",
            name = "Magic Weapon, Greater",
            source = "Spell",
            description = "As magic weapon, but +1 enhancement bonus per four caster levels (max +5). The " +
                "real spell only affects one weapon (or up to 50 projectiles); applied here to all attacks " +
                "as a simplification, same as magic weapon.",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.ENHANCEMENT, adjustmentId = "bonus"),
                StatModifier(StatTarget.DAMAGE, 1, bonusType = BonusType.ENHANCEMENT, adjustmentId = "bonus"),
            ),
            adjustments = listOf(EffectAdjustmentDef("bonus", "Enhancement bonus", 1, 1, 5)),
        ),
        EffectDef(
            id = "protection_from_evil",
            name = "Protection from Evil",
            source = "Spell",
            description = "+2 deflection bonus to AC and +2 resistance bonus on saves, both only against " +
                "attacks made by evil creatures (enable the Against evil context). New saves against mental " +
                "control and blocking contact by evil summoned creatures aren't modeled.",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION, condition = ModifierCondition.AGAINST_EVIL),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION, condition = ModifierCondition.AGAINST_EVIL),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION, condition = ModifierCondition.AGAINST_EVIL),
                StatModifier(StatTarget.SAVE_FORTITUDE, 2, bonusType = BonusType.RESISTANCE, condition = ModifierCondition.AGAINST_EVIL),
                StatModifier(StatTarget.SAVE_REFLEX, 2, bonusType = BonusType.RESISTANCE, condition = ModifierCondition.AGAINST_EVIL),
                StatModifier(StatTarget.SAVE_WILL, 2, bonusType = BonusType.RESISTANCE, condition = ModifierCondition.AGAINST_EVIL),
            ),
        ),
        EffectDef(
            id = "protection_from_good",
            name = "Protection from Good",
            source = "Spell",
            description = "As protection from evil, but wards against good creatures instead (enable the " +
                "Against good context).",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION, condition = ModifierCondition.AGAINST_GOOD),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION, condition = ModifierCondition.AGAINST_GOOD),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION, condition = ModifierCondition.AGAINST_GOOD),
                StatModifier(StatTarget.SAVE_FORTITUDE, 2, bonusType = BonusType.RESISTANCE, condition = ModifierCondition.AGAINST_GOOD),
                StatModifier(StatTarget.SAVE_REFLEX, 2, bonusType = BonusType.RESISTANCE, condition = ModifierCondition.AGAINST_GOOD),
                StatModifier(StatTarget.SAVE_WILL, 2, bonusType = BonusType.RESISTANCE, condition = ModifierCondition.AGAINST_GOOD),
            ),
        ),
        EffectDef(
            id = "protection_from_law",
            name = "Protection from Law",
            source = "Spell",
            description = "As protection from evil, but wards against lawful creatures instead (enable the " +
                "Against lawful context).",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION, condition = ModifierCondition.AGAINST_LAWFUL),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION, condition = ModifierCondition.AGAINST_LAWFUL),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION, condition = ModifierCondition.AGAINST_LAWFUL),
                StatModifier(StatTarget.SAVE_FORTITUDE, 2, bonusType = BonusType.RESISTANCE, condition = ModifierCondition.AGAINST_LAWFUL),
                StatModifier(StatTarget.SAVE_REFLEX, 2, bonusType = BonusType.RESISTANCE, condition = ModifierCondition.AGAINST_LAWFUL),
                StatModifier(StatTarget.SAVE_WILL, 2, bonusType = BonusType.RESISTANCE, condition = ModifierCondition.AGAINST_LAWFUL),
            ),
        ),
        EffectDef(
            id = "protection_from_chaos",
            name = "Protection from Chaos",
            source = "Spell",
            description = "As protection from evil, but wards against chaotic creatures instead (enable the " +
                "Against chaotic context).",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION, condition = ModifierCondition.AGAINST_CHAOTIC),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION, condition = ModifierCondition.AGAINST_CHAOTIC),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 2, bonusType = BonusType.DEFLECTION, condition = ModifierCondition.AGAINST_CHAOTIC),
                StatModifier(StatTarget.SAVE_FORTITUDE, 2, bonusType = BonusType.RESISTANCE, condition = ModifierCondition.AGAINST_CHAOTIC),
                StatModifier(StatTarget.SAVE_REFLEX, 2, bonusType = BonusType.RESISTANCE, condition = ModifierCondition.AGAINST_CHAOTIC),
                StatModifier(StatTarget.SAVE_WILL, 2, bonusType = BonusType.RESISTANCE, condition = ModifierCondition.AGAINST_CHAOTIC),
            ),
        ),
        EffectDef(
            id = "rage_spell",
            name = "Rage (Spell)",
            source = "Spell",
            description = "+2 Strength, +2 Constitution, +1 morale bonus on Will saves, -2 AC - a weaker, " +
                "communal version of the barbarian's rage that doesn't cause fatigue afterward. Named " +
                "separately from the barbarian class feature to keep both selectable.",
            modifiers = listOf(
                StatModifier(StatTarget.ABILITY_STR, 2, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.ABILITY_CON, 2, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.SAVE_WILL, 1, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.ARMOR_CLASS, -2),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, -2),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, -2),
            ),
        ),
    ) + resistEnergyVariants + protectionFromEnergyVariants + righteousMightVariants + listOf(
        EffectDef(
            id = "stoneskin",
            name = "Stoneskin",
            source = "Spell",
            description = "DR 10/adamantine. The real spell also caps total damage absorbed at 10/caster level " +
                "(max 150) before the effect ends - the sheet doesn't track that pool, only the flat reduction.",
            modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "adamantine")),
            charges = EffectChargeDef(name = "Damage absorbed (of up to 150)", maximum = 150),
        ),
        EffectDef(
            id = "protection_from_arrows",
            name = "Protection from Arrows",
            source = "Spell",
            description = "DR 10/magic against ranged weapons only. The real spell also caps total damage " +
                "absorbed at 10/caster level (max 100) before the effect ends - the sheet doesn't track that " +
                "pool, only the flat reduction.",
            modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "magic (ranged only)")),
            charges = EffectChargeDef(name = "Damage absorbed (of up to 100)", maximum = 100),
        ),
        EffectDef(
            id = "iron_body",
            name = "Iron Body",
            source = "Spell",
            description = "DR 15/adamantine. The spell's other effects (+6 Str, -6 Dex, half speed, many " +
                "immunities, 35% arcane spell failure) aren't modeled here.",
            modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 15, descriptor = "adamantine")),
        ),
        EffectDef(
            id = "gaseous_form",
            name = "Gaseous Form",
            source = "Spell",
            description = "DR 10/magic. The spell's other effects (immunity to poison/sneak attack/critical " +
                "hits, insubstantial form, fly speed) aren't modeled here.",
            modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "magic")),
        ),
        EffectDef(
            id = "form_of_the_dragon_ii",
            name = "Form of the Dragon II",
            source = "Spell",
            description = "DR 5/magic. The spell's polymorph effects (Large dragon form, breath weapon, size " +
                "bonuses) aren't modeled here.",
            modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "magic")),
        ),
        EffectDef(
            id = "form_of_the_dragon_iii",
            name = "Form of the Dragon III",
            source = "Spell",
            description = "DR 10/magic. The spell's polymorph effects (Huge dragon form, frightful presence, " +
                "elemental immunity, unlimited breath weapon) aren't modeled here.",
            modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "magic")),
        ),
        EffectDef(
            id = "elemental_body_iv",
            name = "Elemental Body IV",
            source = "Spell",
            description = "DR 5/-. The spell's polymorph effects (Huge elemental form and its movement/attacks) " +
                "aren't modeled here.",
            modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "-")),
        ),
    )
}

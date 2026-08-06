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
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.SelectionGrant
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.WeaponProficiency

/**
 * Samurai (cavalier alternate) + Antipaladin (paladin alternate).
 * https://www.d20pfsrd.com/classes/alternate-classes/samurai/
 * https://www.d20pfsrd.com/classes/alternate-classes/antipaladin/
 */
object SamuraiAntipaladinClasses {
    // Same 4-level prepared progression as Core paladin.
    private val fourLevelCaster: Map<Int, Map<Int, Int>> = mapOf(
        4 to mapOf(1 to 0),
        5 to mapOf(1 to 1),
        6 to mapOf(1 to 1),
        7 to mapOf(1 to 1, 2 to 0),
        8 to mapOf(1 to 1, 2 to 1),
        9 to mapOf(1 to 2, 2 to 1),
        10 to mapOf(1 to 2, 2 to 1, 3 to 0),
        11 to mapOf(1 to 2, 2 to 1, 3 to 1),
        12 to mapOf(1 to 2, 2 to 2, 3 to 1),
        13 to mapOf(1 to 3, 2 to 2, 3 to 1, 4 to 0),
        14 to mapOf(1 to 3, 2 to 2, 3 to 1, 4 to 1),
        15 to mapOf(1 to 3, 2 to 2, 3 to 2, 4 to 1),
        16 to mapOf(1 to 3, 2 to 3, 3 to 2, 4 to 1),
        17 to mapOf(1 to 4, 2 to 3, 3 to 2, 4 to 1),
        18 to mapOf(1 to 4, 2 to 3, 3 to 2, 4 to 2),
        19 to mapOf(1 to 4, 2 to 3, 3 to 3, 4 to 2),
        20 to mapOf(1 to 4, 2 to 4, 3 to 3, 4 to 3),
    )

    val samurai = ClassDef(
        id = "samurai",
        name = "Samurai",
        hitDie = 10,
        babProgression = BabProgression.FULL,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "bluff", "climb", "craft", "diplomacy", "handle_animal", "intimidate",
            "profession", "ride", "sense_motive", "swim",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        specificWeaponProficiencyIds = setOf("katana", "naginata", "wakizashi"),
        armorProficiencyCategories = setOf(
            ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.HEAVY, ArmorProficiency.SHIELD,
        ),
        classFeaturesByLevel = mapOf(
            1 to listOf("samurai_challenge", "samurai_mount", "samurai_order", "samurai_resolve"),
            2 to listOf("samurai_order_ability"),
            3 to listOf("samurai_weapon_expertise"),
            4 to listOf("samurai_challenge", "samurai_mounted_archer"),
            5 to listOf("samurai_banner"),
            6 to listOf("samurai_bonus_feat"),
            7 to listOf("samurai_challenge"),
            8 to listOf("samurai_order_ability"),
            9 to listOf("samurai_greater_resolve"),
            10 to listOf("samurai_challenge"),
            11 to listOf("samurai_honorable_stand"),
            12 to listOf("samurai_bonus_feat", "samurai_demanding_challenge"),
            13 to listOf("samurai_challenge"),
            14 to listOf("samurai_greater_banner"),
            15 to listOf("samurai_order_ability"),
            16 to listOf("samurai_challenge"),
            17 to listOf("samurai_true_resolve"),
            18 to listOf("samurai_bonus_feat"),
            19 to listOf("samurai_challenge"),
            20 to listOf("samurai_last_stand"),
        ),
        selectionGrantsByLevel = mapOf(
            1 to listOf(SelectionGrant("samurai_order_pick", setOf("samurai_order"), "Order", sourceFeatureId = "samurai_order")),
            3 to listOf(SelectionGrant("samurai_weapon_expertise_pick", setOf("samurai_weapon_expertise"), "Weapon Expertise", sourceFeatureId = "samurai_weapon_expertise")),
        ),
    )

    val antipaladin = ClassDef(
        id = "antipaladin",
        name = "Antipaladin",
        hitDie = 10,
        babProgression = BabProgression.FULL,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 2,
        classSkills = setOf(
            "bluff", "craft", "disguise", "handle_animal", "intimidate", "knowledge_religion",
            "profession", "ride", "sense_motive", "spellcraft", "stealth",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        armorProficiencyCategories = setOf(
            ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.HEAVY, ArmorProficiency.SHIELD,
        ),
        casterType = CasterType.PREPARED,
        spellcastingAbility = Ability.CHA,
        casterTradition = CasterTradition.DIVINE,
        spellsPerDayTable = fourLevelCaster,
        classFeaturesByLevel = mapOf(
            1 to listOf("antipaladin_aura_of_evil", "antipaladin_detect_good", "antipaladin_smite_good"),
            2 to listOf("antipaladin_touch_of_corruption", "antipaladin_unholy_resilience"),
            3 to listOf("antipaladin_aura_of_cowardice", "antipaladin_cruelty", "antipaladin_plague_bringer"),
            4 to listOf("antipaladin_channel_negative_energy", "antipaladin_smite_good"),
            5 to listOf("antipaladin_fiendish_boon"),
            6 to listOf("antipaladin_cruelty"),
            7 to listOf("antipaladin_smite_good"),
            8 to listOf("antipaladin_aura_of_despair"),
            9 to listOf("antipaladin_cruelty"),
            10 to listOf("antipaladin_smite_good"),
            11 to listOf("antipaladin_aura_of_vengeance"),
            12 to listOf("antipaladin_cruelty"),
            13 to listOf("antipaladin_smite_good"),
            14 to listOf("antipaladin_aura_of_sin"),
            15 to listOf("antipaladin_cruelty"),
            16 to listOf("antipaladin_smite_good"),
            17 to listOf("antipaladin_aura_of_depravity"),
            18 to listOf("antipaladin_cruelty"),
            19 to listOf("antipaladin_smite_good"),
            20 to listOf("antipaladin_unholy_champion"),
        ),
        selectionGrantsByLevel = mapOf(
            3 to listOf(SelectionGrant("antipaladin_cruelty_pick", setOf("antipaladin_cruelty"), "Cruelty", sourceFeatureId = "antipaladin_cruelty")),
            6 to listOf(SelectionGrant("antipaladin_cruelty_pick", setOf("antipaladin_cruelty"), "Cruelty", sourceFeatureId = "antipaladin_cruelty")),
            9 to listOf(SelectionGrant("antipaladin_cruelty_pick", setOf("antipaladin_cruelty"), "Cruelty", sourceFeatureId = "antipaladin_cruelty")),
            12 to listOf(SelectionGrant("antipaladin_cruelty_pick", setOf("antipaladin_cruelty"), "Cruelty", sourceFeatureId = "antipaladin_cruelty")),
            15 to listOf(SelectionGrant("antipaladin_cruelty_pick", setOf("antipaladin_cruelty"), "Cruelty", sourceFeatureId = "antipaladin_cruelty")),
            18 to listOf(SelectionGrant("antipaladin_cruelty_pick", setOf("antipaladin_cruelty"), "Cruelty", sourceFeatureId = "antipaladin_cruelty")),
        ),
    )

    val allClasses = listOf(samurai, antipaladin)

    val features: List<ClassFeatureDef> = listOf(
        // --- Samurai ---
        ClassFeatureDef(
            id = "samurai_challenge",
            name = "Challenge (Ex)",
            description = "Swift action: challenge one foe. Melee attacks deal extra damage equal to samurai level " +
                "against the target. −2 AC except vs the target. 1/day at 1st, +1/day every three levels (max 7/day). " +
                "Tracked as samurai_challenge resource.",
            grantedEffectIds = setOf("samurai_challenge_active"),
        ),
        ClassFeatureDef(
            id = "samurai_mount",
            name = "Mount (Ex)",
            description = "Loyal steed as a druid animal companion using samurai level as effective druid level. " +
                "Combat trained; Light Armor Proficiency. No share spells. No Ride ACP while mounted.",
        ),
        ClassFeatureDef(
            id = "samurai_order",
            name = "Order (Ex)",
            description = "Pledge to an order (typically warrior or ronin, or a cavalier order). Grants bonuses, " +
                "skills, edicts, and challenge rider. Changing order requires a level of service without benefits.",
        ),
        ClassFeatureDef(
            id = "samurai_order_ability",
            name = "Order Ability",
            description = "Gain the order ability listed for the current samurai/cavalier order at this level.",
        ),
        ClassFeatureDef(
            id = "samurai_resolve",
            name = "Resolve (Ex)",
            description = "1/day + 1/day per two levels after 1st. Spend to: remove fatigue/shaken/sickened " +
                "(and stronger at 8th); roll Fort/Will twice; or stabilize and stay conscious below 0 HP. Regain a " +
                "use when defeating the challenge target. Tracked as samurai_resolve.",
        ),
        ClassFeatureDef(
            id = "samurai_weapon_expertise",
            name = "Weapon Expertise (Ex)",
            description = "Select katana, longbow, naginata, or wakizashi. Draw as free action; +2 confirm criticals; " +
                "samurai levels count as fighter for feats specific to that weapon.",
        ),
        ClassFeatureDef(
            id = "samurai_mounted_archer",
            name = "Mounted Archer (Ex)",
            description = "Only −2 on ranged attacks while mount double-moves (−4 while running).",
        ),
        ClassFeatureDef(
            id = "samurai_banner",
            name = "Banner (Ex)",
            description = "Allies within 60 ft: +2 morale vs fear, +1 morale on charge attacks while banner visible. " +
                "+1 to both every five levels after 5th.",
            grantedEffectIds = setOf("samurai_banner_aura"),
        ),
        ClassFeatureDef(
            id = "samurai_bonus_feat",
            name = "Bonus Feat",
            description = "Combat bonus feat at 6th, 12th, and 18th (must meet prerequisites).",
        ),
        ClassFeatureDef(
            id = "samurai_greater_resolve",
            name = "Greater Resolve (Ex)",
            description = "Spend resolve as immediate action after a critical is confirmed against you to treat it as a normal hit.",
        ),
        ClassFeatureDef(
            id = "samurai_honorable_stand",
            name = "Honorable Stand (Ex)",
            description = "1/day (+1 at 16th): immune to shaken/frightened/panicked; stay conscious below 0 HP; " +
                "spend resolve to reroll a save. Retreat ends challenges for 24 hours.",
        ),
        ClassFeatureDef(
            id = "samurai_demanding_challenge",
            name = "Demanding Challenge (Ex)",
            description = "Challenged target within your threatened area takes −2 AC vs attacks from anyone but you.",
        ),
        ClassFeatureDef(
            id = "samurai_greater_banner",
            name = "Greater Banner (Ex)",
            description = "Allies within 60 ft: +2 morale vs charm/compulsion. Wave banner (standard) for an extra " +
                "save vs one effect (1/day per ally).",
        ),
        ClassFeatureDef(
            id = "samurai_true_resolve",
            name = "True Resolve (Ex)",
            description = "If at least 2 resolve remain, spend all remaining to avoid death: left at −1 HP, unconscious, stable.",
        ),
        ClassFeatureDef(
            id = "samurai_last_stand",
            name = "Last Stand (Ex)",
            description = "1/day with a challenge: weapons deal minimum damage (except crits); stay conscious below 0; " +
                "only the challenge target can kill you with weapons while ≤0 HP.",
        ),
        // --- Antipaladin ---
        ClassFeatureDef(
            id = "antipaladin_aura_of_evil",
            name = "Aura of Evil (Ex)",
            description = "Aura of evil equal to antipaladin level. Paladin smite evil deals 2/level on first hit vs antipaladin.",
        ),
        ClassFeatureDef(
            id = "antipaladin_detect_good",
            name = "Detect Good (Sp)",
            description = "At will detect good. Move action: focus on one target within 60 ft to learn aura strength.",
        ),
        ClassFeatureDef(
            id = "antipaladin_smite_good",
            name = "Smite Good (Su)",
            description = "Swift action: +Cha to attack and +level damage vs one good target; bypass DR; +Cha deflection " +
                "AC vs that target. Extra use every three levels after 1st (max 7). Tracked as antipaladin_smite_good.",
            grantedEffectIds = setOf("antipaladin_smite_good_active"),
        ),
        ClassFeatureDef(
            id = "antipaladin_unholy_resilience",
            name = "Unholy Resilience (Su)",
            description = "Add Charisma bonus (if any) to all saving throws.",
            // Cha-to-saves resolved in engine via feature flag pattern if needed; approximate with note.
        ),
        ClassFeatureDef(
            id = "antipaladin_touch_of_corruption",
            name = "Touch of Corruption (Su)",
            description = "1/2 level + Cha uses/day. Touch deals 1d6/two levels damage, or heals undead the same. " +
                "Tracked as antipaladin_touch_of_corruption.",
        ),
        ClassFeatureDef(
            id = "antipaladin_aura_of_cowardice",
            name = "Aura of Cowardice (Su)",
            description = "Enemies within 10 ft: −4 on saves vs fear; creatures immune to fear lose that immunity in the aura.",
        ),
        ClassFeatureDef(
            id = "antipaladin_plague_bringer",
            name = "Plague Bringer (Ex)",
            description = "No damage or penalties from diseases; can still contract and spread them.",
        ),
        ClassFeatureDef(
            id = "antipaladin_cruelty",
            name = "Cruelty (Su)",
            description = "At 3rd and every three levels, select a cruelty that adds a Fort-save rider to touch of corruption.",
        ),
        ClassFeatureDef(
            id = "antipaladin_channel_negative_energy",
            name = "Channel Negative Energy (Su)",
            description = "Channel negative energy as a cleric of antipaladin level; costs two uses of touch of corruption.",
        ),
        ClassFeatureDef(
            id = "antipaladin_fiendish_boon",
            name = "Fiendish Boon (Sp)",
            description = "Bond a weapon with fiendish spirit (+1 enh, +1/3 levels after 5th, max +6) or gain a fiendish servant.",
            grantedEffectIds = setOf("antipaladin_fiendish_weapon"),
        ),
        ClassFeatureDef(
            id = "antipaladin_aura_of_despair",
            name = "Aura of Despair (Su)",
            description = "Enemies within 10 ft take −2 on all saves (does not stack with aura of cowardice penalty).",
        ),
        ClassFeatureDef(
            id = "antipaladin_aura_of_vengeance",
            name = "Aura of Vengeance (Su)",
            description = "Expend two smites to grant smite good to allies within 10 ft using your bonuses for 1 minute.",
        ),
        ClassFeatureDef(
            id = "antipaladin_aura_of_sin",
            name = "Aura of Sin (Su)",
            description = "Your weapons and attacks vs enemies within 10 ft count as evil-aligned to overcome DR.",
        ),
        ClassFeatureDef(
            id = "antipaladin_aura_of_depravity",
            name = "Aura of Depravity (Su)",
            description = "DR 5/good. Enemies within 10 ft: −4 on saves vs compulsion.",
            modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "good")),
        ),
        ClassFeatureDef(
            id = "antipaladin_unholy_champion",
            name = "Unholy Champion (Su)",
            description = "DR 10/good. Smite good vs good outsider also banishes. Channel/touch of corruption deal max damage.",
            modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "good")),
        ),
    )

    val effects: List<EffectDef> = listOf(
        EffectDef(
            id = "samurai_challenge_active",
            name = "Challenge",
            source = "Samurai",
            description = "Challenging a foe: −2 AC except vs target. Extra melee damage = samurai level (apply on hit).",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, -2),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, -2),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, -2),
            ),
        ),
        EffectDef(
            id = "samurai_banner_aura",
            name = "Banner",
            source = "Samurai Banner",
            description = "+2 morale vs fear for allies within 60 ft (display banner). Charge attack bonus is live-play.",
            modifiers = listOf(
                StatModifier(StatTarget.SAVE_WILL, 2, bonusType = BonusType.MORALE, condition = ModifierCondition.AGAINST_FEAR),
                StatModifier(StatTarget.SAVE_FORTITUDE, 2, bonusType = BonusType.MORALE, condition = ModifierCondition.AGAINST_FEAR),
                StatModifier(StatTarget.SAVE_REFLEX, 2, bonusType = BonusType.MORALE, condition = ModifierCondition.AGAINST_FEAR),
            ),
        ),
        EffectDef(
            id = "antipaladin_smite_good_active",
            name = "Smite Good",
            source = "Antipaladin",
            description = "+Cha attack, +level damage, +Cha deflection AC vs the smite target (good creatures only).",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 0, bonusType = BonusType.UNTYPED, adjustmentId = "smite_atk"),
                StatModifier(StatTarget.DAMAGE, 0, bonusType = BonusType.UNTYPED, adjustmentId = "smite_dmg"),
                StatModifier(StatTarget.ARMOR_CLASS, 0, bonusType = BonusType.DEFLECTION, adjustmentId = "smite_ac"),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 0, bonusType = BonusType.DEFLECTION, adjustmentId = "smite_ac"),
            ),
            adjustments = listOf(
                com.grimlore.app.model.EffectAdjustmentDef("smite_atk", "Attack (Cha)", 0, 0, 10),
                com.grimlore.app.model.EffectAdjustmentDef("smite_dmg", "Damage (level)", 0, 0, 20),
                com.grimlore.app.model.EffectAdjustmentDef("smite_ac", "AC (Cha)", 0, 0, 10),
            ),
        ),
        EffectDef(
            id = "antipaladin_fiendish_weapon",
            name = "Fiendish Weapon",
            source = "Fiendish Boon",
            description = "Weapon enhancement from fiendish spirit (adjust to level: +1 at 5th … +6 at 20th).",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.ENHANCEMENT, adjustmentId = "fiend_enh"),
                StatModifier(StatTarget.DAMAGE, 1, bonusType = BonusType.ENHANCEMENT, adjustmentId = "fiend_enh"),
            ),
            adjustments = listOf(
                com.grimlore.app.model.EffectAdjustmentDef("fiend_enh", "Enhancement", 1, 1, 5),
            ),
        ),
    )

    val orderOptions = listOf("warrior", "ronin", "cockatrice", "dragon", "lion", "shield", "star", "sword", "tome").map {
        SelectableOptionDef(
            id = "samurai_order_$it",
            poolId = "samurai_order",
            name = "Order of the ${it.replaceFirstChar(Char::titlecase)}",
            description = "Samurai/cavalier order: $it. See d20pfsrd for edicts and abilities.",
        )
    }

    val weaponExpertiseOptions = listOf("katana", "longbow", "naginata", "wakizashi").map {
        SelectableOptionDef(
            id = "samurai_expertise_$it",
            poolId = "samurai_weapon_expertise",
            name = it.replaceFirstChar(Char::titlecase),
            description = "Weapon expertise with the $it.",
        )
    }

    val crueltyOptions = listOf(
        "fatigued", "shaken", "sickened", "dazed", "diseased", "staggered",
        "cursed", "exhausted", "frightened", "nauseated", "poisoned",
        "blinded", "deafened", "paralyzed", "stunned",
    ).map {
        SelectableOptionDef(
            id = "antipaladin_cruelty_$it",
            poolId = "antipaladin_cruelty",
            name = it.replaceFirstChar(Char::titlecase),
            description = "Touch of corruption cruelty: $it. Fort negates (DC 10 + 1/2 level + Cha).",
        )
    }
}

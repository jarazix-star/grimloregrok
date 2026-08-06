package com.grimlore.app.content

import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.BabProgression
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.ClassDef
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.EffectDef
import com.grimlore.app.model.FeatureChoice
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.SelectionGrant
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.WeaponProficiency

/**
 * Pathfinder gunslinger (Ultimate Combat) — full class table + mechanical feature defs.
 * Source: https://www.d20pfsrd.com/classes/base-classes/gunslinger/
 */
object GunslingerClass {
    val classDef = ClassDef(
        id = "gunslinger",
        name = "Gunslinger",
        hitDie = 10,
        babProgression = BabProgression.FULL,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.GOOD,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "acrobatics", "bluff", "climb", "craft", "handle_animal", "heal", "intimidate",
            "knowledge_engineering", "knowledge_local", "perception", "profession", "ride",
            "sleight_of_hand", "survival", "swim",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        // Firearms are not a separate WeaponProficiency tier in Grimlore; proficiency with all
        // firearms is granted by the gunsmith class feature text + engine note.
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT),
        classFeaturesByLevel = mapOf(
            1 to listOf(
                "gunslinger_gunsmith",
                "gunslinger_grit",
                "gunslinger_deeds",
                "gunslinger_deed_deadeye",
                "gunslinger_deed_gunslingers_dodge",
                "gunslinger_deed_quick_clear",
            ),
            2 to listOf("gunslinger_nimble_1"),
            3 to listOf(
                "gunslinger_deeds",
                "gunslinger_deed_gunslinger_initiative",
                "gunslinger_deed_pistol_whip",
                "gunslinger_deed_utility_shot",
            ),
            4 to listOf("gunslinger_bonus_feat"),
            5 to listOf("gunslinger_gun_training_1"),
            6 to listOf("gunslinger_nimble_2"),
            7 to listOf(
                "gunslinger_deeds",
                "gunslinger_deed_dead_shot",
                "gunslinger_deed_startling_shot",
                "gunslinger_deed_targeting",
            ),
            8 to listOf("gunslinger_bonus_feat"),
            9 to listOf("gunslinger_gun_training_2"),
            10 to listOf("gunslinger_nimble_3"),
            11 to listOf(
                "gunslinger_deeds",
                "gunslinger_deed_bleeding_wound",
                "gunslinger_deed_expert_loading",
                "gunslinger_deed_lightning_reload",
            ),
            12 to listOf("gunslinger_bonus_feat"),
            13 to listOf("gunslinger_gun_training_3"),
            14 to listOf("gunslinger_nimble_4"),
            15 to listOf(
                "gunslinger_deeds",
                "gunslinger_deed_evasive",
                "gunslinger_deed_menacing_shot",
                "gunslinger_deed_slingers_luck",
            ),
            16 to listOf("gunslinger_bonus_feat"),
            17 to listOf("gunslinger_gun_training_4"),
            18 to listOf("gunslinger_nimble_5"),
            19 to listOf(
                "gunslinger_deeds",
                "gunslinger_deed_cheat_death",
                "gunslinger_deed_deaths_shot",
                "gunslinger_deed_stunning_shot",
            ),
            20 to listOf("gunslinger_bonus_feat", "gunslinger_true_grit"),
        ),
        selectionGrantsByLevel = mapOf(
            5 to listOf(
                SelectionGrant(
                    selectionKey = "gunslinger_gun_training",
                    optionPoolIds = setOf("gunslinger_gun_training"),
                    label = "Gun Training Firearm",
                    sourceFeatureId = "gunslinger_gun_training_1",
                ),
            ),
            9 to listOf(
                SelectionGrant(
                    selectionKey = "gunslinger_gun_training",
                    optionPoolIds = setOf("gunslinger_gun_training"),
                    label = "Gun Training Firearm",
                    sourceFeatureId = "gunslinger_gun_training_2",
                ),
            ),
            13 to listOf(
                SelectionGrant(
                    selectionKey = "gunslinger_gun_training",
                    optionPoolIds = setOf("gunslinger_gun_training"),
                    label = "Gun Training Firearm",
                    sourceFeatureId = "gunslinger_gun_training_3",
                ),
            ),
            17 to listOf(
                SelectionGrant(
                    selectionKey = "gunslinger_gun_training",
                    optionPoolIds = setOf("gunslinger_gun_training"),
                    label = "Gun Training Firearm",
                    sourceFeatureId = "gunslinger_gun_training_4",
                ),
            ),
        ),
    )

    val features: List<ClassFeatureDef> = listOf(
        ClassFeatureDef(
            id = "gunslinger_gunsmith",
            name = "Gunsmith",
            description = "At 1st level, a gunslinger gains one firearm of her choice (blunderbuss, musket, or " +
                "pistol) as a battered starting weapon and gains Gunsmithing as a bonus feat. She is proficient " +
                "with all firearms. Others treat her battered starting firearm as broken.",
            // Gunsmithing feat is not auto-injected here; selection/editor can grant gunsmithing feat id.
        ),
        ClassFeatureDef(
            id = "gunslinger_grit",
            name = "Grit (Ex)",
            description = "At the start of each day, a gunslinger gains grit points equal to her Wisdom modifier " +
                "(minimum 1). She spends grit to perform deeds and regains grit on critical hits and killing blows " +
                "with firearms in combat (subject to HD/helpless restrictions). Maximum grit equals her Wisdom " +
                "modifier (minimum 1) unless modified by feats or items. Tracked as the gunslinger_grit resource pool.",
        ),
        ClassFeatureDef(
            id = "gunslinger_deeds",
            name = "Deeds",
            description = "Gunslingers spend grit points to accomplish deeds. A gunslinger can only perform deeds " +
                "of her level or lower. Individual deeds are granted as separate class features at the levels they " +
                "become available.",
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_deadeye",
            name = "Deed: Deadeye (Ex)",
            description = "At 1st level, spend 1 grit point per range increment beyond the first to resolve a " +
                "firearm attack against touch AC instead of normal AC. Still takes the −2 penalty per range " +
                "increment beyond the first.",
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_gunslingers_dodge",
            name = "Deed: Gunslinger's Dodge (Ex)",
            description = "At 1st level, when a ranged attack is made against the gunslinger, she can spend 1 grit " +
                "point to move 5 feet as an immediate action (+2 AC vs the attack) or drop prone (+4 AC vs the " +
                "attack). Light or medium armor and light load only.",
            grantedEffectIds = setOf("gunslinger_dodge_move", "gunslinger_dodge_prone"),
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_quick_clear",
            name = "Deed: Quick Clear (Ex)",
            description = "At 1st level, as a standard action remove the broken condition from a wielded firearm " +
                "gained by misfire if she has at least 1 grit. Spend 1 grit to do so as a move action instead.",
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_gunslinger_initiative",
            name = "Deed: Gunslinger Initiative (Ex)",
            description = "At 3rd level, as long as the gunslinger has at least 1 grit point, she gains a +2 bonus " +
                "on initiative checks. With Quick Draw, free hands, and a non-hidden firearm, she may draw a " +
                "firearm as part of the initiative check.",
            // Always-on approximation while the feature is known; grit gating is live-play.
            modifiers = listOf(StatModifier(StatTarget.INITIATIVE, 2, bonusType = BonusType.UNTYPED)),
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_pistol_whip",
            name = "Deed: Pistol-Whip (Ex)",
            description = "At 3rd level, spend 1 grit as a standard action to make a melee attack with a firearm " +
                "butt/handle (1d6 one-handed / 1d10 two-handed, 20/×2, bludgeoning) adding the firearm's " +
                "enhancement bonus to attack and damage. On hit, free combat maneuver to knock prone.",
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_utility_shot",
            name = "Deed: Utility Shot (Ex)",
            description = "At 3rd level, while she has at least 1 grit point, the gunslinger can apply Blast Lock, " +
                "Scoot Unattended Object, or Stop Bleeding to a firearm attack (declared before firing).",
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_dead_shot",
            name = "Deed: Dead Shot (Ex)",
            description = "At 7th level, spend 1 grit as a full-round action to pool iterative attacks into one " +
                "shot: roll all BAB attacks; each hit beyond the first adds base damage dice. Critical confirmation " +
                "uses highest BAB−5, reduced by 1 per extra threat (min 0). Not with scatter cone attacks.",
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_startling_shot",
            name = "Deed: Startling Shot (Ex)",
            description = "At 7th level, with at least 1 grit, spend a standard action to purposely miss a creature " +
                "she could hit; that creature is flat-footed until the start of its next turn.",
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_targeting",
            name = "Deed: Targeting (Ex)",
            description = "At 7th level, spend 1 grit as a full-round action for a single firearm attack targeting " +
                "arms, head, legs, torso, or wings with the listed special effects. Creatures immune to sneak " +
                "attack are immune.",
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_bleeding_wound",
            name = "Deed: Bleeding Wound (Ex)",
            description = "At 11th level, on a firearm hit vs a living creature, spend 1 grit as a free action for " +
                "bleed damage equal to Dex modifier, or 2 grit for 1 ability bleed (Str, Dex, or Con). Sneak-attack " +
                "immunity applies.",
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_expert_loading",
            name = "Deed: Expert Loading (Ex)",
            description = "At 11th level, when a broken firearm misfires, spend 1 grit to prevent explosion " +
                "(weapon remains broken).",
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_lightning_reload",
            name = "Deed: Lightning Reload (Ex)",
            description = "At 11th level, while she has at least 1 grit, reload a single barrel as a swift action " +
                "once per round (free action with Rapid Reload or alchemical cartridge). Does not provoke.",
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_evasive",
            name = "Deed: Evasive (Ex)",
            description = "At 15th level, while she has at least 1 grit point, the gunslinger gains evasion, " +
                "uncanny dodge, and improved uncanny dodge (using gunslinger level as rogue level for IUD).",
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_menacing_shot",
            name = "Deed: Menacing Shot (Ex)",
            description = "At 15th level, spend 1 grit, fire into the air, and affect living creatures in a 30-ft " +
                "burst as fear (spell). DC = 10 + 1/2 gunslinger level + Wisdom modifier.",
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_slingers_luck",
            name = "Deed: Slinger's Luck (Ex)",
            description = "At 15th level, spend 2 grit to reroll a saving throw or 1 grit to reroll a skill check " +
                "(must take second result). Cost cannot be reduced by True Grit or Signature Deed.",
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_cheat_death",
            name = "Deed: Cheat Death (Ex)",
            description = "At 19th level, when reduced to 0 or fewer HP, spend all remaining grit (minimum 1) to " +
                "instead be reduced to 1 hit point.",
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_deaths_shot",
            name = "Deed: Death's Shot (Ex)",
            description = "At 19th level, on a critical hit, spend 1 grit to deal normal damage and force a " +
                "Fortitude save (DC 10 + 1/2 level + Dex) or die. Death attack; does not restore grit.",
        ),
        ClassFeatureDef(
            id = "gunslinger_deed_stunning_shot",
            name = "Deed: Stunning Shot (Ex)",
            description = "At 19th level, on a hit, spend 2 grit to stun for 1 round (Fort DC 10 + 1/2 level + Wis). " +
                "Creatures immune to critical hits are immune.",
        ),
        ClassFeatureDef(
            id = "gunslinger_nimble_1",
            name = "Nimble +1 (Ex)",
            description = "Starting at 2nd level, a gunslinger gains a +1 dodge bonus to AC while wearing light or " +
                "no armor. Lost if she loses her Dexterity bonus to AC. Increases by +1 every four levels (max +5).",
            // Amount resolved in CharacterSheetEngine from highest nimble rank (does not stack ranks).
        ),
        ClassFeatureDef(
            id = "gunslinger_nimble_2",
            name = "Nimble +2 (Ex)",
            description = "Nimble dodge bonus to AC increases to +2 while wearing light or no armor.",
        ),
        ClassFeatureDef(
            id = "gunslinger_nimble_3",
            name = "Nimble +3 (Ex)",
            description = "Nimble dodge bonus to AC increases to +3 while wearing light or no armor.",
        ),
        ClassFeatureDef(
            id = "gunslinger_nimble_4",
            name = "Nimble +4 (Ex)",
            description = "Nimble dodge bonus to AC increases to +4 while wearing light or no armor.",
        ),
        ClassFeatureDef(
            id = "gunslinger_nimble_5",
            name = "Nimble +5 (Ex)",
            description = "Nimble dodge bonus to AC increases to +5 while wearing light or no armor.",
        ),
        ClassFeatureDef(
            id = "gunslinger_bonus_feat",
            name = "Bonus Feat",
            description = "At 4th level and every four levels thereafter, a gunslinger gains a bonus feat. These " +
                "bonus feats must be combat or grit feats.",
            choice = FeatureChoice.None, // combat/grit feat pick is editor-level; tracked as known feature
        ),
        ClassFeatureDef(
            id = "gunslinger_gun_training_1",
            name = "Gun Training 1 (Ex)",
            description = "At 5th level, select one specific type of firearm. Add Dexterity modifier to damage rolls " +
                "with that firearm type, and misfire value increases by 2 instead of 4 when misfiring with it.",
        ),
        ClassFeatureDef(
            id = "gunslinger_gun_training_2",
            name = "Gun Training 2 (Ex)",
            description = "At 9th level, select another firearm type for gun training.",
        ),
        ClassFeatureDef(
            id = "gunslinger_gun_training_3",
            name = "Gun Training 3 (Ex)",
            description = "At 13th level, select another firearm type for gun training.",
        ),
        ClassFeatureDef(
            id = "gunslinger_gun_training_4",
            name = "Gun Training 4 (Ex)",
            description = "At 17th level, select another firearm type for gun training.",
        ),
        ClassFeatureDef(
            id = "gunslinger_true_grit",
            name = "True Grit (Ex)",
            description = "At 20th level, pick two deeds that cost grit. Those deeds cost 1 grit fewer (minimum 0). " +
                "If reduced to 0 cost, she can perform them while she has at least 1 grit (or with 0 grit if they " +
                "already only required having 1 grit).",
        ),
    )

    /** Toggleable deed effects for live play. */
    val effects: List<EffectDef> = listOf(
        EffectDef(
            id = "gunslinger_dodge_move",
            name = "Gunslinger's Dodge (Move)",
            source = "Gunslinger Deed",
            description = "Spent 1 grit: moved 5 feet as immediate action; +2 AC vs the triggering ranged attack.",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.DODGE),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 2, bonusType = BonusType.DODGE),
            ),
        ),
        EffectDef(
            id = "gunslinger_dodge_prone",
            name = "Gunslinger's Dodge (Prone)",
            source = "Gunslinger Deed",
            description = "Spent 1 grit: dropped prone; +4 AC vs the triggering ranged attack.",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 4, bonusType = BonusType.DODGE),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 4, bonusType = BonusType.DODGE),
            ),
        ),
    )

    /** Firearm-type picks for gun training (pool id gunslinger_gun_training). */
    val gunTrainingOptions: List<SelectableOptionDef> = listOf(
        "pistol", "musket", "blunderbuss", "double_barreled_pistol", "double_barreled_musket",
        "pepperbox", "revolver", "rifle", "shotgun", "dragon_pistol", "culverin", "axe_musket",
    ).map { typeId ->
        SelectableOptionDef(
            id = "gun_training_$typeId",
            poolId = "gunslinger_gun_training",
            name = typeId.split('_').joinToString(" ") { it.replaceFirstChar(Char::titlecase) },
            description = "Gun training applies to the $typeId firearm type: add Dex to damage; " +
                "misfire increases by 2 instead of 4. Dex-to-damage applies when using a trained firearm type.",
            // Ranged damage bonus is resolved in CharacterSheetEngine from gun training picks + Dex.
        )
    }
}

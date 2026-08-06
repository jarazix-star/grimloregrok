package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.BabProgression
import com.grimlore.app.model.CasterTradition
import com.grimlore.app.model.CasterType
import com.grimlore.app.model.ClassDef
import com.grimlore.app.model.FeatType
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SelectionGrant
import com.grimlore.app.model.SpellSchool
import com.grimlore.app.model.WeaponProficiency

object CorePrestigeClasses {
    val arcaneArcher = ClassDef(
        id = "arcane_archer",
        name = "Arcane Archer",
        hitDie = 10,
        babProgression = BabProgression.FULL,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.GOOD,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        savesByLevel = mapOf(
            1 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 1, SavingThrow.WILL to 0),
            2 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 1, SavingThrow.WILL to 1),
            3 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 2, SavingThrow.WILL to 1),
            4 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 2, SavingThrow.WILL to 1),
            5 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 3, SavingThrow.WILL to 2),
            6 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 3, SavingThrow.WILL to 2),
            7 to mapOf(SavingThrow.FORTITUDE to 4, SavingThrow.REFLEX to 4, SavingThrow.WILL to 2),
            8 to mapOf(SavingThrow.FORTITUDE to 4, SavingThrow.REFLEX to 4, SavingThrow.WILL to 3),
            9 to mapOf(SavingThrow.FORTITUDE to 5, SavingThrow.REFLEX to 5, SavingThrow.WILL to 3),
            10 to mapOf(SavingThrow.FORTITUDE to 5, SavingThrow.REFLEX to 5, SavingThrow.WILL to 3),
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf("perception", "ride", "stealth", "survival"),
        classFeaturesByLevel = mapOf(
            1 to listOf("arcane_archer_enhance_arrows_magic"),
            2 to listOf("arcane_archer_imbue_arrow"),
            3 to listOf("arcane_archer_enhance_arrows_elemental"),
            4 to listOf("arcane_archer_seeker_arrow"),
            5 to listOf("arcane_archer_enhance_arrows_distance"),
            6 to listOf("arcane_archer_phase_arrow"),
            7 to listOf("arcane_archer_enhance_arrows_elemental_burst"),
            8 to listOf("arcane_archer_hail_of_arrows"),
            9 to listOf("arcane_archer_enhance_arrows_aligned"),
            10 to listOf("arcane_archer_arrow_of_death"),
        ),
        casterLevelStackingByLevel = setOf(2, 3, 4, 6, 7, 8, 10)
            .associateWith { setOf(CasterTradition.ARCANE) },
        isPrestigeClass = true,
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(6),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("precise_shot"),
            Prerequisite.HasFeatOption(
                "weapon_focus",
                setOf("longbow", "longbow_composite", "shortbow", "shortbow_composite")
                    .mapTo(linkedSetOf()) { "$CORE_WEAPON_SELECTION_PREFIX$it" },
            ),
            Prerequisite.CanCastSpellLevel(1, CasterTradition.ARCANE),
        ),
    )

    val arcaneTrickster = ClassDef(
        id = "arcane_trickster",
        name = "Arcane Trickster",
        hitDie = 6,
        babProgression = BabProgression.HALF,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.GOOD,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        savesByLevel = mapOf(
            1 to mapOf(SavingThrow.FORTITUDE to 0, SavingThrow.REFLEX to 1, SavingThrow.WILL to 1),
            2 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 1, SavingThrow.WILL to 1),
            3 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 2, SavingThrow.WILL to 2),
            4 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 2, SavingThrow.WILL to 2),
            5 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 3, SavingThrow.WILL to 3),
            6 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 3, SavingThrow.WILL to 3),
            7 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 4, SavingThrow.WILL to 4),
            8 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 4, SavingThrow.WILL to 4),
            9 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 5, SavingThrow.WILL to 5),
            10 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 5, SavingThrow.WILL to 5),
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "acrobatics", "appraise", "bluff", "climb", "diplomacy", "disable_device", "disguise",
            "escape_artist", "knowledge_arcana", "perception", "sense_motive", "sleight_of_hand",
            "spellcraft", "stealth", "swim",
        ) + CoreSkills.knowledgeIds,
        classFeaturesByLevel = mapOf(
            1 to listOf("arcane_trickster_ranged_legerdemain"),
            2 to listOf("arcane_trickster_sneak_attack_1d6"),
            3 to listOf("arcane_trickster_impromptu_sneak_attack_1"),
            4 to listOf("arcane_trickster_sneak_attack_2d6"),
            5 to listOf("arcane_trickster_tricky_spells_3"),
            6 to listOf("arcane_trickster_sneak_attack_3d6"),
            7 to listOf("arcane_trickster_impromptu_sneak_attack_2", "arcane_trickster_tricky_spells_4"),
            8 to listOf("arcane_trickster_sneak_attack_4d6"),
            9 to listOf("arcane_trickster_invisible_thief", "arcane_trickster_tricky_spells_5"),
            10 to listOf("arcane_trickster_sneak_attack_5d6", "arcane_trickster_surprise_spells"),
        ),
        casterLevelStackingByLevel = (1..10).associateWith { setOf(CasterTradition.ARCANE) },
        isPrestigeClass = true,
        prerequisites = listOf(
            Prerequisite.HasAlignment(
                setOf(
                    Alignment.NEUTRAL_GOOD, Alignment.CHAOTIC_GOOD,
                    Alignment.TRUE_NEUTRAL, Alignment.CHAOTIC_NEUTRAL,
                    Alignment.NEUTRAL_EVIL, Alignment.CHAOTIC_EVIL,
                ),
            ),
            Prerequisite.HasSkillRanks("disable_device", 4),
            Prerequisite.HasSkillRanks("escape_artist", 4),
            Prerequisite.HasSkillRanks("knowledge_arcana", 4),
            Prerequisite.CanCastSpell("mage_hand"),
            Prerequisite.CanCastSpellLevel(2, CasterTradition.ARCANE),
            Prerequisite.HasSneakAttackDice(2),
        ),
    )

    val assassin = ClassDef(
        id = "assassin",
        name = "Assassin",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.GOOD,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        savesByLevel = mapOf(
            1 to mapOf(SavingThrow.FORTITUDE to 0, SavingThrow.REFLEX to 1, SavingThrow.WILL to 0),
            2 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 1, SavingThrow.WILL to 1),
            3 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 2, SavingThrow.WILL to 1),
            4 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 2, SavingThrow.WILL to 1),
            5 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 3, SavingThrow.WILL to 2),
            6 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 3, SavingThrow.WILL to 2),
            7 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 4, SavingThrow.WILL to 2),
            8 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 4, SavingThrow.WILL to 3),
            9 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 5, SavingThrow.WILL to 3),
            10 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 5, SavingThrow.WILL to 3),
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "acrobatics", "bluff", "climb", "diplomacy", "disable_device", "disguise",
            "escape_artist", "intimidate", "linguistics", "perception", "sense_motive",
            "sleight_of_hand", "stealth", "swim", "use_magic_device",
        ),
        classFeaturesByLevel = mapOf(
            1 to listOf("assassin_sneak_attack_1d6", "assassin_death_attack", "assassin_poison_use"),
            2 to listOf("assassin_poison_save_bonus_1", "assassin_uncanny_dodge"),
            3 to listOf("assassin_sneak_attack_2d6"),
            4 to listOf("assassin_poison_save_bonus_2", "assassin_hidden_weapons", "assassin_true_death"),
            5 to listOf("assassin_improved_uncanny_dodge", "assassin_sneak_attack_3d6"),
            6 to listOf("assassin_poison_save_bonus_3", "assassin_quiet_death"),
            7 to listOf("assassin_sneak_attack_4d6"),
            8 to listOf("assassin_poison_save_bonus_4", "assassin_hide_in_plain_sight"),
            9 to listOf("assassin_sneak_attack_5d6", "assassin_swift_death"),
            10 to listOf("assassin_poison_save_bonus_5", "assassin_angel_of_death"),
        ),
        isPrestigeClass = true,
        prerequisites = listOf(
            Prerequisite.HasAlignment(
                setOf(Alignment.LAWFUL_EVIL, Alignment.NEUTRAL_EVIL, Alignment.CHAOTIC_EVIL),
            ),
            Prerequisite.HasSkillRanks("disguise", 2),
            Prerequisite.HasSkillRanks("stealth", 5),
        ),
    )

    val dragonDisciple = ClassDef(
        id = "dragon_disciple",
        name = "Dragon Disciple",
        hitDie = 12,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        savesByLevel = mapOf(
            1 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 0, SavingThrow.WILL to 1),
            2 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 1, SavingThrow.WILL to 1),
            3 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 1, SavingThrow.WILL to 2),
            4 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 1, SavingThrow.WILL to 2),
            5 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 2, SavingThrow.WILL to 3),
            6 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 2, SavingThrow.WILL to 3),
            7 to mapOf(SavingThrow.FORTITUDE to 4, SavingThrow.REFLEX to 2, SavingThrow.WILL to 4),
            8 to mapOf(SavingThrow.FORTITUDE to 4, SavingThrow.REFLEX to 3, SavingThrow.WILL to 4),
            9 to mapOf(SavingThrow.FORTITUDE to 5, SavingThrow.REFLEX to 3, SavingThrow.WILL to 5),
            10 to mapOf(SavingThrow.FORTITUDE to 5, SavingThrow.REFLEX to 3, SavingThrow.WILL to 5),
        ),
        skillPointsPerLevel = 2,
        classSkills = setOf("diplomacy", "escape_artist", "fly", "perception", "spellcraft") + CoreSkills.knowledgeIds,
        classFeaturesByLevel = mapOf(
            1 to listOf("dragon_disciple_blood_of_dragons", "dragon_disciple_natural_armor_1"),
            2 to listOf("dragon_disciple_ability_boost_str", "dragon_disciple_bloodline_feat", "dragon_disciple_dragon_bite"),
            3 to listOf("dragon_disciple_breath_weapon"),
            4 to listOf("dragon_disciple_ability_boost_str_2", "dragon_disciple_natural_armor_2"),
            5 to listOf("dragon_disciple_blindsense_30", "dragon_disciple_bloodline_feat_2"),
            6 to listOf("dragon_disciple_ability_boost_con"),
            7 to listOf("dragon_disciple_dragon_form_1_day", "dragon_disciple_natural_armor_3"),
            8 to listOf("dragon_disciple_ability_boost_int", "dragon_disciple_bloodline_feat_3"),
            9 to listOf("dragon_disciple_wings"),
            10 to listOf("dragon_disciple_blindsense_60", "dragon_disciple_dragon_form_2_day"),
        ),
        selectionGrantsByLevel = mapOf(
            1 to listOf(
                SelectionGrant(
                    selectionKey = SorcererBloodlines.DRAGON_TYPE_SELECTION,
                    optionPoolIds = setOf(SorcererBloodlines.DRAGON_TYPE_POOL),
                    label = "Dragon Type",
                    sourceFeatureId = "dragon_disciple_blood_of_dragons",
                ),
            ),
        ),
        casterLevelStackingByLevel = setOf(2, 3, 4, 6, 7, 8, 10)
            .associateWith { setOf(CasterTradition.ARCANE) },
        isPrestigeClass = true,
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_arcana", 5),
            Prerequisite.CanCastSpellLevel(1, CasterTradition.ARCANE, CasterType.SPONTANEOUS),
            Prerequisite.AnyOf(
                listOf(
                    Prerequisite.Not(Prerequisite.HasClassLevel("sorcerer", 1)),
                    Prerequisite.HasSelection("sorcerer_bloodline_draconic"),
                ),
            ),
        ),
    )

    val duelist = ClassDef(
        id = "duelist",
        name = "Duelist",
        hitDie = 10,
        babProgression = BabProgression.FULL,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.GOOD,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        savesByLevel = mapOf(
            1 to mapOf(SavingThrow.FORTITUDE to 0, SavingThrow.REFLEX to 1, SavingThrow.WILL to 0),
            2 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 1, SavingThrow.WILL to 1),
            3 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 2, SavingThrow.WILL to 1),
            4 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 2, SavingThrow.WILL to 1),
            5 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 3, SavingThrow.WILL to 2),
            6 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 3, SavingThrow.WILL to 2),
            7 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 4, SavingThrow.WILL to 2),
            8 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 4, SavingThrow.WILL to 3),
            9 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 5, SavingThrow.WILL to 3),
            10 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 5, SavingThrow.WILL to 3),
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "acrobatics", "bluff", "escape_artist", "perception", "perform", "sense_motive",
        ),
        classFeaturesByLevel = mapOf(
            1 to listOf("duelist_canny_defense", "duelist_precise_strike"),
            2 to listOf("duelist_improved_reaction_2", "duelist_parry"),
            3 to listOf("duelist_enhanced_mobility"),
            4 to listOf("duelist_combat_reflexes", "duelist_grace"),
            5 to listOf("duelist_riposte"),
            6 to listOf("duelist_acrobatic_charge"),
            7 to listOf("duelist_elaborate_defense"),
            8 to listOf("duelist_improved_reaction_4"),
            9 to listOf("duelist_deflect_arrows", "duelist_no_retreat"),
            10 to listOf("duelist_crippling_critical"),
        ),
        isPrestigeClass = true,
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(6),
            Prerequisite.HasSkillRanks("acrobatics", 2),
            Prerequisite.HasSkillRanks("perform", 2),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.HasFeat("weapon_finesse"),
        ),
    )

    val eldritchKnight = ClassDef(
        id = "eldritch_knight",
        name = "Eldritch Knight",
        hitDie = 10,
        babProgression = BabProgression.FULL,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        savesByLevel = mapOf(
            1 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 0, SavingThrow.WILL to 0),
            2 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 1, SavingThrow.WILL to 1),
            3 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 1, SavingThrow.WILL to 1),
            4 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 1, SavingThrow.WILL to 1),
            5 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 2, SavingThrow.WILL to 2),
            6 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 2, SavingThrow.WILL to 2),
            7 to mapOf(SavingThrow.FORTITUDE to 4, SavingThrow.REFLEX to 2, SavingThrow.WILL to 2),
            8 to mapOf(SavingThrow.FORTITUDE to 4, SavingThrow.REFLEX to 3, SavingThrow.WILL to 3),
            9 to mapOf(SavingThrow.FORTITUDE to 5, SavingThrow.REFLEX to 3, SavingThrow.WILL to 3),
            10 to mapOf(SavingThrow.FORTITUDE to 5, SavingThrow.REFLEX to 3, SavingThrow.WILL to 3),
        ),
        skillPointsPerLevel = 2,
        classSkills = setOf(
            "climb", "knowledge_arcana", "knowledge_nobility", "linguistics", "ride",
            "sense_motive", "spellcraft", "swim",
        ),
        classFeaturesByLevel = mapOf(
            1 to listOf("eldritch_knight_bonus_combat_feat", "eldritch_knight_diverse_training"),
            5 to listOf("eldritch_knight_bonus_combat_feat_2"),
            9 to listOf("eldritch_knight_bonus_combat_feat_3"),
            10 to listOf("eldritch_knight_spell_critical"),
        ),
        casterLevelStackingByLevel = (2..10).associateWith { setOf(CasterTradition.ARCANE) },
        isPrestigeClass = true,
        prerequisites = listOf(
            Prerequisite.HasWeaponProficiency(WeaponProficiency.MARTIAL),
            Prerequisite.CanCastSpellLevel(3, CasterTradition.ARCANE),
        ),
    )

    val loremaster = ClassDef(
        id = "loremaster",
        name = "Loremaster",
        hitDie = 6,
        babProgression = BabProgression.HALF,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        savesByLevel = mapOf(
            1 to mapOf(SavingThrow.FORTITUDE to 0, SavingThrow.REFLEX to 0, SavingThrow.WILL to 1),
            2 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 1, SavingThrow.WILL to 1),
            3 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 1, SavingThrow.WILL to 2),
            4 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 1, SavingThrow.WILL to 2),
            5 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 2, SavingThrow.WILL to 3),
            6 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 2, SavingThrow.WILL to 3),
            7 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 2, SavingThrow.WILL to 4),
            8 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 3, SavingThrow.WILL to 4),
            9 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 3, SavingThrow.WILL to 5),
            10 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 3, SavingThrow.WILL to 5),
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "appraise", "diplomacy", "handle_animal", "heal", "linguistics", "perform",
            "spellcraft", "use_magic_device",
        ) + CoreSkills.knowledgeIds,
        classFeaturesByLevel = mapOf(
            1 to listOf("loremaster_secret_1"),
            2 to listOf("loremaster_lore"),
            3 to listOf("loremaster_secret_2"),
            4 to listOf("loremaster_bonus_language_1"),
            5 to listOf("loremaster_secret_3"),
            6 to listOf("loremaster_greater_lore"),
            7 to listOf("loremaster_secret_4"),
            8 to listOf("loremaster_bonus_language_2"),
            9 to listOf("loremaster_secret_5"),
            10 to listOf("loremaster_true_lore"),
        ),
        selectionGrantsByLevel = listOf(1, 3, 5, 7, 9).associateWith { classLevel ->
            val secretNumber = (classLevel + 1) / 2
            val sourceFeatureId = "loremaster_secret_$secretNumber"
            listOf(
                SelectionGrant(
                    selectionKey = loremasterSecretSelectionKey(classLevel),
                    optionPoolIds = setOf(LOREMASTER_SECRET_POOL),
                    label = "Loremaster Secret",
                    sourceFeatureId = sourceFeatureId,
                ),
                SelectionGrant(
                    selectionKey = loremasterInstantMasterySelectionKey(classLevel),
                    optionPoolIds = setOf(LOREMASTER_INSTANT_MASTERY_SKILL_POOL),
                    label = "Instant Mastery skill",
                    sourceFeatureId = sourceFeatureId,
                ),
            )
        },
        casterLevelStackingByLevel = (1..10).associateWith { setOf(CasterTradition.ANY) },
        isPrestigeClass = true,
        prerequisites = listOf(
            Prerequisite.HasSkillRanksInSet(CoreSkills.knowledgeIds, ranks = 7, count = 2),
            Prerequisite.HasFeatOption(
                "skill_focus",
                CoreSkills.knowledgeIds.mapTo(linkedSetOf()) { "feat_skill_$it" },
            ),
            Prerequisite.HasFeatTypes(setOf(FeatType.METAMAGIC, FeatType.ITEM_CREATION), count = 3),
            Prerequisite.CanCastSchoolSpells(SpellSchool.DIVINATION, count = 7, minimumSpellLevel = 3),
        ),
    )

    val mysticTheurge = ClassDef(
        id = "mystic_theurge",
        name = "Mystic Theurge",
        hitDie = 6,
        babProgression = BabProgression.HALF,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        savesByLevel = mapOf(
            1 to mapOf(SavingThrow.FORTITUDE to 0, SavingThrow.REFLEX to 0, SavingThrow.WILL to 1),
            2 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 1, SavingThrow.WILL to 1),
            3 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 1, SavingThrow.WILL to 2),
            4 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 1, SavingThrow.WILL to 2),
            5 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 2, SavingThrow.WILL to 3),
            6 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 2, SavingThrow.WILL to 3),
            7 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 2, SavingThrow.WILL to 4),
            8 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 3, SavingThrow.WILL to 4),
            9 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 3, SavingThrow.WILL to 5),
            10 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 3, SavingThrow.WILL to 5),
        ),
        skillPointsPerLevel = 2,
        classSkills = setOf("knowledge_arcana", "knowledge_religion", "sense_motive", "spellcraft"),
        classFeaturesByLevel = mapOf(
            1 to listOf("mystic_theurge_combined_spells_1"),
            3 to listOf("mystic_theurge_combined_spells_2"),
            5 to listOf("mystic_theurge_combined_spells_3"),
            7 to listOf("mystic_theurge_combined_spells_4"),
            9 to listOf("mystic_theurge_combined_spells_5"),
            10 to listOf("mystic_theurge_spell_synthesis"),
        ),
        casterLevelStackingByLevel = (1..10).associateWith {
            setOf(CasterTradition.ARCANE, CasterTradition.DIVINE)
        },
        isPrestigeClass = true,
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_arcana", 3),
            Prerequisite.HasSkillRanks("knowledge_religion", 3),
            Prerequisite.CanCastSpellLevel(2, CasterTradition.ARCANE),
            Prerequisite.CanCastSpellLevel(2, CasterTradition.DIVINE),
        ),
    )

    val pathfinderChronicler = ClassDef(
        id = "pathfinder_chronicler",
        name = "Pathfinder Chronicler",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.GOOD,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        savesByLevel = mapOf(
            1 to mapOf(SavingThrow.FORTITUDE to 0, SavingThrow.REFLEX to 1, SavingThrow.WILL to 1),
            2 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 1, SavingThrow.WILL to 1),
            3 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 2, SavingThrow.WILL to 2),
            4 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 2, SavingThrow.WILL to 2),
            5 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 3, SavingThrow.WILL to 3),
            6 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 3, SavingThrow.WILL to 3),
            7 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 4, SavingThrow.WILL to 4),
            8 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 4, SavingThrow.WILL to 4),
            9 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 5, SavingThrow.WILL to 5),
            10 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 5, SavingThrow.WILL to 5),
        ),
        skillPointsPerLevel = 8,
        classSkills = setOf(
            "appraise", "bluff", "diplomacy", "disguise", "escape_artist", "intimidate",
            "linguistics", "perception", "perform", "ride", "sense_motive", "sleight_of_hand",
            "survival", "use_magic_device",
        ) + CoreSkills.knowledgeIds,
        classFeaturesByLevel = mapOf(
            1 to listOf("pfc_bardic_knowledge", "pfc_deep_pockets", "pfc_master_scribe"),
            2 to listOf("pfc_live_to_tell_the_tale", "pfc_pathfinding"),
            3 to listOf("pfc_bardic_performance", "pfc_improved_aid"),
            4 to listOf("pfc_epic_tales"),
            5 to listOf("pfc_whispering_campaign"),
            6 to listOf("pfc_inspired_action_move"),
            7 to listOf("pfc_call_down_the_legends"),
            8 to listOf("pfc_greater_epic_tales"),
            9 to listOf("pfc_inspired_action_standard"),
            10 to listOf("pfc_lay_of_the_exalted_dead"),
        ),
        isPrestigeClass = true,
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("linguistics", 3),
            Prerequisite.HasSkillRanks("perform", 5),
            Prerequisite.HasSkillRanks("profession", 5),
        ),
    )

    val shadowdancer = ClassDef(
        id = "shadowdancer",
        name = "Shadowdancer",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.GOOD,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        savesByLevel = mapOf(
            1 to mapOf(SavingThrow.FORTITUDE to 0, SavingThrow.REFLEX to 1, SavingThrow.WILL to 0),
            2 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 1, SavingThrow.WILL to 1),
            3 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 2, SavingThrow.WILL to 1),
            4 to mapOf(SavingThrow.FORTITUDE to 1, SavingThrow.REFLEX to 2, SavingThrow.WILL to 1),
            5 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 3, SavingThrow.WILL to 2),
            6 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 3, SavingThrow.WILL to 2),
            7 to mapOf(SavingThrow.FORTITUDE to 2, SavingThrow.REFLEX to 4, SavingThrow.WILL to 2),
            8 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 4, SavingThrow.WILL to 3),
            9 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 5, SavingThrow.WILL to 3),
            10 to mapOf(SavingThrow.FORTITUDE to 3, SavingThrow.REFLEX to 5, SavingThrow.WILL to 3),
        ),
        skillPointsPerLevel = 6,
        classSkills = setOf(
            "acrobatics", "bluff", "diplomacy", "disguise", "escape_artist", "perception",
            "perform", "sleight_of_hand", "stealth",
        ),
        classFeaturesByLevel = mapOf(
            1 to listOf("shadowdancer_hide_in_plain_sight"),
            2 to listOf("shadowdancer_evasion", "shadowdancer_darkvision", "shadowdancer_uncanny_dodge"),
            3 to listOf("shadowdancer_rogue_talent_1", "shadowdancer_shadow_illusion", "shadowdancer_summon_shadow"),
            4 to listOf("shadowdancer_shadow_call", "shadowdancer_shadow_jump_40"),
            5 to listOf("shadowdancer_defensive_roll", "shadowdancer_improved_uncanny_dodge"),
            6 to listOf("shadowdancer_rogue_talent_2", "shadowdancer_shadow_jump_80"),
            7 to listOf("shadowdancer_slippery_mind"),
            8 to listOf("shadowdancer_shadow_jump_160", "shadowdancer_shadow_power"),
            9 to listOf("shadowdancer_rogue_talent_3"),
            10 to listOf("shadowdancer_improved_evasion", "shadowdancer_shadow_jump_320", "shadowdancer_shadow_master"),
        ),
        isPrestigeClass = true,
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("stealth", 5),
            Prerequisite.HasSkillRanks("perform", 2),
            Prerequisite.HasFeat("combat_reflexes"),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
        ),
    )

    val all: List<ClassDef> = listOf(
        arcaneArcher, arcaneTrickster, assassin, dragonDisciple, duelist,
        eldritchKnight, loremaster, mysticTheurge, pathfinderChronicler, shadowdancer,
    )
}

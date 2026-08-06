package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.EffectDef
import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType
import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef
import com.grimlore.app.model.MagicItemResourceDef
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.SkillDef
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

object GodlingCampaignSkills {
    val ritualLore = SkillDef(
        "ritual_lore", "Ritual Lore", Ability.INT, trainedOnly = true,
        description = "Identify, research, design, and perform the campaign's formal magical rituals.",
    )
    val craftRitual = SkillDef(
        "craft_ritual", "Craft (Ritual)", Ability.INT,
        description = "Create ritual tools, circles, seals, and other material components.",
    )
    val professionSailor = SkillDef(
        "profession_sailor", "Profession (Sailor)", Ability.WIS, trainedOnly = true,
        description = "Operate, navigate, command, and maintain a sailing vessel.",
    )
    val all = listOf(ritualLore, craftRitual, professionSailor)
}

object GodlingCampaignEffects {
    const val SPELL_DC_PLUS_FIVE = "codex_next_spell_dc_plus_5"
    val all = listOf(
        EffectDef(
            id = SPELL_DC_PLUS_FIVE,
            name = "Artifact Spell Focus (+5 DC)",
            source = "Godling campaign artifact",
            description = "Activate for the next qualifying spell, then turn this effect off after that spell is cast.",
            modifiers = listOf(StatModifier(StatTarget.SPELL_DC, 5, bonusType = BonusType.UNTYPED)),
        ),
    )
}

object GodlingCampaignFeats {
    val signatureSkillDiplomacy = FeatDef(
        id = "codex_signature_skill_diplomacy",
        name = "Signature Skill (Diplomacy)",
        types = setOf(FeatType.GENERAL),
        benefit = "Gain the Diplomacy skill unlocks for the number of ranks you possess.",
    )
    val all = listOf(signatureSkillDiplomacy)
}

object GodlingCampaignFeatures {
    val all = listOf(
        ClassFeatureDef("codex_evasion", "Evasion", "Take no damage on a successful Reflex save against an effect that normally deals half damage."),
        ClassFeatureDef("codex_freedom_of_movement", "Freedom of Movement", "Continually act as though protected by freedom of movement while the Ring of the Suzerain is worn."),
    )
}

object GodlingCampaignItems {
    /** Stable translation manifest back to the project-authored Hero Lab Thing IDs. */
    val heroLabThingIds: Map<String, String> = mapOf(
        "codex_belt_physical_perfection_8" to "ioCdxPhP8",
        "codex_book_of_rituals" to "ioCdxBkRit",
        "codex_cats_paw" to "ioCdxCatPw",
        "codex_eyebrow_piercing_confidence" to "ioCdxEbCon",
        "codex_gloves_sense_vitals" to "ioCdxSnVit",
        "codex_hermes_boots_speed" to "ioCdxHerBt",
        "codex_hermes_earrings_arcane_refrain" to "ioCdxArcRf",
        "codex_luckstone" to "ioCdxLuckSt",
        "codex_ring_suzerain" to "irCdxSuzer",
        "codex_ritual_knife" to "ioCdxRitKn",
        "codex_robe_arcane_heritage_tattoo" to "ioCdxRoTat",
        "codex_cyclops_helm_tattoo" to "ioCdxCyTat",
        "codex_captains_hat" to "ioCdxCapHt",
    )

    private fun ability(target: StatTarget, amount: Int, type: BonusType) =
        StatModifier(target, amount, bonusType = type)
    private fun skill(skillId: String, amount: Int, type: BonusType) =
        StatModifier(StatTarget.SKILL, amount, skillId = skillId, bonusType = type)

    val beltPhysicalPerfection8 = MagicItemDef(
        id = "codex_belt_physical_perfection_8", name = "Belt of Physical Perfection +8",
        category = MagicItemCategory.WONDROUS, casterLevel = 20, auraSchool = "transmutation",
        price = 256_000.0, slot = "waist",
        prerequisites = "Craft Wondrous Item, bear's endurance, bull's strength, cat's grace",
        description = "Epic campaign belt granting a +8 enhancement bonus to Strength, Dexterity, and Constitution while equipped.",
        modifiers = listOf(
            ability(StatTarget.ABILITY_STR, 8, BonusType.ENHANCEMENT),
            ability(StatTarget.ABILITY_DEX, 8, BonusType.ENHANCEMENT),
            ability(StatTarget.ABILITY_CON, 8, BonusType.ENHANCEMENT),
        ),
    )
    val bookOfRituals = MagicItemDef(
        id = "codex_book_of_rituals", name = "Book of Rituals", category = MagicItemCategory.WONDROUS,
        casterLevel = 0, auraSchool = "varied", slot = "slotless",
        description = "Annotated ritual tome granting +15 competence on Ritual Lore checks.",
        modifiers = listOf(skill("ritual_lore", 15, BonusType.COMPETENCE)),
    )
    val catsPaw = MagicItemDef(
        id = "codex_cats_paw", name = "Cat's Paw", category = MagicItemCategory.WONDROUS,
        casterLevel = 0, auraSchool = "illusion", slot = "slotless",
        description = "Enchanted feline-paw charm granting +15 competence on Stealth checks.",
        modifiers = listOf(skill("stealth", 15, BonusType.COMPETENCE)),
    )
    val eyebrowPiercing = MagicItemDef(
        id = "codex_eyebrow_piercing_confidence", name = "Eyebrow Piercing of Confidence",
        category = MagicItemCategory.ARTIFACT_MAJOR, casterLevel = 20, auraSchool = "varied", slot = "eyes",
        description = "Grants +4 luck to Intelligence, Wisdom, and Charisma; raises Fatal Flaw DC by 5. Twice per day, spend 1 Mythic Power as a swift action to give the next spell cast within 1 round +5 save DC.",
        modifiers = listOf(
            ability(StatTarget.ABILITY_INT, 4, BonusType.LUCK),
            ability(StatTarget.ABILITY_WIS, 4, BonusType.LUCK),
            ability(StatTarget.ABILITY_CHA, 4, BonusType.LUCK),
        ),
        grantedEffectIds = setOf(GodlingCampaignEffects.SPELL_DC_PLUS_FIVE),
        trackedResources = listOf(MagicItemResourceDef("spell_focus", "Eyebrow Piercing Spell Focus", 2)),
    )
    val glovesSenseVitals = MagicItemDef(
        id = "codex_gloves_sense_vitals", name = "Gloves of Sense Vitals",
        category = MagicItemCategory.ARTIFACT_MINOR, casterLevel = 15, auraSchool = "divination", slot = "hands",
        description = "While equipped, grant +5d6 sneak attack damage, stacking with existing sneak attack.",
        bonusSneakAttackDice = 5,
    )
    val hermesBoots = MagicItemDef(
        id = "codex_hermes_boots_speed", name = "Hermes's Boots of Speed",
        category = MagicItemCategory.ARTIFACT_MAJOR, casterLevel = 15, auraSchool = "varied", slot = "feet",
        description = "Increase land speed by 10 feet and grant +5 competence on Acrobatics. Fly 60 feet (average) 3/day for 5 minutes; quickened haste 3/day as a free action; +5 save DC to one spell 1/day.",
        modifiers = listOf(
            ability(StatTarget.SPEED, 10, BonusType.ENHANCEMENT),
            skill("acrobatics", 5, BonusType.COMPETENCE),
        ),
        grantedEffectIds = setOf(GodlingCampaignEffects.SPELL_DC_PLUS_FIVE),
        trackedResources = listOf(
            MagicItemResourceDef("flight", "Hermes Boots Flight", 3),
            MagicItemResourceDef("quickened_haste", "Hermes Boots Quickened Haste", 3),
            MagicItemResourceDef("spell_dc", "Hermes Boots +5 Spell DC", 1),
        ),
    )
    val hermesEarrings = MagicItemDef(
        id = "codex_hermes_earrings_arcane_refrain", name = "Hermes' Earrings of Arcane Refrain",
        category = MagicItemCategory.ARTIFACT_MAJOR, casterLevel = 20, auraSchool = "varied", slot = "slotless",
        description = "Grant Reach Spell, Quicken Spell, Selective Spell, Signature Skill (Diplomacy), Deceitful, Additional Traits, and Extra Revelation while worn.",
        grantedFeatIds = setOf(
            "metamagic_reach_spell_metamagic", "quicken_spell", "metamagic_selective_spell_metamagic",
            "codex_signature_skill_diplomacy", "deceitful", "general_additional_traits", "general_extra_revelation_1",
        ),
    )
    val codexLuckstone = MagicItemDef(
        id = "codex_luckstone", name = "Stone of Good Luck (Luckstone) [Codex]",
        category = MagicItemCategory.WONDROUS, casterLevel = 5, auraSchool = "evocation", price = 20_000.0,
        slot = "slotless",
        description = "Grants +1 luck on saves and skill checks. Fate's Favored increases the typed luck bonus through normal stacking rules.",
        modifiers = listOf(
            ability(StatTarget.SAVE_FORTITUDE, 1, BonusType.LUCK),
            ability(StatTarget.SAVE_REFLEX, 1, BonusType.LUCK),
            ability(StatTarget.SAVE_WILL, 1, BonusType.LUCK),
            ability(StatTarget.ALL_SKILLS, 1, BonusType.LUCK),
        ),
    )
    val ringSuzerain = MagicItemDef(
        id = "codex_ring_suzerain", name = "Ring of the Suzerain",
        category = MagicItemCategory.ARTIFACT_MAJOR, casterLevel = 20, auraSchool = "varied", slot = "ring",
        description = "Grants evasion, freedom of movement, +5 competence to Initiative and all Charisma-, Dexterity-, and Intelligence-based skill checks, plus the Ring of the Ecclesiarch leadership and spell powers described in the item rules.",
        modifiers = listOf(ability(StatTarget.INITIATIVE, 5, BonusType.COMPETENCE)) +
            (CoreSkills.all + GodlingCampaignSkills.all)
                .filter { it.keyAbility in setOf(Ability.CHA, Ability.DEX, Ability.INT) }
                .map { skill(it.id, 5, BonusType.COMPETENCE) },
        grantedFeatureIds = setOf("codex_evasion", "codex_freedom_of_movement"),
        trackedResources = listOf(
            MagicItemResourceDef("prayer", "Ring of the Suzerain Prayer", 1),
            MagicItemResourceDef("enter_image", "Ring of the Suzerain Enter Image", 1),
        ),
    )
    val ritualKnife = MagicItemDef(
        id = "codex_ritual_knife", name = "Ritual Knife", category = MagicItemCategory.WONDROUS,
        casterLevel = 0, auraSchool = "varied", slot = "slotless",
        description = "Ceremonial knife granting +15 competence on Craft (Ritual) checks.",
        modifiers = listOf(skill("craft_ritual", 15, BonusType.COMPETENCE)),
    )
    val robeHeritageTattoo = MagicItemDef(
        id = "codex_robe_arcane_heritage_tattoo", name = "Robe of Arcane Heritage Tattoo",
        category = MagicItemCategory.WONDROUS, casterLevel = 9, auraSchool = "necromancy", price = 16_000.0,
        slot = "slotless", description = "Treat sorcerer level as 4 higher for bloodline powers and their effects.",
        sorcererBloodlineEffectiveLevelBonus = 4,
    )
    val cyclopsHelmTattoo = MagicItemDef(
        id = "codex_cyclops_helm_tattoo", name = "Cyclops Helm Tattoo",
        category = MagicItemCategory.WONDROUS, casterLevel = 1, auraSchool = "divination", price = 5_600.0,
        slot = "slotless", description = "Once per day as an immediate action, choose the result of the next attack roll, save, skill check, or ability check instead of rolling.",
        trackedResources = listOf(MagicItemResourceDef("flash_of_insight", "Cyclops Tattoo Flash of Insight", 1)),
    )
    val captainsHat = MagicItemDef(
        id = "codex_captains_hat", name = "The Captain's Hat",
        category = MagicItemCategory.ARTIFACT_MAJOR, casterLevel = 20, auraSchool = "varied", slot = "head",
        description = "Grants +15 competence and +10 luck on Profession (Sailor). Fleet Communications sends a 25-word message as a free action 5/day; ship and fleet bonuses remain encounter context.",
        modifiers = listOf(
            skill("profession_sailor", 15, BonusType.COMPETENCE),
            skill("profession_sailor", 10, BonusType.LUCK),
        ),
        trackedResources = listOf(MagicItemResourceDef("fleet_communications", "Fleet Communications", 5)),
    )

    val all = listOf(
        beltPhysicalPerfection8, bookOfRituals, catsPaw, eyebrowPiercing, glovesSenseVitals,
        hermesBoots, hermesEarrings, codexLuckstone, ringSuzerain, ritualKnife,
        robeHeritageTattoo, cyclopsHelmTattoo, captainsHat,
    )
}

fun withGodlingCampaignRules(base: RulesDatabase): RulesDatabase = base.copy(
    skills = base.skills + GodlingCampaignSkills.all.associateBy { it.id },
    feats = base.feats + GodlingCampaignFeats.all.associateBy { it.id },
    classFeatures = base.classFeatures + GodlingCampaignFeatures.all.associateBy { it.id },
    magicItems = base.magicItems + GodlingCampaignItems.all.associateBy { it.id },
    effects = base.effects + GodlingCampaignEffects.all.associateBy { it.id },
    ruleSetIds = base.ruleSetIds + "grimlore-godling",
)

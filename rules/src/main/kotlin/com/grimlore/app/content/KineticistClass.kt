package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.BabProgression
import com.grimlore.app.model.ClassDef
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SelectionGrant
import com.grimlore.app.model.WeaponProficiency

/**
 * Kineticist (Occult Adventures) mechanical package.
 * Sources: d20pfsrd OA kineticist; PCGen oa_classes / oa_abilities_class.
 * Does not replace spellcasting (kineticist is not a spellcaster).
 */
object KineticistClass {
    val classDef = ClassDef(
        id = "kineticist",
        name = "Kineticist",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.GOOD,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "acrobatics", "craft", "heal", "intimidate", "perception",
            "profession", "stealth", "use_magic_device",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT),
        classFeaturesByLevel = mapOf(
            1 to listOf(
                "kineticist_burn", "kineticist_elemental_focus", "kineticist_gather_power",
                "kineticist_infusion", "kineticist_kinetic_blast", "kineticist_wild_talents",
            ),
            2 to listOf("kineticist_elemental_defense", "kineticist_utility_wild_talent"),
            3 to listOf("kineticist_elemental_overflow", "kineticist_infusion"),
            4 to listOf("kineticist_utility_wild_talent"),
            5 to listOf("kineticist_infusion", "kineticist_infusion_specialization", "kineticist_metakinesis"),
            6 to listOf("kineticist_elemental_overflow", "kineticist_internal_buffer", "kineticist_utility_wild_talent"),
            7 to listOf("kineticist_expanded_element"),
            8 to listOf("kineticist_infusion_specialization", "kineticist_utility_wild_talent"),
            9 to listOf("kineticist_elemental_overflow", "kineticist_infusion", "kineticist_metakinesis"),
            10 to listOf("kineticist_utility_wild_talent"),
            11 to listOf("kineticist_infusion", "kineticist_infusion_specialization", "kineticist_internal_buffer", "kineticist_supercharge"),
            12 to listOf("kineticist_elemental_overflow", "kineticist_utility_wild_talent"),
            13 to listOf("kineticist_infusion", "kineticist_metakinesis"),
            14 to listOf("kineticist_infusion_specialization", "kineticist_utility_wild_talent"),
            15 to listOf("kineticist_expanded_element", "kineticist_elemental_overflow"),
            16 to listOf("kineticist_composite_specialization", "kineticist_internal_buffer", "kineticist_utility_wild_talent"),
            17 to listOf("kineticist_infusion", "kineticist_infusion_specialization", "kineticist_metakinesis"),
            18 to listOf("kineticist_elemental_overflow", "kineticist_utility_wild_talent"),
            19 to listOf("kineticist_infusion", "kineticist_metakinetic_master"),
            20 to listOf("kineticist_infusion_specialization", "kineticist_omnikinesis", "kineticist_utility_wild_talent"),
        ),
        selectionGrantsByLevel = mapOf(
            1 to listOf(
                SelectionGrant(
                    KineticistElements.ELEMENT_SELECTION,
                    setOf(KineticistElements.ELEMENT_POOL),
                    "Elemental Focus",
                    sourceFeatureId = "kineticist_elemental_focus",
                ),
                SelectionGrant(
                    KineticistElements.INFUSION_SELECTION,
                    setOf(KineticistElements.INFUSION_POOL),
                    "Infusion",
                    sourceFeatureId = "kineticist_infusion",
                ),
            ),
            2 to listOf(
                SelectionGrant(
                    KineticistElements.UTILITY_SELECTION,
                    setOf(KineticistElements.UTILITY_POOL),
                    "Utility Wild Talent",
                    sourceFeatureId = "kineticist_utility_wild_talent",
                ),
            ),
            3 to listOf(
                SelectionGrant(
                    KineticistElements.INFUSION_SELECTION,
                    setOf(KineticistElements.INFUSION_POOL),
                    "Infusion",
                    sourceFeatureId = "kineticist_infusion",
                ),
            ),
            4 to listOf(
                SelectionGrant(
                    KineticistElements.UTILITY_SELECTION,
                    setOf(KineticistElements.UTILITY_POOL),
                    "Utility Wild Talent",
                    sourceFeatureId = "kineticist_utility_wild_talent",
                ),
            ),
            5 to listOf(
                SelectionGrant(
                    KineticistElements.INFUSION_SELECTION,
                    setOf(KineticistElements.INFUSION_POOL),
                    "Infusion",
                    sourceFeatureId = "kineticist_infusion",
                ),
            ),
            6 to listOf(
                SelectionGrant(
                    KineticistElements.UTILITY_SELECTION,
                    setOf(KineticistElements.UTILITY_POOL),
                    "Utility Wild Talent",
                    sourceFeatureId = "kineticist_utility_wild_talent",
                ),
                SelectionGrant(
                    KineticistElements.OVERFLOW_FIRST_SELECTION,
                    setOf(KineticistElements.OVERFLOW_ABILITY_POOL),
                    "Elemental Overflow primary ability",
                    sourceFeatureId = "kineticist_elemental_overflow",
                ),
                SelectionGrant(
                    KineticistElements.OVERFLOW_SECOND_SELECTION,
                    setOf(KineticistElements.OVERFLOW_ABILITY_POOL),
                    "Elemental Overflow secondary ability",
                    sourceFeatureId = "kineticist_elemental_overflow",
                ),
            ),
            7 to listOf(
                SelectionGrant(
                    KineticistElements.EXPANDED_ELEMENT_SELECTION,
                    setOf(KineticistElements.EXPANDED_ELEMENT_POOL),
                    "Expanded Element",
                    sourceFeatureId = "kineticist_expanded_element",
                ),
            ),
            8 to listOf(
                SelectionGrant(
                    KineticistElements.UTILITY_SELECTION,
                    setOf(KineticistElements.UTILITY_POOL),
                    "Utility Wild Talent",
                    sourceFeatureId = "kineticist_utility_wild_talent",
                ),
            ),
            9 to listOf(
                SelectionGrant(
                    KineticistElements.INFUSION_SELECTION,
                    setOf(KineticistElements.INFUSION_POOL),
                    "Infusion",
                    sourceFeatureId = "kineticist_infusion",
                ),
            ),
            10 to listOf(
                SelectionGrant(
                    KineticistElements.UTILITY_SELECTION,
                    setOf(KineticistElements.UTILITY_POOL),
                    "Utility Wild Talent",
                    sourceFeatureId = "kineticist_utility_wild_talent",
                ),
            ),
            11 to listOf(
                SelectionGrant(
                    KineticistElements.INFUSION_SELECTION,
                    setOf(KineticistElements.INFUSION_POOL),
                    "Infusion",
                    sourceFeatureId = "kineticist_infusion",
                ),
            ),
            12 to listOf(
                SelectionGrant(
                    KineticistElements.UTILITY_SELECTION,
                    setOf(KineticistElements.UTILITY_POOL),
                    "Utility Wild Talent",
                    sourceFeatureId = "kineticist_utility_wild_talent",
                ),
            ),
            13 to listOf(
                SelectionGrant(
                    KineticistElements.INFUSION_SELECTION,
                    setOf(KineticistElements.INFUSION_POOL),
                    "Infusion",
                    sourceFeatureId = "kineticist_infusion",
                ),
            ),
            14 to listOf(
                SelectionGrant(
                    KineticistElements.UTILITY_SELECTION,
                    setOf(KineticistElements.UTILITY_POOL),
                    "Utility Wild Talent",
                    sourceFeatureId = "kineticist_utility_wild_talent",
                ),
            ),
            15 to listOf(
                SelectionGrant(
                    KineticistElements.EXPANDED_ELEMENT_SELECTION,
                    setOf(KineticistElements.EXPANDED_ELEMENT_POOL),
                    "Expanded Element",
                    sourceFeatureId = "kineticist_expanded_element",
                ),
            ),
            16 to listOf(
                SelectionGrant(
                    KineticistElements.UTILITY_SELECTION,
                    setOf(KineticistElements.UTILITY_POOL),
                    "Utility Wild Talent",
                    sourceFeatureId = "kineticist_utility_wild_talent",
                ),
            ),
            17 to listOf(
                SelectionGrant(
                    KineticistElements.INFUSION_SELECTION,
                    setOf(KineticistElements.INFUSION_POOL),
                    "Infusion",
                    sourceFeatureId = "kineticist_infusion",
                ),
            ),
            18 to listOf(
                SelectionGrant(
                    KineticistElements.UTILITY_SELECTION,
                    setOf(KineticistElements.UTILITY_POOL),
                    "Utility Wild Talent",
                    sourceFeatureId = "kineticist_utility_wild_talent",
                ),
            ),
            19 to listOf(
                SelectionGrant(
                    KineticistElements.INFUSION_SELECTION,
                    setOf(KineticistElements.INFUSION_POOL),
                    "Infusion",
                    sourceFeatureId = "kineticist_infusion",
                ),
            ),
            20 to listOf(
                SelectionGrant(
                    KineticistElements.UTILITY_SELECTION,
                    setOf(KineticistElements.UTILITY_POOL),
                    "Utility Wild Talent",
                    sourceFeatureId = "kineticist_utility_wild_talent",
                ),
            ),
        ),
    )

    val features: List<ClassFeatureDef> = listOf(
        ClassFeatureDef("kineticist_burn", "Burn (Ex)", "Accept nonlethal burn to empower wild talents. Max burn = 3 + Con mod; each point deals 1 nonlethal per kineticist level. Burn cannot be healed until rested. Tracked as kineticist_burn."),
        ClassFeatureDef("kineticist_elemental_focus", "Elemental Focus (Su)", "Choose a primary element (aether, air, earth, fire, water). Grants simple blast and elemental defense. Selection: kineticist_elemental_focus_choice."),
        ClassFeatureDef("kineticist_gather_power", "Gather Power (Su)", "Concentrate to reduce burn cost of the next blast wild talent (move −1, full-round −2, both −3; not below 0)."),
        ClassFeatureDef("kineticist_kinetic_blast", "Kinetic Blast (Sp)", "Simple blast at will as standard action. Damage dice scale with level (1d6 + 1d6/2 levels after 1st). Apply infusions."),
        ClassFeatureDef("kineticist_infusion", "Infusion", "Learn an infusion wild talent modifying blasts. Selection pool: kineticist_infusion."),
        ClassFeatureDef("kineticist_wild_talents", "Wild Talents", "Supernatural/psionic-like elemental talents. Blast and utility talents use Con for DCs (10 + ½ level + Con)."),
        ClassFeatureDef("kineticist_elemental_defense", "Elemental Defense", "Gain the defense wild talent of your primary element."),
        ClassFeatureDef("kineticist_utility_wild_talent", "Utility Wild Talent", "Learn a utility wild talent. Selection: kineticist_utility_wild_talent_choice."),
        ClassFeatureDef("kineticist_elemental_overflow", "Elemental Overflow (Ex)", "While you have burn, gain size-scaled physical bonuses and blast damage. At 3/6/11/16 thresholds overflow improves."),
        ClassFeatureDef("kineticist_infusion_specialization", "Infusion Specialization (Ex)", "Reduce burn cost of infusions by 1 (further reductions at higher ranks)."),
        ClassFeatureDef("kineticist_metakinesis", "Metakinesis (Su)", "Spend burn to empower/maximize/quicken/etc. blasts as you gain levels."),
        ClassFeatureDef("kineticist_internal_buffer", "Internal Buffer (Su)", "Store burn points you can spend later without accepting more nonlethal (capacity scales)."),
        ClassFeatureDef("kineticist_expanded_element", "Expanded Element", "Gain a second (then third) element or improve primary. Selection at 7th and 15th."),
        ClassFeatureDef("kineticist_supercharge", "Supercharge (Su)", "Gather power reductions improve by 1."),
        ClassFeatureDef("kineticist_composite_specialization", "Composite Specialization (Su)", "Reduce burn of composite blasts."),
        ClassFeatureDef("kineticist_metakinetic_master", "Metakinetic Master (Su)", "Reduce metakinesis burn costs."),
        ClassFeatureDef("kineticist_omnikinesis", "Omnikinesis (Su)", "Capstone: access all elements/talents with burn; reshape talents."),
    ) + KineticistElements.defenseFeatures

    val selectableOptions = KineticistElements.allSelectableOptions
}

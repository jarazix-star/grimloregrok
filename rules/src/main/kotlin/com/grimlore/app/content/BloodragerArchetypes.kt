package com.grimlore.app.content

import com.grimlore.app.model.ArchetypeDef
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Additional Paizo bloodrager archetypes missing from the ACG scrape, plus ClassFeatureDef
 * text for major archetype features so they are not name-only stubs.
 * Sources under https://www.d20pfsrd.com/classes/hybrid-classes/bloodrager/archetypes/paizo-bloodrager-archetypes/
 */
object BloodragerArchetypes {
    /** Primalist: trade bloodline powers for rage powers. */
    val primalist = ArchetypeDef(
        id = "bloodrager_primalist",
        classId = "bloodrager",
        name = "Primalist",
        description = "While bloodrage grants power, some bloodragers also learn to shape that fury into the " +
            "rage powers of barbarians. A primalist can trade bloodline powers for rage powers.",
        removesFeaturesEverywhere = emptySet(),
        addsFeaturesByLevel = mapOf(
            4 to listOf("bloodrager_primalist_primal_choices"),
            8 to listOf("bloodrager_primalist_primal_choices"),
            12 to listOf("bloodrager_primalist_primal_choices"),
            16 to listOf("bloodrager_primalist_primal_choices"),
            20 to listOf("bloodrager_primalist_primal_choices"),
        ),
    )

    /** Crossblooded Rager: two bloodlines, weaker Will, fewer powers. */
    val crossbloodedRager = ArchetypeDef(
        id = "bloodrager_crossblooded_rager",
        classId = "bloodrager",
        name = "Crossblooded Rager",
        description = "A crossblooded rager has the benefits of two different bloodlines, though both are diluted. " +
            "He selects two bloodlines; he gains the 1st-level power of both but gains later powers later than " +
            "normal and takes a −2 penalty on Will saves.",
        removesFeaturesEverywhere = setOf("bloodrager_bloodline"),
        addsFeaturesByLevel = mapOf(
            1 to listOf(
                "bloodrager_crossblooded_rager_dual_bloodline",
                "bloodrager_crossblooded_rager_will_penalty",
            ),
        ),
    )

    val additionalArchetypes: List<ArchetypeDef> = listOf(primalist, crossbloodedRager)

    val features: List<ClassFeatureDef> = listOf(
        ClassFeatureDef(
            id = "bloodrager_primalist_primal_choices",
            name = "Primal Choices",
            description = "At 4th level and every 4 levels thereafter, when you would gain a bloodline power, you " +
                "may instead select two barbarian rage powers for which you qualify, treating bloodrager level as " +
                "barbarian level. You may still choose the bloodline power instead. Rage powers function only " +
                "while bloodraging. Selection key: bloodrager_primalist_rage_power (count 2).",
        ),
        ClassFeatureDef(
            id = "bloodrager_crossblooded_rager_dual_bloodline",
            name = "Dual Bloodline",
            description = "Select two bloodlines. Gain both 1st-level bloodline powers. At 4th, 8th, 12th, 16th, " +
                "and 20th, choose one of the two bloodlines' powers of that level (not both). Bonus spells and " +
                "feats may be chosen from either bloodline's lists. Second bloodline selection: " +
                "bloodrager_crossblooded_second_bloodline.",
        ),
        ClassFeatureDef(
            id = "bloodrager_crossblooded_rager_will_penalty",
            name = "Crossblooded Will Penalty",
            description = "−2 penalty on Will saving throws at all times. While bloodraging, no base +2 morale " +
                "Will; greater bloodrage grants +1, mighty +2.",
            modifiers = listOf(StatModifier(StatTarget.SAVE_WILL, -2)),
        ),
        // --- Paizo archetype feature text (mechanical hooks via BloodragerArchetypeEngine) ---
        ClassFeatureDef(
            id = "bloodrager_steelblood_weapon_and_armor_proficiency",
            name = "Steelblood Proficiencies",
            description = "Proficient with heavy armor. Can cast bloodrager spells in heavy armor without ASF.",
        ),
        ClassFeatureDef(
            id = "bloodrager_steelblood_indomitable_stance",
            name = "Indomitable Stance (Ex)",
            description = "+1 on combat maneuver checks; +1 CMD vs overrun; +1 Reflex vs trample; +1 AC vs charges; " +
                "+1 attack and damage vs charging creatures. Replaces fast movement.",
            modifiers = listOf(
                StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, 1),
            ),
        ),
        ClassFeatureDef(
            id = "bloodrager_steelblood_armored_swiftness",
            name = "Armored Swiftness (Ex)",
            description = "In medium or heavy armor, move 5 feet faster than normal for that armor (max unencumbered " +
                "speed). Replaces uncanny dodge.",
        ),
        ClassFeatureDef(
            id = "bloodrager_steelblood_armor_training",
            name = "Armor Training (Ex)",
            description = "As fighter armor training (max Dex +1, ACP −1 at 5th; +1 every 4 levels to max +4). " +
                "Replaces improved uncanny dodge.",
        ),
        ClassFeatureDef(
            id = "bloodrager_steelblood_blood_deflection",
            name = "Blood Deflection (Su)",
            description = "Immediate action: sacrifice a bloodrager spell slot for deflection AC equal to the slot " +
                "level until the start of your next turn (may convert a hit into a miss). Replaces damage reduction. " +
                "Pool: bloodrager_blood_deflection.",
        ),
        ClassFeatureDef(
            id = "bloodrager_spelleater_blood_of_life",
            name = "Blood of Life (Su)",
            description = "While bloodraging, fast healing 1 (increases by 1 at 7th and every 3 levels thereafter, " +
                "max FH 6 at 19th). Replaces uncanny dodge and damage reduction. Pool: bloodrager_blood_of_life.",
        ),
        ClassFeatureDef(
            id = "bloodrager_spelleater_spell_eating",
            name = "Spell Eating (Su)",
            description = "Swift action: consume one unused bloodrager spell slot to heal 1d8 per slot level. " +
                "Replaces improved uncanny dodge. Pool: bloodrager_spell_eating.",
        ),
        ClassFeatureDef(
            id = "bloodrager_untouchable_rager_raging_resistance",
            name = "Raging Resistance (Ex)",
            description = "While bloodraging, SR = 8 + bloodrager level (cannot lower). +1 at 7th/10th/13th/16th. " +
                "Replaces spells, blood casting, eschew materials, and bloodline spells. " +
                "Pool: bloodrager_raging_resistance.",
        ),
        ClassFeatureDef(
            id = "bloodrager_untouchable_rager_resistance_control",
            name = "Resistance Control (Ex)",
            description = "At 14th level, SR from raging resistance applies even while not bloodraging; you may " +
                "turn it off when not bloodraging.",
        ),
        ClassFeatureDef(
            id = "bloodrager_urban_bloodrager_controlled_bloodrage",
            name = "Controlled Bloodrage",
            description = "Instead of normal bloodrage bonuses: apply +4 morale (greater +6, mighty +8) to " +
                "Strength, Dexterity, and/or Constitution in steps of 2. No Will bonus, no AC penalty; may use " +
                "Cha/Dex/Int skills while raging. Default sheet allocation: full bonus to Strength. Optional " +
                "selection bloodrager_urban_controlled_allocation (str/dex/con counts).",
        ),
        ClassFeatureDef(
            id = "bloodrager_urban_bloodrager_weapon_and_armor_proficiency",
            name = "Urban Armor Proficiency",
            description = "Not proficient with shields. Alters bloodrager weapon and armor proficiencies.",
        ),
        ClassFeatureDef(
            id = "bloodrager_urban_bloodrager_restrained_magic",
            name = "Restrained Magic (Su)",
            description = "When casting a bloodrager spell, grant +2 on the save to any creatures you are aware " +
                "of that are targeted or in the area; a success fully negates the effect for them. Replaces " +
                "blood sanctuary.",
        ),
        ClassFeatureDef(
            id = "bloodrager_urban_bloodrager_adopted_magic",
            name = "Adopted Magic",
            description = "At 7th, and every 3 levels thereafter (10th, 13th, 16th, 19th), add one bard or magus " +
                "spell of a level you can cast to your bloodrager list and spells known. Replaces damage reduction.",
        ),
        ClassFeatureDef(
            id = "bloodrager_blood_conduit_contact_specialist",
            name = "Contact Specialist (Ex)",
            description = "Gain Improved Unarmed Strike; unarmed damage progresses as a monk of your bloodrager " +
                "level.",
        ),
        ClassFeatureDef(
            id = "bloodrager_blood_conduit_spell_conduit",
            name = "Spell Conduit (Su)",
            description = "Deliver bloodrager touch spells through unarmed strikes on a successful hit.",
        ),
        ClassFeatureDef(
            id = "bloodrager_blood_conduit_reflexive_conduit",
            name = "Reflexive Conduit (Su)",
            description = "At 14th level, deliver touch spells as an attack of opportunity when appropriate.",
        ),
        ClassFeatureDef(
            id = "bloodrager_bloodrider_fast_rider",
            name = "Fast Rider (Ex)",
            description = "Your mount's speed increases by 10 feet. Share bloodrage bonuses with your mount " +
                "while mounted and bloodraging.",
        ),
        ClassFeatureDef(
            id = "bloodrager_bloodrider_feral_mount",
            name = "Feral Mount (Ex)",
            description = "Gain a mount as a druid animal companion using bloodrager level as effective druid level.",
        ),
        ClassFeatureDef(
            id = "bloodrager_bloodrider_blood_bond",
            name = "Blood Bond (Su)",
            description = "At 9th level, deepen the bond with your feral mount (share more bloodline benefits " +
                "while mounted).",
        ),
        ClassFeatureDef(
            id = "bloodrager_greenrager_unfettered_fury",
            name = "Unfettered Fury (Ex)",
            description = "While bloodraging, ignore difficult terrain.",
        ),
        ClassFeatureDef(
            id = "bloodrager_greenrager_summoning_rager",
            name = "Summoning Rager (Sp)",
            description = "While bloodraging, cast summon nature's ally as a bloodrager spell of appropriate " +
                "level. Pool: bloodrager_summoning_rager.",
        ),
        ClassFeatureDef(
            id = "bloodrager_greenrager_furious_summoning",
            name = "Furious Summoning (Su)",
            description = "At 9th level, creatures you summon while bloodraging gain the benefits of your " +
                "bloodrage bonuses.",
        ),
        ClassFeatureDef(
            id = "bloodrager_metamagic_rager_meta_rage",
            name = "Meta-Rage (Su)",
            description = "Apply a metamagic feat you know to a bloodrager spell by spending bloodrage rounds " +
                "equal to the level increase instead of raising the slot. Pool: bloodrager_meta_rage.",
        ),
        ClassFeatureDef(
            id = "bloodrager_rageshaper_bestial_aspect",
            name = "Bestial Aspect (Su)",
            description = "When a polymorph effect grants you a natural attack, increase that attack's damage " +
                "by one die step (choose one kind if multiple). At 9th, new movement modes from polymorph gain " +
                "+10 ft enhancement. Also applies to natural attacks/movement from bloodrage powers. Replaces " +
                "blood sanctuary.",
        ),
        ClassFeatureDef(
            id = "bloodrager_rageshaper_furious_transformation",
            name = "Furious Transformation (Su)",
            description = "While bloodraging, may Extend polymorph-subschool transmutation spells from the " +
                "bloodrager list (concentration as if casting defensively, or free for linked bloodline spells). " +
                "Replaces improved uncanny dodge.",
        ),
        ClassFeatureDef(
            id = "bloodrager_ancestral_harbinger_spirit_guardian",
            name = "Spirit Guardian (Su)",
            description = "Summon an ancestral spirit that fights as a spiritual ally while bloodraging. " +
                "Pool: bloodrager_spirit_guardian.",
        ),
        ClassFeatureDef(
            id = "bloodrager_ancestral_harbinger_spirit_servants",
            name = "Spirit Servants (Su)",
            description = "At 5th level, call additional ancestral spirits as lesser servants.",
        ),
        ClassFeatureDef(
            id = "bloodrager_hag_riven_arcane_influence",
            name = "Arcane Influence",
            description = "Hag-blooded influence alters your bloodline casting and defenses (see archetype).",
        ),
        ClassFeatureDef(
            id = "bloodrager_hag_riven_claws_of_the_hag",
            name = "Claws of the Hag (Su)",
            description = "Gain two primary claw natural attacks (1d6 Medium; scale with level).",
        ),
        ClassFeatureDef(
            id = "bloodrager_hag_riven_sorcerous_claws",
            name = "Sorcerous Claws (Su)",
            description = "At 5th level, enhance claws with temporary spell effects while bloodraging.",
        ),
        ClassFeatureDef(
            id = "bloodrager_hag_riven_scarred_hide",
            name = "Scarred Hide (Ex)",
            description = "At 7th level, gain natural armor that scales with level. Replaces DR progression.",
        ),
        ClassFeatureDef(
            id = "bloodrager_hag_riven_hexing_claws",
            name = "Hexing Claws (Su)",
            description = "At 10th level, claw strikes can deliver hex-like curses while bloodraging.",
        ),
        ClassFeatureDef(
            id = "bloodrager_bloody_knuckled_rowdy_bloody_knuckles",
            name = "Bloody Knuckles (Ex)",
            description = "While bloodraging, unarmed/fist strikes deal improved damage and are treated as " +
                "weapons for bloodrager abilities.",
        ),
        ClassFeatureDef(
            id = "bloodrager_bloody_knuckled_rowdy_pugilist",
            name = "Pugilist (Ex)",
            description = "Gain Improved Unarmed Strike.",
        ),
        ClassFeatureDef(
            id = "bloodrager_bloody_knuckled_rowdy_reduced_spells_known",
            name = "Reduced Spells Known",
            description = "Know fewer bloodrager spells in exchange for hand-to-hand focus.",
        ),
        ClassFeatureDef(
            id = "bloodrager_bloody_knuckled_rowdy_combat_style_student",
            name = "Combat Style Student",
            description = "At 2nd level, begin a brawler/monk-style combat style progression.",
        ),
        ClassFeatureDef(
            id = "bloodrager_bloody_knuckled_rowdy_hand_to_hand_training",
            name = "Hand-to-Hand Training (Ex)",
            description = "At 3rd level, improved accuracy and damage with unarmed and close weapons.",
        ),
        ClassFeatureDef(
            id = "bloodrager_id_rager_atavistic_avatar",
            name = "Atavistic Avatar (Su)",
            description = "Emotion-powered bloodrage; improved defenses against mind-affecting effects while raging.",
        ),
        ClassFeatureDef(
            id = "bloodrager_id_rager_atavistic_caster",
            name = "Atavistic Caster (Su)",
            description = "At 4th level, cast bloodrager spells using emotional/atavistic focus (see archetype).",
        ),
        ClassFeatureDef(
            id = "bloodrager_id_rager_bonus_feats",
            name = "Id Rager Bonus Feats",
            description = "At 6th level and on, select bonus feats from an expanded emotion/combat list.",
        ),
    )
}

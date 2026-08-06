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
import com.grimlore.app.model.SelectionGrant
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.WeaponProficiency

/**
 * Bloodrager (ACG) full mechanical package: class table refinements, feature defs, bloodrage effect,
 * bloodline selection grants, and spell list attachment.
 * Source: https://www.d20pfsrd.com/classes/hybrid-classes/bloodrager/
 */
object BloodragerClass {
    const val BLOODRAGE_EFFECT_ID = "bloodrage"

    /** Verified ACG spontaneous 4-level progression (starts at 4th). */
    private val spellsPerDay: Map<Int, Map<Int, Int>> = mapOf(
        4 to mapOf(1 to 1),
        5 to mapOf(1 to 1),
        6 to mapOf(1 to 1),
        7 to mapOf(1 to 1, 2 to 1),
        8 to mapOf(1 to 1, 2 to 1),
        9 to mapOf(1 to 2, 2 to 1),
        10 to mapOf(1 to 2, 2 to 1, 3 to 1),
        11 to mapOf(1 to 2, 2 to 1, 3 to 1),
        12 to mapOf(1 to 2, 2 to 2, 3 to 1),
        13 to mapOf(1 to 3, 2 to 2, 3 to 1, 4 to 1),
        14 to mapOf(1 to 3, 2 to 2, 3 to 1, 4 to 1),
        15 to mapOf(1 to 3, 2 to 2, 3 to 2, 4 to 1),
        16 to mapOf(1 to 3, 2 to 3, 3 to 2, 4 to 1),
        17 to mapOf(1 to 4, 2 to 3, 3 to 2, 4 to 1),
        18 to mapOf(1 to 4, 2 to 3, 3 to 2, 4 to 2),
        19 to mapOf(1 to 4, 2 to 3, 3 to 3, 4 to 2),
        // ACG / PCGen: 4th-level slots at 20th are 2 (not 3)
        20 to mapOf(1 to 4, 2 to 4, 3 to 3, 4 to 2),
    )

    /** Verified ACG spells known; bloodline bonus spells are tracked separately. */
    private val spellsKnown: Map<Int, Map<Int, Int>> = mapOf(
        4 to mapOf(1 to 2), 5 to mapOf(1 to 3), 6 to mapOf(1 to 4),
        7 to mapOf(1 to 4, 2 to 2), 8 to mapOf(1 to 4, 2 to 3),
        9 to mapOf(1 to 5, 2 to 4), 10 to mapOf(1 to 5, 2 to 4, 3 to 2),
        11 to mapOf(1 to 5, 2 to 4, 3 to 3), 12 to mapOf(1 to 6, 2 to 5, 3 to 4),
        13 to mapOf(1 to 6, 2 to 5, 3 to 4, 4 to 2),
        14 to mapOf(1 to 6, 2 to 5, 3 to 4, 4 to 3),
        15 to mapOf(1 to 6, 2 to 6, 3 to 5, 4 to 4),
        16 to mapOf(1 to 6, 2 to 6, 3 to 5, 4 to 4),
        17 to mapOf(1 to 6, 2 to 6, 3 to 5, 4 to 4),
        18 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 5),
        19 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 5),
        20 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 5),
    )

    /**
     * Full ClassDef replacing the thin ACGHybridClasses scrape entry when merged.
     * Feature ids keep archetype compatibility with existing removesFeaturesEverywhere sets.
     */
    val classDef = ClassDef(
        id = "bloodrager",
        name = "Bloodrager",
        hitDie = 10,
        babProgression = BabProgression.FULL,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.GOOD,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.POOR,
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "acrobatics", "climb", "craft", "handle_animal", "intimidate", "knowledge_arcana",
            "perception", "ride", "spellcraft", "survival", "swim",
        ),
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        armorProficiencyCategories = setOf(
            ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.SHIELD,
        ),
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.CHA,
        casterTradition = CasterTradition.ARCANE,
        spellList = BloodragerSpellList.spellIds,
        spellsPerDayTable = spellsPerDay,
        spellsKnownTable = spellsKnown,
        classFeaturesByLevel = mapOf(
            1 to listOf(
                "bloodrager_bloodline",
                "bloodrager_bloodline_power",
                "bloodrager_bloodrage",
                "bloodrager_fast_movement",
            ),
            2 to listOf("bloodrager_uncanny_dodge"),
            3 to listOf("bloodrager_blood_sanctuary"),
            4 to listOf(
                "bloodrager_blood_casting",
                "bloodrager_bloodline_power",
                "bloodrager_eschew_materials",
                "bloodrager_spellcasting",
            ),
            5 to listOf("bloodrager_improved_uncanny_dodge"),
            6 to listOf("bloodrager_bloodline_bonus_feat"),
            7 to listOf("bloodrager_bloodline_spell", "bloodrager_damage_reduction_1"),
            8 to listOf("bloodrager_bloodline_power"),
            9 to listOf("bloodrager_bloodline_bonus_feat"),
            10 to listOf("bloodrager_bloodline_spell", "bloodrager_damage_reduction_2"),
            11 to listOf("bloodrager_greater_bloodrage"),
            12 to listOf("bloodrager_bloodline_bonus_feat", "bloodrager_bloodline_power"),
            13 to listOf("bloodrager_bloodline_spell", "bloodrager_damage_reduction_3"),
            14 to listOf("bloodrager_indomitable_will"),
            15 to listOf("bloodrager_bloodline_bonus_feat"),
            16 to listOf(
                "bloodrager_bloodline_spell",
                "bloodrager_bloodline_power",
                "bloodrager_damage_reduction_4",
            ),
            17 to listOf("bloodrager_tireless_bloodrage"),
            18 to listOf("bloodrager_bloodline_bonus_feat"),
            19 to listOf("bloodrager_damage_reduction_5"),
            20 to listOf(
                "bloodrager_bloodline_power",
                "bloodrager_mighty_bloodrage",
                // Alternate capstone option (PPC: Champions of Legend) — optional; does not replace
                // mighty unless chosen via selection (see EMPOWERED_BLOODRAGE_SELECTION).
                "bloodrager_empowered_bloodrage",
            ),
        ),
        selectionGrantsByLevel = mapOf(
            1 to listOf(
                SelectionGrant(
                    BloodragerBloodlines.BLOODLINE_SELECTION,
                    setOf(BloodragerBloodlines.BLOODLINE_POOL),
                    "Bloodline",
                    sourceFeatureId = "bloodrager_bloodline",
                ),
                SelectionGrant(
                    BloodragerBloodlines.DRAGON_TYPE_SELECTION,
                    setOf(BloodragerBloodlines.DRAGON_TYPE_POOL),
                    "Dragon Type (Draconic)",
                    sourceFeatureId = "bloodrager_bloodline",
                ),
                SelectionGrant(
                    BloodragerBloodlines.ELEMENTAL_TYPE_SELECTION,
                    setOf(BloodragerBloodlines.ELEMENTAL_TYPE_POOL),
                    "Elemental Type (Elemental)",
                    sourceFeatureId = "bloodrager_bloodline",
                ),
                // Crossblooded: second bloodline (required only when archetype present — see BuildValidation)
                SelectionGrant(
                    com.grimlore.app.engine.BloodragerArchetypeEngine.CROSSBLOODED_SECOND_BLOODLINE,
                    setOf(BloodragerBloodlines.BLOODLINE_POOL),
                    "Second Bloodline (Crossblooded)",
                    sourceFeatureId = "bloodrager_crossblooded_rager_dual_bloodline",
                ),
            ),
            // Primalist: two rage powers at each bloodline-power milestone (optional unless primalist)
            4 to listOf(
                SelectionGrant(
                    com.grimlore.app.engine.BloodragerArchetypeEngine.PRIMALIST_RAGE_POWER_SELECTION,
                    setOf(CORE_RAGE_POWER_POOL),
                    "Primalist Rage Powers",
                    count = 2,
                    sourceFeatureId = "bloodrager_primalist_primal_choices",
                ),
            ),
            8 to listOf(
                SelectionGrant(
                    com.grimlore.app.engine.BloodragerArchetypeEngine.PRIMALIST_RAGE_POWER_SELECTION,
                    setOf(CORE_RAGE_POWER_POOL),
                    "Primalist Rage Powers",
                    count = 2,
                    sourceFeatureId = "bloodrager_primalist_primal_choices",
                ),
            ),
            12 to listOf(
                SelectionGrant(
                    com.grimlore.app.engine.BloodragerArchetypeEngine.PRIMALIST_RAGE_POWER_SELECTION,
                    setOf(CORE_RAGE_POWER_POOL),
                    "Primalist Rage Powers",
                    count = 2,
                    sourceFeatureId = "bloodrager_primalist_primal_choices",
                ),
            ),
            16 to listOf(
                SelectionGrant(
                    com.grimlore.app.engine.BloodragerArchetypeEngine.PRIMALIST_RAGE_POWER_SELECTION,
                    setOf(CORE_RAGE_POWER_POOL),
                    "Primalist Rage Powers",
                    count = 2,
                    sourceFeatureId = "bloodrager_primalist_primal_choices",
                ),
            ),
            20 to listOf(
                SelectionGrant(
                    com.grimlore.app.engine.BloodragerArchetypeEngine.PRIMALIST_RAGE_POWER_SELECTION,
                    setOf(CORE_RAGE_POWER_POOL),
                    "Primalist Rage Powers",
                    count = 2,
                    sourceFeatureId = "bloodrager_primalist_primal_choices",
                ),
                // Optional alternate capstone: 0 or 1 pick of empowered bloodrage
                SelectionGrant(
                    EMPOWERED_BLOODRAGE_SELECTION,
                    setOf(EMPOWERED_BLOODRAGE_POOL),
                    "Alternate Capstone (Empowered Bloodrage)",
                    count = 1,
                    sourceFeatureId = "bloodrager_empowered_bloodrage",
                ),
            ),
        ),
    )

    const val EMPOWERED_BLOODRAGE_SELECTION = "bloodrager_empowered_bloodrage_choice"
    const val EMPOWERED_BLOODRAGE_POOL = "bloodrager_empowered_bloodrage_pool"
    const val EMPOWERED_BLOODRAGE_OPTION = "bloodrager_empowered_bloodrage_option"

    val features: List<ClassFeatureDef> = listOf(
        ClassFeatureDef(
            id = "bloodrager_bloodline",
            name = "Bloodline",
            description = "At 1st level, select a bloodrager bloodline. It grants powers at 1st, 4th, and every 4 " +
                "levels thereafter; bloodline bonus feats at 6th and every 3 levels thereafter; and bonus spells at " +
                "7th, 10th, 13th, and 16th. Powers apply while bloodraging unless noted. Selection pool: " +
                "bloodrager_bloodline.",
        ),
        ClassFeatureDef(
            id = "bloodrager_bloodline_power",
            name = "Bloodline Power",
            description = "Gain the bloodline power for your selected bloodline at this level. See the chosen " +
                "bloodline's power list (injected as bloodrager_<bloodline>_* feature ids).",
        ),
        ClassFeatureDef(
            id = "bloodrager_bloodline_bonus_feat",
            name = "Bloodline Feat",
            description = "At 6th, 9th, 12th, 15th, and 18th level, gain a bonus feat chosen from your bloodline's " +
                "bonus feat list (must meet prerequisites). Crossblooded ragers may pick from either bloodline's " +
                "list. Selection uses the BONUS feat slot on the level; allowed feat ids come from " +
                "BloodragerBloodlines.bonusFeatIdsFor(character).",
        ),
        // Legacy id alias for scrapes/archetypes that still reference the pre-rename name.
        ClassFeatureDef(
            id = "bloodrager_bloodline_feat",
            name = "Bloodline Feat",
            description = "Alias of bloodrager_bloodline_bonus_feat (bloodline bonus feat at 6/9/12/15/18).",
        ),
        ClassFeatureDef(
            id = "bloodrager_bloodline_spell",
            name = "Bloodline Spell",
            description = "At 7th, 10th, 13th, and 16th level, add the listed bloodline spell to your spells known " +
                "(in addition to spells known from the table). Granted via bloodline option grantedSpellsByLevel.",
        ),
        ClassFeatureDef(
            id = "bloodrager_bloodrage",
            name = "Bloodrage (Su)",
            description = "Rounds/day = 4 + Con modifier, +2 per level after 1st. Free action to enter/end. While " +
                "bloodraging: +4 morale Str and Con, +2 morale Will, −2 AC. Con bonus grants +2 HP/HD (not temp HP). " +
                "Cannot use Cha/Dex/Int skills except Acrobatics, Fly, Intimidate, Ride, or concentration abilities " +
                "(except bloodrager spells with Blood Casting). Fatigued for twice rounds spent when ending (unless " +
                "Tireless). Counts as barbarian rage for prerequisites. Tracked as bloodrager_bloodrage resource; " +
                "toggle effect bloodrage. Greater/Mighty scale Str/Con/Will in the engine.",
            grantedEffectIds = setOf(BLOODRAGE_EFFECT_ID),
        ),
        ClassFeatureDef(
            id = "bloodrager_fast_movement",
            name = "Fast Movement (Ex)",
            description = "+10 ft land speed in no/light/medium armor and not heavy load. Stacks with other " +
                "base-speed bonuses.",
            modifiers = listOf(StatModifier(StatTarget.SPEED, 10, bonusType = BonusType.ENHANCEMENT)),
        ),
        ClassFeatureDef(
            id = "bloodrager_uncanny_dodge",
            name = "Uncanny Dodge (Ex)",
            description = "Cannot be caught flat-footed; does not lose Dex to AC vs invisible attackers. Still " +
                "loses Dex if immobilized or feinted.",
        ),
        ClassFeatureDef(
            id = "bloodrager_blood_sanctuary",
            name = "Blood Sanctuary (Su)",
            description = "+2 bonus on saving throws against spells you or an ally cast. Engine applies +2 to all " +
                "saves as a conservative always-on approximation of allied/self casting (toggle contexts limited).",
            modifiers = listOf(
                StatModifier(StatTarget.SAVE_FORTITUDE, 2, bonusType = BonusType.UNTYPED, condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL),
                StatModifier(StatTarget.SAVE_REFLEX, 2, bonusType = BonusType.UNTYPED, condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL),
                StatModifier(StatTarget.SAVE_WILL, 2, bonusType = BonusType.UNTYPED, condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL),
            ),
        ),
        ClassFeatureDef(
            id = "bloodrager_blood_casting",
            name = "Blood Casting (Su)",
            description = "Cast bloodrager spells (only) while bloodraging, including defensively; may concentrate " +
                "on bloodrager spells while bloodraging.",
        ),
        ClassFeatureDef(
            id = "bloodrager_eschew_materials",
            name = "Eschew Materials",
            description = "Gain Eschew Materials as a bonus feat at 4th level.",
        ),
        ClassFeatureDef(
            id = "bloodrager_improved_uncanny_dodge",
            name = "Improved Uncanny Dodge (Ex)",
            description = "Cannot be flanked. Deny sneak attack from flanking unless attacker has ≥4 more levels " +
                "in a sneak-attack class than your bloodrager levels.",
        ),
        ClassFeatureDef(
            id = "bloodrager_damage_reduction",
            name = "Damage Reduction (Ex)",
            description = "Placeholder id retained for archetype removals. Ranked DR uses bloodrager_damage_reduction_N.",
        ),
        ClassFeatureDef(
            id = "bloodrager_greater_bloodrage",
            name = "Greater Bloodrage (Su)",
            description = "Bloodrage bonuses become +6 Str/Con and +3 Will. When entering bloodrage, may apply a " +
                "bloodrager spell of 2nd level or lower (touch or personal) to yourself for the rage duration, " +
                "consuming a slot. Counts as greater rage for prerequisites. Engine scales ability bonuses.",
        ),
        ClassFeatureDef(
            id = "bloodrager_indomitable_will",
            name = "Indomitable Will (Ex)",
            description = "While bloodraging, +4 on Will saves vs enchantment. Stacks with bloodrage Will bonus.",
        ),
        ClassFeatureDef(
            id = "bloodrager_tireless_bloodrage",
            name = "Tireless Bloodrage (Su)",
            description = "No longer fatigued after bloodrage ends.",
        ),
        ClassFeatureDef(
            id = "bloodrager_mighty_bloodrage",
            name = "Mighty Bloodrage (Su)",
            description = "Bloodrage bonuses become +8 Str/Con and +4 Will. Greater bloodrage free spell is no " +
                "longer limited to 2nd level or lower.",
        ),
        ClassFeatureDef(
            id = "bloodrager_empowered_bloodrage",
            name = "Empowered Bloodrage (Su)",
            description = "Alternate 20th-level capstone (PPC: Champions of Legend). When you enter a bloodrage, " +
                "you may apply two bloodrager spells to yourself rather than one (same rules as greater bloodrage's " +
                "free personal/touch spell). Optional selection: bloodrager_empowered_bloodrage_choice. Does not " +
                "change ability-score scaling of mighty bloodrage if both are present.",
        ),
        ClassFeatureDef(
            id = "bloodrager_spellcasting",
            name = "Spellcasting",
            description = "Beginning at 4th level, cast arcane bloodrager spells spontaneously (Cha-based). " +
                "Spells known: 4th 2; 5th 3; 6th–8th 4; 9th–11th 5; 12th+ 6 (1st-level column only at low levels — " +
                "full progression uses bloodrager spells-known table). May retrain one known spell at 8th and every " +
                "3 levels thereafter. Light/medium armor does not cause ASF for bloodrager spells. Bloodline bonus " +
                "spells at 7/10/13/16 are added automatically to spells known.",
        ),
    ) + (1..5).map { amount ->
        ClassFeatureDef(
            id = "bloodrager_damage_reduction_$amount",
            name = "Damage Reduction $amount/— (Ex)",
            description = "DR $amount/— against weapons and natural attacks. Engine applies highest rank only.",
        )
    } + BloodragerBloodlines.powerFeatures + BloodragerArchetypes.features

    /**
     * Draconic Resistance grants resistance to the bloodline's chosen dragon type's energy (one of
     * acid/cold/electricity/fire, per [BloodragerBloodlines.dragonTypeOptions]) - a fixed modifier
     * can't branch on that choice, so all four variants are listed and the player activates only
     * the one matching their dragon type. Base value only (5 at 4th, not auto-scaled to 10 at 8th).
     */
    private val draconicResistanceVariants: List<EffectDef> = listOf(
        StatTarget.RESISTANCE_ACID to "Acid",
        StatTarget.RESISTANCE_COLD to "Cold",
        StatTarget.RESISTANCE_ELECTRICITY to "Electricity",
        StatTarget.RESISTANCE_FIRE to "Fire",
    ).map { (target, label) ->
        EffectDef(
            id = "bloodrager_draconic_resistance_${label.lowercase()}",
            name = "Draconic Resistance ($label)",
            source = "Draconic Bloodline",
            description = "Resistance 5 to $label while bloodraging (10 at 8th, 20 at 16th - not auto-tracked). " +
                "One of four dragon-type variants - only activate the one matching your chosen dragon type.",
            modifiers = listOf(StatModifier(target, 5)),
        )
    }

    /**
     * Elemental Resistance grants resistance to the bloodline's chosen element's energy (one of
     * acid/cold/electricity/fire, per [BloodragerBloodlines.elementalTypeOptions]) - same
     * player-choice issue as Draconic Resistance above.
     */
    private val elementalResistanceVariants: List<EffectDef> = listOf(
        StatTarget.RESISTANCE_ACID to "Acid",
        StatTarget.RESISTANCE_COLD to "Cold",
        StatTarget.RESISTANCE_ELECTRICITY to "Electricity",
        StatTarget.RESISTANCE_FIRE to "Fire",
    ).map { (target, label) ->
        EffectDef(
            id = "bloodrager_elemental_resistance_${label.lowercase()}",
            name = "Elemental Resistance ($label)",
            source = "Elemental Bloodline",
            description = "Resistance 10 to $label while bloodraging (20 at 12th - not auto-tracked). One of " +
                "four elemental-type variants - only activate the one matching your chosen element.",
            modifiers = listOf(StatModifier(target, 10)),
        )
    }

    /**
     * Adaptive Anatomy grants "energy resistance 10 of choice" freely selected each time bloodrage
     * is entered - all five variants are listed and the player activates whichever they picked.
     */
    private val adaptiveAnatomyVariants: List<EffectDef> = listOf(
        StatTarget.RESISTANCE_ACID to "Acid",
        StatTarget.RESISTANCE_COLD to "Cold",
        StatTarget.RESISTANCE_ELECTRICITY to "Electricity",
        StatTarget.RESISTANCE_FIRE to "Fire",
        StatTarget.RESISTANCE_SONIC to "Sonic",
    ).map { (target, label) ->
        EffectDef(
            id = "bloodrager_adaptive_anatomy_${label.lowercase()}",
            name = "Adaptive Anatomy ($label)",
            source = "Shapechanger Bloodline",
            description = "Resistance 10 to $label while bloodraging. One of five energy-type variants - only " +
                "activate the one matching what you chose when entering bloodrage.",
            modifiers = listOf(StatModifier(target, 10)),
        )
    }

    val effects: List<EffectDef> = listOf(
        EffectDef(
            id = BLOODRAGE_EFFECT_ID,
            name = "Bloodrage",
            source = "Bloodrager Class Feature",
            description = "Activates bloodrage. Engine scales Str/Con/Will for Greater and Mighty Bloodrage and " +
                "applies selected bloodline powers that work while bloodraging (BloodragerBloodlineEngine).",
            modifiers = listOf(
                // Base values; engine resolveBloodragerModifiers is authoritative when active.
                StatModifier(StatTarget.ABILITY_STR, 4, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.ABILITY_CON, 4, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.SAVE_WILL, 2, bonusType = BonusType.MORALE),
                StatModifier(StatTarget.ARMOR_CLASS, -2),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, -2),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, -2),
            ),
        ),
        // --- Bloodline optional activations (toggle on Actions/Effects while bloodraging) ---
        EffectDef(
            id = "bloodrager_demonic_bulk",
            name = "Demonic Bulk",
            source = "Abyssal Bloodline",
            description = "Chosen when entering bloodrage: grow one size category (as enlarge person). " +
                "Engine applies +2 Str, −2 Dex, −1 attack/AC size modifiers while this effect is active.",
            modifiers = listOf(
                StatModifier(StatTarget.ABILITY_STR, 2, bonusType = BonusType.SIZE),
                StatModifier(StatTarget.ABILITY_DEX, -2, bonusType = BonusType.SIZE),
                StatModifier(StatTarget.ATTACK, -1, bonusType = BonusType.SIZE),
                StatModifier(StatTarget.ARMOR_CLASS, -1, bonusType = BonusType.SIZE),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, -1, bonusType = BonusType.SIZE),
                StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, -1, bonusType = BonusType.SIZE),
                StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, 1, bonusType = BonusType.SIZE),
                StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, 1, bonusType = BonusType.SIZE),
            ),
        ),
        EffectDef(
            id = "bloodrager_demonic_aura",
            name = "Demonic Aura",
            source = "Abyssal Bloodline",
            description = "5-ft fire aura while bloodraging: 2d6 + Con fire to creatures ending their turn adjacent. " +
                "Toggle when you choose the aura on entering bloodrage.",
            modifiers = emptyList(),
        ),
        EffectDef(
            id = "bloodrager_arcane_blur",
            name = "Arcane Bloodrage: Blur",
            source = "Arcane Bloodline",
            description = "20% miss chance (blur) while bloodraging. Modeled as +2 dodge AC approximation while active.",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.DODGE),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 2, bonusType = BonusType.DODGE),
            ),
        ),
        EffectDef(
            id = "bloodrager_arcane_haste",
            name = "Greater Arcane Bloodrage: Haste",
            source = "Arcane Bloodline",
            description = "Haste while bloodraging: +1 attack, +1 Reflex, +30 ft enhancement speed, +1 dodge AC.",
            modifiers = listOf(
                StatModifier(StatTarget.ATTACK, 1),
                StatModifier(StatTarget.SAVE_REFLEX, 1),
                StatModifier(StatTarget.SPEED, 30, bonusType = BonusType.ENHANCEMENT),
                StatModifier(StatTarget.ARMOR_CLASS, 1, bonusType = BonusType.DODGE),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 1, bonusType = BonusType.DODGE),
            ),
        ),
        EffectDef(
            id = "bloodrager_arcane_displacement",
            name = "Greater Arcane Bloodrage: Displacement",
            source = "Arcane Bloodline",
            description = "50% miss chance. Modeled as +4 dodge AC approximation while active.",
            modifiers = listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 4, bonusType = BonusType.DODGE),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 4, bonusType = BonusType.DODGE),
            ),
        ),
        EffectDef(
            id = "bloodrager_dragon_wings",
            name = "Dragon Wings",
            source = "Draconic Bloodline",
            description = "Fly 60 ft (average; 80 good at 16th) while bloodraging. Speed bonus approximates aerial mobility on the sheet.",
            modifiers = listOf(StatModifier(StatTarget.SPEED, 30, bonusType = BonusType.ENHANCEMENT)),
        ),
        EffectDef(
            id = "bloodrager_celestial_wings",
            name = "Wings of Heaven",
            source = "Celestial Bloodline",
            description = "Fly 60 ft (good) while bloodraging.",
            modifiers = listOf(StatModifier(StatTarget.SPEED, 30, bonusType = BonusType.ENHANCEMENT)),
        ),
        EffectDef(
            id = "bloodrager_infernal_wings",
            name = "Dark Wings",
            source = "Infernal Bloodline",
            description = "Fly 60 ft (average) while bloodraging.",
            modifiers = listOf(StatModifier(StatTarget.SPEED, 30, bonusType = BonusType.ENHANCEMENT)),
        ),
        EffectDef(
            id = "bloodrager_phoenix_wings",
            name = "Fiery Wings",
            source = "Phoenix Bloodline",
            description = "Fly 40 ft (good) while bloodraging.",
            modifiers = listOf(StatModifier(StatTarget.SPEED, 20, bonusType = BonusType.ENHANCEMENT)),
        ),
        EffectDef(
            id = "bloodrager_fire_shield_warm",
            name = "Body of Flame / Fire Shield",
            source = "Salamander Bloodline",
            description = "Warm fire shield while bloodraging: fire resistance and damage to melee attackers (table).",
            modifiers = listOf(StatModifier(StatTarget.RESISTANCE_FIRE, 10)),
        ),
    ) + draconicResistanceVariants + elementalResistanceVariants + adaptiveAnatomyVariants

    /** Selectable option for Empowered Bloodrage alternate capstone. */
    val selectableOptions: List<com.grimlore.app.model.SelectableOptionDef> = listOf(
        com.grimlore.app.model.SelectableOptionDef(
            id = EMPOWERED_BLOODRAGE_OPTION,
            poolId = EMPOWERED_BLOODRAGE_POOL,
            name = "Empowered Bloodrage",
            description = "Alternate capstone: apply two personal/touch bloodrager spells when entering bloodrage " +
                "instead of one. Optional; does not remove mighty bloodrage ability bonuses.",
        ),
    )

    /**
     * Spells known by bloodrager level (ACG Table 1–4 / Archives of Nethys).
     * Bloodline bonus spells at 7/10/13/16 are in addition.
     */
    val spellsKnownByLevel: Map<Int, Map<Int, Int>> = mapOf(
        4 to mapOf(1 to 2),
        5 to mapOf(1 to 3),
        6 to mapOf(1 to 4),
        7 to mapOf(1 to 4, 2 to 2),
        8 to mapOf(1 to 4, 2 to 3),
        9 to mapOf(1 to 5, 2 to 4),
        10 to mapOf(1 to 5, 2 to 4, 3 to 2),
        11 to mapOf(1 to 5, 2 to 4, 3 to 3),
        12 to mapOf(1 to 6, 2 to 5, 3 to 4),
        13 to mapOf(1 to 6, 2 to 5, 3 to 4, 4 to 2),
        14 to mapOf(1 to 6, 2 to 5, 3 to 4, 4 to 3),
        15 to mapOf(1 to 6, 2 to 6, 3 to 5, 4 to 4),
        16 to mapOf(1 to 6, 2 to 6, 3 to 5, 4 to 4),
        17 to mapOf(1 to 6, 2 to 6, 3 to 5, 4 to 4),
        18 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 5),
        19 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 5),
        20 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 5),
    )
}

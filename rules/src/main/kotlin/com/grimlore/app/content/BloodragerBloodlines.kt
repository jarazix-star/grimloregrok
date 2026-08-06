package com.grimlore.app.content

import com.grimlore.app.model.BonusType
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Bloodrager bloodlines (Paizo) from d20pfsrd.
 * Source index: https://www.d20pfsrd.com/classes/hybrid-classes/bloodrager/bloodrager-bloodlines/paizo-bloodrager-bloodlines/
 *
 * Selection: pool [BLOODLINE_POOL] at 1st level.
 * Powers at 1/4/8/12/16/20 are ClassFeatureDef ids injected by the engine when the matching
 * bloodline is selected and the character has enough bloodrager levels. Most powers apply only
 * while bloodraging; constant capstones note that in description.
 */
object BloodragerBloodlines {
    const val BLOODLINE_POOL = "bloodrager_bloodline"
    const val BLOODLINE_SELECTION = "bloodrager_bloodline_choice"
    const val DRAGON_TYPE_POOL = "bloodrager_draconic_type"
    const val DRAGON_TYPE_SELECTION = "bloodrager_draconic_type_choice"
    const val ELEMENTAL_TYPE_POOL = "bloodrager_elemental_type"
    const val ELEMENTAL_TYPE_SELECTION = "bloodrager_elemental_type_choice"

    /** Power levels common to all bloodlines. */
    val POWER_LEVELS = listOf(1, 4, 8, 12, 16, 20)

    data class PowerSpec(
        val key: String,
        val name: String,
        val level: Int,
        val description: String,
        val modifiers: List<StatModifier> = emptyList(),
        /** If true, engine applies modifiers only while bloodrage is active. */
        val whileBloodraging: Boolean = true,
    )

    data class BloodlineSpec(
        val key: String,
        val name: String,
        val summary: String,
        val bonusFeats: String,
        /** Feat ids selectable via bloodline bonus feat (6/9/12/15/18). */
        val bonusFeatIds: List<String>,
        val bonusSpells: Map<Int, String>,
        val powers: List<PowerSpec>,
    )

    private fun bl(
        key: String,
        name: String,
        summary: String,
        bonusFeats: String,
        spells: Map<Int, String>,
        powers: List<PowerSpec>,
        bonusFeatIds: List<String> = emptyList(),
    ) = BloodlineSpec(
        key, name, summary, bonusFeats,
        bonusFeatIds = bonusFeatIds.ifEmpty { parseBonusFeatIds(bonusFeats) },
        bonusSpells = spells,
        powers = powers,
    )

    /**
     * Parse free-text bonus feat lists into feat ids. Skill Focus / Spell Focus / Weapon Focus
     * keep their base feat id (option chosen on the feat). Asterisks and parenthetical notes stripped.
     * Emits both bare ids and `general_`-prefixed variants so matching works across Core/General catalogs.
     */
    fun parseBonusFeatIds(text: String): List<String> =
        text.split(',')
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .flatMap { raw ->
                val bare = raw
                    .replace("*", "")
                    .replace(Regex("""\s*\([^)]*\)"""), "")
                    .trim()
                    .lowercase()
                    .replace(Regex("""[^a-z0-9]+"""), "_")
                    .trim('_')
                if (bare.isEmpty()) emptyList()
                else listOf(bare, "general_$bare")
            }
            .distinct()

    /** Whether [featId] is on the character's bloodline bonus-feat list. */
    fun isBloodlineBonusFeat(character: com.grimlore.app.model.Character, featId: String): Boolean {
        val allowed = bonusFeatIdsFor(character)
        if (allowed.isEmpty()) return true // no bloodline yet — do not hard-fail
        if (featId in allowed) return true
        val stripped = featId.removePrefix("general_")
        return stripped in allowed || "general_$stripped" in allowed
    }

    private fun p(
        key: String,
        name: String,
        level: Int,
        description: String,
        modifiers: List<StatModifier> = emptyList(),
        whileBloodraging: Boolean = true,
    ) = PowerSpec(key, name, level, description, modifiers, whileBloodraging)

    val specs: List<BloodlineSpec> = listOf(
        bl(
            "aberrant", "Aberrant",
            "Alien taint manifests in peculiar ways while bloodraging.",
            "Combat Reflexes, Great Fortitude, Improved Disarm, Improved Grapple, Improved Initiative, Improved Unarmed Strike, Iron Will",
            mapOf(7 to "enlarge_person", 10 to "see_invisibility", 13 to "displacement", 16 to "black_tentacles"),
            listOf(
                p("staggering_strike", "Staggering Strike", 1, "On confirmed critical, Fort (DC 10+1/2 level+Con) or staggered 1 round."),
                p("abnormal_reach", "Abnormal Reach", 4, "Reach increases by 5 feet while bloodraging."),
                p("aberrant_fortitude", "Aberrant Fortitude", 8, "Immune to sickened and nauseated while bloodraging."),
                p("unusual_anatomy", "Unusual Anatomy", 12, "50% chance to negate critical hits and sneak attacks while bloodraging."),
                p("aberrant_resistance", "Aberrant Resistance", 16, "Immune to disease, exhaustion, fatigue, poison, and staggered while bloodraging."),
                p("aberrant_form", "Aberrant Form", 20, "Constant: immune to critical hits and sneak attacks; blindsight 60 ft; DR +1. Even while not bloodraging.", whileBloodraging = false),
            ),
        ),
        bl(
            "abyssal", "Abyssal",
            "Demonic filth empowers horrific transformations in bloodrage.",
            "Cleave, Great Fortitude, Improved Bull Rush, Improved Sunder, Intimidating Prowess, Power Attack, Toughness",
            mapOf(7 to "ray_of_enfeeblement", 10 to "bulls_strength", 13 to "rage", 16 to "stoneskin"),
            listOf(
                p("claws", "Claws", 1, "Two claw attacks (1d6 Medium; magic at 4th; 1d8 at 8th; flaming +1d6 fire at 12th) while bloodraging."),
                p("demonic_bulk", "Demonic Bulk", 4, "When entering bloodrage, may grow one size category (as enlarge person)."),
                p(
                    "demon_resistances", "Demon Resistances", 8,
                    "Resistance 5 to acid, cold, and fire while bloodraging (10 at 16th). Engine applies while " +
                        "bloodraging; the 16th-level increase isn't auto-tracked, only the base 5 is applied.",
                    modifiers = listOf(
                        StatModifier(StatTarget.RESISTANCE_ACID, 5),
                        StatModifier(StatTarget.RESISTANCE_COLD, 5),
                        StatModifier(StatTarget.RESISTANCE_FIRE, 5),
                    ),
                ),
                p("abyssal_bloodrage", "Abyssal Bloodrage", 12, "Bloodrage Str morale bonus increases by +2 (more at 16/20); AC penalty becomes −4."),
                p("demonic_aura", "Demonic Aura", 16, "Optional 5-ft fire aura dealing 2d6+Con fire to creatures ending turn in it."),
                p("demonic_immunities", "Demonic Immunities", 20, "Constant: immune to electricity and poison.", whileBloodraging = false),
            ),
        ),
        bl(
            "aquatic", "Aquatic",
            "Oceanic ancestry grants water mastery and crushing pressure.",
            "Dodge, Improved Initiative, Lightning Reflexes, Power Attack, Skill Focus (Swim), Toughness, Weapon Finesse",
            mapOf(7 to "hydraulic_push", 10 to "cats_grace", 13 to "water_breathing", 16 to "freedom_of_movement"),
            listOf(
                p("aquatic_adaptation", "Aquatic Adaptation", 1, "Swim speed 30 ft and water breathing while bloodraging."),
                p("hydraulic_might", "Hydraulic Might", 4, "+1 CMB/CMD for bull rush, drag, reposition, trip while bloodraging; more at higher levels."),
                p(
                    "elemental_resistance", "Elemental Resistance", 8,
                    "Cold resistance 10 while bloodraging (20 at 16th, not auto-tracked).",
                    modifiers = listOf(StatModifier(StatTarget.RESISTANCE_COLD, 10)),
                ),
                p("deep_water_strikes", "Deep Water Strikes", 12, "Melee attacks deal +1d6 cold; ignore 10 hardness underwater."),
                p("crushing_pressure", "Crushing Pressure", 16, "Creatures struck must Fort or be staggered 1 round."),
                p("one_with_the_waves", "One with the Waves", 20, "Constant: swim 60 ft, cold immunity, underwater freedom.", whileBloodraging = false),
            ),
        ),
        bl(
            "arcane", "Arcane",
            "Eldritch blood turns you into a spell-breaking juggernaut.",
            "Combat Reflexes, Disruptive*, Improved Initiative, Iron Will, Power Attack, Quick Draw, Spellbreaker* (* fighter levels = bloodrager levels for prerequisites)",
            mapOf(7 to "magic_missile", 10 to "invisibility", 13 to "lightning_bolt", 16 to "dimension_door"),
            listOf(
                p("disruptive_bloodrage", "Disruptive Bloodrage", 1, "+2 DC to cast defensively for enemies in your threatened area while bloodraging."),
                p("arcane_bloodrage", "Arcane Bloodrage", 4, "On entering bloodrage apply blur, protection from arrows, resist energy, or spider climb to self."),
                p("greater_arcane_bloodrage", "Greater Arcane Bloodrage", 8, "Also apply displacement or haste when entering bloodrage."),
                p("casters_scourge", "Caster's Scourge", 12, "Constant: extra AoOs equal to Dex mod vs casters casting defensively.", whileBloodraging = false),
                p("true_arcane_bloodrage", "True Arcane Bloodrage", 16, "Also apply beast shape IV, form of the dragon I, or transformation when entering bloodrage."),
                p("casters_bane", "Caster's Bane", 20, "Constant: casters with CL < your level always provoke in your threat, even casting defensively.", whileBloodraging = false),
            ),
        ),
        bl(
            "black_blood", "Black Blood",
            "Orvian black blood poisons your rage with necromantic chill.",
            "Combat Casting, Great Fortitude, Improved Initiative, Iron Will, Power Attack, Spell Focus (necromancy), Toughness",
            mapOf(7 to "chill_touch", 10 to "false_life", 13 to "vampiric_touch", 16 to "enervation"),
            listOf(
                p(
                    "black_blood", "Black Blood", 1,
                    "Immune to effects of black blood; cold resistance 5 while bloodraging.",
                    modifiers = listOf(StatModifier(StatTarget.RESISTANCE_COLD, 5)),
                ),
                p("abnormal_reach", "Abnormal Reach", 4, "+5 ft reach while bloodraging."),
                p(
                    "black_blood_resistance", "Black Blood Resistance", 8,
                    "Cold resistance 10; +2 vs mind-affecting while bloodraging.",
                    modifiers = listOf(StatModifier(StatTarget.RESISTANCE_COLD, 10)),
                ),
                p("black_blood_armor", "Black Blood Armor", 12, "+2 natural armor while bloodraging (stacks with other natural armor)."),
                p("black_blood_healing", "Black Blood Healing", 16, "Fast healing 5 while bloodraging."),
                p("one_with_black_blood", "One with Black Blood", 20, "Constant: cold immunity; DR 10/— vs nonlethal; no longer age.", whileBloodraging = false),
            ),
        ),
        bl(
            "celestial", "Celestial",
            "Heavenly blood empowers righteous fury.",
            "Dodge, Improved Initiative, Iron Will, Mobility, Mounted Combat, Ride-By Attack, Weapon Finesse",
            mapOf(7 to "bless", 10 to "resist_energy", 13 to "heroism", 16 to "divine_power"),
            listOf(
                p("angelic_attacks", "Angelic Attacks", 1, "Melee weapons and natural attacks count as good-aligned while bloodraging."),
                p(
                    "celestial_resistances", "Celestial Resistances", 4,
                    "Resistance 5 acid and cold while bloodraging (10 at 12th, not auto-tracked).",
                    modifiers = listOf(
                        StatModifier(StatTarget.RESISTANCE_ACID, 5),
                        StatModifier(StatTarget.RESISTANCE_COLD, 5),
                    ),
                ),
                p("conviction", "Conviction", 8, "+2 morale on Will vs mind-affecting while bloodraging (stacks with bloodrage Will)."),
                p("wings_of_heaven", "Wings of Heaven", 12, "Fly 60 ft (good) while bloodraging."),
                p(
                    "angelic_protection", "Angelic Protection", 16, "DR 5/evil while bloodraging.",
                    modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "evil")),
                ),
                p(
                    "ascension", "Ascension", 20,
                    "Constant: acid/cold immunity; DR 10/evil; no longer need to eat/breathe.",
                    modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "evil")),
                    whileBloodraging = false,
                ),
            ),
        ),
        bl(
            "destined", "Destined",
            "Fate itself steadies your bloodrage.",
            "Endurance, Improved Initiative, Iron Will, Lightning Reflexes, Maximize Spell, Skill Focus (Knowledge any), Weapon Focus",
            mapOf(7 to "protection_from_evil", 10 to "blur", 13 to "protection_from_energy", 16 to "freedom_of_movement"),
            listOf(
                p("destined_strike", "Destined Strike", 1, "As free action, gain +1/2 level insight on one attack (usable Con mod times per bloodrage)."),
                p("fated_bloodrager", "Fated Bloodrager", 4, "+1 luck to AC and saves at start of bloodrage; increases every 4 levels."),
                p("certain_blow", "Certain Blow", 8, "Critical confirmation bonus +1/4 level while bloodraging."),
                p("defy_death", "Defy Death", 12, "Once per day while bloodraging, when reduced below 0 HP, Fort to stay at 1 HP."),
                p("unstoppable", "Unstoppable", 16, "While bloodraging, ignore one status condition each round as free action."),
                p("victory_or_death", "Victory or Death", 20, "Constant: when reduced below 0, remain conscious and raging until dead or healed; die only at negative Con.", whileBloodraging = false),
            ),
        ),
        bl(
            "draconic", "Draconic",
            "Dragon blood fuels claws, breath, and form. Choose a dragon type at 1st level.",
            "Blind-Fight, Cleave, Great Fortitude, Improved Initiative, Power Attack, Skill Focus (Fly), Toughness",
            mapOf(7 to "shield", 10 to "resist_energy", 13 to "fly", 16 to "fear"),
            listOf(
                p("claws", "Claws", 1, "Two claws while bloodraging (scale like abyssal; energy type by dragon at 12th)."),
                p(
                    "draconic_resistance", "Draconic Resistance", 4,
                    "Energy resistance 5 (type by dragon) and +1 natural armor while bloodraging; scales at 8th/16th. Engine applies nat armor while bloodraging.",
                ),
                p("breath_weapon", "Breath Weapon", 8, "1/day breath (1d6/level of energy type; Ref half). 2/day at 16th, 3/day at 20th."),
                p("dragon_wings", "Dragon Wings", 12, "Optional wings: fly 60 ft average (80 ft good at 16th) while bloodraging."),
                p("dragon_form", "Dragon Form", 16, "Optional form of the dragon II for your type while bloodraging."),
                p("power_of_wyrms", "Power of Wyrms", 20, "Constant: immunity to paralysis, sleep, and your energy type; blindsense 60 ft.", whileBloodraging = false),
            ),
        ),
        bl(
            "elemental", "Elemental",
            "Elemental power. Choose air, earth, fire, or water at 1st level.",
            "Cleave, Dodge, Great Fortitude, Improved Initiative, Lightning Reflexes, Power Attack, Weapon Finesse",
            mapOf(7 to "burning_hands", 10 to "scorching_ray", 13 to "protection_from_energy", 16 to "elemental_body_i"),
            listOf(
                p("elemental_strikes", "Elemental Strikes", 1, "As swift, charge melee weapons/natural attacks with energy type for 1 round (usable 3+Con/day)."),
                p("elemental_resistance", "Elemental Resistance", 4, "Resistance 10 to your energy type while bloodraging (20 at 12th)."),
                p("elemental_movement", "Elemental Movement", 8, "Special movement by element (fly, burrow, swim, etc.) while bloodraging."),
                p("power_of_the_elements", "Power of the Elements", 12, "Elemental strikes energy damage increases; always on while bloodraging."),
                p("elemental_form", "Elemental Form", 16, "Assume elemental body III of your element while bloodraging."),
                p("elemental_body", "Elemental Body", 20, "Constant: immunity to your energy type; no longer need to breathe.", whileBloodraging = false),
            ),
        ),
        bl(
            "fey", "Fey",
            "First World magic makes your rage unpredictable and swift.",
            "Combat Reflexes, Dodge, Improved Initiative, Lightning Reflexes, Mobility, Step Up, Weapon Finesse",
            mapOf(7 to "entangle", 10 to "hideous_laughter", 13 to "haste", 16 to "confusion"),
            listOf(
                p("confusing_critical", "Confusing Critical", 1, "On critical, Will or confused 1 round (DC 10+1/2 level+Con)."),
                p("leaping_charger", "Leaping Charger", 4, "Ignore difficult terrain when charging; jump as part of charge without Acrobatics."),
                p("blurring_movement", "Blurring Movement", 8, "Blur while moving more than 10 ft in a round while bloodraging."),
                p("quickling_bloodrage", "Quickling Bloodrage", 12, "Haste while bloodraging."),
                p("one_with_nature", "One with Nature", 16, "Freedom of movement and woodland stride while bloodraging."),
                p(
                    "fey_apotheosis", "Fey Apotheosis", 20,
                    "Constant: DR 10/cold iron; immune to poison and polymorph; no longer age.",
                    modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "cold iron")),
                    whileBloodraging = false,
                ),
            ),
        ),
        bl(
            "hag", "Hag",
            "Coven blood warps flesh into a witch-born horror.",
            "Alertness, Blind-Fight, Combat Casting, Deceitful, Improved Initiative, Intimidating Prowess, Toughness",
            mapOf(7 to "ray_of_enfeeblement", 10 to "alter_self", 13 to "bestow_curse", 16 to "crushing_despair"),
            listOf(
                p("hag_transformation", "Hag Transformation", 1, "Claws and +1 natural armor while bloodraging."),
                p("evil_eye", "Evil Eye", 4, "Gaze: −2 AC or saves for 1 round (Will negates)."),
                p("cowing_weakness", "Cowing Weakness", 8, "Confirmed crits also bestow curse (shaken or sickened)."),
                p("hunters_night", "Hunter's Night", 12, "See in darkness and +10 Stealth while bloodraging."),
                p("coven_magic", "Coven Magic", 16, "Cast a bloodrager spell as free action 1/bloodrage."),
                p("monstrous_physique", "Monstrous Physique", 20, "Constant: claws, natural armor +4, immune to illusion (figment/glamer).", whileBloodraging = false),
            ),
        ),
        bl(
            "infernal", "Infernal",
            "Hellish bargains burn in your veins.",
            "Blind-Fight, Combat Reflexes, Improved Disarm, Improved Sunder, Intimidating Prowess, Iron Will, Power Attack",
            mapOf(7 to "protection_from_good", 10 to "scorching_ray", 13 to "suggestion", 16 to "fire_shield"),
            listOf(
                p("hellfire_strike", "Hellfire Strike", 1, "Melee attacks deal +1d6 fire while bloodraging."),
                p(
                    "infernal_resistance", "Infernal Resistance", 4,
                    "Fire resistance 5 and +2 vs poison while bloodraging (scales, not auto-tracked).",
                    modifiers = listOf(StatModifier(StatTarget.RESISTANCE_FIRE, 5)),
                ),
                p("diabolical_arrogance", "Diabolical Arrogance", 8, "Immune to shaken/frightened while bloodraging."),
                p("dark_wings", "Dark Wings", 12, "Fly 60 ft (average) while bloodraging."),
                p("hellfire_charge", "Hellfire Charge", 16, "Charge deals extra fire; targets catch fire."),
                p(
                    "fiendish_form", "Fiendish Form", 20, "Constant: fire immunity; see in darkness; DR 10/good.",
                    modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "good")),
                    whileBloodraging = false,
                ),
            ),
        ),
        bl(
            "kyton", "Kyton",
            "Shadow-forged chains and pain empower your rage.",
            "Blind-Fight, Diehard, Endurance, Improved Initiative, Intimidating Prowess, Power Attack, Toughness",
            mapOf(7 to "inflict_light_wounds", 10 to "pain_strike", 13 to "vampiric_touch", 16 to "shadow_step"),
            listOf(
                p("chain_master", "Chain Master", 1, "Animate chain/whip as weapon with reach while bloodraging."),
                p("unnerving_gaze", "Unnerving Gaze", 4, "Gaze shakes foes within 30 ft (Will negates)."),
                p("agony", "Agony", 8, "Critical hits nauseate 1 round (Fort negates)."),
                p("shadow_traveler", "Shadow Traveler", 12, "Dimension door through shadows 1/bloodrage."),
                p("painful_reckoning", "Painful Reckoning", 16, "When damaged, deal equal nonlethal to attacker (max level)."),
                p(
                    "shadow_apotheosis", "Shadow Apotheosis", 20,
                    "Constant: DR 10/silver or good; immune to pain effects.",
                    modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "silver or good")),
                    whileBloodraging = false,
                ),
            ),
        ),
        bl(
            "martyred", "Martyred",
            "Sacrifice and sacred blood turn suffering into power.",
            "Diehard, Endurance, Great Fortitude, Improved Initiative, Iron Will, Lightning Reflexes, Toughness",
            mapOf(7 to "cure_light_wounds", 10 to "aid", 13 to "heroism", 16 to "death_ward"),
            listOf(
                p("sacrificial_boon", "Sacrificial Boon", 1, "When you take damage, gain +1 morale on attacks for 1 round (stacks to level)."),
                p("martyrs_mercy", "Martyr's Mercy", 4, "Lay on hands-like heal to ally by taking equal damage."),
                p("shared_endurance", "Shared Endurance", 8, "Allies within 10 ft gain your bloodrage DR while you bloodrage."),
                p("glorious_sacrifice", "Glorious Sacrifice", 12, "When reduced below 0, explode with positive energy once/day."),
                p("sainted_wrath", "Sainted Wrath", 16, "Weapons count as good and magic; +2d6 vs evil outsiders while bloodraging."),
                p("eternal_martyr", "Eternal Martyr", 20, "Constant: immune to death effects; diehard always on; true resurrection once.", whileBloodraging = false),
            ),
        ),
        bl(
            "medusa", "Medusa",
            "Petrifying blood hardens flesh and steals the gaze of the gorgon.",
            "Combat Reflexes, Improved Initiative, Improved Precise Shot, Point-Blank Shot, Precise Shot, Rapid Shot, Weapon Finesse",
            mapOf(7 to "true_strike", 10 to "mirror_image", 13 to "haste", 16 to "stoneskin"),
            listOf(
                p("serpentine_blood", "Serpentine Blood", 1, "Immune to medusa gaze; poison resistance while bloodraging."),
                p("toxic_blood", "Toxic Blood", 4, "Weapons inflict injury poison (Con damage) while bloodraging."),
                p("gorgons_fury", "Gorgon's Fury", 8, "Critical hits slow target as slow spell 1 round."),
                p("petrifying_gaze", "Petrifying Gaze", 12, "Gaze attack: Fort or staggered then flesh to stone progression."),
                p(
                    "stone_body", "Stone Body", 16, "DR 5/adamantine and +2 natural armor while bloodraging.",
                    modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "adamantine")),
                ),
                p("living_statue", "Living Statue", 20, "Constant: immunity to poison and petrification; blindsense 30 ft.", whileBloodraging = false),
            ),
        ),
        bl(
            "phoenix", "Phoenix",
            "Immortal flame rebirth burns through your bloodrage.",
            "Dodge, Elemental Focus (fire), Improved Initiative, Iron Will, Lightning Reflexes, Mobility, Spell Focus (evocation)",
            mapOf(7 to "burning_hands", 10 to "scorching_ray", 13 to "fireball", 16 to "wall_of_fire"),
            listOf(
                p("cinder_dance", "Cinder Dance", 1, "+10 ft land speed while bloodraging; ignore nonmagical fire damage."),
                p("self_resurrection", "Self-Resurrection", 4, "Once/week when killed, return at −1 HP after 1 round if not disintegrated."),
                p("fiery_wings", "Fiery Wings", 8, "Fly 40 ft (good) while bloodraging."),
                p("immolation", "Immolation", 12, "Aura of fire 2d6+Con while bloodraging."),
                p("rebirth", "Rebirth", 16, "When self-resurrection triggers, full heal and bloodrage refreshes."),
                p("phoenix_apotheosis", "Phoenix Apotheosis", 20, "Constant: fire immunity; fast healing 5; death ward.", whileBloodraging = false),
            ),
        ),
        bl(
            "salamander", "Salamander",
            "Planar fire and forging heat temper your body.",
            "Cleave, Great Fortitude, Improved Bull Rush, Improved Sunder, Power Attack, Skill Focus (Craft), Toughness",
            mapOf(7 to "burning_hands", 10 to "heat_metal", 13 to "fireball", 16 to "wall_of_fire"),
            listOf(
                p(
                    "fire_affinity", "Fire Affinity", 1, "Fire resistance 5; weapons deal +1 fire while bloodraging.",
                    modifiers = listOf(StatModifier(StatTarget.RESISTANCE_FIRE, 5)),
                ),
                p("forged_flesh", "Forged Flesh", 4, "+2 natural armor while bloodraging."),
                p("searing_strikes", "Searing Strikes", 8, "+1d6 fire on melee; metal weapons conduct heat."),
                p("magma_stride", "Magma Stride", 12, "Ignore fire difficult terrain; leave burning ground."),
                p("body_of_flame", "Body of Flame", 16, "Fire shield (warm) while bloodraging."),
                p(
                    "elder_salamander", "Elder Salamander", 20,
                    "Constant: fire immunity; heat metal at will; DR 5/—.",
                    modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "-")),
                    whileBloodraging = false,
                ),
            ),
        ),
        bl(
            "shadow", "Shadow",
            "Plane of Shadow bleeds into your rage.",
            "Blind-Fight, Dodge, Improved Initiative, Lightning Reflexes, Skill Focus (Stealth), Stealthy, Weapon Finesse",
            mapOf(7 to "ray_of_enfeeblement", 10 to "darkness", 13 to "deeper_darkness", 16 to "shadow_conjuration"),
            listOf(
                p("shadow_sight", "Shadow Sight", 1, "Darkvision 60 ft while bloodraging (or +30 ft)."),
                p("shadow_strength", "Shadow Strength", 4, "Strength damage from your attacks is harder to heal; +2 Stealth while bloodraging."),
                p("shadowy_missiles", "Shadowy Missiles", 8, "Ranged attacks ignore cover (not total) while bloodraging."),
                p("one_with_shadow", "One with Shadow", 12, "Incorporeal briefly 1/bloodrage; 50% miss chance while moving in dim light."),
                p("shadow_warrior", "Shadow Warrior", 16, "Weapons count as magic and cold iron; +2d6 vs good outsiders while bloodraging."),
                p(
                    "shadow_apotheosis", "Shadow Apotheosis", 20,
                    "Constant: incorporeal traits optional 1 min/day; cold resistance 20.",
                    modifiers = listOf(StatModifier(StatTarget.RESISTANCE_COLD, 20)),
                    whileBloodraging = false,
                ),
            ),
        ),
        bl(
            "shapechanger", "Shapechanger",
            "Fluid flesh shifts with every bloodrage.",
            "Dodge, Fleet, Improved Initiative, Lightning Reflexes, Mobility, Run, Spring Attack",
            mapOf(7 to "enlarge_person", 10 to "alter_self", 13 to "gaseous_form", 16 to "elemental_body_i"),
            listOf(
                p("morphic_weaponry", "Morphic Weaponry", 1, "Grow natural weapons (bite/claws) while bloodraging."),
                p("shifting_form", "Shifting Form", 4, "Alter self while bloodraging."),
                p("elastic_flesh", "Elastic Flesh", 8, "50% fortification and +2 Escape Artist while bloodraging."),
                p("adaptive_anatomy", "Adaptive Anatomy", 12, "Gain energy resistance 10 of choice when entering bloodrage."),
                p("greater_shifting", "Greater Shifting", 16, "Beast shape II or monstrous physique II while bloodraging."),
                p("perfect_mimic", "Perfect Mimic", 20, "Constant: change shape at will (alter self); immune to polymorph.", whileBloodraging = false),
            ),
        ),
        bl(
            "sphinx", "Sphinx",
            "Riddles and desert majesty sharpen mind and claw.",
            "Combat Casting, Improved Initiative, Iron Will, Power Attack, Skill Focus (Knowledge any), Spell Focus (enchantment), Weapon Focus",
            mapOf(7 to "comprehend_languages", 10 to "touch_of_idiocy", 13 to "heroism", 16 to "confusion"),
            listOf(
                p("riddle_me_this", "Riddle Me This", 1, "As swift, force Will save or foe is fascinated 1 round."),
                p("claws_of_the_sphinx", "Claws of the Sphinx", 4, "Two claws 1d6 while bloodraging."),
                p("roar", "Roar", 8, "Cone of sound: shaken or panicked (Will)."),
                p("desert_endurance", "Desert Endurance", 12, "Endure elements; fatigue immunity while bloodraging."),
                p("greater_riddle", "Greater Riddle", 16, "Confusion on failed riddle save."),
                p("androsphinx", "Androsphinx", 20, "Constant: roar 3/day; +4 Int; immune to confusion.", whileBloodraging = false),
            ),
        ),
        bl(
            "undead", "Undead",
            "Grave-tainted blood turns rage into cold hunger.",
            "Diehard, Endurance, Great Fortitude, Improved Initiative, Iron Will, Toughness, Weapon Focus",
            mapOf(7 to "chill_touch", 10 to "false_life", 13 to "vampiric_touch", 16 to "enervation"),
            listOf(
                p("frightful_strikes", "Frightful Strikes", 1, "Critical hits shake target 1d4 rounds (Will negates)."),
                p("ghost_strike", "Ghost Strike", 4, "Attacks hit incorporeal as though ghost touch while bloodraging."),
                p(
                    "deaths_gift", "Death's Gift", 8,
                    "Cold resistance 10 and DR 5/— vs nonlethal while bloodraging. The DR-vs-nonlethal clause " +
                        "isn't modeled (only regular DR bypass types are supported); resistance is.",
                    modifiers = listOf(StatModifier(StatTarget.RESISTANCE_COLD, 10)),
                ),
                p("frightful_roar", "Frightful Roar", 12, "AoE fear while bloodraging 1/day."),
                p("undead_resistance", "Undead Resistance", 16, "Immune to mind-affecting, paralysis, sleep while bloodraging."),
                p("one_of_us", "One of Us", 20, "Constant: undead immunities (partial); negative energy heals you.", whileBloodraging = false),
            ),
        ),
        bl(
            "verdant", "Verdant",
            "Green blood roots you to living forests.",
            "Endurance, Great Fortitude, Improved Grapple, Power Attack, Skill Focus (Knowledge nature), Toughness, Weapon Focus",
            mapOf(7 to "entangle", 10 to "barkskin", 13 to "plant_growth", 16 to "command_plants"),
            listOf(
                p("photosynthetic", "Photosynthetic", 1, "Fast healing 1 in bright light while bloodraging."),
                p("rooted", "Rooted", 4, "+4 CMD vs bull rush/trip/reposition while bloodraging."),
                p("thorned", "Thorned", 8, "Natural armor +2; melee attackers take 1d6 piercing."),
                p("verdant_growth", "Verdant Growth", 12, "Enlarge person when entering bloodrage."),
                p("plant_empathy", "Plant Empathy", 16, "Speak with plants; charm plant creatures while bloodraging."),
                p(
                    "green_apotheosis", "Green Apotheosis", 20,
                    "Constant: plant traits (partial); DR 10/slashing.",
                    modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "slashing")),
                    whileBloodraging = false,
                ),
            ),
        ),
        bl(
            "vestige", "Vestige",
            "Echoes of forgotten heroes fuel your bloodrage.",
            "Diehard, Endurance, Improved Initiative, Iron Will, Lightning Reflexes, Power Attack, Toughness",
            mapOf(7 to "true_strike", 10 to "false_life", 13 to "haste", 16 to "death_ward"),
            listOf(
                p("ancestral_weapon", "Ancestral Weapon", 1, "Summon a spectral weapon while bloodraging."),
                p("echoes_of_greatness", "Echoes of Greatness", 4, "+1 competence to attack and damage while bloodraging (scales)."),
                p("spirit_shield", "Spirit Shield", 8, "+2 deflection AC while bloodraging."),
                p("heroic_echo", "Heroic Echo", 12, "Share bloodrage morale bonuses with one ally within 30 ft."),
                p("unbroken_will", "Unbroken Will", 16, "Roll Will saves twice while bloodraging."),
                p("immortal_legacy", "Immortal Legacy", 20, "Constant: immune to death effects and energy drain; true seeing 1/day.", whileBloodraging = false),
            ),
        ),
    )

    fun powerFeatureId(bloodlineKey: String, powerKey: String) =
        "bloodrager_${bloodlineKey}_$powerKey"

    /** Bonus feat ids for a single bloodline key. */
    fun bonusFeatIdsForBloodline(bloodlineKey: String): Set<String> =
        specs.firstOrNull { it.key == bloodlineKey }?.bonusFeatIds?.toSet().orEmpty()

    /**
     * Allowed bloodline bonus feat ids for a character: primary bloodline list, or the union of
     * primary + secondary for crossblooded ragers.
     */
    fun bonusFeatIdsFor(character: com.grimlore.app.model.Character): Set<String> {
        val primary = character.levels
            .flatMap { it.selections[BLOODLINE_SELECTION].orEmpty().keys }
            .firstOrNull()
            ?.let { bloodlineKeyFromOptionId(it) }
        val secondary = character.levels
            .flatMap {
                it.selections[com.grimlore.app.engine.BloodragerArchetypeEngine.CROSSBLOODED_SECOND_BLOODLINE]
                    .orEmpty().keys
            }
            .firstOrNull()
            ?.let { bloodlineKeyFromOptionId(it) }
        val keys = buildList {
            primary?.let { add(it) }
            if (
                secondary != null &&
                character.levels.any {
                    com.grimlore.app.engine.BloodragerArchetypeEngine.CROSSBLOODED_ID in it.archetypeIds
                }
            ) {
                add(secondary)
            }
        }
        return keys.flatMap { bonusFeatIdsForBloodline(it) }.toSet()
    }

    val bloodlineOptions: List<SelectableOptionDef> = specs.map { spec ->
        SelectableOptionDef(
            id = "bloodrager_bloodline_${spec.key}",
            poolId = BLOODLINE_POOL,
            name = spec.name,
            description = buildString {
                append(spec.summary)
                append(" Bonus feats: ")
                append(spec.bonusFeats)
                append('.')
                append(" Bonus spells: ")
                append(
                    spec.bonusSpells.entries.sortedBy { it.key }
                        .joinToString("; ") { (lvl, spell) -> "${spell.replace('_', ' ')} (${lvl}th)" },
                )
                append('.')
            },
            grantedSpellsByLevel = spec.bonusSpells,
            prerequisites = listOf(Prerequisite.HasClassLevel("bloodrager", 1)),
        )
    }

    val dragonTypeOptions: List<SelectableOptionDef> = listOf(
        "black" to "Acid (60-ft line)",
        "blue" to "Electricity (60-ft line)",
        "green" to "Acid (30-ft cone)",
        "red" to "Fire (30-ft cone)",
        "white" to "Cold (30-ft cone)",
        "brass" to "Fire (60-ft line)",
        "bronze" to "Electricity (60-ft line)",
        "copper" to "Acid (60-ft line)",
        "gold" to "Fire (30-ft cone)",
        "silver" to "Cold (30-ft cone)",
    ).map { (type, energy) ->
        SelectableOptionDef(
            id = "bloodrager_dragon_$type",
            poolId = DRAGON_TYPE_POOL,
            name = type.replaceFirstChar(Char::uppercase),
            description = "Draconic bloodline dragon type: $type. Energy/breath: $energy.",
            parentOptionId = "bloodrager_bloodline_draconic",
        )
    }

    val elementalTypeOptions: List<SelectableOptionDef> = listOf(
        "air" to "Electricity; fly speed while bloodraging",
        "earth" to "Acid; burrow/tremorsense traits",
        "fire" to "Fire; increased land speed",
        "water" to "Cold; swim speed",
    ).map { (type, note) ->
        SelectableOptionDef(
            id = "bloodrager_elemental_$type",
            poolId = ELEMENTAL_TYPE_POOL,
            name = type.replaceFirstChar(Char::uppercase),
            description = "Elemental bloodline type: $type. $note.",
            parentOptionId = "bloodrager_bloodline_elemental",
        )
    }

    /** Optional toggle effects granted with specific powers (player activates on the sheet). */
    private val powerGrantedEffects: Map<String, Set<String>> = mapOf(
        powerFeatureId("abyssal", "demonic_bulk") to setOf("bloodrager_demonic_bulk"),
        powerFeatureId("abyssal", "demonic_aura") to setOf("bloodrager_demonic_aura"),
        powerFeatureId("arcane", "arcane_bloodrage") to setOf("bloodrager_arcane_blur"),
        powerFeatureId("arcane", "greater_arcane_bloodrage") to setOf(
            "bloodrager_arcane_haste", "bloodrager_arcane_displacement",
        ),
        powerFeatureId("draconic", "dragon_wings") to setOf("bloodrager_dragon_wings"),
        powerFeatureId("celestial", "wings_of_heaven") to setOf("bloodrager_celestial_wings"),
        powerFeatureId("infernal", "dark_wings") to setOf("bloodrager_infernal_wings"),
        powerFeatureId("phoenix", "fiery_wings") to setOf("bloodrager_phoenix_wings"),
        powerFeatureId("salamander", "body_of_flame") to setOf("bloodrager_fire_shield_warm"),
        // Energy type is a player choice (dragon type / element / "of choice") that a single
        // StatModifier can't branch on - list every variant and let the player activate the one
        // matching their actual selection.
        powerFeatureId("draconic", "draconic_resistance") to setOf(
            "bloodrager_draconic_resistance_acid", "bloodrager_draconic_resistance_cold",
            "bloodrager_draconic_resistance_electricity", "bloodrager_draconic_resistance_fire",
        ),
        powerFeatureId("elemental", "elemental_resistance") to setOf(
            "bloodrager_elemental_resistance_acid", "bloodrager_elemental_resistance_cold",
            "bloodrager_elemental_resistance_electricity", "bloodrager_elemental_resistance_fire",
        ),
        powerFeatureId("shapechanger", "adaptive_anatomy") to setOf(
            "bloodrager_adaptive_anatomy_acid", "bloodrager_adaptive_anatomy_cold",
            "bloodrager_adaptive_anatomy_electricity", "bloodrager_adaptive_anatomy_fire",
            "bloodrager_adaptive_anatomy_sonic",
        ),
    )

    val powerFeatures: List<ClassFeatureDef> = specs.flatMap { spec ->
        spec.powers.map { power ->
            val id = powerFeatureId(spec.key, power.key)
            ClassFeatureDef(
                id = id,
                name = "${spec.name}: ${power.name}",
                description = "Bloodline power (bloodrager ${power.level}${ordinal(power.level)}). " +
                    (if (power.whileBloodraging) "While bloodraging: " else "Constant: ") +
                    power.description +
                    " [Mechanics: BloodragerBloodlineEngine applies sheet modifiers, natural attacks, " +
                    "and resource pools where numeric.]",
                modifiers = if (!power.whileBloodraging) power.modifiers else emptyList(),
                grantedEffectIds = powerGrantedEffects[id].orEmpty(),
            )
        }
    }

    /** Powers whose modifiers apply while bloodraging (engine merges when bloodrage active). */
    fun bloodragingPowerModifiers(
        bloodlineKey: String,
        bloodragerLevel: Int,
    ): List<StatModifier> = specs.firstOrNull { it.key == bloodlineKey }?.powers
        ?.filter { it.whileBloodraging && it.level <= bloodragerLevel }
        ?.flatMap { it.modifiers }
        .orEmpty()

    fun powerIdsFor(bloodlineKey: String, bloodragerLevel: Int): List<String> =
        specs.firstOrNull { it.key == bloodlineKey }?.powers
            ?.filter { it.level <= bloodragerLevel }
            ?.map { powerFeatureId(bloodlineKey, it.key) }
            .orEmpty()

    fun bloodlineKeyFromOptionId(optionId: String): String? =
        optionId.removePrefix("bloodrager_bloodline_").takeIf { optionId.startsWith("bloodrager_bloodline_") }

    /**
     * Extract the power tier (1/4/8/12/16/20) from a feature id like
     * `bloodrager_abyssal_claws` by looking up the matching PowerSpec.
     */
    fun powerLevelFromFeatureId(featureId: String): Int? {
        if (!featureId.startsWith("bloodrager_")) return null
        specs.forEach { spec ->
            spec.powers.forEach { power ->
                if (powerFeatureId(spec.key, power.key) == featureId) return power.level
            }
        }
        return null
    }

    /** Whether a power at [powerLevel] is available for [bloodlineKey] given suppressions. */
    fun powerAvailable(bloodlineKey: String, powerLevel: Int, suppressedLevels: Set<Int>): Boolean =
        powerLevel !in suppressedLevels &&
            specs.any { it.key == bloodlineKey && it.powers.any { p -> p.level == powerLevel } }

    private fun ordinal(n: Int) = when (n) {
        1 -> "st"
        2 -> "nd"
        3 -> "rd"
        else -> "th"
    }

    val allSelectableOptions: List<SelectableOptionDef> =
        bloodlineOptions + dragonTypeOptions + elementalTypeOptions
}

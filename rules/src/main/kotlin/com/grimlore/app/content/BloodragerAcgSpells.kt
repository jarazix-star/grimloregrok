package com.grimlore.app.content

import com.grimlore.app.model.SpellDef
import com.grimlore.app.model.SpellSchool

/**
 * Spells on the bloodrager class list that were missing from [CoreSpells], authored for Grimlore.
 *
 * Primary sources (Paizo, d20pfsrd bloodrager list):
 * - Advanced Class Guide (PZO1129 / ACG)
 * - Ultimate Magic, Ultimate Combat, Advanced Player's Guide, and related Paizo companions
 *   that contribute official bloodrager list entries
 *
 * Descriptions are compact mechanical summaries suitable for sheet/rules display.
 * Each entry includes `bloodrager` in [SpellDef.levelsByClass]; other class levels are included
 * when the spell is shared (for picker/prereq consistency).
 */
object BloodragerAcgSpells {
    private fun br(
        id: String,
        name: String,
        school: SpellSchool,
        bloodragerLevel: Int,
        otherLevels: Map<String, Int> = emptyMap(),
        range: String,
        duration: String,
        savingThrow: String = "none",
        spellResistance: String = "no",
        subschools: Set<String> = emptySet(),
        descriptors: Set<String> = emptySet(),
        castingTime: String = "1 standard action",
        description: String,
    ) = SpellDef(
        id = id,
        name = name,
        school = school,
        subschools = subschools,
        descriptors = descriptors,
        levelsByClass = otherLevels + ("bloodrager" to bloodragerLevel),
        castingTime = castingTime,
        range = range,
        duration = duration,
        savingThrow = savingThrow,
        spellResistance = spellResistance,
        description = description,
    )

    // -------------------------------------------------------------------------
    // 1st level
    // -------------------------------------------------------------------------

    private val level1 = listOf(
        br(
            "blade_lash", "Blade Lash", SpellSchool.TRANSMUTATION, 1,
            mapOf("magus" to 1),
            "close (25 ft. + 5 ft./2 levels)", "instantaneous",
            description = "Your weapon extends like a whip for one attack: make a melee attack with +5 ft reach " +
                "that can trip without provoking; the weapon returns after the attack.",
        ),
        br(
            "blurred_movement", "Blurred Movement", SpellSchool.ILLUSION, 1,
            mapOf("alchemist" to 1, "bard" to 1, "magus" to 1, "sorcerer" to 1, "summoner" to 1, "witch" to 1, "wizard" to 1),
            "personal", "1 min./level",
            subschools = setOf("glamer"),
            description = "As blur (20% miss chance), but only while you have moved at least 10 feet since the start " +
                "of your last turn.",
        ),
        br(
            "corrosive_touch", "Corrosive Touch", SpellSchool.CONJURATION, 1,
            mapOf("magus" to 1, "sorcerer" to 1, "summoner" to 1, "witch" to 1, "wizard" to 1),
            "touch", "instantaneous",
            descriptors = setOf("acid"),
            description = "Melee touch deals 1d4 acid damage/level (max 5d4).",
        ),
        br(
            "ear_piercing_scream", "Ear-Piercing Scream", SpellSchool.EVOCATION, 1,
            mapOf("bard" to 1, "inquisitor" to 1, "sorcerer" to 1, "witch" to 1, "wizard" to 1),
            "close (25 ft. + 5 ft./2 levels)", "instantaneous; see text",
            "Fortitude partial", "yes",
            descriptors = setOf("sonic"),
            description = "Target takes 1d6 sonic/2 levels (max 5d6) and is dazed 1 round; Fort halves and negates daze.",
        ),
        br(
            "expeditious_excavation", "Expeditious Excavation", SpellSchool.TRANSMUTATION, 1,
            mapOf("druid" to 1, "sorcerer" to 1, "wizard" to 1),
            "close (25 ft. + 5 ft./2 levels)", "instantaneous",
            description = "Move earth: create a 5-ft cube pit or fill/clear loose earth/sand/mud in a 5-ft cube.",
        ),
        br(
            "flare_burst", "Flare Burst", SpellSchool.EVOCATION, 1,
            mapOf("bard" to 1, "druid" to 1, "sorcerer" to 1, "wizard" to 1),
            "close (25 ft. + 5 ft./2 levels)", "instantaneous",
            "Fortitude negates", "yes",
            descriptors = setOf("light"),
            description = "As flare, but all creatures in a 10-ft-radius burst are dazzled on a failed save.",
        ),
        br(
            "frostbite", "Frostbite", SpellSchool.TRANSMUTATION, 1,
            mapOf("druid" to 1, "magus" to 1, "shaman" to 1, "witch" to 1),
            "touch", "instantaneous",
            descriptors = setOf("cold"),
            description = "Melee touch deals 1d6 nonlethal cold +1/level and fatigues the target (no save).",
        ),
        br(
            "hydraulic_push", "Hydraulic Push", SpellSchool.EVOCATION, 1,
            mapOf("druid" to 1, "magus" to 1, "shaman" to 1, "sorcerer" to 1, "wizard" to 1),
            "close (25 ft. + 5 ft./2 levels)", "instantaneous",
            descriptors = setOf("water"),
            description = "Wave of water bull rushes one target (use CL + casting ability for CMB).",
        ),
        br(
            "icicle_dagger", "Icicle Dagger", SpellSchool.CONJURATION, 1,
            mapOf("sorcerer" to 1, "summoner" to 1, "witch" to 1, "wizard" to 1),
            "0 ft.", "1 min./level",
            descriptors = setOf("cold"),
            description = "Create a masterwork ice dagger (+1 cold damage). Melts after duration.",
        ),
        br(
            "line_in_the_sand", "Line in the Sand", SpellSchool.ABJURATION, 1,
            mapOf("inquisitor" to 1, "magus" to 1, "sorcerer" to 1, "wizard" to 1),
            "5 ft.", "1 round/level",
            description = "While in the area, gain +1 AoO/round extra for every 5 caster levels (min +1), " +
                "usable against foes that provoke in that area.",
        ),
        br(
            "long_arm", "Long Arm", SpellSchool.TRANSMUTATION, 1,
            mapOf("alchemist" to 1, "magus" to 1, "sorcerer" to 1, "summoner" to 1, "witch" to 1, "wizard" to 1),
            "personal", "1 min./level",
            description = "Your arms lengthen: +5 ft reach with melee weapons and unarmed strikes.",
        ),
        br(
            "mirror_strike", "Mirror Strike", SpellSchool.TRANSMUTATION, 1,
            mapOf("magus" to 1, "sorcerer" to 1, "wizard" to 1),
            "personal", "see text",
            description = "On your next single melee attack before end of next turn, if you hit, deal damage to " +
                "another creature adjacent to you as if hit by the same attack (separate attack roll).",
        ),
        br(
            "phantom_blood", "Phantom Blood", SpellSchool.NECROMANCY, 1,
            mapOf("alchemist" to 1, "magus" to 1, "sorcerer" to 1, "witch" to 1, "wizard" to 1),
            "personal", "10 min./level",
            description = "If Con damage or drain would reduce you below 1 Con or kill you, gain temporary HP equal " +
                "to your CL (max 10) and ignore that Con loss until the temp HP are gone.",
        ),
        br(
            "ray_of_sickening", "Ray of Sickening", SpellSchool.NECROMANCY, 1,
            mapOf("druid" to 1, "sorcerer" to 1, "witch" to 1, "wizard" to 1),
            "close (25 ft. + 5 ft./2 levels)", "1 min./level",
            "Fortitude negates", "yes",
            description = "Ranged touch: target is sickened for duration.",
        ),
        br(
            "returning_weapon", "Returning Weapon", SpellSchool.TRANSMUTATION, 1,
            mapOf("bard" to 2, "cleric" to 2, "inquisitor" to 1, "magus" to 1, "ranger" to 1, "sorcerer" to 2, "witch" to 2, "wizard" to 2),
            "close (25 ft. + 5 ft./2 levels)", "1 min./level",
            description = "One thrown weapon gains the returning special ability for the duration.",
        ),
        br(
            "shadow_weapon", "Shadow Weapon", SpellSchool.ILLUSION, 1,
            mapOf("sorcerer" to 1, "witch" to 1, "wizard" to 1),
            "0 ft.", "1 min./level",
            subschools = setOf("shadow"),
            descriptors = setOf("shadow"),
            description = "Create a quasi-real masterwork melee weapon of a type you are proficient with. " +
                "Deals normal damage to believers; 20% real vs disbelief.",
        ),
        br(
            "shock_shield", "Shock Shield", SpellSchool.ABJURATION, 1,
            mapOf("alchemist" to 1, "magus" to 1, "sorcerer" to 1, "wizard" to 1),
            "personal", "1 min./level (D)",
            descriptors = setOf("electricity", "force"),
            description = "+2 shield bonus to AC. As immediate when dismissed or ending, deal 1d6 electricity to " +
                "adjacent creatures (Ref half).",
        ),
        br(
            "stone_fist", "Stone Fist", SpellSchool.TRANSMUTATION, 1,
            mapOf("alchemist" to 1, "druid" to 1, "sorcerer" to 1, "wizard" to 1),
            "personal", "1 min./level (D)",
            description = "Hands become rocky: unarmed strikes deal 1d6 bludgeoning (1d4 Small) and ignore " +
                "hardness 0â€“8; count as armed.",
        ),
        br(
            "thunderstomp", "Thunder Stomp", SpellSchool.EVOCATION, 1,
            mapOf("druid" to 1, "magus" to 1, "ranger" to 1, "sorcerer" to 1, "witch" to 1, "wizard" to 1),
            "close (25 ft. + 5 ft./2 levels)", "instantaneous",
            description = "Stomp creates a shockwave trip attempt against one creature (use CL + casting ability as CMB).",
        ),
        br(
            "touch_of_combustion", "Touch of Combustion", SpellSchool.EVOCATION, 1,
            mapOf("druid" to 1, "sorcerer" to 1, "witch" to 1, "wizard" to 1),
            "touch", "instantaneous",
            "Reflex negates; see text", "yes",
            descriptors = setOf("fire"),
            description = "Melee touch: target catches fire (1d6 fire/round) until extinguished; Ref ends.",
        ),
        br(
            "touch_of_gracelessness", "Touch of Gracelessness", SpellSchool.TRANSMUTATION, 1,
            mapOf("bard" to 1, "sorcerer" to 1, "wizard" to 1),
            "touch", "1 round/level",
            "Fortitude partial", "yes",
            description = "Melee touch: âˆ’1d6 Dex (min 1) and âˆ’1 attack for duration; Fort halves penalty.",
        ),
        br(
            "unerring_weapon", "Unerring Weapon", SpellSchool.TRANSMUTATION, 1,
            mapOf("inquisitor" to 1, "magus" to 1, "sorcerer" to 1, "witch" to 1, "wizard" to 1),
            "close (25 ft. + 5 ft./2 levels)", "1 round/level",
            description = "Weapon ignores miss chance from concealment (not total concealment) for duration.",
        ),
        br(
            "warding_weapon", "Warding Weapon", SpellSchool.ABJURATION, 1,
            mapOf("magus" to 1, "sorcerer" to 1, "summoner" to 1, "wizard" to 1),
            "personal", "1 round/level",
            description = "While wielding a melee weapon, gain +1 shield bonus to AC and may use the weapon for " +
                "shield bashâ€“like blocking; ends if you no longer wield it.",
        ),
        br(
            "break", "Break", SpellSchool.TRANSMUTATION, 1,
            mapOf("sorcerer" to 1, "witch" to 1, "wizard" to 1),
            "close (25 ft. + 5 ft./2 levels)", "instantaneous",
            "Fortitude negates (object)", "yes (object)",
            description = "One Medium or smaller object gains the broken condition (or is destroyed if already broken).",
        ),
        br(
            "snowball", "Snowball", SpellSchool.CONJURATION, 1,
            mapOf("druid" to 1, "magus" to 1, "sorcerer" to 1, "summoner" to 1, "witch" to 1, "wizard" to 1),
            "close (25 ft. + 5 ft./2 levels)", "instantaneous",
            "Fortitude partial", "no",
            descriptors = setOf("cold", "water"),
            description = "Ranged touch: 1d6 cold/level (max 5d6); Fort or staggered 1 round.",
        ),
        br(
            "hydraulic_torrent", "Hydraulic Torrent", SpellSchool.EVOCATION, 1,
            mapOf("druid" to 3, "magus" to 3, "sorcerer" to 3, "wizard" to 3),
            "60 ft. line", "instantaneous",
            descriptors = setOf("water"),
            description = "Line of water bull rushes creatures in a 60-ft line (CL + casting ability as CMB).",
        ),
        br(
            "stone_shield", "Stone Shield", SpellSchool.CONJURATION, 1,
            mapOf("cleric" to 1, "druid" to 1, "sorcerer" to 1, "wizard" to 1),
            "0 ft.", "1 round",
            description = "Immediate: stone barrier grants +4 cover AC vs one attack, then crumbles.",
        ),
        br(
            "touch_of_the_sea", "Touch of the Sea", SpellSchool.TRANSMUTATION, 1,
            mapOf("alchemist" to 1, "druid" to 1, "sorcerer" to 1, "wizard" to 1),
            "touch", "1 min./level",
            description = "Target gains swim speed 30 ft and +8 Swim.",
        ),
        br(
            "marids_mastery", "Marid's Mastery", SpellSchool.TRANSMUTATION, 1,
            mapOf("cleric" to 1, "druid" to 1, "sorcerer" to 1, "wizard" to 1),
            "touch", "1 min./level",
            description = "If you and foe both touch water: +1 attack/damage; if neither does: âˆ’4 attack/damage.",
        ),
        br(
            "mudball", "Mudball", SpellSchool.CONJURATION, 1,
            mapOf("druid" to 1, "sorcerer" to 1, "witch" to 1, "wizard" to 1),
            "close (25 ft. + 5 ft./2 levels)", "instantaneous",
            "Reflex negates", "no",
            description = "Ranged touch blinds target with mud until it spends a standard action wiping it off.",
        ),
        br(
            "infernal_healing", "Infernal Healing", SpellSchool.CONJURATION, 1,
            mapOf("cleric" to 1, "magus" to 1, "witch" to 1, "wizard" to 1),
            "touch", "1 min.",
            descriptors = setOf("evil"),
            description = "Target gains fast healing 1 for 1 minute (evil; detects as evil while active).",
        ),
        br(
            "wave_shield", "Wave Shield", SpellSchool.ABJURATION, 1,
            mapOf("druid" to 1, "sorcerer" to 1, "wizard" to 1),
            "personal", "1 min./level or until discharged",
            descriptors = setOf("water"),
            description = "Immediate when hit: gain +4 shield AC vs that attack; water then soaks you.",
        ),
        br(
            "cheetahs_sprint", "Cheetah's Sprint", SpellSchool.TRANSMUTATION, 1,
            mapOf("druid" to 1, "ranger" to 1),
            "personal", "1 round",
            description = "Swift action: for 1 round your base speed is quintupled for one move, charge, or run.",
        ),
        br(
            "barbed_chains", "Barbed Chains", SpellSchool.CONJURATION, 1,
            mapOf("antipaladin" to 1, "cleric" to 1, "inquisitor" to 1, "summoner" to 1),
            "close (25 ft. + 5 ft./2 levels)", "instantaneous",
            "see text", "no",
            description = "Conjure barbed chains that attack one foe (CL attack); hit deals 1d6 and shaken 1d3 rounds.",
        ),
        br(
            "bloodbath", "Bloodbath", SpellSchool.NECROMANCY, 1,
            mapOf("antipaladin" to 1, "inquisitor" to 1, "witch" to 1, "wizard" to 1),
            "close (25 ft. + 5 ft./2 levels)", "1 round/level",
            "Fortitude negates", "yes",
            description = "You and foes in range take 1d4 bleed each round (Fort ends per creature).",
        ),
    )

    // -------------------------------------------------------------------------
    // 2nd level
    // -------------------------------------------------------------------------

    private val level2 = listOf(
        br(
            "ablative_barrier", "Ablative Barrier", SpellSchool.CONJURATION, 2,
            mapOf("alchemist" to 2, "magus" to 2, "sorcerer" to 2, "summoner" to 2, "wizard" to 2),
            "touch", "1 hour/level or until discharged",
            description = "Target gains DR 5/â€” absorbing up to 5 points of damage per caster level (max 50) before " +
                "the spell ends. Medium or heavy load speed reduction while active.",
        ),
        br(
            "animal_aspect", "Animal Aspect", SpellSchool.TRANSMUTATION, 2,
            mapOf("alchemist" to 2, "druid" to 2, "magus" to 2, "ranger" to 2),
            "personal", "1 min./level",
            description = "Gain one animal aspect (frog, gorilla, monkey, otter, raccoon, raptor, or tree lizard) " +
                "with the listed movement and skill benefits from the spell.",
        ),
        br(
            "blood_armor", "Blood Armor", SpellSchool.TRANSMUTATION, 2,
            mapOf("alchemist" to 2, "sorcerer" to 2, "witch" to 2, "wizard" to 2),
            "personal", "1 min./level",
            description = "When you take piercing or slashing damage, gain +2 natural armor (stacks up to +6) for the duration.",
        ),
        br(
            "bone_fists", "Bone Fists", SpellSchool.NECROMANCY, 2,
            mapOf("cleric" to 2, "druid" to 2, "sorcerer" to 2, "witch" to 2, "wizard" to 2),
            "close (25 ft. + 5 ft./2 levels)", "1 min./level",
            description = "Willing creatures gain +1 natural armor; unarmed strikes deal an extra 1d6 piercing.",
        ),
        br(
            "brow_gasher", "Brow Gasher", SpellSchool.NECROMANCY, 2,
            mapOf("inquisitor" to 2, "magus" to 2, "ranger" to 3, "sorcerer" to 2, "witch" to 2, "wizard" to 2),
            "touch", "1 round/level or until discharged",
            description = "Next hit with the touched weapon causes bleed and stacking vision penalties as blood runs into the eyes.",
        ),
        br(
            "bullet_shield", "Bullet Shield", SpellSchool.ABJURATION, 2,
            mapOf("sorcerer" to 2, "wizard" to 2),
            "touch", "10 min./level",
            description = "+4 deflection bonus to AC against ranged weapons (not rays or siege engines).",
        ),
        br(
            "burning_gaze", "Burning Gaze", SpellSchool.EVOCATION, 2,
            mapOf("druid" to 2, "magus" to 2, "sorcerer" to 2, "witch" to 2, "wizard" to 2),
            "personal", "1 round/level",
            "Fortitude negates", "yes",
            descriptors = setOf("fire"),
            description = "Each round as a standard action, your gaze deals 1d6 fire to one creature within 30 feet.",
        ),
        br(
            "certain_grip", "Certain Grip", SpellSchool.TRANSMUTATION, 2,
            mapOf("alchemist" to 2, "druid" to 2, "magus" to 2, "sorcerer" to 2, "wizard" to 2),
            "touch", "10 min./level",
            description = "+4 Climb and +4 CMD vs disarm and steal; ignore the first effect each round that would make you drop an item.",
        ),
        br(
            "defensive_shock", "Defensive Shock", SpellSchool.EVOCATION, 2,
            mapOf("alchemist" to 2, "magus" to 2, "sorcerer" to 2, "wizard" to 2),
            "personal", "1 min./level or until discharged",
            descriptors = setOf("electricity"),
            description = "When hit by a melee attack, the attacker takes 1d6 electricity per 2 CL (max 6d6). Multiple charges.",
        ),
        br(
            "elemental_touch", "Elemental Touch", SpellSchool.EVOCATION, 2,
            mapOf("alchemist" to 2, "magus" to 2, "sorcerer" to 2, "wizard" to 2),
            "personal", "1 round/level (D)",
            description = "Your touch deals 1d6 energy damage of a chosen type (acid, cold, electricity, or fire) " +
                "and applies the type's secondary effect.",
        ),
        br(
            "extreme_flexibility", "Extreme Flexibility", SpellSchool.TRANSMUTATION, 2,
            mapOf("alchemist" to 2, "sorcerer" to 3, "witch" to 2, "wizard" to 3),
            "personal", "1 min./level",
            description = "+4 Escape Artist and CMD vs grapple; squeeze as if one size smaller.",
        ),
        br(
            "frigid_touch", "Frigid Touch", SpellSchool.EVOCATION, 2,
            mapOf("druid" to 2, "magus" to 2, "sorcerer" to 2, "witch" to 2, "wizard" to 2),
            "touch", "instantaneous",
            descriptors = setOf("cold"),
            description = "Melee touch deals 4d6 cold and staggers the target for 1 round (stunned on a critical hit).",
        ),
        br(
            "ironskin", "Ironskin", SpellSchool.TRANSMUTATION, 2,
            mapOf("alchemist" to 2, "cleric" to 2, "druid" to 2, "ranger" to 2, "sorcerer" to 2, "wizard" to 2),
            "personal", "1 min./level",
            description = "Gain DR 5/adamantine (DR 10/adamantine at CL 10+), absorbing 10 points per CL (max 150).",
        ),
        br(
            "molten_orb", "Molten Orb", SpellSchool.EVOCATION, 2,
            mapOf("magus" to 2, "sorcerer" to 2, "wizard" to 2),
            "close (25 ft. + 5 ft./2 levels)", "instantaneous",
            "Reflex half; see text", "yes",
            descriptors = setOf("fire"),
            description = "Thrown orb deals 2d6 fire + 1d6 per 2 CL to primary target; splash fire damages adjacent creatures.",
        ),
        br(
            "pilfering_hand", "Pilfering Hand", SpellSchool.EVOCATION, 2,
            mapOf("bard" to 2, "magus" to 2, "sorcerer" to 2, "wizard" to 2),
            "close (25 ft. + 5 ft./2 levels)", "concentration or instantaneous",
            description = "Invisible force hand disarms a foe or retrieves an unattended object (maneuver: CL + casting ability).",
        ),
        br(
            "slipstream", "Slipstream", SpellSchool.CONJURATION, 2,
            mapOf("druid" to 2, "ranger" to 2, "sorcerer" to 2, "wizard" to 2),
            "touch", "10 min./level (D)",
            descriptors = setOf("water"),
            description = "+10 ft land speed and ignore difficult terrain from mud/water; +20 ft swim speed.",
        ),
        br(
            "boiling_blood", "Boiling Blood", SpellSchool.TRANSMUTATION, 2,
            mapOf("bard" to 2, "cleric" to 2, "sorcerer" to 2, "witch" to 2, "wizard" to 2),
            "medium (100 ft. + 10 ft./level)", "concentration + 1 round/level",
            "Fortitude negates", "yes",
            descriptors = setOf("fire"),
            description = "Living creature takes 1d6 fire/round; orcs and half-orcs may instead enter a rage-like fury.",
        ),
        br(
            "fire_breath", "Fire Breath", SpellSchool.EVOCATION, 2,
            mapOf("alchemist" to 2, "magus" to 2, "sorcerer" to 2, "wizard" to 2),
            "15 ft.", "1 round/level or until discharged",
            "Reflex half", "yes",
            descriptors = setOf("fire"),
            description = "Up to three times during the duration, breathe a 15-ft cone of fire dealing 4d6 (Ref half).",
        ),
        br(
            "force_sword", "Force Sword", SpellSchool.EVOCATION, 2,
            mapOf("magus" to 2, "sorcerer" to 2, "wizard" to 2),
            "0 ft.", "1 min./level",
            descriptors = setOf("force"),
            description = "Create a +1 longsword of pure force that you can wield as a longsword.",
        ),
        br(
            "adhesive_blood", "Adhesive Blood", SpellSchool.TRANSMUTATION, 2,
            mapOf("alchemist" to 2, "sorcerer" to 3, "witch" to 3, "wizard" to 3),
            "personal", "1 min./level",
            description = "When you take piercing or slashing damage, the attacker must succeed at a Reflex save or become entangled.",
        ),
        br(
            "blood_blaze", "Blood Blaze", SpellSchool.TRANSMUTATION, 2,
            mapOf("alchemist" to 2, "antipaladin" to 1, "magus" to 2, "sorcerer" to 2, "witch" to 2, "wizard" to 2),
            "touch", "1 round/level",
            descriptors = setOf("fire"),
            description = "When the target takes piercing or slashing damage, adjacent creatures take 1d6 fire damage.",
        ),
        br(
            "dust_of_twilight", "Dust of Twilight", SpellSchool.CONJURATION, 2,
            mapOf("bard" to 2, "sorcerer" to 2, "witch" to 2, "wizard" to 2),
            "medium (100 ft. + 10 ft./level)", "instantaneous",
            "Fortitude negates (fatigue only)", "no",
            descriptors = setOf("darkness"),
            description = "10-ft burst of dark dust extinguishes mundane lights and fatigues creatures (Fort negates fatigue).",
        ),
        br(
            "disfiguring_touch", "Disfiguring Touch", SpellSchool.TRANSMUTATION, 2,
            mapOf("sorcerer" to 2, "witch" to 2, "wizard" to 2),
            "touch", "1 day/level",
            "Fortitude negates", "yes",
            description = "Melee touch: âˆ’2 on Charisma checks and skill checks, and âˆ’2 to one physical ability score of your choice.",
        ),
        br(
            "arcane_disruption", "Arcane Disruption", SpellSchool.ENCHANTMENT, 2,
            mapOf("bard" to 2, "magus" to 2, "sorcerer" to 2, "witch" to 2, "wizard" to 2),
            "close (25 ft. + 5 ft./2 levels)", "1 round/level",
            "Will negates", "yes",
            descriptors = setOf("curse", "mind-affecting"),
            description = "Target must succeed at a concentration check (DC 15 + twice spell level) to cast spells or use SLAs.",
        ),
        br(
            "sonic_scream", "Sonic Scream", SpellSchool.EVOCATION, 2,
            mapOf("bard" to 2, "sorcerer" to 2, "witch" to 2, "wizard" to 2),
            "15 ft.", "1 round/level or until discharged",
            "Reflex half", "yes",
            descriptors = setOf("sonic"),
            description = "Up to three 15-ft cones of sonic energy, each dealing 4d4 sonic (Ref half).",
        ),
        br(
            "delay_pain", "Delay Pain", SpellSchool.ENCHANTMENT, 2,
            mapOf("bard" to 2, "cleric" to 2, "inquisitor" to 2, "mesmerist" to 2, "psychic" to 2, "witch" to 2),
            "close (25 ft. + 5 ft./2 levels)", "1 hour/level",
            "Will negates (harmless)", "yes (harmless)",
            descriptors = setOf("mind-affecting"),
            description = "Target ignores pain effects and the sickened/nauseated conditions from pain for the duration; they apply after.",
        ),
        br(
            "gusting_sphere", "Gusting Sphere", SpellSchool.EVOCATION, 2,
            mapOf("druid" to 2, "magus" to 2, "sorcerer" to 2, "wizard" to 2),
            "medium (100 ft. + 10 ft./level)", "1 round/level",
            "Fortitude negates (see text)", "yes",
            descriptors = setOf("air"),
            description = "5-ft sphere of wind bull rushes and knocks creatures prone; you direct it each round.",
        ),
        br(
            "reloading_hands", "Reloading Hands", SpellSchool.TRANSMUTATION, 2,
            mapOf("ranger" to 2, "sorcerer" to 2, "witch" to 2, "wizard" to 2),
            "touch", "1 round/level",
            description = "Target reloads light crossbows or one-handed firearms as a free action once per round.",
        ),
        br(
            "stone_call", "Stone Call", SpellSchool.CONJURATION, 2,
            mapOf("druid" to 2, "magus" to 2, "ranger" to 2, "sorcerer" to 2, "wizard" to 2),
            "medium (100 ft. + 10 ft./level)", "1 round/level",
            description = "40-ft-radius area becomes difficult terrain and deals 2d6 bludgeoning to creatures as stones rain down.",
        ),
        br(
            "tactical_acumen", "Tactical Acumen", SpellSchool.ENCHANTMENT, 2,
            mapOf("bard" to 2, "inquisitor" to 2, "magus" to 2, "sorcerer" to 2, "wizard" to 2),
            "30 ft.", "1 round/level",
            "Will negates (harmless)", "yes (harmless)",
            descriptors = setOf("mind-affecting"),
            description = "Allies gain +1 attack when flanking and +1 AC vs attacks of opportunity when moving through threatened squares (scales at higher CL).",
        ),
    )

    // -------------------------------------------------------------------------
    // 3rd level
    // -------------------------------------------------------------------------

    private val level3 = listOf(
        br(
            "aqueous_orb", "Aqueous Orb", SpellSchool.CONJURATION, 3,
            mapOf("druid" to 3, "magus" to 3, "sorcerer" to 3, "summoner" to 3, "wizard" to 3),
            "medium (100 ft. + 10 ft./level)", "1 round/level",
            "Reflex negates", "no",
            descriptors = setOf("water"),
            description = "10-ft sphere of water rolls over creatures, engulfing and drowning those that fail saves.",
        ),
        br(
            "burst_of_speed", "Burst of Speed", SpellSchool.TRANSMUTATION, 3,
            mapOf("alchemist" to 3, "inquisitor" to 3, "magus" to 3, "ranger" to 3),
            "personal", "1 round",
            castingTime = "1 swift action",
            description = "Swift: +20 ft speed, ignore difficult terrain, and do not provoke for leaving threatened squares this round.",
        ),
        br(
            "chain_of_perdition", "Chain of Perdition", SpellSchool.EVOCATION, 3,
            mapOf("cleric" to 3, "sorcerer" to 3, "wizard" to 3),
            "close (25 ft. + 5 ft./2 levels)", "1 round/level",
            description = "Animate a chain of force to trip, disarm, or dirty trick with your CL + casting ability as CMB.",
        ),
        br(
            "countless_eyes", "Countless Eyes", SpellSchool.TRANSMUTATION, 3,
            mapOf("alchemist" to 3, "inquisitor" to 3, "sorcerer" to 3, "witch" to 3, "wizard" to 3),
            "touch", "1 hour/level",
            description = "Target grows extra eyes: all-around vision, immunity to flanking, +4 Perception.",
        ),
        br(
            "draconic_reservoir", "Draconic Reservoir", SpellSchool.EVOCATION, 3,
            mapOf("alchemist" to 3, "sorcerer" to 3, "wizard" to 3),
            "touch", "10 min./level or until discharged",
            description = "Target gains resistance 10 to one energy type and can store absorbed energy to release as a touch.",
        ),
        br(
            "elemental_aura", "Elemental Aura", SpellSchool.EVOCATION, 3,
            mapOf("alchemist" to 3, "magus" to 3, "sorcerer" to 3, "wizard" to 3),
            "personal", "1 round/level (D)",
            description = "Aura of acid, cold, electricity, or fire damages adjacent creatures and applies a type-based condition.",
        ),
        br(
            "force_punch", "Force Punch", SpellSchool.EVOCATION, 3,
            mapOf("magus" to 3, "sorcerer" to 3, "witch" to 3, "wizard" to 3),
            "touch", "instantaneous",
            descriptors = setOf("force"),
            description = "Melee touch deals 1d4 force/level (max 10d4) and bull rushes the target.",
        ),
        br(
            "hostile_levitation", "Hostile Levitation", SpellSchool.TRANSMUTATION, 3,
            mapOf("sorcerer" to 3, "spiritualist" to 3, "witch" to 3, "wizard" to 3),
            "close (25 ft. + 5 ft./2 levels)", "1 round/level",
            "Will negates", "yes",
            description = "Lift an enemy 1â€“30 ft into the air; it cannot move on its own and is unstable if struck.",
        ),
        br(
            "monstrous_physique_i", "Monstrous Physique I", SpellSchool.TRANSMUTATION, 3,
            mapOf("alchemist" to 3, "magus" to 3, "sorcerer" to 3, "wizard" to 3),
            "personal", "1 min./level (D)",
            description = "Assume the form of a Small or Medium humanoid-type monster (as the monstrous physique I table).",
        ),
        br(
            "pain_strike", "Pain Strike", SpellSchool.EVOCATION, 3,
            mapOf("sorcerer" to 3, "witch" to 3, "wizard" to 3),
            "close (25 ft. + 5 ft./2 levels)", "1 round/level",
            "Fortitude partial", "yes",
            descriptors = setOf("evil", "pain"),
            description = "Target takes 1d6 nonlethal/round and is sickened (Fort negates sickened each round).",
        ),
        br(
            "resinous_skin", "Resinous Skin", SpellSchool.TRANSMUTATION, 3,
            mapOf("alchemist" to 3, "druid" to 3, "sorcerer" to 3, "wizard" to 3),
            "personal", "10 min./level",
            description = "+4 natural armor vs piercing; weapons that hit may stick (disarm/grapple interactions).",
        ),
        br(
            "silver_darts", "Silver Darts", SpellSchool.CONJURATION, 3,
            mapOf("sorcerer" to 3, "witch" to 3, "wizard" to 3),
            "15 ft.", "instantaneous",
            "Reflex half", "no",
            description = "Cone of silver darts deals 1d6 piercing/level (max 10d6); counts as silver.",
        ),
        br(
            "thunderstomp_greater", "Thunder Stomp, Greater", SpellSchool.EVOCATION, 3,
            mapOf("druid" to 3, "magus" to 3, "sorcerer" to 3, "witch" to 3, "wizard" to 3),
            "60 ft. line", "instantaneous",
            description = "Line trip attempt against all creatures in a 60-ft line (CL + casting ability as CMB).",
        ),
        br(
            "versatile_weapon", "Versatile Weapon", SpellSchool.TRANSMUTATION, 3,
            mapOf("bard" to 2, "magus" to 3, "ranger" to 2, "sorcerer" to 3, "witch" to 3, "wizard" to 3),
            "close (25 ft. + 5 ft./2 levels)", "1 min./level",
            description = "Weapon overcomes DR as if magic and silver/cold iron/adamantine (choose based on CL).",
        ),
        br(
            "air_geyser", "Air Geyser", SpellSchool.EVOCATION, 3,
            mapOf("druid" to 3, "magus" to 3, "shaman" to 4, "sorcerer" to 3, "witch" to 3, "wizard" to 3),
            "close (25 ft. + 5 ft./2 levels)", "instantaneous",
            "Reflex partial", "yes",
            descriptors = setOf("air"),
            description = "Blast of air hurls the target upward (dealing falling damage) and may knock it prone.",
        ),
        br(
            "burrow", "Burrow", SpellSchool.TRANSMUTATION, 3,
            mapOf("alchemist" to 3, "druid" to 3, "ranger" to 3, "sorcerer" to 3, "wizard" to 3),
            "touch", "1 min./level",
            description = "Target gains a burrow speed of 15 ft through earth, sand, or mud (not solid rock).",
        ),
        br(
            "earth_tremor", "Earth Tremor", SpellSchool.TRANSMUTATION, 3,
            mapOf("druid" to 3, "magus" to 3, "shaman" to 3, "sorcerer" to 3, "witch" to 3, "wizard" to 3),
            "see text", "instantaneous",
            description = "Shake the ground: trip multiple creatures in a line or area and create difficult terrain.",
        ),
        br(
            "fire_trail", "Fire Trail", SpellSchool.TRANSMUTATION, 3,
            mapOf("alchemist" to 3, "magus" to 3, "sorcerer" to 3, "wizard" to 3),
            "personal", "1 round/level",
            descriptors = setOf("fire"),
            description = "You leave a trail of fire in squares you exit, dealing 1d6+CL fire to creatures that enter.",
        ),
        br(
            "howling_agony", "Howling Agony", SpellSchool.NECROMANCY, 3,
            mapOf("inquisitor" to 2, "sorcerer" to 3, "witch" to 3, "wizard" to 3),
            "close (25 ft. + 5 ft./2 levels)", "1 round/level",
            "Fortitude negates", "yes",
            descriptors = setOf("death", "pain"),
            description = "Target is nauseated by pain and takes âˆ’2 AC; vocal howling may alert others.",
        ),
        br(
            "locate_weakness", "Locate Weakness", SpellSchool.DIVINATION, 3,
            mapOf("inquisitor" to 3, "magus" to 3, "psychic" to 3, "ranger" to 2, "sorcerer" to 3, "witch" to 3, "wizard" to 3),
            "personal", "1 min./level",
            castingTime = "1 swift action",
            description = "Swift: for duration, roll damage twice and take the better result on critical hits " +
                "or once per round on a chosen attack.",
        ),
        br(
            "pellet_blast", "Pellet Blast", SpellSchool.CONJURATION, 3,
            mapOf("magus" to 4, "sorcerer" to 3, "summoner" to 3, "wizard" to 3),
            "30 ft.", "instantaneous",
            "Reflex half", "no",
            description = "Cone of metal pellets deals 1d8/2 levels (max 5d8); treat as magic bludgeoning/piercing.",
        ),
        br(
            "air_breathing", "Air Breathing", SpellSchool.TRANSMUTATION, 3,
            mapOf("alchemist" to 3, "cleric" to 3, "druid" to 3, "magus" to 3, "sorcerer" to 3, "wizard" to 3),
            "touch", "2 hours/level",
            description = "The reverse of water breathing: target with water breathing can breathe air.",
        ),
        br(
            "haste_bloodrager_redundant", "Haste", SpellSchool.TRANSMUTATION, 3,
            mapOf("bloodrager" to 3),
            "close", "1 round/level",
            description = "Core haste already exists.",
        ),
    ).filter { it.id != "haste_bloodrager_redundant" }

    // -------------------------------------------------------------------------
    // 4th level
    // -------------------------------------------------------------------------

    private val level4 = listOf(
        br(
            "ball_lightning", "Ball Lightning", SpellSchool.EVOCATION, 4,
            mapOf("druid" to 4, "magus" to 4, "sorcerer" to 4, "wizard" to 4),
            "medium (100 ft. + 10 ft./level)", "1 round/level",
            "Reflex half", "yes",
            descriptors = setOf("electricity"),
            description = "Create 1â€“4 spheres of lightning that deal 3d6 electricity to creatures in their squares.",
        ),
        br(
            "calcific_touch", "Calcific Touch", SpellSchool.TRANSMUTATION, 4,
            mapOf("sorcerer" to 4, "wizard" to 4),
            "touch", "1 round/level",
            "Fortitude partial", "yes",
            descriptors = setOf("earth"),
            description = "Melee touch deals 1d4 Dex damage and slows; multiple hits can petrify.",
        ),
        br(
            "detonate", "Detonate", SpellSchool.EVOCATION, 4,
            mapOf("alchemist" to 4, "magus" to 4, "sorcerer" to 4, "wizard" to 4),
            "30 ft.", "instantaneous",
            "Reflex half", "yes",
            description = "You explode with energy of a chosen type, dealing 1d8/level (max 10d8) in a 30-ft radius and becoming staggered.",
        ),
        br(
            "dragons_breath", "Dragon's Breath", SpellSchool.EVOCATION, 4,
            mapOf("alchemist" to 4, "magus" to 4, "sorcerer" to 4, "wizard" to 4),
            "30 ft. or 60 ft.", "instantaneous",
            "Reflex half", "yes",
            description = "Breathe energy as a dragon (cone or line by type) dealing 1d6/level (max 12d6).",
        ),
        br(
            "firefall", "Firefall", SpellSchool.TRANSMUTATION, 4,
            mapOf("druid" to 4, "sorcerer" to 4, "wizard" to 4),
            "long (400 ft. + 40 ft./level)", "instantaneous",
            "Reflex half; see text", "no",
            descriptors = setOf("fire"),
            description = "Turn a fire source into a cascading curtain of flame damaging a large area.",
        ),
        br(
            "hellmouth_lash", "Hellmouth Lash", SpellSchool.TRANSMUTATION, 4,
            mapOf("sorcerer" to 4, "witch" to 4, "wizard" to 4),
            "15 ft.", "1 round/level",
            descriptors = setOf("acid", "fire"),
            description = "Your tongue becomes a whip-like lash dealing acid and fire damage with reach.",
        ),
        br(
            "monstrous_physique_ii", "Monstrous Physique II", SpellSchool.TRANSMUTATION, 4,
            mapOf("alchemist" to 4, "magus" to 4, "sorcerer" to 5, "wizard" to 5),
            "personal", "1 min./level (D)",
            description = "Assume a more powerful monstrous humanoid form (as monstrous physique II).",
        ),
        br(
            "obsidian_flow", "Obsidian Flow", SpellSchool.TRANSMUTATION, 4,
            mapOf("druid" to 4, "sorcerer" to 4, "wizard" to 4),
            "close (25 ft. + 5 ft./2 levels)", "1 round/level",
            "see text", "no",
            descriptors = setOf("earth", "fire"),
            description = "Ground becomes molten then razor-sharp glass: fire damage, difficult terrain, and damage to moving creatures.",
        ),
        br(
            "ride_the_waves", "Ride the Waves", SpellSchool.TRANSMUTATION, 4,
            mapOf("alchemist" to 4, "cleric" to 4, "druid" to 4, "sorcerer" to 4, "wizard" to 4),
            "touch", "1 hour/level",
            descriptors = setOf("water"),
            description = "Target gains swim 60 ft, water breathing, and freedom of movement underwater.",
        ),
        br(
            "shocking_image", "Shocking Image", SpellSchool.ILLUSION, 4,
            mapOf("bard" to 4, "bloodrager" to 4, "magus" to 4, "sorcerer" to 4, "wizard" to 4),
            "personal", "1 min./level",
            subschools = setOf("figment"),
            descriptors = setOf("electricity"),
            description = "As mirror image, but when an image is destroyed it deals 2d6 electricity to the attacker.",
        ),
        br(
            "vitriolic_mist", "Vitriolic Mist", SpellSchool.EVOCATION, 4,
            mapOf("alchemist" to 4, "sorcerer" to 4, "wizard" to 4),
            "personal", "1 round/level (D)",
            descriptors = setOf("acid"),
            description = "As fire shield but acid: adjacent attackers take 1d6 acid +1/level, and you gain acid resistance.",
        ),
        br(
            "shadow_step", "Shadow Step", SpellSchool.ILLUSION, 4,
            mapOf("bard" to 4, "sorcerer" to 4, "witch" to 4, "wizard" to 4),
            "medium (100 ft. + 10 ft./level)", "instantaneous",
            subschools = setOf("shadow"),
            descriptors = setOf("shadow"),
            description = "Teleport from one area of dim light or darkness to another within range " +
                "(as dimension door but requires shadow/dim light at start and end).",
        ),
        br(
            "wall_of_sound", "Wall of Sound", SpellSchool.EVOCATION, 4,
            mapOf("bard" to 4, "sorcerer" to 5, "wizard" to 5),
            "medium (100 ft. + 10 ft./level)", "concentration + 1 round/level",
            descriptors = setOf("sonic"),
            description = "Opaque wall of roar deals sonic damage to creatures passing through and blocks sound.",
        ),
        br(
            "absorbing_inhalation", "Absorbing Inhalation", SpellSchool.TRANSMUTATION, 4,
            mapOf("alchemist" to 4, "druid" to 4, "sorcerer" to 4, "wizard" to 4),
            "personal", "1 round/level",
            description = "Inhale a cloud or gas effect, ending it and becoming immune to that effect briefly; may exhale it later.",
        ),
        br(
            "caustic_blood", "Caustic Blood", SpellSchool.TRANSMUTATION, 4,
            mapOf("alchemist" to 4, "cleric" to 5, "druid" to 4, "sorcerer" to 5, "summoner" to 4, "witch" to 4, "wizard" to 5),
            "personal", "1 round/level",
            "Reflex half", "no",
            descriptors = setOf("acid"),
            description = "When you take piercing or slashing damage, adjacent creatures take 1d6 acid/2 levels (Ref half).",
        ),
        br(
            "elemental_body_i", "Elemental Body I", SpellSchool.TRANSMUTATION, 4,
            mapOf("alchemist" to 4, "magus" to 4, "sorcerer" to 4, "wizard" to 4),
            "personal", "1 min./level (D)",
            description = "Assume the form of a Small air, earth, fire, or water elemental with the listed abilities.",
        ),
        br(
            "banishing_blade", "Banishing Blade", SpellSchool.ABJURATION, 4,
            mapOf("inquisitor" to 4, "magus" to 4, "paladin" to 3, "sorcerer" to 5, "wizard" to 5),
            "touch", "1 round/level",
            description = "Weapon you touch can force extraplanar creatures hit to attempt Will saves or be banished.",
        ),
        br(
            "controlled_fireball", "Controlled Fireball", SpellSchool.EVOCATION, 4,
            mapOf("magus" to 4, "sorcerer" to 4, "wizard" to 4),
            "long (400 ft. + 40 ft./level)", "instantaneous",
            "Reflex half", "yes",
            descriptors = setOf("fire"),
            description = "As fireball, but you may exclude up to one 5-ft square per CL from the area.",
        ),
        br(
            "true_form", "True Form", SpellSchool.ABJURATION, 4,
            mapOf("druid" to 4, "sorcerer" to 4, "wizard" to 4),
            "medium (100 ft. + 10 ft./level)", "1 round/level",
            "Will negates", "yes",
            description = "Ends polymorph effects on targets and prevents shapechanging for the duration.",
        ),
        br(
            "dimensional_blade", "Dimensional Blade", SpellSchool.EVOCATION, 4,
            mapOf("cleric" to 6, "inquisitor" to 5, "magus" to 5, "sorcerer" to 6, "wizard" to 6),
            "personal", "1 round",
            castingTime = "1 swift action",
            descriptors = setOf("force"),
            description = "Swift: your melee weapon ignores armor and natural armor bonuses to AC for 1 round (force-like).",
        ),
        br(
            "river_of_wind_br", "River of Wind", SpellSchool.EVOCATION, 4,
            mapOf("druid" to 4, "sorcerer" to 4, "wizard" to 4),
            "120 ft.", "1 round/level",
            "Fortitude partial", "yes",
            descriptors = setOf("air"),
            description = "Already partially covered by APGMysterySpells river_of_wind; bloodrager-level mapping only if missing.",
        ),
    ).filter { it.id != "river_of_wind_br" }

    val all: List<SpellDef> = level1 + level2 + level3 + level4

    /** spellId -> bloodrager level for list patching. */
    val bloodragerLevels: Map<String, Int> = all.associate { spell ->
        spell.id to (spell.levelsByClass["bloodrager"] ?: error("missing bloodrager level on ${spell.id}"))
    }
}

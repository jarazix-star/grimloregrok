package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.FamiliarSpeciesDef
import com.grimlore.app.model.MovementMode
import com.grimlore.app.model.NaturalAttackDef
import com.grimlore.app.model.NaturalAttackKind
import com.grimlore.app.model.Size

/**
 * Core Rulebook Improved Familiar table, expanded where the table says "any type" or permits a
 * celestial/fiendish version of any ordinary Core familiar. The minimums are arcane caster levels,
 * not character levels or a generic divine/psychic caster level.
 */
object ImprovedFamiliarCatalog {
    private const val SOURCE = "Pathfinder RPG Core Rulebook / Bestiary"

    private fun scores(str: Int, dex: Int, con: Int, int: Int, wis: Int, cha: Int) = mapOf(
        Ability.STR to str, Ability.DEX to dex, Ability.CON to con,
        Ability.INT to int, Ability.WIS to wis, Ability.CHA to cha,
    )

    private fun attack(
        id: String,
        name: String,
        kind: NaturalAttackKind,
        size: Size,
        damage: String,
        count: Int = 1,
        notes: String = "",
    ) = NaturalAttackDef(
        id = "improved_familiar_$id",
        name = name,
        kind = kind,
        count = count,
        damageBySize = mapOf(size to damage),
        notes = notes,
    )

    private fun improved(
        id: String,
        name: String,
        alignment: Alignment?,
        minimumArcaneCasterLevel: Int,
        size: Size,
        movement: Map<MovementMode, Int>,
        scores: Map<Ability, Int>,
        naturalArmor: Int = 0,
        attacks: List<NaturalAttackDef> = emptyList(),
        feats: Set<String> = emptySet(),
        qualities: List<String> = emptyList(),
        creatureType: String,
        acquisitionRequirement: String = "",
    ) = FamiliarSpeciesDef(
        id = id,
        name = name,
        source = SOURCE,
        size = size,
        movementSpeeds = movement,
        naturalArmorBonus = naturalArmor,
        abilityScores = scores,
        naturalAttacks = attacks,
        retainedFeatIds = feats,
        specialQualities = qualities,
        animalKind = creatureType,
        masterBenefit = "No additional master benefit",
        requiresImprovedFamiliar = true,
        alignment = alignment,
        minimumArcaneCasterLevel = minimumArcaneCasterLevel,
        creatureType = creatureType,
        gainsSpeakWithAnimalsOfItsKind = false,
        acquisitionRequirement = acquisitionRequirement,
    )

    private fun templatedCoreFamiliar(
        base: FamiliarSpeciesDef,
        template: String,
        alignment: Alignment,
    ): FamiliarSpeciesDef = base.copy(
        id = "${template.lowercase()}_${base.id}",
        name = "$template ${base.name}",
        source = SOURCE,
        specialQualities = base.specialQualities + when (template) {
            "Celestial" -> listOf(
                "Darkvision 60 ft.", "Smite evil 1/day", "Resist acid 5",
                "Resist cold 5", "Resist electricity 5", "Celestial spell resistance",
            )
            else -> listOf(
                "Darkvision 60 ft.", "Smite good 1/day", "Resist acid 5",
                "Resist cold 5", "Resist fire 5", "Fiendish spell resistance",
            )
        },
        requiresImprovedFamiliar = true,
        alignment = alignment,
        minimumArcaneCasterLevel = 3,
        creatureType = "magical beast",
        gainsSpeakWithAnimalsOfItsKind = false,
    )

    private val celestialAnimals = CoreFamiliarSpecies.all.map {
        templatedCoreFamiliar(it, "Celestial", Alignment.NEUTRAL_GOOD)
    }
    private val fiendishAnimals = CoreFamiliarSpecies.all.map {
        templatedCoreFamiliar(it, "Fiendish", Alignment.NEUTRAL_EVIL)
    }

    private val direRat = improved(
        "dire_rat", "Dire Rat", Alignment.TRUE_NEUTRAL, 3, Size.SMALL,
        mapOf(MovementMode.LAND to 40, MovementMode.CLIMB to 20, MovementMode.SWIM to 20),
        scores(10, 17, 13, 2, 13, 4),
        attacks = listOf(attack("dire_rat_bite", "Bite", NaturalAttackKind.BITE, Size.SMALL, "1d4", notes = "Filth fever")),
        feats = setOf("skill_focus"),
        qualities = listOf("Low-light vision", "Scent", "Disease: filth fever"),
        creatureType = "animal",
    )

    private val elementals = listOf(
        improved(
            "small_air_elemental", "Small Air Elemental", Alignment.TRUE_NEUTRAL, 5, Size.SMALL,
            mapOf(MovementMode.FLY to 100), scores(10, 17, 10, 4, 11, 11), naturalArmor = 1,
            attacks = listOf(attack("air_slam", "Slam", NaturalAttackKind.SLAM, Size.SMALL, "1d4")),
            feats = setOf("flyby_attack", "improved_initiative", "weapon_finesse"),
            qualities = listOf("Air mastery", "Whirlwind", "Darkvision 60 ft.", "Elemental traits", "Fly maneuverability: perfect"),
            creatureType = "outsider (air, elemental, extraplanar)",
        ),
        improved(
            "small_earth_elemental", "Small Earth Elemental", Alignment.TRUE_NEUTRAL, 5, Size.SMALL,
            mapOf(MovementMode.LAND to 20, MovementMode.BURROW to 20), scores(14, 8, 13, 4, 11, 11), naturalArmor = 4,
            attacks = listOf(attack("earth_slam", "Slam", NaturalAttackKind.SLAM, Size.SMALL, "1d6")),
            feats = setOf("power_attack"), qualities = listOf("Earth glide", "Earth mastery", "Darkvision 60 ft.", "Elemental traits"),
            creatureType = "outsider (earth, elemental, extraplanar)",
        ),
        improved(
            "small_fire_elemental", "Small Fire Elemental", Alignment.TRUE_NEUTRAL, 5, Size.SMALL,
            mapOf(MovementMode.LAND to 50), scores(10, 13, 10, 4, 11, 11), naturalArmor = 3,
            attacks = listOf(attack("fire_slam", "Slam", NaturalAttackKind.SLAM, Size.SMALL, "1d4", notes = "Burn")),
            feats = setOf("dodge", "improved_initiative", "weapon_finesse"),
            qualities = listOf("Burn", "Darkvision 60 ft.", "Elemental traits", "Immune to fire", "Vulnerable to cold"),
            creatureType = "outsider (elemental, extraplanar, fire)",
        ),
        improved(
            "small_water_elemental", "Small Water Elemental", Alignment.TRUE_NEUTRAL, 5, Size.SMALL,
            mapOf(MovementMode.LAND to 20, MovementMode.SWIM to 90), scores(14, 10, 13, 4, 11, 11), naturalArmor = 6,
            attacks = listOf(attack("water_slam", "Slam", NaturalAttackKind.SLAM, Size.SMALL, "1d6")),
            feats = setOf("power_attack"), qualities = listOf("Drench", "Vortex", "Water mastery", "Darkvision 60 ft.", "Elemental traits"),
            creatureType = "outsider (elemental, extraplanar, water)",
        ),
    )

    private val stirge = improved(
        "stirge", "Stirge", Alignment.TRUE_NEUTRAL, 5, Size.TINY,
        mapOf(MovementMode.LAND to 10, MovementMode.FLY to 40), scores(3, 19, 10, 1, 12, 6), naturalArmor = 1,
        attacks = listOf(attack("stirge_touch", "Touch", NaturalAttackKind.OTHER, Size.TINY, "attach", notes = "Attach; blood drain")),
        feats = setOf("weapon_finesse"), qualities = listOf("Attach", "Blood drain", "Darkvision 60 ft.", "Low-light vision", "Scent"),
        creatureType = "magical beast",
    )

    private val homunculus = improved(
        "homunculus", "Homunculus", null, 7, Size.TINY,
        mapOf(MovementMode.LAND to 20, MovementMode.FLY to 50), scores(8, 15, 0, 10, 12, 7), naturalArmor = 2,
        attacks = listOf(attack("homunculus_bite", "Bite", NaturalAttackKind.BITE, Size.TINY, "1d4", notes = "Poison")),
        feats = setOf("lightning_reflexes"), qualities = listOf("Construct traits", "Darkvision 60 ft.", "Low-light vision", "Telepathic link"),
        creatureType = "construct", acquisitionRequirement = "The master must first create the homunculus.",
    )

    private val imp = improved(
        "imp", "Imp", Alignment.LAWFUL_EVIL, 7, Size.TINY,
        mapOf(MovementMode.LAND to 20, MovementMode.FLY to 50), scores(10, 17, 10, 13, 12, 14), naturalArmor = 1,
        attacks = listOf(attack("imp_sting", "Sting", NaturalAttackKind.STING, Size.TINY, "1d4", notes = "Poison")),
        feats = setOf("dodge", "weapon_finesse"),
        qualities = listOf("Change shape", "DR 5/good or silver", "Darkvision 60 ft.", "Fast healing 2", "Immune to fire and poison", "Resist acid 10", "Resist cold 10", "See in darkness", "Spell resistance", "Spell-like abilities"),
        creatureType = "outsider (devil, evil, extraplanar, lawful)",
    )

    private fun mephit(
        id: String,
        name: String,
        subtype: String,
        qualities: List<String>,
        flySpeed: Int = 40,
        maneuverability: String = "average",
        swimSpeed: Int = 0,
    ) = improved(
        id, name, Alignment.TRUE_NEUTRAL, 7, Size.SMALL,
        buildMap {
            put(MovementMode.LAND, 30)
            put(MovementMode.FLY, flySpeed)
            if (swimSpeed > 0) put(MovementMode.SWIM, swimSpeed)
        },
        scores(13, 15, 12, 6, 11, 14), naturalArmor = 3,
        attacks = listOf(attack("${id}_claws", "Claws", NaturalAttackKind.CLAW, Size.SMALL, "1d3", count = 2)),
        feats = setOf("dodge", "improved_initiative"),
        qualities = listOf(
            "Breath weapon", "Darkvision 60 ft.", "DR 5/magic", "Fast healing 2",
            "Fly maneuverability: $maneuverability", "Spell-like abilities", "Summon mephit",
        ) + qualities,
        creatureType = "outsider ($subtype, elemental, extraplanar)",
    )

    private val mephits = listOf(
        mephit("air_mephit", "Air Mephit", "air", listOf("Blur", "Gust of wind"), flySpeed = 60, maneuverability = "perfect"),
        mephit("dust_mephit", "Dust Mephit", "air", listOf("Blur", "Wind wall"), flySpeed = 50, maneuverability = "perfect"),
        mephit("earth_mephit", "Earth Mephit", "earth", listOf("Change size", "Soften earth and stone")),
        mephit("fire_mephit", "Fire Mephit", "fire", listOf("Immune to fire", "Vulnerable to cold")),
        mephit("ice_mephit", "Ice Mephit", "cold", listOf("Immune to cold", "Vulnerable to fire")),
        mephit("magma_mephit", "Magma Mephit", "fire", listOf("Immune to fire", "Magma form", "Vulnerable to cold")),
        mephit("ooze_mephit", "Ooze Mephit", "water", listOf("Acid arrow", "Stinking cloud"), swimSpeed = 30),
        mephit("salt_mephit", "Salt Mephit", "earth", listOf("Dehydrate", "Glitterdust")),
        mephit("steam_mephit", "Steam Mephit", "fire", listOf("Boiling rain", "Immune to fire", "Vulnerable to cold")),
        mephit("water_mephit", "Water Mephit", "water", listOf("Acid arrow", "Stinking cloud"), swimSpeed = 30),
    )

    private val pseudodragon = improved(
        "pseudodragon", "Pseudodragon", Alignment.NEUTRAL_GOOD, 7, Size.TINY,
        mapOf(MovementMode.LAND to 15, MovementMode.FLY to 60), scores(7, 15, 13, 10, 12, 10), naturalArmor = 2,
        attacks = listOf(
            attack("pseudodragon_bite", "Bite", NaturalAttackKind.BITE, Size.TINY, "1d3"),
            attack("pseudodragon_sting", "Sting", NaturalAttackKind.STING, Size.TINY, "1d3", notes = "Poison: sleep"),
        ),
        feats = setOf("weapon_finesse"), qualities = listOf("Blindsense 60 ft.", "Darkvision 60 ft.", "Low-light vision", "Spell resistance", "Telepathy 60 ft."),
        creatureType = "dragon",
    )

    private val quasit = improved(
        "quasit", "Quasit", Alignment.CHAOTIC_EVIL, 7, Size.TINY,
        mapOf(MovementMode.LAND to 20, MovementMode.FLY to 50), scores(8, 14, 11, 11, 12, 11), naturalArmor = 2,
        attacks = listOf(
            attack("quasit_claws", "Claws", NaturalAttackKind.CLAW, Size.TINY, "1d3", count = 2, notes = "Poison"),
            attack("quasit_bite", "Bite", NaturalAttackKind.BITE, Size.TINY, "1d4"),
        ),
        feats = setOf("improved_initiative", "weapon_finesse"),
        qualities = listOf("Change shape", "DR 5/cold iron or good", "Darkvision 60 ft.", "Fast healing 2", "Immune to electricity and poison", "Resist acid 10", "Resist cold 10", "Resist fire 10", "Spell resistance", "Spell-like abilities"),
        creatureType = "outsider (chaotic, demon, evil, extraplanar)",
    )

    val all: List<FamiliarSpeciesDef> =
        celestialAnimals + fiendishAnimals + direRat + elementals + stirge + homunculus + imp + mephits + pseudodragon + quasit

    val byId: Map<String, FamiliarSpeciesDef> = all.associateBy { it.id }
}

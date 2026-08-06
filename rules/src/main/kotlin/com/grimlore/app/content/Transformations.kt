package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.CreatureTemplateDef
import com.grimlore.app.model.NaturalAttackDef
import com.grimlore.app.model.NaturalAttackKind
import com.grimlore.app.model.NaturalAttackRole
import com.grimlore.app.model.Size
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.TransformationDef
import com.grimlore.app.model.TransformationKind

private val d2BySize = mapOf(
    Size.FINE to "1", Size.DIMINUTIVE to "1", Size.TINY to "1", Size.SMALL to "1",
    Size.MEDIUM to "1d2", Size.LARGE to "1d3", Size.HUGE to "1d4",
    Size.GARGANTUAN to "1d6", Size.COLOSSAL to "1d8",
)
private val d3BySize = mapOf(
    Size.FINE to "1", Size.DIMINUTIVE to "1", Size.TINY to "1", Size.SMALL to "1d2",
    Size.MEDIUM to "1d3", Size.LARGE to "1d4", Size.HUGE to "1d6",
    Size.GARGANTUAN to "1d8", Size.COLOSSAL to "2d6",
)
private val d4BySize = mapOf(
    Size.FINE to "1", Size.DIMINUTIVE to "1", Size.TINY to "1d2", Size.SMALL to "1d3",
    Size.MEDIUM to "1d4", Size.LARGE to "1d6", Size.HUGE to "1d8",
    Size.GARGANTUAN to "2d6", Size.COLOSSAL to "3d6",
)
private val d6BySize = mapOf(
    Size.FINE to "1", Size.DIMINUTIVE to "1d2", Size.TINY to "1d3", Size.SMALL to "1d4",
    Size.MEDIUM to "1d6", Size.LARGE to "1d8", Size.HUGE to "2d6",
    Size.GARGANTUAN to "3d6", Size.COLOSSAL to "4d6",
)
private val d8BySize = mapOf(
    Size.FINE to "1d2", Size.DIMINUTIVE to "1d3", Size.TINY to "1d4", Size.SMALL to "1d6",
    Size.MEDIUM to "1d8", Size.LARGE to "2d6", Size.HUGE to "3d6",
    Size.GARGANTUAN to "4d6", Size.COLOSSAL to "6d6",
)

private fun attack(
    id: String,
    name: String,
    kind: NaturalAttackKind,
    damageBySize: Map<Size, String>,
    count: Int = 1,
    role: NaturalAttackRole = NaturalAttackRole.PRIMARY,
    damageTypes: Set<String> = emptySet(),
) = NaturalAttackDef(id, name, kind, count, role, damageBySize, damageTypes)

object CoreCreatureTemplates {
    val all = listOf(
        CreatureTemplateDef(
            id = "advanced_template",
            name = "Advanced Creature",
            description = "+4 to all ability scores and +2 natural armor.",
            abilityModifiers = Ability.entries.associateWith { 4 },
            naturalArmorBonus = 2,
        ),
        CreatureTemplateDef(
            id = "giant_template",
            name = "Giant Creature",
            description = "+4 Strength, +4 Constitution, -2 Dexterity, and +3 natural armor.",
            abilityModifiers = mapOf(Ability.STR to 4, Ability.CON to 4, Ability.DEX to -2),
            naturalArmorBonus = 3,
        ),
        CreatureTemplateDef(
            id = "young_template",
            name = "Young Creature",
            description = "One size category smaller, -4 Strength and Constitution, +4 Dexterity, -2 natural armor.",
            sizeChangeSteps = -1,
            abilityModifiers = mapOf(Ability.STR to -4, Ability.CON to -4, Ability.DEX to 4),
            naturalArmorBonus = -2,
        ),
    )
}

object CoreTransformations {
    val all = listOf(
        TransformationDef(
            id = "enlarge_person",
            name = "Enlarge Person",
            source = "Spell",
            kind = TransformationKind.SIZE_CHANGE,
            description = "One size category larger, +2 size Strength, -2 size Dexterity.",
            sizeChangeSteps = 1,
            abilityModifiers = mapOf(Ability.STR to 2, Ability.DEX to -2),
            replacesNaturalAttacks = false,
        ),
        TransformationDef(
            id = "reduce_person",
            name = "Reduce Person",
            source = "Spell",
            kind = TransformationKind.SIZE_CHANGE,
            description = "One size category smaller, -2 size Strength, +2 size Dexterity.",
            sizeChangeSteps = -1,
            abilityModifiers = mapOf(Ability.STR to -2, Ability.DEX to 2),
            replacesNaturalAttacks = false,
        ),
        // --- Wild Shape / Beast Shape animals ---
        // Ability mods follow Beast Shape by size (Core / d20pfsrd), not creature ability scores:
        // Small +2 Dex +1 NA; Medium +2 Str +2 NA; Tiny +4 Dex −2 Str +1 NA;
        // Large +4 Str −2 Dex +4 NA; Diminutive +6 Dex −4 Str +1 NA; Huge +6 Str −4 Dex +6 NA.
        // Speeds and natural attacks are form-specific; specials (trip/grab/poison/fly) stay in notes.

        // Small (Wild Shape 4th+)
        TransformationDef(
            id = "beast_shape_dog",
            name = "Beast Shape: Dog",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.SMALL,
            description = "Small animal form: +2 Dexterity, +1 natural armor, speed 40 ft., bite.",
            abilityModifiers = mapOf(Ability.DEX to 2),
            naturalArmorBonus = 1,
            baseSpeed = 40,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("dog_bite", "Bite", NaturalAttackKind.BITE, d4BySize, damageTypes = setOf("piercing", "slashing", "bludgeoning")),
            ),
        ),
        TransformationDef(
            id = "beast_shape_eagle",
            name = "Beast Shape: Eagle",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.SMALL,
            description = "Small animal form: +2 Dexterity, +1 natural armor, land speed 10 ft. " +
                "(true fly 80 ft average not modeled as a separate MovementMode field), bite and two talons.",
            abilityModifiers = mapOf(Ability.DEX to 2),
            naturalArmorBonus = 1,
            baseSpeed = 10,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("eagle_bite", "Bite", NaturalAttackKind.BITE, d4BySize, damageTypes = setOf("piercing", "slashing", "bludgeoning")),
                attack("eagle_talon", "Talon", NaturalAttackKind.CLAW, d4BySize, count = 2, damageTypes = setOf("slashing")),
            ),
        ),
        TransformationDef(
            id = "beast_shape_viper",
            name = "Beast Shape: Viper",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.SMALL,
            description = "Small animal form: +2 Dexterity, +1 natural armor, speed 20 ft., bite. " +
                "Poison (injury) is encounter text only.",
            abilityModifiers = mapOf(Ability.DEX to 2),
            naturalArmorBonus = 1,
            baseSpeed = 20,
            equipmentMelded = true,
            naturalAttacks = listOf(
                NaturalAttackDef(
                    id = "viper_bite",
                    name = "Bite",
                    kind = NaturalAttackKind.BITE,
                    count = 1,
                    role = NaturalAttackRole.PRIMARY,
                    damageBySize = d3BySize,
                    damageTypes = setOf("piercing"),
                    notes = "Poison (injury); Fort negates — use creature's poison DC when known.",
                ),
            ),
        ),

        // Medium (Wild Shape 4th+)
        TransformationDef(
            id = "beast_shape_wolf",
            name = "Beast Shape: Wolf",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.MEDIUM,
            description = "Medium animal form: +2 Strength, +2 natural armor, speed 50 ft., bite (trip).",
            abilityModifiers = mapOf(Ability.STR to 2),
            naturalArmorBonus = 2,
            baseSpeed = 50,
            equipmentMelded = true,
            naturalAttacks = listOf(
                NaturalAttackDef(
                    id = "wolf_bite",
                    name = "Bite",
                    kind = NaturalAttackKind.BITE,
                    count = 1,
                    role = NaturalAttackRole.PRIMARY,
                    damageBySize = d6BySize,
                    damageTypes = setOf("piercing", "slashing", "bludgeoning"),
                    notes = "Trip",
                ),
            ),
        ),
        TransformationDef(
            id = "beast_shape_leopard",
            name = "Beast Shape: Leopard",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.MEDIUM,
            description = "Medium animal form: +2 Strength, +2 natural armor, speed 40 ft., bite and two claws (pounce/rake text only).",
            abilityModifiers = mapOf(Ability.STR to 2),
            naturalArmorBonus = 2,
            baseSpeed = 40,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("leopard_bite", "Bite", NaturalAttackKind.BITE, d6BySize, damageTypes = setOf("piercing", "slashing", "bludgeoning")),
                attack("leopard_claw", "Claw", NaturalAttackKind.CLAW, d3BySize, count = 2, damageTypes = setOf("slashing")),
            ),
        ),
        TransformationDef(
            id = "beast_shape_crocodile",
            name = "Beast Shape: Crocodile",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.MEDIUM,
            description = "Medium animal form: +2 Strength, +2 natural armor, land speed 20 ft. " +
                "(swim 30 ft not modeled as a separate field), bite and tail slap.",
            abilityModifiers = mapOf(Ability.STR to 2),
            naturalArmorBonus = 2,
            baseSpeed = 20,
            equipmentMelded = true,
            naturalAttacks = listOf(
                NaturalAttackDef(
                    id = "crocodile_bite",
                    name = "Bite",
                    kind = NaturalAttackKind.BITE,
                    count = 1,
                    role = NaturalAttackRole.PRIMARY,
                    damageBySize = d8BySize,
                    damageTypes = setOf("piercing", "slashing", "bludgeoning"),
                    notes = "Grab",
                ),
                attack(
                    "crocodile_tail", "Tail Slap", NaturalAttackKind.TAIL, d6BySize,
                    role = NaturalAttackRole.SECONDARY, damageTypes = setOf("bludgeoning"),
                ),
            ),
        ),
        TransformationDef(
            id = "beast_shape_boar",
            name = "Beast Shape: Boar",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.MEDIUM,
            description = "Medium animal form: +2 Strength, +2 natural armor, speed 40 ft., gore.",
            abilityModifiers = mapOf(Ability.STR to 2),
            naturalArmorBonus = 2,
            baseSpeed = 40,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("boar_gore", "Gore", NaturalAttackKind.GORE, d8BySize, damageTypes = setOf("piercing")),
            ),
        ),
        TransformationDef(
            id = "beast_shape_constrictor",
            name = "Beast Shape: Constrictor Snake",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.MEDIUM,
            description = "Medium animal form: +2 Strength, +2 natural armor, speed 20 ft., bite (grab/constrict text only).",
            abilityModifiers = mapOf(Ability.STR to 2),
            naturalArmorBonus = 2,
            baseSpeed = 20,
            equipmentMelded = true,
            naturalAttacks = listOf(
                NaturalAttackDef(
                    id = "constrictor_bite",
                    name = "Bite",
                    kind = NaturalAttackKind.BITE,
                    count = 1,
                    role = NaturalAttackRole.PRIMARY,
                    damageBySize = d4BySize,
                    damageTypes = setOf("piercing", "slashing", "bludgeoning"),
                    notes = "Grab; constrict on successful grapple",
                ),
            ),
        ),

        // Tiny (Wild Shape 6th+)
        TransformationDef(
            id = "beast_shape_cat",
            name = "Beast Shape: Cat",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.TINY,
            description = "Tiny animal form: +4 Dexterity, −2 Strength, +1 natural armor, speed 30 ft., bite and two claws.",
            abilityModifiers = mapOf(Ability.DEX to 4, Ability.STR to -2),
            naturalArmorBonus = 1,
            baseSpeed = 30,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("cat_bite", "Bite", NaturalAttackKind.BITE, d3BySize, damageTypes = setOf("piercing", "slashing", "bludgeoning")),
                attack("cat_claw", "Claw", NaturalAttackKind.CLAW, d2BySize, count = 2, damageTypes = setOf("slashing")),
            ),
        ),
        TransformationDef(
            id = "beast_shape_raven",
            name = "Beast Shape: Raven",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.TINY,
            description = "Tiny animal form: +4 Dexterity, −2 Strength, +1 natural armor, land speed 10 ft. " +
                "(fly 40 ft average not modeled as a separate field), bite.",
            abilityModifiers = mapOf(Ability.DEX to 4, Ability.STR to -2),
            naturalArmorBonus = 1,
            baseSpeed = 10,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("raven_bite", "Bite", NaturalAttackKind.BITE, d3BySize, damageTypes = setOf("piercing")),
            ),
        ),

        // Large (Wild Shape 6th+)
        TransformationDef(
            id = "beast_shape_brown_bear",
            name = "Beast Shape: Brown Bear",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.LARGE,
            description = "Large animal form: +4 Strength, −2 Dexterity, +4 natural armor, bite and two claws.",
            abilityModifiers = mapOf(Ability.STR to 4, Ability.DEX to -2),
            naturalArmorBonus = 4,
            baseSpeed = 40,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("bear_bite", "Bite", NaturalAttackKind.BITE, d6BySize, damageTypes = setOf("piercing", "slashing", "bludgeoning")),
                attack("bear_claw", "Claw", NaturalAttackKind.CLAW, d4BySize, count = 2, damageTypes = setOf("slashing")),
            ),
        ),
        TransformationDef(
            id = "beast_shape_horse",
            name = "Beast Shape: Horse",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.LARGE,
            description = "Large animal form: +4 Strength, −2 Dexterity, +4 natural armor, speed 50 ft., bite and two hooves.",
            abilityModifiers = mapOf(Ability.STR to 4, Ability.DEX to -2),
            naturalArmorBonus = 4,
            baseSpeed = 50,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("horse_bite", "Bite", NaturalAttackKind.BITE, d4BySize, damageTypes = setOf("piercing", "slashing", "bludgeoning")),
                attack(
                    "horse_hoof", "Hoof", NaturalAttackKind.HOOF, d6BySize, count = 2,
                    role = NaturalAttackRole.SECONDARY, damageTypes = setOf("bludgeoning"),
                ),
            ),
        ),
        TransformationDef(
            id = "beast_shape_tiger",
            name = "Beast Shape: Tiger",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.LARGE,
            description = "Large animal form: +4 Strength, −2 Dexterity, +4 natural armor, speed 40 ft., bite and two claws (pounce/rake text only).",
            abilityModifiers = mapOf(Ability.STR to 4, Ability.DEX to -2),
            naturalArmorBonus = 4,
            baseSpeed = 40,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("tiger_bite", "Bite", NaturalAttackKind.BITE, d6BySize, damageTypes = setOf("piercing", "slashing", "bludgeoning")),
                attack("tiger_claw", "Claw", NaturalAttackKind.CLAW, d4BySize, count = 2, damageTypes = setOf("slashing")),
            ),
        ),
        TransformationDef(
            id = "beast_shape_dire_wolf",
            name = "Beast Shape: Dire Wolf",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.LARGE,
            description = "Large animal form: +4 Strength, −2 Dexterity, +4 natural armor, speed 50 ft., bite (trip).",
            abilityModifiers = mapOf(Ability.STR to 4, Ability.DEX to -2),
            naturalArmorBonus = 4,
            baseSpeed = 50,
            equipmentMelded = true,
            naturalAttacks = listOf(
                NaturalAttackDef(
                    id = "dire_wolf_bite",
                    name = "Bite",
                    kind = NaturalAttackKind.BITE,
                    count = 1,
                    role = NaturalAttackRole.PRIMARY,
                    damageBySize = d8BySize,
                    damageTypes = setOf("piercing", "slashing", "bludgeoning"),
                    notes = "Trip",
                ),
            ),
        ),

        // Diminutive (Wild Shape 8th+)
        TransformationDef(
            id = "beast_shape_bat",
            name = "Beast Shape: Bat",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.DIMINUTIVE,
            description = "Diminutive animal form: +6 Dexterity, −4 Strength, +1 natural armor, land speed 5 ft. " +
                "(fly 40 ft good not modeled as a separate field), bite.",
            abilityModifiers = mapOf(Ability.DEX to 6, Ability.STR to -4),
            naturalArmorBonus = 1,
            baseSpeed = 5,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("bat_bite", "Bite", NaturalAttackKind.BITE, d2BySize, damageTypes = setOf("piercing")),
            ),
        ),
        TransformationDef(
            id = "beast_shape_toad",
            name = "Beast Shape: Toad",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.DIMINUTIVE,
            description = "Diminutive animal form: +6 Dexterity, −4 Strength, +1 natural armor, speed 5 ft. " +
                "No natural attack (defensive scout form).",
            abilityModifiers = mapOf(Ability.DEX to 6, Ability.STR to -4),
            naturalArmorBonus = 1,
            baseSpeed = 5,
            equipmentMelded = true,
            naturalAttacks = emptyList(),
        ),

        // Huge (Wild Shape 8th+)
        TransformationDef(
            id = "beast_shape_elephant",
            name = "Beast Shape: Elephant",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.HUGE,
            description = "Huge animal form: +6 Strength, −4 Dexterity, +6 natural armor, speed 40 ft., gore and slam.",
            abilityModifiers = mapOf(Ability.STR to 6, Ability.DEX to -4),
            naturalArmorBonus = 6,
            baseSpeed = 40,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("elephant_gore", "Gore", NaturalAttackKind.GORE, d8BySize, damageTypes = setOf("piercing")),
                attack("elephant_slam", "Slam", NaturalAttackKind.SLAM, d6BySize, damageTypes = setOf("bludgeoning")),
            ),
        ),
        TransformationDef(
            id = "beast_shape_giant_octopus",
            name = "Beast Shape: Giant Octopus",
            source = "Beast Shape / Wild Shape",
            targetSize = Size.LARGE,
            description = "Large animal form: +4 Strength, −2 Dexterity, +4 natural armor, land speed 20 ft. " +
                "(swim 30 ft not modeled as a separate field), bite and tentacles (grab text only). " +
                "Note: true giant octopus is Large; usable as a Large aquatic wild-shape option.",
            abilityModifiers = mapOf(Ability.STR to 4, Ability.DEX to -2),
            naturalArmorBonus = 4,
            baseSpeed = 20,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("octopus_bite", "Bite", NaturalAttackKind.BITE, d8BySize, damageTypes = setOf("piercing", "slashing", "bludgeoning")),
                NaturalAttackDef(
                    id = "octopus_tentacle",
                    name = "Tentacle",
                    kind = NaturalAttackKind.TENTACLE,
                    count = 8,
                    role = NaturalAttackRole.SECONDARY,
                    damageBySize = d4BySize,
                    damageTypes = setOf("bludgeoning"),
                    notes = "Grab",
                ),
            ),
        ),
        // --- Elemental Body / Wild Shape (druid 6th+) ---
        // Ability packages from Elemental Body I–IV (d20pfsrd / Core). Size unlocks:
        // Small 6th, Medium 8th, Large 10th, Huge 12th. Specials (whirlwind, earth glide, burn,
        // vortex, fly/swim) are description/notes only unless a StatTarget exists.

        // Small elementals (Elemental Body I / Wild Shape 6th)
        TransformationDef(
            id = "elemental_body_small_air",
            name = "Elemental Body: Small Air",
            source = "Elemental Body / Wild Shape",
            targetSize = Size.SMALL,
            description = "Small air elemental: +2 Dexterity, +2 natural armor. Fly 60 ft (perfect) " +
                "and whirlwind not modeled as separate fields.",
            abilityModifiers = mapOf(Ability.DEX to 2),
            naturalArmorBonus = 2,
            baseSpeed = 0,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("air_slam_s", "Slam", NaturalAttackKind.SLAM, d4BySize, damageTypes = setOf("bludgeoning")),
            ),
        ),
        TransformationDef(
            id = "elemental_body_small_earth",
            name = "Elemental Body: Small Earth",
            source = "Elemental Body / Wild Shape",
            targetSize = Size.SMALL,
            description = "Small earth elemental: +2 Strength, +4 natural armor. Earth glide not modeled.",
            abilityModifiers = mapOf(Ability.STR to 2),
            naturalArmorBonus = 4,
            baseSpeed = 20,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("earth_slam_s", "Slam", NaturalAttackKind.SLAM, d6BySize, damageTypes = setOf("bludgeoning")),
            ),
        ),
        TransformationDef(
            id = "elemental_body_small_fire",
            name = "Elemental Body: Small Fire",
            source = "Elemental Body / Wild Shape",
            targetSize = Size.SMALL,
            description = "Small fire elemental: +2 Dexterity, +2 natural armor, resist fire 20, " +
                "vulnerability to cold and burn ability are encounter text only.",
            abilityModifiers = mapOf(Ability.DEX to 2),
            naturalArmorBonus = 2,
            baseSpeed = 50,
            equipmentMelded = true,
            modifiers = listOf(StatModifier(StatTarget.RESISTANCE_FIRE, 20)),
            naturalAttacks = listOf(
                NaturalAttackDef(
                    id = "fire_slam_s",
                    name = "Slam",
                    kind = NaturalAttackKind.SLAM,
                    damageBySize = d4BySize,
                    damageTypes = setOf("bludgeoning"),
                    notes = "Burn (Ex); cold vulnerability",
                ),
            ),
        ),
        TransformationDef(
            id = "elemental_body_small_water",
            name = "Elemental Body: Small Water",
            source = "Elemental Body / Wild Shape",
            targetSize = Size.SMALL,
            description = "Small water elemental: +2 Constitution, +4 natural armor. Swim 60 ft and " +
                "vortex not modeled as separate fields.",
            abilityModifiers = mapOf(Ability.CON to 2),
            naturalArmorBonus = 4,
            baseSpeed = 20,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("water_slam_s", "Slam", NaturalAttackKind.SLAM, d6BySize, damageTypes = setOf("bludgeoning")),
            ),
        ),

        // Medium elementals (Elemental Body II / Wild Shape 8th)
        TransformationDef(
            id = "elemental_body_medium_air",
            name = "Elemental Body: Medium Air",
            source = "Elemental Body / Wild Shape",
            targetSize = Size.MEDIUM,
            description = "Medium air elemental: +4 Dexterity, +3 natural armor. Fly 60 ft (perfect).",
            abilityModifiers = mapOf(Ability.DEX to 4),
            naturalArmorBonus = 3,
            baseSpeed = 0,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("air_slam_m", "Slam", NaturalAttackKind.SLAM, d4BySize, count = 2, damageTypes = setOf("bludgeoning")),
            ),
        ),
        TransformationDef(
            id = "elemental_body_medium_earth",
            name = "Elemental Body: Medium Earth",
            source = "Elemental Body / Wild Shape",
            targetSize = Size.MEDIUM,
            description = "Medium earth elemental: +4 Strength, +5 natural armor. Earth glide.",
            abilityModifiers = mapOf(Ability.STR to 4),
            naturalArmorBonus = 5,
            baseSpeed = 20,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("earth_slam_m", "Slam", NaturalAttackKind.SLAM, d8BySize, count = 2, damageTypes = setOf("bludgeoning")),
            ),
        ),
        TransformationDef(
            id = "elemental_body_medium_fire",
            name = "Elemental Body: Medium Fire",
            source = "Elemental Body / Wild Shape",
            targetSize = Size.MEDIUM,
            description = "Medium fire elemental: +4 Dexterity, +3 natural armor, resist fire 20.",
            abilityModifiers = mapOf(Ability.DEX to 4),
            naturalArmorBonus = 3,
            baseSpeed = 50,
            equipmentMelded = true,
            modifiers = listOf(StatModifier(StatTarget.RESISTANCE_FIRE, 20)),
            naturalAttacks = listOf(
                NaturalAttackDef(
                    id = "fire_slam_m",
                    name = "Slam",
                    kind = NaturalAttackKind.SLAM,
                    count = 2,
                    damageBySize = d6BySize,
                    damageTypes = setOf("bludgeoning"),
                    notes = "Burn (Ex); cold vulnerability",
                ),
            ),
        ),
        TransformationDef(
            id = "elemental_body_medium_water",
            name = "Elemental Body: Medium Water",
            source = "Elemental Body / Wild Shape",
            targetSize = Size.MEDIUM,
            description = "Medium water elemental: +4 Constitution, +5 natural armor. Swim 60 ft.",
            abilityModifiers = mapOf(Ability.CON to 4),
            naturalArmorBonus = 5,
            baseSpeed = 20,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("water_slam_m", "Slam", NaturalAttackKind.SLAM, d6BySize, count = 2, damageTypes = setOf("bludgeoning")),
            ),
        ),

        // Large elementals (Elemental Body III / Wild Shape 10th)
        TransformationDef(
            id = "elemental_body_large_air",
            name = "Elemental Body: Large Air",
            source = "Elemental Body / Wild Shape",
            targetSize = Size.LARGE,
            description = "Large air elemental: +2 Strength, +4 Dexterity, +4 natural armor. " +
                "Immune to bleed/crits/sneak attacks while elemental (not modeled).",
            abilityModifiers = mapOf(Ability.STR to 2, Ability.DEX to 4),
            naturalArmorBonus = 4,
            baseSpeed = 0,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("air_slam_l", "Slam", NaturalAttackKind.SLAM, d6BySize, count = 2, damageTypes = setOf("bludgeoning")),
            ),
        ),
        TransformationDef(
            id = "elemental_body_large_earth",
            name = "Elemental Body: Large Earth",
            source = "Elemental Body / Wild Shape",
            targetSize = Size.LARGE,
            description = "Large earth elemental: +6 Strength, −2 Dexterity, +2 Constitution, +6 natural armor.",
            abilityModifiers = mapOf(Ability.STR to 6, Ability.DEX to -2, Ability.CON to 2),
            naturalArmorBonus = 6,
            baseSpeed = 20,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("earth_slam_l", "Slam", NaturalAttackKind.SLAM, d8BySize, count = 2, damageTypes = setOf("bludgeoning")),
            ),
        ),
        TransformationDef(
            id = "elemental_body_large_fire",
            name = "Elemental Body: Large Fire",
            source = "Elemental Body / Wild Shape",
            targetSize = Size.LARGE,
            description = "Large fire elemental: +4 Dexterity, +2 Constitution, +4 natural armor, resist fire 20.",
            abilityModifiers = mapOf(Ability.DEX to 4, Ability.CON to 2),
            naturalArmorBonus = 4,
            baseSpeed = 50,
            equipmentMelded = true,
            modifiers = listOf(StatModifier(StatTarget.RESISTANCE_FIRE, 20)),
            naturalAttacks = listOf(
                NaturalAttackDef(
                    id = "fire_slam_l",
                    name = "Slam",
                    kind = NaturalAttackKind.SLAM,
                    count = 2,
                    damageBySize = d6BySize,
                    damageTypes = setOf("bludgeoning"),
                    notes = "Burn (Ex); cold vulnerability",
                ),
            ),
        ),
        TransformationDef(
            id = "elemental_body_large_water",
            name = "Elemental Body: Large Water",
            source = "Elemental Body / Wild Shape",
            targetSize = Size.LARGE,
            description = "Large water elemental: +2 Strength, −2 Dexterity, +6 Constitution, +6 natural armor.",
            abilityModifiers = mapOf(Ability.STR to 2, Ability.DEX to -2, Ability.CON to 6),
            naturalArmorBonus = 6,
            baseSpeed = 20,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("water_slam_l", "Slam", NaturalAttackKind.SLAM, d8BySize, count = 2, damageTypes = setOf("bludgeoning")),
            ),
        ),

        // Huge elementals (Elemental Body IV / Wild Shape 12th)
        TransformationDef(
            id = "elemental_body_huge_air",
            name = "Elemental Body: Huge Air",
            source = "Elemental Body / Wild Shape",
            targetSize = Size.HUGE,
            description = "Huge air elemental: +4 Strength, +6 Dexterity, +4 natural armor. Fly 120 ft (perfect). DR 5/— not modeled.",
            abilityModifiers = mapOf(Ability.STR to 4, Ability.DEX to 6),
            naturalArmorBonus = 4,
            baseSpeed = 0,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("air_slam_h", "Slam", NaturalAttackKind.SLAM, d8BySize, count = 2, damageTypes = setOf("bludgeoning")),
            ),
        ),
        TransformationDef(
            id = "elemental_body_huge_earth",
            name = "Elemental Body: Huge Earth",
            source = "Elemental Body / Wild Shape",
            targetSize = Size.HUGE,
            description = "Huge earth elemental: +8 Strength, −2 Dexterity, +4 Constitution, +6 natural armor. DR 5/— not modeled.",
            abilityModifiers = mapOf(Ability.STR to 8, Ability.DEX to -2, Ability.CON to 4),
            naturalArmorBonus = 6,
            baseSpeed = 20,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("earth_slam_h", "Slam", NaturalAttackKind.SLAM, d8BySize, count = 2, damageTypes = setOf("bludgeoning")),
            ),
        ),
        TransformationDef(
            id = "elemental_body_huge_fire",
            name = "Elemental Body: Huge Fire",
            source = "Elemental Body / Wild Shape",
            targetSize = Size.HUGE,
            description = "Huge fire elemental: +6 Dexterity, +4 Constitution, +4 natural armor, resist fire 20. DR 5/— not modeled.",
            abilityModifiers = mapOf(Ability.DEX to 6, Ability.CON to 4),
            naturalArmorBonus = 4,
            baseSpeed = 60,
            equipmentMelded = true,
            modifiers = listOf(StatModifier(StatTarget.RESISTANCE_FIRE, 20)),
            naturalAttacks = listOf(
                NaturalAttackDef(
                    id = "fire_slam_h",
                    name = "Slam",
                    kind = NaturalAttackKind.SLAM,
                    count = 2,
                    damageBySize = d8BySize,
                    damageTypes = setOf("bludgeoning"),
                    notes = "Burn (Ex); cold vulnerability",
                ),
            ),
        ),
        TransformationDef(
            id = "elemental_body_huge_water",
            name = "Elemental Body: Huge Water",
            source = "Elemental Body / Wild Shape",
            targetSize = Size.HUGE,
            description = "Huge water elemental: +4 Strength, −2 Dexterity, +8 Constitution, +6 natural armor. Swim 120 ft. DR 5/— not modeled.",
            abilityModifiers = mapOf(Ability.STR to 4, Ability.DEX to -2, Ability.CON to 8),
            naturalArmorBonus = 6,
            baseSpeed = 20,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("water_slam_h", "Slam", NaturalAttackKind.SLAM, d8BySize, count = 2, damageTypes = setOf("bludgeoning")),
            ),
        ),

        // --- Plant Shape / Wild Shape (druid 8th+) ---
        // Ability packages from Plant Shape I–III. Size unlocks: Small/Medium 8th, Large 10th, Huge 12th.

        TransformationDef(
            id = "plant_shape_mandragora",
            name = "Plant Shape: Mandragora",
            source = "Plant Shape / Wild Shape",
            targetSize = Size.SMALL,
            description = "Small plant: +2 Constitution, +2 natural armor, speed 30 ft., bite and two vines (grab text only).",
            abilityModifiers = mapOf(Ability.CON to 2),
            naturalArmorBonus = 2,
            baseSpeed = 30,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("mandragora_bite", "Bite", NaturalAttackKind.BITE, d4BySize, damageTypes = setOf("piercing", "slashing", "bludgeoning")),
                NaturalAttackDef(
                    id = "mandragora_vine",
                    name = "Vine",
                    kind = NaturalAttackKind.TENTACLE,
                    count = 2,
                    role = NaturalAttackRole.SECONDARY,
                    damageBySize = d4BySize,
                    damageTypes = setOf("bludgeoning"),
                    notes = "Grab",
                ),
            ),
        ),
        TransformationDef(
            id = "plant_shape_violet_fungus",
            name = "Plant Shape: Violet Fungus",
            source = "Plant Shape / Wild Shape",
            targetSize = Size.MEDIUM,
            description = "Medium plant: +2 Strength, +2 Constitution, +2 natural armor, speed 10 ft., 4 tentacles (rot/poison text only).",
            abilityModifiers = mapOf(Ability.STR to 2, Ability.CON to 2),
            naturalArmorBonus = 2,
            baseSpeed = 10,
            equipmentMelded = true,
            naturalAttacks = listOf(
                NaturalAttackDef(
                    id = "violet_fungus_tentacle",
                    name = "Tentacle",
                    kind = NaturalAttackKind.TENTACLE,
                    count = 4,
                    role = NaturalAttackRole.PRIMARY,
                    damageBySize = d4BySize,
                    damageTypes = setOf("bludgeoning"),
                    notes = "Poison (rot)",
                ),
            ),
        ),
        TransformationDef(
            id = "plant_shape_assassin_vine",
            name = "Plant Shape: Assassin Vine",
            source = "Plant Shape / Wild Shape",
            targetSize = Size.LARGE,
            description = "Large plant: +4 Strength, +2 Constitution, +4 natural armor, speed 5 ft., slam (grab/constrict text only).",
            abilityModifiers = mapOf(Ability.STR to 4, Ability.CON to 2),
            naturalArmorBonus = 4,
            baseSpeed = 5,
            equipmentMelded = true,
            naturalAttacks = listOf(
                NaturalAttackDef(
                    id = "assassin_vine_slam",
                    name = "Slam",
                    kind = NaturalAttackKind.SLAM,
                    damageBySize = d8BySize,
                    damageTypes = setOf("bludgeoning"),
                    notes = "Grab; constrict",
                ),
            ),
        ),
        TransformationDef(
            id = "plant_shape_shambling_mound",
            name = "Plant Shape: Shambling Mound",
            source = "Plant Shape / Wild Shape",
            targetSize = Size.LARGE,
            description = "Large plant: +4 Strength, +2 Constitution, +4 natural armor, speed 20 ft., 2 slams (grab). " +
                "Electricity healing/resist is encounter text only.",
            abilityModifiers = mapOf(Ability.STR to 4, Ability.CON to 2),
            naturalArmorBonus = 4,
            baseSpeed = 20,
            equipmentMelded = true,
            naturalAttacks = listOf(
                NaturalAttackDef(
                    id = "shambler_slam",
                    name = "Slam",
                    kind = NaturalAttackKind.SLAM,
                    count = 2,
                    damageBySize = d8BySize,
                    damageTypes = setOf("bludgeoning"),
                    notes = "Grab",
                ),
            ),
        ),
        TransformationDef(
            id = "plant_shape_tendriculos",
            name = "Plant Shape: Tendriculos",
            source = "Plant Shape / Wild Shape",
            targetSize = Size.HUGE,
            description = "Huge plant: +8 Strength, −2 Dexterity, +4 Constitution, +6 natural armor, speed 20 ft., " +
                "bite and 2 tendrils (grab/swallow whole text only).",
            abilityModifiers = mapOf(Ability.STR to 8, Ability.DEX to -2, Ability.CON to 4),
            naturalArmorBonus = 6,
            baseSpeed = 20,
            equipmentMelded = true,
            naturalAttacks = listOf(
                NaturalAttackDef(
                    id = "tendriculos_bite",
                    name = "Bite",
                    kind = NaturalAttackKind.BITE,
                    damageBySize = d8BySize,
                    damageTypes = setOf("piercing", "slashing", "bludgeoning"),
                    notes = "Grab; swallow whole",
                ),
                NaturalAttackDef(
                    id = "tendriculos_tendril",
                    name = "Tendril",
                    kind = NaturalAttackKind.TENTACLE,
                    count = 2,
                    role = NaturalAttackRole.SECONDARY,
                    damageBySize = d6BySize,
                    damageTypes = setOf("bludgeoning"),
                    notes = "Grab",
                ),
            ),
        ),

        TransformationDef(
            id = "form_of_the_dragon_i",
            name = "Form of the Dragon I",
            source = "Spell",
            targetSize = Size.MEDIUM,
            description = "Medium dragon form: +4 Strength, +2 Constitution, +4 natural armor, bite, claws, wings, and tail slap.",
            abilityModifiers = mapOf(Ability.STR to 4, Ability.CON to 2),
            naturalArmorBonus = 4,
            baseSpeed = 40,
            equipmentMelded = true,
            naturalAttacks = listOf(
                attack("dragon_bite", "Bite", NaturalAttackKind.BITE, d8BySize, damageTypes = setOf("piercing", "slashing", "bludgeoning")),
                attack("dragon_claw", "Claw", NaturalAttackKind.CLAW, d6BySize, count = 2, damageTypes = setOf("slashing")),
                attack("dragon_wing", "Wing", NaturalAttackKind.WING, d4BySize, count = 2, role = NaturalAttackRole.SECONDARY, damageTypes = setOf("bludgeoning")),
                attack("dragon_tail", "Tail Slap", NaturalAttackKind.TAIL, d6BySize, role = NaturalAttackRole.SECONDARY, damageTypes = setOf("bludgeoning")),
            ),
        ),
    )
}

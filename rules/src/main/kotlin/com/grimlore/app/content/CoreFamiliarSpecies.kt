package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.FamiliarSpeciesDef
import com.grimlore.app.model.MovementMode
import com.grimlore.app.model.NaturalAttackDef
import com.grimlore.app.model.NaturalAttackKind
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.Size
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/** Core Rulebook familiar list backed by the ordinary-animal blocks in Bestiary pages 131-133. */
object CoreFamiliarSpecies {
    private const val SOURCE = "Pathfinder RPG Bestiary"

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
        id = "familiar_$id",
        name = name,
        kind = kind,
        count = count,
        damageBySize = mapOf(size to damage),
        notes = notes,
    )

    private fun skill(skillId: String, amount: Int) = StatModifier(
        target = StatTarget.SKILL,
        amount = amount,
        skillId = skillId,
        bonusType = BonusType.UNTYPED,
    )

    private fun save(save: SavingThrow, amount: Int) = StatModifier(
        target = when (save) {
            SavingThrow.FORTITUDE -> StatTarget.SAVE_FORTITUDE
            SavingThrow.REFLEX -> StatTarget.SAVE_REFLEX
            SavingThrow.WILL -> StatTarget.SAVE_WILL
        },
        amount = amount,
    )

    val all: List<FamiliarSpeciesDef> = listOf(
        FamiliarSpeciesDef(
            id = "bat", name = "Bat", source = SOURCE, size = Size.DIMINUTIVE,
            movementSpeeds = mapOf(MovementMode.LAND to 5, MovementMode.FLY to 40),
            abilityScores = scores(1, 15, 6, 2, 14, 5),
            naturalAttacks = listOf(attack("bat_bite", "Bite", NaturalAttackKind.BITE, Size.DIMINUTIVE, "1d3")),
            skillRanks = mapOf("fly" to 1),
            skillModifiers = mapOf("fly" to 4, "perception" to 4),
            retainedFeatIds = setOf("weapon_finesse"),
            specialQualities = listOf("Blindsense 20 ft.", "Low-light vision", "Fly maneuverability: good"),
            animalKind = "bats",
            masterBenefit = "+3 on Fly checks",
            masterModifiers = listOf(skill("fly", 3)),
        ),
        FamiliarSpeciesDef(
            id = "cat", name = "Cat", source = SOURCE, size = Size.TINY,
            movementSpeeds = mapOf(MovementMode.LAND to 30),
            abilityScores = scores(3, 15, 8, 2, 12, 7),
            naturalAttacks = listOf(
                attack("cat_claw", "Claws", NaturalAttackKind.CLAW, Size.TINY, "1d2", count = 2),
                attack("cat_bite", "Bite", NaturalAttackKind.BITE, Size.TINY, "1d3"),
            ),
            skillRanks = mapOf("perception" to 1),
            skillModifiers = mapOf("climb" to 4, "stealth" to 4),
            retainedFeatIds = setOf("weapon_finesse"),
            specialQualities = listOf("Low-light vision", "Scent"), animalKind = "felines",
            masterBenefit = "+3 on Stealth checks", masterModifiers = listOf(skill("stealth", 3)),
        ),
        FamiliarSpeciesDef(
            id = "hawk", name = "Hawk", source = SOURCE, size = Size.TINY,
            movementSpeeds = mapOf(MovementMode.LAND to 10, MovementMode.FLY to 60),
            abilityScores = scores(6, 17, 11, 2, 14, 7),
            naturalAttacks = listOf(attack("hawk_talons", "Talons", NaturalAttackKind.CLAW, Size.TINY, "1d4", count = 2)),
            skillRanks = mapOf("perception" to 1), skillModifiers = mapOf("perception" to 8),
            retainedFeatIds = setOf("weapon_finesse"),
            specialQualities = listOf("Low-light vision", "Fly maneuverability: average"), animalKind = "birds",
            masterBenefit = "+3 on sight-based and opposed Perception checks in bright light",
        ),
        FamiliarSpeciesDef(
            id = "lizard", name = "Lizard", source = SOURCE, size = Size.TINY,
            movementSpeeds = mapOf(MovementMode.LAND to 20, MovementMode.CLIMB to 20),
            abilityScores = scores(3, 15, 8, 1, 12, 2),
            naturalAttacks = listOf(attack("lizard_bite", "Bite", NaturalAttackKind.BITE, Size.TINY, "1d4")),
            skillRanks = mapOf("stealth" to 1), skillModifiers = mapOf("acrobatics" to 8, "climb" to 8),
            retainedFeatIds = setOf("weapon_finesse"), specialQualities = listOf("Low-light vision"),
            animalKind = "reptiles", masterBenefit = "+3 on Climb checks", masterModifiers = listOf(skill("climb", 3)),
        ),
        FamiliarSpeciesDef(
            id = "monkey", name = "Monkey", source = SOURCE, size = Size.TINY,
            movementSpeeds = mapOf(MovementMode.LAND to 30, MovementMode.CLIMB to 30),
            abilityScores = scores(3, 15, 10, 2, 12, 5),
            naturalAttacks = listOf(attack("monkey_bite", "Bite", NaturalAttackKind.BITE, Size.TINY, "1d3")),
            skillRanks = mapOf("perception" to 1), skillModifiers = mapOf("acrobatics" to 8, "climb" to 8),
            retainedFeatIds = setOf("weapon_finesse"), specialQualities = listOf("Low-light vision"),
            animalKind = "simians", masterBenefit = "+3 on Acrobatics checks", masterModifiers = listOf(skill("acrobatics", 3)),
        ),
        FamiliarSpeciesDef(
            id = "owl", name = "Owl", source = SOURCE, size = Size.TINY,
            movementSpeeds = mapOf(MovementMode.LAND to 10, MovementMode.FLY to 60),
            abilityScores = scores(6, 17, 11, 2, 15, 6),
            naturalAttacks = listOf(attack("owl_talons", "Talons", NaturalAttackKind.CLAW, Size.TINY, "1d4", count = 2)),
            skillRanks = mapOf("perception" to 1), skillModifiers = mapOf("perception" to 4, "stealth" to 4),
            retainedFeatIds = setOf("weapon_finesse"),
            specialQualities = listOf("Low-light vision", "Fly maneuverability: average"), animalKind = "birds",
            masterBenefit = "+3 on sight-based and opposed Perception checks in shadows or darkness",
        ),
        FamiliarSpeciesDef(
            id = "rat", name = "Rat", source = SOURCE, size = Size.TINY,
            movementSpeeds = mapOf(MovementMode.LAND to 15, MovementMode.CLIMB to 15, MovementMode.SWIM to 15),
            abilityScores = scores(2, 15, 11, 2, 13, 2),
            naturalAttacks = listOf(attack("rat_bite", "Bite", NaturalAttackKind.BITE, Size.TINY, "1d3")),
            skillRanks = mapOf("stealth" to 1), skillModifiers = mapOf("climb" to 8, "stealth" to 4, "swim" to 8),
            retainedFeatIds = setOf("weapon_finesse"), specialQualities = listOf("Low-light vision", "Scent"),
            animalKind = "rodents", masterBenefit = "+2 on Fortitude saves",
            masterModifiers = listOf(save(SavingThrow.FORTITUDE, 2)),
        ),
        FamiliarSpeciesDef(
            id = "raven", name = "Raven", source = SOURCE, size = Size.TINY,
            movementSpeeds = mapOf(MovementMode.LAND to 10, MovementMode.FLY to 40),
            abilityScores = scores(2, 15, 8, 2, 15, 7),
            naturalAttacks = listOf(attack("raven_bite", "Bite", NaturalAttackKind.BITE, Size.TINY, "1d3")),
            skillRanks = mapOf("perception" to 1), skillModifiers = mapOf("perception" to 3),
            retainedFeatIds = setOf("skill_focus", "weapon_finesse"),
            specialQualities = listOf("Low-light vision", "Fly maneuverability: average"), animalKind = "birds",
            masterBenefit = "+3 on Appraise checks", masterModifiers = listOf(skill("appraise", 3)),
            canSpeakOneMasterLanguage = true,
        ),
        FamiliarSpeciesDef(
            id = "viper", name = "Viper", source = SOURCE, size = Size.TINY,
            movementSpeeds = mapOf(MovementMode.LAND to 20, MovementMode.CLIMB to 20, MovementMode.SWIM to 20),
            naturalArmorBonus = 1, abilityScores = scores(4, 17, 8, 1, 13, 2),
            naturalAttacks = listOf(attack(
                "viper_bite", "Bite", NaturalAttackKind.BITE, Size.TINY, "1d2",
                notes = "Poison—injury; Fort DC 9; 1/round for 6 rounds; 1d2 Con; cure 1 save.",
            )),
            skillRanks = mapOf("perception" to 1),
            skillModifiers = mapOf("climb" to 8, "perception" to 4, "stealth" to 4, "swim" to 8),
            retainedFeatIds = setOf("weapon_finesse"), specialQualities = listOf("Low-light vision", "Scent", "Cannot be tripped"),
            animalKind = "reptiles", masterBenefit = "+3 on Bluff checks", masterModifiers = listOf(skill("bluff", 3)),
        ),
        FamiliarSpeciesDef(
            id = "toad", name = "Toad", source = SOURCE, size = Size.DIMINUTIVE,
            movementSpeeds = mapOf(MovementMode.LAND to 5), abilityScores = scores(1, 12, 6, 1, 15, 4),
            skillRanks = mapOf("stealth" to 1), skillModifiers = mapOf("perception" to 3, "stealth" to 4),
            retainedFeatIds = setOf("skill_focus"), specialQualities = listOf("Low-light vision", "Scent"),
            animalKind = "amphibians", masterBenefit = "+3 hit points", masterHitPointBonus = 3,
        ),
        FamiliarSpeciesDef(
            id = "weasel", name = "Weasel", source = SOURCE, size = Size.TINY,
            movementSpeeds = mapOf(MovementMode.LAND to 20, MovementMode.CLIMB to 20),
            naturalArmorBonus = 1, abilityScores = scores(3, 15, 10, 2, 12, 5),
            naturalAttacks = listOf(attack(
                "weasel_bite", "Bite", NaturalAttackKind.BITE, Size.TINY, "1d3",
                notes = "Attach: on a bite hit, automatically grapples and deals bite damage each round.",
            )),
            skillRanks = mapOf("escape_artist" to 1),
            skillModifiers = mapOf("acrobatics" to 8, "climb" to 8, "stealth" to 4),
            retainedFeatIds = setOf("weapon_finesse"), specialQualities = listOf("Low-light vision", "Scent", "Attach"),
            animalKind = "ermines and minks", masterBenefit = "+2 on Reflex saves",
            masterModifiers = listOf(save(SavingThrow.REFLEX, 2)),
        ),
    )

    val byId: Map<String, FamiliarSpeciesDef> = all.associateBy { it.id }
}

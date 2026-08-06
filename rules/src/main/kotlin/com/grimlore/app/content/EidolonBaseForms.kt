package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.EidolonBaseForm
import com.grimlore.app.model.EidolonBaseFormDef
import com.grimlore.app.model.MovementMode
import com.grimlore.app.model.NaturalAttackDef
import com.grimlore.app.model.NaturalAttackKind
import com.grimlore.app.model.RaceDef
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.Size

/** Advanced Player's Guide base forms; every listed free evolution is baked into the package. */
object EidolonBaseForms {
    private fun scores(str: Int, dex: Int) = AbilityScores(
        mapOf(
            Ability.STR to str,
            Ability.DEX to dex,
            Ability.CON to 13,
            Ability.INT to 7,
            Ability.WIS to 10,
            Ability.CHA to 11,
        ),
    )

    private fun attack(
        id: String,
        name: String,
        kind: NaturalAttackKind,
        mediumDamage: String,
        largeDamage: String,
        hugeDamage: String,
        count: Int = 1,
        notes: String = "",
    ) = NaturalAttackDef(
        id = "eidolon_base_$id",
        name = name,
        kind = kind,
        count = count,
        damageBySize = mapOf(
            Size.MEDIUM to mediumDamage,
            Size.LARGE to largeDamage,
            Size.HUGE to hugeDamage,
        ),
        notes = notes,
    )

    val biped = EidolonBaseFormDef(
        form = EidolonBaseForm.BIPED,
        name = "Biped",
        size = Size.MEDIUM,
        movementSpeeds = mapOf(MovementMode.LAND to 30),
        naturalArmorBonus = 2,
        abilityScores = scores(str = 16, dex = 12),
        naturalAttacks = listOf(
            attack("biped_claws", "Claws", NaturalAttackKind.CLAW, "1d4", "1d6", "1d8", count = 2),
        ),
        goodSaves = setOf(SavingThrow.FORTITUDE, SavingThrow.WILL),
        freeEvolutionIds = listOf("claws", "limbs_arms", "limbs_legs"),
    )

    val quadruped = EidolonBaseFormDef(
        form = EidolonBaseForm.QUADRUPED,
        name = "Quadruped",
        size = Size.MEDIUM,
        movementSpeeds = mapOf(MovementMode.LAND to 40),
        naturalArmorBonus = 2,
        abilityScores = scores(str = 14, dex = 14),
        naturalAttacks = listOf(
            attack("quadruped_bite", "Bite", NaturalAttackKind.BITE, "1d6", "1d8", "2d6"),
        ),
        goodSaves = setOf(SavingThrow.FORTITUDE, SavingThrow.REFLEX),
        freeEvolutionIds = listOf("bite", "limbs_legs", "limbs_legs"),
    )

    val serpentine = EidolonBaseFormDef(
        form = EidolonBaseForm.SERPENTINE,
        name = "Serpentine",
        size = Size.MEDIUM,
        movementSpeeds = mapOf(MovementMode.LAND to 20, MovementMode.CLIMB to 20),
        naturalArmorBonus = 2,
        abilityScores = scores(str = 12, dex = 16),
        naturalAttacks = listOf(
            attack("serpentine_bite", "Bite", NaturalAttackKind.BITE, "1d6", "1d8", "2d6", notes = "Reach 10 ft. from the free reach (bite) evolution."),
            attack("serpentine_tail_slap", "Tail Slap", NaturalAttackKind.TAIL, "1d6", "1d8", "2d6"),
        ),
        goodSaves = setOf(SavingThrow.REFLEX, SavingThrow.WILL),
        freeEvolutionIds = listOf("bite", "climb", "reach_bite", "tail", "tail_slap"),
    )

    val all = listOf(biped, quadruped, serpentine)
    val byForm = all.associateBy { it.form }

    fun definition(form: EidolonBaseForm?): EidolonBaseFormDef = byForm.getValue(form ?: EidolonBaseForm.QUADRUPED)
}

fun EidolonBaseFormDef.asRaceDef(): RaceDef = RaceDef(
    id = "eidolon_base_form:${form.name.lowercase()}",
    name = "$name Eidolon",
    size = size,
    baseSpeed = movementSpeeds[MovementMode.LAND] ?: 0,
    standardTraits = emptyList(),
    naturalAttacks = naturalAttacks,
)

fun eidolonStartingAbilityScores(form: EidolonBaseForm?): AbilityScores =
    EidolonBaseForms.definition(form).abilityScores

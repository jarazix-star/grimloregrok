package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.MovementMode
import com.grimlore.app.model.NaturalAttackDef
import com.grimlore.app.model.NaturalAttackKind
import com.grimlore.app.model.NaturalAttackRole
import com.grimlore.app.model.Size
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/** Core Rulebook Dragon Disciple (6th Printing, pp. 380-382). */
object DragonDiscipleEngine {
    const val BREATH_RESOURCE = "dragon_disciple_breath_weapon"
    const val FORM_RESOURCE = "dragon_disciple_dragon_form"

    fun level(character: Character): Int = character.levels.count { it.classId == "dragon_disciple" }

    fun effectiveDraconicBloodlineLevel(character: Character): Int =
        character.levels.count { it.classId == "sorcerer" } + level(character)

    fun modifiers(character: Character): List<StatModifier> {
        val level = level(character)
        if (level <= 0) return emptyList()
        return buildList {
            val naturalArmor = listOf(1, 4, 7).count { level >= it }
            if (naturalArmor > 0) {
                // The prestige-class text explicitly says these increases stack with existing
                // natural armor, so they are an untyped increase to the two applicable AC totals.
                add(StatModifier(StatTarget.ARMOR_CLASS, naturalArmor, bonusType = BonusType.UNTYPED))
                add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, naturalArmor, bonusType = BonusType.UNTYPED))
            }
            if (level >= 2) add(StatModifier(StatTarget.ABILITY_STR, 2))
            if (level >= 4) add(StatModifier(StatTarget.ABILITY_STR, 2))
            if (level >= 6) add(StatModifier(StatTarget.ABILITY_CON, 2))
            if (level >= 8) add(StatModifier(StatTarget.ABILITY_INT, 2))
        }
    }

    fun naturalAttacks(character: Character): List<NaturalAttackDef> {
        val level = level(character)
        if (level < 2) return emptyList()
        val energy = dragonProfile(character).energy
        val energyNote = if (level >= 6) " plus 1d6 $energy damage" else ""
        return listOf(
            NaturalAttackDef(
                id = "dragon_disciple_bite",
                name = "Dragon Bite",
                kind = NaturalAttackKind.BITE,
                count = 1,
                role = NaturalAttackRole.PRIMARY,
                damageBySize = mapOf(
                    Size.FINE to "1d2", Size.DIMINUTIVE to "1d3", Size.TINY to "1d4",
                    Size.SMALL to "1d4", Size.MEDIUM to "1d6", Size.LARGE to "1d8",
                    Size.HUGE to "2d6", Size.GARGANTUAN to "2d8", Size.COLOSSAL to "4d6",
                ),
                damageTypes = setOf("piercing", "slashing", "bludgeoning"),
                notes = "Available whenever the draconic claws are active; add 1-1/2 Strength$energyNote.",
                strengthMultiplier = 1.5,
            ),
        )
    }

    fun breathUsesPerDay(character: Character): Int {
        if (level(character) < 3) return 0
        return when {
            effectiveDraconicBloodlineLevel(character) >= 20 -> 3
            effectiveDraconicBloodlineLevel(character) >= 17 -> 2
            else -> 1
        }
    }

    fun dragonFormUsesPerDay(character: Character): Int = when {
        level(character) >= 10 -> 2
        level(character) >= 7 -> 1
        else -> 0
    }

    fun movementSpeeds(character: Character): Map<MovementMode, Int> =
        if (level(character) >= 9) mapOf(MovementMode.FLY to 90) else emptyMap()

    fun specialSenses(character: Character): List<String> = when {
        level(character) >= 10 -> listOf("Blindsense 60 ft.")
        level(character) >= 5 -> listOf("Blindsense 30 ft.")
        else -> emptyList()
    }

    fun classActions(character: Character, charismaModifier: Int): List<ClassOptionActionSummary> {
        val level = level(character)
        if (level <= 0) return emptyList()
        val profile = dragonProfile(character)
        val effectiveLevel = effectiveDraconicBloodlineLevel(character)
        return buildList {
            if (level >= 3) add(
                ClassOptionActionSummary(
                    id = "dragon_disciple_breath_weapon",
                    category = "Dragon Disciple",
                    name = "Breath Weapon",
                    action = "Standard; ${profile.shape}",
                    resourceId = BREATH_RESOURCE,
                    damage = "${effectiveLevel}d6 ${profile.energy}",
                    saveDc = 10 + effectiveLevel / 2 + charismaModifier,
                    effect = "Reflex half. Uses the selected draconic bloodline type.",
                ),
            )
            if (level >= 7) add(
                ClassOptionActionSummary(
                    id = "dragon_disciple_dragon_form",
                    category = "Dragon Disciple",
                    name = "Dragon Form",
                    action = "Standard",
                    resourceId = FORM_RESOURCE,
                    effect = if (level >= 10) {
                        "Assume the selected dragon type as form of the dragon II; activate that form under Current Form."
                    } else {
                        "Assume the selected dragon type as form of the dragon I; activate that form under Current Form."
                    },
                ),
            )
            if (level >= 9) add(
                ClassOptionActionSummary(
                    id = "dragon_disciple_wings",
                    category = "Dragon Disciple",
                    name = "Wings",
                    action = "Passive",
                    resourceId = null,
                    resourceCost = 0,
                    effect = "Permanent wings grant a 90-foot fly speed with average maneuverability.",
                ),
            )
        }
    }

    private data class DragonProfile(val energy: String, val shape: String)

    private fun dragonProfile(character: Character): DragonProfile = when (
        SorcererBloodlineEngine.selectedDragonType(character)
    ) {
        "black" -> DragonProfile("acid", "60-ft. line")
        "blue" -> DragonProfile("electricity", "60-ft. line")
        "green" -> DragonProfile("acid", "30-ft. cone")
        "red" -> DragonProfile("fire", "30-ft. cone")
        "white" -> DragonProfile("cold", "30-ft. cone")
        "brass" -> DragonProfile("fire", "60-ft. line")
        "bronze" -> DragonProfile("electricity", "60-ft. line")
        "copper" -> DragonProfile("acid", "60-ft. line")
        "gold" -> DragonProfile("fire", "30-ft. cone")
        "silver" -> DragonProfile("cold", "30-ft. cone")
        else -> DragonProfile("selected energy", "selected cone or line")
    }
}

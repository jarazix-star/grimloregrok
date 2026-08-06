package com.grimlore.app.engine

import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ResourceRecovery

/** Occult Adventures pp.121-122: Mindblade Psychic Pool and manifested-weapon calculations. */
object MindbladeEngine {
    const val RESOURCE_ID = "mindblade_psychic_pool"

    fun mindbladeLevel(character: Character): Int = if (
        character.levels.any { it.classId == "magus" && "magus_mindblade" in it.archetypeIds }
    ) {
        character.levels.count { it.classId == "magus" }
    } else {
        0
    }

    fun poolMaximum(level: Int, intMod: Int): Int = (level / 2 + intMod).coerceAtLeast(1)

    /** Enhancement bonus proper; it reaches +5 at 12th level and cannot be traded below +1. */
    fun baseEnhancement(level: Int): Int = when {
        level >= 12 -> 5
        level >= 9 -> 4
        level >= 6 -> 3
        level >= 3 -> 2
        else -> 1
    }

    /** Extra capacity at 15th and 18th level may be spent only on weapon special abilities. */
    fun specialAbilityOnlyBonus(level: Int): Int = (if (level >= 15) 1 else 0) + (if (level >= 18) 1 else 0)

    fun dualWeaponEnhancement(level: Int): Int? = when {
        level < 7 -> null
        level >= 12 -> (baseEnhancement(level) - 2).coerceAtLeast(1)
        else -> (baseEnhancement(level) - 1).coerceAtLeast(1)
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.NIGHT_REST,
        val source: String = "Mindblade Psychic Pool",
    )

    fun resourcePools(character: Character, intMod: Int, features: Set<String>): List<PoolDef> {
        val level = mindbladeLevel(character)
        if (level <= 0 || "magus_mindblade_psychic_pool" !in features) return emptyList()
        return listOf(
            PoolDef(
                id = RESOURCE_ID,
                name = "Psychic Pool",
                maximum = poolMaximum(level, intMod),
                recoveryText = "Refreshes after rest. Manifested-weapon points are committed, not lost; " +
                    "restore them when the weapon vanishes or is dismissed.",
            ),
        )
    }

    fun classActions(character: Character, features: Set<String>): List<ClassOptionActionSummary> {
        val level = mindbladeLevel(character)
        if (level <= 0 || "magus_mindblade_psychic_pool" !in features) return emptyList()
        val action = if (level >= 8) "Swift" else "Standard"
        val base = baseEnhancement(level)
        val specialOnly = specialAbilityOnlyBonus(level)
        val capacityText = if (specialOnly == 0) {
            "+$base enhancement capacity"
        } else {
            "+$base enhancement, plus +$specialOnly special-ability-only capacity"
        }
        fun manifest(id: String, name: String, cost: Int, size: String) = ClassOptionActionSummary(
            id = id,
            category = "Mindblade",
            name = name,
            action = action,
            resourceId = RESOURCE_ID,
            resourceCost = cost,
            effect = "Manifest a $size melee weapon indefinitely ($capacityText). Points remain committed " +
                "until the weapon vanishes or is dismissed.",
        )
        return buildList {
            add(manifest("mindblade_manifest_light", "Manifest Light Weapon", 1, "light"))
            add(manifest("mindblade_manifest_one_handed", "Manifest One-Handed Weapon", 2, "one-handed"))
            add(manifest("mindblade_manifest_two_handed", "Manifest Two-Handed Weapon", 3, "two-handed"))
            add(
                ClassOptionActionSummary(
                    id = "mindblade_dismiss_weapon",
                    category = "Mindblade",
                    name = "Dismiss Psychic Weapon",
                    action = "Free",
                    resourceId = RESOURCE_ID,
                    resourceCost = 0,
                    effect = "Dismiss a held psychic weapon and restore every psychic-pool point committed to it.",
                ),
            )
            if (level >= 7) {
                add(
                    ClassOptionActionSummary(
                        id = "mindblade_dual_weapons",
                        category = "Mindblade",
                        name = "Dual Psychic Weapons",
                        action = "Passive",
                        resourceCost = 0,
                        effect = "Maintain two psychic weapons or a psychic double weapon. Each uses +" +
                            "${dualWeaponEnhancement(level)} enhancement before special abilities; spell combat " +
                            "works while two-weapon fighting.",
                    ),
                )
            }
            if (level >= 13) {
                add(manifest("mindblade_dual_manifest_light", "Manifest Two Light Weapons", 2, "pair of light"))
                add(manifest("mindblade_dual_manifest_one_handed", "Manifest Two One-Handed Weapons", 4, "pair of one-handed"))
                add(manifest("mindblade_dual_manifest_two_handed", "Manifest Two Two-Handed Weapons", 6, "pair of two-handed"))
            }
        }
    }
}

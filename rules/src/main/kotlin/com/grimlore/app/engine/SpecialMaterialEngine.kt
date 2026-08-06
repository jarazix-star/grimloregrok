package com.grimlore.app.engine

import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.DamageReduction
import com.grimlore.app.model.EquipmentEntry
import com.grimlore.app.model.ItemDef

/** Core Rulebook pp. 154-155 special materials. The persisted character stores only the stable
 * [SpecialMaterialDef.id]; all cost and combat effects are derived so rule corrections migrate
 * existing characters automatically. */
data class SpecialMaterialDef(
    val id: String,
    val name: String,
    val description: String,
    val hardness: Int,
    val hitPointsPerInch: Int,
)

data class SpecialMaterialProfile(
    val material: SpecialMaterialDef,
    val displayName: String,
    val marketPriceGp: Double,
    val weight: Double,
    val masterworkIncluded: Boolean = false,
    val attackBonus: Int = 0,
    val damagePenalty: Int = 0,
    val armorCheckPenalty: Int? = null,
    val maxDex: Int? = null,
    val arcaneSpellFailure: Int? = null,
    val movementArmorCategory: ArmorProficiency? = null,
    val damageReduction: DamageReduction? = null,
    val drBypassMaterials: Set<String> = emptySet(),
    val ignoresHardnessBelow: Int? = null,
    val magicEnhancementPriceSurchargeGp: Double = 0.0,
)

object SpecialMaterialEngine {
    const val ADAMANTINE = "adamantine"
    const val DARKWOOD = "darkwood"
    const val DRAGONHIDE = "dragonhide"
    const val COLD_IRON = "cold_iron"
    const val MITHRAL = "mithral"
    const val ALCHEMICAL_SILVER = "alchemical_silver"

    val definitions: List<SpecialMaterialDef> = listOf(
        SpecialMaterialDef(ADAMANTINE, "Adamantine", "Masterwork metal; weapons ignore hardness below 20 and armor grants DR/-.", 20, 40),
        SpecialMaterialDef(DARKWOOD, "Darkwood", "Masterwork wood at half weight; darkwood shields reduce armor check penalty by 2.", 5, 10),
        SpecialMaterialDef(DRAGONHIDE, "Dragonhide", "Nonmetal masterwork armor usable by druids.", 10, 10),
        SpecialMaterialDef(COLD_IRON, "Cold Iron", "Rare iron that bypasses DR/cold iron; enchanting it costs 2,000 gp extra.", 10, 30),
        SpecialMaterialDef(MITHRAL, "Mithral", "Masterwork metal at half weight; armor is one category lighter for movement and limitations.", 15, 30),
        SpecialMaterialDef(ALCHEMICAL_SILVER, "Alchemical Silver", "Silver-bonded steel that bypasses DR/silver; piercing/slashing damage takes -1.", 8, 10),
    )
    val byId: Map<String, SpecialMaterialDef> = definitions.associateBy { it.id }

    fun availableFor(item: ItemDef): List<SpecialMaterialDef> = definitions.filter { profile(item, it.id) != null }

    fun profile(item: ItemDef, materialId: String?): SpecialMaterialProfile? {
        val material = materialId?.let(byId::get) ?: return null
        val metal = isPrimarilyMetal(item)
        val wood = isPrimarilyWood(item)
        val weapon = item as? ItemDef.Weapon
        val armor = item as? ItemDef.Armor
        val isShield = armor?.proficiency == ArmorProficiency.SHIELD

        return when (material.id) {
            ADAMANTINE -> when {
                weapon != null && metal -> baseProfile(item, material, item.cost + 3_000.0).copy(
                    masterworkIncluded = true,
                    attackBonus = 1,
                    drBypassMaterials = setOf("adamantine"),
                    ignoresHardnessBelow = 20,
                )
                armor != null && metal && !isShield -> {
                    val surcharge = when (armor.proficiency) {
                        ArmorProficiency.LIGHT -> 5_000.0
                        ArmorProficiency.MEDIUM -> 10_000.0
                        ArmorProficiency.HEAVY -> 15_000.0
                        else -> return null
                    }
                    val dr = when (armor.proficiency) {
                        ArmorProficiency.LIGHT -> 1
                        ArmorProficiency.MEDIUM -> 2
                        ArmorProficiency.HEAVY -> 3
                        else -> 0
                    }
                    baseProfile(item, material, item.cost + surcharge).copy(
                        masterworkIncluded = true,
                        armorCheckPenalty = (armor.armorCheckPenalty + 1).coerceAtMost(0),
                        maxDex = armor.maxDex,
                        arcaneSpellFailure = armor.arcaneSpellFailure,
                        movementArmorCategory = armor.proficiency,
                        damageReduction = DamageReduction(dr, "-"),
                    )
                }
                else -> null
            }
            DARKWOOD -> when {
                weapon != null && wood -> baseProfile(item, material, item.cost + 300.0 + item.weight * 10.0, 0.5).copy(
                    masterworkIncluded = true,
                    attackBonus = 1,
                )
                armor != null && wood -> baseProfile(item, material, item.cost + 150.0 + item.weight * 10.0, 0.5).copy(
                    masterworkIncluded = true,
                    armorCheckPenalty = (armor.armorCheckPenalty + if (isShield) 2 else 1).coerceAtMost(0),
                    maxDex = armor.maxDex,
                    arcaneSpellFailure = armor.arcaneSpellFailure,
                    movementArmorCategory = armor.proficiency,
                )
                else -> null
            }
            DRAGONHIDE -> if (armor != null && isDragonhideEligible(armor)) {
                baseProfile(item, material, 2.0 * (item.cost + 150.0)).copy(
                    masterworkIncluded = true,
                    armorCheckPenalty = (armor.armorCheckPenalty + 1).coerceAtMost(0),
                    maxDex = armor.maxDex,
                    arcaneSpellFailure = armor.arcaneSpellFailure,
                    movementArmorCategory = armor.proficiency,
                )
            } else null
            COLD_IRON -> if (weapon != null && metal) {
                baseProfile(item, material, item.cost * 2.0).copy(
                    drBypassMaterials = setOf("cold iron"),
                    magicEnhancementPriceSurchargeGp = 2_000.0,
                )
            } else null
            MITHRAL -> when {
                weapon != null && metal -> baseProfile(item, material, item.cost + item.weight * 500.0, 0.5).copy(
                    masterworkIncluded = true,
                    attackBonus = 1,
                    drBypassMaterials = setOf("silver"),
                )
                armor != null && metal -> {
                    val surcharge = when (armor.proficiency) {
                        ArmorProficiency.LIGHT, ArmorProficiency.SHIELD -> 1_000.0
                        ArmorProficiency.MEDIUM -> 4_000.0
                        ArmorProficiency.HEAVY -> 9_000.0
                        else -> return null
                    }
                    baseProfile(item, material, item.cost + surcharge, 0.5).copy(
                        masterworkIncluded = true,
                        armorCheckPenalty = (armor.armorCheckPenalty + 3).coerceAtMost(0),
                        maxDex = armor.maxDex?.plus(2),
                        arcaneSpellFailure = (armor.arcaneSpellFailure - 10).coerceAtLeast(0),
                        movementArmorCategory = when (armor.proficiency) {
                            ArmorProficiency.HEAVY -> ArmorProficiency.MEDIUM
                            ArmorProficiency.MEDIUM -> ArmorProficiency.LIGHT
                            else -> armor.proficiency
                        },
                    )
                }
                else -> null
            }
            ALCHEMICAL_SILVER -> if (weapon != null && metal) {
                val surcharge = when (weaponWieldCategory(weapon)) {
                    WeaponWieldCategory.LIGHT -> 20.0
                    WeaponWieldCategory.ONE_HANDED -> 90.0
                    WeaponWieldCategory.TWO_HANDED -> 180.0
                }
                baseProfile(item, material, item.cost + surcharge).copy(
                    damagePenalty = if (weapon.damageTypes.any { it.equals("piercing", true) || it.equals("slashing", true) }) -1 else 0,
                    drBypassMaterials = setOf("silver"),
                )
            } else null
            else -> null
        }
    }

    fun profile(entry: EquipmentEntry, item: ItemDef): SpecialMaterialProfile? = profile(item, entry.specialMaterialId)

    fun effectiveWeight(entry: EquipmentEntry, item: ItemDef): Double =
        (profile(entry, item)?.weight ?: item.weight) * entry.quantity

    fun effectiveName(entry: EquipmentEntry, item: ItemDef): String {
        val base = entry.customMagicName.ifBlank { item.name }
        val material = profile(entry, item)?.material?.name ?: return base
        return if (base.startsWith(material, ignoreCase = true)) base else "$material $base"
    }

    fun effectiveArmorCheckPenalty(entry: EquipmentEntry, armor: ItemDef.Armor): Int =
        profile(entry, armor)?.armorCheckPenalty ?: armor.armorCheckPenalty

    fun effectiveArmorMaxDex(entry: EquipmentEntry, armor: ItemDef.Armor): Int? =
        profile(entry, armor)?.maxDex ?: armor.maxDex

    fun effectiveArcaneSpellFailure(entry: EquipmentEntry, armor: ItemDef.Armor): Int =
        profile(entry, armor)?.arcaneSpellFailure ?: armor.arcaneSpellFailure

    fun effectiveMovementCategory(entry: EquipmentEntry, armor: ItemDef.Armor): ArmorProficiency =
        profile(entry, armor)?.movementArmorCategory ?: armor.proficiency

    fun materialAttackBonus(entry: EquipmentEntry, weapon: ItemDef.Weapon): Int =
        profile(entry, weapon)?.attackBonus?.takeIf { entry.enhancementBonus <= 0 } ?: 0

    fun materialDamageModifier(entry: EquipmentEntry, weapon: ItemDef.Weapon): Int =
        profile(entry, weapon)?.damagePenalty ?: 0

    private fun baseProfile(item: ItemDef, material: SpecialMaterialDef, price: Double, weightMultiplier: Double = 1.0) =
        SpecialMaterialProfile(material, "${material.name} ${item.name}", price, item.weight * weightMultiplier)

    private fun isPrimarilyWood(item: ItemDef): Boolean {
        val name = item.name.lowercase()
        if (item is ItemDef.Armor) return "wood" in name
        return listOf("bow", "spear", "quarterstaff", "club", "blowgun", "wooden stake").any { it in name }
    }

    private fun isPrimarilyMetal(item: ItemDef): Boolean {
        if (item is ItemDef.Armor) {
            val name = item.name.lowercase()
            return listOf("padded", "leather", "hide", "quilted", "silken", "wood", "horn", "stone", "klar").none { it in name }
        }
        val weapon = item as? ItemDef.Weapon ?: return false
        val name = weapon.name.lowercase()
        return listOf("club", "quarterstaff", "bow", "sling", "whip", "net", "blowgun", "wooden stake", "sap", "lasso", "bolas").none { it in name }
    }

    private fun isDragonhideEligible(armor: ItemDef.Armor): Boolean {
        val name = armor.name.lowercase()
        return armor.proficiency == ArmorProficiency.SHIELD ||
            listOf("hide", "banded", "half-plate", "half plate", "breastplate", "full plate", "full-plate").any { it in name }
    }

    private enum class WeaponWieldCategory { LIGHT, ONE_HANDED, TWO_HANDED }

    private fun weaponWieldCategory(weapon: ItemDef.Weapon): WeaponWieldCategory {
        val name = weapon.name.lowercase()
        if (weapon.finesse || listOf("dagger", "gauntlet", "light ", "shortsword", "kukri", "sickle", "handaxe", "sap", "starknife").any { it in name }) {
            return WeaponWieldCategory.LIGHT
        }
        if (listOf("great", "two-bladed", "double", "glaive", "guisarme", "halberd", "ranseur", "longspear", "falchion", "scythe", "earth breaker", "heavy crossbow").any { it in name }) {
            return WeaponWieldCategory.TWO_HANDED
        }
        return WeaponWieldCategory.ONE_HANDED
    }
}

fun specialMaterialModifiers(characterEquipment: List<EquipmentEntry>, items: Map<String, ItemDef>, equipmentMelded: Boolean) =
    if (equipmentMelded) emptyList() else characterEquipment.mapNotNull { entry ->
        if (!entry.equipped) return@mapNotNull null
        val armor = entry.itemId?.let(items::get) as? ItemDef.Armor ?: return@mapNotNull null
        SpecialMaterialEngine.profile(entry, armor)?.damageReduction
    }.map { dr -> com.grimlore.app.model.StatModifier(com.grimlore.app.model.StatTarget.DAMAGE_REDUCTION, dr.amount, descriptor = dr.bypass) }

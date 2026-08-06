package com.grimlore.app.model

import kotlinx.serialization.Serializable

enum class FeatType {
    COMBAT, GENERAL, ITEM_CREATION, METAMAGIC, TEAMWORK, PERFORMANCE, STYLE, MYTHIC,
    RACIAL, STORY, ACHIEVEMENT, MONSTER, ITEM_MASTERY,
}

@Serializable
data class FeatDef(
    val id: FeatId,
    val name: String,
    val types: Set<FeatType>,
    val prerequisites: List<Prerequisite> = emptyList(),
    val benefit: String,
    val stacks: Boolean = false,
    // Always-on effects granted by the feat. Imported prose can also be compiled conservatively
    // by ImportedMechanics; explicit data here wins when a feat needs hand-authored mechanics.
    val modifiers: List<StatModifier> = emptyList(),
    val grantedClassSkillIds: Set<SkillId> = emptySet(),
    // Toggleable effects made available by the feat (stances, activated buffs, etc.).
    val grantedEffectIds: Set<EffectId> = emptySet(),
    // Fixed spell-slot increase for metamagic feats. Heighten uses 0 here plus the flag because
    // its adjustment is chosen per spell.
    val metamagicLevelAdjustment: Int? = null,
    val heightensSpellLevel: Boolean = false,
    /** Optional choice applied to this specific feat pick (weapon group, energy type, etc.). */
    val selectionPoolId: SelectionPoolId? = null,
)

enum class SpellSchool {
    ABJURATION, CONJURATION, DIVINATION, ENCHANTMENT,
    EVOCATION, ILLUSION, NECROMANCY, TRANSMUTATION, UNIVERSAL
}

@Serializable
data class SpellDef(
    val id: SpellId,
    val name: String,
    val school: SpellSchool,
    val subschools: Set<String> = emptySet(),
    val descriptors: Set<String> = emptySet(),
    val levelsByClass: Map<ClassId, Int>,
    val castingTime: String,
    val range: String,
    val duration: String,
    val savingThrow: String,
    val spellResistance: String,
    val description: String,
    // A spell being known/prepared never means it is currently active. These ids expose curated
    // toggleable effects on the sheet without incorrectly applying them all the time.
    val effectIds: Set<EffectId> = emptySet(),
)

/** Resolve exact inherited spell lists represented by the current corpus. Classes with distinct
 * lists (witch, shaman, psychic, and others) deliberately require explicit class-level data. */
fun SpellDef.levelForCastingClass(classId: ClassId): Int? = levelsByClass[classId] ?: when (classId) {
    "arcanist" -> listOfNotNull(levelsByClass["sorcerer"], levelsByClass["wizard"]).minOrNull()
    "oracle", "warpriest" -> levelsByClass["cleric"]
    else -> null
}

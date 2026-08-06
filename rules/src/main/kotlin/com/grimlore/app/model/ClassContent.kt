package com.grimlore.app.model

import kotlinx.serialization.Serializable

/**
 * Which magic tradition a caster class's spellcasting belongs to. Matters because some
 * prestige classes advance an existing spellcasting class's caster level rather than
 * casting on their own progression, and the book specifies which tradition qualifies
 * (e.g. Eldritch Knight/Arcane Trickster require an arcane class; Mystic Theurge
 * requires one arcane AND one divine class simultaneously). OTHER covers traditions
 * that are neither (alchemist/investigator extracts, occult/psychic casting) and is
 * only ever used to classify a class's own casting, never as a stacking target. ANY
 * is the reverse: it's only ever used inside `ClassDef.casterLevelStackingByLevel`
 * (e.g. Loremaster, which can stack into whichever caster class — arcane or divine —
 * the character already has), never as a class's own `casterTradition`.
 */
@Serializable
enum class CasterTradition { ARCANE, DIVINE, OTHER, ANY }

@Serializable
data class ClassDef(
    val id: ClassId,
    val name: String,
    val hitDie: Int,
    val babProgression: BabProgression,
    val saveProgression: Map<SavingThrow, SaveQuality>,
    val skillPointsPerLevel: Int,
    val classSkills: Set<SkillId>,
    val casterType: CasterType? = null,
    val spellcastingAbility: Ability? = null,
    val casterTradition: CasterTradition? = null,
    val spellList: Set<SpellId> = emptySet(),
    val spellsPerDayTable: Map<Int, Map<Int, Int>> = emptyMap(),
    /** Published maximum spells known by class-relative level and spell level. Empty for casters without a fixed known-spell limit. */
    val spellsKnownTable: Map<Int, Map<Int, Int>> = emptyMap(),
    // Hybrid casters such as the arcanist prepare a limited suite but spend slots
    // spontaneously. Ordinary prepared casters use spellsPerDayTable as their limit.
    val spellsPreparedTable: Map<Int, Map<Int, Int>> = emptyMap(),
    // At this class-relative level, this class grants +1 effective caster level in an
    // existing class of each listed tradition (e.g. Mystic Theurge maps every level to
    // {ARCANE, DIVINE}) instead of having its own independent spellsPerDayTable entry.
    val casterLevelStackingByLevel: Map<Int, Set<CasterTradition>> = emptyMap(),
    val classFeaturesByLevel: Map<Int, List<FeatureId>> = emptyMap(),
    val selectionGrantsByLevel: Map<Int, List<SelectionGrant>> = emptyMap(),
    val archetypes: List<ArchetypeId> = emptyList(),
    val isPrestigeClass: Boolean = false,
    val prerequisites: List<Prerequisite> = emptyList(),
    val prerequisiteNotes: String = "",
    val babByLevel: Map<Int, Int> = emptyMap(),
    val savesByLevel: Map<Int, Map<SavingThrow, Int>> = emptyMap(),
    // Weapon/armor proficiency granted automatically by the class (Core Rulebook "Weapon and
    // Armor Proficiency" class feature). Category grants (e.g. all SIMPLE weapons) cover classes
    // whose proficiency is a whole WeaponProficiency/ArmorProficiency tier; specificWeaponProficiencyIds
    // covers classes limited to a hand-picked list (monk, druid, wizard) or a category class's few
    // named exceptions (bard, rogue). Material/subtype restrictions the book layers on top (druid's
    // non-metal-only armor, cleric's deity-specific favored weapon) aren't modeled - same "too
    // varied for a flat rule" treatment as elsewhere in this project.
    val weaponProficiencyCategories: Set<WeaponProficiency> = emptySet(),
    val specificWeaponProficiencyIds: Set<ItemId> = emptySet(),
    val armorProficiencyCategories: Set<ArmorProficiency> = emptySet(),
    // Only Fighter is explicitly proficient with tower shields in Core; every other
    // SHIELD-proficient class's proficiency excludes them (Tower Shield Proficiency feat covers
    // the rest). ArmorProficiency.SHIELD doesn't itself distinguish tower shields from ordinary
    // ones, so this is tracked separately rather than folded into the category set.
    val towerShieldProficient: Boolean = false,
)

@Serializable
data class ArchetypeDef(
    val id: ArchetypeId,
    val classId: ClassId,
    val name: String,
    val description: String = "",
    val removesFeaturesAtLevel: Map<Int, Set<FeatureId>> = emptyMap(),
    val removesFeaturesEverywhere: Set<FeatureId> = emptySet(),
    val addsFeaturesByLevel: Map<Int, List<FeatureId>> = emptyMap(),
    /** Archetype-owned choices gained at class-relative levels. This keeps replacement feature
     * choices declarative and lets the editor/validator consume them exactly like class choices. */
    val selectionGrantsByLevel: Map<Int, List<SelectionGrant>> = emptyMap(),
    // Cumulative always-on mechanics gained when the character reaches the keyed class level.
    // This is intentionally separate from feature ids: imported archetype ids alone do not
    // contain enough rules text to infer a numeric effect safely.
    val modifiersByLevel: Map<Int, List<StatModifier>> = emptyMap(),
    /** Full replacement for the owning class's class-skill list, when the archetype says so. */
    val replacesClassSkillIds: Set<SkillId>? = null,
    val grantedClassSkillIds: Set<SkillId> = emptySet(),
    /** Replacement base ranks per level before Intelligence and other bonuses. */
    val skillPointsPerLevelOverride: Int? = null,
    /** Complete replacement for the parent class's casting contract. Used only when an archetype
     * explicitly changes tradition/preparation, list, slots, and known-spell progression together. */
    val spellcastingOverride: ArchetypeSpellcastingOverride? = null,
    val grantedEffectIdsByLevel: Map<Int, Set<EffectId>> = emptyMap(),
    // Weapon/armor proficiency deltas relative to the owning class's own
    // weaponProficiencyCategories/armorProficiencyCategories/specificWeaponProficiencyIds/
    // towerShieldProficient (see ClassDef). Almost every real archetype proficiency change takes
    // effect immediately (from 1st level, same as the class's own base "Weapon and Armor
    // Proficiency" feature) rather than being level-gated, so these are flat sets rather than
    // per-level maps like modifiersByLevel; the rare level-gated exception (e.g. a fighter
    // archetype that gains medium armor proficiency only at 11th level) is left as text-only,
    // same "too varied for a flat rule" treatment as material/subtype restrictions elsewhere in
    // this project. Removal always wins over any addition from the same or a different source
    // (class, feat, another archetype) - see CharacterSheetEngine's proficiency resolution.
    val removesWeaponProficiencyCategories: Set<WeaponProficiency> = emptySet(),
    val removesArmorProficiencyCategories: Set<ArmorProficiency> = emptySet(),
    val removesTowerShieldProficiency: Boolean = false,
    val addsWeaponProficiencyCategories: Set<WeaponProficiency> = emptySet(),
    val addsArmorProficiencyCategories: Set<ArmorProficiency> = emptySet(),
    val addsTowerShieldProficiency: Boolean = false,
    val addsSpecificWeaponProficiencyIds: Set<ItemId> = emptySet(),
)

@Serializable
data class ArchetypeSpellcastingOverride(
    val casterType: CasterType,
    val spellcastingAbility: Ability,
    val casterTradition: CasterTradition,
    val spellLevels: Map<SpellId, Int>,
    val spellsPerDayTable: Map<Int, Map<Int, Int>>,
    val spellsKnownTable: Map<Int, Map<Int, Int>> = emptyMap(),
    val spellsPreparedTable: Map<Int, Map<Int, Int>> = emptyMap(),
)

/**
 * Complete retained source text for an archetype.  This is deliberately separate from
 * [ArchetypeDef]: structural replacement IDs and executable modifiers remain reviewable,
 * while the original rules prose is available to implement and audit those mechanics.
 */
@Serializable
data class ArchetypeRulesTextDef(
    val archetypeId: ArchetypeId,
    val classId: ClassId,
    val name: String,
    val sourceUrl: String,
    val finalUrl: String = sourceUrl,
    val title: String = name,
    val headings: List<String> = emptyList(),
    val rulesText: String,
    val sourceNotice: String = "",
    val authority: String = "",
    val publisher: String = "",
    val sourceTitle: String = "",
    val contentHash: String,
)

@Serializable
data class ClassFeatureDef(
    val id: FeatureId,
    val name: String,
    val description: String,
    val choice: FeatureChoice = FeatureChoice.None,
    // Always-on effects granted by the feature. Mirrors FeatDef's same fields - explicit data
    // here wins when a feature needs hand-authored mechanics; compilePassiveMechanics can also
    // recover a safe subset directly from [description] the same way it does for feats/traits.
    val modifiers: List<StatModifier> = emptyList(),
    val grantedClassSkillIds: Set<SkillId> = emptySet(),
    val grantedEffectIds: Set<EffectId> = emptySet(),
)

@Serializable
sealed class FeatureChoice {
    @Serializable
    data object None : FeatureChoice()

    @Serializable
    data class SelectOne(val optionPoolId: String) : FeatureChoice()

    @Serializable
    data class SelectMultiple(val optionPoolId: String, val count: Int) : FeatureChoice()
}

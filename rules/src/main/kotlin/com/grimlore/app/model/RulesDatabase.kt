package com.grimlore.app.model

import kotlinx.serialization.Serializable

@Serializable
data class RulesDatabase(
    val classes: Map<ClassId, ClassDef>,
    val archetypes: Map<ArchetypeId, ArchetypeDef>,
    val classFeatures: Map<FeatureId, ClassFeatureDef>,
    val feats: Map<FeatId, FeatDef>,
    val spells: Map<SpellId, SpellDef>,
    val races: Map<RaceId, RaceDef>,
    val skills: Map<SkillId, SkillDef>,
    val items: Map<ItemId, ItemDef>,
    val mythicPaths: Map<MythicPathId, MythicPathDef>,
    val mythicPowers: Map<FeatureId, MythicPowerDef>,
    val magicItems: Map<MagicItemId, MagicItemDef> = emptyMap(),
    val traits: Map<TraitId, TraitDef> = emptyMap(),
    val effects: Map<EffectId, EffectDef> = emptyMap(),
    val conditions: Map<ConditionId, ConditionDef> = emptyMap(),
    val selectableOptions: Map<String, SelectableOptionDef> = emptyMap(),
    val archetypeRulesText: Map<ArchetypeId, ArchetypeRulesTextDef> = emptyMap(),
    /** Reviewed formula-backed mechanics consumed generically for selected archetypes. */
    val archetypeMechanics: Map<ArchetypeId, ArchetypeMechanicsDef> = emptyMap(),
    val creatureTemplates: Map<CreatureTemplateId, CreatureTemplateDef> = emptyMap(),
    val transformations: Map<TransformationId, TransformationDef> = emptyMap(),
    val mythicSpells: Map<SpellId, MythicSpellDef> = emptyMap(),
    val legendaryItemAbilities: Map<FeatureId, LegendaryItemAbilityDef> = emptyMap(),
    /** Stable ids for optional rules overlays applied to this database instance. */
    val ruleSetIds: Set<String> = emptySet(),
    /** Advanced Race Guide Chapter 4 race-builder catalog - see RaceBuilderContent.kt. */
    val raceBuilderTraits: Map<String, RaceBuilderTraitDef> = emptyMap(),
    /** Published animal-companion species, intentionally distinct from player races. */
    val animalCompanionSpecies: Map<AnimalCompanionSpeciesId, AnimalCompanionSpeciesDef> = emptyMap(),
    /** Core familiar animals and their retained Bestiary statistics. */
    val familiarSpecies: Map<FamiliarSpeciesId, FamiliarSpeciesDef> = emptyMap(),
)

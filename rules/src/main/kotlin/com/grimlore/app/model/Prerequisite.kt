package com.grimlore.app.model

import kotlinx.serialization.Serializable

@Serializable
sealed class Prerequisite {
    @Serializable
    data class MinCharacterLevel(val level: Int) : Prerequisite()

    @Serializable
    data class MinAbilityScore(val ability: Ability, val score: Int) : Prerequisite()

    @Serializable
    data class MinBaseAttackBonus(val bab: Int) : Prerequisite()

    @Serializable
    data class MinCasterLevel(val level: Int) : Prerequisite()

    @Serializable
    data class MinArcaneCasterLevel(val level: Int) : Prerequisite()

    /** Ability to cast at least one spell of [level] using the requested tradition/style. */
    @Serializable
    data class CanCastSpellLevel(
        val level: Int,
        val tradition: CasterTradition = CasterTradition.ANY,
        val casterType: CasterType? = null,
    ) : Prerequisite()

    /** The spell must actually be available to cast, not merely appear on a class list. */
    @Serializable
    data class CanCastSpell(val spellId: SpellId) : Prerequisite()

    @Serializable
    data object CanAcquireFamiliar : Prerequisite()

    @Serializable
    data class HasFeat(val featId: FeatId) : Prerequisite()

    /** A parameterized feat taken with one of the permitted option identifiers. */
    @Serializable
    data class HasFeatOption(val featId: FeatId, val optionIds: Set<String>) : Prerequisite()

    /** At least [count] selected feats carrying any of [types]. */
    @Serializable
    data class HasFeatTypes(val types: Set<FeatType>, val count: Int) : Prerequisite()

    @Serializable
    data class HasClassFeature(val featureId: FeatureId) : Prerequisite()

    @Serializable
    data class HasClassLevel(val classId: ClassId, val level: Int) : Prerequisite()

    @Serializable
    data class HasArchetype(val archetypeId: ArchetypeId) : Prerequisite()

    @Serializable
    data class HasSelection(val optionId: String) : Prerequisite()

    @Serializable
    data class HasSkillRanks(val skillId: SkillId, val ranks: Int) : Prerequisite()

    /** At least [count] distinct skills from [skillIds], each with [ranks] or more ranks. */
    @Serializable
    data class HasSkillRanksInSet(
        val skillIds: Set<SkillId>,
        val ranks: Int,
        val count: Int,
    ) : Prerequisite()

    @Serializable
    data class HasMythicTier(val tier: Int) : Prerequisite()

    @Serializable
    data class HasRace(val raceId: RaceId) : Prerequisite()

    @Serializable
    data class HasAlignment(val alignments: Set<Alignment>) : Prerequisite()

    @Serializable
    data class HasSneakAttackDice(val dice: Int) : Prerequisite()

    @Serializable
    data class HasWeaponProficiency(val category: WeaponProficiency) : Prerequisite()

    /** Castable, character-owned spells in one school, optionally requiring one at [minimumSpellLevel]. */
    @Serializable
    data class CanCastSchoolSpells(
        val school: SpellSchool,
        val count: Int,
        val minimumSpellLevel: Int? = null,
    ) : Prerequisite()

    @Serializable
    data class Not(val prerequisite: Prerequisite) : Prerequisite()

    @Serializable
    data class AnyOf(val options: List<Prerequisite>) : Prerequisite()
}

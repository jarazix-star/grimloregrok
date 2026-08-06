package com.grimlore.app.content

import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef

/**
 * Core Rulebook sorcerer bloodlines (6th Printing, pp. 71-77 - Aberrant through Undead, verified
 * via direct PDF extraction, not memory). Mirrors [BloodragerBloodlines]'s architecture: this file
 * holds catalog/selection data (bonus spells - auto-granted via [SelectableOptionDef.grantedSpellsByLevel],
 * class skill, descriptive bonus-feat/bloodline-arcana text); [com.grimlore.app.engine.SorcererBloodlineEngine]
 * holds the numeric bloodline-power modifiers, since several powers scale continuously with level
 * beyond their unlock tier (e.g. Demon Resistances 3rd->9th) rather than having one fixed value per tier.
 *
 * Selection: pool [BLOODLINE_POOL] at 1st level. Bloodline choice cannot change afterward (RAW).
 *
 * Deliberately NOT modeled (documented, not silently dropped):
 * - Bloodline Arcana (a passive rule modifying spells of a specific school/subschool/range, e.g.
 *   Aberrant's "+50% duration to polymorph spells"): too spell-specific for a flat StatModifier:
 *   kept as descriptive text.
 * - Arcane bloodline's "Knowledge (any one)" class skill: a player choice, not a fixed skill id.
 */
object SorcererBloodlines {
    const val BLOODLINE_POOL = "sorcerer_bloodline"
    const val BLOODLINE_SELECTION = "sorcerer_bloodline_choice"
    const val ARCANE_BOND_SELECTION = "sorcerer_arcane_bond_choice"
    const val DRAGON_TYPE_POOL = "sorcerer_draconic_type"
    const val DRAGON_TYPE_SELECTION = "sorcerer_draconic_type_choice"
    const val ELEMENT_POOL = "sorcerer_elemental_type"
    const val ELEMENT_SELECTION = "sorcerer_elemental_type_choice"

    data class BloodlineSpec(
        val key: String,
        val name: String,
        val summary: String,
        val classSkillId: String?,
        val bloodlineArcana: String,
        val bonusFeats: String,
        val bonusFeatIds: List<String>,
        val bonusSpells: Map<Int, String>,
    )

    private fun bl(
        key: String,
        name: String,
        summary: String,
        classSkillId: String?,
        arcana: String,
        bonusFeats: String,
        spells: Map<Int, String>,
    ) = BloodlineSpec(
        key, name, summary, classSkillId, arcana, bonusFeats,
        parseBonusFeatIds(bonusFeats), spells,
    )

    private fun parseBonusFeatIds(text: String): List<String> = text.split(',')
        .map(String::trim)
        .filter(String::isNotEmpty)
        .flatMap { featName ->
            val elephantReplacement = ElephantInTheRoomErrata.sorcererBloodlineFeatReplacementByOldName[featName]
            listOfNotNull(featName, elephantReplacement).flatMap(BloodragerBloodlines::parseBonusFeatIds)
        }
        .distinct()

    val features: List<ClassFeatureDef> = listOf(
        ClassFeatureDef("sorcerer_bloodline", "Bloodline", "Choose one sorcerer bloodline. It grants a class skill, bloodline arcana, powers, bonus spells, and bonus-feat choices."),
        ClassFeatureDef("sorcerer_bloodline_power", "Bloodline Power", "Gain the powers of the selected bloodline at 1st, 3rd, 9th, 15th, and 20th level."),
        ClassFeatureDef("sorcerer_bloodline_spell", "Bloodline Spell", "Add the selected bloodline's bonus spell to spells known at 3rd level and every 2 levels thereafter through 19th."),
        ClassFeatureDef("sorcerer_bloodline_feat", "Bloodline Feat", "Choose one feat from the selected bloodline's bonus-feat list at 7th, 13th, and 19th level."),
        ClassFeatureDef("sorcerer_cantrips", "Cantrips", "Known 0-level sorcerer spells can be cast at will without expending spell slots."),
        ClassFeatureDef("sorcerer_eschew_materials", "Eschew Materials", "Gain Eschew Materials as a bonus feat at 1st level."),
    )

    val specs: List<BloodlineSpec> = listOf(
        bl(
            "aberrant", "Aberrant",
            "There is a taint in your blood, one that is alien and bizarre.",
            "knowledge_dungeoneering",
            "Whenever you cast a spell of the polymorph subschool, increase the duration of the spell by 50% (minimum 1 round). Does not stack with Extend Spell.",
            "Combat Casting, Improved Disarm, Improved Grapple, Improved Initiative, Improved Unarmed Strike, Iron Will, Silent Spell, Skill Focus (Knowledge [dungeoneering])",
            mapOf(3 to "enlarge_person", 5 to "see_invisibility", 7 to "tongues", 9 to "black_tentacles", 11 to "feeblemind", 13 to "veil", 15 to "plane_shift", 17 to "mind_blank", 19 to "shapechange"),
        ),
        bl(
            "abyssal", "Abyssal",
            "Generations ago, a demon spread its filth into your heritage.",
            "knowledge_planes",
            "Whenever you cast a spell of the summoning subschool, the creatures summoned gain DR/good equal to 1/2 your sorcerer level (minimum 1).",
            "Augment Summoning, Cleave, Empower Spell, Great Fortitude, Improved Bull Rush, Improved Sunder, Power Attack, Skill Focus (Knowledge [planes])",
            mapOf(3 to "cause_fear", 5 to "bulls_strength", 7 to "rage", 9 to "stoneskin", 11 to "dismissal", 13 to "transformation", 15 to "teleport_greater", 17 to "unholy_aura", 19 to "summon_monster_ix"),
        ),
        bl(
            "arcane", "Arcane",
            "Your family has always been skilled in the eldritch art of magic.",
            null,
            "Whenever you apply a metamagic feat to a spell that increases the slot used by at least one level, increase the spell's DC by +1. Does not stack with itself or apply to Heighten Spell.",
            "Combat Casting, Improved Counterspell, Improved Initiative, Iron Will, Scribe Scroll, Skill Focus (Knowledge [arcana]), Spell Focus, Still Spell",
            mapOf(3 to "identify", 5 to "invisibility", 7 to "dispel_magic", 9 to "dimension_door", 11 to "overland_flight", 13 to "true_seeing", 15 to "teleport_greater", 17 to "power_word_stun", 19 to "wish"),
        ),
        bl(
            "celestial", "Celestial",
            "Your bloodline is blessed by a celestial power.",
            "heal",
            "Whenever you cast a spell of the summoning subschool, the creatures summoned gain DR/evil equal to 1/2 your sorcerer level (minimum 1).",
            "Dodge, Extend Spell, Iron Will, Mobility, Mounted Combat, Ride-By Attack, Skill Focus (Knowledge [religion]), Weapon Finesse",
            mapOf(3 to "bless", 5 to "resist_energy", 7 to "magic_circle_against_evil", 9 to "remove_curse", 11 to "flame_strike", 13 to "dispel_magic_greater", 15 to "banishment", 17 to "sunburst", 19 to "gate"),
        ),
        bl(
            "destined", "Destined",
            "Your family is destined for greatness in some way.",
            "knowledge_history",
            "Whenever you cast a spell with a range of 'personal', you gain a luck bonus equal to the spell's level on all your saving throws for 1 round.",
            "Arcane Strike, Diehard, Endurance, Leadership, Lightning Reflexes, Maximize Spell, Skill Focus (Knowledge [history]), Weapon Focus",
            mapOf(3 to "alarm", 5 to "blur", 7 to "protection_from_energy", 9 to "freedom_of_movement", 11 to "break_enchantment", 13 to "mislead", 15 to "spell_turning", 17 to "moment_of_prescience", 19 to "foresight"),
        ),
        bl(
            "draconic", "Draconic",
            "A dragon interbred with your bloodline, and now its ancient power flows through your veins.",
            "perception",
            "Whenever you cast a spell with an energy descriptor matching your dragon type's energy type, that spell deals +1 point of damage per die rolled.",
            "Blind-Fight, Great Fortitude, Improved Initiative, Power Attack, Quicken Spell, Skill Focus (Fly), Skill Focus (Knowledge [arcana]), Toughness",
            mapOf(3 to "mage_armor", 5 to "resist_energy", 7 to "fly", 9 to "fear", 11 to "spell_resistance", 13 to "form_of_the_dragon_i", 15 to "form_of_the_dragon_ii", 17 to "form_of_the_dragon_iii", 19 to "wish"),
        ),
        bl(
            "elemental", "Elemental",
            "The power of the elements resides in you.",
            "knowledge_planes",
            "Whenever you cast a spell that deals energy damage, you can change the damage type (and the spell's type) to match your element.",
            "Dodge, Empower Spell, Great Fortitude, Improved Initiative, Lightning Reflexes, Power Attack, Skill Focus (Knowledge [planes]), Weapon Finesse",
            mapOf(3 to "burning_hands", 5 to "scorching_ray", 7 to "protection_from_energy", 9 to "elemental_body_i", 11 to "elemental_body_ii", 13 to "elemental_body_iii", 15 to "elemental_body_iv", 17 to "summon_monster_viii", 19 to "elemental_swarm"),
        ),
        bl(
            "fey", "Fey",
            "The capricious nature of the fey runs in your family.",
            "knowledge_nature",
            "Whenever you cast a spell of the compulsion subschool, increase the spell's DC by +2.",
            "Dodge, Improved Initiative, Lightning Reflexes, Mobility, Point Blank Shot, Precise Shot, Quicken Spell, Skill Focus (Knowledge [nature])",
            mapOf(3 to "entangle", 5 to "hideous_laughter", 7 to "deep_slumber", 9 to "poison", 11 to "tree_stride", 13 to "mislead", 15 to "phase_door", 17 to "irresistible_dance", 19 to "shapechange"),
        ),
        bl(
            "infernal", "Infernal",
            "Somewhere in your family's history, a relative made a deal with a devil.",
            "diplomacy",
            "Whenever you cast a spell of the charm subschool, increase the spell's DC by +2.",
            "Blind-Fight, Combat Expertise, Deceitful, Extend Spell, Improved Disarm, Iron Will, Skill Focus (Knowledge [planes]), Spell Penetration",
            mapOf(3 to "protection_from_good", 5 to "scorching_ray", 7 to "suggestion", 9 to "charm_monster", 11 to "dominate_person", 13 to "planar_binding", 15 to "teleport_greater", 17 to "power_word_stun", 19 to "meteor_swarm"),
        ),
        bl(
            "undead", "Undead",
            "The taint of the grave runs through your family.",
            "knowledge_religion",
            "Corporeal undead that were once humanoids are treated as humanoids for the purposes of determining which of your mind-affecting spells affect them.",
            "Combat Casting, Diehard, Endurance, Iron Will, Skill Focus (Knowledge [religion]), Spell Focus, Still Spell, Toughness",
            mapOf(3 to "chill_touch", 5 to "false_life", 7 to "vampiric_touch", 9 to "animate_dead", 11 to "waves_of_fatigue", 13 to "undeath_to_death", 15 to "finger_of_death", 17 to "horrid_wilting", 19 to "energy_drain"),
        ),
    )

    fun bloodlineKeyFromOptionId(optionId: String): String = optionId.removePrefix("sorcerer_bloodline_")

    fun hasArcaneBloodline(character: com.grimlore.app.model.Character): Boolean =
        character.levels.any { level ->
            "sorcerer_bloodline_arcane" in level.selections[BLOODLINE_SELECTION].orEmpty()
        }

    fun bonusFeatIdsFor(character: com.grimlore.app.model.Character): Set<String> {
        val bloodlineKey = character.levels
            .flatMap { it.selections[BLOODLINE_SELECTION].orEmpty().keys }
            .firstOrNull()
            ?.let(::bloodlineKeyFromOptionId)
            ?: "draconic".takeIf { character.levels.any { it.classId == "dragon_disciple" } }
        return bloodlineKey
            ?.let { key -> specs.firstOrNull { it.key == key }?.bonusFeatIds }
            .orEmpty()
            .toSet()
    }

    fun isBloodlineBonusFeat(character: com.grimlore.app.model.Character, featId: String): Boolean {
        val allowed = bonusFeatIdsFor(character)
        if (allowed.isEmpty()) return true
        val stripped = featId.removePrefix("general_")
        return featId in allowed || stripped in allowed || "general_$stripped" in allowed
    }

    val bloodlineOptions: List<SelectableOptionDef> = specs.map { spec ->
        SelectableOptionDef(
            id = "sorcerer_bloodline_${spec.key}",
            poolId = BLOODLINE_POOL,
            name = spec.name,
            description = buildString {
                append(spec.summary)
                append(" Bonus feats: ")
                append(spec.bonusFeats)
                append('.')
                append(" Bonus spells: ")
                append(
                    spec.bonusSpells.entries.sortedBy { it.key }
                        .joinToString("; ") { (lvl, spell) -> "${spell.replace('_', ' ')} (${lvl}th)" },
                )
                append('.')
            },
            grantedClassSkillIds = spec.classSkillId?.let { setOf(it) }.orEmpty(),
            grantedSpellsByLevel = spec.bonusSpells,
            prerequisites = listOf(Prerequisite.HasClassLevel("sorcerer", 1)),
        )
    }

    val dragonTypeOptions: List<SelectableOptionDef> = listOf(
        "black" to "Acid (60-ft line)",
        "blue" to "Electricity (60-ft line)",
        "green" to "Acid (30-ft cone)",
        "red" to "Fire (30-ft cone)",
        "white" to "Cold (30-ft cone)",
        "brass" to "Fire (60-ft line)",
        "bronze" to "Electricity (60-ft line)",
        "copper" to "Acid (60-ft line)",
        "gold" to "Fire (30-ft cone)",
        "silver" to "Cold (30-ft cone)",
    ).map { (type, note) ->
        SelectableOptionDef(
            id = "sorcerer_dragon_$type",
            poolId = DRAGON_TYPE_POOL,
            name = type.replaceFirstChar { it.uppercase() },
            description = "Draconic bloodline energy type and breath shape: $note.",
            prerequisites = listOf(
                Prerequisite.AnyOf(
                    listOf(
                        Prerequisite.HasClassLevel("sorcerer", 1),
                        Prerequisite.HasClassLevel("dragon_disciple", 1),
                    ),
                ),
            ),
        )
    }

    val elementOptions: List<SelectableOptionDef> = listOf(
        "air" to "Electricity; fly 60 ft (average) at 15th.",
        "earth" to "Acid; burrow 30 ft at 15th.",
        "fire" to "Fire; +30 ft base speed at 15th.",
        "water" to "Cold; swim 60 ft at 15th.",
    ).map { (type, note) ->
        SelectableOptionDef(
            id = "sorcerer_element_$type",
            poolId = ELEMENT_POOL,
            name = type.replaceFirstChar { it.uppercase() },
            description = "Elemental bloodline energy type and movement: $note.",
            prerequisites = listOf(Prerequisite.HasClassLevel("sorcerer", 1)),
        )
    }

    val all: List<SelectableOptionDef> = bloodlineOptions + dragonTypeOptions + elementOptions
}

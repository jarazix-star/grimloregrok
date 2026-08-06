package com.grimlore.app.engine

import com.grimlore.app.content.MediumSpirits
import com.grimlore.app.content.MediumSpiritCasting
import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

object MediumEngine {
    fun mediumLevel(character: Character) = character.levels.count { it.classId == "medium" }

    fun selectedSpiritKey(character: Character): String? {
        val id = character.levels
            .flatMap { it.selections[MediumSpirits.SPIRIT_SELECTION].orEmpty().keys }
            .firstOrNull() ?: return null
        return MediumSpirits.keyFromOptionId(id)
    }

    fun selectedChampionExoticWeaponIds(character: Character): Set<String> =
        character.levels
            .flatMap { it.selections[MediumSpirits.CHAMPION_EXOTIC_SELECTION].orEmpty().keys }
            .mapNotNullTo(mutableSetOf()) { it.removePrefix("feat_weapon_").takeIf { id -> id != it } }

    fun tricksterEdgeSkillIds(character: Character): Set<String> =
        character.levels
            .flatMap { it.selections[MediumSpirits.TRICKSTER_EDGE_SELECTION].orEmpty().keys }
            .mapNotNullTo(mutableSetOf()) { it.removePrefix("feat_skill_").takeIf { id -> id != it } }

    fun spiritBonus(level: Int): Int = when {
        level >= 20 -> 6
        level >= 16 -> 5
        level >= 12 -> 4
        level >= 8 -> 3
        level >= 4 -> 2
        level >= 1 -> 1
        else -> 0
    }

    fun spiritSurgeDie(level: Int): String = when {
        level >= 20 -> "1d10"
        level >= 10 -> "1d8"
        else -> "1d6"
    }

    /**
     * Spirit Bonus (OA p. 32/34-37): each legend applies the spirit bonus to a specific mix of
     * checks/rolls/saves - **not** a flat boost to the governing ability score itself (the
     * previous implementation incorrectly modeled it as `StatModifier(ABILITY_*, bonus)`, which
     * would have also wrongly inflated skill points, bonus spells, carrying capacity, etc. derived
     * from that score). Fixed during the 2026-08-05 Grok-occult-work audit to target the actual
     * RAW-listed rolls using existing `StatTarget`s (ATTACK, DAMAGE, the SAVE_ targets, ARMOR_CLASS,
     * ALL_SKILLS). Ability-keyed skill bonuses are emitted as one targeted modifier per published
     * skill, using [RulesDatabase.skills], so Archmage, Champion, Hierophant, and Marshal do not
     * silently lose their skill-check clauses.
     *
     * Not modeled (documented, not guessed): raw ability *checks* (e.g. a Strength check to break
     * a door) have no `StatTarget` distinct from the ability score itself, so Champion/Guardian/
     * Hierophant/Marshal/Trickster/Archmage's "on Strength/Constitution/Wisdom/Charisma/Dexterity/
     * Intelligence checks" clause remains unmodeled. Concentration checks and Marshal's additional
     * spirit-surge-roll bonus likewise lack typed targets. Trickster's skill clause is unqualified,
     * so the existing `ALL_SKILLS` target covers it exactly.
     */
    fun resolveModifiers(
        character: Character,
        features: Set<String>,
        rules: RulesDatabase,
    ): List<StatModifier> = buildList {
        val level = mediumLevel(character)
        if (level <= 0) return@buildList
        val key = selectedSpiritKey(character) ?: return@buildList
        val bonus = spiritBonus(level)
        if (bonus <= 0 || "medium_spirit_bonus" !in features) return@buildList

        fun addAbilitySkills(ability: Ability) {
            rules.skills.values
                .filter { it.keyAbility == ability }
                .forEach { skill ->
                    add(
                        StatModifier(
                            StatTarget.SKILL,
                            bonus,
                            skillId = skill.id,
                            bonusType = BonusType.UNTYPED,
                        ),
                    )
                }
        }

        when (key) {
            "archmage" -> addAbilitySkills(Ability.INT)
            "champion" -> {
                add(StatModifier(StatTarget.ATTACK, bonus, bonusType = BonusType.UNTYPED))
                add(StatModifier(StatTarget.DAMAGE, bonus, bonusType = BonusType.UNTYPED))
                add(StatModifier(StatTarget.SAVE_FORTITUDE, bonus, bonusType = BonusType.UNTYPED))
                addAbilitySkills(Ability.STR)
            }
            "guardian" -> {
                add(StatModifier(StatTarget.ARMOR_CLASS, bonus, bonusType = BonusType.UNTYPED))
                add(StatModifier(StatTarget.TOUCH_ARMOR_CLASS, bonus, bonusType = BonusType.UNTYPED))
                add(StatModifier(StatTarget.SAVE_FORTITUDE, bonus, bonusType = BonusType.UNTYPED))
                add(StatModifier(StatTarget.SAVE_REFLEX, bonus, bonusType = BonusType.UNTYPED))
            }
            "hierophant" -> {
                add(StatModifier(StatTarget.SAVE_WILL, bonus, bonusType = BonusType.UNTYPED))
                addAbilitySkills(Ability.WIS)
            }
            "marshal" -> addAbilitySkills(Ability.CHA)
            "trickster" -> {
                add(StatModifier(StatTarget.SAVE_REFLEX, bonus, bonusType = BonusType.UNTYPED))
                add(StatModifier(StatTarget.ALL_SKILLS, bonus, bonusType = BonusType.UNTYPED))
            }
        }
        if (key == "guardian" && level >= 6) {
            val amount = level / 2
            add(StatModifier(StatTarget.DAMAGE_REDUCTION, amount, descriptor = "-"))
            add(StatModifier(StatTarget.RESISTANCE_ACID, amount))
            add(StatModifier(StatTarget.RESISTANCE_COLD, amount))
            add(StatModifier(StatTarget.RESISTANCE_ELECTRICITY, amount))
            add(StatModifier(StatTarget.RESISTANCE_FIRE, amount))
            add(StatModifier(StatTarget.RESISTANCE_SONIC, amount))
        }
    }

    fun spiritBonusSummary(key: String?, level: Int): String {
        val bonus = spiritBonus(level)
        val appliesTo = when (key) {
            "archmage" -> "concentration, Intelligence checks, and Intelligence-based skills"
            "champion" -> "attacks, non-spell damage, Strength checks/skills, and Fortitude saves"
            "guardian" -> "AC, Constitution checks, Fortitude saves, and Reflex saves"
            "hierophant" -> "Wisdom checks/skills and Will saves"
            "marshal" -> "Charisma checks/skills and spirit surge rolls"
            "trickster" -> "Dexterity checks, all skills, and Reflex saves"
            else -> "the selected legend's listed rolls"
        }
        return "+$bonus to $appliesTo"
    }

    data class PoolDef(
        val id: String, val name: String, val maximum: Int,
        val recoveryText: String,
        val restoredTo: Int = maximum,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Medium",
    )

    fun resourcePools(character: Character, chaMod: Int, features: Set<String>): List<PoolDef> {
        val level = mediumLevel(character)
        if (level <= 0) return emptyList()
        val spiritKey = selectedSpiritKey(character)
        return buildList {
            add(PoolDef("medium_spirit", "Spirit Influence", 5, "Influence begins at 1; at 5 you lose control (possession). A new daily seance resets it to 1.", restoredTo = 1))
            if (level >= 2 && "medium_taboo" in features) {
                add(
                    PoolDef(
                        "medium_taboo_free_surges",
                        "Taboo: Free Spirit Surges",
                        2,
                        "Accepting one daily taboo grants two Spirit Surges without gaining influence.",
                    ),
                )
            }
            if ("medium_propitiation" in features && level >= 9) {
                add(PoolDef("medium_propitiation", "Propitiation", 1, "1/day lower influence by 1 (10 minutes)."))
            }
            if (spiritKey == "hierophant" && level >= 6) {
                add(PoolDef("medium_energy_font", "Energy Font", (1 + chaMod).coerceAtLeast(1), "Channel positive or negative energy; restores after daily preparation."))
            }
            if (level >= 17 && spiritKey in setOf("archmage", "guardian", "hierophant", "trickster")) {
                add(PoolDef("medium_legendary_spirit", "Legendary Spirit Power", 1, "Once/day supreme spirit power."))
            }
        }
    }

    private data class PowerAction(
        val action: String,
        val damage: String? = null,
        val saveDc: Int? = null,
        val resourceId: String? = null,
        val resourceCost: Int = 0,
        val effect: String,
    )

    private fun spiritPowerAction(
        spiritKey: String,
        power: MediumSpirits.SpiritPowerSpec,
        level: Int,
        chaMod: Int,
        energyFontPolarity: String?,
    ): ClassOptionActionSummary {
        val summary = when (power.key) {
            "archmage_arcana", "divine_surge" -> PowerAction("Daily seance", effect = power.description)
            "archmage_surge", "wild_arcana", "decisive_strike", "transfer_magic" ->
                PowerAction("With spell / ability", effect = power.description + " Increase Spirit Influence by 1.")
            "legendary_archmage", "legendary_guardian", "legendary_hierophant" ->
                PowerAction("Varies", resourceId = "medium_legendary_spirit", resourceCost = 1, effect = power.description)
            "legendary_trickster" -> PowerAction(
                "Before a skill check; once/day",
                resourceId = "medium_legendary_spirit",
                resourceCost = 1,
                effect = "Choose the d20 result for one skill check.",
            )
            "champions_prowess", "guardians_shield", "tricksters_edge", "legendary_champion", "legendary_marshal" ->
                PowerAction("Passive / daily choice", effect = power.description)
            "sudden_attack" -> PowerAction("With full attack", effect = power.description)
            "fleet_charge" -> PowerAction("Swift + full-round", effect = power.description)
            "absorb_blow" -> PowerAction(
                "Passive",
                effect = "DR ${level / 2}/- and resistance ${level / 2} to acid, cold, electricity, fire, and sonic. Paladin's sacrifice is added as a 2nd-level spell known.",
            )
            "sudden_block" -> PowerAction(
                "After a known attack hits",
                effect = "Add ${spiritSurgeDie(level)} to AC; if the attack then misses, make an immediate highest-BAB counterattack.",
            )
            "energy_font" -> PowerAction(
                "Standard",
                damage = "${(level + 1) / 2}d6 ${when (energyFontPolarity) {
                    MediumSpiritCasting.ENERGY_FONT_POSITIVE -> "positive"
                    MediumSpiritCasting.ENERGY_FONT_NEGATIVE -> "negative"
                    else -> "positive/negative"
                }}",
                saveDc = 10 + level / 2 + chaMod,
                resourceId = "medium_energy_font",
                resourceCost = 1,
                effect = "Channel ${(1 + chaMod).coerceAtLeast(1)} times/day; " + when (energyFontPolarity) {
                    MediumSpiritCasting.ENERGY_FONT_POSITIVE -> "positive polarity; cure spells are granted at every castable level."
                    MediumSpiritCasting.ENERGY_FONT_NEGATIVE -> "negative polarity; inflict spells are granted at every castable level."
                    else -> "choose a polarity when contacting the spirit."
                },
            )
            "overflowing_grace" -> PowerAction("On channel/healing trigger", effect = power.description)
            "marshals_order" -> PowerAction("With Spirit Surge", effect = power.description)
            "inspiring_call" -> PowerAction(
                if (level >= 17) "Swift" else if (level >= 11) "Move" else "Standard",
                effect = "+${spiritBonus(level)} competence to allies' saves or attack and damage for 1 round.",
            )
            "surprise_strike" -> PowerAction(
                "With qualifying attack",
                damage = "${level / 3}d6 precision",
                effect = power.description,
            )
            else -> PowerAction("Varies", effect = power.description)
        }
        return ClassOptionActionSummary(
            id = "medium_power_${spiritKey}_${power.key}",
            category = "Medium Spirit Power",
            name = power.name,
            action = summary.action,
            resourceId = summary.resourceId,
            resourceCost = summary.resourceCost,
            damage = summary.damage,
            saveDc = summary.saveDc,
            effect = summary.effect,
        )
    }

    fun classActions(
        character: Character,
        features: Set<String>,
        chaMod: Int,
    ): List<ClassOptionActionSummary> {
        val level = mediumLevel(character)
        if (level <= 0) return emptyList()
        val key = selectedSpiritKey(character)
        val spirit = MediumSpirits.spirits.firstOrNull { it.key == key }
        val energyFontPolarity = MediumSpiritCasting.energyFontPolarity(character)
        val powers = if (key != null) MediumSpirits.powersForSpirit(key, level) else emptyList()
        return buildList {
            add(
                ClassOptionActionSummary(
                    id = "medium_channel_spirit",
                    category = "Medium",
                    name = "Channel Spirit${spirit?.let { " (${it.name})" } ?: ""}",
                    action = "1 minute ritual / daily",
                    effect = spirit?.let {
                        "Channel ${it.name}. Spirit bonus ${spiritBonusSummary(key, level)}. " +
                            "Seance: ${it.seanceBoon} Influence 1–5; at 5 lose control (possession)."
                    } ?: "Select a legend (Archmage/Champion/Guardian/Hierophant/Marshal/Trickster) each day.",
                ),
            )
            if ("medium_spirit_surge" in features || level >= 1) {
                add(
                    ClassOptionActionSummary(
                        id = "medium_spirit_surge",
                        category = "Medium",
                        name = "Spirit Surge",
                        action = "After d20 (free)",
                        resourceId = null,
                        resourceCost = 0,
                        effect = "After failing a d20 modified by Spirit Bonus, add ${spiritSurgeDie(level)}; manually increase influence by 1." +
                            (if (key == "marshal") " Marshal spirit bonus +${spiritBonus(level)} also applies to this surge roll. " else " ") +
                            "Usable once per round while conscious and aware.",
                    ),
                )
            }
            if (level >= 2 && "medium_taboo" in features) {
                add(
                    ClassOptionActionSummary(
                        id = "medium_spirit_surge_taboo",
                        category = "Medium",
                        name = "Spirit Surge (Taboo Free Use)",
                        action = "After failed qualifying d20",
                        resourceId = "medium_taboo_free_surges",
                        resourceCost = 1,
                        effect = "Add ${spiritSurgeDie(level)} without increasing influence; accepting a taboo grants two uses/day.",
                    ),
                )
            }
            for (p in powers) {
                add(spiritPowerAction(key!!, p, level, chaMod, energyFontPolarity))
                if (p.key == "legendary_trickster") {
                    add(
                        ClassOptionActionSummary(
                            id = "medium_power_trickster_legendary_trickster_polymorph",
                            category = "Medium Spirit Power",
                            name = "Legendary Trickster: Change Form",
                            action = "At will",
                            resourceCost = 0,
                            effect = "Change form as greater polymorph and optionally mimic a specific individual; this does not consume the once-per-day chosen-result use.",
                        ),
                    )
                }
            }
            if (level >= 2) {
                add(
                    ClassOptionActionSummary(
                        id = "medium_taboo",
                        category = "Medium",
                        name = "Accept Taboo",
                        action = "Daily choice",
                        resourceId = null,
                        resourceCost = 0,
                        effect = spirit?.taboo
                            ?: "Accept one spirit taboo for two Spirit Surges without influence; breaking it imposes the published penalty and +1 influence.",
                    ),
                )
            }
            if (level >= 9) {
                add(
                    ClassOptionActionSummary(
                        id = "medium_propitiation",
                        category = "Medium",
                        name = "Propitiation",
                        action = "10 minutes",
                        resourceId = "medium_propitiation",
                        resourceCost = 1,
                        effect = "1/day lower influence by 1.",
                    ),
                )
            }
        }
    }
}

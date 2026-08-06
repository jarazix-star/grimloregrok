package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef

/**
 * Medium spirits (OA): Archmage, Champion, Guardian, Hierophant, Marshal, Trickster.
 * Includes intermediate / greater / supreme power ladders as selectable options by level.
 * PCGen: Medium Spirit Choice category.
 */
object MediumSpirits {
    const val SPIRIT_POOL = "medium_spirit"
    const val SPIRIT_SELECTION = "medium_spirit_choice"
    const val POWER_POOL = "medium_spirit_power"
    const val POWER_SELECTION = "medium_spirit_power_choice"
    const val TABOO_POOL = "medium_taboo"
    const val TABOO_SELECTION = "medium_taboo_choice"
    const val CHAMPION_EXOTIC_SELECTION = "medium_champion_exotic_weapon_choice"
    const val TRICKSTER_EDGE_SELECTION = "medium_trickster_edge_skill_choice"

    data class SpiritPowerSpec(
        val key: String,
        val name: String,
        val minLevel: Int,
        val description: String,
    )

    data class SpiritSpec(
        val key: String,
        val name: String,
        val summary: String,
        val spiritBonusAbility: Ability,
        val seanceBoon: String,
        val powers: List<SpiritPowerSpec>,
        val taboo: String,
    )

    val spirits: List<SpiritSpec> = listOf(
        SpiritSpec(
            "archmage", "Archmage", "Arcane power and spell-like gifts.", Ability.INT,
            "Damaging spells deal +2 damage of the same type to each target.",
            listOf(
                SpiritPowerSpec("archmage_arcana", "Archmage Arcana", 1, "Use mesmerist spells/day and add one sorcerer/wizard spell known of each castable level while channeling."),
                SpiritPowerSpec("archmage_surge", "Arcane Surge", 6, "Gain 1 influence to cast a medium spell known without a slot at +1 caster level and save DC; no metamagic."),
                SpiritPowerSpec("wild_arcana", "Wild Arcana", 11, "Gain 1 influence and expend a slot to cast any sorcerer/wizard spell of that level; no metamagic."),
                SpiritPowerSpec("legendary_archmage", "Legendary Archmage", 17, "Once/day cast any sorcerer/wizard spell without a slot or influence."),
            ),
            "Choose: resist willing divine magic; never pass up significant new knowledge; or use a magical solution whenever possible.",
        ),
        SpiritSpec(
            "champion", "Champion", "Martial prowess and weapon focus.", Ability.STR,
            "Gain +2 on all non-spell damage rolls.",
            listOf(
                SpiritPowerSpec("champions_prowess", "Champion's Prowess", 1, "Gain all martial weapon proficiencies and one chosen exotic weapon proficiency."),
                SpiritPowerSpec("sudden_attack", "Sudden Attack", 6, "Full attacks gain one extra attack at highest BAB; stacks with haste, not flurry or spell combat."),
                SpiritPowerSpec("fleet_charge", "Fleet Charge", 11, "As a swift plus full-round action, move up to speed then full attack; does not combine with Sudden Attack."),
                SpiritPowerSpec("legendary_champion", "Legendary Champion", 17, "Gain two reselectable combat feats; medium levels count as full BAB and one full-BAB class for them."),
            ),
            "Choose: resist willing arcane magic; attack only with one named manufactured weapon; or accept every challenge to prove martial prowess.",
        ),
        SpiritSpec(
            "guardian", "Guardian", "Defense and durability.", Ability.CON,
            "Gain +1 CMD.",
            listOf(
                SpiritPowerSpec("guardians_shield", "Guardian's Shield", 1, "Gain heavy armor, shield, and tower shield proficiency."),
                SpiritPowerSpec("absorb_blow", "Absorb Blow", 6, "Gain DR/- and resistance to acid, cold, electricity, fire, and sonic equal to half medium level."),
                SpiritPowerSpec("sudden_block", "Sudden Block", 11, "Use spirit surge after an attack hits to add the surge die to AC; on a converted miss, immediately counterattack."),
                SpiritPowerSpec("legendary_guardian", "Legendary Guardian", 17, "Once/day immediately ignore all effects of one attack against you."),
            ),
            "Choose: protect others whenever possible; remain above half HP; or remain silent and avoid sonic abilities and rage/fear/panic.",
        ),
        SpiritSpec(
            "hierophant", "Hierophant", "Divine energy and healing.", Ability.WIS,
            "Healing spells and abilities heal +2 damage per target (not items or fast healing).",
            listOf(
                SpiritPowerSpec("divine_surge", "Divine Surge", 1, "Use mesmerist spells/day and add one cleric/oracle spell known of each castable level while channeling."),
                SpiritPowerSpec("energy_font", "Energy Font", 6, "Channel positive or negative energy 1 + Charisma modifier times/day; add matching cure or inflict spells known."),
                SpiritPowerSpec("overflowing_grace", "Overflowing Grace", 11, "Overhealing or destroying with channel energy grants +1 sacred/profane to attacks, checks, skills, and saves for 1 round."),
                SpiritPowerSpec("legendary_hierophant", "Legendary Hierophant", 17, "Once/day request a no-cost minor miracle, subject to the spirit's deity."),
            ),
            "Choose: revere nature and avoid metal armor/shields; follow a paladin/antipaladin code; or never deliberately lie.",
        ),
        SpiritSpec(
            "marshal", "Marshal", "Leadership and teamwork.", Ability.CHA,
            "Choose any other legend's seance boon; participants may choose separately.",
            listOf(
                SpiritPowerSpec("marshals_order", "Marshal's Order", 1, "Use spirit surge for a seance ally's attacks, saves, ability/skill/concentration checks within 30 feet."),
                SpiritPowerSpec("inspiring_call", "Inspiring Call", 6, "Allies who see/hear gain spirit bonus as competence to saves or attack and damage for 1 round."),
                SpiritPowerSpec("decisive_strike", "Decisive Strike", 11, "Gain 1 influence to grant an ally an attack as a swift action or any standard action as your standard action."),
                SpiritPowerSpec("legendary_marshal", "Legendary Marshal", 17, "Use a 1d6 lesser spirit surge without influence, spirit bonus, or free-surge expenditure."),
            ),
            "Choose: let fleeing enemies escape; never leave or sacrifice an ally; or always spread the party's legend when possible.",
        ),
        SpiritSpec(
            "trickster", "Trickster", "Skills and cunning.", Ability.DEX,
            "Choose one skill: +1, and it becomes a class skill.",
            listOf(
                SpiritPowerSpec("tricksters_edge", "Trickster's Edge", 1, "Choose two class skills; treat them as having extra ranks equal to medium level, capped by character level."),
                SpiritPowerSpec("surprise_strike", "Surprise Strike", 6, "Deal medium level/3 d6 precision damage against denied-Dex targets; first attack each day treats each target as flat-footed."),
                SpiritPowerSpec("transfer_magic", "Transfer Magic", 11, "Gain 1 influence and make a melee touch to steal one highest-level harmless spell effect and its remaining duration."),
                SpiritPowerSpec("legendary_trickster", "Legendary Trickster", 17, "Once/day choose a d20 skill-check result; change form at will as greater polymorph, including specific individuals."),
            ),
            "Choose: never reveal your true identity; never tell the truth; or always accept the most lucrative offer.",
        ),
    )

    fun keyFromOptionId(optionId: String): String? =
        optionId.removePrefix("medium_spirit_").takeIf { optionId.startsWith("medium_spirit_") }

    fun powersForSpirit(spiritKey: String, mediumLevel: Int): List<SpiritPowerSpec> =
        spirits.firstOrNull { it.key == spiritKey }?.powers?.filter { it.minLevel <= mediumLevel }.orEmpty()

    val options: List<SelectableOptionDef> = spirits.map { s ->
        SelectableOptionDef(
            id = "medium_spirit_${s.key}",
            poolId = SPIRIT_POOL,
            name = s.name,
            description = buildString {
                append(s.summary)
                append(" Spirit bonus ability: ${s.spiritBonusAbility.name}.")
                append(" Seance: ${s.seanceBoon}")
                append(" Taboo: ${s.taboo}")
                append(" Powers: ${s.powers.joinToString { "${it.name}@${it.minLevel}" }}.")
            },
        )
    }

    val powerOptions: List<SelectableOptionDef> = spirits.flatMap { s ->
        s.powers.map { p ->
            SelectableOptionDef(
                id = "medium_power_${s.key}_${p.key}",
                poolId = POWER_POOL,
                name = "${s.name}: ${p.name}",
                description = p.description,
                prerequisites = listOf(Prerequisite.HasClassLevel("medium", p.minLevel)),
            )
        }
    }

    val tabooOptions: List<SelectableOptionDef> = spirits.map { s ->
        SelectableOptionDef(
            id = "medium_taboo_${s.key}",
            poolId = TABOO_POOL,
            name = "${s.name} Taboo",
            description = s.taboo + " Accepting a taboo reduces influence cost of spirit powers for the day.",
            prerequisites = listOf(Prerequisite.HasClassLevel("medium", 2)),
        )
    }

    val allSelectableOptions: List<SelectableOptionDef> = options + powerOptions + tabooOptions
}

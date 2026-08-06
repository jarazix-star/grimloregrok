package com.grimlore.app.engine

import com.grimlore.app.model.SpellDef
import com.grimlore.app.model.Character
import com.grimlore.app.model.SpellDiceSummary
import com.grimlore.app.model.SpellResolutionSummary
import com.grimlore.app.model.SpellAttackType
import com.grimlore.app.model.SpellcastingSummary
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.MythicSpellDef
import com.grimlore.app.model.SpellSchool
import com.grimlore.app.model.levelForCastingClass

private val PER_LEVEL_DICE = Regex(
    """(\d+)d(\d+)(?:\s+[a-z-]+)?\s+damage\s*(?:per|/)\s*(?:caster\s+)?level(?:\s*\(max(?:imum)?\s+(\d+)d\d+\))?""",
    RegexOption.IGNORE_CASE,
)
private val SLASH_LEVEL_DICE = Regex(
    """(\d+)d(\d+)\s*/\s*(?:caster\s+)?level(?:\s*\(max(?:imum)?\s+(\d+)d\d+\))?\s*(?:[a-z-]+\s+)?damage""",
    RegexOption.IGNORE_CASE,
)
private val DICE_PLUS_LEVEL = Regex(
    """(\d+)d(\d+)(?:\s+[a-z-]+)?(?:\s+damage)?\s*\+\s*(\d+)\s*/\s*(?:caster\s+)?level\s*\(max\s*\+\s*(\d+)\)""",
    RegexOption.IGNORE_CASE,
)
private val FIXED_DAMAGE_DICE = Regex(
    """(\d+)d(\d+)(?:\s*\+\s*(\d+))?(?:\s+[a-z-]+){0,2}\s+damage""",
    RegexOption.IGNORE_CASE,
)
private val HEALING_DICE = Regex(
    """(?:cures?|heals?)\s+(\d+)d(\d+)(?:\s+damage)?(?:\s*\+\s*(\d+)\s*/\s*(?:caster\s+)?level\s*\(max\s*\+\s*(\d+)\))?""",
    RegexOption.IGNORE_CASE,
)
private val PCGEN_CL_FIRST_CAPPED_DICE = Regex(
    """(?:(?:deals?|inflicts?)\s+)?\(min\(CASTERLEVEL(?:\s*/\s*(\d+))?\s*,\s*(\d+)\)\)d(\d+)(?:\s+[a-z-]+){0,2}(?:\s+damage)?""",
    RegexOption.IGNORE_CASE,
)
private val PCGEN_CAP_FIRST_CAPPED_DICE = Regex(
    """(?:(?:deals?|inflicts?)\s+)?\(min\((\d+)\s*,\s*CASTERLEVEL(?:\s*/\s*(\d+))?\)\)d(\d+)(?:\s+[a-z-]+){0,2}(?:\s+damage)?""",
    RegexOption.IGNORE_CASE,
)

private val MYTHIC_DICE_PER_LEVEL = Regex(
    """(?i)(?:(?:damage(?: cured)?|healing) (?:increases? to|is|becomes)|(?:the spell )?(?:deals|heals|cures))\s+""" +
        """(\d+)d(\d+)(?:\s+[a-z-]+)?\s*(?:damage)?\s*(?:per|/)\s*(?:(\d+)\s*)?(?:caster\s+)?level""" +
        """(?:\s*\(max(?:imum)?\s+(\d+)d\d+\))?""",
)
private val MYTHIC_DICE_PLUS_LEVEL = Regex(
    """(?i)(?:(?:damage(?: cured)?|healing) (?:increases? to|is|becomes)|(?:the spell )?(?:deals|heals|cures))\s+""" +
        """(\d+)d(\d+)\s*\+\s*(\d+)\s*(?:per|/)\s*(?:caster\s+)?level\s*""" +
        """\(max(?:imum)?\s*\+?\s*(\d+)\)""",
)
private val MYTHIC_FIXED_DICE = Regex(
    """(?i)(?:(?:damage(?: cured)?|healing) (?:increases? to|is|becomes)|(?:the spell )?(?:deals|heals|cures))\s+""" +
        """(\d+)d(\d+)(?:\s*\+\s*(\d+))?""",
)
private val MYTHIC_FLAT_PER_LEVEL = Regex(
    """(?i)(?:damage(?: cured)?|healing) (?:increases? to|is|becomes)\s+(\d+)\s*(?:per|/)\s*""" +
        """(?:caster\s+)?level(?:\s*\(max(?:imum)?\s+(\d+)\))?""",
)
private val MYTHIC_DICE_PER_TIER = Regex(
    """(?i)(\d+)d(\d+)\s+(?:[a-z-]+\s+)?damage\s+per\s+(?:mythic\s+)?tier""",
)

private fun SpellDef.damageType(): String? = listOf("acid", "cold", "electricity", "fire", "force", "sonic")
    .firstOrNull { it in descriptors || description.contains(it, ignoreCase = true) }

/** Exact retained wording only; broad "touch" references are not assumed to require an attack. */
fun spellAttackType(spell: SpellDef): SpellAttackType? = when {
    spell.id == "scorching_ray" -> SpellAttackType.RANGED_TOUCH
    spell.description.contains("ranged touch attack", ignoreCase = true) -> SpellAttackType.RANGED_TOUCH
    spell.description.contains("melee touch attack", ignoreCase = true) -> SpellAttackType.MELEE_TOUCH
    spell.description.startsWith("Touch attack", ignoreCase = true) -> SpellAttackType.MELEE_TOUCH
    else -> null
}

/**
 * Converts the deliberately terse retained spell descriptions into bounded dice expressions.
 * It only accepts unambiguous dice immediately tied to damage/healing language. Unsupported or
 * choice-dependent spells return an empty list instead of inventing a roll.
 */
fun computeSpellDice(spell: SpellDef, casterLevel: Int): List<SpellDiceSummary> {
    val cl = casterLevel.coerceAtLeast(0)
    val type = spell.damageType()
    when (spell.id) {
        "magic_missile" -> return listOf(
            SpellDiceSummary(
                diceCount = 1,
                dieSides = 4,
                flatBonus = 1,
                instances = (1 + (cl - 1).coerceAtLeast(0) / 2).coerceAtMost(5),
                damageType = "force",
                note = "missiles may strike the same or different targets",
            ),
        )
        "scorching_ray" -> return listOf(
            SpellDiceSummary(
                diceCount = 4,
                dieSides = 6,
                instances = (1 + (cl - 3).coerceAtLeast(0) / 4).coerceAtMost(3),
                damageType = "fire",
                note = "each ray requires a ranged touch attack",
            ),
        )
        "acid_arrow" -> return listOf(
            SpellDiceSummary(
                diceCount = 2,
                dieSides = 4,
                instances = 1 + cl / 3,
                damageType = "acid",
                note = "one damage instance per round",
            ),
        )
        "chain_lightning" -> {
            val primaryDice = cl.coerceAtMost(20)
            return listOf(
                SpellDiceSummary(primaryDice, 6, damageType = "electricity", note = "primary target"),
                SpellDiceSummary(
                    diceCount = primaryDice / 2,
                    dieSides = 6,
                    instances = cl.coerceAtMost(20),
                    damageType = "electricity",
                    note = "up to one secondary target per caster level",
                ),
            )
        }
    }

    HEALING_DICE.find(spell.description)?.let { match ->
        val (count, sides, perLevel, cap) = match.destructured
        return listOf(
            SpellDiceSummary(
                diceCount = count.toInt(),
                dieSides = sides.toInt(),
                flatBonus = if (perLevel.isBlank()) 0 else minOf(cl * perLevel.toInt(), cap.toInt()),
                kind = "healing",
                note = if (spell.description.contains("undead", ignoreCase = true)) "damage to undead" else "",
            ),
        )
    }

    DICE_PLUS_LEVEL.find(spell.description)?.let { match ->
        val (count, sides, perLevel, cap) = match.destructured
        return listOf(
            SpellDiceSummary(
                diceCount = count.toInt(),
                dieSides = sides.toInt(),
                flatBonus = minOf(cl * perLevel.toInt(), cap.toInt()),
                damageType = type,
            ),
        )
    }

    (PER_LEVEL_DICE.find(spell.description) ?: SLASH_LEVEL_DICE.find(spell.description))?.let { match ->
        val (perLevel, sides, maximum) = match.destructured
        val dice = cl * perLevel.toInt()
        return listOf(
            SpellDiceSummary(
                diceCount = if (maximum.isBlank()) dice else minOf(dice, maximum.toInt()),
                dieSides = sides.toInt(),
                damageType = type,
            ),
        )
    }

    val pcgenCapped = buildList {
        PCGEN_CL_FIRST_CAPPED_DICE.findAll(spell.description).forEach { match ->
            if (!match.value.contains("deal", true) && !match.value.contains("damage", true)) return@forEach
            val (divisorText, capText, sidesText) = match.destructured
            add(
                SpellDiceSummary(
                    diceCount = minOf(cl / (divisorText.toIntOrNull() ?: 1), capText.toInt()),
                    dieSides = sidesText.toInt(),
                    damageType = type,
                ),
            )
        }
        PCGEN_CAP_FIRST_CAPPED_DICE.findAll(spell.description).forEach { match ->
            if (!match.value.contains("deal", true) && !match.value.contains("damage", true)) return@forEach
            val (capText, divisorText, sidesText) = match.destructured
            add(
                SpellDiceSummary(
                    diceCount = minOf(cl / (divisorText.toIntOrNull() ?: 1), capText.toInt()),
                    dieSides = sidesText.toInt(),
                    damageType = type,
                ),
            )
        }
    }.distinct()
    if (pcgenCapped.isNotEmpty()) return pcgenCapped

    val fixed = FIXED_DAMAGE_DICE.findAll(spell.description).map { match ->
        val (count, sides, bonus) = match.destructured
        SpellDiceSummary(
            diceCount = count.toInt(),
            dieSides = sides.toInt(),
            flatBonus = bonus.toIntOrNull() ?: 0,
        )
    }.distinct().toList()
    return if (fixed.size == 1) fixed.map { it.copy(damageType = type) } else fixed
}

/**
 * Extracts only roll expressions that the retained mythic rules explicitly identify as damage
 * or healing. Durations, random target counts, ability damage, and unrelated dice are ignored.
 * This lets every imported mythic-spell catalog participate without pretending that prose-only
 * tactical clauses have been automated.
 */
private fun computeMythicDiceFromText(
    spell: SpellDef,
    text: String,
    casterLevel: Int,
    mythicTier: Int,
): List<SpellDiceSummary> {
    val cl = casterLevel.coerceAtLeast(0)
    val type = spell.damageType()
    val healing = text.contains("damage cured", ignoreCase = true) ||
        text.contains("heals", ignoreCase = true) || text.contains("healing", ignoreCase = true)
    val kind = if (healing) "healing" else "damage"

    MYTHIC_DICE_PLUS_LEVEL.find(text)?.let { match ->
        val (count, sides, perLevel, cap) = match.destructured
        return listOf(
            SpellDiceSummary(
                count.toInt(), sides.toInt(), minOf(cl * perLevel.toInt(), cap.toInt()),
                kind = kind, damageType = type, note = "mythic",
            ),
        )
    }
    MYTHIC_DICE_PER_LEVEL.find(text)?.let { match ->
        val (perLevelDice, sides, divisorText, maximum) = match.destructured
        val divisor = divisorText.toIntOrNull()?.coerceAtLeast(1) ?: 1
        val count = (cl / divisor) * perLevelDice.toInt()
        return listOf(
            SpellDiceSummary(
                if (maximum.isBlank()) count else minOf(count, maximum.toInt()),
                sides.toInt(), kind = kind, damageType = type, note = "mythic",
            ),
        )
    }
    MYTHIC_FLAT_PER_LEVEL.find(text)?.let { match ->
        val (perLevel, maximum) = match.destructured
        val amount = cl * perLevel.toInt()
        return listOf(
            SpellDiceSummary(
                0, 0, if (maximum.isBlank()) amount else minOf(amount, maximum.toInt()),
                kind = kind, damageType = type, note = "mythic",
            ),
        )
    }
    MYTHIC_DICE_PER_TIER.find(text)?.let { match ->
        val (count, sides) = match.destructured
        return listOf(
            SpellDiceSummary(
                count.toInt() * mythicTier.coerceAtLeast(0), sides.toInt(),
                kind = kind, damageType = type, note = "mythic tier scaling",
            ),
        )
    }
    MYTHIC_FIXED_DICE.find(text)?.let { match ->
        val (count, sides, bonus) = match.destructured
        val baseInstances = computeSpellDice(spell, cl).firstOrNull()?.instances ?: 1
        val repeated = text.contains("each missile", true) || text.contains("each ray", true)
        return listOf(
            SpellDiceSummary(
                count.toInt(), sides.toInt(), bonus.toIntOrNull() ?: 0,
                instances = if (repeated) baseInstances else 1,
                kind = kind, damageType = type, note = "mythic",
            ),
        )
    }
    return emptyList()
}

/** Roll-ready mythic replacement expressions. Augmented text wins only when it states a new
 * numeric expression; otherwise the ordinary mythic expression remains in force. */
fun computeMythicSpellDice(
    spell: SpellDef,
    upgrade: MythicSpellDef,
    casterLevel: Int,
    mythicTier: Int,
    augmented: Boolean = false,
): List<SpellDiceSummary> {
    val base = when (spell.id) {
        "blade_barrier" -> listOf(SpellDiceSummary(casterLevel.coerceAtMost(20), 8, damageType = "force", note = "mythic"))
        "breath_of_life" -> listOf(SpellDiceSummary(5, 12, casterLevel.coerceAtMost(25), kind = "healing", note = "mythic"))
        "burning_hands" -> listOf(SpellDiceSummary(casterLevel.coerceAtMost(5), 6, damageType = "fire", note = "mythic"))
        "call_lightning" -> listOf(
            SpellDiceSummary(3, 10, damageType = "electricity/sonic", note = "mythic bolt"),
            SpellDiceSummary(5, 10, damageType = "electricity/sonic", note = "mythic bolt outdoors in stormy weather"),
        )
        "chain_lightning" -> {
            val dice = casterLevel.coerceAtMost(20)
            listOf(
                SpellDiceSummary(dice, 10, damageType = "electricity", note = "mythic primary target"),
                SpellDiceSummary(dice, 10, instances = casterLevel.coerceAtMost(20), damageType = "electricity", note = "mythic secondary targets"),
            )
        }
        "cone_of_cold" -> listOf(SpellDiceSummary(casterLevel.coerceAtMost(15), 10, damageType = "cold", note = "mythic"))
        "cure_light_wounds" -> listOf(SpellDiceSummary(2, 8, minOf(casterLevel * 2, 10), kind = "healing", note = "mythic"))
        "cure_moderate_wounds" -> listOf(SpellDiceSummary(4, 8, minOf(casterLevel * 2, 20), kind = "healing", note = "mythic"))
        "cure_serious_wounds" -> listOf(SpellDiceSummary(6, 8, minOf(casterLevel * 2, 30), kind = "healing", note = "mythic"))
        "cure_critical_wounds" -> listOf(SpellDiceSummary(8, 8, minOf(casterLevel * 2, 40), kind = "healing", note = "mythic"))
        "disintegrate" -> listOf(
            SpellDiceSummary((casterLevel * 3).coerceAtMost(60), 6, damageType = "force", note = "failed save; plus 1d4 Constitution damage"),
            SpellDiceSummary(5, 8, flatBonus = 0, damageType = "force", note = "successful save; plus 1 Constitution damage"),
        )
        "fireball" -> listOf(SpellDiceSummary(casterLevel.coerceAtMost(10), 10, damageType = "fire", note = "mythic"))
        "flame_strike" -> listOf(SpellDiceSummary(casterLevel.coerceAtMost(15), 8, damageType = "fire/divine", note = "mythic"))
        "harm" -> listOf(SpellDiceSummary(0, 0, minOf(casterLevel * 15, 225), kind = "damage", note = "mythic"))
        "heal" -> listOf(SpellDiceSummary(0, 0, minOf(casterLevel * 15, 225), kind = "healing", note = "mythic"))
        "inflict_light_wounds" -> listOf(SpellDiceSummary(2, 8, minOf(casterLevel * 2, 10), damageType = "negative", note = "mythic"))
        "inflict_moderate_wounds" -> listOf(SpellDiceSummary(4, 8, minOf(casterLevel * 2, 20), damageType = "negative", note = "mythic"))
        "inflict_serious_wounds" -> listOf(SpellDiceSummary(6, 8, minOf(casterLevel * 2, 30), damageType = "negative", note = "mythic"))
        "inflict_critical_wounds" -> listOf(SpellDiceSummary(8, 8, minOf(casterLevel * 2, 40), damageType = "negative", note = "mythic"))
        "lightning_bolt" -> listOf(SpellDiceSummary(casterLevel.coerceAtMost(10), 8, damageType = "electricity", note = "mythic"))
        "magic_missile" -> listOf(SpellDiceSummary(2, 4, 1, (1 + (casterLevel - 1).coerceAtLeast(0) / 2).coerceAtMost(5), damageType = "force", note = "mythic missiles"))
        "meteor_swarm" -> listOf(
            SpellDiceSummary(2, 10, damageType = "bludgeoning", note = "mythic path damage"),
            SpellDiceSummary(6, 10, damageType = "fire", note = "mythic explosion"),
        )
        "polar_ray" -> listOf(SpellDiceSummary(casterLevel.coerceAtMost(25), 8, damageType = "cold", note = "mythic; plus 1d6 Dexterity drain"))
        "scorching_ray" -> listOf(SpellDiceSummary(6, 6, instances = (1 + (casterLevel - 3).coerceAtLeast(0) / 4).coerceAtMost(3), damageType = "fire", note = "mythic rays"))
        "shocking_grasp" -> listOf(SpellDiceSummary(casterLevel.coerceAtMost(5), 8, damageType = "electricity", note = "mythic"))
        else -> computeMythicDiceFromText(spell, upgrade.mythicEffect, casterLevel, mythicTier)
    }
    if (!augmented || upgrade.augmentedEffect == null) return base
    return when (spell.id) {
        "fireball" -> listOf(SpellDiceSummary(casterLevel.coerceAtMost(20), 10, damageType = "fire", note = "augmented mythic; bypasses resistance/immunity"))
        "disintegrate" -> base.map { it.copy(instances = 2, note = "augmented mythic rays; ${it.note}") }
        "magic_missile" -> base.map { it.copy(instances = it.instances * 2, note = "augmented mythic missiles") }
        "meteor_swarm" -> listOf(
            SpellDiceSummary(4, 10, damageType = "bludgeoning", note = "augmented mythic path damage"),
            SpellDiceSummary(10, 10, damageType = "fire", note = "augmented mythic explosion"),
        )
        else -> computeMythicDiceFromText(spell, upgrade.augmentedEffect, casterLevel, mythicTier).ifEmpty { base }
    }
}

private fun spellSchoolOptionId(school: SpellSchool): String = "spell_school_${school.name.lowercase()}"

private fun spellFocusDcBonus(character: Character?, spell: SpellDef): Int {
    character ?: return 0
    val optionId = spellSchoolOptionId(spell.school)
    val levelChoices = effectiveFeatChoices(character)
    val spellFocus = levelChoices.any { it.featId == "spell_focus" && it.optionId == optionId }
    val greater = levelChoices.any { it.featId == "greater_spell_focus" && it.optionId == optionId }
    val mythic = character.mythicTiers.any {
        it.mythicFeatChoice == "mythic_spell_focus" && it.mythicFeatOptionId == optionId
    }
    val ordinary = (if (spellFocus) 1 else 0) + (if (greater) 1 else 0)
    return if (mythic) ordinary * 2 else ordinary
}

private fun spellResistanceCheckBonus(character: Character?, spell: SpellDef, casterLevel: Int): Int? {
    val resistance = spell.spellResistance.trim()
    if (resistance.isBlank() || resistance.equals("no", true) || resistance.equals("none", true) ||
        resistance in setOf("-", "—", "â€”")
    ) return null
    character ?: return casterLevel
    val featIds = effectiveFeatChoices(character).mapNotNull { it.featId }.toSet()
    val spellPenetration = "spell_penetration" in featIds
    val greater = "greater_spell_penetration" in featIds
    val mythic = character.mythicTiers.any { it.mythicFeatChoice == "mythic_spell_penetration" }
    val ordinary = (if (spellPenetration) 2 else 0) + (if (greater) 2 else 0)
    val mythicBonus = if (!mythic) 0 else if (greater) character.mythicTiers.size else character.mythicTiers.size / 2
    return casterLevel + ordinary + mythicBonus
}

fun computeSpellResolutions(
    spellcastingByClass: Map<String, SpellcastingSummary>,
    rules: RulesDatabase,
    grantedSpellLevelsByClass: Map<String, Map<String, Int>> = emptyMap(),
    character: Character? = null,
): List<SpellResolutionSummary> = spellcastingByClass.values.flatMap { casting ->
    val healingDomainActive = character != null &&
        character.levels.any { level -> level.selections.values.any { "domain_healing" in it } } &&
        casting.classId in setOf("cleric", "inquisitor") &&
        character.levels.count { it.classId == casting.classId } >= 6
    val visibleSpellIds = casting.knownSpells + casting.preparedSpells.map { it.entry.spellId } +
        casting.bonusSpontaneousSpells + casting.clericSpontaneousSpells
    visibleSpellIds.mapNotNull { spellId ->
        val spell = rules.spells[spellId] ?: return@mapNotNull null
        val level = grantedSpellLevelsByClass[casting.classId]?.get(spellId)
            ?: casting.availableSpellLevels[spellId]
            ?: spell.levelForCastingClass(casting.classId)
            ?: return@mapNotNull null
        val dc = (casting.saveDcBySpellLevel[level] ?: return@mapNotNull null) +
            elementalFocusDcBonus(character, spell) + spellFocusDcBonus(character, spell)
        val upgrade = rules.mythicSpells[spellId]
        val tier = character?.mythicTiers?.size ?: 0
        fun applyHealersBlessing(dice: List<SpellDiceSummary>): List<SpellDiceSummary> =
            if (!healingDomainActive || !spellId.startsWith("cure_")) dice else dice.map { summary ->
                if (summary.kind != "healing") summary else summary.copy(
                    resultMultiplierNumerator = 3,
                    resultMultiplierDenominator = 2,
                    note = listOf(summary.note, "Healer's Blessing").filter(String::isNotBlank).joinToString("; "),
                )
            }
        SpellResolutionSummary(
            classId = casting.classId,
            spellId = spellId,
            spellLevel = level,
            casterLevel = casting.casterLevel,
            saveDc = dc,
            savingThrow = spell.savingThrow,
            dice = applyHealersBlessing(computeSpellDice(spell, casting.casterLevel)),
            mythicDice = applyHealersBlessing(
                upgrade?.let { computeMythicSpellDice(spell, it, casting.casterLevel, tier) }.orEmpty(),
            ),
            augmentedMythicDice = upgrade?.takeIf { it.augmentedEffect != null }?.let {
                applyHealersBlessing(computeMythicSpellDice(spell, it, casting.casterLevel, tier, augmented = true))
            }.orEmpty(),
            attackType = spellAttackType(spell),
            spellResistanceCheckBonus = spellResistanceCheckBonus(character, spell, casting.casterLevel),
        )
    }
}.sortedWith(compareBy<SpellResolutionSummary> { it.classId }.thenBy { it.spellLevel }.thenBy { it.spellId })

/** Elemental Focus and Greater Elemental Focus only affect damaging spells of the chosen type. */
private fun elementalFocusDcBonus(character: Character?, spell: SpellDef): Int {
    character ?: return 0
    val energy = spell.damageType() ?: return 0
    val choices = effectiveFeatChoices(character)
    val optionId = "elephant_energy_$energy"
    val elemental = choices.any { it.featId == "elemental_focus" && it.optionId == optionId }
    if (!elemental) return 0
    val greater = choices.any { it.featId == "greater_elemental_focus" && it.optionId == optionId }
    return 1 + if (greater) 1 else 0
}

package com.grimlore.app.engine

import com.grimlore.app.model.SkillDef
import com.grimlore.app.model.SkillId
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.ArchetypeDef
import com.grimlore.app.model.ArchetypeRulesTextDef

/**
 * Mechanics recovered from a descriptive imported record only when its wording is sufficiently
 * narrow to be safe as an always-on character-sheet change. This is deliberately conservative:
 * situational bonuses ("against poison", "while mounted", "when charging"), player choices, and
 * activated abilities remain uncompiled until they receive structured data or a toggle.
 */
data class CompiledPassiveMechanics(
    val modifiers: List<StatModifier> = emptyList(),
    val grantedClassSkillIds: Set<SkillId> = emptySet(),
)

data class MechanicalCoverage(
    val total: Int,
    val explicit: Int,
    val conservativelyCompiled: Int = 0,
    val structuralOnly: Int = 0,
) {
    val referenceOnly: Int get() = total - explicit - conservativelyCompiled - structuralOnly
}

/** A stable audit surface so future content batches cannot quietly claim mechanical parity merely
 * because they have descriptions. Categories deliberately distinguish executable effects from
 * archetype feature replacement, which is structural but does not implement the new features. */
fun auditMechanicalCoverage(rules: RulesDatabase): Map<String, MechanicalCoverage> {
    val featExplicit = rules.feats.values.count {
        it.modifiers.isNotEmpty() || it.grantedClassSkillIds.isNotEmpty() || it.grantedEffectIds.isNotEmpty()
    }
    // tierAmount = 10 here is diagnostic only (probing whether tier-scaled phrasing matches at
    // all, not a real character) - actual resolution always uses the character's real tier.
    val featCompiled = rules.feats.values.count { feat ->
        feat.modifiers.isEmpty() && feat.grantedClassSkillIds.isEmpty() && feat.grantedEffectIds.isEmpty() &&
            compilePassiveMechanics(feat.benefit, rules.skills.values, tierAmount = 10).let {
                it.modifiers.isNotEmpty() || it.grantedClassSkillIds.isNotEmpty()
            }
    }
    val classFeatureExplicit = rules.classFeatures.values.count {
        it.modifiers.isNotEmpty() || it.grantedClassSkillIds.isNotEmpty() || it.grantedEffectIds.isNotEmpty()
    }
    val classFeatureCompiled = rules.classFeatures.values.count { feature ->
        feature.modifiers.isEmpty() && feature.grantedClassSkillIds.isEmpty() && feature.grantedEffectIds.isEmpty() &&
            compilePassiveMechanics(feature.description, rules.skills.values, tierAmount = 10).let {
                it.modifiers.isNotEmpty() || it.grantedClassSkillIds.isNotEmpty()
            }
    }
    val mythicPowerCompiled = rules.mythicPowers.values.count { power ->
        compilePassiveMechanics(power.description, rules.skills.values, tierAmount = 10).let {
            it.modifiers.isNotEmpty() || it.grantedClassSkillIds.isNotEmpty()
        }
    }
    val traitExplicit = rules.traits.values.count {
        it.modifiers.isNotEmpty() || it.grantedClassSkillIds.isNotEmpty() || it.grantedEffectIds.isNotEmpty()
    }
    val traitCompiled = rules.traits.values.count { trait ->
        trait.modifiers.isEmpty() && trait.grantedClassSkillIds.isEmpty() && trait.grantedEffectIds.isEmpty() &&
            compilePassiveMechanics(trait.description, rules.skills.values).let {
                it.modifiers.isNotEmpty() || it.grantedClassSkillIds.isNotEmpty()
            }
    }
    val archetypeExplicit = rules.archetypes.values.count {
        it.modifiersByLevel.isNotEmpty() || it.grantedClassSkillIds.isNotEmpty() ||
            it.grantedEffectIdsByLevel.isNotEmpty() || rules.archetypeMechanics[it.id]?.let { mechanics ->
                mechanics.modifiers.isNotEmpty() || mechanics.resources.isNotEmpty() ||
                    mechanics.actions.isNotEmpty() || mechanics.grantedFeats.isNotEmpty() ||
                    mechanics.grantedEffects.isNotEmpty()
            } == true
    }
    val archetypeCompiled = rules.archetypes.values.count { archetype ->
        archetype.modifiersByLevel.isEmpty() && archetype.grantedClassSkillIds.isEmpty() &&
            archetype.grantedEffectIdsByLevel.isEmpty() && archetype.id !in rules.archetypeMechanics &&
            rules.archetypeRulesText[archetype.id]?.let { source ->
                compileArchetypePassiveMechanics(archetype, source, 20, rules.skills.values).modifiers.isNotEmpty()
            } == true
    }
    val archetypeStructural = rules.archetypes.values.count {
        it.modifiersByLevel.isEmpty() && it.grantedClassSkillIds.isEmpty() && it.grantedEffectIdsByLevel.isEmpty() &&
            it.id !in rules.archetypeMechanics &&
            rules.archetypeRulesText[it.id]?.let { source ->
                compileArchetypePassiveMechanics(it, source, 20, rules.skills.values).modifiers.isEmpty()
            } != false &&
            (it.removesFeaturesAtLevel.isNotEmpty() || it.removesFeaturesEverywhere.isNotEmpty() || it.addsFeaturesByLevel.isNotEmpty())
    }
    val spellExplicit = rules.spells.values.count { spell ->
        spell.effectIds.isNotEmpty() || spell.id in rules.effects
    }
    val mundaneExplicit = rules.items.values.count {
        it is ItemDef.Weapon || it is ItemDef.Armor ||
            (it is ItemDef.Gear && (it.modifiers.isNotEmpty() || it.grantedEffectIds.isNotEmpty()))
    }
    val magicExplicit = rules.magicItems.values.count {
        it.modifiers.isNotEmpty() || it.grantedEffectIds.isNotEmpty()
    }
    return linkedMapOf(
        "feats" to MechanicalCoverage(rules.feats.size, featExplicit, featCompiled),
        "traits" to MechanicalCoverage(rules.traits.size, traitExplicit, traitCompiled),
        "classFeatures" to MechanicalCoverage(rules.classFeatures.size, classFeatureExplicit, classFeatureCompiled),
        "mythicPowers" to MechanicalCoverage(rules.mythicPowers.size, 0, mythicPowerCompiled),
        "archetypes" to MechanicalCoverage(
            rules.archetypes.size,
            archetypeExplicit,
            conservativelyCompiled = archetypeCompiled,
            structuralOnly = archetypeStructural,
        ),
        "spells" to MechanicalCoverage(rules.spells.size, spellExplicit),
        "mundaneItems" to MechanicalCoverage(rules.items.size, mundaneExplicit),
        "magicItems" to MechanicalCoverage(rules.magicItems.size, magicExplicit),
    )
}

/**
 * Recover only passive, sheet-computable modifiers from feature sections the archetype actually
 * grants at or below [classLevel]. The structural importer retained feature IDs and levels while
 * [ArchetypeRulesTextDef] retained the source prose; joining those two records avoids applying a
 * 10th-level feature at level 1 and avoids treating the entire archetype article as one blob.
 */
fun compileArchetypePassiveMechanics(
    archetype: ArchetypeDef,
    source: ArchetypeRulesTextDef,
    classLevel: Int,
    skills: Collection<SkillDef>,
): CompiledPassiveMechanics {
    val headings = source.headings.drop(1)
    if (headings.isEmpty() || archetype.addsFeaturesByLevel.isEmpty()) return CompiledPassiveMechanics()
    val textLower = source.rulesText.lowercase()
    val sectionStarts = headings.mapNotNull { heading ->
        val start = textLower.lastIndexOf(heading.lowercase())
        if (start < 0) null else heading to start
    }.sortedBy { it.second }
    val modifiers = mutableListOf<StatModifier>()
    val classSkills = mutableSetOf<SkillId>()
    archetype.addsFeaturesByLevel.toSortedMap().forEach { (level, featureIds) ->
        if (level > classLevel) return@forEach
        featureIds.forEach { featureId ->
            val normalizedId = normalizeRuleLabel(featureId)
            val matchIndex = sectionStarts.indexOfLast { (heading, _) ->
                val normalizedHeading = normalizeRuleLabel(heading.substringBefore('('))
                normalizedHeading.isNotBlank() && normalizedId.endsWith(normalizedHeading)
            }
            if (matchIndex < 0) return@forEach
            val start = sectionStarts[matchIndex].second
            val end = sectionStarts.getOrNull(matchIndex + 1)?.second ?: source.rulesText.length
            val section = source.rulesText.substring(start, end)
                .replace(Regex("(?i)\\b(?:he|she|it) gains\\b"), "you gain")
                .replace(Regex("(?i)\\b(?:an?|the) [a-z][a-z' -]{0,40} gains\\b"), "you gain")
            val compiled = compilePassiveMechanics(section, skills)
            modifiers += compiled.modifiers
            classSkills += compiled.grantedClassSkillIds
        }
    }
    return CompiledPassiveMechanics(
        modifiers = modifiers.distinctBy {
            listOf(it.target, it.amount, it.skillId, it.bonusType, it.condition, it.descriptor)
        },
        grantedClassSkillIds = classSkills,
    )
}

private fun normalizeRuleLabel(value: String): String = value.lowercase()
    .replace(Regex("[^a-z0-9]+"), " ")
    .trim()

private val CONDITIONAL_MARKERS = listOf(
    " against ", " while ", " when ", " whenever ", " if ", " during ", " unless ",
    " to confirm ", " made to ", " made while ", " made against ", " with a ", " using ",
    " choose ", " select one ", " once per ",
    // Added while surveying attack/damage/AC/CMB/CMD bonus phrasing across the scraped
    // libraries: these turned out overwhelmingly situational ("as long as you wield only...",
    // "provided you remain adjacent...") but don't always contain one of the markers above.
    " as long as ", " so long as ", " provided ", " until ",
)

private val SKILL_BONUS = Regex(
    """(?i)\byou gain a \+(\d+)(?: ([a-z-]+))? bonus on (.+?) checks?\b""",
)
private val SAVE_BONUS = Regex(
    """(?i)\byou gain a \+(\d+)(?: ([a-z-]+))? bonus on (fortitude|reflex|will) saves?\b""",
)
private val INITIATIVE_BONUS = Regex(
    """(?i)\byou gain a \+(\d+)(?: ([a-z-]+))? bonus on initiative checks?\b""",
)

// Mythic Adventures content routinely scales a bonus with the character's tier ("add your tier
// to initiative checks") instead of stating a fixed number. These mirror the fixed-number
// patterns above but resolve against [tierAmount] (full or half, floored) at call time, since
// the amount depends on the character, not the static content. Only fires when [tierAmount] is
// supplied - non-mythic content never matches since the caller passes null for it.
private val TIER_INITIATIVE = Regex(
    """(?i)\b(?:add (your|half your) tier to (?:your )?initiative checks?|""" +
        """gains? an? (?:[a-z-]+ )?bonus on initiative checks? equal to (your|half your) (?:mythic )?tier|""" +
        """initiative bonus (?:from [a-z '-]+ )?increases by (?:an amount equal to )?(your|half your) tier)\b""",
)
private val TIER_SAVE = Regex(
    """(?i)\b(?:add (your|half your) tier to (?:your )?(fortitude|reflex|will) saves?|""" +
        """gains? an? (?:[a-z-]+ )?bonus on (fortitude|reflex|will) saves? equal to (your|half your) (?:mythic )?tier)\b""",
)
private val TIER_SKILL = Regex(
    """(?i)\badd (your|half your) tier to (.+?) checks?\b""",
)
private val TIER_ATTACK = Regex(
    """(?i)\badd (your|half your) tier to (?:your )?attack rolls\b""",
)
private val TIER_DAMAGE = Regex(
    """(?i)\badd (your|half your) tier to (?:your )?damage rolls\b""",
)
private val TIER_CMB = Regex(
    """(?i)\badd (your|half your) tier to (?:your )?(?:CMB|combat maneuver checks?)\b""",
)
private val TIER_CMD = Regex(
    """(?i)\badd (your|half your) tier to (?:your )?CMD\b""",
)

// Alternate phrasing used heavily by Mythic Adventures feats: "gain a bonus equal to your tier
// on Intimidate checks" / "gain a bonus on Perception checks equal to half your tier".
private val TIER_BONUS_EQUAL_ON_SKILL = Regex(
    """(?i)\bgains? (?:an? )?(?:[a-z-]+ )?bonus equal to (your|half your) (?:mythic )?tier on (.+?) checks?\b""",
)
private val TIER_BONUS_ON_EQUAL_SKILL = Regex(
    """(?i)\bgains? (?:an? )?(?:[a-z-]+ )?bonus on (.+?) checks? equal to (your|half your) (?:mythic )?tier\b""",
)
private val TIER_BONUS_EQUAL_INITIATIVE = Regex(
    """(?i)\bgains? (?:an? )?(?:[a-z-]+ )?bonus equal to (your|half your) (?:mythic )?tier on initiative checks?\b""",
)
private val TIER_BONUS_EQUAL_SAVE = Regex(
    """(?i)\bgains? (?:an? )?(?:[a-z-]+ )?bonus equal to (your|half your) (?:mythic )?tier on (fortitude|reflex|will) saves?\b""",
)
private val TIER_BONUS_EQUAL_CMD = Regex(
    """(?i)\bgains? (?:an? )?(?:[a-z-]+ )?bonus equal to (your|half your) (?:mythic )?tier (?:to|on) (?:your )?CMD\b""",
)
private val TIER_BONUS_EQUAL_ATTACK = Regex(
    """(?i)\bgains? (?:an? )?(?:[a-z-]+ )?bonus equal to (your|half your) (?:mythic )?tier on (?:your )?attack rolls\b""",
)
private val TIER_BONUS_EQUAL_DAMAGE = Regex(
    """(?i)\bgains? (?:an? )?(?:[a-z-]+ )?bonus equal to (your|half your) (?:mythic )?tier on (?:your )?damage rolls\b""",
)

// Enduring Armor's stable Mythic Adventures formula. This is deliberately narrow: ordinary
// armor bonuses do not scale with tier, and the wording names both the armor bonus and AC.
private val TIER_ARMOR_BONUS_BASE = Regex(
    """(?i)\bgrants? you an armor bonus to AC equal to (\d+) \+ your (?:mythic )?tier\b""",
)

// Fixed flat natural-armor / resistance save phrasing (always-on; not tier-scaled).
private val NATURAL_ARMOR_BONUS = Regex(
    """(?i)\byou gain a \+(\d+) natural armor bonus to (?:your )?AC\b""",
)
private val ALL_SAVES_BONUS = Regex(
    """(?i)\byou gain a \+(\d+)(?: ([a-z-]+))? bonus on (?:all )?saving throws\b""",
)

// "Your (base) (racial) (land/fly/climb/swim/burrow) speed increases by N feet." Verified
// against a sample pull of every match in the scraped feat/trait libraries: unlike attack/
// damage/AC/CMB bonuses (too situational to compile safely, per the CONDITIONAL_MARKERS
// additions above), this phrasing is overwhelmingly an unconditional passive bonus, and the
// handful of genuinely conditional examples found in that sample ("if you already have a climb
// speed", "when you use the run action") were already caught by CONDITIONAL_MARKERS.
private val SPEED_BONUS = Regex(
    """(?i)\byour (?:base )?(?:racial )?(?:land |fly |climb |swim |burrow )?speed increases? by (\d+) feet\b""",
)

// Scoped combat (Phase D): deliberately *not* unconditional — applied only when the player
// enables the matching ModifierCondition on the sheet. Matches Improved Trip/Grapple (Mythic)
// style "half your tier on trip checks / to CMD against trip".
private val MANEUVER_NAMES =
    "trip|grapple|disarm|sunder|bull rush|overrun|reposition|steal|dirty trick"
/** "…bonus equal to half your tier on trip checks and to CMD against trip" (combined phrasing). */
private val TIER_MANEUVER_AND_CMD = Regex(
    """(?i)\b(?:gains?|you gain) (?:an? )?(?:[a-z-]+ )?bonus equal to (your|half your) (?:mythic )?tier on ($MANEUVER_NAMES) checks?(?:,)? and to CMD against \2\b""",
)
private val TIER_CMD_AGAINST_MANEUVER = Regex(
    """(?i)\b(?:add (your|half your) tier to (?:your )?CMD against ($MANEUVER_NAMES)|""" +
        """(?:gains?|you gain) (?:an? )?(?:[a-z-]+ )?bonus equal to (your|half your) (?:mythic )?tier to (?:your )?CMD against ($MANEUVER_NAMES))\b""",
)
private val TIER_MANEUVER_CHECK = Regex(
    """(?i)\b(?:add (your|half your) tier to (?:your )?($MANEUVER_NAMES) checks?|""" +
        """(?:gains?|you gain) (?:an? )?(?:[a-z-]+ )?bonus equal to (your|half your) (?:mythic )?tier on ($MANEUVER_NAMES) checks?|""" +
        """(?:gains?|you gain) (?:an? )?(?:[a-z-]+ )?bonus on ($MANEUVER_NAMES) checks? equal to (your|half your) (?:mythic )?tier)\b""",
)

private fun tierValue(halfOrFull: String, tierAmount: Int): Int =
    if (halfOrFull.contains("half", ignoreCase = true)) tierAmount / 2 else tierAmount

private fun maneuverCondition(name: String): ModifierCondition? = when (name.lowercase().trim()) {
    "trip" -> ModifierCondition.AGAINST_TRIP
    "grapple" -> ModifierCondition.AGAINST_GRAPPLE
    "disarm" -> ModifierCondition.AGAINST_DISARM
    "sunder" -> ModifierCondition.AGAINST_SUNDER
    "bull rush" -> ModifierCondition.AGAINST_BULL_RUSH
    "overrun" -> ModifierCondition.AGAINST_OVERRUN
    "reposition" -> ModifierCondition.AGAINST_REPOSITION
    "steal" -> ModifierCondition.AGAINST_STEAL
    "dirty trick" -> ModifierCondition.AGAINST_DIRTY_TRICK
    else -> null
}

fun compilePassiveMechanics(
    description: String,
    skills: Collection<SkillDef>,
    tierAmount: Int? = null,
): CompiledPassiveMechanics {
    val modifiers = mutableListOf<StatModifier>()
    val classSkills = mutableSetOf<SkillId>()
    val sentences = description
        .replace('\n', ' ')
        .split(Regex("(?<=[.!?])\\s+"))

    for (sentence in sentences) {
        val normalized = " ${sentence.lowercase().replace('–', '-').replace('—', '-')} "
        val isConditional = CONDITIONAL_MARKERS.any { it in normalized }

        if (!isConditional && (
                " becomes a class skill" in normalized ||
                    " become class skills" in normalized ||
                    " is always a class skill" in normalized ||
                    " are always class skills" in normalized
                )
        ) {
            skills.filter { skill -> containsSkillName(sentence, skill) }
                .forEach { skill -> classSkills += skill.id }
        }

        // Scoped combat patterns intentionally run even when the sentence is "conditional"
        // (contains "against" / "when"); they land as ModifierCondition-gated bonuses rather
        // than permanent sheet numbers.
        if (tierAmount != null) {
            var matchedCombined = false
            TIER_MANEUVER_AND_CMD.find(sentence)?.let { match ->
                val word = match.groupValues[1]
                val condition = maneuverCondition(match.groupValues[2]) ?: return@let
                val amount = tierValue(word, tierAmount)
                modifiers += StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, amount, condition = condition)
                modifiers += StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, amount, condition = condition)
                matchedCombined = true
            }
            if (!matchedCombined) {
                TIER_CMD_AGAINST_MANEUVER.findAll(sentence).forEach { match ->
                    val word = listOf(1, 3).map { match.groupValues[it] }.firstOrNull { it.isNotEmpty() }
                        ?: if (sentence.contains("half your", ignoreCase = true)) "half your" else "your"
                    val maneuver = listOf(2, 4).map { match.groupValues[it] }.firstOrNull { it.isNotEmpty() }
                        ?: return@forEach
                    val condition = maneuverCondition(maneuver) ?: return@forEach
                    modifiers += StatModifier(
                        StatTarget.COMBAT_MANEUVER_DEFENSE,
                        tierValue(word, tierAmount),
                        condition = condition,
                    )
                }
                TIER_MANEUVER_CHECK.findAll(sentence).forEach { match ->
                    val word = listOf(1, 3, 6).map { match.groupValues[it] }.firstOrNull { it.isNotEmpty() }
                        ?: if (sentence.contains("half your", ignoreCase = true)) "half your" else "your"
                    val maneuver = listOf(2, 4, 5).map { match.groupValues[it] }.firstOrNull { it.isNotEmpty() }
                        ?: return@forEach
                    val condition = maneuverCondition(maneuver) ?: return@forEach
                    modifiers += StatModifier(
                        StatTarget.COMBAT_MANEUVER_BONUS,
                        tierValue(word, tierAmount),
                        condition = condition,
                    )
                }
            }
        }

        if (isConditional) continue

        INITIATIVE_BONUS.find(sentence)?.let { match ->
            modifiers += StatModifier(
                StatTarget.INITIATIVE,
                match.groupValues[1].toInt(),
                bonusType = parseBonusType(match.groupValues[2]),
            )
        }

        SAVE_BONUS.find(sentence)?.let { match ->
            val target = when (match.groupValues[3].lowercase()) {
                "fortitude" -> StatTarget.SAVE_FORTITUDE
                "reflex" -> StatTarget.SAVE_REFLEX
                else -> StatTarget.SAVE_WILL
            }
            modifiers += StatModifier(target, match.groupValues[1].toInt(), bonusType = parseBonusType(match.groupValues[2]))
        }

        SKILL_BONUS.find(sentence)?.let { match ->
            val targetText = match.groupValues[3]
            val amount = match.groupValues[1].toInt()
            val bonusType = parseBonusType(match.groupValues[2])
            val trailingText = sentence.substring(match.range.last + 1).trimStart(' ', ',', ';')
            // A conditional phrase can occur inside the captured target even when sentence-level
            // punctuation kept it from one of the simple markers above.
            val targetNormalized = " ${targetText.lowercase()} "
            if (CONDITIONAL_MARKERS.none { it in targetNormalized } &&
                !trailingText.lowercase().startsWith("to ") &&
                !trailingText.lowercase().startsWith("made ")
            ) {
                skills.filter { skill -> containsSkillName(targetText, skill) }
                    .forEach { skill -> modifiers += StatModifier(StatTarget.SKILL, amount, skill.id, bonusType) }
            }
        }

        NATURAL_ARMOR_BONUS.find(sentence)?.let { match ->
            modifiers += StatModifier(
                StatTarget.ARMOR_CLASS,
                match.groupValues[1].toInt(),
                bonusType = BonusType.NATURAL_ARMOR,
            )
            modifiers += StatModifier(
                StatTarget.FLAT_FOOTED_ARMOR_CLASS,
                match.groupValues[1].toInt(),
                bonusType = BonusType.NATURAL_ARMOR,
            )
        }

        ALL_SAVES_BONUS.find(sentence)?.let { match ->
            val amount = match.groupValues[1].toInt()
            val bonusType = parseBonusType(match.groupValues[2])
            modifiers += StatModifier(StatTarget.SAVE_FORTITUDE, amount, bonusType = bonusType)
            modifiers += StatModifier(StatTarget.SAVE_REFLEX, amount, bonusType = bonusType)
            modifiers += StatModifier(StatTarget.SAVE_WILL, amount, bonusType = bonusType)
        }

        SPEED_BONUS.find(sentence)?.let { match ->
            modifiers += StatModifier(StatTarget.SPEED, match.groupValues[1].toInt())
        }

        if (tierAmount != null) {
            TIER_ARMOR_BONUS_BASE.find(sentence)?.let { match ->
                val amount = match.groupValues[1].toInt() + tierAmount
                modifiers += StatModifier(
                    StatTarget.ARMOR_CLASS,
                    amount,
                    bonusType = BonusType.ARMOR,
                )
                modifiers += StatModifier(
                    StatTarget.FLAT_FOOTED_ARMOR_CLASS,
                    amount,
                    bonusType = BonusType.ARMOR,
                )
            }
            TIER_INITIATIVE.find(sentence)?.let { match ->
                val word = listOf(1, 2, 3).firstNotNullOf { match.groupValues[it].ifEmpty { null } }
                modifiers += StatModifier(StatTarget.INITIATIVE, tierValue(word, tierAmount))
            }
            TIER_BONUS_EQUAL_INITIATIVE.find(sentence)?.let { match ->
                modifiers += StatModifier(StatTarget.INITIATIVE, tierValue(match.groupValues[1], tierAmount))
            }

            TIER_SAVE.find(sentence)?.let { match ->
                val word = match.groupValues[1].ifEmpty { match.groupValues[4] }
                val saveName = match.groupValues[2].ifEmpty { match.groupValues[3] }
                val target = when (saveName.lowercase()) {
                    "fortitude" -> StatTarget.SAVE_FORTITUDE
                    "reflex" -> StatTarget.SAVE_REFLEX
                    else -> StatTarget.SAVE_WILL
                }
                modifiers += StatModifier(target, tierValue(word, tierAmount))
            }
            TIER_BONUS_EQUAL_SAVE.find(sentence)?.let { match ->
                val target = when (match.groupValues[2].lowercase()) {
                    "fortitude" -> StatTarget.SAVE_FORTITUDE
                    "reflex" -> StatTarget.SAVE_REFLEX
                    else -> StatTarget.SAVE_WILL
                }
                modifiers += StatModifier(target, tierValue(match.groupValues[1], tierAmount))
            }

            TIER_ATTACK.find(sentence)?.let { match ->
                modifiers += StatModifier(StatTarget.ATTACK, tierValue(match.groupValues[1], tierAmount))
            }
            TIER_BONUS_EQUAL_ATTACK.find(sentence)?.let { match ->
                modifiers += StatModifier(StatTarget.ATTACK, tierValue(match.groupValues[1], tierAmount))
            }

            TIER_DAMAGE.find(sentence)?.let { match ->
                modifiers += StatModifier(StatTarget.DAMAGE, tierValue(match.groupValues[1], tierAmount))
            }
            TIER_BONUS_EQUAL_DAMAGE.find(sentence)?.let { match ->
                modifiers += StatModifier(StatTarget.DAMAGE, tierValue(match.groupValues[1], tierAmount))
            }

            TIER_CMB.find(sentence)?.let { match ->
                modifiers += StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, tierValue(match.groupValues[1], tierAmount))
            }

            TIER_CMD.find(sentence)?.let { match ->
                modifiers += StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, tierValue(match.groupValues[1], tierAmount))
            }
            TIER_BONUS_EQUAL_CMD.find(sentence)?.let { match ->
                modifiers += StatModifier(
                    StatTarget.COMBAT_MANEUVER_DEFENSE,
                    tierValue(match.groupValues[1], tierAmount),
                )
            }

            fun compileTierSkillBonus(word: String, targetText: String, matchEnd: Int) {
                val trailingText = sentence.substring(matchEnd + 1).trimStart(' ', ',', ';')
                val targetNormalized = " ${targetText.lowercase()} "
                if (CONDITIONAL_MARKERS.none { it in targetNormalized } &&
                    !trailingText.lowercase().startsWith("to ") &&
                    !trailingText.lowercase().startsWith("made ")
                ) {
                    skills.filter { skill -> containsSkillName(targetText, skill) }
                        .forEach { skill ->
                            modifiers += StatModifier(StatTarget.SKILL, tierValue(word, tierAmount), skill.id)
                        }
                }
            }

            TIER_SKILL.find(sentence)?.let { match ->
                compileTierSkillBonus(match.groupValues[1], match.groupValues[2], match.range.last)
            }
            TIER_BONUS_EQUAL_ON_SKILL.find(sentence)?.let { match ->
                compileTierSkillBonus(match.groupValues[1], match.groupValues[2], match.range.last)
            }
            TIER_BONUS_ON_EQUAL_SKILL.find(sentence)?.let { match ->
                compileTierSkillBonus(match.groupValues[2], match.groupValues[1], match.range.last)
            }
        }
    }

    return CompiledPassiveMechanics(
        modifiers = modifiers.distinctBy { listOf(it.target, it.amount, it.skillId, it.bonusType) },
        grantedClassSkillIds = classSkills,
    )
}

private fun containsSkillName(text: String, skill: SkillDef): Boolean {
    val escaped = Regex.escape(skill.name)
    return Regex("(?i)(?<![a-z])$escaped(?![a-z])").containsMatchIn(text)
}

private fun parseBonusType(raw: String): BonusType = when (raw.lowercase()) {
    "armor" -> BonusType.ARMOR
    "shield" -> BonusType.SHIELD
    "natural" -> BonusType.NATURAL_ARMOR
    "deflection" -> BonusType.DEFLECTION
    "dodge" -> BonusType.DODGE
    "enhancement" -> BonusType.ENHANCEMENT
    "resistance" -> BonusType.RESISTANCE
    "competence" -> BonusType.COMPETENCE
    "insight" -> BonusType.INSIGHT
    "luck" -> BonusType.LUCK
    "morale" -> BonusType.MORALE
    "profane" -> BonusType.PROFANE
    "racial" -> BonusType.RACIAL
    "sacred" -> BonusType.SACRED
    "size" -> BonusType.SIZE
    "trait" -> BonusType.TRAIT
    "circumstance" -> BonusType.CIRCUMSTANCE
    else -> BonusType.UNTYPED
}

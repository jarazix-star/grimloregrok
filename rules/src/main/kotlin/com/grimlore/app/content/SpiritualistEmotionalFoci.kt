package com.grimlore.app.content

import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.FeatId
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.StatModifier

/**
 * Phantom emotional foci (Paizo) for the Spiritualist.
 * Source: https://www.d20pfsrd.com/.../spiritualist/emotional-foci/
 */
object SpiritualistEmotionalFoci {
    const val FOCUS_POOL = "spiritualist_emotional_focus"
    const val FOCUS_SELECTION = "spiritualist_emotional_focus_choice"
    const val SECOND_FOCUS_SELECTION = "spiritualist_potent_phantom_second_focus"
    const val SECOND_FOCUS_POOL = "spiritualist_second_emotional_focus"

    data class PowerSpec(
        val key: String,
        val name: String,
        val level: Int,
        val description: String,
        val fixedDailyUses: Int? = null,
        val modifiers: List<StatModifier> = emptyList(),
    )

    data class FocusSpec(
        val key: String,
        val name: String,
        val summary: String,
        val skillIds: List<String>,
        val skillFocusSkillIds: List<String>,
        val goodSaves: Set<SavingThrow>,
        val strengthFocus: Boolean = false,
        val grantsIronWill: Boolean = false,
        val bonusFeatIds: Set<FeatId> = emptySet(),
        val powers: List<PowerSpec>,
    )

    fun powerFeatureId(focusKey: String, powerKey: String) = "spiritualist_focus_${focusKey}_${powerKey}"

    fun focusKeyFromOptionId(optionId: String): String? {
        val prefixes = listOf("spiritualist_focus_", "spiritualist_second_focus_")
        for (p in prefixes) {
            if (optionId.startsWith(p)) return optionId.removePrefix(p)
        }
        return null
    }

    fun powerIdsFor(focusKey: String, spiritualistLevel: Int): List<String> =
        specs.firstOrNull { it.key == focusKey }?.powers
            ?.filter { it.level <= spiritualistLevel }
            ?.map { powerFeatureId(focusKey, it.key) }
            .orEmpty()

    // Source-audited 2026-08-05 against OA p. 80-84 and PCGen's Paizo datasets. OA contains seven
    // foci: Anger, Dedication, Despair, Fear, Hatred, Jealousy, and Zeal. Occult Origins adds
    // Remorse (p. 19). Greed, Lust, Pride, and Whimsy had no Paizo source or PCGen definition and
    // were removed. Skills/Good Saves/bonus-feat fields below are verified against source for all
    // retained entries. Despair, Fear, Hatred, Jealousy, Remorse, and Zeal power identities were
    // independently checked against the named source datasets; Anger and Dedication remain the
    // next detailed prose/mechanics review slice.
    val specs: List<FocusSpec> = listOf(
        FocusSpec(
            key = "anger",
            name = "Anger",
            summary = "Seething rage from past life trauma. Strength-focused combat phantom.",
            skillIds = listOf("intimidate", "survival"),
            skillFocusSkillIds = listOf("intimidate", "survival"),
            goodSaves = setOf(SavingThrow.FORTITUDE, SavingThrow.WILL),
            strengthFocus = true,
            grantsIronWill = false,
            bonusFeatIds = setOf("power_attack"),
            powers = listOf(
            PowerSpec("powerful_strike", "Powerful Strike", 1, "Slam damage as one size larger; Power Attack as bonus feat."),
            PowerSpec("aura_of_fury", "Aura of Fury", 7, "Swift: 20-ft aura +2 melee attacks, -2 AC."),
            PowerSpec("ferocious_mien", "Ferocious Mien", 12, "1/day enlarge + rage for 1 rd/level; frightful presence at 18th.", fixedDailyUses = 1),
            PowerSpec("furious_wail", "Furious Wail", 17, "1/day wail of the banshee (HD as CL).", fixedDailyUses = 1)
            ),
        ),
        FocusSpec(
            key = "dedication",
            name = "Dedication",
            summary = "Unwavering devotion; protector phantom.",
            skillIds = listOf("diplomacy", "sense_motive"),
            skillFocusSkillIds = listOf("diplomacy", "sense_motive"),
            goodSaves = setOf(SavingThrow.REFLEX, SavingThrow.WILL),
            strengthFocus = false,
            grantsIronWill = true,
            bonusFeatIds = setOf("iron_will"),
            powers = listOf(
            PowerSpec("dutiful_strike", "Dutiful Strike", 1, "+2 attack and size-larger damage vs creature that attacked master."),
            PowerSpec("defending_aura", "Defending Aura", 7, "Swift: 10-ft aura +2 deflection AC, +2 CMD and saves for allies."),
            PowerSpec("devoted_servant", "Devoted Servant", 12, "Auto-manifest to protect unaware master."),
            PowerSpec("steadfast_devotion", "Steadfast Devotion", 17, "Immune mind-affecting, possession, banishment/dismissal.")
            ),
        ),
        FocusSpec(
            key = "despair",
            name = "Despair",
            summary = "Crushing hopelessness turns misery into a weapon.",
            skillIds = listOf("intimidate", "stealth"),
            skillFocusSkillIds = listOf("intimidate", "stealth"),
            goodSaves = setOf(SavingThrow.FORTITUDE, SavingThrow.WILL),
            strengthFocus = false,
            grantsIronWill = false,
            powers = listOf(
            PowerSpec("miserable_strike", "Miserable Strike", 1, "Slam forces Will (10 + 1/2 phantom HD + Cha) or -2 attack and damage for 1 round."),
            PowerSpec("aura_of_despair", "Aura of Despair", 7, "Swift 10-ft aura: enemies take -2 on all saves; free action to deactivate."),
            PowerSpec("despairing_shout", "Despairing Shout", 12, "3/day crushing despair shout; caster level equals phantom HD and DC is 10 + 1/2 HD + Cha.", fixedDailyUses = 3),
            PowerSpec("inescapable_despair", "Inescapable Despair", 17, "Creatures hit by the phantom's slam receive no save against Miserable Strike.")
            ),
        ),
        FocusSpec(
            // Power names/effects corrected 2026-08-05 (2nd correction pass, direct OA p. 82
            // re-verification): "Aura of Fear"/"Frightful Moan"/"Terrifying Strike" did not match
            // the real abilities at all (wrong names AND wrong mechanics) - same fabricated-power
            // pattern already found and fixed for Hatred, Zeal, and Jealousy in this file. Skills/
            // saves/bonus feat were already correct.
            key = "fear",
            name = "Fear",
            summary = "Terror-filled spirit that channels overwhelming fear into a weapon.",
            skillIds = listOf("intimidate", "stealth"),
            skillFocusSkillIds = listOf("intimidate", "stealth"),
            goodSaves = setOf(SavingThrow.REFLEX, SavingThrow.WILL),
            strengthFocus = false,
            grantsIronWill = false,
            bonusFeatIds = setOf("stealthy"),
            powers = listOf(
            PowerSpec("horrifying_strike", "Horrifying Strike", 1, "Slam hit forces Will save (10+1/2 HD+Cha) or shaken 1d4 rounds; multiple hits don't cause frightened."),
            PowerSpec("increase_fear", "Increase Fear", 7, "Swift: 20-ft aura; a shaken enemy that fails a Will save becomes frightened, frightened becomes panicked, panicked cowers."),
            PowerSpec("frightful_attack", "Frightful Attack", 12, "Slam hit can frighten instead of shaken (phantom's choice when attacking)."),
            PowerSpec("shelter_allies", "Shelter Allies", 17, "Allies within the Increase Fear aura (and the master, while the phantom isn't banished) are immune to fear.")
            ),
        ),
        FocusSpec(
            key = "hatred",
            name = "Hatred",
            summary = "Focused loathing that lets the phantom fixate on a single hated foe.",
            // OA p. 82: "Acrobatics and Perception", "Fortitude and Reflex" - both were wrong in
            // the previous catalog (had Intimidate/Survival and Fortitude/Will).
            skillIds = listOf("acrobatics", "perception"),
            skillFocusSkillIds = listOf("acrobatics", "perception"),
            goodSaves = setOf(SavingThrow.FORTITUDE, SavingThrow.REFLEX),
            strengthFocus = false,
            grantsIronWill = false,
            bonusFeatIds = setOf("weapon_finesse"),
            powers = listOf(
            PowerSpec("hated_target", "Hated Target", 1, "Move action to designate a hated target: +2 attack, +1/2 HD (min 1) damage vs it, -2 attack vs everyone else. Swift action and no penalty at 7th level."),
            PowerSpec("hateful_aura", "Hateful Aura", 7, "Swift: 10-ft aura; enemies that damage the phantom or master take damage equal to the phantom's Cha bonus (mind-affecting pain)."),
            PowerSpec("sneak_attack", "Sneak Attack", 12, "Sneak attack +3d6 vs the hated target only (+5d6 at 18th)."),
            PowerSpec("shared_hatred", "Shared Hatred", 17, "Allies gain +2 attack/+4 damage vs the hated target; phantom can use Hated Target while incorporeal against corporeal hated targets.")
            ),
        ),
        FocusSpec(
            // Power names/effects corrected 2026-08-05 (2nd correction pass, direct OA p. 83-84
            // re-verification): "Jealous Strike"/"Aura of Jealousy"/"Resentful Armament"/
            // "Green-Eyed Gaze" did not match the real abilities at all - same fabricated-power
            // pattern as Hatred/Zeal/Fear. Also missing the Deceitful bonus feat (grantsIronWill
            // only covers Iron Will specifically; Jealousy's real feat isn't representable by the
            // current [FocusSpec] fields, noted in the summary instead).
            key = "jealousy",
            name = "Jealousy",
            summary = "Envious, covetous spirit that demands to be the center of attention. Bonus feat: Deceitful.",
            skillIds = listOf("appraise", "bluff"),
            skillFocusSkillIds = listOf("appraise", "bluff"),
            goodSaves = setOf(SavingThrow.REFLEX, SavingThrow.WILL),
            strengthFocus = false,
            grantsIronWill = false,
            bonusFeatIds = setOf("deceitful"),
            powers = listOf(
            PowerSpec("jealous_combatant", "Jealous Combatant", 1, "Melee hit: for 1 round, that creature takes -2 on attack rolls against anyone but the phantom (doesn't stack)."),
            PowerSpec("resentful_aura", "Resentful Aura", 7, "Swift: 20-ft aura; enemies who attack/cast a spell not including the phantom must save (Will, 10+1/2 HD+Cha) or be staggered until their next turn."),
            PowerSpec("retribution", "Retribution", 12, "When a creature attacks the master, the phantom's next hit on that creature deals +2d8 precision damage."),
            PowerSpec("mine_to_take", "Mine to Take", 17, "1/day immediate action: swap places with the master just before it would take a save/attack roll, redirecting the effect to the phantom.", fixedDailyUses = 1)
            ),
        ),
        FocusSpec(
            key = "remorse",
            name = "Remorse",
            summary = "Heavy guilt forces foes to experience regret and self-loathing.",
            skillIds = listOf("perception", "sense_motive"),
            skillFocusSkillIds = listOf("perception", "sense_motive"),
            goodSaves = setOf(SavingThrow.FORTITUDE, SavingThrow.WILL),
            strengthFocus = false,
            grantsIronWill = false,
            bonusFeatIds = setOf("general_antagonize"),
            powers = listOf(
            PowerSpec("long_suffering_strike", "Long-Suffering Strike", 1, "Slam forces Will (10 + 1/2 phantom HD + Cha) or attacks against the target gain +1 attack and damage until the phantom's next turn."),
            PowerSpec("aura_of_regret", "Aura of Regret", 7, "Swift 10-ft aura: enemies take -2 on skill, caster-level, and combat-maneuver checks and to CMD."),
            PowerSpec("keening", "Keening", 12, "1/day 30-ft cone duplicates terrible remorse; caster level equals phantom HD and DC is 10 + 1/2 HD + Cha.", fixedDailyUses = 1),
            PowerSpec("utter_misery", "Utter Misery", 17, "A creature failing against Long-Suffering Strike is also stunned until the phantom's next turn.")
            ),
        ),
        FocusSpec(
            key = "zeal",
            name = "Zeal",
            summary = "Fanatic determination that fixates on every task as if it were the last.",
            skillIds = listOf("acrobatics", "survival"),
            skillFocusSkillIds = listOf("acrobatics", "survival"),
            goodSaves = setOf(SavingThrow.FORTITUDE, SavingThrow.REFLEX),
            strengthFocus = false,
            grantsIronWill = false,
            powers = listOf(
            PowerSpec("ruthless_combatant", "Ruthless Combatant", 1, "Slam attacks threaten a critical on 19-20 (crit multiplier increases to x3 at 11th level)."),
            PowerSpec("determination_aura", "Determination Aura", 7, "Swift: 20-ft aura; allies gain +2 competence on attack rolls and saving throws."),
            PowerSpec("steadfast_servant", "Steadfast Servant", 12, "Phantom can stay manifested even while its master is unconscious or asleep."),
            PowerSpec("zeals_resolve", "Zeal's Resolve", 17, "3/day free action: reroll a missed attack or failed save (must take the new result).", fixedDailyUses = 3)
            ),
        ),
    )

    val focusOptions: List<SelectableOptionDef> = specs.map { spec ->
        SelectableOptionDef(
            id = "spiritualist_focus_${spec.key}",
            poolId = FOCUS_POOL,
            name = spec.name,
            description = buildString {
                append(spec.summary)
                append(" Skills: ")
                append(spec.skillIds.joinToString { it.replace('_', ' ') })
                append(". Good saves: ")
                append(spec.goodSaves.joinToString { it.name })
                append(". Powers at 1/7/12/17.")
            },
        )
    }

    val secondFocusOptions: List<SelectableOptionDef> = specs.map { spec ->
        SelectableOptionDef(
            id = "spiritualist_second_focus_${spec.key}",
            poolId = SECOND_FOCUS_POOL,
            name = "Second Focus: ${spec.name}",
            description = "Potent Phantom second emotional focus: ${spec.summary}",
        )
    }

    val powerFeatures: List<ClassFeatureDef> = specs.flatMap { spec ->
        spec.powers.map { power ->
            ClassFeatureDef(
                id = powerFeatureId(spec.key, power.key),
                name = "${spec.name}: ${power.name}",
                description = "Emotional focus power (spiritualist ${power.level}+). ${power.description}",
                modifiers = power.modifiers,
            )
        }
    }

    val allSelectableOptions: List<SelectableOptionDef> = focusOptions + secondFocusOptions
}

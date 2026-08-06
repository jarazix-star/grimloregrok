package com.grimlore.app.engine

import com.grimlore.app.content.WitchPatrons
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.NaturalAttackDef
import com.grimlore.app.model.NaturalAttackKind
import com.grimlore.app.model.NaturalAttackRole
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.Size
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Witch L3 partial-core package: hex DC, always-on hex modifiers, patron selection helpers,
 * class actions for common hexes, and natural attacks from Nails.
 *
 * Source: Advanced Player's Guide (witch class, hexes, 12 original patron themes).
 * Catalog: [WitchHexes] + [WitchPatrons]. Familiar bond remains in FamiliarEngine/PortfolioEngine.
 *
 * Partial-core: most hexes are combat actions with saves/once-per-target limits (actions only);
 * Cauldron/Nails/Flight stages that map cleanly to sheet numbers are numeric modifiers.
 */
object WitchEngine {
    const val HEX_SELECTION = "witch_hex_pick"
    const val PATRON_SELECTION = WitchPatrons.SELECTION
    const val FEATURE_HEX = "witch_hex"
    const val FEATURE_MAJOR = "witch_major_hex"
    const val FEATURE_GRAND = "witch_grand_hex"
    const val FEATURE_PATRON = "witch_patron_spells"
    const val FEATURE_FAMILIAR = "witch_witchs_familiar"

    fun witchLevel(character: Character): Int =
        character.levels.count { it.classId == "witch" }

    fun selectedPatronId(character: Character): String? =
        character.levels
            .flatMap { it.selections[PATRON_SELECTION].orEmpty().keys }
            .firstOrNull()

    fun selectedPatronKey(character: Character): String? =
        selectedPatronId(character)?.removePrefix("witch_patron_")?.takeIf { it.isNotEmpty() }

    fun selectedHexIds(character: Character): Set<String> =
        character.levels
            .flatMap { it.selections[HEX_SELECTION].orEmpty().keys }
            .toSet()

    /** Hex save DC: 10 + ½ witch level + Int. */
    fun hexSaveDc(witchLevel: Int, intMod: Int): Int =
        if (witchLevel < 1) 0 else 10 + witchLevel / 2 + intMod

    /** Cauldron: +4 insight on Craft (alchemy); also grants Brew Potion (feat text). */
    fun cauldronModifiers(selectedHexIds: Set<String>): List<StatModifier> {
        if ("witch_hex_cauldron" !in selectedHexIds) return emptyList()
        return listOf(
            StatModifier(
                // Subskill "alchemy" under Craft; sheet skill id for alchemy specialization.
                StatTarget.SKILL, 4, skillId = "craft",
                bonusType = BonusType.INSIGHT,
            ),
        )
    }

    /**
     * Flight hex (APG): feather fall at will from 1st; levitate 1/day at 3rd; fly minutes/day at 5th+.
     * No permanent speed bonus — exposed as actions/pools.
     */
    fun flightMinutesPerDay(witchLevel: Int): Int = if (witchLevel < 5) 0 else witchLevel

    fun disguiseHoursPerDay(witchLevel: Int): Int = if (witchLevel < 1) 0 else witchLevel

    fun tonguesMinutesPerDay(witchLevel: Int): Int = if (witchLevel < 1) 0 else witchLevel

    /**
     * Evil Eye penalty magnitude: −2 normally, −4 at 8th+.
     * Duration: 3 + Int modifier rounds (or 1 on successful save) — combat state, not sheet modifier.
     */
    fun evilEyePenalty(witchLevel: Int): Int = if (witchLevel >= 8) 4 else 2

    fun fortuneMisfortuneRounds(witchLevel: Int): Int = when {
        witchLevel >= 16 -> 3
        witchLevel >= 8 -> 2
        else -> 1
    }

    /** Ward: +2 deflection AC / +2 resistance saves, +1 each at 8th and 16th. */
    fun wardBonus(witchLevel: Int): Int = when {
        witchLevel >= 16 -> 4
        witchLevel >= 8 -> 3
        witchLevel >= 1 -> 2
        else -> 0
    }

    /** Healing hex: cure light (1st–4th) / moderate (5th+). Major: serious / critical at 15th. */
    fun healingSpellName(witchLevel: Int, major: Boolean): String = when {
        major && witchLevel >= 15 -> "cure critical wounds"
        major -> "cure serious wounds"
        witchLevel >= 5 -> "cure moderate wounds"
        else -> "cure light wounds"
    }

    fun resolveModifiers(character: Character, selectedOptionIds: Set<String>): List<StatModifier> {
        val level = witchLevel(character)
        if (level <= 0) return emptyList()
        val hexes = selectedOptionIds.filter {
            it.startsWith("witch_hex_") || it.startsWith("witch_major_") || it.startsWith("witch_grand_")
        }.toSet() + selectedHexIds(character)
        return buildList {
            addAll(cauldronModifiers(hexes))
            // Iceplant hex is UM, not in APG catalog — skip.
        }
    }

    fun nailsNaturalAttacks(witchLevel: Int, selectedHexIds: Set<String>): List<NaturalAttackDef> {
        if ("witch_hex_nails" !in selectedHexIds || witchLevel < 1) return emptyList()
        // APG Nails: two claw attacks, 1d3 Medium (scale by size table).
        val magicNote = if (witchLevel >= 5) " (magic)" else ""
        val clawDamage = mapOf(
            Size.FINE to "1", Size.DIMINUTIVE to "1", Size.TINY to "1d2", Size.SMALL to "1d2",
            Size.MEDIUM to "1d3", Size.LARGE to "1d4", Size.HUGE to "1d6", Size.GARGANTUAN to "1d8",
            Size.COLOSSAL to "2d6",
        )
        return listOf(
            NaturalAttackDef(
                id = "witch_nails_claw",
                name = "Nails (claw)$magicNote",
                kind = NaturalAttackKind.CLAW,
                count = 2,
                role = NaturalAttackRole.PRIMARY,
                damageBySize = clawDamage,
                damageTypes = setOf("slashing"),
                notes = if (witchLevel >= 5) "Counts as magic for overcoming DR." else "",
            ),
        )
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Witch hex",
    )

    fun resourcePools(character: Character, selectedHexIds: Set<String>): List<PoolDef> {
        val level = witchLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            if ("witch_hex_flight" in selectedHexIds && level >= 3) {
                // Levitate 1/day from 3rd; fly uses minutes pool from 5th.
                add(
                    PoolDef(
                        "witch_hex_levitate", "Flight (Levitate)", 1,
                        "1/day as levitate (from 3rd). Restores with daily preparation.",
                    ),
                )
            }
            if ("witch_hex_flight" in selectedHexIds && level >= 5) {
                add(
                    PoolDef(
                        "witch_hex_fly", "Flight (Fly)", flightMinutesPerDay(level),
                        "Minutes/day = witch level as fly. Restores with daily preparation.",
                    ),
                )
            }
            if ("witch_hex_disguise" in selectedHexIds) {
                add(
                    PoolDef(
                        "witch_hex_disguise", "Disguise", disguiseHoursPerDay(level),
                        "Hours/day = witch level as disguise self. Restores with daily preparation.",
                    ),
                )
            }
            if ("witch_hex_tongues" in selectedHexIds) {
                add(
                    PoolDef(
                        "witch_hex_tongues", "Tongues", tonguesMinutesPerDay(level),
                        "Minutes/day = witch level. Restores with daily preparation.",
                    ),
                )
            }
            if ("witch_major_hex_weather_control" in selectedHexIds) {
                add(
                    PoolDef(
                        "witch_major_weather_control", "Weather Control", 1,
                        "1/day as control weather for 1 minute/level. Restores with daily preparation.",
                    ),
                )
            }
            if ("witch_grand_hex_life_giver" in selectedHexIds) {
                add(
                    PoolDef(
                        "witch_grand_life_giver", "Life Giver", 1,
                        "1/day as resurrection. Restores with daily preparation.",
                    ),
                )
            }
        }
    }

    fun classActions(
        character: Character,
        selectedHexIds: Set<String>,
        intMod: Int,
        baseAttackBonus: Int = 0,
        optionName: (String) -> String = { it },
    ): List<ClassOptionActionSummary> {
        val level = witchLevel(character)
        if (level <= 0) return emptyList()
        val dc = hexSaveDc(level, intMod)
        val patron = selectedPatronKey(character)
        val hexes = selectedHexIds.ifEmpty { selectedHexIds(character) }

        return buildList {
            if (patron != null) {
                add(
                    ClassOptionActionSummary(
                        id = "witch_patron",
                        category = "Witch",
                        name = "Patron (${patron.replace('_', ' ')})",
                        action = "Passive",
                        effect = "Bonus spells at even levels stored in the familiar. " +
                            "Hex save DC $dc.",
                    ),
                )
            } else if (level >= 1) {
                add(
                    ClassOptionActionSummary(
                        id = "witch_hex_dc",
                        category = "Witch",
                        name = "Hexes",
                        action = "Passive",
                        effect = "Hex save DC $dc (10 + ½ level + Int). Select a patron for bonus spells.",
                    ),
                )
            }

            fun hexAction(
                id: String,
                action: String,
                resource: String? = null,
                attack: Int? = null,
                damage: String? = null,
                saveDc: Int? = null,
                effect: String,
            ) {
                if (id !in hexes) return
                add(
                    ClassOptionActionSummary(
                        id = id,
                        category = when {
                            id.startsWith("witch_grand_") -> "Witch Grand Hex"
                            id.startsWith("witch_major_") -> "Witch Major Hex"
                            else -> "Witch Hex"
                        },
                        name = optionName(id),
                        action = action,
                        resourceId = resource,
                        resourceCost = if (resource != null) 1 else 0,
                        attackBonus = attack,
                        damage = damage,
                        saveDc = saveDc,
                        effect = effect,
                    ),
                )
            }

            hexAction(
                "witch_hex_cackle", "Move",
                effect = "Extend duration of nearby agony, charm, evil eye, fortune, and misfortune by 1 round.",
            )
            hexAction(
                "witch_hex_evil_eye", "Standard",
                saveDc = dc,
                effect = "−${evilEyePenalty(level)} on AC, attacks, saves, ability checks, or skill checks " +
                    "for ${3 + intMod} rounds (1 round on successful Will). Once per target until 24h pass after recovery.",
            )
            hexAction(
                "witch_hex_misfortune", "Standard",
                saveDc = dc,
                effect = "Target rolls twice and takes worse on attacks, ability/skill checks, and saves " +
                    "for ${fortuneMisfortuneRounds(level)} rounds (Will negates). Once per target per day.",
            )
            hexAction(
                "witch_hex_fortune", "Standard",
                effect = "Ally rolls twice and takes better on one attack, ability/skill check, or save " +
                    "each round for ${fortuneMisfortuneRounds(level)} rounds. Once per creature per day.",
            )
            hexAction(
                "witch_hex_slumber", "Standard",
                saveDc = dc,
                effect = "Sleep as the spell with no HD limit (Will negates). Once per creature per day.",
            )
            hexAction(
                "witch_hex_healing", "Standard",
                effect = "Touch heals as ${healingSpellName(level, major = false)}. Once per creature per day.",
            )
            hexAction(
                "witch_hex_charm", "Standard",
                saveDc = dc,
                effect = "Improve attitude by ${if (level >= 8) 2 else 1} step(s) for Int-mod rounds (min 1). " +
                    "Once per creature per day.",
            )
            hexAction(
                "witch_hex_ward", "Standard",
                effect = "+${wardBonus(level)} deflection to AC and +${wardBonus(level)} resistance on saves " +
                    "until hit or fails a save. One creature at a time.",
            )
            hexAction(
                "witch_hex_blight", "Standard",
                saveDc = dc,
                effect = "Curse a plant creature or 1/2-mile plot of land (Fort negates for creatures).",
            )
            hexAction(
                "witch_hex_flight", "Varies",
                resource = if (level >= 5) "witch_hex_fly" else if (level >= 3) "witch_hex_levitate" else null,
                effect = buildString {
                    append("Feather fall at will. ")
                    if (level >= 3) append("Levitate 1/day. ")
                    if (level >= 5) append("Fly ${flightMinutesPerDay(level)} minutes/day.")
                },
            )
            hexAction(
                "witch_hex_disguise", "Standard",
                resource = "witch_hex_disguise",
                effect = "Disguise self for up to ${disguiseHoursPerDay(level)} hours/day.",
            )
            hexAction(
                "witch_hex_tongues", "Standard",
                resource = "witch_hex_tongues",
                effect = "Understand any spoken language for ${tonguesMinutesPerDay(level)} minutes/day. " +
                    if (level >= 5) "You can also speak any language." else "Speaking any language unlocks at 5th level.",
            )
            hexAction(
                "witch_hex_cauldron", "Passive",
                effect = "+4 insight Craft (alchemy); Brew Potion as bonus feat.",
            )
            hexAction(
                "witch_hex_nails", "Passive / attack",
                attack = baseAttackBonus,
                damage = "1d3" + if (level >= 5) " magic" else "",
                effect = "Two claw natural attacks (1d3 Medium). Count as magic from 5th.",
            )
            hexAction(
                "witch_hex_prehensile_hair", "Standard",
                attack = baseAttackBonus + intMod, // Int in place of Str for attack/damage approximation
                damage = "1d3+Int (reach)",
                effect = "Hair as primary natural attack with 10-ft reach; use Int instead of Str.",
            )
            hexAction(
                "witch_hex_coven", "Passive",
                effect = "Count as a hag for a coven; aid another to boost another member's CL by +1.",
            )
            hexAction(
                "witch_major_hex_agony", "Standard",
                saveDc = dc,
                effect = "Nauseate then sicken for rounds (Fort). Once per creature per day.",
            )
            hexAction(
                "witch_major_hex_major_healing", "Standard",
                effect = "Touch heals as ${healingSpellName(level, major = true)}. Once per creature per day.",
            )
            hexAction(
                "witch_major_hex_ice_tomb", "Standard",
                saveDc = dc,
                effect = "Entomb target in ice (Fort partial). Once per creature per day.",
            )
            hexAction(
                "witch_major_hex_retribution", "Standard",
                saveDc = dc,
                effect = "Attacker takes half damage dealt for 1 round/level (Will negates).",
            )
            hexAction(
                "witch_grand_hex_death_curse", "Standard",
                saveDc = dc,
                effect = "Escalating curse that can kill (Fort). Once per creature per day.",
            )
            hexAction(
                "witch_grand_hex_eternal_slumber", "Standard",
                saveDc = dc,
                effect = "Permanent sleep (Will). Special conditions to end. Once per creature per day.",
            )
            hexAction(
                "witch_grand_hex_life_giver", "Standard",
                resource = "witch_grand_life_giver",
                effect = "Resurrection 1/day.",
            )
            hexAction(
                "witch_grand_hex_forced_reincarnation", "Standard",
                saveDc = dc,
                effect = "Kill and reincarnate target (Fort). Once per creature per day.",
            )
            hexAction(
                "witch_grand_hex_natural_disaster", "Standard",
                saveDc = dc,
                effect = "Catastrophic weather and earthquake effects in a large area.",
            )
        }
    }
}

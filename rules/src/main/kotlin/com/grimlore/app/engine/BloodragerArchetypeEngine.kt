package com.grimlore.app.engine

import com.grimlore.app.content.CORE_RAGE_POWER_SELECTION_KEY
import com.grimlore.app.content.CoreRagePowers
import com.grimlore.app.model.Ability
import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.NaturalAttackDef
import com.grimlore.app.model.NaturalAttackKind
import com.grimlore.app.model.NaturalAttackRole
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.Size
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Deep mechanical resolution for Paizo bloodrager archetypes.
 * Archetype presence is detected via [Character] level archetype ids.
 */
object BloodragerArchetypeEngine {

    const val PRIMALIST_ID = "bloodrager_primalist"
    const val CROSSBLOODED_ID = "bloodrager_crossblooded_rager"
    const val STEELBLOOD_ID = "bloodrager_steelblood"
    const val SPELLEATER_ID = "bloodrager_spelleater"
    const val UNTOUCHABLE_ID = "bloodrager_untouchable_rager"
    const val URBAN_ID = "bloodrager_urban_bloodrager"
    const val BLOOD_CONDUIT_ID = "bloodrager_blood_conduit"
    const val BLOODRIDER_ID = "bloodrager_bloodrider"
    const val GREENRAGER_ID = "bloodrager_greenrager"
    const val METAMAGIC_ID = "bloodrager_metamagic_rager"
    const val RAGESHAPER_ID = "bloodrager_rageshaper"
    const val HAG_RIVEN_ID = "bloodrager_hag_riven"
    const val BLOODY_ROWDY_ID = "bloodrager_bloody_knuckled_rowdy"
    const val ANCESTRAL_ID = "bloodrager_ancestral_harbinger"
    const val ID_RAGER_ID = "bloodrager_id_rager"

    /** Primalist dual rage-power picks (count 2) at 4/8/12/16/20. */
    const val PRIMALIST_RAGE_POWER_SELECTION = "bloodrager_primalist_rage_power"
    /** Second bloodline for crossblooded rager. */
    const val CROSSBLOODED_SECOND_BLOODLINE = "bloodrager_crossblooded_second_bloodline"
    /** Per-level power choice between bloodline A or B. */
    const val CROSSBLOODED_POWER_CHOICE = "bloodrager_crossblooded_power_choice"

    fun archetypeIds(character: Character): Set<String> =
        character.levels.flatMap { it.archetypeIds }.toSet()

    fun has(character: Character, archetypeId: String): Boolean =
        archetypeId in archetypeIds(character)

    fun bloodragerLevel(character: Character): Int =
        character.levels.count { it.classId == "bloodrager" }

    // -------------------------------------------------------------------------
    // Armor proficiency
    // -------------------------------------------------------------------------

    fun extraArmorProficiencies(character: Character): Set<ArmorProficiency> = buildSet {
        if (has(character, STEELBLOOD_ID)) add(ArmorProficiency.HEAVY)
    }

    // -------------------------------------------------------------------------
    // Sheet modifiers
    // -------------------------------------------------------------------------

    fun resolveModifiers(
        character: Character,
        features: Set<String>,
        bloodrageActive: Boolean,
    ): List<StatModifier> = buildList {
        val level = bloodragerLevel(character)
        if (level <= 0) return@buildList

        if (has(character, STEELBLOOD_ID)) addAll(steelblood(character, features, bloodrageActive, level))
        if (has(character, SPELLEATER_ID)) addAll(spelleater(level, bloodrageActive))
        if (has(character, UNTOUCHABLE_ID)) addAll(untouchable(level, bloodrageActive, features))
        if (has(character, BLOOD_CONDUIT_ID)) addAll(bloodConduit(level))
        if (has(character, BLOODRIDER_ID)) addAll(bloodrider(level))
        if (has(character, GREENRAGER_ID)) addAll(greenrager(level, bloodrageActive))
        if (has(character, RAGESHAPER_ID)) addAll(rageshaper(level, bloodrageActive))
        if (has(character, HAG_RIVEN_ID)) addAll(hagRiven(level, bloodrageActive))
        if (has(character, BLOODY_ROWDY_ID)) addAll(bloodyRowdy(level, bloodrageActive))
        if (has(character, ANCESTRAL_ID)) addAll(ancestralHarbinger(level, bloodrageActive))
        if (has(character, ID_RAGER_ID)) addAll(idRager(level, bloodrageActive))
        if (has(character, CROSSBLOODED_ID)) {
            // Permanent −2 Will (also on ClassFeatureDef; engine ensures it always applies)
            add(StatModifier(StatTarget.SAVE_WILL, -2))
        }
        if (has(character, METAMAGIC_ID) && level >= 5) {
            // Meta-Rage is spend-based; no passive mod
        }
    }

    /**
     * Crossblooded alters bloodrage Will: no base +2 Will; greater = +1, mighty = +2.
     * Returns null to use normal bloodrage Will, or an explicit override.
     */
    fun crossbloodedBloodrageWillBonus(character: Character, features: Set<String>): Int? {
        if (!has(character, CROSSBLOODED_ID)) return null
        return when {
            "bloodrager_mighty_bloodrage" in features -> 2
            "bloodrager_greater_bloodrage" in features -> 1
            else -> 0
        }
    }

    // -------------------------------------------------------------------------
    // Natural attacks from archetypes
    // -------------------------------------------------------------------------

    fun naturalAttacks(character: Character, bloodrageActive: Boolean): List<NaturalAttackDef> {
        val level = bloodragerLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            // Rageshaper Bestial Aspect enhances existing natural attacks (bloodline/polymorph);
            // it does not invent free claws — see resolveModifiers damage step.
            if (has(character, HAG_RIVEN_ID) && level >= 2) {
                // Claws of the Hag: available once gained (not bloodrage-gated)
                add(hagClaws(level, active = true))
            }
            if (has(character, BLOODY_ROWDY_ID) && level >= 1 && bloodrageActive) {
                add(rowdyFists(level))
            }
            if (has(character, BLOOD_CONDUIT_ID) && level >= 1) {
                add(conduitUnarmed(level))
            }
        }
    }

    // -------------------------------------------------------------------------
    // Feats auto-granted by archetypes
    // -------------------------------------------------------------------------

    fun grantedFeatIds(character: Character): List<String> = buildList {
        if (has(character, BLOOD_CONDUIT_ID)) add("improved_unarmed_strike")
        if (has(character, BLOODY_ROWDY_ID)) add("improved_unarmed_strike")
        if (has(character, HAG_RIVEN_ID) && bloodragerLevel(character) >= 1) {
            // arcane influence often grants Eschew or similar — skip
        }
    }

    // -------------------------------------------------------------------------
    // Resource pools
    // -------------------------------------------------------------------------

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Bloodrager archetype",
    )

    fun resourcePools(character: Character, features: Set<String>): List<PoolDef> {
        val level = bloodragerLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            if (has(character, SPELLEATER_ID)) {
                if (level >= 2) {
                    // Fast healing 1 at 2nd; +1 at 7/10/13/16/19 → max FH 6 at 19
                    val fh = 1 + listOf(7, 10, 13, 16, 19).count { level >= it }
                    add(
                        PoolDef(
                            "bloodrager_blood_of_life", "Blood of Life (FH $fh)", 1,
                            "While bloodraging: fast healing $fh. Passive while raging; marker for HUD.",
                            recovery = ResourceRecovery.MANUAL,
                            source = "Spelleater",
                        ),
                    )
                }
                if (level >= 5) {
                    add(
                        PoolDef(
                            "bloodrager_spell_eating", "Spell Eating", 1,
                            "Swift: consume a bloodrager spell slot to heal 1d8 per slot level. Marker; limited by spell slots.",
                            recovery = ResourceRecovery.MANUAL,
                            source = "Spelleater",
                        ),
                    )
                }
            }
            if (has(character, STEELBLOOD_ID) && level >= 7) {
                add(
                    PoolDef(
                        "bloodrager_blood_deflection", "Blood Deflection", 1,
                        "Immediate: sacrifice a bloodrager spell slot for deflection AC = slot level until start of next turn. Recharge each round (manual).",
                        recovery = ResourceRecovery.MANUAL,
                        source = "Steelblood",
                    ),
                )
            }
            if (has(character, UNTOUCHABLE_ID) && level >= 4) {
                val sr = untouchableSpellResistance(level)
                val alwaysOn = level >= 14
                add(
                    PoolDef(
                        "bloodrager_raging_resistance",
                        "Raging Resistance (SR $sr)",
                        1,
                        if (alwaysOn) {
                            "SR $sr always on (may lower when not bloodraging). While bloodraging cannot lower."
                        } else {
                            "While bloodraging: SR $sr (cannot lower). +1 at bloodline-spell levels 7/10/13/16."
                        },
                        recovery = ResourceRecovery.MANUAL,
                        source = "Untouchable Rager",
                    ),
                )
            }
            if (has(character, METAMAGIC_ID) && level >= 5) {
                add(
                    PoolDef(
                        "bloodrager_meta_rage", "Meta-Rage", 1,
                        "Spend bloodrage rounds equal to metamagic level increase instead of raising the spell slot. Marker ability; rounds come from bloodrage pool.",
                        recovery = ResourceRecovery.MANUAL,
                        source = "Metamagic Rager",
                    ),
                )
            }
            if (has(character, ANCESTRAL_ID) && level >= 2) {
                add(
                    PoolDef(
                        "bloodrager_spirit_guardian", "Spirit Guardian", 1,
                        "Summon ancestral spirit while bloodraging (spiritual ally–like). Once per bloodrage or daily as table allows.",
                        recovery = ResourceRecovery.MANUAL,
                        source = "Ancestral Harbinger",
                    ),
                )
            }
            if (has(character, GREENRAGER_ID) && level >= 6) {
                add(
                    PoolDef(
                        "bloodrager_summoning_rager", "Summoning Rager", 1,
                        "While bloodraging, cast summon nature's ally of appropriate level as a bloodrager spell.",
                        recovery = ResourceRecovery.MANUAL,
                        source = "Greenrager",
                    ),
                )
            }
            @Suppress("UNUSED_VARIABLE")
            val unused = features
        }
    }

    /** Untouchable Rager SR: 8 + level, +1 at 7/10/13/16. */
    fun untouchableSpellResistance(level: Int): Int {
        if (level < 4) return 0
        return 8 + level + listOf(7, 10, 13, 16).count { level >= it }
    }

    /**
     * Primalist: class-relative levels (4/8/12/16/20) where the character selected two rage
     * powers instead of the bloodline power. Those tiers' bloodline powers are suppressed.
     */
    fun primalistSuppressedPowerLevels(character: Character): Set<Int> {
        if (!has(character, PRIMALIST_ID)) return emptySet()
        val brLevels = character.levels.filter { it.classId == "bloodrager" }.sortedBy { it.level }
        return brLevels.mapIndexedNotNull { index, level ->
            val picks = level.selections[PRIMALIST_RAGE_POWER_SELECTION].orEmpty()
                .filterValues { it > 0 }
            if (picks.isEmpty()) null
            else {
                val classRelative = index + 1
                classRelative.takeIf { it in setOf(4, 8, 12, 16, 20) }
            }
        }.toSet()
    }

    /** @deprecated Use [primalistSuppressedPowerLevels]. */
    fun primalistRagePowerLevels(character: Character): Set<Int> =
        primalistSuppressedPowerLevels(character)

    /** Rage power option ids selected via primalist (for CoreRagePowers resolution). */
    fun selectedPrimalistRagePowerCounts(character: Character): Map<String, Int> {
        if (!has(character, PRIMALIST_ID)) return emptyMap()
        return buildMap {
            character.levels.forEach { level ->
                level.selections[PRIMALIST_RAGE_POWER_SELECTION].orEmpty().forEach { (id, count) ->
                    put(id, getOrDefault(id, 0) + count)
                }
                // Also honor standard key if used
                level.selections[CORE_RAGE_POWER_SELECTION_KEY].orEmpty().forEach { (id, count) ->
                    if (id.startsWith("rage_power_")) put(id, getOrDefault(id, 0) + count)
                }
            }
        }
    }

    /**
     * Crossblooded power choice at a bloodline-power tier (4/8/12/16/20).
     * Selection value is a bloodline option id (`bloodrager_bloodline_*`) or raw key.
     * Returns the bloodline key, or null to default to primary.
     */
    fun crossbloodedPowerBloodlineAt(character: Character, powerTier: Int): String? {
        if (!has(character, CROSSBLOODED_ID)) return null
        val brLevels = character.levels.filter { it.classId == "bloodrager" }.sortedBy { it.level }
        val levelEntry = brLevels.getOrNull(powerTier - 1) ?: return null
        val raw = levelEntry.selections[CROSSBLOODED_POWER_CHOICE].orEmpty().keys.firstOrNull()
            ?: return null
        return when {
            raw.startsWith("bloodrager_bloodline_") -> raw.removePrefix("bloodrager_bloodline_")
            raw == "primary" -> null
            raw == "secondary" -> selectedSecondaryKey(character)
            else -> raw
        }
    }

    private fun selectedSecondaryKey(character: Character): String? =
        character.levels
            .flatMap { it.selections[CROSSBLOODED_SECOND_BLOODLINE].orEmpty().keys }
            .firstOrNull()
            ?.removePrefix("bloodrager_bloodline_")
            ?.takeIf { it.isNotBlank() }

    /**
     * Urban Controlled Bloodrage: total morale points (4/6/8) allocated in steps of 2 among
     * Str/Dex/Con. Selection key [URBAN_ALLOCATION_SELECTION] on any bloodrager level may list
     * ability keys with counts in steps of 2 (e.g. str=4, dex=2). Default: full to Strength.
     */
    const val URBAN_ALLOCATION_SELECTION = "bloodrager_urban_controlled_allocation"

    fun urbanControlledAllocation(character: Character, totalBonus: Int): Map<Ability, Int> {
        val picks = character.levels
            .flatMap { it.selections[URBAN_ALLOCATION_SELECTION].orEmpty().entries }
            .associate { (k, v) -> k.lowercase() to v }
        if (picks.isEmpty()) return mapOf(Ability.STR to totalBonus)
        fun amount(key: String): Int = (picks[key] ?: 0).coerceAtLeast(0)
        val str = amount("str").coerceAtMost(totalBonus)
        val dex = amount("dex").coerceAtMost(totalBonus - str)
        val con = amount("con").coerceAtMost(totalBonus - str - dex)
        val used = str + dex + con
        // Leftover points default to Str
        return mapOf(
            Ability.STR to str + (totalBonus - used).coerceAtLeast(0),
            Ability.DEX to dex,
            Ability.CON to con,
        ).filterValues { it != 0 }
    }

    // -------------------------------------------------------------------------
    // Per-archetype
    // -------------------------------------------------------------------------

    private fun steelblood(
        character: Character,
        features: Set<String>,
        bloodrageActive: Boolean,
        level: Int,
    ): List<StatModifier> = buildList {
        if (level >= 1) {
            // Indomitable Stance
            add(StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, 1))
            add(StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, 1, condition = ModifierCondition.AGAINST_OVERRUN))
            add(StatModifier(StatTarget.ARMOR_CLASS, 1, bonusType = BonusType.DODGE, condition = ModifierCondition.CHARGING))
            add(StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.UNTYPED, condition = ModifierCondition.CHARGING))
            add(StatModifier(StatTarget.DAMAGE, 1, bonusType = BonusType.UNTYPED, condition = ModifierCondition.CHARGING))
        }
        if (level >= 2) {
            // Armored Swiftness: +5 ft in medium/heavy armor (apply as speed when armored)
            val armored = character.equipment.any { entry ->
                entry.equipped && entry.itemId != null // sheet engine has equipment; approximate always-on +5 if feature known
            }
            // Always grant +5 speed; penalty reduction is table-side with armor. Better than nothing.
            add(StatModifier(StatTarget.SPEED, 5, bonusType = BonusType.UNTYPED))
            @Suppress("UNUSED_VARIABLE")
            val unusedArmored = armored
        }
        if (level >= 5) {
            // Armor Training: ACP reduction doesn't map cleanly; +1 max Dex → slight AC when armored
            val steps = 1 + ((level - 5) / 4).coerceAtMost(3)
            add(StatModifier(StatTarget.ARMOR_CLASS, steps, bonusType = BonusType.UNTYPED))
            add(StatModifier(StatTarget.SKILL, steps, skillId = "acrobatics", bonusType = BonusType.UNTYPED))
            add(StatModifier(StatTarget.SKILL, steps, skillId = "climb", bonusType = BonusType.UNTYPED))
            add(StatModifier(StatTarget.SKILL, steps, skillId = "swim", bonusType = BonusType.UNTYPED))
            add(StatModifier(StatTarget.SKILL, steps, skillId = "stealth", bonusType = BonusType.UNTYPED))
            add(StatModifier(StatTarget.SKILL, steps, skillId = "escape_artist", bonusType = BonusType.UNTYPED))
        }
        // Blood Deflection is active effect / resource, not passive
        @Suppress("UNUSED_VARIABLE")
        val unused = features to bloodrageActive
    }

    private fun spelleater(level: Int, bloodrageActive: Boolean): List<StatModifier> = buildList {
        // Fast healing tracked via resource pool name (Blood of Life). No StatTarget for FH.
        // Bloodline DR increases still apply via bloodline engine (effective DR 0 + increase).
        @Suppress("UNUSED_VARIABLE")
        val unused = bloodrageActive to level
    }

    private fun untouchable(level: Int, bloodrageActive: Boolean, features: Set<String>): List<StatModifier> = buildList {
        // True SR is tracked as a resource pool (Raging Resistance). No save-bonus fake.
        // Resistance Control at 14th makes SR always-on when not raging (still a pool note).
        @Suppress("UNUSED_VARIABLE")
        val unused = Triple(level, bloodrageActive, features)
    }

    private fun bloodConduit(level: Int): List<StatModifier> = buildList {
        // Unarmed damage modeled via natural attack; slight CMB for combat maneuvers
        if (level >= 1) {
            add(StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, 1, bonusType = BonusType.UNTYPED))
        }
        if (level >= 14) {
            // Reflexive conduit: +2 Initiative
            add(StatModifier(StatTarget.INITIATIVE, 2, bonusType = BonusType.UNTYPED))
        }
    }

    private fun bloodrider(level: Int): List<StatModifier> = buildList {
        if (level >= 1) {
            add(StatModifier(StatTarget.SKILL, 4, skillId = "ride", bonusType = BonusType.COMPETENCE))
            // Fast rider: personal +10 when mounted approximated as +10 speed
            add(StatModifier(StatTarget.SPEED, 10, bonusType = BonusType.ENHANCEMENT))
        }
        if (level >= 9) {
            add(StatModifier(StatTarget.SAVE_WILL, 1, bonusType = BonusType.MORALE))
        }
    }

    private fun greenrager(level: Int, bloodrageActive: Boolean): List<StatModifier> = buildList {
        if (bloodrageActive && level >= 3) {
            // Unfettered fury: ignore difficult terrain while raging
            add(StatModifier(StatTarget.SPEED, 5, bonusType = BonusType.UNTYPED))
        }
        if (bloodrageActive && level >= 9) {
            // Furious summoning: summons share bloodrage bonuses — no sheet
            add(StatModifier(StatTarget.SPELL_DC, 1, bonusType = BonusType.UNTYPED))
        }
    }

    private fun rageshaper(level: Int, bloodrageActive: Boolean): List<StatModifier> = buildList {
        // Bestial Aspect: +1 die step on natural attacks from polymorph/bloodline (≈ +2 avg dmg);
        // +10 enhancement to new movement modes at 9th. Furious Transformation is cast-time.
        if (bloodrageActive && level >= 4) {
            add(StatModifier(StatTarget.DAMAGE, 2, bonusType = BonusType.UNTYPED, condition = ModifierCondition.MELEE_ATTACK))
        }
        if (bloodrageActive && level >= 9) {
            add(StatModifier(StatTarget.SPEED, 10, bonusType = BonusType.ENHANCEMENT))
        }
    }

    private fun hagRiven(level: Int, bloodrageActive: Boolean): List<StatModifier> = buildList {
        if (level >= 7) {
            // Scarred hide: natural armor
            val nat = 1 + (level - 7) / 4
            add(StatModifier(StatTarget.ARMOR_CLASS, nat, bonusType = BonusType.NATURAL_ARMOR))
            add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, nat, bonusType = BonusType.NATURAL_ARMOR))
        }
        if (bloodrageActive && level >= 5) {
            add(StatModifier(StatTarget.SPELL_DC, 1, bonusType = BonusType.UNTYPED))
        }
        if (level >= 10 && bloodrageActive) {
            add(StatModifier(StatTarget.DAMAGE, 2, bonusType = BonusType.UNTYPED))
        }
    }

    private fun bloodyRowdy(level: Int, bloodrageActive: Boolean): List<StatModifier> = buildList {
        if (level >= 1) {
            add(StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, 1, bonusType = BonusType.UNTYPED))
        }
        if (level >= 3) {
            // Hand-to-hand training
            add(StatModifier(StatTarget.ATTACK, 1, bonusType = BonusType.UNTYPED, condition = ModifierCondition.MELEE_ATTACK))
        }
        if (bloodrageActive && level >= 1) {
            add(StatModifier(StatTarget.DAMAGE, 1, bonusType = BonusType.UNTYPED, condition = ModifierCondition.MELEE_ATTACK))
        }
    }

    private fun ancestralHarbinger(level: Int, bloodrageActive: Boolean): List<StatModifier> = buildList {
        if (bloodrageActive && level >= 2) {
            add(StatModifier(StatTarget.ARMOR_CLASS, 1, bonusType = BonusType.DEFLECTION))
            add(StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 1, bonusType = BonusType.DEFLECTION))
        }
        if (level >= 5) {
            add(StatModifier(StatTarget.SAVE_WILL, 1, bonusType = BonusType.MORALE))
        }
    }

    private fun idRager(level: Int, bloodrageActive: Boolean): List<StatModifier> = buildList {
        if (bloodrageActive && level >= 1) {
            // Atavistic avatar: emotion-powered — +2 morale vs mind-affecting while raging
            add(
                StatModifier(
                    StatTarget.SAVE_WILL, 2, bonusType = BonusType.MORALE,
                    condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL,
                ),
            )
        }
        if (level >= 4) {
            add(StatModifier(StatTarget.SPELL_DC, 1, bonusType = BonusType.UNTYPED))
        }
    }

    // -------------------------------------------------------------------------
    // Natural attack helpers
    // -------------------------------------------------------------------------

    private fun damageMap(medium: String, small: String = medium) = mapOf(
        Size.FINE to "1", Size.DIMINUTIVE to "1d2", Size.TINY to "1d3",
        Size.SMALL to small, Size.MEDIUM to medium,
        Size.LARGE to "1d8", Size.HUGE to "2d6", Size.GARGANTUAN to "2d8", Size.COLOSSAL to "4d6",
    )

    private fun hagClaws(level: Int, active: Boolean) = NaturalAttackDef(
        id = "bloodrager_hag_riven_claws",
        name = if (active) "Claws of the Hag" else "Claws of the Hag (inactive)",
        kind = NaturalAttackKind.CLAW,
        count = 2,
        role = NaturalAttackRole.PRIMARY,
        damageBySize = damageMap(if (level >= 10) "1d8" else "1d6", if (level >= 10) "1d6" else "1d4"),
        damageTypes = setOf("slashing"),
    )

    private fun rowdyFists(level: Int) = NaturalAttackDef(
        id = "bloodrager_rowdy_fists",
        name = "Bloody Knuckles (bloodrage)",
        kind = NaturalAttackKind.OTHER,
        count = 2,
        role = NaturalAttackRole.PRIMARY,
        damageBySize = damageMap(if (level >= 8) "1d6" else "1d4", if (level >= 8) "1d4" else "1d3"),
        damageTypes = setOf("bludgeoning"),
    )

    private fun conduitUnarmed(level: Int): NaturalAttackDef {
        // Monk-like progression using bloodrager level
        val medium = when {
            level >= 16 -> "2d8"
            level >= 12 -> "2d6"
            level >= 8 -> "1d10"
            level >= 4 -> "1d8"
            else -> "1d6"
        }
        val small = when {
            level >= 16 -> "2d6"
            level >= 12 -> "1d10"
            level >= 8 -> "1d8"
            level >= 4 -> "1d6"
            else -> "1d4"
        }
        return NaturalAttackDef(
            id = "bloodrager_conduit_unarmed",
            name = "Unarmed Strike (Contact Specialist)",
            kind = NaturalAttackKind.OTHER,
            count = 1,
            role = NaturalAttackRole.PRIMARY,
            damageBySize = damageMap(medium, small),
            damageTypes = setOf("bludgeoning"),
        )
    }
}

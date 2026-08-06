package com.grimlore.app.engine

import com.grimlore.app.content.OccultistImplements
import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.ResourceSnapshot
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.TrackedResourceState

/**
 * Occultist mental focus, per-implement investment, resonant powers, and focus-power actions.
 */
object OccultistEngine {
    fun occultistLevel(character: Character) = character.levels.count { it.classId == "occultist" }

    fun selectedImplementKeys(character: Character): List<String> =
        character.levels
            .flatMap { it.selections[OccultistImplements.IMPLEMENT_SELECTION].orEmpty().keys }
            .mapNotNull { OccultistImplements.keyFromOptionId(it) }
            .distinct()

    fun selectedFocusPowerIds(character: Character): Set<String> =
        character.levels
            .flatMap { it.selections[OccultistImplements.FOCUS_POWER_SELECTION].orEmpty().keys }
            .toSet()

    fun selectedMasteredImplementKeys(character: Character): Set<String> =
        character.levels
            .flatMap { it.selections[OccultistImplements.IMPLEMENT_MASTERY_SELECTION].orEmpty().keys }
            .mapNotNullTo(mutableSetOf()) { OccultistImplements.masteryKeyFromOptionId(it) }

    fun ownedFocusPowerIds(character: Character): Set<String> =
        selectedFocusPowerIds(character) + OccultistImplements.basePowerIds(selectedImplementKeys(character))

    fun mentalFocusMaximum(level: Int, intMod: Int): Int {
        if (level <= 0) return 0
        return (level + intMod).coerceAtLeast(1)
    }

    fun totalMentalFocusMaximum(character: Character, intMod: Int): Int =
        mentalFocusMaximum(occultistLevel(character), intMod) + 4 * selectedMasteredImplementKeys(character).size

    /**
     * Evocation implement's Energy Ray focus power (OA p. 55): 1d6 + 1d6 per 2 occultist levels
     * beyond 1st, capped at 10d6 (19th+). No per-die flat bonus or ability modifier - unlike
     * Kineticist's blasts, this is a plain dice-only ranged touch attack.
     */
    fun energyRayDamageDice(level: Int): Int {
        if (level <= 0) return 0
        return (1 + (level - 1) / 2).coerceAtMost(10)
    }

    fun focusPowerDc(level: Int, intMod: Int): Int = 10 + level / 2 + intMod

    fun focusPowerResourceId(powerId: String): String? =
        OccultistImplements.implementForPowerId(powerId)?.let { "occultist_invest_$it" }

    /** Base cost shown by the live action. Optional upgrades are described in the action text. */
    fun focusPowerBaseCost(powerId: String): Int = when (powerId) {
        "occultist_power_globe_of_negation" -> 3
        "occultist_power_planar_ward", "occultist_power_energy_blast" -> 2
        else -> 1
    }

    fun intenseFocusDamageBonus(level: Int, invested: Int): Int =
        (invested.coerceAtLeast(0) / 2).coerceAtMost(1 + level.coerceAtLeast(0) / 2)

    fun energyBlastDamageDice(level: Int): Int =
        if (level < 5) 0 else (5 + (level - 5) / 2).coerceAtMost(12)

    fun physicalEnhancementBonus(level: Int, invested: Int): Int {
        if (level <= 0 || invested < 3) return 0
        return (2 * (invested / 3)).coerceAtMost(2 + 2 * (level / 6))
    }

    /** Casting Focus: duration-only caster-level bonus for rounds/level conjuration spells. */
    fun castingFocusDurationBonus(level: Int, invested: Int): Int =
        (invested.coerceAtLeast(0) / 2).coerceAtMost(level.coerceAtLeast(0))

    /** Distortion: 5% per point, with both the level cap and the explicit 50% invisibility cap. */
    fun distortionMissChance(level: Int, invested: Int): Int {
        val levelCap = (5 + 5 * (level.coerceAtLeast(0) / 2)).coerceAtMost(50)
        return (5 * invested.coerceAtLeast(0)).coerceAtMost(levelCap)
    }

    /** Necromantic Focus: additional controlled/created undead HD. */
    fun necromanticFocusAdditionalHd(level: Int, invested: Int): Int =
        (2 * invested.coerceAtLeast(0)).coerceAtMost(4 * level.coerceAtLeast(0))

    fun necromanticFocusUndeadSavePenalty(invested: Int): Int = invested.coerceAtLeast(0) / 4

    fun selectedPhysicalEnhancementAbility(character: Character): Ability? =
        character.levels.asSequence()
            .flatMap { it.selections[OccultistImplements.PHYSICAL_ENHANCEMENT_SELECTION].orEmpty().keys.asSequence() }
            .mapNotNull {
                when (it) {
                    "occultist_physical_enhancement_strength" -> Ability.STR
                    "occultist_physical_enhancement_dexterity" -> Ability.DEX
                    "occultist_physical_enhancement_constitution" -> Ability.CON
                    else -> null
                }
            }
            .firstOrNull()

    private data class FocusPowerAction(
        val action: String,
        val effect: String,
        val saveDc: Int? = null,
        val attackBonus: Int? = null,
        val damage: String? = null,
    )

    private fun focusPowerAction(
        character: Character,
        powerId: String,
        baseLevel: Int,
        intMod: Int,
        meleeTouchAttackBonus: Int,
        rangedTouchAttackBonus: Int,
    ): ClassOptionActionSummary {
        val option = OccultistImplements.focusPowers.first { it.id == powerId }
        val implement = OccultistImplements.implementForPowerId(powerId)
        val mastered = implement in selectedMasteredImplementKeys(character)
        val level = baseLevel + if (mastered) 4 else 0
        val dc = focusPowerDc(baseLevel, intMod) + if (mastered) 4 else 0
        val enhancement = (1 + level / 6).coerceAtMost(4)
        val scaledD8 = (1 + (level - 3).coerceAtLeast(0) / 4).coerceAtMost(5)
        val common = when (powerId) {
            "occultist_power_mind_barrier" -> FocusPowerAction("Swift (immediate for 2 focus)", "Prevent ${2 * level} damage until the start of your next turn or until exhausted.")
            "occultist_power_aegis" -> FocusPowerAction("Standard; touch armor or shield", "Grant +$enhancement enhancement-equivalent for 1 minute (maximum total +5); the bonus can buy one legal armor/shield ability.")
            "occultist_power_energy_shield" -> FocusPowerAction("Swift (immediate for 2 focus)", "Absorb up to ${5 * level} acid, cold, electricity, or fire damage for 1 minute or until exhausted; does not stack with protection from energy or resist energy.")
            "occultist_power_globe_of_negation" -> FocusPowerAction("Standard; stationary 10-ft.-diameter globe", "Negate up to $level incoming spell levels for $level rounds; an over-budget spell grants its targets +4 circumstance on saves.")
            "occultist_power_loci_sentry" -> FocusPowerAction("Standard; ${10 + 5 * level}-ft. radius", "Ward for $level hours or until triggered; an unexcluded intruder is dazed 1 round (Will negates) and alerts you.", dc)
            "occultist_power_planar_ward" -> FocusPowerAction("Standard", "For 1 minute, non-native planar creatures take -4 on attacks against you and you gain +4 circumstance on saves against their abilities.")
            "occultist_power_unraveling" -> FocusPowerAction("Standard; adjacent effect", "Targeted dispel magic using occultist level; +5 on the dispel check against psychic magic and automatic success against an effect targeting your held object.")
            "occultist_power_servitor" -> {
                val spellRank = (1 + (level - 1) / 3).coerceAtMost(7)
                FocusPowerAction("Standard", "Summon one creature as summon monster $spellRank for 1 minute; spend 1 more focus as a free action to extend it 1 minute. Only one servitor at a time.")
            }
            "occultist_power_conjure_implement" -> FocusPowerAction("Standard", "Conjure a masterwork implement you know for ${10 * level} minutes; it can cast the selected school's spells but cannot store or spend mental focus.")
            "occultist_power_flesh_mend" -> FocusPowerAction("Standard; touch living creature", "Heal the touched living creature; no effect on undead.", damage = "${scaledD8}d8+$level healing")
            "occultist_power_mind_steed" -> FocusPowerAction("Standard", "Conjure a Medium or Large mount for ${10 * level} minutes${if (level >= 9) "; spend 1 extra focus for fly 60 ft. (good) and a $level-minute duration" else if (level >= 5) "; its land speed is 20 ft. faster" else ""}.")
            "occultist_power_psychic_fog" -> FocusPowerAction("Standard", "Create wind-proof fog cloud for $level minutes${if (level >= 7) "; spend 1 extra focus for psychic-friendly solid fog lasting $level rounds" else ""}.")
            "occultist_power_purge_corruption" -> FocusPowerAction("Standard; touch with implement", "Neutralize one poison or remove one disease using occultist caster level $level.")
            "occultist_power_side_step" -> FocusPowerAction("Part of a move action", "Spend 5 feet of movement to teleport between visible squares within ${10 * level} feet; this movement does not provoke.")
            "occultist_power_sudden_insight" -> FocusPowerAction("Swift", "+${(level / 2).coerceAtLeast(1)} insight on one ability check, attack roll, or skill check before the end of your turn.")
            "occultist_power_danger_sight" -> FocusPowerAction("Immediate when attacked or saving", "+${level / 2} insight to AC against the triggering attack or to the triggering save; expires at end of round.")
            "occultist_power_future_gaze" -> FocusPowerAction("Standard", "Gain an augury using occultist caster level $level.")
            "occultist_power_mind_eye" -> FocusPowerAction("Standard", "Create an invisible Fine AC 18 sensor with fly 60 ft. (perfect) for $level minutes; it can travel up to 1 mile away and requires standard-action concentration to direct/view.")
            "occultist_power_object_seer" -> FocusPowerAction("Full-round; held object", "Ask one object-linked question and receive psychic impressions as commune.")
            "occultist_power_powerful_connection" -> FocusPowerAction("Part of casting a divination", "Double a possession/garment/body-part save penalty, or add such a focus to another saving-throw divination to increase its DC by 2.")
            "occultist_power_watchful_eye" -> FocusPowerAction("Standard; 30 ft.", "Create an invisible sensor watching a 5-ft. square for ${10 * level} minutes; each extra focus expands the square by 5 feet.")
            "occultist_power_cloud_mind" -> FocusPowerAction("Standard; one living foe within 30 ft.", "Dazed 1 round if its HD <= $level, otherwise staggered 1 round; Will negates, then immune 1 day.", dc)
            "occultist_power_binding_pattern" -> FocusPowerAction("Standard; one living creature within 30 ft.", "Paralyzed for ${level / 2} rounds; Will negates and a new Will save each turn ends paralysis but leaves it staggered for the remaining duration.", dc)
            "occultist_power_forced_alliance" -> FocusPowerAction("Standard", "Will negates treating you as an ally for $level rounds; costs 1 focus for your creature type, otherwise 2, and direct aid permits a new save each round.", dc)
            "occultist_power_inspired_assault" -> FocusPowerAction("Standard; touch living creature", "+$enhancement morale on attacks and saves against fear for 1 minute.")
            "occultist_power_mental_discord" -> FocusPowerAction("Standard; one living creature within 30 ft.", "For $level rounds: cannot concentrate on spells, must check concentration DC 15 + twice spell level (-4 with thought components), and takes -2 on Will saves; Will negates.", dc)
            "occultist_power_mind_slumber" -> FocusPowerAction("Standard; one living creature within 30 ft.", "Falls into a non-helpless dream sleep for up to $level rounds; Will negates and repeats each turn, damage or forced movement wakes it, then immune 24 hours.", dc)
            "occultist_power_obey" -> FocusPowerAction("Standard; one living creature within 30 ft.", "Issue a command; Will negates, with -2 on the save if it shares your creature type.", dc)
            "occultist_power_energy_ray" -> FocusPowerAction("Standard (provokes); ranged touch, 30 ft.", "Choose acid, cold, electricity, or fire.", attackBonus = rangedTouchAttackBonus)
            "occultist_power_energy_blast" -> FocusPowerAction("Standard (provokes); 100-ft. range, 20-ft. burst", "Choose acid, cold, electricity, or fire; Reflex half.", dc)
            "occultist_power_energy_ward" -> {
                val resistance = when {
                    level >= 19 -> 20
                    level >= 13 -> 15
                    else -> 10
                }
                FocusPowerAction("Standard", "Gain resistance $resistance to acid, cold, electricity, or fire for $level rounds; non-reach melee/natural attackers take 1d6 matching energy damage.")
            }
            "occultist_power_light_matrix" -> FocusPowerAction(
                "Standard",
                if (level >= 5) "Create a light orb for $level hours; as a move action direct it within 30 ft., or make one melee touch attack that ends it and blinds 1d4 rounds (Fortitude negates)." else "Create a light orb for $level hours; as a move action direct it within 30 ft.",
                saveDc = if (level >= 5) dc else null,
                attackBonus = if (level >= 5) meleeTouchAttackBonus else null,
            )
            "occultist_power_radiance" -> FocusPowerAction("Standard; touch weapon", "Weapon sheds light for $level minutes as a level ${level / 2} light effect; end it on a critical hit to illuminate the foe 1d4 rounds, denying concealment/invisibility/Stealth and granting +2 attacks against it.")
            "occultist_power_shape_mastery" -> FocusPowerAction("Part of casting an area evocation", "Spend up to ${intMod.coerceAtLeast(0)} focus to exclude the same number of squares from the spell's area.")
            "occultist_power_wall_of_power" -> FocusPowerAction("Standard; straight wall up to ${5 * level} ft. long", "Create a 10-ft.-high wall for $level rounds; choose acid, cold, electricity, or fire. It does not block passage, sight, or effect.", damage = "2d6+$level energy to each creature passing through")
            "occultist_power_minor_figment" -> FocusPowerAction("Standard", if (level >= 7) "Ghost sound or minor image for $level minutes; one conditional change." else "Ghost sound or minor image for $level rounds.")
            "occultist_power_cloak_image" -> FocusPowerAction("Standard", "Disguise self for $level minutes${if (level >= 7) "; 2 focus changes creature type, and 3 focus can target another willing creature" else if (level >= 5) "; 2 focus can change creature type" else ""}.")
            "occultist_power_color_beam" -> FocusPowerAction("Standard; ranged touch, 30 ft.", "Blinded 1 round if target HD <= $level, otherwise dazzled 1 round; Will negates, then immune 1 day.", dc, rangedTouchAttackBonus)
            "occultist_power_masquerade" -> FocusPowerAction("Standard; touch", "Copy the touched creature's appearance for ${10 * level} minutes and gain +${level + 10} circumstance on the matching Disguise check; hostile targets require melee touch but receive no save.", attackBonus = meleeTouchAttackBonus)
            "occultist_power_mirage" -> FocusPowerAction("Standard", "Alter the natural-looking appearance of up to $level 5-ft. cubes as major image; physical interaction permits Will disbelief.", dc)
            "occultist_power_shadow_beast" -> {
                val rank = (5 + (level - 9).coerceAtLeast(0) / 2).coerceAtMost(9)
                FocusPowerAction("Standard", "Shadow-conjure summon monster up to rank $rank for $level rounds; disbelievers take 50% damage and face a 50% chance from nondamaging effects.", dc)
            }
            "occultist_power_unseen" -> FocusPowerAction("Standard", "Invisibility for $level minutes; costs 2 focus for an adjacent willing creature, and 1 immediate extra focus within 30 ft. can preserve it when an attack would end it.")
            "occultist_power_mind_fear" -> FocusPowerAction("Standard; one living creature within 30 ft.", "Frightened 1d4 rounds if its HD <= yours, otherwise shaken 1d4 rounds; Will negates.", dc)
            "occultist_power_flesh_rot" -> FocusPowerAction("Standard; melee touch", "Rot a living creature; a miss wastes the focus.", attackBonus = meleeTouchAttackBonus, damage = "${scaledD8}d8+$level")
            "occultist_power_necromantic_servant" -> {
                val maximumServants = if (level >= 13) (level / 2).coerceAtLeast(1) else 1
                FocusPowerAction(
                    "Standard",
                    "Raise one human skeleton or zombie for ${10 * level} minutes with half your maximum HP, your BAB, and +${level / 2} damage${if (level >= 5) "; immediate 1 focus within ${100 + 10 * level} ft. restores it to full HP" else ""}. Maximum servants: $maximumServants.",
                )
            }
            "occultist_power_pain_wave" -> FocusPowerAction("Standard; 100-ft. range, 20-ft. burst", "Living creatures are sickened for $level rounds; Will reduces duration to 1 round.", dc)
            "occultist_power_psychic_curse" -> FocusPowerAction("Standard; one living creature within 30 ft.", "For $level days choose memory lapse, a prohibited-action mental block, or confusion for 1d4 rounds after critical-hit damage; Will negates.", dc)
            "occultist_power_soulbound_puppet" -> FocusPowerAction("Full-round", "Animate one familiar-equivalent construct for ${10 * level} minutes using occultist level as wizard level; only one puppet at a time.")
            "occultist_power_spirit_shroud" -> {
                val resistance = if (level >= 4) 1 + (level - 4) / 4 else 0
                FocusPowerAction("Standard", "Gain 1d6+$level temporary HP for $level minutes or until expended${if (resistance > 0) "; while present gain +$resistance resistance on saves against death, fear, negative levels, and negative energy" else ""}.")
            }
            "occultist_power_legacy_weapon" -> FocusPowerAction("Standard; touch weapon", "Grant +$enhancement enhancement-equivalent for 1 minute (maximum total +5); the bonus can buy one legal weapon ability.")
            "occultist_power_mind_over_gravity" -> FocusPowerAction("Standard", "Gain fly 60 ft. (perfect) for $level minutes.")
            "occultist_power_philosophers_touch" -> FocusPowerAction("Standard; touch weapon(s)", "Treat up to ${1 + level / 4} weapons as cold iron or silver for DR for $level minutes${if (level >= 11) ", or as adamantine for DR only" else ""}.")
            "occultist_power_quickness" -> FocusPowerAction("Standard; touch self or willing living creature", "Haste for $level rounds with +2 AC and Reflex instead of +1.")
            "occultist_power_size_alteration" -> FocusPowerAction("Standard; touch", "Increase or decrease size one step for $level rounds as enlarge/reduce person without a creature-type restriction; hostile targets require melee touch and Fortitude negates.", dc, meleeTouchAttackBonus)
            "occultist_power_sudden_speed" -> FocusPowerAction("Swift", "+30 ft. land speed for 1 minute; does not stack with itself.")
            "occultist_power_telekinetic_mastery" -> FocusPowerAction("Standard", "Telekinesis for $level rounds without concentration; each use of an effect is a standard action.")
            else -> error("Unimplemented Occult Adventures focus power action: $powerId")
        }
        val cost = focusPowerBaseCost(powerId)
        val intenseBonus = if (implement == "evocation") {
            intenseFocusDamageBonus(baseLevel, investedFocus(character, "evocation"))
        } else {
            0
        }
        val damage = common.damage ?: when (powerId) {
            "occultist_power_energy_ray" -> "${energyRayDamageDice(level)}d6${if (intenseBonus > 0) "+$intenseBonus" else ""} energy"
            "occultist_power_energy_blast" -> "${energyBlastDamageDice(level)}d6${if (intenseBonus > 0) "+$intenseBonus" else ""} energy"
            else -> null
        }
        return ClassOptionActionSummary(
            id = powerId,
            category = "Occultist Focus Power",
            name = option.name,
            action = common.action,
            resourceId = focusPowerResourceId(powerId),
            resourceCost = cost,
            attackBonus = common.attackBonus,
            damage = damage,
            saveDc = common.saveDc,
            effect = common.effect,
        )
    }

    fun investedFocus(character: Character, implementKey: String): Int =
        character.trackedResources["occultist_invest_$implementKey"]?.current?.coerceAtLeast(0)
            ?: if (implementKey in selectedMasteredImplementKeys(character)) 4 else 0

    fun investedFocusTotal(character: Character): Int =
        selectedImplementKeys(character).sumOf { investedFocus(character, it) }

    fun uninvestedFocus(character: Character, level: Int, intMod: Int): Int =
        character.trackedResources["occultist_mental_focus"]?.current
            ?.coerceIn(0, mentalFocusMaximum(level, intMod))
            ?: run {
                val masteryKeys = selectedMasteredImplementKeys(character)
                val generalInvestment = selectedImplementKeys(character).sumOf { key ->
                    (investedFocus(character, key) - if (key in masteryKeys) 4 else 0).coerceAtLeast(0)
                }
                (mentalFocusMaximum(level, intMod) - generalInvestment).coerceAtLeast(0)
            }

    fun focusAccountingTotal(character: Character, level: Int, intMod: Int): Int =
        uninvestedFocus(character, level, intMod) + investedFocusTotal(character)

    /** Atomically move generic mental focus into one selected implement, with one-step undo. */
    fun investMentalFocus(
        character: Character,
        implementKey: String,
        requestedPoints: Int,
        intMod: Int,
    ): Character {
        val level = occultistLevel(character)
        if (level <= 0 || requestedPoints <= 0 || implementKey !in selectedImplementKeys(character)) return character
        val maximum = mentalFocusMaximum(level, intMod)
        val investmentMaximum = maximum + if (implementKey in selectedMasteredImplementKeys(character)) 4 else 0
        val uninvestedId = "occultist_mental_focus"
        val investmentId = "occultist_invest_$implementKey"
        val uninvested = uninvestedFocus(character, level, intMod)
        val invested = investedFocus(character, implementKey).coerceAtMost(investmentMaximum)
        val transferred = requestedPoints.coerceAtMost(uninvested).coerceAtMost(investmentMaximum - invested)
        if (transferred <= 0) return character
        val investmentState = character.trackedResources[investmentId] ?: TrackedResourceState(invested)
        val uninvestedState = character.trackedResources[uninvestedId] ?: TrackedResourceState(uninvested)
        return character.copy(
            trackedResources = character.trackedResources + mapOf(
                investmentId to investmentState.copy(current = invested + transferred),
                uninvestedId to uninvestedState.copy(current = uninvested - transferred),
            ),
            resourceHistory = (
                listOf(ResourceSnapshot(investmentId, invested, uninvestedId, uninvested)) +
                    character.resourceHistory
                ).take(30),
        )
    }

    fun resolveModifiers(
        character: Character,
        features: Set<String>,
        rules: RulesDatabase? = null,
    ): List<StatModifier> = buildList {
        val level = occultistLevel(character)
        if (level <= 0) return@buildList
        // Magic Item Skill (Ex), OA p. 49: bonus on Use Magic Device checks only, = 1/2 occultist
        // level. Previously also applied the same bonus to Spellcraft, which the ability doesn't
        // touch at all - fixed during the 2026-08-05 Grok-occult-work audit.
        if ("occultist_magic_item_skill" in features && level >= 2) {
            val bonus = (level / 2).coerceAtLeast(1)
            add(StatModifier(StatTarget.SKILL, bonus, skillId = "use_magic_device", bonusType = BonusType.UNTYPED))
        }
        val keys = selectedImplementKeys(character)
        if ("abjuration" in keys) {
            val res = (investedFocus(character, "abjuration") / 2).coerceAtMost(1 + level / 4)
            if (res > 0) {
                add(StatModifier(StatTarget.SAVE_FORTITUDE, res, bonusType = BonusType.RESISTANCE))
                add(StatModifier(StatTarget.SAVE_REFLEX, res, bonusType = BonusType.RESISTANCE))
                add(StatModifier(StatTarget.SAVE_WILL, res, bonusType = BonusType.RESISTANCE))
            }
        }
        if ("divination" in keys) {
            val insight = (investedFocus(character, "divination") / 2).coerceAtMost(level)
            if (insight > 0) add(StatModifier(StatTarget.SKILL, insight, skillId = "perception", bonusType = BonusType.INSIGHT))
        }
        if ("enchantment" in keys) {
            val competence = (investedFocus(character, "enchantment") / 2).coerceAtMost(1 + level / 4)
            if (competence > 0) {
                val charismaSkills = rules?.skills?.values
                    ?.filter { it.keyAbility == Ability.CHA }
                    ?.map { it.id }
                    .orEmpty()
                charismaSkills.forEach { skillId ->
                    add(StatModifier(StatTarget.SKILL, competence, skillId = skillId, bonusType = BonusType.COMPETENCE))
                }
            }
        }
        if ("transmutation" in keys) {
            val bonus = physicalEnhancementBonus(level, investedFocus(character, "transmutation"))
            val target = when (selectedPhysicalEnhancementAbility(character)) {
                Ability.STR -> StatTarget.ABILITY_STR
                Ability.DEX -> StatTarget.ABILITY_DEX
                Ability.CON -> StatTarget.ABILITY_CON
                else -> null
            }
            if (bonus > 0 && target != null) {
                add(StatModifier(target, bonus, bonusType = BonusType.ENHANCEMENT))
            }
        }
    }

    data class PoolDef(
        val id: String,
        val name: String,
        val maximum: Int,
        val recoveryText: String,
        val restoredTo: Int = maximum,
        val recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        val source: String = "Occultist",
    )

    fun resourcePools(character: Character, intMod: Int, features: Set<String>): List<PoolDef> {
        val level = occultistLevel(character)
        if (level <= 0) return emptyList()
        return buildList {
            if ("occultist_mental_focus" in features || level >= 1) {
                add(
                    PoolDef(
                        "occultist_mental_focus",
                        "Uninvested Mental Focus",
                        mentalFocusMaximum(level, intMod),
                        "Move these points into implement trackers during daily preparation. Focus powers spend from their associated implement.",
                        recovery = ResourceRecovery.DAILY_PREPARATION,
                    ),
                )
            }
            if ("occultist_outside_contact" in features && level >= 8) {
                add(
                    PoolDef(
                        "occultist_outside_contact",
                        "Outside Contact",
                        1 + (level - 8) / 4,
                        "Daily outsider contact / binding-related uses.",
                    ),
                )
            }
            // Each tracker is both the focus currently stored in that implement and the pool from
            // which that implement's focus powers spend. Daily preparation clears old allocations.
            for (key in selectedImplementKeys(character)) {
                val mastered = key in selectedMasteredImplementKeys(character)
                add(
                    PoolDef(
                        "occultist_invest_$key",
                        "Focus invested: ${key.replaceFirstChar { it.uppercase() }}",
                        mentalFocusMaximum(level, intMod) + if (mastered) 4 else 0,
                        "Invest mental focus into this implement each day for resonant powers. " +
                            if (mastered) "Implement Mastery adds 4 points locked to this school." else "Shared total remains capped by the mental-focus pool.",
                        restoredTo = if (mastered) 4 else 0,
                        recovery = ResourceRecovery.DAILY_PREPARATION,
                    ),
                )
            }
        }
    }

    fun classActions(
        character: Character,
        features: Set<String>,
        intMod: Int,
        meleeTouchAttackBonus: Int = 0,
        rangedTouchAttackBonus: Int = 0,
    ): List<ClassOptionActionSummary> {
        val level = occultistLevel(character)
        if (level <= 0) return emptyList()
        val keys = selectedImplementKeys(character)
        val focusMax = totalMentalFocusMaximum(character, intMod)
        return buildList {
            add(
                ClassOptionActionSummary(
                    id = "occultist_mental_focus",
                    category = "Occultist",
                    name = "Invest Mental Focus",
                    action = "Daily preparation",
                    effect = "Distribute up to $focusMax total points among implements $keys; the ordinary uninvested pool is ${mentalFocusMaximum(level, intMod)}. " +
                        "Resonant powers scale with points in each school.",
                ),
            )
            ownedFocusPowerIds(character)
                .sortedBy { id -> OccultistImplements.focusPowers.firstOrNull { it.id == id }?.name }
                .forEach { powerId ->
                    add(
                        focusPowerAction(
                            character,
                            powerId,
                            level,
                            intMod,
                            meleeTouchAttackBonus,
                            rangedTouchAttackBonus,
                        ),
                    )
                }
            if (keys.isNotEmpty()) {
                val investments = keys.associateWith { investedFocus(character, it) }
                val investedTotal = investments.values.sum()
                val uninvested = uninvestedFocus(character, level, intMod)
                val accountingTotal = investedTotal + uninvested
                val warning = if (accountingTotal > focusMax) " INVALID: $accountingTotal points accounted for against a $focusMax maximum." else ""
                add(
                    ClassOptionActionSummary(
                        id = "occultist_resonant",
                        category = "Occultist",
                        name = "Resonant Powers",
                        action = "Passive (while focus invested)",
                        effect = "Uninvested $uninvested; stored $investedTotal; maximum $focusMax. " +
                            investments.entries.joinToString { "${it.key} ${it.value}" } + "." + warning +
                            " All selected resonant powers use these live investment values; permanent typed bonuses " +
                            "and conditional resonant actions are calculated separately.",
                    ),
                )
                if ("conjuration" in keys) {
                    val invested = investments.getValue("conjuration")
                    val bonus = castingFocusDurationBonus(level, invested)
                    add(
                        ClassOptionActionSummary(
                            id = "occultist_resonant_casting_focus",
                            category = "Occultist Resonant Power",
                            name = "Casting Focus",
                            action = "As an additional focus component",
                            effect = "+$bonus caster level only for the duration of conjuration spells measured in rounds/level. " +
                                "Apply after other duration adjustments such as Extend Spell; invested focus $invested.",
                        ),
                    )
                }
                if ("illusion" in keys) {
                    val invested = investments.getValue("illusion")
                    val missChance = distortionMissChance(level, invested)
                    add(
                        ClassOptionActionSummary(
                            id = "occultist_resonant_distortion",
                            category = "Occultist Resonant Power",
                            name = "Distortion",
                            action = "Standard",
                            effect = "$missChance% concealment miss chance until your next attack; invested focus $invested. " +
                                if (missChance >= 50) {
                                    "At 50%, gain all benefits of invisibility; see invisibility and true seeing ignore it."
                                } else {
                                    "See invisibility, true seeing, and similar senses ignore it."
                                },
                        ),
                    )
                }
                if ("necromancy" in keys) {
                    val invested = investments.getValue("necromancy")
                    val additionalHd = necromanticFocusAdditionalHd(level, invested)
                    val savePenalty = necromanticFocusUndeadSavePenalty(invested)
                    add(
                        ClassOptionActionSummary(
                            id = "occultist_resonant_necromantic_focus",
                            category = "Occultist Resonant Power",
                            name = "Necromantic Focus",
                            action = "Passive / additional focus component",
                            effect = "Control or create +$additionalHd HD of undead; invested focus $invested. " +
                                "Undead take -$savePenalty on saves against your spells. Creation applies after desecrate doubling.",
                        ),
                    )
                }
            }
            if (level >= 8) {
                add(
                    ClassOptionActionSummary(
                        id = "occultist_outside_contact",
                        category = "Occultist",
                        name = "Outside Contact",
                        action = "Varies",
                        resourceId = "occultist_outside_contact",
                        resourceCost = 1,
                        effect = "Contact/bind outsider options.",
                    ),
                )
            }
        }
    }
}

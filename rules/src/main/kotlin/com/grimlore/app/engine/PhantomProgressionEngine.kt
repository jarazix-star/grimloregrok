package com.grimlore.app.engine

import com.grimlore.app.content.SpiritualistEmotionalFoci
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ActorRole
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.CompanionProgressionSummary
import com.grimlore.app.model.CompanionState
import com.grimlore.app.model.MovementMode
import com.grimlore.app.model.NaturalAttackDef
import com.grimlore.app.model.NaturalAttackKind
import com.grimlore.app.model.NaturalAttackRole
import com.grimlore.app.model.PhantomManifestationForm
import com.grimlore.app.model.PhantomFeatChoice
import com.grimlore.app.model.RaceDef
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.Size
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Spiritualist phantom companion progression (OA / d20pfsrd Table: Manifested Phantom’s Base Statistics).
 *
 * HD d10, full BAB, 2 skill ranks/HD base, armor bonus as NA (ectoplasmic) or deflection (incorporeal),
 * Dex/Cha (or Str if strength-focused focus) progressive bonuses, two slam attacks.
 *
 * Sources: https://www.d20pfsrd.com/.../spiritualist/ · PCGen CLASS:Phantom + companionmods.
 */
/** Phantom can put ranks in any skill; these are treated as class skills for the sheet bonus. */
val PHANTOM_CLASS_SKILL_IDS: Set<String> = setOf(
    "bluff", "craft", "fly", "intimidate", "knowledge_planes", "perception",
    "sense_motive", "stealth",
)

fun phantomFeatSlotHitDice(hitDice: Int): List<Int> =
    if (hitDice <= 0) emptyList() else (1..hitDice step 2).toList()

object PhantomProgressionEngine {
    /** Medium phantom starting ability scores (OA). */
    val BASE_ABILITY_SCORES: AbilityScores = AbilityScores(
        mapOf(
            Ability.STR to 12,
            Ability.DEX to 14,
            Ability.CON to 13,
            Ability.INT to 7,
            Ability.WIS to 10,
            Ability.CHA to 13,
        ),
    )

    /** Spiritualist levels that grant a phantom ability score increase. */
    val ABILITY_INCREASE_LEVELS: List<Int> = listOf(5, 10, 15)

    // Index 0 unused; 1..20 match spiritualist class level.
    private val HD = listOf(0, 1, 2, 3, 3, 4, 5, 6, 6, 7, 8, 9, 9, 10, 11, 12, 12, 13, 14, 15, 15)
    private val ARMOR = listOf(0, 0, 2, 2, 2, 4, 4, 6, 6, 6, 8, 8, 10, 10, 10, 12, 12, 14, 14, 14, 16)
    private val DEX_CHA = listOf(0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 4, 4, 5, 5, 5, 6, 6, 7, 7, 7, 8)
    private val SKILLS = listOf(0, 2, 4, 6, 6, 8, 10, 12, 12, 14, 16, 18, 18, 20, 22, 24, 24, 26, 28, 30, 30)
    private val FEATS = listOf(0, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 8, 8)
    private val MEDIUM_SLAM = listOf(
        "", "1d6", "1d6", "1d6", "1d6", "1d8", "1d8", "1d8", "1d8", "1d10", "1d10",
        "1d10", "1d10", "2d6", "2d6", "2d6", "2d6", "2d8", "2d8", "2d8", "2d8",
    )
    private val SMALL_SLAM = listOf(
        "", "1d4", "1d4", "1d4", "1d4", "1d6", "1d6", "1d6", "1d6", "1d8", "1d8",
        "1d8", "1d8", "1d10", "1d10", "1d10", "1d10", "2d6", "2d6", "2d6", "2d6",
    )
    private val LARGE_SLAM = listOf(
        "", "1d8", "1d8", "1d8", "1d8", "2d6", "2d6", "2d6", "2d6", "2d8", "2d8",
        "2d8", "2d8", "3d6", "3d6", "3d6", "3d6", "3d8", "3d8", "3d8", "3d8",
    )

    private fun at(table: List<Int>, level: Int): Int = table[level.coerceIn(0, 20)]
    private fun slamAt(level: Int): String = MEDIUM_SLAM[level.coerceIn(0, 20)]

    fun hitDice(spiritualistLevel: Int): Int = at(HD, spiritualistLevel)
    fun armorBonus(spiritualistLevel: Int): Int = at(ARMOR, spiritualistLevel)
    fun dexChaBonus(spiritualistLevel: Int): Int = at(DEX_CHA, spiritualistLevel)
    fun skillRanksFromTable(spiritualistLevel: Int): Int = at(SKILLS, spiritualistLevel)
    fun featSlots(spiritualistLevel: Int): Int = at(FEATS, spiritualistLevel)
    fun slamDamage(spiritualistLevel: Int): String = slamAt(spiritualistLevel)

    fun spiritualistLevel(owner: Character): Int =
        owner.levels.count { it.classId == "spiritualist" }

    fun hasPhantomFeature(owner: Character, rules: RulesDatabase): Boolean {
        if (SpiritualistArchetypeEngine.replacesPhantom(owner)) return false
        val features = owner.levels.groupBy { it.classId }.flatMap { (classId, levels) ->
            val def = rules.classes[classId] ?: return@flatMap emptyList()
            val archetypes = levels.minByOrNull { it.level }?.archetypeIds.orEmpty()
                .mapNotNull(rules.archetypes::get)
            val removed = archetypes.flatMap { it.removesFeaturesEverywhere }.toSet()
            def.classFeaturesByLevel.filterKeys { it <= levels.size }.values.flatten()
                .filterNot { it in removed }
        }.toSet()
        return "spiritualist_phantom" in features ||
            SpiritualistEngine.selectedFocusKey(owner) != null
    }

    fun emotionalFocusKey(owner: Character): String? =
        SpiritualistEngine.selectedFocusKey(owner)

    fun focusSpec(owner: Character) = SpiritualistEngine.selectedFocus(owner)

    fun isStrengthFocused(owner: Character): Boolean =
        focusSpec(owner)?.strengthFocus == true

    fun progressionAbilityModifiers(
        owner: Character,
        phantomActor: Character,
        spiritualistLevel: Int,
    ): Map<Ability, Int> {
        val progressive = dexChaBonus(spiritualistLevel)
        val strengthFocus = isStrengthFocused(owner)
        val base = buildMap {
            if (strengthFocus) {
                put(Ability.STR, 2 + progressive)
                put(Ability.DEX, -2)
                put(Ability.CHA, progressive)
            } else {
                put(Ability.DEX, progressive)
                put(Ability.CHA, progressive)
            }
        }
        val increases = phantomActor.companionState?.phantomAbilityIncreases.orEmpty()
            .filterKeys { it in ABILITY_INCREASE_LEVELS && it <= spiritualistLevel }
            .values
            .groupingBy { it }
            .eachCount()
        return buildMap {
            putAll(base)
            increases.forEach { (ability, count) ->
                put(ability, getOrDefault(ability, 0) + count)
            }
        }
    }

    fun naturalAttacks(spiritualistLevel: Int, powerfulStrike: Boolean = false): List<NaturalAttackDef> {
        val dmg = slamDamage(spiritualistLevel)
        if (dmg.isEmpty()) return emptyList()
        val index = spiritualistLevel.coerceIn(0, 20)
        val small = SMALL_SLAM[index]
        val large = LARGE_SLAM[index]
        // Two primary slams. Focus powers (e.g. Powerful Strike) may enlarge damage via notes.
        return listOf(
            NaturalAttackDef(
                id = "phantom_slam",
                name = "Slam",
                kind = NaturalAttackKind.SLAM,
                count = 2,
                role = NaturalAttackRole.PRIMARY,
                damageBySize = mapOf(
                    Size.SMALL to if (powerfulStrike) dmg else small,
                    Size.MEDIUM to if (powerfulStrike) large else dmg,
                    Size.LARGE to if (powerfulStrike) stepUpLargeSlam(large) else large,
                ),
                damageTypes = setOf("bludgeoning"),
                notes = "Two primary slam attacks; phantoms do not gain iterative natural attacks from high BAB.",
            ),
        )
    }

    private fun stepUpLargeSlam(large: String): String = when (large) {
        "1d8" -> "2d6"
        "2d6" -> "3d6"
        "2d8" -> "3d8"
        "3d6" -> "4d6"
        "3d8" -> "4d8"
        else -> large
    }

    fun baseSavingThrows(
        spiritualistLevel: Int,
        goodSaves: Set<SavingThrow>,
    ): Map<SavingThrow, Int> {
        val hd = hitDice(spiritualistLevel)
        return SavingThrow.entries.associateWith { save ->
            val quality = if (save in goodSaves) SaveQuality.GOOD else SaveQuality.POOR
            when (quality) {
                SaveQuality.GOOD -> 2 + hd / 2
                SaveQuality.POOR -> hd / 3
            }
        }
    }

    fun specialAbilities(spiritualistLevel: Int, form: PhantomManifestationForm): List<String> = buildList {
        if (spiritualistLevel >= 1) {
            add("Darkvision 60 ft.")
            add("Link: communicate telepathically with the spiritualist on the same plane.")
            add("Share Spells: spiritualist may cast personal spells on the phantom as touch.")
        }
        if (spiritualistLevel >= 3) add("Deliver Touch Spells (30 ft.).")
        if (spiritualistLevel >= 4 && form == PhantomManifestationForm.ECTOPLASMIC) {
            add(
                if (spiritualistLevel >= 10) {
                    "Magic Attacks: natural attacks count as magic and the phantom's alignment for overcoming DR."
                } else {
                    "Magic Attacks: natural attacks count as magic for overcoming DR."
                },
            )
        }
        if (spiritualistLevel >= 6) add("Devotion: +4 morale on Will vs enchantment.")
        if (spiritualistLevel >= 9 && form == PhantomManifestationForm.INCORPOREAL) {
            add("Incorporeal Flight: fly 30 ft. (good) while incorporeal.")
        }
        if (spiritualistLevel >= 12) add("Deliver Touch Spells (50 ft.).")
        when (form) {
            PhantomManifestationForm.ECTOPLASMIC -> {
                val dr = ectoplasmicDamageReduction(spiritualistLevel)
                add("Ectoplasmic form: starting +2 natural armor plus the table increase; phase lurch (Su); DR ${dr.first}/${dr.second}.")
                add("Healing: magic or Heal skill while ectoplasmic (does not heal naturally).")
            }
            PhantomManifestationForm.INCORPOREAL -> {
                add("Incorporeal form: +2 dodge AC, Charisma deflection AC plus the table increase, and incorporeal traits.")
            }
        }
    }

    fun ectoplasmicDamageReduction(spiritualistLevel: Int): Pair<Int, String> = when {
        spiritualistLevel >= 20 -> 15 to "-"
        spiritualistLevel >= 15 -> 15 to "magic"
        spiritualistLevel >= 10 -> 10 to "magic"
        spiritualistLevel >= 5 -> 5 to "magic"
        else -> 5 to "slashing"
    }

    fun legalSizes(ownerSize: Size): Set<Size> = buildSet {
        add(ownerSize)
        Size.entries.getOrNull(ownerSize.ordinal - 1)?.let(::add)
        if (ownerSize.ordinal <= Size.SMALL.ordinal) {
            Size.entries.getOrNull(ownerSize.ordinal + 1)?.let(::add)
        }
    }

    fun asRaceDef(form: PhantomManifestationForm, spiritualistLevel: Int): RaceDef {
        val land = 30
        val fly = if (form == PhantomManifestationForm.INCORPOREAL && spiritualistLevel >= 9) 30 else 0
        return RaceDef(
            id = "companion_species:phantom",
            name = "Phantom",
            size = Size.MEDIUM,
            baseSpeed = land,
            standardTraits = emptyList(),
            naturalAttacks = emptyList(), // provided via progression
        )
    }

    /**
     * Spiritual Bond (14th): when master would be reduced below 0 HP, excess damage is dealt to
     * the phantom instead until the phantom reaches −Con or damage is exhausted.
     *
     * @return Pair of (damage to master after transfer, damage to phantom).
     */
    fun applySpiritualBondDamage(
        damageToMaster: Int,
        masterCurrentHp: Int,
        phantomCurrentHp: Int,
        phantomConScore: Int,
        spiritualBondActive: Boolean,
    ): Pair<Int, Int> {
        if (!spiritualBondActive || damageToMaster <= 0 || phantomCurrentHp <= 0) {
            return damageToMaster to 0
        }
        // Only transfer the portion that would drop the master below 0.
        val hpAfter = masterCurrentHp - damageToMaster
        if (hpAfter >= 0) return damageToMaster to 0
        val wouldGoBelow = -hpAfter // points that would push past 0
        val transferable = wouldGoBelow.coerceAtMost(damageToMaster)
        val phantomFloor = -phantomConScore
        val phantomCanTake = (phantomCurrentHp - phantomFloor).coerceAtLeast(0)
        val toPhantom = transferable.coerceAtMost(phantomCanTake)
        val toMaster = damageToMaster - toPhantom
        return toMaster to toPhantom
    }

    fun resolveCurrentHitPoints(
        phantomActor: Character,
        maxHitPoints: Int,
    ): Int {
        val tracked = phantomActor.companionState?.phantomCurrentHitPoints
        return tracked?.coerceIn(-1000, maxHitPoints) ?: maxHitPoints
    }

    fun createPhantomCompanionState(
        ownerId: String,
        form: PhantomManifestationForm = PhantomManifestationForm.ECTOPLASMIC,
    ): CompanionState = CompanionState(
        ownerActorId = ownerId,
        phantomManifestationForm = form,
    )
}

internal fun activePhantomFeatChoices(
    actor: Character,
    progression: CompanionProgressionSummary?,
    rules: RulesDatabase,
): List<PhantomFeatChoice> {
    if (progression?.role != ActorRole.PHANTOM) return emptyList()
    val legalSlots = phantomFeatSlotHitDice(progression.hitDice ?: return emptyList()).toSet()
    return actor.companionState?.phantomFeatChoices.orEmpty().filter { choice ->
        choice.hitDie in legalSlots && choice.featId?.let(rules.feats::containsKey) == true
    }
}

fun computePhantomProgression(
    phantomActor: Character,
    owner: Character,
    rules: RulesDatabase,
): CompanionProgressionSummary? {
    if (phantomActor.actorRole != ActorRole.PHANTOM) return null
    val level = PhantomProgressionEngine.spiritualistLevel(owner)
    if (level <= 0) {
        return CompanionProgressionSummary(
            role = ActorRole.PHANTOM,
            effectiveLevel = 0,
            ownershipValid = false,
            sourceContributions = emptyMap(),
        )
    }
    val ownsPhantom = PhantomProgressionEngine.hasPhantomFeature(owner, rules)
    val hitDice = PhantomProgressionEngine.hitDice(level)
    val form = phantomActor.companionState?.phantomManifestationForm
        ?: PhantomManifestationForm.ECTOPLASMIC
    val focus = PhantomProgressionEngine.focusSpec(owner)
    val goodSaves = focus?.goodSaves ?: setOf(SavingThrow.FORTITUDE, SavingThrow.WILL)
    val abilityMods = PhantomProgressionEngine.progressionAbilityModifiers(owner, phantomActor, level)
    val armor = PhantomProgressionEngine.armorBonus(level)
    val intScore = PhantomProgressionEngine.BASE_ABILITY_SCORES[Ability.INT] +
        abilityMods.getOrDefault(Ability.INT, 0)
    val baseIntModifier = Math.floorDiv(PhantomProgressionEngine.BASE_ABILITY_SCORES[Ability.INT] - 10, 2)
    val currentIntModifier = Math.floorDiv(intScore - 10, 2)
    val skillRanksAvailable = PhantomProgressionEngine.skillRanksFromTable(level) +
        hitDice * (currentIntModifier - baseIntModifier).coerceAtLeast(0)
    val naturalArmor = if (form == PhantomManifestationForm.ECTOPLASMIC) 2 + armor else 0
    val ownerSize = rules.races[owner.raceId]?.size ?: Size.MEDIUM
    val legalSizes = PhantomProgressionEngine.legalSizes(ownerSize)
    val effectiveSize = phantomActor.companionState?.phantomSize?.takeIf { it in legalSizes } ?: ownerSize
    val movement = buildMap {
        put(MovementMode.LAND, 30)
        if (form == PhantomManifestationForm.INCORPOREAL && level >= 9) {
            put(MovementMode.FLY, 30)
        }
    }
    val deliverRange = when {
        level >= 12 -> 50
        level >= 3 -> 30
        else -> null
    }
    val buildViolations = phantomBuildViolations(
        phantomActor,
        hitDice,
        skillRanksAvailable,
        legalSizes,
        rules,
    )
    val formModifiers = when (form) {
        PhantomManifestationForm.ECTOPLASMIC -> {
            val (amount, bypass) = PhantomProgressionEngine.ectoplasmicDamageReduction(level)
            listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, amount, descriptor = bypass))
        }
        PhantomManifestationForm.INCORPOREAL -> {
            val chaScore = PhantomProgressionEngine.BASE_ABILITY_SCORES[Ability.CHA] +
                abilityMods.getOrDefault(Ability.CHA, 0)
            val deflection = Math.floorDiv(chaScore - 10, 2) + armor
            listOf(
                StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.DODGE),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 2, bonusType = BonusType.DODGE),
                StatModifier(StatTarget.ARMOR_CLASS, deflection, bonusType = BonusType.DEFLECTION),
                StatModifier(StatTarget.TOUCH_ARMOR_CLASS, deflection, bonusType = BonusType.DEFLECTION),
            )
        }
    }
    return CompanionProgressionSummary(
        role = ActorRole.PHANTOM,
        effectiveLevel = level,
        hitDice = hitDice,
        baseAttackBonus = hitDice, // full BAB = HD
        baseSavingThrows = PhantomProgressionEngine.baseSavingThrows(level, goodSaves),
        naturalArmorBonus = naturalArmor,
        abilityModifiers = abilityMods,
        intelligenceScore = intScore,
        skillRanksAvailable = skillRanksAvailable,
        featSlots = PhantomProgressionEngine.featSlots(level),
        grantedFeatIds = focus?.bonusFeatIds.orEmpty(),
        abilityIncreaseLevels = PhantomProgressionEngine.ABILITY_INCREASE_LEVELS.filter { it <= level },
        naturalAttacks = PhantomProgressionEngine.naturalAttacks(
            level,
            powerfulStrike = focus?.key == "anger",
        ),
        effectiveSize = effectiveSize,
        movementSpeeds = movement,
        specialAbilities = PhantomProgressionEngine.specialAbilities(level, form) +
            listOfNotNull(focus?.let { "Emotional Focus: ${it.name}. ${it.summary}" }),
        hasDevotion = level >= 6,
        darkvisionRangeFeet = 60,
        hasLink = true,
        hasShareSpells = true,
        hasDeliverTouchSpells = level >= 3,
        sourceContributions = if (ownsPhantom) mapOf("Spiritualist Phantom" to level) else emptyMap(),
        ownershipValid = ownsPhantom,
        buildViolations = buildViolations,
        phantomManifestationForm = form,
        phantomSlamDamage = PhantomProgressionEngine.slamDamage(level),
        phantomArmorBonus = armor,
        phantomEmotionalFocusKey = focus?.key,
        hasSpiritualBond = level >= 14 && "spiritualist_spiritual_bond" in spiritualistFeatureIds(owner, rules),
        deliverTouchRangeFeet = deliverRange,
        evolutionModifiers = formModifiers,
    )
}

private fun spiritualistFeatureIds(owner: Character, rules: RulesDatabase): Set<String> {
    val levels = owner.levels.filter { it.classId == "spiritualist" }
    if (levels.isEmpty()) return emptySet()
    val def = rules.classes["spiritualist"] ?: return emptySet()
    val archetypes = levels.minBy { it.level }.archetypeIds.mapNotNull(rules.archetypes::get)
    val removed = archetypes.flatMap { it.removesFeaturesEverywhere }.toSet()
    return def.classFeaturesByLevel.filterKeys { it <= levels.size }.values.flatten()
        .filterNot { it in removed }
        .toSet() + archetypes.flatMap {
            it.addsFeaturesByLevel.filterKeys { lvl -> lvl <= levels.size }.values.flatten()
        }
}

fun phantomBuildViolations(
    actor: Character,
    hitDice: Int,
    skillRanksAvailable: Int,
    legalSizes: Set<Size>,
    rules: RulesDatabase,
): List<String> = buildList {
    val state = actor.companionState ?: return@buildList
    val allocated = state.phantomSkillRanks.values.sumOf { it.coerceAtLeast(0) }
    if (allocated > skillRanksAvailable) {
        add("Phantom skill ranks exceed available total by ${allocated - skillRanksAvailable}.")
    }
    state.phantomSkillRanks.forEach { (skillId, ranks) ->
        if (skillId !in rules.skills) add("Unknown phantom skill: $skillId.")
        if (ranks < 0 || ranks > hitDice) add("$skillId has $ranks rank(s); HD cap is $hitDice.")
    }
    state.phantomAdditionalClassSkillId?.let { skillId ->
        if (skillId !in rules.skills) add("Unknown additional phantom class skill: $skillId.")
    }
    state.phantomSize?.let { size ->
        if (size !in legalSizes) add("Phantom size $size is not legal for its spiritualist.")
    }
    val legalFeatSlots = phantomFeatSlotHitDice(hitDice).toSet()
    state.phantomFeatChoices.groupBy { it.hitDie }.forEach { (slot, choices) ->
        if (slot !in legalFeatSlots) add("Phantom feat slot at $slot HD is not currently available.")
        if (choices.size > 1) add("Phantom feat slot at $slot HD has more than one feat selected.")
        choices.forEach { choice ->
            if (choice.featId != null && choice.featId !in rules.feats) {
                add("Unknown phantom feat: ${choice.featId}.")
            }
        }
    }
    state.phantomAbilityIncreases.keys.forEach { level ->
        if (level !in PhantomProgressionEngine.ABILITY_INCREASE_LEVELS) {
            add("Phantom ability increase at spiritualist level $level is not a valid threshold (5/10/15).")
        }
    }
}

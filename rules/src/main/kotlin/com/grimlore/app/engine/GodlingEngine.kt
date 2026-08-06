package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.EnergyType
import com.grimlore.app.model.FatalFlawDef
import com.grimlore.app.model.GodlingBloodlineStrength
import com.grimlore.app.model.GodlingAncestorType
import com.grimlore.app.model.GodlingCatalog
import com.grimlore.app.model.GodlingDeityTemplate
import com.grimlore.app.model.GodlingProfile
import com.grimlore.app.model.GodlingSummary
import com.grimlore.app.model.GodlyPowerDef
import com.grimlore.app.model.FeatureId
import com.grimlore.app.model.MythicPowerDef
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import kotlinx.serialization.json.Json

/** Canonical catalog generated from the project-authored Hero Lab .user files. */
object GodlingRules {
    const val RULESET_ID = "grimlore-godling"

    private val json = Json { ignoreUnknownKeys = false }

    val catalog: GodlingCatalog by lazy {
        val source = requireNotNull(javaClass.getResourceAsStream("/godling/catalog.json")) {
            "Missing generated Godling catalog resource"
        }.bufferedReader(Charsets.UTF_8).use { it.readText() }
        json.decodeFromString<GodlingCatalog>(source)
    }

    val godlyPowersById: Map<String, GodlyPowerDef> by lazy { catalog.godlyPowers.associateBy { it.id } }
    val fatalFlawsById: Map<String, FatalFlawDef> by lazy { catalog.fatalFlaws.associateBy { it.id } }

    private val powerPrerequisite: Map<String, String> = mapOf(
        "mCdxSLAGtr" to "mCdxSLALes", "mCdxSLAMas" to "mCdxSLAGtr",
        "mCdxBrth2" to "mCdxBrth1", "mCdxBrth3" to "mCdxBrth2",
        "mCdxFEnG" to "mCdxFEnL", "mCdxFEnM" to "mCdxFEnG",
        "mCdxEGRes" to "mCdxELRes", "mCdxEMRes" to "mCdxEGRes",
        "mCdxEGSpl" to "mCdxELSpl", "mCdxEMSpl" to "mCdxEGSpl",
        "mCdxEGBdy" to "mCdxELBdy", "mCdxEMBdy" to "mCdxEGBdy",
        "mCdxEGNSt" to "mCdxELNSt", "mCdxEMNSt" to "mCdxEGNSt",
        "mCdxUGLeg" to "mCdxULegIt", "mCdxUMLeg" to "mCdxUGLeg",
        "mCdxUGAni" to "mCdxULAni", "mCdxUMAni" to "mCdxUGAni",
        "mCdxUGTmp" to "mCdxULTmp", "mCdxUMTmp" to "mCdxUGTmp",
    )

    fun isPowerLegalForAncestor(powerId: String, ancestor: GodlingAncestorType?): Boolean = when {
        powerId.startsWith("mCdxFEn") -> ancestor == GodlingAncestorType.FEY
        powerId.startsWith("mCdxE") -> ancestor == GodlingAncestorType.ELEMENTAL
        powerId in setOf("mCdxDrBody", "mCdxBrth1", "mCdxBrth2", "mCdxBrth3", "mCdxDRst3") ->
            ancestor == GodlingAncestorType.DRAGON
        powerId == "mCdxORst3" -> ancestor in setOf(
            GodlingAncestorType.EVIL_OUTSIDER,
            GodlingAncestorType.GOOD_OUTSIDER,
        )
        powerId in setOf(
            "mCdxWings", "mCdxClaws", "mCdxNatArm", "mCdxRstAcd", "mCdxRstCld",
            "mCdxRstElc", "mCdxRstFir", "mCdxRst2",
        ) -> ancestor in setOf(
            GodlingAncestorType.DRAGON,
            GodlingAncestorType.EVIL_OUTSIDER,
            GodlingAncestorType.GOOD_OUTSIDER,
        )
        else -> true
    }

    fun availableGodlyPowers(profile: GodlingProfile): List<GodlyPowerDef> =
        catalog.godlyPowers.filter { power ->
            power.id !in profile.selectedGodlyPowerIds &&
                isPowerLegalForAncestor(power.id, profile.ancestorType) &&
                powerPrerequisite[power.id]?.let { it in profile.selectedGodlyPowerIds } != false
        }.sortedBy { it.name }

    /** Godlings may choose from every path and universal pool without adopting a path. */
    fun availablePathlessMythicAbilities(
        tier: Int,
        rules: RulesDatabase,
        alreadyChosen: List<FeatureId>,
        currentChoice: FeatureId? = null,
    ): List<MythicPowerDef> {
        val counts = alreadyChosen.groupingBy { it }.eachCount()
        val repeatableMax = mapOf(
            "mythic_universal_legendary_item" to 3,
            "mythic_universal_extra_mythic_power" to 3,
            "mythic_universal_extra_mythic_feat" to 5,
        )
        return rules.mythicPowers.values.filter { power ->
            val minimumTier = power.prerequisites.filterIsInstance<Prerequisite.HasMythicTier>()
                .maxOfOrNull { it.tier } ?: 1
            if (tier < minimumTier) return@filter false
            if (power.id == currentChoice) return@filter true
            (counts[power.id] ?: 0) < (repeatableMax[power.id] ?: 1)
        }.sortedBy { it.name }
    }

    fun fatalFlawDc(level: Int, strength: GodlingBloodlineStrength, adjustment: Int = 0): Int {
        require(level >= 0)
        require(adjustment in -100..100)
        return if (strength == GodlingBloodlineStrength.PURE_MORTAL) 0
        else level + strength.fatalFlawDcModifier + adjustment
    }

    fun fatalFlawsEarned(level: Int, strength: GodlingBloodlineStrength): Int {
        require(level >= 0)
        val thresholds = when (strength) {
            GodlingBloodlineStrength.PURE_MORTAL -> emptyList()
            GodlingBloodlineStrength.ONE_EIGHTH -> listOf(10, 15, 20, 25, 35)
            GodlingBloodlineStrength.ONE_QUARTER -> listOf(5, 10, 15, 20, 25, 35)
            GodlingBloodlineStrength.DEMIGOD -> listOf(1, 5, 10, 15, 20)
            GodlingBloodlineStrength.MORTAL_GOD -> listOf(1, 1, 5, 10, 15)
        }
        return thresholds.count { level >= it }
    }

    fun godlyPowerSlots(
        level: Int,
        strength: GodlingBloodlineStrength,
        deityTemplate: GodlingDeityTemplate = GodlingDeityTemplate.NONE,
    ): Int {
        require(level >= 0)
        val thresholds = when (strength) {
            GodlingBloodlineStrength.PURE_MORTAL -> emptyList()
            GodlingBloodlineStrength.ONE_EIGHTH -> listOf(15, 20, 25, 30, 35, 40)
            GodlingBloodlineStrength.ONE_QUARTER -> listOf(10, 15, 20, 20, 25, 30)
            GodlingBloodlineStrength.DEMIGOD -> listOf(5, 10, 15, 15, 20, 20)
            GodlingBloodlineStrength.MORTAL_GOD -> listOf(1, 5, 10, 10, 15, 15)
        }
        val championBonus = if (
            deityTemplate == GodlingDeityTemplate.GODS_CHAMPION &&
            strength != GodlingBloodlineStrength.PURE_MORTAL
        ) 2 else 0
        return thresholds.count { level >= it } + championBonus
    }

    /** Campaign Rules CR-26: 2/power + 2/selected mythic ability + 1/mythic feat. */
    fun mythicPowerPoints(character: Character): Int {
        val godlyPowers = character.godlingProfile?.selectedGodlyPowerIds?.size ?: return 0
        val mythicAbilities = character.mythicTiers.count { it.pathAbilityChoice != null }
        val tierMythicFeats = character.mythicTiers.count { it.mythicFeatChoice != null }
        val levelMythicFeats = character.levels.sumOf { level ->
            level.featChoices.count { it.featId?.startsWith("mythic_") == true }
        }
        return 2 * godlyPowers + 2 * mythicAbilities + tierMythicFeats + levelMythicFeats
    }

    fun evaluate(character: Character): GodlingSummary? {
        val profile = character.godlingProfile ?: return null
        val level = character.levels.size
        val powerSlots = godlyPowerSlots(level, profile.bloodlineStrength, profile.deityTemplate)
        val flawSlots = fatalFlawsEarned(level, profile.bloodlineStrength)
        val messages = buildList {
            if (profile.bloodlineStrength != GodlingBloodlineStrength.PURE_MORTAL && profile.ancestorType == null) {
                add("Choose a divine ancestor type.")
            }
            if (
                profile.deityTemplate == GodlingDeityTemplate.GODS_CHAMPION &&
                profile.bloodlineStrength == GodlingBloodlineStrength.PURE_MORTAL
            ) add("God's Champion requires a non-Pure Mortal bloodline.")
            if (profile.selectedGodlyPowerIds.size > powerSlots) {
                add("Selected ${profile.selectedGodlyPowerIds.size} Godly Powers; $powerSlots slots are available.")
            }
            if (profile.selectedFatalFlawIds.size > flawSlots) {
                add("Selected ${profile.selectedFatalFlawIds.size} Fatal Flaws; $flawSlots are earned.")
            }
            profile.selectedGodlyPowerIds.filterNot { it == "custom" || it in godlyPowersById }
                .forEach { add("Unknown Godly Power: $it") }
            profile.selectedGodlyPowerIds.forEach { id ->
                val prerequisite = powerPrerequisite[id]
                if (prerequisite != null && prerequisite !in profile.selectedGodlyPowerIds) {
                    add("${godlyPowersById[id]?.name ?: id} requires ${godlyPowersById[prerequisite]?.name ?: prerequisite}.")
                }
                if (!isPowerLegalForAncestor(id, profile.ancestorType)) {
                    add("${godlyPowersById[id]?.name ?: id} is not available to the selected ancestor type.")
                }
            }
            profile.selectedFatalFlawIds.filterNot { it in fatalFlawsById }
                .forEach { add("Unknown Fatal Flaw: $it") }
            if (profile.selectedFatalFlawIds.distinct().size != profile.selectedFatalFlawIds.size) {
                add("Fatal Flaw selections must be unique.")
            }
        }
        val tier = computeMythicTier(character)
        val equippedFatalFlawAdjustment = if (character.equipment.any {
                it.equipped && it.magicItemId == "codex_eyebrow_piercing_confidence"
            }
        ) 5 else 0
        return GodlingSummary(
            fatalFlawDc = fatalFlawDc(
                level,
                profile.bloodlineStrength,
                profile.fatalFlawDcAdjustment + equippedFatalFlawAdjustment,
            ),
            fatalFlawsEarned = flawSlots,
            godlyPowerSlots = powerSlots,
            mythicPowerPoints = mythicPowerPoints(character),
            surgeDie = mythicSurgeDieForTier(tier),
            validationMessages = messages,
        )
    }

    /** Reliable Hero Lab automation ported from the catalog; complex powers remain tracked text. */
    fun modifiers(character: Character): List<StatModifier> {
        val profile = character.godlingProfile ?: return emptyList()
        val ids = profile.selectedGodlyPowerIds
        val modifiers = mutableListOf<StatModifier>()
        val abilityBySuffix = mapOf(
            "Str" to Ability.STR, "Dex" to Ability.DEX, "Con" to Ability.CON,
            "Int" to Ability.INT, "Wis" to Ability.WIS, "Cha" to Ability.CHA,
        )
        ids.forEach { id ->
            val stats1Ability = abilityBySuffix.entries.firstOrNull { id == "mCdxS1${it.key}" }?.value
            val stats2Ability = abilityBySuffix.entries.firstOrNull { id == "mCdxS2${it.key}" }?.value
            val majorAbility = abilityBySuffix.entries.firstOrNull {
                id == if (it.key == "Str") "mCdxS2Maj" else "mCdxMj${it.key}"
            }?.value
            (stats1Ability ?: stats2Ability ?: majorAbility)?.let { ability ->
                modifiers += StatModifier(abilityTarget(ability), 4, bonusType = BonusType.UNTYPED)
            }
            if (majorAbility != null) {
                ids.firstNotNullOfOrNull { selected ->
                    abilityBySuffix.entries.firstOrNull { selected == "mCdxS1${it.key}" }?.value
                }?.let { primary ->
                    modifiers += StatModifier(abilityTarget(primary), 2, bonusType = BonusType.UNTYPED)
                }
            }
        }
        if ("mCdxNatArm" in ids) {
            val bonus = 1 + character.levels.size / 5
            modifiers += StatModifier(StatTarget.ARMOR_CLASS, bonus, bonusType = BonusType.UNTYPED)
            modifiers += StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, bonus, bonusType = BonusType.UNTYPED)
        }
        val resistanceAmount = 5 + 5 * (character.levels.size / 5)
        mapOf(
            "mCdxRstAcd" to StatTarget.RESISTANCE_ACID,
            "mCdxRstCld" to StatTarget.RESISTANCE_COLD,
            "mCdxRstElc" to StatTarget.RESISTANCE_ELECTRICITY,
            "mCdxRstFir" to StatTarget.RESISTANCE_FIRE,
        ).forEach { (id, target) ->
            if (id in ids) modifiers += StatModifier(target, resistanceAmount, bonusType = BonusType.UNTYPED)
        }
        if ("mCdxRst2" in ids) {
            modifiers += StatModifier(
                StatTarget.DAMAGE_REDUCTION,
                character.levels.size,
                bonusType = BonusType.UNTYPED,
                descriptor = "epic",
            )
        }
        if ("mCdxELRes" in ids) {
            profile.ancestorEnergyType?.let { energy ->
                modifiers += StatModifier(resistanceTarget(energy), 20, bonusType = BonusType.UNTYPED)
            }
        }
        val template = profile.deityTemplate
        if (template != GodlingDeityTemplate.NONE) {
            Ability.entries.forEach {
                modifiers += StatModifier(abilityTarget(it), 4, bonusType = BonusType.UNTYPED)
            }
            modifiers += StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.UNTYPED)
            modifiers += StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 2, bonusType = BonusType.UNTYPED)
        }
        return modifiers
    }

    private fun abilityTarget(ability: Ability): StatTarget = when (ability) {
        Ability.STR -> StatTarget.ABILITY_STR
        Ability.DEX -> StatTarget.ABILITY_DEX
        Ability.CON -> StatTarget.ABILITY_CON
        Ability.INT -> StatTarget.ABILITY_INT
        Ability.WIS -> StatTarget.ABILITY_WIS
        Ability.CHA -> StatTarget.ABILITY_CHA
    }

    private fun resistanceTarget(energy: EnergyType): StatTarget = when (energy) {
        EnergyType.ACID -> StatTarget.RESISTANCE_ACID
        EnergyType.COLD -> StatTarget.RESISTANCE_COLD
        EnergyType.ELECTRICITY -> StatTarget.RESISTANCE_ELECTRICITY
        EnergyType.FIRE -> StatTarget.RESISTANCE_FIRE
        EnergyType.SONIC -> StatTarget.RESISTANCE_SONIC
    }
}

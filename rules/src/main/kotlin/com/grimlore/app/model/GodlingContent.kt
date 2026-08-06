package com.grimlore.app.model

import kotlinx.serialization.Serializable

@Serializable
enum class GodlingBloodlineStrength(val fatalFlawDcModifier: Int) {
    PURE_MORTAL(0),
    ONE_EIGHTH(10),
    ONE_QUARTER(15),
    DEMIGOD(20),
    MORTAL_GOD(25),
}

@Serializable
enum class GodlingAncestorType {
    ELEMENTAL,
    FEY,
    EVIL_OUTSIDER,
    GOOD_OUTSIDER,
    DRAGON,
    MINOR_GOD,
    MAJOR_GOD,
    OTHER,
}

@Serializable
enum class GodlingDeityTemplate { NONE, GODS_BLESSED, GODS_CHAMPION }

/** Per-character choices for the campaign Godling ruleset. */
@Serializable
data class GodlingProfile(
    val bloodlineStrength: GodlingBloodlineStrength,
    val ancestorType: GodlingAncestorType? = null,
    /** Energy selected for an elemental ancestor or dragon breath/resistance package. */
    val ancestorEnergyType: EnergyType? = null,
    val selectedGodlyPowerIds: List<String> = emptyList(),
    val selectedFatalFlawIds: List<String> = emptyList(),
    val fatalFlawDcAdjustment: Int = 0,
    val deityTemplate: GodlingDeityTemplate = GodlingDeityTemplate.NONE,
)

@Serializable
data class GodlyPowerDef(
    val id: String,
    val name: String,
    val summary: String = "",
    val description: String,
    val prerequisiteMessages: List<String> = emptyList(),
)

@Serializable
data class FatalFlawDef(
    val id: String,
    val number: Int,
    val name: String,
    val description: String,
)

@Serializable
data class GodlingCatalog(
    val sourceFiles: Map<String, String>,
    val godlyPowers: List<GodlyPowerDef>,
    val fatalFlaws: List<FatalFlawDef>,
)

data class GodlingSummary(
    val fatalFlawDc: Int,
    val fatalFlawsEarned: Int,
    val godlyPowerSlots: Int,
    val mythicPowerPoints: Int,
    val surgeDie: SurgeDie?,
    val validationMessages: List<String>,
)

const val GODLING_NEUTRAL_PATH_ID: MythicPathId = "godling_pathless"

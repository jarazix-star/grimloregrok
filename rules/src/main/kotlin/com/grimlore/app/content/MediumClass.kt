package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.BabProgression
import com.grimlore.app.model.CasterTradition
import com.grimlore.app.model.CasterType
import com.grimlore.app.model.ClassDef
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SelectionGrant
import com.grimlore.app.model.WeaponProficiency

/**
 * Medium (Occult Adventures) mechanical package.
 * 4-level spontaneous Cha psychic casting (starts 4th); daily spirit channel.
 */
object MediumClass {
    private val exoticWeaponOptionIds = CoreItems.all
        .filterIsInstance<ItemDef.Weapon>()
        .filter { it.proficiency == WeaponProficiency.EXOTIC }
        .mapTo(mutableSetOf()) { "$CORE_WEAPON_SELECTION_PREFIX${it.id}" }

    val classDef = ClassDef(
        id = "medium",
        name = "Medium",
        hitDie = 8,
        babProgression = BabProgression.THREE_QUARTER,
        saveProgression = mapOf(
            SavingThrow.FORTITUDE to SaveQuality.POOR,
            SavingThrow.REFLEX to SaveQuality.POOR,
            SavingThrow.WILL to SaveQuality.GOOD,
        ),
        skillPointsPerLevel = 4,
        classSkills = setOf(
            "bluff", "craft", "diplomacy", "fly", "heal", "intimidate",
            "knowledge_arcana", "knowledge_planes", "knowledge_religion", "linguistics",
            "perception", "perform", "profession", "sense_motive", "spellcraft", "use_magic_device",
        ),
        // d20pfsrd/PCGen: simple weapons; light and medium armor; no shields
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM),
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.CHA,
        casterTradition = CasterTradition.OTHER,
        spellsPerDayTable = mapOf(
            4 to mapOf(1 to 1),
            5 to mapOf(1 to 1),
            6 to mapOf(1 to 1),
            7 to mapOf(1 to 1, 2 to 1),
            8 to mapOf(1 to 1, 2 to 1),
            9 to mapOf(1 to 2, 2 to 1),
            10 to mapOf(1 to 2, 2 to 1, 3 to 1),
            11 to mapOf(1 to 2, 2 to 1, 3 to 1),
            12 to mapOf(1 to 2, 2 to 2, 3 to 1),
            13 to mapOf(1 to 3, 2 to 2, 3 to 1, 4 to 1),
            14 to mapOf(1 to 3, 2 to 2, 3 to 1, 4 to 1),
            15 to mapOf(1 to 3, 2 to 2, 3 to 2, 4 to 1),
            16 to mapOf(1 to 3, 2 to 3, 3 to 2, 4 to 1),
            17 to mapOf(1 to 4, 2 to 3, 3 to 2, 4 to 1),
            18 to mapOf(1 to 4, 2 to 3, 3 to 2, 4 to 2),
            19 to mapOf(1 to 4, 2 to 3, 3 to 3, 4 to 2),
            20 to mapOf(1 to 4, 2 to 4, 3 to 3, 4 to 2),
        ),
        classFeaturesByLevel = mapOf(
            1 to listOf("medium_knacks", "medium_spirit", "medium_spirit_bonus", "medium_spirit_power", "medium_spirit_surge", "medium_spellcasting"),
            2 to listOf("medium_shared_seance", "medium_taboo"),
            3 to listOf("medium_haunt_channeler"),
            4 to listOf("medium_spirit_bonus"),
            5 to listOf("medium_location_channel"),
            6 to listOf("medium_spirit_power"),
            7 to listOf("medium_connection_channel"),
            8 to listOf("medium_spirit_bonus"),
            9 to listOf("medium_propitiation"),
            10 to listOf("medium_spirit_surge"),
            11 to listOf("medium_spirit_power"),
            12 to listOf("medium_spirit_bonus"),
            13 to listOf("medium_ask_the_spirits"),
            14 to listOf("medium_astral_journey"),
            15 to listOf("medium_trance_of_three"),
            16 to listOf("medium_spirit_bonus"),
            17 to listOf("medium_spirit_power"),
            18 to listOf("medium_spacious_soul"),
            19 to listOf("medium_spirit_mastery"),
            20 to listOf("medium_astral_beacon", "medium_spirit_bonus", "medium_spirit_surge"),
        ),
        selectionGrantsByLevel = buildMap {
            put(1, listOf(
                SelectionGrant(
                    MediumSpirits.SPIRIT_SELECTION,
                    setOf(MediumSpirits.SPIRIT_POOL),
                    "Spirit",
                    sourceFeatureId = "medium_spirit",
                ),
                SelectionGrant(
                    MediumSpirits.CHAMPION_EXOTIC_SELECTION,
                    setOf(CORE_WEAPON_SELECTION_POOL),
                    "Champion Exotic Weapon Proficiency",
                    sourceFeatureId = "medium_spirit_power",
                    requiresSelectedOptionId = "medium_spirit_champion",
                    allowedOptionIds = exoticWeaponOptionIds,
                ),
                SelectionGrant(
                    MediumSpirits.TRICKSTER_EDGE_SELECTION,
                    setOf(SKILL_FOCUS_SELECTION_POOL),
                    "Trickster's Edge Skills",
                    count = 2,
                    sourceFeatureId = "medium_spirit_power",
                    requiresSelectedOptionId = "medium_spirit_trickster",
                    allowedOptionIds = CoreFeatSelections.skills.mapTo(mutableSetOf()) { it.id },
                ),
            ) + MediumSpiritCasting.selectionGrantsByClassLevel[1].orEmpty())
            MediumSpiritCasting.selectionGrantsByClassLevel
                .filterKeys { it != 1 }
                .forEach(::put)
        },
    )

    val features: List<ClassFeatureDef> = listOf(
        ClassFeatureDef("medium_spellcasting", "Spellcasting", "Spontaneous psychic spells (Cha), 4-level progression beginning at 4th level."),
        ClassFeatureDef("medium_knacks", "Knacks", "0-level psychic spells at will."),
        ClassFeatureDef("medium_spirit", "Spirit (Su)", "Each day channel one legend (Archmage, Champion, Guardian, Hierophant, Marshal, Trickster). Influence starts 1; taboo and powers raise influence."),
        ClassFeatureDef("medium_spirit_bonus", "Spirit Bonus (Su)", "Bonus to the selected legend's listed checks, rolls, and saves; scales at 1/4/8/12/16/20 (+1 to +6)."),
        ClassFeatureDef("medium_spirit_power", "Spirit Power", "Lesser (1st), intermediate (6th), greater (11th), and supreme (17th) powers from the channeled spirit."),
        ClassFeatureDef("medium_spirit_surge", "Spirit Surge (Su)", "After failing a d20 modified by Spirit Bonus, add 1d6 (1d8 at 10th, 1d10 at 20th) by accepting 1 influence; once per round."),
        ClassFeatureDef("medium_shared_seance", "Shared Seance (Su)", "Allies in seance gain the spirit's seance boon for 24 hours."),
        ClassFeatureDef("medium_taboo", "Taboo (Ex)", "Accept one daily taboo for two Spirit Surges without gaining influence; breaking imposes -2 for 1 hour and raises influence by 1."),
        ClassFeatureDef("medium_haunt_channeler", "Haunt Channeler (Su)", "Send spirit to inhabit haunts / share senses with haunt."),
        ClassFeatureDef("medium_location_channel", "Location Channel (Sp)", "Call spirits tied to a location."),
        ClassFeatureDef("medium_connection_channel", "Connection Channel (Su)", "Channel connection to a creature."),
        ClassFeatureDef("medium_propitiation", "Propitiation (Ex)", "1/day lower influence by 1 with 10 minutes of propitiation."),
        ClassFeatureDef("medium_ask_the_spirits", "Ask the Spirits (Sp)", "Contact other plane-like consultation."),
        ClassFeatureDef("medium_astral_journey", "Astral Journey (Sp)", "Astral projection-like journey."),
        ClassFeatureDef("medium_trance_of_three", "Trance of Three (Su)", "Channel two spirits with restrictions."),
        ClassFeatureDef("medium_spacious_soul", "Spacious Soul (Su)", "Additional spirit capacity."),
        ClassFeatureDef("medium_spirit_mastery", "Spirit Mastery (Su)", "Mastery over influence and powers."),
        ClassFeatureDef("medium_astral_beacon", "Astral Beacon (Su)", "Capstone multi-spirit beacon."),
    )

    val selectableOptions = MediumSpirits.allSelectableOptions + MediumSpiritCasting.allOptions
}

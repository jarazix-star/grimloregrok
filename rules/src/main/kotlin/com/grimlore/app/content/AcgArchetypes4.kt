package com.grimlore.app.content

import com.grimlore.app.model.ArchetypeDef

// ACG class archetypes, scraped from d20pfsrd (Paizo + 3rd party).
object AcgArchetypes4 {
    val all = listOf(
    ArchetypeDef(
        id = "warpriest_retribution_warpriest_archetype",
        classId = "warpriest",
        name = "Retribution (Warpriest Archetype)",
        description = "Some Warpriests not only stalwartly proselytize their faith but also zealously reclaim sacred lands and strongholds for followers of their deity. These holy warriors are masters of building and commanding massive siege weapons and use them to devastating effect against the enemies of their faith.",
        removesFeaturesEverywhere = setOf("warpriest_blessings"),
        addsFeaturesByLevel = mapOf(
            1 to listOf("warpriest_retribution_warpriest_archetype_weapon_and_armor_proficiencies", "warpriest_retribution_warpriest_archetype_crusade_blessing"),
            3 to listOf("warpriest_retribution_warpriest_archetype_bonus_feats"),
        ),
    ),
    ArchetypeDef(
        id = "warpriest_cuachic_warpriest_archetype",
        classId = "warpriest",
        name = "Cuachic (Warpriest Archetype)",
        description = "Some warpriests follow old, bloodthirsty deities—animalistic avatars of sun and war that demand regular sacrifice of life and blood, empowering their warriors in turn.",
        removesFeaturesEverywhere = setOf("warpriest_blessings", "warpriest_channel_energy", "warpriest_sacred_armor", "warpriest_sacred_weapon"),
        addsFeaturesByLevel = mapOf(
            1 to listOf("warpriest_cuachic_warpriest_archetype_weapon_and_armor_proficiencies", "warpriest_cuachic_warpriest_archetype_blood_drinker", "warpriest_cuachic_warpriest_archetype_defensive_instinct"),
            4 to listOf("warpriest_cuachic_warpriest_archetype_wild_shape", "warpriest_cuachic_warpriest_archetype_lifestealing_weapon"),
            7 to listOf("warpriest_cuachic_warpriest_archetype_suncaller"),
        ),
    ),
    )
}

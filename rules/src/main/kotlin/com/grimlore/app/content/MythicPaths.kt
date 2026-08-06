package com.grimlore.app.content

import com.grimlore.app.model.MythicPathDef

/** Mythic Adventures Chapter 1's six mythic paths (Table 1-3 and equivalents, p. 14-49).
 * tierFeaturesByTier holds only each path's own NAMED fixed features (real text in
 * MythicPathFeatures.kt, resolved through the shared RulesDatabase.classFeatures lookup);
 * the per-tier "path ability" pick itself is implicit (MythicTierChoice.pathAbilityChoice)
 * and the "Archmage Arcana"-style one-time signature choice is MythicTierChoice.pathArcanaChoice. */
object MythicPaths {
    val all = listOf(
        MythicPathDef(
            id = "archmage",
            name = "Archmage",
            tierFeaturesByTier = mapOf(
                10 to listOf("archmage_true_archmage"),
            ),
            bonusHitPointsPerTier = 3,
        ),
        MythicPathDef(
            id = "champion",
            name = "Champion",
            tierFeaturesByTier = mapOf(
                10 to listOf("champion_legendary_champion"),
            ),
            bonusHitPointsPerTier = 5,
        ),
        MythicPathDef(
            id = "guardian",
            name = "Guardian",
            tierFeaturesByTier = mapOf(
                10 to listOf("guardian_true_defender"),
            ),
            bonusHitPointsPerTier = 5,
        ),
        MythicPathDef(
            id = "hierophant",
            name = "Hierophant",
            tierFeaturesByTier = mapOf(
                10 to listOf("hierophant_divine_vessel"),
            ),
            bonusHitPointsPerTier = 4,
        ),
        MythicPathDef(
            id = "marshal",
            name = "Marshal",
            tierFeaturesByTier = mapOf(
                10 to listOf("marshal_visionary_commander"),
            ),
            bonusHitPointsPerTier = 4,
        ),
        MythicPathDef(
            id = "trickster",
            name = "Trickster",
            tierFeaturesByTier = mapOf(
                10 to listOf("trickster_supreme_trickster"),
            ),
            bonusHitPointsPerTier = 4,
        ),
    )
}

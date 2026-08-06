package com.grimlore.app.content

import com.grimlore.app.model.ClassDef
import com.grimlore.app.model.SelectionGrant

/**
 * Deep L3 ClassDef packages for ACG hybrids: chassis from [ACGHybridClasses] plus
 * [selectionGrantsByLevel] for every major option pool (talents, spirits, blessings, etc.).
 *
 * Wired in [defaultRulesDatabase] as `"classId" -> XxxClass.classDef` (same pattern as
 * [BloodragerClass] / occult deep packages).
 *
 * Sources: PCGen ACG ability categories + d20pfsrd hybrid class pages.
 */
private fun acg(id: String): ClassDef =
    ACGHybridClasses.all.first { it.id == id }

private fun grant(
    key: String,
    pools: Set<String>,
    label: String,
    feature: String,
    count: Int = 1,
) = SelectionGrant(key, pools, label, count = count, sourceFeatureId = feature)

private fun mergeGrants(
    base: ClassDef,
    grants: Map<Int, List<SelectionGrant>>,
): ClassDef {
    val merged = base.selectionGrantsByLevel.toMutableMap()
    for ((level, list) in grants) {
        merged[level] = merged[level].orEmpty() + list
    }
    return base.copy(selectionGrantsByLevel = merged)
}

// ── Arcanist (already has exploit grants in ACG; deep object for DEEP wiring) ─

object ArcanistClass {
    val classDef: ClassDef = acg("arcanist")
}

// ── Brawler ─────────────────────────────────────────────────────────────────

object BrawlerClass {
    val classDef: ClassDef = mergeGrants(
        acg("brawler"),
        mapOf(
            3 to listOf(
                grant(
                    BrawlerOptions.MANEUVER_SELECTION,
                    setOf(BrawlerOptions.MANEUVER_POOL),
                    "Maneuver Training",
                    "brawler_maneuver_training",
                ),
            ),
            7 to listOf(
                grant(
                    BrawlerOptions.MANEUVER_SELECTION,
                    setOf(BrawlerOptions.MANEUVER_POOL),
                    "Maneuver Training",
                    "brawler_maneuver_training",
                ),
            ),
            11 to listOf(
                grant(
                    BrawlerOptions.MANEUVER_SELECTION,
                    setOf(BrawlerOptions.MANEUVER_POOL),
                    "Maneuver Training",
                    "brawler_maneuver_training",
                ),
            ),
            15 to listOf(
                grant(
                    BrawlerOptions.MANEUVER_SELECTION,
                    setOf(BrawlerOptions.MANEUVER_POOL),
                    "Maneuver Training",
                    "brawler_maneuver_training",
                ),
            ),
            19 to listOf(
                grant(
                    BrawlerOptions.MANEUVER_SELECTION,
                    setOf(BrawlerOptions.MANEUVER_POOL),
                    "Maneuver Training",
                    "brawler_maneuver_training",
                ),
            ),
        ),
    )
}

// ── Hunter ──────────────────────────────────────────────────────────────────

object HunterClass {
    // Animal focus is selected each time the ability is activated, not as a permanent build pick.
    val classDef: ClassDef = acg("hunter")
}

// ── Investigator ────────────────────────────────────────────────────────────

object InvestigatorClass {
    private val talentLevels = listOf(3, 5, 7, 9, 11, 13, 15, 17, 19)

    val classDef: ClassDef = mergeGrants(
        acg("investigator"),
        talentLevels.associateWith {
            listOf(
                grant(
                    InvestigatorOptions.TALENT_SELECTION,
                    setOf(InvestigatorOptions.TALENT_POOL),
                    "Investigator Talent",
                    "investigator_investigator_talent",
                ),
            )
        },
    )
}

// ── Shaman ──────────────────────────────────────────────────────────────────

object ShamanClass {
    val classDef: ClassDef = mergeGrants(
        acg("shaman"),
        mapOf(
            1 to listOf(
                grant(
                    ShamanOptions.SPIRIT_SELECTION,
                    setOf(ShamanOptions.SPIRIT_POOL),
                    "Spirit",
                    "shaman_spirit",
                ),
            ),
            2 to listOf(
                grant(
                    ShamanOptions.HEX_SELECTION,
                    setOf(ShamanOptions.HEX_POOL),
                    "Hex",
                    "shaman_hex",
                ),
            ),
            4 to listOf(
                grant(
                    ShamanOptions.HEX_SELECTION,
                    setOf(ShamanOptions.HEX_POOL),
                    "Hex",
                    "shaman_hex",
                ),
            ),
            8 to listOf(
                grant(
                    ShamanOptions.HEX_SELECTION,
                    setOf(ShamanOptions.HEX_POOL),
                    "Hex",
                    "shaman_hex",
                ),
            ),
            10 to listOf(
                grant(
                    ShamanOptions.HEX_SELECTION,
                    setOf(ShamanOptions.HEX_POOL),
                    "Hex",
                    "shaman_hex",
                ),
            ),
            12 to listOf(
                grant(
                    ShamanOptions.HEX_SELECTION,
                    setOf(ShamanOptions.HEX_POOL),
                    "Hex",
                    "shaman_hex",
                ),
            ),
            16 to listOf(
                grant(
                    ShamanOptions.HEX_SELECTION,
                    setOf(ShamanOptions.HEX_POOL),
                    "Hex",
                    "shaman_hex",
                ),
            ),
            18 to listOf(
                grant(
                    ShamanOptions.HEX_SELECTION,
                    setOf(ShamanOptions.HEX_POOL),
                    "Hex",
                    "shaman_hex",
                ),
            ),
            20 to listOf(
                grant(
                    ShamanOptions.HEX_SELECTION,
                    setOf(ShamanOptions.HEX_POOL),
                    "Hex",
                    "shaman_hex",
                ),
            ),
        ),
    )
}

// ── Skald ───────────────────────────────────────────────────────────────────

object SkaldClass {
    private val ragePowerLevels = listOf(3, 6, 9, 12, 15, 18)
    private val versatileLevels = listOf(2, 7, 12, 17)

    val classDef: ClassDef = mergeGrants(
        acg("skald"),
        buildMap {
            for (lv in ragePowerLevels) {
                put(
                    lv,
                    listOf(
                        grant(
                            SkaldOptions.RAGE_POWER_SELECTION,
                            setOf(SkaldOptions.RAGE_POWER_POOL),
                            "Rage Power",
                            "skald_rage_power",
                        ),
                    ),
                )
            }
            for (lv in versatileLevels) {
                val existing = get(lv).orEmpty()
                put(
                    lv,
                    existing + grant(
                        SkaldOptions.VERSATILE_SELECTION,
                        setOf(SkaldOptions.VERSATILE_POOL),
                        "Versatile Performance",
                        "skald_versatile_performance",
                    ),
                )
            }
        },
    )
}

// ── Slayer ──────────────────────────────────────────────────────────────────

object SlayerClass {
    private val talentLevels = listOf(2, 4, 6, 8, 10, 12, 14, 16, 18, 20)

    val classDef: ClassDef = mergeGrants(
        acg("slayer"),
        talentLevels.associateWith { level ->
            val pools =
                if (level >= 10) {
                    setOf(SlayerOptions.TALENT_POOL, SlayerOptions.ADVANCED_TALENT_POOL)
                } else {
                    setOf(SlayerOptions.TALENT_POOL)
                }
            listOf(
                SelectionGrant(
                    SlayerOptions.TALENT_SELECTION,
                    pools,
                    if (level >= 10) "Slayer Talent (or Advanced)" else "Slayer Talent",
                    sourceFeatureId = "slayer_slayer_talent",
                ),
            )
        },
    )
}

// ── Swashbuckler (deeds are automatic by level — no pick grants) ────────────

object SwashbucklerClass {
    val classDef: ClassDef = acg("swashbuckler")
}

// ── Warpriest ───────────────────────────────────────────────────────────────

object WarpriestClass {
    val classDef: ClassDef = mergeGrants(
        acg("warpriest"),
        mapOf(
            1 to listOf(
                // Two blessings at 1st (count = 2).
                grant(
                    WarpriestOptions.BLESSING_SELECTION,
                    setOf(WarpriestOptions.BLESSING_POOL),
                    "Blessing",
                    "warpriest_blessings",
                    count = 2,
                ),
            ),
        ),
    )
}

/** All hybrid deep ClassDef objects for tests / inventory. */
object HybridDeepClasses {
    val allClassDefs: List<ClassDef> = listOf(
        ArcanistClass.classDef,
        BrawlerClass.classDef,
        HunterClass.classDef,
        InvestigatorClass.classDef,
        ShamanClass.classDef,
        SkaldClass.classDef,
        SlayerClass.classDef,
        SwashbucklerClass.classDef,
        WarpriestClass.classDef,
        BloodragerClass.classDef,
    )
}

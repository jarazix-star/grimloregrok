package com.grimlore.app.content

/** Verified Pathfinder 1e casting progressions used to repair scraper-damaged class tables. */
internal object SpellcastingProgressions {
    val preparedNineLevel: Map<Int, Map<Int, Int>> = mapOf(
        1 to mapOf(0 to 3, 1 to 1), 2 to mapOf(0 to 4, 1 to 2),
        3 to mapOf(0 to 4, 1 to 2, 2 to 1), 4 to mapOf(0 to 4, 1 to 3, 2 to 2),
        5 to mapOf(0 to 4, 1 to 3, 2 to 2, 3 to 1), 6 to mapOf(0 to 4, 1 to 3, 2 to 3, 3 to 2),
        7 to mapOf(0 to 4, 1 to 4, 2 to 3, 3 to 2, 4 to 1), 8 to mapOf(0 to 4, 1 to 4, 2 to 3, 3 to 3, 4 to 2),
        9 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 3, 4 to 2, 5 to 1), 10 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 3, 4 to 3, 5 to 2),
        11 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 3, 5 to 2, 6 to 1), 12 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 3, 5 to 3, 6 to 2),
        13 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 3, 6 to 2, 7 to 1), 14 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 3, 6 to 3, 7 to 2),
        15 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 2, 8 to 1), 16 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 3, 8 to 2),
        17 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 4, 7 to 3, 8 to 2, 9 to 1), 18 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 4, 7 to 3, 8 to 3, 9 to 2),
        19 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 4, 7 to 4, 8 to 3, 9 to 3), 20 to mapOf(0 to 4, 1 to 4, 2 to 4, 3 to 4, 4 to 4, 5 to 4, 6 to 4, 7 to 4, 8 to 4, 9 to 4),
    )

    val oraclePsychicNineLevel: Map<Int, Map<Int, Int>> = (1..20).associateWith { level ->
        buildMap {
            put(0, 4)
            for (spellLevel in 1..9) {
                val firstLevel = if (spellLevel == 1) 1 else spellLevel * 2
                if (level >= firstLevel) put(spellLevel, minOf(6, 3 + level - firstLevel))
            }
        }
    }

    /** Oracle spells known, excluding the separate mystery bonus spell at each even level. */
    val oracleSpellsKnown: Map<Int, Map<Int, Int>> = mapOf(
        1 to mapOf(0 to 4, 1 to 2), 2 to mapOf(0 to 5, 1 to 2),
        3 to mapOf(0 to 5, 1 to 3), 4 to mapOf(0 to 6, 1 to 3, 2 to 1),
        5 to mapOf(0 to 6, 1 to 4, 2 to 2), 6 to mapOf(0 to 7, 1 to 4, 2 to 2, 3 to 1),
        7 to mapOf(0 to 7, 1 to 5, 2 to 3, 3 to 2), 8 to mapOf(0 to 8, 1 to 5, 2 to 3, 3 to 2, 4 to 1),
        9 to mapOf(0 to 8, 1 to 5, 2 to 4, 3 to 3, 4 to 2), 10 to mapOf(0 to 9, 1 to 5, 2 to 4, 3 to 3, 4 to 2, 5 to 1),
        11 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 3, 5 to 2), 12 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 3, 5 to 2, 6 to 1),
        13 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 3, 6 to 2), 14 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 3, 6 to 2, 7 to 1),
        15 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 2), 16 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 2, 8 to 1),
        17 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 3, 8 to 2), 18 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 3, 8 to 2, 9 to 1),
        19 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 3, 8 to 3, 9 to 2), 20 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 3, 8 to 3, 9 to 3),
    )

    /** Arcanist slots are spent spontaneously from a separately limited prepared suite. */
    val arcanistSlots: Map<Int, Map<Int, Int>> = (1..20).associateWith { level ->
        buildMap {
            put(0, 0) // cantrips are at will; their preparation limit is in arcanistPrepared.
            for (spellLevel in 1..9) {
                val firstLevel = if (spellLevel == 1) 1 else spellLevel * 2
                if (level >= firstLevel) put(spellLevel, minOf(4, 2 + level - firstLevel))
            }
        }
    }

    val arcanistPrepared: Map<Int, Map<Int, Int>> = mapOf(
        1 to mapOf(0 to 4, 1 to 2), 2 to mapOf(0 to 5, 1 to 2), 3 to mapOf(0 to 5, 1 to 3),
        4 to mapOf(0 to 6, 1 to 3, 2 to 1), 5 to mapOf(0 to 6, 1 to 4, 2 to 2), 6 to mapOf(0 to 7, 1 to 4, 2 to 2, 3 to 1),
        7 to mapOf(0 to 7, 1 to 5, 2 to 3, 3 to 2), 8 to mapOf(0 to 8, 1 to 5, 2 to 3, 3 to 2, 4 to 1),
        9 to mapOf(0 to 8, 1 to 5, 2 to 4, 3 to 3, 4 to 2), 10 to mapOf(0 to 9, 1 to 5, 2 to 4, 3 to 3, 4 to 2, 5 to 1),
        11 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 3, 5 to 2), 12 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 3, 5 to 2, 6 to 1),
        13 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 3, 6 to 2), 14 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 3, 6 to 2, 7 to 1),
        15 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 2), 16 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 2, 8 to 1),
        17 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 3, 8 to 2), 18 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 3, 8 to 2, 9 to 1),
        19 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 3, 8 to 3, 9 to 2), 20 to mapOf(0 to 9, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 3, 7 to 3, 8 to 3, 9 to 3),
    )

    val warpriestSixLevel: Map<Int, Map<Int, Int>> = mapOf(
        1 to mapOf(0 to 3, 1 to 1), 2 to mapOf(0 to 4, 1 to 2), 3 to mapOf(0 to 4, 1 to 3),
        4 to mapOf(0 to 4, 1 to 3, 2 to 1), 5 to mapOf(0 to 4, 1 to 4, 2 to 2), 6 to mapOf(0 to 5, 1 to 4, 2 to 3),
        7 to mapOf(0 to 5, 1 to 4, 2 to 3, 3 to 1), 8 to mapOf(0 to 5, 1 to 4, 2 to 4, 3 to 2), 9 to mapOf(0 to 5, 1 to 5, 2 to 4, 3 to 3),
        10 to mapOf(0 to 5, 1 to 5, 2 to 4, 3 to 3, 4 to 1), 11 to mapOf(0 to 5, 1 to 5, 2 to 4, 3 to 4, 4 to 2), 12 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 4, 4 to 3),
        13 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 4, 4 to 3, 5 to 1), 14 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 2), 15 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 3),
        16 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 3, 6 to 1), 17 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 4, 6 to 2), 18 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 4, 6 to 3),
        19 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 5, 6 to 4), 20 to mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 5, 6 to 5),
    )

    /**
     * Bloodrager spells/day (ACG / PCGen). No cantrips; casting begins at 4th.
     * L20 4th-level slots are 2 (not 3) — matches Paizo ACG / PCGen CAST table.
     */
    val bloodragerFourLevel: Map<Int, Map<Int, Int>> = mapOf(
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
    )

    /**
     * 6-level spontaneous slots used by hunter and skald (and same shape as investigator
     * extracts / day). PCGen CAST tables; 0-level column is unused (at-will orisons where
     * applicable are not daily slots).
     */
    val sixLevelSpontaneous: Map<Int, Map<Int, Int>> = mapOf(
        1 to mapOf(1 to 1),
        2 to mapOf(1 to 2),
        3 to mapOf(1 to 3),
        4 to mapOf(1 to 3, 2 to 1),
        5 to mapOf(1 to 4, 2 to 2),
        6 to mapOf(1 to 4, 2 to 3),
        7 to mapOf(1 to 4, 2 to 3, 3 to 1),
        8 to mapOf(1 to 4, 2 to 4, 3 to 2),
        9 to mapOf(1 to 5, 2 to 4, 3 to 3),
        10 to mapOf(1 to 5, 2 to 4, 3 to 3, 4 to 1),
        11 to mapOf(1 to 5, 2 to 4, 3 to 4, 4 to 2),
        12 to mapOf(1 to 5, 2 to 5, 3 to 4, 4 to 3),
        13 to mapOf(1 to 5, 2 to 5, 3 to 4, 4 to 3, 5 to 1),
        14 to mapOf(1 to 5, 2 to 5, 3 to 4, 4 to 4, 5 to 2),
        15 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 3),
        16 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 3, 6 to 1),
        17 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 4, 5 to 4, 6 to 2),
        18 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 4, 6 to 3),
        19 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 5, 6 to 4),
        20 to mapOf(1 to 5, 2 to 5, 3 to 5, 4 to 5, 5 to 5, 6 to 5),
    )

    /** APG six-level spontaneous spells known (Inquisitor and classic Summoner). */
    val sixLevelSpellsKnown: Map<Int, Map<Int, Int>> = mapOf(
        1 to mapOf(0 to 4, 1 to 2), 2 to mapOf(0 to 5, 1 to 3),
        3 to mapOf(0 to 6, 1 to 4), 4 to mapOf(0 to 6, 1 to 4, 2 to 2),
        5 to mapOf(0 to 6, 1 to 4, 2 to 3), 6 to mapOf(0 to 6, 1 to 4, 2 to 4),
        7 to mapOf(0 to 6, 1 to 5, 2 to 4, 3 to 2), 8 to mapOf(0 to 6, 1 to 5, 2 to 4, 3 to 3),
        9 to mapOf(0 to 6, 1 to 5, 2 to 4, 3 to 4), 10 to mapOf(0 to 6, 1 to 5, 2 to 5, 3 to 4, 4 to 2),
        11 to mapOf(0 to 6, 1 to 6, 2 to 5, 3 to 4, 4 to 3), 12 to mapOf(0 to 6, 1 to 6, 2 to 5, 3 to 4, 4 to 4),
        13 to mapOf(0 to 6, 1 to 6, 2 to 5, 3 to 5, 4 to 4, 5 to 2), 14 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 5, 4 to 4, 5 to 3),
        15 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 5, 4 to 4, 5 to 4), 16 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 5, 4 to 5, 5 to 4, 6 to 2),
        17 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 5, 5 to 4, 6 to 3), 18 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 5, 5 to 4, 6 to 4),
        19 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 5, 5 to 5, 6 to 4), 20 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 5, 6 to 5),
    )

    /** Occult Adventures Table 1-3: Medium Spells Known. */
    val mediumSpellsKnown: Map<Int, Map<Int, Int>> = mapOf(
        1 to mapOf(0 to 2), 2 to mapOf(0 to 3), 3 to mapOf(0 to 4),
        4 to mapOf(0 to 4, 1 to 2), 5 to mapOf(0 to 5, 1 to 3), 6 to mapOf(0 to 5, 1 to 4),
        7 to mapOf(0 to 6, 1 to 4, 2 to 2), 8 to mapOf(0 to 6, 1 to 4, 2 to 3),
        9 to mapOf(0 to 6, 1 to 5, 2 to 4), 10 to mapOf(0 to 6, 1 to 5, 2 to 4, 3 to 2),
        11 to mapOf(0 to 6, 1 to 5, 2 to 4, 3 to 3), 12 to mapOf(0 to 6, 1 to 6, 2 to 5, 3 to 4),
        13 to mapOf(0 to 6, 1 to 6, 2 to 5, 3 to 4, 4 to 2), 14 to mapOf(0 to 6, 1 to 6, 2 to 5, 3 to 4, 4 to 3),
        15 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 5, 4 to 4), 16 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 5, 4 to 4),
        17 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 5, 4 to 4), 18 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 5),
        19 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 5), 20 to mapOf(0 to 6, 1 to 6, 2 to 6, 3 to 6, 4 to 5),
    )

    /** Investigator extracts/day — same numeric progression as six-level spontaneous. */
    val investigatorExtracts: Map<Int, Map<Int, Int>> = sixLevelSpontaneous

    /**
     * Psychic spells/day (OA / PCGen). Sorcerer-style level unlocks (2nd at 4th, 3rd at 6th…),
     * knacks (0-level) are at will and not daily slots. Do **not** use [oraclePsychicNineLevel]
     * for psychic — that table unlocks levels on the oracle schedule and is wrong here.
     */
    val psychicNineLevel: Map<Int, Map<Int, Int>> = mapOf(
        1 to mapOf(1 to 3),
        2 to mapOf(1 to 4),
        3 to mapOf(1 to 5),
        4 to mapOf(1 to 6, 2 to 3),
        5 to mapOf(1 to 6, 2 to 4),
        6 to mapOf(1 to 6, 2 to 5, 3 to 3),
        7 to mapOf(1 to 6, 2 to 6, 3 to 4),
        8 to mapOf(1 to 6, 2 to 6, 3 to 5, 4 to 3),
        9 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 4),
        10 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 5, 5 to 3),
        11 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 4),
        12 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 5, 6 to 3),
        13 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 4),
        14 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 5, 7 to 3),
        15 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 6, 7 to 4),
        16 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 6, 7 to 5, 8 to 3),
        17 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 6, 7 to 6, 8 to 4),
        18 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 6, 7 to 6, 8 to 5, 9 to 3),
        19 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 6, 7 to 6, 8 to 6, 9 to 4),
        20 to mapOf(1 to 6, 2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 6, 7 to 6, 8 to 6, 9 to 6),
    )
}

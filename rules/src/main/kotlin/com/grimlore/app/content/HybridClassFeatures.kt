package com.grimlore.app.content

import com.grimlore.app.model.ClassFeatureDef

/**
 * L1 ClassFeatureDef text for ACG hybrid class-table ids that were never ingested
 * into [ClassFeatureRules] (class_feature_rules.json.gz).
 *
 * Covers brawler flurry TWF ranks, skald raging-song subtypes / inspired-rage
 * Str-Con-DR table markers, and investigator poison immunity. Bloodrager ranked
 * DR already lives on [BloodragerClass.features].
 *
 * Prose from d20pfsrd ACG hybrid class pages. L3 engines are NOT claimed here.
 */
object HybridClassFeatures {
    val features: List<ClassFeatureDef> = listOf(
        // ── Brawler: brawler's flurry TWF ranks (table markers under flurry) ──
        ClassFeatureDef(
            id = "brawler_two_weapon_fighting",
            name = "Brawler's Flurry — Two-Weapon Fighting",
            description = "At 2nd level, when using brawler's flurry, the brawler has the Two-Weapon Fighting " +
                "feat while attacking with any combination of unarmed strikes, weapons from the close fighter " +
                "weapon group, or weapons with the monk special feature. She does not need two different weapons. " +
                "She applies her full Strength modifier to damage on all flurry attacks (including off-hand). " +
                "She may substitute disarm, sunder, or trip combat maneuvers for unarmed attacks as part of the " +
                "flurry. Natural weapons cannot be used as part of brawler's flurry, nor can she make natural " +
                "weapon attacks in addition to flurry attacks.",
        ),
        ClassFeatureDef(
            id = "brawler_improved_two_weapon_fighting",
            name = "Brawler's Flurry — Improved Two-Weapon Fighting",
            description = "At 8th level, when using brawler's flurry the brawler gains use of the Improved " +
                "Two-Weapon Fighting feat (additional off-hand attack at −5), subject to the same weapon " +
                "restrictions as brawler's flurry.",
        ),
        ClassFeatureDef(
            id = "brawler_greater_two_weapon_fighting",
            name = "Brawler's Flurry — Greater Two-Weapon Fighting",
            description = "At 15th level, when using brawler's flurry the brawler gains use of the Greater " +
                "Two-Weapon Fighting feat (third off-hand attack at −10), subject to the same weapon " +
                "restrictions as brawler's flurry.",
        ),

        // ── Investigator ──
        ClassFeatureDef(
            id = "investigator_poison_immunity",
            name = "Poison Immunity (Ex)",
            description = "At 11th level, the investigator becomes completely immune to poison. This is the " +
                "capstone of poison resistance (+2 at 2nd, +4 at 5th, +6 at 8th on saves vs poison).",
        ),

        // ── Skald: raging song subtypes + inspired-rage / DR table markers ──
        ClassFeatureDef(
            id = "skald_inspired_rage",
            name = "Inspired Rage (Su)",
            description = "Raging song (1st level). Affected allies who accept the song gain a +2 morale bonus " +
                "to Strength and Constitution and a +1 morale bonus on Will saves, but take a −1 penalty to AC. " +
                "Allies other than the skald cannot use Charisma-, Dexterity-, or Intelligence-based skills " +
                "(except Acrobatics, Fly, Intimidate, and Ride) or abilities requiring patience or concentration. " +
                "At 4th level and every 4 levels thereafter, the Will bonus increases by 1 (AC penalty unchanged). " +
                "At 8th and 16th levels, Strength and Constitution bonuses increase by 2. Allies are not fatigued " +
                "after the song ends. An ally with her own rage class ability may use her own Str/Con/Will/AC " +
                "values instead, but inspired rage does not activate rage-dependent features (rage powers, blood " +
                "casting, bloodlines) — she must rage herself for those.",
        ),
        ClassFeatureDef(
            id = "skald_song_of_marching",
            name = "Song of Marching (Su)",
            description = "At 3rd level, the skald can use raging song to let allies hustle without fatigue. " +
                "By expending 1 round of raging song, allies within 60 feet may hustle for the next hour; that " +
                "movement counts as a walk for nonlethal damage and fatigue. The skald must continue performing " +
                "for the hour or the effect ends, but only 1 round of raging song is spent for that hour.",
        ),
        ClassFeatureDef(
            id = "skald_song_of_strength",
            name = "Song of Strength (Su)",
            description = "At 6th level, while the skald uses this raging song, once each round allies within " +
                "60 feet who can hear him may add 1/2 the skald's level to a Strength check or Strength-based " +
                "skill check.",
        ),
        ClassFeatureDef(
            id = "skald_dirge_of_doom",
            name = "Dirge of Doom (Su)",
            description = "At 10th level, enemies within 30 feet who can hear the skald's performance become " +
                "shaken for as long as they remain in range and the song continues. This cannot escalate " +
                "shaken creatures to frightened or panicked. Sonic mind-affecting fear effect; audible components.",
        ),
        ClassFeatureDef(
            id = "skald_song_of_the_fallen",
            name = "Song of the Fallen (Su)",
            description = "At 14th level, the skald can temporarily revive dead allies (same limitations as " +
                "raise dead). Select a dead ally within 60 feet and expend 1 round of raging song to bring them " +
                "back alive but staggered. Each round, expend another round per revived ally to keep them alive; " +
                "they die if the performance ends or is interrupted. Multiple allies may be maintained, costing " +
                "1 round of raging song per ally per round.",
        ),
        ClassFeatureDef(
            id = "skald_str",
            name = "Inspired Rage — Strength Bonus",
            description = "Table marker for inspired rage Strength morale bonus scaling. Base +2; increases by " +
                "+2 at 8th level and again at 16th level (to +4 then +6). See skald_inspired_rage.",
        ),
        ClassFeatureDef(
            id = "skald_con",
            name = "Inspired Rage — Constitution Bonus",
            description = "Table marker for inspired rage Constitution morale bonus scaling. Base +2; increases " +
                "by +2 at 8th level and again at 16th level (to +4 then +6). See skald_inspired_rage.",
        ),
        ClassFeatureDef(
            id = "skald_dr",
            name = "Damage Reduction (Ex)",
            description = "At 9th level, the skald gains DR 1/— against weapons and natural attacks. This " +
                "increases by 1 at 14th and 19th levels (DR 2/— then 3/—). DR can reduce damage to 0 but not " +
                "below 0. The skald also grants this DR to all allies affected by his inspired rage.",
        ),
    )
}

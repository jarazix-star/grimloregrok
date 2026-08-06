package com.grimlore.app.content

import com.grimlore.app.model.MythicSpellDef
import com.grimlore.app.model.SpellDef
import com.grimlore.app.model.SpellSchool

/**
 * Mythic Adventures Chapter 3, "New Spells" (p. 113-115) - nine genuinely new spells that
 * interact with mythic power, rather than mythic upgrades of existing spells. Levels omit any
 * class Grimlore hasn't ingested (e.g. magus for Lend Path), same discipline as the rest of the
 * mythic content pull. Ascension and Deathless each have their own embedded "Mythic:" upgrade
 * paragraph (triggered by expending mythic power at the moment of casting, distinct from needing
 * a mythic tier to cast the base spell at all) - those are modeled as MythicSpellDef entries in
 * [mythic], same shape as every other mythic spell upgrade in this chapter.
 */
object MythicNewSpells {
    val spells = listOf(
        SpellDef(
            id = "ascension",
            name = "Ascension",
            school = SpellSchool.UNIVERSAL,
            levelsByClass = mapOf("cleric" to 9, "druid" to 9, "sorcerer" to 9, "wizard" to 9, "witch" to 9),
            castingTime = "1 hour",
            range = "close (25 ft. + 5 ft./2 levels)",
            duration = "2 hours/level; see text",
            savingThrow = "Will negates (harmless)",
            spellResistance = "yes (harmless)",
            description = "You imbue one non-mythic creature per 3 levels with 1st tier in a mythic path of its choice, dividing the duration evenly among all targets. A target retains its mythic tier only while within 100 feet of the spell's focus component (a minor artifact); leaving that range strips the tier until it returns. If the focus is destroyed while the spell is in effect, the spell immediately ends and all targets take 1d4 permanent negative levels.",
        ),
        SpellDef(
            id = "bleed_glory",
            name = "Bleed Glory",
            school = SpellSchool.NECROMANCY,
            descriptors = setOf("curse"),
            levelsByClass = mapOf("cleric" to 3, "sorcerer" to 3, "wizard" to 3, "witch" to 3),
            castingTime = "1 standard action",
            range = "close (25 ft. + 5 ft./2 levels)",
            duration = "1 minute/level",
            savingThrow = "Will negates",
            spellResistance = "yes",
            description = "The mythic power cost for all path abilities, feats, spells, and other effects used by the target mythic creature increases by 1.",
        ),
        SpellDef(
            id = "deathless",
            name = "Deathless",
            school = SpellSchool.NECROMANCY,
            levelsByClass = mapOf("alchemist" to 4, "cleric" to 4, "inquisitor" to 4, "sorcerer" to 4, "wizard" to 4, "witch" to 4),
            castingTime = "1 standard action",
            range = "touch",
            duration = "1 round/level",
            savingThrow = "Fortitude negates (harmless)",
            spellResistance = "yes (harmless)",
            description = "The target's soul is strongly anchored to its body, preventing death from hit point damage no matter how low its hit points get (though it may still be unconscious). This doesn't prevent death from other sources such as Constitution damage/drain, death effects, or energy drain; spells that cure hit points still work normally.",
        ),
        SpellDef(
            id = "lend_path",
            name = "Lend Path",
            school = SpellSchool.TRANSMUTATION,
            levelsByClass = mapOf("bard" to 4, "cleric" to 5, "druid" to 5, "sorcerer" to 5, "wizard" to 5, "summoner" to 4, "witch" to 5),
            castingTime = "1 standard action",
            range = "touch",
            duration = "10 minutes/level (D)",
            savingThrow = "Will negates (harmless)",
            spellResistance = "yes (harmless)",
            description = "You temporarily transfer one of your mythic path abilities to another creature, which can use it as if it were part of its own path. If the target can't expend mythic power, it can't activate any part of the ability that requires expending uses of mythic power, but the ability otherwise functions as though the target were 1st tier. While transferred, you can't use the ability yourself, even if it's normally automatic or doesn't require expending mythic power.",
        ),
        SpellDef(
            id = "mythic_severance",
            name = "Mythic Severance",
            school = SpellSchool.NECROMANCY,
            descriptors = setOf("curse"),
            levelsByClass = mapOf("cleric" to 4, "inquisitor" to 3, "sorcerer" to 4, "wizard" to 4, "witch" to 4),
            castingTime = "1 standard action",
            range = "close (25 ft. + 5 ft./2 levels)",
            duration = "permanent",
            savingThrow = "Will negates",
            spellResistance = "yes",
            description = "You restrict the target's access to its mythic power. Each time the target attempts to cast a mythic spell, expend mythic power to activate a path ability, or use any other effect requiring expended uses of mythic power, it must succeed at a Will save against this spell's DC or lose its action, the attempted ability having no effect. This spell has no effect on mythic abilities that don't require expending mythic power.",
        ),
        SpellDef(
            id = "restore_mythic_power",
            name = "Restore Mythic Power",
            school = SpellSchool.TRANSMUTATION,
            levelsByClass = mapOf("bard" to 3, "cleric" to 3, "sorcerer" to 3, "wizard" to 3, "witch" to 3),
            castingTime = "1 standard action",
            range = "touch",
            duration = "instantaneous",
            savingThrow = "Will negates (harmless)",
            spellResistance = "yes (harmless)",
            description = "By laying your hands on the target, you transfer some of your mythic essence to it. You expend three uses of your own mythic power to restore one use of the target's mythic power.",
        ),
        SpellDef(
            id = "share_glory",
            name = "Share Glory",
            school = SpellSchool.TRANSMUTATION,
            levelsByClass = mapOf("bard" to 2, "cleric" to 3, "druid" to 3, "sorcerer" to 3, "wizard" to 3, "summoner" to 2, "witch" to 3),
            castingTime = "1 standard action",
            range = "close (25 ft. + 5 ft./2 levels)",
            duration = "1 minute/level",
            savingThrow = "Will negates (harmless)",
            spellResistance = "yes (harmless)",
            description = "You imbue one non-mythic creature per 3 levels with a fraction of your mythic nature: they count as mythic creatures for path abilities, spells, and other effects that function differently against or with mythic creatures, without granting them any mythic tiers or uses of mythic power. You must be at least a 1st-tier mythic character to cast this spell.",
        ),
        SpellDef(
            id = "steal_power",
            name = "Steal Power",
            school = SpellSchool.NECROMANCY,
            levelsByClass = mapOf("cleric" to 5, "sorcerer" to 5, "wizard" to 5, "witch" to 5),
            castingTime = "1 standard action",
            range = "close (25 ft. + 5 ft./2 levels)",
            duration = "instantaneous",
            savingThrow = "Will negates",
            spellResistance = "yes",
            description = "You sap the power from a mythic creature to restore your own. The target loses 1d4 uses of mythic power; if you can expend mythic power yourself, you regain one use for each use the target loses.",
        ),
        SpellDef(
            id = "terraform",
            name = "Terraform",
            school = SpellSchool.TRANSMUTATION,
            levelsByClass = mapOf("cleric" to 7, "druid" to 6, "sorcerer" to 7, "wizard" to 7, "witch" to 7),
            castingTime = "1 hour",
            range = "100 feet",
            duration = "1 day/level; see text",
            savingThrow = "none",
            spellResistance = "no",
            description = "Expending 10 uses of mythic power along with a 10,000 gp material cost, you alter a 100-foot-radius emanation's terrain and climate by up to one step (such as desert to plains, or warm to temperate) to a type appropriate to the surrounding planet or plane, converting local plant life accordingly without reshaping the earth itself or affecting creatures directly. If you're at least 8th tier, expending 20 uses instead increases the range to 1 mile, the area to a 1-mile-radius emanation, and the duration to 1 month per caster level.",
        ),
    )

    val mythic = listOf(
        MythicSpellDef(
            "ascension",
            "If you expend one use of mythic power when casting this spell, the duration increases to 1 day per level, and you can use yourself as the focus instead of a lesser artifact. If you're the focus, targets retain their mythic tier only while within 100 feet of you, and if you die, the spell immediately ends and all targets take 1d4 permanent negative levels.",
        ),
        MythicSpellDef(
            "deathless",
            "If you expend one use of mythic power when casting this spell, you become an anchor for the souls of you and your cohorts: the range increases to 30 feet, and instead of affecting one creature, it affects all allies within a 30-foot-radius emanation centered on you.",
            "If you expend three uses of mythic power, the range increases to 1 mile and the area to a 1-mile-radius emanation centered on you.",
            8,
        ),
    )
}

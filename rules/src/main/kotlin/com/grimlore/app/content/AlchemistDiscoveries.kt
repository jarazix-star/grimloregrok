package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.EffectDef
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/** Advanced Player's Guide (PZO1115) alchemist discoveries and grand discoveries. */
object AlchemistDiscoveries {
    const val DISCOVERY = "alchemist_discovery"
    const val GRAND = "alchemist_grand_discovery"

    private fun discovery(
        id: String,
        name: String,
        description: String,
        prerequisites: List<Prerequisite> = emptyList(),
    ) = SelectableOptionDef("alchemist_discovery_$id", DISCOVERY, name, description, prerequisites = prerequisites)

    private fun grand(
        id: String,
        name: String,
        description: String,
        prerequisites: List<Prerequisite> = emptyList(),
        modifiers: List<StatModifier> = emptyList(),
    ) = SelectableOptionDef(
        "alchemist_grand_discovery_$id", GRAND, name, description,
        modifiers = modifiers,
        prerequisites = listOf(Prerequisite.HasClassLevel("alchemist", 20)) + prerequisites,
    )

    val all = listOf(
        discovery("acid_bomb", "Acid Bomb", "Bombs deal acid damage and continue dealing acid damage on the following round."),
        discovery("combine_extracts", "Combine Extracts", "Combine two extracts into one dose.", listOf(Prerequisite.HasClassLevel("alchemist", 8))),
        discovery("concentrate_poison", "Concentrate Poison", "Combine two doses of the same poison to increase its frequency and save DC."),
        discovery("concussive_bomb", "Concussive Bomb", "Bombs deal sonic damage and may deafen the direct target.", listOf(Prerequisite.HasClassLevel("alchemist", 6))),
        discovery("delayed_bomb", "Delayed Bomb", "Place a bomb that detonates a chosen number of rounds later.", listOf(Prerequisite.HasClassLevel("alchemist", 8))),
        discovery("dilution", "Dilution", "Dilute a potion or elixir to create a second dose.", listOf(Prerequisite.HasClassLevel("alchemist", 12))),
        discovery("dispelling_bomb", "Dispelling Bomb", "A direct bomb hit also attempts targeted dispel magic.", listOf(Prerequisite.HasClassLevel("alchemist", 6))),
        discovery("elixir_of_life", "Elixir of Life", "Create an expensive elixir that restores life as true resurrection.", listOf(Prerequisite.HasClassLevel("alchemist", 16))),
        discovery("enhance_potion", "Enhance Potion", "Drink a potion using the alchemist's level as its caster level."),
        discovery("eternal_potion", "Eternal Potion", "Make one eligible potion's duration permanent.", listOf(Prerequisite.HasClassLevel("alchemist", 16), Prerequisite.HasSelection("alchemist_discovery_extend_potion"))),
        discovery("explosive_bomb", "Explosive Bomb", "Bombs have a larger splash radius and ignite affected creatures."),
        discovery("extend_potion", "Extend Potion", "Potions the alchemist drinks function as though affected by Extend Spell."),
        discovery("fast_bombs", "Fast Bombs", "Create and throw multiple bombs as a full attack.", listOf(Prerequisite.HasClassLevel("alchemist", 8))),
        discovery("feral_mutagen", "Feral Mutagen", "While under a mutagen, gain two claw attacks and a bite attack."),
        discovery("force_bomb", "Force Bomb", "Bombs deal force damage and may knock the direct target prone.", listOf(Prerequisite.HasClassLevel("alchemist", 8))),
        discovery("frost_bomb", "Frost Bomb", "Bombs deal cold damage and may stagger the direct target."),
        discovery("grand_mutagen", "Grand Mutagen", "Mutagen grants three physical ability bonuses, one at +6 and two at +4.", listOf(Prerequisite.HasClassLevel("alchemist", 16), Prerequisite.HasSelection("alchemist_discovery_greater_mutagen"))),
        discovery("greater_mutagen", "Greater Mutagen", "Mutagen grants a +4 bonus to one physical ability and +2 to another.", listOf(Prerequisite.HasClassLevel("alchemist", 12))),
        discovery("inferno_bomb", "Inferno Bomb", "Smoke bombs can create an incendiary cloud.", listOf(Prerequisite.HasClassLevel("alchemist", 16), Prerequisite.HasSelection("alchemist_discovery_smoke_bomb"))),
        discovery("infuse_mutagen", "Infuse Mutagen", "Prepare and preserve an additional mutagen for later use."),
        discovery("infusion", "Infusion", "Extracts persist outside the alchemist's possession and can be used by others."),
        discovery("madness_bomb", "Madness Bomb", "Bombs deal Wisdom damage in addition to normal damage.", listOf(Prerequisite.HasClassLevel("alchemist", 12))),
        discovery("poison_bomb", "Poison Bomb", "Smoke bombs can create a cloudkill effect.", listOf(Prerequisite.HasClassLevel("alchemist", 12), Prerequisite.HasSelection("alchemist_discovery_smoke_bomb"))),
        discovery("precise_bombs", "Precise Bombs", "Exclude a number of squares equal to Intelligence modifier from bomb splash damage."),
        discovery("shock_bomb", "Shock Bomb", "Bombs deal electricity damage and may dazzle the direct target."),
        discovery("smoke_bomb", "Smoke Bomb", "Bombs can create a fog cloud in place of normal damage."),
        discovery("sticky_bomb", "Sticky Bomb", "A direct bomb hit deals splash damage again on the following round.", listOf(Prerequisite.HasClassLevel("alchemist", 10))),
        discovery("sticky_poison", "Sticky Poison", "Poison applied to a weapon remains effective for multiple strikes.", listOf(Prerequisite.HasClassLevel("alchemist", 6))),
        discovery("stink_bomb", "Stink Bomb", "Smoke bombs can create a stinking cloud.", listOf(Prerequisite.HasSelection("alchemist_discovery_smoke_bomb"))),

        grand(
            "awakened_intellect", "Awakened Intellect", "Permanently increase Intelligence by 2.",
            modifiers = listOf(StatModifier(StatTarget.ABILITY_INT, 2)),
        ),
        grand("eternal_youth", "Eternal Youth", "Stop aging and become immune to magical aging."),
        grand("fast_healing", "Fast Healing", "Gain fast healing 5."),
        grand("philosophers_stone", "Philosopher's Stone", "Learn how to create a philosopher's stone."),
        grand("poison_touch", "Poison Touch", "Gain a deadly poisonous touch attack."),
        grand("true_mutagen", "True Mutagen", "Mutagen grants +8, +6, and +4 to the three physical abilities and +4 natural armor.", listOf(Prerequisite.HasSelection("alchemist_discovery_grand_mutagen"))),
    )

    val features = listOf(
        ClassFeatureDef(
            "alchemist_mutagen", "Mutagen",
            "Prepare one mutagen each day. Drinking it grants +4 alchemical to one physical ability, -2 to its paired mental ability, and +2 natural armor for 10 minutes per alchemist level.",
            grantedEffectIds = setOf("alchemist_mutagen_strength", "alchemist_mutagen_dexterity", "alchemist_mutagen_constitution"),
        ),
    )

    val effects = listOf(
        mutagenEffect("strength", "Strength Mutagen", StatTarget.ABILITY_STR, StatTarget.ABILITY_INT),
        mutagenEffect("dexterity", "Dexterity Mutagen", StatTarget.ABILITY_DEX, StatTarget.ABILITY_WIS),
        mutagenEffect("constitution", "Constitution Mutagen", StatTarget.ABILITY_CON, StatTarget.ABILITY_CHA),
    )

    private fun mutagenEffect(
        id: String,
        name: String,
        physical: StatTarget,
        mental: StatTarget,
    ) = EffectDef(
        id = "alchemist_mutagen_$id",
        name = name,
        source = "Alchemist mutagen",
        description = "+4 alchemical physical ability, -2 paired mental ability, and +2 natural armor. Activate only while this mutagen is consumed.",
        modifiers = listOf(
            StatModifier(physical, 4, bonusType = BonusType.ALCHEMICAL),
            StatModifier(mental, -2, bonusType = BonusType.ALCHEMICAL),
            StatModifier(StatTarget.ARMOR_CLASS, 2, bonusType = BonusType.NATURAL_ARMOR),
            StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 2, bonusType = BonusType.NATURAL_ARMOR),
        ),
    )
}
